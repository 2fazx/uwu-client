package dev.uwuclient.e7.m;

import dev.uwuclient.f.o;
import dev.uwuclient.loader.api.winter.B0;

public final class s {
   public static final float HEIGHT = 100.0F;
   private static final float CHIP_H = 36.0F;
   private static final float GAP = 6.0F;
   private final dev.uwuclient.f.q module;
   private final dev.uwuclient.ex.z[] hover = new dev.uwuclient.ex.z[o.ALL.size()];
   private final Object[] keys = new Object[o.ALL.size()];
   private final float[] chipX = new float[o.ALL.size()];
   private final dev.uwuclient.ex.z lightX = dev.uwuclient.ex.z.snappy(0.0F);
   private final dev.uwuclient.ex.z lightW = dev.uwuclient.ex.z.snappy(0.0F);
   private final dev.uwuclient.ex.z lightAlpha = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z custom = dev.uwuclient.ex.z.smooth(0.0F);
   private float x;
   private float chipsY;
   private float chipW;
   private boolean interactive;
   private boolean first = true;

   public s(dev.uwuclient.f.q var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hover.length; var2++) {
         this.hover[var2] = dev.uwuclient.ex.z.smooth(0.0F);
         this.keys[var2] = new Object();
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      dev.uwuclient.er.w var6 = var1.canvas;
      this.x = var2;
      this.interactive = var5 && !var1.masked();
      float var7 = var3 + 29.0F - 9.0F;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Placement", var2, var7, 13.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      String var8 = "Where your hand sits: a start, the studio fine-tunes it";
      var6.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, var8, 11.5F, var4 - 90.0F, 0.0F),
         var2,
         var7 + 19.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      int var9 = -1;

      for (int var10 = 0; var10 < o.ALL.size(); var10++) {
         if (this.module.preset.is(o.ALL.get(var10).name())) {
            var9 = var10;
         }
      }

      float var23 = this.custom.target(var9 < 0 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      if (var23 > 0.01F) {
         var6.pushAlpha(var23);
         float var11 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Custom", 10.5F);
         float var12 = var11 + 26.0F;
         float var13 = 22.0F;
         float var14 = var2 + var4 - var12;
         float var15 = var7 - var13 / 2.0F;
         var6.roundRect(var14, var15, var12, var13, var13 / 2.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.16F));
         var6.roundRectOutline(var14, var15, var12, var13, var13 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.55F));
         var6.circle(var14 + 10.0F, var7, 2.5F, dev.uwuclient.e7.w.MAGENTA);
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Custom",
            var14 + 17.0F,
            var7,
            10.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.popAlpha();
      }

      int var24 = o.ALL.size();
      this.chipsY = var3 + 54.0F;
      this.chipW = (var4 - 6.0F * (var24 - 1)) / var24;

      for (int var25 = 0; var25 < var24; var25++) {
         this.chipX[var25] = var2 + var25 * (this.chipW + 6.0F);
      }

      float var26 = this.lightAlpha.target(var9 >= 0 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      if (var9 >= 0) {
         if (this.first || var26 < 0.02F) {
            this.lightX.snap(this.chipX[var9] - var2);
            this.lightW.snap(this.chipW);
         }

         this.lightX.target(this.chipX[var9] - var2);
         this.lightW.target(this.chipW);
      }

      this.first = false;
      float var27 = var2 + this.lightX.update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var28 = this.lightW.update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));

      for (int var29 = 0; var29 < var24; var29++) {
         float var16 = this.chipX[var29];
         boolean var17 = this.interactive && var1.hover(this.keys[var29], var16, this.chipsY, this.chipW, 36.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var18 = this.hover[var29].target(var17 && var29 != var9 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var6.roundRect(var16, this.chipsY, this.chipW, 36.0F, 11.0F, dev.uwuclient.er.v.lerp(251658239, 452984831, var18));
         var6.roundRectOutline(var16, this.chipsY, this.chipW, 36.0F, 11.0F, 1.0F, dev.uwuclient.er.v.lerp(352321535, 788529151, var18));
      }

      if (var26 > 0.01F) {
         var6.pushAlpha(var26);
         var6.glow(var27, this.chipsY, var28, 36.0F, 11.0F, 14.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.3F));
         var6.roundRectGradient(var27, this.chipsY, var28, 36.0F, 11.0F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.PURPLE);
         var6.roundRectCorners(var27, this.chipsY, var28, 36.0F, 11.0F, 721420287, 721420287, 16777215, 16777215);
         var6.popAlpha();
      }

      for (int var30 = 0; var30 < var24; var30++) {
         o.d var31 = o.ALL.get(var30);
         float var32 = this.chipX[var30] + this.chipW / 2.0F;
         float var33 = var30 == var9 ? var26 : 0.0F;
         int var19 = dev.uwuclient.er.v.lerp(
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, this.hover[var30].value()), dev.uwuclient.e7.w.TEXT, var33
         );
         float var20 = var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var31.name(), 11.0F);
         boolean var21 = var20 + 20.0F <= this.chipW - 10.0F;
         float var22 = var32 - (var20 + (var21 ? 17 : 0)) / 2.0F;
         if (var21) {
            var6.icon(var31.icon(), var22 + 6.0F, this.chipsY + 18.0F, 12.0F, var19);
         }

         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var31.name(),
            var22 + (var21 ? 17 : 0),
            this.chipsY + 18.0F,
            11.0F,
            var19,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2) {
      if (this.interactive && !(var2 < this.chipsY) && !(var2 > this.chipsY + 36.0F)) {
         for (int var3 = 0; var3 < this.chipX.length; var3++) {
            if (var1 >= this.chipX[var3] && var1 <= this.chipX[var3] + this.chipW) {
               String var4 = o.ALL.get(var3).name();
               if (!this.module.preset.is(var4)) {
                  this.module.choosePreset(var4);
                  B0.m37(dev.uwuclient.or.h.TAB);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
