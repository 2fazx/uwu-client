package dev.uwuclient.packages.client.ek;

import dev.uwuclient.er.w;
import dev.uwuclient.loader.vault.NativeModuleVault;
import net.minecraft.class_11719;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_11719.class_11721;

public final class j {
   public static final class_11719 FONT = new class_11721(
      class_2960.method_60655(
         NativeModuleVault.literal(j.class, "rW1W6bGNSvuXOnE9jePgldpwUZC3A6TfyT4qbPNr53rqcQ=="),
         NativeModuleVault.literal(j.class, "FYl5P3JBMQvXbit3yMGVtAeTNYMv9URYGIByvO4lrTtV")
      )
   );
   private static final class_2960 UNIFORM = class_2960.method_60656(NativeModuleVault.literal(j.class, "BxAdj9OwxYurQGBKf5X1gW2N3qhXaz7OjbtwqkawO/0tETk="));
   public static final int CAMERA = 128249;
   public static final int HAIR = 57345;
   public static final float CAMERA_ADVANCE = 8.0F;
   private static final int[][] CAMERA_RECTS = new int[][]{
      {4, 6, 4, 11}, {4, 12, 7, 11}, {11, 12, 4, 11}, {4, 13, 4, 4}, {12, 13, 3, 4}, {14, 14, 2, 2}, {14, 14, 5, 5}, {1, 1, 5, 10}, {1, 6, 6, 9}
   };

   private j() {
   }

   public static boolean drawn(class_2583 var0, int var1) {
      if (var1 != 128249) {
         return false;
      } else {
         class_11719 var2 = var0.method_27708();
         return var2.equals(class_11719.field_61972) || var2 instanceof class_11721 var3 && var3.comp_4590().equals(UNIFORM);
      }
   }

   public static void camera(w var0, float var1, float var2, float var3, int var4) {
      float var5 = 0.5F * var3;
      float var6 = var2 - 7.0F * var3;

      for (int[] var10 : CAMERA_RECTS) {
         var0.rect(var1 + (var10[0] - 1) * var5, var6 + var10[2] * var5, (var10[1] - var10[0] + 1) * var5, (var10[3] - var10[2] + 1) * var5, var4);
      }
   }

   public static void cameraShadow(w var0, float var1, float var2, float var3, int var4) {
      float var5 = 0.5F * var3;
      float var6 = var2 - 7.0F * var3;
      var0.shadow(var1, var6 + 4.0F * var5, 12.0F * var5, 8.0F * var5, var5, 3.0F * var5, var4);
   }

}
