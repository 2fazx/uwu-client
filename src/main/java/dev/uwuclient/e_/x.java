package dev.uwuclient.e_;

import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import java.util.Arrays;

public final class x {
   public static final int SIZE = 512;
   public static final int REGION = 32;
   static final int REGIONS = 16;
   public static final int TICKS_PER_SECOND = 8;
   public static final int FOREVER = 65535;
   public static final int PERIOD = 65534;
   public static final float FEATHER = 4.0F;
   static final int MAX_REGIONS = 6000;
   private final Long2ObjectMap<byte[]> regions = new Long2ObjectOpenHashMap();
   private final LongLinkedOpenHashSet uploads = new LongLinkedOpenHashSet();
   private int windowX = Integer.MIN_VALUE;
   private int windowZ = Integer.MIN_VALUE;
   private final LongArrayList sweepOrder = new LongArrayList();
   private int sweepAt;
   private int fade = 1;

   public static int expiry(int var0) {
      return Math.floorMod(var0, 65534) + 1;
   }

   public static int remaining(int var0, int var1) {
      if (var0 == 0) {
         return Integer.MIN_VALUE;
      } else if (var0 == 65535) {
         return Integer.MAX_VALUE;
      } else {
         int var2 = Math.floorMod(var0 - 1 - var1, 65534);
         return var2 > 32767 ? var2 - 65534 : var2;
      }
   }

   public static int height(double var0) {
      return Math.clamp(Math.round((var0 + 64.0) / 1.5), 0, 255);
   }

   public static float heightOf(int var0) {
      return var0 * 1.5F - 64.0F;
   }

   public static float band(float var0) {
      return var0 > 0.0F ? 1.0F - smoothstep(9.0F, 18.0F, var0) : 1.0F - smoothstep(4.0F, 10.0F, -var0);
   }

   public static float time(int var0, int var1) {
      if (var0 == Integer.MIN_VALUE) {
         return 0.0F;
      } else {
         return var0 == Integer.MAX_VALUE ? 1.0F : Math.clamp((float)var0 / Math.max(var1, 1), 0.0F, 1.0F);
      }
   }

   static long key(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   static int keyX(long var0) {
      return (int)(var0 >> 32);
   }

   static int keyZ(long var0) {
      return (int)var0;
   }

   public void paint(double var1, double var3, double var5, float var7, int var8, int var9) {
      if (!(var7 <= 0.0F)) {
         int var10 = height(var3);
         float var11 = var7 + 2.0F;
         int var12 = (int)Math.floor(var1 - var11);
         int var13 = (int)Math.floor(var1 + var11);
         int var14 = (int)Math.floor(var5 - var11);
         int var15 = (int)Math.floor(var5 + var11);

         for (int var16 = var14; var16 <= var15; var16++) {
            for (int var17 = var12; var17 <= var13; var17++) {
               double var18 = var17 + 0.5 - var1;
               double var20 = var16 + 0.5 - var5;
               float var22 = (float)Math.sqrt(var18 * var18 + var20 * var20);
               float var23 = strength(var7, var22);
               if (!(var23 <= 0.0F)) {
                  float var24 = Math.min(var22 / var11, 1.0F);
                  int var25 = var9 <= 0 ? '\uffff' : expiry(var8 + Math.round(var9 * (1.0F - 0.4F * var24 * var24)));
                  this.column(var17, var16, Math.round(var23 * 255.0F), var25, var10, var8);
               }
            }
         }
      }
   }

   public static float strength(float var0, float var1) {
      return Math.clamp((var0 - var1) / 4.0F + 0.5F, 0.0F, 1.0F);
   }

   private void column(int var1, int var2, int var3, int var4, int var5, int var6) {
      byte[] var7 = this.region(var1 >> 5, var2 >> 5, true);
      int var8 = ((var2 & 31) << 5 | var1 & 31) << 2;
      int var9 = (var7[var8] & 255) << 8 | var7[var8 + 1] & 255;
      int var10 = remaining(var9, var6);
      if (var10 > 0) {
         int var11 = Math.round((var7[var8 + 3] & 255) * time(var10, this.fade));
         if (var11 > var3) {
            var3 = var11;
            var5 = var7[var8 + 2] & 255;
         }

         if (var9 == 65535 || remaining(var4, var6) < var10) {
            var4 = var9;
         }
      }

      var7[var8] = (byte)(var4 >> 8);
      var7[var8 + 1] = (byte)var4;
      var7[var8 + 2] = (byte)var5;
      var7[var8 + 3] = (byte)var3;
      this.changed(var1 >> 5, var2 >> 5);
   }

   public void setFade(int var1) {
      this.fade = Math.max(var1, 1);
   }

   public int fade() {
      return this.fade;
   }

   public float colour(int var1, int var2, double var3, int var5) {
      byte[] var6 = this.region(var1 >> 5, var2 >> 5, false);
      if (var6 == null) {
         return 0.0F;
      } else {
         int var7 = ((var2 & 31) << 5 | var1 & 31) << 2;
         int var8 = (var6[var7] & 255) << 8 | var6[var7 + 1] & 255;
         float var9 = (var6[var7 + 3] & 255) / 255.0F;
         return var9 * time(remaining(var8, var5), this.fade) * band((float)(var3 - heightOf(var6[var7 + 2] & 255)));
      }
   }

   private byte[] region(int var1, int var2, boolean var3) {
      long var4 = key(var1, var2);
      byte[] var6 = (byte[])this.regions.get(var4);
      if (var6 == null && var3) {
         var6 = new byte[4096];
         this.regions.put(var4, var6);
      }

      return var6;
   }

   private void changed(int var1, int var2) {
      if (this.inWindow(var1, var2)) {
         this.uploads.add(key(var1, var2));
      }
   }

   private boolean inWindow(int var1, int var2) {
      return this.windowX != Integer.MIN_VALUE && var1 >= this.windowX && var1 < this.windowX + 16 && var2 >= this.windowZ && var2 < this.windowZ + 16;
   }

   public void follow(double var1, double var3) {
      int var5 = Math.floorDiv((int)Math.floor(var1), 32) - 8;
      int var6 = Math.floorDiv((int)Math.floor(var3), 32) - 8;
      if (var5 != this.windowX || var6 != this.windowZ) {
         int var7 = this.windowX;
         int var8 = this.windowZ;
         this.windowX = var5;
         this.windowZ = var6;

         for (int var9 = var6; var9 < var6 + 16; var9++) {
            for (int var10 = var5; var10 < var5 + 16; var10++) {
               boolean var11 = var7 != Integer.MIN_VALUE && var10 >= var7 && var10 < var7 + 16 && var9 >= var8 && var9 < var8 + 16;
               if (!var11) {
                  this.uploads.add(key(var10, var9));
               }
            }
         }
      }
   }

   public void resend() {
      if (this.windowX != Integer.MIN_VALUE) {
         for (int var1 = this.windowZ; var1 < this.windowZ + 16; var1++) {
            for (int var2 = this.windowX; var2 < this.windowX + 16; var2++) {
               this.uploads.add(key(var2, var1));
            }
         }
      }
   }

   public int windowX() {
      return this.windowX == Integer.MIN_VALUE ? Integer.MIN_VALUE : this.windowX * 32;
   }

   public int windowZ() {
      return this.windowZ == Integer.MIN_VALUE ? Integer.MIN_VALUE : this.windowZ * 32;
   }

   public boolean synced() {
      return this.windowX != Integer.MIN_VALUE && this.uploads.isEmpty();
   }

   public int upload(x.z var1, int var2) {
      int var3 = 0;

      while (!this.uploads.isEmpty() && var3 < var2) {
         long var4 = this.uploads.removeFirstLong();
         int var6 = keyX(var4);
         int var7 = keyZ(var4);
         if (this.inWindow(var6, var7)) {
            var1.write(var6 * 32 & 511, var7 * 32 & 511, (byte[])this.regions.get(var4));
            var3++;
         }
      }

      return var3;
   }

   public void sweep(int var1, int var2, int var3, double var4, double var6) {
      if (this.sweepAt >= this.sweepOrder.size()) {
         this.sweepOrder.clear();
         this.sweepOrder.addAll(this.regions.keySet());
         this.sweepAt = 0;
         if (this.regions.size() > 6000) {
            this.trim(var4, var6);
         }
      }

      int var8 = var2 <= 0 ? Integer.MAX_VALUE : var2;

      for (int var9 = 0; var9 < var3 && this.sweepAt < this.sweepOrder.size(); var9++) {
         long var10 = this.sweepOrder.getLong(this.sweepAt++);
         byte[] var12 = (byte[])this.regions.get(var10);
         if (var12 != null) {
            boolean var13 = false;
            boolean var14 = false;

            for (byte var15 = 0; var15 < var12.length; var15 += 4) {
               int var16 = (var12[var15] & 255) << 8 | var12[var15 + 1] & 255;
               if (var16 != 0) {
                  int var17 = remaining(var16, var1);
                  if (var17 <= 0) {
                     var12[var15] = var12[var15 + 1] = var12[var15 + 2] = var12[var15 + 3] = 0;
                     var13 = true;
                  } else {
                     if (var17 > var8) {
                        int var18 = expiry(var1 + var8);
                        var12[var15] = (byte)(var18 >> 8);
                        var12[var15 + 1] = (byte)var18;
                        var13 = true;
                     }

                     var14 = true;
                  }
               }
            }

            int var19 = keyX(var10);
            int var20 = keyZ(var10);
            if (!var14) {
               this.regions.remove(var10);
               var13 = true;
            }

            if (var13) {
               this.changed(var19, var20);
            }
         }
      }
   }

   private void trim(double var1, double var3) {
      int var5 = Math.floorDiv((int)Math.floor(var1), 32);
      int var6 = Math.floorDiv((int)Math.floor(var3), 32);
      long[] var7 = this.regions.keySet().toLongArray();
      long[] var8 = new long[var7.length];

      for (int var9 = 0; var9 < var7.length; var9++) {
         long var10 = keyX(var7[var9]) - var5;
         long var12 = keyZ(var7[var9]) - var6;
         var8[var9] = var10 * var10 + var12 * var12;
      }

      long[] var14 = (long[])var8.clone();
      Arrays.sort(var14);
      long var15 = var14[4500];

      for (int var16 = 0; var16 < var7.length; var16++) {
         if (var8[var16] > var15) {
            this.regions.remove(var7[var16]);
            this.changed(keyX(var7[var16]), keyZ(var7[var16]));
         }
      }

      this.sweepOrder.clear();
      this.sweepOrder.addAll(this.regions.keySet());
   }

   public void clear() {
      this.regions.clear();
      this.uploads.clear();
      this.sweepOrder.clear();
      this.sweepAt = 0;
      this.windowX = this.windowZ = Integer.MIN_VALUE;
   }

   public int regionCount() {
      return this.regions.size();
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   @FunctionalInterface
   public interface z {
      void write(int var1, int var2, byte[] var3);
   }
}
