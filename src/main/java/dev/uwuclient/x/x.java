package dev.uwuclient.x;

import dev.uwuclient.qo;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.class_1132;
import net.minecraft.class_1299;
import net.minecraft.class_1528;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2423;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3218;
import net.minecraft.class_3730;
import net.minecraft.class_5321;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2902.class_2903;

final class x {
   private static boolean ticking;
   private static boolean gliding;
   private static double glideX;
   private static double glideY;
   private static double glideZ;
   private static double glideSpeed;

   private x() {
   }

   static void run(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "mask":
            e.on = var1.length < 2 || var1[1].equals("on");
            e.entities = var0.contains(";entities");
            e.leakSounds = var0.contains(";sounds");
            log("mask " + (e.on ? "on" : "off") + (e.entities ? " +entities" : ""));
            break;
         case "portalframe":
            int var15 = Integer.parseInt(var1[1]);
            int var20 = Integer.parseInt(var1[2]);
            int var22 = Integer.parseInt(var1[3]);
            onServerLevel(
               var2,
               var3x -> {
                  for (int var4 = 0; var4 < 4; var4++) {
                     for (int var5x = 0; var5x < 5; var5x++) {
                        boolean var6x = var4 == 0 || var4 == 3 || var5x == 0 || var5x == 4;
                        class_2338 var7 = new class_2338(var15 + var4, var20 + var5x, var22);
                        var3x.method_8652(
                           var7,
                           var6x
                              ? class_2246.field_10540.method_9564()
                              : (class_2680)class_2246.field_10316.method_9564().method_11657(class_2423.field_11310, class_2351.field_11048),
                           2
                        );
                     }
                  }

                  log("portal built at " + var15 + " " + var20 + " " + var22 + " in " + var3x.method_27983().method_29177());
               }
            );
            break;
         case "wither":
            int var14 = Integer.parseInt(var1[1]);
            int var19 = Integer.parseInt(var1[2]);
            int var21 = Integer.parseInt(var1[3]);
            onServerLevel(var2, var3x -> {
               class_1528 var4 = (class_1528)class_1299.field_6119.method_5883(var3x, class_3730.field_16462);
               if (var4 != null) {
                  var4.method_5808(var14 + 0.5, var19, var21 + 0.5, 0.0F, 0.0F);
                  var4.method_6885();
                  var3x.method_8649(var4);
                  log("wither spawning at " + var14 + " " + var19 + " " + var21);
               }
            });
            break;
         case "glide":
            glideX = Double.parseDouble(var1[1]);
            glideY = Double.parseDouble(var1[2]);
            glideZ = Double.parseDouble(var1[3]);
            glideSpeed = var1.length > 4 ? Double.parseDouble(var1[4]) : 1.5;
            gliding = true;
            startTicking();
            log("gliding to " + var1[1] + " " + var1[2] + " " + var1[3]);
            break;
         case "probe":
            int var13 = Integer.parseInt(var1[1]);
            int var18 = Integer.parseInt(var1[2]);
            onServerLevel(
               var2,
               var2x -> log(
                  String.format(
                     Locale.ROOT,
                     "probe %d %d in %s: surface %d, floor %d",
                     var13,
                     var18,
                     var2x.method_27983().method_29177(),
                     var2x.method_8624(class_2903.field_13202, var13, var18),
                     var2x.method_8624(class_2903.field_13200, var13, var18)
                  )
               )
            );
            break;
         case "status":
            t var12 = w.survey();
            log(var12 == null ? "no survey" : var12.status());
            break;
         case "links":
            d var11 = w.links();
            StringBuilder var17 = new StringBuilder("portal links:");
            if (var11 != null) {
               for (d.y var8 : var11.all()) {
                  var17.append("\n  nether ")
                     .append(var8.x)
                     .append(' ')
                     .append(var8.y)
                     .append(' ')
                     .append(var8.z)
                     .append(" -> overworld ~")
                     .append(var8.overworldX())
                     .append(' ')
                     .append(var8.overworldZ());
               }
            }

            log(var17.toString());
            break;
         case "finds":
         case "report":
            t var10 = w.survey();
            String var16 = var10 == null ? "no survey" : describe(var10);
            log("finds:\n" + var16);
            if (var1[0].equals("report")) {
               try {
                  Files.writeString(Path.of("chunkfinder-" + (var1.length > 1 ? var1[1] : "report") + ".txt"), var16, StandardCharsets.UTF_8);
               } catch (IOException var9) {
                  qo.LOGGER.warn("chunk finder report: {}", var9.toString());
               }
            }
            break;
         case "forget":
            t var5 = w.survey();
            if (var5 != null) {
               var5.book.clear();
               var5.withers.clear();
            }

            d var6 = w.links();
            if (var6 != null) {
               var6.clear();
            }

            log("forgotten");
            break;
         case "settings":
            var2.method_1507(new dev.uwuclient.e7.i.h(var2.field_1755, w.module()));
            break;
         case "simdist":
            var2.field_1690.method_42510().method_41748(Integer.parseInt(var1[1]));
            break;
         case "spawnradius":
            t.spawnRadius = Integer.parseInt(var1[1]);
            break;
         case "viewdist":
            var2.field_1690.method_42503().method_41748(Integer.parseInt(var1[1]));
            break;
         default:
            log("unknown step " + var0);
      }
   }

   static String describe(t var0) {
      StringBuilder var1 = new StringBuilder(var0.status()).append('\n');

      for (g var3 : var0.finds()) {
         var1.append(
            String.format(
               Locale.ROOT,
               "#%d at %.0f %s %.0f conf %.2f tier %d signals %d title %s rects %d",
               var3.id,
               var3.x,
               var3.y == Integer.MIN_VALUE ? "?" : String.valueOf(var3.y),
               var3.z,
               var3.confidence(),
               w.tier(var3),
               var3.signals(),
               var3.title(w.tier(var3) == 2),
               var3.rects.length / 4
            )
         );

         for (g.d var7 : g.KINDS) {
            float var8 = var3.strength[var7.ordinal()];
            if (var8 > 0.01F) {
               var1.append(String.format(Locale.ROOT, "\n    %s %.2f %s", var7, var8, var3.detail[var7.ordinal()]));
            }
         }

         var1.append('\n');
      }

      return var1.toString();
   }

   private static void onServerLevel(class_310 var0, Consumer<class_3218> var1) {
      class_1132 var2 = var0.method_1576();
      if (var2 != null && var0.field_1687 != null) {
         class_5321 var3 = var0.field_1687.method_27983();
         var2.execute(() -> {
            class_3218 var3x = var2.method_3847(var3);
            if (var3x != null) {
               var1.accept(var3x);
            }
         });
      } else {
         log("no singleplayer server");
      }
   }

   private static void startTicking() {
      if (!ticking) {
         ticking = true;
         ClientTickEvents.END_CLIENT_TICK
            .register(
               (EndTick)var0 -> {
                  if (gliding && var0.field_1724 != null) {
                     double var1 = glideX - var0.field_1724.method_23317();
                     double var3 = glideY - var0.field_1724.method_23318();
                     double var5 = glideZ - var0.field_1724.method_23321();
                     double var7 = Math.sqrt(var1 * var1 + var3 * var3 + var5 * var5);
                     if (var7 <= glideSpeed) {
                        var0.field_1724.method_5814(glideX, glideY, glideZ);
                        gliding = false;
                        log("arrived at " + Math.round(glideX) + " " + Math.round(glideY) + " " + Math.round(glideZ));
                     } else {
                        var0.field_1724
                           .method_5814(
                              var0.field_1724.method_23317() + var1 / var7 * glideSpeed,
                              var0.field_1724.method_23318() + var3 / var7 * glideSpeed,
                              var0.field_1724.method_23321() + var5 / var7 * glideSpeed
                           );
                     }

                     var0.field_1724.method_18800(0.0, 0.0, 0.0);
                     var0.field_1724.method_31549().field_7479 = true;
                  }
               }
            );
      }
   }

   private static void log(String var0) {
      qo.LOGGER.info("[chunk finder dev] {}", var0);
   }
}
