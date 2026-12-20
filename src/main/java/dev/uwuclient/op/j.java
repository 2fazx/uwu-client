package dev.uwuclient.op;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;

public final class j extends v {
   public static final String SMART = "Smart";
   public static final String CPS = "CPS";
   public final y timing = this.section("Hits")
      .mode("timing", "Timing", "Each hit the moment it counts (1.9+), or clicks per second (1.8 servers)", "Smart", "Smart", "CPS");
   public final t cps = this.number("cps", "CPS", "Clicks per second while your crosshair is on someone", 10.0, 1.0, 20.0, 1.0, t.j.INTEGER);
   public final dev.uwuclient.eb.k.v hurtTime = this.bool("hurt_time", "Hurt time", "A hit waits while the target cannot take damage", true);
   public final dev.uwuclient.eb.k.v crits = this.bool("crits", "Critical hits", "In a jump, a hit waits until you fall, so it crits", true);
   public final dev.uwuclient.eb.k.v shields = this.bool("shields", "Shields", "Holds back at a raised shield, unless your axe can break it", true);
   public final dev.uwuclient.eb.k.v weaponOnly = this.section("Activation")
      .bool("weapon_only", "Weapon only", "Only with a sword, axe, spear, mace or trident in hand", true);
   public final dev.uwuclient.eb.k.v cue = this.bool("cue", "Lock-on cue", "Soft brackets round your crosshair close in as the next hit comes", true);
   public final dev.uwuclient.eb.k.v players = this.section("Targets")
      .bool("players", "Players", "Players outside your team, including those hidden from the tab list", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final dev.uwuclient.eb.k.v friends = this.bool("ignore_friends", "Ignore friends", "Never hits the friends on your profile", true);

   public j() {
      super("triggerbot", "Triggerbot", "Hits the moment your crosshair is on your target", "focus", b.COMBAT);
      this.cps.visibleWhen(() -> this.timing.is("CPS"));
      this.hurtTime.visibleWhen(() -> this.timing.is("Smart"));
      this.crits.visibleWhen(() -> this.timing.is("Smart"));
   }

   @Override
   protected void onDisable() {
      B0.m439();
   }
}
