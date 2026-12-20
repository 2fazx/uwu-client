package dev.uwuclient.packages.client.qr;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.et.s;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class k {
   private static final int MAX_MARKERS = 4;
   private static final int SEGMENTS = 72;
   private static final int UBO_SIZE = 384;
   private static final float LOCK = 0.34F;
   private static final float FADE = 0.3F;
   private static final float SWEEP = 2.6F;
   private static final float TAIL = 0.62F;
   private static final float HALF_WIDTH = 0.012F;
   private static final float REACH = 0.14F;
   private static final float TAIL_LIGHT = 0.42F;
   private static final float WAITING = 0.42F;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(k.class, "qQUKDLM32r2ZJhGJuz4WpHYgLHxb0EW1kiiZVpPiuTzgqh6vkt8PJQDKuIrOuWep")))
      .withVertexShader(qo.id(NativeModuleVault.literal(k.class, "X0u5EUnNoa80ubW+lPoXpOYNI4oWGbRfUfbSx2I9Vq24AQQlsqymz1S5K3Q=")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(k.class, "RLpaA0/2j7mskqJF16f/5WVerwNBDnY4Cg4UYyAFJr1/3aJpk6lBMvqUb8A=")))
      .withUniform(NativeModuleVault.literal(k.class, "J4khbRsY5dG/FNWXQTCdD4Nq88huCuMg1eHSbzU2tA=="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(k.class, "6A1LuStV1thrZk3rVx4xUV9Mj+eN81hbh87C60tA56qMwkzE3jYEoCqkFPE="), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(k.class, "cS2xA7hE9WfreiAJpow3CiwDHmpJdJi4rt1dnleChwzaq/I2k7qu1w=="))
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final List<k.p> markers = new ArrayList<>();
   private static final long EPOCH = System.nanoTime();
   private static class_638 lastLevel;
   private static boolean framed;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float partialTick;
   private static GpuBufferSlice fog;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static String lastError;
   private static long lastDraw;
   private static float frozen = -1.0F;

   private k() {
   }

   static void acquire(class_1309 var0) {
      long var1 = System.nanoTime();

      for (k.p var4 : markers) {
         if (var4.entity == var0 && var4.gone >= 0L) {
            var4.gone = -1L;
            return;
         }
      }

      if (markers.size() >= 4) {
         markers.removeFirst();
      }

      markers.add(new k.p(var0, var1));
   }

   static void release(class_1309 var0) {
      long var1 = System.nanoTime();

      for (k.p var4 : markers) {
         if (var4.entity == var0 && var4.gone < 0L) {
            var4.gone = var1;
         }
      }
   }

   static void onHit() {
      long var0 = System.nanoTime();

      for (k.p var3 : markers) {
         if (var3.gone < 0L) {
            var3.hit = var0;
         }
      }
   }

   public static void clear() {
      markers.clear();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = !markers.isEmpty();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         partialTick = var0.method_55437();
         fog = var3;
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var2 != lastLevel) {
         lastLevel = var2;
         markers.clear();
      }

      long var3 = System.nanoTime();
      markers.removeIf(var2x -> var2x.gone >= 0L && (float)(var3 - var2x.gone) / 1.0E9F >= 0.3F);
      if (var0
         && var2 != null
         && !markers.isEmpty()
         && !var1.field_1690.field_1842
         && dev.uwuclient.eb.y.SILENT_AURA.marker.enabled()
         && !dev.uwuclient.eb.y.TARGET_ESP.enabled()
         && RenderSystem.getDevice().precompilePipeline(PIPELINE).isValid()) {
         try {
            draw(var1, var3);
         } catch (Throwable var7) {
            String var6 = var7.toString();
            if (!var6.equals(lastError)) {
               lastError = var6;
               qo.LOGGER.error("uwu client aura marker failed", var7);
            }
         }
      }
   }

   private static void draw(class_310 var0, long var1) {
      class_276 var3 = var0.method_1522();
      GpuTextureView var4 = var3.method_71639();
      GpuTextureView var5 = var3.method_71640();
      if (var4 != null && var5 != null && fog != null) {
         s var6 = s.resolve("Accent", 0);
         float var7 = (float)(var1 - EPOCH) / 1.0E9F;
         float var8 = var7 / 2.6F * (float) (Math.PI * 2);
         boolean var9 = e.waiting();
         float var10 = lastDraw == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastDraw) / 1.0E9F);
         lastDraw = var1;
         float var11 = 1.0F - (float)Math.exp(-var10 / 0.1F);
         if (uniforms == null) {
            uniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client aura marker", 136, 384L);
            staging = MemoryUtil.memAlloc(384);
         }

         Std140Builder var12 = Std140Builder.intoBuffer(staging.clear())
            .putMat4f(viewProj)
            .putMat4f(inverse)
            .putVec4(var3.field_1482, var3.field_1481, markers.size(), 0.0F)
            .putVec4(channel(var6.first, 16), channel(var6.first, 8), channel(var6.first, 0), 0.0F)
            .putVec4(channel(var6.second, 16), channel(var6.second, 8), channel(var6.second, 0), 0.0F)
            .putVec4(channel(var6.accent, 16), channel(var6.accent, 8), channel(var6.accent, 0), 0.0F);

         for (int var13 = 0; var13 < 4; var13++) {
            if (var13 >= markers.size()) {
               var12.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
            } else {
               k.p var14 = markers.get(var13);
               var14.follow(partialTick);
               float var15 = (float)(var1 - var14.born) / 1.0E9F;
               float var16 = easeOut(Math.min(1.0F, var15 / 0.34F));
               float var17 = var14.gone < 0L ? 0.0F : Math.min(1.0F, (float)(var1 - var14.gone) / 1.0E9F / 0.3F);
               float var18 = smoothstep(0.0F, 0.6F, var15 / 0.34F) * (1.0F - smoothstep(0.0F, 1.0F, var17));
               float var19 = var14.gone < 0L && var9 ? 0.42F : 1.0F;
               var14.dim = var14.dim + (var19 - var14.dim) * var11;
               float var20 = var14.hit < 0L ? 0.0F : (float)Math.exp((float)(-(var1 - var14.hit)) / 1.0E9F / 0.11F);
               float var21 = var14.radius * (1.0F + 0.7F * (1.0F - var16) + 0.18F * var17 + 0.05F * var20);
               float var22 = frozen >= 0.0F ? frozen * (float) (Math.PI * 2) : var8 + var14.phase;
               float var23 = var14.height * (0.5F - 0.42F * class_3532.method_15362(var22));
               float var24 = var14.height * (0.5F - 0.42F * class_3532.method_15362(var22 - 0.62F));
               float var25 = var7 * 0.05F + var14.phase;
               var12.putVec4((float)(var14.x - camX), (float)(var14.y - camY), (float)(var14.z - camZ), var21)
                  .putVec4(var23, var24, 0.012F, 0.14F)
                  .putVec4(var18 * var14.dim, var20, var25, 0.42F);
            }
         }

         CommandEncoder var28 = RenderSystem.getDevice().createCommandEncoder();
         var28.writeToBuffer(uniforms.slice(), var12.get());
         RenderPass var29 = var28.createRenderPass(() -> "uwu client aura marker", var4, OptionalInt.empty());

         try {
            var29.setPipeline(PIPELINE);
            RenderSystem.bindDefaultUniforms(var29);
            var29.setUniform("Fog", fog);
            var29.setUniform("UwuClientAuraMarker", uniforms);
            var29.bindTexture("DepthSampler", var5, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
            var29.draw(0, markers.size() * 72 * 6);
         } catch (Throwable var27) {
            if (var29 != null) {
               try {
                  var29.close();
               } catch (Throwable var26) {
                  var27.addSuppressed(var26);
               }
            }

            throw var27;
         }

         if (var29 != null) {
            var29.close();
         }
      }
   }

   private static float easeOut(float var0) {
      float var1 = 1.0F - var0;
      return 1.0F - var1 * var1 * var1;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "freeze":
            frozen = var1.length > 1 ? Math.clamp(Float.parseFloat(var1[1]), 0.0F, 1.0F) : 0.25F;
            break;
         case "unfreeze":
            frozen = -1.0F;
            break;
         case "clear":
            clear();
            break;
         default:
            qo.LOGGER.info("Aura marker: {} rings, frozen at {}", markers.size(), frozen);
      }
   }

private static final class p {
      final class_1309 entity;
      final long born;
      final float phase;
      long gone = -1L;
      long hit = -1L;
      float dim = 1.0F;
      double x;
      double y;
      double z;
      float radius;
      float height;

      p(class_1309 var1, long var2) {
         this.entity = var1;
         this.born = var2;
         this.phase = 0.47123894F - (float)(var2 - k.EPOCH) / 1.0E9F / 2.6F * (float) (Math.PI * 2);
         this.follow(1.0F);
      }

      void follow(float var1) {
         if (!this.entity.method_31481()) {
            this.x = class_3532.method_16436(var1, this.entity.field_6038, this.entity.method_23317());
            this.y = class_3532.method_16436(var1, this.entity.field_5971, this.entity.method_23318());
            this.z = class_3532.method_16436(var1, this.entity.field_5989, this.entity.method_23321());
            class_238 var2 = this.entity.method_5829();
            this.radius = (float)Math.max(var2.method_17939(), var2.method_17941()) * 0.5F * 1.45F + 0.05F;
            this.height = (float)var2.method_17940();
         }
      }

}
}
