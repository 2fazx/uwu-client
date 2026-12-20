package dev.uwuclient.o.i;

import net.minecraft.class_634;
import net.minecraft.class_640;

public final class h extends q {
   public h() {
      super("ping", "Ping", "Your connection to the server", "wifi", 0.0, 0.0);
   }

   private static int latency(dev.uwuclient.o.t var0) {
      class_634 var1 = var0.mc.method_1562();
      if (var1 != null && var0.player != null) {
         class_640 var2 = var1.method_2871(var0.player.method_5667());
         return var2 == null ? -1 : var2.method_2959();
      } else {
         return -1;
      }
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      if (var1.mc.method_1496()) {
         return "Local";
      } else {
         int var2 = latency(var1);
         return var2 < 0 ? "—" : Integer.toString(var2);
      }
   }

   @Override
   protected String sample() {
      return "24";
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      return var1.live() && var1.mc.method_1496() ? null : "ms";
   }

   @Override
   protected int valueColor(dev.uwuclient.o.t var1) {
      int var2 = var1.live() ? latency(var1) : 24;
      return var2 > 180 && !var1.mc.method_1496() ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.TEXT;
   }
}
