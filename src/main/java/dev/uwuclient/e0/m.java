package dev.uwuclient.e0;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class m {
   static final int SIZE = 480;
   final Matrix4f viewProj = new Matrix4f();
   final Matrix4f inverse = new Matrix4f();
   float width;
   float height;
   float time;
   float tick;
   float originX;
   float originY;
   float originZ;
   float below = 1000000.0F;
   float centreX;
   float centreY;
   float centreZ;
   float focal = 600.0F;
   float range = 1000000.0F;
   float reveal = 1000000.0F;
   float front;
   float lowest = 1.0F;
   boolean glowStyle;
   float brightness = 0.85F;
   float glow = 0.6F;
   float size = 1.0F;
   boolean flow = true;
   float inSight = 0.7F;
   int[] palette = B0.m85("Violet");
   private final ByteBuffer buffer = MemoryUtil.memAlloc(480);

   void look(o var1) {
      this.palette = B0.m85(var1.colours.get());
      this.glowStyle = var1.style.is("Glow");
      this.brightness = var1.brightness.floatValue();
      this.glow = var1.glow.floatValue();
      this.size = var1.size.floatValue();
      this.flow = var1.flow.get();
      this.lowest = var1.lowest.floatValue();
   }

   ByteBuffer write() {
      Std140Builder var1 = Std140Builder.intoBuffer(this.buffer.clear())
         .putMat4f(this.viewProj)
         .putMat4f(this.inverse)
         .putVec4(this.width, this.height, this.time, this.tick)
         .putVec4(this.originX, this.originY, this.originZ, this.below)
         .putVec4(this.centreX, this.centreY, this.centreZ, this.focal)
         .putVec4(this.range, this.reveal, this.lowest, this.glowStyle ? 1.0F : 0.0F)
         .putVec4(this.brightness, this.glow, this.size, this.flow ? 1.0F : 0.0F)
         .putVec4(this.front, this.inSight, 0.0F, 0.0F);

      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = this.palette[var2];
         var1.putVec4((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, 1.0F);
      }

      return var1.get();
   }
}
