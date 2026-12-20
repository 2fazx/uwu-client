#version 330

// A wing's feathers, skin or scales in the menu: cut out of the atlas (grey, the colour comes with the vertices) and lit
// like the profile avatar, a soft key light, a fill and a rim from behind; a feather is thin, so each face is lit on its
// own side.
layout(std140) uniform ProfileAvatar {
    mat4 ViewProj;
    mat4 View;
    vec4 Build;
    vec4 Rim;
};

uniform sampler2D Sampler0;

in vec2 vUv;
in vec3 vNormal;
in vec4 vColor;

out vec4 fragColor;

void main() {
    vec4 tex = texture(Sampler0, vUv);
    if (tex.a < 0.3) {
        discard;
    }
    vec3 N = normalize(vNormal);
    if (!gl_FrontFacing) {
        N = -N;
    }
    vec3 key = normalize(vec3(-0.46, 0.66, 0.60));
    vec3 fill = normalize(vec3(0.78, 0.18, 0.40));
    float diffuse = 0.56 + 0.40 * max(dot(N, key), 0.0) + 0.10 * max(dot(N, fill), 0.0);
    // light through the feather from behind it, a little, on the side turned away
    diffuse += 0.08 * max(-dot(N, key), 0.0);
    float rim = pow(1.0 - clamp(abs(N.z), 0.0, 1.0), 2.4) * (0.5 + 0.5 * max(N.y, 0.0));
    vec3 color = tex.rgb * vColor.rgb * diffuse;
    color += Rim.rgb * rim * (Rim.a * 0.55 + Build.w * 0.08);
    fragColor = vec4(color, 1.0);
}
