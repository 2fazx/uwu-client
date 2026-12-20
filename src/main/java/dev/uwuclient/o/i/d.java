package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;

public final class d extends q {
   private static final int BARS = 16;
   private static final float PITCH = 2.1F;
   private static final float BAR = 1.3F;
   private final dev.uwuclient.eb.k.v graph = this.bool("graph", "Frame graph", "A tiny live graph of recent frame times", true);

   public d() {
      super("fps", "FPS", "Frames per second, with a live frame graph", "activity", 0.0, 0.0);
      this.enabledByDefault();
   }

   @Override
   protected String value(dev.uwuclient.o.t var1) {
      return Integer.toString(B0.m198());
   }

   @Override
   protected String sample() {
      return Integer.toString(Math.max(1, B0.m198()));
   }

   @Override
   protected String label(dev.uwuclient.o.t var1) {
      return "FPS";
   }

   @Override
   protected float extraWidth(dev.uwuclient.o.t var1) {
      return this.graph.enabled() ? 32.8F : 0.0F;
   }

   @Override
   protected void renderExtra(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, float var3, float var4) {
      float var5 = 0.0F;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < 16; var7++) {
         var5 += B0.m199(var7);
         var6 = Math.max(var6, B0.m199(var7));
      }

      var5 /= 16.0F;
      float var16 = Math.max(Math.max(var5 * 2.0F, var6), 1.0E-4F);
      float var8 = var4 * 0.5F;
      float var9 = var4 * 0.25F;

      for (int var10 = 0; var10 < 16; var10++) {
         float var11 = B0.m199(15 - var10);
         float var12 = Math.max(1.5F, var8 * Math.min(1.0F, var11 / var16));
         float var13 = var5 > 0.0F ? Math.max(0.0F, Math.min(1.0F, (var11 / var5 - 1.25F) * 1.5F)) : 0.0F;
         int var14 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK, var13);
         var1.roundRect(var3 + var10 * 2.1F, var9 + var8 - var12, 1.3F, var12, 0.65F, dev.uwuclient.er.v.withAlpha(var14, 0.45F + 0.55F * (var10 + 1) / 16.0F));
      }
   }
}
