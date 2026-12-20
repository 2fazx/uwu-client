package dev.uwuclient.qe;

final class a {
   private static final float SURE = 38.0F;
   static volatile boolean odd;

   private a() {
   }

   static boolean takes(int var0, int var1, int var2, boolean var3, int var4, int var5, int var6) {
      int var7 = var3 ? var4 - var0 : var6 - var2;
      int var8 = var3 ? var6 - var2 : var4 - var0;
      return var7 == 0 && Math.abs(var8) <= 1 && Math.abs(var5 - var1) <= 1;
   }

   static boolean alongX(float var0) {
      double var1 = Math.toRadians(var0);
      return Math.abs(Math.sin(var1)) > Math.abs(Math.cos(var1));
   }

   static float straight(float var0, boolean var1) {
      float var2 = var1 ? 90.0F : 0.0F;
      return var2 + 180.0F * Math.round((var0 - var2) / 180.0F);
   }

   static boolean faces(float var0, boolean var1) {
      return Math.abs(var0 - straight(var0, var1)) < 38.0F;
   }
}
