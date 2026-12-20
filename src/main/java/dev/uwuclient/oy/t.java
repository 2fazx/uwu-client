package dev.uwuclient.oy;

import dev.uwuclient.loader.api.winter.B0;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_2596;
import net.minecraft.class_2797;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_7472;
import net.minecraft.class_9449;

public final class t implements r.w {
   private static final int SPAM_STEP = 20;
   private static final int SPAM_BUDGET = 120;
   private static final int STALLED = 40;
   private static final int NO_CLOCK = 600;
   private static final int MAX_STEP = 400;
   private static final t INSTANCE = new t();
   private static final AtomicInteger SPAM = new AtomicInteger();
   private static boolean installed;
   private static boolean sending;
   private static long serverTime = -1L;
   private static int quiet;

   private t() {
   }

   public static void install() {
      if (!installed) {
         installed = true;
         r.register(INSTANCE);
      }
   }

   public static t.k status(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 == null || var0.field_1687 == null || var0.method_1562() == null) {
         return t.k.OFFLINE;
      } else if (B0.m66(var0)) {
         return t.k.CHAT_HIDDEN;
      } else if (SPAM.get() + 20 <= 120 && (serverTime < 0L || quiet <= 40)) {
         return !B0.m67(var1) ? t.k.MOVING : t.k.READY;
      } else {
         return t.k.BUSY;
      }
   }

   public static boolean send(class_310 var0, String var1) {
      if (!r.betweenTicks()) {
         throw new IllegalStateException("Commands are sent between ticks only");
      } else {
         String var2 = var1.strip();
         if (!var2.isEmpty() && status(var0) == t.k.READY) {
            sending = true;

            try {
               var0.field_1724.field_3944.method_45730(var2);
            } finally {
               sending = false;
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static boolean validPlayerName(String var0) {
      if (var0.length() >= 3 && var0.length() <= 16) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            if ((var2 >= 128 || !Character.isLetterOrDigit(var2)) && var2 != '_') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean sendingForModule() {
      return sending;
   }

   public static void onPacketSent(class_2596<?> var0) {
      if (var0 instanceof class_2797 || var0 instanceof class_7472 || var0 instanceof class_9449) {
         SPAM.addAndGet(20);
      }
   }

   public static void onServerTime(long var0) {
      if (serverTime >= 0L) {
         long var2 = var0 - serverTime;
         int var4 = var2 > 0L && var2 <= 400L ? (int)var2 : quiet;
         SPAM.updateAndGet(var1 -> Math.max(0, var1 - var4));
      }

      serverTime = var0;
      quiet = 0;
   }

   public static int spam() {
      return SPAM.get();
   }

   @Override
   public void endTick(class_310 var1) {
      if (var1.field_1687 != null) {
         if (serverTime < 0L) {
            SPAM.updateAndGet(var0 -> Math.max(0, var0 - 1));
         } else if (++quiet > 600) {
            serverTime = -1L;
         }
      }
   }

   @Override
   public void resetConnection() {
      SPAM.set(0);
      serverTime = -1L;
      quiet = 0;
   }

   public static enum k {
      READY,
      OFFLINE,
      MOVING,
      CHAT_HIDDEN,
      BUSY;
   }
}
