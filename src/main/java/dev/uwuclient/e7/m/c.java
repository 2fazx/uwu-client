package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_3532;

public final class c {
   public static final float CELL = 22.0F;
   private static final float MIN_CELL = 14.0F;
   private static final float GAP = 4.0F;
   private static final float HOTBAR_GAP = 7.0F;
   private static final float AUTO_W = 44.0F;
   private static final float AUTO_GAP = 8.0F;
   private static final float RADIUS = 6.0F;
   private static final int GOLD = -11654;
   private final dev.uwuclient.eb.k.t setting;
   private final boolean auto;
   private final boolean inventory;
   private final int count;
   private final dev.uwuclient.ex.z highlightX = dev.uwuclient.ex.z.snappy(0.0F);
   private final dev.uwuclient.ex.z highlightY = dev.uwuclient.ex.z.snappy(0.0F);
   private final dev.uwuclient.ex.z highlightW = dev.uwuclient.ex.z.snappy(0.0F);
   private final dev.uwuclient.ex.z[] hover;
   private final float[] cellX;
   private final float[] cellY;
   private final float[] cellW;
   private float cell = 22.0F;
   private boolean first = true;

   public c(dev.uwuclient.eb.k.t var1) {
      this.setting = var1;
      this.auto = var1.min() < 1.0;
      this.inventory = var1.slots() == dev.uwuclient.eb.k.t.p.INVENTORY;
      this.count = this.inventory ? 36 : 9;
      this.hover = new dev.uwuclient.ex.z[this.count + 1];

      for (int var2 = 0; var2 < this.hover.length; var2++) {
         this.hover[var2] = dev.uwuclient.ex.z.smooth(0.0F);
      }

      this.cellX = new float[this.count + 1];
      this.cellY = new float[this.count + 1];
      this.cellW = new float[this.count + 1];
   }

   public float fit(float var1) {
      float var2 = (this.auto ? 52.0F : 0.0F) + 32.0F;
      return class_3532.method_15363((var1 - var2) / 9.0F, 14.0F, 22.0F);
   }

   public float width(float var1) {
      return (this.auto ? 52.0F : 0.0F) + var1 * 9.0F + 32.0F;
   }

   public float height(float var1) {
      return this.inventory ? var1 * 4.0F + 8.0F + 7.0F : var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      dev.uwuclient.er.w var6 = var1.canvas;
      this.cell = var4;
      float var7 = var2 - (var4 * 9.0F + 32.0F);
      float var8 = this.inventory ? var3 + var4 * 3.0F + 8.0F + 7.0F : var3;
      this.cellX[0] = var7 - 8.0F - 44.0F;
      this.cellY[0] = var8;
      this.cellW[0] = 44.0F;

      for (int var9 = 1; var9 <= this.count; var9++) {
         int var10 = var9 <= 9 ? var9 - 1 : (var9 - 10) % 9;
         this.cellX[var9] = var7 + var10 * (var4 + 4.0F);
         this.cellY[var9] = var9 <= 9 ? var8 : var3 + (var9 - 10) / 9 * (var4 + 4.0F);
         this.cellW[var9] = var4;
      }

      int var21 = this.selected();
      if (this.first) {
         this.highlightX.snap(this.cellX[var21]);
         this.highlightY.snap(this.cellY[var21]);
         this.highlightW.snap(this.cellW[var21]);
         this.first = false;
      }

      float var22 = this.highlightX.target(this.cellX[var21]).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var11 = this.highlightY.target(this.cellY[var21]).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var12 = this.highlightW.target(this.cellW[var21]).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float[] var13 = new float[this.count + 1];

      for (int var14 = this.auto ? 0 : 1; var14 <= this.count; var14++) {
         float var15 = this.cellX[var14];
         float var16 = this.cellY[var14];
         float var17 = this.cellW[var14];
         boolean var18 = var5 && var1.hover(this.hover[var14], var15, var16, var17, var4, dev.uwuclient.e7.e.s.a.HAND);
         float var19 = this.hover[var14].target(var18 && var14 != var21 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var13[var14] = var19;
         float var20 = var14 == 0 ? var4 / 2.0F : 6.0F;
         var6.roundRect(var15, var16, var17, var4, var20, dev.uwuclient.er.v.lerp(318767103, 620756991, var19));
         var6.roundRectOutline(
            var15, var16, var17, var4, var20, 1.0F, dev.uwuclient.er.v.lerp(352321535, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.55F), var19)
         );
      }

      float var23 = var21 == 0 ? var4 / 2.0F : 6.0F;
      var6.glow(var22, var11, var12, var4, var23, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.3F));
      var6.roundRectGradient(var22, var11, var12, var4, var23, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.PURPLE);
      var6.roundRectCorners(var22, var11, var12, var4, var23, 721420287, 721420287, 16777215, 16777215);

      for (int var24 = this.auto ? 0 : 1; var24 <= this.count; var24++) {
         float var25 = this.cellX[var24];
         float var26 = this.cellY[var24];
         float var27 = this.cellW[var24];
         if (var24 == 0) {
            int var28 = var21 == 0 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13[0]);
            var6.text(
               dev.uwuclient.er.o.y.MEDIUM,
               "Auto",
               var25 + var27 / 2.0F,
               var26 + var4 / 2.0F,
               11.5F,
               var28,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
         } else {
            if (var24 <= 9) {
               int var29 = var24 == var21
                  ? dev.uwuclient.e7.w.TEXT
                  : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT_2, var13[var24]);
               var6.text(
                  dev.uwuclient.er.o.y.MEDIUM,
                  Integer.toString(var24),
                  var25 + var27 / 2.0F,
                  var26 + var4 / 2.0F,
                  Math.min(10.5F, var4 * 0.5F),
                  var29,
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            if (this.setting.marked(var24 - 1)) {
               var6.circle(var25 + var27 - 4.5F, var26 + 4.5F, Math.min(2.2F, var4 * 0.1F), -11654);
            }
         }
      }
   }

   public boolean mouseDown(float var1, float var2) {
      for (int var3 = this.auto ? 0 : 1; var3 <= this.count; var3++) {
         if (var1 >= this.cellX[var3] && var1 < this.cellX[var3] + this.cellW[var3] && var2 >= this.cellY[var3] && var2 < this.cellY[var3] + this.cell) {
            if (var3 != this.selected()) {
               this.setting.set((double)var3);
               B0.m37(dev.uwuclient.or.h.TAB);
            }

            return true;
         }
      }

      return false;
   }

   private int selected() {
      return class_3532.method_15340(this.setting.intValue(), this.auto ? 0 : 1, this.count);
   }
}
