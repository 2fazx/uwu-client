#version 330

#moj_import <uwuclient:target_esp.glsl>
#moj_import <uwuclient:target_esp_helix.glsl>

// Helix (see dev.uwuclient.targetesp.TargetEsp): two strands of light wind up around the body, half a turn apart, from the
// feet to over the head (EspLook#helix). Each strand is SEGMENTS straight pieces, and each piece one quad laid along it
// on the screen, as wide as its glow reaches; target_esp_helix.fsh measures how far each pixel is from the strand. Where
// a strand runs away from you it turns sharply on the screen: a ribbon folds into spikes there, a distance stays clean.
//
// [3] x = how far the strands are turned (radians), y = how far up they reach (0..1), z = where the light running up
//     them is (0..1), w = their distance from the middle of the body (blocks)
// [4] x = half the width of the line, y = reach of the glow, z = where the strands start (up from the middle of the
//     body), w = how far up they run (blocks)
// [5] x = where the flash of the last hit is (0..1 up the strands; outside, none), y = where the colours start (turns)

flat out int mark;
flat out int strand;
flat out int piece;
// pixels per block one block ahead of the camera
flat out float focal;
// the strand on the screen from AROUND pieces before this one to AROUND after: xy in pixels, z = how far ahead
// (clip w; -1 where the strand has no point)
flat out vec3 around[2 * AROUND + 2];

void main() {
    int perStrand = SEGMENTS * 6;
    int perMark = 2 * perStrand;
    mark = gl_VertexID / perMark;
    int v = gl_VertexID - mark * perMark;
    strand = v / perStrand;
    int j = v - strand * perStrand;
    piece = j / 6;
    vec2 corner = espCorner(j - piece * 6);
    focal = helixFocal();
    int last = helixGrown(mark);
    for (int m = 0; m < 2 * AROUND + 2; m++) {
        int i = piece - AROUND + m;
        around[m] = i >= 0 && i <= last + 1 ? helixPixel(mark, strand, i) : vec3(0.0, 0.0, -1.0);
    }
    vec3 a = around[AROUND];
    vec3 b = around[AROUND + 1];
    if (piece > last || min(a.z, b.z) < HELIX_NEAR) {
        // not grown this far yet, or at the camera
        gl_Position = vec4(2.0, 2.0, 2.0, 1.0);
        return;
    }
    vec4 form = espMark(mark, 4);
    // as far as the line (a hit widens it) and its glow reach, and a pixel to fade out in
    float reach = (form.x * 2.2 + form.y) * focal / min(a.z, b.z) + 1.5;
    vec2 ab = b.xy - a.xy;
    float len = length(ab);
    vec2 along = len > 1.0e-3 ? ab / len : vec2(1.0, 0.0);
    vec2 across = vec2(-along.y, along.x);
    // Past its end the piece reaches as far as its glow: there it has the pixels it is as near to as the next piece
    // (they meet there). Behind its start, those belong to the piece before, so it starts right there; unless it is
    // too short on the screen to have a direction.
    float back = len < 1.0 ? reach : 0.0;
    vec2 pixel = (corner.x < 0.0 ? a.xy - along * back : b.xy + along * reach) + across * (corner.y * reach);
    gl_Position = vec4(pixel / EspScreen.xy * 2.0 - 1.0, 0.0, 1.0);
}
