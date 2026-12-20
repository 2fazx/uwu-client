#version 330

#moj_import <uwuclient:xray.glsl>

// The film of an X-rayed body (see xray_film.vsh): every layer of its surface (front and back, skin, clothes, armour)
// holds back a little light, more where you look along it (as a thin sheet seen edge-on), so the body shows as a soft
// shape that is brighter at its edges and where parts overlap. Skin, clothes, a cape and wings go into the film's
// channel, armour into its own (it shows denser, like metal). A surface is only where its texture is.
//
// With DEPTH, only the front-most surface is written into X-Ray's own depth, where it is what the scene shows: there,
// bone may be seen through the body.

uniform sampler2D Sampler0;

in vec2 texCoord0;
in vec3 world;
in vec3 normal;
flat in int body;
flat in int material;

out vec4 fragColor;

void main() {
    if (texture(Sampler0, texCoord0).a < 0.1) {
        discard;
    }
    float away = length(world);
    ivec2 px = ivec2(gl_FragCoord.xy);
#ifdef DEPTH
    if (away - xrayDistance(SceneDepthSampler, px) > xrayTolerance(away)) {
        discard;
    }
    // which body this is, for what lies behind it
    fragColor = vec4(float(body + 1) / 255.0, 0.0, 0.0, 1.0);
#else
    if (away > xrayLimit(px) + xrayTolerance(away)) {
        discard;
    }
    float h = xrayHeight(body, world);
    vec2 appear = xrayAppear(body, h);
    if (appear.x <= 0.0 && appear.y <= 0.01) {
        discard;
    }
    float facing = abs(dot(normalize(normal), world / max(away, 1.0e-4)));
    float layer = (material == ARMOUR ? ARMOUR_LAYER : material == FABRIC ? FABRIC_LAYER : FILM_LAYER) / max(facing, 0.22);
    vec2 scan = xrayScan(body, h);
    float hurt = XRayBodies[body * 2 + 1].x;
    layer *= appear.x * (1.0 + 0.9 * (scan.x + scan.y)) * xrayBehind(px, body);
    // the bright part of the film (blue): armour, and a flash when the body is hit
    float bright = (material == ARMOUR ? layer : 0.0) + 0.35 * hurt * appear.x;
    // light across the body (red, as bone): the line of the scan, and the edge while the X-ray comes in
    float light = 0.55 * scan.x * appear.x + 0.8 * appear.y;
    fragColor = vec4(exp(-light), material == ARMOUR ? 1.0 : exp(-layer), exp(-bright), 1.0);
#endif
}
