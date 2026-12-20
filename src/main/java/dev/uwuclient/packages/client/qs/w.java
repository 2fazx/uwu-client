package dev.uwuclient.packages.client.qs;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.OptionalDouble;
import java.util.Random;
import net.minecraft.class_12137;
import net.minecraft.class_1944;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3532;
import net.minecraft.class_3620;
import net.minecraft.class_638;
import net.minecraft.class_1011.class_1012;
import net.minecraft.class_2338.class_2339;
import org.lwjgl.system.MemoryUtil;

public final class w {
   private static final int SIZE = 32;
   private static final int LEVELS = 6;
   private static final int TEXELS = 6144;
   private static final int[] ORDER = order();
   private static final float[][] DIRECTIONS = directions();
   private static final float MAX_DISTANCE = 42.0F;
   private final int[][] faces = new int[6][1024];
   private final w.l rays = new w.l();
   private GpuTexture texture;
   private GpuTextureView view;
   private class_12137 sampler;
   private ByteBuffer scratch;
   private int cursor;
   private int filled;
   private long uploadedAt;
   private boolean dirty;
   private class_638 world;
   private double lastX = Double.NaN;
   private double lastZ;

   public GpuTextureView view() {
      return this.view;
   }

   public class_12137 sampler() {
      return this.sampler;
   }

   public void update(class_638 var1, class_243 var2, float var3, boolean var4) {
      this.ensure();
      if (var1 != this.world) {
         this.world = var1;

         for (int[] var8 : this.faces) {
            Arrays.fill(var8, -8355712);
         }

         this.filled = 0;
         this.cursor = 0;
      }

      boolean var16 = Double.isNaN(this.lastX) || Math.abs(var2.field_1352 - this.lastX) + Math.abs(var2.field_1350 - this.lastZ) > 0.4;
      if (var16) {
         this.lastX = var2.field_1352;
         this.lastZ = var2.field_1350;
      }

      int var17 = this.filled < 6144 ? 1400 : (var16 ? 340 : 60) / (var4 ? 4 : 1);
      double var18 = var2.field_1352;
      double var9 = var2.field_1351 + 1.05;
      double var11 = var2.field_1350;

      for (int var13 = 0; var13 < var17; var13++) {
         int var14 = ORDER[this.cursor];
         this.cursor = (this.cursor + 1) % 6144;
         float[] var15 = DIRECTIONS[var14];
         this.faces[var14 / 1024][var14 % 1024] = this.rays.trace(var1, var18, var9, var11, var15[0], var15[1], var15[2], var3, 42.0, 72);
         this.filled++;
      }

      this.dirty = true;
      long var19 = System.nanoTime();
      if (this.dirty && var19 - this.uploadedAt > 120000000L) {
         this.uploadedAt = var19;
         this.upload();
         this.dirty = false;
      }
   }

   public void studio() {
      this.ensure();

      for (int var1 = 0; var1 < 6; var1++) {
         for (int var2 = 0; var2 < 1024; var2++) {
            float[] var3 = DIRECTIONS[var1 * 32 * 32 + var2];
            float var4 = var3[1];
            float var5 = class_3532.method_15363(-var4 * 3.0F, 0.0F, 1.0F);
            int var6 = class_3532.method_15375(class_3532.method_16439(var5, 54.0F, 10.0F) + class_3532.method_15363(var4, 0.0F, 1.0F) * 40.0F);
            int var7 = var6 + 6;
            int var9 = var6 + 18;
            this.faces[var1][var2] = 0xFF000000 | var7 << 16 | var6 << 8 | var9;
         }
      }

      this.world = null;
      this.upload();
   }

   private void ensure() {
      if (this.texture == null) {
         GpuDevice var1 = RenderSystem.getDevice();
         this.texture = var1.createTexture(() -> "uwu client garage reflections", 21, TextureFormat.RGBA8, 32, 32, 6, 6);
         this.view = var1.createTextureView(this.texture);
         this.sampler = var1.createSampler(
            AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.LINEAR, FilterMode.LINEAR, 1, OptionalDouble.empty()
         );
         this.scratch = MemoryUtil.memAlloc(4096);

         for (int[] var5 : this.faces) {
            Arrays.fill(var5, -8355712);
         }
      }
   }

   private void upload() {
      CommandEncoder var1 = RenderSystem.getDevice().createCommandEncoder();

      for (int var2 = 0; var2 < 6; var2++) {
         int[] var3 = this.faces[var2];
         int var4 = 32;

         for (int var5 = 0; var5 < 6; var5++) {
            ByteBuffer var6 = this.scratch.clear();

            for (int var7 = 0; var7 < var4 * var4; var7++) {
               int var8 = var3[var7];
               var6.put((byte)(var8 >> 16)).put((byte)(var8 >> 8)).put((byte)var8).put((byte)(var8 >>> 24));
            }

            var6.flip();
            var1.writeToTexture(this.texture, var6, class_1012.field_4997, var5, var2, 0, 0, var4, var4);
            if (var5 + 1 < 6) {
               int var15 = var4 >> 1;
               int[] var16 = new int[var15 * var15];

               for (int var9 = 0; var9 < var15; var9++) {
                  for (int var10 = 0; var10 < var15; var10++) {
                     int var11 = var3[var9 * 2 * var4 + var10 * 2];
                     int var12 = var3[var9 * 2 * var4 + var10 * 2 + 1];
                     int var13 = var3[(var9 * 2 + 1) * var4 + var10 * 2];
                     int var14 = var3[(var9 * 2 + 1) * var4 + var10 * 2 + 1];
                     var16[var9 * var15 + var10] = avg(var11, var12, var13, var14, 24) << 24
                        | avg(var11, var12, var13, var14, 16) << 16
                        | avg(var11, var12, var13, var14, 8) << 8
                        | avg(var11, var12, var13, var14, 0);
                  }
               }

               var3 = var16;
               var4 = var15;
            }
         }
      }
   }

   private static int avg(int var0, int var1, int var2, int var3, int var4) {
      return (var0 >>> var4 & 0xFF) + (var1 >>> var4 & 0xFF) + (var2 >>> var4 & 0xFF) + (var3 >>> var4 & 0xFF) + 2 >> 2;
   }

   public void close() {
      if (this.view != null) {
         this.view.close();
      }

      if (this.texture != null) {
         this.texture.close();
      }

      if (this.sampler != null) {
         this.sampler.close();
      }

      if (this.scratch != null) {
         MemoryUtil.memFree(this.scratch);
      }

      this.view = null;
      this.texture = null;
      this.sampler = null;
      this.scratch = null;
      this.world = null;
      this.filled = 0;
      this.cursor = 0;
      this.lastX = Double.NaN;
   }

   private static int[] order() {
      int[] var0 = new int[6144];
      int var1 = 0;

      while (var1 < 6144) {
         var0[var1] = var1++;
      }

      Random var5 = new Random(2636928640L);

      for (int var2 = 6143; var2 > 0; var2--) {
         int var3 = var5.nextInt(var2 + 1);
         int var4 = var0[var2];
         var0[var2] = var0[var3];
         var0[var3] = var4;
      }

      return var0;
   }

   private static float[][] directions() {
      float[][] var0 = new float[6144][];

      for (int var1 = 0; var1 < 6; var1++) {
         for (int var2 = 0; var2 < 32; var2++) {
            for (int var3 = 0; var3 < 32; var3++) {
               float var4 = (var3 + 0.5F) / 32.0F * 2.0F - 1.0F;
               float var5 = (var2 + 0.5F) / 32.0F * 2.0F - 1.0F;

               float[] var6 = switch (var1) {
                  case 0 -> new float[]{1.0F, -var5, -var4};
                  case 1 -> new float[]{-1.0F, -var5, var4};
                  case 2 -> new float[]{var4, 1.0F, var5};
                  case 3 -> new float[]{var4, -1.0F, -var5};
                  case 4 -> new float[]{var4, -var5, 1.0F};
                  default -> new float[]{-var4, -var5, -1.0F};
               };
               float var7 = class_3532.method_15355(var6[0] * var6[0] + var6[1] * var6[1] + var6[2] * var6[2]);
               var0[var1 * 32 * 32 + var2 * 32 + var3] = new float[]{var6[0] / var7, var6[1] / var7, var6[2] / var7};
            }
         }
      }

      return var0;
   }

static final class l {
      private final class_2339 at = new class_2339();
      private final class_2339 before = new class_2339();
      private double distance;

      double distance() {
         return this.distance;
      }

      int trace(class_638 var1, double var2, double var4, double var6, double var8, double var10, double var12, float var14, double var15, int var17) {
         int var18 = class_3532.method_15357(var2);
         int var19 = class_3532.method_15357(var4);
         int var20 = class_3532.method_15357(var6);
         int var21 = var8 > 0.0 ? 1 : -1;
         int var22 = var10 > 0.0 ? 1 : -1;
         int var23 = var12 > 0.0 ? 1 : -1;
         double var24 = var8 == 0.0 ? 1.0E30 : Math.abs(1.0 / var8);
         double var26 = var10 == 0.0 ? 1.0E30 : Math.abs(1.0 / var10);
         double var28 = var12 == 0.0 ? 1.0E30 : Math.abs(1.0 / var12);
         double var30 = var8 == 0.0 ? 1.0E30 : (var8 > 0.0 ? var18 + 1 - var2 : var2 - var18) * var24;
         double var32 = var10 == 0.0 ? 1.0E30 : (var10 > 0.0 ? var19 + 1 - var4 : var4 - var19) * var26;
         double var34 = var12 == 0.0 ? 1.0E30 : (var12 > 0.0 ? var20 + 1 - var6 : var6 - var20) * var28;
         byte var36 = 1;
         double var37 = 0.0;
         int var39 = var1.method_31607();
         int var40 = var1.method_31600();
         this.before.method_10103(var18, var19, var20);
         this.distance = 1.0E30;
         int var41 = 0;

         while (var41 < var17) {
            if (var30 < var32 && var30 < var34) {
               var18 += var21;
               var37 = var30;
               var30 += var24;
               var36 = 0;
            } else if (var32 < var34) {
               var19 += var22;
               var37 = var32;
               var32 += var26;
               var36 = 1;
            } else {
               var20 += var23;
               var37 = var34;
               var34 += var28;
               var36 = 2;
            }

            if (!(var37 > var15) && var19 >= var39 && var19 < var40) {
               this.at.method_10103(var18, var19, var20);
               if (var1.method_22340(this.at)) {
                  class_2680 var42 = var1.method_8320(this.at);
                  if (var42.method_26215() || !var42.method_51366() && var42.method_26227().method_15769()) {
                     this.before.method_10103(var18, var19, var20);
                     var41++;
                     continue;
                  }

                  this.distance = var37;
                  return this.shade(var1, var42, var36, var22, var37, var14, var15);
               }
            }
            break;
         }

         return -16777216;
      }

      private int shade(class_638 var1, class_2680 var2, int var3, int var4, double var5, float var7, double var8) {
         class_3620 var10 = var2.method_26205(var1, this.at);
         int var11 = var10 == class_3620.field_16008 ? 8026746 : var10.field_16011;
         if (!var2.method_26227().method_15769()) {
            var11 = 3824262;
         }

         float var12 = var3 == 1 ? (var4 < 0 ? 1.0F : 0.55F) : (var3 == 0 ? 0.78F : 0.68F);
         float var13 = var1.method_8314(class_1944.field_9284, this.before) / 15.0F;
         float var14 = var1.method_8314(class_1944.field_9282, this.before) / 15.0F;
         float var15 = var2.method_26213() / 15.0F;
         float var16 = Math.max(Math.max(var13 * (0.06F + 0.94F * var7), var14 * 0.92F), var15) + 0.03F;
         var16 = class_3532.method_15363(var16 * var12, 0.0F, 1.0F);
         int var17 = Math.round((var11 >> 16 & 0xFF) * var16);
         int var18 = Math.round((var11 >> 8 & 0xFF) * var16);
         int var19 = Math.round((var11 & 0xFF) * var16);
         float var20 = class_3532.method_15363((float)((var5 - var8 * 0.62) / (var8 * 0.38)), 0.0F, 1.0F);
         int var21 = Math.round(var20 * 255.0F);
         return var21 << 24 | var17 << 16 | var18 << 8 | var19;
      }

}
}
