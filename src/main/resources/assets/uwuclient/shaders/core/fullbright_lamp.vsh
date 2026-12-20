#version 330

#moj_import <uwuclient:fullbright.glsl>
#moj_import <uwuclient:fullbright_lamps.glsl>

// A lamp of Fullbright (see dev.uwuclient.fullbright.LampRenderer): its model turned about Y, scaled as it grows, at its
// origin. +Z of the model points along (sin turn, cos turn).

in vec3 Position;
in vec2 UV0;
in vec4 Color;
in vec3 Normal;

out vec3 world;
out vec3 normal;
out vec2 uv;
out vec4 tint;
flat out int lamp;

void main() {
    lamp = gl_InstanceID;
    vec4 a = LampData[lamp * 4];
    vec4 b = LampData[lamp * 4 + 1];
    float s = sin(a.w);
    float c = cos(a.w);
    vec3 p = Position * vec3(b.x, b.y, b.x);
    world = a.xyz + vec3(p.x * c + p.z * s, p.y, p.z * c - p.x * s);
    normal = vec3(Normal.x * c + Normal.z * s, Normal.y, Normal.z * c - Normal.x * s);
    uv = UV0;
    tint = Color;
    gl_Position = FbViewProj * vec4(world, 1.0);
}
