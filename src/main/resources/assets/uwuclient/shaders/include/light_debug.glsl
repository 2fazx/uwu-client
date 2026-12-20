#version 330

// Light Debug (see dev.uwuclient.lightdebug.LightRenderer). Positions are camera-relative, in blocks. Keep the block in sync
// with LightFrame#write.

layout(std140) uniform UwuClientLightDebug {
    mat4 LdViewProj;        // camera-relative position -> clip space
    mat4 LdInverse;         // clip space -> camera-relative position
    vec4 LdScreen;          // xy = size of the target (px), z = time (s), w = the scanner's tick now, with the part of a tick (mod 65536)
    vec4 LdOrigin;          // xyz = where the motes' positions count from, camera-relative; w = the height light shows under, camera-relative
    vec4 LdCentre;          // xyz = you (the middle of the range), camera-relative; w = how many pixels a block is, a block away
    vec4 LdView;            // x = range (blocks), y = how far the light has spread out from you (blocks), z = lowest level shown,
                            // w = style (0 stardust, 1 glow)
    vec4 LdLook;            // x = brightness, y = glow, z = size, w = flow (1 on)
    vec4 LdExtra;           // x = how bright the spreading front is, y = strength of what lies in plain sight
    vec4 LdPalette[16];     // the colour of each level
};

// The colour of a level, between levels blended.
vec3 ld_levelColour(float level) {
    float l = clamp(level, 0.0, 15.0);
    int i = int(floor(l));
    int j = min(i + 1, 15);
    return mix(LdPalette[i].rgb, LdPalette[j].rgb, l - float(i));
}

// A colour made more vivid, for glows: a light core in a saturated glow reads as light.
vec3 ld_vivid(vec3 c) {
    float luma = dot(c, vec3(0.299, 0.587, 0.114));
    return clamp(mix(vec3(luma), c, 1.45), 0.0, 1.0);
}
