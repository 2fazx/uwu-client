package dev.uwuclient.er.o;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import org.lwjgl.stb.STBTTFontinfo;
import org.lwjgl.stb.STBTruetype;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

final class e {
   static final int EM = 64;
   static final int SPREAD = 8;
   static final int OVERSAMPLE = 4;
   private static final float INF = 1.0E20F;

   private e() {
   }

   static e.r rasterize(STBTTFontinfo var0, int var1) {
      float var2 = STBTruetype.stbtt_ScaleForMappingEmToPixels(var0, 256.0F);
      MemoryStack var7 = MemoryStack.stackPush();

      int var3;
      int var4;
      int var5;
      int var6;
      try {
         IntBuffer var8 = var7.mallocInt(1);
         IntBuffer var9 = var7.mallocInt(1);
         IntBuffer var10 = var7.mallocInt(1);
         IntBuffer var11 = var7.mallocInt(1);
         STBTruetype.stbtt_GetGlyphBitmapBox(var0, var1, var2, var2, var8, var9, var10, var11);
         var3 = var8.get(0);
         var4 = var9.get(0);
         var5 = var10.get(0);
         var6 = var11.get(0);
      } catch (Throwable var36) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var35) {
               var36.addSuppressed(var35);
            }
         }

         throw var36;
      }

      if (var7 != null) {
         var7.close();
      }

      if (var5 > var3 && var6 > var4) {
         int var38 = Math.floorDiv(var3, 4) - 8;
         int var39 = Math.floorDiv(var4, 4) - 8;
         int var40 = -Math.floorDiv(-var5, 4) + 8;
         int var41 = -Math.floorDiv(-var6, 4) + 8;
         int var42 = var40 - var38;
         int var12 = var41 - var39;
         int var13 = var42 * 4;
         int var14 = var12 * 4;
         int var15 = var13 * var14;
         ByteBuffer var16 = MemoryUtil.memCalloc(var15);
         float[] var17 = new float[var15];
         float[] var18 = new float[var15];

         try {
            int var19 = (var4 - var39 * 4) * var13 + (var3 - var38 * 4);
            ByteBuffer var20 = MemoryUtil.memSlice(var16, var19, var15 - var19);
            STBTruetype.stbtt_MakeGlyphBitmap(var0, var20, var5 - var3, var6 - var4, var13, var2, var2, var1);

            for (int var21 = 0; var21 < var15; var21++) {
               float var22 = (var16.get(var21) & 255) / 255.0F;
               if (var22 <= 0.0F) {
                  var17[var21] = 1.0E20F;
                  var18[var21] = 0.0F;
               } else if (var22 >= 1.0F) {
                  var17[var21] = 0.0F;
                  var18[var21] = 1.0E20F;
               } else {
                  float var23 = 0.5F - var22;
                  var17[var21] = var23 > 0.0F ? var23 * var23 : 0.0F;
                  var18[var21] = var23 < 0.0F ? var23 * var23 : 0.0F;
               }
            }
         } finally {
            MemoryUtil.memFree(var16);
         }

         int var43 = Math.max(var13, var14);
         float[] var44 = new float[var43];
         float[] var45 = new float[var43 + 1];
         int[] var46 = new int[var43];
         edt(var17, var13, var14, var44, var46, var45);
         edt(var18, var13, var14, var44, var46, var45);
         byte[] var47 = new byte[var42 * var12];
         byte var24 = 2;

         for (int var25 = 0; var25 < var12; var25++) {
            int var26 = var25 * 4 + var24;

            for (int var27 = 0; var27 < var42; var27++) {
               int var28 = var27 * 4 + var24;
               float var29 = signed(var17, var18, (var26 - 1) * var13 + var28 - 1)
                  + signed(var17, var18, (var26 - 1) * var13 + var28)
                  + signed(var17, var18, var26 * var13 + var28 - 1)
                  + signed(var17, var18, var26 * var13 + var28);
               var29 = var29 * 0.25F / 4.0F;
               float var30 = 0.5F - var29 / 16.0F;
               int var31 = Math.round(Math.max(0.0F, Math.min(1.0F, var30)) * 255.0F);
               var47[var25 * var42 + var27] = (byte)var31;
            }
         }

         return new e.r(var42, var12, var47, var38, var39);
      } else {
         return null;
      }
   }

   private static float signed(float[] var0, float[] var1, int var2) {
      return (float)(Math.sqrt(var0[var2]) - Math.sqrt(var1[var2]));
   }

   private static void edt(float[] var0, int var1, int var2, float[] var3, int[] var4, float[] var5) {
      for (int var6 = 0; var6 < var1; var6++) {
         edt1d(var0, var6, var1, var2, var3, var4, var5);
      }

      for (int var7 = 0; var7 < var2; var7++) {
         edt1d(var0, var7 * var1, 1, var1, var3, var4, var5);
      }
   }

   private static void edt1d(float[] var0, int var1, int var2, int var3, float[] var4, int[] var5, float[] var6) {
      var5[0] = 0;
      var6[0] = -1.0E20F;
      var6[1] = 1.0E20F;
      var4[0] = var0[var1];
      int var7 = 0;

      for (int var8 = 1; var8 < var3; var8++) {
         var4[var8] = var0[var1 + var8 * var2];
         float var9 = (float)var8 * var8;

         float var10;
         do {
            int var11 = var5[var7];
            var10 = (var4[var8] - var4[var11] + var9 - (float)var11 * var11) / (var8 - var11) / 2.0F;
         } while (var10 <= var6[var7] && --var7 > -1);

         var5[++var7] = var8;
         var6[var7] = var10;
         var6[var7 + 1] = 1.0E20F;
      }

      var7 = 0;

      for (int var13 = 0; var13 < var3; var13++) {
         while (var6[var7 + 1] < var13) {
            var7++;
         }

         int var14 = var5[var7];
         float var15 = var13 - var14;
         var0[var1 + var13 * var2] = var4[var14] + var15 * var15;
      }
   }

   record r(int width, int height, byte[] data, int originX, int originY) {
   }
}
