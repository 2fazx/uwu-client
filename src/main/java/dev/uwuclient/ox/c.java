package dev.uwuclient.ox;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class c extends v {
   public static final String ORIGINAL = "Original";
   public static final String ACCENT = "Accent";
   public static final String CUSTOM = "Custom";
   public final dev.uwuclient.eb.k.y style = this.mode(
      "style", "Sky style", "Eight living skies, including rain clouds, winter white and fire", "Galaxy", y.names()
   );
   public final dev.uwuclient.eb.k.y palette = this.mode("palette", "Palette", "The colours of your dimension", "uwu client", a.names());
   public final List<c.m> colours = this.colours();
   public final t intensity = this.number("intensity", "Pattern intensity", "The depth and glow of the flowing patterns", 0.8, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t speed = this.number("speed", "Animation speed", "How fast everything drifts and flows", 1.0, 0.0, 3.0, 0.05, t.j.MULTIPLIER);
   public final t liveliness = this.number("liveliness", "Liveliness", "How much it swirls, twinkles and breathes", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t breathing = this.number("breathing", "Breathing speed", "Tempo of the glow that pulses through it", 1.0, 0.0, 3.0, 0.05, t.j.MULTIPLIER);
   public final t nebula = this.number("nebula", "Nebula", "Glowing clouds of cosmic dust", 0.8, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t stars = this.number("stars", "Stars", "How many stars fill the sky", 0.75, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v shootingStars = this.bool("shooting_stars", "Shooting stars", "Streaks of light, and now and then a shower", true);
   public final dev.uwuclient.eb.k.v comets = this.bool("comets", "Comets", "Now and then a comet crosses the sky", true);
   public final t aurora = this.number("aurora", "Aurora", "Curtains of light drifting overhead", 0.55, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.y planet = this.mode(
      "planet", "Planet", "A detailed 3D world with cloud layers, rings and orbiting moons", "World", new String[]{"Off", "Giant", "World"}
   );
   public final dev.uwuclient.eb.k.v singularity = this.bool("singularity", "Singularity", "A black hole that bends the light around it", true);
   public final dev.uwuclient.eb.k.v sunAndMoon = this.bool("sun_moon", "Sun & moon", "Keep track of the time of day", true);
   public final t daylight = this.number("daylight", "Daylight", "How much the day brightens the sky", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t brightness = this.number("brightness", "Brightness", null, 1.0, 0.5, 1.5, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v clouds = this.bool("clouds", "Tint clouds", "Clouds take on the colours of the sky", true);
   public final dev.uwuclient.eb.k.v steady = this.bool("steady", "Steady sky", "The sky stays still while you walk", true);
   public final dev.uwuclient.eb.k.y quality = this.mode("quality", "Quality", "Detail versus frame rate", "High", new String[]{"Low", "Medium", "High"});

   public c() {
      super("sky", "Sky", "Eight living skies, from cosmic light to snow clouds and fire", "orbit", b.RENDER);
      this.palette.visibleWhen(this::galaxy);
      this.intensity.visibleWhen(() -> !this.galaxy());
      this.nebula.visibleWhen(this::galaxy);
      this.stars.visibleWhen(this::galaxy);
      this.breathing.visibleWhen(() -> this.liveliness.get() > 0.0);
      this.shootingStars.visibleWhen(() -> this.galaxy() && this.stars.get() > 0.0);
      this.comets.visibleWhen(this::galaxy);
      this.aurora.visibleWhen(this::galaxy);
      this.planet.visibleWhen(this::galaxy);
      this.singularity.visibleWhen(this::galaxy);
      this.sunAndMoon.visibleWhen(this::galaxy);
      this.clouds.visibleWhen(this::galaxy);
   }

   public boolean galaxy() {
      return this.style.is("Galaxy");
   }

   public c.m current() {
      return this.colours.get(this.style.index());
   }

   public boolean colourSetting(dev.uwuclient.eb.k.d<?> var1) {
      for (c.m var3 : this.colours) {
         if (var1 == var3.mode || var1 == var3.own) {
            return true;
         }
      }

      return false;
   }

   private List<c.m> colours() {
      ArrayList var1 = new ArrayList();

      for (y var5 : (y[])((y[])EnumValues.values(y.class))) {
         String var6 = var5.label.toLowerCase(Locale.ROOT);
         int var7 = var5 == y.GALAXY ? a.UWUCLIENT.tint.key() : var5.tint.key();
         dev.uwuclient.eb.k.y var8 = this.mode(
            var6 + "_colors", "Colours", "Its own colours, your accent, or one you pick", "Original", new String[]{"Original", "Accent", "Custom"}
         );
         w var9 = this.color(var6 + "_color", "Colour", "The colour this sky takes on", 0xFF000000 | var7, false);
         var8.visibleWhen(() -> this.style.is(var5.label));
         var9.visibleWhen(() -> this.style.is(var5.label) && var8.is("Custom"));
         var1.add(new c.m(var5, var8, var9));
      }

      return List.copyOf(var1);
   }

   public record m(y style, dev.uwuclient.eb.k.y mode, w own) {
      public boolean original() {
         return this.mode.is("Original");
      }

      public int colour() {
         return (this.mode.is("Accent") ? B0.m49() : this.own.get()) & 16777215;
      }
   }
}
