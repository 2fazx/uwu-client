package dev.uwuclient.packages.client.ot;

import java.util.Locale;

public final class e {
   private e() {
   }

   public static String text(double var0) {
      if (var0 < 90.0) {
         return Math.round(var0) + " s";
      } else if (var0 < 5400.0) {
         return Math.round(var0 / 60.0) + " min";
      } else {
         double var2 = var0 / 3600.0;
         return var2 < 10.0 ? String.format(Locale.ROOT, "%.1f h", var2) : Math.round(var2) + " h";
      }
   }

   public static String bearing(double var0, double var2, double var4, double var6) {
      double var8 = var4 - var0;
      double var10 = var6 - var2;
      if (var8 * var8 + var10 * var10 < 1.0) {
         return "here";
      } else {
         double var12 = Math.toDegrees(Math.atan2(var8, -var10));
         String[] var14 = new String[]{"N", "NE", "E", "SE", "S", "SW", "W", "NW"};
         int var15 = Math.floorMod(Math.round(var12 / 45.0), 8);
         return var14[var15];
      }
   }

}
