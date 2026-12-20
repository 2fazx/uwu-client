package dev.uwuclient.packages.client.e9;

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
import dev.uwuclient.e9.z;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.vault.NativeModuleVault;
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
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

final class f {
   private static final int UBO_SIZE = 240;
   private static final int TEXELS = 3;
   private static final int GROUND_BYTES = 49152;
   private static final RenderPipeline PIPELINE = pipeline(NativeModuleVault.literal(f.class, "LBL7m8W3mxiUhymnUdOAbBaab+vfVy5/ABDLexHbx+Btjm/MwA=="), false);
   private static final RenderPipeline PIPELINE_MASKED = pipeline(
      NativeModuleVault.literal(f.class, "wsyzwFx1/5bJK1KN69CCuq4tfRrdgfO0zVF64TIL0eIqLiBy9kdxDJNYK/c="), true
   );
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static ByteBuffer groundBytes;
   private static GpuTexture ground;
   private static GpuTextureView groundView;
   private static GpuTexture scene;
   private static GpuTextureView sceneView;
   private static int sceneWidth;
   private static int sceneHeight;
   private static final boolean[] motion = new boolean[4096];
   private static final Vector4f corner = new Vector4f();
   private static final float[] rect = new float[4];
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private f() {
   }

   private static RenderPipeline pipeline(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/shockwave"))
         .withFragmentShader(qo.id("core/shockwave"))
         .withUniform("Fog", class_10789.field_60031)
         .withUniform("UwuClientShockwave", class_10789.field_60031)
         .withSampler("DepthSampler")
         .withSampler("SceneSampler")
         .withSampler("GroundSampler");
      if (var1) {
         var2.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var2.withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingFrames = 0;
   }

   static void draw(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTextureView var2 = var1.method_71639();
      GpuTexture var3 = var1.method_30277();
      GpuTextureView var4 = var1.method_71640();
      if (var2 != null && var3 != null && var4 != null && i.fog != null) {
         GpuDevice var5 = RenderSystem.getDevice();
         if (var5.precompilePipeline(PIPELINE).isValid()) {
            if (rectangle()) {
               ensure(var5, var1.field_1482, var1.field_1481);
               CommandEncoder var6 = var5.createCommandEncoder();
               pack();
               var6.writeToTexture(ground, groundBytes.clear(), class_1012.field_4997, 0, 0, 0, 0, 192, 64);
               var6.copyTextureToTexture(var3, scene, 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
               GpuTextureView var7 = i.shaders ? h.draw() : null;
               RenderPipeline var8 = var7 != null && var5.precompilePipeline(PIPELINE_MASKED).isValid() ? PIPELINE_MASKED : PIPELINE;
               z var9 = y.SHOCKWAVE;
               s var10 = s.resolve(var9.palette.get(), var9.color.argb());
               Std140Builder var11 = Std140Builder.intoBuffer(staging.clear())
                  .putMat4f(i.viewProj)
                  .putMat4f(i.inverse)
                  .putVec4(var1.field_1482, var1.field_1481, var9.glow.floatValue(), 0.0F)
                  .putVec4((float)(i.originX - i.camX), (float)(i.originZ - i.camZ), (float)(i.baseY - i.camY), 64.0F)
                  .putVec4(i.highest + 0.01F, i.deepest + 0.01F, i.focal * var1.field_1481 * 0.5F, 0.0F)
                  .putVec4(channel(var10.first, 16), channel(var10.first, 8), channel(var10.first, 0), 0.0F)
                  .putVec4(channel(var10.second, 16), channel(var10.second, 8), channel(var10.second, 0), 0.0F)
                  .putVec4(channel(var10.accent, 16), channel(var10.accent, 8), channel(var10.accent, 0), 0.0F)
                  .putVec4(rect[0], rect[1], rect[2], rect[3]);
               var6.writeToBuffer(uniforms.slice(), var11.get());
               class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               GpuQuery var13 = timing ? beginTiming(var6) : null;

               try {
                  RenderPass var14 = var6.createRenderPass(() -> "uwu client shockwave", var2, OptionalInt.empty());

                  try {
                     var14.setPipeline(var8);
                     RenderSystem.bindDefaultUniforms(var14);
                     var14.setUniform("Fog", i.fog);
                     var14.setUniform("UwuClientShockwave", uniforms);
                     var14.bindTexture("DepthSampler", var4, var12);
                     var14.bindTexture("SceneSampler", sceneView, var12);
                     var14.bindTexture("GroundSampler", groundView, var12);
                     if (var8 == PIPELINE_MASKED) {
                        var14.bindTexture("HandMaskSampler", var7, var12);
                     }

                     var14.draw(0, 6);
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
                     var6.timerQueryEnd(var13);
                     pendingQuery = var13;
                  }
               }
            }
         }
      }
   }

   private static void pack() {
      byte var0 = 64;
      ByteBuffer var1 = groundBytes;
      MemoryUtil.memSet(MemoryUtil.memAddress0(var1), 0, 49152L);
      int var2 = i.boxX0;
      int var3 = i.boxX1;
      int var4 = i.boxZ0;
      int var5 = i.boxZ1;

      for (int var6 = var4; var6 <= var5; var6++) {
         for (int var7 = var2; var7 <= var3; var7++) {
            int var8 = var6 * var0 + var7;
            motion[var8] = !Float.isNaN(i.tops[var8]) && (Math.abs(i.sinks[var8]) > 8.0E-4F || i.shines[var8] > 0.004F);
         }
      }

      for (int var16 = var4; var16 <= var5; var16++) {
         for (int var17 = var2; var17 <= var3; var17++) {
            int var18 = var16 * var0 + var17;
            float var9 = i.tops[var18];
            if (!Float.isNaN(var9)) {
               int var10 = moves(var17, var16, 1, var2, var3, var4, var5) ? 1 : 0;
               int var11 = var10 != 1 && !moves(var17, var16, 2, var2, var3, var4, var5) ? 0 : 2;
               int var12 = Math.clamp((long)(Math.round((var9 - i.baseY) * 256.0F) + 8192), 1, 16383);
               float var13 = i.sinks[var18];
               int var14 = Math.clamp((long)(Math.round(var13 * 16384.0F) + 32768), 0, 65535);
               int var15 = (var16 * var0 + var17) * 3 * 4;
               var1.put(var15, (byte)(var12 >> 6));
               var1.put(var15 + 1, (byte)((var12 & 63) << 2 | var10 | var11));
               var1.put(var15 + 2, (byte)(var14 >> 8));
               var1.put(var15 + 3, (byte)var14);
               var1.put(var15 + 4, (byte)Math.round(Math.clamp(i.shines[var18], 0.0F, 1.0F) * 255.0F));
               var1.put(var15 + 5, (byte)Math.round(i.hues[var18] * 255.0F));
               var1.put(var15 + 7, (byte)-1);
               var1.put(var15 + 8, edge(var9, var13, var17 - 1, var16, var2, var3, var4, var5));
               var1.put(var15 + 9, edge(var9, var13, var17 + 1, var16, var2, var3, var4, var5));
               var1.put(var15 + 10, edge(var9, var13, var17, var16 - 1, var2, var3, var4, var5));
               var1.put(var15 + 11, edge(var9, var13, var17, var16 + 1, var2, var3, var4, var5));
            }
         }
      }
   }

   private static byte edge(float var0, float var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      float var8 = var0;
      float var9 = 0.0F;
      if (var2 >= var4 && var2 <= var5 && var3 >= var6 && var3 <= var7) {
         int var10 = var3 * 64 + var2;
         if (!Float.isNaN(i.tops[var10])) {
            var8 = i.tops[var10];
            var9 = i.sinks[var10];
         }
      }

      float var14 = var8 - var9 - (var0 - var1);
      float var11 = var1 - var9;
      float var12 = Math.max(Math.min(var14, var11), 0.0F);
      float var13 = Math.max(Math.min(-var14, -var11), 0.0F);
      return (byte)Math.clamp((long)(Math.round((var12 - var13) * 512.0F) + 128), 0, 255);
   }

   private static boolean moves(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      byte var7 = 64;

      for (int var8 = Math.max(var1 - var2, var5); var8 <= Math.min(var1 + var2, var6); var8++) {
         for (int var9 = Math.max(var0 - var2, var3); var9 <= Math.min(var0 + var2, var4); var9++) {
            if (motion[var8 * var7 + var9]) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean rectangle() {
      float var0 = Float.MAX_VALUE;
      float var1 = -Float.MAX_VALUE;
      byte var2 = 64;

      for (int var3 = i.boxZ0; var3 <= i.boxZ1; var3++) {
         for (int var4 = i.boxX0; var4 <= i.boxX1; var4++) {
            float var5 = i.tops[var3 * var2 + var4];
            if (!Float.isNaN(var5)) {
               var0 = Math.min(var0, var5);
               var1 = Math.max(var1, var5);
            }
         }
      }

      if (var0 > var1) {
         return false;
      } else {
         float var17 = (float)(i.originX + i.boxX0 - i.camX);
         float var18 = (float)(i.originX + i.boxX1 + 1 - i.camX);
         float var19 = (float)(i.originZ + i.boxZ0 - i.camZ);
         float var6 = (float)(i.originZ + i.boxZ1 + 1 - i.camZ);
         float var7 = (float)(var0 - i.deepest - 0.05F - i.camY);
         float var8 = (float)(var1 + i.highest + 0.05F - i.camY);
         float var9 = Float.MAX_VALUE;
         float var10 = Float.MAX_VALUE;
         float var11 = -Float.MAX_VALUE;
         float var12 = -Float.MAX_VALUE;
         boolean var13 = false;

         for (int var14 = 0; var14 < 8; var14++) {
            corner.set((var14 & 1) == 0 ? var17 : var18, (var14 & 2) == 0 ? var7 : var8, (var14 & 4) == 0 ? var19 : var6, 1.0F);
            i.viewProj.transform(corner);
            if (corner.w < 0.05F) {
               var13 = true;
               break;
            }

            float var15 = corner.x / corner.w;
            float var16 = corner.y / corner.w;
            var9 = Math.min(var9, var15);
            var10 = Math.min(var10, var16);
            var11 = Math.max(var11, var15);
            var12 = Math.max(var12, var16);
         }

         if (var13) {
            var10 = -1.0F;
            var9 = -1.0F;
            var12 = 1.0F;
            var11 = 1.0F;
         }

         rect[0] = Math.max(var9, -1.0F);
         rect[1] = Math.max(var10, -1.0F);
         rect[2] = Math.min(var11, 1.0F);
         rect[3] = Math.min(var12, 1.0F);
         return rect[0] < rect[2] && rect[1] < rect[3];
      }
   }

   private static void ensure(GpuDevice var0, int var1, int var2) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client shockwave", 136, 240L);
         staging = MemoryUtil.memAlloc(240);
         groundBytes = MemoryUtil.memAlloc(49152);
         ground = var0.createTexture(() -> "uwu client shockwave ground", 5, TextureFormat.RGBA8, 192, 64, 1, 1);
         groundView = var0.createTextureView(ground);
      }

      if (scene == null || sceneWidth != var1 || sceneHeight != var2) {
         if (scene != null) {
            sceneView.close();
            scene.close();
         }

         scene = var0.createTexture(() -> "uwu client shockwave scene", 5, TextureFormat.RGBA8, var1, var2, 1, 1);
         sceneView = var0.createTextureView(scene);
         sceneWidth = var1;
         sceneHeight = var2;
      }
   }

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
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
               .info("uwu client shockwave: {} ms GPU per frame ({} waves)", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), i.waves.size());
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

}
