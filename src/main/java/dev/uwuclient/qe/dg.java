package dev.uwuclient.qe;

import net.minecraft.class_2338;

public final class dg {
   private static class_2338 waiting;
   private static boolean answer;

   private dg() {
   }

   static void listen(class_2338 var0) {
      waiting = var0;
      answer = false;
   }

   static boolean answered() {
      return answer;
   }

   public static void answered(class_2338 var0) {
      if (waiting != null && waiting.equals(var0)) {
         answer = true;
      }
   }
}
