package dev.uwuclient.packages.client.ok;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ok.d;
import dev.uwuclient.ok.o;
import dev.uwuclient.ok.p;
import dev.uwuclient.packages.client.qs.xk;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1132;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_642;
import net.minecraft.class_746;

public final class w {
   private static final Gson GSON = new GsonBuilder().disableHtmlEscaping().create();
   private static final long SAVE_INTERVAL = 60000000000L;
   private static final double IDLE = 300.0;
   private static final float YOURS = 5.0F;
   private static final double JUMP = 12.0;
   private static final double SPACING = 2.0;
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client Profile IO");
      var1.setDaemon(true);
      return var1;
   });
   private static d data;
   private static UUID owner;
   private static d demo;
   private static boolean dirty;
   private static long savedAt;
   private static long saves;
   private static long written;
   private static d.z session;
   private static o journey;
   private static d.p place;
   private static LocalDate today = LocalDate.now();
   private static long lastNanos;
   private static class_243 last;
   private static String lastDimension;
   private static float lastYaw;
   private static float lastPitch;
   private static long activeAt;
   private static boolean jump = true;
   private static float pointX;
   private static float pointZ;
   private static long pointAt;
   private static final Int2FloatOpenHashMap HITS = new Int2FloatOpenHashMap();
   private static final long EPOCH = System.nanoTime();
   private static final double[] SPEED_X = new double[21];
   private static final double[] SPEED_Z = new double[21];
   private static final long[] SPEED_T = new long[21];
   private static int speedIndex;
   private static int speedRun;

   private w() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(w::tick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> var1.execute(w::endSession));
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> {
         endSession();
         save(true);
      });
   }

   public static d data() {
      return demo != null ? demo : load(class_310.method_1551());
   }

   public static d.z live() {
      return demo != null ? q.live(demo) : session;
   }

   public static o journey() {
      d var0 = data();
      return demo == null && journey != null && journey.length() >= 12.0 ? journey : var0.journey;
   }

   public static boolean journeyLive() {
      return demo != null ? true : journey != null && journey.length() >= 12.0;
   }

   public static LocalDate today() {
      return demo != null ? q.today() : LocalDate.now();
   }

   public static void setDemo(boolean var0) {
      demo = var0 ? q.create() : null;
   }

   public static boolean demo() {
      return demo != null;
   }

   private static boolean tracking() {
      return y.PROFILE.track.enabled();
   }

   public static void onBlockBroken() {
      if (session != null && tracking()) {
         data().day(today).broken++;
         session.totals.broken++;
         dirty = true;
      }
   }

   public static void onBlockPlaced() {
      if (session != null && tracking()) {
         data().day(today).placed++;
         session.totals.placed++;
         dirty = true;
      }
   }

   public static void onDamage(class_1297 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      if (session != null && var0 != null && var2.field_1724 != null && var1 == var2.field_1724.method_5628() && var0 != var2.field_1724) {
         if (var0 instanceof class_1309 && tracking()) {
            data().day(today).hits++;
            session.totals.hits++;
            HITS.put(var0.method_5628(), seconds());
            dirty = true;
         }
      }
   }

   public static void onEntityEvent(class_1297 var0, byte var1) {
      class_310 var2 = class_310.method_1551();
      if (var1 == 3 && session != null && var0 instanceof class_1309 var3 && var3 != var2.field_1724 && HITS.containsKey(var3.method_5628())) {
         float var4 = HITS.remove(var3.method_5628());
         if (!(seconds() - var4 > 5.0F) && tracking()) {
            p var5 = data().day(today);
            if (var3 instanceof class_1657) {
               var5.kills++;
               session.totals.kills++;
            } else {
               var5.mobKills++;
               session.totals.mobKills++;
            }

            if (journey != null && var2.field_1687 != null && y.PROFILE.journey.enabled()) {
               journey.mark("kill", dimension(var2), (float)var3.method_23317(), (float)var3.method_23321(), sessionSeconds());
            }

            dirty = true;
         }
      }
   }

   public static void onDeath() {
      class_310 var0 = class_310.method_1551();
      if (session != null && var0.field_1724 != null && tracking()) {
         data().day(today).deaths++;
         session.totals.deaths++;
         if (journey != null && var0.field_1687 != null && y.PROFILE.journey.enabled()) {
            journey.mark("death", dimension(var0), (float)var0.field_1724.method_23317(), (float)var0.field_1724.method_23321(), sessionSeconds());
         }

         jump = true;
         dirty = true;
      }
   }

   public static void onChat() {
      activeAt = System.nanoTime();
      if (session != null && tracking()) {
         data().day(today).chat++;
         session.totals.chat++;
         dirty = true;
      }
   }

   private static void tick(class_310 var0) {
      class_746 var1 = var0.field_1724;
      if (var1 != null && var0.field_1687 != null) {
         d var2 = load(var0);
         long var3 = System.nanoTime();
         if (session == null) {
            begin(var0, var2, var3);
         }

         float var5 = (float)Math.min(0.25, (var3 - lastNanos) / 1.0E9);
         lastNanos = var3;
         today = LocalDate.now();
         boolean var6 = var0.method_1493();
         class_243 var7 = var1.method_73189();
         String var8 = dimension(var0);
         float var9 = var1.method_36454();
         float var10 = var1.method_36455();
         boolean var11 = last != null && var8.equals(lastDimension);
         if (var11 && (var7.method_1025(last) > 1.0E-4 || Math.abs(var9 - lastYaw) > 0.05F || Math.abs(var10 - lastPitch) > 0.05F)) {
            activeAt = var3;
         }

         p var12 = var2.day(today);
         if (tracking() && !var6 && (y.PROFILE.idle.enabled() || (var3 - activeAt) / 1.0E9 < 300.0)) {
            var12.play += var5;
            session.totals.play += var5;
            if (place != null) {
               place.play += var5;
               place.last = System.currentTimeMillis();
            }

            dirty = true;
         }

         double var13 = var11 ? var7.field_1352 - last.field_1352 : 0.0;
         double var15 = var11 ? var7.field_1350 - last.field_1350 : 0.0;
         double var17 = Math.sqrt(var13 * var13 + var15 * var15);
         if (!var11 || var17 >= 12.0) {
            jump = true;
            speedRun = 0;
         } else if (var17 > 0.001 && !var6 && tracking()) {
            travel(var1, var17, var12);
            travel(var1, var17, session.totals);
         }

         topSpeed(var2, var7, var3, var11 && var17 < 12.0);
         record(var0, var7, var8);
         last = var7;
         lastDimension = var8;
         lastYaw = var9;
         lastPitch = var10;
         if (dirty && var3 - savedAt > 60000000000L) {
            save(false);
         }
      } else {
         if (session != null) {
            endSession();
         }
      }
   }

   private static void travel(class_746 var0, double var1, p var3) {
      if (xk.mounted() || var0.method_5765()) {
         var3.ride += var1;
      } else if (var0.method_6128()) {
         var3.glide += var1;
      } else if (var0.method_31549().field_7479) {
         var3.fly += var1;
      } else if (var0.method_5681() || var0.method_5869()) {
         var3.swim += var1;
      } else if (var0.method_5624()) {
         var3.sprint += var1;
      } else {
         var3.foot += var1;
      }
   }

   private static void topSpeed(d var0, class_243 var1, long var2, boolean var4) {
      speedRun = var4 ? speedRun + 1 : 0;
      speedIndex = (speedIndex + 1) % SPEED_X.length;
      SPEED_X[speedIndex] = var1.field_1352;
      SPEED_Z[speedIndex] = var1.field_1350;
      SPEED_T[speedIndex] = var2;
      if (speedRun >= SPEED_X.length - 1 && tracking()) {
         int var5 = (speedIndex + 1) % SPEED_X.length;
         double var6 = (var2 - SPEED_T[var5]) / 1.0E9;
         if (var6 > 0.5) {
            double var8 = Math.hypot(var1.field_1352 - SPEED_X[var5], var1.field_1350 - SPEED_Z[var5]) / var6;
            if (var8 < 120.0 && var8 > var0.topSpeed) {
               var0.topSpeed = var8;
               dirty = true;
            }
         }
      }
   }

   private static void record(class_310 var0, class_243 var1, String var2) {
      if (journey != null && y.PROFILE.journey.enabled() && tracking()) {
         float var3 = (float)var1.field_1352;
         float var4 = (float)var1.field_1350;
         double var5 = var3 - pointX;
         double var7 = var4 - pointZ;
         double var9 = var5 * var5 + var7 * var7;
         long var11 = System.nanoTime();
         if (jump || var9 > 4.0 || var9 > 0.2 && var11 - pointAt > 5000000000L) {
            journey.add(var2, var3, var4, sessionSeconds(), jump);
            jump = false;
            pointX = var3;
            pointZ = var4;
            pointAt = var11;
         }
      }
   }

   private static void begin(class_310 var0, d var1, long var2) {
      class_1132 var6 = var0.method_1576();
      class_642 var7 = var0.method_1558();
      String var4;
      String var5;
      if (var6 != null) {
         var5 = var6.method_27728().method_150();
         var4 = "world:" + var5;
      } else if (var7 != null) {
         boolean var8 = var7.field_3752 != null && !var7.field_3752.isBlank() && !var7.field_3752.equals("Minecraft Server");
         var5 = var8 ? var7.field_3752 : var7.field_3761;
         var4 = "server:" + var7.field_3761.toLowerCase(Locale.ROOT);
      } else {
         var5 = "Minecraft";
         var4 = "other";
      }

      long var10 = System.currentTimeMillis();
      session = new d.z(var10, var5, new p());
      journey = new o(var10, var5);
      place = var1.place(var4, var5);
      lastNanos = var2;
      activeAt = var2;
      last = null;
      lastDimension = null;
      jump = true;
      speedRun = 0;
      HITS.clear();
      if (var1.since == null) {
         var1.since = LocalDate.now();
      }
   }

   private static void endSession() {
      d.z var0 = session;
      if (var0 != null) {
         d var1 = data;
         if (var1 != null) {
            if (var0.totals.play >= 10.0) {
               var1.addSession(var0);
            }

            if (journey != null && journey.length() >= 24.0) {
               var1.journey = journey;
            }

            dirty = true;
            save(false);
            n.soon();
         }

         session = null;
         journey = null;
         place = null;
         last = null;
         HITS.clear();
      }
   }

   private static String dimension(class_310 var0) {
      return var0.field_1687 == null ? "" : var0.field_1687.method_27983().method_29177().toString();
   }

   private static int sessionSeconds() {
      return session == null ? 0 : (int)((System.currentTimeMillis() - session.start) / 1000L);
   }

   private static float seconds() {
      return (float)(System.nanoTime() - EPOCH) / 1.0E9F;
   }

   private static Path file(UUID var0) {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("profile").resolve(var0 + ".json");
   }

   private static d load(class_310 var0) {
      UUID var1 = var0.method_1548().method_44717();
      if (data != null && var1.equals(owner)) {
         return data;
      } else {
         if (data != null && dirty) {
            save(true);
         }

         d var2 = null;
         Path var3 = file(var1);
         if (Files.isRegularFile(var3)) {
            try (BufferedReader var4 = Files.newBufferedReader(var3, StandardCharsets.UTF_8)) {
               var2 = d.load(JsonParser.parseReader(var4).getAsJsonObject());
            } catch (Exception var10) {
               qo.LOGGER.error("Could not read the profile {}, starting a new one", var3, var10);

               try {
                  Files.copy(var3, var3.resolveSibling(var1 + ".broken.json"), StandardCopyOption.REPLACE_EXISTING);
               } catch (IOException var7) {
               }
            }
         }

         if (var2 == null) {
            var2 = new d();
            var2.since = LocalDate.now();
         }

         var2.name = var0.method_1548().method_1676();
         data = var2;
         owner = var1;
         dirty = false;
         savedAt = System.nanoTime();
         if (!var2.imported) {
            importWorlds(var0, var2, var1);
         }

         return var2;
      }
   }

   private static void importWorlds(class_310 var0, d var1, UUID var2) {
      Path var3 = var0.method_1586().method_19636();
      CompletableFuture.<v.q>supplyAsync(() -> v.scan(var3, var2), IO).thenAcceptAsync(var1x -> {
         if (data == var1 && !var1.imported) {
            var1.baseline.add(var1x.totals());
            var1.importedWorlds = var1x.worlds();
            var1.imported = true;
            dirty = true;
            save(false);
            if (var1x.worlds() > 0) {
               qo.LOGGER.info("Profile: imported the statistics of {} singleplayer world(s)", var1x.worlds());
            }
         }
      }, var0);
   }

   private static void save(boolean var0) {
      d var1 = data;
      UUID var2 = owner;
      if (var1 != null && var2 != null && (demo == null || var1 != demo)) {
         JsonObject var3 = var1.save();
         String var4 = GSON.toJson(var3);
         dirty = false;
         savedAt = System.nanoTime();
         long var5 = ++saves;
         Runnable var7 = () -> write(file(var2), var4, var5);
         if (var0) {
            var7.run();
         } else {
            IO.execute(var7);
         }
      }
   }

   private static synchronized void write(Path var0, String var1, long var2) {
      if (var2 >= written) {
         written = var2;

         try {
            Files.createDirectories(var0.getParent());
            Path var4 = var0.resolveSibling(var0.getFileName() + ".tmp");

            try (BufferedWriter var5 = Files.newBufferedWriter(var4, StandardCharsets.UTF_8)) {
               var5.write(var1);
            }

            try {
               Files.move(var4, var0, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            } catch (AtomicMoveNotSupportedException var9) {
               Files.move(var4, var0, StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (IOException var11) {
            qo.LOGGER.error("Could not save the profile {}", var0, var11);
         }
      }
   }

}
