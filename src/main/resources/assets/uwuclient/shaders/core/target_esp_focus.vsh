#version 330

#moj_import <uwuclient:target_esp.glsl>

// Focus (see dev.uwuclient.targetesp.TargetEsp): one quad per mark that always faces the camera, around the whole body and
// a little wider than the frame, for its glow. What is drawn on it is a distance field (target_esp_focus.fsh).
//
// [0] w = the radius of the body
// [3] x = half the width of the frame, y = half its height, z = how long the arms of its corners are, w = how round
//     its corners are (blocks)
// [4] x = where the colours start (turns), y = half the width of the line, z = reach of the glow (blocks)

out vec2 local;
out vec3 world;
flat out int mark;

void main() {
    mark = gl_VertexID / 6;
    vec2 corner = espCorner(gl_VertexID - mark * 6);
    vec4 body = espMark(mark, 0);
    vec4 frame = espMark(mark, 3);
    vec4 line = espMark(mark, 4);
    local = corner * (frame.xy + line.y + line.z);
    world = body.xyz + EspRight.xyz * local.x + EspUp.xyz * local.y;
    gl_Position = EspViewProj * vec4(world, 1.0);
}
