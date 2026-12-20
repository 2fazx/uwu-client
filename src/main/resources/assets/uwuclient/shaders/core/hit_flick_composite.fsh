#version 330

// Hit Flick's layer (premultiplied, as bright as the brightest light of each pixel) over the scene.

uniform sampler2D LayerSampler;

out vec4 fragColor;

void main() {
    vec4 light = texelFetch(LayerSampler, ivec2(gl_FragCoord.xy), 0);
    if (light.a <= 0.0 && light.r + light.g + light.b <= 0.0) {
        discard;
    }
    fragColor = light;
}
