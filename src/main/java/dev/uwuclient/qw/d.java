package dev.uwuclient.qw;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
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
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_1044;
import net.minecraft.class_1059;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.joml.FrustumIntersection;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

final class d {
   private static final int FRAME_BYTES = 256;
   private static final int PER_DRAW = 128;
   private static final int CHUNK_BYTES = 8192;
   private static final int MAX_CHUNKS = 48;
   private static final int MAX_GLOWS = 256;
   private static final int GLOW_BYTES = 8192;
   private static final int MAX_BEAMS = 64;
   private static final int BEAM_BYTES = 2048;
   private static final double BEAM_RANGE = 72.0;
   private static final float BEAM = 0.34F;
   private static final float BEAM_SPREAD = 0.78F;
   static float strength = 1.15F;
   private static final RenderPipeline LIGHT = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/fullbright_light"))
      .withVertexShader(qo.id("core/fullbright_light"))
      .withFragmentShader(qo.id("core/fullbright_light"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("UwuClientFullbright", class_10789.field_60031)
      .withSampler("SceneSampler")
      .withSampler("DepthSampler")
      .withSampler("FieldA")
      .withSampler("FieldB")
      .withSampler("LightSampler")
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final RenderPipeline LAMP = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/fullbright_lamp"))
      .withVertexShader(qo.id("core/fullbright_lamp"))
      .withFragmentShader(qo.id("core/fullbright_lamp"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("UwuClientFullbright", class_10789.field_60031)
      .withUniform("FullbrightLamps", class_10789.field_60031)
      .withSampler("AtlasSampler")
      .withSampler("FieldA")
      .withSampler("FieldB")
      .withSampler("LightSampler")
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27379)
      .build();
   private static final RenderPipeline GLOW = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/fullbright_glow"))
      .withVertexShader(qo.id("core/fullbright_glow"))
      .withFragmentShader(qo.id("core/fullbright_glow"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("UwuClientFullbright", class_10789.field_60031)
      .withUniform("FullbrightGlows", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.ADDITIVE)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final RenderPipeline BEAM_PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/fullbright_beam"))
      .withVertexShader(qo.id("core/fullbright_beam"))
      .withFragmentShader(qo.id("core/fullbright_beam"))
      .withUniform("Fog", class_10789.field_60031)
      .withUniform("UwuClientFullbright", class_10789.field_60031)
      .withUniform("FullbrightBeams", class_10789.field_60031)
      .withSampler("DepthSampler")
      .withBlend(BlendFunction.ADDITIVE)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static GpuBuffer frame;
   private static GpuBuffer lampData;
   private static GpuBuffer glowData;
   private static GpuBuffer beamData;
   private static GpuBuffer vertices;
   private static GpuBuffer indices;
   private static ByteBuffer frameStaging;
   private static ByteBuffer lampStaging;
   private static ByteBuffer glowStaging;
   private static ByteBuffer beamStaging;
   private static int meshVersion = Integer.MIN_VALUE;
   private static final GpuTexture[] FIELDS = new GpuTexture[2];
   private static final GpuTextureView[] FIELD_VIEWS = new GpuTextureView[2];
   private static final int[][] ORIGINS = new int[2][3];
   private static final boolean[] PRESENT = new boolean[2];
   private static int newest = -1;
   private static long blendStart;
   private static long fieldGeneration = Long.MIN_VALUE;
   private static GpuTexture scene;
   private static GpuTextureView sceneView;
   private static final FrustumIntersection FRUSTUM = new FrustumIntersection();
   private static String lastError;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private d() {
   }

   static void render(long var0) {
      GpuDevice var2 = RenderSystem.getDevice();
      if (var2.precompilePipeline(LIGHT).isValid()
         && var2.precompilePipeline(LAMP).isValid()
         && var2.precompilePipeline(GLOW).isValid()
         && var2.precompilePipeline(BEAM_PIPELINE).isValid()) {
         try {
            draw(var2, var0);
         } catch (Throwable var5) {
            String var4 = var5.toString();
            if (!var4.equals(lastError)) {
               lastError = var4;
               qo.LOGGER.error("uwu client fullbright failed", var5);
            }
         }
      }
   }

   private static void draw(GpuDevice var0, long var1) {
      class_310 var3 = class_310.method_1551();
      class_276 var4 = var3.method_1522();
      GpuTextureView var5 = var4.method_71639();
      GpuTextureView var6 = var4.method_71640();
      GpuTexture var7 = var4.method_30277();
      GpuBufferSlice var8 = z.fog;
      if (var5 != null && var6 != null && var7 != null && var8 != null) {
         ensure(var0);
         CommandEncoder var9 = var0.createCommandEncoder();
         takeField(var9, var1);
         GpuQuery var10 = z.timing ? beginTiming(var9) : null;

         try {
            p var11 = y.FULLBRIGHT;
            float var12 = var11.glow.floatValue();
            writeFrame(var9, var4, var11, var12, var1);
            FRUSTUM.set(z.VIEW_PROJ);
            class_12137 var13 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            class_12137 var14 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
            GpuTextureView var15 = var3.field_1773.method_22974().method_71650();
            int var16 = newest < 0 ? 0 : 1 - newest;
            int var17 = newest < 0 ? 0 : newest;
            GpuTextureView var18 = FIELD_VIEWS[PRESENT[var16] ? var16 : var17];
            GpuTextureView var19 = FIELD_VIEWS[var17];
            if (PRESENT[0] || PRESENT[1]) {
               ensureScene(var0, var7, var4.field_1482, var4.field_1481);
               var9.copyTextureToTexture(var7, scene, 0, 0, 0, 0, 0, var4.field_1482, var4.field_1481);
               RenderPass var20 = var9.createRenderPass(() -> "uwu client fullbright light", var5, OptionalInt.empty());

               try {
                  var20.setPipeline(LIGHT);
                  RenderSystem.bindDefaultUniforms(var20);
                  var20.setUniform("Fog", var8);
                  var20.setUniform("UwuClientFullbright", frame);
                  var20.bindTexture("SceneSampler", sceneView, var13);
                  var20.bindTexture("DepthSampler", var6, var13);
                  var20.bindTexture("FieldA", var18, var14);
                  var20.bindTexture("FieldB", var19, var14);
                  var20.bindTexture("LightSampler", var15, var14);
                  var20.draw(0, 3);
               } catch (Throwable var42) {
                  if (var20 != null) {
                     try {
                        var20.close();
                     } catch (Throwable var39) {
                        var42.addSuppressed(var39);
                     }
                  }

                  throw var42;
               }

               if (var20 != null) {
                  var20.close();
               }
            }

            e.z var45 = e.mesh();
            if (var45 != null) {
               if (var45.version() != meshVersion || vertices == null || indices == null) {
                  if (vertices != null) {
                     vertices.close();
                  }

                  if (indices != null) {
                     indices.close();
                  }

                  vertices = var0.createBuffer(() -> "uwu client fullbright lamps", 32, var45.vertices().duplicate());
                  indices = var0.createBuffer(() -> "uwu client fullbright lamp indices", 64, var45.indices().duplicate());
                  meshVersion = var45.version();
               }

               List<d.m> var21 = lamps(var1);
               if (!var21.isEmpty()) {
                  class_1044 var22 = var3.method_1531().method_4619(class_1059.field_5275);
                  RenderPass var23 = var9.createRenderPass(() -> "uwu client fullbright lamps", var5, OptionalInt.empty(), var6, OptionalDouble.empty());

                  try {
                     var23.setPipeline(LAMP);
                     RenderSystem.bindDefaultUniforms(var23);
                     var23.setUniform("Fog", var8);
                     var23.setUniform("UwuClientFullbright", frame);
                     var23.bindTexture("AtlasSampler", var22.method_71659(), var22.method_75484());
                     var23.bindTexture("FieldA", var18, var14);
                     var23.bindTexture("FieldB", var19, var14);
                     var23.bindTexture("LightSampler", var15, var14);
                     var23.setVertexBuffer(0, vertices);
                     var23.setIndexBuffer(indices, class_5595.field_27373);

                     for (d.m var25 : var21) {
                        var23.setUniform("FullbrightLamps", lampData.slice(var25.chunk * 8192L, 8192L));
                        var23.drawIndexed(var25.model.baseVertex, var25.model.firstIndex, var25.model.indexCount, var25.count);
                     }
                  } catch (Throwable var43) {
                     if (var23 != null) {
                        try {
                           var23.close();
                        } catch (Throwable var38) {
                           var43.addSuppressed(var38);
                        }
                     }

                     throw var43;
                  }

                  if (var23 != null) {
                     var23.close();
                  }
               }
            }

            int var46 = var12 > 0.0F && var11.beams.get() ? beams(var9, var1, var12) : 0;
            if (var46 > 0) {
               RenderPass var47 = var9.createRenderPass(() -> "uwu client fullbright beams", var5, OptionalInt.empty());

               try {
                  var47.setPipeline(BEAM_PIPELINE);
                  RenderSystem.bindDefaultUniforms(var47);
                  var47.setUniform("Fog", var8);
                  var47.setUniform("UwuClientFullbright", frame);
                  var47.setUniform("FullbrightBeams", beamData);
                  var47.bindTexture("DepthSampler", var6, var13);
                  var47.draw(0, var46 * 6);
               } catch (Throwable var41) {
                  if (var47 != null) {
                     try {
                        var47.close();
                     } catch (Throwable var37) {
                        var41.addSuppressed(var37);
                     }
                  }

                  throw var41;
               }

               if (var47 != null) {
                  var47.close();
               }
            }

            int var48 = var12 > 0.0F ? glows(var9, var1, var12) : 0;
            if (var48 > 0) {
               RenderPass var49 = var9.createRenderPass(() -> "uwu client fullbright glow", var5, OptionalInt.empty());

               try {
                  var49.setPipeline(GLOW);
                  RenderSystem.bindDefaultUniforms(var49);
                  var49.setUniform("Fog", var8);
                  var49.setUniform("UwuClientFullbright", frame);
                  var49.setUniform("FullbrightGlows", glowData);
                  var49.bindTexture("DepthSampler", var6, var13);
                  var49.draw(0, var48 * 6);
               } catch (Throwable var40) {
                  if (var49 != null) {
                     try {
                        var49.close();
                     } catch (Throwable var36) {
                        var40.addSuppressed(var36);
                     }
                  }

                  throw var40;
               }

               if (var49 != null) {
                  var49.close();
               }
            }
         } finally {
            if (var10 != null) {
               var9.timerQueryEnd(var10);
               pendingQuery = var10;
            }
         }
      }
   }

   private static void ensure(GpuDevice var0) {
      if (frame == null) {
         frame = var0.createBuffer(() -> "uwu client fullbright", 136, 256L);
         lampData = var0.createBuffer(() -> "uwu client fullbright lamps", 136, 393216L);
         glowData = var0.createBuffer(() -> "uwu client fullbright glow", 136, 8192L);
         beamData = var0.createBuffer(() -> "uwu client fullbright beams", 136, 2048L);
         frameStaging = MemoryUtil.memAlloc(256);
         lampStaging = MemoryUtil.memAlloc(393216);
         glowStaging = MemoryUtil.memAlloc(8192);
         beamStaging = MemoryUtil.memAlloc(2048);

         for (int var1 = 0; var1 < 2; var1++) {
            int var2 = var1;
            FIELDS[var1] = var0.createTexture(() -> "uwu client fullbright light " + var2, 5, TextureFormat.RGBA8, 1024, 1024, 1, 1);
            FIELD_VIEWS[var1] = var0.createTextureView(FIELDS[var1]);
         }
      }
   }

   private static void ensureScene(GpuDevice var0, GpuTexture var1, int var2, int var3) {
      if (scene == null || scene.getWidth(0) != var2 || scene.getHeight(0) != var3 || scene.getFormat() != var1.getFormat()) {
         if (sceneView != null) {
            sceneView.close();
         }

         if (scene != null) {
            scene.close();
         }

         scene = var0.createTexture(() -> "uwu client fullbright scene", 5, var1.getFormat(), var2, var3, 1, 1);
         sceneView = var0.createTextureView(scene);
      }
   }

   private static void takeField(CommandEncoder var0, long var1) {
      if (c.generation() != fieldGeneration) {
         fieldGeneration = c.generation();
         PRESENT[0] = PRESENT[1] = false;
         newest = -1;
      }

      c.d var3 = c.take();
      if (var3 != null) {
         try {
            if (var3.generation() == fieldGeneration) {
               int var4 = newest < 0 ? 0 : 1 - newest;
               var0.writeToTexture(FIELDS[var4], var3.texels(), class_1012.field_4997, 0, 0, 0, 0, 1024, 1024);
               ORIGINS[var4][0] = var3.x();
               ORIGINS[var4][1] = var3.y();
               ORIGINS[var4][2] = var3.z();
               PRESENT[var4] = true;
               newest = var4;
               blendStart = var1;
               return;
            }
         } finally {
            c.giveBack(var3.texels());
         }
      }
   }

   private static void writeFrame(CommandEncoder var0, class_276 var1, p var2, float var3, long var4) {
      int var6 = newest < 0 ? 0 : 1 - newest;
      int var7 = newest < 0 ? 0 : newest;
      float var8 = newest < 0 ? 0.0F : Math.clamp((float)(var4 - blendStart) / 1.25E8F, 0.0F, 1.0F);
      boolean var9 = newest >= 0 && PRESENT[var6] && var6 != var7;
      if (!var9) {
         var6 = var7;
      }

      Vector3f var10 = new Vector3f();
      Vector3f var11 = new Vector3f();
      colours(var2, var10, var11);
      Vector3f var12 = z.VIEW.positiveX(new Vector3f());
      Vector3f var13 = z.VIEW.positiveY(new Vector3f());
      Std140Builder var14 = Std140Builder.intoBuffer(frameStaging.clear())
         .putMat4f(z.VIEW_PROJ)
         .putMat4f(z.INVERSE)
         .putVec4(var1.field_1482, var1.field_1481, var9 ? var8 : 1.0F, (float)(var4 % 3600000000000L) / 1.0E9F)
         .putVec4((float)(ORIGINS[var6][0] - z.camX), (float)(ORIGINS[var6][1] - z.camY), (float)(ORIGINS[var6][2] - z.camZ), var9 ? 1.0F : 0.0F)
         .putVec4(
            (float)(ORIGINS[var7][0] - z.camX),
            (float)(ORIGINS[var7][1] - z.camY),
            (float)(ORIGINS[var7][2] - z.camZ),
            newest >= 0 && PRESENT[var7] ? 1.0F : 0.0F
         )
         .putVec4(var10.x, var10.y, var10.z, strength)
         .putVec4(var11.x, var11.y, var11.z, var3)
         .putVec4(var12.x, var12.y, var12.z, var2.between.floatValue())
         .putVec4(var13.x, var13.y, var13.z, 0.0F)
         .putVec4(0.0F, 0.0F, 0.0F, 0.0F);
      var0.writeToBuffer(frame.slice(), var14.get());
   }

   private static void colours(p var0, Vector3f var1, Vector3f var2) {
      String var3 = var0.light.get();
      switch (var3) {
         case "Accent":
            int var5 = B0.m49();
            var1.set((var5 >> 16 & 0xFF) / 255.0F, (var5 >> 8 & 0xFF) / 255.0F, (var5 & 0xFF) / 255.0F);
            float var6 = Math.max(var1.x, Math.max(var1.y, var1.z));
            var1.div(Math.max(var6, 0.05F));
            var2.set(var1).mul(1.0F, 0.94F, 0.88F);
            break;
         case "White":
            var1.set(0.93F, 0.96F, 1.0F);
            var2.set(1.0F, 0.95F, 0.88F);
            break;
         default:
            var1.set(1.0F, 0.8F, 0.56F);
            var2.set(1.0F, 0.68F, 0.38F);
      }
   }

   private static List<d.m> lamps(long var0) {
      ArrayList var2 = new ArrayList();
      List var3 = n.LAMPS;
      if (var3.isEmpty()) {
         return var2;
      } else {
         e.o var4 = e.chain();
         double var5 = (class_310.method_1551().field_1690.method_38521() + 1) * 16.0;
         ArrayList<k> var7 = new ArrayList(var3);
         var7.sort(Comparator.comparingInt(var0x -> var0x.model.index));
         ByteBuffer var8 = lampStaging;
         int var9 = -1;
         int var10 = 0;
         e.o var11 = null;

         for (k var13 : var7) {
            double var14 = var13.x - z.camX;
            double var16 = var13.y - z.camY;
            double var18 = var13.z - z.camZ;
            if (!(var14 * var14 + var16 * var16 + var18 * var18 > var5 * var5)) {
               float var20 = size(var13, var0);
               if (!(var20 <= 0.002F) && seen(var13, var14, var16, var18, var20)) {
                  if (var13.model != var11 || var10 == 128) {
                     if (var11 != null && var10 > 0) {
                        var2.add(new d.m(var11, var9, var10));
                     }

                     if (var9 + 1 >= 48) {
                        var11 = null;
                        break;
                     }

                     var9++;
                     var10 = 0;
                     var11 = var13.model;
                  }

                  float var21 = z.glowOf(var13, var0);
                  float var22 = var13.kind == 0 ? 0.55F + 0.45F * Math.min(var20, 1.0F) : var20;
                  float var23 = var13.kind == 2 ? var13.chain * var20 * var13.scale : 0.0F;
                  put(
                     var8,
                     var9,
                     var10++,
                     (float)var14,
                     (float)(var16 - var23),
                     (float)var18,
                     var13.yaw,
                     var22 * var13.scale,
                     var20 * var13.scale,
                     var21,
                     var13.street() ? 0.0F : 1.0F,
                     var13.blockLight / 15.0F,
                     var13.skyLight / 15.0F,
                     var13.seed
                  );
               }
            }
         }

         if (var11 != null && var10 > 0) {
            var2.add(new d.m(var11, var9, var10));
         }

         if (var4 != null && var9 + 1 < 48) {
            int var25 = var9 + 1;
            var9 = var25;
            var10 = 0;

            for (k var29 : var7) {
               if (var29.kind == 2 && var29.chain != 0) {
                  double var15 = var29.x - z.camX;
                  double var17 = var29.y - z.camY;
                  double var19 = var29.z - z.camZ;
                  if (!(var15 * var15 + var17 * var17 + var19 * var19 > var5 * var5)) {
                     float var30 = size(var29, var0);
                     if (!(var30 <= 0.002F) && seen(var29, var15, var17, var19, var30)) {
                        for (int var31 = 0; var31 < var29.chain; var31++) {
                           if (var10 == 128) {
                              var2.add(new d.m(var4, var9, var10));
                              if (var9 + 1 >= 48) {
                                 var10 = 0;
                                 break;
                              }

                              var9++;
                              var10 = 0;
                           }

                           put(
                              var8,
                              var9,
                              var10++,
                              (float)var15,
                              (float)(var17 - var31 * var30 * var29.scale),
                              (float)var19,
                              var29.yaw,
                              var30 * var29.scale,
                              var30 * var29.scale,
                              z.glowOf(var29, var0),
                              1.0F,
                              var29.blockLight / 15.0F,
                              var29.skyLight / 15.0F,
                              var29.seed
                           );
                        }
                     }
                  }
               }
            }

            if (var10 > 0) {
               var2.add(new d.m(var4, var9, var10));
            } else {
               var9--;
            }
         }

         if (!var2.isEmpty()) {
            int var26 = (var9 + 1) * 8192;
            CommandEncoder var28 = RenderSystem.getDevice().createCommandEncoder();
            var28.writeToBuffer(lampData.slice(0L, var26), var8.duplicate().position(0).limit(var26));
         }

         return var2;
      }
   }

   private static boolean seen(k var0, double var1, double var3, double var5, float var7) {
      e.o var8 = var0.model;
      float var9 = var0.scale * Math.max(var7, 1.0F);
      float var10 = var8.maxX - var8.minX;
      float var11 = var8.maxY - var8.minY;
      float var12 = var8.maxZ - var8.minZ;
      float var13 = 0.5F * (float)Math.sqrt(var10 * var10 + var11 * var11 + var12 * var12) * var9 + 0.25F;
      float var14 = (var8.minY + var8.maxY) * 0.5F * var9;
      float var15 = var0.kind == 2 ? var0.chain * var0.scale * var7 : 0.0F;
      return FRUSTUM.testSphere((float)var1, (float)var3 + var14 - var15 * 0.5F, (float)var5, var13 + var15 * 0.5F)
         && !dev.uwuclient.ea.k.hides(var1, var3 + var14 - var15 * 0.5F, var5, var13 + var15 * 0.5F);
   }

   private static void put(
      ByteBuffer var0,
      int var1,
      int var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      int var14 = var1 * 8192 + var2 * 64;
      var0.putFloat(var14, var3).putFloat(var14 + 4, var4).putFloat(var14 + 8, var5).putFloat(var14 + 12, var6);
      var0.putFloat(var14 + 16, var7).putFloat(var14 + 20, var8).putFloat(var14 + 24, var9).putFloat(var14 + 28, var10);
      var0.putFloat(var14 + 32, var11).putFloat(var14 + 36, var12).putFloat(var14 + 40, var13).putFloat(var14 + 44, 0.0F);
      var0.putFloat(var14 + 48, 0.0F).putFloat(var14 + 52, 0.0F).putFloat(var14 + 56, 0.0F).putFloat(var14 + 60, 0.0F);
   }

   private static float size(k var0, long var1) {
      float var3 = z.grown(var0, var1);
      float var4 = z.goneFor(var0, var1);
      float var5 = var3 - 1.0F;
      float var6 = 1.0F + 2.4F * var5 * var5 * var5 + 1.4F * var5 * var5;
      float var7 = 1.0F - var4 * var4;
      return Math.max(0.0F, var6) * var7;
   }

   private static int glows(CommandEncoder var0, long var1, float var3) {
      ArrayList<float[]> var4 = new ArrayList<>();
      double var5 = (class_310.method_1551().field_1690.method_38521() + 1) * 16.0;

      for (k var8 : n.LAMPS) {
         float var9 = z.glowOf(var8, var1);
         if (!(var9 <= 0.01F)) {
            float var10 = size(var8, var1);

            for (int var11 = 0; var11 < var8.headCount(); var11++) {
               double var12 = var8.heads[var11 * 3] - z.camX;
               double var14 = var8.heads[var11 * 3 + 1] - z.camY;
               double var16 = var8.heads[var11 * 3 + 2] - z.camZ;
               double var18 = var12 * var12 + var14 * var14 + var16 * var16;
               if (!(var18 > var5 * var5)) {
                  float var20 = var8.model.heads.get(var11).radius() * var8.scale * Math.min(var10, 1.0F);
                  if (FRUSTUM.testSphere((float)var12, (float)var14, (float)var16, var20 * 6.0F + 0.5F)
                     && !dev.uwuclient.ea.k.hides(var12, var14, var16, var20)) {
                     var4.add(new float[]{(float)var12, (float)var14, (float)var16, var20, var9, var8.street() ? 0.0F : 1.0F, (float)var18});
                  }
               }
            }
         }
      }

      if (var4.isEmpty()) {
         return 0;
      } else {
         var4.sort(Comparator.comparingDouble(var0x -> var0x[6]));
         int var21 = Math.min(256, var4.size());
         Vector3f var22 = new Vector3f();
         Vector3f var23 = new Vector3f();
         colours(y.FULLBRIGHT, var22, var23);
         Std140Builder var24 = Std140Builder.intoBuffer(glowStaging.clear());

         for (int var25 = 0; var25 < 256; var25++) {
            if (var25 >= var21) {
               var24.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
            } else {
               float[] var26 = (float[])var4.get(var25);
               Vector3f var13 = var26[5] > 0.5F ? var23 : var22;
               float var27 = var26[3] * (2.2F + 3.6F * var3);
               float var15 = var26[4] * var3 * 0.55F;
               float var28 = Math.clamp(var26[3] / Math.max(var27, 0.001F) * 0.9F, 0.08F, 0.6F);
               var24.putVec4(var26[0], var26[1], var26[2], var27).putVec4(var13.x * var15, var13.y * var15, var13.z * var15, var28);
            }
         }

         var0.writeToBuffer(glowData.slice(), var24.get());
         return var21;
      }
   }

   private static int beams(CommandEncoder var0, long var1, float var3) {
      ArrayList<float[]> var4 = new ArrayList<>();

      for (k var6 : n.LAMPS) {
         if (var6.street()) {
            float var7 = z.glowOf(var6, var1);
            if (!(var7 <= 0.01F)) {
               float var8 = Math.min(size(var6, var1), 1.0F);
               float var9 = var7 / (float)Math.sqrt(var6.headCount());

               for (int var10 = 0; var10 < var6.headCount(); var10++) {
                  float var11 = var6.model.heads.get(var10).radius() * var6.scale * var8;
                  double var12 = var6.heads[var10 * 3] - z.camX;
                  double var14 = var6.heads[var10 * 3 + 2] - z.camZ;
                  double var16 = var6.heads[var10 * 3 + 1] - var11 * 0.35 - z.camY;
                  double var18 = var12 * var12 + var16 * var16 + var14 * var14;
                  if (!(var18 > 5184.0)) {
                     float var20 = (float)(var6.heads[var10 * 3 + 1] - var11 * 0.35 - var6.y + 0.2) * var8;
                     if (!(var20 < 0.8F)) {
                        float var21 = var20 * 0.78F;
                        if (FRUSTUM.testSphere(
                           (float)var12, (float)var16 - var20 * 0.5F, (float)var14, (float)Math.sqrt(var20 * var20 * 0.25F + var21 * var21 * 2.0F)
                        )) {
                           var4.add(new float[]{(float)var12, (float)var16, (float)var14, var20, var9, (float)var18});
                        }
                     }
                  }
               }
            }
         }
      }

      if (var4.isEmpty()) {
         return 0;
      } else {
         var4.sort(Comparator.comparingDouble(var0x -> var0x[5]));
         int var22 = Math.min(64, var4.size());
         Vector3f var23 = new Vector3f();
         Vector3f var24 = new Vector3f();
         colours(y.FULLBRIGHT, var23, var24);
         Std140Builder var25 = Std140Builder.intoBuffer(beamStaging.clear());

         for (int var26 = 0; var26 < 64; var26++) {
            if (var26 >= var22) {
               var25.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
            } else {
               float[] var27 = (float[])var4.get(var26);
               float var28 = var27[4] * var3 * 0.34F;
               var25.putVec4(var27[0], var27[1], var27[2], var27[3]).putVec4(var23.x * var28, var23.y * var28, var23.z * var28, 0.78F);
            }
         }

         var0.writeToBuffer(beamData.slice(), var25.get());
         return var22;
      }
   }

   static String describe() {
      return "fields "
         + (PRESENT[0] ? "at " + ORIGINS[0][0] + " " + ORIGINS[0][1] + " " + ORIGINS[0][2] : "none")
         + " / "
         + (PRESENT[1] ? "at " + ORIGINS[1][0] + " " + ORIGINS[1][1] + " " + ORIGINS[1][2] : "none")
         + ", newest "
         + newest
         + ", strength "
         + strength;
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
               .info("uwu client fullbright: {} ms GPU per frame ({} lamps)", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), n.LAMPS.size());
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private record m(e.o model, int chunk, int count) {
   }
}