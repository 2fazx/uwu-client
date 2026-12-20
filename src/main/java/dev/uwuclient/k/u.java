package dev.uwuclient.k;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.BitSet;
import java.util.List;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2804;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_6606;

final class u {
   static final int UNKNOWN = -1;
   private static final int TOP_SECTION = 3;
   private static final int TOP_Y = 63;
   private static final byte[] DARK = new byte[0];
   private final Long2ObjectOpenHashMap<u.b> columns = new Long2ObjectOpenHashMap();

   void clear() {
      this.columns.clear();
   }

   void chunk(class_638 var1, int var2, int var3, class_6606 var4) {
      this.columns.put(class_1923.method_8331(var2, var3), merge(var1, null, var4));
   }

   void update(class_638 var1, int var2, int var3, class_6606 var4) {
      long var5 = class_1923.method_8331(var2, var3);
      this.columns.put(var5, merge(var1, (u.b)this.columns.get(var5), var4));
   }

   void blockChanged(class_2338 var1) {
      if (var1.method_10264() <= 63) {
         u.b var2 = (u.b)this.columns.get(class_1923.method_8331(var1.method_10263() >> 4, var1.method_10260() >> 4));
         if (var2 != null) {
            if (var2.changed == null) {
               var2.changed = new LongOpenHashSet();
            }

            var2.changed.add(var1.method_10063());
         }
      }
   }

   u.b column(class_638 var1, int var2, int var3) {
      long var4 = class_1923.method_8331(var2, var3);
      u.b var6 = (u.b)this.columns.get(var4);
      if (var6 == null && var1.method_2935().method_12123(var2, var3)) {
         var6 = engine(var1, var2, var3);
         this.columns.put(var4, var6);
      }

      return var6;
   }

   void forgetUnloaded(class_638 var1) {
      this.columns.keySet().removeIf(var1x -> !var1.method_2935().method_12123(class_1923.method_8325(var1x), class_1923.method_8332(var1x)));
   }

   private static u.b merge(class_638 var0, u.b var1, class_6606 var2) {
      class_3568 var3 = var0.method_22336();
      u.b var4 = new u.b(var3.method_31929(), var3.method_31928());
      if (var1 != null && var1.lowest == var4.lowest && var1.layers.length == var4.layers.length) {
         System.arraycopy(var1.layers, 0, var4.layers, 0, var4.layers.length);
      }

      BitSet var5 = var2.method_38608();
      BitSet var6 = var2.method_38609();
      List var7 = var2.method_38610();
      int var8 = 0;

      for (int var9 = 0; var9 < var4.layers.length; var9++) {
         boolean var10 = var4.lowest + var9 <= 3;
         if (var5.get(var9)) {
            byte[] var11 = var8 < var7.size() ? (byte[])var7.get(var8) : null;
            var8++;
            var4.layers[var9] = var10 && var11 != null && var11.length == 2048 ? (byte[])var11.clone() : null;
         } else if (var6.get(var9)) {
            var4.layers[var9] = var10 ? DARK : null;
         }
      }

      return var4;
   }

   private static u.b engine(class_638 var0, int var1, int var2) {
      class_3568 var3 = var0.method_22336();
      u.b var4 = new u.b(var3.method_31929(), var3.method_31928());

      for (int var5 = 0; var5 < var4.layers.length && var4.lowest + var5 <= 3; var5++) {
         class_2804 var6 = var3.method_15562(class_1944.field_9282).method_15544(class_4076.method_18676(var1, var4.lowest + var5, var2));
         if (var6 != null) {
            var4.layers[var5] = var6.method_12146() ? DARK : (byte[])var6.method_12137().clone();
         }
      }

      return var4;
   }

   static final class b {
      private final int lowest;
      private final byte[][] layers;
      private LongOpenHashSet changed;

      private b(int var1, int var2) {
         this.lowest = var1;
         this.layers = new byte[var2][];
      }

      int get(int var1, int var2, int var3) {
         int var4 = (var2 >> 4) - this.lowest;
         byte[] var5 = var4 >= 0 && var4 < this.layers.length ? this.layers[var4] : null;
         if (var5 != null && (this.changed == null || !this.changed.contains(class_2338.method_10064(var1, var2, var3)))) {
            if (var5 == u.DARK) {
               return 0;
            } else {
               int var6 = (var2 & 15) << 8 | (var3 & 15) << 4 | var1 & 15;
               return var5[var6 >> 1] >> ((var6 & 1) << 2) & 15;
            }
         } else {
            return -1;
         }
      }
   }
}
