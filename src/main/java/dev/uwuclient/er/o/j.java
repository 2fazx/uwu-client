package dev.uwuclient.er.o;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map.Entry;

public final class j {
   private static final Object2IntOpenHashMap<String> CODEPOINTS = new Object2IntOpenHashMap();

   private j() {
   }

   static void load() {
      try (InputStreamReader var0 = new InputStreamReader(B0.m83("assets/uwuclient/fonts/lucide-codepoints.json"), StandardCharsets.UTF_8)) {
         JsonObject var1 = JsonParser.parseReader(var0).getAsJsonObject();

         for (Entry var3 : var1.entrySet()) {
            CODEPOINTS.put((String)var3.getKey(), ((JsonElement)var3.getValue()).getAsInt());
         }
      } catch (Exception var6) {
         qo.LOGGER.error("Failed to load icon codepoints", var6);
      }

      CODEPOINTS.defaultReturnValue(-1);
   }

   public static int codepoint(String var0) {
      return CODEPOINTS.getInt(var0);
   }

   public static boolean exists(String var0) {
      return CODEPOINTS.containsKey(var0);
   }
}
