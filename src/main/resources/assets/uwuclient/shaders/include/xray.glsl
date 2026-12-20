#version 330

// X-Ray (see dev.uwuclient.xray.UwuClientXRay): the bones of bodies, seen as in an X-ray. Positions are relative to the
// camera (blocks); bones are written in their part's own space (skin pixels, see XRayBones). Keep the limits in sync
// with XRayFrame and XRayRenderer.
//
// Everything X-Ray draws first goes into a picture of its own, as light let through (1: all of it): each bone, each
// layer of film multiplies in what it holds back, so where more bone lies along a ray, less light comes through, as in
// a real X-ray. Red is bone that is seen, green the film of the bodies, blue their armour, alpha bone behind walls.

#define MAX_BODIES 32
#define PARTS 6

// kinds of solid (XRayBones)
#define CAPSULE 0
#define ELLIPSOID 1

// what a surface of the film is made of (XRayGeometry)
#define SKIN 0
#define ARMOUR 1
#define FABRIC 2

layout(std140) uniform UwuClientXRay {
    mat4 XRayViewProj;                  // camera-relative position -> clip space
    mat4 XRayInverse;                   // clip space -> camera-relative position
    vec4 XRayScreen;                    // xy = size of the picture (px), z = time (s), w = pixels per 1080p pixel
    vec4 XRayLook;                      // x = style (0 Radiograph, 1 Neon, 2 Wire), y = glow, z = how much skin shows, w = through walls
    vec4 XRayFirst;                     // rgb = the palette's first colour, w = scan (0 or 1)
    vec4 XRaySecond;                    // rgb = its second colour, w = pixels a block covers one block away (the projection)
    vec4 XRayAccent;                    // rgb = its accent, w = 1 with terrain behind the bodies (the world), 0 (the preview)
    vec4 XRayBodies[MAX_BODIES * 2];    // [2i] xyz = its feet, w = its height; [2i + 1] x = hurt flash, y = how far it has
                                        // appeared (0..1), z = its scan phase (s), w = 1 if its small bones are drawn
    mat4 XRayParts[MAX_BODIES * PARTS]; // per body and part: the part's bone space (skin pixels) -> camera-relative
    vec4 XRayEyes[MAX_BODIES * PARTS];  // xyz = the camera in that space, w = 1 if the part shows
};

// How strongly bone, film and armour hold back the light, per block along the ray (and per layer of film).
const float BONE_DENSITY = 6.0;
const float FILM_LAYER = 0.55;
const float FABRIC_LAYER = 0.3;
const float ARMOUR_LAYER = 0.85;

// ------------------------------------------------------------------------------------------------ the scene

uniform sampler2D SceneDepthSampler;    // the scene before translucent terrain: whatever stands in front
uniform sampler2D TerrainDepthSampler;  // the terrain alone, before any entity was drawn
uniform sampler2D BodyDepthSampler;     // the X-rayed bodies where they are what the scene shows
#ifndef DEPTH
uniform sampler2D BodySampler;          // which of them it is there (red: its slot + 1; 0: none)
#endif

// How far away (blocks) the surface in a depth picture is at a pixel; the sky is very far.
float xrayDistance(sampler2D depthSampler, ivec2 px) {
    float depth = texelFetch(depthSampler, px, 0).r;
    if (depth >= 1.0) {
        return 1.0e6;
    }
    vec2 ndc = (vec2(px) + 0.5) / XRayScreen.xy * 2.0 - 1.0;
    vec4 p = XRayInverse * vec4(ndc, depth * 2.0 - 1.0, 1.0);
    return length(p.xyz / p.w);
}

// How far along this pixel's ray bone can be seen (blocks): up to whatever the scene shows there, or, where that is an
// X-rayed body, through it (and anything else X-rayed) up to the terrain behind.
float xrayLimit(ivec2 px) {
    float scene = xrayDistance(SceneDepthSampler, px);
    if (texelFetch(BodyDepthSampler, px, 0).r >= 1.0) {
        return scene;
    }
    return XRayAccent.w > 0.5 ? max(scene, xrayDistance(TerrainDepthSampler, px)) : 1.0e6;
}

#ifndef DEPTH
// How much of a body shows at a pixel where another X-rayed body stands in front of it: a little, as through its film.
float xrayBehind(ivec2 px, int body) {
    int front = int(texelFetch(BodySampler, px, 0).r * 255.0 + 0.5) - 1;
    return front >= 0 && front != body ? 0.3 : 1.0;
}
#endif

// How close to a surface still counts as in front of it (blocks), at this distance.
float xrayTolerance(float away) {
    return 0.035 + away * 0.0025;
}

// ------------------------------------------------------------------------------------------------ bodies

// How far up its body a point is: 0 at the feet, 1 at the top of the head.
float xrayHeight(int body, vec3 world) {
    vec4 b = XRayBodies[body * 2];
    return (world.y - b.y) / b.w;
}

// The scan: now and then a thin line of light runs down the body (x), and a little light follows it (y).
vec2 xrayScan(int body, float h) {
    if (XRayFirst.w < 0.5) {
        return vec2(0.0);
    }
    const float PERIOD = 3.8, SWEEP = 1.15;
    float t = mod(XRayScreen.z + XRayBodies[body * 2 + 1].z, PERIOD);
    if (t > SWEEP) {
        return vec2(0.0);
    }
    float at = 1.08 - 1.16 * (t / SWEEP);
    float d = h - at;
    float line = exp(-d * d / (0.011 * 0.011));
    float after = d > 0.0 ? exp(-d / 0.1) * 0.3 : 0.0;
    return vec2(line, after) * smoothstep(0.0, 0.1, t) * (1.0 - smoothstep(SWEEP - 0.12, SWEEP, t));
}

// How much of the X-ray has come in at this height: it sweeps in from the head down (and goes the other way). The
// second value is the light along the edge while it moves.
vec2 xrayAppear(int body, float h) {
    float appear = XRayBodies[body * 2 + 1].y;
    if (appear >= 1.0) {
        return vec2(1.0, 0.0);
    }
    float edge = 1.12 - 1.3 * appear;
    float d = h - edge;
    return vec2(smoothstep(-0.04, 0.04, d), exp(-d * d / (0.02 * 0.02)) * step(0.001, appear));
}

// ------------------------------------------------------------------------------------------------ rays through bone

// Where a ray (o + t d) enters and leaves a sphere; an empty interval (x > y) if it misses.
vec2 xraySphere(vec3 o, vec3 d, vec3 c, float r) {
    vec3 oc = o - c;
    float a = dot(d, d);
    float b = dot(oc, d);
    float k = dot(oc, oc) - r * r;
    float disc = b * b - a * k;
    if (disc <= 0.0 || a <= 0.0) {
        return vec2(1.0, 0.0);
    }
    float q = sqrt(disc);
    return vec2(-b - q, -b + q) / a;
}

// A capsule from pa to pb of radius r: the hull of its cylinder and its two end spheres.
vec2 xrayCapsule(vec3 o, vec3 d, vec3 pa, vec3 pb, float r) {
    vec2 t = vec2(1.0e20, -1.0e20);
    vec2 s = xraySphere(o, d, pa, r);
    if (s.y > s.x) {
        t = vec2(min(t.x, s.x), max(t.y, s.y));
    }
    s = xraySphere(o, d, pb, r);
    if (s.y > s.x) {
        t = vec2(min(t.x, s.x), max(t.y, s.y));
    }
    vec3 ba = pb - pa;
    float len = length(ba);
    if (len > 1.0e-5) {
        vec3 u = ba / len;
        vec3 oc = o - pa;
        float hd = dot(d, u), h0 = dot(oc, u);
        vec3 pd = d - u * hd, po = oc - u * h0;
        float a = dot(pd, pd), b = dot(po, pd), k = dot(po, po) - r * r;
        float disc = b * b - a * k;
        if (a > 1.0e-10 && disc > 0.0) {
            float q = sqrt(disc);
            vec2 c = vec2(-b - q, -b + q) / a;
            // only between the ends
            vec2 e = abs(hd) > 1.0e-10 ? vec2(-h0, len - h0) / hd : (h0 >= 0.0 && h0 <= len ? vec2(-1.0e20, 1.0e20) : vec2(1.0, 0.0));
            vec2 k2 = vec2(max(c.x, min(e.x, e.y)), min(c.y, max(e.x, e.y)));
            if (k2.y > k2.x) {
                t = vec2(min(t.x, k2.x), max(t.y, k2.y));
            }
        }
    }
    return t;
}

// The turn of a quaternion (x, y, z, w) as a matrix (its columns).
mat3 xrayRotation(vec4 q) {
    float x = q.x, y = q.y, z = q.z, w = q.w;
    return mat3(
        1.0 - 2.0 * (y * y + z * z), 2.0 * (x * y + z * w), 2.0 * (x * z - y * w),
        2.0 * (x * y - z * w), 1.0 - 2.0 * (x * x + z * z), 2.0 * (y * z + x * w),
        2.0 * (x * z + y * w), 2.0 * (y * z - x * w), 1.0 - 2.0 * (x * x + y * y));
}

// An ellipsoid at c with radii r, turned by the rotation m: a unit sphere once the ray is turned and scaled into it.
vec2 xrayEllipsoid(vec3 o, vec3 d, vec3 c, vec3 r, mat3 m) {
    vec3 lo = ((o - c) * m) / r;
    vec3 ld = (d * m) / r;
    return xraySphere(lo, ld, vec3(0.0), 1.0);
}

// How much of [t.x, t.y] (in lengths of a ray `away` blocks long) lies before the limit and how much after it (blocks).
vec2 xraySplit(vec2 t, float limit, float away) {
    float a = max(t.x, 0.0), b = t.y;
    if (b <= a) {
        return vec2(0.0);
    }
    return vec2(max(0.0, min(b, limit) - a), max(0.0, b - max(a, limit))) * away;
}

// A colour made more vivid, for light: a light core in a saturated glow reads as neon.
vec3 xrayVivid(vec3 c) {
    float luma = dot(c, vec3(0.299, 0.587, 0.114));
    return clamp(mix(vec3(luma), c, 1.55), 0.0, 1.0);
}
