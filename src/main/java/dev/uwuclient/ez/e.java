package dev.uwuclient.ez;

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
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryUtil;

public final class e {
   public static final float HEIGHT = 216.0F;
   private static final float TILE_Y = 44.0F;
   private static final float TILE_H = 146.0F;
   private static final float SCENE_H = 120.0F;
   private static final float GAP = 8.0F;
   private static final int LILAC = -4222985;
   private static final List<k> PALETTES = k.ALL;
   private static final int UBO_SIZE = 80;
   private static final String[] LINES = new String[]{
      "Pearl in the shade, warm cream in the sun, amber when it is low",
      "uwu client's own: lilac in the shade, a creamy blush in the sun",
      "Pure and silvery, a little blue in the shade",
      "Rose and peach, as if the sun never quite got up"
   };
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/mist_preview"))
      .withVertexShader(qo.id("core/mist"))
      .withFragmentShader(qo.id("core/mist_preview"))
      .withUniform("UwuClientMistPreview", class_10789.field_60031)
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final class_6367[] TARGETS = new class_6367[PALETTES.size()];
   private static final GpuBuffer[] BUFFERS = new GpuBuffer[PALETTES.size()];
   private static ByteBuffer staging;
   private static String lastError;
   private final x module;
   private final z[] hovers = new z[PALETTES.size()];
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;

   public e(x var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = z.smooth(0.0F);
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      this.time = this.time + Math.min(var1.dt, 0.1F) * (0.3F + 0.7F * this.module.drift.floatValue());
      w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a colour", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(
         dev.uwuclient.er.o.y.REGULAR, "An autumn morning in each one, in your density, height and sun", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2
      );
      float var7 = this.tileWidth();
      int var8 = this.module.palette.index();

      for (int var9 = 0; var9 < PALETTES.size(); var9++) {
         float var10 = var2 + var9 * (var7 + 8.0F);
         float var11 = var3 + 44.0F;
         boolean var12 = this.interactive && var1.hover(this.hovers[var9], var10, var11, var7, 146.0F, s.a.HAND);
         float var13 = this.hovers[var9].target(var12 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         boolean var14 = var9 == var8;
         var6.roundRect(var10, var11, var7, 146.0F, 10.0F, v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var14 ? 0.1F : 0.025F) + var13 * 0.04F));
         float var15 = var10 + 3.0F;
         float var16 = var11 + 3.0F;
         float var17 = var7 - 6.0F;
         float var18 = 117.0F;
         var6.pushClip(var15, var16, var17, var18, 8.0F);
         this.scene(var6, var15, var16, var17, var18, var9, Math.max(var14 ? 1.0F : 0.0F, var13 * 0.6F));
         var6.popClip();
         var6.roundRectOutline(var10, var11, var7, 146.0F, 10.0F, var14 ? 1.3F : 1.0F, v.withAlpha(B0.m32(-4222985), var14 ? 0.7F : 0.12F + var13 * 0.2F));
         if (var14) {
            var6.circle(var10 + var7 - 13.0F, var11 + 13.0F, 6.0F, B0.m32(-552595943));
            var6.icon("check", var10 + var7 - 13.0F, var11 + 13.0F, 9.0F, B0.m32(-4222985));
         }

         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            PALETTES.get(var9).name,
            var10 + var7 / 2.0F,
            var11 + 120.0F + 13.0F,
            11.5F,
            var14 ? B0.m32(-4222985) : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var6.circle(var2 + 3.0F, var3 + 216.0F - 12.0F, 2.5F, B0.m32(-4222985));
      var6.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         LINES[Math.clamp((long)var8, 0, LINES.length - 1)],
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
      return (this.w - 8.0F * (PALETTES.size() - 1)) / PALETTES.size();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         float var4 = this.tileWidth();

         for (int var5 = 0; var5 < PALETTES.size(); var5++) {
            float var6 = this.x + var5 * (var4 + 8.0F);
            float var7 = this.y + 44.0F;
            if (var1 >= var6 && var1 < var6 + var4 && var2 >= var7 && var2 < var7 + 146.0F) {
               if (this.module.palette.index() != var5) {
                  this.module.palette.select(var5);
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
            var13 = new class_6367("uwu client mist preview " + PALETTES.get(var6).name, var11, var12, false);
            TARGETS[var6] = var13;
         } else if (var13.field_1482 != var11 || var13.field_1481 != var12) {
            var13.method_1234(var11, var12);
         }

         GpuBuffer var14 = BUFFERS[var6];
         if (var14 == null) {
            var14 = var8.createBuffer(() -> "uwu client mist preview", 136, 80L);
            BUFFERS[var6] = var14;
         }

         if (staging == null) {
            staging = MemoryUtil.memAlloc(80);
         }

         CommandEncoder var15 = var8.createCommandEncoder();
         var15.writeToBuffer(var14.slice(), this.uniforms(var11, var12, var6, var7));
         RenderPass var16 = var15.createRenderPass(() -> "uwu client mist preview", var13.method_71639(), OptionalInt.empty());

         try {
            var16.setPipeline(PIPELINE);
            RenderSystem.bindDefaultUniforms(var16);
            var16.setUniform("UwuClientMistPreview", var14);
            var16.draw(0, 3);
         } catch (Throwable var20) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var19) {
                  var20.addSuppressed(var19);
               }
            }

            throw var20;
         }

         if (var16 != null) {
            var16.close();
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
      } catch (RuntimeException var21) {
         if (!var21.toString().equals(lastError)) {
            qo.LOGGER.error("uwu client mist preview could not render", var21);
         }

         lastError = var21.toString();
      }
   }

   private ByteBuffer uniforms(int var1, int var2, int var3, float var4) {
      k var5 = PALETTES.get(var3);
      x var6 = this.module;
      float var7 = (var6.height.floatValue() - 3.0F) / 29.0F;
      Std140Builder var8 = Std140Builder.intoBuffer(staging.clear())
         .putVec4(var1, var2, var3, var4)
         .putVec4(k.channel(var5.shade, 0), k.channel(var5.shade, 1), k.channel(var5.shade, 2), 0.0F)
         .putVec4(k.channel(var5.sun, 0), k.channel(var5.sun, 1), k.channel(var5.sun, 2), 0.0F)
         .putVec4(k.channel(var5.lowSun, 0), k.channel(var5.lowSun, 1), k.channel(var5.lowSun, 2), 0.0F)
         .putVec4((var6.density.floatValue() - 0.1F) / 0.9F, var7, var6.rays.floatValue(), this.time % 3600.0F);
      return var8.get();
   }
}
