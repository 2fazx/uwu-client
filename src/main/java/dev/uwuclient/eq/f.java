package dev.uwuclient.eq;

import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_310;

final class f {
   private f() {
   }

   static boolean ready() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1761 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && !var0.field_1724.method_6113()
         && var0.method_1560() == var0.field_1724
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.method_1493()
         && (var0.field_1729.method_1613() || B2.m135())
         && !var0.field_1724.method_5765()
         && !B0.m41()
         && !var0.field_1724.method_6115()
         && !dev.uwuclient.o5.z.driving()
         && !t.driving()
         && !B0.m87()
         && !dev.uwuclient.of.t.controlling()
         && !B2.m33()
         && !B2.m34()
         && !B0.m40()
         && !B2.m35();
   }
}
