package dev.uwuclient.et;

import dev.uwuclient.e7.m.q;
import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import java.util.Map;

public final class s {
   public static final String ACCENT = "Accent";
   public static final Map<String, String> RENAMED = Map.of("Lilac", "Accent");
   static final s LILAC = new s("Accent", 13481727, 11306751, 15442687);
   static final s UWUCLIENT = new s("uwu client", 9854207, 12607999, 16740054);
   static final s DREAM = new s("Dream", 16758499, 12890367, 10404095);
   public static final String CUSTOM = "Custom";
   static final List<s> ALL = List.of(LILAC, UWUCLIENT, DREAM);
   private static int tintedFor = Integer.MIN_VALUE;
   private static s lilacNow = LILAC;
   private static s uwuClientNow = UWUCLIENT;
   final String name;
   public final int first;
   public final int second;
   public final int accent;

   private s(String var1, int var2, int var3, int var4) {
      this.name = var1;
      this.first = var2;
      this.second = var3;
      this.accent = var4;
   }

   public static String[] names() {
      String[] var0 = new String[ALL.size() + 1];

      for (int var1 = 0; var1 < ALL.size(); var1++) {
         var0[var1] = ALL.get(var1).name;
      }

      var0[ALL.size()] = "Custom";
      return var0;
   }

   public static s resolve(String var0, int var1) {
      var0 = RENAMED.getOrDefault(var0, var0);
      if (!var0.equals(LILAC.name) && !var0.equals(UWUCLIENT.name)) {
         for (s var3 : ALL) {
            if (var3.name.equals(var0)) {
               return var3;
            }
         }

         return custom(var1);
      } else {
         if (tintedFor != B0.m42()) {
            tintedFor = B0.m42();
            lilacNow = tinted(LILAC);
            uwuClientNow = tinted(UWUCLIENT);
         }

         return var0.equals(LILAC.name) ? lilacNow : uwuClientNow;
      }
   }

   private static s tinted(s var0) {
      return new s(
         var0.name, B0.m32(0xFF000000 | var0.first) & 16777215, B0.m32(0xFF000000 | var0.second) & 16777215, B0.m32(0xFF000000 | var0.accent) & 16777215
      );
   }

   private static s custom(int var0) {
      float[] var1 = q.rgbToHsv(var0);
      int var2 = hsv(var1[0] - 0.035F, var1[1] * 0.72F, Math.min(1.0F, var1[2] * 1.08F));
      int var3 = hsv(var1[0] + 0.06F, var1[1] * 0.9F, var1[2]);
      return new s("Custom", var2, var0 & 16777215, var3);
   }

   private static int hsv(float var0, float var1, float var2) {
      return q.hsvToRgb(var0 - (float)Math.floor(var0), var1, var2) & 16777215;
   }
}
