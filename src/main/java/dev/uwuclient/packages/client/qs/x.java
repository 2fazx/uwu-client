package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.qs.t;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10789;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

final class x {
   private static final int UNIFORM_BYTES = 272;
   private static final RenderPipeline SHADOW = pipeline(
      NativeModuleVault.literal(x.class, "cH0mzR1CR4HqUy0FKbWnr332pBUojAyfnlylMIOZeJTYPw=="),
      BlendFunction.TRANSLUCENT,
      NativeModuleVault.literal(x.class, "OmRofbLJldBbBxJo6QU7JTzdKws6alSi+a2nO7FMYgeVyQ==")
   );
   private static final RenderPipeline LIGHT = pipeline(
      NativeModuleVault.literal(x.class, "L7jgOn6exe6mHupxHAFSs5HmOLcid/d9A6xm/VxjsNpL"),
      new BlendFunction(SourceFactor.ONE, DestFactor.ONE),
      NativeModuleVault.literal(x.class, "XSu/+MYRX2OqghQIyOz+L3nJv/UBTlmgoL+OiknJQsyL")
   );
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static final Matrix4f clipToWorld = new Matrix4f();
   private static final Matrix4f worldToCar = new Matrix4f();
   private static final Matrix4f view = new Matrix4f();
   private static final Matrix4f projection = new Matrix4f();
   private static boolean matrices;

   private static RenderPipeline pipeline(String var0, BlendFunction var1, String var2) {
      Builder var3 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/garage_decal_" + var0))
         .withVertexShader(qo.id("core/garage_composite"))
         .withFragmentShader(qo.id("core/garage_decal"))
         .withShaderDefine(var2)
         .withUniform("GarageDecal", class_10789.field_60031)
         .withSampler("SceneDepth")
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withDepthWrite(false)
         .withCull(false)
         .withBlend(var1)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var2.equals("SHADOW")) {
         var3.withSampler("GroundMap");
      }

      return var3.build();
   }

   private x() {
   }

   static void frame(Matrix4f var0, Matrix4f var1) {
      view.set(var0);
      projection.set(var1);
      matrices = true;
   }

   static Matrix4f view() {
      return view;
   }

   static Matrix4f projection() {
      return projection;
   }

   static void render(WorldRenderContext var0, class_310 var1, float var2, t.r var3, o.s var4, class_243 var5, class_243 var6, o.p var7) {
      if (matrices) {
         GpuDevice var8 = RenderSystem.getDevice();
         if (var8.precompilePipeline(SHADOW).isValid() && var8.precompilePipeline(LIGHT).isValid()) {
            class_276 var9 = var1.method_1522();
            if (var9.method_71639() != null && var9.method_71640() != null) {
               if (uniforms == null) {
                  uniforms = var8.createBuffer(() -> "uwu client garage decals", 136, 272L);
                  staging = MemoryUtil.memAlloc(272);
               }

               clipToWorld.set(projection).mul(view).invert();
               float var10 = (float)Math.toRadians(-xk.yaw(var2));
               worldToCar.identity()
                  .rotateY(-var10)
                  .translate((float)(var6.field_1352 - var5.field_1352), (float)(var6.field_1351 - var5.field_1351), (float)(var6.field_1350 - var5.field_1350));
               Vector3f var11 = new Vector3f(var7.sun);
               new Matrix4f().rotateY(-var10).transformDirection(var11);
               Std140Builder var12 = Std140Builder.intoBuffer(staging.clear()).putMat4f(clipToWorld).putMat4f(worldToCar);
               float var13 = var3.bike()
                  ? var3.wheels()[0].halfWidth() + 0.12F
                  : Math.min(var3.halfWidth(), var3.track() / 2.0F + var3.wheels()[0].halfWidth() + 0.03F);
               float var14 = (var3.hi().z - var3.lo().z) / 2.0F * (var3.bike() ? 0.9F : 0.97F);
               float var15 = (var3.hi().z + var3.lo().z) / 2.0F;
               float var16 = Math.clamp(var7.time / 0.62F, 0.0F, 1.0F);
               var16 *= var16;
               float var17 = Math.min(1.0F, 0.35F + 0.65F * var7.skyLevel) * (0.5F + 0.5F * var7.sunStrength) * var16;
               var12.putVec4(var13, var14, var15, var17);
               var12.putVec4(var11.x, var11.y, var11.z, var7.sunStrength * (1.0F - 0.7F * var7.rain) * var7.skyLevel * var7.skyLevel * var16);
               float[] var18 = var4.asset.groundLo;
               float[] var19 = var4.asset.groundHi;
               var12.putVec4(var18[0], var18[1], 1.0F / (var19[0] - var18[0]), 1.0F / (var19[1] - var18[1]));
               int var20 = Math.min(2, var3.headlights().size());

               for (int var21 = 0; var21 < 2; var21++) {
                  if (var21 < var20) {
                     t.z var22 = var3.headlights().get(var21);
                     var12.putVec4(var22.position().x, var22.position().y, var22.position().z, var7.head);
                     var12.putVec4(var22.direction().x, var22.direction().y, var22.direction().z, var7.drl * 0.0F);
                  } else {
                     var12.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                     var12.putVec4(0.0F, 0.0F, 1.0F, 0.0F);
                  }
               }

               var12.putVec4(var3.hi().z, var3.lo().z, var7.tail, var7.brake);
               var12.putVec4(var7.reverse, var3.height(), 0.0F, 0.0F);
               CommandEncoder var28 = var8.createCommandEncoder();
               var28.writeToBuffer(uniforms.slice(), var12.get());
               RenderPass var29 = var28.createRenderPass(() -> "uwu client garage ground", var9.method_71639(), OptionalInt.empty());

               try {
                  var29.setPipeline(SHADOW);
                  var29.setUniform("GarageDecal", uniforms);
                  var29.bindTexture("GroundMap", var4.groundView(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                  var29.bindTexture("SceneDepth", var9.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                  var29.draw(0, 3);
                  if (var7.head > 0.01F || var7.brake > 0.01F || var7.reverse > 0.01F || var7.tail > 0.01F) {
                     var29.setPipeline(LIGHT);
                     var29.setUniform("GarageDecal", uniforms);
                     var29.bindTexture("SceneDepth", var9.method_71640(), RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     var29.draw(0, 3);
                  }
               } catch (Throwable var26) {
                  if (var29 != null) {
                     try {
                        var29.close();
                     } catch (Throwable var25) {
                        var26.addSuppressed(var25);
                     }
                  }

                  throw var26;
               }

               if (var29 != null) {
                  var29.close();
               }
            }
         }
      }
   }

   static void close() {
      if (uniforms != null) {
         uniforms.close();
      }

      if (staging != null) {
         MemoryUtil.memFree(staging);
      }

      uniforms = null;
      staging = null;
      matrices = false;
   }

}
