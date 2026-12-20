#version 330

#moj_import <uwuclient:xray.glsl>
#moj_import <uwuclient:xray_bones.glsl>

// The Wire style (see xray_lines.vsh): how close this pixel's ray passes to a line of the skeleton (or a joint), in
// pixels, makes a clean line with a soft edge, never thinner than a pixel and a bit, the same at any distance. Lines are
// written into the X-ray picture as light held back, like bone, so they join without seams.

const float LINE = 0.32;
const float MIN_PIXELS = 1.35;

in vec3 world;
flat in vec3 from;
flat in vec3 to;
flat in float radius;
flat in float ring;
flat in int body;

out vec4 fragColor;

float pixel(float away) {
    return 2.0 * away / (XRaySecond.w * XRayScreen.y);
}

void main() {
    vec3 d = normalize(world);
    // the point of the line nearest to the ray, and how far along the ray it is
    vec3 ab = to - from;
    float abab = dot(ab, ab);
    float t = 0.0;
    if (abab > 1.0e-10) {
        float abd = dot(ab, d);
        float denom = abab - abd * abd;
        t = denom > 1.0e-10 ? clamp((dot(d, from) * abd - dot(ab, from)) / denom, 0.0, 1.0) : 0.0;
    }
    vec3 q = from + ab * t;
    float s = max(dot(q, d), 1.0e-4);
    float gap = length(q - d * s);
    float px = pixel(s);

    float width;
    float distance;
    if (ring > 0.5) {
        // the head: a ring
        width = max(LINE * 0.5 * radius / 3.1, px * MIN_PIXELS * 0.5);
        distance = abs(gap - radius);
    } else if (abab > 1.0e-10) {
        width = max(radius, px * MIN_PIXELS * 0.5);
        distance = gap;
    } else {
        // a joint: a dot
        width = max(radius, px * MIN_PIXELS * 0.7);
        distance = gap;
    }
    // a solid core, and a soft edge around it that the look colours (a light tube in a coloured glow)
    float core = clamp((width - distance) / px + 0.5, 0.0, 1.0);
    float edge = 0.5 * exp(-max(distance - width, 0.0) / (px * 1.4 + width * 0.9));
    float cover = max(core, edge * step(distance, width + px * 6.0 + width * 3.0));
    if (cover <= 0.004) {
        discard;
    }
    float h = xrayHeight(body, q);
    vec2 appear = xrayAppear(body, h);
    ivec2 at = ivec2(gl_FragCoord.xy);
    cover *= clamp(appear.x + appear.y, 0.0, 1.0) * xrayBehind(at, body);

    float limit = xrayLimit(at) + xrayTolerance(s);
    float seen = s <= limit ? 1.0 : 0.0;
    fragColor = vec4(1.0 - cover * seen, 1.0, 1.0, 1.0 - cover * (1.0 - seen) * XRayLook.w);
}
