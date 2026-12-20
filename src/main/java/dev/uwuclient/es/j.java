package dev.uwuclient.es;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class j extends v {
   public static final String COOLDOWN = "Cooldown";
   public static final String CPS = "CPS";
   public final y timing = this.section("Clicks")
      .mode("timing", "Timing", "Fully charged hits (1.9+) or clicks per second (1.8 servers)", "Cooldown", "Cooldown", "CPS");
   public final t minCps = this.number("min_cps", "Min CPS", null, 10.0, 1.0, 20.0, 1.0, t.j.INTEGER);
   public final t maxCps = this.number("max_cps", "Max CPS", null, 13.0, 1.0, 20.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v weaponOnly = this.section("Activation")
      .bool("weapon_only", "Weapon only", "Only with a sword, axe, spear, mace or trident in hand", true);
   public final dev.uwuclient.eb.k.v friends = this.section("Targets")
      .bool("ignore_friends", "Ignore friends", "No clicks while your crosshair is on a friend from your profile", true);

   public j() {
      super("auto_clicker", "Auto Clicker", "Clicks for you while you hold attack", "mouse-left", b.COMBAT);
      this.minCps.visibleWhen(() -> this.timing.is("CPS"));
      this.maxCps.visibleWhen(() -> this.timing.is("CPS"));
   }

   public double slowestCps() {
      return Math.min(this.minCps.get(), this.maxCps.get());
   }

   public double fastestCps() {
      return Math.max(this.minCps.get(), this.maxCps.get());
   }
}
