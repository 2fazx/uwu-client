package dev.uwuclient.u;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class e extends v {
   public final y knife = this.mode(
      "knife", "Knife", "The knife your swords become", q.KINDS.getFirst().name(), q.KINDS.stream().map(k::name).toArray(String[]::new)
   );
   private final Map<String, y> camos = new HashMap<>();
   public final dev.uwuclient.eb.k.k inspectKey = this.add(
      new dev.uwuclient.eb.k.k("inspect_key", "Inspect key", "Inspect your knife; press again to line up the next", 73)
   );
   public final dev.uwuclient.eb.k.v idleTricks = this.section("Tricks")
      .bool("idle_tricks", "Idle tricks", "Plays with your knife while you stand still", true);
   public final dev.uwuclient.eb.k.t interval = this.number(
      "interval", "Trick interval", "Seconds of standing still between tricks", 8.0, 3.0, 30.0, 1.0, var0 -> Math.round(var0) + " s"
   );
   public final dev.uwuclient.eb.k.v autoInspect = this.bool("auto_inspect", "Auto inspect", "Now and then you look your knife over by yourself", true);
   public final dev.uwuclient.eb.k.v walkTricks = this.bool(
      "walk_tricks", "Walking tricks", "Plays with your knife as you walk: tosses, spins, a look at it", true
   );
   public final dev.uwuclient.eb.k.t walkInterval = this.number(
      "walk_interval", "Walk interval", "Seconds of walking between tricks", 3.0, 1.0, 20.0, 1.0, var0 -> Math.round(var0) + " s"
   );
   public final dev.uwuclient.eb.k.v rare = this.bool("rare", "Rare animations", "Now and then a rare draw or inspect instead of the usual one", true);
   public final dev.uwuclient.eb.k.t speed = this.number(
      "speed", "Animation speed", "Tempo of every trick", 1.0, 0.65, 1.5, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER
   );
   public final dev.uwuclient.eb.k.v draw = this.bool("draw", "Draw animation", "A flourish when a sword comes into your hand", true);
   public final dev.uwuclient.eb.k.t walkSway = this.number(
      "walk_sway", "Walk sway", "How far your knife sways as you walk and run", 1.0, 0.0, 2.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v slashes = this.bool("slashes", "Knife attacks", "Your attacks cut, hook and stab with the knife", true);
   public final dev.uwuclient.eb.k.v sounds = this.section("Sound").bool("sounds", "Trick sounds", "Clean steel sounds for every flip, spin and catch", true);
   public final y attackSounds = this.mode(
      "attack_sounds", "Attack sounds", "A swish on every attack, a cut when it hits", "Knife", new String[]{"Knife", "Knife and sword", "Sword"}
   );
   public final dev.uwuclient.eb.k.t volume = this.number("volume", "Volume", "Of the knife's sounds", 0.7, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.v offhand = this.section("Placement")
      .bool("offhand", "Off-hand knives", "Swords in your other hand become knives too", true);
   public final dev.uwuclient.eb.k.t size = this.number(
      "size", "Knife size", "How large the knife is drawn", 1.0, 0.7, 1.3, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );

   public e() {
      super("knives", "Knives", "Your swords as a butterfly knife and more: tricks, camos, sounds", "sword", dev.uwuclient.eb.b.COSMETICS);
      this.interval.visibleWhen(this.idleTricks::enabled);
      this.autoInspect.visibleWhen(this.idleTricks::enabled);
      this.walkInterval.visibleWhen(this.walkTricks::enabled);
      this.volume.visibleWhen(() -> this.sounds.enabled() || !this.attackSounds.is("Sword"));

      for (k var2 : q.KINDS) {
         List var3 = var2.camos();
         y var4 = this.add(new y("camo_" + var2.id(), var2.name() + " camo", "Remembered for this knife", (String)var3.getFirst(), var3));
         this.camos.put(var2.id(), var4);
      }
   }

   public y camoSetting(k var1) {
      return this.camos.get(var1.id());
   }

   public boolean pickerSetting(d<?> var1) {
      return var1 == this.knife || this.camos.containsValue(var1);
   }

   @Override
   protected void onDisable() {
      B0.m215();
   }
}
