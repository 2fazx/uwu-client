package dev.uwuclient.k;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.function.LongPredicate;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;

final class k {
   static final int UNKNOWN = -1;
   private static final int MASK_CEILING_Y = 32;
   private final class_638 level;
   private final class_3562 light;
   private final LongPredicate settled;
   private final Long2ObjectOpenHashMap<k.m> sections = new Long2ObjectOpenHashMap();
   private long lastKey = Long.MIN_VALUE;
   private k.m last;

   k(class_638 var1, LongPredicate var2) {
      this.level = var1;
      this.light = var1.method_22336().method_15562(class_1944.field_9282);
      this.settled = var2;
   }

   int get(int var1, int var2, int var3) {
      k.m var4 = this.section(var1 >> 4, var2 >> 4, var3 >> 4);
      if (!var4.trusted) {
         return -1;
      } else {
         return var4.data == null ? 0 : var4.data.method_12139(var1 & 15, var2 & 15, var3 & 15);
      }
   }

   byte[] pattern(int var1, int var2, int var3) {
      k.m var4 = this.section(var1, var2, var3);
      return var4.trusted && var4.data != null && !var4.data.method_51380() ? var4.data.method_12137() : null;
   }

   boolean settled(int var1, int var2) {
      return this.settled.test(chunkKey(var1, var2));
   }

   private k.m section(int var1, int var2, int var3) {
      long var4 = class_4076.method_18685(var1, var2, var3);
      if (var4 == this.lastKey && this.last != null) {
         return this.last;
      } else {
         k.m var6 = (k.m)this.sections.get(var4);
         if (var6 == null) {
            var6 = this.read(var1, var2, var3);
            this.sections.put(var4, var6);
         }

         this.lastKey = var4;
         this.last = var6;
         return var6;
      }
   }

   private k.m read(int var1, int var2, int var3) {
      if (!this.settled.test(chunkKey(var1, var3))) {
         return k.m.UNTRUSTED;
      } else {
         class_2818 var4 = this.level.method_2935().method_12126(var1, var3, false);
         int var5 = this.level.method_31603(var2);
         if (var4 != null && var5 >= 0 && var5 < var4.method_12006().length) {
            class_2804 var6 = this.light.method_15544(class_4076.method_18676(var1, var2, var3));
            boolean var7 = var6 != null && !var6.method_51380();
            return !var7 && (var2 << 4) + 15 < 32 && hiddenLayer(var4.method_38259(var5)) ? k.m.UNTRUSTED : new k.m(var6, true);
         } else {
            return k.m.UNTRUSTED;
         }
      }
   }

   static boolean hiddenLayer(class_2826 var0) {
      return var0.method_38292() || !var0.method_19523(var0x -> !maskState(var0x));
   }

   private static boolean maskState(class_2680 var0) {
      return var0.method_26215()
         || var0.method_27852(class_2246.field_28888)
         || var0.method_27852(class_2246.field_10340)
         || var0.method_27852(class_2246.field_9987);
   }

   static long chunkKey(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   private record m(class_2804 data, boolean trusted) {
      static final k.m UNTRUSTED = new k.m(null, false);
   }
}
