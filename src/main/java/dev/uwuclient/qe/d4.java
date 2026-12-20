package dev.uwuclient.qe;

import dev.uwuclient.qo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.class_11473;
import net.minecraft.class_11908;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_364;
import net.minecraft.class_4069;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

final class d4 {
   private static final int MENU_WAIT = 100;
   private static final int SETTLE = 5;
   private static final int RESULT_WAIT = 70;
   private static final int ANSWER_WAIT = 45;
   private static final int LONGEST = 3000;
   private static final int CLOSE_WAIT = 12;
   private d4.q state = d4.q.IDLE;
   private d4.x want;
   private String why = "";
   private final dn brain = new dn();
   private boolean auction;
   private double budget;
   double spent;
   private double paid;
   private int bought;
   private int ticks;
   private int sentAt;
   private int contentAt;
   private int clickedAt;
   private int pendingAt = -1;
   private int refused;
   private double pending;
   private int had;
   private int content;
   private int clickedMenu = -1;
   private int clickedContent;
   private int closedAt;
   private int boughtAt;
   private int endedAt = -1073741824;
   private class_437 screen;
   private boolean tooDear;
   private boolean logged;

   d4.q state() {
      return this.state;
   }

   boolean working() {
      return this.state != d4.q.IDLE && this.state != d4.q.DONE && this.state != d4.q.FAILED;
   }

   String why() {
      return this.why;
   }

   d4.x want() {
      return this.want;
   }

   boolean owns(class_437 var1) {
      return this.working() && var1 != null && this.serverMenu(var1);
   }

   void begin(d4.x var1, double var2) {
      this.want = var1;
      this.budget = var2;
      this.state = d4.q.ASK;
      this.why = "";
      this.auction = false;
      this.tooDear = false;
      this.logged = false;
      this.brain.forget();
      this.ticks = 0;
      this.sentAt = 0;
      this.closedAt = this.boughtAt = this.contentAt = 0;
      this.clickedAt = -20;
      this.clickedMenu = -1;
      this.pendingAt = -1;
      this.refused = 0;
      this.paid = 0.0;
      this.bought = 0;
      this.pending = 0.0;
      this.had = -1;
      this.screen = null;
   }

   double paid() {
      return this.paid;
   }

   int bought() {
      return this.bought;
   }

   void stop(class_310 var1) {
      if (this.working()) {
         this.close(var1);
      }

      if (this.state != d4.q.IDLE && var1.field_1724 != null) {
         this.endedAt = var1.field_1724.field_6012;
      }

      this.state = d4.q.IDLE;
      this.want = null;
   }

   boolean tidy(class_310 var1, class_746 var2) {
      int var3 = var2.field_6012 - this.endedAt;
      if (!this.working() && var3 >= 0 && var3 <= 60 && var1.field_1755 != null && this.serverMenu(var1.field_1755)) {
         this.close(var1);
         i.giveBack(var1);
         return true;
      } else {
         return false;
      }
   }

   private void fail(class_310 var1, String var2) {
      this.close(var1);
      this.why = var2;
      this.state = d4.q.FAILED;
      d0.say("Auto Base Finder: could not buy {}: {}", this.want == null ? "?" : this.want.name, var2);
   }

   private void close(class_310 var1) {
      if (var1.field_1724 != null && var1.field_1755 != null && this.serverMenu(var1.field_1755)) {
         this.closedAt = this.ticks;
         this.clickedMenu = -1;
         if (var1.field_1755 instanceof class_465) {
            var1.field_1724.method_7346();
         } else {
            var1.method_1507(null);
         }
      }
   }

   private boolean serverMenu(class_437 var1) {
      return var1 instanceof class_11473 || var1 instanceof class_465 && !(var1 instanceof class_490);
   }

   void tick(class_310 var1, class_746 var2) {
      d4.x var3 = this.want;
      if (this.working() && var3 != null) {
         if (++this.ticks > 3000) {
            this.fail(var1, "it took too long");
         } else {
            int var4 = count(var2, var3.what);
            if (this.had >= 0 && var4 > this.had) {
               this.bought = this.bought + (var4 - this.had);
               this.paid = this.paid + Math.max(0.0, this.pending);
               this.spent = this.spent + Math.max(0.0, this.pending);
               d0.say("Auto Base Finder: bought {} {} for {}", var4 - this.had, var3.name, ds.money(this.pending));
               this.had = var4;
               this.pending = 0.0;
               this.pendingAt = -1;
               this.boughtAt = this.ticks;
               if (var4 >= var3.enough) {
                  this.close(var1);
                  this.state = d4.q.DONE;
                  return;
               }
            }

            if (this.state == d4.q.OPENING && this.ticks - this.sentAt > 100) {
               this.next(var1, "no menu opened");
            } else {
               class_437 var5 = var1.field_1755;
               if (var5 != null && this.serverMenu(var5)) {
                  if (this.state != d4.q.ASK) {
                     int var6 = this.content(var5, var2);
                     if (var5 != this.screen || var6 != this.content) {
                        this.screen = var5;
                        this.content = var6;
                        this.contentAt = this.ticks;
                        this.state = d4.q.READING;
                     }

                     if (var5 instanceof class_465 && var2.field_7512.field_7763 == this.clickedMenu && var6 == this.clickedContent) {
                        if (this.ticks - this.clickedAt > 45) {
                           this.close(var1);
                           this.pendingAt = -1;
                           this.again();
                        }
                     } else {
                        if (this.pendingAt >= 0 && this.ticks - this.pendingAt > 70) {
                           this.pendingAt = -1;
                           if (++this.refused > 4) {
                              this.fail(var1, "the purchase did not go through");
                              return;
                           }

                           this.contentAt = this.ticks;
                        }

                        if (this.ticks - this.contentAt >= 5 && this.ticks - this.clickedAt >= 8 && this.state == d4.q.READING) {
                           this.read(var1, var2, var3, var5);
                        }
                     }
                  }
               } else {
                  if (this.state == d4.q.READING && this.ticks - this.contentAt > 12 && (this.pendingAt < 0 || this.ticks - this.pendingAt > 70)) {
                     if (this.pendingAt >= 0) {
                        this.pendingAt = -1;
                        this.again();
                     } else if (this.boughtAt > this.sentAt) {
                        this.state = d4.q.ASK;
                        this.screen = null;
                     } else {
                        this.fail(var1, "the menu was closed");
                     }
                  }
               }
            }
         }
      }
   }

   void endTick(class_310 var1) {
      d4.x var2 = this.want;
      if (this.state == d4.q.ASK && var2 != null && i.room(var1) && (this.closedAt <= 0 || this.ticks - this.closedAt >= 12)) {
         if (dev.uwuclient.oy.t.send(var1, this.auction ? "ah " + var2.search : "shop")) {
            i.setAside(var1);
            this.state = d4.q.OPENING;
            this.sentAt = this.ticks;
            this.contentAt = this.ticks;
            this.screen = null;
         }
      }
   }

   void heard(class_310 var1, String var2) {
      if (this.working() && (this.sentAt != 0 || this.state != d4.q.ASK)) {
         if (var2.contains("don't have enough money")
            || var2.contains("don't have enough funds")
            || var2.contains("not enough money")
            || var2.contains("cannot afford")
            || var2.contains("can't afford")) {
            this.fail(var1, "not enough money");
         } else if (!var2.contains("already bought") && !var2.contains("purchase failed") && !var2.contains("no longer available")) {
            if (this.state != d4.q.OPENING || !var2.contains("on cooldown") && !var2.contains("need to wait") && !var2.contains("in combat")) {
               if (this.state == d4.q.OPENING && (var2.contains("unknown command") || var2.contains("unknown or incomplete command"))) {
                  this.next(var1, "this server has no /" + (this.auction ? "ah" : "shop"));
               }
            } else {
               this.again();
            }
         } else {
            this.pendingAt = -1;
            this.contentAt = this.ticks;
            this.state = d4.q.READING;
            if (++this.refused > 8) {
               this.fail(var1, "somebody is quicker every time");
            }
         }
      }
   }

   private void again() {
      if (++this.refused > 8) {
         this.why = "the server does not open its shop";
         this.state = d4.q.FAILED;
      } else {
         this.state = d4.q.ASK;
         this.screen = null;
      }
   }

   private void next(class_310 var1, String var2) {
      if (!this.auction) {
         this.auction = true;
         this.brain.forget();
         this.close(var1);
         this.state = d4.q.ASK;
         this.screen = null;
         this.pendingAt = -1;
      } else {
         this.fail(var1, this.tooDear ? "it costs more than you allow" : var2);
      }
   }

   private void read(class_310 var1, class_746 var2, d4.x var3, class_437 var4) {
      String var5 = ds.plain(var4.method_25440().getString());
      if (var4 instanceof class_11473) {
         this.dialog(var1, var2, var3, var4, var5);
      } else {
         class_1703 var6 = var2.field_7512;
         List var7 = entries(var6, var2, var3.what);
         if (var7.isEmpty()) {
            if (this.ticks - this.contentAt > 60) {
               this.next(var1, "the menu stays empty");
            }
         } else {
            if (!this.logged || qo.DEV) {
               this.logged = true;
               log(var5, var7);
            }

            if (this.pendingAt >= 0 && var6.field_7763 == this.clickedMenu) {
               if (!dn.asks(var7)) {
                  return;
               }

               var5 = "confirm " + var5;
            }

            double var8 = Math.min(var3.most, this.budget - this.spent);
            dn.e var10 = this.brain.choose(var5, var7, var3.hints, var3.unit, var3.most, var1x -> var1x.price() <= this.budget - this.spent);
            if (var10.act() == dn.b.CONFIRM && var10.price() < 0.0 && this.pending <= 0.0) {
               this.next(var1, "a menu it does not know");
            } else {
               switch (var10.act()) {
                  case BUY:
                  case CONFIRM:
                     this.had = count(var2, var3.what);
                     this.pendingAt = this.ticks;
                     this.pending = var10.price() >= 0.0 ? var10.price() : this.pending;
                     this.click(var1, var2, var6, var10);
                     break;
                  case OPEN:
                     this.click(var1, var2, var6, var10);
                     break;
                  case TOO_DEAR:
                     this.tooDear = true;
                     this.next(var1, "it costs " + var10.why());
                     break;
                  case NOTHING:
                     this.next(var1, var8 <= 0.0 ? "that is all it may spend" : "nobody sells it");
               }
            }
         }
      }
   }

   private void click(class_310 var1, class_746 var2, class_1703 var3, dn.e var4) {
      if (var1.field_1761 != null && var4.slot() >= 0 && var4.slot() < var3.field_7761.size()) {
         d0.say("Auto Base Finder: {} slot {} ({}){}", var4.act(), var4.slot(), var4.why(), var4.price() >= 0.0 ? " at " + ds.money(var4.price()) : "");
         var1.field_1761.method_2906(var3.field_7763, var4.slot(), 0, class_1713.field_7790, var2);
         this.clickedAt = this.ticks;
         this.clickedMenu = var3.field_7763;
         this.clickedContent = var1.field_1755 == null ? 0 : this.content(var1.field_1755, var2);
      }
   }

   private void dialog(class_310 var1, class_746 var2, d4.x var3, class_437 var4, String var5) {
      ArrayList<class_4185> var6 = new ArrayList();
      ArrayList var7 = new ArrayList<>(List.of(var5));
      widgets(var4, var6, var7);
      class_4185 var8 = null;

      for (class_4185 var10 : var6) {
         String var11 = ds.plain(var10.method_25369().getString());
         if (var11.matches("(yes|confirm|buy|purchase|accept)\\b.*") && var10.field_22763) {
            var8 = var10;
            break;
         }
      }

      double var12 = ds.price(var7);
      if (var8 == null || var12 >= 0.0 && var12 > Math.min(var3.most, this.budget - this.spent) || var12 < 0.0 && this.pending <= 0.0) {
         this.next(var1, var8 == null ? "a menu it does not know" : "it costs " + ds.money(var12));
      } else {
         if (this.pendingAt < 0) {
            this.had = count(var2, var3.what);
         }

         this.pendingAt = this.ticks;
         if (var12 >= 0.0) {
            this.pending = var12;
         }

         this.clickedAt = this.ticks;
         d0.say("Auto Base Finder: says {} to {}", var8.method_25369().getString(), var5);
         var4.method_25395(var8);
         var8.method_25404(new class_11908(257, 0, 0));
      }
   }

   private static void widgets(class_4069 var0, List<class_4185> var1, List<String> var2) {
      for (class_364 var4 : var0.method_25396()) {
         if (var4 instanceof class_4185 var5) {
            var1.add(var5);
         } else if (var4 instanceof class_339 var6) {
            var2.add(ds.plain(var6.method_25369().getString()));
         }

         if (var4 instanceof class_4069 var7) {
            widgets(var7, var1, var2);
         }
      }
   }

   private static List<dn.i> entries(class_1703 var0, class_746 var1, Predicate<class_1799> var2) {
      ArrayList var3 = new ArrayList();

      for (class_1735 var5 : var0.field_7761) {
         class_1799 var6 = var5.method_7677();
         if (var5.field_7871 != var1.method_31548() && !var6.method_7960()) {
            ArrayList var7 = new ArrayList();
            class_9290 var8 = (class_9290)var6.method_58694(class_9334.field_49632);
            if (var8 != null) {
               var8.comp_2400().forEach(var1x -> var7.add(ds.plain(var1x.getString())));
            }

            var3.add(
               new dn.i(
                  var5.field_7874,
                  class_7923.field_41178.method_10221(var6.method_7909()).method_12832(),
                  var6.method_7947(),
                  ds.plain(var6.method_7964().getString()),
                  var7,
                  var2.test(var6)
               )
            );
         }
      }

      return var3;
   }

   private int content(class_437 var1, class_746 var2) {
      if (var1 instanceof class_11473) {
         return System.identityHashCode(var1);
      } else {
         int var3 = var2.field_7512.field_7763;

         for (class_1735 var5 : var2.field_7512.field_7761) {
            if (var5.field_7871 != var2.method_31548()) {
               var3 = var3 * 31 + class_1799.method_57355(var5.method_7677()) + var5.method_7677().method_7947();
            }
         }

         return var3;
      }
   }

   static int count(class_746 var0, Predicate<class_1799> var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         class_1799 var4 = var0.method_31548().method_5438(var3);
         var2 += !var4.method_7960() && var1.test(var4) ? var4.method_7947() : 0;
      }

      class_1799 var5 = var0.method_31548().method_5438(40);
      return !var5.method_7960() && var1.test(var5) ? var2 + var5.method_7947() : var2;
   }

   private static void log(String var0, List<dn.i> var1) {
      StringBuilder var2 = new StringBuilder();
      int var3 = 0;

      for (dn.i var5 : var1) {
         if (!var5.item().endsWith("glass_pane") || !var5.name().isBlank()) {
            if (++var3 <= 24) {
               var2.append(
                  String.format(
                     Locale.ROOT,
                     "%n  %d %s x%d \"%s\"%s%s",
                     var5.slot(),
                     var5.item(),
                     var5.count(),
                     var5.name(),
                     var5.price() >= 0.0 ? " " + ds.money(var5.price()) : "",
                     var5.wanted() ? " <" : ""
                  )
               );
            }
         }
      }

      d0.say("Auto Base Finder: menu \"{}\" with {} things{}", var0, var1.size(), var2);
   }

   static enum q {
      IDLE,
      ASK,
      OPENING,
      READING,
      DONE,
      FAILED;
   }

   record x(String name, String icon, Predicate<class_1799> what, List<String> hints, String search, int unit, double most, int enough) {
   }
}