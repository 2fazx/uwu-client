package dev.uwuclient.packages.client.ew;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class f {
   private static final double EPSILON = 1.0E-5;
   private static final double FACE_INSET = 0.002;
   private static final class_2350[] SIDES = new class_2350[]{class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034};

   private f() {
   }

   public static boolean hasSupport(class_1937 var0, class_1657 var1, class_238 var2, double var3) {
      return hasSupport(new f.c(var0, var1), var2, var3);
   }

   public static List<f.j> findPlacements(class_1937 var0, class_1657 var1, class_243 var2, int var3, double var4) {
      return findPlacements(new f.c(var0, var1), var1.method_33571(), var2, var3, var4);
   }

   public static List<f.j> findPlacements(class_1937 var0, class_1657 var1, class_243 var2, class_243 var3, int var4, double var5) {
      return findPlacements(new f.c(var0, var1), var2, var3, var4, var5);
   }

   public static boolean sees(class_1937 var0, class_1657 var1, class_243 var2, class_243 var3, f.j var4, double var5) {
      return sees(new f.c(var0, var1), var2, var3, var4, var5);
   }

   static boolean sees(f.h var0, class_243 var1, class_243 var2, f.j var3, double var4) {
      if (finite(var1.field_1352, var1.field_1351, var1.field_1350, var2.field_1352, var2.field_1351, var2.field_1350, var4)
         && !(var1.method_1025(var2) > var4 * var4)) {
         class_3965 var6 = var0.clip(var1, var2.method_1019(var2.method_1020(var1).method_1021(0.001)));
         return var6 != null
            && var6.method_17783() == class_240.field_1332
            && !var6.method_17781()
            && var6.method_17777().equals(var3.hit().method_17777())
            && var6.method_17780() == var3.hit().method_17780();
      } else {
         return false;
      }
   }

   static boolean hasSupport(f.h var0, class_238 var1, double var2) {
      if (finite(var1.field_1323, var1.field_1322, var1.field_1321, var1.field_1320, var1.field_1325, var1.field_1324, var2)
         && !(var2 < 0.0)
         && !(var2 > 2.0)
         && !(var1.field_1320 - var1.field_1323 > 4.0)
         && !(var1.field_1324 - var1.field_1321 > 4.0)) {
         int var4 = class_3532.method_15357(var1.field_1323 + 1.0E-5);
         int var5 = class_3532.method_15357(var1.field_1320 - 1.0E-5);
         int var6 = class_3532.method_15357(var1.field_1321 + 1.0E-5);
         int var7 = class_3532.method_15357(var1.field_1324 - 1.0E-5);
         int var8 = class_3532.method_15357(var1.field_1322 - var2) - 1;
         int var9 = class_3532.method_15357(var1.field_1322 + 1.0E-5);

         for (int var10 = var4; var10 <= var5; var10++) {
            for (int var11 = var6; var11 <= var7; var11++) {
               for (int var12 = var8; var12 <= var9; var12++) {
                  class_2338 var13 = new class_2338(var10, var12, var11);

                  for (class_238 var15 : var0.collision(var13).method_1090()) {
                     double var16 = var12 + var15.field_1325;
                     if (!(var16 > var1.field_1322 + 1.0E-5)
                        && !(var16 < var1.field_1322 - var2 - 1.0E-5)
                        && var1.field_1320 > var10 + var15.field_1323 + 1.0E-5
                        && var1.field_1323 < var10 + var15.field_1320 - 1.0E-5
                        && var1.field_1324 > var11 + var15.field_1321 + 1.0E-5
                        && var1.field_1321 < var11 + var15.field_1324 - 1.0E-5) {
                        return true;
                     }
                  }
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   static List<f.j> findPlacements(f.h var0, class_243 var1, class_243 var2, int var3, double var4) {
      if (finite(var1.field_1352, var1.field_1351, var1.field_1350, var2.field_1352, var2.field_1351, var2.field_1350, var4)
         && !(var4 <= 0.0)
         && !(var4 > 64.0)) {
         ArrayList<class_2338> var6 = new ArrayList(9);
         int var7 = class_3532.method_15357(var2.field_1352);
         int var8 = class_3532.method_15357(var2.field_1350);

         for (int var9 = var7 - 1; var9 <= var7 + 1; var9++) {
            for (int var10 = var8 - 1; var10 <= var8 + 1; var10++) {
               class_2338 var11 = new class_2338(var9, var3, var10);
               if (var0.replaceable(var11)) {
                  var6.add(var11);
               }
            }
         }

         var6.sort(Comparator.comparingDouble(var1x -> horizontalDistanceSquared(var1x, var2)));
         ArrayList var47 = new ArrayList();
         HashSet var48 = new HashSet();

         for (class_2338 var12 : var6) {
            for (class_2350 var16 : SIDES) {
               class_2338 var17 = var12.method_10093(var16.method_10153());
               if (!var0.replaceable(var17) && !var0.collision(var17).method_1110()) {
                  for (class_238 var19 : var0.outline(var17).method_1090()) {
                     class_238 var20 = var19.method_989(var17.method_10263(), var17.method_10264(), var17.method_10260());
                     boolean var21 = var16.method_10166() == class_2351.field_11048;

                     double var22 = switch (var16) {
                        case field_11039 -> var20.field_1323;
                        case field_11034 -> var20.field_1320;
                        case field_11043 -> var20.field_1321;
                        case field_11035 -> var20.field_1324;
                        default -> throw new IllegalStateException("Horizontal bridge face required");
                     };
                     if (!(((var21 ? var1.field_1352 : var1.field_1350) - var22) * var16.method_10171().method_10181() <= 1.0E-5)) {
                        double var24 = var21 ? var20.field_1321 : var20.field_1323;
                        double var26 = var21 ? var20.field_1324 : var20.field_1320;
                        if (!(var26 - var24 < 0.004) && !(var20.field_1325 - var20.field_1322 < 0.004)) {
                           double var28 = class_3532.method_15350(var2.field_1351 - 0.25, var20.field_1322 + 0.002, var20.field_1325 - 0.002);
                           double[] var30 = new double[]{
                              var28,
                              class_3532.method_16436(0.22, var20.field_1322, var20.field_1325),
                              class_3532.method_16436(0.78, var20.field_1322, var20.field_1325)
                           };
                           double[] var31 = new double[]{
                              class_3532.method_15350(var21 ? var1.field_1350 : var1.field_1352, var24 + 0.002, var26 - 0.002),
                              (var24 + var26) * 0.5,
                              class_3532.method_16436(0.2, var24, var26),
                              class_3532.method_16436(0.8, var24, var26)
                           };

                           for (double var35 : var30) {
                              for (double var40 : var31) {
                                 class_243 var42 = var21 ? new class_243(var22, var35, var40) : new class_243(var40, var35, var22);
                                 if (!(var1.method_1025(var42) > var4 * var4)) {
                                    class_243 var43 = var42.method_1019(var42.method_1020(var1).method_1021(0.001));
                                    class_3965 var44 = var0.clip(var1, var43);
                                    if (var44 != null
                                       && var44.method_17783() == class_240.field_1332
                                       && !var44.method_17781()
                                       && var44.method_17777().equals(var17)
                                       && var44.method_17780() == var16
                                       && !(var1.method_1025(var44.method_17784()) > var4 * var4 + 1.0E-5)) {
                                       class_243 var45 = var44.method_17784();
                                       f.z var46 = new f.z(
                                          var17,
                                          var16,
                                          Math.round(var45.field_1352 * 10000.0),
                                          Math.round(var45.field_1351 * 10000.0),
                                          Math.round(var45.field_1350 * 10000.0)
                                       );
                                       if (var48.add(var46)) {
                                          var47.add(new f.j(var12, var44, var20));
                                       }
                                       break;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         return List.copyOf(var47);
      } else {
         return List.of();
      }
   }

   private static double horizontalDistanceSquared(class_2338 var0, class_243 var1) {
      double var2 = var0.method_10263() + 0.5 - var1.field_1352;
      double var4 = var0.method_10260() + 0.5 - var1.field_1350;
      return var2 * var2 + var4 * var4;
   }

   private static boolean finite(double... var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

private record c(class_1937 level, class_1657 player) implements f.h {
      private boolean loaded(class_2338 var1) {
         return !this.level.method_31606(var1) && this.level.method_22340(var1);
      }

      @Override
      public class_265 collision(class_2338 var1) {
         return this.loaded(var1) ? this.level.method_8320(var1).method_26194(this.level, var1, class_3726.method_16195(this.player)) : class_259.method_1073();
      }

      @Override
      public class_265 outline(class_2338 var1) {
         return this.loaded(var1) ? this.level.method_8320(var1).method_26172(this.level, var1, class_3726.method_16195(this.player)) : class_259.method_1073();
      }

      @Override
      public boolean replaceable(class_2338 var1) {
         return this.loaded(var1) && this.level.method_8621().method_11952(var1) && this.level.method_8320(var1).method_45474();
      }

      @Override
      public class_3965 clip(class_243 var1, class_243 var2) {
         return this.level.method_17742(new class_3959(var1, var2, class_3960.field_17559, class_242.field_1348, this.player));
      }

}

   interface h {
      class_265 collision(class_2338 var1);

      class_265 outline(class_2338 var1);

      boolean replaceable(class_2338 var1);

      class_3965 clip(class_243 var1, class_243 var2);

}

   public record j(class_2338 target, class_3965 hit, class_238 support) {
      public class_243 faceCentre(double var1) {
         class_2350 var3 = this.hit.method_17780();
         double var4 = this.support.field_1325 - 0.002;
         double var6 = this.support.field_1322 + 0.002;
         double var8 = Double.isNaN(var1) ? (this.support.field_1322 + this.support.field_1325) * 0.5 : class_3532.method_15350(var1, var6, var4);

         return switch (var3) {
            case field_11039 -> new class_243(this.support.field_1323, var8, (this.support.field_1321 + this.support.field_1324) * 0.5);
            case field_11034 -> new class_243(this.support.field_1320, var8, (this.support.field_1321 + this.support.field_1324) * 0.5);
            case field_11043 -> new class_243((this.support.field_1323 + this.support.field_1320) * 0.5, var8, this.support.field_1321);
            case field_11035 -> new class_243((this.support.field_1323 + this.support.field_1320) * 0.5, var8, this.support.field_1324);
            default -> this.hit.method_17784();
         };
      }

}

   private record z(class_2338 support, class_2350 face, long x, long y, long z) {
}
}