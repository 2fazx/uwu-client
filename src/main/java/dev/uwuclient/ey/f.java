package dev.uwuclient.ey;

import dev.uwuclient.qo;
import dev.uwuclient.mixin.M1643;
import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_1530;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2397;
import net.minecraft.class_2404;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2841;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_4076;
import net.minecraft.class_746;
import net.minecraft.class_7522;
import net.minecraft.class_9691;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class f {
   private static final double FRONT = 0.45;
   private static final double REACH_SIDE = 0.75;
   private static final double REACH_UP = 0.6;
   private static final double LENS_ROUND = 0.9;
   private static final double LENS_DEPTH = 1.6;
   private static final int SOLID_COST = 4;
   private static final double TREE_REACH = 12.0;
   private static final int TREE_LOGS = 320;
   private static final int TREE_LEAVES = 1600;
   private static boolean active;
   private static class_1937 level;
   private static final LongOpenHashSet cleared = new LongOpenHashSet();
   private static volatile f.p snapshot = f.p.EMPTY;
   private static f.c sight;

   private f() {
   }

   static void begin(class_1937 var0) {
      if (!active || level != var0) {
         end();
         active = true;
         level = var0;
      }
   }

   static void end() {
      if (active) {
         active = false;
         sight = null;
         LongArrayList var0 = new LongArrayList(cleared);
         cleared.clear();
         boolean var1 = level == class_310.method_1551().field_1687;
         level = null;
         snapshot = f.p.EMPTY;
         if (var1) {
            dirty(var0);
         }
      }
   }

   public static boolean active() {
      return active;
   }

   public static String describe() {
      return String.format(Locale.ROOT, "clearing %s, %d blocks cleared, %d sections", active, cleared.size(), snapshot.sections.size());
   }

   static void clearFor(class_1937 var0, class_1297 var1, float var2, List<f.j> var3) {
      if (active && var0 == level) {
         LongArrayList var4 = new LongArrayList();

         for (f.j var6 : var3) {
            f.c var7 = f.c.of(var6, var1, var2);
            if (var7 != null) {
               collect(var0, var7, var1.method_23318(), cleared, var4, null);
            }
         }

         wholeTrees(var0, var1, var1.method_23318(), var4);
         if (!var4.isEmpty()) {
            publish(var0);
            dirty(var4);
         }
      }
   }

   static int cost(class_1937 var0, class_1297 var1, float var2, f.j var3) {
      f.c var4 = f.c.of(var3, var1, var2);
      if (var4 == null) {
         return 0;
      } else {
         int[] var5 = new int[]{0};
         collect(var0, var4, var1.method_23318(), new LongOpenHashSet(), new LongArrayList(), var5);
         return var5[0];
      }
   }

   static void frame(f.j var0, class_1297 var1, float var2) {
      sight = active && var0 != null ? f.c.of(var0, var1, var2) : null;
   }

   private static void collect(class_1937 var0, f.c var1, double var2, LongOpenHashSet var4, LongArrayList var5, int[] var6) {
      class_2339 var7 = new class_2339();
      int var8 = class_3532.method_15357(Math.min(var1.camera.field_1352 - 1.6, var1.box.field_1323));
      int var9 = class_3532.method_15357(Math.max(var1.camera.field_1352 + 1.6, var1.box.field_1320));
      int var10 = class_3532.method_15357(Math.min(var1.camera.field_1351 - 1.6, var1.box.field_1322));
      int var11 = class_3532.method_15357(Math.max(var1.camera.field_1351 + 1.6, var1.box.field_1325));
      int var12 = class_3532.method_15357(Math.min(var1.camera.field_1350 - 1.6, var1.box.field_1321));
      int var13 = class_3532.method_15357(Math.max(var1.camera.field_1350 + 1.6, var1.box.field_1324));
      if ((long)(var9 - var8 + 1) * (var11 - var10 + 1) * (var13 - var12 + 1) <= 40000L) {
         for (int var14 = var8; var14 <= var9; var14++) {
            for (int var15 = var10; var15 <= var11; var15++) {
               for (int var16 = var12; var16 <= var13; var16++) {
                  long var17 = class_2338.method_10064(var14, var15, var16);
                  if (!var4.contains(var17) && var1.cellInWay(var14, var15, var16)) {
                     var7.method_10103(var14, var15, var16);
                     take(var0, var7, var17, var2, var4, var5, var6);
                  }
               }
            }
         }

         for (class_243 var21 : var1.targets()) {
            class_243 var22 = var21.method_1020(var1.camera);
            double var23 = var22.method_1026(var1.f);
            if (!(var23 <= 0.05)) {
               class_243 var19 = var1.camera.method_1019(var22.method_1021(Math.min(1.0, var1.limit / var23)));
               class_1922.method_17744(var1.camera, var19, var0, (var6x, var7x) -> {
                  long var8x = var7x.method_10063();
                  if (!var4.contains(var8x)) {
                     take(var0, var7x, var8x, var2, var4, var5, var6);
                  }

                  return null;
               }, var0x -> null);
            }
         }
      }
   }

   private static void take(class_1937 var0, class_2338 var1, long var2, double var4, LongOpenHashSet var6, LongArrayList var7, int[] var8) {
      class_2680 var9 = var0.method_8320(var1);
      if (clearable(var0, var1, var9, var4)) {
         var6.add(var2);
         var7.add(var2);
         if (var8 != null) {
            var8[0] += var9.method_26216() ? 4 : 1;
         }
      }
   }

   private static void wholeTrees(class_1937 var0, class_1297 var1, double var2, LongArrayList var4) {
      LongOpenHashSet var5 = new LongOpenHashSet();
      int var6 = var4.size();
      class_2339 var7 = new class_2339();

      for (int var8 = 0; var8 < var6; var8++) {
         long var9 = var4.getLong(var8);
         if (!var5.contains(var9) && var0.method_8320(var7.method_16363(var9)).method_26164(class_3481.field_15475)) {
            tree(var0, var1, var2, var9, var5, var4);
         }
      }
   }

   private static void tree(class_1937 var0, class_1297 var1, double var2, long var4, LongOpenHashSet var6, LongArrayList var7) {
      double var8 = var1.method_23317();
      double var10 = var1.method_23321();
      class_2339 var12 = new class_2339();
      LongArrayList var13 = new LongArrayList();
      LongArrayList var14 = new LongArrayList();
      var14.add(var4);
      var6.add(var4);

      for (int var15 = 0; var15 < var14.size() && var13.size() < 320; var15++) {
         long var16 = var14.getLong(var15);
         var13.add(var16);
         int var18 = class_2338.method_10061(var16);
         int var19 = class_2338.method_10071(var16);
         int var20 = class_2338.method_10083(var16);

         for (int var21 = -1; var21 <= 1; var21++) {
            for (int var22 = -1; var22 <= 1; var22++) {
               for (int var23 = -1; var23 <= 1; var23++) {
                  long var24 = class_2338.method_10064(var18 + var21, var19 + var22, var20 + var23);
                  if (!var6.contains(var24)
                     && !(Math.abs(var18 + var21 + 0.5 - var8) > 12.0)
                     && !(Math.abs(var20 + var23 + 0.5 - var10) > 12.0)
                     && var0.method_8320(var12.method_16363(var24)).method_26164(class_3481.field_15475)) {
                     var6.add(var24);
                     var14.add(var24);
                  }
               }
            }
         }
      }

      LongOpenHashSet var30 = new LongOpenHashSet(var13);
      LongArrayList var31 = new LongArrayList(var13);
      LongArrayList var17 = new LongArrayList();

      for (int var32 = 1; var32 <= 6 && !var31.isEmpty() && var17.size() < 1600; var32++) {
         LongArrayList var34 = new LongArrayList();

         for (int var36 = 0; var36 < var31.size(); var36++) {
            long var38 = var31.getLong(var36);

            for (class_2350 var26 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
               long var27 = class_2338.method_10060(var38, var26);
               if (!var30.contains(var27)
                  && !(Math.abs(class_2338.method_10061(var27) + 0.5 - var8) > 14.0)
                  && !(Math.abs(class_2338.method_10083(var27) + 0.5 - var10) > 14.0)) {
                  var30.add(var27);
                  class_2680 var29 = var0.method_8320(var12.method_16363(var27));
                  if (var29.method_26164(class_3481.field_15503)
                     && var29.method_28498(class_2397.field_11199)
                     && var29.method_28498(class_2397.field_11200)
                     && !(Boolean)var29.method_11654(class_2397.field_11200)
                     && (Integer)var29.method_11654(class_2397.field_11199) >= var32) {
                     var17.add(var27);
                     var34.add(var27);
                  }
               }
            }
         }

         var31 = var34;
      }

      if (!var17.isEmpty()) {
         for (LongArrayList var35 : List.of(var13, var17)) {
            for (int var37 = 0; var37 < var35.size(); var37++) {
               long var39 = var35.getLong(var37);
               if (!cleared.contains(var39) && clearable(var0, var12.method_16363(var39), var0.method_8320(var12), var2)) {
                  cleared.add(var39);
                  var7.add(var39);
               }
            }
         }
      }
   }

   private static boolean clearable(class_1937 var0, class_2338 var1, class_2680 var2, double var3) {
      if (!var2.method_26215() && !(var2.method_26204() instanceof class_2404)) {
         class_265 var5 = var2.method_26218(var0, var1);
         double var6 = var1.method_10264() + (var5.method_1110() ? 1.0 : var5.method_1105(class_2351.field_11052));
         return var6 > var3 + 0.05;
      } else {
         return false;
      }
   }

   private static void publish(class_1937 var0) {
      Long2IntOpenHashMap var1 = openLight(var0, cleared);
      Long2ObjectOpenHashMap var2 = new Long2ObjectOpenHashMap();
      class_2339 var3 = new class_2339();
      LongIterator var4 = cleared.iterator();

      while (var4.hasNext()) {
         long var5 = (Long)var4.next();
         var3.method_16363(var5);
         class_2680 var7 = var0.method_8320(var3);
         class_2680 var8 = var7.method_26227().method_15769() ? class_2246.field_10124.method_9564() : var7.method_26227().method_15759();
         long var9 = class_4076.method_18685(
            class_4076.method_18675(var3.method_10263()), class_4076.method_18675(var3.method_10264()), class_4076.method_18675(var3.method_10260())
         );
         ((List)var2.computeIfAbsent(var9, var0x -> new ArrayList())).add(new f.z(var5, var8, var1.get(var5)));
      }

      Long2ObjectOpenHashMap var11 = new Long2ObjectOpenHashMap(var2.size());
      ObjectIterator var12 = var2.long2ObjectEntrySet().iterator();

      while (var12.hasNext()) {
         Entry var6 = (Entry)var12.next();
         var11.put(var6.getLongKey(), ((List)var6.getValue()).toArray(new f.z[0]));
      }

      snapshot = new f.p(var11, var1, new LongOpenHashSet(cleared));
   }

   private static Long2IntOpenHashMap openLight(class_1937 var0, LongOpenHashSet var1) {
      Long2IntOpenHashMap var2 = new Long2IntOpenHashMap();
      Long2IntOpenHashMap var3 = new Long2IntOpenHashMap();
      class_2339 var4 = new class_2339();
      class_2339 var5 = new class_2339();
      LongIterator var6 = var1.iterator();

      while (var6.hasNext()) {
         long var7 = (Long)var6.next();
         var4.method_16363(var7);
         int var9 = 0;
         int var10 = 0;

         for (class_2350 var14 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            var5.method_25505(var4, var14);
            if (!var1.contains(var5.method_10063())) {
               int var15 = var0.method_8314(class_1944.field_9284, var5);
               int var16 = var0.method_8314(class_1944.field_9282, var5);
               var9 = Math.max(var9, var14 == class_2350.field_11036 && var15 == 15 ? 15 : var15 - 1);
               var10 = Math.max(var10, var16 - 1);
            }
         }

         var2.put(var7, var9);
         var3.put(var7, var10);
      }

      for (int var21 = 0; var21 < 6; var21++) {
         boolean var23 = false;
         LongIterator var8 = var1.iterator();

         while (var8.hasNext()) {
            long var26 = (Long)var8.next();
            var4.method_16363(var26);
            int var27 = var2.get(var26);
            int var28 = var3.get(var26);

            for (class_2350 var32 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
               long var17 = class_2338.method_10060(var26, var32);
               if (var1.contains(var17)) {
                  int var19 = var2.get(var17);
                  int var20 = var3.get(var17);
                  var27 = Math.max(var27, var32 == class_2350.field_11036 && var19 == 15 ? 15 : var19 - 1);
                  var28 = Math.max(var28, var20 - 1);
               }
            }

            if (var27 != var2.get(var26) || var28 != var3.get(var26)) {
               var2.put(var26, var27);
               var3.put(var26, var28);
               var23 = true;
            }
         }

         if (!var23) {
            break;
         }
      }

      Long2IntOpenHashMap var22 = new Long2IntOpenHashMap(var1.size());
      var22.defaultReturnValue(-1);
      LongIterator var24 = var1.iterator();

      while (var24.hasNext()) {
         long var25 = (Long)var24.next();
         var22.put(var25, class_3532.method_15340(var2.get(var25), 0, 15) << 4 | class_3532.method_15340(var3.get(var25), 0, 15));
      }

      return var22;
   }

   private static void dirty(LongArrayList var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1769 instanceof M1643 var2) {
         LongOpenHashSet var14 = new LongOpenHashSet();

         for (int var4 = 0; var4 < var0.size(); var4++) {
            long var5 = var0.getLong(var4);
            int var7 = class_2338.method_10061(var5);
            int var8 = class_2338.method_10071(var5);
            int var9 = class_2338.method_10083(var5);

            for (int var10 = -1; var10 <= 1; var10++) {
               for (int var11 = -1; var11 <= 1; var11++) {
                  for (int var12 = -1; var12 <= 1; var12++) {
                     var14.add(
                        class_4076.method_18685(
                           class_4076.method_18675(var7 + var10), class_4076.method_18675(var8 + var11), class_4076.method_18675(var9 + var12)
                        )
                     );
                  }
               }
            }
         }

         try {
            LongIterator var15 = var14.iterator();

            while (var15.hasNext()) {
               long var16 = (Long)var15.next();
               var2.uwuclient$setBlockDirty(
                  new class_2338(class_4076.method_18686(var16) * 16 + 8, class_4076.method_18689(var16) * 16 + 8, class_4076.method_18690(var16) * 16 + 8),
                  false
               );
            }
         } catch (RuntimeException var13) {
            qo.LOGGER.debug("Closet clearing could not mesh the terrain again", var13);
         }
      }
   }

   public static void hideIn(class_7522<class_2680> var0, int var1, int var2, int var3) {
      f.p var4 = snapshot;
      if (!var4.sections.isEmpty() && var0 instanceof class_2841 var5) {
         f.z[] var6 = (f.z[])var4.sections.get(class_4076.method_18685(var1, var2, var3));
         if (var6 != null) {
            for (f.z var10 : var6) {
               var5.method_16678(
                  class_2338.method_10061(var10.pos) & 15, class_2338.method_10071(var10.pos) & 15, class_2338.method_10083(var10.pos) & 15, var10.instead
               );
            }
         }
      }
   }

   public static f.k lightIn(int var0, int var1, int var2) {
      f.p var3 = snapshot;
      if (var3.sections.isEmpty()) {
         return null;
      } else {
         for (int var4 = 0; var4 < 3; var4++) {
            for (int var5 = 0; var5 < 3; var5++) {
               for (int var6 = 0; var6 < 3; var6++) {
                  if (var3.sections.containsKey(class_4076.method_18685(var0 + var4, var1 + var5, var2 + var6))) {
                     return new f.k(var3.light);
                  }
               }
            }
         }

         return null;
      }
   }

   public static void lightIn(class_2804[] var0, int var1, int var2, int var3) {
      f.p var4 = snapshot;
      if (!var4.sections.isEmpty()) {
         f.z[] var5 = (f.z[])var4.sections.get(class_4076.method_18685(var1, var2, var3));
         if (var5 != null) {
            boolean[] var6 = new boolean[var0.length];

            for (f.z var10 : var5) {
               int var11 = class_2338.method_10061(var10.pos) & 15;
               int var12 = class_2338.method_10071(var10.pos) & 15;
               int var13 = class_2338.method_10083(var10.pos) & 15;

               for (int var14 = 0; var14 < var0.length && var14 < 2; var14++) {
                  class_2804 var15 = var0[var14];
                  int var16 = var14 == class_1944.field_9284.ordinal() ? var10.light >> 4 & 15 : var10.light & 15;
                  if (var15 != null && var10.light >= 0 && var15.method_12139(var11, var12, var13) != var16) {
                     if (!var6[var14]) {
                        var15 = var15.method_12144();
                        var0[var14] = var15;
                        var6[var14] = true;
                     }

                     var15.method_12145(var11, var12, var13, var16);
                  }
               }
            }
         }
      }
   }

   public static boolean hidden(class_2338 var0) {
      f.p var1 = snapshot;
      return !var1.positions.isEmpty() && var1.positions.contains(var0.method_10063());
   }

   public static boolean hides(class_1297 var0) {
      if (!active) {
         return false;
      } else {
         class_746 var1 = class_310.method_1551().field_1724;
         if (var0 != var1 && (var1 == null || var0 != var1.method_5854() && var0.method_5854() != var1)) {
            if (var0 instanceof class_9691 var2) {
               class_2338 var3 = var2.method_59940();
               if (hidden(var3) || var2 instanceof class_1530 var4 && hidden(var3.method_10093(var4.method_5735().method_10153()))) {
                  return true;
               }
            }

            f.c var8 = sight;
            if (var8 == null) {
               return false;
            } else {
               class_238 var9 = var0.method_5829();
               double var10 = (var9.field_1323 + var9.field_1320) / 2.0;
               double var6 = (var9.field_1321 + var9.field_1324) / 2.0;
               return var8.inWay(var10, (var9.field_1322 + var9.field_1325) / 2.0, var6)
                  || var8.inWay(var10, var9.field_1325, var6)
                  || var8.inWay(var10, var9.field_1322 + 0.1, var6)
                  || var8.inWay(var9.field_1323, (var9.field_1322 + var9.field_1325) / 2.0, var9.field_1321)
                  || var8.inWay(var9.field_1320, (var9.field_1322 + var9.field_1325) / 2.0, var9.field_1324)
                  || var8.inWay(var9.field_1323, (var9.field_1322 + var9.field_1325) / 2.0, var9.field_1324)
                  || var8.inWay(var9.field_1320, (var9.field_1322 + var9.field_1325) / 2.0, var9.field_1321);
            }
         } else {
            return false;
         }
      }
   }

   static class_3959 clip(class_243 var0, class_243 var1, class_1297 var2) {
      return active && !cleared.isEmpty() ? new class_3959(var0, var1, class_3960.field_23142, class_242.field_1348, var2) {
         public class_265 method_17748(class_2680 var1, class_1922 var2x, class_2338 var3) {
            return f.cleared.contains(var3.method_10063()) ? class_259.method_1073() : super.method_17748(var1, var2x, var3);
         }
      } : new class_3959(var0, var1, class_3960.field_23142, class_242.field_1348, var2);
   }

   private static final class c {
      final class_243 camera;
      final class_238 box;
      final class_243 f;
      final class_243 r;
      final class_243 u;
      final double minX;
      final double maxX;
      final double minY;
      final double maxY;
      final double limit;
      final class_243 look;
      final class_243 lookRight;
      final class_243 lookUp;
      final double tanH;
      final double tanV;
      final class_243 pivot;
      final double feet;
      final double top;
      final double half;

      private c(f.j var1, class_238 var2, class_243 var3, double var4, class_243 var6, class_243 var7, class_243 var8, double[] var9) {
         this.camera = var1.camera();
         this.box = var2;
         this.pivot = var3;
         this.limit = var4;
         this.f = var6;
         this.r = var7;
         this.u = var8;
         this.minX = var9[0];
         this.maxX = var9[1];
         this.minY = var9[2];
         this.maxY = var9[3];
         this.look = var1.look().method_1029();
         class_243 var10 = this.look.method_1036(new class_243(0.0, 1.0, 0.0));
         this.lookRight = var10.method_1027() < 1.0E-6 ? var7 : var10.method_1029();
         this.lookUp = this.lookRight.method_1036(this.look);
         this.tanH = var1.tanH() * 1.1;
         this.tanV = var1.tanV() * 1.1;
         this.feet = var2.field_1322;
         this.top = var2.field_1325;
         this.half = (var2.field_1320 - var2.field_1323) / 2.0;
      }

      static f.c of(f.j var0, class_1297 var1, float var2) {
         double var3 = class_3532.method_15350(var2 / 1.8, 0.05, 4.0);
         class_238 var5 = var1.method_5829();
         double var6 = (var5.field_1323 + var5.field_1320) / 2.0;
         double var8 = (var5.field_1321 + var5.field_1324) / 2.0;
         double var10 = var5.field_1322;
         double var12 = Math.max(0.3 * var3, (var5.field_1320 - var5.field_1323) / 2.0) + 0.75 * var3;
         class_238 var14 = new class_238(var6 - var12, var10, var8 - var12, var6 + var12, var10 + var2 + 0.6 * var3, var8 + var12);
         class_243 var15 = new class_243(var6, var10 + var2 * 0.53, var8);
         class_243 var16 = var0.camera();
         class_243 var17 = var15.method_1020(var16);
         double var18 = var17.method_1033();
         if (var18 < 0.3 * var3 + 0.2) {
            return null;
         } else {
            class_243 var20 = var17.method_1021(1.0 / var18);
            class_243 var21 = var20.method_1036(new class_243(0.0, 1.0, 0.0));
            var21 = var21.method_1027() < 1.0E-6 ? new class_243(1.0, 0.0, 0.0) : var21.method_1029();
            class_243 var22 = var21.method_1036(var20);
            double[] var23 = new double[]{Double.MAX_VALUE, -Double.MAX_VALUE, Double.MAX_VALUE, -Double.MAX_VALUE};

            for (int var24 = 0; var24 < 8; var24++) {
               class_243 var25 = new class_243(
                     (var24 & 1) == 0 ? var14.field_1323 : var14.field_1320,
                     (var24 & 2) == 0 ? var14.field_1322 : var14.field_1325,
                     (var24 & 4) == 0 ? var14.field_1321 : var14.field_1324
                  )
                  .method_1020(var16);
               double var26 = Math.max(0.05, var25.method_1026(var20));
               double var28 = var25.method_1026(var21) / var26;
               double var30 = var25.method_1026(var22) / var26;
               var23[0] = Math.min(var23[0], var28);
               var23[1] = Math.max(var23[1], var28);
               var23[2] = Math.min(var23[2], var30);
               var23[3] = Math.max(var23[3], var30);
            }

            return new f.c(var0, var14, var15, var18 - 0.45 * var3, var20, var21, var22, var23);
         }
      }

      boolean inWay(double var1, double var3, double var5) {
         double var7 = var1 - this.camera.field_1352;
         double var9 = var3 - this.camera.field_1351;
         double var11 = var5 - this.camera.field_1350;
         if (var7 * var7 + var9 * var9 + var11 * var11 < 0.81) {
            return true;
         } else {
            double var13 = var7 * this.look.field_1352 + var9 * this.look.field_1351 + var11 * this.look.field_1350;
            if (var13 > 0.0 && var13 < 1.6) {
               double var15 = (var7 * this.lookRight.field_1352 + var9 * this.lookRight.field_1351 + var11 * this.lookRight.field_1350) / var13;
               double var17 = (var7 * this.lookUp.field_1352 + var9 * this.lookUp.field_1351 + var11 * this.lookUp.field_1350) / var13;
               if (Math.abs(var15) <= this.tanH && Math.abs(var17) <= this.tanV) {
                  return true;
               }
            }

            double var21 = var7 * this.f.field_1352 + var9 * this.f.field_1351 + var11 * this.f.field_1350;
            if (!(var21 <= 0.02) && !(var21 >= this.limit)) {
               double var22 = (var7 * this.r.field_1352 + var9 * this.r.field_1351 + var11 * this.r.field_1350) / var21;
               double var19 = (var7 * this.u.field_1352 + var9 * this.u.field_1351 + var11 * this.u.field_1350) / var21;
               return var22 >= this.minX && var22 <= this.maxX && var19 >= this.minY && var19 <= this.maxY;
            } else {
               return false;
            }
         }
      }

      boolean cellInWay(int var1, int var2, int var3) {
         for (int var4 = 0; var4 < 8; var4++) {
            if (this.inWay(var1 + (var4 & 1), var2 + (var4 >> 1 & 1), var3 + (var4 >> 2 & 1))) {
               return true;
            }
         }

         return this.inWay(var1 + 0.5, var2 + 0.5, var3 + 0.5)
            || this.inWay(var1, var2 + 0.5, var3 + 0.5)
            || this.inWay(var1 + 1, var2 + 0.5, var3 + 0.5)
            || this.inWay(var1 + 0.5, var2, var3 + 0.5)
            || this.inWay(var1 + 0.5, var2 + 1, var3 + 0.5)
            || this.inWay(var1 + 0.5, var2 + 0.5, var3)
            || this.inWay(var1 + 0.5, var2 + 0.5, var3 + 1);
      }

      List<class_243> targets() {
         ArrayList var1 = new ArrayList(35);

         for (int var2 = 0; var2 < 5; var2++) {
            double var3 = (var2 / 4.0 * 2.0 - 1.0) * this.half;

            for (int var5 = 0; var5 < 7; var5++) {
               double var6 = class_3532.method_16436(var5 / 6.0, this.feet + 0.05, this.top);
               var1.add(new class_243(this.pivot.field_1352 + this.r.field_1352 * var3, var6, this.pivot.field_1350 + this.r.field_1350 * var3));
            }
         }

         return var1;
      }
   }

   record j(class_243 camera, class_243 look, double tanH, double tanV) {
   }

   public static final class k {
      private final Long2IntOpenHashMap light;

      private k(Long2IntOpenHashMap var1) {
         this.light = var1;
      }

      public int at(class_1944 var1, class_2338 var2) {
         int var3 = this.light.get(var2.method_10063());
         return var3 < 0 ? -1 : (var1 == class_1944.field_9284 ? var3 >> 4 & 15 : var3 & 15);
      }
   }

   private record p(Long2ObjectOpenHashMap<f.z[]> sections, Long2IntOpenHashMap light, LongOpenHashSet positions) {
      static final f.p EMPTY = new f.p(new Long2ObjectOpenHashMap(), new Long2IntOpenHashMap(), new LongOpenHashSet());
   }

   private record z(long pos, class_2680 instead, int light) {
   }
}
