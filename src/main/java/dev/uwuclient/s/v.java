package dev.uwuclient.s;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.minecraft.class_1011;
import net.minecraft.class_1044;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_1799;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_8685;
import net.minecraft.class_9334;
import net.minecraft.class_12079.class_10726;
import net.minecraft.class_12079.class_12081;
import org.lwjgl.system.MemoryUtil;

public final class v {
   static final int SCALE = 16;
   private static final int WIDTH = 1024;
   private static final int HEIGHT = 512;
   private static final int LEVELS = 5;
   private static final int GLOW_LEVELS = 4;
   private static final long FRAME_NANOS = 16666666L;
   static final int SWATCH_W = 128;
   static final int SWATCH_H = 205;
   private static final float SHOWN_GRACE = 1.5F;
   private static final double WRAP = 4096.0;
   public static final class_2960 CAPE = qo.id("cape/live");
   public static final class_2960 GLOW = qo.id("cape/glow");
   private static final class_12081 ASSET = new class_10726(qo.id("cape"), CAPE);
   private static final class_12081 ELYTRA = new class_10726(class_2960.method_60656("entity/equipment/wings/elytra"));
   private static final class_2960 ELYTRA_TEXTURE = ELYTRA.comp_3627();
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/cape"))
      .withVertexShader(qo.id("core/cape"))
      .withFragmentShader(qo.id("core/cape"))
      .withUniform("UwuClientCape", class_10789.field_60031)
      .withSampler("MarkSampler")
      .withSampler("ElytraSampler")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final int PASSES = 9;
   private static final int SLICES = 10;
   private static final int BLOCK = 48;
   private static v.q cape;
   private static v.q glow;
   private static GpuTexture swatches;
   private static GpuTexture mark;
   private static GpuTexture elytraMask;
   private static GpuTextureView swatchView;
   private static GpuTextureView markView;
   private static GpuTextureView elytraMaskView;
   private static class_12137 trilinear;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static int stride;
   private static boolean broken;
   private static String lastError;
   private static double clock;
   private static long lastFrame;
   private static long lastShown;
   private static long lastElytra;
   private static long lastDrawn;
   private static long drawnFor = -1L;
   private static long swatchesFor = -1L;
   private static r drawnDesign;
   private static long frameIndex;
   private static r preview;
   private static long previewUntil;
   private static double frozen = -1.0;
   private static float orbit;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;
   private static long draws;
   private static long drawsLogged;
   private static long loggedAt;

   private v() {
   }

   public static class_8685 dress(class_8685 var0) {
      return y.CAPE.enabled() ? wear(var0) : var0;
   }

   public static class_8685 wear(class_8685 var0) {
      if (!ready()) {
         return var0;
      } else {
         lastShown = System.nanoTime();
         class_12081 var1 = null;
         if (!y.CAPE.elytra.enabled()) {
            var1 = var0.comp_1628() != null ? var0.comp_1628() : (var0.comp_1627() != null && var0.comp_1627() != ASSET ? var0.comp_1627() : ELYTRA);
         }

         return new class_8685(var0.comp_1626(), ASSET, var1, var0.comp_1629(), var0.comp_1630());
      }
   }

   public static boolean wears(class_8685 var0) {
      return var0 != null && var0.comp_1627() == ASSET;
   }

   public static void chest(class_1799 var0) {
      if (!var0.method_7960() && var0.method_57826(class_9334.field_54197) && y.CAPE.elytra.enabled()) {
         lastElytra = System.nanoTime();
      }
   }

   public static void frame() {
      frameIndex++;
      long var0 = System.nanoTime();
      float var2 = lastFrame == 0L ? 0.0F : Math.min((float)(var0 - lastFrame) / 1.0E9F, 0.1F);
      lastFrame = var0;
      m var3 = y.CAPE;
      boolean var4 = var0 < previewUntil;
      if (!broken && (var3.enabled() || var4)) {
         clock = (clock + var2 * var3.speed.floatValue()) % 4096.0;
         boolean var5 = (float)(var0 - lastShown) / 1.0E9F < 1.5F || var4;
         if (var5 && cape != null && var0 - lastDrawn >= 15666666L) {
            draw();
         }
      }
   }

   public static void preview(r var0) {
      preview = var0;
      previewUntil = System.nanoTime() + 250000000L;
      lastShown = System.nanoTime();
      if (ready() && (drawnFor != frameIndex || showing() != drawnDesign)) {
         drawnFor = -1L;
         draw();
      }
   }

   public static r showing() {
      return preview != null && System.nanoTime() < previewUntil ? preview : y.CAPE.selected();
   }

   public static GpuTextureView swatches() {
      if (!ready()) {
         return null;
      } else {
         if (swatchesFor != frameIndex) {
            swatchesFor = frameIndex;

            try {
               drawSwatches();
            } catch (RuntimeException var1) {
               fail(var1);
               return null;
            }
         }

         return swatchView;
      }
   }

   public static class_12137 swatchSampler() {
      return RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
   }

   public static class_12137 sampler() {
      return trilinear != null ? trilinear : RenderSystem.getSamplerCache().method_76520(FilterMode.LINEAR, true);
   }

   public static void release() {
      class_310 var0 = class_310.method_1551();
      if (cape != null || glow != null) {
         var0.method_1531().method_4615(CAPE);
         var0.method_1531().method_4615(GLOW);
         cape = null;
         glow = null;
      }

      if (swatchView != null) {
         swatchView.close();
         swatches.close();
         swatchView = null;
         swatches = null;
      }

      if (elytraMaskView != null) {
         elytraMaskView.close();
         elytraMask.close();
         elytraMaskView = null;
         elytraMask = null;
      }

      drawnFor = -1L;
   }

   private static boolean ready() {
      if (broken) {
         return false;
      } else if (cape != null) {
         return true;
      } else {
         try {
            GpuDevice var0 = RenderSystem.getDevice();
            if (!var0.precompilePipeline(PIPELINE).isValid()) {
               broken = true;
               qo.LOGGER.error("uwu client cape: the cape shader did not compile; capes stay as they are");
               return false;
            } else {
               if (trilinear == null) {
                  int var1 = Math.max(1, Math.min(16, var0.getMaxSupportedAnisotropy()));
                  trilinear = var0.createSampler(
                     AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, var1, OptionalDouble.empty()
                  );
               }

               if (mark == null) {
                  try (InputStream var10 = B0.m83("assets/uwuclient/textures/cape/mark_sdf.png")) {
                     class_1011 var2 = class_1011.method_4309(var10);

                     try {
                        mark = var0.createTexture(() -> "uwu client cape mark", 5, TextureFormat.RGBA8, var2.method_4307(), var2.method_4323(), 1, 1);
                        var0.createCommandEncoder().writeToTexture(mark, var2);
                        markView = var0.createTextureView(mark);
                     } catch (Throwable var7) {
                        if (var2 != null) {
                           try {
                              var2.close();
                           } catch (Throwable var6) {
                              var7.addSuppressed(var6);
                           }
                        }

                        throw var7;
                     }

                     if (var2 != null) {
                        var2.close();
                     }
                  }
               }

               if (elytraMask == null) {
                  loadElytraMask(var0);
               }

               if (uniforms == null) {
                  stride = Math.max(48, align(48, var0.getUniformOffsetAlignment()));
                  uniforms = var0.createBuffer(() -> "uwu client cape", 136, stride * 10);
                  staging = MemoryUtil.memAlloc(stride * 10);
               }

               class_310 var11 = class_310.method_1551();
               cape = new v.q("uwu client cape", 1, 5, trilinear);
               glow = new v.q("uwu client cape glow", 2, 4, trilinear);
               var11.method_1531().method_4616(CAPE, cape);
               var11.method_1531().method_4616(GLOW, glow);
               draw();
               return true;
            }
         } catch (Exception var9) {
            fail(var9);
            broken = true;
            return false;
         }
      }
   }

   private static void loadElytraMask(GpuDevice var0) {
      class_1011 var1 = null;

      try {
         Optional var2 = class_310.method_1551().method_1478().method_14486(ELYTRA_TEXTURE);
         if (var2.isPresent()) {
            try (InputStream var3 = ((class_3298)var2.get()).method_14482()) {
               var1 = class_1011.method_4309(var3);
            }
         }
      } catch (Exception var10) {
         qo.LOGGER.warn("uwu client cape: could not read the elytra texture, the wings stay rectangular", var10);
      }

      if (var1 != null && var1.method_4307() * 32 == var1.method_4323() * 64) {
         if (var1.method_4307() != 64) {
            class_1011 var11 = new class_1011(64, 32, true);
            int var13 = var1.method_4307() / 64;

            for (int var4 = 0; var4 < 32; var4++) {
               for (int var5 = 0; var5 < 64; var5++) {
                  var11.method_61941(var5, var4, var1.method_61940(var5 * var13 + var13 / 2, var4 * var13 + var13 / 2));
               }
            }

            var1.close();
            var1 = var11;
         }
      } else {
         if (var1 != null) {
            var1.close();
         }

         var1 = new class_1011(64, 32, true);
         var1.method_4326(22, 0, 24, 22, -1);
      }

      class_1011 var12 = var1;

      try {
         elytraMask = var0.createTexture(() -> "uwu client cape elytra", 5, TextureFormat.RGBA8, 64, 32, 1, 1);
         var0.createCommandEncoder().writeToTexture(elytraMask, var12);
         elytraMaskView = var0.createTextureView(elytraMask);
      } catch (Throwable var8) {
         if (var1 != null) {
            try {
               var12.close();
            } catch (Throwable var6) {
               var8.addSuppressed(var6);
            }
         }

         throw var8;
      }

      if (var1 != null) {
         var1.close();
      }
   }

   private static void draw() {
      if (cape != null && glow != null && drawnFor != frameIndex) {
         drawnFor = frameIndex;
         lastDrawn = System.nanoTime();
         draws++;

         try {
            m var0 = y.CAPE;
            r var1 = showing();
            drawnDesign = var1;
            float var2 = (float)(frozen >= 0.0 ? frozen : clock);
            boolean var3 = var0.elytra.enabled() && (float)(System.nanoTime() - lastElytra) / 1.0E9F < 1.5F;
            float var4 = var0.glow.floatValue();
            Std140Builder var5 = Std140Builder.intoBuffer(staging.clear());

            for (int var6 = 0; var6 < 9; var6++) {
               boolean var7 = var6 >= 5;
               v.q var8 = var7 ? glow : cape;
               int var9 = var7 ? var6 - 5 : var6;
               staging.position(var6 * stride);
               var5.putVec4(var2, var1.ordinal(), var7 ? 1.0F : 0.0F, var8.texel(var9))
                  .putVec4(0.0F, 0.0F, var3 ? 0.0F : 1.0F, 0.0F)
                  .putVec4(var4, 0.0F, 0.0F, 0.0F);
            }

            staging.position(0).limit(9 * stride);
            CommandEncoder var24 = RenderSystem.getDevice().createCommandEncoder();
            var24.writeToBuffer(uniforms.slice(0L, 9 * stride), staging);
            staging.limit(staging.capacity());
            GpuQuery var25 = timing ? beginTiming(var24) : null;

            try {
               for (int var26 = 0; var26 < 9; var26++) {
                  boolean var27 = var26 >= 5;
                  v.q var10 = var27 ? glow : cape;
                  int var11 = var27 ? var26 - 5 : var26;
                  RenderPass var12 = var24.createRenderPass(() -> "uwu client cape", var10.levels[var11], OptionalInt.of(0));

                  try {
                     var12.setPipeline(PIPELINE);
                     var12.setUniform("UwuClientCape", uniforms.slice(var26 * stride, 48L));
                     bind(var12);
                     var12.draw(0, 6);
                  } catch (Throwable var21) {
                     if (var12 != null) {
                        try {
                           var12.close();
                        } catch (Throwable var20) {
                           var21.addSuppressed(var20);
                        }
                     }

                     throw var21;
                  }

                  if (var12 != null) {
                     var12.close();
                  }
               }
            } finally {
               if (var25 != null) {
                  var24.timerQueryEnd(var25);
                  pendingQuery = var25;
               }
            }

            lastError = null;
         } catch (RuntimeException var23) {
            fail(var23);
         }
      }
   }

   private static void drawSwatches() {
      GpuDevice var0 = RenderSystem.getDevice();
      int var1 = ((r[])EnumValues.values(r.class)).length;
      if (swatches == null) {
         swatches = var0.createTexture(() -> "uwu client cape swatches", 12, TextureFormat.RGBA8, 128 * var1, 205, 1, 1);
         swatchView = var0.createTextureView(swatches);
      }

      float var2 = (float)(frozen >= 0.0 ? frozen : clock);
      byte var3 = 9;
      Std140Builder var4 = Std140Builder.intoBuffer(staging.clear());
      staging.position(var3 * stride);
      var4.putVec4(var2, 0.0F, 0.0F, 0.078125F).putVec4(var1, var1, 1.0F, 0.0F).putVec4(y.CAPE.glow.floatValue(), 0.0F, 0.0F, 0.0F);
      staging.position(var3 * stride).limit(var3 * stride + 48);
      CommandEncoder var5 = var0.createCommandEncoder();
      var5.writeToBuffer(uniforms.slice(var3 * stride, 48L), staging);
      staging.clear();
      RenderPass var6 = var5.createRenderPass(() -> "uwu client cape swatches", swatchView, OptionalInt.of(0));

      try {
         var6.setPipeline(PIPELINE);
         var6.setUniform("UwuClientCape", uniforms.slice(var3 * stride, 48L));
         bind(var6);
         var6.draw(0, var1 * 6);
      } catch (Throwable var10) {
         if (var6 != null) {
            try {
               var6.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }
         }

         throw var10;
      }

      if (var6 != null) {
         var6.close();
      }
   }

   private static void bind(RenderPass var0) {
      var0.bindTexture("MarkSampler", markView, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
      var0.bindTexture("ElytraSampler", elytraMaskView, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
   }

   private static int align(int var0, int var1) {
      return var1 <= 1 ? var0 : (var0 + var1 - 1) / var1 * var1;
   }

   private static void fail(Exception var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client cape could not draw", var0);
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
         timingMillis = timingMillis + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 120) {
            qo.LOGGER.info("uwu client cape: {} ms GPU per frame ({})", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), showing().label);
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "design":
            y.CAPE.design.set(r.byLabel(var1.length > 1 ? var1[1].replace('_', ' ') : "uwu client").label);
            break;
         case "freeze":
            frozen = var1.length > 1 ? Double.parseDouble(var1[1]) : clock;
            break;
         case "unfreeze":
            frozen = -1.0;
            break;
         case "orbit":
            orbit = var1.length > 1 ? Float.parseFloat(var1[1]) : 0.0F;
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingMillis = 0.0;
            timingFrames = 0;
            break;
         default:
            long var4 = System.nanoTime();
            float var6 = loggedAt == 0L ? 0.0F : (float)(draws - drawsLogged) / ((float)(var4 - loggedAt) / 1.0E9F);
            drawsLogged = draws;
            loggedAt = var4;
            qo.LOGGER
               .info(
                  "uwu client cape: {} ({}), clock {}s, shown {}s ago, elytra {}s ago, {} draws/s, timing {} (pending {}), broken {}",
                  new Object[]{
                     showing().label,
                     y.CAPE.enabled() ? "on" : "off",
                     String.format(Locale.ROOT, "%.1f", clock),
                     String.format(Locale.ROOT, "%.1f", (var4 - lastShown) / 1.0E9),
                     String.format(Locale.ROOT, "%.1f", (var4 - lastElytra) / 1.0E9),
                     String.format(Locale.ROOT, "%.1f", var6),
                     timing,
                     pendingQuery != null,
                     broken
                  }
               );
      }
   }

   public static float devOrbit() {
      return orbit;
   }

   private static final class q extends class_1044 {
      final GpuTextureView[] levels;
      private final int coarse;

      q(String var1, int var2, int var3, class_12137 var4) {
         this.coarse = var2;
         this.levels = new GpuTextureView[var3];
         GpuDevice var5 = RenderSystem.getDevice();
         this.field_56974 = var5.createTexture(() -> var1, 13, TextureFormat.RGBA8, 1024 / var2, 512 / var2, 1, var3);
         this.field_60597 = var5.createTextureView(this.field_56974);
         this.field_63613 = var4;

         for (int var6 = 0; var6 < var3; var6++) {
            this.levels[var6] = var5.createTextureView(this.field_56974, var6, 1);
         }
      }

      float texel(int var1) {
         return (this.coarse << var1) / 16.0F;
      }

      public void close() {
         for (GpuTextureView var4 : this.levels) {
            if (var4 != null) {
               var4.close();
            }
         }

         super.close();
      }
   }
}
