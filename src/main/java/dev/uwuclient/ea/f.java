package dev.uwuclient.ea;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_1011;
import net.minecraft.class_310;

public final class f {
   private static final int SMALL = 480;
   private static final ExecutorService WRITER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client freelook dev");
      var1.setDaemon(true);
      return var1;
   });
   private static double perFrame;
   private static double swing;
   private static double period;
   private static int left;
   private static int at;
   private static OutputStream pixels;
   private static StringBuilder trace;
   private static Path out;

   private f() {
   }

   public static void run(class_310 var0, String var1) {
      String[] var2 = var1.split(";");
      e var3 = y.FREELOOK;
      String var4 = var2[0];
      switch (var4) {
         case "press":
            var3.devHold = true;
            var3.onKey(var3.key(), 1);
            break;
         case "release":
            var3.onKey(var3.key(), 0);
            var3.devHold = false;
            break;
         case "turn":
            var3.turn(Double.parseDouble(var2[1]) / 0.15, Double.parseDouble(var2[2]) / 0.15);
            break;
         case "scroll":
            qo.LOGGER.info("Freelook scroll {}: used {}", var2[1], var3.onScroll(0.0, Double.parseDouble(var2[1])));
            break;
         case "sweep":
            record(Double.parseDouble(var2[1]), 0.0, 0.0, Integer.parseInt(var2[2]), var2[3]);
            break;
         case "swing":
            record(0.0, Double.parseDouble(var2[1]), Double.parseDouble(var2[2]), Integer.parseInt(var2[3]), var2[4]);
            break;
         case "plain":
            k.plain = Boolean.parseBoolean(var2[1]);
            break;
         case "bench":
            bench(var0);
            break;
         case "freeze":
            var3.freeze(Float.parseFloat(var2[1]));
            break;
         default:
            qo.LOGGER.info("Freelook: {}", var3.describe(var0));
      }
   }

   private static void bench(class_310 var0) {
      if (var0.field_1687 != null && var0.field_1724 != null) {
         double var1 = var0.field_1724.method_23317();
         double var3 = var0.field_1724.method_23318();
         double var5 = var0.field_1724.method_23321();
         StringBuilder var7 = new StringBuilder();

         for (int var8 = 0; var8 < 5; var8++) {
            o.forget();
            long var9 = System.nanoTime();
            o.update(var0.field_1687, var1, var3, var5, 1.8, 0.016);
            var7.append(String.format(Locale.ROOT, " %.2f", (System.nanoTime() - var9) / 1000000.0));
         }

         long var11 = System.nanoTime();

         for (int var10 = 0; var10 < 160; var10++) {
            o.update(var0.field_1687, var1, var3, var5, 1.8, 0.016);
         }

         qo.LOGGER.info("Freelook bench: the whole cube{} ms, a frame {} ms", var7, (System.nanoTime() - var11) / 1000000.0 / 160.0);
      }
   }

   private static void record(double var0, double var2, double var4, int var6, String var7) {
      try {
         Path var8 = Path.of(System.getProperty("uwuclient.autoshot", "run/shots/shot")).toAbsolutePath().getParent();
         Files.createDirectories(var8);
         out = var8.resolve(var7);
         pixels = new BufferedOutputStream(Files.newOutputStream(var8.resolve(var7 + ".rgb")), 1048576);
      } catch (IOException var9) {
         qo.LOGGER.error("Freelook dev: no recording", var9);
         return;
      }

      perFrame = var0;
      swing = var2;
      period = var4;
      trace = new StringBuilder("frame,ms,yaw,").append("shown,open,behind").append('\n');
      at = 0;
      left = var6;
   }

   static void frame(e var0) {
      if (left > 0) {
         if (at > 0) {
            trace.append(at - 1).append(',').append(System.nanoTime() / 1000L / 1000.0).append(',').append(var0.trace()).append('\n');
         }

         if (--left == 0) {
            String var5 = trace.toString();
            Path var2 = out;
            OutputStream var7 = pixels;
            int var4 = at;
            WRITER.execute(() -> {
               try {
                  var7.close();
                  Files.writeString(var2.resolveSibling(var2.getFileName() + ".csv"), var5);
                  qo.LOGGER.info("Freelook dev: recorded {} ({} frames)", var2, var4);
               } catch (IOException var5x) {
                  qo.LOGGER.error("Freelook dev: could not write {}", var2, var5x);
               }
            });
         } else {
            double var1 = perFrame;
            if (swing != 0.0) {
               double var3 = (Math.PI * 2) / period;
               var1 = swing * (Math.sin(var3 * (at + 1)) - Math.sin(var3 * at));
            }

            var0.turn(var1 / 0.15, 0.0);
            at++;
            OutputStream var6 = pixels;
            t.get().requestScreenshot(var1x -> WRITER.execute(() -> write(var1x, var6)));
         }
      }
   }

   private static void write(class_1011 var0, OutputStream var1) {
      try {
         class_1011 var2 = var0;

         try {
            short var3 = 480;
            int var4 = 480 * var0.method_4323() / var0.method_4307();
            byte[] var5 = new byte[var3 * 3];

            for (int var6 = 0; var6 < var4; var6++) {
               for (int var7 = 0; var7 < var3; var7++) {
                  int var8 = var0.method_61940(var7 * var0.method_4307() / var3, var6 * var0.method_4323() / var4);
                  var5[var7 * 3] = (byte)(var8 >> 16);
                  var5[var7 * 3 + 1] = (byte)(var8 >> 8);
                  var5[var7 * 3 + 2] = (byte)var8;
               }

               var1.write(var5);
            }
         } catch (Throwable var10) {
            if (var0 != null) {
               try {
                  var2.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var0 != null) {
            var0.close();
         }
      } catch (IOException var11) {
         qo.LOGGER.error("Freelook dev: a frame was lost", var11);
      }
   }
}
