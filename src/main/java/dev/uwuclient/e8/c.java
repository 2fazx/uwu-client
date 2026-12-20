package dev.uwuclient.e8;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.Map.Entry;
import net.minecraft.class_1044;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class c {
   static final float HEIGHT = 33.0F;
   private static final int PARTS = 7;
   private static final int CAPE = 6;
   private static final int UNIFORM_BYTES = 640;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/skins3d_stage"))
      .withVertexShader(qo.id("core/skins3d_stage"))
      .withFragmentShader(qo.id("core/skins3d_stage"))
      .withUniform("SkinStage", class_10789.field_60031)
      .withSampler("Sampler0")
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();
   private static final int STRIDE = class_290.field_1577.getVertexSize();
   private static final Map<String, c.h> MESHES = new LinkedHashMap<String, c.h>(16, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<String, c.h> var1) {
         if (this.size() > 12) {
            ((c.h)var1.getValue()).close();
            return true;
         } else {
            return false;
         }
      }
   };
   private static c.h capeMesh;
   private static final Matrix4f PROJECTION = new Matrix4f();
   private static final Matrix4f VIEW = new Matrix4f();
   private static final Matrix4f VIEW_PROJECTION = new Matrix4f();
   private static final Matrix4f ROOT = new Matrix4f();
   private static final Matrix4f[] PART = new Matrix4f[7];
   private final String name;
   private class_6367 target;
   private GpuBuffer uniforms;
   private ByteBuffer staging;
   private String lastError;
   private static final float[] CORNERS;

   c(String var1) {
      this.name = var1;
   }

   boolean redraw(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5) {
      if (this.target != null && this.lastError == null && !(var1.alpha() <= 0.004F)) {
         var1.image(
            this.target.method_71639(),
            RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
            true,
            var2,
            var3,
            var4,
            var5,
            0.0F,
            1.0F,
            1.0F,
            0.0F,
            0.0F,
            -1
         );
         return true;
      } else {
         return false;
      }
   }

   boolean draw(
      dev.uwuclient.er.w var1,
      class_2960 var2,
      boolean var3,
      class_2960 var4,
      boolean var5,
      c.l var6,
      c.y var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      if (!(var11 <= 1.0F) && !(var12 <= 1.0F) && !(var13 <= 0.0F) && !(var1.alpha() <= 0.004F)) {
         GpuTextureView var15 = view(var2);
         r.c var16 = var15 == null ? null : i.get(var2, var3);
         if (var16 == null) {
            return false;
         } else {
            GpuTextureView var17 = view(var4);

            try {
               GpuDevice var18 = RenderSystem.getDevice();
               if (!var18.precompilePipeline(PIPELINE).isValid()) {
                  return false;
               } else {
                  c.h var19 = mesh(var2, var3, var16);
                  float var20 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
                  float var21 = (float)Math.hypot(var1.transform().m10(), var1.transform().m11());
                  float var22 = Math.min(4096, var18.getMaxTextureSize());
                  float var23 = Math.min(Math.max(0.5F, 2.0F * var1.pixelScale() * Math.max(var20, var21)), Math.min(var22 / var11, var22 / var12));
                  int var24 = Math.max(1, Math.round(var11 * var23));
                  int var25 = Math.max(1, Math.round(var12 * var23));
                  this.ensure(var18, var24, var25);
                  pose(var6, var3, var16);
                  camera(var11, var12, var13, var14, var7);
                  CommandEncoder var26 = var18.createCommandEncoder();
                  Std140Builder var27 = Std140Builder.intoBuffer(this.staging.clear()).putMat4f(VIEW_PROJECTION).putMat4f(VIEW);

                  for (int var28 = 0; var28 < 7; var28++) {
                     var27.putMat4f(PART[var28]);
                  }

                  float var38 = r.THICKNESS[0] * var8;
                  float var29 = r.THICKNESS[1] * var8;
                  var27.putVec4(var38, var29, var29, var29).putVec4(var29, var29, 0.0F, 0.0F);
                  var27.putVec4((var7.rim >> 16 & 0xFF) / 255.0F, (var7.rim >> 8 & 0xFF) / 255.0F, (var7.rim & 0xFF) / 255.0F, var7.rimStrength);
                  var27.putVec4(var6.time, var7.hover, 0.0F, 0.0F);
                  var26.writeToBuffer(this.uniforms.slice(), var27.get());
                  class_5590 var30 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
                  class_12137 var31 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
                  RenderPass var32 = var26.createRenderPass(
                     () -> "uwu client 3D skin " + this.name, this.target.method_71639(), OptionalInt.of(0), this.target.method_71640(), OptionalDouble.of(1.0)
                  );

                  try {
                     var32.setPipeline(PIPELINE);
                     var32.setUniform("SkinStage", this.uniforms);
                     var32.bindTexture("Sampler0", var15, var31);
                     var32.setVertexBuffer(0, var19.buffer);
                     var32.setIndexBuffer(var30.method_68274(var19.quads * 6), var30.method_31924());
                     var32.drawIndexed(0, 0, var19.quads * 6, 1);
                     if (var17 != null) {
                        c.h var33 = capeMesh();
                        var32.bindTexture("Sampler0", var17, var5 ? dev.uwuclient.s.v.sampler() : var31);
                        var32.setVertexBuffer(0, var33.buffer);
                        var32.setIndexBuffer(var30.method_68274(var33.quads * 6), var30.method_31924());
                        var32.drawIndexed(0, 0, var33.quads * 6, 1);
                     }
                  } catch (Throwable var36) {
                     if (var32 != null) {
                        try {
                           var32.close();
                        } catch (Throwable var35) {
                           var36.addSuppressed(var35);
                        }
                     }

                     throw var36;
                  }

                  if (var32 != null) {
                     var32.close();
                  }

                  var1.image(
                     this.target.method_71639(),
                     RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                     true,
                     var9,
                     var10,
                     var11,
                     var12,
                     0.0F,
                     1.0F,
                     1.0F,
                     0.0F,
                     0.0F,
                     -1
                  );
                  this.lastError = null;
                  return true;
               }
            } catch (RuntimeException var37) {
               if (!var37.toString().equals(this.lastError)) {
                  qo.LOGGER.error("uwu client 3D skin preview could not render", var37);
               }

               this.lastError = var37.toString();
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void ensure(GpuDevice var1, int var2, int var3) {
      if (this.target == null) {
         this.target = new class_6367("uwu client 3D skin " + this.name, var2, var3, true);
      } else if (this.target.field_1482 != var2 || this.target.field_1481 != var3) {
         this.target.method_1234(var2, var3);
      }

      if (this.uniforms == null) {
         this.uniforms = var1.createBuffer(() -> "uwu client 3D skin " + this.name + " pose", 136, 640L);
         this.staging = MemoryUtil.memAlloc(640);
      }
   }

   private static void pose(c.l var0, boolean var1, r.c var2) {
      boolean var3 = var2.fullModel;
      ROOT.identity().translate(0.0F, 24.0F + var0.lift, 0.0F).rotateY(var0.yaw).scale(1.0F, -1.0F, -1.0F);
      float var4 = var0.time * 20.0F;
      float var5 = (float)Math.cos(var4 * 0.09F) * 0.05F + 0.05F;
      float var6 = (float)Math.sin(var4 * 0.067F) * 0.05F;
      float var7 = smooth(var0.wave);
      float var8 = 2.55F + 0.32F * (float)Math.sin(var0.time * 9.5F);
      float var9 = (4.0F * var0.bodyWidth + 1.0F) / 5.0F;
      float[] var10 = var2.pivots[0];
      part(0, var10[0], var10[1], var10[2], var2.rigidHead ? 0.0F : var0.headPitch, var2.rigidHead ? 0.0F : var0.headYaw, 0.0F);
      PART[0].scale(var0.headWidth, var0.headHeight, var0.headDepth);
      part(1, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      PART[1].scale(var0.bodyWidth, 1.0F, var0.bodyDepth);
      part(2, -5.0F * var9, 2.0F, 0.0F, lerp(var6, -0.25F, var7), 0.0F, lerp(var5, var8, var7));
      part(3, 5.0F * var9, 2.0F, 0.0F, -var6, 0.0F, -var5);
      part(4, -1.9F * var0.bodyWidth, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      PART[4].scale(var0.legWidth, 1.0F, var0.legDepth);
      part(5, 1.9F * var0.bodyWidth, 12.0F, 0.0F, 0.0F, 0.0F, 0.0F);
      PART[5].scale(var0.legWidth, 1.0F, var0.legDepth);
      if (var3) {
         float[][] var11 = var2.pivots;
         part(2, var11[2][0], var11[2][1], var11[2][2], lerp(var6, -0.25F, var7), 0.0F, lerp(var5, var8, var7));
         part(3, var11[3][0], var11[3][1], var11[3][2], -var6, 0.0F, -var5);
         part(4, var11[4][0], var11[4][1], var11[4][2], 0.0F, 0.0F, 0.0F);
         PART[4].scale(var0.legWidth, 1.0F, var0.legDepth);
         part(5, var11[5][0], var11[5][1], var11[5][2], 0.0F, 0.0F, 0.0F);
         PART[5].scale(var0.legWidth, 1.0F, var0.legDepth);
      }

      PART[6]
         .set(ROOT)
         .scale(var0.bodyWidth, 1.0F, var0.bodyDepth)
         .translate(0.0F, 0.0F, 2.0F)
         .rotateX((float)Math.toRadians(var0.capeLean))
         .rotateY((float) Math.PI);
   }

   private static void part(int var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      PART[var0].set(ROOT).translate(var1, var2, var3).rotateZYX(var6, var5, var4);
   }

   private static void camera(float var0, float var1, float var2, float var3, c.y var4) {
      float var5 = (float)Math.toRadians(var4.fov);
      float var6 = var1 / var2;
      float var7 = var6 / (2.0F * (float)Math.tan(var5 / 2.0F));
      float var8 = (var1 / 2.0F - var3) / var2;
      float var9 = (float)Math.toRadians(var4.elevation);
      PROJECTION.setPerspective(var5, var0 / var1, Math.max(1.0F, var7 - 60.0F), var7 + 60.0F);
      VIEW.setLookAt(0.0F, var8 + var7 * (float)Math.sin(var9), var7 * (float)Math.cos(var9), 0.0F, var8, 0.0F, 0.0F, 1.0F, 0.0F);
      PROJECTION.mul(VIEW, VIEW_PROJECTION);
   }

   private static c.h mesh(class_2960 var0, boolean var1, r.c var2) {
      String var3 = var0 + (var1 ? "#slim" : "#wide") + "@" + System.identityHashCode(var2);
      c.h var4 = MESHES.get(var3);
      if (var4 == null) {
         var4 = build(var2, var1, var3);
         MESHES.put(var3, var4);
      }

      return var4;
   }

   private static c.h build(r.c var0, boolean var1, String var2) {
      int var3 = (var0.fullModel ? 0 : 36) + var0.quads();
      ByteBuffer var4 = MemoryUtil.memAlloc(var3 * 4 * STRIDE);

      c.h var25;
      try {
         for (int var5 = 0; var5 < 6 && !var0.fullModel; var5++) {
            int[] var6 = r.box(var5, var1);
            int[] var7 = r.BASE_TEX[var5];
            box(var4, var5, var6[0], var6[1], var6[2], var6[3], var6[4], var6[5], var7[0], var7[1], 64.0F, 64.0F);
         }

         for (r.p var8 : var0.layers) {
            for (int var9 = 0; var9 < var8.quads; var9++) {
               int[] var10 = r.NORMALS[var8.normal(var9)];
               float var11 = var8.texelU(var9);
               float var12 = var8.texelV(var9);

               for (int var13 = 0; var13 < 4; var13++) {
                  int var14 = var8.uvCorner(var9, var13);
                  int var15 = 0;

                  for (int var16 = 2; var16 >= 0; var16--) {
                     float var17 = var8.coordinate(var9, var13, var16, 1.0F);
                     float var18 = var8.coordinate(var9, var13, var16, 0.0F);
                     var15 = var15 * 3 + (var17 < var18 ? 0 : (var17 > var18 ? 2 : 1));
                  }

                  vertex(
                     var4,
                     var8.coordinate(var9, var13, 0, 0.0F),
                     var8.coordinate(var9, var13, 1, 0.0F),
                     var8.coordinate(var9, var13, 2, 0.0F),
                     (var11 + ((var14 & 1) != 0 ? 0.98F : 0.02F)) / 64.0F,
                     (var12 + ((var14 & 2) != 0 ? 0.98F : 0.02F)) / 64.0F,
                     Math.round(r.SHADE[var8.shade(var9, var13)] * 255.0F),
                     var8.part | 8,
                     var15,
                     var10[0],
                     var10[1],
                     var10[2]
                  );
               }
            }
         }

         var4.flip();
         GpuBuffer var23 = RenderSystem.getDevice().createBuffer(() -> "uwu client 3D skin " + var2, 32, var4);
         var25 = new c.h(var23, var3);
      } finally {
         MemoryUtil.memFree(var4);
      }

      return var25;
   }

   private static c.h capeMesh() {
      if (capeMesh == null) {
         ByteBuffer var0 = MemoryUtil.memAlloc(24 * STRIDE);

         try {
            box(var0, 6, -5.0F, 0.0F, -1.0F, 10.0F, 16.0F, 1.0F, 0, 0, 64.0F, 32.0F);
            var0.flip();
            capeMesh = new c.h(RenderSystem.getDevice().createBuffer(() -> "uwu client 3D skin cape", 32, var0), 6);
         } finally {
            MemoryUtil.memFree(var0);
         }
      }

      return capeMesh;
   }

   private static void box(
      ByteBuffer var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, float var10, float var11
   ) {
      float var12 = var2 + var5;
      float var13 = var3 + var6;
      float var14 = var4 + var7;
      float[] var15 = CORNERS;
      set(var15, 0, var2, var3, var4);
      set(var15, 1, var12, var3, var4);
      set(var15, 2, var12, var13, var4);
      set(var15, 3, var2, var13, var4);
      set(var15, 4, var2, var3, var14);
      set(var15, 5, var12, var3, var14);
      set(var15, 6, var12, var13, var14);
      set(var15, 7, var2, var13, var14);
      float var16 = var8;
      float var17 = var8 + var7;
      float var18 = var8 + var7 + var5;
      float var19 = var8 + var7 + var5 + var5;
      float var20 = var8 + var7 + var5 + var7;
      float var21 = var8 + var7 + var5 + var7 + var5;
      float var22 = var9;
      float var23 = var9 + var7;
      float var24 = var9 + var7 + var6;
      face(var0, var1, 5, 4, 0, 1, var17, var22, var18, var23, 0, -1, 0, var10, var11);
      face(var0, var1, 2, 3, 7, 6, var18, var23, var19, var22, 0, 1, 0, var10, var11);
      face(var0, var1, 0, 4, 7, 3, var16, var23, var17, var24, -1, 0, 0, var10, var11);
      face(var0, var1, 1, 0, 3, 2, var17, var23, var18, var24, 0, 0, -1, var10, var11);
      face(var0, var1, 5, 1, 2, 6, var18, var23, var20, var24, 1, 0, 0, var10, var11);
      face(var0, var1, 4, 5, 6, 7, var20, var23, var21, var24, 0, 0, 1, var10, var11);
   }

   private static void face(
      ByteBuffer var0,
      int var1,
      int var2,
      int var3,
      int var4,
      int var5,
      float var6,
      float var7,
      float var8,
      float var9,
      int var10,
      int var11,
      int var12,
      float var13,
      float var14
   ) {
      corner(var0, var1, var2, var8 / var13, var7 / var14, var10, var11, var12);
      corner(var0, var1, var3, var6 / var13, var7 / var14, var10, var11, var12);
      corner(var0, var1, var4, var6 / var13, var9 / var14, var10, var11, var12);
      corner(var0, var1, var5, var8 / var13, var9 / var14, var10, var11, var12);
   }

   private static void corner(ByteBuffer var0, int var1, int var2, float var3, float var4, int var5, int var6, int var7) {
      vertex(var0, CORNERS[var2 * 3], CORNERS[var2 * 3 + 1], CORNERS[var2 * 3 + 2], var3, var4, 255, var1, 13, var5, var6, var7);
   }

   private static void vertex(
      ByteBuffer var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9, int var10, int var11
   ) {
      var0.putFloat(var1).putFloat(var2).putFloat(var3);
      var0.putFloat(var4).putFloat(var5);
      var0.put((byte)var6).put((byte)var7).put((byte)var8).put((byte)-1);
      var0.put((byte)(var9 * 127)).put((byte)(var10 * 127)).put((byte)(var11 * 127)).put((byte)0);
   }

   private static void set(float[] var0, int var1, float var2, float var3, float var4) {
      var0[var1 * 3] = var2;
      var0[var1 * 3 + 1] = var3;
      var0[var1 * 3 + 2] = var4;
   }

   static GpuTextureView view(class_2960 var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            class_1044 var1 = class_310.method_1551().method_1531().method_4619(var0);
            return var1.method_71659();
         } catch (IllegalStateException var2) {
            return null;
         }
      }
   }

   private static float smooth(float var0) {
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static {
      for (int var0 = 0; var0 < 7; var0++) {
         PART[var0] = new Matrix4f();
      }

      CORNERS = new float[24];
   }

   private static final class h {
      final GpuBuffer buffer;
      final int quads;

      h(GpuBuffer var1, int var2) {
         this.buffer = var1;
         this.quads = var2;
      }

      void close() {
         this.buffer.close();
      }
   }

   static final class l {
      float yaw;
      float headYaw;
      float headPitch;
      float time;
      float wave;
      float lift;
      float capeLean = 8.0F;
      float headWidth = 1.0F;
      float headHeight = 1.0F;
      float headDepth = 1.0F;
      float bodyWidth = 1.0F;
      float bodyDepth = 1.0F;
      float legWidth = 1.0F;
      float legDepth = 1.0F;

      void build(g.u var1) {
         this.headWidth = var1.headWidth();
         this.headHeight = var1.headHeight();
         this.headDepth = var1.headDepth();
         this.bodyWidth = var1.bodyWidth();
         this.bodyDepth = var1.bodyDepth();
         this.legWidth = var1.legWidth();
         this.legDepth = var1.legDepth();
      }
   }

   static final class y {
      int rim = B0.m32(-4222985);
      float rimStrength = 0.5F;
      float hover;
      float fov = 16.0F;
      float elevation = 7.0F;
   }
}
