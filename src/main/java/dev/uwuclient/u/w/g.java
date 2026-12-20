package dev.uwuclient.u.w;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.InflaterInputStream;
import org.joml.Vector3f;

public final class g {
   public static final int STEEL = 0;
   public static final int SCALES = 1;
   public static final int SCREWS = 2;
   public static final float RING_RADIUS = 0.017F;
   public final int vertices;
   public final int quads;
   public final float[] x;
   public final float[] y;
   public final float[] z;
   public final float[] nx;
   public final float[] ny;
   public final float[] nz;
   public final float[] u;
   public final float[] v;
   public final byte[] metal;
   public final byte[] rough;
   public final byte[] part;
   public final int[] corners;
   private static g[] lods;
   private Vector3f centre;
   private float tipDistance = -1.0F;

   private g(int var1, int var2) {
      this.vertices = var1;
      this.quads = var2;
      this.x = new float[var1];
      this.y = new float[var1];
      this.z = new float[var1];
      this.nx = new float[var1];
      this.ny = new float[var1];
      this.nz = new float[var1];
      this.u = new float[var1];
      this.v = new float[var1];
      this.metal = new byte[var1];
      this.rough = new byte[var1];
      this.part = new byte[var1];
      this.corners = new int[var2 * 4];
   }

   public float metal(int var1) {
      return (this.metal[var1] & 255) / 255.0F;
   }

   public float rough(int var1) {
      return (this.rough[var1] & 255) / 255.0F;
   }

   public static synchronized g lod(int var0) {
      if (lods == null) {
         try (InputStream var1 = g.class.getResourceAsStream("/assets/uwuclient/knives/karambit/karambit.pkm")) {
            if (var1 == null) {
               throw new IllegalStateException("The karambit's mesh is missing: assets/uwuclient/knives/karambit/karambit.pkm");
            }

            lods = read(var1);
         } catch (IOException var6) {
            throw new IllegalStateException("The karambit's mesh could not be read", var6);
         }
      }

      return lods[Math.clamp((long)var0, 0, lods.length - 1)];
   }

   public static g[] read(InputStream var0) throws IOException {
      byte[] var1 = new InflaterInputStream(var0).readAllBytes();
      ByteBuffer var2 = ByteBuffer.wrap(var1).order(ByteOrder.LITTLE_ENDIAN);
      if (var2.get() == 80 && var2.get() == 75 && var2.get() == 77 && var2.get() == 49) {
         int var3 = var2.getInt();
         g[] var4 = new g[var3];

         for (int var5 = 0; var5 < var3; var5++) {
            int var6 = var2.getInt();
            int var7 = var2.getInt();
            g var8 = new g(var6, var7);

            for (int var9 = 0; var9 < var6; var9++) {
               var8.x[var9] = var2.getFloat();
               var8.y[var9] = var2.getFloat();
               var8.z[var9] = var2.getFloat();
               var8.nx[var9] = var2.getFloat();
               var8.ny[var9] = var2.getFloat();
               var8.nz[var9] = var2.getFloat();
               var8.u[var9] = var2.getFloat();
               var8.v[var9] = var2.getFloat();
               var8.metal[var9] = var2.get();
               var8.rough[var9] = var2.get();
               var8.part[var9] = var2.get();
               var2.get();
            }

            for (int var10 = 0; var10 < var7 * 4; var10++) {
               var8.corners[var10] = var2.getShort() & '\uffff';
            }

            var4[var5] = var8;
         }

         return var4;
      } else {
         throw new IOException("Not a baked knife mesh");
      }
   }

   public synchronized Vector3f centre() {
      if (this.centre == null) {
         Vector3f var1 = new Vector3f();
         Vector3f var2 = new Vector3f();
         Vector3f var3 = new Vector3f();
         Vector3f var4 = new Vector3f();
         float var5 = 0.0F;

         for (int var6 = 0; var6 < this.quads; var6++) {
            int var7 = this.corners[var6 * 4];
            int var8 = this.corners[var6 * 4 + 1];
            int var9 = this.corners[var6 * 4 + 2];
            int var10 = this.corners[var6 * 4 + 3];

            for (int[] var14 : new int[][]{{var7, var8, var9}, {var9, var10, var7}}) {
               var2.set(this.x[var14[0]], this.y[var14[0]], this.z[var14[0]]);
               var3.set(this.x[var14[1]], this.y[var14[1]], this.z[var14[1]]);
               var4.set(this.x[var14[2]], this.y[var14[2]], this.z[var14[2]]);
               float var15 = new Vector3f(var3).sub(var2).cross(new Vector3f(var4).sub(var2)).length() * 0.5F;
               var1.add(new Vector3f(var2).add(var3).add(var4).mul(var15 / 3.0F));
               var5 += var15;
            }
         }

         this.centre = var5 > 0.0F ? var1.div(var5) : var1;
      }

      return new Vector3f(this.centre);
   }

   public Vector3f tip() {
      int var1 = 0;
      float var2 = -1.0F;

      for (int var3 = 0; var3 < this.vertices; var3++) {
         float var4 = this.x[var3] * this.x[var3] + this.y[var3] * this.y[var3] + this.z[var3] * this.z[var3];
         if (var4 > var2) {
            var2 = var4;
            var1 = var3;
         }
      }

      this.tipDistance = (float)Math.sqrt(var2);
      return new Vector3f(this.x[var1], this.y[var1], this.z[var1]);
   }

   public float reach() {
      if (this.tipDistance < 0.0F) {
         this.tip();
      }

      return this.tipDistance;
   }
}
