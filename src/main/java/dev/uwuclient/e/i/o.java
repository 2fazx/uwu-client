package dev.uwuclient.e.i;

import java.util.Locale;

final class o {
   private o() {
   }

   static int rank(String var0, boolean var1, boolean var2, boolean var3) {
      String var4 = var0.toLowerCase(Locale.ROOT);
      if (var4.contains("spotify")) {
         return var1 ? 4 : 1;
      } else if (!var1) {
         return 0;
      } else if (!var3) {
         return 2;
      } else {
         boolean var5 = var4.contains("chrome")
            || var4.contains("msedge")
            || var4.contains("firefox")
            || var4.contains("brave")
            || var4.contains("opera")
            || var4.contains("vivaldi");
         return var5 && var2 ? 2 : 0;
      }
   }
}
