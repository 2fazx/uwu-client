#version 330

#moj_import <uwuclient:target_esp.glsl>

// Marker (see dev.uwuclient.targetesp.TargetEsp): one quad per mark that always faces the camera, in the middle of the
// body. What is drawn on it is a distance field (target_esp_marker.fsh), so it stays sharp at any distance.
//
// [3] x = turn of the two arcs, y = turn of the four arrows (radians), z = breath of the arrows (0..1),
//     w = half the size of the reticle (blocks)

// how far the quad reaches beyond the reticle, for its glow
#define MARGIN 1.35

out vec2 local;
out vec3 world;
flat out int mark;

void main() {
    mark = gl_VertexID / 6;
    vec2 corner = espCorner(gl_VertexID - mark * 6);
    vec4 body = espMark(mark, 0);
    vec4 reticle = espMark(mark, 3);
    local = corner * MARGIN;
    world = espBillboard(body.xyz, local, reticle.w);
    gl_Position = EspViewProj * vec4(world, 1.0);
}
