package dev.uwuclient.p;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Random;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1887;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3965;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_239.class_240;

public final class v extends dev.uwuclient.eb.v {
   private static final int HOTBAR = 9;
   private static final double MS_PER_TICK = 50.0;
   private static final double PERCENT = 100.0;
   public final y prefer;
   public final dev.uwuclient.eb.k.v keepDrops;
   public final dev.uwuclient.eb.k.v protect;
   public final t minDurability;
   public final dev.uwuclient.eb.k.v swords;
   public final dev.uwuclient.eb.k.v whileSneaking;
   public final t reaction;
   public final dev.uwuclient.eb.k.v switchBack;
   public final t switchBackDelay;
   private final Random random = new Random();
   private int originalSlot = -1;
   private int chosenSlot = -1;
   private class_2338 target;
   private int targetTicks;
   private int waitTicks;
   private boolean overridden;
   private int idleTicks;
   private int switches;
   private class_5455 enchantmentsFrom;
   private class_6880<class_1887> efficiency;
   private class_6880<class_1887> fortune;
   private class_6880<class_1887> silkTouch;

   public v() {
      super("auto_tool", "AutoTool", "The best tool from your hotbar while you mine, and your item back after", "pickaxe", b.PLAYER);
      this.section("Tools");
      this.prefer = this.mode(
         "prefer", "Prefer", "What decides between fitting tools", "Fastest", new String[]{"Fastest", "Fortune", "Silk Touch", "Durability"}
      );
      this.keepDrops = this.bool("keep_drops", "Keep drops", "Never pick a tool that would lose the block's drops", true);
      this.protect = this.bool("protect", "Spare worn tools", "Skip tools that are almost broken", true);
      this.minDurability = this.number(
         "min_durability", "Minimum durability", "Tools with this much durability left or less are left alone", 0.05, 0.01, 0.5, 0.01, t.j.PERCENT
      );
      this.minDurability.visibleWhen(this.protect::enabled);
      this.swords = this.bool("swords", "Use swords", "Allow swords where they are fastest, such as cobwebs and bamboo", false);
      this.whileSneaking = this.bool("while_sneaking", "While sneaking", "Also switch while you sneak", true);
      this.section("Timing");
      this.reaction = this.number(
         "reaction", "Reaction", "Up to this long before switching for a new block, picked at random", 0.0, 0.0, 500.0, 50.0, t.j.unit(" ms")
      );
      this.switchBack = this.bool("switch_back", "Switch back", "Hand back the item you held once you stop mining", true);
      this.switchBackDelay = this.number(
         "switch_back_delay", "Switch back after", "Mining on within this time keeps the tool", 100.0, 0.0, 1000.0, 50.0, t.j.unit(" ms")
      );
      this.switchBackDelay.visibleWhen(this.switchBack::enabled);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1, var2) -> var2.execute(() -> {
         this.endSession();
         this.target = null;
         this.enchantmentsFrom = null;
      }));
   }

   @Override
   protected void onDisable() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && this.switchBack.enabled()) {
         this.restore(var1.field_1724);
      }

      this.endSession();
      this.target = null;
   }

   private static boolean standsAside() {
      return dev.uwuclient.eb.y.GRIM_BYPASSES.enabled() && dev.uwuclient.eb.y.GRIM_BYPASSES.autoTool.enabled() || B0.m40();
   }

   public void beforeAttackKeys(class_310 var1) {
      class_746 var2 = var1.field_1724;
      if (this.enabled() && var2 != null && var1.field_1687 != null) {
         class_3965 var3 = standsAside() ? null : this.miningTarget(var1, var2);
         class_2680 var4 = var3 == null ? null : var1.field_1687.method_8320(var3.method_17777());
         if (var3 != null && !var4.method_26215()) {
            this.idleTicks = 0;
            class_1661 var5 = var2.method_31548();
            int var6 = var5.method_67532();
            if (!var3.method_17777().equals(this.target)) {
               this.target = var3.method_17777().method_10062();
               this.targetTicks = 0;
               this.waitTicks = this.reactionTicks();
               this.overridden = false;
            }

            if (this.chosenSlot >= 0 && var6 != this.chosenSlot) {
               this.overridden = true;
               this.endSession();
            }

            if (!this.overridden && this.targetTicks++ >= this.waitTicks) {
               int var7 = this.bestSlot(var1, var2, var4, var6);
               if (var7 >= 0 && var7 != var6) {
                  if (this.originalSlot < 0) {
                     this.originalSlot = var6;
                  }

                  var5.method_61496(var7);
                  this.chosenSlot = var7;
                  this.switches++;
               }
            }
         } else {
            this.stopped(var2);
         }
      }
   }

   private class_3965 miningTarget(class_310 var1, class_746 var2) {
      if (var1.field_1755 == null
         && var1.field_1690.field_1886.method_1434()
         && !var2.method_7325()
         && !var2.method_6115()
         && !var2.method_31549().field_7477
         && (this.whileSneaking.enabled() || !var2.method_5715())) {
         class_239 var3 = var1.field_1765;
         return var3 instanceof class_3965 var4 && var3.method_17783() == class_240.field_1332 ? var4 : null;
      } else {
         return null;
      }
   }

   private void stopped(class_746 var1) {
      this.target = null;
      if (this.originalSlot >= 0) {
         if (!this.switchBack.enabled()) {
            this.endSession();
         } else {
            if (++this.idleTicks * 50.0 > this.switchBackDelay.get()) {
               this.restore(var1);
               this.endSession();
            }
         }
      }
   }

   private void restore(class_746 var1) {
      class_1661 var2 = var1.method_31548();
      if (this.originalSlot >= 0 && var2.method_67532() == this.chosenSlot) {
         var2.method_61496(this.originalSlot);
      }
   }

   private void endSession() {
      this.originalSlot = -1;
      this.chosenSlot = -1;
      this.idleTicks = 0;
   }

   private int reactionTicks() {
      int var1 = (int)Math.round(this.reaction.get() / 50.0);
      int var2 = var1 / 2;
      return var1 > var2 ? var2 + this.random.nextInt(var1 - var2 + 1) : var2;
   }

   private int bestSlot(class_310 var1, class_746 var2, class_2680 var3, int var4) {
      this.loadEnchantments(var1);
      boolean var5 = this.keepDrops.enabled() && var3.method_29291();
      class_1661 var6 = var2.method_31548();
      int var7 = -1;
      float var8 = 0.0F;
      boolean var9 = false;
      int var10 = 0;
      int var11 = 0;
      double var12 = 0.0;

      for (int var14 = 0; var14 < 9; var14++) {
         int var15 = (var4 + var14) % 9;
         class_1799 var16 = var6.method_5438(var15);
         if (!var16.method_7960() && (this.swords.enabled() || !var16.method_31573(class_3489.field_42611))) {
            boolean var17 = var16.method_7951(var3);
            float var18 = var16.method_7924(var3);
            if ((!var5 || var17) && (!(var18 <= 1.0F) || var17)) {
               double var19 = durability(var16);
               if (!this.protect.enabled() || !var16.method_7963() || !(var19 <= this.minDurability.get() * 100.0)) {
                  int var21 = level(this.efficiency, var16);
                  if (var18 > 1.0F && var21 > 0) {
                     var18 += var21 * var21 + 1;
                  }

                  int var22 = level(this.fortune, var16);
                  int var23 = level(this.silkTouch, var16);
                  if (var7 < 0 || this.better(var18, var17, var22, var23, var19, var8, var9, var10, var11, var12)) {
                     var7 = var15;
                     var8 = var18;
                     var9 = var17;
                     var10 = var22;
                     var11 = var23;
                     var12 = var19;
                  }
               }
            }
         }
      }

      return var7;
   }

   private boolean better(float var1, boolean var2, int var3, int var4, double var5, float var7, boolean var8, int var9, int var10, double var11) {
      String var14 = this.prefer.get();

      int var13 = switch (var14) {
         case "Fortune" -> Integer.compare(var3, var9);
         case "Silk Touch" -> Integer.compare(var4, var10);
         case "Durability" -> Double.compare(var5, var11);
         default -> Float.compare(var1, var7);
      };
      if (var13 != 0) {
         return var13 > 0;
      } else if (var2 != var8) {
         return var2;
      } else {
         int var16 = Float.compare(var1, var7);
         return var16 != 0 ? var16 > 0 : Double.compare(var5, var11) > 0;
      }
   }

   private static double durability(class_1799 var0) {
      return var0.method_7963() && var0.method_7936() > 0 ? 100.0 * (var0.method_7936() - var0.method_7919()) / var0.method_7936() : 100.0;
   }

   private static int level(class_6880<class_1887> var0, class_1799 var1) {
      return var0 == null ? 0 : class_1890.method_8225(var0, var1);
   }

   private void loadEnchantments(class_310 var1) {
      class_5455 var2 = var1.field_1687.method_30349();
      if (var2 != this.enchantmentsFrom) {
         this.enchantmentsFrom = var2;
         this.efficiency = lookup(var2, class_1893.field_9131);
         this.fortune = lookup(var2, class_1893.field_9130);
         this.silkTouch = lookup(var2, class_1893.field_9099);
      }
   }

   private static class_6880<class_1887> lookup(class_5455 var0, class_5321<class_1887> var1) {
      return (class_6880<class_1887>)var0.method_30530(class_7924.field_41265).method_46746(var1).orElse(null);
   }

   public String describe() {
      return "switches " + this.switches + ", original " + this.originalSlot + ", chosen " + this.chosenSlot + ", stands aside " + standsAside();
   }
}
