package dev.uwuclient.e;

import dev.uwuclient.qo;
import dev.uwuclient.e7.w;
import dev.uwuclient.er.v;
import java.io.IOException;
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

final class e {
   private static final int MAX = 256;
   private static final float WAIT = 1.6F;
   private static final ExecutorService DECODER = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "uwu client Album Art");
      var1.setDaemon(true);
      var1.setPriority(4);
      return var1;
   });
   private dev.uwuclient.er.m.t current;
   private String currentKey = "";
   private dev.uwuclient.er.m.t previous;
   private float fade = 1.0F;
   private CompletableFuture<e.f> pending;
   private String pendingKey = "";
   private String wanted = "";
   private float waited;
   private int accent = w.PURPLE;
   private int accentTarget = w.PURPLE;

   void want(String var1) {
      if (!var1.equals(this.wanted)) {
         this.wanted = var1;
         this.waited = 0.0F;
      }
   }

   void offer(String var1, byte[] var2) {
      if (!var1.equals(this.currentKey) && !var1.equals(this.pendingKey)) {
         this.pendingKey = var1;
         CompletableFuture<e.f> var3 = this.pending;
         this.pending = CompletableFuture.supplyAsync(() -> decode(var1, var2), DECODER);
         if (var3 != null) {
            var3.thenAccept(var0 -> var0.image().close());
         }
      }
   }

   void update(float var1) {
      CompletableFuture<e.f> var2 = this.pending;
      if (var2 != null && var2.isDone()) {
         this.pending = null;
         this.pendingKey = "";

         try {
            e.f var3 = (e.f)var2.join();
            if (var3.key().equals(this.wanted)) {
               this.show(dev.uwuclient.er.m.t.of("album art", var3.image()), var3.key(), var3.accent());
            } else {
               var3.image().close();
            }
         } catch (Exception var4) {
            qo.LOGGER.debug("Could not decode album art", var4);
         }
      }

      if (!this.wanted.equals(this.currentKey)) {
         this.waited += var1;
         if (this.waited > 1.6F && this.current != null) {
            this.show(null, this.wanted, w.PURPLE);
         }
      }

      if (this.fade < 1.0F) {
         this.fade = Math.min(1.0F, this.fade + var1 / 0.45F);
         if (this.fade >= 1.0F && this.previous != null) {
            this.previous.close();
            this.previous = null;
         }
      }

      if (this.current == null) {
         this.accentTarget = w.PURPLE;
      }

      this.accent = v.lerp(this.accent, this.accentTarget, Math.min(1.0F, var1 * 3.5F));
   }

   private void show(dev.uwuclient.er.m.t var1, String var2, int var3) {
      if (this.previous != null) {
         this.previous.close();
      }

      this.previous = this.current;
      this.current = var1;
      this.currentKey = var2;
      this.fade = this.previous == null && var1 == null ? 1.0F : 0.0F;
      this.accentTarget = var3;
   }

   void clear() {
      this.wanted = "";
      if (this.current != null || this.previous != null) {
         this.show(null, "", w.PURPLE);
      }
   }

   dev.uwuclient.er.m.t current() {
      return this.current;
   }

   dev.uwuclient.er.m.t previous() {
      return this.previous;
   }

   float fade() {
      return this.fade;
   }

   int accent() {
      return this.accent;
   }

   private static e.f decode(String var0, byte[] var1) {
      ByteBuffer var2 = MemoryUtil.memAlloc(var1.length);

      e.f var9;
      try {
         MemoryStack var3 = MemoryStack.stackPush();

         try {
            var2.put(var1).flip();
            IntBuffer var4 = var3.mallocInt(1);
            IntBuffer var5 = var3.mallocInt(1);
            IntBuffer var6 = var3.mallocInt(1);
            ByteBuffer var7 = STBImage.stbi_load_from_memory(var2, var4, var5, var6, 4);
            if (var7 == null) {
               throw new IllegalStateException(new IOException("Unreadable cover: " + STBImage.stbi_failure_reason()));
            }

            try {
               class_1011 var8 = squareAndScale(var7, var4.get(0), var5.get(0));
               var9 = new e.f(var0, var8, accentOf(var8));
            } finally {
               STBImage.stbi_image_free(var7);
            }
         } catch (Throwable var22) {
            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var20) {
                  var22.addSuppressed(var20);
               }
            }

            throw var22;
         }

         if (var3 != null) {
            var3.close();
         }
      } finally {
         MemoryUtil.memFree(var2);
      }

      return var9;
   }

   private static class_1011 squareAndScale(ByteBuffer var0, int var1, int var2) {
      int var3 = Math.min(var1, var2);
      int var4 = (var1 - var3) / 2;
      int var5 = (var2 - var3) / 2;
      int var6 = Math.min(256, var3);
      class_1011 var7 = new class_1011(class_1012.field_4997, var6, var6, false);
      double var8 = (double)var3 / var6;

      for (int var10 = 0; var10 < var6; var10++) {
         int var11 = var5 + (int)Math.floor(var10 * var8);
         int var12 = Math.max(var11 + 1, var5 + (int)Math.floor((var10 + 1) * var8));

         for (int var13 = 0; var13 < var6; var13++) {
            int var14 = var4 + (int)Math.floor(var13 * var8);
            int var15 = Math.max(var14 + 1, var4 + (int)Math.floor((var13 + 1) * var8));
            long var16 = 0L;
            long var18 = 0L;
            long var20 = 0L;
            long var22 = 0L;
            int var24 = 0;

            for (int var25 = var11; var25 < var12; var25++) {
               for (int var26 = var14; var26 < var15; var26++) {
                  int var27 = (var25 * var1 + var26) * 4;
                  var16 += var0.get(var27) & 255;
                  var18 += var0.get(var27 + 1) & 255;
                  var20 += var0.get(var27 + 2) & 255;
                  var22 += var0.get(var27 + 3) & 255;
                  var24++;
               }
            }

            var7.method_61941(var13, var10, (int)(var22 / var24) << 24 | (int)(var16 / var24) << 16 | (int)(var18 / var24) << 8 | (int)(var20 / var24));
         }
      }

      return var7;
   }

   private static int accentOf(class_1011 var0) {
      byte var1 = 24;
      float[] var2 = new float[var1];
      float[] var3 = new float[var1];
      float[] var4 = new float[var1];
      float[] var5 = new float[var1];
      float[] var6 = new float[3];
      float var7 = 0.0F;

      for (byte var8 = 0; var8 < var0.method_4323(); var8 += 2) {
         for (byte var9 = 0; var9 < var0.method_4307(); var9 += 2) {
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
         float var20 = var2[var18] + 0.5F * (var2[(var18 + var1 - 1) % var1] + var2[(var18 + 1) % var1]);
         if (var20 > var17) {
            var17 = var20;
            var16 = var18;
         }
      }

      int var19 = var0.method_4307() / 2 * (var0.method_4323() / 2);
      if (var16 >= 0 && !(var2[var16] <= 0.0F) && !(var7 < var19 * 0.012F)) {
         float var21 = var3[var16] / var2[var16];
         float var22 = var4[var16] / var2[var16];
         float var23 = var5[var16] / var2[var16];
         hsv(var21, var22, var23, var6);
         return hsvToArgb(var6[0], Math.max(0.42F, Math.min(0.82F, var6[1])), Math.max(0.8F, Math.min(0.98F, var6[2])));
      } else {
         return w.PURPLE;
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

   private static int hsvToArgb(float var0, float var1, float var2) {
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

      return v.argb(1.0F, var3, var4, var5);
   }

   private record f(String key, class_1011 image, int accent) {
   }
}
