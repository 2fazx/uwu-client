package dev.uwuclient.og;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import net.minecraft.class_310;
import net.minecraft.class_638;

public final class c extends v {
   public final y activation;
   public final t factor;
   public final t duration;
   public final t releaseDuration;
   public final t scrollSpeed;
   public final t sensitivity;
   public final dev.uwuclient.eb.k.v smooth;
   public final dev.uwuclient.eb.k.v scroll;
   public final dev.uwuclient.eb.k.v invertScroll;
   public final dev.uwuclient.eb.k.v remember;
   public final dev.uwuclient.eb.k.v autoSensitivity;
   public final dev.uwuclient.eb.k.v hideHand;
   public final dev.uwuclient.eb.k.v indicator;
   private final p lens = new p();
   private class_638 level;
   private long lastFrame;
   private int previousKey = -1;
   private String previousMode = "";

   public c() {
      super("zoom", "Zoom", "A smooth lens, one key away", "zoom-in", b.RENDER);
      this.setKey(67);
      this.enabledByDefault();
      this.section("Controls");
      this.activation = this.mode("activation", "Activation", "Hold the key or click to toggle", "Hold", new String[]{"Hold", "Toggle"});
      this.factor = this.number("factor", "Zoom amount", "Starting magnification", 4.0, 1.25, 32.0, 0.05, t.j.MULTIPLIER);
      this.section("Animation");
      this.smooth = this.bool("smooth", "Smooth zoom", "Ease gently into and out of focus", true);
      this.duration = this.number("duration", "Zoom in", "Time to settle into focus", 240.0, 80.0, 800.0, 10.0, t.j.unit(" ms"));
      this.duration.visibleWhen(this.smooth::enabled);
      this.releaseDuration = this.number("release_duration", "Zoom out", "Time to return to your normal view", 180.0, 80.0, 800.0, 10.0, t.j.unit(" ms"));
      this.releaseDuration.visibleWhen(this.smooth::enabled);
      this.section("Scroll wheel");
      this.scroll = this.bool("scroll", "Scroll to adjust", "Fine-tune zoom without changing slots", true);
      this.scrollSpeed = this.number("scroll_speed", "Scroll step", "Magnification change per wheel notch", 0.15, 0.02, 0.5, 0.01, t.j.PERCENT);
      this.scrollSpeed.visibleWhen(this.scroll::enabled);
      this.invertScroll = this.bool("invert_scroll", "Reverse scroll", "Scroll down to move closer", false);
      this.invertScroll.visibleWhen(this.scroll::enabled);
      this.remember = this.bool("remember", "Remember zoom", "Keep your scrolled amount for next time", false);
      this.remember.visibleWhen(this.scroll::enabled);
      this.section("Camera & display");
      this.autoSensitivity = this.bool("auto_sensitivity", "Adaptive sensitivity", "Keep aiming precise at every distance", true);
      this.sensitivity = this.number("sensitivity", "Aim speed", "Fine-tune mouse speed while zoomed", 1.0, 0.1, 2.0, 0.05, t.j.PERCENT);
      this.sensitivity.visibleWhen(this.autoSensitivity::enabled);
      this.hideHand = this.bool("hide_hand", "Hide hand", "Keep held items out of the view", true);
      this.indicator = this.bool("indicator", "Zoom indicator", "A small magnification readout", true);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   @Override
   protected void onDisable() {
      this.lens.reset();
   }

   private boolean available(class_310 var1) {
      return this.enabled()
         && this.key() != -1
         && var1.field_1687 != null
         && var1.field_1724 != null
         && var1.field_1724.method_5805()
         && var1.field_1755 == null
         && var1.method_18506() == null
         && var1.method_1569()
         && var1.field_1729.method_1613();
   }

   private boolean syncContext(class_310 var1) {
      if (var1.field_1687 != this.level || this.key() != this.previousKey || !this.activation.get().equals(this.previousMode)) {
         this.lens.reset();
         this.level = var1.field_1687;
         this.previousKey = this.key();
         this.previousMode = this.activation.get();
      }

      boolean var2 = this.available(var1);
      if (!var2) {
         this.lens.cancel();
      }

      if (var1.field_1687 == null || var1.field_1724 == null || !var1.method_1569()) {
         this.lens.reset();
      }

      return var2;
   }

   public void onKey(int var1, int var2) {
      boolean var3 = this.syncContext(class_310.method_1551());
      if (var1 == this.key() && var1 != -1) {
         if (var2 == 0) {
            this.lens.release(this.activation.is("Toggle"));
         } else if (var2 == 1 && var3) {
            this.lens.press(this.activation.is("Toggle"), this.factor.get());
         }
      }
   }

   public boolean onScroll(double var1, double var3) {
      if (this.syncContext(class_310.method_1551()) && this.lens.active() && this.scroll.enabled()) {
         double var5 = var3 == 0.0 ? -var1 : var3;
         if (Double.isFinite(var5) && var5 != 0.0) {
            this.lens.scroll(this.invertScroll.enabled() ? -var5 : var5, this.scrollSpeed.get());
            if (this.remember.enabled()) {
               this.factor.set(this.lens.targetFactor());
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void frame() {
      class_310 var1 = class_310.method_1551();
      this.syncContext(var1);
      long var2 = System.nanoTime();
      double var4 = this.lastFrame == 0L ? 0.0 : Math.max(0.0, (var2 - this.lastFrame) / 1.0E9);
      this.lastFrame = var2;
      double var6 = !this.smooth.enabled() ? 0.0 : this.lens.active() ? this.duration.get() : this.releaseDuration.get() / 1000.0;
      this.lens.advance(var4, var6);
   }

   public double magnification() {
      return this.lens.factor();
   }

   public boolean active() {
      return this.lens.active();
   }

   public float presence() {
      return (float)Math.min(1.0, Math.log(this.magnification()) / Math.log(1.25));
   }

   public boolean hidesHand() {
      return this.hideHand.enabled() && this.magnification() > 1.01;
   }

   public double mouseScale() {
      return this.autoSensitivity.enabled() && !(this.magnification() <= 1.0)
         ? (1.0 + (this.sensitivity.get() - 1.0) * this.presence()) / this.magnification()
         : 1.0;
   }
}
