package dev.uwuclient.c;

public final class a extends dev.uwuclient.eb.v implements i {
   public static final String FRAME = "Frame";
   public static final String BOX = "Box";
   public static final String CORNERS = "Corners";
   public static final String HEALTH = "Health";
   public static final String TEAM = "Team";
   public static final String FRIENDS_OWN = "Own colour";
   public static final String FRIENDS_HIDE = "Hide";
   public static final String FRIENDS_NORMAL = "Like others";
   public static final String LINE = "Line";
   public static final String ARROW = "Arrow";
   public final dev.uwuclient.eb.k.y style = this.section("Look")
      .mode("style", "Style", "A frame on your screen, a box around them, or its corners", "Frame", "Frame", "Box", "Corners");
   public final dev.uwuclient.eb.k.y colours = this.mode(
         "colours", "Colours", "A palette, or warmer as their health drops, or their team's colour", "Accent", colourModes()
      )
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.t fill = this.number(
      "fill", "Fill", "A soft tint inside the box, stronger at its edges", 0.2, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t glow = this.number(
      "glow", "Glow", "A soft halo of light around the lines", 0.6, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t width = this.number("width", "Line width", null, 1.75, 1.0, 4.0, 0.25, dev.uwuclient.eb.k.t.j.unit(" px"));
   public final dev.uwuclient.eb.k.v health = this.section("Info").bool("health", "Health bar", "A slim bar beside each frame", true);
   public final dev.uwuclient.eb.k.v distance = this.bool("distance", "Distance", "How far away they are, under them", true);
   public final dev.uwuclient.eb.k.v names = this.bool("names", "Names", "Their name under them (Name Tags already shows it above)", false);
   public final dev.uwuclient.eb.k.v tracers = this.section("Tracers").bool("tracers", "Tracers", "Which way every player is, from your crosshair", true);
   public final dev.uwuclient.eb.k.y tracerStyle = this.mode(
      "tracer_style", "Style", "A line to each player, or a small arrow", "Line", new String[]{"Line", "Arrow"}
   );
   public final dev.uwuclient.eb.k.t arrowDistance = this.number(
      "arrow_distance", "Arrow distance", "How far from your crosshair they sit", 64.0, 24.0, 240.0, 4.0, dev.uwuclient.eb.k.t.j.unit(" px")
   );
   public final dev.uwuclient.eb.k.t arrowSize = this.number("arrow_size", "Arrow size", null, 14.0, 8.0, 28.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" px"));
   public final dev.uwuclient.eb.k.y friends = this.section("Who")
      .mode("friends", "Friends", "Your friends in a colour of their own, left out, or like anyone", "Own colour", "Own colour", "Hide", "Like others");
   public final dev.uwuclient.eb.k.w friendColor = this.color("friend_color", "Friend colour", null, -8523576, false);
   public final dev.uwuclient.eb.k.v invisible = this.bool("invisible", "Invisible players", "Also players who drank invisibility", true);
   public final dev.uwuclient.eb.k.y walls = this.section("Visibility")
      .mode("walls", "Behind blocks", "How players behind blocks show", "Soft", "Soft", "Bright", "Hide");
   public final dev.uwuclient.eb.k.t range = this.number(
      "range", "Range", "How far away players still show", 128.0, 16.0, 256.0, 8.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );

   public a() {
      super("player_esp", "Player ESP", "Every player around you, through walls", "user-round-search", dev.uwuclient.eb.b.RENDER);
      this.color.visibleWhen(() -> this.colours.is("Custom"));
      this.fill.visibleWhen(() -> !this.style.is("Frame"));
      this.health.visibleWhen(() -> this.style.is("Frame"));
      this.friendColor.visibleWhen(() -> this.friends.is("Own colour"));
      this.tracerStyle.visibleWhen(this.tracers::enabled);
      this.arrowDistance.visibleWhen(this::arrows);
      this.arrowSize.visibleWhen(this::arrows);
   }

   boolean arrows() {
      return this.tracers.enabled() && this.tracerStyle.is("Arrow");
   }

   private static String[] colourModes() {
      String[] var0 = dev.uwuclient.et.s.names();
      String[] var1 = new String[var0.length + 2];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      var1[var0.length] = "Health";
      var1[var0.length + 1] = "Team";
      return var1;
   }

   @Override
   protected void onDisable() {
      d.letGo();
   }

   @Override
   public dev.uwuclient.eb.k.t glow() {
      return this.glow;
   }

   @Override
   public dev.uwuclient.eb.k.t fill() {
      return this.fill;
   }

   @Override
   public dev.uwuclient.eb.k.y walls() {
      return this.walls;
   }

   @Override
   public dev.uwuclient.eb.k.v tracers() {
      return this.tracers;
   }
}
