package dev.uwuclient.ot;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1430;
import dev.uwuclient.o.d;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.q.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_642;
import net.minecraft.class_742;
import net.minecraft.class_746;

public final class y {
   static final i finder = new i();
   static final x FLAGS = new x("Opsec Avengers");
   static final x CORE = new x("Opsec Avengers likely spot");
   static final x PART = new x("Opsec Avengers partly checked");
   static final x DONE = new x("Opsec Avengers checked");
   private static final ExecutorService WAVES = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client Opsec Avengers likely spot");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private static CompletableFuture<n.d> waveJob;
   private static int visits;
   private static int waveJobVisit;
   private static long waveAsked;
   static n.d core;
   static final double TELEPORT = 96.0;
   static final double PLAYER_FOUND = 10.0;
   static final int SPAWN_RADIUS = 8;
   static final int HOLLOW_CHUNKS = 4;
   static final int HOLLOW_LOOKS = 200;
   static final int SCATTER_SURE = 12;
   static final double TURN_SETTLE = 0.2;
   static final Map<Integer, Double> seen = new HashMap<>();
   static final Map<Integer, Float> pitches = new HashMap<>();
   private static final Map<Integer, double[]> turns = new HashMap<>();
   private static final Map<m, j.n> oldInfo = new IdentityHashMap<>();
   private static final Map<String, double[]> players = new HashMap<>();
   private static final List<double[]> announced = new ArrayList<>();
   private static final Set<f.c> announcedRects = new HashSet<>();
   private static final Set<String> announcedNames = new HashSet<>();
   static class_2338 spawn;
   static int viewDistance = 10;
   static int simDistance = 5;
   private static class_638 level;
   private static double lastX;
   private static double lastZ;
   private static boolean placed;
   private static boolean running;
   private static boolean clearHeld;
   private static int ticks;
   private static int hollowChunks;
   private static int hollowLooks;
   private static String rateKey = "";
   private static double rateSavedAt;
   private static double keySince;
   static final double VOUCH_SECONDS = 120.0;
   static int switches;
   static int renumbered;
   private static int staleSeen;
   static double speed;
   static double travelled;
   static double fastest;
   static final c heads = new c();
   static boolean donut;
   static String dimension = "";
   static String server = "singleplayer";
   private static double lastTick = Double.NaN;
   private static final double SAME_CHANGE = 5.0;
   private static double joinedAt = Double.NaN;
   private static double switchedAt = Double.NaN;
   private static boolean serverChange;
   static int unnoticed;
   private static dev.uwuclient.o4.o.p goliath;
   private static List<i.l> found = List.of();
   private static double landedAt = Double.NaN;
   private static double landX;
   private static double landZ;
   private static EnumSet<m.l> counting = EnumSet.allOf(m.l.class);

   private y() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(y::tick);
      ClientChunkEvents.CHUNK_LOAD.register(y::hollow);
   }

   static h module() {
      return dev.uwuclient.eb.y.OPSEC_AVENGERS;
   }

   static boolean on() {
      return module().enabled();
   }

   public static double now() {
      return System.nanoTime() / 1.0E9;
   }

   static void world() {
      class_310 var0 = class_310.method_1551();
      double var1 = Double.isNaN(lastTick) ? now() : lastTick;
      if (on() && !Double.isNaN(landedAt) && var1 - landedAt > 5.0) {
         u.visit(var0, goliath, landX, landZ, landedAt, var1, finder, oldInfo);
      }

      landedAt = Double.NaN;
      joinedAt = now();
      switchedAt = Double.NaN;
      serverChange = false;
      unnoticed = 0;
      level = var0.field_1687;
      finder.world(4700.0);
      seen.clear();
      pitches.clear();
      turns.clear();
      players.clear();
      announced.clear();
      announcedRects.clear();
      announcedNames.clear();
      oldInfo.clear();
      found = List.of();
      spawn = null;
      placed = false;
      goliath = null;
      forgetCore();
      rateKey = "";
      hollowChunks = 0;
      hollowLooks = 0;
      heads.clear();
      switches = 0;
      renumbered = 0;
      staleSeen = 0;
      speed = 0.0;
      finder.live.hiddenBelow = Integer.MIN_VALUE;
      b.world();
      FLAGS.clear();
      CORE.clear();
      PART.clear();
      DONE.clear();
   }

   private static void forgetCore() {
      visits++;
      core = null;
      waveAsked = 0L;
   }

   static void serverChange() {
      if (!(now() - joinedAt < 5.0)) {
         serverChange = true;
      }
   }

   static void started() {
      placed = false;
   }

   static void stop() {
      running = false;
      found = List.of();
      forgetCore();
      b.world();
      hide();
      k.reset();
   }

   private static void hide() {
      FLAGS.show(List.of());
      CORE.show(List.of());
      PART.show(List.of());
      DONE.show(List.of());
   }

   private static void visit(class_746 var0, double var1) {
      if (!Double.isNaN(landedAt) && var1 - landedAt > 5.0) {
         u.visit(class_310.method_1551(), goliath, landX, landZ, landedAt, var1, finder, oldInfo);
      }

      finder.visit(var1, var0.method_31476().field_9181, var0.method_31476().field_9180);
      players.clear();
      announced.clear();
      announcedRects.clear();
      announcedNames.clear();
      oldInfo.clear();
      found = List.of();
      landedAt = var1;
      landX = var0.method_23317();
      landZ = var0.method_23321();
      travelled = 0.0;
      fastest = 0.0;
      heads.clear();
      forgetCore();
      b.visit();
      hide();
      k.landed(var1);
   }

   public static double landedAt() {
      return landedAt;
   }

   public static dev.uwuclient.o4.o.p goliath() {
      return goliath;
   }

   public static List<i.l> found() {
      return found;
   }

   public static void clear() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != null) {
         visit(var0.field_1724, now());
      }
   }

   private static void hollow(class_638 var0, class_2818 var1) {
      if (hollowChunks < 4 && hollowLooks < 200 && on() && var0.method_31607() < 0) {
         class_2826[] var2 = var1.method_12006();
         int var3 = var0.method_31602(0);
         if (var3 > 0 && var3 < var2.length && !b.air(var2[var3])) {
            hollowLooks++;

            for (int var4 = var3 - 1; var4 >= 0; var4--) {
               if (b.real(var2[var4])) {
                  return;
               }
            }

            if (++hollowChunks == 4) {
               qo.LOGGER.info("Opsec Avengers: this server hides the ground under Y 0");
            }
         }
      }
   }

   private static void tick(class_310 var0) {
      class_638 var1 = var0.field_1687;
      if (var1 != level) {
         world();
      }

      if (!on()) {
         if (running) {
            stop();
         }
      } else {
         running = true;
         class_746 var2 = var0.field_1724;
         class_634 var3 = var0.method_1562();
         if (var1 != null && var2 != null && var3 != null) {
            h var4 = module();
            double var5 = now();
            lastTick = var5;
            donut = B0.m65(var0);
            dimension = var1.method_27983().method_29177().method_12832();
            class_642 var7 = var0.method_1558();
            server = var7 == null ? "singleplayer" : var7.field_3761;
            distances((M1430)var3);
            double var8 = var2.method_23317() - lastX;
            double var10 = var2.method_23321() - lastZ;
            boolean var12 = var8 * var8 + var10 * var10 > 9216.0;
            speed = var12 ? 0.0 : speed * 0.8 + Math.sqrt(var8 * var8 + var10 * var10) * 20.0 * 0.2;
            if (!var12) {
               travelled = travelled + Math.sqrt(var8 * var8 + var10 * var10);
               fastest = Math.max(fastest, speed);
            }

            lastX = var2.method_23317();
            lastZ = var2.method_23321();
            if (!placed || var12) {
               placed = true;
               visit(var2, var5);
            }

            finder.live.me(var5, var2.method_31476().field_9181, var2.method_31476().field_9180);
            finder.live.feet(var5, var2.method_23317(), var2.method_23321());

            for (m var14 : finder.live.flush(var5)) {
               add(var14);
            }

            finder.live.hiddenBelow = !donut && hollowChunks < 4 ? Integer.MIN_VALUE : 0;
            b.tick(var1, var2, finder.live.hiddenBelow == 0, var5);
            finder.oldMobs.round = donut;
            finder.oldMobs.minAge = var4.minAge.get();
            finder.oldMobs.ignored = y::left;
            kinds(var4);
            pollClearKey(var0, var4);
            dev.uwuclient.o4.o.p var23 = donut ? dev.uwuclient.o4.o.in(dimension, var2.method_23317(), var2.method_23321()) : null;
            String var24 = rateKey(var0, var23);
            boolean var15 = serverChange && var24.equals(rateKey) && !rateKey.isEmpty() && !(var5 - switchedAt < 5.0);
            serverChange = false;
            if (!var24.equals(rateKey) || var15) {
               boolean var16 = !rateKey.isEmpty();
               rateKey = var24;
               goliath = var23;
               double var17 = u.rate(var24);
               boolean var19 = v.plausible(var17) && !var15;
               double var20 = var19 ? var17 : (donut ? 4700.0 : 200.0);
               String var22 = dimension;
               if (var15) {
                  switches++;
                  unnoticed++;
                  finder.server(var20, (var0x, var1x) -> false);
                  renumbered = 0;
                  staleSeen = 0;
                  switchedAt = var5;
               } else if (var16) {
                  switches++;
                  finder.server(var20, (var2x, var3x) -> var23 == null || var23.equals(dev.uwuclient.o4.o.in(var22, var2x, var3x)));
                  renumber(var1, var2, var23, var22, var5);
                  staleSeen = 0;
                  switchedAt = var5;
               } else {
                  finder.counter.prior(var20);
               }

               finder.counter.cautious(var19 ? var17 * 1.5 : 20000.0);
               rateSavedAt = var5;
               keySince = var5;
            }

            if (finder.counter.stale() > staleSeen) {
               finder.drop(m.l.OLD);
               oldInfo.clear();
            }

            staleSeen = finder.counter.stale();
            boolean var25 = finder.numbers.scattered();
            if (var25 && finder.numbers.size() >= 12 && !oldInfo.isEmpty()) {
               finder.drop(m.l.OLD);
               oldInfo.clear();
            }

            double var26 = finder.counter.measured();
            if (!Double.isNaN(var26) && finder.numbers.counted() && finder.counter.measuredSpan() >= 60.0 && var5 - rateSavedAt > 60.0) {
               rateSavedAt = var5;
               u.rate(rateKey, var26);
               u.mark(rateKey, new v.u(var26, finder.counter.newest(), wall(finder.counter.newestTime())));
            }

            if (!finder.counter.vouched() && Double.isNaN(var26) && finder.counter.known() && var5 - keySince < 120.0) {
               double var27 = v.vouched(u.marks(rateKey), finder.counter.newest(), wall(finder.counter.newestTime()));
               if (!Double.isNaN(var27)) {
                  finder.counter.vouch(var27);
               }
            }

            sightings(var0, var2, var5);
            settleTurns(var0, var5);

            for (j.n var29 : finder.oldMobs.judge(var5)) {
               if (var4.oldMobs.enabled() && !var25 && add(var29.evidence())) {
                  oldInfo.put(var29.evidence(), var29);
               }
            }

            if (++ticks % 10 == 0) {
               solve(var0, var2, var4, var5);
            }

            style(var4);
            k.tick(var0, var4, var5);
         }
      }
   }

   private static void renumber(class_638 var0, class_746 var1, dev.uwuclient.o4.o.p var2, String var3, double var4) {
      double var6 = (viewDistance + 1) * 16.0;
      ArrayList<Integer> var8 = new ArrayList();

      for (class_1297 var10 : var0.method_18112()) {
         int var11 = var10.method_5628();
         if (z.numbered(var10)
            && !(Math.abs(var10.method_23317() - var1.method_23317()) > var6)
            && !(Math.abs(var10.method_23321() - var1.method_23321()) > var6)
            && (var2 == null || var2.equals(dev.uwuclient.o4.o.in(var3, var10.method_23317(), var10.method_23321())))) {
            finder.numbers.offer(var11);
            if (var11 > 0 && var11 < 1500000000L) {
               var8.add(var11);
            }
         }
      }

      var8.sort(null);

      for (int var13 : var8) {
         finder.counter.offer(var13, var4, false);
      }

      renumbered = var8.size();
   }

   private static void distances(M1430 var0) {
      int var1 = var0.uwuclient$viewDistance();
      int var2 = var0.uwuclient$simulationDistance();
      if (var1 > 0) {
         viewDistance = var1;
      }

      if (var2 > 0) {
         simDistance = var2;
      }

      finder.live.simDistance = simDistance;
      finder.oldMobs.loadRadius = viewDistance + 1;
      finder.oldMobs.freshRadius = Math.max(2, viewDistance - 1);
   }

   private static void kinds(h var0) {
      for (m.l var4 : (m.l[])((m.l[])EnumValues.values(m.l.class))) {
         boolean var5 = var0.counts(var4);
         if (var5 != counting.contains(var4)) {
            if (var5) {
               counting.add(var4);
            } else {
               counting.remove(var4);
               finder.drop(var4);
            }
         }
      }
   }

   private static void pollClearKey(class_310 var0, h var1) {
      int var2 = var1.clear.key();
      boolean var3 = var2 != -1 && var2 > 0 && var0.field_1755 == null && class_3675.method_15987(var0.method_22683(), var2);
      if (var3 && !clearHeld) {
         clear();
         d.push(var1.name(), "Finds cleared", var1.icon(), false);
      }

      clearHeld = var3;
   }

   static long wall(double var0) {
      return System.currentTimeMillis() - Math.round((now() - var0) * 1000.0);
   }

   private static String rateKey(class_310 var0, dev.uwuclient.o4.o.p var1) {
      if (var1 != null) {
         return "donut/" + var1.label();
      } else {
         class_642 var2 = var0.method_1558();
         String var3 = donut ? "donut" : (var2 == null ? "singleplayer" : var2.field_3761.toLowerCase(Locale.ROOT));
         String var4 = var0.field_1687 == null ? "?" : var0.field_1687.method_27983().method_29177().toString();
         return var3 + "/" + var4;
      }
   }

   static boolean ours(double var0, double var2) {
      class_746 var4 = class_310.method_1551().field_1724;
      if (donut && var4 != null) {
         dev.uwuclient.o4.o.p var5 = dev.uwuclient.o4.o.in(dimension, var4.method_23317(), var4.method_23321());
         return var5 == null || var5.equals(dev.uwuclient.o4.o.in(dimension, var0, var2));
      } else {
         return true;
      }
   }

   static boolean add(m var0) {
      if (var0 != null && module().counts(var0.kind()) && !left(var0.chunkX(), var0.chunkZ())) {
         finder.add(var0);
         return true;
      } else {
         return false;
      }
   }

   static boolean left(int var0, int var1) {
      class_2338 var2 = spawn;
      return module().ignoreSpawn.enabled()
         && var2 != null
         && Math.max(Math.abs(var0 - (var2.method_10263() >> 4)), Math.abs(var1 - (var2.method_10260() >> 4))) <= 8;
   }

   private static void sightings(class_310 var0, class_746 var1, double var2) {
      if (module().players.enabled() && var0.field_1687 != null) {
         ArrayList var4 = new ArrayList();

         for (class_742 var6 : var0.field_1687.method_18456()) {
            if (var6 != var1 && !var6.method_7325()) {
               String var7 = var6.method_5477().getString();
               double[] var8 = players.computeIfAbsent(var7, var2x -> new double[]{var2, var2});
               var8[1] = var2;
               double var9 = var2 - var8[0];
               if (!(var9 < 3.0) && !left(var6.method_31476().field_9181, var6.method_31476().field_9180)) {
                  double var11 = var9 >= 10.0 ? 6.0 : 3.0;
                  var4.add(
                     new m(
                        m.l.PLAYER,
                        (int)Math.floor(var6.method_23317()),
                        (int)Math.floor(var6.method_23318()),
                        (int)Math.floor(var6.method_23321()),
                        0,
                        var11,
                        var2,
                        var7
                     )
                  );
               }
            }
         }

         players.values().removeIf(var2x -> var2 - var2x[1] > 5.0);
         finder.replace(m.l.PLAYER, var4);
      } else {
         players.clear();
      }
   }

   static void turned(class_1308 var0, float var1) {
      turns.put(var0.method_5628(), new double[]{var1, now()});
   }

   static void forgetMob(int var0) {
      turns.remove(var0);
      pitches.remove(var0);
   }

   private static void settleTurns(class_310 var0, double var1) {
      if (!turns.isEmpty()) {
         Iterator var3 = turns.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            if (!(var1 - ((double[])var4.getValue())[1] < 0.2)) {
               var3.remove();
               if (var0.field_1687 != null && var0.field_1687.method_8469((Integer)var4.getKey()) instanceof class_1308 var5 && var5.method_5805()) {
                  gaze(var5, (float)((double[])var4.getValue())[0]);
               }
            }
         }
      }
   }

   private static void gaze(class_1308 var0, float var1) {
      class_310 var2 = class_310.method_1551();
      Double var3 = seen.get(var0.method_5628());
      double var4 = now();
      Float var6 = pitches.get(var0.method_5628());
      if (var6 != null && !(Math.abs(var6) < 0.7)) {
         if (var2.field_1687 != null && var2.field_1724 != null && var3 != null && !(var4 - var3 < 1.0)) {
            double var7 = var0.method_23317();
            double var9 = var0.method_23320();
            double var11 = var0.method_23321();
            double var13 = Math.toRadians(var1);
            double var15 = -Math.sin(var13);
            double var17 = Math.cos(var13);
            class_238 var19 = new class_238(var7 - 9.5, var9 - 6.0, var11 - 9.5, var7 + 9.5, var9 + 6.0, var11 + 9.5);

            for (class_1297 var21 : var2.field_1687.method_8333(var0, var19, var0x -> var0x instanceof class_1309 && var0x.method_5805())) {
               double var22 = var21.method_23317() - var7;
               double var24 = var21.method_23321() - var11;
               double var26 = var22 * var15 + var24 * var17;
               if (!(var26 < 0.3) && !(var26 > 9.5)) {
                  double var28 = Math.abs(var22 * var17 - var24 * var15);
                  if (var28 < 1.1 + var21.method_17681() / 2.0) {
                     finder.gaze.forget(var0.method_5628());
                     return;
                  }
               }
            }

            add(finder.gaze.look(var0.method_5628(), var7, var9, var11, var1, var6, var4));
         }
      } else {
         finder.gaze.forget(var0.method_5628());
      }
   }

   static void clue(class_1297 var0, int var1, class_1299<?> var2, double var3) {
      class_310 var5 = class_310.method_1551();
      if (var5.field_1724 != null && var1 != var5.field_1724.method_5628() && !(var5.field_1724.method_5739(var0) < 24.0)) {
         class_1297 var6 = var1 > 0 ? z.known(var1) : null;
         if (var6 == null) {
            boolean var7 = var2 == class_1299.field_6082
               || var2 == class_1299.field_6133
               || var2 == class_1299.field_6064
               || var2 == class_1299.field_6103
               || var2 == class_1299.field_47243;
            boolean var8 = var7 && var1 != 0 || var1 >= 1500000000L && !finder.numbers.scattered();
            add(
               new m(
                  m.l.CLUE,
                  (int)Math.floor(var0.method_23317()),
                  (int)Math.floor(var0.method_23318()),
                  (int)Math.floor(var0.method_23321()),
                  var8 ? 2 : 3,
                  var8 ? 3.0 : 1.5,
                  var3,
                  z.name(var2)
               )
            );
         }
      }
   }

   static void hidden(double var0, double var2, double var4, String var6) {
      add(new m(m.l.HIDDEN, (int)Math.floor(var0), (int)Math.floor(var2), (int)Math.floor(var4), 0, 4.0, now(), var6));
   }

   private static void solve(class_310 var0, class_746 var1, h var2, double var3) {
      List<i.l> var5 = finder.solve(var2.threshold());
      found = var5;
      ArrayList var6 = new ArrayList();

      for (i.l var8 : var5) {
         if (var8.flagged()) {
            var6.addAll(var8.spot().rects());
            announce(var0, var2, var8);
         }
      }

      o.h var9 = b.split(var6);
      show(FLAGS, var9.open());
      show(PART, var9.part());
      show(DONE, var9.done());
      likelySpot(var2, var5, var3);
   }

   private static void show(x var0, List<f.c> var1) {
      ArrayList var2 = new ArrayList(var1.size());

      for (f.c var4 : var1) {
         var2.add(new dev.uwuclient.q.s.t(var4.minX(), var4.minZ(), var4.maxX(), var4.maxZ()));
      }

      var0.show(var2);
   }

   private static void likelySpot(h var0, List<i.l> var1, double var2) {
      if (waveJob != null && waveJob.isDone()) {
         n.d var4 = waveJob.getNow(null);
         if (waveJobVisit == visits) {
            core = var4;
         }

         waveJob = null;
      }

      i.l var18 = null;
      List<n.g> var5 = List.of();
      if (var0.likelySpot.enabled() && var0.oldMobs.enabled()) {
         for (i.l var7 : var1) {
            if (var7.flagged()) {
               ArrayList var8 = new ArrayList();

               for (m var10 : var7.evidence()) {
                  j.n var11 = var10.kind() == m.l.OLD ? oldInfo.get(var10) : null;
                  if (var11 != null) {
                     var8.add(new n.g(var10.x(), var10.z(), var11.id()));
                  }
               }

               if (var8.size() > var5.size()) {
                  var5 = var8;
                  var18 = var7;
               }
            }
         }
      }

      if (var18 != null && var5.size() >= 12) {
         long var19 = var5.size();

         for (n.g var23 : var5) {
            var19 = var19 * 31L + var23.id();
         }

         if (var19 != waveAsked && waveJob == null) {
            waveAsked = var19;
            waveJobVisit = visits;
            List var21 = List.copyOf((Collection)var5);
            double var24 = finder.counter.rate(var2);
            int var27 = finder.oldMobs.loadRadius;
            boolean var12 = finder.oldMobs.round;
            waveJob = CompletableFuture.<n.d>supplyAsync(() -> n.find(var21, var24, var27, var12), WAVES).exceptionally(var0x -> {
               qo.LOGGER.warn("Opsec Avengers: the likely spot could not be worked out: {}", var0x.toString());
               return null;
            });
         }

         n.d var22 = core;
         ArrayList var25 = new ArrayList();
         if (var22 != null) {
            for (f.c var28 : var22.rects()) {
               for (f.c var13 : var18.spot().rects()) {
                  int var14 = Math.max(var28.minX(), var13.minX());
                  int var15 = Math.min(var28.maxX(), var13.maxX());
                  int var16 = Math.max(var28.minZ(), var13.minZ());
                  int var17 = Math.min(var28.maxZ(), var13.maxZ());
                  if (var14 <= var15 && var16 <= var17) {
                     var25.add(new f.c(var14, var16, var15, var17));
                  }
               }
            }
         }

         show(CORE, b.split(var25).open());
      } else {
         core = null;
         CORE.show(List.of());
      }
   }

   private static void announce(class_310 var0, h var1, i.l var2) {
      double var3 = var2.x();
      double var5 = var2.z();
      boolean var7 = announcedNames.contains(var2.summary());

      for (double[] var9 : announced) {
         var7 |= Math.hypot(var9[0] - var3, var9[1] - var5) < 96.0;
      }

      for (f.c var14 : var2.spot().rects()) {
         for (f.c var11 : announcedRects) {
            var7 |= var14.minX() <= var11.maxX() + 1
               && var11.minX() <= var14.maxX() + 1
               && var14.minZ() <= var11.maxZ() + 1
               && var11.minZ() <= var14.maxZ() + 1;
         }
      }

      if (announcedRects.size() < 4096) {
         announcedRects.addAll(var2.spot().rects());
      }

      if (!var7) {
         announced.add(new double[]{var3, var5});

         for (m var15 : var2.evidence()) {
            if (var15.kind() == m.l.PLAYER && var15.note().equals(var2.summary())) {
               announcedNames.add(var2.summary());
            }
         }

         k.flagged(var1);
         u.flag(var0, goliath, var2, landX, landZ, now() - landedAt, finder, oldInfo);
         if (qo.DEV) {
            qo.LOGGER
               .info(
                  "Opsec Avengers: flag at {} {} ({}, weight {})",
                  new Object[]{Math.round(var3), Math.round(var5), var2.summary(), String.format(Locale.ROOT, "%.1f", var2.weight())}
               );
         } else {
            qo.LOGGER.info("Opsec Avengers: area flagged at {} {}", Math.round(var3), Math.round(var5));
         }
      }
   }

   private static void style(h var0) {
      dev.uwuclient.k.t var1 = dev.uwuclient.eb.y.SUS_CHUNK_FINDER;
      boolean var2 = var0.sameLook.enabled();
      dev.uwuclient.et.s var3 = var2
         ? dev.uwuclient.et.s.resolve(var1.palette.get(), var1.color.argb())
         : dev.uwuclient.et.s.resolve(var0.palette.get(), var0.color.argb());
      dev.uwuclient.q.b var4 = FLAGS.style();
      boolean var5 = var2 ? var1.style.is("Flat") : var0.style.is("Flat");
      var4.mode = var5 ? dev.uwuclient.q.b.d.FLAT : dev.uwuclient.q.b.d.TERRAIN;
      var4.palette(var3.first, var3.second, var3.accent);
      var4.fill = (var2 ? var1.fill : var0.fill).floatValue();
      var4.glow = (var2 ? var1.glow : var0.glow).floatValue();
      var4.roundness = (var2 ? var1.roundness : var0.roundness).floatValue() * 0.9F;
      var4.throughWalls = (var2 ? var1.walls : var0.walls).enabled();
      var4.labels = false;
      var4.title = "Suspect area";
      var4.icon = var0.icon();
      dev.uwuclient.q.b var6 = CORE.style();
      var6.mode = var4.mode;
      var6.palette(var3.first, var3.second, var3.accent);
      var6.fill = Math.min(0.75F, var4.fill + 0.25F);
      var6.glow = Math.min(1.0F, var4.glow + 0.2F);
      var6.roundness = var4.roundness;
      var6.rim = 0.24F;
      var6.throughWalls = var4.throughWalls;
      var6.labels = false;
      var6.title = "Likely spot";
      var6.icon = var0.icon();
      dev.uwuclient.et.s var7 = dev.uwuclient.et.s.resolve("Custom", var0.checkedColor.argb());

      for (x var9 : List.of(PART, DONE)) {
         boolean var10 = var9 == DONE;
         dev.uwuclient.q.b var11 = var9.style();
         var11.mode = var4.mode;
         var11.palette(var7.first, var7.second, var7.accent);
         var11.fill = Math.clamp(var4.fill + 0.15F, 0.25F, 0.6F) * (var10 ? 1.0F : 0.4F);
         var11.glow = var10 ? var4.glow : var4.glow * 0.5F;
         var11.roundness = var4.roundness;
         var11.throughWalls = var4.throughWalls;
         var11.labels = false;
         var11.title = "Checked";
         var11.icon = var0.icon();
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "clear":
            clear();
            break;
         case "ground":
            qo.LOGGER
               .info(
                  "Opsec Avengers: hollow chunks {}, hidden below {}, checked {}", new Object[]{hollowChunks, finder.live.hiddenBelow, describe(b.checked())}
               );
            break;
         case "wave":
            wave();
            break;
         case "reveal":
         case "hide":
            b.reveal(Integer.parseInt(var1[1]), Integer.parseInt(var1[2]), var1[0].equals("reveal"));
            break;
         case "ball":
            b.ball(Integer.parseInt(var1[1]));
            break;
         default:
            v var4 = finder.counter;
            qo.LOGGER
               .info(
                  "Opsec Avengers [{}]: chunks {}, counter {} ({} /s{}, ages at {} /s, jumps {} stale {}, switches {} unnoticed {}), sim {} view {}, hidden below {}, old judged {} old {} waiting {} young {}, live {} masked {} kept {} bursts {}, gaze crossings {}, evidence {}, travelled {}, found {}, likely spot {}, rtp {}, numbers {} ({} of {} paired, {} high), heads {}",
                  new Object[]{
                     var1[0],
                     finder.book.size(),
                     var4.newest(),
                     String.format(Locale.ROOT, "%.0f", var4.rate(now())),
                     Double.isNaN(var4.measured()) ? (var4.vouched() ? ", vouched" : ", prior") : "",
                     String.format(Locale.ROOT, "%.0f", var4.ageRate(now())),
                     var4.jumps(),
                     var4.stale(),
                     switches,
                     unnoticed,
                     simDistance,
                     viewDistance,
                     finder.live.hiddenBelow == Integer.MIN_VALUE ? "-" : finder.live.hiddenBelow,
                     finder.oldMobs.judged(),
                     finder.oldMobs.oldCount(),
                     finder.oldMobs.waiting(),
                     finder.oldMobs.young(),
                     finder.live.events(),
                     finder.live.masked(),
                     finder.live.samples().size(),
                     finder.live.bursts(),
                     finder.gaze.crossings(),
                     finder.evidence().size(),
                     Math.round(travelled),
                     describe(found),
                     describe(core),
                     k.describe(),
                     finder.numbers.verdict(),
                     finder.numbers.paired(),
                     finder.numbers.size(),
                     finder.numbers.high(),
                     Arrays.toString(heads.counts())
                  }
               );
      }
   }

   private static void wave() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (var0 != null) {
         int var1 = var0.method_31476().field_9181 + 3;
         int var2 = var0.method_31476().field_9180 + 4;
         Random var3 = new Random(11L);
         double var4 = now();
         int var6 = 0;

         for (int var7 = 0; var7 < 36; var7++) {
            double var8 = var1 + 0.5 + (var3.nextDouble() - 0.5) * 12.0;
            double var10 = var2 + 0.5 + (var3.nextDouble() - 0.5) * 12.0;
            double var12 = Math.hypot(var8 - var1 - 0.5, var10 - var2 - 0.5);
            long var14 = 1000L + Math.round(40.0 * var12 * var12 + var3.nextGaussian() * 150.0);
            m var16 = new m(m.l.OLD, (int)Math.floor(var8 * 16.0), 64, (int)Math.floor(var10 * 16.0), finder.oldMobs.loadRadius, 4.9, var4, "cow · 5.0 h");
            finder.numbers.offer((int)var14);
            if (add(var16)) {
               oldInfo.put(var16, new j.n(var16, (int)var14, 5000000L, 18000.0, 0, false));
               var6++;
            }
         }

         qo.LOGGER
            .info("Opsec Avengers: made-up wave of {} old mobs round chunk {}, {} (block {}, {})", new Object[]{var6, var1, var2, var1 * 16 + 8, var2 * 16 + 8});
      }
   }

   private static String describe(o var0) {
      if (var0 == null) {
         return b.describe();
      } else {
         ArrayList var1 = new ArrayList();
         found.stream().filter(i.l::flagged).forEach(var1x -> var1.addAll(var1x.spot().rects()));
         o.h var2 = b.split(var1);
         StringBuilder var3 = new StringBuilder();

         for (o.t var5 : var0.shows()) {
            var3.append(" [layer ")
               .append(var5.layer)
               .append(": ")
               .append(var5.chunks)
               .append(" chunks ")
               .append(var5.near)
               .append("..")
               .append(var5.far)
               .append(" from Y ")
               .append(var5.y)
               .append(']');
         }

         StringBuilder var7 = new StringBuilder();

         for (o.e var6 : var0.sights()) {
            var7.append(" [")
               .append(var6.natural() ? "world" : "PLACED")
               .append(' ')
               .append(var6.x())
               .append(',')
               .append(var6.z())
               .append(" layer ")
               .append(var6.layer())
               .append(": ")
               .append(var6.what())
               .append(", ")
               .append(var6.distance())
               .append(" away, ")
               .append(var6.blocks())
               .append(" blocks]");
         }

         for (q.y var10 : b.reveals().moments()) {
            var3.append(
               String.format(
                  Locale.ROOT,
                  " {eye Y %.1f: %d updates, %d appeared within %d..%d..%d blocks, %d vanished}",
                  var10.y,
                  var10.updates,
                  var10.appeared,
                  var10.within(0.0),
                  var10.within(0.5),
                  var10.within(1.0),
                  var10.vanished
               )
            );
         }

         return b.describe()
            + "; the area "
            + var2.openChunks()
            + " open "
            + var2.partChunks()
            + " in part "
            + var2.doneChunks()
            + " done; shown"
            + var3
            + "; standing there"
            + var7;
      }
   }

   private static String describe(n.d var0) {
      return var0 == null
         ? "none"
         : "@"
            + (var0.bestX() * 16 + 8)
            + ","
            + (var0.bestZ() * 16 + 8)
            + " "
            + var0.cells()
            + " chunks rho "
            + String.format(Locale.ROOT, "%.3f", var0.rho())
            + " from "
            + var0.mobs()
            + " mobs ("
            + var0.firstId()
            + ".."
            + var0.lastId()
            + ")";
   }

   private static String describe(List<i.l> var0) {
      StringBuilder var1 = new StringBuilder("[");

      for (i.l var3 : var0) {
         if (var1.length() > 1) {
            var1.append(", ");
         }

         var1.append(var3.flagged() ? "FLAG " : "weak ")
            .append(var3.summary())
            .append(" @")
            .append(Math.round(var3.x()))
            .append(',')
            .append(Math.round(var3.z()))
            .append(" w")
            .append(String.format(Locale.ROOT, "%.1f", var3.weight()));
      }

      return var1.append(']').toString();
   }
}