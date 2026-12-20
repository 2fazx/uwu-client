package dev.uwuclient.ot;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import dev.uwuclient.qo;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import net.minecraft.class_746;

final class u {
   private static final Gson GSON = new Gson();
   private static final long MAX_LOG = 8388608L;
   private static final int MAX_PIECES = 60;
   private static final int MAX_VISIT_PIECES = 40;
   private static final int MAX_OLD_MOBS = 400;
   private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client Opsec Avengers log");
      var1.setDaemon(true);
      return var1;
   });
   private static Map<String, Double> rates;
   private static Map<String, List<v.u>> marks;
   private static final long MARKS_KEPT_MS = 604800000L;
   private static boolean keeps;
   private static double keepsAt = Double.NEGATIVE_INFINITY;

   private u() {
   }

   private static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("opsec");
   }

   static boolean keeps() {
      double var0 = y.now();
      if (var0 - keepsAt > 10.0) {
         keepsAt = var0;
         keeps = Files.exists(folder().resolve("finds.jsonl")) || Files.exists(folder().resolve("finds.old.jsonl"));
      }

      return keeps;
   }

   static double rate(String var0) {
      Double var1 = rates().get(var0);
      return var1 != null && v.plausible(var1) ? var1 : Double.NaN;
   }

   static void rate(String var0, double var1) {
      if (v.plausible(var1)) {
         Map<String, Double> var3 = rates();
         var3.values().removeIf(var0x -> var0x == null || !v.plausible(var0x));
         var3.put(var0, Math.rint(var1));
         String var4 = GSON.toJson(var3);
         WRITER.execute(() -> write(folder().resolve("rates.json"), var4));
      }
   }

   private static Map<String, Double> rates() {
      if (rates == null) {
         rates = new HashMap<>();
         Path var0 = folder().resolve("rates.json");

         try {
            if (Files.exists(var0)) {
               Map<String, Double> var1 = (Map<String, Double>)GSON.fromJson(Files.readString(var0, StandardCharsets.UTF_8), (new TypeToken<Map<String, Double>>() {}).getType());
               if (var1 != null) {
                  rates.putAll(var1);
               }
            }
         } catch (Exception var2) {
            qo.LOGGER.warn("Opsec Avengers: could not read {}: {}", var0, var2.toString());
         }
      }

      return rates;
   }

   static List<v.u> marks(String var0) {
      List<v.u> var1 = marks().get(var0);
      return var1 == null ? List.of() : var1;
   }

   static void mark(String var0, v.u var1) {
      if (v.plausible(var1.rate()) && var1.counter() > 0L) {
         Map<String, List<v.u>> var2 = marks();
         var2.put(var0, v.remember(marks(var0), var1));
         var2.values().removeIf(var1x -> var1x.isEmpty() || var1.at() - ((v.u)var1x.getFirst()).at() > 604800000L);
         HashMap<String, ArrayList<long[]>> var3 = new HashMap<>();

         for (Entry<String, List<v.u>> var5 : var2.entrySet()) {
            ArrayList<long[]> var6 = new ArrayList<>();

            for (v.u var8 : var5.getValue()) {
               var6.add(new long[]{Math.round(var8.rate()), var8.counter(), var8.at()});
            }

            var3.put((String)var5.getKey(), var6);
         }

         String var9 = GSON.toJson(var3);
         WRITER.execute(() -> write(folder().resolve("marks.json"), var9));
      }
   }

   private static Map<String, List<v.u>> marks() {
      if (marks == null) {
         marks = new HashMap<>();
         Path var0 = folder().resolve("marks.json");

         try {
            if (Files.exists(var0)) {
               Map<String, List<long[]>> var1 = (Map<String, List<long[]>>)GSON.fromJson(Files.readString(var0, StandardCharsets.UTF_8), (new TypeToken<Map<String, List<long[]>>>() {}).getType());
               if (var1 != null) {
                  for (Entry<String, List<long[]>> var3 : var1.entrySet()) {
                     ArrayList<v.u> var4 = new ArrayList<>();

                     for (long[] var6 : var3.getValue() == null ? List.<long[]>of() : var3.getValue()) {
                        if (var6 != null && var6.length == 3) {
                           var4.add(new v.u(var6[0], var6[1], var6[2]));
                        }
                     }

                     marks.put(var3.getKey(), var4);
                  }
               }
            }
         } catch (Exception var7) {
            qo.LOGGER.warn("Opsec Avengers: could not read {}: {}", var0, var7.toString());
         }
      }

      return marks;
   }

   static void flag(class_310 var0, dev.uwuclient.o4.o.p var1, i.l var2, double var3, double var5, double var7, i var9, Map<m, j.n> var10) {
      if (keeps()) {
         JsonObject var11 = place(var0, var1);
         var11.addProperty("x", Math.round(var2.x()));
         var11.addProperty("z", Math.round(var2.z()));
         var11.addProperty("weight", Math.round(var2.weight() * 10.0) / 10.0);
         var11.addProperty("found", var2.summary());
         var11.addProperty("chunks", var2.spot().cells());
         var11.addProperty("contradicted", var2.spot().contradicted());
         class_746 var12 = var0.field_1724;
         if (var12 != null) {
            var11.addProperty("youX", Math.round(var12.method_23317()));
            var11.addProperty("youY", Math.round(var12.method_23318()));
            var11.addProperty("youZ", Math.round(var12.method_23321()));
         }

         var11.addProperty("speed", Math.round(y.speed * 10.0) / 10.0);
         var11.addProperty("stillFor", Math.round(var9.live.stillFor(y.now()) * 10.0) / 10.0);
         state(var11, var3, var5, var7, var9);
         double var13 = y.now();
         JsonArray var15 = new JsonArray();

         for (m var17 : var2.evidence()) {
            if (var15.size() >= 60) {
               break;
            }

            JsonObject var18 = piece(var17, var10);
            var18.addProperty("ago", Math.round((var13 - var17.time()) * 10.0) / 10.0);
            var15.add(var18);
         }

         var11.add("pieces", var15);
         append(var11);
      }
   }

   static void visit(class_310 var0, dev.uwuclient.o4.o.p var1, double var2, double var4, double var6, double var8, i var10, Map<m, j.n> var11) {
      if (keeps()) {
         double var12 = var8 - var6;
         JsonObject var14 = place(var0, var1);
         var14.addProperty("visit", Math.round(var12));
         state(var14, var2, var4, var12, var10);
         var14.addProperty("flags", var10.found().stream().filter(i.l::flagged).count());
         JsonArray var15 = new JsonArray();

         for (i.l var17 : var10.found()) {
            if (var17.flagged()) {
               var15.add(var17.spot().cells());
            }
         }

         var14.add("areaChunks", var15);
         var14.addProperty("travelled", Math.round(y.travelled));
         var14.addProperty("fastest", Math.round(y.fastest * 10.0) / 10.0);
         JsonArray var22 = new JsonArray();

         for (m var18 : var10.evidence()) {
            if (var22.size() >= 40) {
               break;
            }

            JsonObject var19 = piece(var18, var11);
            var19.addProperty("at", Math.round((var18.time() - var6) * 10.0) / 10.0);
            var22.add(var19);
         }

         var14.add("pieces", var22);
         JsonArray var24 = new JsonArray();

         for (m var27 : var10.evidence()) {
            j.n var20 = var27.kind() == m.l.OLD ? (j.n)var11.get(var27) : null;
            if (var20 != null) {
               if (var24.size() >= 400) {
                  break;
               }

               JsonArray var21 = new JsonArray();
               var21.add(var27.x());
               var21.add(var27.z());
               var21.add(var20.id());
               var24.add(var21);
            }
         }

         var14.add("oldMobs", var24);
         likelySpot(var14);
         checked(var14, var6, var10);
         heads(var14);
         JsonArray var26 = new JsonArray();

         for (t.f var29 : var10.live.samples()) {
            JsonObject var30 = new JsonObject();
            var30.addProperty("at", Math.round((var29.time() - var6) * 10.0) / 10.0);
            var30.addProperty("note", var29.note());
            var26.add(var30);
         }

         var14.add("leftOut", var26);
         append(var14);
      }
   }

   private static void likelySpot(JsonObject var0) {
      n.d var1 = y.core;
      if (var1 != null) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("x", var1.bestX() * 16 + 8);
         var2.addProperty("z", var1.bestZ() * 16 + 8);
         var2.addProperty("chunks", var1.cells());
         var2.addProperty("rho", Math.round(var1.rho() * 1000.0) / 1000.0);
         var2.addProperty("spread", Math.round(var1.spread() * 10.0) / 10.0);
         var2.addProperty("mobs", var1.mobs());
         var2.addProperty("firstId", var1.firstId());
         var2.addProperty("lastId", var1.lastId());
         var0.add("likelySpot", var2);
      }
   }

   private static void checked(JsonObject var0, double var1, i var3) {
      o var4 = b.checked();
      if (var4 != null) {
         ArrayList var5 = new ArrayList();

         for (i.l var7 : var3.found()) {
            if (var7.flagged()) {
               var5.addAll(var7.spot().rects());
            }
         }

         o.h var16 = var4.split(var5);
         JsonObject var17 = new JsonObject();
         var17.addProperty("open", var16.openChunks());
         var17.addProperty("part", var16.partChunks());
         var17.addProperty("done", var16.doneChunks());
         JsonArray var8 = new JsonArray();

         for (o.t var10 : var4.shows()) {
            JsonObject var11 = new JsonObject();
            var11.addProperty("at", Math.round((var10.time - var1) * 10.0) / 10.0);
            var11.addProperty("top", o.top(var10.layer));
            var11.addProperty("chunks", var10.chunks);
            var11.addProperty("near", var10.near);
            var11.addProperty("far", var10.far);
            var11.addProperty("youY", var10.y);
            var8.add(var11);
         }

         var17.add("shown", var8);
         JsonArray var18 = new JsonArray();

         for (o.e var21 : var4.sights()) {
            JsonObject var12 = new JsonObject();
            var12.addProperty("at", Math.round((var21.time() - var1) * 10.0) / 10.0);
            var12.addProperty("x", var21.x() * 16 + 8);
            var12.addProperty("z", var21.z() * 16 + 8);
            var12.addProperty("top", o.top(var21.layer()));
            var12.addProperty("away", var21.distance());
            var12.addProperty("blocks", var21.blocks());
            var12.addProperty("what", var21.what());
            var12.addProperty("natural", var21.natural());
            var18.add(var12);
         }

         var17.add("things", var18);
         var17.addProperty("reach", var4.furthest());
         var17.addProperty("inPieces", var4.inPieces());
         JsonArray var20 = new JsonArray();

         for (int var14 : var4.cameOutAs()) {
            var20.add(var14);
         }

         var17.add("wholeOrPart", var20);
         JsonArray var23 = new JsonArray();

         for (int var15 : var4.hiddenAs()) {
            var23.add(var15);
         }

         var17.add("hiddenAs", var23);
         JsonArray var26 = new JsonArray();

         for (q.y var30 : b.reveals().moments()) {
            if (var30.appeared != 0 || var30.vanished >= 64) {
               JsonArray var31 = new JsonArray();
               var31.add(Math.round((var30.time - var1) * 10.0) / 10.0);
               var31.add(Math.round(var30.y * 10.0) / 10.0);
               var31.add(var30.updates);
               var31.add(var30.appeared);
               var31.add(var30.vanished);
               var31.add(var30.within(0.0));
               var31.add(var30.within(0.5));
               var31.add(var30.within(0.95));
               var31.add(var30.within(1.0));
               var26.add(var31);
            }
         }

         var17.add("reveals", var26);
         var0.add("checked", var17);
      }
   }

   private static void heads(JsonObject var0) {
      JsonObject var1 = new JsonObject();
      JsonArray var2 = new JsonArray();

      for (int var6 : y.heads.counts()) {
         var2.add(var6);
      }

      var1.add("counts", var2);
      JsonArray var7 = new JsonArray();

      for (c.o var9 : y.heads.seen()) {
         JsonArray var10 = new JsonArray();
         var10.add(var9.x());
         var10.add(var9.z());
         var10.add(var9.name());
         var10.add(var9.degrees());
         var10.add(var9.far());
         var7.add(var10);
      }

      var1.add("mobs", var7);
      var0.add("heads", var1);
   }

   private static JsonObject piece(m var0, Map<m, j.n> var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("kind", var0.kind().name());
      var2.addProperty("x", var0.x());
      var2.addProperty("y", var0.y());
      var2.addProperty("z", var0.z());
      var2.addProperty("r", var0.radius());
      var2.addProperty("w", Math.round(var0.weight() * 100.0) / 100.0);
      var2.addProperty("note", var0.note());
      j.n var3 = (j.n)var1.get(var0);
      if (var3 != null) {
         var2.addProperty("id", var3.id());
         var2.addProperty("reference", var3.reference());
         var2.addProperty("ageSeconds", Math.round(var3.age()));
         var2.addProperty("fromLanding", var3.fromLanding());
         if (var3.late()) {
            var2.addProperty("late", true);
         }
      }

      return var2;
   }

   private static JsonObject place(class_310 var0, dev.uwuclient.o4.o.p var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("time", System.currentTimeMillis());
      var2.addProperty("server", y.donut && !y.server.toLowerCase(Locale.ROOT).contains("donutsmp") ? "donutsmp by another address" : y.server);
      var2.addProperty("goliath", var1 == null ? "" : var1.label());
      return var2;
   }

   private static void state(JsonObject var0, double var1, double var3, double var5, i var7) {
      JsonArray var8 = new JsonArray();
      var8.add(Math.round(var1));
      var8.add(Math.round(var3));
      var0.add("landed", var8);
      var0.addProperty("since", Math.round(var5));
      var0.addProperty("sim", y.simDistance);
      var0.addProperty("view", y.viewDistance);
      var0.addProperty("hiddenBelow", var7.live.hiddenBelow == Integer.MIN_VALUE ? null : var7.live.hiddenBelow);
      var0.addProperty("counter", var7.counter.newest());
      var0.addProperty("rate", Math.round(var7.counter.rate(y.now())));
      var0.addProperty("rateMeasured", !Double.isNaN(var7.counter.measured()));
      var0.addProperty("rateVouched", var7.counter.vouched());
      var0.addProperty("ageRate", Math.round(var7.counter.ageRate(y.now())));
      var0.addProperty("chunksHeld", var7.book.size());
      var0.addProperty("judged", var7.oldMobs.judged());
      var0.addProperty("old", var7.oldMobs.oldCount());
      var0.addProperty("freshChunks", var7.oldMobs.fresh().size());
      var0.addProperty("youngChunks", var7.oldMobs.youngChunks());
      var0.addProperty("live", var7.live.events());
      var0.addProperty("masked", var7.live.masked());
      var0.addProperty("bursts", var7.live.bursts());
      var0.addProperty("jumps", var7.counter.jumps());
      var0.addProperty("stale", var7.counter.stale());
      var0.addProperty("switches", y.switches);
      var0.addProperty("unnoticed", y.unnoticed);
      var0.addProperty("renumbered", y.renumbered);
      var0.addProperty("gazeCrossings", var7.gaze.crossings());
      JsonArray var9 = new JsonArray();
      var9.add(var7.numbers.verdict().name());
      var9.add(var7.numbers.size());
      var9.add(var7.numbers.paired());
      var9.add(var7.numbers.high());
      var0.add("numbers", var9);
   }

   private static void append(JsonObject var0) {
      String var1 = var0 + "\n";
      WRITER.execute(() -> {
         Path var1x = folder().resolve("finds.jsonl");

         try {
            Files.createDirectories(var1x.getParent());
            if (Files.exists(var1x) && Files.size(var1x) > 8388608L) {
               Files.move(var1x, var1x.resolveSibling("finds.old.jsonl"), StandardCopyOption.REPLACE_EXISTING);
            }

            Files.writeString(var1x, var1, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         } catch (IOException var3) {
            qo.LOGGER.warn("Opsec Avengers: could not write {}: {}", var1x, var3.toString());
         }
      });
   }

   private static void write(Path var0, String var1) {
      try {
         Files.createDirectories(var0.getParent());
         Path var2 = var0.resolveSibling(var0.getFileName() + ".tmp");
         Files.writeString(var2, var1, StandardCharsets.UTF_8);
         Files.move(var2, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (IOException var3) {
         qo.LOGGER.warn("Opsec Avengers: could not write {}: {}", var0, var3.toString());
      }
   }
}
