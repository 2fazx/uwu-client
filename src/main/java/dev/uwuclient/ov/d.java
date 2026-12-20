package dev.uwuclient.ov;

import dev.uwuclient.er.w;
import dev.uwuclient.er.m.t;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.util.List;
import java.util.Locale;

public final class d {
   private static final float WIDTH = 404.0F;
   private static final float PAD = 30.0F;
   private static final float RADIUS = 24.0F;
   private static final int GOOD = -7670328;
   private static final int WARN = -11654;
   private final t mark;
   private final dev.uwuclient.ex.z shown = new dev.uwuclient.ex.z(0.0F, 220.0F, 26.0F);
   private final dev.uwuclient.ex.z height = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z swap = dev.uwuclient.ex.z.smooth(1.0F);
   private final d.l primary = new d.l();
   private final d.l second = new d.l();
   private final d.l third = new d.l();
   private Runnable primaryRun;
   private Runnable secondRun;
   private Runnable thirdRun;
   private dev.uwuclient.ov.v.q drawn;
   private boolean sized;
   private float x;
   private float y;
   private float w;
   private float h;

   public d(t var1) {
      this.mark = var1;
   }

   public boolean blocking() {
      return !dev.uwuclient.ov.x.allows() || dev.uwuclient.ov.v.shown() != null;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2) {
      w var3 = var1.canvas;
      float var4 = this.shown.target(this.blocking() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      float var5 = Math.max(0.0F, Math.min(1.0F, var4)) * var2;
      if (var5 <= 0.003F) {
         this.primary.hide();
         this.second.hide();
         this.third.hide();
      } else {
         dev.uwuclient.ov.v.q var6 = dev.uwuclient.ov.v.state();
         if (var6 != this.drawn) {
            if (this.drawn != null) {
               this.swap.snap(0.0F).target(1.0F);
            }

            this.drawn = var6;
         }

         float var7 = var3.width();
         float var8 = var3.height();
         float var9 = Math.min(404.0F, var7 - 48.0F);
         float var10 = var9 - 60.0F;
         d.v var11 = this.content(var6);
         List<String> var12 = B0.m31(dev.uwuclient.er.o.y.REGULAR, var11.sub, 12.5F, var10, 0.0F);
         float var13 = this.bodyHeight(var6);
         float var14 = 142.0F + var12.size() * 18 + (var13 > 0.0F ? 22.0F + var13 : 0.0F) + 26.0F + 40.0F + (var11.second != null ? 36 : 0) + 30.0F - 6.0F;
         if (!this.sized) {
            this.height.snap(var14);
            this.sized = true;
         }

         float var15 = this.height.target(var14).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
         this.w = var9;
         this.h = var15;
         this.x = var7 / 2.0F - var9 / 2.0F;
         this.y = Math.max(40.0F, var8 / 2.0F - var15 / 2.0F - 8.0F);
         var3.rect(0.0F, 0.0F, var7, var8, dev.uwuclient.er.v.withAlpha(B0.m32(-16514294), 0.5F * var5));
         var3.captureBackdrop();
         float var16 = (1.0F - var5) * 14.0F;
         var3.push();
         var3.scaleAround(0.965F + 0.035F * var5, this.x + var9 / 2.0F, this.y + var15 / 2.0F);
         var3.translate(0.0F, var16);
         var3.pushAlpha(var5);
         B0.m33(var3, this.x, this.y, var9, var15, 24.0F, 1.0F, 0.35F);
         var3.pushClip(this.x, this.y, var9, var15, 24.0F);
         float var17 = this.swap.update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
         boolean var18 = var5 > 0.9F && !dev.uwuclient.ov.v.busy() || var5 > 0.9F && var6 == dev.uwuclient.ov.v.q.LINKING;
         float var19 = this.x + var9 / 2.0F;
         float var20 = this.y + 30.0F;
         float var21 = 62.0F;
         float var22 = var21 * this.mark.aspect();
         float var23 = dev.uwuclient.ex.t.reduced() ? 0.9F : 0.82F + 0.18F * (float)Math.sin(var1.time * 1.6);
         var3.glowCircle(var19, var20 + var21 * 0.55F, var21 * 0.34F, var21 * 1.1F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.22F * var23));
         var3.image(this.mark, var19 - var22 / 2.0F, var20, var22, var21, 0.0F, -1);
         var20 += var21 + 16.0F;
         var3.pushAlpha(var17);
         var3.push();
         var3.translate(0.0F, (1.0F - var17) * 6.0F);
         var3.text(dev.uwuclient.er.o.y.BOLD, var11.title, var19, var20 + 12.0F, 21.0F, dev.uwuclient.e7.w.TEXT, b.CENTER, dev.uwuclient.er.o.z.MIDDLE, -0.015F);
         var20 += 34.0F;

         for (String var25 : var12) {
            var3.text(dev.uwuclient.er.o.y.REGULAR, var25, var19, var20 + 9.0F, 12.5F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
            var20 += 18.0F;
         }

         if (var13 > 0.0F) {
            var20 += 22.0F;
            this.body(var1, var3, var6, this.x + 30.0F, var20, var10);
            var20 += var13;
         }

         String var35 = dev.uwuclient.ov.v.note();
         if (var35 != null) {
            var3.text(
               dev.uwuclient.er.o.y.MEDIUM,
               B0.m34(dev.uwuclient.er.o.y.MEDIUM, var35, 11.5F, var10, 0.0F),
               var19,
               var20 + 13.0F,
               11.5F,
               -11654,
               b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         var20 += 26.0F;
         var3.pop();
         var3.popAlpha();
         float var36 = var20 + 20.0F;
         if (var11.primary != null) {
            this.primary.render(var1, this.x + 30.0F, var36, var10, 40.0F, var11.primaryIcon, var11.primary, d.l.z.PRIMARY, var18);
         } else {
            this.primary.hide();
         }

         this.primaryRun = var11.primaryRun;
         if (var11.second != null) {
            float var26 = var36 + 20.0F + 18.0F;
            float var27 = d.l.width(var3, null, var11.second, 26.0F);
            float var28 = var11.third != null ? d.l.width(var3, null, var11.third, 26.0F) : 0.0F;
            float var29 = var11.third != null ? 10.0F : 0.0F;
            float var30 = var19 - (var27 + var29 + var28) / 2.0F;
            this.second.render(var1, var30, var26, var27, 26.0F, null, var11.second, d.l.z.TEXT, var18);
            if (var11.third != null) {
               this.third.render(var1, var30 + var27 + var29, var26, var28, 26.0F, null, var11.third, d.l.z.TEXT, var18);
            } else {
               this.third.hide();
            }
         } else {
            this.second.hide();
            this.third.hide();
         }

         this.secondRun = var11.secondRun;
         this.thirdRun = var11.thirdRun;
         var3.popClip();
         var3.popAlpha();
         var3.pop();
      }
   }

   private float bodyHeight(dev.uwuclient.ov.v.q var1) {
      return switch (var1) {
         case LINKING -> 88.0F;
         case NO_LICENCE, EXPIRED, OTHER_DEVICE -> dev.uwuclient.ov.v.username() != null ? 88.0F : 44.0F;
         case CHECKING -> 24.0F;
         default -> 0.0F;
      };
   }

   private void body(dev.uwuclient.e7.e.s var1, w var2, dev.uwuclient.ov.v.q var3, float var4, float var5, float var6) {
      float var7 = var4 + var6 / 2.0F;
      switch (var3) {
         case LINKING:
            dev.uwuclient.ov.v.t var18 = dev.uwuclient.ov.v.link();
            String var19 = var18 != null ? var18.code() : "····-····";
            float var20 = Math.min(var6, 250.0F);
            float var11 = 58.0F;
            var2.glow(var7 - var20 / 2.0F, var5, var20, var11, 16.0F, 22.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.18F));
            var2.roundRectGradient(var7 - var20 / 2.0F, var5, var20, var11, 16.0F, 90.0F, B0.m32(482645759), B0.m32(229974004));
            var2.roundRectOutline(var7 - var20 / 2.0F, var5, var20, var11, 16.0F, 1.0F, B0.m32(953005823));
            B0.m35();
            var2.text(
               dev.uwuclient.er.o.y.SEMIBOLD, var19, var7, var5 + var11 / 2.0F + 1.0F, 27.0F, B0.m32(-791297), b.CENTER, dev.uwuclient.er.o.z.MIDDLE, 0.16F
            );
            B0.m36();
            long var12 = var18 != null ? Math.max(0L, var18.expiresAt() - System.currentTimeMillis()) / 1000L : 0L;
            String var14 = var12 / 60L + ":" + String.format(Locale.ROOT, "%02d", var12 % 60L);
            String var15 = "Waiting for the website  ·  " + var14 + " left";
            float var16 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var15, 11.5F);
            float var17 = var5 + var11 + 20.0F;
            spinner(var2, var7 - var16 / 2.0F - 10.0F, var17, 5.0F, var1.time);
            var2.text(
               dev.uwuclient.er.o.y.MEDIUM, var15, var7 - var16 / 2.0F + 2.0F, var17, 11.5F, dev.uwuclient.e7.w.TEXT_3, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
            break;
         case NO_LICENCE:
         case EXPIRED:
         case OTHER_DEVICE:
            float var8 = var5;
            String var9 = dev.uwuclient.ov.v.username();
            if (var9 != null) {
               row(var2, var4, var5, var6, "Account", "@" + var9, dev.uwuclient.e7.w.TEXT, false);
               var8 = var5 + 44.0F;
            }
            String var10 = switch (var3) {
               case EXPIRED -> "Run out";
               case OTHER_DEVICE -> dev.uwuclient.ov.v.holder() != null ? dev.uwuclient.ov.v.holder() : "Another PC";
               default -> "None yet";
            };
            row(
               var2,
               var4,
               var8,
               var6,
               var3 == dev.uwuclient.ov.v.q.OTHER_DEVICE ? "Licence on" : "Licence",
               var10,
               -11654,
               var3 == dev.uwuclient.ov.v.q.OTHER_DEVICE
            );
            break;
         case CHECKING:
            spinner(var2, var7, var5 + 12.0F, 6.0F, var1.time);
      }
   }

   private static void row(w var0, float var1, float var2, float var3, String var4, String var5, int var6, boolean var7) {
      var0.rect(var1, var2, var3, 1.0F, 285212671);
      float var8 = var2 + 22.0F;
      var0.text(dev.uwuclient.er.o.y.MEDIUM, var4, var1, var8, 12.5F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      if (var7 || var5.startsWith("@")) {
         B0.m35();
      }

      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var5, 13.0F, var3 - 110.0F, 0.0F),
         var1 + var3,
         var8,
         13.0F,
         var6,
         b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var7 || var5.startsWith("@")) {
         B0.m36();
      }
   }

   private static void spinner(w var0, float var1, float var2, float var3, float var4) {
      float var5 = var4 * 300.0F % 360.0F;
      var0.arc(var1, var2, var3, 1.8F, var5, 250.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.15F), B0.m32(-3295489), true);
   }

   private d.v content(dev.uwuclient.ov.v.q var1) {
      return switch (var1) {
         case LINKING -> new d.v(
            "Confirm it on uwuclient.com",
            "Your browser opened the website. Check that it shows this code, then press Link this PC.",
            "Open the website again",
            "external-link",
            dev.uwuclient.ov.v::reopenLink,
            "Copy link",
            () -> {
               dev.uwuclient.ov.v.copyLink();
               B0.m37(dev.uwuclient.or.h.CLICK);
            },
            "Cancel",
            dev.uwuclient.ov.v::cancelLink
         );
         case NO_LICENCE -> new d.v(
            "No licence yet",
            "This account has no licence, so uwu client stays locked. It opens by itself once you have one.",
            "Buy uwu client",
            "arrow-up-right",
            () -> dev.uwuclient.ov.v.openSite("/dashboard/plans"),
            "Check again",
            dev.uwuclient.ov.v::checkNow,
            "Use another account",
            dev.uwuclient.ov.v::startLink
         );
         case EXPIRED -> new d.v(
            "Your licence has run out",
            "uwu client opens again by itself as soon as you renew it.",
            "Renew on uwuclient.com",
            "arrow-up-right",
            () -> dev.uwuclient.ov.v.openSite("/dashboard/plans"),
            "Check again",
            dev.uwuclient.ov.v::checkNow,
            "Use another account",
            dev.uwuclient.ov.v::startLink
         );
         case OTHER_DEVICE -> new d.v(
            "Your licence plays on another PC",
            "One PC per licence. Release it under Licences on uwuclient.com to play here.",
            "Open Licences",
            "arrow-up-right",
            () -> dev.uwuclient.ov.v.openSite("/dashboard/licenses"),
            "Check again",
            dev.uwuclient.ov.v::checkNow,
            "Use another account",
            dev.uwuclient.ov.v::startLink
         );
         case CHECKING -> new d.v("Checking your licence", "One moment.", null, null, null, null, null, null, null);
         case OFFLINE -> new d.v(
            "Can't reach the uwu client server",
            "uwu client checks your licence when it starts. Check your connection, then try again.",
            "Try again",
            "refresh-cw",
            dev.uwuclient.ov.v::checkNow,
            null,
            null,
            null,
            null
         );
         case NOT_LINKED -> new d.v(
            "Link your uwu client account",
            "uwu client works once this PC is linked to an account with a licence. Your username comes along, for friends too.",
            "Link account",
            "link",
            dev.uwuclient.ov.v::startLink,
            "Buy uwu client",
            () -> dev.uwuclient.ov.v.openSite("/#pricing"),
            null,
            null
         );
         case PLAYING -> new d.v("uwu client is ready", "Your licence holds on this PC.", null, null, null, null, null, null, null);
      };
   }

   public void mouseDown(float var1, float var2) {
      Runnable var3 = this.primary.hit(var1, var2)
         ? this.primaryRun
         : (this.second.hit(var1, var2) ? this.secondRun : (this.third.hit(var1, var2) ? this.thirdRun : null));
      d.l var4 = this.primary.hit(var1, var2) ? this.primary : (this.second.hit(var1, var2) ? this.second : (this.third.hit(var1, var2) ? this.third : null));
      if (var3 != null && var4 != null) {
         var4.press();
         B0.m37(dev.uwuclient.or.h.CLICK);
         var3.run();
      }
   }

   public boolean keyPressed(int var1) {
      if ((var1 == 257 || var1 == 335) && this.primaryRun != null && !dev.uwuclient.ov.v.busy()) {
         this.primary.press();
         B0.m37(dev.uwuclient.or.h.CLICK);
         this.primaryRun.run();
         return true;
      } else {
         return false;
      }
   }

   static final class l {
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final dev.uwuclient.ex.z bump = dev.uwuclient.ex.z.snappy(0.0F);
      private float x;
      private float y;
      private float w;
      private float h;
      private boolean shown;

      static float width(w var0, String var1, String var2, float var3) {
         float var4 = var3 >= 34.0F ? 13.0F : 12.0F;
         return Math.round(var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var2, var4) + (var1 == null ? 0.0F : var4 + 6.0F) + var3 * 0.9F);
      }

      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5, String var6, String var7, d.l.z var8, boolean var9) {
         w var10 = var1.canvas;
         this.x = var2;
         this.y = var3 - var5 / 2.0F;
         this.w = var4;
         this.h = var5;
         this.shown = var9;
         boolean var11 = var9 && var1.hover(this, var2, this.y, var4, var5, dev.uwuclient.e7.e.s.a.HAND);
         float var12 = this.hover.target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         float var13 = this.bump.update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
         float var14 = var5 / 2.0F;
         var10.push();
         var10.scaleAround(1.0F - 0.05F * var13, var2 + var4 / 2.0F, var3);
         int var15;
         if (var8 == d.l.z.PRIMARY) {
            if (var12 > 0.01F) {
               var10.glow(var2, this.y, var4, var5, var14, 18.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.36F * var12));
            }

            var10.roundRectGradient(
               var2,
               this.y,
               var4,
               var5,
               var14,
               0.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.8F + 0.2F * var12),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.8F + 0.2F * var12)
            );
            var10.roundRectCorners(var2, this.y, var4, var5, var14, 654311423, 654311423, 16777215, 16777215);
            var10.roundRectOutline(var2, this.y, var4, var5, var14, 1.0F, 872415231);
            var15 = dev.uwuclient.e7.w.TEXT;
         } else {
            if (var12 > 0.01F) {
               var10.roundRect(var2, this.y, var4, var5, var14, dev.uwuclient.er.v.withAlpha(-1, 0.06F * var12));
            }

            var15 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var12);
         }

         float var16 = var5 >= 34.0F ? 13.0F : 12.0F;
         float var17 = var10.textWidth(dev.uwuclient.er.o.y.MEDIUM, var7, var16);
         float var18 = var6 == null ? 0.0F : var16 + 6.0F;
         float var19 = var2 + var4 / 2.0F - (var17 + var18) / 2.0F;
         if (var6 != null) {
            var10.icon(var6, var19 + var16 / 2.0F, var3, var16 + 1.0F, var15);
         }

         var10.text(dev.uwuclient.er.o.y.MEDIUM, var7, var19 + var18, var3, var16, var15, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         var10.pop();
      }

      boolean hit(float var1, float var2) {
         return this.shown && var1 >= this.x && var1 <= this.x + this.w && var2 >= this.y && var2 <= this.y + this.h;
      }

      void hide() {
         this.shown = false;
      }

      void press() {
         this.bump.snap(1.0F).target(0.0F);
      }

      static enum z {
         PRIMARY,
         TEXT;
      }
   }

   private record v(
      String title,
      String sub,
      String primary,
      String primaryIcon,
      Runnable primaryRun,
      String second,
      Runnable secondRun,
      String third,
      Runnable thirdRun
   ) {
   }
}