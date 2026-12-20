package dev.uwuclient.e_;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_5498;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class n {
   static final int MAX_BLOOMS = 64;
   private static final float WET = 2.4F;
   private static final double BRUSH_STEP = 1.0;
   private static final double OTHERS_STEP = 1.25;
   private static final double OTHERS_RANGE = 64.0;
   private static final double FALL_LEAST = 1.2;
   static final x PAINT = new x();
   static final List<n.d> blooms = new ArrayList<>();
   static double clock;
   private static long lastFrame;
   private static boolean framed;
   static final Matrix4f viewProj = new Matrix4f();
   static final Matrix4f inverse = new Matrix4f();
   static float focal;
   static double camX;
   static double camY;
   static double camZ;
   static boolean shaders;
   static boolean visible;
   static float flood;
   static float far = 256.0F;
   static float sky;
   private static class_638 lastLevel;
   private static boolean brushed;
   private static double brushX;
   private static double brushY;
   private static double brushZ;
   private static double brushAt;
   private static boolean grounded = true;
   private static double peak;
   private static final Int2ObjectMap<n.m> walkers = new Int2ObjectOpenHashMap();
   private static boolean frozen;
   private static boolean floodHeld;
   private static boolean brushOff;
   private static boolean watchAll;
   static int debug;
   static int[] devTone;
   private static String lastError;

   private n() {
   }

   static void onEnable() {
      if (!visible) {
         visible = true;
         flood = far + 32.0F;
      }

      brushed = false;
   }

   public static void onBlast(class_243 var0, float var1) {
      class_310 var2 = class_310.method_1551();
      e var3 = y.CHROMA;
      if (var3.enabled()
         && var3.splashes.enabled()
         && var2.field_1687 != null
         && var2.field_1724 != null
         && !(var2.field_1724.method_73189().method_1025(var0) > 4096.0)) {
         double var4 = ground(var2.field_1687, var0.method_1031(0.0, 0.5, 0.0), var1 + 4.0);
         splash(var0.field_1352, Double.isNaN(var4) ? var0.field_1351 : var4, var0.field_1350, var3.brush.floatValue(), Math.clamp(var1 / 2.0F, 1.2F, 2.6F));
      }
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      class_310 var2 = class_310.method_1551();
      e var3 = y.CHROMA;
      if (var0 == var2.field_1724 && var3.enabled() && var3.splashes.enabled() && var1 instanceof class_1309 && var2.field_1687 != null) {
         double var4 = var1.method_24828() ? var1.method_23318() : ground(var2.field_1687, var1.method_73189(), 6.0);
         splash(var1.method_23317(), Double.isNaN(var4) ? var1.method_23318() : var4, var1.method_23321(), var3.brush.floatValue() * 0.55F, 1.0F);
      }
   }

   static void splash(double var0, double var2, double var4, float var6, float var7) {
      ThreadLocalRandom var8 = ThreadLocalRandom.current();
      float var9 = var6 * var7;
      spawn(new n.d(var0, var2, var4, var9, 0.34F + 0.035F * var9, 1.0F, clock));
      int var10 = 4 + Math.round(3.0F * var7);

      for (int var11 = 0; var11 < var10; var11++) {
         double var12 = var8.nextDouble() * Math.PI * 2.0;
         float var14 = var9 * (0.95F + 0.6F * var8.nextFloat());
         float var15 = Math.max(var9 * (0.12F + 0.14F * var8.nextFloat()), 0.8F);
         spawn(
            new n.d(
               var0 + Math.cos(var12) * var14,
               var2,
               var4 + Math.sin(var12) * var14,
               var15,
               0.22F + 0.05F * var15,
               1.0F,
               clock + 0.05 + 0.18 * var8.nextDouble()
            )
         );
      }
   }

   private static void spawn(n.d var0) {
      if (blooms.size() >= 64) {
         n.d var1 = blooms.removeFirst();
         if (!var1.painted) {
            PAINT.paint(var1.x, var1.y, var1.z, var1.radiusAt(clock), tick(), memoryTicks());
         }
      }

      blooms.add(var0);
   }

   private static void brush(class_310 var0, class_638 var1) {
      class_746 var2 = var0.field_1724;
      if (var2 != null && !var2.method_7325() && !brushOff) {
         e var3 = y.CHROMA;
         float var4 = var3.brush.floatValue();
         double var5 = var2.method_23318();
         boolean var7 = var2.method_24828();
         if (!var7) {
            peak = grounded ? var5 : Math.max(peak, var5);
         } else if (!grounded && brushed) {
            double var8 = peak - var5;
            if (var8 >= 1.2 && var3.splashes.enabled() && !var2.method_5799()) {
               splash(var2.method_23317(), var5, var2.method_23321(), var4, (float)Math.clamp(1.05 + var8 / 8.0, 1.1, 1.8));
            }
         }

         grounded = var7;
         double var26 = var7 ? var5 : ground(var1, var2.method_73189(), 20.0);
         if (!Double.isNaN(var26)) {
            class_243 var10 = var2.method_18798();
            double var11 = var2.method_23317() + var10.field_1352 * 3.0;
            double var13 = var2.method_23321() + var10.field_1350 * 3.0;
            double var15 = var11 - brushX;
            double var17 = var26 - brushY;
            double var19 = var13 - brushZ;
            boolean var21 = var15 * var15 + var17 * var17 + var19 * var19 >= 1.0;
            int var22 = var3.memorySeconds();
            double var23 = var22 == 0 ? 60.0 : Math.min(var22 * 0.25, 8.0);
            if (!brushed || var21 || clock - brushAt > var23) {
               float var25 = 0.45F + 0.06F * var4;
               if (!brushed) {
                  spawn(new n.d(var11, var26, var13, var4 * 1.3F, var25 * 1.3F, 1.0F, clock));
               } else {
                  spawn(new n.d(var11, var26, var13, var4, var25, var21 ? 0.35F : 0.0F, clock));
               }

               brushed = true;
               brushX = var11;
               brushY = var26;
               brushZ = var13;
               brushAt = clock;
            }
         }
      }
   }

   private static void others(class_310 var0, class_638 var1) {
      e var2 = y.CHROMA;
      if ((var2.others.enabled() || watchAll) && var0.field_1724 != null) {
         int var3 = 0;
         if (watchAll) {
            for (class_1297 var5 : var1.method_18112()) {
               if (var5 instanceof class_1309 var6 && var5 != var0.field_1724) {
                  watch(var0.field_1724, var6, var2);
                  var3++;
               }
            }
         } else {
            for (class_742 var9 : var1.method_18456()) {
               if (var9 != var0.field_1724) {
                  watch(var0.field_1724, var9, var2);
                  var3++;
               }
            }
         }

         if (walkers.size() > var3) {
            walkers.values().removeIf(var0x -> !var0x.seen);
         }

         ObjectIterator var8 = walkers.values().iterator();

         while (var8.hasNext()) {
            n.m var10 = (n.m)var8.next();
            var10.seen = false;
         }
      } else {
         walkers.clear();
      }
   }

   private static void watch(class_746 var0, class_1309 var1, e var2) {
      n.m var3 = (n.m)walkers.get(var1.method_5628());
      if (var3 == null) {
         var3 = new n.m();
         var3.x = var1.method_23317();
         var3.y = var1.method_23318();
         var3.z = var1.method_23321();
         walkers.put(var1.method_5628(), var3);
      }

      var3.seen = true;
      if (var1.field_6012 != var3.tick) {
         var3.tick = var1.field_6012;
         boolean var4 = var1.method_5756(var0) || var1.method_7325() || var1.method_5765() || var1.method_5858(var0) > 4096.0;
         boolean var5 = var1.method_24828();
         double var6 = var1.method_23317();
         double var8 = var1.method_23318();
         double var10 = var1.method_23321();
         float var12 = var2.brush.floatValue() * 0.7F;
         if (!var5) {
            var3.peak = var3.grounded ? var8 : Math.max(var3.peak, var8);
         } else if (!var3.grounded && !var4 && var3.peak - var8 >= 1.2 && var2.splashes.enabled() && !var1.method_5799()) {
            splash(var6, var8, var10, var12, 1.1F);
         }

         var3.grounded = var5;
         double var13 = var6 - var3.x;
         double var15 = var8 - var3.y;
         double var17 = var10 - var3.z;
         if (var5 && !var4 && var13 * var13 + var15 * var15 + var17 * var17 >= 1.5625) {
            spawn(new n.d(var6, var8, var10, var12, 0.4F + 0.06F * var12, 0.3F, clock));
            var3.x = var6;
            var3.y = var8;
            var3.z = var10;
         }
      }
   }

   private static double ground(class_638 var0, class_243 var1, double var2) {
      class_3965 var4 = var0.method_17742(
         new class_3959(var1, var1.method_1031(0.0, -var2, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
      );
      return var4.method_17783() == class_240.field_1332 ? var4.method_17784().field_1351 : Double.NaN;
   }

   private static void settle() {
      int var0 = tick();
      int var1 = memoryTicks();
      Iterator var2 = blooms.iterator();

      while (var2.hasNext()) {
         n.d var3 = (n.d)var2.next();
         double var4 = clock - var3.born;
         if (!var3.painted && var4 >= var3.grow) {
            PAINT.paint(var3.x, var3.y, var3.z, var3.radius, var0, var1);
            var3.painted = true;
         }

         if (var3.painted && var4 >= 2.4F) {
            var2.remove();
         }
      }
   }

   static void forget() {
      blooms.clear();
      walkers.clear();
      PAINT.clear();
      brushed = false;
      grounded = true;
      sky = 0.0F;
   }

   static int tick() {
      return (int)Math.floor(clock * 8.0);
   }

   static int memoryTicks() {
      return y.CHROMA.memorySeconds() * 8;
   }

   static int fadeTicks() {
      int var0 = y.CHROMA.memorySeconds();
      float var1 = var0 == 0 ? 1.0F : Math.clamp(var0 * 0.3F, 4.0F, 40.0F);
      return Math.round(var1 * 8.0F);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      if (!B0.m38()) {
         class_310 var3 = class_310.method_1551();
         framed = (visible || y.CHROMA.enabled()) && !var3.field_1773.method_35765();
         if (framed) {
            viewProj.set(var2).mul(var1);
            viewProj.invert(inverse);
            focal = var2.m11();
            class_243 var4 = var0.method_71156();
            camX = var4.field_1352;
            camY = var4.field_1351;
            camZ = var4.field_1350;
            shaders = B0.m39();
            if (shaders) {
               h.want();
            }
         }
      }
   }

   private static void keepDepth(boolean var0) {
      if (framed && visible && y.CHROMA.living.enabled() && !B0.m38()) {
         try {
            z.keepDepth(var0);
         } catch (Throwable var2) {
            fail(var2);
         }
      }
   }

   public static void render() {
      if (!B0.m38()) {
         boolean var0 = framed;
         framed = false;
         class_310 var1 = class_310.method_1551();
         class_638 var2 = var1.field_1687;
         e var3 = y.CHROMA;
         far = var1.field_1690.method_38521() * 16.0F + 48.0F;
         if (var2 != lastLevel) {
            lastLevel = var2;
            forget();
            if (var3.enabled()) {
               visible = true;
               flood = far + 32.0F;
            }
         }

         long var4 = System.nanoTime();
         float var6 = lastFrame == 0L ? 0.0F : Math.min((float)(var4 - lastFrame) / 1.0E9F, 0.1F);
         lastFrame = var4;
         if (var0 && var2 != null) {
            boolean var7 = !frozen && !var1.method_1493();
            if (var7) {
               clock += var6;
               move(var3.enabled(), var6);
            }

            if (visible) {
               PAINT.setFade(fadeTicks());
               if (var7 && var3.enabled()) {
                  brush(var1, var2);
                  others(var1, var2);
               }

               settle();
               PAINT.follow(camX, camZ);
               PAINT.sweep(tick(), memoryTicks(), 16, camX, camZ);
               skyColour(var6);

               try {
                  z.draw(var1);
               } catch (Throwable var9) {
                  fail(var9);
               }
            }
         } else {
            if (!var3.enabled() && visible) {
               visible = false;
               forget();
            }

            lastFrame = 0L;
         }
      }
   }

   private static void move(boolean var0, float var1) {
      if (!floodHeld) {
         if (var0) {
            if (!visible) {
               visible = true;
               flood = far + 32.0F;
            }

            flood = Math.max(0.0F, flood - var1 * (10.0F + flood * 1.7F));
         } else if (visible) {
            flood = flood + var1 * (10.0F + flood * 1.9F);
            if (flood > far + 48.0F) {
               visible = false;
               forget();
            }
         }
      }
   }

   private static void skyColour(float var0) {
      int var1 = tick();
      float var2 = 0.0F;
      int var3 = 0;
      double var4 = camY - 1.6;

      for (int var6 = 1; var6 <= 4; var6++) {
         double var7 = var6 * var6 * 2.5;

         for (int var9 = 0; var9 < 12; var9++) {
            double var10 = (var9 + var6 * 0.5) * Math.PI / 6.0;
            var2 += PAINT.colour((int)Math.floor(camX + Math.cos(var10) * var7), (int)Math.floor(camZ + Math.sin(var10) * var7), var4, var1);
            var3++;
         }
      }

      float var12 = Math.max(var2 / var3 * 0.8F, smoothstep(far * 0.55F, far, flood));
      sky = sky + (var12 - sky) * (1.0F - (float)Math.exp(-var0 / 0.8F));
   }

   private static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client chroma failed", var0);
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void path(class_638 var0, class_746 var1, float var2, float var3) {
      double var4 = Math.toRadians(var1.method_36454());
      double var6 = -Math.sin(var4);
      double var8 = Math.cos(var4);

      for (float var10 = 0.0F; var10 <= var2; var10++) {
         double var11 = Math.sin(var10 / 7.0) * 3.5;
         double var13 = var1.method_23317() + var6 * var10 - var8 * var11;
         double var15 = var1.method_23321() + var8 * var10 + var6 * var11;
         double var17 = ground(var0, new class_243(var13, var1.method_23318() + 24.0, var15), 60.0);
         if (!Double.isNaN(var17)) {
            PAINT.paint(var13, var17, var15, var3, tick(), memoryTicks());
         }
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      float var4 = y.CHROMA.brush.floatValue();
      String var5 = var1[0];
      switch (var5) {
         case "bloom":
            if (var3 != null) {
               float var7 = var1.length > 1 ? Float.parseFloat(var1[1]) : var4;
               spawn(new n.d(var3.method_23317(), var3.method_23318(), var3.method_23321(), var7, 0.45F + 0.06F * var7, 1.0F, clock));
            }
            break;
         case "splash":
            if (var3 != null) {
               splash(var3.method_23317(), var3.method_23318(), var3.method_23321(), var4, var1.length > 1 ? Float.parseFloat(var1[1]) : 1.4F);
            }
            break;
         case "path":
            if (var3 != null && var2.field_1687 != null) {
               path(var2.field_1687, var3, var1.length > 1 ? Float.parseFloat(var1[1]) : 40.0F, var1.length > 2 ? Float.parseFloat(var1[2]) : var4);
            }
            break;
         case "paint":
            if (var3 != null) {
               PAINT.paint(
                  var3.method_23317(), var3.method_23318(), var3.method_23321(), var1.length > 1 ? Float.parseFloat(var1[1]) : 12.0F, tick(), memoryTicks()
               );
            }
            break;
         case "freeze":
            frozen = true;
            break;
         case "unfreeze":
            frozen = false;
            break;
         case "flood":
            floodHeld = var1.length > 1;
            if (floodHeld) {
               visible = true;
               flood = Float.parseFloat(var1[1]);
            }
            break;
         case "brush":
            brushOff = var1.length > 1 && !Boolean.parseBoolean(var1[1]);
            break;
         case "watchall":
            watchAll = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "tone":
            devTone = var1.length < 4 ? null : new int[]{Integer.parseInt(var1[1], 16), Integer.parseInt(var1[2], 16), Integer.parseInt(var1[3], 16)};
            break;
         case "debug":
            debug = var1.length > 1 ? Integer.parseInt(var1[1]) : 0;
            break;
         case "view":
            var2.field_1690
               .method_31043(
                  var1.length > 1 && var1[1].equals("back")
                     ? class_5498.field_26665
                     : (var1.length > 1 && var1[1].equals("front") ? class_5498.field_26666 : class_5498.field_26664)
               );
            break;
         case "clear":
            forget();
            break;
         case "timing":
            z.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER
               .info(
                  "Chroma: visible {}, flood {} (far {}), sky {}, {} blooms, {} regions, clock {}, {} walkers",
                  new Object[]{
                     visible,
                     String.format(Locale.ROOT, "%.1f", flood),
                     far,
                     String.format(Locale.ROOT, "%.2f", sky),
                     blooms.size(),
                     PAINT.regionCount(),
                     String.format(Locale.ROOT, "%.2f", clock),
                     walkers.size()
                  }
               );
      }
   }

   static {
      WorldRenderEvents.BEFORE_ENTITIES.register((BeforeEntities)var0 -> keepDepth(false));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> keepDepth(true));
   }

   static final class d {
      final double x;
      final double y;
      final double z;
      final float radius;
      final float grow;
      final float wet;
      final double born;
      boolean painted;

      d(double var1, double var3, double var5, float var7, float var8, float var9, double var10) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.radius = var7;
         this.grow = var8;
         this.wet = var9;
         this.born = var10;
      }

      float radiusAt(double var1) {
         double var3 = var1 - this.born;
         if (var3 <= 0.0) {
            return 0.0F;
         } else {
            float var5 = (float)Math.min(var3 / this.grow, 1.0);
            float var6 = 1.0F - var5;
            return this.radius * (1.0F - var6 * var6 * var6);
         }
      }

      float wetAt(double var1) {
         double var3 = var1 - this.born;
         return var3 < 0.0 ? 0.0F : this.wet * (1.0F - n.smoothstep(0.84000003F, 2.4F, (float)var3));
      }
   }

   private static final class m {
      double x;
      double y;
      double z;
      boolean grounded = true;
      boolean seen;
      double peak;
      int tick = -1;
   }
}
