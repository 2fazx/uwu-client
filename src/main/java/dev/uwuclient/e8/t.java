package dev.uwuclient.e8;

import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.o.b;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.or.h;
import java.util.Locale;
import net.minecraft.class_2960;
import net.minecraft.class_7920;
import net.minecraft.class_8685;

public final class t {
   private static final int LILAC = -4222985;
   private static final float TOP = 36.0F;
   private static final float STAGE = 236.0F;
   private static final float GAP = 12.0F;
   private static final float CARD = 156.0F;
   private static final float CARD_GAP = 7.0F;
   private static final float FOOT = 34.0F;
   private static final float NAME = 30.0F;
   public static final float HEIGHT = 474.0F;
   private static final g[] PRESETS = (g[])((g[])EnumValues.values(g.class));
   private static final float REST = 0.38F;
   private static final float BODY = 32.0F;
   private static final c BIG = new c("wardrobe");
   private static final c[] SMALL = new c[PRESETS.length];
   private final v module;
   private final z[] hovers = new z[PRESETS.length + 1];
   private final z[] turns = new z[PRESETS.length];
   private final z flash = z.smooth(0.0F);
   private final z height = new z(1.0F, 120.0F, 20.0F);
   private final float[] build = new float[]{1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F, 1.0F};
   private final c.l pose = new c.l();
   private final c.l small = new c.l();
   private final c.y light = new c.y();
   private final c.y cardLight = new c.y();
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;
   private boolean dragging;
   private float turn = 0.38F;
   private float turnSpeed;
   private float dragX;
   private float manual;
   private float spin;
   private g hovered;

   public t(v var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = z.smooth(0.0F);
      }

      for (int var3 = 0; var3 < PRESETS.length; var3++) {
         this.turns[var3] = z.smooth(0.0F);
      }

      this.cardLight.fov = 18.0F;
      this.cardLight.elevation = 9.0F;
      this.cardLight.rimStrength = 0.42F;
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      dev.uwuclient.er.w var7 = var1.canvas;
      g var8 = this.module.preset();
      g var9 = this.hovered != null ? this.hovered : var8;
      class_8685 var10 = dev.uwuclient.e8.w.own();
      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var7.text(
         dev.uwuclient.er.o.y.REGULAR,
         PRESETS.length + " skins",
         var2 + var4,
         var3 + 12.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.RIGHT,
         dev.uwuclient.er.o.z.TOP
      );
      this.stage(var1, var7, var2, var3 + 36.0F, var4, var9, var10, var6);
      float var11 = (var4 - (PRESETS.length - 1) * 7.0F) / PRESETS.length;
      float var12 = var3 + 36.0F + 236.0F + 12.0F;
      g var13 = null;
      float var14 = this.module.depth.floatValue();

      for (int var15 = 0; var15 < PRESETS.length; var15++) {
         g var16 = PRESETS[var15];
         float var17 = var2 + var15 * (var11 + 7.0F);
         boolean var18 = this.interactive && var1.hover(this.hovers[var15], var17, var12, var11, 156.0F, s.a.HAND);
         float var19 = this.hovers[var15].target(var18 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         if (var18) {
            var13 = var16;
         }

         boolean var20 = var16 == var8;
         var7.roundRect(
            var17, var12, var11, 156.0F, 10.0F, dev.uwuclient.er.v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var20 ? 0.1F : 0.025F) + var19 * 0.04F)
         );
         float var21 = 126.0F;
         var7.pushClip(var17 + 2.0F, var12 + 2.0F, var11 - 4.0F, var21 - 2.0F, 8.0F);
         var7.roundRectGradient(var17 + 2.0F, var12 + 2.0F, var11 - 4.0F, var21 - 2.0F, 8.0F, 90.0F, B0.m32(-15068112), B0.m32(-15988202));
         float var22 = var12 + var21 - 12.0F;
         var7.glowCircle(
            var17 + var11 / 2.0F,
            var22 - var21 * 0.34F,
            var11 * 0.22F,
            var11 * 0.62F,
            dev.uwuclient.er.v.withAlpha(var16.accent, 0.08F + 0.12F * var19 + (var20 ? 0.06F : 0.0F))
         );
         var7.push();
         var7.translate(var17 + var11 / 2.0F, var22);
         var7.scale(1.0F, 0.26F);
         var7.softCircle(0.0F, 0.0F, var11 * 0.26F, var11 * 0.16F, -1610414840);
         var7.pop();
         class_2960 var23 = var16 == g.OWN ? (var10 == null ? null : var10.comp_1626().comp_3627()) : var16.texture();
         if (var23 != null) {
            float var24 = this.turns[var15].target(var18 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
            float var25 = 0.55F * (PRESETS.length / 2 - var15) / (PRESETS.length / 2.0F);
            this.small.yaw = var25 * (1.0F - var24) + 0.08F * (float)Math.sin(this.time * 0.9F + var15) * var24;
            this.small.time = this.time + var15 * 0.7F;
            this.small.headYaw = 0.12F * (float)Math.sin(this.time * 0.5F + var15 * 1.3F) * (1.0F - var24);
            this.small.headPitch = 0.04F;
            this.small.lift = var19 * 1.2F;
            this.small.wave = 0.0F;
            this.small.build(this.buildOf(var16));
            this.cardLight.rim = var16.accent;
            this.cardLight.hover = var19;
            float var26 = var21 * 0.8F;
            float var27 = var26 / 33.0F;
            boolean var28 = SMALL[var15]
               .draw(
                  var7,
                  var23,
                  slimOf(var16, var10),
                  null,
                  false,
                  this.small,
                  this.cardLight,
                  var14,
                  var17 + 2.0F,
                  var12 + 2.0F,
                  var11 - 4.0F,
                  var21 - 2.0F,
                  var27 * this.buildOf(var16).scale(this.heightOf(var16)),
                  12.0F
               );
            if (!var28) {
               silhouette(var7, var17 + var11 / 2.0F, var22, var27);
            }
         }

         var7.popClip();
         var7.roundRectOutline(
            var17, var12, var11, 156.0F, 10.0F, var20 ? 1.3F : 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), var20 ? 0.72F : 0.12F + var19 * 0.2F)
         );
         float var30 = var7.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var16.label, 10.5F);
         float var31 = var30 > var11 - 10.0F ? Math.max(8.6F, 10.5F * (var11 - 10.0F) / var30) : 10.5F;
         var7.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var16.label,
            var17 + var11 / 2.0F,
            var12 + 156.0F - 15.0F - 1.0F,
            var31,
            var11 - 8.0F,
            var20 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var19),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var20) {
            var7.circle(var17 + var11 - 12.0F, var12 + 12.0F, 5.5F, B0.m32(-4222985));
            var7.icon("check", var17 + var11 - 12.0F, var12 + 12.0F, 8.0F, dev.uwuclient.e7.w.BG_1);
         }
      }

      if (var13 != this.hovered && var13 != null) {
         this.flash.snap(0.6F);
      }

      this.hovered = var13;
      float var29 = var3 + 474.0F - 17.0F;
      var7.circle(var2 + 3.0F, var29, 2.5F, var9.accent);
      var7.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var9.description,
         var2 + 14.0F,
         var29,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void stage(s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, g var6, class_8685 var7, float var8) {
      var2.roundRectGradient(var3, var4, var5, 236.0F, 12.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
      var2.roundRectOutline(var3, var4, var5, 236.0F, 12.0F, 1.0F, B0.m32(633708021));
      var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 234.0F, 11.0F);
      float var9 = var3 + var5 / 2.0F;
      float var10 = 174.64F;
      float var11 = var10 / 33.0F;
      float var12 = 30.0F;
      float var13 = var4 + 236.0F - var12;
      float var14 = 0.85F + 0.15F * (float)Math.sin(this.time * 0.9F);
      float var15 = this.flash.target(0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      var2.glowCircle(var9, var13 - var10 * 0.5F, var10 * 0.24F, var10 * 0.62F, dev.uwuclient.er.v.withAlpha(var6.accent, (0.15F + 0.12F * var15) * var14));

      for (int var16 = 0; var16 < 16; var16++) {
         float var17 = var3 + 14.0F + hash(var16 * 3) * (var5 - 28.0F);
         float var18 = var4 + 8.0F + hash(var16 * 3 + 1) * 177.0F;
         float var19 = 0.5F + 0.5F * (float)Math.sin(this.time * (0.7F + hash(var16 * 3 + 2)) + var16);
         var2.circle(var17, var18, 0.6F + hash(var16 * 7) * 0.7F, dev.uwuclient.er.v.withAlpha(-1, 0.08F + 0.25F * var19));
      }

      float var36 = Math.min(var5 * 0.3F, var10 * 0.42F);
      var2.push();
      var2.translate(var9, var13);
      var2.scale(1.0F, 0.24F);
      var2.softCircle(0.0F, 0.0F, var36 * 0.55F, var36 * 0.5F, -1341979384);
      var2.ring(0.0F, 0.0F, var36, 0.8F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.22F + 0.2F * var15));
      float var37 = ((float)Math.toDegrees(-this.turn) % 360.0F + 360.0F) % 360.0F;
      var2.arc(0.0F, 0.0F, var36, 1.3F, var37, 60.0F, dev.uwuclient.er.v.withAlpha(var6.accent, 0.7F));
      var2.pop();
      this.manual = Math.max(0.0F, this.manual - var8);
      float var38 = this.turn;
      if (!this.dragging) {
         if (this.spin > 0.0F) {
            float var39 = Math.min(this.spin, var8 * (2.5F + this.spin * 2.2F));
            this.turn += var39;
            this.spin -= var39;
         } else {
            this.spin = 0.0F;
            float var40 = 0.38F + 0.34F * (float)Math.sin(this.time * 0.32F);
            float var20 = this.manual > 0.0F ? 0.0F : 1.0F - (float)Math.exp(-var8 * 1.6F);
            this.turn = this.turn + wrap(var40 - this.turn) * var20;
         }
      }

      this.turnSpeed = this.turnSpeed + ((var8 > 0.0F ? (this.turn - var38) / var8 : 0.0F) - this.turnSpeed) * Math.min(1.0F, var8 * 6.0F);
      this.pose.yaw = this.turn;
      this.pose.time = this.time;
      this.pose.headYaw = 0.18F * (float)Math.sin(this.time * 0.45F);
      this.pose.headPitch = 0.05F;
      float var41 = 3.5F * (float)Math.sin(this.time * 1.15F) + 1.5F * (float)Math.sin(this.time * 2.6F + 1.0F);
      this.pose.capeLean = 9.0F + var41 + Math.min(28.0F, Math.abs(this.turnSpeed) * 9.0F);
      float var42 = this.height.target(this.heightOf(var6)).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      g.u var21 = this.buildOf(var6);
      float[] var22 = new float[]{
         var21.headWidth(), var21.headHeight(), var21.headDepth(), var21.bodyWidth(), var21.bodyDepth(), var21.legWidth(), var21.legDepth()
      };
      float var23 = 1.0F - (float)Math.exp(-var8 * 9.0F);

      for (int var24 = 0; var24 < this.build.length; var24++) {
         this.build[var24] = this.build[var24] + (var22[var24] - this.build[var24]) * var23;
      }

      this.pose.headWidth = this.build[0];
      this.pose.headHeight = this.build[1];
      this.pose.headDepth = this.build[2];
      this.pose.bodyWidth = this.build[3];
      this.pose.bodyDepth = this.build[4];
      this.pose.legWidth = this.build[5];
      this.pose.legDepth = this.build[6];
      this.ruler(var2, var3, var5, var13, var11, var42, var6);
      class_8685 var43 = var7 == null ? null : var6.dress(var7);
      boolean var25 = this.interactive && var1.hover(this.hovers[this.hovers.length - 1], var3, var4, var5, 236.0F, s.a.HAND);
      float var26 = this.hovers[this.hovers.length - 1].target(!var25 && !this.dragging ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      this.light.rim = dev.uwuclient.er.v.lerp(B0.m32(-4222985), var6.accent, 0.5F);
      this.light.hover = var26 * 0.6F;
      boolean var27 = var43 != null
         && BIG.draw(
            var2,
            var43.comp_1626().comp_3627(),
            slimOf(var6, var7),
            var43.comp_1627() == null ? null : var43.comp_1627().comp_3627(),
            dev.uwuclient.s.v.wears(var43),
            this.pose,
            this.light,
            this.module.depth.floatValue(),
            var3,
            var4,
            var5,
            236.0F,
            var11 * var42 * 32.0F / (24.0F + 8.0F * this.build[1]),
            var12
         );
      if (!var27) {
         silhouette(var2, var9, var13, var11);
      }

      int var28 = var6.ordinal() + 1;
      String var29 = String.format(Locale.ROOT, "%02d / %s", var28, B0.m50(var6.label).toUpperCase(Locale.ROOT));
      float var30 = var2.text(
         dev.uwuclient.er.o.y.MEDIUM, var29, var3 + 14.0F, var4 + 17.0F, 8.6F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.TOP, 0.06F
      );
      String var31 = B0.m50(var6.family).toUpperCase(Locale.ROOT);
      float var32 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var31, 7.4F, 0.08F) + 14.0F;
      float var33 = var3 + 14.0F + var30 + 8.0F;
      float var34 = var4 + 14.0F;
      var2.roundRect(var33, var34, var32, 15.0F, 7.5F, dev.uwuclient.er.v.withAlpha(var6.accent, 0.16F));
      var2.roundRectOutline(var33, var34, var32, 15.0F, 7.5F, 1.0F, dev.uwuclient.er.v.withAlpha(var6.accent, 0.4F));
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var31,
         var33 + var32 / 2.0F,
         var34 + 7.5F,
         7.4F,
         dev.uwuclient.er.v.lerp(var6.accent, -1, 0.55F),
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE,
         0.08F
      );
      String var35 = !this.module.enabled() ? "Switch 3D Skins on to wear it" : (this.dragging ? "Every angle" : "Drag to turn");
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         var35,
         var9,
         var4 + 236.0F - 9.0F,
         9.0F,
         var26 > 0.5F ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popClip();
   }

   private void ruler(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, g var7) {
      float var8 = var2 + var3 - 26.0F;
      float var9 = var4 - 32.0F * var5;
      float var10 = var4 - 32.0F * var5 * var6;
      int var11 = dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.16F);
      var1.line(var8, var4, var8, Math.min(var9, var10) - 4.0F, 1.0F, var11);
      var1.line(var8 - 4.0F, var4, var8 + 4.0F, var4, 1.0F, var11);
      boolean var12 = Math.abs(var6 - 1.0F) > 0.015F;
      if (var12) {
         var1.line(var8 - 4.0F, var9, var8 + 4.0F, var9, 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-4222985), 0.3F));
         var1.text(dev.uwuclient.er.o.y.MEDIUM, meters(1.0F), var8 - 9.0F, var9, 8.4F, dev.uwuclient.e7.w.TEXT_3, b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      }

      int var13 = dev.uwuclient.er.v.lerp(var7.accent, -1, 0.35F);
      var1.line(var8 - 6.0F, var10, var8 + 6.0F, var10, 1.4F, dev.uwuclient.er.v.withAlpha(var13, 0.9F));
      var1.circle(var8, var10, 2.2F, var13);
      float var14 = var12 && Math.abs(var10 - var9) < 12.0F ? (var10 > var9 ? var9 + 12.0F : var9 - 12.0F) : var10;
      var1.text(dev.uwuclient.er.o.y.SEMIBOLD, meters(var6), var8 - 9.0F, var14, 8.8F, var13, b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
   }

   private static String meters(float var0) {
      return String.format(Locale.ROOT, "%.2f m", 1.8F * var0);
   }

   private g.u buildOf(g var1) {
      return this.module.size.enabled() ? var1.build : g.u.PLAIN;
   }

   private float heightOf(g var1) {
      return this.module.size.enabled() ? var1.height : 1.0F;
   }

   private static void silhouette(dev.uwuclient.er.w var0, float var1, float var2, float var3) {
      var0.roundRect(var1 - 4.0F * var3, var2 - 32.0F * var3, 8.0F * var3, 8.0F * var3, 3.0F, 587202559);
      var0.roundRect(var1 - 4.0F * var3, var2 - 24.0F * var3, 8.0F * var3, 24.0F * var3, 3.0F, 385875967);
   }

   private static boolean slimOf(g var0, class_8685 var1) {
      return var0 == g.OWN ? var1 != null && var1.comp_1629() == class_7920.field_41122 : var0.slim;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         if (var4 >= 36.0F && var4 < 272.0F) {
            this.dragging = true;
            this.dragX = var1;
            this.spin = 0.0F;
            return true;
         } else {
            float var5 = 284.0F;
            if (!(var4 < var5) && !(var4 >= var5 + 156.0F)) {
               float var6 = (this.w - (PRESETS.length - 1) * 7.0F) / PRESETS.length;
               int var7 = (int)((var1 - this.x) / (var6 + 7.0F));
               if (var7 >= 0 && var7 < PRESETS.length && !(var1 - this.x - var7 * (var6 + 7.0F) > var6)) {
                  g var8 = PRESETS[var7];
                  if (this.module.preset() != var8) {
                     this.module.skin.set(var8.label);
                     this.spin = (float) (Math.PI * 2);
                     this.flash.snap(1.0F);
                  }

                  B0.m37(h.SELECT);
                  return true;
               } else {
                  return false;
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

   static {
      for (int var0 = 0; var0 < PRESETS.length; var0++) {
         SMALL[var0] = new c("line-up " + PRESETS[var0].key);
      }
   }
}
