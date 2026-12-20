#version 330

#moj_import <uwuclient:xray.glsl>
#moj_import <uwuclient:xray_bones.glsl>

// One solid of bone, as an X-ray sees it (see xray_bones.vsh): the ray from the camera through this pixel is followed
// through the solid (a capsule or an ellipsoid; hollow ones leave out their middle, the marrow or the inside of the
// skull), and the light it lets through is multiplied into the X-ray picture: e^(-density * how far the ray runs in
// bone). So a bone is brightest where you look along its wall, and bones that overlap add up, as in a real X-ray.
//
// Bone only counts in front of what the scene shows (or, where that is an X-rayed body, in front of the terrain behind
// it); with Through walls, what lies behind goes into its own channel, to be shown faintly.

in vec3 canon;
in vec3 world;
flat in vec3 eye;
flat in vec3 centre;
flat in vec3 axisX;
flat in vec3 axisY;
flat in vec3 axisZ;
flat in vec3 halfSize;
flat in int solid;
flat in int body;

out vec4 fragColor;

void main() {
    // the ray from the camera through this pixel, in the part's space: t = 1 here
    vec3 rd = canon - eye;
    // only the side of the box the ray comes in by counts this pixel (with the camera inside the box, the side it leaves by)
    vec3 o = eye - centre;
    vec3 lo = vec3(dot(o, axisX), dot(o, axisY), dot(o, axisZ));
    vec3 ld = vec3(dot(rd, axisX), dot(rd, axisY), dot(rd, axisZ)) + vec3(1.0e-9);
    vec3 e0 = (-halfSize - lo) / ld, e1 = (halfSize - lo) / ld;
    float tIn = max(max(min(e0.x, e1.x), min(e0.y, e1.y)), min(e0.z, e1.z));
    float tOut = min(min(max(e0.x, e1.x), max(e0.y, e1.y)), max(e0.z, e1.z));
    if (tIn > 0.0 && abs(1.0 - tIn) > abs(1.0 - tOut)) {
        discard;
    }

    vec4 s0 = XRaySolids[solid * 4];
    vec4 s1 = XRaySolids[solid * 4 + 1];
    vec4 s2 = XRaySolids[solid * 4 + 2];
    vec2 t, inner = vec2(1.0, 0.0);
    if (int(s0.w + 0.5) == CAPSULE) {
        t = xrayCapsule(eye, rd, s0.xyz, s1.xyz, s2.x);
        if (s2.y > 0.0) {
            inner = xrayCapsule(eye, rd, s0.xyz, s1.xyz, s2.x * s2.y);
        }
    } else {
        mat3 m = xrayRotation(XRaySolids[solid * 4 + 3]);
        t = xrayEllipsoid(eye, rd, s0.xyz, s1.xyz, m);
        if (s2.y > 0.0) {
            inner = xrayEllipsoid(eye, rd, s0.xyz, s1.xyz * s2.y, m);
        }
    }
    if (t.y <= t.x || t.y <= 0.0) {
        discard;
    }

    float away = length(world);
    ivec2 px = ivec2(gl_FragCoord.xy);
    float limit = (xrayLimit(px) + xrayTolerance(away)) / away;
    vec2 bone = max(xraySplit(t, limit, away) - xraySplit(inner, limit, away), 0.0);
    if (bone.x + bone.y <= 0.0) {
        discard;
    }

    // how it shows: while the X-ray comes in, the scan passing over it, a hit
    vec3 middle = world * (0.5 * (max(t.x, 0.0) + t.y));
    float h = xrayHeight(body, middle);
    vec2 appear = xrayAppear(body, h);
    float hurt = XRayBodies[body * 2 + 1].x;
    vec2 scan = xrayScan(body, h);
    float density = BONE_DENSITY * s2.z * appear.x * (1.0 + 1.4 * (scan.x + scan.y) + 0.9 * hurt + 2.5 * appear.y) * xrayBehind(px, body);
    fragColor = vec4(exp(-density * bone.x), 1.0, 1.0, exp(-density * bone.y * XRayLook.w));
}
