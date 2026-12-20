package dev.uwuclient.ol;

import com.mojang.blaze3d.buffers.Std140Builder;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryUtil;

final class r {
   static final int SIZE = 528;
   private static final int[] DEPTHS = new int[]{
      16734798, 16740188, 16024174, 14715532, 13208496, 11635664, 10259686, 9081072, 8165618, 7447536, 6926316, 6732774, 6932190, 7590102, 8641231, 10019787
   };
   final Matrix4f viewProj = new Matrix4f();
   final Matrix4f inverse = new Matrix4f();
   float width;
   float height;
   float hazeWidth;
   float hazeHeight;
   float time;
   float tick;
   float originX;
   float originY;
   float originZ;
   float centreX;
   float centreY;
   float centreZ;
   float focal = 600.0F;
   float range = 128.0F;
   float top;
   float bottom;
   boolean lit = true;
   float shown = 1.0F;
   float day;
   private boolean glowStyle;
   private boolean behind;
   private boolean flow;
   private boolean depth;
   private float strength;
   private float size;
   private int dug;
   private int[] palette = B0.m85("Violet");
   private final ByteBuffer buffer = MemoryUtil.memAlloc(528);

   void look(b var1) {
      this.depth = var1.colours.is("Depth");
      this.palette = this.depth ? DEPTHS : B0.m85(var1.colours.get());
      this.glowStyle = var1.style.is("Glow");
      this.behind = var1.behind.enabled();
      this.flow = var1.flow.enabled();
      this.strength = var1.strength.floatValue();
      this.size = var1.size.floatValue();
      this.dug = var1.dug.get();
   }

   boolean glowStyle() {
      return this.glowStyle;
   }

   ByteBuffer write() {
      Std140Builder var1 = Std140Builder.intoBuffer(this.buffer.clear())
         .putMat4f(this.viewProj)
         .putMat4f(this.inverse)
         .putVec4(this.width, this.height, this.hazeWidth, this.hazeHeight)
         .putVec4(this.time, this.tick, this.focal, this.shown)
         .putVec4(this.originX, this.originY, this.originZ, this.lit ? 1.0F : 0.0F)
         .putVec4(this.centreX, this.centreY, this.centreZ, this.range)
         .putVec4(this.top, this.bottom, 64.0F, this.behind ? 1.0F : 0.0F)
         .putVec4(this.strength, this.size, this.flow ? 1.0F : 0.0F, this.glowStyle ? 1.0F : 0.0F)
         .putVec4((this.dug >> 16 & 0xFF) / 255.0F, (this.dug >> 8 & 0xFF) / 255.0F, (this.dug & 0xFF) / 255.0F, this.depth ? 1.0F : 0.0F)
         .putVec4(0.3F, 0.52F, 0.92F, this.day)
         .putVec4(1.0F, 0.42F, 0.18F, 0.0F);

      for (int var2 = 0; var2 < 16; var2++) {
         int var3 = this.palette[var2];
         var1.putVec4((var3 >> 16 & 0xFF) / 255.0F, (var3 >> 8 & 0xFF) / 255.0F, (var3 & 0xFF) / 255.0F, 1.0F);
      }

      return var1.get();
   }
}
