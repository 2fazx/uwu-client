package dev.uwuclient.ol;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1420;
import dev.uwuclient.o.d;
import it.unimi.dsi.fastutil.longs.Long2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.longs.Long2IntMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectBidirectionalIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.OptionalLong;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.class_1132;
import net.minecraft.class_1923;
import net.minecraft.class_1937;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_2806;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3754;
import net.minecraft.class_4184;
import net.minecraft.class_4543;
import net.minecraft.class_5284;
import net.minecraft.class_638;
import org.joml.Matrix4fc;

public final class l {
   private static final long BUDGET = 700000L;
   private static final int LATER = 12;
   private static final int SAMPLES = 64;
   private static final int FEWEST = 24;
   private static e worker;
   private static class_638 level;
   private static e.k asked;
   private static boolean demanded;
   private static int ticks;
   private static final Long2IntLinkedOpenHashMap DUE = new Long2IntLinkedOpenHashMap();
   private static final LongOpenHashSet TAKEN = new LongOpenHashSet();
   private static final LongOpenHashSet NOTED = new LongOpenHashSet();
   private static String seedText = "";
   private static Long seed;
   private static long seedHash;
   private static e.w trust = e.w.CHECK;
   private static boolean sampled;
   private static boolean told;
   private static int samplingSince;
   private static int sampledX;
   private static int sampledZ;
   private static final LongOpenHashSet SAMPLED = new LongOpenHashSet();
   private static int[] samples = new int[192];
   private static int sampleCount;
   private static List<m.b> caves = List.of();
   private static List<a.r> tunnels = List.of();
   private static List<f.m> rooms = List.of();
   private static e.g verdict = e.g.NONE;
   private static int known;
   private static int wanted;
   private static boolean whole;
   private static final List<double[]> ALERTED = new ArrayList<>();
   private static int alertAt;
   private static final r FRAME = new r();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float partialTick;
   private static float projectionY = 1.0F;
   private static boolean framed;
   private static boolean shaders;
   private static boolean uploaded;
   private static long lastFrame;
   private static double clock;
   private static float shown;
   private static float day;
   private static String lastError;
   private static boolean timing;
   private static boolean pretend;
   private static boolean donut;
   private static GpuQuery query;
   private static double timingMillis;
   private static long tickNanos;
   private static long tickMost;
   private static int tickCount;
   private static int timingFrames;

   private l() {
   }

   public static void init() {
      ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1) -> {
         if (worker != null) {
            DUE.put(var1.method_12004().method_8324(), ticks + 2);
         }
      });
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> {
         long var2 = var1.method_12004().method_8324();
         DUE.remove(var2);
         TAKEN.remove(var2);
         if (NOTED.remove(var2) && worker != null) {
            worker.gone(var2);
         }
      });
      ClientTickEvents.END_CLIENT_TICK.register(l::tick);
   }

   private static b module() {
      return dev.uwuclient.eb.y.CAVE_ANALYZER;
   }

   static void disabled() {
      stop();
   }

   private static void stop() {
      if (worker != null) {
         worker.stop();
         worker = null;
      }

      asked = null;
      level = null;
      DUE.clear();
      TAKEN.clear();
      NOTED.clear();
      resample();
      seedText = "";
      seed = null;
      trust = e.w.CHECK;
      caves = List.of();
      tunnels = List.of();
      rooms = List.of();
      verdict = e.g.NONE;
      x.forget();
      uploaded = false;
   }

   private static void tick(class_310 var0) {
      ticks++;
      b var1 = module();
      class_638 var2 = var0.field_1687;
      if ((var1.enabled() || demanded) && var2 != null && var0.field_1724 != null) {
         if (var2 != level) {
            stop();
            level = var2;
            told = false;
            ALERTED.clear();
            worker = new e();
            worker.start();
         }

         long var3 = System.nanoTime();
         worker.tick(ticks, p.limit());
         boolean var5 = var2.method_27983() == class_1937.field_25179;
         findSeed(var0, var2, var5);
         int var6 = var0.field_1724.method_31476().field_9181;
         int var7 = var0.field_1724.method_31476().field_9180;
         int var8 = var1.range.intValue();
         boolean var9 = var1.enabled() && (var1.light.enabled() || !var1.labels.is("Off"));
         e.k var10 = new e.k(
            var6,
            var7,
            var8,
            seed,
            trust,
            var1.source.is("Seed"),
            var5 && var9,
            var1.tunnels.enabled() || demanded,
            var1.narrow.enabled(),
            var1.rooms.enabled() || demanded,
            var1.shortest.get()
         );
         if (!var10.equals(asked)) {
            asked = var10;
            worker.ask(var10);
         }

         boolean var11 = var1.source.is("Seed") && seed != null && (trust != e.w.CHECK || verdict != e.g.WRONG);
         copies(var2, var6, var7, var11 ? 8 : Math.max(8, var8 + 1), Math.max(8, var8 + 2));
         e.n var12 = worker.result();
         if (var12 != null) {
            take(var12);
         }

         if (var1.enabled() && var1.alerts.enabled() && whole && ticks % 10 == 0) {
            alert(var0);
         }

         long var13 = System.nanoTime() - var3;
         tickNanos += var13;
         tickMost = Math.max(tickMost, var13);
         tickCount++;
      } else {
         if (worker != null) {
            stop();
         }
      }
   }

   private static int away(long var0, int var2, int var3) {
      return Math.max(Math.abs(class_1923.method_8325(var0) - var2), Math.abs(class_1923.method_8332(var0) - var3));
   }

   private static void copies(class_638 var0, int var1, int var2, int var3, int var4) {
      if (ticks % 20 == 0) {
         int var5 = Math.max(var3, 12);
         TAKEN.removeIf(var3x -> away(var3x, var1, var2) > var5);
         NOTED.removeIf(var1x -> {
            boolean var3x = var0.method_2935().method_2857(class_1923.method_8325(var1x), class_1923.method_8332(var1x), class_2806.field_12803, false) == null;
            if (var3x) {
               worker.gone(var1x);
            }

            return var3x;
         });

         for (int var6 = -var4; var6 <= var4; var6++) {
            for (int var7 = -var4; var7 <= var4; var7++) {
               long var8 = class_1923.method_8331(var1 + var7, var2 + var6);
               LongOpenHashSet var10 = Math.max(Math.abs(var7), Math.abs(var6)) <= var3 ? TAKEN : NOTED;
               if (!var10.contains(var8)
                  && !DUE.containsKey(var8)
                  && var0.method_2935().method_2857(var1 + var7, var2 + var6, class_2806.field_12803, false) != null) {
                  DUE.put(var8, ticks);
               }
            }
         }
      }

      if (!DUE.isEmpty()) {
         long var16 = System.nanoTime();
         ObjectBidirectionalIterator var17 = DUE.long2IntEntrySet().fastIterator();

         while (var17.hasNext()) {
            Entry var18 = (Entry)var17.next();
            if (var18.getIntValue() - ticks <= 0) {
               long var9 = var18.getLongKey();
               var17.remove();
               int var11 = class_1923.method_8325(var9);
               int var12 = class_1923.method_8332(var9);
               int var13 = away(var9, var1, var2);
               if (var13 <= var4) {
                  class_2818 var15 = var0.method_2935().method_2857(var11, var12, class_2806.field_12803, false);
                  if (var15 instanceof class_2818 && !var15.method_12223()) {
                     NOTED.add(var9);
                     worker.shows(var9, q.blank(var15));
                     if (var13 <= var3) {
                        TAKEN.add(var9);
                        worker.give(q.take(var15));
                     }
                  }

                  if (System.nanoTime() - var16 > 700000L) {
                     return;
                  }
               }
            }
         }
      }
   }

   public static void blockChanged(class_2338 var0) {
      if (worker != null && level != null && var0.method_10264() < level.method_31607() + 128) {
         long var1 = class_1923.method_8331(var0.method_10263() >> 4, var0.method_10260() >> 4);
         if (!DUE.containsKey(var1)) {
            DUE.put(var1, ticks + 12);
         }
      }
   }

   private static void findSeed(class_310 var0, class_638 var1, boolean var2) {
      if (!var2) {
         seed = null;
         trust = e.w.CHECK;
      } else {
         class_1132 var3 = pretend ? null : var0.method_1576();
         if (var3 != null) {
            boolean var10 = var3.method_30002().method_14178().method_12129() instanceof class_3754 var11 && var11.method_28548(class_5284.field_26355);
            trust = var10 ? e.w.OWN : e.w.CHECK;
            seed = var10 ? var3.method_27728().method_28057().method_28028() : null;
         } else {
            String var4 = module().seed.get().trim();
            if (!var4.equals(seedText)) {
               seedText = var4;
               seed = parse(var4);
               seedHash = seed == null ? 0L : class_4543.method_27984(seed);
               told = false;
               resample();
            }

            if (seed != null) {
               boolean var5 = !pretend && seedHash == ((M1420)var1.method_22385()).uwuclient$hashedSeed();
               boolean var6 = var4.equals("6608149111735331168");
               e.w var7 = !var5 && (!var6 || !donut && !B0.m65(var0)) ? (var6 ? e.w.CHECK : e.w.TYPED) : e.w.KNOWN;
               if (var7 != trust) {
                  trust = var7;
                  resample();
               }

               if (sampled) {
                  int var8 = var0.field_1724.method_31476().field_9181;
                  int var9 = var0.field_1724.method_31476().field_9180;
                  if (verdict == e.g.WRONG && Math.max(Math.abs(var8 - sampledX), Math.abs(var9 - sampledZ)) >= 10) {
                     resample();
                  }
               } else {
                  sample(var0, var1);
               }
            }
         }
      }
   }

   private static void resample() {
      sampled = false;
      sampleCount = 0;
      samplingSince = ticks;
      SAMPLED.clear();
   }

   private static Long parse(String var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         try {
            return Long.parseLong(var0);
         } catch (NumberFormatException var2) {
            return (long)var0.hashCode();
         }
      }
   }

   private static void sample(class_310 var0, class_638 var1) {
      int var2 = var0.field_1724.method_31476().field_9181;
      int var3 = var0.field_1724.method_31476().field_9180;
      int var4 = 0;

      for (int var5 = 0; var5 <= 6 && var4 < 2 && sampleCount < 64; var5++) {
         for (int var6 = 0; var6 < (2 * var5 + 1) * (2 * var5 + 1) && var4 < 2 && sampleCount < 64; var6++) {
            int var7 = var6 % (2 * var5 + 1) - var5;
            int var8 = var6 / (2 * var5 + 1) - var5;
            if (Math.max(Math.abs(var7), Math.abs(var8)) == var5 && !SAMPLED.contains(class_1923.method_8331(var2 + var7, var3 + var8))) {
               class_2818 var10 = var1.method_2935().method_2857(var2 + var7, var3 + var8, class_2806.field_12803, false);
               if (var10 instanceof class_2818) {
                  class_2818 var9 = var10;
                  if (!var10.method_12223()) {
                     SAMPLED.add(var10.method_12004().method_8324());
                     var4++;

                     for (int var14 = 0; var14 < 2 && sampleCount < 64; var14++) {
                        int var11 = var14 * 8 + 4;
                        int var12 = var14 * 7 + 3;
                        int var13 = q.surface(var9, var11, var12);
                        if (var13 != Integer.MIN_VALUE) {
                           samples[sampleCount * 3] = (var9.method_12004().field_9181 << 4) + var11;
                           samples[sampleCount * 3 + 1] = (var9.method_12004().field_9180 << 4) + var12;
                           samples[sampleCount * 3 + 2] = var13;
                           sampleCount++;
                        }
                     }
                  }
               }
            }
         }
      }

      if (sampleCount >= 64 || ticks - samplingSince > 160 && sampleCount >= 24) {
         sampled = true;
         sampledX = var2;
         sampledZ = var3;
         worker.samples(Arrays.copyOf(samples, sampleCount * 3));
      }
   }

   private static void take(e.n var0) {
      p.upload(var0.motes());
      uploaded = true;
      caves = var0.caves();
      tunnels = var0.tunnels();
      rooms = var0.rooms();
      known = var0.known();
      wanted = var0.wanted();
      whole = var0.whole();
      if (var0.seed() == e.g.WRONG && verdict != e.g.WRONG && !told) {
         told = true;
         if (module().enabled() && module().source.is("Seed") && trust != e.w.KNOWN) {
            d.push(
               "Cave Analyzer",
               trust == e.w.CHECK
                  ? "This seed is not this world's. Caves come from loaded chunks."
                  : "The ground here does not match your seed. Caves may be off.",
               "mountain",
               false
            );
         }
      }

      verdict = var0.seed();
   }

   private static void alert(class_310 var0) {
      if (ticks - alertAt >= 80) {
         class_243 var1 = var0.field_1724.method_73189();
         int var2 = 0;
         a.r var3 = null;
         f.m var4 = null;
         double var5 = 0.0;

         for (a.r var8 : tunnels) {
            double[] var9 = near(var8, var1);
            if (fresh(var8, var9, var1)) {
               var2++;
               double var10 = var1.method_1022(new class_243(var9[0], var9[1], var9[2]));
               if (var3 == null || var8.length() > var3.length()) {
                  var3 = var8;
                  var5 = var10;
               }
            }
         }

         for (f.m var14 : rooms) {
            double var15 = var1.method_1022(new class_243(var14.x(), var14.y(), var14.z()));
            if (var14.blocks() >= 80 && !seen(var14.x(), var14.y(), var14.z(), 10.0)) {
               remember(var14.x(), var14.y(), var14.z());
               if (!(var15 < 8.0) && var3 == null && var4 == null) {
                  var4 = var14;
                  var5 = var15;
               }
            }
         }

         if (var3 != null) {
            alertAt = ticks;
            String var13 = kind(var3);
            d.push(
               var2 > 1 ? "Tunnels found" : (var3.drill() ? "Drill tunnel found" : "Narrow tunnel found"),
               String.format(Locale.ROOT, "%s, %d blocks long, %d blocks away", var13, Math.round(var3.length()), Math.round(var5)),
               "pickaxe",
               true
            );
         } else if (var4 != null) {
            alertAt = ticks;
            d.push("Dug room found", String.format(Locale.ROOT, "%d × %d, %d blocks away", var4.width(), var4.depth(), Math.round(var5)), "pickaxe", true);
         }
      }
   }

   static String kind(a.r var0) {
      return var0.climb() > 6.0 ? "Sloping" : (var0.slant() > 5.0 ? "Slanting" : "Straight");
   }

   private static boolean fresh(a.r var0, double[] var1, class_243 var2) {
      int var3 = var0.x().length - 1;
      int var4 = 0;
      double[] var5 = new double[]{
         var0.x()[0],
         var0.y()[0],
         var0.z()[0],
         var0.x()[var3],
         var0.y()[var3],
         var0.z()[var3],
         var0.middle(var0.x()),
         var0.middle(var0.y()),
         var0.middle(var0.z())
      };

      for (byte var6 = 0; var6 < 9; var6 += 3) {
         var4 += seen(var5[var6], var5[var6 + 1], var5[var6 + 2], 12.0) ? 1 : 0;
      }

      for (double var13 = 0.0; var13 <= 1.0; var13 += 8.0 / Math.max(8.0, var0.length())) {
         double var8 = var13 * var3;
         int var10 = Math.min(var3 - 1, (int)var8);
         double var11 = var8 - var10;
         remember(
            var0.x()[var10] + (var0.x()[var10 + 1] - var0.x()[var10]) * var11,
            var0.y()[var10] + (var0.y()[var10 + 1] - var0.y()[var10]) * var11,
            var0.z()[var10] + (var0.z()[var10 + 1] - var0.z()[var10]) * var11
         );
      }

      return var4 == 0 && var2.method_1022(new class_243(var1[0], var1[1], var1[2])) > 4.5;
   }

   private static boolean seen(double var0, double var2, double var4, double var6) {
      for (double[] var9 : ALERTED) {
         double var10 = var9[0] - var0;
         double var12 = var9[1] - var2;
         double var14 = var9[2] - var4;
         if (var10 * var10 + var12 * var12 + var14 * var14 < var6 * var6) {
            return true;
         }
      }

      return false;
   }

   private static void remember(double var0, double var2, double var4) {
      if (!seen(var0, var2, var4, 4.0)) {
         ALERTED.add(new double[]{var0, var2, var4});
         if (ALERTED.size() > 4000) {
            ALERTED.subList(0, 1000).clear();
         }
      }
   }

   static double[] near(a.r var0, class_243 var1) {
      double[] var2 = null;
      double var3 = Double.MAX_VALUE;

      for (int var5 = 1; var5 < var0.x().length; var5++) {
         double var6 = var0.x()[var5 - 1];
         double var8 = var0.y()[var5 - 1] + 1.5;
         double var10 = var0.z()[var5 - 1];
         double var12 = var0.x()[var5] - var6;
         double var14 = var0.y()[var5] + 1.5 - var8;
         double var16 = var0.z()[var5] - var10;
         double var18 = var12 * var12 + var14 * var14 + var16 * var16;
         double var20 = var18 < 1.0E-6
            ? 0.0
            : Math.clamp(((var1.field_1352 - var6) * var12 + (var1.field_1351 - var8) * var14 + (var1.field_1350 - var10) * var16) / var18, 0.0, 1.0);
         double var22 = var6 + var12 * var20;
         double var24 = var8 + var14 * var20;
         double var26 = var10 + var16 * var20;
         double var28 = (var22 - var1.field_1352) * (var22 - var1.field_1352)
            + (var24 - var1.field_1351) * (var24 - var1.field_1351)
            + (var26 - var1.field_1350) * (var26 - var1.field_1350);
         if (var28 < var3) {
            var3 = var28;
            var2 = new double[]{var22, var24, var26};
         }
      }

      return var2;
   }

   static void lookFor(boolean var0) {
      demanded = var0;
   }

   static Long seedHere() {
      return worker != null && (trust != e.w.CHECK || verdict == e.g.FITS) ? seed : null;
   }

   static List<g.m> dug() {
      ArrayList var0 = new ArrayList(tunnels.size() + rooms.size());

      for (a.r var2 : tunnels) {
         var0.add(new g.m(true, var2.drill(), false, var2.x(), var2.y(), var2.z(), var2.length()));
      }

      for (f.m var5 : rooms) {
         boolean var3 = Math.max(var5.width(), var5.depth()) <= 3 && var5.height() >= 8;
         var0.add(new g.m(false, false, var3, new double[]{var5.x()}, new double[]{var5.y()}, new double[]{var5.z()}, var5.blocks()));
      }

      return var0;
   }

   static List<m.b> caves() {
      return caves;
   }

   static List<a.r> tunnels() {
      return tunnels;
   }

   static List<f.m> rooms() {
      return rooms;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      framed = worker != null && uploaded && module().enabled();
      if (!framed) {
         if (worker == null) {
            p.close();
            shown = 0.0F;
         }
      } else {
         FRAME.viewProj.set(var2).mul(var1);
         FRAME.viewProj.invert(FRAME.inverse);
         projectionY = Math.abs(var2.m11());
         class_243 var3 = var0.method_71156();
         camX = var3.field_1352;
         camY = var3.field_1351;
         camZ = var3.field_1350;
         partialTick = var0.method_55437();
         shaders = B0.m39();
         if (shaders) {
            h.want();
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      long var1 = System.nanoTime();
      float var3 = lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastFrame) / 1.0E9F);
      lastFrame = var1;
      class_310 var4 = class_310.method_1551();
      if (var0 && var4.field_1687 != null && var4.field_1724 != null && !var4.field_1690.field_1842) {
         try {
            draw(var4, var3);
         } catch (Throwable var7) {
            String var6 = var7.toString();
            if (!var6.equals(lastError)) {
               lastError = var6;
               qo.LOGGER.error("uwu client Cave Analyzer failed to draw", var7);
            }
         }
      }
   }

   private static float daylight(class_310 var0) {
      class_2338 var1 = class_2338.method_49637(camX, camY, camZ);
      float var2 = var1.method_10264() > var0.field_1687.method_31600() ? 1.0F : var0.field_1687.method_8314(class_1944.field_9284, var1) / 15.0F;
      float var3 = Math.clamp((15 - var0.field_1687.method_8594()) / 15.0F, 0.0F, 1.0F);
      return var2 * var2 * var3 * var3;
   }

   private static void draw(class_310 var0, float var1) {
      class_276 var2 = var0.method_1522();
      GpuTextureView var3 = var2.method_71639();
      GpuTextureView var4 = var2.method_71640();
      if (var3 != null && var4 != null && p.ready()) {
         clock += var1;
         shown = Math.min(1.0F, shown + var1 * 1.4F);
         b var5 = module();
         r var6 = FRAME;
         var6.look(var5);
         var6.lit = var5.light.enabled();
         var6.width = var2.field_1482;
         var6.height = var2.field_1481;
         var6.focal = projectionY * var2.field_1481 * 0.5F;
         var6.time = (float)(clock % 3600.0);
         var6.tick = (ticks & 65535) + partialTick;
         var6.shown = shown;
         float var7 = daylight(var0);
         day = shown < 0.05F ? var7 : day + (var7 - day) * (1.0F - (float)Math.exp(-var1 * 1.5F));
         var6.day = day;
         var6.originX = (float)(p.originX() - camX);
         var6.originY = (float)(var0.field_1687.method_31607() - camY);
         var6.originZ = (float)(p.originZ() - camZ);
         var6.top = (float)(var5.below.intValue() - camY);
         var6.bottom = (float)(Math.min(var5.above.intValue(), var5.below.intValue() - 4) - camY);
         class_243 var8 = var0.field_1724.method_30950(partialTick);
         var6.centreX = (float)(var8.field_1352 - camX);
         var6.centreY = (float)(var8.field_1351 - camY);
         var6.centreZ = (float)(var8.field_1350 - camZ);
         var6.range = var5.range.intValue() * 16.0F;
         CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
         GpuTextureView var10 = shaders ? h.draw() : null;
         p.draw(var6, var3, var4, var10, timing ? beginTiming(var9) : null);
      }
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (query != null) {
         OptionalLong var1 = query.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         query.close();
         query = null;
         timingMillis = timingMillis + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER
               .info("uwu client Cave Analyzer: {} ms GPU per frame ({} motes)", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), p.motes());
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      query = var0.timerQueryBegin();
      return query;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      if (var1[0].equals("timing")) {
         timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
         timingMillis = 0.0;
         timingFrames = 0;
      } else if (var1[0].equals("pretend")) {
         donut = var1.length > 1 && var1[1].equals("donut");
         pretend = donut || var1.length < 2 || Boolean.parseBoolean(var1[1]);
      } else if (var1[0].equals("seed")) {
         module().seed.set(var1[1]);
      } else if (var1[0].equals("at")) {
         if (worker != null) {
            worker.look(Integer.parseInt(var1[1]), Integer.parseInt(var1[2]), Integer.parseInt(var1[3]));
         }
      } else {
         qo.LOGGER
            .info(
               "Cave Analyzer: {} ms a tick, {} ms at most, over {} ticks",
               new Object[]{
                  String.format(Locale.ROOT, "%.3f", tickNanos / 1000000.0 / Math.max(1, tickCount)),
                  String.format(Locale.ROOT, "%.2f", tickMost / 1000000.0),
                  tickCount
               }
            );
         tickMost = 0L;
         tickNanos = 0L;
         tickCount = 0;
         qo.LOGGER
            .info(
               "Cave Analyzer: {}; {} motes on the GPU; {} of {} chunks; {}",
               new Object[]{worker == null ? "off" : worker.describe(), p.motes(), known, wanted, verdict}
            );

         for (m.b var3 : caves) {
            if (var3.rating() >= 4) {
               qo.LOGGER
                  .info(
                     "Cave Analyzer:   cave {} at {} {} {}, {} x {} x {}",
                     new Object[]{var3.rating(), Math.round(var3.x()), Math.round(var3.y()), Math.round(var3.z()), var3.width(), var3.depth(), var3.height()}
                  );
            }
         }

         for (a.r var7 : tunnels) {
            int var4 = var7.x().length - 1;
            qo.LOGGER
               .info(
                  "Cave Analyzer:   {} tunnel, {} blocks, {} wide, slant {}, climb {}, ({} {} {}) to ({} {} {}), {}-{}",
                  new Object[]{
                     var7.drill() ? "drill" : "narrow",
                     Math.round(var7.length()),
                     var7.width(),
                     Math.round(var7.slant()),
                     Math.round(var7.climb()),
                     Math.round(var7.x()[0]),
                     Math.round(var7.y()[0]),
                     Math.round(var7.z()[0]),
                     Math.round(var7.x()[var4]),
                     Math.round(var7.y()[var4]),
                     Math.round(var7.z()[var4]),
                     var7.from(),
                     var7.to()
                  }
               );
         }

         for (f.m var8 : rooms) {
            qo.LOGGER
               .info(
                  "Cave Analyzer:   room at {} {} {}, {} blocks, {} x {} x {}",
                  new Object[]{Math.round(var8.x()), Math.round(var8.y()), Math.round(var8.z()), var8.blocks(), var8.width(), var8.depth(), var8.height()}
               );
         }
      }
   }
}
