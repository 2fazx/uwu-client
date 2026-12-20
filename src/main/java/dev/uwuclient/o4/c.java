package dev.uwuclient.o4;

import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.d;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import net.minecraft.class_1109;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_638;
import net.minecraft.class_746;

public final class c extends v implements dev.uwuclient.oy.r.w {
   private static final int SETTLE = 15;
   public static final int RESEND = 100;
   private static final double TELEPORT_SQ = 10000.0;
   private static final int MAX_UNANSWERED = 24;
   private static final String ICON = "navigation";
   public final dev.uwuclient.eb.k.v pill;
   public final dev.uwuclient.eb.k.v sound;
   public final t giveUp;
   private static Set<o.p> lastPicks = Set.of();
   private final Random random = new Random();
   private Set<o.p> targets;
   private Set<o.p> asked;
   private p seek;
   private p askedSeek;
   private p lastSeek;
   private List<String> outcomeNames = List.of();
   private p.h found;
   private boolean picking;
   private o.l pending;
   private o.l due;
   private int sinceSent;
   private int settle;
   private int sent;
   private int unanswered;
   private double lastX;
   private double lastZ;
   private class_638 lastLevel;
   private c.y phase = c.y.SENDING;
   private boolean holding;
   private boolean toldHidden;
   private c.u outcome;
   private o.p outcomeAt;
   private int outcomeJumps;
   private long outcomeTime;

   public c() {
      super("goliath_rtp", "Goliath RTP", "Pick goliaths on the map, and it uses /rtp until you land on one of them", "navigation", dev.uwuclient.eb.b.UTILITY);
      this.pill = this.section("Show").bool("pill", "On screen", "A small pill at the top of the screen with how the trip goes", true);
      this.sound = this.bool("sound", "Landing sound", "A bell when you land on one of them", true);
      this.giveUp = this.section("Limit")
         .number("give_up", "Give up after", "How many /rtp a trip tries before it stops", 200.0, 50.0, 1000.0, 10.0, t.j.unit(" /rtp"));
      dev.uwuclient.oy.t.install();
      dev.uwuclient.oy.r.register(this);
   }

   public void travelTo(Collection<o.p> var1) {
      LinkedHashSet var2 = new LinkedHashSet();

      for (o.p var4 : var1) {
         if (var4.region().hasRtp()) {
            var2.add(var4);
         }
      }

      if (!var2.isEmpty()) {
         lastPicks = Set.copyOf(var2);
         if (this.switchedOn()) {
            this.start(var2);
         } else {
            this.asked = var2;
            this.askedSeek = null;
            this.setEnabled(true);
         }
      }
   }

   public void find(Collection<String> var1, Collection<o.l> var2) {
      p var3 = new p(var1, var2);
      if (!var3.names().isEmpty() && var3.size() != 0) {
         if (this.switchedOn()) {
            this.startSeek(var3);
         } else {
            this.askedSeek = var3;
            this.asked = null;
            this.setEnabled(true);
         }
      }
   }

   void pickerClosed() {
      this.picking = false;
   }

   public static Set<o.p> lastPicks() {
      return lastPicks;
   }

   @Override
   protected void onEnable() {
      this.targets = null;
      this.seek = null;
      this.pending = null;
      this.due = null;
      Set var1 = this.asked;
      p var2 = this.askedSeek;
      this.asked = null;
      this.askedSeek = null;
      class_310 var3 = class_310.method_1551();
      if (var3.field_1724 == null || var3.method_1562() == null) {
         d.push(this.name(), "Join Donut SMP first", "navigation", false);
         var3.execute(() -> this.setEnabled(false));
      } else if (var2 != null) {
         this.startSeek(var2);
      } else if (var1 != null) {
         this.start(var1);
      } else {
         this.picking = true;
         var3.execute(() -> {
            if (this.switchedOn() && this.targets == null) {
               e.open(e.v.RTP, true);
            }
         });
      }
   }

   @Override
   protected void onDisable() {
      if ((this.targets != null || this.seek != null) && this.outcome == null) {
         this.end(c.u.STOPPED, null);
      }

      if (this.seek != null) {
         this.lastSeek = this.seek;
      }

      this.targets = null;
      this.seek = null;
      this.pending = null;
      this.due = null;
      this.picking = false;
      this.stopHolding();
   }

   private void start(Set<o.p> var1) {
      this.reset();
      this.targets = Set.copyOf(var1);
      if (var1.size() == 1) {
         o.p var2 = (o.p)var1.iterator().next();
         String var3 = var2.label();
         d.push(this.name(), B0.m50("Going to " + var3) + " · /rtp " + var2.region().rtp, "navigation", true);
      } else {
         d.push(this.name(), B0.m50("Going to one of " + var1.size() + " goliaths"), "navigation", true);
      }

      qo.LOGGER.info("Goliath RTP: going to {}", summary(var1));
   }

   private void startSeek(p var1) {
      p var2 = this.seek != null ? this.seek : this.lastSeek;
      long var3 = System.currentTimeMillis();
      var1.carryOver(var2, var3);
      this.reset();
      this.seek = var1;
      this.lastSeek = var1;
      List var5 = var1.names();
      String var6 = var5.size() == 1 ? B0.m50("Looking for " + (String)var5.getFirst()) : B0.m50("Looking for " + var5.size() + " players");
      d.push("Find players", var6, "search", true);
      qo.LOGGER
         .info(
            "Goliath RTP: looking for {} in {} ({} goliaths, {} of them struck off already)",
            new Object[]{var5, var1.regions(), var1.size(), var1.looked(var3)}
         );
   }

   private void reset() {
      class_310 var1 = class_310.method_1551();
      this.targets = null;
      this.seek = null;
      this.found = null;
      this.picking = false;
      this.pending = null;
      this.due = null;
      this.settle = 0;
      this.sent = 0;
      this.unanswered = 0;
      this.outcome = null;
      this.toldHidden = false;
      this.phase = c.y.SENDING;
      if (var1.field_1724 != null) {
         this.lastX = var1.field_1724.method_23317();
         this.lastZ = var1.field_1724.method_23321();
      }

      this.lastLevel = var1.field_1687;
   }

   private void end(c.u var1, o.p var2) {
      this.outcome = var1;
      this.outcomeAt = var2;
      this.outcomeJumps = this.sent;
      this.outcomeTime = System.currentTimeMillis();
      this.outcomeNames = this.seek != null ? this.seek.names() : List.of();
      if (this.seek != null) {
         this.lastSeek = this.seek;
      }

      qo.LOGGER
         .info(
            "Goliath RTP: {} {} after {} /rtp{}",
            new Object[]{var1, var2 != null ? var2.label() : "", this.sent, this.seek != null ? "; " + this.seek.state(System.currentTimeMillis()) : ""}
         );
      this.targets = null;
      this.seek = null;
      this.stopHolding();
      if (this.switchedOn()) {
         this.setEnabled(false);
      }
   }

   @Override
   public void endTick(class_310 var1) {
      if (this.switchedOn() && dev.uwuclient.ov.x.allows()) {
         Set var2 = this.targets;
         p var3 = this.seek;
         if (var2 == null && var3 == null) {
            if (!this.picking) {
               this.setEnabled(false);
            }
         } else {
            class_746 var4 = var1.field_1724;
            if (var4 != null && var1.field_1687 != null) {
               if (var1.method_1562() == null) {
                  this.end(c.u.STOPPED, null);
               } else if (!f.donut(var1)) {
                  d.push(this.name(), "Goliath RTP works on Donut SMP", "navigation", false);
                  this.end(c.u.STOPPED, null);
               } else {
                  double var5 = var4.method_23317() - this.lastX;
                  double var7 = var4.method_23321() - this.lastZ;
                  boolean var9 = var5 * var5 + var7 * var7 > 10000.0 || var1.field_1687 != this.lastLevel;
                  this.lastX = var4.method_23317();
                  this.lastZ = var4.method_23321();
                  this.lastLevel = var1.field_1687;
                  if (this.pending != null) {
                     if (!var9) {
                        this.phase = c.y.WAITING;
                        if (++this.sinceSent < 100) {
                           return;
                        }

                        if (++this.unanswered >= 24) {
                           d.push(this.name(), "Stopped: /rtp hasn't moved you for two minutes", "navigation", false);
                           this.end(c.u.STOPPED, null);
                           return;
                        }

                        this.due = this.pending;
                        this.pending = null;
                     } else {
                        this.unanswered = 0;
                        this.pending = null;
                        this.settle = var3 != null ? 50 : 15;
                     }
                  }

                  o.p var10 = here(var1);
                  if (var3 != null) {
                     this.seekTick(var1, var3, var10);
                  } else if (var10 != null && var2.contains(var10) && this.due == null) {
                     this.landed(var1, var10);
                  } else if (this.settle > 0) {
                     this.settle--;
                     this.phase = c.y.SETTLING;
                  } else {
                     if (this.due == null) {
                        if (this.sent >= this.giveUp.intValue()) {
                           d.push(this.name(), B0.m50("Gave up after " + this.sent + " /rtp"), "navigation", false);
                           this.end(c.u.GAVE_UP, null);
                           return;
                        }

                        o.l var11 = B0.m72(var10 != null ? var10.region() : null, var2);
                        if (var11 == null) {
                           d.push(this.name(), "/rtp reaches none of these goliaths", "navigation", false);
                           this.end(c.u.STOPPED, null);
                           return;
                        }

                        this.due = var11;
                     }

                     this.send(var1, this.due);
                  }
               }
            }
         }
      } else {
         this.stopHolding();
      }
   }

   private void seekTick(class_310 var1, p var2, o.p var3) {
      long var4 = System.currentTimeMillis();
      var2.api(var4);
      if (this.pending == null) {
         p.h var6 = var2.look(var1, var3, this.sent == 0 && this.due == null || this.settle == 1);
         if (var6 != null) {
            this.found(var1, var6);
            return;
         }
      }

      if (this.settle > 0) {
         this.phase = c.y.SETTLING;
         if (--this.settle == 0 && var3 != null) {
            var2.looked(var3, var4);
            qo.LOGGER.info("Find players: looked at {}: {}", var3.label(), var2.known(var1));
         }
      } else {
         if (this.due == null) {
            if (this.sent == 0 && var3 != null) {
               var2.looked(var3, var4);
               qo.LOGGER.info("Find players: looked at {}: {}", var3.label(), var2.known(var1));
            }

            o.l var7 = B0.m72(var3 != null ? var3.region() : null, var2.picks(var4));
            if (var7 == null) {
               d.push(this.name(), "/rtp reaches none of these goliaths", "navigation", false);
               this.end(c.u.STOPPED, null);
               return;
            }

            this.due = var7;
            qo.LOGGER
               .info(
                  "Find players: /rtp {} (jump {}) from {}; {} of {} looked at",
                  new Object[]{var7.rtp, this.sent + 1, var3 != null ? var3.label() : "off the map", var2.looked(var4), var2.size()}
               );
         }

         this.send(var1, this.due);
      }
   }

   private void found(class_310 var1, p.h var2) {
      this.found = var2;
      o.p var3 = var2.goliath();
      String var4 = var2.name();
      String var5 = var3 != null ? var3.label() : B0.m50("Off the map");

      String var6 = switch (var2.proof()) {
         case NEAR -> B0.m50("Near you, " + Math.round(var2.distance()) + " m away");
         case SERVER -> B0.m50("In this goliath's player data");
         case API -> B0.m50("Donut SMP's API");
         case LIST -> B0.m50("On this goliath's player list");
      };
      String var7 = this.sent == 0 ? B0.m50(var4 + " is already on your goliath") : B0.m50("Found " + var4);
      String var8 = var5 + " · " + var6 + (this.sent > 0 ? " · " + B0.m50("after " + this.sent + " /rtp") : "");
      d.push(var7, var8, "user-search", true, 6.0F);
      if (this.sound.enabled()) {
         var1.method_1483().method_4873(class_1109.method_4757((class_3414)class_3417.field_14793.comp_349(), 1.25F, 0.6F));
      }

      qo.LOGGER.info("Goliath RTP: found {} on {} ({})", new Object[]{var4, var5, var2.proof()});
      this.end(c.u.FOUND, var3);
   }

   private void send(class_310 var1, o.l var2) {
      switch (dev.uwuclient.oy.t.status(var1)) {
         case READY:
            String var3 = r.fakeRtp() ? this.fakeJump(var2) : "rtp " + var2.rtp;
            if (dev.uwuclient.oy.t.send(var1, var3)) {
               this.pending = var2;
               this.due = null;
               this.sinceSent = 0;
               this.sent++;
               this.phase = c.y.WAITING;
            }

            this.stopHolding();
            break;
         case MOVING:
            dev.uwuclient.oy.z.hold(this);
            this.holding = true;
            this.phase = c.y.HOLDING;
            break;
         case CHAT_HIDDEN:
            this.phase = c.y.BLOCKED;
            if (!this.toldHidden) {
               this.toldHidden = true;
               d.push(this.name(), "Can't send while your chat is hidden", "navigation", false);
            }

            this.stopHolding();
            break;
         default:
            this.phase = c.y.SENDING;
            this.stopHolding();
      }
   }

   private void landed(class_310 var1, o.p var2) {
      String var3 = var2.label();
      if (this.sent == 0) {
         d.push(this.name(), B0.m50("You're already on " + var3), "navigation", true);
         this.end(c.u.ALREADY, var2);
      } else {
         d.push(B0.m50("Landed on " + var3), B0.m50("after " + this.sent + " /rtp"), "map-pin-check", true);
         if (this.sound.enabled()) {
            var1.method_1483().method_4873(class_1109.method_4757((class_3414)class_3417.field_14793.comp_349(), 1.25F, 0.6F));
         }

         this.end(c.u.LANDED, var2);
      }
   }

   private void stopHolding() {
      if (this.holding) {
         dev.uwuclient.oy.z.release(this);
         this.holding = false;
      }
   }

   @Override
   public void resetConnection() {
      this.stopHolding();
   }

   static o.p here(class_310 var0) {
      return var0.field_1724 != null && var0.field_1687 != null && f.donut(var0)
         ? o.in(var0.field_1687.method_27983().method_29177().method_12832(), var0.field_1724.method_23317(), var0.field_1724.method_23321())
         : null;
   }

   private String fakeJump(o.l var1) {
      ArrayList var2 = new ArrayList();

      for (o.p var4 : o.all()) {
         if (var4.region() == var1) {
            var2.add(var4);
         }
      }

      o.p var7 = (o.p)var2.get(this.random.nextInt(var2.size()));
      int[] var8 = var7.cells();
      int var5 = var8[0] * 12500 - 225000 + 500 + this.random.nextInt((var8[2] - var8[0]) * 12500 - 1000);
      int var6 = var8[1] * 12500 - 225000 + 500 + this.random.nextInt((var8[3] - var8[1]) * 12500 - 1000);
      return "tp @s " + var5 + " 200 " + var6;
   }

   private static String summary(Collection<o.p> var0) {
      EnumMap<o.l, Integer> var1 = new EnumMap<>(o.l.class);

      for (o.p var3 : var0) {
         var1.merge(var3.region(), 1, Integer::sum);
      }

      return var0.size() + " goliaths " + var1;
   }

   public boolean travelling() {
      return this.switchedOn() && (this.targets != null || this.seek != null);
   }

   public boolean seeking() {
      return this.switchedOn() && this.seek != null;
   }

   public p seek() {
      return this.switchedOn() ? this.seek : null;
   }

   public Set<o.p> targets() {
      p var1 = this.seek;
      if (var1 != null) {
         return var1.aimed(System.currentTimeMillis());
      } else {
         Set var2 = this.targets;
         return var2 == null ? Set.of() : var2;
      }
   }

   public p lastSeek() {
      p var1 = this.seek();
      return var1 != null ? var1 : this.lastSeek;
   }

   public boolean forgetStrikes() {
      if (!this.seeking() && this.lastSeek != null) {
         qo.LOGGER.info("Find players: crosses of the last search taken off ({} goliaths)", this.lastSeek.struckCount(System.currentTimeMillis()));
         this.lastSeek = null;
         return true;
      } else {
         return false;
      }
   }

   public p.h found() {
      return this.found;
   }

   public List<String> outcomeNames() {
      return this.outcomeNames;
   }

   public int jumps() {
      return this.sent;
   }

   public c.y phase() {
      return this.phase;
   }

   public o.l heading() {
      return this.pending != null ? this.pending : this.due;
   }

   public float waited() {
      return this.pending != null ? Math.min(1.0F, this.sinceSent / 100.0F) : 0.0F;
   }

   public c.u outcome() {
      return this.outcome;
   }

   public o.p outcomeAt() {
      return this.outcomeAt;
   }

   public int outcomeJumps() {
      return this.outcomeJumps;
   }

   public long outcomeTime() {
      return this.outcomeTime;
   }

   public static enum u {
      LANDED,
      ALREADY,
      GAVE_UP,
      STOPPED,
      FOUND;
   }

   public static enum y {
      SENDING,
      WAITING,
      SETTLING,
      HOLDING,
      BLOCKED;
   }
}
