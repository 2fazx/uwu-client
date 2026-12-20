package dev.uwuclient.er.o;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_12137;
import net.minecraft.class_1011.class_1012;
import org.lwjgl.system.MemoryUtil;

public final class w implements AutoCloseable {
   static final int SIZE = 2048;
   private static final int GUTTER = 1;
   private static final int SHELF_STEP = 8;
   private final List<w.y> pages = new ArrayList<>();
   private final ConcurrentLinkedQueue<w.h> pending = new ConcurrentLinkedQueue<>();
   private int uploadedGlyphs;

   void enqueue(a var1, e.r var2) {
      this.pending.add(new w.h(var1, var2));
   }

   public void flushUploads() {
      if (!this.pending.isEmpty()) {
         CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
         ByteBuffer var3 = null;

         w.h var1;
         try {
            while ((var1 = this.pending.poll()) != null) {
               e.r var4 = var1.field();
               w.y var5 = this.allocate(var4.width(), var4.height());
               int[] var6 = var5.lastSlot;
               int var7 = var4.width() * var4.height();
               if (var3 == null || var3.capacity() < var7) {
                  if (var3 != null) {
                     MemoryUtil.memFree(var3);
                  }

                  var3 = MemoryUtil.memAlloc(Math.max(var7, 16384));
               }

               var3.clear();
               var3.put(var4.data(), 0, var7).flip();
               var2.writeToTexture(var5.texture, var3, class_1012.field_4998, 0, 0, var6[0], var6[1], var4.width(), var4.height());
               a var8 = var1.glyph();
               var8.page = var5.view;
               var8.u0 = var6[0] / 2048.0F;
               var8.v0 = var6[1] / 2048.0F;
               var8.u1 = (var6[0] + var4.width()) / 2048.0F;
               var8.v1 = (var6[1] + var4.height()) / 2048.0F;
               var8.state = 1;
               this.uploadedGlyphs++;
            }
         } finally {
            if (var3 != null) {
               MemoryUtil.memFree(var3);
            }
         }
      }
   }

   public class_12137 sampler() {
      return RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR);
   }

   public int glyphCount() {
      return this.uploadedGlyphs;
   }

   public int pageCount() {
      return this.pages.size();
   }

   private w.y allocate(int var1, int var2) {
      for (w.y var4 : this.pages) {
         if (var4.tryPlace(var1, var2)) {
            return var4;
         }
      }

      w.y var5 = new w.y(this.pages.size());
      this.pages.add(var5);
      if (!var5.tryPlace(var1, var2)) {
         throw new IllegalStateException("Glyph of " + var1 + "x" + var2 + " does not fit an empty atlas page");
      } else {
         return var5;
      }
   }

   @Override
   public void close() {
      for (w.y var2 : this.pages) {
         var2.view.close();
         var2.texture.close();
      }

      this.pages.clear();
   }

   private record h(a glyph, e.r field) {
   }

   private static final class y {
      final GpuTexture texture;
      final GpuTextureView view;
      final List<int[]> shelves = new ArrayList<>();
      int bottom;
      final int[] lastSlot = new int[2];

      y(int var1) {
         GpuDevice var2 = RenderSystem.getDevice();
         this.texture = var2.createTexture(() -> "uwu client glyph atlas " + var1, 13, TextureFormat.RED8, 2048, 2048, 1, 1);
         this.view = var2.createTextureView(this.texture);
         var2.createCommandEncoder().clearColorTexture(this.texture, 0);
      }

      boolean tryPlace(int var1, int var2) {
         int var3 = var1 + 1;
         int var4 = (var2 + 1 + 8 - 1) / 8 * 8;

         for (int[] var6 : this.shelves) {
            if (var6[1] == var4 && var6[2] + var3 <= 2048) {
               this.lastSlot[0] = var6[2];
               this.lastSlot[1] = var6[0];
               var6[2] += var3;
               return true;
            }
         }

         if (this.bottom + var4 <= 2048 && var3 <= 2048) {
            int[] var7 = new int[]{this.bottom, var4, var3};
            this.shelves.add(var7);
            this.lastSlot[0] = 0;
            this.lastSlot[1] = this.bottom;
            this.bottom += var4;
            return true;
         } else {
            return false;
         }
      }
   }
}
