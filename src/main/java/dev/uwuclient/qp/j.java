package dev.uwuclient.qp;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;
import net.minecraft.class_442;

public final class j {
   private static boolean shown;
   private static int inWorld;

   private j() {
   }

   public static void init() {
      B0.m452();
      ClientTickEvents.END_CLIENT_TICK.register(j::tick);
   }

   private static void tick(class_310 var0) {
      if (!shown && var0.method_53466() && var0.method_18506() == null) {
         boolean var1 = var0.field_1687 != null && var0.field_1724 != null && var0.field_1755 == null;
         inWorld = var1 ? inWorld + 1 : 0;
         if (var0.field_1755 instanceof class_442 || inWorld >= 50) {
            shown = true;
            if (!B0.m453() && !scripted()) {
               qo.LOGGER.info("First start of uwu client: showing the welcome");
               var0.method_1507(new k(var0.field_1755));
            }
         }
      }
   }

   private static boolean scripted() {
      if (qo.DEV && !Boolean.getBoolean("uwuclient.welcome")) {
         for (String var3 : new String[]{"uwuclient.script", "uwuclient.autoshot", "uwuclient.world", "uwuclient.menu", "uwuclient.showcase"}) {
            String var4 = System.getProperty(var3);
            if (var4 != null && !var4.isEmpty() && !var4.equals("false")) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static void markDone() {
      B0.m454(true);
   }

   public static void replay() {
      class_310 var0 = class_310.method_1551();
      var0.method_1507(new k(var0.field_1755));
   }

   public static void dev(class_310 var0, String var1) {
      String[] var2 = var1.split(";", 2);
      String var3 = var2[0];
      switch (var3) {
         case "open":
            var0.method_1507(new k(var0.field_1755));
            break;
         case "photo":
            var0.method_1507(k.photo(var0.field_1755));
            break;
         case "reset":
            B0.m454(false);
            break;
         default:
            if (var0.field_1755 instanceof k var5) {
               var5.devAction(var2[0], var2.length > 1 ? var2[1] : "");
            } else {
               qo.LOGGER.warn("welcome={} needs an open welcome", var1);
            }
      }
   }
}
