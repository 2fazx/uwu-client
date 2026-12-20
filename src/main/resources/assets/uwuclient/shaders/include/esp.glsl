#version 330

// ESP (see dev.uwuclient.esp.EspRenderer). Positions are camera-relative, like the rest of the world; widths are in pixels,
// so lines are as fine far away as up close. What a quad is comes with its vertices (PrimA.w): keep the kinds in sync
// with EspBatch.

#define KIND_EDGE 0
#define KIND_FACE 1
#define KIND_TRACER 2
#define KIND_LINE 3
#define KIND_DOT 4
#define KIND_FILL 5
#define KIND_GLOW 6
#define KIND_ARROW 7

layout(std140) uniform UwuClientEsp {
    mat4 EspViewProj;   // camera-relative position -> clip space
    mat4 EspInverse;    // clip space -> camera-relative position
    vec4 EspScreen;     // xy = size of the target (px), z = time (s), w = 1 with Reduce motion
    vec4 EspRight;      // xyz = the camera's right in the world
    vec4 EspUp;         // xyz = the camera's up in the world
    vec4 EspOrigin;     // xy = the middle of the crosshair (px, from the bottom left), z = how long the line to what lies right behind you is (px),
                        // w = how many pixels a block is, a block away (half the height times the projection's vertical scale)
    vec4 EspForward;    // xyz = the way the camera looks
};
