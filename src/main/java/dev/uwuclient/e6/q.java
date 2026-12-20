package dev.uwuclient.e6;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.m.x;
import dev.uwuclient.mixin.M1636;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_1043;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_238;
import net.minecraft.class_2394;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4608;
import net.minecraft.class_638;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class q {
   static final int MAX_BODIES = 16;
   static final int MAX_WAVES = 4;
   private static final int BODY_ROWS = 9;
   private static final int UBO_SIZE = 2512;
   static final float SPREAD = 0.6F;
   static final float CRIT_SPREAD = 0.42F;
   private static final double STRIKE_WINDOW = 1.0;
   private static final double CRIT_WINDOW = 0.3;
   private static final double YOURS_WINDOW = 8.0;
   private static final double RANGE = 96.0;
   private static final int VANILLA_TINT = -1291911168;
   private static final int TINT_ALPHA = 184;
   private static final RenderStateDataKey<q.o> MARK = RenderStateDataKey.create(() -> "uwuclient:ripple");
   private static final Int2ObjectOpenHashMap<q.d> BODIES = new Int2ObjectOpenHashMap();
   private static final Int2DoubleOpenHashMap YOUR_HITS = new Int2DoubleOpenHashMap();
   private static final i GEOMETRY = new i();
   private static final q.d[] slotBodies = new q.d[16];
   private static final float[] slots = new float[576];
   private static int strikeTarget = -1;
   private static class_243 strikePoint;
   private static class_243 strikeDirection = class_243.field_1353;
   private static double strikeAt = -10.0;
   private static long frame;
   private static boolean framed;
   private static int slotCount;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float focal = 1.0F;
   private static GpuBufferSlice fog;
   private static class_638 lastLevel;
   private static long lastNanos;
   private static float dt;
   private static boolean shaders;
   private static final float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static float glow;
   private static boolean settled;
   private static int appliedTint;
   private static GpuTexture depth;
   private static GpuTextureView depthView;
   private static int width;
   private static int height;
   private static GpuBuffer vertices;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static final class_9799 bytes = new class_9799(65536);
   private static String lastError;
   private static double frozenAge = -1.0;
   private static boolean demo;
   private static double lastDemo;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;
   private static int timingVertices;

   private q() {
   }

   static double clock() {
      return System.nanoTime() / 1.0E9;
   }

   static float life(q.g var0) {
      return (var0.crit ? 0.42F : 0.6F) + linger() * 1.25F;
   }

   static float linger() {
      return y.RIPPLE.duration.floatValue();
   }

   private static double age(q.g var0, double var1) {
      return frozenAge >= 0.0 ? Math.min(frozenAge, life(var0) - 0.001) : var1 - var0.born;
   }

   public static void onAttack(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (y.RIPPLE.enabled() && var1.field_1724 != null) {
         strikeTarget = var0.method_5628();
         strikePoint = var1.field_1765 instanceof class_3966 var2 && var2.method_17782() == var0 ? var2.method_17784() : null;
         strikeDirection = var1.field_1724.method_5828(1.0F);
         strikeAt = clock();
      }
   }

   public static void onDamage(class_1297 var0, int var1, int var2, Optional<class_243> var3) {
      class_310 var4 = class_310.method_1551();
      v var5 = y.RIPPLE;
      if (var5.enabled() && var4.field_1687 != null && var4.field_1724 != null && var0 instanceof class_1309 var6 && !(var0 instanceof class_1531)) {
         double var7 = clock();
         boolean var9 = var1 == var4.field_1724.method_5628() && var0 != var4.field_1724;
         if (var9) {
            YOUR_HITS.put(var0.method_5628(), var7);
         }

         if (!var5.who.is("Your hits") || var9) {
            if ((var1 >= 0 || var2 >= 0 || !var3.isEmpty()) && !(var0.method_5858(var4.field_1724) > 9216.0)) {
               class_1297 var10 = var1 >= 0 ? var4.field_1687.method_8469(var1) : null;
               class_1297 var11 = var2 >= 0 ? var4.field_1687.method_8469(var2) : null;
               class_243 var12 = impact(var6, var9, var10, var11, var3);
               if (var12 != null) {
                  wave(var6, var12, var7);
               }
            }
         }
      }
   }

   public static void onAnimate(class_1297 var0, int var1) {
      v var2 = y.RIPPLE;
      if (var2.enabled() && var0 instanceof class_1309 && (var1 == 4 || var1 == 5)) {
         class_310 var3 = class_310.method_1551();
         double var4 = clock();
         q.d var6 = (q.d)BODIES.get(var0.method_5628());
         q.g var7 = var6 == null ? null : var6.latest();
         if (var7 != null && !(var4 - var7.born > 0.3)) {
            if (var1 == 4) {
               var7.crit = true;
            }

            if (var2.crits.enabled()) {
               class_1309 var8 = (class_1309)var0;
               class_243 var9 = worldPoint(var7, var8.method_23317(), var8.method_23318(), var8.method_23321(), bodyYaw(var8.field_6283));
               boolean var11 = var0.method_5628() == strikeTarget && var4 - strikeAt < 1.0;
               class_243 var10;
               if (var11) {
                  var10 = strikeDirection;
               } else {
                  class_243 var12 = var8.method_5829().method_1005();
                  var10 = var12.method_1020(var3.field_1773.method_19418().method_71156()).method_1029();
               }

               dev.uwuclient.e6.g.burst(
                  var9,
                  var10,
                  var8.method_5829().method_1005(),
                  var1 == 4,
                  var11 && var3.field_1724 != null ? (var3.field_1724.method_6068() == class_1306.field_6183 ? 1 : -1) : 0
               );
            }
         }
      }
   }

   public static void onEntityEvent(class_1297 var0, byte var1) {
      v var2 = y.RIPPLE;
      class_310 var3 = class_310.method_1551();
      if (var1 == 3
         && var2.enabled()
         && var2.kills.enabled()
         && var0 instanceof class_1309 var4
         && var4 != var3.field_1724
         && YOUR_HITS.containsKey(var4.method_5628())) {
         double var5 = YOUR_HITS.remove(var4.method_5628());
         if (!(clock() - var5 > 8.0)) {
            class_238 var7 = var4.method_5829();
            dev.uwuclient.e6.g.kill(
               var4.method_23317(),
               var7.field_1322,
               var4.method_23321(),
               (float)var7.method_17940(),
               (float)Math.max(var7.method_17939(), var7.method_17941()),
               var2.ring.enabled()
            );
         }
      }
   }

   public static boolean replacesParticles(class_1297 var0, class_2394 var1) {
      v var2 = y.RIPPLE;
      return var2.enabled() && var2.crits.enabled() && (var1.method_10295() == class_2398.field_11205 || var1.method_10295() == class_2398.field_11208)
         ? var2.who.is("Everyone") || var0.method_5628() == strikeTarget && clock() - strikeAt < 1.0
         : false;
   }

   public static void previewHit(class_1309 var0, class_243 var1, boolean var2) {
      class_238 var3 = var0.method_5829();
      class_243 var4 = new class_243(
         (var3.field_1323 + var3.field_1320) * 0.5, var3.field_1322 + var3.method_17940() * 0.62, (var3.field_1321 + var3.field_1324) * 0.5
      );
      class_243 var5 = var3.method_1014(0.05).method_992(var1, var4).orElse(clampTo(var3, var1));
      double var6 = clock();
      strikeTarget = var0.method_5628();
      strikePoint = var5;
      strikeDirection = var4.method_1020(var1).method_1029();
      strikeAt = var6;
      wave(var0, var5, var6);
      if (var2) {
         onAnimate(var0, 4);
      }
   }

   public static void previewKill(class_1309 var0) {
      v var1 = y.RIPPLE;
      if (var1.kills.enabled()) {
         class_238 var2 = var0.method_5829();
         dev.uwuclient.e6.g.kill(
            var0.method_23317(),
            var2.field_1322,
            var0.method_23321(),
            (float)var2.method_17940(),
            (float)Math.max(var2.method_17939(), var2.method_17941()),
            var1.ring.enabled()
         );
      }
   }

   static void moduleChanged() {
      clear();
   }

   public static void clear() {
      BODIES.clear();
      YOUR_HITS.clear();
      dev.uwuclient.e6.g.clear();
      strikeTarget = -1;
   }

   private static class_243 impact(class_1309 var0, boolean var1, class_1297 var2, class_1297 var3, Optional<class_243> var4) {
      class_238 var5 = var0.method_5829();
      double var6 = clock();
      if (var1 && var0.method_5628() == strikeTarget && var6 - strikeAt < 1.0 && strikePoint != null) {
         return clampTo(var5.method_1014(0.05), strikePoint);
      } else if (var3 != null && var3 != var2) {
         class_243 var12 = var3.method_73189();
         class_243 var13 = var3.method_18798();
         if (var13.method_1027() > 1.0E-4) {
            class_243 var14 = var12.method_1020(var13.method_1029().method_1021(3.0));
            Optional var15 = var5.method_1014(0.1).method_992(var14, var12.method_1019(var13.method_1029().method_1021(3.0)));
            if (var15.isPresent()) {
               return (class_243)var15.get();
            }
         }

         return clampTo(var5, var12);
      } else if (var2 != null) {
         class_243 var8 = var2.method_33571();
         class_243 var9 = var2 == class_310.method_1551().field_1724
            ? (strikeDirection.method_1027() > 0.0 ? strikeDirection : var2.method_5828(1.0F))
            : var2.method_5828(1.0F);
         Optional var10 = var5.method_1014(0.15).method_992(var8, var8.method_1019(var9.method_1021(8.0)));
         if (var10.isPresent()) {
            return clampTo(var5, (class_243)var10.get());
         } else {
            class_243 var11 = new class_243(
               var8.field_1352,
               Math.clamp(var8.field_1351, var5.field_1322 + var5.method_17940() * 0.3, var5.field_1325 - var5.method_17940() * 0.15),
               var8.field_1350
            );
            return clampTo(var5, var11);
         }
      } else {
         return var4.<class_243>map(var1x -> clampTo(var5, var1x)).orElse(null);
      }
   }

   private static class_243 clampTo(class_238 var0, class_243 var1) {
      return new class_243(
         Math.clamp(var1.field_1352, var0.field_1323, var0.field_1320),
         Math.clamp(var1.field_1351, var0.field_1322, var0.field_1325),
         Math.clamp(var1.field_1350, var0.field_1321, var0.field_1324)
      );
   }

   private static void wave(class_1309 var0, class_243 var1, double var2) {
      q.d var4 = (q.d)BODIES.computeIfAbsent(var0.method_5628(), q.d::new);
      q.g var5 = new q.g(hash(var0.method_5628() * 31 + var4.count * 7 + (int)(var2 * 1000.0)));
      float var6 = bodyYaw(var0.field_6283);
      double var7 = var1.field_1352 - var0.method_23317();
      double var9 = var1.field_1351 - var0.method_23318();
      double var11 = var1.field_1350 - var0.method_23321();
      float var13 = class_3532.method_15362(-var6);
      float var14 = class_3532.method_15374(-var6);
      var5.lx = (float)(var7 * var13 + var11 * var14);
      var5.ly = (float)var9;
      var5.lz = (float)(-var7 * var14 + var11 * var13);
      var5.born = var2;
      class_238 var15 = var0.method_5829();
      double var16 = 0.0;

      for (int var18 = 0; var18 < 8; var18++) {
         double var19 = (var18 & 1) == 0 ? var15.field_1323 : var15.field_1320;
         double var21 = (var18 & 2) == 0 ? var15.field_1322 : var15.field_1325;
         double var23 = (var18 & 4) == 0 ? var15.field_1321 : var15.field_1324;
         var16 = Math.max(
            var16,
            Math.sqrt(
               (var19 - var1.field_1352) * (var19 - var1.field_1352)
                  + (var21 - var1.field_1351) * (var21 - var1.field_1351)
                  + (var23 - var1.field_1350) * (var23 - var1.field_1350)
            )
         );
      }

      var5.reach = (float)var16 * 1.05F + 0.25F;
      var4.add(var5);
   }

   private static float bodyYaw(float var0) {
      return (180.0F - var0) * (float) (Math.PI / 180.0);
   }

   private static class_243 worldPoint(q.g var0, double var1, double var3, double var5, float var7) {
      float var8 = class_3532.method_15362(var7);
      float var9 = class_3532.method_15374(var7);
      return new class_243(var1 + var0.lx * var8 + var0.lz * var9, var3 + var0.ly, var5 - var0.lx * var9 + var0.lz * var8);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      if (!B0.m38()) {
         long var4 = System.nanoTime();
         dt = lastNanos != 0L && var4 - lastNanos < 500000000L ? (float)(var4 - lastNanos) / 1.0E9F : 0.0F;
         lastNanos = var4;
         frame++;
         slotCount = 0;
         GEOMETRY.reset();
         class_310 var6 = class_310.method_1551();
         v var7 = y.RIPPLE;
         if (var6.field_1687 != lastLevel) {
            lastLevel = var6.field_1687;
            clear();
         }

         tint(var7.enabled());
         framed = var7.enabled() && var6.field_1687 != null;
         if (!framed) {
            if (!BODIES.isEmpty()) {
               clear();
            }

            dev.uwuclient.e6.g.update(0.0F);
         } else {
            ease(var7);
            viewProj.set(var2).mul(var1);
            viewProj.invert(inverse);
            focal = Math.abs(var2.m11());
            class_243 var8 = var0.method_71156();
            camX = var8.field_1352;
            camY = var8.field_1351;
            camZ = var8.field_1350;
            fog = var3;
            double var9 = clock();
            if (demo) {
               demo(var6, var9);
            }

            ObjectIterator var11 = BODIES.values().iterator();

            while (var11.hasNext()) {
               q.d var12 = (q.d)var11.next();
               int var13 = 0;

               for (int var14 = 0; var14 < var12.count; var14++) {
                  q.g var15 = var12.waves[var14];
                  if (age(var15, var9) < life(var15)) {
                     var12.waves[var13++] = var15;
                  }
               }

               for (int var16 = var13; var16 < var12.count; var16++) {
                  var12.waves[var16] = null;
               }

               var12.count = var13;
               if (var13 == 0) {
                  var11.remove();
               }
            }

            if (YOUR_HITS.size() > 64) {
               YOUR_HITS.int2DoubleEntrySet().removeIf(var2x -> var9 - var2x.getDoubleValue() > 8.0);
            }

            dev.uwuclient.e6.g.update(frozenAge >= 0.0 ? 0.0F : dt);
            shaders = B0.m39();
            if (shaders && (!BODIES.isEmpty() || dev.uwuclient.e6.g.active())) {
               dev.uwuclient.f.h.want();
            }
         }
      }
   }

   private static void ease(v var0) {
      s var1 = s.resolve(var0.palette.get(), var0.color.argb());
      set(paletteTarget, 0, var1.first);
      set(paletteTarget, 3, var1.second);
      set(paletteTarget, 6, var1.accent);
      float var2 = settled ? 1.0F - (float)Math.exp(-dt * 6.0) : 1.0F;

      for (int var3 = 0; var3 < palette.length; var3++) {
         palette[var3] = palette[var3] + (paletteTarget[var3] - palette[var3]) * var2;
      }

      glow = glow + (var0.glow.floatValue() - glow) * var2;
      settled = true;
   }

   static float[] palette() {
      return palette;
   }

   static float glow() {
      return glow;
   }

   static float focal() {
      return focal;
   }

   private static void tint(boolean var0) {
      int var1 = -1291911168;
      if (var0) {
         v var2 = y.RIPPLE;
         int var3 = s.resolve(var2.palette.get(), var2.color.argb()).first;
         var1 = -1207959552 | var3 & 16777215;
      }

      if (var1 != appliedTint) {
         try {
            class_4608 var7 = class_310.method_1551().field_1773.method_22975();
            class_1043 var8 = ((M1636)var7).uwuclient$texture();

            for (int var4 = 0; var4 < 8; var4++) {
               for (int var5 = 0; var5 < 16; var5++) {
                  var8.method_4525().method_61941(var5, var4, var1);
               }
            }

            var8.method_4524();
            appliedTint = var1;
         } catch (Throwable var6) {
            appliedTint = var1;
            fail(var6);
         }
      }
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      if (framed && !BODIES.isEmpty() && !var1.field_53333 && var1 instanceof class_10042 var2 && !B0.m38()) {
         q.d var3 = (q.d)BODIES.get(var0.method_5628());
         if (var3 != null && var3.count != 0 && slotCount < 16 && ready()) {
            try {
               int var4 = slotCount++;
               slotBodies[var4] = var3;
               double var5 = clock();
               float var7 = bodyYaw(var2.field_53446);
               int var8 = var4 * 9 * 4;
               slots[var8] = var3.count;
               slots[var8 + 1] = 1.0F;
               slots[var8 + 2] = var1.field_53330;
               slots[var8 + 3] = 0.0F;

               for (int var9 = 0; var9 < 4; var9++) {
                  int var10 = var8 + (1 + var9 * 2) * 4;
                  if (var9 >= var3.count) {
                     for (int var14 = 0; var14 < 8; var14++) {
                        slots[var10 + var14] = 0.0F;
                     }
                  } else {
                     q.g var11 = var3.waves[var9];
                     class_243 var12 = worldPoint(var11, var1.field_53325, var1.field_53326, var1.field_53327, var7);
                     slots[var10] = (float)(var12.field_1352 - camX);
                     slots[var10 + 1] = (float)(var12.field_1351 - camY);
                     slots[var10 + 2] = (float)(var12.field_1350 - camZ);
                     slots[var10 + 3] = (float)age(var11, var5);
                     slots[var10 + 4] = var11.reach;
                     slots[var10 + 5] = var11.crit ? 1.0F : 0.0F;
                     slots[var10 + 6] = var11.crit ? 0.42F : 0.6F;
                     slots[var10 + 7] = var11.seed;
                  }
               }

               var2.field_53460 = false;
               var1.setData(MARK, new q.o(frame, var4));
            } catch (Throwable var13) {
               fail(var13);
            }
         }
      }
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      q.o var2 = (q.o)var0.getData(MARK);
      return (class_11659)(var2 != null && var2.frame == frame && framed && !B0.m38() && !x.dissolving(var0) ? new h(var1, var1, GEOMETRY, var2.slot) : var1);
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      if (var0 && !B0.m38()) {
         long var1 = System.nanoTime();
         GpuTextureView var3 = null;

         try {
            boolean var4 = slotCount > 0 && GEOMETRY.vertices() > 0;
            if (shaders && (var4 || dev.uwuclient.e6.g.active())) {
               var3 = dev.uwuclient.f.h.draw();
            }

            if (var4) {
               drawBodies(var3);
            }

            if (timing) {
               timingCpu = timingCpu + (System.nanoTime() - var1) / 1000000.0;
            }
         } catch (Throwable var5) {
            fail(var5);
         }

         dev.uwuclient.e6.g.render(viewProj, inverse, fog, var3);
      }
   }

   private static void drawBodies(GpuTextureView var0) {
      class_310 var1 = class_310.method_1551();
      class_276 var2 = var1.method_1522();
      GpuTextureView var3 = var2.method_71639();
      GpuTextureView var4 = var2.method_71640();
      if (var3 != null && var4 != null && fog != null && ready()) {
         GpuDevice var5 = RenderSystem.getDevice();
         CommandEncoder var6 = var5.createCommandEncoder();
         ensureDepth(var5, var2.field_1482, var2.field_1481);
         ensureUniforms(var5);
         class_287 var7 = new class_287(bytes, class_5596.field_27382, class_290.field_1577);
         List<i.u> var8 = GEOMETRY.runs();
         float[] var9 = GEOMETRY.data();
         int[] var10 = GEOMETRY.slots();
         int var11 = 0;
         int var12 = 0;

         for (i.u var14 : var8) {
            for (int var15 = var14.first(); var15 < var14.first() + var14.count(); var15++) {
               int var16 = var15 * 8;
               var7.method_22912(var9[var16], var9[var16 + 1], var9[var16 + 2])
                  .method_22913(var9[var16 + 3], var9[var16 + 4])
                  .method_1336(var10[var15], 0, 0, 255)
                  .method_22914(var9[var16 + 5], var9[var16 + 6], var9[var16 + 7]);
            }

            var11 += var14.count();
            var12 = Math.max(var12, var14.count() / 4);
         }

         if (var11 != 0) {
            class_9801 var33 = var7.method_60800();

            try {
               int var35 = class_290.field_1577.getVertexSize();
               ensureVertices(var5, (long)var11 * var35);
               var6.writeToBuffer(vertices.slice(0L, (long)var11 * var35), var33.method_60818());
            } catch (Throwable var30) {
               if (var33 != null) {
                  try {
                     var33.close();
                  } catch (Throwable var29) {
                     var30.addSuppressed(var29);
                  }
               }

               throw var30;
            }

            if (var33 != null) {
               var33.close();
            }

            writeUniforms(var6, var2.field_1482, var2.field_1481);
            class_5590 var34 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var36 = var34.method_68274(var12 * 6);
            class_12137 var37 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            GpuQuery var38 = timing ? beginTiming(var6) : null;

            try {
               RenderPass var17 = var6.createRenderPass(() -> "uwu client ripple", var3, OptionalInt.empty(), depthView, OptionalDouble.of(1.0));

               try {
                  RenderSystem.bindDefaultUniforms(var17);
                  var17.setUniform("Fog", fog);
                  var17.setUniform("UwuClientRipple", uniforms);
                  var17.bindTexture("DepthSampler", var4, var37);
                  if (var0 != null) {
                     var17.bindTexture("HandMaskSampler", var0, var37);
                  }

                  var17.setVertexBuffer(0, vertices);
                  var17.setIndexBuffer(var36, var34.method_31924());

                  for (int var18 = 0; var18 < 2; var18++) {
                     var17.setPipeline(var18 == 0 ? dev.uwuclient.e6.d.DEPTH : (var0 != null ? dev.uwuclient.e6.d.LIGHT_MASKED : dev.uwuclient.e6.d.LIGHT));
                     int var19 = 0;

                     for (i.u var21 : var8) {
                        var17.bindTexture("Sampler0", var21.texture().comp_5226(), var21.texture().comp_5227());
                        var17.drawIndexed(var19, 0, var21.count() / 4 * 6, 1);
                        var19 += var21.count();
                     }
                  }
               } catch (Throwable var31) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var28) {
                        var31.addSuppressed(var28);
                     }
                  }

                  throw var31;
               }

               if (var17 != null) {
                  var17.close();
               }
            } finally {
               if (var38 != null) {
                  var6.timerQueryEnd(var38);
                  pendingQuery = var38;
               }
            }

            if (timing) {
               timingVertices += var11;
            }
         }
      }
   }

   private static void writeUniforms(CommandEncoder var0, int var1, int var2) {
      Std140Builder var3 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(viewProj)
         .putMat4f(inverse)
         .putVec4(var1, var2, (float)(clock() % 3600.0), glow)
         .putVec4(palette[0], palette[1], palette[2], linger())
         .putVec4(palette[3], palette[4], palette[5], 0.0F)
         .putVec4(palette[6], palette[7], palette[8], 0.0F)
         .putVec4(Math.max(0.75F, var2 / 1080.0F), 0.0F, 0.0F, 0.0F);

      for (int var4 = 0; var4 < 144; var4++) {
         int var5 = var4 * 4;
         if (var4 < slotCount * 9) {
            var3.putVec4(slots[var5], slots[var5 + 1], slots[var5 + 2], slots[var5 + 3]);
         } else {
            var3.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      var0.writeToBuffer(uniforms.slice(), var3.get());
   }

   private static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(dev.uwuclient.e6.d.DEPTH).isValid()
         && var0.precompilePipeline(dev.uwuclient.e6.d.LIGHT).isValid()
         && (!shaders || var0.precompilePipeline(dev.uwuclient.e6.d.LIGHT_MASKED).isValid());
   }

   private static void ensureDepth(GpuDevice var0, int var1, int var2) {
      if (depth == null || width != var1 || height != var2) {
         if (depth != null) {
            depthView.close();
            depth.close();
         }

         depth = var0.createTexture(() -> "uwu client ripple depth", 12, TextureFormat.DEPTH32, var1, var2, 1, 1);
         depthView = var0.createTextureView(depth);
         width = var1;
         height = var2;
      }
   }

   private static void ensureUniforms(GpuDevice var0) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client ripple uniforms", 136, 2512L);
         staging = MemoryUtil.memAlloc(2512);
      }
   }

   private static void ensureVertices(GpuDevice var0, long var1) {
      if (vertices == null || vertices.size() < var1) {
         long var3 = 65536L;

         while (var3 < var1) {
            var3 <<= 1;
         }

         if (vertices != null) {
            vertices.close();
         }

         vertices = var0.createBuffer(() -> "uwu client ripple vertices", 40, var3);
      }
   }

   static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client ripple failed", var0);
      }
   }

   static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (var1 & 65535) / 65536.0F;
   }

   private static void set(float[] var0, int var1, int var2) {
      var0[var1] = (var2 >> 16 & 0xFF) / 255.0F;
      var0[var1 + 1] = (var2 >> 8 & 0xFF) / 255.0F;
      var0[var1 + 2] = (var2 & 0xFF) / 255.0F;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "hit":
         case "crit":
            devHit(var2, var1[0].equals("crit"), var1.length > 1 && var1[1].equals("nearest"));
            break;
         case "kill":
            class_1297 var5 = var2.field_1765 instanceof class_3966 var6 ? var6.method_17782() : null;
            if (var5 != null) {
               class_238 var8 = var5.method_5829();
               dev.uwuclient.e6.g.kill(
                  var5.method_23317(),
                  var8.field_1322,
                  var5.method_23321(),
                  (float)var8.method_17940(),
                  (float)Math.max(var8.method_17939(), var8.method_17941()),
                  y.RIPPLE.ring.enabled()
               );
            } else if (var2.field_1724 != null) {
               class_243 var9 = var2.field_1724
                  .method_73189()
                  .method_1019(var2.field_1724.method_5828(1.0F).method_18805(1.0, 0.0, 1.0).method_1029().method_1021(4.0));
               dev.uwuclient.e6.g.kill(var9.field_1352, var2.field_1724.method_23318(), var9.field_1350, 1.8F, 0.6F, y.RIPPLE.ring.enabled());
            }
            break;
         case "freeze":
            frozenAge = var1.length > 1 ? Math.max(0.0, Double.parseDouble(var1[1])) : 0.15;
            dev.uwuclient.e6.g.freeze((float)frozenAge);
            break;
         case "unfreeze":
            frozenAge = -1.0;
            dev.uwuclient.e6.g.freeze(-1.0F);
            break;
         case "demo":
            demo = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "clear":
            clear();
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingCpu = 0.0;
            timingGpu = 0.0;
            timingVertices = 0;
            timingFrames = 0;
            dev.uwuclient.e6.g.setTiming(timing);
            break;
         default:
            qo.LOGGER
               .info(
                  "Ripple: {} bodies, {} slots, {} vertices captured, frozen at {}, {}",
                  new Object[]{BODIES.size(), slotCount, GEOMETRY.vertices(), frozenAge, dev.uwuclient.e6.g.describe()}
               );
      }
   }

   private static void devHit(class_310 var0, boolean var1, boolean var2) {
      if (var0.field_1724 != null && var0.field_1687 != null) {
         class_1309 var3 = null;
         class_243 var4 = null;
         class_243 var5 = var0.field_1724.method_33571();
         if (var2) {
            double var8 = 64.0;

            for (class_1297 var11 : var0.field_1687.method_18112()) {
               if (var11 instanceof class_1309 var12 && var11 != var0.field_1724 && var11.method_5858(var0.field_1724) < var8) {
                  var8 = var11.method_5858(var0.field_1724);
                  var3 = var12;
               }
            }

            if (var3 != null) {
               var4 = var3.method_5829().method_992(var5, var3.method_5829().method_1005()).orElse(var3.method_5829().method_1005());
            }
         } else if (var0.field_1765 instanceof class_3966 var6 && var6.method_17782() instanceof class_1309 var7) {
            var3 = var7;
            var4 = var6.method_17784();
         }

         if (var3 != null && var4 != null) {
            double var13 = clock();
            strikeTarget = var3.method_5628();
            strikePoint = var4;
            strikeDirection = var4.method_1020(var5).method_1029();
            strikeAt = var13;
            wave(var3, clampTo(var3.method_5829().method_1014(0.05), var4), var13);
            if (var1) {
               onAnimate(var3, 4);
            }
         } else {
            qo.LOGGER.info("Ripple: nothing to hit");
         }
      }
   }

   private static void demo(class_310 var0, double var1) {
      if (var1 - lastDemo > 1.1 && var0.field_1765 instanceof class_3966) {
         lastDemo = var1;
         devHit(var0, (int)var1 % 3 == 0, false);
      }
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (pendingQuery != null) {
         OptionalLong var1 = pendingQuery.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingGpu = timingGpu + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 120) {
            qo.LOGGER
               .info(
                  "uwu client ripple: {} ms CPU, {} ms GPU per frame ({} vertices on average, {}x{})",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     timingVertices / timingFrames,
                     width,
                     height
                  }
               );
            timingCpu = 0.0;
            timingGpu = 0.0;
            timingVertices = 0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   static final class d {
      final int id;
      final q.g[] waves = new q.g[4];
      int count;

      d(int var1) {
         this.id = var1;
      }

      void add(q.g var1) {
         if (this.count == 4) {
            System.arraycopy(this.waves, 1, this.waves, 0, 3);
            this.count--;
         }

         this.waves[this.count++] = var1;
      }

      q.g latest() {
         return this.count == 0 ? null : this.waves[this.count - 1];
      }
   }

   static final class g {
      float lx;
      float ly;
      float lz;
      double born;
      float reach;
      boolean crit;
      final float seed;

      g(float var1) {
         this.seed = var1;
      }
   }

   private record o(long frame, int slot) {
   }
}