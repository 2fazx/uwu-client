package dev.uwuclient.oy;

import dev.uwuclient.qo;
import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.e;
import dev.uwuclient.i.c;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.d;
import dev.uwuclient.ov.x;
import dev.uwuclient.ow.s;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class a extends v implements r.w {
   private static final double TICKS_PER_SECOND = 20.0;
   private static final double TOGETHER = 5.0;
   private static final double NEAR = 32.0;
   private static final int READ_EVERY = 5;
   private static final int SETTLE = 40;
   private static final int MIN_GAP = 8;
   private static final int DONUT_REASK = 1200;
   private static final int MAX_REASK = 6000;
   private static final int OFF_FOR = 12000;
   private static final int OFFLINE_FOR = 3600;
   private static final int UNSAFE_FOR = 600;
   private static final int ANSWER_WITHIN = 100;
   private static final String ICON = "send";
   public final e targets;
   public final dev.uwuclient.eb.k.y request;
   public final dev.uwuclient.eb.k.v media;
   public final dev.uwuclient.eb.k.v staff;
   public final dev.uwuclient.eb.k.v fullSpeed;
   public final dev.uwuclient.eb.k.t interval;
   public final dev.uwuclient.eb.k.t humanize;
   public final dev.uwuclient.eb.k.y whenMoving;
   public final dev.uwuclient.eb.k.v stopTogether;
   public final dev.uwuclient.eb.k.v notify;
   private final Random random = new Random();
   private final s roles = new s();
   private int now;
   private int ticksLeft;
   private int sent;
   private int readIn;
   private int settle;
   private int pauseUntil;
   private int reask = -1;
   private final Map<String, Integer> asked = new HashMap<>();
   private final Map<String, Integer> sentAt = new HashMap<>();
   private final ArrayDeque<a.y> pending = new ArrayDeque<>();
   private final Map<String, Integer> resting = new HashMap<>();
   private final Map<String, w.k> answers = new HashMap<>();
   private final Map<String, Double> around = new HashMap<>();
   private final Set<String> arrived = new HashSet<>();
   private final Set<String> toldNames = new HashSet<>();
   private int toldRoles;
   private boolean toldRound;
   private boolean holding;
   private boolean toldMoving;
   private boolean toldHidden;

   public a() {
      super("auto_tpa", "AutoTPA", "Keeps asking players to teleport until they accept", "send", b.UTILITY);
      this.targets = this.add(new e("target", "Players", "Who gets the requests. More than one are asked in turn", "Name"));
      this.request = this.mode("request", "Request", "TPA asks to go to them; TPAHere asks them to come to you", "TPA", new String[]{"TPA", "TPAHere"});
      this.section("From the server");
      this.media = this.bool("media", "Media", "Everyone on the server with the media role: the pink camera before their name", false);
      this.staff = this.bool("staff", "Staff", "Everyone on the server's staff, recognised as in the Staff List", false);
      this.fullSpeed = this.bool("full_speed", "Full speed", "As fast as the server's spam limit allows: a few at once, then about one a second", true);
      this.fullSpeed.visibleWhen(this::fromServer);
      this.section("Timing");
      this.interval = this.number("interval", "Interval", "Time between requests", 3.0, 1.0, 60.0, 0.5, dev.uwuclient.eb.k.t.j.unit(" s"));
      this.interval.visibleWhen(() -> !this.fast());
      this.humanize = this.number(
         "humanize",
         "Humanize",
         "Each interval is nudged by up to this much, so the rhythm never repeats",
         0.25,
         0.0,
         0.5,
         0.05,
         dev.uwuclient.eb.k.t.j.PERCENT
      );
      this.humanize.visibleWhen(() -> !this.fast());
      this.whenMoving = this.mode(
         "when_moving",
         "While moving",
         "Commands sent while you move get flagged. Wait sends once you stand still; Pause stops you for a moment, like opening the chat",
         "Wait",
         new String[]{"Wait", "Pause"}
      );
      this.section("Finish");
      this.stopTogether = this.bool(
         "stop_together", "Stop when together", "TPA: switch off once you stand next to one of them. TPAHere: once everyone stands next to you", true
      );
      this.notify = this.bool("notify", "Notify", "A notification for every request", false);
      t.install();
      r.register(this);
      ClientReceiveMessageEvents.GAME.register(this::heard);
      ClientReceiveMessageEvents.GAME_CANCELED.register(this::heard);
   }

   @Override
   protected void onEnable() {
      this.ticksLeft = 0;
      this.sent = 0;
      this.readIn = 0;
      this.settle = 0;
      this.pauseUntil = 0;
      this.asked.clear();
      this.sentAt.clear();
      this.pending.clear();
      this.resting.clear();
      this.answers.clear();
      this.arrived.clear();
      this.toldNames.clear();
      this.toldRoles = 0;
      this.toldRound = false;
      this.toldMoving = false;
      this.toldHidden = false;
      if (this.targets.names().isEmpty() && !this.fromServer()) {
         d.push(this.name(), "Choose players, Media or Staff first", "send", false);
      }
   }

   @Override
   protected void onDisable() {
      this.stopHolding();
      this.roles.clear();
      this.pending.clear();
   }

   @Override
   public void resetConnection() {
      this.stopHolding();
      this.ticksLeft = 0;
      this.roles.clear();
      this.readIn = 0;
      this.settle = 40;
      this.toldRoles = 0;
      this.pending.clear();
      this.resting.clear();
      this.pauseUntil = 0;
      this.reask = -1;
   }

   @Override
   public void endTick(class_310 var1) {
      this.now++;
      class_746 var2 = var1.field_1724;
      if (this.switchedOn() && x.allows() && var2 != null) {
         if (this.reask < 0) {
            this.reask = B0.m65(var1) ? 1200 : 0;
         }

         this.readRoles(var1);
         this.forgetUnanswered();
         this.lookAround(var1, var2);
         List var3 = this.askable(var2);
         if (var3.isEmpty()) {
            this.stopHolding();
         } else if (!this.arrivals(var3)) {
            this.tellRound(var3);
            if (this.fast() && this.ticksLeft > 8) {
               this.ticksLeft = 8;
            }

            if (this.ticksLeft > 0) {
               this.ticksLeft--;
            } else {
               String var4 = this.now < this.pauseUntil ? null : this.next(var3);
               if (var4 == null) {
                  this.stopHolding();
               } else {
                  switch (t.status(var1)) {
                     case READY:
                        this.send(var1, var4);
                        this.stopHolding();
                        break;
                     case MOVING:
                        if (this.whenMoving.is("Pause")) {
                           z.hold(this);
                           this.holding = true;
                        } else if (!this.toldMoving) {
                           this.toldMoving = true;
                           d.push(this.name(), "Sends once you stand still", "send", false);
                        }
                        break;
                     case CHAT_HIDDEN:
                        if (!this.toldHidden) {
                           this.toldHidden = true;
                           d.push(this.name(), "Can't send while your chat is hidden", "send", false);
                        }
                        break;
                     default:
                        this.stopHolding();
                  }
               }
            }
         }
      } else {
         this.stopHolding();
      }
   }

   private boolean fromServer() {
      return this.media.enabled() || this.staff.enabled();
   }

   private boolean fast() {
      return this.fromServer() && this.fullSpeed.enabled();
   }

   private void send(class_310 var1, String var2) {
      String var3 = (this.request.is("TPAHere") ? "tpahere " : "tpa ") + var2;
      if (t.send(var1, var3)) {
         String var4 = key(var2);
         Integer var5 = this.asked.put(var4, this.sent++);
         Integer var6 = this.sentAt.put(var4, this.now);
         this.pending.addLast(new a.y(var4, this.now, var6 == null ? -1 : var6, var5 == null ? -1 : var5));
         this.ticksLeft = this.fast() ? 8 : this.nextDelay();
         if (this.notify.enabled()) {
            d.push(this.name(), "Sent /" + c.plain(var3), "send", true);
         }
      }
   }

   private void heard(class_2561 var1, boolean var2) {
      if (!var2 && !this.pending.isEmpty() && this.switchedOn()) {
         w.l var3 = w.read(var1.getString());
         if (var3 != null) {
            a.y var4 = this.claim(var3);
            if (var4 != null) {
               String var5 = var4.key();
               this.answers.put(var5, var3.kind());
               switch (var3.kind()) {
                  case SENT:
                  default:
                     break;
                  case OFF:
                     this.resting.put(var5, this.now + 12000);
                     break;
                  case OFFLINE:
                     this.resting.put(var5, this.now + 3600);
                     break;
                  case UNSAFE:
                     this.resting.put(var5, this.now + 600);
                     break;
                  case COOLDOWN:
                     this.undo(var4);
                     this.answers.remove(var5);
                     this.sentAt.put(var5, this.now);
                     int var6 = var4.previousTick() >= 0 ? var4.tick() - var4.previousTick() : 1200;
                     this.reask = Math.min(6000, Math.max(this.reask, var6 * 3 / 2 + 100));
                     break;
                  case WAIT:
                     this.undo(var4);
                     this.answers.remove(var5);
                     this.pauseUntil = Math.max(this.pauseUntil, this.now + (int)Math.ceil(var3.seconds() * 20.0) + 2);
               }
            }
         }
      }
   }

   private a.y claim(w.l var1) {
      if (var1.name() != null) {
         String var2 = key(var1.name());
         a.y var3;
         if (this.pending.stream().anyMatch(var1x -> var1x.key().equals(var2))) {
            while ((var3 = this.pending.pollFirst()) != null) {
               if (var3.key().equals(var2)) {
                  return var3;
               }
            }
         }
      }

      return this.pending.pollFirst();
   }

   private void undo(a.y var1) {
      String var2 = var1.key();
      if (var1.previousTurn() < 0) {
         this.asked.remove(var2);
      } else {
         this.asked.put(var2, var1.previousTurn());
      }

      if (var1.previousTick() < 0) {
         this.sentAt.remove(var2);
      } else {
         this.sentAt.put(var2, var1.previousTick());
      }
   }

   private void forgetUnanswered() {
      while (!this.pending.isEmpty() && this.now - this.pending.peekFirst().tick() > 100) {
         this.pending.pollFirst();
      }
   }

   private void tellRound(List<String> var1) {
      if (!this.toldRound && !this.answers.isEmpty() && this.pending.isEmpty()) {
         for (String var3 : var1) {
            String var4 = key(var3);
            if (!this.answers.containsKey(var4) && !this.within(var4, 32.0)) {
               return;
            }
         }

         this.toldRound = true;
         int var8 = 0;
         int var9 = 0;
         int var10 = 0;
         int var5 = 0;

         for (w.k var7 : this.answers.values()) {
            switch (var7) {
               case SENT:
                  var8++;
                  break;
               case OFF:
                  var9++;
                  break;
               case OFFLINE:
                  var10++;
                  break;
               case UNSAFE:
                  var5++;
            }
         }

         d.push(this.name(), "Everyone asked: " + var8 + " got it, " + var9 + " have requests off", "send", true);
         qo.LOGGER
            .info(
               "AutoTPA: everyone asked once: {} got it, {} have requests off, {} not online, {} not safe; tab list {} players ({} listed), {} media, {} staff; the same player again after {} s at the soonest",
               new Object[]{var8, var9, var10, var5, this.roles.entries(), this.roles.listed(), this.roles.media(), this.roles.staff(), this.reask / 20}
            );
      }
   }

   private void readRoles(class_310 var1) {
      if (!this.fromServer()) {
         this.toldRoles = 0;
      } else {
         if (--this.readIn <= 0) {
            this.readIn = 5;
            this.roles.read(var1, this.media.enabled(), this.staff.enabled());
         }

         if (this.settle > 0) {
            this.settle--;
         } else {
            int var2 = (this.media.enabled() ? 1 : 0) | (this.staff.enabled() ? 2 : 0);
            if (var2 != this.toldRoles) {
               this.toldRoles = var2;
               d.push(this.name(), this.found(var2), "send", !this.roles.names().isEmpty());
               qo.LOGGER
                  .info(
                     "AutoTPA: {} media and {} staff among {} players in the tab list ({} listed)",
                     new Object[]{this.roles.media(), this.roles.staff(), this.roles.entries(), this.roles.listed()}
                  );
            }
         }
      }
   }

   private String found(int var1) {
      if (this.roles.names().isEmpty()) {
         return "Nobody with that role is online yet";
      } else {
         return switch (var1) {
            case 1 -> "Found " + this.roles.media() + " media";
            case 2 -> "Found " + this.roles.staff() + " staff";
            default -> "Found " + this.roles.staff() + " staff and " + this.roles.media() + " media";
         };
      }
   }

   private List<String> askable(class_746 var1) {
      String var2 = var1.method_7334().name();
      LinkedHashMap var3 = new LinkedHashMap();

      for (String var5 : this.targets.names()) {
         if (!t.validPlayerName(var5)) {
            if (this.toldNames.add(key(var5))) {
               d.push(this.name(), c.plain(var5) + ": use 3-16 letters, digits or _", "send", false);
            }
         } else if (this.wanted(var5, var2)) {
            var3.put(key(var5), var5);
         }
      }

      if (this.fromServer()) {
         for (String var7 : this.roles.names()) {
            if (t.validPlayerName(var7) && this.wanted(var7, var2)) {
               var3.putIfAbsent(key(var7), var7);
            }
         }
      }

      return new ArrayList<>(var3.values());
   }

   private boolean wanted(String var1, String var2) {
      String var3 = key(var1);
      if (!var1.equalsIgnoreCase(var2) && !this.arrived.contains(var3)) {
         Integer var4 = this.resting.get(var3);
         if (var4 == null) {
            return true;
         } else if (this.now < var4) {
            return false;
         } else {
            this.resting.remove(var3);
            return true;
         }
      } else {
         return false;
      }
   }

   private String next(List<String> var1) {
      String var2 = null;
      int var3 = Integer.MAX_VALUE;

      for (String var5 : var1) {
         String var6 = key(var5);
         int var7 = this.asked.getOrDefault(var6, -1);
         if (var7 < var3) {
            Integer var8 = this.sentAt.get(var6);
            if ((var8 == null || this.now - var8 >= this.reask) && !this.within(var6, 32.0)) {
               var2 = var5;
               var3 = var7;
            }
         }
      }

      return var2;
   }

   private boolean arrivals(List<String> var1) {
      boolean var2 = this.request.is("TPAHere");

      for (String var4 : var1) {
         String var5 = key(var4);
         if (this.asked.containsKey(var5) && this.within(var5, var2 ? 32.0 : 5.0)) {
            this.arrived.add(var5);
            this.asked.remove(var5);
            if (!var2) {
               d.push(this.name(), "You're with " + c.plain(var4), "send", true);
               if (this.stopTogether.enabled()) {
                  this.setEnabled(false);
                  return true;
               }
            } else {
               if (this.stopTogether.enabled() && var1.size() - this.countArrived(var1) == 0) {
                  d.push(this.name(), var1.size() == 1 && this.arrived.size() == 1 ? "You're with " + c.plain(var4) : "Everyone is with you", "send", true);
                  this.setEnabled(false);
                  return true;
               }

               d.push(this.name(), c.plain(var4) + " is with you", "send", true);
            }
         }
      }

      return false;
   }

   private int countArrived(List<String> var1) {
      int var2 = 0;

      for (String var4 : var1) {
         if (this.arrived.contains(key(var4))) {
            var2++;
         }
      }

      return var2;
   }

   private void lookAround(class_310 var1, class_746 var2) {
      this.around.clear();
      if (var1.field_1687 != null) {
         for (class_1657 var4 : var1.field_1687.method_18456()) {
            if (var4 != var2) {
               double var5 = var4.method_5858(var2);
               if (var5 <= 1024.0) {
                  this.around.put(key(var4.method_7334().name()), var5);
               }
            }
         }
      }
   }

   private boolean within(String var1, double var2) {
      Double var4 = this.around.get(var1);
      return var4 != null && var4 <= var2 * var2;
   }

   private static String key(String var0) {
      return w.key(var0);
   }

   private void stopHolding() {
      if (this.holding) {
         z.release(this);
         this.holding = false;
      }
   }

   private int nextDelay() {
      double var1 = 1.0 + (this.random.nextDouble() * 2.0 - 1.0) * this.humanize.get();
      return (int)Math.max(1L, Math.round(this.interval.get() * 20.0 * var1));
   }

   public String describe() {
      return "on "
         + this.switchedOn()
         + ", targets "
         + this.targets.names()
         + ", from the server "
         + this.roles.names()
         + " ("
         + this.roles.media()
         + " media, "
         + this.roles.staff()
         + " staff, tab "
         + this.roles.entries()
         + " of which "
         + this.roles.listed()
         + " listed), full speed "
         + this.fast()
         + ", arrived "
         + this.arrived
         + ", resting "
         + this.resting.keySet()
         + ", answers "
         + this.answers
         + ", sent "
         + this.sent
         + ", asked "
         + this.asked
         + ", pending "
         + this.pending.size()
         + ", reask "
         + this.reask
         + " ticks, pause "
         + Math.max(0, this.pauseUntil - this.now)
         + ", next in "
         + this.ticksLeft
         + " ticks, holding "
         + this.holding;
   }

   private record y(String key, int tick, int previousTick, int previousTurn) {
   }
}
