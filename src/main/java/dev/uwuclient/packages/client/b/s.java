package dev.uwuclient.packages.client.b;

import dev.uwuclient.b.k;
import dev.uwuclient.b.o;
import dev.uwuclient.b.y;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.o5.z;
import dev.uwuclient.packages.client.ew.b;
import dev.uwuclient.packages.client.o2.f;
import dev.uwuclient.packages.client.qr.p;
import dev.uwuclient.packages.client.qs.xk;
import java.util.Arrays;
import java.util.Locale;
import java.util.stream.Collectors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10185;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class s {
   private static class_638 level;
   private static class_746 player;
   private static final double POSITION_CORRECTION_EPSILON = 0.001;
   private static final double ROTATION_CORRECTION_EPSILON = 0.01;
   private static int movementPauseTicks;
   private static long positionCorrections;
   private static long rotationCorrections;
   private static long ignoredCorrections;
   private static String lastCorrection = NativeModuleVault.literal(s.class, "XGYjQeafEI5uBSVMTDHA9Pd+78kQSvRYxavd9NJY25Q=");
   private static int statusTicks;
   private static String blocked = NativeModuleVault.literal(s.class, "ERETSOb/TY/ZtNAYGEaQjhuKjcS4Y1Q44E8K19I3BQJ/x4Yg");
   private static String movementBlocked = NativeModuleVault.literal(s.class, "yAXSBUp+/XyThvhWXjWai4yxFcHkhrrP6RoRKw==");
   private static String miningBlocked = NativeModuleVault.literal(s.class, "/Ef0hytjifWytSTuqZwp8OgnAfjLj8KaxiYvQA==");
   private static boolean displayedStatus;
   private static boolean announceStatus;
   private static String lastGameplayStatus = NativeModuleVault.literal(s.class, "DRceeRjOtF6M+NYk/1PTmjmD+++5KRz1V6be0LdKeBD9mH+IXBAxdsRyyb5Z");
   private static final String VERSION = FabricLoader.getInstance()
      .getModContainer(NativeModuleVault.literal(s.class, "S4NuBbBXxhgV2vEehtPTMKM7g9dGwsmxVXerPC/ooJ822hcpLGFOI6c="))
      .map(var0 -> var0.getMetadata().getVersion().getFriendlyString())
      .orElse(NativeModuleVault.literal(s.class, "2Y2VmVl/WVVKpyBNUsk878aLg2r4Cbb5xqbaQ98wmft3PFI="));

   private s() {
   }

   public static s.m diagnostics() {
      return new s.m(blocked, movementBlocked, miningBlocked, movementPauseTicks, positionCorrections, rotationCorrections, ignoredCorrections, lastCorrection);
   }

   public static void beforeTick(class_310 var0) {
      if (level != var0.field_1687 || player != var0.field_1724) {
         reset();
         level = var0.field_1687;
         player = var0.field_1724;
      }

      if (movementPauseTicks > 0) {
         movementPauseTicks--;
      }

      if (!ready(var0)) {
         suspend();
      } else {
         if (!movementReady(var0)) {
            o.reset();
         }

         if (!miningReady(var0)) {
            y.reset();
         }
      }
   }

   public static class_10185 input(class_10185 var0) {
      class_310 var1 = class_310.method_1551();
      return !movementReady(var1) ? var0 : o.input(var1.field_1724, var0, dev.uwuclient.eb.y.GRIM_BYPASSES.movementOptions());
   }

   public static void beforeTravel(class_746 var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 == var1.field_1724 && movementReady(var1)) {
         o.beforeTravel(var0, dev.uwuclient.eb.y.GRIM_BYPASSES.movementOptions());
      }
   }

   public static void afterMovement(class_746 var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 == var1.field_1724) {
         if (miningReady(var1) && dev.uwuclient.eb.y.GRIM_BYPASSES.miningEnabled()) {
            y.tick(var1, dev.uwuclient.eb.y.GRIM_BYPASSES.miningOptions());
         } else {
            y.reset();
         }
      }
   }

   public static void beforeStart(class_636 var0, class_2338 var1, class_2350 var2) {
      class_310 var3 = class_310.method_1551();
      if (var0 == var3.field_1761 && miningReady(var3) && dev.uwuclient.eb.y.GRIM_BYPASSES.miningEnabled()) {
         y.beforeStart(var0, var1, var2, dev.uwuclient.eb.y.GRIM_BYPASSES.miningOptions());
      }
   }

   public static void beforeContinue(class_636 var0, class_2338 var1, class_2350 var2) {
      class_310 var3 = class_310.method_1551();
      if (var0 == var3.field_1761 && miningReady(var3) && dev.uwuclient.eb.y.GRIM_BYPASSES.miningEnabled()) {
         y.beforeContinue(var0, var1, var2, dev.uwuclient.eb.y.GRIM_BYPASSES.miningOptions());
      }
   }

   public static String version() {
      return VERSION;
   }

   public static String lastGameplayStatus() {
      return lastGameplayStatus;
   }

   public static void endTick(class_310 var0) {
      k var1 = dev.uwuclient.eb.y.GRIM_BYPASSES;
      if (!var1.enabled()) {
         clearStatus(var0);
      } else if (var0.field_1724 != null && var0.field_1755 == null && var0.method_18506() == null) {
         lastGameplayStatus = status();
         if (announceStatus) {
            var0.field_1724.method_7353(class_2561.method_43470("Grim Bypasses " + VERSION + " · " + f.tr("Enabled") + " · " + var1.selectedControls()), false);
            announceStatus = false;
         }

         if (!var1.showStatus.enabled()) {
            clearStatus(var0);
         } else {
            if (++statusTicks >= 20) {
               statusTicks = 0;
               String var2 = Arrays.stream(status().split(" · ")).map(f::tr).collect(Collectors.joining(" · "));
               var0.field_1724.method_7353(class_2561.method_43470("Grim Bypasses · " + var2), true);
               displayedStatus = true;
            }
         }
      }
   }

   public static void onKey(int var0) {
      class_310 var1 = class_310.method_1551();
      k var2 = dev.uwuclient.eb.y.GRIM_BYPASSES;
      if (var2.enabled()
         && var2.entityFlight.enabled()
         && var2.crawlKey.matches(var0)
         && var1.field_1755 == null
         && var1.method_18506() == null
         && var1.field_1724 != null
         && var1.method_1562() != null) {
         var1.method_1562().method_45730("crawl");
      }
   }

   public static void serverAdjusted(class_243 var0, float var1, float var2) {
      class_310 var3 = class_310.method_1551();
      if (dev.uwuclient.eb.y.GRIM_BYPASSES.enabled() && var3.field_1724 != null && var3.method_18854()) {
         double var4 = var3.field_1724.method_73189().method_1022(var0);
         double var6 = Math.max(Math.abs(class_3532.method_15393(var3.field_1724.method_36454() - var1)), Math.abs(var3.field_1724.method_36455() - var2));
         if (Double.isFinite(var4) && Double.isFinite(var6)) {
            if (var4 > 0.001) {
               positionCorrections++;
               lastCorrection = String.format(Locale.ROOT, "Position: %.3f blocks", var4);
               y.reset();
               o.reset();
               movementPauseTicks = dev.uwuclient.eb.y.GRIM_BYPASSES.correctionPause.intValue();
               movementBlocked = "Movement paused after position correction";
               statusTicks = 20;
            } else if (var6 > 0.01) {
               rotationCorrections++;
               lastCorrection = String.format(Locale.ROOT, "Rotation: %.2f degrees", var6);
            } else {
               ignoredCorrections++;
            }
         }
      }
   }

   public static String status() {
      if (!blocked.isEmpty()) {
         return blocked;
      } else {
         k var0 = dev.uwuclient.eb.y.GRIM_BYPASSES;
         String var1 = var0.movementEnabled() ? (movementBlocked.isEmpty() ? o.status() : movementBlocked) : "";
         String var2 = var0.miningEnabled() ? (miningBlocked.isEmpty() ? y.status() : miningBlocked) : "";
         if (var1.isEmpty()) {
            return var2.isEmpty() ? "Choose a control in settings" : var2;
         } else {
            return var2.isEmpty() ? var1 : var1 + " · " + var2;
         }
      }
   }

   private static boolean ready(class_310 var0) {
      if (!dev.uwuclient.eb.y.GRIM_BYPASSES.enabled()) {
         blocked = "Disabled";
      } else if (var0.field_1724 == null || var0.field_1687 == null || var0.field_1761 == null || var0.field_1724 != player || var0.field_1687 != level) {
         blocked = "Waiting for world";
      } else if (var0.field_1724.method_5805() && !var0.field_1724.method_7325() && !var0.field_1724.method_6113()) {
         if (var0.method_1560() != var0.field_1724) {
            blocked = "Waiting for player camera";
         } else if (var0.field_1755 != null || var0.method_18506() != null || var0.method_1493()) {
            blocked = "Paused in menu";
         } else if (!var0.field_1729.method_1613() && !j.unattended()) {
            blocked = "Waiting for game focus";
         } else if (!var0.field_1724.method_5765() && !xk.mounted()) {
            if (!var0.field_1724.method_6115()) {
               blocked = "";
               return true;
            }

            blocked = "Paused while using an item";
         } else {
            blocked = "Paused while mounted";
         }
      } else {
         blocked = "Waiting for a living player";
      }

      return false;
   }

   private static String controller() {
      if (z.driving()) {
         return "Spear Lance";
      } else if (t.driving()) {
         return "Mace Bot";
      } else if (b.active()) {
         return "Velocity";
      } else if (dev.uwuclient.of.t.controlling()) {
         return "Crystal Aura";
      } else if (B2.m33()) {
         return "UHC Bot";
      } else if (B2.m34()) {
         return "Crystal PvP bot";
      } else {
         return p.active() ? "Silent aim" : "";
      }
   }

   private static boolean movementReady(class_310 var0) {
      if (!ready(var0)) {
         return false;
      } else if (movementPauseTicks > 0) {
         movementBlocked = "Movement paused after position correction";
         return false;
      } else {
         String var1 = controller();
         if (var1.isEmpty() && B2.m35()) {
            var1 = "W-Tap";
         }

         movementBlocked = var1.isEmpty() ? "" : "Movement paused: " + var1;
         return var1.isEmpty();
      }
   }

   private static boolean miningReady(class_310 var0) {
      if (!ready(var0)) {
         return false;
      } else {
         String var1 = controller();
         miningBlocked = var1.isEmpty() ? "" : "Mining paused: " + var1;
         return var1.isEmpty();
      }
   }

   private static void suspend() {
      o.reset();
      y.reset();
   }

   private static void clearStatus(class_310 var0) {
      if (displayedStatus && var0.field_1724 != null) {
         var0.field_1724.method_7353(class_2561.method_43473(), true);
      }

      displayedStatus = false;
   }

   public static void reset() {
      suspend();
      clearStatus(class_310.method_1551());
      level = null;
      player = null;
      movementPauseTicks = 0;
      ignoredCorrections = 0L;
      rotationCorrections = 0L;
      positionCorrections = 0L;
      lastCorrection = "None";
      statusTicks = 20;
      blocked = "Waiting for world";
      miningBlocked = "";
      movementBlocked = "";
      announceStatus = true;
      lastGameplayStatus = "Waiting for world";
   }

public record m(
      String generalBlock,
      String movementBlock,
      String miningBlock,
      int movementPauseTicks,
      long positionCorrections,
      long rotationCorrections,
      long ignoredCorrections,
      String lastCorrection
   ) {
}
}
