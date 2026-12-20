package dev.uwuclient.packages.duels.h;

import dev.uwuclient.h.u;
import dev.uwuclient.packages.duels.oa.x;
import java.util.function.IntSupplier;
import net.minecraft.class_1792;
import net.minecraft.class_310;
import net.minecraft.class_490;
import net.minecraft.class_746;

public final class v {
   private static class_490 screen;
   private static class_746 owner;
   private static v.l pending;
   private static IntSupplier clicks;
   private static int[] watched;
   private static class_1792[] expected;
   private static int openedTick;
   private static int clickedTick;
   private static boolean clicked;
   private static boolean blocking;
   private static v.l completed;
   private static int result;
   private static int closedTick;
   private static int begunTick = Integer.MIN_VALUE;

   private v() {
   }

   public static void beginTick(class_746 var0) {
      int var1 = var0 == null ? Integer.MIN_VALUE : var0.field_6012;
      if (var1 != begunTick) {
         begunTick = var1;
         blocking = screen != null;
      }

      if (completed != null && (owner != var0 || var0.field_6012 > closedTick + 1)) {
         completed = null;
      }
   }

   public static boolean blocking() {
      return blocking;
   }

   public static boolean active() {
      return screen != null;
   }

   public static boolean owns(class_310 var0, class_746 var1) {
      return screen != null && var0.field_1755 == screen && var1 == owner;
   }

   public static boolean clicked() {
      return screen != null && clicked;
   }

   public static boolean swappingArmour() {
      return screen != null && pending != null && (pending.action() == v.i.WEAR || pending.action() == v.i.TAKE_OFF);
   }

   public static boolean tick(class_310 var0, class_746 var1) {
      if (!owns(var0, var1) || var1.field_6012 - openedTick > 10) {
         return false;
      } else if (clicked) {
         if (var1.field_6012 > clickedTick) {
            var1.method_7346();
            screen = null;
            completed = pending;
            closedTick = var1.field_6012;
            pending = null;
            clicks = null;
            watched = null;
            expected = null;
         }

         return true;
      } else if (var1.field_6012 > openedTick && x.ready(var0, var1)) {
         for (int var2 = 0; var2 < watched.length; var2++) {
            if (!var1.field_7498.method_7611(watched[var2]).method_7677().method_31574(expected[var2])) {
               return false;
            }
         }

         result = clicks.getAsInt();
         x.clicked(var1);
         clicked = true;
         clickedTick = var1.field_6012;
         return true;
      } else {
         return true;
      }
   }

   public static int hand(class_310 var0, class_746 var1, int var2, int var3, IntSupplier var4) {
      return request(var0, var1, new v.l(v.i.HAND, var2, var3), var4, u.menuSlot(var2));
   }

   public static boolean wear(class_310 var0, class_746 var1, int var2, IntSupplier var3) {
      return request(var0, var1, new v.l(v.i.WEAR, var2, 0), var3, u.menuSlot(var2)) != -1;
   }

   public static boolean totem(class_310 var0, class_746 var1, int var2, IntSupplier var3) {
      return request(var0, var1, new v.l(v.i.TOTEM, var2, 0), var3, u.menuSlot(var2)) != -1;
   }

   public static boolean takeOff(class_310 var0, class_746 var1, int var2, IntSupplier var3) {
      int[] var4 = var2 == -1 ? new int[]{6} : new int[]{6, var2};
      return request(var0, var1, new v.l(v.i.TAKE_OFF, 0, 0), var3, var4) != -1;
   }

   private static int request(class_310 var0, class_746 var1, v.l var2, IntSupplier var3, int... var4) {
      if (completed != null) {
         boolean var5 = completed.equals(var2) && owner == var1;
         completed = null;
         if (var5) {
            return result;
         }
      }

      if (!blocking && var0.field_1755 == null && x.ready(var0, var1) && !var1.method_56992() && !var0.field_1761.method_2895()) {
         owner = var1;
         pending = var2;
         clicks = var3;
         watched = var4;
         expected = new class_1792[var4.length];

         for (int var6 = 0; var6 < var4.length; var6++) {
            expected[var6] = var1.field_7498.method_7611(var4[var6]).method_7677().method_7909();
         }

         openedTick = var1.field_6012;
         clicked = false;
         blocking = true;
         screen = new class_490(var1);
         var0.method_1577().method_4912();
         var0.method_1507(screen);
         return -1;
      } else {
         return -1;
      }
   }

   public static void reset(class_310 var0) {
      if (owns(var0, var0.field_1724) && var0.field_1687 != null && owner.field_7512 == owner.field_7498) {
         owner.method_7346();
      }

      screen = null;
      owner = null;
      pending = null;
      completed = null;
      clicks = null;
      watched = null;
      expected = null;
      blocking = true;
   }

private static enum i {
      HAND,
      WEAR,
      TOTEM,
      TAKE_OFF;

}

   private record l(v.i action, int slot, int avoid) {
}
}
