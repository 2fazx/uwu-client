package dev.uwuclient.packages.client.ev;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.er.p.x;
import dev.uwuclient.ev.f;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.z;
import dev.uwuclient.mixin.M1618;
import dev.uwuclient.o1.a;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_12074;
import net.minecraft.class_1269;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class y {
   private static final int MAX_SEGMENTS = 192;
   private static final int MAX_INSTANCES = 8;
   private static final int MAX_BOXES = 16;
   private static final int HEADER_VECTORS = 18;
   private static final int UBO_SIZE = 13472;
   private static final int SEGMENT_FLOATS = 16;
   private static final int INSTANCE_FLOATS = 12;
   private static final int MAX_GHOSTS = 5;
   private static final double GLIDE_REACH = 2.75;
   private static final float GLIDE_STIFFNESS = 620.0F;
   private static final float GLIDE_DAMPING = 2.0F * (float)Math.sqrt(620.0) * 0.85F;
   private static final float CROSSFADE_SECONDS = 0.2F;
   private static final float CORNER_ARM = 0.25F;
   private static final float DASH = 0.125F;
   private static final float SHRINK = 0.9947917F;
   private static final float SHEEN_PERIOD = 4.2F;
   private static final float SHEEN_SWEEP = 1.3F;
   private static final float SHEEN_WIDTH = 0.16F;
   private static final Matrix4f projection = new Matrix4f();
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static long lastNanos;
   private static class_638 lastLevel;
   private static k shape;
   private static k fromShape;
   private static class_2338 targetPos;
   private static boolean translucent;
   private static float crossfade = 1.0F;
   private static final double[] glide = new double[6];
   private static final double[] glideVelocity = new double[6];
   private static final double[] glideTarget = new double[6];
   private static final z presence = new z(0.0F, 420.0F, 41.0F);
   private static final z pop = new z(1.0F, 380.0F, 23.0F);
   private static float progress;
   private static float flash;
   private static final double[] aim = new double[3];
   private static final int[] aimNormal = new int[3];
   private static float sheenClock;
   private static final List<y.e> ghosts = new ArrayList<>();
   private static class_2338 breakingPos;
   private static k breakingShape;
   private static class_2338 usePos;
   private static class_2680 useState;
   private static class_2680 useNextState;
   private static final float[] segments = new float[3072];
   private static final float[] instances = new float[96];
   private static final float[] boxes = new float[128];
   private static int segmentCount;
   private static int instanceCount;
   private static int boxCount;
   private static float rectMinX;
   private static float rectMinY;
   private static float rectMaxX;
   private static float rectMaxY;
   private static int width;
   private static int height;
   private static final Vector4f clipA = new Vector4f();
   private static final Vector4f clipB = new Vector4f();
   private static final Vector4f clipBiased = new Vector4f();
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static String lastError;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private y() {
   }

   public static void beginFrame(Matrix4fc var0) {
      projection.set(var0);
   }

   public static void extract(class_12074 var0) {
      long var1 = System.nanoTime();
      float var3 = lastNanos != 0L && var1 - lastNanos < 500000000L ? Math.min((float)(var1 - lastNanos) / 1.0E9F, 0.1F) : 0.0F;
      lastNanos = var1;
      f var4 = dev.uwuclient.eb.y.BLOCK_OUTLINE;
      class_310 var5 = class_310.method_1551();
      if (!var4.enabled() || var5.field_1687 != lastLevel) {
         lastLevel = var5.field_1687;
         reset();
         if (!var4.enabled()) {
            return;
         }
      }

      float var6 = var3 * var4.speed.floatValue();
      k var7 = var0 == null ? null : k.of(var0.comp_4935());
      boolean var8 = false;
      if (var0 != null && var7 != null) {
         class_2338 var9 = var0.comp_4932();
         bounds(glideTarget, var9, var7);
         a.follow(var9, glideTarget);
         boolean var10 = !var9.equals(targetPos);
         if (shape == null) {
            appear();
            var8 = true;
         } else if (var10 || !var7.sameAs(shape)) {
            boolean var11 = var4.glide.enabled();
            if (var11 && distance(glide, glideTarget) <= 2.75) {
               if (!var7.sameAs(shape)) {
                  fromShape = shape;
                  crossfade = 0.0F;
               }
            } else {
               if (var11) {
                  addGhost(y.e.fade(shape, glide, presence.value() * pop.value()));
                  presence.snap(0.0F);
                  pop.snap(0.92F).target(1.0F);
               }

               snapGlide();
               fromShape = null;
               crossfade = 1.0F;
            }
         }

         if (var10) {
            progress = 0.0F;
         }

         targetPos = var9.method_10062();
         shape = var7;
         translucent = var0.comp_4933();
         presence.target(1.0F);
      } else {
         presence.target(0.0F);
         if (presence.value() < 0.004F) {
            shape = null;
            fromShape = null;
            targetPos = null;
         }
      }

      if (var5.field_1765 instanceof class_3965 var13 && var13.method_17783() == class_240.field_1332 && shape != null && var0 != null) {
         class_243 var16 = var13.method_17784();
         float var18 = var8 ? 1.0F : 1.0F - (float)Math.exp(-var3 * 30.0);
         aim[0] = aim[0] + (var16.field_1352 - aim[0]) * var18;
         aim[1] = aim[1] + (var16.field_1351 - aim[1]) * var18;
         aim[2] = aim[2] + (var16.field_1350 - aim[2]) * var18;
         class_2350 var12 = var13.method_17780();
         aimNormal[0] = var12.method_10148();
         aimNormal[1] = var12.method_10164();
         aimNormal[2] = var12.method_10165();
      }

      float var14 = 0.0F;
      class_636 var17 = var5.field_1761;
      if (var4.mining.enabled() && var17 != null && targetPos != null && var0 != null) {
         M1618 var19 = (M1618)var17;
         if (targetPos.equals(var19.uwuclient$destroyBlockPos())) {
            var14 = Math.clamp(var19.uwuclient$destroyProgress(), 0.0F, 1.0F);
         }
      }

      progress = progress + (var14 - progress) * (1.0F - (float)Math.exp(-var3 * (var14 > progress ? 14.0 : 9.0)));
      stepGlide(var6);
      presence.update(var6);
      pop.update(var6);
      crossfade = Math.min(1.0F, crossfade + var6 / 0.2F);
      if (crossfade >= 1.0F) {
         fromShape = null;
      }

      flash = flash * (float)Math.exp(-var6 * 5.0);
      sheenClock += var6;
      if (sheenClock > 4.2F) {
         sheenClock -= 4.2F;
      }

      ghosts.removeIf(var1x -> (var1x.age += var6) >= var1x.duration);
   }

   public static boolean render(boolean var0, class_243 var1) {
      f var2 = dev.uwuclient.eb.y.BLOCK_OUTLINE;
      if (!var2.enabled() || !RenderSystem.getDevice().precompilePipeline(x.OUTLINE).isValid()) {
         return false;
      } else if (var0 != translucent) {
         return true;
      } else {
         try {
            draw(var2, var1);
            return true;
         } catch (Throwable var5) {
            String var4 = var5.toString();
            if (!var4.equals(lastError)) {
               lastError = var4;
               qo.LOGGER.error("uwu client block outline failed, showing vanilla's", var5);
            }

            return false;
         }
      }
   }

   public static void beforeBreak(class_2338 var0) {
      breakingPos = null;
      breakingShape = null;
      f var1 = dev.uwuclient.eb.y.BLOCK_OUTLINE;
      class_310 var2 = class_310.method_1551();
      if (var1.enabled() && var1.feedback.enabled() && var2.field_1687 != null && var2.field_1724 != null) {
         class_2680 var3 = var2.field_1687.method_8320(var0);
         if (!var3.method_26215()) {
            breakingShape = k.of(var3.method_26172(var2.field_1687, var0, class_3726.method_16195(var2.field_1724)));
            breakingPos = var0.method_10062();
         }
      }
   }

   public static void afterBreak(class_2338 var0, boolean var1) {
      if (var1 && breakingShape != null && var0.equals(breakingPos)) {
         double[] var2 = new double[6];
         bounds(var2, var0, breakingShape);
         addGhost(y.e.ripple(breakingShape, var2));
      }

      breakingPos = null;
      breakingShape = null;
   }

   public static void beforeUse(class_3965 var0) {
      class_310 var1 = class_310.method_1551();
      usePos = null;
      if (var1.field_1687 != null && dev.uwuclient.eb.y.BLOCK_OUTLINE.enabled() && dev.uwuclient.eb.y.BLOCK_OUTLINE.feedback.enabled()) {
         usePos = var0.method_17777().method_10062();
         useState = var1.field_1687.method_8320(usePos);
         useNextState = var1.field_1687.method_8320(usePos.method_10093(var0.method_17780()));
      }
   }

   public static void afterUse(class_3965 var0, class_1269 var1) {
      class_310 var2 = class_310.method_1551();
      if (usePos != null
         && var2.field_1687 != null
         && var1.method_23665()
         && (var2.field_1687.method_8320(usePos) != useState || var2.field_1687.method_8320(usePos.method_10093(var0.method_17780())) != useNextState)) {
         flash = 1.0F;
      }

      usePos = null;
      useState = null;
      useNextState = null;
   }

   private static void appear() {
      snapGlide();
      presence.snap(0.0F).target(1.0F);
      pop.snap(0.9F).target(1.0F);
      fromShape = null;
      crossfade = 1.0F;
      progress = 0.0F;
      sheenClock = -0.12F;
   }

   private static void reset() {
      shape = null;
      fromShape = null;
      targetPos = null;
      ghosts.clear();
      presence.snap(0.0F);
      pop.snap(1.0F);
      progress = 0.0F;
      flash = 0.0F;
      crossfade = 1.0F;
   }

   private static void bounds(double[] var0, class_2338 var1, k var2) {
      var0[0] = var1.method_10263() + (var2.minX + var2.maxX) * 0.5;
      var0[1] = var1.method_10264() + (var2.minY + var2.maxY) * 0.5;
      var0[2] = var1.method_10260() + (var2.minZ + var2.maxZ) * 0.5;
      var0[3] = var2.sizeX() * 0.5;
      var0[4] = var2.sizeY() * 0.5;
      var0[5] = var2.sizeZ() * 0.5;
   }

   private static void snapGlide() {
      System.arraycopy(glideTarget, 0, glide, 0, 6);
      Arrays.fill(glideVelocity, 0.0);
   }

   private static void stepGlide(float var0) {
      while (var0 > 0.0F) {
         float var1 = Math.min(var0, 0.004166667F);

         for (int var2 = 0; var2 < 6; var2++) {
            double var3 = -620.0 * (glide[var2] - glideTarget[var2]) - GLIDE_DAMPING * glideVelocity[var2];
            glideVelocity[var2] = glideVelocity[var2] + var3 * var1;
            glide[var2] = glide[var2] + glideVelocity[var2] * var1;
         }

         var0 -= var1;
      }
   }

   private static double distance(double[] var0, double[] var1) {
      double var2 = var0[0] - var1[0];
      double var4 = var0[1] - var1[1];
      double var6 = var0[2] - var1[2];
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   private static void addGhost(y.e var0) {
      if (ghosts.size() >= 5) {
         ghosts.removeFirst();
      }

      ghosts.add(var0);
   }

   private static float sheenBand() {
      return !(sheenClock < 0.0F) && !(sheenClock > 1.3F) ? -0.35F + 1.7F * s.SINE_IN_OUT.apply(sheenClock / 1.3F) : -10.0F;
   }

   private static void draw(f var0, class_243 var1) {
      class_276 var2 = class_310.method_1551().method_1522();
      GpuTextureView var3 = var2.method_71639();
      GpuTextureView var4 = var2.method_71640();
      if (var3 != null && var4 != null) {
         width = var2.field_1482;
         height = var2.field_1481;
         viewProj.set(projection).mul(RenderSystem.getModelViewMatrix());
         viewProj.invert(inverse);
         segmentCount = 0;
         instanceCount = 0;
         boxCount = 0;
         rectMinY = Float.POSITIVE_INFINITY;
         rectMinX = Float.POSITIVE_INFINITY;
         rectMaxY = Float.NEGATIVE_INFINITY;
         rectMaxX = Float.NEGATIVE_INFINITY;
         float var5 = presence.value();
         boolean var6 = var0.fill.get() > 0.0 || var0.aimLight.get() > 0.0 || progress > 0.001F;
         if (shape != null && var5 > 0.004F) {
            float var7 = fromShape == null ? 1.0F : s.SMOOTHSTEP.apply(Math.min(1.0F, crossfade * 2.0F));
            float var8 = s.SMOOTHSTEP.apply(Math.min(1.0F, 2.0F - crossfade * 2.0F));
            float var9 = pop.value() * (1.0F - 0.02F * progress);
            addInstance(shape, glide, var9, var5 * var7, 0.0F, progress > 0.001F ? 1.0F : 0.0F, flash, var1, var6);
            if (fromShape != null) {
               addInstance(fromShape, glide, var9, var5 * var8, 0.0F, 0.0F, flash, var1, false);
            }
         }

         for (int var30 = ghosts.size() - 1; var30 >= 0; var30--) {
            y.e var32 = ghosts.get(var30);
            float var34 = var32.age / var32.duration;
            addInstance(var32.shape, var32.bounds, var32.scale(var34), var32.alpha(var34), var32.heat(var34), 0.0F, 0.0F, var1, false);
         }

         if (segmentCount != 0) {
            float var31 = Math.max(0.75F, height / 1080.0F);
            float var33 = var0.width.floatValue() * 0.5F * var31;
            float var35 = (7.0F + 2.0F * var0.width.floatValue()) * var31;
            float var10 = var33 + var35 + 2.0F;
            float var11 = Math.max(0.0F, rectMinX - var10);
            float var12 = Math.max(0.0F, rectMinY - var10);
            float var13 = Math.min((float)width, rectMaxX + var10);
            float var14 = Math.min((float)height, rectMaxY + var10);
            if (!(var11 >= var13) && !(var12 >= var14)) {
               if (uniforms == null) {
                  uniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client block outline", 136, 13472L);
                  staging = MemoryUtil.memAlloc(13472);
               }

               int var15 = var0.color.argb();
               int var16 = var0.gradient.enabled() ? var0.color2.argb() : var15;
               Std140Builder var17 = Std140Builder.intoBuffer(staging.clear())
                  .putMat4f(viewProj)
                  .putMat4f(inverse)
                  .putVec4(var11 / width * 2.0F - 1.0F, var12 / height * 2.0F - 1.0F, var13 / width * 2.0F - 1.0F, var14 / height * 2.0F - 1.0F)
                  .putVec4(width, height, var31, 0.0F)
                  .putVec4(channel(var15, 16), channel(var15, 8), channel(var15, 0), channel(var15, 24))
                  .putVec4(channel(var16, 16), channel(var16, 8), channel(var16, 0), channel(var16, 24))
                  .putVec4(var33, var35, var0.glow.floatValue(), var0.corners() ? 0.25F : 0.0F)
                  .putVec4(var0.fill.floatValue(), var0.aimLight.floatValue(), var0.hiddenEdges.enabled() ? 0.4F : 0.0F, var0.shimmer.floatValue())
                  .putVec4((float)(aim[0] - var1.field_1352), (float)(aim[1] - var1.field_1351), (float)(aim[2] - var1.field_1350), shape != null ? 1.0F : 0.0F)
                  .putVec4(aimNormal[0], aimNormal[1], aimNormal[2], progress)
                  .putVec4(sheenBand(), 0.16F, 0.125F, 0.0F)
                  .putVec4(segmentCount, boxCount, 0.0F, 0.0F);

               for (int var18 = 0; var18 < 24; var18++) {
                  var17.putVec4(instances[var18 * 4], instances[var18 * 4 + 1], instances[var18 * 4 + 2], instances[var18 * 4 + 3]);
               }

               for (int var36 = 0; var36 < 32; var36++) {
                  var17.putVec4(boxes[var36 * 4], boxes[var36 * 4 + 1], boxes[var36 * 4 + 2], boxes[var36 * 4 + 3]);
               }

               for (int var37 = 0; var37 < segmentCount * 4; var37++) {
                  var17.putVec4(segments[var37 * 4], segments[var37 * 4 + 1], segments[var37 * 4 + 2], segments[var37 * 4 + 3]);
               }

               CommandEncoder var38 = RenderSystem.getDevice().createCommandEncoder();
               var38.writeToBuffer(uniforms.slice(), var17.get());
               GpuQuery var19 = timing ? beginTiming(var38) : null;

               try {
                  RenderPass var20 = var38.createRenderPass(() -> "uwu client block outline", var3, OptionalInt.empty());

                  try {
                     var20.setPipeline(x.OUTLINE);
                     RenderSystem.bindDefaultUniforms(var20);
                     var20.setUniform("UwuClientOutline", uniforms);
                     var20.bindTexture("DepthSampler", var4, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
                     var20.draw(0, 6);
                  } catch (Throwable var28) {
                     if (var20 != null) {
                        try {
                           var20.close();
                        } catch (Throwable var27) {
                           var28.addSuppressed(var27);
                        }
                     }

                     throw var28;
                  }

                  if (var20 != null) {
                     var20.close();
                  }
               } finally {
                  if (var19 != null) {
                     var38.timerQueryEnd(var19);
                     pendingQuery = var19;
                  }
               }
            }
         }
      }
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingFrames = 0;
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
                  "uwu client block outline: {} ms GPU per frame ({} edges, {}x{})",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), segmentCount, width, height}
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void addInstance(k var0, double[] var1, float var2, float var3, float var4, float var5, float var6, class_243 var7, boolean var8) {
      if (instanceCount < 8 && !(var3 <= 0.004F)) {
         int var9 = instanceCount;
         float var10 = stretch(var1[3], var0.sizeX()) * var2;
         float var11 = stretch(var1[4], var0.sizeY()) * var2;
         float var12 = stretch(var1[5], var0.sizeZ()) * var2;
         double var13 = var1[0] - (var0.minX + var0.maxX) * 0.5 * var10 - var7.field_1352;
         double var15 = var1[1] - (var0.minY + var0.maxY) * 0.5 * var11 - var7.field_1351;
         double var17 = var1[2] - (var0.minZ + var0.maxZ) * 0.5 * var12 - var7.field_1350;
         int var19 = segmentCount;
         float[] var20 = var0.edges;

         for (byte var21 = 0; var21 < var20.length && segmentCount < 192; var21 += 6) {
            segment(
               (float)(var20[var21] * var10 + var13),
               (float)(var20[var21 + 1] * var11 + var15),
               (float)(var20[var21 + 2] * var12 + var17),
               (float)(var20[var21 + 3] * var10 + var13),
               (float)(var20[var21 + 4] * var11 + var15),
               (float)(var20[var21 + 5] * var12 + var17),
               var9
            );
         }

         if (segmentCount != var19 || var8) {
            instanceCount++;
            int var25 = var9 * 12;
            instances[var25] = (float)(var0.minX * var10 + var13);
            instances[var25 + 1] = (float)(var0.minY * var11 + var15);
            instances[var25 + 2] = (float)(var0.minZ * var12 + var17);
            instances[var25 + 3] = var3;
            instances[var25 + 4] = (float)(var0.maxX * var10 + var13);
            instances[var25 + 5] = (float)(var0.maxY * var11 + var15);
            instances[var25 + 6] = (float)(var0.maxZ * var12 + var17);
            instances[var25 + 7] = var4;
            instances[var25 + 8] = var5;
            instances[var25 + 9] = var6;
            instances[var25 + 10] = 0.0F;
            instances[var25 + 11] = 0.0F;
            if (var8 && var9 == 0) {
               float[] var22 = var0.boxes;

               for (byte var23 = 0; var23 < var22.length && boxCount < 16; var23 += 6) {
                  int var24 = boxCount++ * 8;
                  boxes[var24] = (float)(var22[var23] * var10 + var13);
                  boxes[var24 + 1] = (float)(var22[var23 + 1] * var11 + var15);
                  boxes[var24 + 2] = (float)(var22[var23 + 2] * var12 + var17);
                  boxes[var24 + 4] = (float)(var22[var23 + 3] * var10 + var13);
                  boxes[var24 + 5] = (float)(var22[var23 + 4] * var11 + var15);
                  boxes[var24 + 6] = (float)(var22[var23 + 5] * var12 + var17);
               }
            }
         }
      }
   }

   private static float stretch(double var0, float var2) {
      return var2 > 1.0E-5F ? (float)(var0 / (var2 * 0.5F)) : 1.0F;
   }

   private static void segment(float var0, float var1, float var2, float var3, float var4, float var5, int var6) {
      viewProj.transform(clipA.set(var0, var1, var2, 1.0F));
      viewProj.transform(clipB.set(var3, var4, var5, 1.0F));
      float var7 = 1.0E-4F;
      float var8 = clipA.z + clipA.w;
      float var9 = clipB.z + clipB.w;
      if (!(var8 < 1.0E-4F) || !(var9 < 1.0E-4F)) {
         if (var8 < 1.0E-4F) {
            float var10 = (1.0E-4F - var8) / (var9 - var8);
            var0 += (var3 - var0) * var10;
            var1 += (var4 - var1) * var10;
            var2 += (var5 - var2) * var10;
            clipA.lerp(clipB, var10);
         } else if (var9 < 1.0E-4F) {
            float var18 = (1.0E-4F - var9) / (var8 - var9);
            var3 += (var0 - var3) * var18;
            var4 += (var1 - var4) * var18;
            var5 += (var2 - var5) * var18;
            clipB.lerp(clipA, var18);
         }

         float var19 = (clipA.x / clipA.w * 0.5F + 0.5F) * width;
         float var11 = (clipA.y / clipA.w * 0.5F + 0.5F) * height;
         float var12 = (clipB.x / clipB.w * 0.5F + 0.5F) * width;
         float var13 = (clipB.y / clipB.w * 0.5F + 0.5F) * height;
         rectMinX = Math.min(rectMinX, Math.min(var19, var12));
         rectMinY = Math.min(rectMinY, Math.min(var11, var13));
         rectMaxX = Math.max(rectMaxX, Math.max(var19, var12));
         rectMaxY = Math.max(rectMaxY, Math.max(var11, var13));
         int var14 = segmentCount++ * 16;
         segments[var14] = var19;
         segments[var14 + 1] = var11;
         segments[var14 + 2] = biasedDepth(var0, var1, var2);
         segments[var14 + 3] = clipA.w;
         segments[var14 + 4] = var12;
         segments[var14 + 5] = var13;
         segments[var14 + 6] = biasedDepth(var3, var4, var5);
         segments[var14 + 7] = clipB.w;
         segments[var14 + 8] = var0;
         segments[var14 + 9] = var1;
         segments[var14 + 10] = var2;
         segments[var14 + 11] = var6;
         segments[var14 + 12] = var3;
         segments[var14 + 13] = var4;
         segments[var14 + 14] = var5;
         float var15 = var3 - var0;
         float var16 = var4 - var1;
         float var17 = var5 - var2;
         segments[var14 + 15] = (float)Math.sqrt(var15 * var15 + var16 * var16 + var17 * var17);
      }
   }

   private static float biasedDepth(float var0, float var1, float var2) {
      viewProj.transform(clipBiased.set(var0 * 0.9947917F, var1 * 0.9947917F, var2 * 0.9947917F, 1.0F));
      return clipBiased.z / clipBiased.w * 0.5F + 0.5F;
   }

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
   }

private static final class e {
      final k shape;
      final double[] bounds;
      final float duration;
      final float startAlpha;
      final boolean ripple;
      float age;

      private e(k var1, double[] var2, float var3, float var4, boolean var5) {
         this.shape = var1;
         this.bounds = var2;
         this.duration = var3;
         this.startAlpha = var4;
         this.ripple = var5;
      }

      static y.e fade(k var0, double[] var1, float var2) {
         return new y.e(var0, (double[])var1.clone(), 0.2F, var2, false);
      }

      static y.e ripple(k var0, double[] var1) {
         return new y.e(var0, var1, 0.55F, 1.0F, true);
      }

      float alpha(float var1) {
         return this.ripple ? this.startAlpha * (1.0F - var1) * (1.0F - var1) : this.startAlpha * (1.0F - s.SMOOTHSTEP.apply(var1));
      }

      float scale(float var1) {
         return this.ripple ? 1.0F + 0.16F * s.EXPO_OUT.apply(var1) : 1.0F - 0.05F * s.CUBIC_OUT.apply(var1);
      }

      float heat(float var1) {
         return this.ripple ? 1.0F - 0.5F * var1 : 0.0F;
      }

}
}
