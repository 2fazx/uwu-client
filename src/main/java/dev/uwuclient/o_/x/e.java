package dev.uwuclient.o_.x;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.o_.z;

public final class e extends z {
   public final t range = this.section("Fight")
      .number(
         "range", "Search range", "How far it looks for an opponent; every click still obeys your normal reach", 160.0, 48.0, 512.0, 1.0, t.j.unit(" blocks")
      );
   public final t aimSpeed = this.number(
      "aim_speed", "Aim speed", "How fast it turns, with Aim Assist's smooth mouse motion", 540.0, 180.0, 1080.0, 30.0, t.j.unit("°/s")
   );
   public final y crits = this.mode(
      "crits",
      "Critical hits",
      "Smart crits whoever cannot hit back: a crit chain on someone standing still, a jump crit to come in with; Always keeps jumping",
      "Smart",
      new String[]{"Smart", "Always", "Off"}
   );
   public final v sprintReset = this.bool("sprint_reset", "Sprint reset", "Lets go of W for a moment after a hit, so every hit knocks them back", true);
   public final v strafe = this.bool("strafe", "Strafe", "Moves sideways around the opponent while the sword charges, and changes sides", true);
   public final v jumpReset = this.bool("jump_reset", "Jump reset", "Jumps the moment you are hit, so you are knocked back less", true);
   public final v shields = this.bool("break_shields", "Break shields", "Takes an axe from your hotbar to knock a raised shield down", true);
   public final v friends = this.bool("ignore_friends", "Ignore friends", "Never fights the friends on your profile, or your team", true);
   public final t healAt = this.section("Potions")
      .number("heal_at", "Heal at", "Health at which it throws a healing potion at your feet", 4.0, 2.0, 8.0, 0.5, t.j.unit(" ♥"));
   public final v doublePot = this.bool(
      "double_pot", "Double pot", "Throws a second potion right behind the first while at least half of it still counts", true
   );
   public final v timing = this.bool(
      "smart_timing",
      "Smart timing",
      "Waits for a gap to throw in: right after a hit that knocks them away, at a distance, or while they are busy themselves",
      true
   );
   public final t panicAt = this.number("panic_at", "Throw at once below", "Below this it does not wait for a gap", 3.0, 1.0, 6.0, 0.5, t.j.unit(" ♥"));
   public final v topUp = this.bool("top_up", "Heal in quiet moments", "Tops your health up while they are far away or busy with a potion of their own", true);
   public final v buffs = this.bool(
      "buffs", "Buff potions", "Throws or drinks Speed, Strength and Fire Resistance at the start, and again when they run out", true
   );
   public final v refill = this.bool(
      "refill", "Refill hotbar", "Brings potions down from your inventory when the hotbar runs low; it stands still for those clicks", true
   );
   public final v offhand = this.bool(
      "offhand",
      "Off-hand potion",
      "Keeps a healing potion in your off hand: it is thrown with the sword still in your hand, so the sword keeps its charge",
      true
   );
   public final v eat = this.bool("eat", "Eat", "Eats when you get hungry, and golden apples when you need them", true);
   public final v pressure = this.bool(
      "pressure", "Pressure", "Stays on them while they heal: hits them through it, and stands in their potion to share it", true
   );
   public final v gate = this.section("Match")
      .bool("ready", "Ready up", "In a practice server's waiting room it waits a moment, then hits the start gate", true);
   public final t gateDelay = this.number(
      "ready_delay", "Ready after", "How long it waits in the waiting room before hitting the gate", 2.5, 0.5, 10.0, 0.5, t.j.unit(" s")
   );
   public final v advance = this.bool(
      "advance", "Walk into the arena", "When the match starts it walks straight on until an opponent is within its search range", true
   );
   public final v behindMenus = this.bool(
      "behind_menus", "Keep playing in menus", "With the Esc menu or the chat open it plays on; the server sees no difference", true
   );
   public final v status = this.bool("status", "Show status", "Shows what it is doing above the hotbar", true);

   public e() {
      super("bot_pot", "Pot", "Pot fights, played for you", "flask-round");
      this.gateDelay.visibleWhen(this.gate::enabled);
   }

   @Override
   public boolean blank() {
      return false;
   }

   public static dev.uwuclient.eb.v[] competitors() {
      return new dev.uwuclient.eb.v[]{
         dev.uwuclient.eb.y.SILENT_AURA,
         dev.uwuclient.eb.y.AIM_ASSIST,
         dev.uwuclient.eb.y.AUTO_CLICKER,
         dev.uwuclient.eb.y.TRIGGERBOT,
         dev.uwuclient.eb.y.HIT_SELECT,
         dev.uwuclient.eb.y.W_TAP,
         dev.uwuclient.eb.y.TARGET_STRAFE,
         dev.uwuclient.eb.y.MACE_BOT,
         dev.uwuclient.eb.y.SPEAR_LANCE,
         dev.uwuclient.eb.y.CRYSTAL_AURA,
         dev.uwuclient.eb.y.UHC_BOT,
         dev.uwuclient.eb.y.VELOCITY,
         dev.uwuclient.eb.y.AUTO_POTION,
         dev.uwuclient.eb.y.AUTO_GAPPLE,
         dev.uwuclient.eb.y.BOT_SWORD,
         dev.uwuclient.eb.y.BOT_CRYSTAL,
         dev.uwuclient.eb.y.BOT_SPEAR_MACE
      };
   }

   @Override
   protected void onEnable() {
      B2.m24();

      for (dev.uwuclient.eb.v var4 : competitors()) {
         var4.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      B2.m24();
   }
}
