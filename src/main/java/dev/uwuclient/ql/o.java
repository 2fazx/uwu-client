package dev.uwuclient.ql;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.et.s;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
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

public final class o {
   private static final double OTHERS_RANGE = 48.0;
   private static final int MAX_OTHERS = 16;
   private static final int RUNNER = Integer.MIN_VALUE;
   private static final float OWN_HEAD_FADE = 1.1F;
   private static final Int2ObjectMap<v> followers = new Int2ObjectOpenHashMap();
   private static final w GEOMETRY = new w();
   private static final w.i LOOK = new w.i();
   private static final n.j FRAME = new n.j();
   private static final double[] ANCHOR = new double[3];
   private static n.g batch;
   private static class_638 lastLevel;
   private static y lastStyle;
   private static String lastError;
   private static final List<class_1297> OTHERS = new ArrayList<>();
   private static final int[] PALETTE = new int[3];
   private static double clock;
   private static float animation;
   private static long lastNanos;
   private static boolean framed;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float focal;
   private static GpuBufferSlice fog;
   private static boolean frozen;
   private static boolean demo;
   private static double runnerX;
   private static double runnerY;
   private static double runnerZ;
   private static double runnerAngle;
   private static double runnerRadius = 2.6;
   private static double runnerHop = 0.9;
   private static boolean watchAll;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;
   private static int timingQuads;

   private o() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = dev.uwuclient.eb.y.TRAIL.enabled();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         var1.positiveX(FRAME.right);
         var1.positiveY(FRAME.up);
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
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
         clear();
      }

      m var4 = dev.uwuclient.eb.y.TRAIL;
      if (var1 && var3 != null) {
         y var5 = var4.trailStyle();
         if (var5 != lastStyle) {
            lastStyle = var5;
            clear();
         }

         long var6 = System.nanoTime();
         float var8 = lastNanos == 0L ? 0.0F : Math.min((float)(var6 - lastNanos) / 1.0E9F, 0.1F);
         lastNanos = var6;
         if (var2.method_1493() || frozen) {
            var8 = 0.0F;
         }

         clock += var8;
         animation += var8;

         try {
            follow(var2, var3, var0, var5, var8);
            draw(var2, var5);
         } catch (Throwable var11) {
            String var10 = var11.toString();
            if (!var10.equals(lastError)) {
               lastError = var10;
               qo.LOGGER.error("uwu client trail failed", var11);
            }
         }
      } else {
         if (!followers.isEmpty()) {
            clear();
         }

         lastNanos = 0L;
      }
   }

   public static void clear() {
      followers.clear();
   }

   private static void follow(class_310 var0, class_638 var1, float var2, y var3, float var4) {
      m var5 = dev.uwuclient.eb.y.TRAIL;
      float var6 = var5.length.floatValue();
      float var7 = var5.size.floatValue();
      int[] var8 = palette(var5, PALETTE);
      ObjectIterator var9 = followers.values().iterator();

      while (var9.hasNext()) {
         v var10 = (v)var9.next();
         var10.seen = false;
      }

      class_746 var13 = var0.field_1724;
      if (var13 != null && leavesTrail(var13, var13)) {
         track(var13.method_5628(), var13, var2, var3, var4, var8, var7, var6);
      }

      if (var13 != null && (var5.others.enabled() || watchAll)) {
         List<class_1297> var14 = OTHERS;
         var14.clear();
         if (watchAll) {
            for (class_1297 var17 : var1.method_18112()) {
               if (var17 instanceof class_1309 && var17 != var13 && leavesTrail(var13, var17)) {
                  var14.add(var17);
               }
            }
         } else {
            for (class_742 var12 : var1.method_18456()) {
               if (var12 != var13 && leavesTrail(var13, var12)) {
                  var14.add(var12);
               }
            }
         }

         if (var14.size() > 16) {
            var14.sort((var1x, var2x) -> Double.compare(var1x.method_5858(var13), var2x.method_5858(var13)));
         }

         for (int var16 = 0; var16 < Math.min(var14.size(), 16); var16++) {
            class_1297 var18 = (class_1297)var14.get(var16);
            track(var18.method_5628(), var18, var2, var3, var4, var8, var7, var6);
         }

         var14.clear();
      }

      if (demo && var13 != null) {
         runner(var3, var4, var8, var7, var6);
      }

      followers.values().removeIf(var2x -> {
         if (!var2x.seen) {
            var2x.idle(clock, var4, var6);
         }

         return !var2x.seen && var2x.finished(clock, var6);
      });
   }

   private static boolean leavesTrail(class_746 var0, class_1297 var1) {
      if (!var1.method_7325() && !var1.method_5756(var0) && !var1.method_5765() && var1.method_5805()) {
         return var1 instanceof class_1309 var2 && var2.method_6113() ? false : var1 == var0 || var1.method_5858(var0) < 2304.0;
      } else {
         return false;
      }
   }

   private static void track(int var0, class_1297 var1, float var2, y var3, float var4, int[] var5, float var6, float var7) {
      v var8 = (v)followers.get(var0);
      if (var8 == null) {
         var8 = new v(var0);
         followers.put(var0, var8);
      }

      var8.seen = true;
      anchor(var1, var2, var3, ANCHOR);
      if (var3 == y.PATH) {
         ANCHOR[1] = var8.ground(var1.method_24828(), var1.method_23318(), ANCHOR[1]);
      }

      var8.follow(ANCHOR[0], ANCHOR[1], ANCHOR[2], clock, var4, var3, var5, var6, var7);
   }

   static void anchor(class_1297 var0, float var1, y var2, double[] var3) {
      class_243 var4 = var0.method_30950(var1);
      double var5 = var0.method_17682() * dev.uwuclient.e8.w.drawnHeight(var0);
      double var7 = var4.field_1351;
      if (var2.atHips()) {
         var7 += var5 * (var5 < 1.0 ? 0.5 : 0.47);
      }

      var3[0] = var4.field_1352;
      var3[1] = var7;
      var3[2] = var4.field_1350;
   }

   private static void runner(y var0, float var1, int[] var2, float var3, float var4) {
      v var5 = (v)followers.get(Integer.MIN_VALUE);
      if (var5 == null) {
         var5 = new v(7);
         followers.put(Integer.MIN_VALUE, var5);
      }

      var5.seen = true;
      runnerAngle = runnerAngle + var1 * 5.6 / runnerRadius;
      double var6 = Math.max(0.0, Math.sin(runnerAngle * 2.2)) * runnerHop;
      double var8 = runnerX + Math.cos(runnerAngle) * runnerRadius;
      double var10 = runnerZ + Math.sin(runnerAngle) * runnerRadius;
      double var12 = runnerY + (var0 == y.PATH ? 0.0 : var6) + (var0.atHips() ? 0.85 : 0.0);
      var5.follow(var8, var12, var10, clock, var1, var0, var2, var3, var4);
   }

   public static void orbit(double var0, double var2, double var4, double var6) {
      if (var6 <= 0.0) {
         if (demo && runnerHop < 0.9) {
            demo = false;
            runnerRadius = 2.6;
            runnerHop = 0.9;
         }
      } else {
         if (!demo || runnerHop >= 0.9) {
            runnerAngle = 0.0;
         }

         demo = true;
         runnerX = var0;
         runnerY = var2;
         runnerZ = var4;
         runnerRadius = var6;
         runnerHop = 0.25;
      }
   }

   static int[] palette(m var0, int[] var1) {
      s var2 = s.resolve(var0.palette.get(), var0.color.argb());
      var1[0] = var2.first;
      var1[1] = var2.second;
      var1[2] = var2.accent;
      return var1;
   }

   private static void draw(class_310 var0, y var1) {
      if (!followers.isEmpty() && fog != null && n.ready(n.WORLD)) {
         class_276 var2 = var0.method_1522();
         GpuTextureView var3 = var2.method_71639();
         GpuTextureView var4 = var2.method_71640();
         if (var3 != null && var4 != null) {
            m var5 = dev.uwuclient.eb.y.TRAIL;
            LOOK.style = var1;
            LOOK.life = var5.length.floatValue();
            LOOK.size = var5.size.floatValue();
            LOOK.glow = var5.glow.floatValue();
            LOOK.time = animation;
            LOOK.camX = camX;
            LOOK.camY = camY;
            LOOK.camZ = camZ;
            if (batch == null) {
               batch = new n.g("world");
            }

            batch.reset();
            v var6 = var0.field_1724 != null && var0.field_1690.method_31044().method_31034() ? (v)followers.get(var0.field_1724.method_5628()) : null;
            ObjectIterator var7 = followers.values().iterator();

            while (var7.hasNext()) {
               v var8 = (v)var7.next();
               LOOK.headFade = var8 == var6 ? 1.1F : 0.3F;
               GEOMETRY.path(var8.path, clock, LOOK, batch);
               GEOMETRY.motes(var8.motes, LOOK, batch);
            }

            if (batch.quads() != 0) {
               n.j var9 = FRAME;
               var9.viewProj.set(viewProj);
               var9.inverse.set(inverse);
               var9.time = animation;
               var9.glow = LOOK.glow;
               var9.size = LOOK.size;
               var9.style = var1;
               var9.focal = focal;
               var9.widest = Math.max(6.0F, var2.field_1481 * 0.011F);
               var9.furthest = Math.max(30.0F, var2.field_1481 * 0.065F);
               var9.thinnest = 0.7F;
               var9.nearFade = 1.2F;
               palette(var5, var9.palette);
               GpuQuery var10 = timing ? beginTiming(RenderSystem.getDevice().createCommandEncoder(), batch.quads()) : null;
               n.drawWorld(batch, var9, var3, var4, fog, var10);
               if (var10 != null) {
                  pendingQuery = var10;
               }
            }
         }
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
                  "uwu client trail: {} ms GPU per frame ({} quads, {} trails)",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), timingQuads / timingFrames, followers.size()}
               );
            timingMillis = 0.0;
            timingFrames = 0;
            timingQuads = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void dump() {
      if (batch != null) {
         StringBuilder var0 = new StringBuilder();
         float[] var1 = new float[16];
         viewProj.get(var1);

         for (float var5 : var1) {
            var0.append(var5).append(' ');
         }

         var0.append('\n').append(batch.dump());

         try {
            Files.writeString(Path.of("trail-dump.txt"), var0);
            qo.LOGGER.info("Trail: dumped {} quads", batch.quads());
         } catch (IOException var6) {
            qo.LOGGER.error("Trail: dump failed", var6);
         }
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      boolean var2 = var1.length < 2 || Boolean.parseBoolean(var1[1]);
      class_310 var3 = class_310.method_1551();
      String var4 = var1[0];
      switch (var4) {
         case "demo":
            demo = var2;
            runnerRadius = 2.6;
            runnerHop = 0.9;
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
         case "freeze":
            frozen = var2;
            break;
         case "dump":
            dump();
            break;
         case "clear":
            clear();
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
            int var6 = 0;
            int var7 = 0;
            ObjectIterator var8 = followers.values().iterator();

            while (var8.hasNext()) {
               v var9 = (v)var8.next();
               var6 += var9.motes.count();
               var7 += var9.path.count();
            }

            qo.LOGGER
               .info(
                  "Trail: {} followed, {} points, {} motes, clock {} s, frozen {}",
                  new Object[]{followers.size(), var7, var6, String.format(Locale.ROOT, "%.2f", clock), frozen}
               );
      }
   }
}
