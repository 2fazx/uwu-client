package dev.uwuclient.eo;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.uwuclient.qo;
import dev.uwuclient.e5.p;
import dev.uwuclient.eb.y;
import dev.uwuclient.mixin.M1638;
import io.netty.buffer.Unpooled;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_10182;
import net.minecraft.class_10264;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2604;
import net.minecraft.class_2620;
import net.minecraft.class_2622;
import net.minecraft.class_2623;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2664;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2673;
import net.minecraft.class_2675;
import net.minecraft.class_2676;
import net.minecraft.class_2680;
import net.minecraft.class_2684;
import net.minecraft.class_2716;
import net.minecraft.class_2739;
import net.minecraft.class_2744;
import net.minecraft.class_2765;
import net.minecraft.class_2767;
import net.minecraft.class_2777;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3414;
import net.minecraft.class_3568;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6606;
import net.minecraft.class_7422;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_8143;
import net.minecraft.class_2684.class_2685;

public final class e {
   private static b log;
   private static class_638 level;
   private static String session;
   private static String server;
   private static String dimension;
   private static Path directory;
   private static long lastSave;
   private static final Map<Integer, e.g> ENTITIES = new HashMap<>();
   private static List<String> hudLines = List.of();
   private static long hudAt;
   private static final int LIMIT = 8192;
   private static final String INTERPRETATION = "Received data is not proof of a base or a bypass. Natural terrain, light, particles and fabricated server data can be misleading. Observer is the real player, not the Freecam camera. Historical samples remain after unload; sessions and dimensions are separated. Scores are interest levels, not confidence percentages.";

   private e() {
   }

   private static dev.uwuclient.eo.h module() {
      return y.PACKET_PROBE;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         if (module().enabled() && var0.field_1687 != null && var0.field_1724 != null) {
            ensureContext(var0);
            log.sample(context());
            if (System.currentTimeMillis() - lastSave > 30000L) {
               export(true);
            }
         }
      });
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> close());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         close();
         z.finish();
      });
      HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, qo.id("packet_probe"), (var0, var1) -> render(var0));
      ClientCommandRegistrationCallback.EVENT
         .register(
            (ClientCommandRegistrationCallback)(var0, var1) -> var0.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal(
                                          "packetprobe"
                                       )
                                       .executes(var0x -> command("status", "")))
                                    .then(ClientCommandManager.literal("start").executes(var0x -> command("start", ""))))
                                 .then(ClientCommandManager.literal("stop").executes(var0x -> command("stop", ""))))
                              .then(ClientCommandManager.literal("status").executes(var0x -> command("status", ""))))
                           .then(ClientCommandManager.literal("top").executes(var0x -> command("top", ""))))
                        .then(ClientCommandManager.literal("export").executes(var0x -> command("export", ""))))
                     .then(ClientCommandManager.literal("clear").executes(var0x -> command("clear", ""))))
                  .then(
                     ClientCommandManager.literal("mark")
                        .then(
                           ClientCommandManager.argument("note", StringArgumentType.greedyString())
                              .executes(var0x -> command("mark", StringArgumentType.getString(var0x, "note")))
                        )
                  )
            )
         );
   }

   static void start() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 != null && var0.field_1724 != null) {
         ensureContext(var0);
      }
   }

   static void stop() {
      close();
   }

   private static void close() {
      if (log != null) {
         export(false);
      }

      log = null;
      level = null;
      ENTITIES.clear();
      hudLines = List.of();
   }

   private static void ensureContext(class_310 var0) {
      if (level != var0.field_1687 || log == null) {
         close();
         level = var0.field_1687;
         server = var0.method_1558() == null ? "singleplayer" : var0.method_1558().field_3761;
         dimension = level.method_27983().method_29177().toString();
         session = Instant.now().toString().replace(':', '-') + "-" + UUID.randomUUID().toString().substring(0, 8);
         directory = var0.field_1697.toPath().resolve("uwuclient").resolve("packet-probe").resolve(session);
         log = new b(8192);
         lastSave = System.currentTimeMillis();
         mark("Session started; only packets received from now on are evidence");
         mark("Scanner settings: chunks=" + module().chunks.get() + " lights=" + module().lights.get());
         hudAt = 0L;
      }
   }

   private static b.i context() {
      class_310 var0 = class_310.method_1551();
      class_746 var1 = var0.field_1724;
      class_243 var2 = var0.field_1773.method_19418().method_71156();
      if (!Double.isFinite(var2.field_1352) || !Double.isFinite(var2.field_1351) || !Double.isFinite(var2.field_1350)) {
         var2 = var1.method_33571();
      }

      return new b.i(
         var1.method_23317(),
         var1.method_23318(),
         var1.method_23321(),
         System.currentTimeMillis(),
         var2.field_1352,
         var2.field_1351,
         var2.field_1350,
         y.FREECAM.detached()
      );
   }

   public static void receive(class_634 var0, class_2596<?> var1) {
      class_310 var2 = class_310.method_1551();
      if (module().enabled() && var2.method_18854() && var2.method_1562() == var0 && var2.field_1687 != null && var2.field_1724 != null) {
         ensureContext(var2);
         log.packet(var1.method_65080().toString());

         try {
            inspect(var1);
         } catch (RuntimeException var4) {
            log.error(var1.getClass().getSimpleName() + ": " + var4);
            if (log.errors() <= 3L) {
               qo.LOGGER.warn("Packet Probe could not inspect {}", var1.getClass().getSimpleName(), var4);
            }
         }
      }
   }

   private static void inspect(class_2596<?> var0) {
      switch (var0) {
         case class_2672 var3:
            if (module().chunks.get()) {
               chunk(var3);
            }

            var3.method_38598()
               .method_38587(var3.method_11523(), var3.method_11524())
               .accept((var0x, var1, var2) -> hit("CHUNK_BLOCK_ENTITY", class_7923.field_41181.method_10221(var1).toString(), var0x, 85, 1L));
            if (module().lights.get()) {
               light(var3.method_11523(), var3.method_11524(), var3.method_38599());
            }
            break;
         case class_2676 var4:
            if (module().lights.get()) {
               light(var4.method_11558(), var4.method_11554(), var4.method_38600());
            }
            break;
         case class_2666 var5:
            log.forget(var5.comp_1726().field_9181, var5.comp_1726().field_9180);
            break;
         case class_2622 var6:
            hit("BLOCK_ENTITY_UPDATE", class_7923.field_41181.method_10221(var6.method_11291()).toString(), var6.method_11293(), 90, 1L);
            break;
         case class_2626 var7:
            block("BLOCK_UPDATE", var7.method_11309(), var7.method_11308());
            break;
         case class_2637 var8:
            var8.method_30621((var0x, var1) -> block("SECTION_UPDATE", var0x, var1));
            break;
         case class_2623 var9:
            hit(
               "BLOCK_EVENT",
               class_7923.field_41175.method_10221(var9.method_11295()) + " event=" + var9.method_11294() + ":" + var9.method_11296(),
               var9.method_11298(),
               75,
               1L
            );
            break;
         case class_2620 var10:
            hit("BLOCK_BREAK", "breaker=" + var10.method_11280() + " progress=" + var10.method_11278(), var10.method_11277(), 70, 1L);
            break;
         case class_2673 var11:
            hit(
               var11.method_11533() ? "GLOBAL_EVENT" : "LEVEL_EVENT",
               "event=" + var11.method_11532() + " data=" + var11.method_11534(),
               var11.method_11531(),
               var11.method_11532() == 1023 ? 80 : 35,
               1L
            );
            break;
         case class_2767 var12:
            hit(
               "SOUND",
               ((class_3414)var12.method_11894().comp_349()).comp_3319().toString(),
               var12.method_11890(),
               var12.method_11889(),
               var12.method_11893(),
               40,
               1L
            );
            break;
         case class_2765 var13:
            entitySignal("ENTITY_SOUND", var13.method_11883(), ((class_3414)var13.method_11882().comp_349()).comp_3319().toString(), 40);
            break;
         case class_2675 var14:
            hit(
               "PARTICLE",
               class_7923.field_41180.method_10221(var14.method_11551().method_10295()) + " count=" + var14.method_11545(),
               var14.method_11544(),
               var14.method_11547(),
               var14.method_11546(),
               15,
               Math.max(1, var14.method_11545())
            );
            break;
         case class_2664 var15:
            hit("EXPLOSION", "explosion center", var15.comp_2883().field_1352, var15.comp_2883().field_1351, var15.comp_2883().field_1350, 65, 1L);
            break;
         case class_2604 var16:
            if (ENTITIES.size() >= 8192) {
               ENTITIES.remove(ENTITIES.keySet().iterator().next());
            }

            e.g var24 = new e.g(
               class_7923.field_41177.method_10221(var16.method_11169()).toString(),
               new class_243(var16.method_11175(), var16.method_11174(), var16.method_11176())
            );
            ENTITIES.put(var16.method_11167(), var24);
            entityHit("ENTITY_SPAWN", var16.method_11167(), var24, var16.method_11169() == class_1299.field_6097 ? 100 : 60);
            break;
         case class_10264 var17:
            e.g var25 = track(var17.comp_3223());
            if (var25 == null) {
               var25 = trackUnknown(var17.comp_3223(), var17.comp_3224().comp_3148());
            }

            var25.position = var17.comp_3224().comp_3148();
            var25.codec.method_43494(var25.position);
            entityHit("ENTITY_POSITION", var17.comp_3223(), var25, var25.type.equals("minecraft:player") ? 100 : 60);
            break;
         case class_2777 var18:
            e.g var26 = track(var18.comp_3237());
            if (var26 != null) {
               var26.position = class_10182.method_63639(
                     new class_10182(var26.position, class_243.field_1353, 0.0F, 0.0F), var18.comp_3238(), var18.comp_3239()
                  )
                  .comp_3148();
               var26.codec.method_43494(var26.position);
               entityHit("ENTITY_TELEPORT", var18.comp_3237(), var26, var26.type.equals("minecraft:player") ? 100 : 60);
            }
            break;
         case class_2684 var19:
            int var27 = ((M1638)var19).uwuclient$probeEntityId();
            e.g var28 = track(var27);
            if (var28 != null && var19.method_22826()) {
               var28.position = var28.codec.method_43489(var19.method_36150(), var19.method_36151(), var19.method_36152());
               var28.codec.method_43494(var28.position);
               entityHit("ENTITY_MOVE", var27, var28, var28.type.equals("minecraft:player") ? 100 : 60);
            }
            break;
         case class_2716 var20:
            var20.method_36548().forEach(var0x -> ENTITIES.remove(var0x));
            break;
         case class_2739 var21:
            entitySignal("ENTITY_DATA", var21.comp_1127(), "metadata fields=" + var21.comp_1128().size(), 55);
            break;
         case class_2744 var22:
            entitySignal("ENTITY_EQUIPMENT", var22.method_11820(), "equipment update", 65);
            break;
         case class_8143 var23:
            entitySignal("DAMAGE", var23.comp_1267(), "damage type=" + var23.comp_1268(), 65);
            var23.comp_1271()
               .ifPresent(var0x -> hit("DAMAGE_SOURCE", "explicit source position", var0x.field_1352, var0x.field_1351, var0x.field_1350, 60, 1L));
            break;
         default:
      }
   }

   private static void block(String var0, class_2338 var1, class_2680 var2) {
      if (var1.method_10264() < 0) {
         hit(var0, class_7923.field_41175.method_10221(var2.method_26204()).toString(), var1, blockScore(var2), 1L);
      }
   }

   private static int blockScore(class_2680 var0) {
      String var1 = class_7923.field_41175.method_10221(var0.method_26204()).method_12832();
      if (var1.contains("spawner")
         || var1.contains("hopper")
         || var1.contains("piston")
         || var1.contains("observer")
         || var1.contains("redstone_wire")
         || var1.contains("repeater")
         || var1.contains("comparator")
         || var1.contains("crafter")) {
         return 80;
      } else if (var0.method_31709()) {
         return 70;
      } else if (!var1.contains("farmland")
         && !var1.contains("wheat")
         && !var1.contains("carrots")
         && !var1.contains("potatoes")
         && !var1.contains("torch")
         && !var1.contains("rail")
         && !var1.contains("ladder")
         && !var1.contains("glass")) {
         return var0.method_26215() ? 1 : 5;
      } else {
         return 50;
      }
   }

   private static void chunk(class_2672 var0) {
      class_2540 var1 = var0.method_38598().method_38586();
      LinkedHashMap<class_2248, e.r> var2 = new LinkedHashMap<>();
      long var3 = 0L;

      for (int var5 = level.method_31607(); var5 < Math.min(0, level.method_31600() + 1); var5 += 16) {
         class_2540 var6 = new class_2540(var1.duplicate());
         int var7 = var6.readUnsignedShort();
         short var8 = var6.readUnsignedByte();
         HashSet<class_2248> var9 = new HashSet();
         if (var8 == 0) {
            var9.add(class_2248.method_9531(var6.method_10816()).method_26204());
         } else if (var8 <= 8) {
            int var10 = var6.method_10816();
            if (var10 < 0 || var10 > 256) {
               throw new IllegalArgumentException("Invalid local palette size " + var10);
            }

            for (int var11 = 0; var11 < var10; var11++) {
               var9.add(class_2248.method_9531(var6.method_10816()).method_26204());
            }
         }

         HashSet var23 = new HashSet();
         int var24 = 0;
         class_2826 var12 = new class_2826(level.method_74142());
         var12.method_12258(var1);

         for (int var13 = 0; var13 < 16 && var5 + var13 < 0; var13++) {
            for (int var14 = 0; var14 < 16; var14++) {
               for (int var15 = 0; var15 < 16; var15++) {
                  class_2680 var16 = var12.method_12254(var15, var13, var14);
                  var23.add(var16.method_26204());
                  if (!var16.method_26215()) {
                     var24++;
                     var3++;
                     e.r var17 = (e.r)var2.get(var16.method_26204());
                     if (var17 == null) {
                        var17 = new e.r(new class_2338((var0.method_11523() << 4) + var15, var5 + var13, (var0.method_11524() << 4) + var14), blockScore(var16));
                        var2.put(var16.method_26204(), var17);
                     }

                     var17.count++;
                     if (var17.score >= 50) {
                        hit(
                           "CHUNK_BLOCK",
                           class_7923.field_41175.method_10221(var16.method_26204()).toString(),
                           new class_2338((var0.method_11523() << 4) + var15, var5 + var13, (var0.method_11524() << 4) + var14),
                           var17.score,
                           1L
                        );
                     }
                  }
               }
            }
         }

         var9.removeAll(var23);

         for (class_2248 var26 : var9) {
            if (!var26.method_9564().method_26215()) {
               hit(
                  "CHUNK_PALETTE_ONLY",
                  class_7923.field_41175.method_10221(var26) + " section=" + Math.floorDiv(var5, 16) + " [unused entry; chunk/section only]",
                  var0.method_11523() << 4,
                  var5,
                  var0.method_11524() << 4,
                  20,
                  1L
               );
            }
         }

         if (var7 != var24) {
            hit(
               "CHUNK_COUNT_MISMATCH",
               "declared=" + var7 + " decoded=" + var24 + " [section only]",
               var0.method_11523() << 4,
               var5,
               var0.method_11524() << 4,
               10,
               1L
            );
         }
      }

      StringBuilder var18 = new StringBuilder();

      for (Entry var20 : var2.entrySet()) {
         e.r var21 = (e.r)var20.getValue();
         String var22 = class_7923.field_41175.method_10221((class_2248)var20.getKey()).toString();
         if (var21.score < 50) {
            hit("CHUNK_BLOCK_SAMPLE", var22, var21.first, var21.score, var21.count);
         }

         if (!var18.isEmpty()) {
            var18.append(';');
         }

         var18.append(var22).append('=').append(var21.count);
      }

      log.chunk(var0.method_11523(), var0.method_11524(), var3, var18.toString(), context());
   }

   private static void light(int var0, int var1, class_6606 var2) {
      e.h var3 = lightLayers("BLOCK_LIGHT", var0, var1, var2.method_38608(), var2.method_38610(), 10);
      lightLayers("SKY_LIGHT", var0, var1, var2.method_38601(), var2.method_38606(), 1);
      int var4 = 0;
      int var5 = 0;
      int var6 = Math.floorDiv(level.method_31607(), 16) - 1;

      for (int var7 = level.method_31607(); var7 < 0; var7 += 16) {
         int var8 = Math.floorDiv(var7, 16) - var6;
         if (!var2.method_38608().get(var8)) {
            if (var2.method_38609().get(var8)) {
               var4++;
            } else {
               var5++;
            }
         }
      }

      log.lightCoverage(var0, var1, var3.arrays(), var3.zeroArrays(), var4, var5, var3.litVoxels(), var3.peak(), context());
   }

   private static e.h lightLayers(String var0, int var1, int var2, BitSet var3, List<byte[]> var4, int var5) {
      int var6 = 0;
      int var7 = Math.floorDiv(level.method_31607(), 16) - 1;
      int var8 = 0;
      int var9 = 0;
      int var10 = 0;
      long var11 = 0L;

      for (int var13 = var3.nextSetBit(0); var13 >= 0; var13 = var3.nextSetBit(var13 + 1)) {
         byte[] var14 = (byte[])var4.get(var6++);
         int var15 = (var7 + var13) * 16;
         if (var15 < 0 && var15 >= level.method_31607()) {
            int var16 = 0;
            int var17 = 0;
            int var18 = -1;

            for (int var19 = 0; var19 < Math.min(4096, var14.length * 2); var19++) {
               int var20 = var14[var19 >> 1] >>> (var19 & 1) * 4 & 15;
               if (var20 > 0) {
                  var16++;
                  var17 = Math.max(var17, var20);
                  if (var18 < 0) {
                     var18 = var19;
                  }
               }
            }

            if (var16 > 0) {
               hit(
                  var0,
                  "max=" + var17 + " section=" + (var7 + var13),
                  (var1 << 4) + (var18 & 15),
                  var15 + (var18 >> 8),
                  (var2 << 4) + (var18 >> 4 & 15),
                  var5,
                  var16
               );
            }

            var8++;
            if (var16 == 0) {
               var9++;
            }

            var11 += var16;
            var10 = Math.max(var10, var17);
         }
      }

      return new e.h(var8, var9, var11, var10);
   }

   private static e.g track(int var0) {
      e.g var1 = ENTITIES.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         class_1297 var2 = level.method_8469(var0);
         if (var2 == null) {
            return null;
         } else {
            var1 = new e.g(class_7923.field_41177.method_10221(var2.method_5864()).toString(), var2.method_43389().method_60933());
            if (ENTITIES.size() < 8192) {
               ENTITIES.put(var0, var1);
            }

            return var1;
         }
      }
   }

   private static e.g trackUnknown(int var0, class_243 var1) {
      e.g var2 = new e.g("unknown", var1);
      if (ENTITIES.size() < 8192) {
         ENTITIES.put(var0, var2);
      }

      return var2;
   }

   private static void entityHit(String var0, int var1, e.g var2, int var3) {
      if (class_310.method_1551().field_1724.method_5628() != var1) {
         hit(var0, var2.type + " id=" + var1, var2.position.field_1352, var2.position.field_1351, var2.position.field_1350, var3, 1L);
      }
   }

   private static void entitySignal(String var0, int var1, String var2, int var3) {
      e.g var4 = track(var1);
      if (var4 != null && class_310.method_1551().field_1724.method_5628() != var1) {
         hit(
            var0,
            var4.type + " id=" + var1 + " " + var2 + " [last packet position]",
            var4.position.field_1352,
            var4.position.field_1351,
            var4.position.field_1350,
            var3,
            1L
         );
      }
   }

   private static void hit(String var0, String var1, class_2338 var2, int var3, long var4) {
      hit(var0, var1, var2.method_10263(), var2.method_10264(), var2.method_10260(), var3, var4);
   }

   private static void hit(String var0, String var1, double var2, double var4, double var6, int var8, long var9) {
      if (var4 < 0.0) {
         log.hit(var0, var1, var2, var4, var6, var8, var9, context());
      }
   }

   private static void mark(String var0) {
      if (log != null) {
         log.mark(Instant.now() + " body=" + context() + " " + var0.substring(0, Math.min(var0.length(), 500)));
      }
   }

   private static Path export(boolean var0) {
      if (log == null) {
         return null;
      } else {
         lastSave = System.currentTimeMillis();
         return z.save(
            directory,
            new z.h(
               3,
               session,
               server,
               dimension,
               lastSave,
               "Received data is not proof of a base or a bypass. Natural terrain, light, particles and fabricated server data can be misleading. Observer is the real player, not the Freecam camera. Historical samples remain after unload; sessions and dimensions are separated. Scores are interest levels, not confidence percentages.",
               log.errors(),
               log.observations(),
               log.evictedHits(),
               log.evictedChunks(),
               log.rejected(),
               log.packets(),
               log.ranked(),
               log.chunks(),
               log.marks(),
               module().chunks.get(),
               module().lights.get(),
               log.route(),
               log.lightCoverage(),
               log.evictedRoute(),
               log.evictedLightCoverage()
            ),
            var0
         );
      }
   }

   private static int command(String var0, String var1) {
      class_310 var2 = class_310.method_1551();
      switch (var0) {
         case "start":
            module().setEnabled(true);
            p.save();
            say(
               module().enabled()
                  ? "v3 recording below Y 0, route and light coverage. /packetprobe top | mark <note> | export | stop"
                  : "Packet Probe is locked; link your uwu client account."
            );
            break;
         case "stop":
            module().setEnabled(false);
            p.save();
            say("Stopped; export queued in uwuclient/packet-probe.");
            break;
         case "clear":
            close();
            if (module().enabled()) {
               start();
            }

            say("Started a fresh session; previous evidence was exported.");
            break;
         case "export":
            Path var5 = export(false);
            say(var5 == null ? "No active capture. /packetprobe start" : "Export queued: " + var5);
            break;
         case "mark":
            mark(var1);
            say(log == null ? "Start a capture first." : "Marked: " + var1);
            break;
         case "top":
            if (log == null) {
               say("No active capture. /packetprobe start");
            } else {
               say("Strongest received signals; score is interest, not proof:");
               log.ranked().stream().limit(15L).forEach(var0x -> say(line(var0x)));
            }
            break;
         default:
            say(
               "Packet Probe v3 "
                  + (module().enabled() ? "ON" : "OFF")
                  + " | "
                  + (log == null ? "no capture" : log.ranked().size() + " signals, " + log.chunks().size() + " chunks, " + log.errors() + " errors")
            );
            if (log != null) {
               say("Server " + server + " | " + dimension + " | " + directory);
            }

            if (!z.lastError.isEmpty()) {
               say("EXPORT ERROR: " + z.lastError);
            }
      }

      return 1;
   }

   private static void say(String var0) {
      class_310.method_1551().field_1705.method_1743().method_1812(class_2561.method_43470("[Packet Probe] " + var0));
   }

   private static String line(b.a var0) {
      return var0.score()
         + " "
         + var0.source()
         + " "
         + var0.detail().replace("minecraft:", "")
         + " @ "
         + var0.x()
         + " "
         + var0.y()
         + " "
         + var0.z()
         + (var0.seenFromAbove() ? " [above]" : " [below]")
         + (var0.unloaded() ? " [history]" : "");
   }

   private static void render(class_332 var0) {
      class_310 var1 = class_310.method_1551();
      if (module().enabled() && module().hud.get() && var1.field_1687 != null && var1.field_1724 != null && !var1.field_1690.field_1842 && log != null) {
         long var2 = System.currentTimeMillis();
         if (var2 - hudAt > 500L || hudAt == 0L) {
            hudAt = var2;
            ArrayList var4 = new ArrayList();
            var4.add(
               "PACKET PROBE v3 Y<0 | body Y="
                  + String.format(Locale.ROOT, "%.1f", var1.field_1724.method_23318())
                  + " cam Y="
                  + String.format(Locale.ROOT, "%.1f", var1.field_1773.method_19418().method_71156().field_1351)
                  + " | "
                  + log.chunks().size()
                  + " chunks | errors="
                  + log.errors()
            );
            var4.add("Interest score; received data does not prove a base/bypass");
            log.ranked().stream().limit((int)module().rows.get().doubleValue()).map(e::line).forEach(var4::add);
            if (log.ranked().isEmpty()) {
               var4.add("No positioned signal below Y 0 received yet.");
            }

            if (!z.lastError.isEmpty()) {
               var4.add("EXPORT ERROR: /packetprobe status");
            }

            hudLines = var4;
         }

         byte var9 = 5;
         int var5 = Math.max(80, var1.method_22683().method_4486() - 10);

         for (String var7 : hudLines) {
            String var8 = var1.field_1772.method_27523(var7, var5 - 6);
            var0.method_25294(3, var9 - 1, Math.min(var5 + 3, var1.field_1772.method_1727(var8) + 9), var9 + 10, -805306368);
            var0.method_51433(var1.field_1772, var8, 6, var9, -1, false);
            var9 += 11;
            if (var9 > var1.method_22683().method_4502() - 20) {
               break;
            }
         }
      }
   }

   public static void verifyLocal() {
      class_310 var0 = class_310.method_1551();
      if (qo.DEV && var0.method_1576() != null && var0.field_1687 != null && var0.field_1724 != null) {
         boolean var1 = dev.uwuclient.x.e.on;

         try {
            module().setEnabled(true);
            close();
            start();
            class_2338 var2 = var0.field_1724.method_24515().method_33096(-17);
            class_2338 var3 = var2.method_33096(0);
            new class_2626(var3, class_2246.field_10201.method_9564()).method_11310(var0.method_1562());
            new class_2626(var2, class_2246.field_10312.method_9564()).method_11310(var0.method_1562());
            require(log.ranked().size() == 1 && log.ranked().getFirst().y() == -17, "main-thread mixin and strict Y filter");
            int var4 = 1999999999;
            new class_2604(
                  var4, UUID.randomUUID(), var2.method_10263(), -20.0, var2.method_10260(), 0.0F, 0.0F, class_1299.field_6097, 0, class_243.field_1353, 0.0
               )
               .method_11178(var0.method_1562());
            new class_2685(var4, (short)4096, (short)-4096, (short)0, false).method_11651(var0.method_1562());
            require(
               log.ranked().getFirst().score() == 100 && log.ranked().stream().anyMatch(var0x -> var0x.source().equals("ENTITY_MOVE") && var0x.y() == -21),
               "raw player spawn and relative move without vanilla entity"
            );
            close();
            start();
            class_1923 var5 = new class_1923(var2);
            class_2818 var6 = new class_2818(var0.field_1687, var5);
            class_2826 var7 = var6.method_38259(var6.method_31602(-17));
            var7.method_16675(1, 15, 1, class_2246.field_10312.method_9564());
            var7.method_16675(2, 15, 1, class_2246.field_10312.method_9564());
            class_3568 var8 = level.method_2935().method_12130();
            dev.uwuclient.x.e.on = false;
            class_2672 var9 = new class_2672(var6, var8, new BitSet(), new BitSet());
            int var10 = var9.method_38598().method_38586().readerIndex();
            receive(var0.method_1562(), var9);
            require(
               log.errors() == 0L && log.ranked().stream().filter(var0x -> var0x.source().equals("CHUNK_BLOCK")).count() == 2L,
               "all interesting raw block positions are retained"
            );
            require(
               log.chunks().getFirst().nonAir() == 2L && var9.method_38598().method_38586().readerIndex() == var10, "raw chunk histogram and unchanged reader"
            );
            close();
            start();
            var7.method_16675(1, 15, 1, class_2246.field_10124.method_9564());
            var7.method_16675(2, 15, 1, class_2246.field_10124.method_9564());
            class_2672 var11 = new class_2672(var6, var8, new BitSet(), new BitSet());
            receive(var0.method_1562(), var11);
            require(
               log.errors() == 0L
                  && log.chunks().getFirst().nonAir() == 0L
                  && log.ranked().stream().anyMatch(var0x -> var0x.source().equals("CHUNK_PALETTE_ONLY")),
               "unused local palette detected without inventing a block position"
            );
            close();
            start();
            dev.uwuclient.x.e.on = true;
            class_2672 var12 = new class_2672(var6, var8, new BitSet(), new BitSet());
            receive(var0.method_1562(), var12);
            require(log.errors() == 0L && log.ranked().isEmpty() && log.chunks().getFirst().nonAir() == 0L, "fully rewritten sections reveal no hidden blocks");
            class_2540 var13 = new class_2540(Unpooled.buffer());

            try {
               BitSet var14 = new BitSet();
               var14.set(Math.floorDiv(-32, 16) - (Math.floorDiv(level.method_31607(), 16) - 1));
               var13.method_33557(new BitSet());
               var13.method_33557(var14);
               var13.method_33557(new BitSet());
               var13.method_33557(new BitSet());
               var13.method_10804(0);
               var13.method_10804(1);
               byte[] var15 = new byte[2048];
               var15[0] = 15;
               var13.method_10813(var15);
               light(var5.field_9181, var5.field_9180, new class_6606(var13, var5.field_9181, var5.field_9180));
               require(
                  log.ranked().size() == 1 && log.ranked().getFirst().source().equals("BLOCK_LIGHT") && log.ranked().getFirst().y() == -32,
                  "light mask offset and packed nibbles"
               );
               b.r var16 = log.lightCoverage().getFirst();
               require(var16.arrays() == 1L && var16.peakLight() == 15 && var16.litVoxels() == 1L, "positive raw light contributes coverage");
               long var17 = var16.omittedSections();
               var13.method_52931();
               BitSet var19 = new BitSet();

               for (int var20 = level.method_31607(); var20 < 0; var20 += 16) {
                  var19.set(Math.floorDiv(var20, 16) - (Math.floorDiv(level.method_31607(), 16) - 1));
               }

               var19.andNot(var14);
               var13.method_33557(new BitSet());
               var13.method_33557(var14);
               var13.method_33557(new BitSet());
               var13.method_33557(var19);
               var13.method_10804(0);
               var13.method_10804(1);
               var13.method_10813(new byte[2048]);
               light(var5.field_9181, var5.field_9180, new class_6606(var13, var5.field_9181, var5.field_9180));
               var16 = log.lightCoverage().getFirst();
               require(
                  var16.arrays() == 2L
                     && var16.zeroArrays() == 1L
                     && var16.emptySections() == var19.cardinality()
                     && var16.omittedSections() == var17
                     && log.ranked().size() == 1,
                  "zero array and explicit empty masks recorded without false positives"
               );
               var13.method_52931();

               for (int var30 = 0; var30 < 4; var30++) {
                  var13.method_33557(new BitSet());
               }

               var13.method_10804(0);
               var13.method_10804(0);
               light(var5.field_9181, var5.field_9180, new class_6606(var13, var5.field_9181, var5.field_9180));
               require(
                  log.lightCoverage().getFirst().omittedSections() == var17 + var19.cardinality() + 1L,
                  "omitted below-zero sections are counted separately from empty sections"
               );
            } finally {
               var13.release();
            }

            mark("LOCAL VERIFICATION PASSED; synthetic data, not a Donut SMP capture");
            export(false);
            qo.LOGGER.info("[packet probe] ALL LOCAL INTEGRATION CHECKS PASSED: {}", directory);
            say("Local integration checks passed (synthetic data). " + directory);
         } finally {
            dev.uwuclient.x.e.on = var1;
         }
      } else {
         throw new IllegalStateException("Packet Probe verification requires a local development world");
      }
   }

   private static void require(boolean var0, String var1) {
      if (!var0) {
         throw new AssertionError("Packet Probe: " + var1);
      }
   }

   private static final class g {
      final String type;
      final class_7422 codec = new class_7422();
      class_243 position;

      g(String var1, class_243 var2) {
         this.type = var1;
         this.position = var2;
         this.codec.method_43494(var2);
      }
   }

   private record h(int arrays, int zeroArrays, long litVoxels, int peak) {
   }

   private static final class r {
      long count;
      final class_2338 first;
      final int score;

      r(class_2338 var1, int var2) {
         this.first = var1;
         this.score = var2;
      }
   }
}