package dev.uwuclient.packages.client.ek;

import java.util.ArrayList;
import java.util.Locale;
import java.util.Optional;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5250;
import net.minecraft.class_5251;

final class p {
   private p() {
   }

   static class_5250 legacy(String var0, class_2583 var1) {
      class_5250 var2 = class_2561.method_43473();
      StringBuilder var3 = new StringBuilder();
      class_2583 var4 = var1;

      for (int var5 = 0; var5 < var0.length(); var5++) {
         char var6 = var0.charAt(var5);
         if ((var6 == '&' || var6 == 167) && var5 + 1 < var0.length()) {
            char var7 = Character.toLowerCase(var0.charAt(var5 + 1));
            class_2583 var8 = null;
            byte var9 = 1;
            if (var7 == '#' && var5 + 8 <= var0.length() && hex(var0, var5 + 2)) {
               var8 = var1.method_27703(class_5251.method_27717(Integer.parseInt(var0, var5 + 2, var5 + 8, 16)));
               var9 = 7;
            } else {
               class_124 var10 = class_124.method_544(var7);
               if (var10 == class_124.field_1070) {
                  var8 = var1;
               } else if (var10 != null && var10.method_543()) {
                  var8 = var1.method_10977(var10);
               } else if (var10 != null) {
                  var8 = var4.method_27706(var10);
               }
            }

            if (var8 != null) {
               flush(var2, var3, var4);
               var4 = var8;
               var5 += var9;
               continue;
            }
         }

         var3.append(var6);
      }

      flush(var2, var3, var4);
      return var2;
   }

   private static void flush(class_5250 var0, StringBuilder var1, class_2583 var2) {
      if (!var1.isEmpty()) {
         var0.method_10852(class_2561.method_43470(var1.toString()).method_10862(var2));
         var1.setLength(0);
      }
   }

   private static boolean hex(String var0, int var1) {
      for (int var2 = var1; var2 < var1 + 6; var2++) {
         if (Character.digit(var0.charAt(var2), 16) < 0) {
            return false;
         }
      }

      return true;
   }

   static String plain(String var0) {
      return legacy(var0, class_2583.field_24360).getString();
   }

   static class_5250 fromName(class_2561 var0, String var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();
      var0.method_27658((var3x, var4x) -> {
         var2.add(var3x);
         var3.add(var4x);
         var4.append(var4x);
         return Optional.empty();
      }, class_2583.field_24360);
      int var5 = find(var4, var1);
      if (var5 < 0) {
         return null;
      } else {
         class_5250 var6 = class_2561.method_43473();
         int var7 = 0;

         for (int var8 = 0; var8 < var3.size(); var8++) {
            String var9 = (String)var3.get(var8);
            int var10 = var7 + var9.length();
            if (var10 > var5) {
               String var11 = var7 >= var5 ? var9 : codesBefore(var9, var5 - var7) + var9.substring(var5 - var7);
               var6.method_10852(class_2561.method_43470(var11).method_10862((class_2583)var2.get(var8)));
            }

            var7 = var10;
         }

         return var6;
      }
   }

   static int find(CharSequence var0, String var1) {
      if (var1.isEmpty()) {
         return -1;
      } else {
         String var2 = var0.toString().toLowerCase(Locale.ROOT);
         String var3 = var1.toLowerCase(Locale.ROOT);

         for (int var4 = var2.indexOf(var3); var4 >= 0; var4 = var2.indexOf(var3, var4 + 1)) {
            int var5 = var4 + var3.length();
            boolean var6 = var4 == 0 || !word(var2.charAt(var4 - 1)) || var4 >= 2 && var2.charAt(var4 - 2) == 167;
            boolean var7 = var5 >= var2.length() || !word(var2.charAt(var5)) || var2.charAt(var5) == 167;
            if (var6 && var7) {
               return var4;
            }
         }

         return -1;
      }
   }

   private static boolean word(char var0) {
      return Character.isLetterOrDigit(var0) || var0 == '_';
   }

   private static String codesBefore(String var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 + 1 < var1; var3++) {
         if (var0.charAt(var3) == 167) {
            class_124 var4 = class_124.method_544(var0.charAt(var3 + 1));
            if (var4 != null) {
               if (var4.method_543() || var4 == class_124.field_1070) {
                  var2.setLength(0);
               }

               var2.append('§').append(var4.method_36145());
            }

            var3++;
         }
      }

      return var2.toString();
   }

}
