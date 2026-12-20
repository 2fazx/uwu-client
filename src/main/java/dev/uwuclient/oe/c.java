package dev.uwuclient.oe;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B2;

public final class c extends v {
   public final t speed = this.section("Aim")
      .number("speed", "Speed", "How fast your crosshair is pulled to the target", 120.0, 30.0, 360.0, 10.0, t.j.unit("°/s"));
   public final t fov = this.number("fov", "FOV", "How far from your crosshair it picks a target", 60.0, 20.0, 180.0, 10.0, t.j.unit("°"));
   public final t range = this.number("range", "Range", "How far away a target may be", 4.0, 2.0, 8.0, 0.1, t.j.unit(" blocks"));
   public final dev.uwuclient.eb.k.v vertical = this.bool("vertical", "Vertical", "Also pulls up and down, not only sideways", false);
   public final dev.uwuclient.eb.k.v clicking = this.section("Activation")
      .bool("clicking", "While clicking", "Only while you hold or click the attack button", true);
   public final dev.uwuclient.eb.k.v weaponOnly = this.bool("weapon_only", "Weapon only", "Only with a sword, axe, spear, mace or trident in hand", true);
   public final dev.uwuclient.eb.k.v players = this.section("Targets")
      .bool("players", "Players", "Players outside your team, including those hidden from the tab list", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final dev.uwuclient.eb.k.v friends = this.bool("ignore_friends", "Ignore friends", "Never pulls towards the friends on your profile", true);

   public c() {
      super("aim_assist", "Aim Assist", "Gently pulls your crosshair onto your target", "target", b.COMBAT);
   }

   @Override
   protected void onDisable() {
      B2.m0();
   }
}
