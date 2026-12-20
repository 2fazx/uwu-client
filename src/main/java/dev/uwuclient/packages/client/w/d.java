package dev.uwuclient.packages.client.w;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.er.p.e;
import dev.uwuclient.loader.vault.NativeModuleVault;
import net.minecraft.class_10789;

final class d {
   static final RenderPipeline PARTICLES = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(d.class, "00bxkI0pY9Wl3c8UcWKfoNORkWzd1ZdGFrUWb0Qa83izAUrCzeO/dsZjr430h8XjTWp++82s")))
      .withVertexShader(qo.id(NativeModuleVault.literal(d.class, "i95KDv1c6qAOAl8HgRf/Fk9XYqurzMLq/B0sjNOf/DEBprn0g2K/IfcNauY0C5IgETw=")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(d.class, "FGL9QZBYFVJg6M6uboTuoXOtiBlNq8NTRnvJscOhhzgZw75X8GqxindFB3sdLkoAYyM=")))
      .withUniform(NativeModuleVault.literal(d.class, "6guo2klnXeEaLeaRHNPXrkld8YBaS/Cw3+0mXh6ER2k63CTTMgG6JsOb2adI"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "WHadaBCg+3jxXLg4b9hCQAbU2XQN1WTDbLM366bbtPjqn8v5K/E="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "k3nXjqYr8mncs6DEEnT5S7kd9VzvPCoU3nb7Vu2aVQ=="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "vulP+1EANB3NWIDcCOMa6HXKMUewE6iy6DYyPlwY0d/mjcxOA7i2lijnb+Qo3wMpe2g="), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(d.class, "TNk3V6zsp2ywDcVKEuWvyByX6YdfgqOAdFpwrXj8U1jy9xRAvmY9Hg=="))
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(e.AMBIENCE, class_5596.field_27382)
      .build();
   static final RenderPipeline PARTICLES_MASKED = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(d.class, "sYMeci9dOfyss+XO19lB3i2W5cUsWf2S4LRrPHnC7TMBE43g8MIykR3T5Pc2JcLPI8COURYVSQKHzQQlaA==")))
      .withVertexShader(qo.id(NativeModuleVault.literal(d.class, "pBQP6Ig3E12UIzvCxSFh+ogDrmj6dGMt8mYC/mMR6HgBfOQ5G4CftOrBll+ENX8Nu0U=")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(d.class, "SQo0iOP9X2VJ2g3YLDwALSzCcAzMHWKpP+1r9dghGwqdKksNDI2VMqvoj4DT85DgbKo=")))
      .withShaderDefine(NativeModuleVault.literal(d.class, "9ZyT+Tk7xgPHarRHP7QINf1Hd53l51fRVXpH1Y8FiW3+rw=="))
      .withUniform(NativeModuleVault.literal(d.class, "v8jZQxfZLFDI4nxeAc25DI1BAaeMgIXg2RaMd/H0S9HzV7/sV73GijD5ob1Y"), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "6cc8HauH1NbspBSGQBIUOLBslltO0p+dJPlQO8FIYSbGWKAP06M="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "aoH9OWtsAXZm9LBibAWl3UidFxVTbtWobj9cjMtedg=="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(d.class, "wi7deV3/dHS3j70AoETE0EA9WO3mFQy++b9T+UKZKuFDnLavq7M5KZHrOhedKqUmokA="), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(d.class, "Dkg4u4wNIwfL/9y0+lHS+l4byFNHkr0bAOjMr09Kt1knVON5aIWGvA=="))
      .withSampler(NativeModuleVault.literal(d.class, "GkfzCjDzlROeTk+rz0aU9sTu/FWGsSNqv5dNd3HwoUuKc8PvkE++D2TLRg=="))
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(e.AMBIENCE, class_5596.field_27382)
      .build();

   private d() {
   }

}
