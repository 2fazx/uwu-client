#version 330

#moj_import <uwuclient:light_debug.glsl>

// A mote of Light Debug: a square facing you round its block, built from the vertex id. Its three words come from the
// mote buffer (see LightDebug#pack): where it is and whether its light comes from there, its level, the way its light
// goes. Drawn twice:
//
//   HAZE   its share of the soft light that fills the lit space: a wide round glow, laid over the others' so the light
//          of a whole room runs together into one luminous haze, never brighter than white (see the pipelines). In the
//          glow style this is all there is; in stardust a faint nebula behind the motes.
//   motes  (stardust) a small clear mote a little off the middle of its block, each its own way, so a lit space reads as
//          scattered stardust rather than a grid.
//
// With Flow every mote sways a little along the way its light goes, in a slow wave whose crest runs from the brightest
// levels to the darkest: bands of light seem to stream out of every source. Without it they only twinkle.

uniform samplerBuffer LdTiles;

out vec2 vCorner;           // where in the square (px from the mote's middle)
flat out vec4 vMote;        // x = level shown, y = radius of its core or its haze (px), z = radius of its glow (px),
                            // w = how much of it shows
flat out vec4 vWave;        // x = the wave's crest (0 between crests .. 1 on one), y = 1 where the light comes from
flat out vec3 vWhere;       // its middle, camera-relative

// seconds a level takes to glide to a new one, and a new mote to fade in
const float GLIDE = 0.45;
const float APPEAR = 0.55;
const float TAU = 6.2831853;

uint wordAt(int index) {
    uvec4 b = uvec4(texelFetch(LdTiles, index) * 255.0 + 0.5);
    return b.r | (b.g << 8u) | (b.b << 16u) | (b.a << 24u);
}

vec3 hash33(vec3 p) {
    p = fract(p * vec3(0.1031, 0.1030, 0.0973));
    p += dot(p, p.yxz + 33.33);
    return fract((p.xxy + p.yxx) * p.zyx);
}

void hide() {
    // outside the clip volume: nothing is drawn
    gl_Position = vec4(0.0, 0.0, 2.0, 1.0);
}

void main() {
    int mote = gl_VertexID / 6;
    int k = gl_VertexID - mote * 6;
    // two triangles round the square: 0 1 2, 2 3 0
    int c = k < 3 ? k : (k == 3 ? 2 : (k == 4 ? 3 : 0));
    vec2 corner = vec2(c == 1 || c == 2 ? 1.0 : -1.0, c >= 2 ? 1.0 : -1.0);
    uint w0 = wordAt(mote * 3), w1 = wordAt(mote * 3 + 1), w2 = wordAt(mote * 3 + 2);
    vec3 cell = vec3(float(w0 & 511u), float((w0 >> 18u) & 1023u), float((w0 >> 9u) & 511u));
    float peak = float((w0 >> 28u) & 1u);
    float level = float(w1 & 15u);
    float before = float((w1 >> 4u) & 15u);
    bool settled = ((w1 >> 12u) & 1u) != 0u;
    bool fresh = ((w1 >> 13u) & 1u) != 0u;
    float age = settled ? 100.0 : mod(LdScreen.w - float(w1 >> 16u), 65536.0) / 20.0;
    float shown = mix(before, level, smoothstep(0.0, 1.0, clamp(age / GLIDE, 0.0, 1.0)));
    float appear = fresh ? smoothstep(0.0, 1.0, clamp(age / APPEAR, 0.0, 1.0)) : 1.0;

    vec3 middle = LdOrigin.xyz + cell + 0.5;
    // what does not show: beyond the range, above the height, dimmer than the lowest level, where the light has not
    // spread out to yet
    float fromYou = length(middle.xz - LdCentre.xz);
    if (level < LdView.z - 0.5 || fromYou > LdView.x + 1.0 || fromYou > LdView.y + 1.5 || LdOrigin.y + cell.y >= LdOrigin.w) {
        hide();
        return;
    }
    bool glowStyle = LdView.w > 0.5;
#ifndef HAZE
    if (glowStyle) {
        // the glow style is all haze
        hide();
        return;
    }
#endif

    vec3 seed = hash33(cell + 17.0);
    float wave = 0.5;
    float pulse = 1.0;
    vec3 sway = vec3(0.0);
    if (LdLook.w > 0.5) {
        // the crest is where phase is 0: it reaches a level later the dimmer the level, so it runs outwards
        float phase = fract(LdScreen.z * 0.28 + level * 0.125 + seed.x * 0.04);
        vec3 way = vec3(float(int(w2 << 24u) >> 24), float(int(w2 << 16u) >> 24), float(int(w2 << 8u) >> 24)) / 127.0;
        sway = way * sin(TAU * phase) * 0.16;
        wave = 0.5 + 0.5 * cos(TAU * phase);
        pulse = 0.72 + 0.28 * wave;
    } else {
        pulse = 0.92 + 0.08 * sin(LdScreen.z * 1.7 + seed.y * TAU);
    }
    vec3 spot = middle;
#ifndef HAZE
    // each mote a little off the middle of its block (the source stays in its middle)
    spot += (seed - 0.5) * 0.52 * (1.0 - peak) + sway;
#else
    spot += sway * 0.5;
#endif

    vec4 clip = LdViewProj * vec4(spot, 1.0);
    float away = length(spot);
    if (clip.w < 0.1 || away < 1.2) {
        hide();
        return;
    }
    // what floats right round you gives way, so it never stands in your face
    appear *= smoothstep(1.2, 3.5, away);

    float pixels = LdCentre.w / clip.w;
    float k01 = clamp(shown / 15.0, 0.0, 1.0);
    float size = LdLook.z;
    float extent;
#ifdef HAZE
    // a wide soft glow, wider in the glow style; close by it keeps to a size the screen can afford, and dims as it does
    float wanted = (glowStyle ? 1.45 : 1.1) * size * (0.75 + 0.25 * k01) * pixels;
    float radius = clamp(wanted, 3.0, 96.0);
    float kept = radius / max(wanted, 1.0e-3);
    float strength = appear * pulse * min(1.0, kept * kept);
    extent = radius;
    vMote = vec4(shown, radius, 0.0, strength);
#else
    // a small clear mote, larger and whiter the more light, in a little glow
    float coreWorld = (0.04 + 0.1 * pow(k01, 0.85)) * size * (0.88 + 0.24 * seed.z) * (0.9 + 0.2 * wave) * (1.0 + 0.35 * peak);
    float corePx = max(coreWorld * pixels, 0.8);
    float glowPx = clamp(coreWorld * (2.4 + 2.2 * LdLook.y) * pixels, 2.0, 56.0);
    // a mote smaller than its smallest dot keeps about its light: it fades rather than stays a full dot
    float shrink = clamp(coreWorld * pixels / 0.8, 0.25, 1.0);
    extent = max(corePx * (1.0 + 2.2 * peak), glowPx) + 1.5;
    vMote = vec4(shown, corePx, glowPx, appear * pulse * shrink);
#endif

    gl_Position = clip + vec4(corner * extent * 2.0 / LdScreen.xy * clip.w, 0.0, 0.0);
    vCorner = corner * extent;
    vWave = vec4(wave, peak, 0.0, 0.0);
    vWhere = spot;
}
