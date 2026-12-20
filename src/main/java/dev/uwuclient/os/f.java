package dev.uwuclient.os;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.class_310;

final class f {
   private static final long REFRESH_MS = 30000L;
   private static final long[] BACKOFF = new long[]{3000L, 8000L, 20000L, 45000L, 90000L};
   private static final ScheduledExecutorService TIMER = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client Configs");
      var1.setDaemon(true);
      return var1;
   });
   private static final List<y> COMMUNITY = new ArrayList<>();
   private static final Map<String, y> BY_CODE = new HashMap<>();
   private static f.r state = f.r.IDLE;
   private static boolean listing;
   private static long listedAt;
   private static boolean busy;
   private static String working;
   private static boolean reconciled;
   private static int failures;
   private static long retryAt;
   private static boolean timerSet;
   private static final Map<String, String> REFUSED = new HashMap<>();
   private static final Deque<String[]> NOTICES = new ArrayDeque<>();

   private f() {
   }

   private static void main(Runnable var0) {
      class_310.method_1551().execute(var0);
   }

   static String[] notice() {
      return NOTICES.poll();
   }

   private static void tell(String var0, String var1) {
      if (NOTICES.size() < 6) {
         NOTICES.add(new String[]{var0, var1});
      }
   }

   static f.p status(y var0) {
      if (REFUSED.containsKey(var0.id) && REFUSED.get(var0.id).equals(signature(var0))) {
         return f.p.REFUSED;
      } else if (!var0.unsynced()) {
         return f.p.ONLINE;
      } else if (busy && var0.id.equals(working)) {
         return f.p.SENDING;
      } else {
         return failures > 0 ? f.p.WAITING : f.p.SENDING;
      }
   }

   static boolean unreachable() {
      return failures > 0 || state == f.r.OFFLINE;
   }

   private static String signature(y var0) {
      return var0.edited + "|" + var0.photo;
   }

   static void kick() {
      if (!busy) {
         long var0 = System.currentTimeMillis();
         if (var0 < retryAt) {
            later(retryAt - var0);
         } else {
            List<y> var2 = i.shared();
            String var3 = i.nextUnpublish();
            boolean var4 = var3 != null;

            for (y var6 : var2) {
               var4 |= var6.unsynced() && !refused(var6);
            }

            if (!var4) {
               long var8 = i.unpublishDue();
               if (var8 != Long.MAX_VALUE) {
                  later(var8 - var0);
               }
            } else if (!reconciled) {
               reconcile();
            } else if (var3 != null) {
               unpublish(var3);
            } else {
               for (y var9 : var2) {
                  if (var9.unsynced() && !refused(var9)) {
                     push(var9);
                     return;
                  }
               }
            }
         }
      }
   }

   private static boolean refused(y var0) {
      return signature(var0).equals(REFUSED.get(var0.id));
   }

   private static void later(long var0) {
      if (!timerSet) {
         timerSet = true;
         TIMER.schedule(() -> main(() -> {
            timerSet = false;
            kick();
         }), Math.max(50L, var0), TimeUnit.MILLISECONDS);
      }
   }

   private static void run(String var0, CompletableFuture<JsonObject> var1, BiConsumer<JsonObject, Throwable> var2) {
      busy = true;
      working = var0;
      var1.whenComplete((var1x, var2x) -> main(() -> {
         busy = false;
         working = null;
         if (var2x != null && m.unreachable(var2x)) {
            failures++;
            retryAt = System.currentTimeMillis() + BACKOFF[Math.min(BACKOFF.length - 1, failures - 1)];
            later(retryAt - System.currentTimeMillis());
         } else {
            failures = 0;
            retryAt = 0L;

            try {
               var2.accept(var1x, var2x);
            } catch (RuntimeException var4) {
               qo.LOGGER.error("Configs: could not take in the server's answer", var4);
            }

            kick();
         }
      }));
   }

   private static void reconcile() {
      run(null, m.call("GET", "/api/configs/mine", null, dev.uwuclient.os.r.token()), (var0, var1) -> {
         if (var1 != null) {
            reconciled = true;
         } else {
            reconciled = true;
            HashSet<String> var2 = new HashSet();

            for (JsonElement var4 : array(var0, "configs")) {
               var2.add(var4.getAsJsonObject().get("code").getAsString());
            }

            HashSet var6 = new HashSet();

            for (y var5 : i.mine()) {
               if (var5.code != null) {
                  var6.add(var5.code);
               }
            }

            for (y var10 : new ArrayList<>(i.shared())) {
               if (var10.code != null && var10.synced > 0L && !var2.contains(var10.code)) {
                  i.lost(var10);
                  tell("cloud-off", "“" + var10.name + "” is no longer online");
               }
            }

            for (String var11 : var2) {
               if (!var6.contains(var11)) {
                  i.forget(var11);
               }
            }
         }
      });
   }

   private static void unpublish(String var0) {
      run(null, m.call("DELETE", "/api/configs/" + var0, null, dev.uwuclient.os.r.token()), (var1, var2) -> i.unpublished(var0));
   }

   private static void push(y var0) {
      long var1 = var0.edited;
      String var3 = var0.photo;
      String var4 = dev.uwuclient.os.r.token();
      if (var0.code == null) {
         run(var0.id, m.call("POST", "/api/configs", payload(var0), var4), (var3x, var4x) -> {
            if (var4x != null) {
               refusedBy(var0, var4x);
            } else {
               JsonObject var5x = var3x.getAsJsonObject("config");
               var0.code = var5x.get("code").getAsString();
               var0.synced = var1;
               var0.syncedPhoto = null;
               var0.likes = var5x.get("likes").getAsInt();
               var0.downloads = var5x.get("downloads").getAsInt();
               i.persist();
            }
         });
      } else if (var0.synced != var1) {
         run(var0.id, m.call("PUT", "/api/configs/" + var0.code, payload(var0), var4), (var3x, var4x) -> {
            if (var4x != null) {
               refusedBy(var0, var4x);
            } else {
               var0.synced = var1;
               i.persist();
            }
         });
      } else if (var3 != null) {
         byte[] var5 = a.read(var0);
         if (var5 == null) {
            var0.photo = null;
            i.changed(var0);
            return;
         }

         run(var0.id, m.photo(var0.code, var5, var4), (var2, var3x) -> {
            if (var3x != null) {
               refusedBy(var0, var3x);
            } else {
               var0.syncedPhoto = var3;
               i.persist();
            }
         });
      } else {
         run(var0.id, m.call("DELETE", "/api/configs/" + var0.code + "/photo", null, var4), (var1x, var2) -> {
            if (var2 != null) {
               refusedBy(var0, var2);
            } else {
               var0.syncedPhoto = null;
               i.persist();
            }
         });
      }
   }

   private static void refusedBy(y var0, Throwable var1) {
      String var2 = m.refusal(var1);
      if ("not_found".equals(var2) && var0.code != null) {
         i.lost(var0);
         tell("cloud-off", "“" + var0.name + "” is no longer online");
      } else if ("slots_full".equals(var2)) {
         if (reconciled) {
            reconciled = false;
            REFUSED.put(var0.id, signature(var0));
            i.unshare(var0);
            tell("circle-alert", "All your online slots are taken: “" + var0.name + "” stays offline");
         }
      } else {
         REFUSED.put(var0.id, signature(var0));
         String var4 = var2 == null ? "" : var2;

         String var3 = switch (var4) {
            case "too_large" -> "too large to share";
            case "not_jpeg", "photo_size" -> "its photo could not be sent";
            default -> "the server would not take it";
         };
         qo.LOGGER.warn("Configs: the server refused {} ({})", var0.name, var2);
         tell("circle-alert", "“" + var0.name + "” is not online: " + var3);
      }
   }

   private static JsonObject payload(y var0) {
      JsonObject var1 = i.body(var0);
      var1.remove("v");
      JsonArray var2 = new JsonArray();

      for (String var4 : j.of(var0.modules)) {
         var2.add(var4);
      }

      var1.add("tags", var2);
      if (!var1.has("settings")) {
         var1.add("settings", new JsonObject());
      }

      return var1;
   }

   static f.r state() {
      return state;
   }

   static List<y> community() {
      return Collections.unmodifiableList(COMMUNITY);
   }

   static void refresh(boolean var0) {
      long var1 = System.currentTimeMillis();
      if (!listing && (var0 || var1 - listedAt >= 30000L)) {
         if (!var0 || var1 - listedAt >= 1500L) {
            listing = true;
            listedAt = var1;
            if (COMMUNITY.isEmpty()) {
               state = f.r.LOADING;
            }

            m.call("GET", "/api/configs", null, dev.uwuclient.os.r.token()).whenComplete((var0x, var1x) -> main(() -> {
               listing = false;
               listedAt = System.currentTimeMillis();
               if (var1x == null) {
                  take(var0x);
                  state = f.r.READY;
                  failures = 0;
                  retryAt = 0L;
                  kick();
               } else {
                  if (COMMUNITY.isEmpty() || m.unreachable(var1x)) {
                     state = f.r.OFFLINE;
                  }
               }
            }));
         }
      }
   }

   private static void take(JsonObject var0) {
      HashSet var1 = new HashSet();

      for (JsonElement var3 : array(var0, "featured")) {
         var1.add(var3.getAsString());
      }

      ArrayList var9 = new ArrayList();
      LinkedHashSet var10 = new LinkedHashSet();

      for (JsonElement var5 : array(var0, "configs")) {
         JsonObject var6 = var5.getAsJsonObject();
         String var7 = var6.get("code").getAsString();
         if (var10.add(var7)) {
            y var8 = BY_CODE.computeIfAbsent(var7, var1x -> fresh(var6));
            update(var8, var6);
            var8.featured = var1.contains(var7);
            var9.add(var8);
         }
      }

      BY_CODE.keySet().retainAll(var10);
      COMMUNITY.clear();
      COMMUNITY.addAll(var9);

      for (y var12 : i.mine()) {
         y var13 = var12.code == null ? null : BY_CODE.get(var12.code);
         if (var13 != null && var13.own) {
            var12.likes = var13.likes;
            var12.downloads = var13.downloads;
         }
      }
   }

   private static y fresh(JsonObject var0) {
      return new y(
         var0.get("code").getAsString(),
         "",
         "",
         "",
         List.of(),
         new String[0],
         y.h.COMMUNITY,
         var0.has("createdAt") ? var0.get("createdAt").getAsLong() : System.currentTimeMillis(),
         0.5F
      );
   }

   private static void update(y var0, JsonObject var1) {
      var0.code = var1.get("code").getAsString();
      var0.name = i.clean(text(var1, "name"));
      var0.author = text(var1, "author");
      var0.description = text(var1, "description");
      var0.hue = var1.has("hue") ? Math.max(0.0F, Math.min(1.0F, var1.get("hue").getAsFloat())) : 0.5F;
      LinkedHashSet var2 = new LinkedHashSet();

      for (JsonElement var4 : array(var1, "modules")) {
         var2.add(var4.getAsString());
      }

      if (!var2.equals(var0.modules)) {
         var0.modules.clear();
         var0.modules.addAll(var2);
         var0.modulesChanged();
      }

      ArrayList<String> var6 = new ArrayList();

      for (JsonElement var5 : array(var1, "tags")) {
         var6.add(var5.getAsString());
      }

      var0.tags = var6.toArray(String[]::new);
      var0.photo = var1.get("photo") instanceof JsonObject var8 ? var8.get("hash").getAsString() : null;
      var0.likes = var1.has("likes") ? var1.get("likes").getAsInt() : 0;
      var0.downloads = var1.has("downloads") ? var1.get("downloads").getAsInt() : 0;
      var0.liked = var1.has("liked") && var1.get("liked").getAsBoolean();
      var0.own = var1.has("mine") && var1.get("mine").getAsBoolean();
      var0.added = var1.has("added") && var1.get("added").getAsBoolean() || i.addedFrom(var0.code);
      var0.edited = var1.has("updatedAt") ? var1.get("updatedAt").getAsLong() : var0.created;
      if (var1.get("settings") instanceof JsonObject var9) {
         var0.settings = var9;
      }
   }

   static void get(String var0, y.h var1, BiConsumer<y, String> var2) {
      m.call("POST", "/api/configs/" + var0.toUpperCase(Locale.ROOT) + "/get", null, dev.uwuclient.os.r.token()).whenComplete((var2x, var3) -> main(() -> {
         if (var3 != null) {
            var2.accept(null, m.unreachable(var3) ? "offline" : Objects.requireNonNullElse(m.refusal(var3), "error"));
         } else {
            JsonObject var4 = var2x.getAsJsonObject("config");
            y var5 = BY_CODE.get(var4.get("code").getAsString());
            if (var5 == null) {
               var5 = fresh(var4);
            }

            update(var5, var4);
            var5.added = true;
            var2.accept(i.adopt(var5, var1), null);
         }
      }));
   }

   static void like(y var0, Consumer<String> var1) {
      if (var0.code != null) {
         boolean var2 = !var0.liked;
         var0.liked = var2;
         var0.likes = Math.max(0, var0.likes + (var2 ? 1 : -1));
         JsonObject var3 = new JsonObject();
         var3.addProperty("liked", var2);
         m.call("POST", "/api/configs/" + var0.code + "/like", var3, dev.uwuclient.os.r.token()).whenComplete((var3x, var4) -> main(() -> {
            if (var4 != null) {
               if (var0.liked == var2) {
                  var0.liked = !var2;
                  var0.likes = Math.max(0, var0.likes + (var2 ? -1 : 1));
               }

               String var6 = m.refusal(var4);
               if (var6 != null) {
                  var1.accept(var6);
               }
            } else {
               JsonObject var5 = var3x.getAsJsonObject("config");
               var0.likes = var5.get("likes").getAsInt();
               var0.liked = var5.get("liked").getAsBoolean();
            }
         }));
      }
   }

   static void report(y var0, BiConsumer<Boolean, String> var1) {
      if (var0.code != null) {
         m.call("POST", "/api/configs/" + var0.code + "/report", null, dev.uwuclient.os.r.token())
            .whenComplete((var1x, var2) -> main(() -> var1.accept(var2 == null, var2 == null ? null : m.refusal(var2))));
      }
   }

   private static JsonArray array(JsonObject var0, String var1) {
      return var0.get(var1) instanceof JsonArray var2 ? var2 : new JsonArray();
   }

   private static String text(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : "";
   }

   static enum p {
      ONLINE,
      SENDING,
      WAITING,
      REFUSED;
   }

   static enum r {
      IDLE,
      LOADING,
      READY,
      OFFLINE;
   }
}
