package dev.uwuclient.packages.client.qs;

import java.awt.image.BufferedImage;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_3620;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;

final class u {
   private static final int WIDTH = 160;
   private static final int HEIGHT = 112;
   private static final int QUERIES_PER_UPDATE = 1400;
   private static final int[] ORDER = order();
   private final Map<Long, u.r> tiles = new HashMap<>();
   private final class_2339 probe = new class_2339();
   private class_638 world;
   private int step = 2;
   private long pruneAt;
   private int samples;

   synchronized void zoom(boolean var1) {
      int var2 = var1 ? Math.max(1, this.step / 2) : Math.min(4, this.step * 2);
      if (var2 != this.step) {
         this.step = var2;
         this.tiles.clear();
      }
   }

   synchronized u.q update(class_638 var1, double var2, double var4, long var6) {
      if (this.world != var1) {
         this.world = var1;
         this.tiles.clear();
      }

      int var8 = Math.floorDiv((int)Math.floor(var2), this.step) * this.step;
      int var9 = Math.floorDiv((int)Math.floor(var4), this.step) * this.step;
      int var10 = var8 - 80 * this.step;
      int var11 = var9 - 56 * this.step;
      int var12 = 1400;

      for (int var16 : ORDER) {
         int var17 = var10 + var16 % 160 * this.step;
         int var18 = var11 + var16 / 160 * this.step;
         long var19 = class_2338.method_10064(var17, 0, var18);
         u.r var21 = this.tiles.get(var19);
         if (var21 == null || var6 - var21.checked >= (var21.loaded ? 8000000000L : 2000000000L)) {
            this.probe.method_10103(var17, 0, var18);
            if (!var1.method_22340(this.probe)) {
               this.tiles.put(var19, new u.r(0, 0, var6, false));
            } else {
               if (var12-- <= 0) {
                  break;
               }

               int var22 = var1.method_8624(class_2903.field_13202, var17, var18) - 1;
               this.probe.method_10103(var17, var22, var18);
               class_2680 var23 = var1.method_8320(this.probe);
               class_3620 var24 = var23.method_26205(var1, this.probe);

               for (int var25 = 0; var24 == class_3620.field_16008 && var25 < 12 && var22 > var1.method_31607(); var25++) {
                  this.probe.method_10103(var17, --var22, var18);
                  var23 = var1.method_8320(this.probe);
                  var24 = var23.method_26205(var1, this.probe);
               }

               this.tiles.put(var19, new u.r(var24.field_16011, var22, var6, true));
               this.samples++;
            }
         }
      }

      BufferedImage var26 = new BufferedImage(160, 112, 1);

      for (int var27 = 0; var27 < 112; var27++) {
         for (int var29 = 0; var29 < 160; var29++) {
            int var30 = var10 + var29 * this.step;
            int var31 = var11 + var27 * this.step;
            u.r var32 = this.tiles.get(class_2338.method_10064(var30, 0, var31));
            if (var32 != null && var32.loaded) {
               u.r var33 = this.tiles.get(class_2338.method_10064(var30, 0, var31 - this.step));
               float var20 = var33 != null && var33.loaded ? var32.height - var33.height : 0.0F;
               float var34 = Math.clamp(1.0F + var20 * 0.045F, 0.64F, 1.22F);
               int var35 = channel(var32.color >> 16 & 0xFF, var34);
               int var37 = channel(var32.color >> 8 & 0xFF, var34);
               int var38 = channel(var32.color & 0xFF, var34);
               var26.setRGB(var29, var27, var35 << 16 | var37 << 8 | var38);
            } else {
               var26.setRGB(var29, var27, (var29 + var27) / 6 % 2 == 0 ? 3951443 : 4346201);
            }
         }
      }

      if (var6 > this.pruneAt) {
         this.pruneAt = var6 + 3000000000L;
         int var28 = 160 * this.step;
         this.tiles.keySet().removeIf(var3 -> Math.abs(class_2338.method_10061(var3) - var8) > var28 || Math.abs(class_2338.method_10083(var3) - var9) > var28);
      }

      return new u.q(var26, (var2 - var8) / this.step + 0.5, (var4 - var9) / this.step + 0.5, this.step);
   }

   int cachedColumns() {
      return this.tiles.size();
   }

   int sampledColumns() {
      return this.samples;
   }

   synchronized void clear() {
      this.world = null;
      this.tiles.clear();
      this.samples = 0;
   }

   private static int channel(int var0, float var1) {
      return Math.clamp((long)Math.round(var0 * var1 * 0.9F + 19.0F), 0, 255);
   }

   private static int[] order() {
      Integer[] var0 = new Integer[17920];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = var1;
      }

      Arrays.sort(var0, Comparator.comparingInt(var0x -> {
         int var1x = var0x % 160 - 80;
         int var2 = var0x / 160 - 56;
         return var1x * var1x + var2 * var2;
      }));
      return Arrays.stream(var0).mapToInt(Integer::intValue).toArray();
   }

record q(BufferedImage image, double offsetX, double offsetZ, int step) {
}

   private record r(int color, int height, long checked, boolean loaded) {
}
}
