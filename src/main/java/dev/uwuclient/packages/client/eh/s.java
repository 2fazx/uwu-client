package dev.uwuclient.packages.client.eh;

import java.util.List;

public final class s {
   private s() {
   }

   public static s.x transform(s.x var0, List<s.b> var1, s.j var2, boolean var3) {
      int var4 = Math.max(1, Math.min(4, 256 / var0.width));
      int var5 = var0.width * var4;
      int var6 = var0.height * var4;
      int[] var7 = new int[var5 * var6];

      for (int var8 = 0; var8 < var6; var8++) {
         for (int var9 = 0; var9 < var5; var9++) {
            int var10 = var0.pixels[var8 / var4 * var0.width + var9 / var4];
            var7[var8 * var5 + var9] = var3 ? var10 : mix(var10, -6161, var2.softness);
         }
      }

      s.x var11 = new s.x(var5, var6, var7);

      for (s.b var13 : var1) {
         paint(var11, var0, var13, var2);
      }

      return var11;
   }

   private static void paint(s.x var0, s.x var1, s.b var2, s.j var3) {
      int var4 = (int)Math.round(var2.u0 * var0.width);
      int var5 = (int)Math.round(var2.v0 * var0.height);
      int var6 = (int)Math.round(var2.u1 * var0.width);
      int var7 = (int)Math.round(var2.v1 * var0.height);
      if (var4 >= 0 && var5 >= 0 && var6 <= var0.width && var7 <= var0.height && var6 - var4 >= 2 && var7 - var5 >= 2) {
         boolean var8 = var2.kind == s.i.PLAYER;
         int var9 = skinTone(var1, var2);
         if (var8 && !var3.adapt) {
            var9 = -797507;
         }

         if (!var8) {
            var9 = mix(var9, -6161, var3.softness);
         }

         int var10 = var3.adapt ? eyeTone(var1, var2) : -4879397;
         int var11 = mix(var9, -3863, 0.45);

         for (int var12 = var5; var12 < var7; var12++) {
            for (int var13 = var4; var13 < var6; var13++) {
               double var14 = (var13 + 0.5 - var4) / (var6 - var4);
               double var16 = (var12 + 0.5 - var5) / (var7 - var5);
               int var18 = var12 * var0.width + var13;
               int var19 = var0.pixels[var18];
               if (var2.kind == s.i.HAT) {
                  if (var14 >= 0.125 && var14 < 0.875 && var16 >= 0.375 && var16 < 0.94) {
                     var0.pixels[var18] = 0;
                  }
               } else if (var19 >>> 24 >= 16) {
                  int var20 = var19;
                  if (var2.kind == s.i.EYE) {
                     var20 = eye(var14, var16, 0.5, 0.5, 0.42, 0.46, var9, var10, var11, var3.expression);
                  } else {
                     if (var2.kind != s.i.CHEEKS) {
                        boolean var21 = var8 ? var14 >= 0.125 && var14 < 0.875 && var16 >= 0.375 && var16 < 0.94 : var16 >= 0.18;
                        if (var21) {
                           var20 = mix(var9, var19, var8 ? 0.0 : 0.055);
                        }

                        var20 = eye(var14, var16, 0.29, var2.eyeHeight, 0.097, 0.135, var20, var10, var11, var3.expression);
                        var20 = eye(var14, var16, 0.71, var2.eyeHeight, 0.097, 0.135, var20, var10, var11, var3.expression);
                        if (ellipse(var14, var16, 0.5, 0.814, 0.038, 0.035)) {
                           var20 = -1535062;
                        }

                        if (smile(var14, var16, 0.461) || smile(var14, var16, 0.539)) {
                           var20 = -11191728;
                        }
                     }

                     if (var3.blush) {
                        double var24 = Math.max(cheek(var14, var16, 0.18), cheek(var14, var16, 0.82));
                        var20 = mix(var20, -28757, var24 * 0.8);
                        if (Math.abs(var16 - 0.71) < 0.013 && (Math.abs(var14 - 0.17) < 0.026 || Math.abs(var14 - 0.81) < 0.026)) {
                           var20 = mix(var20, -10270, 0.6);
                        }
                     }
                  }

                  var0.pixels[var18] = var19 & 0xFF000000 | var20 & 16777215;
               }
            }
         }
      }
   }

   private static int eye(double var0, double var2, double var4, double var6, double var8, double var10, int var12, int var13, int var14, String var15) {
      double var16 = (var0 - var4) / var8;
      double var18 = (var2 - var6) / var10;
      if (!var15.equals("Happy") && !var15.equals("Sleepy")) {
         if (var16 * var16 + var18 * var18 < 1.26) {
            var12 = var14;
         }

         if (var16 * var16 + var18 * var18 < 1.0) {
            var12 = -13622219;
         }

         if (var16 * var16 / 0.71 + (var18 - 0.38) * (var18 - 0.38) / 0.33 < 1.0) {
            var12 = mix(var13, -2246934, 0.32);
         }

         if ((var16 + 0.27) * (var16 + 0.27) + (var18 + 0.4) * (var18 + 0.4) < 0.14) {
            var12 = -1293;
         }

         if ((var16 - 0.33) * (var16 - 0.33) + (var18 - 0.4) * (var18 - 0.4) < 0.04) {
            var12 = -4360;
         }

         return var12;
      } else {
         double var20 = var15.equals("Happy") ? -0.22 + 0.67 * var16 * var16 : 0.24 - 0.37 * var16 * var16;
         if (Math.abs(var16) < 1.05 && Math.abs(var18 - var20) < 0.21) {
            return -13162178;
         } else {
            return Math.abs(var16) < 1.18 && Math.abs(var18 - var20) < 0.35 ? var14 : var12;
         }
      }
   }

   private static boolean smile(double var0, double var2, double var4) {
      double var6 = (var0 - var4) / 0.043;
      return Math.abs(var6) < 1.13 && Math.abs(var2 - (0.787 - 0.04 * var6 * var6)) < 0.015;
   }

   private static boolean ellipse(double var0, double var2, double var4, double var6, double var8, double var10) {
      return (var0 - var4) * (var0 - var4) / (var8 * var8) + (var2 - var6) * (var2 - var6) / (var10 * var10) < 1.0;
   }

   private static double cheek(double var0, double var2, double var4) {
      double var6 = (var0 - var4) * (var0 - var4) / 0.009 + (var2 - 0.715) * (var2 - 0.715) / 0.0025;
      return Math.max(0.0, 1.0 - var6);
   }

   static int skinTone(s.x var0, s.b var1) {
      int[] var2 = new int[64];
      int var3 = 0;

      for (int var4 = 3; var4 < 8; var4++) {
         for (int var5 = 0; var5 < 8; var5++) {
            if ((var4 >= 5 || var5 <= 0 || var5 >= 7) && (var4 < 5 || var5 < 3 || var5 > 4)) {
               int var6 = sample(var0, var1, (var5 + 0.5) / 8.0, (var4 + 0.5) / 8.0);
               if (var6 >>> 24 > 127) {
                  var2[var3++] = var6;
               }
            }
         }
      }

      if (var3 == 0) {
         return -931111;
      } else {
         int var15 = var2[0];
         int var16 = -1;

         for (int var17 = 0; var17 < var3; var17++) {
            int var7 = 0;

            for (int var8 = 0; var8 < var3; var8++) {
               if (distance(var2[var17], var2[var8]) < 2400) {
                  var7++;
               }
            }

            if (var7 > var16 || var7 == var16 && brightness(var2[var17]) > brightness(var15)) {
               var15 = var2[var17];
               var16 = var7;
            }
         }

         long var18 = 0L;
         long var19 = 0L;
         long var10 = 0L;
         long var12 = 0L;

         for (int var14 = 0; var14 < var3; var14++) {
            if (distance(var15, var2[var14]) < 2400) {
               var18 += var2[var14] >> 16 & 0xFF;
               var19 += var2[var14] >> 8 & 0xFF;
               var10 += var2[var14] & 0xFF;
               var12++;
            }
         }

         return 0xFF000000 | (int)(var18 / var12) << 16 | (int)(var19 / var12) << 8 | (int)(var10 / var12);
      }
   }

   private static int eyeTone(s.x var0, s.b var1) {
      int var2 = -5602609;
      int var3 = 25;

      for (int var4 = 3; var4 <= 4; var4++) {
         for (int var8 : new int[]{1, 2, 5, 6}) {
            int var9 = sample(var0, var1, (var8 + 0.5) / 8.0, (var4 + 0.5) / 8.0);
            int var10 = var9 >> 16 & 0xFF;
            int var11 = var9 >> 8 & 0xFF;
            int var12 = var9 & 0xFF;
            int var13 = Math.max(var10, Math.max(var11, var12)) - Math.min(var10, Math.min(var11, var12));
            if (var13 > var3 && Math.max(var11, var12) > var10 * 1.06 && brightness(var9) > 45) {
               var2 = var9;
               var3 = var13;
            }
         }
      }

      return var2;
   }

   private static int sample(s.x var0, s.b var1, double var2, double var4) {
      int var6 = Math.clamp((long)((int)((var1.u0 + (var1.u1 - var1.u0) * var2) * var0.width)), 0, var0.width - 1);
      int var7 = Math.clamp((long)((int)((var1.v0 + (var1.v1 - var1.v0) * var4) * var0.height)), 0, var0.height - 1);
      return var0.pixels[var7 * var0.width + var6];
   }

   private static int brightness(int var0) {
      return ((var0 >> 16 & 0xFF) * 3 + (var0 >> 8 & 0xFF) * 6 + (var0 & 0xFF)) / 10;
   }

   private static int distance(int var0, int var1) {
      int var2 = (var0 >> 16 & 0xFF) - (var1 >> 16 & 0xFF);
      int var3 = (var0 >> 8 & 0xFF) - (var1 >> 8 & 0xFF);
      int var4 = (var0 & 0xFF) - (var1 & 0xFF);
      return var2 * var2 + var3 * var3 + var4 * var4;
   }

   public static int mix(int var0, int var1, double var2) {
      var2 = Math.clamp(var2, 0.0, 1.0);
      int var4 = (int)Math.round((var0 >> 16 & 0xFF) * (1.0 - var2) + (var1 >> 16 & 0xFF) * var2);
      int var5 = (int)Math.round((var0 >> 8 & 0xFF) * (1.0 - var2) + (var1 >> 8 & 0xFF) * var2);
      int var6 = (int)Math.round((var0 & 0xFF) * (1.0 - var2) + (var1 & 0xFF) * var2);
      return var0 & 0xFF000000 | var4 << 16 | var5 << 8 | var6;
   }

public record b(double u0, double v0, double u1, double v1, s.i kind, double eyeHeight) {
      public b(double var1, double var3, double var5, double var7, s.i var9) {
         this(var1, var3, var5, var7, var9, 0.54);
      }

}

   public static enum i {
      PLAYER,
      HAT,
      MOB,
      CHEEKS,
      EYE;

}

   public record j(String expression, boolean blush, boolean adapt, double softness) {
}

   public record x(int width, int height, int[] pixels) {
}
}
