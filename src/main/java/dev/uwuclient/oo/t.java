package dev.uwuclient.oo;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.f.h;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Random;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.lwjgl.system.MemoryUtil;

final class t {
   static final int UBO_SIZE = 240;
   private static final int NOISE = 256;
   private static final RenderPipeline MARCH = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/haze_march"))
      .withVertexShader(qo.id("core/haze"))
      .withFragmentShader(qo.id("core/haze_march"))
      .withUniform("UwuClientHaze", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withSampler("NoiseSampler")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final RenderPipeline[] PIPELINES = new RenderPipeline[4];
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static GpuTexture noise;
   private static GpuTexture scene;
   private static GpuTexture march;
   private static GpuTexture terrainDepth;
   private static GpuTexture opaqueDepth;
   private static GpuTextureView noiseView;
   private static GpuTextureView sceneView;
   private static GpuTextureView marchView;
   private static GpuTextureView terrainDepthView;
   private static GpuTextureView opaqueDepthView;
   private static int sceneWidth;
   private static int sceneHeight;
   private static int depthWidth;
   private static int depthHeight;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private t() {
   }

   private static RenderPipeline pipeline(boolean var0, boolean var1) {
      int var2 = (var0 ? 1 : 0) | (var1 ? 2 : 0);
      RenderPipeline var3 = PIPELINES[var2];
      if (var3 != null) {
         return var3;
      } else {
         Builder var4 = RenderPipeline.builder(new Snippet[0])
            .withLocation(qo.id("pipeline/haze" + (var0 ? "_creatures" : "") + (var1 ? "_masked" : "")))
            .withVertexShader(qo.id("core/haze"))
            .withFragmentShader(qo.id("core/haze"))
            .withUniform("UwuClientHaze", class_10789.field_60031)
            .withUniform("Fog", class_10789.field_60031)
            .withSampler("SceneSampler")
            .withSampler("DepthSampler")
            .withSampler("HazeSampler")
            .withSampler("NoiseSampler");
         if (var0) {
            var4.withShaderDefine("CREATURES").withSampler("TerrainDepthSampler").withSampler("OpaqueDepthSampler");
         }

         if (var1) {
            var4.withShaderDefine("MASKED").withSampler("HandMaskSampler");
         }

         var3 = var4.withoutBlend()
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379)
            .build();
         PIPELINES[var2] = var3;
         return var3;
      }
   }

   static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingFrames = 0;
   }

   static void keepDepth(boolean var0) {
      class_276 var1 = class_310.method_1551().method_1522();
      GpuTexture var2 = var1.method_30278();
      if (var2 != null) {
         GpuDevice var3 = RenderSystem.getDevice();
         ensureDepth(var3, var1.field_1482, var1.field_1481);
         var3.createCommandEncoder().copyTextureToTexture(var2, var0 ? opaqueDepth : terrainDepth, 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
      }
   }

   static void draw(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTexture var2 = var1.method_30277();
      GpuTextureView var3 = var1.method_71639();
      GpuTextureView var4 = var1.method_71640();
      if (var2 != null && var3 != null && var4 != null && p.fog != null) {
         GpuDevice var5 = RenderSystem.getDevice();
         GpuTextureView var6 = p.shaders ? h.draw() : null;
         int var7 = var1.field_1482;
         int var8 = var1.field_1481;
         boolean var9 = p.creatures > 0.001F && p.keptTerrain && p.keptOpaque && terrainDepth != null && depthWidth == var7 && depthHeight == var8;
         RenderPipeline var10 = pipeline(var9, var6 != null);
         if (var5.precompilePipeline(MARCH).isValid() && var5.precompilePipeline(var10).isValid()) {
            ensure(var5, var7, var8);
            CommandEncoder var11 = var5.createCommandEncoder();
            var11.writeToBuffer(uniforms.slice(), uniforms(var0, var7, var8, var9));
            class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            class_12137 var13 = RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR);
            GpuQuery var14 = timing ? beginTiming(var11) : null;
            RenderPass var15 = var11.createRenderPass(() -> "uwu client haze march", marchView, OptionalInt.empty());

            try {
               var15.setPipeline(MARCH);
               RenderSystem.bindDefaultUniforms(var15);
               var15.setUniform("UwuClientHaze", uniforms);
               var15.bindTexture("DepthSampler", var4, var12);
               var15.bindTexture("NoiseSampler", noiseView, var13);
               var15.draw(0, 3);
            } catch (Throwable var26) {
               if (var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var25) {
                     var26.addSuppressed(var25);
                  }
               }

               throw var26;
            }

            if (var15 != null) {
               var15.close();
            }

            var11.copyTextureToTexture(var2, scene, 0, 0, 0, 0, 0, var7, var8);

            try {
               var15 = var11.createRenderPass(() -> "uwu client haze", var3, OptionalInt.empty());

               try {
                  var15.setPipeline(var10);
                  RenderSystem.bindDefaultUniforms(var15);
                  var15.setUniform("UwuClientHaze", uniforms);
                  var15.setUniform("Fog", p.fog);
                  var15.bindTexture("SceneSampler", sceneView, var12);
                  var15.bindTexture("DepthSampler", var4, var12);
                  var15.bindTexture("HazeSampler", marchView, var12);
                  var15.bindTexture("NoiseSampler", noiseView, var13);
                  if (var9) {
                     var15.bindTexture("TerrainDepthSampler", terrainDepthView, var12);
                     var15.bindTexture("OpaqueDepthSampler", opaqueDepthView, var12);
                  }

                  if (var6 != null) {
                     var15.bindTexture("HandMaskSampler", var6, var12);
                  }

                  var15.draw(0, 3);
               } catch (Throwable var27) {
                  if (var15 != null) {
                     try {
                        var15.close();
                     } catch (Throwable var24) {
                        var27.addSuppressed(var24);
                     }
                  }

                  throw var27;
               }

               if (var15 != null) {
                  var15.close();
               }
            } finally {
               if (var14 != null) {
                  var11.timerQueryEnd(var14);
                  pendingQuery = var14;
               }
            }
         }
      }
   }

   private static ByteBuffer uniforms(class_310 var0, int var1, int var2, boolean var3) {
      double var4 = p.camX + p.windX;
      double var6 = p.camZ + p.windZ;
      float var8 = (float)(var4 - Math.floor(var4 / 32768.0) * 32768.0);
      float var9 = (float)(var6 - Math.floor(var6 / 32768.0) * 32768.0);
      float var10 = Math.max(p.height, 1.0F);
      float var11 = p.glow * p.tune[5];
      float var12 = Math.clamp(var0.field_1690.method_38521() * 16.0F, 64.0F, 512.0F);
      return Std140Builder.intoBuffer(staging.clear())
         .putMat4f(p.inverse)
         .putVec4(var1, var2, (float)(p.clock % 3600.0), p.debug)
         .putVec4(var8, (float)p.camY, var9, p.ground)
         .putVec4(p.sigma(), 1.0F / var10, p.tune[1], 1.0F / (var10 * p.tune[2]))
         .putVec4(p.clearRadius(), p.clearRadius() + 20.0F, p.presence, 180.0F)
         .putVec4(p.near, p.far, var12, p.skyShown)
         .putVec4(p.low[0], p.low[1], p.low[2], 0.0F)
         .putVec4(p.high[0], p.high[1], p.high[2], 0.0F)
         .putVec4(p.pocket[0], p.pocket[1], p.pocket[2], p.pocketShare)
         .putVec4(p.glowColour[0] * var11, p.glowColour[1] * var11, p.glowColour[2] * var11, p.halo)
         .putVec4(p.lightDir.x, p.lightDir.y, p.lightDir.z, 0.0F)
         .putVec4(p.creatures, var3 ? 1.0F : 0.0F, 0.0F, 0.0F)
         .get();
   }

   private static void ensure(GpuDevice var0, int var1, int var2) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client haze", 136, 240L);
         staging = MemoryUtil.memAlloc(240);
         noise = var0.createTexture(() -> "uwu client haze noise", 5, TextureFormat.RGBA8, 256, 256, 1, 1);
         noiseView = var0.createTextureView(noise);
         ByteBuffer var3 = noiseTexels();
         var0.createCommandEncoder().writeToTexture(noise, var3, class_1012.field_4997, 0, 0, 0, 0, 256, 256);
         MemoryUtil.memFree(var3);
      }

      if (scene == null || sceneWidth != var1 || sceneHeight != var2) {
         if (scene != null) {
            sceneView.close();
            scene.close();
            marchView.close();
            march.close();
         }

         scene = var0.createTexture(() -> "uwu client haze scene", 5, TextureFormat.RGBA8, var1, var2, 1, 1);
         sceneView = var0.createTextureView(scene);
         march = var0.createTexture(() -> "uwu client haze march", 12, TextureFormat.RGBA8, (var1 + 1) / 2, (var2 + 1) / 2, 1, 1);
         marchView = var0.createTextureView(march);
         sceneWidth = var1;
         sceneHeight = var2;
      }
   }

   private static void ensureDepth(GpuDevice var0, int var1, int var2) {
      if (terrainDepth == null || depthWidth != var1 || depthHeight != var2) {
         if (terrainDepth != null) {
            terrainDepthView.close();
            terrainDepth.close();
            opaqueDepthView.close();
            opaqueDepth.close();
         }

         terrainDepth = var0.createTexture(() -> "uwu client haze terrain depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         terrainDepthView = var0.createTextureView(terrainDepth);
         opaqueDepth = var0.createTexture(() -> "uwu client haze opaque depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         opaqueDepthView = var0.createTextureView(opaqueDepth);
         depthWidth = var1;
         depthHeight = var2;
      }
   }

   static ByteBuffer noiseTexels() {
      byte[] var0 = new byte[262144];
      new Random(1751218789L).nextBytes(var0);
      ByteBuffer var1 = MemoryUtil.memAlloc(var0.length);
      var1.put(var0).clear();
      return var1;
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
            qo.LOGGER
               .info(
                  "uwu client haze: {} ms GPU per frame at {}x{}",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), sceneWidth, sceneHeight}
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }
}
