package dev.uwuclient.packages.client.w;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.p.e;
import dev.uwuclient.f.h;
import dev.uwuclient.packages.client.qs.f;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.OptionalInt;
import java.util.Random;
import net.minecraft.class_12206;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3610;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_9909;
import net.minecraft.class_9916;
import net.minecraft.class_9925;
import net.minecraft.class_9960;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class u {
   private static final int CAPACITY = 2600;
   private static final int IMPACTS = 400;
   private static final int MAX_QUADS = 6200;
   private static final int RAIN = 0;
   private static final int SNOW = 1;
   private static final int FIRE = 2;
   private static final int RING = 3;
   private static final int SNOW_REST = 4;
   private static final int SPARK = 5;
   private static final int BOLT = 6;
   private static final int VERTEX = e.AMBIENCE_VERTEX_SIZE;
   private static final int QUAD = VERTEX * 4;
   private static final float TAU = (float) (Math.PI * 2);
   private static final Random RANDOM = new Random(1985171525L);
   private static final u.r[] PARTICLES = new u.r[2600];
   private static final u.l[] IMPACT_POOL = new u.l[400];
   private static final u.o TERRAIN = new u.o();
   private static final float[] WEIGHTS = new float[3];
   private static final float[] GEOMETRY = new float[74400];
   private static final int[] COLORS = new int[12400];
   private static final long[] ORDER = new long[6200];
   private static final long[] SORTED = new long[6200];
   private static final int[] BUCKETS = new int[256];
   private static final float[] LIGHTNING = new float[1120];
   private static class_638 lastLevel;
   private static long lastNanos;
   private static float time;
   private static float fade;
   private static float air = 1.0F;
   private static float size = 1.0F;
   private static float range = 24.0F;
   private static float wind = 0.5F;
   private static float intensity = 1.0F;
   private static float lit = 1.0F;
   private static float boltAge = 10.0F;
   private static float strikeAfter = 3.5F;
   private static float flash;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static double boltX;
   private static double boltY;
   private static double boltZ;
   private static float forwardX;
   private static float forwardY;
   private static float forwardZ;
   private static int count;
   private static int impactCursor;
   private static int quads;
   private static int boltSegments;
   private static int flashCount;
   private static boolean initialized;
   private static boolean devStrike;
   private static ByteBuffer vertices;
   private static ByteBuffer staging;
   private static GpuBuffer vertexBuffer;
   private static GpuBuffer uniforms;
   private static String lastError;
   private static final Matrix4f levelView = new Matrix4f();
   private static boolean afterLevel;
   private static int waiting;
   private static GpuBufferSlice waitingFog;
   private static GpuBuffer projection;
   private static ByteBuffer projectionStaging;
   private static final Matrix4f levelProjection = new Matrix4f();

   private u() {
   }

   public static void capture(Matrix4fc var0, Matrix4fc var1) {
      if (!f.capturing()) {
         levelView.set(var0);
         levelProjection.set(var1);
         afterLevel = dev.uwuclient.packages.client.oj.o.inUse();
         waiting = 0;
         if (afterLevel && y.WEATHER.enabled()) {
            h.want();
         }
      }
   }

   public static void renderAfterLevel() {
      int var0 = waiting;
      waiting = 0;
      if (var0 != 0 && waitingFog != null && !f.capturing()) {
         class_276 var1 = class_310.method_1551().method_1522();
         RenderSystem.setShaderFog(waitingFog);
         draw(var1, var1, var0, h.draw());
      }
   }

   public static float flash() {
      return flash;
   }

   public static int precipitationCount() {
      int var0 = 0;

      for (int var1 = 0; var1 < count; var1++) {
         if (PARTICLES[var1].alive) {
            var0++;
         }
      }

      return var0;
   }

   public static int impactCount() {
      int var0 = 0;

      for (u.l var4 : IMPACT_POOL) {
         if (var4.life > 0.0F) {
            var0++;
         }
      }

      return var0;
   }

   public static int flashCount() {
      return flashCount;
   }

   public static String lastError() {
      return lastError;
   }

   public static void devFlash() {
      if (Boolean.getBoolean("uwuclient.dev")) {
         strikeAfter = 0.0F;
         devStrike = true;
      }
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      if (!f.capturing()) {
         class_310 var3 = class_310.method_1551();
         class_638 var4 = var3.field_1687;
         long var5 = System.nanoTime();
         float var7 = lastNanos == 0L ? 0.0F : Math.min(0.075F, (float)(var5 - lastNanos) / 1.0E9F);
         lastNanos = var5;
         if (var4 != lastLevel) {
            reset();
            lastLevel = var4;
         }

         if (var4 != null) {
            if (var3.method_1493()) {
               var7 = 0.0F;
            }

            dev.uwuclient.w.y var8 = y.WEATHER;
            class_4184 var9 = var3.field_1773.method_19418();
            class_243 var10 = var9.method_71156();
            if (initialized && var10.method_1025(new class_243(camX, camY, camZ)) > range * range) {
               reset();
            }

            camX = var10.field_1352;
            camY = var10.field_1351;
            camZ = var10.field_1350;
            Vector3fc var11 = var9.method_19335();
            forwardX = var11.x();
            forwardY = var11.y();
            forwardZ = var11.z();
            time += var7;
            fade = approach(fade, var8.enabled() ? 1.0F : 0.0F, var7 / 1.2F);
            if (fade == 0.0F && !var8.enabled()) {
               clearField();
            } else {
               float var12 = initialized ? 1.0F - (float)Math.exp(-var7 * 3.0F) : 1.0F;
               size = size + (var8.size.floatValue() - size) * var12;
               range = range + (var8.range.floatValue() - range) * var12;
               wind = wind + (var8.wind.floatValue() - wind) * var12;
               intensity = intensity + (var8.intensity.floatValue() - intensity) * var12;
               air = approach(air, var9.method_19334() == class_5636.field_27888 ? 1.0F : 0.0F, var7 * 3.0F);
               lit = var4.method_8597().comp_642()
                  ? 0.3F + 0.7F * class_3532.method_15363((Float)var9.method_75756().method_75689(class_12206.field_64346, var9.method_55437()), 0.0F, 1.0F)
                  : 0.55F;
               int var13 = var8.mode.is("Snow") ? 1 : (var8.mode.is("Fire") ? 2 : 0);

               for (int var14 = 0; var14 < 3; var14++) {
                  WEIGHTS[var14] = WEIGHTS[var14] + ((var14 == var13 ? 1 : 0) - WEIGHTS[var14]) * var12;
               }

               int var20 = Math.clamp((long)Math.round(range * intensity * (var13 == 0 ? 34 : (var13 == 1 ? 29 : 17))), 40, 2600);

               for (int var15 = count; var15 < var20; var15++) {
                  spawn(PARTICLES[var15], var4, var13, true);
               }

               count = var20;
               update(var4, var13, var7);
               lightning(var4, var8, var13, var7);
               initialized = true;
               quads = 0;
               if (air > 0.001F) {
                  build();
               }

               if (quads != 0) {
                  try {
                     if (!RenderSystem.getDevice().precompilePipeline(d.PARTICLES).isValid()) {
                        report(new IllegalStateException("Weather particle shader compilation failed"));
                        return;
                     }

                     pack();
                     if (afterLevel) {
                        waiting = quads;
                        waitingFog = var2;
                        return;
                     }

                     class_9916 var21 = var0.method_61911("uwuclient_weather_particles");
                     class_9925 var16;
                     if (var1.field_53094 != null) {
                        var1.field_53094 = var21.method_61933(var1.field_53094);
                        var21.method_61928(var1.field_53091);
                        var16 = var1.field_53094;
                     } else {
                        var1.field_53091 = var21.method_61933(var1.field_53091);
                        var16 = var1.field_53091;
                     }

                     class_9925 var17 = var1.field_53091;
                     int var18 = quads;
                     var21.method_61929(() -> {
                        RenderSystem.setShaderFog(var2);
                        draw((class_276)var16.get(), (class_276)var17.get(), var18, null);
                     });
                  } catch (Throwable var19) {
                     report(var19);
                  }
               }
            }
         }
      }
   }

   private static void update(class_638 var0, int var1, float var2) {
      float var3 = class_3532.method_15362(time * 0.045F + 0.4F) * wind;
      float var4 = class_3532.method_15374(time * 0.036F + 1.3F) * wind;

      for (int var5 = 0; var5 < count; var5++) {
         u.r var6 = PARTICLES[var5];
         if (!var6.alive) {
            var6.age -= var2;
            if (var6.age <= 0.0F && var2 > 0.0F) {
               spawn(var6, var0, var1, true);
            }
         } else if (var6.kind != var1 && WEIGHTS[var6.kind] < 0.06F) {
            spawn(var6, var0, var1, true);
         } else {
            var6.age += var2;
            double var7 = var6.y;
            if (var6.kind == 1) {
               var6.vx = var3 * 1.2F + class_3532.method_15374(time * 1.6F + var6.seed * 24.0F) * 0.38F;
               var6.vz = var4 * 1.2F + class_3532.method_15362(time * 1.2F + var6.seed * 32.0F) * 0.32F;
               var6.vy = -(0.8F + var6.seed * 0.85F);
            } else {
               var6.vx = var3 * (var6.kind == 0 ? 2.1F : 1.3F);
               var6.vz = var4 * (var6.kind == 0 ? 2.1F : 1.3F);
               var6.vy = var6.kind == 0 ? -(12.0F + var6.seed * 7.0F) : -(6.0F + var6.seed * 6.0F);
            }

            var6.x = var6.x + var6.vx * var2;
            var6.y = var6.y + var6.vy * var2;
            var6.z = var6.z + var6.vz * var2;
            double var9 = var6.x - camX;
            double var11 = var6.z - camZ;
            if (!(var9 * var9 + var11 * var11 > range * range) && !(var6.y < camY - 11.0) && !(var6.y > camY + 17.0)) {
               float var13 = top(var6, var0);
               if (!Float.isFinite(var13)) {
                  var6.alive = false;
                  var6.age = 0.4F;
               } else if (var6.y <= var13) {
                  if (var7 >= var13 - 2.0F && var13 >= camY - 11.0 && var13 <= camY + 16.0) {
                     float var14 = TERRAIN.exact(var0, var6.x, var13, var6.z);
                     if (var6.y > var14) {
                        continue;
                     }

                     if (var7 >= var14) {
                        land(var6, var14);
                     }
                  }

                  spawn(var6, var0, var1, false);
               }
            } else {
               spawn(var6, var0, var1, false);
            }
         }
      }

      for (u.l var8 : IMPACT_POOL) {
         if (var8.life > 0.0F) {
            var8.age += var2;
            if (var8.age >= var8.life) {
               var8.life = 0.0F;
            }
         }
      }
   }

   private static void spawn(u.r var0, class_638 var1, int var2, boolean var3) {
      var0.kind = var2;
      var0.seed = RANDOM.nextFloat();
      float var4 = RANDOM.nextFloat() * (float) (Math.PI * 2);
      float var5 = 1.3F + RANDOM.nextFloat() * Math.max(1.0F, range - 1.3F);
      var0.x = camX + class_3532.method_15362(var4) * var5;
      var0.z = camZ + class_3532.method_15374(var4) * var5;
      var0.y = camY + (var3 ? -10.0F + RANDOM.nextFloat() * 25.0F : 12.0F + RANDOM.nextFloat() * 3.0F);
      float var6 = top(var0, var1);
      var0.alive = Float.isFinite(var6) && var0.y > var6 + 0.04;
      var0.age = var0.alive ? (var3 && !initialized ? 0.5F : 0.0F) : 0.18F + RANDOM.nextFloat() * 0.4F;
      var0.vx = 0.0F;
      var0.vz = 0.0F;
      var0.vy = var2 == 1 ? -1.2F : -14.0F;
      var0.radius = var2 == 0 ? 0.008F + var0.seed * 0.008F : (var2 == 1 ? 0.035F + var0.seed * 0.05F : 0.018F + var0.seed * 0.024F);
   }

   private static void land(u.r var0, float var1) {
      double var2 = var0.x - camX;
      double var4 = var0.z - camZ;
      if (!(var2 * var2 + var4 * var4 > Math.min(range * range, 529.0F))) {
         u.l var6 = IMPACT_POOL[impactCursor++ % 400];
         var6.x = var0.x;
         var6.y = var1 + 0.018;
         var6.z = var0.z;
         var6.kind = var0.kind;
         var6.seed = var0.seed;
         var6.age = 0.0F;
         var6.life = var6.kind == 1 ? 1.8F : (var6.kind == 2 ? 0.95F : 0.65F);
      }
   }

   private static void build() {
      float var0 = smooth(fade) * air;

      for (int var1 = 0; var1 < count; var1++) {
         u.r var2 = PARTICLES[var1];
         if (var2.alive) {
            float var3 = (float)(var2.x - camX);
            float var4 = (float)(var2.y - camY);
            float var5 = (float)(var2.z - camZ);
            float var6 = (float)Math.sqrt(var3 * var3 + var4 * var4 + var5 * var5);
            float var7 = 1.0F - smoothstep(range * 0.76F, range, (float)Math.sqrt(var3 * var3 + var5 * var5));
            float var8 = var0 * WEIGHTS[var2.kind] * var7 * smoothstep(0.65F, 1.6F, var6) * smoothstep(0.0F, var2.kind == 0 ? 0.12F : 0.35F, var2.age);
            if (!(var8 < 0.002F)) {
               if (var2.kind == 0) {
                  emit(
                     var3,
                     var4,
                     var5,
                     var2.radius * size,
                     0,
                     (0.12F + var2.seed * 0.17F) * size,
                     var2.seed,
                     0.0F,
                     -var2.vx,
                     -var2.vy,
                     -var2.vz,
                     0.0F,
                     0.64F,
                     0.79F,
                     0.91F,
                     var8 * 0.52F,
                     0.36F,
                     0.62F,
                     0.91F,
                     var8 * 0.07F
                  );
               } else if (var2.kind == 1) {
                  emit(
                     var3,
                     var4,
                     var5,
                     var2.radius * size,
                     1,
                     time * (0.35F + var2.seed * 0.6F) + var2.seed * (float) (Math.PI * 2),
                     var2.seed,
                     0.0F,
                     0.0F,
                     1.0F,
                     0.0F,
                     0.0F,
                     0.9F,
                     0.95F,
                     1.0F,
                     var8 * 0.87F,
                     0.5F,
                     0.69F,
                     1.0F,
                     var8 * 0.055F
                  );
               } else {
                  emit(
                     var3,
                     var4,
                     var5,
                     var2.radius * size,
                     2,
                     (0.18F + var2.seed * 0.24F) * size,
                     var2.seed,
                     0.0F,
                     -var2.vx,
                     -var2.vy,
                     -var2.vz,
                     0.0F,
                     1.0F,
                     0.78F,
                     0.36F,
                     var8 * 0.85F,
                     1.0F,
                     0.22F,
                     0.035F,
                     var8 * 0.7F
                  );
               }
            }
         }
      }

      for (u.l var16 : IMPACT_POOL) {
         if (!(var16.life <= 0.0F)) {
            float var18 = (float)(var16.x - camX);
            float var20 = (float)(var16.y - camY);
            float var22 = (float)(var16.z - camZ);
            float var24 = var16.age / var16.life;
            float var9 = var0 * WEIGHTS[var16.kind] * (1.0F - smoothstep(range * 0.72F, range, (float)Math.sqrt(var18 * var18 + var22 * var22)));
            if (var16.kind == 0) {
               emit(
                  var18,
                  var20,
                  var22,
                  (0.04F + var24 * 0.34F) * size,
                  3,
                  var24,
                  var16.seed,
                  0.0F,
                  0.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  0.65F,
                  0.83F,
                  0.94F,
                  var9 * (1.0F - var24) * 0.38F,
                  0.5F,
                  0.74F,
                  1.0F,
                  var9 * (1.0F - var24) * 0.045F
               );
               if (var16.age < 0.35F) {
                  spray(var16, var18, var20, var22, var9, false);
               }
            } else if (var16.kind == 1) {
               emit(
                  var18,
                  var20,
                  var22,
                  (0.04F + var16.seed * 0.04F) * size * (1.0F - var24 * 0.55F),
                  4,
                  var24,
                  var16.seed,
                  0.0F,
                  0.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  0.93F,
                  0.97F,
                  1.0F,
                  var9 * (1.0F - var24) * 0.78F,
                  0.6F,
                  0.78F,
                  1.0F,
                  0.0F
               );
            } else {
               emit(
                  var18,
                  var20,
                  var22,
                  (0.1F + var24 * 0.46F) * size,
                  3,
                  var24,
                  var16.seed,
                  1.0F,
                  0.0F,
                  1.0F,
                  0.0F,
                  0.0F,
                  1.0F,
                  0.63F,
                  0.18F,
                  var9 * (1.0F - var24) * 0.3F,
                  1.0F,
                  0.19F,
                  0.018F,
                  var9 * (1.0F - var24) * 0.7F
               );
               spray(var16, var18, var20, var22, var9, true);
            }
         }
      }

      if (boltAge < 0.6F && flash > 0.001F) {
         for (int var11 = 0; var11 < boltSegments; var11++) {
            int var13 = var11 * 7;
            float var15 = LIGHTNING[var13];
            float var17 = LIGHTNING[var13 + 1];
            float var19 = LIGHTNING[var13 + 2];
            float var21 = LIGHTNING[var13 + 3] - var15;
            float var23 = LIGHTNING[var13 + 4] - var17;
            float var25 = LIGHTNING[var13 + 5] - var19;
            float var26 = (float)Math.sqrt(var21 * var21 + var23 * var23 + var25 * var25);
            emit(
               (float)(boltX - camX) + var15 + var21 * 0.5F,
               (float)(boltY - camY) + var17 + var23 * 0.5F,
               (float)(boltZ - camZ) + var19 + var25 * 0.5F,
               LIGHTNING[var13 + 6],
               6,
               var26 * 0.53F,
               var11 * 0.03F,
               0.0F,
               var21,
               var23,
               var25,
               0.0F,
               0.88F,
               0.94F,
               1.0F,
               var0 * flash,
               0.37F,
               0.58F,
               1.0F,
               var0 * flash * 0.88F
            );
         }
      }
   }

   private static void spray(u.l var0, float var1, float var2, float var3, float var4, boolean var5) {
      int var6 = var5 ? 5 : 3;

      for (int var7 = 0; var7 < var6; var7++) {
         float var8 = var0.age;
         float var9 = var0.seed * 28.0F + var7 * (float) (Math.PI * 2) / var6;
         float var10 = (var5 ? 0.7F : 0.32F) + var0.seed * 0.35F;
         float var11 = (var5 ? 2.1F : 1.2F) - (var5 ? 4.2F : 7.2F) * var8;
         float var12 = (var5 ? 2.1F : 1.2F) * var8 - (var5 ? 2.1F : 3.6F) * var8 * var8;
         if (!(var12 <= 0.0F)) {
            float var13 = var4 * (1.0F - var8 / (var5 ? 0.95F : 0.35F));
            emit(
               var1 + class_3532.method_15362(var9) * var10 * var8,
               var2 + var12,
               var3 + class_3532.method_15374(var9) * var10 * var8,
               (var5 ? 0.018F : 0.01F) * size,
               var5 ? 5 : 0,
               var5 ? 0.027F : 0.018F,
               var0.seed,
               0.0F,
               class_3532.method_15362(var9) * var10,
               var11,
               class_3532.method_15374(var9) * var10,
               0.0F,
               var5 ? 1.0F : 0.73F,
               var5 ? 0.8F : 0.87F,
               var5 ? 0.36F : 1.0F,
               var13 * 0.7F,
               var5 ? 1.0F : 0.5F,
               var5 ? 0.23F : 0.72F,
               var5 ? 0.035F : 1.0F,
               var13 * (var5 ? 0.6F : 0.02F)
            );
         }
      }
   }

   private static void lightning(class_638 var0, dev.uwuclient.w.y var1, int var2, float var3) {
      boltAge += var3;
      boolean var4 = var1.enabled() && var2 == 0 && var1.storm.enabled() && var1.lightning.floatValue() > 0.0F;
      if (!var4) {
         flash = 0.0F;
         boltAge = 10.0F;
         devStrike = false;
      } else {
         strikeAfter -= var3;
         if (strikeAfter <= 0.0F && fade > 0.7F && air > 0.5F) {
            float var5 = (float)Math.atan2(forwardZ, forwardX) + (devStrike ? 0.16F : (RANDOM.nextFloat() - 0.5F) * 1.6F);
            float var6 = devStrike ? 30.0F : 18.0F + RANDOM.nextFloat() * 25.0F;
            devStrike = false;
            boltX = camX + class_3532.method_15362(var5) * var6;
            boltZ = camZ + class_3532.method_15374(var5) * var6;
            float var7 = TERRAIN.height(var0, boltX, boltZ, time);
            if (Float.isFinite(var7)) {
               boltY = var7;
               makeBolt();
               boltAge = 0.0F;
               flashCount++;
               dev.uwuclient.packages.client.w.o.thunder(
                  Math.sqrt((boltX - camX) * (boltX - camX) + (boltY - camY) * (boltY - camY) + (boltZ - camZ) * (boltZ - camZ))
               );
            }

            strikeAfter = (5.5F + RANDOM.nextFloat() * 9.5F) / (0.65F + intensity * 0.35F);
         }

         flash = (float)(
               Math.exp(-boltAge * 13.0F)
                  + 0.6 * Math.exp(-Math.pow((boltAge - 0.13) / 0.03, 2.0))
                  + 0.28 * Math.exp(-Math.pow((boltAge - 0.255) / 0.035, 2.0))
            )
            * smooth(fade)
            * var1.lightning.floatValue();
         if (boltAge >= 0.6F) {
            flash = 0.0F;
         }
      }
   }

   private static void makeBolt() {
      boltSegments = 0;
      float var0 = Math.max(32.0F, (float)(camY - boltY) + 34.0F + RANDOM.nextFloat() * 16.0F);
      float var1 = 0.0F;
      float var2 = 0.0F;
      float var3 = 0.0F;

      for (int var4 = 0; var4 < 22; var4++) {
         float var5 = var0 * (var4 + 1) / 22.0F;
         float var6 = var1 + (RANDOM.nextFloat() - 0.5F) * 3.0F;
         float var7 = var3 + (RANDOM.nextFloat() - 0.5F) * 3.0F;
         float var8 = 0.073F + (1.0F - var4 / 22.0F) * 0.047F;
         float var9 = (var1 + var6) * 0.5F + (RANDOM.nextFloat() - 0.5F) * 0.42F;
         float var10 = (var2 + var5) * 0.5F;
         float var11 = (var3 + var7) * 0.5F + (RANDOM.nextFloat() - 0.5F) * 0.42F;
         segment(var1, var2, var3, var9, var10, var11, var8);
         segment(var9, var10, var11, var6, var5, var7, var8);
         if (var4 > 4 && var4 < 19 && RANDOM.nextFloat() < 0.34F) {
            float var12 = var6;
            float var13 = var5;
            float var14 = var7;
            float var15 = RANDOM.nextFloat() * (float) (Math.PI * 2);
            int var16 = 3 + RANDOM.nextInt(4);

            for (int var17 = 0; var17 < var16; var17++) {
               float var18 = var12 + class_3532.method_15362(var15) * (1.2F + RANDOM.nextFloat() * 1.3F);
               float var19 = var13 - 1.2F - RANDOM.nextFloat() * 1.5F;
               float var20 = var14 + class_3532.method_15374(var15) * (1.2F + RANDOM.nextFloat() * 1.3F);
               segment(var12, var13, var14, var18, var19, var20, 0.045F * (1.0F - (float)var17 / var16) + 0.014F);
               var12 = var18;
               var13 = var19;
               var14 = var20;
               var15 += (RANDOM.nextFloat() - 0.5F) * 0.7F;
            }
         }

         var1 = var6;
         var2 = var5;
         var3 = var7;
      }
   }

   private static void segment(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (boltSegments != LIGHTNING.length / 7) {
         int var7 = boltSegments++ * 7;
         LIGHTNING[var7] = var0;
         LIGHTNING[var7 + 1] = var1;
         LIGHTNING[var7 + 2] = var2;
         LIGHTNING[var7 + 3] = var3;
         LIGHTNING[var7 + 4] = var4;
         LIGHTNING[var7 + 5] = var5;
         LIGHTNING[var7 + 6] = var6;
      }
   }

   private static void emit(
      float var0,
      float var1,
      float var2,
      float var3,
      int var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15,
      float var16,
      float var17,
      float var18,
      float var19
   ) {
      if (quads != 6200 && (!(var15 < 0.002F) || !(var19 < 0.002F))) {
         if (var4 == 0 || var4 == 1 || var4 == 4 || var4 == 3 && var7 < 0.5F) {
            var12 *= lit;
            var13 *= lit;
            var14 *= lit;
            var16 *= lit;
            var17 *= lit;
            var18 *= lit;
         }

         float var20 = var0 * forwardX + var1 * forwardY + var2 * forwardZ;
         if (!(var20 < -Math.max(var5, var3) - 0.5F)) {
            int var21 = quads * 12;
            GEOMETRY[var21] = var0;
            GEOMETRY[var21 + 1] = var1;
            GEOMETRY[var21 + 2] = var2;
            GEOMETRY[var21 + 3] = var3;
            GEOMETRY[var21 + 4] = var4;
            GEOMETRY[var21 + 5] = var5;
            GEOMETRY[var21 + 6] = var6;
            GEOMETRY[var21 + 7] = var7;
            GEOMETRY[var21 + 8] = var8;
            GEOMETRY[var21 + 9] = var9;
            GEOMETRY[var21 + 10] = var10;
            GEOMETRY[var21 + 11] = var11;
            COLORS[quads * 2] = rgba(var12, var13, var14, var15);
            COLORS[quads * 2 + 1] = rgba(var16, var17, var18, var19);
            ORDER[quads] = (long)Float.floatToRawIntBits(Math.max(0.0F, var20)) << 32 | quads;
            quads++;
         }
      }
   }

   private static int rgba(float var0, float var1, float var2, float var3) {
      return channel(var0) | channel(var1) << 8 | channel(var2) << 16 | channel(var3) << 24;
   }

   private static int channel(float var0) {
      return (int)(Math.min(1.0F, Math.max(0.0F, var0)) * 255.0F + 0.5F);
   }

   private static void pack() {
      int var0 = quads * QUAD;
      if (vertices == null || vertices.capacity() < var0) {
         int var1 = Math.min(6200 * QUAD, Math.max(var0, vertices == null ? 1024 * QUAD : vertices.capacity() * 2));
         vertices = vertices == null ? MemoryUtil.memAlloc(var1) : MemoryUtil.memRealloc(vertices, var1);
      }

      long[] var9 = sortByDepth(quads);
      long var2 = MemoryUtil.memAddress(vertices);

      for (int var4 = 0; var4 < quads; var4++) {
         int var5 = (int)var9[quads - 1 - var4];
         long var6 = var2 + (long)var4 * QUAD;

         for (int var8 = 0; var8 < 12; var8++) {
            MemoryUtil.memPutFloat(var6 + var8 * 4L, GEOMETRY[var5 * 12 + var8]);
         }

         MemoryUtil.memPutInt(var6 + 48L, COLORS[var5 * 2]);
         MemoryUtil.memPutInt(var6 + 52L, COLORS[var5 * 2 + 1]);

         for (int var10 = 1; var10 < 4; var10++) {
            MemoryUtil.memCopy(var6, var6 + (long)VERTEX * var10, VERTEX);
         }
      }

      vertices.clear().limit(var0);
   }

   private static long[] sortByDepth(int var0) {
      long[] var1 = ORDER;
      long[] var2 = SORTED;

      for (byte var3 = 40; var3 < 64; var3 += 8) {
         Arrays.fill(BUCKETS, 0);

         for (int var4 = 0; var4 < var0; var4++) {
            BUCKETS[(int)(var1[var4] >>> var3) & 0xFF]++;
         }

         int var8 = 0;

         for (int var5 = 0; var5 < 256; var5++) {
            int var6 = BUCKETS[var5];
            BUCKETS[var5] = var8;
            var8 += var6;
         }

         for (int var9 = 0; var9 < var0; var9++) {
            long var11 = var1[var9];
            var2[BUCKETS[(int)(var11 >>> var3) & 0xFF]++] = var11;
         }

         long[] var10 = var1;
         var1 = var2;
         var2 = var10;
      }

      return var1;
   }

   private static void draw(class_276 var0, class_276 var1, int var2, GpuTextureView var3) {
      try {
         GpuTextureView var4 = var0.method_71639();
         GpuTextureView var5 = var1.method_71640();
         if (var4 == null || var5 == null) {
            return;
         }

         GpuDevice var6 = RenderSystem.getDevice();
         RenderPipeline var7 = var3 != null ? d.PARTICLES_MASKED : d.PARTICLES;
         if (!var6.precompilePipeline(var7).isValid()) {
            return;
         }

         CommandEncoder var8 = var6.createCommandEncoder();
         int var9 = var2 * QUAD;
         if (uniforms == null || uniforms.isClosed()) {
            uniforms = var6.createBuffer(() -> "uwu client weather uniforms", 136, 48L);
            if (staging == null) {
               staging = MemoryUtil.memAlloc(48);
            }
         }

         if (vertexBuffer == null || vertexBuffer.isClosed() || vertexBuffer.size() < var9) {
            if (vertexBuffer != null) {
               vertexBuffer.close();
            }

            long var10 = 65536L;

            while (var10 < var9) {
               var10 <<= 1;
            }

            vertexBuffer = var6.createBuffer(() -> "uwu client weather vertices", 40, Math.min(6200L * QUAD, var10));
         }

         var8.writeToBuffer(vertexBuffer.slice(0L, var9), vertices);
         var8.writeToBuffer(
            uniforms.slice(),
            Std140Builder.intoBuffer(staging.clear())
               .putVec4(0.05F, class_310.method_1551().field_1773.method_32796(), 0.14F, 0.0F)
               .putVec4(var4.getWidth(0), var4.getHeight(0), time, flash)
               .putVec4(0.0F, 0.0F, 0.0F, 0.0F)
               .get()
         );
         GpuBufferSlice var19 = RenderSystem.getDynamicUniforms()
            .method_71106(afterLevel ? levelView : RenderSystem.getModelViewMatrix(), new Vector4f(1.0F), new Vector3f(), new Matrix4f());
         if (afterLevel) {
            if (projection == null || projection.isClosed()) {
               projection = var6.createBuffer(() -> "uwu client weather projection", 136, 64L);
               if (projectionStaging == null) {
                  projectionStaging = MemoryUtil.memAlloc(64);
               }
            }

            var8.writeToBuffer(projection.slice(), Std140Builder.intoBuffer(projectionStaging.clear()).putMat4f(levelProjection).get());
         }

         class_5590 var11 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
         GpuBuffer var12 = var11.method_68274(var2 * 6);
         RenderPass var13 = var8.createRenderPass(() -> "uwu client custom weather", var4, OptionalInt.empty());

         try {
            var13.setPipeline(var7);
            RenderSystem.bindDefaultUniforms(var13);
            if (afterLevel) {
               var13.setUniform("Projection", projection);
               var13.setUniform("Fog", waitingFog);
            }

            if (var3 != null) {
               var13.bindTexture("HandMaskSampler", var3, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
            }

            var13.setUniform("DynamicTransforms", var19);
            var13.setUniform("UwuClientWeatherParticles", uniforms);
            var13.bindTexture("DepthSampler", var5, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
            var13.setVertexBuffer(0, vertexBuffer);
            var13.setIndexBuffer(var12, var11.method_31924());
            var13.drawIndexed(0, 0, var2 * 6, 1);
         } catch (Throwable var17) {
            if (var13 != null) {
               try {
                  var13.close();
               } catch (Throwable var16) {
                  var17.addSuppressed(var16);
               }
            }

            throw var17;
         }

         if (var13 != null) {
            var13.close();
         }
      } catch (Throwable var18) {
         report(var18);
      }
   }

   private static void report(Throwable var0) {
      if (!var0.toString().equals(lastError)) {
         lastError = var0.toString();
         qo.LOGGER.error("Custom weather rendering failed", var0);
      }
   }

   private static void clearField() {
      count = 0;
      initialized = false;
      flash = 0.0F;
      boltAge = 10.0F;

      for (u.l var3 : IMPACT_POOL) {
         var3.life = 0.0F;
      }
   }

   private static void reset() {
      clearField();
      TERRAIN.clear();
      Arrays.fill(WEIGHTS, 0.0F);

      for (u.r var3 : PARTICLES) {
         var3.topUntil = 0.0F;
      }

      fade = 0.0F;
      air = 1.0F;
      time = 0.0F;
      strikeAfter = 3.5F;
      boltSegments = 0;
      flashCount = 0;
      devStrike = false;
   }

   public static void close() {
      reset();
      lastLevel = null;
      lastNanos = 0L;
      if (vertexBuffer != null) {
         vertexBuffer.close();
         vertexBuffer = null;
      }

      if (uniforms != null) {
         uniforms.close();
         uniforms = null;
      }

      if (vertices != null) {
         MemoryUtil.memFree(vertices);
         vertices = null;
      }

      if (staging != null) {
         MemoryUtil.memFree(staging);
         staging = null;
      }

      if (projection != null) {
         projection.close();
         projection = null;
      }

      if (projectionStaging != null) {
         MemoryUtil.memFree(projectionStaging);
         projectionStaging = null;
      }

      waiting = 0;
      lastError = null;
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

   private static float smooth(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float smoothstep(float var0, float var1, float var2) {
      return smooth(Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F));
   }

   private static float top(u.r var0, class_638 var1) {
      int var2 = class_3532.method_15357(var0.x);
      int var3 = class_3532.method_15357(var0.z);
      if (var2 != var0.cellX || var3 != var0.cellZ || time >= var0.topUntil) {
         var0.cellX = var2;
         var0.cellZ = var3;
         var0.top = TERRAIN.read(var1, var2, var3, time);
         var0.topUntil = time + 0.35F + var0.seed * 0.23F;
      }

      return var0.top;
   }

   static {

      for (int var0 = 0; var0 < 2600; var0++) {
         PARTICLES[var0] = new u.r();
      }

      for (int var1 = 0; var1 < 400; var1++) {
         IMPACT_POOL[var1] = new u.l();
      }
   }

   private static final class l {
      double x;
      double y;
      double z;
      float age;
      float life;
      float seed;
      int kind;

}

   private static final class o {
      private static final int CACHE = 8192;
      private final long[] keys = new long[8192];
      private final float[] heights = new float[8192];
      private final float[] expires = new float[8192];
      private final class_2339 pos = new class_2339();

      void clear() {
         Arrays.fill(this.keys, Long.MIN_VALUE);
         Arrays.fill(this.expires, 0.0F);
      }

      float height(class_638 var1, double var2, double var4, float var6) {
         int var7 = class_3532.method_15357(var2);
         int var8 = class_3532.method_15357(var4);
         long var9 = (long)var7 << 32 ^ var8 & 4294967295L;
         int var11 = (var7 * 73428767 ^ var8 * 912931) & 8191;
         return this.keys[var11] == var9 && var6 < this.expires[var11] ? this.heights[var11] : this.read(var1, var7, var8, var6);
      }

      float read(class_638 var1, int var2, int var3, float var4) {
         long var5 = (long)var2 << 32 ^ var3 & 4294967295L;
         int var7 = (var2 * 73428767 ^ var3 * 912931) & 8191;
         this.pos.method_10103(var2, class_3532.method_15357(u.camY), var3);
         float var8 = var1.method_22340(this.pos) ? var1.method_8624(class_2903.field_13197, var2, var3) : Float.NaN;
         this.keys[var7] = var5;
         this.heights[var7] = var8;
         this.expires[var7] = var4 + 0.35F + var7 % 13 * 0.019F;
         return var8;
      }

      float exact(class_638 var1, double var2, float var4, double var5) {
         int var7 = class_3532.method_15357(var2);
         int var8 = class_3532.method_15357(var5);
         int var9 = class_3532.method_15375(var4) - 1;

         for (int var10 = 0; var10 < 3; var9--) {
            this.pos.method_10103(var7, var9, var8);
            class_2680 var11 = var1.method_8320(this.pos);
            class_3610 var12 = var11.method_26227();
            float var13 = var12.method_15769() ? Float.NEGATIVE_INFINITY : var9 + var12.method_15763(var1, this.pos);
            class_265 var14 = var11.method_26218(var1, this.pos);
            if (!var14.method_1110()) {
               double var15 = var2 - var7;
               double var17 = var5 - var8;

               for (class_238 var20 : var14.method_1090()) {
                  if (var15 >= var20.field_1323 && var15 <= var20.field_1320 && var17 >= var20.field_1321 && var17 <= var20.field_1324) {
                     var13 = Math.max(var13, (float)(var9 + var20.field_1325));
                  }
               }
            }

            if (Float.isFinite(var13)) {
               return var13;
            }

            var10++;
         }

         return var4 - 1.0F;
      }

}

   private static final class r {
      double x;
      double y;
      double z;
      float vx;
      float vy;
      float vz;
      float radius;
      float age;
      float seed;
      int kind;
      boolean alive;
      int cellX = Integer.MIN_VALUE;
      int cellZ;
      float top;
      float topUntil;

}
}
