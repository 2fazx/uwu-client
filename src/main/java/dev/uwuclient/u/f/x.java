package dev.uwuclient.u.f;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

final class x {
   static final int HANDLE = 0;
   static final int LOCK = 1;
   static final int BLADE = 2;
   static final int STEEL = 0;
   static final int WOOD = 1;
   static final int DARK = 2;
   final x.y[] parts;

   private x(x.y[] var1) {
      this.parts = var1;
   }

   static x read(InputStream var0) throws IOException {
      x var16;
      try (DataInputStream var1 = new DataInputStream(new GZIPInputStream(var0, 65536))) {
         byte[] var2 = new byte[4];
         var1.readFully(var2);
         if (var2[0] != 72 || var2[1] != 75 || var2[2] != 77 || var2[3] != 49) {
            throw new IOException("not a hunting knife model");
         }

         x.y[] var3 = new x.y[var1.readInt()];

         for (int var4 = 0; var4 < var3.length; var4++) {
            String var5 = var1.readUTF();
            int var6 = var1.readInt();
            float[] var7 = floats(var1, var6 * 3);
            float[] var8 = floats(var1, var6 * 3);
            float[] var9 = floats(var1, var6 * 2);
            float[] var10 = new float[var6];

            for (int var11 = 0; var11 < var6; var11++) {
               var10[var11] = var1.readUnsignedByte() / 255.0F;
            }

            byte[] var17 = new byte[var6];
            var1.readFully(var17);
            int[] var12 = new int[var1.readInt() * 4];

            for (int var13 = 0; var13 < var12.length; var13++) {
               var12[var13] = var1.readInt();
            }

            var3[var4] = new x.y(var5, var7, var8, var9, var10, var17, var12);
         }

         var16 = new x(var3);
      }

      return var16;
   }

   private static float[] floats(DataInputStream var0, int var1) throws IOException {
      float[] var2 = new float[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = var0.readFloat();
      }

      return var2;
   }

   static final class y {
      final String name;
      final float[] pos;
      final float[] nor;
      final float[] uv;
      final float[] metal;
      final byte[] zone;
      final int[] quads;

      y(String var1, float[] var2, float[] var3, float[] var4, float[] var5, byte[] var6, int[] var7) {
         this.name = var1;
         this.pos = var2;
         this.nor = var3;
         this.uv = var4;
         this.metal = var5;
         this.zone = var6;
         this.quads = var7;
      }

      int vertices() {
         return this.metal.length;
      }
   }
}
