package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;

public final class w extends q {
   private final dev.uwuclient.eb.k.y unit = this.mode("unit", "Unit", null, "Blocks/s", new String[]{"Blocks/s", "km/h"});

   public w() {
      super("speed", "Speed", "How fast you are moving", "trending-up", 0.0, 0.0);
   }

   private boolean kmh() {
      return this.unit.is("km/h");
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      float var2 = B0.m202() * (this.kmh() ? 3.6F : 1.0F);
      return String.format(Locale.ROOT, this.kmh() ? "%.1f" : "%.2f", var2);
   }

   @Override
   protected String sample() {
      return this.kmh() ? "20.2" : "5.61";
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      return this.kmh() ? "km/h" : "b/s";
   }
}
