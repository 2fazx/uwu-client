package dev.uwuclient.qe;

import dev.uwuclient.qf;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1617;
import dev.uwuclient.mixin.M1618;
import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.Game;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.GameCanceled;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.client.player.ClientPlayerBlockBreakEvents.After;
import net.minecraft.class_1132;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_1937;
import net.minecraft.class_1972;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_419;
import net.minecraft.class_433;
import net.minecraft.class_5218;
import net.minecraft.class_5250;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class dh {
   private static final double CLOSE = 15.0;
   private static final double NEAR_IT = 28.0;
   private static final double NEAR = 9.0;
   private static final int SHORE = 120;
   private static final double BELOW = 4.0;
   private static final double NEAR_BELOW = 140.0;
   private static final double LEAST_CAVES = 2.4;
   private static final int SETTLED = 20;
   private static final int TAKE_OFF = 8;
   private static final int LAND = 3;
   private static final double FALL = 4.2;
   private static final int COMES = 260;
   private static final int SHUT = 900;
   private static final String SPAWNER = "Spawner";
   private static boolean started;
   private static final int GROUND_WAIT = 400;
   private static dh.p phase = dh.p.OFF;
   private static dh.p resume = dh.p.READY;
   private static String detail = "";
   private static int ticks;
   private static int phaseTicks;
   private static int away;
   private static boolean holding;
   private static boolean keyHeld;
   private static boolean leaving;
   private static Runnable onceDown;
   private static int onceDownAt;
   private static boolean guarded;
   private static boolean stale;
   private static boolean taking;
   private static int quiet = -1;
   private static double fellFrom;
   private static dh.p back;
   private static int shutFor;
   private static boolean lapsed;
   private static String server = "";
   private static boolean lacking;
   private static String reason = "";
   private static boolean elsewhere;
   private static float lastYaw;
   private static float lastPitch;
   static boolean devKey;
   private static class_638 level;
   private static class_746 owner;
   private static j edge;
   private static df eyes = new df();
   private static dev.uwuclient.qe.b space;
   private static dz digger;
   private static d3 flyer;
   private static dw travel;
   private static final d1 rtp = new d1();
   private static final d4 shop = new d4();
   private static final t peek = new t();
   private static final w homes = new w();
   private static boolean departAfterHome;
   private static final di guard = new di();
   private static final dev.uwuclient.qe.n encounters = new dev.uwuclient.qe.n();
   private static boolean voiceOn;
   private static boolean waitForVoice;
   private static final dev.uwuclient.qe.p wayOut = new dev.uwuclient.qe.p();
   private static final dq setback = new dq();
   private static class_243 putFrom;
   private static int putTold;
   private static final dp kit = new dp();
   private static dh.b spot;
   private static d7 plan;
   private static int depth;
   private static boolean secondLayer;
   private static int downTries;
   private static int stopTries;
   private static int searchStart;
   private static int cavesEnded;
   private static int arrivalTick = -1;
   private static int arrivalRead;
   private static int groundAt;
   private static double groundSeen;
   private static boolean lastLook;
   private static int finishAt;
   private static int finishRead;
   private static int[] stop;
   private static CompletableFuture<s.i> entrance;
   private static s.i cave;
   private static boolean overLand;
   private static int overLandAt;
   private static boolean wetDoor;
   private static final List<double[]> visited = new ArrayList<>();
   private static final Set<Long> trail = new HashSet<>();
   private static final LongOpenHashSet cuts = new LongOpenHashSet();
   private static final List<double[]> theirs = new ArrayList<>();
   private static volatile Set<Long> hot = Set.of();
   private static z.l site;
   private static dh.p inspectFrom = dh.p.SEARCH;
   private static int siteSeen;
   private static final List<dh.n> dismissed = new ArrayList<>();
   private static dh.n aimed;
   private static final h SEEN = new h();
   private static final d targets = new d();
   private static int landingX;
   private static int landingZ;
   private static boolean strictRoute;
   private static boolean strongRoute;
   private static String routeHeight = "";
   private static int belowFrom;
   private static final Map<Long, d5.r> passed = new HashMap<>();
   private static int loadedChunks;
   private static int loadedAt;
   private static int flagsHash;
   private static int flagsAt;
   private static double scoutX;
   private static double scoutZ;
   private static final Map<String, Integer> sold = new HashMap<>();
   private static final Map<di.a, Integer> alarmRest = new EnumMap<>(di.a.class);
   private static int fleeHealth;
   private static f find;
   private static boolean homesKnown;
   private static final Set<String> YOURS = Set.of(
      "Paused", "Auto Elytra flies now", "Another bot has the controls", "Goliath RTP is on", "Not while you fly or ride", "Stand on the ground first"
   );
   static int places;
   static int bases;
   static long since;
   static dm.m last;
   private static double tickMs;
   private static double worstMs;
   private static final int DIARY = 600;

   private dh() {
   }

   public static dd module() {
      return dev.uwuclient.eb.y.AUTO_BASE_FINDER;
   }

   public static void init() {
      if (qf.allows("auto_base_finder")) {
         dev.uwuclient.oy.t.install();
         u.register();
         ClientTickEvents.START_CLIENT_TICK.register(dh::tick);
         dev.uwuclient.oy.r.register(new dev.uwuclient.oy.r.w() {
            @Override
            public void endTick(class_310 var1) {
               dh.endTick(var1);
            }
         });
         ClientPlayerBlockBreakEvents.AFTER
            .register(
               (After)(var0, var1, var2, var3) -> {
                  if (digger != null && digging()) {
                     cuts.add(var2.method_10063());
                     digger.broken(
                        var1, var2, var3.method_26204(), class_310.method_1551().field_1761 instanceof M1618 var4 && var4.uwuclient$destroyProgress() >= 1.0F
                     );
                  }
               }
            );
         ClientReceiveMessageEvents.GAME.register((Game)(var0, var1) -> heard(var0, var1));
         ClientReceiveMessageEvents.GAME_CANCELED.register((GameCanceled)(var0, var1) -> heard(var0, var1));
         ClientSendMessageEvents.COMMAND.register(du::typed);
      }
   }

   static void enabled() {
      class_310 var0 = class_310.method_1551();
      boolean var1 = lapsed;
      lapsed = false;
      if (var0.field_1724 != null && var0.field_1687 != null && module().switchedOn() && !var1) {
         begin(var0);
      }
   }

   static void disabled() {
      x.stop();
      dr.stop();
      waitForVoice = false;
      voiceOn = false;
      if (started) {
         lapsed = module().switchedOn();
         letGo(class_310.method_1551());
         look(false);
         tell();
      }

      started = false;
      phase = dh.p.OFF;
      detail = "";
   }

   private static void begin(class_310 var0) {
      if (prepareVoice()) {
         started = true;
         stale = true;
         leaving = module().first.is("A new place");
         bases = 0;
         places = 0;
         since = System.currentTimeMillis();
         last = null;
         shop.spent = 0.0;
         rtp.jumps = 0;
         visited.clear();
         sold.clear();
         alarmRest.clear();
         fleeHealth = 0;
         quiet = -1;
         elsewhere = false;
         guarded = false;
         lacking = false;
         homesKnown = false;
         server = server(var0);
         setback.reset();
         look(true);
         fresh(var0);
         if (var0.field_1724 != null) {
            d_.ready();
            pack(var0.field_1724, module());
            d0.say("Auto Base Finder starts ({}): {}", module().mode.get(), kit.words());
         }

         go(dh.p.READY, "");
         dev.uwuclient.o.d.push(module().name(), module().takeOver.get() ? "Looking for bases. Move to pause" : "Looking for bases", module().icon(), true);
         dc.started(module());
      }
   }

   private static boolean prepareVoice() {
      voiceOn = module().voice.get();
      if (voiceOn) {
         String var0 = dr.prepare(module().recorder);
         if (var0 != null) {
            dev.uwuclient.o.d.push(module().name(), var0, "mic", false, 7.0F);
            module().setEnabled(false);
            return false;
         }
      }

      return true;
   }

   private static String server(class_310 var0) {
      return var0.method_1558() == null ? "" : var0.method_1558().field_3761;
   }

   private static void look(boolean var0) {
      strictRoute = module().susOnly();
      strongRoute = module().strong.get();
      routeHeight = module().height.get();
      dev.uwuclient.k.p.lookFor(var0 && module().susOnly());
      dev.uwuclient.x.w.lookFor(var0 && module().mode.is("Sus chunks") && !module().susOnly() && module().finds.get());
      dev.uwuclient.ol.g.look(var0);
   }

   private static void fresh(class_310 var0) {
      encounters.clear();
      waitForVoice = false;
      dr.cancel();
      wayOut.done();
      setback.leave();
      putTold = 0;
      guard.stop(var0);
      guard.reset();
      departAfterHome = false;
      alarmRest.remove(di.a.PLAYER);
      eyes.stop();
      eyes = new df();
      level = var0.field_1687;
      owner = var0.field_1724;
      targets.clear();
      secondLayer = false;
      if (var0.field_1687 != null) {
         class_1132 var1 = var0.method_1576();
         String var2 = var1 == null ? server(var0) : var1.method_27050(class_5218.field_24188).toString();
         SEEN.world(var2 + "|" + var0.field_1687.method_27983());
      }

      fellFrom = var0.field_1724 == null ? 0.0 : var0.field_1724.method_23318();
      back = null;
      if (var0.field_1687 != null) {
         space = new dev.uwuclient.qe.b(var0.field_1687, eyes);
         space.seed(seed());
         digger = new dz(space);
         flyer = new d3(space, eyes);
         travel = new dw(digger);
      }

      spot = null;
      plan = null;
      stop = null;
      site = null;
      entrance = null;
      cave = null;
      overLand = false;
      onceDown = null;
      cavesEnded = 0;
      trail.clear();
      cuts.clear();
      theirs.clear();
      hot = Set.of();
      dismissed.clear();
      passed.clear();
      aimed = null;
      belowFrom = -1;
      loadedChunks = 0;
      loadedAt = flagsAt = ticks;
   }

   private static dev.uwuclient.ol.g seed() {
      Long var0 = dev.uwuclient.ol.g.seedHere();
      return var0 != null && class_310.method_1551().field_1687 != null && class_310.method_1551().field_1687.method_27983() == class_1937.field_25179
         ? dev.uwuclient.ol.g.of(var0)
         : null;
   }

   private static void go(dh.p var0, String var1) {
      if (phase != var0) {
         d0.say("Auto Base Finder: {} -> {} {}", phase, var0, qo.DEV ? var1 : "");
      }

      phase = var0;
      if (var0 == dh.p.LOOK && owner != null) {
         landingX = owner.method_31477() >> 4;
         landingZ = owner.method_31479() >> 4;
      }

      if (var0 == dh.p.SEARCH) {
         lastLook = false;
         arrivalTick = -1;
      }

      phaseTicks = 0;
      detail = var1;
      if (var0 != dh.p.PHOTO && var0 != dh.p.HOME) {
         tell();
      }
   }

   private static void tell() {
      f var0 = find;
      find = null;
      if (var0 != null) {
         for (z.l var2 : eyes.sites()) {
            if (var2.around(var0.base.x(), var0.base.y(), var0.base.z()) && var2.score() > var0.base.score() + 0.5) {
               boolean var3 = last == var0.base;
               var0.base = dm.more(var0.base, var2);
               last = var3 ? var0.base : last;
               break;
            }
         }

         dc.base(module(), var0);
      }
   }

   private static void letGo(class_310 var0) {
      onceDown = null;
      departAfterHome = false;
      if (find != null) {
         find.keep(c.pictures());
      }

      c.stop();
      guard.stop(var0);
      o.abort(var0);
      shop.stop(var0);
      peek.stop(var0);
      homes.stop(var0);
      rtp.stop();
      if (travel != null) {
         travel.stop(var0);
      }

      if (flyer != null) {
         flyer.stop();
      }

      if (digger != null) {
         digger.stop();
      }

      release();
   }

   private static void release() {
      if (holding) {
         holding = false;
         if (!dev.uwuclient.h.t.driving()) {
            B2.m10();
         }
      }
   }

   private static void pause(class_310 var0, String var1, boolean var2) {
      dr.cancel();
      encounters.clear();
      if (phase != dh.p.PAUSED) {
         resume = phase != dh.p.FOUND && phase != dh.p.PHOTO && phase != dh.p.HOME ? phase : dh.p.RTP;
      }

      letGo(var0);
      guarded = var2 && !YOURS.contains(var1) && !var1.startsWith("You ");
      quiet = -1;
      elsewhere = false;
      lacking = false;
      reason = var1;
      go(dh.p.PAUSED, var1);
      if (var2) {
         dev.uwuclient.o.d.push(module().name(), var1, "circle-pause", false, 4.0F);
         call(var0);
         if (!YOURS.contains(var1)) {
            dc.stopped(module(), var1, places, bases);
         }
      }

      d0.say("Auto Base Finder paused: {}; {}", var1, describe(var0));
   }

   private static void yours(class_310 var0, dd var1) {
      if (find != null && var1.found.is("Stop there")) {
         pause(var0, "Base found", false);
      } else {
         pause(var0, "You took over", false);
         dev.uwuclient.o.d.push(var1.name(), pauseWord(var1), "circle-pause", false, 4.0F);
         quiet = 0;
      }
   }

   private static void call(class_310 var0) {
      if (!var0.method_1569()) {
         GLFW.glfwRequestWindowAttention(var0.method_22683().method_4490());
      }
   }

   private static void goOn(class_310 var0) {
      guard.reset();

      for (di.a var4 : (di.a[])((di.a[])EnumValues.values(di.a.class))) {
         alarmRest.put(var4, ticks + 100);
      }

      quiet = -1;
      elsewhere = false;
      guarded = false;
      lacking = false;
      stale = true;
      fellFrom = var0.field_1724 == null ? 0.0 : var0.field_1724.method_23318();
      dev.uwuclient.o.d.push(module().name(), "Searching on", module().icon(), true);
      if (resume != dh.p.FOUND && phase != dh.p.FOUND) {
         boolean var5 = leaving;
         leaving = false;
         switch (resume) {
            case READY:
               leaving = var5;
               go(dh.p.READY, "");
               break;
            case SHOP:
            case RTP:
            case PHOTO:
            case HOME:
               leaving = true;
               go(dh.p.READY, "");
               break;
            case LOOK:
            case SCOUT:
            default:
               go(dh.p.READY, "");
               break;
            case TRAVEL:
            case DOWN:
               go(spot == null ? dh.p.READY : dh.p.TRAVEL, "");
               break;
            case SEARCH:
            case INSPECT:
            case CHECK:
               stop = null;
               go(plan == null ? dh.p.READY : (var0.field_1724 != null && var0.field_1724.method_23318() < 4.0 ? dh.p.SEARCH : dh.p.DOWN), "");
               break;
            case CAVES:
               cave = null;
               overLand = false;
               entrance = null;
               go(dh.p.CAVES, "");
         }
      } else {
         go(dh.p.READY, "");
         leaving = true;
      }
   }

   static dh.p phase() {
      return phase;
   }

   static String detail() {
      return detail;
   }

   static dev.uwuclient.qe.b ground() {
      return space;
   }

   static dp kit() {
      return kit;
   }

   static d7 plan() {
      return phase != dh.p.SEARCH && (phase != dh.p.INSPECT && phase != dh.p.CHECK || inspectFrom != dh.p.SEARCH) && phase != dh.p.DOWN ? null : plan;
   }

   static df eyes() {
      return eyes;
   }

   static dh.b spot() {
      return spot;
   }

   static int jumps() {
      return rtp.jumps;
   }

   static double spent() {
      return shop.spent;
   }

   static double progress() {
      return switch (phase) {
         case LOOK -> Math.min(1.0, phaseTicks / (module().look.get() * 20.0));
         default -> -1.0;
         case SEARCH -> plan == null ? -1.0 : plan.done();
         case CAVES -> flyer != null && flyer.working() ? Math.min(1.0, (ticks - searchStart) / (module().minutes.get() * 1200.0)) : -1.0;
         case INSPECT -> -1.0;
         case PAUSED -> quiet >= 20 && !(module().again.get() < 1.0) ? Math.min(1.0, quiet / (module().again.get() * 20.0)) : -1.0;
      };
   }

   static boolean running() {
      return started && phase != dh.p.OFF;
   }

   static boolean active() {
      return started && phase != dh.p.OFF && phase != dh.p.PAUSED && phase != dh.p.FOUND;
   }

   public static boolean leads() {
      return running();
   }

   public static boolean playsOn() {
      return (active() || started && (phase == dh.p.FOUND || phase == dh.p.PAUSED && guarded)) && module().behindMenus.get();
   }

   public static boolean holdingUse(class_310 var0) {
      return running() && var0.field_1724 != null && var0.field_1724 == owner && var0.field_1687 == level && i.holding(var0.field_1724);
   }

   public static boolean attack(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (!holding || var1 == null || var1 != owner || var0.field_1687 != level || guard.feeding() || !i.ready(var0, var1)) {
         return false;
      } else {
         return guard.strike(var0, var1) ? false : digging() && digger != null && digger.digging(var0, var1);
      }
   }

   private static boolean digging() {
      return active() || started && guard.burning();
   }

   static List<double[]> way(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 == null || digger == null || flyer == null || travel == null) {
         return List.of();
      } else if (flyer.working()) {
         return flyer.ahead(var1);
      } else {
         ArrayList var2 = new ArrayList();

         for (dv.i var4 : digger.ahead()) {
            var2.add(new double[]{var4.x() + 0.5, var4.y() + 0.1, var4.z() + 0.5});
         }

         return var2;
      }
   }

   static z.l site() {
      return phase != dh.p.INSPECT && phase != dh.p.CHECK && phase != dh.p.PHOTO && phase != dh.p.HOME && phase != dh.p.FOUND ? null : site;
   }

   static double[] goal() {
      if (travel != null && travel.working()) {
         return new double[]{travel.x(), travel.z()};
      } else {
         return stop != null && phase == dh.p.SEARCH ? new double[]{stop[0] + 0.5, stop[1] + 0.5} : null;
      }
   }

   private static void heard(class_2561 var0, boolean var1) {
      String var2 = ds.plain(var0.getString());
      if (!var2.contains("»") && !var2.contains(" -> ")) {
         class_310 var3 = class_310.method_1551();
         var3.execute(() -> {
            du.heard(var3, var2, homes.heard(var2) || homes.working());
            if (active()) {
               rtp.heard(var2);
               shop.heard(var3, var2);
            }
         });
      }
   }

   private static void endTick(class_310 var0) {
      if (var0.field_1724 != null) {
         if (!guard.feeding() || guard.burning() || phase == dh.p.RTP) {
            if (active()) {
               shop.endTick(var0);
               if (!waitForVoice || !dr.playing() || guard.burning() || guard.alarms().stream().anyMatch(var0x -> var0x != di.a.PLAYER)) {
                  waitForVoice = false;
                  rtp.endTick(var0, module());
               }

               homes.endTick(var0);
            }

            du.endTick(var0, !active() || !busyTalking());
         }
      }
   }

   private static boolean busyTalking() {
      return rtp.working() || shop.working() || homes.working() || peek.working() || o.busy() || phase == dh.p.SHOP || phase == dh.p.HOME;
   }

   private static void tick(class_310 var0) {
      du.tick(var0);
      if (var0.method_1493()) {
         x.stop();
      } else {
         guard.cancelStrike();
         if (digger != null) {
            digger.calm();
         }

         long var1 = System.nanoTime();
         if (qo.DEV) {
            r.watch(var1);
         }

         play(var0);
         if (running()
            && phase != dh.p.PAUSED
            && var0.field_1724 != null
            && var0.field_1724.method_5805()
            && var0.field_1687 == level
            && var0.field_1724 == owner) {
            x.tick(module());
         } else {
            x.stop();
         }

         tour(var0);
         double var3 = (System.nanoTime() - var1) / 1000000.0;
         if (qo.DEV) {
            r.watched(var3);
         }

         tickMs = tickMs + (var3 - tickMs) * 0.01;
         worstMs = Math.max(worstMs, var3);
         if (started && ticks % 600 == 0 && active()) {
            d0.say("Auto Base Finder now: {}", describe(var0));
         }
      }
   }

   private static void tour(class_310 var0) {
      dd var1 = module();
      boolean var2 = phase == dh.p.PHOTO || c.busy();
      if (var1.enabled() && var1.tour.get() && active() && !var2 && var0.field_1724 != null && var0.field_1687 != null) {
         dev.uwuclient.eb.y.FREELOOK.tour(var0, var1.tourDistance);
      } else {
         dev.uwuclient.eb.y.FREELOOK.tourOver(var0, var2);
      }
   }

   private static void play(class_310 var0) {
      dd var1 = module();
      class_746 var2 = var0.field_1724;
      if (var1.enabled()) {
         if (var2 != null && var0.field_1687 != null && var0.field_1761 != null) {
            away = 0;
            if (!started) {
               if (var1.switchedOn()) {
                  var1.setEnabled(false);
               }
            } else {
               if (var1.voice.get() != voiceOn) {
                  dr.stop();
                  encounters.clear();
                  if (!prepareVoice()) {
                     return;
                  }
               }

               ticks++;
               phaseTicks++;
               if (var1.awake.get()) {
                  e.tick(var0);
               }

               boolean var3 = keys(var0);
               stale = var0.field_1755 != null || dev.uwuclient.eb.y.FREECAM.flying() || stale && var3;
               taking = var3 && !stale;
               pollKey(var0, var1);
               boolean var4 = rtp.tick(var0, var2);
               if (var0.field_1687 != level || var2 != owner) {
                  boolean var5 = var0.field_1687 == level;
                  if (travel != null) {
                     travel.stop(var0);
                  }

                  release();
                  if (!var5 && !server.equals(server(var0))) {
                     var1.setEnabled(false);
                     return;
                  }

                  if (var5 && phase != dh.p.RTP && active()) {
                     owner = var2;
                     fresh(var0);
                     pause(var0, "You died", true);
                     return;
                  }

                  fresh(var0);
                  var4 = true;
               }

               if (var4 && (phase == dh.p.PAUSED || phase == dh.p.FOUND)) {
                  fresh(var0);
                  resume = dh.p.RTP;
                  elsewhere = true;
                  if (phase == dh.p.FOUND) {
                     reason = "Base found";
                     go(dh.p.PAUSED, reason);
                  }
               }

               if (phase != dh.p.FOUND && (phase != dh.p.PAUSED || !guarded)) {
                  if (!active()) {
                     release();
                     if (quiet >= 0) {
                        again(var0, var2, var1, var3);
                     }
                  } else if (var2.method_29504()) {
                     pause(var0, "You died", true);
                  } else {
                     if (rtp.state() == d1.h.LANDED) {
                        rtp.stop();
                        fresh(var0);
                        look(true);
                        leaving = false;
                        go(dh.p.LOOK, "");
                        fleeHealth = 0;
                     } else if (var4 && phase != dh.p.RTP) {
                        pause(var0, "Moved to another place", false);
                        dev.uwuclient.o.d.push(var1.name(), reason, "circle-pause", false, 4.0F);
                        fresh(var0);
                        resume = dh.p.RTP;
                        guarded = true;
                        elsewhere = true;
                        quiet = 0;
                        return;
                     }

                     if ((!dev.uwuclient.h.t.driving() || holding) && !B2.m11() && !dev.uwuclient.om.l.armed()) {
                        if (dev.uwuclient.eb.y.GOLIATH_RTP.enabled()) {
                           pause(var0, "Goliath RTP is on", true);
                        } else if (var1.takeOver.get() && taking) {
                           yours(var0, var1);
                        } else if (!var2.method_7325() && !var2.method_5765() && !var2.method_31549().field_7479) {
                           if (voiceOn && phase != dh.p.RTP && (phase != dh.p.READY || !leaving)) {
                              encounters.tick(var0, var2, var1);
                           }

                           dev.uwuclient.qe.b var15 = space;
                           dz var6 = digger;
                           d3 var7 = flyer;
                           dw var8 = travel;
                           if (var15 != null && var6 != null && var7 != null && var8 != null) {
                              if (ticks % 4 == 0 || phaseTicks == 1) {
                                 pack(var2, var1);
                              }

                              class_243 var9 = var2.method_33571();
                              edge = j.here(var0);
                              var15.begin(var9, edge);
                              if (eyes.drain(SEEN) && plan != null) {
                                 int var10 = Math.floorDiv(depth(var1), 16);
                                 plan.known((var1x, var2x) -> SEEN.has(var1x, var10, var2x));
                              }

                              if (ticks % 7 == 0) {
                                 eyes.look(
                                    var0.field_1687, var9, seed(), var1.susOnly() ? List.of() : dugRooms(), edge, var1.susOnly() ? targets.snapshot() : null
                                 );
                              }

                              if (var2.method_23318() >= 2.0) {
                                 belowFrom = -1;
                              } else if (ticks % 5 == 0) {
                                 belowFrom = belowFrom < 0 ? ticks : belowFrom;
                              }

                              if (ticks % 10 == 0) {
                                 dev.uwuclient.ol.g var16 = seed();
                                 var15.seed(var16);
                                 if (var16 != null) {
                                    var16.want(
                                       var2.method_31477() >> 4, var2.method_31479() >> 4, var1.mode.is("Caves") && var2.method_23318() > 40.0 ? 13 : 11
                                    );
                                 }
                              }

                              remember(var6);
                              var6.hop(var1.hop.get() && var2.method_7344().method_7586() > (kit.food > 4 ? 6 : 14));
                              boolean var17 = var8.flying() && dev.uwuclient.om.l.guestFlying();
                              if (var17) {
                                 holding = false;
                              } else {
                                 B2.m12(var0, var2, var1.camera);
                                 holding = true;
                              }

                              if (!guard.feeding() && !shop.working() && !o.busy() && !peek.working() && !homes.working()) {
                                 if (shop.tidy(var0, var2)) {
                                    return;
                                 }

                                 i.giveBack(var0);
                              }

                              boolean var11 = dev.uwuclient.eb.y.FREECAM.blocksBots() && !o.busy() && !shop.working();
                              if (!var11
                                 && (
                                    var0.field_1755 == null
                                       || o.busy()
                                       || shop.owns(var0.field_1755)
                                       || peek.owns(var0.field_1755)
                                       || homes.owns(var0.field_1755)
                                       || i.free(var0)
                                 )) {
                                 shutFor = 0;
                                 boolean var12 = var2.method_6128();
                                 boolean var13 = o.busy();
                                 o.tick(var0, var2);
                                 if (var13 && !o.busy()) {
                                    pack(var2, var1);
                                 }

                                 if (o.busy()) {
                                    if (var7.working() && var12) {
                                       var7.tick(var0, var2, kit);
                                    } else if (!var17) {
                                       B2.m13(false, false, false, false, false, false);
                                    }
                                 } else if (guard.burns(var2)) {
                                    guard.look(var0, var2, kit, var1);
                                    if (!danger(var0, var2, var1)) {
                                       lava(var0, var2, var1, var6, var7);
                                    }
                                 } else {
                                    if (wayOut.on()) {
                                       detail = "";
                                    }

                                    wayOut.done();
                                    if (!falling(var2, var7, var8, var12 || var17)) {
                                       boolean var14 = false;
                                       if (!shop.working() && (guard.feeding() || !rtp.working() && !homes.working() && !peek.working())) {
                                          var14 = guard.tick(var0, var2, kit, var1, var12);
                                       } else {
                                          guard.look(var0, var2, kit, var1);
                                       }

                                       if (danger(var0, var2, var1)) {
                                          guard.cancelStrike();
                                       } else if (!var14 || var12) {
                                          if (onceDown != null) {
                                             comeDown(var0, var2, var1, var7, var8, var12);
                                          } else {
                                             if (var12
                                                && !var2.method_5799()
                                                && !var8.working()
                                                && !var7.working()
                                                && phase != dh.p.SCOUT
                                                && phase != dh.p.TRAVEL) {
                                                var8.land(var2);
                                             }

                                             if (var8.landing()) {
                                                var8.tick(var0, var2, kit, var1);
                                             } else if (!var6.working() || !toolless(var6)) {
                                                if (var12 || !stumbling(var0, var2, var1, var15, var6)) {
                                                   if (strictRoute != var1.susOnly()
                                                      || strictRoute && (strongRoute != var1.strong.get() || !routeHeight.equals(var1.height.get()))) {
                                                      switch (phase) {
                                                         case LOOK:
                                                         case SCOUT:
                                                         case TRAVEL:
                                                         case DOWN:
                                                         case SEARCH:
                                                         case CAVES:
                                                         case INSPECT:
                                                         case CHECK:
                                                            peek.stop(var0);
                                                            var8.stop(var0);
                                                            var7.stop();
                                                            var6.stop();
                                                            spot = null;
                                                            site = null;
                                                            plan = null;
                                                            stop = null;
                                                            secondLayer = false;
                                                            targets.clear();
                                                            loadedAt = flagsAt = ticks;
                                                            look(true);
                                                            go(dh.p.LOOK, "");
                                                      }
                                                   }

                                                   switch (phase) {
                                                      case READY:
                                                         ready(var0, var2, var1);
                                                         break;
                                                      case SHOP:
                                                         shopping(var0, var2);
                                                         break;
                                                      case RTP:
                                                         moveOn(var0, var2, var1);
                                                         break;
                                                      case LOOK:
                                                         lookRound(var0, var2, var1, var6);
                                                         break;
                                                      case SCOUT:
                                                         scout(var0, var2, var1, var8);
                                                         break;
                                                      case TRAVEL:
                                                         travel(var0, var2, var1, var8);
                                                         break;
                                                      case DOWN:
                                                         down(var0, var2, var1, var6);
                                                         break;
                                                      case SEARCH:
                                                         search(var0, var2, var1, var6);
                                                         break;
                                                      case CAVES:
                                                         caves(var0, var2, var1, var6, var7, var8, var15);
                                                         break;
                                                      case INSPECT:
                                                         inspect(var0, var2, var1, var6, var7);
                                                         break;
                                                      case CHECK:
                                                         check(var0, var2, var1, var6, var7);
                                                         break;
                                                      case PHOTO:
                                                         photo(var0, var2, var1);
                                                         break;
                                                      case HOME:
                                                         home(var0, var2, var1);
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 guard.stop(var0);
                                 if (var11) {
                                    detail = "waiting for you to leave Freecam";
                                 } else {
                                    shut(var0, var2, var1);
                                 }

                                 if (var7.working() && var2.method_6128()) {
                                    var7.tick(var0, var2, kit);
                                 }
                              }
                           } else {
                              fresh(var0);
                           }
                        } else {
                           pause(var0, "Not while you fly or ride", true);
                        }
                     } else {
                        pause(var0, dev.uwuclient.om.l.armed() ? "Auto Elytra flies now" : "Another bot has the controls", true);
                     }
                  }
               } else {
                  waiting(var0, var2, var1);
                  if (phase == dh.p.PAUSED && quiet >= 0) {
                     again(var0, var2, var1, var3);
                  }
               }
            }
         } else {
            dr.cancel();
            guard.stop(var0);
            if (travel != null) {
               travel.stop(var0);
            }

            release();
            if (++away > 300 && var1.switchedOn()) {
               if (started && var0.field_1755 instanceof class_419) {
                  dc.stopped(var1, "Not on the server any more", places, bases);
               }

               var1.setEnabled(false);
            }
         }
      }
   }

   public static void putting() {
      class_746 var0 = class_310.method_1551().field_1724;
      putFrom = var0 != null && active() ? var0.method_73189() : null;
   }

   public static void put() {
      class_746 var0 = class_310.method_1551().field_1724;
      class_243 var1 = putFrom;
      putFrom = null;
      if (var0 != null && var1 != null && active()) {
         double var2 = var0.method_73189().method_1022(var1);
         if (var2 >= 0.03) {
            B2.m14(var0);
            guard.cancelStrike();
            if (digger != null) {
               digger.calm();
            }
         }

         if (!(var2 < 0.03) && !(var2 > 16.0)) {
            boolean var4 = holding && afoot() && !var0.method_6128() && !wayOut.on();
            if (var4) {
               setback.put(var0.method_23317(), var0.method_23318(), var0.method_23321(), ticks);
            }

            tell(var0, String.format(Locale.ROOT, "put back %.2f blocks from %.2f %.2f %.2f", var2, var1.field_1352, var1.field_1351, var1.field_1350));
         }
      }
   }

   private static boolean afoot() {
      return switch (phase) {
         case TRAVEL, DOWN, SEARCH, CAVES, INSPECT, CHECK -> true;
         default -> false;
      };
   }

   private static void tell(class_746 var0, String var1) {
      if (++putTold <= 12) {
         dz var2 = digger;
         d0.say(
            "Auto Base Finder: {}, {} now {} {} {} {}{}, yaw {} pitch {}, time {} here; {}; breaks: {}",
            var1,
            phase,
            Math.round(var0.method_23317() * 100.0) / 100.0,
            Math.round(var0.method_23318() * 100.0) / 100.0,
            Math.round(var0.method_23321() * 100.0) / 100.0,
            var0.method_24828() ? "ground" : (var0.method_5799() ? "water" : "air"),
            var0.method_6128() ? " gliding" : (var0.method_5624() ? " sprinting" : ""),
            Math.round(class_3532.method_15393(var0.method_36454())),
            Math.round(var0.method_36455()),
            setback.times(),
            var2 == null ? "-" : var2.describe(),
            var2 == null ? "-" : var2.breaks()
         );
      }
   }

   private static boolean stumbling(class_310 var0, class_746 var1, dd var2, dev.uwuclient.qe.b var3, dz var4) {
      if (var4.refused() && !setback.on()) {
         setback.put(var1.method_23317(), var1.method_23318(), var1.method_23321(), ticks);
         tell(var1, "blocks come back");
      }

      if (!setback.on()) {
         return false;
      } else if (!afoot()) {
         setback.leave();
         return false;
      } else {
         boolean var5 = var4.gravelNearby(var1);
         dq.t var6 = setback.tick(
            var1.method_24828() || var1.method_5799(),
            !var5 && dq.room(var3, var1.method_23317(), var1.method_23318(), var1.method_23321(), var1.method_36454())
         );
         if (var6 == dq.t.NONE) {
            if (setback.times() >= 8) {
               setback.leave();
               placeDone(var0, var1, var2, "the server keeps putting you back");
               return true;
            } else {
               var4.afresh(var1, kit, setback.times() >= 3);
               return false;
            }
         } else {
            detail = var5 ? "finding a way around gravel" : "lagged, a step back";
            B2.m13(false, var6 == dq.t.BACK, false, false, var1.method_5799(), false);
            return true;
         }
      }
   }

   private static boolean falling(class_746 var0, d3 var1, dw var2, boolean var3) {
      if (!var3 && !var0.method_24828() && !var0.method_5799() && !var0.method_5771() && !var0.method_6101()) {
         fellFrom = Math.max(fellFrom, var0.method_23318());
         if (kit.gliding
            && !(fellFrom - var0.method_23318() < 4.2)
            && !var1.working()
            && (!var2.working() || var2.state() == dw.d.WALKING)
            && (digger == null || !digger.drops())) {
            B2.m13(false, false, false, false, ticks % 2 == 0, false);
            return true;
         } else {
            return false;
         }
      } else {
         fellFrom = var0.method_23318();
         return false;
      }
   }

   private static boolean toolless(dz var0) {
      if (kit.tool != -1 && kit.toolLeft >= 0.02) {
         return false;
      } else {
         d0.say("Auto Base Finder: nothing left to dig with ({})", kit.words());
         var0.stop();
         stop = phase == dh.p.TRAVEL ? stop : null;
         cave = null;
         entrance = null;
         dh.p var1 = phase != dh.p.INSPECT && phase != dh.p.CHECK ? phase : inspectFrom;
         go(dh.p.READY, "");
         back = var1;
         return true;
      }
   }

   private static void shut(class_310 var0, class_746 var1, dd var2) {
      detail = "waiting for the menu to close";
      shutFor++;
      if (var1.field_7512 != var1.field_7498 && shutFor > 900 && !var0.method_1569()) {
         d0.say("Auto Base Finder: closed a menu nobody looked at: {}", var0.field_1755 == null ? "" : var0.field_1755.getClass().getSimpleName());
         var1.method_7346();
         shutFor = 0;
      } else if (shutFor == 900) {
         dev.uwuclient.o.d.push(var2.name(), "Waits until the menu is closed", "circle-pause", false, 4.0F);
         call(var0);
      }
   }

   private static void waiting(class_310 var0, class_746 var1, dd var2) {
      if (var1.method_29504()) {
         pause(var0, "You died", true);
      } else if (!var1.method_7325() && !taking && (!dev.uwuclient.h.t.driving() || holding) && !B2.m11() && !dev.uwuclient.om.l.armed()) {
         boolean var3 = o.busy();
         o.tick(var0, var1);
         if (ticks % 4 == 0 || var3 && !o.busy()) {
            pack(var1, var2);
         }

         if (o.busy() || !i.free(var0)) {
            guard.stop(var0);
            release();
         } else if (guard.burns(var1) && space != null && digger != null) {
            space.begin(var1.method_33571(), edge);
            B2.m12(var0, var1, var2.camera);
            holding = true;
            guard.look(var0, var1, kit, var2);
            wayOut.tick(var0, var1, kit, digger, false);
         } else {
            wayOut.done();
            if (!guard.needed(var0, var1, kit, var2)) {
               guard.look(var0, var1, kit, var2);
               if (!danger(var0, var1, var2)) {
                  release();
               }
            } else {
               B2.m12(var0, var1, var2.camera);
               holding = true;
               guard.tick(var0, var1, kit, var2, false);
               if (danger(var0, var1, var2)) {
                  guard.cancelStrike();
               }
            }
         }
      } else {
         letGo(var0);
         guarded = false;
         if (phase == dh.p.FOUND) {
            resume = dh.p.RTP;
            quiet = -1;
            elsewhere = false;
            lacking = false;
            reason = "Base found";
            go(dh.p.PAUSED, reason);
         }
      }
   }

   private static void pack(class_746 var0, dd var1) {
      kit.read(var0, var1.drill.get());
      if (!var1.elytra.get()) {
         kit.gliding = false;
         kit.spareElytra = -1;
      }
   }

   private static boolean keys(class_310 var0) {
      return dev.uwuclient.eb.y.FREECAM.flying()
         ? false
         : devKey
            || down(var0, var0.field_1690.field_1894)
            || down(var0, var0.field_1690.field_1881)
            || down(var0, var0.field_1690.field_1913)
            || down(var0, var0.field_1690.field_1849)
            || down(var0, var0.field_1690.field_1903)
            || down(var0, var0.field_1690.field_1832);
   }

   private static boolean down(class_310 var0, class_304 var1) {
      if (!var1.method_1434()) {
         return false;
      } else {
         class_306 var2 = ((M1617)var1).uwuclient$movementKey();
         return var2.method_1442() != class_307.field_1668 || var2.method_1444() < 0 || class_3675.method_15987(var0.method_22683(), var2.method_1444());
      }
   }

   private static void again(class_310 var0, class_746 var1, dd var2, boolean var3) {
      boolean var4 = var0.field_1755 instanceof class_433 && !var0.method_1569() && var2.behindMenus.get();
      boolean var5 = var3
         || dev.uwuclient.eb.y.FREECAM.flying()
         || var0.field_1755 != null && !var4
         || var0.field_1690.field_1886.method_1434()
         || var0.field_1690.field_1904.method_1434()
         || Math.abs(class_3532.method_15393(var1.method_36454() - lastYaw)) + Math.abs(var1.method_36455() - lastPitch) > 0.01F
         || var1.method_29504()
         || var1.method_7325()
         || var1.method_5765()
         || var1.method_31549().field_7479;
      lastYaw = var1.method_36454();
      lastPitch = var1.method_36455();
      if (ticks % 10 == 0) {
         pack(var1, var2);
      }

      String var6 = lacking ? lack(var2) : null;
      quiet = !var5 && var6 == null ? quiet + 1 : 0;
      int var7 = var2.again.intValue() * 20;
      if (var7 > 0 && quiet >= var7) {
         goOn(var0);
      } else {
         if (var6 != null) {
            detail = var6;
         } else if (var7 > 0 && quiet >= 20) {
            detail = "Goes on in " + class_3532.method_15386((var7 - quiet) / 20.0F) + " s";
         } else if (!lacking) {
            detail = reason;
         }
      }
   }

   private static String pauseWord(dd var0) {
      int var1 = var0.start.key();
      int var2 = var0.again.intValue();
      if (var1 != -1 && var1 > 0) {
         return "You took over. " + class_307.field_1668.method_1447(var1).method_27445().getString() + " to go on";
      } else {
         return var2 > 0 ? "You took over. Goes on in " + var2 + " s" : "You took over. Switch it off and on to go on";
      }
   }

   private static void pollKey(class_310 var0, dd var1) {
      int var2 = var1.start.key();
      boolean var3 = var2 != -1 && var2 > 0 && var0.field_1755 == null && class_3675.method_15987(var0.method_22683(), var2);
      if (var3 && !keyHeld) {
         toggle(var0);
      }

      keyHeld = var3;
   }

   static void toggle(class_310 var0) {
      if (started) {
         if (active()) {
            pause(var0, "Paused", true);
         } else {
            if (elsewhere && module().first.is("This place")) {
               resume = dh.p.READY;
               leaving = false;
            }

            goOn(var0);
         }
      }
   }

   private static void remember(dz var0) {
      class_2338 var1 = var0.dug();
      if (var1 != null && var1.method_10264() < 64) {
         trail.add(cell(var1.method_10263(), var1.method_10264(), var1.method_10260()));
      }
   }

   private static long cell(double var0, double var2, double var4) {
      return z.key(
         Math.floorDiv(class_3532.method_15357(var0), 4), Math.floorDiv(class_3532.method_15357(var2), 4), Math.floorDiv(class_3532.method_15357(var4), 4)
      );
   }

   static boolean cut(class_2338 var0) {
      return cuts.contains(var0.method_10063());
   }

   private static boolean own(double var0, double var2, double var4) {
      for (double[] var7 : theirs) {
         if (Math.abs(var7[0] - var0) < 9.0 && Math.abs(var7[1] - var2) < 7.0 && Math.abs(var7[2] - var4) < 9.0) {
            return false;
         }
      }

      for (int var9 = -1; var9 <= 1; var9++) {
         for (int var10 = -1; var10 <= 1; var10++) {
            for (int var8 = -1; var8 <= 1; var8++) {
               if (trail.contains(cell(var0 + var9 * 4, var2 + var10 * 4, var4 + var8 * 4))) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static boolean city(dev.uwuclient.ol.g.m var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (var1 != null && !var0.tunnel() && !(var0.y()[0] > -8.0)) {
         int var2 = class_3532.method_15357(var0.x()[0]) >> 2;
         int var3 = class_3532.method_15357(var0.y()[0]) >> 2;
         int var4 = class_3532.method_15357(var0.z()[0]) >> 2;

         for (int var5 = -1; var5 <= 1; var5++) {
            for (int var6 = -1; var6 <= 1; var6++) {
               if (var1.method_16359(var2 + var5 * 7, Math.min(var3, -10), var4 + var6 * 7).method_40225(class_1972.field_37543)) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static List<z.n> dugRooms() {
      ArrayList var0 = new ArrayList();

      for (dev.uwuclient.ol.g.m var2 : dev.uwuclient.ol.g.dug()) {
         if (!var2.tunnel() && !var2.shaft() && var2.y()[0] < 0.0 && !own(var2.x()[0], var2.y()[0], var2.z()[0]) && !city(var2)) {
            if (theirs.stream()
               .noneMatch(var1 -> Math.abs(var1[0] - var2.x()[0]) < 3.0 && Math.abs(var1[1] - var2.y()[0]) < 3.0 && Math.abs(var1[2] - var2.z()[0]) < 3.0)) {
               theirs.add(new double[]{var2.x()[0], var2.y()[0], var2.z()[0]});
            }

            var0.add(new z.n(var2.x()[0], var2.y()[0], var2.z()[0], (int)var2.blocks()));
         }
      }

      return var0;
   }

   private static boolean danger(class_310 var0, class_746 var1, dd var2) {
      di.a var3 = null;
      String var4 = "Go on";

      for (di.a var6 : guard.alarms()) {
         String var7 = var6 == di.a.PLAYER ? (guard.below() ? "Set home + RTP" : var2.players.get()) : var2.danger.get();
         if (!var7.equals("Set home + RTP") || !departAfterHome && onceDown == null && active() && (phase != dh.p.READY || !leaving)) {
            if ((var6 == di.a.AIR || var6 == di.a.WARDEN) && !var7.equals("Log out")) {
               var7 = "RTP away";
            }

            if (ticks >= alarmRest.getOrDefault(var6, 0)
               && weight(var7) > weight(var4)
               && (var6 != di.a.HEALTH || fleeHealth <= 0 || !(var1.method_6032() >= fleeHealth))
               && (phase != dh.p.RTP && !guard.burning() || var7.equals("Log out"))
               && (phase != dh.p.PAUSED || !var7.equals("Pause"))) {
               var3 = var6;
               var4 = var7;
            }
         }
      }

      if (var3 == null) {
         return false;
      } else {
         String var8 = switch (var3) {
            case PLAYER -> guard.below() ? "Player below Y 0" : "Player close by";
            case TOTEM -> "No totem left";
            case AIR -> "Out of air";
            case WARDEN -> "Warden close by";
            default -> "Low health";
         };
         d0.say("Auto Base Finder: {} ({} hp, {} totems)", var8, var1.method_6032(), kit.totems);
         if (var4.equals("Set home + RTP")) {
            alarmRest.put(var3, ticks + 200);
            dev.uwuclient.o.d.push(var2.name(), var8 + " · Set home + RTP", "house", true, 4.0F);
            if (phase == dh.p.HOME) {
               departAfterHome = true;
               return false;
            } else {
               onGround(var0, var1, () -> {
                  letGo(var0);
                  departAfterHome = true;
                  homes.escape(var0, var1);
                  go(dh.p.HOME, var8);
               });
               return onceDown == null;
            }
         } else if (var4.equals("Log out")) {
            letGo(var0);
            dev.uwuclient.o.d.push(var2.name(), var8 + ": logged out", "shield-alert", false, 6.0F);
            tell();
            dc.stopped(var2, var8 + ": logged out", places, bases);
            var2.setEnabled(false);
            class_5250 var10 = class_2561.method_43470(B0.m50(var8));
            var0.method_73360(var10);
            if (var0.field_1755 != null) {
               var0.method_1507(new class_419(var0.field_1755, class_2561.method_43470(var2.name()), var10));
            }

            return true;
         } else {
            if (var3 == di.a.TOTEM) {
               guard.reset();
            }

            alarmRest.put(var3, ticks + 200);
            if (var4.equals("Pause")) {
               onGround(var0, var1, () -> {
                  pause(var0, var8, true);
                  guarded = true;
               });
               return onceDown == null;
            } else {
               fleeHealth = Math.max(1, (int)var1.method_6032());
               dev.uwuclient.o.d.push(var2.name(), var8 + ": on to a new place", "shield-alert", false, 4.0F);
               boolean var9 = var3 == di.a.PLAYER;
               onGround(var0, var1, () -> {
                  leave(var0);
                  waitForVoice = var9 && dr.playing();
               });
               return onceDown == null;
            }
         }
      }
   }

   private static int weight(String var0) {
      return switch (var0) {
         case "Log out" -> 3;
         case "RTP away", "Set home + RTP" -> 2;
         case "Pause" -> 1;
         default -> 0;
      };
   }

   private static void lava(class_310 var0, class_746 var1, dd var2, dz var3, d3 var4) {
      if (var4.working() && (var1.method_5771() || var1.method_6128())) {
         var4.tick(var0, var1, kit);
         if (var4.working()) {
            return;
         }
      }

      boolean var5 = phase == dh.p.RTP && rtp.working();
      detail = "getting out of the lava";
      boolean var6 = wayOut.tick(var0, var1, kit, var3, var5 && (wayOut.stuck() || !rtp.refused()));
      if (phase != dh.p.RTP && wayOut.hopeless(var1)) {
         d0.say("Auto Base Finder: in lava at {} with no way out in time ({} hp)", var1.method_24515().method_23854(), var1.method_6032());
         dev.uwuclient.o.d.push(var2.name(), "No way out of the lava: on to a new place", "flame", false, 4.0F);
         leave(var0);
      } else if (var6) {
         if (var5) {
            rtp.notYet();
         }
      } else {
         if (var5) {
            detail = "waiting to be moved";
            if (Math.abs(var1.method_23318() - var1.field_6036) > 0.004 && phaseTicks < 60) {
               rtp.notYet();
            }

            guard.endure(var0, var1, kit);
         }
      }
   }

   private static void leave(class_310 var0) {
      waitForVoice = departAfterHome && dr.playing();
      letGo(var0);
      rtp.begin();
      go(dh.p.RTP, "");
   }

   private static void onGround(class_310 var0, class_746 var1, Runnable var2) {
      d3 var3 = flyer;
      if (var1.method_6128() && var3 != null && travel != null) {
         onceDown = var2;
         onceDownAt = ticks;
         if (var3.working()) {
            var3.landNear(var1, var1.method_23317(), var1.method_23318() - 6.0, var1.method_23321());
         } else {
            travel.stop(var0);
            travel.land(var1);
         }
      } else {
         var2.run();
      }
   }

   private static void comeDown(class_310 var0, class_746 var1, dd var2, d3 var3, dw var4, boolean var5) {
      detail = "coming down first";
      if (var3.working() && var5) {
         var3.tick(var0, var1, kit);
      } else if (var5) {
         if (!var4.landing()) {
            var4.land(var1);
         }

         var4.tick(var0, var1, kit, var2);
      }

      Runnable var6 = onceDown;
      if (var6 != null && (!var5 && (var1.method_24828() || var1.method_5799()) || ticks - onceDownAt > 500)) {
         onceDown = null;
         var6.run();
      }
   }

   private static void ready(class_310 var0, class_746 var1, dd var2) {
      if (phaseTicks >= 12) {
         if (!var1.method_24828() && !var1.method_5799()) {
            if (phaseTicks >= 60) {
               detail = "waiting for solid ground";
            }

            if (phaseTicks > 400) {
               if (!leaving && rtp.jumps <= 0) {
                  pause(var0, "Stand on the ground first", true);
               } else {
                  leave(var0);
               }
            }
         } else if (kit.change() && phaseTicks < 200) {
            o.wear(var0, var1, kit.spareElytra, kit.hotbarRoom(var1));
         } else if (homes.working()) {
            homes.tick(var0, var1);
         } else if (!homesKnown && leaving && var2.found.is("Set home, go on") && dc.ready(var2) && w.name(var0) == null) {
            homesKnown = true;
            homes.look(var0, var1);
         } else {
            d4.x var3 = var1.method_24828() ? need(var1, var2) : null;
            if (var3 != null) {
               if (kit.free < 1) {
                  if (kit.rubble > 0 && phaseTicks < 200) {
                     drop(var0, var1);
                  } else {
                     sold.put(var3.name(), ticks + 12000);
                     dev.uwuclient.o.d.push(var2.name(), var3.name() + " not bought: your inventory is full", "shopping-cart", false, 4.0F);
                  }
               } else {
                  shop.begin(var3, var2.budget.get() * 1000000.0);
                  go(dh.p.SHOP, var3.name());
               }
            } else {
               String var4 = lack(var2);
               if (var4 != null) {
                  pause(var0, var4, true);
                  lacking = true;
                  quiet = 0;
               } else {
                  dh.p var5 = back;
                  back = null;
                  if (leaving) {
                     leave(var0);
                  } else if (var5 != dh.p.CAVES && (var5 == null || plan == null)) {
                     loadedAt = flagsAt = ticks;
                     go(dh.p.LOOK, "");
                  } else {
                     go(var5, "");
                  }
               }
            }
         }
      }
   }

   private static void drop(class_310 var0, class_746 var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 35; var3 >= 0 && var2.size() < 6; var3--) {
         if (dp.rubble(var1.method_31548().method_5438(var3))) {
            var2.add(var3);
         }
      }

      o.drop(var0, var1, var2);
   }

   private static String lack(dd var0) {
      boolean var1 = var0.mode.is("Caves");
      if (var1 && !kit.flies()) {
         return var0.elytra.get() ? "Put on an elytra for the caves" : "The caves need your elytra";
      } else if (var1 && kit.rockets < 8) {
         return "Too few fireworks for the caves";
      } else if (kit.tool == -1) {
         return "No pickaxe to dig with";
      } else {
         return kit.toolLeft < 0.02 ? "Your pickaxe is nearly broken" : null;
      }
   }

   private static d4.x need(class_746 var0, dd var1) {
      if (!var1.buy.get()) {
         return null;
      } else {
         ArrayList<d4.x> var2 = new ArrayList();
         if (var1.buyTotems.get() && kit.totems < var1.totems.intValue()) {
            var2.add(
               new d4.x(
                  "Totem",
                  "shield",
                  dev.uwuclient.h.u::totem,
                  List.of("totem", "combat", "pvp", "gear"),
                  "totem of undying",
                  1,
                  var1.totemPrice.get() * 1000.0,
                  var1.totems.intValue()
               )
            );
         }

         if (var1.buyDrill.get() && var1.drill.get() && (kit.tool == -1 || !kit.drill || kit.toolLeft < 0.03)) {
            var2.add(
               new d4.x(
                  "Drill",
                  "pickaxe",
                  var0x -> dp.drill(var0x) && dp.left(var0x) > 0.5,
                  List.of("pickaxe", "tool", "shard", "drill"),
                  "shard pickaxe",
                  1,
                  var1.drillPrice.get() * 1000000.0,
                  1
               )
            );
         }

         if (var1.buyElytra.get() && var1.elytra.get() && !kit.flies()) {
            var2.add(
               new d4.x(
                  "Elytra",
                  "feather",
                  var0x -> dev.uwuclient.h.u.elytra(var0x) && dp.left(var0x) > 0.5,
                  List.of("elytra", "gear", "armor", "end"),
                  "elytra",
                  1,
                  var1.elytraPrice.get() * 1000000.0,
                  1
               )
            );
         }

         if (var1.buyRockets.get() && var1.elytra.get() && kit.flies() && kit.rockets < var1.rockets.intValue()) {
            var2.add(
               new d4.x(
                  "Fireworks",
                  "rocket",
                  dev.uwuclient.h.u::rocket,
                  List.of("rocket", "firework", "elytra", "misc", "utility"),
                  "firework rocket",
                  64,
                  var1.rocketPrice.get() * 1000.0,
                  kit.rockets + 64
               )
            );
         }

         if (var1.buyFood.get() && kit.food < 8) {
            var2.add(
               new d4.x(
                  "Food",
                  "drumstick",
                  var0x -> var0x.method_31574(class_1802.field_8176) || var0x.method_31574(class_1802.field_8261) || var0x.method_31574(class_1802.field_8071),
                  List.of("food", "steak", "farm"),
                  "steak",
                  64,
                  var1.foodPrice.get() * 1000.0,
                  kit.food + 32
               )
            );
         }

         if (var1.buyApples.get() && kit.apples < 8) {
            var2.add(
               new d4.x(
                  "Golden apples",
                  "apple",
                  var0x -> var0x.method_31574(class_1802.field_8463),
                  List.of("golden apple", "food", "combat", "pvp"),
                  "golden apple",
                  64,
                  var1.applePrice.get() * 1000000.0,
                  kit.apples + 16
               )
            );
         }

         if (var1.buyTrident.get() && var1.trident.get() && kit.trident == -1) {
            var2.add(
               new d4.x(
                  "Trident",
                  "wind",
                  var1x -> var1x.method_31574(class_1802.field_8547) && riptide(var0, var1x) && dp.left(var1x) > 0.4,
                  List.of("trident", "weapon", "combat", "tool"),
                  "trident",
                  1,
                  var1.tridentPrice.get() * 1000000.0,
                  1
               )
            );
         }

         for (d4.x var4 : var2) {
            if (sold.getOrDefault(var4.name(), 0) <= ticks) {
               return var4;
            }
         }

         return null;
      }
   }

   private static boolean riptide(class_746 var0, class_1799 var1) {
      return dp.level(var0, var1, class_1893.field_9104) >= 2;
   }

   private static void shopping(class_310 var0, class_746 var1) {
      B2.m13(false, false, false, false, false, false);
      shop.tick(var0, var1);
      if (!shop.working()) {
         d4.x var2 = shop.want();
         String var3 = var2 == null ? "" : var2.name();
         if (shop.state() == d4.q.DONE) {
            dev.uwuclient.o.d.push(
               module().name(), "Bought " + shop.bought() + " " + var3.toLowerCase(Locale.ROOT) + " for " + ds.money(shop.paid()), "shopping-cart", true
            );
         } else {
            sold.put(var3, ticks + 12000);
            dev.uwuclient.o.d.push(module().name(), var3 + " not bought: " + shop.why(), "shopping-cart", false, 4.0F);
         }

         shop.stop(var0);
         go(dh.p.READY, "");
      }
   }

   private static void moveOn(class_310 var0, class_746 var1, dd var2) {
      B2.m13(false, false, false, false, var1.method_5799() && !rtp.due(), false);
      if (rtp.state() == d1.h.IDLE) {
         rtp.begin();
      }

      if (rtp.state() == d1.h.FAILED) {
         pause(var0, rtp.why(), true);
      } else {
         detail = rtp.state() == d1.h.WAITING ? "waiting to be moved" : "";
      }
   }

   private static void placeDone(class_310 var0, class_746 var1, dd var2, String var3) {
      places++;
      d0.say("Auto Base Finder: done here ({}): {}", var3, eyes.describe());
      if (var2.susOnly()) {
         if (spot != null) {
            targets.retire(spot.rects.getFirst());
         }
      } else if (spot != null) {
         visited.add(new double[]{spot.x, spot.z});
      } else {
         visited.add(new double[]{var1.method_23317(), var1.method_23321()});
      }

      if (digger != null) {
         digger.stop();
      }

      if (flyer != null) {
         flyer.stop();
      }

      spot = null;
      plan = null;
      stop = null;
      back = null;
      overLand = false;
      if (var2.mode.is("Sus chunks") && kit.tool != -1 && kit.toolLeft > 0.03) {
         double var4 = var1.method_23318() < 4.0 ? 140.0 : (kit.gliding && kit.rockets > 3 ? 900.0 : 160.0);

         for (dh.b var7 : flags(var0, var1, var2)) {
            if (var2.susOnly() || Math.hypot(var7.x - var1.method_23317(), var7.z - var1.method_23321()) < var4) {
               take(var0, var1, var7);
               if (phase == dh.p.SEARCH && digger != null) {
                  digger.coast(var1);
               }

               return;
            }
         }
      }

      leaving = true;
      go(dh.p.READY, var3);
   }

   private static void lookRound(class_310 var0, class_746 var1, dd var2, dz var3) {
      var3.survey(var1, 24.0);
      int var4 = var0.field_1687 == null ? 0 : var0.field_1687.method_2935().method_14151();
      if (Math.abs(var4 - loadedChunks) > 3) {
         loadedChunks = var4;
         loadedAt = ticks;
      }

      if (var1.method_6032() < Math.min((double)var1.method_6063(), var2.health.get() * 2.0 + 4.0) && phaseTicks < 1200 && kit.food + kit.apples > 0) {
         detail = "healing first";
      } else if (var2.mode.is("Caves")) {
         ArrayList var11 = new ArrayList();
         if (phaseTicks > 40) {
            spawners(var11, var1, B0.m65(var0));
         }

         if (!var11.isEmpty()) {
            take(var0, var1, (dh.b)var11.getFirst());
         } else if (phaseTicks > 60 && (seed() != null || phaseTicks > 240)) {
            startCaves();
         }
      } else {
         List<dh.b> var5 = flags(var0, var1, var2);
         int var6 = 0;

         for (dh.b var8 : var5) {
            var6 = var6 * 31 + (int)var8.x * 7 + (int)var8.z;
         }

         if (var6 != flagsHash) {
            flagsHash = var6;
            flagsAt = ticks;
         }

         boolean var12 = ticks - loadedAt > 30 && ticks - flagsAt > 40;
         int var13 = (int)(var2.look.get() * 20.0);
         if (var2.sus.get() && dev.uwuclient.k.p.reading()) {
            var13 += Math.min(var13, 200);
         }

         detail = var5.isEmpty() ? "" : ((dh.b)var5.getFirst()).title;
         if (var5.isEmpty() || (phaseTicks <= 100 || !var12) && phaseTicks < var13 && (phaseTicks <= 40 || !((dh.b)var5.getFirst()).title.equals("Spawner"))) {
            if (phaseTicks >= var13 && (ticks - loadedAt >= 20 || phaseTicks >= var13 * 2)) {
               if (!var2.susOnly()) {
                  String var9 = var2.nothing.get();
                  switch (var9) {
                     case "Look around first":
                        if (!startScout(var0, var1, var2)) {
                           placeDone(var0, var1, var2, "nothing flagged");
                        }
                        break;
                     case "Fly the caves":
                        if (kit.flies() && kit.rockets >= 8) {
                           startCaves();
                        } else {
                           placeDone(var0, var1, var2, "nothing flagged");
                        }
                        break;
                     case "Dig anyway":
                        take(var0, var1, around("Just here", var1.method_23317(), var1.method_23321(), 40, 0.1));
                        break;
                     default:
                        placeDone(var0, var1, var2, "nothing flagged");
                  }
               } else if (!closer(var0, var1, var2, dh.p.LOOK) && (!var2.scouting() || !startScout(var0, var1, var2))) {
                  placeDone(var0, var1, var2, "nothing flagged");
               }
            }
         } else {
            take(var0, var1, (dh.b)var5.getFirst());
         }
      }
   }

   private static boolean startScout(class_310 var0, class_746 var1, dd var2) {
      if (var2.elytra.get()
         && kit.gliding
         && kit.elytraUses >= 40
         && kit.rockets >= 3
         && travel != null
         && var0.field_1687 != null
         && (var1.method_5799() || dw.openSky(var0.field_1687, var1))) {
         for (int var3 = 0; var3 < 8; var3++) {
            double var4 = Math.toRadians(var1.method_36454() + 90.0 + (var3 % 2 == 0 ? 1 : -1) * 45.0 * ((var3 + 1) / 2));
            scoutX = var1.method_23317() + Math.cos(var4) * var2.scout.get();
            scoutZ = var1.method_23321() + Math.sin(var4) * var2.scout.get();
            if (edge == null || !edge.near(scoutX, scoutZ)) {
               travel.to(var0, var1, kit, var2, scoutX, scoutZ, 12.0);
               go(dh.p.SCOUT, "looking for a flag");
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static dh.b around(String var0, double var1, double var3, int var5, double var6) {
      int var8 = class_3532.method_15357(var1);
      int var9 = class_3532.method_15357(var3);
      return new dh.b(var0, List.of(new d7.o(var8 - var5, var9 - var5, var8 + var5, var9 + var5)), var1, var3, var6);
   }

   private static boolean touchable(z.l var0) {
      return var0.doubt() > 0
         && eyes.spawners
            .of(var0, d5.r.DOUBT)
            .stream()
            .anyMatch(var0x -> (edge == null || !edge.shut(var0x.x(), var0x.z())) && (!module().susOnly() || targets.accepts(var0x.x(), var0x.y(), var0x.z())));
   }

   private static void spawners(List<dh.b> var0, class_746 var1, boolean var2) {
      for (z.l var4 : eyes.sites()) {
         if (var4.y() >= 0.0
            && (var4.certain() || touchable(var4))
            && !gone(var4)
            && !dm.known(var4, var2)
            && !seenAlready(var4.x(), var4.z())
            && (edge == null || !edge.shut(class_3532.method_15357(var4.x()), class_3532.method_15357(var4.z())))) {
            var0.add(around("Spawner", var4.x(), var4.z(), 12, 9.0));
         }
      }

      var0.sort(Comparator.comparingDouble(var1x -> Math.hypot(var1x.x - var1.method_23317(), var1x.z - var1.method_23321())));
   }

   private static void collect(class_310 var0, dd var1) {
      if (phase == dh.p.LOOK) {
         targets.clear();
      }

      if (phase == dh.p.SCOUT && var0.field_1724 != null) {
         landingX = var0.field_1724.method_31477() >> 4;
         landingZ = var0.field_1724.method_31479() >> 4;
      }

      targets.collect(
         dev.uwuclient.k.p.areas(),
         var1.strong.get(),
         landingX,
         landingZ,
         var0.field_1690.method_38521() + 1,
         (var0x, var1x) -> edge == null || !edge.shut(var0x * 16 + 8, var1x * 16 + 8)
      );
   }

   private static d7.o nextPatch(class_746 var0, dd var1) {
      int var2 = Math.floorDiv(depth(var1, false), 16);
      int var3 = Math.floorDiv(depth(var1, true), 16);
      return targets.next(
         var0.method_23317(), var0.method_23321(), (var2x, var3x) -> SEEN.complete(var2x, var2, var3x) && (var2 == var3 || SEEN.complete(var2x, var3, var3x))
      );
   }

   private static List<dh.b> flags(class_310 var0, class_746 var1, dd var2) {
      if (var2.susOnly()) {
         collect(var0, var2);
         d7.o var11 = nextPatch(var1, var2);
         return var11 == null ? List.of() : List.of(new dh.b("Sus chunk", List.of(var11), var11.middleX(), var11.middleZ(), 1.0));
      } else {
         ArrayList<dh.b> var3 = new ArrayList();
         spawners(var3, var1, B0.m65(var0));
         if (var2.finds.get()) {
            for (dev.uwuclient.x.w.m var5 : dev.uwuclient.x.w.leads(var0)) {
               var3.add(around(var5.title(), var5.x(), var5.z(), var5.likely() ? 32 : 24, var5.confidence() + (var5.likely() ? 0.9 : 0.0)));
            }
         }

         if (var2.dug.get()) {
            for (dev.uwuclient.ol.g.m var15 : dev.uwuclient.ol.g.dug()) {
               if (!var15.shaft() && !city(var15)) {
                  int var6 = 0;

                  for (int var7 = 1; var7 < var15.y().length; var7++) {
                     var6 = var15.y()[var7] < var15.y()[var6] ? var7 : var6;
                  }

                  if (var15.y()[var6] < 0.0 && !own(var15.x()[var6], var15.y()[var6], var15.z()[var6])) {
                     var3.add(
                        around(
                           var15.tunnel() ? "Dug tunnel" : "Dug room",
                           var15.x()[var6],
                           var15.z()[var6],
                           28,
                           0.6 + Math.min(0.6, var15.blocks() / 300.0) + (var15.drill() ? 0.1 : 0.0)
                        )
                     );
                  }
               }
            }
         }

         if (var2.opsec.get() && dev.uwuclient.eb.y.OPSEC_AVENGERS.enabled()) {
            for (dev.uwuclient.ot.i.l var16 : dev.uwuclient.ot.y.found()) {
               if (var16.flagged()) {
                  ArrayList var18 = new ArrayList();

                  for (dev.uwuclient.ot.f.c var8 : var16.spot().rects()) {
                     var18.add(chunks(var8.minX(), var8.minZ(), var8.maxX(), var8.maxZ()));
                  }

                  area(var3, "Flagged area", var18, 1.9);
               }
            }
         }

         boolean var14 = B0.m65(var0);
         int var17 = Math.floorDiv(depth(var2, false), 16);
         double var19 = kit.gliding ? 700.0 : 220.0;
         var3.removeIf(
            var5x -> Math.hypot(var5x.x - var1.method_23317(), var5x.z - var1.method_23321()) > var19
               || seenAlready(var5x.x, var5x.z)
               || dm.known(var5x.x, var5x.z, var14)
               || !var5x.title.equals("Spawner") && lookedThrough(var5x, var17)
               || edge != null && edge.shut(class_3532.method_15357(var5x.x), class_3532.method_15357(var5x.z))
         );
         HashMap var21 = new HashMap();

         for (dh.b var10 : var3) {
            var21.put(var10, var10.worth - Math.hypot(var10.x - var1.method_23317(), var10.z - var1.method_23321()) / (kit.gliding ? 500.0 : 160.0));
         }

         var3.sort(Comparator.<dh.b>comparingDouble(var1x -> (Double)var21.get(var1x)).reversed());
         return var3;
      }
   }

   private static d7.o chunks(int var0, int var1, int var2, int var3) {
      return new d7.o(var0 << 4, var1 << 4, (var2 << 4) + 15, (var3 << 4) + 15);
   }

   private static void area(List<dh.b> var0, String var1, List<d7.o> var2, double var3) {
      double var5 = 0.0;
      double var7 = 0.0;
      double var9 = 0.0;

      for (d7.o var12 : var2) {
         double var13 = (double)(var12.maxX() - var12.minX() + 1) * (var12.maxZ() - var12.minZ() + 1);
         var5 += var12.middleX() * var13;
         var7 += var12.middleZ() * var13;
         var9 += var13;
      }

      if (var9 > 0.0) {
         var0.add(new dh.b(var1, var2, var5 / var9, var7 / var9, var3 - Math.min(0.9, var9 / 17920.0)));
      }
   }

   private static boolean seenAlready(double var0, double var2) {
      for (double[] var5 : visited) {
         if (Math.hypot(var5[0] - var0, var5[1] - var2) < 40.0) {
            return true;
         }
      }

      return false;
   }

   private static boolean lookedThrough(dh.b var0, int var1) {
      int var2 = 0;
      int var3 = 0;

      for (d7.o var5 : var0.rects) {
         for (int var6 = Math.floorDiv(var5.minX(), 4); var6 <= Math.floorDiv(var5.maxX(), 4); var6++) {
            for (int var7 = Math.floorDiv(var5.minZ(), 4); var7 <= Math.floorDiv(var5.maxZ(), 4); var7++) {
               var2++;
               var3 += SEEN.has(var6, var1, var7) ? 1 : 0;
            }
         }
      }

      return var3 > var2 * 0.7;
   }

   private static void take(class_310 var0, class_746 var1, dh.b var2) {
      spot = var2;
      secondLayer = false;
      List var3 = edge == null ? var2.rects : var2.rects.stream().map(edge::clip).filter(Objects::nonNull).toList();
      plan = sweep(var3.isEmpty() ? var2.rects : var3, Math.floorDiv(depth(module()), 16));
      if (plan.done() == 1.0 && module().height.is("Both")) {
         secondLayer = true;
         plan = sweep(plan.rects, Math.floorDiv(depth(module()), 16));
      }

      lastLook = false;
      boolean var4 = var1.method_23318() < 4.0;
      double var5 = var4 ? scanRadius() : 23.0;
      plan.lay(var5, var1.method_23317(), var1.method_23321());
      stop = var2.title.equals("Spawner") ? null : plan.next(var1.method_23317(), var1.method_23321(), var5);
      if (stop == null) {
         stop = new int[]{class_3532.method_15357(var2.x), class_3532.method_15357(var2.z)};
      }

      downTries = 0;
      if (phase == dh.p.SCOUT && !var4 && travel != null && travel.flying() && var1.method_6128()) {
         travel.to(var0, var1, kit, module(), stop[0] + 0.5, stop[1] + 0.5, module().susOnly() ? 2.0 : 9.0);
         go(dh.p.TRAVEL, var2.title);
      } else {
         if (travel != null) {
            travel.stop(var0);
         }

         double var7 = Math.hypot(stop[0] - var1.method_23317(), stop[1] - var1.method_23321());
         d0.say(
            "Auto Base Finder goes for: {}, {} by {} blocks round {} {}, {} blocks away, {}% of it seen before",
            var2.title,
            plan.width * 4,
            plan.depth * 4,
            Math.round(var2.x),
            Math.round(var2.z),
            Math.round(var7),
            Math.round(plan.done() * 100.0)
         );
         dev.uwuclient.o.d.push(module().name(), String.format(Locale.ROOT, "%s, %d m away", var2.title, Math.round(var7)), "radar", true);
         if (var4 && var1.method_23318() > depth(module()) + 12 && module().susOnly() && plan.contains(var1.method_23317(), var1.method_23321())) {
            go(dh.p.DOWN, var2.title);
         } else if (!var4 || !module().susOnly() && !(var7 < 140.0)) {
            if (!(var7 < 60.0)
               || !(var1.method_23318() < 45.0)
               || var0.field_1687 == null
               || dw.openSky(var0.field_1687, var1)
               || module().susOnly() && !plan.contains(var1.method_23317(), var1.method_23321())) {
               go(dh.p.TRAVEL, var2.title);
            } else {
               go(dh.p.DOWN, var2.title);
            }
         } else {
            depth = depth(module());
            searchStart = ticks;
            stopTries = 0;
            stop = null;
            go(dh.p.SEARCH, var2.title);
         }
      }
   }

   private static d7 sweep(List<d7.o> var0, int var1) {
      d7 var2 = new d7(var0);
      if (module().susOnly()) {
         var2.retain(targets.snapshot());
      }

      var2.known((var1x, var2x) -> SEEN.has(var1x, var1, var2x));
      return var2;
   }

   private static void scout(class_310 var0, class_746 var1, dd var2, dw var3) {
      var3.tick(var0, var1, kit, var2);
      detail = "looking for a flag, " + Math.round(var3.left(var1)) + " m";
      if (phaseTicks % 10 == 0 || var3.state() == dw.d.THERE) {
         List var4 = flags(var0, var1, var2);
         if (!var4.isEmpty()) {
            take(var0, var1, (dh.b)var4.getFirst());
            return;
         }
      }

      if (var3.state() == dw.d.FAILED) {
         if (var3.why().equals("You took over")) {
            yours(var0, var2);
         } else {
            placeDone(var0, var1, var2, "could not fly on");
         }
      } else if (var3.state() == dw.d.THERE || phaseTicks > 4800 || var2.susOnly() && var3.state() == dw.d.WALKING && var3.left(var1) > 40.0) {
         var3.stop(var0);
         placeDone(var0, var1, var2, "nothing flagged on the way");
      }
   }

   private static void travel(class_310 var0, class_746 var1, dd var2, dw var3) {
      if (stop != null && var0.field_1687 != null) {
         double var4 = var2.susOnly() ? 2.0 : 9.0;
         if (phaseTicks == 1 || !var3.working() && var3.state() != dw.d.THERE && var3.state() != dw.d.FAILED) {
            var3.to(var0, var1, kit, var2, stop[0] + 0.5, stop[1] + 0.5, var4);
         }

         double var6 = var3.left(var1);
         detail = (spot == null ? "" : spot.title + ", ") + Math.round(var6) + " m";
         if ((phaseTicks == 1 || phaseTicks % 20 == 10 && var6 > 6.0) && var6 < 110.0) {
            class_2338 var8 = dw.dry(var0.field_1687, stop[0], stop[1], 120, false, var2.susOnly() ? plan : null);
            if (var8 != null
               && (Math.abs(var8.method_10263() + 0.5 - var3.x()) > 1.5 || Math.abs(var8.method_10260() + 0.5 - var3.z()) > 1.5)
               && Math.hypot(var8.method_10263() - stop[0], var8.method_10260() - stop[1]) > 2.5) {
               stop = new int[]{var8.method_10263(), var8.method_10260()};
               var3.to(var0, var1, kit, var2, var8.method_10263() + 0.5, var8.method_10260() + 0.5, var4);
            } else if (var8 == null && var6 < 60.0) {
               var3.stop(var0);
               placeDone(var0, var1, var2, "all water there");
               return;
            }
         }

         var3.tick(var0, var1, kit, var2);
         if (var3.state() == dw.d.THERE) {
            var3.stop(var0);
            if (var2.susOnly() && plan != null && !plan.contains(var1.method_23317(), var1.method_23321())) {
               var3.to(var0, var1, kit, var2, stop[0] + 0.5, stop[1] + 0.5, 0.9);
            } else {
               go(dh.p.DOWN, "");
            }
         } else {
            if (var3.state() == dw.d.FAILED) {
               if (var3.why().equals("You took over")) {
                  yours(var0, var2);
                  return;
               }

               var3.stop(var0);
               if (!(var6 < 90.0) || var2.susOnly() && (plan == null || !plan.contains(var1.method_23317(), var1.method_23321()))) {
                  placeDone(var0, var1, var2, "no way there");
               } else {
                  go(dh.p.DOWN, "");
               }
            } else if (phaseTicks > 6000) {
               var3.stop(var0);
               placeDone(var0, var1, var2, "it took too long to get there");
            }
         }
      } else {
         placeDone(var0, var1, var2, "nowhere to go");
      }
   }

   private static int depth(dd var0) {
      return depth(var0, secondLayer);
   }

   private static int depth(dd var0, boolean var1) {
      int var2 = level == null ? -64 : level.method_31607();
      if (var2 > -32) {
         return var2 + 5;
      } else {
         return var0.height.is("Middle") || var0.height.is("Both") && !var1 ? (var0.height.is("Both") ? var2 + 40 : var2 + 32) : var2 + 5;
      }
   }

   private static void down(class_310 var0, class_746 var1, dd var2, dz var3) {
      if (spot != null && spot.title.equals("Spawner")) {
         var3.survey(var1, 3.0);
         if (phaseTicks % 10 == 0 && !closer(var0, var1, var2, dh.p.DOWN) && phaseTicks > 80) {
            placeDone(var0, var1, var2, "no spawner there after all");
         }
      } else {
         depth = depth(var2);
         if (var1.method_31478() <= depth + 1 && var1.method_24828()) {
            var3.stop();
            searchStart = ticks;
            stopTries = 0;
            stop = null;
            if (plan != null) {
               plan.lay(scanRadius(), var1.method_23317(), var1.method_23321());
            }

            go(dh.p.SEARCH, "");
         } else {
            if (var3.state() == dz.m.IDLE || phaseTicks == 1) {
               var3.down(var1, kit, depth, 24);
            }

            var3.tick(var0, var1, kit);
            detail = "Y " + var1.method_31478() + " to " + depth;
            if (phaseTicks % 20 != 0 || !closer(var0, var1, var2, dh.p.DOWN)) {
               if (!closed(var0, var1, var2, var3)) {
                  if (var3.state() == dz.m.STUCK || var3.state() == dz.m.THERE && var1.method_31478() > depth + 1) {
                     var3.stop();
                     if (var1.method_31478() < 0 && var1.method_31478() - depth < 16) {
                        depth = var1.method_31478();
                        searchStart = ticks;
                        stop = null;
                        if (plan != null) {
                           plan.lay(scanRadius(), var1.method_23317(), var1.method_23321());
                        }

                        go(dh.p.SEARCH, "");
                        return;
                     }

                     if (++downTries > 4) {
                        placeDone(var0, var1, var2, "no safe way down: " + var3.why());
                        return;
                     }

                     double var4 = downTries * 2.3;
                     class_2338 var6 = var0.field_1687 != null && !(var1.method_23318() < 30.0)
                        ? dw.dry(
                           var0.field_1687,
                           class_3532.method_15357(var1.method_23317() + Math.cos(var4) * 18.0),
                           class_3532.method_15357(var1.method_23321() + Math.sin(var4) * 18.0),
                           12,
                           false,
                           var2.susOnly() ? plan : null
                        )
                        : null;
                     if (var6 != null) {
                        stop = new int[]{var6.method_10263(), var6.method_10260()};
                        go(dh.p.TRAVEL, "another way down");
                     }
                  } else if (phaseTicks > 5200) {
                     placeDone(var0, var1, var2, "digging down took too long");
                  }
               }
            }
         }
      }
   }

   private static boolean closed(class_310 var0, class_746 var1, dd var2, dz var3) {
      if (var3.state() == dz.m.STUCK && var3.why().equals("protected ground")) {
         var3.stop();
         placeDone(var0, var1, var2, "protected ground");
         return true;
      } else {
         return false;
      }
   }

   private static double reach() {
      return class_3532.method_15350(eyes.radius() - 3.5, 12.0, 44.0);
   }

   private static double scanRadius() {
      return belowFrom >= 0 && ticks - belowFrom > 300 ? reach() : Math.min(reach(), 22.0);
   }

   private static void narrow(class_310 var0, class_746 var1, dd var2, dz var3, d7 var4) {
      if (var2.susOnly() && spot != null && ticks % 20 == 0 && var0.field_1687 != null && !dev.uwuclient.k.p.reading()) {
         if (targets.narrow(spot.rects.getFirst(), dev.uwuclient.k.p.areas(), var2.strong.get(), var0.field_1687::method_8393)) {
            var4.retain(targets.snapshot());
            var4.lay(scanRadius(), var1.method_23317(), var1.method_23321());
            if (stop != null && !var4.contains(stop[0], stop[1])) {
               var3.stop();
               stop = null;
               stopTries = 0;
               arrivalTick = -1;
            }

            d0.say("Auto Base Finder: smaller sus area, keeping {}% at Y {}", Math.round(var4.done() * 100.0), depth);
         }
      }
   }

   private static void search(class_310 var0, class_746 var1, dd var2, dz var3) {
      d7 var4 = plan;
      if (var4 == null) {
         placeDone(var0, var1, var2, "nothing to search");
      } else {
         narrow(var0, var1, var2, var3, var4);
         lastLook = lastLook & stop == null;
         if (eyes.ground() != groundSeen) {
            groundSeen = eyes.ground();
            groundAt = ticks;
         }

         detail = Math.round(var4.done() * 100.0) + "% looked through";
         if (phaseTicks % 15 != 0 || !closer(var0, var1, var2, dh.p.SEARCH)) {
            if (ticks - searchStart > var2.minutes.get() * 1200.0) {
               placeDone(var0, var1, var2, "time is up");
            } else if (!closed(var0, var1, var2, var3)) {
               if (var3.state() == dz.m.THERE) {
                  if (stop != null && var4.pending(stop[0], stop[1])) {
                     if (arrivalTick < 0) {
                        arrivalTick = ticks;
                        arrivalRead = eyes.completed();
                     }

                     if (ticks - arrivalTick < 40 && eyes.completed() - arrivalRead < 2) {
                        var3.survey(var1, 2.0);
                        return;
                     }

                     var4.blocked(stop);
                  } else {
                     var4.passed();
                  }

                  arrivalTick = -1;
                  stopTries = 0;
                  stop = null;
                  var3.stop();
               } else if (var3.state() == dz.m.STUCK) {
                  d0.say("Auto Base Finder: cannot get to {} {}: {}", stop == null ? 0 : stop[0], stop == null ? 0 : stop[1], var3.why());
                  if (stop != null) {
                     var4.blocked(stop);
                  }

                  stop = null;
                  var3.stop();
                  if (++stopTries > 3) {
                     placeDone(var0, var1, var2, "no way on: " + var3.why());
                     return;
                  }
               }

               if (stop != null && var3.working() && !var4.pending(stop[0], stop[1]) && !var4.worth(stop, scanRadius())) {
                  stop = null;
                  var3.stop();
               }

               if (stop == null) {
                  arrivalTick = -1;
                  stop = var4.next(var1.method_23317(), var1.method_23321(), scanRadius());
                  if (stop == null) {
                     if (!lastLook) {
                        finishAt = ticks;
                        finishRead = eyes.completed();
                     }

                     lastLook = true;
                     if (closer(var0, var1, var2, dh.p.SEARCH)) {
                        return;
                     }

                     if (var2.height.is("Both") && !secondLayer) {
                        secondLayer = true;
                        plan = sweep(var4.rects, Math.floorDiv(depth(var2), 16));
                        if (plan.done() < 1.0) {
                           go(dh.p.DOWN, "");
                           return;
                        }
                     }

                     if (var2.susOnly() && spot != null) {
                        targets.retire(spot.rects.getFirst());
                     }

                     boolean var5 = eyes.completed() - finishRead < 2 || eyes.hidden() && ticks - groundAt < 260;
                     if (!var5 || ticks - finishAt >= 260 || var2.susOnly() && nextPatch(var1, var2) != null) {
                        placeDone(var0, var1, var2, "nothing there");
                        return;
                     }

                     detail = "waiting for the last chests";
                     var3.survey(var1, 12.0);
                     return;
                  }

                  var3.to(var1, kit, stop[0], depth, stop[1], 1, Math.min(depth, var1.method_31478()) - 1, Math.max(depth, var1.method_31478()) + 12, 18);
               }

               var3.tick(var0, var1, kit);
               if (var3.state() == dz.m.THERE) {
                  var3.coast(var1);
               }
            }
         }
      }
   }

   private static boolean closer(class_310 var0, class_746 var1, dd var2, dh.p var3) {
      eyes.spawners.patience(var3 == dh.p.CAVES ? 9 : (lastLook ? 0 : 60));
      boolean var4 = B0.m65(var0);

      for (z.l var6 : eyes.sites()) {
         if (candidate(var2, var6) && !gone(var6) && !dm.known(var6, var4)) {
            double var7 = Math.hypot(var6.x() - var1.method_23317(), var6.z() - var1.method_23321());
            if (!(var7 > (!var6.certain() && !(var6.score() >= 16.0) ? 70 : 140))) {
               site = var6;
               aimed = new dh.n(var6, 28.0);
               siteSeen = ticks;
               inspectFrom = var3;
               if (digger != null && var3 != dh.p.CAVES) {
                  digger.stop();
                  digger.coast(var1);
               }

               d0.say(
                  "Auto Base Finder: something at {} {} {} (score {}): {}",
                  Math.round(var6.x()),
                  Math.round(var6.y()),
                  Math.round(var6.z()),
                  String.format(Locale.ROOT, "%.1f", var6.score()),
                  var6.words()
               );
               go(dh.p.INSPECT, var6.shown());
               return true;
            }
         }
      }

      return false;
   }

   private static boolean inScope(dd var0, z.l var1) {
      return !var0.susOnly()
         || targets.accepts(var1.x(), var1.y(), var1.z()) && (edge == null || !edge.shut(class_3532.method_15357(var1.x()), class_3532.method_15357(var1.z())));
   }

   private static boolean candidate(dd var0, z.l var1) {
      return inScope(var0, var1) && (counts(var0, var1) || (var0.spawners.get() || var0.counts.is("Any trace")) && touchable(var1));
   }

   private static boolean fresh(z.l var0) {
      for (d5.m var2 : eyes.spawners.of(var0, d5.r.OWN)) {
         if (passed.get(var2.key()) != d5.r.OWN) {
            return true;
         }
      }

      return var0.doubt() > 0
         && eyes.spawners
            .of(var0, d5.r.DOUBT)
            .stream()
            .anyMatch(var0x -> !passed.containsKey(var0x.key()) && (edge == null || !edge.shut(var0x.x(), var0x.z())));
   }

   private static boolean gone(z.l var0) {
      if (fresh(var0)) {
         return false;
      } else {
         for (dh.n var2 : dismissed) {
            if (var2.qualified || !counts(module(), var0)) {
               double var3 = Math.hypot(var2.x - var0.x(), var2.z - var0.z());
               if ((var3 < 28.0 || var0.around(var2.x, var2.y, var2.z) || var3 < var2.radius && var0.score() < 16.0 && var0.goods() < 4)
                  && (module().susOnly() || !var0.grew(var2.score, var2.goods))) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private static boolean counts(dd var0, z.l var1) {
      return var0.counts.is("Any trace")
         ? var1.trace()
         : var1.qualifies(var0.minStorage.intValue(), var0.counts.is("Only big ones"), var0.farms.get(), var0.spawners.get());
   }

   private static void dismiss(z.l var0) {
      int[] var1 = var0.box();
      double var2 = var0.score() < 16.0 ? 28.0 : class_3532.method_15350(Math.max(var1[3] - var1[0], var1[5] - var1[2]) * 0.5 + 24.0, 40.0, 80.0);
      dismissed.add(new dh.n(var0, var2));
      if (aimed != null) {
         dismissed.add(aimed);
         aimed = null;
      }

      for (d5.r var5 : List.of(d5.r.DOUBT, d5.r.OWN)) {
         eyes.spawners.of(var0, var5).forEach(var1x -> passed.put(var1x.key(), var5));
      }
   }

   private static void inspect(class_310 var0, class_746 var1, dd var2, dz var3, d3 var4) {
      z.l var5 = site;
      if (var5 == null) {
         go(inspectFrom, "");
      } else {
         z.l var6 = null;

         for (z.l var8 : eyes.sites()) {
            if (inScope(var2, var8)) {
               if (var8.around(var5.x(), var5.y(), var5.z())) {
                  var6 = var8;
                  break;
               }

               if (var6 == null && Math.hypot(var8.x() - var5.x(), var8.z() - var5.z()) < 30.0 && Math.abs(var8.y() - var5.y()) < 24.0) {
                  var6 = var8;
               }
            }
         }

         if (var6 != null) {
            if (!candidate(var2, var6) || dm.known(var6, B0.m65(var0))) {
               d0.say("Auto Base Finder: no longer a new qualifying site");
               dismiss(var5);
               backFrom(var0, var1, var2, var3, var4);
               return;
            }

            var5 = var6;
            site = var6;
            siteSeen = ticks;
         }

         if (ticks - siteSeen > 50) {
            d0.say("Auto Base Finder: nothing of anybody there after all");
            dismiss(var5);
            backFrom(var0, var1, var2, var3, var4);
         } else {
            detail = var5.shown();
            double var11 = Math.sqrt(var1.method_5649(var5.x(), var5.y(), var5.z()));
            boolean var9 = var11 < 15.0;
            if (var4.working()) {
               if (!var4.landing()) {
                  var4.landNear(var1, var5.x(), var5.y(), var5.z());
               }

               var4.tick(var0, var1, kit);
               if (phaseTicks > 1200) {
                  var4.stop();
               }
            } else if (var3.state() != dz.m.IDLE || var1.method_5799() || var1.method_24828() || phaseTicks >= 200) {
               if (!var9) {
                  if (var3.state() == dz.m.IDLE) {
                     int var10 = class_3532.method_15340(
                        class_3532.method_15357(var5.y()),
                        (level == null ? -64 : level.method_31607()) + 5,
                        Math.max(var1.method_31478(), var5.y() > 0.0 ? class_3532.method_15384(var5.y()) : 20)
                     );
                     var3.to(
                        var1,
                        kit,
                        class_3532.method_15357(var5.x()),
                        var10,
                        class_3532.method_15357(var5.z()),
                        11,
                        Math.min(var10, var1.method_31478()) - 2,
                        Math.max(var10, var1.method_31478()) + 10,
                        16
                     );
                  }

                  var3.tick(var0, var1, kit);
                  var9 = var3.state() == dz.m.THERE || var3.state() == dz.m.STUCK || phaseTicks > 2400;
               }

               if (var9) {
                  var3.stop();
                  if (var6 != null && candidate(var2, var6)) {
                     peek.begin(var0, var1, var5, eyes.spawners, edge, var2.susOnly() ? targets.snapshot() : null);
                     go(dh.p.CHECK, var5.shown());
                  } else {
                     dismiss(var5);
                     backFrom(var0, var1, var2, var3, var4);
                  }
               }
            }
         }
      }
   }

   private static void check(class_310 var0, class_746 var1, dd var2, dz var3, d3 var4) {
      z.l var5 = site;
      if (var5 == null) {
         go(inspectFrom, "");
      } else if (peek.working()) {
         detail = peek.touching() ? "Is that spawner real?" : var5.shown();

         for (z.l var12 : eyes.sites()) {
            if (inScope(var2, var12) && var12.around(var5.x(), var5.y(), var5.z())) {
               site = var12;
               peek.now(var12);
               break;
            }
         }

         peek.tick(var0, var1, kit, var3);
      } else {
         boolean var6 = var2.farms.get() && !var2.counts.is("Any trace") && var5.storage() == 0 && var5.farmSize() > 0;
         dy.x var7 = counts(var2, var5) ? peek.finish(var0, var5, var6) : dy.x.UNSURE;
         if (var7 == dy.x.WHOLE) {
            found(var0, var1, var2, var5);
         } else if (var7 != dy.x.RAIDED) {
            d0.say("Auto Base Finder: incomplete evidence, skipping {}", var5.words());
            dismiss(var5);
            backFrom(var0, var1, var2, var3, var4);
         } else {
            int var8 = class_3532.method_15357(var5.x());
            int var9 = class_3532.method_15357(var5.y());
            int var10 = class_3532.method_15357(var5.z());
            d0.say("Auto Base Finder: raided before, {} {} {}: {}", var8, var9, var10, var5.words());
            if (var5.goods() + var5.machines() > 0) {
               dm.add(new dm.m(System.currentTimeMillis(), var8, var9, var10, var5.score(), var5.words(), "", B0.m65(var0), true, var5.goods()));
            }

            dismiss(var5);
            backFrom(var0, var1, var2, var3, var4);
         }
      }
   }

   private static void backFrom(class_310 var0, class_746 var1, dd var2, dz var3, d3 var4) {
      site = null;
      stop = null;
      var3.stop();
      if (spot != null && spot.title.equals("Spawner")) {
         placeDone(var0, var1, var2, "no base at the spawner");
      } else {
         if (inspectFrom == dh.p.CAVES && !var4.working()) {
            cave = null;
            entrance = null;
         }

         go(inspectFrom, "");
      }
   }

   private static void found(class_310 var0, class_746 var1, dd var2, z.l var3) {
      note(var0, var2, var3);
      dismiss(var3);
      if (var2.photo.get()) {
         c.begin(var0, var3.x(), var3.y(), var3.z());
         go(dh.p.PHOTO, var3.shown());
      } else {
         settle(var0, var1, var2);
      }
   }

   private static void note(class_310 var0, dd var1, z.l var2) {
      bases++;
      int var3 = class_3532.method_15357(var2.x());
      int var4 = class_3532.method_15357(var2.y());
      int var5 = class_3532.method_15357(var2.z());
      d5.m var6 = eyes.spawners
         .of(var2, d5.r.OWN)
         .stream()
         .filter(var1x -> !var1.susOnly() || targets.accepts(var1x.x(), var1x.y(), var1x.z()))
         .min(Comparator.comparingDouble(var1x -> var1x.away(new class_243(var2.x(), var2.y(), var2.z()))))
         .orElse(null);
      if (var6 != null) {
         var3 = var6.x();
         var4 = var6.y();
         var5 = var6.z();
      }

      boolean var7 = B0.m65(var0);
      dev.uwuclient.o4.o.p var8 = var7 && var0.field_1687 != null && var0.field_1687.method_27983() == class_1937.field_25179
         ? dev.uwuclient.o4.o.at(var3, var5)
         : null;
      dm.m var9 = new dm.m(
         System.currentTimeMillis(), var3, var4, var5, var2.score(), var2.words(), var8 == null ? "" : var8.label(), var7, false, var2.goods()
      );
      dm.add(var9);
      last = var9;
      find = new f(var9, bases);
      d0.say("Auto Base Finder: base {} at {} {} {}: {} (score {})", bases, var3, var4, var5, var2.words(), String.format(Locale.ROOT, "%.1f", var2.score()));
      dev.uwuclient.o.d.push(
         "Base found", var1.where.get() ? String.format(Locale.ROOT, "%d %d %d · %s", var3, var4, var5, var2.shown()) : var2.shown(), "house", true, 12.0F
      );
      if (var1.sound.get()) {
         B0.m37(dev.uwuclient.or.h.TARGET_LOCK);
      }

      call(var0);
   }

   private static void photo(class_310 var0, class_746 var1, dd var2) {
      B2.m13(false, false, false, false, var1.method_5799(), false);
      c.tick();
      if (!c.busy()) {
         if (find != null) {
            find.keep(c.pictures());
         }

         c.stop();
         settle(var0, var1, var2);
      }
   }

   private static void settle(class_310 var0, class_746 var1, dd var2) {
      if (phase != dh.p.HOME && find != null && var2.found.is("Set home, go on")) {
         homes.begin(var0, var1, w.name(var0));
         go(dh.p.HOME, detail);
      } else if (var2.found.is("Stop there")) {
         String var3 = site == null ? detail : site.shown();
         letGo(var0);
         go(dh.p.FOUND, var3);
      } else {
         if (var2.susOnly() && plan != null && digger != null && flyer != null) {
            backFrom(var0, var1, var2, digger, flyer);
         } else {
            placeDone(var0, var1, var2, "a base");
         }
      }
   }

   private static void home(class_310 var0, class_746 var1, dd var2) {
      B2.m13(false, false, false, false, false, false);
      homes.tick(var0, var1);
      if (!homes.working()) {
         f var3 = find;
         if (departAfterHome && var3 == null) {
            String var4 = switch (homes.home()) {
               case SET -> homes.id() == null ? "Home set" : "Home " + homes.id() + " set";
               case REFUSED -> "Home refused";
               default -> "Home unconfirmed";
            };
            dev.uwuclient.o.d.push(var2.name(), var4 + " · RTP", "house", homes.home() == f.o.SET, 6.0F);
         }

         if (var3 != null) {
            var3.home = homes.home();
            var3.place = homes.id();
            if (var3.place != null && dc.ready(var2)) {
               du.keep(var0, var3.id, var3.place);
            }

            String var5 = var3.homeWord();
            if (var5 != null) {
               dev.uwuclient.o.d.push(
                  "Base found", (var2.where.get() ? var3.base.x() + " " + var3.base.y() + " " + var3.base.z() + " · " : "") + var5, "house", true, 8.0F
               );
            }
         }

         if (departAfterHome) {
            leave(var0);
         } else {
            settle(var0, var1, var2);
         }
      }
   }

   private static void startCaves() {
      spot = null;
      plan = null;
      stop = null;
      cave = null;
      overLand = false;
      entrance = null;
      cavesEnded = 0;
      searchStart = ticks;
      go(dh.p.CAVES, "");
   }

   private static void caves(class_310 var0, class_746 var1, dd var2, dz var3, d3 var4, dw var5, dev.uwuclient.qe.b var6) {
      if (seed() == null) {
         pause(var0, "The caves need this world's seed (Cave Analyzer)", true);
      } else {
         boolean var7 = ticks - searchStart > var2.minutes.get() * 1200.0;
         if (var4.working()) {
            var4.tick(var0, var1, kit);
            detail = Math.round(var1.method_18798().method_1033() * 20.0) + " b/s, " + Math.round(eyes.ground()) + " chunks";
            if (phaseTicks % 10 != 0 || var4.landing() || !closer(var0, var1, var2, dh.p.CAVES)) {
               boolean var15 = kit.elytraUses < 40;
               if ((var7 || var15 || kit.rockets <= 3) && !var4.landing()) {
                  var4.landNear(var1, var1.method_23317(), var1.method_23318() - 8.0, var1.method_23321());
               }
            }
         } else if (overLand) {
            overLand(var0, var1, var2, var5);
         } else {
            if (var4.state() == d3.a.DOWN || var4.state() == d3.a.ENDED) {
               d0.say("Auto Base Finder: the flight ended ({}) after {} fireworks: {}", var4.why(), var4.used, eyes.describe());
               boolean var8 = var7 || !kit.flies() || kit.rockets < 8 || ++cavesEnded > 3;
               var4.stop();
               cave = null;
               entrance = null;
               if (var8) {
                  placeDone(var0, var1, var2, var7 ? "time is up" : "flown out");
                  return;
               }
            }

            if (phaseTicks % 15 != 0 || !closer(var0, var1, var2, dh.p.CAVES)) {
               if (!kit.change() || !var1.method_24828() || !o.wear(var0, var1, kit.spareElytra, kit.hotbarRoom(var1))) {
                  if (cave == null) {
                     if (!var1.method_24828() && !var1.method_5799()) {
                        return;
                     }

                     boolean var13 = var1.method_23318() > 40.0;
                     dev.uwuclient.ol.g var9 = seed();
                     int var10 = var9 == null ? 1 : var9.want(var1.method_31477() >> 4, var1.method_31479() >> 4, var13 ? 13 : 8);
                     if (var10 > 20 && phaseTicks < 500) {
                        detail = "working out the caves";
                        var3.survey(var1, 6.0);
                        return;
                     }

                     boolean var11 = var13 && var2.elytra.get() && kit.gliding && kit.rockets > 13;
                     if (entrance == null) {
                        prepareHot(var0, var1, var2);
                        entrance = d3.entrance(
                           var6, var1.method_23317(), var1.method_23318(), var1.method_23321(), eyes, dh::worth, var11, cavesEnded > 0 ? 3.0 : 2.4
                        );
                        return;
                     }

                     if (!entrance.isDone()) {
                        detail = "looking for a big cave";
                        var3.survey(var1, 4.0);
                        return;
                     }

                     s.i var12 = entrance.join();
                     entrance = null;
                     if (var12 == null) {
                        placeDone(var0, var1, var2, cavesEnded > 0 ? "no more caves worth it here" : "no caves here");
                        return;
                     }

                     d0.say(
                        "Auto Base Finder: a cave at {} {} {}, some {} chunks to see, {} s away",
                        Math.round(var12.x()),
                        Math.round(var12.y()),
                        Math.round(var12.z()),
                        Math.round(var12.fresh() / 16.0),
                        Math.round(var12.seconds())
                     );
                     cave = var12;
                     wetDoor = false;
                     var3.stop();
                     if (var11 && Math.hypot(var12.x() - var1.method_23317(), var12.z() - var1.method_23321()) > 56.0) {
                        overLand = true;
                        overLandAt = ticks;
                        var5.to(var0, var1, kit, var2, var12.x(), var12.z(), 20.0);
                        return;
                     }
                  }

                  double var14 = Math.sqrt(var1.method_5649(cave.x(), cave.y(), cave.z()));
                  boolean var16 = var3.state() == dz.m.THERE;
                  if (var1.method_5799() ? !var16 || !wetDoor : (!(var14 < 3.5) || !var1.method_24828()) && !var16) {
                     if (var16) {
                        wetDoor = true;
                        var3.stop();
                     }

                     if (var3.state() == dz.m.IDLE) {
                        int var17 = class_3532.method_15357(cave.y()) - 1;
                        var3.to(
                           var1,
                           kit,
                           class_3532.method_15357(cave.x()),
                           var17,
                           class_3532.method_15357(cave.z()),
                           wetDoor ? 1 : 2,
                           Math.min(var17, var1.method_31478()) - 3,
                           Math.max(var17, var1.method_31478()) + 8,
                           20
                        );
                     }

                     var3.tick(var0, var1, kit);
                     detail = "into the caves, " + Math.round(var14) + " m";
                     if (!closed(var0, var1, var2, var3)) {
                        if (var3.state() == dz.m.STUCK) {
                           var3.stop();
                           cave = null;
                           if (++cavesEnded > 3) {
                              placeDone(var0, var1, var2, "no way into the caves");
                           }
                        }
                     }
                  } else {
                     var3.stop();
                     wetDoor = false;
                     prepareHot(var0, var1, var2);
                     var4.begin(var1, dh::worth, var2.pace.get());
                  }
               }
            }
         }
      }
   }

   private static void overLand(class_310 var0, class_746 var1, dd var2, dw var3) {
      var3.tick(var0, var1, kit, var2);
      detail = "to a big cave, " + Math.round(var3.left(var1)) + " m";
      if (var3.state() == dw.d.FAILED && var3.why().equals("You took over")) {
         overLand = false;
         yours(var0, var2);
      } else if (ticks - overLandAt > 6000) {
         d0.say("Auto Base Finder: the way to the cave took too long");
         var3.stop(var0);
         overLand = false;
         cave = null;
         entrance = null;
      } else if (!var3.working()) {
         var3.stop(var0);
         overLand = false;
         if (Math.hypot(cave == null ? 0.0 : cave.x() - var1.method_23317(), cave == null ? 0.0 : cave.z() - var1.method_23321()) > 60.0) {
            cave = null;
            entrance = null;
         }
      }
   }

   private static double worth(int var0, int var1, int var2) {
      return hot.contains(z.key(var0, 0, var2)) ? 4.0 : 1.0;
   }

   private static void prepareHot(class_310 var0, class_746 var1, dd var2) {
      HashSet var3 = new HashSet();

      for (dh.b var5 : flags(var0, var1, var2)) {
         for (d7.o var7 : var5.rects) {
            for (int var8 = Math.floorDiv(var7.minX(), 8); var8 <= Math.floorDiv(var7.maxX(), 8); var8++) {
               for (int var9 = Math.floorDiv(var7.minZ(), 8); var9 <= Math.floorDiv(var7.maxZ(), 8); var9++) {
                  var3.add(z.key(var8, 0, var9));
               }
            }
         }
      }

      for (dev.uwuclient.ol.g.m var12 : dev.uwuclient.ol.g.dug()) {
         for (int var13 = 0; var13 < var12.x().length; var13++) {
            if (!own(var12.x()[var13], var12.y()[var13], var12.z()[var13]) && !city(var12)) {
               int var14 = Math.floorDiv(class_3532.method_15357(var12.x()[var13]), 8);
               int var15 = Math.floorDiv(class_3532.method_15357(var12.z()[var13]), 8);

               for (int var16 = -2; var16 <= 2; var16++) {
                  for (int var10 = -2; var10 <= 2; var10++) {
                     var3.add(z.key(var14 + var16, 0, var15 + var10));
                  }
               }
            }
         }
      }

      hot = var3;
   }

   public static void render() {
      if (running() && qf.allows("auto_base_finder")) {
         dj.render(class_310.method_1551(), module());
      }
   }

   static String describe(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 == null) {
         return "no player";
      } else {
         double var2 = worstMs;
         worstMs = 0.0;
         return String.format(
            Locale.ROOT,
            "%s (%s) for %d ticks at %.1f %.1f %.1f "
               + (var1.method_24828() ? "ground" : (var1.method_5799() ? "water" : "air"))
               + " hp %.0f | %.2f ms, worst %.1f | kit: tool %d drill %s left %.2f rockets %d totems %d/%s elytra %s %.2f trident %d food %d free %d | digger %s | travel %s | flyer %s | rtp %s %s jumps %d | shop %s %s spent %s | guard %s eating %s | eyes %s",
            phase,
            detail,
            phaseTicks,
            var1.method_23317(),
            var1.method_23318(),
            var1.method_23321(),
            var1.method_6032(),
            tickMs,
            var2,
            kit.tool,
            kit.drill,
            kit.toolLeft,
            kit.rockets,
            kit.totems,
            kit.totemReady,
            kit.gliding,
            kit.elytraLeft,
            kit.riptide,
            kit.food,
            kit.free,
            digger == null ? "-" : digger.describe(),
            travel == null ? "-" : travel.describe(var1),
            flyer == null ? "-" : flyer.describe(var1),
            rtp.state(),
            rtp.why(),
            rtp.jumps,
            shop.state(),
            shop.why(),
            ds.money(shop.spent),
            guard.alarms(),
            guard.eating(),
            eyes.describe()
         );
      }
   }

   static void dev(class_310 var0, String var1) {
      switch (var1) {
         case "toggle":
            toggle(var0);
            break;
         case "leave":
            leave(var0);
            break;
         case "caves":
            startCaves();
      }
   }

   static void dev(class_310 var0, double var1, double var3, int var5) {
      if (var0.field_1724 != null) {
         take(var0, var0.field_1724, around("Dev", var1, var3, var5, 1.0));
      }
   }

   record b(String title, List<d7.o> rects, double x, double z, double worth) {
   }

   private record n(double x, double y, double z, double score, int goods, double radius, boolean qualified) {
      n(z.l var1, double var2) {
         this(var1.x(), var1.y(), var1.z(), var1.score(), var1.goods(), var2, dh.counts(dh.module(), var1));
      }
   }

   static enum p {
      OFF("Off", "circle-pause"),
      READY("Getting ready", "package-check"),
      SHOP("Buying", "shopping-cart"),
      RTP("On to a new place", "shuffle"),
      LOOK("Looking round", "radar"),
      SCOUT("Flying on to look", "plane"),
      TRAVEL("On the way", "route"),
      DOWN("Digging down", "pickaxe"),
      SEARCH("Searching", "scan-search"),
      CAVES("Flying the caves", "mountain"),
      INSPECT("Looking closer", "scan-eye"),
      CHECK("Checking the base", "package-open"),
      PHOTO("Taking a photo", "camera"),
      HOME("Setting a home", "house-plus"),
      FOUND("Base found", "house"),
      PAUSED("Paused", "circle-pause");

      final String label;
      final String icon;

      private p(String var3, String var4) {
         this.label = var3;
         this.icon = var4;
      }
   }
}