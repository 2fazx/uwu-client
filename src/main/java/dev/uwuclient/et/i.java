package dev.uwuclient.et;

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
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.p.e;
import dev.uwuclient.er.p.x;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_12206;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class i {
   private static final float FADE_SECONDS = 1.6F;
   private static final float DENSITY = 15.0F;
   private static final float SOFTNESS = 0.3F;
   private static final float MIN_RADIUS_PX = 0.9F;
   private static final int UBO_SIZE = 48;
   private static final int VERTEX = e.AMBIENCE_VERTEX_SIZE;
   private static final int QUAD = VERTEX * 4;
   private static final g FIELD = new g();
   private static final g.i ENV = new g.i();
   private static long lastNanos;
   private static float time;
   private static float fadeLinear;
   private static float fade;
   private static float air = 1.0F;
   private static class_638 lastLevel;
   private static double lastCamX;
   private static double lastCamY;
   private static double lastCamZ;
   private static float stillFor;
   private static boolean settled;
   private static float size;
   private static float glow;
   private static float speed;
   private static float twinkle;
   private static float range;
   private static float daylight;
   private static float depthOfField;
   private static final float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static long[] order = new long[256];
   private static ByteBuffer vertices;
   private static int quads;
   private static GpuBuffer vertexBuffer;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static String lastError;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;

   private i() {
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      if (!B0.m38()) {
         long var3 = System.nanoTime();
         boolean var5 = lastNanos != 0L && var3 - lastNanos < 500000000L;
         float var6 = var5 ? Math.min((float)(var3 - lastNanos) / 1.0E9F, 0.1F) : 0.0F;
         lastNanos = var3;
         time += var6;
         class_310 var7 = class_310.method_1551();
         class_638 var8 = var7.field_1687;
         if (var8 != lastLevel) {
            FIELD.clear();
            lastLevel = var8;
            settled = false;
         }

         j var9 = y.AMBIENCE;
         float var10 = var9.enabled() ? 1.0F : 0.0F;
         fadeLinear = var5 ? approach(fadeLinear, var10, var6 / 1.6F) : var10;
         fade = fadeLinear * fadeLinear * (3.0F - 2.0F * fadeLinear);
         if (var8 != null && !(fade <= 0.0F)) {
            class_4184 var11 = var7.field_1773.method_19418();
            float var12 = var7.method_61966().method_60637(false);
            air = approach(air, var11.method_19334() == class_5636.field_27888 ? 1.0F : 0.0F, settled ? var6 / 0.4F : 1.0F);
            b var13 = b.byName(var9.style.get());
            ease(var9, var6);
            prepare(var8, var11, var9, var12, var6);
            FIELD.populate(var13, target(var13, var9.amount.floatValue()));
            FIELD.update(ENV, var6);
            settled = true;
            quads = air > 0.0F ? build(var11) : 0;
            if (timing) {
               timingCpu = timingCpu + (System.nanoTime() - var3) / 1000000.0;
            }

            if (quads != 0 && ready()) {
               class_9916 var14 = var0.method_61911("uwuclient_ambience");
               class_9925 var15;
               if (var1.field_53094 != null) {
                  var1.field_53094 = var14.method_61933(var1.field_53094);
                  var14.method_61928(var1.field_53091);
                  var15 = var1.field_53094;
               } else {
                  var1.field_53091 = var14.method_61933(var1.field_53091);
                  var15 = var1.field_53091;
               }

               class_9925 var16 = var1.field_53091;
               int var17 = quads;
               var14.method_61929(() -> {
                  RenderSystem.setShaderFog(var2);
                  draw((class_276)var15.get(), (class_276)var16.get(), var17);
               });
            }
         } else {
            FIELD.clear();
            settled = false;
         }
      }
   }

   private static void ease(j var0, float var1) {
      s var2 = s.resolve(var0.palette.get(), var0.color.argb());
      set(paletteTarget, 0, var2.first);
      set(paletteTarget, 3, var2.second);
      set(paletteTarget, 6, var2.accent);
      float var3 = settled ? 1.0F - (float)Math.exp(-var1 * 3.5) : 1.0F;

      for (int var4 = 0; var4 < palette.length; var4++) {
         palette[var4] = palette[var4] + (paletteTarget[var4] - palette[var4]) * var3;
      }

      size = size + (var0.size.floatValue() - size) * var3;
      glow = glow + (var0.glow.floatValue() - glow) * var3;
      speed = speed + (var0.speed.floatValue() - speed) * var3;
      twinkle = twinkle + (var0.twinkle.floatValue() - twinkle) * var3;
      range = range + (var0.range.floatValue() - range) * var3;
      daylight = daylight + (var0.daylight.floatValue() - daylight) * var3;
      depthOfField = depthOfField + ((var0.depthOfField.enabled() ? 1.0F : 0.0F) - depthOfField) * var3;
   }

   private static void prepare(class_638 var0, class_4184 var1, j var2, float var3, float var4) {
      g.i var5 = ENV;
      class_243 var6 = var1.method_71156();
      var5.level = var0;
      var5.camX = var6.field_1352;
      var5.camY = var6.field_1351;
      var5.camZ = var6.field_1350;
      var5.radius = range;
      var5.height = Math.max(4.0F, range * 0.38F);
      var5.time = time;
      var5.speed = speed;
      var5.rain = var0.method_8430(var3);
      var5.daylight = daylight;
      var5.react = var2.react.enabled();
      var5.day = 0.0F;
      if (var0.method_8597().comp_642()) {
         float var7 = (Float)var1.method_75756().method_75689(class_12206.field_64340, var3) * (float) (Math.PI / 180.0);
         var5.day = g.smoothstep(-0.12F, 0.32F, class_3532.method_15362(var7));
      }

      float var15 = time * 0.013F + 0.9F * class_3532.method_15374(time * 0.031F);
      float var8 = (0.65F + 0.35F * class_3532.method_15374(time * 0.047F + 1.3F)) * (1.0F + 0.8F * var5.rain);
      var5.breezeX = class_3532.method_15362(var15) * var8;
      var5.breezeZ = class_3532.method_15374(var15) * var8;
      var5.players = 0;
      double var9 = range + 4.0;

      for (class_1657 var12 : var0.method_18456()) {
         if (var5.players == 8) {
            break;
         }

         class_243 var13 = var12.method_30950(var3);
         if (!var12.method_7325() && !(var13.method_1025(var6) > var9 * var9)) {
            int var14 = var5.players++;
            var5.playerX[var14] = var13.field_1352;
            var5.playerY[var14] = var13.field_1351;
            var5.playerZ[var14] = var13.field_1350;
            var5.playerHeight[var14] = var12.method_17682();
            var5.playerVX[var14] = (float)(var12.method_23317() - var12.field_6014) * 20.0F;
            var5.playerVY[var14] = (float)(var12.method_23318() - var12.field_6036) * 20.0F;
            var5.playerVZ[var14] = (float)(var12.method_23321() - var12.field_5969) * 20.0F;
         }
      }

      class_746 var16 = class_310.method_1551().field_1724;
      boolean var17 = var16 != null
         && Math.abs(var16.method_23317() - var16.field_6014)
               + Math.abs(var16.method_23318() - var16.field_6036)
               + Math.abs(var16.method_23321() - var16.field_5969)
            < 0.01;
      stillFor = var17 ? stillFor + var4 : 0.0F;
      var5.gather = var2.curious.enabled() ? g.smoothstep(2.0F, 6.0F, stillFor) : 0.0F;
      if (var16 != null) {
         class_243 var18 = var16.method_30950(var3);
         var5.homeX = var18.field_1352;
         var5.homeY = var18.field_1351;
         var5.homeZ = var18.field_1350;
      }

      double var19 = Math.max(Math.abs(var6.field_1352 - lastCamX), Math.max(Math.abs(var6.field_1351 - lastCamY), Math.abs(var6.field_1350 - lastCamZ)));
      if (settled && var19 > Math.max(8.0, range * 0.5)) {
         FIELD.scatter();
      }

      lastCamX = var6.field_1352;
      lastCamY = var6.field_1351;
      lastCamZ = var6.field_1350;
   }

   private static int target(b var0, float var1) {
      return Math.round(ENV.radius * 15.0F * var0.density * var1);
   }

   private static int build(class_4184 var0) {
      g var1 = FIELD;
      Vector3fc var2 = var0.method_19335();
      float var3 = var2.x();
      float var4 = var2.y();
      float var5 = var2.z();
      if (order.length < var1.count) {
         order = new long[Math.max(var1.count, order.length * 2)];
      }

      int var6 = 0;

      for (int var7 = 0; var7 < var1.count; var7++) {
         if (!(var1.visibility[var7] <= 0.003F)) {
            float var8 = (float)(var1.x[var7] - ENV.camX);
            float var9 = (float)(var1.y[var7] - ENV.camY);
            float var10 = (float)(var1.z[var7] - ENV.camZ);
            float var11 = var8 * var3 + var9 * var4 + var10 * var5;
            if (!(var11 < (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10) * 0.17F - 0.6F)) {
               order[var6++] = (long)Float.floatToRawIntBits(Math.max(var11, 0.0F)) << 32 | var7;
            }
         }
      }

      if (var6 == 0) {
         return 0;
      } else {
         Arrays.sort(order, 0, var6);
         ensureVertices(var6);
         long var12 = MemoryUtil.memAddress(vertices);
         float var13 = fade * air;

         for (int var14 = 0; var14 < var6; var14++) {
            write(var12 + (long)var14 * QUAD, (int)order[var6 - 1 - var14], var13);
         }

         vertices.clear().limit(var6 * QUAD);
         return var6;
      }
   }

   private static void write(long var0, int var2, float var3) {
      g var4 = FIELD;
      b var5 = b.ALL.get(var4.style[var2]);
      float var6 = var4.visibility[var2] * var3;
      if (var5.shape == 0 || var5.shape == 1) {
         var6 *= 1.0F - 0.35F * ENV.rain;
      }

      float var7 = var4.hue[var2];
      int var8 = var7 < 0.6F ? 0 : 3;
      float var9 = var7 < 0.6F ? var7 / 0.6F : (var7 - 0.6F) / 0.4F;
      float var10 = palette[var8] + (palette[var8 + 3] - palette[var8]) * var9;
      float var11 = palette[var8 + 1] + (palette[var8 + 4] - palette[var8 + 1]) * var9;
      float var12 = palette[var8 + 2] + (palette[var8 + 5] - palette[var8 + 2]) * var9;
      float var13 = var5.whiteness;
      float var14 = var10 + (1.0F - var10) * var13;
      float var15 = var11 + (1.0F - var11) * var13;
      float var16 = var12 + (1.0F - var12) * var13;
      if (var5.shape == 2 || var5.shape == 3) {
         float var17 = Math.max(var4.blockLight[var2] * 0.9F, var4.skyLight[var2] * (0.25F + 0.75F * ENV.day));
         float var18 = var5.shape == 2 ? 0.85F : 0.7F;
         float var19 = var18 + (1.0F - var18) * var17;
         var14 *= var19;
         var15 *= var19;
         var16 *= var19;
      }

      float var24 = var4.phase[var2] + time * var4.rate[var2];
      float var25 = 1.0F;
      float var26 = 0.0F;
      switch (var5.shape) {
         case 0:
            var25 = 1.0F - twinkle * 0.55F * (0.5F + 0.5F * class_3532.method_15374(var24));
            break;
         case 1:
            var25 = 1.0F - twinkle * 0.45F;
            var26 = twinkle * 1.4F * (float)Math.pow(0.5F + 0.5F * class_3532.method_15374(var24 * 1.6F), 12.0);
            break;
         case 2:
            var26 = 0.58F + 0.16F * var4.seed[var2];
            break;
         case 3:
            var26 = twinkle * 0.9F * (float)Math.pow(0.5F + 0.5F * class_3532.method_15374(var24 * 1.3F), 28.0);
      }

      float var20 = var4.size[var2] * size;
      double var21 = var4.y[var2];
      if (var5.shape == 3 && var4.state[var2] == 2) {
         var20 *= (float)Math.sqrt(Math.max(0.0F, var4.rest[var2] / var4.restTotal[var2]));
      } else if (var4.state[var2] == 3) {
         var21 += 0.008 * class_3532.method_15374(time * 2.2F + var4.phase[var2]);
      }

      boolean var23 = var5.shape == 2;
      MemoryUtil.memPutFloat(var0, (float)(var4.x[var2] - ENV.camX));
      MemoryUtil.memPutFloat(var0 + 4L, (float)(var21 - ENV.camY));
      MemoryUtil.memPutFloat(var0 + 8L, (float)(var4.z[var2] - ENV.camZ));
      MemoryUtil.memPutFloat(var0 + 12L, var20);
      MemoryUtil.memPutFloat(var0 + 16L, var5.shape);
      MemoryUtil.memPutFloat(var0 + 20L, var4.turn[var2]);
      MemoryUtil.memPutFloat(var0 + 24L, var4.seed[var2]);
      MemoryUtil.memPutFloat(var0 + 28L, var26);
      MemoryUtil.memPutFloat(var0 + 32L, var23 ? var4.qx[var2] : 0.0F);
      MemoryUtil.memPutFloat(var0 + 36L, var23 ? var4.qy[var2] : 0.0F);
      MemoryUtil.memPutFloat(var0 + 40L, var23 ? var4.qz[var2] : 0.0F);
      MemoryUtil.memPutFloat(var0 + 44L, var23 ? var4.qw[var2] : 1.0F);
      putColor(var0 + 48L, var14, var15, var16, var6 * var5.opacity * Math.min(var25, 1.0F));
      putColor(var0 + 52L, var10, var11, var12, var6 * var5.glow * var25);
      MemoryUtil.memCopy(var0, var0 + VERTEX, VERTEX);
      MemoryUtil.memCopy(var0, var0 + VERTEX * 2L, VERTEX);
      MemoryUtil.memCopy(var0, var0 + VERTEX * 3L, VERTEX);
   }

   private static void putColor(long var0, float var2, float var3, float var4, float var5) {
      MemoryUtil.memPutByte(var0, (byte)channel(var2));
      MemoryUtil.memPutByte(var0 + 1L, (byte)channel(var3));
      MemoryUtil.memPutByte(var0 + 2L, (byte)channel(var4));
      MemoryUtil.memPutByte(var0 + 3L, (byte)channel(var5));
   }

   private static int channel(float var0) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
   }

   private static void ensureVertices(int var0) {
      int var1 = var0 * QUAD;
      if (vertices == null || vertices.capacity() < var1) {
         int var2 = Math.max(var1, vertices == null ? 64 * QUAD : vertices.capacity() * 2);
         vertices = vertices == null ? MemoryUtil.memAlloc(var2) : MemoryUtil.memRealloc(vertices, var2);
      }
   }

   private static boolean ready() {
      return RenderSystem.getDevice().precompilePipeline(x.AMBIENCE).isValid();
   }

   private static void draw(class_276 var0, class_276 var1, int var2) {
      try {
         GpuTextureView var3 = var0.method_71639();
         GpuTextureView var24 = var1.method_71640();
         if (var3 == null || var24 == null) {
            return;
         }

         GpuDevice var5 = RenderSystem.getDevice();
         CommandEncoder var6 = var5.createCommandEncoder();
         ensureBuffers(var5, var2 * QUAD);
         var6.writeToBuffer(vertexBuffer.slice(0L, (long)var2 * QUAD), vertices);
         Std140Builder var7 = Std140Builder.intoBuffer(staging.clear())
            .putVec4(0.05F, class_310.method_1551().field_1773.method_32796(), 0.3F, 0.0F)
            .putVec4(var3.getWidth(0), var3.getHeight(0), 0.9F, 0.0F)
            .putVec4(glow, depthOfField, twinkle, 0.0F);
         var6.writeToBuffer(uniforms.slice(), var7.get());
         GpuBufferSlice var8 = RenderSystem.getDynamicUniforms()
            .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
         class_5590 var9 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var10 = var9.method_68274(var2 * 6);
         GpuQuery var11 = timing ? beginTiming(var6) : null;

         try {
            RenderPass var12 = var6.createRenderPass(() -> "uwu client ambience", var3, OptionalInt.empty());

            try {
               var12.setPipeline(x.AMBIENCE);
               RenderSystem.bindDefaultUniforms(var12);
               var12.setUniform("DynamicTransforms", var8);
               var12.setUniform("UwuClientAmbience", uniforms);
               var12.bindTexture("DepthSampler", var24, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var12.setVertexBuffer(0, vertexBuffer);
               var12.setIndexBuffer(var10, var9.method_31924());
               var12.drawIndexed(0, 0, var2 * 6, 1);
            } catch (Throwable var21) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var20) {
                     var21.addSuppressed(var20);
                  }
               }

               throw var21;
            }

            if (var12 != null) {
               var12.close();
            }
         } finally {
            if (var11 != null) {
               var6.timerQueryEnd(var11);
               pendingQuery = var11;
            }
         }
      } catch (Throwable var23) {
         String var4 = var23.toString();
         if (!var4.equals(lastError)) {
            lastError = var4;
            qo.LOGGER.error("uwu client ambience failed to draw", var23);
         }
      }
   }

   private static void ensureBuffers(GpuDevice var0, int var1) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client ambience uniforms", 136, 48L);
         staging = MemoryUtil.memAlloc(48);
      }

      if (vertexBuffer == null || vertexBuffer.size() < var1) {
         long var2 = 65536L;

         while (var2 < var1) {
            var2 <<= 1;
         }

         if (vertexBuffer != null) {
            vertexBuffer.close();
         }

         vertexBuffer = var0.createBuffer(() -> "uwu client ambience vertices", 40, var2);
      }
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingGpu = 0.0;
      timingCpu = 0.0;
      timingFrames = 0;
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
         if (++timingFrames == 240) {
            qo.LOGGER
               .info(
                  "uwu client ambience: {} ms CPU, {} ms GPU per frame ({} particles, {} drawn, {})",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     FIELD.count,
                     quads,
                     y.AMBIENCE.style.get()
                  }
               );
            timingGpu = 0.0;
            timingCpu = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void set(float[] var0, int var1, int var2) {
      var0[var1] = (var2 >> 16 & 0xFF) / 255.0F;
      var0[var1 + 1] = (var2 >> 8 & 0xFF) / 255.0F;
      var0[var1 + 2] = (var2 & 0xFF) / 255.0F;
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }
}
