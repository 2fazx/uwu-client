package dev.uwuclient.packages.client.e3;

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
import dev.uwuclient.e3.l;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.p.x;
import dev.uwuclient.et.s;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_10017;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_12249;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8103;
import net.minecraft.class_4587.class_4665;
import org.joml.Quaternionf;
import org.lwjgl.system.MemoryUtil;

public final class i {
   static final int MAX_TONGUES = 48;
   static final int MAX_EMBERS = 96;
   private static final int HEADER_VECTORS = 14;
   private static final int UBO_SIZE = 6368;
   private static final float FRONT_SPACING = 0.085F;
   private static final float BACK_SPACING = 0.115F;
   private static final float FRONT_HEIGHT = 0.92F;
   private static final float BACK_HEIGHT = 1.2F;
   private static final float SLIM = 0.23F;
   private static final float PIXEL_TILE = 0.34F;
   private static final double TAU = Math.PI * 2;
   private static final float RISE_STIFFNESS = 140.0F;
   private static final float RISE_DAMPING = 13.0F;
   private static final float SINK_STIFFNESS = 30.0F;
   private static final float QUENCH_STIFFNESS = 300.0F;
   private static final float STEAM_SECONDS = 1.9F;
   private static final float FLARE_GAP = 0.3F;
   private static final float EMBER_RATE = 16.0F;
   private static long lastNanos;
   private static class_638 lastLevel;
   private static boolean burning;
   private static boolean quenched;
   private static float presence;
   private static float presenceVelocity;
   private static float flare;
   private static float flash;
   private static float steam = 1.0F;
   private static float calm;
   private static float clock;
   private static float lean;
   private static float lift;
   private static float sinceFlare = 10.0F;
   private static int lastHurtTime;
   private static float lastYaw;
   private static float lastPitch;
   private static boolean looked;
   private static final a EMBERS = new a();
   private static final float[] styles = new float[3];
   private static float height;
   private static float opacity;
   private static float haze;
   private static final float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static boolean settled;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static GpuTexture scene;
   private static GpuTexture blank;
   private static GpuTextureView sceneView;
   private static GpuTextureView blankView;
   private static int sceneWidth;
   private static int sceneHeight;
   private static final float[] sprite = new float[4];
   private static final float[] uv = new float[4];
   private static final float[] tongues = new float[768];
   private static final int[] reach = new int[2];
   private static float tonguesTop;
   private static float tonguesPeak;
   private static String lastError;
   private static String forced;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;

   private i() {
   }

   public static boolean replacesOverlay() {
      return y.LOW_FIRE.enabled() && ready();
   }

   public static float vanillaDrop() {
      l var0 = y.LOW_FIRE;
      if (!var0.enabled()) {
         return 0.0F;
      } else {
         float var1 = ((Integer)class_310.method_1551().field_1690.method_41808().method_41753()).intValue() * (float) (Math.PI / 180.0);
         float var2 = (2.0F * var0.height.floatValue() - 1.0F) * 0.5F * (float)Math.tan(var1 * 0.5F);
         return Math.max(0.0F, 0.2F - var2);
      }
   }

   public static void render(boolean var0) {
      m.update();
      long var1 = System.nanoTime();
      boolean var3 = lastNanos != 0L && var1 - lastNanos < 500000000L;
      float var4 = var3 ? Math.min((float)(var1 - lastNanos) / 1.0E9F, 0.1F) : 0.0F;
      lastNanos = var1;
      l var5 = y.LOW_FIRE;
      class_310 var6 = class_310.method_1551();
      class_746 var7 = var6.field_1724;
      if (!var5.enabled() || var7 == null || var6.field_1687 == null || var6.field_1687 != lastLevel) {
         lastLevel = var6.field_1687;
         reset();
         if (!var5.enabled() || var7 == null) {
            return;
         }
      }

      long var8 = System.nanoTime();

      try {
         update(var5, var6, var7, var4);
         if (var6.field_1690.method_31044().method_31034() && !var0 && !var7.method_7325() && ready() && visible()) {
            draw(var5, var6);
            if (timing) {
               timingCpu = timingCpu + (System.nanoTime() - var8) / 1000000.0;
            }
         }
      } catch (Throwable var11) {
         fail(var11);
      }
   }

   private static void reset() {
      burning = false;
      quenched = false;
      presence = 0.0F;
      presenceVelocity = 0.0F;
      flare = 0.0F;
      flash = 0.0F;
      steam = 1.0F;
      lean = 0.0F;
      lift = 0.0F;
      looked = false;
      settled = false;
      EMBERS.clear();
   }

   private static boolean visible() {
      return presence > 0.002F || steam < 1.0F || EMBERS.count() > 0 || flash > 0.01F;
   }

   private static void update(l var0, class_310 var1, class_746 var2, float var3) {
      boolean var4 = var2.method_6059(class_1294.field_5918);
      String var5 = var0.resistance.get();
      boolean var6 = var2.method_5809() && !var2.method_7325() && (!var4 || !var5.equals("Hide"));
      if (forced != null) {
         var6 = !forced.equals("off") && !forced.equals("water");
      }

      ease(var0, var3);
      float var7 = height * Math.max(presence, 0.0F);
      float var8 = (float)var1.method_22683().method_4489() / Math.max(1, var1.method_22683().method_4506());
      if (var6 && !burning) {
         quenched = false;
         steam = 1.0F;
         if (presence < 0.25F) {
            flash = 1.0F;
            flare = Math.max(flare, 0.45F);
            EMBERS.burst(Math.round(20.0F * var0.embers.floatValue()), var8, height, 1.0F);
         }
      } else if (!var6 && burning) {
         quenched = var2.method_5721() || var2.field_27857 || var2.field_28628 || "water".equals(forced);
         if (quenched) {
            steam = 0.0F;
            EMBERS.quench();
         } else {
            EMBERS.burst(Math.round(6.0F * var0.embers.floatValue()), var8, var7, 0.4F);
         }
      }

      burning = var6;
      sinceFlare += var3;
      int var9 = var2.field_6235;
      if (var9 > lastHurtTime && burning && var0.flare.enabled() && sinceFlare > 0.3F) {
         class_1282 var10 = var2.method_6081();
         if (var10 != null && var10.method_48789(class_8103.field_42246)) {
            flare();
         }
      }

      lastHurtTime = var9;
      stepPresence(var3);
      flare = flare * (float)Math.exp(-var3 * 3.2F);
      flash = flash * (float)Math.exp(-var3 * 2.2F);
      steam = Math.min(1.0F, steam + var3 / 1.9F);
      float var32 = burning && var4 && var5.equals("Calm") ? 1.0F : 0.0F;
      calm = calm + (var32 - calm) * (1.0F - (float)Math.exp(-var3 * 3.0F));
      class_4184 var11 = var1.field_1773.method_19418();
      float var12 = var11.method_19330();
      float var13 = var11.method_19329();
      float var14 = looked ? class_3532.method_15393(var12 - lastYaw) : 0.0F;
      float var15 = looked ? var13 - lastPitch : 0.0F;
      lastYaw = var12;
      lastPitch = var13;
      looked = true;
      class_243 var16 = var2.method_18798().method_1021(20.0);
      float var17 = var12 * (float) (Math.PI / 180.0);
      float var18 = (float)(-var16.field_1352 * Math.cos(var17) - var16.field_1350 * Math.sin(var17));
      float var19 = (float)(-var16.field_1352 * Math.sin(var17) + var16.field_1350 * Math.cos(var17));
      float var20 = var2.method_24828() ? 0.0F : (float)(-var16.field_1351);
      boolean var21 = var0.sway.enabled();
      float var22 = var3 > 0.0F ? var14 / var3 : 0.0F;
      float var23 = var21 ? Math.clamp(-var22 / 420.0F - var18 / 9.0F, -1.0F, 1.0F) : 0.0F;
      float var24 = var21 ? Math.clamp(var20 / 24.0F, -0.25F, 0.6F) - Math.clamp(var19 / 40.0F, 0.0F, 0.15F) : 0.0F;
      lean = lean + (var23 - lean) * (1.0F - (float)Math.exp(-var3 * 5.0F));
      lift = lift + (var24 - lift) * (1.0F - (float)Math.exp(-var3 * 4.0F));
      float var25 = var0.speed.floatValue();
      clock = clock + var3 * var25 * (1.0F - 0.45F * calm) * (1.0F + 0.5F * flare + 0.25F * Math.abs(lift));
      if (clock > 3600.0F) {
         clock -= 3600.0F;
      }

      float var26 = burning ? 16.0F * var0.embers.floatValue() * (1.0F - 0.6F * calm) * (1.0F + 1.5F * flare) : 0.0F;
      float var27 = ((Integer)var1.field_1690.method_41808().method_41753()).intValue();
      float var28 = var21 ? -var14 / var27 * 0.6F : 0.0F;
      float var29 = var21 ? var15 / var27 * 0.6F : 0.0F;
      float var30 = var21 ? -var18 * 0.03F : 0.0F;
      float var31 = var21 ? var20 * 0.025F : 0.0F;
      EMBERS.update(var3 * var25, var26, var8, currentHeight(), var30, var31, var28, var29);
   }

   private static void flare() {
      flare = 1.0F;
      sinceFlare = 0.0F;
      class_310 var0 = class_310.method_1551();
      float var1 = (float)var0.method_22683().method_4489() / Math.max(1, var0.method_22683().method_4506());
      EMBERS.burst(Math.round(9.0F * y.LOW_FIRE.embers.floatValue()), var1, currentHeight(), 0.8F);
   }

   private static void stepPresence(float var0) {
      float var1 = burning ? 1.0F : 0.0F;
      float var2 = burning ? 140.0F : (quenched ? 300.0F : 30.0F);
      float var3 = burning ? 13.0F : 2.0F * (float)Math.sqrt(var2);

      while (var0 > 0.0F) {
         float var4 = Math.min(var0, 0.004166667F);
         presenceVelocity = presenceVelocity + (-var2 * (presence - var1) - var3 * presenceVelocity) * var4;
         presence = presence + presenceVelocity * var4;
         var0 -= var4;
      }

      if (!burning && presence < 0.002F) {
         presence = 0.0F;
         presenceVelocity = 0.0F;
      }
   }

   private static float currentHeight() {
      return height * Math.max(presence, 0.0F) * (1.0F + 0.3F * flare) * (1.0F - 0.45F * calm) * (1.0F + 0.35F * lift);
   }

   private static void ease(l var0, float var1) {
      s var2 = s.resolve(var0.palette.get(), var0.color.argb());
      set(paletteTarget, 0, var2.first);
      set(paletteTarget, 3, var2.second);
      set(paletteTarget, 6, var2.accent);
      float var3 = settled ? 1.0F - (float)Math.exp(-var1 * 6.0) : 1.0F;

      for (int var4 = 0; var4 < palette.length; var4++) {
         palette[var4] = palette[var4] + (paletteTarget[var4] - palette[var4]) * var3;
      }

      String var5 = var0.style.get();
      styles[0] = styles[0] + ((var5.equals("Flames") ? 1.0F : 0.0F) - styles[0]) * var3;
      styles[1] = styles[1] + ((var5.equals("Pixel") ? 1.0F : 0.0F) - styles[1]) * var3;
      styles[2] = styles[2] + ((var5.equals("Glow") ? 1.0F : 0.0F) - styles[2]) * var3;
      height = height + (var0.height.floatValue() - height) * var3;
      opacity = opacity + (var0.opacity.floatValue() - opacity) * var3;
      haze = haze + ((var0.haze.enabled() && !var5.equals("Glow") ? 1.0F : 0.0F) - haze) * var3;
      settled = true;
   }

   private static void draw(l var0, class_310 var1) {
      class_276 var2 = var1.method_1522();
      GpuTextureView var3 = var2.method_71639();
      GpuTexture var4 = var2.method_30277();
      if (var3 != null && var4 != null) {
         int var5 = var2.field_1482;
         int var6 = var2.field_1481;
         float var7 = Math.max(0.75F, var6 / 1080.0F);
         float var8 = (float)var5 / var6;
         float var9 = currentHeight() * (1.0F - 0.4F * styles[2]);
         float var10 = Math.clamp(height / 0.3F, 0.5F, 1.6F);
         tongues(var9, var8, var10);
         float var11 = tonguesPeak * 1.3F + 0.03F;
         float var12 = haze * Math.min(1.0F, presence * 2.0F) * (1.0F - 0.5F * calm);
         float var13 = tonguesTop + 3.0F * (0.028F + 0.04F * styles[2]) * var10 + 0.02F;
         var13 = Math.max(var13, 7.0F * (0.022F + 0.05F * Math.max(height, 0.1F)) * (1.0F + 0.8F * styles[2]) + 0.01F);
         if (var12 > 0.001F) {
            var13 = Math.max(var13, var11 + 0.01F);
         }

         if (steam < 1.0F) {
            float var14 = Math.max(height, 0.12F);
            var13 = Math.max(var13, var14 * (1.1F + 1.9F * steam) + 0.02F);
         }

         if (flash > 0.001F) {
            var13 = Math.max(var13, (Math.max(height, 0.1F) * 1.6F + 0.05F) * 1.35F + 0.02F);
         }

         var13 = Math.min(var13, 1.0F);
         GpuDevice var38 = RenderSystem.getDevice();
         CommandEncoder var15 = var38.createCommandEncoder();
         ensureResources(var38);
         GpuTextureView var16 = blankView;
         float var17 = styles[0];
         float var18 = styles[1];
         int var19 = 0;
         if (var18 > 0.001F) {
            z var20 = z.PALETTE;
            class_1043 var21 = var20.ensure(s.resolve(var0.palette.get(), var0.color.argb())) ? var20.texture() : null;
            if (var21 != null) {
               var16 = var21.method_71659();
               var19 = var20.sprite(1, ticks(var1), sprite);
            } else {
               var17 += var18;
               var18 = 0.0F;
            }
         }

         int var39 = Math.max(2, (int)Math.ceil(var8 / 0.34F) + 1);
         float var40 = var8 / (var39 - 1) * 1.02F;
         GpuTextureView var22 = blankView;
         if (var12 > 0.001F) {
            ensureScene(var38, var5, var6);
            int var23 = Math.min(var6, (int)Math.ceil((var11 + 0.02F) * var6) + 8);
            var15.copyTextureToTexture(var4, scene, 0, 0, 0, 0, 0, var5, var23);
            var22 = sceneView;
         }

         float[] var41 = z.ramp(palette);
         Std140Builder var24 = Std140Builder.intoBuffer(staging.clear())
            .putVec4(var5, var6, var7, clock)
            .putVec4(-1.0F, -1.0F, 1.0F, var13 * 2.0F - 1.0F)
            .putVec4(var9, opacity, lean, tonguesTop)
            .putVec4(var17, var18, styles[2], calm)
            .putVec4(flare, flash, steam, Math.max(presence, 0.0F))
            .putVec4(var12, var11, var10, height)
            .putVec4(sprite[0], sprite[1], sprite[2], sprite[3])
            .putVec4(var19, var40, var39, 0.0F)
            .putVec4(0.085F, 0.115F, reach[0], reach[1])
            .putVec4(var41[0], var41[1], var41[2], 0.0F)
            .putVec4(var41[3], var41[4], var41[5], 0.0F)
            .putVec4(var41[6], var41[7], var41[8], 0.0F)
            .putVec4(var41[9], var41[10], var41[11], 0.0F)
            .putVec4(palette[6], palette[7], palette[8], 0.0F);

         for (byte var25 = 0; var25 < tongues.length; var25 += 4) {
            var24.putVec4(tongues[var25], tongues[var25 + 1], tongues[var25 + 2], tongues[var25 + 3]);
         }

         EMBERS.write(var24, var6, var7);
         var15.writeToBuffer(uniforms.slice(), var24.get());
         GpuQuery var42 = timing ? beginTiming(var15) : null;

         try {
            RenderPass var26 = var15.createRenderPass(() -> "uwu client low fire", var3, OptionalInt.empty());

            try {
               var26.setPipeline(x.FIRE);
               var26.setUniform("UwuClientFire", uniforms);
               var26.bindTexture("PixelSampler", var16, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var26.bindTexture("SceneSampler", var22, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
               var26.draw(0, 6 + EMBERS.count() * 6);
            } catch (Throwable var34) {
               if (var26 != null) {
                  try {
                     var26.close();
                  } catch (Throwable var33) {
                     var34.addSuppressed(var33);
                  }
               }

               throw var34;
            }

            if (var26 != null) {
               var26.close();
            }
         } finally {
            if (var42 != null) {
               var15.timerQueryEnd(var42);
               pendingQuery = var42;
            }
         }
      }
   }

   private static void tongues(float var0, float var1, float var2) {
      double var3 = clock;
      tonguesTop = 0.0F;
      tonguesPeak = 0.0F;
      float var5 = 3.0F * (0.028F + 0.04F * styles[2]) * var2;

      for (int var6 = 0; var6 < 2; var6++) {
         float var7 = var6 == 0 ? 0.085F : 0.115F;
         float var8 = var6 == 0 ? 0.92F : 1.2F;
         float var9 = 0.5F * var7 * var6;
         float var10 = 0.0F;

         for (int var11 = 0; var11 < 48; var11++) {
            int var12 = var11 - 2;
            float var13 = hash(var12, var6, 1);
            float var14 = hash(var12, var6, 2);
            float var15 = hash(var12, var6, 3);
            float var16 = var9 + (var12 + 0.5F) * var7 + (var13 - 0.5F) * var7 * 0.5F;
            float var17 = 0.6F + 0.5F * var15;
            float var18 = 0.78F + 0.22F * noise(var3 * (0.8 + 0.7 * var13) + var13 * 17.0, var12) + 0.05F * noise(var3 * 6.0 + var14 * 9.0, var12 + 1000);
            float var19 = var0 * var8 * profile(var16 / var1) * var17 * var18;
            float var20 = var19 * 0.23F * (0.85F + 0.3F * var14);
            float var21 = (noise(var3 * 0.6 + var13 * 11.0, var12 + 2000) - 0.5F) * 1.2F * var20;
            float var22 = -1.0F;
            if (var6 == 0) {
               double var23 = frac(var3 * (0.7 + 0.6 * var14) + var13 * 3.0);
               if (var23 < 0.55) {
                  var22 = (float)(var23 / 0.55);
               }
            }

            float var26 = (float)(((Math.PI * 2) * var3 * (1.1 + 0.7 * var14) - var13 * 6.0) % (Math.PI * 2));
            float var24 = 0.55F * var20;
            int var25 = (var6 * 48 + var11) * 8;
            tongues[var25] = var16;
            tongues[var25 + 1] = var19;
            tongues[var25 + 2] = var20;
            tongues[var25 + 3] = var21;
            tongues[var25 + 4] = var26;
            tongues[var25 + 5] = var24;
            tongues[var25 + 6] = var22;
            tongues[var25 + 7] = var16 + var21 + (float)Math.sin((Math.PI * 5.0 / 2.0) - var26) * var24 + (var15 - 0.5F) * var20 * 0.8F * Math.max(var22, 0.0F);
            var10 = Math.max(var10, 1.8F * var20);
            tonguesTop = Math.max(tonguesTop, var19 * (var22 >= 0.0F ? 1.45F : 1.0F));
            tonguesPeak = Math.max(tonguesPeak, var19);
         }

         reach[var6] = Math.clamp((long)((int)Math.floor((var10 + 0.012F * var2 + var5) / var7 + 0.75F)), 1, 6);
      }
   }

   private static float profile(float var0) {
      float var1 = Math.abs(var0 - 0.5F) * 2.0F;
      float var2 = Math.clamp((var1 - 0.1F) / 0.85F, 0.0F, 1.0F);
      return 0.55F + 0.45F * var2 * var2 * (3.0F - 2.0F * var2);
   }

   private static long ticks(class_310 var0) {
      return var0.field_1687 == null ? 0L : var0.field_1687.method_75260();
   }

   private static boolean ready() {
      return RenderSystem.getDevice().precompilePipeline(x.FIRE).isValid();
   }

   private static void ensureResources(GpuDevice var0) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client low fire", 136, 6368L);
         staging = MemoryUtil.memAlloc(6368);
         blank = var0.createTexture(() -> "uwu client low fire blank", 5, TextureFormat.RGBA8, 1, 1, 1, 1);
         blankView = var0.createTextureView(blank);
         class_1011 var1 = new class_1011(1, 1, true);

         try {
            var0.createCommandEncoder().writeToTexture(blank, var1);
         } catch (Throwable var5) {
            try {
               var1.close();
            } catch (Throwable var4) {
               var5.addSuppressed(var4);
            }

            throw var5;
         }

         var1.close();
      }
   }

   private static void ensureScene(GpuDevice var0, int var1, int var2) {
      if (scene == null || sceneWidth != var1 || sceneHeight != var2) {
         if (scene != null) {
            sceneView.close();
            scene.close();
         }

         scene = var0.createTexture(() -> "uwu client low fire scene", 5, TextureFormat.RGBA8, var1, var2, 1, 1);
         sceneView = var0.createTextureView(scene);
         sceneWidth = var1;
         sceneHeight = var2;
      }
   }

   public static boolean renderEntityFlame(class_4665 var0, class_4597 var1, class_10017 var2, Quaternionf var3) {
      l var4 = y.LOW_FIRE;
      boolean var5 = var4.enabled() && var4.world.enabled();
      if (!var5 && !m.active()) {
         return false;
      } else {
         try {
            z var6 = var5 ? z.PALETTE : z.VANILLA;
            if (!var6.ensure(s.resolve(var4.palette.get(), var4.color.argb()))) {
               return false;
            } else {
               long var7 = ticks(class_310.method_1551());
               float var9 = var2.field_53329 * 1.4F;
               var0.method_67800(var9, var9, var9);
               float var10 = 0.5F;
               float var11 = var2.field_53330 / var9;
               float var12 = 0.0F;
               var0.method_67798(var3);
               var0.method_67796(0.0F, 0.0F, 0.3F - (int)var11 * 0.02F);
               float var13 = 0.0F;
               int var14 = 0;

               for (class_4588 var15 = var1.method_73477(class_12249.method_75990(var6.id())); var11 > 0.0F; var14++) {
                  var6.frame(var14 % 2, var7, uv);
                  float var16 = uv[0];
                  float var17 = uv[1];
                  float var18 = uv[2];
                  float var19 = uv[3];
                  if (var14 / 2 % 2 == 0) {
                     float var20 = var18;
                     var18 = var16;
                     var16 = var20;
                  }

                  flameVertex(var0, var15, -var10, -var12, var13, var18, var19);
                  flameVertex(var0, var15, var10, -var12, var13, var16, var19);
                  flameVertex(var0, var15, var10, 1.4F - var12, var13, var16, var17);
                  flameVertex(var0, var15, -var10, 1.4F - var12, var13, var18, var17);
                  var11 -= 0.45F;
                  var12 -= 0.45F;
                  var10 *= 0.9F;
                  var13 -= 0.03F;
               }

               return true;
            }
         } catch (Throwable var21) {
            fail(var21);
            return false;
         }
      }
   }

   private static void flameVertex(class_4665 var0, class_4588 var1, float var2, float var3, float var4, float var5, float var6) {
      var1.method_56824(var0, var2, var3, var4)
         .method_39415(-1)
         .method_22913(var5, var6)
         .method_60796(0, 10)
         .method_60803(240)
         .method_60831(var0, 0.0F, 1.0F, 0.0F);
   }

   public static void devForce(String var0) {
      forced = var0.equals("end") ? null : (var0.equals("flare") ? "on" : var0);
      if (var0.equals("flare") && burning) {
         flare();
      }
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingGpu = 0.0;
      timingCpu = 0.0;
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
         timingGpu = timingGpu + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER
               .info(
                  "uwu client low fire: {} ms CPU, {} ms GPU per frame ({} embers, {})",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     EMBERS.count(),
                     y.LOW_FIRE.style.get()
                  }
               );
            timingGpu = 0.0;
            timingCpu = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client low fire failed", var0);
      }
   }

   static float hash(int var0, int var1, int var2) {
      int var3 = var0 * -1640531527 + var1 * -2048144789 + var2 * -1028477387;
      var3 ^= var3 >>> 15;
      var3 *= 739982445;
      var3 ^= var3 >>> 12;
      var3 *= 695872825;
      var3 ^= var3 >>> 15;
      return (var3 >>> 8) / 1.6777216E7F;
   }

   private static float noise(double var0, int var2) {
      double var3 = Math.floor(var0);
      int var5 = (int)var3;
      float var6 = (float)(var0 - var3);
      float var7 = var6 * var6 * (3.0F - 2.0F * var6);
      float var8 = hash(var5, var2, 7);
      float var9 = hash(var5 + 1, var2, 7);
      return var8 + (var9 - var8) * var7;
   }

   static double frac(double var0) {
      return var0 - Math.floor(var0);
   }

   private static void set(float[] var0, int var1, int var2) {
      var0[var1] = (var2 >> 16 & 0xFF) / 255.0F;
      var0[var1 + 1] = (var2 >> 8 & 0xFF) / 255.0F;
      var0[var1 + 2] = (var2 & 0xFF) / 255.0F;
   }

}
