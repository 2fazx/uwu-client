package dev.uwuclient.os;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

final class d {
   private static final float FLIGHT = 0.72F;
   private final List<d.m> orbs = new ArrayList<>();
   private final List<d.o> motes = new ArrayList<>();
   private final List<d.r> rings = new ArrayList<>();
   private int seed = 1;

   void orb(float var1, float var2, float var3, float var4, int var5, float var6, Runnable var7) {
      d.m var8 = new d.m();
      var8.x0 = var1;
      var8.y0 = var2;
      var8.x1 = var3;
      var8.y1 = var4;
      var8.color = var5;
      var8.born = var6;
      var8.land = var7;
      this.orbs.add(var8);
   }

   void dust(float var1, float var2, float var3, float var4, int var5, float var6, int var7) {
      for (int var8 = 0; var8 < var7; var8++) {
         d.o var9 = new d.o();
         var9.x = var1 + this.random() * var3;
         var9.y = var2 + this.random() * var4;
         var9.vx = (this.random() - 0.5F) * 46.0F;
         var9.vy = -12.0F - this.random() * 46.0F;
         var9.rise = 18.0F + this.random() * 30.0F;
         var9.born = var6 + this.random() * 0.16F;
         var9.life = 0.7F + this.random() * 0.7F;
         var9.size = 0.6F + this.random() * this.random() * 2.2F;
         var9.color = dev.uwuclient.er.v.lerp(var5, -1, this.random() * 0.6F);
         this.motes.add(var9);
      }
   }

   void burst(float var1, float var2, int var3, float var4, int var5, float var6) {
      for (int var7 = 0; var7 < var5; var7++) {
         d.o var8 = new d.o();
         double var9 = (var7 + this.random() * 0.6F) / var5 * Math.PI * 2.0;
         float var11 = var6 * (0.6F + this.random() * 0.6F);
         var8.x = var1;
         var8.y = var2;
         var8.vx = (float)Math.cos(var9) * var11;
         var8.vy = (float)Math.sin(var9) * var11;
         var8.rise = 0.0F;
         var8.born = var4;
         var8.life = 0.42F + this.random() * 0.2F;
         var8.size = 1.1F + this.random() * 0.9F;
         var8.color = var3;
         this.motes.add(var8);
      }
   }

   void ring(float var1, float var2, int var3, float var4, float var5, float var6) {
      d.r var7 = new d.r();
      var7.x = var1;
      var7.y = var2;
      var7.color = var3;
      var7.born = var4;
      var7.life = 0.65F;
      var7.from = var5;
      var7.to = var6;
      this.rings.add(var7);
   }

   boolean busy() {
      return !this.orbs.isEmpty() || !this.motes.isEmpty() || !this.rings.isEmpty();
   }

   void render(dev.uwuclient.er.w var1, float var2, float var3) {
      float var4 = dev.uwuclient.ex.t.MENU.speed();
      float var5 = var3 * var4;
      Iterator var6 = this.rings.iterator();

      while (var6.hasNext()) {
         d.r var7 = (d.r)var6.next();
         float var8 = (var2 - var7.born) * var4 / var7.life;
         if (var8 >= 1.0F) {
            var6.remove();
         } else {
            float var9 = var7.from + (var7.to - var7.from) * dev.uwuclient.ex.s.CUBIC_OUT.apply(var8);
            float var10 = (1.0F - var8) * (1.0F - var8);
            var1.ring(var7.x, var7.y, var9, 1.6F, dev.uwuclient.er.v.withAlpha(var7.color, 0.85F * var10));
            var1.glowCircle(var7.x, var7.y, var9 * 0.5F, var9 * 0.9F, dev.uwuclient.er.v.withAlpha(var7.color, 0.12F * var10));
         }
      }

      var6 = this.motes.iterator();

      while (var6.hasNext()) {
         d.o var18 = (d.o)var6.next();
         float var21 = (var2 - var18.born) * var4;
         if (!(var21 < 0.0F)) {
            float var24 = var21 / var18.life;
            if (var24 >= 1.0F) {
               var6.remove();
            } else {
               var18.vx = var18.vx * (float)Math.pow(0.1, var5);
               var18.vy = var18.vy * (float)Math.pow(0.18, var5) - var18.rise * var5;
               var18.x = var18.x + var18.vx * var5;
               var18.y = var18.y + var18.vy * var5;
               float var26 = (float)Math.pow(1.0F - var24, 1.4);
               float var11 = var18.size * (1.0F - var24 * 0.5F);
               if (var18.size > 1.4F) {
                  var1.glowCircle(var18.x, var18.y, var11 * 0.6F, var11 * 5.0F, dev.uwuclient.er.v.withAlpha(var18.color, 0.32F * var26));
               }

               var1.circle(var18.x, var18.y, var11, dev.uwuclient.er.v.withAlpha(var18.color, 0.9F * var26));
            }
         }
      }

      ArrayList<d.m> var17 = new ArrayList();
      Iterator var19 = this.orbs.iterator();

      while (var19.hasNext()) {
         d.m var22 = (d.m)var19.next();
         float var25 = (var2 - var22.born) * var4 / 0.72F;
         if (var25 >= 1.0F) {
            var19.remove();
            if (!var22.landed) {
               var22.landed = true;
               var17.add(var22);
            }
         } else {
            float var27 = dev.uwuclient.ex.s.CUBIC_IN_OUT.apply(var25);
            float var28 = this.arcX(var22, var27);
            float var12 = this.arcY(var22, var27);
            if (this.random() < var5 * 70.0F) {
               d.o var13 = new d.o();
               var13.x = var28 + (this.random() - 0.5F) * 4.0F;
               var13.y = var12 + (this.random() - 0.5F) * 4.0F;
               var13.vx = (this.random() - 0.5F) * 18.0F;
               var13.vy = (this.random() - 0.5F) * 18.0F;
               var13.rise = 6.0F;
               var13.born = var2;
               var13.life = 0.45F + this.random() * 0.35F;
               var13.size = 0.5F + this.random() * 1.1F;
               var13.color = dev.uwuclient.er.v.lerp(var22.color, -1, this.random() * 0.7F);
               this.motes.add(var13);
            }

            for (int var29 = 7; var29 >= 1; var29--) {
               float var14 = dev.uwuclient.ex.s.CUBIC_IN_OUT.apply(Math.max(0.0F, var25 - var29 * 0.022F));
               float var15 = 1.0F - var29 / 8.0F;
               var1.circle(
                  this.arcX(var22, var14), this.arcY(var22, var14), 3.6F - var29 * 0.35F, dev.uwuclient.er.v.withAlpha(var22.color, 0.36F * var15 * var15)
               );
            }

            float var30 = 3.8F * (0.9F + 0.25F * (float)Math.sin(var25 * Math.PI));
            var1.glowCircle(var28, var12, var30 * 1.4F, 34.0F, dev.uwuclient.er.v.withAlpha(var22.color, 0.8F));
            var1.glowCircle(var28, var12, var30 * 0.6F, 12.0F, dev.uwuclient.er.v.withAlpha(-1, 0.5F));
            var1.circle(var28, var12, var30, dev.uwuclient.er.v.lerp(var22.color, -1, 0.7F));
         }
      }

      for (d.m var23 : var17) {
         this.ring(var23.x1, var23.y1, var23.color, var2, 4.0F, 46.0F);
         this.burst(var23.x1, var23.y1, dev.uwuclient.er.v.lerp(var23.color, -1, 0.4F), var2, 9, 60.0F);
         if (var23.land != null) {
            var23.land.run();
         }
      }
   }

   private float arcX(d.m var1, float var2) {
      float var3 = (var1.x0 + var1.x1) / 2.0F;
      return (1.0F - var2) * (1.0F - var2) * var1.x0 + 2.0F * (1.0F - var2) * var2 * var3 + var2 * var2 * var1.x1;
   }

   private float arcY(d.m var1, float var2) {
      float var3 = Math.abs(var1.x1 - var1.x0) + Math.abs(var1.y1 - var1.y0);
      float var4 = Math.min(var1.y0, var1.y1) - Math.min(160.0F, var3 * 0.35F);
      return (1.0F - var2) * (1.0F - var2) * var1.y0 + 2.0F * (1.0F - var2) * var2 * var4 + var2 * var2 * var1.y1;
   }

   private float random() {
      this.seed = this.seed * 1103515245 + 12345;
      return (this.seed >>> 8 & 65535) / 65535.0F;
   }

   private static final class m {
      float x0;
      float y0;
      float x1;
      float y1;
      float born;
      int color;
      Runnable land;
      boolean landed;
   }

   private static final class o {
      float x;
      float y;
      float vx;
      float vy;
      float born;
      float life;
      float size;
      float rise;
      int color;
   }

   private static final class r {
      float x;
      float y;
      float born;
      float life;
      float from;
      float to;
      int color;
   }
}
