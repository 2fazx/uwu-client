package dev.uwuclient.packages.client.ez;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Comparator;
import net.minecraft.class_1944;
import net.minecraft.class_2804;
import net.minecraft.class_3562;
import net.minecraft.class_4076;
import net.minecraft.class_638;

final class a {
   static final int CELLS = 64;
   static final int LAYERS = 32;
   static final int TILE = 66;
   static final int TILES_X = 8;
   static final int TILES_Y = 4;
   static final int WIDTH = 528;
   static final int HEIGHT = 264;
   private static final int SECTIONS = 8;
   private static final int SECTIONS_UP = 4;
   private static final int NEW_PER_FRAME = 24;
   private static final int AGAIN_MAX = 48;
   private static final float AGAIN_PER_SECOND = 720.0F;
   final byte[] atlas = new byte[139392];
   private final long[] slotSection = new long[256];
   private final long[] slotHash = new long[256];
   private static final long EMPTY = Long.MIN_VALUE;
   private int originX;
   private int originY;
   private int originZ;
   private int lit;
   private boolean changed = true;
   private int cursor;
   private float owed;
   private Object level;
   private static final int[] ORDER = order();

   a() {
      Arrays.fill(this.slotSection, Long.MIN_VALUE);
   }

   void forget() {
      this.level = null;
      Arrays.fill(this.slotSection, Long.MIN_VALUE);
      Arrays.fill(this.atlas, (byte)0);
      this.lit = 0;
      this.changed = true;
   }

   boolean takeChanged() {
      boolean var1 = this.changed;
      this.changed = false;
      return var1;
   }

   boolean any() {
      return this.lit > 0;
   }

   int cellX() {
      return this.originX * 8;
   }

   int cellY() {
      return this.originY * 8;
   }

   int cellZ() {
      return this.originZ * 8;
   }

   void update(class_638 var1, double var2, double var4, double var6, float var8) {
      this.update(var1, var1.method_22336().method_15562(class_1944.field_9282), var2, var4, var6, var8);
   }

   void update(Object var1, class_3562 var2, double var3, double var5, double var7) {
      this.update(var1, var2, var3, var5, var7, 0.016666668F);
   }

   void update(Object var1, class_3562 var2, double var3, double var5, double var7, float var9) {
      if (var1 != this.level) {
         this.forget();
         this.level = var1;
      }

      this.originX = origin(var3, 8);
      this.originY = origin(var5, 4);
      this.originZ = origin(var7, 8);
      int var10 = 0;

      for (int var11 = 0; var11 < ORDER.length && var10 < 24; var11++) {
         int var12 = this.originX + (ORDER[var11] & 0xFF);
         int var13 = this.originY + (ORDER[var11] >> 8 & 0xFF);
         int var14 = this.originZ + (ORDER[var11] >> 16);
         int var15 = slot(var12, var13, var14);
         long var16 = class_4076.method_18685(var12, var13, var14);
         if (this.slotSection[var15] != var16) {
            this.read(var2, var12, var13, var14, var15, var16, true);
            var10++;
         }
      }

      for (this.owed = Math.min(this.owed + var9 * 720.0F, 48.0F); this.owed >= 1.0F; this.owed--) {
         this.cursor = (this.cursor + 1) % ORDER.length;
         int var18 = this.originX + (ORDER[this.cursor] & 0xFF);
         int var19 = this.originY + (ORDER[this.cursor] >> 8 & 0xFF);
         int var20 = this.originZ + (ORDER[this.cursor] >> 16);
         int var21 = slot(var18, var19, var20);
         long var22 = class_4076.method_18685(var18, var19, var20);
         this.read(var2, var18, var19, var20, var21, var22, this.slotSection[var21] != var22);
      }
   }

   private void read(class_3562 var1, int var2, int var3, int var4, int var5, long var6, boolean var8) {
      class_2804 var9 = var1.method_15544(class_4076.method_18676(var2, var3, var4));
      int var12 = -1;
      byte[] var13 = null;
      long var10;
      if (var9 == null) {
         var10 = 0L;
         var12 = 0;
      } else if (var9.method_51380()) {
         var12 = var9.method_12139(0, 0, 0);
         var10 = var12 == 0 ? 0L : -7046029254386353131L * (var12 + 1);
      } else {
         var13 = var9.method_12137();
         var10 = hash(var13);
      }

      boolean var14 = this.slotSection[var5] != Long.MIN_VALUE && this.slotHash[var5] != 0L;
      if (var8 || this.slotSection[var5] != var6 || this.slotHash[var5] != var10) {
         this.slotSection[var5] = var6;
         this.slotHash[var5] = var10;
         boolean var15 = var10 != 0L;
         this.lit += (var15 ? 1 : 0) - (var14 ? 1 : 0);
         if (var15 || var14) {
            for (int var16 = 0; var16 < 8; var16++) {
               int var17 = Math.floorMod(var3 * 8 + var16, 32);
               int var18 = var17 % 8 * 66;
               int var19 = var17 / 8 * 66;

               for (int var20 = 0; var20 < 8; var20++) {
                  int var21 = Math.floorMod(var4 * 8 + var20, 64);

                  for (int var22 = 0; var22 < 8; var22++) {
                     int var23 = Math.floorMod(var2 * 8 + var22, 64);
                     int var24;
                     if (var13 == null) {
                        var24 = var12 * 8;
                     } else {
                        var24 = 0;

                        for (int var25 = 0; var25 < 2; var25++) {
                           for (int var26 = 0; var26 < 2; var26++) {
                              int var27 = var16 * 2 + var25 << 8 | var20 * 2 + var26 << 4 | var22 * 2;
                              int var28 = var13[var27 >> 1] & 255;
                              var24 += (var28 & 15) + (var28 >> 4);
                           }
                        }
                     }

                     byte var29 = (byte)Math.min(255, Math.round(var24 * 2.125F));
                     this.put(var18, var19, var23, var21, var29);
                  }
               }
            }

            this.changed = true;
         }
      }
   }

   private void put(int var1, int var2, int var3, int var4, byte var5) {
      this.atlas[(var2 + 1 + var4) * 528 + var1 + 1 + var3] = var5;
      if (var3 == 0) {
         this.atlas[(var2 + 1 + var4) * 528 + var1 + 1 + 64] = var5;
      }

      if (var4 == 0) {
         this.atlas[(var2 + 1 + 64) * 528 + var1 + 1 + var3] = var5;
         if (var3 == 0) {
            this.atlas[(var2 + 1 + 64) * 528 + var1 + 1 + 64] = var5;
         }
      }
   }

   void encode(ByteBuffer var1) {
      var1.put(this.atlas);
   }

   static int origin(double var0, int var2) {
      int var3 = (int)Math.floor(var0);
      int var4 = class_4076.method_18675(var3);
      return var4 - var2 / 2 + ((var3 & 15) >= 8 ? 1 : 0);
   }

   static int slot(int var0, int var1, int var2) {
      return Math.floorMod(var0, 8) + Math.floorMod(var2, 8) * 8 + Math.floorMod(var1, 4) * 8 * 8;
   }

   private static long hash(byte[] var0) {
      long var1 = -3750763034362895579L;

      for (byte var3 = 0; var3 < var0.length; var3 += 8) {
         long var4 = 0L;

         for (int var6 = 0; var6 < 8; var6++) {
            var4 = var4 << 8 | var0[var3 + var6] & 255;
         }

         var1 = (var1 ^ var4) * 1099511628211L;
      }

      return var1 == 0L ? 1L : var1;
   }

   private static int[] order() {
      Integer[] var0 = new Integer[256];
      int var1 = 0;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 8; var3++) {
            for (int var4 = 0; var4 < 8; var4++) {
               var0[var1++] = var4 | var2 << 8 | var3 << 16;
            }
         }
      }

      Arrays.sort(var0, Comparator.comparingDouble(var0x -> {
         double var1x = (var0x & 0xFF) - 3.5;
         double var3x = (var0x >> 8 & 0xFF) - 1.5;
         double var5x = (var0x >> 16) - 3.5;
         return var1x * var1x + var3x * var3x * 4.0 + var5x * var5x;
      }));
      int[] var5 = new int[var0.length];

      for (int var6 = 0; var6 < var0.length; var6++) {
         var5[var6] = var0[var6];
      }

      return var5;
   }

}
