#version 330

// Backtrack's ghosts (see dev.uwuclient.backtrack.Ghosts): where held targets really are. Positions are relative to the
// camera, sizes in blocks, times in seconds. Keep the limits and the layout in sync with GhostRenderer.

#define MAX_GHOSTS 8
#define TRAIL 12

layout(std140) uniform UwuClientGhost {
    mat4 GhostClip;        // position (relative to the camera) -> clip space
    mat4 GhostInverse;     // clip space -> position (rebuilds the scene and the ghosts from their depth)
    vec4 GhostScreen;      // xy = framebuffer size (px), z = time (s), w = pixels per 1080p pixel
    vec4 GhostBody;        // rgb = the veil of its body, w = how dense the veil is
    vec4 GhostRim;         // rgb = the light along its edge, w = how bright
    vec4 GhostGlow;        // rgb = its glow where it is, w = how much it glows (0..1)
    vec4 GhostTail;        // rgb = its glow where its motion blur ends, w = moments drawn
    vec4 GhostLight;       // x = daylight (0 night .. 1 day), y = 1 with a mask of your hands, zw = the glow's size (px)
    // per ghost: [2i] xyz = its feet, w = its height (blocks); [2i + 1] x = how visible (0..1), y = a random seed
    vec4 GhostBodies[MAX_GHOSTS * 2];
    // per ghost and moment of its motion blur: xyz = where it was then, from where it is now; w = how long ago (0..1)
    vec4 GhostTrail[MAX_GHOSTS * TRAIL];
};
