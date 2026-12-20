package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1542;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2238;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2281;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2480;
import net.minecraft.class_2531;
import net.minecraft.class_2680;
import net.minecraft.class_2745;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3708;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

final class t {
   private static final int AROUND = 24;
   private static final int HIGH = 14;
   private static final int WAY = 500;
   private static final int AIM = 45;
   private static final int OPEN = 40;
   private static final int SETTLE = 5;
   private static final int REST = 6;
   private static final int MORE = 140;
   private static final int LONGEST = 2000;
   private static final int TOUCHES = 3;
   private static final int MENU = 25;
   private static final int ANSWER = 60;
   private static final int COUNTED = 22;
   private static final int SIDES = 2;
   private static final int WAYS = 7;
   private static final int CLICKS = 2;
   private static final double REACH = 4.2;
   private t.v state = t.v.IDLE;
   private dy.x verdict = dy.x.UNSURE;
   private final List<class_2338> chests = new ArrayList<>();
   private final Set<class_2338> had = new HashSet<>();
   private z.l site;
   private class_2338 chest;
   private class_243 point;
   private int ticks;
   private int since;
   private int spawners;
   private int boxes;
   private int beacons;
   private int shut;
   private int wayTries;
   private dy.t sample = new dy.t();
   private dt.i damage = dt.i.CLEAR;
   private boolean incomplete;
   private final Set<class_2338> sampled = new HashSet<>();
   private class_437 mine;
   private d5 known;
   private d.v mask;
   private final Deque<d5.m> doubts = new ArrayDeque<>();
   private d5.m touch;
   private int touches;
   private int menuAt;
   private int clicks;
   private boolean real;
   private boolean uncover;

   boolean working() {
      return this.state != t.v.IDLE;
   }

   dy.x finish(class_310 var1, z.l var2, boolean var3) {
      if (var1.field_1687 == null || this.incomplete) {
         return dy.x.UNSURE;
      } else if (this.damage != dt.i.CLEAR) {
         return dy.x.RAIDED;
      } else if (this.verdict != dy.x.WHOLE && !var3) {
         return this.verdict;
      } else {
         this.scan(var1.field_1687, var2);
         if (this.damage != dt.i.CLEAR) {
            return dy.x.RAIDED;
         } else if (this.incomplete || !this.chests.containsAll(this.sampled)) {
            return dy.x.UNSURE;
         } else if (var2.storage() <= 0 && this.chests.isEmpty() && this.shut <= 0 && this.had.isEmpty()) {
            return !var3 && this.spawners <= 0 && this.beacons <= 0 ? dy.x.UNSURE : dy.x.WHOLE;
         } else {
            return this.sample.verdict(0);
         }
      }
   }

   boolean owns(class_437 var1) {
      return var1 != null
         && (
            var1 == this.mine
               || (this.state == t.v.OPENING || this.state == t.v.TOUCHED || this.state == t.v.SETTLING)
                  && var1 instanceof class_465
                  && !(var1 instanceof class_490)
         );
   }

   boolean touching() {
      return this.working() && (this.touch != null || this.state == t.v.SETTLING);
   }

   void begin(class_310 var1, class_746 var2, z.l var3, d5 var4, j var5, d.v var6) {
      this.stop(var1);
      this.mask = var6;
      this.ticks = this.since = this.touches = 0;
      this.sample = new dy.t();
      this.sampled.clear();
      this.incomplete = false;
      this.damage = dt.i.CLEAR;
      this.had.clear();
      this.site = var3;
      this.known = var4;
      this.real = this.uncover = false;
      this.doubts.clear();
      var4.of(var3, d5.r.DOUBT)
         .stream()
         .filter(this::allowed)
         .filter(var1x -> var5 == null || !var5.shut(var1x.x(), var1x.z()))
         .sorted(Comparator.comparingDouble(var1x -> var1x.away(var2.method_73189())))
         .forEach(this.doubts::add);
      if (!this.doubts.isEmpty()) {
         this.verdict = dy.x.UNSURE;
         this.touch(var2);
      } else {
         this.count(var1, var3);
         if (this.verdict == dy.x.LOOK) {
            this.next(var2);
         } else if (this.verdict == dy.x.WHOLE && var1.field_1687 != null) {
            this.uncover(var1.field_1687, var2, var3, var4);
         }
      }
   }

   private boolean allowed(d5.m var1) {
      return this.mask == null || this.mask.accepts(var1.x(), var1.y(), var1.z());
   }

   private void uncover(class_638 var1, class_746 var2, z.l var3, d5 var4) {
      List<d5.m> var5 = var4.of(var3, d5.r.OWN).stream().filter(this::allowed).toList();
      if (!var5.isEmpty() && var3.storage() + var3.machines() <= 0) {
         for (d5.m var7 : var5) {
            for (class_2350 var11 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
               if (!var1.method_8320(new class_2338(var7.x(), var7.y(), var7.z()).method_10093(var11)).method_26216()) {
                  return;
               }
            }
         }

         d5.m var12 = var5.stream().min(Comparator.comparingDouble(var1x -> var1x.away(var2.method_73189()))).orElseThrow();
         this.uncover = true;
         this.chest = new class_2338(var12.x(), var12.y(), var12.z());
         this.point = null;
         this.wayTries = 0;
         this.state = t.v.GOING;
         this.since = this.ticks;
      }
   }

   private void touch(class_746 var1) {
      d5.m var2 = !this.real && this.touches < 3 ? this.doubts.poll() : null;
      this.touch = var2;
      this.since = this.ticks;
      dg.listen(null);
      if (var2 == null) {
         this.chest = null;
         this.state = t.v.SETTLING;
      } else {
         this.touches++;
         this.clicks = 0;
         this.chest = new class_2338(var2.x(), var2.y(), var2.z());
         this.point = null;
         this.wayTries = 0;
         this.state = t.v.GOING;
      }
   }

   private void answer(class_310 var1, class_746 var2, class_2338 var3) {
      B2.m13(false, false, false, false, false, false);
      int var4 = this.ticks - this.since;
      if (var1.field_1755 instanceof class_465 var5 && !(var5 instanceof class_490) && var2.field_7512 != var2.field_7498) {
         if (this.mine == null) {
            this.mine = var5;
            this.menuAt = this.ticks;
         }

         if (this.ticks - this.menuAt >= 5) {
            this.close(var1);
            i.giveBack(var1);
            this.result(true, "its menu opened");
         }
      } else {
         if (!var1.field_1687.method_8320(var3).method_27852(class_2246.field_10260)) {
            this.result(false, "the server says there is something else");
         } else if (dg.answered() && var4 > 25) {
            this.result(true, "the server says so");
         } else if (var4 > 60) {
            if (this.clicks < 2) {
               this.state = t.v.AIMING;
               this.since = this.ticks;
            } else {
               this.unknown("no answer");
            }
         }
      }
   }

   private void unknown(String var1) {
      d5.m var2 = this.touch;
      if (var2 != null && !var2.edge()) {
         this.result(true, var1 + ", but this is not by an edge");
      } else {
         if (var2 != null) {
            d0.say("Auto Base Finder: the spawner at {} {} {} stays a question: {}", var2.x(), var2.y(), var2.z(), var1);
         }

         this.skip();
      }
   }

   private void result(boolean var1, String var2) {
      d5.m var3 = this.touch;
      if (var3 != null && this.known != null) {
         d0.say("Auto Base Finder: the spawner at {} {} {} is {}: {}", var3.x(), var3.y(), var3.z(), var1 ? "real" : "not there", var2);
         this.known.touched(var3, var1);
         this.real |= var1;
      }

      this.skip();
   }

   void now(z.l var1) {
      this.site = var1;
   }

   private void count(class_310 var1, z.l var2) {
      if (var1.field_1687 == null) {
         this.verdict = dy.x.UNSURE;
      } else {
         this.scan(var1.field_1687, var2);
         this.chests.removeAll(this.had);
         this.verdict = this.damage != dt.i.CLEAR
            ? dy.x.RAIDED
            : (this.incomplete ? dy.x.UNSURE : dy.seen(this.spawners, this.beacons, this.chests.size(), this.shut + this.had.size()));
         d0.say(
            "Auto Base Finder: {} spawners, {} beacons, {} chests to look into ({} boxes) and {} shut ones there: {}",
            this.spawners,
            this.beacons,
            this.chests.size(),
            this.boxes,
            this.shut,
            this.verdict
         );
      }
   }

   private boolean more(class_310 var1, class_746 var2) {
      z.l var3 = this.site;
      if (var3 == null) {
         return false;
      } else {
         this.count(var1, var3);
         if (this.verdict == dy.x.WHOLE || this.damage != dt.i.CLEAR || this.incomplete) {
            this.state = t.v.IDLE;
            return true;
         } else if (this.verdict == dy.x.LOOK) {
            this.next(var2);
            return true;
         } else {
            return false;
         }
      }
   }

   private void scan(class_638 var1, z.l var2) {
      this.spawners = this.known == null
         ? 0
         : (int)this.known
            .of(var2, d5.r.OWN)
            .stream()
            .filter(this::allowed)
            .filter(var1x -> var1.method_8320(new class_2338(var1x.x(), var1x.y(), var1x.z())).method_27852(class_2246.field_10260))
            .count();
      this.boxes = this.beacons = this.shut = 0;
      this.chests.clear();
      dt var3 = new dt();
      int var4 = class_3532.method_15357(var2.x());
      int var5 = class_3532.method_15357(var2.y());
      int var6 = class_3532.method_15357(var2.z());
      class_2339 var7 = new class_2339();

      for (int var8 = -14; var8 <= 14; var8++) {
         for (int var9 = -24; var9 <= 24; var9++) {
            for (int var10 = -24; var10 <= 24; var10++) {
               var7.method_10103(var4 + var10, var5 + var8, var6 + var9);
               if (!var1.method_31606(var7)) {
                  if (!var1.method_8393(var7.method_10263() >> 4, var7.method_10260() >> 4)) {
                     if (Math.abs(var10) <= 9 && Math.abs(var9) <= 9) {
                        this.incomplete = true;
                     }
                  } else if (this.mask == null || this.mask.accepts(var7.method_10263(), var7.method_10264(), var7.method_10260())) {
                     class_2680 var11 = var1.method_8320(var7);
                     class_2248 var12 = var11.method_26204();
                     var3.put(
                        var10,
                        var8,
                        var9,
                        (byte)(var11.method_26215()
                           ? (dh.cut(var7) ? 5 : 1)
                           : (
                              var11.method_27852(class_2246.field_10540)
                                 ? 4
                                 : (
                                    !(var12 instanceof class_2281) && !(var12 instanceof class_3708) && !(var12 instanceof class_2480)
                                       ? (var11.method_26216() ? 2 : 5)
                                       : 3
                                 )
                           ))
                     );
                     if (!var11.method_26215()) {
                        if (var11.method_26204() instanceof class_2480) {
                           this.boxes++;
                           class_2338 var13 = var7.method_10093((class_2350)var11.method_11654(class_2480.field_11496));
                           if (var1.method_8320(var13).method_26220(var1, var13).method_1110()) {
                              this.chests.add(var7.method_10062());
                           } else {
                              this.shut++;
                           }
                        } else if (var11.method_26204() instanceof class_2238) {
                           this.beacons++;
                        } else if (var11.method_26204() instanceof class_3708) {
                           this.chests.add(var7.method_10062());
                        } else if (var11.method_26204() instanceof class_2281 && var11.method_11654(class_2281.field_10770) != class_2745.field_12571) {
                           if (!(var11.method_26204() instanceof class_2531) && opens(var1, var7, var11)) {
                              this.chests.add(var7.method_10062());
                           } else {
                              this.shut++;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      class_238 var14 = new class_238(new class_2338(var4, var5, var6)).method_1009(24.0, 14.0, 24.0);

      for (class_1297 var16 : var1.method_8390(
         class_1297.class,
         var14,
         var0 -> var0.method_5805()
            && (var0 instanceof class_1511 || var0 instanceof class_1542 var1x && var1x.method_6983().method_31574(class_1802.field_8301))
      )) {
         if (this.mask == null || this.mask.accepts(var16.method_23317(), var16.method_23318(), var16.method_23321())) {
            var3.crystal(var16.method_31477() - var4, var16.method_31478() - var5, var16.method_31479() - var6, var16 instanceof class_1542);
         }
      }

      this.sample.seen(this.chests.size() + this.shut);
      this.damage = var3.reason();
      if (this.damage != dt.i.CLEAR) {
         d0.say("Auto Base Finder: raid damage {}", this.damage);
      }
   }

   private static boolean opens(class_638 var0, class_2338 var1, class_2680 var2) {
      return class_2281.method_9756(var0, var1)
         ? false
         : var2.method_11654(class_2281.field_10770) == class_2745.field_12569
            || !class_2281.method_9756(var0, var1.method_10093(class_2281.method_9758(var2)));
   }

   private void next(class_746 var1) {
      this.verdict = this.sample.verdict(this.chests.size());
      if (this.verdict != dy.x.LOOK) {
         if (this.verdict != dy.x.WHOLE && this.sampled.size() < 4 && this.state != t.v.WAITING) {
            this.state = t.v.WAITING;
            this.since = this.ticks;
         } else {
            d0.say("Auto Base Finder: {}: {}", this.sample, this.verdict);
            this.state = t.v.IDLE;
            this.chest = null;
         }
      } else {
         class_2338 var2 = var1.method_24515();
         class_1937 var3 = var1.method_73183();
         this.chest = this.chests.stream().min(Comparator.comparingDouble(var3x -> this.cost(var3, var2, var3x))).orElseThrow();
         this.chests.remove(this.chest);
         this.had.add(this.chest);
         this.point = null;
         this.wayTries = 0;
         this.state = t.v.GOING;
         this.since = this.ticks;
      }
   }

   private double cost(class_1922 var1, class_2338 var2, class_2338 var3) {
      class_2248 var4 = var1.method_8320(var3).method_26204();
      double var5 = 8.0;
      int var7 = 0;

      for (class_2338 var9 : this.had) {
         var5 = Math.min(var5, Math.sqrt(var9.method_10262(var3)));
         var7 += var1.method_8320(var9).method_27852(var4) ? 1 : 0;
      }

      return Math.sqrt(var3.method_10262(var2)) + 5.0 * var7 - 1.2 * var5 - (var4 instanceof class_2480 ? 16.0 : 0.0);
   }

   void stop(class_310 var1) {
      this.close(var1);
      dg.listen(null);
      this.state = t.v.IDLE;
      this.chest = null;
      this.touch = null;
   }

   private void close(class_310 var1) {
      class_437 var2 = this.mine;
      this.mine = null;
      if (var2 != null && var1.field_1755 == var2 && var1.field_1724 != null) {
         var1.field_1724.method_7346();
      }
   }

   void tick(class_310 var1, class_746 var2, dp var3, dz var4) {
      if (this.state == t.v.WAITING && var1.field_1687 != null) {
         this.ticks++;
         var4.survey(var2, 2.0);
         int var7 = this.ticks - this.since;
         if ((var7 % 20 != 0 || !this.more(var1, var2)) && var7 >= 140) {
            this.next(var2);
         }
      } else {
         z.l var5 = this.site;
         if (this.state == t.v.SETTLING && var5 != null) {
            this.ticks++;
            B2.m13(false, false, false, false, var2.method_5799(), false);
            if (var1.field_1755 != null && var1.field_1755 != this.mine && this.owns(var1.field_1755)) {
               this.mine = var1.field_1755;
            }

            this.close(var1);
            if (this.ticks - this.since > 22) {
               i.giveBack(var1);
               this.count(var1, var5);
               if (this.verdict == dy.x.LOOK) {
                  this.next(var2);
               } else {
                  this.state = t.v.IDLE;
               }
            }
         } else {
            class_2338 var6 = this.chest;
            if (this.state == t.v.IDLE || var6 == null || var1.field_1687 == null || var1.field_1761 == null) {
               this.state = t.v.IDLE;
            } else if (this.state == t.v.AIMING && !i.room(var1)) {
               B2.m13(false, false, false, false, var2.method_5799(), false);
            } else if (++this.ticks > 2000) {
               var4.stop();
               this.close(var1);
               this.verdict = dy.x.UNSURE;
               this.state = t.v.IDLE;
            } else {
               switch (this.state) {
                  case GOING:
                     this.go(var1, var2, var3, var4, var6);
                     break;
                  case AIMING:
                     this.aim(var1, var2, var3, var6);
                     break;
                  case OPENING:
                     this.wait(var1, var2);
                     break;
                  case READING:
                     this.look(var1, var2);
                     break;
                  case RESTING:
                     B2.m13(false, false, false, false, var2.method_5799(), false);
                     if (this.ticks - this.since <= 6) {
                        return;
                     }

                     if (this.uncover) {
                        this.uncover = false;
                        this.state = t.v.IDLE;
                     } else if (this.touch != null) {
                        this.touch(var2);
                     } else {
                        this.next(var2);
                     }
                  case WAITING:
                  default:
                     break;
                  case TOUCHED:
                     this.answer(var1, var2, var6);
               }
            }
         }
      }
   }

   private void go(class_310 var1, class_746 var2, dp var3, dz var4, class_2338 var5) {
      if (this.touch != null && !var1.field_1687.method_8320(var5).method_27852(class_2246.field_10260)) {
         var4.stop();
         this.result(false, "gone with more of it in sight");
      } else {
         this.point = !var2.method_24828() && !var2.method_5799() ? null : face(var1.field_1687, var2, var5, this.touch != null || this.uncover);
         if (this.point != null) {
            var4.stop();
            if (this.uncover) {
               this.skip();
            } else {
               this.state = t.v.AIMING;
               this.since = this.ticks;
            }
         } else {
            boolean var6 = this.touch != null || this.uncover;
            if (this.ticks - this.since <= (var6 ? 1000 : 500) && !var1.field_1687.method_8320(var5).method_26215()) {
               if (var4.state() == dz.m.IDLE) {
                  boolean var7 = this.wayTries >= 2;
                  class_2338 var8 = var7 ? side(var2, var5, this.wayTries - 2) : var5;
                  var4.to(
                     var2,
                     var3,
                     var8.method_10263(),
                     var8.method_10264(),
                     var8.method_10260(),
                     var7 ? 0 : (this.wayTries == 0 ? 3 : 1),
                     Math.min(var5.method_10264(), var2.method_31478()) - 2,
                     Math.max(var5.method_10264(), var2.method_31478()) + 6,
                     14
                  );
               }

               var4.tick(var1, var2, var3);
               if (var4.state() == dz.m.THERE || var4.state() == dz.m.STUCK) {
                  boolean var9 = var4.state() == dz.m.THERE;
                  var4.stop();
                  if (!var9 && this.wayTries < 2 || ++this.wayTries >= (var6 ? 7 : 2)) {
                     this.lost();
                  }
               }
            } else {
               var4.stop();
               this.lost();
            }
         }
      }
   }

   private void lost() {
      if (this.touch != null) {
         this.unknown("no way up to it");
      } else {
         this.skip();
      }
   }

   static class_2338 side(class_746 var0, class_2338 var1, int var2) {
      return sides(var0.method_23317(), var0.method_23318(), var0.method_23321(), var1).get(var2);
   }

   static List<class_2338> sides(double var0, double var2, double var4, class_2338 var6) {
      ArrayList<class_2338> var7 = new ArrayList<>(List.of(var6.method_10095(), var6.method_10072(), var6.method_10067(), var6.method_10078()));
      var7.sort(
         Comparator.comparingDouble(
            var6x -> Math.abs(var6x.method_10263() + 0.5 - var0) + Math.abs(var6x.method_10264() - var2) + Math.abs(var6x.method_10260() + 0.5 - var4)
         )
      );
      var7.add(var6.method_10084());
      return var7;
   }

   private void aim(class_310 var1, class_746 var2, dp var3, class_2338 var4) {
      B2.m13(false, false, false, false, var2.method_5799(), false);
      if (this.touch != null) {
         i.harmless(var2, var3);
      }

      class_243 var5 = this.point;
      if (var5 != null && this.ticks - this.since <= 45) {
         dz.lookAt(var2, var2.method_33571(), var5);
         if (this.ticks - this.since >= 4
            && !var2.method_5715()
            && i.room(var1)
            && i.ready(var1, var2)
            && var2.method_76762(1.0F, var2) instanceof class_3965 var6
            && var6.method_17783() == class_240.field_1332
            && same(var1.field_1687, var6.method_17777(), var4)) {
            i.setAside(var1);
            if (this.touch != null) {
               dg.listen(var4);
               this.clicks++;
               if (!i.useOn(var1, var2, var6, true)) {
                  this.lost();
               } else {
                  this.state = t.v.TOUCHED;
                  this.since = this.ticks;
               }
            } else if (!i.useOn(var1, var2, var6, false)) {
               this.skip();
            } else {
               this.state = t.v.OPENING;
               this.since = this.ticks;
            }
         }
      } else {
         this.lost();
      }
   }

   private static boolean same(class_638 var0, class_2338 var1, class_2338 var2) {
      if (var1.equals(var2)) {
         return true;
      } else {
         class_2680 var3 = var0.method_8320(var2);
         return var3.method_26204() instanceof class_2281
            && var3.method_11654(class_2281.field_10770) != class_2745.field_12569
            && var1.equals(var2.method_10093(class_2281.method_9758(var3)));
      }
   }

   private void wait(class_310 var1, class_746 var2) {
      B2.m13(false, false, false, false, false, false);
      if (var1.field_1755 instanceof class_465 var3 && !(var3 instanceof class_490) && var2.field_7512 != var2.field_7498) {
         this.mine = var3;
         this.state = t.v.READING;
         this.since = this.ticks;
      } else if (this.ticks - this.since > 40) {
         this.skip();
      }
   }

   private void look(class_310 var1, class_746 var2) {
      B2.m13(false, false, false, false, false, false);
      if (var1.field_1755 == this.mine && var2.field_7512 != var2.field_7498) {
         if (this.ticks - this.since >= 5) {
            int var3 = 0;
            int var4 = 0;

            for (class_1735 var6 : var2.field_7512.field_7761) {
               class_1799 var7 = var6.method_7677();
               if (var6.field_7871 != var2.method_31548() && !var7.method_7960()) {
                  var4++;
                  var3 += dy.worth(class_7923.field_41178.method_10221(var7.method_7909()).method_12832());
               }
            }

            if (this.chest != null && this.sampled.add(this.chest)) {
               this.sample.add(var3);
            }

            d0.say("Auto Base Finder: a chest with {} stacks, worth {}", var4, var3);
            this.close(var1);
            i.giveBack(var1);
            this.state = t.v.RESTING;
            this.since = this.ticks;
         }
      } else {
         this.mine = null;
         this.skip();
      }
   }

   private void skip() {
      this.state = t.v.RESTING;
      this.since = this.ticks;
   }

   private static class_243 face(class_638 var0, class_746 var1, class_2338 var2, boolean var3) {
      class_243 var4 = var1.method_33571();
      class_243 var5 = class_243.method_24953(var2);
      if (var4.method_1022(var5) > 4.8) {
         return null;
      } else {
         class_243 var6 = null;
         double var7 = 1.0E9;

         for (class_2350 var12 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            for (double var16 : new double[]{0.0, -0.28, 0.28}) {
               double var18 = var3 ? 0.49 : 0.43;
               double var20 = var12 == class_2350.field_11036 && !var3 ? 0.37 : 0.49;
               class_243 var22 = var5.method_1031(
                  var12.method_10148() * var18 + (var12.method_10148() == 0 ? var16 : 0.0),
                  var12.method_10164() * var20,
                  var12.method_10165() * var18 + (var12.method_10148() != 0 ? var16 : 0.0)
               );
               double var23 = var4.method_1022(var22);
               if (!(var23 > 4.2) && !(var23 >= var7)) {
                  class_243 var25 = var22.method_1019(var22.method_1020(var4).method_1029().method_1021(0.2));
                  class_3965 var26 = var0.method_17742(new class_3959(var4, var25, class_3960.field_17559, class_242.field_1348, var1));
                  if (var26.method_17783() == class_240.field_1332 && same(var0, var26.method_17777(), var2)) {
                     var6 = var22;
                     var7 = var23;
                  }
               }
            }
         }

         return var6;
      }
   }

   private static enum v {
      IDLE,
      GOING,
      AIMING,
      OPENING,
      READING,
      RESTING,
      WAITING,
      TOUCHED,
      SETTLING;
   }
}