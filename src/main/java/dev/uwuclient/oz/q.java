package dev.uwuclient.oz;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import dev.uwuclient.qo;
import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_7920;
import net.minecraft.class_8685;
import net.minecraft.class_12079.class_10726;

public final class q {
   private static List<q.w> groups;
   private static final Map<String, h> BY_ID = new HashMap<>();
   private static final List<h> ALL = new ArrayList<>();

   private q() {
   }

   public static List<q.w> groups() {
      if (groups == null) {
         groups = read();
      }

      return groups;
   }

   public static List<h> all() {
      groups();
      return ALL;
   }

   public static h byId(String var0) {
      groups();
      return var0 == null ? null : BY_ID.get(var0);
   }

   public static void reload() {
      groups = null;
   }

   private static List<q.w> read() {
      ArrayList<q.w> var0 = new ArrayList<>();
      BY_ID.clear();
      ALL.clear();

      try {
         ArrayList var15;
         try (Reader var1 = open()) {
            if (var1 != null) {
               JsonObject var2 = JsonParser.parseReader(var1).getAsJsonObject();
               HashMap var3 = new HashMap();

               for (JsonElement var5 : var2.getAsJsonArray("groups")) {
                  JsonObject var6 = var5.getAsJsonObject();
                  q.w var7 = new q.w(
                     var6.get("id").getAsString(), var6.get("name").getAsString(), var6.has("icon") ? var6.get("icon").getAsString() : "music-2"
                  );
                  var3.put(var7.id, var7);
                  var0.add(var7);
               }

               for (JsonElement var17 : var2.getAsJsonArray("emotes")) {
                  JsonObject var18 = var17.getAsJsonObject();
                  String var19 = var18.get("id").getAsString();
                  q.w var8 = (q.w)var3.get(var18.get("group").getAsString());
                  if (var8 != null && !BY_ID.containsKey(var19)) {
                     h var9 = new h(
                        var19,
                        var18.get("name").getAsString(),
                        var8.id,
                        var18.get("seconds").getAsFloat(),
                        var18.has("bpm") ? var18.get("bpm").getAsFloat() : 0.0F,
                        !var18.has("loop") || var18.get("loop").getAsBoolean(),
                        var18.has("prop") ? var18.get("prop").getAsString() : "",
                        var18.has("still") ? var18.get("still").getAsFloat() : 0.0F,
                        var18.has("far") ? var18.get("far").getAsFloat() : 1.0F,
                        var18.has("duet") && var18.get("duet").getAsBoolean(),
                        spotify(var18),
                        partnerSkin(var18),
                        var18.has("partnerOffset") ? var18.get("partnerOffset").getAsFloat() : 0.98F,
                        var18.has("walkable") && var18.get("walkable").getAsBoolean(),
                        var18.get("song") instanceof JsonPrimitive var10 && var10.isString() ? var10.getAsString() : null,
                        var18.has("songSeconds") ? var18.get("songSeconds").getAsFloat() : 0.0F,
                        var18.has("songPhase") ? var18.get("songPhase").getAsFloat() : 0.0F
                     );
                     var8.emotes.add(var9);
                     BY_ID.put(var19, var9);
                     ALL.add(var9);
                  }
               }

               var0.removeIf(var0x -> var0x.emotes.isEmpty());
               return var0;
            }

            qo.LOGGER.warn("Emotes: the library is missing");
            var15 = var0;
         }

         return var15;
      } catch (Exception var14) {
         qo.LOGGER.warn("Emotes: the library could not be read", var14);
         return var0;
      }
   }

   private static class_8685 partnerSkin(JsonObject var0) {
      if (var0.get("partnerSkin") instanceof JsonPrimitive var1 && var1.isString()) {
         class_2960 var3 = class_2960.method_43902("uwuclient", "textures/emotes/" + var1.getAsString() + ".png");
         if (var3 != null && class_310.method_1551().method_1478().method_14486(var3).isPresent()) {
            return new class_8685(new class_10726(var3, var3), null, null, class_7920.field_41122, false);
         }
      }

      return null;
   }

   private static h.w spotify(JsonObject var0) {
      if (var0.get("spotify") instanceof JsonObject var1) {
         return var1.get("title") instanceof JsonPrimitive var6
               && var1.get("artist") instanceof JsonPrimitive var3
               && var1.get("id") instanceof JsonPrimitive var4
               && var4.getAsString().matches("[A-Za-z0-9]{22}")
            ? new h.w(var6.getAsString(), var3.getAsString(), var4.getAsString())
            : null;
      } else {
         return null;
      }
   }

   private static Reader open() throws IOException {
      String var0 = System.getProperty("uwuclient.emotes");
      if (var0 != null) {
         Path var1 = Path.of(var0, "index.json");
         if (Files.exists(var1)) {
            return Files.newBufferedReader(var1, StandardCharsets.UTF_8);
         }
      }

      Optional var2 = class_310.method_1551().method_1478().method_14486(qo.id("emotes/index.json"));
      return var2.isEmpty() ? null : ((class_3298)var2.get()).method_43039();
   }

   public static final class w {
      public final String id;
      public final String name;
      public final String icon;
      public final List<h> emotes = new ArrayList<>();

      w(String var1, String var2, String var3) {
         this.id = var1;
         this.name = var2;
         this.icon = var3;
      }
   }
}
