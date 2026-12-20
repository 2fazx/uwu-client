#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <uwuclient:target_esp.glsl>
#moj_import <uwuclient:target_esp_light.glsl>

// Pulse (see target_esp_pulse.vsh), in blocks: a heart of light at the chest beats twice and rests, and every beat sends
// a wave out from it: a ring that spreads and fades, bright at its rim and softly filled towards it, like a bubble seen
// edge on. Each beat has its own colour of the palette; a hit sends out a stronger, whiter wave and the heart flares.
//
// It is tested against the scene as if it stood in front of the body, so the body never covers it but walls do.

in vec2 local;
in vec3 world;
flat in int mark;

out vec4 fragColor;

// the reach of a wave's glow (blocks); keep in sync with target_esp_pulse.vsh
const float GLOW = 0.13;

// One wave of radius r, of strength 0..1, at distance rho from the heart.
vec4 wave(float rho, float r, float strength, vec3 tint, float px, float glow, float white) {
    float halfWidth = 0.016 + 0.01 * strength;
    float d = rho - r;
    float line = espLine(d, halfWidth, px) * strength;
    float halo = espGlow(abs(d) - halfWidth, GLOW) * strength * glow;
    float fill = rho < r ? pow(rho / max(r, 1.0e-4), 6.0) * 0.2 * strength : 0.0;
    return espLight(tint, line, halo * 0.8 + fill, white);
}

void main() {
    vec4 body = espMark(mark, 0);
    vec4 look = espMark(mark, 1);
    vec4 radii = espMark(mark, 3);
    vec4 bright = espMark(mark, 4);
    vec4 colours = espMark(mark, 5);
    vec4 hit = espMark(mark, 6);
    vec4 tone = espMark(mark, 7);
    float pulse = look.z;
    float glow = 0.35 + 0.65 * look.w;
    float rho = length(local);
    // blocks per pixel
    float px = max(fwidth(local.x), 1.0e-5);
    // the colours turn a little around each ring
    float around = atan(local.y, local.x) / TAU * 0.2;

    vec4 result = vec4(0.0);
    for (int k = 0; k < 4; k++) {
        if (bright[k] > 0.0) {
            result += wave(rho, radii[k], bright[k], espPalette(colours[k] + tone.x + around), px, glow, 0.12);
        }
    }
    if (hit.y > 0.0) {
        result += wave(rho, hit.x, min(hit.y, 1.0), mix(espPalette(tone.x + around + 0.5), vec3(1.0), 0.25), px, glow, 0.5);
    }

    // the heart: a small bright core in a soft glow that swells with each beat; a hit makes it sparkle
    float heart = hit.z * (1.0 + 0.4 * hit.w);
    float core = exp(-pow(rho / heart, 2.0) * 2.2) * (0.75 + 0.25 * hit.w);
    float halo = exp(-pow(rho / (heart * 2.6), 2.0)) * (0.16 + 0.34 * hit.w);
    float star = espStar(local / (heart * 3.4 * (1.0 + 0.3 * pulse))) * pulse;
    result += espLight(mix(EspFirst.rgb, EspAccent.rgb, 0.35), core, (halo + star * 0.6) * glow, 0.35 + 0.3 * hit.w);

    // as if it stood in front of the body: the body never covers it, walls do
    float away = max(length(world) - body.w - 0.35, 0.05);
    result *= look.y * (1.0 + 0.3 * pulse) * espVisible(away);
    if (result.a <= 0.0 && result.r + result.g + result.b <= 0.0) {
        discard;
    }
    fragColor = espFinish(result, world);
}
