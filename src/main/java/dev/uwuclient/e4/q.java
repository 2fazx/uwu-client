package dev.uwuclient.e4;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_10789;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

final class q {
   private static final int HEADER = 12;
   private static final int UBO_SIZE = 10176;
   private static final float HEAT_REACH = 2.6F;
   private static final float BAND = 0.45F;
   private static final float STREAK = 0.05F;
   private static final float BEAD = 0.36F;
   private static final RenderPipeline GROUND = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/hit_splash"))
      .withVertexShader(qo.id("core/hit_splash"))
      .withFragmentShader(qo.id("core/hit_splash"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("UwuClientHitSplash", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withSampler("ShapeSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final RenderPipeline DROPS = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/hit_splash_drops"))
      .withVertexShader(qo.id("core/hit_splash_drops"))
      .withFragmentShader(qo.id("core/hit_splash_drops"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("UwuClientHitSplash", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static CompletableFuture<byte[][]> baking;
   private static GpuTexture atlas;
   private static GpuTextureView atlasView;
   private static boolean atlasFailed;
   private static final int[] order = new int[128];
   private static final int[] parent = new int[128];
   private static final float[] box = new float[768];
   private static final float[] clusters = new float[192];
   private static int clusterCount;
   private static final float[] groups = new float[768];
   private static final int[] groupOf = new int[128];
   private static final int[] merged = new int[128];
   private static final Vector4f corner = new Vector4f();
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private q() {
   }

   static void prepare() {
      if (baking == null) {
         baking = CompletableFuture.supplyAsync(b::bake);
      }
   }

   static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingFrames = 0;
   }

   private static boolean atlasReady() {
      if (atlasView != null) {
         return true;
      } else {
         prepare();
         if (!atlasFailed && baking.isDone()) {
            byte[][] var0;
            try {
               var0 = baking.join();
            } catch (RuntimeException var9) {
               atlasFailed = true;
               qo.LOGGER.error("uwu client hit splash: baking the shapes failed", var9);
               return false;
            }

            GpuDevice var1 = RenderSystem.getDevice();
            atlas = var1.createTexture(() -> "uwu client hit splash shapes", 5, TextureFormat.RGBA8, 1024, 512, 1, 5);
            CommandEncoder var2 = var1.createCommandEncoder();

            for (int var3 = 0; var3 < var0.length; var3++) {
               ByteBuffer var4 = MemoryUtil.memAlloc(var0[var3].length);

               try {
                  var4.put(var0[var3]).flip();
                  var2.writeToTexture(atlas, var4, class_1012.field_4997, var3, 0, 0, 0, 1024 >> var3, 512 >> var3);
               } finally {
                  MemoryUtil.memFree(var4);
               }
            }

            atlasView = var1.createTextureView(atlas);
            return true;
         } else {
            return false;
         }
      }
   }

   static void draw(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTextureView var2 = var1.method_71639();
      GpuTextureView var3 = var1.method_71640();
      if (var2 != null && var3 != null && w.fog != null) {
         GpuDevice var4 = RenderSystem.getDevice();
         boolean var5 = !w.splats.isEmpty() && atlasReady() && var4.precompilePipeline(GROUND).isValid();
         boolean var6 = !w.drops.isEmpty() && var4.precompilePipeline(DROPS).isValid();
         clusterCount = 0;
         if (var5) {
            cluster();
         }

         if (clusterCount != 0 || var6) {
            v var7 = y.HIT_SPLASH;
            s var8 = s.resolve(var7.palette.get(), var7.color.argb());
            if (uniforms == null) {
               uniforms = var4.createBuffer(() -> "uwu client hit splash", 136, 10176L);
               staging = MemoryUtil.memAlloc(10176);
            }

            Std140Builder var9 = Std140Builder.intoBuffer(staging.clear())
               .putMat4f(w.viewProj)
               .putMat4f(w.inverse)
               .putVec4(var1.field_1482, var1.field_1481, w.focal, var7.glow.floatValue())
               .putVec4(channel(var8.first, 16), channel(var8.first, 8), channel(var8.first, 0), (float)(w.clock % 3600.0))
               .putVec4(channel(var8.second, 16), channel(var8.second, 8), channel(var8.second, 0), 0.0F)
               .putVec4(channel(var8.accent, 16), channel(var8.accent, 8), channel(var8.accent, 0), 0.0F);

            for (int var10 = 0; var10 < 16; var10++) {
               if (var10 < clusterCount) {
                  int var11 = var10 * 12;
                  var9.putVec4(clusters[var11], clusters[var11 + 1], clusters[var11 + 2], clusters[var11 + 6])
                     .putVec4(clusters[var11 + 3], clusters[var11 + 4], clusters[var11 + 5], clusters[var11 + 7])
                     .putVec4(clusters[var11 + 8], clusters[var11 + 9], clusters[var11 + 10], clusters[var11 + 11]);
               } else {
                  var9.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }
            }

            packSplats(var9, var5 ? w.splats.size() : 0, var7.duration.floatValue());
            int var23 = var6 ? Math.min(w.drops.size(), 96) : 0;
            packDrops(var9, var23);
            CommandEncoder var24 = var4.createCommandEncoder();
            var24.writeToBuffer(uniforms.slice(), var9.get());
            GpuQuery var12 = timing ? beginTiming(var24) : null;

            try {
               RenderPass var13 = var24.createRenderPass(() -> "uwu client hit splash", var2, OptionalInt.empty());

               try {
                  if (clusterCount > 0) {
                     var13.setPipeline(GROUND);
                     bind(var13, var3);
                     var13.bindTexture("ShapeSampler", atlasView, RenderSystem.getSamplerCache().method_76520(FilterMode.LINEAR, true));
                     var13.draw(0, clusterCount * 6);
                  }

                  if (var23 > 0) {
                     var13.setPipeline(DROPS);
                     bind(var13, var3);
                     var13.draw(0, var23 * 6);
                  }
               } catch (Throwable var21) {
                  if (var13 != null) {
                     try {
                        var13.close();
                     } catch (Throwable var20) {
                        var21.addSuppressed(var20);
                     }
                  }

                  throw var21;
               }

               if (var13 != null) {
                  var13.close();
               }
            } finally {
               if (var12 != null) {
                  var24.timerQueryEnd(var12);
                  pendingQuery = var12;
               }
            }
         }
      }
   }

   private static void bind(RenderPass var0, GpuTextureView var1) {
      RenderSystem.bindDefaultUniforms(var0);
      var0.setUniform("Fog", w.fog);
      var0.setUniform("UwuClientHitSplash", uniforms);
      var0.bindTexture("DepthSampler", var1, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
   }

   private static void cluster() {
      int var0 = Math.min(w.splats.size(), 128);

      for (int var1 = 0; var1 < var0; parent[var1] = var1++) {
         w.y var2 = w.splats.get(var1);
         float var3 = 0.3F + 0.7F * var2.size;
         float var4 = Math.max(2.4F * var2.size + 0.04F, 2.6F * var3);
         float var5 = (float)(var2.x - w.camX);
         float var6 = (float)(var2.y - w.camY);
         float var7 = (float)(var2.z - w.camZ);
         box[var1 * 6] = var5 - var4;
         box[var1 * 6 + 1] = var6 - 0.45F;
         box[var1 * 6 + 2] = var7 - var4;
         box[var1 * 6 + 3] = var5 + var4;
         box[var1 * 6 + 4] = var6 + 0.45F;
         box[var1 * 6 + 5] = var7 + var4;
      }

      for (int var9 = 0; var9 < var0; var9++) {
         for (int var11 = var9 + 1; var11 < var0; var11++) {
            if (overlaps(var9, var11)) {
               union(var9, var11);
            }
         }
      }

      int var10 = 0;
      Arrays.fill(groupOf, 0, var0, -1);

      for (int var12 = 0; var12 < var0; var12++) {
         int var15 = find(var12);
         if (groupOf[var15] < 0) {
            groupOf[var15] = var10;
            System.arraycopy(box, var12 * 6, groups, var10 * 6, 6);
            var10++;
         } else {
            grow(groups, groupOf[var15], box, var12);
         }

         groupOf[var12] = groupOf[var15];
      }

      int var13 = 0;

      while (var13 < var10) {
         merged[var13] = var13++;
      }

      for (int var14 = var10; var14 > 16; var14--) {
         int var16 = -1;
         int var18 = -1;
         float var20 = Float.MAX_VALUE;

         for (int var22 = 0; var22 < var10; var22++) {
            if (merged[var22] == var22) {
               for (int var25 = var22 + 1; var25 < var10; var25++) {
                  if (merged[var25] == var25) {
                     float var8 = centreDistance(groups, var22, var25);
                     if (var8 < var20) {
                        var20 = var8;
                        var16 = var22;
                        var18 = var25;
                     }
                  }
               }
            }
         }

         grow(groups, var16, groups, var18);
         merged[var18] = var16;
      }

      int var17 = 0;
      clusterCount = 0;

      for (int var19 = 0; var19 < var10; var19++) {
         if (merged[var19] == var19) {
            int var21 = var17;

            for (int var23 = 0; var23 < var0; var23++) {
               int var26 = groupOf[var23];

               while (merged[var26] != var26) {
                  var26 = merged[var26];
               }

               if (var26 == var19) {
                  order[var17++] = var23;
               }
            }

            int var24 = clusterCount * 12;
            System.arraycopy(groups, var19 * 6, clusters, var24, 6);
            clusters[var24 + 6] = var21;
            clusters[var24 + 7] = var17 - var21;
            if (rectangle(groups, var19, var24 + 8)) {
               clusterCount++;
            } else {
               var17 = var21;
            }
         }
      }

      Arrays.fill(order, var17, var0, -1);
   }

   private static boolean overlaps(int var0, int var1) {
      return box[var0 * 6] <= box[var1 * 6 + 3]
         && box[var1 * 6] <= box[var0 * 6 + 3]
         && box[var0 * 6 + 1] <= box[var1 * 6 + 4]
         && box[var1 * 6 + 1] <= box[var0 * 6 + 4]
         && box[var0 * 6 + 2] <= box[var1 * 6 + 5]
         && box[var1 * 6 + 2] <= box[var0 * 6 + 5];
   }

   private static int find(int var0) {
      while (parent[var0] != var0) {
         parent[var0] = parent[parent[var0]];
         var0 = parent[var0];
      }

      return var0;
   }

   private static void union(int var0, int var1) {
      int var2 = find(var0);
      int var3 = find(var1);
      if (var2 != var3) {
         parent[var3] = var2;
      }
   }

   private static void grow(float[] var0, int var1, float[] var2, int var3) {
      for (int var4 = 0; var4 < 3; var4++) {
         var0[var1 * 6 + var4] = Math.min(var0[var1 * 6 + var4], var2[var3 * 6 + var4]);
         var0[var1 * 6 + 3 + var4] = Math.max(var0[var1 * 6 + 3 + var4], var2[var3 * 6 + 3 + var4]);
      }
   }

   private static float centreDistance(float[] var0, int var1, int var2) {
      float var3 = 0.0F;

      for (int var4 = 0; var4 < 3; var4++) {
         float var5 = (var0[var1 * 6 + var4] + var0[var1 * 6 + 3 + var4]) * 0.5F;
         float var6 = (var0[var2 * 6 + var4] + var0[var2 * 6 + 3 + var4]) * 0.5F;
         var3 += (var5 - var6) * (var5 - var6);
      }

      return var3;
   }

   private static boolean rectangle(float[] var0, int var1, int var2) {
      float var3 = Float.MAX_VALUE;
      float var4 = Float.MAX_VALUE;
      float var5 = -Float.MAX_VALUE;
      float var6 = -Float.MAX_VALUE;
      boolean var7 = false;

      for (int var8 = 0; var8 < 8; var8++) {
         corner.set(var0[var1 * 6 + ((var8 & 1) == 0 ? 0 : 3)], var0[var1 * 6 + ((var8 & 2) == 0 ? 1 : 4)], var0[var1 * 6 + ((var8 & 4) == 0 ? 2 : 5)], 1.0F);
         w.viewProj.transform(corner);
         if (corner.w < 0.05F) {
            var7 = true;
            break;
         }

         float var9 = corner.x / corner.w;
         float var10 = corner.y / corner.w;
         var3 = Math.min(var3, var9);
         var4 = Math.min(var4, var10);
         var5 = Math.max(var5, var9);
         var6 = Math.max(var6, var10);
      }

      if (var7) {
         var4 = -1.0F;
         var3 = -1.0F;
         var6 = 1.0F;
         var5 = 1.0F;
      }

      var3 = Math.max(var3, -1.0F);
      var4 = Math.max(var4, -1.0F);
      var5 = Math.min(var5, 1.0F);
      var6 = Math.min(var6, 1.0F);
      if (!(var3 >= var5) && !(var4 >= var6)) {
         clusters[var2] = var3;
         clusters[var2 + 1] = var4;
         clusters[var2 + 2] = var5;
         clusters[var2 + 3] = var6;
         return true;
      } else {
         return false;
      }
   }

   private static void packSplats(Std140Builder var0, int var1, float var2) {
      double var3 = w.clock;

      for (int var5 = 0; var5 < 128; var5++) {
         int var6 = var5 < var1 ? order[var5] : -1;
         if (var6 < 0) {
            var0.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            w.y var7 = w.splats.get(var6);
            float var8 = (float)(var3 - var7.born);
            float var9 = var7.life(var3, var2);
            float var10 = Math.min(var8 / (var7.pool ? 0.3F : 0.14F), 1.0F);
            float var11 = 2.4F * (1.0F - (1.0F - var10) * (1.0F - var10) * (1.0F - var10));
            var0.putVec4((float)(var7.x - w.camX), (float)(var7.y - w.camY), (float)(var7.z - w.camZ), var7.size)
               .putVec4(var7.cos, var7.sin, var7.tile, var11)
               .putVec4(var7.heat(var3, var2), 0.9F * w.smoothstep(0.62F, 1.0F, var9), (float)Math.exp(-var8 / 0.12F), 1.0F - w.smoothstep(0.86F, 1.0F, var9));
         }
      }
   }

   private static void packDrops(Std140Builder var0, int var1) {
      double var2 = w.clock;

      for (int var4 = 0; var4 < 96; var4++) {
         if (var4 >= var1) {
            var0.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            w.m var5 = w.drops.get(var4);
            float var6 = (float)(var2 - var5.born);
            float var7 = (float)(var5.x - w.camX);
            float var8 = (float)(var5.y - w.camY);
            float var9 = (float)(var5.z - w.camZ);
            if (var5.burst) {
               float var10 = Math.min(var6 / 0.16F, 1.0F);
               float var11 = var5.radius * (0.6F + 0.8F * (float)Math.sqrt(var10));
               var0.putVec4(var7, var8, var9, var11).putVec4(var7, var8, var9, -(1.0F - var10) * (1.0F - var10) * var5.strength);
            } else {
               var0.putVec4(var7, var8, var9, var5.radius * 0.36F)
                  .putVec4(
                     var7 - (float)var5.vx * 0.05F, var8 - (float)var5.vy * 0.05F, var9 - (float)var5.vz * 0.05F, Math.min(var6 / 0.04F, 1.0F) * var5.strength
                  );
            }
         }
      }
   }

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (pendingQuery != null) {
         OptionalLong var1 = pendingQuery.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingMillis = timingMillis + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER
               .info(
                  "uwu client hit splash: {} ms GPU per frame ({} splats in {} clusters, {} droplets)",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), w.splats.size(), clusterCount, w.drops.size()}
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }
}
