package dev.uwuclient.e8;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

final class e {
   private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
   private final Path file;
   private final Map<String, e.i> worlds = new LinkedHashMap<>();

   e(Path var1) {
      this.file = var1;
   }

   void load() throws IOException {
      if (Files.exists(this.file)) {
         try {
            JsonObject var1 = JsonParser.parseString(Files.readString(this.file, StandardCharsets.UTF_8)).getAsJsonObject();
            if (var1.get("version").getAsInt() != 1) {
               throw new IOException("Unsupported mask store version");
            } else {
               LinkedHashMap var2 = new LinkedHashMap();

               for (Entry var4 : var1.getAsJsonObject("worlds").entrySet()) {
                  if (((String)var4.getKey()).matches("[0-9a-f]{64}")) {
                     e.i var5 = (e.i)GSON.fromJson((JsonElement)var4.getValue(), e.i.class);
                     if (var5 != null && var5.valid()) {
                        if (var5.drop != null) {
                           var5.drop.snapshot();
                        }

                        var2.put((String)var4.getKey(), var5);
                     }
                  }
               }

               this.worlds.clear();
               this.worlds.putAll(var2);
            }
         } catch (RuntimeException var6) {
            throw new IOException("Invalid mask store", var6);
         }
      }
   }

   e.i world(String var1) {
      return this.worlds.computeIfAbsent(var1, var0 -> new e.i());
   }

   void save() throws IOException {
      JsonObject var1 = new JsonObject();
      var1.addProperty("version", 1);
      var1.add("worlds", GSON.toJsonTree(this.worlds));
      Files.createDirectories(this.file.getParent());
      Path var2 = this.file.resolveSibling(this.file.getFileName() + ".tmp");
      Files.writeString(var2, GSON.toJson(var1), StandardCharsets.UTF_8);

      try {
         Files.move(var2, this.file, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (AtomicMoveNotSupportedException var4) {
         Files.move(var2, this.file, StandardCopyOption.REPLACE_EXISTING);
      }
   }

   static final class i {
      String dimension = "minecraft:overworld";
      n drop;

      boolean valid() {
         return this.dimension != null && this.dimension.matches("[a-z0-9_.-]+:[a-z0-9/._-]+") && (this.drop == null || this.drop.valid());
      }
   }
}
