package dev.uwuclient.r;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.OptionalInt;
import java.util.Set;
import net.minecraft.class_10444;
import net.minecraft.class_1068;
import net.minecraft.class_12249;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5602;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_6367;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

public final class u {
   private static final float TOP = 38.0F;
   private static final float STAGE = 196.0F;
   public static final float HEIGHT = 242.0F;
   private static final int LILAC = -4222985;
   private static final int FULL_LIGHT = -1;
   private static final float FOV = (float)Math.toRadians(24.0);
   private static final b RENDERER = new b("preview");
   private static final a GEOMETRY = new a();
   private static final j FRAME = new j();
   private static final class_10444 SWORD = new class_10444();
   private static final Matrix4f VIEW = new Matrix4f();
   private static final Matrix4f PROJECTION = new Matrix4f();
   private static class_6367 target;
   private static GpuBuffer stage;
   private static ByteBuffer stageStaging;
   private static class_591 model;
   private static Set<class_630> layers = Set.of();
   private static class_1799 sword;
   private static String lastError;
   private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
   private float x;
   private float y;
   private float w;
   private boolean interactive;
   private double clock;
   private float yaw = -0.45F;
   private boolean dragging;
   private float dragX;
   private float idle;

   public u(z var1) {
      FRAME.bodies = new float[24];
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Preview", var2, var3 + 13.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(
         dev.uwuclient.er.o.y.REGULAR,
         "Drag to turn",
         var2 + var4,
         var3 + 15.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.TOP
      );
      float var7 = var3 + 38.0F;
      boolean var8 = this.interactive && var1.hover(this.hover, var2, var7, var4, 196.0F, this.dragging ? s.a.MOVE : s.a.HAND);
      float var9 = this.hover.target(!var8 && !this.dragging ? 0.0F : 1.0F).update(t.HOVER.dt(var1.dt));
      float var10 = Math.min(var1.dt, 0.1F);
      this.clock += var10;
      this.idle = this.dragging ? 0.0F : this.idle + var10;
      if (this.idle > 1.2F) {
         this.yaw = this.yaw + var10 * 0.38F * Math.min(1.0F, (this.idle - 1.2F) / 0.8F);
      }

      var6.roundRect(var2, var7, var4, 196.0F, 12.0F, B0.m32(-15725031));
      float var11 = var2 + 3.0F;
      float var12 = var7 + 3.0F;
      float var13 = var4 - 6.0F;
      float var14 = 190.0F;
      var6.pushClip(var11, var12, var13, var14, 9.0F);
      this.stage(var6, var11, var12, var13, var14);
      var6.popClip();
      var6.roundRectOutline(var2, var7, var4, 196.0F, 12.0F, 1.0F, v.withAlpha(B0.m32(-4222985), 0.14F + var9 * 0.22F));
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      float var4 = this.y + 38.0F;
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w) && !(var2 < var4) && !(var2 >= var4 + 196.0F)) {
         this.dragging = true;
         this.dragX = var1;
         return true;
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.dragging) {
         this.yaw = this.yaw + (var1 - this.dragX) * 0.013F;
         this.dragX = var1;
      }
   }

   public void mouseUp() {
      this.dragging = false;
   }

   private void stage(w var1, float var2, float var3, float var4, float var5) {
      try {
         GpuDevice var6 = RenderSystem.getDevice();
         if (!b.ready() || !var6.precompilePipeline(h.STAGE).isValid() || !this.build()) {
            var1.roundRectGradient(var2, var3, var4, var5, 9.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
            return;
         }

         float var7 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var8 = Math.max(0.5F, var1.pixelScale() * var7);
         int var9 = Math.max(1, Math.round(var4 * var8));
         int var10 = Math.max(1, Math.round(var5 * var8));
         if (target == null) {
            target = new class_6367("uwu client glass preview", var9, var10, false);
         } else if (target.field_1482 != var9 || target.field_1481 != var10) {
            target.method_1234(var9, var10);
         }

         if (stage == null) {
            stage = var6.createBuffer(() -> "uwu client glass preview stage", 136, 16L);
            stageStaging = MemoryUtil.memAlloc(16);
         }

         CommandEncoder var11 = var6.createCommandEncoder();
         var11.writeToBuffer(stage.slice(), Std140Builder.intoBuffer(stageStaging.clear()).putVec4(var9, var10, (float)(this.clock % 3600.0), 0.0F).get());
         GpuBuffer var12 = B0.m73();
         RenderPass var13 = var11.createRenderPass(() -> "uwu client glass preview stage", target.method_71639(), OptionalInt.of(-16777216));

         try {
            var13.setPipeline(h.STAGE);
            var13.setUniform("GlassStage", stage);
            var13.setUniform("UwuClientTheme", var12);
            var13.draw(0, 3);
         } catch (Throwable var17) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var16) {
                  var17.addSuppressed(var16);
               }
            }

            throw var17;
         }

         if (var13 != null) {
            var13.close();
         }

         this.frame(var4 / var5);
         RENDERER.draw(GEOMETRY, target.method_30277(), target.method_71639(), var9, var10, FRAME, null, null);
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
            9.0F,
            -1
         );
         lastError = null;
      } catch (RuntimeException var18) {
         if (!var18.toString().equals(lastError)) {
            qo.LOGGER.error("uwu client glass preview could not render", var18);
         }

         lastError = var18.toString();
      }
   }

   private boolean build() {
      class_310 var1 = class_310.method_1551();
      if (model == null) {
         model = new class_591(var1.method_31974().method_32072(class_5602.field_27577), false);
         layers = Set.of(model.field_3394, model.field_3483, model.field_3484, model.field_3486, model.field_3482, model.field_3479);
         sword = new class_1799(class_1802.field_8802);
      }

      float var2 = (float)this.clock;
      GEOMETRY.reset();
      class_591 var3 = model;
      var3.method_63514();
      var3.field_3398.field_3675 = 0.22F * (float)Math.sin(var2 * 0.43F);
      var3.field_3398.field_3654 = 0.06F + 0.05F * (float)Math.sin(var2 * 0.61F);
      float var4 = 0.05F * (float)Math.sin(var2 * 1.3F);
      var3.field_3401.field_3674 = 0.07F + var4;
      var3.field_27433.field_3674 = -0.07F - var4;
      var3.field_3401.field_3654 = 0.04F * (float)Math.sin(var2 * 0.9F);
      var3.field_27433.field_3654 = -0.04F * (float)Math.sin(var2 * 0.9F);
      class_4587 var5 = new class_4587();
      var5.method_22907(class_7833.field_40716.rotation(this.yaw + (float) Math.PI));
      var5.method_22905(-1.0F, -1.0F, 1.0F);
      var5.method_46416(0.0F, -1.501F, 0.0F);
      class_1921 var6 = class_12249.method_76000(class_1068.method_4649());
      GEOMETRY.part(var3.method_63512(), var5, var6, null, -1, 1, 0, layers);
      var1.method_65386().method_65598(SWORD, sword, class_811.field_4318, var1.field_1687, null, 0);
      var5 = new class_4587();
      var5.method_46416(1.32F, 0.86F + 0.07F * (float)Math.sin(var2 * 1.4F), 0.1F);
      var5.method_22907(class_7833.field_40716.rotation(var2 * 0.8F));
      var5.method_22907(class_7833.field_40718.rotationDegrees(-35.0F));
      var5.method_22905(2.1F, 2.1F, 2.1F);
      SWORD.method_65604(var5, l.into(GEOMETRY, 2), -1, class_4608.field_21444, 0);
      return !GEOMETRY.isEmpty();
   }

   private void frame(float var1) {
      PROJECTION.setPerspective(FOV, var1, 0.1F, 40.0F);
      VIEW.setLookAt(0.1F, 1.25F, 5.6F, 0.52F, 0.95F, 0.0F, 0.0F, 1.0F, 0.0F);
      j var2 = FRAME;
      var2.hand = true;
      var2.model.set(VIEW);
      var2.clip.set(PROJECTION);
      var2.clip.invert(var2.inverse);
      VIEW.transformDirection(var2.up.set(0.0F, 1.0F, 0.0F)).normalize();
      var2.right.set(1.0F, 0.0F, 0.0F);
      var2.key.set(-2.6F, 3.1F, 0.8F);
      var2.fill.set(3.2F, 0.7F, 0.2F);
      VIEW.transformDirection(var2.sun.set(0.9F, 0.85F, 0.75F)).normalize();
      var2.sunStrength = 0.55F;
      var2.sunColor[0] = 0.93F;
      var2.sunColor[1] = 0.86F;
      var2.sunColor[2] = 1.0F;
      var2.sky[0] = 0.09F;
      var2.sky[1] = 0.07F;
      var2.sky[2] = 0.17F;
      var2.horizon[0] = 0.42F;
      var2.horizon[1] = 0.31F;
      var2.horizon[2] = 0.66F;
      var2.daylight = 0.0F;
      var2.studio = 0.55F;
      var2.travel = 0.36F;
      var2.time = (float)(this.clock % 3600.0);
      d.look(var2);
      float[] var3 = var2.bodies;
      body(var3, 1, 0.0F, 0.95F, 0.0F, 1.0F, 0.13F);
      body(var3, 2, 1.32F, 0.86F, 0.1F, 0.45F, 0.61F);
      var2.bodyCount = 3;
   }

   private static void body(float[] var0, int var1, float var2, float var3, float var4, float var5, float var6) {
      Vector3f var7 = VIEW.transformPosition(new Vector3f(var2, var3, var4));
      int var8 = var1 * 8;
      var0[var8] = var7.x;
      var0[var8 + 1] = var7.y;
      var0[var8 + 2] = var7.z;
      var0[var8 + 3] = var5;
      var0[var8 + 4] = 0.0F;
      var0[var8 + 5] = var6;
      var0[var8 + 6] = var1 == 2 ? 1.0F : 0.0F;
      var0[var8 + 7] = 0.0F;
   }
}
