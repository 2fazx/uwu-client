package dev.uwuclient.ql;

import dev.uwuclient.opt.EnumValues;

public enum y {
   LINE("Line", "A clean line of light that glows softly behind you."),
   PATH("Path", "A soft path of light glows on the ground behind you."),
   HELIX("Helix", "Two fine threads of light that wind around each other."),
   STARDUST("Stardust", "Soft motes of light drift up from your steps.");

   public final String displayName;
   public final String description;

   private y(String var3, String var4) {
      this.displayName = var3;
      this.description = var4;
   }

   public static String[] names() {
      y[] var0 = (y[])((y[])EnumValues.values(y.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].displayName;
      }

      return var1;
   }

   public static y of(String var0) {
      for (y var4 : (y[])((y[])EnumValues.values(y.class))) {
         if (var4.displayName.equals(var0)) {
            return var4;
         }
      }

      return LINE;
   }

   boolean atHips() {
      return this == LINE || this == HELIX;
   }
}
