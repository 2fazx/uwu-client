package dev.uwuclient.packages.client.ev;

import java.util.Arrays;
import net.minecraft.class_238;
import net.minecraft.class_265;

final class k {
   final float[] edges;
   final float[] boxes;
   final float minX;
   final float minY;
   final float minZ;
   final float maxX;
   final float maxY;
   final float maxZ;
   private static class_265 lastSource;
   private static k lastShape;

   private k(float[] var1, float[] var2, class_238 var3) {
      this.edges = var1;
      this.boxes = var2;
      this.minX = (float)var3.field_1323;
      this.minY = (float)var3.field_1322;
      this.minZ = (float)var3.field_1321;
      this.maxX = (float)var3.field_1320;
      this.maxY = (float)var3.field_1325;
      this.maxZ = (float)var3.field_1324;
   }

   static k of(class_265 var0) {
      if (var0 == lastSource) {
         return lastShape;
      } else if (var0.method_1110()) {
         return null;
      } else {
         float[][] var1 = new float[][]{new float[72]};
         int[] var2 = new int[]{0};
         var0.method_1104((var2x, var4x, var6, var8, var10, var12) -> {
            if (var2[0] + 6 > var1[0].length) {
               var1[0] = Arrays.copyOf(var1[0], var1[0].length * 2);
            }

            float[] var14 = var1[0];
            int var15 = var2[0];
            var14[var15] = (float)var2x;
            var14[var15 + 1] = (float)var4x;
            var14[var15 + 2] = (float)var6;
            var14[var15 + 3] = (float)var8;
            var14[var15 + 4] = (float)var10;
            var14[var15 + 5] = (float)var12;
            var2[0] += 6;
         });
         float[][] var3 = new float[][]{new float[12]};
         int[] var4 = new int[]{0};
         var0.method_1089((var2x, var4x, var6, var8, var10, var12) -> {
            if (var4[0] + 6 > var3[0].length) {
               var3[0] = Arrays.copyOf(var3[0], var3[0].length * 2);
            }

            float[] var14 = var3[0];
            int var15 = var4[0];
            var14[var15] = (float)var2x;
            var14[var15 + 1] = (float)var4x;
            var14[var15 + 2] = (float)var6;
            var14[var15 + 3] = (float)var8;
            var14[var15 + 4] = (float)var10;
            var14[var15 + 5] = (float)var12;
            var4[0] += 6;
         });
         k var5 = new k(Arrays.copyOf(var1[0], var2[0]), Arrays.copyOf(var3[0], var4[0]), var0.method_1107());
         if (lastShape != null && lastShape.sameAs(var5)) {
            var5 = lastShape;
         }

         lastSource = var0;
         lastShape = var5;
         return var5;
      }
   }

   int edgeCount() {
      return this.edges.length / 6;
   }

   int boxCount() {
      return this.boxes.length / 6;
   }

   float sizeX() {
      return this.maxX - this.minX;
   }

   float sizeY() {
      return this.maxY - this.minY;
   }

   float sizeZ() {
      return this.maxZ - this.minZ;
   }

   boolean sameAs(k var1) {
      return var1 == this || var1 != null && Arrays.equals(this.edges, var1.edges) && Arrays.equals(this.boxes, var1.boxes);
   }

}
