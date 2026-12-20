package dev.uwuclient.k;

import dev.uwuclient.q.s;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class y {
   static final int STRUCTURE_SPAN = 1;
   static final int MAX_CLIQUE_NODES = 28;
   static final int MAX_CLIQUES = 512;
   static final long CLIQUE_BUDGET_NANOS = 1500000L;

   private y() {
   }

   public static long key(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   public static int keyX(long var0) {
      return (int)var0;
   }

   public static int keyZ(long var0) {
      return (int)(var0 >>> 32);
   }

   public static y.l analyze(List<y.x> var0, Set<Long> var1, int var2, boolean var3, int var4) {
      ArrayList<y.x> var5 = new ArrayList();
      ArrayList var6 = new ArrayList();

      for (y.x var8 : var0) {
         (var8.grown() ? var5 : var6).add(var8);
      }

      if (var5.isEmpty()) {
         return new y.l(List.of(), var2);
      } else if (var3) {
         return dev.uwuclient.k.i.areas(var5, var6, var1, var2, var4);
      } else {
         ArrayList var12 = new ArrayList();
         HashSet<dev.uwuclient.q.s.t> var13 = new HashSet<>();
         HashSet<y.x> var9 = new HashSet<>();

         for (List var11 : groups(var5, var2)) {
            if (area(var11, var6, var2, var12, var13)) {
               var9.addAll(var11);
            }
         }

         for (y.x var15 : var5) {
            if (!var9.contains(var15)) {
               area(List.of(var15), var6, var2, var12, var13);
            }
         }

         return new y.l(List.copyOf(var12), var2);
      }
   }

   private static boolean area(List<y.x> var0, List<y.x> var1, int var2, List<y.q> var3, Set<s.t> var4) {
      ArrayList var5 = new ArrayList();
      boolean var6 = cut(overlap(var0, var2), var0, var1, var2, var5, var4);
      if (!var5.isEmpty()) {
         var3.add(new y.q(List.copyOf(var5), sources(var0)));
      }

      return var6;
   }

   static int sources(List<y.x> var0) {
      int var1 = 0;

      for (y.x var3 : var0) {
         var1 |= var3.source().bit();
      }

      return var1;
   }

   static List<y.x> pool(y.i var0, Iterable<Long> var1) {
      ArrayList<y.x> var2 = new ArrayList<>();
      LinkedHashSet<Long> var3 = new LinkedHashSet<>();
      var1.forEach(var3::add);
      HashSet<Long> var4 = new HashSet<>();

      for (long var6 : var3) {
         if (var4.add(var6)) {
            ArrayDeque<Long> var8 = new ArrayDeque<>();
            var8.add(var6);
            ArrayList var9 = new ArrayList();
            int var10 = keyX(var6);
            int var11 = var10;
            int var12 = keyZ(var6);
            int var13 = var12;

            while (!var8.isEmpty()) {
               long var14 = (Long)var8.poll();
               var9.add(var14);
               int var16 = keyX(var14);
               int var17 = keyZ(var14);
               var10 = Math.min(var10, var16);
               var11 = Math.max(var11, var16);
               var12 = Math.min(var12, var17);
               var13 = Math.max(var13, var17);

               for (int var18 = -1; var18 <= 1; var18++) {
                  for (int var19 = -1; var19 <= 1; var19++) {
                     int var20 = var16 + var18;
                     int var21 = var17 + var19;
                     long var22 = key(var20, var21);
                     if (var3.contains(var22)
                        && !var4.contains(var22)
                        && Math.max(var11, var20) - Math.min(var10, var20) <= 1
                        && Math.max(var13, var21) - Math.min(var12, var21) <= 1) {
                        var4.add(var22);
                        var8.add(var22);
                     }
                  }
               }
            }

            var2.add(y.x.at(var0, (int)Math.round((var10 + var11) / 2.0), (int)Math.round((var12 + var13) / 2.0), var9));
         }
      }

      return var2;
   }

   static List<List<y.x>> groups(List<y.x> var0, int var1) {
      ArrayList<List<y.x>> var2 = new ArrayList<>();
      int var3 = var0.size();
      ArrayList<Set<Integer>> var4 = new ArrayList<>();
      boolean var5 = false;
      if (var3 > 1 && var3 <= 28) {
         boolean[][] var6 = new boolean[var3][var3];

         for (int var7 = 0; var7 < var3; var7++) {
            for (int var8 = var7 + 1; var8 < var3; var8++) {
               var6[var7][var8] = var6[var8][var7] = meet((y.x)var0.get(var7), (y.x)var0.get(var8), var1);
            }
         }

         HashSet<Integer> var13 = new HashSet<>();

         for (int var16 = 0; var16 < var3; var16++) {
            var13.add(var16);
         }

         var5 = bronKerbosch(new HashSet<Integer>(), var13, new HashSet<Integer>(), var6, var4, System.nanoTime() + 1500000L);
      }

      HashSet<Integer> var12 = new HashSet<>();
      if (var5) {
         for (Set<Integer> var17 : var4) {
            if (var17.size() >= 2) {
               ArrayList<y.x> var9 = new ArrayList<>();

               for (int var11 : var17) {
                  var9.add((y.x)var0.get(var11));
               }

               var2.add(var9);
               var12.addAll(var17);
            }
         }
      }

      for (int var15 = 0; var15 < var3; var15++) {
         if (!var12.contains(var15)) {
            var2.add(List.of((y.x)var0.get(var15)));
         }
      }

      return var2;
   }

   private static boolean meet(y.x var0, y.x var1, int var2) {
      int[] var3 = overlap(List.of(var0, var1), var2);
      if (var3[0] <= var3[2] && var3[1] <= var3[3]) {
         y.x var4 = var0.spot() != null ? var0 : var1;
         if (var4.spot() == null) {
            return true;
         } else {
            for (long var6 : var4.spot()) {
               int var8 = keyX(var6);
               int var9 = keyZ(var6);
               if (var8 >= var3[0] && var8 <= var3[2] && var9 >= var3[1] && var9 <= var3[3] && var0.allows(var8, var9) && var1.allows(var8, var9)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   private static int[] overlap(List<y.x> var0, int var1) {
      int[] var2 = new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};

      for (y.x var4 : var0) {
         int[] var5 = var4.box(var1);
         var2[0] = Math.max(var2[0], var5[0]);
         var2[1] = Math.max(var2[1], var5[1]);
         var2[2] = Math.min(var2[2], var5[2]);
         var2[3] = Math.min(var2[3], var5[3]);
      }

      return var2;
   }

   static boolean bronKerbosch(Set<Integer> var0, Set<Integer> var1, Set<Integer> var2, boolean[][] var3, List<Set<Integer>> var4, long var5) {
      if (var4.size() < 512 && System.nanoTime() < var5) {
         if (var1.isEmpty() && var2.isEmpty()) {
            if (!var0.isEmpty()) {
               var4.add(new HashSet(var0));
            }

            return true;
         } else {
            int var7 = -1;
            int var8 = -1;

            for (int var10 : var1) {
               int var11 = 0;

               for (int var13 : var1) {
                  if (var3[var10][var13]) {
                     var11++;
                  }
               }

               if (var11 > var8) {
                  var8 = var11;
                  var7 = var10;
               }
            }

            for (int var19 : var2) {
               int var22 = 0;

               for (int var27 : var1) {
                  if (var3[var19][var27]) {
                     var22++;
                  }
               }

               if (var22 > var8) {
                  var8 = var22;
                  var7 = var19;
               }
            }

            ArrayList<Integer> var18 = new ArrayList<>();

            for (int var23 : var1) {
               if (var7 < 0 || !var3[var7][var23]) {
                  var18.add(var23);
               }
            }

            for (int var24 : var18) {
               if (var1.contains(var24)) {
                  HashSet var26 = new HashSet(var0);
                  var26.add(var24);
                  HashSet var28 = new HashSet();

                  for (int var15 : var1) {
                     if (var3[var24][var15]) {
                        var28.add(var15);
                     }
                  }

                  HashSet var29 = new HashSet();

                  for (int var16 : var2) {
                     if (var3[var24][var16]) {
                        var29.add(var16);
                     }
                  }

                  if (!bronKerbosch(var26, var28, var29, var3, var4, var5)) {
                     return false;
                  }

                  var1.remove(var24);
                  var2.add(var24);
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static boolean cut(int[] var0, List<y.x> var1, List<y.x> var2, int var3, List<s.t> var4, Set<s.t> var5) {
      int var6 = var0[0];
      int var7 = var0[1];
      int var8 = var0[2];
      int var9 = var0[3];
      int var10 = var8 - var6 + 1;
      int var11 = var9 - var7 + 1;
      if (var10 > 0 && var11 > 0) {
         ArrayList var12 = new ArrayList();
         boolean var13 = false;

         for (y.x var15 : var1) {
            if (var15.spot() != null) {
               var12.add(var15);
            }

            var13 |= var15.stayed();
         }

         ArrayList var26 = new ArrayList();
         if (var13) {
            for (y.x var16 : var2) {
               int[] var17 = var16.ruledOut(var3);
               if (var17[0] <= var17[2] && var17[1] <= var17[3] && var17[0] <= var8 && var17[2] >= var6 && var17[1] <= var9 && var17[3] >= var7) {
                  var26.add(var17);
               }
            }
         }

         if (var26.isEmpty() && var12.isEmpty()) {
            emit(var4, var5, var6, var7, var8, var9);
            return true;
         } else {
            boolean[][] var28 = new boolean[var10][var11];
            int var29 = 0;
            int var30 = 0;

            for (int var18 = 0; var18 < 2 && var30 == 0; var18++) {
               for (int var19 = 0; var19 < var10; var19++) {
                  for (int var20 = 0; var20 < var11; var20++) {
                     int var21 = var6 + var19;
                     int var22 = var7 + var20;
                     boolean var23 = true;

                     for (int var24 = 0; var23 && var24 < var12.size(); var24++) {
                        var23 = ((y.x)var12.get(var24)).allows(var21, var22);
                     }

                     var29 += var23 ? 1 : 0;

                     for (int var39 = 0; var23 && var18 == 0 && var39 < var26.size(); var39++) {
                        int[] var25 = (int[])var26.get(var39);
                        var23 = var21 < var25[0] || var21 > var25[2] || var22 < var25[1] || var22 > var25[3];
                     }

                     var28[var19][var20] = var23;
                     var30 += var23 ? 1 : 0;
                  }
               }

               if (var29 == 0) {
                  return false;
               }
            }

            for (int var31 = 0; var31 < var11; var31++) {
               for (int var32 = 0; var32 < var10; var32++) {
                  if (var28[var32][var31]) {
                     int var33 = 0;

                     while (var32 + var33 < var10 && var28[var32 + var33][var31]) {
                        var33++;
                     }

                     int var34;
                     for (var34 = 1; var31 + var34 < var11; var34++) {
                        boolean var35 = true;

                        for (int var37 = 0; var37 < var33; var37++) {
                           if (!var28[var32 + var37][var31 + var34]) {
                              var35 = false;
                              break;
                           }
                        }

                        if (!var35) {
                           break;
                        }
                     }

                     for (int var36 = 0; var36 < var34; var36++) {
                        for (int var38 = 0; var38 < var33; var38++) {
                           var28[var32 + var38][var31 + var36] = false;
                        }
                     }

                     emit(var4, var5, var6 + var32, var7 + var31, var6 + var32 + var33 - 1, var7 + var31 + var34 - 1);
                  }
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static void emit(List<s.t> var0, Set<s.t> var1, int var2, int var3, int var4, int var5) {
      s.t var6 = new s.t(var2, var3, var4, var5);
      if (var1.add(var6)) {
         var0.add(var6);
      }
   }

   public static enum i {
      GEODE,
      PLANTS,
      SIGN,
      EMPTIED;

      int bit() {
         return 1 << this.ordinal();
      }
   }

   public record l(List<y.q> areas, int radius) {
      public List<s.t> regions() {
         return this.rects(null);
      }

      public List<s.t> regions(boolean var1) {
         return this.rects(var1);
      }

      private List<s.t> rects(Boolean var1) {
         ArrayList var2 = new ArrayList();

         for (y.q var4 : this.areas) {
            if (var1 == null || var4.strong() == var1) {
               for (s.t var6 : var4.rects()) {
                  if (!var2.contains(var6)) {
                     var2.add(var6);
                  }
               }
            }
         }

         return var2;
      }
   }

   public record q(List<s.t> rects, int sources) {
      public boolean minedOnly() {
         return this.sources == y.i.EMPTIED.bit();
      }

      public boolean strong() {
         return Integer.bitCount(this.sources) > 1;
      }
   }

   public record x(y.i source, int centerX, int centerZ, List<Long> chunks, boolean grown, int[] span, Set<Long> spot) {
      static y.x at(y.i var0, int var1, int var2, List<Long> var3) {
         return new y.x(var0, var1, var2, var3, true, new int[]{var1, var2, var1, var2}, null);
      }

      static y.x geode(y.i var0, int var1, int var2, List<Long> var3, boolean var4) {
         return new y.x(var0, var1, var2, var3, var4, spanOf(var3), null);
      }

      static y.x plants(dev.uwuclient.k.x.f var0) {
         return new y.x(y.i.PLANTS, var0.x(), var0.z(), var0.plants(), true, spanOf(var0.cells()), var0.cells());
      }

      private static int[] spanOf(Iterable<Long> var0) {
         int[] var1 = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE};

         for (long var3 : var0) {
            var1[0] = Math.min(var1[0], y.keyX(var3));
            var1[1] = Math.min(var1[1], y.keyZ(var3));
            var1[2] = Math.max(var1[2], y.keyX(var3));
            var1[3] = Math.max(var1[3], y.keyZ(var3));
         }

         return var1;
      }

      int[] box(int var1) {
         if (this.spot != null) {
            return new int[]{
               Math.max(this.span[0], this.centerX - var1),
               Math.max(this.span[1], this.centerZ - var1),
               Math.min(this.span[2], this.centerX + var1),
               Math.min(this.span[3], this.centerZ + var1)
            };
         } else {
            int var2 = this.source == y.i.EMPTIED ? 0 : var1;
            return new int[]{this.span[0] - var2, this.span[1] - var2, this.span[2] + var2, this.span[3] + var2};
         }
      }

      int[] ruledOut(int var1) {
         return new int[]{this.span[2] - var1, this.span[3] - var1, this.span[0] + var1, this.span[1] + var1};
      }

      boolean stayed() {
         return this.source == y.i.GEODE || this.source == y.i.SIGN;
      }

      boolean allows(int var1, int var2) {
         return this.spot == null || this.spot.contains(y.key(var1, var2));
      }
   }
}