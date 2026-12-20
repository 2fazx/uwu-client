package dev.uwuclient.packages.client.ez;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Comparator;
import net.minecraft.class_1923;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2902;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;

final class h {
   static final int SIZE = 512;
   static final int CHUNKS = 32;
   static final int BELOW = 100;
   private static final int REBASE = 40;
   private static final int NEW_PER_FRAME = 40;
   private static final float AGAIN_PER_SECOND = 1440.0F;
   private static final float NEAR_PER_SECOND = 360.0F;
   private static final int AGAIN_MAX = 96;
   private static final int NEAR = 3;
   private static final int[] SPIRAL = spiral();
   private final short[] ground = new short[262144];
   private final short[] canopy = new short[262144];
   private final byte[] flags = new byte[262144];
   static final byte KNOWN = 1;
   static final byte WATER = 2;
   private final long[] slotChunk = new long[1024];
   private final long[] slotHash = new long[1024];
   private static final long EMPTY = Long.MIN_VALUE;
   private class_638 level;
   private int base = Integer.MIN_VALUE;
   private int cursor;
   private int nearCursor;
   private float owed;
   private float nearOwed;
   private int heldX = Integer.MIN_VALUE;
   private int heldZ;
   private final int[] dirty = new int[1024];
   private int dirtyCount;
   private boolean allDirty = true;
   private float regional = 64.0F;
   private boolean regionalKnown;

   h() {
      Arrays.fill(this.slotChunk, Long.MIN_VALUE);
   }

   int base() {
      return this.base;
   }

   float regionalGround() {
      return this.regional;
   }

   boolean allDirty() {
      return this.allDirty;
   }

   int dirtyCount() {
      return this.dirtyCount;
   }

   int dirty(int var1) {
      return this.dirty[var1];
   }

   void uploaded() {
      this.allDirty = false;
      this.dirtyCount = 0;
   }

   void forget() {
      this.level = null;
      Arrays.fill(this.slotChunk, Long.MIN_VALUE);
      Arrays.fill(this.flags, (byte)0);
      this.allDirty = true;
      this.dirtyCount = 0;
      this.regionalKnown = false;
      this.heldX = Integer.MIN_VALUE;
   }

   void update(class_638 var1, double var2, double var4, double var6, float var8) {
      if (var1 != this.level) {
         this.forget();
         this.level = var1;
      }

      int var9 = this.regionalKnown ? Math.round(this.regional) : (int)Math.floor(var4);
      if (this.base == Integer.MIN_VALUE || Math.abs(var9 - (this.base + 100)) > 40) {
         this.base = var9 - 100;
         this.allDirty = true;
      }

      int var10 = (int)Math.floor(var2) >> 4;
      int var11 = (int)Math.floor(var6) >> 4;
      if (var10 != this.heldX || var11 != this.heldZ) {
         int var12 = 0;

         for (int var13 = 0; var13 < SPIRAL.length && var12 < 40; var13++) {
            int var14 = var10 + unpackX(SPIRAL[var13]);
            int var15 = var11 + unpackZ(SPIRAL[var13]);
            int var16 = slot(var14, var15);
            long var17 = class_1923.method_8331(var14, var15);
            if (this.slotChunk[var16] != var17) {
               this.read(var1, var14, var15, var16, var17, true);
               var12++;
            }
         }

         if (var12 < 40) {
            this.heldX = var10;
            this.heldZ = var11;
         }
      }

      for (this.owed = Math.min(this.owed + var8 * 1440.0F, 96.0F); this.owed >= 1.0F; this.owed--) {
         this.cursor = (this.cursor + 1) % SPIRAL.length;
         this.again(var1, var10 + unpackX(SPIRAL[this.cursor]), var11 + unpackZ(SPIRAL[this.cursor]));
      }

      byte var19 = 49;

      for (this.nearOwed = Math.min(this.nearOwed + var8 * 360.0F, 96.0F); this.nearOwed >= 1.0F; this.nearOwed--) {
         this.nearCursor = (this.nearCursor + 1) % var19;
         this.again(var1, var10 + unpackX(SPIRAL[this.nearCursor]), var11 + unpackZ(SPIRAL[this.nearCursor]));
      }

      this.regional(var2, var6);
   }

   private void again(class_638 var1, int var2, int var3) {
      int var4 = slot(var2, var3);
      long var5 = class_1923.method_8331(var2, var3);
      this.read(var1, var2, var3, var4, var5, this.slotChunk[var4] != var5);
   }

   private void read(class_638 var1, int var2, int var3, int var4, long var5, boolean var7) {
      class_2818 var8 = var1.method_2935().method_2857(var2, var3, class_2806.field_12803, false);
      if (var8 == null) {
         if (var7 || this.slotHash[var4] != 0L) {
            this.slotChunk[var4] = var5;
            this.slotHash[var4] = 0L;
            int var25 = Math.floorMod(var2, 32) * 16;
            int var26 = Math.floorMod(var3, 32) * 16;

            for (int var27 = 0; var27 < 16; var27++) {
               Arrays.fill(this.flags, (var26 + var27) * 512 + var25, (var26 + var27) * 512 + var25 + 16, (byte)0);
            }

            this.markDirty(var4);
         }
      } else {
         class_2902 var9 = var8.method_12032(class_2903.field_13203);
         class_2902 var10 = var8.method_12032(class_2903.field_13197);
         long var11 = hash(var9.method_12598(), var10.method_12598());
         if (var7 || this.slotChunk[var4] != var5 || this.slotHash[var4] != var11) {
            this.slotChunk[var4] = var5;
            this.slotHash[var4] = var11;
            int var13 = Math.floorMod(var2, 32) * 16;
            int var14 = Math.floorMod(var3, 32) * 16;
            class_2826[] var15 = var8.method_12006();
            int var16 = var8.method_31607();

            for (int var17 = 0; var17 < 16; var17++) {
               for (int var18 = 0; var18 < 16; var18++) {
                  int var19 = var9.method_12603(var18, var17);
                  int var20 = var10.method_12603(var18, var17);
                  int var21 = (var14 + var17) * 512 + var13 + var18;
                  this.ground[var21] = (short)var19;
                  this.canopy[var21] = (short)Math.max(var19, var20);
                  byte var22 = 1;
                  int var23 = var19 - 1 - var16 >> 4;
                  if (var19 > var16 && var23 >= 0 && var23 < var15.length) {
                     class_2826 var24 = var15[var23];
                     if (!var24.method_38292() && !var24.method_12255(var18, var19 - 1 & 15, var17).method_15769()) {
                        var22 = (byte)(var22 | 2);
                     }
                  }

                  this.flags[var21] = var22;
               }
            }

            this.markDirty(var4);
         }
      }
   }

   private void markDirty(int var1) {
      if (!this.allDirty) {
         for (int var2 = 0; var2 < this.dirtyCount; var2++) {
            if (this.dirty[var2] == var1) {
               return;
            }
         }

         this.dirty[this.dirtyCount++] = var1;
      }
   }

   private void regional(double var1, double var3) {
      int var5 = (int)Math.floor(var1);
      int var6 = (int)Math.floor(var3);
      double var7 = 0.0;
      int var9 = 0;

      for (byte var10 = -24; var10 <= 24; var10 += 3) {
         for (byte var11 = -24; var11 <= 24; var11 += 3) {
            int var12 = Math.floorMod(var6 + var10, 512) * 512 + Math.floorMod(var5 + var11, 512);
            if ((this.flags[var12] & 1) != 0) {
               var7 += this.ground[var12];
               var9++;
            }
         }
      }

      if (var9 > 0) {
         float var13 = (float)(var7 / var9);
         this.regional = this.regionalKnown ? this.regional + (var13 - this.regional) * 0.05F : var13;
         this.regionalKnown = true;
      }
   }

   void encode(int var1, ByteBuffer var2) {
      int var3 = var1 % 32 * 16;
      int var4 = var1 / 32 * 16;

      for (int var5 = 0; var5 < 16; var5++) {
         this.encodeRow((var4 + var5) * 512 + var3, 16, var2);
      }
   }

   void encodeRow(int var1, int var2, ByteBuffer var3) {
      for (int var4 = var1; var4 < var1 + var2; var4++) {
         byte var5 = this.flags[var4];
         boolean var6 = (var5 & 1) != 0;
         var3.put((byte)(var6 ? relative(this.ground[var4], this.base) : 0));
         var3.put((byte)(var6 ? relative(this.canopy[var4], this.base) : 0));
         var3.put((byte)((var5 & 2) != 0 ? 255 : 0));
         var3.put((byte)(var6 ? 255 : 0));
      }
   }

   static int relative(int var0, int var1) {
      return Math.clamp((long)(var0 - var1), 0, 255);
   }

   static int slot(int var0, int var1) {
      return Math.floorMod(var0, 32) + Math.floorMod(var1, 32) * 32;
   }

   private static long hash(long[] var0, long[] var1) {
      long var2 = -3750763034362895579L;

      for (long var7 : var0) {
         var2 = (var2 ^ var7) * 1099511628211L;
      }

      for (long var12 : var1) {
         var2 = (var2 ^ var12) * 1099511628211L;
      }

      return var2 == 0L ? 1L : var2;
   }

   private static int[] spiral() {
      byte var0 = 16;
      Integer[] var1 = new Integer[1024];
      int var2 = 0;

      for (int var3 = -var0; var3 < var0; var3++) {
         for (int var4 = -var0; var4 < var0; var4++) {
            var1[var2++] = pack(var4, var3);
         }
      }

      Arrays.sort(var1, Comparator.comparingInt(var0x -> {
         int var1x = unpackX(var0x);
         int var2x = unpackZ(var0x);
         return var1x * var1x + var2x * var2x;
      }));
      int[] var5 = new int[var1.length];

      for (int var6 = 0; var6 < var1.length; var6++) {
         var5[var6] = var1[var6];
      }

      return var5;
   }

   private static int pack(int var0, int var1) {
      return var0 + 128 << 8 | var1 + 128;
   }

   static int unpackX(int var0) {
      return (var0 >> 8) - 128;
   }

   static int unpackZ(int var0) {
      return (var0 & 0xFF) - 128;
   }

}
