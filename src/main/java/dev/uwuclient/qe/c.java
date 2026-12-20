package dev.uwuclient.qe;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.stream.S2349;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.stream.MemoryCacheImageOutputStream;
import net.minecraft.class_1011;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2373;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_318;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;

public final class c {
   private static final int FRAMES = 12;
   private static final long LEAST = 700L;
   private static final long LEAST_SHADERS = 1600L;
   private static final long MOST = 4000L;
   private static final long LATEST = 6500L;
   private static final long SAVE = 5000L;
   private static final int WIDTH = 1280;
   private static final int HEIGHT = 720;
   private static final float QUALITY = 0.82F;
   static final int MOST_BYTES = 430080;
   private static final int ENOUGH = 64;
   private static final float LIGHT = 0.72F;
   private static final int HALF = 24;
   private static final int HIGH = 18;
   private static final ExecutorService WORK = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client base finder photos");
      var1.setDaemon(true);
      var1.setPriority(2);
      return var1;
   });
   private static c.k state = c.k.IDLE;
   private static int lot;
   private static CompletableFuture<List<d6.l>> looking;
   private static final Deque<d6.l> views = new ArrayDeque<>();
   private static class_243 about = class_243.field_1353;
   private static volatile d6.l view;
   private static int frames;
   private static int taken;
   private static long since;
   private static boolean gate;
   private static boolean caught;
   private static boolean hudOff;
   private static boolean culling = true;
   private static final AtomicInteger open = new AtomicInteger();
   private static final List<byte[]> pictures = new ArrayList<>();

   private c() {
   }

   static void begin(class_310 var0, double var1, double var3, double var5) {
      stop();
      class_638 var7 = var0.field_1687;
      if (var7 != null) {
         c.o var8 = new c.o(var7, class_3532.method_15357(var1), class_3532.method_15357(var3), class_3532.method_15357(var5));
         state = c.k.LOOKING;
         about = new class_243(var1, var3, var5);
         since = System.currentTimeMillis();
         looking = CompletableFuture.supplyAsync(() -> d6.find(var8, var8.things(var1, var3, var5), var1, var3, var5), WORK);
      }
   }

   static void tick() {
      long var0 = System.currentTimeMillis();
      switch (state) {
         case LOOKING:
            CompletableFuture var2 = looking;
            if (var2 == null || var0 - since > 3000L) {
               end("no spot for the camera in time");
            } else if (var2.isDone()) {
               looking = null;
               if (var2.isCompletedExceptionally()) {
                  end("could not look for a spot: " + var2.<Throwable>handle((var0x, var1) -> var1).join());
                  return;
               }

               views.addAll((Collection<? extends d6.l>)var2.join());
               if (views.isEmpty()) {
                  yours();
               }

               if (qo.DEV) {
                  views.forEach(var0x -> d0.say("Auto Base Finder: photo from {}", var0x));
               }

               next();
            }
            break;
         case AIMING:
            if (var0 - since > 6500L) {
               d0.say("Auto Base Finder: no picture, {} frames in {} ms", frames, var0 - since);
               next();
            }
            break;
         case SAVING:
            if (open.get() == 0) {
               state = c.k.IDLE;
            } else if (var0 - since > 5000L) {
               end("the picture did not come");
            }
      }
   }

   private static void yours() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (var0 != null) {
         class_243 var1 = var0.method_33571();
         double var2 = about.field_1352 - var1.field_1352;
         double var4 = about.field_1351 - var1.field_1351;
         double var6 = about.field_1350 - var1.field_1350;
         double var8 = Math.hypot(var2, var6);
         views.add(
            new d6.l(
               var1.field_1352,
               var1.field_1351,
               var1.field_1350,
               var8 < 0.3 ? var0.method_36454() : (float)Math.toDegrees(Math.atan2(-var2, var6)),
               (float)class_3532.method_15350(-Math.toDegrees(Math.atan2(var4, var8)), -50.0, 50.0),
               78.0F,
               0.0,
               0.0,
               true
            )
         );
      }
   }

   private static void next() {
      view = views.poll();
      frames = 0;
      since = System.currentTimeMillis();
      state = view == null ? c.k.SAVING : c.k.AIMING;
   }

   private static void end(String var0) {
      d0.say("Auto Base Finder: {}", var0);
      view = null;
      views.clear();
      looking = null;
      state = c.k.IDLE;
   }

   public static boolean busy() {
      return state != c.k.IDLE;
   }

   static List<byte[]> pictures() {
      synchronized (pictures) {
         return pictures.stream().filter(var0 -> var0.length > 0).toList();
      }
   }

   static void stop() {
      lot++;
      state = c.k.IDLE;
      view = null;
      views.clear();
      looking = null;
      taken = 0;
      open.set(0);
      synchronized (pictures) {
         pictures.clear();
      }
   }

   public static d6.l camera() {
      d6.l var0 = view;
      return var0 != null && (!S2349.clean() || gate) ? var0 : null;
   }

   public static float light() {
      return camera() == null ? 0.0F : 0.72F;
   }

   public static boolean frame(class_310 var0, boolean var1) {
      boolean var2 = camera() == null;
      if (var2 != culling) {
         culling = var2;
         d2.set(var2);
      }

      if (state == c.k.AIMING && var1 && var0.field_1687 != null) {
         long var3 = System.currentTimeMillis() - since;
         frames++;
         boolean var5 = frames >= 12 && var3 >= (B0.m39() ? 1600L : 700L) && var0.field_1769.method_3281();
         if (var5 || var3 >= 4000L && frames >= 4) {
            gate = true;
            caught = false;
            hudOff = var0.field_1690.field_1842;
            var0.field_1690.field_1842 = true;
            S2349.begin();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static void drawn(class_310 var0) {
      if (gate && !caught) {
         caught = true;
         int var1 = lot;
         int var2 = taken++;
         synchronized (pictures) {
            pictures.add(new byte[0]);
         }

         open.incrementAndGet();
         class_318.method_1663(var0.method_1522(), var2x -> {
            int var3 = var2x.method_4307();
            int var4 = var2x.method_4323();
            class_1011 var6 = var2x;

            int[] var5;
            try {
               var5 = var6.method_61942();
            } catch (Throwable var10) {
               if (var2x != null) {
                  try {
                     var6.close();
                  } catch (Throwable var9) {
                     var10.addSuppressed(var9);
                  }
               }

               throw var10;
            }

            if (var2x != null) {
               var2x.close();
            }

            if (var1 == lot) {
               WORK.execute(() -> {
                  byte[] var5x = null;

                  try {
                     var5x = develop(var5, var3, var4);
                  } catch (RuntimeException | IOException var9x) {
                     d0.warn("Auto Base Finder could not make a picture", var9x);
                  }

                  synchronized (pictures) {
                     if (var1 == lot) {
                        if (var5x != null && var2 < pictures.size()) {
                           pictures.set(var2, var5x);
                        }

                        open.decrementAndGet();
                     }
                  }
               });
            }
         });
      }
   }

   public static void after() {
      if (gate) {
         gate = false;
         class_310.method_1551().field_1690.field_1842 = hudOff;
         S2349.end();
         if (caught && state == c.k.AIMING) {
            next();
         }
      }
   }

   static byte[] develop(int[] var0, int var1, int var2) throws IOException {
      int var3 = Math.min(var1, var2 * 1280 / 720);
      int var4 = Math.min(var2, var1 * 720 / 1280);
      if (var3 >= 64 && var4 >= 36) {
         int var5 = Math.min(var3, 1280);
         int var6 = Math.max(36, var5 * var4 / var3);
         int var7 = (var1 - var3) / 2;
         int var8 = (var2 - var4) / 2;
         int[] var9 = smaller(var0, var1, var7, var8, var3, var4, var5, var6);
         brighten(var9);
         BufferedImage var10 = new BufferedImage(var5, var6, 1);
         var10.setRGB(0, 0, var5, var6, var9, 0, var5);

         for (float var11 = 0.82F; var11 > 0.3F; var11 -= 0.14F) {
            byte[] var12 = jpeg(var10, var11);
            if (var12.length <= 430080) {
               return var12;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static int[] smaller(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int[] var8 = new int[var6 * var7];

      for (int var9 = 0; var9 < var7; var9++) {
         int var10 = var3 + (int)((long)var9 * var5 / var7);
         int var11 = Math.max(var10 + 1, var3 + (int)((long)(var9 + 1) * var5 / var7));

         for (int var12 = 0; var12 < var6; var12++) {
            int var13 = var2 + (int)((long)var12 * var4 / var6);
            int var14 = Math.max(var13 + 1, var2 + (int)((long)(var12 + 1) * var4 / var6));
            int var15 = 0;
            int var16 = 0;
            int var17 = 0;
            int var18 = 0;

            for (int var19 = var10; var19 < var11; var19++) {
               for (int var20 = var13; var20 < var14; var20++) {
                  int var21 = var0[var19 * var1 + var20];
                  var15 += var21 >> 16 & 0xFF;
                  var16 += var21 >> 8 & 0xFF;
                  var17 += var21 & 0xFF;
                  var18++;
               }
            }

            var8[var9 * var6 + var12] = var15 / var18 << 16 | var16 / var18 << 8 | var17 / var18;
         }
      }

      return var8;
   }

   static void brighten(int[] var0) {
      int[] var1 = new int[256];
      int var2 = 0;

      for (int var6 : var0) {
         int var7 = (var6 >> 16 & 0xFF) * 54 + (var6 >> 8 & 0xFF) * 183 + (var6 & 0xFF) * 19 >> 8;
         if (var7 > 3) {
            var1[var7]++;
            var2++;
         }
      }

      int var15 = 0;

      for (int var16 = 0; var15 < 255 && var16 + var1[var15] < var2 * 0.4; var15++) {
         var16 += var1[var15];
      }

      if (var2 != 0 && var15 < 64) {
         double var17 = Math.max(0.42, Math.log(0.25098039215686274) / Math.log(var15 / 255.0));
         int[] var18 = new int[256];

         for (int var19 = 0; var19 < 256; var19++) {
            var18[var19] = (int)Math.round(Math.pow(var19 / 255.0, var17) * 255.0);
         }

         for (int var20 = 0; var20 < var0.length; var20++) {
            int var8 = var0[var20];
            int var9 = var8 >> 16 & 0xFF;
            int var10 = var8 >> 8 & 0xFF;
            int var11 = var8 & 0xFF;
            int var12 = Math.max(var9, Math.max(var10, var11));
            if (var12 > 0) {
               double var13 = (double)var18[var12] / var12;
               var0[var20] = (int)(var9 * var13) << 16 | (int)(var10 * var13) << 8 | (int)(var11 * var13);
            }
         }
      }
   }

   private static byte[] jpeg(BufferedImage var0, float var1) throws IOException {
      ImageWriter var2 = ImageIO.getImageWritersByFormatName("jpeg").next();
      ByteArrayOutputStream var3 = new ByteArrayOutputStream(327680);

      try (MemoryCacheImageOutputStream var4 = new MemoryCacheImageOutputStream(var3)) {
         ImageWriteParam var5 = var2.getDefaultWriteParam();
         var5.setCompressionMode(2);
         var5.setCompressionQuality(var1);
         var2.setOutput(var4);
         var2.write(null, new IIOImage(var0, null, null), var5);
      } finally {
         var2.dispose();
      }

      return var3.toByteArray();
   }

   private static enum k {
      IDLE,
      LOOKING,
      AIMING,
      SAVING;
   }

   private static final class o implements d6.w {
      private final int x0;
      private final int y0;
      private final int z0;
      private final byte[] cells = new byte[88837];
      private final List<d6.o> things = new ArrayList<>();

      o(class_638 var1, int var2, int var3, int var4) {
         this.x0 = var2 - 24;
         this.y0 = var3 - 18;
         this.z0 = var4 - 24;
         d_ var5 = d_.get();
         z.w[] var6 = (z.w[])((z.w[])EnumValues.values(z.w.class));
         class_2339 var7 = new class_2339();
         int var8 = 0;

         for (int var9 = 0; var9 <= 36; var9++) {
            for (int var10 = 0; var10 <= 48; var10++) {
               for (int var11 = 0; var11 <= 48; var8++) {
                  var7.method_10103(this.x0 + var11, this.y0 + var9, this.z0 + var10);
                  if (!var1.method_31606(var7) && var1.method_8393(var7.method_10263() >> 4, var7.method_10260() >> 4)) {
                     class_2680 var12 = var1.method_8320(var7);
                     if (var12.method_26215()) {
                        this.cells[var8] = 1;
                     } else {
                        int var13 = class_2248.method_9507(var12);
                        byte var14 = var5.space[var13];
                        this.cells[var8] = (byte)(var14 == 9
                           ? 11
                           : (
                              !var12.method_26227().method_15769()
                                 ? 10
                                 : (
                                    var12.method_26216()
                                       ? 3
                                       : (!var12.method_27852(class_2246.field_10260) && !(var12.method_26204() instanceof class_2373) ? 2 : 18)
                                 )
                           ));
                        double var15 = worth(var6[var5.evidence[var13]]);
                        if (var15 > 0.0) {
                           this.things.add(new d6.o(var7.method_10263(), var7.method_10264(), var7.method_10260(), var15));
                        }
                     }
                  }

                  var11++;
               }
            }
         }
      }

      private static double worth(z.w var0) {
         return switch (var0) {
            case SPAWNER -> 6.0;
            case OWN_STORAGE -> 4.5;
            case STORAGE, MACHINE, AUTOMATION, TRANSFER -> 4.0;
            case FARM, BUILT -> 1.0;
            case TORCH, TIMBER -> 0.3;
            default -> 0.0;
         };
      }

      List<d6.o> things(double var1, double var3, double var5) {
         double var7 = 0.0;

         for (d6.o var10 : this.things) {
            var7 += var10.worth();
         }

         if (var7 >= 3.0) {
            return this.things;
         } else {
            ArrayList var16 = new ArrayList<>(this.things);
            int var17 = class_3532.method_15357(var1);
            int var11 = class_3532.method_15357(var3);
            int var12 = class_3532.method_15357(var5);

            for (int var13 = -5; var13 <= 4; var13++) {
               for (int var14 = -8; var14 <= 8; var14++) {
                  for (int var15 = -8; var15 <= 8; var15++) {
                     if (this.at(var17 + var15, var11 + var13, var12 + var14) == 1 && this.at(var17 + var15, var11 + var13 - 1, var12 + var14) == 3) {
                        var16.add(new d6.o(var17 + var15, var11 + var13, var12 + var14, 0.4));
                     }
                  }
               }
            }

            return var16;
         }
      }

      @Override
      public byte at(int var1, int var2, int var3) {
         int var4 = var1 - this.x0;
         int var5 = var2 - this.y0;
         int var6 = var3 - this.z0;
         return var4 >= 0 && var5 >= 0 && var6 >= 0 && var4 <= 48 && var5 <= 36 && var6 <= 48 ? this.cells[(var5 * 49 + var6) * 49 + var4] : 0;
      }
   }
}
