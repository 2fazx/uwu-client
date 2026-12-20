package dev.uwuclient.ef;

import com.google.gson.JsonElement;
import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1706;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1132;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1680;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2482;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2771;
import net.minecraft.class_2828;
import net.minecraft.class_2851;
import net.minecraft.class_2879;
import net.minecraft.class_2885;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_746;
import net.minecraft.class_9836;

public final class a {
   private static final List<String> ALL = List.of(
      "full",
      "bottomslab",
      "topslab",
      "diagonal",
      "visible",
      "offhand",
      "empty",
      "disable",
      "menu",
      "exhausted",
      "offhandexhausted",
      "slabitem",
      "jumpheld",
      "edgerestart",
      "emptyrestart",
      "yawwrap",
      "yawitem",
      "walkon",
      "sprinton",
      "edgeon",
      "slabstart",
      "slabwalkon",
      "slabedgeon",
      "slabsprint",
      "slabback",
      "topslabstart",
      "interactive",
      "jumpon"
   );
   private static final List<String> RUN_UP = List.of("walkon", "sprinton", "edgeon", "slabwalkon", "slabedgeon", "slabsprint", "jumpon");
   private static final List<String> SLAB_EDGE = List.of("slabstart", "slabwalkon", "slabedgeon", "slabsprint", "slabback", "topslabstart");
   private static final Deque<String> QUEUE = new ArrayDeque<>();
   private static final List<String> FAILURES = new ArrayList<>();
   private static final Map<v, Boolean> ENABLED = new LinkedHashMap<>();
   private static final Map<d<?>, JsonElement> SETTINGS = new LinkedHashMap<>();
   private static final List<String> PROBLEMS = new ArrayList<>();
   private static boolean registered;
   private static boolean verbose;
   private static boolean trace;
   private static boolean exitWhenDone;
   private static String scenario;
   private static int tick;
   private static int startedAt;
   private static int stoppedAt;
   private static double lowestY;
   private static double distance;
   private static float viewYaw;
   private static float viewPitch;
   private static float viewMoved;
   private static int sneakTicks;
   private static int uprightTicks;
   private static int firstEmptyAt;
   private static int edgeGuardTicks;
   private static int jumpCount;
   private static int airborneTicks;
   private static int activeAirborneTicks;
   private static int edgeStoppedAt;
   private static int idleGuardTicks;
   private static int resumedGuardTicks;
   private static int yawAcquisitions;
   private static int cameraSeamCrossings;
   private static int rotationPackets;
   private static int moduloYawJumps;
   private static boolean wasGrounded;
   private static boolean wasAiming;
   private static boolean packetYawSeeded;
   private static double stoppedX;
   private static double stoppedZ;
   private static double stoppedDistance;
   private static double highestY;
   private static float packetYaw;
   private static float previousYawDelta;
   private static float largestYawDelta;
   private static int itemUsedAt;
   private static int itemPackets;
   private static int itemMovementChecks;
   private static boolean waitingForItemMovement;
   private static float itemViewYaw;
   private static float itemCameraGap;
   private static float itemYawDelta;
   private static float itemViewError;
   private static CompletableFuture<Float> projectileYawError;
   private static CompletableFuture<a.m> result;
   private static CompletableFuture<a.m> menuStart;
   private static boolean menuOpened;
   private static Integer savedRenderDistance;
   private static Integer savedSimulationDistance;
   private static int movementPackets;
   private static int usePackets;
   private static int swingPackets;
   private static int tickEndPackets;
   private static int crouchChecks;
   private static int shiftChanges;
   private static int lateUsePackets;
   private static int lateSwingPackets;
   private static int earlyCrouchChanges;
   private static boolean movementSent;
   private static boolean sentShift;
   private static boolean previousTickShift;
   private static int enabledAt;
   private static int firstUseAt;
   private static boolean firstUseCrouched;
   private static boolean menuSeen;

   private a() {
   }

   public static boolean unattended() {
      return qo.DEV && scenario != null && class_310.method_1551().method_1576() != null;
   }

   public static void observePacket(class_2596<?> var0) {
      if (qo.DEV && scenario != null && startedAt >= 0 && stoppedAt < 0) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1724 != null && var1.method_1576() != null) {
            if (var0 instanceof class_9836) {
               tickEndPackets++;
               movementSent = false;
               previousTickShift = sentShift;
            } else if (var0 instanceof class_2851 var2) {
               if (var2.comp_3139().comp_3164() != sentShift) {
                  shiftChanges++;
               }

               sentShift = var2.comp_3139().comp_3164();
            } else if (var0 instanceof class_2828 var3) {
               movementPackets++;
               movementSent = true;
               float var5 = var3.method_12271(Float.NaN);
               if (trace) {
                  qo.LOGGER.info(String.format(Locale.ROOT, "Velocity packet t=%d move yaw=%.2f", tick - startedAt, var5));
               }

               if (Float.isFinite(var5)) {
                  rotationPackets++;
                  if (packetYawSeeded) {
                     float var6 = Math.abs(var5 - packetYaw);
                     largestYawDelta = Math.max(largestYawDelta, var6);
                     if (var6 > 320.0F && previousYawDelta < 30.0F) {
                        moduloYawJumps++;
                     }

                     if (waitingForItemMovement) {
                        itemMovementChecks++;
                        expect(var6 <= 180.001F, "movement following item use changed yaw by more than half a turn");
                        waitingForItemMovement = false;
                     }

                     previousYawDelta = var6;
                  }

                  packetYaw = var5;
                  packetYawSeeded = true;
               }

               if (scenario.equals("full")) {
                  crouchChecks++;
                  if (var1.field_1724.method_18276() != previousTickShift) {
                     earlyCrouchChanges++;
                  }
               }
            } else if (var0 instanceof class_2886 var4 && scenario.equals("yawitem")) {
               if (trace) {
                  qo.LOGGER.info(String.format(Locale.ROOT, "Velocity packet t=%d item yaw=%.2f", tick - startedAt, var4.method_60586()));
               }

               itemPackets++;
               expect(packetYawSeeded && B0.m40(), "item test did not use the item while silent aim was active");
               expect(var4.method_12551() == class_1268.field_5810, "item test used the wrong hand");
               itemCameraGap = Math.abs(var1.field_1724.method_36454() - packetYaw);
               itemYawDelta = Math.abs(var4.method_60586() - packetYaw);
               itemViewError = Math.abs(class_3532.method_15393(var4.method_60586() - var1.field_1724.method_36454()));
               expect(
                  itemYawDelta <= 180.001F && itemViewError < 0.001F && Math.abs(var4.method_60587() - var1.field_1724.method_36455()) < 0.001F,
                  "item packet did not preserve the camera direction on the nearest yaw branch"
               );
               packetYaw = var4.method_60586();
               previousYawDelta = itemYawDelta;
               waitingForItemMovement = true;
            } else if (var0 instanceof class_2885) {
               usePackets++;
               if (firstUseAt < 0) {
                  firstUseAt = tick - startedAt;
                  firstUseCrouched = sentShift;
               }

               if (movementSent) {
                  lateUsePackets++;
               }
            } else if (var0 instanceof class_2879) {
               swingPackets++;
               if (movementSent) {
                  lateSwingPackets++;
               }
            }
         }
      }
   }

   static void run(class_310 var0, String var1) {
      if (qo.DEV && var0.method_1576() != null) {
         if (!registered) {
            registered = true;
            ClientTickEvents.START_CLIENT_TICK.register(a::startTick);
            ClientTickEvents.END_CLIENT_TICK.register(a::sampleTick);
         }

         String[] var2 = var1.split(";");
         String var3 = var2[0];
         switch (var3) {
            case "setup":
               if (scenario != null || !QUEUE.isEmpty()) {
                  qo.LOGGER.warn("Velocity setup cannot interrupt an active check");
                  return;
               }

               FAILURES.clear();
               limitTestDistances(var0);
               command(var0, "gamerule send_command_feedback false");
               command(var0, "gamemode survival");
               command(var0, "time set noon");
               platform(var0, "full");
               command(var0, "gamerule respawn_radius 0");
               command(var0, "setworldspawn 0 200 0");
               break;
            case "run":
               String var5 = var2.length > 1 ? var2[1] : "all";
               if (var5.equals("all")) {
                  QUEUE.addAll(ALL);
               } else if (ALL.contains(var5)) {
                  QUEUE.add(var5);
               } else {
                  qo.LOGGER.warn("Unknown Velocity scenario {} (available: {})", var5, ALL);
               }
               break;
            case "exit":
               exitWhenDone = true;
               break;
            case "verbose":
               verbose = var2.length < 2 || Boolean.parseBoolean(var2[1]);
               break;
            case "trace":
               trace = var2.length < 2 || Boolean.parseBoolean(var2[1]);
               break;
            default:
               qo.LOGGER.warn("Unknown Velocity check {}", var1);
         }
      } else {
         qo.LOGGER.warn("Velocity checks require a development integrated-server world");
      }
   }

   private static void command(class_310 var0, String var1) {
      if (var0.field_1724 != null) {
         var0.field_1724.field_3944.method_45730(var1);
      }
   }

   private static void startTick(class_310 var0) {
      if (scenario == null) {
         if (!QUEUE.isEmpty() && var0.field_1724 != null && var0.method_1576() != null) {
            begin(var0, QUEUE.removeFirst());
         } else if (QUEUE.isEmpty()) {
            if (!ENABLED.isEmpty() || exitWhenDone) {
               restore(var0);
            }

            if (exitWhenDone) {
               exitWhenDone = false;
               command(var0, "fill -3 199 -3 3 199 0 minecraft:smooth_quartz");
               qo.LOGGER.info(FAILURES.isEmpty() ? "VELOCITY CHECK PASSED" : "VELOCITY CHECK FAILED: {}", FAILURES);
               var0.method_1592();
            }
         }
      } else {
         tick++;
         class_746 var1 = var0.field_1724;
         if (var1 != null && var0.method_1576() != null) {
            if (var0.field_1729.method_1613()) {
               var0.field_1729.method_1610();
            }

            if (startedAt < 0) {
               if (tick < 12 || !stageReady(var1)) {
                  if (tick > 200) {
                     abort(var0, "server did not prepare platform, position and inventory within 200 ticks");
                  }

                  return;
               }

               startedAt = tick;
               sentShift = previousTickShift = var1.method_71091().comp_3164();
               viewYaw = var1.method_36454();
               viewPitch = var1.method_36455();
               if (!runUp()) {
                  enabledAt = 0;
                  y.VELOCITY.setEnabled(true);
               }
            }

            if (stoppedAt < 0) {
               int var2 = tick - startedAt;
               int var3 = scenario.equals("empty")
                  ? 20
                  : (
                     scenario.equals("disable") || scenario.equals("menu")
                        ? 75
                        : (!scenario.equals("jumpheld") && !scenario.equals("yawwrap") ? (!restartRun() && !runUp() ? 120 : 160) : 200)
                  );
               if (var2 < var3 && !(var1.method_23318() < startY() - 1.5)) {
                  inputs(var0, var2);
               } else {
                  stoppedAt = tick;
                  releaseKeys(var0);
                  var0.field_1690.field_1832.method_23481(true);
                  y.VELOCITY.setEnabled(false);
                  if (B0.m98() || B0.m87()) {
                     PROBLEMS.add("disabling left a runtime override active");
                  }

                  closeMenu(var0);
               }
            } else {
               if (tick - stoppedAt >= 12 && result == null) {
                  result = snapshot(var0);
               }

               if (result == null || !result.isDone()) {
                  if (tick - stoppedAt > 100) {
                     abort(var0, "server did not answer verification within 100 ticks");
                  }
               } else if (result.isCompletedExceptionally()) {
                  abort(var0, "server snapshot failed");
               } else {
                  finish(var0, result.join());
               }
            }
         } else {
            if (tick > 300) {
               abort(var0, "world disappeared");
            }
         }
      }
   }

   private static void begin(class_310 var0, String var1) {
      limitTestDistances(var0);
      if (ENABLED.isEmpty()) {
         for (v var3 : List.of(
            y.VELOCITY,
            y.SILENT_AURA,
            y.AIM_ASSIST,
            y.AUTO_CLICKER,
            y.TRIGGERBOT,
            y.HIT_SELECT,
            y.W_TAP,
            y.MACE_BOT,
            y.CRYSTAL_ASSIST,
            y.CRYSTAL_AURA,
            y.GRIM_BYPASSES
         )) {
            ENABLED.put(var3, var3.enabled());
            var3.setEnabled(false);
         }

         for (d var5 : y.VELOCITY.settings()) {
            SETTINGS.put(var5, var5.save().deepCopy());
         }
      }

      scenario = var1;
      tick = 0;
      stoppedAt = -1;
      startedAt = -1;
      lowestY = 200.0;
      distance = 0.0;
      viewMoved = 0.0F;
      uprightTicks = 0;
      sneakTicks = 0;
      firstEmptyAt = -1;
      edgeGuardTicks = 0;
      resumedGuardTicks = 0;
      idleGuardTicks = 0;
      activeAirborneTicks = 0;
      airborneTicks = 0;
      jumpCount = 0;
      moduloYawJumps = 0;
      rotationPackets = 0;
      cameraSeamCrossings = 0;
      yawAcquisitions = 0;
      edgeStoppedAt = -1;
      stoppedDistance = 0.0;
      stoppedZ = 0.0;
      stoppedX = 0.0;
      highestY = 200.0;
      wasGrounded = true;
      packetYawSeeded = false;
      wasAiming = false;
      largestYawDelta = 0.0F;
      previousYawDelta = 0.0F;
      packetYaw = 0.0F;
      itemUsedAt = -1;
      itemMovementChecks = 0;
      itemPackets = 0;
      waitingForItemMovement = false;
      itemViewError = 0.0F;
      itemYawDelta = 0.0F;
      itemCameraGap = 0.0F;
      itemViewYaw = 0.0F;
      projectileYawError = null;
      menuStart = null;
      result = null;
      menuOpened = false;
      shiftChanges = 0;
      crouchChecks = 0;
      tickEndPackets = 0;
      swingPackets = 0;
      usePackets = 0;
      movementPackets = 0;
      earlyCrouchChanges = 0;
      lateSwingPackets = 0;
      lateUsePackets = 0;
      previousTickShift = false;
      sentShift = false;
      movementSent = false;
      firstUseAt = -1;
      enabledAt = -1;
      menuSeen = false;
      firstUseCrouched = false;
      PROBLEMS.clear();
      releaseKeys(var0);
      y.VELOCITY.setEnabled(false);
      y.VELOCITY.settings().forEach(d::reset);
      y.VELOCITY.silentAim.set(!var1.equals("visible"));
      y.VELOCITY.turnSpeed.set(1080.0);
      if (var1.equals("edgerestart")) {
         y.VELOCITY.turnSpeed.set(180.0);
      }

      y.VELOCITY.placeDelay.set(1.0);
      platform(var0, var1);
      qo.LOGGER.info("Velocity check {}: preparing survival bridge", var1);
   }

   private static void platform(class_310 var0, String var1) {
      command(var0, "gamemode survival");
      command(var0, "fill -24 196 -24 24 205 40 minecraft:air");
      command(var0, "fill -3 199 " + (RUN_UP.contains(var1) ? "-7" : "-3") + " 3 199 " + (var1.equals("empty") ? "6" : "0") + " minecraft:smooth_quartz");
      if (var1.equals("bottomslab") || var1.equals("topslab") || var1.equals("slabitem")) {
         command(var0, "fill -3 199 1 3 199 1 minecraft:smooth_quartz_slab[type=" + (var1.equals("topslab") ? "top" : "bottom") + "]");
      }

      if (var1.equals("interactive")) {
         command(var0, "fill -3 199 0 3 199 0 minecraft:crafting_table");
      }

      if (SLAB_EDGE.contains(var1)) {
         command(
            var0,
            "fill -3 199 "
               + (RUN_UP.contains(var1) ? "-2" : "0")
               + " 3 199 0 minecraft:smooth_quartz_slab[type="
               + (var1.equals("topslabstart") ? "top" : "bottom")
               + "]"
         );
      }
      String var2 = switch (var1) {
         case "empty", "offhand" -> "air";
         case "offhandexhausted" -> "wooden_sword";
         case "exhausted", "emptyrestart" -> "stone 1";
         case "slabitem" -> "stone_slab 64";
         default -> "stone 64";
      };

      String var3 = switch (var1) {
         case "offhand" -> "stone 64";
         case "offhandexhausted" -> "stone 1";
         case "yawitem" -> "snowball 16";
         default -> "air";
      };
      command(var0, "item replace entity @s weapon.mainhand with minecraft:" + var2);
      command(var0, "item replace entity @s weapon.offhand with minecraft:" + var3);
      command(
         var0,
         "tp @s 0.5 "
            + startY()
            + " "
            + startZ()
            + " "
            + (!var1.equals("visible") && !var1.equals("slabback") ? (!var1.equals("yawwrap") && !var1.equals("yawitem") ? "0 0" : "360 0") : "180 75")
      );
   }

   private static boolean runUp() {
      return scenario != null && RUN_UP.contains(scenario);
   }

   private static double startY() {
      return scenario != null && SLAB_EDGE.contains(scenario) && !scenario.equals("topslabstart") && !runUp() ? 199.5 : 200.0;
   }

   private static double startZ() {
      return runUp() ? -5.5 : 0.5;
   }

   private static double enableAtZ() {
      String var0 = scenario == null ? "" : scenario;

      return switch (var0) {
         case "walkon", "slabwalkon" -> 0.35;
         case "sprinton", "slabsprint" -> 0.45;
         case "edgeon", "slabedgeon" -> 0.95;
         case "jumpon" -> 0.0;
         default -> Double.NaN;
      };
   }

   private static boolean stageReady(class_746 var0) {
      boolean var1 = Math.abs(var0.method_23317() - 0.5) < 0.03
         && Math.abs(var0.method_23318() - startY()) < 0.03
         && Math.abs(var0.method_23321() - startZ()) < 0.03
         && var0.method_24828();
      class_1799 var2 = offhandRun() ? var0.method_6079() : var0.method_6047();
      boolean var3 = scenario.equals("empty")
         ? var0.method_6047().method_7960() && var0.method_6079().method_7960()
         : var2.method_7947() == initialBlocks() && var2.method_31574(scenario.equals("slabitem") ? class_1802.field_8595 : class_1802.field_20391);
      if (scenario.equals("offhandexhausted")) {
         var3 &= var0.method_6047().method_31574(class_1802.field_8091);
      }

      if (scenario.equals("yawitem")) {
         var3 &= var0.method_6079().method_31574(class_1802.field_8543) && var0.method_6079().method_7947() == 16;
      }

      return var1 && var3;
   }

   private static boolean offhandRun() {
      return "offhand".equals(scenario) || "offhandexhausted".equals(scenario);
   }

   private static boolean exhaustionRun() {
      return "exhausted".equals(scenario) || "offhandexhausted".equals(scenario) || "emptyrestart".equals(scenario);
   }

   private static boolean restartRun() {
      return "edgerestart".equals(scenario) || "emptyrestart".equals(scenario);
   }

   private static int initialBlocks() {
      return exhaustionRun() ? 1 : 64;
   }

   private static void inputs(class_310 var0, int var1) {
      boolean var2 = (scenario.equals("disable") || scenario.equals("menu")) && var1 >= 50;
      if (restartRun()) {
         class_746 var3 = var0.field_1724;
         boolean var4 = !scenario.equals("emptyrestart") || var3.method_6047().method_7960();
         if (edgeStoppedAt < 0
            && var1 > 5
            && var4
            && var3.method_24828()
            && B0.m98()
            && var3.method_23321() - Math.floor(var3.method_23321()) >= 0.2
            && var0.field_1687.method_8320(var3.method_24515().method_10074()).method_26215()) {
            edgeStoppedAt = var1;
            stoppedX = var3.method_23317();
            stoppedZ = var3.method_23321();
            stoppedDistance = distance;
            qo.LOGGER.info("Velocity edge pause {} t={} at {},{}", new Object[]{scenario, var1, stoppedX, stoppedZ});
         }

         var2 = edgeStoppedAt >= 0 && var1 < edgeStoppedAt + 22;
         if (edgeStoppedAt >= 0 && var1 == edgeStoppedAt + 22) {
            y.VELOCITY.turnSpeed.set(1080.0);
         }
      }

      if (scenario.equals("yawwrap") || scenario.equals("yawitem")) {
         float var5 = 360.0F + (scenario.equals("yawitem") ? 12.0F : 4.0F) * (float)Math.sin(var1 * 0.24);
         if (Math.floor(viewYaw / 360.0) != Math.floor(var5 / 360.0)) {
            cameraSeamCrossings++;
         }

         var0.field_1724.method_36456(var5);
         viewYaw = var5;
         if (!scenario.equals("yawwrap")) {
            if (itemUsedAt < 0 && var1 >= 30 && B0.m40() && packetYawSeeded && Math.abs(var5 - packetYaw) > 180.01F) {
               itemUsedAt = var1;
               itemViewYaw = var5;
               var0.field_1761.method_2919(var0.field_1724, class_1268.field_5810);
            }
         } else {
            var2 = var1 >= 80 && var1 < 110;
            var0.field_1690.field_1832.method_23481(var2);
            if (var1 == 82) {
               y.VELOCITY.setEnabled(false);
            }

            if (var1 == 110) {
               y.VELOCITY.setEnabled(true);
            }
         }

         if (itemUsedAt >= 0 && var1 == itemUsedAt + 3) {
            projectileYawError = snowballDirection(var0);
         }
      }

      boolean var6 = scenario.equals("visible") || scenario.equals("slabback");
      var0.field_1690.field_1894.method_23481(!var2 && !var6);
      var0.field_1690.field_1881.method_23481(!var2 && var6);
      var0.field_1690.field_1849.method_23481(!var2 && scenario.equals("diagonal"));
      var0.field_1690.field_1867.method_23481(scenario.equals("sprinton") || scenario.equals("slabsprint"));
      var0.field_1690.field_1903.method_23481(scenario.equals("jumpheld") && var1 >= 2 || scenario.equals("jumpon"));
      if (scenario.equals("disable") && var1 == 50) {
         var0.field_1690.field_1832.method_23481(true);
         y.VELOCITY.setEnabled(false);
      }

      if (scenario.equals("menu") && var1 == 50) {
         var0.method_1507(new class_408("", false));
         var0.field_1690.field_1832.method_23481(true);
         menuOpened = true;
      }

      if (scenario.equals("menu") && var1 == 55) {
         menuStart = snapshot(var0);
      }
   }

   private static void sampleTick(class_310 var0) {
      if (scenario != null && startedAt >= 0 && var0.field_1724 != null) {
         class_746 var1 = var0.field_1724;
         if (stoppedAt < 0 && var0.field_1755 != null && !menuOpened) {
            menuSeen = true;
         }

         if (runUp()
            && stoppedAt < 0
            && enabledAt < 0
            && var1.method_23321() >= enableAtZ()
            && (!scenario.equals("jumpon") || !var1.method_24828() && var1.method_18798().field_1351 > 0.0)) {
            enabledAt = tick - startedAt + 1;
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Velocity %s switched on before t=%d at z=%.3f speed=%.3f grounded=%s",
                     scenario,
                     enabledAt,
                     var1.method_23321(),
                     var1.method_18798().method_37267(),
                     var1.method_24828()
                  )
               );
            y.VELOCITY.setEnabled(true);
         }

         lowestY = Math.min(lowestY, var1.method_23318());
         highestY = Math.max(highestY, var1.method_23318());
         distance = Math.max(distance, Math.hypot(var1.method_23317() - 0.5, var1.method_23321() - 0.5));
         float var2 = Math.abs(class_3532.method_15393(var1.method_36454() - viewYaw)) + Math.abs(var1.method_36455() - viewPitch);
         viewMoved = Math.max(viewMoved, var2);
         if (stoppedAt < 0) {
            if (B0.m40() && !wasAiming) {
               yawAcquisitions++;
            }

            wasAiming = B0.m40();
            if (scenario.equals("jumpheld")) {
               if (!var1.method_24828()) {
                  airborneTicks++;
                  if (B0.m87()) {
                     activeAirborneTicks++;
                  } else {
                     addProblem("holding jump released Velocity while airborne");
                  }

                  if (wasGrounded && var1.method_18798().field_1351 > 0.1) {
                     jumpCount++;
                  }
               }

               wasGrounded = var1.method_24828();
            }

            if (restartRun() && edgeStoppedAt >= 0) {
               int var3 = tick - startedAt - edgeStoppedAt;
               boolean var4 = B0.m87() && B0.m98() && var1.field_3913.field_54155.comp_3164();
               if (var3 < 22) {
                  if (var4) {
                     idleGuardTicks++;
                  } else {
                     addProblem("edge protection released while movement keys were idle");
                  }

                  expect(
                     Math.hypot(var1.method_23317() - stoppedX, var1.method_23321() - stoppedZ) < 0.35, "residual movement carried player off the stopped edge"
                  );
               } else if (var4) {
                  resumedGuardTicks++;
               }
            }
         }

         if (trace && stoppedAt < 0) {
            M1706 var5 = (M1706)var1;
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Velocity tick %s t=%d pos=%.3f,%.3f,%.3f v=%.3f,%.3f,%.3f ground=%s shift=%s sprint=%s sent=%.1f,%.1f aim=%.1f,%.1f view=%.1f %s",
                     scenario,
                     tick - startedAt,
                     var1.method_23317(),
                     var1.method_23318(),
                     var1.method_23321(),
                     var1.method_18798().field_1352,
                     var1.method_18798().field_1351,
                     var1.method_18798().field_1350,
                     var1.method_24828(),
                     var1.field_3913.field_54155.comp_3164(),
                     var1.method_5624(),
                     var5.uwuclient$yRotLast(),
                     var5.uwuclient$xRotLast(),
                     B0.m76(var1),
                     B0.m77(var1),
                     var1.method_36454(),
                     B0.m99()
                  )
               );
         }

         if (verbose && stoppedAt < 0 && (tick - startedAt) % 20 == 0) {
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Velocity trace %s t=%d pos=%.3f,%.3f,%.3f grounded=%s active=%s sneak=%s inputShift=%s view=%.2f,%.2f blocks=%d/%d",
                     scenario,
                     tick - startedAt,
                     var1.method_23317(),
                     var1.method_23318(),
                     var1.method_23321(),
                     var1.method_24828(),
                     B0.m87(),
                     B0.m98(),
                     var1.field_3913.field_54155.comp_3164(),
                     var1.method_36454(),
                     var1.method_36455(),
                     var1.method_6047().method_7947(),
                     var1.method_6079().method_7947()
                  )
               );
         }

         if (stoppedAt < 0 && tick - startedAt < 50) {
            if (var1.field_3913.field_54155.comp_3164()) {
               sneakTicks++;
            } else {
               uprightTicks++;
            }
         }

         if (scenario.equals("empty") && stoppedAt < 0 && (B0.m87() || B0.m98())) {
            addProblem("empty hands left Velocity active");
         }

         if (exhaustionRun() && stoppedAt < 0 && (offhandRun() ? var1.method_6079() : var1.method_6047()).method_7960()) {
            if (firstEmptyAt < 0) {
               firstEmptyAt = tick - startedAt;
            }

            if (B0.m87() && B0.m98() && var1.field_3913.field_54155.comp_3164()) {
               edgeGuardTicks++;
            }
         }

         if ((scenario.equals("disable") || scenario.equals("menu")) && tick - startedAt >= 53 && stoppedAt < 0) {
            if (B0.m87() || B0.m98()) {
               addProblem("disabled or open-screen module retained an override");
            }

            if (scenario.equals("disable") && (!var0.field_1690.field_1832.method_1434() || !var1.field_3913.field_54155.comp_3164())) {
               addProblem("disabling swallowed the manually held shift key");
            }
         }
      }
   }

   private static CompletableFuture<a.m> snapshot(class_310 var0) {
      CompletableFuture var1 = new CompletableFuture();
      class_1132 var2 = var0.method_1576();
      if (var2 != null && var0.field_1724 != null) {
         UUID var3 = var0.field_1724.method_5667();
         boolean var4 = offhandRun();
         boolean var5 = scenario.equals("slabitem");
         boolean var6 = scenario.equals("offhandexhausted");
         class_2248 var7 = var5 ? class_2246.field_10454 : class_2246.field_10340;
         var2.execute(
            () -> {
               try {
                  class_3222 var7x = var2.method_3760().method_14602(var3);
                  if (var7x == null) {
                     throw new IllegalStateException("Server player disappeared");
                  }

                  int var8 = 0;
                  int var9 = 0;
                  boolean var10 = true;
                  boolean var11 = true;

                  for (class_2338 var13 : class_2338.method_10094(-24, 196, -24, 24, 205, 40)) {
                     class_2680 var14 = var2.method_30002().method_8320(var13);
                     if (var14.method_27852(var7)) {
                        var8++;
                        class_2771 var15 = var5 ? (class_2771)var14.method_11654(class_2482.field_11501) : null;
                        var9 += var15 == class_2771.field_12682 ? 2 : 1;
                        var10 &= !var5 || var15 == class_2771.field_12681;
                        var11 &= var13.method_10264() == 199;
                     }
                  }

                  var1.complete(
                     new a.m(
                        var8,
                        var9,
                        (var4 ? var7x.method_6079() : var7x.method_6047()).method_7947(),
                        var10,
                        !var6 || var7x.method_6047().method_31574(class_1802.field_8091),
                        var11,
                        var7x.method_6079().method_7947(),
                        var7x.method_23317(),
                        var7x.method_23318(),
                        var7x.method_23321()
                     )
                  );
               } catch (Exception var16) {
                  var1.completeExceptionally(var16);
               }
            }
         );
         return var1;
      } else {
         var1.completeExceptionally(new IllegalStateException("No integrated server"));
         return var1;
      }
   }

   private static CompletableFuture<Float> snowballDirection(class_310 var0) {
      CompletableFuture var1 = new CompletableFuture();
      UUID var2 = var0.field_1724.method_5667();
      float var3 = itemViewYaw;
      var0.method_1576()
         .execute(
            () -> {
               try {
                  for (class_1297 var5 : var0.method_1576().method_30002().method_27909()) {
                     if (var5 instanceof class_1680 var6
                        && var6.method_24921() != null
                        && var2.equals(var6.method_24921().method_5667())
                        && var6.method_18798().method_37268() > 1.0E-4) {
                        class_243 var7 = var6.method_18798();
                        float var8 = (float)(class_3532.method_15349(var7.field_1350, var7.field_1352) * 180.0F / (float)Math.PI) - 90.0F;
                        var1.complete(Math.abs(class_3532.method_15393(var8 - var3)));
                        return;
                     }
                  }

                  var1.complete(Float.NaN);
               } catch (Exception var9) {
                  var1.completeExceptionally(var9);
               }
            }
         );
      return var1;
   }

   private static void finish(class_310 var0, a.m var1) {
      boolean var2 = scenario.equals("empty");
      expect(tickEndPackets >= 10 && movementPackets > 0, "outbound observer did not see complete movement ticks");
      expect(lateUsePackets == 0, lateUsePackets + " block-use packets followed movement before tick end");
      expect(lateSwingPackets == 0, lateSwingPackets + " swing packets followed movement before tick end");
      expect(moduloYawJumps == 0, moduloYawJumps + " raw yaw jumps exceeded 320 degrees after a small turn");
      expect(var2 ? usePackets == 0 : usePackets >= var1.placedItems, "outbound use packets disagreed with actual placements");
      if (!var2) {
         expect(swingPackets > 0, "successful bridge never sent an arm swing");
      }

      if (scenario.equals("full")) {
         expect(crouchChecks >= 20 && shiftChanges >= 2, "crouch regression did not exercise enough input transitions");
         expect(earlyCrouchChanges == 0, earlyCrouchChanges + " movement ticks changed crouching before vanilla input timing");
      }

      int var3 = exhaustionRun() ? 1 : (!scenario.equals("disable") && !scenario.equals("menu") ? 5 : 2);
      double var4 = !scenario.equals("bottomslab") && !scenario.equals("slabitem") && (!SLAB_EDGE.contains(scenario) || scenario.equals("topslabstart"))
         ? 199.85
         : 199.35;
      expect(lowestY >= var4, "fell below bridge height");
      expect(var1.y >= var4, "server player fell below bridge height");
      expect(var2 ? var1.blocks == 0 : var1.blocks >= var3, "insufficient actual server placements: " + var1.blocks);
      if (!var2) {
         expect(initialBlocks() - var1.remaining == var1.placedItems, "server inventory consumption disagreed with placed blocks");
         if (!runUp() && !SLAB_EDGE.contains(scenario)) {
            double var6 = scenario.equals("diagonal") ? 8.0 : var3;
            expect(Math.hypot(var1.x - 0.5, var1.z - 0.5) >= var6, "player did not advance along the bridge");
         } else {
            expect(var1.z >= 1.0 + var3, "player did not advance along the bridge");
         }
      }

      if (runUp()) {
         expect(enabledAt >= 0, "the run-up never reached the switch-on point");
      }

      if (scenario.equals("interactive")) {
         expect(firstUseCrouched, "the first click on the crafting table reached the server without a crouch");
         expect(!menuSeen, "a menu opened while bridging off a crafting table");
      }

      if (!var2 && !exhaustionRun() && !scenario.equals("jumpheld") && !scenario.equals("jumpon") && !restartRun() && !scenario.equals("interactive")) {
         expect(uprightTicks > sneakTicks, "bridge crouched more than it walked upright");
      }

      if (exhaustionRun()) {
         expect(var1.blocks == 1 && var1.remaining == 0, "the last held block was not consumed exactly once");
         expect(firstEmptyAt >= 0 && firstEmptyAt < 80 && edgeGuardTicks >= 20, "edge crouching did not remain active long enough after exhaustion");
         expect(var1.otherHandPreserved, "offhand exhaustion changed the main-hand sword");
      }

      if (scenario.equals("slabitem")) {
         expect(var1.bottomSlabs, "placed slabs changed to top or double slabs");
      }

      if (scenario.equals("jumpheld")) {
         expect(
            jumpCount >= 3 && airborneTicks >= 30 && activeAirborneTicks == airborneTicks, "held space did not produce repeated active airborne bridge jumps"
         );
         expect(highestY >= 200.8 && highestY < 201.5 && var1.sameLayer, "jump bridging changed layer or built a tower");
      }

      if (restartRun()) {
         expect(edgeStoppedAt >= 0 && idleGuardTicks >= 20 && resumedGuardTicks >= 10, "did not preserve real edge protection through stop and restart");
         if (!exhaustionRun()) {
            expect(distance >= stoppedDistance + 3.0, "walking did not resume placement and movement after the edge pause");
         }
      }

      if (scenario.equals("yawwrap")) {
         expect(cameraSeamCrossings >= 4 && yawAcquisitions >= 2 && rotationPackets >= 40, "yaw regression did not cross the seam and reacquire silent aim");
         expect(largestYawDelta < 180.0F, "raw packet yaw snapped at rotation handover");
      }

      if (scenario.equals("yawitem")) {
         expect(
            itemUsedAt >= 30 && itemPackets == 1 && itemMovementChecks == 1 && itemCameraGap > 180.0F,
            "item yaw test did not exercise a distinct full-turn branch and subsequent movement"
         );
         expect(var1.offhandRemaining == 15, "server did not consume exactly one offhand snowball");
         expect(
            projectileYawError != null && projectileYawError.isDone() && !projectileYawError.isCompletedExceptionally() && projectileYawError.join() < 4.0F,
            "server snowball did not follow the visible camera"
         );
         qo.LOGGER
            .info(
               "Velocity item yaw: used at {}, packets {}, next movements {}, camera gap {}, item delta {}, view error {}, server offhand {}",
               new Object[]{itemUsedAt, itemPackets, itemMovementChecks, itemCameraGap, itemYawDelta, itemViewError, var1.offhandRemaining}
            );
      }

      if (scenario.equals("visible")) {
         expect(viewMoved > 0.1F, "visible aim never moved the view");
      } else {
         expect(viewMoved < 0.05F, "silent aim changed the visible camera");
      }

      if (scenario.equals("menu")) {
         expect(menuStart != null && menuStart.isDone() && !menuStart.isCompletedExceptionally(), "missing menu-start server snapshot");
         if (menuStart != null && menuStart.isDone() && !menuStart.isCompletedExceptionally()) {
            expect(var1.blocks == menuStart.join().blocks, "placed blocks while chat was open");
         }
      }

      if (!PROBLEMS.isEmpty()) {
         FAILURES.add(scenario);
      }

      qo.LOGGER
         .info(
            String.format(
               Locale.ROOT,
               "Velocity check %s: %s | server placed %d, remaining %d; distance %.2f, minimum y %.3f, server y %.3f; view moved %.3f degrees; shift %d/%d ticks; empty at %d, guarded %d ticks%s",
               scenario,
               PROBLEMS.isEmpty() ? "PASS" : "FAIL",
               var1.blocks,
               var1.remaining,
               distance,
               lowestY,
               var1.y,
               viewMoved,
               sneakTicks,
               uprightTicks,
               firstEmptyAt,
               edgeGuardTicks,
               PROBLEMS.isEmpty() ? "" : " | " + String.join("; ", PROBLEMS)
            )
         );
      qo.LOGGER
         .info(
            "Velocity packets {}: {} move, {} use, {} swing, {} tick-end; late use/swing {}/{}; crouch checked {}, shift changes {}, early crouch {}",
            new Object[]{
               scenario,
               movementPackets,
               usePackets,
               swingPackets,
               tickEndPackets,
               lateUsePackets,
               lateSwingPackets,
               crouchChecks,
               shiftChanges,
               earlyCrouchChanges
            }
         );
      qo.LOGGER
         .info(
            String.format(
               Locale.ROOT,
               "Velocity start %s: switched on at t=%d, first block use at t=%d (%d ticks later); server at x=%.2f y=%.3f z=%.2f",
               scenario,
               enabledAt,
               firstUseAt,
               firstUseAt >= 0 && enabledAt >= 0 ? firstUseAt - enabledAt : -1,
               var1.x,
               var1.y,
               var1.z
            )
         );
      if (scenario.equals("jumpheld") || restartRun() || scenario.equals("yawwrap")) {
         qo.LOGGER
            .info(
               "Velocity movement {}: jumps {}, airborne {}/{} active; edge stop {}, idle/resumed guard {}/{}; yaw acquisitions {}, camera seams {}, rotations {}, maximum raw delta {}, modulo jumps {}",
               new Object[]{
                  scenario,
                  jumpCount,
                  activeAirborneTicks,
                  airborneTicks,
                  edgeStoppedAt,
                  idleGuardTicks,
                  resumedGuardTicks,
                  yawAcquisitions,
                  cameraSeamCrossings,
                  rotationPackets,
                  largestYawDelta,
                  moduloYawJumps
               }
            );
      }

      releaseKeys(var0);
      scenario = null;
   }

   private static void expect(boolean var0, String var1) {
      if (!var0) {
         addProblem(var1);
      }
   }

   private static void addProblem(String var0) {
      if (!PROBLEMS.contains(var0)) {
         PROBLEMS.add(var0);
      }
   }

   private static void abort(class_310 var0, String var1) {
      FAILURES.add(scenario);
      qo.LOGGER.info("Velocity check {}: FAIL | {}", scenario, var1);
      y.VELOCITY.setEnabled(false);
      releaseKeys(var0);
      closeMenu(var0);
      scenario = null;
   }

   private static void closeMenu(class_310 var0) {
      if (menuOpened && var0.field_1755 instanceof class_408) {
         var0.method_1507(null);
      }

      menuOpened = false;
   }

   private static void releaseKeys(class_310 var0) {
      var0.field_1690.field_1894.method_23481(false);
      var0.field_1690.field_1881.method_23481(false);
      var0.field_1690.field_1913.method_23481(false);
      var0.field_1690.field_1849.method_23481(false);
      var0.field_1690.field_1903.method_23481(false);
      var0.field_1690.field_1832.method_23481(false);
      var0.field_1690.field_1867.method_23481(false);
      var0.field_1690.field_1886.method_23481(false);
      var0.field_1690.field_1904.method_23481(false);
   }

   private static void restore(class_310 var0) {
      if (!ENABLED.isEmpty()) {
         releaseKeys(var0);
         y.VELOCITY.setEnabled(false);
         SETTINGS.forEach(d::load);
         ENABLED.forEach(v::setEnabled);
         SETTINGS.clear();
         ENABLED.clear();
      }

      if (savedRenderDistance != null) {
         var0.field_1690.method_42503().method_41748(savedRenderDistance);
         savedRenderDistance = null;
      }

      if (savedSimulationDistance != null) {
         var0.field_1690.method_42510().method_41748(savedSimulationDistance);
         savedSimulationDistance = null;
      }
   }

   private static void limitTestDistances(class_310 var0) {
      if (savedRenderDistance == null) {
         savedRenderDistance = (Integer)var0.field_1690.method_42503().method_41753();
         savedSimulationDistance = (Integer)var0.field_1690.method_42510().method_41753();
      }

      var0.field_1690.method_42503().method_41748(4);
      var0.field_1690.method_42510().method_41748(5);
   }

   private record m(
      int blocks,
      int placedItems,
      int remaining,
      boolean bottomSlabs,
      boolean otherHandPreserved,
      boolean sameLayer,
      int offhandRemaining,
      double x,
      double y,
      double z
   ) {
   }
}
