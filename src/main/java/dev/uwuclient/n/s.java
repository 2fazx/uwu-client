package dev.uwuclient.n;

import dev.uwuclient.qo;
import java.util.Locale;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AfterDamage;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.class_1132;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

final class s {
   private static boolean registered;
   private static int target = -1;
   private static class_243 start;
   private static class_243 direction;
   private static double speed;
   private static double distance;
   private static double travelled;
   private static boolean back;
   private static boolean returning;
   private static int hits;
   private static int attacks;
   private static double farthest;
   private static double total;

   private s() {
   }

   static void run(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      class_1132 var3 = var2.method_1576();
      if (var3 == null) {
         qo.LOGGER.warn("Backtrack dev: singleplayer only");
      } else {
         register();
         String var4 = var1[0];
         switch (var4) {
            case "glide":
               int var6 = var1[1].equals("nearest") ? t.nearest(var2) : Integer.parseInt(var1[1]);
               double var7 = Double.parseDouble(var1[2]);
               double var9 = Double.parseDouble(var1[3]);
               boolean var11 = false;
               double var12 = 0.0;

               for (int var14 = 4; var14 < var1.length; var14++) {
                  if (var1[var14].equals("back")) {
                     var11 = true;
                  } else if (var1[var14].startsWith("turn=")) {
                     var12 = Double.parseDouble(var1[var14].substring(5));
                  }
               }

               boolean var17 = var11;
               double var15 = var12;
               var3.execute(() -> glide(var3, var6, var7, var9, var17, var15));
               break;
            case "stop":
               var3.execute(() -> target = -1);
               break;
            case "hits":
               if (var1.length > 1 && var1[1].equals("start")) {
                  var3.execute(() -> {
                     hits = 0;
                     attacks = 0;
                     farthest = 0.0;
                     total = 0.0;
                  });
               } else {
                  var3.execute(
                     () -> qo.LOGGER
                        .info(
                           String.format(
                              Locale.ROOT,
                              "BACKTRACK HITS %d of %d attacks taken, farthest %.2f average %.2f",
                              hits,
                              attacks,
                              farthest,
                              hits > 0 ? total / hits : 0.0
                           )
                        )
                  );
               }
         }
      }
   }

   private static void register() {
      if (!registered) {
         registered = true;
         ServerTickEvents.END_SERVER_TICK.register(s::tick);
         AttackEntityCallback.EVENT
            .register(
               (AttackEntityCallback)(var0, var1, var2, var3, var4) -> {
                  if (!var1.method_8608() && var0 instanceof class_3222 var5) {
                     attacks++;
                     qo.LOGGER
                        .info(
                           String.format(
                              Locale.ROOT,
                              "BACKTRACK ATTACK #%d taken on %s at %.2f blocks (eyes to hitbox)",
                              attacks,
                              var3.method_5477().getString(),
                              Math.sqrt(var3.method_5829().method_49271(var5.method_33571()))
                           )
                        );
                  }

                  return class_1269.field_5811;
               }
            );
         ServerLivingEntityEvents.AFTER_DAMAGE
            .register(
               (AfterDamage)(var0, var1, var2, var3, var4) -> {
                  if (var1.method_5529() instanceof class_3222 var5 && var1.method_5526() == var5) {
                     double var8 = Math.sqrt(var0.method_5829().method_49271(var5.method_33571()));
                     hits++;
                     total += var8;
                     farthest = Math.max(farthest, var8);
                     qo.LOGGER
                        .info(String.format(Locale.ROOT, "BACKTRACK HIT #%d on %s at %.2f blocks (eyes to hitbox)", hits, var0.method_5477().getString(), var8));
                  }
               }
            );
      }
   }

   private static void glide(MinecraftServer var0, int var1, double var2, double var4, boolean var6, double var7) {
      class_1297 var9 = var0.method_30002().method_8469(var1);
      class_3222 var10 = var0.method_3760().method_14571().isEmpty() ? null : (class_3222)var0.method_3760().method_14571().getFirst();
      if (var9 != null && var10 != null) {
         class_243 var11 = var9.method_73189().method_1020(var10.method_73189());
         var11 = new class_243(var11.field_1352, 0.0, var11.field_1350);
         if (var11.method_1027() < 1.0E-4) {
            var11 = new class_243(0.0, 0.0, 1.0);
         }

         var11 = var11.method_1024((float)Math.toRadians(-var7));
         target = var1;
         start = var9.method_73189();
         direction = var11.method_1029();
         speed = var2;
         distance = var4;
         travelled = 0.0;
         back = var6;
         returning = false;
      } else {
         qo.LOGGER.warn("Backtrack dev: no entity #{} to glide", var1);
      }
   }

   private static void tick(MinecraftServer var0) {
      if (target >= 0 && start != null && direction != null) {
         class_1297 var1 = var0.method_30002().method_8469(target);
         if (var1 == null) {
            target = -1;
         } else {
            double var2 = speed / 20.0;
            if (!returning) {
               travelled = Math.min(distance, travelled + var2);
               if (travelled >= distance && back) {
                  returning = true;
               }
            } else {
               travelled = Math.max(0.0, travelled - var2);
               if (travelled <= 0.0) {
                  target = -1;
               }
            }

            class_243 var4 = start.method_1019(direction.method_1021(travelled));
            var1.method_5814(var4.field_1352, var4.field_1351, var4.field_1350);
         }
      }
   }
}
