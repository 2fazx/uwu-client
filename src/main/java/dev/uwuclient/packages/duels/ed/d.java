package dev.uwuclient.packages.duels.ed;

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
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10783;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

final class d {
   static final VertexFormat FORMAT = VertexFormat.builder()
      .add(NativeModuleVault.literal(d.class, "sa0r/oqv92zV4ZuAOu1mDtD/YMvZEm+wa9y+NhEo5wE="), dev.uwuclient.er.p.e.POS_LOCAL)
      .add(NativeModuleVault.literal(d.class, "EC3MXwXXTZcPLcEaQKnRJSGw53XmWeRGisajV0tU998="), dev.uwuclient.er.p.e.UV_SIZE)
      .add(NativeModuleVault.literal(d.class, "P6CJPfA+s+rYSYJenjKMCLrsxQNfeitM6kkJiKbhdZT/"), dev.uwuclient.er.p.e.RADII)
      .add(NativeModuleVault.literal(d.class, "uKShCsgS3v55xDxjUu/iXtwtffYfL64yeqDEJilU/ic="), dev.uwuclient.er.p.e.PARAMS)
      .add(NativeModuleVault.literal(d.class, "j6LRM6baPGj75fXlPrV039134TIKXmD+F/sP/nut40kD"), dev.uwuclient.er.p.e.CLIP)
      .add(NativeModuleVault.literal(d.class, "5Nw8HQSu+m170THSuQWnAUUZcrBT6CKRSRAuxjcRjxqu"), VertexFormatElement.COLOR)
      .build();
   static final int VERTEX = FORMAT.getVertexSize();
   static final int QUAD = VERTEX * 4;
   private static final int UBO_SIZE = 256;
   static final RenderPipeline WORLD = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(d.class, "JQgLlYD6nXjrfoA1EmMQ7WezybrM2VF1Qr15ODkRtqVwD7N1TdPPGJYZLgSUHw==")))
      .withVertexShader(qo.id(NativeModuleVault.literal(d.class, "8EgPsoikEQH6i69xmwjlDjC5sqP18vLxu7dInREIFORkGfK3EiBos5Cq")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(d.class, "SkwSOSZQij6OGJlxTScj5gWpMym3Fr92a7jkeT6dosrKc0p/M5RoWtRp")))
      .withUniform(NativeModuleVault.literal(d.class, "1jz3kdaYP5SZhM5CNbKzbVS6WQ4RPu9H1X7APfm1H2Fs/YtGot9j"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "owe2xXhNJIWuGvfJ5hzL1A7SkVgHxL3zv+SO+i9G3w=="), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(d.class, "1uxT/EF+/dY3FgkSRHPS/jGlB2AFuSVuhQUFSwIJupJNQbMd/ZKnJQ=="))
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(FORMAT, class_5596.field_27382)
      .build();
   static final RenderPipeline COMPOSITE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(d.class, "1kWgpwPQrtpT7CfrIqi0X2o0W79kwkEYTK0wQaqF5cIsCZZUbcHpUiWNY5jvwqWIbAqX7naFbls=")))
      .withVertexShader(qo.id(NativeModuleVault.literal(d.class, "ACB1K9JHJu/ZxQsGuKyZyi3E04aD9PRTkxXjbyVj6dkdFP0ZURRC7mgij7zsBN+IfPLMjA==")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(d.class, "flNsez2AoP6e6a3dStGs1pSmf7gz4p6CPdWvDRPqTKNV19zAlBSwF9Azf5q1Fwn2dag2ig==")))
      .withSampler(NativeModuleVault.literal(d.class, "rtGZqjkm59e9q1hgSN/yy4hvoRK8aMPAotCueI/GL5PIHwSuLk9VgA=="))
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
   private static final long BACK_OFF_NANOS = 3000000000L;
   private static long backOffUntil;
   private static boolean warned;

   private d() {
   }

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(WORLD).isValid() && var0.precompilePipeline(COMPOSITE).isValid();
   }

   static void draw(d.j var0, d.u var1, GpuTextureView var2, GpuTextureView var3, GpuBufferSlice var4) {
      int var5 = var0.quads();
      if (var5 != 0) {
         if (System.nanoTime() >= backOffUntil) {
            GpuDevice var6 = RenderSystem.getDevice();
            CommandEncoder var7 = var6.createCommandEncoder();
            int var8 = var2.getWidth(0);
            int var9 = var2.getHeight(0);

            try {
               ensureLayer(var6, var8, var9);
            } catch (class_10783 var19) {
               closeLayer();
               backOffUntil = System.nanoTime() + 3000000000L;
               if (!warned) {
                  warned = true;
                  qo.LOGGER.warn("uwu client hit flick: no room for its layer ({}), trying again in a few seconds", var19.getMessage());
               }

               return;
            }

            var0.upload(var6, var7, var1, (float)var8, (float)var9);
            class_5590 var10 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var11 = var10.method_68274(var5 * 6);
            RenderPass var12 = var7.createRenderPass(() -> "uwu client hit flick", layerColorView, OptionalInt.of(0), layerDepthView, OptionalDouble.of(1.0));

            try {
               var12.setPipeline(WORLD);
               var12.setUniform("UwuClientFlick", var0.uniforms);
               var12.setUniform("Fog", var4);
               var12.bindTexture("DepthSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var12.setVertexBuffer(0, var0.vertexBuffer);
               var12.setIndexBuffer(var11, var10.method_31924());
               var12.drawIndexed(0, 0, var5 * 6, 1);
            } catch (Throwable var18) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var16) {
                     var18.addSuppressed(var16);
                  }
               }

               throw var18;
            }

            if (var12 != null) {
               var12.close();
            }

            var12 = var7.createRenderPass(() -> "uwu client hit flick composite", var2, OptionalInt.empty());

            try {
               var12.setPipeline(COMPOSITE);
               var12.bindTexture("LayerSampler", layerColorView, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var12.draw(0, 6);
            } catch (Throwable var17) {
               if (var12 != null) {
                  try {
                     var12.close();
                  } catch (Throwable var15) {
                     var17.addSuppressed(var15);
                  }
               }

               throw var17;
            }

            if (var12 != null) {
               var12.close();
            }
         }
      }
   }

   private static void ensureLayer(GpuDevice var0, int var1, int var2) {
      if (layerColor == null || layerWidth != var1 || layerHeight != var2) {
         closeLayer();
         byte var3 = 12;
         layerColor = var0.createTexture(() -> "uwu client hit flick layer", var3, TextureFormat.RGBA8, var1, var2, 1, 1);
         layerDepth = var0.createTexture(() -> "uwu client hit flick layer depth", var3, TextureFormat.DEPTH32, var1, var2, 1, 1);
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

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
   }

static final class j implements h.k, AutoCloseable {
      private ByteBuffer vertices = MemoryUtil.memAlloc(d.QUAD * 256);
      private GpuBuffer vertexBuffer;
      private GpuBuffer uniforms;
      private ByteBuffer staging;
      private int vertexCount;

      void reset() {
         this.vertices.clear();
         this.vertexCount = 0;
      }

      int quads() {
         return this.vertexCount / 4;
      }

      @Override
      public void vertex(float[] var1) {
         if (this.vertices.remaining() < d.VERTEX) {
            this.vertices = MemoryUtil.memRealloc(this.vertices, this.vertices.capacity() * 2);
         }

         for (int var2 = 0; var2 < 20; var2++) {
            this.vertices.putFloat(var1[var2]);
         }

         this.vertices.putInt(-1);
         this.vertexCount++;
      }

      private void upload(GpuDevice var1, CommandEncoder var2, d.u var3, float var4, float var5) {
         int var6 = this.vertexCount * d.VERTEX;
         if (this.vertexBuffer == null || this.vertexBuffer.size() < var6) {
            if (this.vertexBuffer != null) {
               this.vertexBuffer.close();
            }

            int var7 = Math.max(var6 + var6 / 2, d.QUAD * 512);
            this.vertexBuffer = var1.createBuffer(() -> "uwu client hit flick", 40, var7);
         }

         if (this.uniforms == null) {
            this.uniforms = var1.createBuffer(() -> "uwu client hit flick uniforms", 136, 256L);
            this.staging = MemoryUtil.memAlloc(256);
         }

         ByteBuffer var10 = this.vertices.duplicate().flip();
         var2.writeToBuffer(this.vertexBuffer.slice(0L, var6), var10);
         int[] var8 = var3.palette;
         Std140Builder var9 = Std140Builder.intoBuffer(this.staging.clear())
            .putMat4f(var3.viewProj)
            .putMat4f(var3.inverse)
            .putVec4(var4, var5, var3.time, var3.glow)
            .putVec4(var3.right.x, var3.right.y, var3.right.z, var3.focal)
            .putVec4(var3.up.x, var3.up.y, var3.up.z, 0.0F)
            .putVec4(d.channel(var8[0], 16), d.channel(var8[0], 8), d.channel(var8[0], 0), 0.0F)
            .putVec4(d.channel(var8[1], 16), d.channel(var8[1], 8), d.channel(var8[1], 0), 0.0F)
            .putVec4(d.channel(var8[2], 16), d.channel(var8[2], 8), d.channel(var8[2], 0), 0.0F)
            .putVec4(d.channel(var3.danger, 16), d.channel(var3.danger, 8), d.channel(var3.danger, 0), 0.0F)
            .putVec4(var3.widest, var3.furthest, var3.thinnest, var3.nearFade);
         var2.writeToBuffer(this.uniforms.slice(), var9.get());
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
      }

}

   static final class u {
      final Matrix4f viewProj = new Matrix4f();
      final Matrix4f inverse = new Matrix4f();
      final Vector3f right = new Vector3f(1.0F, 0.0F, 0.0F);
      final Vector3f up = new Vector3f(0.0F, 1.0F, 0.0F);
      float time;
      float glow = 0.75F;
      float focal = 500.0F;
      final int[] palette = new int[3];
      int danger = 16735364;
      float widest = 10.0F;
      float furthest = 60.0F;
      float thinnest = 0.7F;
      float nearFade = 1.0F;

}
}
