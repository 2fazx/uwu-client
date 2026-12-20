package dev.uwuclient.qe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_310;

final class dc {
   private static final int[] AGAIN = new int[]{10, 45, 180};
   private static boolean told;

   private dc() {
   }

   static void started(dd var0) {
      if (ready(var0)) {
         String var1;
         try {
            var1 = dev.uwuclient.ec.i.secret();
         } catch (IOException var3) {
            return;
         }

         CompletableFuture.supplyAsync(dev.uwuclient.ov.v::machine)
            .thenCompose(var1x -> dev.uwuclient.os.m.call("POST", "/api/client/finds/start", var1x, var1))
            .whenComplete((var1x, var2) -> {
               if (var2 == null) {
                  if (var1x.has("first") && var1x.get("first").getAsBoolean()) {
                     class_310.method_1551()
                        .execute(() -> dev.uwuclient.o.d.push(var0.name(), "Finds come in your own channel in Discord", "send", true, 8.0F));
                  }
               } else if (!dev.uwuclient.os.m.unreachable(var2)) {
                  class_310.method_1551().execute(() -> say(String.valueOf(dev.uwuclient.os.m.refusal(var2))));
               }
            });
      }
   }

   static void base(dd var0, f var1) {
      if (ready(var0)) {
         JsonObject var2 = body("base", var1.id);
         dm.m var3 = var1.base;
         var2.addProperty("x", var3.x());
         var2.addProperty("y", var3.y());
         var2.addProperty("z", var3.z());
         var2.addProperty("hide", !var0.where.get());
         var2.addProperty("what", z.shown(var3.words()));
         var2.addProperty("area", var3.area());
         var2.addProperty("home", var1.home.id);
         if (var1.place != null) {
            var2.addProperty("place", var1.place);
         }

         if (var1.verdict != dy.x.WHOLE) {
            var2.addProperty("raided", var1.verdict == dy.x.RAIDED ? "yes" : "unsure");
         }

         var2.addProperty("goes", !var0.found.is("Stop there"));
         var2.addProperty("number", var1.number);
         JsonArray var4 = new JsonArray();

         for (byte[] var6 : var1.pictures) {
            var4.add(Base64.getEncoder().encodeToString(var6));
         }

         var2.add("photos", var4);
         send(var2, 0);
      }
   }

   static void stopped(dd var0, String var1, int var2, int var3) {
      if (ready(var0) && var0.postStops.get()) {
         JsonObject var4 = body("stop", UUID.randomUUID().toString().replace("-", ""));
         var4.addProperty("why", B0.m50(var1));
         var4.addProperty("places", var2);
         var4.addProperty("bases", var3);
         send(var4, 0);
      }
   }

   static boolean ready(dd var0) {
      return var0.post.get() && dev.uwuclient.ov.v.linked() && dev.uwuclient.ov.x.allows();
   }

   private static JsonObject body(String var0, String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("kind", var0);
      var2.addProperty("id", var1);
      var2.addProperty("lang", B0.m30() ? "ru" : "en");
      return var2;
   }

   private static void send(JsonObject var0, int var1) {
      String var2;
      try {
         var2 = dev.uwuclient.ec.i.secret();
      } catch (IOException var4) {
         return;
      }

      CompletableFuture.supplyAsync(dev.uwuclient.ov.v::machine).thenCompose(var2x -> {
         var2x.entrySet().forEach(var1xx -> var0.add((String)var1xx.getKey(), (JsonElement)var1xx.getValue()));
         return dev.uwuclient.os.m.call("POST", "/api/client/find", var0, var2);
      }).whenComplete((var2x, var3) -> {
         if (var3 == null) {
            d0.say("Auto Base Finder: posted in your Discord channel");
         } else if (!dev.uwuclient.os.m.unreachable(var3)) {
            String var4x = String.valueOf(dev.uwuclient.os.m.refusal(var3));
            d0.say("Auto Base Finder: not posted in Discord ({})", var4x);
            class_310.method_1551().execute(() -> say(var4x));
         } else if (var1 < AGAIN.length) {
            CompletableFuture.delayedExecutor(AGAIN[var1], TimeUnit.SECONDS).execute(() -> send(var0, var1 + 1));
         } else {
            d0.say("Auto Base Finder: not posted in Discord, the server did not answer");
         }
      });
   }

   private static void say(String var0) {
      String var1 = switch (var0) {
         case "no_discord" -> "Link your Discord on uwuclient.com to get photos on your phone";
         case "not_in_guild" -> "Join the uwu client Discord to get photos on your phone";
         default -> null;
      };
      if (var1 != null && !told) {
         told = true;
         dev.uwuclient.o.d.push(dh.module().name(), var1, "send", false, 8.0F);
      }
   }
}
