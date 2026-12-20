#version 330

// Target ESP (see dev.uwuclient.targetesp.TargetEsp). Positions are camera-relative, like the rest of the world; sizes
// are in blocks. Keep the limits in sync with TargetEsp.

#define MAX_MARKS 4
#define MARK_VEC4S 16

layout(std140) uniform UwuClientTargetEsp {
    mat4 EspViewProj;  // camera-relative position -> clip space
    mat4 EspInverse;   // clip space -> camera-relative position
    vec4 EspScreen;    // xy = framebuffer size (px), z = marks, w = the style clock (seconds, for twinkles)
    vec4 EspRight;     // xyz = the camera's right, w = how much of a mark shows through blocks (0 = nothing)
    vec4 EspUp;        // xyz = the camera's up
    vec4 EspFirst;     // the palette's first colour
    vec4 EspSecond;    // its second colour
    vec4 EspAccent;    // its accent
    // per mark (see TargetEsp#write):
    //   [0] xyz = the middle of the body, w = its radius (the ring's, for Circle)
    //   [1] x = half the height of the body, y = opacity, z = hit pulse (0..1), w = glow (0..1)
    //   [2] x = lock-on (0..1), y = letting go (0..1), z = seed (0..1), w = size
    //   [3..15] the style's own
    vec4 EspMarks[MAX_MARKS * MARK_VEC4S];
};

const float TAU = 6.28318530718;

vec4 espMark(int mark, int i) {
    return EspMarks[mark * MARK_VEC4S + i];
}

// The palette at a point around a loop (turns): three soft lobes, the accent a little quieter.
vec3 espPalette(float turns) {
    float a = turns * TAU;
    vec3 w = max(vec3(cos(a), cos(a - TAU / 3.0), cos(a + TAU / 3.0)), 0.0);
    w *= w * vec3(1.0, 1.0, 0.75);
    return (EspFirst.rgb * w.x + EspSecond.rgb * w.y + EspAccent.rgb * w.z) / (w.x + w.y + w.z);
}

// One of the palette's colours: 0 first, 1 second, 2 accent.
vec3 espColour(int i) {
    return i == 0 ? EspFirst.rgb : i == 1 ? EspSecond.rgb : EspAccent.rgb;
}

// Corner of vertex i (0..5) of a quad made of two triangles, in -1..1.
vec2 espCorner(int i) {
    return vec2(i == 1 || i == 2 || i == 4 ? 1.0 : -1.0, i == 2 || i == 4 || i == 5 ? 1.0 : -1.0);
}

// A point on a quad that always faces the camera.
vec3 espBillboard(vec3 centre, vec2 corner, float halfSize) {
    return centre + (EspRight.xyz * corner.x + EspUp.xyz * corner.y) * halfSize;
}
