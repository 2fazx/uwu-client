package dev.uwuclient.packages.client.e8.x;

import dev.uwuclient.e8.x.d;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class e {
   public static final float ELBOW = 4.0F;
   private static final Vector3f TO = new Vector3f();
   private static final Vector3f LOCAL = new Vector3f();
   private static final Vector3f ELBOW_AT = new Vector3f();
   private static final Vector3f HINT = new Vector3f();
   private static final Vector3f A = new Vector3f();
   private static final Vector3f B = new Vector3f();
   private static final Vector3f E = new Vector3f();
   private static final Quaternionf Q = new Quaternionf();
   private static final Quaternionf TWIST = new Quaternionf();
   private static final Quaternionf OLD = new Quaternionf();

   private e() {
   }

   public static void reach(d var0, int var1, Vector3f var2, float var3, Vector3f var4, float var5) {
      if (!(var5 <= 0.0F)) {
         float var6 = 4.0F;
         float var7 = var3 - 4.0F;
         TO.set(var2).sub(var0.x[var1], var0.y[var1], var0.z[var1]);
         float var8 = Math.max(Math.abs(var6 - var7) + 0.05F, Math.min(var6 + var7 - 0.02F, TO.length()));
         float var9 = (var8 * var8 - var6 * var6 - var7 * var7) / (2.0F * var6 * var7);
         float var10 = (float)Math.acos(Math.max(-1.0F, Math.min(1.0F, var9)));
         LOCAL.set(0.0F, var6 + var7 * (float)Math.cos(var10), -var7 * (float)Math.sin(var10));
         Q.rotationTo(A.set(LOCAL).normalize(), B.set(TO).normalize());
         Q.transform(ELBOW_AT.set(0.0F, var6, 0.0F));
         Vector3f var11 = B;
         ELBOW_AT.sub(A.set(var11).mul(ELBOW_AT.dot(var11)));
         HINT.set(var4).sub(E.set(var11).mul(var4.dot(var11)));
         if (ELBOW_AT.lengthSquared() > 1.0E-6F && HINT.lengthSquared() > 1.0E-6F) {
            ELBOW_AT.normalize();
            HINT.normalize();
            float var12 = (float)Math.atan2(A.set(ELBOW_AT).cross(HINT).dot(var11), ELBOW_AT.dot(HINT));
            Q.premul(TWIST.fromAxisAngleRad(var11, var12));
         }

         if (var5 < 1.0F) {
            OLD.rotationZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1]);
            OLD.slerp(Q, var5, Q);
            var10 = var0.bend[var1] + (var10 - var0.bend[var1]) * var5;
         }

         angles(Q, E);
         var0.xRot[var1] = E.x;
         var0.yRot[var1] = E.y;
         var0.zRot[var1] = E.z;
         var0.bend[var1] = var10;
      }
   }

   public static Vector3f angles(Quaternionf var0, Vector3f var1) {
      float var2 = var0.x;
      float var3 = var0.y;
      float var4 = var0.z;
      float var5 = var0.w;
      float var6 = 2.0F * (var2 * var4 - var5 * var3);
      float var7 = 2.0F * (var3 * var4 + var5 * var2);
      float var8 = 1.0F - 2.0F * (var2 * var2 + var3 * var3);
      float var9 = 2.0F * (var2 * var3 + var5 * var4);
      float var10 = 1.0F - 2.0F * (var3 * var3 + var4 * var4);
      float var11 = 2.0F * (var2 * var3 - var5 * var4);
      float var12 = 1.0F - 2.0F * (var2 * var2 + var4 * var4);
      float var13 = Math.max(-1.0F, Math.min(1.0F, -var6));
      float var14 = (float)Math.asin(var13);
      return Math.abs(var13) < 0.9999F
         ? var1.set((float)Math.atan2(var7, var8), var14, (float)Math.atan2(var9, var10))
         : var1.set((float)Math.atan2(var13 > 0.0F ? var11 : -var11, var12), var14, 0.0F);
   }

   public static Vector3f palm(d var0, int var1, float var2, Vector3f var3) {
      float var4 = var0.bend[var1];
      var3.set(0.0F, 4.0F + (var2 - 4.0F) * (float)Math.cos(var4), -(var2 - 4.0F) * (float)Math.sin(var4));
      Q.rotationZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1]).transform(var3);
      return var3.add(var0.x[var1], var0.y[var1], var0.z[var1]);
   }

   public static Quaternionf forearm(d var0, int var1, Quaternionf var2) {
      return var2.rotationZYX(var0.zRot[var1], var0.yRot[var1], var0.xRot[var1]).rotateX(-var0.bend[var1]);
   }

}
