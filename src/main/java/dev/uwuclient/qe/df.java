package dev.uwuclient.qe;

import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_2248;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2841;
import net.minecraft.class_638;
import net.minecraft.class_7923;

final class df {
   static final double SURE = 21.0;
   private static final int REACH = 3;
   static final double FIRST_RADIUS = 26.0;
   private static final double MOST_RADIUS = 60.0;
   private static final int HIGH = 130;
   private static final ExecutorService READER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder eyes");
      var1.setDaemon(true);
      var1.setPriority(3);
      return var1;
   });
   final Map<Long, df.n> chunks = new ConcurrentHashMap<>();
   final d5 spawners = new d5();
   private final Map<Long, z.o> left = new HashMap<>();
   private final Map<Long, Boolean> looked = new ConcurrentHashMap<>();
   private volatile boolean busy;
   private volatile int completed;
   private final ConcurrentLinkedQueue<List<h.g>> coverage = new ConcurrentLinkedQueue<>();
   private volatile List<z.l> sites = List.of();
   private volatile double radius = 26.0;
   private final double[] shown = new double[32];
   private final double[] due = new double[32];
   private final double[] open = new double[32];
   private final double[] caves = new double[32];
   private volatile int fills;
   private final Map<Integer, Integer> filling = new HashMap<>();
   private volatile String fill = "";
   private int told;
   private volatile boolean stopped;
   private int lowest = -64;
   private int looks;

   boolean drain(h var1) {
      boolean var2;
      List<h.g> var3;
      for (var2 = false; (var3 = this.coverage.poll()) != null; var2 = true) {
         for (h.g var5 : var3) {
            var1.add(var5);

            for (int var6 = var5.x() * 2; var6 < var5.x() * 2 + 2; var6++) {
               for (int var7 = var5.z() * 2; var7 < var5.z() * 2 + 2; var7++) {
                  if (var1.caveCell(var6, var5.layer(), var7)) {
                     this.looked.put(z.key(var6, var5.layer(), var7), Boolean.TRUE);
                  }
               }
            }
         }
      }

      return var2;
   }

   static long key(int var0, int var1) {
      return (long)var0 << 32 | var1 & 4294967295L;
   }

   double radius() {
      return this.radius;
   }

   boolean hidden() {
      return this.radius < 45.0;
   }

   boolean doubtful() {
      return this.hidden() && this.fills >= 0;
   }

   double sure() {
      return this.hidden() ? 21.0 : 1000000.0;
   }

   List<z.l> sites() {
      return this.sites;
   }

   boolean looked(int var1, int var2, int var3) {
      return this.looked.containsKey(z.key(var1, var2, var3));
   }

   double ground() {
      return this.looked.size() / 16.0;
   }

   void stop() {
      this.stopped = true;
   }

   int completed() {
      return this.completed;
   }

   void look(class_638 var1, class_243 var2, dev.uwuclient.ol.g var3, List<z.n> var4, j var5, d.v var6) {
      if (!this.busy && !this.stopped) {
         int var7 = (int)Math.floor(var2.field_1352) >> 4;
         int var8 = (int)Math.floor(var2.field_1350) >> 4;
         this.lowest = var1.method_31607();
         this.spawners.look(var1, var2, this.sure(), var5);
         List var9 = var6 == null && this.looks++ % 3 == 0 ? this.high(var1) : List.of();
         boolean var10 = var2.field_1351 <= 40.0;
         if (var10 || !var9.isEmpty() || !this.sites.isEmpty()) {
            int var11 = Math.min(4, -this.lowest / 16);
            ArrayList var12 = new ArrayList();

            for (int var13 = -3; var10 && var13 <= 3; var13++) {
               for (int var14 = -3; var14 <= 3; var14++) {
                  class_2818 var15 = var1.method_2935().method_12126(var7 + var13, var8 + var14, false);
                  if (var15 != null && !var15.method_12223()) {
                     class_2841[] var16 = new class_2841[4];
                     boolean var17 = false;

                     for (int var18 = 0; var18 < var11; var18++) {
                        class_2826 var19 = var15.method_38259(var15.method_31602(this.lowest + var18 * 16));
                        if (!var19.method_38292()) {
                           var16[var18 + 4 - var11] = var19.method_12265().method_39957();
                           var17 = true;
                        }
                     }

                     if (var17 || Math.max(Math.abs(var13), Math.abs(var14)) <= 1) {
                        var12.add(new df.u(var7 + var13, var8 + var14, var16));
                     }
                  }
               }
            }

            this.busy = true;
            READER.execute(() -> {
               try {
                  this.read(var12, var9, var2, var3, var4, var5, var6);
               } catch (RuntimeException var12x) {
                  d0.warn("Auto Base Finder could not read the ground", var12x);
               } finally {
                  this.busy = false;
               }
            });
         }
      }
   }

   private List<df.f> high(class_638 var1) {
      HashMap var2 = new HashMap();
      List<d5.m> var3 = this.spawners.all(d5.r.OWN);
      var3.addAll(this.spawners.all(d5.r.DOUBT));

      for (d5.m var5 : var3) {
         for (int var6 = 0; var6 < 27 && var2.size() < 130 && var5.y() >= -16; var6++) {
            int var7 = (var5.x() >> 4) + var6 % 3 - 1;
            int var8 = (var5.y() >> 4) + var6 / 9 - 1;
            int var9 = (var5.z() >> 4) + var6 / 3 % 3 - 1;
            long var10 = z.key(var7, var8, var9);
            class_2818 var12 = var8 >= 0 && var8 <= var1.method_31597() && !var2.containsKey(var10) ? var1.method_2935().method_12126(var7, var9, false) : null;
            if (var12 != null && !var12.method_12223()) {
               var2.put(var10, new df.f(var7, var8, var9, var12.method_38259(var12.method_31603(var8)).method_12265().method_39957()));
            }
         }
      }

      return List.copyOf(var2.values());
   }

   private void read(List<df.u> var1, List<df.f> var2, class_243 var3, dev.uwuclient.ol.g var4, List<z.n> var5, j var6, d.v var7) {
      d_ var8 = d_.get();
      z.w[] var9 = (z.w[])((z.w[])EnumValues.values(z.w.class));
      int var10 = z.w.SPAWNER.ordinal();

      for (df.f var12 : var2) {
         z.o var13 = new z.o();

         for (int var14 = 0; var14 < 4096; var14++) {
            int var15 = var14 & 15;
            int var16 = var14 >> 4 & 15;
            int var17 = var14 >> 8;
            byte var18 = var8.evidence[class_2248.method_9507((class_2680)var12.states.method_12321(var15, var17, var16))];
            if (var18 == var10) {
               this.spawners.bare((var12.sx << 4) + var15, (var12.sy << 4) + var17, (var12.sz << 4) + var16, var6);
            } else if (var18 != 0) {
               var13.add(var9[var18], (var12.sx << 4) + var15, (var12.sy << 4) + var17, (var12.sz << 4) + var16);
            }
         }

         this.left.put(z.key(var12.sx, var12.sy, var12.sz), var13);
      }

      byte[] var48 = new byte[64];
      double var49 = this.sure();
      boolean var50 = this.fills >= 0;
      ArrayList var51 = new ArrayList();

      for (int var52 = 0; var52 < this.due.length; var52++) {
         this.due[var52] = this.due[var52] * 0.8;
         this.shown[var52] = this.shown[var52] * 0.8;
         this.caves[var52] = this.caves[var52] * 0.9;
         this.open[var52] = this.open[var52] * 0.9;
      }

      for (df.u var54 : var1) {
         df.n var55 = this.chunks.computeIfAbsent(key(var54.cx, var54.cz), var0 -> new df.n());
         dev.uwuclient.ol.g.y var19 = var4 == null ? null : var4.chunk(var54.cx, var54.cz);

         for (int var20 = 0; var20 < 4; var20++) {
            class_2841 var21 = var54.sections[var20];
            long var22 = 0L;
            z.o var24 = new z.o();
            int var25 = var54.cx << 4;
            int var26 = -64 + var20 * 16;
            int var27 = var54.cz << 4;

            for (int var28 = 0; var28 < 4; var28++) {
               for (int var29 = 0; var29 < 4; var29++) {
                  for (int var30 = 0; var30 < 4; var30++) {
                     double var31 = var25 + var30 * 4 + 2 - var3.field_1352;
                     double var33 = var26 + var28 * 4 + 2 - var3.field_1351;
                     double var35 = var27 + var29 * 4 + 2 - var3.field_1350;
                     double var37 = Math.sqrt(var31 * var31 + var33 * var33 + var35 * var35);
                     boolean var39 = false;
                     boolean var40 = var21 == null;
                     boolean var41 = var21 != null;
                     if (var21 != null) {
                        for (int var42 = 0; var42 < 64; var42++) {
                           int var43 = var30 * 4 + (var42 & 3);
                           int var44 = var29 * 4 + (var42 >> 2 & 3);
                           int var45 = var28 * 4 + (var42 >> 4);
                           int var46 = class_2248.method_9507((class_2680)var21.method_12321(var43, var45, var44));
                           byte var47 = var8.space[var46];
                           var48[var42] = var47;
                           var40 |= var47 == 0;
                           var41 &= var47 == 1 && var8.evidence[var46] == 0;
                           if (var46 != 0) {
                              var39 |= var47 != 0 || var8.evidence[var46] != 0;
                              if (var8.evidence[var46] == var10) {
                                 this.spawners.bare(var25 + var43, var26 + var45, var27 + var44, var6);
                              } else if (var8.evidence[var46] != 0) {
                                 var24.add(var9[var8.evidence[var46]], var25 + var43, var26 + var45, var27 + var44);
                              }
                           }
                        }
                     }

                     int var58 = (int)(var37 / 2.0);
                     int var59 = var19 != null ? var19.at(var30 * 4 + 1, var26 + var28 * 4 + 1, var29 * 4 + 1) : (var4 == null ? 1 : 4);
                     if (var58 < this.due.length && (var19 == null || var19.at(var30 * 4 + 2, var26 + var28 * 4 + 2, var29 * 4 + 2) == var59)) {
                        if (var59 == 1) {
                           this.due[var58]++;
                           this.shown[var58] = this.shown[var58] + (var39 ? 1.0 : 0.0);
                        } else if (var59 == 0) {
                           this.caves[var58]++;
                           this.open[var58] = this.open[var58] + (var40 ? 1.0 : 0.0);
                           if (!var40 && var37 > 34.0 && var21 != null) {
                              this.filling
                                 .merge(class_2248.method_9507((class_2680)var21.method_12321(var30 * 4 + 2, var28 * 4 + 2, var29 * 4 + 2)), 1, Integer::sum);
                           }
                        }
                     }

                     if (var26 >= this.lowest
                        && (
                           var37 <= Math.min(21.0, this.radius)
                              || var39 && !var41
                              || this.fills == 1 && var40
                              || this.fills == -1 && var39 && var37 <= this.radius - 3.0
                        )) {
                        var22 |= h.bit(var30, var28, var29);
                     }

                     if (!(var37 > var49) || var39 && (!var41 || !var50)) {
                        this.note(var55, var21 == null ? null : var48, var30 * 4, var26 + 64 + var28 * 4, var29 * 4);
                     }
                  }
               }
            }

            long var56 = z.key(var54.cx, var26 >> 4, var54.cz);
            if (var22 != 0L) {
               var51.add(new h.g(var54.cx, var26 >> 4, var54.cz, var22));
            }

            z.o var57 = this.left.get(var56);
            if (var24.empty() || var57 != null && !(var24.weight >= var57.weight * 0.98)) {
               if (var57 != null
                  && var57.weight > 0.0
                  && var24.weight < var57.weight * 0.5
                  && Math.hypot(var25 + 8 - var3.field_1352, var27 + 8 - var3.field_1350) < 10.0
                  && Math.abs(var26 + 8 - var3.field_1351) < 10.0) {
                  this.left.put(var56, var24);
               }
            } else {
               this.left.put(var56, var24);
            }
         }
      }

      if (var3.field_1351 < 12.0) {
         this.measure();
      }

      this.sites = z.sites(this.spawners.with(this.left), var5, var7);
      if (!this.stopped && !var51.isEmpty()) {
         this.coverage.add(var51);
      }

      this.completed++;
   }

   private void measure() {
      double[] var1 = furthest(this.due, this.shown, 6.0, 0.6);
      double[] var2 = furthest(this.caves, this.open, 12.0, 0.5);
      double var3 = var1[0];
      if (!(var3 < 0.0)) {
         int var5 = this.fills;
         if (var2[0] >= 0.0 && var2[1] > 0.0 && var2[1] <= var3) {
            this.fills = 1;
            var3 = var2[0];
         } else if (var1[1] > 0.0 || var2[0] >= 44.0) {
            this.fills = -1;
         } else if (var2[2] > 0.0) {
            var3 = Math.min(var3, Math.max(26.0, var2[0]));
         }

         if (var5 != this.fills) {
            if (this.fills == 1) {
               this.chunks.clear();
               this.looked.clear();
               this.radius = Math.min(this.radius, Math.max(14.0, var3));
               this.name();
            }

            if (this.told++ < 8) {
               d0.say(
                  "Auto Base Finder: {}",
                  this.fills == 1
                     ? "the server fills in what it hides, " + this.fill + " from " + Math.round(var2[1]) + " blocks on"
                     : (
                        var1[1] > 0.0
                           ? "the server sends air for what it hides, from " + Math.round(var1[1]) + " blocks on"
                           : "the ground is shown as far as it looks"
                     )
               );
            }
         }

         double var6 = Math.max(14.0, Math.min(60.0, var3));
         this.radius = this.radius + (var6 - this.radius) * 0.35;
      }
   }

   static double[] furthest(double[] var0, double[] var1, double var2, double var4) {
      double var6 = -1.0;
      double var8 = -1.0;
      double var10 = 0.0;

      for (int var12 = 5; var12 < var0.length - 1; var12++) {
         double var13 = var0[var12 - 1] + var0[var12] + var0[var12 + 1];
         double var15 = var1[var12 - 1] + var1[var12] + var1[var12 + 1];
         var10 += var0[var12];
         if (!(var13 < var2)) {
            if (var15 / var13 < var4) {
               var8 = var12 * 2.0 + 1.0;
               break;
            }

            var6 = var12 * 2.0 + 1.0;
         }
      }

      return new double[]{var6, var8, var10};
   }

   private void name() {
      this.filling
         .entrySet()
         .stream()
         .max(Entry.comparingByValue())
         .ifPresent(var1 -> this.fill = class_7923.field_41175.method_10221(class_2248.method_9531(var1.getKey()).method_26204()).method_12832());
   }

   private void note(df.n var1, byte[] var2, int var3, int var4, int var5) {
      for (int var6 = 0; var6 < 4; var6++) {
         for (int var7 = 0; var7 < 4; var7++) {
            int var8 = var5 + var6 << 4 | var3 + var7;
            long var9 = 15L << var4;
            long var11 = 0L;
            long var13 = 0L;
            long var15 = 0L;
            if (var2 == null) {
               var11 = var9;
            } else {
               for (int var17 = 0; var17 < 4; var17++) {
                  byte var18 = var2[var17 << 4 | var6 << 2 | var7];
                  long var19 = 1L << var4 + var17;
                  if (var18 == 0) {
                     var11 |= var19;
                  } else if (var18 == 8) {
                     var13 |= var19;
                  } else if (var18 == 9) {
                     var15 |= var19;
                  }
               }
            }

            var1.open[var8] = var1.open[var8] & ~var9 | var11;
            var1.water[var8] = var1.water[var8] & ~var9 | var13;
            var1.lava[var8] = var1.lava[var8] & ~var9 | var15;
            var1.known[var8] = var1.known[var8] | var9;
         }
      }
   }

   String describe() {
      StringBuilder var1 = new StringBuilder();

      for (z.l var3 : this.sites.subList(0, Math.min(4, this.sites.size()))) {
         var1.append(String.format(Locale.ROOT, " [%.0f %.0f %.0f score %.1f %s]", var3.x(), var3.y(), var3.z(), var3.score(), var3.words()));
      }

      return String.format(
         Locale.ROOT,
         "radius %.1f, %d chunks known, %.1f chunks looked at, sites%s spawners%s rock there %s caves open %s%s",
         this.radius,
         this.chunks.size(),
         this.ground(),
         var1.isEmpty() ? " none" : var1,
         this.spawners,
         Arrays.toString(bins(this.due, this.shown)),
         Arrays.toString(bins(this.caves, this.open)),
         this.fills == 0 ? "" : (this.fills > 0 ? ", the rest filled in with " + this.fill : ", nothing filled in")
      );
   }

   private static int[] bins(double[] var0, double[] var1) {
      int[] var2 = new int[20];

      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = var0[var3 + 4] < 1.0 ? -1 : (int)Math.round(100.0 * var1[var3 + 4] / var0[var3 + 4]);
      }

      return var2;
   }

   private record f(int sx, int sy, int sz, class_2841<class_2680> states) {
   }

   static final class n {
      final long[] known = new long[256];
      final long[] open = new long[256];
      final long[] water = new long[256];
      final long[] lava = new long[256];

      byte at(int var1, int var2, int var3) {
         int var4 = (var3 & 15) << 4 | var1 & 15;
         long var5 = 1L << var2 + 64;
         if ((this.known[var4] & var5) == 0L) {
            return -1;
         } else {
            return (byte)((this.open[var4] & var5) != 0L ? 0 : ((this.water[var4] & var5) != 0L ? 8 : ((this.lava[var4] & var5) != 0L ? 9 : 1)));
         }
      }
   }

   private record u(int cx, int cz, class_2841<class_2680>[] sections) {
   }
}