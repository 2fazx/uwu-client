package dev.uwuclient.n;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class i {
   static final RenderPipeline MASK = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/ghost_mask"))
      .withVertexShader(qo.id("core/ghost"))
      .withFragmentShader(qo.id("core/ghost"))
      .withShaderDefine("MASK")
      .withUniform("UwuClientGhost", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("DepthSampler")
      .withSampler("BlockDepthSampler")
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(d.FORMAT, class_5596.field_27382)
      .build();
   static final RenderPipeline MOTION = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/ghost_motion"))
      .withVertexShader(qo.id("core/ghost"))
      .withFragmentShader(qo.id("core/ghost"))
      .withShaderDefine("MOTION")
      .withUniform("UwuClientGhost", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("DepthSampler")
      .withSampler("BlockDepthSampler")
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(d.FORMAT, class_5596.field_27382)
      .build();
   static final RenderPipeline BLUR_X = blur("ghost_blur_x", "BLUR_X");
   static final RenderPipeline BLUR_Y = blur("ghost_blur_y", "BLUR_Y");
   static final RenderPipeline COMPOSITE = composite("ghost_composite", false);
   static final RenderPipeline COMPOSITE_HANDS = composite("ghost_composite_hands", true);

   private i() {
   }

   private static RenderPipeline blur(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/ghost_fx"))
         .withFragmentShader(qo.id("core/ghost_fx"))
         .withShaderDefine(var1)
         .withUniform("UwuClientGhost", class_10789.field_60031)
         .withSampler("GlowSampler")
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
         .withVertexShader(qo.id("core/ghost_fx"))
         .withFragmentShader(qo.id("core/ghost_fx"))
         .withUniform("UwuClientGhost", class_10789.field_60031)
         .withSampler("SceneSampler")
         .withSampler("MaskSampler")
         .withSampler("MaskDepthSampler")
         .withSampler("GlowSampler");
      if (var1) {
         var2.withShaderDefine("HANDS").withSampler("HandSampler");
      }

      return var2.withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }
}
