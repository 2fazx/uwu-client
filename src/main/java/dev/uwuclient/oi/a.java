package dev.uwuclient.oi;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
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
import dev.uwuclient.er.p.e;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

final class a {
   static final VertexFormat FORMAT = VertexFormat.builder()
      .add("Head", e.POS_LOCAL)
      .add("Tail", e.UV_SIZE)
      .add("Width", e.RADII)
      .add("Shade", e.PARAMS)
      .add("Color", VertexFormatElement.COLOR)
      .add("Color2", e.COLOR2)
      .build();
   static final int VERTEX = FORMAT.getVertexSize();
   static final int QUAD = VERTEX * 4;
   private static final int UBO_SIZE = 192;
   static final RenderPipeline WORLD = layer("aura", false);
   static final RenderPipeline PREVIEW = layer("aura_preview", true);
   static final RenderPipeline COMPOSITE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/aura_composite"))
      .withVertexShader(qo.id("core/aura_composite"))
      .withFragmentShader(qo.id("core/aura_composite"))
      .withSampler("LayerSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static GpuTexture layerColor;
   private static GpuTexture layerDepth;
   private static GpuTextureView layerColorView;
   private static GpuTextureView layerDepthView;
   private static int layerWidth;
   private static int layerHeight;

   private a() {
   }

   private static RenderPipeline layer(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/aura"))
         .withFragmentShader(qo.id("core/aura"))
         .withUniform("UwuClientAura", class_10789.field_60031)
         .withoutBlend()
         .withDepthWrite(true)
         .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(FORMAT, class_5596.field_27382);
      if (var1) {
         var2.withShaderDefine("AURA_PREVIEW");
      } else {
         var2.withUniform("Fog", class_10789.field_60031).withSampler("DepthSampler");
      }

      return var2.build();
   }

   static boolean ready(RenderPipeline var0) {
      GpuDevice var1 = RenderSystem.getDevice();
      return var1.precompilePipeline(var0).isValid() && (var0 != WORLD || var1.precompilePipeline(COMPOSITE).isValid());
   }

   static void drawWorld(a.w var0, a.m var1, GpuTextureView var2, GpuTextureView var3, GpuBufferSlice var4, GpuQuery var5) {
      int var6 = var0.quads();
      if (var6 != 0) {
         GpuDevice var7 = RenderSystem.getDevice();
         CommandEncoder var8 = var7.createCommandEncoder();
         int var9 = var2.getWidth(0);
         int var10 = var2.getHeight(0);
         ensureLayer(var7, var9, var10);
         var0.upload(var7, var8, var1, (float)var9, (float)var10);
         class_5590 var11 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var12 = var11.method_68274(var6 * 6);

         try {
            RenderPass var13 = var8.createRenderPass(() -> "uwu client aura", layerColorView, OptionalInt.of(0), layerDepthView, OptionalDouble.of(1.0));

            try {
               var13.setPipeline(WORLD);
               var13.setUniform("UwuClientAura", var0.uniforms);
               var13.setUniform("Fog", var4);
               var13.bindTexture("DepthSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var13.setVertexBuffer(0, var0.vertexBuffer);
               var13.setIndexBuffer(var12, var11.method_31924());
               var13.drawIndexed(0, 0, var6 * 6, 1);
            } catch (Throwable var25) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var23) {
                     var25.addSuppressed(var23);
                  }
               }

               throw var25;
            }

            if (var13 != null) {
               var13.close();
            }

            var13 = var8.createRenderPass(() -> "uwu client aura composite", var2, OptionalInt.empty());

            try {
               var13.setPipeline(COMPOSITE);
               var13.bindTexture("LayerSampler", layerColorView, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var13.draw(0, 6);
            } catch (Throwable var24) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var22) {
                     var24.addSuppressed(var22);
                  }
               }

               throw var24;
            }

            if (var13 != null) {
               var13.close();
            }
         } finally {
            if (var5 != null) {
               var8.timerQueryEnd(var5);
            }
         }
      }
   }

   static void drawPreview(a.w var0, a.m var1, class_6367 var2) {
      GpuDevice var3 = RenderSystem.getDevice();
      CommandEncoder var4 = var3.createCommandEncoder();
      GpuTextureView var5 = var2.method_71639();
      GpuTextureView var6 = var2.method_71640();
      if (var5 != null && var6 != null) {
         int var7 = var0.quads();
         if (var7 == 0) {
            var4.clearColorTexture(var5.texture(), 0);
         } else {
            var0.upload(var3, var4, var1, (float)var5.getWidth(0), (float)var5.getHeight(0));
            class_5590 var8 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var9 = var8.method_68274(var7 * 6);
            RenderPass var10 = var4.createRenderPass(() -> "uwu client aura " + var0.name, var5, OptionalInt.of(0), var6, OptionalDouble.of(1.0));

            try {
               var10.setPipeline(PREVIEW);
               var10.setUniform("UwuClientAura", var0.uniforms);
               var10.setVertexBuffer(0, var0.vertexBuffer);
               var10.setIndexBuffer(var9, var8.method_31924());
               var10.drawIndexed(0, 0, var7 * 6, 1);
            } catch (Throwable var14) {
               if (var10 != null) {
                  try {
                     var10.close();
                  } catch (Throwable var13) {
                     var14.addSuppressed(var13);
                  }
               }

               throw var14;
            }

            if (var10 != null) {
               var10.close();
            }
         }
      }
   }

   private static void ensureLayer(GpuDevice var0, int var1, int var2) {
      if (layerColor == null || layerWidth != var1 || layerHeight != var2) {
         closeLayer();
         byte var3 = 12;
         layerColor = var0.createTexture(() -> "uwu client aura layer", var3, TextureFormat.RGBA8, var1, var2, 1, 1);
         layerDepth = var0.createTexture(() -> "uwu client aura layer depth", var3, TextureFormat.DEPTH32, var1, var2, 1, 1);
         layerColorView = var0.createTextureView(layerColor);
         layerDepthView = var0.createTextureView(layerDepth);
         layerWidth = var1;
         layerHeight = var2;
      }
   }

   static void closeLayer() {
      if (layerColorView != null) {
         layerColorView.close();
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

      layerDepth = null;
      layerColor = null;
      layerDepthView = null;
      layerColorView = null;
      layerHeight = 0;
      layerWidth = 0;
   }

   static final class m {
      final Matrix4f viewProj = new Matrix4f();
      final Matrix4f inverse = new Matrix4f();
      final Vector3f forward = new Vector3f(0.0F, 0.0F, -1.0F);
      float time;
      float glow = 0.65F;
      float focal = 500.0F;
      float widest = 12.0F;
      float furthest = 70.0F;
      float thinnest = 0.7F;
      float nearGone = 0.05F;
      float nearWhole = 0.1F;
      float side;
      float split;
   }

   static final class w implements l.g, AutoCloseable {
      private final String name;
      private ByteBuffer vertices = MemoryUtil.memAlloc(a.QUAD * 256);
      private GpuBuffer vertexBuffer;
      private GpuBuffer uniforms;
      private ByteBuffer staging;
      private int vertexCount;

      w(String var1) {
         this.name = var1;
      }

      void reset() {
         this.vertices.clear();
         this.vertexCount = 0;
      }

      int quads() {
         return this.vertexCount / 4;
      }

      @Override
      public void vertex(float[] var1, int var2, int var3) {
         if (this.vertices.remaining() < a.VERTEX) {
            this.vertices = MemoryUtil.memRealloc(this.vertices, this.vertices.capacity() * 2);
         }

         for (int var4 = 0; var4 < 16; var4++) {
            this.vertices.putFloat(var1[var4]);
         }

         this.vertices.put((byte)(var2 >> 16)).put((byte)(var2 >> 8)).put((byte)var2).put((byte)-1);
         this.vertices.put((byte)(var3 >> 16)).put((byte)(var3 >> 8)).put((byte)var3).put((byte)-1);
         this.vertexCount++;
      }

      private void upload(GpuDevice var1, CommandEncoder var2, a.m var3, float var4, float var5) {
         int var6 = this.vertexCount * a.VERTEX;
         if (this.vertexBuffer == null || this.vertexBuffer.size() < var6) {
            if (this.vertexBuffer != null) {
               this.vertexBuffer.close();
            }

            int var7 = Math.max(var6 + var6 / 2, a.QUAD * 512);
            this.vertexBuffer = var1.createBuffer(() -> "uwu client aura " + this.name, 40, var7);
         }

         if (this.uniforms == null) {
            this.uniforms = var1.createBuffer(() -> "uwu client aura " + this.name + " uniforms", 136, 192L);
            this.staging = MemoryUtil.memAlloc(192);
         }

         ByteBuffer var9 = this.vertices.duplicate().flip();
         var2.writeToBuffer(this.vertexBuffer.slice(0L, var6), var9);
         Std140Builder var8 = Std140Builder.intoBuffer(this.staging.clear())
            .putMat4f(var3.viewProj)
            .putMat4f(var3.inverse)
            .putVec4(var4, var5, var3.time, var3.glow)
            .putVec4(var3.widest, var3.furthest, var3.thinnest, var3.focal)
            .putVec4(var3.nearGone, var3.nearWhole, var3.side, var3.split)
            .putVec4(var3.forward.x, var3.forward.y, var3.forward.z, 0.0F);
         var2.writeToBuffer(this.uniforms.slice(), var8.get());
      }

      @Override
      public void close() {
         if (this.vertexBuffer != null) {
            this.vertexBuffer.close();
            this.vertexBuffer = null;
         }

         if (this.uniforms != null) {
            this.uniforms.close();
            this.uniforms = null;
         }

         if (this.staging != null) {
            MemoryUtil.memFree(this.staging);
            this.staging = null;
         }

         MemoryUtil.memFree(this.vertices);
         this.vertices = MemoryUtil.memAlloc(a.QUAD * 16);
      }
   }
}
