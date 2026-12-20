package dev.uwuclient.qe;

import com.google.gson.JsonObject;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;

public final class dd extends dev.uwuclient.eb.v {
   public static final String SUS = "Sus chunks";
   public static final String CAVES = "Caves";
   public static final String RTP = "RTP again";
   public static final String SCOUT = "Look around first";
   public static final String FLY = "Fly the caves";
   public static final String DIG = "Dig anyway";
   public static final String AWAY = "A new place";
   public static final String HERE = "This place";
   public static final String ANYWHERE = "Anywhere";
   public static final String BEDROCK = "Above bedrock";
   public static final String MIDDLE = "Middle";
   public static final String BOTH = "Both";
   public static final String THRIFTY = "Save fireworks";
   public static final String NORMAL = "Normal";
   public static final String FAST = "Fast";
   public static final String LEAVE = "RTP away";
   public static final String LOG_OUT = "Log out";
   public static final String IGNORE = "Go on";
   public static final String PAUSE = "Pause";
   public static final String STOP = "Stop there";
   public static final String HOME = "Set home, go on";
   public static final String NOTE = "Note it, go on";
   public static final String TRACE = "Any trace";
   public static final String BASE = "A base";
   public static final String BIG = "Only big ones";
   public static final String HOME_RTP = "Set home + RTP";
   public static final String FOLLOW = "Same as nearby";
   public static final String STAFF = "Staff";
   public static final String ARRIVAL = "Staff or sudden arrival";
   public final dev.uwuclient.eb.k.y mode;
   public final dev.uwuclient.eb.k.y first;
   public final dev.uwuclient.eb.k.k start;
   public final dev.uwuclient.eb.k.y region;
   public final dev.uwuclient.eb.k.l command;
   public final dev.uwuclient.eb.k.v sus;
   public final dev.uwuclient.eb.k.v strong;
   public final dev.uwuclient.eb.k.v finds;
   public final dev.uwuclient.eb.k.v dug;
   public final dev.uwuclient.eb.k.v opsec;
   public final dev.uwuclient.eb.k.t look;
   public final dev.uwuclient.eb.k.y nothing;
   public static final String SCOUT_FLAGS = "Fly for flags";
   public final dev.uwuclient.eb.k.y noFlag;
   public final dev.uwuclient.eb.k.t scout;
   public final dev.uwuclient.eb.k.y height;
   public final dev.uwuclient.eb.k.t minutes;
   public final dev.uwuclient.eb.k.v drill;
   public final dev.uwuclient.eb.k.v elytra;
   public final dev.uwuclient.eb.k.v trident;
   public final dev.uwuclient.eb.k.y pace;
   public final dev.uwuclient.eb.k.v hop;
   public final dev.uwuclient.eb.k.v buy;
   public final dev.uwuclient.eb.k.t budget;
   public final dev.uwuclient.eb.k.v buyRockets;
   public final dev.uwuclient.eb.k.t rocketPrice;
   public final dev.uwuclient.eb.k.t rockets;
   public final dev.uwuclient.eb.k.v buyTotems;
   public final dev.uwuclient.eb.k.t totemPrice;
   public final dev.uwuclient.eb.k.t totems;
   public final dev.uwuclient.eb.k.v buyFood;
   public final dev.uwuclient.eb.k.t foodPrice;
   public final dev.uwuclient.eb.k.v buyApples;
   public final dev.uwuclient.eb.k.t applePrice;
   public final dev.uwuclient.eb.k.v buyTrident;
   public final dev.uwuclient.eb.k.t tridentPrice;
   public final dev.uwuclient.eb.k.v buyElytra;
   public final dev.uwuclient.eb.k.t elytraPrice;
   public final dev.uwuclient.eb.k.v buyDrill;
   public final dev.uwuclient.eb.k.t drillPrice;
   public final dev.uwuclient.eb.k.t health;
   public final dev.uwuclient.eb.k.y danger;
   public final dev.uwuclient.eb.k.y players;
   public final dev.uwuclient.eb.k.y underground;
   public final dev.uwuclient.eb.k.t playerRange;
   public final dev.uwuclient.eb.k.v voice;
   public final dev.uwuclient.eb.k.y voiceTrigger;
   public final dev.uwuclient.eb.k.t voiceRange;
   public final dev.uwuclient.eb.k.v loop;
   public final dev.uwuclient.eb.k.l media;
   public final dev.uwuclient.eb.k.t loopVolume;
   public final m recorder = new m();
   public final dev.uwuclient.eb.k.v fight;
   public final dev.uwuclient.eb.k.v takeOver;
   public final dev.uwuclient.eb.k.t again;
   public final dev.uwuclient.eb.k.v behindMenus;
   public final dev.uwuclient.eb.k.v awake;
   public final dev.uwuclient.eb.k.y found;
   public final dev.uwuclient.eb.k.y counts;
   public final dev.uwuclient.eb.k.t minStorage;
   public final dev.uwuclient.eb.k.v farms;
   public final dev.uwuclient.eb.k.v spawners;
   public final dev.uwuclient.eb.k.v sound;
   public final dev.uwuclient.eb.k.v where;
   public final dev.uwuclient.eb.k.v photo;
   public final dev.uwuclient.eb.k.v post;
   public final dev.uwuclient.eb.k.v postStops;
   public final dev.uwuclient.eb.k.w color;
   public final dev.uwuclient.eb.k.v way;
   public final dev.uwuclient.eb.k.v card;
   public final dev.uwuclient.eb.k.v map;
   public final dev.uwuclient.eb.k.t camera;
   public final dev.uwuclient.eb.k.v tour;
   public final dev.uwuclient.eb.k.t tourDistance;
   final d9 hud;
   private boolean picking;

   public dd() {
      super("auto_base_finder", "Auto Base Finder", "Looks for bases by itself: RTP, dig, fly, repeat", "binoculars", dev.uwuclient.eb.b.WORLD);
      this.section("Search");
      this.mode = this.mode("mode", "How it looks", "Digs under what is flagged, or flies the caves", "Sus chunks", new String[]{"Sus chunks", "Caves"});
      this.first = this.mode("first", "Starts with", "This place digs here: not at your own base", "A new place", new String[]{"A new place", "This place"});
      this.start = this.keybind("start", "Pause / go on", "Pauses the search, or goes on with it");
      this.region = this.mode("region", "Where", "The region it goes to with /rtp", "Anywhere", regions());
      this.command = this.add(new dev.uwuclient.eb.k.l("command", "Other servers", "What it types there to go somewhere new", "rtp", 48)).placeholder("rtp");
      this.section("What it goes for");
      this.sus = this.bool("sus", "Sus chunks", "Only search under marked chunks. Skip mined-only marks", true);
      this.strong = this.bool("strong", "Strong ones only", "Only areas two signs agree on", false);
      this.finds = this.bool("finds", "Chunk Finder", "Its likely bases and ways down", false);
      this.dug = this.bool("dug", "Dug tunnels", "Tunnels and rooms people dug", false);
      this.opsec = this.bool("opsec", "Opsec Avengers", "What it flags, while that module is on", false);
      this.look = this.number("look", "Look for", "How long it looks round after landing", 10.0, 5.0, 40.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" s"));
      this.nothing = this.mode(
         "nothing",
         "Nothing flagged",
         "What it does when a place shows nothing",
         "RTP again",
         new String[]{"RTP again", "Look around first", "Fly the caves", "Dig anyway"}
      );
      this.noFlag = this.mode(
         "no_flag", "No sus flag", "After landing, fly to look for a mark before the next RTP", "RTP again", new String[]{"RTP again", "Fly for flags"}
      );
      this.scout = this.number("scout", "Look around", "How far it flies on to look", 800.0, 200.0, 4000.0, 100.0, dev.uwuclient.eb.k.t.j.unit(" blocks"));
      this.section("Under the ground");
      this.height = this.mode(
         "height", "Search height", "The ground shows some 25 blocks round you", "Above bedrock", new String[]{"Above bedrock", "Middle", "Both"}
      );
      this.minutes = this.number("minutes", "Longest search", "Then it goes on to the next place", 8.0, 1.0, 30.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" min"));
      this.section("Your gear");
      this.drill = this.bool("drill", "Drill", "Digs with your Shard Pickaxe when you have one", true);
      this.elytra = this.bool("elytra", "Elytra", "Flies there, and through the caves", true);
      this.trident = this.bool("trident", "Riptide trident", "Launches in rain and water: saves fireworks", true);
      this.pace = this.mode("pace", "Flying", "Fast burns more fireworks", "Normal", new String[]{"Save fireworks", "Normal", "Fast"});
      this.hop = this.bool("hop", "Run and jump", "Faster on foot, and it eats more", true);
      this.section("Shopping");
      this.buy = this.bool("buy", "Buy what runs out", "Buys in /shop and /ah with your money", false);
      this.budget = this.number("budget", "Spend at most", "In one go, until you switch it on again", 5.0, 1.0, 1000.0, 1.0, dd::millions);
      this.buyRockets = this.bool("buy_rockets", "Fireworks", "A stack when they run low", true);
      this.rocketPrice = this.number("rocket_price", "Most per stack", null, 60.0, 5.0, 400.0, 5.0, dd::thousands);
      this.rockets = this.number("rockets", "Keep fireworks", "Buys when you have fewer", 32.0, 8.0, 256.0, 8.0, dev.uwuclient.eb.k.t.j.INTEGER);
      this.buyTotems = this.bool("buy_totems", "Totems", "A new one when one is used", true);
      this.totemPrice = this.number("totem_price", "Most per totem", null, 60.0, 5.0, 400.0, 5.0, dd::thousands);
      this.totems = this.number("totems", "Keep totems", "Buys when you have fewer", 2.0, 1.0, 9.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER);
      this.buyFood = this.bool("buy_food", "Food", "Steaks when you run out", true);
      this.foodPrice = this.number("food_price", "Most per stack", null, 60.0, 5.0, 400.0, 5.0, dd::thousands);
      this.buyApples = this.bool("buy_apples", "Golden apples", "For when you get hurt", false);
      this.applePrice = this.number("apple_price", "Most per stack", null, 2.0, 0.1, 10.0, 0.1, dd::millions);
      this.buyTrident = this.bool("buy_trident", "Trident", "A new one with Riptide when yours breaks", false);
      this.tridentPrice = this.number("trident_price", "Most per trident", null, 3.0, 0.5, 20.0, 0.5, dd::millions);
      this.buyElytra = this.bool("buy_elytra", "Elytra", "A new one when yours breaks", false);
      this.elytraPrice = this.number("elytra_price", "Most per elytra", null, 750.0, 50.0, 1500.0, 10.0, dd::millions);
      this.buyDrill = this.bool("buy_drill", "Drill", "A new one when yours breaks", false);
      this.drillPrice = this.number("drill_price", "Most per drill", null, 45.0, 5.0, 200.0, 5.0, dd::millions);
      this.section("Safety");
      this.health = this.number("health", "Low health", "In danger from here down", 4.0, 1.0, 9.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" hearts"));
      this.danger = this.mode(
         "danger", "When in danger", "Low health, or no totem left after one is used", "RTP away", new String[]{"RTP away", "Log out", "Pause", "Go on"}
      );
      this.players = this.mode(
         "players",
         "Player close by",
         "What to do when a stranger is in range",
         "RTP away",
         new String[]{"Set home + RTP", "RTP away", "Log out", "Pause", "Go on"}
      );
      this.underground = this.mode(
         "underground",
         "Player below Y 0",
         "For strangers below zero in loaded chunks, even outside the nearby range",
         "Set home + RTP",
         new String[]{"Set home + RTP", "Same as nearby"}
      );
      this.playerRange = this.number("player_range", "How close", "Friends do not count", 48.0, 8.0, 128.0, 4.0, dev.uwuclient.eb.k.t.j.unit(" blocks"));
      this.fight = this.bool("fight", "Hit mobs", "Hits monsters that come at you", true);
      this.takeOver = this.bool("take_over", "Pause when I move", "Your movement keys give you the controls", true);
      this.again = this.number(
         "again", "Go on by itself", "Once you leave the keys and mouse alone", 10.0, 0.0, 60.0, 1.0, var0 -> var0 < 1.0 ? "Off" : Math.round(var0) + " s"
      );
      this.behindMenus = this.bool("behind_menus", "Go on in menus", "Behind the Esc menu and the chat", true);
      this.awake = this.bool("awake", "Stay awake", "Full FPS while you are away, and the PC does not sleep", true);
      this.section("Voice chat");
      this.voice = this.bool("voice", "Play my recording", "Requires Simple Voice Chat and a recording before starting. Sends once per encounter", false);
      this.voiceTrigger = this.mode(
         "voice_trigger",
         "Play for",
         "A sudden arrival can also be a regular player",
         "Staff or sudden arrival",
         new String[]{"Staff", "Staff or sudden arrival"}
      );
      this.voiceRange = this.number(
         "voice_range", "Voice distance", "Trigger distance, friends excluded", 6.0, 2.0, 16.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" blocks")
      );
      this.loop = this.bool("voice_loop", "Loop audio in voice chat", "Nearby players hear the selected audio while the finder runs", false);
      this.media = this.add(new dev.uwuclient.eb.k.l("voice_media", "Audio source", "YouTube video or local media file", "", 2048))
         .placeholder("https://youtu.be/…");
      this.loopVolume = this.number("voice_volume", "Loop volume", "Outgoing audio level", 0.25, 0.0, 1.0, 0.01, dev.uwuclient.eb.k.t.j.PERCENT);
      this.section("When it finds one");
      this.found = this.mode("found", "Base found", "What it does then", "Set home, go on", new String[]{"Set home, go on", "Note it, go on", "Stop there"});
      this.counts = this.mode(
         "counts",
         "Counts as a base",
         "Only big ones requires 64 storage blocks or a larger farm. Any trace requires 3 storage blocks, a farm or a confirmed spawner",
         "A base",
         new String[]{"Any trace", "A base", "Only big ones"}
      );
      this.minStorage = this.number(
         "min_storage",
         "Minimum storage",
         "Chest blocks, barrels and shulker boxes. A double chest counts as two",
         24.0,
         1.0,
         256.0,
         1.0,
         dev.uwuclient.eb.k.t.j.INTEGER
      );
      this.farms = this.bool("farms", "Include farms", "Large fields and automated farms can qualify with less storage", true);
      this.spawners = this.bool("spawners", "Single spawner", "Allow a confirmed player spawner on its own", false);
      this.photo = this.bool("photo", "Photo", "Your view moves there for a moment", true);
      this.post = this.bool("post", "Your Discord channel", "Posts what it finds there, with the photo", true);
      this.postStops = this.bool("post_stops", "Also when it stops", "Died, in danger, or out of something", true);
      this.sound = this.bool("sound", "Sound", "A sound when it finds one", true);
      this.where = this.bool("where", "Show coordinates", "In the message and /bases: off while you stream", true);
      this.section("Look");
      this.color = this.color("color", "Colour", null, -4944641, false).followsAccent();
      this.way = this.bool("way", "Show the way", "The way it takes and where it goes", true);
      this.card = this.bool("card", "Card on screen", "What it does, your gear and how far it is", true);
      this.map = this.bool("map", "Search map", "The ground it looked through, on the card", true);
      this.tour = this.bool("tour", "Camera around you", "Circles you while it searches, through walls", false);
      this.tourDistance = this.number(
         "tour_distance", "Camera distance", "Your wheel changes it as well", 6.0, 1.5, 12.0, 0.1, dev.uwuclient.eb.k.t.j.unit(" blocks")
      );
      this.camera = this.number("camera", "Camera speed", "How quickly your view turns", 1.4, 0.6, 2.5, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER);
      this.command.visibleWhen(() -> {
         class_310 var0 = class_310.method_1551();
         return var0 == null || !B0.m65(var0);
      });

      for (dev.uwuclient.eb.k.d var2 : List.of(this.sus, this.look)) {
         var2.visibleWhen(() -> this.mode.is("Sus chunks"));
      }

      for (dev.uwuclient.eb.k.d var5 : List.of(this.finds, this.dug, this.opsec, this.nothing)) {
         var5.visibleWhen(() -> this.mode.is("Sus chunks") && !this.sus.enabled());
      }

      this.strong.visibleWhen(this::susOnly);
      this.noFlag.visibleWhen(this::susOnly);
      this.scout.visibleWhen(() -> this.mode.is("Sus chunks") && this.scouting());
      this.height.visibleWhen(() -> this.mode.is("Sus chunks"));
      this.pace.visibleWhen(this.elytra::enabled);
      this.budget.visibleWhen(this.buy::enabled);

      for (dev.uwuclient.eb.k.v var6 : List.of(this.buyRockets, this.buyTotems, this.buyFood, this.buyApples, this.buyTrident, this.buyElytra, this.buyDrill)) {
         var6.visibleWhen(this.buy::enabled);
      }

      this.rocketPrice.visibleWhen(() -> this.buys(this.buyRockets));
      this.rockets.visibleWhen(() -> this.buys(this.buyRockets));
      this.totemPrice.visibleWhen(() -> this.buys(this.buyTotems));
      this.totems.visibleWhen(() -> this.buys(this.buyTotems));
      this.foodPrice.visibleWhen(() -> this.buys(this.buyFood));
      this.applePrice.visibleWhen(() -> this.buys(this.buyApples));
      this.tridentPrice.visibleWhen(() -> this.buys(this.buyTrident));
      this.elytraPrice.visibleWhen(() -> this.buys(this.buyElytra));
      this.drillPrice.visibleWhen(() -> this.buys(this.buyDrill));
      this.playerRange.visibleWhen(() -> !this.players.is("Go on"));
      this.minStorage.visibleWhen(() -> !this.counts.is("Any trace"));
      this.farms.visibleWhen(() -> !this.counts.is("Any trace"));
      this.spawners.visibleWhen(() -> !this.counts.is("Any trace"));
      this.voiceTrigger.visibleWhen(this.voice::enabled);
      this.voiceRange.visibleWhen(this.voice::enabled);
      this.media.visibleWhen(this.loop::enabled);
      this.loopVolume.visibleWhen(this.loop::enabled);
      this.map.visibleWhen(this.card::enabled);
      this.tourDistance.visibleWhen(this.tour::enabled);
      this.again.visibleWhen(this.takeOver::enabled);
      this.postStops.visibleWhen(this.post::enabled);
      this.hud = new d9(this);
   }

   public static JsonObject migrate(JsonObject var0) {
      boolean var1 = var0.has("photo") || !var0.has("found");
      boolean var2 = var0.has("hop") || !var0.has("sus");
      if (var1 && var2) {
         return var0;
      } else {
         JsonObject var3 = var0.deepCopy();
         if (!var1) {
            var3.remove("found");
            var3.remove("buy");
         }

         if (!var2) {
            var3.remove("finds");
            var3.remove("dug");
            var3.remove("opsec");
         }

         return var3;
      }
   }

   public String audioStatus() {
      return x.status();
   }

   public void chooseAudio() {
      if (!this.picking) {
         this.picking = true;
         Thread.ofPlatform().daemon().name("uwu client audio picker").start(() -> {
            String var1 = null;

            try {
               MemoryStack var2 = MemoryStack.stackPush();

               try {
                  PointerBuffer var3 = var2.mallocPointer(x.FORMATS.length);

                  for (String var7 : x.FORMATS) {
                     var3.put(var2.UTF8("*." + var7));
                  }

                  var1 = TinyFileDialogs.tinyfd_openFileDialog("Choose audio or video", "", (PointerBuffer)var3.flip(), "Audio and video", false);
               } catch (Throwable var14) {
                  if (var2 != null) {
                     try {
                        var2.close();
                     } catch (Throwable var13) {
                        var14.addSuppressed(var13);
                     }
                  }

                  throw var14;
               }

               if (var2 != null) {
                  var2.close();
               }
            } finally {
               String var9 = var1;
               class_310.method_1551().execute(() -> {
                  this.picking = false;
                  if (var9 != null && !var9.isBlank()) {
                     this.media.set(var9);
                  }
               });
            }
         });
      }
   }

   public List<dev.uwuclient.o.p> parts() {
      return List.of(this.hud);
   }

   boolean buys(dev.uwuclient.eb.k.v var1) {
      return this.buy.enabled() && var1.enabled();
   }

   boolean susOnly() {
      return this.mode.is("Sus chunks") && this.sus.get();
   }

   boolean scouting() {
      return this.susOnly() ? this.noFlag.is("Fly for flags") : this.nothing.is("Look around first");
   }

   dev.uwuclient.o4.o.l region() {
      for (dev.uwuclient.o4.o.l var4 : (dev.uwuclient.o4.o.l[])((dev.uwuclient.o4.o.l[])EnumValues.values(dev.uwuclient.o4.o.l.class))) {
         if (var4.hasRtp() && this.region.is(var4.title)) {
            return var4;
         }
      }

      return null;
   }

   private static String[] regions() {
      ArrayList<String> var0 = new ArrayList<>();
      var0.add("Anywhere");

      for (dev.uwuclient.o4.o.l var4 : (dev.uwuclient.o4.o.l[])((dev.uwuclient.o4.o.l[])EnumValues.values(dev.uwuclient.o4.o.l.class))) {
         if (var4.hasRtp()) {
            var0.add(var4.title);
         }
      }

      return var0.toArray(String[]::new);
   }

   private static String thousands(double var0) {
      return ds.money(var0 * 1000.0);
   }

   private static String millions(double var0) {
      return ds.money(var0 * 1000000.0);
   }

   @Override
   protected void onEnable() {
      dh.enabled();
   }

   @Override
   protected void onDisable() {
      dh.disabled();
   }
}
