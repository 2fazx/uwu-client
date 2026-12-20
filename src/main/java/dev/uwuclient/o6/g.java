package dev.uwuclient.o6;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.ei.k;
import dev.uwuclient.en.e;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;

final class g {
   private static final double PIXEL = 0.05859375;
   private static final double HALO_GAP = 4.0;
   private final List<g.l> all = new ArrayList<>();
   private final double[] knob = new double[3];
   private final double[] anchor = new double[3];
   private final float[] p = new float[2];
   private final float[] q = new float[2];
   private final double[] wingsAt = new double[13];
   private final double[] wingsRaw = new double[13];
   private final double[] haloAt = new double[5];

   g() {
      for (d.p var2 : d.items()) {
         String var3 = var2.key;
         switch (var3) {
            case "rings":
               t var9 = d.number(var2, "size");
               if (var9 != null) {
                  this.all.add(new g.l(var2, var9, "Size", true, (var0, var1, var2x, var4, var5x) -> {
                     var5x[0] = var0.feetX;
                     var5x[1] = var0.feetY + 0.03;
                     var5x[2] = var0.feetZ;
                     var4[0] = var0.feetX + var1.dirX * var2x;
                     var4[1] = var5x[1];
                     var4[2] = var0.feetZ + var1.dirZ * var2x;
                  }));
               }
               break;
            case "halo":
               t var8 = d.number(var2, "height");
               t var6 = d.number(var2, "size");
               if (var8 != null && var6 != null) {
                  this.all.add(new g.l(var2, var8, "Height", false, (var3x, var4, var5x, var7x, var8x) -> {
                     double var9x = this.halo(var3x, var8.get(), var6.get());
                     var8x[0] = var7x[0] = this.haloAt[0];
                     var8x[2] = var7x[2] = this.haloAt[2];
                     var7x[1] = this.haloAt[1] + (var5x - var8.get()) * 4.0 * var9x;
                     var8x[1] = this.haloAt[1] - (4.0 * var8.get() + 0.5 * var6.get()) * var9x;
                  }));
                  this.all.add(new g.l(var2, var6, "Size", true, (var3x, var4, var5x, var7x, var8x) -> {
                     double var9x = this.halo(var3x, var8.get(), var6.get());
                     var8x[0] = this.haloAt[0];
                     var8x[1] = var7x[1] = this.haloAt[1] + (var5x - var6.get()) * 0.5 * var9x;
                     var8x[2] = this.haloAt[2];
                     double var11 = this.haloAt[3] * var5x / Math.max(0.05, var6.get());
                     var7x[0] = var8x[0] + var4.dirX * var11;
                     var7x[2] = var8x[2] + var4.dirZ * var11;
                  }));
               }
               break;
            case "wings":
               t var7 = d.number(var2, "size");
               if (var7 != null) {
                  this.all.add(new g.l(var2, var7, "Size", false, (var1, var2x, var3x, var5x, var6x) -> {
                     if (!this.wingsDrawn(var1)) {
                        double var10 = var1.tall / 1.8;
                        var6x[0] = var1.feetX - var1.forwardX * 0.2 * var10;
                        var6x[1] = var1.feetY + var1.tall * 0.74;
                        var6x[2] = var1.feetZ - var1.forwardZ * 0.2 * var10;
                        var5x[0] = var6x[0] + (var1.sideX * 1.5 - var1.forwardX * 0.35) * var3x * var10;
                        var5x[1] = var6x[1] + 0.5 * var3x * var10;
                        var5x[2] = var6x[2] + (var1.sideZ * 1.5 - var1.forwardZ * 0.35) * var3x * var10;
                     } else {
                        double var7x = var3x / Math.max(0.05, this.wingsAt[12]);

                        for (int var9x = 0; var9x < 3; var9x++) {
                           var6x[var9x] = this.wingsAt[6 + var9x];
                           var5x[var9x] = var6x[var9x] + (this.wingsAt[var9x] - var6x[var9x]) * var7x;
                        }
                     }
                  }));
               }
               break;
            case "aura":
               t var5 = d.number(var2, "size");
               if (var5 != null) {
                  this.all.add(new g.l(var2, var5, "Reach", true, (var0, var1, var2x, var4, var5x) -> {
                     var5x[0] = var0.feetX;
                     var5x[1] = var4[1] = var0.feetY + var0.tall * 0.55;
                     var5x[2] = var0.feetZ;
                     double var6x = 0.8 * var2x * var0.tall / 1.8;
                     var4[0] = var0.feetX + var1.dirX * var6x;
                     var4[2] = var0.feetZ + var1.dirZ * var6x;
                  }));
               }
         }
      }
   }

   private boolean wingsDrawn(s var1) {
      if (!e.drawn(this.wingsRaw)) {
         return false;
      } else {
         double var2 = this.wingsRaw[0] * var1.across[0] + this.wingsRaw[2] * var1.across[1];
         double var4 = this.wingsRaw[3] * var1.across[0] + this.wingsRaw[5] * var1.across[1];
         int var6 = var4 > var2 ? 3 : 0;
         int var7 = var4 > var2 ? 9 : 6;

         for (int var8 = 0; var8 < 3; var8++) {
            this.wingsAt[var8] = this.wingsRaw[var6 + var8];
            this.wingsAt[6 + var8] = this.wingsRaw[var7 + var8];
         }

         this.wingsAt[12] = this.wingsRaw[12];
         return true;
      }
   }

   private double halo(s var1, double var2, double var4) {
      if (k.drawn(this.haloAt)) {
         return this.haloAt[4];
      } else {
         double var6 = 0.05859375 * var1.tall / 1.8;
         this.haloAt[0] = var1.feetX;
         this.haloAt[1] = var1.feetY + var1.tall + (4.0 * var2 + 0.5 * var4) * var6;
         this.haloAt[2] = var1.feetZ;
         this.haloAt[3] = 5.2 * var4 * var6;
         this.haloAt[4] = var6;
         return var6;
      }
   }

   void update(s var1, d.p var2, g.l var3, float var4) {
      for (g.l var6 : this.all) {
         boolean var7 = var1.known && var2 == var6.item && var6.item.on();
         var6.shown.target(!var7 && var6 != var3 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.MENU.dt(var4));
         var6.held.target(var6 == var3 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
         var6.visible = false;
         if (var1.known && !(var6.shown.value() < 0.01F)) {
            if (!var6.aimed) {
               var6.dirX = var1.across[0];
               var6.dirZ = var1.across[1];
               var6.aimed = true;
            }

            var6.place.at(var1, var6, var6.setting.get(), this.knob, this.anchor);
            if (var1.project(this.knob[0], this.knob[1], this.knob[2], this.p) && var1.project(this.anchor[0], this.anchor[1], this.anchor[2], this.q)) {
               var6.x = this.p[0];
               var6.y = this.p[1];
               var6.ax = this.q[0];
               var6.ay = this.q[1];
               var6.visible = true;
            }
         }
      }
   }

   g.l at(float var1, float var2) {
      g.l var3 = null;
      float var4 = 225.0F;

      for (g.l var6 : this.all) {
         if (var6.visible && !(var6.shown.value() < 0.5F)) {
            float var7 = var1 - var6.x;
            float var8 = var2 - var6.y;
            float var9 = var7 * var7 + var8 * var8;
            if (var9 < var4) {
               var4 = var9;
               var3 = var6;
            }
         }
      }

      return var3;
   }

   void drag(g.l var1, s var2, float var3, float var4) {
      if (var2.known) {
         if (var1.round) {
            this.aimAt(var1, var2, var3, var4);
         }

         t var5 = var1.setting;
         double var6 = var5.min();
         double var8 = var5.max();
         double var10 = var5.get();
         double var12 = Double.MAX_VALUE;
         byte var14 = 64;

         for (int var15 = 0; var15 <= var14; var15++) {
            double var16 = var6 + (var8 - var6) * var15 / var14;
            double var18 = this.distance(var1, var2, var16, var3, var4);
            if (var18 < var12) {
               var12 = var18;
               var10 = var16;
            }
         }

         double var22 = (var8 - var6) / var14;

         for (int var17 = -10; var17 <= 10; var17++) {
            double var23 = Math.clamp(var10 + var22 * var17 / 10.0, var6, var8);
            double var20 = this.distance(var1, var2, var23, var3, var4);
            if (var20 < var12) {
               var12 = var20;
               var10 = var23;
            }
         }

         if (Math.abs(var10 - var5.get()) > 1.0E-6) {
            var5.set(var10);
         }
      }
   }

   private double distance(g.l var1, s var2, double var3, float var5, float var6) {
      var1.place.at(var2, var1, var3, this.knob, this.anchor);
      if (!var2.project(this.knob[0], this.knob[1], this.knob[2], this.p)) {
         return Double.MAX_VALUE;
      } else {
         double var7 = this.p[0] - var5;
         double var9 = this.p[1] - var6;
         return var7 * var7 + var9 * var9;
      }
   }

   private void aimAt(g.l var1, s var2, float var3, float var4) {
      var1.place.at(var2, var1, var1.setting.get(), this.knob, this.anchor);
      double var5 = this.anchor[0];
      double var7 = this.anchor[1];
      double var9 = this.anchor[2];
      float var11 = Float.MAX_VALUE;
      double var12 = var1.dirX;
      double var14 = var1.dirZ;
      double var16 = Math.max(0.3, Math.hypot(this.knob[0] - var5, this.knob[2] - var9));

      for (int var18 = 0; var18 < 72; var18++) {
         double var19 = var18 * Math.PI * 2.0 / 72.0;
         double var21 = Math.cos(var19);
         double var23 = Math.sin(var19);
         if (var2.project(var5 + var21 * var16, var7, var9 + var23 * var16, this.p) && var2.project(var5, var7, var9, this.q)) {
            float var25 = this.p[0] - this.q[0];
            float var26 = this.p[1] - this.q[1];
            float var27 = var3 - this.q[0];
            float var28 = var4 - this.q[1];
            float var29 = (float)Math.sqrt(var27 * var27 + var28 * var28);
            float var30 = (float)Math.sqrt(var25 * var25 + var26 * var26);
            if (var29 < 4.0F || var30 < 1.0F) {
               return;
            }

            float var31 = 1.0F - (var25 * var27 + var26 * var28) / (var29 * var30);
            if (var31 < var11) {
               var11 = var31;
               var12 = var21;
               var14 = var23;
            }
         }
      }

      var1.dirX = var12;
      var1.dirZ = var14;
   }

   void draw(w var1, s var2, g.l var3, float var4) {
      int var5 = B0.m49();

      for (g.l var7 : this.all) {
         float var8 = var7.hover.target(var7 == var3 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
         float var9 = var7.shown.value();
         if (var7.visible && !(var9 < 0.01F)) {
            float var10 = var7.held.value();
            var1.pushAlpha(var9);
            float var11 = 0.3F + 0.7F * Math.max(var8, var10);
            if (var7.round) {
               double var12 = Math.hypot(this.knobX(var2, var7) - this.anchor[0], this.knob[2] - this.anchor[2]);
               var2.circle(var1, this.anchor[0], this.anchor[1], this.anchor[2], var12, 0.0F, 1.0F, 1.4F, v.withAlpha(v.lerp(var5, -1, 0.4F), 0.5F * var11));
               var2.circle(var1, this.anchor[0], this.anchor[1], this.anchor[2], var12, 0.0F, 1.0F, 6.0F, v.withAlpha(var5, 0.1F * var11));
            }

            var1.line(var7.ax, var7.ay, var7.x, var7.y, 1.4F, v.withAlpha(var5, 0.0F), v.withAlpha(v.lerp(var5, -1, 0.3F), 0.55F + 0.3F * var8));
            var1.circle(var7.ax, var7.ay, 2.2F, v.withAlpha(-1, 0.5F));
            float var14 = 6.5F * (1.0F + 0.22F * var8 + 0.16F * var10);
            var1.glowCircle(var7.x, var7.y, var14, var14 * 3.2F, v.withAlpha(var5, 0.22F + 0.25F * Math.max(var8, var10)));
            var1.circle(var7.x, var7.y + 1.2F, var14 + 1.0F, 1426063360);
            var1.circle(var7.x, var7.y, var14, v.lerp(var5, -1, 0.2F + 0.2F * var8));
            var1.circle(var7.x, var7.y, var14 * 0.42F, -1);
            var1.ring(var7.x, var7.y, var14, 1.3F, v.withAlpha(-1, 0.7F + 0.3F * var8));
            if (Math.max(var8, var10) > 0.01F) {
               this.pill(var1, var7, Math.max(var8, var10));
            }

            var1.popAlpha();
         }
      }
   }

   private double knobX(s var1, g.l var2) {
      var2.place.at(var1, var2, var2.setting.get(), this.knob, this.anchor);
      return this.knob[0];
   }

   private void pill(w var1, g.l var2, float var3) {
      String var4 = var2.label;
      String var5 = var2.setting.display();
      float var6 = var1.textWidth(y.MEDIUM, var4, 10.5F);
      float var7 = var1.textWidth(y.SEMIBOLD, var5, 12.0F);
      float var8 = var6 + var7 + 30.0F;
      float var9 = 26.0F;
      float var10 = var2.x + 16.0F;
      float var11 = var2.y - var9 - 10.0F;
      var1.pushAlpha(var3);
      var1.shadow(var10, var11, var8, var9, var9 / 2.0F, 14.0F, 1426063360);
      var1.roundRect(var10, var11, var8, var9, var9 / 2.0F, v.withAlpha(-15725538, 0.86F));
      var1.roundRectOutline(var10, var11, var8, var9, var9 / 2.0F, 1.0F, v.withAlpha(B0.m49(), 0.5F));
      var1.text(y.MEDIUM, var4, var10 + 12.0F, var11 + var9 / 2.0F, 10.5F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, z.MIDDLE);
      var1.text(y.SEMIBOLD, var5, var10 + 18.0F + var6, var11 + var9 / 2.0F, 12.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, z.MIDDLE);
      var1.popAlpha();
   }

   List<g.l> all() {
      return this.all;
   }

   static final class l {
      final d.p item;
      final t setting;
      final String label;
      final boolean round;
      final g.o place;
      final dev.uwuclient.ex.z shown = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z held = new dev.uwuclient.ex.z(0.0F, 420.0F, 26.0F);
      double dirX;
      double dirZ;
      boolean aimed;
      float x;
      float y;
      float ax;
      float ay;
      boolean visible;

      l(d.p var1, t var2, String var3, boolean var4, g.o var5) {
         this.item = var1;
         this.setting = var2;
         this.label = var3;
         this.round = var4;
         this.place = var5;
      }
   }

   interface o {
      void at(s var1, g.l var2, double var3, double[] var5, double[] var6);
   }
}
