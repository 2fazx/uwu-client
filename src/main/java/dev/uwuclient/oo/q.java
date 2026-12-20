package dev.uwuclient.oo;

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
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryUtil;

public final class q {
   public static final float HEIGHT = 258.0F;
   private static final float SCENE_Y = 44.0F;
   private static final float SCENE_H = 126.0F;
   private static final float CHIPS_Y = 180.0F;
   private static final float CHIPS_H = 56.0F;
   private static final int LILAC = -4222985;
   private static final String[] NAMES = f.names();
   private static final int UBO_SIZE = 80;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/haze_preview"))
      .withVertexShader(qo.id("core/haze"))
      .withFragmentShader(qo.id("core/haze_preview"))
      .withUniform("UwuClientHazePreview", class_10789.field_60031)
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static class_6367 target;
   private static GpuBuffer buffer;
   private static ByteBuffer staging;
   private static String lastError;
   private final y module;
   private final z[] hovers = new z[NAMES.length];
   private final z[] chosen = new z[NAMES.length];
   private final float[] shown = new float[13];
   private boolean primed;
   private float x;
   private float y;
   private float w;
   private float slot;
   private float time;
   private float drift;
   private int hovered = -1;
   private boolean interactive;

   public q(y var1) {
      this.module = var1;

      for (int var2 = 0; var2 < NAMES.length; var2++) {
         this.hovers[var2] = z.smooth(0.0F);
         this.chosen[var2] = z.snappy(var2 == var1.palette.index() ? 1.0F : 0.0F);
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      this.drift = this.drift + var6 * this.module.drift.floatValue();
      w var7 = var1.canvas;
      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a colour", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var7.text(dev.uwuclient.er.o.y.REGULAR, "A valley in the haze, in your strength, height and glow", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      int var8 = this.module.palette.index();
      int var9 = this.hovered >= 0 ? this.hovered : var8;
      this.ease(f.byName(NAMES[var9], this.module.color.argb()), var6);
      float var10 = var3 + 44.0F;
      var7.roundRect(var2, var10, var4, 126.0F, 10.0F, v.lerp(B0.m32(-15725031), B0.m32(-4222985), 0.06F));
      var7.pushClip(var2 + 3.0F, var10 + 3.0F, var4 - 6.0F, 120.0F, 8.0F);
      this.scene(var7, var2 + 3.0F, var10 + 3.0F, var4 - 6.0F, 120.0F);
      var7.popClip();
      var7.roundRectOutline(var2, var10, var4, 126.0F, 10.0F, 1.0F, v.withAlpha(B0.m32(-4222985), 0.14F));
      this.chips(var1, var7, var3 + 180.0F, var8);
      f var11 = f.byName(NAMES[var9], this.module.color.argb());
      var7.circle(var2 + 3.0F, var3 + 258.0F - 12.0F, 2.5F, B0.m32(-4222985));
      var7.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var11.line,
         var2 + 14.0F,
         var3 + 258.0F - 12.0F,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void chips(s var1, w var2, float var3, int var4) {
      this.slot = this.w / NAMES.length;
      float var5 = Math.min(13.5F, this.slot * 0.3F);
      float var6 = var3 + 4.0F + var5;
      int var7 = -1;

      for (int var8 = 0; var8 < NAMES.length; var8++) {
         float var9 = this.x + this.slot * (var8 + 0.5F);
         boolean var10 = this.interactive && var1.hover(this.hovers[var8], var9 - this.slot / 2.0F, var3, this.slot, 56.0F, s.a.HAND);
         if (var10) {
            var7 = var8;
         }

         float var11 = this.hovers[var8].target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         float var12 = this.chosen[var8].target(var8 == var4 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
         float var13 = 1.6F * var11;
         float var14 = var5 * (1.0F + 0.07F * var11);
         f var15 = f.byName(NAMES[var8], this.module.color.argb());
         if (var8 < f.ALL.size()) {
            orb(var2, var9, var6 - var13, var14, var15, var11, var12);
         } else {
            own(var2, var9, var6 - var13, var14, var15, var11, var12);
         }

         int var16 = v.lerp(v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT_2, var11), dev.uwuclient.e7.w.TEXT, var12);
         var2.textEllipsized(
            var12 > 0.5F ? dev.uwuclient.er.o.y.SEMIBOLD : dev.uwuclient.er.o.y.MEDIUM,
            NAMES[var8],
            var9,
            var6 + var5 + 15.0F,
            10.5F,
            this.slot - 4.0F,
            var16,
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      this.hovered = var7;
   }

   private static void orb(w var0, float var1, float var2, float var3, f var4, float var5, float var6) {
      int var7 = 0xFF000000 | var4.low;
      int var8 = 0xFF000000 | var4.high;
      int var9 = 0xFF000000 | var4.pocket;
      var0.softCircle(var1, var2 + var3 * 0.45F, var3 * 0.75F, var3 * 0.9F, v.withAlpha(-16777216, 0.35F));
      if (var6 > 0.01F || var5 > 0.01F) {
         var0.glowCircle(var1, var2, var3 * 0.8F, var3 * 1.5F, v.withAlpha(var7, 0.42F * Math.max(var6, var5 * 0.5F)));
      }

      var0.circleRadial(var1, var2, var3, v.shade(var7, 0.14F), v.shade(var8, -0.2F));
      var0.softCircle(var1 + var3 * 0.28F, var2 + var3 * 0.3F, var3 * 0.3F, var3 * 0.45F, v.withAlpha(var9, 0.75F));
      var0.softCircle(var1 - var3 * 0.3F, var2 - var3 * 0.36F, var3 * 0.22F, var3 * 0.42F, v.withAlpha(-1, 0.42F));
      var0.ring(var1, var2, var3 - 0.5F, 1.0F, 620756991);
      selection(var0, var1, var2, var3, var6);
   }

   private static void own(w var0, float var1, float var2, float var3, f var4, float var5, float var6) {
      var0.softCircle(var1, var2 + var3 * 0.45F, var3 * 0.75F, var3 * 0.9F, v.withAlpha(-16777216, 0.35F));
      if (var6 > 0.01F || var5 > 0.01F) {
         var0.glowCircle(var1, var2, var3 * 0.8F, var3 * 1.5F, v.withAlpha(0xFF000000 | var4.low, 0.42F * Math.max(var6, var5 * 0.5F)));
      }

      float var7 = Math.max(3.0F, var3 * 0.28F);
      float var8 = var3 - var7 / 2.0F;

      for (int var9 = 0; var9 < 12; var9++) {
         int var10 = dev.uwuclient.e7.m.q.hsvToRgb(var9 / 12.0F, 0.6F, 1.0F);
         int var11 = dev.uwuclient.e7.m.q.hsvToRgb((var9 + 1) / 12.0F, 0.6F, 1.0F);
         var0.arc(var1, var2, var8, var7, -90 + var9 * 30 - 0.6F, 31.2F, var10, var11, false);
      }

      float var12 = var3 - var7 - 1.5F;
      var0.circleRadial(var1, var2, var12, v.shade(0xFF000000 | var4.low, 0.14F), v.shade(0xFF000000 | var4.high, -0.2F));
      selection(var0, var1, var2, var3, var6);
   }

   private static void selection(w var0, float var1, float var2, float var3, float var4) {
      if (var4 > 0.01F) {
         var0.ring(var1, var2, var3 + 2.5F + 1.5F * var4, 1.5F, v.withAlpha(-1, 0.9F * var4));
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         float var4 = this.y + 180.0F;
         if (!(var2 < var4) && !(var2 >= var4 + 56.0F) && !(var1 < this.x) && !(var1 >= this.x + this.w) && !(this.slot <= 0.0F)) {
            int var5 = Math.clamp((long)((int)((var1 - this.x) / this.slot)), 0, NAMES.length - 1);
            if (this.module.palette.index() != var5) {
               this.module.palette.select(var5);
               B0.m37(h.SELECT);
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void ease(f var1, float var2) {
      int[] var3 = new int[]{var1.low, var1.high, var1.pocket, f.mix(var1.sun, var1.lowSun, 0.6F)};
      float var4 = this.primed ? 1.0F - (float)Math.exp(-var2 * 9.0) : 1.0F;
      this.primed = true;

      for (int var5 = 0; var5 < 4; var5++) {
         for (int var6 = 0; var6 < 3; var6++) {
            this.shown[var5 * 3 + var6] = this.shown[var5 * 3 + var6] + (f.channel(var3[var5], var6) - this.shown[var5 * 3 + var6]) * var4;
         }
      }

      this.shown[12] = this.shown[12] + (var1.pocketShare - this.shown[12]) * var4;
   }

   private void scene(w var1, float var2, float var3, float var4, float var5) {
      try {
         GpuDevice var6 = RenderSystem.getDevice();
         if (!var6.precompilePipeline(PIPELINE).isValid()) {
            return;
         }

         float var7 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var8 = Math.max(0.5F, var1.pixelScale() * var7);
         int var9 = Math.max(1, Math.round(var4 * var8));
         int var10 = Math.max(1, Math.round(var5 * var8));
         if (target == null) {
            target = new class_6367("uwu client haze preview", var9, var10, false);
         } else if (target.field_1482 != var9 || target.field_1481 != var10) {
            target.method_1234(var9, var10);
         }

         if (buffer == null) {
            buffer = var6.createBuffer(() -> "uwu client haze preview", 136, 80L);
            staging = MemoryUtil.memAlloc(80);
         }

         CommandEncoder var11 = var6.createCommandEncoder();
         var11.writeToBuffer(buffer.slice(), this.uniforms(var9, var10));
         RenderPass var12 = var11.createRenderPass(() -> "uwu client haze preview", target.method_71639(), OptionalInt.empty());

         try {
            var12.setPipeline(PIPELINE);
            RenderSystem.bindDefaultUniforms(var12);
            var12.setUniform("UwuClientHazePreview", buffer);
            var12.draw(0, 3);
         } catch (Throwable var16) {
            if (var12 != null) {
               try {
                  var12.close();
               } catch (Throwable var15) {
                  var16.addSuppressed(var15);
               }
            }

            throw var16;
         }

         if (var12 != null) {
            var12.close();
         }

         var1.image(
            target.method_71639(),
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
      } catch (RuntimeException var17) {
         if (!var17.toString().equals(lastError)) {
            qo.LOGGER.error("uwu client haze preview could not render", var17);
         }

         lastError = var17.toString();
      }
   }

   private ByteBuffer uniforms(int var1, int var2) {
      y var3 = this.module;
      float[] var4 = this.shown;
      float var5 = p.tune[0] * (float)Math.pow(var3.strength.floatValue(), 1.2);
      float var6 = var3.glow.floatValue() * p.tune[5];
      return Std140Builder.intoBuffer(staging.clear())
         .putVec4(var1, var2, this.time % 3600.0F, this.drift % 3600.0F)
         .putVec4(var4[0], var4[1], var4[2], var5)
         .putVec4(var4[3], var4[4], var4[5], var3.height.floatValue())
         .putVec4(var4[6], var4[7], var4[8], var4[12])
         .putVec4(var4[9] * var6, var4[10] * var6, var4[11] * var6, var3.clear.floatValue())
         .get();
   }
}
