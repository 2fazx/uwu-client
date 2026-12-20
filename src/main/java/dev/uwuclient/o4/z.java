package dev.uwuclient.o4;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpClient.Redirect;
import java.net.http.HttpResponse.BodyHandlers;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.regex.Pattern;

public final class z {
   private static final String LOOKUP = "https://api.donutsmp.net/v1/lookup/";
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(Redirect.NEVER).build();
   private static final Pattern NAME = Pattern.compile("[A-Za-z0-9_]{3,16}");
   private static final Pattern KEY = Pattern.compile("[A-Za-z0-9_\\-.:]{16,128}");
   private static volatile Function<String, z.h> fake;

   private z() {
   }

   public static boolean looksLikeKey(String var0) {
      return var0 != null && KEY.matcher(var0.strip()).matches();
   }

   public static boolean lookable(String var0) {
      return NAME.matcher(var0).matches();
   }

   public static CompletableFuture<z.h> lookup(String var0, String var1) {
      if (lookable(var1) && looksLikeKey(var0)) {
         Function var2 = fake;
         if (var2 != null) {
            return CompletableFuture.supplyAsync(() -> (z.h)var2.apply(var1), CompletableFuture.delayedExecutor(150L, TimeUnit.MILLISECONDS));
         } else {
            HttpRequest var3 = HttpRequest.newBuilder(URI.create("https://api.donutsmp.net/v1/lookup/" + URLEncoder.encode(var1, StandardCharsets.UTF_8)))
               .timeout(Duration.ofSeconds(8L))
               .header("Accept", "application/json")
               .header("Authorization", "Bearer " + var0.strip())
               .GET()
               .build();
            return HTTP.sendAsync(var3, BodyHandlers.ofString(StandardCharsets.UTF_8))
               .handle((var1x, var2x) -> var2x != null ? new z.h(z.r.FAILED, var1, null, null) : read(var1x.statusCode(), var1x.body(), var1));
         }
      } else {
         return CompletableFuture.completedFuture(new z.h(z.r.FAILED, var1, null, null));
      }
   }

   public static z.h read(int var0, String var1, String var2) {
      JsonObject var3 = null;
      if (var1 != null && !var1.isBlank()) {
         try {
            JsonElement var4 = JsonParser.parseString(var1);
            var3 = var4.isJsonObject() ? var4.getAsJsonObject() : null;
         } catch (RuntimeException var9) {
         }
      }

      int var10 = var0;
      if (var0 == 200 && var3 != null && var3.has("status") && var3.get("status").isJsonPrimitive()) {
         try {
            var10 = var3.get("status").getAsInt();
         } catch (RuntimeException var8) {
         }
      }

      switch (var10) {
         case 200:
            JsonObject var5 = var3 != null && var3.has("result") && var3.get("result").isJsonObject() ? var3.getAsJsonObject("result") : null;
            if (var5 == null) {
               return new z.h(z.r.OFFLINE, var2, null, null);
            } else {
               String var6 = text(var5, "location");
               String var7 = text(var5, "username");
               return new z.h(var6 == null ? z.r.OFFLINE : z.r.FOUND, var7 != null ? var7 : var2, var6, text(var5, "rank"));
            }
         case 400:
         case 404:
         case 500:
            return new z.h(z.r.OFFLINE, var2, null, null);
         case 401:
         case 403:
            return new z.h(z.r.REFUSED, var2, null, null);
         case 429:
            return new z.h(z.r.LIMITED, var2, null, null);
         default:
            return new z.h(z.r.FAILED, var2, null, null);
      }
   }

   static void fake(Function<String, z.h> var0) {
      fake = var0;
   }

   static boolean faked() {
      return fake != null;
   }

   private static String text(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      if (var2 != null && var2.isJsonPrimitive()) {
         String var3 = var2.getAsString().strip();
         return var3.isEmpty() ? null : var3;
      } else {
         return null;
      }
   }

   public record h(z.r status, String name, String location, String rank) {
   }

   public static enum r {
      FOUND,
      OFFLINE,
      REFUSED,
      LIMITED,
      FAILED;
   }
}
