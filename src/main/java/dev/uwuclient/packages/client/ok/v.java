package dev.uwuclient.packages.client.ok;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.qo;
import dev.uwuclient.ok.p;
import java.io.BufferedReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import java.util.Map.Entry;
import net.minecraft.class_1747;
import net.minecraft.class_2960;
import net.minecraft.class_7923;

final class v {
   private v() {
   }

   static v.q scan(Path var0, UUID var1) {
      p var2 = new p();
      int var3 = 0;
      if (!Files.isDirectory(var0)) {
         return new v.q(var2, 0);
      } else {
         try (DirectoryStream<Path> var4 = Files.newDirectoryStream(var0, var0x -> Files.isDirectory(var0x))) {
            for (Path var6 : var4) {
               Path var7 = var6.resolve("stats").resolve(var1 + ".json");
               if (Files.isRegularFile(var7) && read(var7, var2)) {
                  var3++;
               }
            }
         } catch (Exception var10) {
            qo.LOGGER.warn("Profile: could not look through {} for statistics", var0, var10);
         }

         return new v.q(var2, var3);
      }
   }

   private static boolean read(Path var0, p var1) {
      try {
         boolean var17;
         try (BufferedReader var2 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject().getAsJsonObject("stats");
            if (var3 == null) {
               return false;
            }

            p var4 = new p();
            JsonObject var5 = object(var3, "minecraft:custom");
            if (var5 != null) {
               var4.play = var4.play + get(var5, "play_time") / 20.0;
               var4.foot = var4.foot
                  + (
                        get(var5, "walk_one_cm")
                           + get(var5, "crouch_one_cm")
                           + get(var5, "walk_on_water_one_cm")
                           + get(var5, "walk_under_water_one_cm")
                           + get(var5, "climb_one_cm")
                     )
                     / 100.0;
               var4.sprint = var4.sprint + get(var5, "sprint_one_cm") / 100.0;
               var4.swim = var4.swim + get(var5, "swim_one_cm") / 100.0;
               var4.glide = var4.glide + get(var5, "aviate_one_cm") / 100.0;
               var4.ride = var4.ride
                  + (
                        get(var5, "boat_one_cm")
                           + get(var5, "horse_one_cm")
                           + get(var5, "minecart_one_cm")
                           + get(var5, "pig_one_cm")
                           + get(var5, "strider_one_cm")
                           + get(var5, "happy_ghast_one_cm")
                           + get(var5, "nautilus_one_cm")
                     )
                     / 100.0;
               var4.fly = var4.fly + get(var5, "fly_one_cm") / 100.0;
               var4.mobKills = var4.mobKills + (int)get(var5, "mob_kills");
               var4.kills = var4.kills + (int)get(var5, "player_kills");
               var4.deaths = var4.deaths + (int)get(var5, "deaths");
            }

            JsonObject var6 = object(var3, "minecraft:mined");
            if (var6 != null) {
               for (Entry var8 : var6.entrySet()) {
                  var4.broken = var4.broken + ((JsonElement)var8.getValue()).getAsInt();
               }
            }

            JsonObject var15 = object(var3, "minecraft:used");
            if (var15 != null) {
               for (Entry var9 : var15.entrySet()) {
                  class_2960 var10 = class_2960.method_12829((String)var9.getKey());
                  if (var10 != null && class_7923.field_41178.method_63535(var10) instanceof class_1747) {
                     var4.placed = var4.placed + ((JsonElement)var9.getValue()).getAsInt();
                  }
               }
            }

            var1.add(var4);
            var17 = true;
         }

         return var17;
      } catch (Exception var13) {
         qo.LOGGER.warn("Profile: skipping unreadable statistics {} ({})", var0, var13.getMessage());
         return false;
      }
   }

   private static JsonObject object(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonObject() ? var2.getAsJsonObject() : null;
   }

   private static double get(JsonObject var0, String var1) {
      JsonElement var2 = var0.get("minecraft:" + var1);
      return var2 != null && var2.isJsonPrimitive() ? Math.max(0.0, var2.getAsDouble()) : 0.0;
   }

record q(p totals, int worlds) {
}
}
