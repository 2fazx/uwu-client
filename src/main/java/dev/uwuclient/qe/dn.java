package dev.uwuclient.qe;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.regex.Pattern;

final class dn {
   private static final Pattern CONFIRM_TITLE = Pattern.compile("confirm|are you sure|purchase|buy item|buy this");
   private static final Pattern YES = Pattern.compile(
      "^(confirm|yes|buy|purchase|accept|click to (confirm|buy|purchase))\\b|confirm (purchase|buy)|click to confirm"
   );
   private static final Pattern NO = Pattern.compile(
      "cancel|deny|decline|close|back|return|^no$|exit|sell|your items|your listings|claim|collect|filter|sort|search|refresh|balance|stats|help|info"
   );
   private static final Pattern NEXT = Pattern.compile("next|→|»|page forward|forward");
   private final Set<String> tried = new HashSet<>();
   private int opened;
   private static final int MOST_OPENED = 14;

   static boolean asks(List<dn.i> var0) {
      return var0.stream().anyMatch(var0x -> green(var0x) && YES.matcher(var0x.name()).find());
   }

   private static boolean green(dn.i var0) {
      return var0.item().startsWith("lime_") || var0.item().startsWith("green_") || var0.item().equals("emerald_block");
   }

   void forget() {
      this.tried.clear();
      this.opened = 0;
   }

   dn.e choose(String var1, List<dn.i> var2, List<String> var3, int var4, double var5, Predicate<dn.i> var7) {
      if (CONFIRM_TITLE.matcher(var1).find()) {
         dn.i var8 = null;

         for (dn.i var10 : var2) {
            if (!NO.matcher(var10.name()).find() && (YES.matcher(var10.name()).find() || green(var10) && var8 == null)) {
               var8 = var10;
               if (YES.matcher(var10.name()).find()) {
                  break;
               }
            }
         }

         if (var8 != null) {
            double var18 = -1.0;
            int var21 = 1;

            for (dn.i var25 : var2) {
               if (var25.price() >= 0.0) {
                  var18 = Math.max(var18, var25.price());
               }

               if (var25.wanted()) {
                  var21 = var25.count();
               }
            }

            if (var18 >= 0.0 && var18 / Math.max(1, var21) * var4 > var5) {
               return new dn.e(dn.b.TOO_DEAR, -1, var18, var21, "confirm asks " + ds.money(var18));
            }

            return new dn.e(dn.b.CONFIRM, var8.slot(), var18, var21, var8.name());
         }
      }

      dn.i var16 = null;
      double var17 = Double.MAX_VALUE;

      for (dn.i var12 : var2) {
         if (var12.wanted() && var12.price() >= 0.0 && var7.test(var12)) {
            double var13 = var12.price() / Math.max(1, var12.count());
            if (var13 < var17) {
               var17 = var13;
               var16 = var12;
            }
         }
      }

      if (var16 != null) {
         double var20 = var17 * var4;
         return var20 <= var5
            ? new dn.e(dn.b.BUY, var16.slot(), var16.price(), var16.count(), var16.name())
            : new dn.e(dn.b.TOO_DEAR, var16.slot(), var16.price(), var16.count(), ds.money(var20) + " for " + var4);
      } else if (this.opened >= 14) {
         return new dn.e(dn.b.NOTHING, -1, -1.0, 0, "looked everywhere");
      } else {
         dn.i var19 = null;
         byte var22 = 0;

         for (dn.i var14 : var2) {
            if ((!var14.item().endsWith("glass_pane") || !var14.name().isBlank())
               && !var14.item().equals("barrier")
               && !NO.matcher(var14.name()).find()
               && !(var14.price() >= 0.0)
               && !this.tried.contains(var1 + "|" + var14.item() + "|" + var14.name())) {
               byte var15 = 1;
               if (var14.wanted()) {
                  var15 = 5;
               } else if (var3.stream().anyMatch(var14.name()::contains)) {
                  var15 = 4;
               } else if (NEXT.matcher(var14.name()).find()) {
                  var15 = 3;
               } else if (var3.stream().anyMatch(var1x -> var14.lines().stream().anyMatch(var1xx -> var1xx.contains(var1x)))) {
                  var15 = 2;
               } else if (var14.item().endsWith("glass_pane")) {
                  continue;
               }

               if (var15 > var22) {
                  var22 = var15;
                  var19 = var14;
               }
            }
         }

         if (var19 == null) {
            return new dn.e(dn.b.NOTHING, -1, -1.0, 0, "nothing to look into");
         } else {
            this.tried.add(var1 + "|" + var19.item() + "|" + var19.name());
            this.opened++;
            return new dn.e(dn.b.OPEN, var19.slot(), -1.0, 0, var19.name());
         }
      }
   }

   static enum b {
      BUY,
      CONFIRM,
      OPEN,
      TOO_DEAR,
      NOTHING;
   }

   record e(dn.b act, int slot, double price, int count, String why) {
   }

   record i(int slot, String item, int count, String name, List<String> lines, boolean wanted) {
      double price() {
         double var1 = ds.price(this.lines);
         return var1 >= 0.0 ? var1 : ds.price(List.of(this.name));
      }
   }
}
