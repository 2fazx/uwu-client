package dev.uwuclient.packages.client.ew;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ef.a;
import dev.uwuclient.ew.k;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1706;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.client.qr.h;
import dev.uwuclient.packages.client.qr.p;
import dev.uwuclient.packages.client.qs.xk;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10185;
import net.minecraft.class_1268;
import net.minecraft.class_1747;
import net.minecraft.class_1750;
import net.minecraft.class_1799;
import net.minecraft.class_2248;
import net.minecraft.class_2269;
import net.minecraft.class_2272;
import net.minecraft.class_2312;
import net.minecraft.class_2323;
import net.minecraft.class_2328;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2349;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2401;
import net.minecraft.class_2428;
import net.minecraft.class_243;
import net.minecraft.class_2533;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2741;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4050;
import net.minecraft.class_4969;
import net.minecraft.class_5134;
import net.minecraft.class_5545;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_9275;
import net.minecraft.class_9334;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class b {
   private static final double LOOKAHEAD = 1.65;
   private static final double LOOKAHEAD_STEP = 0.15;
   private static final double PAST_PLANE = 0.06;
   private static final double HOP_SPEED = 0.03;
   private static class_638 level;
   private static class_746 player;
   private static f.j planned;
   private static class_3965 click;
   private static boolean clickNeedsShift;
   private static boolean relyOnClick;
   private static boolean clickDone;
   private static class_1268 hand;
   private static class_1268 guardHand;
   private static boolean active;
   private static boolean sneak;
   private static boolean ownsRotation;
   private static boolean brakeAir;
   private static class_10185 steer;
   private static float inputYaw;
   private static float lastViewYaw;
   private static boolean headingSeeded;
   private static boolean emptyGuard;
   private static boolean hopping;
   private static boolean jump;
   private static boolean preparingHop;
   private static boolean hopPlaced;
   private static int hopLayer;
   private static int hopTick;
   private static double hopFeet;
   private static class_2350 hopFace;
   private static double hopPlane;
   private static boolean bridgeAnchored;
   private static int bridgeLayer;
   private static double bridgeFeet;
   private static double groundFeet;
   private static int groundTick = -1073741824;
   private static int nextAttempt;
   private static int lastAttempt = Integer.MIN_VALUE;
   private static int placements;

   private b() {
   }

   public static boolean active() {
      return active;
   }

   public static boolean sneaking() {
      return sneak || relyOnClick && !clickDone;
   }

   public static int placements() {
      return placements;
   }

   public static String trace() {
      return "active="
         + active
         + " sneak="
         + sneak
         + " click="
         + (click == null ? "-" : click.method_17777().method_23854() + "/" + click.method_17780())
         + " planned="
         + (planned == null ? "-" : planned.target().method_23854())
         + " hop="
         + preparingHop
         + "/"
         + hopping
         + "/"
         + hopPlaced
         + " jump="
         + jump
         + " steer="
         + (steer == null ? "-" : steer)
         + " brakeAir="
         + brakeAir;
   }

   public static boolean tick(class_310 var0) {
      if (level != var0.field_1687 || player != var0.field_1724) {
         reset();
         level = var0.field_1687;
         player = var0.field_1724;
         placements = 0;
      }

      planned = null;
      click = null;
      clickNeedsShift = false;
      clickDone = false;
      relyOnClick = false;
      steer = null;
      active = false;
      sneak = false;
      brakeAir = false;
      jump = false;
      preparingHop = false;
      class_746 var1 = var0.field_1724;
      if (var1 != null && var1.method_24828()) {
         groundFeet = var1.method_23318();
         groundTick = var1.field_6012;
      }

      if (hopping && var1 != null && (var1.field_6012 - hopTick > 18 || var1.field_6012 > hopTick + 1 && var1.method_24828())) {
         hopping = false;
      }

      k var2 = y.VELOCITY;
      if (var2.enabled() && ready(var0, var1)) {
         if (var1.method_24828() && !hopping) {
            anchor(var1.method_23318());
         } else if (!bridgeAnchored) {
            anchor(groundFeet);
         }

         if (headingSeeded && !var2.silentAim.enabled()) {
            inputYaw = inputYaw + class_3532.method_15393(var1.method_36454() - lastViewYaw);
         } else {
            inputYaw = var1.method_36454();
         }

         headingSeeded = true;
         lastViewYaw = var1.method_36454();
         class_243 var3 = movement(var0, inputYaw);
         boolean var4 = var3.method_37268() >= 1.0E-6;
         hand = blockHand(var1);
         if (hand != null || emptyGuard && guardHand != null && var1.method_5998(guardHand).method_7960()) {
            if (hand != null) {
               emptyGuard = true;
               guardHand = hand;
            }

            active = true;
            boolean var5 = var1.method_24828();
            int var6 = hopping ? hopLayer : bridgeLayer;
            class_243 var7 = var1.method_18798();
            class_243 var8 = predictedStep(var1, var3, var4, var5);
            f.j var9 = hand == null || !var4 && !hopping ? null : clickable(var0, var1, var3, var6);
            boolean var10 = var9 != null && clickNeedsShift && (!var1.method_71091().comp_3164() || !var1.field_3913.field_54155.comp_3164());
            if (var10) {
               click = null;
            }

            f.j var11 = null;
            if (click == null && hand != null && var4 && var5 && !hopping && var1.method_23318() - Math.floor(var1.method_23318()) > 0.4) {
               var11 = stepUp(var0, var1, var3, var6);
            }

            class_238 var12 = var1.method_5829().method_989(0.0, bridgeFeet - var1.method_23318(), 0.0);
            double var13 = var2.edgeMargin.get();
            class_238 var15 = var12.method_989(var8.field_1352 + var3.field_1352 * var13, 0.0, var8.field_1350 + var3.field_1350 * var13);
            boolean var16;
            if (var5) {
               var16 = f.hasSupport(var0.field_1687, var1, var12.method_989(var8.field_1352, 0.0, var8.field_1350), 0.6)
                  && f.hasSupport(var0.field_1687, var1, var15, 0.6);
            } else {
               class_238 var17 = var12.method_35580(0.2, 0.0, 0.2);
               double var18 = Math.max(0.22, Math.min(0.45, var7.method_37267() * 1.5 + var13));
               class_243 var20 = new class_243(var7.field_1352, 0.0, var7.field_1350).method_1021(2.5);
               if (var20.method_37267() > 0.45) {
                  var20 = var20.method_1029().method_1021(0.45);
               }

               var16 = f.hasSupport(var0.field_1687, var1, var17, 0.6)
                  && f.hasSupport(var0.field_1687, var1, var17.method_997(var3.method_1021(var18)), 0.6)
                  && f.hasSupport(var0.field_1687, var1, var17.method_997(var20), 0.6);
               brakeAir = !var16;
            }

            boolean var21 = hopping || !var5 || var0.field_1690.field_1903.method_1434() || var10 || clickNeedsShift;
            sneak = var21 || !var16 && (click == null || !covers(var15, var9.target()));
            relyOnClick = !var16 && !sneak;
            if (!var4 && click == null && var11 == null && !hopping) {
               sneak = sneak | (var5 && !f.hasSupport(var0.field_1687, var1, var12.method_35580(0.2, 0.0, 0.2), 0.6));
               if (!sneak) {
                  active = false;
                  return releaseRotation(var0);
               } else {
                  if (ownsRotation && p.active()) {
                     p.hold();
                  }

                  return true;
               }
            } else if (hand == null) {
               return true;
            } else {
               float var22 = var1.method_36454();
               if (var11 != null) {
                  preparingHop = true;
                  sneak = true;
                  steer = brake(var7, var22, 0.05);
                  if (var7.method_37267() < 0.03) {
                     jump = true;
                     hopping = true;
                     hopPlaced = false;
                     hopLayer = var6;
                     hopFeet = var1.method_23318();
                     hopTick = var1.field_6012;
                     hopFace = var11.hit().method_17780();
                     hopPlane = hopFace.method_10166() == class_2351.field_11048
                        ? var11.hit().method_17784().field_1352
                        : var11.hit().method_17784().field_1350;
                     steer = new class_10185(false, false, false, false, false, true, false);
                  }
               } else if (hopping && !hopPlaced && hopFace != null) {
                  class_243 var19 = new class_243(-hopFace.method_10148(), 0.0, -hopFace.method_10165());
                  steer = pastPlane(var1.method_33571(), hopFace, hopPlane) > 0.16 ? along(var19, var22) : brake(var7, var22, 0.005);
               }

               if (click != null) {
                  M1706 var23 = (M1706)var1;
                  claimRotation();
                  if (var2.silentAim.enabled()) {
                     p.turnDirect(var1, var23.uwuclient$yRotLast(), var23.uwuclient$xRotLast(), 360.0F);
                  } else {
                     var1.method_36456(var1.method_36454() + class_3532.method_15393(var23.uwuclient$yRotLast() - var1.method_36454()));
                     var1.method_36457(var23.uwuclient$xRotLast());
                     lastViewYaw = var1.method_36454();
                  }

                  if (!sameFace(raycast(var0, var1, p.yaw(var1), p.pitch(var1)), click)) {
                     click = null;
                     sneak |= !var16;
                     relyOnClick = false;
                  }
               } else {
                  class_243 var24 = steer == null ? var3 : steerDirection(steer, var22);
                  class_243 var25 = steer == null ? var8 : predictedStep(var1, var24, var24.method_37268() >= 1.0E-6, var5);
                  if (sneak && var5 && !jump) {
                     var25 = backOff(var0, var1, var12, var25);
                  }

                  aim(var0, var1, var2, var3, var4 || hopping, var25, var5, var6);
               }

               return true;
            }
         } else {
            return release(var0);
         }
      } else {
         return release(var0);
      }
   }

   private static void anchor(double var0) {
      bridgeAnchored = true;
      bridgeFeet = var0;
      bridgeLayer = class_3532.method_15357(var0 - 0.01);
   }

   private static List<f.j> candidates(class_310 var0, class_746 var1, class_243 var2, class_243 var3, class_243 var4, int var5, boolean var6) {
      class_243 var7 = new class_243(var3.field_1352 + var4.field_1352 * 0.72, bridgeFeet, var3.field_1350 + var4.field_1350 * 0.72);
      ArrayList var8 = new ArrayList();
      boolean var9 = Math.abs(var4.field_1352) > 0.2 && Math.abs(var4.field_1350) > 0.2;

      for (f.j var11 : f.findPlacements(var0.field_1687, var1, var2, var7, var5, var1.method_55754())) {
         class_243 var12 = var11.target().method_46558().method_1020(var3);
         double var13 = var12.field_1352 * var4.field_1352
            + var12.field_1350 * var4.field_1350
            + (!var9 && !var6 ? 0.0 : 0.5 * (Math.abs(var4.field_1352) + Math.abs(var4.field_1350)));
         if ((!(var4.method_37268() >= 1.0E-6) || !(var13 < 0.05)) && !(var12.method_37268() > 2.25)) {
            var8.add(var11);
         }
      }

      return var8;
   }

   private static f.j clickable(class_310 var0, class_746 var1, class_243 var2, int var3) {
      if (var1.field_6012 >= nextAttempt && var1.field_6012 != lastAttempt) {
         M1706 var4 = (M1706)var1;
         if (!p.active()
            || !(Math.abs(class_3532.method_15393(p.yaw(var1) - var4.uwuclient$yRotLast())) > 0.01F)
               && !(Math.abs(p.pitch(var1) - var4.uwuclient$xRotLast()) > 0.01F)) {
            class_3965 var5 = raycast(var0, var1, var4.uwuclient$yRotLast(), var4.uwuclient$xRotLast());
            if (var5.method_17783() == class_240.field_1332 && !var5.method_17781() && var5.method_17780().method_10166().method_10179()) {
               class_2338 var6 = var5.method_17777().method_10093(var5.method_17780());

               for (f.j var8 : candidates(var0, var1, var1.method_33571(), var1.method_73189(), var2, var3, !var1.method_24828())) {
                  if (var8.target().equals(var6) && var8.hit().method_17777().equals(var5.method_17777())) {
                     if (!placeableWithSentAim(var0, var1, hand, var6, var5)) {
                        return null;
                     }

                     click = var5;
                     clickNeedsShift = interactive(var0.field_1687.method_8320(var5.method_17777()), var5.method_17777());
                     return var8;
                  }
               }

               return null;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static f.j stepUp(class_310 var0, class_746 var1, class_243 var2, int var3) {
      for (f.j var5 : candidates(var0, var1, var1.method_33571(), var1.method_73189(), var2, var3, false)) {
         if (!placeable(var0, var1, hand, var5.target(), var5.hit(), b.e.CLICK) && placeable(var0, var1, hand, var5.target(), var5.hit(), b.e.STEP)) {
            return var5;
         }
      }

      return null;
   }

   private static void aim(class_310 var0, class_746 var1, k var2, class_243 var3, boolean var4, class_243 var5, boolean var6, int var7) {
      double var8 = var1.method_18381(sneak ? class_4050.field_18081 : class_4050.field_18076);
      double var10 = jump ? 0.42 : var5.field_1351;
      class_243 var12 = var1.method_73189().method_1031(var5.field_1352, var10, var5.field_1350);
      class_243 var13 = var12.method_1031(0.0, var8, 0.0);
      class_1799 var14 = var1.method_5998(hand);
      class_2680 var15 = var14.method_7909() instanceof class_1747 var16 ? var16.method_7711().method_9564() : null;
      boolean var37 = var15 != null && (var15.method_28498(class_2741.field_12485) || var15.method_28498(class_2741.field_12518));
      double var38 = var1.method_55754();
      class_243 var19 = null;
      class_243 var20 = null;
      boolean var21 = var4 && var3.method_37268() >= 1.0E-6;

      label152:
      for (double var22 = 0.0; var22 <= (var21 ? 1.65 : 0.0) + 1.0E-6; var22 += 0.15) {
         class_243 var24 = var13.method_1019(var3.method_1021(var22));
         class_243 var25 = var12.method_1019(var3.method_1021(var22));

         for (f.j var27 : candidates(var0, var1, var24, var25, var3, var7, !var6 || hopping)) {
            if (placeable(var0, var1, hand, var27.target(), var27.hit(), b.e.AIM) && (var22 != 0.0 || !var21 || !(pastPlane(var24, var27) < 0.06))) {
               class_243 var28 = var27.faceCentre(var37 ? var27.hit().method_17784().field_1351 : Double.NaN);
               if (!f.sees(var0.field_1687, var1, var24, var28, var27, var38)) {
                  var28 = var27.hit().method_17784();
               }

               planned = var27;
               var19 = var24;
               var20 = var28;
               break label152;
            }
         }
      }

      if (planned == null) {
         if (ownsRotation && p.active()) {
            p.hold();
         }
      } else {
         class_243 var39 = var20.method_1020(var19);
         float var23 = (float)(class_3532.method_15349(var39.field_1350, var39.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
         float var40 = (float)(-class_3532.method_15349(var39.field_1351, var39.method_37267()) * 180.0F / (float)Math.PI);
         boolean var41 = var2.silentAim.enabled();
         float var42 = var41 ? var1.method_36454() : inputYaw;
         float var43 = var42 + 45.0F * Math.round(class_3532.method_15393(var23 - var42) / 45.0F);

         for (float var31 : new float[]{0.0F, -45.0F, 45.0F}) {
            float var32 = var43 + var31;
            if (!(Math.abs(class_3532.method_15393(var32 - var23)) > 67.5F)) {
               float var33 = pitchFor(var0, var1, var19, var32, planned, var20.field_1351, var38);
               if (!Float.isNaN(var33)) {
                  var23 = var32;
                  var40 = var33;
                  break;
               }
            }
         }

         claimRotation();
         float var45 = var2.turnSpeed.floatValue() / 20.0F;
         float var46 = var41 ? p.yaw(var1) : var1.method_36454();
         float var47 = var41 ? p.pitch(var1) : var1.method_36455();
         float var48 = class_3532.method_15393(var23 - var46);
         float var49 = var46 + var48;
         if (Math.abs(var48) > var45) {
            float var50 = var46 + Math.signum(var48) * var45;
            double var34 = (var50 - var42) / 45.0;
            float var36 = (float)(var42 + 45.0 * (var48 > 0.0F ? Math.floor(var34) : Math.ceil(var34)));
            var49 = (var36 - var46) * Math.signum(var48) > 0.5F ? var36 : var50;
         }

         float var51 = class_3532.method_15393(((M1706)var1).uwuclient$yRotLast() - var46);
         float var52 = class_3532.method_15393(var49 - var46);
         if (var41 && Math.abs(var51) > 0.01F && var52 * var51 < 0.0F && Math.abs(var51) + Math.abs(var52) > 179.0F) {
            var49 = var46;
         }

         float var35 = class_3532.method_15363(var47 + class_3532.method_15363(var40 - var47, -var45, var45), -90.0F, 90.0F);
         if (var41) {
            p.turnDirect(var1, var49, var35, Float.MAX_VALUE);
         } else {
            p.reset();
            var1.method_36456(var1.method_36454() + class_3532.method_15393(var49 - var1.method_36454()));
            var1.method_36457(var35);
            lastViewYaw = var1.method_36454();
         }
      }
   }

   private static float pitchFor(class_310 var0, class_746 var1, class_243 var2, float var3, f.j var4, double var5, double var7) {
      class_2350 var9 = var4.hit().method_17780();
      class_238 var10 = var4.support();
      boolean var11 = var9.method_10166() == class_2351.field_11048;
      double var12 = -class_3532.method_15374(var3 * (float) (Math.PI / 180.0));
      double var14 = class_3532.method_15362(var3 * (float) (Math.PI / 180.0));

      double var16 = switch (var9) {
         case field_11039 -> var10.field_1323;
         case field_11034 -> var10.field_1320;
         case field_11043 -> var10.field_1321;
         default -> var10.field_1324;
      };
      int var18 = var9.method_10171().method_10181();
      double var19 = -(var11 ? var12 : var14) * var18;
      double var21 = ((var11 ? var2.field_1352 : var2.field_1350) - var16) * var18;
      if (!(var19 < 0.05) && !(var21 <= 1.0E-4)) {
         double var23 = var21 / var19;
         double var25 = var11 ? var2.field_1350 + var14 * var23 : var2.field_1352 + var12 * var23;
         double var27 = var11 ? var10.field_1321 : var10.field_1323;
         double var29 = var11 ? var10.field_1324 : var10.field_1320;
         double var31 = Math.min(0.1, (var29 - var27) * 0.25);
         if (!(var25 < var27 + var31) && !(var25 > var29 - var31)) {
            class_243 var33 = var11 ? new class_243(var16, var5, var25) : new class_243(var25, var5, var16);
            return !f.sees(var0.field_1687, var1, var2, var33, var4, var7)
               ? Float.NaN
               : (float)(Math.atan2(var2.field_1351 - var5, var23) * 180.0F / (float)Math.PI);
         } else {
            return Float.NaN;
         }
      } else {
         return Float.NaN;
      }
   }

   private static void claimRotation() {
      if (!ownsRotation) {
         p.reset();
         ownsRotation = true;
      }
   }

   private static double pastPlane(class_243 var0, f.j var1) {
      class_2350 var2 = var1.hit().method_17780();
      class_243 var3 = var1.hit().method_17784();
      return pastPlane(var0, var2, var2.method_10166() == class_2351.field_11048 ? var3.field_1352 : var3.field_1350);
   }

   private static double pastPlane(class_243 var0, class_2350 var1, double var2) {
      return ((var1.method_10166() == class_2351.field_11048 ? var0.field_1352 : var0.field_1350) - var2) * var1.method_10171().method_10181();
   }

   private static class_243 predictedStep(class_746 var0, class_243 var1, boolean var2, boolean var3) {
      class_243 var4 = var0.method_18798();
      double var5 = 0.0;
      if (var2) {
         if (var3) {
            class_2338 var7 = class_2338.method_49637(var0.method_23317(), var0.method_23318() - 0.5000001, var0.method_23321());
            float var8 = var0.method_73183().method_8320(var7).method_26204().method_9499();
            var5 = var0.method_6029() * (0.21600002 / (var8 * var8 * var8));
         } else {
            var5 = var0.method_5624() ? 0.026 : 0.02;
         }

         if (var0.method_5715()) {
            var5 *= var0.method_45325(class_5134.field_51584);
         }
      }

      return new class_243(var4.field_1352 + var1.field_1352 * var5, var3 ? 0.0 : var4.field_1351, var4.field_1350 + var1.field_1350 * var5);
   }

   private static class_243 backOff(class_310 var0, class_746 var1, class_238 var2, class_243 var3) {
      double var4 = var3.field_1352;
      double var6 = var3.field_1350;
      double var8 = Math.signum(var4) * 0.05;
      double var10 = Math.signum(var6) * 0.05;
      float var12 = var1.method_49476();

      while (var4 != 0.0 && !f.hasSupport(var0.field_1687, var1, var2.method_989(var4, 0.0, 0.0), var12)) {
         if (Math.abs(var4) <= 0.05) {
            var4 = 0.0;
         } else {
            var4 -= var8;
         }
      }

      while (var6 != 0.0 && !f.hasSupport(var0.field_1687, var1, var2.method_989(0.0, 0.0, var6), var12)) {
         if (Math.abs(var6) <= 0.05) {
            var6 = 0.0;
         } else {
            var6 -= var10;
         }
      }

      while (var4 != 0.0 && var6 != 0.0 && !f.hasSupport(var0.field_1687, var1, var2.method_989(var4, 0.0, var6), var12)) {
         var4 = Math.abs(var4) <= 0.05 ? 0.0 : var4 - var8;
         var6 = Math.abs(var6) <= 0.05 ? 0.0 : var6 - var10;
      }

      return new class_243(var4, var3.field_1351, var6);
   }

   private static boolean covers(class_238 var0, class_2338 var1) {
      return var0.field_1320 > var1.method_10263()
         && var0.field_1323 < var1.method_10263() + 1
         && var0.field_1324 > var1.method_10260()
         && var0.field_1321 < var1.method_10260() + 1;
   }

   private static class_10185 brake(class_243 var0, float var1, double var2) {
      return var0.method_37267() <= var2
         ? new class_10185(false, false, false, false, false, true, false)
         : along(new class_243(-var0.field_1352, 0.0, -var0.field_1350), var1);
   }

   private static class_10185 along(class_243 var0, float var1) {
      double var2 = Double.NEGATIVE_INFINITY;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            if (var6 != 0 || var7 != 0) {
               class_243 var8 = keyDirection(var6, var7, var1);
               double var9 = var8.field_1352 * var0.field_1352 + var8.field_1350 * var0.field_1350;
               if (var9 > var2) {
                  var2 = var9;
                  var4 = var6;
                  var5 = var7;
               }
            }
         }
      }

      return new class_10185(var4 > 0, var4 < 0, var5 > 0, var5 < 0, false, true, false);
   }

   private static class_243 steerDirection(class_10185 var0, float var1) {
      return keyDirection((var0.comp_3159() ? 1 : 0) - (var0.comp_3160() ? 1 : 0), (var0.comp_3161() ? 1 : 0) - (var0.comp_3162() ? 1 : 0), var1);
   }

   private static class_243 keyDirection(int var0, int var1, float var2) {
      double var3 = var2 * Math.PI / 180.0;
      return new class_243(var1 * Math.cos(var3) - var0 * Math.sin(var3), 0.0, var0 * Math.cos(var3) + var1 * Math.sin(var3)).method_1029();
   }

   private static boolean ready(class_310 var0, class_746 var1) {
      boolean var2 = qo.DEV && (a.unattended() || B2.m135());
      return var1 != null
         && var0.field_1687 != null
         && var0.field_1761 != null
         && !var0.method_1493()
         && var0.field_1755 == null
         && var0.method_18506() == null
         && (var0.field_1729.method_1613() || var2)
         && !t.driving()
         && !B2.m136()
         && var0.method_1560() == var1
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6113()
         && !var1.method_5765()
         && !xk.mounted()
         && !var1.method_31549().field_7479
         && !var1.method_6128()
         && !var1.method_5799()
         && !var1.method_5771()
         && !var1.method_6101()
         && (
            var1.method_24828()
               || bridgeAnchored && var1.method_23318() >= bridgeFeet - 0.1
               || !bridgeAnchored && var1.field_6012 - groundTick <= 25 && var1.method_23318() >= groundFeet - 0.1
         )
         && !var1.method_6115()
         && !var1.method_3144()
         && !var0.field_1690.field_1904.method_1434()
         && !var0.field_1690.field_1886.method_1434()
         && !var0.field_1761.method_2923();
   }

   private static class_243 movement(class_310 var0, float var1) {
      int var2 = (var0.field_1690.field_1894.method_1434() ? 1 : 0) - (var0.field_1690.field_1881.method_1434() ? 1 : 0);
      int var3 = (var0.field_1690.field_1913.method_1434() ? 1 : 0) - (var0.field_1690.field_1849.method_1434() ? 1 : 0);
      return keyDirection(var2, var3, var1);
   }

   private static class_1268 blockHand(class_746 var0) {
      for (class_1268 var4 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
         class_1799 var5 = var0.method_5998(var4);
         if (!var5.method_7960()
            && var5.method_7909() instanceof class_1747 var6
            && !(var6.method_7711() instanceof class_2346)
            && !var0.method_7357().method_7904(var5)
            && !var6.method_7711().method_9564().method_26220(var0.method_73183(), var0.method_24515()).method_1110()) {
            return var4;
         }
      }

      return null;
   }

   private static boolean interactive(class_2680 var0, class_2338 var1) {
      class_2248 var2 = var0.method_26204();
      return var0.method_31709()
         || var0.method_26196(level, var1) != null
         || var2 instanceof class_2428
         || var2 instanceof class_4969
         || var2 instanceof class_2328
         || var2 instanceof class_2323
         || var2 instanceof class_2533
         || var2 instanceof class_2349
         || var2 instanceof class_2269
         || var2 instanceof class_2401
         || var2 instanceof class_2312
         || var2 instanceof class_2272
         || var2 instanceof class_5545;
   }

   private static boolean placeableWithSentAim(class_310 var0, class_746 var1, class_1268 var2, class_2338 var3, class_3965 var4) {
      M1706 var5 = (M1706)var1;
      float var6 = var1.method_36454();
      float var7 = var1.method_36455();
      var1.method_36456(var5.uwuclient$yRotLast());
      var1.method_36457(var5.uwuclient$xRotLast());

      boolean var8;
      try {
         var8 = placeable(var0, var1, var2, var3, var4, b.e.CLICK);
      } finally {
         var1.method_36456(var6);
         var1.method_36457(var7);
      }

      return var8;
   }

   private static boolean placeable(class_310 var0, class_746 var1, class_1268 var2, class_2338 var3, class_3965 var4, b.e var5) {
      if (var0.field_1687.method_8621().method_11952(var3) && var0.field_1687.method_22340(var3) && !var0.field_1687.method_31606(var3) && var1.method_7294()) {
         class_1799 var6 = var1.method_5998(var2);
         if (!var6.method_7960()
            && var6.method_7909() instanceof class_1747 var7
            && !(var7.method_7711() instanceof class_2346)
            && !var1.method_7357().method_7904(var6)) {
            class_1750 var16 = new class_1750(var1, var2, var6, var4);
            if (var16.method_7716() && var16.method_8037().equals(var3)) {
               class_2680 var9 = var7.method_7711().method_9605(var16);
               if (var9 == null) {
                  return false;
               } else {
                  class_9275 var10 = (class_9275)var6.method_58694(class_9334.field_49623);
                  if (var10 != null) {
                     var9 = var10.method_57415(var9);
                  }

                  class_265 var11 = var9.method_26194(var0.field_1687, var3, class_3726.method_16195(var1));
                  if (var11.method_1110()) {
                     return false;
                  } else {
                     double var12 = var3.method_10264() + var11.method_1107().field_1325;
                     double var14 = hopping ? hopFeet : bridgeFeet;
                     if (!(var12 < var14 - 0.6) && !(var12 > var14 + var1.method_49476() + 1.0E-5) && var9.method_26184(var0.field_1687, var3)) {
                        return switch (var5) {
                           case CLICK -> var0.field_1687.method_8628(var9, var3, class_3726.method_67715(var1));
                           case AIM -> true;
                           case STEP -> var12 > var1.method_23318() + 0.1
                              && var11.method_1090().stream().anyMatch(var2x -> var2x.method_996(var3).method_994(var1.method_5829()));
                        };
                     } else {
                        return false;
                     }
                  }
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void beforeMovement(class_310 var0) {
      class_746 var1 = var0.field_1724;
      class_3965 var2 = click;
      if (active
         && var1 != null
         && var1 == player
         && var2 != null
         && hand != null
         && ready(var0, var1)
         && var1.field_6012 >= nextAttempt
         && var1.field_6012 != lastAttempt) {
         M1706 var3 = (M1706)var1;
         if (!clickNeedsShift || var1.method_71091().comp_3164() && var1.field_3913.field_54155.comp_3164()) {
            class_3965 var4 = raycast(var0, var1, var3.uwuclient$yRotLast(), var3.uwuclient$xRotLast());
            class_3965 var5 = raycast(var0, var1, p.yaw(var1), p.pitch(var1));
            if (sameFace(var4, var2) && sameFace(var5, var2)) {
               float var6 = var1.method_36454();
               float var7 = var1.method_36455();
               var1.method_36456(var3.uwuclient$yRotLast());
               var1.method_36457(var3.uwuclient$xRotLast());
               class_2338 var8 = var4.method_17777().method_10093(var4.method_17780());

               try {
                  if (!placeable(var0, var1, hand, var8, var4, b.e.CLICK)) {
                     return;
                  }

                  lastAttempt = var1.field_6012;
                  nextAttempt = var1.field_6012 + y.VELOCITY.placeDelay.intValue();
                  if (var0.field_1761.method_2896(var1, hand, var4) instanceof class_9860 var10 && var10.comp_2909() == class_9861.field_52427) {
                     var1.method_6104(hand);
                  }

                  if (!var0.field_1687.method_8320(var8).method_45474()) {
                     placements++;
                     clickDone = true;
                     if (hopping) {
                        hopPlaced = true;
                     }
                  }
               } finally {
                  var1.method_36456(var6);
                  var1.method_36457(var7);
               }
            }
         }
      }
   }

   private static class_3965 raycast(class_310 var0, class_746 var1, float var2, float var3) {
      class_243 var4 = var1.method_33571();
      class_243 var5 = var4.method_1019(p.direction(var2, var3).method_1021(var1.method_55754()));
      return var0.field_1687.method_17742(new class_3959(var4, var5, class_3960.field_17559, class_242.field_1348, var1));
   }

   private static boolean sameFace(class_3965 var0, class_3965 var1) {
      return var0.method_17783() == class_240.field_1332
         && !var0.method_17781()
         && var0.method_17780() == var1.method_17780()
         && var0.method_17777().equals(var1.method_17777());
   }

   public static class_10185 shapeInput(class_10185 var0) {
      if (!active) {
         return var0;
      } else {
         class_10185 var1 = withShift(var0, var0.comp_3164() || sneak || relyOnClick && !clickDone);
         if (jump) {
            var1 = new class_10185(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162(), true, var1.comp_3164(), false);
         }

         if (steer != null) {
            return new class_10185(steer.comp_3159(), steer.comp_3160(), steer.comp_3161(), steer.comp_3162(), var1.comp_3163(), var1.comp_3164(), false);
         } else {
            if (brakeAir || preparingHop || hopping && !hopPlaced) {
               var1 = new class_10185(false, false, false, false, var1.comp_3163(), var1.comp_3164(), false);
            }

            if (!y.VELOCITY.silentAim.enabled() && player != null) {
               var1 = h.correct(var1, inputYaw, player.method_36454());
            }

            return var1;
         }
      }
   }

   private static class_10185 withShift(class_10185 var0, boolean var1) {
      return new class_10185(var0.comp_3159(), var0.comp_3160(), var0.comp_3161(), var0.comp_3162(), var0.comp_3163(), var1, var0.comp_3165());
   }

   private static boolean release(class_310 var0) {
      bridgeAnchored = false;
      brakeAir = false;
      steer = null;
      hopPlaced = false;
      preparingHop = false;
      jump = false;
      hopping = false;
      hopFace = null;
      emptyGuard = false;
      headingSeeded = false;
      return releaseRotation(var0);
   }

   private static boolean releaseRotation(class_310 var0) {
      if (!ownsRotation) {
         return false;
      } else {
         if (var0.field_1724 != null
            && var0.field_1687 != null
            && var0.field_1755 == null
            && var0.method_18506() == null
            && var0.field_1724.method_5805()
            && !var0.field_1724.method_5765()
            && !xk.mounted()) {
            p.release(var0.field_1724, y.VELOCITY.turnSpeed.floatValue() / 20.0F);
         } else {
            p.reset();
         }

         ownsRotation = p.active();
         return ownsRotation;
      }
   }

   public static void reset() {
      bridgeAnchored = false;
      hopPlaced = false;
      preparingHop = false;
      jump = false;
      hopping = false;
      emptyGuard = false;
      headingSeeded = false;
      brakeAir = false;
      sneak = false;
      active = false;
      steer = null;
      hopFace = null;
      planned = null;
      click = null;
      clickDone = false;
      relyOnClick = false;
      clickNeedsShift = false;
      hand = null;
      guardHand = null;
      nextAttempt = 0;
      lastAttempt = Integer.MIN_VALUE;
      groundTick = -1073741824;
      if (ownsRotation) {
         p.reset();
      }

      ownsRotation = false;
      level = null;
      player = null;
   }

private static enum e {
      CLICK,
      AIM,
      STEP;

}
}
