package dev.uwuclient.o_.h;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.o_.z;

public final class b extends z {
   public static final String SMART = "Smart";
   public static final String WIND = "Wind charge";
   public static final String PEARL = "Pearl catch";
   public static final String BOTH = "Wind + pearl catch";
   public final t range = this.section("Fight")
      .number("range", "Target range", "How far away it looks for someone to fight", 160.0, 48.0, 512.0, 1.0, t.j.unit(" blocks"));
   public final y launch = this.mode(
      "launch",
      "Launch",
      "Smart chooses a wind launch, a pearl catch from the ground or both based on supplies, headroom and server timing",
      "Smart",
      new String[]{"Smart", "Wind charge", "Pearl catch", "Wind + pearl catch"}
   );
   public final v lunge = this.bool("lunge", "Lunge", "Closes in with the spear's Lunge, and steers a fall with it when they run", true);
   public final v swap = this.bool(
      "attribute_swap", "Attribute swap", "Keeps a fast-charging item in hand and swaps to the spear or mace on the attack tick", true
   );
   public final v reach = this.bool(
      "spear_reach", "Spear reach", "Aims with the spear and hits with the mace in the same tick, so a smash lands from as far as a spear reaches", true
   );
   public final v stunSlam = this.bool("stun_slam", "Stun slam", "Knocks a raised shield down with the axe, then smashes", true);
   public final v friends = this.bool("friends", "Ignore friends", "Never fights your friends or your team", true);
   public final t aimSpeed = this.section("View")
      .number("aim_speed", "Aim speed", "How fast the camera turns, with Aim Assist's smooth mouse motion", 420.0, 180.0, 900.0, 20.0, t.j.unit("°/s"));
   public final v eat = this.section("Survival").bool("eat", "Golden apples", "Eats a golden apple when your health runs low", true);
   public final t eatAt = this.number("eat_at", "Eat below", "The health it eats at", 5.0, 2.0, 9.0, 0.5, t.j.unit(" ♥"));
   public final v food = this.bool("food", "Eat food", "Keeps your hunger up while they are away (a Lunge costs a lot of it)", true);
   public final v potions = this.bool("potions", "Splash potions", "Throws the kit's Strength and Speed potions at your feet when they have run out", true);
   public final v totem = this.bool("totem", "Totem in off hand", "Puts the next totem in your off hand when one pops or your health is low", true);
   public final v block = this.bool(
      "block",
      "Block dives",
      "Raises your shield when they have the high ground (in the air too, and on the way down from a pearl catch), or gets out from under them",
      true
   );
   public final v adapt = this.bool(
      "adapt",
      "Read the opponent",
      "Remembers who knocks your shield down and stun slams you, and from then on lunges out of the way of their dives instead of blocking",
      true
   );
   public final v clutch = this.bool("clutch", "Save the landing", "A wind charge under you when a fall would hurt", true);
   public final v readyUp = this.section("Before the fight")
      .bool("ready_up", "Ready up", "In a duel's waiting room it waits a moment, then hits the fence to start the fight", true);
   public final t readyDelay = this.number("ready_delay", "Ready-up delay", "How long it waits in the waiting room first", 2.5, 0.5, 10.0, 0.5, t.j.unit(" s"));
   public final v advance = this.bool(
      "advance", "Walk into the arena", "When the match starts it walks straight on until an opponent is within its search range", true
   );
   public final v behindMenus = this.bool(
      "behind_menus", "Keep playing in menus", "With the Esc menu or the chat open it plays on; the server sees no difference", true
   );
   public final v inventory = this.section("Other")
      .bool("inventory", "Refill the hotbar", "Takes wind charges, pearls, apples and weapons from your inventory when the hotbar runs out", true);
   public final v status = this.bool("status", "Show status", "Shows what it is doing above the hotbar", true);

   public b() {
      super("bot_spear_mace", "Spear Mace", "Spear and mace duels, played for you", "move-up-right");
      this.eatAt.visibleWhen(this.eat::enabled);
      this.readyDelay.visibleWhen(this.readyUp::enabled);
   }

   @Override
   public boolean blank() {
      return false;
   }

   static dev.uwuclient.eb.v[] competitors() {
      return new dev.uwuclient.eb.v[]{
         dev.uwuclient.eb.y.CRYSTAL_ASSIST,
         dev.uwuclient.eb.y.CRYSTAL_AURA,
         dev.uwuclient.eb.y.SILENT_AURA,
         dev.uwuclient.eb.y.AIM_ASSIST,
         dev.uwuclient.eb.y.AUTO_CLICKER,
         dev.uwuclient.eb.y.TRIGGERBOT,
         dev.uwuclient.eb.y.HIT_SELECT,
         dev.uwuclient.eb.y.W_TAP,
         dev.uwuclient.eb.y.HIT_FLICK,
         dev.uwuclient.eb.y.SHIELD_BREAKER,
         dev.uwuclient.eb.y.MACE_BOT,
         dev.uwuclient.eb.y.SPEAR_LANCE,
         dev.uwuclient.eb.y.VELOCITY,
         dev.uwuclient.eb.y.AUTO_TOTEM,
         dev.uwuclient.eb.y.AUTO_TOOL,
         dev.uwuclient.eb.y.BACKTRACK,
         dev.uwuclient.eb.y.TARGET_STRAFE,
         dev.uwuclient.eb.y.CLICK_PEARL,
         dev.uwuclient.eb.y.AUTO_POTION,
         dev.uwuclient.eb.y.AUTO_GAPPLE,
         dev.uwuclient.eb.y.FAKE_LAG,
         dev.uwuclient.eb.y.UHC_BOT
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
      B2.m25();

      for (dev.uwuclient.eb.v var4 : competitors()) {
         var4.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      B2.m25();
   }
}
