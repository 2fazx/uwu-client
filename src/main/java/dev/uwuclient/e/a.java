package dev.uwuclient.e;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.o.p;
import java.util.List;
import java.util.Locale;

public final class a extends v {
   public static final String SPLIT = "Split";
   public static final String COMBINED = "Combined";
   public static final String LYRICS_ONLY = "Lyrics only";
   public static final String PLAYER_ONLY = "Player only";
   public static final String ON_SCREEN = "On screen";
   public static final String IN_WORLD = "In the world";
   public static final String ON_GROUND = "On the ground";
   public static final String IN_SKY = "In the sky";
   public static final String GROUND_AND_SKY = "Ground and sky";
   public static final String AS_SUNG = "As sung";
   public static final String WHOLE_LINE = "Whole line";
   private static final dev.uwuclient.eb.k.t.j TIMING = var0 -> Math.abs(var0) < 0.001
      ? "In sync"
      : String.format(Locale.ROOT, "%.2f s %s", Math.abs(var0), var0 < 0.0 ? "earlier" : "later");
   public final dev.uwuclient.eb.k.y layout;
   public final dev.uwuclient.eb.k.y controls;
   public final dev.uwuclient.eb.k.v art;
   public final dev.uwuclient.eb.k.v visualizer;
   public final dev.uwuclient.eb.k.y colors;
   public final dev.uwuclient.eb.k.y place;
   public final dev.uwuclient.eb.k.y worldWhere;
   public final dev.uwuclient.eb.k.y worldWords;
   public final dev.uwuclient.eb.k.t worldDistance;
   public final dev.uwuclient.eb.k.t worldSize;
   public final dev.uwuclient.eb.k.v worldOpenSky;
   public final dev.uwuclient.eb.k.v menus;
   public final dev.uwuclient.eb.k.t lines;
   public final dev.uwuclient.eb.k.y width;
   public final dev.uwuclient.eb.k.y align;
   public final dev.uwuclient.eb.k.v sweep;
   public final dev.uwuclient.eb.k.v glow;
   public final dev.uwuclient.eb.k.t timing;
   public final dev.uwuclient.eb.k.y source;
   public final dev.uwuclient.eb.k.y whenPaused;
   public final dev.uwuclient.eb.k.t volumeStep;
   public final k keyPlay;
   public final k keyNext;
   public final k keyPrevious;
   public final k keyVolumeUp;
   public final k keyVolumeDown;
   final x player;
   final c lyrics;
   private long frame = -1L;
   private float pausedFor;

   public a() {
      super("spotify_player", "Spotify Player", "Your music on screen, with lyrics to sing along", "music", dev.uwuclient.eb.b.HUD);
      this.layout = this.mode(
         "layout", "Layout", "Where the lyrics and the player go", "Split", new String[]{"Split", "Combined", "Lyrics only", "Player only"}
      );
      this.place = this.mode(
         "lyrics_place",
         "Lyrics",
         "On your screen, or out in the world: on the ground or across the sky",
         "On screen",
         new String[]{"On screen", "In the world"}
      );
      this.worldWhere = this.mode(
         "world_where",
         "Where",
         "On the ground in front of you, across the sky, or both: on the ground, and in the sky while you fly or look up",
         "On the ground",
         new String[]{"On the ground", "In the sky", "Ground and sky"}
      );
      this.worldWords = this.mode(
         "world_words",
         "Words",
         "Every word appears as it is sung (on the ground one left, one right of your way), or the whole line at once",
         "As sung",
         new String[]{"As sung", "Whole line"}
      );
      this.worldDistance = this.number(
         "world_distance", "Distance", "How far ahead of you the words are written on the ground", 6.0, 3.0, 16.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" blocks")
      );
      this.worldSize = this.number("world_size", "Size", "How large the words are written", 1.0, 0.6, 1.6, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
      this.worldOpenSky = this.bool("world_open_sky", "Only in open sky", "Blocks hide the words: they only show where you can see the sky", true);
      this.menus = this.bool("lyrics_menus", "In the menus", "On the ground of the main menu's world, and beside Minecraft's other menus", true);
      this.section("Player");
      this.player = new x(this);
      this.controls = this.mode("controls", "Controls", "The buttons below the song", "Always", new String[]{"Always", "In chat", "Hidden"});
      this.art = this.bool("art", "Album art", null, true);
      this.visualizer = this.bool("visualizer", "Visualizer", "Little bars that move with the music", true);
      this.colors = this.mode("colors", "Colours", "uwu client's purple, or the colour of the album cover", "uwu client", new String[]{"uwu client", "Album"});
      this.section("Lyrics");
      this.lyrics = new c(this);
      this.lines = this.number("lines", "Lines", "How many lines you see at once", 2.0, 1.0, 5.0, 1.0, dev.uwuclient.eb.k.t.j.INTEGER);
      this.width = this.mode("width", "Width", null, "Normal", new String[]{"Narrow", "Normal", "Wide"});
      this.align = this.mode("align", "Alignment", "Auto follows where the lyrics are on screen", "Auto", new String[]{"Auto", "Left", "Centre", "Right"});
      this.sweep = this.bool("sweep", "Word sweep", "The words light up as they are sung", true);
      this.glow = this.bool("glow", "Glow", "A soft glow around the line being sung", true);
      this.timing = this.number("lyrics_timing", "Timing", "For a song whose lyrics run early or late", 0.0, -2.0, 2.0, 0.05, TIMING);
      this.section("Playback");
      this.source = this.mode("source", "Follow", "Spotify, or whichever app plays music", "Spotify", new String[]{"Spotify", "Any player"});
      this.whenPaused = this.mode("paused", "When paused", null, "Dim", new String[]{"Show", "Dim", "Hide"});
      this.volumeStep = this.number("volume_step", "Volume step", "For the volume keys and scrolling", 0.05, 0.01, 0.2, 0.01, dev.uwuclient.eb.k.t.j.PERCENT);
      this.section("Keys");
      this.keyPlay = this.keybind("key_play", "Play / pause", null);
      this.keyNext = this.keybind("key_next", "Next track", null);
      this.keyPrevious = this.keybind("key_previous", "Previous track", null);
      this.keyVolumeUp = this.keybind("key_volume_up", "Volume up", null);
      this.keyVolumeDown = this.keybind("key_volume_down", "Volume down", null);

      for (dev.uwuclient.eb.k.d var2 : List.of(this.controls, this.art, this.visualizer, this.colors, this.player.size, this.player.background)) {
         var2.visibleWhen(this::showsPlayer);
      }

      this.player.opacity.visibleWhen(() -> this.showsPlayer() && this.player.background.enabled());
      this.place.visibleWhen(() -> !this.layout.is("Player only"));
      this.worldWhere.visibleWhen(this::inWorld);
      this.worldWords.visibleWhen(this::inWorld);
      this.worldDistance.visibleWhen(() -> this.inWorld() && !this.inSky());
      this.worldSize.visibleWhen(this::inWorld);
      this.worldOpenSky.visibleWhen(() -> this.inWorld() && (this.inSky() || this.groundAndSky()));
      this.menus.visibleWhen(() -> !this.layout.is("Player only"));

      for (dev.uwuclient.eb.k.d var5 : List.of(this.lyrics.size, this.lyrics.background)) {
         var5.visibleWhen(this::showsLyricsStrip);
      }

      this.lyrics.opacity.visibleWhen(() -> this.showsLyricsStrip() && this.lyrics.background.enabled());
      this.width.visibleWhen(() -> this.showsLyricsStrip() || this.inWorld());

      for (dev.uwuclient.eb.k.d var6 : List.of(this.lines, this.align, this.sweep, this.glow, this.timing)) {
         var6.visibleWhen(() -> !this.layout.is("Player only"));
      }

      this.align.visibleWhen(this::showsLyricsStrip);
      this.sweep.visibleWhen(() -> !this.layout.is("Player only") && !this.inWorld());
      this.enabledByDefault();
   }

   public List<p> parts() {
      return List.of(this.lyrics, this.player);
   }

   boolean showsPlayer() {
      return !this.layout.is("Lyrics only");
   }

   public boolean inWorld() {
      return !this.layout.is("Player only") && this.place.is("In the world");
   }

   public boolean inSky() {
      return this.worldWhere.is("In the sky");
   }

   public boolean groundAndSky() {
      return this.worldWhere.is("Ground and sky");
   }

   public boolean onlyOpenSky() {
      return (this.inSky() || this.groundAndSky()) && this.worldOpenSky.enabled();
   }

   public boolean inMenus() {
      return !this.layout.is("Player only") && this.menus.enabled();
   }

   boolean showsLyricsStrip() {
      return (this.layout.is("Split") || this.layout.is("Lyrics only")) && !this.inWorld();
   }

   boolean combined() {
      return this.layout.is("Combined") && !this.inWorld();
   }

   void frame(dev.uwuclient.o.t var1) {
      this.frame(var1.dt);
   }

   void frame(float var1) {
      dev.uwuclient.er.t var2 = dev.uwuclient.er.t.get();
      if (var2.frame() != this.frame) {
         this.frame = var2.frame();
         q var3 = q.get();
         var3.keepAlive(this.visualizer.enabled() && this.showsPlayer());
         var3.frame();
         s var4 = var3.live();
         this.pausedFor = var4.track() != null && !var4.playing() ? this.pausedFor + var1 : 0.0F;
      }
   }

   boolean visible(s var1) {
      return var1.track() != null && (!this.whenPaused.is("Hide") || !(this.pausedFor > 3.0F));
   }

   float pausedAlpha(s var1) {
      return !var1.sample() && this.whenPaused.is("Dim") ? 1.0F - 0.45F * Math.max(0.0F, Math.min(1.0F, (this.pausedFor - 1.2F) / 0.6F)) : 1.0F;
   }

   public void onKey(int var1, boolean var2) {
      if (this.enabled() && var1 != -1) {
         s var3 = q.get().live();
         if (var3.track() != null) {
            boolean var4 = this.showsPlayer() && this.player.shownOnScreen();
            if (!var2 && this.keyPlay.matches(var1)) {
               var3.togglePlay();
               if (!var4) {
                  dev.uwuclient.o.d.push(this.name(), var3.playing() ? "Playing" : "Paused", var3.playing() ? "play" : "pause", true);
               }
            } else if (!var2 && this.keyNext.matches(var1)) {
               var3.next();
               if (!var4) {
                  dev.uwuclient.o.d.push(this.name(), "Next track", "skip-forward", true);
               }
            } else if (!var2 && this.keyPrevious.matches(var1)) {
               var3.previous();
               if (!var4) {
                  dev.uwuclient.o.d.push(this.name(), "Previous track", "skip-back", true);
               }
            } else if (this.keyVolumeUp.matches(var1) || this.keyVolumeDown.matches(var1)) {
               if (var3.volume() < 0.0F) {
                  dev.uwuclient.o.d.push(this.name(), "Play something first to set the volume", "volume-2", false);
                  return;
               }

               float var5 = this.volumeStep.floatValue() * (this.keyVolumeUp.matches(var1) ? 1 : -1);
               var3.setVolume(var3.volume() + var5);
               dev.uwuclient.o.d.push(
                  this.name(),
                  "Volume " + Math.round(var3.volume() * 100.0F) + "%",
                  var3.volume() <= 0.0F ? "volume-x" : (var3.volume() < 0.5F ? "volume-1" : "volume-2"),
                  true
               );
            }
         }
      }
   }
}
