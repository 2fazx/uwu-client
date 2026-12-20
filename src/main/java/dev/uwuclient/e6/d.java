package dev.uwuclient.e6;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class d {
   static final RenderPipeline DEPTH = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/ripple_depth"))
      .withVertexShader(qo.id("core/ripple_body"))
      .withFragmentShader(qo.id("core/ripple_body"))
      .withShaderDefine("DEPTH")
      .withUniform("UwuClientRipple", class_10789.field_60031)
      .withSampler("Sampler0")
      .withSampler("DepthSampler")
      .withoutBlend()
      .withColorWrite(false)
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_1577, class_5596.field_27382)
      .build();
   static final RenderPipeline LIGHT = light("ripple_light", false);
   static final RenderPipeline LIGHT_MASKED = light("ripple_light_masked", true);
   static final RenderPipeline FX = fx("ripple_fx", false);
   static final RenderPipeline FX_MASKED = fx("ripple_fx_masked", true);

   private d() {
   }

   private static RenderPipeline light(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/ripple_body"))
         .withFragmentShader(qo.id("core/ripple_body"))
         .withUniform("Fog", class_10789.field_60031)
         .withUniform("UwuClientRipple", class_10789.field_60031)
         .withSampler("Sampler0")
         .withSampler("DepthSampler");
      if (var1) {
         var2.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var2.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_1577, class_5596.field_27382)
         .build();
   }

   private static RenderPipeline fx(String var0, boolean var1) {
      Builder var2 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/ripple_fx"))
         .withFragmentShader(qo.id("core/ripple_fx"))
         .withUniform("Fog", class_10789.field_60031)
         .withUniform("UwuClientRippleFx", class_10789.field_60031)
         .withSampler("DepthSampler");
      if (var1) {
         var2.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var2.withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }
}
