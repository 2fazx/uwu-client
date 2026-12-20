package dev.uwuclient.en;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.qo;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalDouble;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class w {
   public static final class_2960 ALBEDO = qo.id("wings/feathers");
   public static final class_2960 GLOW = qo.id("wings/glow");
   private static final int LEVELS = 5;
   private static CompletableFuture<w.n> painting;
   private static long paintedFrom;
   private static volatile long paintMillis;
   private static w.a albedo;
   private static w.a glow;
   private static class_12137 sampler;
   private static boolean broken;

   private w() {
   }

   public static void prepare() {
      if (painting == null && albedo == null && !broken) {
         paintedFrom = System.nanoTime();
         painting = CompletableFuture.supplyAsync(() -> {
            long var0 = System.nanoTime();
            int[][] var2 = m.paint();
            w.n var3 = new w.n(levels(var2[0], 2048, 1024), levels(var2[1], 1024, 512));
            paintMillis = (System.nanoTime() - var0) / 1000000L;
            return var3;
         });
      }
   }

   public static boolean ready() {
      if (albedo != null) {
         return true;
      } else if (broken) {
         return false;
      } else {
         prepare();
         if (painting != null && painting.isDone()) {
            try {
               w.n var0 = painting.join();
               painting = null;
               GpuDevice var1 = RenderSystem.getDevice();
               if (sampler == null) {
                  int var2 = Math.max(1, Math.min(8, var1.getMaxSupportedAnisotropy()));
                  sampler = var1.createSampler(
                     AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, var2, OptionalDouble.empty()
                  );
               }

               try {
                  albedo = new w.a("uwu client wing feathers", var0.albedo, sampler);
                  glow = new w.a("uwu client wing glow", var0.glow, sampler);
               } finally {
                  var0.close();
               }

               class_310 var8 = class_310.method_1551();
               var8.method_1531().method_4616(ALBEDO, albedo);
               var8.method_1531().method_4616(GLOW, glow);
               qo.LOGGER
                  .info(
                     "uwu client wings: feathers painted in {} ms, on the GPU {} ms after they were asked for",
                     paintMillis,
                     (System.nanoTime() - paintedFrom) / 1000000L
                  );
               return true;
            } catch (Exception var7) {
               qo.LOGGER.error("uwu client wings: the feathers could not be made", var7);
               broken = true;
               return false;
            }
         } else {
            return false;
         }
      }
   }

   static GpuTextureView albedoView() {
      return albedo == null ? null : albedo.method_71659();
   }

   static GpuTextureView glowView() {
      return glow == null ? null : glow.method_71659();
   }

   static class_12137 sampler() {
      return sampler;
   }

   static void dump(Path var0) throws IOException {
      int[][] var1 = m.paint();
      Files.createDirectories(var0);
      save(var1[0], 2048, 1024, var0.resolve("feathers.png"));
      save(var1[1], 1024, 512, var0.resolve("glow.png"));
   }

   private static void save(int[] var0, int var1, int var2, Path var3) throws IOException {
      class_1011 var4 = new class_1011(var1, var2, false);

      try {
         for (int var5 = 0; var5 < var2; var5++) {
            for (int var6 = 0; var6 < var1; var6++) {
               var4.method_61941(var6, var5, var0[var5 * var1 + var6]);
            }
         }

         var4.method_4314(var3);
      } catch (Throwable var8) {
         try {
            var4.close();
         } catch (Throwable var7) {
            var8.addSuppressed(var7);
         }

         throw var8;
      }

      var4.close();
   }

   private static class_1011[] levels(int[] var0, int var1, int var2) {
      class_1011[] var3 = new class_1011[5];
      int var4 = var1;
      int var5 = var2;
      int[] var6 = var0;

      for (int var7 = 0; var7 < 5; var7++) {
         class_1011 var8 = new class_1011(var4, var5, false);

         for (int var9 = 0; var9 < var5; var9++) {
            for (int var10 = 0; var10 < var4; var10++) {
               var8.method_61941(var10, var9, var6[var9 * var4 + var10]);
            }
         }

         var3[var7] = var8;
         if (var7 + 1 < 5) {
            var6 = m.halve(var6, var4, var5);
            var4 = Math.max(1, var4 / 2);
            var5 = Math.max(1, var5 / 2);
         }
      }

      return var3;
   }

   private static final class a extends class_1044 {
      a(String var1, class_1011[] var2, class_12137 var3) {
         GpuDevice var4 = RenderSystem.getDevice();
         this.field_56974 = var4.createTexture(() -> var1, 5, TextureFormat.RGBA8, var2[0].method_4307(), var2[0].method_4323(), 1, var2.length);
         this.field_60597 = var4.createTextureView(this.field_56974);
         this.field_63613 = var3;
         CommandEncoder var5 = var4.createCommandEncoder();

         for (int var6 = 0; var6 < var2.length; var6++) {
            class_1011 var7 = var2[var6];
            var5.writeToTexture(this.field_56974, var7, var6, 0, 0, 0, var7.method_4307(), var7.method_4323(), 0, 0);
         }
      }
   }

   private record n(class_1011[] albedo, class_1011[] glow) {
      void close() {
         for (class_1011 var4 : this.albedo) {
            var4.close();
         }

         for (class_1011 var8 : this.glow) {
            var8.close();
         }
      }
   }
}
