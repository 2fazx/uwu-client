package dev.uwuclient.os;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.uwuclient.loader.api.winter.B0;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_310;

final class g {
   private static final Pattern CODE = Pattern.compile("^\\s*(\\d{5})\\s*$");
   private static final Map<String, g.p> MADE = new HashMap<>();

   private g() {
   }

   static String code(String var0) {
      if (var0 == null) {
         return null;
      } else {
         Matcher var1 = CODE.matcher(var0);
         return var1.matches() ? var1.group(1) : null;
      }
   }

   static g.p known(y var0) {
      g.p var1 = MADE.get(var0.id);
      return var1 != null && var1.edited() == var0.edited && var1.expiresAt() > System.currentTimeMillis() + 60000L ? var1 : null;
   }

   static void create(y var0, BiConsumer<g.p, String> var1) {
      long var2 = var0.edited;
      JsonObject var4 = i.body(var0);
      var4.remove("v");
      JsonArray var5 = new JsonArray();

      for (String var7 : j.of(var0.modules)) {
         var5.add(var7);
      }

      var4.add("tags", var5);
      if (!var4.has("settings")) {
         var4.add("settings", new JsonObject());
      }

      m.call("POST", "/api/share", var4, r.token()).whenComplete((var4x, var5x) -> main(() -> {
         if (var5x != null) {
            var1.accept(null, problem(var5x));
         } else {
            try {
               g.p var6 = new g.p(var4x.get("code").getAsString(), var4x.get("expiresAt").getAsLong(), var2);
               MADE.put(var0.id, var6);
               var1.accept(var6, null);
            } catch (RuntimeException var7x) {
               var1.accept(null, "error");
            }
         }
      }));
   }

   static void fetch(String var0, BiConsumer<y, String> var1) {
      m.call("GET", "/api/share/" + var0, null, null).whenComplete((var1x, var2) -> main(() -> {
         if (var2 != null) {
            var1.accept(null, problem(var2));
         } else {
            y var3 = var1x.get("config") instanceof JsonObject var4 ? i.decode(var4.toString(), y.h.PASTED, B0.m50("Shared config")) : null;
            var1.accept(var3, var3 == null ? "error" : null);
         }
      }));
   }

   private static String problem(Throwable var0) {
      return m.unreachable(var0) ? "offline" : Objects.requireNonNullElse(m.refusal(var0), "error");
   }

   private static void main(Runnable var0) {
      class_310.method_1551().execute(var0);
   }

   record p(String code, long expiresAt, long edited) {
   }
}
