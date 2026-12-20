package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o1.g;

public final class j {
   public static final float HEIGHT = 214.0F;
   private static final float TOP = 51.0F;
   private static final float BOTTOM = 8.0F;
   private static final int FLOOR = 3;
   private static final int[][] BUILD = new int[][]{{0, 0, -1}, {1, 0, -1}, {-1, 0, 0}, {0, 0, 0}, {0, 1, -1}, {1, 0, 0}, {0, 1, 0}};
   private static final float LEAD = 0.45F;
   private static final float HOLD = 1.1F;
   private final dev.uwuclient.o1.l module;
   private final Object hoverKey = new Object();
   private final g.e pose = new g.e();
   private final float[] sx = new float[8];
   private final float[] sy = new float[8];
   private float time;
   private float x;
   private float y;
   private float w;
   private boolean interactive;

   public j(dev.uwuclient.o1.l var1) {
      this.module = var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Build, and every block grows into place", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "Each one springs to its size as you place it", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = var3 + 51.0F;
      float var8 = 155.0F;
      boolean var9 = var5 && var1.hover(this.hoverKey, var2, var7, var4, var8, dev.uwuclient.e7.e.s.a.HAND);
      this.time = this.time + var1.dt;
      float var10 = this.cycle();
      if (this.time > var10) {
         this.time -= var10;
      }

      var6.roundRectGradient(var2, var7, var4, var8, 12.0F, 90.0F, B0.m32(-15396828), B0.m32(-16317171));
      var6.pushClip(var2, var7, var4, var8, 12.0F);
      this.scene(var6, var2 + var4 * 0.5F, var7 + var8 * 0.6F, var4, var8);
      var6.popClip();
      var6.roundRectOutline(var2, var7, var4, var8, 12.0F, 1.0F, var9 ? B0.m32(1086692853) : B0.m32(633708021));
      var6.text(
         dev.uwuclient.er.o.y.MEDIUM, "CLICK TO BUILD AGAIN", var2 + 14.0F, var7 + 12.0F, 8.5F, var9 ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3
      );
   }

   private float interval() {
      return Math.clamp(this.module.duration.floatValue() * 0.55F, 0.16F, 0.45F);
   }

   private float placedAt(int var1) {
      return 0.45F + var1 * this.interval();
   }

   private float finished() {
      return this.placedAt(BUILD.length - 1) + this.module.duration.floatValue() + 1.1F;
   }

   private float brokenAt(int var1) {
      return this.finished() + (BUILD.length - 1 - var1) * this.interval() * 0.7F;
   }

   private float cycle() {
      return this.module.breaking.enabled() ? this.brokenAt(0) + this.module.duration.floatValue() * 0.8F + 0.5F : this.finished() + 0.45F;
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5) {
      dev.uwuclient.et.s var6 = dev.uwuclient.et.s.resolve(this.module.palette.get(), this.module.color.argb());
      float var7 = Math.clamp(var4 / 15.0F, 18.0F, 30.0F);
      float var8 = var7 * 0.5F;
      float var9 = var7 * 1.12F;
      float var10 = this.module.breaking.enabled() ? 1.0F : 1.0F - Math.clamp((this.time - this.finished()) / 0.35F, 0.0F, 1.0F);
      this.floor(var1, var2, var3, var4, var5, var7, var8);

      for (int var11 = -6; var11 <= 6; var11++) {
         for (int var12 = 0; var12 < 3; var12++) {
            for (int var13 = 0; var13 < BUILD.length; var13++) {
               int[] var14 = BUILD[var13];
               if (var14[0] + var14[2] == var11 && var14[1] == var12) {
                  this.block(var1, var13, var2, var3, var7, var8, var9, var6, var10);
               }
            }
         }
      }
   }

   private void floor(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      for (int var8 = -3; var8 <= 3; var8++) {
         for (int var9 = -3; var9 <= 3; var9++) {
            float var10 = var2 + (var9 - var8) * var6;
            float var11 = var3 + (var9 + var8) * var7;
            float var12 = (var10 - var2) / (var4 * 0.5F);
            float var13 = (var11 - var3) / (var5 * 0.55F);
            float var14 = Math.clamp(1.2F - (float)Math.sqrt(var12 * var12 + var13 * var13), 0.0F, 1.0F);
            float var15 = (var9 * 73 + var8 * 151 & 7) / 7.0F;
            int var16 = dev.uwuclient.er.v.lerp(B0.m32(-16054252), dev.uwuclient.er.v.lerp(B0.m32(-14542281), B0.m32(-14016190), var15), var14);
            int var17 = dev.uwuclient.er.v.lerp(var16, B0.m32(-12240791), 0.16F * var14);
            var1.triangle(var10, var11 - var7, var10 + var6, var11, var10, var11 + var7, var17, var16, var16);
            var1.triangle(var10, var11 - var7, var10, var11 + var7, var10 - var6, var11, var17, var16, var16);
            int var18 = dev.uwuclient.er.v.withAlpha(-1, 0.06F * var14);
            var1.line(var10 - var6, var11, var10, var11 - var7, 0.8F, var18);
            var1.line(var10, var11 - var7, var10 + var6, var11, 0.8F, var18);
         }
      }
   }

   private void block(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, float var7, dev.uwuclient.et.s var8, float var9) {
      float var10 = this.module.duration.floatValue();
      float var11 = this.time - this.placedAt(var2);
      if (!(var11 < 0.0F) && !(var9 <= 0.0F)) {
         boolean var12 = this.module.breaking.enabled() && this.time >= this.brokenAt(var2);
         g.o var13 = this.module.motionStyle();
         if (var12) {
            float var14 = (this.time - this.brokenAt(var2)) / (var10 * 0.8F);
            if (var14 >= 1.0F) {
               return;
            }

            g.broken(var14, this.pose);
         } else {
            g.placed(var13, var11 / var10, this.module.bounce.floatValue(), this.pose);
         }

         boolean var28 = !var12 && var13.fromFace();
         int[] var15 = BUILD[var2];
         float var16 = var28 ? 0.0F : 0.5F;
         float var17 = (float)Math.cos(this.pose.turn);
         float var18 = (float)Math.sin(this.pose.turn);

         for (int var19 = 0; var19 < 8; var19++) {
            float var20 = ((var19 & 1) == 0 ? 0.0F : 1.0F) - 0.5F;
            float var21 = ((var19 & 2) == 0 ? 0.0F : 1.0F) - var16;
            float var22 = ((var19 & 4) == 0 ? 0.0F : 1.0F) - 0.5F;
            var20 *= this.pose.across;
            var22 *= this.pose.across;
            var21 *= this.pose.along;
            float var23 = var20 * var17 + var22 * var18;
            float var24 = -var20 * var18 + var22 * var17;
            float var25 = var15[0] + 0.5F + var23;
            float var26 = var15[1] + var16 + var21 + this.pose.lift;
            float var27 = var15[2] + 0.5F + var24;
            this.sx[var19] = var3 + (var25 - var27) * var5;
            this.sy[var19] = var4 + (var25 + var27 - 1.0F) * var6 - var26 * var7;
         }

         float var29 = Math.max(this.pose.across, 0.0F);
         float var31 = this.module.glow.floatValue() * this.pose.glow;
         int var33 = dev.uwuclient.er.v.lerp(vivid(var8.first), -1, 0.45F);
         float var35 = var3 + (var15[0] - var15[2]) * var5;
         float var36 = var4 + (var15[0] + var15[2]) * var6 - var15[1] * var7;
         var1.softCircle(var35, var36, var5 * 0.75F * var29, var5 * 0.5F, dev.uwuclient.er.v.withAlpha(-16777216, 0.35F * var9 * Math.min(var29, 1.0F)));
         if (var31 > 0.01F) {
            float var37 = 0.0F;
            float var39 = 0.0F;

            for (int var41 = 0; var41 < 8; var41++) {
               var37 += this.sx[var41] / 8.0F;
               var39 += this.sy[var41] / 8.0F;
            }

            var1.softCircle(var37, var39, var5 * (0.9F + 0.6F * var29), var5 * 0.9F, dev.uwuclient.er.v.withAlpha(vivid(var8.first), 0.42F * var31 * var9));
         }

         float var38 = (var2 * 37 & 7) / 7.0F;
         int var40 = dev.uwuclient.er.v.lerp(B0.m32(-11912328), B0.m32(-10859892), var38);
         int var42 = this.lit(dev.uwuclient.er.v.lerp(var40, B0.m32(-8492108), 0.35F), var33, var31, var9);
         this.side(var1, 1, 5, 3, 7, var17, -var18, var40, var33, var31, var9);
         this.side(var1, 4, 5, 6, 7, var18, var17, var40, var33, var31, var9);
         this.side(var1, 0, 4, 2, 6, -var17, var18, var40, var33, var31, var9);
         this.side(var1, 0, 1, 2, 3, -var18, -var17, var40, var33, var31, var9);
         int var43 = dev.uwuclient.er.v.lerp(var42, -1, 0.08F * var9);
         var1.triangle(this.sx[2], this.sy[2], this.sx[3], this.sy[3], this.sx[7], this.sy[7], var43, var42, var42);
         var1.triangle(this.sx[2], this.sy[2], this.sx[7], this.sy[7], this.sx[6], this.sy[6], var43, var42, var42);
      }
   }

   private void side(dev.uwuclient.er.w var1, int var2, int var3, int var4, int var5, float var6, float var7, int var8, int var9, float var10, float var11) {
      if (!(var6 + var7 <= 0.02F)) {
         float var12 = 0.5F + 0.22F * var6 - 0.04F * var7;
         int var13 = dev.uwuclient.er.v.lerp(B0.m32(-15922664), var8, Math.clamp(var12, 0.0F, 1.0F) * 1.25F);
         int var14 = this.lit(var13, var9, var10, var11);
         int var15 = this.lit(dev.uwuclient.er.v.lerp(var13, -1, 0.06F), var9, var10, var11);
         var1.triangle(this.sx[var2], this.sy[var2], this.sx[var3], this.sy[var3], this.sx[var5], this.sy[var5], var14, var14, var15);
         var1.triangle(this.sx[var2], this.sy[var2], this.sx[var5], this.sy[var5], this.sx[var4], this.sy[var4], var14, var15, var15);
      }
   }

   private int lit(int var1, int var2, float var3, float var4) {
      int var5 = dev.uwuclient.er.v.lerp(var1, var2, Math.clamp(var3 * 0.8F, 0.0F, 1.0F));
      return dev.uwuclient.er.v.lerp(B0.m32(-16317171), var5, var4);
   }

   private static int vivid(int var0) {
      float var1 = (var0 >> 16 & 0xFF) / 255.0F;
      float var2 = (var0 >> 8 & 0xFF) / 255.0F;
      float var3 = (var0 & 0xFF) / 255.0F;
      float var4 = 0.299F * var1 + 0.587F * var2 + 0.114F * var3;
      return dev.uwuclient.er.v.argb(1.0F, clamp(var4 + (var1 - var4) * 1.45F), clamp(var4 + (var2 - var4) * 1.45F), clamp(var4 + (var3 - var4) * 1.45F));
   }

   private static float clamp(float var0) {
      return Math.clamp(var0, 0.0F, 1.0F);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w) && !(var2 < this.y + 51.0F) && !(var2 >= this.y + 214.0F - 8.0F)) {
         this.time = 0.0F;
         B0.m37(dev.uwuclient.or.h.CLICK);
         return true;
      } else {
         return false;
      }
   }
}
