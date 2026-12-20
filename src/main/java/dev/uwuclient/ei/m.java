package dev.uwuclient.ei;

import dev.uwuclient.qo;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_1921;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;

final class m {
   private static final class_1921 LIGHT = class_12249.method_76014(qo.id("textures/halo/glow.png"));
   private static final class_4587 HERE = new class_4587();
   private static final float[] NX = new float[256];
   private static final float[] NY = new float[256];

   private m() {
   }

   static void submit(b var0, class_11659 var1, float var2) {
      if (var0.strokes != 0 && !(var2 <= 0.003F)) {
         var1.method_73483(HERE, LIGHT, (var2x, var3) -> {
            for (int var4 = 0; var4 < 2; var4++) {
               for (int var5 = 0; var5 < var0.strokes; var5++) {
                  if (var0.kind[var5] == 1) {
                     dot(var0, var0.first[var5], var4 == 1, var2, var3);
                  } else {
                     line(var0, var5, var4 == 1, var2, var3);
                  }
               }
            }
         });
      }
   }

   private static void line(b var0, int var1, boolean var2, float var3, class_4588 var4) {
      int var5 = var0.first[var1];
      int var6 = var0.count[var1];
      boolean var7 = var0.closed[var1];

      for (int var8 = 0; var8 < var6; var8++) {
         int var9 = var8 > 0 ? var8 - 1 : (var7 ? var6 - 1 : 0);
         int var10 = var8 < var6 - 1 ? var8 + 1 : (var7 ? 0 : var6 - 1);
         float var11 = var0.x[var5 + var10] - var0.x[var5 + var9];
         float var12 = var0.y[var5 + var10] - var0.y[var5 + var9];
         float var13 = (float)Math.sqrt(var11 * var11 + var12 * var12);
         NX[var8] = var13 > 1.0E-6F ? -var12 / var13 : 0.0F;
         NY[var8] = var13 > 1.0E-6F ? var11 / var13 : 1.0F;
      }

      int var14 = var7 ? var6 : var6 - 1;

      for (int var15 = 0; var15 < var14; var15++) {
         int var16 = (var15 + 1) % var6;
         quad(var0, var5 + var15, var5 + var16, NX[var15], NY[var15], NX[var16], NY[var16], var2, var3, var4);
      }
   }

   private static void quad(b var0, int var1, int var2, float var3, float var4, float var5, float var6, boolean var7, float var8, class_4588 var9) {
      float var10 = half(var0, var1, var7);
      float var11 = half(var0, var2, var7);
      int var12 = colour(var0, var1, var7, var8);
      int var13 = colour(var0, var2, var7, var8);
      float var14 = var0.x[var1] - var3 * var10;
      float var15 = var0.y[var1] - var4 * var10;
      float var16 = var0.x[var1] + var3 * var10;
      float var17 = var0.y[var1] + var4 * var10;
      float var18 = var0.x[var2] - var5 * var11;
      float var19 = var0.y[var2] - var6 * var11;
      float var20 = var0.x[var2] + var5 * var11;
      float var21 = var0.y[var2] + var6 * var11;
      vertex(var9, var14, var15, var0.z[var1], var12, 0.0F, 0.5F);
      vertex(var9, var16, var17, var0.z[var1], var12, 1.0F, 0.5F);
      vertex(var9, var20, var21, var0.z[var2], var13, 1.0F, 0.5F);
      vertex(var9, var18, var19, var0.z[var2], var13, 0.0F, 0.5F);
      vertex(var9, var18, var19, var0.z[var2], var13, 0.0F, 0.5F);
      vertex(var9, var20, var21, var0.z[var2], var13, 1.0F, 0.5F);
      vertex(var9, var16, var17, var0.z[var1], var12, 1.0F, 0.5F);
      vertex(var9, var14, var15, var0.z[var1], var12, 0.0F, 0.5F);
   }

   private static void dot(b var0, int var1, boolean var2, float var3, class_4588 var4) {
      float var5 = half(var0, var1, var2) * (var2 ? 1.0F : 0.8F);
      int var6 = colour(var0, var1, var2, var3);
      float var7 = var0.x[var1];
      float var8 = var0.y[var1];
      float var9 = var0.z[var1];
      vertex(var4, var7 - var5, var8 - var5, var9, var6, 0.0F, 0.0F);
      vertex(var4, var7 + var5, var8 - var5, var9, var6, 1.0F, 0.0F);
      vertex(var4, var7 + var5, var8 + var5, var9, var6, 1.0F, 1.0F);
      vertex(var4, var7 - var5, var8 + var5, var9, var6, 0.0F, 1.0F);
      vertex(var4, var7 - var5, var8 + var5, var9, var6, 0.0F, 1.0F);
      vertex(var4, var7 + var5, var8 + var5, var9, var6, 1.0F, 1.0F);
      vertex(var4, var7 + var5, var8 - var5, var9, var6, 1.0F, 0.0F);
      vertex(var4, var7 - var5, var8 - var5, var9, var6, 0.0F, 0.0F);
   }

   private static float half(b var0, int var1, boolean var2) {
      return var2 ? var0.width[var1] * 2.6F : var0.width[var1] + var0.reach[var1] * 0.9F;
   }

   private static int colour(b var0, int var1, boolean var2, float var3) {
      if (var2) {
         int var4 = e.n.lerp(var0.coreColour[var1], -1, 0.55F * var0.white[var1]);
         return alpha(var4, Math.min(1.0F, var0.core[var1]) * var3);
      } else {
         return alpha(var0.glowColour[var1], Math.min(1.0F, var0.glow[var1] * 1.1F) * var3);
      }
   }

   private static int alpha(int var0, float var1) {
      return Math.round(Math.clamp(var1, 0.0F, 1.0F) * 255.0F) << 24 | var0 & 16777215;
   }

   private static void vertex(class_4588 var0, float var1, float var2, float var3, int var4, float var5, float var6) {
      var0.method_23919(var1, var2, var3, var4, var5, var6, class_4608.field_21444, 15728880, 0.0F, 0.0F, 1.0F);
   }
}
