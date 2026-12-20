package dev.uwuclient.ot;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.eb.k.w;

public final class h extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.v oldMobs = this.section("Flags").bool("flag_1", "Flag 1", "Marks a large area", true);
   public final dev.uwuclient.eb.k.v likelySpot = this.bool("likely_spot", "Likely spot", "The most likely spot in a large area, painted brighter", true);
   public final dev.uwuclient.eb.k.v liveChunks = this.bool("flag_2", "Flag 2", "Marks a medium area", true);
   public final dev.uwuclient.eb.k.v mobGaze = this.bool("flag_3", "Flag 3", "Marks one chunk", true);
   public final dev.uwuclient.eb.k.v players = this.bool("flag_4", "Flag 4", "Marks one chunk", true);
   public final dev.uwuclient.eb.k.v hiddenPlayers = this.bool("flag_5", "Flag 5", "Marks one chunk", true);
   public final dev.uwuclient.eb.k.v clues = this.bool("flag_6", "Flag 6", "Marks a small area", true);
   public final dev.uwuclient.eb.k.v checked = this.section("Checked ground")
      .bool("checked", "Checked chunks", "Ground under Y 0 you have seen turns green: faint when partly shown, full down to bedrock", true);
   public final w checkedColor = this.color("checked_color", "Checked colour", "The colour of checked chunks", -12723068, false);
   public static final String CALM = "Calm";
   public static final String NORMAL = "Normal";
   public static final String KEEN = "Keen";
   public final dev.uwuclient.eb.k.y sensitivity = this.section("Detection")
      .mode("sensitivity", "Sensitivity", "How much evidence a flag needs", "Normal", "Calm", "Normal", "Keen");
   public final dev.uwuclient.eb.k.t minAge = this.number(
      "flag_1_strictness", "Flag 1 strictness", "Higher: fewer flags, but surer ones", 30.0, 10.0, 600.0, 5.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.v ignoreSpawn = this.bool("ignore_spawn", "Ignore spawn", "Nothing near the world spawn is flagged", true);
   public final dev.uwuclient.eb.k.k clear = this.keybind("clear", "Clear finds", "Forgets what this place found");
   public final dev.uwuclient.eb.k.v autoRtp = this.section("Auto RTP")
      .bool("auto_rtp", "Auto RTP", "Looks around after every landing, then sends /rtp; stops at the first flag", false);
   public final dev.uwuclient.eb.k.t lookAround = this.number(
      "look_around", "Look around", "Seconds after each landing before the next /rtp", 8.0, 3.0, 60.0, 1.0, dev.uwuclient.eb.k.t.j.unit(" s")
   );
   public final dev.uwuclient.eb.k.t maxJumps = this.number(
      "max_jumps", "Max jumps", "It stops after this many", 100.0, 5.0, 500.0, 5.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   public final dev.uwuclient.eb.k.l command = this.add(
         new dev.uwuclient.eb.k.l("command", "Command", "Off Donut SMP: the command it sends, without the slash", "rtp", 64)
      )
      .placeholder("rtp");
   public static final String TERRAIN = "Terrain";
   public static final String FLAT = "Flat";
   public final dev.uwuclient.eb.k.v sameLook = this.section("Look")
      .bool("same_look", "Like Sus Chunk Finder", "Painted exactly like your Sus Chunk Finder", true);
   public final dev.uwuclient.eb.k.y style = this.mode("style", "Style", "Painted on the terrain, or a flat plate", "Terrain", new String[]{"Terrain", "Flat"});
   public final dev.uwuclient.eb.k.y palette = this.mode("palette", "Palette", "The colours of the highlight", "uwu client", dev.uwuclient.et.s.names())
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -6071041, false).followsAccent();
   public final dev.uwuclient.eb.k.t fill = this.number(
      "fill", "Fill", "How strongly the area is coloured", 0.35, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t glow = this.number("glow", "Glow", "Soft light around the edge", 0.6, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.t roundness = this.number(
      "roundness", "Roundness", "How round the corners are", 0.55, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v walls = this.bool("walls", "Through walls", "Its edge shows faintly through terrain", true);
   private static final String[][] RENAMED = new String[][]{
      {"old_mobs", "flag_1"},
      {"live_chunks", "flag_2"},
      {"mob_gaze", "flag_3"},
      {"players", "flag_4"},
      {"hidden_players", "flag_5"},
      {"clues", "flag_6"},
      {"min_age", "flag_1_strictness"}
   };

   public h() {
      super("opsec_avengers", "Opsec Avengers", "Marks areas where a player may be", "shield-check", dev.uwuclient.eb.b.WORLD);
      this.likelySpot.visibleWhen(this.oldMobs::enabled);
      this.checkedColor.visibleWhen(this.checked::enabled);
      this.lookAround.visibleWhen(this.autoRtp::enabled);
      this.maxJumps.visibleWhen(this.autoRtp::enabled);
      this.command.visibleWhen(this.autoRtp::enabled);
      this.style.visibleWhen(() -> !this.sameLook.enabled());
      this.palette.visibleWhen(() -> !this.sameLook.enabled());
      this.color.visibleWhen(() -> !this.sameLook.enabled() && this.palette.is("Custom"));
      this.fill.visibleWhen(() -> !this.sameLook.enabled());
      this.glow.visibleWhen(() -> !this.sameLook.enabled());
      this.roundness.visibleWhen(() -> !this.sameLook.enabled());
      this.walls.visibleWhen(() -> !this.sameLook.enabled());
   }

   public static JsonObject migrate(JsonObject var0) {
      JsonObject var1 = var0;

      for (String[] var5 : RENAMED) {
         if (var0.has(var5[0])) {
            var1 = var1 == var0 ? var0.deepCopy() : var1;
            JsonElement var6 = var1.remove(var5[0]);
            if (!var1.has(var5[1])) {
               var1.add(var5[1], var6);
            }
         }
      }

      if (var0.has("alerts")) {
         var1 = var1 == var0 ? var0.deepCopy() : var1;
         var1.remove("alerts");
      }

      return var1;
   }

   public double threshold() {
      return this.sensitivity.is("Calm") ? 9.0 : (this.sensitivity.is("Keen") ? 4.0 : 6.0);
   }

   public boolean counts(m.l var1) {
      return switch (var1) {
         case OLD -> this.oldMobs.enabled();
         case TICK -> this.liveChunks.enabled();
         case GAZE -> this.mobGaze.enabled();
         case PLAYER -> this.players.enabled();
         case HIDDEN -> this.hiddenPlayers.enabled();
         case CLUE -> this.clues.enabled();
      };
   }

   @Override
   protected void onEnable() {
      y.started();
   }

   @Override
   protected void onDisable() {
      y.stop();
   }
}
