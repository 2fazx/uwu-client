#version 330

#moj_import <uwuclient:target_esp.glsl>

// Orbit (see dev.uwuclient.targetesp.TargetEsp): the ring of the uwu client logo around the body, leaning towards you and
// swaying a little, with its star running along it. Per segment of the ring two quads: a flat band in the ring's own plane (seen from
// above or below it swells, seen from the side it thins, like the swoosh in the logo) and a soft glow that always faces
// the camera; then one quad for the star.
//
// [3] xyz = the ring's axis to your right, w = its radius; [4] xyz = its axis towards you, w = where the star is (radians)
// [5] x = length of the star's trail (radians), y = half width of the band, z = reach of the glow, w = colour turn
// [6] x = half the size of the star, y = the style clock

#define SEGMENTS 128

out vec2 local;
out vec3 world;
flat out int mark;
flat out int kind;

void main() {
    int perMark = SEGMENTS * 12 + 6;
    mark = gl_VertexID / perMark;
    int v = gl_VertexID - mark * perMark;
    vec4 body = espMark(mark, 0);
    vec4 u = espMark(mark, 3);
    vec4 w = espMark(mark, 4);
    vec4 line = espMark(mark, 5);
    if (v >= SEGMENTS * 12) {
        kind = 2;
        local = espCorner(v - SEGMENTS * 12);
        vec3 at = body.xyz + u.w * (cos(w.w) * u.xyz + sin(w.w) * w.xyz);
        world = espBillboard(at, local, espMark(mark, 6).x);
        gl_Position = EspViewProj * vec4(world, 1.0);
        return;
    }
    int segment = v / 12;
    int j = v - segment * 12;
    // the glow first, so the band lies on top of it
    kind = j < 6 ? 1 : 0;
    vec2 corner = espCorner(j < 6 ? j : j - 6);
    float a = (float(segment) + (corner.x > 0.0 ? 1.0 : 0.0)) / float(SEGMENTS) * TAU;
    vec3 outward = cos(a) * u.xyz + sin(a) * w.xyz;
    vec3 p = body.xyz + u.w * outward;
    if (kind == 0) {
        // the band, in the ring's plane
        local = vec2(a, corner.y);
        world = p + outward * corner.y * line.y;
    } else {
        // the glow, facing the camera
        vec3 tangent = -sin(a) * u.xyz + cos(a) * w.xyz;
        vec3 side = cross(tangent, p);
        float len = length(side);
        side = len > 1.0e-6 ? side / len : EspUp.xyz;
        local = vec2(a, corner.y * line.z);
        world = p + side * corner.y * line.z;
    }
    gl_Position = EspViewProj * vec4(world, 1.0);
}
