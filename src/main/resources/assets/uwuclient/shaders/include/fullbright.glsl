#version 330

// Fullbright's lamps (see dev.uwuclient.fullbright.LampRenderer). Positions are camera-relative, like the rest of the
// world; sizes in blocks. Keep in sync with LampRenderer#writeFrame.

layout(std140) uniform UwuClientFullbright {
    mat4 FbViewProj;  // camera-relative position -> clip space
    mat4 FbInverse;   // clip space -> camera-relative position
    vec4 FbScreen;    // xy = framebuffer size (px), z = how far from the older light field to the newer (0..1), w = seconds
    vec4 FbFieldA;    // the older field: xyz = its first cell (camera-relative), w = 1 if it counts
    vec4 FbFieldB;    // the newer field
    vec4 FbStreet;    // rgb = the light of the street lamps, w = how strongly lamps light the world
    vec4 FbCave;      // rgb = the light of the lamps under the ground, w = glow
    vec4 FbRight;     // xyz = the camera's right (world), w = how light it stays between lamps
    vec4 FbUp;        // xyz = the camera's up (world)
    vec4 FbSpare;
};
