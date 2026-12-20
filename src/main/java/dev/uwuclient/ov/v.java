package dev.uwuclient.ov;

import com.google.gson.JsonObject;

public final class v {
   private static final String NAME = "2fazx";
   private static final long RENEWS_AT = System.currentTimeMillis() + 31536000000L;
   private static volatile boolean profileShown = true;
   private static volatile v.q shown;

   private v() {
   }

   public static void init() {
      try {
         dev.uwuclient.ec.i.accountUsername("2fazx");
      } catch (Throwable var1) {
      }

      System.out.println("[uwuclient] account: offline profile 2fazx, licence active");
   }

   public static v.q state() {
      return v.q.PLAYING;
   }

   public static v.q shown() {
      return shown;
   }

   public static boolean linked() {
      return true;
   }

   public static String username() {
      return "2fazx";
   }

   public static String plan() {
      return "monthly";
   }

   public static long renewsAt() {
      return RENEWS_AT;
   }

   public static String holder() {
      return null;
   }

   public static v.t link() {
      return null;
   }

   public static String note() {
      return null;
   }

   public static boolean busy() {
      return false;
   }

   public static JsonObject machine() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("hwid", s.id());
      var0.addProperty("device", s.device());
      return var0;
   }

   public static boolean profileShown() {
      return profileShown;
   }

   public static void profileShown(boolean var0) {
      profileShown = var0;
   }

   public static void checkNow() {
   }

   public static void startLink() {
   }

   public static void reopenLink() {
   }

   public static void copyLink() {
   }

   public static void cancelLink() {
   }

   public static void openSite(String var0) {
   }

   public static void dev(String var0) {
      if (var0 != null && var0.startsWith("status")) {
         System.out.println("[uwuclient] account: state PLAYING linked true @2fazx offline");
      }
   }

   public static enum q {
      CHECKING,
      OFFLINE,
      NOT_LINKED,
      LINKING,
      NO_LICENCE,
      EXPIRED,
      OTHER_DEVICE,
      PLAYING;
   }

   public record t(String code, String url, long expiresAt) {
   }
}
