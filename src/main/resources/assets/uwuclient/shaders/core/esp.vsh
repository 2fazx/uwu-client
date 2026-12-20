#version 330

#moj_import <uwuclient:esp.glsl>

// A quad of the ESP (see dev.uwuclient.esp.EspBatch):
//
//   edge     a line of a box between two corners: all four vertices carry both ends, and the quad is laid around it on
//            the screen, wide enough for its glow. The fragment shader measures the distance to it.
//   face     a side of a box: its corners are where they are.
//   tracer   a fine line from the middle of the crosshair to a point: all four vertices carry the point. A point you do
//            not look at (off the screen, or behind you) gets a piece of line pointing the way it lies, cut back fast the
//            further you look away from it, to a stub right behind you.
//   line     a line on the screen between two points given in pixels (the frames around players).
//   dot      a soft round light at a point.
//   fill     a side of a filled box that faces the camera: its corners are where they are.
//   glow     the soft glow along an edge of a filled box: laid out like an edge, as wide as a share of a block where it is.
//   arrow    a tracer as a small arrow round the crosshair: all four vertices carry the point, and the quad is laid around
//            the arrow, on a ring around the middle of the crosshair the way the tracer's line would run, turned that way.

in vec4 PrimA;  // xyz = a point (camera-relative, blocks), w = kind; line: x y = its start (px)
in vec4 PrimB;  // edge: xyz = the other end, w = corner glint; face: x y = place on the face (0..1), z w = its size (blocks);
                // fill: x = its shade, y = flash; glow: xyz = the other end, w = how wide its glow is in the world (blocks);
                // tracer: y = radius of the light where it ends (px);
                // line: x y = its end (px), z = appear, w = grows from its start;
                // dot: x = radius, y = glow reach (px);
                // arrow: x = how far from the crosshair, y = how long, z = how far its glow reaches (px), w = how strong it starts
in vec4 PrimC;  // x = radius (px), y = glow reach (px), z = strength in sight, w = strength behind blocks;
                // face: x = how far light gathers in from its edges (px), y = which sides do (bits); glow: x y = least, most width (px)
in vec4 PrimD;  // edge: x y = where its ends lie along the outline (blocks), z = grows from its first end, w = appear;
                // face: x = appear, y = flash; glow: x = how strong it starts next to the box (a share of the fill)
in vec4 PrimE;  // the box it belongs to: xyz = lowest corner, w = strength where only the box's own block stands in front
in vec4 PrimF;  // xyz = the box's highest corner, w = (face) how much light gathers at its rim
in vec4 Color;

flat out int vKind;
flat out vec4 vEnds;    // edge, tracer, line: both ends on the screen (px)
flat out vec4 vLine;    // PrimC
flat out vec4 vDepth;   // edge, glow: clip w of both ends of the piece on screen, where that piece starts and ends along it (0..1);
                        // tracer: how much of it shows (it fades as it shrinks into the crosshair), how far you look away from
                        // what it leads to (0 on the screen .. 1 right behind you), length (px), radius of its light (px);
                        // line: appear, grows from its start, length (px); dot: radius, glow reach (px);
                        // arrow: how much of it shows, how long, how far its glow reaches (px), how strong it starts
                        // (vEnds: its middle on the screen (px) and the way it points)
flat out vec3 vStart;   // edge: its ends (camera-relative); dot: the point
flat out vec3 vEnd;
flat out vec4 vExtra;   // edge, face: PrimD; fill: PrimB; glow: its width at both ends (px), how strong it starts
flat out float vGlint;
flat out vec4 vColor;
flat out vec4 vBoxLo;   // PrimE
flat out vec4 vBoxHi;   // PrimF
out vec3 vWorld;        // face, fill: camera-relative position
out vec4 vLocal;        // face: PrimB; dot: x y = corner (-1..1)

const float NEAR = 0.05;
const float PI = 3.14159265;

void hide() {
    // outside the clip volume: nothing is drawn
    gl_Position = vec4(0.0, 0.0, 2.0, 1.0);
}

vec2 toScreen(vec4 clip) {
    return (clip.xy / clip.w * 0.5 + 0.5) * EspScreen.xy;
}

// The quad around a line from s0 to s1 on the screen, `extent` pixels around it.
void around(vec2 s0, vec2 s1, float extent) {
    vec2 d = s1 - s0;
    float len = length(d);
    vec2 dir = len > 1.0e-3 ? d / len : vec2(1.0, 0.0);
    vec2 across = vec2(-dir.y, dir.x);
    int corner = gl_VertexID & 3;
    vec2 at = (corner == 1 || corner == 2 ? s1 + dir * extent : s0 - dir * extent) + across * (corner >= 2 ? extent : -extent);
    gl_Position = vec4(at / EspScreen.xy * 2.0 - 1.0, 0.0, 1.0);
}

// The way you look through a point on the screen (px): a unit vector, camera-relative.
vec3 rayThrough(vec2 s) {
    vec4 far = EspInverse * vec4(s / EspScreen.xy * 2.0 - 1.0, 1.0, 1.0);
    return normalize(far.xyz / far.w);
}

// How far a line from `o` the way of `d` (a unit vector) runs before it leaves the screen (px).
float toEdge(vec2 o, vec2 d) {
    float tx = d.x > 1.0e-5 ? (EspScreen.x - o.x) / d.x : d.x < -1.0e-5 ? -o.x / d.x : 1.0e9;
    float ty = d.y > 1.0e-5 ? (EspScreen.y - o.y) / d.y : d.y < -1.0e-5 ? -o.y / d.y : 1.0e9;
    return max(min(tx, ty), 0.0);
}

// A line between two points (camera-relative) in clip space, cut where it passes behind the camera, and where the piece
// that shows starts and ends along it (0..1). False when all of it lies behind the camera.
bool cutLine(vec3 p0, vec3 p1, out vec4 c0, out vec4 c1, out float u0, out float u1) {
    c0 = EspViewProj * vec4(p0, 1.0);
    c1 = EspViewProj * vec4(p1, 1.0);
    u0 = 0.0;
    u1 = 1.0;
    if (c0.w < NEAR && c1.w < NEAR) {
        return false;
    }
    if (c0.w < NEAR) {
        float f = (NEAR - c0.w) / (c1.w - c0.w);
        c0 = mix(c0, c1, f);
        u0 = f;
    } else if (c1.w < NEAR) {
        float f = (NEAR - c1.w) / (c0.w - c1.w);
        c1 = mix(c1, c0, f);
        u1 = 1.0 - f;
    }
    return true;
}

void edgeQuad() {
    vec4 c0, c1;
    float u0, u1;
    if (!cutLine(PrimA.xyz, PrimB.xyz, c0, c1, u0, u1)) {
        hide();
        return;
    }
    vec2 s0 = toScreen(c0), s1 = toScreen(c1);
    around(s0, s1, max(PrimC.x, PrimC.y) + 1.5);
    vEnds = vec4(s0, s1);
    vDepth = vec4(c0.w, c1.w, u0, u1);
    vStart = PrimA.xyz;
    vEnd = PrimB.xyz;
    vExtra = PrimD;
    vGlint = PrimB.w;
}

// The glow along an edge of a filled box: as wide as PrimB.w blocks where it is (a box far away keeps a glow its own size,
// not a blot of light), between PrimC.x and PrimC.y pixels.
void glowQuad() {
    vec4 c0, c1;
    float u0, u1;
    if (!cutLine(PrimA.xyz, PrimB.xyz, c0, c1, u0, u1)) {
        hide();
        return;
    }
    vec2 s0 = toScreen(c0), s1 = toScreen(c1);
    float r0 = clamp(PrimB.w * EspOrigin.w / c0.w, PrimC.x, PrimC.y);
    float r1 = clamp(PrimB.w * EspOrigin.w / c1.w, PrimC.x, PrimC.y);
    around(s0, s1, max(r0, r1) + 1.5);
    vEnds = vec4(s0, s1);
    vDepth = vec4(c0.w, c1.w, u0, u1);
    vStart = PrimA.xyz;
    vEnd = PrimB.xyz;
    vExtra = vec4(r0, r1, PrimD.x, 0.0);
}

// A side of a filled box (only those that face the camera come here).
void fillQuad() {
    gl_Position = EspViewProj * vec4(PrimA.xyz, 1.0);
    vWorld = PrimA.xyz;
    vExtra = PrimB;
}

void faceQuad() {
    gl_Position = EspViewProj * vec4(PrimA.xyz, 1.0);
    vWorld = PrimA.xyz;
    vLocal = PrimB;
    vExtra = PrimD;
}

// The way a point (camera-relative) lies from the middle of the crosshair on the screen, as a unit vector: a tracer runs
// that way, and an arrow points it. `reach` is how far from the middle of the crosshair the point lands while it lands on
// the screen (px), else -1; `beside` how far beside the screen it lies (0 on it .. 1).
vec2 wayTo(vec3 target, out float reach, out float beside) {
    vec4 clip = EspViewProj * vec4(target, 1.0);
    vec2 origin = EspOrigin.xy;
    vec2 dir;
    reach = -1.0;
    beside = 0.0;
    if (clip.w > NEAR) {
        vec2 d = toScreen(clip) - origin;
        float l = length(d);
        dir = l > 1.0e-4 ? d / l : vec2(0.0, 1.0);
        float edge = toEdge(origin, dir);
        if (l <= edge) {
            reach = l;
        } else {
            beside = smoothstep(0.0, 0.15, l / max(edge, 1.0) - 1.0);
        }
    } else {
        // beside or behind you: the way it lies across your view, the way a turn of your head would bring it into sight.
        // Right behind you (where left and right would flip with every step) it bends down, towards your feet, as on a
        // radar.
        float f = dot(target, EspForward.xyz), r = dot(target, EspRight.xyz), u = dot(target, EspUp.xyz);
        float behind = smoothstep(0.75, 1.0, -f / max(length(vec2(f, r)), 1.0e-4));
        vec2 d = vec2(r, mix(u, -abs(f), behind));
        float l = length(d);
        dir = l > 1.0e-5 ? d / l : vec2(0.0, -1.0);
        beside = 1.0;
    }
    return dir;
}

void tracerQuad() {
    vec3 target = PrimA.xyz;
    vec2 origin = EspOrigin.xy;
    float len;    // set when what it leads to is on the screen: the line reaches it
    float beside; // how far beside the screen it lies (0 on it .. 1): the light on its end goes
    vec2 dir = wayTo(target, len, beside);
    float away = 0.0;
    if (len < 0.0) {
        // what you do not look at gets a piece of line pointing the way it lies, cut back the further you look away from
        // it: from the screen's edge where it leaves the screen down to a stub (EspOrigin.z) right behind you. How far you
        // look away is an angle from where the crosshair looks: how far beyond the screen's edge it lies, out of the half
        // turn that is left there. The line is cut back hard as soon as it leaves the screen (by the square of one minus
        // its square root): only what lies just beside the screen keeps a long line, what lies beside you a short one,
        // what lies behind you only the stub.
        float edge = toEdge(origin, dir);
        vec3 ahead = rayThrough(origin);
        float toIt = acos(clamp(dot(ahead, target / max(length(target), 1.0e-4)), -1.0, 1.0));
        float rim = acos(clamp(dot(ahead, rayThrough(origin + dir * edge)), -1.0, 1.0));
        away = clamp((toIt - rim) / max(PI - rim, 1.0e-3), 0.0, 1.0);
        float keep = 1.0 - sqrt(away);
        float stub = min(EspOrigin.z, edge);
        len = stub + (edge - stub) * keep * keep;
    }
    vec2 end = origin + dir * len;
    float node = PrimB.y * (1.0 - beside);
    // a line that shrinks into the crosshair (what you look right at) fades out instead of flickering as a sliver
    float shows = beside > 0.0 ? 1.0 : smoothstep(2.0, 14.0, len);
    around(origin, end, max(PrimC.x, node) + 1.5);
    vEnds = vec4(origin, end);
    vDepth = vec4(shows, away, len, node);
}

// A tracer as a small arrow: on a ring around the middle of the crosshair (PrimB.x px out), the way the tracer's line would
// run, pointing that way. What you look at needs no arrow (inside the ring it would point past it): it fades out as the
// point comes in towards the ring.
void arrowQuad() {
    float reach, beside;
    vec2 dir = wayTo(PrimA.xyz, reach, beside);
    float ring = PrimB.x, size = PrimB.y;
    float shows = reach < 0.0 ? 1.0 : smoothstep(ring + size * 0.5, ring + size * 2.5, reach);
    if (shows <= 0.0) {
        hide();
        return;
    }
    vec2 centre = EspOrigin.xy + dir * ring;
    // room for its glow, or for the soft shadow under it
    float extent = size * 0.5 + max(PrimB.z, 3.0) + 1.5;
    vec2 across = vec2(-dir.y, dir.x);
    int corner = gl_VertexID & 3;
    vec2 at = centre + dir * (corner == 1 || corner == 2 ? extent : -extent) + across * (corner >= 2 ? extent : -extent);
    gl_Position = vec4(at / EspScreen.xy * 2.0 - 1.0, 0.0, 1.0);
    vEnds = vec4(centre, dir);
    vDepth = vec4(shows, size, PrimB.z, PrimB.w);
}

void lineQuad() {
    vec2 s0 = PrimA.xy, s1 = PrimB.xy;
    around(s0, s1, max(PrimC.x, PrimC.y) + 1.5);
    vEnds = vec4(s0, s1);
    vDepth = vec4(PrimB.z, PrimB.w, length(s1 - s0), 0.0);
}

void dotQuad() {
    vec3 point = PrimA.xyz;
    vec4 c = EspViewProj * vec4(point, 1.0);
    if (c.w < NEAR) {
        hide();
        return;
    }
    float extent = max(PrimB.x, PrimB.y) + 1.5;
    int i = gl_VertexID & 3;
    vec2 corner = vec2(i == 1 || i == 2 ? 1.0 : -1.0, i >= 2 ? 1.0 : -1.0);
    gl_Position = vec4(c.xy / c.w + corner * extent / EspScreen.xy * 2.0, 0.0, 1.0);
    vStart = point;
    vLocal = vec4(corner * extent, 0.0, 0.0);
    vDepth = vec4(PrimB.x, PrimB.y, 0.0, 0.0);
}

void main() {
    int kind = int(PrimA.w + 0.5);
    vKind = kind;
    vEnds = vec4(0.0);
    vLine = PrimC;
    vDepth = vec4(0.0);
    vStart = vec3(0.0);
    vEnd = vec3(0.0);
    vExtra = vec4(0.0);
    vGlint = 0.0;
    vColor = Color;
    vBoxLo = PrimE;
    vBoxHi = PrimF;
    vWorld = vec3(0.0);
    vLocal = vec4(0.0);
    if (kind == KIND_EDGE) {
        edgeQuad();
    } else if (kind == KIND_FILL) {
        fillQuad();
    } else if (kind == KIND_GLOW) {
        glowQuad();
    } else if (kind == KIND_FACE) {
        faceQuad();
    } else if (kind == KIND_TRACER) {
        tracerQuad();
    } else if (kind == KIND_LINE) {
        lineQuad();
    } else if (kind == KIND_ARROW) {
        arrowQuad();
    } else {
        dotQuad();
    }
}
