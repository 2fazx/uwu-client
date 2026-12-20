package dev.uwuclient.qe;

import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class ds {
   private static final String SMALL = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡʏᴢ";
   private static final String PLAIN = "abcdefghijklmnopqrstuvwyz";
   private static final Pattern MONEY = Pattern.compile("\\$\\s*([0-9][0-9.,]*)\\s*([kmbt])?(?![a-z])");
   private static final Pattern NOT_A_PRICE = Pattern.compile("balance|you have|your money|wallet|worth|sell|profit|per hour|total spent");
   private static final Pattern A_PRICE = Pattern.compile("price|cost|buy|pay|for");

   private ds() {
   }

   static String plain(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == 167) {
            var2++;
         } else {
            int var4 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡʏᴢ".indexOf(var3);
            var1.append(var4 >= 0 ? "abcdefghijklmnopqrstuvwyz".charAt(var4) : var3);
         }
      }

      return var1.toString().toLowerCase(Locale.ROOT).replaceAll("\\s+", " ").strip();
   }

   static double money(String var0) {
      Matcher var1 = MONEY.matcher(var0);
      return var1.find() ? amount(var1.group(1), var1.group(2)) : -1.0;
   }

   static double amount(String var0, String var1) {
      String var2 = var0.replaceAll("[.,]+$", "");
      int var3 = var2.lastIndexOf(46);
      int var4 = var2.lastIndexOf(44);
      if (var4 >= 0 && var3 < 0 && var1 != null && var2.length() - var4 - 1 != 3) {
         var2 = var2.replace(',', '.');
      } else {
         var2 = var2.replace(",", "");
      }

      if (var2.indexOf(46) != var2.lastIndexOf(46)) {
         var2 = var2.replace(".", "");
      }

      double var5;
      try {
         var5 = Double.parseDouble(var2);
      } catch (NumberFormatException var9) {
         return -1.0;
      }

      String var7 = var1 == null ? "" : var1;

      return var5 * switch (var7) {
         case "k" -> 1000.0;
         case "m" -> 1000000.0;
         case "b" -> 1.0E9;
         case "t" -> 1.0E12;
         default -> 1.0;
      };
   }

   static double price(List<String> var0) {
      double var1 = -1.0;

      for (String var4 : var0) {
         double var5 = money(var4);
         if (!(var5 < 0.0) && !NOT_A_PRICE.matcher(var4).find()) {
            if (A_PRICE.matcher(var4).find()) {
               return var5;
            }

            if (var1 < 0.0) {
               var1 = var5;
            }
         }
      }

      return var1;
   }

   static String money(double var0) {
      if (var0 < 0.0) {
         return "?";
      } else {
         double var2 = var0;
         String var4 = "";

         for (String var8 : new String[]{"K", "M", "B", "T"}) {
            if (var2 < 999.5) {
               break;
            }

            var2 /= 1000.0;
            var4 = var8;
         }

         String var9 = !(var2 >= 99.95) && var2 != Math.floor(var2) ? String.format(Locale.ROOT, "%.1f", var2) : String.valueOf(Math.round(var2));
         return "$" + var9 + var4;
      }
   }
}
