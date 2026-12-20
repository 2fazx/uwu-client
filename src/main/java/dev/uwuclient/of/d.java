package dev.uwuclient.of;

import dev.uwuclient.eb.y;

public final class d extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.t range = this.section("Combat")
      .number(
         "range",
         "Target range",
         "How far to look for a player; actions still obey your normal reach",
         8.0,
         4.0,
         12.0,
         0.5,
         dev.uwuclient.eb.k.t.j.unit(" blocks")
      );
   public final dev.uwuclient.eb.k.t minDamage = this.number(
      "min_damage", "Minimum damage", "Minimum estimated damage to the target, in hearts", 2.0, 0.5, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥")
   );
   public final dev.uwuclient.eb.k.t delay = this.number(
      "delay", "Action delay", "Minimum ticks between crystal attacks and block placements", 2.0, 1.0, 10.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" ticks")
   );
   public final dev.uwuclient.eb.k.t turnSpeed = this.number(
      "turn_speed",
      "Turn speed",
      "Maximum combined camera turn per tick, with smooth acceleration and braking",
      25.0,
      5.0,
      90.0,
      5.0,
      dev.uwuclient.eb.k.t.j.unit("°/tick")
   );
   public final dev.uwuclient.eb.k.t maxSelf = this.section("Safety")
      .number(
         "max_self", "Maximum self damage", "Maximum estimated damage from your own crystal, in hearts", 3.0, 0.5, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥")
      );
   public final dev.uwuclient.eb.k.t keep = this.number(
      "keep", "Keep health", "Minimum health your own blasts must leave you, in hearts", 3.0, 1.0, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥")
   );
   public final dev.uwuclient.eb.k.v totem = this.bool(
      "totem", "Auto totem", "Equips a totem from inventory while stationary, safely swapping the current offhand item", true
   );
   public final dev.uwuclient.eb.k.v cover = this.bool("cover", "Obsidian cover", "Places reachable obsidian between you and dangerous crystals", true);
   public final dev.uwuclient.eb.k.v friends = this.bool(
      "ignore_friends", "Ignore friends", "Never targets the friends on your profile, and sets off no blast that would hurt them", true
   );
   public final dev.uwuclient.eb.k.v move = this.section("Movement")
      .bool("move", "Automatic movement", "Walks toward attacks or safer ground using normal movement input", true);
   public final dev.uwuclient.eb.k.v holes = this.bool("holes", "Seek safe holes", "Moves into nearby empty protected holes when the route is safe", true);
   public final dev.uwuclient.eb.k.t quiet = this.number(
      "quiet",
      "Wait after pressure",
      "Ticks without nearby crystal pressure before moving into a lower position",
      8.0,
      3.0,
      30.0,
      1.0,
      dev.uwuclient.eb.k.t.j.unit(" ticks")
   );

   public d() {
      super("crystal_aura", "Crystal Aura", "Controls aim, crystals and movement; disables other combat automation", "gem", dev.uwuclient.eb.b.COMBAT);
      this.holes.visibleWhen(this.move::enabled);
      this.quiet.visibleWhen(this.move::enabled);
   }

   @Override
   protected void onEnable() {
      t.stop();

      for (dev.uwuclient.eb.v var4 : new dev.uwuclient.eb.v[]{
         y.CRYSTAL_ASSIST, y.SILENT_AURA, y.AIM_ASSIST, y.AUTO_CLICKER, y.TRIGGERBOT, y.HIT_SELECT, y.W_TAP, y.MACE_BOT, y.SPEAR_LANCE
      }) {
         var4.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      t.stop();
   }

   public static boolean conflicts() {
      return y.CRYSTAL_ASSIST.enabled()
         || y.SILENT_AURA.enabled()
         || y.AIM_ASSIST.enabled()
         || y.AUTO_CLICKER.enabled()
         || y.TRIGGERBOT.enabled()
         || y.HIT_SELECT.enabled()
         || y.W_TAP.enabled()
         || y.MACE_BOT.enabled()
         || y.SPEAR_LANCE.enabled();
   }
}
