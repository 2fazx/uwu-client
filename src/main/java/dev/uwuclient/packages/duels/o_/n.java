package dev.uwuclient.packages.duels.o_;

import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.v;
import dev.uwuclient.o_.z;
import dev.uwuclient.qe.dh;
import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_465;

public final class n {
   private n() {
   }

   static List<z> all() {
      return List.of(y.BOT_SWORD, y.BOT_POT, y.BOT_CRYSTAL, y.BOT_SPEAR_MACE, y.MACE_BOT, y.UHC_BOT);
   }

   public static boolean anyEnabled() {
      for (z var1 : all()) {
         if (var1.enabled() && !var1.blank()) {
            return true;
         }
      }

      return false;
   }

   public static boolean behind(class_310 var0) {
      class_437 var1 = var0.field_1755;
      if (var1 != null && var0.field_1724 != null && var0.field_1687 != null && var0.field_1761 != null && var0.method_18506() == null && !var0.method_1493()) {
         if (var0.field_1724.method_73183() == var0.field_1687
            && var0.field_1724.method_5805()
            && !var0.field_1724.method_31481()
            && !var0.field_1724.method_7325()
            && var0.method_1560() == var0.field_1724) {
            if (var1 instanceof class_408 || !(var1 instanceof class_465) && var1.method_25421()) {
               if (dh.playsOn()) {
                  return true;
               } else {
                  for (z var3 : all()) {
                     if (var3.enabled() && !var3.blank() && var3.setting("behind_menus") instanceof v var4 && var4.enabled()) {
                        return true;
                     }
                  }

                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

}
