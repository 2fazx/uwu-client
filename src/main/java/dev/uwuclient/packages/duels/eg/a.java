package dev.uwuclient.packages.duels.eg;

import dev.uwuclient.mixin.M1706;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3612;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2353;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class a {
   private a() {
   }

   static boolean loaded(class_310 var0, class_2338 var1) {
      return var0.field_1687.method_22340(var1) && !var0.field_1687.method_31606(var1) && var0.field_1687.method_8621().method_11952(var1);
   }

   static List<class_2338> webs(class_310 var0, class_238 var1) {
      ArrayList var2 = new ArrayList();

      for (class_2338 var4 : class_2338.method_10094(
         class_3532.method_15357(var1.field_1323 + 0.001),
         class_3532.method_15357(var1.field_1322 + 0.001),
         class_3532.method_15357(var1.field_1321 + 0.001),
         class_3532.method_15357(var1.field_1320 - 0.001),
         class_3532.method_15357(var1.field_1325 - 0.001),
         class_3532.method_15357(var1.field_1324 - 0.001)
      )) {
         if (loaded(var0, var4) && var0.field_1687.method_8320(var4).method_27852(class_2246.field_10343)) {
            var2.add(var4.method_10062());
         }
      }

      var2.sort(Comparator.<class_2338>comparingInt(var0x -> var0x.method_10264()).reversed());
      return var2;
   }

   static class_3965 clip(class_310 var0, class_243 var1, class_243 var2, boolean var3) {
      return var0.field_1687
         .method_17742(new class_3959(var1, var2, class_3960.field_17559, var3 ? class_242.field_1345 : class_242.field_1348, var0.field_1724));
   }

   static class_3965 blockAim(class_310 var0, class_2338 var1, boolean var2) {
      if (!loaded(var0, var1)) {
         return null;
      } else {
         class_243 var3 = var0.field_1724.method_33571();

         for (class_2350 var7 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            class_243 var8 = var1.method_46558().method_1031(var7.method_10148() * 0.499, var7.method_10164() * 0.499, var7.method_10165() * 0.499);
            class_3965 var9 = clip(var0, var3, var8, var2);
            if (var9.method_17783() == class_240.field_1332 && var9.method_17777().equals(var1) && reach(var0, var3, var9.method_17784())) {
               return var9;
            }
         }

         return null;
      }
   }

   static boolean reach(class_310 var0, class_243 var1, class_243 var2) {
      return var1.method_1025(var2) <= class_3532.method_33723(var0.field_1724.method_55754() - 0.05);
   }

   static boolean replaceable(class_310 var0, class_2338 var1, boolean var2) {
      if (!loaded(var0, var1)) {
         return false;
      } else {
         class_2680 var3 = var0.field_1687.method_8320(var1);
         return var2
            ? var3.method_26188(class_3612.field_15910) && !var0.field_1687.method_8316(var1).method_15767(class_3486.field_15517)
            : var3.method_45474() && var0.field_1687.method_8316(var1).method_15769();
      }
   }

   static boolean inert(class_310 var0, class_2338 var1) {
      if (!loaded(var0, var1)) {
         return false;
      } else {
         class_2680 var2 = var0.field_1687.method_8320(var1);
         return var2.method_26234(var0.field_1687, var1)
            && !var2.method_31709()
            && !var2.method_27852(class_2246.field_9980)
            && !var2.method_27852(class_2246.field_23152)
            && !var2.method_27852(class_2246.field_10179)
            && !var2.method_27852(class_2246.field_16336)
            && !var2.method_27852(class_2246.field_16329)
            && !var2.method_27852(class_2246.field_10083);
      }
   }

   static a.b placement(class_310 var0, class_2338 var1, boolean var2) {
      if (!replaceable(var0, var1, var2)) {
         return null;
      } else {
         a.b var3 = null;

         for (class_2350 var7 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            class_2338 var8 = var1.method_10093(var7);
            if (inert(var0, var8) || var2 && loaded(var0, var8) && var0.field_1687.method_8320(var8).method_27852(class_2246.field_10343)) {
               class_2350 var9 = var7.method_10153();
               class_243 var10 = var8.method_46558().method_1031(var9.method_10148() * 0.499, var9.method_10164() * 0.499, var9.method_10165() * 0.499);
               class_3965 var11 = clip(var0, var0.field_1724.method_33571(), var10, false);
               if (var11.method_17783() == class_240.field_1332
                  && var11.method_17777().equals(var8)
                  && var11.method_17780() == var9
                  && reach(var0, var0.field_1724.method_33571(), var11.method_17784())
                  && (var2 || !entityInRay(var0, var0.field_1724.method_33571(), var11.method_17784()))
                  && (
                     var3 == null
                        || var11.method_17784().method_1025(var0.field_1724.method_33571())
                           < var3.hit.method_17784().method_1025(var0.field_1724.method_33571())
                  )) {
                  var3 = new a.b(var1.method_10062(), var11);
               }
            }
         }

         return var3;
      }
   }

   static a.b rescue(class_310 var0, List<class_2338> var1, boolean var2, Set<class_2338> var3) {
      ArrayList<class_2338> var4 = new ArrayList();
      class_2338 var5 = var0.field_1724.method_24515();
      if (var2) {
         for (int var6 = 0; var6 >= -6; var6--) {
            class_2338 var7 = var5.method_10069(0, var6, 0);
            if (!loaded(var0, var7)) {
               break;
            }

            if (inert(var0, var7.method_10074())) {
               var4.add(var7);
               break;
            }
         }
      } else {
         for (class_2338 var13 : var1) {
            var4.add(var13.method_10084());

            for (class_2350 var9 : class_2353.field_11062) {
               var4.add(var13.method_10093(var9));
            }

            var4.add(var13);
         }

         var4.add(var5);

         for (class_2350 var14 : class_2353.field_11062) {
            var4.add(var5.method_10093(var14));
         }
      }

      for (class_2338 var15 : var4) {
         if (!var3.contains(var15)) {
            a.b var16 = placement(var0, var15, true);
            if (var16 != null) {
               return var16;
            }
         }
      }

      return null;
   }

   static class_3965 waterSource(class_310 var0, class_243 var1, boolean var2, boolean var3, Set<class_2338> var4) {
      class_2338 var5 = class_2338.method_49638(var1);
      int var6 = var2 ? 2 : 4;
      class_3965 var7 = null;
      double var8 = Double.POSITIVE_INFINITY;

      for (class_2338 var11 : class_2338.method_10097(var5.method_10069(-var6, -1, -var6), var5.method_10069(var6, 3, var6))) {
         if (source(var0, var11) && !var4.contains(var11)) {
            double var12 = var11.method_19770(var1.method_1031(0.0, 0.5, 0.0));
            if (!var2 || !(var12 > 5.0) && !alliesIn(var0, new class_238(var11).method_1014(0.2), var3)) {
               double var14 = var12 + 0.06 * var11.method_19770(var0.field_1724.method_33571());
               if (!(var14 >= var8)) {
                  class_3965 var16 = blockAim(var0, var11.method_10062(), true);
                  if (var16 != null) {
                     var7 = var16;
                     var8 = var14;
                  }
               }
            }
         }
      }

      return var7;
   }

   static boolean source(class_310 var0, class_2338 var1) {
      return loaded(var0, var1)
         && var0.field_1687.method_8320(var1).method_27852(class_2246.field_10382)
         && var0.field_1687.method_8316(var1).method_15767(class_3486.field_15517)
         && var0.field_1687.method_8316(var1).method_15771();
   }

   static boolean alliesIn(class_310 var0, class_238 var1, boolean var2) {
      return !var0.field_1687
         .method_8333(var0.field_1724, var1, var2x -> var2x instanceof class_1309 && dev.uwuclient.packages.duels.oa.p.friendly(var0.field_1724, var2x, var2))
         .isEmpty();
   }

   static a.b trap(class_310 var0, class_1309 var1, dev.uwuclient.packages.duels.eg.p var2, int var3, int var4, boolean var5, Set<class_2338> var6) {
      if (!var1.method_5799() && webs(var0, var1.method_5829()).isEmpty()) {
         class_238 var7 = var2.predict(var0, var1, var3, var4);
         class_238 var8 = var2.predict(var0, var1, var3, var4 + 1);
         if (!webs(var0, var7).isEmpty()) {
            return null;
         } else {
            a.b var9 = null;
            double var10 = 0.0;

            for (class_2338 var13 : class_2338.method_10097(
               class_2338.method_49637(var7.field_1323, var7.field_1322, var7.field_1321),
               class_2338.method_49637(var7.field_1320, var7.field_1322 + 0.85, var7.field_1324)
            )) {
               class_238 var14 = new class_238(var13);
               double var15 = Math.min(dev.uwuclient.packages.duels.eg.p.overlap(var7, var14), dev.uwuclient.packages.duels.eg.p.overlap(var8, var14));
               if (!(var15 <= var10)
                  && !var6.contains(var13)
                  && replaceable(var0, var13, false)
                  && !var14.method_1014(0.15).method_994(var0.field_1724.method_5829().method_18804(var0.field_1724.method_18798()))
                  && !alliesIn(var0, var14.method_1014(0.15), var5)) {
                  a.b var17 = webFace(var0, var13);
                  if (var17 != null) {
                     var9 = var17;
                     var10 = var15;
                  }
               }
            }

            return var9;
         }
      } else {
         return null;
      }
   }

   private static a.b webFace(class_310 var0, class_2338 var1) {
      a.b var2 = placement(var0, var1, false);
      if (var2 != null) {
         return var2;
      } else {
         class_2338 var3 = var1.method_10074();
         if (!inert(var0, var3)) {
            return null;
         } else {
            class_243 var4 = var0.field_1724.method_33571();
            class_243 var5 = var3.method_46558().method_1031(0.0, 0.499, 0.0);
            class_243 var6 = var4.method_1020(var5).method_18805(1.0, 0.0, 1.0).method_1029().method_1021(0.42);

            for (class_243 var8 : List.of(
               var5.method_1019(var6), var5.method_1031(-var6.field_1350, 0.0, var6.field_1352), var5.method_1031(var6.field_1350, 0.0, -var6.field_1352)
            )) {
               class_3965 var9 = clip(var0, var4, var8, false);
               if (var9.method_17783() == class_240.field_1332
                  && var9.method_17777().equals(var3)
                  && var9.method_17780() == class_2350.field_11036
                  && reach(var0, var4, var9.method_17784())
                  && !entityInRay(var0, var4, var9.method_17784())) {
                  return new a.b(var1.method_10062(), var9);
               }
            }

            return null;
         }
      }
   }

   static class_3965 aligned(class_310 var0, class_3965 var1, boolean var2) {
      class_746 var3 = var0.field_1724;
      M1706 var4 = (M1706)var3;
      class_243 var5 = new class_243(var4.uwuclient$xLast(), var4.uwuclient$yLast() + var3.method_5751(), var4.uwuclient$zLast());
      class_3965 var6 = clip(
         var0,
         var5,
         var5.method_1019(class_243.method_1030(var4.uwuclient$xRotLast(), var4.uwuclient$yRotLast()).method_1021(var3.method_55754() - 0.05)),
         var2
      );
      class_3965 var7 = clip(var0, var3.method_33571(), var3.method_33571().method_1019(var3.method_5828(1.0F).method_1021(var3.method_55754() - 0.05)), var2);
      return var6.method_17783() == class_240.field_1332
            && var7.method_17783() == class_240.field_1332
            && var7.method_17777().equals(var1.method_17777())
            && var6.method_17777().equals(var1.method_17777())
            && var7.method_17780() == var1.method_17780()
            && var6.method_17780() == var1.method_17780()
            && reach(var0, var5, var6.method_17784())
            && reach(var0, var3.method_33571(), var7.method_17784())
         ? var7
         : null;
   }

   static boolean entityInRay(class_310 var0, class_243 var1, class_243 var2) {
      for (class_1297 var4 : var0.field_1687
         .method_8333(var0.field_1724, new class_238(var1, var2).method_1014(1.0), var0x -> var0x.method_5863() && !var0x.method_7325())) {
         if (var4.method_5829().method_1006(var1) || var4.method_5829().method_992(var1, var2).isPresent()) {
            return true;
         }
      }

      return false;
   }

   static boolean hazard(class_310 var0, class_2338 var1) {
      class_2680 var2 = var0.field_1687.method_8320(var1);
      return !var0.field_1687.method_8316(var1).method_15769()
         || var2.method_26164(class_3481.field_21952)
         || var2.method_27852(class_2246.field_10343)
         || var2.method_27852(class_2246.field_10029)
         || var2.method_27852(class_2246.field_10092)
         || var2.method_27852(class_2246.field_17350)
         || var2.method_27852(class_2246.field_23860)
         || var2.method_27852(class_2246.field_27879)
         || var2.method_27852(class_2246.field_16999)
         || var2.method_27852(class_2246.field_10606)
         || var2.method_27852(class_2246.field_28048);
   }

   private static boolean solid(class_310 var0, class_2338 var1) {
      return !var0.field_1687.method_8320(var1).method_26220(var0.field_1687, var1).method_1110();
   }

   private static boolean floor(class_310 var0, class_2338 var1) {
      return loaded(var0, var1) && !hazard(var0, var1) && var0.field_1687.method_8320(var1).method_26206(var0.field_1687, var1, class_2350.field_11036);
   }

   static a.p digEscape(class_310 var0, class_1309 var1, Set<class_2338> var2, boolean var3) {
      class_2338 var4 = var0.field_1724.method_24515();
      j var5 = new j(var0);
      a.p var6 = null;
      double var7 = Double.NEGATIVE_INFINITY;

      for (class_2350 var10 : class_2353.field_11062) {
         for (int var11 = 1; var11 <= 2; var11++) {
            a.p var12 = new a.p(var4, var10, var11);
            if (var12.safe(var0, var2, var3)) {
               class_2338 var13 = var12.next(var0);
               if (var13 != null && blockAim(var0, var13, false) != null) {
                  double var14 = k.exits(var5, j.cell(var12.goal())) - var11 * 4;

                  for (int var16 = 1; var16 <= var11; var16++) {
                     class_2338 var17 = var4.method_10079(var10, var16);

                     for (class_2338 var19 : List.of(var17, var17.method_10084())) {
                        if (solid(var0, var19)) {
                           var14 -= var0.field_1687.method_8320(var19).method_26214(var0.field_1687, var19);
                        }
                     }
                  }

                  if (var1 != null && var12.goal().method_1025(var1.method_73189()) < 2.0) {
                     var14 -= 8.0;
                  }

                  if (var14 > var7) {
                     var7 = var14;
                     var6 = var12;
                  }
               }
               break;
            }
         }
      }

      return var6;
   }

   static class_2338 towerSupport(class_310 var0, class_243 var1) {
      class_2338 var2 = class_2338.method_49638(var1.method_1031(0.0, -0.05, 0.0));
      if (var2.method_10264() > var0.field_1724.method_24515().method_10264() && inert(var0, var2) && diggable(var0, var2)) {
         int var3 = 0;

         for (class_2350 var5 : class_2353.field_11062) {
            if (solid(var0, var2.method_10093(var5))) {
               var3++;
            }
         }

         return var3 <= 1 && blockAim(var0, var2, false) != null ? var2 : null;
      } else {
         return null;
      }
   }

   static a.b pillar(class_310 var0, class_2338 var1) {
      class_746 var2 = var0.field_1724;
      if (floor(var0, var1.method_10074())
         && inert(var0, var1.method_10074())
         && replaceable(var0, var1, false)
         && !(Math.abs(var2.method_23317() - var1.method_10263() - 0.5) > 0.27)
         && !(Math.abs(var2.method_23321() - var1.method_10260() - 0.5) > 0.27)
         && var0.field_1687.method_8333(var2, new class_238(var1), var0x -> !var0x.method_7325() && var0x.field_23807).isEmpty()) {
         for (int var3 = 1; var3 <= 3; var3++) {
            class_2338 var4 = var1.method_10086(var3);
            if (!loaded(var0, var4) || hazard(var0, var4) || solid(var0, var4)) {
               return null;
            }
         }

         class_243 var6 = var2.method_33571();
         class_243 var7 = new class_243(var6.field_1352, var1.method_10264() - 0.01, var6.field_1350);
         class_3965 var5 = clip(var0, var6, var7, false);
         return var5.method_17783() == class_240.field_1332
               && var5.method_17777().equals(var1.method_10074())
               && var5.method_17780() == class_2350.field_11036
               && reach(var0, var6, var5.method_17784())
               && !entityInRay(var0, var6, var5.method_17784())
            ? new a.b(var1, var5)
            : null;
      } else {
         return null;
      }
   }

   static int blockedSides(class_310 var0) {
      int var1 = 0;

      for (class_2350 var3 : class_2353.field_11062) {
         if (blocked(var0, var3)) {
            var1++;
         }
      }

      return var1;
   }

   static boolean corner(class_310 var0) {
      return (blocked(var0, class_2350.field_11034) || blocked(var0, class_2350.field_11039))
         && (blocked(var0, class_2350.field_11043) || blocked(var0, class_2350.field_11035));
   }

   private static boolean blocked(class_310 var0, class_2350 var1) {
      class_238 var2 = var0.field_1724.method_5829().method_1011(0.005).method_989(var1.method_10148() * 0.75, 0.0, var1.method_10165() * 0.75);
      return var0.field_1687.method_20812(var0.field_1724, var2).iterator().hasNext();
   }

   static boolean diggable(class_310 var0, class_2338 var1) {
      return diggable(var0, var1, false);
   }

   static boolean diggable(class_310 var0, class_2338 var1, boolean var2) {
      if (loaded(var0, var1) && var0.field_1687.method_8316(var1).method_15769()) {
         class_2680 var3 = var0.field_1687.method_8320(var1);
         float var4 = var3.method_26214(var0.field_1687, var1);
         return !hazard(var0, var1)
            && var4 >= 0.0F
            && (var4 <= 5.0F || var2 && var3.method_27852(class_2246.field_10540))
            && !var3.method_31709()
            && !var3.method_27852(class_2246.field_23152)
            && !alliesIn(var0, new class_238(var1), true);
      } else {
         return false;
      }
   }

   static class_243 swimExit(class_310 var0, class_1309 var1, class_243 var2) {
      class_243 var3 = var0.field_1724.method_73189();
      j var4 = new j(var0);
      class_243 var5 = null;
      double var6 = Double.NEGATIVE_INFINITY;

      for (int var8 = 0; var8 < 16; var8++) {
         double var9 = var8 * Math.PI / 8.0;
         class_243 var11 = var3.method_1031(Math.cos(var9) * 1.5, 0.0, Math.sin(var9) * 1.5);
         boolean var12 = true;

         for (int var13 = 1; var13 <= 8; var13++) {
            class_243 var14 = var3.method_35590(var11, var13 / 8.0);
            class_2338 var15 = class_2338.method_49638(var14);
            if (!loaded(var0, var15) || !loaded(var0, var15.method_10084()) || var0.field_1687.method_8316(var15).method_15767(class_3486.field_15518)) {
               var12 = false;
               break;
            }

            double var16 = var0.field_1724.method_17681() / 2.0;
            double var18 = var0.field_1724.method_5869() ? 0.6 : var0.field_1724.method_17682();
            class_238 var20 = new class_238(
               var14.field_1352 - var16,
               var14.field_1351 + 0.002,
               var14.field_1350 - var16,
               var14.field_1352 + var16,
               var14.field_1351 + var18,
               var14.field_1350 + var16
            );
            if (!var0.field_1687.method_8587(var0.field_1724, var20)) {
               var12 = false;
               break;
            }

            if (!var0.field_1687.method_8316(var15).method_15767(class_3486.field_15517) && !var4.clear(var14, true)) {
               var12 = false;
               break;
            }
         }

         if (var12) {
            double var21 = var0.field_1687.method_8316(class_2338.method_49638(var11)).method_15769() ? 8.0 : 0.0;
            if (var2 != null) {
               var21 += (var3.method_1022(var2) - var11.method_1022(var2)) * 4.0;
            } else if (var1 != null) {
               var21 += Math.min(6.0, var11.method_1022(var1.method_73189())) * 0.3;
            }

            if (var21 > var6) {
               var6 = var21;
               var5 = var11;
            }
         }
      }

      return var5;
   }

   static boolean standingRoom(class_310 var0, class_243 var1) {
      double var2 = var0.field_1724.method_17681() / 2.0;
      return var0.field_1687
         .method_8587(
            var0.field_1724,
            new class_238(
               var1.field_1352 - var2, var1.field_1351 + 0.002, var1.field_1350 - var2, var1.field_1352 + var2, var1.field_1351 + 1.8, var1.field_1350 + var2
            )
         );
   }

   static a.x lowWaterPassage(class_310 var0) {
      class_2338 var1 = var0.field_1724.method_24515();
      a.b var2 = placement(var0, var1.method_10084(), true);
      if (var2 != null && !(Boolean)var0.field_1687.method_75728().method_75697(class_12206.field_63755, var1)) {
         j var3 = new j(var0);

         for (class_2350 var5 : class_2353.field_11062) {
            boolean var6 = false;

            for (int var7 = 1; var7 <= 5; var7++) {
               class_2338 var8 = var1.method_10079(var5, var7);
               if (!loaded(var0, var8)
                  || !loaded(var0, var8.method_10084())
                  || hazard(var0, var8)
                  || !loaded(var0, var8.method_10074())
                  || !var0.field_1687.method_8320(var8.method_10074()).method_26206(var0.field_1687, var8.method_10074(), class_2350.field_11036)) {
                  break;
               }

               class_243 var9 = new class_243(var8.method_10263() + 0.5, var1.method_10264(), var8.method_10260() + 0.5);
               double var10 = var0.field_1724.method_17681() / 2.0;
               if (!var0.field_1687
                  .method_8587(
                     var0.field_1724,
                     new class_238(
                        var9.field_1352 - var10,
                        var9.field_1351 + 0.002,
                        var9.field_1350 - var10,
                        var9.field_1352 + var10,
                        var9.field_1351 + 0.6,
                        var9.field_1350 + var10
                     )
                  )) {
                  break;
               }

               if (standingRoom(var0, var9) && var3.clear(var9, true)) {
                  if (var6) {
                     return new a.x(var2, var9);
                  }
                  break;
               }

               var6 = true;
            }
         }

         return null;
      } else {
         return null;
      }
   }

record b(class_2338 destination, class_3965 hit) {
}

   record p(class_2338 start, class_2350 direction, int depth) {
      class_2338 end() {
         return this.start.method_10079(this.direction, this.depth + 1);
      }

      class_243 goal() {
         return this.end().method_61082();
      }

      class_2338 next(class_310 var1) {
         for (int var2 = 1; var2 <= this.depth; var2++) {
            class_2338 var3 = this.start.method_10079(this.direction, var2);
            if (a.solid(var1, var3.method_10084())) {
               return var3.method_10084();
            }

            if (a.solid(var1, var3)) {
               return var3;
            }
         }

         return null;
      }

      boolean safe(class_310 var1, Set<class_2338> var2, boolean var3) {
         for (int var4 = 1; var4 <= this.depth + 1; var4++) {
            class_2338 var5 = this.start.method_10079(this.direction, var4);
            if (!a.floor(var1, var5.method_10074())) {
               return false;
            }

            for (class_2338 var7 : List.of(var5, var5.method_10084())) {
               if (!a.loaded(var1, var7)) {
                  return false;
               }

               if (a.solid(var1, var7)) {
                  if (var4 > this.depth || var2.contains(var7) || !a.diggable(var1, var7, var3)) {
                     return false;
                  }
               } else if (a.hazard(var1, var7) && !var1.field_1687.method_8320(var7).method_27852(class_2246.field_10382)) {
                  return false;
               }
            }
         }

         return true;
      }

}

   record x(a.b water, class_243 exit) {
}
}