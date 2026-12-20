#version 330

#moj_import <minecraft:fog.glsl>
#moj_import <uwuclient:target_esp.glsl>
#moj_import <uwuclient:target_esp_light.glsl>

// Square (see target_esp_square.vsh): a square of light on its corner at the belly, in units of its half size.
//
//   frame   a rounded square: a line that is brightest and widest in its corners and quieter along its sides, its
//           colours running around it, in a soft glow; the corners light up as it breathes out
//   glass   a faint tint inside it, strongest along the frame
//   inner   a smaller, thinner square that rocks the other way
//   heart   a small four-pointed sparkle in the middle, like the star of the logo
//
// It is tested against the scene as if it stood in front of the body, so the body never covers it but walls do.

in vec2 local;
in vec3 world;
flat in int mark;

out vec4 fragColor;

// how round the corners are, as a part of the half size
const float ROUND = 0.3;

// Distance to a square of half size b whose corners are rounded by r (negative inside).
float roundSquare(vec2 p, float b, float r) {
    vec2 q = abs(p) - vec2(b - r);
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    vec4 body = espMark(mark, 0);
    vec4 look = espMark(mark, 1);
    vec4 square = espMark(mark, 3);
    vec4 tone = espMark(mark, 4);
    float pulse = look.z;
    float glow = 0.35 + 0.65 * look.w;
    vec2 p = local;
    // units per pixel (the quad is turned, so not fwidth)
    float px = max(length(vec2(dFdx(p.x), dFdy(p.x))), 1.0e-4);

    // the frame
    float d = roundSquare(p, 1.0, ROUND);
    float corner = smoothstep(0.2, 0.78, min(abs(p.x), abs(p.y)));
    float lit = corner * (0.55 + 0.45 * tone.y);
    float halfWidth = mix(0.032, 0.06, corner) * (1.0 + 0.3 * pulse);
    float frame = espLine(d, halfWidth, px) * mix(0.62, 1.0, corner);
    float frameGlow = espGlow(abs(d) - halfWidth, 0.36) * mix(0.5, 1.0, corner);
    vec3 tint = espPalette(atan(p.y, p.x) / TAU + tone.x);

    // the glass inside
    float glass = d < 0.0 ? (exp(d / 0.2) * 0.14 + 0.03) * clamp(-d / px, 0.0, 1.0) : 0.0;

    // the inner square, turned against the outer
    float c = cos(square.y);
    float s = sin(square.y);
    vec2 q = vec2(c * p.x + s * p.y, c * p.y - s * p.x);
    float di = roundSquare(q, square.z, ROUND * square.z);
    float inner = espLine(di, 0.03, px);
    float innerGlow = espGlow(abs(di) - 0.03, 0.18);

    // the heart
    float star = espStar(p / (0.26 + 0.1 * pulse));

    vec4 result = espLight(tint, frame, frameGlow * glow * (0.75 + 0.5 * lit), 0.1 + 0.4 * lit + 0.4 * pulse)
        + espLight(tint, 0.0, glass * (0.55 + 0.45 * look.w), 0.0)
        + espLight(mix(EspSecond.rgb, tint, 0.35), inner * 0.7, innerGlow * 0.35 * glow, 0.15 + 0.35 * pulse)
        + espLight(mix(EspAccent.rgb, vec3(1.0), 0.3), 0.0, star * (0.5 + 0.7 * pulse), 0.0);
    // as if it stood in front of the body: the body never covers it, walls do
    float away = max(length(world) - body.w - 0.35, 0.05);
    result *= look.y * (1.0 + 0.4 * pulse) * espVisible(away);
    if (result.a <= 0.0 && result.r + result.g + result.b <= 0.0) {
        discard;
    }
    fragColor = espFinish(result, world);
}
