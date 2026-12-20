package dev.uwuclient.o5;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.eb.k.y;
import java.util.List;

public final class e extends v {
   public static final String ON_KEY = "On key";
   public static final String AUTOMATIC = "Automatic";
   public final y trigger = this.section("Strike")
      .mode(
         "trigger",
         "Trigger",
         "A press of the strike key charges on and on until nobody is left in range; or it starts by itself when someone is",
         "On key",
         "On key",
         "Automatic"
      );
   public final k strikeKey = this.add(new k("strike_key", "Strike key", "Starts a strike; press again to break it off", 66));
   public final dev.uwuclient.eb.k.t range = this.number(
      "range", "Range", "How far away a target may be (wherever you look)", 48.0, 6.0, 128.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.v bestSpear = this.section("Charge")
      .bool("best_spear", "Best spear", "Picks the spear that hits this target hardest at your speed", true);
   public final dev.uwuclient.eb.k.v flank = this.bool("flank", "Flank shields", "Comes in from behind someone who holds up a shield", true);
   public final dev.uwuclient.eb.k.v mounts = this.bool("mounts", "Charge on mounts", "On a horse or a camel it rides at the target instead of flying", true);
   public final dev.uwuclient.eb.k.v chestplate = this.section("Kit")
      .bool("chestplate", "Chestplate swap", "Your chestplate goes back on as the elytra comes off", true);
   public final dev.uwuclient.eb.k.v inventory = this.bool(
      "inventory", "Use inventory", "Takes the spear, elytra and rockets out of your inventory when needed", true
   );
   public final dev.uwuclient.eb.k.v restore = this.bool("restore", "Restore slot", "Back to the item you held once the strike is over", true);
   public final dev.uwuclient.eb.k.v totem = this.bool(
      "totem", "Totem in off hand", "Keeps a totem in your off hand while the module is on: one from your inventory goes there when it has none", true
   );
   public final dev.uwuclient.eb.k.v players = this.section("Targets").bool("players", "Players", "Players outside your team", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final dev.uwuclient.eb.k.v friends = this.bool("ignore_friends", "Ignore friends", "Never charges the friends on your profile", true);
   public final dev.uwuclient.eb.k.v hud = this.section("Look").bool("hud", "Strike card", "The plan, your speed and the damage to expect", true);
   public final dev.uwuclient.eb.k.v sight = this.bool(
      "sight", "Lance sight", "A ring round your crosshair: it fills as the charge winds up and lights up while the target is in reach", true
   );
   public final dev.uwuclient.eb.k.t camera = this.number(
      "camera", "Camera speed", "How quickly your view follows the flight", 1.0, 0.5, 2.0, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER
   );
   private final o card = new o(this);

   public e() {
      super("spear_lance", "Spear Lance", "Flies spear charges at full speed: the faster you come, the harder it hits", "move-up-right", b.COMBAT);
   }

   public List<dev.uwuclient.o.p> parts() {
      return List.of(this.card);
   }

   public boolean automatic() {
      return this.trigger.is("Automatic");
   }

   @Override
   protected void onEnable() {
      dev.uwuclient.eb.y.MACE_BOT.setEnabled(false);
   }

   @Override
   protected void onDisable() {
      z.stop();
   }
}
