#version 330

#moj_import <uwuclient:target_esp.glsl>

// Pulse (see dev.uwuclient.targetesp.TargetEsp): one quad per mark that always faces the camera, around the heart at the
// chest, as wide as the widest wave and its glow. What is drawn on it is a distance field (target_esp_pulse.fsh).
//
// [3] how far each of the four waves has spread (blocks), [4] how bright each is, [5] the colour of each (turns)
// [6] x = how far the wave of the last hit has spread, y = how bright it is, z = the size of the heart, w = its swell
// [7] x = where the colours start (turns)

// the reach of a wave's glow (blocks); keep in sync with target_esp_pulse.fsh
#define GLOW 0.13

out vec2 local;
out vec3 world;
flat out int mark;

void main() {
    mark = gl_VertexID / 6;
    vec2 corner = espCorner(gl_VertexID - mark * 6);
    vec4 body = espMark(mark, 0);
    vec4 radii = espMark(mark, 3);
    vec4 hit = espMark(mark, 6);
    float reach = max(max(max(radii.x, radii.y), max(radii.z, radii.w)), max(hit.x, hit.z * 6.5)) + GLOW + 0.03;
    local = corner * reach;
    world = espBillboard(body.xyz, local, 1.0);
    gl_Position = EspViewProj * vec4(world, 1.0);
}
