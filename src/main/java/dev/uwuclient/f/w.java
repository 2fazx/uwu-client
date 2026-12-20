package dev.uwuclient.f;

import dev.uwuclient.e7.e.s;
import dev.uwuclient.e7.i.y;
import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.Locale;
import net.minecraft.class_1041;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_5498;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.joml.Vector4f;

public final class w implements y {
   private static final float HULL_MARGIN = 10.0F;
   private static final long DOUBLE_CLICK = 320L;
   private static final float BAR_H = 30.0F;
   private static final float HINT_H = 17.0F;
   private static final double SNAP_OFFSET = 0.015;
   private static final double SNAP_ANGLE = 2.5;
   private static boolean open;
   private final q module;
   private boolean closeRequested;
   private w.j shown = w.j.HELD;
   private class_5498 cameraBefore;
   private boolean hideGuiBefore;
   private final float[][] hulls = new float[][]{new float[512], new float[512]};
   private final int[] hullPoints = new int[2];
   private final float[] scratch = new float[512];
   private final z[] light = new z[]{z.smooth(0.0F), z.smooth(0.0F)};
   private final z[] selected = new z[]{z.smooth(0.0F), z.smooth(0.0F)};
   private final Object[] handKeys = new Object[]{new Object(), new Object()};
   private final z appear = z.smooth(0.0F);
   private final z pop = z.bouncy(0.0F);
   private float pixelScale = 1.0F;
   private float width;
   private float height;
   private float freeLeft;
   private float freeRight;
   private float mouseX;
   private float mouseY;
   private class_1268 hovered;
   private class_1268 grabbed;
   private int grabButton;
   private float lastX;
   private float lastY;
   private float downX;
   private float downY;
   private boolean moved;
   private double rawA;
   private double rawB;
   private boolean snapA;
   private boolean snapB;
   private long lastClick;
   private class_1268 lastClickHand;
   private String readout = "";
   private float readoutAt = -10.0F;
   private final z readoutAlpha = z.smooth(0.0F);
   private final z guide = z.smooth(0.0F);
   private final float[] bar = new float[4];
   private final z barY = new z(0.0F, 260.0F, 32.0F);
   private boolean barPlaced;
   private float resetArmedAt = -10.0F;
   private String hint = "";
   private String previousHint = "";
   private float hintChangedAt = -10.0F;
   private final z hintW = new z(0.0F, 420.0F, 41.0F);

   w(q var1) {
      this.module = var1;
   }

   public static boolean measuring() {
      return open;
   }

   public static void open(class_310 var0) {
      var0.method_1507(dev.uwuclient.e7.i.h.studio(var0.field_1755, dev.uwuclient.eb.y.HAND_MOVEMENT));
   }

   @Override
   public String title() {
      return "Hand Studio";
   }

   @Override
   public String subtitle() {
      return "Drag your hand into place and watch it move, live";
   }

   @Override
   public String icon() {
      return "hand-grab";
   }

   @Override
   public y.d dock() {
      return side(class_1268.field_5808) > 0 ? y.d.TOP_LEFT : y.d.TOP_RIGHT;
   }

   @Override
   public void setOpen(boolean var1) {
      this.grabbed = null;
      this.hovered = null;
      this.readoutAt = -10.0F;
      if (open != var1) {
         open = var1;
         this.module.setPreviewing(var1);
         class_310 var2 = class_310.method_1551();
         if (var1) {
            this.cameraBefore = var2.field_1690.method_31044();
            this.hideGuiBefore = var2.field_1690.field_1842;
            var2.field_1690.method_31043(class_5498.field_26664);
            var2.field_1690.field_1842 = false;
            B0.m175(this.shown.stack());
            this.barPlaced = false;
            this.appear.snap(0.0F);
         } else {
            if (this.cameraBefore != null) {
               var2.field_1690.method_31043(this.cameraBefore);
               var2.field_1690.field_1842 = this.hideGuiBefore;
               this.cameraBefore = null;
            }

            B0.m175(null);
            B0.m176(false);
            B0.m177(false);
            this.grabbed = null;
            this.hovered = null;
         }
      }
   }

   @Override
   public boolean consumeCloseRequest() {
      boolean var1 = this.closeRequested;
      this.closeRequested = false;
      return var1;
   }

   @Override
   public void render(s var1, float var2, float var3) {
      dev.uwuclient.er.w var4 = var1.canvas;
      float var5 = this.appear.target(open ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.MENU.dt(var1.dt)) * var2;
      this.pixelScale = var4.pixelScale();
      this.width = var4.width();
      this.height = var4.height();
      boolean var6 = this.dock().right();
      this.freeLeft = var6 ? 0.0F : var3 + 16.0F;
      this.freeRight = var6 ? var3 - 16.0F : this.width;
      this.mouseX = var1.mouseX;
      this.mouseY = var1.mouseY;
      if (!(var5 <= 0.01F)) {
         this.measure();
         boolean var7 = inside(this.bar, var1.mouseX, var1.mouseY);
         boolean var8 = !var1.masked() && this.free(var1.mouseX);
         this.hovered = this.grabbed != null ? this.grabbed : (var8 && !var7 ? this.handAt(var1.mouseX, var1.mouseY) : null);
         if (this.hovered != null) {
            var1.claim(this.handKeys[index(this.hovered)], s.a.MOVE);
         }

         var4.pushAlpha(var5);
         this.hands(var1, var4);
         this.guides(var1, var4);
         this.label(var1, var4);
         this.toolbar(var1, var4, var5);
         var4.popAlpha();
      }
   }

   private void measure() {
      class_310 var1 = class_310.method_1551();
      class_276 var2 = var1.method_1522();
      Matrix4f var3 = new Matrix4f(k.projection()).mul(k.modelView());

      for (class_1268 var7 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
         int var8 = index(var7);
         int var9 = k.geometry().hull(var7, var3, var2.field_1482, var2.field_1481, this.scratch);

         for (int var10 = 0; var10 < var9 * 2; var10++) {
            this.hulls[var8][var10] = this.scratch[var10] / this.pixelScale;
         }

         this.hullPoints[var8] = var9;
      }
   }

   private void hands(s var1, dev.uwuclient.er.w var2) {
      class_1268 var3 = this.editedHand();
      boolean var4 = this.module.mirror.enabled();

      for (class_1268 var8 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
         int var9 = index(var8);
         boolean var10 = this.hovered != null && (this.hovered == var8 || var4);
         float var11 = this.light[var9].target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         float var12 = this.selected[var9].target(var3 != var8 && !var4 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         int var13 = this.hullPoints[var9];
         if (var13 >= 3 && !(var11 + var12 * 0.4F <= 0.01F)) {
            float[] var14 = this.hulls[var9];
            boolean var15 = this.grabbed != null && (this.grabbed == var8 || var4);
            int var16 = var15 ? dev.uwuclient.e7.w.MAGENTA : B0.m32(-3558657);
            float var17 = Math.max(var11, 0.32F * var12);
            float var18 = 0.0F;
            float var19 = 0.0F;

            for (int var20 = 0; var20 < var13; var20++) {
               var18 += var14[var20 * 2];
               var19 += var14[var20 * 2 + 1];
            }

            var18 /= var13;
            var19 /= var13;
            int var25 = v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.07F * var11);

            for (int var21 = 0; var21 < var13; var21++) {
               int var22 = (var21 + 1) % var13;
               if (var11 > 0.01F) {
                  var2.triangle(var18, var19, var14[var21 * 2], var14[var21 * 2 + 1], var14[var22 * 2], var14[var22 * 2 + 1], var25);
               }
            }

            for (int var26 = 0; var26 < var13; var26++) {
               int var28 = (var26 + 1) % var13;
               var2.line(
                  var14[var26 * 2], var14[var26 * 2 + 1], var14[var28 * 2], var14[var28 * 2 + 1], 7.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.1F * var17)
               );
            }

            for (int var27 = 0; var27 < var13; var27++) {
               int var29 = (var27 + 1) % var13;
               var2.line(var14[var27 * 2], var14[var27 * 2 + 1], var14[var29 * 2], var14[var29 * 2 + 1], 1.4F, v.withAlpha(var16, 0.85F * var17));
            }
         }
      }
   }

   private void guides(s var1, dev.uwuclient.er.w var2) {
      boolean var3 = this.grabbed != null && this.grabButton == 0 && this.moved;
      float var4 = this.guide.target(var3 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      class_1268 var5 = this.grabbed != null ? this.grabbed : this.editedHand();
      if (!(var4 <= 0.01F)) {
         int var6 = side(var5);
         float[] var7 = B0.m178(var5);
         float[] var8 = this.project(var6 * 0.56F, -0.52F, -0.72F);
         float[] var9 = this.project(var6 * (0.56F + var7[0]), -0.52F + var7[1], -0.72F - var7[2]);
         if (var8 != null && var9 != null) {
            var2.pushAlpha(var4);
            float var10 = (float)Math.hypot(var9[0] - var8[0], var9[1] - var8[1]);
            if (var10 > 8.0F) {
               int var11 = (int)(var10 / 9.0F);

               for (int var12 = 0; var12 < var11; var12++) {
                  float var13 = (var12 + 0.2F) / var11;
                  float var14 = (var12 + 0.7F) / var11;
                  var2.line(
                     lerp(var8[0], var9[0], var13),
                     lerp(var8[1], var9[1], var13),
                     lerp(var8[0], var9[0], var14),
                     lerp(var8[1], var9[1], var14),
                     1.2F,
                     v.withAlpha(B0.m32(-1449985), 0.45F)
                  );
               }
            }

            boolean var15 = var10 < 3.0F;
            var2.ring(var8[0], var8[1], 7.0F, 1.2F, v.withAlpha(var15 ? dev.uwuclient.e7.w.MAGENTA : B0.m32(-1449985), var15 ? 0.95F : 0.55F));
            var2.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               "VANILLA",
               var8[0],
               var8[1] + 16.0F,
               7.5F,
               v.withAlpha(B0.m32(-1449985), 0.6F),
               b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE,
               0.1F
            );
            var2.glowCircle(var9[0], var9[1], 3.2F, 8.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F));
            var2.circle(var9[0], var9[1], 3.2F, -1);
            var2.popAlpha();
         }
      }
   }

   private float[] project(float var1, float var2, float var3) {
      Vector4f var4 = k.projection().transform(new Vector4f(var1, var2, var3, 1.0F));
      return var4.w <= 1.0E-4F ? null : new float[]{(var4.x / var4.w * 0.5F + 0.5F) * this.width, (0.5F - var4.y / var4.w * 0.5F) * this.height};
   }

   private void label(s var1, dev.uwuclient.er.w var2) {
      class_1268 var3 = this.hovered;
      boolean var4 = this.grabbed != null && this.moved;
      String var5 = !var4 && !(var1.time - this.readoutAt < 1.2F) ? (var3 == null ? "" : this.handName(var3)) : this.readout;
      float var6 = this.readoutAlpha.target((var3 == null || var5.isEmpty()) && !var4 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      if (!(var6 <= 0.01F) && !var5.isEmpty()) {
         class_1268 var7 = var3 != null ? var3 : this.editedHand();
         int var8 = this.hullPoints[index(var7)];
         if (var8 >= 3) {
            float[] var9 = this.hulls[index(var7)];
            float var10 = Float.MAX_VALUE;
            float var11 = -Float.MAX_VALUE;
            float var12 = Float.MAX_VALUE;

            for (int var13 = 0; var13 < var8; var13++) {
               var10 = Math.min(var10, var9[var13 * 2]);
               var11 = Math.max(var11, var9[var13 * 2]);
               var12 = Math.min(var12, var9[var13 * 2 + 1]);
            }

            float var22 = this.pop.update(var1.dt);
            float var14 = 9.5F;
            float var15 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5, var14);
            float var16 = var15 + 26.0F;
            float var17 = 22.0F;
            float var18 = Math.max(this.freeLeft, 12.0F);
            float var19 = Math.max(var18, Math.min(this.freeRight, this.width - 12.0F) - var16);
            float var20 = Math.clamp((Math.max(var10, this.freeLeft) + Math.min(var11, this.freeRight)) / 2.0F - var16 / 2.0F, var18, var19);
            float var21 = var12 - var17 - 12.0F;
            if (var21 < 12.0F) {
               var20 = Math.clamp(this.mouseX + 16.0F, var18, var19);
               var21 = Math.clamp(this.mouseY - var17 - 14.0F, 12.0F, this.height - var17 - 12.0F);
            }

            var2.pushAlpha(var6);
            var2.push();
            var2.scaleAround(1.0F + 0.08F * var22, var20 + var16 / 2.0F, var21 + var17 / 2.0F);
            var2.shadow(var20, var21, var16, var17, var17 / 2.0F, 14.0F, 0.0F, 0.0F, 4.0F, 1711276032);
            var2.roundRect(var20, var21, var16, var17, var17 / 2.0F, B0.m32(-233566170));
            var2.roundRectOutline(
               var20, var21, var16, var17, var17 / 2.0F, 1.0F, v.lerp(654311423, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.6F), var4 ? 1.0F : 0.0F)
            );
            var2.circle(var20 + 11.0F, var21 + var17 / 2.0F, 2.5F, var4 ? dev.uwuclient.e7.w.MAGENTA : dev.uwuclient.e7.w.PURPLE);
            var2.text(
               dev.uwuclient.er.o.y.SEMIBOLD, var5, var20 + 18.0F, var21 + var17 / 2.0F, var14, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
            var2.pop();
            var2.popAlpha();
         }
      }
   }

   private void toolbar(s var1, dev.uwuclient.er.w var2, float var3) {
      dev.uwuclient.er.t var4 = dev.uwuclient.er.t.get();
      class_310 var5 = class_310.method_1551();
      float var6 = var4.fromGui(var5.method_22683().method_4502() - 50) - 10.0F;
      float var7 = Math.max(this.freeLeft, 16.0F);
      float var8 = Math.min(this.freeRight, this.width - 16.0F);
      String var9 = "Hand Studio";
      float var10 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var9, 9.5F);
      float var11 = 0.0F;

      for (w.o var15 : (w.o[])((w.o[])EnumValues.values(w.o.class))) {
         var11 += this.chipWidth(var2, var15) + (gapBefore(var15) ? 14 : 5);
      }

      float var32 = 30.0F + var10 + var11 + 8.0F;
      float var33 = this.dock().right() ? Math.min(var8 - var32, (var7 + var8) / 2.0F - var32 / 2.0F) : Math.max(var7, (var7 + var8) / 2.0F - var32 / 2.0F);
      float var34 = var6 - 30.0F;
      if (!this.barPlaced) {
         this.barY.snap(var34 + 14.0F);
         this.barPlaced = true;
      }

      float var35 = this.barY.target(var34).update(dev.uwuclient.ex.t.MENU.dt(var1.dt));
      this.bar[0] = var33;
      this.bar[1] = var35 - 17.0F - 6.0F;
      this.bar[2] = var32;
      this.bar[3] = 53.0F;
      this.hint(var1, var2, var33 + var32 / 2.0F, var35 - 6.0F - 17.0F);
      var2.shadow(var33, var35, var32, 30.0F, 15.0F, 20.0F, 0.0F, 0.0F, 6.0F, 1711276032);
      var2.roundRect(var33, var35, var32, 30.0F, 15.0F, B0.m32(-300872416));
      var2.roundRectOutlineGradient(var33, var35, var32, 30.0F, 15.0F, 1.0F, 90.0F, 788529151, 184549375);
      var2.icon("hand-grab", var33 + 12.0F + 6.0F, var35 + 15.0F, 12.0F, dev.uwuclient.e7.w.PURPLE);
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD, var9, var33 + 12.0F + 12.0F + 6.0F, var35 + 15.0F, 9.5F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      float var16 = var33 + 12.0F + 12.0F + 6.0F + var10;

      for (w.o var20 : (w.o[])((w.o[])EnumValues.values(w.o.class))) {
         float var21 = gapBefore(var20) ? 14.0F : 5.0F;
         if (gapBefore(var20)) {
            var2.rect(var16 + var21 / 2.0F - 0.5F, var35 + 8.0F, 1.0F, 14.0F, 486539263);
         }

         var16 += var21;
         float var22 = this.chipWidth(var2, var20);
         float var23 = 22.0F;
         float var24 = var35 + (30.0F - var23) / 2.0F;
         var20.rect[0] = var16;
         var20.rect[1] = var24;
         var20.rect[2] = var22;
         var20.rect[3] = var23;
         boolean var25 = this.grabbed == null && !var1.masked() && inside(var20.rect, var1.mouseX, var1.mouseY);
         if (var25) {
            var1.claim(var20, s.a.HAND);
         }

         float var26 = var20.hover.target(var25 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         boolean var27 = this.on(var20);
         boolean var28 = var20 == w.o.RESET && this.resetArmed(var1.time);
         if (var28) {
            var2.roundRectGradient(
               var16,
               var24,
               var22,
               var23,
               var23 / 2.0F,
               0.0F,
               v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.85F + 0.15F * var26),
               v.withAlpha(dev.uwuclient.e7.w.PINK, 0.85F + 0.15F * var26)
            );
         } else if (var27) {
            var2.roundRectGradient(
               var16,
               var24,
               var22,
               var23,
               var23 / 2.0F,
               0.0F,
               v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.85F + 0.15F * var26),
               v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.85F + 0.15F * var26)
            );
         } else {
            var2.roundRect(var16, var24, var22, var23, var23 / 2.0F, v.lerp(352321535, 620756991, var26));
         }

         var2.roundRectOutline(var16, var24, var22, var23, var23 / 2.0F, 1.0F, v.lerp(452984831, 1090519039, var26));
         int var29 = !var27 && !var28 ? v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var26) : dev.uwuclient.e7.w.TEXT;
         String var30 = var20 == w.o.SWING && B0.m179() ? "pause" : var20.icon;
         if (var20.label == null) {
            var2.icon(var30, var16 + var22 / 2.0F, var24 + var23 / 2.0F, 12.0F, var29);
         } else {
            String var31 = var28 ? "Confirm" : var20.label;
            var2.icon(
               var30,
               var16 + 11.0F + 5.5F,
               var24 + var23 / 2.0F,
               11.0F,
               var20 == w.o.DONE ? v.lerp(dev.uwuclient.e7.w.PURPLE, dev.uwuclient.e7.w.TEXT, var26) : var29
            );
            var2.text(dev.uwuclient.er.o.y.MEDIUM, var31, var16 + 11.0F + 11.0F + 5.0F, var24 + var23 / 2.0F, 8.8F, var29, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         }

         var16 += var22;
      }
   }

   private static boolean gapBefore(w.o var0) {
      return var0 == w.o.SWING || var0 == w.o.HELD || var0 == w.o.RESET;
   }

   private float chipWidth(dev.uwuclient.er.w var1, w.o var2) {
      if (var2.label == null) {
         return 26.0F;
      } else {
         String var3 = var2 == w.o.RESET && this.resetArmed(dev.uwuclient.er.t.get().time()) ? "Confirm" : var2.label;
         return 27.0F + var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var3, 8.8F) + 11.0F;
      }
   }

   private boolean on(w.o var1) {
      return switch (var1) {
         case SWING -> B0.m179();
         case WALK -> B0.m180();
         default -> var1.shown() == this.shown;
      };
   }

   private boolean resetArmed(float var1) {
      return var1 - this.resetArmedAt < 2.5F;
   }

   private void hint(s var1, dev.uwuclient.er.w var2, float var3, float var4) {
      String var5 = this.hintText(var1.time);
      if (!var5.equals(this.hint)) {
         this.previousHint = this.hint;
         this.hint = var5;
         this.hintChangedAt = var1.time;
      }

      float var6 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, this.hint, 7.8F) + 22.0F;
      float var7 = this.hintW.value() <= 0.0F ? this.hintW.snap(var6).value() : this.hintW.target(var6).update(var1.dt);
      float var8 = var3 - var7 / 2.0F;
      float var9 = dev.uwuclient.ex.s.STANDARD.apply(Math.max(0.0F, Math.min(1.0F, (var1.time - this.hintChangedAt) / 0.22F)));
      float var10 = var4 + 8.5F;
      var2.roundRect(var8, var4, var7, 17.0F, 8.5F, B0.m32(-703525600));
      var2.roundRectOutline(var8, var4, var7, 17.0F, 8.5F, 1.0F, 452984831);
      var2.pushClip(var8, var4, var7, 17.0F, 8.5F);
      if (var9 < 1.0F && !this.previousHint.isEmpty()) {
         var2.pushAlpha(1.0F - var9);
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM, this.previousHint, var3, var10 - 5.0F * var9, 7.8F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE
         );
         var2.popAlpha();
      }

      var2.pushAlpha(var9);
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM, this.hint, var3, var10 + 5.0F * (1.0F - var9), 7.8F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popAlpha();
      var2.popClip();
   }

   private String hintText(float var1) {
      if (this.resetArmed(var1)) {
         return "Click again to put " + this.handName(this.editedHand()).toLowerCase(Locale.ROOT) + " back where Minecraft holds it";
      } else if (this.grabbed != null && this.moved) {
         return switch (this.grabButton) {
            case 0 -> "Near where Minecraft holds it, it settles there  ·  Hold Alt to place it freely";
            default -> alt() ? "Turning freely" : (shift() ? "Rolling  ·  Let go of Shift to turn" : "Turning  ·  Hold Shift to roll");
         };
      } else if (this.hovered != null) {
         return "Drag to move  ·  Right-drag to turn  ·  Scroll to resize  ·  Double-click to reset";
      } else if (this.hullPoints[0] < 3 && this.hullPoints[1] < 3) {
         return "Your hand is out of view: pick something to hold below";
      } else {
         return !this.module.switchedOn()
            ? "Hand Movement is off: turn it on to use this in game"
            : "Point at your hand, then drag it where you like it  ·  Space to hit";
      }
   }

   @Override
   public boolean mouseDown(float var1, float var2, int var3) {
      if (!open) {
         return false;
      } else if (inside(this.bar, var1, var2)) {
         if (var3 == 0) {
            this.click(var1, var2);
         }

         return true;
      } else {
         class_1268 var4 = this.free(var1) ? this.handAt(var1, var2) : null;
         if (var4 != null && var3 <= 1) {
            if (!this.module.mirror.enabled()) {
               this.module.editing.set(var4 == class_1268.field_5808 ? "Main hand" : "Off hand");
            }

            long var5 = System.currentTimeMillis();
            if (var3 == 0 && this.lastClickHand == var4 && var5 - this.lastClick < 320L) {
               this.lastClickHand = null;
               this.placement(var4).reset();
               this.readout = "Back where Minecraft holds it";
               this.readoutAt = dev.uwuclient.er.t.get().time();
               this.pop.snap(0.0F).impulse(10.0F);
               B0.m47(dev.uwuclient.or.h.SELECT, 1.0F, 0.7F);
               return true;
            } else {
               this.lastClick = var5;
               this.lastClickHand = var4;
               this.grabbed = var4;
               this.grabButton = var3;
               this.lastX = this.downX = var1;
               this.lastY = this.downY = var2;
               this.moved = false;
               q.v var7 = this.placement(var4);
               this.rawA = var3 == 0 ? var7.x.get() : (shift() ? var7.roll.get() : var7.yaw.get());
               this.rawB = var3 == 0 ? var7.y.get() : var7.pitch.get();
               this.snapA = this.snapB = false;
               B0.m47(dev.uwuclient.or.h.CLICK, 1.05F, 0.8F);
               return true;
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public void mouseDrag(float var1, float var2) {
      class_1268 var3 = this.grabbed;
      if (var3 != null) {
         float var4 = var1 - this.lastX;
         float var5 = var2 - this.lastY;
         this.lastX = var1;
         this.lastY = var2;
         if (this.moved || !(Math.hypot(var1 - this.downX, var2 - this.downY) < 2.0)) {
            this.moved = true;
            q.v var6 = this.placement(var3);
            int var7 = side(var3);
            if (this.grabButton == 0) {
               float[] var8 = B0.m178(var3);
               float var9 = 0.72F + var8[2];
               double var10 = var9 * Math.tan(Math.toRadians(k.fov()) / 2.0) / (this.height / 2.0F);
               this.rawA += var7 * var4 * var10;
               this.rawB -= var5 * var10;
               this.snapA = this.settle(var6.x, this.rawA, 0.015, this.snapA);
               this.snapB = this.settle(var6.y, this.rawB, 0.015, this.snapB);
               this.readout = "Sideways " + var6.x.display() + "   Height " + var6.y.display();
            } else if (shift()) {
               this.rawA += var7 * var4 * 0.45;
               this.snapA = this.settle(var6.roll, this.rawA, 2.5, this.snapA);
               this.readout = "Roll " + var6.roll.display();
            } else {
               this.rawA += var7 * var4 * 0.45;
               this.rawB += var5 * 0.45;
               this.snapA = this.settle(var6.yaw, this.rawA, 2.5, this.snapA);
               this.snapB = this.settle(var6.pitch, this.rawB, 2.5, this.snapB);
               this.readout = "Turn " + var6.yaw.display() + "   Tilt " + var6.pitch.display();
            }

            this.readoutAt = dev.uwuclient.er.t.get().time();
         }
      }
   }

   private boolean settle(dev.uwuclient.eb.k.t var1, double var2, double var4, boolean var6) {
      boolean var7 = !alt() && Math.abs(var2) < var4;
      var1.set(var7 ? 0.0 : var2);
      if (var7 && !var6) {
         B0.m47(dev.uwuclient.or.h.ORBIT_TICK, 1.1F, 0.6F);
      }

      return var7;
   }

   @Override
   public void mouseUp(float var1, float var2, int var3) {
      if (this.grabbed != null && this.moved) {
         B0.m92(dev.uwuclient.or.h.TAB, 0.95F);
      }

      this.grabbed = null;
   }

   @Override
   public boolean scroll(float var1, float var2, double var3) {
      if (open && var3 != 0.0 && this.free(var1)) {
         class_1268 var5 = this.handAt(var1, var2);
         if (var5 == null) {
            var5 = this.editedHand();
         }

         q.v var6 = this.placement(var5);
         int var7 = var3 > 0.0 ? 1 : -1;
         dev.uwuclient.eb.k.t var8 = shift() ? var6.z : var6.size;
         double var9 = var8.get();
         var8.set(var9 + (shift() ? -0.02 : 0.05) * var7);
         if (var8.get() == var9) {
            B0.m47(dev.uwuclient.or.h.DENY, 1.0F, 0.6F);
            return true;
         } else {
            this.readout = (shift() ? "Depth " : "Size ") + var8.display();
            this.readoutAt = dev.uwuclient.er.t.get().time();
            this.pop.snap(0.0F).impulse(12.0F);
            B0.m92(dev.uwuclient.or.h.SLIDER_TICK, 0.8F + 0.5F * (float)var8.normalized());
            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean keyPressed(int var1) {
      if (!open) {
         return false;
      } else {
         q.v var2 = this.placement(this.editedHand());
         double var3 = shift() ? 0.05 : 0.01;
         switch (var1) {
            case 32:
               B0.m181();
               return true;
            case 262:
               nudge(var2.x, var3 * side(this.editedHand()));
               break;
            case 263:
               nudge(var2.x, -var3 * side(this.editedHand()));
               break;
            case 264:
               nudge(var2.y, -var3);
               break;
            case 265:
               nudge(var2.y, var3);
               break;
            default:
               return false;
         }

         this.readout = "Sideways " + var2.x.display() + "   Height " + var2.y.display();
         this.readoutAt = dev.uwuclient.er.t.get().time();
         return true;
      }
   }

   private static void nudge(dev.uwuclient.eb.k.t var0, double var1) {
      var0.set(var0.get() + var1);
      B0.m47(dev.uwuclient.or.h.SLIDER_TICK, 0.8F + 0.5F * (float)var0.normalized(), 0.7F);
   }

   private void click(float var1, float var2) {
      for (w.o var6 : (w.o[])((w.o[])EnumValues.values(w.o.class))) {
         if (inside(var6.rect, var1, var2)) {
            float var7 = dev.uwuclient.er.t.get().time();
            switch (var6) {
               case SWING:
                  B0.m176(!B0.m179());
                  B0.m37(B0.m179() ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
                  break;
               case WALK:
                  B0.m177(!B0.m180());
                  B0.m37(B0.m180() ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
                  break;
               case HELD:
               case SWORD:
               case PICKAXE:
               case AXE:
               case BLOCK:
               case HAND:
               default:
                  w.j var8 = var6.shown();
                  if (var8 != null && var8 != this.shown) {
                     this.shown = var8;
                     B0.m175(var8.stack());
                     B0.m47(dev.uwuclient.or.h.SELECT, 1.1F, 0.7F);
                  }
                  break;
               case RESET:
                  if (this.resetArmed(var7)) {
                     this.resetArmedAt = -10.0F;
                     this.placement(this.editedHand()).reset();
                     B0.m37(dev.uwuclient.or.h.COLLAPSE);
                  } else {
                     this.resetArmedAt = var7;
                     B0.m92(dev.uwuclient.or.h.TAB, 1.15F);
                  }
                  break;
               case DONE:
                  this.closeRequested = true;
                  B0.m37(dev.uwuclient.or.h.CLICK);
            }

            return;
         }
      }
   }

   public void devDrag(float var1, float var2, int var3, boolean var4) {
      int var5 = this.hullPoints[0];
      if (var5 >= 3) {
         float var6 = 0.0F;
         float var7 = 0.0F;

         for (int var8 = 0; var8 < var5; var8++) {
            var6 += this.hulls[0][var8 * 2];
            var7 += this.hulls[0][var8 * 2 + 1];
         }

         var6 = Math.max(this.freeLeft + 4.0F, Math.min(var6 / var5, this.freeRight - 4.0F));
         var7 /= var5;
         if (this.mouseDown(var6, var7, var3)) {
            for (int var11 = 1; var11 <= 10; var11++) {
               this.mouseDrag(var6 + var1 * var11 / 10.0F, var7 + var2 * var11 / 10.0F);
            }

            if (!var4) {
               this.mouseUp(var6 + var1, var7 + var2, var3);
            }
         }
      }
   }

   public void devScroll(int var1) {
      float var2 = side(class_1268.field_5808) > 0 ? this.width - 60.0F : 60.0F;

      for (int var3 = 0; var3 < Math.abs(var1); var3++) {
         this.scroll(var2, this.height - 120.0F, Integer.signum(var1));
      }
   }

   public void devChip(String var1) {
      w.o var2 = w.o.valueOf(var1.toUpperCase(Locale.ROOT));
      if (var2.rect[2] > 0.0F) {
         this.click(var2.rect[0] + var2.rect[2] / 2.0F, var2.rect[1] + var2.rect[3] / 2.0F);
      }
   }

   private boolean free(float var1) {
      return var1 >= this.freeLeft && var1 <= this.freeRight;
   }

   private class_1268 handAt(float var1, float var2) {
      class_1268 var3 = null;
      float var4 = 10.0F;

      for (class_1268 var8 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
         int var9 = index(var8);
         float var10 = distance(this.hulls[var9], this.hullPoints[var9], var1, var2);
         if (var10 < var4) {
            var4 = var10;
            var3 = var8;
         }
      }

      return var3;
   }

   private static float distance(float[] var0, int var1, float var2, float var3) {
      if (var1 < 3) {
         return Float.MAX_VALUE;
      } else {
         boolean var4 = true;
         float var5 = 0.0F;
         float var6 = Float.MAX_VALUE;

         for (int var7 = 0; var7 < var1; var7++) {
            int var8 = (var7 + 1) % var1;
            float var9 = var0[var7 * 2];
            float var10 = var0[var7 * 2 + 1];
            float var11 = var0[var8 * 2];
            float var12 = var0[var8 * 2 + 1];
            float var13 = (var11 - var9) * (var3 - var10) - (var12 - var10) * (var2 - var9);
            if (var13 != 0.0F) {
               if (var5 == 0.0F) {
                  var5 = Math.signum(var13);
               } else if (Math.signum(var13) != var5) {
                  var4 = false;
               }
            }

            float var14 = var11 - var9;
            float var15 = var12 - var10;
            float var16 = Math.clamp(((var2 - var9) * var14 + (var3 - var10) * var15) / Math.max(1.0E-6F, var14 * var14 + var15 * var15), 0.0F, 1.0F);
            var6 = Math.min(var6, (float)Math.hypot(var2 - (var9 + var14 * var16), var3 - (var10 + var15 * var16)));
         }

         return var4 ? 0.0F : var6;
      }
   }

   private q.v placement(class_1268 var1) {
      return var1 != class_1268.field_5808 && !this.module.mirror.enabled() ? this.module.off : this.module.main;
   }

   private class_1268 editedHand() {
      return !this.module.mirror.enabled() && !this.module.editing.is("Main hand") ? class_1268.field_5810 : class_1268.field_5808;
   }

   private String handName(class_1268 var1) {
      if (this.module.mirror.enabled()) {
         return "Both hands";
      } else {
         return var1 == class_1268.field_5808 ? "Main hand" : "Off hand";
      }
   }

   private static int side(class_1268 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      class_1306 var2 = var1 != null ? var1.method_6068() : class_1306.field_6183;
      class_1306 var3 = var0 == class_1268.field_5808 ? var2 : var2.method_5928();
      return var3 == class_1306.field_6183 ? 1 : -1;
   }

   private static int index(class_1268 var0) {
      return var0 == class_1268.field_5808 ? 0 : 1;
   }

   private static boolean shift() {
      class_1041 var0 = class_310.method_1551().method_22683();
      return class_3675.method_15987(var0, 340) || class_3675.method_15987(var0, 344);
   }

   private static boolean alt() {
      class_1041 var0 = class_310.method_1551().method_22683();
      return class_3675.method_15987(var0, 342) || class_3675.method_15987(var0, 346);
   }

   private static boolean inside(float[] var0, float var1, float var2) {
      return var0[2] > 0.0F && var1 >= var0[0] && var1 <= var0[0] + var0[2] && var2 >= var0[1] && var2 <= var0[1] + var0[3];
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static enum j {
      HELD("Held", "hand-grab", null),
      SWORD("Sword", "sword", class_1802.field_8802),
      PICKAXE("Pickaxe", "pickaxe", class_1802.field_8377),
      AXE("Axe", "axe", class_1802.field_8556),
      BLOCK("Block", "box", class_1802.field_27064),
      HAND("Hand", "hand", class_1802.field_8162);

      final String label;
      final String icon;
      final class_1792 item;

      private j(String var3, String var4, class_1792 var5) {
         this.label = var3;
         this.icon = var4;
         this.item = var5;
      }

      class_1799 stack() {
         return this.item == null ? null : (this.item == class_1802.field_8162 ? class_1799.field_8037 : new class_1799(this.item));
      }
   }

   private static enum o {
      SWING("Swing", "play"),
      WALK("Walk", "footprints"),
      HELD(null, "hand-grab"),
      SWORD(null, "sword"),
      PICKAXE(null, "pickaxe"),
      AXE(null, "axe"),
      BLOCK(null, "box"),
      HAND(null, "hand"),
      RESET("Reset", "rotate-ccw"),
      DONE("Done", "check");

      final String label;
      final String icon;
      final float[] rect = new float[4];
      final z hover = z.smooth(0.0F);

      private o(String var3, String var4) {
         this.label = var3;
         this.icon = var4;
      }

      w.j shown() {
         return switch (this) {
            case HELD -> w.j.HELD;
            case SWORD -> w.j.SWORD;
            case PICKAXE -> w.j.PICKAXE;
            case AXE -> w.j.AXE;
            case BLOCK -> w.j.BLOCK;
            case HAND -> w.j.HAND;
            default -> null;
         };
      }
   }
}
