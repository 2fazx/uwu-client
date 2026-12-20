package dev.uwuclient.o6;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.qo;
import dev.uwuclient.er.m.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1011;
import net.minecraft.class_156;
import net.minecraft.class_310;

final class j {
   static final int PHOTO_W = 300;
   static final int PHOTO_H = 384;
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   static final List<j.c> LOOKS = new ArrayList<>();
   private static boolean loaded;

   private j() {
   }

   private static Path dir() {
      return FabricLoader.getInstance().getConfigDir().resolve("uwuclient").resolve("looks");
   }

   static void load() {
      if (!loaded) {
         loaded = true;
         Path var0 = dir().resolve("looks.json");
         if (Files.isRegularFile(var0)) {
            try {
               JsonObject var1 = JsonParser.parseString(Files.readString(var0, StandardCharsets.UTF_8)).getAsJsonObject();

               for (JsonElement var3 : var1.getAsJsonArray("looks")) {
                  JsonObject var4 = var3.getAsJsonObject();
                  j.c var5 = new j.c(var4.get("id").getAsString(), var4.get("name").getAsString());
                  JsonObject var6 = var4.getAsJsonObject("items");

                  for (Entry var8 : var6.entrySet()) {
                     JsonObject var9 = ((JsonElement)var8.getValue()).getAsJsonObject();
                     var5.on.put((String)var8.getKey(), var9.get("on").getAsBoolean());
                     var5.settings.put((String)var8.getKey(), var9.getAsJsonObject("settings"));
                  }

                  LOOKS.add(var5);
                  loadPhoto(var5);
               }
            } catch (RuntimeException | IOException var10) {
               qo.LOGGER.warn("Could not read your looks: {}", var10.toString());
            }
         }
      }
   }

   private static void loadPhoto(j.c var0) {
      Path var1 = dir().resolve(var0.id + ".png");
      class_156.method_27958().execute(() -> {
         class_1011 var2 = null;
         if (Files.isRegularFile(var1)) {
            try (InputStream var3 = Files.newInputStream(var1)) {
               var2 = class_1011.method_4309(var3);
            } catch (RuntimeException | IOException var8) {
               qo.LOGGER.warn("Could not read the photo of your look {}: {}", var0.name, var8.toString());
            }
         }

         class_1011 var9 = var2;
         class_310.method_1551().execute(() -> {
            if (var9 == null) {
               var0.photoMissing = true;
            } else if (LOOKS.contains(var0)) {
               var0.photo = t.of("look photo", var9);
            } else {
               var9.close();
            }
         });
      });
   }

   static void store() {
      JsonArray var0 = new JsonArray();

      for (j.c var2 : LOOKS) {
         JsonObject var3 = new JsonObject();
         var3.addProperty("id", var2.id);
         var3.addProperty("name", var2.name);
         JsonObject var4 = new JsonObject();

         for (Entry var6 : var2.on.entrySet()) {
            JsonObject var7 = new JsonObject();
            var7.addProperty("on", (Boolean)var6.getValue());
            JsonObject var8 = var2.settings.get(var6.getKey());
            var7.add("settings", var8 == null ? new JsonObject() : var8.deepCopy());
            var4.add((String)var6.getKey(), var7);
         }

         var3.add("items", var4);
         var0.add(var3);
      }

      JsonObject var9 = new JsonObject();
      var9.add("looks", var0);
      String var10 = GSON.toJson(var9);
      class_156.method_27958().execute(() -> {
         try {
            Path var1 = dir();
            Files.createDirectories(var1);
            Path var2x = var1.resolve("looks.json.part");
            Files.writeString(var2x, var10, StandardCharsets.UTF_8);
            Files.move(var2x, var1.resolve("looks.json"), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (IOException var3x) {
            qo.LOGGER.warn("Could not keep your looks: {}", var3x.toString());
         }
      });
   }

   static j.c capture(String var0) {
      j.c var1 = new j.c(Long.toString(System.currentTimeMillis(), 36) + Integer.toString(ThreadLocalRandom.current().nextInt(1296), 36), var0);

      for (d.p var3 : d.items()) {
         var1.on.put(var3.key, var3.on());
         var1.settings.put(var3.key, var3.save());
      }

      return var1;
   }

   static void photo(j.c var0, class_1011 var1) {
      if (var0.photo != null) {
         var0.photo.close();
      }

      var0.photoMissing = false;
      class_1011 var2 = new class_1011(var1.method_4307(), var1.method_4323(), false);
      var2.method_4317(var1);
      var0.photo = t.of("look photo", var1);
      class_156.method_27958().execute(() -> {
         try {
            class_1011 var2x = var2;

            try {
               Files.createDirectories(dir());
               var2.method_4314(dir().resolve(var0.id + ".png"));
            } catch (Throwable var6) {
               if (var2 != null) {
                  try {
                     var2x.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }
         } catch (IOException var7) {
            qo.LOGGER.warn("Could not keep the photo of your look {}: {}", var0.name, var7.toString());
         }
      });
   }

   static int remove(j.c var0) {
      int var1 = LOOKS.indexOf(var0);
      LOOKS.remove(var0);
      store();
      return var1;
   }

   static void restore(j.c var0, int var1) {
      LOOKS.add(Math.clamp((long)var1, 0, LOOKS.size()), var0);
      store();
   }

   static void forget(j.c var0) {
      if (var0.photo != null) {
         var0.photo.close();
         var0.photo = null;
      }

      Path var1 = dir().resolve(var0.id + ".png");
      class_156.method_27958().execute(() -> {
         try {
            Files.deleteIfExists(var1);
         } catch (IOException var2) {
         }
      });
   }

   static boolean wearing(j.c var0) {
      for (d.p var2 : d.items()) {
         Boolean var3 = var0.on.get(var2.key);
         if (var3 != null) {
            if (var2.on() != var3) {
               return false;
            }

            if (var3) {
               JsonObject var4 = var0.settings.get(var2.key);
               JsonElement var5 = var4 == null ? null : var4.get(var2.design.id());
               if (var5 != null && !var5.equals(var2.design.save())) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   static String freshName() {
      int var0 = LOOKS.size() + 1;

      while (true) {
         String var1 = "Look " + var0;
         if (byName(var1) == null) {
            return var1;
         }

         var0++;
      }
   }

   static j.c byName(String var0) {
      for (j.c var2 : LOOKS) {
         if (var2.name.equalsIgnoreCase(var0.trim())) {
            return var2;
         }
      }

      return null;
   }

   static List<d.p> worn(j.c var0) {
      ArrayList var1 = new ArrayList();

      for (d.p var3 : d.items()) {
         if (Boolean.TRUE.equals(var0.on.get(var3.key))) {
            var1.add(var3);
         }
      }

      return var1;
   }

   static String describe(j.c var0) {
      List<d.p> var1 = worn(var0);
      if (var1.isEmpty()) {
         return "Nothing on";
      } else {
         StringBuilder var2 = new StringBuilder();

         for (d.p var4 : var1) {
            if (!var2.isEmpty()) {
               var2.append(" · ");
            }

            JsonObject var5 = var0.settings.get(var4.key);
            JsonElement var6 = var5 == null ? null : var5.get(var4.design.id());
            var2.append(B0.m50(var6 != null && var6.isJsonPrimitive() ? var6.getAsString() : var4.name));
         }

         return var2.toString();
      }
   }

   static final class c {
      final String id;
      String name;
      final Map<String, Boolean> on = new LinkedHashMap<>();
      final Map<String, JsonObject> settings = new LinkedHashMap<>();
      t photo;
      boolean photoMissing;
      final z hover = z.smooth(0.0F);
      final z chosen = z.smooth(0.0F);
      final z tools = z.smooth(0.0F);
      final z arrive = new z(1.0F, 260.0F, 22.0F);
      final float[] rect = new float[4];
      final float[] rename = new float[4];
      final float[] delete = new float[4];

      c(String var1, String var2) {
         this.id = var1;
         this.name = var2;
      }
   }
}
