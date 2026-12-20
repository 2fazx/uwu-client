package dev.uwuclient.od;

import com.mojang.blaze3d.buffers.GpuBuffer;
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
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_12137;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.lwjgl.system.MemoryUtil;

final class m {
   private static final int UBO_SIZE = 16592;
   private static final int BONES_SIZE = (j.solids().size() * 4 + (j.lines().size() + j.joints().size()) * 2) * 16;
   static final m WORLD = new m("world");
   static final m PREVIEW = new m("preview");
   private static GpuBuffer bones;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;
   private static int timingBodies;
   private final String name;
   private GpuTexture picture;
   private GpuTexture depth;
   private GpuTexture owner;
   private GpuTexture haloA;
   private GpuTexture haloB;
   private GpuTextureView pictureView;
   private GpuTextureView depthView;
   private GpuTextureView ownerView;
   private GpuTextureView haloAView;
   private GpuTextureView haloBView;
   private int width;
   private int height;
   private final GpuBuffer[] vertexBuffers = new GpuBuffer[2];
   private final GpuBuffer[] uniformBuffers = new GpuBuffer[2];
   private int turn;
   private ByteBuffer uniformStaging;
   private final class_9799 bytes = new class_9799(65536);

   private m(String var1) {
      this.name = var1;
   }

   void draw(e var1, y var2, GpuTextureView var3, int var4, int var5, GpuTextureView var6, GpuTextureView var7, GpuTextureView var8) {
      if (var1.bodies != 0) {
         boolean var9 = timing && this == WORLD;
         long var10 = System.nanoTime();
         GpuDevice var12 = RenderSystem.getDevice();
         CommandEncoder var13 = var12.createCommandEncoder();
         this.ensure(var12, var4, var5);
         this.turn ^= 1;
         GpuBuffer var14 = this.uniformBuffers[this.turn];
         this.writeUniforms(var13, var14, var1, var4, var5);
         ensureBones(var12, var13);
         List<y.g> var15 = var2.runs();
         GpuBuffer var16 = var15.isEmpty() ? null : this.upload(var12, var13, var2);
         int var17 = 0;

         for (y.g var19 : var15) {
            var17 = Math.max(var17, var19.count() / 4);
         }

         GpuQuery var53 = var9 ? beginTiming(var13) : null;

         try {
            class_12137 var54 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            class_12137 var20 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
            class_5590 var21 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            GpuBuffer var22 = var17 > 0 ? var21.method_68274(var17 * 6) : null;
            RenderPass var23 = var13.createRenderPass(
               () -> "uwu client X-Ray " + this.name + " (bodies)", this.ownerView, OptionalInt.of(0), this.depthView, OptionalDouble.of(1.0)
            );

            try {
               if (var16 != null) {
                  var23.setPipeline(w.DEPTH);
                  var23.setUniform("UwuClientXRay", var14);
                  var23.bindTexture("SceneDepthSampler", var6, var54);
                  var23.setVertexBuffer(0, var16);
                  var23.setIndexBuffer(var22, var21.method_31924());
                  drawRuns(var23, var15);
               }
            } catch (Throwable var49) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var45) {
                     var49.addSuppressed(var45);
                  }
               }

               throw var49;
            }

            if (var23 != null) {
               var23.close();
            }

            var23 = var13.createRenderPass(() -> "uwu client X-Ray " + this.name, this.pictureView, OptionalInt.of(-1));

            try {
               var23.setUniform("UwuClientXRay", var14);
               var23.bindTexture("SceneDepthSampler", var6, var54);
               var23.bindTexture("TerrainDepthSampler", var7, var54);
               var23.bindTexture("BodyDepthSampler", this.depthView, var54);
               var23.bindTexture("BodySampler", this.ownerView, var54);
               if (var1.style == 0 && var16 != null) {
                  var23.setPipeline(w.FILM);
                  var23.setVertexBuffer(0, var16);
                  var23.setIndexBuffer(var22, var21.method_31924());
                  drawRuns(var23, var15);
               }

               var23.setUniform("UwuClientXRayBones", bones);
               if (var1.style == 2) {
                  var23.setPipeline(w.LINES);
                  var23.draw(0, var1.bodies * (j.lines().size() + j.joints().size()) * 6);
               } else {
                  var23.setPipeline(w.BONES);
                  var23.draw(0, var1.bodies * j.solids().size() * 36);
               }
            } catch (Throwable var51) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var44) {
                     var51.addSuppressed(var44);
                  }
               }

               throw var51;
            }

            if (var23 != null) {
               var23.close();
            }

            var23 = var13.createRenderPass(() -> "uwu client X-Ray " + this.name + " glow source", this.haloAView, OptionalInt.of(0));

            try {
               var23.setPipeline(w.HALO_SOURCE);
               var23.bindTexture("HaloSampler", this.pictureView, var54);
               var23.draw(0, 3);
            } catch (Throwable var48) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var43) {
                     var48.addSuppressed(var43);
                  }
               }

               throw var48;
            }

            if (var23 != null) {
               var23.close();
            }

            var23 = var13.createRenderPass(() -> "uwu client X-Ray " + this.name + " glow across", this.haloBView, OptionalInt.empty());

            try {
               var23.setPipeline(w.HALO_BLUR_X);
               var23.bindTexture("HaloSampler", this.haloAView, var20);
               var23.draw(0, 3);
            } catch (Throwable var47) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var42) {
                     var47.addSuppressed(var42);
                  }
               }

               throw var47;
            }

            if (var23 != null) {
               var23.close();
            }

            var23 = var13.createRenderPass(() -> "uwu client X-Ray " + this.name + " glow down", this.haloAView, OptionalInt.empty());

            try {
               var23.setPipeline(w.HALO_BLUR_Y);
               var23.bindTexture("HaloSampler", this.haloBView, var20);
               var23.draw(0, 3);
            } catch (Throwable var46) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var41) {
                     var46.addSuppressed(var41);
                  }
               }

               throw var46;
            }

            if (var23 != null) {
               var23.close();
            }

            var23 = var13.createRenderPass(() -> "uwu client X-Ray " + this.name + " over the image", var3, OptionalInt.empty());

            try {
               var23.setPipeline(var8 != null ? w.COMPOSITE_HAND : w.COMPOSITE);
               var23.setUniform("UwuClientXRay", var14);
               var23.bindTexture("AccumSampler", this.pictureView, var54);
               var23.bindTexture("HaloSampler", this.haloAView, var20);
               if (var8 != null) {
                  var23.bindTexture("HandMaskSampler", var8, var54);
               }

               var23.draw(0, 3);
            } catch (Throwable var50) {
               if (var23 != null) {
                  try {
                     var23.close();
                  } catch (Throwable var40) {
                     var50.addSuppressed(var40);
                  }
               }

               throw var50;
            }

            if (var23 != null) {
               var23.close();
            }
         } finally {
            if (var53 != null) {
               var13.timerQueryEnd(var53);
               pendingQuery = var53;
            }
         }

         if (var9) {
            timingCpu = timingCpu + (System.nanoTime() - var10) / 1000000.0;
            timingBodies = timingBodies + var1.bodies;
         }
      }
   }

   private static void drawRuns(RenderPass var0, List<y.g> var1) {
      int var2 = 0;

      for (y.g var4 : var1) {
         var0.bindTexture("Sampler0", var4.texture().comp_5226(), var4.texture().comp_5227());
         var0.drawIndexed(var2, 0, var4.count() / 4 * 6, 1);
         var2 += var4.count();
      }
   }

   void stage(e var1, y var2, GpuTextureView var3, GpuTextureView var4, int var5, int var6) {
      GpuDevice var7 = RenderSystem.getDevice();
      CommandEncoder var8 = var7.createCommandEncoder();
      this.ensure(var7, var5, var6);
      GpuBuffer var9 = this.uniformBuffers[this.turn ^ 1];
      this.writeUniforms(var8, var9, var1, var5, var6);
      List<y.g> var10 = var2.runs();
      GpuBuffer var11 = var10.isEmpty() ? null : this.upload(var7, var8, var2);
      int var12 = 0;

      for (y.g var14 : var10) {
         var12 = Math.max(var12, var14.count() / 4);
      }

      GpuBuffer var19 = B0.m73();
      RenderPass var20 = var8.createRenderPass(() -> "uwu client X-Ray preview stage", var3, OptionalInt.of(-16777216), var4, OptionalDouble.of(1.0));

      try {
         var20.setUniform("UwuClientXRay", var9);
         var20.setUniform("UwuClientTheme", var19);
         var20.setPipeline(w.STAGE);
         var20.draw(0, 3);
         if (var11 != null) {
            class_5590 var15 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            var20.setPipeline(w.SKIN);
            var20.setVertexBuffer(0, var11);
            var20.setIndexBuffer(var15.method_68274(var12 * 6), var15.method_31924());
            drawRuns(var20, var10);
         }
      } catch (Throwable var18) {
         if (var20 != null) {
            try {
               var20.close();
            } catch (Throwable var17) {
               var18.addSuppressed(var17);
            }
         }

         throw var18;
      }

      if (var20 != null) {
         var20.close();
      }
   }

   private GpuBuffer upload(GpuDevice var1, CommandEncoder var2, y var3) {
      class_287 var4 = new class_287(this.bytes, class_5596.field_27382, class_290.field_1577);
      float[] var5 = var3.data();
      int[] var6 = var3.meta();
      int var7 = 0;

      for (y.g var9 : var3.runs()) {
         for (int var10 = var9.first(); var10 < var9.first() + var9.count(); var10++) {
            int var11 = var10 * 8;
            int var12 = var6[var10];
            var4.method_22912(var5[var11], var5[var11 + 1], var5[var11 + 2])
               .method_22913(var5[var11 + 3], var5[var11 + 4])
               .method_1336(var12 & 0xFF, var12 >> 8 & 0xFF, 0, 255)
               .method_22914(var5[var11 + 5], var5[var11 + 6], var5[var11 + 7]);
         }

         var7 += var9.count();
      }

      int var17 = class_290.field_1577.getVertexSize();
      long var18 = (long)var7 * var17;
      GpuBuffer var19 = this.vertexBuffers[this.turn];
      if (var19 == null || var19.size() < var18) {
         long var20 = 65536L;

         while (var20 < var18) {
            var20 <<= 1;
         }

         if (var19 != null) {
            var19.close();
         }

         var19 = var1.createBuffer(() -> "uwu client X-Ray " + this.name + " vertices", 40, var20);
         this.vertexBuffers[this.turn] = var19;
      }

      class_9801 var21 = var4.method_60800();

      try {
         var2.writeToBuffer(var19.slice(0L, var18), var21.method_60818());
      } catch (Throwable var16) {
         if (var21 != null) {
            try {
               var21.close();
            } catch (Throwable var15) {
               var16.addSuppressed(var15);
            }
         }

         throw var16;
      }

      if (var21 != null) {
         var21.close();
      }

      return var19;
   }

   private void writeUniforms(CommandEncoder var1, GpuBuffer var2, e var3, int var4, int var5) {
      float[] var6 = var3.palette;
      Std140Builder var7 = Std140Builder.intoBuffer(this.uniformStaging.clear())
         .putMat4f(var3.viewProj)
         .putMat4f(var3.inverse)
         .putVec4(var4, var5, var3.time, Math.max(0.75F, var5 / 1080.0F))
         .putVec4(var3.style, var3.glow, var3.skin, var3.walls ? 1.0F : 0.0F)
         .putVec4(var6[0], var6[1], var6[2], var3.scan ? 1.0F : 0.0F)
         .putVec4(var6[3], var6[4], var6[5], var3.focal)
         .putVec4(var6[6], var6[7], var6[8], var3.terrain ? 1.0F : 0.0F);
      float[] var8 = var3.info;

      for (int var9 = 0; var9 < 64; var9++) {
         var7.putVec4(var8[var9 * 4], var8[var9 * 4 + 1], var8[var9 * 4 + 2], var8[var9 * 4 + 3]);
      }

      for (int var10 = 0; var10 < 192; var10++) {
         var7.putMat4f(var3.parts[var10]);
      }

      for (int var11 = 0; var11 < 192; var11++) {
         var7.putVec4(var3.eyes[var11]);
      }

      var1.writeToBuffer(var2.slice(), var7.get());
   }

   private static void ensureBones(GpuDevice var0, CommandEncoder var1) {
      if (bones == null) {
         ByteBuffer var2 = MemoryUtil.memAlloc(BONES_SIZE);

         try {
            Std140Builder var3 = Std140Builder.intoBuffer(var2);
            float[] var4 = j.packed();

            for (byte var5 = 0; var5 < var4.length; var5 += 4) {
               var3.putVec4(var4[var5], var4[var5 + 1], var4[var5 + 2], var4[var5 + 3]);
            }

            for (j.p var6 : j.lines()) {
               var3.putVec4(var6.ax(), var6.ay(), var6.az(), var6.partA());
               var3.putVec4(var6.bx(), var6.by(), var6.bz(), var6.partB());
            }

            for (j.o var13 : j.joints()) {
               var3.putVec4(var13.x(), var13.y(), var13.z(), var13.part());
               var3.putVec4(var13.size(), var13.ring() ? 1.0F : 0.0F, 0.0F, 0.0F);
            }

            GpuBuffer var12 = var0.createBuffer(() -> "uwu client X-Ray skeleton", 136, BONES_SIZE);
            var1.writeToBuffer(var12.slice(), var3.get());
            bones = var12;
         } finally {
            MemoryUtil.memFree(var2);
         }
      }
   }

   private void ensure(GpuDevice var1, int var2, int var3) {
      if (this.uniformStaging == null) {
         for (int var4 = 0; var4 < 2; var4++) {
            this.uniformBuffers[var4] = var1.createBuffer(() -> "uwu client X-Ray " + this.name + " uniforms", 136, 16592L);
         }

         this.uniformStaging = MemoryUtil.memAlloc(16592);
      }

      if (this.picture == null || this.width != var2 || this.height != var3) {
         this.release();
         this.picture = var1.createTexture(() -> "uwu client X-Ray " + this.name + " picture", 12, TextureFormat.RGBA8, var2, var3, 1, 1);
         this.pictureView = var1.createTextureView(this.picture);
         this.depth = var1.createTexture(() -> "uwu client X-Ray " + this.name + " depth", 12, TextureFormat.DEPTH32, var2, var3, 1, 1);
         this.depthView = var1.createTextureView(this.depth);
         this.owner = var1.createTexture(() -> "uwu client X-Ray " + this.name + " bodies", 12, TextureFormat.RGBA8, var2, var3, 1, 1);
         this.ownerView = var1.createTextureView(this.owner);
         int var6 = Math.max(1, var2 / 4);
         int var5 = Math.max(1, var3 / 4);
         this.haloA = var1.createTexture(() -> "uwu client X-Ray " + this.name + " glow", 12, TextureFormat.RGBA8, var6, var5, 1, 1);
         this.haloAView = var1.createTextureView(this.haloA);
         this.haloB = var1.createTexture(() -> "uwu client X-Ray " + this.name + " glow blur", 12, TextureFormat.RGBA8, var6, var5, 1, 1);
         this.haloBView = var1.createTextureView(this.haloB);
         this.width = var2;
         this.height = var3;
      }
   }

   private void release() {
      if (this.pictureView != null) {
         this.pictureView.close();
         this.picture.close();
         this.depthView.close();
         this.depth.close();
         this.ownerView.close();
         this.owner.close();
         this.haloAView.close();
         this.haloA.close();
         this.haloBView.close();
         this.haloB.close();
         this.pictureView = this.depthView = this.ownerView = this.haloAView = this.haloBView = null;
         this.picture = this.depth = this.owner = this.haloA = this.haloB = null;
      }
   }

   static void setTiming(boolean var0) {
      timing = var0;
      timingCpu = 0.0;
      timingGpu = 0.0;
      timingBodies = 0;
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
                  "uwu client X-Ray: {} ms CPU, {} ms GPU per frame ({} bodies on average)",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     String.format(Locale.ROOT, "%.1f", (double)timingBodies / timingFrames)
                  }
               );
            timingCpu = 0.0;
            timingGpu = 0.0;
            timingBodies = 0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }
}