#version 330

#moj_import <uwuclient:esp.glsl>

// The ESP's light (see dev.uwuclient.esp.EspBatch), drawn into its own layer:
//
//   edge     a clean line of light along a box: a round core, lifted towards white, in a soft glow of its colour. Its
//            distance is measured on the screen, so it is sharp at any distance. It grows out of the box's corners as
//            the box appears, the corners sparkle a little where the lines meet, and a soft wave of light runs around.
//   face     a side of a box, filled with a faint tint that grows stronger towards its edges, like light caught in glass
//   tracer   a fine, crisp line from the middle of the crosshair to what it leads to, ending in a small light; towards
//            something you do not look at only a piece of it, pointing the way it lies
//   line     a line on the screen (frames around players)
//   dot      a soft round light
//   fill     a side of a filled box: one even, clean colour, a little lighter on top and darker beneath
//   glow     the soft glow around a filled box, along its edges: it starts a little under the fill and falls away gently
//   arrow    a tracer as a small arrow round the crosshair: a crisp little dart in its own colour, lighter towards its point,
//            in a soft glow, with a faint shadow under it
//
// What lies behind blocks is drawn at its "behind" strength: every pixel compares how far the light is with how far the
// scene is there (sampled, not attached), softly, over a few centimetres. Where what stands in front is only the box's own
// block (the far lines of a chest seen through the chest) it is drawn at the box's own, fainter strength instead.
//
// Every pixel of the layer keeps only the brightest light that reaches it: the depth written is one minus that light and
// the depth test keeps the least. So the lines of a box meet seamlessly at its corners and nothing doubles into a blot
// where boxes or tracers overlap. Between lights as bright (the sides of filled boxes, all at their fill) the nearest
// wins, so a box in front covers the one behind it. A glow is never as bright as the fill it lies against, so inside a
// box only its fill shows, around it only its glow. The layer is laid over the scene afterwards (esp_composite).

uniform sampler2D DepthSampler;

flat in int vKind;
flat in vec4 vEnds;
flat in vec4 vLine;
flat in vec4 vDepth;
flat in vec3 vStart;
flat in vec3 vEnd;
flat in vec4 vExtra;
flat in float vGlint;
flat in vec4 vColor;
flat in vec4 vBoxLo;
flat in vec4 vBoxHi;
in vec3 vWorld;
in vec4 vLocal;

out vec4 fragColor;

// A colour made more vivid, for glows (as Target ESP's): a light core in a saturated glow reads as neon.
vec3 vivid(vec3 c) {
    float luma = dot(c, vec3(0.299, 0.587, 0.114));
    return clamp(mix(vec3(luma), c, 1.55), 0.0, 1.0);
}

// Light with some body (as Target ESP's and Trail's): a core (`solid`, lifted towards white by `white`) in a glow of the
// vivid colour. At night it glows; on bright ground and against the sky it still tints instead of washing out.
vec4 lightOf(vec3 tint, float solid, float glow, float white) {
    solid = clamp(solid, 0.0, 1.0);
    glow = min(glow, 1.5);
    vec3 v = vivid(tint);
    return vec4(mix(v, vec3(1.0), white) * solid, solid) + vec4(v * glow, min(glow * 0.8, 1.0)) * (1.0 - solid);
}

// How much of a pixel a line covers, `d` pixels from its middle, `r` its half width: the line's exact share of the pixel,
// so it is crisp at any width, and a line thinner than a pixel is fainter instead of wider.
float coverage(float d, float r) {
    if (r >= 0.5) {
        return clamp(r + 0.5 - d, 0.0, 1.0);
    }
    return 2.0 * r * clamp(1.0 - d, 0.0, 1.0);
}

// A glow falling off from a line or a light: a soft core with a longer tail, gone at its reach (x = 0 .. 1).
float glowAt(float x) {
    return (0.6 * exp(-x * x * 9.0) + 0.4 * exp(-x * 4.5)) * (1.0 - smoothstep(0.6, 1.0, x));
}

// How far away the scene is at this pixel (blocks; the sky is far away), and the way this pixel looks.
float sceneAway = 1.0e6;
vec3 rayDir = vec3(0.0, 0.0, -1.0);
// How far away the light drawn here is (blocks), for which of two as bright lights is nearer; 0 for what lies on the screen.
float lightAway = 0.0;

void readScene() {
    vec2 ndc = gl_FragCoord.xy / EspScreen.xy * 2.0 - 1.0;
    vec4 far = EspInverse * vec4(ndc, 1.0, 1.0);
    rayDir = normalize(far.xyz / far.w);
    float depth = texelFetch(DepthSampler, ivec2(gl_FragCoord.xy), 0).r;
    if (depth >= 1.0) {
        sceneAway = 1.0e6;
        return;
    }
    vec4 scene = EspInverse * vec4(ndc, depth * 2.0 - 1.0, 1.0);
    sceneAway = length(scene.xyz / scene.w);
}

// How strong light `away` blocks out shows here: `seen` in front of the scene, `hidden` behind it. Where only the box's
// own block stands in front of it (the far lines of a chest, seen through the chest), it shows at the box's own strength,
// so a box in plain sight stays clean while one behind a wall still shows whole.
float strengthAt(float away, float seen, float hidden) {
    float bias = 0.03 + away * 0.002;
    float soft = 0.05 + away * 0.004;
    float inSight = clamp((sceneAway - away + bias) / soft, 0.0, 1.0);
    float behind = hidden;
    vec3 lo = vBoxLo.xyz, hi = vBoxHi.xyz;
    if (inSight < 1.0 && any(greaterThan(hi - lo, vec3(1.0e-4)))) {
        // where the way of this pixel enters the box: is the scene there the box's own front?
        vec3 dir = vec3(abs(rayDir.x) < 1.0e-6 ? 1.0e-6 : rayDir.x, abs(rayDir.y) < 1.0e-6 ? 1.0e-6 : rayDir.y,
            abs(rayDir.z) < 1.0e-6 ? 1.0e-6 : rayDir.z);
        vec3 t0 = lo / dir, t1 = hi / dir;
        vec3 near3 = min(t0, t1), far3 = max(t0, t1);
        float enter = max(max(near3.x, near3.y), near3.z);
        float leave = min(min(far3.x, far3.y), far3.z);
        if (enter > 0.0 && leave >= enter) {
            float tolerance = 0.03 + enter * 0.004;
            float own = 1.0 - smoothstep(tolerance, tolerance * 2.5, abs(sceneAway - enter));
            behind = mix(hidden, vBoxLo.w, own);
        }
    }
    return mix(behind, seen, inSight);
}

// Whether this pixel looks through the box its quad belongs to (none: no). A line's glow stays out of its own box, so
// what the box holds stays crisp while the outline glows around it.
float throughBox() {
    vec3 lo = vBoxLo.xyz, hi = vBoxHi.xyz;
    if (!any(greaterThan(hi - lo, vec3(1.0e-4)))) {
        return 0.0;
    }
    vec3 dir = vec3(abs(rayDir.x) < 1.0e-6 ? 1.0e-6 : rayDir.x, abs(rayDir.y) < 1.0e-6 ? 1.0e-6 : rayDir.y,
        abs(rayDir.z) < 1.0e-6 ? 1.0e-6 : rayDir.z);
    vec3 t0 = lo / dir, t1 = hi / dir;
    vec3 near3 = min(t0, t1), far3 = max(t0, t1);
    float enter = max(max(near3.x, near3.y), near3.z);
    float leave = min(min(far3.x, far3.y), far3.z);
    return leave >= max(enter, 0.0) && enter > 0.0 ? 1.0 : 0.0;
}

// How much of a line that grows shows at `grown` (0 where it starts growing .. 1 where it ends), `appear` of the way.
float growing(float grown, float appear) {
    return 1.0 - smoothstep(appear * 1.08 - 0.08, appear * 1.08, grown);
}

vec4 edgeLight() {
    vec2 p = gl_FragCoord.xy;
    vec2 s0 = vEnds.xy, s1 = vEnds.zw;
    vec2 d = s1 - s0;
    float l2 = dot(d, d);
    float len = sqrt(l2);
    float t = l2 > 1.0e-6 ? clamp(dot(p - s0, d) / l2, 0.0, 1.0) : 0.0;
    float dist = length(p - (s0 + d * t));
    // the same point of the edge in the world (on the screen, depth does not run evenly along it)
    float w0 = vDepth.x, w1 = vDepth.y;
    float piece = t * w0 / max((1.0 - t) * w1 + t * w0, 1.0e-6);
    float u = mix(vDepth.z, vDepth.w, piece);
    vec3 world = mix(vStart, vEnd, u);

    // it grows out of the corners: from both ends towards its middle, or from its first end
    float appear = vExtra.w;
    float grown = vExtra.z > 0.5 ? u : min(u, 1.0 - u) * 2.0;
    float shown = growing(grown, appear);
    if (shown <= 0.0) {
        return vec4(0.0);
    }
    float radius = vLine.x;
    // the tip that grows glints: a point of light on the line, where it is growing
    float tip = appear < 0.999 ? exp(-pow((grown - appear) * 10.0, 2.0)) * (1.0 - appear * appear)
        * exp(-pow(dist / max(radius * 2.5, 2.5), 2.0)) : 0.0;
    float reach = max(vLine.y, radius + 0.5);
    float core = coverage(dist, radius);
    // the glow falls outwards, around the box, not over what it holds
    float glow = glowAt(max(dist - radius, 0.0) / max(reach - radius, 1.0e-3)) * (1.0 - 0.75 * throughBox());

    // the corners sparkle a little where the lines meet (not where the line was cut at the camera)
    float fromStart = vDepth.z <= 0.0 ? t * len : 1.0e3;
    float fromEnd = vDepth.w >= 1.0 ? (1.0 - t) * len : 1.0e3;
    float corner = vGlint * exp(-pow(min(fromStart, fromEnd) / max(radius * 3.0, 3.0), 2.0));

    // a soft wave of light runs around the outline (not with Reduce motion)
    float arc = mix(vExtra.x, vExtra.y, u);
    float wave = EspScreen.w > 0.5 ? 0.5 : 0.5 + 0.5 * cos((arc - EspScreen.z * 1.3) * 1.9);
    float shimmer = 0.92 + 0.16 * wave;

    float strength = strengthAt(length(world), vLine.z, vLine.w);
    vec4 light = lightOf(vColor.rgb, core * 0.95, glow * 0.85 * shimmer * (1.0 + 0.9 * corner) + tip * 0.9,
        0.2 + 0.3 * corner + 0.5 * tip);
    return light * strength * shown * vColor.a;
}

vec4 faceLight() {
    vec2 uv = vLocal.xy;
    // how many pixels away the nearest edge of the face is; a side that continues into a neighbouring face (a vein of
    // blocks seen as one) is no edge
    vec2 px = max(fwidth(uv), vec2(1.0e-6));
    int sides = int(vLine.y + 0.5);
    float far = 1.0e4;
    float away = far;
    if ((sides & 1) != 0) away = min(away, uv.y / px.y);
    if ((sides & 2) != 0) away = min(away, (1.0 - uv.x) / px.x);
    if ((sides & 4) != 0) away = min(away, (1.0 - uv.y) / px.y);
    if ((sides & 8) != 0) away = min(away, uv.x / px.x);
    // light gathers towards the edges, like light caught in glass
    float rim = away >= far ? 0.0 : exp(-away / max(vLine.x, 1.0));
    float appear = vExtra.x;
    float flash = vExtra.y;
    float strength = strengthAt(length(vWorld), vLine.z, vLine.w);
    vec3 tint = mix(vivid(vColor.rgb), vec3(1.0), 0.12 + 0.5 * flash);
    float a = vColor.a * (1.0 - vBoxHi.w + vBoxHi.w * rim) * strength * appear * (1.0 + 1.5 * flash);
    a = clamp(a, 0.0, 1.0);
    return vec4(tint * a, a * 0.85);
}

// The colour of a filled box: its own, a touch more vivid and lifted towards white, so it reads as clean light over
// whatever it stands on (an orange box over an orange chest still reads as the box).
vec3 fillColour(vec3 c) {
    return mix(mix(c, vivid(c), 0.35), vec3(1.0), 0.25);
}

vec4 fillLight() {
    float shade = vExtra.x, flash = vExtra.y;
    lightAway = length(vWorld);
    float strength = strengthAt(lightAway, vLine.z, vLine.w);
    float a = clamp(vColor.a * strength * (1.0 + 0.6 * flash), 0.0, 1.0);
    vec3 tint = mix(fillColour(vColor.rgb), vec3(1.0), 0.45 * flash) * shade;
    return vec4(tint * a, a);
}

vec4 glowLight() {
    vec2 p = gl_FragCoord.xy;
    vec2 s0 = vEnds.xy, s1 = vEnds.zw;
    vec2 d = s1 - s0;
    float l2 = dot(d, d);
    float t = l2 > 1.0e-6 ? clamp(dot(p - s0, d) / l2, 0.0, 1.0) : 0.0;
    float dist = length(p - (s0 + d * t));
    float reach = max(mix(vExtra.x, vExtra.y, t), 0.75);
    float x = dist / reach;
    if (x >= 1.0) {
        return vec4(0.0);
    }
    // the same point of the edge in the world (on the screen, depth does not run evenly along it)
    float w0 = vDepth.x, w1 = vDepth.y;
    float piece = t * w0 / max((1.0 - t) * w1 + t * w0, 1.0e-6);
    lightAway = length(mix(vStart, vEnd, mix(vDepth.z, vDepth.w, piece)));
    float strength = strengthAt(lightAway, vLine.z, vLine.w);
    // soft: a quick first step off the box (it keeps the box's edge clean), then a long, gentle fall
    float g = 0.2 * exp(-x * 8.0) + 0.8 * exp(-x * x * 2.5) * (1.0 - smoothstep(0.7, 1.0, x));
    float a = clamp(vColor.a * vExtra.z * g * strength, 0.0, 1.0);
    // light, not paint: it brightens what lies under it (its colour never outshines the fill, so the fill wins inside)
    return vec4(mix(vivid(vColor.rgb), vec3(1.0), 0.1) * a, a * 0.6);
}

vec4 tracerLight() {
    vec2 p = gl_FragCoord.xy;
    vec2 o = vEnds.xy, e = vEnds.zw;
    vec2 d = e - o;
    float len = max(vDepth.z, 1.0e-3);
    float t = clamp(dot(p - o, d) / (len * len), 0.0, 1.0);
    float dist = length(p - (o + d * t));
    // one fine, crisp line in its own colour, the same all the way: many can run at once without filling the screen
    float solid = coverage(dist, vLine.x);
    // and a small light on what it leads to, while it reaches it
    float r = vDepth.w;
    if (r > 0.0) {
        solid = max(solid, coverage(length(p - e), r));
    }
    return lightOf(vColor.rgb, solid, 0.0, 0.06) * vLine.z * vDepth.x * vColor.a;
}

// A small arrow pointing along +x, its middle at the origin, `size` long (px): a dart, a point and two wings swept back with
// a notch between them. Its signed distance (px, below 0 inside), its corners softly rounded.
float arrowShape(vec2 q, float size) {
    float soft = max(size * 0.08, 0.6);
    float h = size * 0.5 - soft;        // from its middle to its point, and back to the tips of its wings
    float w = size * 0.46 - soft * 0.7; // how far out each wing reaches
    float n = size * 0.2;               // how deep the notch between the wings is (shallow: it stays one solid arrow)
    q.y = abs(q.y);
    vec2 a = vec2(h, 0.0), b = vec2(-h, w), c = vec2(-h + n, 0.0);
    vec2 e0 = b - a, p0 = q - a;
    vec2 d0 = p0 - e0 * clamp(dot(p0, e0) / dot(e0, e0), 0.0, 1.0);
    vec2 e1 = c - b, p1 = q - b;
    vec2 d1 = p1 - e1 * clamp(dot(p1, e1) / dot(e1, e1), 0.0, 1.0);
    float dist = sqrt(min(dot(d0, d0), dot(d1, d1)));
    bool inside = e0.x * p0.y - e0.y * p0.x > 0.0 && e1.x * p1.y - e1.y * p1.x > 0.0;
    return (inside ? -dist : dist) - soft;
}

vec4 arrowLight() {
    vec2 p = gl_FragCoord.xy - vEnds.xy;
    vec2 dir = vEnds.zw, across = vec2(-dir.y, dir.x);
    float size = vDepth.y;
    // along the way it points, and across
    float d = arrowShape(vec2(dot(p, dir), dot(p, across)), size);
    float solid = clamp(0.5 - d, 0.0, 1.0);
    float reach = vDepth.z;
    float glow = reach > 0.0 ? glowAt(max(d, 0.0) / reach) * vDepth.w : 0.0;
    // lighter towards its point, so the way it points reads at a glance
    float white = 0.06 + 0.24 * smoothstep(-0.5, 0.5, dot(p, dir) / size);
    vec4 light = lightOf(vColor.rgb, solid, glow, white);
    // a soft shadow a pixel under it, as under Minecraft's words: a pale arrow still stands out on a bright sky
    vec2 s = p + vec2(0.0, 1.0);
    float shade = 0.32 * (1.0 - smoothstep(-0.5, 2.0, arrowShape(vec2(dot(s, dir), dot(s, across)), size)));
    return (light + vec4(0.0, 0.0, 0.0, shade) * (1.0 - light.a)) * vLine.z * vDepth.x * vColor.a;
}

vec4 lineLight() {
    vec2 p = gl_FragCoord.xy;
    vec2 s0 = vEnds.xy, s1 = vEnds.zw;
    vec2 d = s1 - s0;
    float len = max(vDepth.z, 1.0e-3);
    float t = clamp(dot(p - s0, d) / (len * len), 0.0, 1.0);
    float dist = length(p - (s0 + d * t));
    float appear = vDepth.x;
    float shown = appear >= 0.999 ? 1.0 : growing(vDepth.y > 0.5 ? t : min(t, 1.0 - t) * 2.0, appear);
    if (shown <= 0.0) {
        return vec4(0.0);
    }
    float radius = vLine.x;
    float reach = max(vLine.y, radius + 0.5);
    float core = coverage(dist, radius);
    float glow = glowAt(max(dist - radius, 0.0) / max(reach - radius, 1.0e-3));
    return lightOf(vColor.rgb, core * 0.95, glow * 0.85, 0.22) * vLine.z * shown * vColor.a;
}

vec4 dotLight() {
    float d = length(vLocal.xy);
    float r = vDepth.x;
    float reach = max(vDepth.y, r + 0.5);
    float core = coverage(d, r);
    float glow = glowAt(max(d - r, 0.0) / max(reach - r, 1.0e-3));
    float strength = strengthAt(length(vStart), vLine.z, vLine.w);
    return lightOf(vColor.rgb, core * 0.95, glow * 0.9, 0.45) * strength * vColor.a;
}

void main() {
    readScene();
    vec4 result;
    if (vKind == KIND_EDGE) {
        result = edgeLight();
    } else if (vKind == KIND_FILL) {
        result = fillLight();
    } else if (vKind == KIND_GLOW) {
        result = glowLight();
    } else if (vKind == KIND_FACE) {
        result = faceLight();
    } else if (vKind == KIND_TRACER) {
        result = tracerLight();
    } else if (vKind == KIND_LINE) {
        result = lineLight();
    } else if (vKind == KIND_ARROW) {
        result = arrowLight();
    } else {
        result = dotLight();
    }
    // a little dither keeps soft light from banding in the layer's eight bits
    float dither = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715)))) - 0.5;
    result = clamp(result + vec4(dither / 255.0), 0.0, 1.0);
    // every pixel keeps only the brightest light that reaches it (the depth test keeps the least depth), and of two as
    // bright the nearest
    float key = max(result.a, max(result.r, max(result.g, result.b)));
    if (key < 0.75 / 255.0) {
        discard;
    }
    gl_FragDepth = (1.0 - key) * 0.998 + 0.002 * clamp(lightAway / 1024.0, 0.0, 1.0);
    fragColor = result;
}
