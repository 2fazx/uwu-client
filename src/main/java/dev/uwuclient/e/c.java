package dev.uwuclient.e;

import dev.uwuclient.er.w;
import dev.uwuclient.mixin.M1409;
import dev.uwuclient.o.p;

final class c extends p {
   private static final float PAD_X = 14.0F;
   private static final float PAD_Y = 8.0F;
   private static final float RADIUS = 12.0F;
   private final a owner;
   private final n view = new n();
   private final n.h style = new n.h();
   private final dev.uwuclient.ex.z boss = dev.uwuclient.ex.z.smooth(0.0F);

   c(a var1) {
      super("spotify_lyrics", "Spotify Lyrics", "The words of the song, in time", "mic-vocal", 0.5, 0.0, var1, "lyrics_", 0.6);
      this.owner = var1;
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.showsLyricsStrip();
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.owner.frame(var1);
      return this.owner.visible(q.get().live());
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.owner.frame(var1);
      this.styleFor(var1);
      var2[0] = this.style.width + 28.0F;
      var2[1] = n.reservedHeight(this.style) + 16.0F;
   }

   private void styleFor(dev.uwuclient.o.t var1) {
      n.h var2 = this.style;
      String var3 = this.owner.width.get();

      var2.width = switch (var3) {
         case "Narrow" -> 300.0F;
         case "Wide" -> 480.0F;
         default -> 380.0F;
      };
      var2.lines = this.owner.lines.intValue();
      var2.big = 17.0F;
      var2.small = 12.5F;
      var2.gap = 5.0F;
      var2.sweep = this.owner.sweep.enabled();
      var2.glow = this.owner.glow.enabled();
      var2.shadow = this.needsShadow();
      var2.bottom = this.bottomSide(var1);
      var3 = this.owner.align.get();

      var2.align = switch (var3) {
         case "Left" -> dev.uwuclient.er.o.b.LEFT;
         case "Centre" -> dev.uwuclient.er.o.b.CENTER;
         case "Right" -> dev.uwuclient.er.o.b.RIGHT;
         default -> {
            float var5 = this.screenX() + this.screenWidth() / 2.0F;
            yield Math.abs(var5 - var1.width / 2.0F) < var1.width * 0.12F
               ? dev.uwuclient.er.o.b.CENTER
               : (this.rightSide(var1) ? dev.uwuclient.er.o.b.RIGHT : dev.uwuclient.er.o.b.LEFT);
         }
      };
   }

   @Override
   protected void render(w var1, dev.uwuclient.o.t var2) {
      s var3 = q.get().pick(var2.editing);
      if (var3.track() != null) {
         this.style.accent = this.owner.colors.is("Album") ? var3.accent() : dev.uwuclient.e7.w.PURPLE;
         float var4 = this.contentWidth();
         float var5 = n.reservedHeight(this.style);
         float var6 = this.boss.target(this.bossBars(var2)).update(dev.uwuclient.ex.t.HOVER.dt(var2.dt));
         var1.push();
         var1.translate(0.0F, var6);
         var1.pushAlpha(this.owner.pausedAlpha(var3));
         float var7 = this.view.contentHeight(this.style);
         float var8 = var7 + 16.0F;
         float var9 = this.style.bottom ? this.contentHeight() - var8 : 0.0F;
         this.panel(var1, 0.0F, var9, var4, var8, 12.0F);
         this.view.render(var1, 14.0F, 8.0F, this.style, var3, var2.dt, var2.time);
         var1.popAlpha();
         var1.pop();
      }
   }

   private float bossBars(dev.uwuclient.o.t var1) {
      if (var1.mc != null && var1.mc.field_1705 != null) {
         int var2 = ((M1409)var1.mc.field_1705.method_1740()).uwuclient$events().size();
         if (var2 == 0) {
            return 0.0F;
         } else {
            int var3 = var1.mc.method_22683().method_4502();
            byte var4 = 12;
            int var5 = 0;

            for (int var6 = 0; var6 < var2; var6++) {
               var5 = var4 + 5;
               var4 += 19;
               if (var4 >= var3 / 3) {
                  break;
               }
            }

            dev.uwuclient.er.t var10 = dev.uwuclient.er.t.get();
            float var7 = var10.hudFromGui(var5 + 5);
            float var8 = var10.hudFromGui(101.0);
            float var9 = this.screenX() + this.screenWidth() / 2.0F;
            return Math.abs(var9 - var1.width / 2.0F) > var8 + this.screenWidth() / 2.0F ? 0.0F : Math.max(0.0F, var7 - this.screenY()) / this.scale();
         }
      } else {
         return 0.0F;
      }
   }
}
