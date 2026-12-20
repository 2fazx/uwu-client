package dev.uwuclient.qe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;

final class du {
   private static final int SOON = 400;
   private static final int SELDOM = 6000;
   private static final int LATE = 2400;
   private static final long FRESH = 10800000L;
   private static final long LONGEST = 2592000000L;
   private static final long YOUNG = 900000L;
   private static final int ANSWER = 120;
   private static final int LATER = 120;
   private static final int TRIES = 3;
   private static final int MOST = 200;
   private static final int TYPED = 240;
   private static final Pattern DELETED = Pattern.compile("\\bhomes?\\b.*\\b(deleted|removed)\\b|\\b(deleted|removed)\\b.*\\bhomes?\\b");
   private static final Pattern GONE = Pattern.compile(
      "\\bhomes?\\b.*\\b(does not|doesn't|do not|don't) exist|\\bno homes?\\b|\\bhomes?\\b.*\\bnot found\\b|\\binvalid home\\b"
   );
   private static final Pattern DELETE = Pattern.compile("^(?:\\w+:)?(?:delhome|deletehome|removehome|remhome|rmhome|homedelete|home delete)\\s+(\\S+)$");
   private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder homes");
      var1.setDaemon(true);
      return var1;
   });
   private static final List<du.c> homes = new ArrayList<>();
   private static final List<du.c> due = new ArrayList<>();
   private static final Map<String, du.e> done = new HashMap<>();
   private static final Map<String, Integer> tries = new HashMap<>();
   private static boolean read;
   private static boolean busy;
   private static int ticks;
   private static int nextAsk;
   private static int tryAt;
   private static du.c now;
   private static int sentAt;
   private static String typed = "";
   private static int typedAt = -240;
   private static int lookAt = -1;
   private static CompletableFuture<List<Set<String>>> looking;
   private static du.c about;
   private static boolean mixed;

   private du() {
   }

   static void keep(class_310 var0, String var1, String var2) {
      read();
      String var3 = player(var0);
      String var4 = where(var0);

      for (du.c var6 : List.copyOf(homes)) {
         if (var6.home.equals(var2) && var6.player.equals(var3) && var6.where.equals(var4)) {
            finish(var6, du.e.GONE);
         }
      }

      homes.add(new du.c(var1, var2, var3, var4, System.currentTimeMillis()));

      while (homes.size() > 200) {
         homes.remove(0);
      }

      save();
      nextAsk = ticks + 400;
   }

   private static String player(class_310 var0) {
      return var0.field_1724 == null ? "" : var0.field_1724.method_5667().toString();
   }

   static String where(class_310 var0) {
      return B0.m65(var0)
         ? "donut"
         : (var0.method_1558() == null ? "here" : Integer.toHexString(var0.method_1558().field_3761.toLowerCase(Locale.ROOT).hashCode()));
   }

   private static List<du.c> here(class_310 var0) {
      String var1 = player(var0);
      String var2 = where(var0);
      return homes.stream().filter(var2x -> var2x.player.equals(var1) && var2x.where.equals(var2)).toList();
   }

   private static void finish(du.c var0, du.e var1) {
      homes.remove(var0);
      due.remove(var0);
      tries.remove(var0.find);
      done.put(var0.find, var1);
      save();
      nextAsk = Math.min(nextAsk, ticks + 10);
      d0.say("Auto Base Finder: home {} by a base: {}", var0.home, var1);
      if (var1 == du.e.DELETED) {
         dev.uwuclient.o.d.push("Home deleted", B0.m50("Home") + " " + var0.home, "house", true, 4.0F);
      }
   }

   static void tick(class_310 var0) {
      ticks++;
      if (var0.field_1724 == null || var0.field_1687 == null) {
         about = null;
         now = null;
         looking = null;
         lookAt = -1;
      } else if (ticks % 5 == 0) {
         read();
         if (!homes.isEmpty() || !done.isEmpty()) {
            look(var0);
            du.c var1 = now;
            if (var1 != null && ticks - sentAt > 120) {
               now = null;
               about = var1;
               lookAt = ticks;
            }

            if (!busy && ticks >= nextAsk && dh.module().post.get() && dev.uwuclient.ov.v.linked() && dev.uwuclient.ov.x.allows()) {
               ask(var0);
            }
         }
      }
   }

   private static void look(class_310 var0) {
      if (lookAt >= 0 && ticks >= lookAt && looking == null) {
         lookAt = -1;
         looking = w.ask(var0);
         if (looking == null) {
            lookAt = ticks + 20;
         }
      }

      CompletableFuture<List<Set<String>>> var1 = looking;
      if (var1 != null && var1.isDone()) {
         looking = null;
         du.c var2 = about;
         about = null;
         boolean var3 = mixed;
         mixed = false;
         List<Set<String>> var4 = var1.isCompletedExceptionally() ? List.of() : var1.join();
         boolean var5 = var4.stream().anyMatch(var0x -> !var0x.isEmpty());

         for (du.c var7 : var2 == null ? here(var0) : List.of(var2)) {
            boolean var8 = var4.stream().anyMatch(var1x -> var1x.contains(var7.home));
            if (var5 && !var8 && var7.home.matches("\\d{1,2}")) {
               finish(var7, var7 == var2 ? du.e.DELETED : du.e.GONE);
            } else if (!var5 || var3) {
               finish(var7, du.e.CHANGED);
            } else if (var7 == var2 && tries.getOrDefault(var7.find, 0) >= 3) {
               finish(var7, du.e.FAILED);
            }
         }
      }
   }

   static void endTick(class_310 var0, boolean var1) {
      if (var1 && !due.isEmpty() && now == null && about == null && looking == null && lookAt < 0 && ticks >= tryAt && var0.field_1724 != null && i.free(var0)) {
         List var2 = here(var0);

         for (du.c var4 : due) {
            if (var2.contains(var4)) {
               if (dev.uwuclient.oy.t.send(var0, "delhome " + var4.home)) {
                  d0.say("Auto Base Finder: /delhome {}, as you asked in Discord", var4.home);
                  tries.merge(var4.find, 1, Integer::sum);
                  now = var4;
                  sentAt = ticks;
                  tryAt = ticks + 120;
               }

               return;
            }
         }
      }
   }

   static void typed(String var0) {
      if (!dev.uwuclient.oy.t.sendingForModule()) {
         Matcher var1 = DELETE.matcher(var0.strip().toLowerCase(Locale.ROOT));
         if (var1.find()) {
            typed = var1.group(1);
            typedAt = ticks;
         }
      }
   }

   static void heard(class_310 var0, String var1, boolean var2) {
      if (var1.length() <= 120 && (var1.contains("home") || now != null)) {
         du.c var3 = now;
         if (var3 != null) {
            if (d1.NOT_NOW.matcher(var1).find()) {
               now = null;
               tries.merge(var3.find, -1, Integer::sum);
               tryAt = ticks + 120;
            } else if (GONE.matcher(var1).find()) {
               now = null;
               finish(var3, du.e.GONE);
            } else if (DELETED.matcher(var1).find()) {
               now = null;
               w.changed();
               finish(var3, du.e.DELETED);
            }
         } else {
            if (var1.length() < 60 && DELETED.matcher(var1).find()) {
               w.changed();
               if (ticks - typedAt < 240) {
                  typedAt = -240;
                  String var4 = typed;
                  here(var0).stream().filter(var1x -> var1x.home.equalsIgnoreCase(var4)).toList().forEach(var0x -> finish(var0x, du.e.GONE));
               } else if (!here(var0).isEmpty()) {
                  lookAt = ticks + 4;
                  mixed = false;
               }
            } else if (!var2 && f.answer(var1) == f.o.SET) {
               w.changed();
               mixed = mixed | (lookAt >= 0 || looking != null);
            }
         }
      }
   }

   private static void ask(class_310 var0) {
      String var1;
      try {
         var1 = dev.uwuclient.ec.i.secret();
      } catch (IOException var6) {
         nextAsk = ticks + 2400;
         return;
      }

      long var2 = System.currentTimeMillis();
      if (homes.removeIf(var2x -> var2 - var2x.time > 2592000000L)) {
         save();
      }

      busy = true;
      nextAsk = ticks + (due.isEmpty() && !homes.stream().anyMatch(var2x -> var2 - var2x.time < 10800000L) ? 6000 : 400);
      Map<String, du.e> var4 = Map.copyOf(done);
      List<String> var5 = homes.stream().map(du.c::find).toList();
      CompletableFuture.supplyAsync(dev.uwuclient.ov.v::machine).thenCompose(var3 -> {
         JsonArray var4x = new JsonArray();
         var4.forEach((var1xx, var2xx) -> {
            JsonObject var3x = new JsonObject();
            var3x.addProperty("id", var1xx);
            var3x.addProperty("result", var2xx.name().toLowerCase(Locale.ROOT));
            var4x.add(var3x);
         });
         var3.add("done", var4x);
         JsonArray var5x = new JsonArray();
         var5.forEach(var5x::add);
         var3.add("homes", var5x);
         return dev.uwuclient.os.m.call("POST", "/api/client/homes", var3, var1);
      }).whenComplete((var2x, var3) -> var0.execute(() -> {
         busy = false;
         if (var3 != null) {
            nextAsk = ticks + 2400;
         } else {
            var4.forEach(done::remove);
            due.clear();

            for (String var4x : strings(var2x, "remove")) {
               homes.stream().filter(var1xxx -> var1xxx.find.equals(var4x)).findFirst().ifPresent(due::add);
            }

            Set var5x = Set.copyOf(strings(var2x, "forget"));
            boolean var6x = homes.removeIf(var1xxx -> var5x.contains(var1xxx.find) && System.currentTimeMillis() - var1xxx.time > 900000L);
            if (var6x || !var4.isEmpty()) {
               save();
            }
         }
      }));
   }

   private static List<String> strings(JsonObject var0, String var1) {
      ArrayList var2 = new ArrayList();
      JsonElement var4 = var0.get(var1);
      if (var4 instanceof JsonArray) {
         for (JsonElement var5 : (JsonArray)var4) {
            if (var5.isJsonPrimitive()) {
               var2.add(var5.getAsString());
            }
         }
      }

      return var2;
   }

   private static Path file() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("basefinder").resolve("homes.json");
   }

   private static void read() {
      if (!read) {
         read = true;

         try {
            if (Files.exists(file())) {
               JsonObject var0 = JsonParser.parseString(Files.readString(file(), StandardCharsets.UTF_8)).getAsJsonObject();

               for (JsonElement var2 : var0.getAsJsonArray("homes")) {
                  JsonObject var3 = var2.getAsJsonObject();
                  homes.add(
                     new du.c(
                        var3.get("find").getAsString(),
                        var3.get("home").getAsString(),
                        var3.get("player").getAsString(),
                        var3.get("where").getAsString(),
                        var3.get("time").getAsLong()
                     )
                  );
               }

               var0.getAsJsonObject("done")
                  .entrySet()
                  .forEach(var0x -> done.put((String)var0x.getKey(), du.e.valueOf(((JsonElement)var0x.getValue()).getAsString())));
            }
         } catch (RuntimeException | IOException var4) {
            d0.warn("Auto Base Finder could not read its homes", var4);
         }
      }
   }

   private static void save() {
      JsonArray var0 = new JsonArray();

      for (du.c var2 : homes) {
         JsonObject var3 = new JsonObject();
         var3.addProperty("find", var2.find);
         var3.addProperty("home", var2.home);
         var3.addProperty("player", var2.player);
         var3.addProperty("where", var2.where);
         var3.addProperty("time", var2.time);
         var0.add(var3);
      }

      JsonObject var4 = new JsonObject();
      done.forEach((var1, var2x) -> var4.addProperty(var1, var2x.name()));
      JsonObject var5 = new JsonObject();
      var5.add("homes", var0);
      var5.add("done", var4);
      String var6 = var5.toString();
      WRITER.execute(() -> {
         try {
            Files.createDirectories(file().getParent());
            Path var1 = file().resolveSibling("homes.json.tmp");
            Files.writeString(var1, var6, StandardCharsets.UTF_8);
            Files.move(var1, file(), StandardCopyOption.REPLACE_EXISTING);
         } catch (IOException var2x) {
            d0.warn("Auto Base Finder could not write down its homes", var2x);
         }
      });
   }

   record c(String find, String home, String player, String where, long time) {
   }

   static enum e {
      DELETED,
      GONE,
      CHANGED,
      FAILED;
   }
}
