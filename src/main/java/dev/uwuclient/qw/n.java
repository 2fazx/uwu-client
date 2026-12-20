package dev.uwuclient.qw;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_4970.class_4971;

final class n {
   private static final long BUDGET = 1400000L;
   private static final int STREET_RANGE = 96;
   private static final int CAVE_RANGE = 48;
   private static final int CAVE_UP = 24;
   private static final int CAVE_HEIGHT = 8;
   private static final int REPLAN = 6;
   private static final long SALT = 104376027650619L;
   private static final Long2ObjectOpenHashMap<n.k> STREETS = new Long2ObjectOpenHashMap();
   private static final Long2ObjectOpenHashMap<n.k> CAVES = new Long2ObjectOpenHashMap();
   private static final LongArrayList QUEUE = new LongArrayList();
   private static final LongArrayList URGENT = new LongArrayList();
   private static final LongOpenHashSet QUEUED = new LongOpenHashSet();
   private static int queueAt;
   static final List<dev.uwuclient.qw.k> LAMPS = new ArrayList<>();
   private static int version;
   private static class_638 lastLevel;
   private static int planX = Integer.MIN_VALUE;
   private static int planY;
   private static int planZ;
   private static String plannedLook = "";
   private static int spacing = 14;
   private static int caveSpacing = 12;
   private static boolean underground = true;
   private static String streets = "Mixed";
   private static final class_2339 PROBE = new class_2339();
   private static final class_2339 PROBE2 = new class_2339();
   private static int probeAt;

   private n() {
   }

   static int version() {
      return version;
   }

   static int pending() {
      return QUEUE.size() - queueAt + URGENT.size();
   }

   static void tick(boolean var0) {
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      long var3 = System.nanoTime();
      if (var2 != lastLevel) {
         lastLevel = var2;
         clearNow();
      }

      if (var0 && var2 != null && var1.field_1724 != null) {
         p var5 = dev.uwuclient.eb.y.FULLBRIGHT;
         String var6 = var5.amount.get() + "|" + var5.streets.get() + "|" + var5.underground.enabled();
         if (!var6.equals(plannedLook)) {
            plannedLook = var6;
            spacing = var5.spacing();
            String var7 = var5.amount.get();

            caveSpacing = switch (var7) {
               case "Few" -> 16;
               case "Many" -> 9;
               default -> 12;
            };
            underground = var5.underground.enabled();
            streets = var5.streets.get();
            leaveAll(var3);
            STREETS.clear();
            CAVES.clear();
            resetQueue();
            planX = Integer.MIN_VALUE;
         }

         class_243 var17 = var1.field_1773.method_19418().method_19332() ? var1.field_1773.method_19418().method_71156() : var1.field_1724.method_73189();
         int var18 = (int)Math.floor(var17.field_1352);
         int var9 = (int)Math.floor(var17.field_1351);
         int var10 = (int)Math.floor(var17.field_1350);
         if (planX == Integer.MIN_VALUE || Math.abs(var18 - planX) + Math.abs(var10 - planZ) >= 6 || Math.abs(var9 - planY) >= 6) {
            plan(var2, var18, var9, var10, var1.field_1690.method_38521(), var3);
         }

         long var11 = var3 + 1400000L;

         while (System.nanoTime() < var11) {
            long var13;
            if (!URGENT.isEmpty()) {
               var13 = URGENT.removeLong(URGENT.size() - 1);
            } else {
               if (queueAt >= QUEUE.size()) {
                  break;
               }

               var13 = QUEUE.getLong(queueAt++);
            }

            QUEUED.remove(var13);
            boolean var15 = (var13 & 1L) == 0L;
            n.k var16 = (n.k)(var15 ? STREETS : CAVES).get(var13);
            if (var16 != null) {
               work(var2, var16, var3);
            }
         }

         if (queueAt >= QUEUE.size() && queueAt > 0) {
            QUEUE.clear();
            queueAt = 0;
         }

         reprobe(var2);
         sweep(var3);
      } else {
         leaveAll(var3);
         sweep(var3);
      }
   }

   private static void reprobe(class_638 var0) {
      int var1 = LAMPS.size();

      for (int var2 = 0; var2 < Math.min(6, var1); var2++) {
         probeAt = (probeAt + 1) % var1;
         probe(var0, LAMPS.get(probeAt));
      }
   }

   static void probe(class_638 var0, dev.uwuclient.qw.k var1) {
      class_2338 var2 = class_2338.method_49637(var1.lightX(), var1.lightY(), var1.lightZ());
      var1.blockLight = var0.method_8314(class_1944.field_9282, var2);
      var1.skyLight = var0.method_8314(class_1944.field_9284, var2);
   }

   private static void resetQueue() {
      QUEUE.clear();
      URGENT.clear();
      QUEUED.clear();
      queueAt = 0;
   }

   private static void plan(class_638 var0, int var1, int var2, int var3, int var4, long var5) {
      planX = var1;
      planY = var2;
      planZ = var3;
      int var7 = Math.min(96, Math.max(32, var4 * 16 - 8));
      ArrayList<long[]> var8 = new ArrayList<>();
      int var9 = Math.floorDiv(var1 - var7, spacing);
      int var10 = Math.floorDiv(var1 + var7, spacing);
      int var11 = Math.floorDiv(var3 - var7, spacing);
      int var12 = Math.floorDiv(var3 + var7, spacing);
      LongOpenHashSet var13 = new LongOpenHashSet();

      for (int var14 = var9; var14 <= var10; var14++) {
         for (int var15 = var11; var15 <= var12; var15++) {
            double var16 = (var14 + 0.5) * spacing - var1;
            double var18 = (var15 + 0.5) * spacing - var3;
            double var20 = var16 * var16 + var18 * var18;
            if (!(var20 > (double)(var7 + spacing) * (var7 + spacing))) {
               long var22 = streetKey(var14, var15);
               var13.add(var22);
               if (!STREETS.containsKey(var22)) {
                  STREETS.put(var22, new n.k(var22, true, var14, 0, var15));
                  var8.add(new long[]{var22, (long)var20});
               }
            }
         }
      }

      dropUnwanted(STREETS, var13, var5);
      var13.clear();
      if (underground) {
         int var35 = var0.method_31607();
         int var37 = var0.method_31600();
         var9 = Math.floorDiv(var1 - 48, caveSpacing);
         var10 = Math.floorDiv(var1 + 48, caveSpacing);
         var11 = Math.floorDiv(var3 - 48, caveSpacing);
         var12 = Math.floorDiv(var3 + 48, caveSpacing);
         int var40 = Math.floorDiv(Math.max(var35, var2 - 24), 8);
         int var17 = Math.floorDiv(Math.min(var37, var2 + 24), 8);

         for (int var44 = var9; var44 <= var10; var44++) {
            for (int var19 = var11; var19 <= var12; var19++) {
               for (int var45 = var40; var45 <= var17; var45++) {
                  double var21 = (var44 + 0.5) * caveSpacing - var1;
                  double var23 = (var45 + 0.5) * 8.0 - var2;
                  double var25 = (var19 + 0.5) * caveSpacing - var3;
                  double var27 = var21 * var21 + var25 * var25 + var23 * var23 * 2.0;
                  if (!(var21 * var21 + var25 * var25 > (double)(48 + caveSpacing) * (48 + caveSpacing))) {
                     long var29 = caveKey(var44, var45, var19);
                     var13.add(var29);
                     if (!CAVES.containsKey(var29)) {
                        CAVES.put(var29, new n.k(var29, false, var44, var45, var19));
                        var8.add(new long[]{var29, (long)(var27 * 0.8)});
                     }
                  }
               }
            }
         }
      }

      dropUnwanted(CAVES, var13, var5);
      var8.sort((var0x, var1x) -> Long.compare(var0x[1], var1x[1]));
      LongArrayList var36 = new LongArrayList();

      for (int var38 = queueAt; var38 < QUEUE.size(); var38++) {
         long var41 = QUEUE.getLong(var38);
         if (!STREETS.containsKey(var41) && !CAVES.containsKey(var41)) {
            QUEUED.remove(var41);
         } else {
            var36.add(var41);
         }
      }

      QUEUE.clear();
      queueAt = 0;
      int var39 = 0;
      int var42 = 0;

      while (var39 < var36.size() || var42 < var8.size()) {
         if (var42 < var8.size() && (var39 >= var36.size() || distance(var36.getLong(var39), var1, var2, var3) > ((long[])var8.get(var42))[1])) {
            long var43 = ((long[])var8.get(var42++))[0];
            if (QUEUED.add(var43)) {
               QUEUE.add(var43);
            }
         } else {
            QUEUE.add(var36.getLong(var39++));
         }
      }
   }

   private static long distance(long var0, int var2, int var3, int var4) {
      n.k var5 = (n.k)((var0 & 1L) == 0L ? STREETS : CAVES).get(var0);
      if (var5 == null) {
         return Long.MAX_VALUE;
      } else if (var5.street) {
         double var12 = (var5.cx + 0.5) * spacing - var2;
         double var13 = (var5.cz + 0.5) * spacing - var4;
         return (long)(var12 * var12 + var13 * var13);
      } else {
         double var6 = (var5.cx + 0.5) * caveSpacing - var2;
         double var8 = (var5.cy + 0.5) * 8.0 - var3;
         double var10 = (var5.cz + 0.5) * caveSpacing - var4;
         return (long)((var6 * var6 + var10 * var10 + var8 * var8 * 2.0) * 0.8);
      }
   }

   private static void dropUnwanted(Long2ObjectOpenHashMap<n.k> var0, LongOpenHashSet var1, long var2) {
      ObjectIterator var4 = var0.long2ObjectEntrySet().fastIterator();

      while (var4.hasNext()) {
         Entry var5 = (Entry)var4.next();
         if (!var1.contains(var5.getLongKey())) {
            n.k var6 = (n.k)var5.getValue();
            if (var6.lamp != null) {
               leave(var6.lamp, var2);
            }

            var4.remove();
         }
      }
   }

   private static void work(class_638 var0, n.k var1, long var2) {
      n.y var4 = var1.street ? street(var0, var1) : cave(var0, var1);
      if (var4 != n.y.PENDING) {
         var1.known = true;
         dev.uwuclient.qw.k var5 = var4.lamp;
         if (var1.lamp == null || var5 == null || !var1.lamp.same(var5)) {
            if (var1.lamp != null) {
               leave(var1.lamp, var2);
            }

            var1.lamp = var5;
            if (var5 != null) {
               var5.born = var2;
               probe(var0, var5);
               z.born(var5, var2);
               LAMPS.add(var5);
               version++;
            }
         }
      }
   }

   private static void leave(dev.uwuclient.qw.k var0, long var1) {
      if (var0.gone == 0L) {
         var0.gone = var1;
         version++;
      }
   }

   private static void leaveAll(long var0) {
      for (dev.uwuclient.qw.k var3 : LAMPS) {
         leave(var3, var0);
      }

      if (!STREETS.isEmpty() || !CAVES.isEmpty()) {
         STREETS.clear();
         CAVES.clear();
         resetQueue();
         planX = Integer.MIN_VALUE;
      }
   }

   private static void sweep(long var0) {
      if (LAMPS.removeIf(var2 -> var2.gone != 0L && z.goneFor(var2, var0) >= 1.0F)) {
         version++;
      }
   }

   static void clearNow() {
      LAMPS.clear();
      STREETS.clear();
      CAVES.clear();
      resetQueue();
      planX = Integer.MIN_VALUE;
      plannedLook = "";
      version++;
   }

   static void blockChanged(class_2338 var0) {
      if (!STREETS.isEmpty() || !CAVES.isEmpty()) {
         int var1 = var0.method_10263();
         int var2 = var0.method_10264();
         int var3 = var0.method_10260();

         for (int var4 = Math.floorDiv(var1 - 3, spacing); var4 <= Math.floorDiv(var1 + 3, spacing); var4++) {
            for (int var5 = Math.floorDiv(var3 - 3, spacing); var5 <= Math.floorDiv(var3 + 3, spacing); var5++) {
               urgent(streetKey(var4, var5));
            }
         }

         for (int var7 = Math.floorDiv(var1 - 1, caveSpacing); var7 <= Math.floorDiv(var1 + 1, caveSpacing); var7++) {
            for (int var8 = Math.floorDiv(var3 - 1, caveSpacing); var8 <= Math.floorDiv(var3 + 1, caveSpacing); var8++) {
               for (int var6 = Math.floorDiv(var2 - 2, 8); var6 <= Math.floorDiv(var2 + 11, 8); var6++) {
                  urgent(caveKey(var7, var6, var8));
               }
            }
         }
      }
   }

   static void chunkLoaded(int var0, int var1) {
      if (!STREETS.isEmpty() || !CAVES.isEmpty()) {
         int var2 = var0 * 16 - 3;
         int var3 = var0 * 16 + 18;
         int var4 = var1 * 16 - 3;
         int var5 = var1 * 16 + 18;
         ObjectIterator var6 = STREETS.values().iterator();

         while (var6.hasNext()) {
            n.k var7 = (n.k)var6.next();
            int var8 = var7.cx * spacing;
            int var9 = var7.cz * spacing;
            if (var8 <= var3 && var8 + spacing >= var2 && var9 <= var5 && var9 + spacing >= var4) {
               urgent(var7.key);
            }
         }

         var6 = CAVES.values().iterator();

         while (var6.hasNext()) {
            n.k var11 = (n.k)var6.next();
            int var12 = var11.cx * caveSpacing;
            int var13 = var11.cz * caveSpacing;
            if (var12 <= var3 && var12 + caveSpacing >= var2 && var13 <= var5 && var13 + caveSpacing >= var4) {
               urgent(var11.key);
            }
         }
      }
   }

   static void chunkUnloaded(int var0, int var1) {
      boolean var2 = false;

      for (dev.uwuclient.qw.k var4 : LAMPS) {
         if (Math.floorDiv((int)Math.floor(var4.x), 16) == var0 && Math.floorDiv((int)Math.floor(var4.z), 16) == var1) {
            var4.gone = 1L;
            var2 = true;
         }
      }

      if (var2) {
         ObjectIterator var5 = STREETS.values().iterator();

         while (var5.hasNext()) {
            n.k var7 = (n.k)var5.next();
            if (var7.lamp != null && var7.lamp.gone == 1L) {
               var7.lamp = null;
               var7.known = false;
            }
         }

         var5 = CAVES.values().iterator();

         while (var5.hasNext()) {
            n.k var8 = (n.k)var5.next();
            if (var8.lamp != null && var8.lamp.gone == 1L) {
               var8.lamp = null;
               var8.known = false;
            }
         }

         LAMPS.removeIf(var0x -> var0x.gone == 1L);
         version++;
      }
   }

   private static void urgent(long var0) {
      if ((STREETS.containsKey(var0) || CAVES.containsKey(var0)) && QUEUED.add(var0)) {
         URGENT.add(var0);
      }
   }

   private static long streetKey(int var0, int var1) {
      return (var0 & 16777215L) << 25 | (var1 & 16777215L) << 1;
   }

   private static long caveKey(int var0, int var1, int var2) {
      return (var0 & 1048575L) << 37 | (var2 & 1048575L) << 17 | (var1 & 65535L) << 1 | 1L;
   }

   private static long hash(long var0, long var2, long var4) {
      long var6 = 104376027650619L ^ var0 * -7046029254386353131L ^ var2 * -4417276706812531889L ^ var4 * 1609587929392839161L;
      var6 ^= var6 >>> 33;
      var6 *= -49064778989728563L;
      var6 ^= var6 >>> 33;
      var6 *= -4265267296055464877L;
      return var6 ^ var6 >>> 33;
   }

   private static float unit(long var0) {
      return (float)(var0 >>> 40) / 1.6777216E7F;
   }

   private static boolean loaded(class_638 var0, int var1, int var2) {
      return var0.method_2935().method_12123(class_4076.method_18675(var1), class_4076.method_18675(var2));
   }

   private static boolean open(class_638 var0, class_2338 var1) {
      class_2680 var2 = var0.method_8320(var1);
      if (var2.method_26215()) {
         return true;
      } else {
         return var2.method_26227().method_15769() && !var2.method_26164(class_3481.field_15503) ? var2.method_26220(var0, var1).method_1110() : false;
      }
   }

   private static boolean air(class_638 var0, class_2338 var1) {
      class_2680 var2 = var0.method_8320(var1);
      return var2.method_26215()
         || var2.method_26227().method_15769()
            && !var2.method_26164(class_3481.field_15503)
            && !var2.method_51366()
            && !var2.method_26225()
            && var2.method_26220(var0, var1).method_1110();
   }

   private static boolean solid(class_638 var0, class_2338 var1, class_2350 var2) {
      class_2680 var3 = var0.method_8320(var1);
      return !var3.method_26215() && var3.method_26227().method_15769() && var3.method_26206(var0, var1, var2) && !var3.method_26164(class_3481.field_15503);
   }

   private static n.y street(class_638 var0, n.k var1) {
      if (var0.method_8597().comp_643()) {
         return n.y.NONE;
      } else {
         int var2 = var1.cx * spacing;
         int var3 = var1.cz * spacing;
         int var4 = Math.max(2, spacing / 5);
         int var5 = Math.max(1, spacing - var4 * 2);
         if (loaded(var0, var2 - 2, var3 - 2)
            && loaded(var0, var2 + spacing + 2, var3 - 2)
            && loaded(var0, var2 - 2, var3 + spacing + 2)
            && loaded(var0, var2 + spacing + 2, var3 + spacing + 2)) {
            e.o var6 = streetModel(var1.cx, var1.cz);
            if (var6 == null) {
               return n.y.NONE;
            } else {
               for (int var7 = 0; var7 < 7; var7++) {
                  long var8 = hash(var1.cx, var1.cz, var7 * 31L + 7L);
                  int var10;
                  int var11;
                  if (var7 == 0) {
                     var10 = var2 + spacing / 2 + (int)((unit(var8) - 0.5F) * var5 * 0.5F);
                     var11 = var3 + spacing / 2 + (int)((unit(var8 >>> 7) - 0.5F) * var5 * 0.5F);
                  } else {
                     var10 = var2 + var4 + (int)(unit(var8) * var5);
                     var11 = var3 + var4 + (int)(unit(var8 >>> 7) * var5);
                  }

                  dev.uwuclient.qw.k var12 = streetAt(var0, var1, var6, var10, var11, var8);
                  if (var12 != null) {
                     return new n.y(var12);
                  }
               }

               return n.y.NONE;
            }
         } else {
            return n.y.PENDING;
         }
      }
   }

   private static e.o streetModel(int var0, int var1) {
      String var3 = streets;

      int var2 = switch (var3) {
         case "Classic" -> 0;
         case "Modern" -> 1;
         default -> unit(hash(Math.floorDiv(var0, 3), Math.floorDiv(var1, 3), 991L)) < 0.5F ? 0 : 1;
      };
      List var8 = e.family(var2);
      if (var8.isEmpty()) {
         return null;
      } else {
         long var9 = hash(Math.floorDiv(var0, 3), Math.floorDiv(var1, 3), 1997L);
         int var6 = (int)Math.floorMod(var9, (long)var8.size());
         int var7 = (int)Math.floorMod(var9 >>> 20, (long)var8.size());
         return unit(hash(var0, var1, 4242L)) < 0.65F ? (e.o)var8.get(var6) : (e.o)var8.get(var7);
      }
   }

   private static dev.uwuclient.qw.k streetAt(class_638 var0, n.k var1, e.o var2, int var3, int var4, long var5) {
      int var7 = var0.method_8624(class_2903.field_13203, var3, var4);
      if (var7 > var0.method_31607() + 1 && var7 < var0.method_31600() - 8) {
         class_2339 var8 = PROBE.method_10103(var3, var7 - 1, var4);
         class_2680 var9 = var0.method_8320(var8);
         if (!var9.method_26215()
            && var9.method_26227().method_15769()
            && !var9.method_26164(class_3481.field_15503)
            && !var9.method_31709()
            && var9.method_26216()
            && var9.method_26206(var0, var8, class_2350.field_11036)) {
            for (int var10 = 1; var10 <= 3; var10++) {
               if (var0.method_8320(PROBE.method_10103(var3, var7 - 1 - var10, var4)).method_26215()) {
                  return null;
               }
            }

            for (class_2350 var11 : class_2353.field_11062) {
               int var12 = var0.method_8624(class_2903.field_13203, var3 + var11.method_10148(), var4 + var11.method_10165());
               if (Math.abs(var12 - var7) > 1) {
                  return null;
               }
            }

            int var18 = (int)Math.ceil(var2.height()) + 1;

            for (int var19 = 0; var19 <= var18; var19++) {
               class_2339 var21 = PROBE.method_10103(var3, var7 + var19, var4);
               if (var19 <= 1 ? !open(var0, var21) : !air(var0, var21)) {
                  return null;
               }
            }

            byte var20 = 4;
            int var22 = (int)Math.floorMod(var5 >>> 13, 4L);

            for (int var13 = 0; var13 < var20; var13++) {
               int var14 = var22 + var13 & 3;
               float var15 = var14 * (float) (Math.PI / 2);
               if (headsFree(var0, var2, var3 + 0.5, var7, var4 + 0.5, var15)) {
                  float var16 = unit(hash(var3, var4, 77L));
                  return new dev.uwuclient.qw.k(0, var2, var3 + 0.5, var7, var4 + 0.5, var15, 0, 1.0F, var1.key, var16);
               }

               if (!var2.oneSided() && var13 >= 1) {
                  break;
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static boolean headsFree(class_638 var0, e.o var1, double var2, double var4, double var6, float var8) {
      float var9 = (float)Math.sin(var8);
      float var10 = (float)Math.cos(var8);

      for (e.j var12 : var1.heads) {
         double var13 = var2 + var12.x() * var10 + var12.z() * var9;
         double var15 = var6 - var12.x() * var9 + var12.z() * var10;
         double var17 = var4 + var12.y();
         int var19 = Math.max(1, (int)Math.ceil(Math.hypot(var13 - var2, var15 - var6) * 2.0));

         for (int var20 = 0; var20 <= var19; var20++) {
            double var21 = (double)var20 / var19;
            double var23 = var2 + (var13 - var2) * var21;
            double var25 = var6 + (var15 - var6) * var21;

            for (int var27 = -1; var27 <= 0; var27++) {
               if (!air(var0, PROBE2.method_10102(Math.floor(var23), Math.floor(var17) + var27, Math.floor(var25)))) {
                  return false;
               }
            }
         }

         if (!air(var0, PROBE2.method_10102(Math.floor(var13), Math.floor(var17) + 1.0, Math.floor(var15)))) {
            return false;
         }
      }

      return true;
   }

   private static n.y cave(class_638 var0, n.k var1) {
      int var2 = var1.cx * caveSpacing;
      int var3 = var1.cy * 8;
      int var4 = var1.cz * caveSpacing;
      if (loaded(var0, var2 - 1, var4 - 1)
         && loaded(var0, var2 + caveSpacing, var4 - 1)
         && loaded(var0, var2 - 1, var4 + caveSpacing)
         && loaded(var0, var2 + caveSpacing, var4 + caveSpacing)) {
         if (var3 + 8 > var0.method_31607() + 2 && var3 < var0.method_31600() - 2) {
            if (!anyAir(var0, var2, var3, var4)) {
               return n.y.NONE;
            } else {
               double var5 = var2 + caveSpacing / 2.0;
               double var7 = var3 + 4.0;
               double var9 = var4 + caveSpacing / 2.0;
               boolean var11 = unit(hash(var1.cx, var1.cy * 7L + var1.cz, 313L)) < 0.4F;
               dev.uwuclient.qw.k var12 = null;
               double var13 = Double.MAX_VALUE;
               dev.uwuclient.qw.k var15 = null;
               double var16 = Double.MAX_VALUE;
               class_2339 var18 = new class_2339();

               for (int var19 = var3; var19 < var3 + 8; var19++) {
                  for (int var20 = var4; var20 < var4 + caveSpacing; var20++) {
                     for (int var21 = var2; var21 < var2 + caveSpacing; var21++) {
                        var18.method_10103(var21, var19, var20);
                        if (air(var0, var18) && var0.method_8624(class_2903.field_13203, var21, var20) > var19 + 1) {
                           double var22 = unit(hash(var21, var19 * 31L + var20, 5150L)) * 1.5;
                           double var24 = (var21 + 0.5 - var5) * (var21 + 0.5 - var5)
                              + (var20 + 0.5 - var9) * (var20 + 0.5 - var9)
                              + (var19 + 0.5 - var7) * (var19 + 0.5 - var7) * 0.5
                              + var22;
                           dev.uwuclient.qw.k var26 = wallAt(var0, var1, var18);
                           if (var26 != null) {
                              double var27 = var24 + (var26.small() ? 6.0 : 0.0);
                              if (!var11 && var27 < var13) {
                                 var12 = var26;
                                 var13 = var27;
                              } else if (var11 && var27 < var16) {
                                 var15 = var26;
                                 var16 = var27;
                              }
                           }

                           dev.uwuclient.qw.k var30 = lanternAt(var0, var1, var18);
                           if (var30 != null) {
                              if (var11 && var24 < var13) {
                                 var12 = var30;
                                 var13 = var24;
                              } else if (!var11 && var24 + 3.0 < var16) {
                                 var15 = var30;
                                 var16 = var24 + 3.0;
                              }
                           }
                        }
                     }
                  }
               }

               dev.uwuclient.qw.k var29 = var12 != null ? var12 : var15;
               return var29 == null ? n.y.NONE : new n.y(var29);
            }
         } else {
            return n.y.NONE;
         }
      } else {
         return n.y.PENDING;
      }
   }

   private static boolean anyAir(class_638 var0, int var1, int var2, int var3) {
      int var4 = class_4076.method_18675(var1);
      int var5 = class_4076.method_18675(var1 + caveSpacing - 1);
      int var6 = class_4076.method_18675(var2);
      int var7 = class_4076.method_18675(var2 + 8 - 1);
      int var8 = class_4076.method_18675(var3);
      int var9 = class_4076.method_18675(var3 + caveSpacing - 1);

      for (int var10 = var4; var10 <= var5; var10++) {
         for (int var11 = var8; var11 <= var9; var11++) {
            class_2818 var12 = var0.method_2935().method_12126(var10, var11, false);
            if (var12 != null) {
               for (int var13 = var6; var13 <= var7; var13++) {
                  int var14 = var0.method_31603(var13);
                  if (var14 >= 0 && var14 < var12.method_12006().length) {
                     class_2826 var15 = var12.method_12006()[var14];
                     if (var15.method_38292() || var15.method_12265().method_19526(class_4971::method_26215)) {
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   private static dev.uwuclient.qw.k wallAt(class_638 var0, n.k var1, class_2338 var2) {
      if (solid(var0, PROBE.method_10103(var2.method_10263(), var2.method_10264() - 2, var2.method_10260()), class_2350.field_11036)
         && open(var0, PROBE.method_10103(var2.method_10263(), var2.method_10264() - 1, var2.method_10260()))) {
         long var3 = hash(var2.method_10263(), var2.method_10264() * 131L + var2.method_10260(), 909L);
         int var5 = (int)Math.floorMod(var3, 4L);

         for (int var6 = 0; var6 < 4; var6++) {
            class_2350 var7 = class_2350.method_10139(var5 + var6 & 3);
            class_2339 var8 = PROBE.method_10103(var2.method_10263() + var7.method_10148(), var2.method_10264(), var2.method_10260() + var7.method_10165());
            if (solid(var0, var8, var7.method_10153())
               && var0.method_8320(var8).method_26216()
               && var0.method_8320(
                     PROBE.method_10103(var2.method_10263() + var7.method_10148(), var2.method_10264() - 1, var2.method_10260() + var7.method_10165())
                  )
                  .method_26216()) {
               boolean var9 = air(var0, PROBE.method_10103(var2.method_10263(), var2.method_10264() + 1, var2.method_10260()));
               boolean var10 = air(
                     var0, PROBE.method_10103(var2.method_10263() - var7.method_10148(), var2.method_10264(), var2.method_10260() - var7.method_10165())
                  )
                  && air(
                     var0, PROBE.method_10103(var2.method_10263() - var7.method_10148(), var2.method_10264() - 1, var2.method_10260() - var7.method_10165())
                  );
               e.o var11;
               float var12;
               if (var9 && var10) {
                  var11 = wallModel(var3);
                  var12 = 1.0F;
               } else {
                  var11 = e.byName("wall box");
                  var12 = 0.72F;
               }

               if (var11 == null) {
                  return null;
               }

               double var13 = var2.method_10263() + 0.5 + var7.method_10148() * 0.5;
               double var15 = var2.method_10260() + 0.5 + var7.method_10165() * 0.5;
               double var17 = var2.method_10264() + (var12 < 1.0F ? 0.62 : 0.55);
               float var19 = (float)Math.atan2(-var7.method_10148(), -var7.method_10165());
               float var20 = unit(hash(var2.method_10263(), var2.method_10264(), var2.method_10260() * 3L + 1L));
               return new dev.uwuclient.qw.k(1, var11, var13, var17, var15, var19, 0, var12, var1.key, var20);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static e.o wallModel(long var0) {
      List var2 = e.family(2);
      return var2.isEmpty() ? null : (e.o)var2.get((int)Math.floorMod(var0 >>> 9, (long)var2.size()));
   }

   private static dev.uwuclient.qw.k lanternAt(class_638 var0, n.k var1, class_2338 var2) {
      if (!solid(var0, PROBE.method_10103(var2.method_10263(), var2.method_10264() + 1, var2.method_10260()), class_2350.field_11033)) {
         return null;
      } else {
         int var3 = 0;

         while (var3 < 12 && air(var0, PROBE.method_10103(var2.method_10263(), var2.method_10264() - var3 - 1, var2.method_10260()))) {
            var3++;
         }

         if (var3 < 2) {
            return null;
         } else {
            int var4 = 0;

            for (class_2350 var6 : class_2353.field_11062) {
               if (air(var0, PROBE.method_10103(var2.method_10263() + var6.method_10148(), var2.method_10264() - 1, var2.method_10260() + var6.method_10165()))
                  )
                {
                  var4++;
               }
            }

            if (var4 < 3) {
               return null;
            } else {
               e.o var8 = e.lantern();
               if (var8 == null) {
                  return null;
               } else {
                  int var9 = Math.max(0, Math.min(4, var3 - 4));
                  float var7 = unit(hash(var2.method_10263(), var2.method_10264(), var2.method_10260() * 5L + 3L));
                  return new dev.uwuclient.qw.k(
                     2,
                     var8,
                     var2.method_10263() + 0.5,
                     var2.method_10264() + 1.0,
                     var2.method_10260() + 0.5,
                     (float)(Math.floorMod(var2.method_10263() + var2.method_10260(), 4) * Math.PI / 8.0),
                     var9,
                     1.0F,
                     var1.key,
                     var7
                  );
               }
            }
         }
      }
   }

   private static final class k {
      final long key;
      final boolean street;
      final int cx;
      final int cy;
      final int cz;
      dev.uwuclient.qw.k lamp;
      boolean known;

      k(long var1, boolean var3, int var4, int var5, int var6) {
         this.key = var1;
         this.street = var3;
         this.cx = var4;
         this.cy = var5;
         this.cz = var6;
      }
   }

   private record y(dev.uwuclient.qw.k lamp) {
      static final n.y PENDING = new n.y(null);
      static final n.y NONE = new n.y(null);
   }
}
