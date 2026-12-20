package dev.uwuclient.r;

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
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.er.p.e;
import dev.uwuclient.er.p.v;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_12137;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryUtil;

final class b {
   static final VertexFormat FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("UV2", VertexFormatElement.UV2)
      .add("Normal", VertexFormatElement.NORMAL)
      .padding(1)
      .add("Bounds", e.POS_LOCAL)
      .add("Color", VertexFormatElement.COLOR)
      .build();
   static final int VERTEX = FORMAT.getVertexSize();
   private static final int UBO_SIZE = 2432;
   static final b WORLD = new b("world");
   static final b HAND = new b("hand");
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;
   private static int timingVertices;
   private final String name;
   private final v frost = new v();
   private GpuTexture scene;
   private GpuTexture depth;
   private GpuTexture haloA;
   private GpuTexture haloB;
   private GpuTextureView sceneView;
   private GpuTextureView depthView;
   private GpuTextureView haloAView;
   private GpuTextureView haloBView;
   private int width;
   private int height;
   private GpuTexture opaque;
   private GpuTextureView opaqueView;
   private final GpuBuffer[] vertexBuffers = new GpuBuffer[2];
   private final GpuBuffer[] uniformBuffers = new GpuBuffer[2];
   private GpuBuffer vertices;
   private GpuBuffer uniforms;
   private int turn;
   private ByteBuffer vertexStaging;
   private ByteBuffer uniformStaging;

   b(String var1) {
      this.name = var1;
   }

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(h.BACK_WORLD).isValid()
         && var0.precompilePipeline(h.BACK_HAND).isValid()
         && var0.precompilePipeline(h.DEPTH_WORLD).isValid()
         && var0.precompilePipeline(h.GLASS_WORLD).isValid()
         && var0.precompilePipeline(h.DEPTH_HAND).isValid()
         && var0.precompilePipeline(h.GLASS_HAND).isValid()
         && var0.precompilePipeline(h.HALO_SOURCE).isValid()
         && var0.precompilePipeline(h.HALO_BLUR_X).isValid()
         && var0.precompilePipeline(h.HALO_BLUR_Y).isValid()
         && var0.precompilePipeline(h.HALO).isValid();
   }

   GpuTextureView keepDepth(GpuTexture var1, int var2, int var3) {
      GpuDevice var4 = RenderSystem.getDevice();
      if (this.opaque == null || this.opaque.getWidth(0) != var2 || this.opaque.getHeight(0) != var3) {
         if (this.opaque != null) {
            this.opaqueView.close();
            this.opaque.close();
         }

         this.opaque = var4.createTexture(() -> "uwu client glass " + this.name + " opaque depth", 5, TextureFormat.DEPTH32, var2, var3, 1, 1);
         this.opaqueView = var4.createTextureView(this.opaque);
      }

      var4.createCommandEncoder().copyTextureToTexture(var1, this.opaque, 0, 0, 0, 0, 0, var2, var3);
      return this.opaqueView;
   }

   void draw(a var1, GpuTexture var2, GpuTextureView var3, int var4, int var5, j var6, GpuTextureView var7, GpuBufferSlice var8) {
      boolean var9 = !var6.hand;
      if (!var9 || var7 != null && var8 != null) {
         boolean var10 = timing && (this == WORLD || this == HAND);
         long var11 = System.nanoTime();
         GpuDevice var13 = RenderSystem.getDevice();
         CommandEncoder var14 = var13.createCommandEncoder();
         this.ensure(var13, var4, var5);
         this.turn ^= 1;
         this.uniforms = this.uniformBuffers[this.turn];
         List<a.o> var15 = var1.runs();
         int var16 = this.upload(var13, var14, var1);
         if (var16 != 0 && !var15.isEmpty()) {
            int var17 = 0;

            for (a.o var19 : var15) {
               var17 = Math.max(var17, var19.count() / 4);
            }

            this.writeUniforms(var14, var6, var4, var5);
            GpuQuery var40 = var10 ? beginTiming(var14) : null;

            try {
               class_12137 var41 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               class_12137 var20 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               class_5590 var21 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
               GpuBuffer var22 = var21.method_68274(var17 * 6);
               GpuTextureView var23 = class_310.method_1551().field_1773.method_22974().method_71650();
               RenderPass var24 = var14.createRenderPass(() -> "uwu client glass " + this.name + " (far side)", var3, OptionalInt.empty());

               try {
                  var24.setPipeline(var9 ? h.BACK_WORLD : h.BACK_HAND);
                  var24.setUniform("UwuClientGlass", this.uniforms);
                  if (var9) {
                     var24.setUniform("Fog", var8);
                     var24.bindTexture("DepthSampler", var7, var41);
                  }

                  var24.bindTexture("Sampler2", var23, var20);
                  var24.setVertexBuffer(0, this.vertices);
                  var24.setIndexBuffer(var22, var21.method_31924());
                  drawRuns(var24, var15);
               } catch (Throwable var38) {
                  if (var24 != null) {
                     try {
                        var24.close();
                     } catch (Throwable var36) {
                        var38.addSuppressed(var36);
                     }
                  }

                  throw var38;
               }

               if (var24 != null) {
                  var24.close();
               }

               var14.copyTextureToTexture(var2, this.scene, 0, 0, 0, 0, 0, var4, var5);
               float var42 = var6.frost;
               GpuTextureView var25 = var42 > 0.01F
                  ? this.frost.run(this.sceneView, var42 < 0.3F ? 2 : (var42 < 0.65F ? 3 : 4), 1.0F + var42 * 1.5F)
                  : this.sceneView;
               RenderPass var26 = var14.createRenderPass(
                  () -> "uwu client glass " + this.name, var3, OptionalInt.empty(), this.depthView, OptionalDouble.of(1.0)
               );

               try {
                  var26.setUniform("UwuClientGlass", this.uniforms);
                  if (var9) {
                     var26.setUniform("Fog", var8);
                     var26.bindTexture("DepthSampler", var7, var41);
                  }

                  var26.bindTexture("Sampler2", var23, var20);
                  var26.bindTexture("SceneSampler", this.sceneView, var20);
                  var26.bindTexture("FrostSampler", var25, var20);
                  var26.setVertexBuffer(0, this.vertices);
                  var26.setIndexBuffer(var22, var21.method_31924());

                  for (int var27 = 0; var27 < 2; var27++) {
                     var26.setPipeline(var27 == 0 ? (var9 ? h.DEPTH_WORLD : h.DEPTH_HAND) : (var9 ? h.GLASS_WORLD : h.GLASS_HAND));
                     drawRuns(var26, var15);
                  }
               } catch (Throwable var37) {
                  if (var26 != null) {
                     try {
                        var26.close();
                     } catch (Throwable var35) {
                        var37.addSuppressed(var35);
                     }
                  }

                  throw var37;
               }

               if (var26 != null) {
                  var26.close();
               }

               if (var6.glow > 0.01F) {
                  this.halo(var14, var3, var41, var20);
               }
            } finally {
               if (var40 != null) {
                  var14.timerQueryEnd(var40);
                  pendingQuery = var40;
               }
            }

            if (var10) {
               timingCpu = timingCpu + (System.nanoTime() - var11) / 1000000.0;
               timingVertices += var16;
            }
         }
      }
   }

   private static void drawRuns(RenderPass var0, List<a.o> var1) {
      int var2 = 0;

      for (a.o var4 : var1) {
         var0.bindTexture("Sampler0", var4.texture().comp_5226(), var4.texture().comp_5227());
         var0.drawIndexed(var2, 0, var4.count() / 4 * 6, 1);
         var2 += var4.count();
      }
   }

   private void halo(CommandEncoder var1, GpuTextureView var2, class_12137 var3, class_12137 var4) {
      RenderPass var5 = var1.createRenderPass(() -> "uwu client glass " + this.name + " halo source", this.haloAView, OptionalInt.of(0));

      try {
         var5.setPipeline(h.HALO_SOURCE);
         var5.setUniform("UwuClientGlass", this.uniforms);
         var5.bindTexture("GlassDepthSampler", this.depthView, var3);
         var5.draw(0, 3);
      } catch (Throwable var15) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var11) {
               var15.addSuppressed(var11);
            }
         }

         throw var15;
      }

      if (var5 != null) {
         var5.close();
      }

      var5 = var1.createRenderPass(() -> "uwu client glass " + this.name + " halo across", this.haloBView, OptionalInt.empty());

      try {
         var5.setPipeline(h.HALO_BLUR_X);
         var5.bindTexture("HaloSampler", this.haloAView, var4);
         var5.draw(0, 3);
      } catch (Throwable var14) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var10) {
               var14.addSuppressed(var10);
            }
         }

         throw var14;
      }

      if (var5 != null) {
         var5.close();
      }

      var5 = var1.createRenderPass(() -> "uwu client glass " + this.name + " halo down", this.haloAView, OptionalInt.empty());

      try {
         var5.setPipeline(h.HALO_BLUR_Y);
         var5.bindTexture("HaloSampler", this.haloBView, var4);
         var5.draw(0, 3);
      } catch (Throwable var13) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var9) {
               var13.addSuppressed(var9);
            }
         }

         throw var13;
      }

      if (var5 != null) {
         var5.close();
      }

      var5 = var1.createRenderPass(() -> "uwu client glass " + this.name + " halo", var2, OptionalInt.empty());

      try {
         var5.setPipeline(h.HALO);
         var5.setUniform("UwuClientGlass", this.uniforms);
         var5.bindTexture("GlassDepthSampler", this.depthView, var3);
         var5.bindTexture("HaloSampler", this.haloAView, var4);
         var5.draw(0, 3);
      } catch (Throwable var12) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var12.addSuppressed(var8);
            }
         }

         throw var12;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   private int upload(GpuDevice var1, CommandEncoder var2, a var3) {
      int var4 = var3.vertices();
      if (var4 == 0) {
         return 0;
      } else {
         long var5 = (long)var4 * VERTEX;
         if (this.vertexStaging == null || this.vertexStaging.capacity() < var5) {
            int var7 = 65536;

            while (var7 < var5) {
               var7 <<= 1;
            }

            this.vertexStaging = this.vertexStaging == null ? MemoryUtil.memAlloc(var7) : MemoryUtil.memRealloc(this.vertexStaging, var7);
         }

         GpuBuffer var19 = this.vertexBuffers[this.turn];
         if (var19 == null || var19.size() < var5) {
            if (var19 != null) {
               var19.close();
            }

            var19 = var1.createBuffer(() -> "uwu client glass " + this.name + " vertices", 40, this.vertexStaging.capacity());
            this.vertexBuffers[this.turn] = var19;
         }

         this.vertices = var19;
         float[] var8 = var3.data();
         int[] var9 = var3.lights();
         int[] var10 = var3.meta();
         long var11 = MemoryUtil.memAddress(this.vertexStaging);

         for (int var13 = 0; var13 < var4; var13++) {
            long var14 = var11 + (long)var13 * VERTEX;
            int var16 = var13 * 12;
            MemoryUtil.memPutFloat(var14, var8[var16]);
            MemoryUtil.memPutFloat(var14 + 4L, var8[var16 + 1]);
            MemoryUtil.memPutFloat(var14 + 8L, var8[var16 + 2]);
            MemoryUtil.memPutFloat(var14 + 12L, var8[var16 + 3]);
            MemoryUtil.memPutFloat(var14 + 16L, var8[var16 + 4]);
            int var17 = var9[var13];
            MemoryUtil.memPutShort(var14 + 20L, (short)(var17 & 65535));
            MemoryUtil.memPutShort(var14 + 22L, (short)(var17 >>> 16 & 65535));
            MemoryUtil.memPutByte(var14 + 24L, normal(var8[var16 + 5]));
            MemoryUtil.memPutByte(var14 + 25L, normal(var8[var16 + 6]));
            MemoryUtil.memPutByte(var14 + 26L, normal(var8[var16 + 7]));
            MemoryUtil.memPutByte(var14 + 27L, (byte)0);
            MemoryUtil.memPutFloat(var14 + 28L, var8[var16 + 8]);
            MemoryUtil.memPutFloat(var14 + 32L, var8[var16 + 9]);
            MemoryUtil.memPutFloat(var14 + 36L, var8[var16 + 10]);
            MemoryUtil.memPutFloat(var14 + 40L, var8[var16 + 11]);
            int var18 = var10[var13];
            MemoryUtil.memPutByte(var14 + 44L, (byte)(var18 & 0xFF));
            MemoryUtil.memPutByte(var14 + 45L, (byte)(var18 >> 8 & 0xFF));
            MemoryUtil.memPutByte(var14 + 46L, (byte)0);
            MemoryUtil.memPutByte(var14 + 47L, (byte)-1);
         }

         var2.writeToBuffer(this.vertices.slice(0L, var5), this.vertexStaging.clear().limit((int)var5));
         return var4;
      }
   }

   private static byte normal(float var0) {
      return (byte)((int)(Math.clamp(var0, -1.0F, 1.0F) * 127.0F) & 0xFF);
   }

   private void writeUniforms(CommandEncoder var1, j var2, int var3, int var4) {
      float[] var5 = var2.tint;
      float var6 = Math.max(0.05F, Math.max(var5[0], Math.max(var5[1], var5[2])));
      float var7 = var2.frost;
      Std140Builder var8 = Std140Builder.intoBuffer(this.uniformStaging.clear())
         .putMat4f(var2.model)
         .putMat4f(var2.clip)
         .putMat4f(var2.inverse)
         .putVec4(var3, var4, var2.time, Math.max(0.75F, var4 / 1080.0F))
         .putVec4(var5[0], var5[1], var5[2], 0.85F)
         .putVec4(var5[0] / var6, var5[1] / var6, var5[2] / var6, var2.glow)
         .putVec4(var7, var2.shimmer, 0.06F + 0.22F * var7, var2.travel)
         .putVec4(var2.up.x, var2.up.y, var2.up.z, var2.daylight)
         .putVec4(var2.right.x, var2.right.y, var2.right.z, var2.hand ? 1.0F : 0.0F)
         .putVec4(var2.key.x, var2.key.y, var2.key.z, 1.0F)
         .putVec4(var2.fill.x, var2.fill.y, var2.fill.z, 0.6F)
         .putVec4(var2.sun.x, var2.sun.y, var2.sun.z, var2.sunStrength)
         .putVec4(var2.sunColor[0], var2.sunColor[1], var2.sunColor[2], var2.sweep)
         .putVec4(var2.sky[0], var2.sky[1], var2.sky[2], 0.0F)
         .putVec4(var2.horizon[0], var2.horizon[1], var2.horizon[2], var2.studio);
      float[] var9 = var2.bodies;

      for (int var10 = 0; var10 < 128; var10++) {
         int var11 = var10 * 4;
         if (var10 < var2.bodyCount * 2 && var11 + 3 < var9.length) {
            var8.putVec4(var9[var11], var9[var11 + 1], var9[var11 + 2], var9[var11 + 3]);
         } else {
            var8.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      var1.writeToBuffer(this.uniforms.slice(), var8.get());
   }

   private void ensure(GpuDevice var1, int var2, int var3) {
      if (this.uniformStaging == null) {
         for (int var4 = 0; var4 < 2; var4++) {
            this.uniformBuffers[var4] = var1.createBuffer(() -> "uwu client glass " + this.name + " uniforms", 136, 2432L);
         }

         this.uniformStaging = MemoryUtil.memAlloc(2432);
      }

      if (this.scene == null || this.width != var2 || this.height != var3) {
         this.release();
         this.scene = var1.createTexture(() -> "uwu client glass " + this.name + " scene", 5, TextureFormat.RGBA8, var2, var3, 1, 1);
         this.sceneView = var1.createTextureView(this.scene);
         this.depth = var1.createTexture(() -> "uwu client glass " + this.name + " depth", 12, TextureFormat.DEPTH32, var2, var3, 1, 1);
         this.depthView = var1.createTextureView(this.depth);
         int var6 = Math.max(1, var2 / 4);
         int var5 = Math.max(1, var3 / 4);
         this.haloA = var1.createTexture(() -> "uwu client glass " + this.name + " halo", 12, TextureFormat.RGBA8, var6, var5, 1, 1);
         this.haloAView = var1.createTextureView(this.haloA);
         this.haloB = var1.createTexture(() -> "uwu client glass " + this.name + " halo blur", 12, TextureFormat.RGBA8, var6, var5, 1, 1);
         this.haloBView = var1.createTextureView(this.haloB);
         this.width = var2;
         this.height = var3;
      }
   }

   private void release() {
      if (this.sceneView != null) {
         this.sceneView.close();
         this.scene.close();
         this.depthView.close();
         this.depth.close();
         this.haloAView.close();
         this.haloA.close();
         this.haloBView.close();
         this.haloB.close();
         this.sceneView = this.depthView = this.haloAView = this.haloBView = null;
         this.scene = this.depth = this.haloA = this.haloB = null;
      }
   }

   static void setTiming(boolean var0) {
      timing = var0;
      timingCpu = 0.0;
      timingGpu = 0.0;
      timingVertices = 0;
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
         if (++timingFrames == 120) {
            qo.LOGGER
               .info(
                  "uwu client glass: {} ms CPU (every layer), {} ms GPU (a layer) per frame ({} vertices on average)",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     timingVertices / timingFrames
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

   static {
      if (VERTEX != 48) {
         throw new IllegalStateException("Unexpected uwu client glass vertex size " + VERTEX);
      }
   }
}