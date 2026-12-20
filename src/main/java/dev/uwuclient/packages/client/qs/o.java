package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5595;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_290;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class o {
   public static final int FRAME_BYTES = 1712;
   private static final int MATERIAL_BYTES = 64;
   private static final RenderPipeline DEPTH_FIRST = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(o.class, "Nw6ogD6jbD4Et/azICKHrdRh+disEBtTIrpy3kuSE/qHwskmCmaqgcdr2gZbdDQ17eDo0RbmJQ==")))
      .withVertexShader(qo.id(NativeModuleVault.literal(o.class, "qhJncOVwI/n9TU7qYDfPtBbb1r77EA12xCtVtBjanI2+/GNdY9eT")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(o.class, "oOyPq5cXmJZN9BlM+GgJLtF/ivjuSeLxeJUG8GshD7MXidbM6aZO")))
      .withShaderDefine(NativeModuleVault.literal(o.class, "1UuqHIAI68ef0KXb7N9OqkHA3jOgyLZbyT5lWTEKXntKhDFA1zo="))
      .withUniform(NativeModuleVault.literal(o.class, "/qfeWkNFPmTIs3v8qQgLNqBLaMCiH2p/lS7QeWdHgDpNYKJyJGD9"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(o.class, "9HZ0nlFTd5xwDYgM5Be1CXTr+s6L3xsQrynA+4WqcQFr3ShY1RAP+8b0"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(o.class, "F2+2JgpQwFuub982kGtHYBOnwXqHtqIWpW4qyqaXvJAYUsIopVcxfGeLalAE"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(o.class, "QOYnTwRr//9bDBJkiTjtsnkCvslfi9YP8CZwYEyxH22P1KJVoDQ="), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(o.class, "cEleZNQRw5trIYoXVERUuXm49rNxmz5yvioVuiurWOpvxyw="))
      .withSampler(NativeModuleVault.literal(o.class, "A/KVrp1quOyp4rvLSITPSzWN0bb46CZGr+0ME5UZavYzWNfT7WY="))
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthWrite(true)
      .withColorWrite(false)
      .withCull(false)
      .withoutBlend()
      .withVertexFormat(class_290.field_1577, class_5596.field_27379)
      .build();
   static final RenderPipeline OPAQUE = pipeline(NativeModuleVault.literal(o.class, "hDr6ZHFgTkgKetDToj4AV976Oqxnouv93Wd2HDtR3VDhLw=="), false, false);
   static final RenderPipeline OPAQUE_SEEN = pipeline(
      NativeModuleVault.literal(o.class, "bKh/fgZv1bJXLUPLS3iBsxJITnbW+GHGCl9GTW7enLjPj4B+k64Z"), false, false, true
   );
   static final RenderPipeline GLASS = pipeline(NativeModuleVault.literal(o.class, "JFOMuESyD2tPHLDdERISieYzhL8xzS3kb8FdSXQsXc7S"), true, false);
   static final RenderPipeline STUDIO_OPAQUE = pipeline(
      NativeModuleVault.literal(o.class, "5j3OBbBXrC3OKEJUbVGjZ/xTbd7l/V/eceXaE2dtZZjFegT2Bcs4jLU="), false, true
   );
   static final RenderPipeline STUDIO_GLASS = pipeline(
      NativeModuleVault.literal(o.class, "NCHjs/yvNoNvMwFCzV0xrIQdNBVyF2/6FWrEoQZQj/cAY5BeOIKLaw=="), true, true
   );
   private static final Map<String, o.s> LOADED = new LinkedHashMap<>();
   private static final Map<String, CompletableFuture<xy>> LOADING = new LinkedHashMap<>();
   private static final Map<String, Boolean> FAILED = new LinkedHashMap<>();
   private static final int KEEP = 3;
   private static GpuBuffer frame;
   private static ByteBuffer frameData;
   private static GpuTexture white;
   private static GpuTexture flatNormal;
   private static GpuTextureView whiteView;
   private static GpuTextureView flatNormalView;
   private static class_12137 sampler;

   private static RenderPipeline pipeline(String var0, boolean var1, boolean var2) {
      return pipeline(var0, var1, var2, false);
   }

   private static RenderPipeline pipeline(String var0, boolean var1, boolean var2, boolean var3) {
      Builder var4 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/garage_" + var0))
         .withVertexShader(qo.id("core/garage"))
         .withFragmentShader(qo.id("core/garage"))
         .withUniform("GarageFrame", class_10789.field_60031)
         .withUniform("GarageMaterial", class_10789.field_60031)
         .withSampler("Env")
         .withSampler("BaseTex")
         .withSampler("MrTex")
         .withSampler("NormalTex")
         .withDepthTestFunction(var3 ? DepthTestFunction.EQUAL_DEPTH_TEST : DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthWrite(!var1 && !var3)
         .withCull(false)
         .withVertexFormat(class_290.field_1577, class_5596.field_27379);
      if (var2) {
         var4.withShaderDefine("STUDIO").withUniform("StudioCamera", class_10789.field_60031);
      } else {
         var4.withUniform("DynamicTransforms", class_10789.field_60031)
            .withUniform("Projection", class_10789.field_60031)
            .withUniform("Fog", class_10789.field_60031)
            .withSampler("SceneDepth");
      }

      if (var1) {
         var4.withShaderDefine("GLASS_PASS").withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA);
      } else {
         var4.withoutBlend();
      }

      return var4.build();
   }

   static List<RenderPipeline> pipelines() {
      return List.of(OPAQUE, GLASS, DEPTH_FIRST, OPAQUE_SEEN);
   }

   private o() {
   }

   public static o.s acquire(String var0) {
      o.s var1 = LOADED.get(var0);
      if (var1 != null) {
         LOADED.remove(var0);
         LOADED.put(var0, var1);
         return var1;
      } else if (FAILED.containsKey(var0)) {
         return null;
      } else {
         CompletableFuture var2 = LOADING.computeIfAbsent(var0, xy::load);
         if (!var2.isDone()) {
            return null;
         } else {
            LOADING.remove(var0);

            try {
               var1 = new o.s((xy)var2.join());
            } catch (RuntimeException var4) {
               FAILED.put(var0, true);
               qo.LOGGER.error("uwu client Garage could not load {}", var0, var4);
               return null;
            }

            LOADED.put(var0, var1);

            while (LOADED.size() > 3) {
               String var3 = LOADED.keySet().iterator().next();
               LOADED.remove(var3).close();
            }

            return var1;
         }
      }
   }

   private static void ensure() {
      GpuDevice var0 = RenderSystem.getDevice();
      if (frame == null) {
         frame = var0.createBuffer(() -> "uwu client vehicle frame", 136, 1712L);
         frameData = MemoryUtil.memAlloc(1712);
      }

      if (white == null) {
         CommandEncoder var1 = var0.createCommandEncoder();
         white = var0.createTexture(() -> "uwu client vehicle white", 5, TextureFormat.RGBA8, 1, 1, 1, 1);
         flatNormal = var0.createTexture(() -> "uwu client vehicle flat normal", 5, TextureFormat.RGBA8, 1, 1, 1, 1);
         ByteBuffer var2 = MemoryUtil.memAlloc(4);
         var2.put((byte)-1).put((byte)-1).put((byte)-1).put((byte)-1).flip();
         var1.writeToTexture(white, var2, class_1012.field_4997, 0, 0, 0, 0, 1, 1);
         var2.clear();
         var2.put((byte)-128).put((byte)-128).put((byte)-1).put((byte)-1).flip();
         var1.writeToTexture(flatNormal, var2, class_1012.field_4997, 0, 0, 0, 0, 1, 1);
         MemoryUtil.memFree(var2);
         whiteView = var0.createTextureView(white);
         flatNormalView = var0.createTextureView(flatNormal);
      }

      if (sampler == null) {
         int var3 = Math.max(1, Math.min(8, var0.getMaxSupportedAnisotropy()));
         sampler = var0.createSampler(AddressMode.REPEAT, AddressMode.REPEAT, FilterMode.LINEAR, FilterMode.LINEAR, var3, OptionalDouble.empty());
      }
   }

   private static void writeFrame(CommandEncoder var0, Matrix4fc[] var1, o.p var2) {
      Std140Builder var3 = Std140Builder.intoBuffer(frameData.clear());

      for (int var4 = 0; var4 < 24; var4++) {
         var3.putMat4f(var1[var4]);
      }

      var3.putVec4(var2.sun.x, var2.sun.y, var2.sun.z, var2.sunStrength);
      var3.putVec4(var2.sunColor.x, var2.sunColor.y, var2.sunColor.z, var2.exposure);
      var3.putVec4(var2.skyTop.x, var2.skyTop.y, var2.skyTop.z, var2.build.x);
      var3.putVec4(var2.skyEdge.x, var2.skyEdge.y, var2.skyEdge.z, var2.build.y);
      var3.putVec4(var2.skyLevel, var2.blockLevel, var2.rain, var2.time);
      var3.putVec4(var2.paint.x, var2.paint.y, var2.paint.z, var2.flake);
      var3.putVec4(var2.cabin.x, var2.cabin.y, var2.cabin.z, var2.build.z);
      var3.putVec4(var2.drl, var2.head, var2.tail, var2.brake);
      var3.putVec4(var2.indicatorL, var2.indicatorR, var2.reverse, var2.interior);
      var3.putVec4(var2.screenW, var2.screenH, var2.ssaa, var2.cockpit);
      var3.putVec4(var2.openClear, var2.openSolid, var2.openOn, var2.openInside);
      var0.writeToBuffer(frame.slice(), var3.get());
   }

   public static void draw(
      o.s var0, Matrix4fc[] var1, o.p var2, w var3, GpuTextureView var4, GpuTextureView var5, GpuTextureView var6, GpuBufferSlice var7, GpuBuffer var8
   ) {
      draw(var0, var1, var2, var3, var4, var5, var6, var7, var8, false);
   }

   public static void draw(
      o.s var0,
      Matrix4fc[] var1,
      o.p var2,
      w var3,
      GpuTextureView var4,
      GpuTextureView var5,
      GpuTextureView var6,
      GpuBufferSlice var7,
      GpuBuffer var8,
      boolean var9
   ) {
      ensure();
      GpuDevice var10 = RenderSystem.getDevice();
      boolean var11 = var9 && var8 == null && var10.precompilePipeline(DEPTH_FIRST).isValid() && var10.precompilePipeline(OPAQUE_SEEN).isValid();
      RenderPipeline var12 = var8 != null ? STUDIO_OPAQUE : (var11 ? OPAQUE_SEEN : OPAQUE);
      RenderPipeline var13 = var8 != null ? STUDIO_GLASS : GLASS;
      if (var10.precompilePipeline(var12).isValid() && var10.precompilePipeline(var13).isValid()) {
         CommandEncoder var14 = var10.createCommandEncoder();
         writeFrame(var14, var1, var2);
         class_12137 var15 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         RenderPass var16 = var14.createRenderPass(() -> "uwu client vehicle", var4, OptionalInt.of(0), var5, OptionalDouble.of(1.0));

         try {
            var16.setVertexBuffer(0, var0.vertices);
            var16.setIndexBuffer(var0.indices, class_5595.field_27373);
            if (var11) {
               var16.setPipeline(DEPTH_FIRST);
               RenderSystem.bindDefaultUniforms(var16);
               var16.setUniform("DynamicTransforms", var7);
               var16.bindTexture("SceneDepth", var6, var15);
               var16.setUniform("GarageFrame", frame);

               for (xy.f var18 : var0.opaque) {
                  xy.l var19 = var0.asset.materials.get(var18.material());
                  var16.setUniform("GarageMaterial", var0.material(var18.material()));
                  var16.bindTexture("BaseTex", var0.image(var19.texBase(), whiteView), sampler);
                  var16.drawIndexed(var18.baseVertex(), var18.firstIndex(), var18.indexCount(), 1);
               }
            }

            for (int var24 = 0; var24 < 2; var24++) {
               List<xy.f> var25 = var24 == 0 ? var0.opaque : var0.glass;
               if (!var25.isEmpty()) {
                  var16.setPipeline(var24 == 0 ? var12 : var13);
                  if (var8 == null) {
                     RenderSystem.bindDefaultUniforms(var16);
                     var16.setUniform("DynamicTransforms", var7);
                     var16.bindTexture("SceneDepth", var6, var15);
                  } else {
                     var16.setUniform("StudioCamera", var8);
                  }

                  var16.setUniform("GarageFrame", frame);
                  var16.bindTexture("Env", var3.view(), var3.sampler());

                  for (xy.f var20 : var25) {
                     xy.l var21 = var0.asset.materials.get(var20.material());
                     var16.setUniform("GarageMaterial", var0.material(var20.material()));
                     var16.bindTexture("BaseTex", var0.image(var21.texBase(), whiteView), sampler);
                     var16.bindTexture("MrTex", var0.image(var21.texMr(), whiteView), sampler);
                     var16.bindTexture("NormalTex", var0.image(var21.texNormal(), flatNormalView), sampler);
                     var16.drawIndexed(var20.baseVertex(), var20.firstIndex(), var20.indexCount(), 1);
                  }
               }
            }
         } catch (Throwable var23) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var22) {
                  var23.addSuppressed(var22);
               }
            }

            throw var23;
         }

         if (var16 != null) {
            var16.close();
         }
      }
   }

   public static void close() {
      for (o.s var1 : LOADED.values()) {
         var1.close();
      }

      LOADED.clear();
      LOADING.clear();
      FAILED.clear();
      if (frame != null) {
         frame.close();
      }

      if (frameData != null) {
         MemoryUtil.memFree(frameData);
      }

      frame = null;
      frameData = null;
      if (whiteView != null) {
         whiteView.close();
      }

      if (flatNormalView != null) {
         flatNormalView.close();
      }

      if (white != null) {
         white.close();
      }

      if (flatNormal != null) {
         flatNormal.close();
      }

      flatNormal = null;
      white = null;
      flatNormalView = null;
      whiteView = null;
      if (sampler != null) {
         sampler.close();
      }

      sampler = null;
   }

   public static Vector3f linear(int var0, Vector3f var1) {
      return var1.set(
         (float)Math.pow((var0 >> 16 & 0xFF) / 255.0F, 2.2), (float)Math.pow((var0 >> 8 & 0xFF) / 255.0F, 2.2), (float)Math.pow((var0 & 0xFF) / 255.0F, 2.2)
      );
   }

   public static Matrix4f[] newParts() {
      Matrix4f[] var0 = new Matrix4f[24];

      for (int var1 = 0; var1 < var0.length; var1++) {
         var0[var1] = new Matrix4f();
      }

      return var0;
   }

   public static Vector4f vec4(float var0, float var1, float var2, float var3) {
      return new Vector4f(var0, var1, var2, var3);
   }

public static final class p {
      public final Vector3f sun = new Vector3f(0.0F, 1.0F, 0.0F);
      public float sunStrength;
      public float skyLevel = 1.0F;
      public float blockLevel;
      public float rain;
      public float time;
      public final Vector3f sunColor = new Vector3f(1.0F);
      public final Vector3f skyTop = new Vector3f(0.3F, 0.45F, 0.8F);
      public final Vector3f skyEdge = new Vector3f(0.7F, 0.8F, 0.95F);
      public final Vector3f paint = new Vector3f(0.5F);
      public final Vector3f cabin = new Vector3f(0.42F, 0.3F, 0.78F);
      public final Vector3f build = new Vector3f(0.75F, 0.56F, 0.97F);
      public float flake = 0.5F;
      public float drl;
      public float head;
      public float tail;
      public float brake;
      public float indicatorL;
      public float indicatorR;
      public float reverse;
      public float interior;
      public float screenW = 1.0F;
      public float screenH = 1.0F;
      public float ssaa = 1.0F;
      public float openClear;
      public float openSolid;
      public float openOn;
      public float openInside;
      public float exposure = 1.0F;
      public float cockpit;

}

   public static final class s {
      public final xy asset;
      private final GpuBuffer vertices;
      private final GpuBuffer indices;
      private final GpuBuffer materials;
      private final GpuTexture[] textures;
      private final GpuTextureView[] views;
      private final int materialStride;
      private final List<xy.f> opaque = new ArrayList<>();
      private final List<xy.f> glass = new ArrayList<>();

      s(xy var1) {
         this.asset = var1;
         GpuDevice var2 = RenderSystem.getDevice();
         this.vertices = var2.createBuffer(() -> "uwu client vehicle vertices", 32, var1.vertices);
         this.indices = var2.createBuffer(() -> "uwu client vehicle indices", 64, var1.indices);
         CommandEncoder var3 = var2.createCommandEncoder();
         this.textures = new GpuTexture[var1.images.size()];
         this.views = new GpuTextureView[var1.images.size()];

         for (int var4 = 0; var4 < this.textures.length; var4++) {
            xy.h var5 = var1.images.get(var4);
            this.textures[var4] = var2.createTexture(() -> "uwu client vehicle texture", 5, TextureFormat.RGBA8, var5.width, var5.height, 1, var5.levels.length);
            int var6 = var5.width;
            int var7 = var5.height;

            for (int var8 = 0; var8 < var5.levels.length; var8++) {
               var3.writeToTexture(this.textures[var4], var5.levels[var8], class_1012.field_4997, var8, 0, 0, 0, var6, var7);
               var6 = Math.max(1, var6 >> 1);
               var7 = Math.max(1, var7 >> 1);
            }

            this.views[var4] = var2.createTextureView(this.textures[var4]);
         }

         int var12 = Math.max(1, var2.getUniformOffsetAlignment());
         this.materialStride = (64 + var12 - 1) / var12 * var12;
         ByteBuffer var13 = MemoryUtil.memAlloc(this.materialStride * var1.materials.size());

         try {
            for (int var14 = 0; var14 < var1.materials.size(); var14++) {
               xy.l var16 = var1.materials.get(var14);
               var13.position(var14 * this.materialStride);
               var13.limit(var13.position() + 64);
               Std140Builder.intoBuffer(var13.slice().order(ByteOrder.nativeOrder()))
                  .putVec4(var16.base()[0], var16.base()[1], var16.base()[2], var16.base().length > 3 ? var16.base()[3] : 1.0F)
                  .putVec4(var16.metal(), var16.rough(), var16.coat(), var16.normalScale())
                  .putVec4(var16.emissive()[0], var16.emissive()[1], var16.emissive()[2], var16.gain())
                  .putVec4(var16.cls(), var16.tint(), var16.alpha(), var16.cutoff());
               var13.limit(var13.capacity());
            }

            var13.position(0);
            this.materials = var2.createBuffer(() -> "uwu client vehicle materials", 128, var13);
         } finally {
            MemoryUtil.memFree(var13);
         }

         for (xy.f var17 : var1.draws) {
            (var1.materials.get(var17.material()).alpha() == 2 ? this.glass : this.opaque).add(var17);
         }

         var1.releaseCpu();
      }

      void close() {
         this.vertices.close();
         this.indices.close();
         this.materials.close();

         for (GpuTextureView var4 : this.views) {
            var4.close();
         }

         for (GpuTexture var8 : this.textures) {
            var8.close();
         }
      }

      private GpuBufferSlice material(int var1) {
         return this.materials.slice(var1 * this.materialStride, 64L);
      }

      private GpuTextureView image(int var1, GpuTextureView var2) {
         return var1 >= 0 ? this.views[var1] : var2;
      }

      GpuTextureView groundView() {
         return this.views[this.asset.groundTexture];
      }

}
}