package dev.uwuclient.packages.client.y;

import dev.uwuclient.eb.y;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.packages.client.ew.b;
import dev.uwuclient.packages.client.qr.p;
import dev.uwuclient.packages.client.qs.xk;
import dev.uwuclient.y.o;
import net.minecraft.class_1747;
import net.minecraft.class_1771;
import net.minecraft.class_1779;
import net.minecraft.class_1799;
import net.minecraft.class_1823;
import net.minecraft.class_310;
import net.minecraft.class_4537;
import net.minecraft.class_239.class_240;

public final class n {
   private n() {
   }

   public static int delay(class_310 var0, int var1) {
      o var2 = y.FACE_USE;
      if (!var2.enabled()
         || var0.field_1724 == null
         || var0.field_1687 == null
         || var0.field_1761 == null
         || var0.field_1755 != null
         || var0.method_18506() != null
         || var0.method_1493()
         || !var0.field_1724.method_5805()
         || var0.field_1724.method_7325()
         || var0.field_1724.method_6115()
         || var0.field_1724.method_6113()
         || var0.field_1724.method_3144()
         || var0.field_1724.method_5765()
         || xk.mounted()
         || var0.method_1560() != var0.field_1724
         || !var0.field_1690.field_1904.method_1434()
         || var0.field_1761.method_2923()) {
         return var1;
      } else if ((!var0.method_1569() || !var0.field_1729.method_1613()) && !j.unattended()) {
         return var1;
      } else if (t.driving() || b.active() || dev.uwuclient.of.t.controlling() || B2.m33() || B2.m34() || p.active()) {
         return var1;
      } else if (var0.field_1765 != null && var0.field_1765.method_17783() != class_240.field_1331) {
         class_1799 var3 = var0.field_1724.method_6047();
         if (var3.method_7960() && var2.offhand.enabled()) {
            var3 = var0.field_1724.method_6079();
         }

         if (!allows(var3, var2)
            || !var3.method_45435(var0.field_1687.method_45162())
            || var3.method_7935(var0.field_1724) > 0
            || var0.field_1724.method_7357().method_7904(var3)) {
            return var1;
         } else {
            return var3.method_7909() instanceof class_1747 && var0.field_1765.method_17783() != class_240.field_1332
               ? var1
               : Math.min(var1, Math.max(1, var2.delay.intValue()));
         }
      } else {
         return var1;
      }
   }

   static boolean allows(class_1799 var0, o var1) {
      if (var0.method_7960()) {
         return false;
      } else if (var0.method_7909() instanceof class_1747) {
         return var1.blocks.enabled();
      } else if (var0.method_7909() instanceof class_1779) {
         return var1.experience.enabled();
      } else {
         return !(var0.method_7909() instanceof class_1823) && !(var0.method_7909() instanceof class_1771)
            ? var1.potions.enabled() && var0.method_7909() instanceof class_4537
            : var1.projectiles.enabled();
      }
   }

}
