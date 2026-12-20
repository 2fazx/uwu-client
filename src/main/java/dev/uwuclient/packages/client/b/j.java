package dev.uwuclient.packages.client.b;

import com.google.gson.JsonElement;
import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1518;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_10182;
import net.minecraft.class_10185;
import net.minecraft.class_10265;
import net.minecraft.class_1132;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2708;
import net.minecraft.class_2709;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import net.minecraft.class_2851;
import net.minecraft.class_310;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_9836;
import net.minecraft.class_2848.class_2849;

public final class j {
   private static final List<String> HOP_CASES = List.of(
      NativeModuleVault.literal(j.class, "e7eH86taZdUOajLsgcPMh55q8+nP7HKcQincX1bps8F0lgZ83Zp3dzXqilY="),
      NativeModuleVault.literal(j.class, "FvjuXqxCWZTwLYFbUi22UWfsDOJRZ4O5Rdv+2u73xaqoJRzBpSVlrVn4Sg0rww=="),
      NativeModuleVault.literal(j.class, "ko39RTXkM7/gVLnCGnH6pQp5c7w66WMNy8kEHxFklsjdrrJRiNjjbZdYloooBFW6g8Y="),
      NativeModuleVault.literal(j.class, "UknCNTbARhpTFBCfnckyIqIRKnAbbEDGdyuSoxHRO7stNexoR0XPU/8pnf4Pag==")
   );
   private static final int HOP_TICKS = 320;
   private static final Map<v, Boolean> ENABLED = new LinkedHashMap<>();
   private static final Map<d<?>, JsonElement> SETTINGS = new LinkedHashMap<>();
   private static final List<String> FAILURES = new ArrayList<>();
   private static boolean running;
   private static boolean exitWhenDone;
   private static boolean allowUnattended = true;
   private static j.o phase;
   private static int ticks;
   private static int totalTicks;
   private static int checks;
   private static long startedAt;
   private static CompletableFuture<j.k> pending;
   private static j.k flightStart;
   private static double configuredFlightSpeed;
   private static long disabledBreaks;
   private static int hopCase;
   private static int serverLandings;
   private static int serverAirSamples;
   private static int serverGlideSamples;
   private static boolean serverWasGrounded;
   private static boolean hopAbilitiesValid;
   private static boolean savedAutoJump;
   private static j.k hopStart;
   private static j.k hopLast;
   private static CompletableFuture<Void> runway;
   private static s.m correctionStart;
   private static boolean packetJump;
   private static boolean packetGrounded;
   private static boolean waitingGlideMovement;
   private static boolean glideInputObserved;
   private static double packetY;
   private static int releasedPacketTicks;
   private static int packetInputsThisTick;
   private static int packetTickEnds;
   private static int observedTakeoffs;
   private static int observedGlideCommands;
   private static int orderedGlideMoves;
   private static int packetOrderErrors;
   private static int duplicateInputs;

   private j() {
   }

   public static boolean unattended() {
      return qo.DEV && running && allowUnattended && class_310.method_1551().method_1576() != null;
   }

   public static void observePacket(class_2596<?> var0) {
      if (qo.DEV && running) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1724 != null && var1.method_1576() != null && var1.method_18854()) {
            boolean var2 = phase == j.o.ELYTRA;
            if (var0 instanceof class_9836) {
               releasedPacketTicks = packetJump ? 0 : releasedPacketTicks + 1;
               packetInputsThisTick = 0;
               if (var2) {
                  packetTickEnds++;
                  if (waitingGlideMovement) {
                     packetOrderErrors++;
                     waitingGlideMovement = false;
                  }
               }
            } else if (var0 instanceof class_2851 var3) {
               packetJump = var3.comp_3139().comp_3163();
               if (var2) {
                  if (++packetInputsThisTick > 1) {
                     duplicateInputs++;
                  }

                  if (waitingGlideMovement && packetJump) {
                     glideInputObserved = true;
                  }
               }
            } else if (var2 && var0 instanceof class_2848 var4 && var4.method_12365() == class_2849.field_12982) {
               observedGlideCommands++;
               if (packetJump || releasedPacketTicks < 1 || waitingGlideMovement) {
                  packetOrderErrors++;
               }

               waitingGlideMovement = true;
               glideInputObserved = false;
            } else if (var2 && var0 instanceof class_2828 var5) {
               double var6 = var5.method_12268(packetY);
               if (packetGrounded && !var5.method_12273() && var6 > packetY + 0.08) {
                  observedTakeoffs++;
                  if (!packetJump) {
                     packetOrderErrors++;
                  }
               }

               if (waitingGlideMovement) {
                  if (packetJump && glideInputObserved) {
                     orderedGlideMoves++;
                  } else {
                     packetOrderErrors++;
                  }

                  waitingGlideMovement = false;
               }

               packetY = var6;
               packetGrounded = var5.method_12273();
            }
         }
      }
   }

   public static void run(String var0) {
      class_310 var1 = class_310.method_1551();
      if (qo.DEV && var1.method_1576() != null && var1.field_1724 != null) {
         switch (var0) {
            case "run":
               if (!running) {
                  start(var1);
               }
               break;
            case "exit":
               exitWhenDone = true;
               break;
            case "log":
               qo.LOGGER.info("Grim Bypasses vanilla smoke {} {}: {}", new Object[]{phase, ticks, s.status()});
               break;
            default:
               qo.LOGGER.warn("Unknown Grim Bypasses smoke action {}", var0);
         }
      } else {
         qo.LOGGER.warn("Grim Bypasses smoke requires a development integrated vanilla world");
      }
   }

   private static void start(class_310 var0) {
      FAILURES.clear();
      totalTicks = 0;
      checks = 0;
      startedAt = System.nanoTime();
      running = true;
      allowUnattended = true;
      packetJump = false;
      packetInputsThisTick = 0;
      releasedPacketTicks = 0;
      savedAutoJump = (Boolean)var0.field_1690.method_42423().method_41753();

      for (v var2 : y.all()) {
         if (var2.toggleable()) {
            ENABLED.put(var2, var2.enabled());
            var2.setEnabled(false);
         }
      }

      for (v var8 : idlePeers()) {
         var8.setEnabled(true);
      }

      dev.uwuclient.b.k var7 = y.GRIM_BYPASSES;

      for (d var3 : var7.settings()) {
         SETTINGS.put(var3, var3.save().deepCopy());
      }

      expect(y.byId("grim_bypasses") == var7, "module registered under grim_bypasses");
      expect(var7.name().equals("Grim Bypasses"), "requested module name");

      for (d var11 : var7.settings()) {
         if (var11 instanceof dev.uwuclient.eb.k.v var4) {
            var4.set(!var4.defaultValue());
         } else if (var11 instanceof t var5) {
            var5.set(var5.min() + (var5.max() - var5.min()) * 0.65);
         }

         JsonElement var12 = var11.save().deepCopy();
         var11.reset();
         var11.load(var12);
         expect(var11.save().equals(var12), "setting JSON round trip: " + var11.id());
      }

      var7.settings().forEach(d::reset);
      var7.showStatus.set(false);
      var7.entityFlight.set(true);
      var7.elytraHop.set(false);
      var7.permittedFlight.set(true);
      var7.fastMine.set(false);
      var7.multiBreak.set(false);
      var7.noBreakDelay.set(false);
      var7.autoTool.set(false);
      var7.correctionPause.set(var7.correctionPause.min());
      var0.field_1690.field_1837 = false;
      var0.method_1507(null);
      var0.field_1729.method_1610();
      releaseKeys(var0);
      command(var0, "gamerule send_command_feedback false");
      command(var0, "gamerule spawn_mobs false");
      command(var0, "forceload add 0 0");
      command(var0, "gamemode survival");
      command(var0, "clear @s");
      command(var0, "fill -8 200 -8 8 213 50 minecraft:air");
      command(var0, "fill -8 199 -8 8 199 50 minecraft:smooth_quartz");
      command(var0, "tp @s 0.5 205 0.5 0 0");
      var7.setEnabled(true);
      change(j.o.DENIED);
      qo.LOGGER.info("Grim Bypasses integrated VANILLA smoke starts; this is not Grim-server validation");
   }

   public static void tick(class_310 var0) {
      if (!running) {
         if (exitWhenDone) {
            exitWhenDone = false;
            var0.method_1592();
         }
      } else if (++totalTicks > 4200 || System.nanoTime() - startedAt > 180000000000L) {
         expect(false, "smoke deadline reached at " + phase);
         finish(var0);
      } else if (var0.field_1724 != null && var0.field_1687 != null && var0.method_1576() != null) {
         if (var0.field_1729.method_1613()) {
            var0.field_1729.method_1610();
         }

         ticks++;

         try {
            switch (phase) {
               case DENIED:
                  denied(var0);
                  break;
               case FLIGHT_READY:
                  flightReady(var0);
                  break;
               case FLIGHT:
                  flight(var0);
                  break;
               case ENTITY_READY:
                  entityReady(var0);
                  break;
               case ENTITY_HOVER:
                  entityHover(var0);
                  break;
               case ENTITY_LOSS:
                  entityLoss(var0);
                  break;
               case ELYTRA_PREPARE:
                  elytraPrepare(var0);
                  break;
               case ELYTRA_READY:
                  elytraReady(var0);
                  break;
               case ELYTRA:
                  elytra(var0);
                  break;
               case MINING_READY:
                  miningReady(var0, true);
                  break;
               case MINING:
                  mining(var0, true);
                  break;
               case DISABLED_READY:
                  miningReady(var0, false);
                  break;
               case DISABLED:
                  mining(var0, false);
                  break;
               case AUTO_TOOL_READY:
                  autoToolReady(var0);
                  break;
               case AUTO_TOOL:
                  autoTool(var0);
                  break;
               case FAST_READY:
                  fastReady(var0);
                  break;
               case FAST:
                  fast(var0);
                  break;
               case CREATIVE_MINING_READY:
                  creativeMiningReady(var0);
                  break;
               case CREATIVE_MINING:
                  creativeMining(var0);
                  break;
               case CORRECTION_READY:
                  correctionReady(var0);
                  break;
               case CORRECTION_PRIME:
                  correctionPrime(var0);
                  break;
               case CORRECTION_MINING:
                  correctionMining(var0);
                  break;
               case CRYSTAL_IDLE_READY:
                  crystalIdleReady(var0);
                  break;
               case CRYSTAL_IDLE:
                  crystalIdle(var0);
            }
         } catch (RuntimeException var2) {
            qo.LOGGER.error("Grim Bypasses vanilla smoke failed in {}", phase, var2);
            expect(false, var2.toString());
            finish(var0);
         }
      } else {
         expect(false, "integrated world disappeared");
         finish(var0);
      }
   }

   private static void denied(class_310 var0) {
      if (ticks >= 45) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(
               !var0.field_1724.method_31549().field_7478 && !var0.field_1724.method_31549().field_7479 && !var1.mayfly && !var1.flying,
               "survival does not acquire flight permission"
            );
            expect(Math.abs(var1.y - 200.0) < 0.05, "no nearby supported entity: gravity reaches the server platform");
            y.GRIM_BYPASSES.setEnabled(false);
            y.GRIM_BYPASSES.entityFlight.set(false);
            y.GRIM_BYPASSES.flightHorizontalSpeed.set(24.0);
            configuredFlightSpeed = y.GRIM_BYPASSES.flightHorizontalSpeed.get();
            command(var0, "gamemode creative");
            command(var0, "tp @s 0.5 205 0.5 0 0");
            change(j.o.FLIGHT_READY);
         }
      }
   }

   private static void flightReady(class_310 var0) {
      if (!var0.field_1724.method_31549().field_7478) {
         if (ticks > 100) {
            expect(false, "creative permission fixture did not arrive");
            finish(var0);
         }
      } else if (!var0.field_1724.method_31549().field_7479) {
         var0.field_1724.method_31549().field_7479 = true;
         var0.field_1724.method_7355();
      } else if (ticks >= 30) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(var1.mayfly && var1.flying, "server granted and accepted ordinary creative flight");
            flightStart = var1;
            y.GRIM_BYPASSES.setEnabled(true);
            var0.field_1690.field_1894.method_23481(true);
            change(j.o.FLIGHT);
         }
      }
   }

   private static void flight(class_310 var0) {
      if (ticks == 20) {
         releaseKeys(var0);
      }

      if (ticks >= 25) {
         j.k var1 = result(var0);
         if (var1 != null) {
            verifyIdlePeers("permitted flight");
            double var2 = Math.hypot(var1.x - flightStart.x, var1.z - flightStart.z);
            expect(var2 >= configuredFlightSpeed * 0.7, "permission flight produces server movement at configured speed: " + var2 + " blocks");
            expect(var1.mayfly && var1.flying, "permitted flight retains the server's ability state");
            qo.LOGGER.info("Grim Bypasses vanilla flight: server moved {} blocks at requested {} blocks/second", var2, configuredFlightSpeed);
            y.GRIM_BYPASSES.setEnabled(false);
            y.GRIM_BYPASSES.permittedFlight.set(false);
            y.GRIM_BYPASSES.entityFlight.set(true);
            command(var0, "gamemode survival");
            command(var0, "tp @s 0.5 200 0.5 0 0");
            command(var0, "fill -2 194 -2 2 194 2 minecraft:smooth_quartz");
            command(var0, "kill @e[type=minecraft:oak_boat,tag=grim_smoke]");
            command(var0, "summon minecraft:oak_boat 1.7 200 0.5 {NoGravity:1b,Invulnerable:1b,Tags:[\"grim_smoke\"]}");
            change(j.o.ENTITY_READY);
         }
      }
   }

   private static void entityReady(class_310 var0) {
      if (ticks >= 30) {
         y.GRIM_BYPASSES.setEnabled(true);
         change(j.o.ENTITY_HOVER);
      }
   }

   private static void entityHover(class_310 var0) {
      if (ticks == 5) {
         expect(dev.uwuclient.b.o.status().equals("Entity flight: Boat"), "a real nearby boat activates the entity controller");
         command(var0, "fill -1 199 -1 1 199 1 minecraft:air");
      }

      if (ticks >= 25) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(var1.y >= 199.9, "entity flight keeps the server player above removed support");
            expect(!var1.mayfly && !var1.flying, "entity flight does not change server flight abilities");
            command(var0, "kill @e[type=minecraft:oak_boat,tag=grim_smoke]");
            change(j.o.ENTITY_LOSS);
         }
      }
   }

   private static void entityLoss(class_310 var0) {
      if (ticks >= 25) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(var1.y < 198.5, "removing the server boat restores ordinary falling");
            expect(!dev.uwuclient.b.o.status().equals("Entity flight: Boat"), "removed entity cannot remain an activation source");
            dev.uwuclient.b.k var2 = y.GRIM_BYPASSES;
            var2.setEnabled(false);
            var2.entityFlight.set(false);
            var2.elytraHop.set(true);
            command(var0, "fill -1 199 -1 1 199 1 minecraft:smooth_quartz");
            prepareHop(var0, 0);
         }
      }
   }

   private static void prepareHop(class_310 var0, int var1) {
      releaseKeys(var0);
      hopCase = var1;
      dev.uwuclient.b.k var2 = y.GRIM_BYPASSES;
      var2.setEnabled(false);
      var2.entityFlight.set(false);
      var2.permittedFlight.set(false);
      var2.elytraHop.set(true);
      var2.autoTool.set(false);
      var0.field_1690.method_42423().method_41748(var1 == 2);
      runway = new CompletableFuture<>();
      CompletableFuture var3 = runway;
      class_1132 var4 = var0.method_1576();
      var4.execute(
         () -> {
            try {
               class_3218 var3x = var4.method_30002();

               for (int var4x = -1; var4x <= 0; var4x++) {
                  for (int var5 = -1; var5 <= 18; var5++) {
                     var3x.method_8497(var4x, var5);
                  }
               }

               for (int var8 = -3; var8 <= 3; var8++) {
                  for (int var9 = -3; var9 <= 300; var9++) {
                     var3x.method_8652(new class_2338(var8, 199, var9), class_2246.field_9978.method_9564(), 3);

                     for (int var6 = 200; var6 <= 207; var6++) {
                        var3x.method_8652(
                           new class_2338(var8, var6, var9),
                           var6 == 200 && var1 == 2 && var9 >= 8 ? class_2246.field_9978.method_9564() : class_2246.field_10124.method_9564(),
                           3
                        );
                     }
                  }
               }

               var3.complete(null);
            } catch (Exception var7) {
               var3.completeExceptionally(var7);
            }
         }
      );
      serverGlideSamples = 0;
      serverAirSamples = 0;
      serverLandings = 0;
      hopAbilitiesValid = true;
      serverWasGrounded = true;
      hopLast = null;
      hopStart = null;
      change(j.o.ELYTRA_PREPARE);
   }

   private static void elytraPrepare(class_310 var0) {
      if (runway.isDone()) {
         runway.join();
         command(var0, hopCase == 3 ? "gamemode creative" : "gamemode survival");
         command(var0, "effect give @s minecraft:saturation 1 1 true");
         command(var0, "tp @s 0.5 200 0.5 0 0");
         command(var0, "item replace entity @s armor.chest with minecraft:elytra");
         qo.LOGGER.info("Grim Bypasses runway prepared for {}; beginning player setup", HOP_CASES.get(hopCase));
         change(j.o.ELYTRA_READY);
      }
   }

   private static void elytraReady(class_310 var0) {
      if (ticks >= 30) {
         j.k var1 = result(var0);
         if (var1 != null) {
            pending = null;
            if (var0.field_1724.method_24828() && var1.grounded) {
               expect(var1.grounded && var1.mayfly == (hopCase == 3) && !var1.flying, HOP_CASES.get(hopCase) + ": correct grounded ability state");
               hopLast = var1;
               hopStart = var1;
               packetGrounded = var1.grounded;
               packetY = var1.y;
               glideInputObserved = false;
               waitingGlideMovement = false;
               packetTickEnds = 0;
               duplicateInputs = 0;
               packetOrderErrors = 0;
               orderedGlideMoves = 0;
               observedGlideCommands = 0;
               observedTakeoffs = 0;
               packetInputsThisTick = 0;
               y.GRIM_BYPASSES.setEnabled(true);
               var0.field_1690.field_1894.method_23481(true);
               var0.field_1690.field_1903.method_23481(hopCase == 1 || hopCase == 3);
               qo.LOGGER.info("Grim Bypasses repeated hop starts: {} for {} ticks", HOP_CASES.get(hopCase), 320);
               change(j.o.ELYTRA);
            } else {
               if (ticks > 160) {
                  qo.LOGGER
                     .error(
                        "Grim Bypasses hop readiness failed: {}; client position={}, velocity={}, grounded={}, gliding={}, mayfly={}, flying={}; server={}",
                        new Object[]{
                           HOP_CASES.get(hopCase),
                           var0.field_1724.method_73189(),
                           var0.field_1724.method_18798(),
                           var0.field_1724.method_24828(),
                           var0.field_1724.method_6128(),
                           var0.field_1724.method_31549().field_7478,
                           var0.field_1724.method_31549().field_7479,
                           var1
                        }
                     );
                  expect(false, HOP_CASES.get(hopCase) + ": did not settle on the runway");
                  finish(var0);
               }
            }
         }
      }
   }

   private static void elytra(class_310 var0) {
      hopAbilitiesValid = hopAbilitiesValid & (!var0.field_1724.method_31549().field_7479 && var0.field_1724.method_31549().field_7478 == (hopCase == 3));
      j.k var1 = result(var0);
      if (var1 != null) {
         hopLast = var1;
         if (var1.grounded && !serverWasGrounded) {
            serverLandings++;
         }

         serverWasGrounded = var1.grounded;
         if (!var1.grounded) {
            serverAirSamples++;
         }

         if (var1.gliding) {
            serverGlideSamples++;
         }

         hopAbilitiesValid = hopAbilitiesValid & (!var1.flying && var1.mayfly == (hopCase == 3));
         pending = null;
      }

      if (ticks >= 320) {
         releaseKeys(var0);
         dev.uwuclient.b.o.p var2 = dev.uwuclient.b.o.hopSnapshot();
         double var3 = Math.hypot(hopLast.x - hopStart.x, hopLast.z - hopStart.z);
         String var5 = HOP_CASES.get(hopCase);
         expect(
            var2.groundJumps() >= 3L && var2.glideRequests() >= 3L && var2.observedGlides() >= 3L && var2.landings() >= 3L,
            var5 + ": repeated complete hop cycles, " + var2
         );
         expect(
            serverLandings >= 2 && serverAirSamples >= 6 && serverGlideSamples >= 6,
            var5 + ": repeated independent server landings/glide samples " + serverLandings + "/" + serverGlideSamples
         );
         expect(var3 >= 30.0, var5 + ": server advances along the runway: " + var3);
         expect(hopAbilitiesValid, var5 + ": no generated creative-flight toggle or permission change");
         expect(
            observedTakeoffs >= 3 && observedGlideCommands >= 3 && orderedGlideMoves == observedGlideCommands,
            var5
               + ": actual outbound takeoffs and complete glide command/input/movement sequences: "
               + observedTakeoffs
               + "/"
               + observedGlideCommands
               + "/"
               + orderedGlideMoves
         );
         expect(
            packetOrderErrors == 0 && duplicateInputs == 0 && packetTickEnds >= 300,
            var5
               + ": truthful jump bits, a full release tick, and no duplicate input packets: errors="
               + packetOrderErrors
               + ", duplicates="
               + duplicateInputs
               + ", ticks="
               + packetTickEnds
         );
         qo.LOGGER
            .info(
               "Grim Bypasses repeated hop {}: {}; server distance={}, landings={}, air samples={}, glide samples={}",
               new Object[]{var5, var2, var3, serverLandings, serverAirSamples, serverGlideSamples}
            );
         qo.LOGGER
            .info(
               "Grim Bypasses outbound hop {}: takeoffs={}, glide commands={}, ordered glide moves={}, errors={}, duplicate inputs={}, tick ends={}",
               new Object[]{var5, observedTakeoffs, observedGlideCommands, orderedGlideMoves, packetOrderErrors, duplicateInputs, packetTickEnds}
            );
         y.GRIM_BYPASSES.setEnabled(false);
         if (hopCase + 1 < HOP_CASES.size()) {
            prepareHop(var0, hopCase + 1);
         } else {
            var0.field_1690.method_42423().method_41748(savedAutoJump);
            command(var0, "item replace entity @s armor.chest with minecraft:air");
            prepareMining(var0, true);
            change(j.o.MINING_READY);
         }
      }
   }

   private static void prepareMining(class_310 var0, boolean var1) {
      releaseKeys(var0);
      dev.uwuclient.b.k var2 = y.GRIM_BYPASSES;
      var2.setEnabled(false);
      var2.entityFlight.set(false);
      var2.permittedFlight.set(false);
      var2.elytraHop.set(false);
      var2.fastMine.set(false);
      var2.noBreakDelay.set(false);
      var2.multiBreak.set(true);
      var2.blocksPerTick.set(4.0);
      var2.autoTool.set(var1);
      command(var0, "gamemode survival");
      command(var0, "tp @s 0.5 200 0.5 0 0");
      command(var0, "clear @s");
      command(var0, "item replace entity @s hotbar.0 with minecraft:stick");
      command(var0, "item replace entity @s hotbar.1 with minecraft:shears");
      command(var0, "fill 0 201 1 0 201 4 minecraft:oak_leaves[persistent=true]");
      command(var0, "setblock 0 201 5 minecraft:obsidian");
      var0.field_1724.method_31548().method_61496(var1 ? 0 : 1);
      qo.LOGGER.info("Grim Bypasses vanilla mining fixture: {}", var1 ? "module enabled" : "disabled control");
   }

   private static void miningReady(class_310 var0, boolean var1) {
      if (ticks >= 35) {
         boolean var2 = !var0.field_1724.method_31549().field_7478
            && var0.field_1724.method_24828()
            && Math.abs(var0.field_1724.method_23321() - 0.5) < 0.05
            && var0.field_1724.method_6047().method_31574(var1 ? class_1802.field_8600 : class_1802.field_8868)
            && var0.field_1687.method_8320(new class_2338(0, 201, 1)).method_27852(class_2246.field_10503);
         if (!var2) {
            if (ticks > 140) {
               expect(false, "mining fixture did not arrive");
               finish(var0);
            }
         } else {
            j.k var3 = result(var0);
            if (var3 != null) {
               expect(var3.leaves == 4 && var3.hardBlock, "server starts with four instant leaves and a hard stop");
               y.GRIM_BYPASSES.setEnabled(var1);
               disabledBreaks = dev.uwuclient.b.y.multiBreaks();
               pressAttack(var0);
               change(var1 ? j.o.MINING : j.o.DISABLED);
            }
         }
      }
   }

   private static void mining(class_310 var0, boolean var1) {
      if (ticks == 1) {
         var0.field_1690.field_1886.method_23481(false);
         var0.field_1761.method_2925();
      }

      if (ticks >= 10) {
         j.k var2 = result(var0);
         if (var2 != null) {
            int var3 = 4 - var2.leaves;
            expect(var2.hardBlock, "hard obsidian block remains present on the server");
            if (var1) {
               verifyIdlePeers("instant mining with a real click edge");
               expect(var3 >= 2, "one attack tick removes multiple server-confirmed instant blocks: " + var3);
               expect(dev.uwuclient.b.y.multiBreaks() > disabledBreaks, "production multi-break hook performed additional actions");
               expect(dev.uwuclient.b.y.toolSwitches() > 0L, "auto tool chose the shears from the hotbar");
               expect(var0.field_1724.method_31548().method_67532() == 0 && var2.selectedSlot == 0, "release restores the original slot on client and server");
               qo.LOGGER.info("Grim Bypasses vanilla mining: {} actual server blocks removed, {} extra module breaks", var3, dev.uwuclient.b.y.multiBreaks());
               prepareMining(var0, false);
               change(j.o.DISABLED_READY);
            } else {
               expect(var3 <= 1, "disabled module adds no extra instant breaks: " + var3);
               expect(dev.uwuclient.b.y.multiBreaks() == disabledBreaks, "disable releases additional mining actions");
               prepareAutoTool(var0);
            }
         }
      }
   }

   private static void prepareAutoTool(class_310 var0) {
      releaseKeys(var0);
      dev.uwuclient.b.k var1 = y.GRIM_BYPASSES;
      var1.setEnabled(false);
      var1.fastMine.set(false);
      var1.noBreakDelay.set(false);
      var1.multiBreak.set(false);
      var1.autoTool.set(true);
      command(var0, "fill 0 201 1 0 201 4 minecraft:air");
      command(var0, "setblock 0 201 1 minecraft:oak_leaves[persistent=true]");
      command(var0, "item replace entity @s hotbar.0 with minecraft:stick");
      command(var0, "item replace entity @s hotbar.1 with minecraft:shears");
      var0.field_1724.method_31548().method_61496(0);
      change(j.o.AUTO_TOOL_READY);
   }

   private static void autoToolReady(class_310 var0) {
      if (ticks >= 30) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(
               var1.leaves == 1 && var0.field_1724.method_6047().method_31574(class_1802.field_8600),
               "standalone Auto Tool starts with one server leaf and a held stick"
            );
            y.GRIM_BYPASSES.setEnabled(true);
            pressAttack(var0);
            change(j.o.AUTO_TOOL);
         }
      }
   }

   private static void autoTool(class_310 var0) {
      if (ticks == 1) {
         releaseKeys(var0);
      }

      if (ticks >= 10) {
         j.k var1 = result(var0);
         if (var1 != null) {
            verifyIdlePeers("standalone Auto Tool");
            expect(var1.leaves == 0, "Auto Tool alone breaks the server leaf on the first physical click");
            expect(dev.uwuclient.b.y.toolSwitches() > 0L, "Auto Tool executes with all speed/mining toggles off");
            expect(
               var1.selectedSlot == 0 && var0.field_1724.method_31548().method_67532() == 0,
               "standalone Auto Tool restores the original client/server selection"
            );
            expect(
               dev.uwuclient.b.y.multiBreaks() == 0L && dev.uwuclient.b.y.acceleratedFinishes() == 0L && dev.uwuclient.b.y.delayClears() == 0L,
               "standalone Auto Tool does not enable other mining controls"
            );
            prepareFast(var0);
         }
      }
   }

   private static void prepareFast(class_310 var0) {
      releaseKeys(var0);
      dev.uwuclient.b.k var1 = y.GRIM_BYPASSES;
      var1.setEnabled(false);
      var1.multiBreak.set(false);
      var1.autoTool.set(false);
      var1.fastMine.set(true);
      var1.finishProgress.reset();
      var1.noBreakDelay.set(true);
      command(var0, "fill 0 201 1 0 201 4 minecraft:air");
      command(var0, "fill 0 201 1 0 201 2 minecraft:stone");
      command(var0, "item replace entity @s hotbar.0 with minecraft:diamond_pickaxe");
      var0.field_1724.method_31548().method_61496(0);
      change(j.o.FAST_READY);
   }

   private static void fastReady(class_310 var0) {
      if (ticks >= 30) {
         expect(var0.field_1724.method_6047().method_31574(class_1802.field_8377), "fast mining fixture holds an ordinary diamond pickaxe");
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(var1.stones == 2, "server starts with two non-instant stone blocks");
            y.GRIM_BYPASSES.setEnabled(true);
            pressAttack(var0);
            change(j.o.FAST);
         }
      }
   }

   private static void fast(class_310 var0) {
      if (ticks == 23) {
         releaseKeys(var0);
      }

      if (ticks >= 35) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(dev.uwuclient.b.y.acceleratedFinishes() >= 2L, "Fast Mine requested early completion through the real game mode");
            expect(dev.uwuclient.b.y.delayClears() > 0L, "No Break Delay cleared a delay created by actual mining");
            expect(var1.stones == 0, "integrated vanilla server accepted both non-instant stone removals");
            expect(var1.hardBlock, "hard stop remains after early mining");
            verifyFocusGuard(var0);
            prepareCreativeMining(var0);
         }
      }
   }

   private static void prepareCreativeMining(class_310 var0) {
      releaseKeys(var0);
      dev.uwuclient.b.k var1 = y.GRIM_BYPASSES;
      var1.setEnabled(false);
      var1.fastMine.set(false);
      var1.multiBreak.set(true);
      var1.blocksPerTick.set(2.0);
      var1.noBreakDelay.set(true);
      command(var0, "gamemode creative");
      command(var0, "tp @s 0.5 200 0.5 0 0");
      command(var0, "fill 0 201 1 0 201 4 minecraft:oak_leaves[persistent=true]");
      change(j.o.CREATIVE_MINING_READY);
   }

   private static void creativeMiningReady(class_310 var0) {
      if (ticks >= 30) {
         expect(var0.field_1724.method_31549().field_7477, "creative mining fixture has creative abilities");
         y.GRIM_BYPASSES.setEnabled(true);
         pressAttack(var0);
         change(j.o.CREATIVE_MINING);
      }
   }

   private static void creativeMining(class_310 var0) {
      if (ticks == 1) {
         releaseKeys(var0);
      }

      if (ticks >= 10) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(var1.leaves <= 2 && dev.uwuclient.b.y.multiBreaks() > 0L, "creative real click removes multiple server blocks through the multibreak hook");
            expect(dev.uwuclient.b.y.delayClears() > 0L, "creative No Break Delay removes the real vanilla delay");
            expect(dev.uwuclient.b.y.multiBreaks() <= 2L, "creative extra actions respect the configured per-tick bound");
            prepareCorrection(var0);
         }
      }
   }

   private static void prepareCorrection(class_310 var0) {
      prepareMining(var0, true);
      dev.uwuclient.b.k var1 = y.GRIM_BYPASSES;
      var1.permittedFlight.set(true);
      var1.noBreakDelay.set(true);
      var1.correctionPause.set(40.0);
      change(j.o.CORRECTION_READY);
   }

   private static void correctionReady(class_310 var0) {
      if (ticks >= 35) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(
               var1.leaves == 4 && var1.grounded && !var1.mayfly && var0.field_1724.method_6047().method_31574(class_1802.field_8600),
               "correction fixture has server leaves and a grounded survival player"
            );
            y.GRIM_BYPASSES.setEnabled(true);
            change(j.o.CORRECTION_PRIME);
         }
      }
   }

   private static void correctionPrime(class_310 var0) {
      if (ticks >= 3) {
         correctionStart = s.diagnostics();
         qo.LOGGER
            .info(
               "Grim Bypasses correction fixture: vanilla delay={}, client grounded={}, position={}",
               new Object[]{((M1518)var0.field_1761).uwuclient$grimDestroyDelay(), var0.field_1724.method_24828(), var0.field_1724.method_73189()}
            );
         var0.field_1724.field_3944.method_64554(new class_10265(var0.field_1724.method_36454(), false, var0.field_1724.method_36455(), false));
         positionPacket(var0, class_243.field_1353, 900001);
         s.m var1 = s.diagnostics();
         expect(
            var1.ignoredCorrections() == correctionStart.ignoredCorrections() + 2L
               && var1.positionCorrections() == correctionStart.positionCorrections()
               && var1.rotationCorrections() == correctionStart.rotationCorrections()
               && var1.movementPauseTicks() == 0,
            "real no-op position and rotation handlers do not pause controls"
         );

         for (int var2 = 0; var2 < 4; var2++) {
            rotationPair(var0, 5.0F);
         }

         s.m var5 = s.diagnostics();
         expect(
            var5.rotationCorrections() == correctionStart.rotationCorrections() + 8L && var5.movementPauseTicks() == 0,
            "repeated real rotation packet handlers record turns without a cooldown"
         );
         positionPacket(var0, new class_243(0.05, 0.0, 0.0), 900002);
         s.m var3 = s.diagnostics();
         expect(
            var3.positionCorrections() == correctionStart.positionCorrections() + 1L && var3.movementPauseTicks() == 40,
            "an actual positional packet starts the configured movement cooldown"
         );
         class_10185 var4 = new class_10185(true, false, false, false, false, false, false);
         expect(
            s.input(var4) == var4 && s.diagnostics().movementBlock().contains("position correction"),
            "position cooldown returns ordinary movement input with an explicit explanation"
         );
         pressAttack(var0);
         change(j.o.CORRECTION_MINING);
      }
   }

   private static void correctionMining(class_310 var0) {
      if (ticks == 1) {
         releaseKeys(var0);
      }

      if (ticks >= 2 && ticks <= 6) {
         rotationPair(var0, 1.0F);
      }

      if (ticks >= 10) {
         j.k var1 = result(var0);
         if (var1 != null) {
            s.m var2 = s.diagnostics();
            expect(
               var1.leaves == 0 && var1.hardBlock && dev.uwuclient.b.y.multiBreaks() > 0L,
               "mining still removes actual server blocks during the movement cooldown and repeated server turns"
            );
            expect(
               dev.uwuclient.b.y.toolSwitches() > 0L && var1.selectedSlot == 0 && var0.field_1724.method_31548().method_67532() == 0,
               "mining ownership survives rotation packets and restores the tool"
            );
            expect(dev.uwuclient.b.y.delayClears() > 0L, "No Break Delay clears the previous creative delay during the movement cooldown");
            expect(
               var2.movementPauseTicks() > 0
                  && var2.movementPauseTicks() < 40
                  && var2.positionCorrections() == correctionStart.positionCorrections() + 1L
                  && var2.rotationCorrections() >= correctionStart.rotationCorrections() + 18L,
               "rotation packets neither prolong the movement pause nor reset correction telemetry"
            );
            expect(
               var2.generalBlock().isEmpty() && var2.miningBlock().isEmpty() && var2.movementBlock().contains("position correction"),
               "position correction blocks movement only"
            );
            qo.LOGGER
               .info(
                  "Grim Bypasses real packet regression: {}; server leaves remaining={}, extra breaks={}, tool switches={}, delay clears={}",
                  new Object[]{var2, var1.leaves, dev.uwuclient.b.y.multiBreaks(), dev.uwuclient.b.y.toolSwitches(), dev.uwuclient.b.y.delayClears()}
               );
            prepareCrystalIdle(var0);
         }
      }
   }

   private static void positionPacket(class_310 var0, class_243 var1, int var2) {
      var0.field_1724
         .field_3944
         .method_11157(
            new class_2708(
               var2,
               new class_10182(var1, class_243.field_1353, 0.0F, 0.0F),
               Set.of(
                  class_2709.field_12400,
                  class_2709.field_12398,
                  class_2709.field_12403,
                  class_2709.field_12397,
                  class_2709.field_12401,
                  class_2709.field_54090,
                  class_2709.field_54091,
                  class_2709.field_54092
               )
            )
         );
   }

   private static void rotationPair(class_310 var0, float var1) {
      var0.field_1724.field_3944.method_64554(new class_10265(var1, true, 0.0F, true));
      var0.field_1724.field_3944.method_64554(new class_10265(-var1, true, 0.0F, true));
   }

   private static void prepareCrystalIdle(class_310 var0) {
      releaseKeys(var0);
      y.GRIM_BYPASSES.setEnabled(false);

      for (v var2 : idlePeers()) {
         var2.setEnabled(false);
      }

      y.CRYSTAL_AURA.setEnabled(true);
      command(var0, "clear @s");
      command(var0, "gamemode creative");
      command(var0, "tp @s 0.5 205 0.5 0 0");
      dev.uwuclient.b.k var3 = y.GRIM_BYPASSES;
      var3.fastMine.set(false);
      var3.noBreakDelay.set(false);
      var3.multiBreak.set(false);
      var3.permittedFlight.set(true);
      change(j.o.CRYSTAL_IDLE_READY);
   }

   private static void crystalIdleReady(class_310 var0) {
      if (var0.field_1724.method_31549().field_7478) {
         if (!var0.field_1724.method_31549().field_7479) {
            var0.field_1724.method_31549().field_7479 = true;
            var0.field_1724.method_7355();
         } else if (ticks >= 30) {
            j.k var1 = result(var0);
            if (var1 != null) {
               expect(var1.mayfly && var1.flying && var1.y > 202.0, "idle Crystal Aura fixture is already flying above the ground");
               flightStart = var1;
               y.GRIM_BYPASSES.setEnabled(true);
               var0.field_1690.field_1894.method_23481(true);
               change(j.o.CRYSTAL_IDLE);
            }
         }
      }
   }

   private static void crystalIdle(class_310 var0) {
      if (ticks == 20) {
         releaseKeys(var0);
      }

      if (ticks >= 25) {
         j.k var1 = result(var0);
         if (var1 != null) {
            expect(y.CRYSTAL_AURA.enabled(), "idle Crystal Aura remains enabled");
            expect(!dev.uwuclient.of.t.controlling(), "Crystal Aura without a target does not own input");
            double var2 = Math.hypot(var1.x - flightStart.x, var1.z - flightStart.z);
            expect(var2 >= configuredFlightSpeed * 0.7, "idle Crystal Aura leaves real movement available to Grim: " + var2);
            qo.LOGGER.info("Grim Bypasses idle Crystal Aura flight: {} server blocks; {}", var2, s.status());
            finish(var0);
         }
      }
   }

   private static List<v> idlePeers() {
      return List.of(y.W_TAP, y.MACE_BOT, y.VELOCITY, y.SILENT_AURA, y.CRYSTAL_ASSIST);
   }

   private static void verifyIdlePeers(String var0) {
      expect(idlePeers().stream().allMatch(v::enabled), var0 + ": enabled idle peers remain enabled");
      String var1 = s.status();
      expect(!var1.contains("Paused for another") && !var1.contains("paused:"), var0 + ": idle peers do not block unrelated controls");
   }

   private static void pressAttack(class_310 var0) {
      var0.field_1690.field_1886.method_23481(true);
      M1384 var1 = (M1384)var0.field_1690.field_1886;
      var1.uwuclient$setClickCount(var1.uwuclient$clickCount() + 1);
   }

   private static void verifyFocusGuard(class_310 var0) {
      var0.field_1729.method_1610();
      allowUnattended = false;

      try {
         class_10185 var1 = new class_10185(true, false, false, false, true, false, true);
         expect(!unattended(), "ordinary focus branch is exercised without the unattended override");
         expect(s.input(var1) == var1 && s.status().contains("game focus"), "without focus, production input returns unchanged with a focus explanation");
      } finally {
         allowUnattended = true;
      }
   }

   private static j.k result(class_310 var0) {
      if (pending == null) {
         pending = new CompletableFuture<>();
         CompletableFuture var1 = pending;
         class_1132 var2 = var0.method_1576();
         UUID var3 = var0.field_1724.method_5667();
         var2.execute(
            () -> {
               try {
                  class_3222 var3x = var2.method_3760().method_14602(var3);
                  if (var3x == null) {
                     throw new IllegalStateException("Server player disappeared");
                  }

                  int var4 = 0;

                  for (int var5 = 1; var5 <= 4; var5++) {
                     if (var2.method_30002().method_8320(new class_2338(0, 201, var5)).method_27852(class_2246.field_10503)) {
                        var4++;
                     }
                  }

                  int var8 = 0;

                  for (int var6 = 1; var6 <= 2; var6++) {
                     if (var2.method_30002().method_8320(new class_2338(0, 201, var6)).method_27852(class_2246.field_10340)) {
                        var8++;
                     }
                  }

                  var1.complete(
                     new j.k(
                        var3x.method_23317(),
                        var3x.method_23318(),
                        var3x.method_23321(),
                        var3x.method_31549().field_7478,
                        var3x.method_31549().field_7479,
                        var4,
                        var2.method_30002().method_8320(new class_2338(0, 201, 5)).method_27852(class_2246.field_10540),
                        var3x.method_6128(),
                        var3x.method_31548().method_67532(),
                        var8,
                        var3x.method_24828()
                     )
                  );
               } catch (Exception var7) {
                  var1.completeExceptionally(var7);
               }
            }
         );
      }

      return pending.isDone() ? pending.join() : null;
   }

   private static void change(j.o var0) {
      phase = var0;
      ticks = 0;
      pending = null;
   }

   private static void expect(boolean var0, String var1) {
      checks++;
      if (!var0) {
         FAILURES.add(var1);
         qo.LOGGER.error("Grim Bypasses vanilla smoke assertion failed: {}", var1);
      }
   }

   private static void finish(class_310 var0) {
      releaseKeys(var0);
      if (var0.field_1724 != null && var0.method_1576() != null) {
         command(var0, "forceload remove 0 0");
      }

      var0.field_1690.method_42423().method_41748(savedAutoJump);
      y.GRIM_BYPASSES.setEnabled(false);
      s.reset();
      SETTINGS.forEach(d::load);
      ENABLED.forEach(v::setEnabled);
      SETTINGS.clear();
      ENABLED.clear();
      pending = null;
      running = false;
      allowUnattended = true;
      if (FAILURES.isEmpty()) {
         qo.LOGGER.info("GRIM BYPASSES CLIENT CHECK PASSED: {} assertions; integrated VANILLA only, no Grim server tested", checks);
      } else {
         qo.LOGGER.error("GRIM BYPASSES CLIENT CHECK FAILED: {}", FAILURES);
      }
   }

   private static void command(class_310 var0, String var1) {
      var0.field_1724.field_3944.method_45730(var1);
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
      ((M1384)var0.field_1690.field_1886).uwuclient$setClickCount(0);
      var0.field_1690.field_1904.method_23481(false);
      if (var0.field_1761 != null) {
         var0.field_1761.method_2925();
      }
   }

private record k(
      double x,
      double y,
      double z,
      boolean mayfly,
      boolean flying,
      int leaves,
      boolean hardBlock,
      boolean gliding,
      int selectedSlot,
      int stones,
      boolean grounded
   ) {
}

   private static enum o {
      DENIED,
      FLIGHT_READY,
      FLIGHT,
      ENTITY_READY,
      ENTITY_HOVER,
      ENTITY_LOSS,
      ELYTRA_PREPARE,
      ELYTRA_READY,
      ELYTRA,
      MINING_READY,
      MINING,
      DISABLED_READY,
      DISABLED,
      AUTO_TOOL_READY,
      AUTO_TOOL,
      FAST_READY,
      FAST,
      CREATIVE_MINING_READY,
      CREATIVE_MINING,
      CORRECTION_READY,
      CORRECTION_PRIME,
      CORRECTION_MINING,
      CRYSTAL_IDLE_READY,
      CRYSTAL_IDLE;

}
}
