package dev.uwuclient.oh;

import java.util.ArrayList;
import java.util.List;
import java.util.SplittableRandom;

final class v {
   static final int R = 64;
   static final int SIZE = 128;
   static final int SEA = 63;
   static final int BASE = 64;
   static final byte GRASS = 0;
   static final byte SAND = 1;
   static final byte GRAVEL = 2;
   static final byte CLAY = 3;
   static final byte STONE = 4;
   static final byte DIRT = 5;
   static final byte NONE = 0;
   static final byte SHORT_GRASS = 1;
   static final byte TALL_GRASS = 2;
   static final byte FERN = 3;
   static final byte POPPY = 4;
   static final byte DANDELION = 5;
   static final byte CORNFLOWER = 6;
   static final byte AZURE_BLUET = 7;
   static final byte OXEYE_DAISY = 8;
   static final byte ALLIUM = 9;
   static final byte BLUE_ORCHID = 10;
   static final byte LILAC = 11;
   static final byte ROSE_BUSH = 12;
   static final byte PEONY = 13;
   static final byte SUGAR_CANE = 14;
   static final byte LILY_PAD = 15;
   static final byte FIREFLY_BUSH = 16;
   static final byte BUSH = 17;
   final long seed;
   final w noise;
   final int[] height = new int[16384];
   final byte[] surface = new byte[16384];
   final byte[] plant = new byte[16384];
   final byte[] shore = new byte[16384];
   final List<int[]> treeSpots = new ArrayList<>();
   final float eyeX;
   final float eyeY;
   final float eyeZ;
   final float lakeX;
   final float lakeZ;
   static final float VIEW_PITCH = 9.0F;
   static final float VIEW_FOV = 64.0F;
   static final float VIEW_ASPECT = 1.7777778F;

   v(long var1) {
      this.seed = var1;
      this.noise = new w(var1);
      float var3 = w.unit(var1 * 7L + 1L) * (float) (Math.PI * 2);
      this.lakeX = (float)Math.cos(var3) * 21.0F;
      this.lakeZ = (float)Math.sin(var3) * 21.0F;
      this.shape();
      this.dress();
      this.spots();
      this.eyeX = 0.5F;
      this.eyeZ = 0.5F;
      this.eyeY = this.heightAt(0, 0) + 1 + 6.2F;
   }

   static int index(int var0, int var1) {
      return var0 + 64 + (var1 + 64) * 128;
   }

   static boolean inside(int var0, int var1) {
      return var0 >= -64 && var1 >= -64 && var0 < 64 && var1 < 64;
   }

   int heightAt(int var1, int var2) {
      return this.height[index(clamp(var1), clamp(var2))];
   }

   boolean water(int var1, int var2) {
      return inside(var1, var2) && this.height[index(var1, var2)] < 63;
   }

   boolean solid(int var1, int var2, int var3) {
      return var2 <= this.heightAt(var1, var3);
   }

   int plantHeight(int var1, int var2) {
      if (!inside(var1, var2)) {
         return 0;
      } else {
         return switch (this.plant[index(var1, var2)]) {
            case 0, 15 -> 0;
            default -> 1;
            case 2, 11, 12, 13 -> 2;
            case 14 -> this.caneHeight(var1, var2);
         };
      }
   }

   int caneHeight(int var1, int var2) {
      SplittableRandom var3 = new SplittableRandom(this.seed ^ var1 * 73428767L + var2 * 912931L);
      var3.nextFloat();
      var3.nextFloat();
      return 1 + var3.nextInt(3);
   }

   private static int clamp(int var0) {
      return Math.max(-64, Math.min(63, var0));
   }

   private void shape() {
      w var1 = this.noise;
      float var2 = 10.5F + w.unit(this.seed * 7L + 2L) * 3.5F;

      for (int var3 = -64; var3 < 64; var3++) {
         for (int var4 = -64; var4 < 64; var4++) {
            float var5 = (float)Math.sqrt(var4 * var4 + var3 * var3);
            float var6 = var1.fbm(var4 * 0.03F, var3 * 0.03F, 4) * 3.0F;
            float var7 = Math.max(0.0F, var1.fbm(var4 * 0.016F + 40.0F, var3 * 0.016F - 20.0F, 3) * 0.5F + 0.55F);
            float var8 = (float)Math.pow(var7, 1.6) * 21.0F * smooth(24.0F, 58.0F, var5);
            float var9 = 2.6F * (1.0F - smooth(3.0F, 15.0F, var5));
            float var10 = var4 - this.lakeX;
            float var11 = var3 - this.lakeZ;
            float var12 = 1.0F + 0.28F * var1.noise(var4 * 0.09F + 7.0F, var3 * 0.09F - 3.0F);
            float var13 = (float)Math.sqrt(var10 * var10 + var11 * var11) / (var2 * var12);
            float var14 = (1.0F - smooth(0.7F, 1.15F, var13)) * 7.5F;
            float var15 = 64.0F + var6 + var8 + var9 - var14;
            float var16 = var5 - 57.0F;
            if (var16 > 0.0F) {
               var15 = Math.max(var15, 64.0F + var16 * 0.6F);
            }

            this.height[index(var4, var3)] = Math.round(var15);
         }
      }
   }

   private void dress() {
      this.measureShores();
      w var1 = this.noise;

      for (int var2 = -64; var2 < 64; var2++) {
         for (int var3 = -64; var3 < 64; var3++) {
            int var4 = index(var3, var2);
            int var5 = this.height[var4];
            int var6 = Math.max(
               Math.max(Math.abs(var5 - this.heightAt(var3 + 1, var2)), Math.abs(var5 - this.heightAt(var3 - 1, var2))),
               Math.max(Math.abs(var5 - this.heightAt(var3, var2 + 1)), Math.abs(var5 - this.heightAt(var3, var2 - 1)))
            );
            int var7;
            if (var5 < 63) {
               float var8 = var1.noise(var3 * 0.2F + 50.0F, var2 * 0.2F);
               var7 = var5 >= 61 ? 1 : (var8 > 0.35F ? 3 : (var8 < -0.2F ? 2 : 1));
            } else if (var5 <= 64 && this.shore[var4] <= 2) {
               var7 = 1;
            } else if (var6 < 3 && (var5 < 80 || !(var1.noise(var3 * 0.15F, var2 * 0.15F + 90.0F) > -0.2F))) {
               var7 = 0;
            } else {
               var7 = 4;
            }

            this.surface[var4] = (byte)var7;
         }
      }

      for (int var9 = -64; var9 < 64; var9++) {
         for (int var10 = -64; var10 < 64; var10++) {
            this.plant[index(var10, var9)] = this.choosePlant(var10, var9);
         }
      }
   }

   private void measureShores() {
      int[] var1 = new int[16384];

      for (int var2 = -64; var2 < 64; var2++) {
         for (int var3 = -64; var3 < 64; var3++) {
            var1[index(var3, var2)] = this.height[index(var3, var2)] < 63 ? 0 : 99;
         }
      }

      for (int var5 = -64; var5 < 64; var5++) {
         for (int var8 = -64; var8 < 64; var8++) {
            int var4 = index(var8, var5);
            if (var8 > -64) {
               var1[var4] = Math.min(var1[var4], var1[var4 - 1] + 1);
            }

            if (var5 > -64) {
               var1[var4] = Math.min(var1[var4], var1[var4 - 128] + 1);
            }
         }
      }

      for (int var6 = 63; var6 >= -64; var6--) {
         for (int var9 = 63; var9 >= -64; var9--) {
            int var10 = index(var9, var6);
            if (var9 < 63) {
               var1[var10] = Math.min(var1[var10], var1[var10 + 1] + 1);
            }

            if (var6 < 63) {
               var1[var10] = Math.min(var1[var10], var1[var10 + 128] + 1);
            }
         }
      }

      for (int var7 = 0; var7 < var1.length; var7++) {
         this.shore[var7] = (byte)Math.min(12, var1[var7]);
      }
   }

   private byte choosePlant(int var1, int var2) {
      int var3 = index(var1, var2);
      int var4 = this.height[var3];
      float var5 = (float)Math.sqrt(var1 * var1 + var2 * var2);
      float var6 = w.hash(this.seed, var1, var4, var2, 1);
      if (var4 < 63) {
         return (byte)(63 - var4 >= 1 && var6 < 0.03F ? 15 : 0);
      } else if (var5 < 6.5F) {
         return (byte)(var5 > 3.5F && var6 < 0.22F ? 1 : 0);
      } else {
         byte var7 = this.surface[var3];
         if (var7 != 1) {
            if (var7 != 0) {
               return 0;
            } else if (this.shore[var3] <= 3 && var6 > 0.965F) {
               return 16;
            } else if (this.shore[var3] <= 2 && var6 > 0.93F) {
               return 10;
            } else {
               w var8 = this.noise;
               float var9 = var8.fbm(var1 * 0.07F + 300.0F, var2 * 0.07F - 120.0F, 2);
               if (var9 > 0.33F && var6 < 0.42F) {
                  float var10 = var8.noise(var1 * 0.035F - 77.0F, var2 * 0.035F + 51.0F) * 0.5F + 0.5F;
                  float var11 = w.hash(this.seed, var1, var4, var2, 2);
                  if (var11 < 0.06F) {
                     return (byte)(var10 < 0.33F ? 11 : (var10 < 0.66F ? 13 : 12));
                  } else {
                     byte[] var12 = var10 < 0.2F
                        ? new byte[]{4, 8}
                        : (var10 < 0.4F ? new byte[]{5, 7} : (var10 < 0.6F ? new byte[]{9, 6} : (var10 < 0.8F ? new byte[]{6, 8} : new byte[]{4, 5})));
                     return var12[var11 < 0.55F ? 0 : 1];
                  }
               } else if (var6 < 0.3F) {
                  return 1;
               } else if (var6 < 0.335F) {
                  return 2;
               } else if (var6 < 0.35F) {
                  return 17;
               } else {
                  return (byte)(var6 < 0.37F && var8.noise(var1 * 0.05F, var2 * 0.05F) > 0.1F ? 3 : 0);
               }
            }
         } else {
            return (byte)(this.shore[var3] == 1 && var6 < 0.2F ? 14 : 0);
         }
      }
   }

   private void spots() {
      ArrayList<int[]> var1 = new ArrayList();
      byte var2 = 5;

      for (byte var3 = -64; var3 < 64; var3 += var2) {
         for (byte var4 = -64; var4 < 64; var4 += var2) {
            int var5 = var4 + (int)(w.hash(this.seed, var4, 0, var3, 11) * var2);
            int var6 = var3 + (int)(w.hash(this.seed, var4, 0, var3, 12) * var2);
            if (inside(var5, var6)) {
               float var7 = (float)Math.sqrt(var5 * var5 + var6 * var6);
               int var8 = index(var5, var6);
               if (!(var7 < 7.5F) && !(var7 > 58.0F) && this.surface[var8] == 0 && this.shore[var8] >= 3) {
                  int var9 = this.height[var8];
                  int var10 = Math.max(
                     Math.max(Math.abs(var9 - this.heightAt(var5 + 1, var6)), Math.abs(var9 - this.heightAt(var5 - 1, var6))),
                     Math.max(Math.abs(var9 - this.heightAt(var5, var6 + 1)), Math.abs(var9 - this.heightAt(var5, var6 - 1)))
                  );
                  if (var10 <= 1) {
                     var1.add(new int[]{var5, var6});
                  }
               }
            }
         }
      }

      var1.sort((var0, var1x) -> Integer.compare(var0[0] * var0[0] + var0[1] * var0[1], var1x[0] * var1x[0] + var1x[1] * var1x[1]));

      for (int[] var12 : var1) {
         this.plant[index(var12[0], var12[1])] = 0;
         this.treeSpots.add(var12);
      }
   }

   float viewYaw() {
      return (float)Math.toDegrees(Math.atan2(this.lakeX, -this.lakeZ)) + 26.0F;
   }

   static float bearing(float var0, float var1, float var2) {
      float var3 = (float)Math.toDegrees(Math.atan2(var0, -var1)) - var2;
      var3 %= 360.0F;
      return var3 > 180.0F ? var3 - 360.0F : (var3 <= -180.0F ? var3 + 360.0F : var3);
   }

   int[] christmasSpot() {
      float var1 = this.viewYaw();
      int[] var2 = null;
      float var3 = Float.MAX_VALUE;

      for (int[] var5 : this.treeSpots) {
         float var6 = (float)Math.sqrt(var5[0] * var5[0] + var5[1] * var5[1]);
         if (!(var6 < 15.0F) && !(var6 > 28.0F)) {
            float var7 = bearing(var5[0], var5[1], var1);
            float var8 = (var7 - 28.0F) * (var7 - 28.0F) / 49.0F + (var6 - 19.0F) * (var6 - 19.0F) / 16.0F;
            if (var8 < var3) {
               var2 = var5;
               var3 = var8;
            }
         }
      }

      return var2;
   }

   float[] onScreen(float var1, float var2, float var3) {
      double var4 = Math.toRadians(this.viewYaw());
      double var6 = Math.toRadians(9.0);
      double var8 = var1 - this.eyeX;
      double var10 = var2 - this.eyeY;
      double var12 = var3 - this.eyeZ;
      double var14 = Math.cos(var4) * var8 + Math.sin(var4) * var12;
      double var16 = -Math.sin(var4) * var8 + Math.cos(var4) * var12;
      double var18 = Math.cos(var6) * var10 - Math.sin(var6) * var16;
      double var20 = Math.sin(var6) * var10 + Math.cos(var6) * var16;
      if (var20 > -0.5) {
         return null;
      } else {
         double var22 = Math.tan(Math.toRadians(32.0));
         return new float[]{(float)(var14 / (-var20 * var22 * 1.7777778F)), (float)(var18 / (-var20 * var22))};
      }
   }

   boolean inView(float var1, float var2, float var3) {
      float var4 = var1 - this.eyeX;
      float var5 = var2 - this.eyeY;
      float var6 = var3 - this.eyeZ;
      float var7 = (float)Math.sqrt(var4 * var4 + var5 * var5 + var6 * var6);

      for (float var8 = 0.5F; var8 < var7 - 0.9F; var8 += 0.25F) {
         float var9 = var8 / var7;
         float var10 = this.eyeX + var4 * var9;
         float var11 = this.eyeY + var5 * var9;
         float var12 = this.eyeZ + var6 * var9;
         if (var11 < this.heightAt((int)Math.floor(var10), (int)Math.floor(var12)) + 1) {
            return false;
         }
      }

      return true;
   }

   int[] snowmanSpot() {
      int[] var1 = this.christmasSpot();
      int[] var2 = null;
      float var3 = Float.MAX_VALUE;

      for (int var4 = -21; var4 <= 21; var4++) {
         for (int var5 = -21; var5 <= 21; var5++) {
            float var6 = (float)Math.sqrt(var5 * var5 + var4 * var4);
            if (!(var6 < 9.0F) && !(var6 > 20.5F) && (var1 == null || (var5 - var1[0]) * (var5 - var1[0]) + (var4 - var1[1]) * (var4 - var1[1]) >= 36)) {
               int var7 = index(var5, var4);
               int var8 = this.height[var7];
               if (this.surface[var7] == 0 && var8 > 63 && this.shore[var7] >= 3) {
                  int var9 = Math.max(
                     Math.max(Math.abs(var8 - this.heightAt(var5 + 1, var4)), Math.abs(var8 - this.heightAt(var5 - 1, var4))),
                     Math.max(Math.abs(var8 - this.heightAt(var5, var4 + 1)), Math.abs(var8 - this.heightAt(var5, var4 - 1)))
                  );
                  if (var9 <= 1) {
                     float var10 = var5 + 0.5F;
                     float var11 = var4 + 0.5F;
                     float var12 = var8 + 1;
                     float[] var13 = this.onScreen(var10, var12 + 2.2F, var11);
                     float[] var14 = this.onScreen(var10, var12, var11);
                     if (var13 != null && var14 != null && this.inView(var10, var12 + 0.35F, var11) && this.inView(var10, var12 + 1.9F, var11)) {
                        float var15 = (var13[0] + var14[0]) / 2.0F;
                        float var16 = (var13[1] + var14[1]) / 2.0F;
                        float var17 = var13[1] - var14[1];
                        float var18 = (var15 - 0.7F) * (var15 - 0.7F) * 20.0F
                           + (var16 + 0.5F) * (var16 + 0.5F) * 10.0F
                           + (var17 - 0.26F) * (var17 - 0.26F) * 40.0F
                           + var9 * 0.3F;
                        if (var15 < 0.56F) {
                           var18 += 4.0F;
                        }

                        if (var15 > 0.9F || var14[1] < -0.9F || var13[1] > 0.2F) {
                           var18 += 6.0F;
                        }

                        if (var18 < var3) {
                           var2 = new int[]{var5, var4};
                           var3 = var18;
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   static float smooth(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, (var2 - var0) / (var1 - var0)));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }
}