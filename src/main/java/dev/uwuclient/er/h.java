package dev.uwuclient.er;

import dev.uwuclient.eb.y;
import dev.uwuclient.o.q;
import net.minecraft.class_11246;

public final class h {
   private static final int NONE = Integer.MAX_VALUE;
   private static boolean marked;
   private static boolean blurWanted;

   private h() {
   }

   static void reset() {
      marked = false;
      blurWanted = false;
   }

   public static void mark(class_11246 var0) {
      if (needed()) {
         h.v var1 = (h.v)var0;
         if (var1.uwuclient$blurStratum() == Integer.MAX_VALUE) {
            var1.uwuclient$setBlurStratum(var1.uwuclient$stratumCount() - 1);
            marked = true;
         }
      }
   }

   public static boolean blur(class_11246 var0) {
      if (!marked) {
         return false;
      } else {
         h.v var1 = (h.v)var0;
         var1.uwuclient$setBlurStratum(var1.uwuclient$stratumCount() - 1);
         blurWanted = true;
         return true;
      }
   }

   public static void split(Runnable var0) {
      t var1 = t.get();
      var1.flushHudFront();
      if (!marked || blurWanted) {
         var0.run();
      }

      var1.flushScreen();
   }

   public static boolean marked() {
      return marked;
   }

   private static boolean needed() {
      return q.frontWanted() || y.INVENTORY.enabled();
   }

   public interface v {
      int uwuclient$blurStratum();

      void uwuclient$setBlurStratum(int var1);

      int uwuclient$stratumCount();
   }
}
