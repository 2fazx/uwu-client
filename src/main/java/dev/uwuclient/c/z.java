package dev.uwuclient.c;

import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayFIFOQueue;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;

final class z {
   private static final int MAX_BLOCKS = 6000;
   private static final float REBUILD = 0.2F;
   private static final Long2ObjectOpenHashMap<r> MARKS = new Long2ObjectOpenHashMap();
   private static final q LOOK = new q();
   private static final List<r> DRAW = new ArrayList<>();
   private static List<z.l> veins = List.of();
   private static Long2LongOpenHashMap keyOf = new Long2LongOpenHashMap();
   private static int builtVersion = -1;
   private static int builtGeneration = -1;
   private static boolean builtVeins;
   private static String builtColours = "";
   private static float sinceBuild;
   private static class_638 lastLevel;

   private z() {
   }

   static boolean active() {
      return dev.uwuclient.eb.y.BLOCK_ESP.enabled() || !MARKS.isEmpty();
   }

   static void collect(s var0, x var1, class_310 var2) {
      dev.uwuclient.c.l var3 = dev.uwuclient.eb.y.BLOCK_ESP;
      if (var2.field_1687 != lastLevel) {
         lastLevel = var2.field_1687;
         MARKS.clear();
         veins = List.of();
         builtVersion = -1;
      }

      boolean var4 = var3.enabled();
      float var5 = var3.range.floatValue();
      sinceBuild = sinceBuild + var1.dt;
      String var6 = var3.colours.get() + var3.color.argb();
      if (var4
         && var2.field_1687 != null
         && (c.version() != builtVersion || builtGeneration != var3.blocks.generation() || builtVeins != var3.veins.enabled() || !var6.equals(builtColours))
         && sinceBuild >= 0.2F) {
         build(var2.field_1687, var3, var1, var5);
         builtColours = var6;
         sinceBuild = 0.0F;
      }

      ObjectIterator var7 = MARKS.values().iterator();

      while (var7.hasNext()) {
         r var8 = (r)var7.next();
         var8.present = false;
      }

      if (var4) {
         for (z.l var21 : veins) {
            double var9 = var21.tx - var1.camX;
            double var11 = var21.ty - var1.camY;
            double var13 = var21.tz - var1.camZ;
            double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
            if (!(var15 > var5)) {
               r var17 = (r)MARKS.get(var21.key);
               if (var17 == null) {
                  var17 = new r();
                  MARKS.put(var21.key, var17);
               }

               var17.box(var21.minX, var21.minY, var21.minZ, var21.maxX, var21.maxY, var21.maxZ);
               var17.tx = var21.tx;
               var17.ty = var21.ty;
               var17.tz = var21.tz;
               var17.color = var21.color;
               var17.data = var21;
               var17.present = true;
            }
         }
      }

      DRAW.clear();
      var7 = MARKS.values().iterator();

      while (var7.hasNext()) {
         r var22 = (r)var7.next();
         var22.step(var1.dt);
         if (var22.present) {
            double var24 = var22.tx - var1.camX;
            double var26 = var22.ty - var1.camY;
            double var28 = var22.tz - var1.camZ;
            var22.distance = Math.sqrt(var24 * var24 + var26 * var26 + var28 * var28);
            DRAW.add(var22);
         }
      }

      MARKS.values().removeIf(r::gone);
      if (!DRAW.isEmpty()) {
         LOOK.boxes(var3);
         DRAW.sort(Comparator.comparingDouble(var0x -> var0x.distance));

         for (int var20 = 0; var20 < DRAW.size(); var20++) {
            r var23 = DRAW.get(var20);
            float var25 = 1.0F - o.smoothstep(var5 * 0.85F, var5, (float)var23.distance);
            if (!(var25 <= 0.001F)) {
               int var10 = dev.uwuclient.er.v.withAlpha(var23.color, var25);
               z.l var27 = (z.l)var23.data;
               if (var20 < 4096) {
                  if (var27 != null && var27.outline) {
                     o.filledVein(
                        var0,
                        var1,
                        LOOK,
                        var27.faces.elements(),
                        var27.faces.size() / 12,
                        var27.sides.elements(),
                        var27.edges.elements(),
                        var27.edges.size() / 6,
                        var10,
                        var23.flash
                     );
                  } else {
                     o.filled(var0, var1, LOOK, var23.minX, var23.minY, var23.minZ, var23.maxX, var23.maxY, var23.maxZ, var10, var23.flash);
                  }
               }

               if (LOOK.tracers) {
                  o.tracer(var0, var1, LOOK, var23.tx, var23.ty, var23.tz, var10, 1.0F);
               }
            }
         }
      }
   }

   private static void build(class_638 var0, dev.uwuclient.c.l var1, x var2, float var3) {
      builtVersion = c.version();
      builtGeneration = var1.blocks.generation();
      builtVeins = var1.veins.enabled();
      double var4 = var3 + 8.0;
      LongArrayList var6 = new LongArrayList();
      DoubleArrayList var7 = new DoubleArrayList();
      Long2ObjectOpenHashMap var8 = new Long2ObjectOpenHashMap();
      ObjectIterator var9 = c.found().long2ObjectEntrySet().iterator();

      while (var9.hasNext()) {
         Entry var10 = (Entry)var9.next();
         ObjectIterator var11 = ((Long2ObjectOpenHashMap)var10.getValue()).long2ObjectEntrySet().iterator();

         while (var11.hasNext()) {
            Entry var12 = (Entry)var11.next();
            long var13 = var12.getLongKey();
            double var15 = class_2338.method_10061(var13) + 0.5 - var2.camX;
            double var17 = class_2338.method_10071(var13) + 0.5 - var2.camY;
            double var19 = class_2338.method_10083(var13) + 0.5 - var2.camZ;
            double var21 = var15 * var15 + var17 * var17 + var19 * var19;
            if (var21 <= var4 * var4) {
               var6.add(var13);
               var7.add(var21);
               var8.put(var13, (class_2248)var12.getValue());
            }
         }
      }

      if (var6.size() > 6000) {
         Integer[] var31 = new Integer[var6.size()];

         for (int var33 = 0; var33 < var31.length; var33++) {
            var31[var33] = var33;
         }

         Arrays.sort(var31, (var1x, var2x) -> Double.compare(var7.getDouble(var1x), var7.getDouble(var2x)));
         LongArrayList var34 = new LongArrayList(6000);

         for (int var36 = 0; var36 < 6000; var36++) {
            var34.add(var6.getLong(var31[var36]));
         }

         var8.keySet().retainAll(new LongOpenHashSet(var34));
         var6 = var34;
      }

      Long2IntOpenHashMap var32 = new Long2IntOpenHashMap();
      LongOpenHashSet var35 = new LongOpenHashSet();
      class_2339 var37 = new class_2339();

      for (int var38 = 0; var38 < var6.size(); var38++) {
         long var40 = var6.getLong(var38);
         class_2248 var42 = (class_2248)var8.get(var40);
         int var16 = var1.blocks.customColor(class_7923.field_41175.method_10221(var42).toString());
         int var45 = n.of(var1.colours, var1.color, var16 == -1 ? hs.color(var42) : var16 & 16777215, class_7923.field_41175.method_10206(var42));
         var32.put(var40, var45);
         class_2680 var18 = var0.method_8320(var37.method_16363(var40));
         if (class_2248.method_9614(var18.method_26218(var0, var37))) {
            var35.add(var40);
         }
      }

      boolean var39 = var1.veins.enabled();
      Long2LongOpenHashMap var41 = keyOf;
      Long2LongOpenHashMap var14 = new Long2LongOpenHashMap();
      LongOpenHashSet var43 = new LongOpenHashSet();
      LongOpenHashSet var44 = new LongOpenHashSet();
      ArrayList var46 = new ArrayList();
      LongArrayFIFOQueue var47 = new LongArrayFIFOQueue();

      for (int var48 = 0; var48 < var6.size(); var48++) {
         long var20 = var6.getLong(var48);
         if (var44.add(var20)) {
            z.l var22 = new z.l();
            var22.color = var32.get(var20);
            var22.blocks.add(var20);
            if (var39 && var35.contains(var20)) {
               var47.enqueue(var20);

               while (!var47.isEmpty()) {
                  long var23 = var47.dequeueLong();

                  for (class_2350 var28 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
                     long var29 = class_2338.method_10060(var23, var28);
                     if (var35.contains(var29) && !var44.contains(var29) && var32.get(var29) == var22.color) {
                        var44.add(var29);
                        var22.blocks.add(var29);
                        var47.enqueue(var29);
                     }
                  }
               }
            }

            finish(var0, var22, var35.contains(var20));
            long var49 = Long.MIN_VALUE;

            for (int var50 = 0; var50 < var22.blocks.size() && var49 == Long.MIN_VALUE; var50++) {
               long var52 = var41.getOrDefault(var22.blocks.getLong(var50), Long.MIN_VALUE);
               if (var52 != Long.MIN_VALUE && var43.add(var52)) {
                  var49 = var52;
               }
            }

            if (var49 == Long.MIN_VALUE) {
               var49 = var22.blocks.getLong(0);
               var43.add(var49);
            }

            var22.key = var49;

            for (int var51 = 0; var51 < var22.blocks.size(); var51++) {
               var14.put(var22.blocks.getLong(var51), var49);
            }

            var46.add(var22);
         }
      }

      keyOf = var14;
      veins = var46;
   }

   private static void finish(class_638 var0, z.l var1, boolean var2) {
      var1.minX = var1.minY = var1.minZ = Double.MAX_VALUE;
      var1.maxX = var1.maxY = var1.maxZ = -Double.MAX_VALUE;
      double var3 = 0.0;
      double var5 = 0.0;
      double var7 = 0.0;

      for (int var9 = 0; var9 < var1.blocks.size(); var9++) {
         long var10 = var1.blocks.getLong(var9);
         int var12 = class_2338.method_10061(var10);
         int var13 = class_2338.method_10071(var10);
         int var14 = class_2338.method_10083(var10);
         var1.minX = Math.min(var1.minX, (double)var12);
         var1.minY = Math.min(var1.minY, (double)var13);
         var1.minZ = Math.min(var1.minZ, (double)var14);
         var1.maxX = Math.max(var1.maxX, (double)(var12 + 1));
         var1.maxY = Math.max(var1.maxY, (double)(var13 + 1));
         var1.maxZ = Math.max(var1.maxZ, (double)(var14 + 1));
         var3 += var12 + 0.5;
         var5 += var13 + 0.5;
         var7 += var14 + 0.5;
      }

      int var29 = var1.blocks.size();
      double var30 = var3 / var29;
      double var31 = var5 / var29;
      double var32 = var7 / var29;
      double var16 = Double.MAX_VALUE;

      for (int var18 = 0; var18 < var29; var18++) {
         long var19 = var1.blocks.getLong(var18);
         double var21 = class_2338.method_10061(var19) + 0.5;
         double var23 = class_2338.method_10071(var19) + 0.5;
         double var25 = class_2338.method_10083(var19) + 0.5;
         double var27 = (var21 - var30) * (var21 - var30) + (var23 - var31) * (var23 - var31) + (var25 - var32) * (var25 - var32);
         if (var27 < var16) {
            var16 = var27;
            var1.tx = var21;
            var1.ty = var23;
            var1.tz = var25;
         }
      }

      var1.outline = var2;
      if (var2) {
         f.build(var1.blocks, var1.edges, var1.faces, var1.sides);
      } else {
         long var33 = var1.blocks.getLong(0);
         class_2338 var20 = class_2338.method_10092(var33);
         class_265 var34 = var0.method_8320(var20).method_26218(var0, var20);
         if (!var34.method_1110()) {
            class_238 var22 = var34.method_1107().method_996(var20);
            var1.minX = var22.field_1323;
            var1.minY = var22.field_1322;
            var1.minZ = var22.field_1321;
            var1.maxX = var22.field_1320;
            var1.maxY = var22.field_1325;
            var1.maxZ = var22.field_1324;
            var1.tx = (var22.field_1323 + var22.field_1320) * 0.5;
            var1.ty = (var22.field_1322 + var22.field_1325) * 0.5;
            var1.tz = (var22.field_1321 + var22.field_1324) * 0.5;
         }
      }
   }

   static String describe() {
      return veins.size() + " veins, " + MARKS.size() + " marks; " + c.describe();
   }

   static final class l {
      long key;
      final LongArrayList blocks = new LongArrayList();
      int color;
      double minX;
      double minY;
      double minZ;
      double maxX;
      double maxY;
      double maxZ;
      double tx;
      double ty;
      double tz;
      boolean outline;
      final DoubleArrayList edges = new DoubleArrayList();
      final DoubleArrayList faces = new DoubleArrayList();
      final IntArrayList sides = new IntArrayList();
   }
}
