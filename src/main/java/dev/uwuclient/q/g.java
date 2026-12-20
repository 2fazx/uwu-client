package dev.uwuclient.q;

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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class g {
   private static final int UBO_SIZE = 336;
   private static final float TOP_MARGIN = 2.0F;
   private static final float GROW_EXTRA = 6.0F;
   private static final RenderPipeline PIPELINE = pipeline("area_highlight", false);
   private static final RenderPipeline PIPELINE_MASKED = pipeline("area_highlight_masked", true);
   private static boolean framed;
   static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   static double camX;
   static double camY;
   static double camZ;
   static float focal = 1.428148F;
   private static GpuBufferSlice fog;
   private static boolean shaders;
   private static long lastNanos;
   private static class_638 lastLevel;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static GpuTexture scene;
   private static GpuTextureView sceneView;
   private static int sceneWidth;
   private static int sceneHeight;
   private static final Vector4f corner = new Vector4f();
   private static final float[] rect = new float[4];
   private static String lastError;
   private static x demo;
   private static float frozen = -1.0F;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private g() {
   }

   private static RenderPipeline pipeline(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/area_highlight"))
         .withFragmentShader(qo.id("core/area_highlight"))
         .withUniform("Fog", class_10789.field_60031)
         .withUniform("UwuClientAreaHighlight", class_10789.field_60031)
         .withSampler("DepthSampler")
         .withSampler("SceneSampler")
         .withSampler("NearestA")
         .withSampler("PiecesA")
         .withSampler("NearestB")
         .withSampler("PiecesB");
      if (var1) {
         var2.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var2.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = false;

      for (x var5 : x.all()) {
         framed = framed | var5.active();
      }

      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         focal = Math.abs(var2.m11());
         class_243 var6 = var0.method_71156();
         camX = var6.field_1352;
         camY = var6.field_1351;
         camZ = var6.field_1350;
         fog = var3;
         shaders = B0.m39();
         if (shaders) {
            h.want();
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      if (!B0.m38()) {
         class_310 var1 = class_310.method_1551();
         class_638 var2 = var1.field_1687;
         long var3 = System.nanoTime();
         float var5 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - lastNanos) / 1.0E9F);
         lastNanos = var3;
         if (var2 != lastLevel) {
            lastLevel = var2;

            for (x var7 : x.all()) {
               var7.clear();
            }
         }

         if (var2 != null) {
            for (x var13 : x.all()) {
               var13.update(var2, var5);
               if (frozen >= 0.0F && var13.target != null) {
                  var13.morph = frozen;
               }
            }

            if (var0 && RenderSystem.getDevice().precompilePipeline(PIPELINE).isValid()) {
               try {
                  GpuTextureView var12 = null;
                  boolean var15 = false;

                  for (x var9 : x.all()) {
                     if (!var9.current.shape.isEmpty() || var9.target != null) {
                        if (!var15) {
                           var15 = true;
                           if (!copyScene(var1)) {
                              return;
                           }

                           if (shaders) {
                              var12 = h.draw();
                           }
                        }

                        draw(var1, var2, var9, var12);
                     }
                  }
               } catch (Throwable var10) {
                  String var14 = var10.toString();
                  if (!var14.equals(lastError)) {
                     lastError = var14;
                     qo.LOGGER.error("uwu client area highlight failed", var10);
                  }
               }
            }
         }
      }
   }

   private static void draw(class_310 var0, class_638 var1, x var2, GpuTextureView var3) {
      class_276 var4 = var0.method_1522();
      GpuTextureView var5 = var4.method_71639();
      GpuTextureView var6 = var4.method_71640();
      if (var5 != null && var6 != null && fog != null) {
         x.e var7 = var2.current;
         x.e var8 = var2.target;
         boolean var9 = !var7.shape.isEmpty();
         boolean var10 = var8 != null && !var8.shape.isEmpty();
         if (var9 || var10) {
            GpuDevice var11 = RenderSystem.getDevice();
            CommandEncoder var12 = var11.createCommandEncoder();
            if (var9) {
               var7.upload(var11, var12);
            }

            if (var10) {
               var8.upload(var11, var12);
            }

            if (rectangle(var1, var9 ? var7.shape : null, var10 ? var8.shape : null)) {
               if (uniforms == null) {
                  uniforms = var11.createBuffer(() -> "uwu client area highlight", 136, 336L);
                  staging = MemoryUtil.memAlloc(336);
               }

               b var13 = var2.style();
               float var14 = var8 == null ? 0.0F : ease(var2.morph);
               float var15;
               float var16;
               if (var9 && var10) {
                  var15 = var7.plate + (var8.plate - var7.plate) * var14;
                  var16 = Math.max(var7.top, var8.top);
               } else {
                  var15 = var9 ? var7.plate : var8.plate;
                  var16 = var9 ? var7.top : var8.top;
               }

               float var17 = (float)(System.nanoTime() % 3600000000000L) / 1.0E9F;
               Std140Builder var18 = Std140Builder.intoBuffer(staging.clear())
                  .putMat4f(viewProj)
                  .putMat4f(inverse)
                  .putVec4(var4.field_1482, var4.field_1481, 2.0F / (focal * var4.field_1481), var14)
                  .putVec4(rect[0], rect[1], rect[2], rect[3]);
               grid(var18, var9 ? var7.shape : null);
               grid(var18, var10 ? var8.shape : null);
               var18.putVec4(var9 ? var7.shape.maxDepth + 6.0F : 0.0F, var10 ? var8.shape.maxDepth + 6.0F : 0.0F, 16.0F, var17)
                  .putVec4(
                     Float.isNaN(var15) ? 0.0F : (float)(var15 - camY),
                     var13.throughWalls ? 1.0F : 0.0F,
                     Float.isNaN(var15) ? 0.0F : 1.0F,
                     Float.isNaN(var16) ? 10000.0F : (float)(var16 + 2.0F - camY)
                  )
                  .putVec4(var13.mode == b.d.FLAT ? 1.0F : 0.0F, (float)(flatHeight(var1, var13) - camY), 0.0F, 0.0F)
                  .putVec4(
                     Math.clamp(var13.fill, 0.0F, 1.0F),
                     Math.clamp(var13.glow, 0.0F, 1.0F),
                     Math.max(0.01F, var13.rim) / 2.0F,
                     Math.clamp(var13.opacity, 0.0F, 1.0F)
                  )
                  .putVec4(channel(var13.first, 16), channel(var13.first, 8), channel(var13.first, 0), 0.0F)
                  .putVec4(channel(var13.second, 16), channel(var13.second, 8), channel(var13.second, 0), 0.0F)
                  .putVec4(channel(var13.accent, 16), channel(var13.accent, 8), channel(var13.accent, 0), 0.0F);
               var12.writeToBuffer(uniforms.slice(), var18.get());
               GpuTextureView var19 = var9 ? var7.nearestView() : var8.nearestView();
               GpuTextureView var20 = var9 ? var7.piecesView() : var8.piecesView();
               GpuTextureView var21 = var10 ? var8.nearestView() : var19;
               GpuTextureView var22 = var10 ? var8.piecesView() : var20;
               RenderPipeline var23 = var3 != null && RenderSystem.getDevice().precompilePipeline(PIPELINE_MASKED).isValid() ? PIPELINE_MASKED : PIPELINE;
               class_12137 var24 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
               GpuQuery var25 = timing ? beginTiming(var12) : null;

               try {
                  RenderPass var26 = var12.createRenderPass(() -> "uwu client area highlight", var5, OptionalInt.empty());

                  try {
                     var26.setPipeline(var23);
                     RenderSystem.bindDefaultUniforms(var26);
                     var26.setUniform("Fog", fog);
                     var26.setUniform("UwuClientAreaHighlight", uniforms);
                     var26.bindTexture("DepthSampler", var6, var24);
                     var26.bindTexture("SceneSampler", sceneView, var24);
                     var26.bindTexture("NearestA", var19, var24);
                     var26.bindTexture("PiecesA", var20, var24);
                     var26.bindTexture("NearestB", var21, var24);
                     var26.bindTexture("PiecesB", var22, var24);
                     if (var23 == PIPELINE_MASKED) {
                        var26.bindTexture("HandMaskSampler", var3, var24);
                     }

                     var26.draw(0, 6);
                  } catch (Throwable var34) {
                     if (var26 != null) {
                        try {
                           var26.close();
                        } catch (Throwable var33) {
                           var34.addSuppressed(var33);
                        }
                     }

                     throw var34;
                  }

                  if (var26 != null) {
                     var26.close();
                  }
               } finally {
                  if (var25 != null) {
                     var12.timerQueryEnd(var25);
                     pendingQuery = var25;
                  }
               }
            }
         }
      }
   }

   private static boolean copyScene(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTexture var2 = var1.method_30277();
      if (var2 == null) {
         return false;
      } else {
         GpuDevice var3 = RenderSystem.getDevice();
         if (scene == null || sceneWidth != var1.field_1482 || sceneHeight != var1.field_1481) {
            if (scene != null) {
               sceneView.close();
               scene.close();
            }

            scene = var3.createTexture(() -> "uwu client area scene", 5, TextureFormat.RGBA8, var1.field_1482, var1.field_1481, 1, 1);
            sceneView = var3.createTextureView(scene);
            sceneWidth = var1.field_1482;
            sceneHeight = var1.field_1481;
         }

         var3.createCommandEncoder().copyTextureToTexture(var2, scene, 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
         return true;
      }
   }

   static float flatHeight(class_638 var0, b var1) {
      return Float.isNaN(var1.flatHeight) ? var0.method_8615() : var1.flatHeight;
   }

   private static void grid(Std140Builder var0, s var1) {
      if (var1 == null) {
         var0.putVec4(0.0F, 0.0F, 1.0F, 0.0F).putVec4(1.0F, 1.0F, 1.0F, 1.0F);
      } else {
         var0.putVec4((float)(var1.originX - camX), (float)(var1.originZ - camZ), var1.texel, 1.0F)
            .putVec4(var1.gridX, var1.gridZ, var1.gridX * var1.texel, var1.gridZ * var1.texel);
      }
   }

   private static boolean rectangle(class_638 var0, s var1, s var2) {
      double var3 = Double.MAX_VALUE;
      double var5 = Double.MAX_VALUE;
      double var7 = -Double.MAX_VALUE;
      double var9 = -Double.MAX_VALUE;

      for (s var14 : new s[]{var1, var2}) {
         if (var14 != null) {
            int[] var15 = var14.bounds();
            var3 = Math.min(var3, (double)var15[0]);
            var5 = Math.min(var5, (double)var15[1]);
            var7 = Math.max(var7, (double)var15[2]);
            var9 = Math.max(var9, (double)var15[3]);
         }
      }

      float var25 = (float)(var3 - camX);
      float var26 = (float)(var7 - camX);
      float var27 = (float)(var5 - camZ);
      float var28 = (float)(var9 - camZ);
      float var29 = (float)(var0.method_31607() - camY);
      float var16 = (float)(var0.method_31600() + 1 - camY);
      float var17 = Float.MAX_VALUE;
      float var18 = Float.MAX_VALUE;
      float var19 = -Float.MAX_VALUE;
      float var20 = -Float.MAX_VALUE;
      boolean var21 = false;

      for (int var22 = 0; var22 < 8; var22++) {
         corner.set((var22 & 1) == 0 ? var25 : var26, (var22 & 2) == 0 ? var29 : var16, (var22 & 4) == 0 ? var27 : var28, 1.0F);
         viewProj.transform(corner);
         if (corner.w < 0.05F) {
            var21 = true;
            break;
         }

         float var23 = corner.x / corner.w;
         float var24 = corner.y / corner.w;
         var17 = Math.min(var17, var23);
         var18 = Math.min(var18, var24);
         var19 = Math.max(var19, var23);
         var20 = Math.max(var20, var24);
      }

      if (var21) {
         var18 = -1.0F;
         var17 = -1.0F;
         var20 = 1.0F;
         var19 = 1.0F;
      }

      rect[0] = Math.max(var17, -1.0F);
      rect[1] = Math.max(var18, -1.0F);
      rect[2] = Math.min(var19, 1.0F);
      rect[3] = Math.min(var20, 1.0F);
      return rect[0] < rect[2] && rect[1] < rect[3];
   }

   static float ease(float var0) {
      float var1 = Math.clamp(var0, 0.0F, 1.0F);
      return var1 < 0.5F ? 4.0F * var1 * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 3.0) / 2.0F;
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
            qo.LOGGER.info("uwu client area highlight: {} ms GPU per pass", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames));
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "demo":
            if (demo == null) {
               demo = new x("Demo");
               demo.style().title = "Demo area";
            }

            if (var1.length < 5 || var2.field_1724 == null) {
               demo.show(List.of());
               return;
            }

            int var14 = var2.field_1724.method_31476().field_9181;
            int var15 = var2.field_1724.method_31476().field_9180;
            ArrayList var7 = new ArrayList();

            for (byte var8 = 1; var8 + 3 < var1.length; var8 += 4) {
               int var9 = var14 + Integer.parseInt(var1[var8].trim());
               int var10 = var15 + Integer.parseInt(var1[var8 + 1].trim());
               int var11 = var14 + Integer.parseInt(var1[var8 + 2].trim());
               int var12 = var15 + Integer.parseInt(var1[var8 + 3].trim());
               var7.add(new s.t(Math.min(var9, var11), Math.min(var10, var12), Math.max(var9, var11), Math.max(var10, var12)));
            }

            demo.show(var7);
            break;
         case "style":
            if (demo != null && var1.length >= 5) {
               b var13 = demo.style();
               var13.fill = Float.parseFloat(var1[1]);
               var13.glow = Float.parseFloat(var1[2]);
               var13.roundness = Float.parseFloat(var1[3]);
               var13.throughWalls = Boolean.parseBoolean(var1[4]);
            }
            break;
         case "freeze":
            frozen = var1.length > 1 ? Math.clamp(Float.parseFloat(var1[1]), 0.0F, 0.999F) : 0.5F;
            break;
         case "unfreeze":
            frozen = -1.0F;
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingMillis = 0.0;
            timingFrames = 0;
            break;
         default:
            for (x var6 : x.all()) {
               qo.LOGGER
                  .info(
                     "Area highlight '{}': {} pieces, {} parts, grid {}x{} (x{}), morph {} to {}, plate {}",
                     new Object[]{
                        var6.name(),
                        var6.current.shape.primitives(),
                        var6.current.shape.components().size(),
                        var6.current.shape.gridX,
                        var6.current.shape.gridZ,
                        var6.current.shape.texel,
                        var6.morph,
                        var6.target == null ? "-" : var6.target.shape.primitives() + " pieces",
                        var6.current.plate
                     }
                  );
            }
      }
   }
}
