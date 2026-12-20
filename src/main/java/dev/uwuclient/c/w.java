package dev.uwuclient.c;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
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
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import org.lwjgl.system.MemoryUtil;

final class w {
   static final VertexFormat FORMAT = VertexFormat.builder()
      .add("PrimA", dev.uwuclient.er.p.e.POS_LOCAL)
      .add("PrimB", dev.uwuclient.er.p.e.UV_SIZE)
      .add("PrimC", dev.uwuclient.er.p.e.RADII)
      .add("PrimD", dev.uwuclient.er.p.e.PARAMS)
      .add("PrimE", dev.uwuclient.er.p.e.CLIP)
      .add("PrimF", dev.uwuclient.er.p.e.EXTRA)
      .add("Color", VertexFormatElement.COLOR)
      .build();
   private static final int UBO_SIZE = 208;
   static final RenderPipeline LAYER = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/esp"))
      .withVertexShader(qo.id("core/esp"))
      .withFragmentShader(qo.id("core/esp"))
      .withUniform("UwuClientEsp", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(FORMAT, class_5596.field_27382)
      .build();
   static final RenderPipeline COMPOSITE = composite(false);
   static final RenderPipeline COMPOSITE_MASKED = composite(true);
   private static GpuTexture layerColor;
   private static GpuTexture layerDepth;
   private static GpuTexture layerLines;
   private static GpuTextureView layerColorView;
   private static GpuTextureView layerDepthView;
   private static GpuTextureView layerLinesView;
   private static int layerWidth;
   private static int layerHeight;
   private static GpuBuffer vertexBuffer;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;

   private w() {
   }

   private static RenderPipeline composite(boolean var0) {
      Builder var1 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id(var0 ? "pipeline/esp_composite_masked" : "pipeline/esp_composite"))
         .withVertexShader(qo.id("core/esp_composite"))
         .withFragmentShader(qo.id("core/esp_composite"))
         .withSampler("LayerSampler")
         .withSampler("LineSampler")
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
      return var0.precompilePipeline(LAYER).isValid() && var0.precompilePipeline(COMPOSITE).isValid();
   }

   static void draw(s var0, x var1, GpuTextureView var2, GpuTextureView var3, GpuTextureView var4, GpuQuery var5) {
      int var6 = var0.boxQuads();
      int var7 = var0.lineQuads();
      GpuDevice var8 = RenderSystem.getDevice();
      CommandEncoder var9 = var8.createCommandEncoder();

      try {
         if (var6 + var7 != 0) {
            int var10 = var2.getWidth(0);
            int var11 = var2.getHeight(0);
            ensureLayer(var8, var10, var11);
            upload(var8, var9, var0, var1, var10, var11);
            class_5590 var12 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var13 = var12.method_68274(Math.max(var6, var7) * 6);
            layer(var9, "uwu client ESP", layerColorView, var3, var13, var12, 0, var6);
            layer(var9, "uwu client ESP lines", layerLinesView, var3, var13, var12, var6 * 4, var7);
            boolean var14 = var4 != null && var8.precompilePipeline(COMPOSITE_MASKED).isValid();
            RenderPass var15 = var9.createRenderPass(() -> "uwu client ESP composite", var2, OptionalInt.empty());

            try {
               var15.setPipeline(var14 ? COMPOSITE_MASKED : COMPOSITE);
               var15.bindTexture("LayerSampler", layerColorView, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var15.bindTexture("LineSampler", layerLinesView, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               if (var14) {
                  var15.bindTexture("HandMaskSampler", var4, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               }

               var15.draw(0, 6);
            } catch (Throwable var23) {
               if (var15 != null) {
                  try {
                     var15.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }
               }

               throw var23;
            }

            if (var15 != null) {
               var15.close();
            }

            return;
         }
      } finally {
         if (var5 != null) {
            var9.timerQueryEnd(var5);
         }
      }
   }

   private static void layer(CommandEncoder var0, String var1, GpuTextureView var2, GpuTextureView var3, GpuBuffer var4, class_5590 var5, int var6, int var7) {
      RenderPass var8 = var0.createRenderPass(() -> var1, var2, OptionalInt.of(0), layerDepthView, OptionalDouble.of(1.0));

      label40: {
         try {
            if (var7 == 0) {
               break label40;
            }

            var8.setPipeline(LAYER);
            var8.setUniform("UwuClientEsp", uniforms);
            var8.bindTexture("DepthSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
            var8.setVertexBuffer(0, vertexBuffer);
            var8.setIndexBuffer(var4, var5.method_31924());
            var8.drawIndexed(var6, 0, var7 * 6, 1);
         } catch (Throwable var12) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var8 != null) {
            var8.close();
         }

         return;
      }

      if (var8 != null) {
         var8.close();
      }
   }

   private static void upload(GpuDevice var0, CommandEncoder var1, s var2, x var3, int var4, int var5) {
      ByteBuffer var6 = var2.boxData();
      ByteBuffer var7 = var2.lineData();
      int var8 = var6.remaining();
      int var9 = var8 + var7.remaining();
      if (vertexBuffer == null || vertexBuffer.size() < var9) {
         if (vertexBuffer != null) {
            vertexBuffer.close();
         }

         int var10 = Math.max(var9 + var9 / 2, 819200);
         vertexBuffer = var0.createBuffer(() -> "uwu client ESP vertices", 40, var10);
      }

      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client ESP uniforms", 136, 208L);
         staging = MemoryUtil.memAlloc(208);
      }

      if (var8 > 0) {
         var1.writeToBuffer(vertexBuffer.slice(0L, var8), var6);
      }

      if (var9 > var8) {
         var1.writeToBuffer(vertexBuffer.slice(var8, var9 - var8), var7);
      }

      Std140Builder var11 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(var3.viewProj)
         .putMat4f(var3.inverse)
         .putVec4(var4, var5, var3.time, 0.0F)
         .putVec4(var3.right.x, var3.right.y, var3.right.z, 0.0F)
         .putVec4(var3.up.x, var3.up.y, var3.up.z, 0.0F)
         .putVec4(var3.originX, var3.originY, var3.stub, var3.focal)
         .putVec4(var3.forward.x, var3.forward.y, var3.forward.z, 0.0F);
      var1.writeToBuffer(uniforms.slice(), var11.get());
   }

   private static void ensureLayer(GpuDevice var0, int var1, int var2) {
      if (layerColor == null || layerWidth != var1 || layerHeight != var2) {
         closeLayer();
         byte var3 = 12;
         layerColor = var0.createTexture(() -> "uwu client ESP layer", var3, TextureFormat.RGBA8, var1, var2, 1, 1);
         layerLines = var0.createTexture(() -> "uwu client ESP lines", var3, TextureFormat.RGBA8, var1, var2, 1, 1);
         layerDepth = var0.createTexture(() -> "uwu client ESP layer depth", var3, TextureFormat.DEPTH32, var1, var2, 1, 1);
         layerColorView = var0.createTextureView(layerColor);
         layerLinesView = var0.createTextureView(layerLines);
         layerDepthView = var0.createTextureView(layerDepth);
         layerWidth = var1;
         layerHeight = var2;
      }
   }

   static void closeLayer() {
      if (layerColorView != null) {
         layerColorView.close();
      }

      if (layerLinesView != null) {
         layerLinesView.close();
      }

      if (layerLines != null) {
         layerLines.close();
      }

      if (layerDepthView != null) {
         layerDepthView.close();
      }

      if (layerColor != null) {
         layerColor.close();
      }

      if (layerDepth != null) {
         layerDepth.close();
      }

      layerLines = null;
      layerDepth = null;
      layerColor = null;
      layerLinesView = null;
      layerDepthView = null;
      layerColorView = null;
      layerHeight = 0;
      layerWidth = 0;
   }
}
