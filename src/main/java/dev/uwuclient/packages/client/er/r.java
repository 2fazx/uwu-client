package dev.uwuclient.packages.client.er;

import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.locks.LockSupport;
import net.minecraft.class_310;
import net.minecraft.class_3928;
import net.minecraft.class_412;
import net.minecraft.class_424;
import net.minecraft.class_435;
import net.minecraft.class_437;
import net.minecraft.class_638;

public final class r {
   private static final long ARM = 45000000L;
   private static final long REPORT = 140000000L;
   private static final long PAUSE = 5000000000L;
   private static final long IDLE = 10000000L;
   private static final long SAMPLE = 4000000L;
   private static final long QUIET = 20000000000L;
   private static final int MAX_REPORTS = 20;
   private static final int MAX_SAMPLES = 600;
   private static final long WINDOW = 500000000L;
   private static final long STRETCH = 2000000000L;
   private static final long STRETCH_SAMPLE = 5000000L;
   private static final long HITCH = 100000000L;
   private static final long STRETCH_QUIET = 60000000000L;
   private static final int HISTORY = 40;
   private static final int MAX_STRETCHES = 10;
   private static final float SLOW_SHARE = 0.6F;
   private static final float SLOW_FPS = 120.0F;
   private static volatile long frameStart;
   private static volatile boolean watching;
   private static volatile Thread render;
   private static final ConcurrentLinkedQueue<r.h> SAMPLES = new ConcurrentLinkedQueue<>();
   private static long lastReport;
   private static int reports;
   private static volatile long seenGcCount;
   private static volatile long seenGcMillis;
   private static long frameGcCount;
   private static long frameGcMillis;
   private static long lastGcPoll;
   private static Object frameLevel;
   private static long levelChangedAt;
   private static final long SETTLE = 10000000000L;
   private static final List<GarbageCollectorMXBean> COLLECTORS = ManagementFactory.getGarbageCollectorMXBeans();
   private static long windowStart;
   private static int windowFrames;
   private static boolean windowHitch;
   private static final float[] history = new float[40];
   private static int historyCount;
   private static int historyAt;
   private static volatile long stretchUntil;
   private static final ConcurrentLinkedQueue<StackTraceElement[]> STRETCH_SAMPLES = new ConcurrentLinkedQueue<>();
   private static long stretchStart;
   private static long stretchGcCount;
   private static long stretchGcMillis;
   private static long lastStretch;
   private static int stretchFrames;
   private static int stretches;
   private static float stretchUsual;

   private r() {
   }

   public static void frame() {
      long var0 = System.nanoTime();
      long var2 = frameStart;
      if (render == null) {
         start();
      }

      boolean var4 = watching;
      watching = watchable();
      frameStart = var0;
      long var5 = var0 - var2;
      class_638 var7 = class_310.method_1551().field_1687;
      if (var7 != frameLevel) {
         frameLevel = var7;
         levelChangedAt = var0;
      }

      boolean var8 = var0 - levelChangedAt > 10000000000L;
      if (var2 != 0L && var4 && watching && var8 && var5 > 140000000L && var5 < 5000000000L && reports < 20 && var0 - lastReport > 20000000000L) {
         lastReport = var0;
         reports++;
         report(var2, var5, seenGcCount - frameGcCount, seenGcMillis - frameGcMillis);
      } else if (!SAMPLES.isEmpty()) {
         SAMPLES.clear();
      }

      frameGcCount = seenGcCount;
      frameGcMillis = seenGcMillis;
      stretch(var0, var5, var7 != null && var8 && watching && class_310.method_1551().field_1755 == null);
   }

   private static void stretch(long var0, long var2, boolean var4) {
      if (stretchUntil == 0L) {
         if (!var4 || var2 >= 5000000000L) {
            windowStart = 0L;
         } else if (windowStart == 0L) {
            windowStart = var0;
            windowFrames = 0;
            windowHitch = false;
         } else {
            windowFrames++;
            windowHitch |= var2 > 100000000L;
            long var5 = var0 - windowStart;
            if (var5 >= 500000000L) {
               float var7 = windowFrames * 1.0E9F / (float)var5;
               boolean var8 = windowHitch;
               windowStart = var0;
               windowFrames = 0;
               windowHitch = false;
               if (!var8) {
                  float var9 = usual();
                  if (historyCount >= 10 && var7 < var9 * 0.6F && var7 < 120.0F && stretches < 10 && var0 - lastStretch > 60000000000L) {
                     stretchStart = var0;
                     stretchUsual = var9;
                     stretchFrames = 0;
                     stretchGcCount = seenGcCount;
                     stretchGcMillis = seenGcMillis;
                     STRETCH_SAMPLES.clear();
                     stretchUntil = var0 + 2000000000L;
                  } else {
                     history[historyAt] = var7;
                     historyAt = (historyAt + 1) % 40;
                     historyCount = Math.min(40, historyCount + 1);
                  }
               }
            }
         }
      } else if (var4 && var2 < 5000000000L) {
         stretchFrames++;
         if (var0 >= stretchUntil) {
            stretchUntil = 0L;
            float var10 = stretchFrames * 1.0E9F / (float)(var0 - stretchStart);
            if (var10 < stretchUsual * 0.6F) {
               lastStretch = var0;
               stretches++;
               reportStretch(var0);
            } else {
               STRETCH_SAMPLES.clear();
            }
         }
      } else {
         stretchUntil = 0L;
         STRETCH_SAMPLES.clear();
      }
   }

   private static float usual() {
      if (historyCount == 0) {
         return 0.0F;
      } else {
         float[] var0 = Arrays.copyOf(history, historyCount);
         Arrays.sort(var0);
         return var0[historyCount / 2];
      }
   }

   private static boolean watchable() {
      class_310 var0 = class_310.method_1551();
      if (var0.method_18506() == null && !var0.method_61964().method_66515() && var0.method_1569()) {
         class_437 var1 = var0.field_1755;
         return var1 == null || !(var1 instanceof class_3928) && !(var1 instanceof class_412) && !(var1 instanceof class_435) && !(var1 instanceof class_424);
      } else {
         return false;
      }
   }

   private static synchronized void start() {
      if (render == null) {
         Thread var0 = Thread.currentThread();
         render = var0;
         Thread var1 = new Thread(() -> watch(var0), "uwu client Lag Watch");
         var1.setDaemon(true);
         var1.setPriority(5);
         var1.start();
      }
   }

   private static void watch(Thread var0) {
      while (var0.isAlive()) {
         long var1 = frameStart;
         long var3 = System.nanoTime();
         boolean var5 = stretchUntil != 0L && var3 < stretchUntil && STRETCH_SAMPLES.size() < 600;
         boolean var6 = var1 != 0L && watching && var3 - var1 > 45000000L && SAMPLES.size() < 600;
         if (!var5 && !var6) {
            if (var3 - lastGcPoll >= 500000000L) {
               seenGcCount = gcCount();
               seenGcMillis = gcMillis();
               lastGcPoll = var3;
            }

            LockSupport.parkNanos(20000000L);
         } else {
            seenGcCount = gcCount();
            seenGcMillis = gcMillis();
            lastGcPoll = var3;
            StackTraceElement[] var7 = var0.getStackTrace();
            if (var5) {
               STRETCH_SAMPLES.add(var7);
            }

            if (var6 && frameStart == var1) {
               SAMPLES.add(new r.h(var1, var7));
            }

            LockSupport.parkNanos(var5 ? 5000000L : 4000000L);
         }
      }
   }

   private static void report(long var0, long var2, long var4, long var6) {
      ArrayList var8 = new ArrayList();

      for (r.h var10 : SAMPLES) {
         if (var10.frame() == var0) {
            var8.add(var10.stack());
         }
      }

      SAMPLES.clear();
      class_310 var11 = class_310.method_1551();
      StringBuilder var12 = new StringBuilder();
      var12.append(
         String.format(
            Locale.ROOT,
            "uwu client lag: a frame took %.0f ms (screen: %s, %s, garbage collections: %d, %d ms).",
            var2 / 1000000.0,
            var11.field_1755 == null ? "none" : var11.field_1755.getClass().getName(),
            var11.field_1687 == null ? "no world" : (var11.method_1542() ? "singleplayer" : "multiplayer"),
            var4,
            var6
         )
      );
      if (var8.isEmpty()) {
         var12.append(" No samples: the time went before the watcher looked (a single long call right at the start of the frame).");
         qo.LOGGER.warn(var12.toString());
      } else {
         var12.append(" Where the render thread was (").append(var8.size()).append(" samples from ").append(45L).append(" ms on):");
         places(var12, var8);
         qo.LOGGER.warn(var12.toString());
      }
   }

   private static void reportStretch(long var0) {
      ArrayList<StackTraceElement[]> var2 = new ArrayList<>(STRETCH_SAMPLES);
      STRETCH_SAMPLES.clear();
      class_310 var3 = class_310.method_1551();
      double var4 = (var0 - stretchStart) / 1.0E9;
      StringBuilder var6 = new StringBuilder();
      var6.append(
         String.format(
            Locale.ROOT,
            "uwu client lag: the frame rate fell to %.0f fps (usually %.0f) for %.1f s (%s, garbage collections: %d, %d ms).",
            stretchFrames / var4,
            stretchUsual,
            var4,
            var3.method_1542() ? "singleplayer" : "multiplayer",
            seenGcCount - stretchGcCount,
            seenGcMillis - stretchGcMillis
         )
      );
      if (var2.isEmpty()) {
         qo.LOGGER.warn(var6.toString());
      } else {
         HashMap<String, Integer> var7 = new HashMap<>();
         int var8 = 0;

         for (StackTraceElement[] var10 : var2) {
            ArrayList<String> var11 = new ArrayList<>(4);

            for (StackTraceElement var15 : var10) {
               String var16 = var15.getClassName();
               if (var16.startsWith("dev.uwuclient.") && !var16.startsWith("dev.uwuclient.mixin")) {
                  int var17 = var16.indexOf(46, "dev.uwuclient.".length());
                  String var18 = var17 < 0 ? var16 : var16.substring("dev.uwuclient.".length(), var17);
                  if (!var11.contains(var18)) {
                     var11.add(var18);
                     var7.merge(var18, 1, Integer::sum);
                  }
               }
            }

            if (waitsForGpu(var10)) {
               var8++;
            }
         }

         ArrayList<Entry<String, Integer>> var19 = new ArrayList<>(var7.entrySet());
         var19.sort((var0x, var1) -> var1.getValue() - var0x.getValue());
         var6.append(String.format(Locale.ROOT, "%n  waiting for the graphics card %.0f%%; uwu client parts:", 100.0 * var8 / var2.size()));

         for (int var20 = 0; var20 < Math.min(8, var19.size()); var20++) {
            var6.append(
               String.format(
                  Locale.ROOT,
                  " %s %.0f%%",
                  var19.get(var20).getKey(),
                  100.0 * var19.get(var20).getValue() / var2.size()
               )
            );
         }

         var6.append(System.lineSeparator()).append("  modules on:");

         for (v var22 : y.all()) {
            if (var22.enabled()) {
               var6.append(' ').append(var22.id());
            }
         }

         var6.append(System.lineSeparator()).append("  where the render thread was (").append(var2.size()).append(" samples):");
         places(var6, var2);
         qo.LOGGER.warn(var6.toString());
      }
   }

   private static void places(StringBuilder var0, List<StackTraceElement[]> var1) {
      HashMap<String, Integer> var2 = new HashMap<>();
      HashMap<String, StackTraceElement[]> var3 = new HashMap<>();

      for (StackTraceElement[] var5 : var1) {
         String var6 = place(var5);
         var2.merge(var6, 1, Integer::sum);
         var3.putIfAbsent(var6, var5);
      }

      ArrayList<Entry<String, Integer>> var10 = new ArrayList<>(var2.entrySet());
      var10.sort((var0x, var1x) -> var1x.getValue() - var0x.getValue());

      for (int var11 = 0; var11 < Math.min(5, var10.size()); var11++) {
         Entry<String, Integer> var12 = var10.get(var11);
         var0.append(String.format(Locale.ROOT, "%n  %3.0f%%  %s", 100.0 * var12.getValue() / var1.size(), var12.getKey()));
         StackTraceElement[] var7 = var3.get(var12.getKey());
         int var8 = depth(var7, var12.getKey());

         for (int var9 = 0; var9 < Math.min(8, var7.length); var9++) {
            var0.append(System.lineSeparator()).append("          at ").append(var7[var9]);
         }

         if (var8 >= 8) {
            var0.append(System.lineSeparator()).append("          ...");
         }

         for (int var13 = Math.max(8, var8 - 3); var13 < Math.min(var7.length, Math.max(8, var8 + 4)); var13++) {
            var0.append(System.lineSeparator()).append("          at ").append(var7[var13]);
         }
      }
   }

   private static boolean waitsForGpu(StackTraceElement[] var0) {
      for (int var1 = 0; var1 < Math.min(6, var0.length); var1++) {
         String var2 = var0[var1].getMethodName();
         if (var2.contains("SwapBuffers")
            || var2.contains("ClientWaitSync")
            || var2.contains("glFinish")
            || var2.contains("GetQueryObject")
            || var2.contains("MapBuffer")) {
            return true;
         }
      }

      return false;
   }

   private static int depth(StackTraceElement[] var0, String var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (var1.startsWith(var0[var2].getClassName() + "." + var0[var2].getMethodName())) {
            return var2;
         }
      }

      return 0;
   }

   private static String place(StackTraceElement[] var0) {
      for (StackTraceElement var4 : var0) {
         if (var4.getClassName().startsWith("dev.uwuclient.") && !var4.getClassName().startsWith("dev.uwuclient.mixin")) {
            return var4.getClassName() + "." + var4.getMethodName() + " (uwu client)";
         }
      }

      for (StackTraceElement var9 : var0) {
         String var5 = var9.getClassName();
         if (!var5.startsWith("java.") && !var5.startsWith("jdk.") && !var5.startsWith("sun.") && !var5.startsWith("org.lwjgl.")) {
            return var5 + "." + var9.getMethodName();
         }
      }

      return var0.length == 0 ? "(empty stack)" : var0[0].getClassName() + "." + var0[0].getMethodName();
   }

   private static long gcCount() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : COLLECTORS) {
         var0 += Math.max(0L, var3.getCollectionCount());
      }

      return var0;
   }

   private static long gcMillis() {
      long var0 = 0L;

      for (GarbageCollectorMXBean var3 : COLLECTORS) {
         var0 += Math.max(0L, var3.getCollectionTime());
      }

      return var0;
   }

   private record h(long frame, StackTraceElement[] stack) {
   }
}
