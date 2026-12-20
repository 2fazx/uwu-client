package dev.uwuclient.e3;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;

public final class l extends v {
   public static final String FLAMES = "Flames";
   public static final String PIXEL = "Pixel";
   public static final String GLOW = "Glow";
   public static final String RESIST_NORMAL = "Normal";
   public static final String RESIST_CALM = "Calm";
   public static final String RESIST_HIDE = "Hide";
   public final y style = this.section("Look").mode("style", "Style", "Soft flames, pixel fire, or only a glow", "Flames", "Flames", "Pixel", "Glow");
   public final y palette = this.mode("palette", "Palette", "The colours of the fire", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t height = this.number("height", "Height", "How far up the screen the flames reach", 0.3, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t opacity = this.number("opacity", "Opacity", "How much of the world shows through them", 0.85, 0.2, 1.0, 0.05, t.j.PERCENT);
   public final t speed = this.number("speed", "Animation speed", "How fast the flames flicker and rise (0 = still)", 1.0, 0.0, 3.0, 0.05, t.j.MULTIPLIER);
   public final t embers = this.section("Animations").number("embers", "Embers", "Sparks that drift up from the flames", 1.0, 0.0, 2.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v haze = this.bool("haze", "Heat haze", "The air above the flames shimmers", true);
   public final dev.uwuclient.eb.k.v flare = this.bool("flare", "Flare", "The flames flare up each time the fire hurts you", true);
   public final dev.uwuclient.eb.k.v sway = this.bool("sway", "Sway", "They lean and trail as you move and turn", true);
   public final y resistance = this.section("Situations")
      .mode("resistance", "Fire Resistance", "While the fire cannot hurt you", "Calm", "Normal", "Calm", "Hide");
   public final dev.uwuclient.eb.k.v ground = this.section("In the world").bool("ground", "Ground fire", "Fire on the ground burns low, in the palette", true);
   public final t groundHeight = this.number("ground_height", "Ground height", "How high fire on the ground burns", 0.3, 0.15, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v world = this.bool("world", "Burning mobs", "Players and mobs burn in the palette too", true);

   public l() {
      super("low_fire", "Low Fire", "Low, soft flames in the uwu client colours", "flame", b.PLAYER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
      this.haze.visibleWhen(() -> !this.style.is("Glow"));
      this.groundHeight.visibleWhen(this.ground::enabled);
   }
}
