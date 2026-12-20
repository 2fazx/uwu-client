package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;

public final class f {
   public static final float HEIGHT = 214.0F;
   private static final float TOP = 51.0F;
   private static final float BOTTOM = 8.0F;
   private static final int N = 12;
   private static final float FALL = 0.34F;
   private static final float CYCLE = 3.4F;
   private static final float REACH = 5.2F;
   private static final float DEPTH = 0.4F;
   private final dev.uwuclient.e9.z module;
   private final Object hoverKey = new Object();
   private final float[] heights = new float[625];
   private final float[] shines = new float[625];
   private float time = 1.4F;
   private float x;
   private float y;
   private float w;
   private boolean interactive;

   public f(dev.uwuclient.e9.z var1) {
      this.module = var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Land, and the ground answers", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "A wave runs through the blocks around you", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = var3 + 51.0F;
      float var8 = 155.0F;
      boolean var9 = var5 && var1.hover(this.hoverKey, var2, var7, var4, var8, dev.uwuclient.e7.e.s.a.HAND);
      this.time = this.time + var1.dt;
      if (this.time > 3.4F) {
         this.time -= 3.4F;
      }

      var6.roundRectGradient(var2, var7, var4, var8, 12.0F, 90.0F, B0.m32(-15396828), B0.m32(-16317171));
      var6.pushClip(var2, var7, var4, var8, 12.0F);
      this.floor(var6, var2 + var4 * 0.5F, var7 + var8 * 0.47F, var4, var8);
      var6.popClip();
      var6.roundRectOutline(var2, var7, var4, var8, 12.0F, 1.0F, var9 ? B0.m32(1086692853) : B0.m32(633708021));
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "CLICK TO LAND", var2 + 14.0F, var7 + 12.0F, 8.5F, var9 ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3);
   }

   private void floor(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5) {
      dev.uwuclient.et.s var6 = dev.uwuclient.et.s.resolve(this.module.palette.get(), this.module.color.argb());
      float var7 = this.module.strength.floatValue();
      float var8 = this.module.size.floatValue();
      float var9 = this.module.glow.floatValue();
      dev.uwuclient.e9.d.h var10 = new dev.uwuclient.e9.d.h(0.0, 0.0, 0.0, 0.34F, 5.2F * (0.6F + 0.4F * var8), 0.4F * (0.5F + 0.5F * var7), 0.15F, 0);
      byte var11 = 25;

      for (int var12 = -12; var12 <= 12; var12++) {
         for (int var13 = -12; var13 <= 12; var13++) {
            int var14 = (var12 + 12) * var11 + var13 + 12;
            this.heights[var14] = -dev.uwuclient.e9.d.sink(var10, var13, var12, 0.0, this.time);
            this.shines[var14] = dev.uwuclient.e9.d.shine(var10, var13, var12, 0.0, this.time);
         }
      }

      float var36 = Math.clamp(var4 / 22.0F, 20.0F, 34.0F);
      float var37 = var36 * 0.42F;
      float var38 = var36 * 1.35F;
      int var15 = vivid(var6.first);
      int var16 = vivid(var6.second);
      int var17 = dev.uwuclient.er.v.lerp(var15, -1, 0.5F);

      for (int var18 = -24; var18 <= 24; var18++) {
         for (int var19 = -12; var19 <= 12; var19++) {
            int var20 = var18 - var19;
            if (var20 >= -12 && var20 <= 12) {
               int var21 = (var20 + 12) * var11 + var19 + 12;
               float var22 = var2 + (var19 - var20) * var36;
               float var23 = var3 + (var19 + var20) * var37 - this.heights[var21] * var38;
               if (!(var22 + var36 < var2 - var4 * 0.5F)
                  && !(var22 - var36 > var2 + var4 * 0.5F)
                  && !(var23 + var37 < var3 - var5 * 0.5F)
                  && !(var23 - var37 - var38 > var3 + var5 * 0.6F)) {
                  float var24 = (var22 - var2) / (var4 * 0.5F);
                  float var25 = (var23 - var3) / (var5 * 0.62F);
                  float var26 = Math.clamp(1.25F - (float)Math.sqrt(var24 * var24 + var25 * var25), 0.0F, 1.0F);
                  float var27 = this.shines[var21];
                  float var28 = (var19 * 73 + var20 * 151 & 7) / 7.0F;
                  int var29 = dev.uwuclient.er.v.lerp(B0.m32(-14279107), B0.m32(-13753271), var28);
                  int var30 = dev.uwuclient.er.v.lerp(var29, B0.m32(-12372629), Math.min(var27, 1.0F) * 0.85F);
                  var30 = dev.uwuclient.er.v.lerp(B0.m32(-16054252), var30, var26);
                  int var31 = dev.uwuclient.er.v.lerp(var30, B0.m32(-11451527), 0.18F * var26);
                  var1.triangle(var22, var23 - var37, var22 + var36, var23, var22, var23 + var37, var31, var30, var30);
                  var1.triangle(var22, var23 - var37, var22, var23 + var37, var22 - var36, var23, var31, var30, var30);
                  int var32 = dev.uwuclient.er.v.withAlpha(-1, 0.07F * var26);
                  var1.line(var22 - var36, var23, var22, var23 - var37, 0.8F, var32);
                  var1.line(var22, var23 - var37, var22 + var36, var23, 0.8F, var32);
                  int var33 = (var20 + 12) * var11 + Math.min(var19 + 1 + 12, var11 - 1);
                  int var34 = Math.min(var20 + 1 + 12, var11 - 1) * var11 + var19 + 12;
                  float var35 = var9 * var26 * (0.55F + 0.45F * var27);
                  this.side(
                     var1,
                     var22 + var36,
                     var23,
                     var22,
                     var23 + var37,
                     this.heights[var21] * var38,
                     this.heights[var33] * var38,
                     var35,
                     var30,
                     var17,
                     var15,
                     var16
                  );
                  this.side(
                     var1,
                     var22 - var36,
                     var23,
                     var22,
                     var23 + var37,
                     this.heights[var21] * var38,
                     this.heights[var34] * var38,
                     var35,
                     var30,
                     var17,
                     var15,
                     var16
                  );
               }
            }
         }
      }

      this.drop(var1, var2, var3, var36, var37, var38, var17, var15);
   }

   private void side(
      dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12
   ) {
      float var13 = var6 - var7;
      if (!(var13 < 0.4F)) {
         float var14 = Math.max(Math.min(var6, var13), 0.0F);
         if (var14 > 0.4F) {
            int var15 = dev.uwuclient.er.v.lerp(var9, -16777216, 0.35F);
            var1.triangle(var2, var3, var4, var5, var4, var5 + var14, var15, var15, var15);
            var1.triangle(var2, var3, var4, var5 + var14, var2, var3 + var14, var15, var15, var15);
         }

         float var20 = var13 - var14;
         float var16 = Math.min(var13 / 7.0F, 1.0F) * var8;
         if (var20 > 0.4F) {
            int var18 = dev.uwuclient.er.v.lerp(B0.m32(-15594208), var10, Math.min(var16 * 1.3F, 1.0F));
            int var19 = dev.uwuclient.er.v.lerp(B0.m32(-15922922), var12, var16 * 0.45F);
            var1.triangle(var2, var3 + var14, var4, var5 + var14, var4, var5 + var13, var19, var19, var18);
            var1.triangle(var2, var3 + var14, var4, var5 + var13, var2, var3 + var13, var19, var18, var18);
         }

         if (var16 > 0.02F) {
            int var17 = dev.uwuclient.er.v.withAlpha(var11, 0.16F * var16);
            var1.line(var2, var3 + var13, var4, var5 + var13, 7.0F, var17, var17);
            int var21 = dev.uwuclient.er.v.withAlpha(var10, Math.min(var16 * 1.4F, 1.0F));
            var1.line(var2, var3 + var13, var4, var5 + var13, 1.6F, var21, var21);
         }
      }
   }

   private void drop(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var9 = Math.min(this.time / 0.34F, 1.0F);
      float var10 = (1.0F - var9 * var9) * var6 * 3.2F;
      float var11 = var4 * 0.3F;
      float var12 = var3 - var11 * 0.7F;
      float var13 = this.time - 0.34F;
      var1.softCircle(var2, var3, var11 * (1.6F - 0.5F * var9), var11 * 0.9F, dev.uwuclient.er.v.withAlpha(-16777216, 0.2F + 0.3F * var9));
      if (var13 >= 0.0F && var13 < 0.5F) {
         float var14 = var13 / 0.5F;
         var1.softCircle(var2, var3, var4 * (0.7F + 2.8F * var14), var4 * 0.9F, dev.uwuclient.er.v.withAlpha(var8, 0.4F * (1.0F - var14) * (1.0F - var14)));
      }

      var1.softCircle(var2, var12 - var10, var11 * 2.4F, var11 * 1.8F, dev.uwuclient.er.v.withAlpha(var8, 0.3F));
      var1.circle(var2, var12 - var10, var11, var7);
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
