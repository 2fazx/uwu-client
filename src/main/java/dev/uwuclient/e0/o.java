package dev.uwuclient.e0;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;

public final class o extends v {
   public static final String STARDUST = "Stardust";
   public static final String GLOW = "Glow";
   public final t below = this.number("below", "Below Y", "Light shows only under this height", -10.0, -64.0, 320.0, 1.0, t.j.INTEGER);
   public final t range = this.number("range", "Range", "How far around you light shows", 96.0, 16.0, 160.0, 8.0, t.j.unit(" blocks"));
   public final t lowest = this.number("lowest", "Lowest level", "Dimmer light is left out", 1.0, 1.0, 15.0, 1.0, t.j.INTEGER);
   public final y style = this.section("Look").mode("style", "Style", "A mote of light in every block, or one soft glow", "Stardust", "Stardust", "Glow");
   public final y colours = this.mode("colours", "Colours", "Violet, your accent colour, or a heat map", "Violet", B0.m84());
   public final dev.uwuclient.eb.k.v flow = this.bool("flow", "Flow", "The light streams out from where it comes from", true);
   public final t size = this.number("size", "Size", "How large the motes are", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t brightness = this.number("brightness", "Brightness", "How strongly the light shows", 0.85, 0.2, 1.0, 0.05, t.j.PERCENT);
   public final t glow = this.number("glow", "Glow", "How far bright light glows round it", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);

   public o() {
      super("light_debug", "Light Debug", "Light in the open blocks below you, through walls", "lightbulb", dev.uwuclient.eb.b.WORLD);
   }

   @Override
   protected void onEnable() {
      p.enabled();
   }

   @Override
   protected void onDisable() {
      p.disabled();
   }
}
