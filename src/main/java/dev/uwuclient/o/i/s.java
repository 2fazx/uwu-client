package dev.uwuclient.o.i;

import java.util.Locale;

public final class s extends q {
   private final dev.uwuclient.eb.k.v amount = this.bool("amount", "Show amount", "Used and maximum memory next to the percentage", false);

   public s() {
      super("memory", "Memory", "How much memory the game is using", "memory-stick", 0.0, 0.0);
   }

   private static float usage() {
      Runtime var0 = Runtime.getRuntime();
      return (float)(var0.totalMemory() - var0.freeMemory()) / (float)var0.maxMemory();
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      return Math.round(usage() * 100.0F) + "%";
   }

   @Override
   protected String sample() {
      return this.value(null);
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      if (!this.amount.enabled()) {
         return null;
      } else {
         Runtime var2 = Runtime.getRuntime();
         double var3 = (var2.totalMemory() - var2.freeMemory()) / 1.0737418E9F;
         double var5 = var2.maxMemory() / 1.0737418E9F;
         return String.format(Locale.ROOT, "%.1f / %.1f GB", var3, var5);
      }
   }

   @Override
   protected float extraWidth(dev.uwuclient.o.t var1) {
      return 26.0F;
   }

   @Override
   protected void renderExtra(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, float var3, float var4) {
      float var5 = 26.0F;
      float var6 = 3.5F;
      float var7 = var4 / 2.0F - var6 / 2.0F;
      var1.roundRect(var3, var7, var5, var6, var6 / 2.0F, 654311423);
      float var8 = Math.min(1.0F, usage());
      var1.roundRectGradient(
         var3,
         var7,
         Math.max(var6, var5 * var8),
         var6,
         var6 / 2.0F,
         0.0F,
         dev.uwuclient.e7.w.INDIGO,
         var8 > 0.85F ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.MAGENTA
      );
   }
}
