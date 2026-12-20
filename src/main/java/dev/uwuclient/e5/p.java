package dev.uwuclient.e5;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eq.l;
import dev.uwuclient.os.i;
import dev.uwuclient.qe.dd;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import net.fabricmc.loader.api.FabricLoader;

public final class p {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
   private static final int VERSION = 1;
   public static b lastCategory = b.RENDER;
   public static boolean menuKeyMoved;

   private p() {
   }

   private static Path file() {
      return FabricLoader.getInstance().getConfigDir().resolve("uwuclient/loader/client-v2.json");
   }

   public static void load() {
      Path var0 = file();

      try {
         JsonObject var1 = s.load(var0);
         if (var1.has("menu") && var1.getAsJsonObject("menu").has("keyMoved")) {
            menuKeyMoved = var1.getAsJsonObject("menu").get("keyMoved").getAsBoolean();
         }

         if (var1.has("menu") && var1.getAsJsonObject("menu").has("category")) {
            try {
               lastCategory = b.valueOf(var1.getAsJsonObject("menu").get("category").getAsString());
            } catch (IllegalArgumentException var13) {
            }
         }

         JsonObject var2 = var1.has("modules") ? var1.getAsJsonObject("modules") : new JsonObject();

         for (v var4 : y.all()) {
            if (var2.has(var4.id())) {
               JsonObject var5 = var2.getAsJsonObject(var4.id());
               boolean var6 = !var5.has("settings") && !var4.settings().isEmpty();
               if (var5.has("enabled") && (!var6 || var5.get("enabled").getAsBoolean())) {
                  var4.setEnabled(var5.get("enabled").getAsBoolean());
               }

               if (var5.has("key") && (!var6 || var5.get("key").getAsInt() != -1)) {
                  var4.setKey(var5.get("key").getAsInt());
               }

               if (var5.has("settings")) {
                  JsonObject var7 = var5.getAsJsonObject("settings");
                  if (var4.id().equals("target_strafe")) {
                     var7 = l.migrate(var7);
                  }

                  if (var4.id().equals("opsec_avengers")) {
                     var7 = dev.uwuclient.ot.h.migrate(var7);
                  }

                  if (var4.id().equals("auto_base_finder")) {
                     var7 = dd.migrate(var7);
                  }

                  for (d var9 : var4.settings()) {
                     JsonElement var10 = var7.get(var9.id());
                     if (var10 != null) {
                        try {
                           var9.load(var10);
                        } catch (RuntimeException var12) {
                           qo.LOGGER.warn("Ignoring stored value of {}.{}: {}", new Object[]{var4.id(), var9.id(), var10});
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception var14) {
         qo.LOGGER.error("Could not read {}, using defaults", var0, var14);
      }
   }

   public static void save() {
      JsonObject var0 = new JsonObject();
      var0.addProperty("version", 1);
      JsonObject var1 = new JsonObject();
      var1.addProperty("category", lastCategory.name());
      if (menuKeyMoved) {
         var1.addProperty("keyMoved", true);
      }

      var0.add("menu", var1);
      JsonObject var2 = new JsonObject();

      for (v var4 : y.all()) {
         JsonObject var5 = new JsonObject();
         if (var4.toggleable()) {
            var5.addProperty("enabled", var4.switchedOn());
            var5.addProperty("key", var4.key());
         }

         JsonObject var6 = new JsonObject();

         for (d var8 : var4.settings()) {
            var6.add(var8.id(), var8.save());
         }

         if (!var6.isEmpty()) {
            var5.add("settings", var6);
         }

         var2.add(var4.id(), var5);
      }

      var0.add("modules", var2);
      Path var13 = file();

      try {
         Files.createDirectories(var13.getParent());
         s.keepOtherEdition(var13, var2);
         Path var14 = var13.resolveSibling("client-v2.json.tmp");

         try (BufferedWriter var15 = Files.newBufferedWriter(var14, StandardCharsets.UTF_8)) {
            GSON.toJson(var0, var15);
         }

         try {
            Files.move(var14, var13, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (AtomicMoveNotSupportedException var10) {
            Files.move(var14, var13, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (JsonIOException | IOException var12) {
         qo.LOGGER.error("Could not save {}", var13, var12);
      }

      i.liveSaved();
   }
}
