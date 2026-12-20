package dev.uwuclient.b;

import dev.uwuclient.mixin.M1518;
import dev.uwuclient.mixin.M1618;
import net.minecraft.class_1268;
import net.minecraft.class_1304;
import net.minecraft.class_1320;
import net.minecraft.class_1324;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3965;
import net.minecraft.class_5134;
import net.minecraft.class_636;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;
import net.minecraft.class_239.class_240;

public final class y {
   private static class_746 owner;
   private static class_636 ownerMode;
   private static int homeSlot = -1;
   private static int chosenSlot = -1;
   private static int lastTick = Integer.MIN_VALUE;
   private static boolean manualSlotOverride;
   private static String state = "Hold attack to mine";
   private static long acceleratedFinishes;
   private static long multiBreaks;
   private static long toolSwitches;
   private static long delayClears;

   private y() {
   }

   public static void tick(class_310 var0, y.i var1) {
      String var2 = unavailable(var0);
      if (var2 == null && var0.field_1690.field_1886.method_1434()) {
         bind(var0);
         if (lastTick != var0.field_1724.field_6012) {
            lastTick = var0.field_1724.field_6012;
            checkOwnedSlot(var0);
            if (!var1.autoTool()) {
               restoreSlot(var0);
            }

            class_3965 var3 = target(var0);
            if (var3 == null) {
               state = "Aim at a block";
            } else {
               chooseTool(var0, var3.method_17777(), var1);
               clearDelay(var0.field_1761, var1);
               if (var1.multiBreak() && !var0.field_1761.method_2923()) {
                  int var4 = 0;
                  int var5 = Math.clamp((long)var1.blocksPerTick(), 1, 4);

                  for (int var6 = 0; var6 < var5; var6++) {
                     var3 = target(var0);
                     if (var3 == null || var0.field_1761.method_2923()) {
                        break;
                     }

                     class_2338 var7 = var3.method_17777();
                     chooseTool(var0, var7, var1);
                     class_2680 var8 = var0.field_1687.method_8320(var7);
                     if (!breakable(var0, var7, var8) || !instant(var0, var7, var8)) {
                        break;
                     }

                     M1518 var9 = access(var0.field_1761);
                     clearDelay(var0.field_1761, var1);
                     if (var9.uwuclient$grimDestroyDelay() > 0) {
                        break;
                     }

                     var9.uwuclient$grimSyncSelectedSlot();
                     if (!var0.field_1761.method_2910(var7, var3.method_17780())) {
                        break;
                     }

                     var0.field_1724.method_6104(class_1268.field_5808);
                     if (var0.field_1687.method_8320(var7).equals(var8)) {
                        break;
                     }

                     var4++;
                     multiBreaks++;
                  }

                  state = var4 > 0 ? "Instant blocks +" + var4 : miningStatus(var0, var3 == null ? null : var3.method_17777(), var1);
               } else {
                  state = miningStatus(var0, var3.method_17777(), var1);
               }
            }
         }
      } else {
         release(var0, var2 != null ? var2 : "Hold attack to mine");
      }
   }

   public static void beforeStart(class_636 var0, class_2338 var1, class_2350 var2, y.i var3) {
      class_310 var4 = class_310.method_1551();
      if (unavailable(var4) == null && var0 == var4.field_1761 && var4.field_1690.field_1886.method_1434()) {
         bind(var4);
         checkOwnedSlot(var4);
         class_3965 var5 = target(var4);
         if (var5 != null && var5.method_17777().equals(var1)) {
            chooseTool(var4, var1, var3);
            clearDelay(var0, var3);
         }
      }
   }

   public static void beforeContinue(class_636 var0, class_2338 var1, class_2350 var2, y.i var3) {
      class_310 var4 = class_310.method_1551();
      if (unavailable(var4) == null && var0 == var4.field_1761 && var4.field_1690.field_1886.method_1434()) {
         bind(var4);
         checkOwnedSlot(var4);
         class_3965 var5 = target(var4);
         if (var5 != null && var5.method_17777().equals(var1)) {
            chooseTool(var4, var1, var3);
            clearDelay(var0, var3);
            M1518 var6 = access(var0);
            if (var3.fastMine()
               && !var4.field_1724.method_31549().field_7477
               && var0.method_2923()
               && var6.uwuclient$grimDestroyDelay() <= 0
               && var6.uwuclient$grimSameDestroyTarget(var1)) {
               class_2680 var7 = var4.field_1687.method_8320(var1);
               if (breakable(var4, var1, var7)) {
                  float var8 = var6.uwuclient$grimDestroyProgress();
                  float var9 = var7.method_26165(var4.field_1724, var4.field_1687, var1);
                  if (Float.isFinite(var8) && Float.isFinite(var9) && !(var8 <= 0.0F) && !(var9 <= 0.0F)) {
                     double var10 = Double.isFinite(var3.finishProgress()) ? Math.clamp(var3.finishProgress(), 0.7, 1.0) : 1.0;
                     float var12 = var8 + var9;
                     if (var12 >= var10 && var12 < 1.0F) {
                        var6.uwuclient$grimSetDestroyProgress(1.0F);
                        acceleratedFinishes++;
                        state = "Earlier finish requested";
                     }
                  }
               }
            }
         }
      }
   }

   public static void reset() {
      restoreSlot(class_310.method_1551());
      owner = null;
      ownerMode = null;
      lastTick = Integer.MIN_VALUE;
      manualSlotOverride = false;
      delayClears = 0L;
      toolSwitches = 0L;
      multiBreaks = 0L;
      acceleratedFinishes = 0L;
      state = "Hold attack to mine";
   }

   public static String status() {
      return state;
   }

   public static long acceleratedFinishes() {
      return acceleratedFinishes;
   }

   public static long multiBreaks() {
      return multiBreaks;
   }

   public static long toolSwitches() {
      return toolSwitches;
   }

   public static long delayClears() {
      return delayClears;
   }

   private static M1518 access(class_636 var0) {
      return (M1518)var0;
   }

   private static String unavailable(class_310 var0) {
      if (var0.field_1724 == null || var0.field_1687 == null || var0.field_1761 == null) {
         return "Waiting for world";
      } else if (!var0.method_1493() && var0.field_1755 == null && var0.method_18506() == null) {
         if (var0.method_1560() != var0.field_1724) {
            return "Mining needs the player camera";
         } else {
            class_746 var1 = var0.field_1724;
            class_1799 var2 = var1.method_6047();
            if (!var1.method_5805() || var1.method_7325()) {
               return "Mining needs a living player";
            } else if (var1.method_5765()) {
               return "Paused while mounted";
            } else if (var1.method_6115() || var1.method_3144()) {
               return "Paused while using an item";
            } else if (var1.field_7512 != var1.field_7498 || !var1.field_7498.method_34255().method_7960()) {
               return "Finish the inventory action first";
            } else {
               return var2.method_45435(var0.field_1687.method_45162()) && !var2.method_57826(class_9334.field_63631) ? null : "Held item cannot mine";
            }
         }
      } else {
         return "Paused in menu";
      }
   }

   private static boolean instant(class_310 var0, class_2338 var1, class_2680 var2) {
      return var0.field_1724.method_31549().field_7477 || var2.method_26165(var0.field_1724, var0.field_1687, var1) >= 1.0F;
   }

   private static String miningStatus(class_310 var0, class_2338 var1, y.i var2) {
      if (var1 == null) {
         return "Aim at a block";
      } else {
         class_2680 var3 = var0.field_1687.method_8320(var1);
         if (!breakable(var0, var1, var3)) {
            return "This block cannot be mined";
         } else if (var0.field_1724.method_31549().field_7477) {
            if (var2.multiBreak() && !var2.noBreakDelay()) {
               return "Creative multibreak needs No break delay";
            } else {
               return var2.noBreakDelay() ? "Creative break delay removed" : "Fast mine and Auto tool need Survival";
            }
         } else if (var2.fastMine()) {
            float var4 = var3.method_26165(var0.field_1724, var0.field_1687, var1);
            double var5 = Double.isFinite(var2.finishProgress()) ? Math.clamp(var2.finishProgress(), 0.7, 1.0) : 1.0;
            return var4 > 0.0F && Float.isFinite(var4) && Math.max(2.0, Math.ceil(var5 / var4)) >= Math.ceil(1.0 / var4)
               ? "Fast mine: no tick saved at this threshold"
               : "Fast mine active";
         } else if (var2.multiBreak() && !instant(var0, var1, var3)) {
            return "Instant multibreak needs one-hit blocks";
         } else if (var2.noBreakDelay()) {
            return "No break delay active";
         } else {
            return manualSlotOverride ? "Auto tool paused after manual slot change" : "Auto tool ready";
         }
      }
   }

   private static class_3965 target(class_310 var0) {
      class_239 var1 = var0.field_1724.method_76762(1.0F, var0.field_1724);
      return var1 instanceof class_3965 var2 && var1.method_17783() == class_240.field_1332 ? var2 : null;
   }

   private static boolean breakable(class_310 var0, class_2338 var1, class_2680 var2) {
      return !var2.method_26215()
         && var2.method_26214(var0.field_1687, var1) >= 0.0F
         && var0.field_1687.method_8621().method_11952(var1)
         && !var0.field_1724.method_21701(var0.field_1687, var1, var0.field_1761.method_2920());
   }

   private static void clearDelay(class_636 var0, y.i var1) {
      M1518 var2 = access(var0);
      if (var1.noBreakDelay() && var2.uwuclient$grimDestroyDelay() > 0) {
         var2.uwuclient$grimSetDestroyDelay(0);
         delayClears++;
      }
   }

   private static void chooseTool(class_310 var0, class_2338 var1, y.i var2) {
      if (var2.autoTool()
         && !manualSlotOverride
         && !var0.field_1724.method_31549().field_7477
         && (
            !var0.field_1761.method_2923()
               || !(access(var0.field_1761).uwuclient$grimDestroyProgress() > 0.0F)
               || !var1.equals(((M1618)var0.field_1761).uwuclient$destroyBlockPos())
         )) {
         class_2680 var3 = var0.field_1687.method_8320(var1);
         if (breakable(var0, var1, var3)) {
            int var4 = var0.field_1724.method_31548().method_67532();
            int var5 = var4;
            boolean var6 = !var3.method_29291() || var0.field_1724.method_6047().method_7951(var3);
            double var7 = toolScore(var0.field_1724, var0.field_1724.method_6047(), var3);

            for (int var9 = 0; var9 < 9; var9++) {
               class_1799 var10 = var0.field_1724.method_31548().method_5438(var9);
               if (!var10.method_7960() && var10.method_45435(var0.field_1687.method_45162()) && !var10.method_57826(class_9334.field_63631)) {
                  double var11 = toolScore(var0.field_1724, var10, var3);
                  boolean var13 = !var3.method_29291() || var10.method_7951(var3);
                  if (Double.isFinite(var11) && (var13 && !var6 || var13 == var6 && var11 > var7 + 1.0E-6)) {
                     var5 = var9;
                     var7 = var11;
                     var6 = var13;
                  }
               }
            }

            if (var5 != var4) {
               if (homeSlot < 0) {
                  homeSlot = var4;
               }

               var0.field_1724.method_31548().method_61496(var5);
               chosenSlot = var5;
               access(var0.field_1761).uwuclient$grimSyncSelectedSlot();
               toolSwitches++;
            }
         }
      }
   }

   private static double toolScore(class_746 var0, class_1799 var1, class_2680 var2) {
      double var3 = var1.method_7924(var2);
      if (var3 > 1.0) {
         var3 += attributeWithTool(var0, var1, class_5134.field_51581);
      }

      var3 *= attributeWithTool(var0, var1, class_5134.field_49076);
      if (var0.method_5777(class_3486.field_15517)) {
         var3 *= attributeWithTool(var0, var1, class_5134.field_51576);
      }

      return var3 / (var2.method_29291() && !var1.method_7951(var2) ? 100.0 : 30.0);
   }

   private static double attributeWithTool(class_746 var0, class_1799 var1, class_6880<class_1320> var2) {
      class_1324 var3 = var0.method_5996(var2);
      if (var3 == null) {
         return ((class_1320)var2.comp_349()).method_6169();
      } else {
         class_1324 var4 = new class_1324(var2, var0x -> {});
         var4.method_26831(var3);
         var0.method_6047().method_57354(class_1304.field_6173, (var2x, var3x) -> {
            if (var2x.equals(var2)) {
               var4.method_6200(var3x.comp_2447());
            }
         });
         var1.method_57354(class_1304.field_6173, (var2x, var3x) -> {
            if (var2x.equals(var2)) {
               var4.method_55696(var3x);
            }
         });
         return var4.method_6194();
      }
   }

   private static void bind(class_310 var0) {
      if (owner != var0.field_1724 || ownerMode != var0.field_1761) {
         restoreSlot(var0);
         owner = var0.field_1724;
         ownerMode = var0.field_1761;
         lastTick = Integer.MIN_VALUE;
         manualSlotOverride = false;
      }
   }

   private static void checkOwnedSlot(class_310 var0) {
      if (chosenSlot >= 0 && var0.field_1724.method_31548().method_67532() != chosenSlot) {
         chosenSlot = -1;
         homeSlot = -1;
         manualSlotOverride = true;
      }
   }

   private static void restoreSlot(class_310 var0) {
      if (owner != null
         && var0.field_1724 == owner
         && ownerMode == var0.field_1761
         && homeSlot >= 0
         && chosenSlot >= 0
         && owner.method_31548().method_67532() == chosenSlot) {
         owner.method_31548().method_61496(homeSlot);
         if (var0.method_1562() != null) {
            access(ownerMode).uwuclient$grimSyncSelectedSlot();
         }
      }

      chosenSlot = -1;
      homeSlot = -1;
   }

   private static void release(class_310 var0, String var1) {
      restoreSlot(var0);
      manualSlotOverride = false;
      state = var1;
   }

   public record i(boolean fastMine, double finishProgress, boolean noBreakDelay, boolean multiBreak, int blocksPerTick, boolean autoTool) {
   }
}
