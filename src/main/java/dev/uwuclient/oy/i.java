package dev.uwuclient.oy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class i {
   private static final List<i.k> INTERCEPTORS = new ArrayList<>(2);

   private i() {
   }

   public static void register(i.k var0) {
      INTERCEPTORS.add(var0);
   }

   public static boolean intercept(String var0) {
      if (t.sendingForModule()) {
         return false;
      } else {
         for (int var1 = 0; var1 < INTERCEPTORS.size(); var1++) {
            if (INTERCEPTORS.get(var1).intercept(var0)) {
               return true;
            }
         }

         return false;
      }
   }

   public static String name(String var0) {
      String var1 = var0.strip();
      if (var1.startsWith("/")) {
         var1 = var1.substring(1);
      }

      int var2 = var1.indexOf(32);
      return (var2 < 0 ? var1 : var1.substring(0, var2)).toLowerCase(Locale.ROOT);
   }

   @FunctionalInterface
   public interface k {
      boolean intercept(String var1);
   }
}
