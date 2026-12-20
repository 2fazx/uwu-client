package dev.uwuclient.of;

import dev.uwuclient.eb.k.y;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class b extends dev.uwuclient.eb.v {
   final y target = new y("target", "Target priority", "Who silent anchors fight", "Nearest", List.of("Nearest", "Crosshair", "Lowest health"));
   public final dev.uwuclient.eb.k.v place = this.section("Crystals")
      .bool("place", "Auto crystal", "Hold right click with crystals to place and break at your crosshair", true);
   final dev.uwuclient.eb.k.v breaking = new dev.uwuclient.eb.k.v("break", "Auto break", "Hits the crystal your crosshair is on", true);
   final dev.uwuclient.eb.k.v fast = new dev.uwuclient.eb.k.v(
      "fast", "Fast crystals", "Predicts removal in local worlds; multiplayer waits for the server", true
   );
   public final dev.uwuclient.eb.k.v obsidian = this.bool("obsidian", "Auto obsidian", "Places obsidian at your crosshair when a crystal needs a base", true);
   public final dev.uwuclient.eb.k.v weapon = this.bool(
      "hit_crystal", "Auto switch", "Hold right click with a sword, axe, mace or obsidian near an enemy: place a base and crystals where you look", true
   );
   public final dev.uwuclient.eb.k.t switchRange = this.number(
      "switch_range",
      "Auto switch range",
      "Enemy distance that activates Auto switch; outside it, obsidian places normally",
      6.0,
      1.0,
      12.0,
      0.5,
      dev.uwuclient.eb.k.t.j.unit(" blocks")
   );
   public final dev.uwuclient.eb.k.v requireTotem = this.bool(
      "require_totem", "Stop without totem", "Pause crystals only when neither your offhand nor the chosen hotbar slot has a totem; ignores your HP", false
   );
   public final dev.uwuclient.eb.k.t guardSlot = this.number(
         "guard_slot",
         "Totem hotbar slot",
         "Also accepts a totem in this slot, even while the assist switches items",
         9.0,
         1.0,
         9.0,
         1.0,
         var0 -> "Hotbar " + Math.round(var0)
      )
      .slots(dev.uwuclient.eb.k.t.p.HOTBAR, b::totemIn);
   final dev.uwuclient.eb.k.v weakness = new dev.uwuclient.eb.k.v("anti_weakness", "Anti weakness", "Hits crystals with a weapon under Weakness", true);
   final dev.uwuclient.eb.k.t minDamage = new dev.uwuclient.eb.k.t(
      "min_damage", "Minimum damage", "Less to your target is not worth a blast", 2.0, 0.5, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥")
   );
   final dev.uwuclient.eb.k.t facePlace = new dev.uwuclient.eb.k.t(
      "face_place",
      "Face place below",
      "Below this, any blast that hurts is worth it",
      3.0,
      0.0,
      10.0,
      0.5,
      var0 -> var0 <= 0.0 ? "Off" : dev.uwuclient.eb.k.t.j.unit(" ♥").apply(var0)
   );
   final dev.uwuclient.eb.k.t placeDelay = new dev.uwuclient.eb.k.t(
      "place_delay", "Place delay", "How long after a hit the next crystal goes down", 0.0, 0.0, 250.0, 50.0, dev.uwuclient.eb.k.t.j.unit(" ms")
   );
   final dev.uwuclient.eb.k.t breakDelay = new dev.uwuclient.eb.k.t(
      "break_delay", "Break delay", "How long a new crystal stands before it is hit", 0.0, 0.0, 250.0, 50.0, dev.uwuclient.eb.k.t.j.unit(" ms")
   );
   public final dev.uwuclient.eb.k.v anchors = this.section("Anchors")
      .bool("anchors", "Silent auto anchor", "Hold right click with anchors: silently place, charge and detonate", true);
   public final dev.uwuclient.eb.k.v anchorRequireTotem = this.bool(
      "anchor_require_totem",
      "Stop without totem",
      "Pause anchors only when neither your offhand nor the chosen hotbar slot has a totem; ignores your HP",
      false
   );
   public final dev.uwuclient.eb.k.t anchorGuardSlot = this.number(
         "anchor_guard_slot",
         "Totem hotbar slot",
         "Also accepts a totem in this slot, even while the assist switches items",
         9.0,
         1.0,
         9.0,
         1.0,
         var0 -> "Hotbar " + Math.round(var0)
      )
      .slots(dev.uwuclient.eb.k.t.p.HOTBAR, b::totemIn);
   final dev.uwuclient.eb.k.t anchorTurnSpeed = new dev.uwuclient.eb.k.t(
      "anchor_turn_speed", "Anchor turn speed", "How fast the silent aim turns for anchors", 3600.0, 180.0, 3600.0, 30.0, dev.uwuclient.eb.k.t.j.unit("°/s")
   );
   public final dev.uwuclient.eb.k.v anchorTotem = this.bool(
      "anchor_totem", "Totem before blast", "After charging, holds a hotbar totem to detonate; Stop without totem controls pausing", true
   );
   public final dev.uwuclient.eb.k.t anchorTotemSlot = this.number(
         "anchor_totem_slot",
         "Anchor totem slot",
         "Auto prefers Auto Totem's hotbar slot; otherwise chooses the slot you set",
         0.0,
         0.0,
         9.0,
         1.0,
         var0 -> var0 < 1.0 ? "Auto" : "Hotbar " + Math.round(var0)
      )
      .slots(dev.uwuclient.eb.k.t.p.HOTBAR, b::totemIn);
   public final dev.uwuclient.eb.k.v save = this.bool("save", "Save anchor", "Places a glowstone shield between you and the anchor when possible", true);
   public final dev.uwuclient.eb.k.t saveFrom = this.number(
      "save_from", "Save from", "Shield when a blast would take this much from you", 3.0, 0.5, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥")
   );
   final dev.uwuclient.eb.k.v restock = new dev.uwuclient.eb.k.v("restock", "Restock", "Refills crystals, obsidian, glowstone, anchors", false);
   final dev.uwuclient.eb.k.t restockBelow = new dev.uwuclient.eb.k.t(
      "restock_below", "Restock below", "A stack with fewer than this is topped up", 16.0, 4.0, 48.0, 4.0, dev.uwuclient.eb.k.t.j.INTEGER
   );
   final dev.uwuclient.eb.k.t keep = new dev.uwuclient.eb.k.t(
      "keep", "Keep health", "What your own blasts always leave you, in hearts", 2.0, 0.0, 10.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" ♥")
   );
   final dev.uwuclient.eb.k.t maxSelf = new dev.uwuclient.eb.k.t(
      "max_self",
      "Max self damage",
      "The most your own blast may take from you",
      20.0,
      1.0,
      20.0,
      0.5,
      var0 -> var0 >= 20.0 ? "Off" : dev.uwuclient.eb.k.t.j.unit(" ♥").apply(var0)
   );
   final y trade = new y("trade", "Trade pops", "May pop your totem to kill or pop theirs", "Never", List.of("Never", "For a kill", "For a pop"));
   final dev.uwuclient.eb.k.v friends = new dev.uwuclient.eb.k.v(
      "ignore_friends", "Ignore friends", "Never aims at the friends on your profile, and sets off no blast that would hurt them", true
   );
   public final dev.uwuclient.eb.k.v preview = this.section("Visuals").bool("preview", "Damage preview", "What a blast does to your target and to you", true);

   public b() {
      super("crystal_assist", "Crystal Assist", "Hold right click for crystals or silent anchors", "gem", dev.uwuclient.eb.b.COMBAT);
      this.obsidian.visibleWhen(this.place::enabled);
      this.weapon.visibleWhen(this.place::enabled);
      this.switchRange.visibleWhen(() -> this.place.enabled() && this.weapon.enabled());
      this.requireTotem.visibleWhen(this.place::enabled);
      this.guardSlot.visibleWhen(() -> this.place.enabled() && this.requireTotem.enabled());
      this.anchorRequireTotem.visibleWhen(this.anchors::enabled);
      this.anchorGuardSlot.visibleWhen(() -> this.anchors.enabled() && this.anchorRequireTotem.enabled());
      this.anchorTotem.visibleWhen(this.anchors::enabled);
      this.anchorTotemSlot.visibleWhen(() -> this.anchors.enabled() && this.anchorTotem.enabled());
      this.save.visibleWhen(this.anchors::enabled);
      this.saveFrom.visibleWhen(() -> this.anchors.enabled() && this.save.enabled());
   }

   private static boolean totemIn(int var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return var1 != null && var1.method_31548().method_5438(var0).method_57826(class_9334.field_54274);
   }

   @Override
   protected void onDisable() {
      v.letGo();
   }
}
