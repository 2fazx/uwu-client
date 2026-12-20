#version 330

#moj_import <uwuclient:fullbright.glsl>

// The glow of Fullbright's lamps (see dev.uwuclient.fullbright.LampRenderer#glows): six vertices per glowing head, a
// square facing the camera as far as its halo reaches.

layout(std140) uniform FullbrightGlows {
    // per head: [0] xyz = middle (camera-relative), w = how far its halo reaches (blocks)
    //           [1] rgb = colour times strength, w = the bright core, as a part of the halo
    vec4 GlowData[256 * 2];
};

out vec2 corner;
out vec3 world;
flat out int glow;

void main() {
    glow = gl_VertexID / 6;
    int i = gl_VertexID % 6;
    corner = vec2(i == 1 || i == 2 || i == 4 ? 1.0 : -1.0, i == 2 || i == 4 || i == 5 ? 1.0 : -1.0);
    vec4 head = GlowData[glow * 2];
    world = head.xyz + (FbRight.xyz * corner.x + FbUp.xyz * corner.y) * head.w;
    gl_Position = FbViewProj * vec4(world, 1.0);
}
