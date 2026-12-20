package dev.uwuclient.oh;

import com.mojang.blaze3d.buffers.GpuBuffer;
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
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_1059;
import net.minecraft.class_10725;
import net.minecraft.class_10789;
import net.minecraft.class_11697;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class k implements AutoCloseable {
   static final VertexFormat FORMAT = VertexFormat.builder()
      .add("Position", VertexFormatElement.POSITION)
      .add("UV0", VertexFormatElement.UV0)
      .add("Color", VertexFormatElement.COLOR)
      .add("Grow", dev.uwuclient.er.p.e.POS_LOCAL)
      .build();
   private static final RenderPipeline SKY = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/home_sky"))
      .withVertexShader(qo.id("core/home_sky"))
      .withFragmentShader(qo.id("core/home_sky"))
      .withUniform("HomeFrame", class_10789.field_60031)
      .withSampler("CelestialSampler")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final RenderPipeline SOLID = block("home_solid", "SOLID", false);
   private static final RenderPipeline WATER = block("home_water", "WATER", true);
   private static final RenderPipeline CLOUDS = block("home_clouds", "CLOUDS", true);
   private static final RenderPipeline PARTICLES = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/home_particles"))
      .withVertexShader(qo.id("core/home_particle"))
      .withFragmentShader(qo.id("core/home_particle"))
      .withUniform("HomeFrame", class_10789.field_60031)
      .withSampler("Sampler0")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(FORMAT, class_5596.field_27382)
      .build();
   private static final RenderPipeline COMPOSITE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/home_composite"))
      .withVertexShader("core/screenquad")
      .withFragmentShader(qo.id("core/home_composite"))
      .withUniform("HomeComposite", class_10789.field_60031)
      .withSampler("SceneSampler")
      .withSampler("BlurSampler")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final int FRAME_BYTES = 368;
   private static final int DRAW_SLOTS = 4;
   static final int SLOT_STATIC = 0;
   static final int SLOT_GROW = 1;
   static final int SLOT_SHRINK = 2;
   static final int SLOT_CLOUDS = 3;
   final k.b terrain = new k.b("terrain");
   final k.b water = new k.b("water");
   k.b forest = new k.b("forest");
   k.b oldForest = new k.b("old forest");
   final k.b clouds = new k.b("clouds");
   final k.b particles = new k.b("particles");
   private class_6367 scene;
   private final dev.uwuclient.er.p.v blur = new dev.uwuclient.er.p.v();
   private GpuBuffer frameUniforms;
   private GpuBuffer drawUniforms;
   private GpuBuffer compositeUniforms;
   private ByteBuffer staging;
   private int drawStride;

   private static RenderPipeline block(String var0, String var1, boolean var2) {
      Builder var3 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/home_block"))
         .withFragmentShader(qo.id("core/home_block"))
         .withShaderDefine(var1)
         .withUniform("HomeFrame", class_10789.field_60031)
         .withUniform("HomeDraw", class_10789.field_60031)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(FORMAT, class_5596.field_27382);
      if (!var1.equals("CLOUDS")) {
         var3.withSampler("Sampler0");
      }

      if (var2) {
         var3.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA).withDepthWrite(false);
      } else {
         var3.withoutBlend().withDepthWrite(true);
      }

      return var3.build();
   }

   void render(k.a var1) {
      class_310 var2 = class_310.method_1551();
      class_276 var3 = var2.method_1522();
      GpuTextureView var4 = var3.method_71639();
      if (var4 != null) {
         GpuDevice var5 = RenderSystem.getDevice();

         for (RenderPipeline var9 : new RenderPipeline[]{SKY, SOLID, WATER, CLOUDS, PARTICLES, COMPOSITE}) {
            if (!var5.precompilePipeline(var9).isValid()) {
               return;
            }
         }

         float var33 = var3.field_1481 <= 1200 ? 2.0F : (var3.field_1481 <= 1600 ? 1.5F : 1.0F);
         int var34 = Math.max(1, Math.round(var3.field_1482 * var33));
         int var35 = Math.max(1, Math.round(var3.field_1481 * var33));
         int var36 = var5.getMaxTextureSize();
         if (var34 > var36 || var35 > var36) {
            var34 = var3.field_1482;
            var35 = var3.field_1481;
         }

         this.ensure(var5, var34, var35);
         CommandEncoder var10 = var5.createCommandEncoder();
         this.writeUniforms(var10, var1, var34, var35);
         class_11697 var11 = var2.method_72703();
         class_1059 var12 = var11.method_73025(class_10725.field_56382);
         class_1059 var13 = var11.method_73025(class_10725.field_56389);
         GpuTextureView var14 = null;

         try {
            var14 = var11.method_73025(class_10725.field_63647).method_71659();
         } catch (RuntimeException var30) {
         }

         Object var15 = var1.sprites != null ? var1.sprites.blockAtlas : null;
         class_12137 var16 = RenderSystem.getSamplerCache()
            .method_75293(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.NEAREST, FilterMode.NEAREST, true);
         class_12137 var17 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         int var18 = Math.max(
            Math.max(this.terrain.quads, this.forest.quads),
            Math.max(this.oldForest.quads, Math.max(this.particles.quads, Math.max(this.water.quads, this.clouds.quads)))
         );
         class_5590 var19 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var20 = var19.method_68274(Math.max(6, var18 * 6));
         class_6367 var21 = this.scene;
         RenderPass var22 = var10.createRenderPass(
            () -> "uwu client home world", var21.method_71639(), OptionalInt.of(-16777216), var21.method_71640(), OptionalDouble.of(1.0)
         );

         try {
            var22.setPipeline(SKY);
            var22.setUniform("HomeFrame", this.frameUniforms);
            var22.bindTexture("CelestialSampler", var14 != null ? var14 : var12.method_71659(), var17);
            var22.draw(0, 3);
            if (var15 != null) {
               var22.setPipeline(SOLID);
               var22.setUniform("HomeFrame", this.frameUniforms);
               var22.bindTexture("Sampler0", var12.method_71659(), var16);
               var22.setIndexBuffer(var20, var19.method_31924());
               this.draw(var22, this.terrain, var15, 0);
               this.draw(var22, this.oldForest, var15, 2);
               this.draw(var22, this.forest, var15, 1);
               if (this.water.drawable(var15)) {
                  var22.setPipeline(WATER);
                  var22.setUniform("HomeFrame", this.frameUniforms);
                  var22.bindTexture("Sampler0", var12.method_71659(), var16);
                  var22.setIndexBuffer(var20, var19.method_31924());
                  this.draw(var22, this.water, var15, 0);
               }
            }

            if (this.clouds.quads > 0 && this.clouds.buffer != null) {
               var22.setPipeline(CLOUDS);
               var22.setUniform("HomeFrame", this.frameUniforms);
               var22.bindTexture("Sampler0", var12.method_71659(), var17);
               var22.setIndexBuffer(var20, var19.method_31924());
               var22.setUniform("HomeDraw", this.drawUniforms.slice(3L * this.drawStride, 16L));
               var22.setVertexBuffer(0, this.clouds.buffer);
               var22.drawIndexed(0, 0, this.clouds.quads * 6, 1);
            }

            if (this.particles.quads > 0 && this.particles.buffer != null) {
               var22.setPipeline(PARTICLES);
               var22.setUniform("HomeFrame", this.frameUniforms);
               var22.bindTexture("Sampler0", var13.method_71659(), var17);
               var22.setIndexBuffer(var20, var19.method_31924());
               var22.setVertexBuffer(0, this.particles.buffer);
               var22.drawIndexed(0, 0, this.particles.quads * 6, 1);
            }
         } catch (Throwable var32) {
            if (var22 != null) {
               try {
                  var22.close();
               } catch (Throwable var29) {
                  var32.addSuppressed(var29);
               }
            }

            throw var32;
         }

         if (var22 != null) {
            var22.close();
         }

         GpuTextureView var37 = var21.method_71639();
         GpuTextureView var23 = var37;
         if (var1.blur > 0.004F) {
            byte var24 = 4;
            var23 = this.blur.run(var37, var24, 0.8F + 2.6F * var1.blur);
         }

         class_12137 var38 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         RenderPass var25 = var10.createRenderPass(() -> "uwu client home composite", var4, OptionalInt.empty());

         try {
            var25.setPipeline(COMPOSITE);
            var25.setUniform("HomeComposite", this.compositeUniforms);
            var25.bindTexture("SceneSampler", var37, var38);
            var25.bindTexture("BlurSampler", var23, var38);
            var25.draw(0, 3);
         } catch (Throwable var31) {
            if (var25 != null) {
               try {
                  var25.close();
               } catch (Throwable var28) {
                  var31.addSuppressed(var28);
               }
            }

            throw var31;
         }

         if (var25 != null) {
            var25.close();
         }
      }
   }

   private void draw(RenderPass var1, k.b var2, Object var3, int var4) {
      if (var2.drawable(var3)) {
         var1.setUniform("HomeDraw", this.drawUniforms.slice((long)var4 * this.drawStride, 16L));
         var1.setVertexBuffer(0, var2.buffer);
         var1.drawIndexed(0, 0, var2.quads * 6, 1);
      }
   }

   private void writeUniforms(CommandEncoder var1, k.a var2, int var3, int var4) {
      r.m var5 = var2.sky;
      float[] var6 = r.direction(var5.sunElevation, var5.sunAzimuth);
      float[] var7 = r.direction(var5.moonElevation, var5.moonAzimuth);
      float[] var8 = var2.sprites != null ? var2.sprites.sun : new float[4];
      float[] var9 = var2.sprites != null ? var2.sprites.moon : new float[4];
      Std140Builder var10 = Std140Builder.intoBuffer(this.staging.clear())
         .putMat4f(var2.viewProj)
         .putMat4f(var2.inverse)
         .putVec4(var2.camX, var2.camY, var2.camZ, var2.time)
         .putVec4(var5.fogStart, var5.fogEnd, 0.0F, var5.night)
         .putVec4(var5.fog[0], var5.fog[1], var5.fog[2], 1.0F)
         .putVec4(var5.light[0], var5.light[1], var5.light[2], var2.sway)
         .putVec4(var5.ambient[0], var5.ambient[1], var5.ambient[2], 0.0F)
         .putVec4(var5.zenith[0], var5.zenith[1], var5.zenith[2], 1.0F)
         .putVec4(var5.horizon[0], var5.horizon[1], var5.horizon[2], 1.0F)
         .putVec4(var5.glow[0], var5.glow[1], var5.glow[2], var5.glowAmount)
         .putVec4(var6[0], var6[1], var6[2], 0.16F)
         .putVec4(var7[0], var7[1], var7[2], 0.11F)
         .putVec4(var8[0], var8[1], var8[2], var8[3])
         .putVec4(var9[0], var9[1], var9[2], var9[3])
         .putVec4(var2.rightX, var2.rightY, var2.rightZ, var2.cloudOffset)
         .putVec4(var2.upX, var2.upY, var2.upZ, var5.stars)
         .putVec4(var5.clouds[0], var5.clouds[1], var5.clouds[2], var5.cloudAlpha);
      var1.writeToBuffer(this.frameUniforms.slice(), var10.get());
      ByteBuffer var11 = this.staging.clear();
      var11.limit(this.drawStride * 4);
      putDraw(var11, 0 * this.drawStride, 1000000.0F, 0.0F, 0.0F);
      putDraw(var11, 1 * this.drawStride, var2.growAge, 1.0F, 0.0F);
      putDraw(var11, 2 * this.drawStride, var2.shrinkAge, -1.0F, var2.shrinkSpan);
      putDraw(var11, 3 * this.drawStride, 0.0F, 0.0F, 0.0F);
      var11.position(0);
      var1.writeToBuffer(this.drawUniforms.slice(0L, this.drawStride * 4L), var11);
      int var12 = B0.m32(-11713178);
      int var13 = B0.m32(-16448758);
      Std140Builder var14 = Std140Builder.intoBuffer(this.staging.clear())
         .putVec4(var2.blur, var2.dim, var2.vignette, var2.saturation)
         .putVec4(var3, var4, 0.0F, 0.0F)
         .putVec4(
            0.3F * dev.uwuclient.er.v.red(var12) / 77.0F, 0.27F * dev.uwuclient.er.v.green(var12) / 69.0F, 0.4F * dev.uwuclient.er.v.blue(var12) / 102.0F, 0.0F
         )
         .putVec4(
            0.018F * dev.uwuclient.er.v.red(var13) / 5.0F,
            0.012F * dev.uwuclient.er.v.green(var13) / 3.0F,
            0.04F * dev.uwuclient.er.v.blue(var13) / 10.0F,
            0.0F
         );
      var1.writeToBuffer(this.compositeUniforms.slice(), var14.get());
   }

   private static void putDraw(ByteBuffer var0, int var1, float var2, float var3, float var4) {
      var0.putFloat(var1, var2).putFloat(var1 + 4, var3).putFloat(var1 + 8, var4).putFloat(var1 + 12, 0.0F);
   }

   private void ensure(GpuDevice var1, int var2, int var3) {
      if (this.scene == null) {
         this.scene = new class_6367("uwu client home world", var2, var3, true);
      } else if (this.scene.field_1482 != var2 || this.scene.field_1481 != var3) {
         this.scene.method_1234(var2, var3);
      }

      if (this.frameUniforms == null) {
         int var4 = Math.max(16, var1.getUniformOffsetAlignment());
         this.drawStride = (16 + var4 - 1) / var4 * var4;
         this.frameUniforms = var1.createBuffer(() -> "uwu client home frame", 136, 368L);
         this.drawUniforms = var1.createBuffer(() -> "uwu client home draws", 136, this.drawStride * 4L);
         this.compositeUniforms = var1.createBuffer(() -> "uwu client home composite", 136, 64L);
         this.staging = MemoryUtil.memAlloc(Math.max(368, this.drawStride * 4));
      }
   }

   @Override
   public void close() {
      this.terrain.close();
      this.water.close();
      this.forest.close();
      this.oldForest.close();
      this.clouds.close();
      this.particles.close();
      this.releaseTarget();
      if (this.frameUniforms != null) {
         this.frameUniforms.close();
         this.drawUniforms.close();
         this.compositeUniforms.close();
         this.frameUniforms = null;
         this.drawUniforms = null;
         this.compositeUniforms = null;
      }

      if (this.staging != null) {
         MemoryUtil.memFree(this.staging);
         this.staging = null;
      }
   }

   GpuTextureView depth() {
      return this.scene != null ? this.scene.method_71640() : null;
   }

   void releaseTarget() {
      if (this.scene != null) {
         this.scene.method_1238();
         this.scene = null;
      }

      this.blur.close();
   }

   static final class a {
      final Matrix4f viewProj = new Matrix4f();
      final Matrix4f inverse = new Matrix4f();
      final Matrix4f projection = new Matrix4f();
      float camX;
      float camY;
      float camZ;
      float rightX;
      float rightY;
      float rightZ;
      float upX;
      float upY;
      float upZ;
      float forwardX;
      float forwardY;
      float forwardZ = -1.0F;
      float time;
      float sway = 1.0F;
      float cloudOffset;
      r.m sky;
      e sprites;
      float growAge = 1000000.0F;
      float shrinkAge = -1.0F;
      float shrinkSpan = 1.0F;
      float blur;
      float dim;
      float vignette;
      float saturation = 1.0F;
   }

   static final class b implements AutoCloseable {
      final String label;
      GpuBuffer buffer;
      int quads;
      Object atlas;

      b(String var1) {
         this.label = var1;
      }

      void upload(ByteBuffer var1, int var2, Object var3) {
         GpuDevice var4 = RenderSystem.getDevice();
         long var5 = var1.remaining();
         if (this.buffer == null || this.buffer.size() < var5) {
            if (this.buffer != null) {
               this.buffer.close();
            }

            long var7 = 65536L;

            while (var7 < var5) {
               var7 <<= 1;
            }

            this.buffer = var4.createBuffer(() -> "uwu client home " + this.label, 40, var7);
         }

         if (var5 > 0L) {
            var4.createCommandEncoder().writeToBuffer(this.buffer.slice(0L, var5), var1);
         }

         this.quads = var2;
         this.atlas = var3;
      }

      boolean drawable(Object var1) {
         return this.buffer != null && this.quads > 0 && this.atlas == var1;
      }

      void clear() {
         this.quads = 0;
      }

      @Override
      public void close() {
         if (this.buffer != null) {
            this.buffer.close();
            this.buffer = null;
         }

         this.quads = 0;
      }
   }
}
