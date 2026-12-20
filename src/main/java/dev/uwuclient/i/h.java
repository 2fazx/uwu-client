package dev.uwuclient.i;

public final class h extends dev.uwuclient.eb.v {
   public final dev.uwuclient.eb.k.v hideOwn;
   public final dev.uwuclient.eb.k.l nickname;
   public final dev.uwuclient.eb.k.l alsoHide;
   public final dev.uwuclient.eb.k.v hideOwnSkin;
   public final dev.uwuclient.eb.k.h customNames;
   public final dev.uwuclient.eb.k.v hideOthers;
   public final dev.uwuclient.eb.k.l othersName;
   public final dev.uwuclient.eb.k.v hideOthersSkins;

   public h() {
      super("nick_hider", "Nick Hider", "Hide your name in screenshots and streams", "venetian-mask", dev.uwuclient.eb.b.PLAYER);
      this.section("You");
      this.hideOwn = this.bool("hide_own", "Hide your name", "Chat, tab, name tags, books, signs and more", true);
      this.nickname = this.add(
         new dev.uwuclient.eb.k.l("nickname", "Nickname", "Shown instead of your name · &d colours work", "uwu client", 64)
            .placeholder("uwu client")
            .colorCodes()
      );
      this.nickname.visibleWhen(this.hideOwn::enabled);
      this.alsoHide = this.add(
         new dev.uwuclient.eb.k.l("also_hide", "Also hide", "Server nicks, alts… separated by commas", "", 256).placeholder("Nick, alt, …").masked()
      );
      this.alsoHide.visibleWhen(this.hideOwn::enabled);
      this.hideOwnSkin = this.bool("hide_own_skin", "Hide your skin", "Wear a default skin, on your head items too", false);
      this.section("Other players");
      this.customNames = this.add(new dev.uwuclient.eb.k.h("custom_names", "Custom names", "Give chosen players a name, like Henk → Pieter"));
      this.hideOthers = this.bool("hide_others", "Hide other names", "Everyone else gets a numbered stand-in", false);
      this.othersName = this.add(
         new dev.uwuclient.eb.k.l("others_name", "Their name", "Numbered per player, like Player 3", "Player", 24).placeholder("Player").colorCodes()
      );
      this.othersName.visibleWhen(this.hideOthers::enabled);
      this.hideOthersSkins = this.bool("hide_others_skins", "Hide their skins", "Default skins for everyone else", false);
   }

   @Override
   protected void onEnable() {
      v.setEnabled(true);
   }

   @Override
   protected void onDisable() {
      v.setEnabled(false);
   }
}
