package dev.uwuclient.u.u;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import org.joml.Matrix4f;

public final class z {
   public static final int BLADE = 0;
   public static final int P = 1;
   public static final int C = 2;
   public static final byte STEEL = 0;
   public static final byte PAINTED = 1;
   public final z.u[] parts;
   public static final int STAGE = 0;
   public static final int FINE = 1;
   public static final int SMALL = 2;
   public static final int LEVELS = 3;

   private z(z.u[] var1) {
      this.parts = var1;
   }

   public static z read(InputStream var0) throws IOException {
      GZIPInputStream var2 = new GZIPInputStream(var0);

      ByteBuffer var1;
      try {
         var1 = ByteBuffer.wrap(var2.readAllBytes()).order(ByteOrder.LITTLE_ENDIAN);
      } catch (Throwable var17) {
         try {
            var2.close();
         } catch (Throwable var16) {
            var17.addSuppressed(var16);
         }

         throw var17;
      }

      var2.close();
      int var18;
      if (var1.getInt() == 1112234064 && (var18 = var1.getInt()) >= 1 && var18 <= 2) {
         z.u[] var3 = new z.u[var1.getInt()];

         for (int var4 = 0; var4 < var3.length; var4++) {
            byte[] var5 = new byte[var1.get() & 255];
            var1.get(var5);
            float var6 = var1.getFloat();
            float var7 = var1.getFloat();
            int var8 = var1.getInt();
            int var9 = var18 == 1 ? var1.getInt() : 0;
            float[] var10 = floats(var1, var8 * 3);
            float[] var11 = floats(var1, var8 * 3);
            float[] var12 = floats(var1, var8 * 2);
            byte[] var13 = new byte[var8];
            var1.get(var13);
            int[][] var14 = new int[var18 == 1 ? 1 : var1.getInt()][];

            for (int var15 = 0; var15 < var14.length; var15++) {
               var14[var15] = ints(var1, (var18 == 1 ? var9 : var1.getInt()) * 3);
            }

            var3[var4] = new z.u(new String(var5, StandardCharsets.UTF_8), var6, var7, var10, var11, var12, var13, var14);
         }

         return new z(var3);
      } else {
         throw new IOException("not a uwu client knife model");
      }
   }

   private static int[] ints(ByteBuffer var0, int var1) {
      int[] var2 = new int[var1];
      var0.asIntBuffer().get(var2);
      var0.position(var0.position() + var1 * 4);
      return var2;
   }

   private static float[] floats(ByteBuffer var0, int var1) {
      float[] var2 = new float[var1];
      var0.asFloatBuffer().get(var2);
      var0.position(var0.position() + var1 * 4);
      return var2;
   }

   public Matrix4f hinge(int var1, float var2, Matrix4f var3) {
      z.u var4 = this.parts[var1];
      return var3.translation(var4.pivotX, var4.pivotY, 0.0F).rotateZ(var2).translate(-var4.pivotX, -var4.pivotY, 0.0F);
   }

   public static final class u {
      public final String name;
      public final float pivotX;
      public final float pivotY;
      public final float[] pos;
      public final float[] nor;
      public final float[] uv;
      public final byte[] mat;
      public final int[][] levels;

      u(String var1, float var2, float var3, float[] var4, float[] var5, float[] var6, byte[] var7, int[][] var8) {
         this.name = var1;
         this.pivotX = var2;
         this.pivotY = var3;
         this.pos = var4;
         this.nor = var5;
         this.uv = var6;
         this.mat = var7;
         this.levels = var8;
      }

      public int vertices() {
         return this.mat.length;
      }

      public int[] triangles(int var1) {
         return this.levels[Math.min(var1, this.levels.length - 1)];
      }
   }
}
