package dev.uwuclient.packages.client.oc;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import org.lwjgl.system.MemoryUtil;

final class s {
   private static final int UBO_SIZE = 176;
   private static final RenderPipeline PREP = fullScreen(
      NativeModuleVault.literal(s.class, "SGMmeC115B2V5hbMq8LbrIj4W3IlXuEfHuZIHceXAOh5srVvbAc="),
      NativeModuleVault.literal(s.class, "Mua4jQhE+ine3UmMMTN18dK6K1u8izEdZ42VuT7FK9jBDc0G2Z5SDUXBRQ=="),
      null,
      false,
      NativeModuleVault.literal(s.class, "rt3LMUt0/XVq9vt9qJBPureY7nvp4JAu/A5XbpQwlpn4tUTStxIJ0w=="),
      NativeModuleVault.literal(s.class, "Dv57H+Pe57V733a84emxO70UdTJ94SW3KiHFTaHQXFQQ0anNMnAN1A==")
   );
   private static final RenderPipeline PREP_MASKED = fullScreen(
      NativeModuleVault.literal(s.class, "bxPF+jYVs+wWIZYu1z087j924uhZM9aVmPJ64lA5LKVypR/ZI9Xm2CJclDur"),
      NativeModuleVault.literal(s.class, "3p9wQglk+lcRsXgAgPHkrckNrgLxkaljVvcDpYzrV64FnQlROVPBWHmNgw=="),
      null,
      true,
      NativeModuleVault.literal(s.class, "gX6HwiD/R+OWd+rw/bgolGhhFo5S+kva3ZI/UVAd0otv+eFW8PRylw=="),
      NativeModuleVault.literal(s.class, "ZRqLTRfVCGSDz/6tKuYnaXpYGhV5Z7FjjUjqH9tDe8o5XYv0zzynwA==")
   );
   private static final RenderPipeline HALF = fullScreen(
      NativeModuleVault.literal(s.class, "k9A+rOefVOQfz9d0IYdOh6yXecU3lKjCtwUnOab2/Ri6xFvkU4Q="),
      NativeModuleVault.literal(s.class, "hHRA0COaRNaKYfPNrIxvmLuy/jVXGb06eIhnTK0filblbasKpU7NM+HzUFo="),
      NativeModuleVault.literal(s.class, "QVadHleJYvlG94mdZFGGzve8rLUI9lAtAVPzJXSWWgs="),
      false,
      NativeModuleVault.literal(s.class, "1o8hwm0VJEbYePiR/S9bjKC0A3qhdBLZzQhtlgbHvLbDnMvMMJ3L")
   );
   private static final RenderPipeline TILES = fullScreen(
      NativeModuleVault.literal(s.class, "8ElE2pdUn/hbEwsXVEYAaU0+VuMSFEq0wkbKD2LX/7Hcyrztz3fN"),
      NativeModuleVault.literal(s.class, "wbr5XBCxvYzoIaAXiEIVEGPGyDruDu/xWj0Fg5w73pXaYrea+gFyHDOktHY="),
      null,
      false,
      NativeModuleVault.literal(s.class, "kMQPS4ohKFC50uAbBAztFHdLSZTv60bg2Edk88pp+rQdJuxyjuI7")
   );
   private static final RenderPipeline DILATE = fullScreen(
      NativeModuleVault.literal(s.class, "YfUakcO6a8XouHdUo0Ebgr2Qji/QAe8G/oQH+Wi2ie4K9G5PtjZZFg=="),
      NativeModuleVault.literal(s.class, "pSzXj0AZ5LFR+xOvHEgcydroI7xcN5/U6Y1/tnKPtgVUwT1iggArEBY8QHQ="),
      NativeModuleVault.literal(s.class, "thG6wW3amZx4SKis2BFVdXJUBeqxWtrd/ZWRgw7mZ6nbxQ=="),
      false,
      NativeModuleVault.literal(s.class, "V0jwMcfjNk2kowEiQpbTK9BPGGv7eLDafCeTtGwvbckP9jUYpWm8")
   );
   private static final RenderPipeline GATHER = fullScreen(
      NativeModuleVault.literal(s.class, "Uyj/RYcoC6QiB2/7PUbFR0sMtb7ZHXolit5DySCS43tDS2d7mCHMEg=="),
      NativeModuleVault.literal(s.class, "0lmhKR17P7TFeQrsia5aZ7mw1qZbPkWCP6pt+ZnnnpVt+qDz3deGqOVQY47f"),
      null,
      false,
      NativeModuleVault.literal(s.class, "srzH/lLM96Mcus5lptZeUTxlKWBMfPQDg7XQ+UBHskvxslvBNaRx"),
      NativeModuleVault.literal(s.class, "U0DwnRlXYFQKsNyipato8UidPZE9DRrBcTJ/CNeH8XwBL7bPsbYq"),
      NativeModuleVault.literal(s.class, "+Rjf1cqDACB5jNjJ4ae6M3nxN/OxZifaDqRK+na/E3ru1YCJ81Vb")
   );
   private static final RenderPipeline SPOTS = fullScreen(
      NativeModuleVault.literal(s.class, "zdgZNIkwDCIt6PF1H5R7l/y2YUcx9T3i0MSELC5TAlMXHdm4X/np"),
      NativeModuleVault.literal(s.class, "SVfP6ods2wxU/mcIAjSl6LtMnXDZJkcy5OLkf5bnyktDFtLkozmzxWsMjSs="),
      null,
      false,
      NativeModuleVault.literal(s.class, "R0bmH9u+IFrSVi9E6ARD/QOJw1+xQ5q6GWycMOALDELf1SkzeOgHWw=="),
      NativeModuleVault.literal(s.class, "Kx+4L5ZPvuYhBs5fna/mXsb+wIdVFwudMJxF1k+0k8qPnj3Gbtlc"),
      NativeModuleVault.literal(s.class, "EMxk3sFwlxnpt0YesKLxeX1MixnVlfL9w1PTOa4hZnW5zUl6ZTnxNw==")
   );
   private static final RenderPipeline SPOTS_MASKED = fullScreen(
      NativeModuleVault.literal(s.class, "gik0XvgJn6MOCT/5POiRw8knAr7ojh/w5mslfs7Ra5WI7cienkHBbEgh6jwvcg=="),
      NativeModuleVault.literal(s.class, "Hdc1ttf10js14YJ+iFbrIkVqwVcIMX2G2RsKi6eugWLR4PmnTLvr251kwKc="),
      null,
      true,
      NativeModuleVault.literal(s.class, "VHcmsJN1yS3oO4gMep+oUhN3YVhKNrcFYGPAcQUKYQQngZL6li1VAw=="),
      NativeModuleVault.literal(s.class, "hwR4v7I5RmjljHhCqP/IMyHMm9uChEO7/dAo8f3Y3FAQ2N5zLDFi"),
      NativeModuleVault.literal(s.class, "FSzHFE8bh0UWE+XhoQadpRIk7eVB9M+k6xUVOaMcDxGiZNZxPDgK6Q==")
   );
   private static final RenderPipeline COMPOSITE = fullScreen(
      NativeModuleVault.literal(s.class, "jPLcwnXhhbcV16f4oKYF5Zu8eklQv1pf3qU5M6TcS9Bf"),
      NativeModuleVault.literal(s.class, "LSIbZWnEpFKX7ZUioLR8gGryV1PgegWS2pO3to1qZyqqrtrrL6A="),
      null,
      false,
      NativeModuleVault.literal(s.class, "qMlyvivFJPynsZo4TTSxWhT88cqD2AHStSvwjIt5LWUrG6qIneur0Q=="),
      NativeModuleVault.literal(s.class, "Nyn+oOegePIs5TRkTMsiWkBZQe9+m5/8r+4OTGhcAi4P12kdt9KMKw=="),
      NativeModuleVault.literal(s.class, "88PApKwNeu+jd+1YM5UfdxtQanqu0vbjluewiTe3HrN0inFo2qmS"),
      NativeModuleVault.literal(s.class, "wVtKblt6Bj0fkAKL7zVO5S7NaGekK4lADXFeF+QOZeMIQUubY1dIUp8="),
      NativeModuleVault.literal(s.class, "BjRYjDNitK4yoMdisJhIjSt21EB3Puwvaq1+GMc0GOoYcLIER/Mf0Ug=")
   );
   private static final RenderPipeline COMPOSITE_MASKED = fullScreen(
      NativeModuleVault.literal(s.class, "6rO6/ZCuI/OXHNmsVY0+nRtbbipJTUgE0i2FYztLggK/nID9dCo7KA=="),
      NativeModuleVault.literal(s.class, "HgIeJQxnkiNSB5ZGPKw+9s5pivZMGDA26OqcI1+VRzUl2fawvqM="),
      null,
      true,
      NativeModuleVault.literal(s.class, "996hOY2Gk9K1G+HsrpE9a8G4+HrVYpxCVaxq13TeRmy7gk0+/IApQg=="),
      NativeModuleVault.literal(s.class, "O8vVOlAUU5ydRpIBvsBJLvgpGR41WT4LffRmd5U7jvekLN7tWrgXtQ=="),
      NativeModuleVault.literal(s.class, "iDBKSgE9hnuTnCzvKnW/1z6pb+8jDq7uSkwfWZsrWaqV4nJcGygQ"),
      NativeModuleVault.literal(s.class, "nuWRHxgBQJvoJprtIF9o0afxG3RE/Z++p7z0p5I/j5516+3wY31RBhY="),
      NativeModuleVault.literal(s.class, "Oya8cb7RuMC35Kh4Ms25M9mu2pdRHG02tlcPZObC5oiVXnVIZ7pY5Sg=")
   );
   private static final RenderPipeline SPRITES = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(s.class, "WdQLe6HLRKhUmjyNVsbjzQbhEQufKHua9YyH8iGOKpLGcbMfQHBXS1TrSvfdzluzc/k=")))
      .withVertexShader(qo.id(NativeModuleVault.literal(s.class, "jf5CUeVBaSg5YfJDC5uWbkvq/QXakHSbPewAj1k/iBcVqUwCTwd38UzsRBQJjQ==")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(s.class, "XJaH/HF/UzULDkmg6dkdyl1DffJr4yh2d4GGgeoD25NG8jVGHtI7pAfpp1jIOg==")))
      .withUniform(NativeModuleVault.literal(s.class, "5LmIB3x9pRDJWNIMazYnHA8RVxgAbcEgfN1+Gg+0ufbXJPXdD4Ty"), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(s.class, "1GRfRPbXQ59tITUeKdgN4X3BUCszgkwnAkg6mriBcAdSXcSMAVqP"))
      .withSampler(NativeModuleVault.literal(s.class, "Ej4P1ZES9TYoYbdUcJQ4wCRov37mRdGuouoXfiHiBY9woCvjfWFVog=="))
      .withSampler(NativeModuleVault.literal(s.class, "0jxYagYyUgn1ccDxGgxenS9/HdqpK2iN6EEA99PxsZQggSN7iAD7"))
      .withSampler(NativeModuleVault.literal(s.class, "2hDXIqFSnZNL/zs2WUwxp25Rt/zd63tM8F/K+E6l6tp+z+HMv5qQqEw="))
      .withBlend(BlendFunction.ADDITIVE)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static s.c scene;
   private static s.c prep;
   private static s.c half;
   private static s.c tiles;
   private static s.c dilated;
   private static s.c gather;
   private static s.c spots;
   private static s.c sprites;
   private static int width;
   private static int height;
   private static int factor;
   private static final String[] PARTS = new String[]{
      NativeModuleVault.literal(s.class, "fnpyWCTj8CEnyhBUYw+nCqaTfRaOcqHVHAsiwocdSa8="),
      NativeModuleVault.literal(s.class, "EBFgXttJcMlq1C+wfQNN5mO8x9ePDGIgnk9dXyVtaxQ="),
      NativeModuleVault.literal(s.class, "qdunhT1niLLRYu2c6R2FJqVzJjCrS3rHRTP61thDznZFPQ=="),
      NativeModuleVault.literal(s.class, "/m8/4FMxO/UGsM6y8S9wqVeFjXFkhMiXqAiplkDR+jfBGx7vNA==")
   };
   private static boolean timing;
   private static final GpuQuery[] pendingQueries = new GpuQuery[PARTS.length];
   private static final double[] timingMillis = new double[PARTS.length];
   private static int timingFrames;
   private static boolean timingFrame;

   private s() {
   }

   private static RenderPipeline fullScreen(String var0, String var1, String var2, boolean var3, String... var4) {
      Builder var5 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/bokeh"))
         .withFragmentShader(qo.id(var1))
         .withUniform("UwuClientBokeh", class_10789.field_60031)
         .withoutBlend()
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);

      for (String var9 : var4) {
         var5.withSampler(var9);
      }

      if (var2 != null) {
         var5.withShaderDefine(var2);
      }

      if (var3) {
         var5.withShaderDefine("MASKED").withSampler("HandMaskSampler");
      }

      return var5.build();
   }

   static void setTiming(boolean var0) {
      timing = var0;
      Arrays.fill(timingMillis, 0.0);
      timingFrames = 0;
   }

   static void draw(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTexture var2 = var1.method_30277();
      GpuTextureView var3 = var1.method_71639();
      GpuTextureView var4 = var1.method_71640();
      if (var2 != null && var3 != null && var4 != null) {
         GpuDevice var5 = RenderSystem.getDevice();
         GpuTextureView var6 = p.shaders ? h.draw() : null;
         RenderPipeline var7 = var6 != null ? PREP_MASKED : PREP;
         RenderPipeline var8 = var6 != null ? SPOTS_MASKED : SPOTS;
         RenderPipeline var9 = var6 != null ? COMPOSITE_MASKED : COMPOSITE;

         for (RenderPipeline var13 : new RenderPipeline[]{var7, HALF, TILES, DILATE, GATHER, var8, SPRITES, var9}) {
            if (!var5.precompilePipeline(var13).isValid()) {
               return;
            }
         }

         int var36 = var1.field_1482;
         int var37 = var1.field_1481;
         ensure(var5, var36, var37);
         CommandEncoder var38 = var5.createCommandEncoder();
         timingFrame = timing && collectTiming();
         GpuQuery var39 = startPart(var38, 0);
         var38.copyTextureToTexture(var2, scene.texture, 0, 0, 0, 0, 0, var36, var37);
         var38.writeToBuffer(uniforms.slice(), uniforms(var36, var37));
         class_12137 var14 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var15 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         RenderPass var16 = begin(var38, "prep", prep, var7, false);

         try {
            var16.bindTexture("SceneSampler", scene.view, var14);
            var16.bindTexture("DepthSampler", var4, var14);
            if (var6 != null) {
               var16.bindTexture("HandMaskSampler", var6, var14);
            }

            var16.draw(0, 3);
         } catch (Throwable var35) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var27) {
                  var35.addSuppressed(var27);
               }
            }

            throw var35;
         }

         if (var16 != null) {
            var16.close();
         }

         var16 = begin(var38, "half grid", half, HALF, false);

         try {
            var16.bindTexture("PrepSampler", prep.view, var14);
            var16.draw(0, 3);
         } catch (Throwable var32) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var26) {
                  var32.addSuppressed(var26);
               }
            }

            throw var32;
         }

         if (var16 != null) {
            var16.close();
         }

         var16 = begin(var38, "tiles", tiles, TILES, false);

         try {
            var16.bindTexture("PrepSampler", prep.view, var14);
            var16.draw(0, 3);
         } catch (Throwable var31) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var25) {
                  var31.addSuppressed(var25);
               }
            }

            throw var31;
         }

         if (var16 != null) {
            var16.close();
         }

         var16 = begin(var38, "reach", dilated, DILATE, false);

         try {
            var16.bindTexture("TileSampler", tiles.view, var14);
            var16.draw(0, 3);
         } catch (Throwable var30) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var24) {
                  var30.addSuppressed(var24);
               }
            }

            throw var30;
         }

         if (var16 != null) {
            var16.close();
         }

         var39 = nextPart(var38, var39, 1);
         var16 = begin(var38, "gather", gather, GATHER, false);

         try {
            var16.bindTexture("PrepSampler", prep.view, var15);
            var16.bindTexture("HalfSampler", half.view, var15);
            var16.bindTexture("TileSampler", dilated.view, var14);
            var16.draw(0, 3);
         } catch (Throwable var29) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var23) {
                  var29.addSuppressed(var23);
               }
            }

            throw var29;
         }

         if (var16 != null) {
            var16.close();
         }

         var39 = nextPart(var38, var39, 2);
         boolean var47 = p.highlights > 0.005F;
         if (var47) {
            RenderPass var17 = begin(var38, "lights", spots, var8, false);

            try {
               var17.bindTexture("SceneSampler", scene.view, var14);
               var17.bindTexture("PrepSampler", prep.view, var15);
               var17.bindTexture("DepthSampler", var4, var14);
               if (var6 != null) {
                  var17.bindTexture("HandMaskSampler", var6, var14);
               }

               var17.draw(0, 3);
            } catch (Throwable var34) {
               if (var17 != null) {
                  try {
                     var17.close();
                  } catch (Throwable var22) {
                     var34.addSuppressed(var22);
                  }
               }

               throw var34;
            }

            if (var17 != null) {
               var17.close();
            }
         }

         RenderPass var48 = begin(var38, "discs", sprites, SPRITES, true);

         try {
            if (var47) {
               var48.bindTexture("SpotSampler", spots.view, var14);
               var48.bindTexture("SceneSampler", scene.view, var14);
               var48.bindTexture("PrepSampler", prep.view, var14);
               var48.bindTexture("GatherSampler", gather.view, var14);
               var48.draw(0, spots.width * spots.height * 6);
            }
         } catch (Throwable var28) {
            if (var48 != null) {
               try {
                  var48.close();
               } catch (Throwable var21) {
                  var28.addSuppressed(var21);
               }
            }

            throw var28;
         }

         if (var48 != null) {
            var48.close();
         }

         var39 = nextPart(var38, var39, 3);
         var48 = var38.createRenderPass(() -> "uwu client bokeh", var3, OptionalInt.empty());

         try {
            var48.setPipeline(var9);
            RenderSystem.bindDefaultUniforms(var48);
            var48.setUniform("UwuClientBokeh", uniforms);
            var48.bindTexture("SceneSampler", scene.view, var14);
            var48.bindTexture("DepthSampler", var4, var14);
            var48.bindTexture("PrepSampler", prep.view, var14);
            var48.bindTexture("GatherSampler", gather.view, var14);
            var48.bindTexture("SpriteSampler", sprites.view, var15);
            if (var6 != null) {
               var48.bindTexture("HandMaskSampler", var6, var14);
            }

            var48.draw(0, 3);
         } catch (Throwable var33) {
            if (var48 != null) {
               try {
                  var48.close();
               } catch (Throwable var20) {
                  var33.addSuppressed(var20);
               }
            }

            throw var33;
         }

         if (var48 != null) {
            var48.close();
         }

         nextPart(var38, var39, -1);
      }
   }

   private static GpuQuery startPart(CommandEncoder var0, int var1) {
      if (!timingFrame) {
         return null;
      } else {
         GpuQuery var2 = var0.timerQueryBegin();
         pendingQueries[var1] = var2;
         return var2;
      }
   }

   private static GpuQuery nextPart(CommandEncoder var0, GpuQuery var1, int var2) {
      if (var1 != null) {
         var0.timerQueryEnd(var1);
      }

      return var2 < 0 ? null : startPart(var0, var2);
   }

   private static RenderPass begin(CommandEncoder var0, String var1, s.c var2, RenderPipeline var3, boolean var4) {
      RenderPass var5 = var0.createRenderPass(() -> "uwu client bokeh " + var1, var2.view, var4 ? OptionalInt.of(0) : OptionalInt.empty());
      var5.setPipeline(var3);
      RenderSystem.bindDefaultUniforms(var5);
      var5.setUniform("UwuClientBokeh", uniforms);
      return var5;
   }

   private static ByteBuffer uniforms(int var0, int var1) {
      float var2 = p.presenceCurve();
      float var3 = u.maxBlur(var1);
      float var4 = p.dioptre;
      float var5 = u.autoScale(p.blur, var1, p.focal);
      float var6 = u.distanceBlur(p.blur, var1) / Math.max(var4, 0.001953125F);
      float var7 = var5 + (var6 - var5) * p.distanceMode;
      float var8 = p.band * 0.5F;
      Std140Builder var9 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(p.inverse)
         .putVec4(var0, var1, factor, (float)(p.clock % 3600.0))
         .putVec4(prep.width, prep.height, spots.width, spots.height)
         .putVec4(p.forward.x, p.forward.y, p.forward.z, var4)
         .putVec4(var7, var3, p.nearBlur, p.tilt)
         .putVec4(0.5F, var8, 0.1F + var8 * 0.6F, u.tiltBlur(p.blur, var1))
         .putVec4(p.shapeFrom, p.shapeTo, p.shapeFrom == p.shapeTo ? 0.0F : smooth(p.shapeMix), p.swirl)
         .putVec4(p.highlights, p.fringe, var2, p.debugView);
      return var9.get();
   }

   private static float smooth(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static void ensure(GpuDevice var0, int var1, int var2) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client bokeh", 136, 176L);
         staging = MemoryUtil.memAlloc(176);
      }

      if (scene == null || width != var1 || height != var2) {
         release();
         factor = u.gridFactor(var2);
         int var3 = (var1 + factor - 1) / factor;
         int var4 = (var2 + factor - 1) / factor;
         int var5 = (var3 + 7) / 8;
         int var6 = (var4 + 7) / 8;
         int var7 = (var3 + 1) / 2;
         int var8 = (var4 + 1) / 2;
         scene = new s.c(var0, "scene", var1, var2, false);
         prep = new s.c(var0, "grid", var3, var4, true);
         half = new s.c(var0, "half grid", var7, var8, true);
         tiles = new s.c(var0, "tiles", var5, var6, true);
         dilated = new s.c(var0, "reach", var5, var6, true);
         gather = new s.c(var0, "blur", var3, var4, true);
         spots = new s.c(var0, "lights", var7, var8, true);
         sprites = new s.c(var0, "discs", var3, var4, true);
         width = var1;
         height = var2;
      }
   }

   private static void release() {
      for (s.c var3 : new s.c[]{scene, prep, half, tiles, dilated, gather, spots, sprites}) {
         if (var3 != null) {
            var3.close();
         }
      }

      sprites = null;
      spots = null;
      gather = null;
      dilated = null;
      tiles = null;
      half = null;
      prep = null;
      scene = null;
   }

   private static boolean collectTiming() {
      for (GpuQuery var3 : pendingQueries) {
         if (var3 != null && var3.getValue().isEmpty()) {
            return false;
         }
      }

      boolean var5 = false;

      for (int var6 = 0; var6 < PARTS.length; var6++) {
         GpuQuery var8 = pendingQueries[var6];
         if (var8 != null) {
            timingMillis[var6] = timingMillis[var6] + var8.getValue().getAsLong() / 1000000.0;
            var8.close();
            pendingQueries[var6] = null;
            var5 = true;
         }
      }

      if (var5 && ++timingFrames == 240) {
         StringBuilder var7 = new StringBuilder();
         double var9 = 0.0;

         for (int var4 = 0; var4 < PARTS.length; var4++) {
            var9 += timingMillis[var4];
            var7.append(var4 == 0 ? "" : ", ").append(PARTS[var4]).append(' ').append(String.format(Locale.ROOT, "%.3f", timingMillis[var4] / timingFrames));
         }

         qo.LOGGER
            .info(
               "uwu client bokeh: {} ms GPU per frame at {}x{} (grid 1/{}): {}",
               new Object[]{String.format(Locale.ROOT, "%.3f", var9 / timingFrames), width, height, factor, var7}
            );
         Arrays.fill(timingMillis, 0.0);
         timingFrames = 0;
      }

      return true;
   }

private static final class c {
      final GpuTexture texture;
      final GpuTextureView view;
      final int width;
      final int height;

      c(GpuDevice var1, String var2, int var3, int var4, boolean var5) {
         int var6 = 4 | (var5 ? 8 : 1);
         this.texture = var1.createTexture(() -> "uwu client bokeh " + var2, var6, TextureFormat.RGBA8, var3, var4, 1, 1);
         this.view = var1.createTextureView(this.texture);
         this.width = var3;
         this.height = var4;
      }

      void close() {
         this.view.close();
         this.texture.close();
      }

}
}
