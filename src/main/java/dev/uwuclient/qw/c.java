package dev.uwuclient.qw;

import dev.uwuclient.qo;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.class_1944;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2841;
import net.minecraft.class_3562;
import net.minecraft.class_3568;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import org.lwjgl.system.MemoryUtil;

final class c {
   static final int SX = 128;
   static final int SY = 64;
   static final int SZ = 128;
   private static final int SECX = 8;
   private static final int SECY = 4;
   private static final int SECZ = 8;
   static final int TILES = 8;
   static final int ATLAS = 1024;
   static final int BYTES = 4194304;
   private static final int CELLS = 1048576;
   static final long EVERY = 125000000L;
   private static final long SNAP_BUDGET = 900000L;
   private static final int SPREADS_PER_TICK = 24;
   private static final c.y UNLOADED = new c.y(false, null, null, null, 0);
   private static final c.y OPEN_SKY = new c.y(true, null, null, null, 15);
   private static final c.y OPEN_DARK = new c.y(true, null, null, null, 0);
   private static final Long2ObjectOpenHashMap<c.y> SNAPS = new Long2ObjectOpenHashMap();
   private static final LongOpenHashSet STALE = new LongOpenHashSet();
   private static final LongOpenHashSet MOVED = new LongOpenHashSet();
   private static final float POOL = 1.75F;
   private static final ConcurrentLinkedQueue<c.n> DONE = new ConcurrentLinkedQueue<>();
   private static byte[] boxDamp = new byte[0];
   private static short[] boxDist = new short[0];
   private static IntArrayList[] buckets = new IntArrayList[0];
   private static final int[][] STEPS;
   private static final AtomicReference<c.d> READY;
   private static final ArrayBlockingQueue<ByteBuffer> FREE;
   private static final AtomicBoolean ASSEMBLING;
   private static int buffers;
   private static float[] streetDark;
   private static float[] caveDark;
   private static byte[] values;
   private static boolean[] blocked;
   private static ExecutorService worker;
   private static long generation;
   private static int fieldX;
   private static int fieldY;
   private static int fieldZ;
   private static boolean wanted;
   private static long lastAssembly;
   private static final LongArrayList DROP;

   private static c.y read(class_638 var0, int var1, int var2, int var3) {
      boolean var4 = var0.method_8597().comp_642();
      if (var2 < var0.method_32891()) {
         return UNLOADED;
      } else if (var2 > var0.method_31597()) {
         return var4 ? OPEN_SKY : OPEN_DARK;
      } else {
         class_2818 var5 = var0.method_2935().method_12126(var1, var3, false);
         if (var5 == null) {
            return UNLOADED;
         } else {
            class_2826 var6 = var5.method_38259(var0.method_31603(var2));
            class_2841 var7 = var6.method_38292() ? null : var6.method_12265().method_39957();
            class_3568 var8 = var0.method_22336();
            class_4076 var9 = class_4076.method_18676(var1, var2, var3);
            class_2804 var10 = var8.method_15562(class_1944.field_9282).method_15544(var9);
            var10 = var10 != null && !var10.method_51379(0) ? var10.method_12144() : null;
            class_2804 var11 = null;
            byte var12 = 0;
            if (var4) {
               class_3562 var13 = var8.method_15562(class_1944.field_9284);
               class_2804 var14 = var13.method_15544(var9);
               if (var14 != null) {
                  if (var14.method_51379(15)) {
                     var12 = 15;
                  } else if (!var14.method_51379(0)) {
                     var11 = var14.method_12144();
                  }
               } else {
                  var12 = 15;

                  for (int var15 = var2 + 1; var15 <= var0.method_31597(); var15++) {
                     class_2804 var16 = var13.method_15544(class_4076.method_18676(var1, var15, var3));
                     if (var16 != null) {
                        var11 = new class_2804();

                        for (int var17 = 0; var17 < 16; var17++) {
                           for (int var18 = 0; var18 < 16; var18++) {
                              int var19 = var16.method_12139(var18, 0, var17);

                              for (int var20 = 0; var20 < 16; var20++) {
                                 var11.method_12145(var18, var20, var17, var19);
                              }
                           }
                        }
                        break;
                     }
                  }
               }
            }

            return new c.y(true, var7, var10, var11, var12);
         }
      }
   }

   private static c.y need(class_638 var0, int var1, int var2, int var3) {
      long var4 = class_4076.method_18685(var1, var2, var3);
      c.y var6 = (c.y)SNAPS.get(var4);
      if (var6 == null) {
         var6 = read(var0, var1, var2, var3);
         SNAPS.put(var4, var6);
      }

      return var6;
   }

   static float reach(k var0) {
      return switch (var0.kind) {
         case 0 -> 11.0F;
         case 1 -> var0.small() ? 8.0F : 11.0F;
         default -> 10.0F;
      };
   }

   private static float core(k var0) {
      return switch (var0.kind) {
         case 0 -> 0.0F;
         case 1 -> var0.small() ? 2.4F : 3.4F;
         default -> 3.0F;
      };
   }

   private static float upward(k var0) {
      return switch (var0.kind) {
         case 0 -> 0.38F;
         case 1 -> 0.6F;
         default -> 0.72F;
      };
   }

   static float strength(k var0) {
      return switch (var0.kind) {
         case 0 -> Math.min(1.3F, 1.0F + 0.1F * (var0.headCount() - 1));
         case 1 -> var0.small() ? 0.72F : 0.9F;
         default -> 0.85F;
      };
   }

   private static void submitSpread(class_638 var0, k var1) {
      int var2 = (int)Math.ceil(reach(var1));
      int var3 = 2 * var2 + 3;
      int var4 = (int)Math.floor(var1.lightX()) - var2 - 1;
      int var5 = (int)Math.floor(var1.lightY()) - var2 - 1;
      int var6 = (int)Math.floor(var1.lightZ()) - var2 - 1;
      int var7 = var4 >> 4;
      int var8 = var5 >> 4;
      int var9 = var6 >> 4;
      int var10 = (var4 + var3 - 1 >> 4) - var7 + 1;
      int var11 = (var5 + var3 - 1 >> 4) - var8 + 1;
      int var12 = (var6 + var3 - 1 >> 4) - var9 + 1;
      c.y[] var13 = new c.y[var10 * var11 * var12];

      for (int var14 = 0; var14 < var11; var14++) {
         for (int var15 = 0; var15 < var12; var15++) {
            for (int var16 = 0; var16 < var10; var16++) {
               var13[(var14 * var12 + var15) * var10 + var16] = need(var0, var7 + var16, var8 + var14, var9 + var15);
            }
         }
      }

      float[] var21 = (float[])var1.heads.clone();
      float var22 = reach(var1);
      float var23 = core(var1);
      float var17 = upward(var1);
      int var18 = var1.stamp;
      long var19 = generation;
      var1.pendingStamp = var18;
      worker().execute(() -> {
         try {
            c.j var18x = spread(var21, var4, var5, var6, var3, var22, var23, var17, var13, var7, var8, var9, var10, var12);
            DONE.add(new c.n(var1, var18, var19, var18x));
         } catch (Throwable var19x) {
            qo.LOGGER.error("uwu client fullbright: a lamp's light failed", var19x);
         }
      });
   }

   private static c.j spread(
      float[] var0,
      int var1,
      int var2,
      int var3,
      int var4,
      float var5,
      float var6,
      float var7,
      c.y[] var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13
   ) {
      int var14 = var4 * var4 * var4;
      if (boxDamp.length < var14) {
         boxDamp = new byte[var14];
         boxDist = new short[var14];
      }

      byte[] var15 = boxDamp;
      short[] var16 = boxDist;

      for (int var17 = 0; var17 < var4; var17++) {
         int var18 = var2 + var17;
         int var19 = (var18 >> 4) - var10;

         for (int var20 = 0; var20 < var4; var20++) {
            int var21 = var3 + var20;
            int var22 = (var21 >> 4) - var11;
            int var23 = (var17 * var4 + var20) * var4;

            for (int var24 = 0; var24 < var4; var24++) {
               int var25 = var1 + var24;
               int var26 = (var25 >> 4) - var9;
               var15[var23 + var24] = var8[(var19 * var13 + var22) * var12 + var26].damp()[(var18 & 15) << 8 | (var21 & 15) << 4 | var25 & 15];
            }
         }
      }

      Arrays.fill(var16, 0, var14, (short)32767);
      int var42 = Math.round(var5 * 10.0F);
      int var43 = var42 + 1;
      if (buckets.length < var43) {
         IntArrayList[] var44 = Arrays.copyOf(buckets, var43);

         for (int var46 = buckets.length; var46 < var43; var46++) {
            var44[var46] = new IntArrayList();
         }

         buckets = var44;
      }

      float var45 = 0.0F;
      float var47 = 0.0F;
      float var48 = 0.0F;
      int var49 = var0.length / 3;

      for (int var50 = 0; var50 < var49; var50++) {
         float var52 = var0[var50 * 3] - var1;
         float var55 = var0[var50 * 3 + 1] - var2;
         float var58 = var0[var50 * 3 + 2] - var3;
         var45 += var52;
         var47 += var55;
         var48 += var58;
         int var27 = -1;
         int var28 = Integer.MAX_VALUE;

         for (int var29 = -1; var29 < STEPS.length; var29++) {
            int var30 = (int)Math.floor(var52) + (var29 < 0 ? 0 : STEPS[var29][0]);
            int var31 = (int)Math.floor(var55) + (var29 < 0 ? 0 : STEPS[var29][1]);
            int var32 = (int)Math.floor(var58) + (var29 < 0 ? 0 : STEPS[var29][2]);
            if (var30 >= 0 && var31 >= 0 && var32 >= 0 && var30 < var4 && var31 < var4 && var32 < var4) {
               int var33 = (var31 * var4 + var32) * var4 + var30;
               if (var15[var33] < 15) {
                  float var34 = var30 + 0.5F - var52;
                  float var35 = var31 + 0.5F - var55;
                  float var36 = var32 + 0.5F - var58;
                  int var37 = Math.round((float)Math.sqrt(var34 * var34 + var35 * var35 + var36 * var36) * 10.0F);
                  if (var29 < 0) {
                     var27 = var33;
                     var28 = var37;
                     break;
                  }

                  if (var37 < var28) {
                     var27 = var33;
                     var28 = var37;
                  }
               }
            }
         }

         if (var27 >= 0 && var28 <= var42 && var28 < var16[var27]) {
            var16[var27] = (short)var28;
            buckets[var28].add(var27);
         }
      }

      if (var49 > 0) {
         var45 /= var49;
         var47 /= var49;
         var48 /= var49;
      }

      int var51 = var4 * var4;

      for (int var53 = 0; var53 <= var42; var53++) {
         IntArrayList var56 = buckets[var53];

         for (int var59 = 0; var59 < var56.size(); var59++) {
            int var61 = var56.getInt(var59);
            if (var16[var61] == var53) {
               int var63 = var61 % var4;
               int var65 = var61 / var4 % var4;
               int var67 = var61 / var51;

               for (int[] var75 : STEPS) {
                  int var77 = var63 + var75[0];
                  int var79 = var67 + var75[1];
                  int var81 = var65 + var75[2];
                  if (var77 >= 0 && var79 >= 0 && var81 >= 0 && var77 < var4 && var79 < var4 && var81 < var4) {
                     int var38 = (var79 * var4 + var81) * var4 + var77;
                     byte var39 = var15[var38];
                     if (var39 < 15 && (var75[3] <= 10 || through(var15, var4, var63, var67, var65, var75))) {
                        int var40 = var53 + var75[3] + var39 * 4;
                        if (var40 <= var42 && var40 < var16[var38]) {
                           var16[var38] = (short)var40;
                           buckets[var40].add(var38);
                        }
                     }
                  }
               }
            }
         }

         var56.clear();
      }

      IntArrayList var54 = new IntArrayList();
      float var57 = 1.0F / var5;

      for (int var60 = 0; var60 < var14; var60++) {
         short var62 = var16[var60];
         if (var62 <= var42) {
            float var64 = var62 * 0.1F;
            float var66 = 1.0F - var64 * var57 * (var64 * var57);
            float var68;
            float var70;
            if (var6 <= 0.0F) {
               var68 = Math.min(1.0F, 1.75F * var66 * var66 * var66);
               var70 = 1.0F;
            } else {
               var68 = 1.0F / (1.0F + var64 / var6 * (var64 / var6));
               var70 = var66 * var66;
            }

            int var72 = var60 % var4;
            int var74 = var60 / var4 % var4;
            int var76 = var60 / var51;
            float var78 = var72 + 0.5F - var45;
            float var80 = var76 + 0.5F - var47;
            float var82 = var74 + 0.5F - var48;
            float var83 = (float)Math.sqrt(var78 * var78 + var80 * var80 + var82 * var82);
            float var84 = var83 < 0.7F ? 1.0F : Math.clamp(-var80 / var83 * 0.9F + 0.55F, 0.0F, 1.0F);
            float var85 = var68 * var70 * (var7 + (1.0F - var7) * var84);
            int var41 = Math.min(255, Math.round(var85 * 255.0F));
            if (var41 >= 3) {
               var54.add(var60 << 8 | var41);
            }
         }
      }

      return new c.j(var1, var2, var3, var4, var54.toIntArray());
   }

   private static boolean through(byte[] var0, int var1, int var2, int var3, int var4, int[] var5) {
      if (var5[0] != 0 && var0[(var3 * var1 + var4) * var1 + var2 + var5[0]] >= 15) {
         return false;
      } else {
         return var5[1] != 0 && var0[((var3 + var5[1]) * var1 + var4) * var1 + var2] >= 15
            ? false
            : var5[2] == 0 || var0[(var3 * var1 + var4 + var5[2]) * var1 + var2] < 15;
      }
   }

   static c.d take() {
      return READY.getAndSet(null);
   }

   static void giveBack(ByteBuffer var0) {
      FREE.offer(var0);
   }

   private static void assemble(int var0, int var1, int var2, c.y[] var3, List<c.l> var4, long var5) {
      ByteBuffer var7 = FREE.poll();
      if (var7 == null) {
         if (buffers >= 3) {
            return;
         }

         buffers++;
         var7 = MemoryUtil.memAlloc(4194304);
      }

      if (streetDark == null || caveDark == null || values == null || blocked == null) {
         streetDark = new float[1048576];
         caveDark = new float[1048576];
         values = new byte[4194304];
         blocked = new boolean[1048576];
      }

      float[] var8 = streetDark;
      float[] var9 = caveDark;
      byte[] var10 = values;
      boolean[] var11 = blocked;
      Arrays.fill(var8, 1.0F);
      Arrays.fill(var9, 1.0F);

      for (c.l var13 : var4) {
         c.j var14 = var13.spread;
         int var15 = var14.n;
         int var16 = var15 * var15;
         int var17 = var14.x0 - var0;
         int var18 = var14.y0 - var1;
         int var19 = var14.z0 - var2;
         if (var17 + var15 > 0 && var18 + var15 > 0 && var19 + var15 > 0 && var17 < 128 && var18 < 64 && var19 < 128) {
            float var20 = var13.strength / 255.0F;
            float[] var21 = var13.street ? var8 : var9;

            for (int var25 : var14.cells) {
               int var26 = var25 >>> 8;
               int var27 = var26 % var15 + var17;
               int var28 = var26 / var15 % var15 + var19;
               int var29 = var26 / var16 + var18;
               if (var27 >= 0 && var29 >= 0 && var28 >= 0 && var27 < 128 && var29 < 64 && var28 < 128) {
                  int var30 = (var29 * 128 + var28) * 128 + var27;
                  var21[var30] *= Math.max(0.0F, 1.0F - (var25 & 0xFF) * var20);
               }
            }
         }
      }

      for (int var31 = 0; var31 < 4; var31++) {
         for (int var34 = 0; var34 < 8; var34++) {
            for (int var36 = 0; var36 < 8; var36++) {
               c.y var38 = var3[(var31 * 8 + var34) * 8 + var36];
               byte[] var40 = var38.damp();
               byte[] var42 = var38.light();

               for (int var44 = 0; var44 < 4096; var44++) {
                  int var46 = var36 * 16 + (var44 & 15);
                  int var48 = var34 * 16 + (var44 >> 4 & 15);
                  int var50 = var31 * 16 + (var44 >> 8);
                  int var52 = (var50 * 128 + var48) * 128 + var46;
                  var11[var52] = var40[var44] >= 15;
                  int var54 = var42[var44] & 255;
                  var10[var52 * 4] = (byte)Math.round((1.0F - var8[var52]) * 255.0F);
                  var10[var52 * 4 + 1] = (byte)Math.round((1.0F - var9[var52]) * 255.0F);
                  var10[var52 * 4 + 2] = (byte)((var54 >> 4) * 17);
                  var10[var52 * 4 + 3] = (byte)((var54 & 15) * 17);
               }
            }
         }
      }

      for (int var32 = 0; var32 < 64; var32++) {
         int var35 = var32 % 8 * 128;
         int var37 = var32 / 8 * 128;

         for (int var39 = 0; var39 < 128; var39++) {
            int var41 = ((var37 + var39) * 1024 + var35) * 4;

            for (int var43 = 0; var43 < 128; var43++) {
               int var45 = (var32 * 128 + var39) * 128 + var43;
               int var47 = var41 + var43 * 4;
               if (!var11[var45]) {
                  var7.put(var47, var10[var45 * 4])
                     .put(var47 + 1, var10[var45 * 4 + 1])
                     .put(var47 + 2, var10[var45 * 4 + 2])
                     .put(var47 + 3, var10[var45 * 4 + 3]);
               } else {
                  int var49 = 0;
                  int var51 = 0;
                  int var53 = 0;
                  int var55 = 0;

                  for (int var56 = 0; var56 < 6; var56++) {
                     int var57 = var43;
                     int var58 = var32;
                     int var59 = var39;
                     switch (var56) {
                        case 0:
                           var57 = var43 - 1;
                           break;
                        case 1:
                           var57 = var43 + 1;
                           break;
                        case 2:
                           var58 = var32 - 1;
                           break;
                        case 3:
                           var58 = var32 + 1;
                           break;
                        case 4:
                           var59 = var39 - 1;
                           break;
                        default:
                           var59 = var39 + 1;
                     }

                     if (var57 >= 0 && var58 >= 0 && var59 >= 0 && var57 < 128 && var58 < 64 && var59 < 128) {
                        int var60 = (var58 * 128 + var59) * 128 + var57;
                        if (!var11[var60]) {
                           var49 = Math.max(var49, var10[var60 * 4] & 255);
                           var51 = Math.max(var51, var10[var60 * 4 + 1] & 255);
                           var53 = Math.max(var53, var10[var60 * 4 + 2] & 255);
                           var55 = Math.max(var55, var10[var60 * 4 + 3] & 255);
                        }
                     }
                  }

                  var7.put(var47, (byte)var49).put(var47 + 1, (byte)var51).put(var47 + 2, (byte)var53).put(var47 + 3, (byte)var55);
               }
            }
         }
      }

      c.d var33 = READY.getAndSet(new c.d(var7, var0, var1, var2, var5));
      if (var33 != null) {
         FREE.offer(var33.texels);
      }
   }

   private static ExecutorService worker() {
      if (worker == null) {
         worker = Executors.newSingleThreadExecutor(var0 -> {
            Thread var1 = new Thread(var0, "uwu client fullbright light");
            var1.setDaemon(true);
            var1.setPriority(4);
            return var1;
         });
      }

      return worker;
   }

   static long generation() {
      return generation;
   }

   static boolean hasField() {
      return fieldX != Integer.MIN_VALUE;
   }

   static void clear() {
      generation++;
      SNAPS.clear();
      STALE.clear();
      MOVED.clear();
      DONE.clear();
      fieldX = Integer.MIN_VALUE;
      wanted = false;
      c.d var0 = READY.getAndSet(null);
      if (var0 != null) {
         FREE.offer(var0.texels);
      }
   }

   static void tick(class_638 var0, double var1, double var3, double var5, List<k> var7, long var8) {
      if (var7.isEmpty()) {
         if (fieldX != Integer.MIN_VALUE || !SNAPS.isEmpty()) {
            clear();
         }
      } else {
         int var10 = class_4076.method_42615(var1);
         int var11 = class_4076.method_42615(var3);
         int var12 = class_4076.method_42615(var5);
         int var13 = Math.max(Math.min(var11 - 2, var0.method_31597() - 4 + 2), var0.method_32891() - 1);
         int var14 = (var10 - 4) * 16;
         int var15 = var13 * 16;
         int var16 = (var12 - 4) * 16;
         if (var14 != fieldX || var15 != fieldY || var16 != fieldZ) {
            fieldX = var14;
            fieldY = var15;
            fieldZ = var16;
            wanted = true;
            forgetFar();
         }

         c.n var17;
         while ((var17 = DONE.poll()) != null) {
            if (var17.generation == generation) {
               k var18 = var17.lamp;
               if (var18.pendingStamp == var17.stamp) {
                  var18.pendingStamp = -1;
               }

               if (var17.stamp == var18.stamp && var18.gone == 0L) {
                  var18.spread = var17.spread;
                  var18.spreadStamp = var17.stamp;
                  wanted = true;
               }
            }
         }

         long var32 = var8 + 900000L;
         if (!STALE.isEmpty()) {
            LongIterator var19 = STALE.iterator();

            while (var19.hasNext() && System.nanoTime() < var32) {
               long var20 = var19.nextLong();
               var19.remove();
               int var22 = class_4076.method_18686(var20);
               int var23 = class_4076.method_18689(var20);
               int var24 = class_4076.method_18690(var20);
               if (SNAPS.containsKey(var20)) {
                  SNAPS.put(var20, read(var0, var22, var23, var24));
                  wanted = true;
               }

               if (MOVED.remove(var20)) {
                  for (k var26 : var7) {
                     if (var26.gone == 0L && touches(var26, var22, var23, var24)) {
                        var26.stamp++;
                     }
                  }
               }
            }
         }

         int var33 = 0;

         for (k var21 : var7) {
            if (var33 >= 24 || System.nanoTime() > var32) {
               break;
            }

            if (var21.gone == 0L && var21.spreadStamp != var21.stamp && var21.pendingStamp != var21.stamp && nearField(var21)) {
               submitSpread(var0, var21);
               var33++;
            }
         }

         boolean var35 = false;

         for (k var38 : var7) {
            if (z.changing(var38, var8)) {
               var35 = true;
               break;
            }
         }

         if ((wanted || var35) && var8 - lastAssembly >= 125000000L && !ASSEMBLING.get()) {
            c.y[] var37 = new c.y[256];
            int var39 = fieldX >> 4;
            int var40 = fieldY >> 4;
            int var41 = fieldZ >> 4;
            boolean var42 = true;

            for (int var43 = 0; var43 < 4 && var42; var43++) {
               for (int var27 = 0; var27 < 8 && var42; var27++) {
                  for (int var28 = 0; var28 < 8; var28++) {
                     long var29 = class_4076.method_18685(var39 + var28, var40 + var43, var41 + var27);
                     c.y var31 = (c.y)SNAPS.get(var29);
                     if (var31 == null) {
                        if (System.nanoTime() > var32 + 900000L) {
                           var42 = false;
                           break;
                        }

                        var31 = need(var0, var39 + var28, var40 + var43, var41 + var27);
                     }

                     var37[(var43 * 8 + var27) * 8 + var28] = var31;
                  }
               }
            }

            if (var42) {
               ArrayList var44 = new ArrayList();

               for (k var47 : var7) {
                  c.j var49 = var47.spread;
                  float var30 = z.lightOf(var47, var8) * strength(var47);
                  if (var49 != null && var30 > 0.002F) {
                     var44.add(new c.l(var49, var30, var47.street()));
                  }
               }

               wanted = false;
               lastAssembly = var8;
               ASSEMBLING.set(true);
               int var46 = fieldX;
               int var48 = fieldY;
               int var50 = fieldZ;
               long var51 = generation;
               worker().execute(() -> {
                  try {
                     assemble(var46, var48, var50, var37, var44, var51);
                  } catch (Throwable var11x) {
                     qo.LOGGER.error("uwu client fullbright: the light field failed", var11x);
                  } finally {
                     ASSEMBLING.set(false);
                  }
               });
            }
         }
      }
   }

   static String describe(k var0) {
      c.j var1 = var0.spread;
      if (var1 == null) {
         return "no light yet (reaches the field: " + nearField(var0) + ", field at " + fieldX + " " + fieldY + " " + fieldZ + ")";
      } else {
         int var2 = var1.n;
         int var3 = var2 * var2;
         int var4 = 0;
         int var5 = (int)Math.floor(var0.lightX()) - var1.x0;
         int var6 = (int)Math.floor(var0.lightZ()) - var1.z0;
         int[] var7 = new int[var2];
         Arrays.fill(var7, -1);

         for (int var11 : var1.cells) {
            int var12 = var11 >>> 8;
            int var13 = var11 & 0xFF;
            var4 = Math.max(var4, var13);
            if (var12 % var2 == var5 && var12 / var2 % var2 == var6) {
               var7[var12 / var3] = var13;
            }
         }

         StringBuilder var14 = new StringBuilder();

         for (int var15 = var2 - 1; var15 >= 0; var15--) {
            if (var7[var15] >= 0) {
               var14.append(var1.y0 + var15).append('=').append(var7[var15]).append(' ');
            }
         }

         return var1.cells.length + " cells, brightest " + var4 + ", under it " + var14 + "(field at " + fieldX + " " + fieldY + " " + fieldZ + ")";
      }
   }

   private static boolean nearField(k var0) {
      float var1 = reach(var0) + 1.0F;
      return var0.lightX() + var1 >= fieldX
         && var0.lightX() - var1 < fieldX + 128
         && var0.lightY() + var1 >= fieldY
         && var0.lightY() - var1 < fieldY + 64
         && var0.lightZ() + var1 >= fieldZ
         && var0.lightZ() - var1 < fieldZ + 128;
   }

   private static boolean touches(k var0, int var1, int var2, int var3) {
      float var4 = reach(var0) + 1.0F;
      return var0.lightX() + var4 >= var1 * 16
         && var0.lightX() - var4 < var1 * 16 + 16
         && var0.lightY() + var4 >= var2 * 16
         && var0.lightY() - var4 < var2 * 16 + 16
         && var0.lightZ() + var4 >= var3 * 16
         && var0.lightZ() - var4 < var3 * 16 + 16;
   }

   private static void forgetFar() {
      int var0 = (fieldX >> 4) - 2;
      int var1 = (fieldY >> 4) - 2;
      int var2 = (fieldZ >> 4) - 2;
      int var3 = var0 + 8 + 4;
      int var4 = var1 + 4 + 4;
      int var5 = var2 + 8 + 4;
      DROP.clear();
      ObjectIterator var6 = SNAPS.long2ObjectEntrySet().iterator();

      while (var6.hasNext()) {
         Entry var7 = (Entry)var6.next();
         long var8 = var7.getLongKey();
         int var10 = class_4076.method_18686(var8);
         int var11 = class_4076.method_18689(var8);
         int var12 = class_4076.method_18690(var8);
         if (var10 < var0 || var10 >= var3 || var11 < var1 || var11 >= var4 || var12 < var2 || var12 >= var5) {
            DROP.add(var8);
         }
      }

      for (int var13 = 0; var13 < DROP.size(); var13++) {
         SNAPS.remove(DROP.getLong(var13));
      }
   }

   static void blockChanged(int var0, int var1, int var2) {
      long var3 = class_4076.method_18685(var0 >> 4, var1 >> 4, var2 >> 4);
      if (SNAPS.containsKey(var3)) {
         STALE.add(var3);
         MOVED.add(var3);
      }
   }

   static void lightChanged(class_4076 var0) {
      long var1 = var0.method_18694();
      if (SNAPS.containsKey(var1)) {
         STALE.add(var1);
      }
   }

   static void chunkChanged(class_638 var0, int var1, int var2) {
      for (int var3 = var0.method_32891() - 1; var3 <= var0.method_31597() + 1; var3++) {
         long var4 = class_4076.method_18685(var1, var3, var2);
         if (SNAPS.containsKey(var4)) {
            STALE.add(var4);
            MOVED.add(var4);
         }
      }
   }

   static {
      ArrayList<int[]> var0 = new ArrayList<>();

      for (int var1 = -1; var1 <= 1; var1++) {
         for (int var2 = -1; var2 <= 1; var2++) {
            for (int var3 = -1; var3 <= 1; var3++) {
               int var4 = Math.abs(var3) + Math.abs(var1) + Math.abs(var2);
               if (var4 > 0) {
                  var0.add(new int[]{var3, var1, var2, var4 == 1 ? 10 : (var4 == 2 ? 14 : 17)});
               }
            }
         }
      }

      STEPS = var0.toArray(new int[0][]);
      READY = new AtomicReference<>();
      FREE = new ArrayBlockingQueue<>(3);
      ASSEMBLING = new AtomicBoolean();
      fieldX = Integer.MIN_VALUE;
      DROP = new LongArrayList();
   }

   record d(ByteBuffer texels, int x, int y, int z, long generation) {
   }

   static final class j {
      final int x0;
      final int y0;
      final int z0;
      final int n;
      final int[] cells;

      j(int var1, int var2, int var3, int var4, int[] var5) {
         this.x0 = var1;
         this.y0 = var2;
         this.z0 = var3;
         this.n = var4;
         this.cells = var5;
      }
   }

   private record l(c.j spread, float strength, boolean street) {
   }

   private record n(k lamp, int stamp, long generation, c.j spread) {
   }

   static final class y {
      final boolean loaded;
      final class_2841<class_2680> states;
      final class_2804 block;
      final class_2804 sky;
      final int skyFill;
      private byte[] damp;
      private byte[] light;

      y(boolean var1, class_2841<class_2680> var2, class_2804 var3, class_2804 var4, int var5) {
         this.loaded = var1;
         this.states = var2;
         this.block = var3;
         this.sky = var4;
         this.skyFill = var5;
      }

      byte[] damp() {
         byte[] var1 = this.damp;
         if (var1 == null) {
            var1 = new byte[4096];
            if (!this.loaded) {
               Arrays.fill(var1, (byte)15);
            } else if (this.states != null) {
               for (int var2 = 0; var2 < 4096; var2++) {
                  var1[var2] = (byte)Math.min(15, ((class_2680)this.states.method_12321(var2 & 15, var2 >> 8, var2 >> 4 & 15)).method_26193());
               }
            }

            this.damp = var1;
         }

         return var1;
      }

      byte[] light() {
         byte[] var1 = this.light;
         if (var1 == null) {
            var1 = new byte[4096];

            for (int var2 = 0; var2 < 4096; var2++) {
               int var3 = var2 & 15;
               int var4 = var2 >> 8;
               int var5 = var2 >> 4 & 15;
               int var6 = this.block == null ? 0 : this.block.method_12139(var3, var4, var5);
               int var7 = this.sky == null ? this.skyFill : this.sky.method_12139(var3, var4, var5);
               var1[var2] = (byte)(var6 << 4 | var7);
            }

            this.light = var1;
         }

         return var1;
      }
   }
}
