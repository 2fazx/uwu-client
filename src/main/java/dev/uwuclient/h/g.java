package dev.uwuclient.h;

import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.o_.z;
import java.util.List;

public final class g extends z {
   public static final String KIT_WIND = "Wind + pearls";
   public static final String KIT_ROCKETS = "Rockets";
   public static final String ON_KEY = "On key";
   public static final String AUTOMATIC = "Automatic";
   public static final String LAUNCH_AUTO = "Auto";
   public static final String LAUNCH_ELYTRA = "Elytra";
   public static final String LAUNCH_WIND = "Wind charge";
   public static final String DUEL_SMART = "Smart";
   public static final String DUEL_WIND = "Wind charge";
   public static final String DUEL_PEARL = "Pearl catch";
   public static final String DUEL_BOTH = "Wind + pearl catch";
   public final y kit = this.section("Kit")
      .mode(
         "kit",
         "Kit",
         "Wind + pearls plays a whole mace duel with wind charges, ender pearls, a shield and elytra swaps, the way the practice servers' Mace kit is played; Rockets flies elytra dives on fireworks",
         "Wind + pearls",
         "Wind + pearls",
         "Rockets"
      );
   public final y duelLaunch = this.section("Fight")
      .mode(
         "duel_launch",
         "Launch",
         "How it gets above them. Smart takes the high ground whenever the kit and the sky allow it: a pearl catch from the top of a wind launch",
         "Smart",
         "Smart",
         "Wind charge",
         "Pearl catch",
         "Wind + pearl catch"
      );
   public final v glide = this.bool(
      "elytra_dive",
      "Elytra dive",
      "At the top it swaps the elytra on and dives at them (or where their pearl lands); the chestplate goes back on at the last moment and the smash follows",
      true
   );
   public final v swap = this.bool(
      "attribute_swap", "Attribute swap", "Holds something that is no weapon and swaps to the mace as it hits, so every smash is fully charged", true
   );
   public final v pearlAway = this.bool(
      "pearl_away",
      "Pearl away",
      "When they come down on you it throws a pearl out of the way, timed to land before their blow (the shield when there is no time or pearl)",
      true
   );
   public final v sword = this.bool("sword", "Sword on the ground", "Hits with the sword while they stand next to you and no launch is ready", true);
   public final y trigger = this.section("Strike")
      .mode(
         "trigger",
         "Trigger",
         "A press of the strike key attacks on and on until nobody is left in range; or it starts by itself when someone is",
         "On key",
         "On key",
         "Automatic"
      );
   public final dev.uwuclient.eb.k.k strikeKey = this.add(
      new dev.uwuclient.eb.k.k("strike_key", "Strike key", "Starts a strike; press again to break it off", 82)
   );
   public final v pearlCatch = this.bool(
      "pearl_catch", "Pearl Catch", "Catches your ender pearl with a wind charge for height; glides towards the target when needed, saving rockets", true
   );
   public final y launch = this.mode(
      "launch",
      "Launch",
      "How it takes off when Pearl Catch is off or unavailable: automatic, or one way first",
      "Auto",
      new String[]{"Auto", "Elytra", "Wind charge"}
   );
   public final dev.uwuclient.eb.k.t height = this.number(
      "height",
      "Height",
      "Height above the target for a rocket climb; Pearl Catch uses the height available from its arc",
      20.0,
      10.0,
      48.0,
      1.0,
      dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.t range = this.section("Targets")
      .number("range", "Range", "How far away a target may be (wherever you look)", 160.0, 6.0, 512.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks"));
   public final v players = this.bool("players", "Players", "Players outside your team", true);
   public final v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final v friends = this.bool("ignore_friends", "Ignore friends", "Never strikes the friends on your profile", true);
   public final v critical = this.section("Smash")
      .bool("critical", "Critical smash", "Keeps the mace charged and stops sprinting before the smash: half as much again", true);
   public final v lateHit = this.bool("late_hit", "Late hit", "Waits for the last safe moment: more fall, more damage", true);
   public final v stunSlam = this.bool("stun_slam", "Stun slam", "Breaks a raised shield with your axe before a later mace hit", true);
   public final v bestMace = this.bool(
      "best_mace", "Best mace", "Picks the mace whose enchantments hit hardest: Density from high up, Breach from low down", true
   );
   public final v eat = this.section("Survival").bool("eat", "Golden apples", "Eats a golden apple when your health runs low", true);
   public final dev.uwuclient.eb.k.t eatAt = this.number("eat_at", "Eat below", "The health it eats at", 5.0, 2.0, 9.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥"));
   public final v potions = this.bool("potions", "Splash potions", "Throws the kit's Strength and Speed potions at your feet when they have run out", true);
   public final v block = this.bool(
      "block", "Block dives", "Raises your shield when they have the high ground (in the air too), or gets out from under them", true
   );
   public final v adapt = this.bool(
      "adapt",
      "Read the opponent",
      "Remembers who knocks your shield down and stun slams you, and from then on gets out of the way of their dives instead of blocking",
      true
   );
   public final v chestplate = this.section("Items").bool("chestplate", "Chestplate swap", "Your chestplate goes back on as the elytra comes off", true);
   public final v inventory = this.bool(
      "inventory",
      "Use inventory",
      "Takes what it needs out of your inventory when the hotbar runs out: maces, wind charges, pearls, apples, potions, rockets",
      true
   );
   public final v restore = this.bool("restore", "Restore slot", "Back to the item you held once the strike is over", true);
   public final v totem = this.bool(
      "totem", "Totem in off hand", "Keeps a totem in your off hand while the module is on: one from your inventory goes there when it has none", true
   );
   public final v clutch = this.section("Safety")
      .bool("clutch", "Save the landing", "Elytra, water or a wind charge when a fall would hurt and no smash ends it", true);
   public final v ready = this.section("Match")
      .bool("ready", "Ready up", "In a practice server's waiting room it waits a moment, then hits the start gate", true);
   public final dev.uwuclient.eb.k.t readyDelay = this.number(
      "ready_delay", "Ready after", "How long it waits in the waiting room before hitting the gate", 2.5, 0.5, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" s")
   );
   public final v advance = this.bool(
      "advance", "Walk into the arena", "When the match starts it walks straight on until an opponent is within its search range", true
   );
   public final v behindMenus = this.bool(
      "behind_menus", "Keep playing in menus", "With the Esc menu or the chat open it plays on; the server sees no difference", true
   );
   public final v hud = this.section("Look").bool("hud", "Strike card", "The plan, your height and the damage to expect", true);
   public final dev.uwuclient.eb.k.t camera = this.number(
      "camera", "Camera speed", "How quickly your view turns", 1.0, 0.5, 2.0, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER
   );
   public final v status = this.bool("status", "Show status", "Shows what it is doing above the hotbar", true);
   private final k card = new k(this);
   private boolean playedWind;

   public g() {
      super("mace_bot", "Mace Bot", "A whole mace duel played for you: wind charges and pearl catches, or elytra dives on rockets", "hammer");

      for (d var4 : new d[]{this.duelLaunch, this.glide, this.swap, this.pearlAway, this.sword, this.eat, this.potions, this.block, this.adapt}) {
         var4.visibleWhen(this::wind);
      }

      this.eatAt.visibleWhen(() -> this.wind() && this.eat.enabled());

      for (d var8 : new d[]{
         this.trigger, this.pearlCatch, this.launch, this.players, this.mobs, this.critical, this.lateHit, this.chestplate, this.restore, this.hud
      }) {
         var8.visibleWhen(this::rockets);
      }

      this.strikeKey.visibleWhen(() -> this.rockets() && !this.automatic());
      this.height.visibleWhen(() -> this.rockets() && !this.launch.is("Wind charge"));
      this.readyDelay.visibleWhen(this.ready::enabled);
   }

   @Override
   public boolean blank() {
      return false;
   }

   public List<dev.uwuclient.o.p> parts() {
      return List.of(this.card);
   }

   public boolean wind() {
      return !this.kit.is("Rockets");
   }

   public boolean rockets() {
      return this.kit.is("Rockets");
   }

   public boolean automatic() {
      return this.trigger.is("Automatic");
   }

   public double aimSpeed() {
      return 420.0 * this.camera.get();
   }

   public static dev.uwuclient.eb.v[] competitors() {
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
         dev.uwuclient.eb.y.BOT_SPEAR_MACE,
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
         dev.uwuclient.eb.y.UHC_BOT,
         dev.uwuclient.eb.y.BOT_SWORD,
         dev.uwuclient.eb.y.BOT_POT,
         dev.uwuclient.eb.y.BOT_CRYSTAL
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

   public boolean claim() {
      boolean var1 = !this.playedWind;
      this.playedWind = true;
      if (!var1) {
         if (conflicts()) {
            this.setEnabled(false);
            return false;
         } else {
            return true;
         }
      } else {
         for (dev.uwuclient.eb.v var5 : competitors()) {
            var5.setEnabled(false);
         }

         return true;
      }
   }

   public void released() {
      this.playedWind = false;
   }

   @Override
   protected void onEnable() {
      dev.uwuclient.eb.y.SPEAR_LANCE.setEnabled(false);
      this.playedWind = false;
   }

   @Override
   protected void onDisable() {
      t.stop();
      B2.m54();
      this.playedWind = false;
   }
}
