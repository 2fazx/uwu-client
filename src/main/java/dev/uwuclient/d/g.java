package dev.uwuclient.d;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1702;
import java.util.Locale;
import net.minecraft.class_10590;
import net.minecraft.class_10707;
import net.minecraft.class_12392;
import net.minecraft.class_1268;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3966;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_9362;

public final class g {
   private static final int FIGHT_TICKS = 100;
   private static final int ANSWER_TICKS = 20;
   private static final int SERVER_SLACK = 2;
   private static final int YOURS_TICKS = 30;
   private static class_746 sessionPlayer;
   private static int returnSlot = -1;
   private static int axeSlot = -1;
   private static int tappedAt;
   private static class_1309 slamTarget;
   private static class_1309 slamDue;
   private static int slamDueAt = -1073741824;
   private static class_1297 fightTarget;
   private static int fightAt = -1073741824;
   private static class_1297 tapTarget;
   private static int tapAt = -1073741824;
   private static boolean tapAnswered = true;
   private static int tapHurt;
   private static float tapSeconds = 5.0F;
   private static int devTaps;
   private static int devSwaps;
   private static int devAtOnce;
   private static int devSlams;
   private static int devBreaks;
   private static int devAuraTaps;

   private g() {
   }

   public static void tick(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 != sessionPlayer) {
         forget();
         sessionPlayer = var1;
      }

      if (var1 != null && var0.field_1761 != null) {
         c var2 = y.SHIELD_BREAKER;
         watchTap(var0, var1);
         if (returnSlot < 0 || var1.field_6012 == tappedAt || !giveBack(var0, var1, var2)) {
            if (var2.enabled()
               && var2.atOnce.enabled()
               && ready(var0, var1)
               && !othersClick(var0)
               && B0.m68() == null
               && var0.field_1765 instanceof class_3966 var3
               && var3.method_17782() instanceof class_1309 var4
               && fighting(var0, var1, var4)
               && B2.m6(var1, var4)
               && !recentlyTapped(var0, var1, var4)
               && breaker(var0, var1, var2, var3, true) >= 0) {
               B2.m27(var0);
               B0.m74(0);
               devAtOnce++;
            }
         }
      }
   }

   private static boolean giveBack(class_310 var0, class_746 var1, c var2) {
      if ((!var1.method_6115() || var1.method_6058() != class_1268.field_5808)
         && ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() <= 0
         && !B2.m2(var1)) {
         class_1661 var3 = var1.method_31548();
         int var4 = returnSlot;
         class_1309 var5 = slamTarget;
         boolean var6 = var3.method_67532() == axeSlot;
         returnSlot = -1;
         axeSlot = -1;
         slamTarget = null;
         if (!var6) {
            return false;
         } else {
            var3.method_61496(var4);
            if (var5 != null && var2.enabled() && var2.stunSlam.enabled() && smashes(var1, var5)) {
               slamDue = var5;
               slamDueAt = var1.field_6012;
               if (B0.m68() == null
                  && ready(var0, var1)
                  && B2.m6(var1, var5)
                  && var0.field_1765 instanceof class_3966 var7
                  && var7.method_17782() == var5
                  && !othersClick(var0)) {
                  B2.m27(var0);
                  B0.m74(0);
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private static boolean smashes(class_746 var0, class_1309 var1) {
      return var1.method_5805() && var0.method_6047().method_7909() instanceof class_9362 && class_9362.method_58659(var0) && !var0.method_24828();
   }

   public static void beforeAttack(class_310 var0) {
      class_746 var1 = var0.field_1724;
      c var2 = y.SHIELD_BREAKER;
      if (var2.enabled()
         && var1 != null
         && var0.field_1761 != null
         && ((M1702)var0).uwuclient$missTime() <= 0
         && !var1.method_3144()
         && !B0.m41()
         && var0.field_1765 instanceof class_3966 var3) {
         int var10 = breaker(var0, var1, var2, var3, false);
         if (var10 >= 0) {
            class_1309 var5 = (class_1309)var3.method_17782();
            class_1661 var6 = var1.method_31548();
            int var7 = var6.method_67532();
            if (var10 != var7) {
               class_1799 var8 = var1.method_6047();
               boolean var9 = var8.method_7909() instanceof class_9362 && class_9362.method_58659(var1) && var2.stunSlam.enabled();
               if (returnSlot < 0) {
                  returnSlot = var7;
               }

               axeSlot = var10;
               tappedAt = var1.field_6012;
               slamTarget = var9 ? var5 : null;
               var6.method_61496(var10);
               devSwaps++;
            }

            if (B0.m68() == var5) {
               devAuraTaps++;
            }

            noteTap(var0, var1, var5);
         }
      }
   }

   public static boolean autonomousNeedsTap(class_310 var0, class_746 var1, class_1309 var2) {
      watchTap(var0, var1);
      return var2 instanceof class_1657 && B2.m8(var1, var2, true, false) && B2.m128(var1, var2) && !recentlyTapped(var0, var1, var2);
   }

   public static boolean autonomousTap(class_310 var0, class_746 var1, class_1309 var2, boolean var3) {
      if (ready(var0, var1)
         && !B2.m9(var1, var2, var3)
         && autonomousNeedsTap(var0, var1, var2)
         && B2.m129(var1.method_6047())
         && !var1.method_7357().method_7904(var1.method_6047())) {
         class_12392 var4 = (class_12392)var1.method_6047().method_58695(class_9334.field_64680, class_12392.method_76734(var1));
         class_3966 var5 = B2.m7(var1, var1.method_36454(), var1.method_36455(), var2, var4.method_76739(var1));
         if (var5 != null && var4.method_76736(var1, var5.method_17784()) && B2.m6(var1, var2)) {
            noteTap(var0, var1, var2);
            var0.field_1761.method_2918(var1, var2);
            var1.method_6104(class_1268.field_5808);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void noteTap(class_310 var0, class_746 var1, class_1309 var2) {
      class_10590 var3 = (class_10590)var1.method_6047().method_58694(class_9334.field_55878);
      tapSeconds = var3 == null ? 5.0F : var3.comp_3602();
      tapTarget = var2;
      tapAt = var1.field_6012;
      tapAnswered = false;
      tapHurt = var2.field_6235;
      devTaps++;
      B2.m130(var1, var2, 20 + roundTrip(var0, var1));
   }

   private static void watchTap(class_310 var0, class_746 var1) {
      if (!tapAnswered && tapTarget instanceof class_1309 var2) {
         if (var2.method_31481() || !var2.method_6115() || var1.field_6012 - tapAt > 20 + roundTrip(var0, var1)) {
            tapAnswered = true;
         } else if (var2.field_6235 > tapHurt) {
            tapAnswered = true;
            B2.m130(var1, var2, 0);
         } else {
            tapHurt = var2.field_6235;
         }
      } else {
         tapAnswered = true;
      }
   }

   private static int breaker(class_310 var0, class_746 var1, c var2, class_3966 var3, boolean var4) {
      int var5 = var4 ? 0 : roundTrip(var0, var1) + 2;
      if (var3.method_17782() instanceof class_1657 var6
         && var6.method_5805()
         && !t.driving()
         && B2.m8(var1, var6, true, false)
         && !B2.m4(var6, var2.friends.enabled())
         && B2.m131(var1, var6, var5)) {
         class_1661 var10 = var1.method_31548();
         if (B2.m129(var1.method_6047())) {
            return var10.method_67532();
         } else {
            int var8 = axe(var1);
            if (var8 < 0) {
               return -1;
            } else {
               class_12392 var9 = (class_12392)var10.method_5438(var8).method_58695(class_9334.field_64680, class_12392.method_76734(var1));
               return var9.method_76736(var1, var3.method_17784()) ? var8 : -1;
            }
         }
      } else {
         return -1;
      }
   }

   private static int axe(class_746 var0) {
      class_1661 var1 = var0.method_31548();

      for (int var2 = 0; var2 < 9; var2++) {
         class_1799 var3 = var1.method_5438(var2);
         if (!var3.method_7960() && B2.m129(var3) && !var0.method_7357().method_7904(var3)) {
            return var2;
         }
      }

      return -1;
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      fightTarget = var1;
      fightAt = var0.field_6012;
      if (var1 == slamDue && slamDueAt == var0.field_6012 && var0.method_6047().method_7909() instanceof class_9362) {
         devSlams++;
      }
   }

   public static boolean passes(class_310 var0) {
      class_746 var1 = var0.field_1724;
      c var2 = y.SHIELD_BREAKER;
      if (!(var2.enabled() && var1 != null && var0.field_1761 != null && var0.field_1765 instanceof class_3966 var3)) {
         return false;
      } else {
         return var3.method_17782() == slamDue && slamDueAt == var1.field_6012 ? true : breaker(var0, var1, var2, var3, false) >= 0;
      }
   }

   public static boolean breaks(class_310 var0, class_746 var1) {
      c var2 = y.SHIELD_BREAKER;
      return var2.enabled() && var0.field_1765 instanceof class_3966 var3 && breaker(var0, var1, var2, var3, false) >= 0;
   }

   public static boolean hitsNow(class_310 var0, class_746 var1, class_1309 var2, class_3966 var3) {
      c var4 = y.SHIELD_BREAKER;
      if (!var4.enabled() || var3 == null || var3.method_17782() != var2 || var0.field_1761 == null) {
         return false;
      } else {
         return var2 == slamDue && slamDueAt == var1.field_6012
            ? smashes(var1, var2)
            : var4.atOnce.enabled() && !recentlyTapped(var0, var1, var2) && breaker(var0, var1, var4, var3, true) >= 0;
      }
   }

   public static boolean watching() {
      return y.SHIELD_BREAKER.enabled();
   }

   private static boolean ready(class_310 var0, class_746 var1) {
      return B2.m1(var0)
         && var0.method_1560() == var1
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6113()
         && !var1.method_6115()
         && !var1.method_3144()
         && !var0.field_1690.field_1904.method_1434()
         && !B0.m41()
         && !var1.method_5765()
         && !var0.field_1761.method_2923()
         && !B2.m2(var1)
         && !B2.m5(var1)
         && ((M1384)var0.field_1690.field_1904).uwuclient$clickCount() == 0
         && ((M1702)var0).uwuclient$missTime() <= 0;
   }

   private static boolean othersClick(class_310 var0) {
      return ((M1384)var0.field_1690.field_1886).uwuclient$clickCount() > 0 || y.AUTO_CLICKER.enabled() && var0.field_1690.field_1886.method_1434();
   }

   private static boolean fighting(class_310 var0, class_746 var1, class_1309 var2) {
      if (var2 == fightTarget && var1.field_6012 - fightAt <= 100) {
         return true;
      } else {
         class_1282 var3 = var1.method_6081();
         return var3 != null && var3.method_5529() == var2 || var0.field_1690.field_1886.method_1434() || y.TRIGGERBOT.enabled();
      }
   }

   private static boolean recentlyTapped(class_310 var0, class_746 var1, class_1297 var2) {
      return var2 == tapTarget && !tapAnswered;
   }

   private static int roundTrip(class_310 var0, class_746 var1) {
      if (var0.method_1562() != null && !var0.method_1496()) {
         class_640 var2 = var0.method_1562().method_2871(var1.method_5667());
         return var2 == null ? 0 : Math.min(20, Math.round(var2.method_2959() / 50.0F));
      } else {
         return 0;
      }
   }

   public static void onSound(class_6880<class_3414> var0, double var1, double var3, double var5) {
      class_310 var7 = class_310.method_1551();
      class_746 var8 = var7.field_1724;
      if (var8 != null && var7.field_1687 != null && var0.comp_349() == class_3417.field_15239.comp_349()) {
         class_1297 var9 = recent(var8, tapTarget, tapAt) ? tapTarget : (recent(var8, fightTarget, fightAt) ? fightTarget : null);
         if (var9 instanceof class_1657 var10 && var10 != var8 && !(var10.method_5649(var1, var3, var5) > 6.25)) {
            devBreaks++;
            if (var10 == tapTarget) {
               tapAnswered = true;
            }

            c var11 = y.SHIELD_BREAKER;
            if (var11.enabled()) {
               float var12 = var9 == tapTarget && recent(var8, tapTarget, tapAt) ? tapSeconds : axeSeconds(var8);
               class_10707 var13 = shield(var10);
               if (var13 != null) {
                  var12 *= var13.comp_3587();
               }

               e.broke(var10, var12 + roundTrip(var7, var8) * 0.025F);
            }
         }
      }
   }

   private static boolean recent(class_746 var0, class_1297 var1, int var2) {
      return var1 != null && var0.field_6012 - var2 <= 30;
   }

   private static float axeSeconds(class_746 var0) {
      class_10590 var1 = (class_10590)var0.method_6047().method_58694(class_9334.field_55878);
      return var1 != null && var1.comp_3602() > 0.0F ? var1.comp_3602() : 5.0F;
   }

   static class_10707 shield(class_1309 var0) {
      class_10707 var1 = (class_10707)var0.method_6079().method_58694(class_9334.field_56396);
      return var1 != null ? var1 : (class_10707)var0.method_6047().method_58694(class_9334.field_56396);
   }

   static void release() {
      class_310 var0 = class_310.method_1551();
      class_746 var1 = var0.field_1724;
      if (var1 != null && returnSlot >= 0 && var1.method_31548().method_67532() == axeSlot) {
         var1.method_31548().method_61496(returnSlot);
      }

      returnSlot = -1;
      axeSlot = -1;
      slamTarget = null;
      slamDue = null;
   }

   private static void forget() {
      returnSlot = -1;
      axeSlot = -1;
      slamTarget = null;
      slamDue = null;
      fightTarget = null;
      tapTarget = null;
      slamDueAt = -1073741824;
      tapAt = -1073741824;
      fightAt = -1073741824;
      tapAnswered = true;
   }

   public static void dev(String var0) {
      if (var0.equals("forget")) {
         forget();
      } else if (!var0.equals("log") && !var0.isEmpty()) {
         e.dev(var0);
      } else {
         qo.LOGGER
            .info(
               "Shield Breaker: taps {} swaps {} at once {} aura {} slams {} breaks {} giving back {}->{}",
               new Object[]{devTaps, devSwaps, devAtOnce, devAuraTaps, devSlams, devBreaks, axeSlot, returnSlot}
            );
      }
   }

   public static String explain(class_310 var0) {
      class_746 var1 = var0.field_1724;
      c var2 = y.SHIELD_BREAKER;
      if (var1 != null && var0.field_1761 != null) {
         if (var0.field_1765 instanceof class_3966 var3 && var3.method_17782() instanceof class_1309 var4) {
            String var8 = var4.method_6115() ? "up " + var4.method_6048() + " (" + var4.method_6030().method_7909() + ")" : "down";
            return String.format(
               Locale.ROOT,
               "on %s shield %s head %.0f | on %s at once %s ready %s others %s aura %s fighting %s tapped %s | fightable %s shielded %s/%s axe %d breaker %d/%d",
               var4.method_5477().getString(),
               var8,
               var4.method_5791(),
               var2.enabled(),
               var2.atOnce.enabled(),
               ready(var0, var1),
               othersClick(var0),
               B0.m68() != null,
               fighting(var0, var1, var4),
               recentlyTapped(var0, var1, var4),
               var4 instanceof class_1657 var6 && B2.m8(var1, var6, true, false),
               B2.m131(var1, var4, 0),
               B2.m131(var1, var4, roundTrip(var0, var1) + 2),
               axe(var1),
               breaker(var0, var1, var2, var3, true),
               breaker(var0, var1, var2, var3, false)
            );
         } else {
            return "crosshair on " + (var0.field_1765 == null ? "nothing" : var0.field_1765.method_17783());
         }
      } else {
         return "no player";
      }
   }

   public static int[] devCounts() {
      return new int[]{devTaps, devSwaps, devAtOnce, devAuraTaps, devSlams, devBreaks};
   }
}
