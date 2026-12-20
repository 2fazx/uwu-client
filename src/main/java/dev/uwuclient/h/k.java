package dev.uwuclient.h;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.z;
import java.util.Locale;

final class k extends dev.uwuclient.o.p {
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
   private static final t.e SAMPLE = new t.e("Climbing", t.v.ELYTRA, 14.0, 20.0, 45.8, false, 0, 0.0F, t.m.NONE);
   private final g owner;
   private final z bar = z.smooth(0.0F);
   private final z hit = z.smooth(0.0F);
   private final z change = z.smooth(1.0F);
   private final z badgeWidth = new z(0.0F, 420.0F, 40.0F);
   private boolean fresh = true;
   private String status = "";
   private String previous;
   private String previousIcon = "hammer";
   private String icon = "hammer";
   private float lastDealt;

   k(g var1) {
      super("mace_bot_card", "Mace Bot", "The plan of a strike, your height and the damage to expect", "hammer", 0.5, 0.72, var1, "card_", 0.6);
      this.owner = var1;
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.hud.enabled();
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      return var1.live() && t.active();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      var2[0] = 180.0F;
      var2[1] = 48.0F;
   }

   @Override
   protected void render(w var1, dev.uwuclient.o.t var2) {
      boolean var3 = var2.live() && t.active() && var2.player != null;
      t.e var4 = var3 ? t.card(var2.player) : SAMPLE;
      boolean var5 = var4.dealt() > 0.0F;
      String var6 = var5 ? "Smash" : var4.status();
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
      float var9 = var4.planned() <= 0.0 ? 0.0F : (float)Math.max(0.0, Math.min(1.0, var4.height() / var4.planned()));
      this.bar.target(var9).update(dev.uwuclient.ex.t.HOVER.dt(var8));
      if (var5 && var4.dealt() != this.lastDealt) {
         this.hit.snap(1.0F);
      }

      this.lastDealt = var4.dealt();
      this.hit.target(0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var8) * 0.5F);
      float var10 = this.change.target(1.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var8));
      this.panel(var1, 0.0F, 0.0F, 180.0F, 48.0F, 9.0F);
      float var11 = this.hit.value();
      if (var11 > 0.01F) {
         var1.glow(0.0F, 0.0F, 180.0F, 48.0F, 9.0F, 12.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.32F * var11));
      }

      this.tile(var1, var2, var11, var10);
      float var12 = this.badge(var1, var4, var8);
      this.title(var1, var10, 173.0F - var12 - 6.0F - 41.0F);
      this.damageLine(var1, var4, var5);
      this.heightBar(var1, var2);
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

   private float badge(w var1, t.e var2, float var3) {
      String var4 = switch (var2.method()) {
         case PEARL -> "PEARL CATCH";
         case WIND -> "WIND CHARGE";
         case null, default -> "ELYTRA";
      };

      String var10 = switch (var2.method()) {
         case PEARL -> "circle-dot";
         case WIND -> "wind";
         case null, default -> "rocket";
      };
      float var12 = 14.5F + dev.uwuclient.er.o.y.BOLD.width(var4, 6.0F, 0.08F) + 6.0F;
      if (this.badgeWidth.value() <= 0.0F) {
         this.badgeWidth.snap(var12);
      }

      float var13 = this.badgeWidth.target(var12).update(dev.uwuclient.ex.t.TOGGLE.dt(var3));
      float var8 = 173.0F - var13;
      float var9 = 8.0F;
      var1.roundRectGradient(
         var8, var9, var13, 11.0F, 5.5F, 0.0F, v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.34F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.26F)
      );
      var1.roundRectOutlineGradient(
         var8, var9, var13, 11.0F, 5.5F, 1.0F, 0.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.6F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F)
      );
      var1.pushClip(var8, var9, var13, 11.0F, 5.5F);
      var1.icon(var10, var8 + 5.0F + 3.25F, 13.5F, 6.5F, dev.uwuclient.e7.w.TEXT);
      var1.text(
         dev.uwuclient.er.o.y.BOLD,
         var4,
         var8 + 5.0F + 6.5F + 3.0F,
         13.7F,
         6.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.08F
      );
      var1.popClip();
      return var13;
   }

   private void title(w var1, float var2, float var3) {
      var1.pushClip(39.0F, 5.5F, var3 + 4.0F, 16.0F);
      if (var2 < 1.0F && this.previous != null) {
         float var4 = s.STANDARD.apply(Math.min(1.0F, var2 * 1.6F));
         var1.pushAlpha(1.0F - var4);
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.previous,
            41.0F,
            13.5F - 6.0F * var4,
            10.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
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
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.popAlpha();
      var1.popClip();
   }

   private void damageLine(w var1, t.e var2, boolean var3) {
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
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            "dealt",
            var4 + 10.0F + var5 + 3.0F,
            27.4F,
            6.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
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
            dev.uwuclient.er.o.b.LEFT,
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
               dev.uwuclient.er.o.b.LEFT,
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
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }
      } else {
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var2.smashes() > 1 ? var2.smashes() + " smashes" : "Mace ready",
            var4,
            27.0F,
            7.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      if (var2.planned() > 0.0 && var2.height() > 0.5) {
         String var8 = String.format(Locale.ROOT, "%d / %d m", Math.round(var2.height()), Math.round(var2.planned()));
         this.text(
            var1, dev.uwuclient.er.o.y.MEDIUM, var8, 173.0F, 27.0F, 7.5F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void heightBar(w var1, dev.uwuclient.o.t var2) {
      float var3 = 41.0F;
      float var4 = 173.0F - var3;
      var1.roundRect(var3, 38.5F, var4, 3.5F, 1.75F, 352321535);
      float var5 = this.bar.value();
      if (!(var5 <= 0.001F)) {
         float var6 = Math.max(3.5F, var4 * Math.min(1.0F, var5));
         var1.glow(var3, 38.5F, var6, 3.5F, 1.75F, 7.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.18F + 0.25F * this.hit.value()));
         var1.roundRectGradient(var3, 38.5F, var6, 3.5F, 1.75F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
         var1.roundRectCorners(var3, 38.5F, var6, 3.5F, 1.75F, 956301311, 956301311, 16777215, 16777215);
         float var7 = var2.time % 2.8F / 1.0F;
         if (var7 < 1.0F) {
            float var8 = var3 - 12.0F + (var6 + 24.0F) * s.SINE_IN_OUT.apply(var7);
            var1.pushClip(var3, 38.5F, var6, 3.5F, 1.75F);
            var1.glow(var8 - 5.0F, 37.5F, 10.0F, 5.5F, 2.0F, 6.0F, 1040187391);
            var1.popClip();
         }
      }
   }

   private static String icon(t.e var0) {
      if (var0.dealt() > 0.0F) {
         return "hammer";
      } else {
         return switch (var0.save()) {
            case WATER -> "droplet";
            case WIND -> "wind";
            case ELYTRA -> "plane-landing";
            default -> {
               String var1 = var0.status();
               switch (var1) {
                  case "Pearl ready":
                  case "Catching pearl":
                     yield "circle-dot";
                  case "Above target":
                     yield "arrow-big-down-dash";
                  case "Diving":
                  case "Falling":
                     yield "arrow-big-down-dash";
                  case "Elytra off":
                     yield "shirt";
                  case "Gliding down":
                  case "Saving the landing":
                     yield "plane-landing";
                  case "Water back":
                     yield "droplet";
                  case "Closing in":
                     yield "footprints";
                  default:
                     switch (var0.method()) {
                        case PEARL:
                           yield "circle-dot";
                        case WIND:
                           yield "wind";
                        case ELYTRA:
                           yield "rocket";
                        case null:
                        default:
                           yield "hammer";
                     }
               }
            }
         };
      }
   }

   private static String hearts(double var0) {
      double var2 = Math.round(var0 * 10.0) / 10.0;
      return var2 == Math.rint(var2) ? Long.toString(Math.round(var2)) : String.format(Locale.ROOT, "%.1f", var2);
   }
}
