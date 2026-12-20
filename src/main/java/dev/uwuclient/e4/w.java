package dev.uwuclient.e4;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.qo;
import it.unimi.dsi.fastutil.ints.Int2DoubleMap;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1657;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8110;
import net.minecraft.class_8111;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class w {
   static final int MAX_SPLATS = 128;
   static final int MAX_DROPS = 96;
   static final int MAX_CLUSTERS = 16;
   private static final int CROWD = 104;
   private static final float GRAVITY = 22.0F;
   private static final float DRAG = 0.9F;
   private static final float FLIGHT = 2.5F;
   private static final float POOL = 0.5F;
   static final float SPREAD_POOL = 0.3F;
   static final float SPREAD_DROP = 0.14F;
   private static final float COOL = 1.3F;
   private static final float EMBER = 0.32F;
   private static final float FLARE_COOL = 0.9F;
   private static final float FLARE_REACH = 0.8F;
   private static final float FLARE_POOL = 0.55F;
   private static final float FLARE_DROP = 0.08F;
   private static final float ATTACK_MEMORY = 0.8F;
   private static final float KILL_WINDOW = 1.2F;
   private static final double OTHERS_RANGE = 48.0;
   private static final double GROUND_REACH = 4.0;
   static final List<w.y> splats = new ArrayList<>();
   static final List<w.m> drops = new ArrayList<>();
   private static final Int2ObjectMap<w.k> attacks = new Int2ObjectOpenHashMap();
   private static final Int2DoubleMap splashed = new Int2DoubleOpenHashMap();
   private static class_638 lastLevel;
   static double clock;
   private static long lastFrame;
   private static boolean framed;
   static final Matrix4f viewProj = new Matrix4f();
   static final Matrix4f inverse = new Matrix4f();
   static float focal;
   static double camX;
   static double camY;
   static double camZ;
   static GpuBufferSlice fog;
   private static boolean frozen;
   private static boolean demo;
   private static double lastDemo;
   private static String lastError;

   private w() {
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 == var2.field_1724 && dev.uwuclient.eb.y.HIT_SPLASH.enabled() && var1 instanceof class_1309) {
         class_243 var3 = var0.method_33571();
         class_243 var4 = strike(var1.method_5829(), var3, var3.method_1019(var0.method_5828(1.0F).method_1021(8.0)));
         float var5 = var0.method_7261(0.5F);
         boolean var6 = var5 > 0.9F
            && var0.field_6017 > 0.0
            && !var0.method_24828()
            && !var0.method_6101()
            && !var0.method_5799()
            && !var0.method_74025()
            && !var0.method_5765()
            && !var0.method_5624();
         attacks.put(var1.method_5628(), new w.k(clock, var4.method_1020(var1.method_73189()), var3, var5, var6));
      }
   }

   public static void onDamage(class_1297 var0, class_6880<class_8110> var1, int var2, int var3, Optional<class_243> var4) {
      class_310 var5 = class_310.method_1551();
      class_746 var6 = var5.field_1724;
      class_638 var7 = var5.field_1687;
      v var8 = dev.uwuclient.eb.y.HIT_SPLASH;
      if (var8.enabled()
         && var6 != null
         && var7 != null
         && var0 instanceof class_1309 var9
         && var0 != var6
         && !(var0 instanceof class_1531)
         && !var0.method_5756(var6)) {
         w.k var10 = (w.k)attacks.get(var0.method_5628());
         boolean var11 = var10 != null && clock - var10.at < 0.8F;
         class_1297 var12 = var2 >= 0 ? var7.method_8469(var2) : null;
         class_1297 var13 = var3 >= 0 ? var7.method_8469(var3) : null;
         boolean var14 = var12 == var6 || var2 < 0 && var3 < 0 && var11 && var1.method_40225(class_8111.field_42348);
         boolean var15 = !var14 && var8.others.enabled() && var12 instanceof class_1657 && var12 != var6 && var12.method_5858(var6) < 2304.0;
         if (var14 || var15) {
            class_238 var16 = var9.method_5829();
            float var19 = 1.0F;
            boolean var20 = false;
            class_243 var17;
            class_243 var18;
            if (!var14 || !var11 || var13 != null && var13 != var6) {
               if (var13 != null && var13 != var12) {
                  class_243 var21 = var13.method_18798();
                  var18 = var13.method_73189().method_1020(var21.method_1021(3.0));
                  var17 = strike(var16, var18, var13.method_73189().method_1019(var21.method_1021(2.0)));
               } else if (var4.isPresent()) {
                  var18 = (class_243)var4.get();
                  var17 = strike(var16, var18, var16.method_1005());
               } else if (var12 != null) {
                  var18 = var12.method_33571();
                  var17 = strike(var16, var18, var16.method_1005());
               } else {
                  var18 = var6.method_33571();
                  var17 = strike(var16, var18, var16.method_1005());
               }
            } else {
               var17 = var9.method_73189().method_1019(var10.offset);
               var18 = var10.eye;
               var19 = var10.charge;
               var20 = var10.crit;
            }

            double var29 = var17.field_1352 - var18.field_1352;
            double var23 = var17.field_1350 - var18.field_1350;
            double var25 = Math.sqrt(var29 * var29 + var23 * var23);
            if (var25 < 0.001) {
               double var27 = Math.toRadians(var9.method_36454());
               var29 = -Math.sin(var27);
               var23 = Math.cos(var27);
            } else {
               var29 /= var25;
               var23 /= var25;
            }

            splash(var7, var9, var17, var29, var23, var19, var20 ? 1.3F : 1.0F);
            if (var14) {
               splashed.put(var0.method_5628(), clock);
            }
         }
      }
   }

   public static void onEntityEvent(class_1297 var0, byte var1) {
      if (var1 == 3 && var0 instanceof class_1309 var2 && dev.uwuclient.eb.y.HIT_SPLASH.enabled()) {
         double var3 = splashed.getOrDefault(var0.method_5628(), Double.NEGATIVE_INFINITY);
         class_638 var5 = class_310.method_1551().field_1687;
         if (var5 != null && !(clock - var3 > 1.2F)) {
            splashed.remove(var0.method_5628());
            w.k var6 = (w.k)attacks.get(var0.method_5628());
            class_243 var7 = var2.method_5829().method_1005();
            double var8 = 1.0;
            double var10 = 0.0;
            if (var6 != null) {
               double var12 = var7.field_1352 - var6.eye.field_1352;
               double var14 = var7.field_1350 - var6.eye.field_1350;
               double var16 = Math.sqrt(var12 * var12 + var14 * var14);
               if (var16 > 0.001) {
                  var8 = var12 / var16;
                  var10 = var14 / var16;
               }
            }

            finish(var5, var2, var7, var8, var10);
         }
      }
   }

   private static class_243 strike(class_238 var0, class_243 var1, class_243 var2) {
      double var3 = var0.field_1325 - var0.field_1322;
      double var5 = var0.field_1322 + var3 * 0.42;
      double var7 = var0.field_1322 + var3 * 0.82;
      if (var1.method_1025(var2) > 1.0E-6) {
         Optional var9 = var0.method_1014(0.05)
            .method_992(var1, var1.method_1019(var2.method_1020(var1).method_1029().method_1021(var1.method_1022(var2) + 4.0)));
         if (var9.isPresent()) {
            class_243 var19 = (class_243)var9.get();
            return new class_243(var19.field_1352, Math.clamp(var19.field_1351, var5, var7), var19.field_1350);
         }
      }

      class_243 var18 = new class_243(
         (var0.field_1323 + var0.field_1320) * 0.5, var0.field_1322 + (var0.field_1325 - var0.field_1322) * 0.62, (var0.field_1321 + var0.field_1324) * 0.5
      );
      double var10 = var1.field_1352 - var18.field_1352;
      double var12 = var1.field_1350 - var18.field_1350;
      double var14 = Math.sqrt(var10 * var10 + var12 * var12);
      if (var14 < 0.001) {
         return var18;
      } else {
         double var16 = (var0.field_1320 - var0.field_1323) * 0.5;
         return var18.method_1031(var10 / var14 * var16, 0.0, var12 / var14 * var16);
      }
   }

   static void splash(class_638 var0, class_1309 var1, class_243 var2, double var3, double var5, float var7, float var8) {
      ThreadLocalRandom var9 = ThreadLocalRandom.current();
      float var10 = dev.uwuclient.eb.y.HIT_SPLASH.size.floatValue();
      float var11 = Math.clamp(var7, 0.3F, 1.0F) * var8;
      class_243 var12 = var1.method_73189();
      double var13 = var12.field_1352 - var3 * 0.1;
      double var15 = var12.field_1350 - var5 * 0.1;
      double var17 = ground(var0, var13, var12.field_1351 + 0.3, var15);
      if (!Double.isNaN(var17)) {
         float var19 = (float)Math.atan2(-var5, -var3) + (float)var9.nextGaussian() * 0.6F;
         addSplat(new w.y(var13, var17, var15, 0.5F * var10 * (0.72F + 0.28F * Math.min(var11, 1.2F)), var19, var9.nextInt(4), var9.nextBoolean(), true, var11));
      }

      addDrop(new w.m(var2.field_1352, var2.field_1351, var2.field_1350, 0.0, 0.0, 0.0, 0.08F * var10 * (0.7F + 0.3F * var11), var11, true));
      int var37 = Math.round((6.0F + 4.0F * var9.nextFloat()) * Math.min(var11, 1.3F));
      float var20 = (float)Math.sqrt(var10);

      for (int var21 = 0; var21 < var37; var21++) {
         float var25 = var9.nextFloat();
         double var22;
         float var24;
         if (var25 < 0.25F) {
            var22 = var9.nextGaussian() * 0.45;
            var24 = 2.4F + 2.4F * var9.nextFloat();
         } else if (var25 < 0.7F) {
            var22 = (var9.nextBoolean() ? 1.0 : -1.0) * (1.45 + var9.nextGaussian() * 0.4);
            var24 = 1.8F + 1.8F * var9.nextFloat();
         } else {
            var22 = Math.PI + var9.nextGaussian() * 0.55;
            var24 = 1.4F + 1.6F * var9.nextFloat();
         }

         double var26 = Math.cos(var22);
         double var28 = Math.sin(var22);
         double var30 = (var3 * var26 - var5 * var28) * var24 * var20;
         double var32 = (var3 * var28 + var5 * var26) * var24 * var20;
         double var34 = 0.8 + 2.0 * var9.nextDouble();
         float var36 = (0.028F + 0.027F * var9.nextFloat()) * var10;
         addDrop(
            new w.m(
               var2.field_1352 + var9.nextGaussian() * 0.04,
               var2.field_1351 + var9.nextGaussian() * 0.04,
               var2.field_1350 + var9.nextGaussian() * 0.04,
               var30,
               var34,
               var32,
               var36,
               var11,
               false
            )
         );
      }
   }

   private static void finish(class_638 var0, class_1309 var1, class_243 var2, double var3, double var5) {
      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      float var8 = dev.uwuclient.eb.y.HIT_SPLASH.size.floatValue();
      class_243 var9 = var1.method_73189();
      double var10 = ground(var0, var9.field_1352, var9.field_1351 + 0.3, var9.field_1350);
      if (!Double.isNaN(var10)) {
         addSplat(
            new w.y(var9.field_1352, var10, var9.field_1350, 0.5F * var8 * 1.3F, (float)Math.atan2(var5, var3), var7.nextInt(4), var7.nextBoolean(), true, 1.4F)
         );
      }

      addDrop(new w.m(var2.field_1352, var2.field_1351, var2.field_1350, 0.0, 0.0, 0.0, 0.2F * var8, 1.4F, true));
      byte var12 = 12;

      for (int var13 = 0; var13 < var12; var13++) {
         double var14 = (var13 + var7.nextDouble() * 0.6) / var12 * Math.PI * 2.0;
         float var16 = (1.8F + 1.4F * var7.nextFloat()) * (float)Math.sqrt(var8);
         addDrop(
            new w.m(
               var2.field_1352,
               var2.field_1351,
               var2.field_1350,
               Math.cos(var14) * var16,
               1.6 + 1.6 * var7.nextDouble(),
               Math.sin(var14) * var16,
               (0.03F + 0.025F * var7.nextFloat()) * var8,
               1.2F,
               false
            )
         );
      }
   }

   private static double ground(class_638 var0, double var1, double var3, double var5) {
      class_243 var7 = new class_243(var1, var3, var5);
      class_3965 var8 = var0.method_17742(
         new class_3959(var7, var7.method_1031(0.0, -4.0, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
      );
      return var8.method_17783() == class_240.field_1332
            && var8.method_17780() == class_2350.field_11036
            && var0.method_8316(var8.method_17777()).method_15769()
         ? var8.method_17784().field_1351
         : Double.NaN;
   }

   private static void addDrop(w.m var0) {
      if (drops.size() >= 96) {
         drops.removeFirst();
      }

      var0.born = clock;
      drops.add(var0);
   }

   static void addSplat(w.y var0) {
      var0.born = clock;
      float var1 = (var0.pool ? 0.55F : 0.08F) * Math.min(var0.strength, 1.3F);

      for (w.y var3 : splats) {
         double var4 = var3.x - var0.x;
         double var6 = var3.z - var0.z;
         double var8 = var4 * var4 + var6 * var6;
         if (var8 < 2.560000076293946 && Math.abs(var3.y - var0.y) < 1.0) {
            var3.flare = Math.min(var3.flare(clock) + var1 * (float)Math.exp(-var8 / 1.280000038146973), 2.5F);
            var3.flaredAt = clock;
         }
      }

      if (splats.size() >= 128) {
         splats.removeFirst();
      }

      splats.add(var0);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = dev.uwuclient.eb.y.HIT_SPLASH.enabled();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         focal = var2.m11();
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         fog = var3;
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var2 != lastLevel) {
         lastLevel = var2;
         clear();
      }

      if (var0 && var2 != null) {
         long var3 = System.nanoTime();
         float var5 = lastFrame == 0L ? 0.0F : Math.min((float)(var3 - lastFrame) / 1.0E9F, 0.1F);
         lastFrame = var3;
         if (!frozen && !var1.method_1493()) {
            clock += var5;
            fly(var2, var5);
         }

         if (demo && var1.field_1724 != null && clock - lastDemo > 0.7) {
            lastDemo = clock;
            devHit(var1, var2, false);
         }

         forget();
         if (!splats.isEmpty() || !drops.isEmpty()) {
            try {
               q.draw(var1);
            } catch (Throwable var8) {
               String var7 = var8.toString();
               if (!var7.equals(lastError)) {
                  lastError = var7;
                  qo.LOGGER.error("uwu client hit splash failed", var8);
               }
            }
         }
      } else {
         if (!splats.isEmpty() || !drops.isEmpty()) {
            clear();
         }

         lastFrame = 0L;
      }
   }

   private static void fly(class_638 var0, float var1) {
      if (!drops.isEmpty() && !(var1 <= 0.0F)) {
         int var2 = Math.max(1, (int)Math.ceil(var1 / 0.025F));
         float var3 = var1 / var2;

         for (int var4 = 0; var4 < var2; var4++) {
            for (w.m var6 : drops) {
               if (!var6.burst && !var6.landed) {
                  move(var0, var6, var3);
               }
            }
         }
      }
   }

   private static void move(class_638 var0, w.m var1, float var2) {
      var1.vy -= 22.0F * var2;
      double var3 = Math.exp(-0.9F * var2);
      var1.vx *= var3;
      var1.vy *= var3;
      var1.vz *= var3;
      class_243 var5 = new class_243(var1.x, var1.y, var1.z);
      class_243 var6 = var5.method_1031(var1.vx * var2, var1.vy * var2, var1.vz * var2);
      class_3965 var7 = var0.method_17742(new class_3959(var5, var6, class_3960.field_17558, class_242.field_1347, class_3726.method_16194()));
      if (var7.method_17783() != class_240.field_1332) {
         var1.x = var6.field_1352;
         var1.y = var6.field_1351;
         var1.z = var6.field_1350;
      } else {
         class_243 var8 = var7.method_17784();
         if (!var0.method_8316(var7.method_17777()).method_15769()) {
            var1.landed = true;
         } else {
            class_2350 var9 = var7.method_17780();
            switch (var9) {
               case field_11036:
                  var1.landed = true;
                  double var10 = Math.sqrt(var1.vx * var1.vx + var1.vz * var1.vz);
                  ThreadLocalRandom var12 = ThreadLocalRandom.current();
                  addSplat(
                     new w.y(
                        var8.field_1352,
                        var8.field_1351,
                        var8.field_1350,
                        var1.radius * (2.7F + 0.45F * (float)var10),
                        (float)Math.atan2(var1.vz, var1.vx),
                        4 + var12.nextInt(4),
                        var12.nextBoolean(),
                        false,
                        var1.strength
                     )
                  );
                  break;
               case field_11033:
                  var1.x = var8.field_1352;
                  var1.y = var8.field_1351 - 0.01;
                  var1.z = var8.field_1350;
                  var1.vy = -Math.abs(var1.vy) * 0.3;
                  break;
               default:
                  var1.x = var8.field_1352 + var9.method_10148() * 0.01;
                  var1.y = var8.field_1351;
                  var1.z = var8.field_1350 + var9.method_10165() * 0.01;
                  if (var9.method_10166() == class_2351.field_11048) {
                     var1.vx = -var1.vx * 0.15;
                     var1.vz *= 0.5;
                  } else {
                     var1.vz = -var1.vz * 0.15;
                     var1.vx *= 0.5;
                  }
            }
         }
      }
   }

   private static void forget() {
      drops.removeIf(var0x -> var0x.landed || clock - var0x.born > (var0x.burst ? 0.16F : 2.5F) || var0x.y < -512.0);
      float var0 = dev.uwuclient.eb.y.HIT_SPLASH.duration.floatValue();
      splats.removeIf(var1x -> var1x.life(clock, var0) >= 1.0F);
      int var1 = 0;

      for (w.y var3 : splats) {
         if (var3.hurry < 0.0) {
            var1++;
         }
      }

      for (int var4 = 0; var4 < splats.size() && var1 > 104; var4++) {
         w.y var5 = splats.get(var4);
         if (var5.hurry < 0.0) {
            var5.hurry = clock;
            var1--;
         }
      }
   }

   public static void previewHit(class_1309 var0, class_243 var1, boolean var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (var3 != null) {
         class_243 var4 = strike(var0.method_5829(), var1, var0.method_5829().method_1005());
         double var5 = var4.field_1352 - var1.field_1352;
         double var7 = var4.field_1350 - var1.field_1350;
         double var9 = Math.max(Math.sqrt(var5 * var5 + var7 * var7), 0.001);
         splash(var3, var0, var4, var5 / var9, var7 / var9, 1.0F, var2 ? 1.3F : 1.0F);
      }
   }

   public static void previewKill(class_1309 var0, class_243 var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (var2 != null) {
         class_243 var3 = var0.method_5829().method_1005();
         double var4 = var3.field_1352 - var1.field_1352;
         double var6 = var3.field_1350 - var1.field_1350;
         double var8 = Math.max(Math.sqrt(var4 * var4 + var6 * var6), 0.001);
         finish(var2, var0, var3, var4 / var8, var6 / var8);
      }
   }

   public static void clear() {
      splats.clear();
      drops.clear();
      attacks.clear();
      splashed.clear();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      class_638 var3 = var2.field_1687;
      String var4 = var1[0];
      switch (var4) {
         case "hit":
            if (var3 != null) {
               devHit(var2, var3, var1.length > 1 && var1[1].equals("crit"));
            }
            break;
         case "pile":
            int var10 = var1.length > 1 ? Integer.parseInt(var1[1]) : 8;

            for (int var7 = 0; var7 < var10 && var3 != null; var7++) {
               devHit(var2, var3, false);
            }
            break;
         case "demo":
            demo = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "freeze":
            frozen = true;
            break;
         case "age":
            double var6 = var1.length > 1 ? Double.parseDouble(var1[1]) : 1.0;

            for (w.y var9 : splats) {
               var9.born -= var6;
            }
            break;
         case "unfreeze":
            frozen = false;
            break;
         case "clear":
            clear();
            break;
         case "timing":
            q.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER.info("Hit splash: {} splats, {} droplets, clock {}", new Object[]{splats.size(), drops.size(), String.format("%.2f", clock)});
      }
   }

   private static void devHit(class_310 var0, class_638 var1, boolean var2) {
      class_746 var3 = var0.field_1724;
      if (var3 != null) {
         class_1309 var4 = null;
         if (var0.field_1765 instanceof class_3966 var5 && var5.method_17782() instanceof class_1309 var6) {
            var4 = var6;
         } else {
            double var16 = 64.0;

            for (class_1297 var10 : var1.method_18112()) {
               if (var10 instanceof class_1309 var11 && var10 != var3 && !(var10 instanceof class_1531) && var10.method_5858(var3) < var16) {
                  var16 = var10.method_5858(var3);
                  var4 = var11;
               }
            }
         }

         if (var4 != null) {
            class_243 var13 = var3.method_33571();
            class_243 var14 = strike(var4.method_5829(), var13, var4.method_5829().method_1005());
            double var17 = var14.field_1352 - var13.field_1352;
            double var18 = var14.field_1350 - var13.field_1350;
            double var19 = Math.max(Math.sqrt(var17 * var17 + var18 * var18), 0.001);
            splash(var1, var4, var14, var17 / var19, var18 / var19, 1.0F, var2 ? 1.3F : 1.0F);
            splashed.put(var4.method_5628(), clock);
            attacks.put(var4.method_5628(), new w.k(clock, var14.method_1020(var4.method_73189()), var13, 1.0F, var2));
         }
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private record k(double at, class_243 offset, class_243 eye, float charge, boolean crit) {
   }

   static final class m {
      static final float FLASH = 0.16F;
      double x;
      double y;
      double z;
      double vx;
      double vy;
      double vz;
      final float radius;
      final float strength;
      final boolean burst;
      double born;
      boolean landed;

      m(double var1, double var3, double var5, double var7, double var9, double var11, float var13, float var14, boolean var15) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.vx = var7;
         this.vy = var9;
         this.vz = var11;
         this.radius = var13;
         this.strength = var14;
         this.burst = var15;
      }
   }

   static final class y {
      final double x;
      final double y;
      final double z;
      final float size;
      final float cos;
      final float sin;
      final int tile;
      final boolean pool;
      final float strength;
      double born;
      float flare;
      double flaredAt;
      double hurry = -1.0;

      y(double var1, double var3, double var5, float var7, float var8, int var9, boolean var10, boolean var11, float var12) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.size = var7;
         this.cos = (float)Math.cos(var8);
         this.sin = (float)Math.sin(var8);
         this.tile = var9 + (var10 ? 8 : 0);
         this.pool = var11;
         this.strength = var12;
      }

      float flare(double var1) {
         return this.flare * (float)Math.exp(-(var1 - this.flaredAt) / 0.9F);
      }

      float life(double var1, float var3) {
         float var4 = (float)((var1 - this.born) / var3);
         if (this.hurry >= 0.0) {
            var4 = Math.max(var4, 0.7F) + (float)(var1 - this.hurry) / 0.5F * 0.3F;
         }

         return var4;
      }

      float heat(double var1, float var3) {
         float var4 = (float)(var1 - this.born);
         float var5 = this.life(var1, var3);
         float var6 = 0.32F + 0.68F * (float)Math.exp(-var4 / 1.3F) + this.flare(var1);
         return var6 * this.strength * (this.pool ? 1.0F : 0.45F) * (1.0F - w.smoothstep(0.55F, 1.0F, var5));
      }
   }
}
