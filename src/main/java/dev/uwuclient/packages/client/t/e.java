package dev.uwuclient.packages.client.t;

import dev.uwuclient.qo;
import dev.uwuclient.i.v;
import dev.uwuclient.mixin.M1623;
import dev.uwuclient.packages.client.e7.x;
import dev.uwuclient.packages.client.ek.o;
import dev.uwuclient.packages.client.ey.l;
import dev.uwuclient.t.f;
import dev.uwuclient.t.q;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_11901;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1311;
import net.minecraft.class_1531;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3988;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_898;
import net.minecraft.class_9064;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public final class e {
   private static final RenderStateDataKey<class_1297> ENTITY = RenderStateDataKey.create(() -> "uwuclient:name_tag");
   private static final float LIFT = 0.3F;
   private static final float ITEM_LIFT = 0.55F;
   private static final float GRACE = 0.12F;
   private static final float OFFSCREEN_HOLD = 4.0F;
   private static final float WALL_DIM = 0.4F;
   private static final float SNEAK_DIM = 0.62F;
   private static final float OCCLUSION_INTERVAL = 0.05F;
   private static final int RAYS_PER_FRAME = 48;
   private static final double RAY_BLOCKS = 64.0;
   private static final double LOOK_COS = 0.9925;
   private static final int MAX_ITEMS = 256;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Vector4f clip = new Vector4f();
   private static float focal = 1.428148F;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float forwardX;
   private static float forwardY;
   private static float forwardZ = -1.0F;
   private static boolean framed;
   private static final List<e.d> submitted = new ArrayList<>();
   private static final Int2ObjectOpenHashMap<e.m> entities = new Int2ObjectOpenHashMap();
   private static final List<e.r> piles = new ArrayList<>();
   private static final List<e.t> drawables = new ArrayList<>();
   private static final List<e.w> items = new ArrayList<>();
   private static final List<e.w> itemPool = new ArrayList<>();
   private static class_638 lastLevel;
   private static long lastNanos;
   private static float clock;
   private static int raysLeft;
   private static boolean timing;
   private static double timingMillis;
   private static double timingUpdate;
   private static double timingDraw;
   private static double timingWorst;
   private static int timingFrames;
   private static int timingTags;

   private e() {
   }

   private static q module() {
      return dev.uwuclient.eb.y.NAME_TAGS;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      submitted.clear();
      framed = module().enabled();
      if (framed) {
         viewProj.set(var2).mul(var1);
         focal = Math.abs(var2.m11());
         class_243 var3 = var0.method_71156();
         camX = var3.field_1352;
         camY = var3.field_1351;
         camZ = var3.field_1350;
         Vector3fc var4 = var0.method_19335();
         forwardX = var4.x();
         forwardY = var4.y();
         forwardZ = var4.z();
      }
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      boolean var2 = framed && var1.field_53337 != null && handles(var0);
      if (var2 || var1.getData(ENTITY) != null) {
         var1.setData(ENTITY, var2 ? var0 : null);
      }
   }

   private static boolean handles(class_1297 var0) {
      q var1 = module();
      if (var0 instanceof class_11890) {
         return true;
      } else {
         return var0 instanceof class_1542 ? !var1.items.is("Off") : var1.mobs.enabled() && var0 instanceof class_1309 && !(var0 instanceof class_1531);
      }
   }

   public static boolean capture(class_10017 var0, class_4587 var1) {
      class_1297 var2 = (class_1297)var0.getData(ENTITY);
      if (var2 == null || !framed) {
         return false;
      } else if (var2 instanceof class_1542) {
         return true;
      } else {
         class_243 var3 = var0.field_53338;
         class_2561 var4 = var0.field_53337;
         if (var3 != null && var4 != null) {
            class_10055 var5 = var0 instanceof class_10055 var6 ? var6 : null;
            float var8 = var5 != null && var5.field_62758 ? 0.25F : 0.0F;
            Vector3f var7 = var1.method_23760()
               .method_23761()
               .transformPosition((float)var3.field_1352, (float)var3.field_1351 + var8, (float)var3.field_1350, new Vector3f());
            submitted.add(
               new e.d(
                  var2,
                  camX + var7.x,
                  camY + var7.y,
                  camZ + var7.z,
                  var4,
                  var5 != null ? var5.field_53525 : null,
                  !var0.field_53334,
                  var5 != null ? var5.field_53520.comp_1626().comp_3627() : null
               )
            );
            return true;
         } else {
            return true;
         }
      }
   }

   public static boolean showOwn(class_1309 var0) {
      q var1 = module();
      if (var1.enabled() && var1.own.enabled()) {
         class_310 var2 = class_310.method_1551();
         return var0 == var2.field_1724
            && var0 == var2.method_1560()
            && !var2.field_1690.method_31044().method_31034()
            && class_310.method_1498()
            && !var0.method_5767()
            && !l.hidesHud();
      } else {
         return false;
      }
   }

   public static boolean bounds(class_1297 var0, float[] var1) {
      e.m var2 = (e.m)entities.get(var0.method_5628());
      if (var2 != null && var2.entity == var0 && dev.uwuclient.er.t.get().frame() - var2.drawnFrame <= 1L) {
         var1[0] = var2.left;
         var1[1] = var2.top;
         var1[2] = var2.right;
         var1[3] = var2.bottom;
         return true;
      } else {
         return false;
      }
   }

   public static void clear() {
      entities.clear();
      piles.clear();
      submitted.clear();
      drawables.clear();
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var0 && var2 != null) {
         if (var2 != lastLevel) {
            clear();
            lastLevel = var2;
         }

         long var3 = System.nanoTime();
         float var5 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - lastNanos) / 1.0E9F);
         lastNanos = var3;
         clock += var5;
         raysLeft = 48;
         q var6 = module();
         float var7 = var1.method_61966().method_60637(true);
         dev.uwuclient.er.w var8 = dev.uwuclient.er.t.get().worldCanvas();
         updateEntities(var2, var6, var5, var7);
         updatePiles(var2, var6, var5, var7);
         submitted.clear();
         long var9 = System.nanoTime();
         if (!var1.field_1690.field_1842) {
            dev.uwuclient.er.t var11 = dev.uwuclient.er.t.get();
            var11.beginWorld();
            float var12 = var8.width();
            float var13 = var8.height();
            drawables.clear();
            ObjectIterator var14 = entities.values().iterator();

            while (var14.hasNext()) {
               e.m var15 = (e.m)var14.next();
               var15.place(var12, var13, var6);
            }

            for (e.r var21 : piles) {
               var21.place(var12, var13, var6);
            }

            if (!drawables.isEmpty()) {
               drawables.sort(Comparator.<e.t>comparingDouble(var0x -> var0x.distance).reversed());
               f.i var19 = var6.look();
               float var22 = var6.opacity.floatValue();

               for (e.t var17 : drawables) {
                  var17.draw(var8, var19, var22);
               }
            }

            long var20 = System.nanoTime();
            var11.flushWorld();
            if (timing) {
               time(var3, var9, var20);
            }
         }
      } else {
         if (!entities.isEmpty() || !piles.isEmpty()) {
            clear();
         }
      }
   }

   private static void updateEntities(class_638 var0, q var1, float var2, float var3) {
      for (e.d var5 : submitted) {
         if (withinEntityRange(var5.entity, var1)) {
            e.m var6 = (e.m)entities.get(var5.entity.method_5628());
            if (var6 == null || var6.entity != var5.entity) {
               var6 = new e.m(var5.entity);
               entities.put(var5.entity.method_5628(), var6);
            }

            var6.submit(var5, var1, var3);
         }
      }

      submitFar(var0, var1, var3);
      ObjectIterator var7 = entities.int2ObjectEntrySet().fastIterator();

      while (var7.hasNext()) {
         e.m var8 = (e.m)((Entry)var7.next()).getValue();
         if (!var8.update(var0, var1, var2, var3)) {
            var7.remove();
         }
      }
   }

   private static void submitFar(class_638 var0, q var1, float var2) {
      class_310 var3 = class_310.method_1551();
      class_1297 var4 = var3.method_1560();
      class_898 var5 = var3.method_1561();
      double var6 = var1.entityRange.get();
      double var8 = var6 * var6;

      for (class_1297 var11 : var0.method_18112()) {
         if (var11 != var4 && !(var11 instanceof class_1542) && handles(var11)) {
            double var12 = var11.method_5649(camX, camY, camZ);
            e.m var14 = (e.m)entities.get(var11.method_5628());
            boolean var15 = var14 != null && var14.entity == var11;
            if (!(var12 > var8) && (!var15 || !var14.seen)) {
               M1623 var16 = (M1623)var5.method_3953(var11);
               if (var16.uwuclient$shouldShowName(var11, var12)) {
                  class_2561 var17 = var16.uwuclient$nameTag(var11);
                  class_243 var18 = var11.method_56072().method_55675(class_9064.field_47745, 0, var11.method_61415(var2));
                  if (var17 != null && var18 != null) {
                     class_11901 var19 = var11 instanceof class_11901 var20 ? var20 : null;
                     class_2561 var22 = var19 != null && var12 < 100.0 ? var19.method_74193() : null;
                     float var21 = var19 != null && var19.method_74194() ? 0.25F : 0.0F;
                     if (!var15) {
                        var14 = new e.m(var11);
                        entities.put(var11.method_5628(), var14);
                     }

                     var14.submit(
                        new e.d(
                           var11,
                           class_3532.method_16436(var2, var11.field_6038, var11.method_23317()) + var18.field_1352,
                           class_3532.method_16436(var2, var11.field_5971, var11.method_23318()) + var18.field_1351 + var21,
                           class_3532.method_16436(var2, var11.field_5989, var11.method_23321()) + var18.field_1350,
                           o.name(var11, var17),
                           var22,
                           !var11.method_21751(),
                           var19 != null ? var19.method_52814().comp_1626().comp_3627() : null
                        ),
                        var1,
                        var2
                     );
                  }
               }
            }
         }
      }
   }

   private static boolean withinEntityRange(class_1297 var0, q var1) {
      double var2 = var1.entityRange.get();
      return var0.method_5649(camX, camY, camZ) <= var2 * var2;
   }

   private static int textKey(q var0) {
      return v.generation() * 31 * 31 + (var0.teamColours.enabled() ? 1 : 0) * 31 + (var0.font.is("Minecraft") ? 1 : 0);
   }

   private static float walls(q var0) {
      String var1 = var0.walls.get();

      return switch (var1) {
         case "Hide" -> 0.0F;
         case "Show" -> 1.0F;
         default -> 0.4F;
      };
   }

   private static void updatePiles(class_638 var0, q var1, float var2, float var3) {
      for (e.r var5 : piles) {
         var5.seen = false;
      }

      if (!var1.items.is("Off")) {
         gather(var0, var1, var3);
      }

      Iterator var6 = piles.iterator();

      while (var6.hasNext()) {
         e.r var7 = (e.r)var6.next();
         if (!var7.update(var0, var1, var2)) {
            var6.remove();
         }
      }
   }

   private static void gather(class_638 var0, q var1, float var2) {
      double var3 = var1.itemRange.get();
      double var5 = var3 * var3;
      itemPool.addAll(items);
      items.clear();

      for (class_1297 var8 : var0.method_18112()) {
         if (var8 instanceof class_1542 var9 && !var9.method_31481() && !var9.method_6983().method_7960()) {
            double var10 = class_3532.method_16436(var2, var9.field_6014, var9.method_23317());
            double var12 = class_3532.method_16436(var2, var9.field_6036, var9.method_23318());
            double var14 = class_3532.method_16436(var2, var9.field_5969, var9.method_23321());
            double var16 = var10 - camX;
            double var18 = var12 - camY;
            double var20 = var14 - camZ;
            double var22 = var16 * var16 + var18 * var18 + var20 * var20;
            if (!(var22 > var5)) {
               e.w var24 = itemPool.isEmpty() ? new e.w() : itemPool.removeLast();
               var24.stack = var9.method_6983();
               var24.x = var10;
               var24.y = var12;
               var24.z = var14;
               var24.distance2 = var22;
               items.add(var24);
               if (items.size() == 256) {
                  break;
               }
            }
         }
      }

      if (!items.isEmpty()) {
         items.sort(Comparator.comparingDouble(var0x -> var0x.distance2));
         int var25 = items.size();
         double[] var26 = new double[var25];
         double[] var27 = new double[var25];
         double[] var28 = new double[var25];
         int[] var11 = new int[var25];

         for (int var29 = 0; var29 < var25; var29++) {
            e.w var13 = items.get(var29);
            var26[var29] = var13.x;
            var27[var29] = var13.y;
            var28[var29] = var13.z;
         }

         int var30;
         if (var1.piles.enabled()) {
            var30 = z.cluster(var26, var27, var28, var25, 1.25, var11);
         } else {
            int var31 = 0;

            while (var31 < var25) {
               var11[var31] = var31++;
            }

            var30 = var25;
         }

         int var32 = -1;
         if (var1.items.is("Looking at")) {
            var32 = aimed(var30, var11, var25);
            if (var32 < 0) {
               return;
            }
         }

         for (int var33 = 0; var33 < var30; var33++) {
            if (var32 < 0 || var33 == var32) {
               double var15 = 0.0;
               double var17 = 0.0;
               double var19 = -Double.MAX_VALUE;
               int var21 = 0;

               for (int var36 = 0; var36 < var25; var36++) {
                  if (var11[var36] == var33) {
                     var15 += var26[var36];
                     var17 += var28[var36];
                     var19 = Math.max(var19, var27[var36]);
                     var21++;
                  }
               }

               var15 /= var21;
               var17 /= var21;
               e.r var37 = match(var15, var19, var17);
               var37.x = var15;
               var37.y = var19 + 0.55F;
               var37.z = var17;
               var37.top = var19;
               var37.seen = true;
               var37.fill(var33, var11, var25, var1);
            }
         }
      }
   }

   private static int aimed(int var0, int[] var1, int var2) {
      int var3 = -1;
      double var4 = 0.9925;

      for (int var6 = 0; var6 < var0; var6++) {
         for (int var7 = 0; var7 < var2; var7++) {
            if (var1[var7] == var6) {
               e.w var8 = items.get(var7);
               double var9 = var8.x - camX;
               double var11 = var8.y + 0.2 - camY;
               double var13 = var8.z - camZ;
               double var15 = Math.sqrt(var9 * var9 + var11 * var11 + var13 * var13);
               double var17 = (var9 * forwardX + var11 * forwardY + var13 * forwardZ) / Math.max(1.0E-6, var15);
               if (var17 > var4) {
                  var4 = var17;
                  var3 = var6;
               }
            }
         }
      }

      return var3;
   }

   private static e.r match(double var0, double var2, double var4) {
      e.r var6 = null;
      double var7 = 2.25;

      for (e.r var10 : piles) {
         if (!var10.seen) {
            double var11 = var10.x - var0;
            double var13 = var10.top - var2;
            double var15 = var10.z - var4;
            double var17 = var11 * var11 + var13 * var13 + var15 * var15;
            if (var17 < var7) {
               var7 = var17;
               var6 = var10;
            }
         }
      }

      if (var6 == null) {
         var6 = new e.r();
         piles.add(var6);
      }

      return var6;
   }

   static String icon(class_1297 var0) {
      class_1299 var1 = var0.method_5864();
      if (var1 == class_1299.field_6055) {
         return "dog";
      } else if (var1 == class_1299.field_16281 || var1 == class_1299.field_6081) {
         return "cat";
      } else if (var1 == class_1299.field_6104 || var1 == class_1299.field_6132 || var1 == class_1299.field_6108) {
         return "bird";
      } else if (var1 == class_1299.field_6140) {
         return "rabbit";
      } else if (var1 == class_1299.field_6113) {
         return "turtle";
      } else if (var1 == class_1299.field_20346
         || var1 == class_1299.field_6079
         || var1 == class_1299.field_6084
         || var1 == class_1299.field_6125
         || var1 == class_1299.field_6128) {
         return "bug";
      } else if (var0 instanceof class_1569) {
         return "skull";
      } else if (var0 instanceof class_3988) {
         return "user-round";
      } else {
         class_1311 var2 = var1.method_5891();
         return var2 != class_1311.field_6300 && var2 != class_1311.field_24460 && var2 != class_1311.field_30092 && var2 != class_1311.field_34447
            ? "paw-print"
            : "fish";
      }
   }

   static int rarity(class_1799 var0) {
      return switch (var0.method_7932()) {
         case field_8907 -> -8054;
         case field_8903 -> -8394766;
         case field_8904 -> -1595649;
         default -> x.tint(-4607274);
      };
   }

   private static boolean project(double var0, double var2, double var4) {
      clip.set((float)(var0 - camX), (float)(var2 - camY), (float)(var4 - camZ), 1.0F);
      viewProj.transform(clip);
      return clip.w > 0.05F;
   }

   private static float sx(float var0) {
      return (clip.x / clip.w * 0.5F + 0.5F) * var0;
   }

   private static float sy(float var0) {
      return (0.5F - clip.y / clip.w * 0.5F) * var0;
   }

   private static float distance(double var0, double var2, double var4) {
      double var6 = var0 - camX;
      double var8 = var2 - camY;
      double var10 = var4 - camZ;
      return (float)Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
   }

   private static boolean takeRays(double var0, double var2, double var4) {
      int var6 = 2 * Math.max(1, (int)Math.ceil(distance(var0, var2, var4) / 64.0));
      if (raysLeft < var6) {
         if (raysLeft < 48) {
            return false;
         }

         var6 = raysLeft;
      }

      raysLeft -= var6;
      return true;
   }

   private static boolean visible(class_638 var0, double var1, double var3, double var5) {
      class_243 var7 = new class_243(camX, camY, camZ);
      class_243 var8 = new class_243(var1, var3, var5);
      return var7.method_1025(var8) < 1.0E-4
         ? true
         : var0.method_17742(new class_3959(var7, var8, class_3960.field_23142, class_242.field_1348, class_3726.method_16194())).method_17783()
            == class_240.field_1333;
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingUpdate = 0.0;
      timingDraw = 0.0;
      timingWorst = 0.0;
      timingFrames = 0;
      timingTags = 0;
   }

   private static void time(long var0, long var2, long var4) {
      long var6 = System.nanoTime();
      timingMillis += (var6 - var0) / 1000000.0;
      timingUpdate += (var2 - var0) / 1000000.0;
      timingDraw += (var4 - var2) / 1000000.0;
      timingWorst = Math.max(timingWorst, (var2 - var0) / 1000000.0);
      timingTags = timingTags + drawables.size();
      if (++timingFrames == 240) {
         dev.uwuclient.er.t.c var8 = dev.uwuclient.er.t.get().worldStats();
         qo.LOGGER
            .info(
               "Name tags: {} ms CPU per frame (update {}, slowest {}, draw {}, flush {}), {} tags, {} quads in {} passes, {} captures",
               new Object[]{
                  String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames),
                  String.format(Locale.ROOT, "%.3f", timingUpdate / timingFrames),
                  String.format(Locale.ROOT, "%.3f", timingWorst),
                  String.format(Locale.ROOT, "%.3f", timingDraw / timingFrames),
                  String.format(Locale.ROOT, "%.3f", (timingMillis - timingUpdate - timingDraw) / timingFrames),
                  timingTags / timingFrames,
                  var8.quads,
                  var8.passes,
                  var8.captures
               }
            );
         timingMillis = 0.0;
         timingUpdate = 0.0;
         timingDraw = 0.0;
         timingWorst = 0.0;
         timingFrames = 0;
         timingTags = 0;
      }
   }

private record d(class_1297 entity, double x, double y, double z, class_2561 name, class_2561 score, boolean seeThrough, class_2960 skin) {
}

   private static final class m {
      final class_1297 entity;
      final f.s tag = new f.s();
      final dev.uwuclient.ex.z presence = new dev.uwuclient.ex.z(0.0F, 240.0F, 29.0F);
      final dev.uwuclient.ex.z wall = dev.uwuclient.ex.z.smooth(1.0F);
      final dev.uwuclient.ex.z bar = new dev.uwuclient.ex.z(1.0F, 200.0F, 28.0F);
      class_2561 name;
      class_2561 score;
      class_2960 skin;
      int textKey;
      boolean seeThrough = true;
      boolean seen;
      float lastSeen;
      double x;
      double y;
      double z;
      double offsetX;
      double offsetY;
      double offsetZ;
      float nextTest;
      boolean occluded;
      float lastHealth = -1.0F;
      float ghost;
      float ghostHold;
      boolean onScreen;
      float left;
      float top;
      float right;
      float bottom;
      long drawnFrame = -4611686018427387904L;

      m(class_1297 var1) {
         this.entity = var1;
      }

      void submit(e.d var1, q var2, float var3) {
         this.seen = true;
         this.lastSeen = e.clock;
         this.x = var1.x;
         this.y = var1.y;
         this.z = var1.z;
         this.offsetX = var1.x - class_3532.method_16436(var3, this.entity.field_6014, this.entity.method_23317());
         this.offsetY = var1.y - class_3532.method_16436(var3, this.entity.field_6036, this.entity.method_23318());
         this.offsetZ = var1.z - class_3532.method_16436(var3, this.entity.field_5969, this.entity.method_23321());
         this.seeThrough = var1.seeThrough;
         class_2561 var4 = var2.belowName.enabled() ? var1.score : null;
         class_2960 var5 = var2.faces.enabled() ? var1.skin : null;
         int var6 = e.textKey(var2);
         dev.uwuclient.t.l var7 = this.tag.name;
         if (var7 == null || var7.dynamic || var6 != this.textKey || !Objects.equals(var1.name, this.name) || !Objects.equals(var4, this.score) || var7.stale()
            )
          {
            boolean var8 = var2.font.is("Minecraft");
            this.tag.name = dev.uwuclient.t.l.of(
               var1.name, 9.0F, dev.uwuclient.er.o.y.SEMIBOLD, dev.uwuclient.er.o.y.BOLD, dev.uwuclient.e7.w.TEXT, var2.teamColours.enabled(), var8
            );
            this.tag.score = var4 == null
               ? null
               : dev.uwuclient.t.l.of(
                  var4, 7.0F, dev.uwuclient.er.o.y.MEDIUM, dev.uwuclient.er.o.y.SEMIBOLD, dev.uwuclient.e7.w.TEXT_2, var2.teamColours.enabled(), var8
               );
            this.name = var1.name;
            this.score = var4;
            this.textKey = var6;
         }

         this.skin = var5;
         this.tag.skin = var5;
         this.tag.icon = var5 == null && var2.faces.enabled() && !(this.entity instanceof class_11890) ? e.icon(this.entity) : null;
      }

      boolean update(class_638 var1, q var2, float var3, float var4) {
         boolean var5 = !this.entity.method_31481() && this.entity.method_73183() == var1;
         boolean var6 = this.entity instanceof class_1309 var7 && var7.method_29504();
         if (!this.seen && var5) {
            this.x = class_3532.method_16436(var4, this.entity.field_6014, this.entity.method_23317()) + this.offsetX;
            this.y = class_3532.method_16436(var4, this.entity.field_6036, this.entity.method_23318()) + this.offsetY;
            this.z = class_3532.method_16436(var4, this.entity.field_5969, this.entity.method_23321()) + this.offsetZ;
         }

         float var12;
         if (!var6 && !this.firstPerson() && e.withinEntityRange(this.entity, var2)) {
            if (this.seen || e.clock - this.lastSeen < 0.12F) {
               var12 = 1.0F;
            } else if (var5 && !this.onScreen && e.clock - this.lastSeen < 4.0F) {
               var12 = this.presence.target();
            } else {
               var12 = 0.0F;
            }
         } else {
            var12 = 0.0F;
         }

         float var13 = this.presence.target(var12).update(dev.uwuclient.ex.t.HOVER.dt(var3));
         if (var13 <= 0.002F && var12 == 0.0F) {
            return false;
         } else {
            float var9 = e.walls(var2);
            boolean var10 = false;
            if (this.seeThrough && var9 >= 1.0F) {
               this.occluded = false;
            } else if (var12 > 0.0F && (this.onScreen || this.nextTest == 0.0F) && e.clock >= this.nextTest && e.takeRays(this.x, this.y, this.z)) {
               var10 = this.nextTest == 0.0F;
               this.nextTest = e.clock + 0.05F;
               this.occluded = !e.visible(var1, this.x, this.y - 0.25, this.z) && !e.visible(var1, this.x, this.y + 0.3F, this.z);
            }

            float var11 = !this.occluded ? 1.0F : (this.seeThrough ? var9 : 0.0F);
            if (var10) {
               this.wall.snap(var11);
            }

            this.wall.target(var11).update(var3);
            this.health(var2, var3);
            this.seen = false;
            return true;
         }
      }

      private void health(q var1, float var2) {
         f.s var3 = this.tag;
         if (!var1.health.is("Off") && this.entity instanceof class_1309 var4) {
            float var9 = Math.max(1.0F, var4.method_6063());
            float var6 = class_3532.method_15363(Float.isNaN(var4.method_6032()) ? var9 : var4.method_6032(), 0.0F, var9);
            float var7 = Math.max(0.0F, var4.method_6067());
            if (this.lastHealth >= 0.0F && var6 < this.lastHealth - 0.01F) {
               this.ghost = Math.max(this.ghost, Math.max(this.bar.value(), this.lastHealth / var9));
               this.ghostHold = e.clock + 0.4F;
               var3.hurt = 1.0F;
            }

            if (this.lastHealth < 0.0F) {
               this.bar.snap(var6 / var9);
            }

            this.lastHealth = var6;
            float var8 = this.bar.target(var6 / var9).update(var2);
            if (e.clock > this.ghostHold) {
               this.ghost = Math.max(var8, this.ghost - var2 * 1.4F);
            }

            var3.hurt = Math.max(0.0F, var3.hurt - var2 / 0.5F);
            var3.health = var1.health.is("Bar") ? 1 : 2;
            var3.bar = var8;
            var3.ghost = this.ghost;
            var3.gold = Math.min(1.0F, var7 / var9);
            var3.hearts = var6 + var7;
            var3.absorbing = var7 > 0.0F;
            var3.low = var6 / var9 <= 0.3F;
         } else {
            var3.health = 0;
         }
      }

      private boolean firstPerson() {
         class_310 var1 = class_310.method_1551();
         return this.entity == var1.method_1560() && var1.field_1690.method_31044().method_31034();
      }

      void place(float var1, float var2, q var3) {
         this.onScreen = false;
         if (this.firstPerson()) {
            this.presence.snap(0.0F);
         } else {
            float var4 = this.presence.value();
            float var5 = var4 * this.wall.value() * (this.seeThrough ? 1.0F : 0.62F);
            if (e.project(this.x, this.y + 0.3F, this.z)) {
               float var6 = e.sx(var1);
               float var7 = e.sy(var2);
               this.onScreen = var6 > -60.0F && var6 < var1 + 60.0F && var7 > -40.0F && var7 < var2 + 80.0F;
               if (this.onScreen && !(var5 <= 0.004F) && this.tag.name != null) {
                  f.measure(this.tag);
                  float var8 = e.distance(this.x, this.y, this.z);
                  float var9 = var3.size.get().floatValue() * dev.uwuclient.packages.client.t.z.scale(var8, e.focal, var3.shrink.get().floatValue());
                  e.drawables.add(new e.t(this.tag, null, var6, var7, var9, var4, var5, var8));
                  float var10 = this.tag.width() * var9 / 2.0F;
                  this.left = (var6 - var10) / var1;
                  this.right = (var6 + var10) / var1;
                  this.top = (var7 - f.height(this.tag) * var9) / var2;
                  this.bottom = var7 / var2;
                  this.drawnFrame = dev.uwuclient.er.t.get().frame();
               }
            }
         }
      }

}

   private static final class r {
      final f.j tag = new f.j();
      final dev.uwuclient.ex.z presence = new dev.uwuclient.ex.z(0.0F, 260.0F, 30.0F);
      final dev.uwuclient.ex.z wall = dev.uwuclient.ex.z.smooth(1.0F);
      final List<e.y> entries = new ArrayList<>();
      double x;
      double y;
      double z;
      double top;
      boolean seen;
      float nextTest;
      boolean occluded;
      boolean onScreen;
      int signature;
      int textKey;

      void fill(int var1, int[] var2, int var3, q var4) {
         this.entries.clear();

         for (int var5 = 0; var5 < var3; var5++) {
            if (var2[var5] == var1) {
               class_1799 var6 = e.items.get(var5).stack;
               e.y var7 = null;

               for (e.y var9 : this.entries) {
                  if (class_1799.method_31577(var9.stack, var6)) {
                     var7 = var9;
                     break;
                  }
               }

               if (var7 == null) {
                  var7 = new e.y(var6);
                  this.entries.add(var7);
               }

               var7.count = var7.count + var6.method_7947();
            }
         }

         this.entries
            .sort(
               Comparator.<e.y>comparingInt(var0 -> var0.stack.method_7932().ordinal())
                  .reversed()
                  .thenComparing(Comparator.<e.y>comparingInt(var0 -> var0.count).reversed())
            );
         int var14 = 1;

         for (e.y var18 : this.entries) {
            var14 = var14 * 31 + class_1799.method_57355(var18.stack);
            var14 = var14 * 31 + var18.count;
         }

         int var17 = e.textKey(var4);
         boolean var19 = false;

         for (f.j.v var22 : this.tag.rows) {
            var19 |= var22.name.dynamic || var22.name.stale();
         }

         if (var14 != this.signature || var17 != this.textKey || this.tag.rows.isEmpty() || var19) {
            this.signature = var14;
            this.textKey = var17;
            this.tag.rows.clear();
            int var21 = this.entries.size();
            int var23 = var21 <= 4 ? var21 : 3;
            boolean var10 = var4.font.is("Minecraft");

            for (int var11 = 0; var11 < var23; var11++) {
               e.y var12 = this.entries.get(var11);
               f.j.v var13 = new f.j.v();
               var13.name = dev.uwuclient.t.l.of(
                     var12.stack.method_7964(),
                     8.0F,
                     dev.uwuclient.er.o.y.MEDIUM,
                     dev.uwuclient.er.o.y.SEMIBOLD,
                     dev.uwuclient.e7.w.TEXT,
                     var4.teamColours.enabled(),
                     var10
                  )
                  .truncated(118.0F, dev.uwuclient.er.o.y.MEDIUM);
               var13.amount = var12.count > 1 ? "×" + dev.uwuclient.packages.client.t.z.count(var12.count) : "";
               var13.rarity = e.rarity(var12.stack);
               var13.foil = var12.stack.method_7958();
               this.tag.rows.add(var13);
            }

            this.tag.more = var21 - var23;
         }
      }

      boolean update(class_638 var1, q var2, float var3) {
         float var4 = this.presence.target(this.seen ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var3));
         if (!this.seen && var4 <= 0.002F) {
            return false;
         } else {
            float var5 = e.walls(var2);
            boolean var6 = false;
            if (var5 >= 1.0F) {
               this.occluded = false;
            } else if (this.seen && (this.onScreen || this.nextTest == 0.0F) && e.clock >= this.nextTest && e.takeRays(this.x, this.y, this.z)) {
               var6 = this.nextTest == 0.0F;
               this.nextTest = e.clock + 0.05F;
               this.occluded = !e.visible(var1, this.x, this.top + 0.2, this.z) && !e.visible(var1, this.x, this.y, this.z);
            }

            float var7 = this.occluded ? var5 : 1.0F;
            if (var6) {
               this.wall.snap(var7);
            }

            this.wall.target(var7).update(var3);
            return true;
         }
      }

      void place(float var1, float var2, q var3) {
         this.onScreen = false;
         if (!this.tag.rows.isEmpty() && e.project(this.x, this.y, this.z)) {
            float var4 = e.sx(var1);
            float var5 = e.sy(var2);
            this.onScreen = var4 >= -80.0F && var4 <= var1 + 80.0F && var5 >= -60.0F && var5 <= var2 + 120.0F;
            float var6 = this.presence.value();
            float var7 = var6 * this.wall.value();
            if (this.onScreen && !(var7 <= 0.004F)) {
               f.measure(this.tag);
               float var8 = e.distance(this.x, this.y, this.z);
               float var9 = var3.size.get().floatValue() * dev.uwuclient.packages.client.t.z.scale(var8, e.focal, var3.shrink.get().floatValue());
               e.drawables.add(new e.t(null, this.tag, var4, var5, var9, var6, var7, var8));
            }
         }
      }

}

   private record t(f.s entity, f.j item, float x, float y, float scale, float presence, float alpha, float distance) {
      void draw(dev.uwuclient.er.w var1, f.i var2, float var3) {
         float var4 = this.presence;
         var1.push();
         var1.translate(this.x, this.y + (1.0F - var4) * 4.0F * this.scale);
         var1.scale(this.scale * (0.9F + 0.1F * var4));
         var1.pushAlpha(this.alpha);
         if (this.entity != null) {
            f.draw(var1, this.entity, var2, var3);
         } else if (this.item != null) {
            f.draw(var1, this.item, var2, var3, e.clock);
         }

         var1.popAlpha();
         var1.pop();
      }

}

   private static final class w {
      class_1799 stack = class_1799.field_8037;
      double x;
      double y;
      double z;
      double distance2;

}

   private static final class y {
      final class_1799 stack;
      int count;

      y(class_1799 var1) {
         this.stack = var1;
      }

}
}
