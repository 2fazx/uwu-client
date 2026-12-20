package dev.uwuclient.od;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.o.z;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import net.minecraft.class_12249;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_5602;
import net.minecraft.class_591;
import net.minecraft.class_6367;
import net.minecraft.class_7833;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class l {
   public static final float HEIGHT = 262.0F;
   private static final float TILE_Y = 51.0F;
   private static final float TILE_H = 202.0F;
   private static final float SCENE_H = 176.0F;
   private static final int STYLES = 3;
   private static final float FOV = (float)Math.toRadians(30.0);
   private static final class_2960 KAI = class_2960.method_60656("textures/entity/player/wide/kai.png");
   private static final y GEOMETRY = new y();
   private static final e FRAME = new e();
   private static final class_6367[] TARGETS = new class_6367[3];
   private static final Matrix4f PROJECTION = new Matrix4f();
   private static final Matrix4f TURN = new Matrix4f();
   private static final Vector3f EYE = new Vector3f(0.0F, 1.1F, 4.6F);
   private static class_591 wide;
   private static class_591 slim;
   private static String lastError;
   private final v module;
   private final Object[] hoverKeys = new Object[3];
   private final float[] pickedAt = new float[3];
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;

   public l(v var1) {
      this.module = var1;

      for (int var2 = 0; var2 < 3; var2++) {
         this.hoverKeys[var2] = new Object();
         this.pickedAt[var2] = -10.0F;
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      this.time = this.time + Math.min(t.HOVER.dt(var1.dt), 0.1F);
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a look", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "Live, on a figure walking in place", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = (var4 - 16.0F) / 3.0F;
      boolean var8 = this.pose();

      for (int var9 = 0; var9 < 3; var9++) {
         String var10 = this.module.style.modes().get(var9);
         float var11 = var2 + var9 * (var7 + 8.0F);
         float var12 = var3 + 51.0F;
         boolean var13 = this.module.style.is(var10);
         boolean var14 = var5 && var1.hover(this.hoverKeys[var9], var11, var12, var7, 202.0F, s.a.HAND);
         var6.roundRect(var11, var12, var7, 202.0F, 10.0F, var13 ? B0.m32(-13623231) : (var14 ? B0.m32(-14542287) : B0.m32(-15725540)));
         this.scene(var6, var11 + 3.0F, var12 + 3.0F, var7 - 6.0F, 173.0F, var9, var8);
         var6.roundRectOutline(var11, var12, var7, 202.0F, 10.0F, 1.0F, var13 ? B0.m32(-4222985) : B0.m32(633708021));
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var10,
            var11 + var7 / 2.0F,
            var12 + 176.0F + 13.0F,
            10.5F,
            var13 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            z.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         float var5 = var1 - this.x;
         if (!(var4 < 51.0F) && !(var4 >= 253.0F)) {
            float var6 = (this.w + 8.0F) / 3.0F;
            int var7 = (int)(var5 / var6);
            if (var7 < 3 && var5 - var7 * var6 < var6 - 8.0F) {
               this.module.style.select(var7);
               this.pickedAt[var7] = this.time;
               B0.m37(h.CLICK);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private boolean pose() {
      try {
         class_310 var1 = class_310.method_1551();
         class_8685 var2 = var1.field_1724 != null ? dev.uwuclient.ok.t.skin() : null;
         boolean var3 = var2 != null && var2.comp_1629() == class_7920.field_41122;
         class_591 var4 = var3 ? slim : wide;
         if (var4 == null) {
            var4 = new class_591(var1.method_31974().method_32072(var3 ? class_5602.field_27581 : class_5602.field_27577), var3);
            if (var3) {
               slim = var4;
            } else {
               wide = var4;
            }
         }

         class_2960 var5 = var2 != null ? var2.comp_1626().comp_3627() : KAI;
         float var6 = this.time;
         float var7 = var6 * 5.2F;
         float var8 = (float)Math.cos(var7);
         var4.method_63514();
         var4.field_3401.field_3654 = var8 * 0.55F;
         var4.field_27433.field_3654 = -var8 * 0.55F;
         var4.field_3401.field_3674 = 0.06F;
         var4.field_27433.field_3674 = -0.06F;
         var4.field_3392.field_3654 = -var8 * 0.6F;
         var4.field_3397.field_3654 = var8 * 0.6F;
         var4.field_3398.field_3675 = 0.3F * (float)Math.sin(var6 * 0.55F);
         var4.field_3398.field_3654 = 0.08F * (float)Math.sin(var6 * 0.8F);
         var4.field_3394.field_3665 = true;
         float var9 = 0.62F * (float)Math.sin(var6 * 0.42F) + 0.35F;
         float var10 = 0.035F * Math.abs((float)Math.sin(var7));
         class_4587 var11 = new class_4587();
         var11.method_46416(-EYE.x, -EYE.y + var10, -EYE.z);
         var11.method_22907(class_7833.field_40716.rotation(var9 + (float) Math.PI));
         var11.method_22905(-1.0F, -1.0F, 1.0F);
         var11.method_46416(0.0F, -1.501F, 0.0F);
         GEOMETRY.reset();
         FRAME.clear();
         int var12 = FRAME.addBody();
         g.pose(var4, var11, FRAME, var12);
         GEOMETRY.part(var4.method_63512(), var11, class_12249.method_76000(var5), null, var12, 0);
         FRAME.body(var12, -EYE.x, -EYE.y, -EYE.z, 1.8F, 0.0F, 1.0F, 0.0F, 1.0F);
         return !GEOMETRY.isEmpty();
      } catch (RuntimeException var13) {
         fail(var13);
         return false;
      }
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      if (var7
         && dev.uwuclient.od.w.ready()
         && RenderSystem.getDevice().precompilePipeline(dev.uwuclient.od.w.STAGE).isValid()
         && RenderSystem.getDevice().precompilePipeline(dev.uwuclient.od.w.SKIN).isValid()) {
         try {
            float var8 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
            float var9 = Math.max(0.5F, var1.pixelScale() * var8);
            int var10 = Math.max(1, Math.round(var4 * var9));
            int var11 = Math.max(1, Math.round(var5 * var9));
            class_6367 var12 = TARGETS[var6];
            if (var12 == null) {
               var12 = TARGETS[var6] = new class_6367("uwu client X-Ray preview " + var6, var10, var11, true);
            } else if (var12.field_1482 != var10 || var12.field_1481 != var11) {
               var12.method_1234(var10, var11);
            }

            this.frame(var6, var4 / var5);
            m.PREVIEW.stage(FRAME, GEOMETRY, var12.method_71639(), var12.method_71640(), var10, var11);
            m.PREVIEW.draw(FRAME, GEOMETRY, var12.method_71639(), var10, var11, var12.method_71640(), var12.method_71640(), null);
            var1.image(
               var12.method_71639(),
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
               8.0F,
               -1
            );
            lastError = null;
         } catch (RuntimeException var13) {
            fail(var13);
         }
      } else {
         var1.roundRectGradient(var2, var3, var4, var5, 8.0F, 90.0F, B0.m32(-15593946), B0.m32(-13950638));
      }
   }

   private void frame(int var1, float var2) {
      PROJECTION.setPerspective(FOV, var2, 0.1F, 40.0F);
      TURN.setLookAt(EYE.x, EYE.y, EYE.z, 0.0F, 0.97F, 0.0F, 0.0F, 1.0F, 0.0F).setTranslation(0.0F, 0.0F, 0.0F);
      FRAME.viewProj.set(PROJECTION).mul(TURN);
      FRAME.viewProj.invert(FRAME.inverse);
      FRAME.focal = Math.abs(PROJECTION.m11());
      b.look(FRAME);
      FRAME.style = var1;
      FRAME.terrain = false;
      FRAME.time = this.time;
      float var3 = Math.min(1.0F, (this.time - this.pickedAt[var1]) / 0.6F);
      FRAME.info[5] = Math.max(0.0F, var3);
   }

   private static void fail(RuntimeException var0) {
      if (!var0.toString().equals(lastError)) {
         qo.LOGGER.error("uwu client X-Ray preview could not render", var0);
      }

      lastError = var0.toString();
   }
}
