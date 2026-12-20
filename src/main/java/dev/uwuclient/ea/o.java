package dev.uwuclient.ea;

import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_156;
import net.minecraft.class_2248;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL33;
import org.lwjgl.system.MemoryUtil;

final class o {
   static final int SIZE = 48;
   static final int UNIT = 7;
   private static final int CELLS = 110592;
   private static final int LAYERS_PER_FRAME = 3;
   private static final double NEAR = 2.5;
   private static final double FAR = 7.0;
   private static final double GLIDE = 0.22;
   private static final int CLOSED = 63;
   private static final byte[] BLOCKS = new byte[110592];
   private static final Map<class_2680, Byte> FACES = new IdentityHashMap<>();
   private static final class_2350[] DIRECTIONS = (class_2350[])((class_2350[])EnumValues.values(class_2350.class));
   private static final int[] shown = new int[221184];
   private static byte[] wanted;
   private static boolean gliding;
   private static boolean fresh;
   private static boolean uploaded;
   private static class_638 level;
   private static int originX;
   private static int originY;
   private static int originZ;
   private static boolean filled;
   private static boolean dirty;
   private static int sweep;
   private static int bodyX;
   private static int bodyY;
   private static int bodyZ;
   private static int bodyTop;
   private static CompletableFuture<byte[]> solving;
   private static int texture;
   private static ByteBuffer staging;
   private static int boundTexture;
   private static int boundSampler;
   private static final int SIDE = 50;
   private static final int LAYER = 2500;
   private static final int[] STEP = new int[26];
   private static final int[] LENGTH = new int[26];
   private static final int[] OUT = new int[26];
   private static final int[] IN = new int[26];
   private static final int[][] BETWEEN = new int[26][];
   private static final int LONGEST = 17;

   private o() {
   }

   static void update(class_638 var0, double var1, double var3, double var5, double var7, double var9) {
      int var11 = class_3532.method_15357(var1);
      int var12 = class_3532.method_15357(var3 + var7 * 0.5);
      int var13 = class_3532.method_15357(var5);
      int var14 = var11 - 24;
      int var15 = var12 - 24;
      int var16 = var13 - 24;
      int var17 = var14 - originX;
      int var18 = var15 - originY;
      int var19 = var16 - originZ;
      boolean var20 = !filled || var0 != level || Math.max(Math.abs(var17), Math.max(Math.abs(var18), Math.abs(var19))) >= 24;
      originX = var14;
      originY = var15;
      originZ = var16;
      if (var20) {
         level = var0;
         filled = true;
         solving = null;
         wanted = null;
         fresh = true;
         sweep = 0;
         read(var0, var14, var15, var16, var14 + 48, var15 + 48, var16 + 48);
         Arrays.fill(shown, 0);
         uploaded = false;
         dirty = true;
      } else {
         if (var17 != 0) {
            read(var0, var17 > 0 ? var14 + 48 - var17 : var14, var15, var16, var17 > 0 ? var14 + 48 : var14 - var17, var15 + 48, var16 + 48);
            dirty = true;
         }

         if (var18 != 0) {
            read(var0, var14, var18 > 0 ? var15 + 48 - var18 : var15, var16, var14 + 48, var18 > 0 ? var15 + 48 : var15 - var18, var16 + 48);
            dirty = true;
         }

         if (var19 != 0) {
            read(var0, var14, var15, var19 > 0 ? var16 + 48 - var19 : var16, var14 + 48, var15 + 48, var19 > 0 ? var16 + 48 : var16 - var19);
            dirty = true;
         }

         int var21 = Math.min(48, sweep + 3);
         dirty = dirty | read(var0, var14, var15 + sweep, var16, var14 + 48, var15 + var21, var16 + 48);
         sweep = var21 == 48 ? 0 : var21;
      }

      int var32 = class_3532.method_15357(var3 + 0.05);
      int var22 = class_3532.method_15357(var3 + Math.max(0.1, var7 - 0.1));
      if (var11 != bodyX || var32 != bodyY || var13 != bodyZ || var22 != bodyTop) {
         bodyX = var11;
         bodyY = var32;
         bodyZ = var13;
         bodyTop = var22;
         dirty = true;
      }

      CompletableFuture var23 = solving;
      if (var23 != null && var23.isDone()) {
         solving = null;
         if (!var23.isCompletedExceptionally()) {
            wanted = (byte[])var23.join();
            gliding = true;
         }
      }

      if (dirty && solving == null) {
         dirty = false;
         byte[] var24 = (byte[])BLOCKS.clone();
         int var25 = originX;
         int var26 = originY;
         int var27 = originZ;
         int var28 = bodyX;
         int var29 = bodyY;
         int var30 = bodyZ;
         int var31 = bodyTop;
         solving = CompletableFuture.supplyAsync(() -> solve(var24, var25, var26, var27, var28, var29, var30, var31), class_156.method_18349());
      }

      glide(var9);
   }

   static void forget() {
      filled = false;
      level = null;
      solving = null;
      wanted = null;
   }

   private static void glide(double var0) {
      byte[] var2 = wanted;
      if (gliding && var2 != null) {
         int var3 = fresh ? 255 : Math.max(1, (int)Math.round(255.0 * var0 / 0.22));
         fresh = false;
         boolean var4 = false;

         for (int var5 = 0; var5 < shown.length; var5++) {
            int var6 = shown[var5];
            int var7 = var2[var5] & 255;
            if (var6 != var7) {
               var6 = var6 < var7 ? Math.min(var7, var6 + var3) : Math.max(var7, var6 - var3);
               shown[var5] = var6;
               var4 |= var6 != var7;
            }
         }

         gliding = var4;
         uploaded = false;
      }
   }

   private static int index(int var0, int var1, int var2) {
      return (Math.floorMod(var1, 48) * 48 + Math.floorMod(var2, 48)) * 48 + Math.floorMod(var0, 48);
   }

   static float around(int var0, int var1, int var2) {
      return inside(var0, var1, var2) ? shown[index(var0, var1, var2) * 2] / 255.0F : 1.0F;
   }

   static float closed(int var0, int var1, int var2) {
      return inside(var0, var1, var2) ? shown[index(var0, var1, var2) * 2 + 1] / 255.0F : 1.0F;
   }

   private static boolean inside(int var0, int var1, int var2) {
      return var0 >= originX && var1 >= originY && var2 >= originZ && var0 < originX + 48 && var1 < originY + 48 && var2 < originZ + 48;
   }

   private static boolean read(class_638 var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      boolean var7 = false;
      class_2680 var8 = null;
      byte var9 = 0;

      for (int var10 = var3 >> 4; var10 <= var6 - 1 >> 4; var10++) {
         for (int var11 = var1 >> 4; var11 <= var4 - 1 >> 4; var11++) {
            class_2818 var12 = var0.method_2935().method_2857(var11, var10, class_2806.field_12803, false);
            int var13 = Math.max(var1, var11 << 4);
            int var14 = Math.min(var4, (var11 << 4) + 16);
            int var15 = Math.max(var3, var10 << 4);
            int var16 = Math.min(var6, (var10 << 4) + 16);

            for (int var17 = var2; var17 < var5; var17++) {
               class_2826 var18 = null;
               if (var12 != null && !var0.method_31601(var17)) {
                  var18 = var12.method_38259(var12.method_31602(var17));
                  if (var18.method_38292()) {
                     var18 = null;
                  }
               }

               for (int var19 = var15; var19 < var16; var19++) {
                  int var20 = (Math.floorMod(var17, 48) * 48 + Math.floorMod(var19, 48)) * 48;

                  for (int var21 = var13; var21 < var14; var21++) {
                     byte var22 = 0;
                     if (var18 != null) {
                        class_2680 var23 = var18.method_12254(var21 & 15, var17 & 15, var19 & 15);
                        if (var23 != var8) {
                           var8 = var23;
                           var9 = faces(var23);
                        }

                        var22 = var9;
                     }

                     int var24 = var20 + Math.floorMod(var21, 48);
                     if (BLOCKS[var24] != var22) {
                        BLOCKS[var24] = var22;
                        var7 = true;
                     }
                  }
               }
            }
         }
      }

      return var7;
   }

   private static byte faces(class_2680 var0) {
      Byte var1 = FACES.get(var0);
      if (var1 == null) {
         int var2 = 0;
         if (var0.method_26225()) {
            for (class_2350 var6 : DIRECTIONS) {
               if (class_2248.method_9614(var0.method_26173(var6))) {
                  var2 |= 1 << var6.ordinal();
               }
            }
         }

         var1 = (byte)var2;
         FACES.put(var0, var1);
      }

      return var1;
   }

   private static byte[] solve(byte[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      byte[] var8 = new byte[125000];
      Arrays.fill(var8, (byte)63);

      for (int var9 = 0; var9 < 48; var9++) {
         for (int var10 = 0; var10 < 48; var10++) {
            int var11 = ((var9 + 1) * 50 + var10 + 1) * 50 + 1;
            int var12 = (Math.floorMod(var2 + var9, 48) * 48 + Math.floorMod(var3 + var10, 48)) * 48;

            for (int var13 = 0; var13 < 48; var13++) {
               var8[var11 + var13] = var0[var12 + Math.floorMod(var1 + var13, 48)];
            }
         }
      }

      int[] var32 = new int[var8.length];
      Arrays.fill(var32, Integer.MAX_VALUE);
      IntArrayList[] var33 = new IntArrayList[18];

      for (int var34 = 0; var34 < var33.length; var34++) {
         var33[var34] = new IntArrayList();
      }

      int var35 = 0;

      for (int var36 = var5; var36 <= var7; var36++) {
         int var39 = ((var36 - var2 + 1) * 50 + var6 - var3 + 1) * 50 + var4 - var1 + 1;
         if (var39 >= 0 && var39 < var8.length) {
            var32[var39] = 0;
            var33[0].add(var39);
            var35++;
         }
      }

      for (int var37 = 0; var35 > 0; var37++) {
         IntArrayList var40 = var33[var37 % var33.length];

         for (int var14 = 0; var14 < var40.size(); var14++) {
            int var15 = var40.getInt(var14);
            var35--;
            if (var32[var15] == var37) {
               byte var16 = var37 == 0 ? 0 : var8[var15];

               for (int var17 = 0; var17 < 26; var17++) {
                  int var18 = var15 + STEP[var17];
                  int var19 = var37 + LENGTH[var17];
                  if (var8[var18] != 63
                     && var32[var18] > var19
                     && (
                        LENGTH[var17] == 10
                           ? (var16 & OUT[var17]) == 0 && (var8[var18] & IN[var17]) == 0
                           : var16 == 0 && var8[var18] == 0 && fits(var8, var15, BETWEEN[var17])
                     )) {
                     var32[var18] = var19;
                     var33[var19 % var33.length].add(var18);
                     var35++;
                  }
               }
            }
         }

         var40.clear();
      }

      byte[] var38 = new byte[221184];

      for (int var41 = 0; var41 < 48; var41++) {
         double var42 = Math.max(0, Math.max(var5 - (var2 + var41), var2 + var41 - var7));

         for (int var43 = 0; var43 < 48; var43++) {
            int var44 = ((var41 + 1) * 50 + var43 + 1) * 50 + 1;
            int var45 = (Math.floorMod(var2 + var41, 48) * 48 + Math.floorMod(var3 + var43, 48)) * 48;
            double var46 = var3 + var43 - var6;

            for (int var21 = 0; var21 < 48; var21++) {
               int var22 = var44 + var21;
               double var23 = var1 + var21 - var4;
               int var25 = var32[var22];
               if (var25 == Integer.MAX_VALUE && var8[var22] == 63) {
                  for (int var26 = 0; var26 < 26; var26++) {
                     if (LENGTH[var26] == 10) {
                        int var27 = var22 + STEP[var26];
                        var25 = var27 >= 0 && var27 < var32.length ? Math.min(var25, var32[var27]) : var25;
                     }
                  }
               }

               int var47 = 255;
               short var48 = 255;
               if (var25 != Integer.MAX_VALUE) {
                  double var28 = var25 * 0.1 - 1.1 * Math.sqrt(var23 * var23 + var42 * var42 + var46 * var46);
                  double var30 = class_3532.method_15350((var28 - 2.5) / 4.5, 0.0, 1.0);
                  var47 = (int)Math.round(255.0 * var30 * var30 * (3.0 - 2.0 * var30));
                  var48 = 0;
               }

               int var49 = (var45 + Math.floorMod(var1 + var21, 48)) * 2;
               var38[var49] = (byte)var47;
               var38[var49 + 1] = (byte)var48;
            }
         }
      }

      return var38;
   }

   private static boolean fits(byte[] var0, int var1, int[] var2) {
      int var3 = 0;

      for (int var7 : var2) {
         if (var0[var1 + var7] == 0) {
            var3++;
         }
      }

      return var3 >= var2.length - 1;
   }

   static void bind() {
      int var0 = GL11.glGetInteger(34016);
      GL13.glActiveTexture(33991);
      boundTexture = GL11.glGetInteger(32873);
      boundSampler = GL11.glGetInteger(35097);
      GL33.glBindSampler(7, 0);
      if (texture == 0) {
         texture = GL11.glGenTextures();
         GL11.glBindTexture(3553, texture);
         GL11.glTexImage2D(3553, 0, 33323, 2304, 48, 0, 33319, 5121, (ByteBuffer)null);
         GL11.glTexParameteri(3553, 10241, 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
         GL11.glTexParameteri(3553, 33085, 0);
         uploaded = false;
      } else {
         GL11.glBindTexture(3553, texture);
      }

      if (!uploaded) {
         uploaded = true;
         upload();
      }

      GL13.glActiveTexture(var0);
   }

   static void unbind() {
      int var0 = GL11.glGetInteger(34016);
      GL13.glActiveTexture(33991);
      GL11.glBindTexture(3553, boundTexture);
      GL33.glBindSampler(7, boundSampler);
      GL13.glActiveTexture(var0);
   }

   private static void upload() {
      ByteBuffer var0 = staging;
      if (var0 == null) {
         var0 = staging = MemoryUtil.memAlloc(221184);
      }

      for (int var1 = 0; var1 < shown.length; var1++) {
         var0.put(var1, (byte)shown[var1]);
      }

      int var6 = GL11.glGetInteger(35055);
      int var2 = GL11.glGetInteger(3314);
      int var3 = GL11.glGetInteger(3316);
      int var4 = GL11.glGetInteger(3315);
      int var5 = GL11.glGetInteger(3317);
      GL15.glBindBuffer(35052, 0);
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3317, 1);
      GL11.glTexSubImage2D(3553, 0, 0, 0, 2304, 48, 33319, 5121, var0);
      GL15.glBindBuffer(35052, var6);
      GL11.glPixelStorei(3314, var2);
      GL11.glPixelStorei(3316, var3);
      GL11.glPixelStorei(3315, var4);
      GL11.glPixelStorei(3317, var5);
   }

   static {
      int var0 = 0;

      for (int var1 = -1; var1 <= 1; var1++) {
         for (int var2 = -1; var2 <= 1; var2++) {
            for (int var3 = -1; var3 <= 1; var3++) {
               int var4 = Math.abs(var3) + Math.abs(var1) + Math.abs(var2);
               if (var4 != 0) {
                  STEP[var0] = var1 * 2500 + var2 * 50 + var3;
                  LENGTH[var0] = var4 == 1 ? 10 : (var4 == 2 ? 14 : 17);
                  if (var4 == 1) {
                     class_2350 var5 = class_2350.method_10147(var3, var1, var2);
                     OUT[var0] = 1 << var5.ordinal();
                     IN[var0] = 1 << var5.method_10153().ordinal();
                     BETWEEN[var0] = new int[0];
                  } else {
                     IntArrayList var6 = new IntArrayList();
                     if (var3 != 0) {
                        var6.add(var3);
                     }

                     if (var1 != 0) {
                        var6.add(var1 * 2500);
                     }

                     if (var2 != 0) {
                        var6.add(var2 * 50);
                     }

                     BETWEEN[var0] = var6.toIntArray();
                  }

                  var0++;
               }
            }
         }
      }
   }
}
