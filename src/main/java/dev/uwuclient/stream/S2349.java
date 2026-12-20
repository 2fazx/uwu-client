package dev.uwuclient.stream;

public final class S2349 {
   private static boolean on;
   private static int depth;
   private static Thread thread;
   private static int vanillaDepth;
   private static Thread vanillaThread;

   private S2349() {
   }

   public static boolean clean() {
      return on && Thread.currentThread() == thread;
   }

   public static void begin() {
      thread = Thread.currentThread();
      depth++;
      on = true;
   }

   public static void end() {
      if (depth > 0) {
         depth--;
      }

      on = depth > 0;
   }

   public static boolean vanilla() {
      return vanillaDepth > 0 && Thread.currentThread() == vanillaThread;
   }

   public static void enterVanilla(boolean var0) {
      if (var0) {
         vanillaThread = Thread.currentThread();
         vanillaDepth++;
      }
   }

   public static void exitVanilla(boolean var0) {
      if (var0 && vanillaDepth > 0) {
         vanillaDepth--;
      }
   }
}
