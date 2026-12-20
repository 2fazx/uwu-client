package dev.uwuclient.qe;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1518;
import dev.uwuclient.mixin.M1618;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_10185;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class dz {
   static final ExecutorService PLANNER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder routes");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private static final double REACH = 4.3;
   private static final int PATIENCE = 60;
   private static final int TRIES = 5;
   private static final int PLANS = 30;
   static final String PROTECTED = "protected ground";
   private static final int ROW = 3;
   private static final int REFUSED = 4;
   private static final int KEPT = 60;
   private static final int SHY = 200;
   private static final int[] DROPS = new int[]{3, 6, 10};
   private static final int[] HEALTHY = new int[]{0, 12, 18};
   private static final int AHEAD = 40;
   private static final int JUMPS = 4;
   private final dev.uwuclient.qe.b space;
   private dz.m state = dz.m.IDLE;
   private CompletableFuture<dv.m> planning;
   private dv.m plan;
   private dz.b trip;
   private int lowest;
   private int highest;
   private int reach;
   private int goX;
   private int goZ;
   private int goY;
   private int at;
   private int ticks;
   private int movedAt;
   private int lookedAt;
   private int tries;
   private int aimless;
   private int lost;
   private int owed;
   private int bumps;
   private class_2338 target;
   private boolean targetX;
   private int aim;
   private boolean drill;
   private boolean armed;
   private boolean freeing;
   private int toolSlot;
   private double triedX;
   private double triedY;
   private double triedZ;
   private double nearest;
   private int plans;
   private final ArrayDeque<dz.r> gone = new ArrayDeque<>();
   private int now;
   private int readAt;
   private double lag = 6.0;
   private int wait = 8;
   private final q soon = (var1x, var2, var3) -> this.after(var1x, var2, var3, this.wait);
   private final q later = (var1x, var2, var3) -> this.after(var1x, var2, var3, 60);
   private final List<class_2338> needed = new ArrayList<>();
   private int returned;
   private int refusals;
   private boolean refused;
   private int oddly;
   private final Map<class_2338, Integer> shy = new HashMap<>();
   private final dk breaking = new dk();
   private int gravelUntil = Integer.MIN_VALUE;
   private boolean besideX;
   private int aloft;
   private int jumps;
   private int jumpsAt;
   private int deep;
   private final d8 runner = new d8();
   private boolean hop;
   private int puts;
   private int putAt;
   private int hanging;
   private final v survey = new v();
   private double planX;
   private double planZ;
   private boolean down;
   private String why = "";
   private String dangerAt = "";
   private final ArrayDeque<String> trace = new ArrayDeque<>();
   private int traceAt;
   private static final String DROP = "a drop ahead";

   dz(dev.uwuclient.qe.b var1) {
      this.space = var1;
   }

   dz.m state() {
      return this.state;
   }

   q watch(class_310 var1, class_746 var2) {
      this.settle(var1, var2);
      return this.soon;
   }

   boolean working() {
      return this.state == dz.m.PLANNING || this.state == dz.m.GOING;
   }

   void hop(boolean var1) {
      this.hop = var1;
   }

   boolean drops() {
      dv.m var1 = this.plan;
      if (this.state == dz.m.GOING && var1 != null && this.at + 1 < var1.steps().size()) {
         dv.i var2 = var1.steps().get(this.at + 1);
         return (var2.move() == dv.d.DROP || var2.move() == dv.d.DIG_DOWN) && var1.steps().get(this.at).y() - var2.y() > DROPS[0];
      } else {
         return false;
      }
   }

   String why() {
      return this.why;
   }

   List<dv.i> ahead() {
      dv.m var1 = this.plan;
      return var1 != null && this.state == dz.m.GOING ? var1.steps().subList(Math.min(this.at, var1.steps().size()), var1.steps().size()) : List.of();
   }

   class_2338 dug() {
      dz.r var1 = this.gone.peekFirst();
      return var1 != null && this.state == dz.m.GOING && this.now - var1.at <= 2 ? new class_2338(var1.cut.x, var1.cut.y, var1.cut.z) : null;
   }

   void stop() {
      this.breaking.clear();
      this.runner.stop(this.ticks, 0);
      this.survey.reset();
      this.state = dz.m.IDLE;
      this.planning = null;
      this.plan = null;
      this.target = null;
      this.armed = false;
   }

   void to(class_746 var1, dp var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      this.goX = var3;
      this.goZ = var5;
      this.goY = var4;
      this.down = false;
      this.begin(var1, var2, var7, var8, var9, (var4x, var5x, var6x, var7x, var8x) -> dv.to(var4x, var5x, var6x, var7x, var8x, var3, var4, var5, var6));
   }

   void down(class_746 var1, dp var2, int var3, int var4) {
      this.goX = var1.method_31477();
      this.goZ = var1.method_31479();
      this.goY = var3;
      this.down = true;
      this.begin(var1, var2, var3, var1.method_31478() + 6, var4, (var1x, var2x, var3x, var4x, var5) -> dv.down(var1x, var2x, var3x, var4x, var5, var3));
   }

   private void begin(class_746 var1, dp var2, int var3, int var4, int var5, dz.b var6) {
      this.trip = var6;
      this.lowest = var3;
      this.highest = var4;
      this.reach = var5;
      this.tries = this.plans = this.returned = this.refusals = this.deep = 0;
      this.refused = false;
      this.breaking.clear();
      this.why = "";
      this.nearest = this.left(var1);
      this.plan(var1, var2);
   }

   private double left(class_746 var1) {
      double var2 = Math.abs(var1.method_23318() - this.goY);
      return this.down ? var2 : var2 + Math.abs(var1.method_23317() - this.goX) + Math.abs(var1.method_23321() - this.goZ);
   }

   private void plan(class_746 var1, dp var2) {
      this.runner.stop(this.ticks, 0);
      this.planX = var1.method_23317();
      this.planZ = var1.method_23321();
      this.target = null;
      this.armed = false;
      this.plan = null;
      this.planning = null;
      this.state = dz.m.PLANNING;
      this.hanging = 0;
      if ((var1.method_24828() || var1.method_5799()) && !this.pending()) {
         this.start(var1, var2);
      }
   }

   private void start(class_746 var1, dp var2) {
      dz.b var3 = this.trip;
      if (var3 != null) {
         this.drill = var2.drill;
         this.readAt = var1.field_6012;
         int var4 = var1.method_31477();
         int var5 = var1.method_31479();
         int var6 = class_3532.method_15357(var1.method_23318() + 0.3);
         dv.f var7 = new dv.f(
            var2.drill, var2.digTicks(var1), DROPS[this.deep], Math.min(this.lowest, var6), Math.max(this.highest, var6 + 3), this.reach, 450000
         );
         int var8 = this.reach + 5;
         q var9 = this.space
            .copy(
               Math.min(var4, this.goX) - var8,
               Math.min(Math.min(var6, this.goY), var7.lowest()) - 6,
               Math.min(var5, this.goZ) - var8,
               Math.max(var4, this.goX) + var8,
               var7.highest() + 6,
               Math.max(var5, this.goZ) + var8
            );
         this.planning = CompletableFuture.supplyAsync(() -> var3.plan(var9, var7, var4, var6, var5), PLANNER);
      }
   }

   private void again(class_746 var1, dp var2, String var3) {
      this.why = var3;
      if (var1.method_5649(this.triedX, this.triedY, this.triedZ) > 6.0) {
         this.tries = 0;
      }

      this.triedX = var1.method_23317();
      this.triedY = var1.method_23318();
      this.triedZ = var1.method_23321();
      if (qo.DEV || this.tries > 1) {
         d0.say("Auto Base Finder: new way ({}), try {}: {} {}", var3, this.tries + 1, this.describe(), this.dangerAt);
         this.dangerAt = "";
      }

      if (++this.tries <= 5 && ++this.plans <= 30) {
         this.plan(var1, var2);
         this.coast(var1);
      } else {
         this.fail(var3);
      }
   }

   boolean refused() {
      boolean var1 = this.refused;
      this.refused = false;
      return var1;
   }

   boolean gravelNearby(class_746 var1) {
      if (!this.working()) {
         return false;
      } else {
         if (this.target != null && var1.method_73183().method_8320(this.target).method_26204() instanceof class_2346) {
            this.avoidGravel(this.target, var1.field_6012);
         }

         for (dz.r var3 : this.gone) {
            if (var3.was instanceof class_2346 && var1.field_6012 - var3.at <= 16) {
               class_2338 var4 = new class_2338(var3.cut.x, var3.cut.y, var3.cut.z);
               if (var1.method_73183().method_8320(var4).method_26204() instanceof class_2346) {
                  this.avoidGravel(var4, var1.field_6012);
                  break;
               }
            }
         }

         return var1.field_6012 <= this.gravelUntil;
      }
   }

   private void avoidGravel(class_2338 var1, int var2) {
      this.shy.put(var1.method_10062(), var2);
      this.gravelUntil = var2 + 20;
      this.breaking.clear();
   }

   void afresh(class_746 var1, dp var2, boolean var3) {
      this.gone.clear();
      this.returned = this.lost = this.bumps = 0;
      this.refused = false;
      this.puts = this.ticks - this.putAt > 1200 ? 1 : Math.min(this.puts + 1, 6);
      this.putAt = this.ticks;
      this.runner.stop(this.ticks, 60 * this.puts);
      if (this.working()) {
         List var4 = this.ahead();
         if (var3 && var4.size() > 1) {
            dv.i var5 = (dv.i)var4.get(1);
            this.space.avoid(var5.x(), var5.y(), var5.z());
            if (this.target != null) {
               this.space.avoid(this.target.method_10263(), this.target.method_10264(), this.target.method_10260());
            }
         }

         this.plan(var1, var2);
      }
   }

   String breaks() {
      StringBuilder var1 = new StringBuilder();
      int var2 = 0;

      for (dz.r var4 : this.gone) {
         if (var2++ == 12) {
            break;
         }

         var1.append(var1.isEmpty() ? "" : ", ")
            .append(var4.cut.x)
            .append(' ')
            .append(var4.cut.y)
            .append(' ')
            .append(var4.cut.z)
            .append(' ')
            .append(class_7923.field_41175.method_10221(var4.was).method_12832())
            .append(' ')
            .append(var4.how)
            .append(' ')
            .append(this.now - var4.at)
            .append(" ago")
            .append(var4.back ? " back" : (var4.sure ? " gone" : ""));
      }

      return var1.isEmpty() ? "none" : var1.toString();
   }

   private void fail(String var1) {
      this.why = var1;
      this.state = dz.m.STUCK;
      this.plan = null;
      this.target = null;
      this.armed = false;
   }

   void calm() {
      this.armed = this.freeing = false;
   }

   void survey(class_746 var1, double var2) {
      this.survey.tick(var1, this.space, var1.field_6012, var2);
   }

   void coast(class_746 var1) {
      if (var1.method_5799()) {
         B2.m13(false, false, false, false, true, false);
      } else if (var1.method_24828() && !var1.method_5771() && !this.pending() && !this.down && !this.refused) {
         class_243 var2 = var1.method_18798();
         float var3 = var2.method_37267() > 0.035 ? (float)Math.toDegrees(Math.atan2(-var2.field_1352, var2.field_1350)) : var1.method_36454();
         boolean var4 = this.state == dz.m.PLANNING;
         v.step(var1, this.space, var4 ? this.planX : var1.method_23317(), var4 ? this.planZ : var1.method_23321(), 1.25, var3, 0.65);
      }
   }

   void free(class_310 var1, class_746 var2, dp var3, dz.l var4) {
      this.drill = var4.drill;
      class_2338 var5 = new class_2338(var4.x, var4.y, var4.z);
      if (!var5.equals(this.target) || this.targetX != var4.alongX) {
         this.target = var5;
         this.targetX = var4.alongX;
         this.aim = 0;
         this.aimless = 0;
      }

      this.freeing = true;
      this.swing(var1, var2, var3, var5, var4.alongX);
   }

   void tick(class_310 var1, class_746 var2, dp var3) {
      this.armed = false;
      this.aloft = !var2.method_24828() && !var2.method_5799() ? this.aloft + 1 : 0;
      B2.m13(false, false, false, false, false, false);
      this.ticks++;
      this.settle(var1, var2);
      if (this.state == dz.m.PLANNING) {
         CompletableFuture var4 = this.planning;
         if (var4 == null && ((var2.method_24828() || var2.method_5799()) && !this.pending() || ++this.hanging > 40)) {
            this.start(var2, var3);
         }

         if (var4 == null || !var4.isDone()) {
            this.coast(var2);
            return;
         }

         this.planning = null;

         dv.m var5;
         try {
            var5 = (dv.m)var4.join();
         } catch (RuntimeException var28) {
            d0.warn("Auto Base Finder could not plan a way", var28);
            this.fail("no way found");
            return;
         }

         if (var5.steps().size() < 2 && !var5.reached()) {
            d0.say("Auto Base Finder: no way from here, dropping {} at most: {}", DROPS[this.deep], this.round(var2));
            if (this.deep + 1 < DROPS.length && var2.method_6032() >= HEALTHY[this.deep + 1]) {
               this.deep++;
               this.plan(var2, var3);
               return;
            }

            this.fail("no way from here");
            return;
         }

         this.plan = var5;
         this.at = 0;
         this.jumpsAt = -1;
         this.movedAt = this.ticks;
         this.lost = 0;
         this.state = dz.m.GOING;
      }

      if (this.state == dz.m.GOING && this.plan != null) {
         List var29 = this.plan.steps();
         int var30 = var29.size() - 1;

         for (int var6 = Math.min(this.at + 3, var30); var6 > this.at; var6--) {
            if (this.on(var2, (dv.i)var29.get(var6))) {
               this.reached(var2, var6);
               break;
            }
         }

         boolean var31 = var2.method_24828() || var2.method_5799();
         if (this.at >= var30) {
            if (var31) {
               if (this.plan.reached()) {
                  this.state = dz.m.THERE;
               } else {
                  this.fail("the way ends here");
               }
            }
         } else if (this.returns(var1)) {
            this.returned = 0;
            if (++this.refusals > 4) {
               this.fail("protected ground");
            } else {
               this.refused = true;
            }
         } else if (!this.runs(var2, var3, var29, var30, this.begun(var1))) {
            dv.i var7 = (dv.i)var29.get(this.at);
            dv.i var8 = (dv.i)var29.get(this.at + 1);
            if (var31 && var7.y() - var8.y() > DROPS[0] && !var2.method_5799() && var2.method_6032() < var7.y() - var8.y() + 5.0F) {
               this.again(var2, var3, "too deep a drop for now");
            } else if (strayed(var2, var7, var8)) {
               if (var31 && ++this.lost > 4 || this.lost > 60) {
                  this.again(var2, var3, "off the way");
               }
            } else {
               this.lost = 0;
               if (var2.method_24828() && !var2.method_5799() && var8.move() != dv.d.DIG_DOWN && var2.method_23318() > Math.max(var7.y(), var8.y()) + 0.9) {
                  this.again(var2, var3, "something came down");
               } else if (var8.move() == dv.d.DIG_DOWN && var31 && var2.method_5799() && this.space.at(var7.x(), var7.y(), var7.z()) == 8) {
                  this.again(var2, var3, "water came in");
               } else {
                  if (this.movedAt == this.ticks) {
                     this.owed = Math.min(this.slow(var1, var2), 240);
                  }

                  if (this.ticks - this.movedAt > 60 + (var3.drill ? 0 : 40) + 3.0 * var3.digTicks(var2) + this.owed) {
                     if (this.target != null) {
                        this.space.avoid(this.target.method_10263(), this.target.method_10264(), this.target.method_10260());
                     } else {
                        this.space.avoid(var8.x(), var8.y(), var8.z());
                     }

                     this.again(var2, var3, "no way on");
                  } else {
                     if (this.target != null && !this.solid(this.target.method_10263(), this.target.method_10264(), this.target.method_10260())) {
                        this.target = null;
                     }

                     boolean var9 = this.free(var7, var8);
                     boolean var10 = var8.alongX();
                     boolean var11 = var9 && var8.move() == dv.d.UP && !var2.method_5799();
                     class_2338 var12 = null;
                     class_2338 var13 = null;
                     int var14 = 0;

                     for (int var15 = this.at; var15 < Math.min(this.at + 7, var30); var15++) {
                        dv.i var16 = (dv.i)var29.get(var15);
                        dv.i var17 = (dv.i)var29.get(var15 + 1);
                        boolean var18 = var17.x() - var16.x() == var8.x() - var7.x() && var17.z() - var16.z() == var8.z() - var7.z();
                        if (var15 > this.at && (var17.move() == dv.d.DIG_DOWN != (var8.move() == dv.d.DIG_DOWN) || var8.move() == dv.d.UP && !var18)) {
                           break;
                        }

                        if (var14 == var15 - this.at && this.free(var16, var17)) {
                           var14++;
                        }

                        class_2338 var19 = hit(this.soon, var16, var17);
                        if (var19 != null) {
                           var10 = var17.alongX();
                           var12 = var11 ? null : var19;
                           var13 = var11 ? var19 : null;
                           break;
                        }
                     }

                     class_2338 var32 = this.solid(var7.x(), var7.y() + 1, var7.z()) && var2.method_23318() < var7.y() + 0.6
                        ? new class_2338(var7.x(), var7.y() + 1, var7.z())
                        : null;
                     if (var8.move() == dv.d.DIG_DOWN) {
                        for (int var33 = class_3532.method_15357(var2.method_23318() + 0.3) - 1; var33 >= var7.y(); var33--) {
                           if (this.solid(var7.x(), var33, var7.z())) {
                              var32 = new class_2338(var7.x(), var33, var7.z());
                              break;
                           }
                        }
                     }

                     if (var32 != null) {
                        var12 = var32;
                        var9 = false;
                     }

                     this.shy.values().removeIf(var1x -> this.now - var1x > 200);
                     class_2338 var34 = var12 != null ? this.beside(var2, var7, var8, var12, var10) : null;
                     if (var34 != null) {
                        var12 = var34;
                        var10 = this.besideX;
                     } else if (var12 != null && this.shy.containsKey(var12)) {
                        this.space.avoid(var12.method_10263(), var12.method_10264(), var12.method_10260());
                        this.again(var2, var3, "blocked, going around");
                        return;
                     }

                     if (var32 == null
                        && var12 != null
                        && this.target != null
                        && !var12.equals(this.target)
                        && this.begun(var1)
                        && !this.shy.containsKey(this.target)) {
                        var12 = this.target;
                        var10 = this.targetX;
                     }

                     boolean var35 = var12 != null && (!var12.equals(this.target) || this.targetX != var10);
                     if (!var35 && (!var31 || this.ticks - this.lookedAt < 8) || !this.dangerous(var2, var3, var29)) {
                        if (var35) {
                           this.target = var12;
                           this.targetX = var10;
                           this.aim = 0;
                           this.aimless = 0;
                           this.owed = Math.min(this.owed + this.slow(var1, var2), 240);
                        }

                        boolean var36 = false;
                        if (var12 != null) {
                           this.swing(var1, var2, var3, var12, var10);
                        } else {
                           this.target = null;
                           var36 = var13 != null && this.face(var2, var3, var13, var10);
                        }

                        if (qo.DEV) {
                           this.trace(var2, var7, var8, var9, var12);
                        }

                        if (var8.move() == dv.d.DIG_DOWN) {
                           double var38 = Math.max(Math.abs(var7.x() + 0.5 - var2.method_23317()), Math.abs(var7.z() + 0.5 - var2.method_23321()));
                           if (var38 > 0.13 || var12 == null && var2.method_24828()) {
                              walk(var2, var7.x() + 0.5, var7.z() + 0.5, false, this.rises(var2, var7));
                           }
                        } else {
                           this.bumps = var2.field_5976 && var9 ? this.bumps + 1 : 0;
                           boolean var37 = var2.method_5799()
                                 && (var8.move() == dv.d.UP || var2.method_23318() < var8.y() + (var8.move() == dv.d.SWIM ? 0.15 : -0.1))
                              || this.bumps > 4 && var9 && var2.method_24828() && var8.move() != dv.d.DROP && !this.begun(var1);
                           if (var9) {
                              boolean var20 = var8.move() == dv.d.UP;
                              if (var20 && var2.method_24828() && Math.hypot(var8.x() + 0.5 - var2.method_23317(), var8.z() + 0.5 - var2.method_23321()) < 1.15
                                 )
                               {
                                 var37 = true;
                                 this.jumps = this.jumpsAt == this.at ? this.jumps + 1 : 1;
                                 this.jumpsAt = this.at;
                                 if (this.jumps > 4 && !var2.method_5799()) {
                                    this.space.avoid(var8.x(), var8.y(), var8.z());
                                    this.again(var2, var3, "the jump does not get there");
                                    return;
                                 }
                              }

                              if (var12 == null && !var36) {
                                 dv.i var21 = (dv.i)var29.get(Math.min(this.at + Math.max(1, Math.min(var14, 4)), var30));
                                 double var22 = var21.x() + 0.5 - var2.method_23317();
                                 double var24 = var21.z() + 0.5 - var2.method_23321();
                                 if (var22 * var22 + var24 * var24 > 0.3) {
                                    B2.m16(
                                       (float)Math.toDegrees(Math.atan2(-var22, var24)),
                                       (float)class_3532.method_15350(
                                          -Math.toDegrees(Math.atan2(var21.y() - var2.method_23318(), Math.hypot(var22, var24) + 1.5)), -35.0, 45.0
                                       )
                                    );
                                 }
                              }

                              double var39 = var8.x() + 0.5;
                              double var23 = var8.z() + 0.5;
                              if (var14 >= 2 && var2.method_24828() && !var2.method_5799() && var8.move() == dv.d.WALK) {
                                 dv.i var25 = (dv.i)var29.get(this.at + 2);
                                 double var26 = corner(this.space, var2.method_23317(), var2.method_23321(), var7, var8, var25);
                                 var39 += var26 * (var25.x() - var8.x());
                                 var23 += var26 * (var25.z() - var8.z());
                              }

                              if (var2.method_5799() && var8.move() != dv.d.START) {
                                 boolean var40 = var8.x() != var7.x();
                                 double var41 = var40 ? var2.method_23321() - var23 : var2.method_23317() - var39;
                                 if (Math.abs(var41) > (var2.field_5976 ? 0.12 : 0.22)
                                    && (var40 || var8.z() != var7.z())
                                    && this.catches(var2, var7, var8, var40)) {
                                    var39 = var40 ? var2.method_23317() : var39;
                                    var23 = var40 ? var23 : var2.method_23321();
                                 }
                              }

                              walk(var2, var39, var23, this.hop && var14 >= 3 && var12 == null && var8.move() == dv.d.WALK, var37);
                           } else if (Math.hypot(var7.x() + 0.5 - var2.method_23317(), var7.z() + 0.5 - var2.method_23321()) > 0.35) {
                              walk(var2, var7.x() + 0.5, var7.z() + 0.5, false, this.rises(var2, var7));
                           } else if (this.rises(var2, var7)) {
                              B2.m13(false, false, false, false, true, false);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   static double corner(q var0, double var1, double var3, dv.i var5, dv.i var6, dv.i var7) {
      int var8 = var7.x() - var6.x();
      int var9 = var7.z() - var6.z();
      if (var7.move() == dv.d.WALK && var6.y() == var7.y() && var8 * (var6.x() - var5.x()) + var9 * (var6.z() - var5.z()) == 0) {
         double var10 = var6.x() + 0.5 - var1;
         double var12 = var6.z() + 0.5 - var3;

         for (double var14 = 0.75; var14 > 0.0; var14 -= 0.25) {
            if (v.clear(var0, var1, var6.y(), var3, var10 + var14 * var8, var12 + var14 * var9)) {
               return var14;
            }
         }

         return 0.0;
      } else {
         return 0.0;
      }
   }

   private void reached(class_746 var1, int var2) {
      this.at = var2;
      this.movedAt = this.ticks;
      double var3 = this.left(var1);
      if (var3 < this.nearest - 5.0) {
         this.nearest = var3;
         this.plans = 0;
      }
   }

   private boolean dangerous(class_746 var1, dp var2, List<dv.i> var3) {
      this.lookedAt = this.ticks;
      dz.w var4 = danger(this.later, var3, this.at, this.drill);
      if (var4 == null) {
         return false;
      } else {
         if (qo.DEV) {
            this.tell(var4, (dv.i)var3.get(var4.step + 1));
         }

         if (this.tries > 1 && var4.why.equals("a drop ahead")) {
            dv.i var5 = (dv.i)var3.get(var4.step + 1);
            this.space.avoid(var5.x(), var5.y(), var5.z());
         }

         this.again(var1, var2, var4.why);
         return true;
      }
   }

   private boolean runs(class_746 var1, dp var2, List<dv.i> var3, int var4, boolean var5) {
      int var6 = this.at;
      if (this.hop && !var5 && !var1.method_5799() && !var1.method_5771() && !var1.method_6101() && !var1.method_6115()) {
         int var7 = Math.min(var4, this.at + 40);

         while (var6 < var7 && onFoot(((dv.i)var3.get(var6 + 1)).move()) && this.free((dv.i)var3.get(var6), (dv.i)var3.get(var6 + 1))) {
            var6++;
         }

         if (var6 < var7) {
            var6 -= 3;
         }
      }

      if (var6 - this.at < 3) {
         this.runner.stop(this.ticks, 0);
         return false;
      } else if (var1.method_24828() && this.ticks - this.lookedAt >= 8 && this.dangerous(var1, var2, var3)) {
         return true;
      } else {
         class_243 var14 = var1.method_18798();
         if (!this.runner
            .tick(
               this.space,
               var3,
               this.at,
               var6,
               var1.method_23317(),
               var1.method_23318(),
               var1.method_23321(),
               var14.field_1352,
               var14.field_1350,
               var1.method_36454(),
               var1.method_24828(),
               var1.method_5624(),
               var1.field_5976 && !var1.field_34927,
               this.ticks
            )) {
            return false;
         } else {
            if (this.runner.at > this.at) {
               this.reached(var1, this.runner.at);
            } else if (this.ticks - this.movedAt > 40) {
               this.runner.stop(this.ticks, 60);
               return false;
            }

            this.target = null;
            this.lost = this.bumps = 0;
            double var8 = this.runner.x - var1.method_23317();
            double var10 = this.runner.z - var1.method_23321();
            double var12 = Math.hypot(var8, var10);
            if (var12 > 0.5) {
               B2.m16(
                  (float)Math.toDegrees(Math.atan2(-var8, var10)),
                  (float)class_3532.method_15350(5.0 - Math.toDegrees(Math.atan2(this.runner.y - ((dv.i)var3.get(this.at)).y(), var12 + 3.0)), -20.0, 30.0)
               );
            }

            walk(var1, this.runner.x, this.runner.z, this.runner.sprint, this.runner.jump);
            return true;
         }
      }
   }

   private static boolean onFoot(dv.d var0) {
      return var0 == dv.d.WALK || var0 == dv.d.UP || var0 == dv.d.DROP;
   }

   private class_2338 beside(class_746 var1, dv.i var2, dv.i var3, class_2338 var4, boolean var5) {
      if (!this.shy.containsKey(var4)) {
         return null;
      } else {
         ArrayList<class_2338> var6 = new ArrayList();
         boolean var7 = var4.method_10263() == var1.method_31477() && var4.method_10260() == var1.method_31479() && var4.method_10264() < var2.y();
         class_2350 var8 = right(var1.method_36454(), var7 ? a.alongX(var1.method_36454()) : var5);
         var6.add(var4.method_10093(var8));
         var6.add(var4.method_10093(var8.method_10153()));
         if (!this.drill) {
            this.needed.clear();
            need(var2, var3, this.needed);
            var6.addAll(this.needed);
         }

         if (var7) {
            var6.add(var4.method_10093(var8.method_10170()));
            var6.add(var4.method_10093(var8.method_10160()));
         } else if (this.drill || this.now <= this.gravelUntil) {
            var6.add(var4.method_10084());
         }

         class_243 var9 = var1.method_33571();

         for (class_2338 var11 : var6) {
            boolean var12 = var7 ? var11.method_10263() != var4.method_10263() : var5;
            if (!var11.equals(var4)
               && !this.shy.containsKey(var11)
               && q.diggable(this.space.at(var11.method_10263(), var11.method_10264(), var11.method_10260()))
               && var11.method_10264() >= Math.min(var2.y(), var3.y())
               && (
                  !this.drill
                     || var7
                     || !a.takes(
                        var11.method_10263(),
                        var11.method_10264(),
                        var11.method_10260(),
                        var12,
                        var1.method_31477(),
                        var1.method_31478() - 1,
                        var1.method_31479()
                     )
               )
               && dv.safeToOpen(this.later, var11.method_10263(), var11.method_10264(), var11.method_10260(), this.drill, var12)) {
               class_243 var13 = this.point(var9, var11);
               if (!(var13.method_1022(var9) > 4.3)
                  && (!this.drill || a.faces((float)Math.toDegrees(Math.atan2(var9.field_1352 - var13.field_1352, var13.field_1350 - var9.field_1350)), var12))
                  )
                {
                  class_3965 var14 = var1.method_73183()
                     .method_17742(
                        new class_3959(var9, var9.method_1019(var13.method_1020(var9).method_1021(1.05)), class_3960.field_17559, class_242.field_1348, var1)
                     );
                  if (var14.method_17783() == class_240.field_1332 && var14.method_17777().equals(var11)) {
                     this.besideX = var12;
                     return var11;
                  }
               }
            }
         }

         return null;
      }
   }

   static class_2350 right(float var0, boolean var1) {
      double var2 = Math.toRadians(var0);
      return var1
         ? (Math.sin(var2) < 0.0 ? class_2350.field_11035 : class_2350.field_11043)
         : (Math.cos(var2) >= 0.0 ? class_2350.field_11039 : class_2350.field_11034);
   }

   private boolean catches(class_746 var1, dv.i var2, dv.i var3, boolean var4) {
      double var5 = var4 ? var1.method_23321() : var1.method_23317();

      for (byte var7 = -1; var7 <= 1; var7 += 2) {
         int var8 = class_3532.method_15357(var5 + var7 * 0.31);

         for (int var9 = Math.min(var2.y(), var3.y()); var9 <= Math.max(var2.y(), var3.y()) + 1; var9++) {
            if (this.solid(var4 ? var3.x() : var8, var9, var4 ? var8 : var3.z())) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean rises(class_746 var1, dv.i var2) {
      return var1.method_5799() && var1.method_23318() < var2.y() + (this.solid(var2.x(), var2.y() - 1, var2.z()) ? -0.1 : 0.15);
   }

   private int slow(class_310 var1, class_746 var2) {
      float var3 = this.target != null && var1.field_1687 != null
         ? var1.field_1687.method_8320(this.target).method_26165(var2, var1.field_1687, this.target)
         : 0.0F;
      return var3 <= 0.0F ? 0 : (int)Math.min(200.0F, 1.0F / var3);
   }

   private String round(class_746 var1) {
      int var2 = var1.method_31477();
      int var3 = class_3532.method_15357(var1.method_23318() + 0.3);
      int var4 = var1.method_31479();
      StringBuilder var5 = new StringBuilder(
         String.format(
            Locale.ROOT, "%d %d %d, %s for %d", var2, var3, var4, var1.method_24828() ? "ground" : (var1.method_5799() ? "water" : "air"), this.hanging
         )
      );

      for (int var6 = 2; var6 >= -2; var6--) {
         var5.append(" |");

         for (int var7 = -1; var7 <= 1; var7++) {
            var5.append(' ');

            for (int var8 = -1; var8 <= 1; var8++) {
               var5.append(Integer.toHexString(this.space.at(var2 + var8, var3 + var6, var4 + var7)));
            }
         }
      }

      return var5.append(" | ").append(this.space.tell(new class_2338(var2, var3 - 1, var4))).toString();
   }

   private void trace(class_746 var1, dv.i var2, dv.i var3, boolean var4, class_2338 var5) {
      if (this.ticks % 3 == 0) {
         this.trace
            .addLast(
               String.format(
                  Locale.ROOT,
                  "%d: %.2f %.2f %.2f %s%s step %d %d %d %d > %s %d %d %d %s dig %s yaw %.0f bumps %d",
                  this.ticks,
                  var1.method_23317(),
                  var1.method_23318(),
                  var1.method_23321(),
                  var1.method_24828() ? "ground" : "air",
                  var1.field_5976 ? " wall" : "",
                  this.at,
                  var2.x(),
                  var2.y(),
                  var2.z(),
                  var3.move(),
                  var3.x(),
                  var3.y(),
                  var3.z(),
                  var4 ? "clear" : "shut",
                  var5 == null ? "-" : var5.method_23854() + " " + var1.method_73183().method_8320(var5).method_26204(),
                  var1.method_36454(),
                  this.bumps
               )
            );
         if (this.trace.size() > 40) {
            this.trace.removeFirst();
         }
      }

      if (this.ticks - this.movedAt > 60 && this.ticks - this.traceAt > 100 && this.trace.size() > 18) {
         this.traceAt = this.ticks;
         d0.say("Auto Base Finder: [slow digging] {}", String.join(" | ", this.trace));
      }
   }

   private boolean begun(class_310 var1) {
      return this.target != null
         && var1.field_1761 instanceof M1618 var2
         && var1.field_1761.method_2923()
         && this.target.equals(var2.uwuclient$destroyBlockPos());
   }

   private boolean face(class_746 var1, dp var2, class_2338 var3, boolean var4) {
      class_243 var5 = var1.method_33571();
      boolean var6 = var3.method_10263() == var1.method_31477() && var3.method_10260() == var1.method_31479();
      boolean var7 = var3.method_10264() + 0.5 > var5.field_1351;
      class_243 var8 = var6 ? new class_243(var5.field_1352, var7 ? var3.method_10264() : var3.method_10264() + 1.0, var5.field_1350) : this.point(var5, var3);
      if (var8.method_1022(var5) > 4.3) {
         return false;
      } else {
         if (var6) {
            B2.m16(var2.drill ? a.straight(var1.method_36454(), var4) : var1.method_36454(), var7 ? -90.0F : 90.0F);
         } else {
            double var9 = var8.field_1352 - var5.field_1352;
            double var11 = var8.field_1350 - var5.field_1350;
            double var13 = Math.hypot(var9, var11);
            if (var13 < 0.1) {
               var9 = var4 ? var3.method_10263() + 0.5 - var5.field_1352 : 0.0;
               var11 = var4 ? 0.0 : var3.method_10260() + 0.5 - var5.field_1350;
            }

            B2.m16((float)Math.toDegrees(Math.atan2(-var9, var11)), (float)(-Math.toDegrees(Math.atan2(var8.field_1351 - var5.field_1351, var13))));
         }

         return true;
      }
   }

   private void swing(class_310 var1, class_746 var2, dp var3, class_2338 var4, boolean var5) {
      if (this.face(var2, var3, var4, var5)) {
         boolean var6 = var4.method_10263() == var2.method_31477()
            && var4.method_10260() == var2.method_31479()
            && var4.method_10264() + 0.5 < var2.method_23320();
         float var7 = var1.field_1687 == null ? 1.0F : var1.field_1687.method_8320(var4).method_26165(var2, var1.field_1687, var4);
         boolean var8 = !var2.method_24828() && !var2.method_5799() && this.aloft < 25 && (var6 ? var7 > 0.16F : var7 < 1.0F && !this.freeing);
         this.armed = this.hold(var1, var2, var3) && !var8;
         this.toolSlot = var2.method_31548().method_67532();
      }
   }

   private void progress(class_310 var1, class_746 var2, class_2338 var3, class_2338 var4) {
      if (var3.equals(var4)) {
         this.aimless = 0;
         if (this.freeing
            || var1.field_1687 == null
            || var1.field_1761 == null
            || var1.field_1761 instanceof M1518 var5 && var5.uwuclient$grimDestroyDelay() > 0) {
            return;
         }

         float var7 = var1.field_1687.method_8320(var3).method_26165(var2, var1.field_1687, var3);
         if (this.breaking.stuck(var3, var1.field_1761.method_51888(), var7, this.wait)) {
            if (var1.field_1687.method_8320(var3).method_26204() instanceof class_2346) {
               this.avoidGravel(var3, this.now);
            } else {
               this.shy.put(var3.method_10062(), this.now);
            }

            this.armed = false;
            this.breaking.clear();
         }
      } else if (B2.m19(var2) < 6.0F
         && (var4 == null || !this.mayDig(var4) && !this.going(var4.method_10263(), var4.method_10264(), var4.method_10260(), this.wait))
         && ++this.aimless > 14) {
         this.aimless = 0;
         this.aim++;
      }
   }

   static void need(dv.i var0, dv.i var1, List<class_2338> var2) {
      switch (var1.move()) {
         case UP:
            var2.add(new class_2338(var0.x(), var0.y() + 2, var0.z()));
            var2.add(new class_2338(var1.x(), var1.y() + 1, var1.z()));
            var2.add(new class_2338(var1.x(), var1.y(), var1.z()));
            break;
         case DROP:
            for (int var4 = var0.y() + 1; var4 >= var1.y(); var4--) {
               var2.add(new class_2338(var1.x(), var4, var1.z()));
            }
            break;
         case DIG_DOWN:
            for (int var3 = var0.y() - 1; var3 >= var1.y(); var3--) {
               var2.add(new class_2338(var1.x(), var3, var1.z()));
            }
            break;
         default:
            var2.add(new class_2338(var1.x(), var1.y() + 1, var1.z()));
            var2.add(new class_2338(var1.x(), var1.y(), var1.z()));
      }
   }

   static class_2338 hit(q var0, dv.i var1, dv.i var2) {
      int var3 = var2.x();
      int var4 = var2.z();
      int var5 = var1.y() + 1;
      int var6 = var2.y();
      switch (var2.move()) {
         case UP:
            if (q.solid(var0.at(var1.x(), var1.y() + 2, var1.z()))) {
               return new class_2338(var1.x(), var1.y() + 2, var1.z());
            }

            var5 = var2.y() + 1;
            break;
         case DROP:
            if (q.solid(var0.at(var3, var1.y(), var4)) && q.solid(var0.at(var3, var1.y() - 1, var4))) {
               return new class_2338(var3, var1.y(), var4);
            }
            break;
         case DIG_DOWN:
            var5 = var1.y() - 1;
            break;
         case START:
            return null;
         default:
            var5 = var2.y() + 1;
      }

      for (int var7 = var5; var7 >= var6; var7--) {
         if (q.solid(var0.at(var3, var7, var4))) {
            return new class_2338(var3, var7, var4);
         }
      }

      return null;
   }

   private boolean free(dv.i var1, dv.i var2) {
      this.needed.clear();
      need(var1, var2, this.needed);

      for (class_2338 var4 : this.needed) {
         if (this.solid(var4.method_10263(), var4.method_10264(), var4.method_10260())) {
            return false;
         }
      }

      return true;
   }

   private byte after(int var1, int var2, int var3, int var4) {
      byte var5 = this.space.at(var1, var2, var3);
      return q.diggable(var5) && this.going(var1, var2, var3, var4) ? 0 : var5;
   }

   private boolean going(int var1, int var2, int var3, int var4) {
      for (dz.r var6 : this.gone) {
         if (!var6.back && this.now - var6.at < var4 && var6.at >= this.readAt && var6.takes(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   private boolean pending() {
      dz.r var1 = this.gone.peekFirst();
      return this.drill && var1 != null && this.now - var1.at < this.wait;
   }

   void broken(class_746 var1, class_2338 var2, class_2248 var3, boolean var4) {
      if (this.state == dz.m.GOING || this.freeing) {
         this.breaking.clear();
         this.gone
            .removeIf(var1x -> var1x.back && var1x.cut.x == var2.method_10263() && var1x.cut.y == var2.method_10264() && var1x.cut.z == var2.method_10260());
         boolean var5 = this.drill && this.going(var2.method_10263(), var2.method_10264(), var2.method_10260(), 60);
         int var6 = 0;
         if (this.drill && !var5) {
            for (int var7 = 0; var7 < 27; var7++) {
               var6 |= var7 != 13
                     && this.space.at(var2.method_10263() + var7 % 3 - 1, var2.method_10264() + var7 / 9 - 1, var2.method_10260() + var7 / 3 % 3 - 1) == 1
                  ? 1 << var7
                  : 0;
            }
         }

         dz.r var8 = new dz.r(
            new dz.l(var2.method_10263(), var2.method_10264(), var2.method_10260(), this.drill, a.alongX(var1.method_36454())),
            var3,
            var1.field_6012,
            var6,
            var5
         );
         var8.columnAbove = var3 instanceof class_2346 && var1.method_73183().method_8320(var2.method_10084()).method_26204() instanceof class_2346;
         var8.how = "("
            + (var4 ? "" : "at once, ")
            + String.format(Locale.ROOT, "%.1f off, ", class_243.method_24953(var2).method_1022(var1.method_33571()))
            + (var1.method_24828() ? "ground" : (var1.method_5799() ? "water" : "air"))
            + ")";
         this.gone.addFirst(var8);
      }
   }

   private void settle(class_310 var1, class_746 var2) {
      this.now = var2.field_6012;
      this.gone.removeIf(var1x -> this.now < var1x.at || this.now - var1x.at > 60);

      for (dz.r var4 : this.gone) {
         if (var4.cut.drill && !var4.answered && this.now > var4.at) {
            for (int var5 = 0; var5 < 27 && !var4.answered; var5++) {
               int var6 = var4.cut.x + var5 % 3 - 1;
               int var7 = var4.cut.y + var5 / 9 - 1;
               int var8 = var4.cut.z + var5 / 3 % 3 - 1;
               if ((var4.stood & 1 << var5) != 0 && var4.cut.takes(var6, var7, var8) && !this.solid(var6, var7, var8)) {
                  var4.answered = true;
                  int var9 = this.now - var4.at;
                  this.lag = var9 > this.lag ? Math.min(var9, 16) : this.lag * 0.75 + var9 * 0.25;
               }
            }
         }
      }

      class_640 var10 = var1.method_1562() == null ? null : var1.method_1562().method_2871(var2.method_5667());
      this.wait = class_3532.method_15340(Math.max(3 + (var10 == null ? 0 : var10.method_2959() / 50), (int)Math.ceil(this.lag) + 3), 4, 16);
   }

   private boolean returns(class_310 var1) {
      for (dz.r var3 : this.gone) {
         dz.l var4 = var3.cut;
         class_2338 var5 = new class_2338(var4.x, var4.y, var4.z);
         boolean var6 = var1.field_1687 != null && var1.field_1687.method_8320(var5).method_27852(var3.was);
         if (this.now > var3.at && (var6 || this.solid(var4.x, var4.y, var4.z))) {
            var3.back = true;
            if (var6 && var3.was instanceof class_2346 && !var3.checkedFall) {
               var3.checkedFall = true;
               if (this.breaking.returned(var5, var3.columnAbove, this.now - var3.at, this.now)) {
                  this.avoidGravel(var5, this.now);
               }
            }

            if (!var3.told && !var3.sure && var6 && !(var3.was instanceof class_2346)) {
               var3.told = true;
               this.shy.put(var5, this.now);
               if (++this.returned >= 3) {
                  return true;
               }
            }
         } else if (var3.back) {
            var3.back = false;
            var3.at = this.now;
            if (var3.told) {
               var3.told = false;
               this.returned = Math.max(0, this.returned - 1);
            }
         } else if (!var3.sure && this.now - var3.at >= 12) {
            var3.sure = true;
            this.returned = this.refusals = 0;
            if (var4.drill && !var3.late && !a.odd) {
               this.compare(var3);
            }
         }
      }

      return false;
   }

   private void compare(dz.r var1) {
      int var2 = 0;
      int var3 = 0;
      StringBuilder var4 = new StringBuilder();

      for (int var5 = 0; var5 < 27; var5++) {
         int var6 = var5 % 3 - 1;
         int var7 = var5 / 9 - 1;
         int var8 = var5 / 3 % 3 - 1;
         int var9 = var1.cut.x + var6;
         int var10 = var1.cut.y + var7;
         int var11 = var1.cut.z + var8;
         if ((var1.stood & 1 << var5) != 0 && !this.solid(var9, var10, var11)) {
            var4.append(" (").append(var6).append(' ').append(var7).append(' ').append(var8).append(')');
            if (var1.cut.takes(var9, var10, var11)) {
               var2++;
            } else if (this.gone.stream().noneMatch(var3x -> var3x.cut.takes(var9, var10, var11))) {
               var3++;
            }
         }
      }

      if (var3 < 2) {
         this.oddly = var2 > 1 ? Math.max(0, this.oddly - 1) : this.oddly;
      } else if (++this.oddly >= 3) {
         a.odd = true;
         d0.warn(
            "Auto Base Finder: the drill opens other blocks than expected, lava is kept further away: facing along {}, with the block hit went{}",
            var1.cut.alongX ? "x" : "z",
            var4
         );
      }
   }

   private boolean solid(int var1, int var2, int var3) {
      return q.solid(this.space.at(var1, var2, var3));
   }

   private boolean on(class_746 var1, dv.i var2) {
      double var3 = var1.method_5799() ? 1.3 : 0.75;
      double var5 = var1.method_23318() - var2.y();
      return Math.abs(var2.x() + 0.5 - var1.method_23317()) < 0.46
         && Math.abs(var2.z() + 0.5 - var1.method_23321()) < 0.46
         && var5 < var3
         && var5 > (var2.move() == dv.d.UP && !var1.method_24828() && !var1.method_5799() ? -0.02 : -var3);
   }

   private static boolean strayed(class_746 var0, dv.i var1, dv.i var2) {
      double var3 = var0.method_23317();
      double var5 = var0.method_23321();
      double var7 = Math.min(var1.x(), var2.x()) - 0.75;
      double var9 = Math.max(var1.x(), var2.x()) + 1.75;
      double var11 = Math.min(var1.z(), var2.z()) - 0.75;
      double var13 = Math.max(var1.z(), var2.z()) + 1.75;
      return var3 < var7
         || var3 > var9
         || var5 < var11
         || var5 > var13
         || var0.method_23318() < Math.min(var1.y(), var2.y()) - (var0.method_24828() ? 0.7 : 1.4)
         || var0.method_23318() > Math.max(var1.y(), var2.y()) + 2.2;
   }

   static dz.w danger(q var0, List<dv.i> var1, int var2, boolean var3) {
      ArrayList<class_2338> var4 = new ArrayList();
      ArrayList<dz.l> var5 = new ArrayList();
      q var6 = (var2x, var3x, var4x) -> {
         byte var5x = var0.at(var2x, var3x, var4x);
         if (q.diggable(var5x)) {
            for (dz.l var7x : var5) {
               if (var7x.takes(var2x, var3x, var4x)) {
                  return 0;
               }
            }
         }

         return var5x;
      };

      for (int var7 = var2; var7 < Math.min(var2 + 12, var1.size() - 1); var7++) {
         dv.i var8 = (dv.i)var1.get(var7);
         dv.i var9 = (dv.i)var1.get(var7 + 1);

         for (class_2338 var10 = hit(var6, var8, var9); var10 != null; var10 = hit(var6, var8, var9)) {
            if (!q.diggable(var6.at(var10.method_10263(), var10.method_10264(), var10.method_10260()))) {
               return new dz.w("bedrock ahead", var7, var10);
            }

            if (!dv.safeToOpen(var0, var10.method_10263(), var10.method_10264(), var10.method_10260(), var3, var9.alongX())) {
               return new dz.w(
                  q.takes(var0, var10.method_10263(), var10.method_10264(), var10.method_10260(), var3, var9.alongX())
                     ? "somebody's things ahead"
                     : "lava ahead",
                  var7,
                  var10
               );
            }

            if ((var9.move() == dv.d.DIG_DOWN || var9.move() == dv.d.DROP)
               && dv.floods(var0, var10.method_10263(), var10.method_10264(), var10.method_10260(), var3, var9.alongX())) {
               return new dz.w("water ahead", var7, var10);
            }

            var5.add(new dz.l(var10.method_10263(), var10.method_10264(), var10.method_10260(), var3, var9.alongX()));
         }

         var4.clear();
         need(var8, var9, var4);

         for (class_2338 var11 : var4) {
            byte var12 = var0.at(var11.method_10263(), var11.method_10264(), var11.method_10260());
            if (var12 == 9 || var12 == 10) {
               return new dz.w(var12 == 9 ? "lava ahead" : "no way through ahead", var7, var11);
            }
         }

         byte var14 = var6.at(var9.x(), var9.y() - 1, var9.z());
         if (var9.move() != dv.d.SWIM && !q.holds(var6, var9.x(), var9.y() - 1, var9.z())) {
            return new dz.w(var14 == 9 ? "lava ahead" : (var14 == 8 ? "water ahead" : "a drop ahead"), var7, new class_2338(var9.x(), var9.y() - 1, var9.z()));
         }
      }

      return null;
   }

   private void tell(dz.w var1, dv.i var2) {
      StringBuilder var3 = new StringBuilder("step " + var1.step + " to " + var2 + ": " + var1.at.method_23854() + " " + this.space.tell(var1.at) + ", lava");

      for (class_2338 var5 : class_2338.method_10097(var1.at.method_10069(-2, -2, -2), var1.at.method_10069(2, 2, 2))) {
         if (this.space.at(var5.method_10263(), var5.method_10264(), var5.method_10260()) == 9) {
            var3.append(" | ").append(var5.method_23854()).append(' ').append(this.space.tell(var5));
         }
      }

      this.dangerAt = var3.toString();
   }

   private class_243 point(class_243 var1, class_2338 var2) {
      class_243 var3 = null;
      double var4 = -1.0;

      for (class_2350 var9 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         class_243 var10 = new class_243(
            across(var1.field_1352, var2.method_10263(), var9.method_10148()),
            across(var1.field_1351, var2.method_10264(), var9.method_10164()),
            across(var1.field_1350, var2.method_10260(), var9.method_10165())
         );
         class_243 var11 = var1.method_1020(var10);
         double var12 = var11.field_1352 * var9.method_10148() + var11.field_1351 * var9.method_10164() + var11.field_1350 * var9.method_10165();
         if (!(var12 <= 0.02)
            && !q.solid(
               this.soon.at(var2.method_10263() + var9.method_10148(), var2.method_10264() + var9.method_10164(), var2.method_10260() + var9.method_10165())
            )) {
            double var14 = var12 / var11.method_1033() + (var9.method_10166().method_10179() ? 0.25 : 0.0);
            if (var14 > var4) {
               var4 = var14;
               var3 = var10;
            }
         }
      }

      class_243 var16 = class_243.method_24953(var2);
      if (var3 == null) {
         return var16;
      } else if (this.aim == 0) {
         return var3;
      } else {
         double var17 = this.aim * 2.4;
         boolean var18 = Math.abs(var3.field_1352 - var16.field_1352) > 0.45;
         boolean var19 = Math.abs(var3.field_1351 - var16.field_1351) > 0.45;
         return new class_243(
            var18 ? var3.field_1352 : var16.field_1352 + Math.cos(var17) * 0.33,
            var19 ? var3.field_1351 : var16.field_1351 + Math.sin(var17) * 0.33,
            !var18 && !var19 ? var3.field_1350 : var16.field_1350 + (var18 ? Math.cos(var17) : Math.sin(var17)) * 0.33
         );
      }
   }

   private static double across(double var0, int var2, int var3) {
      return var3 != 0 ? var2 + 0.5 + var3 * 0.5 : class_3532.method_15350(var0, var2 + 0.13, var2 + 0.87);
   }

   static void lookAt(class_746 var0, class_243 var1, class_243 var2) {
      double var3 = var2.field_1352 - var1.field_1352;
      double var5 = var2.field_1351 - var1.field_1351;
      double var7 = var2.field_1350 - var1.field_1350;
      double var9 = Math.hypot(var3, var7);
      float var11 = (float)(-Math.toDegrees(Math.atan2(var5, var9)));
      float var12 = var9 < 0.35 && Math.abs(var5) > 0.5 ? var0.method_36454() : (float)Math.toDegrees(Math.atan2(-var3, var7));
      B2.m16(var12, var11);
   }

   private boolean hold(class_310 var1, class_746 var2, dp var3) {
      if (!i.ready(var1, var2)) {
         return false;
      } else if (var3.tool == -1) {
         return true;
      } else if (var3.toolLeft < 0.02 && !this.freeing) {
         return false;
      } else if (var3.tool >= 9) {
         o.toHotbar(var1, var2, var3.tool, var3.hotbarRoom(var2));
         return false;
      } else if (var2.method_31548().method_67532() != var3.tool) {
         var2.method_31548().method_61496(var3.tool);
         return false;
      } else {
         return true;
      }
   }

   boolean digging(class_310 var1, class_746 var2) {
      if (this.armed && this.target != null && (this.state == dz.m.GOING || this.freeing) && var2.method_31548().method_67532() == this.toolSlot) {
         class_2338 var3 = var1.field_1765 instanceof class_3965 var4 && var4.method_17783() == class_240.field_1332 ? var4.method_17777() : null;
         this.progress(var1, var2, this.target, var3);
         if (!this.armed || var1.field_1765 == null) {
            return false;
         } else if (var1.field_1765.method_17783() == class_240.field_1333) {
            return true;
         } else if (var3 == null) {
            return false;
         } else {
            return !this.drill
                  || a.faces(var2.method_36454(), this.targetX)
                  || !this.freeing
                     && this.plan != null
                     && var3.method_10264() > this.plan.steps().get(this.at).y()
                     && dv.safeToOpen(this.space, var3.method_10263(), var3.method_10264(), var3.method_10260(), true, !this.targetX)
               ? this.mayDig(var3)
               : false;
         }
      } else {
         return false;
      }
   }

   private boolean mayDig(class_2338 var1) {
      class_2338 var2 = this.target;
      if (this.freeing) {
         return var1.equals(var2);
      } else if (this.shy.containsKey(var1)) {
         return false;
      } else if (var2 != null && this.plan != null) {
         byte var3 = this.space.at(var1.method_10263(), var1.method_10264(), var1.method_10260());
         if (!q.diggable(var3) && var3 != 0 && var3 != 8) {
            return false;
         } else {
            dv.i var4 = this.plan.steps().get(this.at);
            if (this.drill && !var1.equals(var2) && !overlap(var1, var2, var4.y(), this.targetX)) {
               return false;
            } else {
               boolean var5 = var1.equals(var2)
                  || Math.abs(var1.method_10263() - var2.method_10263())
                           + Math.abs(var1.method_10264() - var2.method_10264())
                           + Math.abs(var1.method_10260() - var2.method_10260())
                        <= 2
                     && (var1.method_10264() >= var4.y() || var2.method_10264() < var4.y());
               return var5 && dv.safeToOpen(this.space, var1.method_10263(), var1.method_10264(), var1.method_10260(), this.drill, this.targetX);
            }
         }
      } else {
         return false;
      }
   }

   static boolean overlap(class_2338 var0, class_2338 var1, int var2, boolean var3) {
      return var0.method_10264() > var2
         && a.takes(var0.method_10263(), var0.method_10264(), var0.method_10260(), var3, var1.method_10263(), var1.method_10264(), var1.method_10260());
   }

   static void walk(class_746 var0, double var1, double var3, boolean var5, boolean var6) {
      class_243 var7 = var0.method_18798();
      class_10185 var8 = de.towards(
         var1 - var0.method_23317(),
         var3 - var0.method_23321(),
         var7.field_1352,
         var7.field_1350,
         var0.method_36454(),
         var0.method_24828(),
         var5,
         var6,
         var0.field_3913.field_54155
      );
      B2.m13(var8.comp_3159(), var8.comp_3160(), var8.comp_3161(), var8.comp_3162(), var8.comp_3163(), var8.comp_3165());
   }

   String describe() {
      return this.state
         + " step "
         + this.at
         + "/"
         + (this.plan == null ? 0 : this.plan.steps().size() - 1)
         + " target "
         + (this.target == null ? "-" : this.target.method_23854())
         + " armed "
         + this.armed
         + " tries "
         + this.tries
         + (this.runner.running() ? " running" : "")
         + (this.why.isEmpty() ? "" : " (" + this.why + ")");
   }

   private interface b {
      dv.m plan(q var1, dv.f var2, int var3, int var4, int var5);
   }

   record l(int x, int y, int z, boolean drill, boolean alongX) {
      boolean takes(int var1, int var2, int var3) {
         return this.drill ? a.takes(this.x, this.y, this.z, this.alongX, var1, var2, var3) : var1 == this.x && var2 == this.y && var3 == this.z;
      }
   }

   static enum m {
      IDLE,
      PLANNING,
      GOING,
      THERE,
      STUCK;
   }

   private static final class r {
      final dz.l cut;
      final class_2248 was;
      final int stood;
      final boolean late;
      int at;
      boolean answered;
      boolean sure;
      boolean back;
      boolean told;
      boolean columnAbove;
      boolean checkedFall;
      String how = "";

      r(dz.l var1, class_2248 var2, int var3, int var4, boolean var5) {
         this.cut = var1;
         this.was = var2;
         this.at = var3;
         this.stood = var4;
         this.late = var5;
      }

      boolean takes(int var1, int var2, int var3) {
         return this.late ? var1 == this.cut.x && var2 == this.cut.y && var3 == this.cut.z : this.cut.takes(var1, var2, var3);
      }
   }

   record w(String why, int step, class_2338 at) {
   }
}