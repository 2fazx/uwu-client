#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <uwuclient:target_esp.glsl>
#moj_import <uwuclient:target_esp_light.glsl>

// Circle (see target_esp_circle.vsh), on the band standing on the ring:
//
//   line   a thin horizontal line of light, a distance field in blocks, anti-aliased on real pixels at any distance
//   glow   a soft halo above and below the line, mostly adding light
//   veil   the light the ring leaves behind as it glides along the body, fading away from the line
//
// The colours run around the ring (the palette's first, second and accent, blending into each other) and brighten with
// every hit.

in float angle;
in float height;
in vec3 world;
flat in int mark;

out vec4 fragColor;

void main() {
    vec4 look = espMark(mark, 1);
    vec4 band = espMark(mark, 3);
    vec4 tone = espMark(mark, 4);
    float pulse = look.z;
    float halfWidth = band.z * (1.0 + 0.4 * pulse);
    float reach = band.w * (0.45 + 0.7 * look.w) * (1.0 + 0.15 * pulse);

    float d = height - band.x;
    // blocks per pixel here, up the band
    float px = max(fwidth(height), 1.0e-5);
    float line = espLine(d, halfWidth, px);
    float glow = espGlow(abs(d) - halfWidth, reach) * (0.4 + 0.45 * look.w + 0.3 * pulse);

    // the veil, on the side the ring came from
    float span = band.y - band.x;
    float veil = 0.0;
    if (abs(span) > 1.0e-3 && d * span > 0.0) {
        float s = clamp(d / span, 0.0, 1.0);
        veil = pow(1.0 - s, 1.6) * tone.y * smoothstep(0.0, 0.1, abs(span));
    }

    vec3 tint = espPalette(angle + tone.x);
    vec4 result = espLight(tint, line * 0.95, glow + veil * 0.7, 0.15 + 0.35 * pulse);
    result *= look.y * espVisible(length(world));
    if (result.a <= 0.0 && result.r + result.g + result.b <= 0.0) {
        discard;
    }
    fragColor = espFinish(result, world);
}
