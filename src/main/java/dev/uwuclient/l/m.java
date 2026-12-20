package dev.uwuclient.l;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;

final class m {
   private static final String[] SUFFIXES = new String[]{"qt", "q", "t", "b", "m", "k"};
   private static final String[] SHOWN = new String[]{"QT", "Q", "T", "B", "M", "k"};
   private static final int[] POWERS = new int[]{18, 15, 12, 9, 6, 3};
   private static final Pattern NUMBER = Pattern.compile("\\d[\\d.,]*(?:\\s?(?:[qQ][tT]|[kKmMbBtTqQ]))?");
   private static final double TENTHS = 10.0;
   private static final double TEN = 10.0;

   private m() {
   }

   static double parse(String var0) {
      if (var0 == null) {
         return Double.NaN;
      } else {
         String var1 = var0.strip().toLowerCase(Locale.ROOT).replace(",", "").replace("_", "").replace(" ", "");

         while (!var1.isEmpty() && (var1.charAt(0) == '$' || var1.charAt(0) == 8364 || var1.charAt(0) == 163)) {
            var1 = var1.substring(1);
         }

         if (var1.isEmpty()) {
            return Double.NaN;
         } else {
            for (int var2 = 0; var2 < SUFFIXES.length; var2++) {
               if (var1.endsWith(SUFFIXES[var2]) && var1.length() > SUFFIXES[var2].length()) {
                  double var3 = number(var1.substring(0, var1.length() - SUFFIXES[var2].length()));
                  return var3 * Math.pow(10.0, POWERS[var2]);
               }
            }

            return number(var1);
         }
      }
   }

   private static double number(String var0) {
      try {
         double var1 = Double.parseDouble(var0);
         return Double.isFinite(var1) ? var1 : Double.NaN;
      } catch (NumberFormatException var3) {
         return Double.NaN;
      }
   }

   static String shortForm(double var0) {
      double var2 = Math.abs(var0);

      for (int var4 = 0; var4 < POWERS.length; var4++) {
         double var5 = Math.pow(10.0, POWERS[var4]);
         if (var2 >= var5) {
            double var7 = Math.round(var0 / var5 * 10.0) / 10.0;
            return plain(var7) + SHOWN[var4];
         }
      }

      return Long.toString(Math.round(var0));
   }

   private static String plain(double var0) {
      return var0 == Math.rint(var0) ? Long.toString((long)var0) : Double.toString(var0);
   }

   static class_2561 replaceNumber(class_2561 var0, String var1) {
      return splice(var0, var1, false);
   }

   static class_2561 replaceValue(class_2561 var0, String var1) {
      return splice(var0, var1, true);
   }

   private static class_2561 splice(class_2561 var0, String var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      var0.method_27658((var2x, var3x) -> {
         var3.add(var2x);
         var4.add(var3x);
         return Optional.empty();
      }, class_2583.field_24360);
      String var5 = String.join("", var4);
      int var6;
      int var7;
      if (var2) {
         var6 = firstDigit(var5);
         var7 = var5.length();
      } else {
         Matcher var8 = NUMBER.matcher(var5);
         var6 = -1;

         for (var7 = -1; var8.find(); var7 = var8.end()) {
            var6 = var8.start();
         }
      }

      if (var6 < 0) {
         return var0;
      } else {
         class_5250 var18 = class_2561.method_43473();
         int var9 = 0;
         boolean var10 = false;

         for (int var11 = 0; var11 < var4.size(); var11++) {
            String var12 = (String)var4.get(var11);
            class_2583 var13 = (class_2583)var3.get(var11);
            int var15 = var9 + var12.length();
            int var16 = Math.min(var15, var6);
            if (var16 > var9) {
               var18.method_10852(class_2561.method_43470(var12.substring(0, var16 - var9)).method_10862(var13));
            }

            if (!var10 && var6 >= var9 && var6 < var15) {
               var18.method_10852(class_2561.method_43470(var1).method_10862(var13));
               var10 = true;
            }

            int var17 = Math.max(var9, var7);
            if (var15 > var17) {
               var18.method_10852(class_2561.method_43470(var12.substring(var17 - var9)).method_10862(var13));
            }

            var9 = var15;
         }

         if (!var10) {
            var18.method_10852(class_2561.method_43470(var1));
         }

         return var18;
      }
   }

   private static int firstDigit(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (Character.isDigit(var0.charAt(var1))) {
            return var1;
         }
      }

      return -1;
   }
}
