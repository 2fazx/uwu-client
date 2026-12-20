package dev.uwuclient.i;

import java.util.Arrays;
import net.minecraft.class_2583;
import net.minecraft.class_5224;
import net.minecraft.class_5481;

public final class i {
   private final int[] begin;
   private final int[] end;
   private final int[] out;
   private final r[] paints;

   private i(int[] var1, int[] var2, int[] var3, r[] var4) {
      this.begin = var1;
      this.end = var2;
      this.out = var3;
      this.paints = var4;
   }

   public static i of(String var0, String var1) {
      w var2 = v.table();
      if (var2 == null) {
         return null;
      } else {
         String var3 = var1 == null ? var0 : var0 + var1;
         l var4 = l.acquire();

         Object var13;
         try {
            int var5 = 0;

            while (var5 < var3.length()) {
               int var6 = var3.codePointAt(var5);
               var4.add(var5, var6, null, null);
               var5 += Character.charCount(var6);
            }

            if (var4.run(var2)) {
               int[] var14 = new int[var3.length()];
               int[] var15 = new int[var3.length()];
               int var7 = 0;

               for (int var8 = 0; var8 < var4.length; var8++) {
                  int var9 = var4.indices[var8];
                  var14[var9] = var7;

                  while (var7 < var4.outLength && var4.outSrc[var7] == var8) {
                     var7++;
                  }

                  var15[var9] = var7;
               }

               return new i(var14, var15, Arrays.copyOf(var4.outCp, var4.outLength), Arrays.copyOf(var4.outPaint, var4.outLength));
            }

            var13 = null;
         } finally {
            var4.release();
         }

         return (i)var13;
      }
   }

   public class_5481 segment(class_5481 var1, int var2) {
      return new i.o(this, var1, var2);
   }

   public class_5481 segment(String var1, int var2) {
      return this.segment(class_5481.method_30747(var1, class_2583.field_24360), var2);
   }

   private record o(i mask, class_5481 formatted, int offset) implements class_5481, c.s {
      public boolean accept(class_5224 var1) {
         i var2 = this.mask;
         int[] var3 = new int[]{this.offset};
         int[] var4 = new int[]{0};
         return this.formatted.accept((var4x, var5, var6) -> {
            int var7 = var3[0];
            var3[0] += Character.charCount(var6);
            if (var7 >= 0 && var7 < var2.begin.length) {
               for (int var8 = var2.begin[var7]; var8 < var2.end[var7]; var8++) {
                  if (!var1.accept(var4[0]++, c.paint(var5, var2.paints[var8]), var2.out[var8])) {
                     return false;
                  }
               }

               return true;
            } else {
               return var1.accept((int)(var4[0]++), var5, var6);
            }
         });
      }
   }
}
