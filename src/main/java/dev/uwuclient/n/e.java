package dev.uwuclient.n;

import dev.uwuclient.mixin.M1394;
import io.netty.channel.ChannelHandlerContext;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_10265;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_2602;
import net.minecraft.class_2661;
import net.minecraft.class_2678;
import net.minecraft.class_2707;
import net.minecraft.class_2708;
import net.minecraft.class_2724;
import net.minecraft.class_5892;
import net.minecraft.class_8042;
import net.minecraft.class_8588;
import net.minecraft.class_9151;

final class e {
   private static final long MAX_HOLD_NANOS = TimeUnit.SECONDS.toNanos(1L);
   private static final long PAUSE_AFTER_CRITICAL_NANOS = TimeUnit.SECONDS.toNanos(1L);
   private static final long PAUSE_AFTER_WORLD_NANOS = TimeUnit.SECONDS.toNanos(5L);
   private static final ConcurrentLinkedDeque<e.x> queue = new ConcurrentLinkedDeque<>();
   private static volatile boolean holding;
   private static volatile long delayNanos;
   private static volatile long pausedUntil;
   private static volatile class_2535 connection;
   private static volatile ChannelHandlerContext context;
   private static boolean releasing;
   private static boolean releaseScheduled;

   private e() {
   }

   static boolean onReceive(class_2535 var0, ChannelHandlerContext var1, class_2596<?> var2) {
      if (!releasing && var0.method_10744() instanceof class_2602) {
         if (var0 != connection) {
            queue.clear();
            connection = var0;
         }

         context = var1;
         if (critical(var2)) {
            pause(startsWorld(var2) ? PAUSE_AFTER_WORLD_NANOS : PAUSE_AFTER_CRITICAL_NANOS);
            return false;
         } else if (!holding && queue.isEmpty()) {
            return false;
         } else {
            queue.addLast(new e.x(var2, System.nanoTime()));
            if (holding) {
               scheduleRelease();
            } else {
               release(Long.MAX_VALUE);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static void onClosed(class_2535 var0) {
      if (var0 == connection) {
         queue.clear();
         holding = false;
         connection = null;
         context = null;
      }
   }

   static void setHolding(boolean var0, int var1) {
      delayNanos = Math.min(TimeUnit.MILLISECONDS.toNanos(Math.max(0, var1)), MAX_HOLD_NANOS);
      boolean var2 = var0 && System.nanoTime() >= pausedUntil && connection != null;
      boolean var3 = holding;
      holding = var2;
      if (var3 && !var2) {
         flush();
      }
   }

   static void flush() {
      ChannelHandlerContext var0 = context;
      if (var0 != null && !queue.isEmpty()) {
         long var1 = System.nanoTime();
         var0.channel().eventLoop().execute(() -> release(var1));
      }
   }

   static boolean holding() {
      return holding;
   }

   static boolean hasHeld() {
      return !queue.isEmpty();
   }

   static long oldestMillis() {
      e.x var0 = queue.peekFirst();
      return var0 == null ? 0L : TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - var0.arrival());
   }

   static int size() {
      return queue.size();
   }

   static Iterable<e.x> held() {
      return queue;
   }

   static String describe() {
      long var0 = pausedUntil - System.nanoTime();
      return "connection=" + (connection != null) + " paused=" + (var0 > 0L ? TimeUnit.NANOSECONDS.toMillis(var0) + "ms" : "no");
   }

   private static void scheduleRelease() {
      ChannelHandlerContext var0 = context;
      e.x var1 = queue.peekFirst();
      if (!releaseScheduled && var0 != null && var1 != null) {
         long var2 = Math.max(0L, var1.arrival() + delayNanos - System.nanoTime());
         releaseScheduled = true;
         var0.channel().eventLoop().schedule(e::releaseDue, var2, TimeUnit.NANOSECONDS);
      }
   }

   private static void releaseDue() {
      releaseScheduled = false;
      release(System.nanoTime() - delayNanos);
      scheduleRelease();
   }

   private static void pause(long var0) {
      pausedUntil = Math.max(pausedUntil, System.nanoTime() + var0);
      holding = false;
      release(Long.MAX_VALUE);
   }

   private static void release(long var0) {
      class_2535 var2 = connection;
      ChannelHandlerContext var3 = context;
      if (var2 != null && var3 != null) {
         releasing = true;

         e.x var4;
         try {
            while ((var4 = queue.peekFirst()) != null && var4.arrival() <= var0) {
               queue.pollFirst();

               try {
                  ((M1394)var2).uwuclient$backtrackRead(var3, var4.packet());
               } catch (Throwable var9) {
                  var2.exceptionCaught(var3, var9);
               }
            }
         } finally {
            releasing = false;
         }
      } else {
         queue.clear();
      }
   }

   private static boolean startsWorld(class_2596<?> var0) {
      return var0 instanceof class_2678 || var0 instanceof class_2724 || var0 instanceof class_8588;
   }

   private static boolean critical(class_2596<?> var0) {
      if (var0 instanceof class_8042 var1) {
         for (class_2596 var3 : var1.method_48324()) {
            if (critical(var3)) {
               return true;
            }
         }

         return false;
      } else {
         return var0 instanceof class_2708
            || var0 instanceof class_10265
            || var0 instanceof class_2707
            || var0 instanceof class_2724
            || var0 instanceof class_2678
            || var0 instanceof class_8588
            || var0 instanceof class_5892
            || var0 instanceof class_2661
            || var0 instanceof class_9151;
      }
   }

   record x(class_2596<?> packet, long arrival) {
   }
}
