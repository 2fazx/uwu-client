package dev.uwuclient.e_;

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
import dev.uwuclient.eb.y;
import dev.uwuclient.f.h;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.lwjgl.system.MemoryUtil;

final class z {
   private static final int UBO_SIZE = 2272;
   private static final RenderPipeline[] PIPELINES = new RenderPipeline[4];
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static GpuTexture paint;
   private static GpuTextureView paintView;
   private static ByteBuffer regionBytes;
   private static GpuTexture scene;
   private static GpuTextureView sceneView;
   private static GpuTexture terrainDepth;
   private static GpuTexture opaqueDepth;
   private static GpuTextureView terrainDepthView;
   private static GpuTextureView opaqueDepthView;
   private static int sceneWidth;
   private static int sceneHeight;
   private static boolean keptTerrain;
   private static boolean keptOpaque;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private z() {
   }

   private static RenderPipeline pipeline(boolean var0, boolean var1) {
      int var2 = (var0 ? 1 : 0) | (var1 ? 2 : 0);
      if (PIPELINES[var2] != null) {
         return PIPELINES[var2];
      } else {
         Builder var3 = RenderPipeline.builder(new Snippet[0])
            .withLocation(qo.id("pipeline/chroma" + (var0 ? "_living" : "") + (var1 ? "_masked" : "")))
            .withVertexShader(qo.id("core/chroma"))
            .withFragmentShader(qo.id("core/chroma"))
            .withUniform("UwuClientChroma", class_10789.field_60031)
            .withSampler("SceneSampler")
            .withSampler("DepthSampler")
            .withSampler("PaintSampler");
         if (var0) {
            var3.withShaderDefine("LIVING").withSampler("TerrainDepthSampler").withSampler("OpaqueDepthSampler");
         }

         if (var1) {
            var3.withShaderDefine("MASKED").withSampler("HandMaskSampler");
         }

         RenderPipeline var4 = var3.withoutBlend()
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379)
            .build();
         PIPELINES[var2] = var4;
         return var4;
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
         ensureScreen(var3, var1.field_1482, var1.field_1481);
         var3.createCommandEncoder().copyTextureToTexture(var2, var0 ? opaqueDepth : terrainDepth, 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
         if (var0) {
            keptOpaque = true;
         } else {
            keptTerrain = true;
         }
      }
   }

   static void draw(class_310 var0) {
      boolean var1 = keptTerrain && keptOpaque && y.CHROMA.living.enabled();
      keptOpaque = false;
      keptTerrain = false;
      class_276 var2 = var0.method_1522();
      GpuTexture var3 = var2.method_30277();
      GpuTextureView var4 = var2.method_71639();
      GpuTextureView var5 = var2.method_71640();
      if (var3 != null && var4 != null && var5 != null) {
         GpuDevice var6 = RenderSystem.getDevice();
         GpuTextureView var7 = n.shaders ? h.draw() : null;
         RenderPipeline var8 = pipeline(var1, var7 != null);
         if (var6.precompilePipeline(var8).isValid()) {
            int var9 = var2.field_1482;
            int var10 = var2.field_1481;
            ensure(var6);
            ensureScreen(var6, var9, var10);
            CommandEncoder var11 = var6.createCommandEncoder();
            upload(var11);
            var11.copyTextureToTexture(var3, scene, 0, 0, 0, 0, 0, var9, var10);
            var11.writeToBuffer(uniforms.slice(), uniforms(var9, var10, var1));
            class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            GpuQuery var13 = timing ? beginTiming(var11) : null;

            try {
               RenderPass var14 = var11.createRenderPass(() -> "uwu client chroma", var4, OptionalInt.empty());

               try {
                  var14.setPipeline(var8);
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setUniform("UwuClientChroma", uniforms);
                  var14.bindTexture("SceneSampler", sceneView, var12);
                  var14.bindTexture("DepthSampler", var5, var12);
                  var14.bindTexture("PaintSampler", paintView, var12);
                  if (var1) {
                     var14.bindTexture("TerrainDepthSampler", terrainDepthView, var12);
                     var14.bindTexture("OpaqueDepthSampler", opaqueDepthView, var12);
                  }

                  if (var7 != null) {
                     var14.bindTexture("HandMaskSampler", var7, var12);
                  }

                  var14.draw(0, 3);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var13 != null) {
                  var11.timerQueryEnd(var13);
                  pendingQuery = var13;
               }
            }
         }
      }
   }

   private static void upload(CommandEncoder var0) {
      ByteBuffer var1 = regionBytes;
      n.PAINT.upload((var2, var3, var4) -> {
         var1.clear();
         if (var4 == null) {
            MemoryUtil.memSet(MemoryUtil.memAddress0(var1), 0, var1.capacity());
         } else {
            var1.put(var4);
            var1.clear();
         }

         var0.writeToTexture(paint, var1, class_1012.field_4997, 0, 0, var2, var3, 32, 32);
      }, Integer.MAX_VALUE);
   }

   private static ByteBuffer uniforms(int var0, int var1, boolean var2) {
      e var3 = y.CHROMA;
      o var4 = o.of(var3.tone.get());
      int var5 = var4.shadow;
      int var6 = var4.mid;
      int var7 = var4.light;
      if (n.devTone != null) {
         var5 = n.devTone[0];
         var6 = n.devTone[1];
         var7 = n.devTone[2];
      }

      double var8 = n.camX;
      double var10 = n.camY;
      double var12 = n.camZ;
      int var14 = (int)Math.floor(var8);
      int var15 = (int)Math.floor(var10);
      int var16 = (int)Math.floor(var12);
      short var17 = 512;
      Std140Builder var18 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(n.inverse)
         .putVec4(var0, var1, 2.0F / (n.focal * var1), (float)(n.clock % 3600.0))
         .putVec4((float)(var8 - var14), (float)(var10 - var15), (float)(var12 - var16), (float)var10)
         .putIVec4(var14, var15, var16, 0)
         .putIVec4(var14 & var17 - 1, var16 & var17 - 1, n.PAINT.windowX() - var14, n.PAINT.windowZ() - var16)
         .putIVec4(Math.floorMod(n.tick(), 65534), n.PAINT.fade(), Math.min(n.blooms.size(), 64), n.debug)
         .putVec4(red(var5), green(var5), blue(var5), var3.hint.floatValue())
         .putVec4(red(var6), green(var6), blue(var6), 1.0F)
         .putVec4(red(var7), green(var7), blue(var7), Math.max(n.sky, var3.hint.floatValue()))
         .putVec4(n.flood, var2 ? 1.0F : 0.0F, 0.0F, 0.0F);
      double var19 = n.clock;
      int var21 = 0;

      for (n.d var23 : n.blooms) {
         if (var21 >= 64) {
            break;
         }

         var18.putVec4((float)(var23.x - var8), (float)(var23.y - var10), (float)(var23.z - var12), var23.radiusAt(var19))
            .putVec4(var23.wetAt(var19), 0.0F, 0.0F, 0.0F);
         var21++;
      }

      while (var21 < 64) {
         var18.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         var21++;
      }

      return var18.get();
   }

   private static void ensure(GpuDevice var0) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client chroma", 136, 2272L);
         staging = MemoryUtil.memAlloc(2272);
         regionBytes = MemoryUtil.memAlloc(4096);
         paint = var0.createTexture(() -> "uwu client chroma paint", 5, TextureFormat.RGBA8, 512, 512, 1, 1);
         paintView = var0.createTextureView(paint);
         n.PAINT.resend();
      }
   }

   private static void ensureScreen(GpuDevice var0, int var1, int var2) {
      if (scene == null || sceneWidth != var1 || sceneHeight != var2) {
         if (scene != null) {
            sceneView.close();
            scene.close();
            terrainDepthView.close();
            terrainDepth.close();
            opaqueDepthView.close();
            opaqueDepth.close();
         }

         scene = var0.createTexture(() -> "uwu client chroma scene", 5, TextureFormat.RGBA8, var1, var2, 1, 1);
         sceneView = var0.createTextureView(scene);
         terrainDepth = var0.createTexture(() -> "uwu client chroma terrain depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         terrainDepthView = var0.createTextureView(terrainDepth);
         opaqueDepth = var0.createTexture(() -> "uwu client chroma opaque depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         opaqueDepthView = var0.createTextureView(opaqueDepth);
         sceneWidth = var1;
         sceneHeight = var2;
         keptOpaque = false;
         keptTerrain = false;
      }
   }

   private static float red(int var0) {
      return (var0 >>> 16 & 0xFF) / 255.0F;
   }

   private static float green(int var0) {
      return (var0 >>> 8 & 0xFF) / 255.0F;
   }

   private static float blue(int var0) {
      return (var0 & 0xFF) / 255.0F;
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
                  "uwu client chroma: {} ms GPU per frame ({} blooms, {} regions)",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), n.blooms.size(), n.PAINT.regionCount()}
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }
}
