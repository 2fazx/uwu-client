package dev.uwuclient.packages.client.w;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.packages.client.qs.f;
import dev.uwuclient.w.y;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public final class t {
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(t.class, "l9ouj2JWeukZIXQWMfdb/j/zB8asWjgJcTRJm4nBg88HWKyJe2Pw7TrqEmJ8jxtctCMaD+6BZA==")))
      .withVertexShader(qo.id(NativeModuleVault.literal(t.class, "uw4iQ55N6DT6vE3zXoiZKlOmhcQBMcvXflYwiQm/No9s3r3Jiw6OEJxtd80fpA1fpChQ")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(t.class, "NtmLRjF7FZjNJYisbp27vLS9av0x4TMiuDeU1YwIp/H4HwyLP1VVYFu+teSX+igOXBID")))
      .withUniform(NativeModuleVault.literal(t.class, "weWfnvpAZUPJH3NpncYAh7HZygRJE2rgJd3V86Lhgg=="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(t.class, "3G3uaJgtQDlWSyFOvs+upITeEiJenHFRjKz188iezyw5ijrB0uOjRrD8pXDm"), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(t.class, "DWt+yrZoniIkLCs5ySli96eE9rYtK09LpZP2JVUk0ElCSfLgaV5c7A=="))
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final Matrix4f inverse = new Matrix4f();
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static long lastNanos;
   private static float time;
   private static float rain;
   private static float snow;
   private static float fire;
   private static float storm;
   private static class_638 level;
   private static String error;

   private t() {
   }

   public static void capture(Matrix4f var0, Matrix4f var1) {
      inverse.set(var1).mul(var0).invert();
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      if (!f.capturing() && !dev.uwuclient.packages.client.oj.o.inUse()) {
         class_310 var3 = class_310.method_1551();
         long var4 = System.nanoTime();
         float var6 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var4 - lastNanos) * 1.0E-9F);
         lastNanos = var4;
         if (level != var3.field_1687) {
            storm = 0.0F;
            fire = 0.0F;
            snow = 0.0F;
            rain = 0.0F;
            level = var3.field_1687;
         }

         if (level != null) {
            if (var3.method_1493()) {
               var6 = 0.0F;
            }

            time += var6;
            y var7 = dev.uwuclient.eb.y.WEATHER;
            boolean var8 = var7.enabled() && var3.field_1773.method_19418().method_19334() == class_5636.field_27888;
            float var9 = 1.0F - (float)Math.exp(-var6 * 1.6);
            rain = rain + ((var8 && var7.mode.is("Rain") ? 1 : 0) - rain) * var9;
            snow = snow + ((var8 && var7.mode.is("Snow") ? 1 : 0) - snow) * var9;
            fire = fire + ((var8 && var7.mode.is("Fire") ? 1 : 0) - fire) * var9;
            storm = storm + ((var8 && var7.mode.is("Rain") && var7.storm.enabled() ? 1 : 0) - storm) * var9;
            if (!(rain + snow + fire < 0.001)) {
               class_9916 var10 = var0.method_61911("uwuclient_weather_atmosphere");
               var1.field_53091 = var10.method_61933(var1.field_53091);
               class_9925 var11 = var1.field_53091;
               var10.method_61929(
                  () -> {
                     try {
                        class_276 var4x = (class_276)var11.get();
                        GpuTextureView var5 = var4x.method_71639();
                        GpuTextureView var6x = var4x.method_71640();
                        if (var5 == null || var6x == null) {
                           return;
                        }

                        GpuDevice var7x = RenderSystem.getDevice();
                        if (!var7x.precompilePipeline(PIPELINE).isValid()) {
                           error = "Atmosphere shader compilation failed";
                           return;
                        }

                        if (uniforms == null) {
                           uniforms = var7x.createBuffer(() -> "uwu client weather sky", 136, 128L);
                           staging = MemoryUtil.memAlloc(128);
                        }

                        class_243 var8x = var3.field_1773.method_19418().method_71156();
                        ByteBuffer var9x = Std140Builder.intoBuffer(staging.clear())
                           .putMat4f(inverse)
                           .putVec4(var5.getWidth(0), var5.getHeight(0), time, u.flash())
                           .putVec4(rain, snow, fire, storm)
                           .putVec4(
                              (float)(var8x.field_1352 % 4096.0),
                              (float)var8x.field_1351,
                              (float)(var8x.field_1350 % 4096.0),
                              Math.max(196.0F, (float)var8x.field_1351 + 45.0F)
                           )
                           .putVec4(Math.max(0.18F, 1.0F - level.method_8594() / 15.0F), var7.intensity.floatValue(), dev.uwuclient.ox.d.shown(), 0.0F)
                           .get();
                        CommandEncoder var10x = var7x.createCommandEncoder();
                        var10x.writeToBuffer(uniforms.slice(), var9x);
                        RenderPass var11x = var10x.createRenderPass(() -> "uwu client weather atmosphere", var5, OptionalInt.empty());

                        try {
                           var11x.setPipeline(PIPELINE);
                           var11x.setUniform("Fog", var2);
                           var11x.setUniform("WeatherAtmosphere", uniforms);
                           var11x.bindTexture("DepthSampler", var6x, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                           var11x.draw(0, 3);
                        } catch (Throwable var15) {
                           if (var11x != null) {
                              try {
                                 var11x.close();
                              } catch (Throwable var14) {
                                 var15.addSuppressed(var14);
                              }
                           }

                           throw var15;
                        }

                        if (var11x != null) {
                           var11x.close();
                        }
                     } catch (Exception var16) {
                        if (!var16.toString().equals(error)) {
                           qo.LOGGER.error("Weather atmosphere rendering failed", var16);
                        }

                        error = var16.toString();
                     }
                  }
               );
            }
         }
      }
   }

   public static String lastError() {
      return error;
   }

   public static float storminess() {
      return storm * (1.0F - dev.uwuclient.ox.d.shown());
   }

   public static boolean hideVanillaClouds() {
      return storminess() > 0.02F && error == null;
   }

   public static void close() {
      if (uniforms != null) {
         uniforms.close();
         uniforms = null;
      }

      if (staging != null) {
         MemoryUtil.memFree(staging);
         staging = null;
      }

      level = null;
      storm = 0.0F;
      fire = 0.0F;
      snow = 0.0F;
      rain = 0.0F;
      lastNanos = 0L;
   }

}
