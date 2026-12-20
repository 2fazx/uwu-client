package dev.uwuclient.packages.client.e2;

import dev.uwuclient.qo;
import dev.uwuclient.e2.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.m.t;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.packages.client.o2.f;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Stream;
import javax.imageio.ImageIO;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1011;
import net.minecraft.class_156;

public final class p {
   private static final Set<String> READABLE = Set.of(
      NativeModuleVault.literal(p.class, "FEyEPDu4gvmNub00Ux8JUFbrkjBeMa9Kvyws2XRi1g=="),
      NativeModuleVault.literal(p.class, "ISNHAVScVsxXdCSiT+b7Iu4m5o/WQS7BDg+LtOrsRA=="),
      NativeModuleVault.literal(p.class, "9tPSfCw+BROHi4O5JEY52jSUEhBDHFqXjKL/iyhOj3E="),
      NativeModuleVault.literal(p.class, "NwNqwqrmWp5nz/BVHgGOIVohCS1TzJUVgSf72AeRLuk="),
      NativeModuleVault.literal(p.class, "5+SaVMh5v8xzKvMrF+JZ9Xkd2is9cvnPPcF6hrBS4w=="),
      NativeModuleVault.literal(p.class, "UT8SpaGis1puoJ/I5XD0C3wvxqgMe6Xea3/MO1/FZA=="),
      NativeModuleVault.literal(p.class, "bHE67Y5hjTWdyq3RsumoAnOrvjEYOWUXJZNB9o8GHA==")
   );
   private static final Set<String> UNREADABLE = Set.of(
      NativeModuleVault.literal(p.class, "OpvtDyA6EEkTrOXZ5bDDrwzYyWj+MR653dfv8ZV+u7A="),
      NativeModuleVault.literal(p.class, "NDdxWj6BijCeMxuM7Bx7yGX8qWncucFPXNKVjJAAEWM="),
      NativeModuleVault.literal(p.class, "T6BpN2PACTWBlrDHnJeLvu8cki6ihRbDjz84wzIsc5I="),
      NativeModuleVault.literal(p.class, "6eEjQwAHxQ4fUsiNqAbnU3N2SFeNrm2aYlzXlDIfycs="),
      NativeModuleVault.literal(p.class, "A39lhrET8eJjgmNGIPY+/2DCZahKzKCMGWpA10nsfA=="),
      NativeModuleVault.literal(p.class, "lFUm49dSrQb7WjPNBnBLiDYlCKvy9g8fljldelb1yVg="),
      NativeModuleVault.literal(p.class, "XXPKADS0LPUtr9yyHap2yS5XdGHnmyBchWZt77/P4Q==")
   );
   private static final int SHORT_SIDE = 640;
   private static final long MAX_BYTES = 62914560L;
   private static final float MAX_ZOOM = 4.0F;
   private static final ExecutorService IO = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client Photo");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private static t texture;
   private static int width = 1;
   private static int height = 1;
   private static float changedAt = -100.0F;
   private static long lastScan;
   private static final AtomicReference<p.d> READY = new AtomicReference<>();
   private static volatile boolean scanning;
   private static volatile boolean reading;
   private static volatile String problem;
   private static final Set<String> FAILED = ConcurrentHashMap.newKeySet();
   private static String handed = NativeModuleVault.literal(p.class, "0PSjPhDrENM3BwTBd1+P3/F/jzpxofOMRBifPg==");
   private static boolean scannedOnce;

   private p() {
   }

   public static Path folder() {
      return FabricLoader.getInstance().getGameDir().resolve("uwuclient").resolve("photo");
   }

   public static void init() {
      i.load();
      requestScan();
   }

   public static void update() {
      p.d var0 = READY.getAndSet(null);
      if (var0 != null) {
         apply(var0);
      }

      if (!scanning && System.nanoTime() - lastScan > 1000000000L) {
         requestScan();
      }
   }

   public static boolean present() {
      update();
      return texture != null;
   }

   public static float changedAt() {
      return changedAt;
   }

   public static boolean busy() {
      return reading;
   }

   public static String problem() {
      return problem;
   }

   public static float aspect() {
      return (float)width / height;
   }

   private static void requestScan() {
      lastScan = System.nanoTime();
      scanning = true;
      IO.execute(() -> {
         try {
            scan();
         } catch (RuntimeException var4) {
            qo.LOGGER.error("Could not look for a profile photo", var4);
         } finally {
            scanning = false;
         }
      });
   }

   private static void apply(p.d var0) {
      if (texture != null) {
         texture.close();
         texture = null;
      }

      if (var0.image() != null) {
         width = var0.image().method_4307();
         height = var0.image().method_4323();
         texture = t.of("profile photo", var0.image());
         if (var0.fresh() || !i.framed) {
            resetFrame();
         }
      }

      changedAt = dev.uwuclient.er.t.get().time();
      i.save();
   }

   private static void scan() {
      List<p.x> var0 = list(folder());
      String var1 = i.photo;
      p.x var2 = null;
      p.x var3 = null;

      for (p.x var5 : var0) {
         if (var5.key().equals(var1)) {
            var2 = var5;
         }
      }

      for (p.x var10 : var0) {
         if (var10 != var2 && !FAILED.contains(var10.key()) && (var3 == null || var10.added() > var3.added())) {
            var3 = var10;
         }
      }

      if (var3 != null) {
         class_1011 var8 = read(var3);
         if (var8 != null) {
            i.photo = var3.key();
            handed = var3.key();
            hand(new p.d(var3.key(), var8, true));

            for (p.x var6 : var0) {
               if (var6 != var3 && READABLE.contains(var6.extension())) {
                  moveToPrevious(var6.path());
               }
            }

            scannedOnce = true;
            return;
         }
      }

      if (var2 == null) {
         i.photo = "";
         if (!handed.isEmpty() || !scannedOnce) {
            handed = "";
            hand(new p.d("", null, false));
         }
      } else if (!var2.key().equals(handed)) {
         class_1011 var9 = read(var2);
         if (var9 != null) {
            handed = var2.key();
            hand(new p.d(var2.key(), var9, false));
         }
      }

      scannedOnce = true;
   }

   private static void hand(p.d var0) {
      p.d var1 = READY.getAndSet(var0);
      if (var1 != null && var1.image() != null) {
         var1.image().close();
      }
   }

   private static class_1011 read(p.x var0) {
      if (!READABLE.contains(var0.extension())) {
         FAILED.add(var0.key());
         problem = "This kind of picture is not supported. Use a PNG or a JPG.";
         return null;
      } else {
         reading = true;

         Object var1;
         try {
            if (Files.size(var0.path()) <= 62914560L) {
               v.d var11 = v.decode(Files.readAllBytes(var0.path()), 640);
               class_1011 var12 = new class_1011(var11.width(), var11.height(), false);
               int[] var3 = var11.argb();

               for (int var4 = 0; var4 < var11.height(); var4++) {
                  for (int var5 = 0; var5 < var11.width(); var5++) {
                     var12.method_61941(var5, var4, var3[var4 * var11.width() + var5]);
                  }
               }

               problem = null;
               return var12;
            }

            FAILED.add(var0.key());
            problem = "That picture is too large. Use one under 60 MB.";
            var1 = null;
         } catch (RuntimeException | IOException var9) {
            FAILED.add(var0.key());
            problem = "That picture could not be read. Try another PNG or JPG.";
            qo.LOGGER.warn("Could not read the picture {}: {}", var0.path(), var9.getMessage());
            return null;
         } finally {
            reading = false;
         }

         return (class_1011)var1;
      }
   }

   private static List<p.x> list(Path var0) {
      ArrayList var1 = new ArrayList();
      if (!Files.isDirectory(var0)) {
         return var1;
      } else {
         try (Stream<Path> var2 = Files.list(var0)) {
            for (Path var4 : var2.toList()) {
               String var5 = var4.getFileName().toString();
               if (!var5.startsWith(".") && !var5.startsWith("~$")) {
                  try {
                     BasicFileAttributes var6 = Files.readAttributes(var4, BasicFileAttributes.class);
                     if (var6.isRegularFile() && var6.size() != 0L) {
                        p.x var7 = new p.x(
                           var4,
                           var5,
                           var5 + "|" + var6.size() + "|" + var6.lastModifiedTime().toMillis(),
                           Math.max(var6.creationTime().toMillis(), var6.lastModifiedTime().toMillis())
                        );
                        if (READABLE.contains(var7.extension()) || UNREADABLE.contains(var7.extension())) {
                           var1.add(var7);
                        }
                     }
                  } catch (IOException var9) {
                  }
               }
            }
         } catch (IOException var11) {
            qo.LOGGER.warn("Could not look into {}: {}", var0, var11.getMessage());
         }

         return var1;
      }
   }

   private static void moveToPrevious(Path var0) {
      try {
         Path var1 = Files.createDirectories(var0.resolveSibling("previous"));
         Files.move(var0, unique(var1, var0.getFileName().toString()));
      } catch (IOException var2) {
         qo.LOGGER.warn("Could not move {} to previous: {}", var0, var2.getMessage());
      }
   }

   private static Path unique(Path var0, String var1) {
      Path var2 = var0.resolve(var1);
      int var3 = var1.lastIndexOf(46);
      String var4 = var3 < 0 ? var1 : var1.substring(0, var3);
      String var5 = var3 < 0 ? "" : var1.substring(var3);

      for (int var6 = 2; Files.exists(var2); var6++) {
         var2 = var0.resolve(var4 + " (" + var6 + ")" + var5);
      }

      return var2;
   }

   public static void openFolder() {
      Path var0 = folder();

      try {
         Files.createDirectories(var0);
      } catch (IOException var2) {
         qo.LOGGER.warn("Could not make {}: {}", var0, var2.getMessage());
      }

      class_156.method_668().method_60932(var0);
      lastScan = 0L;
   }

   public static boolean importFiles(List<Path> var0) {
      Path var1 = null;

      for (Path var3 : var0) {
         String var4 = var3.getFileName().toString().toLowerCase(Locale.ROOT);
         int var5 = var4.lastIndexOf(46);
         String var6 = var5 < 0 ? "" : var4.substring(var5 + 1);
         if (Files.isRegularFile(var3) && (READABLE.contains(var6) || UNREADABLE.contains(var6))) {
            var1 = var3;
            break;
         }
      }

      if (var1 == null) {
         problem = "That is not a picture. Use a PNG or a JPG.";
         return false;
      } else {
         Path var7 = var1;
         scanning = true;
         IO.execute(() -> {
            try {
               Path var1x = Files.createDirectories(folder());
               Path var2 = unique(var1x, var7.getFileName().toString());
               Files.copy(var7, var2);
               Files.setLastModifiedTime(var2, FileTime.from(Instant.now()));
               scan();
            } catch (RuntimeException | IOException var6x) {
               problem = "That picture could not be copied.";
               qo.LOGGER.warn("Could not copy {} to the photo folder: {}", var7, var6x.getMessage());
            } finally {
               scanning = false;
               lastScan = System.nanoTime();
            }
         });
         return true;
      }
   }

   public static void remove() {
      String var0 = i.photo;
      p.d var1 = READY.getAndSet(null);
      if (var1 != null && var1.image() != null) {
         var1.image().close();
      }

      if (texture != null) {
         texture.close();
         texture = null;
      }

      changedAt = dev.uwuclient.er.t.get().time();
      problem = null;
      IO.execute(() -> {
         for (p.x var2 : list(folder())) {
            if (var2.key().equals(var0)) {
               moveToPrevious(var2.path());
            }
         }

         i.photo = "";
         handed = "";
         i.save();
      });
   }

   private static float[] window() {
      float var0 = Math.min(width, height) / i.zoom;
      float var1 = var0 / 2.0F / width;
      float var2 = var0 / 2.0F / height;
      float var3 = clamp(i.centreX, var1, 1.0F - var1);
      float var4 = clamp(i.centreY, var2, 1.0F - var2);
      return new float[]{var3 - var1, var4 - var2, var3 + var1, var4 + var2};
   }

   public static void pan(float var0, float var1) {
      float var2 = Math.min(width, height) / i.zoom;
      i.centreX = i.centreX - var0 * var2 / width;
      i.centreY = i.centreY - var1 * var2 / height;
      i.framed = true;
      keepInside();
   }

   public static void zoom(float var0, float var1, float var2) {
      float var3 = Math.min(width, height) / i.zoom;
      float var4 = i.centreX + var1 * var3 / width;
      float var5 = i.centreY + var2 * var3 / height;
      i.zoom = clamp(i.zoom * var0, 1.0F, 4.0F);
      float var6 = Math.min(width, height) / i.zoom;
      i.centreX = var4 - var1 * var6 / width;
      i.centreY = var5 - var2 * var6 / height;
      i.framed = true;
      keepInside();
   }

   public static float zoomLevel() {
      return i.zoom;
   }

   public static void resetFrame() {
      i.zoom = 1.0F;
      i.centreX = 0.5F;
      i.centreY = height > width * 1.05F ? 0.42F : 0.5F;
      i.framed = false;
      keepInside();
   }

   public static boolean framedByHand() {
      return i.framed;
   }

   public static void saveFrame() {
      i.save();
   }

   public static CompletableFuture<String> websitePortrait() {
      String var0 = i.photo;
      float var1 = i.centreX;
      float var2 = i.centreY;
      float var3 = i.zoom;
      return CompletableFuture.supplyAsync(() -> {
         if (var0.isEmpty()) {
            return "";
         } else {
            try {
               for (p.x var5 : list(folder())) {
                  if (var5.key().equals(var0)) {
                     return croppedJpeg(var5, var1, var2, var3);
                  }
               }

               return "";
            } catch (RuntimeException | IOException var6) {
               return null;
            }
         }
      }, IO);
   }

   private static String croppedJpeg(p.x var0, float var1, float var2, float var3) throws IOException {
      byte[] var4;
      try (InputStream var5 = Files.newInputStream(var0.path())) {
         var4 = var5.readNBytes(62914561);
      }

      if (var4.length > 62914560L) {
         return null;
      } else {
         v.d var22 = v.decode(var4, 640);
         int var6 = var22.width();
         int var7 = var22.height();
         int var8 = Math.max(1, Math.round(Math.min(var6, var7) / Math.max(1.0F, var3)));
         int var9 = Math.clamp((long)Math.round(var1 * var6 - var8 / 2.0F), 0, var6 - var8);
         int var10 = Math.clamp((long)Math.round(var2 * var7 - var8 / 2.0F), 0, var7 - var8);
         BufferedImage var11 = new BufferedImage(var8, var8, 2);
         var11.setRGB(0, 0, var8, var8, var22.argb(), var10 * var6 + var9, var6);
         short var12 = 160;
         BufferedImage var13 = new BufferedImage(var12, var12, 1);
         Graphics2D var14 = var13.createGraphics();

         try {
            var14.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            var14.drawImage(var11, 0, 0, var12, var12, null);
         } finally {
            var14.dispose();
         }

         ByteArrayOutputStream var15 = new ByteArrayOutputStream();
         return ImageIO.write(var13, "jpeg", var15) && var15.size() <= 32768 ? Base64.getEncoder().encodeToString(var15.toByteArray()) : null;
      }
   }

   private static void keepInside() {
      float var0 = Math.min(width, height) / i.zoom;
      float var1 = var0 / 2.0F / width;
      float var2 = var0 / 2.0F / height;
      i.centreX = clamp(i.centreX, var1, 1.0F - var1);
      i.centreY = clamp(i.centreY, var2, 1.0F - var2);
   }

   public static boolean draw(w var0, float var1, float var2, float var3, float var4, int var5) {
      update();
      if (texture == null) {
         return false;
      } else {
         float[] var6 = window();
         var0.image(texture.view(), texture.sampler(), true, var1, var2, var3, var3, var6[0], var6[1], var6[2], var6[3], var4, var5);
         return true;
      }
   }

   public static void drawOrInitial(w var0, float var1, float var2, float var3, String var4) {
      if (!draw(var0, var1 - var3 / 2.0F, var2 - var3 / 2.0F, var3, var3 / 2.0F, -1)) {
         initial(var0, var1, var2, var3, var4);
      }
   }

   public static void initial(w var0, float var1, float var2, float var3, String var4) {
      float var5 = var3 / 2.0F;
      var0.roundRectGradient(var1 - var5, var2 - var5, var3, var3, var5, 135.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
      var0.roundRectCorners(var1 - var5, var2 - var5, var3, var3, var5, 822083583, 352321535, 16777215, 16777215);
      String var6 = initialOf(var4);
      if (var6.isEmpty()) {
         var0.icon("user-round", var1, var2, var3 * 0.44F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT, 0.92F));
      } else {
         f.pause();
         var0.text(y.SEMIBOLD, var6, var1, var2 + var3 * 0.02F, var3 * 0.44F, dev.uwuclient.e7.w.TEXT, b.CENTER, z.MIDDLE);
         f.resume();
      }
   }

   public static String initialOf(String var0) {
      int var1 = 0;

      while (var1 < var0.length()) {
         int var2 = var0.codePointAt(var1);
         if (Character.isLetterOrDigit(var2)) {
            return new String(Character.toChars(var2)).toUpperCase(Locale.ROOT);
         }

         var1 += Character.charCount(var2);
      }

      return "";
   }

   private static float clamp(float var0, float var1, float var2) {
      return var2 < var1 ? (var1 + var2) / 2.0F : (var0 < var1 ? var1 : Math.min(var0, var2));
   }

private record d(String key, class_1011 image, boolean fresh) {
}

   private record x(Path path, String name, String key, long added) {
      String extension() {
         int var1 = this.name.lastIndexOf(46);
         return var1 < 0 ? "" : this.name.substring(var1 + 1).toLowerCase(Locale.ROOT);
      }

}
}