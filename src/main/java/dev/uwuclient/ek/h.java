package dev.uwuclient.ek;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.l;
import dev.uwuclient.eb.k.y;

public final class h extends v {
   public static final String NONE = "None";
   public static final String YOU = "Only you";
   public static final String EVERYONE = "Everyone";
   public final dev.uwuclient.eb.k.v staff;
   public final dev.uwuclient.eb.k.v media;
   public final y donut;
   public final l prefix;
   public final y applyTo;
   public final dev.uwuclient.eb.k.v tabList;

   public h() {
      super("roles", "Roles", "DonutSMP staff roles before your name. Only you see them", "badge-check", b.PLAYER);
      this.section("Roles");
      this.staff = this.bool("staff_star", "Staff star", "A green ★, as DonutSMP's staff wear it", true);
      this.media = this.bool("media", "Media", "The pink camera with its plus", false);
      this.donut = this.mode("donut_level", "Donut level", "One, two or three light blue plusses", "None", new String[]{"None", "+", "++", "+++"});
      this.prefix = this.add(new l("custom_prefix", "Custom prefix", "Any text before your name · &c colours work", "", 48).placeholder("&6[VIP]").colorCodes());
      this.section("Shown");
      this.applyTo = this.mode("apply_to", "Worn by", "Only your name, or every player's", "Only you", new String[]{"Only you", "Everyone"});
      this.tabList = this.bool("tab_list", "Tab list", "The roles in the player list too", true);
   }

   public boolean everyone() {
      return this.applyTo.is("Everyone");
   }
}
