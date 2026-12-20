package dev.uwuclient.ol;

import it.unimi.dsi.fastutil.objects.Reference2ByteOpenHashMap;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2682;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2841;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;

final class q {
   private static final byte ROCK = 0;
   private static final byte OPEN = 1;
   private static final byte WATER = 2;
   private static final byte LAVA = 3;
   private static final byte SHAFT = 4;
   private static final byte HALL = 8;

   private q() {
   }

   static q.i take(class_2818 var0) {
      class_2841[] var1 = new class_2841[8];
      class_2826[] var2 = var0.method_12006();

      for (int var3 = 0; var3 < var1.length && var3 < var2.length; var3++) {
         var1[var3] = var2[var3].method_12265().method_39957();
      }

      short[] var5 = new short[256];

      for (int var4 = 0; var4 < 256; var4++) {
         var5[var4] = (short)var0.method_12005(class_2903.field_13202, var4 & 15, var4 >> 4);
      }

      return new q.i(var0.method_12004().field_9181, var0.method_12004().field_9180, var0.method_31607(), var1, var5);
   }

   private static boolean blank(class_2841<class_2680> var0) {
      return var0 == null || !var0.method_19526(var0x -> !var0x.method_26215());
   }

   static int blank(class_2818 var0) {
      class_2826[] var1 = var0.method_12006();
      int var2 = 0;

      for (int var3 = 0; var3 < 8; var3++) {
         if (var3 >= var1.length || blank(var1[var3].method_12265())) {
            var2 |= 1 << var3;
         }
      }

      return var2;
   }

   static byte kindOf(class_2680 var0) {
      if (var0.method_26215()) {
         return (byte)(var0.method_27852(class_2246.field_10543) ? 9 : 1);
      } else {
         int var1;
         if (!var0.method_26227().method_15767(class_3486.field_15518) && !var0.method_27852(class_2246.field_10164)) {
            boolean var2;
            try {
               var2 = var0.method_26220(class_2682.field_12294, class_2338.field_10980).method_1110();
            } catch (RuntimeException var4) {
               var2 = false;
            }

            var1 = !var2 ? 0 : (var0.method_26227().method_15769() ? 1 : 2);
         } else {
            var1 = 3;
         }

         String var5 = class_7923.field_41175.method_10221(var0.method_26204()).method_12832();
         if (var5.equals("cobweb")) {
            var1 = (byte)(var1 | 12);
         } else if (var5.equals("rail")
            || var5.equals("oak_fence")
            || var5.equals("dark_oak_fence")
            || var5.endsWith("chain")
            || var5.equals("oak_planks")
            || var5.equals("dark_oak_planks")
            || var5.equals("oak_log")
            || var5.equals("dark_oak_log")) {
            var1 = (byte)(var1 | 4);
         } else if (hall(var5)) {
            var1 = (byte)(var1 | 8);
         }

         return (byte)var1;
      }
   }

   private static boolean hall(String var0) {
      return var0.startsWith("sculk")
         || var0.contains("stone_brick")
         || var0.equals("iron_bars")
         || var0.equals("spawner")
         || var0.equals("mossy_cobblestone")
         || var0.contains("tuff_brick")
         || var0.startsWith("polished_tuff")
         || var0.startsWith("chiseled_tuff")
         || var0.startsWith("waxed_")
         || var0.equals("trial_spawner")
         || var0.equals("vault")
         || var0.contains("deepslate_tile")
         || var0.contains("deepslate_brick")
         || var0.startsWith("polished_deepslate")
         || var0.equals("reinforced_deepslate")
         || var0.contains("amethyst")
         || var0.equals("calcite")
         || var0.equals("smooth_basalt");
   }

   static int surface(class_2818 var0, int var1, int var2) {
      int var3 = var0.method_12005(class_2903.field_13202, var1, var2);
      class_2339 var4 = new class_2339();

      for (int var5 = 0; var5 < 80 && var3 > var0.method_31607(); var3--) {
         class_2680 var6 = var0.method_8320(var4.method_10103((var0.method_12004().field_9181 << 4) + var1, var3, (var0.method_12004().field_9180 << 4) + var2));
         if (!var6.method_26215()
            && var6.method_26227().method_15769()
            && !var6.method_26164(class_3481.field_15503)
            && !var6.method_26164(class_3481.field_15475)
            && !var6.method_27852(class_2246.field_10477)
            && !var6.method_27852(class_2246.field_10295)
            && !var6.method_26164(class_3481.field_44471)
            && !var6.method_26164(class_3481.field_20339)
            && !var6.method_26164(class_3481.field_15462)) {
            return !var6.method_26164(class_3481.field_25806)
                  && !var6.method_26164(class_3481.field_29822)
                  && !var6.method_26164(class_3481.field_15466)
                  && !var6.method_26164(class_3481.field_36265)
                  && !var6.method_27852(class_2246.field_10255)
                  && !var6.method_27852(class_2246.field_9979)
                  && !var6.method_27852(class_2246.field_10344)
                  && !var6.method_27852(class_2246.field_10491)
                  && !var6.method_27852(class_2246.field_27114)
                  && !var6.method_27852(class_2246.field_10460)
                  && !var6.method_27852(class_2246.field_10225)
               ? Integer.MIN_VALUE
               : var3 + 1;
         }

         var5++;
      }

      return Integer.MIN_VALUE;
   }

   static final class c {
      private final Reference2ByteOpenHashMap<class_2680> kinds = new Reference2ByteOpenHashMap();

      c() {
         this.kinds.defaultReturnValue((byte)-1);
      }

      k read(q.i var1, k var2) {
         k var3 = new k(var1.cx, var1.cz, var1.base, true);

         for (int var4 = 0; var4 < 256; var4++) {
            var3.cover[var4] = (byte)Math.clamp((long)(var1.surface[var4] - var1.base - 4), 0, 127);
         }

         for (int var6 = 0; var6 < 8; var6++) {
            class_2841 var5 = var1.sections[var6];
            if (q.blank(var5)) {
               this.nothing(var3, var2, var6);
            } else {
               this.section(var3, var5, var6 << 4);
            }
         }

         return var3;
      }

      private void nothing(k var1, k var2, int var3) {
         int var4 = var3 >> 2;
         long var5 = 65535L << ((var3 & 3) << 4);
         if (var2 != null && (var2.hidden >> var3 & 1) == 0) {
            for (int var8 = var4; var8 < 512; var8 += 2) {
               var1.air[var8] = var1.air[var8] | var2.air[var8] & var5;
               var1.water[var8] = var1.water[var8] | var2.water[var8] & var5;
               var1.lava[var8] = var1.lava[var8] | var2.lava[var8] & var5;
               var1.shaft[var8] = var1.shaft[var8] | var2.shaft[var8] & var5;
               var1.hall[var8] = var1.hall[var8] | var2.hall[var8] & var5;
            }
         } else {
            var1.hidden |= 1 << var3;

            for (int var7 = var4; var7 < 512; var7 += 2) {
               var1.air[var7] = var1.air[var7] | var5;
            }
         }
      }

      private void section(k var1, class_2841<class_2680> var2, int var3) {
         int var4 = var3 >> 6;
         class_2680 var5 = null;
         int var6 = 0;

         for (int var7 = 0; var7 < 16; var7++) {
            long var8 = 1L << var3 + var7;

            for (int var10 = 0; var10 < 16; var10++) {
               for (int var11 = 0; var11 < 16; var11++) {
                  class_2680 var12 = (class_2680)var2.method_12321(var11, var7, var10);
                  if (var12 != var5) {
                     var5 = var12;
                     var6 = this.kind(var12);
                  }

                  if (var6 != 0) {
                     int var13 = ((var10 << 4 | var11) << 1) + var4;
                     switch (var6 & 3) {
                        case 1:
                           var1.air[var13] = var1.air[var13] | var8;
                           break;
                        case 2:
                           var1.water[var13] = var1.water[var13] | var8;
                           break;
                        case 3:
                           var1.lava[var13] = var1.lava[var13] | var8;
                     }

                     if ((var6 & 4) != 0) {
                        var1.shaft[var13] = var1.shaft[var13] | var8;
                     }

                     if ((var6 & 8) != 0) {
                        var1.hall[var13] = var1.hall[var13] | var8;
                     }
                  }
               }
            }
         }
      }

      private byte kind(class_2680 var1) {
         byte var2 = this.kinds.getByte(var1);
         if (var2 < 0) {
            var2 = q.kindOf(var1);
            this.kinds.put(var1, var2);
         }

         return var2;
      }
   }

   record i(int cx, int cz, int base, class_2841<class_2680>[] sections, short[] surface) {
   }
}
