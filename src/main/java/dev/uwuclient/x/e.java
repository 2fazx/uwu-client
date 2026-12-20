package dev.uwuclient.x;

import dev.uwuclient.qo;
import java.util.function.Predicate;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2540;
import net.minecraft.class_2596;
import net.minecraft.class_2604;
import net.minecraft.class_2620;
import net.minecraft.class_2622;
import net.minecraft.class_2623;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2664;
import net.minecraft.class_2673;
import net.minecraft.class_2675;
import net.minecraft.class_2767;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_8038;

public final class e {
   public static volatile boolean on = qo.DEV && Boolean.getBoolean("uwuclient.chunkfinder.mask");
   public static volatile boolean entities = qo.DEV && Boolean.getBoolean("uwuclient.chunkfinder.maskEntities");
   public static volatile boolean leakSounds;
   public static volatile Predicate<class_2338> shown;
   public static final int HIDE_Y = 0;

   private e() {
   }

   public static void write(class_2540 var0, class_2818 var1) {
      int var2 = class_2248.method_9507(class_2246.field_10124.method_9564());
      class_2826[] var3 = var1.method_12006();

      for (int var4 = 0; var4 < var3.length; var4++) {
         class_2826 var5 = var3[var4];
         int var6 = var1.method_31607() + var4 * 16;
         if (var6 + 16 <= 0) {
            var0.method_52998(0);
            var0.method_52997(0);
            var0.method_10804(var2);
            var5.method_38294().method_12325(var0);
         } else {
            var5.method_12257(var0);
         }
      }
   }

   private static boolean hidden(class_2338 var0) {
      Predicate var1 = shown;
      return var0.method_10264() < 0 && (var1 == null || !var1.test(var0));
   }

   public static boolean holds(class_2596<?> var0) {
      if (var0 instanceof class_2626 var14) {
         return hidden(var14.method_11309());
      } else if (var0 instanceof class_2637 var13) {
         boolean[] var15 = new boolean[]{false, false};
         var13.method_30621((var1x, var2) -> {
            var15[0] |= var1x.method_10264() < 0;
            var15[1] |= !hidden(var1x);
         });
         return var15[0] && !var15[1];
      } else if (var0 instanceof class_2622 var12) {
         return var12.method_11293().method_10264() < 0;
      } else if (var0 instanceof class_2623 var11) {
         return var11.method_11298().method_10264() < 0;
      } else if (var0 instanceof class_2673 var10) {
         return !var10.method_11533() && var10.method_11531().method_10264() < 0;
      } else if (var0 instanceof class_2620 var9) {
         return var9.method_11277().method_10264() < 0;
      } else if (var0 instanceof class_2767 var8) {
         return !leakSounds && var8.method_11889() < 0.0;
      } else if (var0 instanceof class_2675 var7) {
         return var7.method_11547() < 0.0;
      } else if (var0 instanceof class_2664 var6) {
         return var6.comp_2883().field_1351 < 0.0;
      } else if (entities && var0 instanceof class_2604 var5) {
         return var5.method_11174() < 0.0;
      } else {
         if (entities && var0 instanceof class_8038 var1) {
            for (class_2596<?> var3 : (Iterable<class_2596<?>>)var1.method_48324()) {
               if (var3 instanceof class_2604 var4 && var4.method_11174() < 0.0) {
                  return true;
               }
            }
         }

         return false;
      }
   }
}
