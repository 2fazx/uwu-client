package dev.uwuclient.o.v;

import dev.uwuclient.opt.EnumValues;
import java.util.Locale;

public enum o {
   GENERAL("General", "General", "crosshair", "Armour, held item and who is ahead"),
   CRYSTAL("Crystal", "Crystal PvP", "gem", "Totem pops, totem in hand and armour wear"),
   SWORD("Sword", "Sword", "sword", "Combo, hits traded and who is ahead"),
   AXE("Axe", "Axe & shield", "axe", "Shield up, down or disabled, hits and armour"),
   MACE("Mace", "Mace", "hammer", "Height in the air, totem pops and wind charges"),
   UHC("UHC", "UHC", "apple", "Golden apples eaten, arrow hits and armour"),
   POT("Pot", "Pot", "flask-conical", "Potions thrown, active effects and armour"),
   NETHOP("NethOP", "NethOP", "flask-round", "Potions, experience bottles and totem pops"),
   SMP("SMP", "SMP", "tent-tree", "Totem pops, ender pearls and golden apples"),
   SPEAR("Spear", "Spear", "move-up-right", "Speed, hits traded and who is ahead");

   public final String label;
   public final String title;
   public final String icon;
   public final String description;
   private final String badge;

   private o(String var3, String var4, String var5, String var6) {
      this.label = var3;
      this.title = var4;
      this.icon = var5;
      this.description = var6;
      this.badge = var3.toUpperCase(Locale.ROOT);
   }

   public String badge() {
      return this.badge;
   }

   public static String[] labels() {
      o[] var0 = (o[])((o[])EnumValues.values(o.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].label;
      }

      return var1;
   }

   public static o byLabel(String var0) {
      for (o var4 : (o[])((o[])EnumValues.values(o.class))) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return GENERAL;
   }
}
