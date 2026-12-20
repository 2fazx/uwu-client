package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.qs.t;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

public final class f {
   private static final int MIRRORS = 3;
   private static final int HEIGHT = 48;
   private static final int MAX_BODIES = 32;
   private static final long PAUSE_NS = 45000000L;
   private static final double REACH = 70.0;
   private static final float[] MIRROR_UV = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};
   private static final GpuTexture[] textures = new GpuTexture[3];
   private static final GpuTextureView[] views = new GpuTextureView[3];
   private static final boolean[] ready = new boolean[3];
   private static ByteBuffer bytes;
   private static CompletableFuture<f.b> job;
   private static class_638 level;
   private static long nextJob;
   private static int nextMirror;
   private static boolean devEnabled = true;

   private f() {
   }

   public static boolean capturing() {
      return false;
   }

   public static void devEnabled(boolean var0) {
      devEnabled = var0;
   }

   static void update(float var0, o.p var1) {
      class_310 var2 = class_310.method_1551();
      if (job != null && job.isDone()) {
         f.b var3 = null;

         try {
            var3 = job.join();
         } catch (RuntimeException var21) {
         }

         job = null;
         if (var3 != null) {
            show(var3);
         }
      }

      if (var2.field_1687 != level) {
         level = var2.field_1687;
         Arrays.fill(ready, false);
      }

      long var22 = System.nanoTime();
      if (job == null
         && var22 >= nextJob
         && var2.field_1687 != null
         && var2.field_1724 != null
         && devEnabled
         && !dev.uwuclient.eb.y.MOUNTS.quality.is("Performance")) {
         List var5 = xk.spec().mirrors();
         int var6 = Math.min(var5.size(), 3);
         int var7 = -1;

         for (int var8 = 0; var8 < var6 && var7 < 0; var8++) {
            int var9 = (nextMirror + var8) % var6;
            if (inView((t.l)var5.get(var9), var0)) {
               var7 = var9;
            }
         }

         if (var7 >= 0) {
            nextMirror = (var7 + 1) % var6;
            nextJob = var22 + 45000000L;
            t.l var23 = (t.l)var5.get(var7);
            Vector3f var24 = var23.center();
            class_243 var10 = n.worldPoint(var24.x, var24.y, var24.z, var0);
            float var11 = xk.yaw(var0) + var23.yaw();
            float var12 = var23.fov();
            float var13 = Math.clamp(var23.width() / var23.height(), 1.5F, 4.2F);
            int var14 = var7;
            int var15 = Math.round(48.0F * var13);
            float var16 = Math.clamp(var1.sunStrength, 0.0F, 1.0F);
            int var17 = display(var1.skyTop);
            int var18 = display(var1.skyEdge);
            List var19 = bodies(var2, var10);
            class_638 var20 = var2.field_1687;
            job = CompletableFuture.supplyAsync(() -> trace(var20, var14, var15, 48, var10, var11, var12, var13, var16, var17, var18, var19));
         }
      }
   }

   private static boolean inView(t.l var0, float var1) {
      class_4184 var2 = class_310.method_1551().field_1773.method_19418();
      Vector3f var3 = var0.center();
      class_243 var4 = n.worldPoint(var3.x, var3.y, var3.z, var1).method_1020(var2.method_71156()).method_1029();
      Vector3fc var5 = var2.method_19335();
      return var4.field_1352 * var5.x() + var4.field_1351 * var5.y() + var4.field_1350 * var5.z() > 0.3;
   }

   private static List<f.u> bodies(class_310 var0, class_243 var1) {
      ArrayList var2 = new ArrayList();

      for (class_1297 var4 : var0.field_1687.method_18112()) {
         if (var4 != var0.field_1724 && var4 instanceof class_1309 && !var4.method_5767() && !(var4.method_5707(var1) > 4900.0)) {
            var2.add(new f.u(var4.method_5829(), var4 instanceof class_1657 ? 5009320 : 8022616));
            if (var2.size() >= 32) {
               break;
            }
         }
      }

      return var2;
   }

   private static int display(Vector3f var0) {
      return channel(var0.x) << 16 | channel(var0.y) << 8 | channel(var0.z);
   }

   private static int channel(float var0) {
      return Math.clamp((long)Math.round((float)Math.pow(Math.max(0.0F, var0), 0.45454545454545453) * 255.0F), 0, 255);
   }

   private static f.b trace(
      class_638 var0, int var1, int var2, int var3, class_243 var4, float var5, float var6, float var7, float var8, int var9, int var10, List<f.u> var11
   ) {
      w.l var12 = new w.l();
      double var13 = Math.toRadians(var5);
      double var15 = Math.toRadians(4.0);
      double var17 = Math.sin(var13);
      double var19 = Math.cos(var13);
      double var21 = Math.sin(var15);
      double var23 = Math.cos(var15);
      double var25 = -var17 * var23;
      double var27 = -var21;
      double var29 = var19 * var23;
      double var31 = -var19;
      double var33 = -var17;
      double var35 = -var17 * var21;
      double var37 = var23;
      double var39 = var19 * var21;
      double var41 = Math.tan(Math.toRadians(var6) / 2.0);
      double var43 = var41 * var7;
      int[] var45 = new int[var2 * var3];

      for (int var46 = 0; var46 < var3; var46++) {
         double var47 = (1.0 - 2.0 * (var46 + 0.5) / var3) * var41;

         for (int var49 = 0; var49 < var2; var49++) {
            double var50 = (2.0 * (var49 + 0.5) / var2 - 1.0) * var43;
            double var52 = var25 + var31 * var50 + var35 * var47;
            double var54 = var27 + var37 * var47;
            double var56 = var29 + var33 * var50 + var39 * var47;
            double var58 = Math.sqrt(var52 * var52 + var54 * var54 + var56 * var56);
            var52 /= var58;
            var54 /= var58;
            var56 /= var58;
            int var60 = var12.trace(var0, var4.field_1352, var4.field_1351, var4.field_1350, var52, var54, var56, var8, 70.0, 130);
            double var61 = var12.distance();
            int var63 = -1;

            for (f.u var65 : var11) {
               double var66 = enter(var65.box, var4.field_1352, var4.field_1351, var4.field_1350, var52, var54, var56, var61);
               if (var66 >= 0.0 && var66 < var61) {
                  var61 = var66;
                  var63 = var65.color;
               }
            }

            var45[var46 * var2 + var49] = var63 >= 0 ? var63 : compose(var60, sky(var54, var9, var10));
         }
      }

      return new f.b(var1, var2, var3, var45);
   }

   private static double enter(class_238 var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13) {
      double var15 = 0.0;
      double var17 = var13;
      if (Math.abs(var7) < 1.0E-9) {
         if (var1 < var0.field_1323 || var1 > var0.field_1320) {
            return -1.0;
         }
      } else {
         double var19 = (var0.field_1323 - var1) / var7;
         double var21 = (var0.field_1320 - var1) / var7;
         var15 = Math.max(var15, Math.min(var19, var21));
         var17 = Math.min(var13, Math.max(var19, var21));
         if (var15 > var17) {
            return -1.0;
         }
      }

      if (Math.abs(var9) < 1.0E-9) {
         if (var3 < var0.field_1322 || var3 > var0.field_1325) {
            return -1.0;
         }
      } else {
         double var24 = (var0.field_1322 - var3) / var9;
         double var26 = (var0.field_1325 - var3) / var9;
         var15 = Math.max(var15, Math.min(var24, var26));
         var17 = Math.min(var17, Math.max(var24, var26));
         if (var15 > var17) {
            return -1.0;
         }
      }

      if (Math.abs(var11) < 1.0E-9) {
         if (var5 < var0.field_1321 || var5 > var0.field_1324) {
            return -1.0;
         }
      } else {
         double var25 = (var0.field_1321 - var5) / var11;
         double var27 = (var0.field_1324 - var5) / var11;
         var15 = Math.max(var15, Math.min(var25, var27));
         var17 = Math.min(var17, Math.max(var25, var27));
         if (var15 > var17) {
            return -1.0;
         }
      }

      return var15;
   }

   private static int sky(double var0, int var2, int var3) {
      float var4 = var0 <= 0.0 ? 0.0F : (float)Math.pow(Math.min(1.0, var0 * 1.15), 0.58);
      return lerp(var3 >> 16 & 0xFF, var2 >> 16 & 0xFF, var4) << 16
         | lerp(var3 >> 8 & 0xFF, var2 >> 8 & 0xFF, var4) << 8
         | lerp(var3 & 0xFF, var2 & 0xFF, var4);
   }

   private static int lerp(int var0, int var1, float var2) {
      return Math.round(var0 + (var1 - var0) * var2);
   }

   private static int compose(int var0, int var1) {
      int var2 = var0 >>> 24;
      return Math.min(255, (var0 >> 16 & 0xFF) + (var1 >> 16 & 0xFF) * var2 / 255) << 16
         | Math.min(255, (var0 >> 8 & 0xFF) + (var1 >> 8 & 0xFF) * var2 / 255) << 8
         | Math.min(255, (var0 & 0xFF) + (var1 & 0xFF) * var2 / 255);
   }

   private static void show(f.b var0) {
      int var1 = var0.mirror;
      GpuDevice var2 = RenderSystem.getDevice();
      if (textures[var1] == null || textures[var1].getWidth(0) != var0.width || textures[var1].getHeight(0) != var0.height) {
         if (views[var1] != null) {
            views[var1].close();
         }

         if (textures[var1] != null) {
            textures[var1].close();
         }

         textures[var1] = var2.createTexture(() -> "uwu client mirror", 5, TextureFormat.RGBA8, var0.width, var0.height, 1, 1);
         views[var1] = var2.createTextureView(textures[var1]);
      }

      int var3 = var0.width * var0.height * 4;
      if (bytes == null || bytes.capacity() < var3) {
         if (bytes != null) {
            MemoryUtil.memFree(bytes);
         }

         bytes = MemoryUtil.memAlloc(var3);
      }

      bytes.clear();

      for (int var7 : var0.pixels) {
         bytes.put((byte)(var7 >> 16)).put((byte)(var7 >> 8)).put((byte)var7).put((byte)-1);
      }

      bytes.flip();
      var2.createCommandEncoder().writeToTexture(textures[var1], bytes, class_1012.field_4997, 0, 0, 0, 0, var0.width, var0.height);
      ready[var1] = true;
   }

   public static void render(WorldRenderContext var0, Matrix4f var1) {
      if (n.cockpitActive()) {
         List var2 = xk.spec().mirrors();

         for (int var3 = 0; var3 < Math.min(3, var2.size()); var3++) {
            if (ready[var3] && views[var3] != null) {
               t.l var4 = (t.l)var2.get(var3);
               r.draw(
                  var0,
                  views[var3],
                  RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
                  var1,
                  corners(var4),
                  MIRROR_UV,
                  0.1F,
                  0.9F,
                  var4.inner() ? 0.1F : 0.22F
               );
            }
         }
      }
   }

   public static void close() {
      for (int var0 = 0; var0 < 3; var0++) {
         if (views[var0] != null) {
            views[var0].close();
         }

         if (textures[var0] != null) {
            textures[var0].close();
         }

         views[var0] = null;
         textures[var0] = null;
         ready[var0] = false;
      }

      if (bytes != null) {
         MemoryUtil.memFree(bytes);
      }

      bytes = null;
      if (job != null) {
         job.cancel(false);
      }

      job = null;
      level = null;
      nextJob = 0L;
      nextMirror = 0;
   }

   private static float[] corners(t.l var0) {
      if (var0.tl() == null) {
         return rectangle(var0.center().x, var0.center().y, var0.center().z, var0.width(), var0.height());
      } else {
         Vector3f var1 = var0.tl();
         Vector3f var2 = var0.tr();
         Vector3f var3 = var0.bl();
         return new float[]{
            var1.x,
            var1.y,
            var1.z,
            var2.x,
            var2.y,
            var2.z,
            var2.x + var3.x - var1.x,
            var2.y + var3.y - var1.y,
            var2.z + var3.z - var1.z,
            var3.x,
            var3.y,
            var3.z
         };
      }
   }

   private static float[] rectangle(float var0, float var1, float var2, float var3, float var4) {
      return new float[]{
         var0 + var3 / 2.0F,
         var1 + var4 / 2.0F,
         var2,
         var0 - var3 / 2.0F,
         var1 + var4 / 2.0F,
         var2,
         var0 - var3 / 2.0F,
         var1 - var4 / 2.0F,
         var2,
         var0 + var3 / 2.0F,
         var1 - var4 / 2.0F,
         var2
      };
   }

private record b(int mirror, int width, int height, int[] pixels) {
}

   private record u(class_238 box, int color) {
}
}
