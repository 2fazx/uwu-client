package dev.uwuclient.n;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import io.netty.channel.ChannelHandlerContext;
import it.unimi.dsi.fastutil.ints.Int2DoubleOpenHashMap;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_12392;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_156;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1811;
import net.minecraft.class_1835;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class b {
   private static final int FIGHT_TICKS = 60;
   private static final int FOCUS_TICKS = 100;
   private static final double BACKING_OFF = 0.05;
   private static final double HOLD_LEAD = 0.6;
   private static final double SERVER_ALLOWANCE = 3.0;
   private static final double SERVER_MARGIN = 0.15;
   private static final long LATENCY_MEMORY_MS = 300000L;
   private static final double MS_PER_TICK = 50.0;
   private static final double GHOST_MARGIN = 2.0;
   private static boolean initialised;
   private static long tick;
   private static long lastFightTick = -4611686018427387904L;
   private static int lastTargetId = -1;
   private static long lastTargetTick = -4611686018427387904L;
   private static Int2DoubleOpenHashMap distances = new Int2DoubleOpenHashMap();
   private static Int2DoubleOpenHashMap previousDistances = new Int2DoubleOpenHashMap();
   private static class_746 player;
   private static double reach = 3.0;
   private static double limit = 5.85;
   private static int lowestLatency = Integer.MAX_VALUE;
   private static long lowestLatencyAt;
   private static boolean trace;
   private static boolean wasFighting;

   private b() {
   }

   static void init() {
      if (!initialised) {
         initialised = true;
         ClientTickEvents.START_CLIENT_TICK.register(b::tick);
         ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> var1.execute(b::resetConnection));
      }
   }

   public static boolean onReceive(class_2535 var0, ChannelHandlerContext var1, class_2596<?> var2) {
      return e.onReceive(var0, var1, var2);
   }

   public static void onClosed(class_2535 var0) {
      e.onClosed(var0);
   }

   public static void onAttack(class_1297 var0) {
      if (trace && player != null) {
         class_243 var1 = p.position(var0);
         class_243 var2 = player.method_33571();
         class_238 var3 = var0.method_5829();
         qo.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "Backtrack trace: attack on #%d shown %.2f real %s holding %s held %d",
                  var0.method_5628(),
                  Math.sqrt(var3.method_49271(var2)),
                  var1 == null ? "-" : String.format(Locale.ROOT, "%.2f", Math.sqrt(var3.method_997(var1.method_1020(var0.method_73189())).method_49271(var2))),
                  e.holding(),
                  e.size()
               )
            );
      }

      lastFightTick = tick;
      if (var0 instanceof class_1309) {
         lastTargetId = var0.method_5628();
         lastTargetTick = tick;
      }
   }

   static void disabled() {
      e.setHolding(false, 0);
      p.clear();
      distances.clear();
      previousDistances.clear();
      t.clear();
   }

   private static void resetConnection() {
      p.clear();
      distances.clear();
      previousDistances.clear();
      lowestLatency = Integer.MAX_VALUE;
      lastFightTick = -4611686018427387904L;
      lastTargetId = -1;
      t.clear();
   }

   private static void tick(class_310 var0) {
      tick++;
      class_746 var1 = var0.field_1724;
      class_638 var2 = var0.field_1687;
      player = var1;
      if (var1 != null && var1.field_6235 > 0) {
         lastFightTick = tick;
      }

      m var3 = y.BACKTRACK;
      if (!var3.enabled()) {
         t.tick(var2, false);
      } else {
         int var4 = latency(var0);
         boolean var5 = false;
         if (var1 != null && var2 != null) {
            window(var1, var3);
            var5 = canHold(var0, var1) && (!var3.fightsOnly.enabled() || tick - lastFightTick <= 60L) && anyTargetInRange(var1, var2);
         }

         if (trace && var5 != wasFighting) {
            qo.LOGGER
               .info(
                  "Backtrack trace: fighting {} (can hold {}, fight ticks {}, in range {})",
                  new Object[]{var5, var1 != null && canHold(var0, var1), tick - lastFightTick, var1 != null && var2 != null && anyTargetInRange(var1, var2)}
               );
         }

         wasFighting = var5;
         e.setHolding(var5, var3.delay.intValue());
         p.update(var2, e.held());
         if (var5 && var3.smart.enabled() && e.hasHeld() && !holdingHelps(var1, var2, var4)) {
            e.flush();
         }

         Int2DoubleOpenHashMap var6 = previousDistances;
         previousDistances = distances;
         distances = var6;
         distances.clear();
         t.tick(var2, e.holding() && e.hasHeld());
      }
   }

   private static boolean canHold(class_310 var0, class_746 var1) {
      return B2.m1(var0)
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6113()
         && !var1.method_5765()
         && !var1.method_6128()
         && !rangedWeapon(var1);
   }

   private static boolean rangedWeapon(class_746 var0) {
      if (var0.method_6047().method_7909() instanceof class_1811) {
         return true;
      } else if (!var0.method_6115()) {
         return false;
      } else {
         class_1792 var1 = var0.method_6030().method_7909();
         return var1 instanceof class_1811 || var1 instanceof class_1835;
      }
   }

   private static void window(class_746 var0, m var1) {
      class_1799 var2 = var0.method_6047();
      class_12392 var3 = (class_12392)var2.method_58694(class_9334.field_64680);
      double var4 = var3 != null ? var3.method_76739(var0) : var0.method_55755();
      reach = y.SILENT_AURA.enabled() ? Math.min(var4, y.SILENT_AURA.range.get()) : var4;
      if (var3 == null) {
         var3 = class_12392.method_76734(var0);
      }

      double var6 = var3.method_76739(var0) + var3.comp_5262() + 3.0 - 0.15;
      limit = Math.min(var6, reach + var1.extraReach.get());
   }

   private static int latency(class_310 var0) {
      class_746 var1 = var0.field_1724;
      class_634 var2 = var0.method_1562();
      class_640 var3 = var1 != null && var2 != null ? var2.method_2871(var1.method_5667()) : null;
      int var4 = var3 != null ? var3.method_2959() : 0;
      long var5 = class_156.method_658();
      if (var4 > 0 && (var4 <= lowestLatency || var5 - lowestLatencyAt > 300000L)) {
         lowestLatency = var4;
         lowestLatencyAt = var5;
      }

      return lowestLatency == Integer.MAX_VALUE ? 0 : lowestLatency;
   }

   private static boolean anyTargetInRange(class_746 var0, class_638 var1) {
      class_243 var2 = var0.method_33571();
      double var3 = limit + 1.0;

      for (class_1297 var6 : var1.method_8333(var0, var0.method_5829().method_1014(var3 + 1.0), var0x -> var0x instanceof class_1309)) {
         if (wanted((class_1309)var6) && var6.method_5829().method_49271(var2) <= var3 * var3) {
            return true;
         }
      }

      return false;
   }

   private static boolean holdingHelps(class_746 var0, class_638 var1, int var2) {
      class_1309 var3 = focus(var1);
      if (var3 != null && wanted(var3)) {
         return helps(var0, var3, var2);
      } else {
         double var4 = limit + 1.0;
         boolean var6 = false;

         for (class_1297 var8 : var1.method_8333(var0, var0.method_5829().method_1014(var4 + 1.0), var0x -> var0x instanceof class_1309)) {
            if (wanted((class_1309)var8) && helps(var0, (class_1309)var8, var2)) {
               var6 = true;
            }
         }

         return var6;
      }
   }

   private static boolean helps(class_746 var0, class_1309 var1, int var2) {
      class_243 var3 = p.position(var1);
      if (var3 == null) {
         return false;
      } else {
         class_243 var4 = var0.method_33571();
         class_238 var5 = var1.method_5829();
         double var6 = Math.sqrt(var5.method_49271(var4));
         double var8 = Math.sqrt(var5.method_997(var3.method_1020(var1.method_73189())).method_49271(var4));
         double var10 = previousDistances.get(var1.method_5628());
         distances.put(var1.method_5628(), var8);
         if (!(var8 <= var6 + 0.05) && !(var8 <= reach - 0.6)) {
            double var12 = Double.isNaN(var10) ? 0.0 : Math.max(0.0, var8 - var10);
            return var8 + var12 * (var2 / 50.0 + 2.0) <= limit;
         } else {
            return false;
         }
      }
   }

   private static class_1309 focus(class_638 var0) {
      class_1309 var1 = B0.m68();
      if (var1 != null && var1.method_5805() && !var1.method_31481()) {
         return var1;
      } else {
         return lastTargetId >= 0 && tick - lastTargetTick <= 100L && var0.method_8469(lastTargetId) instanceof class_1309 var2 && var2.method_5805()
            ? var2
            : null;
      }
   }

   static boolean wanted(class_1309 var0) {
      class_746 var1 = player;
      m var2 = y.BACKTRACK;
      return var1 != null && B2.m8(var1, var0, var2.players.enabled(), var2.mobs.enabled()) && !B2.m9(var1, var0, var2.friends.enabled());
   }

   static boolean wantsGhost(class_1309 var0) {
      class_746 var1 = player;
      double var2 = limit + 2.0;
      return var1 != null && var0.method_5858(var1) <= var2 * var2 && wanted(var0);
   }

   static String summary() {
      class_310 var0 = class_310.method_1551();
      class_1309 var1 = var0.field_1687 != null ? focus(var0.field_1687) : null;
      return "holding="
         + e.holding()
         + " held="
         + e.size()
         + " oldest="
         + e.oldestMillis()
         + "ms"
         + String.format(Locale.ROOT, " reach=%.2f limit=%.2f", reach, limit)
         + " latency="
         + (lowestLatency == Integer.MAX_VALUE ? "?" : lowestLatency + "ms")
         + " focus="
         + (var1 == null ? "none" : var1.method_5477().getString() + "#" + var1.method_5628())
         + " fightTicks="
         + Math.min(tick - lastFightTick, 9999L)
         + " "
         + e.describe()
         + distances(var0)
         + " ghosts:"
         + t.describe();
   }

   private static String distances(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 != null && var0.field_1687 != null) {
         StringBuilder var2 = new StringBuilder();
         class_243 var3 = var1.method_33571();

         for (class_1297 var5 : var0.field_1687.method_8333(var1, var1.method_5829().method_1014(10.0), var0x -> var0x instanceof class_1309)) {
            class_243 var6 = p.position(var5);
            class_238 var7 = var5.method_5829();
            var2.append(
               String.format(
                  Locale.ROOT,
                  " #%d shown %.2f real %s",
                  var5.method_5628(),
                  Math.sqrt(var7.method_49271(var3)),
                  var6 == null ? "-" : String.format(Locale.ROOT, "%.2f", Math.sqrt(var7.method_997(var6.method_1020(var5.method_73189())).method_49271(var3)))
               )
            );
         }

         return var2.toString();
      } else {
         return "";
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "log":
            qo.LOGGER.info("Backtrack: {}", summary());
            break;
         case "fight":
            lastFightTick = tick;
            break;
         case "trace":
            trace = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "focus":
            lastTargetId = var1.length > 1 ? Integer.parseInt(var1[1]) : -1;
            lastTargetTick = tick;
            lastFightTick = tick;
            break;
         case "glide":
         case "stop":
         case "hits":
            s.run(var0);
            break;
         default:
            t.dev(var0);
      }
   }

   static {
      distances.defaultReturnValue(Double.NaN);
      previousDistances.defaultReturnValue(Double.NaN);
   }
}
