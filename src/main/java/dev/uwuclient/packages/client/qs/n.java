package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.qs.q;
import dev.uwuclient.qs.t;
import java.util.ArrayList;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10055;
import net.minecraft.class_12137;
import net.minecraft.class_12206;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class n {
   private static final float NEAR_CLEAR = 0.08F;
   private static final float NEAR_SOLID = 0.32F;
   private static final float INSIDE_CLEAR = 0.3F;
   private static final float INSIDE_SOLID = 0.6F;
   private static final RenderPipeline COMPOSITE = composite(
      NativeModuleVault.literal(n.class, "CC2pxoEaL9gGnwoz0XLDAumgV3S+BoORlav4LJY2ksBCgKqcs++qEc8vXU8="), false
   );
   private static final RenderPipeline COMPOSITE_SMOOTH = composite(
      NativeModuleVault.literal(n.class, "lbwm8eeYOT2j85YcrQoq4STPweFxot0ywHJdBhhPSmnCFpF4MJDE/fNWIB4iY/u+9A8e"), true
   );
   private static int devScale;
   private static long lastQualityFrame;
   private static int slowQualityFrames;
   private static boolean qualityLimited;
   private static boolean devNoDepthFirst;
   private static boolean devNoScreen;
   private static final p pose = new p();
   private static final p query = new p();
   private static final o.p frame = new o.p();
   private static final w env = new w();
   private static final Vector3f scratch = new Vector3f();
   private static class_6367 target;
   private static boolean worldRendering;
   private static String lastError;
   private static int warmed;
   private static int warmWait = 100;
   private static final Matrix4f levelView = new Matrix4f();
   private static final Matrix4f levelProjection = new Matrix4f();
   private static final Matrix4f computeInput = new Matrix4f();
   private static final Matrix4f rideTranslation = new Matrix4f();
   private static final Matrix4f uniformIdentity = new Matrix4f();
   private static final Vector3f eyeScratch = new Vector3f();
   private static final Vector3f frameSunDir = new Vector3f();
   private static final Vector3f uniformOrigin = new Vector3f();
   private static final Vector4f uniformWhite = new Vector4f(1.0F);

   private static RenderPipeline composite(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/garage_composite"))
         .withFragmentShader(qo.id("core/garage_composite"))
         .withSampler("CarColor")
         .withSampler("CarDepth")
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(true)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var1) {
         var2.withShaderDefine("SMOOTH");
      }

      return var2.build();
   }

   private n() {
   }

   public static void beginWorld() {
      worldRendering = true;
   }

   public static void endWorld() {
      worldRendering = false;
   }

   public static boolean isRider(class_10055 var0) {
      class_310 var1 = class_310.method_1551();
      return worldRendering
         && xk.visible()
         && (xk.mounted() || xk.boarding(partialTick()) > 0.0F)
         && var1.field_1724 != null
         && var0.field_53528 == var1.field_1724.method_5628();
   }

   public static float partialTick() {
      return class_310.method_1551().method_61966().method_60637(false);
   }

   private static p computed(float var0) {
      xk.pose(query, var0);
      query.compute(computeInput, xk.spec());
      return query;
   }

   public static class_243 worldPoint(float var0, float var1, float var2, float var3) {
      computed(var3).bodyPoint(var0, var1, var2, scratch);
      return xk.renderPosition(var3).method_1031(scratch.x, scratch.y, scratch.z);
   }

   public static class_243 riderOffset(float var0) {
      class_310 var1 = class_310.method_1551();
      float var2 = var1.field_1724 == null ? 1.0F : var1.field_1724.method_55693();
      Vector3f var3 = xk.spec().seat();
      class_243 var4 = worldPoint(var3.x, var3.y, var3.z, var0).method_1031(0.0, -0.70406246F * var2, 0.0);
      if (var1.field_1724 != null) {
         var4 = var4.method_1020(var1.field_1724.method_30950(var0));
      }

      return var4.method_1021(xk.boarding(var0));
   }

   public static class_243 cameraOffset(float var0) {
      return riderOffset(var0);
   }

   public static boolean cockpitActive() {
      class_310 var0 = class_310.method_1551();
      return xk.mounted() && var0.field_1690.method_31044().method_31034() && var0.method_1560() == var0.field_1724;
   }

   public static class_243 cockpitPosition(float var0) {
      if (xk.entering()) {
         Vector3f var1 = xk.entryEye(var0, eyeScratch);
         return worldPoint(var1.x, var1.y, var1.z, var0);
      } else {
         return seatEye(var0);
      }
   }

   public static class_243 seatEye(float var0) {
      Vector3f var1 = xk.spec().eye();
      return worldPoint(var1.x, var1.y, var1.z, var0);
   }

   public static boolean inClosedCabin(class_10055 var0) {
      return isRider(var0) && xk.spec().kind() == t.j.CAR && xk.boarding(partialTick()) > 0.5F;
   }

   static void warmUp() {
      if (--warmWait <= 0) {
         warmWait = 12;
         ArrayList var0 = new ArrayList<>(o.pipelines());
         var0.add(COMPOSITE);
         var0.add(COMPOSITE_SMOOTH);
         if (warmed < var0.size()) {
            RenderSystem.getDevice().precompilePipeline((RenderPipeline)var0.get(warmed++));
         }
      }
   }

   public static void devCamera(String var0) {
      if (var0.equals("off")) {
         xk.devCamera(null);
      } else {
         String[] var1 = var0.split(";");
         float[] var2 = new float[6];

         for (int var3 = 0; var3 < 6; var3++) {
            var2[var3] = Float.parseFloat(var1[var3]);
         }

         xk.devCamera(var2);
      }
   }

   public static void devPerf(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "scale":
            devScale = Integer.parseInt(var1[1]);
            break;
         case "depthfirst":
            devNoDepthFirst = !Boolean.parseBoolean(var1[1]);
            break;
         case "screen":
            devNoScreen = !Boolean.parseBoolean(var1[1]);
            break;
         case "mirrors":
            f.devEnabled(Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER.warn("Unknown mount perf setting {}", var0);
      }
   }

   public static float riderPitch(float var0) {
      p var1 = computed(var0);
      return var1.groundPitch - var1.bodyPitch + var1.wheelie;
   }

   public static float riderBank(float var0) {
      p var1 = computed(var0);
      return var1.groundRoll + var1.bodyRoll - var1.lean;
   }

   public static float riderForward() {
      return xk.spec().kind() == t.j.MOTORBIKE ? 0.42F : 0.0F;
   }

   static Matrix4fc modelView() {
      return dev.uwuclient.packages.client.oj.o.inUse() ? levelView : RenderSystem.getModelViewMatrix();
   }

   public static void frameMatrices(Matrix4f var0, Matrix4f var1) {
      levelView.set(var0);
      levelProjection.set(var1);
      x.frame(var0, var1);
   }

   public static void renderSheets() {
      m.frame();
      if (dev.uwuclient.packages.client.oj.o.inUse() && !f.capturing()) {
         draw(class_310.method_1551().field_1773.method_19418().method_71156(), null);
      }

      if (xk.visible() && cockpitActive() && v.framed() && !devNoScreen) {
         try {
            c.render(levelView, levelProjection, v.bodyMatrix());
         } catch (RuntimeException var1) {
            if (!var1.toString().equals(lastError)) {
               lastError = var1.toString();
               qo.LOGGER.error("uwu client Garage could not draw the screen", var1);
            }
         }
      }
   }

   public static void render(WorldRenderContext var0) {
      if (!f.capturing() && !dev.uwuclient.packages.client.oj.o.inUse()) {
         draw(var0.worldState().field_63082.field_63078, var0);
      }
   }

   private static void draw(class_243 var0, WorldRenderContext var1) {
      class_310 var2 = class_310.method_1551();
      if (xk.visible() && var2.field_1687 != null && var2.field_1724 != null) {
         try {
            renderRide(var1, var2, var0);
            lastError = null;
         } catch (RuntimeException var4) {
            if (!var4.toString().equals(lastError)) {
               lastError = var4.toString();
               qo.LOGGER.error("uwu client Garage could not render", var4);
            }
         }
      }
   }

   private static void renderRide(WorldRenderContext var0, class_310 var1, class_243 var2) {
      float var3 = partialTick();
      t.r var4 = xk.spec();
      if (!var1.field_1690.method_31044().method_31034() || !xk.mounted() || cockpitActive()) {
         o.s var5 = o.acquire(var4.id());
         if (var5 != null) {
            class_243 var6 = xk.renderPosition(var3);
            if (!(var6.method_1025(var2) > 16384.0)) {
               GpuDevice var7 = RenderSystem.getDevice();
               if (var7.precompilePipeline(COMPOSITE).isValid() && var7.precompilePipeline(COMPOSITE_SMOOTH).isValid()) {
                  class_276 var8 = var1.method_1522();
                  if (var8.method_71639() != null && var8.method_71640() != null) {
                     xk.pose(pose, var3);
                     Matrix4f var9 = rideTranslation.translation(
                        (float)(var6.field_1352 - var2.field_1352), (float)(var6.field_1351 - var2.field_1351), (float)(var6.field_1350 - var2.field_1350)
                     );
                     pose.compute(var9, var4);
                     boolean var10 = cockpitActive();
                     float var11 = var10 ? 0.0F : depthInside(var6, var2, var4);
                     fillFrame(var1, var3, var6, var4, var11, var10);
                     int var12 = supersampling(var8, var10, var7.getMaxTextureSize());
                     int var13 = var8.field_1482 * var12;
                     int var14 = var8.field_1481 * var12;
                     if (target == null) {
                        target = new class_6367("uwu client garage supersampled ride", var13, var14, true);
                     } else if (target.field_1482 != var13 || target.field_1481 != var14) {
                        target.method_1234(var13, var14);
                     }

                     frame.screenW = 1.0F / var13;
                     frame.screenH = 1.0F / var14;
                     frame.ssaa = var12;
                     GpuBufferSlice var15 = RenderSystem.getDynamicUniforms().method_71106(modelView(), uniformWhite, uniformOrigin, uniformIdentity);
                     o.draw(
                        var5,
                        pose.parts,
                        frame,
                        env,
                        target.method_71639(),
                        target.method_71640(),
                        var8.method_71640(),
                        var15,
                        null,
                        var10 && !xk.entering() && !devNoDepthFirst
                     );
                     CommandEncoder var16 = var7.createCommandEncoder();
                     class_12137 var17 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
                     class_12137 var18 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                     x.render(var0, var1, var3, var4, var5, var6, var2, frame);
                     RenderPass var19 = var16.createRenderPass(
                        () -> "uwu client garage composite", var8.method_71639(), OptionalInt.empty(), var8.method_71640(), OptionalDouble.empty()
                     );

                     try {
                        var19.setPipeline(var12 == 1 ? COMPOSITE_SMOOTH : COMPOSITE);
                        var19.bindTexture("CarColor", target.method_71639(), var17);
                        var19.bindTexture("CarDepth", target.method_71640(), var18);
                        var19.draw(0, 3);
                     } catch (Throwable var23) {
                        if (var19 != null) {
                           try {
                              var19.close();
                           } catch (Throwable var22) {
                              var23.addSuppressed(var22);
                           }
                        }

                        throw var23;
                     }

                     if (var19 != null) {
                        var19.close();
                     }

                     if (var10) {
                        f.update(var3, frame);
                        i.render(var0, var4, pose, var3, pose.body);
                        v.render(var0, pose.body);
                        f.render(var0, pose.body);
                     }

                     class_276 var20 = var0 == null ? null : var0.worldRenderer().method_29360();
                     if (var20 != null) {
                        var20.method_29329(var8);
                     }
                  }
               }
            }
         }
      }
   }

   private static int supersampling(class_276 var0, boolean var1, int var2) {
      boolean var3 = !dev.uwuclient.eb.y.MOUNTS.quality.is("Performance");
      if (!var3) {
         qualityLimited = false;
      }

      boolean var4 = var0.field_1482 <= var2 / 2 && var0.field_1481 <= var2 / 2;
      if (devScale <= 0) {
         if (var1 || !var3 || var0.field_1482 > 2600 || !var4) {
            lastQualityFrame = 0L;
            slowQualityFrames = 0;
            return 1;
         } else if (qualityLimited) {
            return 1;
         } else if (overBudget(System.nanoTime())) {
            qualityLimited = true;
            qo.LOGGER.warn("uwu client Garage: sustained slow Quality frames, using native resolution with edge smoothing");
            return 1;
         } else {
            return 2;
         }
      } else {
         return devScale == 2 && var4 ? 2 : 1;
      }
   }

   static boolean overBudget(long var0) {
      long var2 = var0 - lastQualityFrame;
      slowQualityFrames = lastQualityFrame != 0L && var2 > 100000000L ? slowQualityFrames + 1 : 0;
      lastQualityFrame = var0;
      return slowQualityFrames >= 4;
   }

   private static void fillFrame(class_310 var0, float var1, class_243 var2, t.r var3, float var4, boolean var5) {
      class_4184 var6 = var0.field_1773.method_19418();
      class_2338 var7 = class_2338.method_49638(var2.method_1031(0.0, 1.0, 0.0));
      frame.skyLevel = var0.field_1687.method_8314(class_1944.field_9284, var7) / 15.0F;
      frame.blockLevel = var0.field_1687.method_8314(class_1944.field_9282, var7) / 15.0F;
      frame.rain = var0.field_1687.method_8430(var1);
      frame.time = xk.time(var1);
      boolean var8 = var0.field_1687.method_8597().comp_642();
      float var9 = (Float)var6.method_75756().method_75689(class_12206.field_64340, var1) * (float) (Math.PI / 180.0);
      float var10 = var8 ? class_3532.method_15363((Float)var6.method_75756().method_75689(class_12206.field_64346, var1), 0.0F, 1.0F) : 0.0F;
      Vector3f var11 = frameSunDir.set(-class_3532.method_15374(var9), class_3532.method_15362(var9), 0.22F).normalize();
      float var12 = class_3532.method_15363(-var11.y * 4.0F - 0.1F, 0.0F, 1.0F);
      float var13 = var8 ? class_3532.method_15363(var11.y * 5.0F + 0.1F, 0.0F, 1.0F) : 0.0F;
      if (var12 > 0.0F && var8) {
         frame.sun.set(var11).negate();
         frame.sunStrength = var12 * 0.12F;
         frame.sunColor.set(0.6F, 0.7F, 1.0F);
      } else {
         frame.sun.set(var11);
         frame.sunStrength = var13;
         float var14 = 1.0F - class_3532.method_15363(var11.y * 2.2F, 0.0F, 1.0F);
         frame.sunColor.set(1.0F, class_3532.method_16439(var14, 0.96F, 0.62F), class_3532.method_16439(var14, 0.9F, 0.3F));
      }

      o.linear((Integer)var6.method_75756().method_75689(class_12206.field_63746, var1), frame.skyTop);
      o.linear((Integer)var6.method_75756().method_75689(class_12206.field_63742, var1), frame.skyEdge);
      if (!var8) {
         frame.skyTop.set(frame.skyEdge);
      }

      q var17 = dev.uwuclient.eb.y.MOUNTS;
      o.linear(var17.paint.argb(), frame.paint);
      o.linear(var17.cabinLight.argb(), frame.cabin);
      int var15 = dev.uwuclient.packages.client.e7.x.tint(-4222985);
      frame.build.set((var15 >> 16 & 0xFF) / 255.0F, (var15 >> 8 & 0xFF) / 255.0F, (var15 & 0xFF) / 255.0F);
      frame.flake = 0.55F;
      float var16 = var5 ? class_3532.method_15363(xk.boarding(var1), 0.0F, 1.0F) : 0.0F;
      var16 = var16 * var16 * (3.0F - 2.0F * var16);
      frame.cockpit = var16;
      frame.exposure = class_3532.method_16439(var16, 0.62F, 1.25F);
      s.apply(frame, var17, var3, var10, frame.skyLevel, frame.blockLevel, var1);
      frame.openClear = class_3532.method_16439(var4, 0.08F, 0.3F);
      frame.openSolid = class_3532.method_16439(var4, 0.32F, 0.6F);
      frame.openOn = var5 && !xk.entering() ? 0.0F : 1.0F;
      frame.openInside = var4;
      env.update(var0.field_1687, var2, var10, var5);
   }

   private static float depthInside(class_243 var0, class_243 var1, t.r var2) {
      class_243 var3 = var1.method_1020(var0);
      float var4 = pose.yaw * (float) (Math.PI / 180.0);
      float var5 = class_3532.method_15374(var4);
      float var6 = class_3532.method_15362(var4);
      double var7 = Math.abs(var6 * var3.field_1352 + var5 * var3.field_1350);
      double var9 = -var5 * var3.field_1352 + var6 * var3.field_1350;
      double var11 = var3.field_1351;
      double var13 = var2.bike() ? 0.32 : var2.halfWidth() * 0.88;
      double var15 = Math.max(
         var7 - var13, Math.max(Math.max(0.1 - var11, var11 - var2.height() * 0.94), Math.max(var2.lo().z * 0.92 - var9, var9 - var2.hi().z * 0.92))
      );
      return (float)Math.clamp(-var15 / 0.25, 0.0, 1.0);
   }

   public static void close() {
      o.close();
      env.close();
      x.close();
      c.close();
      f.close();
      r.close();
      j.close();
      if (target != null) {
         target.method_1238();
      }

      target = null;
      worldRendering = false;
      lastQualityFrame = 0L;
      slowQualityFrames = 0;
      qualityLimited = false;
      lastError = null;
   }
}
