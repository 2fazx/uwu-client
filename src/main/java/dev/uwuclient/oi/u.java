package dev.uwuclient.oi;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.OptionalLong;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class u {
   private static final double OTHERS_RANGE = 48.0;
   private static final int MAX_OTHERS = 16;
   private static final int RUNNER = Integer.MIN_VALUE;
   private static final float OWN_GONE = 0.3F;
   private static final float OWN_WHOLE = 0.75F;
   static final float PULSE = 1.4F;
   private static final Int2ObjectMap<n> followers = new Int2ObjectOpenHashMap();
   private static final l GEOMETRY = new l();
   private static final l.d LOOK = new l.d();
   private static final a.m FRAME = new a.m();
   private static a.w batch;
   private static class_638 lastLevel;
   private static String lastError;
   private static final List<class_1297> OTHERS = new ArrayList<>();
   private static double clock;
   private static double phase;
   private static long lastNanos;
   private static float presence;
   private static z shown;
   private static z leaving;
   private static float leavingPresence;
   private static float pulseAge = -1.0F;
   private static z trying;
   private static long tryingUntil;
   private static boolean drawing;
   private static boolean framed;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static boolean detached;
   private static float focal;
   private static GpuBufferSlice fog;
   private static boolean frozen;
   private static boolean demo;
   private static double runnerX;
   private static double runnerY;
   private static double runnerZ;
   private static double runnerAngle;
   private static boolean watchAll;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;
   private static int timingQuads;

   private u() {
   }

   static void gather() {
      if (presence >= 1.0F) {
         presence = 0.0F;
      }
   }

   public static void previewGather() {
      presence = 0.0F;
      ObjectIterator var0 = followers.values().iterator();

      while (var0.hasNext()) {
         n var1 = (n)var0.next();
         var1.presence = 0.0F;
      }
   }

   public static void pulse() {
      pulseAge = 0.0F;
   }

   static void tryOn(z var0) {
      trying = var0;
      tryingUntil = System.nanoTime() + 400000000L;
   }

   private static z worn(j var0) {
      if (trying != null && System.nanoTime() < tryingUntil) {
         return trying;
      } else {
         trying = null;
         return var0.auraStyle();
      }
   }

   static float pulseAt(float var0) {
      if (!(var0 < 0.0F) && !(var0 >= 1.4F)) {
         return var0 < 0.16F ? l.smooth(var0 / 0.16F) : (float)Math.exp(-(var0 - 0.16F) * 3.4F) * (1.0F - l.smooth((var0 - 1.0F) / 0.4F));
      } else {
         return 0.0F;
      }
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = y.AURA.enabled() || presence > 0.0F || leaving != null || drawing;
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         detached = var0.method_19333();
         class_276 var5 = class_310.method_1551().method_1522();
         focal = var2.m11() * var5.field_1481 * 0.5F;
         fog = var3;
      }
   }

   public static void render(float var0) {
      boolean var1 = framed;
      framed = false;
      class_310 var2 = class_310.method_1551();
      class_638 var3 = var2.field_1687;
      if (var3 != lastLevel) {
         lastLevel = var3;
         followers.clear();
      }

      if (var1 && var3 != null) {
         long var4 = System.nanoTime();
         float var6 = lastNanos == 0L ? 0.0F : Math.min((float)(var4 - lastNanos) / 1.0E9F, 0.1F);
         lastNanos = var4;
         if (var2.method_1493() || frozen) {
            var6 = 0.0F;
         }

         j var7 = y.AURA;
         clock += var6;
         phase = phase + var6 * var7.speed.floatValue();
         if (pulseAge >= 0.0F) {
            pulseAge += var6;
            if (pulseAge >= 1.4F) {
               pulseAge = -1.0F;
            }
         }

         try {
            boolean var8 = var7.enabled();
            z var11 = worn(var7);
            if (shown != var11) {
               if (shown != null && presence > 0.0F && (leaving == null || presence >= leavingPresence)) {
                  leaving = shown;
                  leavingPresence = presence;
               }

               shown = var11;
               presence = 0.0F;
            }

            presence = var8 ? Math.min(1.0F, presence + var6 / 1.1F) : Math.max(0.0F, presence - var6 / 0.7F);
            if (leaving != null) {
               leavingPresence -= var6 / 0.7F;
               if (leavingPresence <= 0.0F) {
                  leaving = null;
               }
            }

            follow(var2, var3, var0, var6, var8 || presence > 0.0F);
            drawing = draw(var2, var7);
            if (!drawing && !var8 && presence <= 0.0F && leaving == null) {
               followers.clear();
               a.closeLayer();
            }
         } catch (Throwable var10) {
            String var9 = var10.toString();
            if (!var9.equals(lastError)) {
               lastError = var9;
               qo.LOGGER.error("uwu client aura failed", var10);
            }
         }
      } else {
         if (drawing) {
            drawing = false;
            a.closeLayer();
         }

         lastNanos = 0L;
      }
   }

   private static void follow(class_310 var0, class_638 var1, float var2, float var3, boolean var4) {
      j var5 = y.AURA;
      ObjectIterator var6 = followers.values().iterator();

      while (var6.hasNext()) {
         n var7 = (n)var6.next();
         var7.seen = false;
      }

      class_746 var10 = var0.field_1724;
      if (var10 != null && wears(var10, var10)) {
         n var11 = track(var10.method_5628(), var10, var2, var3);
         var11.presence = 1.0F;
      }

      if (var10 != null && var4 && (var5.others.enabled() || watchAll)) {
         List<class_1297> var12 = OTHERS;
         var12.clear();
         if (watchAll) {
            for (class_1297 var15 : var1.method_18112()) {
               if (var15 instanceof class_1309 && var15 != var10 && wears(var10, var15)) {
                  var12.add(var15);
               }
            }
         } else {
            for (class_742 var9 : var1.method_18456()) {
               if (var9 != var10 && wears(var10, var9)) {
                  var12.add(var9);
               }
            }
         }

         if (var12.size() > 16) {
            var12.sort((var1x, var2x) -> Double.compare(var1x.method_5858(var10), var2x.method_5858(var10)));
         }

         for (int var14 = 0; var14 < Math.min(var12.size(), 16); var14++) {
            class_1297 var16 = (class_1297)var12.get(var14);
            track(var16.method_5628(), var16, var2, var3).come(true, var3);
         }

         var12.clear();
      }

      if (demo && var10 != null) {
         runner(var3);
      }

      followers.values().removeIf(var1x -> {
         if (var1x.seen) {
            return false;
         } else {
            var1x.come(false, var3);
            return var1x.presence <= 0.0F;
         }
      });
   }

   private static boolean wears(class_746 var0, class_1297 var1) {
      if (!var1.method_7325() && !var1.method_5756(var0) && var1.method_5805()) {
         return var1 instanceof class_1309 var2 && var2.method_6113() ? false : var1 == var0 || var1.method_5858(var0) < 2304.0;
      } else {
         return false;
      }
   }

   private static n track(int var0, class_1297 var1, float var2, float var3) {
      n var4 = (n)followers.get(var0);
      if (var4 == null) {
         var4 = new n();
         followers.put(var0, var4);
      }

      var4.seen = true;
      class_243 var5 = var1.method_30950(var2);
      float var6 = var1.method_17682() * dev.uwuclient.e8.w.drawnHeight(var1);
      float var7 = var1.method_17681() / 0.6F;
      var4.follow(clock, var5.field_1352, var5.field_1351, var5.field_1350, var6, var7, var3);
      return var4;
   }

   private static void runner(float var0) {
      n var1 = (n)followers.get(Integer.MIN_VALUE);
      if (var1 == null) {
         var1 = new n();
         followers.put(Integer.MIN_VALUE, var1);
      }

      var1.seen = true;
      runnerAngle += var0 * 4.3 / 2.6;
      double var2 = Math.max(0.0, Math.sin(runnerAngle * 2.2)) * 0.9;
      var1.follow(clock, runnerX + Math.cos(runnerAngle) * 2.6, runnerY + var2, runnerZ + Math.sin(runnerAngle) * 2.6, 1.8F, 1.0F, var0);
      var1.come(true, var0);
   }

   static int[] palette(j var0, int[] var1) {
      s var2 = s.resolve(var0.palette.get(), var0.color.argb());
      var1[0] = var2.first;
      var1[1] = var2.second;
      var1[2] = var2.accent;
      return var1;
   }

   private static boolean draw(class_310 var0, j var1) {
      if (!followers.isEmpty() && fog != null && a.ready(a.WORLD)) {
         class_276 var2 = var0.method_1522();
         GpuTextureView var3 = var2.method_71639();
         GpuTextureView var4 = var2.method_71640();
         if (var3 != null && var4 != null) {
            l.d var5 = LOOK;
            var5.size = var1.size.floatValue();
            var5.speed = var1.speed.floatValue();
            var5.phase = phase;
            var5.pulse = pulseAt(pulseAge);
            var5.bold = 1.0F;
            palette(var1, var5.palette);
            if (batch == null) {
               batch = new a.w("world");
            }

            batch.reset();
            boolean var6 = !detached;
            n var7 = var0.field_1724 != null ? (n)followers.get(var0.field_1724.method_5628()) : null;
            boolean var8 = var7 != null && (!var6 || var1.firstPerson.enabled());
            ObjectIterator var9 = followers.int2ObjectEntrySet().iterator();

            while (var9.hasNext()) {
               Entry var10 = (Entry)var9.next();
               n var11 = (n)var10.getValue();
               if (var11 != var7 || var8) {
                  var11.from(camX, camY, camZ);
                  var5.haze = var11 == var7 && var6 ? 0.0F : 1.0F;
                  if (leaving != null) {
                     var5.style = leaving;
                     var5.presence = leavingPresence * var11.presence;
                     GEOMETRY.draw(var11, var5, batch);
                  }

                  if (shown != null) {
                     var5.style = shown;
                     var5.presence = presence * var11.presence;
                     GEOMETRY.draw(var11, var5, batch);
                  }
               }
            }

            if (batch.quads() == 0) {
               return false;
            } else {
               a.m var12 = FRAME;
               var12.viewProj.set(viewProj);
               var12.inverse.set(inverse);
               var12.time = (float)(phase % 3600.0);
               var12.glow = var1.glow.floatValue();
               var12.focal = focal;
               var12.widest = Math.max(6.0F, var2.field_1481 * 0.011F);
               var12.furthest = Math.max(30.0F, var2.field_1481 * 0.065F);
               var12.thinnest = 0.7F;
               boolean var13 = var6 && var8;
               var12.nearGone = var13 ? 0.3F : 0.05F;
               var12.nearWhole = var13 ? 0.75F : 0.25F;
               var12.side = 0.0F;
               GpuQuery var14 = timing ? beginTiming(RenderSystem.getDevice().createCommandEncoder(), batch.quads()) : null;
               a.drawWorld(batch, var12, var3, var4, fog, var14);
               if (var14 != null) {
                  pendingQuery = var14;
               }

               return true;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static GpuQuery beginTiming(CommandEncoder var0, int var1) {
      if (pendingQuery != null) {
         OptionalLong var2 = pendingQuery.getValue();
         if (var2.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingMillis = timingMillis + var2.getAsLong() / 1000000.0;
         timingQuads += var1;
         if (++timingFrames == 240) {
            qo.LOGGER
               .info(
                  "uwu client aura: {} ms GPU per frame ({} quads, {} auras)",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), timingQuads / timingFrames, followers.size()}
               );
            timingMillis = 0.0;
            timingFrames = 0;
            timingQuads = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      boolean var2 = var1.length < 2 || Boolean.parseBoolean(var1[1]);
      class_310 var3 = class_310.method_1551();
      String var4 = var1[0];
      switch (var4) {
         case "style":
            y.AURA.style.set(z.of(var1[1]).displayName);
            break;
         case "gather":
            previewGather();
            break;
         case "pulse":
            pulse();
            break;
         case "freeze":
            frozen = var2;
            break;
         case "phase":
            phase = Double.parseDouble(var1[1]);
            break;
         case "demo":
            demo = var2;
            if (demo && var1.length >= 5) {
               runnerX = Double.parseDouble(var1[2]);
               runnerY = Double.parseDouble(var1[3]);
               runnerZ = Double.parseDouble(var1[4]);
               runnerAngle = 0.0;
            } else if (demo && var3.field_1724 != null) {
               runnerX = var3.field_1724.method_23317();
               runnerY = var3.field_1724.method_23318();
               runnerZ = var3.field_1724.method_23321();
               runnerAngle = 0.0;
            } else {
               followers.remove(Integer.MIN_VALUE);
            }
            break;
         case "watchall":
            watchAll = var2;
            break;
         case "timing":
            timing = var2;
            timingMillis = 0.0;
            timingFrames = 0;
            timingQuads = 0;
            break;
         default:
            double var6 = 0.0;
            ObjectIterator var8 = followers.values().iterator();

            while (var8.hasNext()) {
               n var9 = (n)var8.next();
               var6 = Math.max(var6, var9.span());
            }

            qo.LOGGER
               .info(
                  "Aura: {} followed, style {} (leaving {}), presence {}, phase {} s, history {} s, frozen {}, drawing {}",
                  new Object[]{
                     followers.size(),
                     shown,
                     leaving,
                     String.format(Locale.ROOT, "%.2f", presence),
                     String.format(Locale.ROOT, "%.2f", phase),
                     String.format(Locale.ROOT, "%.2f", var6),
                     frozen,
                     drawing
                  }
               );
      }
   }
}
