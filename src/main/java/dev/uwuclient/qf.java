package dev.uwuclient;

import dev.uwuclient.eb.b;
import java.util.Set;

public final class qf {
   private static final Set<String> NOT_IN_VISUALS = Set.of(
      "silent_aura",
      "aim_assist",
      "auto_clicker",
      "triggerbot",
      "hit_select",
      "w_tap",
      "hit_flick",
      "shield_breaker",
      "backtrack",
      "velocity",
      "mace_bot",
      "spear_lance",
      "crystal_assist",
      "auto_totem",
      "crystal_aura",
      "uhc_bot",
      "grim_bypasses",
      "inventory_move",
      "water_speed",
      "elytra_recast",
      "auto_elytra",
      "target_strafe",
      "click_pearl",
      "auto_potion",
      "auto_gapple",
      "fake_lag",
      "player_esp",
      "storage_esp",
      "block_esp",
      "block_entity_debug",
      "target_esp",
      "xray",
      "freecam",
      "freecam_speed",
      "light_debug",
      "radar",
      "cave_analyzer",
      "chunk_finder",
      "sus_chunk_finder",
      "packet_probe",
      "bypass",
      "opsec_avengers",
      "auto_base_finder",
      "face_use",
      "auto_tool",
      "auto_tpa",
      "anti_vanish",
      "staff_list",
      "goliath_checker",
      "goliath_atlas",
      "goliath_rtp",
      "bot_spear_mace",
      "bot_sword",
      "bot_crystal",
      "bot_pot"
   );
   private static final boolean VISUALS = "visuals".equals(read());

   private qf() {
   }

   public static boolean visuals() {
      return VISUALS;
   }

   public static boolean allows(String var0) {
      return !VISUALS || !NOT_IN_VISUALS.contains(var0);
   }

   public static b placed(b var0) {
      return VISUALS && var0 == b.COMBAT ? b.RENDER : var0;
   }

   private static String read() {
      return "full";
   }
}
