package dev.uwuclient.qr;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;

public final class z extends v {
   public static final String COOLDOWN = "Cooldown";
   public static final String CPS = "CPS";
   public final t range = this.section("Aim")
      .number("range", "Range", "How far it hits, never further than your own reach", 3.0, 2.0, 6.0, 0.1, t.j.unit(" blocks"));
   public final t fov = this.number("fov", "FOV", "How far from where you look it picks a target", 120.0, 30.0, 360.0, 10.0, t.j.unit("°"));
   public final t turnSpeed = this.number("turn_speed", "Turn speed", "How fast your aim turns towards the target", 360.0, 90.0, 1080.0, 30.0, t.j.unit("°/s"));
   public final y timing = this.section("Attack")
      .mode("timing", "Timing", "Fully charged hits (1.9+) or clicks per second (1.8 servers)", "Cooldown", "Cooldown", "CPS");
   public final t minCps = this.number("min_cps", "Min CPS", null, 9.0, 1.0, 20.0, 1.0, t.j.INTEGER);
   public final t maxCps = this.number("max_cps", "Max CPS", null, 12.0, 1.0, 20.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v weaponOnly = this.bool("weapon_only", "Weapon only", "Only with a sword, axe, spear, mace or trident in hand", true);
   public final dev.uwuclient.eb.k.v players = this.section("Targets")
      .bool("players", "Players", "Players outside your team, including those hidden from the tab list", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final dev.uwuclient.eb.k.v friends = this.bool("ignore_friends", "Ignore friends", "Never aims at the friends on your profile", true);
   public final dev.uwuclient.eb.k.v marker = this.section("Look").bool("marker", "Target marker", "A soft ring around the one you are fighting", true);

   public z() {
      super("silent_aura", "Silent Aura", "Aims and hits for you, your view stays yours", "locate-fixed", b.COMBAT);
      this.minCps.visibleWhen(() -> this.timing.is("CPS"));
      this.maxCps.visibleWhen(() -> this.timing.is("CPS"));
   }

   public double slowestCps() {
      return Math.min(this.minCps.get(), this.maxCps.get());
   }

   public double fastestCps() {
      return Math.max(this.minCps.get(), this.maxCps.get());
   }

   @Override
   protected void onDisable() {
      B0.m64();
   }
}
