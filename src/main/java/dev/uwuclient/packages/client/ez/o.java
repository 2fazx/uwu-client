package dev.uwuclient.packages.client.ez;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ez.k;
import dev.uwuclient.ez.x;
import dev.uwuclient.ox.d;
import dev.uwuclient.packages.client.qs.f;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.minecraft.class_12206;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_2874.class_12326;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class o {
   private static final float SKY_REACH = 420.0F;
   private static final float ROLL_IN = 3.2F;
   private static final float ROLL_OUT = 2.2F;
   static final Matrix4f viewProj = new Matrix4f();
   static final Matrix4f inverse = new Matrix4f();
   static double camX;
   static double camY;
   static double camZ;
   static float near = 0.05F;
   static float far = 512.0F;
   static float partialTick;
   private static boolean framed;
   static boolean shaders;
   static boolean keptTerrain;
   static boolean keptOpaque;
   static final h terrain = new h();
   static final a lights = new a();
   static final Vector3f lightDir = new Vector3f(0.0F, 1.0F, 0.0F);
   static final float[] ambient = new float[3];
   static final float[] light = new float[3];
   static final float[] lantern = new float[3];
   static float glow;
   static float beams;
   static float presence;
   private static float roll;
   static float density = 0.5F;
   static float height = 10.0F;
   static float clear = 6.0F;
   static float drift = 1.0F;
   static float rays = 0.6F;
   static float lanterns = 0.7F;
   static float creatures = 1.0F;
   private static final float[] palette = new float[15];
   private static boolean settled;
   static double windX;
   static double windZ;
   static double rise;
   static double clock;
   private static long lastFrame;
   private static class_638 lastLevel;
   private static boolean frozen;
   static int debug;
   static final float[] tune = new float[]{0.72F, 0.34F, 0.22F, 4.0F, 0.075F, 1.5F, 1.0F, 0.22F, 10.0F};
   private static String lastError;

   private o() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      keptOpaque = false;
      keptTerrain = false;
      if (!f.capturing()) {
         class_310 var3 = class_310.method_1551();
         framed = (presence > 0.0F || y.MIST.enabled()) && !var3.field_1773.method_35765();
         if (framed) {
            viewProj.set(var2).mul(var1);
            inverse.set(viewProj).invert();
            float var4 = var2.m22();
            float var5 = var2.m32();
            near = var5 / (var4 - 1.0F);
            far = var5 / (var4 + 1.0F);
            class_243 var6 = var0.method_71156();
            camX = var6.field_1352;
            camY = var6.field_1351;
            camZ = var6.field_1350;
            partialTick = var0.method_55437();
            shaders = dev.uwuclient.packages.client.oj.o.inUse();
            if (shaders) {
               dev.uwuclient.f.h.want();
            }

            lightUp(var0);
         }
      }
   }

   private static void keepDepth(boolean var0) {
      if (framed && !(presence <= 0.0F) && !(creatures <= 0.001F) && !f.capturing()) {
         try {
            u.keepDepth(var0);
            if (var0) {
               keptOpaque = true;
            } else {
               keptTerrain = true;
            }
         } catch (Throwable var2) {
            fail(var2);
         }
      }
   }

   public static void render() {
      if (!f.capturing()) {
         boolean var0 = framed;
         framed = false;
         class_310 var1 = class_310.method_1551();
         long var2 = System.nanoTime();
         float var4 = lastFrame == 0L ? 0.0F : Math.min((float)(var2 - lastFrame) / 1.0E9F, 0.1F);
         lastFrame = var2;
         class_638 var5 = var1.field_1687;
         if (var0 && var5 != null) {
            if (var5 != lastLevel) {
               lastLevel = var5;
               terrain.forget();
               lights.forget();
            }

            if (!frozen) {
               float var6 = var1.method_1493() ? 0.0F : var4;
               clock += var6;
               ease(var1, var5, var4);
               wind(var6);
            }

            if (!(presence <= 0.001F)) {
               try {
                  terrain.update(var5, camX, camY, camZ, var4);
                  if (lanterns > 0.001F) {
                     lights.update(var5, camX, camY, camZ, var4);
                  }

                  u.draw(var1);
               } catch (Throwable var7) {
                  fail(var7);
               }
            }
         } else {
            lastFrame = 0L;
            if (!y.MIST.enabled() || var5 == null) {
               roll = 0.0F;
               presence = 0.0F;
            }
         }
      }
   }

   private static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client mist failed", var0);
      }
   }

   private static void lightUp(class_4184 var0) {
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var2 != null) {
         float var3 = (Float)var0.method_75756().method_75689(class_12206.field_64340, partialTick) * (float) (Math.PI / 180.0);
         float var4 = (Float)var0.method_75756().method_75689(class_12206.field_64341, partialTick) * (float) (Math.PI / 180.0);
         float var5 = class_3532.method_15362(var3);
         float var6 = class_3532.method_15362(var4);
         float var7 = smoothstep(-0.1F, 0.3F, var5);
         float var8 = smoothstep(-0.04F, 0.1F, var5);
         float var9 = smoothstep(-0.04F, 0.14F, var6) * (1.0F - var7);
         float var10 = 1.0F - smoothstep(0.06F, 0.55F, var5);
         float var11 = var2.method_8430(partialTick);
         float var12 = var2.method_8478(partialTick);
         float var13 = 1.0F - 0.38F * var11 - 0.22F * var12;
         int var14 = (Integer)var0.method_75756().method_75689(class_12206.field_63742, partialTick);
         var14 = d.fogColor(var2, var14);
         float var15 = (var14 >> 16 & 0xFF) / 255.0F;
         float var16 = (var14 >> 8 & 0xFF) / 255.0F;
         float var17 = (var14 & 0xFF) / 255.0F;
         float var18 = Math.max(0.2126F * var15 + 0.7152F * var16 + 0.0722F * var17, 0.02F);
         boolean var19 = var5 > -0.05F;
         if (var19) {
            lightDir.set(-class_3532.method_15374(var3), var5, 0.0F).normalize();
         } else {
            lightDir.set(-class_3532.method_15374(var4), var6, 0.0F).normalize();
         }

         for (int var20 = 0; var20 < 3; var20++) {
            float var21 = palette[var20];
            float var22 = palette[3 + var20];
            float var23 = palette[6 + var20];
            float var24 = palette[9 + var20];
            float var25 = var24 + (var21 - var24) * var7;
            float var26 = (var20 == 0 ? var15 : (var20 == 1 ? var16 : var17)) / var18;
            var25 *= 1.0F + (Math.clamp(var26, 0.6F, 1.5F) - 1.0F) * 0.15F * var7;
            ambient[var20] = var25 * (0.55F + 0.45F * var13) * tune[0] * (shaders ? 0.9F : 1.0F);
            float var27 = (var20 == 0 ? 0.55F : (var20 == 1 ? 0.62F : 0.86F)) * 0.16F;
            light[var20] = var19
               ? (var22 + (var23 - var22) * var10) * var8 * (1.0F - 0.78F * var11) * tune[1] * (shaders ? 0.7F : 1.0F)
               : var27 * var9 * (1.0F - 0.85F * var11);
            lantern[var20] = palette[12 + var20] * tune[8] * (1.0F - 0.65F * var7);
         }
      }
   }

   private static boolean welcome(class_310 var0, class_638 var1) {
      if (var1.method_8597().comp_5220() != class_12326.field_64386) {
         return false;
      } else {
         class_4184 var2 = var0.field_1773.method_19418();
         return var2.method_19334() != class_5636.field_27888
            ? false
            : !(var2.method_19331() instanceof class_1309 var4 && (var4.method_6059(class_1294.field_5919) || var4.method_6059(class_1294.field_38092)));
      }
   }

   private static void ease(class_310 var0, class_638 var1, float var2) {
      x var3 = y.MIST;
      boolean var4 = var3.enabled() && welcome(var0, var1);
      if (var4) {
         roll = Math.min(1.0F, roll + var2 / 3.2F);
      } else {
         roll = Math.max(0.0F, roll - var2 / (var3.enabled() ? 0.35F : 2.2F));
      }

      presence = roll * roll * (3.0F - 2.0F * roll);
      float var5 = settled ? 1.0F - (float)Math.exp(-var2 * 4.0) : 1.0F;
      float var6 = settled ? 1.0F - (float)Math.exp(-var2 * 2.5) : 1.0F;
      settled = true;
      density = density + (var3.density.floatValue() - density) * var5;
      height = height + (var3.height.floatValue() - height) * var5;
      clear = clear + (var3.clear.floatValue() - clear) * var5;
      drift = drift + (var3.drift.floatValue() - drift) * var5;
      rays = rays + (var3.rays.floatValue() - rays) * var5;
      lanterns = lanterns + (var3.lanterns.floatValue() - lanterns) * var5;
      creatures = creatures + ((var3.creatures.enabled() ? 1.0F : 0.0F) - creatures) * var5;
      k var7 = k.byName(var3.palette.get());
      int[] var8 = new int[]{var7.shade, var7.sun, var7.lowSun, var7.night, var7.lantern};

      for (int var9 = 0; var9 < 5; var9++) {
         for (int var10 = 0; var10 < 3; var10++) {
            float var11 = k.channel(var8[var9], var10);
            palette[var9 * 3 + var10] = palette[var9 * 3 + var10] + (var11 - palette[var9 * 3 + var10]) * var6;
         }
      }

      glow = rays * (shaders ? 0.5F : 1.0F);
      beams = rays;
   }

   private static void wind(float var0) {
      float var1 = drift * 0.55F;
      double var2 = clock * 0.011 + 0.8 * Math.sin(clock * 0.017);
      double var4 = 0.75 + 0.25 * Math.sin(clock * 0.041 + 1.7);
      windX = (windX + Math.cos(var2) * var4 * var1 * var0) % 8192.0;
      windZ = (windZ + Math.sin(var2) * var4 * var1 * var0) % 8192.0;
      rise = (rise + 0.03 * drift * var0) % 256.0;
   }

   static float sigma() {
      return tune[4] * density * (0.4F + 0.6F * density);
   }

   static float clearRadius() {
      float var0 = 1.0F - presence;
      return clear + var0 * var0 * 140.0F;
   }

   static float skyReach() {
      return 420.0F;
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "freeze":
            frozen = true;
            break;
         case "unfreeze":
            frozen = false;
            break;
         case "debug":
            debug = var1.length > 1 ? Integer.parseInt(var1[1]) : 0;
            break;
         case "timing":
            u.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         case "kept":
            u.keep = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "tune":
            tune[Integer.parseInt(var1[1])] = Float.parseFloat(var1[2]);
            qo.LOGGER.info("Mist: tune {}", Arrays.toString(tune));
            break;
         default:
            qo.LOGGER
               .info(
                  "Mist: presence {}, density {}, height {}, clear {}, sigma {}, base {}, regional {}, light {} {} {}, dir {}, shaders {}, kept {}",
                  new Object[]{
                     String.format("%.2f", presence),
                     String.format("%.2f", density),
                     String.format("%.1f", height),
                     String.format("%.1f", clear),
                     String.format("%.4f", sigma()),
                     terrain.base(),
                     String.format("%.1f", terrain.regionalGround()),
                     String.format("%.2f", light[0]),
                     String.format("%.2f", light[1]),
                     String.format("%.2f", light[2]),
                     lightDir,
                     shaders,
                     u.keptFrames()
                  }
               );
      }
   }

   static {
      WorldRenderEvents.BEFORE_ENTITIES.register((BeforeEntities)var0 -> keepDepth(false));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> keepDepth(true));
   }
}
