package dev.uwuclient.e8.x;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.oq.o;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class b {
   private static final Vector3f P = new Vector3f();
   private static final Vector3f H = new Vector3f();
   private static final Vector3f E = new Vector3f();
   private static final Quaternionf Q = new Quaternionf();
   private static final Quaternionf T = new Quaternionf();
   private static final Quaternionf R = new Quaternionf();

   private b() {
   }

   public static o read(d var0, o var1) {
      var1.zero();
      var1.headX = var0.xRot[0];
      var1.headY = var0.yRot[0];
      var1.headZ = var0.zRot[0];
      var1.rightArmX = var0.xRot[2];
      var1.rightArmY = var0.yRot[2];
      var1.rightArmZ = var0.zRot[2];
      var1.leftArmX = var0.xRot[3];
      var1.leftArmY = var0.yRot[3];
      var1.leftArmZ = var0.zRot[3];
      var1.rightLegX = var0.xRot[4];
      var1.rightLegY = var0.yRot[4];
      var1.rightLegZ = var0.zRot[4];
      var1.leftLegX = var0.xRot[5];
      var1.leftLegY = var0.yRot[5];
      var1.leftLegZ = var0.zRot[5];
      return var1;
   }

   public static void write(d var0, o var1, b.n var2, float var3) {
      var0.xRot[4] = var1.rightLegX;
      var0.yRot[4] = var1.rightLegY;
      var0.zRot[4] = var1.rightLegZ;
      var0.xRot[5] = var1.leftLegX;
      var0.yRot[5] = var1.leftLegY;
      var0.zRot[5] = var1.leftLegZ;
      var0.bend[2] = Math.max(0.0F, var1.rightElbow);
      var0.bend[3] = Math.max(0.0F, var1.leftElbow);
      var0.bend[4] = Math.max(0.0F, var1.rightKnee);
      var0.bend[5] = Math.max(0.0F, var1.leftKnee);
      if (var1.hips != 0.0F) {
         hips(var0, var1.hips, var2);
      }

      torso(var0, var1, var2);
      float var4 = var3 > 0.0F ? var3 * sink(var0, var2) : 0.0F;
      body(var0, var1, var2, var4);
   }

   private static void hips(d var0, float var1, b.n var2) {
      float var3 = (float)(-Math.asin(Math.max(-0.9F, Math.min(0.9F, var1 / var2.hips()))));
      var0.zRot[1] = var0.zRot[1] + var3;
      float var4 = var2.hips() * (1.0F - (float)Math.cos(var3));
      var0.x[4] = var0.x[4] + var1;
      var0.x[5] = var0.x[5] + var1;
      var0.y[4] = var0.y[4] - var4;
      var0.y[5] = var0.y[5] - var4;
   }

   private static void torso(d var0, o var1, b.n var2) {
      byte var3 = 1;
      Q.rotationZYX(var0.zRot[var3], var0.yRot[var3], var0.xRot[var3]).transform(H.set(0.0F, var2.hips(), 0.0F)).add(var0.x[var3], var0.y[var3], var0.z[var3]);
      T.rotationZ(var1.bend).rotateX(var1.lean).rotateY(var1.twist);
      boolean var4 = var1.lean != 0.0F || var1.bend != 0.0F || var1.twist != 0.0F;
      if (var4) {
         turnAbout(var0, var3, H);
         turnAbout(var0, 0, H);
         turnAbout(var0, 2, H);
         turnAbout(var0, 3, H);
         set(var0, var3, true, var0.xRot[var3], var0.yRot[var3], var0.zRot[var3]);
      }

      if (var2.rigidHead()) {
         var0.xRot[0] = var0.xRot[var3];
         var0.yRot[0] = var0.yRot[var3];
         var0.zRot[0] = var0.zRot[var3];
      } else {
         set(var0, 0, var4, var1.headX, var1.headY, var1.headZ);
      }

      set(var0, 2, var4, var1.rightArmX, var1.rightArmY, var1.rightArmZ);
      set(var0, 3, var4, var1.leftArmX, var1.leftArmY, var1.leftArmZ);
   }

   private static void set(d var0, int var1, boolean var2, float var3, float var4, float var5) {
      if (!var2) {
         var0.xRot[var1] = var3;
         var0.yRot[var1] = var4;
         var0.zRot[var1] = var5;
      } else {
         B0.m432(R.set(T).mul(Q.rotationZYX(var5, var4, var3)), E);
         var0.xRot[var1] = E.x;
         var0.yRot[var1] = E.y;
         var0.zRot[var1] = E.z;
      }
   }

   private static void turnAbout(d var0, int var1, Vector3f var2) {
      T.transform(P.set(var0.x[var1] - var2.x, var0.y[var1] - var2.y, var0.z[var1] - var2.z));
      var0.x[var1] = var2.x + P.x;
      var0.y[var1] = var2.y + P.y;
      var0.z[var1] = var2.z + P.z;
   }

   static float sink(d var0, b.n var1) {
      return var1.ground() - Math.max(lowest(var0, 4, var1), lowest(var0, 5, var1));
   }

   static float lowest(d var0, int var1, b.n var2) {
      float var3 = var0.bend[var1];
      float var4 = (float)Math.cos(var3);
      float var5 = (float)Math.sin(var3);
      Q.rotationZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1]);
      float var6 = Float.NEGATIVE_INFINITY;

      for (int var7 = 0; var7 < 2; var7++) {
         float var8 = var7 == 0 ? var2.toe() : var2.heel();
         Q.transform(P.set(0.0F, var2.thigh() - var8 * var5 + var2.shin() * var4, var8 * var4 + var2.shin() * var5));
         var6 = Math.max(var6, P.y);
      }

      return var6 + var0.y[var1];
   }

   private static void body(d var0, o var1, b.n var2, float var3) {
      byte var4 = 6;
      var0.x[var4] = var0.x[var4] + var1.shiftX;
      var0.y[var4] = var0.y[var4] + (var3 - var1.bob);
      var0.z[var4] = var0.z[var4] + var1.shiftZ;
      if (var1.turn != 0.0F || var1.roll != 0.0F || var1.pitch != 0.0F) {
         var0.xRot[var4] = var0.xRot[var4] + var1.pitch;
         var0.yRot[var4] = var0.yRot[var4] + var1.turn;
         var0.zRot[var4] = var0.zRot[var4] + var1.roll;
         float var5 = var2.ground();
         Q.rotationZYX(var0.zRot[var4], var0.yRot[var4], var0.xRot[var4]).transform(P.set(0.0F, var5, 0.0F));
         var0.x[var4] = var0.x[var4] + (0.0F - P.x);
         var0.y[var4] = var0.y[var4] + (var5 - P.y);
         var0.z[var4] = var0.z[var4] + (0.0F - P.z);
      }
   }

   public record n(float hips, float ground, float thigh, float shin, float toe, float heel, boolean rigidHead) {
      public float leg() {
         return this.thigh + this.shin;
      }

      public static b.n of(float[][] var0, dev.uwuclient.e8.r.p var1, boolean var2) {
         float var3 = Float.isNaN(var1.joint) ? var1.maxY / 2.0F : var1.joint;
         float var4 = 0.0F;
         float var5 = 0.0F;

         for (int var6 = 0; var6 < var1.quads; var6++) {
            for (int var7 = 0; var7 < 4; var7++) {
               if (var1.coordinate(var6, var7, 1, 0.0F) > var1.maxY - 1.5F) {
                  float var8 = var1.coordinate(var6, var7, 2, 0.0F);
                  var4 = Math.min(var4, var8);
                  var5 = Math.max(var5, var8);
               }
            }
         }

         return new b.n(var0[4][1], 24.0F, var3, var1.maxY - var3, var4, var5, var2);
      }
   }
}
