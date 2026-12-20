package dev.uwuclient.f;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class d {
   static final RenderPipeline GHOSTS = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/hand_trail"))
      .withVertexShader(qo.id("core/hand_trail"))
      .withFragmentShader(qo.id("core/hand_trail"))
      .withUniform("UwuClientHandTrail", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("Sampler2")
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();
   static final RenderPipeline COMPOSITE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/hand_trail_composite"))
      .withVertexShader(qo.id("core/hand_trail_composite"))
      .withFragmentShader(qo.id("core/hand_trail_composite"))
      .withUniform("UwuClientHandTrail", class_10789.field_60031)
      .withSampler("TrailSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   static final RenderPipeline MASK = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/hand_trail_mask"))
      .withVertexShader(qo.id("core/hand_trail"))
      .withFragmentShader(qo.id("core/hand_trail"))
      .withShaderDefine("MASK")
      .withUniform("UwuClientHandTrail", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("Sampler2")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();
   static final RenderPipeline COMPOSITE_MASKED = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/hand_trail_composite_masked"))
      .withVertexShader(qo.id("core/hand_trail_composite"))
      .withFragmentShader(qo.id("core/hand_trail_composite"))
      .withShaderDefine("MASKED")
      .withUniform("UwuClientHandTrail", class_10789.field_60031)
      .withSampler("TrailSampler")
      .withSampler("MaskSampler")
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();

   private d() {
   }
}
