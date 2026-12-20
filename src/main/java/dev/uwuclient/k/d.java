package dev.uwuclient.k;

import net.minecraft.class_2246;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_4481;

public final class d {
   public static final int NEST_MIN = 2;
   public static final d.p NONE = new d.p(0, 0, 0.0F, 0, 0, 0);

   private d() {
   }

   public static d.p scan(class_2818 var0, int var1) {
      class_2826[] var2 = var0.method_12006();
      int var3 = var0.method_31607();
      int var4 = var0.method_12004().field_9181;
      int var5 = var0.method_12004().field_9180;
      int var6 = 0;
      int var7 = 0;
      float var8 = 1.0F;
      long var9 = 0L;
      long var11 = 0L;
      long var13 = 0L;

      for (int var15 = 0; var15 < var2.length; var15++) {
         class_2826 var16 = var2[var15];
         int var17 = var3 + (var15 << 4);
         if (var16 != null && !var16.method_38292() && var17 + 15 >= var1 && var16.method_19523(d::sign)) {
            for (int var18 = 0; var18 < 16; var18++) {
               if (var17 + var18 >= var1) {
                  for (int var19 = 0; var19 < 16; var19++) {
                     for (int var20 = 0; var20 < 16; var20++) {
                        class_2680 var21 = var16.method_12254(var20, var18, var19);
                        if (sign(var21)) {
                           var6++;
                           if (var21.method_27852(class_2246.field_20422)) {
                              var7++;
                           }

                           var8 *= 1.0F - weight(var21);
                           var9 += (var4 << 4) + var20;
                           var11 += var17 + var18;
                           var13 += (var5 << 4) + var19;
                        }
                     }
                  }
               }
            }
         }
      }

      return var6 == 0 ? NONE : new d.p(var6, var7, Math.min(0.7F, 1.0F - var8), (int)(var9 / var6), (int)(var11 / var6), (int)(var13 / var6));
   }

   static boolean sign(class_2680 var0) {
      return var0.method_27852(class_2246.field_20422)
         ? true
         : var0.method_27852(class_2246.field_20421) && (Integer)var0.method_11654(class_4481.field_20420) >= 2;
   }

   private static float weight(class_2680 var0) {
      return var0.method_27852(class_2246.field_20422) ? 0.55F : Math.min(0.6F, 0.3F + 0.06F * ((Integer)var0.method_11654(class_4481.field_20420)).intValue());
   }

   public record p(int count, int built, float strength, int x, int y, int z) {
      public boolean any() {
         return this.count > 0;
      }
   }
}
