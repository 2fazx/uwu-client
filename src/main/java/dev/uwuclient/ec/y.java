package dev.uwuclient.ec;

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
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

final class y {
   private static final String API = "https://api.mojang.com/users/profiles/minecraft/";
   private static final HttpClient HTTP = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).followRedirects(Redirect.NORMAL).build();

   private y() {
   }

   static CompletableFuture<y.g> ask(String var0) {
      if (!var0.startsWith(".") && !var0.startsWith("*")) {
         HttpRequest var1 = HttpRequest.newBuilder(
               URI.create("https://api.mojang.com/users/profiles/minecraft/" + URLEncoder.encode(var0, StandardCharsets.UTF_8))
            )
            .timeout(Duration.ofSeconds(10L))
            .header("Accept", "application/json")
            .GET()
            .build();
         return HTTP.sendAsync(var1, BodyHandlers.ofString(StandardCharsets.UTF_8)).handle((var0x, var1x) -> {
            if (var1x != null) {
               return new y.g(s.x.FAILED, null, null);
            } else {
               int var2 = var0x.statusCode();
               if (var2 == 404 || var2 == 204) {
                  return new y.g(s.x.UNKNOWN, null, null);
               } else if (var2 != 200) {
                  return new y.g(s.x.FAILED, null, null);
               } else {
                  try {
                     JsonObject var3 = JsonParser.parseString(var0x.body()).getAsJsonObject();
                     UUID var4 = parse(var3.get("id").getAsString());
                     String var5 = var3.get("name").getAsString();
                     return var4 == null ? new y.g(s.x.FAILED, null, null) : new y.g(s.x.FOUND, var4, var5);
                  } catch (RuntimeException var6) {
                     return new y.g(s.x.FAILED, null, null);
                  }
               }
            }
         });
      } else {
         return CompletableFuture.completedFuture(new y.g(s.x.UNKNOWN, null, null));
      }
   }

   static UUID parse(String var0) {
      String var1 = var0.replace("-", "");
      if (var1.length() != 32) {
         return null;
      } else {
         try {
            return new UUID(Long.parseUnsignedLong(var1.substring(0, 16), 16), Long.parseUnsignedLong(var1.substring(16), 16));
         } catch (NumberFormatException var3) {
            return null;
         }
      }
   }

   record g(s.x lookup, UUID uuid, String name) {
   }
}
