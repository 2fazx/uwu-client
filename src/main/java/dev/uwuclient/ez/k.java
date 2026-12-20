package dev.uwuclient.ez;

import java.util.List;

public final class k {
   public static final k AUTUMN = new k("Autumn", 14077904, 16771272, 16759928, 922140, 16756832);
   public static final k LILAC = new k("Lilac", 13221350, 16510719, 16756944, 1183522, 16754376);
   public static final k PEARL = new k("Pearl", 13884130, 16776696, 16769206, 856861, 16761466);
   public static final k ROSE = new k("Rose", 14468300, 16772582, 16755342, 1510936, 16752762);
   static final List<k> ALL = List.of(AUTUMN, LILAC, PEARL, ROSE);
   public final String name;
   public final int shade;
   public final int sun;
   public final int lowSun;
   public final int night;
   public final int lantern;

   private k(String var1, int var2, int var3, int var4, int var5, int var6) {
      this.name = var1;
      this.shade = var2;
      this.sun = var3;
      this.lowSun = var4;
      this.night = var5;
      this.lantern = var6;
   }

   public static String[] names() {
      return ALL.stream().map(var0 -> var0.name).toArray(String[]::new);
   }

   public static k byName(String var0) {
      for (k var2 : ALL) {
         if (var2.name.equals(var0)) {
            return var2;
         }
      }

      return AUTUMN;
   }

   public static float channel(int var0, int var1) {
      return (var0 >> 16 - 8 * var1 & 0xFF) / 255.0F;
   }
}
