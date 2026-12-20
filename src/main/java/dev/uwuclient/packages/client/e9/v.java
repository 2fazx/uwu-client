package dev.uwuclient.packages.client.e9;

import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import net.minecraft.class_1922;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;

final class v {
   private static final int ABOVE = 2;
   private static final int BELOW = 3;
   private static final long KEEP_NANOS = 400000000L;
   private static final float NONE = Float.NaN;
   private final Long2FloatOpenHashMap known = new Long2FloatOpenHashMap();
   private final class_2339 pos = new class_2339();
   private long since;

   v() {
      this.known.defaultReturnValue(-Float.MAX_VALUE);
   }

   void clear() {
      this.known.clear();
   }

   void tick(long var1) {
      if (var1 - this.since > 400000000L) {
         this.since = var1;
         this.known.clear();
      }
   }

   float top(class_1922 var1, int var2, int var3, double var4) {
      int var6 = class_3532.method_15357(var4);
      long var7 = (long)(var2 & 4194303) << 42 | (long)(var3 & 4194303) << 20 | var6 & 1048575;
      float var9 = this.known.get(var7);
      if (var9 != -Float.MAX_VALUE) {
         return var9;
      } else {
         float var10 = this.scan(var1, var2, var3, var6);
         this.known.put(var7, var10);
         return var10;
      }
   }

   private float scan(class_1922 var1, int var2, int var3, int var4) {
      boolean var5 = false;

      for (int var6 = var4 + 2; var6 >= var4 - 3; var6--) {
         class_2680 var7 = var1.method_8320(this.pos.method_10103(var2, var6, var3));
         if (var7.method_26215()) {
            var5 = true;
         } else {
            if (!var7.method_26227().method_15769()) {
               return Float.NaN;
            }

            class_265 var8 = var7.method_26218(var1, this.pos);
            boolean var9 = !var8.method_1110()
               && var7.method_26225()
               && class_2248.method_9501(var8.method_20538(class_2350.field_11036), class_2350.field_11036);
            if (var9) {
               return var5 ? (float)(var6 + var8.method_1105(class_2351.field_11052)) : Float.NaN;
            }

            if (!var7.method_26220(var1, this.pos).method_1110()) {
               return Float.NaN;
            }

            var5 = true;
         }
      }

      return Float.NaN;
   }

}
