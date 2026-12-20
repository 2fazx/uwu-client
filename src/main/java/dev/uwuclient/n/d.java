package dev.uwuclient.n;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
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
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_12137;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class d {
   static final VertexFormat FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Normal", VertexFormatElement.NORMAL)
      .padding(1)
      .add("Color", VertexFormatElement.COLOR)
      .build();
   static final int VERTEX = FORMAT.getVertexSize();
   private static final int UBO_SIZE = 2016;
   private GpuTexture scene;
   private GpuTexture mask;
   private GpuTexture maskDepth;
   private GpuTexture glowA;
   private GpuTexture glowB;
   private GpuTexture glowDepth;
   private GpuTextureView sceneView;
   private GpuTextureView maskView;
   private GpuTextureView maskDepthView;
   private GpuTextureView glowAView;
   private GpuTextureView glowBView;
   private GpuTextureView glowDepthView;
   private int width;
   private int height;
   private GpuTexture opaque;
   private GpuTexture blocks;
   private GpuTextureView opaqueView;
   private GpuTextureView blocksView;
   private final GpuBuffer[] vertexBuffers = new GpuBuffer[2];
   private final GpuBuffer[] uniformBuffers = new GpuBuffer[2];
   private GpuBuffer vertices;
   private GpuBuffer uniforms;
   private int turn;
   private ByteBuffer vertexStaging;
   private ByteBuffer uniformStaging;

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(i.MASK).isValid()
         && var0.precompilePipeline(i.MOTION).isValid()
         && var0.precompilePipeline(i.BLUR_X).isValid()
         && var0.precompilePipeline(i.BLUR_Y).isValid()
         && var0.precompilePipeline(i.COMPOSITE).isValid()
         && var0.precompilePipeline(i.COMPOSITE_HANDS).isValid();
   }

   GpuTextureView keepDepth(GpuTexture var1, int var2, int var3, boolean var4) {
      GpuDevice var5 = RenderSystem.getDevice();
      GpuTexture var6 = var4 ? this.blocks : this.opaque;
      if (var6 == null || var6.getWidth(0) != var2 || var6.getHeight(0) != var3) {
         if (var6 != null) {
            (var4 ? this.blocksView : this.opaqueView).close();
            var6.close();
         }

         var6 = var5.createTexture(() -> var4 ? "uwu client ghost block depth" : "uwu client ghost opaque depth", 5, TextureFormat.DEPTH32, var2, var3, 1, 1);
         GpuTextureView var7 = var5.createTextureView(var6);
         if (var4) {
            this.blocks = var6;
            this.blocksView = var7;
         } else {
            this.opaque = var6;
            this.opaqueView = var7;
         }
      }

      var5.createCommandEncoder().copyTextureToTexture(var1, var6, 0, 0, 0, 0, 0, var2, var3);
      return var4 ? this.blocksView : this.opaqueView;
   }

   void draw(
      k var1, GpuTexture var2, GpuTextureView var3, int var4, int var5, d.n var6, GpuTextureView var7, GpuTextureView var8, GpuTextureView var9
   ) {
      GpuDevice var10 = RenderSystem.getDevice();
      CommandEncoder var11 = var10.createCommandEncoder();
      this.ensure(var10, var4, var5);
      this.turn ^= 1;
      this.uniforms = this.uniformBuffers[this.turn];
      List<k.h> var12 = var1.runs();
      if (this.upload(var10, var11, var1) != 0 && !var12.isEmpty()) {
         int var13 = 0;

         for (k.h var15 : var12) {
            var13 = Math.max(var13, var15.count() / 4);
         }

         this.writeUniforms(var11, var6, var4, var5);
         class_12137 var31 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var32 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         class_5590 var16 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var17 = var16.method_68274(var13 * 6);
         RenderPass var18 = var11.createRenderPass(() -> "uwu client ghost mask", this.maskView, OptionalInt.of(0), this.maskDepthView, OptionalDouble.of(1.0));

         try {
            var18.setPipeline(i.MASK);
            var18.setUniform("UwuClientGhost", this.uniforms);
            var18.bindTexture("DepthSampler", var7, var31);
            var18.bindTexture("BlockDepthSampler", var8, var31);
            var18.setVertexBuffer(0, this.vertices);
            var18.setIndexBuffer(var17, var16.method_31924());
            drawRuns(var18, var12, 1);
         } catch (Throwable var29) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var25) {
                  var29.addSuppressed(var25);
               }
            }

            throw var29;
         }

         if (var18 != null) {
            var18.close();
         }

         var18 = var11.createRenderPass(() -> "uwu client ghost motion", this.glowAView, OptionalInt.of(0), this.glowDepthView, OptionalDouble.of(1.0));

         try {
            var18.setPipeline(i.MOTION);
            var18.setUniform("UwuClientGhost", this.uniforms);
            var18.bindTexture("DepthSampler", var7, var31);
            var18.bindTexture("BlockDepthSampler", var8, var31);
            var18.setVertexBuffer(0, this.vertices);
            var18.setIndexBuffer(var17, var16.method_31924());
            drawRuns(var18, var12, Math.max(1, var6.moments));
         } catch (Throwable var28) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var24) {
                  var28.addSuppressed(var24);
               }
            }

            throw var28;
         }

         if (var18 != null) {
            var18.close();
         }

         var18 = var11.createRenderPass(() -> "uwu client ghost blur across", this.glowBView, OptionalInt.empty());

         try {
            var18.setPipeline(i.BLUR_X);
            var18.setUniform("UwuClientGhost", this.uniforms);
            var18.bindTexture("GlowSampler", this.glowAView, var32);
            var18.draw(0, 3);
         } catch (Throwable var27) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var23) {
                  var27.addSuppressed(var23);
               }
            }

            throw var27;
         }

         if (var18 != null) {
            var18.close();
         }

         var18 = var11.createRenderPass(() -> "uwu client ghost blur down", this.glowAView, OptionalInt.empty());

         try {
            var18.setPipeline(i.BLUR_Y);
            var18.setUniform("UwuClientGhost", this.uniforms);
            var18.bindTexture("GlowSampler", this.glowBView, var32);
            var18.draw(0, 3);
         } catch (Throwable var26) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var22) {
                  var26.addSuppressed(var22);
               }
            }

            throw var26;
         }

         if (var18 != null) {
            var18.close();
         }

         var11.copyTextureToTexture(var2, this.scene, 0, 0, 0, 0, 0, var4, var5);
         var18 = var11.createRenderPass(() -> "uwu client ghosts", var3, OptionalInt.empty());

         try {
            var18.setPipeline(var9 != null ? i.COMPOSITE_HANDS : i.COMPOSITE);
            var18.setUniform("UwuClientGhost", this.uniforms);
            var18.bindTexture("SceneSampler", this.sceneView, var31);
            var18.bindTexture("MaskSampler", this.maskView, var31);
            var18.bindTexture("MaskDepthSampler", this.maskDepthView, var31);
            var18.bindTexture("GlowSampler", this.glowAView, var32);
            if (var9 != null) {
               var18.bindTexture("HandSampler", var9, var31);
            }

            var18.draw(0, 3);
         } catch (Throwable var30) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var21) {
                  var30.addSuppressed(var21);
               }
            }

            throw var30;
         }

         if (var18 != null) {
            var18.close();
         }
      }
   }

   private static void drawRuns(RenderPass var0, List<k.h> var1, int var2) {
      for (k.h var4 : var1) {
         var0.bindTexture("Sampler0", var4.texture().comp_5226(), var4.texture().comp_5227());
         var0.drawIndexed(var4.first(), 0, var4.count() / 4 * 6, var2);
      }
   }

   private int upload(GpuDevice var1, CommandEncoder var2, k var3) {
      int var4 = var3.vertices();
      if (var4 == 0) {
         return 0;
      } else {
         long var5 = (long)var4 * VERTEX;
         if (this.vertexStaging == null || this.vertexStaging.capacity() < var5) {
            char var7 = '耀';

            while (var7 < var5) {
               var7 <<= 1;
            }

            this.vertexStaging = this.vertexStaging == null ? MemoryUtil.memAlloc(var7) : MemoryUtil.memRealloc(this.vertexStaging, var7);
         }

         GpuBuffer var16 = this.vertexBuffers[this.turn];
         if (var16 == null || var16.size() < var5) {
            if (var16 != null) {
               var16.close();
            }

            var16 = var1.createBuffer(() -> "uwu client ghost vertices", 40, this.vertexStaging.capacity());
            this.vertexBuffers[this.turn] = var16;
         }

         this.vertices = var16;
         float[] var8 = var3.data();
         int[] var9 = var3.slots();
         long var10 = MemoryUtil.memAddress(this.vertexStaging);

         for (int var12 = 0; var12 < var4; var12++) {
            long var13 = var10 + (long)var12 * VERTEX;
            int var15 = var12 * 8;
            MemoryUtil.memPutFloat(var13, var8[var15]);
            MemoryUtil.memPutFloat(var13 + 4L, var8[var15 + 1]);
            MemoryUtil.memPutFloat(var13 + 8L, var8[var15 + 2]);
            MemoryUtil.memPutFloat(var13 + 12L, var8[var15 + 3]);
            MemoryUtil.memPutFloat(var13 + 16L, var8[var15 + 4]);
            MemoryUtil.memPutByte(var13 + 20L, normal(var8[var15 + 5]));
            MemoryUtil.memPutByte(var13 + 21L, normal(var8[var15 + 6]));
            MemoryUtil.memPutByte(var13 + 22L, normal(var8[var15 + 7]));
            MemoryUtil.memPutByte(var13 + 23L, (byte)0);
            MemoryUtil.memPutByte(var13 + 24L, (byte)(var9[var12] & 0xFF));
            MemoryUtil.memPutByte(var13 + 25L, (byte)0);
            MemoryUtil.memPutByte(var13 + 26L, (byte)0);
            MemoryUtil.memPutByte(var13 + 27L, (byte)-1);
         }

         var2.writeToBuffer(this.vertices.slice(0L, var5), this.vertexStaging.clear().limit((int)var5));
         return var4;
      }
   }

   private static byte normal(float var0) {
      return (byte)((int)(Math.clamp(var0, -1.0F, 1.0F) * 127.0F) & 0xFF);
   }

   private void writeUniforms(CommandEncoder var1, d.n var2, int var3, int var4) {
      Std140Builder var5 = Std140Builder.intoBuffer(this.uniformStaging.clear())
         .putMat4f(var2.clip)
         .putMat4f(var2.inverse)
         .putVec4(var3, var4, var2.time, Math.max(0.75F, var4 / 1080.0F))
         .putVec4(var2.body[0], var2.body[1], var2.body[2], var2.body[3])
         .putVec4(var2.rim[0], var2.rim[1], var2.rim[2], var2.rim[3])
         .putVec4(var2.glow[0], var2.glow[1], var2.glow[2], var2.glow[3])
         .putVec4(var2.tail[0], var2.tail[1], var2.tail[2], var2.moments)
         .putVec4(var2.daylight, 0.0F, Math.max(1, var3 / 4), Math.max(1, var4 / 4));

      for (int var6 = 0; var6 < 16; var6++) {
         int var7 = var6 * 4;
         if (var6 < var2.count * 2) {
            var5.putVec4(var2.ghosts[var7], var2.ghosts[var7 + 1], var2.ghosts[var7 + 2], var2.ghosts[var7 + 3]);
         } else {
            var5.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      for (int var8 = 0; var8 < 96; var8++) {
         int var9 = var8 * 4;
         var5.putVec4(var2.trail[var9], var2.trail[var9 + 1], var2.trail[var9 + 2], var2.trail[var9 + 3]);
      }

      var1.writeToBuffer(this.uniforms.slice(), var5.get());
   }

   private void ensure(GpuDevice var1, int var2, int var3) {
      if (this.uniformStaging == null) {
         for (int var4 = 0; var4 < 2; var4++) {
            this.uniformBuffers[var4] = var1.createBuffer(() -> "uwu client ghost uniforms", 136, 2016L);
         }

         this.uniformStaging = MemoryUtil.memAlloc(2016);
      }

      if (this.mask == null || this.width != var2 || this.height != var3) {
         this.release();
         this.scene = var1.createTexture(() -> "uwu client ghost scene", 5, TextureFormat.RGBA8, var2, var3, 1, 1);
         this.sceneView = var1.createTextureView(this.scene);
         this.mask = var1.createTexture(() -> "uwu client ghost mask", 12, TextureFormat.RGBA8, var2, var3, 1, 1);
         this.maskView = var1.createTextureView(this.mask);
         this.maskDepth = var1.createTexture(() -> "uwu client ghost depth", 12, TextureFormat.DEPTH32, var2, var3, 1, 1);
         this.maskDepthView = var1.createTextureView(this.maskDepth);
         int var6 = Math.max(1, var2 / 4);
         int var5 = Math.max(1, var3 / 4);
         this.glowA = var1.createTexture(() -> "uwu client ghost glow", 12, TextureFormat.RGBA8, var6, var5, 1, 1);
         this.glowAView = var1.createTextureView(this.glowA);
         this.glowB = var1.createTexture(() -> "uwu client ghost glow blur", 12, TextureFormat.RGBA8, var6, var5, 1, 1);
         this.glowBView = var1.createTextureView(this.glowB);
         this.glowDepth = var1.createTexture(() -> "uwu client ghost glow depth", 8, TextureFormat.DEPTH32, var6, var5, 1, 1);
         this.glowDepthView = var1.createTextureView(this.glowDepth);
         this.width = var2;
         this.height = var3;
      }
   }

   private void release() {
      if (this.maskView != null) {
         this.sceneView.close();
         this.scene.close();
         this.maskView.close();
         this.mask.close();
         this.maskDepthView.close();
         this.maskDepth.close();
         this.glowAView.close();
         this.glowA.close();
         this.glowBView.close();
         this.glowB.close();
         this.glowDepthView.close();
         this.glowDepth.close();
         this.sceneView = this.maskView = this.maskDepthView = this.glowAView = this.glowBView = this.glowDepthView = null;
         this.scene = this.mask = this.maskDepth = this.glowA = this.glowB = this.glowDepth = null;
      }
   }

   static {
      if (VERTEX != 28) {
         throw new IllegalStateException("Unexpected uwu client ghost vertex size " + VERTEX);
      }
   }

   static final class n {
      final Matrix4f clip = new Matrix4f();
      final Matrix4f inverse = new Matrix4f();
      float time;
      float daylight;
      final float[] body = new float[4];
      final float[] rim = new float[4];
      final float[] glow = new float[4];
      final float[] tail = new float[3];
      final float[] ghosts = new float[64];
      final float[] trail = new float[384];
      int count;
      int moments = 1;
   }
}