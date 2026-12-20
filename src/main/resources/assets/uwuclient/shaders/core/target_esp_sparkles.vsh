#version 330

#moj_import <uwuclient:target_esp.glsl>

// Sparkles (see dev.uwuclient.targetesp.TargetEsp): twelve sparkles around the body (EspLook#sparkle places them), each one
// quad that always faces the camera.
//
// [3..14] xyz = where each sparkle is, w = its size (blocks; 0 while it is gone); [15] x = the style clock

// keep in sync with EspLook.SPARKLES
#define SPARKLES 12

out vec2 local;
out vec3 world;
flat out int mark;
flat out int sparkle;

void main() {
    int perMark = SPARKLES * 6;
    mark = gl_VertexID / perMark;
    int v = gl_VertexID - mark * perMark;
    sparkle = v / 6;
    vec4 at = espMark(mark, 3 + sparkle);
    // a little wider than the rays, for the halo
    local = espCorner(v - sparkle * 6) * 1.3;
    world = espBillboard(at.xyz, local, at.w);
    gl_Position = EspViewProj * vec4(world, 1.0);
}
