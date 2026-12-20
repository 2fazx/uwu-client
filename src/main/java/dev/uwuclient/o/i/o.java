package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;

public final class o extends q {
   private final dev.uwuclient.eb.k.v right = this.bool("right", "Right clicks", "Show right clicks next to left clicks", true);

   public o() {
      super("cps", "CPS", "Clicks per second, left and right", "mouse-pointer-click", 0.0, 0.0);
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      return this.right.enabled() ? B0.m197(0) + " · " + B0.m197(1) : Integer.toString(B0.m197(0));
   }

   @Override
   protected String sample() {
      return this.right.enabled() ? "8 · 3" : "8";
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      return "CPS";
   }
}
