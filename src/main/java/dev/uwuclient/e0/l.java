package dev.uwuclient.e0;

import dev.uwuclient.eb.y;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Reference2ByteOpenHashMap;
import java.util.Arrays;
import java.util.function.Predicate;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2682;
import net.minecraft.class_2804;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class l {
   private static final long BUDGET = 1500000L;
   private static final float AGAIN_PER_SECOND = 30.0F;
   private static final int SWEEP_TICKS = 10;
   private static final int LATER_TICKS = 15;
   private static final Long2ObjectOpenHashMap<l.j> SECTIONS = new Long2ObjectOpenHashMap();
   private static final LongArrayFIFOQueue URGENT = new LongArrayFIFOQueue();
   private static final LongArrayFIFOQueue BACKLOG = new LongArrayFIFOQueue();
   private static final LongOpenHashSet QUEUED = new LongOpenHashSet();
   private static final LongOpenHashSet READ = new LongOpenHashSet();
   private static final LongArrayFIFOQueue LATER = new LongArrayFIFOQueue();
   private static final LongArrayList WANTED = new LongArrayList();
   private static final LongOpenHashSet WANTED_SET = new LongOpenHashSet();
   private static final Reference2ByteOpenHashMap<class_2680> OPEN = new Reference2ByteOpenHashMap();
   private static final Predicate<class_2680> HOLDS_OPEN = l::open;
   private static class_638 lastLevel;
   private static int motes;
   private static int version;
   private static int ticks;
   private static int cursor;
   private static float owed;
   private static int sweptX = Integer.MIN_VALUE;
   private static int sweptZ;
   private static int sweptRange;
   private static int sweptBelow = Integer.MIN_VALUE;
   private static int sweptMinSection;
   private static int sweptTopSection = Integer.MIN_VALUE;
   private static boolean restart = true;
   private static final int SIDE = 18;
   private static final boolean[] IS_OPEN = new boolean[5832];
   private static final byte[] BLOCK = new byte[5832];
   private static final class_2818[] AROUND = new class_2818[9];
   private static final int[] SKY_COLUMN = new int[256];
   private static final class_2339 PROBE = new class_2339();
   private static int[] scratchMotes = new int[1024];
   private static int[] scratchFlow = new int[1024];

   private l() {
   }

   static void init() {
      ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1) -> {
         if (y.LIGHT_DEBUG.enabled()) {
            int var2 = var1.method_12004().field_9181;
            int var3 = var1.method_12004().field_9180;
            touchCross(var2, var3);
            LATER.enqueue(ticks + 15);
            LATER.enqueue(var1.method_12004().method_8324());
         }
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> forgetColumn(var1.method_12004().field_9181, var1.method_12004().field_9180));
      ClientTickEvents.END_CLIENT_TICK.register(l::tick);
   }

   static void restart() {
      restart = true;
   }

   static int version() {
      return version;
   }

   static int motes() {
      return motes;
   }

   static int now() {
      return ticks;
   }

   static Long2ObjectOpenHashMap<l.j> sections() {
      return SECTIONS;
   }

   static int pending() {
      return URGENT.size() + BACKLOG.size();
   }

   static void lightChanged(class_4076 var0) {
      if (y.LIGHT_DEBUG.enabled()) {
         long var1 = var0.method_18694();
         touch(var1);
         touch(class_4076.method_18678(var1, 1, 0, 0));
         touch(class_4076.method_18678(var1, -1, 0, 0));
         touch(class_4076.method_18678(var1, 0, 1, 0));
         touch(class_4076.method_18678(var1, 0, -1, 0));
         touch(class_4076.method_18678(var1, 0, 0, 1));
         touch(class_4076.method_18678(var1, 0, 0, -1));
      }
   }

   static void blockChanged(class_2338 var0) {
      if (y.LIGHT_DEBUG.enabled()) {
         int var1 = var0.method_10263();
         int var2 = var0.method_10264();
         int var3 = var0.method_10260();
         long var4 = class_4076.method_18685(class_4076.method_18675(var1), class_4076.method_18675(var2), class_4076.method_18675(var3));
         touch(var4);
         int var6 = var1 & 15;
         int var7 = var2 & 15;
         int var8 = var3 & 15;
         if (var6 == 0) {
            touch(class_4076.method_18678(var4, -1, 0, 0));
         }

         if (var6 == 15) {
            touch(class_4076.method_18678(var4, 1, 0, 0));
         }

         if (var7 == 0) {
            touch(class_4076.method_18678(var4, 0, -1, 0));
         }

         if (var7 == 15) {
            touch(class_4076.method_18678(var4, 0, 1, 0));
         }

         if (var8 == 0) {
            touch(class_4076.method_18678(var4, 0, 0, -1));
         }

         if (var8 == 15) {
            touch(class_4076.method_18678(var4, 0, 0, 1));
         }
      }
   }

   private static void touch(long var0) {
      if (WANTED_SET.contains(var0) && QUEUED.add(var0)) {
         URGENT.enqueue(var0);
      }
   }

   private static void touchCross(int var0, int var1) {
      touchColumn(var0, var1);
      touchColumn(var0 + 1, var1);
      touchColumn(var0 - 1, var1);
      touchColumn(var0, var1 + 1);
      touchColumn(var0, var1 - 1);
   }

   private static void touchColumn(int var0, int var1) {
      for (int var2 = sweptMinSection; var2 <= sweptTopSection; var2++) {
         touch(class_4076.method_18685(var0, var2, var1));
      }
   }

   private static void forgetColumn(int var0, int var1) {
      READ.removeIf(var2x -> class_4076.method_18686(var2x) == var0 && class_4076.method_18690(var2x) == var1);
      boolean var2 = SECTIONS.long2ObjectEntrySet().removeIf(var2x -> {
         long var3 = var2x.getLongKey();
         if (class_4076.method_18686(var3) == var0 && class_4076.method_18690(var3) == var1) {
            motes = motes - ((l.j)var2x.getValue()).count;
            return true;
         } else {
            return false;
         }
      });
      if (var2) {
         version++;
      }
   }

   private static void clear() {
      if (!SECTIONS.isEmpty()) {
         version++;
      }

      SECTIONS.clear();
      URGENT.clear();
      BACKLOG.clear();
      QUEUED.clear();
      READ.clear();
      LATER.clear();
      WANTED.clear();
      WANTED_SET.clear();
      motes = 0;
      sweptX = Integer.MIN_VALUE;
      sweptBelow = Integer.MIN_VALUE;
      sweptTopSection = Integer.MIN_VALUE;
   }

   private static void tick(class_310 var0) {
      ticks++;
      o var1 = y.LIGHT_DEBUG;
      if (var0.field_1687 != lastLevel) {
         lastLevel = var0.field_1687;
         clear();
         OPEN.clear();
      }

      if (var1.enabled() && var0.field_1687 != null && var0.field_1724 != null) {
         class_638 var2 = var0.field_1687;
         int var3 = var1.range.intValue();
         int var4 = var1.below.intValue();
         int var5 = class_4076.method_42615(var0.field_1724.method_23317());
         int var6 = class_4076.method_42615(var0.field_1724.method_23321());
         if (!restart && var4 == sweptBelow) {
            if (var5 != sweptX || var6 != sweptZ || var3 != sweptRange || ticks % 10 == 0) {
               sweep(var2, var5, var6, var3, var4);
            }
         } else {
            restart = false;
            sweep(var2, var5, var6, var3, var4);
            URGENT.clear();
            BACKLOG.clear();
            QUEUED.clear();

            for (int var7 = 0; var7 < WANTED.size(); var7++) {
               long var8 = WANTED.getLong(var7);
               QUEUED.add(var8);
               BACKLOG.enqueue(var8);
            }
         }

         while (!LATER.isEmpty() && (int)LATER.firstLong() - ticks <= 0) {
            LATER.dequeueLong();
            long var11 = LATER.dequeueLong();
            touchCross(class_1923.method_8325(var11), class_1923.method_8332(var11));
         }

         long var12 = System.nanoTime() + 1500000L;

         while (!URGENT.isEmpty() && System.nanoTime() < var12) {
            long var9 = URGENT.dequeueLong();
            QUEUED.remove(var9);
            read(var2, var9, var4);
         }

         while (!BACKLOG.isEmpty() && System.nanoTime() < var12) {
            long var13 = BACKLOG.dequeueLong();
            if (QUEUED.remove(var13)) {
               read(var2, var13, var4);
            }
         }

         owed = Math.min(owed + 1.5F, 8.0F);

         while (owed >= 1.0F && !WANTED.isEmpty() && System.nanoTime() < var12) {
            owed--;
            cursor = (cursor + 1) % WANTED.size();
            long var14 = WANTED.getLong(cursor);
            if (!QUEUED.contains(var14)) {
               read(var2, var14, var4);
            }
         }
      } else {
         if (!SECTIONS.isEmpty() || !WANTED.isEmpty()) {
            clear();
         }

         restart = true;
      }
   }

   private static void sweep(class_638 var0, int var1, int var2, int var3, int var4) {
      sweptX = var1;
      sweptZ = var2;
      sweptRange = var3;
      sweptBelow = var4;
      int var5 = var0.method_32891();
      int var6 = Math.min(var0.method_31597(), class_4076.method_18675(var4 - 1));
      sweptMinSection = var5;
      sweptTopSection = var6;
      int var7 = (var3 + 15) / 16 + 1;
      WANTED.clear();
      WANTED_SET.clear();
      class_310 var8 = class_310.method_1551();
      double var9 = var8.field_1724.method_23317();
      double var11 = var8.field_1724.method_23321();
      int var13 = Math.clamp((long)class_4076.method_42615(var8.field_1724.method_23318()), var5, Math.max(var5, var6));

      for (int var14 = 0; var14 <= var7; var14++) {
         for (int var15 = -var14; var15 <= var14; var15++) {
            for (int var16 = -var14; var16 <= var14; var16++) {
               if (Math.max(Math.abs(var15), Math.abs(var16)) == var14) {
                  int var17 = var1 + var15;
                  int var18 = var2 + var16;
                  double var19 = Math.clamp(var9, var17 * 16.0, var17 * 16.0 + 16.0) - var9;
                  double var21 = Math.clamp(var11, var18 * 16.0, var18 * 16.0 + 16.0) - var11;
                  if (!(var19 * var19 + var21 * var21 > (double)var3 * var3)) {
                     for (int var23 = 0; var23 <= var6 - var5; var23++) {
                        for (int var24 = var23 == 0 ? 1 : 0; var24 < 2; var24++) {
                           int var25 = var24 == 0 ? var13 - var23 : var13 + var23;
                           if (var25 >= var5 && var25 <= var6) {
                              long var26 = class_4076.method_18685(var17, var25, var18);
                              if (WANTED_SET.add(var26)) {
                                 WANTED.add(var26);
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      READ.removeIf(var0x -> !WANTED_SET.contains(var0x));
      boolean var28 = SECTIONS.long2ObjectEntrySet().removeIf(var0x -> {
         if (!WANTED_SET.contains(var0x.getLongKey())) {
            motes = motes - ((l.j)var0x.getValue()).count;
            return true;
         } else {
            return false;
         }
      });
      if (var28) {
         version++;
      }

      for (int var29 = 0; var29 < WANTED.size(); var29++) {
         long var30 = WANTED.getLong(var29);
         if (!READ.contains(var30) && QUEUED.add(var30)) {
            BACKLOG.enqueue(var30);
         }
      }

      if (cursor >= WANTED.size()) {
         cursor = 0;
      }
   }

   static boolean open(class_2680 var0) {
      byte var1 = OPEN.getOrDefault(var0, (byte)-1);
      if (var1 >= 0) {
         return var1 == 1;
      } else {
         boolean var2;
         try {
            var2 = var0.method_26220(class_2682.field_12294, class_2338.field_10980).method_1110() && !var0.method_26227().method_15767(class_3486.field_15518);
         } catch (RuntimeException var4) {
            var2 = false;
         }

         OPEN.put(var0, (byte)(var2 ? 1 : 0));
         return var2;
      }
   }

   private static int at(int var0, int var1, int var2) {
      return ((var1 + 1) * 18 + var2 + 1) * 18 + var0 + 1;
   }

   private static void read(class_638 var0, long var1, int var3) {
      int var4 = class_4076.method_18686(var1);
      int var5 = class_4076.method_18689(var1);
      int var6 = class_4076.method_18690(var1);
      int var7 = Math.min(16, var3 - (var5 << 4));
      class_2818 var8 = var0.method_2935().method_2857(var4, var6, class_2806.field_12803, false);
      int var9 = var5 - var0.method_32891();
      if (var8 != null && var7 > 0 && var9 >= 0 && var9 < var8.method_12006().length) {
         class_3562 var10 = var0.method_22336().method_15562(class_1944.field_9282);
         class_2804 var11 = var10.method_15544(class_4076.method_18676(var4, var5, var6));
         class_2826 var12 = var8.method_12006()[var9];
         if (var11 != null && !var11.method_12146() && (var12.method_38292() || var12.method_12265().method_19526(HOLDS_OPEN))) {
            for (int var13 = 0; var13 < 9; var13++) {
               int var14 = var13 % 3 - 1;
               int var15 = var13 / 3 - 1;
               AROUND[var13] = var14 == 0 && var15 == 0 ? var8 : var0.method_2935().method_2857(var4 + var14, var6 + var15, class_2806.field_12803, false);
            }

            fill(var0, var10, var4, var5, var6);
            class_3562 var32 = var0.method_22336().method_15562(class_1944.field_9284);
            class_2804 var33 = var32.method_15544(class_4076.method_18676(var4, var5, var6));
            if (var33 == null) {
               Arrays.fill(SKY_COLUMN, -1);
            }

            int var34 = 0;

            for (int var16 = 0; var16 < var7; var16++) {
               for (int var17 = 0; var17 < 16; var17++) {
                  for (int var18 = 0; var18 < 16; var18++) {
                     int var19 = at(var18, var16, var17);
                     byte var20 = BLOCK[var19];
                     if (var20 > 0 && IS_OPEN[var19]) {
                        int var21;
                        if (var33 != null) {
                           var21 = var33.method_12139(var18, var16, var17);
                        } else {
                           int var22 = var17 << 4 | var18;
                           if (SKY_COLUMN[var22] < 0) {
                              SKY_COLUMN[var22] = var32.method_15543(PROBE.method_10103((var4 << 4) + var18, (var5 << 4) + var16, (var6 << 4) + var17));
                           }

                           var21 = SKY_COLUMN[var22];
                        }

                        if (var20 > var21) {
                           byte var35 = IS_OPEN[var19 - 1] ? BLOCK[var19 - 1] : var20;
                           byte var23 = IS_OPEN[var19 + 1] ? BLOCK[var19 + 1] : var20;
                           byte var24 = IS_OPEN[var19 - 324] ? BLOCK[var19 - 324] : var20;
                           byte var25 = IS_OPEN[var19 + 324] ? BLOCK[var19 + 324] : var20;
                           byte var26 = IS_OPEN[var19 - 18] ? BLOCK[var19 - 18] : var20;
                           byte var27 = IS_OPEN[var19 + 18] ? BLOCK[var19 + 18] : var20;
                           int var28 = var35 - var23;
                           int var29 = var24 - var25;
                           int var30 = var26 - var27;
                           boolean var31 = var35 <= var20 && var23 <= var20 && var24 <= var20 && var25 <= var20 && var26 <= var20 && var27 <= var20;
                           if (var34 == scratchMotes.length) {
                              scratchMotes = Arrays.copyOf(scratchMotes, var34 * 2);
                              scratchFlow = Arrays.copyOf(scratchFlow, var34 * 2);
                           }

                           scratchMotes[var34] = var16 << 8 | var17 << 4 | var18 | var20 << 12 | (var31 ? 2097152 : 0);
                           scratchFlow[var34] = direction(var28, var29, var30);
                           var34++;
                        }
                     }
                  }
               }
            }

            store(var1, var34);
         } else {
            store(var1, 0);
         }
      } else {
         store(var1, 0);
      }
   }

   static int direction(int var0, int var1, int var2) {
      double var3 = Math.sqrt(var0 * var0 + var1 * var1 + var2 * var2);
      if (var3 < 1.0E-6) {
         return 0;
      } else {
         double var5 = 127.0 / var3;
         return (int)Math.round(var0 * var5) & 0xFF | ((int)Math.round(var1 * var5) & 0xFF) << 8 | ((int)Math.round(var2 * var5) & 0xFF) << 16;
      }
   }

   private static void fill(class_638 var0, class_3562 var1, int var2, int var3, int var4) {
      int var5 = var0.method_32891();

      for (int var6 = -1; var6 <= 1; var6++) {
         int var7 = var6 < 0 ? -1 : (var6 == 0 ? 0 : 16);
         int var8 = var6 < 0 ? -1 : (var6 == 0 ? 15 : 16);

         for (int var9 = 0; var9 < 9; var9++) {
            int var10 = var9 % 3 - 1;
            int var11 = var9 / 3 - 1;
            int var12 = var10 < 0 ? -1 : (var10 == 0 ? 0 : 16);
            int var13 = var10 < 0 ? -1 : (var10 == 0 ? 15 : 16);
            int var14 = var11 < 0 ? -1 : (var11 == 0 ? 0 : 16);
            int var15 = var11 < 0 ? -1 : (var11 == 0 ? 15 : 16);
            class_2818 var16 = AROUND[var9];
            int var17 = var3 + var6 - var5;
            class_2826 var18 = var16 != null && var17 >= 0 && var17 < var16.method_12006().length ? var16.method_12006()[var17] : null;
            class_2804 var19 = var18 == null ? null : var1.method_15544(class_4076.method_18676(var2 + var10, var3 + var6, var4 + var11));
            boolean var20 = var18 != null && var18.method_38292();
            class_2680 var21 = null;
            boolean var22 = false;

            for (int var23 = var7; var23 <= var8; var23++) {
               for (int var24 = var14; var24 <= var15; var24++) {
                  for (int var25 = var12; var25 <= var13; var25++) {
                     int var26 = at(var25, var23, var24);
                     boolean var27;
                     if (var18 == null) {
                        var27 = false;
                     } else if (var20) {
                        var27 = true;
                     } else {
                        class_2680 var28 = var18.method_12254(var25 & 15, var23 & 15, var24 & 15);
                        if (var28 != var21) {
                           var21 = var28;
                           var22 = open(var28);
                        }

                        var27 = var22;
                     }

                     IS_OPEN[var26] = var27;
                     BLOCK[var26] = (byte)(var19 == null ? 0 : var19.method_12139(var25 & 15, var23 & 15, var24 & 15));
                  }
               }
            }
         }
      }
   }

   private static void store(long var0, int var2) {
      READ.add(var0);
      l.j var3 = (l.j)SECTIONS.get(var0);
      if (var2 == 0) {
         if (var3 != null) {
            SECTIONS.remove(var0);
            motes = motes - var3.count;
            version++;
         }
      } else if (var3 == null || !same(var3, var2)) {
         int[] var4 = Arrays.copyOf(scratchMotes, var2);
         int[] var5 = Arrays.copyOf(scratchFlow, var2);
         int[] var6 = new int[var2];
         int var7 = 0;

         for (int var8 = 0; var8 < var2; var8++) {
            int var9 = var4[var8];
            int var10 = var9 & 4095;
            int var11 = var9 >> 12 & 15;
            if (var3 != null) {
               while (var7 < var3.count && (var3.motes[var7] & 4095) < var10) {
                  var7++;
               }
            }

            if (var3 != null && var7 < var3.count && (var3.motes[var7] & 4095) == var10) {
               int var12 = var3.motes[var7] >> 12 & 15;
               if (var12 == var11) {
                  var4[var8] = var9 | var3.motes[var7] & 2031616;
                  var6[var8] = var3.changed[var7];
               } else {
                  var4[var8] = var9 | var12 << 16;
                  var6[var8] = ticks;
               }
            } else {
               var4[var8] = var9 | var11 << 16 | 1048576;
               var6[var8] = ticks;
            }
         }

         if (var3 != null) {
            motes = motes - var3.count;
         }

         SECTIONS.put(var0, new l.j(var0, var2, var4, var5, var6));
         motes += var2;
         version++;
      }
   }

   private static boolean same(l.j var0, int var1) {
      if (var0.count != var1) {
         return false;
      } else {
         int var2 = 2162687;

         for (int var3 = 0; var3 < var1; var3++) {
            if ((var0.motes[var3] & var2) != (scratchMotes[var3] & var2) || var0.flow[var3] != scratchFlow[var3]) {
               return false;
            }
         }

         return true;
      }
   }

   static String describe() {
      int var0 = 0;
      int var1 = 0;
      ObjectIterator var2 = SECTIONS.long2ObjectEntrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         l.j var4 = (l.j)var3.getValue();

         for (int var5 = 0; var5 < var4.count; var5++) {
            if ((var4.motes[var5] >> 21 & 1) != 0) {
               var0++;
            }

            if ((var4.motes[var5] >> 12 & 15) >= 12) {
               var1++;
            }
         }
      }

      return motes
         + " motes ("
         + var1
         + " at 12+, "
         + var0
         + " peaks) in "
         + SECTIONS.size()
         + " sections, "
         + WANTED.size()
         + " in range, "
         + pending()
         + " queued, "
         + OPEN.size()
         + " block kinds";
   }

   static final class j {
      final long key;
      final int count;
      final int[] motes;
      final int[] flow;
      final int[] changed;

      j(long var1, int var3, int[] var4, int[] var5, int[] var6) {
         this.key = var1;
         this.count = var3;
         this.motes = var4;
         this.flow = var5;
         this.changed = var6;
      }
   }
}
