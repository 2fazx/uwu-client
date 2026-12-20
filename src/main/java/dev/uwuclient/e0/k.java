package dev.uwuclient.e0;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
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
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import org.lwjgl.opengl.GL11;

final class k {
   static final int TILE_BYTES = 12;
   static final RenderPipeline LAYER = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/light_debug"))
      .withVertexShader(qo.id("core/light_debug"))
      .withFragmentShader(qo.id("core/light_debug"))
      .withUniform("UwuClientLightDebug", class_10789.field_60031)
      .withUniform("LdTiles", class_10789.field_60032, TextureFormat.RGBA8)
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   static final RenderPipeline HAZE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/light_debug_haze"))
      .withVertexShader(qo.id("core/light_debug"))
      .withFragmentShader(qo.id("core/light_debug"))
      .withShaderDefine("HAZE")
      .withUniform("UwuClientLightDebug", class_10789.field_60031)
      .withUniform("LdTiles", class_10789.field_60032, TextureFormat.RGBA8)
      .withSampler("DepthSampler")
      .withBlend(new BlendFunction(SourceFactor.ONE_MINUS_DST_COLOR, DestFactor.ONE, SourceFactor.ONE_MINUS_DST_ALPHA, DestFactor.ONE))
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   static final RenderPipeline COMPOSITE = composite(false);
   static final RenderPipeline COMPOSITE_MASKED = composite(true);
   static final k WORLD = new k("world");
   private static int maxTiles = -1;
   private final String name;
   private GpuTexture layerColor;
   private GpuTexture layerDepth;
   private GpuTextureView layerColorView;
   private GpuTextureView layerDepthView;
   private int layerWidth;
   private int layerHeight;
   private GpuBuffer tileBuffer;
   private GpuBuffer uniforms;

   k(String var1) {
      this.name = var1;
   }

   private static RenderPipeline composite(boolean var0) {
      Builder var1 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id(var0 ? "pipeline/light_debug_composite_masked" : "pipeline/light_debug_composite"))
         .withVertexShader(qo.id("core/light_debug_composite"))
         .withFragmentShader(qo.id("core/light_debug_composite"))
         .withSampler("LayerSampler")
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var0) {
         var1.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var1.build();
   }

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(LAYER).isValid() && var0.precompilePipeline(HAZE).isValid() && var0.precompilePipeline(COMPOSITE).isValid();
   }

   static int maxTiles() {
      if (maxTiles < 0) {
         int var0 = GL11.glGetInteger(35883);
         maxTiles = Math.max(65536, var0) / 3;
      }

      return maxTiles;
   }

   void uploadTiles(ByteBuffer var1) {
      int var2 = var1.remaining();
      if (var2 != 0) {
         GpuDevice var3 = RenderSystem.getDevice();
         if (this.tileBuffer == null || this.tileBuffer.size() < var2) {
            if (this.tileBuffer != null) {
               this.tileBuffer.close();
            }

            long var4 = Math.max(var2 + var2 / 2L, 12288L);
            this.tileBuffer = var3.createBuffer(() -> "uwu client light debug tiles (" + this.name + ")", 264, var4);
         }

         var3.createCommandEncoder().writeToBuffer(this.tileBuffer.slice(0L, var2), var1);
      }
   }

   void draw(int var1, ByteBuffer var2, boolean var3, GpuTextureView var4, GpuTextureView var5, GpuTextureView var6, GpuQuery var7) {
      GpuDevice var8 = RenderSystem.getDevice();
      CommandEncoder var9 = var8.createCommandEncoder();

      try {
         if (var1 <= 0 || this.tileBuffer == null) {
            return;
         }

         int var10 = var4.getWidth(0);
         int var11 = var4.getHeight(0);
         this.ensureLayer(var8, var10, var11);
         if (this.uniforms == null) {
            this.uniforms = var8.createBuffer(() -> "uwu client light debug uniforms (" + this.name + ")", 136, 480L);
         }

         var9.writeToBuffer(this.uniforms.slice(), var2);
         class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         RenderPass var13 = var9.createRenderPass(
            () -> "uwu client light debug", this.layerColorView, OptionalInt.of(0), this.layerDepthView, OptionalDouble.of(1.0)
         );

         try {
            for (RenderPipeline var17 : var3 ? new RenderPipeline[]{HAZE, LAYER} : new RenderPipeline[]{HAZE}) {
               var13.setPipeline(var17);
               var13.setUniform("UwuClientLightDebug", this.uniforms);
               var13.setUniform("LdTiles", this.tileBuffer);
               var13.bindTexture("DepthSampler", var5, var12);
               var13.draw(0, var1 * 6);
            }
         } catch (Throwable var27) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var25) {
                  var27.addSuppressed(var25);
               }
            }

            throw var27;
         }

         if (var13 != null) {
            var13.close();
         }

         boolean var29 = var6 != null && var8.precompilePipeline(COMPOSITE_MASKED).isValid();
         RenderPass var30 = var9.createRenderPass(() -> "uwu client light debug composite", var4, OptionalInt.empty());

         try {
            var30.setPipeline(var29 ? COMPOSITE_MASKED : COMPOSITE);
            var30.bindTexture("LayerSampler", this.layerColorView, var12);
            if (var29) {
               var30.bindTexture("HandMaskSampler", var6, var12);
            }

            var30.draw(0, 6);
         } catch (Throwable var26) {
            if (var30 != null) {
               try {
                  var30.close();
               } catch (Throwable var24) {
                  var26.addSuppressed(var24);
               }
            }

            throw var26;
         }

         if (var30 != null) {
            var30.close();
         }
      } finally {
         if (var7 != null) {
            var9.timerQueryEnd(var7);
         }
      }
   }

   private void ensureLayer(GpuDevice var1, int var2, int var3) {
      if (this.layerColor == null || this.layerWidth != var2 || this.layerHeight != var3) {
         this.closeLayer();
         byte var4 = 12;
         this.layerColor = var1.createTexture(() -> "uwu client light debug layer (" + this.name + ")", var4, TextureFormat.RGBA8, var2, var3, 1, 1);
         this.layerDepth = var1.createTexture(() -> "uwu client light debug layer depth (" + this.name + ")", var4, TextureFormat.DEPTH32, var2, var3, 1, 1);
         this.layerColorView = var1.createTextureView(this.layerColor);
         this.layerDepthView = var1.createTextureView(this.layerDepth);
         this.layerWidth = var2;
         this.layerHeight = var3;
      }
   }

   private void closeLayer() {
      if (this.layerColorView != null) {
         this.layerColorView.close();
      }

      if (this.layerDepthView != null) {
         this.layerDepthView.close();
      }

      if (this.layerColor != null) {
         this.layerColor.close();
      }

      if (this.layerDepth != null) {
         this.layerDepth.close();
      }

      this.layerColor = this.layerDepth = null;
      this.layerColorView = this.layerDepthView = null;
      this.layerWidth = this.layerHeight = 0;
   }

   void close() {
      this.closeLayer();
      if (this.tileBuffer != null) {
         this.tileBuffer.close();
         this.tileBuffer = null;
      }

      if (this.uniforms != null) {
         this.uniforms.close();
         this.uniforms = null;
      }
   }
}
