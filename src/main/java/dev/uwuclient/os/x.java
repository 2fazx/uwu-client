package dev.uwuclient.os;

import dev.uwuclient.loader.api.winter.B0;

final class x {
   static final float COVER = 128.0F;
   static final float BODY = 66.0F;
   static final float HEIGHT = 194.0F;
   static final float RADIUS = 18.0F;
   private static final float PAD = 16.0F;
   private static final float ROUND = 28.0F;
   final y entry;
   final dev.uwuclient.ex.z lx = dev.uwuclient.ex.z.smooth(0.0F);
   final dev.uwuclient.ex.z ly = dev.uwuclient.ex.z.smooth(0.0F);
   boolean placed;
   private final Object key = new Object();
   private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z press = dev.uwuclient.ex.z.snappy(0.0F);
   private final dev.uwuclient.ex.z actions = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z use;
   private final dev.uwuclient.ex.z renameShown = dev.uwuclient.ex.z.smooth(0.0F);
   private final q.z look = new q.z();
   private final o.j main = new o.j();
   private final dev.uwuclient.ex.z loadShown = dev.uwuclient.ex.z.smooth(0.0F);
   final o.c export = new o.c();
   final o.c like = new o.c();
   final o.c more = new o.c();
   float bornAt = -100.0F;
   float entered = 1.0F;
   float loadedAt = -100.0F;
   float x;
   float y;
   float w;
   boolean shown;
   boolean pressed;
   private dev.uwuclient.e7.m.h field;
   private String draft = "";

   x(y var1) {
      this.entry = var1;
      this.use = dev.uwuclient.ex.z.snappy(i.isActive(var1) ? 1.0F : 0.0F);
   }

   float[] cover() {
      return new float[]{this.x, this.y, this.w, 128.0F};
   }

   boolean renaming() {
      return this.field != null;
   }

   void startRename() {
      this.draft = this.entry.name;
      this.field = new dev.uwuclient.e7.m.h(new dev.uwuclient.e7.m.h.u() {
         @Override
         public String get() {
            return x.this.draft;
         }

         @Override
         public void set(String var1) {
            x.this.draft = var1.replace('\n', ' ');
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Config name";
         }
      });
      this.field.focus();
      this.field.selectAll();
   }

   void endRename(boolean var1) {
      if (this.field != null) {
         if (!var1) {
            i.rename(this.entry, this.draft);
         }

         this.field = null;
      }
   }

   dev.uwuclient.e7.m.h field() {
      return this.field;
   }

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5, boolean var6) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.shown = var5 > 0.5F;
      dev.uwuclient.er.w var7 = var1.canvas;
      float var8 = var1.time;
      y var9 = this.entry;
      boolean var10 = !var9.mine();
      boolean var11 = var6 && var1.hover(this.key, var2, var3, var4, 194.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var12 = this.hover.target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      float var13 = this.press.target(this.pressed && var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var14 = this.actions.target(var11 && !this.renaming() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      float var15 = this.use.target(i.isActive(var9) ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var16 = this.renameShown.target(this.renaming() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var17 = Math.max(0.0F, (var8 - this.bornAt) * dev.uwuclient.ex.t.CASCADE.speed());
      float var18 = var17 < 1.6F ? dev.uwuclient.ex.s.EMPHASIZED.apply(Math.min(1.0F, var17 / 0.55F)) : 1.0F;
      float var19 = var5 * var18;
      if (!(var19 <= 0.005F)) {
         var7.push();
         var7.translate(0.0F, (1.0F - var19) * 18.0F - var12 * 3.0F);
         var7.scaleAround((0.96F + 0.04F * var19) * (1.0F - var13 * 0.016F), var2 + var4 / 2.0F, var3 + 97.0F);
         var7.pushAlpha(var19);
         float var20 = 0.25F + var12 * 0.6F;
         float var21 = Math.max(var15 * 0.85F, var12 * 0.3F);
         var7.shadow(
            var2,
            var3,
            var4,
            194.0F,
            18.0F,
            22.0F + var20 * 22.0F,
            0.0F,
            0.0F,
            6.0F + var20 * 10.0F,
            dev.uwuclient.er.v.withAlpha(-16777216, 0.3F + var20 * 0.14F)
         );
         if (var21 > 0.005F) {
            var7.glow(
               var2,
               var3,
               var4,
               194.0F,
               18.0F,
               28.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.VIOLET, var9.accent(), 0.5F), 0.2F * var21)
            );
         }

         var7.glass(var2, var3, var4, 194.0F, 18.0F, dev.uwuclient.e7.w.GLASS_TINT);
         if (var17 < 1.6F) {
            float var22 = var17 / 1.6F;
            var7.glow(
               var2, var3, var4, 194.0F, 18.0F, 22.0F + 30.0F * var22, dev.uwuclient.er.v.withAlpha(var9.accent(), 0.55F * (1.0F - var22) * (1.0F - var22))
            );
         }

         this.cover(var1, var7, var2, var3, var4, var12, var8, var17);
         var7.roundRectOutlineGradient(
            var2,
            var3,
            var4,
            194.0F,
            18.0F,
            1.0F,
            90.0F,
            dev.uwuclient.er.v.lerp(
               721420287, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PURPLE, var9.accent(), 0.4F), 0.9F), var21
            ),
            dev.uwuclient.er.v.lerp(150994943, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.4F), var21)
         );
         boolean var34 = var6 && var14 > 0.5F;
         float var23 = var2 + var4 - 12.0F - 14.0F;
         float var24 = var3 + 12.0F + 14.0F;
         this.more.render(var1, var23, var24 - (1.0F - stagger(var14, 0)) * 4.0F, 28.0F, "ellipsis", false, 0, stagger(var14, 0), var34);
         var23 -= 34.0F;
         if (var10) {
            this.export.shown = false;
            float var25 = var9.own ? 0.0F : Math.max(stagger(var14, 1), var9.liked ? 1.0F : 0.0F);
            this.like.render(var1, var23, var24 - (1.0F - var25) * 4.0F, 28.0F, "heart", var9.liked, dev.uwuclient.e7.w.PINK, var25, var6 && var25 > 0.5F);
         } else {
            this.like.shown = false;
            boolean var36 = i.isShared(var9);
            this.export.render(var1, var23, var24 - (1.0F - stagger(var14, 1)) * 4.0F, 28.0F, "share", false, 0, stagger(var14, 1), var34);
            if (var36) {
               float var26 = var2 + 12.0F + 11.0F;
               float var27 = var3 + 12.0F + 11.0F;
               f.p var28 = f.status(var9);
               var7.circle(var26, var27, 11.0F, B0.m32(-1340994014));
               var7.roundRectOutline(var26 - 11.0F, var27 - 11.0F, 22.0F, 22.0F, 11.0F, 1.0F, 654311423);
               if (var28 == f.p.SENDING) {
                  float var29 = dev.uwuclient.ex.t.reduced() ? 0.0F : var8 * 300.0F;
                  var7.arc(
                     var26,
                     var27,
                     9.5F,
                     1.4F,
                     var29,
                     110.0F,
                     dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), 0.0F),
                     dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), 0.9F),
                     true
                  );
               }

               boolean var44 = var28 == f.p.WAITING || var28 == f.p.REFUSED;
               var7.icon(
                  var44 ? "cloud-off" : "globe",
                  var26,
                  var27,
                  11.5F,
                  var44 ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, B0.m32(-1783297), 0.4F)
               );
            }
         }

         if (var10) {
            float var37 = var3 + 128.0F - 15.0F;
            float var39 = var2 + 16.0F;
            var7.icon("heart", var39 + 5.0F, var37, 11.0F, var9.liked ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.TEXT_2);
            var39 += 13.0F
               + var7.text(
                  dev.uwuclient.er.o.y.MEDIUM,
                  o.count(var9.likes),
                  var39 + 13.0F,
                  var37,
                  10.5F,
                  dev.uwuclient.e7.w.TEXT_2,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            var7.icon("download", var39 + 14.0F, var37, 11.0F, dev.uwuclient.e7.w.TEXT_2);
            var7.text(
               dev.uwuclient.er.o.y.MEDIUM,
               o.count(var9.downloads),
               var39 + 22.0F,
               var37,
               10.5F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         if (var34) {
            if (var10) {
               this.tip(var7, this.like, var9.liked ? "Unlike" : "Like");
            } else {
               this.tip(var7, this.export, "Export");
            }

            this.tip(var7, this.more, "More");
         }

         float var38 = var3 + 128.0F + 33.0F;
         float var45 = 1.0F;
         boolean var30 = !var10 && i.isActive(var9);
         String var41;
         String var42;
         o.u var43;
         if (var10 && var9.own) {
            var41 = "Yours";
            var42 = "globe";
            var43 = o.u.DONE;
         } else if (var10) {
            boolean var31 = var9.added;
            var41 = var31 ? "Added" : "Get";
            var42 = var31 ? "check" : "download";
            var43 = var31 ? o.u.DONE : o.u.QUIET;
         } else if (var30) {
            var41 = "In use";
            var42 = "check";
            var43 = o.u.DONE;
         } else {
            var41 = "Load";
            var42 = null;
            var43 = o.u.PRIMARY;
            var45 = this.loadShown.target(var11 && !this.renaming() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         }

         float var46 = o.j.width(var7, var42, var41, 28.0F);
         float var32 = var4 - 32.0F - var46 - 10.0F;
         if (var16 < 0.99F) {
            var7.pushAlpha(1.0F - var16);
            if (!(var45 > 0.01F)) {
               this.main.shown = false;
            } else {
               var7.pushAlpha(var45);
               var7.push();
               var7.translate((1.0F - var45) * 6.0F, 0.0F);
               this.main.render(var1, var2 + var4 - 16.0F - var46, var38, 28.0F, var42, var41, var43, var6 && !this.renaming() && var45 > 0.5F);
               var7.pop();
               var7.popAlpha();
            }

            B0.m35();
            var7.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var9.name, 14.5F, var32, 0.0F),
               var2 + 16.0F,
               var38 - 10.0F,
               14.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
            if (var10) {
               o.face(var7, var9.author, var2 + 16.0F, var38 + 4.0F, 15.0F);
               B0.m35();
               var7.text(
                  dev.uwuclient.er.o.y.MEDIUM,
                  B0.m34(dev.uwuclient.er.o.y.MEDIUM, var9.author, 11.5F, var32 - 21.0F, 0.0F),
                  var2 + 16.0F + 21.0F,
                  var38 + 11.5F,
                  11.5F,
                  dev.uwuclient.e7.w.TEXT_2,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               B0.m36();
            } else {
               String var33 = o.modules(var9.moduleCount()) + "  ·  saved " + o.ago(var9.edited);
               if (var7.textWidth(dev.uwuclient.er.o.y.REGULAR, var33, 11.5F) > var32) {
                  var33 = o.modules(var9.moduleCount());
               }

               var7.text(
                  dev.uwuclient.er.o.y.REGULAR,
                  B0.m34(dev.uwuclient.er.o.y.REGULAR, var33, 11.5F, var32, 0.0F),
                  var2 + 16.0F,
                  var38 + 11.0F,
                  11.5F,
                  dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, B0.m32(-3159830), var12 * 0.5F),
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }

            var7.popAlpha();
         }

         if (this.field != null) {
            var7.pushAlpha(var16);
            this.field.render(var1, var2 + 16.0F - 6.0F, var38, var4 - 32.0F + 12.0F, var6);
            var7.popAlpha();
         }

         var7.popAlpha();
         var7.pop();
      }
   }

   private void cover(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      q.z var9 = this.look;
      var9.time = var7;
      var9.hover = var6;
      var9.fadeBottom = 0.3F;
      var9.zoom = 1.16F;
      var9.drawn = Math.min(this.entered, var8 < 3.0F ? Math.min(1.0F, var8 / 1.25F) : 1.0F);
      float var10 = (var7 - this.loadedAt) * dev.uwuclient.ex.t.TOGGLE.speed();
      if (var10 >= 0.0F && var10 < 1.0F) {
         var9.hover = Math.max(var6, 1.0F - var10);
      }

      var9.pointerX = var6 > 0.01F ? Math.max(-1.0F, Math.min(1.0F, (var1.mouseX - (var3 + var5 / 2.0F)) / (var5 / 2.0F))) : 0.0F;
      var9.pointerY = var6 > 0.01F ? Math.max(-1.0F, Math.min(1.0F, (var1.mouseY - (var4 + 64.0F)) / 64.0F)) : 0.0F;
      var2.pushClip(var3, var4, var5, 128.0F, 18.0F);
      y var11 = this.entry;
      float var12 = a.appear(var11, false);
      if (var12 < 1.0F) {
         q.draw(var2, var11, var3, var4, var5, 128.0F, var9);
      }

      if (var12 > 0.0F) {
         float var13 = 1.03F + 0.04F * var6;
         a.draw(var2, var11, var3, var4, var5, 128.0F, 18.0F, var13, var9.pointerX * 0.6F, var9.pointerY * 0.6F, false, a.d.BOTTOM, 0.4F);
      }

      if (a.importing(var11)) {
         o.reading(var2, var3, var4, var5, 128.0F, var7);
      }

      if (var10 >= 0.0F && var10 < 1.0F) {
         float var17 = dev.uwuclient.ex.s.CUBIC_IN_OUT.apply(var10);
         float var14 = 70.0F;
         float var15 = var3 - var14 * 2.0F + (var5 + var14 * 3.0F) * var17;
         var2.push();
         var2.rotateAround(0.32F, var15 + var14 / 2.0F, var4 + 64.0F);
         int var16 = dev.uwuclient.er.v.withAlpha(-1, 0.16F * (1.0F - var10));
         var2.roundRectGradient(var15 - var14 / 2.0F, var4 - 60.0F, var14 / 2.0F, 248.0F, 0.0F, 0.0F, dev.uwuclient.er.v.withAlpha(var16, 0.0F), var16);
         var2.roundRectGradient(var15, var4 - 60.0F, var14 / 2.0F, 248.0F, 0.0F, 0.0F, var16, dev.uwuclient.er.v.withAlpha(var16, 0.0F));
         var2.pop();
      }

      var2.popClip();
   }

   private void tip(dev.uwuclient.er.w var1, o.c var2, String var3) {
      float var4 = (var2.hover.value() - 0.55F) / 0.45F;
      if (var4 > 0.01F) {
         o.tooltip(var1, var2.x + var2.d / 2.0F, var2.y + var2.d, B0.m88(var3), null, Math.min(1.0F, var4), true);
      }
   }

   private static float stagger(float var0, int var1) {
      return Math.max(0.0F, Math.min(1.0F, var0 * 1.3F - var1 * 0.15F));
   }

   x.Hit hit(float var1, float var2) {
      if (!this.shown) {
         return dev.uwuclient.os.x.Hit.NONE;
      } else if (this.field != null && this.field.contains(var1, var2)) {
         return dev.uwuclient.os.x.Hit.FIELD;
      } else if (this.more.hit(var1, var2)) {
         return dev.uwuclient.os.x.Hit.MORE;
      } else if (this.entry.mine() ? !this.export.hit(var1, var2) : !this.like.hit(var1, var2)) {
         if (this.main.hit(var1, var2)) {
            return this.entry.mine() ? dev.uwuclient.os.x.Hit.LOAD : (this.entry.own ? dev.uwuclient.os.x.Hit.OPEN : dev.uwuclient.os.x.Hit.GET);
         } else {
            return var1 >= this.x && var1 <= this.x + this.w && var2 >= this.y && var2 <= this.y + 194.0F ? dev.uwuclient.os.x.Hit.OPEN : dev.uwuclient.os.x.Hit.NONE;
         }
      } else {
         return this.entry.mine() ? dev.uwuclient.os.x.Hit.EXPORT : dev.uwuclient.os.x.Hit.LIKE;
      }
   }

   boolean contains(float var1, float var2) {
      return this.shown && var1 >= this.x && var1 <= this.x + this.w && var2 >= this.y && var2 <= this.y + 194.0F;
   }

   void pressMain() {
      this.main.press();
   }

   static enum Hit {
      NONE,
      OPEN,
      LOAD,
      GET,
      EXPORT,
      LIKE,
      MORE,
      FIELD;
   }
}
