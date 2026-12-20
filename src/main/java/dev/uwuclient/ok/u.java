package dev.uwuclient.ok;

import dev.uwuclient.eb.v;
import net.minecraft.class_310;

public final class u extends v {
   public static final String PHOTO = "Photo";
   public static final String SKIN = "Skin";
   public final dev.uwuclient.eb.k.l name;
   public final dev.uwuclient.eb.k.y portrait;
   public final dev.uwuclient.eb.k.v track;
   public final dev.uwuclient.eb.k.v journey;
   public final dev.uwuclient.eb.k.v idle;
   public final dev.uwuclient.eb.k.v middleClick;
   public final dev.uwuclient.eb.k.v sync;

   public u() {
      super("profile", "Profile", "What your profile keeps, and whether uwuclient.com shows it", "circle-user-round", dev.uwuclient.eb.b.CLIENT, false);
      this.section("You");
      this.name = this.add(new dev.uwuclient.eb.k.l("name", "Display name", "Shown instead of your Minecraft name", "", 24).placeholder("Your Minecraft name"));
      this.portrait = this.mode("portrait", "Portrait", "Your own photo, or your skin as a 3D model", "Photo", new String[]{"Photo", "Skin"});
      this.section("Statistics");
      this.track = this.bool("track", "Keep statistics", "Play time, distance, blocks, fights and your records", true);
      this.idle = this.bool("idle", "Count idle time", "Keep counting while you stand still for a while", false);
      this.section("Journey");
      this.journey = this.bool("journey", "Record your route", "Draws the map of where you went in each session", true);
      this.section("Friends");
      this.middleClick = this.bool("middle_click", "Middle-click friends", "Middle-click a player to add them as a friend, or to remove them", true);
      this.section("Website");
      this.sync = this.bool("sync", "Show on uwuclient.com", "Your statistics in your dashboard on the website. Never your route or what you type", false);
   }

   public String displayName() {
      if (dev.uwuclient.ov.v.linked()) {
         String var2 = dev.uwuclient.ov.v.username();
         return var2 == null ? "uwu client profile" : var2;
      } else {
         String var1 = this.name.get().trim();
         return var1.isEmpty() ? dev.uwuclient.i.c.plain(class_310.method_1551().method_1548().method_1676()) : var1;
      }
   }

   public boolean photoPortrait() {
      return this.portrait.is("Photo");
   }
}
