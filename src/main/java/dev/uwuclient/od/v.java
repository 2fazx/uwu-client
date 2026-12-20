package dev.uwuclient.od;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.et.s;

public final class v extends dev.uwuclient.eb.v {
   public static final String RADIOGRAPH = "Radiograph";
   public static final String NEON = "Neon";
   public static final String WIRE = "Wire";
   public final dev.uwuclient.eb.k.y style = this.section("Look").mode("style", "Style", "How the bones are shown", "Radiograph", "Radiograph", "Neon", "Wire");
   public final dev.uwuclient.eb.k.y palette = this.mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final t glow = this.number("glow", "Glow", "A soft light around the bones", 0.55, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t skin = this.number("skin", "Skin", "How much of their skin still shows through the film", 0.08, 0.0, 0.6, 0.02, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v scan = this.bool("scan", "Scan", "Now and then a line of light sweeps down over them", true);
   public final dev.uwuclient.eb.k.v self = this.section("Who").bool("self", "You", "Your own bones, in third person", true);
   public final dev.uwuclient.eb.k.v players = this.bool("players", "Other players", "Everyone else around you", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Zombies, piglins and others shaped like a player", false);
   public final dev.uwuclient.eb.k.v walls = this.bool("walls", "Through walls", "Their bones stay softly visible behind blocks", false);

   public v() {
      super("xray", "X-Ray", "See the bones of every player", "bone", dev.uwuclient.eb.b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
      this.skin.visibleWhen(() -> this.style.is("Radiograph"));
   }

   public int styleIndex() {
      return Math.max(0, this.style.modes().indexOf(this.style.get()));
   }

   @Override
   protected void onEnable() {
      b.moduleChanged(true);
   }

   @Override
   protected void onDisable() {
      b.moduleChanged(false);
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return dev.uwuclient.ey.d.of(this);
   }
}
