package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class r {
   private static final int STRIDE = class_290.field_1577.getVertexSize();
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(r.class, "pQ/yF9gtMEAutXWj0vp7jQ4tSggUmFjJU2S1V0VE0o8sRhVERl2EihPpNEH0XMI/jmGV7A==")))
      .withVertexShader(qo.id(NativeModuleVault.literal(r.class, "a80ebYNHyANTIO6TTqZh9Qxk0q/0xHJlf+NDIXjgYn+V7PY1IEHP8wRJM8NLx+W9")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(r.class, "OmdfGSTNWdkEbUjuiujfnbMsS9MQMDL9H0oZrgLt+oH1wwwrXwkXC+n2QMjzXTFw")))
      .withUniform(NativeModuleVault.literal(r.class, "9RBrOTZcB/Hxr35/PvM3bqd+cPq4DhihAlzPZHOyXJIsTy/iQSm9MCQ/Vrq7"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(r.class, "fl3XuPSu91giM7SYTzJzrgh0NTxStMKw/6Z3dnPvsC/f6Mr312k="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(r.class, "X65eefG0nuqwcYo/LChvYLCSUMQzO81D+n/oaJV1B4kEzSunNUIVCE61"), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(r.class, "fNB+0EoG9k2UxCK6SQCcUhlXJw1EtnM0FnvWlSPdRegG/8CN3FhFgYCE"))
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(class_290.field_1577, class_5596.field_27379)
      .build();
   private static GpuBuffer vertices;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static ByteBuffer uniformStaging;

   private r() {
   }

   public static void draw(
      WorldRenderContext var0, GpuTextureView var1, class_12137 var2, Matrix4f var3, float[] var4, float[] var5, float var6, float var7, float var8
   ) {
      if (var4.length == 12 && var5.length == 8) {
         float[] var9 = new float[18];
         float[] var10 = new float[12];
         int[] var11 = new int[]{0, 1, 2, 0, 2, 3};

         for (int var12 = 0; var12 < 6; var12++) {
            System.arraycopy(var4, var11[var12] * 3, var9, var12 * 3, 3);
            System.arraycopy(var5, var11[var12] * 2, var10, var12 * 2, 2);
         }

         float var14 = new Vector3f(var4[3] - var4[0], var4[4] - var4[1], var4[5] - var4[2]).length();
         float var13 = new Vector3f(var4[9] - var4[0], var4[10] - var4[1], var4[11] - var4[2]).length();
         render(var1, var2, var3, var9, var10, var6, var7, var8, var14 / Math.max(0.001F, var13));
      } else {
         throw new IllegalArgumentException("Surface needs four corners");
      }
   }

   public static void drawTriangles(WorldRenderContext var0, GpuTextureView var1, class_12137 var2, Matrix4f var3, float[] var4, float[] var5, float var6) {
      render(var1, var2, var3, var4, var5, 0.0F, var6, 0.0F, 1.0F);
   }

   private static void render(GpuTextureView var0, class_12137 var1, Matrix4f var2, float[] var3, float[] var4, float var5, float var6, float var7, float var8) {
      if (var0 != null && var3.length != 0) {
         int var9 = var3.length / 3;
         if (var3.length % 9 == 0 && var4.length == var9 * 2) {
            GpuDevice var10 = RenderSystem.getDevice();
            if (!var10.precompilePipeline(PIPELINE).isValid()) {
               throw new IllegalStateException("Porsche surface shader failed");
            } else {
               class_276 var11 = class_310.method_1551().method_1522();
               if (var11.method_71639() != null && var11.method_71640() != null) {
                  ensure(var9 * STRIDE);
                  staging.clear();

                  for (byte var12 = 0; var12 < var9; var12 += 3) {
                     int var13 = var12 * 3;
                     Vector3f var14 = new Vector3f(var3[var13 + 3] - var3[var13], var3[var13 + 4] - var3[var13 + 1], var3[var13 + 5] - var3[var13 + 2])
                        .cross(var3[var13 + 6] - var3[var13], var3[var13 + 7] - var3[var13 + 1], var3[var13 + 8] - var3[var13 + 2]);
                     if (var14.lengthSquared() < 1.0E-14F) {
                        var14.set(0.0F, 0.0F, -1.0F);
                     } else {
                        var14.normalize();
                     }

                     for (int var15 = var12; var15 < var12 + 3; var15++) {
                        staging.putFloat(var3[var15 * 3]).putFloat(var3[var15 * 3 + 1]).putFloat(var3[var15 * 3 + 2]);
                        staging.putFloat(var4[var15 * 2]).putFloat(var4[var15 * 2 + 1]).putInt(-1);
                        staging.put((byte)Math.round(var14.x * 127.0F))
                           .put((byte)Math.round(var14.y * 127.0F))
                           .put((byte)Math.round(var14.z * 127.0F))
                           .put((byte)0);
                     }
                  }

                  staging.flip();
                  CommandEncoder var19 = var10.createCommandEncoder();
                  var19.writeToBuffer(vertices.slice(0L, staging.remaining()), staging);
                  var19.writeToBuffer(uniforms.slice(), Std140Builder.intoBuffer(uniformStaging.clear()).putMat4f(var2).putVec4(var5, var6, var7, var8).get());
                  GpuBufferSlice var20 = RenderSystem.getDynamicUniforms().method_71106(n.modelView(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
                  RenderPass var21 = var19.createRenderPass(
                     () -> "Porsche cabin surface", var11.method_71639(), OptionalInt.empty(), var11.method_71640(), OptionalDouble.empty()
                  );

                  try {
                     var21.setPipeline(PIPELINE);
                     RenderSystem.bindDefaultUniforms(var21);
                     var21.setUniform("DynamicTransforms", var20);
                     var21.setUniform("PorscheSurface", uniforms);
                     var21.bindTexture("SurfaceSampler", var0, var1);
                     var21.setVertexBuffer(0, vertices);
                     var21.draw(0, var9);
                  } catch (Throwable var18) {
                     if (var21 != null) {
                        try {
                           var21.close();
                        } catch (Throwable var17) {
                           var18.addSuppressed(var17);
                        }
                     }

                     throw var18;
                  }

                  if (var21 != null) {
                     var21.close();
                  }
               }
            }
         } else {
            throw new IllegalArgumentException("Invalid surface triangles");
         }
      }
   }

   private static void ensure(int var0) {
      GpuDevice var1 = RenderSystem.getDevice();
      if (uniforms == null) {
         uniforms = var1.createBuffer(() -> "Porsche surface material", 136, 80L);
         uniformStaging = MemoryUtil.memAlloc(80);
      }

      if (staging == null || staging.capacity() < var0) {
         int var2 = Math.max(4096, Integer.highestOneBit(Math.max(1, var0 - 1)) << 1);
         staging = staging == null ? MemoryUtil.memAlloc(var2) : MemoryUtil.memRealloc(staging, var2);
         if (vertices != null) {
            vertices.close();
         }

         vertices = var1.createBuffer(() -> "Porsche surface triangles", 40, var2);
      }
   }

   public static void close() {
      if (vertices != null) {
         vertices.close();
      }

      if (uniforms != null) {
         uniforms.close();
      }

      if (staging != null) {
         MemoryUtil.memFree(staging);
      }

      if (uniformStaging != null) {
         MemoryUtil.memFree(uniformStaging);
      }

      vertices = null;
      uniforms = null;
      staging = null;
      uniformStaging = null;
   }

}
