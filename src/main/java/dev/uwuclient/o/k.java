package dev.uwuclient.o;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_408;

public final class k extends v {
   public final dev.uwuclient.eb.k.v scoreboard;
   public final dev.uwuclient.eb.k.v titles;
   public final dev.uwuclient.eb.k.v actionBar;
   public final dev.uwuclient.eb.k.v bossBars;
   public final dev.uwuclient.eb.k.v playerList;
   public final dev.uwuclient.eb.k.v hotbar;
   public final dev.uwuclient.eb.k.v health;
   public final dev.uwuclient.eb.k.v armor;
   public final dev.uwuclient.eb.k.v hunger;
   public final dev.uwuclient.eb.k.v air;
   public final dev.uwuclient.eb.k.v mountHealth;
   public final dev.uwuclient.eb.k.v infoBar;
   public final dev.uwuclient.eb.k.v itemName;
   public final dev.uwuclient.eb.k.v crosshair;
   public final dev.uwuclient.eb.k.v statusEffects;
   public final dev.uwuclient.eb.k.v chat;
   public final dev.uwuclient.eb.k.v soundSubtitles;

   public k() {
      super("hud_hider", "HUD Hider", "Choose which Minecraft HUD elements to hide", "eye-off", b.HUD);
      this.section("Server overlays");
      this.scoreboard = this.bool("scoreboard", "Hide scoreboard", "The sidebar leaderboard and server information", true);
      this.titles = this.bool("titles", "Hide titles", "Large messages such as You won, including their subtitles", true);
      this.actionBar = this.bool("action_bar", "Hide action bar", "Short messages above the hotbar", false);
      this.bossBars = this.bool("boss_bars", "Hide boss bars", "Boss health and server bars at the top of the screen", false);
      this.playerList = this.bool("player_list", "Hide player list", "The list of players shown when holding Tab", false);
      this.section("Player HUD");
      this.hotbar = this.bool("hotbar", "Hide hotbar", "Item slots, offhand slot and the spectator hotbar", false);
      this.health = this.bool("health", "Hide health", "Your hearts, including absorption hearts", false);
      this.armor = this.bool("armor", "Hide armor bar", "The armor points above the hotbar", false);
      this.hunger = this.bool("hunger", "Hide hunger", "The food bar above the hotbar", false);
      this.air = this.bool("air", "Hide air bubbles", "Your remaining breath underwater", false);
      this.mountHealth = this.bool("mount_health", "Hide mount health", "The hearts of the animal you are riding", false);
      this.infoBar = this.bool("info_bar", "Hide experience / info bar", "The XP bar and level, locator bar and mount jump bar", false);
      this.itemName = this.bool("item_name", "Hide held item name", "The name shown when selecting an item", false);
      this.section("Other HUD elements");
      this.crosshair = this.bool("crosshair", "Hide crosshair", "The aiming crosshair, including Custom Crosshair", false);
      this.statusEffects = this.bool("status_effects", "Hide effect icons", "Minecraft's potion effect icons in the top right", false);
      this.chat = this.bool("chat", "Hide chat", "Hide chat while playing; opening chat still shows its history", false);
      this.soundSubtitles = this.bool("sound_subtitles", "Hide sound subtitles", "The accessibility captions for nearby sounds", false);
   }

   public void initHud() {
      this.hide(VanillaHudElements.SCOREBOARD, this.scoreboard);
      this.hide(VanillaHudElements.TITLE_AND_SUBTITLE, this.titles);
      this.hide(VanillaHudElements.OVERLAY_MESSAGE, this.actionBar);
      this.hide(VanillaHudElements.BOSS_BAR, this.bossBars);
      HudElementRegistry.replaceElement(VanillaHudElements.PLAYER_LIST, var1 -> (var2, var3) -> {
         if (this.hides(this.playerList)) {
            class_310.method_1551().field_1705.method_1750().method_1921(false);
         } else {
            var1.render(var2, var3);
         }
      });
      this.hide(VanillaHudElements.HOTBAR, this.hotbar);
      this.hide(VanillaHudElements.SPECTATOR_MENU, this.hotbar);
      this.hide(VanillaHudElements.HEALTH_BAR, this.health);
      this.hide(VanillaHudElements.ARMOR_BAR, this.armor);
      this.hide(VanillaHudElements.FOOD_BAR, this.hunger);
      this.hide(VanillaHudElements.AIR_BAR, this.air);
      this.hide(VanillaHudElements.MOUNT_HEALTH, this.mountHealth);
      this.hide(VanillaHudElements.INFO_BAR, this.infoBar);
      this.hide(VanillaHudElements.EXPERIENCE_LEVEL, this.infoBar);
      this.hide(VanillaHudElements.HELD_ITEM_TOOLTIP, this.itemName);
      this.hide(VanillaHudElements.SPECTATOR_TOOLTIP, this.itemName);
      this.hide(VanillaHudElements.CROSSHAIR, this.crosshair);
      this.hide(VanillaHudElements.STATUS_EFFECTS, this.statusEffects);
      HudElementRegistry.replaceElement(VanillaHudElements.CHAT, var1 -> (var2, var3) -> {
         if (!this.hides(this.chat) || class_310.method_1551().field_1755 instanceof class_408) {
            var1.render(var2, var3);
         }
      });
      this.hide(VanillaHudElements.SUBTITLES, this.soundSubtitles);
   }

   private boolean hides(dev.uwuclient.eb.k.v var1) {
      return this.enabled() && var1.enabled();
   }

   private void hide(class_2960 var1, dev.uwuclient.eb.k.v var2) {
      HudElementRegistry.replaceElement(var1, var2x -> (var3, var4) -> {
         if (!this.hides(var2)) {
            var2x.render(var3, var4);
         }
      });
   }
}
