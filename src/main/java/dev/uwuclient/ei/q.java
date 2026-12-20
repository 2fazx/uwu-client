package dev.uwuclient.ei;

import dev.uwuclient.e8.r;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_10055;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_238;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_9334;

public final class q {
   public static final int SIZE = 7;
   private static final float HAT = 0.5F;
   private static final float HELMET = 1.0F;
   static int sources;
   private static final Map<r.p, float[]> LAYERS = new WeakHashMap<>();

   private q() {
   }

   public static void bounds(class_591 var0, class_10055 var1, float[] var2) {
      set(var2, -4.0F, -8.0F, -4.0F, 4.0F, 0.0F, 4.0F);
      var2[6] = 4.0F;
      byte var3 = 0;
      r.p var4 = voxels(var0.field_3398);
      if (var4 != null) {
         float[] var5 = layer(var4);
         if (var5 != null) {
            set(var2, var5[0], var5[1], var5[2], var5[3], var5[4], var5[5]);
            var2[6] = var5[7];
            var3 |= 1;
         }
      }

      if (var0.field_3394.field_3665) {
         r.p var7 = voxels(var0.field_3394);
         if (var7 != null) {
            float[] var6 = layer(var7);
            if (var6 != null) {
               union(var2, var6[0], var6[1], var6[2], var6[3], var6[4], var6[5]);
               var2[6] = Math.max(var2[6], var6[7]);
               var3 |= 2;
            }
         } else if (var4 == null) {
            union(var2, -4.5F, -8.5F, -4.5F, 4.5F, 0.5F, 4.5F);
            var2[6] = 4.5F;
            var3 |= 4;
         }
      }

      if (helmet(var1.field_55309)) {
         union(var2, -5.0F, -9.0F, -5.0F, 5.0F, 1.0F, 5.0F);
         var3 |= 8;
      }

      if (var1.field_55315 != null) {
         union(var2, -4.85F, -9.85F, -4.85F, 4.85F, 0.0F, 4.85F);
         var3 |= 16;
      }

      if (!var1.field_53467.method_65606()) {
         item(var1.field_53467.method_72173(), var2);
         var3 |= 32;
      }

      if (var1.field_62758) {
         union(var2, -9.0F, -14.0F, -1.0F, 9.0F, -5.0F, 1.0F);
         var3 |= 64;
      }

      sources = var3;
   }

   static void bounds(r.c var0, float[] var1) {
      set(var1, -4.0F, -8.0F, -4.0F, 4.0F, 0.0F, 4.0F);
      float[] var2 = var0 == null ? null : layer(var0.layers[0]);
      if (var2 != null && var0.fullModel) {
         set(var1, var2[0], var2[1], var2[2], var2[3], var2[4], var2[5]);
         var1[6] = var2[7];
      } else if (var2 != null) {
         union(var1, var2[0], var2[1], var2[2], var2[3], var2[4], var2[5]);
         var1[6] = Math.max(4.0F, var2[7]);
      } else {
         union(var1, -4.5F, -8.5F, -4.5F, 4.5F, 0.5F, 4.5F);
         var1[6] = 4.5F;
      }
   }

   private static boolean helmet(class_1799 var0) {
      if (var0.method_7960()) {
         return false;
      } else {
         class_10192 var1 = (class_10192)var0.method_58694(class_9334.field_54196);
         return var1 != null && var1.comp_3174() == class_1304.field_6169 && var1.comp_3176().isPresent();
      }
   }

   private static void item(class_238 var0, float[] var1) {
      if (var0 != null && (!(var0.method_17939() <= 0.0) || !(var0.method_17940() <= 0.0))) {
         float var2 = 10.0F;
         float var3 = (float)(-var0.field_1320) * var2;
         float var4 = (float)(-var0.field_1323) * var2;
         float var5 = -4.0F - (float)var0.field_1325 * var2;
         float var6 = -4.0F - (float)var0.field_1322 * var2;
         float var7 = (float)var0.field_1321 * var2;
         float var8 = (float)var0.field_1324 * var2;
         union(var1, var3, var5, var7, var4, var6, var8);
      } else {
         union(var1, -5.0F, -9.0F, -5.0F, 5.0F, 1.0F, 5.0F);
      }
   }

   private static r.p voxels(class_630 var0) {
      return ((dev.uwuclient.e8.y)(Object)var0).uwuclient$voxels();
   }

   private static float[] layer(r.p var0) {
      float var1 = r.THICKNESS[var0.part] * dev.uwuclient.eb.y.SKINS_3D.depth.floatValue();
      float[] var2 = LAYERS.get(var0);
      if (var2 != null && var2[6] == var1) {
         return var2;
      } else if (var0.quads == 0) {
         return null;
      } else {
         float[] var3 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE, var1, 0.0F};

         for (int var4 = 0; var4 < var0.quads; var4++) {
            for (int var5 = 0; var5 < 4; var5++) {
               for (int var6 = 0; var6 < 3; var6++) {
                  float var7 = var0.coordinate(var4, var5, var6, var1);
                  var3[var6] = Math.min(var3[var6], var7);
                  var3[var6 + 3] = Math.max(var3[var6 + 3], var7);
               }
            }
         }

         float var12 = var3[1] + (var3[4] - var3[1]) * 0.4F;
         float var13 = var3[1] + (var3[4] - var3[1]) * 0.6F;
         float var14 = Float.MAX_VALUE;
         float var15 = -Float.MAX_VALUE;

         for (int var8 = 0; var8 < var0.quads; var8++) {
            for (int var9 = 0; var9 < 4; var9++) {
               float var10 = var0.coordinate(var8, var9, 1, var1);
               if (var10 >= var12 && var10 <= var13) {
                  float var11 = var0.coordinate(var8, var9, 0, var1);
                  var14 = Math.min(var14, var11);
                  var15 = Math.max(var15, var11);
               }
            }
         }

         var3[7] = var15 > var14 ? (var15 - var14) / 2.0F : (var3[3] - var3[0]) / 2.0F;
         LAYERS.put(var0, var3);
         return var3;
      }
   }

   private static void set(float[] var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      var0[0] = var1;
      var0[1] = var2;
      var0[2] = var3;
      var0[3] = var4;
      var0[4] = var5;
      var0[5] = var6;
   }

   private static void union(float[] var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      var0[0] = Math.min(var0[0], var1);
      var0[1] = Math.min(var0[1], var2);
      var0[2] = Math.min(var0[2], var3);
      var0[3] = Math.max(var0[3], var4);
      var0[4] = Math.max(var0[4], var5);
      var0[5] = Math.max(var0[5], var6);
   }
}
