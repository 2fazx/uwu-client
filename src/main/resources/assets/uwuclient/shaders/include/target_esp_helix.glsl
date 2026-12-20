#version 330

// Helix's strands (see target_esp_helix.vsh), shared by its two shaders. Import after uwuclient:target_esp.glsl.

// keep in sync with TargetEsp.HELIX_SEGMENTS and EspLook.HELIX_TURNS
#define SEGMENTS 64
#define TURNS 1.2
// how close to the camera a strand may come before that piece of it is left out (blocks)
#define HELIX_NEAR 0.15
// how many pieces either side of its own a pixel is weighed against (see target_esp_helix.fsh)
#define AROUND 4

// A point on strand k of a mark at t along it (0 at the feet, 1 over the head), camera-relative.
vec3 helixPoint(int mark, int k, float t) {
    vec4 body = espMark(mark, 0);
    vec4 path = espMark(mark, 3);
    vec4 form = espMark(mark, 4);
    float a = t * TURNS * TAU - path.x + float(k) * 3.14159265;
    return body.xyz + vec3(cos(a) * path.w, form.z + t * form.w, sin(a) * path.w);
}

// Where strand k is on the screen at the start of piece i (pixels), and how far ahead of the camera (clip w).
vec3 helixPixel(int mark, int k, int i) {
    vec4 clip = EspViewProj * vec4(helixPoint(mark, k, float(i) / float(SEGMENTS)), 1.0);
    return vec3((clip.xy / max(clip.w, HELIX_NEAR) * 0.5 + 0.5) * EspScreen.xy, clip.w);
}

// The last piece the strands have grown to (they grow up the body while locking on).
int helixGrown(int mark) {
    return min(int(espMark(mark, 3).y * float(SEGMENTS)), SEGMENTS - 1);
}

// Pixels per block one block ahead of the camera.
float helixFocal() {
    vec4 up = EspViewProj * vec4(EspUp.xyz, 0.0);
    return length(up.xy * EspScreen.xy) * 0.5;
}

// How far a pixel is from the piece between the screen points a and b (pixels), and where along it the nearest point
// is (0..1). A piece at the camera is never near.
vec2 helixNearest(vec3 a, vec3 b, vec2 pixel) {
    if (min(a.z, b.z) < HELIX_NEAR) {
        return vec2(1.0e9, 0.0);
    }
    vec2 ab = b.xy - a.xy;
    float l = dot(ab, ab);
    float h = l > 1.0e-6 ? clamp(dot(pixel - a.xy, ab) / l, 0.0, 1.0) : 0.0;
    // past an end, exactly that end: two pieces that meet there then measure the same distance
    vec2 closest = h <= 0.0 ? a.xy : h >= 1.0 ? b.xy : a.xy + ab * h;
    return vec2(length(pixel - closest), h);
}
