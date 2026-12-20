package dev.uwuclient.packages.client.ez;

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
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.Random;
import net.minecraft.class_10789;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_1011.class_1012;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class u {
   private static final int UBO_SIZE = 352;
   private static final int NOISE = 256;
   private static final int PREP_EVERY = 10;
   private static final double DRIFT_WRAP = 8192.0;
   private static final RenderPipeline PREP_X = fullScreen(
      NativeModuleVault.literal(u.class, "AayA1Z9Dlo4Ff02N4ikf7/Au8nYjn0ZDTy+MYp14SxXmaxOLbInP"),
      NativeModuleVault.literal(u.class, "SI2+J4TE44r3Sg9fEirzPYvXHB0/kCsMZvH0xeMCxY1BNjr5UwPeDA52"),
      NativeModuleVault.literal(u.class, "LptPskROBGpX+/0KQNMm3nJNjNY7WH/l8D3PVO36MRc3ow=="),
      null,
      NativeModuleVault.literal(u.class, "cHm9W4/WMRxjb5fP1jQ0Q1ubPrOT02EQMHcza1/0/gqXZgNThwJGXhlD")
   );
   private static final RenderPipeline PREP_Z = fullScreen(
      NativeModuleVault.literal(u.class, "uA75QzgygGqqo/wrSq5hVy78fR4a6CX6nnuNzq3AcC9vB3iGZg=="),
      NativeModuleVault.literal(u.class, "Nc/xpZbP4y54GGRbRWfglrOII5MwVmwtGxcZHlFMyD50mVHXYCvkE89F"),
      null,
      null,
      NativeModuleVault.literal(u.class, "ounhwAKDGaKCWFMD7ys0ALQObS4oncE0/xSGEGnPgwK18VTwOCyV"),
      NativeModuleVault.literal(u.class, "ygFq0M6aak00SSCAfaxBzUkSLanVwRU7MimjUjGPtz1BHUvbeMWH02BH")
   );
   private static final RenderPipeline MARCH = fullScreen(
      NativeModuleVault.literal(u.class, "7UMKGCZmbGapS+3cDLAZnUWKDIYnW0/VYhNxe6nAHi8K+CVc12c="),
      NativeModuleVault.literal(u.class, "Z7FMUbyGArR4WF1qGpqo5cHyJrDeLKoH1gnup5m5NBBZmOK8myFOAxUGww=="),
      null,
      null,
      NativeModuleVault.literal(u.class, "P+qA9ebjMkUw+gfr5Obto9u6HHK9Pkr5m8gFpV3B/6S/oa7ZGedSEg=="),
      NativeModuleVault.literal(u.class, "+phaC1oOrsj/cp2uz8rT0sT3IHRdqxXR3fLaagn2z+oD9cKNJ/qD66DPAfc="),
      NativeModuleVault.literal(u.class, "DwtmDJPm9sBEjVPndkZwoHxM+reeIE2UchCOPuQ+gRsvWV5THst5"),
      NativeModuleVault.literal(u.class, "0eTD6sjLyBGf1r+/R01/fVkJlMJPQVm/DXaeCbgVowNOECZItdE1Hp2H"),
      NativeModuleVault.literal(u.class, "EiylOvkFU8rtvikbNINz9TuVVRX+/3vO9DHf3ImE7b3L4c88zgr8yQ=="),
      NativeModuleVault.literal(u.class, "TPkZH4MVB0l5W5fJZr4gWhfrPpjDcuCoTy+uvBmcb0z5Xm09/044ag==")
   );
   private static final RenderPipeline BLUR_X = fullScreen(
      NativeModuleVault.literal(u.class, "8tlX8aQCS9vLv0eUyFyjFbP1BpK/QlmntH5rJUoL4+MXp1MFOC3b"),
      NativeModuleVault.literal(u.class, "gWKyywIPjUDxXX39klAbOmByW39LjvrskSvc35bRXsV0Qz6UxWDYCIYy"),
      NativeModuleVault.literal(u.class, "575/mrL5G1Z2b/dOO7XUX4YdrcNKn5HFGFC/F3369it2zg=="),
      null,
      NativeModuleVault.literal(u.class, "GOpY2A+lbA+6IFAzyffj8HJLCRv2bPN14OfK8WDB9WPuUty3/qAnIQ=="),
      NativeModuleVault.literal(u.class, "k7o4ERnzIjGu0yjWb5Avhs2b9h8WZlwEa4pWFINPxa/eMlAMTTb4ug==")
   );
   private static final RenderPipeline BLUR_Z = fullScreen(
      NativeModuleVault.literal(u.class, "EpQ/xrWEkofcIzWKEW3ieQ5b0U5QIz9iHOCQr2ZYcDvfPfQObA=="),
      NativeModuleVault.literal(u.class, "/NbPSlX4PGqQFMfpd9DuzzawahocpIHapJnF8MHCrAPzYWMAWXCv1i9J"),
      null,
      null,
      NativeModuleVault.literal(u.class, "Z5KTW6OxWO2ZVtLym0GB2Y+tARLBMI0zY7baRFvTy0by6eavh7yX5g=="),
      NativeModuleVault.literal(u.class, "fMV3ORJ9eehRDbe9pd39q6eTcLTnoma3EsVkrOexzxQSjS38UAnlnw==")
   );
   private static final RenderPipeline MARCH_LIGHTS = fullScreen(
      NativeModuleVault.literal(u.class, "UvfWKM6tMW1HF5OUf4qolF57GTGdh+iKXSB2iTXqtTAeZoVdf65RAHYg/4u5"),
      NativeModuleVault.literal(u.class, "hWoTxnF0Mo7X/6RIkAqE3ycVSds3douHiBy96rhuAQaKwRLIpwDdY57Lmg=="),
      NativeModuleVault.literal(u.class, "IyOV27NcxP8nW0GRN3abHA3Z2yPsnm17/1j/2Re0E/tdeQ=="),
      null,
      NativeModuleVault.literal(u.class, "4lsOfBI3MVnX2gB41b1a6HCYbJzS+Xtlkjez7U9qksSN7qdf80WJfg=="),
      NativeModuleVault.literal(u.class, "XZ14S7nRgHmZlxQZZ6xBX8/xH6Llq3Vz1DILG+MXRDW4E3YBkdtaOxDj3qk="),
      NativeModuleVault.literal(u.class, "l2T6h32c8J1SOQHtm+AzgF3zi8Vc+YRZWaMYO7qLDiArOsKbqLck"),
      NativeModuleVault.literal(u.class, "KgKH0Sa8hw5aowamIUf7TiLKLVZ2xHpnKIbY8SR5Ds7U1SeCsgE/ZwAj"),
      NativeModuleVault.literal(u.class, "xNrRu9G4xx3dzgplg/YgPeCKqAXQsVl/Q1r4ta+4cps3aD/++sOB1g=="),
      NativeModuleVault.literal(u.class, "By5/qVL5owGWZT+RDzeFfSrljenkqXsCggeaYkqTU8FDfx1gdr1VSQ=="),
      NativeModuleVault.literal(u.class, "+2HTvlVp1noh9JANYodZu9IHgDrELO6rl0wY8As0WKHWhPScr8oG/g==")
   );
   private static final RenderPipeline[] COMPOSITE = new RenderPipeline[8];
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static ByteBuffer region;
   private static ByteBuffer whole;
   private static u.c terrain;
   private static u.c blur;
   private static u.c field;
   private static u.c noise;
   private static u.c smoothed;
   private static u.c soft;
   private static final u.c[] marches = new u.c[2];
   private static int turn;
   private static GpuTexture lightTexture;
   private static GpuTextureView lightView;
   private static ByteBuffer lightBytes;
   private static GpuTexture terrainDepth;
   private static GpuTexture opaqueDepth;
   private static GpuTexture keptDepth;
   private static GpuTextureView terrainDepthView;
   private static GpuTextureView opaqueDepthView;
   private static GpuTextureView keptDepthView;
   private static int width;
   private static int height;
   private static int depthWidth;
   private static int depthHeight;
   private static int prepCountdown;
   private static boolean fieldReady;
   private static final long KEPT_GAP = 250000000L;
   private static final Matrix4f lastViewProj = new Matrix4f();
   private static double lastX;
   private static double lastY;
   private static double lastZ;
   private static long lastDrawn;
   private static boolean marched;
   private static int quarter;
   private static int keptFrames;
   static boolean keep = true;
   private static final String[] PARTS = new String[]{
      NativeModuleVault.literal(u.class, "eopChth9Vd6fOsnoukXwCtU+hebLMvV4ECog6X6+KFex"),
      NativeModuleVault.literal(u.class, "HT7/wQi0FDWB/AkIAvlmJIrJVauHoGi8jNOlurOuqEYh"),
      NativeModuleVault.literal(u.class, "hrYMAk8LpLyfMzp5R+i6jZqfyqBYL6AEJX1AtOiWqMPiJc4/VA==")
   };
   private static boolean timing;
   private static final GpuQuery[] pendingQueries = new GpuQuery[PARTS.length];
   private static final double[] timingMillis = new double[PARTS.length];
   private static final int[] timingCounts = new int[PARTS.length];
   private static int timingFrames;
   private static boolean timingFrame;

   private u() {
   }

   private static RenderPipeline fullScreen(String var0, String var1, String var2, BlendFunction var3, String... var4) {
      Builder var5 = RenderPipeline.builder(new Snippet[0])
         .withLocation(qo.id("pipeline/" + var0))
         .withVertexShader(qo.id("core/mist"))
         .withFragmentShader(qo.id(var1))
         .withUniform("UwuClientMist", class_10789.field_60031)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withCull(false)
         .withVertexFormat(class_290.field_60033, class_5596.field_27379);
      if (var3 != null) {
         var5.withBlend(var3);
      } else {
         var5.withoutBlend();
      }

      for (String var9 : var4) {
         var5.withSampler(var9);
      }

      if (var2 != null) {
         var5.withShaderDefine(var2);
      }

      return var5.build();
   }

   private static RenderPipeline composite(boolean var0, boolean var1, boolean var2) {
      int var3 = (var0 ? 1 : 0) | (var1 ? 2 : 0) | (var2 ? 4 : 0);
      RenderPipeline var4 = COMPOSITE[var3];
      if (var4 == null) {
         Builder var5 = RenderPipeline.builder(new Snippet[0])
            .withLocation(qo.id("pipeline/mist" + (var0 ? "_masked" : "") + (var1 ? "_creatures" : "") + (var2 ? "_lights" : "")))
            .withVertexShader(qo.id("core/mist"))
            .withFragmentShader(qo.id("core/mist"))
            .withUniform("UwuClientMist", class_10789.field_60031)
            .withSampler("DepthSampler")
            .withSampler("MarchSampler")
            .withSampler("TerrainSampler")
            .withSampler("FieldSampler")
            .withSampler("NoiseSampler")
            .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379);
         if (var0) {
            var5.withShaderDefine("MASKED").withSampler("HandMaskSampler");
         }

         if (var1) {
            var5.withShaderDefine("CREATURES").withSampler("TerrainDepthSampler").withSampler("OpaqueDepthSampler");
         }

         if (var2) {
            var5.withShaderDefine("LIGHTS").withSampler("LightSampler");
         }

         var4 = var5.build();
         COMPOSITE[var3] = var4;
      }

      return var4;
   }

   static void setTiming(boolean var0) {
      timing = var0;
      Arrays.fill(timingMillis, 0.0);
      Arrays.fill(timingCounts, 0);
      timingFrames = 0;
   }

   static void keepDepth(boolean var0) {
      class_276 var1 = class_310.method_1551().method_1522();
      GpuTexture var2 = var1.method_30278();
      if (var2 != null) {
         GpuDevice var3 = RenderSystem.getDevice();
         ensureDepth(var3, var1.field_1482, var1.field_1481);
         var3.createCommandEncoder().copyTextureToTexture(var2, var0 ? opaqueDepth : terrainDepth, 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
      }
   }

   static void draw(class_310 var0) {
      class_276 var1 = var0.method_1522();
      GpuTextureView var2 = var1.method_71639();
      GpuTextureView var3 = var1.method_71640();
      if (var2 != null && var3 != null) {
         GpuDevice var4 = RenderSystem.getDevice();
         GpuTextureView var5 = o.shaders ? dev.uwuclient.f.h.draw() : null;
         int var6 = var1.field_1482;
         int var7 = var1.field_1481;
         boolean var8 = o.creatures > 0.001F && o.keptTerrain && o.keptOpaque && terrainDepth != null && depthWidth == var6 && depthHeight == var7;
         boolean var9 = o.lanterns > 0.001F && o.lights.any();
         RenderPipeline var10 = composite(var5 != null, var8, var9);
         RenderPipeline var11 = var9 ? MARCH_LIGHTS : MARCH;

         for (RenderPipeline var15 : new RenderPipeline[]{PREP_X, PREP_Z, var11, BLUR_X, BLUR_Z, var10}) {
            if (!var4.precompilePipeline(var15).isValid()) {
               return;
            }
         }

         ensure(var4, var6, var7);
         CommandEncoder var35 = var4.createCommandEncoder();
         timingFrame = timing && collectTiming();
         int var36 = refresh();
         class_12137 var37 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         class_12137 var38 = RenderSystem.getSamplerCache().method_75297(FilterMode.LINEAR);
         GpuQuery var16 = startPart(var35, 0);
         boolean var17 = upload(var35);
         if (o.lights.takeChanged()) {
            ByteBuffer var18 = lightBytes.clear();
            o.lights.encode(var18);
            var18.clear();
            var35.writeToTexture(lightTexture, var18, class_1012.field_4998, 0, 0, 0, 0, 528, 264);
         }

         var35.writeToBuffer(uniforms.slice(), uniforms(var6, var7, var8, var36));
         if (var17 || !fieldReady || --prepCountdown <= 0) {
            prepCountdown = 10;
            fieldReady = true;
            RenderPass var41 = begin(var35, "blur", blur, PREP_X);

            try {
               var41.bindTexture("TerrainSampler", terrain.view, var37);
               var41.draw(0, 3);
            } catch (Throwable var32) {
               if (var41 != null) {
                  try {
                     var41.close();
                  } catch (Throwable var28) {
                     var32.addSuppressed(var28);
                  }
               }

               throw var32;
            }

            if (var41 != null) {
               var41.close();
            }

            var41 = begin(var35, "field", field, PREP_Z);

            try {
               var41.bindTexture("BlurSampler", blur.view, var37);
               var41.bindTexture("TerrainSampler", terrain.view, var38);
               var41.draw(0, 3);
            } catch (Throwable var31) {
               if (var41 != null) {
                  try {
                     var41.close();
                  } catch (Throwable var27) {
                     var31.addSuppressed(var27);
                  }
               }

               throw var31;
            }

            if (var41 != null) {
               var41.close();
            }
         }

         var16 = nextPart(var35, var16, 1);
         class_12137 var43 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
         turn ^= 1;
         u.c var19 = marches[turn];
         RenderPass var20 = begin(var35, "march", var19, var11);

         try {
            var20.bindTexture("DepthSampler", var3, var37);
            var20.bindTexture("KeptDepthSampler", keptDepthView, var37);
            var20.bindTexture("KeptSampler", marches[turn ^ 1].view, var37);
            var20.bindTexture("TerrainSampler", terrain.view, var38);
            var20.bindTexture("FieldSampler", field.view, var38);
            var20.bindTexture("NoiseSampler", noise.view, var38);
            if (var9) {
               var20.bindTexture("LightSampler", lightView, var43);
            }

            var20.draw(0, 3);
         } catch (Throwable var34) {
            if (var20 != null) {
               try {
                  var20.close();
               } catch (Throwable var26) {
                  var34.addSuppressed(var26);
               }
            }

            throw var34;
         }

         if (var20 != null) {
            var20.close();
         }

         var35.copyTextureToTexture(var1.method_30278(), keptDepth, 0, 0, 0, 0, 0, var6, var7);
         var20 = begin(var35, "smooth x", smoothed, BLUR_X);

         try {
            var20.bindTexture("DepthSampler", var3, var37);
            var20.bindTexture("MarchSampler", var19.view, var37);
            var20.draw(0, 3);
         } catch (Throwable var30) {
            if (var20 != null) {
               try {
                  var20.close();
               } catch (Throwable var25) {
                  var30.addSuppressed(var25);
               }
            }

            throw var30;
         }

         if (var20 != null) {
            var20.close();
         }

         var20 = begin(var35, "smooth z", soft, BLUR_Z);

         try {
            var20.bindTexture("DepthSampler", var3, var37);
            var20.bindTexture("MarchSampler", smoothed.view, var37);
            var20.draw(0, 3);
         } catch (Throwable var29) {
            if (var20 != null) {
               try {
                  var20.close();
               } catch (Throwable var24) {
                  var29.addSuppressed(var24);
               }
            }

            throw var29;
         }

         if (var20 != null) {
            var20.close();
         }

         var16 = nextPart(var35, var16, 2);
         var20 = var35.createRenderPass(() -> "uwu client mist", var2, OptionalInt.empty());

         try {
            var20.setPipeline(var10);
            RenderSystem.bindDefaultUniforms(var20);
            var20.setUniform("UwuClientMist", uniforms);
            var20.bindTexture("DepthSampler", var3, var37);
            var20.bindTexture("MarchSampler", soft.view, var37);
            var20.bindTexture("TerrainSampler", terrain.view, var38);
            var20.bindTexture("FieldSampler", field.view, var38);
            var20.bindTexture("NoiseSampler", noise.view, var38);
            if (var8) {
               var20.bindTexture("TerrainDepthSampler", terrainDepthView, var37);
               var20.bindTexture("OpaqueDepthSampler", opaqueDepthView, var37);
            }

            if (var9) {
               var20.bindTexture("LightSampler", lightView, var43);
            }

            if (var5 != null) {
               var20.bindTexture("HandMaskSampler", var5, var37);
            }

            var20.draw(0, 3);
         } catch (Throwable var33) {
            if (var20 != null) {
               try {
                  var20.close();
               } catch (Throwable var23) {
                  var33.addSuppressed(var23);
               }
            }

            throw var33;
         }

         if (var20 != null) {
            var20.close();
         }

         nextPart(var35, var16, -1);
      }
   }

   private static boolean upload(CommandEncoder var0) {
      h var1 = o.terrain;
      if (var1.allDirty()) {
         ByteBuffer var6 = whole.clear();

         for (int var7 = 0; var7 < 512; var7++) {
            var1.encodeRow(var7 * 512, 512, var6);
         }

         var6.clear();
         var0.writeToTexture(terrain.texture, var6, class_1012.field_4997, 0, 0, 0, 0, 512, 512);
         var1.uploaded();
         return true;
      } else {
         int var2 = var1.dirtyCount();

         for (int var3 = 0; var3 < var2; var3++) {
            int var4 = var1.dirty(var3);
            ByteBuffer var5 = region.clear();
            var1.encode(var4, var5);
            var5.clear();
            var0.writeToTexture(terrain.texture, var5, class_1012.field_4997, 0, 0, var4 % 32 * 16, var4 / 32 * 16, 16, 16);
         }

         var1.uploaded();
         return var2 > 0;
      }
   }

   private static RenderPass begin(CommandEncoder var0, String var1, u.c var2, RenderPipeline var3) {
      RenderPass var4 = var0.createRenderPass(() -> "uwu client mist " + var1, var2.view, OptionalInt.empty());
      var4.setPipeline(var3);
      RenderSystem.bindDefaultUniforms(var4);
      var4.setUniform("UwuClientMist", uniforms);
      return var4;
   }

   private static int refresh() {
      long var0 = System.nanoTime();
      boolean var2 = keep && marched && var0 - lastDrawn < 250000000L;
      lastDrawn = var0;
      if (!var2) {
         marched = true;
         return -1;
      } else {
         keptFrames++;
         quarter = quarter + 1 & 3;
         return quarter;
      }
   }

   static int keptFrames() {
      return keptFrames;
   }

   private static ByteBuffer uniforms(int var0, int var1, boolean var2, int var3) {
      short var4 = 512;
      float var5 = (float)(o.camX - Math.floor(o.camX / var4) * var4);
      float var6 = (float)(o.camZ - Math.floor(o.camZ / var4) * var4);
      double var7 = o.camX + o.windX;
      double var9 = o.camZ + o.windZ;
      float var11 = (float)(var7 - Math.floor(var7 / 8192.0) * 8192.0);
      float var12 = (float)(var9 - Math.floor(var9 / 8192.0) * 8192.0);
      float var13 = Math.max(o.height, 1.0F);
      Std140Builder var14 = Std140Builder.intoBuffer(staging.clear())
         .putMat4f(o.inverse)
         .putVec4(var0, var1, (var0 + 1) / 2, (var1 + 1) / 2)
         .putVec4(var5, (float)o.camY, var6, o.terrain.base())
         .putVec4(var11, (float)o.camY, var12, (float)o.rise)
         .putVec4(o.sigma(), 1.0F / var13, o.tune[2], 1.0F / (var13 * o.tune[3]))
         .putVec4(o.clearRadius(), o.skyReach(), o.terrain.regionalGround(), o.presence)
         .putVec4(o.near, o.far, o.shaders ? 1.0F : 0.0F, o.debug)
         .putVec4(o.ambient[0], o.ambient[1], o.ambient[2], o.tune[7] * o.beams)
         .putVec4(o.light[0], o.light[1], o.light[2], o.glow)
         .putVec4(o.lightDir.x, o.lightDir.y, o.lightDir.z, o.beams)
         .putVec4(o.lantern[0] * o.lanterns, o.lantern[1] * o.lanterns, o.lantern[2] * o.lanterns, 0.0F)
         .putVec4(var3, 0.0F, 0.0F, 0.0F)
         .putVec4(o.creatures, var2 ? 1.0F : 0.0F, o.tune[5], o.tune[6])
         .putMat4f(lastViewProj)
         .putVec4((float)(o.camX - lastX), (float)(o.camY - lastY), (float)(o.camZ - lastZ), 0.0F);
      lastViewProj.set(o.viewProj);
      lastX = o.camX;
      lastY = o.camY;
      lastZ = o.camZ;
      return var14.get();
   }

   private static void ensure(GpuDevice var0, int var1, int var2) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client mist", 136, 352L);
         staging = MemoryUtil.memAlloc(352);
         region = MemoryUtil.memAlloc(1024);
         whole = MemoryUtil.memAlloc(1048576);
         terrain = new u.c(var0, "terrain", 512, 512, false);
         blur = new u.c(var0, "blur", 512, 512, true);
         field = new u.c(var0, "field", 512, 512, true);
         noise = new u.c(var0, "noise", 256, 256, false);
         lightTexture = var0.createTexture(() -> "uwu client mist lights", 5, TextureFormat.RED8, 528, 264, 1, 1);
         lightView = var0.createTextureView(lightTexture);
         lightBytes = MemoryUtil.memAlloc(139392);
         var0.createCommandEncoder().writeToTexture(noise.texture, noiseTexels(), class_1012.field_4997, 0, 0, 0, 0, 256, 256);
         o.terrain.forget();
         o.lights.forget();
         fieldReady = false;
      }

      int var3 = (var1 + 1) / 2;
      int var4 = (var2 + 1) / 2;
      if (soft == null || width != var1 || height != var2) {
         if (soft != null) {
            marches[0].close();
            marches[1].close();
            smoothed.close();
            soft.close();
            keptDepthView.close();
            keptDepth.close();
         }

         marches[0] = new u.c(var0, "march", var3, var4, true);
         marches[1] = new u.c(var0, "last march", var3, var4, true);
         smoothed = new u.c(var0, "smoothed", var3, var4, true);
         soft = new u.c(var0, "soft", var3, var4, true);
         keptDepth = var0.createTexture(() -> "uwu client mist kept depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         keptDepthView = var0.createTextureView(keptDepth);
         width = var1;
         height = var2;
         marched = false;
      }
   }

   private static void ensureDepth(GpuDevice var0, int var1, int var2) {
      if (terrainDepth == null || depthWidth != var1 || depthHeight != var2) {
         if (terrainDepth != null) {
            terrainDepthView.close();
            terrainDepth.close();
            opaqueDepthView.close();
            opaqueDepth.close();
         }

         terrainDepth = var0.createTexture(() -> "uwu client mist terrain depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         terrainDepthView = var0.createTextureView(terrainDepth);
         opaqueDepth = var0.createTexture(() -> "uwu client mist opaque depth", 5, TextureFormat.DEPTH32, var1, var2, 1, 1);
         opaqueDepthView = var0.createTextureView(opaqueDepth);
         depthWidth = var1;
         depthHeight = var2;
      }
   }

   static ByteBuffer noiseTexels() {
      Random var0 = new Random(1835627380L);
      byte[] var1 = new byte[65536];
      byte[] var2 = new byte[65536];
      var0.nextBytes(var1);
      var0.nextBytes(var2);
      ByteBuffer var3 = MemoryUtil.memAlloc(262144);

      for (int var4 = 0; var4 < 256; var4++) {
         for (int var5 = 0; var5 < 256; var5++) {
            int var6 = var4 * 256 + var5;
            int var7 = (var4 + 17 & 0xFF) * 256 + (var5 + 37 & 0xFF);
            var3.put(var1[var6]).put(var1[var7]).put(var2[var6]).put(var2[var7]);
         }
      }

      var3.clear();
      return var3;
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

   private static boolean collectTiming() {
      for (GpuQuery var3 : pendingQueries) {
         if (var3 != null && var3.getValue().isEmpty()) {
            return false;
         }
      }

      boolean var7 = false;

      for (int var8 = 0; var8 < PARTS.length; var8++) {
         GpuQuery var10 = pendingQueries[var8];
         if (var10 != null) {
            timingMillis[var8] = timingMillis[var8] + var10.getValue().getAsLong() / 1000000.0;
            timingCounts[var8]++;
            var10.close();
            pendingQueries[var8] = null;
            var7 = true;
         }
      }

      if (var7 && ++timingFrames == 240) {
         StringBuilder var9 = new StringBuilder();
         double var11 = 0.0;

         for (int var4 = 0; var4 < PARTS.length; var4++) {
            double var5 = timingMillis[var4] / Math.max(timingCounts[var4], 1);
            var11 += var5;
            var9.append(var4 == 0 ? "" : ", ").append(PARTS[var4]).append(' ').append(String.format(Locale.ROOT, "%.3f", var5));
         }

         qo.LOGGER.info("uwu client mist: {} ms GPU per frame at {}x{}: {}", new Object[]{String.format(Locale.ROOT, "%.3f", var11), width, height, var9});
         Arrays.fill(timingMillis, 0.0);
         Arrays.fill(timingCounts, 0);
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
         this.texture = var1.createTexture(() -> "uwu client mist " + var2, var6, TextureFormat.RGBA8, var3, var4, 1, 1);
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
