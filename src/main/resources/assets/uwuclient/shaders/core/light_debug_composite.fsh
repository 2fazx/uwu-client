#version 330

// Light Debug's layer (premultiplied, the strongest light of each pixel) over the scene: dark levels tint it, bright ones
// add light. With a shader pack your hand is already in the scene: where it is (its mask), the layer stays out.

uniform sampler2D LayerSampler;
#ifdef MASKED
uniform sampler2D HandMaskSampler;
#endif

out vec4 fragColor;

void main() {
#ifdef MASKED
    if (texelFetch(HandMaskSampler, ivec2(gl_FragCoord.xy), 0).r > 0.5) {
        discard;
    }
#endif
    vec4 light = texelFetch(LayerSampler, ivec2(gl_FragCoord.xy), 0);
    if (light.a <= 0.0 && light.r + light.g + light.b <= 0.0) {
        discard;
    }
    fragColor = light;
}
