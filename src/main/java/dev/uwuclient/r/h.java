package dev.uwuclient.r;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import net.minecraft.class_10789;
import net.minecraft.class_290;

final class h {
   private static final int BACK = 0;
   private static final int DEPTH = 1;
   private static final int GLASS = 2;
   static final RenderPipeline BACK_WORLD = surface("glass_back_world", 0, true);
   static final RenderPipeline BACK_HAND = surface("glass_back_hand", 0, false);
   static final RenderPipeline DEPTH_WORLD = surface("glass_depth_world", 1, true);
   static final RenderPipeline DEPTH_HAND = surface("glass_depth_hand", 1, false);
   static final RenderPipeline GLASS_WORLD = surface("glass_world", 2, true);
   static final RenderPipeline GLASS_HAND = surface("glass_hand", 2, false);
   static final RenderPipeline HALO_SOURCE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/glass_halo_source"))
      .withVertexShader(qo.id("core/glass_halo"))
      .withFragmentShader(qo.id("core/glass_halo"))
      .withShaderDefine("SOURCE")
      .withUniform("UwuClientGlass", class_10789.field_60031)
      .withSampler("GlassDepthSampler")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   static final RenderPipeline HALO_BLUR_X = blur("glass_halo_blur_x", "BLUR_X");
   static final RenderPipeline HALO_BLUR_Y = blur("glass_halo_blur_y", "BLUR_Y");
   static final RenderPipeline HALO = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/glass_halo"))
      .withVertexShader(qo.id("core/glass_halo"))
      .withFragmentShader(qo.id("core/glass_halo"))
      .withUniform("UwuClientGlass", class_10789.field_60031)
      .withSampler("GlassDepthSampler")
      .withSampler("HaloSampler")
      .withBlend(BlendFunction.ADDITIVE)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   static final RenderPipeline STAGE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/glass_stage"))
      .withVertexShader(qo.id("core/glass_halo"))
      .withFragmentShader(qo.id("core/glass_stage"))
      .withUniform("GlassStage", class_10789.field_60031)
      .withUniform("UwuClientTheme", class_10789.field_60031)
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();

   private h() {
   }

   private static RenderPipeline blur(String var0, String var1) {
      return RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/glass_halo"))
         .withFragmentShader(qo.id("core/glass_halo"))
         .withShaderDefine(var1)
         .withSampler("HaloSampler")
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379)
         .build();
   }

   private static RenderPipeline surface(String var0, int var1, boolean var2) {
      Builder var3 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/glass"))
         .withFragmentShader(qo.id("core/glass"))
         .withUniform("UwuClientGlass", class_10789.field_60031)
         .withSampler("Sampler0");
      if (var2) {
         var3.withShaderDefine("WORLD").withSampler("DepthSampler");
      }

      if (var1 == 1) {
         return var3.withShaderDefine("DEPTH")
            .withoutBlend()
            .withColorWrite(false)
            .withDepthWrite(true)
            .withDepthTestFunction(DepthTestFunction.LESS_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(b.FORMAT, class_5596.field_27382)
            .build();
      } else {
         if (var2) {
            var3.withUniform("Fog", class_10789.field_60031);
         }

         var3.withSampler("Sampler2").withDepthWrite(false);
         if (var1 == 0) {
            var3.withShaderDefine("BACK").withBlend(BlendFunction.ADDITIVE).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
         } else {
            var3.withSampler("SceneSampler").withSampler("FrostSampler").withoutBlend().withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST);
         }

         return var3.withCull(false).withVertexFormat(b.FORMAT, class_5596.field_27382).build();
      }
   }
}
