#version 330

#moj_import <uwuclient:target_esp.glsl>

// Square (see dev.uwuclient.targetesp.TargetEsp): one quad per mark that always faces the camera, at the belly, turned with
// the square (EspLook#squareTurn). What is drawn on it is a distance field (target_esp_square.fsh), so it stays sharp at
// any distance.
//
// [3] x = how far the square is turned (radians), y = how far the inner square is turned against it, z = the inner
//     square's size (a part of the outer), w = half the size of the square (blocks)
// [4] x = where the colours start (turns), y = how bright the corners are (0..1)

// how far the quad reaches beyond the square, for its glow
#define MARGIN 1.45

out vec2 local;
out vec3 world;
flat out int mark;

void main() {
    mark = gl_VertexID / 6;
    vec2 corner = espCorner(gl_VertexID - mark * 6);
    vec4 body = espMark(mark, 0);
    vec4 square = espMark(mark, 3);
    local = corner * MARGIN;
    float c = cos(square.x);
    float s = sin(square.x);
    world = espBillboard(body.xyz, vec2(c * local.x - s * local.y, s * local.x + c * local.y), square.w);
    gl_Position = EspViewProj * vec4(world, 1.0);
}
