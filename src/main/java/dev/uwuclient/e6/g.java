package dev.uwuclient.e6;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_5819;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class g {
   static final int MAX_ITEMS = 128;
   private static final int UBO_SIZE = 4304;
   private static final int STAR = 0;
   private static final int SPARKLE = 1;
   private static final int PILLAR = 2;
   private static final int RING = 3;
   private static final int FLARE = 4;
   static final float PILLAR_LIFE = 1.7F;
   static final float PILLAR_HEIGHT = 44.0F;
   static final float RING_LIFE = 1.0F;
   static final float RING_REACH = 3.4F;
   private static final double RANGE = 64.0;
   private static final List<g.d> stars = new ArrayList<>();
   private static final List<g.k> kills = new ArrayList<>();
   private static final class_5819 RANDOM = class_5819.method_43047();
   private static final float[] items = new float[1024];
   private static int itemCount;
   private static float frozen = -1.0F;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static int timingFrames;
   private static int timingItems;

   private g() {
   }

   static void burst(class_243 var0, class_243 var1, class_243 var2, boolean var3, int var4) {
      class_310 var5 = class_310.method_1551();
      if (var5.field_1724 != null && !(var0.method_1025(var5.field_1773.method_19418().method_71156()) > 4096.0)) {
         float var6 = y.RIPPLE.stars.floatValue();
         class_243 var7 = var1.method_1027() < 1.0E-6 ? var0.method_1020(var2) : var1.method_1021(-1.0);
         var7 = var7.method_1027() < 1.0E-6 ? new class_243(0.0, 1.0, 0.0) : var7.method_1029();
         class_243 var8 = var0.method_1020(var2).method_18805(1.0, 0.35, 1.0);
         var8 = var8.method_1027() < 1.0E-6 ? var7 : var8.method_1029();
         class_243 var9 = new class_243(0.0, 1.0, 0.0);
         class_243 var10 = var7.method_1036(var9);
         var10 = var10.method_1027() < 1.0E-6 ? new class_243(1.0, 0.0, 0.0) : var10.method_1029();
         if (var3) {
            int var11 = Math.max(3, Math.round((9 + RANDOM.method_43048(4)) * var6));

            for (int var12 = 0; var12 < var11; var12++) {
               float var13 = (var12 + RANDOM.method_43057()) / var11 * 2.0F - 1.0F;
               if (var4 != 0) {
                  var13 = var13 * 0.8F + 0.35F * var4;
               }

               float var14 = -0.1F + RANDOM.method_43057() * 0.75F;
               class_243 var15 = var7.method_1021(0.55)
                  .method_1019(var8.method_1021(0.45))
                  .method_1019(var10.method_1021(var13 * 1.1))
                  .method_1019(var9.method_1021(var14))
                  .method_1029();
               g.d var16 = new g.d();
               float var17 = 4.2F + RANDOM.method_43057() * 4.2F;
               var16.x = var0.field_1352;
               var16.y = var0.field_1351;
               var16.z = var0.field_1350;
               var16.vx = (float)var15.field_1352 * var17;
               var16.vy = (float)var15.field_1351 * var17;
               var16.vz = (float)var15.field_1350 * var17;
               var16.life = 0.45F + RANDOM.method_43057() * 0.3F;
               var16.size = 0.014F + RANDOM.method_43057() * 0.012F;
               var16.spin = RANDOM.method_43057() * 1.57F;
               var16.spinSpeed = (RANDOM.method_43057() - 0.5F) * 5.0F;
               var16.flare = RANDOM.method_43057();
               add(var16);
            }
         } else {
            int var21 = Math.max(2, Math.round((4 + RANDOM.method_43048(3)) * var6));

            for (int var22 = 0; var22 < var21; var22++) {
               g.d var23 = new g.d();
               var23.sparkle = true;
               double var24 = RANDOM.method_43057() * Math.PI * 2.0;
               float var25 = 0.12F + RANDOM.method_43057() * 0.22F;
               var23.x = var0.field_1352 + Math.cos(var24) * var25 * 0.6;
               var23.y = var0.field_1351 + (RANDOM.method_43057() - 0.4F) * 0.3F;
               var23.z = var0.field_1350 + Math.sin(var24) * var25 * 0.6;
               var23.vx = (float)(Math.cos(var24) * var25 + var8.field_1352 * 0.5);
               var23.vy = 0.45F + RANDOM.method_43057() * 0.5F;
               var23.vz = (float)(Math.sin(var24) * var25 + var8.field_1350 * 0.5);
               var23.life = 0.6F + RANDOM.method_43057() * 0.35F;
               var23.size = 0.008F + RANDOM.method_43057() * 0.006F;
               var23.spin = RANDOM.method_43057() * 1.57F;
               var23.spinSpeed = (RANDOM.method_43057() - 0.5F) * 2.0F;
               var23.flare = RANDOM.method_43057();
               add(var23);
            }
         }
      }
   }

   private static void add(g.d var0) {
      if (stars.size() >= 120) {
         stars.removeFirst();
      }

      stars.add(var0);
   }

   static void kill(double var0, double var2, double var4, float var6, float var7, boolean var8) {
      g.k var9 = new g.k();
      var9.x = var0;
      var9.y = var2;
      var9.z = var4;
      var9.height = Math.max(0.4F, var6);
      var9.width = Math.max(0.3F, var7);
      var9.ring = var8;
      var9.seed = RANDOM.method_43057();
      if (kills.size() >= 8) {
         kills.removeFirst();
      }

      kills.add(var9);
   }

   static void clear() {
      stars.clear();
      kills.clear();
   }

   static void freeze(float var0) {
      if (var0 >= 0.0F) {
         frozen = -1.0F;

         for (int var1 = 0; var1 < 600 && stars.stream().anyMatch(var1x -> var1x.age < var0 && var1x.age < var1x.life - 0.02F); var1++) {
            float var2 = 0.004166667F;

            for (g.d var4 : stars) {
               if (var4.age < var0 && var4.age < var4.life - 0.02F) {
                  fly(var4, var2);
               }
            }
         }
      }

      frozen = var0;
   }

   static void setTiming(boolean var0) {
      timing = var0;
      timingGpu = 0.0;
      timingItems = 0;
      timingFrames = 0;
   }

   static String describe() {
      return stars.size() + " stars, " + kills.size() + " pillars";
   }

   static void update(float var0) {
      if (!(frozen >= 0.0F)) {
         Iterator var1 = stars.iterator();

         while (var1.hasNext()) {
            g.d var2 = (g.d)var1.next();
            if (var2.age + var0 >= var2.life) {
               var1.remove();
            } else {
               fly(var2, var0);
            }
         }

         var1 = kills.iterator();

         while (var1.hasNext()) {
            g.k var4 = (g.k)var1.next();
            var4.age += var0;
            if (var4.age >= Math.max(1.7F, var4.ring ? 1.0F : 0.0F)) {
               var1.remove();
            }
         }
      }
   }

   private static void fly(g.d var0, float var1) {
      var0.age += var1;
      float var2 = (float)Math.exp(-var1 * (var0.sparkle ? 2.2 : 6.5));
      var0.vx *= var2;
      var0.vz *= var2;
      var0.vy = var0.vy * var2 - var1 * (var0.sparkle ? -0.15F : 2.2F);
      var0.x = var0.x + var0.vx * var1;
      var0.y = var0.y + var0.vy * var1;
      var0.z = var0.z + var0.vz * var1;
      var0.spin = var0.spin + var0.spinSpeed * var1;
   }

   static boolean active() {
      return !stars.isEmpty() || !kills.isEmpty();
   }

   static void render(Matrix4f var0, Matrix4f var1, GpuBufferSlice var2, GpuTextureView var3) {
      if ((!stars.isEmpty() || !kills.isEmpty()) && var2 != null) {
         try {
            if (!RenderSystem.getDevice().precompilePipeline(var3 != null ? dev.uwuclient.e6.d.FX_MASKED : dev.uwuclient.e6.d.FX).isValid()) {
               return;
            }

            draw(var0, var1, var2, var3);
         } catch (Throwable var5) {
            q.fail(var5);
         }
      }
   }

   private static void draw(Matrix4f var0, Matrix4f var1, GpuBufferSlice var2, GpuTextureView var3) {
      class_310 var4 = class_310.method_1551();
      class_276 var5 = var4.method_1522();
      GpuTextureView var6 = var5.method_71639();
      GpuTextureView var7 = var5.method_71640();
      if (var6 != null && var7 != null) {
         class_243 var8 = var4.field_1773.method_19418().method_71156();
         collect(var8);
         if (itemCount != 0) {
            if (uniforms == null) {
               uniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client ripple light", 136, 4304L);
               staging = MemoryUtil.memAlloc(4304);
            }

            float[] var9 = q.palette();
            float var10 = Math.max(0.75F, var5.field_1481 / 1080.0F);
            Std140Builder var11 = Std140Builder.intoBuffer(staging.clear())
               .putMat4f(var0)
               .putMat4f(var1)
               .putVec4(var5.field_1482, var5.field_1481, itemCount, var10)
               .putVec4(q.glow(), 1.0F, (float)(q.clock() % 3600.0), q.focal() * var5.field_1481 * 0.5F)
               .putVec4(var9[0], var9[1], var9[2], 0.0F)
               .putVec4(var9[3], var9[4], var9[5], 0.0F)
               .putVec4(var9[6], var9[7], var9[8], 0.0F);

            for (int var12 = 0; var12 < 256; var12++) {
               int var13 = var12 * 4;
               if (var12 < itemCount * 2) {
                  var11.putVec4(items[var13], items[var13 + 1], items[var13 + 2], items[var13 + 3]);
               } else {
                  var11.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }
            }

            CommandEncoder var24 = RenderSystem.getDevice().createCommandEncoder();
            var24.writeToBuffer(uniforms.slice(), var11.get());
            GpuQuery var25 = timing ? beginTiming(var24) : null;

            try {
               RenderPass var14 = var24.createRenderPass(() -> "uwu client ripple light", var6, OptionalInt.empty());

               try {
                  var14.setPipeline(var3 != null ? dev.uwuclient.e6.d.FX_MASKED : dev.uwuclient.e6.d.FX);
                  RenderSystem.bindDefaultUniforms(var14);
                  var14.setUniform("Fog", var2);
                  var14.setUniform("UwuClientRippleFx", uniforms);
                  var14.bindTexture("DepthSampler", var7, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                  if (var3 != null) {
                     var14.bindTexture("HandMaskSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                  }

                  var14.draw(0, itemCount * 6);
               } catch (Throwable var22) {
                  if (var14 != null) {
                     try {
                        var14.close();
                     } catch (Throwable var21) {
                        var22.addSuppressed(var21);
                     }
                  }

                  throw var22;
               }

               if (var14 != null) {
                  var14.close();
               }
            } finally {
               if (var25 != null) {
                  var24.timerQueryEnd(var25);
                  pendingQuery = var25;
               }
            }
         }
      }
   }

   private static void collect(class_243 var0) {
      itemCount = 0;

      for (g.k var2 : kills) {
         float var3 = frozen >= 0.0F ? Math.min(frozen, 1.69F) : var2.age;
         float var4 = (float)(var2.x - var0.field_1352);
         float var5 = (float)(var2.y - var0.field_1351);
         float var6 = (float)(var2.z - var0.field_1350);
         if (var2.ring && var3 < 1.0F) {
            item(3, var4, var5 + 0.02F, var6, var2.width * 0.5F + 3.4F, var3 / 1.0F, var2.seed, 0.0F);
         }

         if (var3 < 1.7F) {
            item(2, var4, var5, var6, 44.0F, var2.width, var3 / 1.7F, var2.height);
            if (var3 < 0.55F) {
               item(4, var4, var5 + var2.height * 0.5F, var6, var2.height * 0.55F + 0.35F, var3 / 0.55F, var2.seed, 0.0F);
            }
         }
      }

      for (g.d var8 : stars) {
         if (itemCount >= 128) {
            break;
         }

         float var9 = frozen >= 0.0F ? Math.min(frozen, var8.life - 0.01F) : var8.age;
         item(
            var8.sparkle ? 1 : 0,
            (float)(var8.x - var0.field_1352),
            (float)(var8.y - var0.field_1351),
            (float)(var8.z - var0.field_1350),
            var8.size,
            var9 / var8.life,
            var8.spin,
            var8.flare
         );
      }

      if (timing) {
         timingItems = timingItems + itemCount;
      }
   }

   private static void item(int var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (itemCount < 128) {
         int var8 = itemCount * 8;
         items[var8] = var1;
         items[var8 + 1] = var2;
         items[var8 + 2] = var3;
         items[var8 + 3] = var0;
         items[var8 + 4] = var4;
         items[var8 + 5] = var5;
         items[var8 + 6] = var6;
         items[var8 + 7] = var7;
         itemCount++;
      }
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (pendingQuery != null) {
         OptionalLong var1 = pendingQuery.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingGpu = timingGpu + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 120) {
            qo.LOGGER
               .info(
                  "uwu client ripple light: {} ms GPU per frame ({} pieces on average)",
                  String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                  timingItems / timingFrames
               );
            timingGpu = 0.0;
            timingItems = 0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static final class d {
      double x;
      double y;
      double z;
      float vx;
      float vy;
      float vz;
      float age;
      float life;
      float size;
      float spin;
      float spinSpeed;
      float flare;
      boolean sparkle;
   }

   private static final class k {
      double x;
      double y;
      double z;
      float height;
      float width;
      float age;
      boolean ring;
      float seed;
   }
}
