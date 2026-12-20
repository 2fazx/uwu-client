package dev.uwuclient.m;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.er.p.e;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5819;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

final class y {
   private static final int MAX = 2400;
   private static final float SOFTNESS = 0.2F;
   private static final float MIN_RADIUS_PX = 0.9F;
   private static final int UBO_SIZE = 48;
   private static final int VERTEX = e.AMBIENCE_VERTEX_SIZE;
   private static final int QUAD = VERTEX * 4;
   private final class_5819 random = class_5819.method_43047();
   int count;
   private double[] x = new double[64];
   private double[] y = new double[64];
   private double[] z = new double[64];
   private float[] vx = new float[64];
   private float[] vy = new float[64];
   private float[] vz = new float[64];
   private float[] age = new float[64];
   private float[] life = new float[64];
   private float[] size = new float[64];
   private float[] hue = new float[64];
   private float[] seed = new float[64];
   private float[] phase = new float[64];
   private float[] rate = new float[64];
   private float[] turn = new float[64];
   private float[] spin = new float[64];
   private float[] qx = new float[64];
   private float[] qy = new float[64];
   private float[] qz = new float[64];
   private float[] qw = new float[64];
   private float[] wx = new float[64];
   private float[] wy = new float[64];
   private float[] wz = new float[64];
   private h[] style = new h[64];
   private long[] order = new long[256];
   private ByteBuffer vertices;
   private int quads;
   private GpuBuffer vertexBuffer;
   private GpuBuffer uniforms;
   private ByteBuffer staging;
   private String lastError;
   private boolean timing;
   private GpuQuery pendingQuery;
   private double timingGpu;
   private int timingFrames;

   void clear() {
      this.count = 0;
   }

   void emit(h var1, double var2, double var4, double var6, float var8, float var9, float var10, float var11) {
      if (this.count < 2400) {
         this.ensure(this.count + 1);
         class_5819 var12 = this.random;
         int var13 = this.count++;
         float var14 = class_3532.method_16439(var12.method_43057(), var1.outMin, var1.outMax) * var11;
         float var15 = class_3532.method_16439(var12.method_43057(), var1.upMin, var1.upMax) * var11;
         this.x[var13] = var2 + var8 * 0.02;
         this.y[var13] = var4 + var9 * 0.02;
         this.z[var13] = var6 + var10 * 0.02;
         this.vx[var13] = var8 * var14 + (var12.method_43057() - 0.5F) * 0.12F;
         this.vy[var13] = var9 * var14 * 0.5F + var15;
         this.vz[var13] = var10 * var14 + (var12.method_43057() - 0.5F) * 0.12F;
         this.age[var13] = 0.0F;
         this.life[var13] = class_3532.method_16439(var12.method_43057(), var1.lifeMin, var1.lifeMax);
         this.size[var13] = class_3532.method_16439(var12.method_43057() * var12.method_43057(), var1.sizeMin, var1.sizeMax);
         float var16 = var12.method_43057();
         this.hue[var13] = var16 < 0.72F ? var12.method_43057() * 0.6F : 0.6F + var12.method_43057() * 0.4F;
         this.seed[var13] = var12.method_43057();
         this.phase[var13] = var12.method_43057() * (float) (Math.PI * 2);
         this.rate[var13] = 1.5F + var12.method_43057() * 2.5F;
         this.turn[var13] = var12.method_43057() * (float) (Math.PI * 2);
         this.spin[var13] = class_3532.method_16439(var12.method_43057(), var1.spinMin, var1.spinMax) * (var12.method_43056() ? 1.0F : -1.0F);
         this.style[var13] = var1;
         if (var1.shape == 2) {
            float var17 = var12.method_43057() * (float) (Math.PI * 2);
            float var18 = (float)Math.acos(2.0F * var12.method_43057() - 1.0F);
            float var19 = var12.method_43057() * (float) (Math.PI * 2);
            float var20 = class_3532.method_15374(var19 * 0.5F);
            this.qx[var13] = class_3532.method_15374(var18) * class_3532.method_15362(var17) * var20;
            this.qy[var13] = class_3532.method_15362(var18) * var20;
            this.qz[var13] = class_3532.method_15374(var18) * class_3532.method_15374(var17) * var20;
            this.qw[var13] = class_3532.method_15362(var19 * 0.5F);
            float var21 = var12.method_43057() * (float) (Math.PI * 2);
            float var22 = (float)Math.acos(2.0F * var12.method_43057() - 1.0F);
            float var23 = this.spin[var13];
            this.wx[var13] = class_3532.method_15374(var22) * class_3532.method_15362(var21) * var23;
            this.wy[var13] = class_3532.method_15362(var22) * var23;
            this.wz[var13] = class_3532.method_15374(var22) * class_3532.method_15374(var21) * var23;
         } else {
            this.qx[var13] = this.qy[var13] = this.qz[var13] = 0.0F;
            this.qw[var13] = 1.0F;
         }
      }
   }

   void update(float var1, float var2) {
      if (!(var1 <= 0.0F)) {
         for (int var3 = 0; var3 < this.count; var3++) {
            this.age[var3] = this.age[var3] + var1;
            if (this.age[var3] >= this.life[var3]) {
               this.remove(var3--);
            } else {
               h var4 = this.style[var3];
               float var5 = (float)Math.exp(-var4.drag * var1);
               float var6 = this.phase[var3] + var2 * this.rate[var3] * 0.6F;
               this.vx[var3] = this.vx[var3] * var5 + class_3532.method_15362(var6) * var4.sway * var1;
               this.vy[var3] = this.vy[var3] * var5 + var4.rise * var1;
               this.vz[var3] = this.vz[var3] * var5 + class_3532.method_15374(var6 * 1.3F + 0.7F) * var4.sway * var1;
               this.x[var3] = this.x[var3] + this.vx[var3] * var1;
               this.y[var3] = this.y[var3] + this.vy[var3] * var1;
               this.z[var3] = this.z[var3] + this.vz[var3] * var1;
               this.turn[var3] = this.turn[var3] + this.spin[var3] * var1;
               if (var4.shape == 2) {
                  this.tumble(var3, var1);
               }
            }
         }
      }
   }

   private void tumble(int var1, float var2) {
      float var3 = this.wx[var1] * var2 * 0.5F;
      float var4 = this.wy[var1] * var2 * 0.5F;
      float var5 = this.wz[var1] * var2 * 0.5F;
      float var6 = this.qx[var1];
      float var7 = this.qy[var1];
      float var8 = this.qz[var1];
      float var9 = this.qw[var1];
      float var10 = var6 + var3 * var9 + var4 * var8 - var5 * var7;
      float var11 = var7 + var4 * var9 + var5 * var6 - var3 * var8;
      float var12 = var8 + var5 * var9 + var3 * var7 - var4 * var6;
      float var13 = var9 - var3 * var6 - var4 * var7 - var5 * var8;
      float var14 = class_3532.method_48119(var10 * var10 + var11 * var11 + var12 * var12 + var13 * var13);
      this.qx[var1] = var10 * var14;
      this.qy[var1] = var11 * var14;
      this.qz[var1] = var12 * var14;
      this.qw[var1] = var13 * var14;
   }

   private void remove(int var1) {
      int var2 = --this.count;
      if (var1 != var2) {
         this.x[var1] = this.x[var2];
         this.y[var1] = this.y[var2];
         this.z[var1] = this.z[var2];
         this.vx[var1] = this.vx[var2];
         this.vy[var1] = this.vy[var2];
         this.vz[var1] = this.vz[var2];
         this.age[var1] = this.age[var2];
         this.life[var1] = this.life[var2];
         this.size[var1] = this.size[var2];
         this.hue[var1] = this.hue[var2];
         this.seed[var1] = this.seed[var2];
         this.phase[var1] = this.phase[var2];
         this.rate[var1] = this.rate[var2];
         this.turn[var1] = this.turn[var2];
         this.spin[var1] = this.spin[var2];
         this.qx[var1] = this.qx[var2];
         this.qy[var1] = this.qy[var2];
         this.qz[var1] = this.qz[var2];
         this.qw[var1] = this.qw[var2];
         this.wx[var1] = this.wx[var2];
         this.wy[var1] = this.wy[var2];
         this.wz[var1] = this.wz[var2];
         this.style[var1] = this.style[var2];
      }
   }

   private void ensure(int var1) {
      if (var1 > this.x.length) {
         int var2 = Math.min(2400, Math.max(var1, this.x.length * 2));
         this.x = Arrays.copyOf(this.x, var2);
         this.y = Arrays.copyOf(this.y, var2);
         this.z = Arrays.copyOf(this.z, var2);
         this.vx = Arrays.copyOf(this.vx, var2);
         this.vy = Arrays.copyOf(this.vy, var2);
         this.vz = Arrays.copyOf(this.vz, var2);
         this.age = Arrays.copyOf(this.age, var2);
         this.life = Arrays.copyOf(this.life, var2);
         this.size = Arrays.copyOf(this.size, var2);
         this.hue = Arrays.copyOf(this.hue, var2);
         this.seed = Arrays.copyOf(this.seed, var2);
         this.phase = Arrays.copyOf(this.phase, var2);
         this.rate = Arrays.copyOf(this.rate, var2);
         this.turn = Arrays.copyOf(this.turn, var2);
         this.spin = Arrays.copyOf(this.spin, var2);
         this.qx = Arrays.copyOf(this.qx, var2);
         this.qy = Arrays.copyOf(this.qy, var2);
         this.qz = Arrays.copyOf(this.qz, var2);
         this.qw = Arrays.copyOf(this.qw, var2);
         this.wx = Arrays.copyOf(this.wx, var2);
         this.wy = Arrays.copyOf(this.wy, var2);
         this.wz = Arrays.copyOf(this.wz, var2);
         this.style = Arrays.copyOf(this.style, var2);
      }
   }

   void addPass(class_9909 var1, class_9960 var2, GpuBufferSlice var3, float[] var4, float var5, float var6) {
      class_4184 var7 = class_310.method_1551().field_1773.method_19418();
      this.quads = this.count > 0 ? this.build(var7, var4, var6) : 0;
      if (this.quads != 0 && RenderSystem.getDevice().precompilePipeline(dev.uwuclient.er.p.x.AMBIENCE).isValid()) {
         class_9916 var8 = var1.method_61911("uwuclient_afterglow");
         class_9925 var9;
         if (var2.field_53094 != null) {
            var2.field_53094 = var8.method_61933(var2.field_53094);
            var8.method_61928(var2.field_53091);
            var9 = var2.field_53094;
         } else {
            var2.field_53091 = var8.method_61933(var2.field_53091);
            var9 = var2.field_53091;
         }

         class_9925 var10 = var2.field_53091;
         int var11 = this.quads;
         var8.method_61929(() -> {
            RenderSystem.setShaderFog(var3);
            this.draw((class_276)var9.get(), (class_276)var10.get(), var11, var5);
         });
      }
   }

   private int build(class_4184 var1, float[] var2, float var3) {
      class_243 var4 = var1.method_71156();
      Vector3fc var5 = var1.method_19335();
      float var6 = var5.x();
      float var7 = var5.y();
      float var8 = var5.z();
      if (this.order.length < this.count) {
         this.order = new long[Math.max(this.count, this.order.length * 2)];
      }

      int var9 = 0;

      for (int var10 = 0; var10 < this.count; var10++) {
         float var11 = (float)(this.x[var10] - var4.field_1352);
         float var12 = (float)(this.y[var10] - var4.field_1351);
         float var13 = (float)(this.z[var10] - var4.field_1350);
         float var14 = var11 * var6 + var12 * var7 + var13 * var8;
         if (!(var14 < (float)Math.sqrt(var11 * var11 + var12 * var12 + var13 * var13) * 0.17F - 0.6F)) {
            this.order[var9++] = (long)Float.floatToRawIntBits(Math.max(var14, 0.0F)) << 32 | var10;
         }
      }

      if (var9 == 0) {
         return 0;
      } else {
         Arrays.sort(this.order, 0, var9);
         this.ensureVertices(var9);
         long var15 = MemoryUtil.memAddress(this.vertices);

         for (int var16 = 0; var16 < var9; var16++) {
            this.write(var15 + (long)var16 * QUAD, (int)this.order[var9 - 1 - var16], var4, var2, var3);
         }

         this.vertices.clear().limit(var9 * QUAD);
         return var9;
      }
   }

   private void write(long var1, int var3, class_243 var4, float[] var5, float var6) {
      h var7 = this.style[var3];
      float var8 = this.age[var3] / this.life[var3];
      float var9 = dev.uwuclient.m.x.smoothstep(0.0F, 0.07F, this.age[var3]) * (1.0F - dev.uwuclient.m.x.smoothstep(0.35F, 1.0F, var8));
      float var10 = this.hue[var3];
      int var11 = var10 < 0.6F ? 0 : 3;
      float var12 = var10 < 0.6F ? var10 / 0.6F : (var10 - 0.6F) / 0.4F;
      float var13 = var5[var11] + (var5[var11 + 3] - var5[var11]) * var12;
      float var14 = var5[var11 + 1] + (var5[var11 + 4] - var5[var11 + 1]) * var12;
      float var15 = var5[var11 + 2] + (var5[var11 + 5] - var5[var11 + 2]) * var12;
      float var16 = var7.whiteness + (1.0F - var7.whiteness) * 0.3F * (1.0F - dev.uwuclient.m.x.smoothstep(0.0F, 0.3F, this.age[var3]));
      float var17 = var13 + (1.0F - var13) * var16;
      float var18 = var14 + (1.0F - var14) * var16;
      float var19 = var15 + (1.0F - var15) * var16;
      float var20 = this.phase[var3] + var6 * this.rate[var3];
      float var21 = 1.0F;
      float var22 = 0.0F;
      switch (var7.shape) {
         case 0:
            var21 = 1.0F - 0.3F * (0.5F + 0.5F * class_3532.method_15374(var20));
            break;
         case 1:
            var21 = 0.75F;
            var22 = 1.3F * (float)Math.pow(0.5F + 0.5F * class_3532.method_15374(var20 * 1.6F), 10.0);
            break;
         case 2:
            var22 = 0.58F + 0.16F * this.seed[var3];
      }

      float var23 = this.size[var3] * (1.0F - 0.35F * var8);
      boolean var24 = var7.shape == 2;
      MemoryUtil.memPutFloat(var1, (float)(this.x[var3] - var4.field_1352));
      MemoryUtil.memPutFloat(var1 + 4L, (float)(this.y[var3] - var4.field_1351));
      MemoryUtil.memPutFloat(var1 + 8L, (float)(this.z[var3] - var4.field_1350));
      MemoryUtil.memPutFloat(var1 + 12L, var23);
      MemoryUtil.memPutFloat(var1 + 16L, var7.shape);
      MemoryUtil.memPutFloat(var1 + 20L, this.turn[var3]);
      MemoryUtil.memPutFloat(var1 + 24L, this.seed[var3]);
      MemoryUtil.memPutFloat(var1 + 28L, var22);
      MemoryUtil.memPutFloat(var1 + 32L, var24 ? this.qx[var3] : 0.0F);
      MemoryUtil.memPutFloat(var1 + 36L, var24 ? this.qy[var3] : 0.0F);
      MemoryUtil.memPutFloat(var1 + 40L, var24 ? this.qz[var3] : 0.0F);
      MemoryUtil.memPutFloat(var1 + 44L, var24 ? this.qw[var3] : 1.0F);
      putColor(var1 + 48L, var17, var18, var19, var9 * var7.opacity * Math.min(var21, 1.0F));
      putColor(var1 + 52L, var13, var14, var15, var9 * var7.glow * var21);
      MemoryUtil.memCopy(var1, var1 + VERTEX, VERTEX);
      MemoryUtil.memCopy(var1, var1 + VERTEX * 2L, VERTEX);
      MemoryUtil.memCopy(var1, var1 + VERTEX * 3L, VERTEX);
   }

   private static void putColor(long var0, float var2, float var3, float var4, float var5) {
      MemoryUtil.memPutByte(var0, (byte)channel(var2));
      MemoryUtil.memPutByte(var0 + 1L, (byte)channel(var3));
      MemoryUtil.memPutByte(var0 + 2L, (byte)channel(var4));
      MemoryUtil.memPutByte(var0 + 3L, (byte)channel(var5));
   }

   private static int channel(float var0) {
      return Math.round(Math.clamp(var0, 0.0F, 1.0F) * 255.0F);
   }

   private void ensureVertices(int var1) {
      int var2 = var1 * QUAD;
      if (this.vertices == null || this.vertices.capacity() < var2) {
         int var3 = Math.max(var2, this.vertices == null ? 64 * QUAD : this.vertices.capacity() * 2);
         this.vertices = this.vertices == null ? MemoryUtil.memAlloc(var3) : MemoryUtil.memRealloc(this.vertices, var3);
      }
   }

   private void draw(class_276 var1, class_276 var2, int var3, float var4) {
      try {
         GpuTextureView var5 = var1.method_71639();
         GpuTextureView var26 = var2.method_71640();
         if (var5 == null || var26 == null) {
            return;
         }

         GpuDevice var7 = RenderSystem.getDevice();
         CommandEncoder var8 = var7.createCommandEncoder();
         this.ensureBuffers(var7, var3 * QUAD);
         var8.writeToBuffer(this.vertexBuffer.slice(0L, (long)var3 * QUAD), this.vertices);
         Std140Builder var9 = Std140Builder.intoBuffer(this.staging.clear())
            .putVec4(0.05F, class_310.method_1551().field_1773.method_32796(), 0.2F, 0.0F)
            .putVec4(var5.getWidth(0), var5.getHeight(0), 0.9F, 0.0F)
            .putVec4(0.85F * var4, 0.4F, 0.6F, 0.0F);
         var8.writeToBuffer(this.uniforms.slice(), var9.get());
         GpuBufferSlice var10 = RenderSystem.getDynamicUniforms()
            .method_71106(RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
         class_5590 var11 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var12 = var11.method_68274(var3 * 6);
         GpuQuery var13 = this.timing ? this.beginTiming(var8) : null;

         try {
            RenderPass var14 = var8.createRenderPass(() -> "uwu client afterglow", var5, OptionalInt.empty());

            try {
               var14.setPipeline(dev.uwuclient.er.p.x.AMBIENCE);
               RenderSystem.bindDefaultUniforms(var14);
               var14.setUniform("DynamicTransforms", var10);
               var14.setUniform("UwuClientAmbience", this.uniforms);
               var14.bindTexture("DepthSampler", var26, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var14.setVertexBuffer(0, this.vertexBuffer);
               var14.setIndexBuffer(var12, var11.method_31924());
               var14.drawIndexed(0, 0, var3 * 6, 1);
            } catch (Throwable var23) {
               if (var14 != null) {
                  try {
                     var14.close();
                  } catch (Throwable var22) {
                     var23.addSuppressed(var22);
                  }
               }

               throw var23;
            }

            if (var14 != null) {
               var14.close();
            }
         } finally {
            if (var13 != null) {
               var8.timerQueryEnd(var13);
               this.pendingQuery = var13;
            }
         }
      } catch (Throwable var25) {
         String var6 = var25.toString();
         if (!var6.equals(this.lastError)) {
            this.lastError = var6;
            qo.LOGGER.error("uwu client afterglow failed to draw its light", var25);
         }
      }
   }

   private void ensureBuffers(GpuDevice var1, int var2) {
      if (this.uniforms == null) {
         this.uniforms = var1.createBuffer(() -> "uwu client afterglow uniforms", 136, 48L);
         this.staging = MemoryUtil.memAlloc(48);
      }

      if (this.vertexBuffer == null || this.vertexBuffer.size() < var2) {
         long var3 = 32768L;

         while (var3 < var2) {
            var3 <<= 1;
         }

         if (this.vertexBuffer != null) {
            this.vertexBuffer.close();
         }

         this.vertexBuffer = var1.createBuffer(() -> "uwu client afterglow vertices", 40, var3);
      }
   }

   void setTiming(boolean var1) {
      this.timing = var1;
      this.timingGpu = 0.0;
      this.timingFrames = 0;
   }

   private GpuQuery beginTiming(CommandEncoder var1) {
      if (this.pendingQuery != null) {
         OptionalLong var2 = this.pendingQuery.getValue();
         if (var2.isEmpty()) {
            return null;
         }

         this.pendingQuery.close();
         this.pendingQuery = null;
         this.timingGpu = this.timingGpu + var2.getAsLong() / 1000000.0;
         if (++this.timingFrames == 120) {
            qo.LOGGER
               .info(
                  "uwu client afterglow: {} ms GPU per frame for its light ({} motes, {} drawn)",
                  new Object[]{String.format(Locale.ROOT, "%.3f", this.timingGpu / this.timingFrames), this.count, this.quads}
               );
            this.timingGpu = 0.0;
            this.timingFrames = 0;
         }
      }

      return var1.timerQueryBegin();
   }
}
