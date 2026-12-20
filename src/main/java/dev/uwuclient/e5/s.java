package dev.uwuclient.e5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.e;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.eb.k.m;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.v;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Map;
import java.util.Map.Entry;

final class s {
   private static final int LIMIT = 8388608;
   private static final Map<String, Double> OLD_DEFAULTS = Map.of(
      "knives.interval", 12.0, "mace_bot.range", 48.0, "uhc_bot.search_range", 24.0, "wings.size", 0.9
   );

   private s() {
   }

   private static JsonObject object(JsonElement var0) {
      return var0 != null && var0.isJsonObject() ? var0.getAsJsonObject() : new JsonObject();
   }

   private static JsonObject read(Path var0, int var1, boolean var2) throws IOException {
      if (Files.notExists(var0, LinkOption.NOFOLLOW_LINKS)) {
         return new JsonObject();
      } else {
         try {
            if (!Files.isRegularFile(var0, LinkOption.NOFOLLOW_LINKS)) {
               throw new IOException("Unexpected preference file");
            } else {
               JsonObject var6;
               try (InputStream var3 = Files.newInputStream(var0)) {
                  byte[] var4 = var3.readNBytes(var1 + 1);
                  if (var4.length > var1) {
                     throw new IOException("Preferences too large");
                  }

                  JsonElement var5 = JsonParser.parseString(new String(var4, StandardCharsets.UTF_8));
                  if (!var5.isJsonObject()) {
                     throw new IOException("Invalid preference object");
                  }

                  var6 = var5.getAsJsonObject();
               }

               return var6;
            }
         } catch (RuntimeException | IOException var9) {
            if (var2) {
               throw new IOException("Cannot read saved loader preferences", var9);
            } else {
               return new JsonObject();
            }
         }
      }
   }

   private static void state(JsonObject var0, JsonObject var1) {
      if (var1.get("enabled") instanceof JsonPrimitive var2 && var2.isBoolean()) {
         var0.add("enabled", var2);
      }

      if (var1.get("key") instanceof JsonPrimitive var5 && var5.isNumber()) {
         try {
            int var7 = var5.getAsBigDecimal().intValueExact();
            if (var7 == -1 || var7 >= 32 && var7 <= 348) {
               var0.addProperty("key", var7);
            }
         } catch (NumberFormatException | ArithmeticException var4) {
         }
      }
   }

   private static JsonElement convert(d<?> var0, JsonElement var1) {
      if (var1 != null && !var1.isJsonNull()) {
         try {
            if (!(var0 instanceof m) && !(var0 instanceof dev.uwuclient.eb.k.h) && !(var0 instanceof e)) {
               if (!var1.isJsonPrimitive()) {
                  return null;
               } else {
                  String var6 = var1.getAsString();
                  if (var0 instanceof v) {
                     return !var6.equals("true") && !var6.equals("false") ? null : new JsonPrimitive(Boolean.parseBoolean(var6));
                  } else if (var0 instanceof k) {
                     int var7 = new BigDecimal(var6).intValueExact();
                     return var7 >= -1 && var7 <= 65535 ? new JsonPrimitive(var7) : null;
                  } else if (var0 instanceof t) {
                     double var3 = Double.parseDouble(var6);
                     return Double.isFinite(var3) ? new JsonPrimitive(var3) : null;
                  } else {
                     return var1.getAsJsonPrimitive().isString() ? var1 : null;
                  }
               }
            } else {
               if (var1.isJsonPrimitive() && var1.getAsJsonPrimitive().isString()) {
                  String var2 = var1.getAsString();
                  if (var0 instanceof e && !var2.stripLeading().startsWith("[")) {
                     return var1;
                  }

                  var1 = JsonParser.parseString(var2);
               }

               if (!(var0 instanceof m)) {
                  return var1.isJsonArray() ? var1 : null;
               } else {
                  return var1.isJsonObject() && var1.getAsJsonObject().get("ids") instanceof JsonArray ? var1 : null;
               }
            }
         } catch (RuntimeException var5) {
            return null;
         }
      } else {
         return null;
      }
   }

   private static void rename(JsonObject var0, String var1) {
      if (var1.equals("watermark") && !var0.has("look") && var0.get("style") instanceof JsonPrimitive var2) {
         if (var2.getAsString().equals("Mark only")) {
            var0.addProperty("look", "Logo");
         }

         if (var2.getAsString().equals("Mark & name")) {
            var0.addProperty("look", "Logo & name");
         }
      }

      if (var1.equals("knives")) {
         if (!var0.has("knife") && var0.get("model") instanceof JsonPrimitive var7) {
            if (var7.getAsString().equals("Butterfly")) {
               var0.addProperty("knife", "Butterfly Knife");
            }

            if (var7.getAsString().equals("Karambit")) {
               var0.addProperty("knife", "Karambit");
            }
         }

         for (String var5 : new String[]{"karambit", "butterfly"}) {
            String var6 = "camo_" + var5;
            if (!var0.has(var6) && var0.has(var5 + "_camo")) {
               var0.add(var6, var0.get(var5 + "_camo"));
            }
         }
      }
   }

   static JsonObject load(Path var0) throws IOException {
      Path var1 = var0.getParent();
      JsonObject var2 = read(var0, 8388608, true);
      JsonObject var3 = object(var2.get("modules"));
      JsonObject var4 = read(var1.getParent().resolve("uwuclient.json"), 8388608, false);
      JsonObject var5 = object(var4.get("modules"));
      if (!var2.has("menu") && var4.get("menu") instanceof JsonObject var6) {
         JsonObject var21 = new JsonObject();
         if (var6.get("category") instanceof JsonPrimitive var8 && var8.isString()) {
            var21.add("category", var8);
         }

         if (var6.get("keyMoved") instanceof JsonPrimitive var23 && var23.isBoolean()) {
            var21.add("keyMoved", var23);
         }

         var2.add("menu", var21);
      }

      for (dev.uwuclient.eb.v var22 : y.all()) {
         String var24 = var22.id();
         if (!(var3.get(var24) instanceof JsonObject)) {
            if (!var24.matches("[a-z][a-z0-9_-]{0,63}")) {
               throw new IOException("Invalid module ID");
            }

            JsonObject var26 = object(var5.get(var24));
            JsonObject var10 = read(var1.resolve("state").resolve(var24 + ".json"), 4096, false);
            JsonObject var11 = read(var1.resolve("settings").resolve(var24 + ".json"), 524288, false);
            JsonObject var12 = new JsonObject();
            state(var12, var26);
            if (!var26.has("settings") && !var22.settings().isEmpty()) {
               if (var12.has("enabled") && !var12.get("enabled").getAsBoolean()) {
                  var12.remove("enabled");
               }

               if (var12.has("key") && var12.get("key").getAsInt() == -1) {
                  var12.remove("key");
               }
            }

            state(var12, var10);
            JsonObject var13 = object(var26.get("settings"));
            if (var24.equals("hud")) {
               JsonObject var14 = read(var1.resolve("hud-groups.json"), 65536, false);

               for (Entry var16 : var14.entrySet()) {
                  if (((String)var16.getKey()).matches("group[1-8]_.*")) {
                     var11.add((String)var16.getKey(), (JsonElement)var16.getValue());
                  }
               }
            }

            rename(var13, var24);
            rename(var11, var24);
            JsonObject var27 = new JsonObject();

            for (d var30 : var22.settings()) {
               String var17 = var30.id();
               JsonElement var18 = convert(var30, var11.get(var17));
               Double var19 = OLD_DEFAULTS.get(var24 + "." + var17);
               if (var18 == null || var19 == null || var18.getAsDouble() != var19) {
                  if (var18 == null) {
                     var18 = convert(var30, var13.get(var17));
                  }

                  if (var18 != null) {
                     var27.add(var17, var18);
                  }
               }
            }

            if (var24.equals("target_strafe") || var24.equals("opsec_avengers")) {
               for (Entry var31 : var13.entrySet()) {
                  if (var22.setting((String)var31.getKey()) == null) {
                     var27.add((String)var31.getKey(), (JsonElement)var31.getValue());
                  }
               }
            }

            if (!var27.isEmpty() || !var12.isEmpty()) {
               var12.add("settings", var27);
               var3.add(var24, var12);
            }
         }
      }

      var2.add("modules", var3);
      return var2;
   }

   static void keepOtherEdition(Path var0, JsonObject var1) throws IOException {
      JsonObject var2 = object(read(var0, 8388608, true).get("modules"));

      for (Entry var4 : var2.entrySet()) {
         if (!var1.has((String)var4.getKey())) {
            var1.add((String)var4.getKey(), (JsonElement)var4.getValue());
         }
      }
   }
}
