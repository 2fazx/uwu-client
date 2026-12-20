package dev.uwuclient.qe;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_3532;
import net.minecraft.class_746;

final class d9 extends dev.uwuclient.o.p {
   private static final float W = 188.0F;
   private static final float PAD = 8.0F;
   private static final float HEAD = 22.0F;
   private static final float STATUS = 27.0F;
   private static final float GEAR = 17.0F;
   private static final float FOOT = 13.0F;
   private static final float MAP = 66.0F;
   private static final float DIAL = 20.0F;
   private static final int LOW = -25168;
   private static final int MOSAIC = 1500;
   private static final int CAVE_CELL = 8;
   private static final int CAVE_W = 43;
   private static final int CAVE_H = 15;
   private final dd owner;
   private final dev.uwuclient.ex.z map = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z ring = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z ringShown = dev.uwuclient.ex.z.smooth(0.0F);
   private dh.p phase;
   private float since = 1.0F;
   private float[] lit = new float[0];
   private byte[] cells = new byte[0];
   private int width;
   private int depth;
   private int x0;
   private int z0;
   private int cell = 4;
   private d7 plan;
   private int cavesAt = -1;
   private static final d7 SAMPLE = sample();

   d9(dd var1) {
      super("auto_base_finder_card", "Auto Base Finder", "What the base finder does now", "binoculars", 0.012, 0.3, var1, "card_", 0.6);
      this.owner = var1;
   }

   private static d7 sample() {
      d7 var0 = new d7(List.of(new d7.o(0, 0, 111, 47), new d7.o(32, 48, 111, 63)));

      for (byte var1 = 10; var1 < 62; var1 += 6) {
         var0.see(var1, 22.0, 22.0);
      }

      return var0;
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.card.get();
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return var1.live() && dh.running();
   }

   private boolean live(dev.uwuclient.o.t var1) {
      return var1.live() && dh.running();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      boolean var3 = this.live(var1);
      boolean var4 = this.owner.map.get() && (!var3 || dh.plan() != null || dh.phase() == dh.p.CAVES);
      float var5 = this.map.target(var4 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      var2[0] = 188.0F;
      var2[1] = 57.0F + var5 * 72.0F + 17.0F + 13.0F + 8.0F - 3.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      boolean var3 = this.live(var2);
      float var4 = this.map.value();
      float var5 = 57.0F + var4 * 72.0F + 17.0F + 13.0F + 8.0F - 3.0F;
      this.panel(var1, 0.0F, 0.0F, 188.0F, var5, 9.0F);
      int var6 = 0xFF000000 | this.owner.color.get();
      int var7 = dev.uwuclient.er.v.lerp(var6, dev.uwuclient.e7.w.PINK, 0.35F) | 0xFF000000;
      float var8 = 16.0F;
      float var9 = 8.0F + (16.0F - var8) / 2.0F;
      var1.glow(8.0F, var9, var8, var8, 5.0F, 7.0F, dev.uwuclient.er.v.withAlpha(var7, 0.25F));
      var1.roundRectGradient(8.0F, var9, var8, var8, 5.0F, 135.0F, var6, var7);
      this.icon(var1, "binoculars", 8.0F + var8 / 2.0F, var9 + var8 / 2.0F, 9.5F, dev.uwuclient.e7.w.TEXT);
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Auto Base Finder",
         8.0F + var8 + 7.0F,
         var9 + var8 / 2.0F,
         8.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      this.chip(var1, var3 ? time(System.currentTimeMillis() - dh.since) : "12 min", 180.0F, var9 + var8 / 2.0F);
      dh.p var10 = var3 ? dh.phase() : dh.p.SEARCH;
      if (var10 != this.phase) {
         this.phase = var10;
         this.since = 0.0F;
      }

      this.since = this.since + var2.dt;
      float var11 = 30.0F;
      this.status(var1, var2, var10, var3 ? dh.detail() : "43% looked through", var3 ? dh.progress() : 0.43, var11, var6, var7);
      var11 += 27.0F;
      if (var4 > 0.01F) {
         var1.pushAlpha(class_3532.method_15363(var4 * 1.6F - 0.6F, 0.0F, 1.0F));
         this.map(var1, var2, var3, var11, var6, var7);
         var1.popAlpha();
         var11 += var4 * 72.0F;
      }

      this.gear(var1, var3, var11);
      var11 += 17.0F;
      this.foot(var1, var3, var11 + 6.5F);
   }

   private void status(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, dh.p var3, String var4, double var5, float var7, int var8, int var9) {
      float var10 = var7 + 13.5F - 1.0F;
      float var11 = 18.0F;
      boolean var12 = var3 == dh.p.PAUSED;
      boolean var13 = var3 == dh.p.FOUND;
      var1.circle(var11, var10, 8.5F, var12 ? 385875967 : dev.uwuclient.er.v.withAlpha(var8, var13 ? 0.9F : 0.24F));
      if (var13) {
         float var14 = 0.5F + 0.5F * (float)Math.sin(var2.time * 2.4F);
         var1.glowCircle(var11, var10, 8.5F, 8.0F, dev.uwuclient.er.v.withAlpha(var9, 0.25F + 0.2F * var14));
      }

      var1.ring(var11, var10, 10.0F, 1.6F, 486539263);
      boolean var20 = var5 >= 0.0;
      float var15 = dev.uwuclient.ex.t.PANEL.dt(var2.dt);
      this.ring.target(var20 ? (float)var5 : this.ring.target()).update(var15);
      float var16 = this.ringShown.target(var20 ? 1.0F : 0.0F).update(var15);
      if (var12 && var16 > 0.02F) {
         var1.arc(
            var11,
            var10,
            10.0F,
            1.6F,
            -90.0F,
            360.0F * class_3532.method_15363(this.ring.value(), 0.0F, 1.0F),
            dev.uwuclient.er.v.withAlpha(-1, 0.35F * var16),
            dev.uwuclient.er.v.withAlpha(-1, 0.7F * var16),
            true
         );
      } else if (!var12 && !var13) {
         if (var16 < 0.98F) {
            var1.arc(
               var11,
               var10,
               10.0F,
               1.6F,
               var2.time * 200.0F % 360.0F,
               80.0F,
               dev.uwuclient.er.v.withAlpha(var8, (1.0F - var16) * 0.1F),
               dev.uwuclient.er.v.withAlpha(var9, 1.0F - var16),
               true
            );
         }

         if (var16 > 0.02F && this.ring.value() > 0.005F) {
            var1.arc(
               var11,
               var10,
               10.0F,
               1.6F,
               -90.0F,
               360.0F * class_3532.method_15363(this.ring.value(), 0.0F, 1.0F),
               dev.uwuclient.er.v.withAlpha(var8, var16),
               dev.uwuclient.er.v.withAlpha(var9, var16),
               true
            );
         }
      }

      float var17 = 1.0F - (float)Math.pow(1.0F - Math.min(1.0F, this.since / 0.28F), 3.0);
      var1.pushAlpha(var17);
      this.icon(var1, var3.icon, var11, var10, 9.5F, dev.uwuclient.e7.w.TEXT);
      float var18 = 36.0F + (1.0F - var17) * 5.0F;
      float var19 = 180.0F - var18;
      if (var4.isEmpty()) {
         var1.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var3.label,
            var18,
            var10,
            9.0F,
            var19,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         var1.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var3.label,
            var18,
            var10 - 5.0F,
            9.0F,
            var19,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var4,
            var18,
            var10 + 6.0F,
            7.0F,
            var19,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var1.popAlpha();
   }

   private void map(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2, boolean var3, float var4, int var5, int var6) {
      float var7 = 172.0F;
      var1.roundRect(8.0F, var4, var7, 66.0F, 6.0F, 603979776);
      var1.roundRectOutline(8.0F, var4, var7, 66.0F, 6.0F, 1.0F, 285212671);
      this.read(var2, var3);
      if (this.width != 0) {
         float var8 = 5.0F;
         float var9 = Math.min(4.2F, Math.min((var7 - var8 * 2.0F) / this.width, (66.0F - var8 * 2.0F) / this.depth));
         float var10 = 8.0F + (var7 - var9 * this.width) / 2.0F;
         float var11 = var4 + (66.0F - var9 * this.depth) / 2.0F;
         float var12 = 1.0F - (float)Math.exp(-var2.dt * 7.0F);
         var1.pushClip(8.0F, var4, var7, 66.0F, 6.0F);
         int var13 = this.plan == null ? 16777215 : 452984831;
         if (this.width * this.depth <= 1500) {
            float var14 = var9 > 2.4F ? 0.7F : 0.4F;
            float var15 = var9 > 2.4F ? 0.9F : 0.5F;

            for (int var16 = 0; var16 < this.depth; var16++) {
               for (int var17 = 0; var17 < this.width; var17++) {
                  int var18 = var16 * this.width + var17;
                  if (this.cells[var18] != 0) {
                     float var19 = this.lit[var18] = this.lit[var18] + ((this.cells[var18] > 1 ? 1.0F : 0.0F) - this.lit[var18]) * var12;
                     if (!(var19 < 0.01F) || this.plan != null) {
                        int var20 = dev.uwuclient.er.v.withAlpha(
                           dev.uwuclient.er.v.lerp(var5, var6, ((float)var17 / this.width + (float)var16 / this.depth) / 2.0F),
                           0.62F + 1.44F * var19 * (1.0F - var19)
                        );
                        var1.roundRect(
                           var10 + var17 * var9,
                           var11 + var16 * var9,
                           var9 - var14,
                           var9 - var14,
                           var15,
                           var19 > 0.99F ? var20 : dev.uwuclient.er.v.lerp(var13, var20, var19)
                        );
                     }
                  }
               }
            }
         } else {
            for (int var22 = 0; var22 < this.depth; var22++) {
               int var24 = 0;
               byte var27 = 0;

               for (int var30 = 0; var30 <= this.width; var30++) {
                  byte var32 = var30 == this.width ? 0 : this.cells[var22 * this.width + var30];
                  if (var32 != var27) {
                     if (var27 != 0) {
                        var1.rect(
                           var10 + var24 * var9,
                           var11 + var22 * var9,
                           (var30 - var24) * var9,
                           var9,
                           var27 == 1 ? var13 : dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(var5, var6, (float)var22 / this.depth), 0.62F)
                        );
                     }

                     var27 = var32;
                     var24 = var30;
                  }
               }
            }
         }

         double[] var23 = var3 ? dh.goal() : new double[]{78.0, 22.0};
         if (var23 != null && dh.phase() != dh.p.TRAVEL) {
            float var25 = var10 + (float)(var23[0] / this.cell - this.x0) * var9;
            float var28 = var11 + (float)(var23[1] / this.cell - this.z0) * var9;
            float var31 = var2.time * 0.8F % 1.0F;
            var1.ring(var25, var28, 2.2F + 3.0F * var31, 1.0F, dev.uwuclient.er.v.withAlpha(-1, 0.7F * (1.0F - var31)));
            var1.circle(var25, var28, 1.5F, -1);
         }

         class_746 var26 = var2.player;
         double var29 = var3 && var26 != null ? class_3532.method_16436(var2.partialTick, var26.field_6014, var26.method_23317()) : 58.0;
         double var33 = var3 && var26 != null ? class_3532.method_16436(var2.partialTick, var26.field_5969, var26.method_23321()) : 22.0;
         float var34 = class_3532.method_15363(var10 + (float)(var29 / this.cell - this.x0) * var9, 14.0F, 8.0F + var7 - 6.0F);
         float var21 = class_3532.method_15363(var11 + (float)(var33 / this.cell - this.z0) * var9, var4 + 6.0F, var4 + 66.0F - 6.0F);
         var1.glowCircle(var34, var21, 3.0F, 7.0F, dev.uwuclient.er.v.withAlpha(var6, 0.5F));
         var1.push();
         var1.rotateAround((float)Math.toRadians((var3 && var26 != null ? var26.method_5705(var2.partialTick) : -90.0F) - 180.0F), var34, var21);
         this.icon(var1, "navigation-2", var34, var21, 8.0F, -1);
         var1.pop();
         var1.popClip();
      }
   }

   private void read(dev.uwuclient.o.t var1, boolean var2) {
      d7 var3 = var2 ? dh.plan() : SAMPLE;
      if (var3 != null) {
         if (var3 != this.plan) {
            this.plan = var3;
            this.size(var3.width, var3.depth, var3.x0, var3.z0, 4);

            for (int var20 = 0; var20 < this.lit.length; var20++) {
               this.lit[var20] = var3.cells[var20] == 2 ? 1.0F : 0.0F;
            }
         }

         this.cells = var3.cells;
         this.cavesAt = -1;
      } else {
         class_746 var4 = var1.player;
         if (var2 && (dh.phase() == dh.p.CAVES || dh.phase() == dh.p.INSPECT) && var4 != null) {
            int var5 = Math.floorDiv(var4.method_31477(), 8) - 21;
            int var6 = Math.floorDiv(var4.method_31479(), 8) - 7;
            if (this.plan != null || this.cavesAt != var4.field_6012 / 5) {
               this.cavesAt = var4.field_6012 / 5;
               float[] var7 = this.lit;
               int var8 = this.x0;
               int var9 = this.z0;
               int var10 = this.width;
               int var11 = this.depth;
               boolean var12 = this.plan == null && this.cell == 8 && var10 == 43;
               this.plan = null;
               this.size(43, 15, var5, var6, 8);
               this.cells = new byte[645];
               df var13 = dh.eyes();

               for (int var14 = 0; var14 < 15; var14++) {
                  for (int var15 = 0; var15 < 43; var15++) {
                     int var16 = 0;

                     for (int var17 = -4; var17 < 0; var17++) {
                        var16 += var13.looked(var5 + var15, var17, var6 + var14) ? 1 : 0;
                     }

                     int var21 = var14 * 43 + var15;
                     this.cells[var21] = (byte)(var16 >= 2 ? 2 : 1);
                     int var18 = var5 + var15 - var8;
                     int var19 = var6 + var14 - var9;
                     this.lit[var21] = var12 && var18 >= 0 && var19 >= 0 && var18 < var10 && var19 < var11
                        ? var7[var19 * var10 + var18]
                        : (var16 >= 2 ? 1.0F : 0.0F);
                  }
               }
            }
         }
      }
   }

   private void size(int var1, int var2, int var3, int var4, int var5) {
      this.width = var1;
      this.depth = var2;
      this.x0 = var3;
      this.z0 = var4;
      this.cell = var5;
      this.lit = new float[var1 * var2];
   }

   private void gear(dev.uwuclient.er.w var1, boolean var2, float var3) {
      dp var4 = dh.kit();
      ArrayList var5 = new ArrayList();
      if (var2) {
         var5.add(new d9.s("pickaxe", var4.tool == -1 ? "–" : Math.round(var4.toolLeft * 100.0) + "%", var4.tool == -1 || var4.toolLeft < 0.1));
         var5.add(new d9.s("shield", Integer.toString(var4.totems), var4.totems == 0));
         if (this.owner.elytra.get() && var4.gliding) {
            var5.add(new d9.s("feather", Math.round(var4.elytraLeft * 100.0) + "%", var4.elytraLeft < 0.15));
            var5.add(new d9.s("rocket", Integer.toString(var4.rockets), var4.rockets < 8));
         } else {
            var5.add(new d9.s("drumstick", Integer.toString(var4.food), var4.food < 4));
         }
      } else {
         var5.add(new d9.s("pickaxe", "87%", false));
         var5.add(new d9.s("shield", "2", false));
         var5.add(new d9.s("feather", "64%", false));
         var5.add(new d9.s("rocket", "45", false));
      }

      float var6 = 172.0F / var5.size();
      float var7 = var3 + 8.5F - 1.0F;

      for (int var8 = 0; var8 < var5.size(); var8++) {
         d9.s var9 = (d9.s)var5.get(var8);
         float var10 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var9.value, 7.5F);
         float var11 = 8.0F + var6 * (var8 + 0.5F) - (13.0F + var10) / 2.0F;
         int var12 = var9.low ? -25168 : dev.uwuclient.e7.w.TEXT;
         this.icon(var1, var9.icon, var11 + 4.5F, var7, 8.5F, var9.low ? -25168 : dev.uwuclient.e7.w.TEXT_2);
         this.text(var1, dev.uwuclient.er.o.y.SEMIBOLD, var9.value, var11 + 13.0F, var7, 7.5F, var12, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private void foot(dev.uwuclient.er.w var1, boolean var2, float var3) {
      int var4 = var2 ? dh.places : 3;
      int var5 = var2 ? dh.bases : 1;
      var1.rect(8.0F, var3 - 6.5F, 172.0F, 1.0F, 285212671);
      this.text(
         var1,
         dev.uwuclient.er.o.y.MEDIUM,
         var4 == 1 ? "1 place searched" : var4 + " places searched",
         8.0F,
         var3 + 2.0F,
         7.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var6 = var5 == 0 ? (var2 && dh.spent() > 0.0 ? ds.money(dh.spent()) + " spent" : "") : (var5 == 1 ? "1 base" : var5 + " bases");
      if (!var6.isEmpty()) {
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6,
            180.0F,
            var3 + 2.0F,
            7.0F,
            var5 > 0 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private static String time(long var0) {
      long var2 = Math.max(0L, var0 / 1000L);
      return var2 < 60L ? var2 + " s" : (var2 < 3600L ? var2 / 60L + " min" : var2 / 3600L + " h " + var2 % 3600L / 60L + " min");
   }

   private void chip(dev.uwuclient.er.w var1, String var2, float var3, float var4) {
      float var5 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var2, 6.5F) + 10.0F;
      var1.roundRect(var3 - var5, var4 - 6.0F, var5, 12.0F, 6.0F, 385875967);
      this.text(
         var1,
         dev.uwuclient.er.o.y.MEDIUM,
         var2,
         var3 - var5 / 2.0F,
         var4,
         6.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private record s(String icon, String value, boolean low) {
   }
}
