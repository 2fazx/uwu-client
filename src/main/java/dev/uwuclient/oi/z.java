package dev.uwuclient.oi;

import dev.uwuclient.opt.EnumValues;

public enum z {
   ORBIT("Orbit", "Comets", "Three soft lights circle you, each trailing a fading tail."),
   FIREFLIES("Fireflies", "Motes", "Soft motes drift around you like fireflies on a summer night."),
   SPIRAL("Spiral", "Rising", "Threads of light spiral up around you and dissolve above your head."),
   CONSTELLATION("Constellation", "Stars", "A small constellation of stars turns slowly around you.");

   public final String displayName;
   public final String family;
   public final String description;

   private z(String var3, String var4, String var5) {
      this.displayName = var3;
      this.family = var4;
      this.description = var5;
   }

   public static String[] names() {
      z[] var0 = (z[])((z[])EnumValues.values(z.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].displayName;
      }

      return var1;
   }

   public static z of(String var0) {
      for (z var4 : (z[])((z[])EnumValues.values(z.class))) {
         if (var4.displayName.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      return ORBIT;
   }
}
