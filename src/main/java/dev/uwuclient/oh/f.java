package dev.uwuclient.oh;

import java.io.InputStream;
import java.util.Arrays;
import net.minecraft.class_1011;
import net.minecraft.class_2960;
import net.minecraft.class_310;

final class f {
   static final int CELL = 12;
   static final int THICKNESS = 4;
   static final int REACH = 26;
   static final float SPEED = 0.6F;
   private final boolean[] cells = new boolean[65536];
   private boolean loaded;
   private int builtFrom = Integer.MIN_VALUE;

   void load() {
      this.loaded = false;
      this.builtFrom = Integer.MIN_VALUE;
      class_310 var1 = class_310.method_1551();

      try (InputStream var2 = var1.method_1478().open(class_2960.method_60656("textures/environment/clouds.png"))) {
         class_1011 var3 = class_1011.method_4309(var2);

         try {
            int var4 = var3.method_4307();
            int var5 = var3.method_4323();

            for (int var6 = 0; var6 < 256; var6++) {
               for (int var7 = 0; var7 < 256; var7++) {
                  int var8 = var3.method_61940(var7 * var4 / 256, var6 * var5 / 256);
                  this.cells[var7 + var6 * 256] = var8 >>> 24 > 127;
               }
            }

            this.loaded = true;
         } catch (Throwable var11) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (var3 != null) {
            var3.close();
         }
      } catch (Exception var13) {
         Arrays.fill(this.cells, false);
      }
   }

   private boolean cloud(int var1, int var2) {
      return this.cells[Math.floorMod(var1, 256) + Math.floorMod(var2, 256) * 256];
   }

   static int windowFor(float var0) {
      return (int)Math.floor(var0 / 12.0F) - 26;
   }

   boolean needsBuild(float var1) {
      return this.loaded && windowFor(var1) != this.builtFrom;
   }

   i build(float var1, float var2) {
      if (!this.loaded) {
         return null;
      } else {
         int var3 = windowFor(var1);
         this.builtFrom = var3;
         i var4 = new i(1500);

         for (int var5 = -26; var5 <= 26; var5++) {
            for (int var6 = var3; var6 <= var3 + 52; var6++) {
               if (this.cloud(var6, var5)) {
                  byte var7 = 3;
                  if (!this.cloud(var6, var5 - 1)) {
                     var7 |= 4;
                  }

                  if (!this.cloud(var6, var5 + 1)) {
                     var7 |= 8;
                  }

                  if (!this.cloud(var6 - 1, var5)) {
                     var7 |= 16;
                  }

                  if (!this.cloud(var6 + 1, var5)) {
                     var7 |= 32;
                  }

                  float var8 = var6 * 12;
                  float var9 = var5 * 12;
                  var4.box(var8, var2, var9, var8 + 12.0F, var2 + 4.0F, var9 + 12.0F, var7, 247);
               }
            }
         }

         return var4;
      }
   }
}
