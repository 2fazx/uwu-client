#version 330

// Wings in the menu (WingStudio): the profile avatar's camera, so they share its picture and depth.
layout(std140) uniform ProfileAvatar {
    mat4 ViewProj;
    mat4 View;
    vec4 Build; // z = time (s), w = hover (0..1)
    vec4 Rim;   // rgb = rim light colour, a = strength
};

in vec3 Position; // the picture's space (model pixels, y up)
in vec2 UV0;
in vec4 Color;
in vec3 Normal;

out vec2 vUv;
out vec3 vNormal;
out vec4 vColor;

void main() {
    gl_Position = ViewProj * vec4(Position, 1.0);
    vUv = UV0;
    vNormal = mat3(View) * Normal;
    vColor = Color;
}
