package dev.uwuclient.packages.client.s;

import dev.uwuclient.eb.y;
import dev.uwuclient.s.v;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_572;
import net.minecraft.class_7833;
import net.minecraft.class_4587.class_4665;

public final class w {
   private static final int BANDS = 8;
   private static final float BAND = 2.0F;
   private static final float STEP = 0.004166667F;
   private static final float[] ANGLE = new float[8];
   private static final float[] SPEED = new float[8];
   private static long lastNanos;
   private static float breeze;
   private static boolean settled;
   private static final float[] CY = new float[9];
   private static final float[] CZ = new float[9];
   private static final float[] NY = new float[9];
   private static final float[] NZ = new float[9];

   private w() {
   }

   public static boolean active() {
      return y.CAPE.flowing();
   }

   public static void submit(class_572<class_10055> var0, class_10055 var1, class_4587 var2, class_11659 var3, int var4, int var5) {
      simulate(var1);
      shape();
      var0.method_17087(var1);
      var2.method_22903();
      var0.method_63512().method_22703(var2);
      var0.field_3391.method_22703(var2);
      var2.method_46416(0.0F, 0.0F, 0.125F);
      float var6 = (float)Math.toRadians(var1.field_53538 / 2.0F);
      var2.method_22907(class_7833.field_40718.rotation(var6));
      var2.method_22907(class_7833.field_40716.rotation(-var6));
      var3.method_73483(var2, class_12249.method_75982(v.CAPE), (var1x, var2x) -> mesh(var1x, var2x, var4));
      var3.method_73483(var2, class_12249.method_76014(v.GLOW), (var1x, var2x) -> mesh(var1x, var2x, var4));
      var2.method_22909();
   }

   private static void simulate(class_10055 var0) {
      long var1 = System.nanoTime();
      float var3 = lastNanos == 0L ? 0.0F : (float)(var1 - lastNanos) / 1.0E9F;
      if (lastNanos == 0L || !(var3 < 5.0E-4F)) {
         lastNanos = var1;
         float var4 = (float)Math.toRadians(6.0F + var0.field_53537 / 2.0F + var0.field_53536);
         if (settled && !(var3 > 0.5F)) {
            float var17 = Math.clamp((var4 - 0.15F) / 0.9F, 0.0F, 1.0F);
            var3 = Math.min(var3, 0.1F);

            for (float var6 = var3; var6 > 1.0E-5F; var6 -= 0.004166667F) {
               float var7 = Math.min(0.004166667F, var6);
               breeze += var7;

               for (int var8 = 0; var8 < 8; var8++) {
                  float var9 = var8 / 7.0F;
                  float var10 = var8 == 0 ? var4 : ANGLE[var8 - 1];
                  float var11 = var4 * (0.96F + 0.28F * var9 * var17) * 0.45F + var10 * 0.55F;
                  float var12 = (0.012F + 0.07F * var17) * (float)Math.sin(breeze * (4.2F + 5.0F * var17) - var8 * 0.85F) * var9;
                  float var13 = 0.018F * (float)Math.sin(breeze * 1.3F + var8 * 0.4F) * (1.0F - var17) * var9;
                  var11 += var12 + var13;
                  float var14 = 22.0F - 12.0F * var9;
                  float var15 = var14 * var14 * (var11 - ANGLE[var8]) - 1.44F * var14 * SPEED[var8];
                  SPEED[var8] = SPEED[var8] + var15 * var7;
                  ANGLE[var8] = ANGLE[var8] + SPEED[var8] * var7;
                  if (var8 > 0) {
                     ANGLE[var8] = Math.max(ANGLE[var8], ANGLE[var8 - 1] - 0.3F);
                  }

                  ANGLE[var8] = Math.clamp(ANGLE[var8], -0.15F, 1.5F);
               }
            }
         } else {
            for (int var5 = 0; var5 < 8; var5++) {
               ANGLE[var5] = var4;
               SPEED[var5] = 0.0F;
            }

            settled = true;
         }
      }
   }

   private static void shape() {
      CY[0] = 0.0F;
      CZ[0] = 0.0F;

      for (int var0 = 0; var0 < 8; var0++) {
         CY[var0 + 1] = CY[var0] + 2.0F * (float)Math.cos(ANGLE[var0]);
         CZ[var0 + 1] = CZ[var0] + 2.0F * (float)Math.sin(ANGLE[var0]);
      }

      for (int var2 = 0; var2 <= 8; var2++) {
         float var1 = var2 == 0 ? ANGLE[0] : (var2 == 8 ? ANGLE[7] : (ANGLE[var2 - 1] + ANGLE[var2]) / 2.0F);
         NY[var2] = -((float)Math.sin(var1));
         NZ[var2] = (float)Math.cos(var1);
      }
   }

   private static void mesh(class_4665 var0, class_4588 var1, int var2) {
      for (int var3 = 0; var3 < 8; var3++) {
         int var4 = var3 + 1;
         float var5 = 1.0F + var3 * 2.0F;
         float var6 = 1.0F + var4 * 2.0F;
         band(var0, var1, var2, var3, var4, 1.0F, -5.0F, 11.0F, 5.0F, 1.0F, var5, 1.0F);
         band(var0, var1, var2, var3, var4, 0.0F, 5.0F, 22.0F, -5.0F, 12.0F, var5, -1.0F);
         edge(var0, var1, var2, var3, var4, 5.0F, 1.0F, 1.0F, 0.0F, 0.0F, var5, var6, 1.0F);
         edge(var0, var1, var2, var3, var4, -5.0F, 0.0F, 12.0F, 1.0F, 11.0F, var5, var6, -1.0F);
      }

      cap(var0, var1, var2, 0, 11.0F, 1.0F, 1.0F, 0.0F, -1.0F);
      cap(var0, var1, var2, 8, 21.0F, 11.0F, 1.0F, 0.0F, 1.0F);
   }

   private static void band(
      class_4665 var0, class_4588 var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var12 = var10 + 2.0F;
      vertex(var0, var1, var2, var6, var3, var5, var7, var10, 0.0F, NY[var3] * var11, NZ[var3] * var11);
      vertex(var0, var1, var2, var8, var3, var5, var9, var10, 0.0F, NY[var3] * var11, NZ[var3] * var11);
      vertex(var0, var1, var2, var8, var4, var5, var9, var12, 0.0F, NY[var4] * var11, NZ[var4] * var11);
      vertex(var0, var1, var2, var6, var4, var5, var7, var12, 0.0F, NY[var4] * var11, NZ[var4] * var11);
   }

   private static void edge(
      class_4665 var0,
      class_4588 var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12
   ) {
      vertex(var0, var1, var2, var5, var3, var6, var7, var10, var12, 0.0F, 0.0F);
      vertex(var0, var1, var2, var5, var3, var8, var9, var10, var12, 0.0F, 0.0F);
      vertex(var0, var1, var2, var5, var4, var8, var9, var11, var12, 0.0F, 0.0F);
      vertex(var0, var1, var2, var5, var4, var6, var7, var11, var12, 0.0F, 0.0F);
   }

   private static void cap(class_4665 var0, class_4588 var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8) {
      int var9 = Math.min(var3, 7);
      float var10 = (float)Math.cos(ANGLE[var9]) * var8;
      float var11 = (float)Math.sin(ANGLE[var9]) * var8;
      if (var8 < 0.0F) {
         vertex(var0, var1, var2, -5.0F, var3, 0.0F, var4, var7, 0.0F, var10, var11);
         vertex(var0, var1, var2, 5.0F, var3, 0.0F, var5, var7, 0.0F, var10, var11);
         vertex(var0, var1, var2, 5.0F, var3, 1.0F, var5, var6, 0.0F, var10, var11);
         vertex(var0, var1, var2, -5.0F, var3, 1.0F, var4, var6, 0.0F, var10, var11);
      } else {
         vertex(var0, var1, var2, -5.0F, var3, 1.0F, var4, var6, 0.0F, var10, var11);
         vertex(var0, var1, var2, 5.0F, var3, 1.0F, var5, var6, 0.0F, var10, var11);
         vertex(var0, var1, var2, 5.0F, var3, 0.0F, var5, var7, 0.0F, var10, var11);
         vertex(var0, var1, var2, -5.0F, var3, 0.0F, var4, var7, 0.0F, var10, var11);
      }
   }

   private static void vertex(
      class_4665 var0, class_4588 var1, int var2, float var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      float var11 = CY[var4] + var5 * NY[var4];
      float var12 = CZ[var4] + var5 * NZ[var4];
      var1.method_56824(var0, var3 / 16.0F, var11 / 16.0F, var12 / 16.0F)
         .method_39415(-1)
         .method_22913(var6 / 64.0F, var7 / 32.0F)
         .method_22922(class_4608.field_21444)
         .method_60803(var2)
         .method_60831(var0, var8, var9, var10);
   }

}
