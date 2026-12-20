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
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;

final class n {
   private static final int VERSION = 2;
   private static final long EXPIRY = 2592000000L;

   private n() {
   }

   private static Path file(t var0) {
      return FabricLoader.getInstance()
         .getGameDir()
         .resolve("uwuclient")
         .resolve("chunkfinder")
         .resolve(safe(var0.server))
         .resolve(safe(var0.dimension) + ".json");
   }

   static String safe(String var0) {
      String var1 = var0.replaceAll("[^A-Za-z0-9._-]", "_");
      return var1.isEmpty() ? "_" : (var1.length() > 80 ? var1.substring(0, 80) : var1);
   }

   static void save(t var0) {
      if (w.module().memory.is("Per server")) {
         JsonObject var1 = new JsonObject();
         var1.addProperty("version", 2);
         JsonArray var2 = new JsonArray();

         for (g var4 : var0.book.all()) {
            float[] var5 = (float[])var4.strength.clone();
            var5[g.d.PORTAL.ordinal()] = 0.0F;
            boolean var6 = false;

            for (float var10 : var5) {
               var6 |= var10 > 0.05F;
            }

            if (var6) {
               JsonObject var22 = new JsonObject();
               var22.addProperty("x", Math.round(var4.x * 10.0) / 10.0);
               var22.addProperty("z", Math.round(var4.z * 10.0) / 10.0);
               if (var4.y != Integer.MIN_VALUE) {
                  var22.addProperty("y", var4.y);
               }

               JsonObject var23 = new JsonObject();

               for (g.d var12 : g.KINDS) {
                  float var13 = var5[var12.ordinal()];
                  if (var13 > 0.05F) {
                     JsonObject var14 = new JsonObject();
                     var14.addProperty("s", Math.round(var13 * 1000.0F) / 1000.0);
                     if (var4.detail[var12.ordinal()] != null) {
                        var14.addProperty("d", var4.detail[var12.ordinal()]);
                     }

                     var23.add(var12.name().toLowerCase(Locale.ROOT), var14);
                  }
               }

               var22.add("kinds", var23);
               var22.addProperty("first", var4.first);
               var22.addProperty("last", var4.last);
               var22.addProperty("announced", var4.announced);
               var2.add(var22);
            }
         }

         var1.add("finds", var2);
         JsonArray var16 = new JsonArray();

         for (f.w var19 : var0.withers.bearings()) {
            JsonArray var21 = new JsonArray();
            var21.add(round(var19.ox()));
            var21.add(round(var19.oy()));
            var21.add(round(var19.oz()));
            var21.add(var19.dx());
            var21.add(var19.dy());
            var21.add(var19.dz());
            var21.add(var19.time());
            var21.add(var19.flat());
            var21.add(round(var19.height()));
            var16.add(var21);
         }

         var1.add("wither_bearings", var16);
         Path var18 = file(var0);

         try {
            Files.createDirectories(var18.getParent());
            Path var20 = var18.resolveSibling(var18.getFileName() + ".tmp");
            Files.writeString(var20, var1.toString(), StandardCharsets.UTF_8);
            Files.move(var20, var18, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (IOException var15) {
            qo.LOGGER.warn("Chunk Finder could not save {}: {}", var18, var15.toString());
         }
      }
   }

   private static double round(double var0) {
      return Math.round(var0 * 100.0) / 100.0;
   }

   static void load(t var0) {
      Path var1 = file(var0);
      if (Files.isRegularFile(var1)) {
         try {
            JsonObject var2 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8)).getAsJsonObject();
            if (!var2.has("version") || var2.get("version").getAsInt() != 2) {
               return;
            }

            long var3 = System.currentTimeMillis();

            for (JsonElement var6 : var2.getAsJsonArray("finds")) {
               JsonObject var7 = var6.getAsJsonObject();
               if (var3 - var7.get("last").getAsLong() <= 2592000000L) {
                  float[] var8 = new float[g.KINDS.length];
                  String[] var9 = new String[g.KINDS.length];
                  JsonObject var10 = var7.getAsJsonObject("kinds");

                  for (g.d var14 : g.KINDS) {
                     JsonObject var15 = var10.getAsJsonObject(var14.name().toLowerCase(Locale.ROOT));
                     if (var15 != null) {
                        var8[var14.ordinal()] = var15.get("s").getAsFloat();
                        var9[var14.ordinal()] = var15.has("d") ? var15.get("d").getAsString() : null;
                     }
                  }

                  var0.book
                     .restore(
                        var7.get("x").getAsDouble(),
                        var7.get("z").getAsDouble(),
                        var7.has("y") ? var7.get("y").getAsInt() : Integer.MIN_VALUE,
                        var8,
                        var9,
                        new int[0],
                        var7.get("first").getAsLong(),
                        var7.get("last").getAsLong(),
                        var7.get("announced").getAsInt()
                     );
               }
            }

            if (var2.has("wither_bearings")) {
               for (JsonElement var18 : var2.getAsJsonArray("wither_bearings")) {
                  JsonArray var19 = var18.getAsJsonArray();
                  long var20 = var19.get(6).getAsLong();
                  if (var3 - var20 < 10800000L) {
                     var0.withers
                        .restore(
                           new f.w(
                              var19.get(0).getAsDouble(),
                              var19.get(1).getAsDouble(),
                              var19.get(2).getAsDouble(),
                              var19.get(3).getAsDouble(),
                              var19.get(4).getAsDouble(),
                              var19.get(5).getAsDouble(),
                              var19.size() > 7 && var19.get(7).getAsBoolean(),
                              var19.size() > 8 ? var19.get(8).getAsDouble() : 0.0,
                              var20
                           )
                        );
                  }
               }
            }

            w.log("loaded " + var0.book.all().size() + " finds and " + var0.withers.bearings().size() + " wither bearings from " + var1);
         } catch (RuntimeException | IOException var16) {
            qo.LOGGER.warn("Chunk Finder could not read {}: {}", var1, var16.toString());
         }
      }
   }
}
