package dev.uwuclient.x;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2682;

final class j {
   static final byte SOLID = 0;
   static final byte AIR = 1;
   static final byte WATER = 2;
   static final byte BUBBLE = 3;
   static final byte LADDER = 4;
   static final byte VINE = 5;
   static final byte SCAFFOLD = 6;
   static final byte OPEN = 7;
   static final byte LIGHT = 8;
   static final byte LAVA = 9;
   private static j instance;
   final byte[] kind;

   j(byte[] var1) {
      this.kind = var1;
   }

   static j get() {
      j var0 = instance;
      if (var0 == null) {
         var0 = instance = build();
      }

      return var0;
   }

   private static j build() {
      int var0 = class_2248.field_10651.method_10204();
      byte[] var1 = new byte[var0];

      for (int var2 = 0; var2 < var0; var2++) {
         class_2680 var3 = (class_2680)class_2248.field_10651.method_10200(var2);
         if (var3 != null) {
            var1[var2] = classify(var3);
         }
      }

      return new j(var1);
   }

   private static byte classify(class_2680 var0) {
      if (var0.method_26215()) {
         return 1;
      } else if (var0.method_27852(class_2246.field_10382)) {
         return 2;
      } else if (var0.method_27852(class_2246.field_10164)) {
         return 9;
      } else if (var0.method_27852(class_2246.field_10422)) {
         return 3;
      } else if (var0.method_27852(class_2246.field_9983)) {
         return 4;
      } else if (var0.method_27852(class_2246.field_10597)
         || var0.method_27852(class_2246.field_28675)
         || var0.method_27852(class_2246.field_28676)
         || var0.method_27852(class_2246.field_22123)
         || var0.method_27852(class_2246.field_22124)
         || var0.method_27852(class_2246.field_23078)
         || var0.method_27852(class_2246.field_23079)) {
         return 5;
      } else if (var0.method_27852(class_2246.field_16492)) {
         return 6;
      } else if (!var0.method_27852(class_2246.field_10336)
         && !var0.method_27852(class_2246.field_10099)
         && !var0.method_27852(class_2246.field_22092)
         && !var0.method_27852(class_2246.field_22093)
         && !var0.method_27852(class_2246.field_16541)
         && !var0.method_27852(class_2246.field_22110)
         && !var0.method_27852(class_2246.field_10523)
         && !var0.method_27852(class_2246.field_10301)) {
         try {
            if (var0.method_26220(class_2682.field_12294, class_2338.field_10980).method_1110()) {
               return 7;
            }
         } catch (RuntimeException var2) {
         }

         return 0;
      } else {
         return 8;
      }
   }

   byte kind(int var1) {
      return var1 >= 0 && var1 < this.kind.length ? this.kind[var1] : 0;
   }

   static boolean open(byte var0) {
      return var0 != 0 && var0 != 9;
   }

   static boolean climbable(byte var0) {
      return var0 == 4 || var0 == 6 || var0 == 3 || var0 == 5;
   }
}
