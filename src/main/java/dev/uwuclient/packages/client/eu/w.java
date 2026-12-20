package dev.uwuclient.packages.client.eu;

import dev.uwuclient.qo;
import dev.uwuclient.e.i.f;
import dev.uwuclient.e.i.m;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.m.t;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.class_1011;
import net.minecraft.class_1011.class_1012;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class w {
   private static final int SIZE = 96;
   private static final ExecutorService DECODER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client music colour");
      var1.setDaemon(true);
      return var1;
   });
   private static long frame = -1L;
   private static long track = Long.MIN_VALUE;
   private static byte[] data;
   private static CompletableFuture<w.v> decoding;
   private static int colour;
   private static t cover;
   private static w.r song;
   private static w.r fake;

   private w() {
   }

   public static int target(int var0) {
      if (!y.INTERFACE.followMusic.enabled()) {
         return var0;
      } else {
         update();
         w.r var1 = song();
         return var1 != null && var1.colour() != 0 ? var1.colour() | 0xFF000000 : var0;
      }
   }

   public static boolean active() {
      if (!y.INTERFACE.followMusic.enabled()) {
         return false;
      } else {
         w.r var0 = song();
         return var0 != null && var0.colour() != 0;
      }
   }

   public static void picked() {
      if (y.INTERFACE.followMusic.enabled()) {
         y.INTERFACE.followMusic.set(false);
      }
   }

   static w.r song() {
      return fake != null ? fake : song;
   }

   static void watch() {
      update();
   }

   private static void update() {
      dev.uwuclient.er.t var0 = dev.uwuclient.er.t.get();
      if (var0.frame() != frame) {
         frame = var0.frame();
         m var1 = m.get();
         var1.keepAlive(false);
         f var2 = var1.state();
         if (var2 != null && !var2.title().isBlank()) {
            if (var2.track() != track) {
               forget();
               track = var2.track();
            }

            CompletableFuture var3 = decoding;
            if (var3 != null && var3.isDone()) {
               decoding = null;

               try {
                  w.v var4 = (w.v)var3.join();
                  if (var4.track() == track) {
                     if (cover != null) {
                        cover.close();
                     }

                     cover = t.of("uwu client music cover", var4.image());
                     colour = var4.colour();
                  } else {
                     var4.image().close();
                  }
               } catch (RuntimeException var8) {
                  qo.LOGGER.debug("Could not decode a cover for the music colour", var8);
               }
            }

            m.i var9 = var1.artwork();
            if (var9 != null && var9.track() == track && var9.data() != data && decoding == null) {
               byte[] var5 = var9.data();
               data = var5;
               long var6 = track;
               decoding = CompletableFuture.supplyAsync(() -> decode(var6, var5), DECODER);
            }

            dev.uwuclient.e.q var10 = dev.uwuclient.e.q.get();
            song = new w.r(track, var10.shown(var2.title()), var10.shown(var2.artist()), var2.playing(), colour, cover);
         } else {
            forget();
            song = null;
         }
      }
   }

   private static void forget() {
      track = Long.MIN_VALUE;
      data = null;
      colour = 0;
      if (cover != null) {
         cover.close();
         cover = null;
      }

      CompletableFuture<w.v> var0 = decoding;
      decoding = null;
      if (var0 != null) {
         var0.thenAccept(var0x -> var0x.image().close());
      }
   }

   private static w.v decode(long var0, byte[] var2) {
      ByteBuffer var3 = MemoryUtil.memAlloc(var2.length);

      w.v var10;
      try {
         MemoryStack var4 = MemoryStack.stackPush();

         try {
            var3.put(var2).flip();
            IntBuffer var5 = var4.mallocInt(1);
            IntBuffer var6 = var4.mallocInt(1);
            IntBuffer var7 = var4.mallocInt(1);
            ByteBuffer var8 = STBImage.stbi_load_from_memory(var3, var5, var6, var7, 4);
            if (var8 == null) {
               throw new IllegalStateException("Unreadable cover: " + STBImage.stbi_failure_reason());
            }

            try {
               class_1011 var9 = square(var8, var5.get(0), var6.get(0));
               var10 = new w.v(var0, var9, vivid(var9));
            } finally {
               STBImage.stbi_image_free(var8);
            }
         } catch (Throwable var23) {
            if (var4 != null) {
               try {
                  var4.close();
               } catch (Throwable var21) {
                  var23.addSuppressed(var21);
               }
            }

            throw var23;
         }

         if (var4 != null) {
            var4.close();
         }
      } finally {
         MemoryUtil.memFree(var3);
      }

      return var10;
   }

   private static class_1011 square(ByteBuffer var0, int var1, int var2) {
      int var3 = Math.min(var1, var2);
      int var4 = (var1 - var3) / 2;
      int var5 = (var2 - var3) / 2;
      int var6 = Math.min(96, var3);
      class_1011 var7 = new class_1011(class_1012.field_4997, var6, var6, false);
      double var8 = (double)var3 / var6;

      for (int var10 = 0; var10 < var6; var10++) {
         int var11 = var5 + (int)(var10 * var8);
         int var12 = Math.max(var11 + 1, var5 + (int)((var10 + 1) * var8));

         for (int var13 = 0; var13 < var6; var13++) {
            int var14 = var4 + (int)(var13 * var8);
            int var15 = Math.max(var14 + 1, var4 + (int)((var13 + 1) * var8));
            long var16 = 0L;
            long var18 = 0L;
            long var20 = 0L;
            long var22 = 0L;

            for (int var24 = var11; var24 < var12; var24++) {
               for (int var25 = var14; var25 < var15; var25++) {
                  int var26 = (var24 * var1 + var25) * 4;
                  var16 += var0.get(var26) & 255;
                  var18 += var0.get(var26 + 1) & 255;
                  var20 += var0.get(var26 + 2) & 255;
                  var22++;
               }
            }

            var7.method_61941(var13, var10, 0xFF000000 | (int)(var16 / var22) << 16 | (int)(var18 / var22) << 8 | (int)(var20 / var22));
         }
      }

      return var7;
   }

   private static int vivid(class_1011 var0) {
      byte var1 = 24;
      float[] var2 = new float[var1];
      float[] var3 = new float[var1];
      float[] var4 = new float[var1];
      float[] var5 = new float[var1];
      float[] var6 = new float[3];
      float var7 = 0.0F;

      for (int var8 = 0; var8 < var0.method_4323(); var8++) {
         for (int var9 = 0; var9 < var0.method_4307(); var9++) {
            int var10 = var0.method_61940(var9, var8);
            float var11 = (var10 >> 16 & 0xFF) / 255.0F;
            float var12 = (var10 >> 8 & 0xFF) / 255.0F;
            float var13 = (var10 & 0xFF) / 255.0F;
            hsv(var11, var12, var13, var6);
            if (!(var6[1] < 0.2F) && !(var6[2] < 0.18F)) {
               float var14 = var6[1] * var6[1] * var6[2];
               int var15 = Math.min(var1 - 1, (int)(var6[0] * var1));
               var2[var15] += var14;
               var3[var15] += var11 * var14;
               var4[var15] += var12 * var14;
               var5[var15] += var13 * var14;
               var7 += var14;
            }
         }
      }

      int var16 = -1;
      float var17 = 0.0F;

      for (int var18 = 0; var18 < var1; var18++) {
         float var19 = var2[var18] + 0.5F * (var2[(var18 + var1 - 1) % var1] + var2[(var18 + 1) % var1]);
         if (var19 > var17) {
            var17 = var19;
            var16 = var18;
         }
      }

      if (var16 >= 0 && !(var2[var16] <= 0.0F) && !(var7 < var0.method_4307() * var0.method_4323() * 0.012F)) {
         hsv(var3[var16] / var2[var16], var4[var16] / var2[var16], var5[var16] / var2[var16], var6);
         return hsvToRgb(var6[0], Math.max(0.42F, Math.min(0.82F, var6[1])), Math.max(0.8F, Math.min(0.98F, var6[2])));
      } else {
         return 0;
      }
   }

   private static void hsv(float var0, float var1, float var2, float[] var3) {
      float var4 = Math.max(var0, Math.max(var1, var2));
      float var5 = Math.min(var0, Math.min(var1, var2));
      float var6 = var4 - var5;
      float var7;
      if (var6 <= 1.0E-6F) {
         var7 = 0.0F;
      } else if (var4 == var0) {
         var7 = ((var1 - var2) / var6 + (var1 < var2 ? 6 : 0)) / 6.0F;
      } else if (var4 == var1) {
         var7 = ((var2 - var0) / var6 + 2.0F) / 6.0F;
      } else {
         var7 = ((var0 - var1) / var6 + 4.0F) / 6.0F;
      }

      var3[0] = var7;
      var3[1] = var4 <= 0.0F ? 0.0F : var6 / var4;
      var3[2] = var4;
   }

   private static int hsvToRgb(float var0, float var1, float var2) {
      int var6 = (int)Math.floor(var0 * 6.0F) % 6;
      float var7 = var0 * 6.0F - (float)Math.floor(var0 * 6.0F);
      float var8 = var2 * (1.0F - var1);
      float var9 = var2 * (1.0F - var7 * var1);
      float var10 = var2 * (1.0F - (1.0F - var7) * var1);
      float var3;
      float var4;
      float var5;
      switch (var6) {
         case 0:
            var3 = var2;
            var4 = var10;
            var5 = var8;
            break;
         case 1:
            var3 = var9;
            var4 = var2;
            var5 = var8;
            break;
         case 2:
            var3 = var8;
            var4 = var2;
            var5 = var10;
            break;
         case 3:
            var3 = var8;
            var4 = var9;
            var5 = var2;
            break;
         case 4:
            var3 = var10;
            var4 = var8;
            var5 = var2;
            break;
         default:
            var3 = var2;
            var4 = var8;
            var5 = var9;
      }

      return 0xFF000000 | Math.round(var3 * 255.0F) << 16 | Math.round(var4 * 255.0F) << 8 | Math.round(var5 * 255.0F);
   }

   static void devSong(String var0, String var1, int var2, boolean var3) {
      if (fake != null && fake.cover() != null) {
         fake.cover().close();
      }

      if (var0 == null) {
         fake = null;
      } else {
         class_1011 var4 = new class_1011(class_1012.field_4997, 96, 96, false);
         int var5 = 0xFF000000 | (int)((var2 >> 16 & 0xFF) * 0.22F) << 16 | (int)((var2 >> 8 & 0xFF) * 0.22F) << 8 | (int)((var2 & 0xFF) * 0.22F);

         for (int var6 = 0; var6 < 96; var6++) {
            for (int var7 = 0; var7 < 96; var7++) {
               float var8 = var7 - 59.52F;
               float var9 = var6 - 36.48F;
               float var10 = (float)Math.sqrt(var8 * var8 + var9 * var9) < 19.2F ? 1.0F : 0.0F;
               float var11 = Math.min(1.0F, Math.max(0.0F, (var6 - 9.6F) / 86.399994F));
               int var12 = dev.uwuclient.er.v.lerp(var2 | 0xFF000000, var5, var11);
               var4.method_61941(var7, var6, var10 > 0.0F ? dev.uwuclient.er.v.lerp(var2 | 0xFF000000, -1, 0.55F) : var12);
            }
         }

         fake = new w.r(var0.hashCode(), var0, var1, var3, vivid(var4), t.of("uwu client dev cover", var4));
      }
   }

record r(long key, String title, String artist, boolean playing, int colour, t cover) {
}

   private record v(long track, class_1011 image, int colour) {
}
}
