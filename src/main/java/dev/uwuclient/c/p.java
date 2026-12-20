package dev.uwuclient.c;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;
import java.util.OptionalLong;
import net.minecraft.class_1041;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2622;
import net.minecraft.class_2623;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import org.joml.Matrix4fc;

public final class p {
   public static final t PLACEMENTS = new t();
   static final x FRAME = new x();
   private static final s BATCH = new s();
   private static boolean framed;
   private static boolean shaders;
   private static boolean wasActive;
   private static long lastFrame;
   private static double clock;
   private static String lastError;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private p() {
   }

   public static void init() {
      e.init();
      c.init();
   }

   public static void blockChanged(class_2338 var0, class_2680 var1) {
      c.blockChanged(var0, var1);
      h.blockChanged(var0, var1);
   }

   public static void chunkPacket(class_2672 var0) {
      h.chunk(var0);
   }

   public static void blockEntityPacket(class_2622 var0) {
      h.update(var0);
   }

   public static void blockEventPacket(class_2623 var0) {
      h.event(var0);
   }

   public static void forgetPacket(class_2666 var0) {
      h.forget(var0.comp_1726());
   }

   private static boolean active() {
      return PLACEMENTS.active(System.nanoTime()) || d.active() || e.active() || z.active() || j.active() || g.active();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      framed = active();
      if (!framed) {
         if (wasActive) {
            wasActive = false;
            w.closeLayer();
         }
      } else {
         wasActive = true;
         x var3 = FRAME;
         var3.viewProj.set(var2).mul(var1);
         var3.viewProj.invert(var3.inverse);
         var3.frustum.set(var3.viewProj);
         class_243 var4 = var0.method_71156();
         var3.camX = var4.field_1352;
         var3.camY = var4.field_1351;
         var3.camZ = var4.field_1350;
         var3.right.set(var0.method_35689()).negate();
         var3.up.set(var0.method_19336());
         var3.forward.set(var0.method_19335());
         var3.partialTick = var0.method_55437();
         var3.projectionY = Math.abs(var2.m11());
         shaders = B0.m39();
         if (shaders) {
            dev.uwuclient.f.h.want();
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      long var1 = System.nanoTime();
      float var3 = lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastFrame) / 1.0E9F);
      lastFrame = var1;
      class_310 var4 = class_310.method_1551();
      if (var0 && var4.field_1687 != null && !var4.field_1690.field_1842) {
         try {
            draw(var4, var3, var1);
         } catch (Throwable var7) {
            String var6 = var7.toString();
            if (!var6.equals(lastError)) {
               lastError = var6;
               qo.LOGGER.error("uwu client ESP failed", var7);
            }
         }
      }
   }

   private static void draw(class_310 var0, float var1, long var2) {
      class_276 var4 = var0.method_1522();
      GpuTextureView var5 = var4.method_71639();
      GpuTextureView var6 = var4.method_71640();
      if (var5 != null && var6 != null) {
         x var7 = FRAME;
         var7.dt = var1;
         var7.width = var4.field_1482;
         var7.height = var4.field_1481;
         var7.stub = var4.field_1481 * 0.02F;
         var7.focal = var7.projectionY * var4.field_1481 * 0.5F;
         clock += var1;
         var7.time = (float)(clock % 3600.0);
         crosshair(var0, var7);
         s var8 = BATCH;
         var8.reset();
         PLACEMENTS.collect(var8, var7, var2);
         z.collect(var8, var7, var0);
         j.collect(var8, var7, var0);
         e.collect(var8, var7, var0);
         d.collect(var8, var7, var0);
         if (g.active()) {
            g.collect(var8, var7, dev.uwuclient.k.p.tracerColor());
         }

         if (var8.quads() > 0 && w.ready()) {
            CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
            GpuTextureView var10 = shaders ? dev.uwuclient.f.h.draw() : null;
            w.draw(var8, var7, var5, var6, var10, timing ? beginTiming(var9) : null);
         }

         boolean var11 = j.anyCards();
         if (b.any() || var11) {
            dev.uwuclient.er.t var12 = dev.uwuclient.er.t.get();
            var12.beginWorld();
            b.players(var12.worldCanvas(), var7);
            if (var11) {
               j.cards(var12.worldCanvas());
            }

            var12.flushWorld();
         }
      }
   }

   private static void crosshair(class_310 var0, x var1) {
      float var2;
      float var3;
      if (dev.uwuclient.eb.y.CUSTOM_CROSSHAIR.enabled()) {
         var2 = var1.width * 0.5F;
         var3 = var1.height * 0.5F;
      } else {
         class_1041 var4 = var0.method_22683();
         double var5 = var4.method_4495();
         var2 = (float)(((var4.method_4486() - 15) / 2 + 7.5) * var5);
         var3 = (float)(((var4.method_4502() - 15) / 2 + 7.5) * var5);
      }

      var1.originX = var2;
      var1.originY = var1.height - var3;
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (pendingQuery != null) {
         OptionalLong var1 = pendingQuery.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingMillis = timingMillis + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER.info("uwu client ESP: {} ms GPU per frame ({} quads)", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), BATCH.quads());
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      GpuQuery var2 = var0.timerQueryBegin();
      pendingQuery = var2;
      return var2;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "type":
            class_310 var8 = class_310.method_1551();
            if (var8.field_1755 != null && var1.length > 1) {
               var1[1].codePoints().forEach(var1x -> var8.field_1755.method_25400(new class_11905(var1x, 0)));
            }
            break;
         case "key":
            class_310 var7 = class_310.method_1551();
            if (var7.field_1755 != null && var1.length > 1) {
               var7.field_1755.method_25404(new class_11908(Integer.parseInt(var1[1]), 0, 0));
            }
            break;
         case "pickerhold":
            dev.uwuclient.e7.i.r.hold = var1.length > 1 ? Float.parseFloat(var1[1]) : -1.0F;
            break;
         case "choose":
            dev.uwuclient.eb.v var4 = dev.uwuclient.eb.y.byId(var1[1]);
            if (var4 != null && var4.setting(var1[2]) instanceof dev.uwuclient.eb.k.m var5) {
               var5.choose(var1[3], var1.length < 5 || Boolean.parseBoolean(var1[4]));
            }
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingMillis = 0.0;
            timingFrames = 0;
            break;
         default:
            qo.LOGGER
               .info(
                  "ESP: {}; {}; {}; {} quads last frame; crosshair at {}, {}",
                  new Object[]{e.describe(), d.describe(), z.describe() + "; " + j.describe(), BATCH.quads(), FRAME.originX, FRAME.originY}
               );
      }
   }
}
