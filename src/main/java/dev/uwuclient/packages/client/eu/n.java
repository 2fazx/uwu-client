package dev.uwuclient.packages.client.eu;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.class_276;
import net.minecraft.class_310;

final class n {
   private GpuTexture texture;
   private GpuTextureView view;
   private int width;
   private int height;
   private boolean taken;

   void take() {
      class_276 var1 = class_310.method_1551().method_1522();
      GpuTexture var2 = var1.method_30277();
      if (var2 != null) {
         int var3 = var2.getWidth(0);
         int var4 = var2.getHeight(0);
         GpuDevice var5 = RenderSystem.getDevice();
         if (this.texture == null || this.width != var3 || this.height != var4) {
            this.release();
            this.texture = var5.createTexture(() -> "uwu client eyedropper still", 5, TextureFormat.RGBA8, var3, var4, 1, 1);
            this.view = var5.createTextureView(this.texture);
            this.width = var3;
            this.height = var4;
         }

         var5.createCommandEncoder().copyTextureToTexture(var2, this.texture, 0, 0, 0, 0, 0, var3, var4);
         this.taken = true;
      }
   }

   int width() {
      return this.width;
   }

   void draw(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (this.taken && this.view != null) {
         var1.roundRect(var2, var3, var4, var5, var10, -16777216);
         var1.screenPicture(
            this.view, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST), var2, var3, var4, var5, var6, 1.0F - var7, var8, 1.0F - var9, var10
         );
      }
   }

   void release() {
      if (this.view != null) {
         this.view.close();
      }

      if (this.texture != null) {
         this.texture.close();
      }

      this.view = null;
      this.texture = null;
      this.taken = false;
   }

}
