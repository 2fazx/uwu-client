package dev.uwuclient.x;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.qo;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.loader.api.FabricLoader;

final class d {
   static final int REACH = 128;
   private static final int SAME = 6;
   private static final int MAX = 2000;
   private final String server;
   private final List<d.y> portals = new ArrayList<>();
   boolean dirty;

   d(String var1) {
      this.server = var1;
   }

   String server() {
      return this.server;
   }

   List<d.y> all() {
      return this.portals;
   }

   d.y record(int var1, int var2, int var3, long var4) {
      for (d.y var7 : this.portals) {
         if (Math.abs(var7.x - var1) <= 6 && Math.abs(var7.y - var2) <= 6 && Math.abs(var7.z - var3) <= 6) {
            var7.last = var4;
            return null;
         }
      }

      if (this.portals.size() >= 2000) {
         this.portals.removeFirst();
      }

      d.y var8 = new d.y(var1, var2, var3, var4, var4);
      this.portals.add(var8);
      this.dirty = true;
      return var8;
   }

   static int[] region(int var0, int var1) {
      int var2 = var0 * 8;
      int var3 = var1 * 8;
      return new int[]{Math.floorDiv(var2 - 128, 16), Math.floorDiv(var3 - 128, 16), Math.floorDiv(var2 + 128, 16), Math.floorDiv(var3 + 128, 16)};
   }

   void clear() {
      this.portals.clear();
      this.dirty = true;
   }

   private Path file() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("chunkfinder").resolve(n.safe(this.server)).resolve("portals.json");
   }

   void save() {
      if (this.dirty && w.module().memory.is("Per server")) {
         this.dirty = false;
         JsonArray var1 = new JsonArray();

         for (d.y var3 : this.portals) {
            JsonArray var4 = new JsonArray();
            var4.add(var3.x);
            var4.add(var3.y);
            var4.add(var3.z);
            var4.add(var3.first);
            var4.add(var3.last);
            var1.add(var4);
         }

         JsonObject var6 = new JsonObject();
         var6.addProperty("version", 1);
         var6.add("nether_portals", var1);
         Path var7 = this.file();

         try {
            Files.createDirectories(var7.getParent());
            Path var8 = var7.resolveSibling("portals.json.tmp");
            Files.writeString(var8, var6.toString(), StandardCharsets.UTF_8);
            Files.move(var8, var7, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (IOException var5) {
            qo.LOGGER.warn("Chunk Finder could not save {}: {}", var7, var5.toString());
         }
      }
   }

   void load() {
      Path var1 = this.file();
      if (Files.isRegularFile(var1)) {
         try {
            JsonObject var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject();

            for (JsonElement var4 : var2.getAsJsonArray("nether_portals")) {
               JsonArray var5 = var4.getAsJsonArray();
               this.portals
                  .add(new d.y(var5.get(0).getAsInt(), var5.get(1).getAsInt(), var5.get(2).getAsInt(), var5.get(3).getAsLong(), var5.get(4).getAsLong()));
            }
         } catch (RuntimeException | IOException var6) {
            qo.LOGGER.warn("Chunk Finder could not read {}: {}", var1, var6.toString());
         }
      }
   }

   static final class y {
      final int x;
      final int y;
      final int z;
      long first;
      long last;

      y(int var1, int var2, int var3, long var4, long var6) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.first = var4;
         this.last = var6;
      }

      int overworldX() {
         return this.x * 8;
      }

      int overworldZ() {
         return this.z * 8;
      }
   }
}
