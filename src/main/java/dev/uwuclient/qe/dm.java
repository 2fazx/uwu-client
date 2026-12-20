package dev.uwuclient.qe;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.loader.api.FabricLoader;

final class dm {
   private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder log");
      var1.setDaemon(true);
      return var1;
   });
   private static final double SAME = 40.0;
   private static final List<dm.m> bases = new ArrayList<>();
   private static boolean read;

   private dm() {
   }

   private static Path file() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("basefinder").resolve("bases.jsonl");
   }

   static List<dm.m> whole() {
      return all().stream().filter(var0 -> !var0.raided).toList();
   }

   static synchronized List<dm.m> all() {
      if (!read) {
         read = true;

         try {
            if (Files.exists(file())) {
               for (String var1 : Files.readAllLines(file(), StandardCharsets.UTF_8)) {
                  if (!var1.isBlank()) {
                     read(var1);
                  }
               }
            }
         } catch (IOException var2) {
            d0.warn("Auto Base Finder could not read its bases", var2);
         }
      }

      return List.copyOf(bases);
   }

   private static void read(String var0) {
      try {
         JsonObject var1 = JsonParser.parseString(var0).getAsJsonObject();
         dm.m var2 = new dm.m(
            var1.get("time").getAsLong(),
            var1.get("x").getAsInt(),
            var1.get("y").getAsInt(),
            var1.get("z").getAsInt(),
            var1.get("score").getAsDouble(),
            var1.get("words").getAsString(),
            var1.has("area") ? var1.get("area").getAsString() : "",
            var1.has("donut") && var1.get("donut").getAsBoolean(),
            var1.has("raided") && var1.get("raided").getAsBoolean(),
            var1.has("goods") ? var1.get("goods").getAsInt() : 0
         );
         bases.removeIf(var1x -> var1x.time == var2.time && var1x.x == var2.x && var1x.z == var2.z);
         bases.add(var2);
      } catch (RuntimeException var3) {
         d0.warn("Auto Base Finder skipped a line of its bases that it cannot read");
      }
   }

   static boolean known(z.l var0, boolean var1) {
      for (dm.m var3 : all()) {
         if (var3.donut == var1
            && (Math.hypot(var3.x - var0.x(), var3.z - var0.z()) < 40.0 || var0.around(var3.x, var3.y, var3.z))
            && (!var3.raided || !var0.grew(var3.score, var3.goods))) {
            return true;
         }
      }

      return false;
   }

   static boolean known(double var0, double var2, boolean var4) {
      for (dm.m var6 : all()) {
         if (var6.donut == var4 && Math.hypot(var6.x - var0, var6.z - var2) < 40.0) {
            return true;
         }
      }

      return false;
   }

   static synchronized dm.m more(dm.m var0, z.l var1) {
      dm.m var2 = new dm.m(var0.time, var0.x, var0.y, var0.z, var1.score(), var1.words(), var0.area, var0.donut, var0.raided, var1.goods());
      all();
      bases.remove(var0);
      add(var2);
      return var2;
   }

   static synchronized void add(dm.m var0) {
      all();
      bases.add(var0);
      JsonObject var1 = new JsonObject();
      var1.addProperty("time", var0.time);
      var1.addProperty("when", Instant.ofEpochMilli(var0.time).toString());
      var1.addProperty("x", var0.x);
      var1.addProperty("y", var0.y);
      var1.addProperty("z", var0.z);
      var1.addProperty("score", Math.round(var0.score * 10.0) / 10.0);
      var1.addProperty("words", var0.words);
      var1.addProperty("area", var0.area);
      var1.addProperty("donut", var0.donut);
      if (var0.raided) {
         var1.addProperty("raided", true);
         var1.addProperty("goods", var0.goods);
      }

      String var2 = var1 + "\n";
      WRITER.execute(() -> {
         try {
            Files.createDirectories(file().getParent());
            Files.writeString(file(), var2, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (IOException var2x) {
            d0.warn("Auto Base Finder could not write down a base", var2x);
         }
      });
   }

   record m(long time, int x, int y, int z, double score, String words, String area, boolean donut, boolean raided, int goods) {
   }
}
