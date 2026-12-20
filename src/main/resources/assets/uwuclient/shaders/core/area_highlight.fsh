#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <uwuclient:area_highlight.glsl>

// An area highlight (see dev.uwuclient.highlight.AreaRenderer), painted onto the world right after the level.
//
// Everything is drawn from the signed distance to the area's outline (blocks, negative inside), measured where this
// pixel's scene point stands, at any height:
//
//   fill   the world recoloured in the area's colour (its own lightness kept, so green turns purple, not grey),
//          strongest along the edge and fading towards the middle, so the inside stays clear to look at
//   band   a little light just inside the edge
//   rim    a crisp light line in a stroke of the main colour, never thinner than two pixels and a half
//   glow   soft light just outside it
//
// The outline is exact at any zoom: a coarse grid says which pieces of it (quarter circles and segments) lie nearest, and
// the pixel measures its distance to those pieces itself. While the area changes, the distances to the old shape (A) and
// the new one (B) are blended, so its edge glides from one to the other; a shape that comes out of nothing grows from its
// deepest point, one that goes shrinks into it.
//
// The plate: where the area lies behind something that is not part of it (a hill, the ground above you), its outline
// shows faintly at the height of its ground, through the terrain ("through walls"); where the world is not loaded, the
// plate stands in for the ground.
//
// The flat style is the classic highlighter instead: one see-through sheet in the area's colour at a single height (the
// sea level), with round corners, a light edge and a little glow, seen through everything (or, without "through walls",
// only where nothing stands in front of it).

uniform sampler2D DepthSampler;
uniform sampler2D SceneSampler;
uniform sampler2D NearestA;
uniform sampler2D PiecesA;
uniform sampler2D NearestB;
uniform sampler2D PiecesB;
#ifdef MASKED
uniform sampler2D HandMaskSampler;
#endif

out vec4 fragColor;

const float FAR = 1.0e4;

int byteOf(float v) {
    return int(v * 255.0 + 0.5);
}

int u16(float high, float low) {
    return byteOf(high) * 256 + byteOf(low);
}

vec2 stepOf(int code) {
    return code == 0 ? vec2(1.0, 0.0) : code == 1 ? vec2(0.0, 1.0) : code == 2 ? vec2(-1.0, 0.0) : vec2(0.0, -1.0);
}

float cross2(vec2 a, vec2 b) {
    return a.x * b.y - a.y * b.x;
}

// Signed distance from p (blocks from the grid's corner) to one piece of an outline. A segment: its start and end; the
// inside lies to its positive side. An arc: its centre, radius, the directions of the edges it joins and whether the
// corner is convex. Past an arc's ends, the nearer end on the side of the edge it touches there.
float pieceDistance(sampler2D pieces, int id, vec2 p) {
    ivec2 at = ivec2((id * 2) % 256, (id * 2) / 256);
    vec4 t0 = texelFetch(pieces, at, 0);
    vec4 t1 = texelFetch(pieces, at + ivec2(1, 0), 0);
    vec2 a = vec2(float(u16(t0.r, t0.g)), float(u16(t0.b, t0.a))) / 8.0;
    int third = u16(t1.r, t1.g);
    if (third < 32768) {
        vec2 b = vec2(float(third), float(u16(t1.b, t1.a))) / 8.0;
        vec2 d = b - a;
        float len = length(d);
        vec2 dir = d / max(len, 1.0e-4);
        float t = clamp(dot(p - a, dir), 0.0, len);
        float dist = length(p - (a + dir * t));
        return cross2(dir, p - a) > 0.0 ? -dist : dist;
    }
    float r = float(third - 32768) / 8.0;
    int code = byteOf(t1.b);
    vec2 u = stepOf(code & 3);
    vec2 w = stepOf((code >> 2) & 3);
    bool convex = (code & 16) != 0;
    vec2 q = p - a;
    if (dot(q, u) >= 0.0 && dot(q, -w) >= 0.0) {
        float dist = length(q) - r;
        return convex ? dist : -dist;
    }
    vec2 start = a - r * w;
    vec2 end = a + r * u;
    float d1 = length(p - start);
    float d2 = length(p - end);
    float side = d1 <= d2 ? cross2(u, p - start) : cross2(w, p - end);
    float dist = min(d1, d2);
    return side > 0.0 ? -dist : dist;
}

// Signed distance from a camera-relative point (x, z) to one shape: from the pieces nearest to the four grid points
// around it. Beyond the grid, how far it lies from the grid plus its empty margin (never more than the real distance).
float shapeDistance(sampler2D nearest, sampler2D pieces, vec4 grid, vec4 extent, vec2 xz) {
    vec2 p = xz - grid.xy;
    vec2 outside = max(max(-p, p - extent.zw), 0.0);
    if (outside.x > 0.0 || outside.y > 0.0) {
        return length(outside) + AreaShapes.z;
    }
    vec2 g = p / grid.z - 0.5;
    ivec2 base = ivec2(floor(g));
    ivec2 last = ivec2(extent.xy) - 1;
    float best = FAR;
    int previous = -1;
    for (int k = 0; k < 4; k++) {
        ivec2 c = clamp(base + ivec2(k & 1, k >> 1), ivec2(0), last);
        vec4 texel = texelFetch(nearest, c, 0);
        int id = u16(texel.r, texel.g);
        if (id == 65535 || id == previous) {
            continue;
        }
        previous = id;
        float d = pieceDistance(pieces, id, p);
        if (abs(d) < abs(best)) {
            best = d;
        }
    }
    return best;
}

// The distance to the area as it is drawn now: shape A, shape B, or the blend between them.
float areaDistance(vec2 xz) {
    bool hasA = AreaGridA.w > 0.5;
    bool hasB = AreaGridB.w > 0.5;
    float m = AreaScreen.w;
    if (!hasB && m <= 0.0) {
        return hasA ? shapeDistance(NearestA, PiecesA, AreaGridA, AreaExtentA, xz) : FAR;
    }
    if (!hasA && !hasB) {
        return FAR;
    }
    if (hasA && hasB) {
        float a = shapeDistance(NearestA, PiecesA, AreaGridA, AreaExtentA, xz);
        float b = shapeDistance(NearestB, PiecesB, AreaGridB, AreaExtentB, xz);
        return mix(a, b, m);
    }
    if (hasB) {
        // out of nothing: it grows from its deepest point
        return shapeDistance(NearestB, PiecesB, AreaGridB, AreaExtentB, xz) + (1.0 - m) * AreaShapes.y;
    }
    // into nothing: it shrinks into its deepest point
    return shapeDistance(NearestA, PiecesA, AreaGridA, AreaExtentA, xz) + m * AreaShapes.x;
}

// The world under the highlight in the area's colour, at its own lightness: dark stays dark, light turns lilac. Green
// grass mixed with purple paint turns grey; recoloured, it turns purple.
vec3 recolor(vec3 base) {
    float l = dot(base, vec3(0.299, 0.587, 0.114));
    vec3 tone = mix(AreaSecond.rgb, mix(AreaFirst.rgb, vec3(1.0), 0.25), smoothstep(0.3, 0.9, l));
    float toneLight = dot(tone, vec3(0.299, 0.587, 0.114));
    return min(tone * (l * 1.12 + 0.02) / max(toneLight, 1.0e-3), vec3(1.0));
}

// The highlight at a point: d its distance to the outline, px blocks per pixel across the outline there, base the world
// under it (a negative red: none, for the plate). up: how much the surface looks up; the light is painted from above.
vec4 paint(float d, float px, float strength, float glowFactor, float up, vec3 base) {
    float aa = max(px, 1.0e-4);
    float inside = clamp(0.5 - d / aa, 0.0, 1.0);
    float depthIn = max(-d, 0.0);

    // the fill: the world in the area's colour along its edge, fading out inwards, so the inside stays clear to look at
    float fill = AreaLook.x * exp(-depthIn / 2.8) * inside;
    // a little light just inside the edge
    float band = exp(-depthIn / 1.1) * inside * up;
    // the rim: a light core in a stroke of the main colour, never thinner than two pixels and a half
    float halfWidth = max(AreaLook.z, aa * 1.25);
    float core = clamp(0.5 + (halfWidth - abs(d)) / aa, 0.0, 1.0);
    float stroke = clamp(0.5 + (halfWidth + 1.3 * aa - abs(d)) / aa, 0.0, 1.0);
    // the glow: a soft core and a longer tail
    float away = max(d, 0.0);
    float glow = AreaLook.y * glowFactor * (0.6 * exp(-away / 0.7) + 0.4 * exp(-away / 3.0)) * (1.0 - inside) * up;

    // the plate's line, seen through what hides it, keeps more of the colour
    bool world = base.r >= 0.0;
    vec3 light = world ? mix(AreaFirst.rgb, vec3(1.0), 0.45) : mix(AreaFirst.rgb, AreaSecond.rgb, 0.35);
    vec3 deep = AreaSecond.rgb * 0.82;
    vec3 halo = mix(AreaSecond.rgb, AreaAccent.rgb, 0.3);
    vec4 c;
    if (world) {
        // the world itself takes the colour
        float f = min(fill * 2.2, 0.92);
        c = vec4(recolor(base) * f, f);
    } else {
        c = vec4(AreaSecond.rgb * fill * up, fill * up);
    }
    c.rgb += mix(AreaFirst.rgb, vec3(1.0), 0.2) * band * (0.1 + 0.25 * AreaLook.x);
    c += vec4(halo * glow, glow * 0.45);
    // on a face that does not look up the line stays, quieter: the area's edge still shows where it cuts a wall
    float side = mix(0.45, 1.0, up);
    float edge = stroke * 0.8 * side;
    c = vec4(deep * edge, edge) + c * (1.0 - edge);
    core *= side;
    c = vec4(light * core, core) + c * (1.0 - core);
    return c * strength;
}

// The camera-relative point a pixel of the scene shows.
vec3 scenePoint(ivec2 at) {
    vec2 ndc = (vec2(at) + 0.5) / AreaScreen.xy * 2.0 - 1.0;
    float depth = texelFetch(DepthSampler, at, 0).r;
    vec4 h = AreaInverse * vec4(ndc, depth * 2.0 - 1.0, 1.0);
    return h.xyz / h.w;
}

// How much a surface looks up (0..1): the area is painted like light from above, so the sides of trees and walls stay
// clear. The slope is taken towards the nearer neighbour on each side, so it holds at the edges of leaves and blocks.
float upFacing(vec3 p) {
    ivec2 at = ivec2(gl_FragCoord.xy);
    vec3 right = scenePoint(at + ivec2(1, 0)) - p;
    vec3 left = p - scenePoint(at - ivec2(1, 0));
    vec3 top = scenePoint(at + ivec2(0, 1)) - p;
    vec3 bottom = p - scenePoint(at - ivec2(0, 1));
    vec3 dx = dot(right, right) < dot(left, left) ? right : left;
    vec3 dy = dot(top, top) < dot(bottom, bottom) ? top : bottom;
    vec3 n = normalize(cross(dx, dy));
    return smoothstep(0.35, 0.8, abs(n.y));
}

// The flat style: the area as a plate at one height. t is how far along the view ray the plate lies (<= 0: not ahead).
vec4 flatPlate(vec3 ray, float t, float sceneDistance) {
    // every pixel measures, so the slope of the distance is known everywhere (the edge is smoothed with it)
    float d = t > 0.0 ? areaDistance(ray.xz * t) : FAR;
    float aa = clamp(fwidth(d), 1.0e-4, 8.0);
    if (t <= 0.0 || d > 8.0) {
        return vec4(0.0);
    }
    float inside = clamp(0.5 - d / aa, 0.0, 1.0);
    // a light edge along the inside of the outline, never thinner than a pixel and a half
    float halfWidth = max(AreaLook.z, aa * 0.75);
    float edge = clamp(0.5 + (halfWidth - abs(d + halfWidth)) / aa, 0.0, 1.0) * 0.85;
    // a little glow outside it
    float away = max(d, 0.0);
    float glow = AreaLook.y * 0.5 * (0.6 * exp(-away / 0.8) + 0.4 * exp(-away / 3.0)) * (1.0 - inside);

    float fill = AreaLook.x * inside;
    vec4 c = vec4(AreaSecond.rgb * fill, fill);
    c += vec4(mix(AreaSecond.rgb, AreaAccent.rgb, 0.3) * glow, glow * 0.45);
    c = vec4(mix(AreaFirst.rgb, vec3(1.0), 0.35) * edge, edge) + c * (1.0 - edge);
    // without "through walls", only where nothing stands in front of it
    if (AreaPlate.y <= 0.0 && t > sceneDistance) {
        return vec4(0.0);
    }
    return c;
}

vec4 fogged(vec4 c, vec3 pos) {
    float fog = total_fog_value(fog_spherical_distance(pos), fog_cylindrical_distance(pos), FogEnvironmentalStart, FogEnvironmentalEnd,
        FogRenderDistanceStart, FogRenderDistanceEnd) * FogColor.a;
    c.rgb = mix(c.rgb, FogColor.rgb * c.a, fog);
    return c;
}

// The terrain style: the area painted onto whatever this pixel shows, and its plate seen through what hides it.
vec4 terrain(vec3 ray, vec3 scene, bool sky, float sceneDistance, float pixel) {
    // the ground: whatever this pixel shows, inside the area or near it, up to the area's highest point (not clouds)
    bool ground = !sky && scene.y <= AreaPlate.w;
    float d = ground ? areaDistance(scene.xz) : FAR;
    float footprint = sceneDistance * pixel;
    // across a surface seen at an angle a pixel covers more; across a gap in the geometry (leaves) the change is no measure
    float px = clamp(fwidth(d), footprint * 0.5, footprint * 4.0 + 1.0e-4);
    vec4 result = vec4(0.0);
    if (ground && d < 8.0) {
        vec3 base = texelFetch(SceneSampler, ivec2(gl_FragCoord.xy), 0).rgb;
        result = fogged(paint(d, px, 1.0, 1.0, upFacing(scene), base), scene);
    }

    // the plate, at the height of the area's ground
    if (AreaPlate.z > 0.5 && abs(ray.y) > 1.0e-4) {
        float t = AreaPlate.x / ray.y;
        bool hidden = t > sceneDistance;
        // seen through something that is not the area (its own ground is painted already), or beyond the loaded world
        bool through = hidden && !sky && (!ground || d > 2.0) && AreaPlate.y > 0.0;
        bool beyond = sky && ray.y < 0.0;
        if (t > 0.0 && (through || beyond)) {
            vec3 p = ray * t;
            float dp = areaDistance(p.xz);
            if (dp < 8.0) {
                // across the plate a pixel covers more the flatter it is seen
                float pp = t * pixel / max(abs(ray.y), 0.08);
                vec4 plate = paint(dp, pp, beyond ? 1.0 : 0.55 * AreaPlate.y, beyond ? 1.0 : 0.5, 1.0, vec3(-1.0));
                result += fogged(plate, p) * (1.0 - result.a);
            }
        }
    }

    return result;
}

void main() {
    vec2 ndc = gl_FragCoord.xy / AreaScreen.xy * 2.0 - 1.0;
    float depth = texelFetch(DepthSampler, ivec2(gl_FragCoord.xy), 0).r;
    bool sky = depth >= 1.0;
    vec4 h = AreaInverse * vec4(ndc, depth * 2.0 - 1.0, 1.0);
    vec3 scene = h.xyz / h.w;
    vec4 f = AreaInverse * vec4(ndc, 1.0, 1.0);
    vec3 ray = normalize(f.xyz / f.w);
    float sceneDistance = sky ? FAR : length(scene);
    float pixel = AreaScreen.z;

    vec4 result;
    if (AreaFlat.x > 0.5) {
        result = flatPlate(ray, abs(ray.y) > 1.0e-5 ? AreaFlat.y / ray.y : -1.0, sceneDistance);
    } else {
        result = terrain(ray, scene, sky, sceneDistance, pixel);
    }
    result *= AreaLook.w;
#ifdef MASKED
    result *= 1.0 - texelFetch(HandMaskSampler, ivec2(gl_FragCoord.xy), 0).r;
#endif
    if (result.a <= 0.0 && result.r + result.g + result.b <= 0.0) {
        discard;
    }
    // a little dither keeps the soft light from banding on dark ground
    float dither = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    result.rgb = max(result.rgb + (dither - 0.5) / 255.0, 0.0);
    fragColor = result;
}
