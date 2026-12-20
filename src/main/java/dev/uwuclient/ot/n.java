package dev.uwuclient.ot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.SplittableRandom;
import java.util.Map.Entry;

public final class n {
   static final int MIN_MOBS = 12;
   static final double MIN_RHO = 0.8;
   static final int SAMPLES = 64;
   static final double KEEP = 0.9;
   static final double MAX_SPREAD = 6.0;
   static final double NEAR_BEST = 0.03;
   static final int NEAR = 6;
   static final int PAD = 1;
   static final int EDGE = 2;
   static final int MAX_CELLS = 200;
   static final int MAX_MOBS = 160;
   static final long GAP_FLOOR = 30000L;
   static final double GAP_SECONDS = 30.0;
   private static final int STEP = 3;
   private static final int ROUGH_BEST = 3;

   private n() {
   }

   public static n.d find(List<n.g> var0, double var1, int var3, boolean var4) {
      List var5 = largestWave(var0, var1);
      if (var5.size() < 12) {
         return null;
      } else {
         if (var5.size() > 160) {
            var5 = thin(var5, 160);
         }

         n.p var6 = n.p.of(var5, var3, var4);
         if (var6 == null) {
            return null;
         } else {
            n.q var7 = new n.q(var5);
            int var8 = var5.size();
            int[] var9 = new int[var8];
            int var10 = 0;

            while (var10 < var8) {
               var9[var10] = var10++;
            }

            var7.ranks(var9);
            long var33 = var7.search(var6);
            if (var33 == Long.MIN_VALUE) {
               return null;
            } else {
               int var12 = var6.minX + (int)(var33 >> 32);
               int var13 = var6.minZ + (int)var33;
               double var14 = var7.rho(var12, var13);
               if (!(var14 < 0.8) && var6.inside(var12, var13, 2)) {
                  boolean[] var16 = new boolean[var6.w * var6.h];

                  for (int var17 = -6; var17 <= 6; var17++) {
                     for (int var18 = -6; var18 <= 6; var18++) {
                        int var19 = var12 + var18;
                        int var20 = var13 + var17;
                        if (var6.ok(var19, var20) && var7.rho(var19, var20) >= var14 - 0.03) {
                           var16[var6.index(var19, var20)] = true;
                        }
                     }
                  }

                  SplittableRandom var34 = new SplittableRandom(seed(var5));
                  HashMap<Long, Integer> var35 = new HashMap<>();
                  int[] var36 = new int[var8];

                  for (int var37 = 0; var37 < 64; var37++) {
                     for (int var21 = 0; var21 < var8; var21++) {
                        var36[var21] = var34.nextInt(var8);
                     }

                     var7.ranks(var36);
                     long var39 = var7.search(var6);
                     if (var39 != Long.MIN_VALUE) {
                        var35.merge(var39, 1, Integer::sum);
                     }
                  }

                  ArrayList<Entry<Long, Integer>> var38 = new ArrayList<>(var35.entrySet());
                  var38.sort(Entry.<Long, Integer>comparingByValue().reversed().thenComparing(Entry.comparingByKey()));
                  int var40 = 0;
                  double var22 = 0.0;

                  for (Entry<Long, Integer> var25 : var38) {
                     if (var40 >= 57.6) {
                        break;
                     }

                     int var26 = var6.minX + (int)((Long)var25.getKey() >> 32);
                     int var27 = var6.minZ + (int)((Long)var25.getKey()).longValue();
                     var22 = Math.max(var22, Math.hypot(var26 - var12, var27 - var13));
                     var16[var6.index(var26, var27)] = true;
                     var40 += var25.getValue();
                  }

                  if (var22 > 6.0) {
                     return null;
                  } else {
                     boolean[] var41 = new boolean[var16.length];
                     int var42 = 0;

                     for (int var43 = 0; var43 < var6.h; var43++) {
                        for (int var45 = 0; var45 < var6.w; var45++) {
                           if (var6.ok[var43 * var6.w + var45]) {
                              boolean var28 = false;

                              for (int var29 = -1; var29 <= 1 && !var28; var29++) {
                                 for (int var30 = -1; var30 <= 1 && !var28; var30++) {
                                    int var31 = var45 + var30;
                                    int var32 = var43 + var29;
                                    var28 = var31 >= 0 && var32 >= 0 && var31 < var6.w && var32 < var6.h && var16[var32 * var6.w + var31];
                                 }
                              }

                              if (var28) {
                                 var41[var43 * var6.w + var45] = true;
                                 var42++;
                              }
                           }
                        }
                     }

                     if (var42 != 0 && var42 <= 200) {
                        List var44 = f.rects(var41, var6.w, var6.h, var6.minX, var6.minZ);
                        return new n.d(var44, var42, var12, var13, var14, var8, ((n.g)var5.getFirst()).id(), ((n.g)var5.getLast()).id(), var22);
                     } else {
                        return null;
                     }
                  }
               } else {
                  return null;
               }
            }
         }
      }
   }

   static List<n.g> largestWave(List<n.g> var0, double var1) {
      ArrayList var3 = new ArrayList(var0);
      var3.sort(Comparator.comparingLong(n.g::id));
      long var4 = Math.max(30000L, (long)(30.0 * (Double.isFinite(var1) ? Math.max(0.0, var1) : 0.0)));
      List var6 = List.of();
      int var7 = 0;

      for (int var8 = 1; var8 <= var3.size(); var8++) {
         if (var8 == var3.size() || ((n.g)var3.get(var8)).id() - ((n.g)var3.get(var8 - 1)).id() > var4) {
            if (var8 - var7 > var6.size()) {
               var6 = var3.subList(var7, var8);
            }

            var7 = var8;
         }
      }

      return new ArrayList<>(var6);
   }

   private static List<n.g> thin(List<n.g> var0, int var1) {
      ArrayList var2 = new ArrayList(var1);

      for (int var3 = 0; var3 < var1; var3++) {
         var2.add((n.g)var0.get((int)Math.round((double)(var3 * (var0.size() - 1)) / (var1 - 1))));
      }

      return var2;
   }

   private static long seed(List<n.g> var0) {
      long var1 = -7046029254386353131L;

      for (n.g var4 : var0) {
         var1 = (var1 ^ var4.id()) * -4658895280553007687L + var4.x() * 31L + var4.z();
      }

      return var1;
   }

   public record d(List<f.c> rects, int cells, int bestX, int bestZ, double rho, int mobs, long firstId, long lastId, double spread) {
      public boolean holds(int var1, int var2) {
         for (f.c var4 : this.rects) {
            if (var1 >= var4.minX() && var1 <= var4.maxX() && var2 >= var4.minZ() && var2 <= var4.maxZ()) {
               return true;
            }
         }

         return false;
      }
   }

   public record g(int x, int z, long id) {
   }

   static final class p {
      final int minX;
      final int minZ;
      final int w;
      final int h;
      final boolean[] ok;

      private p(int var1, int var2, int var3, int var4, boolean[] var5) {
         this.minX = var1;
         this.minZ = var2;
         this.w = var3;
         this.h = var4;
         this.ok = var5;
      }

      static n.p of(List<n.g> var0, int var1, boolean var2) {
         int var3 = Integer.MIN_VALUE;
         int var4 = Integer.MIN_VALUE;
         int var5 = Integer.MAX_VALUE;
         int var6 = Integer.MAX_VALUE;
         ArrayList<f.n> var7 = new ArrayList(var0.size());

         for (n.g var9 : var0) {
            f.n var10 = new f.n(var9.x() >> 4, var9.z() >> 4, var1, 1.0, var2);
            var7.add(var10);
            int var11 = var10.reach();
            var3 = Math.max(var3, var10.x() - var11);
            var5 = Math.min(var5, var10.x() + var11);
            var4 = Math.max(var4, var10.z() - var11);
            var6 = Math.min(var6, var10.z() + var11);
         }

         if (var3 <= var5 && var4 <= var6) {
            int var18 = var5 - var3 + 1;
            int var19 = var6 - var4 + 1;
            boolean[] var20 = new boolean[var18 * var19];
            boolean var21 = false;

            for (int var12 = 0; var12 < var19; var12++) {
               int var13 = var3;
               int var14 = var5;

               for (f.n var16 : var7) {
                  int var17 = var16.halfWidth(var4 + var12 - var16.z());
                  if (var17 < 0) {
                     var13 = 1;
                     var14 = 0;
                     break;
                  }

                  var13 = Math.max(var13, var16.x() - var17);
                  var14 = Math.min(var14, var16.x() + var17);
               }

               for (int var22 = var13; var22 <= var14; var22++) {
                  var20[var12 * var18 + var22 - var3] = true;
                  var21 = true;
               }
            }

            return var21 ? new n.p(var3, var4, var18, var19, var20) : null;
         } else {
            return null;
         }
      }

      boolean ok(int var1, int var2) {
         int var3 = var1 - this.minX;
         int var4 = var2 - this.minZ;
         return var3 >= 0 && var4 >= 0 && var3 < this.w && var4 < this.h && this.ok[var4 * this.w + var3];
      }

      int index(int var1, int var2) {
         return (var2 - this.minZ) * this.w + var1 - this.minX;
      }

      boolean inside(int var1, int var2, int var3) {
         for (int var4 = -var3; var4 <= var3; var4++) {
            for (int var5 = -var3; var5 <= var3; var5++) {
               if (!this.ok(var1 + var5, var2 + var4)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private static final class q {
      final double[] x;
      final double[] z;
      final long[] id;
      int[] draw = new int[0];
      final double[] idRank;
      final double[] distRank;
      final long[] keys;
      double idMean;
      double idNorm;

      q(List<n.g> var1) {
         int var2 = var1.size();
         this.x = new double[var2];
         this.z = new double[var2];
         this.id = new long[var2];

         for (int var3 = 0; var3 < var2; var3++) {
            this.x[var3] = (((n.g)var1.get(var3)).x() + 0.5) / 16.0;
            this.z[var3] = (((n.g)var1.get(var3)).z() + 0.5) / 16.0;
            this.id[var3] = ((n.g)var1.get(var3)).id();
         }

         this.idRank = new double[var2];
         this.distRank = new double[var2];
         this.keys = new long[var2];
      }

      void ranks(int[] var1) {
         this.draw = var1;
         int var2 = var1.length;

         for (int var3 = 0; var3 < var2; var3++) {
            this.keys[var3] = this.id[var1[var3]] << 20 | var3;
         }

         Arrays.sort(this.keys, 0, var2);
         int var9 = 0;

         while (var9 < var2) {
            int var4 = var9;

            while (var4 + 1 < var2 && this.keys[var4 + 1] >>> 20 == this.keys[var9] >>> 20) {
               var4++;
            }

            double var5 = (var9 + var4) / 2.0;

            for (int var7 = var9; var7 <= var4; var7++) {
               this.idRank[(int)(this.keys[var7] & 1048575L)] = var5;
            }

            var9 = var4 + 1;
         }

         double var10 = (var2 - 1) / 2.0;
         double var6 = 0.0;

         for (int var8 = 0; var8 < var2; var8++) {
            var6 += (this.idRank[var8] - var10) * (this.idRank[var8] - var10);
         }

         this.idMean = var10;
         this.idNorm = var6;
      }

      double rho(int var1, int var2) {
         int var3 = this.draw.length;
         double var4 = var1 + 0.5;
         double var6 = var2 + 0.5;

         for (int var8 = 0; var8 < var3; var8++) {
            int var9 = this.draw[var8];
            double var10 = this.x[var9] - var4;
            double var12 = this.z[var9] - var6;
            float var14 = (float)(var10 * var10 + var12 * var12);
            this.keys[var8] = (long)Float.floatToIntBits(var14) << 32 | var8;
         }

         Arrays.sort(this.keys, 0, var3);
         int var18 = 0;

         while (var18 < var3) {
            int var19 = var18;

            while (var19 + 1 < var3 && this.keys[var19 + 1] >>> 32 == this.keys[var18] >>> 32) {
               var19++;
            }

            double var21 = (var18 + var19) / 2.0;

            for (int var22 = var18; var22 <= var19; var22++) {
               this.distRank[(int)this.keys[var22]] = var21;
            }

            var18 = var19 + 1;
         }

         double var20 = (var3 - 1) / 2.0;
         double var11 = 0.0;
         double var13 = 0.0;

         for (int var15 = 0; var15 < var3; var15++) {
            double var16 = this.distRank[var15] - var20;
            var11 += var16 * (this.idRank[var15] - this.idMean);
            var13 += var16 * var16;
         }

         return !(var13 <= 0.0) && !(this.idNorm <= 0.0) ? var11 / Math.sqrt(var13 * this.idNorm) : 0.0;
      }

      long search(n.p var1) {
         double[] var2 = new double[3];
         long[] var3 = new long[3];
         Arrays.fill(var2, -2.0);
         Arrays.fill(var3, Long.MIN_VALUE);
         int var4 = 0;

         for (byte var5 = 0; var5 < var1.h; var5 += 3) {
            for (byte var6 = 0; var6 < var1.w; var6 += 3) {
               if (var1.ok[var5 * var1.w + var6]) {
                  var4++;
                  double var7 = this.rho(var1.minX + var6, var1.minZ + var5);

                  for (int var9 = 0; var9 < 3; var9++) {
                     if (var7 > var2[var9]) {
                        System.arraycopy(var2, var9, var2, var9 + 1, 3 - var9 - 1);
                        System.arraycopy(var3, var9, var3, var9 + 1, 3 - var9 - 1);
                        var2[var9] = var7;
                        var3[var9] = (long)var6 << 32 | var5;
                        break;
                     }
                  }
               }
            }
         }

         double var22 = -2.0;
         long var23 = Long.MIN_VALUE;
         if (var4 == 0) {
            for (int var25 = 0; var25 < var1.h; var25++) {
               for (int var26 = 0; var26 < var1.w; var26++) {
                  if (var1.ok[var25 * var1.w + var26]) {
                     double var27 = this.rho(var1.minX + var26, var1.minZ + var25);
                     if (var27 > var22) {
                        var22 = var27;
                        var23 = (long)var26 << 32 | var25;
                     }
                  }
               }
            }

            return var23;
         } else {
            for (long var12 : var3) {
               if (var12 != Long.MIN_VALUE) {
                  int var14 = (int)(var12 >> 32);
                  int var15 = (int)var12;

                  for (int var16 = Math.max(0, var15 - 3); var16 <= Math.min(var1.h - 1, var15 + 3); var16++) {
                     for (int var17 = Math.max(0, var14 - 3); var17 <= Math.min(var1.w - 1, var14 + 3); var17++) {
                        if (var1.ok[var16 * var1.w + var17]) {
                           double var18 = this.rho(var1.minX + var17, var1.minZ + var16);
                           long var20 = (long)var17 << 32 | var16;
                           if (var18 > var22 + 1.0E-12 || Math.abs(var18 - var22) <= 1.0E-12 && var20 < var23) {
                              var22 = var18;
                              var23 = var20;
                           }
                        }
                     }
                  }
               }
            }

            return var23;
         }
      }
   }
}