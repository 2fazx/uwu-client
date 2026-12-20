#version 330

// The skeleton itself (see dev.uwuclient.xray.XRayBones), the same for every body: SOLIDS solids of bone, four rows each,
// then the simple skeleton of the Wire style, LINES lines and JOINTS joints, two rows each. The counts are defines of
// the pipelines (XRayPipelines).
//
// A solid: [0] xyz = a (a capsule's start, an ellipsoid's middle), w = kind; [1] xyz = b (a capsule's end, an
// ellipsoid's radii), w = the part it rides on; [2] x = radius, y = hollow (the share of it that holds no bone), z = how
// dense it is, w = 1 for small bones (drawn only when the body is near); [3] the quaternion that turns an ellipsoid.
// A line: [0] xyz = one end, w = its part; [1] the other end and its part. A joint: [0] xyz, w = its part; [1] x = its
// size (skin pixels), y = 1 for a ring (the head).

layout(std140) uniform UwuClientXRayBones {
    vec4 XRaySolids[SOLIDS * 4];
    vec4 XRaySkeleton[(LINES + JOINTS) * 2];
};
