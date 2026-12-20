package dev.uwuclient.ql;

import java.util.Arrays;

final class w {
   static final int LINE = 0;
   static final int BAND = 1;
   static final int MOTE = 2;
   static final int ORB = 3;
   static final int FLOATS = 20;
   static final float LINE_RADIUS = 0.03F;
   static final float GLOW_REACH = 0.3F;
   static final float PATH_WIDTH = 0.5F;
   static final float PATH_LINE = 0.024F;
   static final float PATH_LIFT = 0.02F;
   static final float HELIX_RADIUS = 0.12F;
   static final float HELIX_PITCH = 1.35F;
   static final float HEAD_FADE = 0.3F;
   private static final int MAX_CONTROLS = 2050;
   private static final int MAX_SAMPLES = 12300;
   private final float[] px = new float[2050];
   private final float[] py = new float[2050];
   private final float[] pz = new float[2050];
   private final float[] pAge = new float[2050];
   private final float[] pOdo = new float[2050];
   private final float[] cx = new float[12300];
   private final float[] cy = new float[12300];
   private final float[] cz = new float[12300];
   private final float[] cAge = new float[12300];
   private final float[] cOdo = new float[12300];
   private final float[] cArc = new float[12300];
   private final float[] tx = new float[12300];
   private final float[] ty = new float[12300];
   private final float[] tz = new float[12300];
   private int samples;
   private final float[] lx = new float[12300];
   private final float[] ly = new float[12300];
   private final float[] lz = new float[12300];
   private final float[] radius = new float[12300];
   private final float[] reach = new float[12300];
   private final float[] shade = new float[12300];
   private final float[] sideX = new float[12300];
   private final float[] sideZ = new float[12300];
   private final float[] v = new float[20];

   int path(g var1, double var2, w.i var4, w.c var5) {
      if (var4.style != y.STARDUST && var1.hasHead() && var1.count() != 0) {
         int var6 = 0;
         int var7 = var1.count();
         int var8 = 0;

         for (int var9 = 1; var9 <= var7; var9++) {
            if (var9 == var7 || var1.runStart(var9)) {
               var6 += this.run(var1, var8, var9, var9 == var7, var2, var4, var5);
               var8 = var9;
            }
         }

         return var6;
      } else {
         return 0;
      }
   }

   private int run(g var1, int var2, int var3, boolean var4, double var5, w.i var7, w.c var8) {
      int var9 = var2;
      int var10 = var2 + 1;

      while (var10 < var3 && var5 - var1.time(var10) >= var7.life) {
         var9 = var10++;
      }

      var10 = 0;

      for (int var11 = var9; var11 < var3 && var10 < 2049; var11++) {
         var10 = this.control(var10, var1.x(var11), var1.y(var11), var1.z(var11), (float)((var5 - var1.time(var11)) / var7.life), (float)var1.odo(var11), var7);
      }

      if (var4) {
         int var19 = var3 - 1;
         double var12 = var1.headX() - var1.x(var19);
         double var14 = var1.headY() - var1.y(var19);
         double var16 = var1.headZ() - var1.z(var19);
         if (var12 * var12 + var14 * var14 + var16 * var16 > 1.0E-6) {
            var10 = this.control(var10, var1.headX(), var1.headY(), var1.headZ(), (float)((var5 - var1.headTime()) / var7.life), (float)var1.headOdo(), var7);
         }
      }

      if (var10 >= 2 && !(this.pAge[var10 - 1] >= 1.0F)) {
         this.curve(var10, var7);
         this.tangents();

         return switch (var7.style) {
            case LINE -> this.line(var7, var8);
            case PATH -> this.band(var7, var8);
            case HELIX -> this.helix(var7, var8);
            case STARDUST -> 0;
         };
      } else {
         return 0;
      }
   }

   private int control(int var1, double var2, double var4, double var6, float var8, float var9, w.i var10) {
      this.px[var1] = (float)(var2 - var10.camX);
      this.py[var1] = (float)(var4 - var10.camY);
      this.pz[var1] = (float)(var6 - var10.camZ);
      this.pAge[var1] = Math.min(var8, 1.0F);
      this.pOdo[var1] = var9;
      return var1 + 1;
   }

   private void curve(int var1, w.i var2) {
      int var3 = 0;

      for (int var4 = 0; var4 < var1 - 1 && var3 < 12292; var4++) {
         int var5 = var4 - 1;
         int var6 = var4 + 2;
         float var7 = var5 >= 0 ? this.px[var5] : 2.0F * this.px[var4] - this.px[var4 + 1];
         float var8 = var5 >= 0 ? this.py[var5] : 2.0F * this.py[var4] - this.py[var4 + 1];
         float var9 = var5 >= 0 ? this.pz[var5] : 2.0F * this.pz[var4] - this.pz[var4 + 1];
         float var10 = var6 < var1 ? this.px[var6] : 2.0F * this.px[var4 + 1] - this.px[var4];
         float var11 = var6 < var1 ? this.py[var6] : 2.0F * this.py[var4 + 1] - this.py[var4];
         float var12 = var6 < var1 ? this.pz[var6] : 2.0F * this.pz[var4 + 1] - this.pz[var4];
         float var13 = this.px[var4];
         float var14 = this.py[var4];
         float var15 = this.pz[var4];
         float var16 = this.px[var4 + 1];
         float var17 = this.py[var4 + 1];
         float var18 = this.pz[var4 + 1];
         float var19 = angle(var13 - var7, var14 - var8, var15 - var9, var16 - var13, var17 - var14, var18 - var15)
            + angle(var16 - var13, var17 - var14, var18 - var15, var10 - var16, var11 - var17, var12 - var18);
         int var20 = Math.clamp((long)((int)Math.ceil(var19 / 0.06F)), 1, 6);
         if (var2.style == y.HELIX) {
            float var21 = Math.abs(this.pOdo[var4 + 1] - this.pOdo[var4]) * (float) (Math.PI * 2) / 1.35F;
            var20 = Math.max(var20, Math.clamp((long)((int)Math.ceil(var21 / 0.12F)), 1, 6));
         }

         float var30 = 0.0F;
         float var22 = var30 + knot(var7, var8, var9, var13, var14, var15);
         float var23 = var22 + knot(var13, var14, var15, var16, var17, var18);
         float var24 = var23 + knot(var16, var17, var18, var10, var11, var12);

         for (int var25 = 0; var25 < var20; var25++) {
            float var26 = (float)var25 / var20;
            float var27 = var22 + (var23 - var22) * var26;
            this.cx[var3] = centripetal(var7, var13, var16, var10, var30, var22, var23, var24, var27);
            this.cy[var3] = centripetal(var8, var14, var17, var11, var30, var22, var23, var24, var27);
            this.cz[var3] = centripetal(var9, var15, var18, var12, var30, var22, var23, var24, var27);
            this.cAge[var3] = this.pAge[var4] + (this.pAge[var4 + 1] - this.pAge[var4]) * var26;
            this.cOdo[var3] = this.pOdo[var4] + (this.pOdo[var4 + 1] - this.pOdo[var4]) * var26;
            var3++;
         }
      }

      this.cx[var3] = this.px[var1 - 1];
      this.cy[var3] = this.py[var1 - 1];
      this.cz[var3] = this.pz[var1 - 1];
      this.cAge[var3] = this.pAge[var1 - 1];
      this.cOdo[var3] = this.pOdo[var1 - 1];
      this.samples = ++var3;
      this.cArc[var3 - 1] = 0.0F;

      for (int var29 = var3 - 2; var29 >= 0; var29--) {
         this.cArc[var29] = this.cArc[var29 + 1]
            + distance(this.cx[var29], this.cy[var29], this.cz[var29], this.cx[var29 + 1], this.cy[var29 + 1], this.cz[var29 + 1]);
      }
   }

   private static float knot(float var0, float var1, float var2, float var3, float var4, float var5) {
      return Math.max((float)Math.sqrt(distance(var0, var1, var2, var3, var4, var5)), 0.001F);
   }

   static float centripetal(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = ((var5 - var8) * var0 + (var8 - var4) * var1) / (var5 - var4);
      float var10 = ((var6 - var8) * var1 + (var8 - var5) * var2) / (var6 - var5);
      float var11 = ((var7 - var8) * var2 + (var8 - var6) * var3) / (var7 - var6);
      float var12 = ((var6 - var8) * var9 + (var8 - var4) * var10) / (var6 - var4);
      float var13 = ((var7 - var8) * var10 + (var8 - var5) * var11) / (var7 - var5);
      return ((var6 - var8) * var12 + (var8 - var5) * var13) / (var6 - var5);
   }

   private void tangents() {
      int var1 = this.samples;

      for (int var2 = 0; var2 < var1; var2++) {
         int var3 = Math.max(var2 - 1, 0);
         int var4 = Math.min(var2 + 1, var1 - 1);
         float var5 = this.cx[var4] - this.cx[var3];
         float var6 = this.cy[var4] - this.cy[var3];
         float var7 = this.cz[var4] - this.cz[var3];
         float var8 = (float)Math.sqrt(var5 * var5 + var6 * var6 + var7 * var7);
         if (var8 < 1.0E-6F) {
            this.tx[var2] = var2 > 0 ? this.tx[var2 - 1] : 1.0F;
            this.ty[var2] = var2 > 0 ? this.ty[var2 - 1] : 0.0F;
            this.tz[var2] = var2 > 0 ? this.tz[var2 - 1] : 0.0F;
         } else {
            this.tx[var2] = var5 / var8;
            this.ty[var2] = var6 / var8;
            this.tz[var2] = var7 / var8;
         }
      }
   }

   private int line(w.i var1, w.c var2) {
      int var3 = this.samples;

      for (int var4 = 0; var4 < var3; var4++) {
         float var5 = this.cAge[var4];
         float var6 = (float)Math.sqrt(1.0F - var5);
         this.lx[var4] = this.cx[var4];
         this.ly[var4] = this.cy[var4];
         this.lz[var4] = this.cz[var4];
         this.radius[var4] = 0.03F * var1.size * var6;
         this.reach[var4] = this.radius[var4] + 0.3F * var1.size * (0.4F + 0.6F * var6);
         this.shade[var4] = this.headFade(var4, var1);
      }

      return this.segments(var2, 0);
   }

   private int band(w.i var1, w.c var2) {
      int var3 = this.samples;
      float var4 = 1.0F;
      float var5 = 0.0F;

      for (int var6 = 0; var6 < var3; var6++) {
         float var7 = -this.tz[var6];
         float var8 = this.tx[var6];
         float var9 = (float)Math.sqrt(var7 * var7 + var8 * var8);
         if (var9 > 0.2F) {
            var7 /= var9;
            var8 /= var9;
            var4 = var7;
            var5 = var8;
         } else {
            var7 = var4;
            var8 = var5;
         }

         this.sideX[var6] = var7;
         this.sideZ[var6] = var8;
         float var10 = (float)Math.sqrt(1.0F - this.cAge[var6]);
         this.reach[var6] = 0.5F * var1.size * (0.45F + 0.55F * var10);
         this.radius[var6] = 0.024F * var1.size * (0.5F + 0.5F * var10);
         this.shade[var6] = this.headFade(var6, var1);
      }

      int var11 = 0;

      for (int var13 = 0; var13 < var3 - 1; var13++) {
         if (!this.gone(var13)) {
            int var15 = var13 + 1;
            this.bandVertex(var2, var13, -1.0F);
            this.bandVertex(var2, var15, -1.0F);
            this.bandVertex(var2, var15, 1.0F);
            this.bandVertex(var2, var13, 1.0F);
            var11++;
         }
      }

      return var11;
   }

   private void bandVertex(w.c var1, int var2, float var3) {
      float[] var4 = this.v;
      float var5 = this.reach[var2];
      var4[0] = this.cx[var2] + this.sideX[var2] * var5 * var3;
      var4[1] = this.cy[var2] + 0.02F;
      var4[2] = this.cz[var2] + this.sideZ[var2] * var5 * var3;
      var4[3] = 1.0F;
      var4[4] = var3;
      var4[5] = var5;
      var4[6] = this.radius[var2];
      var4[7] = 0.0F;
      var4[8] = 0.0F;
      var4[9] = 0.0F;
      var4[10] = 0.0F;
      var4[11] = 0.0F;
      var4[12] = this.cAge[var2];
      var4[13] = this.cArc[var2];
      var4[14] = this.shade[var2];
      var4[15] = this.cOdo[var2];
      var4[16] = 0.0F;
      var4[17] = 0.0F;
      var4[18] = 0.0F;
      var4[19] = 0.0F;
      var1.vertex(var4, -1);
   }

   private int helix(w.i var1, w.c var2) {
      int var3 = this.samples;
      int var4 = 0;

      for (int var5 = 0; var5 < 2; var5++) {
         float var6 = 1.0F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var3; var8++) {
            float var9 = this.tx[var8];
            float var10 = this.ty[var8];
            float var11 = this.tz[var8];
            float var12 = -var11;
            float var14 = (float)Math.sqrt(var12 * var12 + var9 * var9);
            float var13;
            if (var14 > 0.2F) {
               var12 /= var14;
               var13 = var9 / var14;
               var6 = var12;
               var7 = var13;
            } else {
               var12 = var6;
               var13 = var7;
            }

            float var15 = var10 * var13;
            float var16 = var11 * var12 - var9 * var13;
            float var17 = -var10 * var12;
            float var18 = (float)Math.sqrt(var15 * var15 + var16 * var16 + var17 * var17);
            if (var18 > 1.0E-6F) {
               var15 /= var18;
               var16 /= var18;
               var17 /= var18;
            }

            float var19 = this.cAge[var8];
            float var20 = smoothstep(0.0F, 0.9F, this.cArc[var8]) * (1.0F - 0.65F * var19 * var19);
            float var21 = 0.12F * var1.size * var20;
            float var22 = this.cOdo[var8] * (float) (Math.PI * 2) / 1.35F - var1.time * 1.1F + var5 * (float) Math.PI;
            float var23 = (float)Math.cos(var22);
            float var24 = (float)Math.sin(var22);
            float var25 = (var12 * var23 + var15 * var24) * var21;
            float var26 = var16 * var24 * var21;
            float var27 = (var13 * var23 + var17 * var24) * var21;
            this.lx[var8] = this.cx[var8] + var25;
            this.ly[var8] = this.cy[var8] + var26;
            this.lz[var8] = this.cz[var8] + var27;
            float var28 = (float)Math.sqrt(1.0F - var19);
            this.radius[var8] = 0.0216F * var1.size * var28;
            this.reach[var8] = this.radius[var8] + 0.22500001F * var1.size * (0.4F + 0.6F * var28);
            float var29 = (float)Math.sqrt(var25 * var25 + var26 * var26 + var27 * var27);
            float var30 = (float)Math.sqrt(this.cx[var8] * this.cx[var8] + this.cy[var8] * this.cy[var8] + this.cz[var8] * this.cz[var8]);
            float var31 = var29 > 1.0E-5F && var30 > 1.0E-5F
               ? -(var25 * this.cx[var8] + var26 * this.cy[var8] + var27 * this.cz[var8]) / (var29 * var30)
               : 0.0F;
            this.shade[var8] = this.headFade(var8, var1) * (0.8F + 0.2F * var31);
         }

         var4 += this.segments(var2, var5);
      }

      return var4;
   }

   private float headFade(int var1, w.i var2) {
      return smoothstep(0.0F, Math.max(var2.headFade, 0.3F), this.cArc[var1]);
   }

   private boolean gone(int var1) {
      return this.cAge[var1] >= 1.0F && this.cAge[var1 + 1] >= 1.0F || this.shade[var1] <= 0.0F && this.shade[var1 + 1] <= 0.0F;
   }

   private int segments(w.c var1, int var2) {
      int var3 = 0;
      float[] var4 = this.v;

      for (int var5 = 0; var5 < this.samples - 1; var5++) {
         if (!this.gone(var5)) {
            int var6 = var5 + 1;
            var4[0] = this.lx[var5];
            var4[1] = this.ly[var5];
            var4[2] = this.lz[var5];
            var4[3] = 0.0F;
            var4[4] = this.lx[var6];
            var4[5] = this.ly[var6];
            var4[6] = this.lz[var6];
            var4[7] = var2;
            var4[8] = this.radius[var5];
            var4[9] = this.radius[var6];
            var4[10] = this.reach[var5];
            var4[11] = this.reach[var6];
            var4[12] = this.cAge[var5];
            var4[13] = this.cAge[var6];
            var4[14] = this.cArc[var5];
            var4[15] = this.cArc[var6];
            var4[16] = this.shade[var5];
            var4[17] = this.shade[var6];
            var4[18] = this.cOdo[var5];
            var4[19] = this.cOdo[var6];

            for (int var7 = 0; var7 < 4; var7++) {
               var1.vertex(var4, -1);
            }

            var3++;
         }
      }

      return var3;
   }

   int motes(p var1, w.i var2, w.c var3) {
      float[] var4 = this.v;
      Arrays.fill(var4, 0.0F);

      for (int var5 = 0; var5 < var1.count(); var5++) {
         var4[0] = (float)(var1.x(var5) - var2.camX);
         var4[1] = (float)(var1.y(var5) - var2.camY);
         var4[2] = (float)(var1.z(var5) - var2.camZ);
         var4[3] = 2.0F;
         var4[4] = var1.size(var5);
         var4[5] = var1.phase(var5);
         var4[12] = var1.progress(var5);

         for (int var6 = 0; var6 < 4; var6++) {
            var3.vertex(var4, 0xFF000000 | var1.color(var5));
         }
      }

      return var1.count();
   }

   int orb(float var1, float var2, float var3, float var4, w.c var5) {
      float[] var6 = this.v;
      Arrays.fill(var6, 0.0F);
      var6[0] = var1;
      var6[1] = var2;
      var6[2] = var3;
      var6[3] = 3.0F;
      var6[4] = var4;

      for (int var7 = 0; var7 < 4; var7++) {
         var5.vertex(var6, -1);
      }

      return 1;
   }

   private static float distance(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var3 - var0;
      float var7 = var4 - var1;
      float var8 = var5 - var2;
      return (float)Math.sqrt(var6 * var6 + var7 * var7 + var8 * var8);
   }

   private static float angle(float var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = (float)Math.sqrt(var0 * var0 + var1 * var1 + var2 * var2);
      float var7 = (float)Math.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
      if (!(var6 < 1.0E-6F) && !(var7 < 1.0E-6F)) {
         float var8 = Math.clamp((var0 * var3 + var1 * var4 + var2 * var5) / (var6 * var7), -1.0F, 1.0F);
         return (float)Math.acos(var8);
      } else {
         return 0.0F;
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   interface c {
      void vertex(float[] var1, int var2);
   }

   static final class i {
      y style = y.LINE;
      float life = 1.2F;
      float size = 1.0F;
      float glow = 0.6F;
      float time;
      double camX;
      double camY;
      double camZ;
      float headFade = 0.3F;
   }
}
