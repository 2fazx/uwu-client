package dev.uwuclient.oc;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.or.h;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryUtil;

public final class r {
   public static final float HEIGHT = 216.0F;
   private static final float TILE_Y = 44.0F;
   private static final float TILE_H = 146.0F;
   private static final float SCENE_H = 120.0F;
   private static final float GAP = 8.0F;
   private static final int LILAC = -4222985;
   private static final n[] SHAPES = (n[])((n[])EnumValues.values(n.class));
   private static final int DISCS = 12;
   private static final int UBO_SIZE = 544;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/bokeh_preview"))
      .withVertexShader(qo.id("core/bokeh"))
      .withFragmentShader(qo.id("core/bokeh_preview"))
      .withUniform("UwuClientBokehPreview", class_10789.field_60031)
      .withUniform("UwuClientTheme", class_10789.field_60031)
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final class_6367[] TARGETS = new class_6367[SHAPES.length];
   private static final GpuBuffer[] BUFFERS = new GpuBuffer[SHAPES.length];
   private static ByteBuffer staging;
   private static String lastError;
   private static final float[][] LIGHTS = new float[][]{
      {0.14F, 0.7F, 0.105F, 0.85F, 1.0F, 0.8F, 0.5F},
      {0.4F, 0.82F, 0.075F, 0.7F, 0.8F, 0.62F, 1.0F},
      {0.76F, 0.68F, 0.12F, 0.75F, 1.0F, 0.66F, 0.86F},
      {0.9F, 0.3F, 0.085F, 0.65F, 0.95F, 0.9F, 1.0F},
      {0.26F, 0.34F, 0.13F, 0.55F, 0.7F, 0.52F, 1.0F},
      {0.56F, 0.48F, 0.07F, 0.9F, 1.0F, 0.84F, 0.58F},
      {0.07F, 0.18F, 0.06F, 0.65F, 1.0F, 0.7F, 0.9F},
      {0.64F, 0.14F, 0.1F, 0.55F, 0.78F, 0.6F, 1.0F},
      {0.88F, 0.9F, 0.055F, 0.8F, 1.0F, 0.86F, 0.62F},
      {0.36F, 0.1F, 0.05F, 0.85F, 0.96F, 0.92F, 1.0F},
      {0.52F, 0.93F, 0.045F, 0.75F, 1.0F, 0.7F, 0.92F},
      {0.04F, 0.5F, 0.05F, 0.8F, 0.84F, 0.7F, 1.0F}
   };
   private final v module;
   private final z[] hovers = new z[SHAPES.length];
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;

   public r(v var1) {
      this.module = var1;

      for (int var2 = 0; var2 < SHAPES.length; var2++) {
         this.hovers[var2] = z.smooth(0.0F);
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      this.time = this.time + Math.min(var1.dt, 0.1F);
      w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a bokeh", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "City lights far out of focus, as your lens draws them", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = this.tileWidth();
      int var8 = this.module.shape.index();

      for (int var9 = 0; var9 < SHAPES.length; var9++) {
         float var10 = var2 + var9 * (var7 + 8.0F);
         float var11 = var3 + 44.0F;
         boolean var12 = this.interactive && var1.hover(this.hovers[var9], var10, var11, var7, 146.0F, s.a.HAND);
         float var13 = this.hovers[var9].target(var12 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         boolean var14 = var9 == var8;
         var6.roundRect(
            var10, var11, var7, 146.0F, 10.0F, dev.uwuclient.er.v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var14 ? 0.1F : 0.025F) + var13 * 0.04F)
         );
         float var15 = var10 + 3.0F;
         float var16 = var11 + 3.0F;
         float var17 = var7 - 6.0F;
         float var18 = 117.0F;
         var6.pushClip(var15, var16, var17, var18, 8.0F);
         this.scene(var6, var15, var16, var17, var18, var9, Math.max(var14 ? 1.0F : 0.0F, var13 * 0.6F));
         var6.popClip();
         var6.roundRectOutline(
            var10, var11, var7, 146.0F, 10.0F, var14 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var14 ? 0.7F : 0.12F + var13 * 0.2F)
         );
         if (var14) {
            var6.circle(var10 + var7 - 13.0F, var11 + 13.0F, 6.0F, B0.m32(-552595943));
            var6.icon("check", var10 + var7 - 13.0F, var11 + 13.0F, 9.0F, B0.m32(-4222985));
         }

         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            SHAPES[var9].displayName,
            var10 + var7 / 2.0F,
            var11 + 120.0F + 13.0F,
            11.5F,
            var14 ? B0.m32(-4222985) : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var6.circle(var2 + 3.0F, var3 + 216.0F - 12.0F, 2.5F, B0.m32(-4222985));
      var6.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         SHAPES[Math.clamp((long)var8, 0, SHAPES.length - 1)].description,
         var2 + 14.0F,
         var3 + 216.0F - 12.0F,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private float tileWidth() {
      return (this.w - 8.0F * (SHAPES.length - 1)) / SHAPES.length;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         float var4 = this.tileWidth();

         for (int var5 = 0; var5 < SHAPES.length; var5++) {
            float var6 = this.x + var5 * (var4 + 8.0F);
            float var7 = this.y + 44.0F;
            if (var1 >= var6 && var1 < var6 + var4 && var2 >= var7 && var2 < var7 + 146.0F) {
               if (this.module.shape.index() != var5) {
                  this.module.shape.select(var5);
                  B0.m37(h.SELECT);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void scene(w var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      try {
         GpuDevice var8 = RenderSystem.getDevice();
         if (!var8.precompilePipeline(PIPELINE).isValid()) {
            return;
         }

         float var9 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var10 = Math.max(0.5F, var1.pixelScale() * var9);
         int var11 = Math.max(1, Math.round(var4 * var10));
         int var12 = Math.max(1, Math.round(var5 * var10));
         class_6367 var13 = TARGETS[var6];
         if (var13 == null) {
            var13 = new class_6367("uwu client bokeh preview " + SHAPES[var6].displayName, var11, var12, false);
            TARGETS[var6] = var13;
         } else if (var13.field_1482 != var11 || var13.field_1481 != var12) {
            var13.method_1234(var11, var12);
         }

         GpuBuffer var14 = BUFFERS[var6];
         if (var14 == null) {
            var14 = var8.createBuffer(() -> "uwu client bokeh preview", 136, 544L);
            BUFFERS[var6] = var14;
         }

         if (staging == null) {
            staging = MemoryUtil.memAlloc(544);
         }

         CommandEncoder var15 = var8.createCommandEncoder();
         var15.writeToBuffer(var14.slice(), this.uniforms(var11, var12, var6, var7));
         GpuBuffer var16 = B0.m73();
         RenderPass var17 = var15.createRenderPass(() -> "uwu client bokeh preview", var13.method_71639(), OptionalInt.empty());

         try {
            var17.setPipeline(PIPELINE);
            RenderSystem.bindDefaultUniforms(var17);
            var17.setUniform("UwuClientBokehPreview", var14);
            var17.setUniform("UwuClientTheme", var16);
            var17.draw(0, 3);
         } catch (Throwable var21) {
            if (var17 != null) {
               try {
                  var17.close();
               } catch (Throwable var20) {
                  var21.addSuppressed(var20);
               }
            }

            throw var21;
         }

         if (var17 != null) {
            var17.close();
         }

         var1.image(
            var13.method_71639(),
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
      } catch (RuntimeException var22) {
         if (!var22.toString().equals(lastError)) {
            qo.LOGGER.error("uwu client bokeh preview could not render", var22);
         }

         lastError = var22.toString();
      }
   }

   private ByteBuffer uniforms(int var1, int var2, int var3, float var4) {
      float var5 = 0.9F + 0.12F * (float)Math.sin(this.time * 0.7F + var3 * 0.4F);
      Std140Builder var6 = Std140Builder.intoBuffer(staging.clear())
         .putVec4(var1, var2, var3, var4)
         .putVec4(this.module.fringe.floatValue(), this.module.highlights.floatValue(), this.module.swirl.get() ? 1.0F : 0.0F, 12.0F);

      for (int var7 = 0; var7 < 16; var7++) {
         if (var7 < 12) {
            float[] var8 = LIGHTS[var7];
            double var9 = this.time * (0.05 + 0.013 * var7) + var7 * 1.7 + var3 * 0.9;
            float var11 = var8[0] + 0.035F * (float)Math.sin(var9 * 2.1);
            float var12 = var8[1] + 0.03F * (float)Math.cos(var9 * 1.6);
            float var13 = 0.88F + 0.12F * (float)Math.sin(this.time * (0.9 + 0.17 * var7) + var7);
            var6.putVec4(var11, var12, var8[2] * var2 * var5, var8[3] * var13);
         } else {
            var6.putVec4(0.0F, 0.0F, 1.0F, 0.0F);
         }
      }

      for (int var14 = 0; var14 < 16; var14++) {
         if (var14 < 12) {
            float[] var15 = LIGHTS[var14];
            var6.putVec4(var15[4], var15[5], var15[6], 1.0F);
         } else {
            var6.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      return var6.get();
   }
}
