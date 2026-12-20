package dev.uwuclient.c;

import dev.uwuclient.loader.api.winter.B0;

public final class n {
   public static final String BY_TYPE = "By type";
   private static final float MIN_LIGHTNESS = 0.5F;

   private n() {
   }

   public static String[] modes() {
      String[] var0 = dev.uwuclient.et.s.names();
      String[] var1 = new String[var0.length + 1];
      var1[0] = "By type";
      System.arraycopy(var0, 0, var1, 1, var0.length);
      return var1;
   }

   public static int of(dev.uwuclient.eb.k.y var0, dev.uwuclient.eb.k.w var1, int var2, int var3) {
      if (var0.is("By type")) {
         return readable(var2);
      } else {
         dev.uwuclient.et.s var4 = dev.uwuclient.et.s.resolve(var0.get(), var1.argb());
         return 0xFF000000 | along(var4, fraction(var3 * 0.381966F));
      }
   }

   public static int readable(int var0) {
      int var1 = 0xFF000000 | var0;
      if (B0.m100(var1) >= 0.5F) {
         return var1;
      } else {
         int var2 = B0.m101(var1, B0.m32(-592897));
         return B0.m100(var2) >= 0.5F ? var2 : dev.uwuclient.er.v.lerp(var2, B0.m32(-1449217), 0.35F);
      }
   }

   static int along(dev.uwuclient.et.s var0, float var1) {
      return var1 < 0.5F
         ? dev.uwuclient.er.v.lerp(0xFF000000 | var0.first, 0xFF000000 | var0.second, var1 * 2.0F) & 16777215
         : dev.uwuclient.er.v.lerp(0xFF000000 | var0.second, 0xFF000000 | var0.accent, (var1 - 0.5F) * 2.0F) & 16777215;
   }

   private static float fraction(float var0) {
      return var0 - (float)Math.floor(var0);
   }
}
