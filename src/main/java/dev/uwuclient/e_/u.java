package dev.uwuclient.e_;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1011;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.lwjgl.system.MemoryUtil;

public final class u {
   public static final float HEIGHT = 214.0F;
   private static final float TOP = 51.0F;
   private static final float BOTTOM = 8.0F;
   private static final String[] LAYOUT = new String[]{
      "..............................CCC...",
      "...OOO.......................CCCCC..",
      "..OOOOO......................CCCCC..",
      "..OOOOO.......................CKC...",
      "...OLO..........g..............K....",
      "....L......GGGGGGt.............K..a.",
      ".g..L.p..GGDDDDDDGG.c.....GGGGGGGGGG",
      "GGGGGGGGGDDDDDDDDDDGGGWWWWDDDDDDDDDD",
      "DDDDDDDDDDDSDDDDDDDDDDDDDDDDSDDDDDDD",
      "DDDSDDDDSSSSSDDDDDSSSSSSSSSSSDDDDDDD"
   };
   private static final int COLS = 36;
   private static final int ROWS = 10;
   private static final float POND_FROM = 21.45F;
   private static final float POND_TO = 26.55F;
   private static final float HOP = 2.0F;
   private static final float SPEED = 3.1F;
   private static final float STEP = 0.6F;
   private static final float LOOP = 14.0F;
   private static final float START_X = -1.5F;
   private static final int MAX_BLOOMS = 80;
   private static final int UBO_SIZE = 2672;
   private static final int LILAC = -4222985;
   private static final int GRASS = -8798118;
   private static final int FOLIAGE = -10899920;
   private static final int WATER = -12618012;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/chroma_preview"))
      .withVertexShader(qo.id("core/chroma"))
      .withFragmentShader(qo.id("core/chroma_preview"))
      .withUniform("UwuClientChromaPreview", class_10789.field_60031)
      .withSampler("SceneSampler")
      .withoutBlend()
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static class_6367 target;
   private static GpuTexture scene;
   private static GpuTextureView sceneView;
   private static boolean sceneFailed;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private final e module;
   private final Object hoverKey = new Object();
   private final List<u.g> blooms = new ArrayList<>();
   private float time = 6.4F;
   private float lastStep = Float.NaN;
   private boolean landed;
   private float x;
   private float y;
   private float w;
   private float sx;
   private float sy;
   private float sw;
   private float sh;
   private float u0;
   private float v0;
   private float u1;
   private float v1;
   private boolean interactive;

   public u(e var1) {
      this.module = var1;
      this.replay(this.time);
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Walk, and colour follows", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "The world waits in grey until you pass by", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      this.sx = var2;
      this.sy = var3 + 51.0F;
      this.sw = var4;
      this.sh = 155.0F;
      boolean var7 = this.interactive && var1.hover(this.hoverKey, this.sx, this.sy, this.sw, this.sh, s.a.HAND);
      this.fit();
      this.advance(Math.min(var1.dt, 0.1F));
      var6.roundRect(this.sx, this.sy, this.sw, this.sh, 12.0F, B0.m32(-15067866));
      this.draw(var6);
      this.drop(var6);
      var6.roundRectOutline(this.sx, this.sy, this.sw, this.sh, 12.0F, 1.0F, v.withAlpha(B0.m32(-4222985), var7 ? 0.4F : 0.18F));
      float var8 = var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, "CLICK TO SPLASH", 8.5F);
      var6.roundRect(this.sx + 9.0F, this.sy + 8.0F, var8 + 12.0F, 17.0F, 8.5F, v.withAlpha(B0.m32(-15593956), var7 ? 0.62F : 0.46F));
      var6.text(
         dev.uwuclient.er.o.y.MEDIUM, "CLICK TO SPLASH", this.sx + 15.0F, this.sy + 12.0F, 8.5F, var7 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2
      );
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.sx) && !(var1 >= this.sx + this.sw) && !(var2 < this.sy) && !(var2 >= this.sy + this.sh)) {
         float var4 = (this.u0 + (var1 - this.sx) / this.sw * (this.u1 - this.u0)) * 36.0F;
         float var5 = (this.v0 + (var2 - this.sy) / this.sh * (this.v1 - this.v0)) * 10.0F;
         this.splash(var4, var5, this.radius() * 1.3F, this.time);
         B0.m37(h.CLICK);
         return true;
      } else {
         return false;
      }
   }

   private void fit() {
      float var1 = 3.6F;
      float var2 = this.sw / this.sh;
      if (var2 >= var1) {
         float var3 = 36.0F / var2;
         this.u0 = 0.0F;
         this.u1 = 1.0F;
         this.v1 = 1.0F;
         this.v0 = 1.0F - var3 / 10.0F;
      } else {
         float var4 = 10.0F * var2;
         this.v0 = 0.0F;
         this.v1 = 1.0F;
         this.u0 = (1.0F - var4 / 36.0F) * 0.5F;
         this.u1 = this.u0 + var4 / 36.0F;
      }
   }

   private float radius() {
      return 1.2F + this.module.brush.floatValue() * 0.22F;
   }

   private float keep() {
      return switch (this.module.memory.index()) {
         case 0 -> 2.4F;
         case 1 -> 3.8F;
         case 2 -> 5.5F;
         default -> 14.0F;
      };
   }

   private void advance(float var1) {
      float var2 = this.time;
      this.time += var1;
      if (this.time >= 14.0F) {
         this.time -= 14.0F;
         this.blooms.clear();
         this.lastStep = Float.NaN;
         this.landed = false;
         var2 = 0.0F;
      }

      this.walk(var2, this.time);
      float var3 = this.keep();
      float var4 = this.time;
      this.blooms.removeIf(var2x -> var4 - var2x.born > var3 + 1.4F);
   }

   private void walk(float var1, float var2) {
      float var3 = this.radius();
      float var4 = -1.5F + 3.1F * var1;
      float var5 = -1.5F + 3.1F * var2;
      if (Float.isNaN(this.lastStep)) {
         this.lastStep = var4 - 0.6F;
      }

      for (float var6 = this.lastStep + 0.6F; var6 <= var5; var6 += 0.6F) {
         this.lastStep = var6;
         float var7 = var1 + (var6 - var4) / 3.1F;
         if (!(var6 > 21.45F) || !(var6 < 26.55F)) {
            if (var6 >= 26.55F && !this.landed) {
               this.landed = true;
               this.splash(var6, ground(var6), var3 * 1.35F, var7);
            } else if (var6 > -1.0F && var6 < 37.0F) {
               this.add(new u.g(var6, ground(var6), var3, var7, 0.55F, 0.45F));
            }
         }
      }
   }

   private void replay(float var1) {
      this.blooms.clear();
      this.lastStep = Float.NaN;
      this.landed = false;
      this.walk(0.0F, var1);
      float var2 = this.keep();
      this.blooms.removeIf(var2x -> var1 - var2x.born > var2 + 1.4F);
   }

   private void splash(float var1, float var2, float var3, float var4) {
      this.add(new u.g(var1, var2, var3, var4, 0.32F, 1.0F));
      ThreadLocalRandom var5 = ThreadLocalRandom.current();

      for (int var6 = 0; var6 < 5; var6++) {
         double var7 = var5.nextDouble() * Math.PI * 2.0;
         float var9 = var3 * (1.05F + 0.55F * var5.nextFloat());
         float var10 = var3 * (0.16F + 0.12F * var5.nextFloat());
         float var11 = var4 + 0.05F + 0.14F * var5.nextFloat();
         this.add(new u.g(var1 + (float)Math.cos(var7) * var9, var2 + (float)Math.sin(var7) * var9 * 0.8F, var10, var11, 0.22F, 1.0F));
      }
   }

   private void add(u.g var1) {
      if (this.blooms.size() >= 80) {
         this.blooms.removeFirst();
      }

      this.blooms.add(var1);
   }

   private static float top(int var0) {
      String[] var1 = LAYOUT;
      int var2 = Math.clamp((long)var0, 0, 35);

      for (int var3 = 0; var3 < 10; var3++) {
         char var4 = var1[var3].charAt(var2);
         if (var4 == 'G' || var4 == 'D' || var4 == 'S' || var4 == 'W') {
            return var3;
         }
      }

      return 10.0F;
   }

   private static float ground(float var0) {
      return Math.min(top((int)Math.floor(var0 - 0.3F)), top((int)Math.floor(var0 + 0.3F)));
   }

   private static float dropY(float var0) {
      if (var0 > 21.45F && var0 < 26.55F) {
         float var1 = (var0 - 21.45F) / 5.0999985F;
         float var2 = ground(21.45F);
         float var3 = ground(26.55F);
         return var2 + (var3 - var2) * var1 - 2.0F * (float)Math.sin(Math.PI * var1) - 0.45F;
      } else {
         return ground(var0) - 0.45F - 0.12F * (float)Math.abs(Math.sin(Math.PI * var0 / 0.6F));
      }
   }

   private void draw(w var1) {
      GpuDevice var2 = RenderSystem.getDevice();
      if (this.ensure(var2) && var2.precompilePipeline(PIPELINE).isValid()) {
         float var3 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var4 = Math.max(0.5F, var1.pixelScale() * var3);
         int var5 = Math.max(1, Math.round(this.sw * var4));
         int var6 = Math.max(1, Math.round(this.sh * var4));
         if (target == null) {
            target = new class_6367("uwu client chroma preview", var5, var6, false);
         } else if (target.field_1482 != var5 || target.field_1481 != var6) {
            target.method_1234(var5, var6);
         }

         CommandEncoder var7 = var2.createCommandEncoder();
         var7.writeToBuffer(uniforms.slice(), this.uniforms(var5, var6));
         RenderPass var8 = var7.createRenderPass(() -> "uwu client chroma preview", target.method_71639(), OptionalInt.empty());

         try {
            var8.setPipeline(PIPELINE);
            RenderSystem.bindDefaultUniforms(var8);
            var8.setUniform("UwuClientChromaPreview", uniforms);
            var8.bindTexture("SceneSampler", sceneView, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR));
            var8.draw(0, 3);
         } catch (Throwable var12) {
            if (var8 != null) {
               try {
                  var8.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var8 != null) {
            var8.close();
         }

         var1.image(
            target.method_71639(),
            RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
            true,
            this.sx,
            this.sy,
            this.sw,
            this.sh,
            0.0F,
            1.0F,
            1.0F,
            0.0F,
            12.0F,
            -1
         );
      }
   }

   private ByteBuffer uniforms(int var1, int var2) {
      o var3 = o.of(this.module.tone.get());
      float var4 = (this.u1 - this.u0) * 36.0F / var1;
      Std140Builder var5 = Std140Builder.intoBuffer(staging.clear())
         .putVec4(var1, var2, var4, this.time)
         .putVec4(this.u0, this.v0, this.u1, this.v1)
         .putVec4(36.0F, 10.0F, this.module.hint.floatValue(), 0.0F)
         .putVec4(red(var3.shadow), green(var3.shadow), blue(var3.shadow), 0.0F)
         .putVec4(red(var3.mid), green(var3.mid), blue(var3.mid), 0.0F)
         .putVec4(red(var3.light), green(var3.light), blue(var3.light), 0.0F);
      int var6 = Math.min(this.blooms.size(), 80);
      var5.putIVec4(var6, 0, 0, 0);
      float var7 = this.time;
      float var8 = this.keep();
      float var9 = 1.0F - n.smoothstep(13.0F, 13.9F, var7);

      for (int var10 = 0; var10 < 80; var10++) {
         if (var10 >= var6) {
            var5.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
         } else {
            u.g var11 = this.blooms.get(var10);
            float var12 = var7 - var11.born;
            float var13 = var12 <= 0.0F ? 0.0F : Math.min(var12 / var11.grow, 1.0F);
            float var14 = 1.0F - var13;
            float var15 = var11.radius * (1.0F - var14 * var14 * var14);
            float var16 = (1.0F - n.smoothstep(var8, var8 + 1.3F, var12)) * var9;
            float var17 = var12 < 0.0F ? 0.0F : var11.wet * (1.0F - n.smoothstep(0.25F, 1.6F, var12));
            var5.putVec4(var11.x, var11.y, var15, var16).putVec4(var17, 0.0F, 0.0F, 0.0F);
         }
      }

      return var5.get();
   }

   private void drop(w var1) {
      float var2 = -1.5F + 3.1F * this.time;
      if (!(var2 < -0.8F) && !(var2 > 36.8F)) {
         float var3 = this.sx + (var2 / 36.0F - this.u0) / (this.u1 - this.u0) * this.sw;
         float var4 = this.sy + (dropY(var2) / 10.0F - this.v0) / (this.v1 - this.v0) * this.sh;
         float var5 = this.sw / ((this.u1 - this.u0) * 36.0F);
         float var6 = var5 * 0.26F;
         float var7 = this.sy + (ground(var2) / 10.0F - this.v0) / (this.v1 - this.v0) * this.sh;
         var1.softCircle(var3, var7, var6 * 1.3F, var6, v.withAlpha(-16777216, 0.18F));
         var1.softCircle(var3, var4, var6 * 2.6F, var6 * 2.0F, v.withAlpha(B0.m32(-4222985), 0.45F));
         var1.circle(var3, var4, var6, v.lerp(B0.m32(-4222985), -1, 0.6F));
      }
   }

   private boolean ensure(GpuDevice var1) {
      if (uniforms == null) {
         uniforms = var1.createBuffer(() -> "uwu client chroma preview", 136, 2672L);
         staging = MemoryUtil.memAlloc(2672);
      }

      if (scene != null) {
         return true;
      } else if (sceneFailed) {
         return false;
      } else {
         try {
            class_1011 var2 = landscape();

            boolean var3;
            try {
               scene = var1.createTexture(() -> "uwu client chroma preview landscape", 5, TextureFormat.RGBA8, var2.method_4307(), var2.method_4323(), 1, 1);
               sceneView = var1.createTextureView(scene);
               var1.createCommandEncoder().writeToTexture(scene, var2);
               var3 = true;
            } catch (Throwable var6) {
               if (var2 != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var2 != null) {
               var2.close();
            }

            return var3;
         } catch (Exception var7) {
            sceneFailed = true;
            qo.LOGGER.warn("uwu client could not make Chroma's preview landscape", var7);
            return false;
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static class_1011 landscape() throws Exception {
      class_1011 var0 = new class_1011(576, 160, true);
      class_1011 var1 = block("grass_block_side", 0, false);
      class_1011 var2 = block("grass_block_side_overlay", -8798118, false);
      overlay(var1, var2, 0, 0);
      var2.close();
      class_1011 var3 = block("water_still", -12618012, true);
      class_1011[] var4 = new class_1011[128];
      var4[71] = var1;
      var4[68] = block("dirt", 0, false);
      var4[83] = block("stone", 0, false);
      var4[76] = block("oak_log", 0, false);
      var4[79] = block("oak_leaves", -10899920, false);
      var4[75] = block("cherry_log", 0, false);
      var4[67] = block("cherry_leaves", 0, false);
      var4[87] = var3;
      var4[112] = block("poppy", 0, false);
      var4[100] = block("dandelion", 0, false);
      var4[99] = block("cornflower", 0, false);
      var4[97] = block("allium", 0, false);
      var4[116] = block("pink_tulip", 0, false);
      var4[98] = block("azure_bluet", 0, false);
      var4[103] = block("short_grass", -8798118, false);
      boolean var15 = false /* VF: Semaphore variable */;

      try {
         var15 = true;

         for (int var5 = 0; var5 < 10; var5++) {
            for (int var6 = 0; var6 < 36; var6++) {
               class_1011 var7 = var4[LAYOUT[var5].charAt(var6)];
               if (var7 != null) {
                  overlay(var0, var7, var6 * 16, var5 * 16);
               }
            }
         }

         var15 = false;
      } finally {
         if (var15) {
            class_1011[] var10 = var4;
            int var11 = var4.length;
            int var12 = 0;

            while (true) {
               if (var12 >= var11) {
                  ;
               } else {
                  class_1011 var13 = var10[var12];
                  if (var13 != null) {
                     var13.close();
                  }

                  var12++;
               }
            }
         }
      }

      for (class_1011 var8 : var4) {
         if (var8 != null) {
            var8.close();
         }
      }

      for (int var18 = 0; var18 < var0.method_4323(); var18++) {
         for (int var20 = 0; var20 < var0.method_4307(); var20++) {
            int var22 = var0.method_61940(var20, var18);
            float var23 = (var22 >>> 24) / 255.0F;
            var0.method_61941(
               var20,
               var18,
               var22 & 0xFF000000
                  | Math.round((var22 >> 16 & 0xFF) * var23) << 16
                  | Math.round((var22 >> 8 & 0xFF) * var23) << 8
                  | Math.round((var22 & 0xFF) * var23)
            );
         }
      }

      return var0;
   }

   private static class_1011 block(String var0, int var1, boolean var2) throws Exception {
      class_310 var3 = class_310.method_1551();

      class_1011 var15;
      try (InputStream var4 = var3.method_1478().open(class_2960.method_60656("textures/block/" + var0 + ".png"))) {
         class_1011 var5 = class_1011.method_4309(var4);

         try {
            int var6 = var5.method_4307();
            class_1011 var7 = new class_1011(16, 16, true);

            for (int var8 = 0; var8 < 16; var8++) {
               for (int var9 = 0; var9 < 16; var9++) {
                  int var10 = var5.method_61940(var9 * var6 / 16, var8 * var6 / 16);
                  if (var1 != 0) {
                     var10 = var10 & 0xFF000000
                        | Math.round((var10 >> 16 & 0xFF) * (var1 >> 16 & 0xFF) / 255.0F) << 16
                        | Math.round((var10 >> 8 & 0xFF) * (var1 >> 8 & 0xFF) / 255.0F) << 8
                        | Math.round((var10 & 0xFF) * (var1 & 0xFF) / 255.0F);
                  }

                  var7.method_61941(var9, var8, var2 ? var10 | 0xFF000000 : var10);
               }
            }

            var15 = var7;
         } catch (Throwable var13) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var12) {
                  var13.addSuppressed(var12);
               }
            }

            throw var13;
         }

         if (var5 != null) {
            var5.close();
         }
      }

      return var15;
   }

   private static void overlay(class_1011 var0, class_1011 var1, int var2, int var3) {
      for (int var4 = 0; var4 < 16; var4++) {
         for (int var5 = 0; var5 < 16; var5++) {
            int var6 = var1.method_61940(var5, var4);
            int var7 = var6 >>> 24;
            if (var7 != 0) {
               int var8 = var0.method_61940(var2 + var5, var3 + var4);
               var0.method_61941(
                  var2 + var5,
                  var3 + var4,
                  var7 == 255 ? var6 : v.lerp(var8 | 0xFF000000, var6 | 0xFF000000, var7 / 255.0F) & 16777215 | Math.max(var8 >>> 24, var7) << 24
               );
            }
         }
      }
   }

   private static float red(int var0) {
      return (var0 >>> 16 & 0xFF) / 255.0F;
   }

   private static float green(int var0) {
      return (var0 >>> 8 & 0xFF) / 255.0F;
   }

   private static float blue(int var0) {
      return (var0 & 0xFF) / 255.0F;
   }

   private record g(float x, float y, float radius, float born, float grow, float wet) {
   }
}
