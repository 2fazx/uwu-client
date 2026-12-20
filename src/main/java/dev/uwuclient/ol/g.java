package dev.uwuclient.ol;

import dev.uwuclient.qo;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public final class g {
   public static final byte AIR = 0;
   public static final byte ROCK = 1;
   public static final byte WATER = 2;
   public static final byte LAVA = 3;
   public static final byte UNKNOWN = 4;
   public static final int BASE = -64;
   public static final int TOP = 64;
   private static final int MOST = 2500;
   private static final AtomicInteger NUMBER = new AtomicInteger();
   private static final ExecutorService MAKERS = Executors.newFixedThreadPool(2, var0 -> {
      Thread var1 = new Thread(var0, "uwu client seed ground " + NUMBER.incrementAndGet());
      var1.setDaemon(true);
      var1.setPriority(2);
      return var1;
   });
   private static g last;
   public final long seed;
   private final Map<Long, k> made = new ConcurrentHashMap<>();
   private final Map<Long, Boolean> asked = new ConcurrentHashMap<>();
   private final AtomicInteger waiting = new AtomicInteger();

   private g(long var1) {
      this.seed = var1;
   }

   public static synchronized g of(long var0) {
      if (last == null || last.seed != var0) {
         last = new g(var0);
      }

      return last;
   }

   private static long key(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   public boolean want(int var1, int var2) {
      long var3 = key(var1, var2);
      if (this.made.containsKey(var3)) {
         return true;
      } else {
         if (this.asked.putIfAbsent(var3, Boolean.TRUE) == null) {
            this.waiting.incrementAndGet();
            MAKERS.execute(() -> {
               try {
                  this.made.put(var3, o.of(this.seed).ground(var1, var2));
               } catch (RuntimeException var9) {
                  qo.LOGGER.warn("Seed ground of chunk {} {} failed", new Object[]{var1, var2, var9});
               } finally {
                  this.waiting.decrementAndGet();
               }
            });
         }

         return false;
      }
   }

   public int want(int var1, int var2, int var3) {
      int var4 = 0;

      for (int var5 = 0; var5 <= var3; var5++) {
         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               if (Math.max(Math.abs(var6), Math.abs(var7)) == var5 && !this.want(var1 + var6, var2 + var7)) {
                  var4++;
               }
            }
         }
      }

      if (this.made.size() > 2500) {
         this.made.keySet().removeIf(var3x -> Math.abs((int)(var3x >> 32) - var1) > var3 + 10 || Math.abs((int)var3x.longValue() - var2) > var3 + 10);
         this.asked.keySet().retainAll(this.made.keySet());
      }

      return var4;
   }

   public int waiting() {
      return this.waiting.get();
   }

   public boolean has(int var1, int var2) {
      return this.made.containsKey(key(var1, var2));
   }

   public byte at(int var1, int var2, int var3) {
      if (var2 >= -64 && var2 < 64) {
         k var4 = this.made.get(key(var1 >> 4, var3 >> 4));
         if (var4 == null) {
            return 4;
         } else {
            int var5 = var1 & 15;
            int var6 = var2 - -64;
            int var7 = var3 & 15;
            return (byte)(k.get(var4.air, var5, var6, var7) ? 0 : (k.get(var4.water, var5, var6, var7) ? 2 : (k.get(var4.lava, var5, var6, var7) ? 3 : 1)));
         }
      } else {
         return 4;
      }
   }

   public g.y chunk(int var1, int var2) {
      k var3 = this.made.get(key(var1, var2));
      return var3 == null ? null : new g.y(var3);
   }

   public int surface(int var1, int var2) {
      return o.of(this.seed).surface(var1, var2);
   }

   public static List<g.m> dug() {
      return l.dug();
   }

   public static void look(boolean var0) {
      l.lookFor(var0);
   }

   public static Long seedHere() {
      return l.seedHere();
   }

   public record m(boolean tunnel, boolean drill, boolean shaft, double[] x, double[] y, double[] z, double blocks) {
   }

   public static final class y {
      private final k ground;

      private y(k var1) {
         this.ground = var1;
      }

      public byte at(int var1, int var2, int var3) {
         if (var2 >= -64 && var2 < 64) {
            int var4 = var2 - -64;
            return (byte)(k.get(this.ground.air, var1, var4, var3)
               ? 0
               : (k.get(this.ground.water, var1, var4, var3) ? 2 : (k.get(this.ground.lava, var1, var4, var3) ? 3 : 1)));
         } else {
            return 4;
         }
      }
   }
}
