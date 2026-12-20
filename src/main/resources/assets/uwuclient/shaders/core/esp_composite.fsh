#version 330

// The ESP's layers (premultiplied, as bright as the brightest light of each pixel) over the scene: the boxes, and over them
// the lines on the screen (tracers, the frames around players), so a fine line crossing a filled box stays whole. With a
// shader pack your hand is already in the scene: where it is (its mask), the layers stay out.

uniform sampler2D LayerSampler;
uniform sampler2D LineSampler;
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
    vec4 boxes = texelFetch(LayerSampler, ivec2(gl_FragCoord.xy), 0);
    vec4 lines = texelFetch(LineSampler, ivec2(gl_FragCoord.xy), 0);
    vec4 light = lines + boxes * (1.0 - lines.a);
    if (light.a <= 0.0 && light.r + light.g + light.b <= 0.0) {
        discard;
    }
    fragColor = light;
}
