package dev.uwuclient.f;

import dev.uwuclient.e3.e;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1058;
import net.minecraft.class_7764;

final class n {
   static final int UNKNOWN = 0;
   private static final Map<class_7764, Integer> CACHE = new WeakHashMap<>();

   private n() {
   }

   static int of(class_1058 var0) {
      class_7764 var1 = var0.method_45851();
      Integer var2 = CACHE.get(var1);
      if (var2 == null) {
         var2 = measure(var1);
         CACHE.put(var1, var2);
      }

      return var2;
   }

   private static int measure(class_7764 var0) {
      class_1011[] var1 = var0 instanceof e var2 ? var2.uwuclient$images() : null;
      if (var1 != null && var1.length != 0 && var1[0] != null) {
         class_1011 var25 = var1[0];
         int var3 = Math.min(var0.method_45807(), var25.method_4307());
         int var4 = Math.min(var0.method_45815(), var25.method_4323());
         double var5 = 0.0;
         double var7 = 0.0;
         double var9 = 0.0;
         double var11 = 0.0;
         double var13 = 0.0;

         try {
            for (int var15 = 0; var15 < var4; var15++) {
               for (int var16 = 0; var16 < var3; var16++) {
                  int var17 = var25.method_61940(var16, var15);
                  double var18 = (var17 >>> 24) / 255.0;
                  if (!(var18 < 0.1)) {
                     var13 = Math.max(var13, luma(var17));
                  }
               }
            }

            for (int var26 = 0; var26 < var4; var26++) {
               for (int var28 = 0; var28 < var3; var28++) {
                  int var30 = var25.method_61940(var28, var26);
                  double var32 = (var30 >>> 24) / 255.0;
                  if (!(var32 < 0.1)) {
                     double var20 = luma(var30);
                     double var22 = var32 * (0.15 + Math.pow(var20 / Math.max(var13, 0.001), 2.0));
                     var5 += (var30 >> 16 & 0xFF) * var22;
                     var7 += (var30 >> 8 & 0xFF) * var22;
                     var9 += (var30 & 0xFF) * var22;
                     var11 += var22;
                  }
               }
            }
         } catch (RuntimeException var24) {
            return 0;
         }

         if (var11 <= 0.0) {
            return 0;
         } else {
            int var27 = (int)Math.round(var5 / var11);
            int var29 = (int)Math.round(var7 / var11);
            int var31 = (int)Math.round(var9 / var11);
            return 0xFF000000 | Math.min(255, var27) << 16 | Math.min(255, var29) << 8 | Math.min(255, var31);
         }
      } else {
         return 0;
      }
   }

   private static double luma(int var0) {
      return 0.299 * (var0 >> 16 & 0xFF) + 0.587 * (var0 >> 8 & 0xFF) + 0.114 * (var0 & 0xFF);
   }

   static int multiply(int var0, int var1) {
      int var2 = (var0 >> 16 & 0xFF) * (var1 >> 16 & 0xFF) / 255;
      int var3 = (var0 >> 8 & 0xFF) * (var1 >> 8 & 0xFF) / 255;
      int var4 = (var0 & 0xFF) * (var1 & 0xFF) / 255;
      return var0 & 0xFF000000 | var2 << 16 | var3 << 8 | var4;
   }
}
