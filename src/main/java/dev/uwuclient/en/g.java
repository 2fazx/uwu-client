package dev.uwuclient.en;

import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ok.x;
import dev.uwuclient.opt.EnumValues;
import java.util.Locale;
import net.minecraft.class_8685;

public final class g {
   private static final int LILAC = -4222985;
   private static final float TOP = 36.0F;
   private static final float STAGE = 268.0F;
   private static final float GAP = 12.0F;
   private static final float CARD = 96.0F;
   private static final float CARD_GAP = 7.0F;
   private static final float FOOT = 34.0F;
   public static final float HEIGHT = 446.0F;
   private static final f[] DESIGNS = (f[])((f[])EnumValues.values(f.class));
   private static final float BODY = 32.0F;
   private static final float GRAB = 16.0F;
   private final a module;
   private final z[] hovers = new z[DESIGNS.length + 1];
   private final z knobHover = z.smooth(0.0F);
   private final z knobHeld = z.smooth(0.0F);
   private final z knobShown = z.smooth(0.0F);
   private final x.n pose = new x.n();
   private final u stage = new u();
   private final u cards = new u();
   private final t rig = new t();
   private final t.u in = new t.u();
   private final h.j cardRigs = new h.j();
   private final float[] tip = new float[3];
   private final float[] shoulder = new float[3];
   private final float[] screen = new float[2];
   private final float[] from = new float[2];
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;
   private boolean dragging;
   private boolean knobKnown;
   private float knobX;
   private float knobY;
   private float rootX;
   private float rootY;
   private boolean rightWing;
   private f hovered;
   private static g last;

   public g(a var1) {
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
      last = this;
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      dev.uwuclient.er.w var7 = var1.canvas;
      f var8 = this.module.selected();
      f var9 = this.hovered != null ? this.hovered : var8;
      if (this.hovered != null) {
         e.tryOn(this.hovered);
      }

      dev.uwuclient.en.w.prepare();
      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var7.text(
         dev.uwuclient.er.o.y.REGULAR,
         "Drag a wingtip to size them",
         var2 + var4,
         var3 + 12.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.RIGHT,
         dev.uwuclient.er.o.z.TOP
      );
      this.stage(var1, var7, var2, var3 + 36.0F, var4, var9, var6);
      float var10 = (var4 - (DESIGNS.length - 1) * 7.0F) / DESIGNS.length;
      float var11 = var3 + 36.0F + 268.0F + 12.0F;
      f var12 = null;
      int var13 = this.module.colour.get();
      float var14 = this.module.glow.get().floatValue();

      for (int var15 = 0; var15 < DESIGNS.length; var15++) {
         f var16 = DESIGNS[var15];
         float var17 = var2 + var15 * (var10 + 7.0F);
         boolean var18 = this.interactive && !this.dragging && var1.hover(this.hovers[var15], var17, var11, var10, 96.0F, s.a.HAND);
         float var19 = this.hovers[var15].target(var18 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         if (var18) {
            var12 = var16;
         }

         boolean var20 = var16 == var8;
         var7.roundRect(var17, var11, var10, 96.0F, 10.0F, v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var20 ? 0.1F : 0.025F) + var19 * 0.04F));
         var7.roundRectOutline(var17, var11, var10, 96.0F, 10.0F, var20 ? 1.3F : 1.0F, v.withAlpha(B0.m32(-4222985), var20 ? 0.72F : 0.12F + var19 * 0.2F));
         float var21 = 58.0F;
         float var22 = var17 + var10 / 2.0F;
         var7.glowCircle(var22, var11 + var21 * 0.5F + 4.0F, var10 * 0.28F, var10 * 0.55F, v.withAlpha(var13, 0.08F + 0.12F * var19 + (var20 ? 0.06F : 0.0F)));
         t var23 = this.cardRigs.step(var16, var19, this.time);
         this.cards.build(var16, var23.left, var23.right, 1.0F, var13, var14 * 0.8F, 0.0F, var23.time());
         this.cards.card(var7, var16, var17 + 3.0F, var11 + 4.0F, var10 - 6.0F, var21, var19, this.time);
         var7.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var16.label,
            var22,
            var11 + 96.0F - 26.0F,
            11.0F,
            var10 - 10.0F,
            var20 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var19),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var7.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var16.family.toUpperCase(Locale.ROOT),
            var22,
            var11 + 96.0F - 12.0F,
            7.2F,
            var10 - 10.0F,
            v.lerp(dev.uwuclient.e7.w.TEXT_3, var13, 0.35F + 0.4F * Math.max(var19, var20 ? 1.0F : 0.0F)),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var20) {
            var7.circle(var17 + var10 - 11.0F, var11 + 11.0F, 5.5F, B0.m32(-4222985));
            var7.icon("check", var17 + var10 - 11.0F, var11 + 11.0F, 8.0F, dev.uwuclient.e7.w.BG_1);
         }
      }

      this.hovered = var12;
      float var24 = var3 + 446.0F - 17.0F;
      var7.circle(var2 + 3.0F, var24, 2.5F, var13);
      var7.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var9.description,
         var2 + 14.0F,
         var24,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void stage(s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, f var6, float var7) {
      var2.roundRectGradient(var3, var4, var5, 268.0F, 12.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
      var2.roundRectOutline(var3, var4, var5, 268.0F, 12.0F, 1.0F, B0.m32(633708021));
      var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 266.0F, 11.0F);
      float var8 = var3 + var5 / 2.0F;
      float var9 = 18.0F;
      float var10 = var4 + 268.0F - var9;
      float var11 = Math.min(3.8525F, var5 / 118.0F);
      int var12 = this.module.colour.get();
      var2.glowCircle(var8, var10 - 32.0F * var11 * 0.62F, 32.0F * var11 * 0.3F, 32.0F * var11 * 1.1F, v.withAlpha(var12, 0.16F));

      for (int var13 = 0; var13 < 16; var13++) {
         float var14 = var3 + 14.0F + hash(var13 * 3) * (var5 - 28.0F);
         float var15 = var4 + 8.0F + hash(var13 * 3 + 1) * 209.04F;
         float var16 = 0.5F + 0.5F * (float)Math.sin(this.time * (0.7F + hash(var13 * 3 + 2)) + var13);
         var2.circle(var14, var15, 0.6F + hash(var13 * 7) * 0.7F, v.withAlpha(-1, 0.08F + 0.25F * var16));
      }

      var2.push();
      var2.translate(var8, var10);
      var2.scale(1.0F, 0.24F);
      var2.softCircle(0.0F, 0.0F, var5 * 0.16F, var5 * 0.12F, -1341979384);
      var2.ring(0.0F, 0.0F, var5 * 0.26F, 0.8F, v.withAlpha(B0.m32(-4222985), 0.2F));
      var2.pop();
      boolean var21 = this.interactive && this.knobKnown && (this.dragging || var1.insideCircle(this.knobX, this.knobY, 16.0F));
      if (var21) {
         var1.claim(this.knobHover, s.a.MOVE);
      }

      boolean var22 = this.interactive && !var21 && !this.dragging && var1.hover(this.hovers[this.hovers.length - 1], var3, var4, var5, 268.0F, s.a.HAND);
      float var23 = this.hovers[this.hovers.length - 1].target(var22 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      t.u var24 = this.in;
      var24.dt = var7;
      var24.restOpen = true;
      var24.kind = var6.kind;
      var24.ground = true;
      if (this.dragging) {
         this.rig.act(t.b.SPREAD, 0.3F);
      }

      if (var7 > 0.0F) {
         this.rig.update(var24);
      }

      class_8685 var17 = dev.uwuclient.ok.t.skin();
      boolean var18 = var17 != null && var17.comp_1627() != null;
      this.stage
         .build(var6, this.rig.left, this.rig.right, this.module.size(), var12, this.module.glow.get().floatValue(), var18 ? 1.0F : 0.0F, this.rig.time());
      float var19 = 0.12F * (float)Math.sin(this.time * 0.35F);
      this.pose.yaw = (float) Math.PI + var19;
      this.pose.time = this.time;
      this.pose.headYaw = 0.15F * (float)Math.sin(this.time * 0.45F);
      this.pose.headPitch = 0.05F;
      this.pose.capeLean = 8.0F;
      boolean var20 = var17 != null
         && dev.uwuclient.ok.x.draw(var2, var17, this.pose, var3, var4, var5, 268.0F, var11, var9, 1.0F, var23 * 0.5F, this.time, this.stage);
      this.knob(var2, var1, var20, var4, var7, var21);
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
         "Click and they beat",
         var8,
         var4 + 268.0F - 9.0F,
         9.0F,
         var23 > 0.5F ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popClip();
   }

   private void knob(dev.uwuclient.er.w var1, s var2, boolean var3, float var4, float var5, boolean var6) {
      this.knobKnown = false;
      if (var3) {
         float var7 = -Float.MAX_VALUE;

         for (int var8 = 0; var8 < 2; var8++) {
            this.stage.tip(var8 == 1, this.tip, this.shoulder);
            if (dev.uwuclient.ok.x.toCanvas(this.tip[0], this.tip[1], this.tip[2], this.screen)
               && dev.uwuclient.ok.x.toCanvas(this.shoulder[0], this.shoulder[1], this.shoulder[2], this.from)
               && this.screen[0] > var7) {
               var7 = this.screen[0];
               this.knobX = this.screen[0];
               this.knobY = this.screen[1];
               this.rootX = this.from[0];
               this.rootY = this.from[1];
               this.rightWing = var8 == 1;
               this.knobKnown = true;
            }
         }
      }

      float var23 = this.knobShown.target(this.knobKnown && this.interactive ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.MENU.dt(var5));
      float var24 = this.knobHover.target(var6 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var5));
      float var9 = this.knobHeld.target(this.dragging ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var5));
      if (this.knobKnown && !(var23 < 0.01F)) {
         int var10 = B0.m49();
         var1.pushAlpha(var23);
         float var11 = 0.25F + 0.75F * Math.max(var24, var9);
         var1.line(this.rootX, this.rootY, this.knobX, this.knobY, 1.4F, v.withAlpha(var10, 0.0F), v.withAlpha(v.lerp(var10, -1, 0.3F), 0.35F + 0.4F * var11));
         float var12 = 6.5F * (1.0F + 0.22F * var24 + 0.16F * var9);
         var1.glowCircle(this.knobX, this.knobY, var12, var12 * 3.2F, v.withAlpha(var10, 0.22F + 0.25F * Math.max(var24, var9)));
         var1.circle(this.knobX, this.knobY + 1.2F, var12 + 1.0F, 1426063360);
         var1.circle(this.knobX, this.knobY, var12, v.lerp(var10, -1, 0.2F + 0.2F * var24));
         var1.circle(this.knobX, this.knobY, var12 * 0.42F, -1);
         var1.ring(this.knobX, this.knobY, var12, 1.3F, v.withAlpha(-1, 0.7F + 0.3F * var24));
         float var13 = Math.max(var24, var9);
         if (var13 > 0.01F) {
            dev.uwuclient.eb.k.t var14 = this.module.size;
            String var15 = "Size";
            String var16 = var14.display();
            float var17 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var15, 10.5F);
            float var18 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var16, 12.0F);
            float var19 = var17 + var18 + 30.0F;
            float var20 = 26.0F;
            float var21 = this.knobX + 16.0F + var19 > this.x + this.w - 6.0F ? this.knobX - 16.0F - var19 : this.knobX + 16.0F;
            float var22 = Math.max(var4 + 6.0F, this.knobY - var20 - 10.0F);
            var1.pushAlpha(var13);
            var1.shadow(var21, var22, var19, var20, var20 / 2.0F, 14.0F, 1426063360);
            var1.roundRect(var21, var22, var19, var20, var20 / 2.0F, v.withAlpha(-15725538, 0.86F));
            var1.roundRectOutline(var21, var22, var19, var20, var20 / 2.0F, 1.0F, v.withAlpha(var10, 0.5F));
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM, var15, var21 + 12.0F, var22 + var20 / 2.0F, 10.5F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var16,
               var21 + 18.0F + var17,
               var22 + var20 / 2.0F,
               12.0F,
               dev.uwuclient.e7.w.TEXT,
               b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.popAlpha();
         }

         var1.popAlpha();
      }
   }

   private void flap() {
      this.rig.act(t.b.FLAP, 1.3F);
      e.rig().act(t.b.FLAP, 1.3F);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         if (this.knobKnown && var4 >= 36.0F && var4 < 304.0F) {
            float var5 = var1 - this.knobX;
            float var6 = var2 - this.knobY;
            if (var5 * var5 + var6 * var6 <= 256.0F) {
               this.dragging = true;
               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            }
         }

         if (var4 >= 36.0F && var4 < 304.0F) {
            this.flap();
            B0.m37(dev.uwuclient.or.h.CLICK);
            return true;
         } else {
            float var8 = 316.0F;
            float var9 = (this.w - (DESIGNS.length - 1) * 7.0F) / DESIGNS.length;
            int var7 = (int)((var1 - this.x) / (var9 + 7.0F));
            if (!(var4 < var8) && !(var4 >= var8 + 96.0F) && var7 < DESIGNS.length && !(var1 - this.x - var7 * (var9 + 7.0F) > var9)) {
               if (this.module.selected() != DESIGNS[var7]) {
                  this.module.design.set(DESIGNS[var7].label);
               }

               this.flap();
               B0.m37(dev.uwuclient.or.h.SELECT);
               return true;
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
         dev.uwuclient.eb.k.t var3 = this.module.size;
         float var4 = this.module.size();
         this.stage.tip(this.rightWing, this.tip, this.shoulder);
         double var5 = var3.min();
         double var7 = var3.max();
         double var9 = var4;
         double var11 = Double.MAX_VALUE;
         byte var13 = 96;

         for (int var14 = 0; var14 <= var13; var14++) {
            double var15 = var5 + (var7 - var5) * var14 / var13;
            double var17 = this.distance((float)var15 / var4, var1, var2);
            if (var17 < var11) {
               var11 = var17;
               var9 = var15;
            }
         }

         var9 = Math.round(var9 / 0.01) * 0.01;
         var9 = Math.max(var5, Math.min(var7, var9));
         if (Math.abs(var9 - var3.get()) > 1.0E-6) {
            var3.set(var9);
         }
      }
   }

   private double distance(float var1, float var2, float var3) {
      float var4 = this.shoulder[0] + (this.tip[0] - this.shoulder[0]) * var1;
      float var5 = this.shoulder[1] + (this.tip[1] - this.shoulder[1]) * var1;
      float var6 = this.shoulder[2] + (this.tip[2] - this.shoulder[2]) * var1;
      if (!dev.uwuclient.ok.x.toCanvas(var4, var5, var6, this.screen)) {
         return Double.MAX_VALUE;
      } else {
         double var7 = this.screen[0] - var2;
         double var9 = this.screen[1] - var3;
         return var7 * var7 + var9 * var9;
      }
   }

   public void mouseUp() {
      this.dragging = false;
   }

   static void dev(String[] var0) {
      g var1 = last;
      if (var1 == null) {
         qo.LOGGER.info("Wings: no wardrobe drawn yet");
      } else {
         String var2 = var0[0];
         switch (var2) {
            case "grab":
               var1.mouseDown(var1.knobX, var1.knobY, 0);
               break;
            case "drag":
               float var4 = Float.parseFloat(var0[1]);
               var1.mouseDrag(var1.rootX + (var1.knobX - var1.rootX) * var4, var1.rootY + (var1.knobY - var1.rootY) * var4);
               break;
            case "let":
               var1.mouseUp();
         }

         qo.LOGGER
            .info(
               "Wings: wardrobe knob known {} held {} at {} {} shoulder {} {} ({} wing) size {}",
               new Object[]{
                  var1.knobKnown, var1.dragging, var1.knobX, var1.knobY, var1.rootX, var1.rootY, var1.rightWing ? "right" : "left", var1.module.size()
               }
            );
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
