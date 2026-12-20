#version 330

#moj_import <uwuclient:target_esp.glsl>

// Circle (see dev.uwuclient.targetesp.TargetEsp): a band standing on the ring, SEGMENTS quads around it, from below the
// lowest point of the ring and its veil to above the highest, as far as the glow reaches.
//
// [0] w = radius of the ring
// [3] x = height of the ring (from the middle of the body), y = where its veil ends, z = half width of the line,
//     w = reach of the glow
// [4] x = where the colours start (turns), y = strength of the veil

#define SEGMENTS 96

out float angle;
out float height;
out vec3 world;
flat out int mark;

void main() {
    int perMark = SEGMENTS * 6;
    mark = gl_VertexID / perMark;
    int v = gl_VertexID - mark * perMark;
    int segment = v / 6;
    vec2 corner = espCorner(v - segment * 6);
    vec4 body = espMark(mark, 0);
    vec4 band = espMark(mark, 3);
    float margin = band.z + band.w;
    angle = (float(segment) + (corner.x > 0.0 ? 1.0 : 0.0)) / float(SEGMENTS);
    height = corner.y < 0.0 ? min(band.x, band.y) - margin : max(band.x, band.y) + margin;
    float a = angle * TAU;
    world = body.xyz + vec3(cos(a) * body.w, height, sin(a) * body.w);
    gl_Position = EspViewProj * vec4(world, 1.0);
}
