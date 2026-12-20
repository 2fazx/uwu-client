#version 330

#moj_import <uwuclient:xray.glsl>
#moj_import <uwuclient:xray_bones.glsl>

// The bones of every X-rayed body (see dev.uwuclient.xray.XRayRenderer): per body, per solid of bone, a box around it (36
// vertices) in the space of the part it rides on, placed as that part is posed. Only the box is rasterised; what the
// ray through each of its pixels meets of the bone is worked out in xray_bones.fsh.

out vec3 canon;
out vec3 world;
flat out vec3 eye;
flat out vec3 centre;
flat out vec3 axisX;
flat out vec3 axisY;
flat out vec3 axisZ;
flat out vec3 halfSize;
flat out int solid;
flat out int body;

// Corner i (0..35) of a cube from -1 to 1: six faces, two triangles each. The winding does not matter: the shader
// decides which side of the box a pixel is on.
vec3 cubeCorner(int i) {
    int face = i / 6;
    int k = i - face * 6;
    int corner = k < 3 ? k : (k == 3 ? 0 : k - 2);
    vec2 uv = vec2(corner == 1 || corner == 2 ? 1.0 : -1.0, corner >= 2 ? 1.0 : -1.0);
    int axis = face >> 1;
    float s = (face & 1) == 0 ? 1.0 : -1.0;
    return axis == 0 ? vec3(s, uv.x, uv.y) : axis == 1 ? vec3(uv.y, s, uv.x) : vec3(uv.x, uv.y, s);
}

void main() {
    int perBody = SOLIDS * 36;
    body = gl_VertexID / perBody;
    int v = gl_VertexID - body * perBody;
    solid = v / 36;
    int corner = v - solid * 36;

    vec4 s0 = XRaySolids[solid * 4];
    vec4 s1 = XRaySolids[solid * 4 + 1];
    vec4 s2 = XRaySolids[solid * 4 + 2];
    vec4 s3 = XRaySolids[solid * 4 + 3];
    int part = int(s1.w + 0.5);
    vec4 view = XRayEyes[body * PARTS + part];
    // a part that does not show, or a small bone of a body too far away for it, collapses to nothing
    if (view.w < 0.5 || s2.w > XRayBodies[body * 2 + 1].w + 0.5) {
        gl_Position = vec4(0.0, 0.0, 2.0, 1.0);
        return;
    }
    eye = view.xyz;

    if (int(s0.w + 0.5) == CAPSULE) {
        vec3 d = s1.xyz - s0.xyz;
        float len = length(d);
        axisX = len > 1.0e-4 ? d / len : vec3(0.0, 1.0, 0.0);
        vec3 helper = abs(axisX.y) < 0.9 ? vec3(0.0, 1.0, 0.0) : vec3(1.0, 0.0, 0.0);
        axisY = normalize(cross(helper, axisX));
        axisZ = cross(axisX, axisY);
        centre = (s0.xyz + s1.xyz) * 0.5;
        halfSize = vec3(len * 0.5 + s2.x, s2.x, s2.x);
    } else {
        mat3 m = xrayRotation(s3);
        axisX = m[0];
        axisY = m[1];
        axisZ = m[2];
        centre = s0.xyz;
        halfSize = s1.xyz;
    }
    // a little larger than the bone, so its rasterised outline never cuts into it
    halfSize = halfSize * 1.02 + 0.03;

    vec3 c = cubeCorner(corner);
    canon = centre + axisX * (c.x * halfSize.x) + axisY * (c.y * halfSize.y) + axisZ * (c.z * halfSize.z);
    world = (XRayParts[body * PARTS + part] * vec4(canon, 1.0)).xyz;
    gl_Position = XRayViewProj * vec4(world, 1.0);
}
