package dev.uwuclient.ol;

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
import java.nio.ByteOrder;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;

final class p {
   private static final RenderPipeline REACH = screen("cave_reach", "cave_reach")
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withColorWrite(false, false)
      .build();
   private static final RenderPipeline HAZE = motes("cave_haze")
      .withShaderDefine("HAZE")
      .withSampler("ReachSampler")
      .withBlend(new BlendFunction(SourceFactor.ONE_MINUS_DST_COLOR, DestFactor.ONE, SourceFactor.ONE_MINUS_DST_ALPHA, DestFactor.ONE))
      .build();
   private static final RenderPipeline LAY = lay(false);
   private static final RenderPipeline LAY_MASKED = lay(true);
   private static final RenderPipeline STARS = stars(false);
   private static final RenderPipeline STARS_MASKED = stars(true);
   private static GpuTexture haze;
   private static GpuTexture reach;
   private static GpuTextureView hazeView;
   private static GpuTextureView reachView;
   private static int layerWidth;
   private static int layerHeight;
   private static GpuBuffer buffer;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static int count;
   private static int small;
   private static double originX;
   private static double originZ;
   private static int limit;

   private p() {
   }

   private static Builder screen(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/cave_screen"))
         .withFragmentShader(qo.id("core/" + var1))
         .withUniform("UwuClientCaveLight", class_10789.field_60031)
         .withSampler("DepthSampler")
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
   }

   private static Builder motes(String var0) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/cave_light"))
         .withFragmentShader(qo.id("core/cave_light"))
         .withUniform("UwuClientCaveLight", class_10789.field_60031)
         .withUniform("CaveMotes", class_10789.field_60032, TextureFormat.RGBA8)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
   }

   private static RenderPipeline lay(boolean var0) {
      Builder var1 = screen(var0 ? "cave_lay_masked" : "cave_lay", "cave_lay")
         .withSampler("HazeSampler")
         .withSampler("ReachSampler")
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
      if (var0) {
         var1.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var1.build();
   }

   private static RenderPipeline stars(boolean var0) {
      Builder var1 = motes(var0 ? "cave_stars_masked" : "cave_stars").withSampler("DepthSampler").withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
      if (var0) {
         var1.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var1.build();
   }

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(REACH).isValid()
         && var0.precompilePipeline(HAZE).isValid()
         && var0.precompilePipeline(LAY).isValid()
         && var0.precompilePipeline(STARS).isValid();
   }

   static int limit() {
      if (limit == 0) {
         limit = Math.min(200000, Math.max(65536, GL11.glGetInteger(35883)) / 3);
      }

      return limit;
   }

   static int motes() {
      return count;
   }

   static double originX() {
      return originX;
   }

   static double originZ() {
      return originZ;
   }

   static void upload(v var0) {
      count = var0.count;
      small = var0.small;
      originX = var0.originX;
      originZ = var0.originZ;
      int var1 = var0.words.length * 4;
      if (var1 != 0) {
         if (staging == null || staging.capacity() < var1) {
            if (staging != null) {
               MemoryUtil.memFree(staging);
            }

            staging = MemoryUtil.memAlloc(var1 + var1 / 2).order(ByteOrder.LITTLE_ENDIAN);
         }

         staging.clear();
         staging.asIntBuffer().put(var0.words);
         staging.limit(var1);
         GpuDevice var2 = RenderSystem.getDevice();
         if (buffer == null || buffer.size() < var1) {
            if (buffer != null) {
               buffer.close();
            }

            buffer = var2.createBuffer(() -> "uwu client cave motes", 264, var1 + var1 / 2L);
         }

         var2.createCommandEncoder().writeToBuffer(buffer.slice(0L, var1), staging);
      }
   }

   static void draw(r var0, GpuTextureView var1, GpuTextureView var2, GpuTextureView var3, GpuQuery var4) {
      GpuDevice var5 = RenderSystem.getDevice();
      CommandEncoder var6 = var5.createCommandEncoder();

      try {
         if (count <= 0 || buffer == null) {
            return;
         }

         int var7 = var1.getWidth(0);
         int var8 = var1.getHeight(0);
         int var9 = Math.clamp((long)Math.round(var8 / 480.0F), 2, 4);
         layer(var5, Math.max(1, (var7 + var9 - 1) / var9), Math.max(1, (var8 + var9 - 1) / var9));
         var0.hazeWidth = layerWidth;
         var0.hazeHeight = layerHeight;
         if (uniforms == null) {
            uniforms = var5.createBuffer(() -> "uwu client cave uniforms", 136, 528L);
         }

         var6.writeToBuffer(uniforms.slice(), var0.write());
         class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         RenderPass var11 = var6.createRenderPass(() -> "uwu client cave reach", hazeView, OptionalInt.of(0), reachView, OptionalDouble.of(1.0));

         try {
            var11.setPipeline(REACH);
            var11.setUniform("UwuClientCaveLight", uniforms);
            var11.bindTexture("DepthSampler", var2, var10);
            var11.draw(0, 6);
         } catch (Throwable var27) {
            if (var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var25) {
                  var27.addSuppressed(var25);
               }
            }

            throw var27;
         }

         if (var11 != null) {
            var11.close();
         }

         var11 = var6.createRenderPass(() -> "uwu client cave haze", hazeView, OptionalInt.empty());

         try {
            var11.setPipeline(HAZE);
            var11.setUniform("UwuClientCaveLight", uniforms);
            var11.setUniform("CaveMotes", buffer);
            var11.bindTexture("ReachSampler", reachView, var10);
            var11.draw(0, count * 6);
         } catch (Throwable var26) {
            if (var11 != null) {
               try {
                  var11.close();
               } catch (Throwable var24) {
                  var26.addSuppressed(var24);
               }
            }

            throw var26;
         }

         if (var11 != null) {
            var11.close();
         }

         boolean var31 = var3 != null && var5.precompilePipeline(LAY_MASKED).isValid() && var5.precompilePipeline(STARS_MASKED).isValid();
         RenderPass var12 = var6.createRenderPass(() -> "uwu client cave light", var1, OptionalInt.empty());

         try {
            var12.setPipeline(var31 ? LAY_MASKED : LAY);
            var12.setUniform("UwuClientCaveLight", uniforms);
            var12.bindTexture("DepthSampler", var2, var10);
            var12.bindTexture("HazeSampler", hazeView, var10);
            var12.bindTexture("ReachSampler", reachView, var10);
            if (var31) {
               var12.bindTexture("HandMaskSampler", var3, var10);
            }

            var12.draw(0, 6);
            if (small > 0 && !var0.glowStyle()) {
               var12.setPipeline(var31 ? STARS_MASKED : STARS);
               var12.setUniform("UwuClientCaveLight", uniforms);
               var12.setUniform("CaveMotes", buffer);
               var12.bindTexture("DepthSampler", var2, var10);
               if (var31) {
                  var12.bindTexture("HandMaskSampler", var3, var10);
               }

               var12.draw(0, small * 6);
            }
         } catch (Throwable var28) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var23) {
                  var28.addSuppressed(var23);
               }
            }

            throw var28;
         }

         if (var12 != null) {
            var12.close();
         }
      } finally {
         if (var4 != null) {
            var6.timerQueryEnd(var4);
         }
      }
   }

   private static void layer(GpuDevice var0, int var1, int var2) {
      if (haze == null || layerWidth != var1 || layerHeight != var2) {
         closeLayer();
         byte var3 = 12;
         haze = var0.createTexture(() -> "uwu client cave haze", var3, TextureFormat.RGBA8, var1, var2, 1, 1);
         reach = var0.createTexture(() -> "uwu client cave reach", var3, TextureFormat.DEPTH32, var1, var2, 1, 1);
         hazeView = var0.createTextureView(haze);
         reachView = var0.createTextureView(reach);
         layerWidth = var1;
         layerHeight = var2;
      }
   }

   private static void closeLayer() {
      if (hazeView != null) {
         hazeView.close();
      }

      if (reachView != null) {
         reachView.close();
      }

      if (haze != null) {
         haze.close();
      }

      if (reach != null) {
         reach.close();
      }

      reach = null;
      haze = null;
      reachView = null;
      hazeView = null;
      layerHeight = 0;
      layerWidth = 0;
   }

   static void close() {
      if (buffer != null || haze != null || uniforms != null) {
         closeLayer();
         if (buffer != null) {
            buffer.close();
            buffer = null;
         }

         if (uniforms != null) {
            uniforms.close();
            uniforms = null;
         }

         if (staging != null) {
            MemoryUtil.memFree(staging);
            staging = null;
         }

         small = 0;
         count = 0;
      }
   }
}
