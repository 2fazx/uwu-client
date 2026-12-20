package dev.uwuclient.ob;

import com.google.gson.GsonBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.d;
import dev.uwuclient.q.b;
import dev.uwuclient.q.s;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2540;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2622;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_2666;
import net.minecraft.class_2672;
import net.minecraft.class_2676;
import net.minecraft.class_2680;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6606;
import net.minecraft.class_746;
import net.minecraft.class_7923;

public final class f {
   static final int MAX_CHUNKS = 2048;
   static final int MAX_MARKS = 64;
   static final Map<Long, f.o> CHUNKS = new LinkedHashMap<>();
   private static final Map<class_2248, Boolean> CONSTRUCTION = new IdentityHashMap<>();
   private static final dev.uwuclient.q.x BUILDS = new dev.uwuclient.q.x("Bypass received blocks");
   private static final dev.uwuclient.q.x LEGACY = new dev.uwuclient.q.x("Bypass sky payload");
   static class_638 level;
   static long packets;
   static long errors;
   private static int ceiling;
   private static int ticks;
   private static long lastAlert;

   private f() {
   }

   static q module() {
      return y.BYPASS;
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(f::tick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> reset());
      HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, qo.id("bypass"), (var0, var1) -> render(var0));
      ClientCommandRegistrationCallback.EVENT
         .register(
            (ClientCommandRegistrationCallback)(var0, var1) -> var0.register(
               (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)ClientCommandManager.literal(
                                    "bypass"
                                 )
                                 .executes(var0x -> command("status")))
                              .then(ClientCommandManager.literal("status").executes(var0x -> command("status"))))
                           .then(ClientCommandManager.literal("start").executes(var0x -> command("start"))))
                        .then(ClientCommandManager.literal("stop").executes(var0x -> command("stop"))))
                     .then(ClientCommandManager.literal("clear").executes(var0x -> command("clear"))))
                  .then(ClientCommandManager.literal("report").executes(var0x -> command("report")))
            )
         );
   }

   static void reset() {
      CHUNKS.clear();
      level = null;
      lastAlert = 0L;
      errors = 0L;
      packets = 0L;
      ticks = 0;
      BUILDS.clear();
      LEGACY.clear();
   }

   private static void context(class_310 var0) {
      if (level != var0.field_1687 || ceiling != module().ceiling.intValue()) {
         reset();
         level = var0.field_1687;
         ceiling = module().ceiling.intValue();
      }
   }

   public static void receive(class_634 var0, class_2596<?> var1) {
      class_310 var2 = class_310.method_1551();
      if (module().enabled() && var2.method_18854() && var2.method_1562() == var0 && var2.field_1687 != null && var2.field_1724 != null) {
         context(var2);

         try {
            switch (var1) {
               case class_2672 var5:
                  if (!inRange(var5.method_11523(), var5.method_11524())) {
                     return;
                  }

                  packets++;
                  long var14 = class_1923.method_8331(var5.method_11523(), var5.method_11524());
                  CHUNKS.remove(var14);
                  f.o var16 = new f.o(var5.method_11523(), var5.method_11524(), level);
                  readBlocks(var5, var16);
                  var5.method_38598()
                     .method_38587(var5.method_11523(), var5.method_11524())
                     .accept((var1x, var2x, var3) -> entity(var16, var1x, class_7923.field_41181.method_10221(var2x).toString()));
                  readLight(var5.method_38599(), var16);
                  CHUNKS.put(var14, var16);
                  trim();
                  break;
               case class_2676 var6:
                  if (!inRange(var6.method_11558(), var6.method_11554())) {
                     return;
                  }

                  packets++;
                  f.o var15 = CHUNKS.computeIfAbsent(
                     class_1923.method_8331(var6.method_11558(), var6.method_11554()), var1x -> new f.o(var6.method_11558(), var6.method_11554(), level)
                  );
                  readLight(var6.method_38600(), var15);
                  trim();
                  break;
               case class_2626 var7:
                  packets++;
                  update(var7.method_11309(), var7.method_11308());
                  break;
               case class_2637 var8:
                  packets++;
                  var8.method_30621(f::update);
                  break;
               case class_2622 var9:
                  class_2338 var17 = var9.method_11293();
                  String var11 = class_7923.field_41181.method_10221(var9.method_11291()).toString();
                  if (var17.method_10264() < ceiling
                     && var17.method_10264() >= level.method_31607()
                     && inRange(var17.method_10263() >> 4, var17.method_10260() >> 4)
                     && B0.m82(var11)) {
                     packets++;
                     f.o var12 = CHUNKS.computeIfAbsent(
                        class_1923.method_8331(var17.method_10263() >> 4, var17.method_10260() >> 4),
                        var1x -> new f.o(var17.method_10263() >> 4, var17.method_10260() >> 4, level)
                     );
                     entity(var12, var17, var11);
                     trim();
                  }
                  break;
               case class_2666 var10:
                  CHUNKS.remove(var10.comp_1726().method_8324());
                  break;
               default:
            }
         } catch (RuntimeException var13) {
            if (++errors == 1L) {
               qo.LOGGER.warn("Bypass could not inspect an incoming packet; vanilla handling continues", var13);
            }
         }
      }
   }

   private static boolean inRange(int var0, int var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      return var2 != null
         && Math.abs((long)var0 - var2.method_31476().field_9181) <= module().range.intValue()
         && Math.abs((long)var1 - var2.method_31476().field_9180) <= module().range.intValue();
   }

   private static void trim() {
      while (CHUNKS.size() > 2048) {
         CHUNKS.remove(CHUNKS.keySet().iterator().next());
      }
   }

   private static boolean construction(class_2680 var0) {
      return CONSTRUCTION.computeIfAbsent(var0.method_26204(), var0x -> B0.m82(class_7923.field_41175.method_10221(var0x).toString()));
   }

   private static void readBlocks(class_2672 var0, f.o var1) {
      class_2540 var2 = var0.method_38598().method_38586();

      for (int var3 = level.method_31607(); var3 < Math.min(ceiling, level.method_31600() + 1); var3 += 16) {
         class_2826 var4 = new class_2826(level.method_74142());
         var4.method_12258(var2);
         var1.sections++;
         int[] var5 = new int[]{0};
         boolean[] var6 = new boolean[]{false};
         var4.method_12265().method_21732((var2x, var3x) -> {
            if (var3x > 0) {
               if (var2x.method_27852(class_2246.field_28888)) {
                  var5[0] += var3x;
               }

               if (construction(var2x)) {
                  var6[0] = true;
               }
            }
         });
         if (var5[0] == 4096) {
            var1.uniformDeepslate++;
         }

         if (var6[0] && var1.marks.size() < 64) {
            for (int var7 = 0; var7 < 16; var7++) {
               for (int var8 = 0; var8 < 16; var8++) {
                  for (int var9 = 0; var9 < 16; var9++) {
                     class_2680 var10 = var4.method_12254(var9, var7, var8);
                     if (construction(var10) && var1.marks.size() < 64) {
                        var1.marks
                           .put(
                              class_2338.method_10064((var1.x << 4) + var9, var3 + var7, (var1.z << 4) + var8),
                              class_7923.field_41175.method_10221(var10.method_26204()).toString()
                           );
                     }
                  }
               }
            }
         }
      }
   }

   private static void readLight(class_6606 var0, f.o var1) {
      var1.sky.apply(var0.method_38601(), var0.method_38604(), var0.method_38606());
      var1.block.apply(var0.method_38608(), var0.method_38609(), var0.method_38610());
   }

   private static void entity(f.o var0, class_2338 var1, String var2) {
      if (var1.method_10264() < ceiling
         && var1.method_10264() >= level.method_31607()
         && var1.method_10263() >> 4 == var0.x
         && var1.method_10260() >> 4 == var0.z
         && B0.m82(var2)
         && (var0.marks.containsKey(var1.method_10063()) || var0.marks.size() < 64)) {
         var0.marks.put(var1.method_10063(), "block_entity:" + var2);
      }
   }

   private static void update(class_2338 var0, class_2680 var1) {
      if (var0.method_10264() < ceiling && var0.method_10264() >= level.method_31607() && inRange(var0.method_10263() >> 4, var0.method_10260() >> 4)) {
         long var2 = class_1923.method_8331(var0.method_10263() >> 4, var0.method_10260() >> 4);
         f.o var4 = CHUNKS.get(var2);
         if (var4 != null || construction(var1)) {
            if (var4 == null) {
               var4 = new f.o(var0.method_10263() >> 4, var0.method_10260() >> 4, level);
               CHUNKS.put(var2, var4);
               trim();
            }

            var4.sections = var4.uniformDeepslate = 0;
            if (!construction(var1)) {
               var4.marks.remove(var0.method_10063());
            } else if (var4.marks.containsKey(var0.method_10063()) || var4.marks.size() < 64) {
               var4.marks.put(var0.method_10063(), class_7923.field_41175.method_10221(var1.method_26204()).toString());
            }
         }
      }
   }

   private static void tick(class_310 var0) {
      if (module().enabled() && var0.field_1687 != null && var0.field_1724 != null) {
         context(var0);
         if (++ticks % 10 == 0) {
            CHUNKS.values().removeIf(var0x -> !inRange(var0x.x, var0x.z));
            ArrayList<s.t> var1 = new ArrayList<>();
            ArrayList<s.t> var2 = new ArrayList<>();
            ArrayList<Long> var3 = new ArrayList<>();

            for (f.o var5 : CHUNKS.values()) {
               s.t var6 = new s.t(var5.x, var5.z, var5.x, var5.z);
               if (module().builds.get() && !var5.marks.isEmpty()) {
                  var1.add(var6);
                  if (var3.size() < 2048) {
                     var3.addAll(var5.marks.keySet().stream().limit(2048 - var3.size()).toList());
                  }

                  if (!var5.announced) {
                     var5.announced = true;
                     long var7 = System.currentTimeMillis();
                     if (module().alerts.get() && var7 - lastAlert > 3000L) {
                        lastAlert = var7;
                        d.push("Bypass", "Received construction blocks · " + ((var5.x << 4) + 8) + " " + ((var5.z << 4) + 8), "scan-search", true);
                     }
                  }
               } else if (module().legacy.get() && var5.legacy()) {
                  var2.add(var6);
               }
            }

            style(BUILDS.style(), module().color.argb(), "Received construction blocks");
            style(LEGACY.style(), 16765500, "Zero skylight payload");
            BUILDS.show(var1);
            BUILDS.markers(var3.stream().mapToLong(Long::longValue).toArray());
            LEGACY.show(var2);
         }
      } else {
         if (level != null) {
            reset();
         }
      }
   }

   private static void style(b var0, int var1, String var2) {
      var0.palette(var1, var1, var1);
      var0.mode = b.d.TERRAIN;
      var0.title = var2;
      var0.icon = "scan-search";
      var0.labels = module().labels.get();
      var0.fill = 0.2F;
      var0.throughWalls = true;
   }

   static String status() {
      long var0 = CHUNKS.values().stream().filter(var0x -> !var0x.marks.isEmpty()).count();
      long var2 = CHUNKS.values().stream().filter(f.o::legacy).count();
      return CHUNKS.size() + " chunks | " + var0 + " construction | " + var2 + " sky signals | " + errors + " errors";
   }

   private static void render(class_332 var0) {
      class_310 var1 = class_310.method_1551();
      if (module().enabled() && module().status.get() && var1.field_1687 != null && var1.field_1724 != null && !var1.field_1690.field_1842) {
         String var2 = CHUNKS.isEmpty()
            ? "Waiting for chunk data; move into newly received chunks"
            : (
               CHUNKS.values().stream().anyMatch(var0x -> module().builds.get() && !var0x.marks.isEmpty() || module().legacy.get() && var0x.legacy())
                  ? "Only received signals are marked; structures may be natural"
                  : "No matching signal received; hidden terrain cannot be recovered"
            );
         byte var3 = 5;

         for (String var5 : List.of("Bypass | " + status(), var2)) {
            String var6 = var1.field_1772.method_27523(var5, var1.method_22683().method_4486() - 14);
            var0.method_25294(3, var3 - 1, var1.field_1772.method_1727(var6) + 9, var3 + 10, -805306368);
            var0.method_51433(var1.field_1772, var6, 6, var3, -1, false);
            var3 += 11;
         }
      }
   }

   private static int command(String var0) {
      switch (var0) {
         case "start":
            module().setEnabled(true);
            break;
         case "stop":
            module().setEnabled(false);
            break;
         case "clear":
            reset();
            break;
         case "report":
            try {
               say("Report: " + report());
            } catch (IOException var4) {
               say("Could not save report: " + var4.getMessage());
            }
      }

      say((module().enabled() ? "ON | " : "OFF | ") + status());
      return 1;
   }

   private static void say(String var0) {
      class_310.method_1551().field_1705.method_1743().method_1812(class_2561.method_43470("[Bypass] " + var0));
   }

   static Path report() throws IOException {
      ArrayList var0 = new ArrayList();

      for (f.o var2 : CHUNKS.values()) {
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();

         for (int var5 = 0; var5 < level.method_32890(); var5++) {
            int var6 = (var2.minSection + var5) * 16;
            if (var6 >= ceiling) {
               break;
            }

            var3.add(var6 + ":" + var2.sky.get(var5 + 1));
            var4.add(var6 + ":" + var2.block.get(var5 + 1));
         }

         List var8 = var2.marks
            .entrySet()
            .stream()
            .map(
               var0x -> new f.z(
                  class_2338.method_10061(var0x.getKey()), class_2338.method_10071(var0x.getKey()), class_2338.method_10083(var0x.getKey()), var0x.getValue()
               )
            )
            .toList();
         var0.add(new f.k(var2.x, var2.z, var2.sections, var2.uniformDeepslate, var3, var4, var8));
      }

      Path var7 = class_310.method_1551().field_1697.toPath().resolve("uwuclient/bypass/last-report.json");
      Files.createDirectories(var7.getParent());
      Files.writeString(
         var7,
         new GsonBuilder()
            .setPrettyPrinting()
            .create()
            .toJson(
               new f.x(
                  level == null ? "none" : level.method_27983().method_29177().toString(),
                  ceiling,
                  packets,
                  errors,
                  "Received blocks may be natural or fabricated. A zero sky payload is an encoding observation, not proof of a base. UNKNOWN means no data received. Omitted delta sections retain their previous state. No hidden data is reconstructed.",
                  var0
               )
            )
      );
      return var7;
   }

   private record k(int x, int z, int decodedSections, int uniformDeepslateSections, List<String> sky, List<String> block, List<f.z> receivedBlocks) {
   }

   static final class o {
      final int x;
      final int z;
      final int minSection;
      final g sky;
      final g block;
      final Map<Long, String> marks = new LinkedHashMap<>();
      int sections;
      int uniformDeepslate;
      boolean announced;

      o(int var1, int var2, class_638 var3) {
         this.x = var1;
         this.z = var2;
         this.minSection = Math.floorDiv(var3.method_31607(), 16);
         this.sky = new g(var3.method_32890() + 2);
         this.block = new g(var3.method_32890() + 2);
      }

      boolean legacy() {
         for (int var1 = 0; var1 < f.level.method_32890(); var1++) {
            if ((this.minSection + var1) * 16 < f.ceiling && this.sky.get(var1 + 1) == g.n.ZERO_PAYLOAD) {
               return true;
            }
         }

         return false;
      }
   }

   private record x(String dimension, int ceiling, long packets, long errors, String interpretation, List<f.k> chunks) {
   }

   private record z(int x, int y, int z, String source) {
   }
}
