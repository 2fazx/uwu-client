package dev.uwuclient.u.g;

import org.joml.Matrix4f;

public abstract class i {
   public static final i RIGID = new i() {
      @Override
      public Matrix4f root(float[] var1, Matrix4f var2) {
         return var2.identity();
      }

      @Override
      public int parts() {
         return 1;
      }

      @Override
      public Matrix4f part(int var1, float[] var2, Matrix4f var3) {
         return var3.identity();
      }
   };

   public abstract Matrix4f root(float[] var1, Matrix4f var2);

   public abstract int parts();

   public abstract Matrix4f part(int var1, float[] var2, Matrix4f var3);

   public static i folding(final int var0, final int var1) {
      return new i() {
         @Override
         public Matrix4f root(float[] var1x, Matrix4f var2) {
            return var2.identity();
         }

         @Override
         public int parts() {
            return var0;
         }

         @Override
         public Matrix4f part(int var1x, float[] var2, Matrix4f var3) {
            return var1x == var1 ? var3.rotationZ((float)Math.toRadians(var2[15])) : var3.identity();
         }
      };
   }

   public static i butterfly(final float var0, final float var1, final float var2, final float var3) {
      return new i() {
         @Override
         public Matrix4f root(float[] var1x, Matrix4f var2x) {
            boolean var3x = var1x[17] > 0.5F;
            return hinge(var3x ? var2 : var0, var3x ? var3 : var1, var3x ? var1x[16] : var1x[15], var2x).invertAffine();
         }

         @Override
         public int parts() {
            return 3;
         }

         @Override
         public Matrix4f part(int var1x, float[] var2x, Matrix4f var3x) {
            return switch (var1x) {
               case 1 -> hinge(var0, var1, var2x[15], var3x);
               case 2 -> hinge(var2, var3, var2x[16], var3x);
               default -> var3x.identity();
            };
         }

         private static Matrix4f hinge(float var0x, float var1x, float var2x, Matrix4f var3x) {
            return var3x.translation(var0x, var1x, 0.0F).rotateZ((float)Math.toRadians(var2x)).translate(-var0x, -var1x, 0.0F);
         }
      };
   }
}
