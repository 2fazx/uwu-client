package dev.uwuclient.f;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.class_5590;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalInt;
import net.minecraft.class_12137;
import net.minecraft.class_276;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_9799;
import net.minecraft.class_9801;
import org.lwjgl.system.MemoryUtil;

public final class h {
   private static final int UBO_SIZE = 13024;
   private static boolean wanted;
   private static GpuTexture mask;
   private static GpuTextureView maskView;
   private static int width;
   private static int height;
   private static GpuBuffer vertices;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static final class_9799 bytes = new class_9799(16384);

   private h() {
   }

   public static void want() {
      wanted = true;
   }

   static boolean takeWanted() {
      boolean var0 = wanted;
      wanted = false;
      return var0;
   }

   public static GpuTextureView draw() {
      l var0 = k.geometry();
      List<l.t> var1 = var0.runs();
      if (!var1.isEmpty() && k.masked()) {
         GpuDevice var2 = RenderSystem.getDevice();
         if (!var2.precompilePipeline(d.MASK).isValid()) {
            return null;
         } else {
            class_310 var3 = class_310.method_1551();
            class_276 var4 = var3.method_1522();
            ensure(var2, var4.field_1482, var4.field_1481);
            CommandEncoder var5 = var2.createCommandEncoder();
            class_287 var6 = new class_287(bytes, class_5596.field_27382, class_290.field_1577);
            float[] var7 = var0.data();
            int[] var8 = var0.colors();
            int var9 = 0;
            int var10 = 0;

            for (l.t var12 : var1) {
               for (int var13 = var12.first(); var13 < var12.first() + var12.count(); var13++) {
                  int var14 = var13 * 8;
                  var6.method_22912(var7[var14], var7[var14 + 1], var7[var14 + 2])
                     .method_22913(var7[var14 + 3], var7[var14 + 4])
                     .method_39415(var8[var13])
                     .method_22914(var7[var14 + 5], var7[var14 + 6], var7[var14 + 7]);
               }

               var9 += var12.count();
               var10 = Math.max(var10, var12.count() / 4);
            }

            if (var9 == 0) {
               return null;
            } else {
               int var25 = class_290.field_1577.getVertexSize();
               class_9801 var26 = var6.method_60800();

               try {
                  if (vertices == null || vertices.size() < (long)var9 * var25) {
                     if (vertices != null) {
                        vertices.close();
                     }

                     long var28 = 16384L;

                     while (var28 < (long)var9 * var25) {
                        var28 <<= 1;
                     }

                     vertices = var2.createBuffer(() -> "uwu client hand mask vertices", 40, var28);
                  }

                  var5.writeToBuffer(vertices.slice(0L, (long)var9 * var25), var26.method_60818());
               } catch (Throwable var24) {
                  if (var26 != null) {
                     try {
                        var26.close();
                     } catch (Throwable var22) {
                        var24.addSuppressed(var22);
                     }
                  }

                  throw var24;
               }

               if (var26 != null) {
                  var26.close();
               }

               Std140Builder var27 = Std140Builder.intoBuffer(staging.clear()).putMat4f(k.projection()).putMat4f(k.modelView());

               for (int var29 = 0; var29 < 6; var29++) {
                  var27.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
               }

               ByteBuffer var30 = var27.get();
               MemoryUtil.memSet(MemoryUtil.memAddress(staging) + var30.limit(), 0, 13024 - var30.limit());
               var5.writeToBuffer(uniforms.slice(), staging.clear().limit(13024));
               class_5590 var31 = RenderSystem.getSequentialBuffer(class_5596.field_27382);
               GpuBuffer var15 = var31.method_68274(var10 * 6);
               class_12137 var16 = RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
               RenderPass var17 = var5.createRenderPass(() -> "uwu client hand mask", maskView, OptionalInt.of(0));

               try {
                  var17.setPipeline(d.MASK);
                  var17.setUniform("UwuClientHandTrail", uniforms);
                  var17.bindTexture("Sampler2", var3.field_1773.method_22974().method_71650(), var16);
                  var17.setVertexBuffer(0, vertices);
                  var17.setIndexBuffer(var15, var31.method_31924());
                  int var18 = 0;

                  for (l.t var20 : var1) {
                     var17.bindTexture("Sampler0", var20.texture().comp_5226(), var20.texture().comp_5227());
                     var17.drawIndexed(var18, 0, var20.count() / 4 * 6, 1);
                     var18 += var20.count();
                  }
               } catch (Throwable var23) {
                  if (var17 != null) {
                     try {
                        var17.close();
                     } catch (Throwable var21) {
                        var23.addSuppressed(var21);
                     }
                  }

                  throw var23;
               }

               if (var17 != null) {
                  var17.close();
               }

               return maskView;
            }
         }
      } else {
         return null;
      }
   }

   private static void ensure(GpuDevice var0, int var1, int var2) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client hand mask uniforms", 136, 13024L);
         staging = MemoryUtil.memCalloc(13024);
      }

      if (mask == null || width != var1 || height != var2) {
         if (mask != null) {
            maskView.close();
            mask.close();
         }

         mask = var0.createTexture(() -> "uwu client hand mask", 12, TextureFormat.RED8, var1, var2, 1, 1);
         maskView = var0.createTextureView(mask);
         width = var1;
         height = var2;
      }
   }
}
