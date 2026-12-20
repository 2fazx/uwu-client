package dev.uwuclient.o_.m;

import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.o_.z;

public final class s extends z {
   static final String SILENT = "Silent";
   static final String VISIBLE = "Visible";
   static final String AUTOMATIC = "Automatic";
   static final String YOU_MOVE = "You move";
   static final String FAST = "Fast";
   static final String CAREFUL = "Careful";
   static final String AWAY = "Away";
   static final String BACK = "Back";
   static final String OFF = "Off";
   public final t range = this.section("Fight")
      .number(
         "range", "Search range", "How far it looks for an opponent; every click still obeys your normal reach", 160.0, 48.0, 512.0, 1.0, t.j.unit(" blocks")
      );
   public final y aim = this.mode(
      "aim",
      "Aim",
      "Silent: only the server sees it aim, your camera stays free to look around. Visible: your view turns, with Aim Assist's motion",
      "Silent",
      new String[]{"Silent", "Visible"}
   );
   public final t aimSpeed = this.number("aim_speed", "Aim speed", "How fast the aim turns", 540.0, 180.0, 900.0, 30.0, t.j.unit("°/s"));
   public final y speed = this.mode(
      "crystal_speed",
      "Crystal speed",
      "Fast: the next crystal stands ready early and goes off on the first tick a hit can count. Careful: a tick later, never a wasted crystal",
      "Fast",
      new String[]{"Fast", "Careful"}
   );
   public final t minDamage = this.number(
      "min_damage", "Minimum damage", "A blast must take at least this from the opponent, unless it finishes them", 1.0, 0.5, 8.0, 0.5, t.j.unit(" ♥")
   );
   public final v anchors = this.bool("anchors", "Respawn anchors", "Places, charges and sets off anchors where they do more than a crystal", true);
   public final v sword = this.bool("sword", "Sword hits", "Hits with your sword when the opponent is in reach and no blast is ready", true);
   public final v dtap = this.bool(
      "dtap",
      "D-tap",
      "Uses Hit Flick to predict knockback before tapping for a crystal or anchor pop. Prefers a safe anchor if the opponent is burning before their totem pops",
      true
   );
   public final v friends = this.bool(
      "ignore_friends", "Ignore friends", "Never fights the friends on your profile, and sets off no blast that would hurt them", true
   );
   public final t maxSelf = this.section("Safety")
      .number(
         "self_cap",
         "Maximum self damage",
         "The most one of your own blasts may take from you; at 10 hearts only your health limits it",
         10.0,
         1.0,
         10.0,
         0.5,
         t.j.unit(" ♥")
      );
   public final t keep = this.number(
      "self_floor",
      "Keep health",
      "What your own blasts must leave you while you hold a totem: it never pops its own totem, except for a kill. Without a totem it keeps two hearts more",
      1.5,
      0.5,
      10.0,
      0.5,
      t.j.unit(" ♥")
   );
   public final v trade = this.bool(
      "trade", "Trade a totem for the kill", "A blast that pops your own totem is allowed when it kills an opponent who holds none", true
   );
   public final v safeAnchor = this.bool("safe_anchor", "Safe anchors", "Puts a block between you and an anchor before it goes off", true);
   public final v cover = this.bool(
      "cover", "Obsidian cover", "Puts obsidian between you and a crystal, an anchor or a spot below you the opponent can crystal from", true
   );
   public final v shield = this.bool("shield", "Shield", "Raises a shield from your hotbar at a crystal or anchor it cannot block off", true);
   public final v hole = this.bool(
      "hole", "Hole up", "Stands in holes and walls its feet in with obsidian, so the opponent has nowhere low beside you to put a crystal", true
   );
   public final v headBlock = this.bool(
      "head_block", "Block above your head", "Places obsidian over your head where a wall beside it makes that one click", true
   );
   public final v totem = this.section("Survival").bool("totem", "Totems", "Keeps a totem in your off hand and a spare on the hotbar", true);
   public final v eat = this.bool("eat", "Golden apples", "Eats a golden apple when your health is low", true);
   public final t eatAt = this.number("eat_at", "Eat below", "Health below which it eats", 6.0, 2.0, 10.0, 0.5, t.j.unit(" ♥"));
   public final v mend = this.bool("mend", "Mend armour", "Throws experience bottles at your feet when your armour wears thin and the opponent is away", true);
   public final v refill = this.bool(
      "refill", "Refill the hotbar", "Brings crystals, obsidian, totems and the rest down from your inventory when the hotbar runs out", true
   );
   public final y movementMode = this.section("Movement")
      .mode(
         "move_mode",
         "Movement",
         "Automatic: it walks, jumps and takes cover itself. You move: you walk, it places, breaks, swaps and eats",
         "You move",
         "You move",
         "Automatic"
      );
   public final v lowGround = this.bool("low_ground", "Prefer low ground", "Stands lower than its opponent and away from spots a crystal would hit hard", true);
   public final v pearl = this.bool("pearl", "Ender pearls", "Pearls in when the opponent is far off, or has dug in below you and hurts you from there", true);
   public final y knockbackPearl = this.section("Defence")
      .mode(
         "knockback_pearl",
         "Pearl when knocked back",
         "Launched by a blast or a hit: Away throws a pearl to safe ground out of their reach, Back to the ground where you stood",
         "Away",
         "Away",
         "Back",
         "Off"
      );
   public final v highCover = this.bool(
      "high_cover",
      "Cover when higher",
      "Standing higher than the opponent, it puts obsidian in front of your feet, so crystals below the edge cannot reach your legs",
      true
   );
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
   public final v status = this.bool("status", "Show status", "Shows what it is doing above the hotbar", true);
   public final v visualizer = this.section("Visuals").bool("visualizer", "Visualizer", "Highlights each block the server confirms for one second", true);
   public final v preview = this.bool("placement_preview", "Block preview", "Marks the corners of the next block while aiming", true);
   public final w obsidianColor = this.color("obsidian_color", "Obsidian", null, -4944641, false).followsAccent();
   public final w anchorColor = this.color("anchor_color", "Respawn anchor", null, -11280414, false);
   public final w glowstoneColor = this.color("glowstone_color", "Glowstone", null, -15269, false);

   public s() {
      super("bot_crystal", "Crystal PvP", "Crystal fights, played for you", "gem");
      this.eatAt.visibleWhen(this.eat::enabled);
      this.readyDelay.visibleWhen(this.ready::enabled);
      this.lowGround.visibleWhen(() -> this.movementMode.is("Automatic"));
      this.pearl.visibleWhen(() -> this.movementMode.is("Automatic"));
      this.preview.visibleWhen(this.visualizer::enabled);
      this.obsidianColor.visibleWhen(this.visualizer::enabled);
      this.anchorColor.visibleWhen(this.visualizer::enabled);
      this.glowstoneColor.visibleWhen(this.visualizer::enabled);
   }

   @Override
   public boolean blank() {
      return false;
   }

   static dev.uwuclient.eb.v[] competitors() {
      return new dev.uwuclient.eb.v[]{
         dev.uwuclient.eb.y.CRYSTAL_ASSIST,
         dev.uwuclient.eb.y.CRYSTAL_AURA,
         dev.uwuclient.eb.y.UHC_BOT,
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
         dev.uwuclient.eb.y.FAKE_LAG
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
      B2.m23();

      for (dev.uwuclient.eb.v var4 : competitors()) {
         var4.setEnabled(false);
      }
   }

   @Override
   protected void onDisable() {
      B2.m23();
   }
}
