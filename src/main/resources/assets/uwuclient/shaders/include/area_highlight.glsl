#version 330

// Area highlights (see dev.uwuclient.highlight.AreaRenderer). Positions are camera-relative, like the rest of the world;
// sizes are in blocks. Keep the layout in sync with AreaRenderer.

layout(std140) uniform UwuClientAreaHighlight {
    mat4 AreaViewProj;   // camera-relative position -> clip space
    mat4 AreaInverse;    // clip space -> camera-relative position
    vec4 AreaScreen;     // xy = framebuffer size (px), z = radians per pixel (vertically), w = the morph from A (0) to B (1), eased
    vec4 AreaRect;       // the part of the screen to cover (NDC x0, y0, x1, y1)
    vec4 AreaGridA;      // shape A: xy = camera-relative x, z of its grid's corner, z = blocks per grid point, w = 1 if there is one
    vec4 AreaExtentA;    // xy = grid points across (x, z), zw = the grid's size in blocks
    vec4 AreaGridB;      // shape B (the one A turns into), the same
    vec4 AreaExtentB;
    vec4 AreaShapes;     // x = how far A grows out of nothing (blocks), y = the same for B, z = the empty margin round a grid, w = seconds
    vec4 AreaPlate;      // x = the plate's height (camera-relative y), y = through walls (0..1), z = 1 if there is a plate, w = the top of its ground
    vec4 AreaFlat;       // x = 1 for the flat style (a plate at one height instead of the terrain), y = its height (camera-relative y)
    vec4 AreaLook;       // x = fill, y = glow, z = half the rim's width (blocks), w = opacity
    vec4 AreaFirst;      // the palette's first colour (rgb)
    vec4 AreaSecond;     // its second: the main colour
    vec4 AreaAccent;     // its accent
};
