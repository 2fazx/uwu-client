package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_490;
import net.minecraft.class_746;

final class o {
   private static final int MENU_CHEST = 6;
   private static final int OFFHAND_BUTTON = 40;
   private static class_490 screen;
   private static final List<o.d> clicks = new ArrayList<>();
   private static int openedAt;
   private static int clickedAt;
   private static int settle;
   private static int sourceSlot;
   private static int destination;
   private static class_1799 sourceItem = class_1799.field_8037;
   private static class_1799 destinationItem = class_1799.field_8037;
   private static class_746 owner;
   private static List<o.d> last = List.of();
   private static int again;
   private static int endedAt;
   private static int restUntil;
   private static final int OFTEN = 4;
   private static final int REST = 300;

   private o() {
   }

   static boolean busy() {
      return screen != null;
   }

   static boolean toHotbar(class_310 var0, class_746 var1, int var2, int var3) {
      return begin(var0, var1, List.of(new o.d(dev.uwuclient.h.u.menuSlot(var2), var3, class_1713.field_7791, item(var1, var2))));
   }

   static boolean toOffhand(class_310 var0, class_746 var1, int var2) {
      return begin(var0, var1, List.of(new o.d(dev.uwuclient.h.u.menuSlot(var2), 40, class_1713.field_7791, item(var1, var2))));
   }

   static boolean wear(class_310 var0, class_746 var1, int var2, int var3) {
      if (var2 < 9) {
         return begin(var0, var1, List.of(new o.d(6, var2, class_1713.field_7791, null)));
      } else {
         int var4 = dev.uwuclient.h.u.menuSlot(var2);
         return begin(
            var0,
            var1,
            List.of(
               new o.d(var4, var3, class_1713.field_7791, item(var1, var2)),
               new o.d(6, var3, class_1713.field_7791, null),
               new o.d(var4, var3, class_1713.field_7791, null)
            )
         );
      }
   }

   static boolean drop(class_310 var0, class_746 var1, List<Integer> var2) {
      ArrayList var3 = new ArrayList();

      for (int var5 : var2) {
         var3.add(new o.d(dev.uwuclient.h.u.menuSlot(var5), 1, class_1713.field_7795, item(var1, var5)));
      }

      return !var3.isEmpty() && begin(var0, var1, var3);
   }

   private static class_1792 item(class_746 var0, int var1) {
      return var0.method_31548().method_5438(var1).method_7909();
   }

   private static boolean begin(class_310 var0, class_746 var1, List<o.d> var2) {
      if (screen == null && i.room(var0) && B2.m21(var0, var1) && !var1.method_56992() && !var0.field_1761.method_2895()) {
         int var3 = var1.field_6012;
         if (owner != var1) {
            last = List.of();
            again = 0;
            restUntil = 0;
         }

         if (var3 < restUntil) {
            return false;
         } else {
            again = var2.equals(last) && var3 - endedAt < 60 ? again + 1 : 0;
            if (again >= 4) {
               again = 0;
               restUntil = var3 + 300;
               return false;
            } else {
               last = List.copyOf(var2);
               i.setAside(var0);
               owner = var1;
               clicks.clear();
               clicks.addAll(var2);
               openedAt = clickedAt = var1.field_6012;
               settle = 1;
               sourceSlot = -1;
               screen = new class_490(var1);
               var0.method_1577().method_4912();
               var0.method_1507(screen);
               return true;
            }
         }
      } else {
         return false;
      }
   }

   static void tick(class_310 var0, class_746 var1) {
      if (screen != null) {
         if (var0.field_1755 != screen || owner != var1 || var1.field_7512 != var1.field_7498 || var1.field_6012 - openedAt > 48 + clicks.size() * 4) {
            abort(var0);
         } else if (var1.field_6012 - clickedAt >= settle) {
            if (sourceSlot < 0
               || class_1799.method_7973(var1.field_7498.method_7611(sourceSlot).method_7677(), destinationItem)
                  && class_1799.method_7973(var1.method_31548().method_5438(destination), sourceItem)) {
               if (clicks.isEmpty()) {
                  abort(var0);
               } else if (B2.m21(var0, var1)) {
                  o.d var2 = clicks.get(0);
                  if (var2.expect != null && !var1.field_7498.method_7611(var2.slot).method_7677().method_31574(var2.expect)) {
                     abort(var0);
                  } else {
                     if (var2.type == class_1713.field_7791) {
                        sourceSlot = var2.slot;
                        destination = var2.button;
                        sourceItem = var1.field_7498.method_7611(sourceSlot).method_7677().method_7972();
                        destinationItem = var1.method_31548().method_5438(destination).method_7972();
                        settle = Math.clamp((long)(1 + d3.latency(var0, var1) / 50), 2, 10);
                     }

                     var0.field_1761.method_2906(var1.field_7498.field_7763, var2.slot, var2.button, var2.type, var1);
                     B2.m22(var1);
                     clickedAt = var1.field_6012;
                     clicks.remove(0);
                  }
               }
            } else {
               restUntil = var1.field_6012 + settle * 2;
               abort(var0);
            }
         }
      }
   }

   static void abort(class_310 var0) {
      class_490 var1 = screen;
      screen = null;
      sourceSlot = -1;
      sourceItem = destinationItem = class_1799.field_8037;
      endedAt = owner == null ? 0 : owner.field_6012;
      clicks.clear();
      if (var1 != null && var0.field_1755 == var1 && var0.field_1724 != null && var0.field_1724.field_7512 == var0.field_1724.field_7498) {
         var0.field_1724.method_7346();
      }

      i.giveBack(var0);
   }

   private record d(int slot, int button, class_1713 type, class_1792 expect) {
   }
}
