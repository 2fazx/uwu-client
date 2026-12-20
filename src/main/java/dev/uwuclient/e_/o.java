package dev.uwuclient.e_;

import dev.uwuclient.opt.EnumValues;

public enum o {
   LILAC("Lilac", -12897708, -5990462, -263937),
   CREAM("Cream", -12963028, -5529197, -132623),
   NOIR("Noir", -15461354, -8553086, -592138);

   public final String displayName;
   public final int shadow;
   public final int mid;
   public final int light;

   private o(String var3, int var4, int var5, int var6) {
      this.displayName = var3;
      this.shadow = var4;
      this.mid = var5;
      this.light = var6;
   }

   public static String[] names() {
      o[] var0 = (o[])((o[])EnumValues.values(o.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].displayName;
      }

      return var1;
   }

   public static o of(String var0) {
      for (o var4 : (o[])((o[])EnumValues.values(o.class))) {
         if (var4.displayName.equals(var0)) {
            return var4;
         }
      }

      return LILAC;
   }
}
