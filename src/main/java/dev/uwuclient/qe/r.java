package dev.uwuclient.qe;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.uwuclient.qo;
import it.unimi.dsi.fastutil.shorts.ShortIterator;
import it.unimi.dsi.fastutil.shorts.ShortOpenHashSet;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.LockSupport;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.After;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents.Before;
import net.minecraft.class_1132;
import net.minecraft.class_11897;
import net.minecraft.class_1277;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_2168;
import net.minecraft.class_2170;
import net.minecraft.class_2172;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2343;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2636;
import net.minecraft.class_2637;
import net.minecraft.class_2672;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3532;
import net.minecraft.class_3917;
import net.minecraft.class_4076;
import net.minecraft.class_433;
import net.minecraft.class_745;
import net.minecraft.class_747;
import net.minecraft.class_7923;
import net.minecraft.class_7924;
import net.minecraft.class_9290;
import net.minecraft.class_9334;
import net.minecraft.class_2902.class_2903;
import net.minecraft.server.MinecraftServer;

public final class r {
   private static boolean drillHook;
   private static boolean closedHook;
   private static boolean closed;
   private static int drillLate = 5;
   private static boolean drillFlat;
   private static int hacks;
   private static final List<r.y> SLICES = new ArrayList<>();
   private static String layout = "list";
   private static final Random RANDOM = new Random(7L);
   private static volatile long watching;
   private static volatile Thread watched;
   private static final Map<String, Integer> SEEN = new ConcurrentHashMap<>();
   private static long rtpAt;
   static boolean numbered;
   private static final TreeMap<String, class_243> HOMES = new TreeMap<>(
      Comparator.<String>comparingInt(var0 -> var0.matches("\\d+") ? Integer.parseInt(var0) : 1000).thenComparing(var0 -> (String)var0)
   );
   private static int homeMost = 3;
   private static boolean homesComplete = true;
   private static boolean homesMenu = true;
   private static boolean homesQuiet;
   private static int rtpRange = 1200;
   private static int rtpWait = 15;
   private static double money = 5.0E7;
   private static final Map<class_2338, String> GHOSTS = new HashMap<>();
   private static boolean ghostHook;
   private static int refuse;
   private static int refusals;
   private static int broke;
   private static boolean refuseHook;
   private static final Map<class_2338, Integer> REFUSED = new HashMap<>();
   private static int lagUntil;
   private static int lagPuts;
   private static boolean lagHook;
   private static boolean lagBlocks;
   private static class_243 lagAt;
   private static final Map<Long, r.d> SHOWN = new HashMap<>();
   private static int groundRadius;
   private static int groundLate;
   private static int serverTicks;
   private static boolean groundMute;
   private static boolean groundHook;
   private static final List<r.u> OFFERS = List.of(
      new r.u(class_1802.field_8288, 1, 31500.0),
      new r.u(class_1802.field_8288, 1, 24200.0),
      new r.u(class_1802.field_8639, 64, 40800.0),
      new r.u(class_1802.field_8639, 64, 1800000.0),
      new r.u(class_1802.field_8639, 64, 12900.0),
      new r.u(class_1802.field_8176, 64, 29000.0),
      new r.u(class_1802.field_8634, 16, 2100.0),
      new r.u(class_1802.field_8281, 64, 88000.0),
      new r.u(class_1802.field_8833, 1, 7.19E8),
      new r.u(class_1802.field_8463, 64, 1400000.0),
      new r.u(class_1802.field_8547, 1, 2300000.0),
      new r.u(class_1802.field_28866, 64, 10000.0)
   );

   static void watch(long var0) {
      if (watched == null) {
         watched = Thread.currentThread();
         Thread.ofPlatform()
            .daemon()
            .name("uwu client tick watch")
            .priority(10)
            .start(
               () -> {
                  while (true) {
                     long var0x = watching;
                     if (var0x != 0L && System.nanoTime() - var0x > 4000000L) {
                        StringBuilder var2 = new StringBuilder();
                        int var3 = 0;

                        for (StackTraceElement var7 : watched.getStackTrace()) {
                           if (var7.getClassName().startsWith("dev.uwuclient") && !var7.getMethodName().equals("tick") && var3++ < 7) {
                              var2.append(var2.isEmpty() ? "" : " < ")
                                 .append(var7.getClassName().substring(var7.getClassName().lastIndexOf(46) + 1))
                                 .append('.')
                                 .append(var7.getMethodName())
                                 .append(':')
                                 .append(var7.getLineNumber());
                           } else if (var3 == 0 && var2.length() < 90) {
                              var2.append(var7.getClassName().substring(var7.getClassName().lastIndexOf(46) + 1))
                                 .append('.')
                                 .append(var7.getMethodName())
                                 .append(' ');
                           }
                        }

                        if (watching == var0x) {
                           SEEN.merge(var2.toString(), 1, Integer::sum);
                        }
                     }

                     LockSupport.parkNanos(500000L);
                  }
               }
            );
      }

      watching = var0;
   }

   static void watched(double var0) {
      watching = 0L;
      if (var0 > 6.0) {
         qo.LOGGER.info("Auto Base Finder: [long tick] {} ms: {}", String.format(Locale.ROOT, "%.1f", var0), SEEN);
      }

      if (!SEEN.isEmpty()) {
         SEEN.clear();
      }
   }

   private r() {
   }

   public static void run(class_310 var0, String var1) {
      String[] var2 = var1.trim().split(";");
      class_1132 var3 = var0.method_1576();
      String var4 = var2[0];
      switch (var4) {
         case "toggle":
         case "leave":
         case "caves":
            dh.dev(var0, var2[0]);
            break;
         case "key":
            dh.devKey = var2.length > 1 && var2[1].equals("true");
            break;
         case "area":
            dh.dev(
               var0,
               number(var2[1], var0.field_1724 == null ? 0.0 : var0.field_1724.method_23317()),
               number(var2[2], var0.field_1724 == null ? 0.0 : var0.field_1724.method_23321()),
               var2.length > 3 ? Integer.parseInt(var2[3]) : 24
            );
            break;
         case "fake":
            layout = var2.length > 1 ? var2[1] : "list";
            rtpRange = var2.length > 2 ? Integer.parseInt(var2[2]) : 1200;
            rtpWait = var2.length > 3 ? Integer.parseInt(var2[3]) : 15;
            RANDOM.setSeed(var2.length > 4 ? Long.parseLong(var2[4]) : 7L);
            if (var3 != null) {
               fake(var3);
            }
            break;
         case "give":
            if (var3 != null) {
               give(var3, var2.length < 2 || var2[1].equals("drill"));
            }
            break;
         case "base":
            if (var3 != null && var0.field_1724 != null) {
               base(
                  var3,
                  (int)number(var2[1], var0.field_1724.method_23317()),
                  Integer.parseInt(var2[2]),
                  (int)number(var2[3], var0.field_1724.method_23321()),
                  var2.length > 4 ? Integer.parseInt(var2[4]) : 4,
                  var2.length > 5 ? var2[5] : "whole"
               );
            }
            break;
         case "homes":
            numbered = true;
            homeMost = var2.length > 1 ? Integer.parseInt(var2[1]) : 3;
            homesComplete = var2.length < 3 || var2[2].equals("complete");
            homesMenu = var2.length < 4 || var2[3].equals("menu");
            homesQuiet = var2.length > 4 && var2[4].equals("quiet");
            HOMES.clear();
            if (var2.length > 5) {
               for (String var9 : var2[5].split(",")) {
                  HOMES.put(var9, class_243.field_1353);
               }
            }
            break;
         case "player":
            if (var0.field_1724 != null && var0.field_1687 != null) {
               class_745 var12 = new class_745(var0.field_1687, new GameProfile(UUID.nameUUIDFromBytes("Stranger".getBytes()), "Stranger"));
               var12.method_5814(
                  var0.field_1724.method_23317() + Double.parseDouble(var2[1]),
                  var0.field_1724.method_23318(),
                  var0.field_1724.method_23321() + Double.parseDouble(var2[2])
               );
               var12.method_5838(-77001);
               var0.field_1687.method_53875(var12);
            }
            break;
         case "ground":
            int var11 = var2.length > 1 ? Integer.parseInt(var2[1]) : 28;
            int var15 = var2.length > 2 ? Integer.parseInt(var2[2]) : 10;
            groundMute = var2.length > 3 && var2[3].equals("mute");
            if (var3 != null) {
               var3.execute(() -> ground(var11, var15));
            }
            break;
         case "land":
            if (var3 != null) {
               int var10 = Integer.parseInt(var2[1]);
               int var14 = Integer.parseInt(var2[2]);
               var3.execute(
                  () -> {
                     class_3218 var3x = var3.method_30002();

                     for (int var4x = 0; var4x < 200; var4x++) {
                        int var5 = var10 + (int)(Math.cos(var4x * 2.4) * var4x * 1.5);
                        int var6x = var14 + (int)(Math.sin(var4x * 2.4) * var4x * 1.5);
                        var3x.method_8497(var5 >> 4, var6x >> 4);
                        int var7x = var3x.method_8624(class_2903.field_13203, var5, var6x);
                        if (var3x.method_8316(new class_2338(var5, var7x - 1, var6x)).method_15769()) {
                           ((class_3222)var3.method_3760().method_14571().getFirst())
                              .method_48105(var3x, var5 + 0.5, var7x, var6x + 0.5, Set.of(), 0.0F, 0.0F, true);
                           qo.LOGGER.info("Auto Base Finder: landed at {} {} {}", new Object[]{var5, var7x, var6x});
                           return;
                        }
                     }
                  }
               );
            }
            break;
         case "drill":
            drillLate = var2.length > 1 ? Integer.parseInt(var2[1]) : 5;
            drillFlat = var2.length > 2 && var2[2].equals("flat");
            break;
         case "edge":
            j.dev = var2.length >= 5 && var0.field_1724 != null
               ? new j(
                  (int)number(var2[1], var0.field_1724.method_23317()),
                  (int)number(var2[2], var0.field_1724.method_23321()),
                  (int)number(var2[3], var0.field_1724.method_23317()),
                  (int)number(var2[4], var0.field_1724.method_23321())
               )
               : null;
            break;
         case "ghost":
            if (var0.field_1724 != null) {
               ghost(
                  new class_2338(
                     (int)number(var2[1], var0.field_1724.method_23317()), Integer.parseInt(var2[2]), (int)number(var2[3], var0.field_1724.method_23321())
                  ),
                  var2.length > 4 ? var2[4] : ""
               );
            }
            break;
         case "spawner":
            if (var3 != null && var0.field_1724 != null) {
               spawner(
                  var3,
                  (int)number(var2[1], var0.field_1724.method_23317()),
                  Integer.parseInt(var2[2]),
                  (int)number(var2[3], var0.field_1724.method_23321()),
                  var2[4],
                  var2.length > 5 ? var2[5] : "rock"
               );
            }
            break;
         case "protect":
            closed = var2.length < 2 || Boolean.parseBoolean(var2[1]);
            if (!closedHook) {
               closedHook = true;
               PlayerBlockBreakEvents.BEFORE.register((Before)(var0x, var1x, var2x, var3x, var4x) -> var0x.method_8608() || !closed);
            }
            break;
         case "lag":
            if (var3 != null) {
               boolean var6 = var2.length > 2 && var2[2].equals("true");
               int var7 = var2.length > 1 ? Integer.parseInt(var2[1]) : 15;
               var3.execute(() -> lag(var3, var7, var6));
            }
            break;
         case "refuse":
            refuse(var2.length > 1 ? Integer.parseInt(var2[1]) : 12);
            break;
         case "blocks":
            blocks(var0, var2.length > 1 ? Integer.parseInt(var2[1]) : 24);
            break;
         case "esc":
            var0.method_1507(new class_433(true));
            break;
         case "cmd":
            if (var3 != null) {
               var3.execute(() -> command(var3, var1.substring(var1.indexOf(59) + 1)));
            }
      }

      qo.LOGGER
         .info(
            "Auto Base Finder [{}]: {} | screen {}",
            new Object[]{var1, dh.describe(var0), var0.field_1755 == null ? "-" : var0.field_1755.getClass().getSimpleName()}
         );
   }

   private static void blocks(class_310 var0, int var1) {
      if (var0.field_1724 != null && var0.field_1687 != null) {
         HashMap<String, int[]> var2 = new HashMap<>();
         class_2338 var3 = var0.field_1724.method_24515();

         for (class_2338 var5 : class_2338.method_10097(var3.method_10069(-var1, -var1, -var1), var3.method_10069(var1, var1, var1))) {
            if (var5.method_10264() < 0) {
               String var6 = class_7923.field_41175.method_10221(var0.field_1687.method_8320(var5).method_26204()).method_12832();
               z.w var7 = z.kind(var6);
               if (var7 != z.w.NOTHING) {
                  var2.computeIfAbsent(var6 + " (" + var7 + ")", var1x -> new int[]{0, var5.method_10263(), var5.method_10264(), var5.method_10260()})[0]++;
               }
            }
         }

         StringBuilder var8 = new StringBuilder();
         var2.entrySet()
            .stream()
            .sorted(Comparator.comparingInt(var0x -> -((int[])var0x.getValue())[0]))
            .limit(16L)
            .forEach(
               var1x -> var8.append((String)var1x.getKey())
                  .append(' ')
                  .append(((int[])var1x.getValue())[0])
                  .append(" @")
                  .append(((int[])var1x.getValue())[1])
                  .append(',')
                  .append(((int[])var1x.getValue())[2])
                  .append(',')
                  .append(((int[])var1x.getValue())[3])
                  .append("; ")
            );
         qo.LOGGER.info("Auto Base Finder: stands out: {}", var8);

         for (dev.uwuclient.ol.g.m var10 : dev.uwuclient.ol.g.dug()) {
            if (Math.hypot(var10.x()[0] - var3.method_10263(), var10.z()[0] - var3.method_10260()) < 90.0) {
               qo.LOGGER
                  .info(
                     "Auto Base Finder: fake look: dug {} {} {} tunnel {} drill {} shaft {} blocks {}",
                     new Object[]{var10.x()[0], var10.y()[0], var10.z()[0], var10.tunnel(), var10.drill(), var10.shaft(), var10.blocks()}
                  );
            }
         }
      }
   }

   private static double number(String var0, double var1) {
      return var0.startsWith("~") ? var1 + (var0.length() > 1 ? Double.parseDouble(var0.substring(1)) : 0.0) : Double.parseDouble(var0);
   }

   private static void command(MinecraftServer var0, String var1) {
      var0.method_3734().method_44252(var0.method_3739().method_9217(), var1);
   }

   private static void give(MinecraftServer var0, boolean var1) {
      var0.execute(
         () -> {
            command(var0, "clear @a");
            command(var0, "gamemode survival @a");
            command(
               var0,
               "item replace entity @a hotbar.0 with netherite_pickaxe[enchantments={efficiency:5,unbreaking:3,mending:1}"
                  + (var1 ? ",custom_name={text:\"Shard Pickaxe\",color:\"light_purple\"}" : "")
                  + "]"
            );
            command(var0, "item replace entity @a hotbar.1 with firework_rocket[fireworks={flight_duration:1}] 64");
            command(var0, "item replace entity @a hotbar.2 with cooked_beef 32");
            command(var0, "item replace entity @a hotbar.3 with golden_apple 8");
            command(var0, "item replace entity @a hotbar.4 with netherite_sword[enchantments={sharpness:5}]");
            command(var0, "item replace entity @a hotbar.5 with trident[enchantments={riptide:3,unbreaking:3}]");
            command(var0, "item replace entity @a weapon.offhand with totem_of_undying");
            command(var0, "item replace entity @a inventory.0 with totem_of_undying");
            command(var0, "item replace entity @a inventory.1 with firework_rocket[fireworks={flight_duration:1}] 64");
            command(var0, "item replace entity @a inventory.2 with elytra[enchantments={unbreaking:3,mending:1}]");
            command(var0, "item replace entity @a armor.chest with elytra[enchantments={unbreaking:3,mending:1}]");
            command(var0, "item replace entity @a armor.head with netherite_helmet[enchantments={protection:4}]");
            command(var0, "item replace entity @a armor.legs with netherite_leggings[enchantments={protection:4}]");
            command(var0, "item replace entity @a armor.feet with netherite_boots[enchantments={protection:4,feather_falling:4}]");
         }
      );
   }

   private static void ghost(class_2338 var0, String var1) {
      GHOSTS.put(var0, var1);
      qo.LOGGER.info("Auto Base Finder: a ghost of a spawner at {}", var0.method_23854());
      if (!ghostHook) {
         ghostHook = true;
         ClientTickEvents.END_CLIENT_TICK
            .register(
               (EndTick)var0x -> {
                  if (var0x.field_1687 != null && var0x.field_1724 != null) {
                     GHOSTS.entrySet()
                        .removeIf(
                           var1x -> {
                              class_2338 var2 = var1x.getKey();
                              if (!(var0x.field_1724.method_33571().method_1022(class_243.method_24953(var2)) > (var2.method_10264() < 0 ? 19.0 : 90.0))
                                 && var0x.field_1687.method_8393(var2.method_10263() >> 4, var2.method_10260() >> 4)) {
                                 var0x.field_1687.method_8652(var2, class_2246.field_10260.method_9564(), 2);
                                 if (var0x.field_1687.method_8321(var2) instanceof class_2636 var3 && !var1x.getValue().isEmpty()) {
                                    class_7923.field_41177
                                       .method_17966(class_2960.method_60654(var1x.getValue()))
                                       .ifPresent(var2x -> var3.method_46408(var2x, var0x.field_1687.method_8409()));
                                 }

                                 qo.LOGGER.info("Auto Base Finder: the ghost of a spawner shows at {}", var2.method_23854());
                                 return true;
                              } else {
                                 return false;
                              }
                           }
                        );
                  }
               }
            );
      }
   }

   private static void spawner(MinecraftServer var0, int var1, int var2, int var3, String var4, String var5) {
      var0.execute(
         () -> {
            for (int var6 = 0; var6 < 9; var6++) {
               var0.method_30002().method_8497((var1 >> 4) + var6 % 3 - 1, (var3 >> 4) + var6 / 3 - 1);
            }

            if (var5.equals("dungeon")) {
               command(
                  var0,
                  "fill " + (var1 - 4) + " " + (var2 - 1) + " " + (var3 - 4) + " " + (var1 + 4) + " " + (var2 + 4) + " " + (var3 + 4) + " cobblestone hollow"
               );
               command(
                  var0,
                  "fill " + (var1 - 3) + " " + (var2 - 1) + " " + (var3 - 3) + " " + (var1 + 3) + " " + (var2 - 1) + " " + (var3 + 3) + " mossy_cobblestone"
               );
               command(var0, "setblock " + (var1 + 3) + " " + var2 + " " + var3 + " chest[facing=west]");
            } else if (var5.equals("hole")) {
               command(
                  var0,
                  "fill " + (var1 - 2) + " " + (var2 - 1) + " " + (var3 - 2) + " " + (var1 + 2) + " " + (var2 + 3) + " " + (var3 + 2) + " deepslate hollow"
               );
            }

            command(var0, "setblock " + var1 + " " + var2 + " " + var3 + " " + spawner(var4));
            qo.LOGGER.info("Auto Base Finder: a {} spawner at {} {} {} ({})", new Object[]{var4, var1, var2, var3, var5});
         }
      );
   }

   private static void refuse(int var0) {
      refuse = var0;
      REFUSED.clear();
      if (!refuseHook) {
         refuseHook = true;
         PlayerBlockBreakEvents.BEFORE
            .register(
               (Before)(var0x, var1, var2, var3, var4) -> {
                  if (!var0x.method_8608() && refuse > 0) {
                     Integer var5 = REFUSED.get(var2);
                     if (var5 == null && Math.floorMod(var2.method_10263() * 7 + var2.method_10264() * 13 + var2.method_10260() * 31, refuse) == 0) {
                        REFUSED.put(var2.method_10062(), broke);
                        refusals++;
                        qo.LOGGER
                           .info(
                              "Auto Base Finder: the fake server gives back {} at {} ({} so far)",
                              new Object[]{var3.method_26204().method_63499(), var2.method_23854(), refusals}
                           );
                        return false;
                     } else if (var5 != null && broke == var5) {
                        qo.LOGGER.info("Auto Base Finder: the fake server gives back {} once more", var2.method_23854());
                        return false;
                     } else {
                        broke++;
                        return true;
                     }
                  } else {
                     return true;
                  }
               }
            );
      }
   }

   private static void blown(MinecraftServer var0, class_3218 var1, int var2, int var3, int var4, int var5) {
      Random var6 = new Random(var2 * 31L + var4);

      for (int var7 = 0; var7 < 9; var7++) {
         int var8 = var2 + var6.nextInt(var5 * 2 + 1) - var5;
         int var9 = var3 + var6.nextInt(5);
         int var10 = var4 + var6.nextInt(var5 * 2 + 1) - var5;
         int var11 = 2 + var6.nextInt(3);

         for (class_2338 var13 : class_2338.method_10094(var8 - var11, var9 - var11, var10 - var11, var8 + var11, var9 + var11, var10 + var11)) {
            if (var13.method_10262(new class_2338(var8, var9, var10)) <= var11 * var11 && var13.method_10264() > var1.method_31607() + 5) {
               var1.method_8652(var13, class_2246.field_10124.method_9564(), 2);
            }
         }
      }

      class_2680[] var14 = new class_2680[]{
         class_2246.field_10540.method_9564(),
         class_2246.field_10540.method_9564(),
         class_2246.field_10540.method_9564(),
         class_2246.field_10161.method_9564(),
         class_2246.field_28892.method_9564(),
         class_2246.field_10540.method_9564(),
         class_2246.field_10445.method_9564()
      };

      for (int var15 = 0; var15 < 70; var15++) {
         var1.method_8652(
            new class_2338(var2 + var6.nextInt(var5 * 2 + 1) - var5, var3 - 2 + var6.nextInt(8), var4 + var6.nextInt(var5 * 2 + 1) - var5),
            var14[var6.nextInt(var14.length)],
            2
         );
      }

      command(var0, "setblock " + (var2 + 2) + " " + (var3 + 1) + " " + (var4 + 2) + " ender_chest");
      command(var0, "setblock " + (var2 - 3) + " " + var3 + " " + var4 + " chest");
      command(var0, "setblock " + (var2 - 3) + " " + (var3 + 1) + " " + var4 + " obsidian");
      command(var0, "setblock " + (var2 - 3) + " " + var3 + " " + (var4 + 4) + " lava");
      qo.LOGGER.info("Auto Base Finder: blew up a base at {} {} {}", new Object[]{var2, var3, var4});
   }

   private static void lag(MinecraftServer var0, int var1, boolean var2) {
      lagUntil = var0.method_3780() + var1;
      lagBlocks = var2;
      lagAt = ((class_3222)var0.method_3760().method_14571().getFirst()).method_73189();
      lagPuts = 0;
      if (!lagHook) {
         lagHook = true;
         PlayerBlockBreakEvents.BEFORE
            .register((Before)(var0x, var1x, var2x, var3, var4) -> var0x.method_8608() || !lagBlocks || var0x.method_8503().method_3780() >= lagUntil);
         ServerTickEvents.END_SERVER_TICK
            .register(
               (net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick)var0x -> {
                  if (lagAt != null && !var0x.method_3760().method_14571().isEmpty()) {
                     class_3222 var1x = (class_3222)var0x.method_3760().method_14571().getFirst();
                     if (var0x.method_3780() >= lagUntil) {
                        qo.LOGGER
                           .info(
                              "Auto Base Finder: the fake server goes along again, put back {} times, {} blocks from there",
                              lagPuts,
                              String.format(Locale.ROOT, "%.2f", var1x.method_73189().method_1022(lagAt))
                           );
                        lagAt = null;
                     } else if (var1x.method_73189().method_1022(lagAt) > 0.1) {
                        lagPuts++;
                        var1x.field_13987.method_14363(lagAt.field_1352, lagAt.field_1351, lagAt.field_1350, var1x.method_36454(), var1x.method_36455());
                     }
                  }
               }
            );
      }
   }

   private static String spawner(String var0) {
      return "spawner{SpawnData:{entity:{id:\"minecraft:" + var0 + "\"}}}";
   }

   private static void base(MinecraftServer var0, int var1, int var2, int var3, int var4, String var5) {
      var0.execute(
         () -> {
            class_3218 var6 = var0.method_30002();

            for (int var7 = var1 - var4 - 2 >> 4; var7 <= var1 + var4 + 2 >> 4; var7++) {
               for (int var8 = var3 - var4 - 2 >> 4; var8 <= var3 + var4 + 2 >> 4; var8++) {
                  var6.method_8497(var7, var8);
               }
            }

            if (var5.equals("blown")) {
               blown(var0, var6, var1, var2, var3, var4);
            } else {
               String var10 = " " + (var1 - var4) + " " + var2 + " " + (var3 - var4) + " " + (var1 + var4) + " " + (var2 + 3) + " " + (var3 + var4) + " ";
               command(var0, "fill" + var10 + "polished_deepslate hollow");
               if (var5.equals("empty")) {
                  command(
                     var0,
                     "fill "
                        + (var1 - var4 + 1)
                        + " "
                        + var2
                        + " "
                        + (var3 - var4 + 1)
                        + " "
                        + (var1 + var4 - 1)
                        + " "
                        + var2
                        + " "
                        + (var3 + var4 - 1)
                        + " oak_planks"
                  );
                  command(
                     var0,
                     "fill "
                        + (var1 - var4 + 1)
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 + var4 - 1)
                        + " "
                        + var1
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 + var4 - 1)
                        + " hopper"
                  );
                  command(
                     var0,
                     "fill "
                        + (var1 - var4 + 1)
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 + var4 - 2)
                        + " "
                        + var1
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 + var4 - 2)
                        + " furnace"
                  );
                  qo.LOGGER.info("Auto Base Finder: built the walls of a base at {} {} {}", new Object[]{var1, var2, var3});
               } else {
                  command(
                     var0,
                     "fill "
                        + (var1 - var4 + 1)
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 - var4 + 1)
                        + " "
                        + (var1 + var4 - 1)
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 - var4 + 1)
                        + " chest"
                  );
                  command(
                     var0,
                     "fill "
                        + (var1 - var4 + 1)
                        + " "
                        + (var2 + 2)
                        + " "
                        + (var3 + var4 - 1)
                        + " "
                        + (var1 + var4 - 1)
                        + " "
                        + (var2 + 2)
                        + " "
                        + (var3 + var4 - 1)
                        + " barrel"
                  );
                  if (var5.equals("whole")) {
                     command(var0, "setblock " + (var1 + var4 - 1) + " " + (var2 + 1) + " " + var3 + " " + spawner("skeleton"));
                     command(var0, "setblock " + (var1 + var4 - 1) + " " + (var2 + 1) + " " + (var3 + 1) + " " + spawner("iron_golem"));
                  }

                  if (var5.equals("chests")) {
                     for (int var11 = var1 - var4 + 1; var11 < var1 + var4; var11++) {
                        command(var0, "item replace block " + var11 + " " + (var2 + 1) + " " + (var3 - var4 + 1) + " container.3 with bone 64");
                        command(var0, "item replace block " + var11 + " " + (var2 + 1) + " " + (var3 - var4 + 1) + " container.11 with gunpowder 40");

                        for (int var9 = 12; var9 < 20; var9++) {
                           command(var0, "item replace block " + var11 + " " + (var2 + 1) + " " + (var3 - var4 + 1) + " container." + var9 + " with arrow 64");
                        }
                     }
                  } else if (var5.equals("boxes")) {
                     command(
                        var0, "fill " + (var1 - 2) + " " + (var2 + 1) + " " + var3 + " " + (var1 + 2) + " " + (var2 + 1) + " " + var3 + " purple_shulker_box"
                     );
                  } else if (var5.equals("raided")) {
                     command(var0, "item replace block " + (var1 - var4 + 1) + " " + (var2 + 1) + " " + (var3 - var4 + 1) + " container.4 with cobblestone 12");
                  }

                  command(
                     var0,
                     "fill "
                        + (var1 - var4 + 1)
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 + var4 - 1)
                        + " "
                        + var1
                        + " "
                        + (var2 + 1)
                        + " "
                        + (var3 + var4 - 1)
                        + " hopper"
                  );
                  command(var0, "setblock " + (var1 + 1) + " " + (var2 + 1) + " " + (var3 + var4 - 1) + " furnace");
                  command(var0, "setblock " + (var1 - var4 + 1) + " " + (var2 + 1) + " " + var3 + " enchanting_table");
                  qo.LOGGER.info("Auto Base Finder: built a base at {} {} {}", new Object[]{var1, var2, var3});
               }
            }
         }
      );
   }

   private static void ground(int var0, int var1) {
      groundRadius = var0;
      groundLate = var1 * 20;
      SHOWN.clear();
      dev.uwuclient.x.e.on = true;
      dev.uwuclient.x.e.shown = var0x -> {
         r.d var1x = SHOWN.get(class_4076.method_33706(var0x));
         return var1x != null && var1x.blocks.get(class_4076.method_19454(var0x));
      };
      class_1132 var2 = class_310.method_1551().method_1576();
      if (var2 != null) {
         for (class_3222 var4 : var2.method_3760().method_14571()) {
            int var5 = var4.method_31476().field_9181;
            int var6 = var4.method_31476().field_9180;

            for (int var7 = 0; var7 < 625; var7++) {
               class_2818 var8 = var4.method_51469().method_14178().method_21730(var5 + var7 % 25 - 12, var6 + var7 / 25 - 12);
               if (var8 != null && var4.method_52372().method_52361(var8.method_12004())) {
                  var4.field_13987.method_14364(new class_2672(var8, var4.method_51469().method_22336(), null, null));
               }
            }
         }
      }

      if (!groundHook) {
         groundHook = true;
         ServerTickEvents.END_SERVER_TICK.register((net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick)var0x -> {
            serverTicks++;
            if (groundRadius > 0) {
               for (class_3222 var2x : var0x.method_3760().method_14571()) {
                  show(var2x);
               }
            }
         });
      }
   }

   private static void hide(class_3222 var0) {
      class_243 var1 = var0.method_33571();
      SHOWN.entrySet().removeIf(var2 -> {
         class_4076 var3 = class_4076.method_18677(var2.getKey());
         r.d var4 = var2.getValue();
         ShortOpenHashSet var5 = new ShortOpenHashSet();

         for (int var6 = 0; var6 < 64; var6++) {
            int var7 = (var6 & 3) * 4;
            int var8 = (var6 >> 2 & 3) * 4;
            int var9 = (var6 >> 4) * 4;
            double var10 = var3.method_19527() + var7 + 2 - var1.field_1352;
            double var12 = var3.method_19528() + var8 + 2 - var1.field_1351;
            double var14 = var3.method_19529() + var9 + 2 - var1.field_1350;
            if (var4.blocks.get(var7 << 8 | var9 << 4 | var8) && Math.sqrt(var10 * var10 + var12 * var12 + var14 * var14) > groundRadius + 10) {
               for (int var16 = 0; var16 < 64; var16++) {
                  int var17 = var7 + (var16 & 3) << 8 | var9 + (var16 >> 2 & 3) << 4 | var8 + (var16 >> 4);
                  var5.add((short)var17);
               }
            }
         }

         if (!var5.isEmpty() && var0.method_52372().method_52361(var3.method_18692())) {
            class_2826 var18 = new class_2826(class_11897.method_74159(var0.method_51469().method_30349()));
            send(var0, new class_2637(var3, var5, var18));
         }

         ShortIterator var19 = var5.iterator();

         while (var19.hasNext()) {
            short var20 = (Short)var19.next();
            var4.blocks.clear(var20);
         }

         return var4.blocks.isEmpty();
      });
   }

   private static void show(class_3222 var0) {
      class_243 var1 = var0.method_33571();
      if (serverTicks % 20 == 0) {
         hide(var0);
      }

      int var2 = groundRadius;
      int var3 = var0.method_51469().method_31607();

      for (int var4 = Math.max(var3, Math.floorDiv((int)(var1.field_1351 - var2), 16) * 16) >> 4;
         var4 <= Math.min(-1, (int)Math.floor(var1.field_1351 + var2) >> 4);
         var4++
      ) {
         for (int var5 = (int)Math.floor(var1.field_1350 - var2) >> 4; var5 <= (int)Math.floor(var1.field_1350 + var2) >> 4; var5++) {
            for (int var6 = (int)Math.floor(var1.field_1352 - var2) >> 4; var6 <= (int)Math.floor(var1.field_1352 + var2) >> 4; var6++) {
               class_2818 var7 = var0.method_51469().method_14178().method_21730(var6, var5);
               if (var7 != null
                  && var0.method_52372().method_52361(var7.method_12004())
                  && var0.method_51469().method_14178().field_17254.method_53688(var7.method_12004().method_8324()) != null
                  && !var0.field_13987.field_45026.method_52384(var7.method_12004().method_8324())) {
                  r.d var8 = SHOWN.computeIfAbsent(class_4076.method_18685(var6, var4, var5), var0x -> new r.d());
                  ShortOpenHashSet var9 = new ShortOpenHashSet();
                  if (var8.blocks.cardinality() < 4096) {
                     for (int var10 = 0; var10 < 64; var10++) {
                        int var11 = (var10 & 3) * 4;
                        int var12 = (var10 >> 2 & 3) * 4;
                        int var13 = (var10 >> 4) * 4;
                        double var14 = var6 * 16 + var11 + 2 - var1.field_1352;
                        double var16 = var4 * 16 + var12 + 2 - var1.field_1351;
                        double var18 = var5 * 16 + var13 + 2 - var1.field_1350;
                        if (var14 * var14 + var16 * var16 + var18 * var18 <= var2 * var2 && !var8.blocks.get(var11 << 8 | var13 << 4 | var12)) {
                           for (int var20 = 0; var20 < 64; var20++) {
                              int var21 = var11 + (var20 & 3) << 8 | var13 + (var20 >> 2 & 3) << 4 | var12 + (var20 >> 4);
                              var8.blocks.set(var21);
                              var9.add((short)var21);
                           }
                        }
                     }
                  }

                  class_2826 var22 = var7.method_38259(var7.method_31603(var4));
                  if (!var9.isEmpty()) {
                     var8.since = serverTicks;
                     var8.late = false;
                     class_2826 var25 = var22.method_61771();
                     ShortIterator var27 = var9.iterator();

                     while (var27.hasNext()) {
                        short var29 = (Short)var27.next();
                        int var31 = var29 >> 8 & 15;
                        int var15 = var29 >> 4 & 15;
                        int var32 = var29 & 15;
                        if (var25.method_12254(var31, var32, var15).method_26204() instanceof class_2343) {
                           var25.method_12256(var31, var32, var15, class_2246.field_10124.method_9564(), false);
                        }
                     }

                     send(var0, new class_2637(class_4076.method_18676(var6, var4, var5), var9, var25));
                  } else if (!var8.late && var8.since >= 0 && serverTicks - var8.since >= groundLate) {
                     var8.late = true;

                     for (int var23 = var8.blocks.nextSetBit(0); var23 >= 0; var23 = var8.blocks.nextSetBit(var23 + 1)) {
                        if (var22.method_12254(var23 >> 8 & 15, var23 & 15, var23 >> 4 & 15).method_26204() instanceof class_2343) {
                           var9.add((short)var23);
                        }
                     }

                     if (!var9.isEmpty()) {
                        send(var0, new class_2637(class_4076.method_18676(var6, var4, var5), var9, var22));
                        ShortIterator var24 = var9.iterator();

                        while (var24.hasNext()) {
                           short var26 = (Short)var24.next();
                           if (!groundMute && var7.method_8321(class_4076.method_18676(var6, var4, var5).method_30557(var26)) instanceof class_2636 var28) {
                              send(var0, var28.method_38251());
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void send(class_3222 var0, class_2596<?> var1) {
      dev.uwuclient.x.e.on = false;
      var0.field_13987.method_14364(var1);
      dev.uwuclient.x.e.on = true;
   }

   private static void fake(MinecraftServer var0) {
      var0.execute(
         () -> {
            CommandDispatcher var1 = var0.method_3734().method_9235();
            var1.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("rtp").executes(var0xx -> rtp((class_2168)var0xx.getSource())))
                  .then(class_2170.method_9244("where", StringArgumentType.greedyString()).executes(var0xx -> rtp((class_2168)var0xx.getSource())))
            );
            var1.register((LiteralArgumentBuilder)class_2170.method_9247("shop").executes(var0xx -> {
               shop(((class_2168)var0xx.getSource()).method_9207(), layout.equals("cats") ? "categories" : (layout.equals("empty") ? "nothing" : "all"));
               return 1;
            }));
            var1.register(
               (LiteralArgumentBuilder)class_2170.method_9247("ah").then(class_2170.method_9244("what", StringArgumentType.greedyString()).executes(var0xx -> {
                  shop(((class_2168)var0xx.getSource()).method_9207(), "ah " + StringArgumentType.getString(var0xx, "what"));
                  return 1;
               }))
            );
            var1.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("sethome")
                     .executes(var0xx -> setHome((class_2168)var0xx.getSource(), null)))
                  .then(
                     class_2170.method_9244("name", StringArgumentType.word())
                        .executes(var0xx -> setHome((class_2168)var0xx.getSource(), StringArgumentType.getString(var0xx, "name")))
                  )
            );
            var1.register((LiteralArgumentBuilder)class_2170.method_9247("delhome").then(homeArgument().executes(var0xx -> {
               String var1x = StringArgumentType.getString(var0xx, "id");
               boolean var2 = HOMES.remove(var1x) != null;
               qo.LOGGER.info("Auto Base Finder: fake /delhome {}: {}, left {}", new Object[]{var1x, var2, HOMES.keySet()});
               say((class_2168)var0xx.getSource(), var2 ? "Home deleted" : "Home does not exist");
               return 1;
            })));
            var1.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)class_2170.method_9247("home").executes(var0xx -> {
               if (homesMenu) {
                  homeMenu(((class_2168)var0xx.getSource()).method_9207());
               }

               return 1;
            })).then(homeArgument().executes(var0xx -> {
               class_243 var1x = HOMES.get(StringArgumentType.getString(var0xx, "id"));
               class_3222 var2 = ((class_2168)var0xx.getSource()).method_9207();
               if (var1x != null) {
                  var2.method_48105(var2.method_51469(), var1x.field_1352, var1x.field_1351, var1x.field_1350, Set.of(), var2.method_36454(), 0.0F, true);
               }

               say((class_2168)var0xx.getSource(), var1x != null ? "You teleported to your home" : "Home does not exist");
               return 1;
            })));

            for (class_3222 var3 : var0.method_3760().method_14571()) {
               var0.method_3734().method_9241(var3);
            }

            qo.LOGGER.info("Auto Base Finder: fake server up, shop \"{}\", /rtp within {} blocks and {} s apart", new Object[]{layout, rtpRange, rtpWait});
         }
      );
      if (!drillHook) {
         drillHook = true;
         PlayerBlockBreakEvents.AFTER
            .register(
               (After)(var0x, var1, var2, var3, var4) -> {
                  if (var0x instanceof class_3218 var5 && dp.drill(var1.method_6047())) {
                     List var6 = slice(var5, var1, var2);
                     int var7 = var5.method_8503().method_3780();
                     SLICES.add(new r.y(var5, var1, var6, var7 + drillLate));
                     hacks++;
                     qo.LOGGER
                        .info(
                           "Auto Base Finder: hack {} at tick {}: {} along {}, {} more, yaw {} pitch {}, feet {}",
                           new Object[]{
                              hacks,
                              var7,
                              var2.method_23854(),
                              var1.method_5735().method_10148() != 0 ? "x" : "z",
                              var6.size(),
                              Math.round(class_3532.method_15393(var1.method_36454())),
                              Math.round(var1.method_36455()),
                              var1.method_73189().toString()
                           }
                        );
                  }
               }
            );
         ServerTickEvents.END_SERVER_TICK.register((net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick)var0x -> SLICES.removeIf(var1 -> {
            if (var1.level.method_8503() == var0x && var0x.method_3780() >= var1.at) {
               for (class_2338 var3 : var1.blocks) {
                  var1.level.method_8651(var3, true, var1.player);
               }

               return true;
            } else {
               return var1.level.method_8503() != var0x;
            }
         }));
      }
   }

   private static List<class_2338> slice(class_3218 var0, class_1657 var1, class_2338 var2) {
      boolean var3 = drillFlat && Math.abs(var1.method_36455()) > 45.0F;
      boolean var4 = var1.method_5735().method_10148() != 0;
      ArrayList var5 = new ArrayList();

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            class_2338 var8 = var3 ? var2.method_10069(var6, 0, var7) : (var4 ? var2.method_10069(0, var7, var6) : var2.method_10069(var6, var7, 0));
            class_2680 var9 = var0.method_8320(var8);
            float var10 = var9.method_26214(var0, var8);
            if (!var8.equals(var2) && !var9.method_26215() && var9.method_26227().method_15769() && var10 >= 0.0F && var10 < 40.0F) {
               var5.add(var8);
            }
         }
      }

      return var5;
   }

   private static RequiredArgumentBuilder<class_2168, String> homeArgument() {
      return class_2170.method_9244("id", StringArgumentType.word())
         .suggests(
            (var0, var1) -> class_2172.method_9265((Iterable)(homesComplete ? HOMES.keySet() : List.of(((class_2168)var0.getSource()).method_9214())), var1)
         );
   }

   private static void say(class_2168 var0, String var1) {
      if (!homesQuiet) {
         var0.method_45068(class_2561.method_43470(var1));
      }
   }

   private static int setHome(class_2168 var0, String var1) {
      String var2 = var1;
      if (var1 == null) {
         for (int var3 = 1; var2 == null && var3 <= homeMost; var3++) {
            var2 = HOMES.containsKey(String.valueOf(var3)) ? null : String.valueOf(var3);
         }
      }

      if (var2 == null) {
         say(var0, "You have reached your home limit");
      } else {
         HOMES.put(var2, var0.method_9222());
         say(var0, "Home set");
      }

      qo.LOGGER.info("Auto Base Finder: fake /sethome {}: {}, there are {}", new Object[]{var1 == null ? "" : var1, var2, HOMES.keySet()});
      return 1;
   }

   private static void homeMenu(class_3222 var0) {
      class_1277 var1 = new class_1277(54);

      for (int var2 = 0; var2 < homeMost && var2 < 45; var2++) {
         boolean var3 = HOMES.containsKey(String.valueOf(var2 + 1));
         label(
            var1,
            var2,
            var3 ? class_1802.field_8789 : class_1802.field_8298,
            var3 ? "Home " + (var2 + 1) : "No home",
            var3 ? "Click to teleport" : "Click to set"
         );
      }

      var0.method_17355(new class_747((var1x, var2x, var3x) -> new r.w(var1x, var2x, var1, "homes", List.of()), class_2561.method_43470("Your homes")));
   }

   private static int rtp(class_2168 var0) {
      class_3222 var1 = var0.method_44023();
      if (var1 == null) {
         return 0;
      } else {
         long var2 = System.currentTimeMillis();
         if (var2 - rtpAt < rtpWait * 1000L) {
            var0.method_45068(class_2561.method_43470("You cannot do this right now, on cooldown"));
            return 0;
         } else {
            rtpAt = var2;
            var0.method_45068(class_2561.method_43470("Finding random location"));
            MinecraftServer var4 = var0.method_9211();
            class_3218 var5 = var4.method_30002();
            Thread var6 = new Thread(() -> {
               try {
                  Thread.sleep(1500L);
               } catch (InterruptedException var4x) {
                  return;
               }

               var4.execute(() -> {
                  for (int var2xx = 0; var2xx < 12; var2xx++) {
                     int var3 = RANDOM.nextInt(rtpRange * 2) - rtpRange;
                     int var4xx = RANDOM.nextInt(rtpRange * 2) - rtpRange;
                     var5.method_8497(var3 >> 4, var4xx >> 4);
                     int var5x = var5.method_8624(class_2903.field_13203, var3, var4xx);
                     if (var5.method_8316(new class_2338(var3, var5x - 1, var4xx)).method_15769()) {
                        var1.method_48105(var5, var3 + 0.5, var5x, var4xx + 0.5, Set.of(), var1.method_36454(), 0.0F, true);
                        var1.method_64398(class_2561.method_43470("You teleported"));
                        qo.LOGGER.info("Auto Base Finder: fake /rtp to {} {} {}", new Object[]{var3, var5x, var4xx});
                        return;
                     }
                  }

                  var1.method_64398(class_2561.method_43470("Could not find a safe location"));
               });
            }, "uwu client fake rtp");
            var6.setDaemon(true);
            var6.start();
            return 1;
         }
      }
   }

   private static void shop(class_3222 var0, String var1) {
      class_1277 var2 = new class_1277(54);
      ArrayList<r.u> var3 = new ArrayList();
      String var4 = "Shop";
      if (var1.equals("categories")) {
         var4 = "Shop";
         label(var2, 11, class_1802.field_8288, "Combat", "Click to open");
         label(var2, 13, class_1802.field_8639, "Utility", "Click to open");
         label(var2, 15, class_1802.field_8176, "Food", "Click to open");
         label(var2, 31, class_1802.field_28866, "Blocks", "Click to open");
      } else if (!var1.equals("nothing")) {
         String var5 = var1.startsWith("ah ") ? var1.substring(3).toLowerCase(Locale.ROOT) : "";
         var4 = var1.startsWith("ah ") ? "Auction House (Page 1)" : (var1.equals("all") ? "Shop" : "Shop - " + var1);

         for (r.u var7 : OFFERS) {
            String var8 = new class_1799(var7.item).method_7964().getString().toLowerCase(Locale.ROOT);

            boolean var9 = switch (var1) {
               case "all" -> true;
               case "Combat" -> var7.item == class_1802.field_8288 || var7.item == class_1802.field_8547 || var7.item == class_1802.field_8634;
               case "Utility" -> var7.item == class_1802.field_8639 || var7.item == class_1802.field_8833;
               case "Food" -> var7.item == class_1802.field_8176 || var7.item == class_1802.field_8463;
               case "Blocks" -> var7.item == class_1802.field_8281 || var7.item == class_1802.field_28866;
               default -> var8.contains(var5) || var5.contains("steak") && var7.item == class_1802.field_8176;
            };
            if (var9) {
               var3.add(var7);
            }
         }

         int var13 = 0;

         for (r.u var15 : var3) {
            class_1799 var16 = made(var0, var15);
            var16.method_57379(
               class_9334.field_49632,
               new class_9290(
                  List.of(
                     class_2561.method_43470(""),
                     class_2561.method_43470("Price: " + ds.money(var15.price)),
                     class_2561.method_43470("Seller: Somebody"),
                     class_2561.method_43470("Worth: $12"),
                     class_2561.method_43470("Click to buy")
                  )
               )
            );
            var2.method_5447(var13++, var16);
         }

         if (var1.startsWith("ah ")) {
            label(var2, 47, class_1802.field_8239, "Filter", "Click to change");
            label(var2, 49, class_1802.field_8782, "Refresh", "");
            label(var2, 53, class_1802.field_8107, "Next Page", "");
         }
      }

      for (int var12 = 0; var12 < 54; var12++) {
         if (var2.method_5438(var12).method_7960() && var12 >= 45) {
            label(var2, var12, class_1802.field_8871, " ", "");
         }
      }

      var0.method_17355(new class_747((var3x, var4x, var5x) -> new r.w(var3x, var4x, var2, var1, var3), class_2561.method_43470(var4)));
   }

   private static class_1799 made(class_3222 var0, r.u var1) {
      class_1799 var2 = new class_1799(var1.item, var1.count);
      if (var1.item == class_1802.field_8547) {
         var2.method_7978(var0.method_51469().method_30349().method_30530(class_7924.field_41265).method_46747(class_1893.field_9104), 3);
      }

      return var2;
   }

   private static void label(class_1277 var0, int var1, class_1792 var2, String var3, String var4) {
      class_1799 var5 = new class_1799(var2);
      var5.method_57379(class_9334.field_49631, class_2561.method_43470(var3));
      if (!var4.isEmpty()) {
         var5.method_57379(class_9334.field_49632, new class_9290(List.of(class_2561.method_43470(var4))));
      }

      var0.method_5447(var1, var5);
   }

   private static void confirm(class_3222 var0, r.u var1) {
      class_1277 var2 = new class_1277(54);
      class_1799 var3 = new class_1799(var1.item, var1.count);
      var3.method_57379(class_9334.field_49632, new class_9290(List.of(class_2561.method_43470("Price: " + ds.money(var1.price)))));
      var2.method_5447(13, var3);
      label(var2, 11, class_1802.field_8879, "Cancel", "Click to cancel");
      label(var2, 15, class_1802.field_8581, "Confirm", "Click to buy");
      var0.method_17355(
         new class_747((var2x, var3x, var4) -> new r.w(var2x, var3x, var2, "confirm " + var1.item, List.of(var1)), class_2561.method_43470("Confirm Purchase"))
      );
   }

   private static void sell(class_3222 var0, r.u var1) {
      if (money < var1.price) {
         var0.method_64398(class_2561.method_43470("You don't have enough money for this"));
      } else {
         money = money - var1.price;
         class_1799 var2 = made(var0, var1);
         var0.method_64398(
            class_2561.method_43470("You bought " + var1.count + " " + var2.method_7964().getString() + " for $ " + ds.money(var1.price).substring(1))
         );
         if (!var0.method_31548().method_7394(var2)) {
            var0.method_7328(var2, false);
         }

         var0.field_7498.method_7623();
         qo.LOGGER.info("Auto Base Finder: fake shop sold {} {} for {}, {} left", new Object[]{var1.count, var1.item, ds.money(var1.price), ds.money(money)});
      }
   }

   static class_243 eye(class_310 var0) {
      return var0.field_1724 == null ? class_243.field_1353 : var0.field_1724.method_33571();
   }

   private static final class d {
      final BitSet blocks = new BitSet(4096);
      int since = -1;
      boolean late;
   }

   private record u(class_1792 item, int count, double price) {
   }

   private static final class w extends class_1707 {
      private final String view;
      private final List<r.u> offers;

      w(int var1, class_1661 var2, class_1277 var3, String var4, List<r.u> var5) {
         super(class_3917.field_17327, var1, var2, var3, 6);
         this.view = var4;
         this.offers = var5;
      }

      public void method_7595(class_1657 var1) {
         super.method_7595(var1);
         qo.LOGGER.info("Auto Base Finder: fake menu \"{}\" ({}) closed", this.view, this.field_7763);
      }

      public void method_7593(int var1, int var2, class_1713 var3, class_1657 var4) {
         if (var1 < 54 && var1 >= 0 && var4 instanceof class_3222 var5) {
            class_1799 var6 = this.method_7611(var1).method_7677();
            qo.LOGGER.info("Auto Base Finder: fake menu \"{}\" clicked at {} ({})", new Object[]{this.view, var1, var6.method_7964().getString()});
            MinecraftServer var7 = var5.method_51469().method_8503();
            if (this.view.equals("categories")) {
               if (!var6.method_7960() && var1 < 45) {
                  String var8 = var6.method_7964().getString();
                  var7.execute(() -> r.shop(var5, var8));
               }
            } else if (this.view.startsWith("confirm ")) {
               if (var6.method_31574(class_1802.field_8581)) {
                  var7.execute(() -> r.sell(var5, this.offers.getFirst()));
               }

               var7.execute(var5::method_7346);
            } else if (var1 < this.offers.size()) {
               r.u var9 = this.offers.get(var1);
               if (this.view.startsWith("ah ")) {
                  var7.execute(() -> r.confirm(var5, var9));
               } else {
                  r.sell(var5, var9);
               }
            }

            this.method_34252();
         }
      }

      public class_1799 method_7601(class_1657 var1, int var2) {
         return class_1799.field_8037;
      }
   }

   private record y(class_3218 level, class_1657 player, List<class_2338> blocks, int at) {
   }
}