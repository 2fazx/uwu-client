package dev.uwuclient.os;

import dev.uwuclient.loader.api.winter.B0;

final class v {
   static final float HEIGHT = 68.0F;
   private static final float THUMB = 44.0F;
   private final q.z look = new q.z();
   private final o.j save = new o.j();
   private final o.j revert = new o.j();
   private final o.j saveAsNew = new o.j();
   private final dev.uwuclient.ex.z changed = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z morph = dev.uwuclient.ex.z.smooth(1.0F);
   private final Object key = new Object();
   private y from;
   private y to;
   private boolean overName;
   private float x;
   private float y;
   private float w;
   private float savedAt = -100.0F;

   void saved(float var1) {
      this.savedAt = var1;
   }

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5, boolean var6) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      dev.uwuclient.er.w var7 = var1.canvas;
      y var8 = i.active();
      int var9 = var8 == null ? 0 : i.unsavedChanges();
      if (var5 < 0.5F) {
         this.changed.snap(var9 > 0 ? 1.0F : 0.0F);
      }

      float var10 = this.changed.target(var9 > 0 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      if (this.to != var8) {
         this.from = this.to;
         this.to = var8;
         this.morph.snap(0.0F).target(1.0F);
      }

      float var11 = this.morph.update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      B0.m33(var7, var2, var3, var4, 68.0F, 20.0F, 0.25F, 0.12F + 0.38F * var10);
      float var12 = var3 + 34.0F;
      float var13 = var2 + 12.0F;
      this.overName = var6 && var8 != null && var1.hover(this.key, var2, var3, Math.min(var4 * 0.5F, 420.0F), 68.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var14 = this.hover.target(this.overName ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      if (var8 != null) {
         this.thumb(var1, var7, var8, var13, var12 - 22.0F, var14);
      } else {
         var7.roundRect(var13, var12 - 22.0F, 44.0F, 44.0F, 13.0F, 285212671);
         var7.roundRectOutline(var13, var12 - 22.0F, 44.0F, 44.0F, 13.0F, 1.0F, 486539263);
         var7.icon("layers", var13 + 22.0F, var12, 19.0F, dev.uwuclient.e7.w.TEXT_2);
      }

      float var15 = var13 + 44.0F + 14.0F;
      float var16 = Math.min(var4 * 0.42F, 380.0F);
      float var17 = Math.min(1.0F, var11 * 1.4F);
      if (this.from != this.to && var17 < 1.0F) {
         this.name(var7, this.from, var15, var12 - 9.0F - var17 * 6.0F, var16, 1.0F - var17);
      }

      this.name(var7, var8, var15, var12 - 9.0F + (1.0F - var17) * 6.0F, var16, var17);
      String var18;
      if (var8 == null) {
         var18 = "Not saved as a config yet";
      } else if (var9 > 0) {
         var18 = B0.m50("In use") + "  ·  " + B0.m50(var9 + (var9 == 1 ? " change not saved" : " changes not saved"));
      } else {
         var18 = B0.m50("In use") + "  ·  " + B0.m50(o.modules(var8.moduleCount()));
      }

      float var19 = var12 + 11.0F;
      if (var8 != null && var9 > 0) {
         var7.circle(var15 + 3.0F, var19, 2.8F, dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), var10));
         var15 += 12.0F * var10;
      }

      var7.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, var18, 11.5F, var16, 0.0F),
         var15,
         var19,
         11.5F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, B0.m32(-1783297), 0.7F), var10),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var20 = var2 + var4 - 14.0F;
      if (var8 == null) {
         this.revert.shown = false;
         this.saveAsNew.shown = false;
         float var27 = o.j.width(var7, "save", "Save as config", 36.0F);
         this.save.render(var1, var20 - var27, var12, 36.0F, "save", "Save as config", o.u.PRIMARY, var6);
      } else {
         if (var10 < 0.99F) {
            var7.pushAlpha(1.0F - var10);
            boolean var21 = var1.time - this.savedAt < 2.2F;
            String var22 = var21 ? "Saved" : "Everything saved";
            float var23 = var7.textWidth(dev.uwuclient.er.o.y.MEDIUM, var22, 12.0F);
            var7.icon("circle-check", var20 - var23 - 12.0F, var12, 14.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), 0.9F));
            var7.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var22,
               var20,
               var12,
               12.0F,
               dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, B0.m32(-1783297), var21 ? 1.0F : 0.55F),
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var7.popAlpha();
         }

         if (var10 > 0.01F) {
            var7.pushAlpha(var10);
            var7.push();
            var7.translate((1.0F - var10) * 10.0F, 0.0F);
            boolean var26 = var6 && var10 > 0.6F;
            float var28 = o.j.width(var7, "save", "Save", 36.0F);
            float var29 = var20 - var28;
            this.save.render(var1, var29, var12, 36.0F, "save", "Save", o.u.PRIMARY, var26);
            float var24 = o.j.width(var7, "rotate-ccw", "Undo changes", 36.0F);
            var29 -= 8.0F + var24;
            this.revert.render(var1, var29, var12, 36.0F, "rotate-ccw", "Undo changes", o.u.QUIET, var26);
            float var25 = o.j.width(var7, "copy-plus", "Save as new", 36.0F);
            var29 -= 4.0F + var25;
            if (var29 > var2 + 14.0F + 44.0F + 14.0F + var16 * 0.6F) {
               this.saveAsNew.render(var1, var29, var12, 36.0F, "copy-plus", "Save as new", o.u.TEXT, var26);
            } else {
               this.saveAsNew.shown = false;
            }

            var7.pop();
            var7.popAlpha();
         } else {
            this.save.shown = false;
            this.revert.shown = false;
            this.saveAsNew.shown = false;
         }
      }
   }

   private void name(dev.uwuclient.er.w var1, y var2, float var3, float var4, float var5, float var6) {
      if (!(var6 <= 0.01F)) {
         int var7 = dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT, var6);
         if (var2 == null) {
            var1.text(dev.uwuclient.er.o.y.SEMIBOLD, "Your setup", var3, var4, 15.0F, var7, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         } else {
            B0.m35();
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var2.name, 15.0F, var5, 0.0F),
               var3,
               var4,
               15.0F,
               var7,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
         }
      }
   }

   private void thumb(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, y var3, float var4, float var5, float var6) {
      float var7 = 13.0F;
      var2.glow(var4, var5, 44.0F, 44.0F, var7, 10.0F + 8.0F * var6, dev.uwuclient.er.v.withAlpha(var3.accent(), 0.18F + 0.18F * var6));
      var2.pushClip(var4, var5, 44.0F, 44.0F, var7);
      float var8 = a.appear(var3, false);
      if (var8 < 1.0F) {
         this.look.time = var1.time;
         this.look.fill = true;
         this.look.hover = 0.3F + 0.4F * var6;
         this.look.starScale = 0.62F;
         q.draw(var2, var3, var4, var5, 44.0F, 44.0F, this.look);
      }

      if (var8 > 0.0F) {
         a.draw(var2, var3, var4, var5, 44.0F, 44.0F, var7, 1.04F + 0.04F * var6, 0.0F, 0.0F, false, a.d.NONE, 0.0F);
      }

      var2.popClip();
      var2.roundRectOutline(
         var4, var5, 44.0F, 44.0F, var7, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(var3.accent(), -1, 0.35F), 0.35F + 0.3F * var6)
      );
   }

   float[] thumbRect() {
      return new float[]{this.x + 12.0F, this.y + 34.0F - 22.0F, 44.0F, 44.0F};
   }

   float[] saveButton() {
      return new float[]{this.save.x, this.save.y, this.save.w, this.save.h};
   }

   v.k mouseDown(float var1, float var2) {
      if (var1 < this.x || var1 > this.x + this.w || var2 < this.y || var2 > this.y + 68.0F) {
         return v.k.NONE;
      } else if (this.save.hit(var1, var2)) {
         this.save.press();
         return i.active() == null ? v.k.SAVE_AS_NEW : v.k.SAVE;
      } else if (this.revert.hit(var1, var2)) {
         this.revert.press();
         return v.k.REVERT;
      } else if (this.saveAsNew.hit(var1, var2)) {
         this.saveAsNew.press();
         return v.k.SAVE_AS_NEW;
      } else {
         return this.overName ? v.k.OPEN : v.k.NONE;
      }
   }

   static enum k {
      NONE,
      SAVE,
      REVERT,
      SAVE_AS_NEW,
      OPEN;
   }
}
