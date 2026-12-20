package dev.uwuclient.packages.client.v;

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
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import dev.uwuclient.v.x;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryUtil;

final class h {
   private static final int UBO_SIZE = 336;
   private static final RenderPipeline PIPELINE = pipeline(false);
   private static final RenderPipeline MASKED = pipeline(true);
   private static final RenderPipeline FLIGHT = flightPipeline(false);
   private static final RenderPipeline FLIGHT_MASKED = flightPipeline(true);
   private static final int OBJECT_VEC4S = 4;
   private static final int MAX_OBJECTS = 124;
   private static final int FLIGHT_SIZE = 8288;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static GpuBuffer flightUniforms;
   private static ByteBuffer flightStaging;
   private static final double[] trail = new double[9];
   private static GpuTexture scene;
   private static GpuTextureView sceneView;
   private static int sceneWidth;
   private static int sceneHeight;
   private static float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static boolean paletteSettled;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private h() {
   }

   private static RenderPipeline pipeline(boolean var0) {
      Builder var1 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id(var0 ? "pipeline/cyberspace_masked" : "pipeline/cyberspace"))
         .withVertexShader(qo.id("core/cyberspace"))
         .withFragmentShader(qo.id("core/cyberspace"))
         .withUniform("Fog", class_10789.field_60031)
         .withUniform("UwuClientCyberspace", class_10789.field_60031)
         .withSampler("SceneSampler")
         .withSampler("DepthSampler")
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var0) {
         var1.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var1.build();
   }

   private static RenderPipeline flightPipeline(boolean var0) {
      Builder var1 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id(var0 ? "pipeline/cyberspace_flight_masked" : "pipeline/cyberspace_flight"))
         .withVertexShader(qo.id("core/cyberspace_flight"))
         .withFragmentShader(qo.id("core/cyberspace_flight"))
         .withUniform("UwuClientCyberspace", class_10789.field_60031)
         .withUniform("UwuClientCyberspaceFlight", class_10789.field_60031)
         .withSampler("DepthSampler")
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

   static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingFrames = 0;
   }

   static void draw(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTexture var2 = var1.method_30277();
      GpuTextureView var3 = var1.method_71639();
      GpuTextureView var4 = var1.method_71640();
      if (var2 != null && var3 != null && var4 != null && d.fog != null) {
         GpuDevice var5 = RenderSystem.getDevice();
         GpuTextureView var6 = d.shaders ? dev.uwuclient.f.h.draw() : null;
         RenderPipeline var7 = var6 != null ? MASKED : PIPELINE;
         if (var5.precompilePipeline(var7).isValid()) {
            int var8 = var1.field_1482;
            int var9 = var1.field_1481;
            ensure(var5, var8, var9);
            CommandEncoder var10 = var5.createCommandEncoder();
            var10.copyTextureToTexture(var2, scene, 0, 0, 0, 0, 0, var8, var9);
            var10.writeToBuffer(uniforms.slice(), uniforms(var8, var9, var6 != null));
            GpuQuery var11 = timing ? beginTiming(var10) : null;
            class_12137 var12 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            RenderPass var13 = var10.createRenderPass(() -> "uwu client cyberspace", var3, OptionalInt.empty());

            try {
               var13.setPipeline(var7);
               RenderSystem.bindDefaultUniforms(var13);
               var13.setUniform("Fog", d.fog);
               var13.setUniform("UwuClientCyberspace", uniforms);
               var13.bindTexture("SceneSampler", sceneView, var12);
               var13.bindTexture("DepthSampler", var4, var12);
               if (var6 != null) {
                  var13.bindTexture("HandMaskSampler", var6, var12);
               }

               var13.draw(0, 3);
            } catch (Throwable var22) {
               if (var13 != null) {
                  try {
                     var13.close();
                  } catch (Throwable var20) {
                     var22.addSuppressed(var20);
                  }
               }

               throw var22;
            }

            if (var13 != null) {
               var13.close();
            }

            try {
               drawFlight(var5, var10, var3, var4, var6, var12);
            } finally {
               if (var11 != null) {
                  var10.timerQueryEnd(var11);
                  pendingQuery = var11;
               }
            }
         }
      }
   }

   private static void drawFlight(
      GpuDevice var0, CommandEncoder var1, GpuTextureView var2, GpuTextureView var3, GpuTextureView var4, class_12137 var5
   ) {
      if (!(d.flight <= 0.001F) && (!u.packets.isEmpty() || !u.bits.isEmpty())) {
         RenderPipeline var6 = var4 != null ? FLIGHT_MASKED : FLIGHT;
         if (var0.precompilePipeline(var6).isValid()) {
            if (flightUniforms == null) {
               flightUniforms = var0.createBuffer(() -> "uwu client cyberspace flight", 136, 8288L);
               flightStaging = MemoryUtil.memCalloc(8288);
            }

            Std140Builder var7 = Std140Builder.intoBuffer(flightStaging.clear())
               .putMat4f(d.viewProj)
               .putVec4(d.right.x, d.right.y, d.right.z, 0.0F)
               .putVec4(d.up.x, d.up.y, d.up.z, 0.0F);
            int var8 = 0;

            for (u.z var10 : u.packets) {
               if (var8 >= 124) {
                  break;
               }

               float var11 = digital(var10.x, var10.y, var10.z) * d.flight * smoothstep(0.0F, 0.25F, var10.age);
               if (!(var11 <= 0.001F)) {
                  u.trail(var10, trail);
                  float var12 = var10.stopped >= 0.0F ? 1.0F - smoothstep(0.0F, 0.15F, var10.stopped) : 1.0F;
                  var7.putVec4(rx(trail[0]), ry(trail[1]), rz(trail[2]), var10.size)
                     .putVec4(rx(trail[3]), ry(trail[4]), rz(trail[5]), var11)
                     .putVec4(rx(trail[6]), ry(trail[7]), rz(trail[8]), 1.0F)
                     .putVec4(var10.tint, 0.0F, 0.0F, var12);
                  var8++;
               }
            }

            for (u.e var20 : u.bits) {
               if (var8 >= 124) {
                  break;
               }

               float var22 = digital(var20.x, var20.y, var20.z) * d.flight;
               float var23 = smoothstep(0.0F, 0.4F, var20.age) * (1.0F - smoothstep(var20.life - 0.9F, var20.life, var20.age));
               if (!(var22 * var23 <= 0.001F)) {
                  float var13 = rx(var20.x);
                  float var14 = ry(var20.y);
                  float var15 = rz(var20.z);
                  var7.putVec4(var13, var14, var15, var20.size * (0.4F + 0.6F * var23))
                     .putVec4(var13, var14, var15, var22)
                     .putVec4(var13, var14, var15, 0.0F)
                     .putVec4(var20.tint, 1.0F, var20.spin, var23);
                  var8++;
               }
            }

            if (var8 != 0) {
               ByteBuffer var19 = var7.get();
               var1.writeToBuffer(flightUniforms.slice(0L, var19.remaining()), var19);
               RenderPass var21 = var1.createRenderPass(() -> "uwu client cyberspace flight", var2, OptionalInt.empty());

               try {
                  var21.setPipeline(var6);
                  RenderSystem.bindDefaultUniforms(var21);
                  var21.setUniform("UwuClientCyberspace", uniforms);
                  var21.setUniform("UwuClientCyberspaceFlight", flightUniforms);
                  var21.bindTexture("DepthSampler", var3, var5);
                  if (var4 != null) {
                     var21.bindTexture("HandMaskSampler", var4, var5);
                  }

                  var21.draw(0, var8 * 18);
               } catch (Throwable var17) {
                  if (var21 != null) {
                     try {
                        var21.close();
                     } catch (Throwable var16) {
                        var17.addSuppressed(var16);
                     }
                  }

                  throw var17;
               }

               if (var21 != null) {
                  var21.close();
               }
            }
         }
      }
   }

   private static float digital(double var0, double var2, double var4) {
      double var6 = var0 - d.originX;
      double var8 = var2 - d.originY;
      double var10 = var4 - d.originZ;
      float var12 = (float)Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
      float var13 = d.outer >= d.far ? 1.0F : 1.0F - smoothstep(d.outer - 0.6F, d.outer + 0.6F, var12);
      float var14 = d.inner <= 0.0F ? 1.0F : smoothstep(d.inner - 0.6F, d.inner + 0.6F, var12);
      return var13 * var14;
   }

   private static float rx(double var0) {
      return (float)(var0 - d.camX);
   }

   private static float ry(double var0) {
      return (float)(var0 - d.camY);
   }

   private static float rz(double var0) {
      return (float)(var0 - d.camZ);
   }

   private static ByteBuffer uniforms(int var0, int var1, boolean var2) {
      x var3 = y.CYBERSPACE;
      ease(s.resolve(var3.palette.get(), var3.color.argb()));
      int var4 = (int)Math.floor(d.camX);
      int var5 = (int)Math.floor(d.camY);
      int var6 = (int)Math.floor(d.camZ);
      float var7 = d.far;
      float var8 = d.outer >= var7 ? 1.0E9F : d.outer;
      float var9 = d.inner <= 0.0F ? -100.0F : d.inner;
      float var10 = smoothstep(0.55F * var7, var7, d.outer >= var7 ? var7 : d.outer) * (1.0F - smoothstep(0.55F * var7, var7, Math.max(d.inner, 0.0F)));
      float var11 = d.sunAngle;
      float var12 = d.moonAngle;
      Std140Builder var13 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(d.inverse)
         .putIVec4(var4, var5, var6, var2 ? 1 : 0)
         .putVec4((float)(d.camX - var4), (float)(d.camY - var5), (float)(d.camZ - var6), (float)(d.clock % 3600.0))
         .putVec4(var0, var1, d.focal, d.glow)
         .putVec4(palette[0], palette[1], palette[2], d.reality)
         .putVec4(palette[3], palette[4], palette[5], d.circuits)
         .putVec4(palette[6], palette[7], palette[8], d.sky)
         .putVec4(d.porcelain, 0.0F, d.glitch, (float)Math.floor(d.clock * 18.0) % 997.0F)
         .putVec4(-((float)Math.sin(var11)), (float)Math.cos(var11), 0.0F, d.overworld ? 1.0F : 0.0F)
         .putVec4(-((float)Math.sin(var12)), (float)Math.cos(var12), 0.0F, 0.0F)
         .putVec4((float)(d.originX - d.camX), (float)(d.originY - d.camY), (float)(d.originZ - d.camZ), var8)
         .putVec4(var9, var10, var7, 0.0F)
         .putIVec4(d.targetX, d.targetY, d.targetZ, d.targeting ? 1 : 0)
         .putVec4(d.mining, d.targetAge, d.shaders ? 1.0F : 0.0F, 0.0F);

      for (int var14 = 0; var14 < 4; var14++) {
         double var15 = d.scans[var14 * 4 + 3];
         var13.putVec4((float)(d.scans[var14 * 4] - d.camX), (float)(d.scans[var14 * 4 + 1] - d.camY), (float)(d.scans[var14 * 4 + 2] - d.camZ), (float)var15);
      }

      return var13.get();
   }

   private static void ease(s var0) {
      set(0, var0.first);
      set(3, var0.second);
      set(6, var0.accent);
      float var1 = paletteSettled ? 0.12F : 1.0F;
      paletteSettled = true;

      for (int var2 = 0; var2 < palette.length; var2++) {
         palette[var2] = palette[var2] + (paletteTarget[var2] - palette[var2]) * var1;
      }
   }

   private static void set(int var0, int var1) {
      paletteTarget[var0] = (var1 >>> 16 & 0xFF) / 255.0F;
      paletteTarget[var0 + 1] = (var1 >>> 8 & 0xFF) / 255.0F;
      paletteTarget[var0 + 2] = (var1 & 0xFF) / 255.0F;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, Math.min((var2 - var0) / (var1 - var0), 1.0F));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void ensure(GpuDevice var0, int var1, int var2) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client cyberspace", 136, 336L);
         staging = MemoryUtil.memAlloc(336);
      }

      if (scene == null || sceneWidth != var1 || sceneHeight != var2) {
         if (scene != null) {
            sceneView.close();
            scene.close();
         }

         scene = var0.createTexture(() -> "uwu client cyberspace scene", 5, TextureFormat.RGBA8, var1, var2, 1, 1);
         sceneView = var0.createTextureView(scene);
         sceneWidth = var1;
         sceneHeight = var2;
      }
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
               .info(
                  "uwu client cyberspace: {} ms GPU per frame at {}x{}",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), sceneWidth, sceneHeight}
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

}
