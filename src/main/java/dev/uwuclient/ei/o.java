package dev.uwuclient.ei;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.e8.r;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.Locale;
import net.minecraft.class_6367;
import net.minecraft.class_8685;
import org.joml.Matrix4f;

public final class o {
   private static final int LILAC = -4222985;
   private static final float TOP = 36.0F;
   private static final float STAGE = 232.0F;
   private static final float GAP = 12.0F;
   private static final float CARD = 86.0F;
   private static final float CARD_GAP = 7.0F;
   private static final float FOOT = 34.0F;
   private static final int COLUMNS = 3;
   private static final int ROWS = 2;
   public static final float HEIGHT = 493.0F;
   private static final h[] DESIGNS = (h[])((h[])EnumValues.values(h.class));
   private static final float LENS = (float)Math.toRadians(16.0);
   private static final float ELEVATION = (float)Math.toRadians(7.0);
   private static final class_6367[] TARGETS = new class_6367[DESIGNS.length + 1];
   private final y module;
   private final z[] hovers = new z[DESIGNS.length + 1];
   private final dev.uwuclient.ok.x.n pose = new dev.uwuclient.ok.x.n();
   private final s rig = new s();
   private final a head = new a();
   private final e shape = new e();
   private final b mesh = new b();
   private final v renderer = new v();
   private final e.m frame = new e.m();
   private final e.j look = new e.j();
   private final g.o view = new g.o();
   private final Matrix4f projection = new Matrix4f();
   private final Matrix4f camera = new Matrix4f();
   private final Matrix4f headMatrix = new Matrix4f();
   private final float[] bounds = new float[7];
   private float x;
   private float y;
   private float w;
   private float time;
   private long last;
   private boolean interactive;
   private h hovered;

   public o(y var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = z.smooth(0.0F);
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      w var7 = var1.canvas;
      h var8 = this.module.selected();
      h var9 = this.hovered != null ? this.hovered : var8;
      if (this.hovered != null) {
         k.tryOn(this.hovered);
      }

      int var10 = k.colour();
      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var7.text(
         dev.uwuclient.er.o.y.REGULAR,
         DESIGNS.length + " halos",
         var2 + var4,
         var3 + 12.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.TOP
      );
      this.stage(var1, var7, var2, var3 + 36.0F, var4, var9, var10, var6);
      float var11 = (var4 - 14.0F) / 3.0F;
      float var12 = var3 + 36.0F + 232.0F + 12.0F;
      h var13 = null;

      for (int var14 = 0; var14 < DESIGNS.length; var14++) {
         h var15 = DESIGNS[var14];
         float var16 = var2 + var14 % 3 * (var11 + 7.0F);
         float var17 = var12 + var14 / 3 * 93.0F;
         boolean var18 = this.interactive && var1.hover(this.hovers[var14], var16, var17, var11, 86.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var19 = this.hovers[var14].target(var18 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         if (var18) {
            var13 = var15;
         }

         boolean var20 = var15 == var8;
         var7.roundRect(
            var16, var17, var11, 86.0F, 10.0F, dev.uwuclient.er.v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var20 ? 0.1F : 0.025F) + var19 * 0.04F)
         );
         var7.roundRectOutline(
            var16, var17, var11, 86.0F, 10.0F, var20 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var20 ? 0.72F : 0.12F + var19 * 0.2F)
         );
         float var21 = 54.0F;
         var7.glowCircle(
            var16 + var11 / 2.0F,
            var17 + var21 * 0.55F,
            var11 * 0.16F,
            var11 * 0.42F,
            dev.uwuclient.er.v.withAlpha(var10, 0.05F + 0.08F * var19 + (var20 ? 0.04F : 0.0F))
         );
         var7.pushClip(var16 + 1.0F, var17 + 1.0F, var11 - 2.0F, var21 + 6.0F, 9.0F);
         this.card(var7, var14, var15, var16 + 1.0F, var17 + 1.0F, var11 - 2.0F, var21 + 6.0F, var10, var19);
         var7.popClip();
         var7.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var15.label,
            var16 + var11 / 2.0F,
            var17 + 86.0F - 24.0F,
            11.0F,
            var11 - 10.0F,
            var20 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var19),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var7.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var15.family.toUpperCase(Locale.ROOT),
            var16 + var11 / 2.0F,
            var17 + 86.0F - 11.0F,
            7.2F,
            var11 - 10.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, var15.accent, 0.35F + 0.4F * Math.max(var19, var20 ? 1.0F : 0.0F)),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var20) {
            var7.circle(var16 + var11 - 11.0F, var17 + 11.0F, 5.5F, B0.m32(-4222985));
            var7.icon("check", var16 + var11 - 11.0F, var17 + 11.0F, 8.0F, dev.uwuclient.e7.w.BG_1);
         }
      }

      this.hovered = var13;
      float var22 = var3 + 493.0F - 17.0F;
      var7.circle(var2 + 3.0F, var22, 2.5F, var10);
      var7.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var9.description,
         var2 + 14.0F,
         var22,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void stage(dev.uwuclient.e7.e.s var1, w var2, float var3, float var4, float var5, h var6, int var7, float var8) {
      var2.roundRectGradient(var3, var4, var5, 232.0F, 12.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
      var2.roundRectOutline(var3, var4, var5, 232.0F, 12.0F, 1.0F, B0.m32(633708021));
      var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 230.0F, 11.0F);
      float var9 = var3 + var5 / 2.0F;
      float var10 = 14.0F;
      float var11 = var4 + 232.0F - var10;
      float var12 = 4.495F;
      float var13 = dev.uwuclient.e8.w.yourHeight();
      var2.glowCircle(var9, var11 - 33.0F * var13 * var12, 8.0F * var12, 30.0F * var12, dev.uwuclient.er.v.withAlpha(var7, 0.14F));

      for (int var14 = 0; var14 < 16; var14++) {
         float var15 = var3 + 14.0F + hash(var14 * 3) * (var5 - 28.0F);
         float var16 = var4 + 8.0F + hash(var14 * 3 + 1) * 180.95999F;
         float var17 = 0.5F + 0.5F * (float)Math.sin(this.time * (0.7F + hash(var14 * 3 + 2)) + var14);
         var2.circle(var15, var16, 0.6F + hash(var14 * 7) * 0.7F, dev.uwuclient.er.v.withAlpha(-1, 0.08F + 0.25F * var17));
      }

      var2.push();
      var2.translate(var9, var11);
      var2.scale(1.0F, 0.24F);
      var2.softCircle(0.0F, 0.0F, var5 * 0.16F, var5 * 0.12F, -1341979384);
      var2.ring(0.0F, 0.0F, var5 * 0.26F, 0.8F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.2F));
      var2.pop();
      boolean var19 = this.interactive && var1.hover(this.hovers[this.hovers.length - 1], var3, var4, var5, 232.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var20 = this.hovers[this.hovers.length - 1].target(var19 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
      float var21 = 0.32F + 0.14F * (float)Math.sin(this.time * 0.35F);
      dev.uwuclient.ok.x.n var22 = this.pose;
      var22.yaw = var21;
      var22.time = this.time;
      var22.headYaw = 0.18F * (float)Math.sin(this.time * 0.45F);
      var22.headPitch = -0.06F + 0.05F * (float)Math.sin(this.time * 0.31F);
      var22.capeLean = 6.0F;
      class_8685 var18 = dev.uwuclient.ok.t.skin();
      if (var18 != null) {
         dev.uwuclient.ok.x.draw(var2, var18, var22, var3, var4, var5, 232.0F, var12, var10, 1.0F, var20 * 0.5F, this.time);
         this.stageHalo(var2, var18, var6, var7, var3, var4, var5, 232.0F, var12, var10, var8);
      }

      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         String.format(Locale.ROOT, "%02d / %s", var6.ordinal() + 1, B0.m50(var6.label).toUpperCase(Locale.ROOT)),
         var3 + 14.0F,
         var4 + 17.0F,
         8.6F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.TOP,
         0.06F
      );
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         "Click and it shines",
         var9,
         var4 + 232.0F - 9.0F,
         9.0F,
         var20 > 0.5F ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popClip();
   }

   private void stageHalo(w var1, class_8685 var2, h var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11) {
      r.c var12 = dev.uwuclient.e8.w.layers(var2);
      boolean var13 = var12 != null && var12.fullModel;
      float var14 = dev.uwuclient.e8.w.yourHeight();
      float[] var15 = var13 ? var12.pivots[0] : r.PIVOT[0];
      boolean var16 = var12 != null && var12.rigidHead;
      this.headMatrix
         .identity()
         .translate(0.0F, 24.0F * var14, 0.0F)
         .rotateY(this.pose.yaw)
         .scale(var14, -var14, -var14)
         .translate(var15[0], var15[1], var15[2])
         .rotateZYX(0.0F, var16 ? 0.0F : this.pose.headYaw, var16 ? 0.0F : this.pose.headPitch);
      dev.uwuclient.e8.w.build(this.headMatrix, 0);
      q.bounds(var12, this.bounds);
      this.head.picture(this.headMatrix, this.bounds);
      this.rig.leanBack(-13.0F);
      this.rig.update(var11, true, this.head, 0.0, 0.0, 0.0, this.module.follow.floatValue(), this.module.floats.enabled());
      this.look.colour = var4;
      this.look.glow = this.module.glow.floatValue();
      this.rig.place(this.head, var3, this.module.size.floatValue(), this.module.height.floatValue(), this.module.floats.enabled(), this.frame, this.look);
      this.shape.build(this.mesh, var3, this.frame, this.look);
      float var17 = var8 / var9 / (2.0F * (float)Math.tan(LENS / 2.0F));
      float var18 = (var8 / 2.0F - var10) / var9;
      this.projection.setPerspective(LENS, var7 / var8, Math.max(1.0F, var17 - 60.0F), var17 + 60.0F);
      float var19 = var18 + var17 * (float)Math.sin(ELEVATION);
      float var20 = var17 * (float)Math.cos(ELEVATION);
      this.camera.setLookAt(0.0F, var19, var20, 0.0F, var18, 0.0F, 0.0F, 1.0F, 0.0F);
      this.draw(var1, DESIGNS.length, var5, var6, var7, var8, var19, var20);
   }

   private void card(w var1, int var2, h var3, float var4, float var5, float var6, float var7, int var8, float var9) {
      e.j var10 = this.look;
      var10.colour = var8;
      var10.glow = this.module.glow.floatValue();
      var10.size = 1.0F;
      var10.time = this.time + var2 * 1.7F;
      var10.reveal = 1.0F;
      var10.flash = 0.0F;
      var10.flourish = 0.0F;
      e.m var11 = this.frame;
      var11.cx = var11.cz = 0.0F;
      var11.cy = 0.6F * var9;
      var11.basis(0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 1.0F, 0.0F, 0.0F);
      var11.px = 1.0F;
      var11.spin = this.time * 0.25F + var2;
      this.shape.build(this.mesh, var3, var11, var10);
      float var12 = (float)Math.toRadians(30.0);
      float var13 = (float)Math.toRadians(var3 == h.CROWN ? 18.0 : 26.0);
      float var14 = 27.0F;
      this.projection.setPerspective(var12, var6 / var7, 1.0F, 80.0F);
      float var15 = -0.8F + var14 * (float)Math.sin(var13);
      float var16 = var14 * (float)Math.cos(var13);
      this.camera.setLookAt(0.0F, var15, var16, 0.0F, -0.8F, 0.0F, 0.0F, 1.0F, 0.0F);
      this.draw(var1, var2, var4, var5, var6, var7, var15, var16);
   }

   private void draw(w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
      float var10 = Math.max(0.5F, var1.pixelScale() * var9);
      int var11 = Math.max(1, Math.round(var5 * var10));
      int var12 = Math.max(1, Math.round(var6 * var10));
      class_6367 var13 = TARGETS[var2];
      if (var13 == null) {
         var13 = new class_6367("uwu client halo picture " + var2, var11, var12, false);
         TARGETS[var2] = var13;
      } else if (var13.field_1482 != var11 || var13.field_1481 != var12) {
         var13.method_1234(var11, var12);
      }

      g.o var14 = this.view;
      this.projection.mul(this.camera, var14.viewProj);
      var14.viewProj.invert(var14.inverse);
      var14.camX = 0.0F;
      var14.camY = var7;
      var14.camZ = var8;
      var14.centreX = this.frame.cx;
      var14.centreY = this.frame.cy;
      var14.centreZ = this.frame.cz;
      var14.fade = var1.alpha();
      var14.focal = this.projection.m11() * var12 * 0.5F;
      this.renderer.drawPreview(this.mesh, var14, var13);
      var1.image(
         var13.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), true, var3, var4, var5, var6, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, -1
      );
   }

   private void shine() {
      this.rig.flourish();
      k.chosen();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         if (var4 >= 36.0F && var4 < 268.0F) {
            this.shine();
            B0.m37(dev.uwuclient.or.h.CLICK);
            return true;
         } else {
            float var5 = 280.0F;
            float var6 = (this.w - 14.0F) / 3.0F;
            int var7 = (int)((var1 - this.x) / (var6 + 7.0F));
            int var8 = (int)((var4 - var5) / 93.0F);
            if (!(var4 < var5) && var7 < 3 && var8 < 2 && !(var1 - this.x - var7 * (var6 + 7.0F) > var6) && !(var4 - var5 - var8 * 93.0F > 86.0F)) {
               int var9 = var8 * 3 + var7;
               if (var9 >= DESIGNS.length) {
                  return false;
               } else {
                  if (this.module.selected() != DESIGNS[var9]) {
                     this.module.design.set(DESIGNS[var9].label);
                  }

                  this.shine();
                  B0.m37(dev.uwuclient.or.h.SELECT);
                  return true;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static float hash(int var0) {
      int var1 = var0 * 668265261;
      var1 ^= var1 >>> 15;
      var1 *= 739982445;
      var1 ^= var1 >>> 12;
      return (var1 & 65535) / 65535.0F;
   }
}
