package dev.uwuclient.e8.x;

import java.util.Arrays;

public final class d {
   public static final int HEAD = 0;
   public static final int BODY = 1;
   public static final int RIGHT_ARM = 2;
   public static final int LEFT_ARM = 3;
   public static final int RIGHT_LEG = 4;
   public static final int LEFT_LEG = 5;
   public static final int ROOT = 6;
   public static final int PIECES = 7;
   public final float[] x = new float[7];
   public final float[] y = new float[7];
   public final float[] z = new float[7];
   public final float[] xRot = new float[7];
   public final float[] yRot = new float[7];
   public final float[] zRot = new float[7];
   public final float[] xScale = new float[7];
   public final float[] yScale = new float[7];
   public final float[] zScale = new float[7];
   public final float[] bend = new float[7];

   public d() {
      Arrays.fill(this.xScale, 1.0F);
      Arrays.fill(this.yScale, 1.0F);
      Arrays.fill(this.zScale, 1.0F);
   }

   public static d rest(float[][] var0) {
      d var1 = new d();

      for (int var2 = 0; var2 < 6; var2++) {
         var1.x[var2] = var0[var2][0];
         var1.y[var2] = var0[var2][1];
         var1.z[var2] = var0[var2][2];
      }

      return var1;
   }

   public d set(d var1) {
      System.arraycopy(var1.x, 0, this.x, 0, 7);
      System.arraycopy(var1.y, 0, this.y, 0, 7);
      System.arraycopy(var1.z, 0, this.z, 0, 7);
      System.arraycopy(var1.xRot, 0, this.xRot, 0, 7);
      System.arraycopy(var1.yRot, 0, this.yRot, 0, 7);
      System.arraycopy(var1.zRot, 0, this.zRot, 0, 7);
      System.arraycopy(var1.xScale, 0, this.xScale, 0, 7);
      System.arraycopy(var1.yScale, 0, this.yScale, 0, 7);
      System.arraycopy(var1.zScale, 0, this.zScale, 0, 7);
      System.arraycopy(var1.bend, 0, this.bend, 0, 7);
      return this;
   }

   public boolean finite() {
      for (int var1 = 0; var1 < 7; var1++) {
         float var2 = this.x[var1]
            + this.y[var1]
            + this.z[var1]
            + this.xRot[var1]
            + this.yRot[var1]
            + this.zRot[var1]
            + this.xScale[var1]
            + this.yScale[var1]
            + this.zScale[var1]
            + this.bend[var1];
         if (!Float.isFinite(var2)) {
            return false;
         }
      }

      return true;
   }
}
