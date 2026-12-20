package dev.uwuclient.ol;

import dev.uwuclient.qo;
import it.unimi.dsi.fastutil.longs.Long2IntOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_1923;

final class e implements Runnable {
   static final int DIG_RADIUS = 8;
   private static final long DIG_GAP = 600000000L;
   private static final long LOOSE_GAP = 2000000000L;
   private static final long SHOW_GAP = 300000000L;
   private static final long PATIENCE = 4000000000L;
   static final int KEEP = 14;
   private final Object bell = new Object();
   private boolean rung;
   private final ConcurrentLinkedQueue<q.i> shots = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<long[]> sights = new ConcurrentLinkedQueue<>();
   private volatile e.k ask;
   private volatile int[] samples;
   private volatile e.n ready;
   private volatile boolean stopped;
   private volatile int limit = 200000;
   private volatile int tick;
   private e.k now;
   private o world;
   private Long worldSeed;
   private e.g verdict = e.g.NONE;
   private final Long2ObjectOpenHashMap<dev.uwuclient.ol.k> seeds = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<dev.uwuclient.ol.k> server = new Long2ObjectOpenHashMap();
   private final Long2ObjectOpenHashMap<y> cells = new Long2ObjectOpenHashMap();
   private final LongOpenHashSet stale = new LongOpenHashSet();
   private final q.c reader = new q.c();
   private final y.e maker = new y.e();
   private final v.s writer = new v.s();
   private final a finder = new a();
   private final f digs = new f();
   private j field;
   private m caverns;
   private int[] order = new int[0];
   private int orderRadius = -1;
   private int cursor;
   private final s makers = new s(this::ring);
   private final LongOpenHashSet underWay = new LongOpenHashSet();
   private final Long2IntOpenHashMap loaded = new Long2IntOpenHashMap();
   private boolean cellsFromSeed;
   private boolean digStale;
   private boolean showStale;
   private boolean caveStale;
   private long dugAt;
   private long shownAt;
   private long showTook;
   private List<m.b> caves = List.of();
   private List<a.r> tunnels = List.of();
   private List<f.m> rooms = List.of();
   private int digX;
   private int digZ;
   private final dev.uwuclient.ol.k[] round = new dev.uwuclient.ol.k[9];
   private long settleAt;
   private boolean digWhole;
   private String lastError;
   volatile long groundNanos;
   volatile long cellNanos;
   volatile long digNanos;
   volatile long showNanos;
   volatile int grounds;
   volatile int digCount;
   volatile int shows;
   private final j.h source = new j.h() {
      @Override
      public dev.uwuclient.ol.k server(int var1, int var2) {
         return (dev.uwuclient.ol.k)e.this.server.get(class_1923.method_8331(var1, var2));
      }

      @Override
      public dev.uwuclient.ol.k seed(int var1, int var2) {
         return (dev.uwuclient.ol.k)e.this.seeds.get(class_1923.method_8331(var1, var2));
      }
   };

   e() {
      this.loaded.defaultReturnValue(-1);
   }

   void start() {
      Thread var1 = new Thread(this, "uwu client Cave Analyzer");
      var1.setDaemon(true);
      var1.setPriority(1);
      var1.start();
      this.makers.start();
   }

   void ask(e.k var1) {
      this.ask = var1;
      this.ring();
   }

   void give(q.i var1) {
      this.shots.add(var1);
      this.ring();
   }

   void shows(long var1, int var3) {
      this.sights.add(new long[]{var1, var3});
      this.ring();
   }

   void gone(long var1) {
      this.sights.add(new long[]{var1, -1L});
      this.ring();
   }

   void samples(int[] var1) {
      this.samples = var1;
      this.ring();
   }

   e.n result() {
      e.n var1 = this.ready;
      if (var1 != null) {
         this.ready = null;
      }

      return var1;
   }

   void tick(int var1, int var2) {
      this.tick = var1;
      this.limit = var2;
   }

   void stop() {
      this.stopped = true;
      this.makers.stop();
      this.ring();
   }

   private void ring() {
      synchronized (this.bell) {
         this.rung = true;
         this.bell.notifyAll();
      }
   }

   @Override
   public void run() {
      while (!this.stopped) {
         boolean var1;
         try {
            var1 = this.step();
         } catch (Throwable var7) {
            var1 = false;
            String var3 = var7.toString();
            if (!var3.equals(this.lastError)) {
               this.lastError = var3;
               qo.LOGGER.error("uwu client Cave Analyzer failed", var7);
            }
         }

         if (!var1) {
            synchronized (this.bell) {
               try {
                  if (!this.rung) {
                     this.bell.wait(!this.showStale && !this.digStale ? 250L : 60L);
                  }
               } catch (InterruptedException var5) {
                  return;
               }

               this.rung = false;
            }
         }
      }
   }

   private boolean step() {
      e.k var1 = this.ask;
      if (var1 == null) {
         return false;
      } else {
         if (var1 != this.now) {
            this.turn(var1);
         }

         this.sights();
         boolean var2 = this.collect(var1);
         q.i var3 = this.shots.poll();
         if (var3 != null) {
            this.read(var3);
            return true;
         } else {
            if (this.samples != null && this.verdict != e.g.NONE) {
               this.check(var1.trust);
            }

            boolean var4 = this.verdict == e.g.FITS && this.world != null;
            boolean var5 = this.world != null && (var1.always() || var1.fromSeed && var4);
            if (var5 != this.cellsFromSeed) {
               this.cellsFromSeed = var5;
               this.forgetCells();
            }

            boolean var6 = var1.light && (var5 || !var1.fromSeed || this.verdict != e.g.ASKING);
            if (var5 && var6 || var4 && (var1.tunnels || var1.rooms)) {
               this.makeGround(var1, var5 && var6, var4);
            }

            if (var6 && !this.stale.isEmpty()) {
               var2 |= this.makeCells(var1, var5);
            }

            long var7 = System.nanoTime();
            if (this.settleAt != 0L && var7 - this.settleAt > 0L) {
               this.settleAt = 0L;
               this.showStale = true;
            }

            if (this.digStale && (var1.tunnels || var1.rooms && var4) && this.verdict != e.g.ASKING && var7 - this.dugAt > (var4 ? 600000000L : 2000000000L)) {
               boolean var9 = !var4 || this.grounded(var1);
               if (var9 || var7 - this.dugAt > 4000000000L) {
                  this.digWhole = var9;
                  this.dig(var1, var4);
                  this.dugAt = System.nanoTime();
               }
            }

            if (this.showStale && (this.shownAt == 0L || var7 - this.shownAt > this.showGap(var2))) {
               this.show(var1, var6);
               this.shownAt = System.nanoTime();
               this.showTook = this.shownAt - var7;
            }

            return var2 || !this.shots.isEmpty();
         }
      }
   }

   private long showGap(boolean var1) {
      return !var1 && this.underWay.isEmpty() ? Math.max(80000000L, 3L * this.showTook) : Math.max(300000000L, 6L * this.showTook);
   }

   private void turn(e.k var1) {
      e.k var2 = this.now;
      this.now = var1;
      this.cursor = 0;
      boolean var3 = var2 == null || !Objects.equals(var2.seed, var1.seed) || var2.trust != var1.trust && this.verdict != e.g.FITS;
      if (var3) {
         if (var1.seed == null) {
            this.world = null;
            this.worldSeed = null;
         } else if (!var1.seed.equals(this.worldSeed)) {
            this.worldSeed = var1.seed;
            this.world = o.of(var1.seed);
            this.seeds.clear();
            this.makers.forget();
            this.underWay.clear();
            this.forgetCells();
         }

         this.verdict = var1.seed == null ? e.g.NONE : (var1.trust == e.w.OWN ? e.g.FITS : e.g.ASKING);
         this.digStale = true;
         this.dugAt = System.nanoTime();
      }

      if (var2 == null || var2.cx != var1.cx || var2.cz != var1.cz || var2.range != var1.range) {
         this.forget(var1);
         this.queueCells(var1);
         this.caveStale = true;
         if (var2 == null || Math.max(Math.abs(this.digX - var1.cx), Math.abs(this.digZ - var1.cz)) >= 2) {
            this.digStale = true;
         }
      }

      this.digStale = this.digStale
         | (var2 != null && (var2.tunnels != var1.tunnels || var2.narrow != var1.narrow || var2.rooms != var1.rooms || var2.shortest != var1.shortest));
      this.showStale = true;
   }

   private void forgetCells() {
      this.cells.clear();
      this.stale.clear();
      this.caves = List.of();
      this.caveStale = true;
      this.showStale = true;
      if (this.now != null) {
         this.queueCells(this.now);
      }
   }

   private void queueCells(e.k var1) {
      for (int var2 = -var1.range; var2 <= var1.range; var2++) {
         for (int var3 = -var1.range; var3 <= var1.range; var3++) {
            long var4 = class_1923.method_8331(var1.cx + var3, var1.cz + var2);
            if (!this.cells.containsKey(var4)) {
               this.stale.add(var4);
            }
         }
      }
   }

   private void forget(e.k var1) {
      far(this.seeds, var1, Math.max(var1.range, 8) + 4);
      far(this.cells, var1, var1.range + 3);
      far(this.server, var1, this.cellsFromSeed ? 14 : Math.max(14, var1.range + 3));
      LongIterator var2 = this.stale.iterator();

      while (var2.hasNext()) {
         if (away(var2.nextLong(), var1) > var1.range) {
            var2.remove();
         }
      }
   }

   private static void far(Long2ObjectOpenHashMap<?> var0, e.k var1, int var2) {
      var0.keySet().removeIf(var2x -> away(var2x, var1) > var2);
   }

   private static int away(long var0, e.k var2) {
      return Math.max(Math.abs(class_1923.method_8325(var0) - var2.cx), Math.abs(class_1923.method_8332(var0) - var2.cz));
   }

   private void read(q.i var1) {
      long var2 = class_1923.method_8331(var1.cx(), var1.cz());
      dev.uwuclient.ol.k var4 = (dev.uwuclient.ol.k)this.server.get(var2);
      dev.uwuclient.ol.k var5 = this.reader.read(var1, var4);
      this.server.put(var2, var5);
      this.digStale = true;
      e.k var6 = this.now;
      if (var6 != null && !this.cellsFromSeed) {
         this.touch(var6, var1.cx(), var1.cz());
      }
   }

   private void sights() {
      for (long[] var1 = this.sights.poll(); var1 != null; var1 = this.sights.poll()) {
         this.sight(var1[0], (int)var1[1]);
      }
   }

   private void sight(long var1, int var3) {
      int var4 = var3 < 0 ? this.loaded.remove(var1) : this.loaded.put(var1, var3);
      if (var4 != var3) {
         this.showStale = true;
      }
   }

   private int unseen(int var1, int var2) {
      for (int var3 = 0; var3 < 9; var3++) {
         if (var3 != 4 && this.loaded.get(class_1923.method_8331(var1 + var3 % 3 - 1, var2 + var3 / 3 - 1)) < 0) {
            return -1;
         }
      }

      return this.loaded.get(class_1923.method_8331(var1, var2));
   }

   private void touch(e.k var1, int var2, int var3) {
      for (int var4 = 0; var4 < 9; var4++) {
         long var5 = class_1923.method_8331(var2 + var4 % 3 - 1, var3 + var4 / 3 - 1);
         if (away(var5, var1) <= var1.range) {
            this.stale.add(var5);
         }
      }
   }

   private boolean grounded(e.k var1) {
      for (int var2 = -8; var2 <= 8; var2++) {
         for (int var3 = -8; var3 <= 8; var3++) {
            long var4 = class_1923.method_8331(var1.cx + var3, var1.cz + var2);
            if (this.server.containsKey(var4) && !this.seeds.containsKey(var4)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean collect(e.k var1) {
      boolean var2 = false;

      for (s.v var3 = this.makers.next(); var3 != null; var3 = this.makers.next()) {
         if (var3.world() == this.world) {
            long var4 = class_1923.method_8331(var3.cx(), var3.cz());
            this.underWay.remove(var4);
            this.groundNanos = this.groundNanos + var3.nanos();
            this.grounds++;
            this.seeds.put(var4, var3.ground() != null ? var3.ground() : new dev.uwuclient.ol.k(var3.cx(), var3.cz(), -64, false));
            var2 = true;
            if (Math.max(Math.abs(var3.cx() - var1.cx), Math.abs(var3.cz() - var1.cz)) <= 8 && this.server.containsKey(var4)) {
               this.digStale = true;
            }
         }
      }

      return var2;
   }

   private void makeGround(e.k var1, boolean var2, boolean var3) {
      int var4 = Math.max(var2 ? var1.range + 1 : 0, !var3 || !var1.tunnels && !var1.rooms ? 0 : 8);
      if (this.orderRadius != var4) {
         this.orderRadius = var4;
         this.order = nearestFirst(var4);
         this.cursor = 0;
      }

      while (this.cursor < this.order.length && this.underWay.size() < s.AHEAD) {
         int var5 = this.order[this.cursor];
         int var6 = var1.cx + (var5 >> 16);
         int var7 = var1.cz + (short)var5;
         long var8 = class_1923.method_8331(var6, var7);
         this.cursor++;
         if (!this.seeds.containsKey(var8) && this.underWay.add(var8)) {
            this.makers.make(this.world, var6, var7);
         }
      }
   }

   private static int[] nearestFirst(int var0) {
      ArrayList<int[]> var1 = new ArrayList<>();

      for (int var2 = -var0; var2 <= var0; var2++) {
         for (int var3 = -var0; var3 <= var0; var3++) {
            var1.add(new int[]{var3 * var3 + var2 * var2, var3 << 16 | var2 & 65535});
         }
      }

      var1.sort((var0x, var1x) -> Integer.compare(var0x[0], var1x[0]));
      return var1.stream().mapToInt(var0x -> var0x[1]).toArray();
   }

   private boolean makeCells(e.k var1, boolean var2) {
      Long2ObjectOpenHashMap var3 = var2 ? this.seeds : this.server;
      long var4 = System.nanoTime();
      boolean var6 = false;
      LongIterator var7 = this.stale.iterator();

      while (var7.hasNext()) {
         long var8 = var7.nextLong();
         int var10 = class_1923.method_8325(var8);
         int var11 = class_1923.method_8332(var8);
         boolean var12 = true;

         for (int var13 = 0; var13 < 9; var13++) {
            this.round[var13] = (dev.uwuclient.ol.k)var3.get(class_1923.method_8331(var10 + var13 % 3 - 1, var11 + var13 / 3 - 1));
            var12 &= this.round[var13] != null;
         }

         if (this.round[4] != null && (!var2 || var12)) {
            y var15 = this.maker.make(this.round);
            y var14 = (y)this.cells.put(var8, var15);
            var15.born = var14 != null ? var14.born : Integer.MIN_VALUE;
            var7.remove();
            this.caveStale = true;
            this.showStale = true;
            if (System.nanoTime() - var4 > 12000000L) {
               var6 = true;
               break;
            }
         }
      }

      this.cellNanos = this.cellNanos + (System.nanoTime() - var4);
      return var6;
   }

   private void check(e.w var1) {
      int[] var2 = this.samples;
      this.samples = null;
      if (var2 != null && this.world != null) {
         int var3 = var2.length / 3;
         int var4 = 0;

         for (int var5 = 0; var5 < var3; var5++) {
            var4 += Math.abs(this.world.surface(var2[var5 * 3], var2[var5 * 3 + 1]) - var2[var5 * 3 + 2]) <= 1 ? 1 : 0;
         }

         e.g var6 = var4 >= var3 * (var1 == e.w.KNOWN ? 0.25 : 0.5) ? e.g.FITS : e.g.WRONG;
         if (var6 != this.verdict) {
            this.verdict = var6;
            qo.LOGGER
               .info(
                  "uwu client Cave Analyzer: the seed's ground matches {} of {} places, so here the world is {} it made",
                  new Object[]{var4, var3, this.verdict == e.g.FITS ? "as" : "not as"}
               );
            this.cursor = 0;
            this.digStale = true;
            this.showStale = true;
         }
      }
   }

   private void dig(e.k var1, boolean var2) {
      long var3 = System.nanoTime();
      this.digStale = false;
      if (this.field == null) {
         this.field = new j(8);
      }

      this.field.load(this.source, var1.cx, var1.cz, var2);
      this.digX = var1.cx;
      this.digZ = var1.cz;
      boolean var5 = var1.rooms && var2 && this.digWhole;
      List var6 = !var1.tunnels && !var5 ? List.of() : this.finder.find(this.field, var1.narrow, var1.shortest);
      this.tunnels = var1.tunnels ? var6 : List.of();
      this.rooms = var5 ? this.digs.find(this.field, var6) : List.of();
      this.showStale = true;
      this.digNanos = this.digNanos + (System.nanoTime() - var3);
      this.digCount++;
   }

   private void show(e.k var1, boolean var2) {
      long var3 = System.nanoTime();
      this.showStale = false;
      m var5 = null;
      if (var2) {
         if (this.caverns == null || this.caverns.radius() != var1.range + 1) {
            this.caverns = new m(var1.range + 1);
            this.caveStale = true;
         }

         if (this.caveStale) {
            this.caveStale = false;
            this.caves = this.caverns.look(this.cells, var1.cx, var1.cz);
         }

         var5 = this.caverns;
      } else {
         this.caves = List.of();
      }

      ArrayList var6 = new ArrayList();

      for (a.r var8 : this.tunnels) {
         boolean var9 = var8.from() == a.h.DEAD && var8.to() != a.h.DEAD;
         int[] var10 = new int[var8.light().length * 2];

         for (int var11 = 0; var11 < var8.light().length; var11++) {
            var10[var11 * 2] = var8.light()[var11];
            var10[var11 * 2 + 1] = var9 ? (int)var8.length() - var8.along()[var11] : var8.along()[var11];
         }

         var6.add(var10);
      }

      for (f.m var14 : this.rooms) {
         int[] var16 = new int[var14.light().length * 2];

         for (int var17 = 0; var17 < var14.light().length; var17++) {
            var16[var17 * 2] = var14.light()[var17];
         }

         var6.add(var16);
      }

      v var13 = this.writer.write(var5, var1.cx, var1.cz, var6, this.digX - 8 << 4, this.digZ - 8 << 4, this::unseen, this.tick, this.limit);
      int var15 = (2 * var1.range + 1) * (2 * var1.range + 1);
      this.ready = new e.n(var13, this.caves, this.tunnels, this.rooms, this.verdict, var15 - this.stale.size(), var15, this.digWhole);
      this.settle(var13);
      this.showNanos = this.showNanos + (System.nanoTime() - var3);
      this.shows++;
   }

   private void settle(v var1) {
      if (var1.unsettled) {
         this.settleAt = System.nanoTime() + 1080000000L;
      }
   }

   void look(int var1, int var2, int var3) {
      for (int var4 = var3 - 8; var4 <= var3 + 8; var4++) {
         StringBuilder var5 = new StringBuilder();

         for (int var6 = var1 - 40; var6 <= var1 + 40; var6++) {
            dev.uwuclient.ol.k var7 = (dev.uwuclient.ol.k)this.server.get(class_1923.method_8331(var6 >> 4, var4 >> 4));
            dev.uwuclient.ol.k var8 = (dev.uwuclient.ol.k)this.seeds.get(class_1923.method_8331(var6 >> 4, var4 >> 4));
            int var9 = (var4 & 15) << 4 | var6 & 15;
            int var10 = var2 - (var7 == null ? -64 : var7.base);
            if (var7 != null && var8 != null) {
               boolean var11 = (var7.any(var9, var10 >> 6) >>> var10 & 1L) != 0L;
               boolean var12 = (var8.any(var9, var10 >> 6) >>> var10 & 1L) != 0L;
               boolean var13 = var10 < Math.min(var7.cover[var9], var8.cover[var9]);
               var5.append((char)(var11 && var12 ? '.' : (var11 ? (var13 ? 'O' : 'o') : (var12 ? 'x' : (var13 ? '#' : '-')))));
            } else {
               var5.append((char)(var7 == null ? '?' : '!'));
            }
         }

         qo.LOGGER.info("Cave Analyzer: {}", var5);
      }
   }

   String describe() {
      e.k var1 = this.now;
      return String.format(
         Locale.ROOT,
         "seed %s, caves from the %s, %d loaded, %d seed grounds (%.1f ms each), %d server grounds, %d cells (%d to do), dig %.1f ms x %d, show %.1f ms x %d, range %s, %d caves, %d tunnels, %d rooms",
         this.verdict,
         this.cellsFromSeed ? "seed" : "loaded chunks",
         this.loaded.size(),
         this.seeds.size(),
         this.grounds == 0 ? 0.0 : this.groundNanos / 1000000.0 / this.grounds,
         this.server.size(),
         this.cells.size(),
         this.stale.size(),
         this.digCount == 0 ? 0.0 : this.digNanos / 1000000.0 / this.digCount,
         this.digCount,
         this.shows == 0 ? 0.0 : this.showNanos / 1000000.0 / this.shows,
         this.shows,
         var1 == null ? "-" : var1.range,
         this.caves.size(),
         this.tunnels.size(),
         this.rooms.size()
      );
   }

   static enum g {
      NONE,
      ASKING,
      FITS,
      WRONG;
   }

   record k(
      int cx,
      int cz,
      int range,
      Long seed,
      e.w trust,
      boolean fromSeed,
      boolean light,
      boolean tunnels,
      boolean narrow,
      boolean rooms,
      double shortest
   ) {
      boolean always() {
         return this.fromSeed && this.seed != null && this.trust != e.w.CHECK;
      }
   }

   record n(v motes, List<m.b> caves, List<a.r> tunnels, List<f.m> rooms, e.g seed, int known, int wanted, boolean whole) {
   }

   static enum w {
      CHECK,
      TYPED,
      KNOWN,
      OWN;
   }
}
