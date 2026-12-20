package dev.uwuclient.oo;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.qo;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ox.d;
import java.util.Arrays;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.minecraft.class_12206;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_2874.class_12326;
import net.minecraft.class_2902.class_2903;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class p {
   private static final float ROLL_IN = 3.0F;
   private static final float ROLL_OUT = 2.2F;
   static final double WRAP = 32768.0;
   static final float FAR_COLOUR = 180.0F;
   static final float RAMP = 20.0F;
   static final Matrix4f viewProj = new Matrix4f();
   static final Matrix4f inverse = new Matrix4f();
   static double camX;
   static double camY;
   static double camZ;
   static float near = 0.05F;
   static float far = 512.0F;
   static float partialTick;
   static GpuBufferSlice fog;
   private static boolean framed;
   static boolean shaders;
   static boolean keptTerrain;
   static boolean keptOpaque;
   static final float[] low = new float[3];
   static final float[] high = new float[3];
   static final float[] pocket = new float[3];
   static final float[] glowColour = new float[3];
   static final Vector3f lightDir = new Vector3f(0.0F, 1.0F, 0.0F);
   static float halo;
   static float skyShown;
   static float presence;
   private static float roll;
   private static float open = 1.0F;
   static float strength = 0.45F;
   static float height = 24.0F;
   static float clear = 8.0F;
   static float drift = 1.0F;
   static float glow = 0.6F;
   static float creatures = 1.0F;
   static float pocketShare = 0.55F;
   private static final float[] palette = new float[18];
   private static boolean settled;
   static float ground = 64.0F;
   private static boolean groundKnown;
   private static int groundCountdown;
   private static float groundTime;
   static double windX;
   static double windZ;
   static double clock;
   private static long lastFrame;
   private static class_638 lastLevel;
   private static boolean frozen;
   static int debug;
   static final float[] tune = new float[]{0.021F, 0.12F, 3.0F, 1.0F, 1.0F, 0.55F};
   private static String lastError;

   private p() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      keptOpaque = false;
      keptTerrain = false;
      if (!B0.m38()) {
         class_310 var4 = class_310.method_1551();
         framed = (presence > 0.0F || dev.uwuclient.eb.y.HAZE.enabled()) && !var4.field_1773.method_35765();
         if (framed) {
            viewProj.set(var2).mul(var1);
            inverse.set(viewProj).invert();
            float var5 = var2.m22();
            float var6 = var2.m32();
            near = var6 / (var5 - 1.0F);
            far = var6 / (var5 + 1.0F);
            class_243 var7 = var0.method_71156();
            camX = var7.field_1352;
            camY = var7.field_1351;
            camZ = var7.field_1350;
            partialTick = var0.method_55437();
            fog = var3;
            shaders = B0.m39();
            if (shaders) {
               h.want();
            }

            lightUp(var0);
         }
      }
   }

   private static void keepDepth(boolean var0) {
      if (framed && !(presence <= 0.0F) && !(creatures <= 0.001F) && !B0.m38()) {
         try {
            t.keepDepth(var0);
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
      if (!B0.m38()) {
         boolean var0 = framed;
         framed = false;
         class_310 var1 = class_310.method_1551();
         long var2 = System.nanoTime();
         float var4 = lastFrame == 0L ? 0.0F : Math.min((float)(var2 - lastFrame) / 1.0E9F, 0.1F);
         lastFrame = var2;
         class_638 var5 = var1.field_1687;
         if (var0 && var5 != null && fog != null) {
            if (var5 != lastLevel) {
               lastLevel = var5;
               groundKnown = false;
            }

            if (!frozen) {
               float var6 = var1.method_1493() ? 0.0F : var4;
               clock += var6;
               ease(var1, var5, var4);
               wind(var6);
            }

            if (!(presence <= 0.001F)) {
               try {
                  t.draw(var1);
               } catch (Throwable var7) {
                  fail(var7);
               }
            }
         } else {
            lastFrame = 0L;
            if (!dev.uwuclient.eb.y.HAZE.enabled() || var5 == null) {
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
         qo.LOGGER.error("uwu client haze failed", var0);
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
         float var7 = smoothstep(-0.12F, 0.28F, var5);
         float var8 = smoothstep(-0.04F, 0.1F, var5);
         float var9 = smoothstep(-0.04F, 0.14F, var6) * (1.0F - var7);
         float var10 = 1.0F - smoothstep(0.06F, 0.55F, var5);
         float var11 = var2.method_8430(partialTick);
         float var12 = var2.method_8478(partialTick);
         float var13 = 1.0F - 0.3F * var11 - 0.2F * var12;
         float var14 = shaders ? 0.9F : 1.0F;
         boolean var15 = var5 > -0.05F;
         if (var15) {
            lightDir.set(-class_3532.method_15374(var3), var5, 0.0F).normalize();
         } else {
            lightDir.set(-class_3532.method_15374(var4), var6, 0.0F).normalize();
         }

         halo = var15 ? 1.0F : 0.0F;
         float var16 = tune[3] * var13 * var14;
         float var17 = tune[4] * (1.0F - 0.25F * var11);

         for (int var18 = 0; var18 < 3; var18++) {
            float var19 = palette[15 + var18] * var17;
            low[var18] = var19 + (palette[var18] * var16 - var19) * var7;
            high[var18] = var19 + (palette[3 + var18] * var16 - var19) * var7;
            pocket[var18] = var19 * 1.15F + (palette[6 + var18] * var16 - var19 * 1.15F) * var7;
            float var20 = palette[9 + var18];
            float var21 = palette[12 + var18];
            float var22 = (var18 == 0 ? 0.55F : (var18 == 1 ? 0.62F : 0.86F)) * 0.14F;
            glowColour[var18] = var15
               ? (var20 + (var21 - var20) * var10) * var8 * (1.0F - 0.8F * var11) * (shaders ? 0.55F : 1.0F)
               : var22 * var9 * (1.0F - 0.85F * var11);
         }

         skyShown = d.shown();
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
      y var3 = dev.uwuclient.eb.y.HAZE;
      boolean var4 = var3.enabled() && welcome(var0, var1);
      if (var4) {
         roll = Math.min(1.0F, roll + var2 / 3.0F);
      } else {
         roll = Math.max(0.0F, roll - var2 / (var3.enabled() ? 0.35F : 2.2F));
      }

      float var5 = var1.method_8314(class_1944.field_9284, class_2338.method_49637(camX, camY, camZ)) / 15.0F;
      float var6 = settled ? 1.0F - (float)Math.exp(-var2 * 4.0) : 1.0F;
      float var7 = settled ? 1.0F - (float)Math.exp(-var2 * 2.5) : 1.0F;
      float var8 = settled ? 1.0F - (float)Math.exp(-var2 * 1.6) : 1.0F;
      open = open + (smoothstep(0.15F, 0.7F, var5) - open) * var8;
      float var9 = roll * roll * (3.0F - 2.0F * roll);
      presence = var9 * open;
      settled = true;
      strength = strength + (var3.strength.floatValue() - strength) * var6;
      height = height + (var3.height.floatValue() - height) * var6;
      clear = clear + (var3.clear.floatValue() - clear) * var6;
      drift = drift + (var3.drift.floatValue() - drift) * var6;
      glow = glow + (var3.glow.floatValue() - glow) * var6;
      creatures = creatures + ((var3.creatures.enabled() ? 1.0F : 0.0F) - creatures) * var6;
      f var10 = f.byName(var3.palette.get(), var3.color.argb());
      int[] var11 = new int[]{var10.low, var10.high, var10.pocket, var10.sun, var10.lowSun, var10.night};

      for (int var12 = 0; var12 < 6; var12++) {
         for (int var13 = 0; var13 < 3; var13++) {
            float var14 = f.channel(var11[var12], var13);
            palette[var12 * 3 + var13] = palette[var12 * 3 + var13] + (var14 - palette[var12 * 3 + var13]) * var7;
         }
      }

      pocketShare = pocketShare + (var10.pocketShare - pocketShare) * var7;
      settle(var1, var2);
   }

   private static void settle(class_638 var0, float var1) {
      groundTime += var1;
      if (--groundCountdown <= 0 || !groundKnown) {
         groundCountdown = 4;
         float var2 = groundTime;
         groundTime = 0.0F;
         int var3 = class_3532.method_15357(camX);
         int var4 = class_3532.method_15357(camZ);
         double var5 = 0.0;
         int var7 = 0;

         for (byte var8 = -48; var8 <= 48; var8 += 12) {
            for (byte var9 = -48; var9 <= 48; var9 += 12) {
               int var10 = var3 + var9;
               int var11 = var4 + var8;
               if (var0.method_8393(var10 >> 4, var11 >> 4)) {
                  var5 += var0.method_8624(class_2903.field_13203, var10, var11);
                  var7++;
               }
            }
         }

         if (var7 == 0) {
            if (!groundKnown) {
               ground = (float)camY - 1.6F;
            }
         } else {
            float var12 = (float)(var5 / var7);
            ground = groundKnown ? ground + (var12 - ground) * (1.0F - (float)Math.exp(-var2 * 0.6F)) : var12;
            groundKnown = true;
         }
      }
   }

   private static void wind(float var0) {
      float var1 = drift * 0.8F;
      double var2 = clock * 0.013 + 0.9 * Math.sin(clock * 0.019);
      double var4 = 0.75 + 0.25 * Math.sin(clock * 0.037 + 1.3);
      windX = (windX + Math.cos(var2) * var4 * var1 * var0) % 32768.0;
      windZ = (windZ + Math.sin(var2) * var4 * var1 * var0) % 32768.0;
   }

   static float sigma() {
      return tune[0] * (float)Math.pow(strength, 1.2);
   }

   static float clearRadius() {
      float var0 = 1.0F - roll * roll * (3.0F - 2.0F * roll);
      return clear + var0 * var0 * 160.0F;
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
            t.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         case "tune":
            tune[Integer.parseInt(var1[1])] = Float.parseFloat(var1[2]);
            qo.LOGGER.info("Haze: tune {}", Arrays.toString(tune));
            break;
         default:
            qo.LOGGER
               .info(
                  "Haze: presence {}, open {}, strength {}, height {}, clear {}, sigma {}, ground {}, camera y {}, sky shown {}, low {} {} {}, shaders {}",
                  new Object[]{
                     String.format("%.2f", presence),
                     String.format("%.2f", open),
                     String.format("%.2f", strength),
                     String.format("%.1f", height),
                     String.format("%.1f", clear),
                     String.format("%.4f", sigma()),
                     String.format("%.1f", ground),
                     String.format("%.1f", camY),
                     String.format("%.2f", skyShown),
                     String.format("%.2f", low[0]),
                     String.format("%.2f", low[1]),
                     String.format("%.2f", low[2]),
                     shaders
                  }
               );
      }
   }

   static {
      WorldRenderEvents.BEFORE_ENTITIES.register((BeforeEntities)var0 -> keepDepth(false));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> keepDepth(true));
   }
}
