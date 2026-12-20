package dev.uwuclient.o5;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.s;
import java.util.Locale;

final class o extends dev.uwuclient.o.p {
   private static final float W = 180.0F;
   private static final float H = 48.0F;
   private static final float PAD = 7.0F;
   private static final float PANEL_R = 9.0F;
   private static final float TILE = 26.0F;
   private static final float TILE_R = 6.0F;
   private static final float TEXT_X = 41.0F;
   private static final float NAME_Y = 13.5F;
   private static final float LINE_Y = 27.0F;
   private static final float BAR_Y = 38.5F;
   private static final float BAR_H = 3.5F;
   private static final float BADGE_H = 11.0F;
   private static final float FULL = 40.0F;
   private static final float HURTS = 4.6F;
   private static final z.b SAMPLE = new z.b("Charging", z.w.ELYTRA, 33.0, 26.4, false, 0, 0.0F);
   private final e owner;
   private final dev.uwuclient.ex.z bar = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z hit = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z change = dev.uwuclient.ex.z.smooth(1.0F);
   private final dev.uwuclient.ex.z badgeWidth = new dev.uwuclient.ex.z(0.0F, 420.0F, 40.0F);
   private boolean fresh = true;
   private String status = "";
   private String previous;
   private String previousIcon = "move-up-right";
   private String icon = "move-up-right";
   private float lastDealt;

   o(e var1) {
      super("spear_lance_card", "Spear Lance", "The plan of a strike, your speed and the damage to expect", "move-up-right", 0.5, 0.72, var1, "card_", 0.6);
      this.owner = var1;
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.hud.enabled();
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return var1.live() && z.active();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      var2[0] = 180.0F;
      var2[1] = 48.0F;
   }

   @Override
   protected void render(w var1, dev.uwuclient.o.t var2) {
      boolean var3 = var2.live() && z.active();
      z.b var4 = var3 ? z.card() : SAMPLE;
      boolean var5 = var4.dealt() > 0.0F;
      String var6 = var5 ? "Stab" : var4.status();
      String var7 = icon(var4);
      if (this.fresh) {
         this.status = var6;
         this.icon = var7;
         this.change.snap(1.0F);
         this.fresh = false;
      } else if (!var6.equals(this.status)) {
         this.previous = this.status;
         this.previousIcon = this.icon;
         this.status = var6;
         this.icon = var7;
         this.change.snap(0.0F);
      }

      this.icon = var7;
      float var8 = var2.dt;
      this.bar.target((float)Math.max(0.0, Math.min(1.0, var4.speed() / 40.0))).update(dev.uwuclient.ex.t.HOVER.dt(var8));
      if (var5 && var4.dealt() != this.lastDealt) {
         this.hit.snap(1.0F);
      }

      this.lastDealt = var4.dealt();
      this.hit.target(0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var8) * 0.5F);
      float var9 = this.change.target(1.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var8));
      this.panel(var1, 0.0F, 0.0F, 180.0F, 48.0F, 9.0F);
      float var10 = this.hit.value();
      if (var10 > 0.01F) {
         var1.glow(0.0F, 0.0F, 180.0F, 48.0F, 9.0F, 12.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.32F * var10));
      }

      this.tile(var1, var2, var10, var9);
      float var11 = this.badge(var1, var4, var8);
      this.title(var1, var9, 173.0F - var11 - 6.0F - 41.0F);
      this.damageLine(var1, var4, var5);
      this.speedBar(var1, var2);
   }

   private void tile(w var1, dev.uwuclient.o.t var2, float var3, float var4) {
      float var5 = 7.0F;
      float var6 = 11.0F;
      float var7 = var5 + 13.0F;
      float var8 = var6 + 13.0F;
      float var9 = 0.5F + 0.5F * (float)Math.sin(var2.time * 3.2F);
      var1.shadow(var5, var6, 26.0F, 26.0F, 6.0F, 8.0F, 0.0F, 0.0F, 1.5F, 1426063360);
      var1.glow(var5, var6, 26.0F, 26.0F, 6.0F, 9.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.12F + 0.1F * var9 + 0.4F * var3));
      var1.roundRectGradient(
         var5, var6, 26.0F, 26.0F, 6.0F, 135.0F, v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.6F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F)
      );
      var1.roundRectCorners(var5, var6, 26.0F, 26.0F, 6.0F, 654311423, 285212671, 16777215, 16777215);
      var1.push();
      var1.scaleAround(1.0F + 0.18F * var3, var7, var8);
      if (var4 < 1.0F && this.previous != null) {
         float var10 = s.STANDARD.apply(Math.min(1.0F, var4 * 1.6F));
         var1.pushAlpha(1.0F - var10);
         var1.icon(this.previousIcon, var7, var8 + 5.0F * var10, 13.0F, dev.uwuclient.e7.w.TEXT);
         var1.popAlpha();
      }

      float var11 = this.previous == null ? 1.0F : s.BACK_OUT.apply(Math.max(0.0F, (var4 - 0.2F) / 0.8F));
      var1.pushAlpha(Math.min(1.0F, var11));
      var1.icon(this.icon, var7, var8 - 5.0F * (1.0F - var11), 13.0F, dev.uwuclient.e7.w.TEXT);
      var1.popAlpha();
      var1.pop();
   }

   private float badge(w var1, z.b var2, float var3) {
      boolean var4 = var2.ride() == z.w.MOUNT;
      String var5 = var4 ? "MOUNT" : "ELYTRA";
      String var6 = var4 ? "footprints" : "rocket";
      float var7 = 14.5F + dev.uwuclient.er.o.y.BOLD.width(var5, 6.0F, 0.08F) + 6.0F;
      if (this.badgeWidth.value() <= 0.0F) {
         this.badgeWidth.snap(var7);
      }

      float var8 = this.badgeWidth.target(var7).update(dev.uwuclient.ex.t.TOGGLE.dt(var3));
      float var9 = 173.0F - var8;
      float var10 = 8.0F;
      var1.roundRectGradient(
         var9, var10, var8, 11.0F, 5.5F, 0.0F, v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.34F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.26F)
      );
      var1.roundRectOutlineGradient(
         var9, var10, var8, 11.0F, 5.5F, 1.0F, 0.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.6F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F)
      );
      var1.pushClip(var9, var10, var8, 11.0F, 5.5F);
      var1.icon(var6, var9 + 5.0F + 3.25F, 13.5F, 6.5F, dev.uwuclient.e7.w.TEXT);
      var1.text(dev.uwuclient.er.o.y.BOLD, var5, var9 + 5.0F + 6.5F + 3.0F, 13.7F, 6.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.08F);
      var1.popClip();
      return var8;
   }

   private void title(w var1, float var2, float var3) {
      var1.pushClip(39.0F, 5.5F, var3 + 4.0F, 16.0F);
      if (var2 < 1.0F && this.previous != null) {
         float var4 = s.STANDARD.apply(Math.min(1.0F, var2 * 1.6F));
         var1.pushAlpha(1.0F - var4);
         this.text(
            var1, dev.uwuclient.er.o.y.SEMIBOLD, this.previous, 41.0F, 13.5F - 6.0F * var4, 10.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }

      float var5 = this.previous == null ? 1.0F : s.STANDARD.apply(Math.max(0.0F, (var2 - 0.25F) / 0.75F));
      var1.pushAlpha(var5);
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         this.status,
         41.0F,
         13.5F + 6.0F * (1.0F - var5),
         10.0F,
         dev.uwuclient.e7.w.TEXT,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.popAlpha();
      var1.popClip();
   }

   private void damageLine(w var1, z.b var2, boolean var3) {
      float var4 = 41.0F;
      if (var3) {
         this.icon(var1, "heart-crack", var4 + 3.5F, 27.0F, 8.0F, dev.uwuclient.e7.w.PINK);
         float var5 = this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            "-" + hearts(var2.dealt() / 2.0),
            var4 + 10.0F,
            27.0F,
            9.0F,
            dev.uwuclient.e7.w.PINK,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.text(
            var1, dev.uwuclient.er.o.y.MEDIUM, "dealt", var4 + 10.0F + var5 + 3.0F, 27.4F, 6.5F, dev.uwuclient.e7.w.TEXT_3, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
      } else if (var2.expected() > 0.0) {
         boolean var7 = var2.lethal();
         this.icon(var1, var7 ? "skull" : "heart", var4 + 3.5F, 27.0F, 8.0F, var7 ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.MAGENTA);
         float var6 = this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            hearts(var2.expected() / 2.0),
            var4 + 10.0F,
            27.0F,
            9.0F,
            var7 ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.TEXT,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var7) {
            var1.textGradient(
               dev.uwuclient.er.o.y.BOLD,
               "LETHAL",
               var4 + 10.0F + var6 + 3.5F,
               27.3F,
               6.0F,
               dev.uwuclient.e7.w.PINK,
               dev.uwuclient.e7.w.MAGENTA,
               b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE,
               0.1F
            );
         } else {
            this.text(
               var1,
               dev.uwuclient.er.o.y.MEDIUM,
               "expected",
               var4 + 10.0F + var6 + 3.0F,
               27.4F,
               6.5F,
               dev.uwuclient.e7.w.TEXT_3,
               b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }
      } else {
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var2.stabs() > 1 ? var2.stabs() + " stabs" : "Spear ready",
            var4,
            27.0F,
            7.5F,
            dev.uwuclient.e7.w.TEXT_2,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      if (var2.speed() > 0.5) {
         String var8 = String.format(Locale.ROOT, "%d m/s", Math.round(var2.speed()));
         this.text(var1, dev.uwuclient.er.o.y.MEDIUM, var8, 173.0F, 27.0F, 7.5F, dev.uwuclient.e7.w.TEXT_2, b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      }
   }

   private void speedBar(w var1, dev.uwuclient.o.t var2) {
      float var3 = 41.0F;
      float var4 = 173.0F - var3;
      var1.roundRect(var3, 38.5F, var4, 3.5F, 1.75F, 352321535);
      float var5 = var3 + var4 * 4.6F / 40.0F;
      var1.roundRect(var5 - 0.5F, 37.5F, 1.0F, 5.5F, 0.5F, 1090519039);
      float var6 = this.bar.value();
      if (!(var6 <= 0.001F)) {
         float var7 = Math.max(3.5F, var4 * Math.min(1.0F, var6));
         var1.glow(var3, 38.5F, var7, 3.5F, 1.75F, 7.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.18F + 0.25F * this.hit.value()));
         var1.roundRectGradient(var3, 38.5F, var7, 3.5F, 1.75F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
         var1.roundRectCorners(var3, 38.5F, var7, 3.5F, 1.75F, 956301311, 956301311, 16777215, 16777215);
         float var8 = var2.time % 2.8F / 1.0F;
         if (var8 < 1.0F) {
            float var9 = var3 - 12.0F + (var7 + 24.0F) * s.SINE_IN_OUT.apply(var8);
            var1.pushClip(var3, 38.5F, var7, 3.5F, 1.75F);
            var1.glow(var9 - 5.0F, 37.5F, 10.0F, 5.5F, 2.0F, 6.0F, 1040187391);
            var1.popClip();
         }
      }
   }

   private static String icon(z.b var0) {
      if (var0.dealt() > 0.0F) {
         return "swords";
      } else {
         String var1 = var0.status();

         return switch (var1) {
            case "Charging" -> "move-up-right";
            case "Pulling up", "Climbing" -> "chevrons-up";
            case "Turning" -> "rotate-ccw";
            case "Gliding down" -> "plane-landing";
            case "Elytra on" -> "shirt";
            case "Riding out" -> "footprints";
            default -> var0.ride() == z.w.MOUNT ? "footprints" : "rocket";
         };
      }
   }

   private static String hearts(double var0) {
      double var2 = Math.round(var0 * 10.0) / 10.0;
      return var2 == Math.rint(var2) ? Long.toString(Math.round(var2)) : String.format(Locale.ROOT, "%.1f", var2);
   }
}
