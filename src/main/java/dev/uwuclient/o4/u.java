package dev.uwuclient.o4;

import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_310;

final class u {
   private u() {
   }

   static Map<String, String> names(class_310 var0) {
      return y.byId("staff_list") instanceof dev.uwuclient.o.i.l var1 ? var1.config(var0).names() : B0.m107();
   }

   static String label(l.r var0, int var1, String var2, Map<String, String> var3) {
      String var4 = l.title(var1, var0);
      if (var0 == l.r.STAFF && var4.equals(var0.title)) {
         String var5 = (String)var3.get(var2.toLowerCase(Locale.ROOT));
         return var5 != null && !var5.isBlank() ? dev.uwuclient.ow.a.pretty(var5, dev.uwuclient.ow.a.WORDS) : var0.title;
      } else {
         return var4;
      }
   }
}
