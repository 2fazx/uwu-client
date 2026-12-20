package dev.uwuclient.e;

import dev.uwuclient.er.w;
import dev.uwuclient.o.p;

final class x extends p {
   private static final float RADIUS = 11.0F;
   private static final float DIVIDER = 9.0F;
   private final a owner;
   private final u view = new u();
   private final u.z style = new u.z();
   private final n lyrics = new n();
   private final n.h lyricsStyle = new n.h();
   private final dev.uwuclient.ex.z controls = dev.uwuclient.ex.z.smooth(1.0F);
   private boolean controlsSet;
   private s state;

   x(a var1) {
      super("spotify_player_card", "Spotify Player", "The song that plays and its controls", "music", 1.0, 1.0, var1, "player_", 0.6);
      this.owner = var1;
   }

   @Override
   protected boolean shown() {
      return this.owner.enabled() && this.owner.showsPlayer();
   }

   boolean shownOnScreen() {
      return this.shown() && this.onScreen();
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.owner.frame(var1);
      return this.owner.visible(q.get().live());
   }

   private s state(dev.uwuclient.o.t var1) {
      return q.get().pick(var1.editing);
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.owner.frame(var1);
      this.state = this.state(var1);
      String var4 = this.owner.controls.get();

      float var3 = switch (var4) {
         case "Always" -> 1.0F;
         case "In chat" -> var1.editing ? 1.0F : 0.0F;
         default -> 0.0F;
      };
      if (!this.controlsSet) {
         this.controls.snap(var3);
         this.controlsSet = true;
      }

      float var6 = this.controls.target(var3).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      this.styleFor(var1);
      float var7 = u.height(var6);
      if (this.owner.combined()) {
         var7 += 9.0F + n.reservedHeight(this.lyricsStyle) + 2.0F;
      }

      var2[0] = 216.0F;
      var2[1] = var7;
   }

   private void styleFor(dev.uwuclient.o.t var1) {
      this.style.art = this.owner.art.enabled();
      this.style.visualizer = this.owner.visualizer.enabled();
      this.style.albumColors = this.owner.colors.is("Album");
      this.style.shadow = this.needsShadow();
      n.h var2 = this.lyricsStyle;
      var2.width = 198.0F;
      var2.lines = this.owner.lines.intValue();
      var2.big = 13.5F;
      var2.small = 10.5F;
      var2.gap = 4.0F;
      var2.align = dev.uwuclient.er.o.b.LEFT;
      var2.sweep = this.owner.sweep.enabled();
      var2.glow = this.owner.glow.enabled();
      var2.shadow = this.needsShadow();
      var2.bottom = false;
   }

   @Override
   protected void render(w var1, dev.uwuclient.o.t var2) {
      s var3 = this.state != null ? this.state : this.state(var2);
      if (var3.track() != null) {
         float var4 = this.contentWidth();
         float var5 = this.contentHeight();
         var1.pushAlpha(this.owner.pausedAlpha(var3));
         this.panel(var1, 0.0F, 0.0F, var4, var5, 11.0F);
         float var6 = this.controls.value();
         this.view.render(var1, var3, this.style, var6, this.pointerX(), this.pointerY(), var2.dt, var2.time);
         if (this.owner.combined()) {
            float var7 = u.height(var6) + 4.5F - 2.0F;
            var1.rect(9.0F, var7, var4 - 18.0F, 1.0F, 352321535);
            this.lyricsStyle.accent = this.style.albumColors ? var3.accent() : dev.uwuclient.e7.w.PURPLE;
            this.lyrics.render(var1, 9.0F, var7 + 4.5F + 1.0F, this.lyricsStyle, var3, var2.dt, var2.time);
         }

         var1.popAlpha();
      }
   }

   @Override
   protected boolean pointerDown(float var1, float var2, int var3) {
      s var4 = this.state;
      return var4 != null && var4.track() != null && this.view.down(var1, var2, this.controls.value(), var4, this.style);
   }

   @Override
   protected void pointerDrag(float var1, float var2) {
      if (this.state != null) {
         this.view.drag(var1, var2, this.state);
      }
   }

   @Override
   protected void pointerUp(float var1, float var2) {
      if (this.state != null) {
         this.view.up(var1, var2, this.state);
      }
   }

   @Override
   protected boolean pointerScroll(float var1, float var2, double var3) {
      s var5 = this.state;
      return var5 != null
         && var5.track() != null
         && this.view.scroll(var1, var2, var3, this.controls.value(), var5, this.style, this.owner.volumeStep.floatValue());
   }

   @Override
   protected String editorHint(float var1, float var2) {
      s var3 = this.state;
      return var3 != null && var3.track() != null ? this.view.hint(var1, var2, this.controls.value(), var3, this.style) : null;
   }
}
