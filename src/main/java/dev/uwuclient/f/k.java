package dev.uwuclient.f;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1268;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class k {
   static final int MAX_GHOSTS = 160;
   private static final float SWEEP_SECONDS = 0.3F;
   private static final int UBO_SIZE = 13024;
   private static final float SPACING = 3.5F;
   private static final float PADDING = 14.0F;
   private static final int PROBES = 96;
   private static final float[] PATH = new float[97];
   private static final l GEOMETRY = new l();
   private static boolean handsDrawn;
   private static boolean shaders;
   private static boolean capturing;
   private static long maskedFrame = -1L;
   private static boolean masking;
   private static boolean measuring;
   private static class_1268 trailHand;
   private static boolean swung;
   private static boolean swungArm;
   private static boolean swept;
   private static int swungSide;
   private static final Matrix4f before = new Matrix4f();
   private static final Matrix4f modelView = new Matrix4f();
   private static final Matrix4f projection = new Matrix4f();
   private static int light;
   private static float fovDegrees = 70.0F;
   private static GpuTexture color;
   private static GpuTexture depth;
   private static GpuTextureView colorView;
   private static GpuTextureView depthView;
   private static int width;
   private static int height;
   private static GpuTexture mask;
   private static GpuTextureView maskView;
   private static int maskWidth;
   private static int maskHeight;
   private static GpuBuffer vertices;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static final class_9799 bytes = new class_9799(65536);
   private static String lastError;
   private static final k.w[] sweeps = new k.w[2];
   private static final long[] sweptFrame = new long[]{Long.MIN_VALUE, Long.MIN_VALUE};
   private static final Matrix4f[] ghosts = new Matrix4f[160];
   private static final float[] ages = new float[320];
   private static final c.j pose = new c.j();
   private static final Matrix4f sweepNow = new Matrix4f();
   private static final Matrix4f sweepThen = new Matrix4f();
   private static final class_4587 scratch = new class_4587();
   private static final float[] box = new float[6];
   private static final float[] rect = new float[4];
   private static final Vector4f point = new Vector4f();
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;
   private static int timingGhosts;

   private k() {
   }

   public static void hudProjection(int var0, int var1, float var2) {
      fovDegrees = var2;
      projection.setPerspective(var2 * (float) (Math.PI / 180.0), (float)var0 / var1, 0.05F, 100.0F);
   }

   public static float fov() {
      return fovDegrees;
   }

   static Matrix4f projection() {
      return projection;
   }

   static Matrix4f modelView() {
      return modelView;
   }

   static boolean masked() {
      return maskedFrame == dev.uwuclient.er.t.get().frame();
   }

   static l geometry() {
      return GEOMETRY;
   }

   public static void beginHands(int var0, boolean var1) {
      GEOMETRY.reset();
      handsDrawn = true;
      swung = false;
      light = var0;
      modelView.set(RenderSystem.getModelViewMatrix());
      measuring = var1;
      trailHand = null;
      swept = false;
      q var2 = y.HAND_MOVEMENT;
      shaders = B0.m39();
      masking = shaders && h.takeWanted();
      long var3 = dev.uwuclient.er.t.get().frame();
      maskedFrame = masking ? var3 : -1L;
      if (var2.enabled() && var2.blur.enabled()) {
         class_1268 var5 = B0.m182();
         if (B0.m183(var5, reach(var5))) {
            trailHand = var5;
         } else {
            for (class_1268 var9 : (class_1268[])((class_1268[])EnumValues.values(class_1268.class))) {
               if (sweptFrame[var9.ordinal()] >= var3 - 1L) {
                  trailHand = var9;
                  swept = true;
                  break;
               }
            }
         }
      }

      capturing = trailHand != null || measuring || masking;
   }

   public static class_11659 collector(class_1268 var0, class_11659 var1) {
      if (capturing && (var0 == trailHand || measuring || masking)) {
         GEOMETRY.hand(var0);
         return new g(var1, var1, GEOMETRY);
      } else {
         GEOMETRY.hand(null);
         return var1;
      }
   }

   public static void endHand() {
      GEOMETRY.hand(null);
   }

   public static void sweeps(boolean var0) {
      GEOMETRY.sweeps(var0);
   }

   public static void swingFrom(class_4587 var0, class_1268 var1, int var2, boolean var3) {
      if (var1 == trailHand) {
         before.set(var0.method_23760().method_23761());
         swung = true;
         swungArm = var3;
         swungSide = var2;
      }
   }

   public static void sweep(class_1268 var0, k.w var1) {
      sweeps[var0.ordinal()] = var1;
      sweptFrame[var0.ordinal()] = dev.uwuclient.er.t.get().frame();
   }

   private static k.w sweepOf(class_1268 var0) {
      return swept && sweptFrame[var0.ordinal()] == dev.uwuclient.er.t.get().frame() ? sweeps[var0.ordinal()] : null;
   }

   private static float reach(class_1268 var0) {
      float var1 = y.HAND_MOVEMENT.blurLength.floatValue();
      return var1 * (swept ? 0.3F : B0.m184(var0));
   }

   public static void composite() {
      boolean var0 = handsDrawn;
      handsDrawn = false;
      class_1268 var1 = trailHand;
      if (var0 && var1 != null && swung && GEOMETRY.has(var1)) {
         long var2 = System.nanoTime();

         try {
            int var4 = ghosts(var1);
            if (var4 > 0) {
               draw(var1, var4);
               if (timing) {
                  timingCpu = timingCpu + (System.nanoTime() - var2) / 1000000.0;
                  timingGhosts += var4;
               }
            }
         } catch (Throwable var5) {
            fail(var5);
         }
      }
   }

   private static int ghosts(class_1268 var0) {
      double var1 = B0.m185();
      float var3 = reach(var0);
      if (!GEOMETRY.bounds(var0, box)) {
         return 0;
      } else {
         Matrix4f var4 = new Matrix4f(before).invert();
         k.w var5 = sweepOf(var0);
         B0.m186(var0, swungArm, var1, pose);
         Matrix4f var6 = swingMatrix(new Matrix4f());
         if (var5 != null && var5.absolute()) {
            var5.at(0.0F, sweepNow);
            var6.set(sweepNow).invert();
         } else {
            if (var5 != null) {
               var5.at(0.0F, sweepNow);
               var6.mul(sweepNow);
            }

            var6.invert().mul(var4);
         }

         Matrix4f var7 = new Matrix4f(projection).mul(modelView);
         class_276 var8 = class_310.method_1551().method_1522();
         float[] var9 = new float[16];
         float[] var10 = new float[16];
         float[] var11 = new float[8];
         corners(var7, new Matrix4f(), var8.field_1482, var8.field_1481, var9);
         bounds(var9, true);
         Matrix4f var12 = new Matrix4f();
         PATH[0] = 0.0F;

         for (int var13 = 1; var13 <= 96; var13++) {
            moment(var0, var5, var1, var3 * var13 / 96.0F, var6, var12);
            corners(var7, var12, var8.field_1482, var8.field_1481, var10);
            bounds(var10, false);
            float var14 = 0.0F;

            for (int var15 = 0; var15 < 8; var15++) {
               var11[var15] += (float)Math.hypot(var10[var15 * 2] - var9[var15 * 2], var10[var15 * 2 + 1] - var9[var15 * 2 + 1]);
               var14 = Math.max(var14, var11[var15]);
            }

            PATH[var13] = var14;
            float[] var23 = var9;
            var9 = var10;
            var10 = var23;
         }

         float var21 = PATH[96];
         if (var21 < 2.0F) {
            return 0;
         } else {
            int var22 = Math.clamp((long)((int)Math.ceil(var21 / 3.5F)), 6, 160);
            int var24 = 1;

            for (int var16 = 0; var16 < var22; var16++) {
               float var17 = var21 * (var16 + 1.0F) / var22;

               while (var24 < 96 && PATH[var24] < var17) {
                  var24++;
               }

               float var18 = PATH[var24] - PATH[var24 - 1];
               float var19 = var18 > 1.0E-4F ? (var17 - PATH[var24 - 1]) / var18 : 1.0F;
               float var20 = var3 * (var24 - 1 + var19) / 96.0F;
               moment(var0, var5, var1, var20, var6, ghosts[var16]);
               ages[var16 * 2] = (var16 + 1.0F) / var22;
               ages[var16 * 2 + 1] = 1.0F;
            }

            return var22;
         }
      }
   }

   private static void moment(class_1268 var0, k.w var1, double var2, float var4, Matrix4f var5, Matrix4f var6) {
      if (var1 != null && var1.absolute()) {
         var1.at(var4, sweepThen);
         var6.set(sweepThen).mul(var5);
      } else {
         B0.m186(var0, swungArm, var2 - var4, pose);
         var6.set(before).mul(swingMatrix(new Matrix4f()));
         if (var1 != null) {
            var1.at(var4, sweepThen);
            var6.mul(sweepThen);
         }

         var6.mul(var5);
      }
   }

   private static Matrix4f swingMatrix(Matrix4f var0) {
      scratch.method_22903();
      scratch.method_23760().method_23761().identity();
      if (swungArm) {
         pose.applyArm(scratch, swungSide);
      } else {
         pose.applyItem(scratch, swungSide);
      }

      var0.set(scratch.method_23760().method_23761());
      scratch.method_22909();
      return var0;
   }

   private static void corners(Matrix4f var0, Matrix4f var1, int var2, int var3, float[] var4) {
      for (int var5 = 0; var5 < 8; var5++) {
         point.set((var5 & 1) == 0 ? box[0] : box[3], (var5 & 2) == 0 ? box[1] : box[4], (var5 & 4) == 0 ? box[2] : box[5], 1.0F);
         var1.transform(point);
         var0.transform(point);
         float var6 = point.w > 1.0E-4F ? 1.0F / point.w : Float.NaN;
         var4[var5 * 2] = (point.x * var6 * 0.5F + 0.5F) * var2;
         var4[var5 * 2 + 1] = (point.y * var6 * 0.5F + 0.5F) * var3;
      }
   }

   private static void bounds(float[] var0, boolean var1) {
      if (var1) {
         rect[0] = rect[1] = Float.POSITIVE_INFINITY;
         rect[2] = rect[3] = Float.NEGATIVE_INFINITY;
      }

      for (int var2 = 0; var2 < 8; var2++) {
         float var3 = var0[var2 * 2];
         float var4 = var0[var2 * 2 + 1];
         if (Float.isNaN(var3) || Float.isNaN(var4)) {
            rect[0] = rect[1] = -1000000.0F;
            rect[2] = rect[3] = 1000000.0F;
            return;
         }

         rect[0] = Math.min(rect[0], var3);
         rect[1] = Math.min(rect[1], var4);
         rect[2] = Math.max(rect[2], var3);
         rect[3] = Math.max(rect[3], var4);
      }
   }

   private static void draw(class_1268 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      class_276 var3 = var2.method_1522();
      GpuTextureView var4 = var3.method_71639();
      GpuTextureView var5 = var3.method_71640();
      if (var4 != null && var5 != null && ready()) {
         GpuDevice var6 = RenderSystem.getDevice();
         CommandEncoder var7 = var6.createCommandEncoder();
         ensureTargets(var6, var3.field_1482, var3.field_1481);
         ensureUniforms(var6);
         class_287 var8 = new class_287(bytes, class_5596.field_27382, class_290.field_1577);
         List<l.t> var9 = GEOMETRY.runs();
         float[] var10 = GEOMETRY.data();
         int[] var11 = GEOMETRY.colors();
         int var12 = 0;

         for (l.t var14 : var9) {
            if (var14.hand() == var0) {
               for (int var15 = var14.first(); var15 < var14.first() + var14.count(); var15++) {
                  int var16 = var15 * 8;
                  var8.method_22912(var10[var16], var10[var16 + 1], var10[var16 + 2])
                     .method_22913(var10[var16 + 3], var10[var16 + 4])
                     .method_39415(var11[var15])
                     .method_22914(var10[var16 + 5], var10[var16 + 6], var10[var16 + 7]);
               }

               var12 += var14.count();
            }
         }

         if (var12 != 0) {
            class_9801 var31 = var8.method_60800();

            try {
               int var33 = class_290.field_1577.getVertexSize();
               ensureVertices(var6, (long)var12 * var33);
               var7.writeToBuffer(vertices.slice(0L, (long)var12 * var33), var31.method_60818());
            } catch (Throwable var27) {
               if (var31 != null) {
                  try {
                     var31.close();
                  } catch (Throwable var26) {
                     var27.addSuppressed(var26);
                  }
               }

               throw var27;
            }

            if (var31 != null) {
               var31.close();
            }

            writeUniforms(var7, var1);
            class_5590 var32 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
            int var34 = 0;

            for (l.t var37 : var9) {
               if (var37.hand() == var0) {
                  var34 = Math.max(var34, var37.count() / 4);
               }
            }

            GpuBuffer var36 = var32.method_68274(var34 * 6);
            GpuTextureView var38 = var2.field_1773.method_22974().method_71650();
            class_12137 var17 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
            GpuQuery var18 = timing ? beginTiming(var7, var1) : null;
            RenderPass var19 = var7.createRenderPass(() -> "uwu client hand trail", colorView, OptionalInt.of(0), depthView, OptionalDouble.of(1.0));

            try {
               var19.setPipeline(d.GHOSTS);
               var19.setUniform("UwuClientHandTrail", uniforms);
               var19.bindTexture("Sampler2", var38, var17);
               var19.setVertexBuffer(0, vertices);
               var19.setIndexBuffer(var36, var32.method_31924());
               int var20 = 0;

               for (l.t var22 : var9) {
                  if (var22.hand() == var0) {
                     if (var22.sweeps()) {
                        var19.bindTexture("Sampler0", var22.texture().comp_5226(), var22.texture().comp_5227());
                        var19.drawIndexed(var20, 0, var22.count() / 4 * 6, var1);
                     }

                     var20 += var22.count();
                  }
               }
            } catch (Throwable var30) {
               if (var19 != null) {
                  try {
                     var19.close();
                  } catch (Throwable var25) {
                     var30.addSuppressed(var25);
                  }
               }

               throw var30;
            }

            if (var19 != null) {
               var19.close();
            }

            if (shaders) {
               ensureMask(var6, var3.field_1482, var3.field_1481);
               var19 = var7.createRenderPass(() -> "uwu client hand trail mask", maskView, OptionalInt.of(0));

               try {
                  var19.setPipeline(d.MASK);
                  var19.setUniform("UwuClientHandTrail", uniforms);
                  var19.bindTexture("Sampler2", var38, var17);
                  var19.setVertexBuffer(0, vertices);
                  var19.setIndexBuffer(var36, var32.method_31924());
                  int var41 = 0;

                  for (l.t var44 : var9) {
                     if (var44.hand() == var0) {
                        var19.bindTexture("Sampler0", var44.texture().comp_5226(), var44.texture().comp_5227());
                        var19.drawIndexed(var41, 0, var44.count() / 4 * 6, 1);
                        var41 += var44.count();
                     }
                  }
               } catch (Throwable var29) {
                  if (var19 != null) {
                     try {
                        var19.close();
                     } catch (Throwable var24) {
                        var29.addSuppressed(var24);
                     }
                  }

                  throw var29;
               }

               if (var19 != null) {
                  var19.close();
               }
            }

            class_12137 var40 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            RenderPass var42 = shaders
               ? var7.createRenderPass(() -> "uwu client hand trail composite", var4, OptionalInt.empty())
               : var7.createRenderPass(() -> "uwu client hand trail composite", var4, OptionalInt.empty(), var5, OptionalDouble.empty());

            try {
               var42.setPipeline(shaders ? d.COMPOSITE_MASKED : d.COMPOSITE);
               var42.setUniform("UwuClientHandTrail", uniforms);
               var42.bindTexture("TrailSampler", colorView, var17);
               if (shaders) {
                  var42.bindTexture("MaskSampler", maskView, var40);
               }

               var42.draw(0, 6);
            } catch (Throwable var28) {
               if (var42 != null) {
                  try {
                     var42.close();
                  } catch (Throwable var23) {
                     var28.addSuppressed(var23);
                  }
               }

               throw var28;
            }

            if (var42 != null) {
               var42.close();
            }

            if (var18 != null) {
               var7.timerQueryEnd(var18);
               pendingQuery = var18;
            }
         }
      }
   }

   private static void writeUniforms(CommandEncoder var0, int var1) {
      q var2 = y.HAND_MOVEMENT;
      float[] var3 = new float[9];
      float var4 = var2.blurRadiance.enabled() ? B0.m187(var3) : 0.0F;
      Std140Builder var5 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(projection)
         .putMat4f(modelView)
         .putVec4(var3[0], var3[1], var3[2], var4)
         .putVec4(var3[3], var3[4], var3[5], var2.blurStrength.floatValue())
         .putVec4(var3[6], var3[7], var3[8], (float)(B0.m185() % 3600.0))
         .putVec4(width, height, var1, 0.0F)
         .putVec4(light & 65535, light >>> 16 & 65535, 0.0F, 0.0F)
         .putVec4(ndc(rect[0] - 14.0F, width), ndc(rect[1] - 14.0F, height), ndc(rect[2] + 14.0F, width), ndc(rect[3] + 14.0F, height));

      for (int var6 = 0; var6 < 160; var6++) {
         var5.putMat4f(ghosts[var6]);
      }

      for (int var7 = 0; var7 < 160; var7++) {
         var5.putVec4(ages[var7 * 2], ages[var7 * 2 + 1], 0.0F, 0.0F);
      }

      var0.writeToBuffer(uniforms.slice(), var5.get());
   }

   private static float ndc(float var0, int var1) {
      return Math.clamp(var0 / var1 * 2.0F - 1.0F, -1.0F, 1.0F);
   }

   private static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(d.GHOSTS).isValid()
         && var0.precompilePipeline(d.COMPOSITE).isValid()
         && (!shaders || var0.precompilePipeline(d.MASK).isValid() && var0.precompilePipeline(d.COMPOSITE_MASKED).isValid());
   }

   private static void ensureTargets(GpuDevice var0, int var1, int var2) {
      if (color == null || width != var1 || height != var2) {
         closeTargets();
         byte var3 = 12;
         int var4 = (var1 + 1) / 2;
         int var5 = (var2 + 1) / 2;
         color = var0.createTexture(() -> "uwu client hand trail", var3, TextureFormat.RGBA8, var4, var5, 1, 1);
         depth = var0.createTexture(() -> "uwu client hand trail depth", var3, TextureFormat.DEPTH32, var4, var5, 1, 1);
         colorView = var0.createTextureView(color);
         depthView = var0.createTextureView(depth);
         width = var1;
         height = var2;
      }
   }

   private static void ensureMask(GpuDevice var0, int var1, int var2) {
      if (mask == null || maskWidth != var1 || maskHeight != var2) {
         if (mask != null) {
            maskView.close();
            mask.close();
         }

         mask = var0.createTexture(() -> "uwu client hand trail mask", 12, TextureFormat.RED8, var1, var2, 1, 1);
         maskView = var0.createTextureView(mask);
         maskWidth = var1;
         maskHeight = var2;
      }
   }

   private static void closeTargets() {
      if (color != null) {
         colorView.close();
         depthView.close();
         color.close();
         depth.close();
         depth = null;
         color = null;
         depthView = null;
         colorView = null;
      }
   }

   private static void ensureUniforms(GpuDevice var0) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client hand trail uniforms", 136, 13024L);
         staging = MemoryUtil.memAlloc(13024);
      }
   }

   private static void ensureVertices(GpuDevice var0, long var1) {
      if (vertices == null || vertices.size() < var1) {
         long var3 = 65536L;

         while (var3 < var1) {
            var3 <<= 1;
         }

         if (vertices != null) {
            vertices.close();
         }

         vertices = var0.createBuffer(() -> "uwu client hand trail vertices", 40, var3);
      }
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingCpu = 0.0;
      timingGpu = 0.0;
      timingGhosts = 0;
      timingFrames = 0;
   }

   private static GpuQuery beginTiming(CommandEncoder var0, int var1) {
      if (pendingQuery != null) {
         OptionalLong var2 = pendingQuery.getValue();
         if (var2.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingGpu = timingGpu + var2.getAsLong() / 1000000.0;
         if (++timingFrames == 120) {
            qo.LOGGER
               .info(
                  "uwu client hand trail: {} ms CPU, {} ms GPU per frame ({} moments on average, {}x{})",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     timingGhosts / timingFrames,
                     width,
                     height
                  }
               );
            timingCpu = 0.0;
            timingGpu = 0.0;
            timingGhosts = 0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client hand trail failed", var0);
      }
   }

   static {
      for (int var0 = 0; var0 < 160; var0++) {
         ghosts[var0] = new Matrix4f();
      }
   }

   public interface w {
      void at(float var1, Matrix4f var2);

      default boolean absolute() {
         return false;
      }
   }
}