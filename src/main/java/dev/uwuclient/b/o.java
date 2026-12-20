package dev.uwuclient.b;

import java.util.StringJoiner;
import net.minecraft.class_10185;
import net.minecraft.class_10255;
import net.minecraft.class_11187;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1606;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_746;
import net.minecraft.class_2848.class_2849;

public final class o {
   private static final double ENTITY_MARGIN = 0.25;
   private static final double TICKS_PER_SECOND = 20.0;
   private static class_746 inputPlayer;
   private static class_10185 controls = class_10185.field_54098;
   private static int inputTick = Integer.MIN_VALUE;
   private static o.g hopPhase = o.g.READY;
   private static boolean pendingGroundJump;
   private static boolean pendingGlide;
   private static boolean glideAttempted;
   private static boolean glideObserved;
   private static long groundJumps;
   private static long glideRequests;
   private static long observedGlides;
   private static long landings;
   private static String status = "";

   private o() {
   }

   public static class_10185 input(class_746 var0, class_10185 var1, o.y var2) {
      if (var0 != inputPlayer) {
         reset();
         inputPlayer = var0;
      }

      controls = var1;
      inputTick = var0.field_6012;
      pendingGroundJump = false;
      pendingGlide = false;
      if (permittedFlight(var0, var2)) {
         resetHop();
         status = "Permitted flight";
         return var1;
      } else {
         class_1297 var3 = var2.entityFlight() && entityFlightAllowed(var0) ? nearbyCollision(var0) : null;
         if (var3 != null) {
            resetHop();
            status = "Entity flight: " + entityName(var3);
            return withJumpAndSprint(var1, false, var1.comp_3165());
         } else if (var2.elytraHop()) {
            class_10185 var4 = elytraInput(var0, var1);
            if (hopPhase == o.g.READY && !var0.method_6128()) {
               status = waitingStatus(var0, var2, status);
            }

            return var4;
         } else {
            resetHop();
            status = waitingStatus(var0, var2, "");
            return var1;
         }
      }
   }

   public static void beforeTravel(class_746 var0, o.y var1) {
      if (var0 == inputPlayer && inputTick == var0.field_6012 && var0.method_5805() && !var0.method_5765()) {
         if (permittedFlight(var0, var1)) {
            if (!var0.method_5799() && !var0.method_5771() && !var0.method_6128()) {
               applyVelocity(var0, var1.flightHorizontalSpeed(), var1.flightVerticalSpeed());
               status = "Permitted flight";
            } else {
               status = "Permitted flight: normal fluid movement";
            }
         } else {
            if (var1.entityFlight() && entityFlightAllowed(var0)) {
               class_1297 var2 = nearbyCollision(var0);
               if (var2 != null) {
                  applyVelocity(var0, var1.entityHorizontalSpeed(), var1.entityVerticalSpeed());
                  status = "Entity flight: " + entityName(var2);
                  return;
               }

               if (!var1.elytraHop()) {
                  status = waitingStatus(var0, var1, "");
               }
            }

            if (var1.elytraHop() && hasGlider(var0) && hopEnvironmentAllowed(var0) && controls.comp_3159() && !controls.comp_3160() && !controls.comp_3164()) {
               if (pendingGroundJump) {
                  pendingGroundJump = false;
                  if (var0.method_24828() && !var0.method_6128() && var0.method_18798().field_1351 <= 0.0) {
                     var0.method_6043();
                     setLateJumpInput(var0, true);
                  }
               }

               if (pendingGlide) {
                  pendingGlide = false;
                  if (!var0.method_24828() && !glideAttempted) {
                     if (var0.method_6128()) {
                        glideAttempted = true;
                        observeGlide();
                     } else if (var0.method_71091().comp_3163()) {
                        setLateJumpInput(var0, false);
                        status = "Elytra hop: release";
                     } else {
                        glideAttempted = true;
                        if (var0.method_23668()) {
                           setLateJumpInput(var0, true);
                           var0.field_3944.method_52787(new class_2848(var0, class_2849.field_12982));
                           glideRequests++;
                           observeGlide();
                           status = "Elytra hop: start glide";
                        } else {
                           status = "Elytra hop: glide unavailable";
                        }
                     }
                  }
               }
            } else {
               resetHop();
            }
         }
      }
   }

   public static void reset() {
      inputPlayer = null;
      controls = class_10185.field_54098;
      inputTick = Integer.MIN_VALUE;
      resetHop();
      groundJumps = 0L;
      glideRequests = 0L;
      observedGlides = 0L;
      landings = 0L;
      status = "";
   }

   public static String status() {
      return status;
   }

   public static o.p hopSnapshot() {
      return new o.p(groundJumps, glideRequests, observedGlides, landings, hopPhase.name());
   }

   private static boolean permittedFlight(class_746 var0, o.y var1) {
      return var1.permittedFlight() && var0.method_31549().field_7478 && var0.method_31549().field_7479;
   }

   private static String waitingStatus(class_746 var0, o.y var1, String var2) {
      StringJoiner var3 = new StringJoiner(" · ");
      if (var1.entityFlight()) {
         if (var0.method_31549().field_7479) {
            var3.add("Entity flight: stop ordinary flight first");
         } else if (var0.method_5799() || var0.method_5771()) {
            var3.add("Entity flight: leave water or lava");
         } else if (!var0.method_6128() && !var0.method_6101()) {
            var3.add("Entity flight: move next to a boat, open shulker or happy ghast");
         } else {
            var3.add("Entity flight: stop gliding or climbing");
         }
      }

      if (var1.permittedFlight()) {
         var3.add(var0.method_31549().field_7478 ? "Permitted flight: double-jump to start flying" : "Permitted flight: server flight permission required");
      }

      if (!var2.isEmpty()) {
         var3.add(var2);
      }

      return var3.toString();
   }

   private static boolean entityFlightAllowed(class_746 var0) {
      return !var0.method_31549().field_7479 && !var0.method_7325() && !var0.method_5799() && !var0.method_5771() && !var0.method_6128() && !var0.method_6101();
   }

   private static class_1297 nearbyCollision(class_746 var0) {
      class_238 var1 = var0.method_5829().method_1014(0.25);

      for (class_1297 var3 : var0.method_73183().method_8335(var0, var1)) {
         if (!var3.method_31481()
            && var3.method_5805()
            && !var3.field_5960
            && var0.method_73183().method_8469(var3.method_5628()) == var3
            && var3.method_30948(var0)
            && (var3 instanceof class_10255 || var3 instanceof class_11187 || var3 instanceof class_1606 var4 && var4.method_7116(1.0F) > 0.0F)) {
            return var3;
         }
      }

      return null;
   }

   private static String entityName(class_1297 var0) {
      return var0 instanceof class_10255 ? "Boat" : (var0 instanceof class_1606 ? "Shulker" : "Happy ghast");
   }

   private static void applyVelocity(class_746 var0, double var1, double var3) {
      double var5 = impulse(controls.comp_3159(), controls.comp_3160());
      double var7 = impulse(controls.comp_3161(), controls.comp_3162());
      double var9 = Math.hypot(var5, var7);
      double var11 = perTick(var1);
      if (var9 > 0.0) {
         var5 = var5 / var9 * var11;
         var7 = var7 / var9 * var11;
      }

      double var13 = Math.toRadians(var0.method_36454());
      double var15 = impulse(controls.comp_3163(), controls.comp_3164()) * perTick(var3);
      var0.method_18800(var7 * Math.cos(var13) - var5 * Math.sin(var13), var15, var5 * Math.cos(var13) + var7 * Math.sin(var13));
      var0.method_5724(-airAcceleration(var0), new class_243(var0.field_6212, var0.field_6227, var0.field_6250));
   }

   private static float airAcceleration(class_746 var0) {
      if (var0.method_24828()) {
         float var1 = var0.method_73183().method_8320(var0.method_23314()).method_26204().method_9499();
         return var0.method_6029() * (0.21600002F / (var1 * var1 * var1));
      } else if (var0.method_31549().field_7479) {
         return var0.method_31549().method_7252() * (var0.method_5624() ? 2.0F : 1.0F);
      } else {
         return var0.method_5624() ? 0.025999999F : 0.02F;
      }
   }

   private static double perTick(double var0) {
      return Double.isFinite(var0) ? Math.max(0.0, Math.min(var0, 200.0)) / 20.0 : 0.0;
   }

   private static int impulse(boolean var0, boolean var1) {
      return (var0 ? 1 : 0) - (var1 ? 1 : 0);
   }

   private static class_10185 elytraInput(class_746 var0, class_10185 var1) {
      if (!hasGlider(var0)) {
         resetHop();
         status = "Elytra hop: equip a usable glider";
         return var1;
      } else if (!hopEnvironmentAllowed(var0)) {
         resetHop();
         status = var0.method_31549().field_7479
            ? "Elytra hop: stop ordinary flight first"
            : (!var0.method_5799() && !var0.method_5771() ? "Elytra hop: leave ladders or levitation" : "Elytra hop: leave water or lava");
         return var1;
      } else if (var1.comp_3159() && !var1.comp_3160() && !var1.comp_3164()) {
         if (var0.method_24828()) {
            if (hopPhase == o.g.AIRBORNE || hopPhase == o.g.GLIDING) {
               landings++;
            }

            glideAttempted = false;
            glideObserved = false;
            if (var0.method_6128()) {
               hopPhase = o.g.LANDING;
               status = "Elytra hop: waiting for glide to end";
            } else {
               hopPhase = o.g.JUMPING;
               pendingGroundJump = true;
               status = "Elytra hop: jumping";
            }
         } else {
            if (hopPhase == o.g.JUMPING) {
               groundJumps++;
               hopPhase = o.g.AIRBORNE;
            }

            if (var0.method_6128()) {
               observeGlide();
               status = "Elytra hop: gliding";
            } else if (hopPhase == o.g.AIRBORNE) {
               pendingGlide = !glideAttempted;
               status = pendingGlide ? "Elytra hop: start glide" : "Elytra hop: waiting for landing";
            } else {
               status = "Elytra hop: waiting for ground";
            }
         }

         return withJumpAndSprint(var1, false, true);
      } else {
         resetHop();
         status = "Elytra hop: hold forward";
         return var1;
      }
   }

   private static boolean hopEnvironmentAllowed(class_746 var0) {
      return !var0.method_31549().field_7479 && !var0.method_5799() && !var0.method_5771() && !var0.method_6101() && !var0.method_6059(class_1294.field_5902);
   }

   private static void observeGlide() {
      if (!glideObserved) {
         observedGlides++;
         glideObserved = true;
      }

      hopPhase = o.g.GLIDING;
   }

   private static void resetHop() {
      hopPhase = o.g.READY;
      pendingGroundJump = false;
      pendingGlide = false;
      glideAttempted = false;
      glideObserved = false;
   }

   private static boolean hasGlider(class_746 var0) {
      for (class_1304 var2 : class_1304.field_54086) {
         if (class_1309.method_63624(var0.method_6118(var2), var2)) {
            return true;
         }
      }

      return false;
   }

   private static class_10185 withJumpAndSprint(class_10185 var0, boolean var1, boolean var2) {
      return new class_10185(var0.comp_3159(), var0.comp_3160(), var0.comp_3161(), var0.comp_3162(), var1, var0.comp_3164(), var2);
   }

   private static void setLateJumpInput(class_746 var0, boolean var1) {
      class_10185 var2 = var0.field_3913.field_54155;
      var0.field_3913.field_54155 = withJumpAndSprint(var2, var1, var2.comp_3165());
   }

   private static enum g {
      READY,
      JUMPING,
      AIRBORNE,
      GLIDING,
      LANDING;
   }

   public record p(long groundJumps, long glideRequests, long observedGlides, long landings, String phase) {
   }

   public record y(
      boolean entityFlight,
      double entityHorizontalSpeed,
      double entityVerticalSpeed,
      boolean elytraHop,
      boolean permittedFlight,
      double flightHorizontalSpeed,
      double flightVerticalSpeed
   ) {
   }
}
