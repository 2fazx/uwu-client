package dev.uwuclient.ou;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import dev.uwuclient.ey.d;

public final class v extends dev.uwuclient.eb.v {
   public static final String ORBIT = "Orbit";
   public static final String GHOSTS = "Ghosts";
   public static final String CIRCLE = "Circle";
   public static final String MARKER = "Marker";
   public static final String CRYSTALS = "Crystals";
   public static final String SQUARE = "Square";
   public static final String HELIX = "Helix";
   public static final String FOCUS = "Focus";
   public static final String PULSE = "Pulse";
   public static final String SPARKLES = "Sparkles";
   public final y style = this.section("Look")
      .mode(
         "style",
         "Style",
         "How the light moves around them",
         "Orbit",
         "Orbit",
         "Ghosts",
         "Circle",
         "Marker",
         "Crystals",
         "Square",
         "Helix",
         "Focus",
         "Pulse",
         "Sparkles"
      );
   public final y palette = this.mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t size = this.number("size", "Size", "How far around them the light moves", 1.0, 0.6, 1.6, 0.05, t.j.MULTIPLIER);
   public final t speed = this.number("speed", "Speed", "How fast it moves", 1.0, 0.25, 2.0, 0.05, t.j.MULTIPLIER);
   public final t glow = this.number("glow", "Glow", "A soft halo of light around it", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v hits = this.bool("hits", "Hit flash", "A bright pulse whenever they take a hit", true);
   public final dev.uwuclient.eb.k.v players = this.section("Targets").bool("players", "Players", "Players you fight", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Mobs you fight", true);
   public final dev.uwuclient.eb.k.v aim = this.bool("aim", "Aim lock", "Also mark whoever you aim at, before the first hit", false);
   public final t hold = this.number("hold", "Hold time", "How long the mark stays after your last hit", 5.0, 1.0, 15.0, 0.5, t.j.unit("s"));
   public final dev.uwuclient.eb.k.v walls = this.bool("walls", "Through walls", "Keep them softly marked behind blocks", false);

   public v() {
      super("target_esp", "Target ESP", "A clean animation of light around your target", "target", b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   @Override
   protected void onDisable() {
      h.clear();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
