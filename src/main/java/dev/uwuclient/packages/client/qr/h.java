package dev.uwuclient.packages.client.qr;

import net.minecraft.class_10185;
import net.minecraft.class_241;

public final class h {
   private h() {
   }

   public static class_10185 correct(class_10185 var0, float var1, float var2) {
      int var3 = impulse(var0.comp_3159(), var0.comp_3160());
      int var4 = impulse(var0.comp_3161(), var0.comp_3162());
      if ((var3 != 0 || var4 != 0) && Float.isFinite(var1) && Float.isFinite(var2)) {
         double var5 = ((double)var2 - var1) % 360.0;
         double var7 = Math.atan2(var4, var3) + Math.toRadians(var5);
         int var9 = Math.floorMod((int)Math.floor(var7 / (Math.PI / 4) + 0.5), 8);

         byte var10 = switch (var9) {
            case 0, 1, 7 -> 1;
            default -> 0;
            case 3, 4, 5 -> -1;
         };

         byte var11 = switch (var9) {
            case 1, 2, 3 -> 1;
            default -> 0;
            case 5, 6, 7 -> -1;
         };
         return var3 == var10 && var4 == var11
            ? var0
            : new class_10185(var10 > 0, var10 < 0, var11 > 0, var11 < 0, var0.comp_3163(), var0.comp_3164(), var0.comp_3165());
      } else {
         return var0;
      }
   }

   public static class_241 moveVector(class_10185 var0) {
      return new class_241(impulse(var0.comp_3161(), var0.comp_3162()), impulse(var0.comp_3159(), var0.comp_3160())).method_35581();
   }

   private static int impulse(boolean var0, boolean var1) {
      return (var0 ? 1 : 0) - (var1 ? 1 : 0);
   }

}
