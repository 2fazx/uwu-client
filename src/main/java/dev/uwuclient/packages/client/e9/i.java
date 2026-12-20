package dev.uwuclient.packages.client.e9;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.qo;
import dev.uwuclient.e9.d;
import dev.uwuclient.e9.z;
import dev.uwuclient.eb.y;
import dev.uwuclient.f.h;
import dev.uwuclient.packages.client.oj.o;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class i {
   static final int MAX_WAVES = 48;
   static final int GRID = 64;
   private static final double FALL_LEAST = 0.6;
   private static final double FALL_MOST = 6.0;
   private static final double STEP_DISTANCE = 1.6666666666666667;
   private static final double OTHERS_RANGE = 48.0;
   static final List<d.h> waves = new ArrayList<>();
   private static final v GROUND = new v();
   private static final Int2ObjectMap<i.f> footings = new Int2ObjectOpenHashMap();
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
   static boolean shaders;
   static int originX;
   static int originZ;
   static int baseY;
   static final float[] tops = new float[4096];
   static final float[] sinks = new float[4096];
   static final float[] shines = new float[4096];
   static final float[] hues = new float[4096];
   private static final float[] weights = new float[4096];
   static int boxX0 = 64;
   static int boxZ0 = 64;
   static int boxX1 = -1;
   static int boxZ1 = -1;
   static float deepest;
   static float highest;
   static boolean moving;
   private static double frozenAge = -1.0;
   private static boolean demo;
   private static double lastDemo;
   private static float demoFall = 3.0F;
   private static boolean watchAll;
   private static String lastError;

   private i() {
   }

   public static void onLand(class_1297 var0, double var1) {
      class_310 var3 = class_310.method_1551();
      if (var0 == var3.field_1724 && y.SHOCKWAVE.enabled() && !var0.method_7325()) {
         land(var0.method_23317(), var0.method_23318(), var0.method_23321(), var1);
      }
   }

   public static void onStep(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 == var1.field_1724 && var0.method_24828() && y.SHOCKWAVE.enabled() && y.SHOCKWAVE.steps.enabled() && !var0.method_7325()) {
         step(var0.method_23317(), var0.method_23318(), var0.method_23321());
      }
   }

   public static void onBlast(class_243 var0, float var1) {
      class_310 var2 = class_310.method_1551();
      z var3 = y.SHOCKWAVE;
      if (var3.enabled()
         && var3.blasts.enabled()
         && var2.field_1687 != null
         && var2.field_1724 != null
         && !(var2.field_1724.method_73189().method_1025(var0) > 2304.0)) {
         double var4 = ground(var2.field_1687, var0, var1 + 2.0);
         if (!Double.isNaN(var4)) {
            float var6 = Math.clamp(var1 / 4.0F, 0.5F, 1.6F);
            spawn(
               new d.h(
                  var0.field_1352,
                  var0.field_1350,
                  var4,
                  clock,
                  var3.size.floatValue() * (5.0F + 5.0F * var6),
                  var3.strength.floatValue() * (0.2F + 0.09F * var6),
                  hue(),
                  2
               )
            );
         }
      }
   }

   static void land(double var0, double var2, double var4, double var6) {
      if (!(var6 < 0.6)) {
         z var8 = y.SHOCKWAVE;
         float var9 = (float)Math.clamp((var6 - 0.6) / 5.4, 0.0, 1.0);
         float var10 = var8.size.floatValue() * (3.4F + 7.0F * var9);
         float var11 = var8.strength.floatValue() * (0.16F + 0.14F * var9);
         spawn(new d.h(var0, var4, var2, clock, var10, var11, hue(), 0));
      }
   }

   static void step(double var0, double var2, double var4) {
      spawn(new d.h(var0, var4, var2, clock, 1.25F, y.SHOCKWAVE.strength.floatValue() * 0.07F, hue(), 1));
   }

   public static void previewLand(class_1309 var0, double var1) {
      land(var0.method_23317(), var0.method_23318(), var0.method_23321(), var1);
   }

   public static void previewStep(class_1309 var0, double var1, double var3) {
      step(var0.method_23317() + var1, var0.method_23318(), var0.method_23321() + var3);
   }

   public static void previewBlast(class_1309 var0, double var1, double var3) {
      z var5 = y.SHOCKWAVE;
      spawn(
         new d.h(
            var0.method_23317() + var1,
            var0.method_23321() + var3,
            var0.method_23318(),
            clock,
            var5.size.floatValue() * 10.0F,
            var5.strength.floatValue() * 0.29F,
            hue(),
            2
         )
      );
   }

   private static void spawn(d.h var0) {
      if (waves.size() >= 48) {
         waves.removeFirst();
      }

      waves.add(var0);
   }

   private static float hue() {
      return ThreadLocalRandom.current().nextFloat();
   }

   private static double ground(class_638 var0, class_243 var1, double var2) {
      class_3965 var4 = var0.method_17742(
         new class_3959(var1, var1.method_1031(0.0, -var2, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
      );
      return var4.method_17783() == class_240.field_1332 && var4.method_17780() == class_2350.field_11036 ? var4.method_17784().field_1351 : Double.NaN;
   }

   private static void watchOthers(class_310 var0, class_638 var1) {
      z var2 = y.SHOCKWAVE;
      if ((var2.others.enabled() || watchAll) && var0.field_1724 != null) {
         int var3 = 0;
         if (watchAll) {
            for (class_1297 var5 : var1.method_18112()) {
               if (var5 instanceof class_1309 var6 && var5 != var0.field_1724) {
                  watch(var0.field_1724, var6, var2.steps.enabled());
                  var3++;
               }
            }
         } else {
            for (class_742 var9 : var1.method_18456()) {
               if (var9 != var0.field_1724) {
                  watch(var0.field_1724, var9, var2.steps.enabled());
                  var3++;
               }
            }
         }

         if (footings.size() > var3) {
            footings.values().removeIf(var0x -> !var0x.seen);
         }

         ObjectIterator var8 = footings.values().iterator();

         while (var8.hasNext()) {
            i.f var10 = (i.f)var8.next();
            var10.seen = false;
         }
      } else {
         footings.clear();
      }
   }

   private static void watch(class_746 var0, class_1309 var1, boolean var2) {
      i.f var3 = (i.f)footings.get(var1.method_5628());
      if (var3 == null) {
         footings.put(var1.method_5628(), new i.f(var1));
      } else {
         var3.seen = true;
         if (var1.field_6012 != var3.tick) {
            var3.tick = var1.field_6012;
            double var4 = var1.method_23317();
            double var6 = var1.method_23318();
            double var8 = var1.method_23321();
            boolean var10 = var1.method_24828();
            boolean var11 = var1.method_5756(var0)
               || var1.method_7325()
               || var1.method_5765()
               || var1.method_5799()
               || var1.method_6128()
               || var1.method_5858(var0) > 2304.0;
            if (!var10) {
               var3.peak = var3.grounded ? var6 : Math.max(var3.peak, var6);
               var3.walked = 0.0;
            } else if (!var3.grounded) {
               if (!var11) {
                  land(var4, var6, var8, var3.peak - var6);
               }

               var3.walked = 0.0;
            } else {
               double var12 = var4 - var3.x;
               double var14 = var8 - var3.z;
               var3.walked = var3.walked + Math.sqrt(var12 * var12 + var14 * var14);
               if (var3.walked > 1.6666666666666667) {
                  var3.walked--;
                  if (var2 && !var11) {
                     step(var4, var6, var8);
                  }
               }
            }

            var3.grounded = var10;
            var3.x = var4;
            var3.z = var8;
         }
      }
   }

   public static void clear() {
      waves.clear();
      footings.clear();
      GROUND.clear();
      moving = false;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = y.SHOCKWAVE.enabled();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         focal = var2.m11();
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         fog = var3;
         shaders = o.inUse();
         if (shaders && !waves.isEmpty()) {
            h.want();
         }
      }
   }

   public static void render(boolean var0) {
      if (var0 == cyberspace() && !dev.uwuclient.packages.client.qs.f.capturing()) {
         boolean var1 = framed;
         framed = false;
         class_310 var2 = class_310.method_1551();
         class_638 var3 = var2.field_1687;
         if (var3 != lastLevel) {
            lastLevel = var3;
            clear();
         }

         if (var1 && var3 != null) {
            long var4 = System.nanoTime();
            float var6 = lastFrame == 0L ? 0.0F : Math.min((float)(var4 - lastFrame) / 1.0E9F, 0.1F);
            lastFrame = var4;
            if (frozenAge < 0.0 && !var2.method_1493()) {
               clock += var6;
            }

            watchOthers(var2, var3);
            if (demo && var2.field_1724 != null && frozenAge < 0.0 && clock - lastDemo > 2.4) {
               lastDemo = clock;
               land(var2.field_1724.method_23317(), var2.field_1724.method_23318(), var2.field_1724.method_23321(), demoFall);
            }

            double var7 = clock;
            waves.removeIf(var2x -> !var2x.alive(var7));
            if (waves.isEmpty()) {
               moving = false;
            } else {
               GROUND.tick(var4);

               try {
                  build(var3, var7);
                  if (moving) {
                     dev.uwuclient.packages.client.e9.f.draw(var2);
                  }
               } catch (Throwable var11) {
                  String var10 = var11.toString();
                  if (!var10.equals(lastError)) {
                     lastError = var10;
                     qo.LOGGER.error("uwu client shockwave failed", var11);
                  }
               }
            }
         } else {
            if (!waves.isEmpty() || !footings.isEmpty()) {
               clear();
            }

            lastFrame = 0L;
         }
      }
   }

   private static boolean cyberspace() {
      dev.uwuclient.eb.v var0 = y.byId("cyberspace");
      return var0 != null && var0.enabled();
   }

   static void build(class_638 var0, double var1) {
      int var3 = (int)Math.floor(camX);
      int var4 = (int)Math.floor(camZ);
      originX = var3 - 32;
      originZ = var4 - 32;
      baseY = (int)Math.floor(camY);

      for (int var5 = boxZ0; var5 <= boxZ1; var5++) {
         int var6 = var5 * 64;
         Arrays.fill(tops, var6 + boxX0, var6 + boxX1 + 1, Float.NaN);
         Arrays.fill(sinks, var6 + boxX0, var6 + boxX1 + 1, 0.0F);
         Arrays.fill(shines, var6 + boxX0, var6 + boxX1 + 1, 0.0F);
         Arrays.fill(hues, var6 + boxX0, var6 + boxX1 + 1, 0.0F);
         Arrays.fill(weights, var6 + boxX0, var6 + boxX1 + 1, 0.0F);
      }

      boxZ0 = 64;
      boxX0 = 64;
      boxZ1 = -1;
      boxX1 = -1;

      for (d.h var27 : waves) {
         float var7 = var27.extent() + 1.0F;
         int var8 = Math.max((int)Math.floor(var27.x - var7) - originX, 0);
         int var9 = Math.min((int)Math.floor(var27.x + var7) - originX, 63);
         int var10 = Math.max((int)Math.floor(var27.z - var7) - originZ, 0);
         int var11 = Math.min((int)Math.floor(var27.z + var7) - originZ, 63);
         if (var8 <= var9 && var10 <= var11) {
            boxX0 = Math.min(boxX0, var8);
            boxZ0 = Math.min(boxZ0, var10);
            boxX1 = Math.max(boxX1, var9);
            boxZ1 = Math.max(boxZ1, var11);

            for (int var12 = var10; var12 <= var11; var12++) {
               int var13 = originZ + var12;

               for (int var14 = var8; var14 <= var9; var14++) {
                  int var15 = originX + var14;
                  int var16 = var12 * 64 + var14;
                  float var17 = tops[var16];
                  if (Float.isNaN(var17)) {
                     var17 = GROUND.top(var0, var15, var13, var27.floor);
                     if (Float.isNaN(var17)) {
                        continue;
                     }

                     tops[var16] = var17;
                  }

                  double var18 = var15 + 0.5;
                  double var20 = var13 + 0.5;
                  float var22 = d.sink(var27, var18, var20, var17, var1);
                  float var23 = d.shine(var27, var18, var20, var17, var1);
                  sinks[var16] = sinks[var16] + var22;
                  shines[var16] = shines[var16] + var23;
                  float var24 = Math.abs(var22) + var23 * 0.05F;
                  if (var24 > weights[var16]) {
                     weights[var16] = var24;
                     hues[var16] = d.turn(var27, var18, var20);
                  }
               }
            }
         }
      }

      deepest = 0.0F;
      highest = 0.0F;
      moving = false;
      if (boxX1 >= boxX0) {
         for (int var26 = boxZ0; var26 <= boxZ1; var26++) {
            for (int var28 = boxX0; var28 <= boxX1; var28++) {
               int var29 = var26 * 64 + var28;
               float var30 = Math.clamp(sinks[var29], -0.25F, 0.45F);
               sinks[var29] = var30;
               shines[var29] = Math.min(shines[var29], 1.0F);
               deepest = Math.max(deepest, var30);
               highest = Math.max(highest, -var30);
               if (Math.abs(var30) > 0.0015F || shines[var29] > 0.01F) {
                  moving = true;
               }
            }
         }
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      String var4 = var1[0];
      switch (var4) {
         case "land":
            if (var3 != null) {
               land(var3.method_23317(), var3.method_23318(), var3.method_23321(), var1.length > 1 ? Double.parseDouble(var1[1]) : 3.0);
            }
            break;
         case "step":
            if (var3 != null) {
               step(var3.method_23317(), var3.method_23318(), var3.method_23321());
            }
            break;
         case "blast":
            if (var3 != null) {
               onBlast(
                  var3.method_73189().method_1019(var3.method_5828(1.0F).method_18805(4.0, 0.0, 4.0)).method_1031(0.0, 0.5, 0.0),
                  var1.length > 1 ? Float.parseFloat(var1[1]) : 4.0F
               );
            }
            break;
         case "demo":
            demo = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            if (var1.length > 2) {
               demoFall = Float.parseFloat(var1[2]);
            }
            break;
         case "freeze":
            frozenAge = var1.length > 1 ? Double.parseDouble(var1[1]) : 0.25;
            if (!waves.isEmpty()) {
               clock = waves.getLast().born + frozenAge;
            }
            break;
         case "unfreeze":
            frozenAge = -1.0;
            break;
         case "watchall":
            watchAll = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "timing":
            dev.uwuclient.packages.client.e9.f.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         case "clear":
            clear();
            break;
         default:
            qo.LOGGER
               .info(
                  "Shockwave: {} waves, {} others watched, clock {}, frozen at {}, sink {} / rise {}, shaders {}",
                  new Object[]{
                     waves.size(),
                     footings.size(),
                     String.format(Locale.ROOT, "%.2f", clock),
                     frozenAge,
                     String.format(Locale.ROOT, "%.3f", deepest),
                     String.format(Locale.ROOT, "%.3f", highest),
                     shaders
                  }
               );
      }
   }

   static {
      Arrays.fill(tops, Float.NaN);
   }

   private static final class f {
      double x;
      double z;
      double peak;
      double walked;
      boolean grounded;
      int tick;
      boolean seen = true;

      f(class_1309 var1) {
         this.x = var1.method_23317();
         this.z = var1.method_23321();
         this.peak = var1.method_23318();
         this.grounded = var1.method_24828();
         this.tick = var1.field_6012;
      }

}
}
