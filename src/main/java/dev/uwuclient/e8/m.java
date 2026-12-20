package dev.uwuclient.e8;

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
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1011;
import net.minecraft.class_10789;
import net.minecraft.class_12206;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class m {
   private static final int STRIDE = class_290.field_1577.getVertexSize();
   private static final RenderPipeline SOLID = pipeline(false);
   private static final RenderPipeline SHADOW = pipeline(true);
   private static GpuBuffer uniforms;
   private static GpuBuffer strand;
   private static GpuBuffer webUniforms;
   private static ByteBuffer staging;
   private static ByteBuffer strandData;
   private static ByteBuffer webStaging;
   private static final int SEGMENTS = 12;
   private static final float STRAND = 0.022F;
   private static m.z shell;
   private static m.z folded;
   private static int[] palette;
   private static String lastError;

   private m() {
   }

   private static RenderPipeline pipeline(boolean var0) {
      Builder var1 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/spider_mask" + (var0 ? "_shadow" : "")))
         .withVertexShader(qo.id("core/mount"))
         .withFragmentShader(qo.id("core/mount"))
         .withUniform("DynamicTransforms", class_10789.field_60031)
         .withUniform("Projection", class_10789.field_60031)
         .withUniform("Fog", class_10789.field_60031)
         .withUniform("UwuClientMount", class_10789.field_60031)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(!var0)
         .withCull(false)
         .withVertexFormat(class_290.field_1577, class_5596.field_27379);
      if (var0) {
         var1.withShaderDefine("CONTACT_SHADOW").withBlend(BlendFunction.TRANSLUCENT);
      } else {
         var1.withoutBlend();
      }

      return var1.build();
   }

   public static void render(WorldRenderContext var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1687 != null && var1.field_1724 != null) {
         float var2 = var1.method_61966().method_60637(false);
         j.y var3 = j.visual(var2);
         if (var3 != null) {
            class_243 var4 = var0.worldState().field_63082.field_63078;
            j.f var5 = j.web(var2);
            if (!(var3.position().method_1025(var4) > 4096.0) && var1.field_1687.method_22340(class_2338.method_49638(var3.position()))) {
               try {
                  GpuDevice var6 = RenderSystem.getDevice();
                  if (!var6.precompilePipeline(SOLID).isValid()) {
                     return;
                  }

                  m.z var7 = mesh(var3.shell());
                  if (var7 == null) {
                     return;
                  }

                  if (uniforms == null) {
                     uniforms = var6.createBuffer(() -> "Spider mask world material", 136, 112L);
                     staging = MemoryUtil.memAlloc(112);
                  }

                  class_243 var8 = var3.position().method_1020(var4);
                  float var9 = g.SPIDERMAN.height * 0.9375F;
                  Matrix4f var10 = new Matrix4f()
                     .translation((float)var8.field_1352, (float)var8.field_1351 + 0.004F, (float)var8.field_1350)
                     .rotateY(var3.yaw())
                     .rotateX(var3.pitch())
                     .rotateZ(var3.roll())
                     .scale(var9, var9 * var3.squash(), var9);
                  class_2338 var11 = class_2338.method_49638(var3.position().method_1031(0.0, 0.15, 0.0));
                  float var12 = var1.field_1687.method_8314(class_1944.field_9284, var11) / 15.0F;
                  float var13 = var1.field_1687.method_8314(class_1944.field_9282, var11) / 15.0F;
                  float var14 = (Float)var1.field_1773.method_19418().method_75756().method_75689(class_12206.field_64340, var2) * (float) (Math.PI / 180.0);
                  float var15 = var1.field_1687.method_8597().comp_642() ? Math.clamp(class_3532.method_15362(var14) * 3.0F + 0.25F, 0.0F, 1.0F) : 0.0F;
                  Vector3f var16 = new Vector3f(-class_3532.method_15374(var14), Math.max(0.28F, Math.abs(class_3532.method_15362(var14))), 0.35F).normalize();
                  CommandEncoder var17 = var6.createCommandEncoder();
                  var17.writeToBuffer(
                     uniforms.slice(),
                     Std140Builder.intoBuffer(staging.clear())
                        .putMat4f(var10)
                        .putVec4(var16.x, var16.y, var16.z, var15)
                        .putVec4(var12, var13, var1.field_1687.method_8430(var2), 0.0F)
                        .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
                        .get()
                  );
                  GpuBufferSlice var18 = RenderSystem.getDynamicUniforms()
                     .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
                  class_276 var19 = var1.method_1522();
                  if (var19.method_71639() == null || var19.method_71640() == null) {
                     return;
                  }

                  RenderPass var20 = var17.createRenderPass(
                     () -> "Spider-Man cloth mask", var19.method_71639(), OptionalInt.empty(), var19.method_71640(), OptionalDouble.empty()
                  );

                  try {
                     var20.setVertexBuffer(0, var7.vertices);
                     if (var7.shadow > 0 && j.resting()) {
                        var20.setPipeline(SHADOW);
                        RenderSystem.bindDefaultUniforms(var20);
                        var20.setUniform("DynamicTransforms", var18);
                        var20.setUniform("UwuClientMount", uniforms);
                        var20.draw(0, var7.shadow);
                     }

                     var20.setPipeline(SOLID);
                     RenderSystem.bindDefaultUniforms(var20);
                     var20.setUniform("DynamicTransforms", var18);
                     var20.setUniform("UwuClientMount", uniforms);
                     var20.draw(var7.shadow, var7.count - var7.shadow);
                  } catch (Throwable var24) {
                     if (var20 != null) {
                        try {
                           var20.close();
                        } catch (Throwable var23) {
                           var24.addSuppressed(var23);
                        }
                     }

                     throw var24;
                  }

                  if (var20 != null) {
                     var20.close();
                  }

                  if (var5 != null && var5.strength() > 0.0F) {
                     strand(var17, var6, var5, var4, var16, var15, var12, var13, var1, var2, var19);
                  }

                  class_276 var26 = var0.worldRenderer().method_29360();
                  if (var26 != null) {
                     var26.method_29329(var19);
                  }

                  lastError = null;
               } catch (RuntimeException var25) {
                  if (!var25.toString().equals(lastError)) {
                     lastError = var25.toString();
                     qo.LOGGER.error("Could not draw Spider-Man's cloth mask", var25);
                  }
               }
            }
         }
      }
   }

   private static m.z mesh(boolean var0) {
      m.z var1 = var0 ? shell : folded;
      if (var1 != null) {
         return var1;
      } else {
         r.c var2 = i.model(var0 ? g.SPIDER_SHELL_MODEL : g.SPIDER_DROP_MODEL);
         if (var2 == null) {
            return null;
         } else {
            if (palette == null) {
               try (InputStream var3 = class_310.method_1551().method_1478().getResourceOrThrow(qo.id("textures/skins3d/spiderman.png")).method_14482()) {
                  class_1011 var4 = class_1011.method_4309(var3);

                  try {
                     palette = var4.method_61942();
                  } catch (Throwable var26) {
                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var25) {
                           var26.addSuppressed(var25);
                        }
                     }

                     throw var26;
                  }

                  if (var4 != null) {
                     var4.close();
                  }
               } catch (IOException var29) {
                  throw new UncheckedIOException(var29);
               }
            }

            r.p var31 = var2.layers[0];
            int var32 = var0 ? 0 : 6;
            int var5 = var31.quads * 6 + var32;
            ByteBuffer var6 = MemoryUtil.memAlloc(var5 * STRIDE);

            m.z var36;
            try {
               if (var32 > 0) {
                  for (int var10 : new int[]{0, 1, 2, 0, 2, 3}) {
                     float var11 = var10 != 0 && var10 != 3 ? 0.24F : -0.24F;
                     float var12 = var10 < 2 ? -0.32F : 0.32F;
                     vertex(var6, var11, 0.001F, var12, var11 / 0.24F, var12 / 0.32F, 1694498816, 0, 1, 0);
                  }
               }

               for (int var33 = 0; var33 < var31.quads; var33++) {
                  int var35 = palette[var31.texelV(var33) * 64 + var31.texelU(var33)];
                  int[] var37 = r.NORMALS[var31.normal(var33)];

                  for (int var13 : new int[]{0, 1, 2, 0, 2, 3}) {
                     float var14 = var31.coordinate(var33, var13, 0, 0.0F) / 16.0F;
                     float var15 = -(var31.coordinate(var33, var13, 1, 0.0F) + (var0 ? 3.8F : 0.0F)) / 16.0F;
                     float var16 = var31.coordinate(var33, var13, 2, 0.0F) / 16.0F;
                     vertex(var6, var14, var15, var16, 0.0F, 0.015F, var35, var37[0], -var37[1], var37[2]);
                  }
               }

               var6.flip();
               GpuBuffer var34 = RenderSystem.getDevice().createBuffer(() -> "Empty voxel mask " + var0, 32, var6);
               var1 = new m.z(var34, var5, var32);
               if (var0) {
                  shell = var1;
               } else {
                  folded = var1;
               }

               var36 = var1;
            } finally {
               MemoryUtil.memFree(var6);
            }

            return var36;
         }
      }
   }

   private static void vertex(ByteBuffer var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3).putFloat(var4).putFloat(var5);
      var0.put((byte)(var6 >> 16)).put((byte)(var6 >> 8)).put((byte)var6).put((byte)(var6 >>> 24));
      var0.put((byte)(var7 * 127)).put((byte)(var8 * 127)).put((byte)(var9 * 127)).put((byte)0);
   }

   private static void strand(
      CommandEncoder var0,
      GpuDevice var1,
      j.f var2,
      class_243 var3,
      Vector3f var4,
      float var5,
      float var6,
      float var7,
      class_310 var8,
      float var9,
      class_276 var10
   ) {
      byte var11 = 72;
      if (strand == null) {
         strand = var1.createBuffer(() -> "Spider-Man web strand", 40, var11 * STRIDE);
         strandData = MemoryUtil.memAlloc(var11 * STRIDE);
         webUniforms = var1.createBuffer(() -> "Spider-Man web material", 136, 112L);
         webStaging = MemoryUtil.memAlloc(112);
      }

      class_243 var12 = var2.from().method_1020(var3);
      class_243 var13 = var2.to().method_1020(var3);
      class_243 var14 = var13.method_1020(var12);
      double var15 = var14.method_1033();
      if (!(var15 < 0.001)) {
         ByteBuffer var17 = strandData.clear();
         float var18 = 0.022F * (0.5F + 0.5F * var2.strength());

         for (int var19 = 0; var19 < 12; var19++) {
            class_243 var20 = point(var12, var14, var15, var19 / 12.0F);
            class_243 var21 = point(var12, var14, var15, (var19 + 1) / 12.0F);
            class_243 var22 = var21.method_1020(var20).method_1036(var20).method_1029().method_1021(var18);
            if (!Double.isFinite(var22.field_1352) || var22.method_1027() < 1.0E-12) {
               var22 = new class_243(var18, 0.0, 0.0);
            }

            class_243[] var23 = new class_243[]{var20.method_1020(var22), var20.method_1019(var22), var21.method_1019(var22), var21.method_1020(var22)};

            for (int var27 : new int[]{0, 1, 2, 0, 2, 3}) {
               var17.putFloat((float)var23[var27].field_1352)
                  .putFloat((float)var23[var27].field_1351)
                  .putFloat((float)var23[var27].field_1350)
                  .putFloat(0.0F)
                  .putFloat(0.015F);
               var17.put((byte)-12).put((byte)-10).put((byte)-6).put((byte)-1);
               var17.put((byte)0).put((byte)127).put((byte)0).put((byte)0);
            }
         }

         var17.flip();
         var0.writeToBuffer(strand.slice(), var17);
         var0.writeToBuffer(
            webUniforms.slice(),
            Std140Builder.intoBuffer(webStaging.clear())
               .putMat4f(new Matrix4f())
               .putVec4(var4.x, var4.y, var4.z, var5)
               .putVec4(var6, var7, var8.field_1687.method_8430(var9), 0.0F)
               .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
               .get()
         );
         RenderPass var30 = var0.createRenderPass(
            () -> "Spider-Man web", var10.method_71639(), OptionalInt.empty(), var10.method_71640(), OptionalDouble.empty()
         );

         try {
            var30.setVertexBuffer(0, strand);
            var30.setPipeline(SOLID);
            RenderSystem.bindDefaultUniforms(var30);
            var30.setUniform(
               "DynamicTransforms",
               RenderSystem.getDynamicUniforms().method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f())
            );
            var30.setUniform("UwuClientMount", webUniforms);
            var30.draw(0, var11);
         } catch (Throwable var29) {
            if (var30 != null) {
               try {
                  var30.close();
               } catch (Throwable var28) {
                  var29.addSuppressed(var28);
               }
            }

            throw var29;
         }

         if (var30 != null) {
            var30.close();
         }
      }
   }

   private static class_243 point(class_243 var0, class_243 var1, double var2, float var4) {
      double var5 = Math.sin(Math.PI * var4) * Math.min(0.18, var2 * 0.04);
      return var0.method_1019(var1.method_1021(var4)).method_1031(0.0, -var5, 0.0);
   }

   public static void close() {
      if (strand != null) {
         strand.close();
      }

      if (webUniforms != null) {
         webUniforms.close();
      }

      if (strandData != null) {
         MemoryUtil.memFree(strandData);
      }

      if (webStaging != null) {
         MemoryUtil.memFree(webStaging);
      }

      webUniforms = null;
      strand = null;
      webStaging = null;
      strandData = null;
      if (shell != null) {
         shell.vertices.close();
      }

      if (folded != null) {
         folded.vertices.close();
      }

      if (uniforms != null) {
         uniforms.close();
      }

      if (staging != null) {
         MemoryUtil.memFree(staging);
      }

      folded = null;
      shell = null;
      uniforms = null;
      staging = null;
      palette = null;
      lastError = null;
   }

   private record z(GpuBuffer vertices, int count, int shadow) {
   }
}
