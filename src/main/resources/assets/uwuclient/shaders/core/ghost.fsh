#version 330

#moj_import <uwuclient:ghost.glsl>

// A ghost's body (see dev.uwuclient.backtrack.GhostRenderer), in the exact shape of its entity's texture (where that is
// see-through, so is the ghost). Never behind blocks; behind an entity (its own delayed body, most often: a target
// backing straight away from you) it is marked as seen through it, and drawn faintly.
//
//   MASK    where it is now, the front-most surface of each pixel: which ghost, how high up its body (0 at its feet),
//           how squarely the surface faces you, and (alpha) 1 where nothing stands in front of it, 0.5 behind an entity
//   MOTION  its glow's source, at a quarter of the resolution, once for every moment of its motion blur: brightest
//           where it is now, fading the longer ago it was there (red), with that times its age (green) and where its body
//           is now (blue). The depth is the moment's age, so every pixel keeps the most recent (brightest) moment that
//           covered it and nothing piles up.

uniform sampler2D Sampler0;
// the scene's depth, entities and all, and that of the blocks alone (before the entities were drawn)
uniform sampler2D DepthSampler;
uniform sampler2D BlockDepthSampler;

in vec3 position;
in vec2 texCoord0;
in vec3 normal;
flat in int ghost;
flat in float age;

out vec4 fragColor;

// How far away the scene is at a point of the screen (blocks), from a depth.
float sceneDistance(sampler2D depths, vec2 uv) {
    float depth = textureLod(depths, uv, 0.0).r;
    vec4 scene = GhostInverse * vec4(uv * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    return length(scene.xyz / scene.w);
}

void main() {
    if (texture(Sampler0, texCoord0).a < 0.1) {
        discard;
    }
#ifdef MOTION
    vec2 uv = gl_FragCoord.xy / GhostLight.zw;
#else
    vec2 uv = gl_FragCoord.xy / GhostScreen.xy;
#endif
    // never behind a wall; behind an entity, seen through it
    float away = length(position);
    float tolerance = 0.06 + away * 0.004;
    if (away - sceneDistance(BlockDepthSampler, uv) > tolerance) {
        discard;
    }
    bool hidden = away - sceneDistance(DepthSampler, uv) > tolerance;
    vec4 body = GhostBodies[ghost * 2];
#ifdef MOTION
    float a = clamp(age, 0.0, 1.0);
    // a far ghost gives less of it, or a far figure would drown in a blot of light
    float light = pow(1.0 - a, 1.1) * GhostBodies[ghost * 2 + 1].x * clamp(1.3 - away / 30.0, 0.35, 1.0) * (hidden ? 0.35 : 1.0);
    // blue: where its body is now (the moment of age 0), unweighted, for how thick the body is once blurred
    fragColor = vec4(light, light * a, a < 0.001 ? 1.0 : 0.0, 1.0);
    gl_FragDepth = a * 0.998;
#else
    float height = clamp((position.y - body.y) / max(body.w, 0.1), 0.0, 1.0);
    float facing = abs(dot(normalize(normal), position / max(away, 1.0e-4)));
    fragColor = vec4(float(ghost + 1) / 255.0, height, facing, hidden ? 0.5 : 1.0);
#endif
}
