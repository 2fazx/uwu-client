package dev.uwuclient.oz;

import dev.uwuclient.er.v;
import dev.uwuclient.oq.o;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class b {
   public static final float HEIGHT = 32.0F;
   private static final float[][] REST = new float[][]{
      {0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F}, {-5.0F, 2.0F, 0.0F}, {5.0F, 2.0F, 0.0F}, {-1.9F, 12.0F, 0.0F}, {1.9F, 12.0F, 0.0F}
   };
   private static final dev.uwuclient.e8.x.d FIGURE = new dev.uwuclient.e8.x.d();
   private static final o LEAD = new o();
   private static final o PARTNER = new o();
   private static final Quaternionf ROOT = new Quaternionf();
   private static final Quaternionf PART = new Quaternionf();
   private static final Quaternionf VIEW = new Quaternionf();
   private static final Vector3f V = new Vector3f();
   private static final float[][] J = new float[16][3];
   private static final int HEAD = 0;
   private static final int NECK = 1;
   private static final int HIPS = 2;
   private static final int HEAD_UP = 3;
   private static final int R_ARM = 4;
   private static final int L_ARM = 7;
   private static final int R_LEG = 10;
   private static final int L_LEG = 13;

   private b() {
   }

   static void draw(dev.uwuclient.er.w var0, h var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      var1.pose(var2, LEAD, null);
      if (var1.partnerPose(var2, PARTNER)) {
         float var8 = Math.copySign(var5 * 0.23F, var1.partnerOffset);
         draw(var0, PARTNER, var3 + var8, var4, var5 * 0.88F, var6, v.shade(var7, -0.19F));
         draw(var0, LEAD, var3 - var8, var4, var5 * 0.88F, var6, var7);
      } else {
         draw(var0, LEAD, var3, var4, var5, var6, var7);
      }
   }

   public static void draw(dev.uwuclient.er.w var0, o var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var4 / 32.0F;
      joints(var1, var5, 0.1F);
      int var8 = v.withAlpha(var6, v.alpha(var6) / 255.0F * 0.62F);
      float var9 = 3.7F * var7;
      float var10 = 3.3F * var7;
      boolean var11 = J[5][2] + J[6][2] > J[8][2] + J[9][2];
      boolean var12 = J[11][2] + J[12][2] > J[14][2] + J[15][2];
      limb(var0, var12 ? 10 : 13, var2, var3, var7, var9, var8);
      limb(var0, var11 ? 4 : 7, var2, var3, var7, var10, var8);
      float var13 = var2 + J[1][0] * var7;
      float var14 = var3 + J[1][1] * var7;
      float var15 = var2 + J[2][0] * var7;
      float var16 = var3 + J[2][1] * var7;
      float var17 = var15 - var13;
      float var18 = var16 - var14;
      float var19 = (float)Math.sqrt(var17 * var17 + var18 * var18);
      float var20 = 7.4F * var7;
      var0.push();
      var0.translate(var13, var14);
      var0.rotate((float)Math.atan2(var18, var17) - (float) (Math.PI / 2));
      var0.roundRect(-var20 / 2.0F, -0.4F * var7, var20, var19 + 0.8F * var7, 1.7F * var7, var6);
      var0.pop();
      float var21 = var2 + J[0][0] * var7;
      float var22 = var3 + J[0][1] * var7;
      float var23 = J[3][0] - J[0][0];
      float var24 = J[3][1] - J[0][1];
      float var25 = 8.2F * var7;
      var0.push();
      var0.translate(var21, var22);
      var0.rotate((float)Math.atan2(var23, -var24));
      var0.roundRect(-var25 / 2.0F, -var25 / 2.0F, var25, var25, 2.1F * var7, var6);
      var0.pop();
      limb(var0, var12 ? 13 : 10, var2, var3, var7, var9, var6);
      limb(var0, var11 ? 7 : 4, var2, var3, var7, var10, var6);
   }

   private static void limb(dev.uwuclient.er.w var0, int var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = var2 + J[var1][0] * var4;
      float var8 = var3 + J[var1][1] * var4;
      float var9 = var2 + J[var1 + 1][0] * var4;
      float var10 = var3 + J[var1 + 1][1] * var4;
      float var11 = var2 + J[var1 + 2][0] * var4;
      float var12 = var3 + J[var1 + 2][1] * var4;
      var0.line(var7, var8, var9, var10, var5, var6);
      var0.line(var9, var10, var11, var12, var5, var6);
   }

   private static void joints(o var0, float var1, float var2) {
      dev.uwuclient.e8.x.d var3 = FIGURE;

      for (int var4 = 0; var4 < 6; var4++) {
         var3.x[var4] = REST[var4][0];
         var3.y[var4] = REST[var4][1];
         var3.z[var4] = REST[var4][2];
         var3.xRot[var4] = var3.yRot[var4] = var3.zRot[var4] = 0.0F;
         var3.bend[var4] = 0.0F;
      }

      byte var5 = 6;
      var3.x[var5] = var3.y[var5] = var3.z[var5] = 0.0F;
      var3.xRot[var5] = var3.yRot[var5] = var3.zRot[var5] = 0.0F;
      dev.uwuclient.e8.x.b.write(var3, var0, m.STANDARD, 1.0F);
      ROOT.rotationZYX(var3.zRot[var5], var3.yRot[var5], var3.xRot[var5]);
      VIEW.rotationX(-var2).rotateY(var1);
      point(var3, 0, 0.0F, -4.0F, 0.0F, 0);
      point(var3, 0, 0.0F, -9.0F, 0.0F, 3);
      point(var3, 1, 0.0F, 0.4F, 0.0F, 1);
      point(var3, 1, 0.0F, 11.6F, 0.0F, 2);
      arm(var3, 2, -1.0F, 4);
      arm(var3, 3, 1.0F, 7);
      leg(var3, 4, 10);
      leg(var3, 5, 13);
   }

   private static void arm(dev.uwuclient.e8.x.d var0, int var1, float var2, int var3) {
      float var4 = var0.bend[var1];
      point(var0, var1, var2, 0.2F, 0.0F, var3);
      point(var0, var1, var2, 4.0F, 0.0F, var3 + 1);
      point(var0, var1, var2, 4.0F + 5.4F * (float)Math.cos(var4), -5.4F * (float)Math.sin(var4), var3 + 2);
   }

   private static void leg(dev.uwuclient.e8.x.d var0, int var1, int var2) {
      float var3 = var0.bend[var1];
      point(var0, var1, 0.0F, 0.6F, 0.0F, var2);
      point(var0, var1, 0.0F, 6.0F, 0.0F, var2 + 1);
      point(var0, var1, 0.0F, 6.0F + 4.6F * (float)Math.cos(var3), 4.6F * (float)Math.sin(var3), var2 + 2);
   }

   private static void point(dev.uwuclient.e8.x.d var0, int var1, float var2, float var3, float var4, int var5) {
      byte var6 = 6;
      PART.rotationZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1]).transform(V.set(var2, var3, var4)).add(var0.x[var1], var0.y[var1], var0.z[var1]);
      ROOT.transform(V).add(var0.x[var6], var0.y[var6], var0.z[var6]);
      V.sub(0.0F, m.STANDARD.ground(), 0.0F);
      VIEW.transform(V);
      J[var5][0] = V.x;
      J[var5][1] = V.y;
      J[var5][2] = V.z;
   }
}
