package dev.uwuclient.n;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.y;

public final class m extends v {
   public final dev.uwuclient.eb.k.t delay = this.section("Hold")
      .number(
         "delay",
         "Max delay",
         "The longest your targets are shown in the past. Everything else waits as long, your ping as others see it too",
         800.0,
         50.0,
         1000.0,
         25.0,
         dev.uwuclient.eb.k.t.j.unit(" ms")
      );
   public final dev.uwuclient.eb.k.t extraReach = this.number(
      "extra_reach",
      "Extra reach",
      "How much farther than your reach a target may really be when you hit it. The server takes hits up to 3 blocks extra",
      3.0,
      0.5,
      3.0,
      0.1,
      dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.v smart = this.bool(
      "smart", "Smart", "Holds only while it wins you a hit: your target really is out of reach, shown closer, and the hit still counts", true
   );
   public final dev.uwuclient.eb.k.v fightsOnly = this.bool(
      "fights_only", "Only in fights", "Only within 3 seconds of hitting or being hit, so the world never lags outside a fight", true
   );
   public final dev.uwuclient.eb.k.v players = this.section("Targets")
      .bool("players", "Players", "Players outside your team, including those hidden from the tab list", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final dev.uwuclient.eb.k.v friends = this.bool("ignore_friends", "Ignore friends", "Never holds for the friends on your profile", true);
   public final dev.uwuclient.eb.k.v ghost = this.section("Ghost")
      .bool("ghost", "Ghost", "A glowing ghost where your target really is, next to where it is shown", true);
   public final y palette = this.mode("palette", "Palette", "The colours of the ghost and its glow", "uwu client", dev.uwuclient.et.s.names())
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final dev.uwuclient.eb.k.w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.t glow = this.number(
      "glow", "Glow", "A soft halo of light around the ghost", 0.6, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t motionBlur = this.number(
      "motion_blur", "Motion blur", "How far its glow trails behind the ghost as it moves", 0.6, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );

   public m() {
      super("backtrack", "Backtrack", "Shows your targets a moment in the past, so you still hit them as they back off", "history", dev.uwuclient.eb.b.COMBAT);
      this.palette.visibleWhen(this.ghost::enabled);
      this.color.visibleWhen(() -> this.ghost.enabled() && this.palette.is("Custom"));
      this.glow.visibleWhen(this.ghost::enabled);
      this.motionBlur.visibleWhen(this.ghost::enabled);
      b.init();
   }

   @Override
   protected void onDisable() {
      b.disabled();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return dev.uwuclient.ey.d.of(this);
   }
}
