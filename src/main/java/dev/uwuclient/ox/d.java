package dev.uwuclient.ox;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.qo;
import dev.uwuclient.er.t;
import dev.uwuclient.er.p.x;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1436;
import dev.uwuclient.opt.EnumValues;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.Random;
import net.minecraft.class_1011;
import net.minecraft.class_12076;
import net.minecraft.class_12137;
import net.minecraft.class_1294;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2874.class_12326;
import org.joml.Matrix4d;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4d;
import org.lwjgl.system.MemoryUtil;

public final class d {
   private static final int NOISE_SIZE = 256;
   private static final int COLOURS = 17;
   private static final int UBO_SIZE = 128 + (39 + (((y[])EnumValues.values(y.class)).length - 1) * 2) * 16;
   private static final float FADE_SECONDS = 1.6F;
   private static final float TAU = (float) (Math.PI * 2);
   private static final float BREATH_SECONDS = 7.0F;
   private static final Vector3f PLANET = direction(35.0F, 30.0F);
   private static final Vector3f PLANET_RIGHT = new Vector3f(PLANET).cross(0.0F, 1.0F, 0.0F).normalize();
   private static final Vector3f PLANET_UP = new Vector3f(PLANET_RIGHT).cross(PLANET);
   private static final float PLANET_RADIUS = (float)Math.tan(0.15);
   private static final float PLANET_EXTENT = (float)Math.asin(3.5 * Math.sin(0.15)) + 0.01F;
   private static final double PLANET_SPIN = 0.03;
   private static final Vector3f HOLE = direction(215.0F, 40.0F);
   private static final Vector3f HOLE_RIGHT = new Vector3f(HOLE).cross(0.0F, 1.0F, 0.0F).normalize();
   private static final Vector3f HOLE_UP = new Vector3f(HOLE_RIGHT).cross(HOLE);
   private static final float HOLE_SHADOW = 0.036F;
   private static final float HOLE_EINSTEIN = 0.08279999F;
   private static final float HOLE_EXTENT = 0.53999996F;
   private static final double COMET_PERIOD = 210.0;
   private static final double COMET_LIFE = 120.0;
   private static final double SHOWER_PERIOD = 260.0;
   private static final double SHOWER_START = 40.0;
   private static final double SHOWER_LENGTH = 30.0;
   private static final int ZENITH = 0;
   private static final int MID = 1;
   private static final int HORIZON = 2;
   private static final int GLOW = 3;
   private static final int NEBULA_A = 4;
   private static final int NEBULA_B = 5;
   private static final int NEBULA_C = 6;
   private static final int AURORA_A = 7;
   private static final int AURORA_B = 8;
   private static final int PLANET_A = 9;
   private static final int PLANET_B = 10;
   private static final int PLANET_RIM = 11;
   private static final int RING_A = 12;
   private static final int RING_B = 13;
   private static final int STAR = 14;
   private static final int SUN = 15;
   private static final int MOON = 16;
   private static final int CLOUD = 17;
   private static final int LIGHT = 18;
   private static final int VECTORS = 19;
   private static final int NEBULA = 0;
   private static final int STARS = 1;
   private static final int SHOOTING = 2;
   private static final int AURORA = 3;
   private static final int PLANET_VIS = 4;
   private static final int BODIES = 5;
   private static final int LIFE = 6;
   private static final int CLOUDS = 7;
   private static final int DAY = 8;
   private static final int TWILIGHT = 9;
   private static final int HOLE_VIS = 10;
   private static final int COMETS = 11;
   private static final int WORLD = 12;
   private static final int PATTERN = 13;
   private static final int EXPOSURE = 14;
   private static final int AMOUNTS = 15;
   private static final float[] vectorTarget = new float[57];
   private static final float[] vector = new float[57];
   private static final float[] amountTarget = new float[15];
   private static final float[] amount = new float[15];
   private static final y[] STYLE_DEFINITIONS = (y[])((y[])EnumValues.values(y.class));
   private static final float[] styles = new float[STYLE_DEFINITIONS.length - 1];
   private static final o[] TINTS = new o[STYLE_DEFINITIONS.length];
   private static a tinted;
   private static a tintedFrom;
   private static int tintedFor;
   private static boolean overworld;
   private static float sunAngle;
   private static float moonAngle;
   private static float starAngle;
   private static int moonPhase;
   private static float flash;
   private static final Matrix4f projection;
   private static final Matrix4f steadyProjection;
   private static long steadyFrame;
   private static long lastNanos;
   private static double flow;
   private static double morph;
   private static float breath;
   private static float drift;
   private static final Vector3f cometHead;
   private static final Vector3f cometTail;
   private static final Vector3f radiant;
   private static float comet;
   private static float cometLength;
   private static float shower;
   private static float surge;
   private static float fadeLinear;
   private static float fade;
   private static boolean settled;
   private static boolean replaced;
   private static GpuTexture noise;
   private static GpuTextureView noiseView;
   private static GpuTexture space;
   private static GpuTextureView spaceView;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static String lastError;
   private static final float[] planetRect;
   private static final float[] holeRect;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;
   private static int logFrames;
   private static int drawQuality;
   private static int reportedState;
   private static boolean refusalShown;

   private d() {
   }

   public static void extract(class_638 var0, class_12076 var1) {
      if (!B0.m38()) {
         long var2 = System.nanoTime();
         boolean var4 = lastNanos != 0L && var2 - lastNanos < 500000000L;
         float var5 = var4 ? (float)(var2 - lastNanos) / 1.0E9F : 0.0F;
         lastNanos = var2;
         replaced = false;
         overworld = var1.field_64464 == class_12326.field_64386;
         c var6 = dev.uwuclient.eb.y.SKY;
         float var7 = var6.enabled() ? 1.0F : 0.0F;
         fadeLinear = var4 && overworld ? approach(fadeLinear, var7, Math.min(var5, 0.1F) / 1.6F) : var7;
         fade = fadeLinear * fadeLinear * (3.0F - 2.0F * fadeLinear);
         if (!(fade <= 0.0F) && overworld) {
            sunAngle = var1.field_63091;
            moonAngle = var1.field_64465;
            starAngle = var1.field_64466;
            moonPhase = var1.field_63096.method_75261();
            flash = ((M1436)var0).uwuclient$skyFlashTime() > 0 ? 1.0F : flash * (float)Math.exp(-var5 * 7.0);
            var5 = Math.min(var5, 0.1F);
            float var8 = class_310.method_1551().method_1493() ? 0.0F : var6.speed.floatValue();
            flow += var5 * var8;
            morph = morph + var5 * var8 * (0.2F + 0.8F * amount[6]);
            breath = (breath + var5 * var8 * var6.breathing.floatValue() * (float) (Math.PI * 2) / 7.0F) % (float) (Math.PI * 2);
            drift = (drift + var5 * var8 * 0.0025F) % (float) (Math.PI * 2);
            float var9 = (float)Math.cos(sunAngle);
            amountTarget[0] = var6.nebula.floatValue();
            amountTarget[1] = var6.stars.floatValue();
            amountTarget[2] = var6.shootingStars.enabled() ? 1.0F : 0.0F;
            amountTarget[3] = var6.aurora.floatValue();
            amountTarget[4] = var6.planet.is("Off") ? 0.0F : 1.0F;
            amountTarget[12] = var6.planet.is("Giant") ? 0.0F : 1.0F;
            amountTarget[5] = var6.sunAndMoon.enabled() ? 1.0F : 0.0F;
            amountTarget[6] = var6.liveliness.floatValue();
            amountTarget[7] = var6.clouds.enabled() ? 1.0F : 0.0F;
            amountTarget[8] = smoothstep(-0.12F, 0.32F, var9) * var6.daylight.floatValue();
            amountTarget[9] = (float)Math.exp(-(var9 / 0.24F) * (var9 / 0.24F));
            amountTarget[10] = var6.singularity.enabled() ? 1.0F : 0.0F;
            amountTarget[11] = var6.comets.enabled() ? 1.0F : 0.0F;
            amountTarget[13] = var6.intensity.floatValue();
            amountTarget[14] = var6.brightness.floatValue();
            float var10 = settled ? 1.0F - (float)Math.exp(-var5 * 3.5) : 1.0F;

            for (int var11 = 0; var11 < styles.length; var11++) {
               float var12 = var6.style.index() == var11 + 1 ? 1.0F : 0.0F;
               styles[var11] = styles[var11] + (var12 - styles[var11]) * var10;
               if (Math.abs(styles[var11] - var12) < 1.0E-4F) {
                  styles[var11] = var12;
               }
            }

            for (int var14 = 0; var14 < 15; var14++) {
               amount[var14] = amount[var14] + (amountTarget[var14] - amount[var14]) * var10;
            }

            for (int var15 = 0; var15 < TINTS.length; var15++) {
               TINTS[var15].follow(var6, STYLE_DEFINITIONS[var15], var10);
            }

            colourTargets(theme(var6), var6.brightness.floatValue());

            for (int var16 = 0; var16 < vector.length; var16++) {
               vector[var16] = vector[var16] + (vectorTarget[var16] - vector[var16]) * var10;
            }

            updateComet();
            updateShower();
            surge = smoothstep(0.35F, 0.85F, (float)(Math.sin(flow * 0.029) * Math.sin(flow * 0.0173 + 1.3))) * (0.4F + 0.6F * amount[6]);
            settled = true;
         } else {
            settled = false;
         }
      }
   }

   private static a theme(c var0) {
      a var1 = a.byName(var0.palette.get());
      if (var1 != tintedFrom || TINTS[0].generation() != tintedFor) {
         tintedFrom = var1;
         tintedFor = TINTS[0].generation();
         tinted = var1.in(TINTS[0]);
      }

      return tinted;
   }

   private static void colourTargets(a var0, float var1) {
      float var2 = amount[8];
      mix(0, var0.nightZenith, var0.dayZenith, var2);
      mix(1, var0.nightMid, var0.dayMid, var2);
      mix(2, var0.nightHorizon, var0.dayHorizon, var2);
      mix(3, var0.nightGlow, var0.dayGlow, var2);
      float var3 = amount[9] * 0.2F;

      for (int var4 = 0; var4 < 3; var4++) {
         vectorTarget[6 + var4] = vectorTarget[6 + var4] + (vectorTarget[9 + var4] - vectorTarget[6 + var4]) * var3;
      }

      set(4, var0.nebulaA);
      set(5, var0.nebulaB);
      set(6, var0.nebulaC);
      set(7, var0.auroraA);
      set(8, var0.auroraB);
      set(9, var0.planetA);
      set(10, var0.planetB);
      set(11, var0.planetRim);
      set(12, var0.ringA);
      set(13, var0.ringB);
      set(14, var0.star);
      set(15, var0.sun);
      set(16, var0.moon);
      set(17, var0.clouds);
      vectorTarget[54] = var0.lightX;
      vectorTarget[55] = var0.lightY;
      vectorTarget[56] = var0.lightZ;
      float var13 = galaxyWeight();

      for (int var5 = 0; var5 < 3; var5++) {
         vectorTarget[6 + var5] = vectorTarget[6 + var5] * var13;
      }

      for (int var14 = 0; var14 < styles.length; var14++) {
         if (!(styles[var14] <= 0.0F)) {
            y var6 = STYLE_DEFINITIONS[var14 + 1];
            int var7 = TINTS[var14 + 1].carry(var6.nightHorizon);
            int var8 = TINTS[var14 + 1].carry(var6.dayHorizon);

            for (int var9 = 0; var9 < 3; var9++) {
               int var10 = 16 - var9 * 8;
               float var11 = (var7 >> var10 & 0xFF) / 255.0F;
               float var12 = (var8 >> var10 & 0xFF) / 255.0F;
               vectorTarget[6 + var9] = vectorTarget[6 + var9] + (var11 + (var12 - var11) * var2) * styles[var14];
            }
         }
      }

      for (int var15 = 0; var15 < 51; var15++) {
         vectorTarget[var15] = vectorTarget[var15] * var1;
      }
   }

   private static void updateComet() {
      double var0 = Math.floor(flow / 210.0);
      double var2 = flow - var0 * 210.0;
      if (!(amount[11] <= 0.001F) && !(var2 > 120.0)) {
         Random var4 = new Random((long)var0 * 2685821657736338717L + 17L);
         Vector3f var5 = direction(var4.nextFloat() * 360.0F, 25.0F + var4.nextFloat() * 30.0F);
         Vector3f var6 = new Vector3f(var5).cross(0.0F, 1.0F, 0.0F).normalize().mul(var4.nextBoolean() ? 1.0F : -1.0F);
         Vector3f var7 = tangent(var5, new Vector3f(var6).mul(0.9F).add(0.0F, -0.3F, 0.0F));
         float var8 = (float)Math.toRadians(18.0 + var4.nextFloat() * 14.0) * (float)(var2 / 120.0);
         cometHead.set(var5).mul((float)Math.cos(var8)).add(new Vector3f(var7).mul((float)Math.sin(var8)));
         Vector3f var9 = new Vector3f(var5).mul(-((float)Math.sin(var8))).add(new Vector3f(var7).mul((float)Math.cos(var8)));
         Vector3f var10 = tangent(cometHead, new Vector3f((float)Math.sin(sunAngle), -((float)Math.cos(sunAngle)), 0.0F));
         cometTail.set(tangent(cometHead, var10.mul(0.7F).sub(var9.mul(0.3F))));
         cometLength = (float)Math.toRadians(14.0 + var4.nextFloat() * 12.0);
         comet = amount[11] * smoothstep(0.0F, 12.0F, (float)var2) * (1.0F - smoothstep(105.0F, 120.0F, (float)var2));
      } else {
         comet = 0.0F;
      }
   }

   private static void updateShower() {
      double var0 = Math.floor(flow / 260.0);
      float var2 = (float)(flow - var0 * 260.0 - 40.0);
      if (!(var2 < 0.0F) && !(var2 > 30.0)) {
         Random var3 = new Random((long)var0 * -7046029254386353131L + 3L);
         radiant.set(direction(var3.nextFloat() * 360.0F, 35.0F + var3.nextFloat() * 35.0F));
         shower = smoothstep(0.0F, 5.0F, var2) * (1.0F - smoothstep(24.0F, 30.0F, var2));
      } else {
         shower = 0.0F;
      }
   }

   public static void captureProjection(Matrix4f var0) {
      projection.set(var0);
   }

   public static void captureSteadyProjection(Matrix4f var0, Matrix4f var1) {
      steadyProjection.set(var0).mul(var1);
      steadyFrame = t.get().frame();
   }

   private static Matrix4d viewProjection() {
      boolean var0 = dev.uwuclient.eb.y.SKY.steady.enabled() && steadyFrame == t.get().frame() && !warped();
      return new Matrix4d(var0 ? steadyProjection : projection).mul(new Matrix4d(RenderSystem.getModelViewMatrix()));
   }

   private static boolean warped() {
      class_746 var0 = class_310.method_1551().field_1724;
      return var0 != null && (var0.field_44911 > 0.0F || var0.field_44912 > 0.0F || var0.method_6059(class_1294.field_5916));
   }

   private static Matrix4f rays(Matrix4d var0) {
      Matrix4d var1 = var0.invert(new Matrix4d());
      Vector3d var2 = ray(var1, 0.0, 0.0);
      Vector3d var3 = ray(var1, 1.0, 0.0).sub(var2);
      Vector3d var4 = ray(var1, 0.0, 1.0).sub(var2);
      double var5 = 1.0 / var2.length();
      var2.mul(var5);
      var3.mul(var5);
      var4.mul(var5);
      return new Matrix4f(
         (float)var3.x,
         (float)var3.y,
         (float)var3.z,
         0.0F,
         (float)var4.x,
         (float)var4.y,
         (float)var4.z,
         0.0F,
         (float)var2.x,
         (float)var2.y,
         (float)var2.z,
         0.0F,
         0.0F,
         0.0F,
         0.0F,
         1.0F
      );
   }

   private static Vector3d ray(Matrix4d var0, double var1, double var3) {
      Vector4d var5 = var0.transform(new Vector4d(var1, var3, -1.0, 1.0));
      Vector4d var6 = var0.transform(new Vector4d(var1, var3, 1.0, 1.0));
      return new Vector3d(var6.x / var6.w - var5.x / var5.w, var6.y / var6.w - var5.y / var5.w, var6.z / var6.w - var5.z / var5.w);
   }

   private static void rect(Matrix4d var0, Vector3f var1, Vector3f var2, Vector3f var3, float var4, boolean var5, int var6, int var7, float[] var8) {
      var8[0] = var8[1] = var8[2] = var8[3] = 0.0F;
      if (var5) {
         double var9 = Double.MAX_VALUE;
         double var11 = Double.MAX_VALUE;
         double var13 = -Double.MAX_VALUE;
         double var15 = -Double.MAX_VALUE;
         double var17 = Math.cos(var4);
         double var19 = Math.sin(var4);
         Vector4d var21 = new Vector4d();

         for (int var22 = 0; var22 < 24; var22++) {
            double var23 = var22 * Math.PI * 2.0 / 24.0;
            double var25 = Math.cos(var23) * var19;
            double var27 = Math.sin(var23) * var19;
            var21.set(
               var1.x * var17 + var2.x * var25 + var3.x * var27,
               var1.y * var17 + var2.y * var25 + var3.y * var27,
               var1.z * var17 + var2.z * var25 + var3.z * var27,
               0.0
            );
            var0.transform(var21);
            if (var21.w <= 1.0E-6) {
               var8[0] = -1.0F;
               var8[1] = -1.0F;
               var8[2] = 1.0F;
               var8[3] = 1.0F;
               return;
            }

            var9 = Math.min(var9, var21.x / var21.w);
            var13 = Math.max(var13, var21.x / var21.w);
            var11 = Math.min(var11, var21.y / var21.w);
            var15 = Math.max(var15, var21.y / var21.w);
         }

         double var33 = (var13 - var9) * 0.04 + 4.0 / var6;
         double var24 = (var15 - var11) * 0.04 + 4.0 / var7;
         var9 = Math.max(-1.0, var9 - var33);
         var11 = Math.max(-1.0, var11 - var24);
         var13 = Math.min(1.0, var13 + var33);
         var15 = Math.min(1.0, var15 + var24);
         if (var9 < var13 && var11 < var15) {
            var8[0] = (float)var9;
            var8[1] = (float)var11;
            var8[2] = (float)var13;
            var8[3] = (float)var15;
         }
      }
   }

   public static boolean replaceVanilla() {
      if (B0.m38()) {
         return false;
      } else {
         if (overworld && settled && fade >= 1.0F && ready()) {
            replaced = draw(1.0F);
         }

         return replaced;
      }
   }

   public static void drawOverVanilla() {
      if (!B0.m38()) {
         if (overworld && settled && !replaced && fade > 0.0F && fade < 1.0F && ready()) {
            draw(fade);
         }
      }
   }

   public static boolean replaced() {
      return replaced;
   }

   public static float shown() {
      return overworld && settled ? fade : 0.0F;
   }

   public static boolean hideVanillaClouds() {
      return B0.m38() ? false : overworld && settled && replaced && fade >= 0.998F && galaxyWeight() <= 0.002F;
   }

   private static float galaxyWeight() {
      float var0 = 1.0F;

      for (float var4 : styles) {
         var0 -= var4;
      }

      return Math.clamp(var0, 0.0F, 1.0F);
   }

   public static int fogColor(class_638 var0, int var1) {
      return settled && !(fade <= 0.0F) && var0.method_8597().comp_5220() == class_12326.field_64386
         ? blend(var1, vector[6], vector[7], vector[8], fade)
         : var1;
   }

   public static int cloudColor(int var0) {
      float var1 = amount[7] * fade;
      if (settled && overworld && !(var1 <= 0.0F)) {
         int var2 = var0 & 0xFF000000;

         for (int var3 = 0; var3 < 3; var3++) {
            int var4 = 16 - var3 * 8;
            float var5 = (var0 >> var4 & 0xFF) / 255.0F * vector[51 + var3] * 0.8F + vector[6 + var3] * 0.35F;
            var2 |= channel(var0 >> var4, var5, var1) << var4;
         }

         return var2;
      } else {
         return var0;
      }
   }

   private static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      int var1 = dev.uwuclient.eb.y.SKY.quality.index();
      int var2 = -1;

      for (int var3 = var1; var3 >= 0; var3--) {
         if (var0.precompilePipeline(x.sky(var3)).isValid()
            && var0.precompilePipeline(x.skySpace(var3)).isValid()
            && var0.precompilePipeline(x.skyBodies(var3)).isValid()) {
            var2 = var3;
            break;
         }
      }

      drawQuality = Math.max(var2, 0);
      int var4 = var1 * 8 + var2 + 1;
      if (var4 != reportedState) {
         reportedState = var4;
         if (var2 < 0) {
            qo.LOGGER
               .error("uwu client sky: this graphics driver refused the sky's shaders at every quality (see the shader errors above); showing vanilla's sky");
            if (!refusalShown) {
               refusalShown = true;
               dev.uwuclient.o.d.push("Sky", "Your graphics driver can't draw this sky", "orbit", false);
            }
         } else if (var2 != var1) {
            qo.LOGGER
               .warn(
                  "uwu client sky: this graphics driver refused the {} quality shaders; drawing at {} instead",
                  dev.uwuclient.eb.y.SKY.quality.modes().get(var1),
                  dev.uwuclient.eb.y.SKY.quality.modes().get(var2)
               );
         }
      }

      return var2 >= 0;
   }

   private static boolean draw(float var0) {
      try {
         class_276 var1 = class_310.method_1551().method_1522();
         GpuTextureView var32 = var1.method_71639();
         if (var32 == null) {
            return false;
         } else {
            if (noiseView == null) {
               initGpu();
            }

            ensureSpace((var1.field_1482 + 1) / 2, (var1.field_1481 + 1) / 2);
            float var3 = galaxyWeight();
            boolean var4 = var3 > 0.002F && amount[0] + amount[3] > 0.002F;
            int var5 = drawQuality;
            Matrix4d var6 = viewProjection();
            rect(var6, PLANET, PLANET_RIGHT, PLANET_UP, PLANET_EXTENT, var3 * amount[4] > 0.002F, var1.field_1482, var1.field_1481, planetRect);
            rect(var6, HOLE, HOLE_RIGHT, HOLE_UP, 0.53999996F, var3 * amount[10] > 0.002F, var1.field_1482, var1.field_1481, holeRect);
            boolean var7 = planetRect[2] > planetRect[0] || holeRect[2] > holeRect[0];
            CommandEncoder var8 = RenderSystem.getDevice().createCommandEncoder();
            Matrix4f var9 = rays(var6);
            if (logFrames > 0) {
               logFrames--;
               qo.LOGGER
                  .info(
                     "uwu client sky camera: centre {} {} {}, right {} {} {}, planet {} {}",
                     new Object[]{
                        var9.m20(),
                        var9.m21(),
                        var9.m22(),
                        var9.m00(),
                        var9.m01(),
                        var9.m02(),
                        (planetRect[0] + planetRect[2]) * 0.5F * var1.field_1482 * 0.5F,
                        (planetRect[1] + planetRect[3]) * 0.5F * var1.field_1481 * 0.5F
                     }
                  );
            }

            writeUniforms(var8, var9, var0, var1.field_1482, var1.field_1481, var4);
            class_12137 var10 = RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR);
            GpuQuery var11 = timing ? beginTiming(var8) : null;

            try {
               if (var4) {
                  RenderPass var12 = var8.createRenderPass(() -> "uwu client sky (soft layers)", spaceView, OptionalInt.empty());

                  try {
                     var12.setPipeline(x.skySpace(var5));
                     var12.setUniform("UwuClientSky", uniforms);
                     var12.bindTexture("NoiseSampler", noiseView, var10);
                     var12.draw(0, 3);
                  } catch (Throwable var29) {
                     if (var12 != null) {
                        try {
                           var12.close();
                        } catch (Throwable var26) {
                           var29.addSuppressed(var26);
                        }
                     }

                     throw var29;
                  }

                  if (var12 != null) {
                     var12.close();
                  }
               }

               RenderPass var33 = var8.createRenderPass(() -> "uwu client sky", var32, OptionalInt.empty());

               try {
                  var33.setPipeline(x.sky(var5));
                  RenderSystem.bindDefaultUniforms(var33);
                  var33.setUniform("UwuClientSky", uniforms);
                  var33.bindTexture("NoiseSampler", noiseView, var10);
                  var33.bindTexture("SpaceSampler", spaceView, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
                  var33.draw(0, 3);
               } catch (Throwable var28) {
                  if (var33 != null) {
                     try {
                        var33.close();
                     } catch (Throwable var25) {
                        var28.addSuppressed(var25);
                     }
                  }

                  throw var28;
               }

               if (var33 != null) {
                  var33.close();
               }

               if (var7) {
                  var33 = var8.createRenderPass(() -> "uwu client sky (planet, singularity)", var32, OptionalInt.empty());

                  try {
                     var33.setPipeline(x.skyBodies(var5));
                     var33.setUniform("UwuClientSky", uniforms);
                     var33.bindTexture("NoiseSampler", noiseView, var10);
                     var33.draw(0, 12);
                  } catch (Throwable var27) {
                     if (var33 != null) {
                        try {
                           var33.close();
                        } catch (Throwable var24) {
                           var27.addSuppressed(var24);
                        }
                     }

                     throw var27;
                  }

                  if (var33 != null) {
                     var33.close();
                  }
               }
            } finally {
               if (var11 != null) {
                  var8.timerQueryEnd(var11);
                  pendingQuery = var11;
               }
            }

            return true;
         }
      } catch (Throwable var31) {
         String var2 = var31.toString();
         if (!var2.equals(lastError)) {
            lastError = var2;
            qo.LOGGER.error("uwu client sky failed, showing vanilla's", var31);
         }

         return false;
      }
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingMillis = 0.0;
      timingFrames = 0;
   }

   public static void logCamera(int var0) {
      logFrames = var0;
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
                  "uwu client sky: {} ms GPU per frame ({} quality, {}x{})",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames),
                     dev.uwuclient.eb.y.SKY.quality.get(),
                     class_310.method_1551().method_1522().field_1482,
                     class_310.method_1551().method_1522().field_1481
                  }
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void writeUniforms(CommandEncoder var0, Matrix4f var1, float var2, int var3, int var4, boolean var5) {
      Matrix4f var6 = new Matrix4f().rotationY((float) (-Math.PI / 2)).rotateX(starAngle + drift).transpose();
      boolean var7 = class_310.method_1551().field_1773.method_19418().method_19334() != class_5636.field_27888;
      float var8 = vector[54];
      float var9 = vector[55];
      float var10 = vector[56];
      float var11 = (float)Math.sqrt(var8 * var8 + var9 * var9 + var10 * var10);
      if (var11 > 1.0E-4F) {
         var8 /= var11;
         var9 /= var11;
         var10 /= var11;
      }

      Std140Builder var12 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(var1)
         .putMat4f(var6)
         .putVec4(-((float)Math.sin(sunAngle)), (float)Math.cos(sunAngle), 0.0F, amount[5])
         .putVec4(-((float)Math.sin(moonAngle)), (float)Math.cos(moonAngle), 0.0F, moonPhase * (float) (Math.PI * 2) / 8.0F)
         .putVec4(PLANET.x, PLANET.y, PLANET.z, PLANET_RADIUS)
         .putVec4(PLANET_RIGHT.x, PLANET_RIGHT.y, PLANET_RIGHT.z, amount[4] * galaxyWeight())
         .putVec4(PLANET_UP.x, PLANET_UP.y, PLANET_UP.z, (float)(flow * 0.03 % 628.3185482025146))
         .putVec4(var8, var9, var10, amount[12])
         .putVec4(planetRect[0], planetRect[1], planetRect[2], planetRect[3])
         .putVec4(HOLE.x, HOLE.y, HOLE.z, 0.036F)
         .putVec4(HOLE_RIGHT.x, HOLE_RIGHT.y, HOLE_RIGHT.z, amount[10] * galaxyWeight())
         .putVec4(HOLE_UP.x, HOLE_UP.y, HOLE_UP.z, 0.08279999F)
         .putVec4(holeRect[0], holeRect[1], holeRect[2], holeRect[3])
         .putVec4(cometHead.x, cometHead.y, cometHead.z, comet)
         .putVec4(cometTail.x, cometTail.y, cometTail.z, cometLength)
         .putVec4(radiant.x, radiant.y, radiant.z, shower * amount[2])
         .putVec4((float)flow, (float)morph, breath, amount[2])
         .putVec4(amount[0], amount[1], amount[3], amount[6])
         .putVec4(amount[8], amount[9], 0.0F, flash)
         .putVec4(1.0F / var3, 1.0F / var4, var5 ? 1.0F : 0.0F, var2)
         .putVec4(var7 ? 1.0F : 0.0F, surge, 0.0F, 0.0F)
         .putVec4(styles[0], styles[1], styles[2], styles[3])
         .putVec4(styles[4], styles[5], styles[6], 0.0F)
         .putVec4(amount[13], amount[14], 0.0F, 0.0F);

      for (int var13 = 0; var13 < 17; var13++) {
         var12.putVec4(vector[var13 * 3], vector[var13 * 3 + 1], vector[var13 * 3 + 2], 1.0F);
      }

      for (int var14 = 1; var14 < TINTS.length; var14++) {
         TINTS[var14].write(var12);
      }

      var0.writeToBuffer(uniforms.slice(), var12.get());
   }

   private static void initGpu() {
      GpuDevice var0 = RenderSystem.getDevice();
      noise = var0.createTexture(() -> "uwu client sky noise", 5, TextureFormat.RGBA8, 256, 256, 1, 1);
      class_1011 var1 = new class_1011(256, 256, false);

      try {
         for (int var2 = 0; var2 < 256; var2++) {
            for (int var3 = 0; var3 < 256; var3++) {
               int var4 = lattice(var3, var2, 0);
               int var5 = lattice(var3 + 37, var2 + 17, 0);
               int var6 = lattice(var3, var2, 1);
               int var7 = lattice(var3 + 37, var2 + 17, 1);
               var1.method_61941(var3, var2, var7 << 24 | var4 << 16 | var5 << 8 | var6);
            }
         }

         var0.createCommandEncoder().writeToTexture(noise, var1);
      } catch (Throwable var9) {
         try {
            var1.close();
         } catch (Throwable var8) {
            var9.addSuppressed(var8);
         }

         throw var9;
      }

      var1.close();
      noiseView = var0.createTextureView(noise);
      uniforms = var0.createBuffer(() -> "uwu client sky uniforms", 136, UBO_SIZE);
      staging = MemoryUtil.memAlloc(UBO_SIZE);
   }

   private static void ensureSpace(int var0, int var1) {
      if (space == null || space.getWidth(0) != var0 || space.getHeight(0) != var1) {
         if (spaceView != null) {
            spaceView.close();
            space.close();
         }

         GpuDevice var2 = RenderSystem.getDevice();
         space = var2.createTexture(() -> "uwu client sky soft layers", 12, TextureFormat.RGBA8, var0, var1, 1, 1);
         spaceView = var2.createTextureView(space);
      }
   }

   private static int lattice(int var0, int var1, int var2) {
      int var3 = (var1 & 0xFF) * 256 + (var0 & 0xFF) + var2 * 65536 + 24301;
      var3 ^= var3 >>> 16;
      var3 *= 2146121005;
      var3 ^= var3 >>> 15;
      var3 *= -2073254261;
      var3 ^= var3 >>> 16;
      return var3 & 0xFF;
   }

   private static Vector3f direction(float var0, float var1) {
      double var2 = Math.toRadians(var0);
      double var4 = Math.toRadians(var1);
      return new Vector3f((float)(Math.sin(var2) * Math.cos(var4)), (float)Math.sin(var4), (float)(-Math.cos(var2) * Math.cos(var4)));
   }

   private static Vector3f tangent(Vector3f var0, Vector3f var1) {
      Vector3f var2 = new Vector3f(var1).sub(new Vector3f(var0).mul(var0.dot(var1)));
      float var3 = var2.length();
      if (var3 < 1.0E-4F) {
         var2.set(var0).cross(0.0F, 1.0F, 0.0F);
         var3 = var2.length();
      }

      return var2.div(var3);
   }

   private static void set(int var0, int var1) {
      vectorTarget[var0 * 3] = (var1 >> 16 & 0xFF) / 255.0F;
      vectorTarget[var0 * 3 + 1] = (var1 >> 8 & 0xFF) / 255.0F;
      vectorTarget[var0 * 3 + 2] = (var1 & 0xFF) / 255.0F;
   }

   private static void mix(int var0, int var1, int var2, float var3) {
      for (int var4 = 0; var4 < 3; var4++) {
         int var5 = 16 - var4 * 8;
         float var6 = (var1 >> var5 & 0xFF) / 255.0F;
         float var7 = (var2 >> var5 & 0xFF) / 255.0F;
         vectorTarget[var0 * 3 + var4] = var6 + (var7 - var6) * var3;
      }
   }

   private static int blend(int var0, float var1, float var2, float var3, float var4) {
      return var0 & 0xFF000000 | channel(var0 >> 16, var1, var4) << 16 | channel(var0 >> 8, var2, var4) << 8 | channel(var0, var3, var4);
   }

   private static int channel(int var0, float var1, float var2) {
      float var3 = (var0 & 0xFF) / 255.0F;
      return Math.round(Math.clamp(var3 + (var1 - var3) * var2, 0.0F, 1.0F) * 255.0F);
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static {
      for (int var0 = 0; var0 < TINTS.length; var0++) {
         TINTS[var0] = new o();
      }

      projection = new Matrix4f();
      steadyProjection = new Matrix4f();
      steadyFrame = Long.MIN_VALUE;
      cometHead = new Vector3f();
      cometTail = new Vector3f();
      radiant = new Vector3f();
      planetRect = new float[4];
      holeRect = new float[4];
      reportedState = Integer.MIN_VALUE;
   }
}
