package dev.uwuclient.qe;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import net.minecraft.class_1294;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_2350.class_2353;

final class p {
   private static final double SWIM = 25.0;
   private static final double WALK = 5.0;
   private static final double FLOATING = 5.0;
   private static final double PAUSE = 6.0;
   private static final double LOOSE_ABOVE = 40.0;
   private static final int FAR = 14;
   private static final int PLACES = 5000;
   private static final double MOVED = 160.0;
   private static final double MOST = 330.0;
   private static final int LONGEST = 420;
   private static final double PATIENCE = 100.0;
   private static final double HARM = 0.04;
   private static final double SPARE = 5.0;
   private p.t exit;
   private int in;
   private int blind;
   private int readAt;
   private double least = Double.POSITIVE_INFINITY;
   private int closerAt;
   private float health;
   private double lost;

   boolean on() {
      return this.in > 0;
   }

   void done() {
      if (this.in > 0 && qo.DEV) {
         d0.say("Auto Base Finder: out of the lava after {} ticks, {} health lost", this.in, Math.round(this.lost * 10.0) / 10.0);
      }

      this.exit = null;
      this.in = this.blind = this.closerAt = 0;
      this.least = Double.POSITIVE_INFINITY;
      this.lost = 0.0;
   }

   boolean tick(class_310 var1, class_746 var2, dp var3, dz var4, boolean var5) {
      q var6 = var4.watch(var1, var2);
      class_2338 var7 = var2.method_24515();
      B2.m15(true);
      float var8 = var2.method_6032() + var2.method_6067();
      this.lost = this.lost + (this.in == 0 ? 0.0 : Math.max(0.0, (double)(this.health - var8)));
      this.health = var8;
      if (this.in++ == 0 || this.in - this.readAt >= 6) {
         this.readAt = this.in;
         this.exit = find(var6, var7, var3.digTicks(var2), var3.drill);
         if (qo.DEV && this.in % 30 == 1) {
            d0.say(
               "Auto Base Finder: in lava at {}, {} health: {}",
               var7.method_23854(),
               var8,
               this.exit == null ? "no way out" : this.exit.ticks + " ticks to " + this.exit.last().method_23854()
            );
         }
      }

      p.t var9 = this.exit;
      this.blind = var9 == null ? this.blind + 1 : 0;
      if (var9 != null && var9.ticks < this.least - 4.0) {
         this.least = var9.ticks;
         this.closerAt = this.in;
      }

      if (var9 != null && (!var5 || !(var9.ticks > 100.0) && !this.stuck())) {
         class_2338 var10 = var7;

         for (p.c var12 : var9.steps) {
            for (dz.l var14 : var12.cuts) {
               if (q.solid(var6.at(var14.x(), var14.y(), var14.z()))) {
                  boolean var15 = q.solid(var6.at(var7.method_10263(), var7.method_10264() - 1, var7.method_10260()))
                     && var6.at(var7.method_10263(), var7.method_10264() + 1, var7.method_10260()) != 9;
                  dz.walk(var2, var10.method_10263() + 0.5, var10.method_10260() + 0.5, false, !var15);
                  var4.free(var1, var2, var3, var14);
                  return true;
               }
            }

            if (var12.to.method_10263() != var7.method_10263() || var12.to.method_10260() != var7.method_10260()) {
               double var18 = var12.to.method_10263() + 0.5 - var2.method_23317();
               double var19 = var12.to.method_10260() + 0.5 - var2.method_23321();
               B2.m16((float)Math.toDegrees(Math.atan2(-var18, var19)), 0.0F);
               B2.m13(B2.m19(var2) < 60.0F, false, false, false, true, false);
               return true;
            }

            var10 = var12.to;
         }

         boolean var17 = var10.method_10264() > var7.method_10264() || var6.at(var7.method_10263(), var7.method_10264(), var7.method_10260()) == 9;
         dz.walk(var2, var10.method_10263() + 0.5, var10.method_10260() + 0.5, false, var17);
         return true;
      } else {
         this.closerAt++;
         B2.m13(false, false, false, false, !var5, false);
         return false;
      }
   }

   boolean stuck() {
      return this.exit != null && this.in - this.closerAt > 100.0 + 1.5 * Math.min(100.0, this.exit.ticks);
   }

   boolean hopeless(class_746 var1) {
      p.t var2 = this.exit;
      if (this.stuck()) {
         return true;
      } else {
         return var1.method_6059(class_1294.field_5918)
            ? this.blind > 60 || this.in > 1260
            : this.blind > 20
               || var2 != null && var2.ticks > Math.min(330.0, Math.max(160.0, this.left()))
               || this.in > 420 * (var2 != null && var2.ticks < 40.0 ? 2 : 1);
      }
   }

   private double left() {
      double var1 = this.in < 25 ? 0.04 : Math.max(0.02, this.lost / this.in);
      return Math.max(0.0, this.health - 5.0) / var1;
   }

   static p.t find(q var0, class_2338 var1, double var2, boolean var4) {
      HashMap<p.g, Double> var5 = new HashMap<>();
      PriorityQueue var6 = new PriorityQueue<>(Comparator.comparingDouble(p.a::ticks));
      double var7 = Math.max(1.0, var2 - 6.0) * 5.0 + 6.0;
      p.a var9 = new p.a(var1, null, List.of(), 0.0, 0, false);
      var6.add(var9);
      var5.put(new p.g(var1, 0), 0.0);
      int var10 = 0;

      while (!var6.isEmpty() && var10++ < 5000) {
         p.a var11 = (p.a)var6.poll();
         class_2338 var12 = var11.at;
         if (var11.out) {
            return way(var11);
         }

         if (!(var11.ticks > var5.getOrDefault(new p.g(var12, var11.lid), Double.POSITIVE_INFINITY))) {
            List<dz.l> var13 = broken(var11);
            q var14 = var13.isEmpty() ? var0 : (var2x, var3, var4x) -> {
               byte var5x = var0.at(var2x, var3, var4x);
               return q.diggable(var5x) && var13.stream().anyMatch(var3x -> var3x.takes(var2x, var3, var4x)) ? 0 : var5x;
            };
            if (stands(var14, var12)) {
               return way(var11);
            }

            class_2338 var15 = var12.method_10074();
            class_2338 var16 = var12.method_10084();
            boolean var17 = at(var14, var12) == 9;
            boolean var18 = !var17 && at(var14, var15) == 9;
            double var19 = !var17 && !var18 ? 5.0 : 25.0;
            if (var17 || var18) {
               for (class_2350 var22 : class_2353.field_11062) {
                  class_2338 var23 = var12.method_10093(var22);
                  if (open(var14, var23) && open(var14, var23.method_10084())) {
                     offer(var6, var5, var1, new p.a(var23, var11, List.of(), var11.ticks + var19, var11.lid, false));
                  } else if (var18) {
                     List var24 = niche(var14, var23, var22.method_10166() == class_2351.field_11048, var4);
                     if (var24 != null) {
                        double var25 = q.solid(at(var14, var15.method_10074())) ? var2 : var7;
                        var6.add(new p.a(var23, var11, var24, var11.ticks + var19 + var24.size() * var25 + loose(var14, var24), var11.lid, true));
                     }
                  }
               }
            }

            if (var17 && open(var14, var16) && open(var14, var16.method_10084())) {
               offer(var6, var5, var1, new p.a(var16, var11, List.of(), var11.ticks + var19, var11.lid, false));
            } else if (var17) {
               double var27 = q.solid(at(var14, var15)) && at(var14, var16) != 9 ? var2 : var7;

               for (int var28 = 1; var28 <= (var4 ? 2 : 1); var28++) {
                  List var29 = lid(var14, var12, var4, var28 == 1);
                  if (var29 != null) {
                     offer(var6, var5, var1, new p.a(var16, var11, var29, var11.ticks + var19 + var29.size() * var27 + loose(var14, var29), var28, false));
                  }
               }
            }

            if (open(var14, var15)) {
               offer(var6, var5, var1, new p.a(var15, var11, List.of(), var11.ticks + var19, var11.lid, false));
            }
         }
      }

      return null;
   }

   private static void offer(PriorityQueue<p.a> var0, Map<p.g, Double> var1, class_2338 var2, p.a var3) {
      p.g var4 = new p.g(var3.at, var3.lid);
      if (var3.at.method_19455(var2) <= 14 && var3.ticks < var1.getOrDefault(var4, Double.POSITIVE_INFINITY) - 1.0E-6) {
         var1.put(var4, var3.ticks);
         var0.add(var3);
      }
   }

   private static List<dz.l> broken(p.a var0) {
      List<dz.l> var1 = List.of();

      for (p.a var2 = var0; var2 != null; var2 = var2.before) {
         if (!var2.cuts.isEmpty()) {
            var1 = var1.isEmpty() ? new ArrayList<>() : var1;
            var1.addAll(var2.cuts);
         }
      }

      return var1;
   }

   private static p.t way(p.a var0) {
      ArrayList var1 = new ArrayList();

      for (p.a var2 = var0; var2 != null; var2 = var2.before) {
         if (var2.before != null || var1.isEmpty()) {
            var1.add(new p.c(var2.at, var2.cuts));
         }
      }

      Collections.reverse(var1);
      return new p.t(List.copyOf(var1), var0.ticks);
   }

   private static boolean stands(q var0, class_2338 var1) {
      byte var2 = at(var0, var1);
      byte var3 = at(var0, var1.method_10084());
      byte var4 = at(var0, var1.method_10074());
      return var2 != 9 && var3 != 9 && open(var2) && open(var3) && (var2 == 8 || q.solid(var4) || var4 == 8);
   }

   private static List<dz.l> niche(q var0, class_2338 var1, boolean var2, boolean var3) {
      class_2338 var4 = var1.method_10084();
      byte var5 = at(var0, var1);
      byte var6 = at(var0, var4);
      byte var7 = at(var0, var1.method_10074());
      if (q.solid(var7) && var7 != 5 && var7 != 4 && var5 != 9 && var6 != 9 && (open(var5) || q.diggable(var5)) && (open(var6) || q.diggable(var6))) {
         ArrayList<dz.l> var8 = new ArrayList(2);
         if (q.solid(var6)) {
            var8.add(new dz.l(var4.method_10263(), var4.method_10264(), var4.method_10260(), var3, var2));
         }

         if (q.solid(var5) && (!var3 || var8.isEmpty())) {
            if (var3) {
               return null;
            }

            var8.add(new dz.l(var1.method_10263(), var1.method_10264(), var1.method_10260(), false, var2));
         }

         for (dz.l var10 : var8) {
            if (spills(var0, var10, var1.method_10264() - 1)) {
               return null;
            }
         }

         return var8.isEmpty() ? null : var8;
      } else {
         return null;
      }
   }

   private static List<dz.l> lid(q var0, class_2338 var1, boolean var2, boolean var3) {
      ArrayList var4 = new ArrayList(2);

      for (int var5 = 1; var5 <= 2; var5++) {
         byte var6 = var0.at(var1.method_10263(), var1.method_10264() + var5, var1.method_10260());
         if (!open(var6) && (!var2 || var4.isEmpty())) {
            dz.l var7 = new dz.l(var1.method_10263(), var1.method_10264() + var5, var1.method_10260(), var2, var3);
            if (!q.diggable(var6) || spills(var0, var7, var1.method_10264())) {
               return null;
            }

            var4.add(var7);
         }
      }

      return var4.isEmpty() ? null : var4;
   }

   static boolean spills(q var0, dz.l var1, int var2) {
      for (int var3 = -1; var3 <= 1; var3++) {
         for (int var4 = -1; var4 <= 1; var4++) {
            int var5 = var1.alongX() ? var1.x() : var1.x() + var4;
            int var6 = var1.y() + var3;
            int var7 = var1.alongX() ? var1.z() + var4 : var1.z();
            if (var6 > var2
               && var1.takes(var5, var6, var7)
               && q.diggable(var0.at(var5, var6, var7))
               && (
                  var0.at(var5, var6 + 1, var7) == 9
                     || var0.at(var5 + 1, var6, var7) == 9
                     || var0.at(var5 - 1, var6, var7) == 9
                     || var0.at(var5, var6, var7 + 1) == 9
                     || var0.at(var5, var6, var7 - 1) == 9
               )) {
               return true;
            }
         }
      }

      return false;
   }

   private static double loose(q var0, List<dz.l> var1) {
      for (dz.l var3 : var1) {
         if (var0.at(var3.x(), var3.y() + 1, var3.z()) == 3 || var3.drill() && var0.at(var3.x(), var3.y() + 2, var3.z()) == 3) {
            return 40.0;
         }
      }

      return 0.0;
   }

   private static byte at(q var0, class_2338 var1) {
      return var0.at(var1.method_10263(), var1.method_10264(), var1.method_10260());
   }

   private static boolean open(q var0, class_2338 var1) {
      return open(at(var0, var1));
   }

   private static boolean open(byte var0) {
      return var0 == 0 || var0 == 9 || var0 == 8;
   }

   private record a(class_2338 at, p.a before, List<dz.l> cuts, double ticks, int lid, boolean out) {
   }

   record c(class_2338 to, List<dz.l> cuts) {
   }

   private record g(class_2338 at, int lid) {
   }

   record t(List<p.c> steps, double ticks) {
      class_2338 last() {
         return this.steps.getLast().to;
      }
   }
}