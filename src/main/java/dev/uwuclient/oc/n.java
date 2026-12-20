package dev.uwuclient.oc;

import dev.uwuclient.opt.EnumValues;

public enum n {
   ROUND("Round", "Soft round discs, the classic creamy look."),
   OVAL("Oval", "Tall ovals, as a cinema lens draws them."),
   BLADES("Blades", "Six softly curved blades, like a stopped-down aperture."),
   STAR("Star", "Every light becomes a little uwu client star."),
   HEART("Heart", "Every light becomes a soft little heart.");

   public final String displayName;
   public final String description;

   private n(String var3, String var4) {
      this.displayName = var3;
      this.description = var4;
   }

   public static String[] names() {
      n[] var0 = (n[])((n[])EnumValues.values(n.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].displayName;
      }

      return var1;
   }
}
