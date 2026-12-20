package dev.uwuclient.ei;

final class b {
   static final int MAX_POINTS = 256;
   static final int MAX_STROKES = 48;
   static final int LINE = 0;
   static final int DOT = 1;
   final float[] x = new float[256];
   final float[] y = new float[256];
   final float[] z = new float[256];
   final float[] width = new float[256];
   final float[] reach = new float[256];
   final float[] core = new float[256];
   final float[] glow = new float[256];
   final float[] opacity = new float[256];
   final float[] white = new float[256];
   final int[] coreColour = new int[256];
   final int[] glowColour = new int[256];
   int points;
   final int[] first = new int[48];
   final int[] count = new int[48];
   final int[] kind = new int[48];
   final boolean[] closed = new boolean[48];
   final float[] sparkle = new float[48];
   int strokes;
   private int open = -1;

   void clear() {
      this.points = 0;
      this.strokes = 0;
      this.open = -1;
   }

   boolean begin(int var1, boolean var2, float var3) {
      if (this.strokes < 48 && this.points < 256) {
         this.open = this.strokes;
         this.first[this.open] = this.points;
         this.count[this.open] = 0;
         this.kind[this.open] = var1;
         this.closed[this.open] = var2;
         this.sparkle[this.open] = var3;
         return true;
      } else {
         this.open = -1;
         return false;
      }
   }

   void end() {
      int var1 = this.open;
      this.open = -1;
      if (var1 >= 0) {
         int var2 = this.count[var1];
         if (var2 != 0 && (this.kind[var1] != 0 || var2 >= 2)) {
            this.strokes = var1 + 1;
         } else {
            this.points = this.first[var1];
         }
      }
   }

   void point(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, int var11) {
      if (this.open >= 0 && this.points < 256) {
         int var12 = this.points++;
         this.x[var12] = var1;
         this.y[var12] = var2;
         this.z[var12] = var3;
         this.width[var12] = var4;
         this.reach[var12] = var5;
         this.core[var12] = var6;
         this.glow[var12] = var7;
         this.opacity[var12] = var8;
         this.white[var12] = var9;
         this.coreColour[var12] = var10;
         this.glowColour[var12] = var11;
         this.count[this.open]++;
      }
   }
}
