package dev.uwuclient.w;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B0;

public final class y extends v {
   public final dev.uwuclient.eb.k.y mode = this.section("Weather").mode("mode", "Weather", "Choose the atmosphere around you", "Rain", "Rain", "Snow", "Fire");
   public final t intensity = this.number("intensity", "Intensity", "From a gentle shower to heavy precipitation", 1.0, 0.1, 2.0, 0.05, t.j.PERCENT);
   public final t wind = this.number("wind", "Wind", "The strength of the moving gusts", 0.45, 0.0, 2.0, 0.05, t.j.PERCENT);
   public final t size = this.number("size", "Drop size", "The size of droplets, crystals and embers", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t range = this.number("range", "Range", "How far around you the drops fall, in blocks", 24.0, 8.0, 40.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v ground = this.section("Surfaces")
      .bool("ground", "Ground effects", "Glassy wet ground, snow or embers, far and wide", true);
   public final t coverage = this.number("coverage", "Coverage", "How much of the open ground is covered", 0.85, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v reflections = this.bool("reflections", "Reflections", "Mirror the scenery, not only the sky", true);
   public final dev.uwuclient.eb.k.v storm = this.section("Storm").bool("storm", "Thunderstorm", "Branching lightning with distant rolling thunder", false);
   public final t lightning = this.number(
      "lightning", "Lightning", "Brightness of the lightning and its glow; zero turns flashes off", 0.65, 0.0, 1.0, 0.05, t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v sound = this.section("Sound").bool("sound", "Weather sounds", "Original soundscapes that follow the weather", true);
   public final t volume = this.number("volume", "Volume", "Also follows Minecraft's Weather and Master volume", 0.65, 0.0, 1.0, 0.05, t.j.PERCENT);

   public y() {
      super("weather", "Weather", "Sculpt the weather: glassy rain, soft snowfall and ember showers", "cloud-rain", b.RENDER);
      this.coverage.visibleWhen(this.ground::enabled);
      this.reflections.visibleWhen(() -> this.ground.enabled() && this.mode.is("Rain"));
      this.storm.visibleWhen(() -> this.mode.is("Rain"));
      this.lightning.visibleWhen(() -> this.mode.is("Rain") && this.storm.enabled());
      this.volume.visibleWhen(this.sound::enabled);
   }

   @Override
   protected void onDisable() {
      B0.m12();
   }
}
