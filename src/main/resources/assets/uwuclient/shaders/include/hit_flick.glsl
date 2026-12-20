#version 330

// Hit Flick (see dev.uwuclient.hitflick.FlickRenderer). Positions are camera-relative, like the rest of the world; sizes are
// in blocks. What a quad is comes with its vertices (Head.w): keep the kinds in sync with FlickGeometry.

#define KIND_LINE 0
#define KIND_BEAD 1
#define KIND_RING 2

layout(std140) uniform UwuClientFlick {
    mat4 FlickViewProj;  // camera-relative position -> clip space
    mat4 FlickInverse;   // clip space -> camera-relative position
    vec4 FlickScreen;    // xy = size of the target (px), z = time (s), w = glow (0..1)
    vec4 FlickRight;     // xyz = the camera's right in the world, w = pixels per block at a distance of one block
    vec4 FlickUp;        // xyz = the camera's up in the world, w = 1 with Reduce motion
    vec4 FlickFirst;     // the palette's first colour
    vec4 FlickSecond;    // its second colour
    vec4 FlickAccent;    // its accent
    vec4 FlickDanger;    // the colour of a flight into danger
    vec4 FlickLimits;    // x = widest line (px of radius), y = furthest glow (px), z = thinnest line (px), w = near fade (blocks)
};
