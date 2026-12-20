package dev.uwuclient.k;

import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_5543;
import net.minecraft.class_638;
import net.minecraft.class_7134;
import net.minecraft.class_2338.class_2339;

final class g {
   private static final class_2350[] DIRECTIONS = (class_2350[])((class_2350[])EnumValues.values(class_2350.class));
   private static final int TOP_Y = 47;
   private static final int LARGE_BUDDING = 10;
   private static final int LARGE_LINING = 160;
   private static final int SETTLE_TICKS = 40;
   private static final int TORCH = 14;
   private static final int CELL_BITS = 2;
   private final Long2ObjectOpenHashMap<g.d> read = new Long2ObjectOpenHashMap();
   private final LongOpenHashSet budding = new LongOpenHashSet();
   private List<g.u> geodes = List.of();
   private boolean changed;

   void clear() {
      this.read.clear();
      this.budding.clear();
      this.geodes = List.of();
      this.changed = false;
   }

   void read(class_638 var1, class_2818 var2, int var3, LongArrayList var4) {
      int var5 = var2.method_12004().field_9181;
      int var6 = var2.method_12004().field_9180;

      for (int var7 = 0; var7 < 9; var7++) {
         long var8 = class_1923.method_8331(var5 + var7 % 3 - 1, var6 + var7 / 3 - 1);
         g.d var10 = var7 == 4 ? null : (g.d)this.read.get(var8);
         if (var10 != null && (var10.missing >> 8 - var7 & 1) != 0) {
            var4.add(var8);
         }
      }

      this.forget(var2.method_12004().method_8324());
      LongArrayList var25 = new LongArrayList();
      int var26 = 0;
      class_2339 var9 = new class_2339();
      boolean var27 = var1.method_27983() == class_1937.field_25179 || var1.method_40134().method_40225(class_7134.field_37666);
      class_2826[] var11 = var2.method_12006();

      for (int var12 = 0; var27 && var12 < var11.length; var12++) {
         int var13 = var2.method_31607() + (var12 << 4);
         class_2826 var14 = var11[var12];
         if (var13 <= 47 && !var14.method_38292() && var14.method_19523(g::lining)) {
            for (int var15 = 0; var15 < 4096; var15++) {
               class_2680 var16 = var14.method_12254(var15 & 15, var15 >> 8, var15 >> 4 & 15);
               if (lining(var16)) {
                  int var17 = (var5 << 4) + (var15 & 15);
                  int var18 = var13 + (var15 >> 8);
                  int var19 = (var6 << 4) + (var15 >> 4 & 15);
                  int var20 = 0;
                  boolean var21 = false;

                  for (int var22 = 0; var22 < 6 && !var21; var22++) {
                     var9.method_25505(var9.method_10103(var17, var18, var19), DIRECTIONS[var22]);
                     int var23 = (var9.method_10263() >> 4) - var5;
                     int var24 = (var9.method_10260() >> 4) - var6;
                     if (!var1.method_31601(var9.method_10264())) {
                        if (var1.method_2935().method_12123(var5 + var23, var6 + var24)) {
                           var21 = open(var1.method_8320(var9));
                        } else {
                           var20 |= 1 << var23 + 1 + 3 * (var24 + 1);
                        }
                     }
                  }

                  if (!var21) {
                     var26 |= var20;
                  } else {
                     long var28 = class_2338.method_10064(var17, var18, var19);
                     var25.add(var28);
                     if (var16.method_27852(class_2246.field_27160)) {
                        this.budding.add(var28);
                     }
                  }
               }
            }
         }
      }

      this.read.put(var2.method_12004().method_8324(), new g.d(var25.toLongArray(), var26, var3));
      this.changed = this.changed | !var25.isEmpty();
   }

   private void forget(long var1) {
      g.d var3 = (g.d)this.read.remove(var1);
      if (var3 != null && var3.blocks.length > 0) {
         this.changed = true;

         for (long var7 : var3.blocks) {
            this.budding.remove(var7);
         }
      }
   }

   LongOpenHashSet mined(class_638 var1, int var2) {
      for (long var6 : this.read.keySet().toLongArray()) {
         if (!var1.method_2935().method_12123(class_1923.method_8325(var6), class_1923.method_8332(var6))) {
            this.forget(var6);
         }
      }

      if (this.changed) {
         this.changed = false;
         this.geodes = this.assemble();
      }

      LongOpenHashSet var8 = new LongOpenHashSet();

      for (g.u var10 : this.geodes) {
         if (var10.large() && this.settled(var10, var2) && empty(var1, var10.lining)) {
            var8.add(var10.middle);
         }
      }

      return var8;
   }

   private List<g.u> assemble() {
      Long2ObjectOpenHashMap var1 = new Long2ObjectOpenHashMap();
      ObjectIterator var2 = this.read.values().iterator();

      while (var2.hasNext()) {
         g.d var3 = (g.d)var2.next();

         for (long var7 : var3.blocks) {
            ((LongArrayList)var1.computeIfAbsent(
                  class_2338.method_10064(class_2338.method_10061(var7) >> 2, class_2338.method_10071(var7) >> 2, class_2338.method_10083(var7) >> 2),
                  var0 -> new LongArrayList()
               ))
               .add(var7);
         }
      }

      ArrayList var11 = new ArrayList();
      LongArrayList var12 = new LongArrayList();

      while (!var1.isEmpty()) {
         var12.add(var1.keySet().iterator().nextLong());
         LongArrayList var13 = (LongArrayList)var1.remove(var12.getLong(0));

         while (!var12.isEmpty()) {
            long var14 = var12.removeLong(var12.size() - 1);

            for (int var15 = 0; var15 < 27; var15++) {
               long var8 = class_2338.method_10096(var14, var15 % 3 - 1, var15 / 9 - 1, var15 / 3 % 3 - 1);
               LongArrayList var10 = (LongArrayList)var1.remove(var8);
               if (var10 != null) {
                  var13.addAll(var10);
                  var12.add(var8);
               }
            }
         }

         var11.add(this.geode(var13));
      }

      return var11;
   }

   private g.u geode(LongArrayList var1) {
      int var2 = 0;
      int var3 = Integer.MAX_VALUE;
      int var4 = Integer.MAX_VALUE;
      int var5 = Integer.MIN_VALUE;
      int var6 = Integer.MIN_VALUE;
      long var7 = 0L;
      long var9 = 0L;
      LongListIterator var11 = var1.iterator();

      while (var11.hasNext()) {
         long var12 = (Long)var11.next();
         int var14 = class_2338.method_10061(var12);
         int var15 = class_2338.method_10083(var12);
         var2 += this.budding.contains(var12) ? 1 : 0;
         var3 = Math.min(var3, var14);
         var4 = Math.min(var4, var15);
         var5 = Math.max(var5, var14);
         var6 = Math.max(var6, var15);
         var7 += var14;
         var9 += var15;
      }

      long var16 = class_1923.method_8331((int)Math.floorDiv(var7, (long)var1.size()) >> 4, (int)Math.floorDiv(var9, (long)var1.size()) >> 4);
      return new g.u(var1, var2, var3 - 1 >> 4, var4 - 1 >> 4, var5 + 1 >> 4, var6 + 1 >> 4, var16);
   }

   private boolean settled(g.u var1, int var2) {
      for (int var3 = var1.minX; var3 <= var1.maxX; var3++) {
         for (int var4 = var1.minZ; var4 <= var1.maxZ; var4++) {
            g.d var5 = (g.d)this.read.get(class_1923.method_8331(var3, var4));
            if (var5 == null || var2 - var5.readAt < 40) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean empty(class_638 var0, LongArrayList var1) {
      class_2339 var2 = new class_2339();
      Long2IntOpenHashMap var3 = new Long2IntOpenHashMap();
      LongListIterator var4 = var1.iterator();

      while (var4.hasNext()) {
         long var5 = (Long)var4.next();

         for (class_2350 var10 : DIRECTIONS) {
            var2.method_25505(var2.method_16363(var5), var10);
            if (crystal(var0.method_8320(var2)) || var0.method_8314(class_1944.field_9282, var2) > 0 && source(var0, var2, var3) != 14) {
               return false;
            }
         }
      }

      return true;
   }

   private static int source(class_638 var0, class_2339 var1, Long2IntOpenHashMap var2) {
      LongArrayList var3 = new LongArrayList();
      class_2339 var4 = new class_2339();
      int var5 = var0.method_8314(class_1944.field_9282, var1);

      while (!var2.containsKey(var1.method_10063())) {
         var3.add(var1.method_10063());
         int var6 = var5;
         class_2350 var7 = null;

         for (class_2350 var11 : DIRECTIONS) {
            int var12 = var0.method_8314(class_1944.field_9282, var4.method_25505(var1, var11));
            if (var12 > var6) {
               var6 = var12;
               var7 = var11;
            }
         }

         if (var7 == null) {
            var2.put(var1.method_10063(), var5);
            break;
         }

         var1.method_10098(var7);
         var5 = var6;
      }

      int var13 = var2.get(var1.method_10063());
      LongListIterator var14 = var3.iterator();

      while (var14.hasNext()) {
         long var15 = (Long)var14.next();
         var2.put(var15, var13);
      }

      return var13;
   }

   private static boolean lining(class_2680 var0) {
      return var0.method_27852(class_2246.field_27159) || var0.method_27852(class_2246.field_27160);
   }

   private static boolean crystal(class_2680 var0) {
      return h.isAmethyst(var0) && !lining(var0);
   }

   private static boolean open(class_2680 var0) {
      return crystal(var0) || class_5543.method_31626(var0);
   }

   private record d(long[] blocks, int missing, int readAt) {
   }

   private record u(LongArrayList lining, int budding, int minX, int minZ, int maxX, int maxZ, long middle) {
      boolean large() {
         return this.budding > 0 ? this.budding >= 10 : this.lining.size() >= 160;
      }
   }
}
