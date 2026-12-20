package dev.uwuclient.u;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.qo;
import dev.uwuclient.er.w;
import java.util.Arrays;
import net.minecraft.class_10366;
import net.minecraft.class_11278;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_308.class_11274;
import org.joml.Matrix4fStack;

public final class b {
   private static final int SIZE = 2048;
   private static final int STAGE_H = 1024;
   private static final int CARD_W = 512;
   private static final int CARD_H = 256;
   private static final int CARDS_PER_ROW = 4;
   public static final int STAGE = 0;
   public static final int CARDS = 16;
   private static final long[] DRAWN = new long[17];
   private static final String[] KEYS = new String[17];
   private static GpuTexture color;
   private static GpuTexture depth;
   private static GpuTextureView colorView;
   private static GpuTextureView depthView;
   private static class_11278 projection;
   private static boolean failed;

   private b() {
   }

   public static boolean draw(w var0, int var1, b.m var2, float var3, float var4, float var5, float var6, int var7) {
      if (!failed && !(var5 <= 1.0F) && !(var6 <= 1.0F) && var1 >= 0 && var1 <= 16) {
         int var8;
         int var9;
         int var10;
         int var11;
         if (var1 == 0) {
            var10 = 2048;
            var11 = Math.round(2048.0F * var6 / var5);
            if (var11 > 1024) {
               var11 = 1024;
               var10 = Math.round(1024.0F * var5 / var6);
            }

            var8 = 0;
            var9 = 0;
         } else {
            int var12 = var1 - 1;
            var10 = 512;
            var11 = Math.round(512.0F * var6 / var5);
            if (var11 > 256) {
               var11 = 256;
               var10 = Math.round(256.0F * var5 / var6);
            }

            var8 = var12 % 4 * 512;
            var9 = 1024 + var12 / 4 * 256;
         }

         try {
            long var17 = dev.uwuclient.er.t.get().frame();
            String var14 = var1 == 0
               ? null
               : var2.kind().id()
                  + ":"
                  + var2.camo()
                  + ":"
                  + var2.time()
                  + ":"
                  + var2.trick()
                  + ":"
                  + var2.orbit()
                  + ":"
                  + var2.tilt()
                  + ":"
                  + var2.zoom()
                  + ":"
                  + var10
                  + "x"
                  + var11;
            boolean var15 = var1 == 0 ? DRAWN[var1] != var17 : !var14.equals(KEYS[var1]);
            if (var15) {
               ensureTexture();
               render(var2, var8, var9, var10, var11);
               DRAWN[var1] = var17;
               KEYS[var1] = var14;
            }

            var0.image(
               colorView,
               RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
               true,
               var3,
               var4,
               var5,
               var6,
               var8 / 2048.0F,
               (2048 - var9) / 2048.0F,
               (var8 + var10) / 2048.0F,
               (2048 - var9 - var11) / 2048.0F,
               0.0F,
               var7
            );
            return true;
         } catch (Throwable var16) {
            failed = true;
            qo.LOGGER.error("uwu client could not draw its knives in the menu", var16);
            return false;
         }
      } else {
         return false;
      }
   }

   public static void forget() {
      Arrays.fill(KEYS, null);
   }

   public static void close() {
      if (colorView != null) {
         colorView.close();
         depthView.close();
         color.close();
         depth.close();
         depthView = null;
         colorView = null;
         depth = null;
         color = null;
      }

      if (projection != null) {
         projection.close();
         projection = null;
      }

      forget();
   }

   private static void ensureTexture() {
      if (color == null) {
         GpuDevice var0 = RenderSystem.getDevice();
         byte var1 = 13;
         color = var0.createTexture(() -> "uwu client knives stage", var1, TextureFormat.RGBA8, 2048, 2048, 1, 1);
         depth = var0.createTexture(() -> "uwu client knives stage depth", 9, TextureFormat.DEPTH32, 2048, 2048, 1, 1);
         colorView = var0.createTextureView(color);
         depthView = var0.createTextureView(depth);
         var0.createCommandEncoder().clearColorAndDepthTextures(color, 0, depth, 1.0);
         projection = new class_11278("uwu client knives stage", -2000.0F, 2000.0F, true);
      }
   }

   private static void render(b.m var0, int var1, int var2, int var3, int var4) {
      class_310 var5 = class_310.method_1551();
      CommandEncoder var6 = RenderSystem.getDevice().createCommandEncoder();
      var6.clearColorAndDepthTextures(color, 0, depth, 1.0, var1, 2048 - var2 - var4, var3, var4);
      GpuTextureView var7 = RenderSystem.outputColorTextureOverride;
      GpuTextureView var8 = RenderSystem.outputDepthTextureOverride;
      RenderSystem.outputColorTextureOverride = colorView;
      RenderSystem.outputDepthTextureOverride = depthView;
      RenderSystem.backupProjectionMatrix();
      RenderSystem.setProjectionMatrix(projection.method_71092(2048.0F, 2048.0F), class_10366.field_54954);
      Matrix4fStack var9 = RenderSystem.getModelViewStack();
      var9.pushMatrix();
      var9.identity();

      try {
         var5.field_1773.method_71114().method_71034(class_11274.field_60026);
         class_4587 var10 = new class_4587();
         float var11 = var4 * var0.zoom();
         var10.method_46416(var1 + var3 / 2.0F, var2 + var4 / 2.0F, 0.0F);
         var10.method_22905(var11, -var11, var11);
         var10.method_22907(class_7833.field_40714.rotation(var0.tilt()));
         var10.method_22907(class_7833.field_40716.rotation(var0.orbit()));
         var10.method_46416(-0.5F, -0.5F, -0.5F);
         RenderSystem.enableScissorForRenderTypeDraws(var1, 2048 - var2 - var4, var3, var4);
         var0.kind()
            .drawItem(
               new h(
                  class_811.field_4315,
                  var10,
                  var5.field_1773.method_72910(),
                  15728880,
                  class_4608.field_21444,
                  false,
                  var0.camo(),
                  null,
                  Math.max(0.0F, var0.time()),
                  var0.trick()
               )
            );
         var5.field_1773.method_72911().method_73002();
         var5.method_22940().method_23000().method_22993();
      } finally {
         RenderSystem.disableScissorForRenderTypeDraws();
         var9.popMatrix();
         RenderSystem.restoreProjectionMatrix();
         RenderSystem.outputColorTextureOverride = var7;
         RenderSystem.outputDepthTextureOverride = var8;
      }
   }

   public record m(k kind, String camo, float time, String trick, float orbit, float tilt, float zoom) {
   }
}
