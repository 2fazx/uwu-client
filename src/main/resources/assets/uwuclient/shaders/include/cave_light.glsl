#version 330

// Cave Analyzer (see dev.uwuclient.cave.CaveRenderer). Positions are camera-relative, in blocks. Keep the block in sync with
// CaveFrame#write.

layout(std140) uniform UwuClientCaveLight {
    mat4 ClViewProj;        // camera-relative position -> clip space
    mat4 ClInverse;         // clip space -> camera-relative position
    vec4 ClScreen;          // xy = size of the screen (px), zw = size of the haze's layer
    vec4 ClTime;            // x = time (s), y = the tick now, with the part of a tick (mod 65536), z = how many pixels a block is, a
                            // block away, w = how far the light has come up (0..1)
    vec4 ClOrigin;          // xyz = where the motes' positions count from; w = caves have light (1) or only what was dug (0)
    vec4 ClCentre;          // xyz = you; w = range (blocks)
    vec4 ClHeights;         // x = the highest and y = the lowest height caves show at, camera-relative; z = how far around you every
                            // small cube has a mote of its own (blocks), w = only behind rock (1)
    vec4 ClLook;            // x = strength, y = size, z = flow (1), w = style (0 stardust, 1 glow)
    vec4 ClDug;             // rgb = the colour of what was dug, w = colours go by depth (1)
    vec4 ClWater;           // rgb, w = daylight where you are (0..1)
    vec4 ClLava;            // rgb
    vec4 ClPalette[16];     // the colour of each level
};

// Distances are kept in a depth layer: 0 here .. 1 infinitely far.
float cl_pack(float away) {
    return away / (away + 32.0);
}

float cl_unpack(float kept) {
    return 32.0 * kept / max(1.0 - kept, 1.0e-5);
}

vec3 cl_palette(float level) {
    float l = clamp(level, 0.0, 15.0);
    int i = int(floor(l));
    int j = min(i + 1, 15);
    return mix(ClPalette[i].rgb, ClPalette[j].rgb, l - float(i));
}

// A colour made more vivid, for glows: a light core in a saturated glow reads as light.
vec3 cl_vivid(vec3 c) {
    float luma = dot(c, vec3(0.299, 0.587, 0.114));
    return clamp(mix(vec3(luma), c, 1.45), 0.0, 1.0);
}

// How far away a point of the scene is (blocks), from its depth; the sky is far away.
float cl_away(float depth, vec2 at) {
    if (depth >= 1.0) {
        return 1.0e5;
    }
    vec4 scene = ClInverse * vec4(at * 2.0 - 1.0, depth * 2.0 - 1.0, 1.0);
    return length(scene.xyz / scene.w);
}
