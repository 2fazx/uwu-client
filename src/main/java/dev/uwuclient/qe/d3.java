package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9284;
import net.minecraft.class_9334;

final class d3 {
   private static final int REACH = 152;
   private static final double EARLY = 90.0;
   private static final double HAND_OVER = 18.0;
   private static final double SHORTEST = 60.0;
   private static final double LONGEST = 800.0;
   static final double LEAST_RATE = 0.1;
   private static final int TAKE_OFFS = 5;
   private final b space;
   private final df eyes;
   private final da pilot = new da();
   private final da.n air;
   private d3.a state = d3.a.IDLE;
   private String why = "";
   private d3.l leg;
   private CompletableFuture<d3.l> job;
   private s.m extra = (var0, var1x, var2x) -> 1.0;
   private double[] land;
   private boolean thrifty;
   private boolean fast;
   private int ticks;
   private int airTicks;
   private int takeOffs;
   private int groundTicks;
   private final dev.uwuclient.om.p flightSlot = new dev.uwuclient.om.p();
   private int wet;
   private int dipped;
   private boolean climbs = true;
   private int firedAt = -100;
   private int pushedAt = -100;
   private int burn = 24;
   private boolean pushing;
   private boolean onward;
   private double bestTogo;
   private int bestAt;
   private int askAt;
   private final double[] s = new double[6];
   int used;
   static final int LOOK_FOR = 200;

   d3(final b var1, df var2) {
      this.space = var1;
      this.eyes = var2;
      this.air = new da.n() {
         @Override
         public boolean free(int var1x, int var2x, int var3) {
            return var1.at(var1x, var2x, var3) == 0;
         }

         @Override
         public boolean deadly(int var1x, int var2x, int var3) {
            return var1.at(var1x, var2x, var3) == 9;
         }
      };
   }

   d3.a state() {
      return this.state;
   }

   String why() {
      return this.why;
   }

   boolean working() {
      return this.state == d3.a.MAPPING || this.state == d3.a.TAKE_OFF || this.state == d3.a.FLYING;
   }

   void begin(class_746 var1, s.m var2, String var3) {
      this.extra = var2;
      this.thrifty = var3.equals("Save fireworks");
      this.fast = var3.equals("Fast");
      this.land = null;
      this.leg = null;
      this.takeOffs = 0;
      this.why = "";
      this.askAt = 0;
      this.state = d3.a.MAPPING;
      this.ask(var1);
   }

   void landNear(class_746 var1, double var2, double var4, double var6) {
      this.land = new double[]{var2, var4, var6};
      this.job = null;
      this.ask(var1);
      if (!this.working()) {
         this.leg = null;
         this.takeOffs = 0;
         this.state = d3.a.MAPPING;
      }
   }

   boolean landing() {
      return this.land != null;
   }

   void stop() {
      this.state = d3.a.IDLE;
      this.leg = null;
      this.job = null;
      this.land = null;
   }

   List<double[]> ahead(class_746 var1) {
      d3.l var2 = this.leg;
      return var2 != null && this.working() ? var2.flow.way(var1.method_23317(), var1.method_23318(), var1.method_23321(), 60) : List.of();
   }

   private void ask(class_746 var1) {
      double var2 = var1.method_23317();
      double var4 = var1.method_23318();
      double var6 = var1.method_23321();
      d3.l var8 = this.leg;
      double var9 = var2;
      double var11 = var6;
      double[] var13 = new double[]{var2, var4 + 0.3, var6};
      double var14 = Math.min(40.0, this.eyes.radius()) - 4.0;
      HashSet var16 = new HashSet();
      this.onward = var8 != null && !var8.landing && this.land == null && this.ticks - this.bestAt < 60 && this.togo(var1, var8) > 18.0;
      if (var8 != null) {
         double[] var17 = new double[3];
         var8.map.middle(var8.flow.goal, var17);
         var9 = (var2 + var17[0]) / 2.0;
         var11 = (var6 + var17[2]) / 2.0;
         if (this.onward) {
            var13 = var17;
            List var18 = var8.flow.way(var2, var4, var6, 900);

            for (byte var19 = 0; var19 < var18.size(); var19 += 4) {
               places((double[])var18.get(var19), var14, var16);
            }

            places(var17, var14, var16);
         }
      }

      double var31 = var13[0];
      double var32 = var13[1];
      double var21 = var13[2];
      int var23 = class_3532.method_15357(var9);
      int var24 = class_3532.method_15357(var11);
      int var25 = var4 > 2.0 ? Math.min(62, class_3532.method_15357(var4) + 12) : 3;
      q var26 = this.space.copy(var23 - 152, -64, var24 - 152, var23 + 152, var25, var24 + 152);
      double[] var27 = this.land;
      double var28 = this.climbs ? 1.0E9 : var4 - 1.0;
      s.m var30 = (var2x, var3, var4x) -> !this.eyes.looked(var2x, var3, var4x) && !var16.contains(z.key(var2x, var3, var4x))
         ? this.extra.at(var2x, var3, var4x)
         : 0.0;
      this.job = CompletableFuture.<d3.l>supplyAsync(() -> {
         s var22 = new s(var26, var23 - 152, -64, var24 - 152, var23 + 152 - 1, var25, var24 + 152 - 1);
         int var23x = var22.near(var31, var32, var21);
         if (var23x < 0) {
            var23x = var22.nearest(var31, var32 + 0.7, var21, 1, 6);
         }

         if (var23x < 0) {
            return null;
         } else if (var27 != null) {
            s.j var26x = var22.flow(var23x, 1400.0);
            int var25x = var22.landing(var27[0], var27[1], var27[2], 44, var28, var26x);
            if (var25x < 0) {
               var25x = var22.landing(var2, var4 - 6.0, var6, 30, var28, var26x);
            }

            return var25x < 0 ? null : new d3.l(var22, var22.flow(var25x, 2200.0), 0.0, true);
         } else {
            s.v var24x = var22.explore(var23x, var30, var14, 60.0, 800.0, 0.1);
            return var24x == null ? null : new d3.l(var22, var22.flow(var24x.cube(), 2200.0), var24x.gain(), false);
         }
      }, dz.PLANNER).exceptionally(var0 -> {
         d0.warn("Auto Base Finder could not map the caves", var0);
         return null;
      });
   }

   private static void places(double[] var0, double var1, Set<Long> var3) {
      int var4 = Math.floorDiv((int)Math.floor(var0[0]), 8);
      int var5 = Math.floorDiv((int)Math.floor(var0[2]), 8);

      for (int var6 = -4; var6 < 0; var6++) {
         for (int var7 = -4; var7 <= 4; var7++) {
            for (int var8 = -4; var8 <= 4; var8++) {
               double var9 = (var4 + var7) * 8 + 4 - var0[0];
               double var11 = var6 * 16 + 8 - var0[1];
               double var13 = (var5 + var8) * 8 + 4 - var0[2];
               if (var9 * var9 + var11 * var11 + var13 * var13 <= var1 * var1) {
                  var3.add(z.key(var4 + var7, var6, var5 + var8));
               }
            }
         }
      }
   }

   private boolean take(class_746 var1) {
      CompletableFuture var2 = this.job;
      if (var2 != null && var2.isDone()) {
         d3.l var3 = this.leg;
         if (this.onward && var3 != null && !var3.landing && this.ticks - this.bestAt < 60 && var1.method_6128() && this.togo(var1, var3) > 18.0) {
            return true;
         } else {
            this.job = null;
            d3.l var4 = (d3.l)var2.join();
            if (var4 != null && var4.flow.togo(var1.method_23317(), var1.method_23318() + 0.3, var1.method_23321()) != Double.POSITIVE_INFINITY) {
               this.leg = var4;
               this.bestTogo = Double.POSITIVE_INFINITY;
               this.bestAt = this.ticks;
               return true;
            } else {
               return false;
            }
         }
      } else {
         return true;
      }
   }

   private double togo(class_746 var1, d3.l var2) {
      return var2.flow.togo(var1.method_23317(), var1.method_23318() + 0.3, var1.method_23321());
   }

   private void end(String var1) {
      this.why = var1;
      this.state = d3.a.ENDED;
      this.job = null;
   }

   void tick(class_310 var1, class_746 var2, dp var3) {
      if (this.working()) {
         this.ticks++;
         this.climbs = var3.rocketSlot != -1;
         B2.m13(false, false, false, false, false, false);
         B2.m15(true);
         boolean var4 = dev.uwuclient.h.u.boosting(var1, var2);
         if (var4 && !this.pushing) {
            this.pushedAt = this.ticks;
         }

         this.pushing = var4;
         if (!this.take(var2)) {
            d3.l var5 = this.leg;
            if (var5 != null && !var5.landing && this.togo(var2, var5) >= 30.0) {
               this.askAt = this.ticks + 20;
            } else {
               if (this.land != null || !var2.method_6128()) {
                  this.end(this.land != null ? "nowhere to come down" : "nothing new in these caves");
                  return;
               }

               this.why = "nothing new in these caves";
               this.landNear(var2, var2.method_23317(), var2.method_23318() - 8.0, var2.method_23321());
            }
         }

         d3.l var6 = this.leg;
         if (var2.method_5771()) {
            if (!this.rise(var1, var2, var3, var6)) {
               this.end("in lava");
            }
         } else {
            if (this.dipped > 0 && this.ticks % 4 == 0) {
               this.dipped--;
            }

            if (var6 == null) {
               if (var2.method_6128()) {
                  B2.m16(var2.method_36454(), -2.0F);
               }
            } else {
               if (this.state == d3.a.MAPPING) {
                  this.state = d3.a.TAKE_OFF;
               }

               if (var2.method_5799()) {
                  B2.m13(false, false, false, false, true, false);
                  if (++this.wet > (this.land == null ? 40 : 12)) {
                     this.wet = 0;
                     if (this.land == null) {
                        this.end("in water");
                     } else {
                        this.state = d3.a.DOWN;
                        this.land = null;
                        this.job = null;
                     }
                  }
               } else {
                  if (this.wet > 0 && this.ticks % 4 == 0) {
                     this.wet--;
                  }

                  if (!var2.method_6128()) {
                     this.up(var1, var2, var3, var6);
                  } else {
                     if (this.state == d3.a.TAKE_OFF) {
                        this.state = d3.a.FLYING;
                        this.bestTogo = Double.POSITIVE_INFINITY;
                        this.bestAt = this.ticks;
                     }

                     this.airTicks = 0;
                     this.groundTicks = 0;
                     this.fly(var1, var2, var3, var6);
                  }
               }
            }
         }
      }
   }

   private boolean rise(class_310 var1, class_746 var2, dp var3, d3.l var4) {
      if (++this.dipped <= 60 && var4 != null && var3.gliding && var3.rocketSlot != -1 && i.free(var1)) {
         float var5 = var2.method_36454();
         int var6 = var4.map.near(var2.method_23317(), var2.method_23318() + 2.0, var2.method_23321());
         if (var6 >= 0) {
            double[] var7 = new double[3];
            var4.flow.ahead(var6, 5, var7);
            var5 = (float)Math.toDegrees(Math.atan2(-(var7[0] - var2.method_23317()), var7[2] - var2.method_23321()));
         }

         B2.m16(var5, -40.0F);
         if (!var2.method_6128()) {
            B2.m13(false, false, false, false, this.dipped % 2 == 1, false);
         } else if (!this.pushing && this.ticks - this.firedAt > 12 && B2.m17(var2) < 35.0F) {
            this.fire(var1, var2, var3);
         }

         return true;
      } else {
         return false;
      }
   }

   private void up(class_310 var1, class_746 var2, dp var3, d3.l var4) {
      if (var2.method_24828()) {
         if (this.land != null && (this.state == d3.a.FLYING || var4.landing && this.togo(var2, var4) < 12.0)) {
            this.state = d3.a.DOWN;
            this.land = null;
            this.job = null;
            return;
         }

         if (this.state == d3.a.FLYING) {
            this.state = d3.a.TAKE_OFF;
            if (this.takeOffs > 5) {
               this.end("no room to fly on");
               return;
            }
         }

         this.airTicks = 0;
         if (++this.groundTicks > 1 && (!var3.gliding || var3.rocketSlot == -1)) {
            this.end(var3.gliding ? "out of fireworks" : "no elytra on");
            return;
         }

         if (this.groundTicks == 4) {
            this.takeOffs++;
         }

         if (this.groundTicks <= 3
            && i.ready(var1, var2)
            && var3.rocketSlot >= 0
            && var3.rocketSlot < 9
            && !this.flightSlot.ready(var2, var3.rocketSlot, 1 + latency(var1, var2) / 50)) {
            B2.m13(false, false, false, false, false, false);
            return;
         }

         if (this.groundTicks > (low(var2) ? 6 : 50)) {
            this.end("no room to take off");
            return;
         }
      } else {
         this.airTicks++;
      }

      double[] var5 = new double[3];
      int var6 = var4.map.near(var2.method_23317(), var2.method_23318() + 1.0, var2.method_23321());
      if (var6 >= 0) {
         var4.flow.ahead(var6, 5, var5);
         B2.m16((float)Math.toDegrees(Math.atan2(-(var5[0] - var2.method_23317()), var5[2] - var2.method_23321())), -22.0F);
      }

      boolean var7 = var2.method_24828() ? this.groundTicks > 3 : this.airTicks >= 3 && this.airTicks % 2 == 1;
      B2.m13(false, false, false, false, var7, false);
   }

   private static boolean low(class_746 var0) {
      return !var0.method_73183().method_8587(var0, var0.method_5829().method_1012(0.0, 0.8, 0.0).method_1011(1.0E-4));
   }

   private void fly(class_310 var1, class_746 var2, dp var3, d3.l var4) {
      class_243 var5 = var2.method_18798();
      this.s[0] = var2.method_23317();
      this.s[1] = var2.method_23318();
      this.s[2] = var2.method_23321();
      this.s[3] = var5.field_1352;
      this.s[4] = var5.field_1351;
      this.s[5] = var5.field_1350;
      double var6 = this.togo(var2, var4);
      if (var6 < this.bestTogo - 6.0) {
         this.bestTogo = var6;
         this.bestAt = this.ticks;
         if (this.takeOffs > 0 && this.ticks % 60 == 0) {
            this.takeOffs--;
         }
      }

      if (this.job == null && !var4.landing && this.ticks >= this.askAt && (this.land != null || var6 < 90.0 || this.ticks - this.bestAt > 80)) {
         this.bestAt = this.ticks;
         this.ask(var2);
      }

      if (var4.landing && this.ticks - this.bestAt > 200) {
         this.end("could not come down there");
      } else {
         int var8 = 2 + latency(var1, var2) / 50;
         int var9 = this.ticks - this.pushedAt;
         int var10 = this.pushing ? Math.max(3, this.burn - var9) : 0;
         boolean var11 = this.ticks - this.firedAt <= var8 + 3 && !this.pushing && this.pushedAt < this.firedAt;
         boolean var12 = !this.pushing && !var11 && var9 > 4 && var3.rocketSlot != -1 && i.free(var1) && !var2.method_6115();
         double var13 = this.thrifty ? 16.0 : (this.fast ? 2.0 : 6.0);
         if (var3.rockets < 8) {
            var13 += 14.0;
         }

         da.p var15 = this.pilot
            .decide(
               this.s,
               var2.method_36454(),
               var2.method_36455(),
               var10,
               var12,
               var4.flow,
               this.air,
               new da.c(var13, var8, this.burn, view(), var4.landing && var6 < 70.0)
            );
         B2.m16(var15.yaw(), var15.pitch());
         if (var15.rocket() && B2.m17(var2) < 50.0F) {
            this.fire(var1, var2, var3);
         }
      }
   }

   static double view() {
      double var0 = B2.m18() * 0.05;
      return class_3532.method_15350(1.0 - (1.0 + var0) * Math.exp(-var0), 0.15, 0.75);
   }

   private void fire(class_310 var1, class_746 var2, dp var3) {
      int var4 = var3.rocketSlot;
      if (var4 != -1 && !B2.m2(var2)) {
         if (var4 != 40 && var4 >= 9) {
            o.toHotbar(var1, var2, var4, var3.hotbarRoom(var2));
         } else {
            class_1799 var5 = var2.method_31548().method_5438(var4);
            if (dev.uwuclient.h.u.rocket(var5)) {
               class_9284 var6 = (class_9284)var5.method_58694(class_9334.field_49616);
               this.burn = 10 * (1 + (var6 == null ? 1 : var6.comp_2391())) + 4;
               if (i.ready(var1, var2) && this.flightSlot.ready(var2, var4, 1 + latency(var1, var2) / 50)) {
                  if (i.use(var1, var2, dev.uwuclient.h.u.hand(var2, var4))) {
                     this.firedAt = this.ticks;
                     this.used++;
                  }
               }
            }
         }
      }
   }

   static int latency(class_310 var0, class_746 var1) {
      class_640 var2 = var0.method_1562() == null ? null : var0.method_1562().method_2871(var1.method_5667());
      return var2 == null ? 0 : class_3532.method_15340(var2.method_2959(), 0, 500);
   }

   static CompletableFuture<s.i> entrance(b var0, double var1, double var3, double var5, df var7, s.m var8, boolean var9, double var10) {
      int var12 = class_3532.method_15357(var1);
      int var13 = class_3532.method_15357(var5);
      int var14 = var9 ? 200 : 112;
      q var15 = var0.copy(var12 - var14, -64, var13 - var14, var12 + var14, 32, var13 + var14);
      return CompletableFuture.<s.i>supplyAsync(
            () -> {
               s var15x = new s(var15, var12 - var14, -64, var13 - var14, var12 + var14 - 1, 31, var13 + var14 - 1);
               s.i var16 = var15x.door(
                  var1, var3, var5, 3, 40.0, var9, (var2x, var3xx, var4x) -> var7.looked(var2x, var3xx, var4x) ? 0.0 : var8.at(var2x, var3xx, var4x)
               );
               return var16 != null && !(var16.score() < var10) ? var16 : null;
            },
            dz.PLANNER
         )
         .exceptionally(var0x -> {
            d0.warn("Auto Base Finder could not look for a cave", var0x);
            return null;
         });
   }

   String describe(class_746 var1) {
      d3.l var2 = this.leg;
      return String.format(
         Locale.ROOT,
         "%s togo %.0f gain %.0f landing %s job %s speed %.1f b/s used %d takeOffs %d%s",
         this.state,
         var2 == null ? -1.0 : this.togo(var1, var2),
         var2 == null ? 0.0 : var2.gain,
         var2 != null && var2.landing,
         this.job != null,
         var1.method_18798().method_1033() * 20.0,
         this.used,
         this.takeOffs,
         this.why.isEmpty() ? "" : " (" + this.why + ")"
      );
   }

   static enum a {
      IDLE,
      MAPPING,
      TAKE_OFF,
      FLYING,
      DOWN,
      ENDED;
   }

   private record l(s map, s.j flow, double gain, boolean landing) {
   }
}
