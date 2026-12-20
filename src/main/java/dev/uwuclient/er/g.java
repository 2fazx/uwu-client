package dev.uwuclient.er;

import com.mojang.blaze3d.buffers.GpuBuffer;
import java.nio.ByteBuffer;
import org.joml.Matrix4f;

final class g {
   final String label;
   final dev.uwuclient.er.p.w quads = new dev.uwuclient.er.p.w();
   final w canvas = new w(this.quads);
   final Matrix4f projection = new Matrix4f();
   final t.c stats = new t.c();
   float userScale = 1.0F;
   float pixelScale = 1.0F;
   boolean open;
   GpuBuffer vertexBuffer;
   GpuBuffer frameUniforms;
   ByteBuffer frameStaging;

   g(String var1) {
      this.label = var1;
   }
}
