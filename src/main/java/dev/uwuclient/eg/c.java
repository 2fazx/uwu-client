package dev.uwuclient.eg;

import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.o_.z;

public final class c extends z {
   public final t range = this.section("Combat")
      .number("search_range", "Target range", "Search distance; attacks still use normal weapon reach", 160.0, 48.0, 512.0, 1.0, t.j.unit(" blocks"));
   public final t aimSpeed = this.number(
      "aim_speed", "Aim speed", "Uses Aim Assist's smooth visible mouse motion, in degrees per second", 240.0, 90.0, 540.0, 15.0, t.j.unit("°/s")
   );
   public final t aggression = this.number(
      "aggression", "Aggression", "Close distance and hold useful attacking positions while keeping escape routes open", 0.8, 0.0, 1.0, 0.05, t.j.PERCENT
   );
   public final v breakShields = this.bool(
      "break_shields", "Break shields immediately", "Uses Shield Breaker's uncharged axe tap, then returns to sword combat", true
   );
   public final v crits = this.bool(
      "crits", "Adaptive critical hits", "Take immediate openings and time jumps during recharge when the opponent stays close", true
   );
   public final v ranged = this.bool(
      "ranged", "Shoot elevated opponents", "Use a bow or crossbow with arrows when a higher opponent is out of melee reach", true
   );
   public final t delay = this.number("delay", "Action delay", "Minimum ticks between utility interactions", 4.0, 2.0, 12.0, 1.0, t.j.unit(" ticks"));
   public final v friends = this.bool("friends", "Ignore friends", "Protect friends and teammates from attacks and traps", true);
   public final v movement = this.section("Movement")
      .bool("movement", "Automatic movement", "Approach, keep distance and retreat over locally checked terrain", true);
   public final v escape = this.bool("escape", "Escape corners", "Prefer open routes; mine a safe exit when physically trapped", true);
   public final v dig = this.bool("dig", "Mine an escape", "Open a safe exit when trapped and use a pickaxe for obsidian", true);
   public final v counterTower = this.bool("counter_tower", "Counter towers", "Mine reachable support blocks or build up beside a higher opponent", true);
   public final v webs = this.section("Utilities")
      .bool("webs", "Trap with cobwebs", "Only place after a hit when the predicted opponent overlaps a reachable web", true);
   public final v water = this.bool("water", "Water rescue", "Escape webs, extinguish fire and try reachable water clutches", true);
   public final v waterTunnel = this.bool(
      "water_tunnel", "Flood low passages", "Experimental: flood a dry low escape tunnel. This strategy flagged on the local Grim server", false
   );
   public final v drain = this.bool(
      "drain", "Drain water", "Collect an opponent's reachable water source with an empty bucket and recover rescue water after escape", true
   );
   public final v lava = this.bool("lava", "Use lava", "Place lava only at a trapped opponent away from you and allies", false);
   public final v heal = this.section("Survival").bool("heal", "Automatic healing", "Eat golden apples; allow the normal consumption time", true);
   public final v heads = this.bool(
      "golden_heads", "Golden Heads", "Recognise Golden Head names with hearts or suffixes; prefer them when healing is urgent", true
   );
   public final t healAt = this.number("heal_at", "Heal below", "Health threshold for golden apples", 7.0, 2.0, 10.0, 0.5, t.j.unit(" ♥"));
   public final v food = this.bool("food", "Eat food", "Keep hunger above seven drumsticks using ordinary food", true);
   public final v shield = this.bool("shield", "Use shield", "Block while a nearby opponent's weapon is ready and your attack recharges", true);
   public final v totem = this.bool("totem", "Emergency totem", "Equip a totem at low health, preserving the displaced offhand item", true);
   public final v inventory = this.section("Inventory")
      .bool("inventory", "Automatic inventory", "Find equipment in any slot and swap supplies into an available hotbar slot while stopped", true);
   public final v status = this.bool("status", "Show status", "Display the current decision above the hotbar", true);
   public final v ready = this.section("Match")
      .bool("ready", "Ready up", "In a practice server's waiting room it waits a moment, then hits the start gate", true);
   public final t readyDelay = this.number(
      "ready_delay", "Ready after", "How long it waits in the waiting room before hitting the gate", 2.5, 0.5, 10.0, 0.5, t.j.unit(" s")
   );
   public final v advance = this.bool(
      "advance", "Walk into the arena", "When the match starts it walks straight on until an opponent is within its search range", true
   );
   public final v behindMenus = this.bool(
      "behind_menus", "Keep playing in menus", "With the Esc menu or the chat open it plays on; the server sees no difference", true
   );

   public c() {
      super("uhc_bot", "UHC Bot", "Autonomous UHC combat, web escapes, healing and inventory management", "swords");
      this.healAt.visibleWhen(this.heal::enabled);
      this.readyDelay.visibleWhen(this.ready::enabled);
      this.waterTunnel.visibleWhen(this.water::enabled);
   }

   @Override
   public boolean blank() {
      return false;
   }

   static dev.uwuclient.eb.v[] competitors() {
      return new dev.uwuclient.eb.v[]{
         y.CRYSTAL_ASSIST,
         y.CRYSTAL_AURA,
         y.SILENT_AURA,
         y.AIM_ASSIST,
         y.AUTO_CLICKER,
         y.TRIGGERBOT,
         y.HIT_SELECT,
         y.W_TAP,
         y.HIT_FLICK,
         y.SHIELD_BREAKER,
         y.MACE_BOT,
         y.SPEAR_LANCE,
         y.VELOCITY,
         y.AUTO_TOTEM,
         y.AUTO_TOOL,
         y.BACKTRACK,
         y.TARGET_STRAFE,
         y.CLICK_PEARL,
         y.AUTO_POTION,
         y.AUTO_GAPPLE,
         y.FAKE_LAG
      };
   }

   public static boolean conflicts() {
      for (dev.uwuclient.eb.v var3 : competitors()) {
         if (var3.enabled()) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected void onEnable() {
      B2.m134();

      for (dev.uwuclient.eb.v var4 : competitors()) {
         var4.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      B2.m134();
   }
}
