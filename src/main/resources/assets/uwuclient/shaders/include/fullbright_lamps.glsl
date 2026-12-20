#version 330

// Fullbright's lamps, one uniform block per draw (see dev.uwuclient.fullbright.LampRenderer#lamps). Keep the limit in sync.

#define FB_LAMPS 128

layout(std140) uniform FullbrightLamps {
    // per lamp: [0] xyz = origin (camera-relative), w = turn about Y (radians)
    //           [1] x = scale across, y = scale up, z = how bright its heads glow (0..1), w = 1 under the ground
    //           [2] x = block light, y = sky light where it shines (0..1), z = seed (0..1)
    //           [3] spare
    vec4 LampData[FB_LAMPS * 4];
};
