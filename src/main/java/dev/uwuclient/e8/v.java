package dev.uwuclient.e8;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_310;

public final class v extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.y skin = this.mode("skin", "Skin", "What you wear", g.OWN.label, g.labels());
   public final dev.uwuclient.eb.k.v size = this.bool("size", "Own size", "Each skin its own height and build, only for you", true);
   public final dev.uwuclient.eb.k.v hideArmor = this.bool("hide_armor", "Hide armor", "Your armor is not drawn over your skin in third person", false);
   public final dev.uwuclient.eb.k.t depth = this.section("3D layer")
      .number("depth", "Depth", "How far the outer layer stands out", 1.0, 0.5, 1.5, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Everyone's skin in 3D, not only yours", true);
   public final dev.uwuclient.eb.k.v firstPerson = this.bool("first_person", "First person", "Your sleeves in 3D on your hands", true);
   public final dev.uwuclient.eb.k.v uwuVoice = this.section("UwU Girl")
      .bool("uwu_voice", "UwU voice", "Occasionally says uwu, more often at three hunger icons or less", true);
   public final dev.uwuclient.eb.k.t uwuVolume = this.number(
      "uwu_volume", "Voice volume", "Also follows the game's Players volume", 0.55, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final k maskKey = this.section("Spider-Man")
      .keybind("mask_key", "Mask key", "Take off and throw the mask; press again nearby to pick it up and wear it");

   public v() {
      super("skins_3d", "3D Skins", "Real 3D skins, and a wardrobe of new ones", "shirt", b.COSMETICS);
      this.uwuVoice.visibleWhen(() -> this.preset() == g.UWU_GIRL);
      this.uwuVolume.visibleWhen(() -> this.preset() == g.UWU_GIRL && this.uwuVoice.enabled());
      this.maskKey.visibleWhen(() -> this.preset() == g.SPIDERMAN);
   }

   public g preset() {
      return g.byLabel(this.skin.get());
   }

   @Override
   protected void onDisable() {
      j.cancelAction();
      B0.m17(class_310.method_1551());
      w.release();
   }
}
