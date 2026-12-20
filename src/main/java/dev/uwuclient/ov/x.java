package dev.uwuclient.ov;

public final class x {
   static final boolean OPEN = true;
   private static volatile boolean allowed = true;

   private x() {
   }

   public static boolean allows() {
      return true;
   }

   static boolean dev() {
      return false;
   }

   static void start(boolean var0) {
      allowed = true;
   }

   static void set(boolean var0) {
      allowed = true;
   }
}
