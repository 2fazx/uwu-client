package dev.uwuclient.s;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ok.x;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.or.h;
import java.util.Locale;
import net.minecraft.class_8685;

public final class f {
   private static final int LILAC = -4222985;
   private static final float TOP = 36.0F;
   private static final float STAGE = 220.0F;
   private static final float GAP = 12.0F;
   private static final float CARD = 80.0F;
   private static final float CARD_GAP = 8.0F;
   private static final float FOOT = 34.0F;
   private static final int COLUMNS = 3;
   private static final int ROWS = (((r[])EnumValues.values(r.class)).length + 3 - 1) / 3;
   public static final float HEIGHT = 268.0F + ROWS * 80.0F + (ROWS - 1) * 8.0F + 34.0F;
   private static final float REST = 3.5615928F;
   private final m module;
   private final z[] hovers = new z[((r[])EnumValues.values(r.class)).length + 1];
   private final x.n pose = new x.n();
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;
   private boolean dragging;
   private float turn = 3.5615928F;
   private float turnSpeed;
   private float dragX;
   private float manual;
   private r hovered;

   public f(m var1) {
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
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      w var7 = var1.canvas;
      r[] var8 = (r[])((r[])EnumValues.values(r.class));
      r var9 = this.module.selected();
      r var10 = this.hovered != null ? this.hovered : var9;
      v.preview(this.hovered);
      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var7.text(
         dev.uwuclient.er.o.y.REGULAR, var8.length + " capes", var2 + var4, var3 + 12.0F, 10.5F, dev.uwuclient.e7.w.TEXT_3, b.RIGHT, dev.uwuclient.er.o.z.TOP
      );
      this.stage(var1, var7, var2, var3 + 36.0F, var4, var10, var6);
      float var11 = (var4 - 16.0F) / 3.0F;
      float var12 = var3 + 36.0F + 220.0F + 12.0F;
      GpuTextureView var13 = v.swatches();
      r var14 = null;

      for (int var15 = 0; var15 < var8.length; var15++) {
         r var16 = var8[var15];
         float var17 = var2 + var15 % 3 * (var11 + 8.0F);
         float var18 = var12 + var15 / 3 * 88.0F;
         boolean var19 = this.interactive && var1.hover(this.hovers[var15], var17, var18, var11, 80.0F, s.a.HAND);
         float var20 = this.hovers[var15].target(var19 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         if (var19) {
            var14 = var16;
         }

         boolean var21 = var16 == var9;
         var7.roundRect(
            var17, var18, var11, 80.0F, 10.0F, dev.uwuclient.er.v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var21 ? 0.1F : 0.025F) + var20 * 0.04F)
         );
         var7.roundRectOutline(
            var17, var18, var11, 80.0F, 10.0F, var21 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var21 ? 0.72F : 0.12F + var20 * 0.2F)
         );
         float var22 = 40.0F;
         float var23 = 64.0F;
         float var24 = var20 * 1.5F;
         float var25 = var17 + 8.0F;
         float var26 = var18 + (80.0F - var23) / 2.0F - var24;
         var7.glowCircle(
            var25 + var22 / 2.0F,
            var26 + var23 / 2.0F,
            var22 * 0.4F,
            var22 * 0.9F,
            dev.uwuclient.er.v.withAlpha(var16.accent, 0.1F + 0.14F * var20 + (var21 ? 0.08F : 0.0F))
         );
         if (var13 != null) {
            float var27 = (float)var15 / var8.length;
            float var28 = (float)(var15 + 1) / var8.length;
            var7.image(var13, v.swatchSampler(), false, var25, var26, var22, var23, var27, 0.0F, var28, 1.0F, 4.0F, -1);
         } else {
            var7.roundRectGradient(
               var25,
               var26,
               var22,
               var23,
               4.0F,
               90.0F,
               dev.uwuclient.er.v.lerp(var16.accent, -16777216, 0.35F),
               dev.uwuclient.er.v.lerp(var16.accent, -16777216, 0.75F)
            );
         }

         var7.roundRectOutline(var25, var26, var22, var23, 4.0F, 1.0F, dev.uwuclient.er.v.withAlpha(-1, 0.08F + 0.1F * var20));
         float var30 = var25 + var22 + 11.0F;
         float var31 = var17 + var11 - var30 - (var21 ? 22 : 8);
         var7.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var16.label,
            var30,
            var18 + 40.0F - 8.0F,
            12.0F,
            var31,
            var21 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var20),
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var7.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var16.family.toUpperCase(Locale.ROOT),
            var30,
            var18 + 40.0F + 9.0F,
            7.4F,
            var17 + var11 - var30 - 8.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, var16.accent, 0.35F + 0.4F * Math.max(var20, var21 ? 1.0F : 0.0F)),
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var21) {
            var7.circle(var17 + var11 - 14.0F, var18 + 14.0F, 5.5F, B0.m32(-4222985));
            var7.icon("check", var17 + var11 - 14.0F, var18 + 14.0F, 8.0F, dev.uwuclient.e7.w.BG_1);
         }
      }

      this.hovered = var14;
      float var29 = var3 + HEIGHT - 17.0F;
      var7.circle(var2 + 3.0F, var29, 2.5F, var10.accent);
      var7.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var10.description,
         var2 + 14.0F,
         var29,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void stage(s var1, w var2, float var3, float var4, float var5, r var6, float var7) {
      var2.roundRectGradient(var3, var4, var5, 220.0F, 12.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
      var2.roundRectOutline(var3, var4, var5, 220.0F, 12.0F, 1.0F, B0.m32(633708021));
      var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 218.0F, 11.0F);
      float var8 = var3 + var5 / 2.0F;
      float var9 = 193.6F;
      float var10 = var9 / 32.5F;
      float var11 = 18.0F;
      float var12 = var4 + 220.0F - var11;
      float var13 = 0.85F + 0.15F * (float)Math.sin(this.time * 0.9F);
      var2.glowCircle(var8, var12 - var9 * 0.5F, var9 * 0.24F, var9 * 0.62F, dev.uwuclient.er.v.withAlpha(var6.accent, 0.16F * var13));

      for (int var14 = 0; var14 < 14; var14++) {
         float var15 = var3 + 14.0F + hash(var14 * 3) * (var5 - 28.0F);
         float var16 = var4 + 8.0F + hash(var14 * 3 + 1) * 165.0F;
         float var17 = 0.5F + 0.5F * (float)Math.sin(this.time * (0.7F + hash(var14 * 3 + 2)) + var14);
         var2.circle(var15, var16, 0.6F + hash(var14 * 7) * 0.7F, dev.uwuclient.er.v.withAlpha(-1, 0.08F + 0.25F * var17));
      }

      float var22 = Math.min(var5 * 0.3F, var9 * 0.42F);
      var2.push();
      var2.translate(var8, var12);
      var2.scale(1.0F, 0.24F);
      var2.softCircle(0.0F, 0.0F, var22 * 0.55F, var22 * 0.5F, -1341979384);
      var2.ring(0.0F, 0.0F, var22, 0.8F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.22F));
      float var23 = ((float)Math.toDegrees(-this.turn) * 1.0F % 360.0F + 360.0F) % 360.0F;
      var2.arc(0.0F, 0.0F, var22, 1.3F, var23, 60.0F, dev.uwuclient.er.v.withAlpha(var6.accent, 0.7F));
      var2.pop();
      this.manual = Math.max(0.0F, this.manual - var7);
      float var24 = this.turn;
      if (!this.dragging) {
         float var25 = 3.5615928F + 0.38F * (float)Math.sin(this.time * 0.32F);
         float var18 = this.manual > 0.0F ? 0.0F : 1.0F - (float)Math.exp(-var7 * 1.6F);
         this.turn = this.turn + wrap(var25 - this.turn) * var18;
      }

      this.turnSpeed = this.turnSpeed + ((var7 > 0.0F ? (this.turn - var24) / var7 : 0.0F) - this.turnSpeed) * Math.min(1.0F, var7 * 6.0F);
      this.pose.yaw = this.turn;
      this.pose.time = this.time;
      this.pose.headYaw = 0.18F * (float)Math.sin(this.time * 0.45F);
      this.pose.headPitch = 0.05F;
      float var26 = 3.5F * (float)Math.sin(this.time * 1.15F) + 1.5F * (float)Math.sin(this.time * 2.6F + 1.0F);
      this.pose.capeLean = 9.0F + var26 + Math.min(28.0F, Math.abs(this.turnSpeed) * 9.0F);
      class_8685 var27 = dev.uwuclient.ok.t.skin();
      boolean var19 = this.interactive && var1.hover(this.hovers[this.hovers.length - 1], var3, var4, var5, 220.0F, s.a.HAND);
      float var20 = this.hovers[this.hovers.length - 1].target(!var19 && !this.dragging ? 0.0F : 1.0F).update(t.HOVER.dt(var1.dt));
      boolean var21 = var27 != null
         && dev.uwuclient.ok.x.draw(var2, v.wear(var27), this.pose, var3, var4, var5, 220.0F, var10, var11, 1.0F, var20 * 0.6F, this.time);
      if (!var21) {
         var2.roundRect(var8 - 4.0F * var10, var12 - 32.0F * var10, 8.0F * var10, 8.0F * var10, 3.0F, 587202559);
         var2.roundRect(var8 - 4.0F * var10, var12 - 24.0F * var10, 8.0F * var10, 24.0F * var10, 3.0F, 385875967);
      }

      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         String.format(Locale.ROOT, "%02d / %s", var6.ordinal() + 1, B0.m50(var6.label).toUpperCase(Locale.ROOT)),
         var3 + 14.0F,
         var4 + 17.0F,
         8.6F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.TOP,
         0.06F
      );
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         this.dragging ? "Every angle" : "Drag to turn",
         var8,
         var4 + 220.0F - 9.0F,
         9.0F,
         var20 > 0.5F ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popClip();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         if (var4 >= 36.0F && var4 < 256.0F) {
            this.dragging = true;
            this.dragX = var1;
            return true;
         } else {
            float var5 = 268.0F;
            float var6 = (this.w - 16.0F) / 3.0F;
            int var7 = (int)((var1 - this.x) / (var6 + 8.0F));
            int var8 = (int)((var4 - var5) / 88.0F);
            if (!(var4 < var5) && var7 < 3 && var8 < ROWS && !(var1 - this.x - var7 * (var6 + 8.0F) > var6) && !(var4 - var5 - var8 * 88.0F > 80.0F)) {
               int var9 = var8 * 3 + var7;
               r[] var10 = (r[])((r[])EnumValues.values(r.class));
               if (var9 >= var10.length) {
                  return false;
               } else {
                  if (this.module.selected() != var10[var9]) {
                     this.module.design.set(var10[var9].label);
                  }

                  B0.m37(h.SELECT);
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

   public void mouseDrag(float var1, float var2) {
      if (this.dragging) {
         this.turn = this.turn + (var1 - this.dragX) * 0.012F;
         this.dragX = var1;
         this.manual = 4.0F;
      }
   }

   public void mouseUp() {
      this.dragging = false;
   }

   private static float wrap(float var0) {
      float var1 = (float) (Math.PI * 2);
      var0 %= var1;
      return var0 > Math.PI ? var0 - var1 : (var0 < -Math.PI ? var0 + var1 : var0);
   }

   private static float hash(int var0) {
      int var1 = var0 * 668265261;
      var1 ^= var1 >>> 15;
      var1 *= 739982445;
      var1 ^= var1 >>> 12;
      return (var1 & 65535) / 65535.0F;
   }
}
