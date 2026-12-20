package dev.uwuclient.ec;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.os.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_310;
import net.minecraft.class_320;

public final class r {
   private static final long REFRESH = 600000L;
   private static final long RETRY = 120000L;
   private static final Map<String, Long> refreshedAt = new HashMap<>();
   private static long offlineUntil;
   private static long reportedAt = -120000L;
   private static boolean busy;

   private r() {
   }

   public static boolean offline() {
      return System.currentTimeMillis() < offlineUntil;
   }

   public static CompletableFuture<r.w> lookup(String var0) {
      return signed("GET", "/api/friends/users/" + var0, null);
   }

   public static CompletableFuture<r.w> claim(String var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("username", var0);
      var1.add("account", account(class_310.method_1551().method_1548()));
      return signed("PUT", "/api/friends/me", var1).thenApply(var0x -> {
         if (var0x.status() == r.y.OK && var0x.username() != null) {
            v.x var1x = i.me();
            var1x.username = var0x.username();
            var1x.reported = reported(class_310.method_1551().method_1548());
            i.meChanged();
         }

         return (r.w)var0x;
      });
   }

   public static CompletableFuture<r.w> release() {
      return signed("DELETE", "/api/friends/me", null).thenApply(var0 -> {
         if (var0.status() != r.y.OK && var0.status() != r.y.NOT_FOUND) {
            return (r.w)var0;
         } else {
            v.x var1 = i.me();
            var1.username = null;
            var1.reported = null;
            i.meChanged();
            return r.w.of(r.y.OK);
         }
      });
   }

   private static CompletableFuture<r.w> signed(String var0, String var1, JsonObject var2) {
      String var3;
      try {
         var3 = i.token();
      } catch (IOException var5) {
         qo.LOGGER.warn("Friends: no identity key: {}", var5.getMessage());
         return CompletableFuture.completedFuture(r.w.of(r.y.OFFLINE));
      }

      return m.call(var0, var1, var2, var3).handle((var0x, var1x) -> {
         if (var1x != null) {
            return failed(var1x);
         } else {
            reached();
            return answer(var0x);
         }
      });
   }

   private static r.w answer(JsonObject var0) {
      String var1 = var0.has("username") && !var0.get("username").isJsonNull() ? var0.get("username").getAsString() : null;
      ArrayList var2 = new ArrayList();
      JsonElement var4 = var0.get("accounts");
      if (var4 instanceof JsonArray) {
         for (JsonElement var5 : (JsonArray)var4) {
            JsonObject var6 = var5.getAsJsonObject();
            UUID var7 = dev.uwuclient.ec.y.parse(var6.get("uuid").getAsString());
            String var8 = var6.get("name").getAsString();
            if (var7 != null && B0.m103(var8)) {
               var2.add(new s.p(var7, var8));
            }
         }
      }

      return new r.w(r.y.OK, var1, var2);
   }

   private static r.w failed(Throwable var0) {
      if (m.unreachable(var0)) {
         String var4 = m.refusal(var0);
         if ("slow_down".equals(var4)) {
            return r.w.of(r.y.LIMITED);
         } else {
            offlineUntil = System.currentTimeMillis() + 120000L;
            return r.w.of(r.y.OFFLINE);
         }
      } else {
         String var1 = m.refusal(var0);
         String var2 = var1 == null ? "" : var1;

         return r.w.of(switch (var2) {
            case "username_taken" -> r.y.TAKEN;
            case "link_required", "no_token" -> r.y.LOCKED;
            case "not_found", "no_username" -> r.y.NOT_FOUND;
            default -> r.y.INVALID;
         });
      }
   }

   private static void reached() {
      offlineUntil = 0L;
   }

   private static JsonObject account(class_320 var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("uuid", var0.method_44717().toString());
      var1.addProperty("name", var0.method_1676());
      return var1;
   }

   private static String reported(class_320 var0) {
      return var0.method_44717() + ":" + var0.method_1676();
   }

   static void tick(class_310 var0, long var1) {
      if (!busy && var1 >= offlineUntil) {
         v.x var3 = i.me();
         class_320 var4 = var0.method_1548();
         if (var3.username != null && !reported(var4).equals(var3.reported) && var1 - reportedAt > 120000L) {
            reportedAt = var1;
            busy = true;

            String var9;
            try {
               var9 = i.token();
            } catch (IOException var8) {
               busy = false;
               return;
            }

            String var10 = reported(var4);
            m.call("POST", "/api/friends/me/account", account(var4), var9).whenComplete((var3x, var4x) -> var0.execute(() -> {
               busy = false;
               if (var4x == null) {
                  reached();
                  var3.reported = var10;
                  i.meChanged();
               } else if (!m.unreachable(var4x) && "no_username".equals(m.refusal(var4x))) {
                  var3.username = null;
                  var3.reported = null;
                  i.meChanged();
               } else if (m.unreachable(var4x)) {
                  offlineUntil = System.currentTimeMillis() + 120000L;
               }
            }));
         } else {
            for (s var6 : i.list()) {
               if (var6.kind == s.b.UWUCLIENT && var1 - refreshedAt.getOrDefault(var6.id, 0L) >= 600000L) {
                  refreshedAt.put(var6.id, var1);
                  busy = true;
                  String var7 = var6.name;
                  lookup(var7).whenComplete((var3x, var4x) -> var0.execute(() -> {
                     busy = false;
                     if (var3x != null && var6.name.equals(var7)) {
                        if (var3x.status() == r.y.OK) {
                           i.accounts(var6, var3x.accounts());
                        } else if (var3x.status() == r.y.NOT_FOUND) {
                           i.gone(var6);
                        }
                     }
                  }));
                  return;
               }
            }
         }
      }
   }

   public static void refreshSoon() {
      refreshedAt.replaceAll((var0, var1) -> Math.min(var1, System.currentTimeMillis() - 600000L + 3000L));
   }

   public record w(r.y status, String username, List<s.p> accounts) {
      static r.w of(r.y var0) {
         return new r.w(var0, null, List.of());
      }
   }

   public static enum y {
      OK,
      TAKEN,
      INVALID,
      NOT_FOUND,
      LIMITED,
      LOCKED,
      OFFLINE;
   }
}
