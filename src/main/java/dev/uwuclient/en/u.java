package dev.uwuclient.en;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.er.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ok.x;
import dev.uwuclient.opt.EnumValues;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

public final class u implements x.y {
   private static final int STRIDE = class_290.field_1577.getVertexSize();
   private static final int UNIFORM_BYTES = 160;
   private static final int CARD_VERTICES = 40000;
   private static final int[] TRIANGLES = new int[]{0, 1, 2, 0, 2, 3};
   private static final RenderPipeline SURFACE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/wing_studio"))
      .withVertexShader(qo.id("core/wing_studio"))
      .withFragmentShader(qo.id("core/wing_studio"))
      .withUniform("ProfileAvatar", class_10789.field_60031)
      .withSampler("Sampler0")
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(class_290.field_1577, class_5596.field_27379)
      .build();
   private static final RenderPipeline LIGHT = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/wing_studio_glow"))
      .withVertexShader(qo.id("core/wing_studio"))
      .withFragmentShader(qo.id("core/wing_studio_glow"))
      .withUniform("ProfileAvatar", class_10789.field_60031)
      .withSampler("Sampler0")
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(false)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withVertexFormat(class_290.field_1577, class_5596.field_27379)
      .build();
   private static final class_6367[] CARDS = new class_6367[((f[])EnumValues.values(f.class)).length];
   private static GpuBuffer cardBuffer;
   private static GpuBuffer cardUniforms;
   private static ByteBuffer cardVertices;
   private static ByteBuffer cardStaging;
   private static final float[][] FRAMES = new float[((f[])EnumValues.values(f.class)).length][];
   private static String lastError;
   final l mesh = new l();
   private final y palette = new y();
   private final Vector3f root = new Vector3f();
   private final Vector3f p = new Vector3f();
   private final Vector3f n = new Vector3f();
   private final Matrix4f projection = new Matrix4f();
   private final Matrix4f view = new Matrix4f();
   private final Matrix4f viewProj = new Matrix4f();
   private final Matrix4f model = new Matrix4f();
   private int surfaceVertices;
   private int lightVertices;

   public void build(f var1, n var2, n var3, float var4, int var5, float var6, float var7, float var8) {
      this.root.set(1.6F, 2.4F, 2.25F + var7);
      this.mesh.build(var1, var2, var3, this.root, var4, this.palette.of(var1, var5), var6, var8);
   }

   @Override
   public int mesh(ByteBuffer var1, Matrix4f var2) {
      return w.ready() && valid() ? this.write(var1, var2, 40000) : 0;
   }

   @Override
   public void draw(RenderPass var1, int var2) {
      GpuTextureView var3 = w.albedoView();
      GpuTextureView var4 = w.glowView();
      class_12137 var5 = w.sampler();
      if (var3 != null && var4 != null && var5 != null && this.surfaceVertices != 0) {
         var1.setPipeline(SURFACE);
         var1.bindTexture("Sampler0", var3, var5);
         var1.draw(var2, this.surfaceVertices);
         if (this.lightVertices > 0) {
            var1.setPipeline(LIGHT);
            var1.bindTexture("Sampler0", var4, var5);
            var1.draw(var2 + this.surfaceVertices, this.lightVertices);
         }
      }
   }

   public void tip(boolean var1, float[] var2, float[] var3) {
      int var4 = var1 ? 3 : 0;
      System.arraycopy(this.mesh.tips, var4, var2, 0, 3);
      System.arraycopy(this.mesh.shoulders, var4, var3, 0, 3);
   }

   public boolean card(dev.uwuclient.er.w var1, f var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!(var5 < 2.0F) && !(var6 < 2.0F) && !(var1.alpha() <= 0.004F) && w.ready()) {
         try {
            GpuDevice var9 = RenderSystem.getDevice();
            if (!valid()) {
               return false;
            } else {
               float[] var10 = frame(var2);
               float var11 = (var10[0] + var10[2]) / 2.0F;
               float var12 = (var10[1] + var10[3]) / 2.0F;
               float var13 = var5 / var6;
               float var14 = (float)Math.toRadians(20.0);
               float var15 = Math.max((var10[3] - var10[1]) / 2.0F, (var10[2] - var10[0]) / 2.0F / var13) * 1.1F;
               float var16 = var15 / (float)Math.tan(var14 / 2.0F);
               float var17 = (float)Math.toRadians(8.0);
               this.model.identity().rotateY((float) Math.PI).scale(1.0F, -1.0F, -1.0F).translate(-var11, -var12, -2.75F);
               this.projection.setPerspective(var14, var13, Math.max(1.0F, var16 - 80.0F), var16 + 80.0F);
               this.view.setLookAt(0.0F, var16 * (float)Math.sin(var17), var16 * (float)Math.cos(var17), 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F);
               this.projection.mul(this.view, this.viewProj);
               float var18 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
               float var19 = Math.min(2048, var9.getMaxTextureSize());
               float var20 = Math.min(Math.max(0.5F, 2.0F * var1.pixelScale() * var18), Math.min(var19 / var5, var19 / var6));
               int var21 = Math.max(1, Math.round(var5 * var20));
               int var22 = Math.max(1, Math.round(var6 * var20));
               int var23 = var2.ordinal();
               class_6367 var24 = CARDS[var23];
               if (var24 == null) {
                  var24 = new class_6367("uwu client wing card " + var23, var21, var22, true);
                  CARDS[var23] = var24;
               } else if (var24.field_1482 != var21 || var24.field_1481 != var22) {
                  var24.method_1234(var21, var22);
               }

               if (cardBuffer == null) {
                  cardVertices = MemoryUtil.memAlloc(40000 * STRIDE);
                  cardBuffer = var9.createBuffer(() -> "uwu client wing cards", 40, 40000 * STRIDE);
                  cardStaging = MemoryUtil.memAlloc(160);
                  cardUniforms = var9.createBuffer(() -> "uwu client wing card camera", 136, 160L);
               }

               ByteBuffer var25 = cardVertices;
               var25.clear();
               int var26 = this.write(var25, this.model, 40000);
               var25.flip();
               CommandEncoder var27 = var9.createCommandEncoder();
               if (var26 > 0) {
                  var27.writeToBuffer(cardBuffer.slice(0L, var25.remaining()), var25);
               }

               int var28 = B0.m32(-4357889);
               Std140Builder var29 = Std140Builder.intoBuffer(cardStaging.clear())
                  .putMat4f(this.viewProj)
                  .putMat4f(this.view)
                  .putVec4(1000.0F, 3.2F, var8, var7)
                  .putVec4(0.74F * v.red(var28) / 189.0F, 0.5F * v.green(var28) / 128.0F, 1.0F * v.blue(var28) / 255.0F, 0.5F);
               var27.writeToBuffer(cardUniforms.slice(), var29.get());
               RenderPass var30 = var27.createRenderPass(
                  () -> "uwu client wing card", var24.method_71639(), OptionalInt.of(0), var24.method_71640(), OptionalDouble.of(1.0)
               );

               try {
                  if (var26 > 0) {
                     var30.setUniform("ProfileAvatar", cardUniforms);
                     var30.setVertexBuffer(0, cardBuffer);
                     this.draw(var30, 0);
                  }
               } catch (Throwable var34) {
                  if (var30 != null) {
                     try {
                        var30.close();
                     } catch (Throwable var33) {
                        var34.addSuppressed(var33);
                     }
                  }

                  throw var34;
               }

               if (var30 != null) {
                  var30.close();
               }

               var1.image(
                  var24.method_71639(),
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  true,
                  var3,
                  var4,
                  var5,
                  var6,
                  0.0F,
                  1.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  -1
               );
               lastError = null;
               return true;
            }
         } catch (RuntimeException var35) {
            if (!var35.toString().equals(lastError)) {
               qo.LOGGER.error("uwu client wing card could not render", var35);
            }

            lastError = var35.toString();
            return false;
         }
      } else {
         return false;
      }
   }

   static float[] frame(f var0) {
      float[] var1 = FRAMES[var0.ordinal()];
      if (var1 != null) {
         return var1;
      } else {
         t var2 = new t();
         t.u var3 = new t.u();
         var3.restOpen = true;
         var3.kind = var0.kind;
         var3.dt = 0.016666668F;

         for (int var4 = 0; var4 < 240; var4++) {
            var2.update(var3);
         }

         l var13 = new l();
         var13.build(var0, var2.left, var2.right, new Vector3f(1.6F, 2.4F, 2.25F), 1.0F, new y().of(var0, -1), 0.0F, 0.0F);
         float var5 = Float.MAX_VALUE;
         float var6 = Float.MAX_VALUE;
         float var7 = -Float.MAX_VALUE;
         float var8 = -Float.MAX_VALUE;

         for (int var9 = 0; var9 < var13.vertices; var9++) {
            float var10 = var13.pos[var9 * 3];
            float var11 = var13.pos[var9 * 3 + 1];
            if (Float.isFinite(var10) && Float.isFinite(var11)) {
               var5 = Math.min(var5, var10);
               var7 = Math.max(var7, var10);
               var6 = Math.min(var6, var11);
               var8 = Math.max(var8, var11);
            }
         }

         if (var5 > var7) {
            var5 = -32.0F;
            var7 = 32.0F;
            var6 = -16.0F;
            var8 = 12.0F;
         }

         float var14 = var8 - var6;
         var1 = new float[]{var5, var6 - var14 * 0.12F, var7, var8 + var14 * 0.08F};
         FRAMES[var0.ordinal()] = var1;
         return var1;
      }
   }

   private int write(ByteBuffer var1, Matrix4f var2, int var3) {
      l var4 = this.mesh;
      int var5 = var4.quads();
      int var6 = 0;
      int var7 = 0;

      for (int var8 = 0; var8 < var5; var8++) {
         if ((var4.passes[var8] & 1) != 0) {
            var6++;
         }

         if (lit(var4, var8)) {
            var7++;
         }
      }

      if ((var6 + var7) * 6 <= var3 && var1.remaining() >= (var6 + var7) * 6 * STRIDE) {
         for (int var9 = 0; var9 < var5; var9++) {
            if ((var4.passes[var9] & 1) != 0) {
               this.quad(var1, var2, var9, false);
            }
         }

         for (int var10 = 0; var10 < var5; var10++) {
            if (lit(var4, var10)) {
               this.quad(var1, var2, var10, true);
            }
         }

         this.surfaceVertices = var6 * 6;
         this.lightVertices = var7 * 6;
         return this.surfaceVertices + this.lightVertices;
      } else {
         this.surfaceVertices = this.lightVertices = 0;
         return 0;
      }
   }

   private static boolean lit(l var0, int var1) {
      int var2 = var1 * 4;
      return (var0.passes[var1] & 2) != 0 && (var0.light[var2] | var0.light[var2 + 1] | var0.light[var2 + 2] | var0.light[var2 + 3]) >>> 24 > 2;
   }

   private void quad(ByteBuffer var1, Matrix4f var2, int var3, boolean var4) {
      l var5 = this.mesh;

      for (int var9 : TRIANGLES) {
         int var10 = var3 * 4 + var9;
         var2.transformPosition(this.p.set(var5.pos[var10 * 3], var5.pos[var10 * 3 + 1], var5.pos[var10 * 3 + 2]));
         var2.transformDirection(this.n.set(var5.nrm[var10 * 3], var5.nrm[var10 * 3 + 1], var5.nrm[var10 * 3 + 2]));
         float var11 = this.n.length();
         if (var11 > 1.0E-6F) {
            this.n.div(var11);
         }

         int var12 = var4 ? var5.light[var10] : var5.colour[var10] | 0xFF000000;
         var1.putFloat(this.p.x).putFloat(this.p.y).putFloat(this.p.z);
         var1.putFloat(var5.uv[var10 * 2]).putFloat(var5.uv[var10 * 2 + 1]);
         var1.put((byte)(var12 >> 16)).put((byte)(var12 >> 8)).put((byte)var12).put((byte)(var12 >>> 24));
         var1.put((byte)Math.round(this.n.x * 127.0F)).put((byte)Math.round(this.n.y * 127.0F)).put((byte)Math.round(this.n.z * 127.0F)).put((byte)0);
      }
   }

   private static boolean valid() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(SURFACE).isValid() && var0.precompilePipeline(LIGHT).isValid();
   }
}
