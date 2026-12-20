package dev.uwuclient.packages.client.o3;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;

final class j {
   private GpuTexture mask;
   private GpuTexture coarseA;
   private GpuTexture coarseB;
   private GpuTexture field;
   GpuTextureView maskView;
   GpuTextureView coarseAView;
   GpuTextureView coarseBView;
   GpuTextureView fieldView;
   private int width;
   private int height;

   void ensure(int var1, int var2) {
      if (this.mask == null || this.width != var1 || this.height != var2) {
         this.close();
         GpuDevice var3 = RenderSystem.getDevice();
         byte var4 = 13;
         int var5 = (var1 + 1) / 2;
         int var6 = (var2 + 1) / 2;
         this.mask = var3.createTexture(() -> "uwu client radiance mask", var4, TextureFormat.RED8, var1, var2, 1, 1);
         this.coarseA = var3.createTexture(() -> "uwu client radiance coarse field A", var4, TextureFormat.RGBA8, var5, var6, 1, 1);
         this.coarseB = var3.createTexture(() -> "uwu client radiance coarse field B", var4, TextureFormat.RGBA8, var5, var6, 1, 1);
         this.field = var3.createTexture(() -> "uwu client radiance field", var4, TextureFormat.RGBA8, var1, var2, 1, 1);
         this.maskView = var3.createTextureView(this.mask);
         this.coarseAView = var3.createTextureView(this.coarseA);
         this.coarseBView = var3.createTextureView(this.coarseB);
         this.fieldView = var3.createTextureView(this.field);
         this.width = var1;
         this.height = var2;
      }
   }

   boolean fits(int var1, int var2) {
      return this.mask != null && this.width == var1 && this.height == var2;
   }

   void close() {
      if (this.mask != null) {
         this.maskView.close();
         this.coarseAView.close();
         this.coarseBView.close();
         this.fieldView.close();
         this.mask.close();
         this.coarseA.close();
         this.coarseB.close();
         this.field.close();
         this.mask = null;
      }
   }

}
