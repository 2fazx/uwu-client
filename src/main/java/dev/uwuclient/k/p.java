package dev.uwuclient.k;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.q.s;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.LongPredicate;
import it.unimi.dsi.fastutil.longs.Long2LongMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_6606;

public final class p {
   private static final int SECTIONS_PER_TICK = 16;
   private static final long SCAN_BUDGET_NANOS = 1500000L;
   private static final int ANALYZE_INTERVAL_TICKS = 10;
   private static final int PLANTS_INTERVAL_TICKS = 20;
   private static final int GEODE_Y_MIN = -64;
   private static final int GEODE_Y_MAX = 64;
   private static final int DEEP_ONLY_Y_MAX = 15;
   private static final int KEEP_MARGIN_CHUNKS = 6;
   private static final int SETTLE_TICKS = 5;
   private static final int REREAD_TICKS = 600;
   private static final int CONFIRM_TICKS = 40;
   private static final int SAME_GEODE = 6;
   private static final int SAME_SPOT = 2;
   private static final int STEADY_TICKS = 60;
   private static final int ANNOUNCED_REACH = 4;
   private static final int SMALLEST_PLANT_RADIUS = 3;
   private static final int LARGEST_PLANT_RADIUS = 10;
   private static final double CLEAR_SPOT = 3.0;
   private static final int EMPTY_SAMPLE = 4;
   private static final double EMPTY_SHARE = 0.6;
   private static final int MAX_PENDING = 4096;
   private static final int MAX_MARKS_PER_GEODE = 400;
   private static final long[] NO_MARKS = new long[0];
   static final dev.uwuclient.q.x HIGHLIGHT = new dev.uwuclient.q.x("Sus Chunk Finder");
   static final dev.uwuclient.q.x STRONG = new dev.uwuclient.q.x("Sus Chunk Finder: strong");
   static final b PLAIN = new b();
   private static boolean plain;
   private static List<dev.uwuclient.k.z.q> plainPlaces = List.of();
   private static List<dev.uwuclient.k.z.q> minedPlaces = List.of();
   private static Long2LongOpenHashMap placeSince = new Long2LongOpenHashMap();
   private static Long2LongOpenHashMap minedSince = new Long2LongOpenHashMap();
   private static int tracerColor = -6071041;
   private static final Long2LongOpenHashMap readAt = new Long2LongOpenHashMap();
   private static final Map<Long, h.x> readings = new HashMap<>();
   private static final Map<Long, x.p> plants = new HashMap<>();
   private static final LongOpenHashSet signs = new LongOpenHashSet();
   private static final LongOpenHashSet pinned = new LongOpenHashSet();
   private static final Long2LongOpenHashMap litSince = new Long2LongOpenHashMap();
   private static final LongOpenHashSet hotChunks = new LongOpenHashSet();
   private static final ArrayDeque<Long> pending = new ArrayDeque<>();
   private static final LongOpenHashSet pendingSet = new LongOpenHashSet();
   private static final List<p.z> tracks = new ArrayList<>();
   private static List<p.d> stands = new ArrayList<>();
   private static final LongOpenHashSet announcedSigns = new LongOpenHashSet();
   private static final LongArrayList announcedSpots = new LongArrayList();
   private static final LongArrayList announcedStrong = new LongArrayList();
   private static Long2LongOpenHashMap strongSince = new Long2LongOpenHashMap();
   private static y.l result = new y.l(List.of(), 0);
   private static boolean demanded;
   private static String worldKey = "";
   private static long tick;
   private static int scanCursor;
   private static int tickCounter;
   private static long plantsWeighed;
   private static p.m analyzed;
   private static int autoRadius = -1;
   private static boolean analysisDirty = true;
   private static boolean plantsDirty = true;
   private static boolean running;

   private p() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(p::tick);
      ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1) -> {
         if (running && (dev.uwuclient.eb.y.SUS_CHUNK_FINDER.enabled() || demanded)) {
            onChunkLoad(var1.method_12004());
         }
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> litSince.remove(var1.method_12004().method_8324()));
   }

   public static void lookFor(boolean var0) {
      if (demanded && !var0 && !dev.uwuclient.eb.y.SUS_CHUNK_FINDER.enabled()) {
         stop();
      }

      demanded = var0;
   }

   public static List<y.q> areas() {
      return result.areas();
   }

   public static boolean reading() {
      return running && plain && PLAIN.waiting() > 0;
   }

   static void stop() {
      running = false;
      reset();
      HIGHLIGHT.show(List.of());
      HIGHLIGHT.markers(NO_MARKS);
      STRONG.show(List.of());
      dev.uwuclient.c.g.show(List.of());
   }

   public static void chunkCame(int var0, int var1, class_6606 var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (running && plain && var3 != null) {
         PLAIN.chunkCame(var3, var0, var1, var2);
      }
   }

   public static void lightCame(int var0, int var1, class_6606 var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (running && plain && var3 != null) {
         PLAIN.lightCame(var3, var0, var1, var2);
      }
   }

   public static void blockChanged(class_2338 var0, class_2680 var1, class_2680 var2) {
      if (running && plain) {
         PLAIN.blockChanged(var0, var1, var2);
      }
   }

   public static int tracerColor() {
      return tracerColor;
   }

   private static void reset() {
      PLAIN.stop();
      plainPlaces = List.of();
      minedPlaces = List.of();
      placeSince.clear();
      minedSince.clear();
      forgetReadings();
      litSince.clear();
      signs.clear();
      pinned.clear();
      pending.clear();
      pendingSet.clear();
      announcedSigns.clear();
      announcedSpots.clear();
      announcedStrong.clear();
      strongSince.clear();
      result = new y.l(List.of(), 0);
      tickCounter = 0;
      analyzed = null;
      autoRadius = -1;
   }

   private static void forgetReadings() {
      readAt.clear();
      readings.clear();
      plants.clear();
      hotChunks.clear();
      tracks.clear();
      stands.clear();
      scanCursor = 0;
      analysisDirty = true;
      plantsDirty = true;
   }

   private static void tick(class_310 var0) {
      t var1 = dev.uwuclient.eb.y.SUS_CHUNK_FINDER;
      style(var1);
      if ((var1.enabled() || demanded) && var0.field_1687 != null && var0.field_1724 != null) {
         tick++;
         if (!running) {
            running = true;
            reset();
            worldKey = "";
         }

         String var2 = var0.field_1687.method_27983().method_29177().toString();
         if (!var2.equals(worldKey)) {
            worldKey = var2;
            reset();
            HIGHLIGHT.clear();
            STRONG.clear();
            dev.uwuclient.c.g.clear();
         }

         if (plain == var1.smart()) {
            plain = !plain;
            reset();
            HIGHLIGHT.markers(NO_MARKS);
         }

         if (plain) {
            tickPlain(var0, var1);
         } else {
            p.m var3 = p.m.of(var1);
            if (analyzed != null && !var3.equals(analyzed)) {
               change(var3, analyzed);
            }

            analyzed = var3;
            scanChunks(var0, var0.field_1687, var3);
            if (++tickCounter >= 10) {
               tickCounter = 0;
               forgetFar(var0);
               if (plantsDirty && tick - plantsWeighed >= 20L) {
                  plantsWeighed = tick;
                  plantsDirty = false;
                  weighPlants(var3);
               }

               for (p.d var5 : stands) {
                  if (!var5.confirmed && tick - var5.since >= 40L) {
                     var5.confirmed = true;
                     analysisDirty = true;
                  }
               }

               if (analysisDirty) {
                  analysisDirty = false;
                  analyze(var0.field_1687, var1, var3);
               }

               announceSteady(var1);
               boolean var10 = var1.strong.enabled();
               boolean var11 = var1.enabled();
               HIGHLIGHT.show(!var11 ? List.of() : (var10 ? result.regions(false) : result.regions()));
               STRONG.show(var11 && var10 ? result.regions(true) : List.of());
               ArrayList var6 = new ArrayList();
               if (var11 && var1.tracers.enabled()) {
                  for (y.q var8 : result.areas()) {
                     s.t var9 = var8.rects().getFirst();
                     var6.add(new dev.uwuclient.c.g.q((var9.minX() + var9.maxX() + 1) * 8.0, (var9.minZ() + var9.maxZ() + 1) * 8.0));
                  }
               }

               dev.uwuclient.c.g.show(var6);
               HIGHLIGHT.markers(var11 && var1.crystals.enabled() ? marks() : NO_MARKS);
            }
         }
      }
   }

   private static void tickPlain(class_310 var0, t var1) {
      b.w var2 = var1.plain();
      boolean var3 = PLAIN.tick(var0, var2);
      if (var3) {
         plainPlaces = dev.uwuclient.k.z.places(PLAIN.shown());
         minedPlaces = dev.uwuclient.k.z.places(PLAIN.mined());
         placeSince = since(plainPlaces, placeSince);
         minedSince = since(minedPlaces, minedSince);
         ArrayList var4 = new ArrayList();
         plainPlaces.forEach(var1x -> var4.add(new y.q(var1x.rects(), PLAIN.sources(var1x))));
         minedPlaces.forEach(var1x -> var4.add(new y.q(var1x.rects(), y.i.EMPTIED.bit())));
         result = new y.l(List.copyOf(var4), var2.reach());
      }

      boolean var7 = ++tickCounter >= 10;
      if (var3 || var7) {
         boolean var5 = var1.enabled();
         HIGHLIGHT.show(var5 ? b.rects(PLAIN.shown()) : List.of());
         STRONG.show(var5 ? b.rects(PLAIN.mined()) : List.of());
         ArrayList var6 = new ArrayList();
         if (var5 && var1.tracers.enabled()) {
            plainPlaces.forEach(var1x -> var6.add(new dev.uwuclient.c.g.q(var1x.x(), var1x.z())));
            minedPlaces.forEach(var1x -> var6.add(new dev.uwuclient.c.g.q(var1x.x(), var1x.z())));
         }

         dev.uwuclient.c.g.show(var6);
      }

      if (var7) {
         tickCounter = 0;
         LongPredicate var8 = far(var0);
         announcedSpots.removeIf(var8);
         announcedStrong.removeIf(var8);
         announceSteady(var1, minedSince, announcedStrong, "Mined geode at ");
         announceSteady(var1, placeSince, announcedSpots, "Sus chunk at ");
      }
   }

   private static Long2LongOpenHashMap since(List<dev.uwuclient.k.z.q> var0, Long2LongOpenHashMap var1) {
      Long2LongOpenHashMap var2 = new Long2LongOpenHashMap();

      for (dev.uwuclient.k.z.q var4 : var0) {
         long var5 = y.key(dev.uwuclient.k.z.x(var4.middle()), dev.uwuclient.k.z.z(var4.middle()));
         var2.put(var5, var1.getOrDefault(var5, tick));
      }

      return var2;
   }

   private static void announceSteady(t var0, Long2LongOpenHashMap var1, LongArrayList var2, String var3) {
      ObjectIterator var4 = var1.long2LongEntrySet().iterator();

      while (var4.hasNext()) {
         Entry var5 = (Entry)var4.next();
         long var6 = var5.getLongKey();
         if (tick - var5.getLongValue() >= 60L && fresh(var2, var6)) {
            toast(var0, var3, (y.keyX(var6) << 4) + 8, (y.keyZ(var6) << 4) + 8);
         }
      }
   }

   private static void change(p.m var0, p.m var1) {
      if (!var0.reads(var1)) {
         forgetReadings();
      } else if (var0.threshold != var1.threshold) {
         tracks.clear();
         readAt.clear();
      }

      if (var0.auto != var1.auto || var0.radius != var1.radius) {
         autoRadius = -1;
      }

      analysisDirty = true;
      plantsDirty = true;
   }

   private static void style(t var0) {
      dev.uwuclient.et.s var1 = dev.uwuclient.et.s.resolve(var0.palette.get(), var0.color.argb());
      dev.uwuclient.q.b var2 = HIGHLIGHT.style();
      var2.mode = var0.style.is("Flat") ? dev.uwuclient.q.b.d.FLAT : dev.uwuclient.q.b.d.TERRAIN;
      var2.palette(var1.first, var1.second, var1.accent);
      var2.fill = var0.fill.floatValue();
      var2.glow = var0.glow.floatValue();
      var2.roundness = var0.roundness.floatValue() * 0.9F;
      var2.throughWalls = var0.walls.enabled();
      var2.labels = var0.labels.enabled();
      var2.title = "Suspect area";
      var2.icon = "radar";
      tracerColor = 0xFF000000 | var1.accent & 16777215;
      dev.uwuclient.q.b var3 = STRONG.style();
      var3.mode = var2.mode;
      var3.palette(var1.first, var1.second, var1.accent);
      var3.fill = Math.min(1.0F, var2.fill + 0.25F);
      var3.glow = Math.min(1.0F, var2.glow + 0.2F);
      var3.roundness = var2.roundness;
      var3.throughWalls = var2.throughWalls;
      var3.labels = var2.labels;
      var3.title = var0.smart() ? "Strong match" : "Mined geode";
      var3.icon = "crosshair";
   }

   private static int scanRadius(class_310 var0) {
      return Math.max(2, var0.field_1690.method_38521());
   }

   private static void onChunkLoad(class_1923 var0) {
      for (int var1 = -1; var1 <= 1; var1++) {
         for (int var2 = -1; var2 <= 1; var2++) {
            long var3 = class_1923.method_8331(var0.field_9181 + var1, var0.field_9180 + var2);
            if (pending.size() < 4096 && pendingSet.add(var3)) {
               pending.addLast(var3);
            }
         }
      }
   }

   private static boolean settled(class_638 var0, long var1) {
      int var3 = class_1923.method_8325(var1);
      int var4 = class_1923.method_8332(var1);
      if (var0.method_2935().method_12126(var3, var4, false) == null || !var0.method_22336().method_62874(class_4076.method_51687(var3, var4))) {
         litSince.remove(var1);
         return false;
      } else if (!litSince.containsKey(var1)) {
         litSince.put(var1, tick);
         return false;
      } else {
         return tick - litSince.get(var1) >= 5L;
      }
   }

   private static void scanChunks(class_310 var0, class_638 var1, p.m var2) {
      k var3 = new k(var1, var1x -> settled(var1, var1x));
      int var4 = 16;
      long var5 = System.nanoTime() + 1500000L;

      for (int var7 = pending.size(); var7 > 0 && var4 > 0 && System.nanoTime() < var5; var7--) {
         long var8 = pending.pollFirst();
         if (var1.method_2935().method_12126(class_1923.method_8325(var8), class_1923.method_8332(var8), false) == null) {
            pendingSet.remove(var8);
         } else if (!settled(var1, var8)) {
            pending.addLast(var8);
         } else {
            pendingSet.remove(var8);
            var4 -= read(var1, var3, var8, var2);
         }
      }

      class_1923 var15 = var0.field_1724.method_31476();
      int var16 = scanRadius(var0);
      int var9 = var16 * 2 + 1;
      int var10 = var9 * var9;

      for (int var11 = 0; var4 > 0 && var11 < var10 && System.nanoTime() < var5; var11++) {
         int var12 = scanCursor % var10;
         scanCursor = (scanCursor + 1) % var10;
         long var13 = class_1923.method_8331(var15.field_9181 + var12 % var9 - var16, var15.field_9180 + var12 / var9 - var16);
         if (due(var13) && settled(var1, var13)) {
            var4 -= read(var1, var3, var13, var2);
         }
      }
   }

   private static boolean due(long var0) {
      if (!readAt.containsKey(var0)) {
         return true;
      } else {
         h.x var2 = readings.get(var0);
         return tick - readAt.get(var0) >= ((var2 == null || var2.complete()) && !hotChunks.contains(var0) ? 600 : 40);
      }
   }

   private static int read(class_638 var0, k var1, long var2, p.m var4) {
      int var5 = class_1923.method_8325(var2);
      int var6 = class_1923.method_8332(var2);
      class_2818 var7 = var0.method_2935().method_12126(var5, var6, false);
      if (var7 != null && !var7.method_12223()) {
         readAt.put(var2, tick);
         int var8 = 0;
         if (var4.geodes) {
            h.x var9 = h.read(var0, var1, var5, var6, -64, var4.yMax, tick);
            h.x var10 = readings.put(var2, var9);
            analysisDirty = analysisDirty | (hotChunks.contains(var2) || (var10 == null ? !var9.empty() : !var9.same(var10)));
            var8 += var9.cost();
         }

         if (var4.plants) {
            l.p var11 = l.read(var7);
            plantsDirty = plantsDirty | !var11.counts().equals(plants.put(var2, var11.counts()));
            var8 += var11.cost();
         }

         if (!signs.contains(var2)) {
            dev.uwuclient.k.d.p var12 = dev.uwuclient.k.d.scan(var7, var0.method_31607());
            if (var12.any()) {
               signs.add(var2);
               if (var12.built() > 0) {
                  pinned.add(var2);
               }

               analysisDirty = true;
               var8++;
            }
         }

         return Math.max(1, var8);
      } else {
         return 1;
      }
   }

   private static LongPredicate far(class_310 var0) {
      class_1923 var1 = var0.field_1724.method_31476();
      int var2 = scanRadius(var0) + 6;
      return var2x -> Math.max(Math.abs(class_1923.method_8325(var2x) - var1.field_9181), Math.abs(class_1923.method_8332(var2x) - var1.field_9180)) > var2;
   }

   private static void forgetFar(class_310 var0) {
      LongPredicate var1 = far(var0);
      LongIterator var2 = readAt.keySet().iterator();

      while (var2.hasNext()) {
         long var3 = var2.nextLong();
         if (var1.test(var3)) {
            var2.remove();
            h.x var5 = readings.remove(var3);
            analysisDirty = analysisDirty | (var5 != null && !var5.empty());
            x.p var6 = plants.remove(var3);
            plantsDirty = plantsDirty | (var6 != null && var6.any());
         }
      }

      analysisDirty = analysisDirty | signs.removeIf(var1);
      analysisDirty = analysisDirty | tracks.removeIf(var1x -> var1.test(y.key(var1x.x >> 4, var1x.z >> 4)));
      pinned.removeIf(var1);
      announcedSigns.removeIf(var1);
      announcedSpots.removeIf(var1);
      announcedStrong.removeIf(var1);
   }

   private static void weighPlants(p.m var0) {
      int var1 = var0.auto ? Math.min(3, var0.radius) : var0.radius;
      int var2 = var0.auto ? Math.max(10, var0.radius) : var0.radius;
      List<x.f> var3 = var0.plants ? x.spots(plants, var0.radius, var1, var2, var0.plantBar, var0.kinds) : List.of();
      ArrayList var4 = new ArrayList(var3.size());

      for (x.f var6 : var3) {
         p.d var7 = null;

         for (p.d var9 : stands) {
            if (apart(y.key(var9.spot.x(), var9.spot.z()), var6.x(), var6.z()) <= 2 && !var4.contains(var9)) {
               var7 = var9;
               break;
            }
         }

         if (var7 == null) {
            var7 = new p.d(var6, tick);
         } else {
            var7.follow(var6, tick);
         }

         var4.add(var7);
      }

      analysisDirty = analysisDirty | (!var4.isEmpty() || !stands.isEmpty());
      stands = var4;
   }

   private static int apart(long var0, int var2, int var3) {
      return Math.max(Math.abs(y.keyX(var0) - var2), Math.abs(y.keyZ(var0) - var3));
   }

   private static void analyze(class_638 var0, t var1, p.m var2) {
      if (var2.geodes) {
         judge(var0, var2.threshold);
      }

      ArrayList var3 = new ArrayList();
      boolean var4 = showsCrystals();

      for (p.z var6 : tracks) {
         switch (var6.confirmed) {
            case GROWN:
               var3.add(var6.structure(y.i.GEODE, true));
               announce(var6, var1, "Grown geode at ");
               break;
            case EMPTIED:
               if (var2.mined && var4) {
                  var3.add(var6.structure(y.i.EMPTIED, true));
                  announce(var6, var1, "Mined geode at ");
               }
               break;
            case UNGROWN:
               if (var4 || !var6.judged.bare) {
                  var3.add(var6.structure(y.i.GEODE, false));
               }
         }
      }

      for (y.x var14 : y.pool(y.i.SIGN, signs)) {
         var3.add(var14);
         if (announcedSigns.add(y.key(var14.centerX(), var14.centerZ()))) {
            toast(var1, "Sus chunk at ", (var14.centerX() << 4) + 8, (var14.centerZ() << 4) + 8);
         }
      }

      for (p.d var15 : stands) {
         if (var15.confirmed) {
            var3.add(y.x.plants(var15.spot));
         }
      }

      result = y.analyze(var3, Set.copyOf(pinned), reach(var2), var2.auto, autoRadius);
      autoRadius = var2.auto && !result.areas().isEmpty() ? result.radius() : -1;
      Long2LongOpenHashMap var13 = new Long2LongOpenHashMap();

      for (y.q var7 : result.areas()) {
         if (var7.strong()) {
            s.t var8 = var7.rects().getFirst();
            long var9 = y.key(var8.minX() + var8.maxX() >> 1, var8.minZ() + var8.maxZ() >> 1);
            var13.put(var9, strongSince.getOrDefault(var9, tick));
         }
      }

      strongSince = var13;
   }

   private static int reach(p.m var0) {
      if (var0.auto) {
         for (p.d var2 : stands) {
            if (var2.confirmed && var2.spot.score() >= 3.0 * var0.plantBar) {
               return var2.spot.radius();
            }
         }
      }

      return var0.radius;
   }

   private static void judge(class_638 var0, int var1) {
      List<n.q> var2 = n.assemble(readings);
      k var3 = new k(var0, var1x -> settled(var0, var1x));
      ArrayList<p.z> var4 = new ArrayList();

      for (n.q var6 : var2) {
         p.z var7 = match(var6, var4);
         if (var7 == null) {
            var7 = new p.z(var6);
            tracks.add(var7);
         }

         var4.add(var7);
         var7.geode = var6;
         if (var7.confirmed != n.t.GROWN) {
            var7.moveTo(var6);
         }

         if (var6.epoch != Long.MIN_VALUE && var6.epoch != var7.judgedEpoch) {
            n.judge(var6, var0, var3, var1);
            var7.judged = var6;
            settle(var7, var6);
         }
      }

      tracks.removeIf(var1x -> !var4.contains(var1x) && var1x.confirmed == n.t.UNKNOWN);
      hotChunks.clear();

      for (p.z var9 : var4) {
         if (var9.candidate != var9.confirmed && var9.candidate != n.t.UNKNOWN && var9.confirmed != n.t.GROWN) {
            var9.geode.forEachChunk(hotChunks::add);
         }
      }
   }

   private static p.z match(n.q var0, List<p.z> var1) {
      p.z var2 = null;
      long var3 = 37L;

      for (p.z var6 : tracks) {
         if (var6.hidden == var0.hidden && !var1.contains(var6)) {
            long var7 = var6.x - var0.centerX;
            long var9 = var6.y - var0.centerY;
            long var11 = var6.z - var0.centerZ;
            long var13 = var7 * var7 + var9 * var9 + var11 * var11;
            if (var13 < var3) {
               var3 = var13;
               var2 = var6;
            }
         }
      }

      return var2;
   }

   private static void settle(p.z var0, n.q var1) {
      var0.judgedEpoch = var1.epoch;
      n.t var2 = var1.verdict;
      if (var2 != var0.candidate) {
         var0.candidate = var2;
         var0.candidateEpoch = var1.epoch;
      } else if (var2 != n.t.UNKNOWN && var2 != var0.confirmed && var1.epoch - var0.candidateEpoch >= 40L && var0.confirmed != n.t.GROWN) {
         var0.confirmed = var2;
         if (qo.DEV) {
            qo.LOGGER.info("Sus Chunk Finder: confirmed {}", var1);
         }

         if (var2 == n.t.GROWN) {
            var0.chunks = var1.growthChunks();
            long[] var3 = var1.crystals;
            var0.marks = var3.length > 400 ? Arrays.copyOf(var3, 400) : (long[])var3.clone();
         } else {
            var0.chunks = var1.bodyChunks();
         }
      }
   }

   private static boolean showsCrystals() {
      int var0 = 0;
      int var1 = 0;

      for (p.z var3 : tracks) {
         if (!var3.hidden && var3.judged.sizeable) {
            var0++;
            var1 += var3.judged.bare ? 1 : 0;
         }
      }

      return var0 >= 4 ? var1 <= 0.6 * var0 : var1 < var0;
   }

   private static void announce(p.z var0, t var1, String var2) {
      if (!var0.announced) {
         var0.announced = true;
         toast(var1, var2, var0.x, var0.z);
      }
   }

   private static void announceSteady(t var0) {
      if (var0.strong.enabled()) {
         ObjectIterator var1 = strongSince.long2LongEntrySet().iterator();

         while (var1.hasNext()) {
            Entry var2 = (Entry)var1.next();
            long var3 = var2.getLongKey();
            if (tick - var2.getLongValue() >= 60L && fresh(announcedStrong, var3)) {
               fresh(announcedSpots, var3);
               toast(var0, "Strong match at ", (y.keyX(var3) << 4) + 8, (y.keyZ(var3) << 4) + 8);
            }
         }
      }

      for (p.d var6 : stands) {
         if (var6.confirmed && tick - var6.moved >= 60L && fresh(announcedSpots, y.key(var6.spot.x(), var6.spot.z()))) {
            toast(var0, "Grown plants at ", (var6.spot.x() << 4) + 8, (var6.spot.z() << 4) + 8);
         }
      }
   }

   private static boolean fresh(LongArrayList var0, long var1) {
      for (int var3 = 0; var3 < var0.size(); var3++) {
         if (apart(var0.getLong(var3), y.keyX(var1), y.keyZ(var1)) <= 4) {
            return false;
         }
      }

      var0.add(var1);
      return true;
   }

   private static void toast(t var0, String var1, int var2, int var3) {
      if (qo.DEV) {
         qo.LOGGER.info("Sus Chunk Finder: {}{}, {}", new Object[]{var1, var2, var3});
      }

      if (var0.enabled() && var0.alerts.enabled()) {
         dev.uwuclient.o.d.push(var0.name(), var1 + var2 + ", " + var3, var0.icon(), true);
         B0.m37(dev.uwuclient.or.h.TARGET_LOCK);
      }
   }

   private static long[] marks() {
      LongArrayList var0 = new LongArrayList();

      for (p.z var2 : tracks) {
         if (var2.confirmed == n.t.GROWN) {
            var0.addElements(var0.size(), var2.marks);
         }
      }

      return var0.toLongArray();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null) {
         int[] var3 = new int[Math.max(4, var1.length - 1)];

         for (int var4 = 1; var4 < var1.length; var4++) {
            var3[var4 - 1] = var1[var4].trim().matches("-?\\d{1,8}") ? Integer.parseInt(var1[var4].trim()) : 0;
         }

         class_1923 var11 = var2.field_1724.method_31476();
         String var5 = var1[0];
         switch (var5) {
            case "geode":
               devGeode(var11.field_9181 + var3[0], var11.field_9180 + var3[1], var3[2]);
               break;
            case "pin":
               signs.add(class_1923.method_8331(var11.field_9181 + var3[0], var11.field_9180 + var3[1]));
               pinned.add(class_1923.method_8331(var11.field_9181 + var3[0], var11.field_9180 + var3[1]));
               analysisDirty = true;
               break;
            case "scatter":
               Random var12 = new Random(var3[2] == 0 ? 1L : var3[2]);

               for (int var13 = 0; var13 < var3[0]; var13++) {
                  int var14 = var12.nextInt(2 * var3[1] + 1) - var3[1];
                  int var10 = var12.nextInt(2 * var3[1] + 1) - var3[1];
                  devGeode(var11.field_9181 + var14, var11.field_9180 + var10, 20);
               }
               break;
            case "plants":
               for (int var7 = -var3[2]; var7 <= var3[2]; var7++) {
                  for (int var8 = -var3[2]; var8 <= var3[2]; var8++) {
                     int[] var9 = new int[5];
                     var9[0] = var3[3];
                     plants.put(
                        class_1923.method_8331(var11.field_9181 + var3[0] + var7, var11.field_9180 + var3[1] + var8), new x.p(var9, new int[5], new int[5])
                     );
                  }
               }

               plantsDirty = true;
               break;
            case "rescan":
               reset();
               HIGHLIGHT.show(List.of());
               STRONG.show(List.of());
               break;
            default:
               devLog();
         }
      }
   }

   private static void devLog() {
      if (plain) {
         qo.LOGGER
            .info(
               "Sus Chunk Finder: {} chunks read, {} queued, {} pointed at, {} mined, {} places",
               new Object[]{PLAIN.size(), PLAIN.waiting(), PLAIN.stood().size(), PLAIN.mined().size(), dev.uwuclient.k.z.places(PLAIN.shown())}
            );
      } else {
         int[] var0 = new int[((n.t[])EnumValues.values(n.t.class)).length];

         for (p.z var2 : tracks) {
            var0[var2.confirmed.ordinal()]++;
         }

         qo.LOGGER
            .info(
               "Sus Chunk Finder: {} chunks read, {} queued, {} geodes ({} grown, {} ungrown, {} emptied), {} plant spots, {} sign chunks, {} pinned, size {}, {} chunks painted",
               new Object[]{
                  readAt.size(),
                  pending.size(),
                  tracks.size(),
                  var0[n.t.GROWN.ordinal()],
                  var0[n.t.UNGROWN.ordinal()],
                  var0[n.t.EMPTIED.ordinal()],
                  stands.size(),
                  signs.size(),
                  pinned.size(),
                  result.radius() + (autoRadius < 0 ? " (set)" : " (auto)"),
                  i.area(result.regions())
               }
            );

         for (y.q var6 : result.areas()) {
            qo.LOGGER.info("  area {} strong={} sources={}", new Object[]{var6.rects(), var6.strong(), Integer.toBinaryString(var6.sources())});
         }

         for (p.d var7 : stands) {
            qo.LOGGER
               .info(
                  "  plants at chunk {}, {}: score {} at distance {}, {} chunks, confirmed={}",
                  new Object[]{var7.spot.x(), var7.spot.z(), Math.round(var7.spot.score()), var7.spot.radius(), var7.spot.cells().size(), var7.confirmed}
               );
         }

         for (p.z var8 : tracks) {
            qo.LOGGER.info("  {} confirmed={} candidate={}", new Object[]{var8.judged, var8.confirmed, var8.candidate});
         }
      }
   }

   private static void devGeode(int var0, int var1, int var2) {
      long[] var3 = new long[Math.max(0, var2)];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = class_2338.method_10064((var0 << 4) + 4 + var4 % 8, -20 + var4 / 64, (var1 << 4) + 4 + var4 / 8 % 8);
      }

      p.z var5 = new p.z(
         new n.q(
            var2 > 0,
            new long[]{class_2338.method_10064((var0 << 4) + 8, -20, (var1 << 4) + 8)},
            new LongOpenHashSet(),
            var3,
            new byte[var3.length],
            new long[0]
         )
      );
      var5.confirmed = var2 > 0 ? n.t.GROWN : n.t.UNGROWN;
      var5.candidate = var5.confirmed;
      var5.chunks = new long[]{y.key(var0, var1)};
      var5.x = (var0 << 4) + 8;
      var5.z = (var1 << 4) + 8;
      var5.marks = var3;
      tracks.add(var5);
      analysisDirty = true;
   }

   private static final class d {
      x.f spot;
      final long since;
      long moved;
      boolean confirmed;

      d(x.f var1, long var2) {
         this.spot = var1;
         this.since = var2;
         this.moved = var2;
      }

      void follow(x.f var1, long var2) {
         if (var1.x() != this.spot.x() || var1.z() != this.spot.z()) {
            this.moved = var2;
         }

         this.spot = var1;
      }
   }

   private record m(boolean geodes, boolean mined, int threshold, int yMax, boolean plants, int plantBar, int kinds, int radius, boolean auto) {
      static p.m of(t var0) {
         return new p.m(
            var0.geodes.enabled(),
            var0.geodes.enabled() && var0.mined.enabled(),
            var0.sensitivity.intValue(),
            var0.deepOnly.enabled() ? 15 : 64,
            var0.plants.enabled() && var0.kinds() != 0,
            var0.plantSensitivity.intValue(),
            var0.kinds(),
            var0.simDistance.intValue(),
            var0.autoSize.enabled()
         );
      }

      boolean reads(p.m var1) {
         return this.geodes == var1.geodes && this.yMax == var1.yMax && this.plants == var1.plants;
      }
   }

   static final class z {
      final boolean hidden;
      int x;
      int y;
      int z;
      n.q geode;
      n.q judged;
      n.t confirmed = n.t.UNKNOWN;
      n.t candidate = n.t.UNKNOWN;
      long candidateEpoch;
      long judgedEpoch = Long.MIN_VALUE;
      boolean announced;
      long[] chunks = p.NO_MARKS;
      long[] marks = p.NO_MARKS;

      z(n.q var1) {
         this.hidden = var1.hidden;
         this.geode = var1;
         this.judged = var1;
         this.moveTo(var1);
      }

      void moveTo(n.q var1) {
         this.x = var1.centerX;
         this.y = var1.centerY;
         this.z = var1.centerZ;
      }

      y.x structure(y.i var1, boolean var2) {
         ArrayList<Long> var3 = new ArrayList<>(this.chunks.length);

         for (long var7 : this.chunks) {
            var3.add(var7);
         }

         return dev.uwuclient.k.y.x.geode(var1, this.x >> 4, this.z >> 4, var3, var2);
      }
   }
}