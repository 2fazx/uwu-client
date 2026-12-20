package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.qs.t;
import java.nio.ByteBuffer;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

public final class j {
   private static final w STUDIO = new w();
   private static final p pose = new p();
   private static final o.p frame = new o.p();
   private static class_6367 target;
   private static GpuBuffer camera;
   private static ByteBuffer staging;
   private static boolean studioReady;
   private static String lastError;

   private j() {
   }

   public static boolean ready(t.r var0) {
      return o.acquire(var0.id()) != null;
   }

   public static void draw(
      dev.uwuclient.er.w var0, t.r var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      if (!(var8 <= 0.0F) && !(var9 <= 0.0F) && !(var5 <= 0.0F) && !(var0.alpha() <= 0.0F)) {
         o.s var12 = o.acquire(var1.id());
         if (var12 != null) {
            try {
               GpuDevice var13 = RenderSystem.getDevice();
               float var14 = (float)Math.hypot(var0.transform().m00(), var0.transform().m01());
               float var15 = (float)Math.hypot(var0.transform().m10(), var0.transform().m11());
               float var16 = Math.min(4096, var13.getMaxTextureSize());
               float var17 = Math.min(Math.max(0.5F, 2.0F * var0.pixelScale() * Math.max(var14, var15)), Math.min(var16 / var8, var16 / var9));
               int var18 = Math.max(1, Math.round(var8 * var17));
               int var19 = Math.max(1, Math.round(var9 * var17));
               if (target == null) {
                  target = new class_6367("uwu client garage showroom", var18, var19, true);
               } else if (target.field_1482 != var18 || target.field_1481 != var19) {
                  target.method_1234(var18, var19);
               }

               if (camera == null) {
                  camera = var13.createBuffer(() -> "uwu client garage camera", 136, 128L);
                  staging = MemoryUtil.memAlloc(128);
               }

               if (!studioReady) {
                  STUDIO.studio();
                  studioReady = true;
               }

               pose.yaw = 0.0F;
               pose.groundPitch = pose.groundRoll = pose.bodyPitch = pose.bodyRoll = pose.heave = pose.lean = pose.wheelie = pose.swing = 0.0F;
               pose.steer = var11;
               pose.wheelAngle = var11 * (float)Math.toRadians(var1.turnAngle());
               pose.crank = var10;

               for (int var20 = 0; var20 < 4; var20++) {
                  pose.spin[var20] = var10;
                  pose.travel[var20] = 0.0F;
               }

               pose.compute(new Matrix4f(), var1);
               float var28 = 0.24F;
               float var21 = (float)Math.sqrt(1.0F - var28 * var28);
               Matrix4f var22 = new Matrix4f().translation(0.0F, 0.0F, -9.0F).rotateX((float)Math.asin(var28)).rotateY(var6).translate(0.0F, -var7, 0.0F);
               float var23 = var8 / var9;
               float var24 = var9 / 2.0F / var5;
               Matrix4f var25 = new Matrix4f().ortho(-var24 * var23, var24 * var23, -var24, var24, 1.0F, 18.0F);
               CommandEncoder var26 = var13.createCommandEncoder();
               var26.writeToBuffer(camera.slice(), Std140Builder.intoBuffer(staging.clear()).putMat4f(var22).putMat4f(var25).get());
               o.linear(var2, frame.paint);
               frame.flake = 0.55F;
               frame.exposure = 0.72F;
               frame.sun.set(-0.45F, 0.78F, 0.44F).normalize();
               frame.sunStrength = 1.0F;
               o.linear(dev.uwuclient.packages.client.e7.x.tint(-3558145), frame.sunColor);
               frame.skyTop.set(0.55F, 0.52F, 0.62F);
               frame.skyEdge.set(0.42F, 0.38F, 0.55F);
               frame.skyLevel = 1.0F;
               frame.blockLevel = 0.0F;
               frame.rain = 0.0F;
               frame.drl = 1.0F;
               frame.head = 0.0F;
               frame.tail = 0.55F;
               frame.brake = frame.indicatorL = frame.indicatorR = frame.reverse = frame.interior = 0.0F;
               frame.screenW = 1.0F / var18;
               frame.screenH = 1.0F / var19;
               frame.openOn = 0.0F;
               o.draw(var12, pose.parts, frame, STUDIO, target.method_71639(), target.method_71640(), null, null, camera);
               var0.image(
                  target.method_71639(),
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  true,
                  var3 - var8 / 2.0F,
                  var4 - var9 / 2.0F,
                  var8,
                  var9,
                  0.0F,
                  1.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  -1
               );
               lastError = null;
            } catch (RuntimeException var27) {
               if (!var27.toString().equals(lastError)) {
                  qo.LOGGER.error("uwu client garage preview could not render", var27);
               }

               lastError = var27.toString();
            }
         }
      }
   }

   public static class_6367 portrait(t.r var0, int var1, int var2) {
      o.s var3 = o.acquire(var0.id());
      if (var3 == null) {
         return null;
      } else {
         GpuDevice var4 = RenderSystem.getDevice();
         class_6367 var5 = new class_6367("uwu client garage portrait", var1, var2, true);
         if (camera == null) {
            camera = var4.createBuffer(() -> "uwu client garage camera", 136, 128L);
            staging = MemoryUtil.memAlloc(128);
         }

         if (!studioReady) {
            STUDIO.studio();
            studioReady = true;
         }

         pose.yaw = 0.0F;
         pose.groundPitch = pose.groundRoll = pose.bodyPitch = pose.bodyRoll = pose.heave = pose.lean = pose.wheelie = pose.swing = 0.0F;
         pose.steer = 0.35F;
         pose.wheelAngle = 0.25F;
         pose.crank = 0.0F;

         for (int var6 = 0; var6 < 4; var6++) {
            pose.spin[var6] = 0.0F;
            pose.travel[var6] = 0.0F;
         }

         pose.compute(new Matrix4f(), var0);
         float var16 = 0.17F;
         float var7 = var0.hi().z - var0.lo().z;
         float var8 = var0.hi().y;
         float var9 = Math.max(var7 * 0.32F, var8 * 0.6F);
         float var10 = var8 * 0.46F;
         Matrix4f var11 = new Matrix4f()
            .translation(0.0F, 0.0F, -9.0F)
            .rotateX((float)Math.asin(var16))
            .rotateY(0.72F)
            .translate(0.0F, -var10, -(var0.hi().z + var0.lo().z) * 0.5F);
         float var12 = (float)var1 / var2;
         Matrix4f var13 = new Matrix4f().ortho(-var9 * var12, var9 * var12, -var9, var9, 1.0F, 18.0F);
         CommandEncoder var14 = var4.createCommandEncoder();
         var14.writeToBuffer(camera.slice(), Std140Builder.intoBuffer(staging.clear()).putMat4f(var11).putMat4f(var13).get());
         t.u var15 = var0.paints().getFirst();
         o.linear(var15.color(), frame.paint);
         frame.flake = 0.55F;
         frame.exposure = 0.72F;
         frame.sun.set(-0.45F, 0.78F, 0.44F).normalize();
         frame.sunStrength = 1.0F;
         frame.sunColor.set(1.0F, 0.96F, 0.92F);
         frame.skyTop.set(0.55F, 0.52F, 0.62F);
         frame.skyEdge.set(0.42F, 0.38F, 0.55F);
         frame.skyLevel = 1.0F;
         frame.blockLevel = 0.0F;
         frame.rain = 0.0F;
         frame.drl = 1.0F;
         frame.head = 0.0F;
         frame.tail = 0.55F;
         frame.brake = frame.indicatorL = frame.indicatorR = frame.reverse = frame.interior = 0.0F;
         frame.screenW = 1.0F / var1;
         frame.screenH = 1.0F / var2;
         frame.openOn = 0.0F;
         frame.cockpit = 0.0F;
         o.draw(var3, pose.parts, frame, STUDIO, var5.method_71639(), var5.method_71640(), null, null, camera);
         return var5;
      }
   }

   public static void close() {
      if (target != null) {
         target.method_1238();
      }

      target = null;
      if (camera != null) {
         camera.close();
      }

      camera = null;
      if (staging != null) {
         MemoryUtil.memFree(staging);
      }

      staging = null;
      STUDIO.close();
      studioReady = false;
      lastError = null;
   }

}
