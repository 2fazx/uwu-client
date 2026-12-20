package dev.uwuclient.on;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;

public final class z extends v {
   public final y style = this.mode(
      "style", "Style", "Six signatures. One perfect centre.", "Vesper", new String[]{"Vesper", "Cross", "Halo", "Diamond", "Brackets", "Dot"}
   );
   public final y palette;
   public final y animation;
   public final y cooldown;
   public final y sound;
   public final t size = this.number("size", "Size", "Independent of HUD and GUI scale", 1.0, 0.6, 2.0, 0.05, t.j.MULTIPLIER);
   public final t thickness = this.number("thickness", "Thickness", "Bold strokes with a precise centre", 2.4, 1.0, 5.0, 0.2, t.j.unit(" px"));
   public final t gap;
   public final t length;
   public final t outline;
   public final t glow;
   public final t opacity;
   public final t speed;
   public final t breathing;
   public final t spread;
   public final t kick;
   public final t volume;
   public final dev.uwuclient.eb.k.v advanced;
   public final dev.uwuclient.eb.k.v dot;
   public final dev.uwuclient.eb.k.v targetTint;
   public final dev.uwuclient.eb.k.v hitMarker;
   public final dev.uwuclient.eb.k.v thirdPerson;
   public final dev.uwuclient.eb.k.v hideUsing;
   public final w primary;
   public final w secondary;
   public final w targetColor;

   public z() {
      super("custom_crosshair", "Custom Crosshair", "Your aim, in uwu client colours. Make it yours.", "crosshair", b.RENDER);
      this.palette = this.mode(
         "palette", "Palette", "Colours from the uwu client night sky", "uwu client", new String[]{"uwu client", "Frost", "Rose", "Custom"}
      );
      this.animation = this.mode("animation", "Idle animation", "The centre always stays still", "Breathe", new String[]{"Off", "Breathe", "Orbit"});
      this.advanced = this.bool("advanced", "Advanced settings", "Shape, light, reactions and sound", false);
      this.section("Shape & light");
      this.gap = this.number("gap", "Centre gap", "Clear space around your aim", 3.5, 1.0, 10.0, 0.5, t.j.unit(" px"));
      this.length = this.number("length", "Arm length", "Also changes the radius of closed shapes", 4.5, 2.0, 12.0, 0.5, t.j.unit(" px"));
      this.dot = this.bool("dot", "Centre dot", "A fixed, bright aiming point", true);
      this.outline = this.number("outline", "Outline", "Dark edge for bright backgrounds", 1.0, 0.0, 3.0, 0.25, t.j.unit(" px"));
      this.glow = this.number("glow", "Glow", "A soft violet halo around the strokes", 0.25, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.opacity = this.number("opacity", "Opacity", "Keep the crosshair clearly visible", 1.0, 0.25, 1.0, 0.05, t.j.PERCENT);
      this.primary = this.color("primary", "Primary colour", "Inner stroke", -1782273, false).followsAccent();
      this.secondary = this.color("secondary", "Secondary colour", "Outer stroke and orbit", -3243009, false).followsAccent();
      this.section("Motion & feedback");
      this.speed = this.number("speed", "Animation speed", "Zero freezes the decorative animation", 1.0, 0.0, 3.0, 0.1, t.j.MULTIPLIER);
      this.breathing = this.number("breathing", "Breathing amount", "Gentle movement of the outer strokes", 0.3, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.spread = this.number("spread", "Movement spread", "Visual response to walking; not weapon accuracy", 0.0, 0.0, 6.0, 0.5, t.j.unit(" px"));
      this.kick = this.number("kick", "Attack pulse", "Outer strokes open as you swing", 1.5, 0.0, 6.0, 0.5, t.j.unit(" px"));
      this.targetTint = this.bool("target_tint", "Target highlight", "Tint when aiming at a visible living entity", true);
      this.targetColor = this.color("target_color", "Target colour", "Soft rose when a target is in your sights", -21809, false);
      this.hitMarker = this.bool("hit_marker", "Hit confirmation", "A brief sparkle on server-confirmed damage you deal", true);
      this.cooldown = this.mode(
         "cooldown", "Attack indicator", "Auto follows Minecraft's crosshair indicator option", "Auto", new String[]{"Auto", "Ring", "Bar", "Off"}
      );
      this.sound = this.mode("sound", "Hit sound", "Only for confirmed hits; respects Client > Sound", "Off", new String[]{"Off", "Soft", "Chime"});
      this.volume = this.number("volume", "Hit volume", "Keep combat feedback subtle", 0.45, 0.0, 1.0, 0.05, t.j.PERCENT);
      this.section("Visibility");
      this.thirdPerson = this.bool("third_person", "Third person", "Also show the reticle in third person", false);
      this.hideUsing = this.bool("hide_using", "Hide while using items", "Fade while eating, blocking or drawing a bow", false);
      boolean var1 = false;

      for (d var3 : this.settings()) {
         if (var1) {
            var3.visibleWhen(this.advanced::enabled);
         }

         if (var3 == this.advanced) {
            var1 = true;
         }
      }

      this.primary.visibleWhen(() -> this.advanced.enabled() && this.palette.is("Custom"));
      this.secondary.visibleWhen(() -> this.advanced.enabled() && this.palette.is("Custom"));
      this.targetColor.visibleWhen(() -> this.advanced.enabled() && this.targetTint.enabled());
      this.volume.visibleWhen(() -> this.advanced.enabled() && !this.sound.is("Off"));
      this.speed.visibleWhen(() -> this.advanced.enabled() && !this.animation.is("Off"));
      this.breathing.visibleWhen(() -> this.advanced.enabled() && this.animation.is("Breathe"));
   }

   public void applyPreset(int var1) {
      boolean var2 = this.advanced.enabled();
      this.settings().forEach(var0 -> var0.reset());
      this.advanced.set(var2);
      if (var1 == 0) {
         this.style.set("Cross");
         this.animation.set("Off");
         this.size.set(0.85);
         this.glow.set(0.0);
         this.kick.set(0.0);
         this.targetTint.set(false);
      } else if (var1 == 2) {
         this.style.set("Halo");
         this.animation.set("Orbit");
         this.glow.set(0.55);
         this.spread.set(2.0);
         this.kick.set(3.0);
         this.sound.set("Chime");
      }
   }

   public int primaryColor() {
      String var1 = this.palette.get();

      return switch (var1) {
         case "Frost" -> -1967361;
         case "Rose" -> -9747;
         case "Custom" -> this.primary.get();
         default -> B0.m32(-1782273);
      };
   }

   public int secondaryColor() {
      String var1 = this.palette.get();

      return switch (var1) {
         case "Frost" -> -7946241;
         case "Rose" -> -32568;
         case "Custom" -> this.secondary.get();
         default -> B0.m32(-3243009);
      };
   }

   public void playHitSound() {
      if (!this.sound.is("Off")) {
         B0.m47(this.sound.is("Chime") ? h.ORBIT_TICK : h.CLICK, this.sound.is("Chime") ? 1.45F : 1.15F, this.volume.floatValue());
      }
   }

   @Override
   protected void onEnable() {
      B0.m94();
   }

   @Override
   protected void onDisable() {
      B0.m94();
   }
}
