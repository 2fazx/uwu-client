package dev.uwuclient.k;

import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.bytes.ByteArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import java.util.function.Predicate;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2353;

final class h {
   static final byte SEEN = 0;
   static final byte KEPT = 1;
   static final byte HOLE = 2;
   private static final int CLUSTER_LIGHT = 5;
   private static final int HALO_LIGHT = 4;
   private static final int MIN_RING = 2;
   private static final class_2350[] DIRECTIONS = (class_2350[])((class_2350[])EnumValues.values(class_2350.class));
   private static final long[] NONE = new long[0];
   static final Predicate<class_2680> OPEN = var0 -> var0.method_26215()
      || var0.method_27852(class_2246.field_10382)
      || var0.method_27852(class_2246.field_27161)
      || var0.method_27852(class_2246.field_27162)
      || var0.method_27852(class_2246.field_27163)
      || var0.method_27852(class_2246.field_27164);

   private h() {
   }

   static h.x read(class_638 var0, k var1, int var2, int var3, int var4, int var5, long var6) {
      class_2818 var8 = var0.method_2935().method_12126(var2, var3, false);
      if (var8 != null && var4 <= var5) {
         LongArrayList var9 = new LongArrayList();
         LongArrayList var10 = new LongArrayList();
         LongArrayList var11 = new LongArrayList();
         ByteArrayList var12 = new ByteArrayList();
         LongArrayList var13 = new LongArrayList();
         int var14 = readBlocks(var8, var2, var3, var4, var5, var9, var10, var11, var12, var13);
         var14 += readLight(var0, var1, var2, var3, var4, var5, var11, var12);
         boolean var15 = true;

         for (int var16 = -1; var16 <= 1 && var15; var16++) {
            for (int var17 = -1; var17 <= 1; var17++) {
               if (!var1.settled(var2 + var16, var3 + var17)) {
                  var15 = false;
                  break;
               }
            }
         }

         return new h.x(var9.toLongArray(), var10.toLongArray(), var11.toLongArray(), var12.toByteArray(), var13.toLongArray(), var15, var14, var6);
      } else {
         return new h.x(NONE, NONE, NONE, new byte[0], NONE, false, 0, var6);
      }
   }

   private static int readBlocks(
      class_2818 var0,
      int var1,
      int var2,
      int var3,
      int var4,
      LongArrayList var5,
      LongArrayList var6,
      LongArrayList var7,
      ByteArrayList var8,
      LongArrayList var9
   ) {
      class_2826[] var10 = var0.method_12006();
      int var11 = var0.method_31607();
      int var12 = 0;

      for (int var13 = 0; var13 < var10.length; var13++) {
         class_2826 var14 = var10[var13];
         int var15 = var11 + (var13 << 4);
         if (var14 != null && !var14.method_38292() && var15 <= var4 && var15 + 15 >= var3 && var14.method_19523(h::isAmethyst)) {
            var12++;

            for (int var16 = 0; var16 < 16; var16++) {
               int var17 = var15 + var16;
               if (var17 >= var3 && var17 <= var4) {
                  for (int var18 = 0; var18 < 16; var18++) {
                     for (int var19 = 0; var19 < 16; var19++) {
                        class_2680 var20 = var14.method_12254(var19, var16, var18);
                        if (isAmethyst(var20)) {
                           long var21 = class_2338.method_10064((var1 << 4) + var19, var17, (var2 << 4) + var18);
                           if (var20.method_27852(class_2246.field_27161)) {
                              var7.add(var21);
                              var8.add((byte)0);
                           } else if (var20.method_27852(class_2246.field_27160)) {
                              var5.add(var21);
                              var6.add(var21);
                           } else if (var20.method_27852(class_2246.field_27159)) {
                              var5.add(var21);
                           } else {
                              var9.add(var21);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var12;
   }

   private static int readLight(class_638 var0, k var1, int var2, int var3, int var4, int var5, LongArrayList var6, ByteArrayList var7) {
      class_2339 var8 = new class_2339();
      Long2IntOpenHashMap var9 = new Long2IntOpenHashMap();
      int var10 = 0;
      int var11 = var2 << 4;
      int var12 = var3 << 4;

      for (int var13 = var4 >> 4; var13 <= var5 >> 4; var13++) {
         byte[] var14 = var1.pattern(var2, var13, var3);
         if (var14 != null) {
            var10++;
            int var15 = Math.max(var4, var13 << 4);
            int var16 = Math.min(var5, (var13 << 4) + 15);

            for (int var17 = var15; var17 <= var16; var17++) {
               int var18 = (var17 & 15) << 7;

               for (int var19 = 0; var19 < 128; var19++) {
                  int var20 = var14[var18 + var19] & 255;
                  int var21 = var20 & 15;
                  int var22 = var20 >> 4;
                  if (var21 >= 4 || var22 >= 4) {
                     int var23 = var12 + (var19 >> 3);
                     int var24 = var11 + ((var19 & 7) << 1);
                     if (var21 == 5 || var21 == 4) {
                        candidate(var0, var1, var8, var24, var17, var23, var21, var2, var3, var4, var5, var6, var7, var9);
                     }

                     if (var22 == 5 || var22 == 4) {
                        candidate(var0, var1, var8, var24 + 1, var17, var23, var22, var2, var3, var4, var5, var6, var7, var9);
                     }
                  }
               }
            }
         }

         for (class_2350 var32 : class_2353.field_11062) {
            int var33 = var2 + var32.method_10148();
            int var35 = var3 + var32.method_10165();
            byte[] var37 = var1.pattern(var33, var13, var35);
            if (var37 != null) {
               int var39 = Math.max(var4, var13 << 4);
               int var41 = Math.min(var5, (var13 << 4) + 15);

               for (int var42 = var39; var42 <= var41; var42++) {
                  for (int var43 = 0; var43 < 16; var43++) {
                     int var44 = var32 == class_2350.field_11039 ? 15 : (var32 == class_2350.field_11034 ? 0 : var43);
                     int var25 = var32 == class_2350.field_11043 ? 15 : (var32 == class_2350.field_11035 ? 0 : var43);
                     int var26 = (var42 & 15) << 8 | var25 << 4 | var44;
                     int var27 = var37[var26 >> 1] >> ((var26 & 1) << 2) & 15;
                     if (var27 == 4) {
                        ring(var0, var1, var8, (var33 << 4) + var44, var42, (var35 << 4) + var25, var2, var3, var4, var5, var9);
                     }
                  }
               }
            }
         }
      }

      ObjectIterator var28 = var9.long2IntEntrySet().iterator();

      while (var28.hasNext()) {
         Entry var29 = (Entry)var28.next();
         if (var29.getIntValue() >= 2) {
            long var31 = var29.getLongKey();
            int var34 = class_2338.method_10061(var31);
            int var36 = class_2338.method_10071(var31);
            int var38 = class_2338.method_10083(var31);
            if (fullRing(var1, var34, var36, var38)) {
               class_2680 var40 = var0.method_8320(var8.method_10103(var34, var36, var38));
               if (!isBody(var40) && !isAmethyst(var40) && var40.method_26213() <= 0) {
                  var6.add(var31);
                  var7.add((byte)2);
               }
            }
         }
      }

      return var10;
   }

   private static void candidate(
      class_638 var0,
      k var1,
      class_2339 var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      LongArrayList var11,
      ByteArrayList var12,
      Long2IntOpenHashMap var13
   ) {
      if (var6 == 4) {
         ring(var0, var1, var2, var3, var4, var5, var7, var8, var9, var10, var13);
      } else {
         var2.method_10103(var3, var4, var5);
         class_2680 var14 = var0.method_8320(var2);
         if (!var14.method_27852(class_2246.field_27161) && var14.method_26213() < 5) {
            boolean var15 = false;

            for (class_2350 var19 : DIRECTIONS) {
               int var20 = var1.get(var3 + var19.method_10148(), var4 + var19.method_10164(), var5 + var19.method_10165());
               if (var20 == -1 || var20 > 5) {
                  return;
               }

               var15 |= var20 == 4;
            }

            if (var15) {
               var11.add(class_2338.method_10064(var3, var4, var5));
               var12.add((byte)1);
            }
         }
      }
   }

   private static boolean fullRing(k var0, int var1, int var2, int var3) {
      for (class_2350 var7 : DIRECTIONS) {
         int var8 = var0.get(var1 + var7.method_10148(), var2 + var7.method_10164(), var3 + var7.method_10165());
         if (var8 != 0 && var8 != 4) {
            return false;
         }
      }

      return true;
   }

   private static void ring(
      class_638 var0, k var1, class_2339 var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, Long2IntOpenHashMap var10
   ) {
      long[] var11 = new long[6];
      int var12 = 0;

      for (class_2350 var16 : DIRECTIONS) {
         int var17 = var3 + var16.method_10148();
         int var18 = var4 + var16.method_10164();
         int var19 = var5 + var16.method_10165();
         int var20 = var1.get(var17, var18, var19);
         if (var20 == -1 || var20 > 4) {
            return;
         }

         if (var20 == 0 && var17 >> 4 == var6 && var19 >> 4 == var7 && var18 >= var8 && var18 <= var9) {
            var11[var12++] = class_2338.method_10064(var17, var18, var19);
         }
      }

      if (var12 != 0) {
         var2.method_10103(var3, var4, var5);
         if (var0.method_8320(var2).method_26213() <= 0) {
            for (int var21 = 0; var21 < var12; var21++) {
               var10.addTo(var11[var21], 1);
            }
         }
      }
   }

   static boolean isAmethyst(class_2680 var0) {
      return var0.method_27852(class_2246.field_27159)
         || var0.method_27852(class_2246.field_27160)
         || var0.method_27852(class_2246.field_27161)
         || var0.method_27852(class_2246.field_27162)
         || var0.method_27852(class_2246.field_27163)
         || var0.method_27852(class_2246.field_27164);
   }

   static boolean isBody(class_2680 var0) {
      return var0.method_27852(class_2246.field_27159)
         || var0.method_27852(class_2246.field_27160)
         || var0.method_27852(class_2246.field_27114)
         || var0.method_27852(class_2246.field_29032);
   }

   record x(long[] body, long[] budding, long[] crystals, byte[] kinds, long[] buds, boolean complete, int cost, long tick) {
      boolean empty() {
         return this.body.length == 0 && this.crystals.length == 0 && this.buds.length == 0;
      }

      boolean same(h.x var1) {
         return this.complete == var1.complete
            && Arrays.equals(this.body, var1.body)
            && Arrays.equals(this.budding, var1.budding)
            && Arrays.equals(this.crystals, var1.crystals)
            && Arrays.equals(this.kinds, var1.kinds)
            && Arrays.equals(this.buds, var1.buds);
      }
   }
}
