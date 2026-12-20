package dev.uwuclient.k;

import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongListIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.LongConsumer;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class n {
   private static final int LINK = 2;
   static final int MIN_BODY = 12;
   static final int REACH = 2;
   private static final int HIDDEN_LINK = 6;
   private static final int HIDDEN_SPAN = 16;
   static final int MIN_GROWN_CRYSTALS = 5;
   static final double GROWN_SHARE = 0.3;
   static final double TICKING_SHARE = 0.65;
   static final int MIN_TICKING_BUDS = 10;
   static final int MIN_UNGROWN_FACES = 8;
   static final double UNGROWN_SHARE = 0.12;
   static final double BUDDING_SHARE = 0.083;
   static final int MIN_EMPTIED_BUDDING = 16;
   static final int MIN_EMPTIED_FACES = 280;
   static final double EMPTIED_READABLE = 0.9;
   private static final int LAMP_LIGHT = 10;
   private static final class_2350[] DIRECTIONS = (class_2350[])((class_2350[])EnumValues.values(class_2350.class));

   private n() {
   }

   static List<n.q> assemble(Map<Long, h.x> var0) {
      LongArrayList var1 = new LongArrayList();
      LongOpenHashSet var2 = new LongOpenHashSet();
      LongArrayList var3 = new LongArrayList();
      ArrayList var4 = new ArrayList();
      LongArrayList var5 = new LongArrayList();
      LongOpenHashSet var6 = new LongOpenHashSet();

      for (h.x var8 : var0.values()) {
         var1.addElements(var1.size(), var8.body());

         for (long var12 : var8.budding()) {
            var2.add(var12);
         }

         for (int var28 = 0; var28 < var8.crystals().length; var28++) {
            if (var6.add(var8.crystals()[var28])) {
               var3.add(var8.crystals()[var28]);
               var4.add(var8.kinds()[var28]);
            }
         }

         var5.addElements(var5.size(), var8.buds());
      }

      ArrayList<n.q> var26 = new ArrayList();
      int[] var27 = groups(var1.toLongArray(), 2);
      int var29 = 0;

      for (int var13 : var27) {
         var29 = Math.max(var29, var13 + 1);
      }

      LongArrayList[] var31 = new LongArrayList[var29];

      for (int var33 = 0; var33 < var27.length; var33++) {
         if (var31[var27[var33]] == null) {
            var31[var27[var33]] = new LongArrayList();
         }

         var31[var27[var33]].add(var1.getLong(var33));
      }

      ArrayList var34 = new ArrayList();

      for (LongArrayList var15 : var31) {
         if (var15 != null && var15.size() >= 12) {
            var34.add(var15.toLongArray());
         }
      }

      int[][] var37 = new int[var34.size()][];

      for (int var39 = 0; var39 < var34.size(); var39++) {
         var37[var39] = box((long[])var34.get(var39));
      }

      ArrayList var40 = new ArrayList();
      ArrayList var41 = new ArrayList();
      ArrayList var42 = new ArrayList();

      for (int var16 = 0; var16 < var34.size(); var16++) {
         var40.add(new LongArrayList());
         var41.add(new ArrayList());
         var42.add(new LongArrayList());
      }

      LongArrayList var43 = new LongArrayList();
      ArrayList var17 = new ArrayList();

      for (int var18 = 0; var18 < var3.size(); var18++) {
         int var19 = owner(var37, var3.getLong(var18));
         if (var19 >= 0) {
            ((LongArrayList)var40.get(var19)).add(var3.getLong(var18));
            ((List)var41.get(var19)).add((Byte)var4.get(var18));
         } else {
            var43.add(var3.getLong(var18));
            var17.add((Byte)var4.get(var18));
         }
      }

      LongListIterator var44 = var5.iterator();

      while (var44.hasNext()) {
         long var47 = (Long)var44.next();
         int var21 = owner(var37, var47);
         if (var21 >= 0) {
            ((LongArrayList)var42.get(var21)).add(var47);
         }
      }

      for (int var45 = 0; var45 < var34.size(); var45++) {
         LongOpenHashSet var48 = new LongOpenHashSet();

         for (long var23 : (long[])var34.get(var45)) {
            if (var2.contains(var23)) {
               var48.add(var23);
            }
         }

         var26.add(
            new n.q(
               false,
               (long[])var34.get(var45),
               var48,
               ((LongArrayList)var40.get(var45)).toLongArray(),
               bytes((List<Byte>)var41.get(var45)),
               ((LongArrayList)var42.get(var45)).toLongArray()
            )
         );
      }

      long[] var46 = var43.toLongArray();
      int[] var49 = groups(var46, 6);
      Long2ObjectOpenHashMap var50 = new Long2ObjectOpenHashMap();
      Long2ObjectOpenHashMap var52 = new Long2ObjectOpenHashMap();

      for (int var53 = 0; var53 < var46.length; var53++) {
         ((LongArrayList)var50.computeIfAbsent(var49[var53], var0x -> new LongArrayList())).add(var46[var53]);
         ((List)var52.computeIfAbsent(var49[var53], var0x -> new ArrayList())).add((Byte)var17.get(var53));
      }

      ObjectIterator var54 = var50.long2ObjectEntrySet().iterator();

      while (var54.hasNext()) {
         Entry var56 = (Entry)var54.next();
         long[] var24 = ((LongArrayList)var56.getValue()).toLongArray();
         int[] var25 = box(var24);
         if (var25[3] - var25[0] < 16 && var25[4] - var25[1] < 16 && var25[5] - var25[2] < 16) {
            var26.add(new n.q(true, new long[0], new LongOpenHashSet(), var24, bytes((List<Byte>)var52.get(var56.getLongKey())), new long[0]));
         }
      }

      for (n.q var57 : var26) {
         var57.forEachChunk(var2x -> {
            h.x var4x = (h.x)var0.get(var2x);
            if (var4x == null) {
               var57.complete = false;
               var57.epoch = Long.MIN_VALUE;
            } else {
               var57.complete = var57.complete & var4x.complete();
               var57.epoch = Math.min(var57.epoch, var4x.tick());
            }
         });
      }

      return var26;
   }

   static void judge(n.q var0, class_638 var1, k var2, int var3) {
      int var4 = var0.crystals.length;
      if (var0.hidden) {
         int var31 = 0;
         int var33 = 0;
         int var35 = 0;
         LongOpenHashSet var37 = new LongOpenHashSet();

         for (long var43 : var0.crystals) {
            var37.add(class_2338.method_10071(var43));
         }

         var31 = var0.maxX - var0.minX;
         var33 = var0.maxY - var0.minY;
         var35 = var0.maxZ - var0.minZ;
         boolean var39 = var31 >= 2 && var33 >= 2 && var35 >= 2 && var37.size() >= 3;
         var0.verdict = var4 >= var3 && var39 ? n.t.GROWN : n.t.UNKNOWN;
      } else {
         class_2339 var5 = new class_2339();
         int var6 = 0;
         int var7 = 0;
         int var8 = 0;
         int var9 = 0;
         int var10 = 0;
         boolean var11 = false;

         for (long var15 : var0.body) {
            int var17 = class_2338.method_10061(var15);
            int var18 = class_2338.method_10071(var15);
            int var19 = class_2338.method_10083(var15);
            boolean var20 = var0.budding.contains(var15);
            boolean var21 = false;

            for (class_2350 var25 : DIRECTIONS) {
               int var26 = var17 + var25.method_10148();
               int var27 = var18 + var25.method_10164();
               int var28 = var19 + var25.method_10165();
               class_2680 var29 = var1.method_8320(var5.method_10103(var26, var27, var28));
               if (h.OPEN.test(var29)) {
                  var6++;
                  var21 = true;
                  if (var20) {
                     var7++;
                  }

                  int var30 = var2.get(var26, var27, var28);
                  var11 = var11 || var30 > 0 && var30 < 10 && starts(var2, var26, var27, var28, var30);
                  if (!var29.method_26215() && !var29.method_27852(class_2246.field_10382) || var30 != -1) {
                     var8++;
                     if (var20) {
                        var9++;
                     }
                  }
               }
            }

            var10 += var21 && var20 ? 1 : 0;
         }

         var0.faces = var6;
         var0.buddingFaces = var7;
         var0.readable = var8;
         var0.buddingReadable = var9;
         var0.buddingOpen = var10;
         var0.bare = var4 == 0 && var0.buds.length == 0 && !var11;
         var0.sizeable = var0.complete && var8 >= 0.9 * var6 && (var0.budding.size() >= 3 ? var10 >= 16 : var6 >= 280);
         double var42 = var0.exposure();
         int var44 = var0.buds.length + seen(var0);
         boolean var45 = var4 >= var3
            || var4 >= Math.max(5, (var3 + 2) / 3) && var4 >= 0.3 * var42
            || var0.budding.size() >= 3 && var44 >= 10 && var44 >= 0.65 * var7;
         if (var45) {
            var0.verdict = n.t.GROWN;
         } else if (var0.bare && var0.sizeable) {
            var0.verdict = n.t.EMPTIED;
         } else if (var0.complete && var42 >= 8.0 && var4 <= 0.12 * var42) {
            var0.verdict = n.t.UNGROWN;
         } else {
            var0.verdict = n.t.UNKNOWN;
         }
      }
   }

   private static boolean starts(k var0, int var1, int var2, int var3, int var4) {
      for (class_2350 var8 : DIRECTIONS) {
         int var9 = var0.get(var1 + var8.method_10148(), var2 + var8.method_10164(), var3 + var8.method_10165());
         if (var9 != -1 && var9 > var4) {
            return false;
         }
      }

      return true;
   }

   private static int seen(n.q var0) {
      int var1 = 0;

      for (byte var5 : var0.kinds) {
         if (var5 == 0) {
            var1++;
         }
      }

      return var1;
   }

   private static int owner(int[][] var0, long var1) {
      int var3 = class_2338.method_10061(var1);
      int var4 = class_2338.method_10071(var1);
      int var5 = class_2338.method_10083(var1);
      int var6 = -1;
      long var7 = Long.MAX_VALUE;

      for (int var9 = 0; var9 < var0.length; var9++) {
         int[] var10 = var0[var9];
         if (var3 >= var10[0] - 2 && var3 <= var10[3] + 2 && var4 >= var10[1] - 2 && var4 <= var10[4] + 2 && var5 >= var10[2] - 2 && var5 <= var10[5] + 2) {
            long var11 = var3 - (var10[0] + var10[3]) / 2;
            long var13 = var4 - (var10[1] + var10[4]) / 2;
            long var15 = var5 - (var10[2] + var10[5]) / 2;
            long var17 = var11 * var11 + var13 * var13 + var15 * var15;
            if (var17 < var7) {
               var7 = var17;
               var6 = var9;
            }
         }
      }

      return var6;
   }

   private static int[] box(long[] var0) {
      int[] var1 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};

      for (long var5 : var0) {
         int var7 = class_2338.method_10061(var5);
         int var8 = class_2338.method_10071(var5);
         int var9 = class_2338.method_10083(var5);
         var1[0] = Math.min(var1[0], var7);
         var1[1] = Math.min(var1[1], var8);
         var1[2] = Math.min(var1[2], var9);
         var1[3] = Math.max(var1[3], var7);
         var1[4] = Math.max(var1[4], var8);
         var1[5] = Math.max(var1[5], var9);
      }

      return var1;
   }

   static int[] groups(long[] var0, int var1) {
      int var2 = var0.length;
      int[] var3 = new int[var2];
      int[] var4 = new int[var2];
      int var5 = Math.max(1, var1);
      Long2IntOpenHashMap var6 = new Long2IntOpenHashMap(Math.max(16, var2 / 4));
      var6.defaultReturnValue(-1);
      int[] var7 = new int[var2];
      int var8 = 0;

      for (int var9 = 0; var9 < var2; var9++) {
         long var10 = var0[var9];
         long var12 = bucket(
            Math.floorDiv(class_2338.method_10061(var10), var5),
            Math.floorDiv(class_2338.method_10071(var10), var5),
            Math.floorDiv(class_2338.method_10083(var10), var5)
         );
         int var14 = var6.putIfAbsent(var12, var9);
         if (var14 < 0) {
            var3[var9] = var9;
            var4[var9] = -1;
            var7[var8++] = var9;
         } else {
            var3[var9] = var14;
            var4[var9] = var4[var14];
            var4[var14] = var9;
         }
      }

      for (int var18 = 0; var18 < var8; var18++) {
         int var20 = var7[var18];
         long var11 = var0[var20];
         int var13 = Math.floorDiv(class_2338.method_10061(var11), var5);
         int var25 = Math.floorDiv(class_2338.method_10071(var11), var5);
         int var15 = Math.floorDiv(class_2338.method_10083(var11), var5);

         for (int var16 = 14; var16 < 27; var16++) {
            int var17 = var6.get(bucket(var13 + var16 / 9 - 1, var25 + var16 / 3 % 3 - 1, var15 + var16 % 3 - 1));
            if (var17 >= 0 && find(var3, var20) != find(var3, var17) && near(var0, var4, var20, var17, var1)) {
               union(var3, var20, var17);
            }
         }
      }

      int[] var19 = new int[var2];
      int[] var21 = new int[var2];
      Arrays.fill(var21, -1);
      int var22 = 0;

      for (int var23 = 0; var23 < var2; var23++) {
         int var24 = find(var3, var23);
         if (var21[var24] < 0) {
            var21[var24] = var22++;
         }

         var19[var23] = var21[var24];
      }

      return var19;
   }

   private static boolean near(long[] var0, int[] var1, int var2, int var3, int var4) {
      int var5 = var2;

      while (var5 >= 0) {
         int var6 = class_2338.method_10061(var0[var5]);
         int var7 = class_2338.method_10071(var0[var5]);
         int var8 = class_2338.method_10083(var0[var5]);

         for (int var9 = var3; var9 >= 0; var9 = var1[var9]) {
            long var10 = var0[var9];
            if (Math.abs(class_2338.method_10061(var10) - var6) <= var4
               && Math.abs(class_2338.method_10071(var10) - var7) <= var4
               && Math.abs(class_2338.method_10083(var10) - var8) <= var4) {
               return true;
            }
         }

         var5 = var1[var5];
      }

      return false;
   }

   private static long bucket(int var0, int var1, int var2) {
      return (long)(var0 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var1 & 4095;
   }

   private static int find(int[] var0, int var1) {
      while (var0[var1] != var1) {
         var0[var1] = var0[var0[var1]];
         var1 = var0[var1];
      }

      return var1;
   }

   private static void union(int[] var0, int var1, int var2) {
      int var3 = find(var0, var1);
      int var4 = find(var0, var2);
      if (var3 != var4) {
         var0[var3] = var4;
      }
   }

   private static byte[] bytes(List<Byte> var0) {
      byte[] var1 = new byte[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = (Byte)var0.get(var2);
      }

      return var1;
   }

   static final class q {
      final boolean hidden;
      final long[] body;
      final LongOpenHashSet budding;
      final long[] crystals;
      final byte[] kinds;
      final long[] buds;
      final int minX;
      final int minY;
      final int minZ;
      final int maxX;
      final int maxY;
      final int maxZ;
      final int centerX;
      final int centerY;
      final int centerZ;
      long epoch = Long.MAX_VALUE;
      boolean complete = true;
      int faces;
      int buddingFaces;
      int readable;
      int buddingReadable;
      int buddingOpen;
      boolean bare;
      boolean sizeable;
      n.t verdict = n.t.UNKNOWN;

      q(boolean var1, long[] var2, LongOpenHashSet var3, long[] var4, byte[] var5, long[] var6) {
         this.hidden = var1;
         this.body = var2;
         this.budding = var3;
         this.crystals = var4;
         this.kinds = var5;
         this.buds = var6;
         long[] var7 = var1 ? var4 : var2;
         int var8 = Integer.MAX_VALUE;
         int var9 = Integer.MAX_VALUE;
         int var10 = Integer.MAX_VALUE;
         int var11 = Integer.MIN_VALUE;
         int var12 = Integer.MIN_VALUE;
         int var13 = Integer.MIN_VALUE;
         long var14 = 0L;
         long var16 = 0L;
         long var18 = 0L;

         for (long var23 : var7) {
            int var25 = class_2338.method_10061(var23);
            int var26 = class_2338.method_10071(var23);
            int var27 = class_2338.method_10083(var23);
            var8 = Math.min(var8, var25);
            var9 = Math.min(var9, var26);
            var10 = Math.min(var10, var27);
            var11 = Math.max(var11, var25);
            var12 = Math.max(var12, var26);
            var13 = Math.max(var13, var27);
            var14 += var25;
            var16 += var26;
            var18 += var27;
         }

         this.minX = var8;
         this.minY = var9;
         this.minZ = var10;
         this.maxX = var11;
         this.maxY = var12;
         this.maxZ = var13;
         int var28 = Math.max(1, var7.length);
         this.centerX = (int)Math.floorDiv(var14, var28);
         this.centerY = (int)Math.floorDiv(var16, var28);
         this.centerZ = (int)Math.floorDiv(var18, var28);
      }

      int crystalCount() {
         return this.crystals.length;
      }

      double exposure() {
         return this.budding.size() >= 3 ? this.buddingReadable : this.readable * 0.083;
      }

      long[] growthChunks() {
         LongOpenHashSet var1 = new LongOpenHashSet();

         for (long var5 : this.crystals) {
            int var7 = class_2338.method_10061(var5);
            int var8 = class_2338.method_10083(var5);

            for (int var9 = -1; var9 <= 1; var9++) {
               for (int var10 = -1; var10 <= 1; var10++) {
                  if (var9 == 0 || var10 == 0) {
                     var1.add(y.key(var7 + var9 >> 4, var8 + var10 >> 4));
                  }
               }
            }
         }

         return var1.toLongArray();
      }

      long[] bodyChunks() {
         LongOpenHashSet var1 = new LongOpenHashSet();

         for (long var5 : this.body) {
            var1.add(y.key(class_2338.method_10061(var5) >> 4, class_2338.method_10083(var5) >> 4));
         }

         return var1.toLongArray();
      }

      void forEachChunk(LongConsumer var1) {
         for (int var2 = this.minX - 2 - 1 >> 4; var2 <= this.maxX + 2 + 1 >> 4; var2++) {
            for (int var3 = this.minZ - 2 - 1 >> 4; var3 <= this.maxZ + 2 + 1 >> 4; var3++) {
               var1.accept(y.key(var2, var3));
            }
         }
      }

      @Override
      public String toString() {
         return (this.hidden ? "hidden" : "geode")
            + " "
            + this.centerX
            + ","
            + this.centerY
            + ","
            + this.centerZ
            + " "
            + this.verdict
            + " crystals="
            + this.crystals.length
            + " body="
            + this.body.length
            + " budding="
            + this.budding.size()
            + " buds="
            + this.buds.length
            + " faces="
            + this.faces
            + " buddingFaces="
            + this.buddingFaces
            + " readable="
            + this.readable
            + " buddingReadable="
            + this.buddingReadable
            + " buddingOpen="
            + this.buddingOpen
            + " bare="
            + this.bare
            + " sizeable="
            + this.sizeable
            + " complete="
            + this.complete;
      }
   }

   static enum t {
      GROWN,
      UNGROWN,
      EMPTIED,
      UNKNOWN;
   }
}