package dev.uwuclient.od;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class w {
   private static final BlendFunction HOLD_BACK = new BlendFunction(SourceFactor.ZERO, DestFactor.SRC_COLOR, SourceFactor.ZERO, DestFactor.SRC_ALPHA);
   static final RenderPipeline DEPTH = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/xray_depth"))
      .withVertexShader(qo.id("core/xray_film"))
      .withFragmentShader(qo.id("core/xray_film"))
      .withShaderDefine("DEPTH")
      .withUniform("UwuClientXRay", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("SceneDepthSampler")
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();
   static final RenderPipeline FILM = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/xray_film"))
      .withVertexShader(qo.id("core/xray_film"))
      .withFragmentShader(qo.id("core/xray_film"))
      .withUniform("UwuClientXRay", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("SceneDepthSampler")
      .withSampler("TerrainDepthSampler")
      .withSampler("BodyDepthSampler")
      .withSampler("BodySampler")
      .withBlend(HOLD_BACK)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();
   static final RenderPipeline BONES = skeleton("xray_bones");
   static final RenderPipeline LINES = skeleton("xray_lines");
   static final RenderPipeline HALO_SOURCE = halo("xray_halo_source", "SOURCE");
   static final RenderPipeline HALO_BLUR_X = halo("xray_halo_blur_x", "BLUR_X");
   static final RenderPipeline HALO_BLUR_Y = halo("xray_halo_blur_y", "BLUR_Y");
   static final RenderPipeline COMPOSITE = composite("xray_composite", false);
   static final RenderPipeline COMPOSITE_HAND = composite("xray_composite_hand", true);
   static final RenderPipeline STAGE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/xray_stage"))
      .withVertexShader(qo.id("core/xray_post"))
      .withFragmentShader(qo.id("core/xray_stage"))
      .withUniform("UwuClientXRay", class_10789.field_60031)
      .withUniform("UwuClientTheme", class_10789.field_60031)
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   static final RenderPipeline SKIN = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/xray_skin"))
      .withVertexShader(qo.id("core/xray_film"))
      .withFragmentShader(qo.id("core/xray_skin"))
      .withUniform("UwuClientXRay", class_10789.field_60031)
      .withSampler("Sampler0")
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();

   private w() {
   }

   private static RenderPipeline skeleton(String var0) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/" + var0))
         .withFragmentShader(qo.id("core/" + var0))
         .withShaderDefine("SOLIDS", j.solids().size())
         .withShaderDefine("LINES", j.lines().size())
         .withShaderDefine("JOINTS", j.joints().size())
         .withUniform("UwuClientXRay", class_10789.field_60031)
         .withUniform("UwuClientXRayBones", class_10789.field_60031)
         .withSampler("SceneDepthSampler")
         .withSampler("TerrainDepthSampler")
         .withSampler("BodyDepthSampler")
         .withSampler("BodySampler")
         .withBlend(HOLD_BACK)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   private static RenderPipeline halo(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/xray_post"))
         .withFragmentShader(qo.id("core/xray_halo"))
         .withShaderDefine(var1)
         .withSampler("HaloSampler")
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   private static RenderPipeline composite(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/xray_post"))
         .withFragmentShader(qo.id("core/xray_composite"))
         .withUniform("UwuClientXRay", class_10789.field_60031)
         .withSampler("AccumSampler")
         .withSampler("HaloSampler");
      if (var1) {
         var2.withShaderDefine("HAND").withSampler("HandMaskSampler");
      }

      return var2.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return var0.precompilePipeline(DEPTH).isValid()
         && var0.precompilePipeline(FILM).isValid()
         && var0.precompilePipeline(BONES).isValid()
         && var0.precompilePipeline(LINES).isValid()
         && var0.precompilePipeline(HALO_SOURCE).isValid()
         && var0.precompilePipeline(HALO_BLUR_X).isValid()
         && var0.precompilePipeline(HALO_BLUR_Y).isValid()
         && var0.precompilePipeline(COMPOSITE).isValid()
         && var0.precompilePipeline(COMPOSITE_HAND).isValid();
   }
}
