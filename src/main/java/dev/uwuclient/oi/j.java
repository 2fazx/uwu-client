package dev.uwuclient.oi;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import dev.uwuclient.ey.d;

public final class j extends v {
   public final y style = this.mode("style", "Style", "How your aura looks", z.ORBIT.displayName, z.names());
   public final y palette = this.section("Look").mode("palette", "Palette", "The colours of the aura", "Accent", s.names()).renamed(s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t size = this.number("size", "Size", "How far the aura reaches around you", 1.0, 0.6, 1.6, 0.05, t.j.PERCENT);
   public final t speed = this.number("speed", "Speed", "How lively it moves", 1.0, 0.25, 2.5, 0.05, t.j.MULTIPLIER);
   public final t glow = this.number("glow", "Glow", "A soft halo of light around every light", 0.65, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v firstPerson = this.section("Visibility")
      .bool("first_person", "In first person", "See your aura from your own eyes too", false);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Auras around other players too", false);

   public j() {
      super("aura", "Aura", "Soft light that lives around you", "sparkles", b.COSMETICS);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   public z auraStyle() {
      return z.of(this.style.get());
   }

   @Override
   protected void onEnable() {
      u.gather();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
