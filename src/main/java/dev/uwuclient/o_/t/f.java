package dev.uwuclient.o_.t;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.o_.z;

public final class f extends z {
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

   public f() {
      super("bot_sword", "Sword", "Sword duels, played for you", "sword");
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
         dev.uwuclient.eb.y.VELOCITY
      };
   }

   static boolean conflicts() {
      for (dev.uwuclient.eb.v var3 : competitors()) {
         if (var3.enabled()) {
            return true;
         }
      }

      return false;
   }

   @Override
   protected void onEnable() {
      B2.m26();

      for (dev.uwuclient.eb.v var4 : competitors()) {
         var4.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      B2.m26();
   }
}
