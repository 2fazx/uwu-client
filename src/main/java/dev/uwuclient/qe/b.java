package dev.uwuclient.qe;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2841;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class b implements q {
   private static final int SIZE = 128;
   private static final int MASK = 127;
   private final class_638 level;
   private final df eyes;
   private dev.uwuclient.ol.g seed;
   private j edge;
   private final byte[] memo = new byte[2097152];
   private final int[] stamp = new int[2097152];
   private final class_2339 pos = new class_2339();
   private int now = 1;
   private double ex;
   private double ey;
   private double ez;
   private class_2818 chunk;
   private int chunkX;
   private int chunkZ;
   private double sure;
   private boolean doubtful;
   private df.n known;
   private dev.uwuclient.ol.g.y made;
   private int knownX;
   private int knownZ;
   private int knownAt;
   private final Map<Long, Integer> stubborn = new HashMap<>();

   b(class_638 var1, df var2) {
      this.level = var1;
      this.eyes = var2;
   }

   void seed(dev.uwuclient.ol.g var1) {
      this.seed = var1;
   }

   void begin(class_243 var1, j var2) {
      this.now++;
      this.edge = var2;
      this.ex = var1.field_1352;
      this.ey = var1.field_1351;
      this.ez = var1.field_1350;
      this.sure = this.eyes.sure() * this.eyes.sure();
      this.doubtful = this.eyes.doubtful();
      this.chunk = null;
   }

   void avoid(int var1, int var2, int var3) {
      this.stubborn.values().removeIf(var1x -> var1x < this.now);
      this.stubborn.put(z.key(var1, var2, var3), this.now + 2400);
   }

   @Override
   public byte at(int var1, int var2, int var3) {
      int var4 = ((var2 & 127) * 128 + (var3 & 127)) * 128 + (var1 & 127);
      boolean var5 = Math.abs(var1 - this.ex) < 63.0 && Math.abs(var2 - this.ey) < 63.0 && Math.abs(var3 - this.ez) < 63.0;
      if (var5 && this.stamp[var4] == this.now) {
         return this.memo[var4];
      } else {
         byte var6 = this.read(var1, var2, var3);
         if (var5) {
            this.stamp[var4] = this.now;
            this.memo[var4] = var6;
         }

         return var6;
      }
   }

   String tell(class_2338 var1) {
      double var2 = Math.sqrt(var1.method_10268(this.ex, this.ey, this.ez));
      df.n var4 = this.eyes.chunks.get(df.key(var1.method_10263() >> 4, var1.method_10260() >> 4));
      return this.level.method_8320(var1)
         + " ("
         + Math.round(var2 * 10.0) / 10.0
         + " away of "
         + Math.round(Math.sqrt(this.sure) * 10.0) / 10.0
         + " sure, known "
         + (var4 == null ? "-" : var4.at(var1.method_10263(), var1.method_10264(), var1.method_10260()))
         + ", seed "
         + (this.seed == null ? "-" : this.seed.at(var1.method_10263(), var1.method_10264(), var1.method_10260()))
         + ")";
   }

   private byte read(int var1, int var2, int var3) {
      if (var2 < this.level.method_31607()) {
         return 6;
      } else if (this.edge != null && this.edge.shut(var1, var3)) {
         return 10;
      } else if (var2 > this.level.method_31600()) {
         return 0;
      } else if (!this.stubborn.isEmpty() && this.stubborn.getOrDefault(z.key(var1, var2, var3), 0) > this.now) {
         return 10;
      } else {
         int var4 = var1 >> 4;
         int var5 = var3 >> 4;
         class_2818 var6 = this.chunk;
         if (var6 == null || var4 != this.chunkX || var5 != this.chunkZ) {
            var6 = this.level.method_2935().method_12126(var4, var5, false);
            this.chunk = var6;
            this.chunkX = var4;
            this.chunkZ = var5;
         }

         byte var7 = var6 != null && !var6.method_12223() ? d_.of(var6.method_8320(this.pos.method_10103(var1, var2, var3))) : 0;
         if ((var7 == 0 || var7 == 1 && var2 < 0 && this.doubtful) && (var2 < 0 || var6 == null)) {
            double var8 = var1 + 0.5 - this.ex;
            double var10 = var2 + 0.5 - this.ey;
            double var12 = var3 + 0.5 - this.ez;
            if (var6 != null && !var6.method_12223() && var8 * var8 + var10 * var10 + var12 * var12 < this.sure) {
               return var7;
            } else {
               if (var4 != this.knownX || var5 != this.knownZ || this.knownAt != this.now) {
                  this.knownX = var4;
                  this.knownZ = var5;
                  this.knownAt = this.now;
                  this.known = this.eyes.chunks.get(df.key(var4, var5));
                  this.made = this.seed == null ? null : this.seed.chunk(var4, var5);
               }

               return remembered(this.known, this.made, var1, var2, var3);
            }
         } else {
            return var7;
         }
      }
   }

   private static byte remembered(df.n var0, dev.uwuclient.ol.g.y var1, int var2, int var3, int var4) {
      if (var0 != null && var3 < 0 && var3 >= -64) {
         byte var5 = var0.at(var2, var3, var4);
         if (var5 >= 0) {
            return var5;
         }
      }

      if (var3 <= -63) {
         return 6;
      } else {
         byte var6 = var1 == null ? 4 : var1.at(var2 & 15, var3, var4 & 15);
         return (byte)(var6 == 0 ? 0 : (var6 == 2 ? 8 : (var6 == 3 ? 9 : (var3 >= 100 ? 0 : 1))));
      }
   }

   q copy(int var1, int var2, int var3, int var4, int var5, int var6) {
      return new b.x(this, var1, var2, var3, var4, var5, var6);
   }

   @Override
   public String toString() {
      return "LiveSpace" + Arrays.hashCode(new double[]{this.ex, this.ey, this.ez});
   }

   private static final class x implements q {
      private final df eyes;
      private final dev.uwuclient.ol.g seed;
      private final j edge;
      private final int cx0;
      private final int cz0;
      private final int s0;
      private final int w;
      private final int d;
      private final int h;
      private final int bottom;
      private final class_2841<class_2680>[] sections;
      private final boolean[] loaded;
      private final byte[] kinds = d_.get().space;
      private final double ex;
      private final double ey;
      private final double ez;
      private final double sure;
      private final boolean doubtful;
      private final Set<Long> stubborn = new HashSet<>();
      private df.n known;
      private dev.uwuclient.ol.g.y made;
      private int knownX = Integer.MIN_VALUE;
      private int knownZ;

      x(b var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         this.eyes = var1.eyes;
         this.seed = var1.seed;
         this.edge = var1.edge;
         var1.stubborn.forEach((var2x, var3x) -> {
            if (var3x > var1.now) {
               this.stubborn.add(var2x);
            }
         });
         this.bottom = var1.level.method_31607();
         this.ex = var1.ex;
         this.ey = var1.ey;
         this.ez = var1.ez;
         this.sure = var1.eyes.sure() * var1.eyes.sure();
         this.doubtful = var1.eyes.doubtful();
         this.cx0 = var2 >> 4;
         this.cz0 = var4 >> 4;
         this.w = (var5 >> 4) - this.cx0 + 1;
         this.d = (var7 >> 4) - this.cz0 + 1;
         this.s0 = Math.max(var3, this.bottom) >> 4;
         this.h = (Math.min(var6, var1.level.method_31600()) >> 4) - this.s0 + 1;
         this.sections = new class_2841[this.w * this.d * this.h];
         this.loaded = new boolean[this.w * this.d];
         boolean var8 = var1.eyes.hidden();
         int var9 = (int)Math.floor(this.ex) >> 4;
         int var10 = (int)Math.floor(this.ez) >> 4;

         for (int var11 = 0; var11 < this.w; var11++) {
            for (int var12 = 0; var12 < this.d; var12++) {
               class_2818 var13 = var1.level.method_2935().method_12126(this.cx0 + var11, this.cz0 + var12, false);
               if (var13 != null && !var13.method_12223()) {
                  this.loaded[var12 * this.w + var11] = true;
                  boolean var14 = var8 && Math.max(Math.abs(this.cx0 + var11 - var9), Math.abs(this.cz0 + var12 - var10)) > 3;

                  for (int var15 = var14 ? Math.max(0, -this.s0) : 0; var15 < this.h; var15++) {
                     class_2826 var16 = var13.method_38259(var13.method_31603(this.s0 + var15));
                     if (!var16.method_38292()) {
                        this.sections[(var15 * this.d + var12) * this.w + var11] = var16.method_12265().method_39957();
                     }
                  }
               }
            }
         }
      }

      @Override
      public byte at(int var1, int var2, int var3) {
         if (var2 < this.bottom) {
            return 6;
         } else if ((this.edge == null || !this.edge.shut(var1, var3)) && (this.stubborn.isEmpty() || !this.stubborn.contains(z.key(var1, var2, var3)))) {
            int var4 = (var1 >> 4) - this.cx0;
            int var5 = (var3 >> 4) - this.cz0;
            int var6 = (var2 >> 4) - this.s0;
            boolean var7 = var4 >= 0 && var5 >= 0 && var4 < this.w && var5 < this.d && var6 >= 0 && var6 < this.h && this.loaded[var5 * this.w + var4];
            if (var7) {
               class_2841 var8 = this.sections[(var6 * this.d + var5) * this.w + var4];
               byte var9 = var8 == null ? 0 : this.kinds[class_2248.method_9507((class_2680)var8.method_12321(var1 & 15, var2 & 15, var3 & 15))];
               if (var9 != 0 && (var9 != 1 || !this.doubtful) || var2 >= 0) {
                  return var9;
               }

               double var10 = var1 + 0.5 - this.ex;
               double var12 = var2 + 0.5 - this.ey;
               double var14 = var3 + 0.5 - this.ez;
               if (var10 * var10 + var12 * var12 + var14 * var14 < this.sure) {
                  return var9;
               }
            }

            int var16 = var1 >> 4;
            int var17 = var3 >> 4;
            if (var16 != this.knownX || var17 != this.knownZ) {
               this.knownX = var16;
               this.knownZ = var17;
               this.known = this.eyes.chunks.get(df.key(var16, var17));
               this.made = this.seed == null ? null : this.seed.chunk(var16, var17);
            }

            return b.remembered(this.known, this.made, var1, var2, var3);
         } else {
            return 10;
         }
      }
   }
}
