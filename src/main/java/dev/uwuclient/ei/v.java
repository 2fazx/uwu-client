package dev.uwuclient.ei;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryUtil;

final class v {
   private static final RenderPipeline WORLD = pipeline("halo", false);
   private static final RenderPipeline PREVIEW = pipeline("halo_preview", true);
   private static GpuBuffer worldUniforms;
   private static GpuBuffer previewUniforms;
   private static ByteBuffer staging;
   private static String lastError;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;
   private final g screen = new g();

   private static RenderPipeline pipeline(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/halo"))
         .withFragmentShader(qo.id("core/halo"))
         .withUniform("UwuClientHalo", class_10789.field_60031)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var1) {
         var2.withShaderDefine("HALO_PREVIEW");
      } else {
         var2.withUniform("Fog", class_10789.field_60031).withSampler("DepthSampler");
      }

      return var2.build();
   }

   private static boolean ready(boolean var0) {
      return RenderSystem.getDevice().precompilePipeline(var0 ? PREVIEW : WORLD).isValid();
   }

   private static ByteBuffer staging() {
      if (staging == null) {
         staging = MemoryUtil.memAlloc(15984);
      }

      return staging.clear();
   }

   void drawWorld(b var1, g.o var2, GpuBufferSlice var3) {
      class_310 var4 = class_310.method_1551();
      class_276 var5 = var4.method_1522();
      GpuTextureView var6 = var5.method_71639();
      GpuTextureView var7 = var5.method_71640();
      if (var6 != null && var7 != null && ready(false)) {
         var2.width = var5.field_1482;
         var2.height = var5.field_1481;
         var2.depth = true;
         if (this.screen.project(var1, var2)) {
            try {
               if (worldUniforms == null) {
                  worldUniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client halo", 136, 15984L);
               }

               ByteBuffer var8 = this.screen.pack(var2, staging());
               CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
               var9.writeToBuffer(worldUniforms.slice(0L, var8.remaining()), var8);
               GpuQuery var10 = timing ? beginTiming(var9) : null;

               try {
                  RenderPass var11 = var9.createRenderPass(() -> "uwu client halo", var6, OptionalInt.empty());

                  try {
                     var11.setPipeline(WORLD);
                     RenderSystem.bindDefaultUniforms(var11);
                     var11.setUniform("Fog", var3);
                     var11.setUniform("UwuClientHalo", worldUniforms);
                     var11.bindTexture("DepthSampler", var7, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     var11.draw(0, 6);
                  } catch (Throwable var20) {
                     if (var11 != null) {
                        try {
                           var11.close();
                        } catch (Throwable var19) {
                           var20.addSuppressed(var19);
                        }
                     }

                     throw var20;
                  }

                  if (var11 != null) {
                     var11.close();
                  }
               } finally {
                  if (var10 != null) {
                     var9.timerQueryEnd(var10);
                     pendingQuery = var10;
                  }
               }

               lastError = null;
            } catch (RuntimeException var22) {
               report(var22);
            }
         }
      }
   }

   void drawPreview(b var1, g.o var2, class_6367 var3) {
      GpuTextureView var4 = var3.method_71639();
      if (var4 != null && ready(true)) {
         var2.width = var3.field_1482;
         var2.height = var3.field_1481;
         var2.depth = false;

         try {
            if (previewUniforms == null) {
               previewUniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client halo preview", 136, 15984L);
            }

            boolean var5 = this.screen.project(var1, var2);
            CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
            if (var5) {
               ByteBuffer var7 = this.screen.pack(var2, staging());
               var6.writeToBuffer(previewUniforms.slice(0L, var7.remaining()), var7);
            }

            RenderPass var13 = var6.createRenderPass(() -> "uwu client halo preview", var4, OptionalInt.of(0));

            try {
               if (var5) {
                  var13.setPipeline(PREVIEW);
                  var13.setUniform("UwuClientHalo", previewUniforms);
                  var13.draw(0, 6);
               }
            } catch (Throwable var11) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var10) {
                     var11.addSuppressed(var10);
                  }
               }

               throw var11;
            }

            if (var13 != null) {
               var13.close();
            }

            lastError = null;
         } catch (RuntimeException var12) {
            report(var12);
         }
      }
   }

   String stats() {
      return this.screen.stats();
   }

   private static void report(RuntimeException var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client halo could not render", var0);
      }
   }

   static void timing(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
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
         timingMillis = timingMillis + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER.info("uwu client halo: {} ms GPU per frame", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames));
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }
}
