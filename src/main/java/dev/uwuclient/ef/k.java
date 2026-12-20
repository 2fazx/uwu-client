package dev.uwuclient.ef;

import com.sun.management.ThreadMXBean;
import dev.uwuclient.qo;
import dev.uwuclient.er.t;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryUsage;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public final class k {
   public static final int EXTRACT = 1;
   public static final int GUI = 2;
   public static final int UI = 3;
   private static final int CAPACITY = 65536;
   private static final long[] FRAMES = new long[65536];
   private static final long[] marks = new long[4];
   private static int count;
   private static long last;
   private static long lastCpu;
   private static long until;
   private static String label = "";
   private static long gcCount;
   private static long gcMillis;
   private static long allocated;
   private static long startedAt;
   private static double uiQuads;
   private static double uiBatches;
   private static double uiPasses;
   private static double uiCaptures;
   private static double uiCpu;
   private static double hudQuads;
   private static double hudCpu;
   private static double worldQuads;
   private static double worldCpu;
   private static final StringBuilder slow = new StringBuilder();
   private static int slowCount;
   private static final double[] phaseSum = new double[4];
   private static long slowNanos;
   private static long slowUntil;
   private static double slowSink;

   public static void slow(String var0) {
      String[] var1 = var0.split(";", 2);
      slowNanos = (long)(Float.parseFloat(var1[0]) * 1000000.0);
      slowUntil = System.nanoTime() + (long)(Float.parseFloat(var1.length > 1 ? var1[1] : "3") * 1.0E9);
   }

   private static void slowFrame() {
      long var0 = System.nanoTime();
      if (var0 >= slowUntil) {
         slowUntil = 0L;
      } else {
         double var2 = slowSink;

         while (System.nanoTime() < var0 + slowNanos) {
            for (int var4 = 0; var4 < 200; var4++) {
               var2 += Math.sin(var4 * 0.001 + var2);
            }
         }

         slowSink = var2;
      }
   }

   private k() {
   }

   public static void start(String var0) {
      String[] var1 = var0.split(";", 2);
      float var2 = Float.parseFloat(var1[0]);
      label = var1.length > 1 ? var1[1] : "";
      count = 0;
      last = 0L;
      slow.setLength(0);
      slowCount = 0;
      Arrays.fill(phaseSum, 0.0);
      worldCpu = 0.0;
      worldQuads = 0.0;
      hudCpu = 0.0;
      hudQuads = 0.0;
      uiCpu = 0.0;
      uiCaptures = 0.0;
      uiPasses = 0.0;
      uiBatches = 0.0;
      uiQuads = 0.0;
      startedAt = System.nanoTime();
      until = startedAt + (long)(var2 * 1.0E9);
      gcCount = gcCount();
      gcMillis = gcMillis();
      allocated = allocated();
   }

   public static void mark(int var0) {
      if (until != 0L) {
         marks[var0] = System.nanoTime();
      }
   }

   public static void frame() {
      if (slowUntil != 0L) {
         slowFrame();
      }

      if (until != 0L) {
         long var0 = System.nanoTime();
         long var2 = cpu();
         if (last != 0L && count < 65536) {
            long var4 = var0 - last;
            FRAMES[count++] = var4;
            t var6 = t.get();
            uiQuads = uiQuads + var6.stats().quads;
            uiBatches = uiBatches + var6.stats().batches;
            uiPasses = uiPasses + var6.stats().passes;
            uiCaptures = uiCaptures + var6.stats().captures;
            uiCpu = uiCpu + var6.stats().cpuMillis;
            hudQuads = hudQuads + var6.hudStats().quads;
            hudCpu = hudCpu + var6.hudStats().cpuMillis;
            worldQuads = worldQuads + var6.worldStats().quads;
            worldCpu = worldCpu + var6.worldStats().cpuMillis;
            boolean var7 = marks[1] > last && marks[2] >= marks[1] && marks[3] >= marks[2] && var0 >= marks[3];
            double var8 = var7 ? (marks[1] - last) / 1000000.0 : -1.0;
            double var10 = var7 ? (marks[2] - marks[1]) / 1000000.0 : -1.0;
            double var12 = var7 ? (marks[3] - marks[2]) / 1000000.0 : -1.0;
            double var14 = var7 ? (var0 - marks[3]) / 1000000.0 : -1.0;
            if (var7) {
               phaseSum[0] = phaseSum[0] + var8;
               phaseSum[1] = phaseSum[1] + var10;
               phaseSum[2] = phaseSum[2] + var12;
               phaseSum[3] = phaseSum[3] + var14;
            }

            if (var4 > 33000000L && slowCount < 40) {
               slowCount++;
               slow.append(
                  String.format(
                     Locale.ROOT,
                     "%n    +%.2fs %.1f ms (cpu %.1f): extract %.1f, gui+hud %.1f, ui %.1f, rest %.1f",
                     (last - startedAt) / 1.0E9,
                     var4 / 1000000.0,
                     (var2 - lastCpu) / 1000000.0,
                     var8,
                     var10,
                     var12,
                     var14
                  )
               );
            }
         }

         last = var0;
         lastCpu = var2;
         if (var0 >= until) {
            until = 0L;
            report(var0);
         }
      }
   }

   private static void report(long var0) {
      if (count == 0) {
         qo.LOGGER.info("[frames] {}: no frames", label);
      } else {
         long[] var2 = Arrays.copyOf(FRAMES, count);
         Arrays.sort(var2);
         double var3 = 0.0;
         int var5 = 0;
         int var6 = 0;
         int var7 = 0;

         for (int var8 = 0; var8 < count; var8++) {
            var3 += var2[var8];
            if (var2[var8] > 33000000L) {
               var5++;
            }

            if (var2[var8] > 50000000L) {
               var6++;
            }

            if (var2[var8] > 100000000L) {
               var7++;
            }
         }

         double var11 = (var0 - startedAt) / 1.0E9;
         MemoryUsage var10 = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();
         qo.LOGGER
            .info(
               String.format(
                  Locale.ROOT,
                  "[frames] %s: %d frames in %.1f s (%.0f fps), avg %.2f ms, p50 %.2f, p90 %.2f, p99 %.2f, max %.1f ms, >33ms %d, >50ms %d, >100ms %d; phases avg: extract %.2f, gui+hud %.2f, ui %.2f, rest %.2f; gc %d (%d ms); render thread allocated %.1f MB/s; heap %d/%d MB; ui quads %.0f batches %.1f passes %.1f captures %.1f cpu %.3f ms; hud quads %.0f cpu %.3f; world quads %.0f cpu %.3f%s",
                  label,
                  count,
                  var11,
                  count / var11,
                  var3 / count / 1000000.0,
                  ms(var2, 0.5),
                  ms(var2, 0.9),
                  ms(var2, 0.99),
                  var2[count - 1] / 1000000.0,
                  var5,
                  var6,
                  var7,
                  phaseSum[0] / count,
                  phaseSum[1] / count,
                  phaseSum[2] / count,
                  phaseSum[3] / count,
                  gcCount() - gcCount,
                  gcMillis() - gcMillis,
                  (allocated() - allocated) / 1000000.0 / var11,
                  var10.getUsed() >> 20,
                  var10.getCommitted() >> 20,
                  uiQuads / count,
                  uiBatches / count,
                  uiPasses / count,
                  uiCaptures / count,
                  uiCpu / count,
                  hudQuads / count,
                  hudCpu / count,
                  worldQuads / count,
                  worldCpu / count,
                  slow
               )
            );
      }
   }

   private static double ms(long[] var0, double var1) {
      return var0[Math.min(var0.length - 1, (int)(var1 * var0.length))] / 1000000.0;
   }

   private static long gcCount() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : gcs()) {
         var0 += Math.max(0L, var3.getCollectionCount());
      }

      return var0;
   }

   private static long gcMillis() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : gcs()) {
         var0 += Math.max(0L, var3.getCollectionTime());
      }

      return var0;
   }

   private static List<GarbageCollectorMXBean> gcs() {
      return ManagementFactory.getGarbageCollectorMXBeans();
   }

   private static long allocated() {
      return ManagementFactory.getThreadMXBean() instanceof ThreadMXBean var0 ? var0.getCurrentThreadAllocatedBytes() : 0L;
   }

   private static long cpu() {
      return ManagementFactory.getThreadMXBean().getCurrentThreadCpuTime();
   }
}
