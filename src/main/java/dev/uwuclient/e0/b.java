package dev.uwuclient.e0;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.class_10789;
import net.minecraft.class_290;
import net.minecraft.class_6367;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.system.MemoryUtil;

public final class b {
   public static final float HEIGHT = 236.0F;
   private static final float TILE_Y = 44.0F;
   private static final float TILE_H = 166.0F;
   private static final float SCENE_H = 140.0F;
   private static final float GAP = 8.0F;
   private static final int LILAC = -4222985;
   private static final String[] STYLES = new String[]{"Stardust", "Glow"};
   private static final String[] LINES = new String[]{
      "A mote of light in every lit block, brighter where the light comes from", "The light of the open blocks as one soft glow"
   };
   static final int CAVE_W = 21;
   static final int CAVE_D = 15;
   static final int CAVE_H = 4;
   private static final int LANTERN_X = 10;
   private static final int LANTERN_Z = 7;
   private static final int LANTERN_LIGHT = 15;
   private static final RenderPipeline BACKDROP = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id("pipeline/light_debug_preview"))
      .withVertexShader(qo.id("core/light_debug_composite"))
      .withFragmentShader(qo.id("core/light_debug_preview"))
      .withUniform("UwuClientLightDebug", class_10789.field_60031)
      .withoutBlend()
      .withDepthWrite(true)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final class_6367[] TARGETS = new class_6367[STYLES.length];
   private static final k[] RENDERERS = new k[]{new k("preview stardust"), new k("preview glow")};
   private static final GpuBuffer[] BACKDROP_UNIFORMS = new GpuBuffer[STYLES.length];
   private static final m FRAME = new m();
   private static int caveMotes;
   private static final boolean[] UPLOADED = new boolean[STYLES.length];
   private static String lastError;
   private final o module;
   private final z[] hovers = new z[STYLES.length];
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;

   public b(o var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = z.smooth(0.0F);
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      this.time = this.time + Math.min(var1.dt, 0.1F);
      w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a style", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "A cave lit by a lantern in each, in your colours and look", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = this.tileWidth();
      int var8 = this.module.style.index();

      for (int var9 = 0; var9 < STYLES.length; var9++) {
         float var10 = var2 + var9 * (var7 + 8.0F);
         float var11 = var3 + 44.0F;
         boolean var12 = this.interactive && var1.hover(this.hovers[var9], var10, var11, var7, 166.0F, s.a.HAND);
         float var13 = this.hovers[var9].target(var12 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         boolean var14 = var9 == var8;
         var6.roundRect(var10, var11, var7, 166.0F, 10.0F, v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var14 ? 0.1F : 0.025F) + var13 * 0.04F));
         float var15 = var10 + 3.0F;
         float var16 = var11 + 3.0F;
         float var17 = var7 - 6.0F;
         float var18 = 137.0F;
         var6.pushClip(var15, var16, var17, var18, 8.0F);
         this.scene(var6, var15, var16, var17, var18, var9);
         var6.popClip();
         var6.roundRectOutline(var10, var11, var7, 166.0F, 10.0F, var14 ? 1.3F : 1.0F, v.withAlpha(B0.m32(-4222985), var14 ? 0.7F : 0.12F + var13 * 0.2F));
         if (var14) {
            var6.circle(var10 + var7 - 13.0F, var11 + 13.0F, 6.0F, B0.m32(-552595943));
            var6.icon("check", var10 + var7 - 13.0F, var11 + 13.0F, 9.0F, B0.m32(-4222985));
         }

         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            STYLES[var9],
            var10 + var7 / 2.0F,
            var11 + 140.0F + 13.0F,
            11.5F,
            var14 ? B0.m32(-4222985) : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var6.circle(var2 + 3.0F, var3 + 236.0F - 12.0F, 2.5F, B0.m32(-4222985));
      var6.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         LINES[Math.clamp((long)var8, 0, LINES.length - 1)],
         var2 + 14.0F,
         var3 + 236.0F - 12.0F,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private float tileWidth() {
      return (this.w - 8.0F * (STYLES.length - 1)) / STYLES.length;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         float var4 = this.tileWidth();

         for (int var5 = 0; var5 < STYLES.length; var5++) {
            float var6 = this.x + var5 * (var4 + 8.0F);
            float var7 = this.y + 44.0F;
            if (var1 >= var6 && var1 < var6 + var4 && var2 >= var7 && var2 < var7 + 166.0F) {
               if (this.module.style.index() != var5) {
                  this.module.style.select(var5);
                  B0.m37(h.SELECT);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void scene(w var1, float var2, float var3, float var4, float var5, int var6) {
      try {
         GpuDevice var7 = RenderSystem.getDevice();
         if (!var7.precompilePipeline(BACKDROP).isValid() || !k.ready()) {
            return;
         }

         float var8 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var9 = Math.max(0.5F, var1.pixelScale() * var8);
         int var10 = Math.max(1, Math.round(var4 * var9));
         int var11 = Math.max(1, Math.round(var5 * var9));
         class_6367 var12 = TARGETS[var6];
         if (var12 == null) {
            var12 = new class_6367("uwu client light debug preview " + STYLES[var6], var10, var11, true);
            TARGETS[var6] = var12;
         } else if (var12.field_1482 != var10 || var12.field_1481 != var11) {
            var12.method_1234(var10, var11);
         }

         if (!UPLOADED[var6]) {
            ByteBuffer var13 = caveMotes();
            RENDERERS[var6].uploadTiles(var13);
            MemoryUtil.memFree(var13);
            UPLOADED[var6] = true;
         }

         ByteBuffer var22 = this.frame(var10, var11, var6 == 1);
         GpuBuffer var14 = BACKDROP_UNIFORMS[var6];
         if (var14 == null) {
            var14 = var7.createBuffer(() -> "uwu client light debug preview", 136, 480L);
            BACKDROP_UNIFORMS[var6] = var14;
         }

         CommandEncoder var15 = var7.createCommandEncoder();
         var15.writeToBuffer(var14.slice(), var22.duplicate());
         RenderPass var16 = var15.createRenderPass(
            () -> "uwu client light debug preview", var12.method_71639(), OptionalInt.of(-16777216), var12.method_71640(), OptionalDouble.of(1.0)
         );

         try {
            var16.setPipeline(BACKDROP);
            var16.setUniform("UwuClientLightDebug", var14);
            var16.draw(0, 6);
         } catch (Throwable var20) {
            if (var16 != null) {
               try {
                  var16.close();
               } catch (Throwable var19) {
                  var20.addSuppressed(var19);
               }
            }

            throw var20;
         }

         if (var16 != null) {
            var16.close();
         }

         RENDERERS[var6].draw(caveMotes, var22, var6 == 0, var12.method_71639(), var12.method_71640(), null, null);
         var1.image(
            var12.method_71639(),
            RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
            true,
            var2,
            var3,
            var4,
            var5,
            0.0F,
            1.0F,
            1.0F,
            0.0F,
            0.0F,
            -1
         );
      } catch (RuntimeException var21) {
         if (!var21.toString().equals(lastError)) {
            qo.LOGGER.error("uwu client light debug preview could not render", var21);
         }

         lastError = var21.toString();
      }
   }

   private ByteBuffer frame(int var1, int var2, boolean var3) {
      m var4 = FRAME;
      float var5 = this.time;
      float var6 = 180.0F + 18.0F * (float)Math.sin(var5 * 0.19F);
      float var7 = 36.0F + 4.0F * (float)Math.sin(var5 * 0.15F + 1.3F);
      double var8 = Math.toRadians(var6);
      double var10 = Math.toRadians(var7);
      Vector3f var12 = new Vector3f((float)(-Math.sin(var8) * Math.cos(var10)), (float)(-Math.sin(var10)), (float)(Math.cos(var8) * Math.cos(var10)));
      float var13 = 10.5F;
      float var14 = 1.2F;
      float var15 = 7.8F;
      float var16 = 12.5F;
      float var17 = var13 - var12.x * var16;
      float var18 = var14 - var12.y * var16;
      float var19 = var15 - var12.z * var16;
      float var20 = 46.0F;
      Matrix4f var21 = new Matrix4f().perspective((float)Math.toRadians(var20), (float)var1 / var2, 0.05F, 200.0F);
      Matrix4f var22 = new Matrix4f().lookAt(0.0F, 0.0F, 0.0F, var12.x, var12.y, var12.z, 0.0F, 1.0F, 0.0F);
      var4.viewProj.set(var21).mul(var22);
      var4.viewProj.invert(var4.inverse);
      var4.look(this.module);
      var4.glowStyle = var3;
      var4.width = var1;
      var4.height = var2;
      var4.focal = var2 * 0.5F / (float)Math.tan(Math.toRadians(var20) * 0.5);
      var4.time = var5 % 3600.0F;
      var4.tick = 0.0F;
      var4.originX = -var17;
      var4.originY = -var18;
      var4.originZ = -var19;
      var4.below = 1000000.0F;
      var4.centreX = 10.5F - var17;
      var4.centreY = -var18;
      var4.centreZ = 7.5F - var19;
      var4.range = 1000000.0F;
      var4.reveal = 1000000.0F;
      var4.front = 0.0F;
      return var4.write();
   }

   static boolean inside(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0 && var0 < 21 && var1 < 15) {
         float var2 = (var0 + 0.5F - 10.5F) / 10.3F;
         float var3 = (var1 + 0.5F - 7.5F) / 7.3F;
         return var2 * var2 + var3 * var3 <= 1.0F;
      } else {
         return false;
      }
   }

   static boolean open(int var0, int var1, int var2) {
      return var1 >= 0 && var1 < 4 && inside(var0, var2) && (var0 != 10 || var1 != 0 || var2 != 7);
   }

   private static int level(int var0, int var1, int var2) {
      return Math.max(0, 15 - Math.abs(var0 - 10) - Math.abs(var1) - Math.abs(var2 - 7));
   }

   private static ByteBuffer caveMotes() {
      ByteBuffer var0 = MemoryUtil.memAlloc(15120).order(ByteOrder.LITTLE_ENDIAN);
      int var1 = 0;

      for (int var2 = 0; var2 < 4; var2++) {
         for (int var3 = 0; var3 < 15; var3++) {
            for (int var4 = 0; var4 < 21; var4++) {
               int var5 = level(var4, var2, var3);
               if (open(var4, var2, var3) && var5 > 0) {
                  int var6 = open(var4 - 1, var2, var3) ? level(var4 - 1, var2, var3) : var5;
                  int var7 = open(var4 + 1, var2, var3) ? level(var4 + 1, var2, var3) : var5;
                  int var8 = open(var4, var2 - 1, var3) ? level(var4, var2 - 1, var3) : var5;
                  int var9 = open(var4, var2 + 1, var3) ? level(var4, var2 + 1, var3) : var5;
                  int var10 = open(var4, var2, var3 - 1) ? level(var4, var2, var3 - 1) : var5;
                  int var11 = open(var4, var2, var3 + 1) ? level(var4, var2, var3 + 1) : var5;
                  boolean var12 = var6 <= var5 && var7 <= var5 && var8 <= var5 && var9 <= var5 && var10 <= var5 && var11 <= var5;
                  int var13 = var5 << 12 | var5 << 16 | (var12 ? 2097152 : 0);
                  p.put(var0, var4, var2, var3, var13, l.direction(var6 - var7, var8 - var9, var10 - var11), true, 0);
                  var1++;
               }
            }
         }
      }

      caveMotes = var1;
      return var0.flip();
   }
}
