package dev.uwuclient.of;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3959;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class g {
   private static final class_2350[] SIDES = new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034};
   private static final int[] HEIGHTS = new int[]{0, -1, 1};
   private static final double[] BODY_SAMPLES = new double[]{0.15, 0.65, 1.15, 1.65};
   private static final int RADIUS = 5;
   private static final int MAX_NODES = 160;
   private static final int MAX_RAY_THREATS = 12;
   private static final double BLAST_RADIUS = 12.0;
   private static final double EPSILON = 1.0E-5;

   private g() {
   }

   static class_243 step(class_310 var0, class_1309 var1, boolean var2, boolean var3) {
      class_746 var4 = var0.field_1724;
      class_638 var5 = var0.field_1687;
      if (var4 != null
         && var5 != null
         && var4.method_24828()
         && !var1.method_31481()
         && var1.field_6213 <= 0
         && (var1.method_5805() || Float.isNaN(var1.method_6032()))) {
         class_2338 var6 = var4.method_24515();
         if (Math.abs(var4.method_23318() - var6.method_10264()) > 0.08) {
            return null;
         } else {
            g.q var7 = new g.q(var5, var4, var6);
            if (!var7.supported(var4.method_73189())) {
               return null;
            } else {
               List var8 = var7.threats(var1);
               double var9 = risk(var7, var4.method_73189(), var8, null);
               double var11 = score(var7, var4.method_73189(), var1, var9, var2, var3, 0);
               double var13 = var11 - 0.18;
               class_243 var15 = null;
               ArrayDeque<g.l> var16 = new ArrayDeque<>();
               HashSet<class_2338> var17 = new HashSet<>();
               HashMap<class_2338, Boolean> var18 = new HashMap<>();
               HashMap<class_2338, Double> var19 = new HashMap<>();
               var19.put(var6, var9);
               var17.add(var6);
               var16.add(new g.l(var6, null, 0));
               int var20 = 0;

               while (!var16.isEmpty() && var20++ < 160) {
                  g.l var21 = (g.l)var16.removeFirst();
                  class_243 var22 = var21.first == null ? var4.method_73189() : feet(var21.pos);

                  for (class_2350 var26 : SIDES) {
                     for (int var30 : HEIGHTS) {
                        if (var30 >= 0 || var3) {
                           class_2338 var31 = var21.pos.method_10093(var26).method_10069(0, var30, 0);
                           if (!var17.contains(var31)
                              && manhattan(var6, var31) <= 5
                              && Math.abs(var31.method_10264() - var6.method_10264()) <= 1
                              && var17.size() < 160) {
                              class_243 var32 = feet(var31);
                              if (var18.computeIfAbsent(var31, var2x -> var7.supported(var32)) && var7.transition(var22, var32)) {
                                 double var33 = var19.computeIfAbsent(var31, var3x -> risk(var7, var32, var8, null));
                                 double var35 = var19.computeIfAbsent(var21.pos, var3x -> risk(var7, var22, var8, null));
                                 if (exposureAllowed(var9, var35, var33, var2, var30 < 0)) {
                                    var17.add(var31);
                                    class_243 var37 = var21.first == null ? var32 : var21.first;
                                    int var38 = var21.distance + 1;
                                    var16.addLast(new g.l(var31, var37, var38));
                                    double var39 = score(var7, var32, var1, var33, var2, var3, var38);
                                    if (var39 < var13) {
                                       var13 = var39;
                                       var15 = var37;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               return var15;
            }
         }
      } else {
         return null;
      }
   }

   static boolean continueStep(class_310 var0, class_243 var1, boolean var2) {
      return continueStep(var0, var1, var0.field_1724, false, var2);
   }

   static boolean continueStep(class_310 var0, class_243 var1, class_1309 var2, boolean var3, boolean var4) {
      class_746 var5 = var0.field_1724;
      class_638 var6 = var0.field_1687;
      if (var5 != null && var6 != null && var5.method_24828() && reachableRemainder(var5.method_73189(), var1, var4)) {
         g.q var7 = new g.q(var6, var5, var5.method_24515());
         if (var7.supported(var1) && var7.transition(var5.method_73189(), var1)) {
            List var8 = var7.threats((class_1309)(var2 == null ? var5 : var2));
            double var9 = risk(var7, var5.method_73189(), var8, null);
            double var11 = risk(var7, var1, var8, null);
            return exposureAllowed(var9, var9, var11, var3, var1.field_1351 < var5.method_23318() - 0.1);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   static boolean exposureAllowed(double var0, double var2, double var4, boolean var6, boolean var7) {
      return Double.isFinite(var0) && Double.isFinite(var2) && Double.isFinite(var4) && !(var0 < 0.0) && !(var2 < 0.0) && !(var4 < 0.0)
         ? (!var7 || var4 <= var2 + 0.04) && (!var6 || var4 <= Math.min(var0, var2) + 0.12)
         : false;
   }

   static boolean reachableRemainder(class_243 var0, class_243 var1, boolean var2) {
      double var3 = var1.field_1352 - var0.field_1352;
      double var5 = var1.field_1351 - var0.field_1351;
      double var7 = var1.field_1350 - var0.field_1350;
      return Double.isFinite(var3)
         && Double.isFinite(var5)
         && Double.isFinite(var7)
         && var3 * var3 + var7 * var7 <= 2.5600000000000005
         && Math.abs(var5) <= 1.08
         && (var2 || var5 >= -0.1);
   }

   static class_2338 cover(class_310 var0, class_1309 var1, List<class_243> var2) {
      class_746 var3 = var0.field_1724;
      class_638 var4 = var0.field_1687;
      if (var3 != null && var4 != null && var3.method_24828()) {
         g.q var5 = new g.q(var4, var3, var3.method_24515());
         ArrayList var6 = new ArrayList(var2);
         if (var6.isEmpty()) {
            var6.add(var1.method_73189().method_1031(0.0, 0.15, 0.0));
         }

         var6.sort(Comparator.comparingDouble(var3::method_5707));
         double var7 = risk(var5, var3.method_73189(), var6, null);
         class_2338 var9 = null;
         double var10 = 0.08;

         for (class_2350 var15 : SIDES) {
            class_2338 var16 = var3.method_24515().method_10093(var15);
            class_238 var17 = new class_238(var16);
            if (var5.loaded(var17)
               && var4.method_8320(var16).method_45474()
               && !var4.method_31606(var16.method_10086(2))
               && var4.method_8316(var16).method_15769()
               && !var17.method_994(var3.method_5829().method_1014(0.02))
               && !var5.obstructed(var17)) {
               double var18 = risk(var5, var3.method_73189(), var6, var17);
               double var20 = var7 - var18;
               if (!(var20 <= var10)) {
                  class_243 var22 = feet(var16.method_10084());
                  boolean var23 = var4.method_8320(var16.method_10084()).method_26215() && var4.method_8320(var16.method_10086(2)).method_26215();
                  if (var23) {
                     if (!shieldsLowerBody(var17, var3.method_73189())) {
                        continue;
                     }

                     double var24 = risk(var5, var3.method_73189(), List.of(var22), var17);
                     if (var24 > var7 - 0.04) {
                        continue;
                     }

                     var20 -= Math.max(0.0, var24 - var18) * 0.5;
                  }

                  int var31 = 0;
                  int var25 = 0;

                  for (class_2350 var29 : SIDES) {
                     class_243 var30 = feet(var3.method_24515().method_10093(var29));
                     if (var5.supported(var30) && var5.transition(var3.method_73189(), var30)) {
                        var31++;
                        if (sweeps(var3.method_73189(), var30, var5.halfWidth, var5.height).stream().noneMatch(var1x -> var1x.method_994(var17))) {
                           var25++;
                        }
                     }
                  }

                  if ((var31 <= 0 || var25 != 0) && var20 > var10) {
                     var9 = var16;
                     var10 = var20;
                  }
               }
            }
         }

         return var9;
      } else {
         return null;
      }
   }

   private static double score(g.q var0, class_243 var1, class_1309 var2, double var3, boolean var5, boolean var6, int var7) {
      double var8 = var1.field_1352 - var2.method_23317();
      double var10 = var1.field_1350 - var2.method_23321();
      double var12 = Math.sqrt(var8 * var8 + var10 * var10);
      class_2338 var14 = class_2338.method_49638(var1);
      int var15 = 0;

      for (class_2350 var19 : SIDES) {
         if (var0.resistant(var14.method_10093(var19))) {
            var15++;
         }
      }

      if (var5) {
         double var20 = var15 * 0.55;
         if (var6 && var15 >= 3 && var0.resistant(var14.method_10074())) {
            var20 += 3.0;
         }

         double var21 = var1.field_1351 > var2.method_23318() + 0.5 ? var3 * 3.0 : 0.0;
         return var3 * 12.0 + var21 - Math.min(var12, 8.0) * 0.32 - var20 + var7 * 0.12;
      } else {
         return Math.abs(var12 - 3.1) * 2.2 + Math.max(0.0, 2.4 - var12) * 4.0 + var3 * 4.0 - var15 * 0.12 + var7 * 0.12;
      }
   }

   private static double risk(g.q var0, class_243 var1, List<class_243> var2, class_238 var3) {
      double var4 = 0.0;
      int var6 = 0;

      for (class_243 var8 : var2) {
         if (!Double.isFinite(var1.method_1025(var8))) {
            return 1.0;
         }

         double var9 = potentialExposure(var1, var8);
         if (!(var9 <= var4)) {
            if (var6++ >= 12) {
               var4 = Math.max(var4, var9);
            } else {
               int var11 = 0;

               for (double var15 : BODY_SAMPLES) {
                  class_243 var17 = var1.method_1031(0.0, var15, 0.0);
                  if ((var3 == null || var3.method_992(var17, var8).isEmpty())
                     && var0.level.method_17742(new class_3959(var17, var8, class_3960.field_17558, class_242.field_1348, var0.player)).method_17783()
                        == class_240.field_1333) {
                     var11++;
                  }
               }

               var4 = Math.max(var4, var9 * var11 / BODY_SAMPLES.length);
            }
         }
      }

      return var4;
   }

   static double potentialExposure(class_243 var0, class_243 var1) {
      double var2 = var0.method_1022(var1);
      return Double.isFinite(var2) ? Math.max(0.0, 1.0 - var2 / 12.0) : 1.0;
   }

   static boolean shieldsLowerBody(class_238 var0, class_243 var1) {
      class_243 var2 = new class_243((var0.field_1323 + var0.field_1320) * 0.5, var0.field_1325, (var0.field_1321 + var0.field_1324) * 0.5);
      return var0.method_992(var1.method_1031(0.0, 0.15, 0.0), var2).isPresent() && var0.method_992(var1.method_1031(0.0, 0.65, 0.0), var2).isPresent();
   }

   static class_238 body(class_243 var0, double var1, double var3) {
      return new class_238(
         var0.field_1352 - var1, var0.field_1351 + 1.0E-5, var0.field_1350 - var1, var0.field_1352 + var1, var0.field_1351 + var3, var0.field_1350 + var1
      );
   }

   static List<class_238> sweeps(class_243 var0, class_243 var1, double var2, double var4) {
      double var6 = var1.field_1351 - var0.field_1351;
      if (reachableRemainder(var0, var1, true) && Double.isFinite(var2) && Double.isFinite(var4) && !(var2 <= 0.0) && !(var4 <= 0.0)) {
         ArrayList var8 = new ArrayList();
         if (var6 > 0.1) {
            class_238 var10 = body(var0, var2, var4).method_991(body(var0.method_1031(0.0, var6 + 0.26, 0.0), var2, var4));
            var8.add(var10);
            addHorizontalSweeps(var8, var0.method_1031(0.0, var6, 0.0), var1, var2, var4 + 0.26);
            return var8;
         } else if (var6 < -0.1) {
            addHorizontalSweeps(var8, var0, var1.method_1031(0.0, -var6, 0.0), var2, var4);
            class_238 var9 = body(var1, var2, var4).method_991(body(var1.method_1031(0.0, -var6, 0.0), var2, var4));
            var8.add(var9);
            return var8;
         } else {
            addHorizontalSweeps(var8, var0, var1, var2, var4);
            return var8;
         }
      } else {
         return List.of();
      }
   }

   private static void addHorizontalSweeps(List<class_238> var0, class_243 var1, class_243 var2, double var3, double var5) {
      double var7 = Math.abs(var2.field_1352 - var1.field_1352);
      double var9 = Math.abs(var2.field_1350 - var1.field_1350);
      int var11 = !(var7 < 1.0E-5) && !(var9 < 1.0E-5) ? Math.max(1, (int)Math.ceil(Math.max(var7, var9) / 0.2)) : 1;
      class_243 var12 = var1;

      for (int var13 = 1; var13 <= var11; var13++) {
         class_243 var14 = var1.method_35590(var2, (double)var13 / var11);
         var0.add(body(var12, var3, var5).method_991(body(var14, var3, var5)));
         var12 = var14;
      }
   }

   private static class_243 feet(class_2338 var0) {
      return new class_243(var0.method_10263() + 0.5, var0.method_10264(), var0.method_10260() + 0.5);
   }

   private static int manhattan(class_2338 var0, class_2338 var1) {
      return Math.abs(var0.method_10263() - var1.method_10263())
         + Math.abs(var0.method_10264() - var1.method_10264())
         + Math.abs(var0.method_10260() - var1.method_10260());
   }

   private record l(class_2338 pos, class_243 first, int distance) {
   }

   private static final class q {
      private final class_638 level;
      private final class_746 player;
      private final List<class_1297> obstacles;
      private final double halfWidth;
      private final double height;

      private q(class_638 var1, class_746 var2, class_2338 var3) {
         this.level = var1;
         this.player = var2;
         this.halfWidth = var2.method_17681() * 0.5 + 0.025;
         this.height = Math.max(1.8, (double)var2.method_17682());
         this.obstacles = var1.method_8333(
            var2,
            new class_238(var3).method_1014(7.0),
            var1x -> var1x.method_5805() && !var1x.method_7325() && (var1x instanceof class_1309 || var1x instanceof class_1511 || var1x.method_30948(var2))
         );
      }

      private class_238 body(class_243 var1) {
         return g.body(var1, this.halfWidth, this.height);
      }

      private boolean obstructed(class_238 var1) {
         for (class_1297 var3 : this.obstacles) {
            if (var3.method_5829().method_994(var1)) {
               return true;
            }
         }

         return false;
      }

      private boolean loaded(class_238 var1) {
         if (!this.level.method_8621().method_11966(var1)) {
            return false;
         } else {
            for (class_2338 var3 : class_2338.method_10097(
               class_2338.method_49637(var1.field_1323, var1.field_1322, var1.field_1321),
               class_2338.method_49637(var1.field_1320 - 1.0E-5, var1.field_1325 - 1.0E-5, var1.field_1324 - 1.0E-5)
            )) {
               if (this.level.method_31606(var3) || !this.level.method_22340(var3)) {
                  return false;
               }
            }

            return true;
         }
      }

      private boolean clear(class_238 var1) {
         if (this.loaded(var1) && !this.obstructed(var1) && this.level.method_8587(this.player, var1)) {
            for (class_2338 var3 : class_2338.method_10097(
               class_2338.method_49637(var1.field_1323, var1.field_1322, var1.field_1321),
               class_2338.method_49637(var1.field_1320 - 1.0E-5, var1.field_1325 - 1.0E-5, var1.field_1324 - 1.0E-5)
            )) {
               if (this.hazard(var3)) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }

      private boolean supported(class_243 var1) {
         class_238 var2 = this.body(var1);
         if (!this.clear(var2)) {
            return false;
         } else {
            int var3 = class_2338.method_49638(var1.method_1031(0.0, -0.01, 0.0)).method_10264();

            for (class_2338 var5 : class_2338.method_10097(
               class_2338.method_49637(var2.field_1323, var3, var2.field_1321),
               class_2338.method_49637(var2.field_1320 - 1.0E-5, var3, var2.field_1324 - 1.0E-5)
            )) {
               if (this.level.method_31606(var5)
                  || !this.level.method_22340(var5)
                  || this.hazard(var5)
                  || !this.level.method_8320(var5).method_26234(this.level, var5)) {
                  return false;
               }
            }

            return true;
         }
      }

      private boolean transition(class_243 var1, class_243 var2) {
         List<class_238> var3 = g.sweeps(var1, var2, this.halfWidth, this.height);
         if (var3.isEmpty()) {
            return false;
         } else {
            for (class_238 var5 : var3) {
               if (!this.clear(var5)) {
                  return false;
               }
            }

            if (Math.abs(var2.field_1351 - var1.field_1351) > 0.1) {
               return true;
            } else {
               for (int var6 = 1; var6 <= 4; var6++) {
                  if (!this.supported(var1.method_35590(var2, var6 / 4.0))) {
                     return false;
                  }
               }

               return true;
            }
         }
      }

      private boolean hazard(class_2338 var1) {
         class_2680 var2 = this.level.method_8320(var1);
         return !this.level.method_8316(var1).method_15769()
            || var2.method_26164(class_3481.field_21952)
            || var2.method_27852(class_2246.field_27879)
            || var2.method_27852(class_2246.field_10029)
            || var2.method_27852(class_2246.field_10092)
            || var2.method_27852(class_2246.field_17350)
            || var2.method_27852(class_2246.field_23860)
            || var2.method_27852(class_2246.field_16999)
            || var2.method_27852(class_2246.field_10606)
            || var2.method_27852(class_2246.field_28048)
            || var2.method_27852(class_2246.field_10343);
      }

      private boolean resistant(class_2338 var1) {
         return this.level.method_22340(var1)
            && this.level.method_8320(var1).method_26234(this.level, var1)
            && this.level.method_8320(var1).method_26204().method_9520() >= 600.0F;
      }

      private List<class_243> threats(class_1309 var1) {
         ArrayList<class_243> var2 = new ArrayList<>();

         for (class_1297 var4 : this.level
            .method_8333(this.player, this.player.method_5829().method_1014(17.0), var0 -> var0 instanceof class_1511 && var0.method_5805())) {
            var2.add(var4.method_73189());
         }

         var2.sort(Comparator.comparingDouble(this.player::method_5707));
         if (var1.method_23318() < this.player.method_23318() - 0.5 || var2.stream().noneMatch(var1x -> this.player.method_5707(var1x) < 144.0)) {
            var2.add(var1.method_73189().method_1031(0.0, 0.15, 0.0));
         }

         return var2;
      }
   }
}