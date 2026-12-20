package dev.uwuclient.o1;

public final class g {
   private static final float MAX_OVERSHOOT = 0.24F;
   private static final float LAUNCH = 3.0F;
   public static final float MIN_SCALE = 0.002F;
   private static final float DROP_HEIGHT = 1.15F;
   private static final float DROP_FALL = 0.42F;

   private g() {
   }

   public static g.e placed(g.o var0, float var1, float var2, g.e var3) {
      if (var1 >= 1.0F) {
         return var3.rest();
      } else {
         var1 = Math.max(var1, 0.0F);
         float var4 = placedGlow(var1);
         switch (var0) {
            case GROW:
               float var12 = spring(var1, var2);
               float var16 = 0.5F + 0.5F * spring(Math.min(var1 * 1.12F, 1.0F), var2 * 0.6F);
               return var3.set(var12, var16, 0.0F, 0.0F, var4);
            case TWIST:
               float var11 = spring(var1, var2);
               float var15 = 1.0F - var1;
               float var17 = (float) (-Math.PI / 2) * var15 * var15 * var15;
               return var3.set(var11, var11, var17, 0.0F, var4);
            case DROP:
               if (var1 < 0.42F) {
                  float var10 = var1 / 0.42F;
                  float var14 = 0.55F + 0.45F * (1.0F - (1.0F - var10) * (1.0F - var10));
                  float var7 = 0.14F * var10 * var10 * (0.4F + 0.6F * var2);
                  return var3.set(var14 * (1.0F + var7), var14 * (1.0F - 0.5F * var7), 0.0F, 1.15F * (1.0F - var10 * var10), var4);
               }

               float var9 = (var1 - 0.42F) / 0.58000004F;
               float var6 = (0.07F + 0.2F * var2) * (float)Math.exp(-4.2F * var9) * (float)Math.cos(8.482300314495253 * var9);
               var6 *= 1.0F - smoothstep(0.72F, 1.0F, var9);
               return var3.set(1.0F - var6, 1.0F + 0.5F * var6, 0.0F, 0.0F, var4);
            default:
               float var5 = spring(var1, var2);
               return var3.set(var5, var5, 0.0F, 0.0F, var4);
         }
      }
   }

   public static g.e broken(float var0, g.e var1) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      float var2;
      if (var0 < 0.22F) {
         var2 = 1.0F + 0.07F * (float)Math.sin(Math.PI * var0 / 0.22F);
      } else {
         float var3 = (var0 - 0.22F) / 0.78F;
         var2 = 1.0F - (float)Math.pow(var3, 1.6);
      }

      return var1.set(var2, var2, 0.0F, 0.0F, 0.85F * smoothstep(0.05F, 0.7F, var0));
   }

   static float placedGlow(float var0) {
      float var1 = 1.0F - smoothstep(0.0F, 0.85F, var0);
      return var1 * (float)Math.sqrt(var1);
   }

   public static float spring(float var0, float var1) {
      if (var0 <= 0.0F) {
         return 0.0F;
      } else if (var0 >= 1.0F) {
         return 1.0F;
      } else {
         float var2 = 0.24F * Math.clamp(var1, 0.0F, 1.0F);
         float var3;
         if (var2 < 0.001F) {
            var3 = 1.0F;
         } else {
            double var4 = Math.log(var2);
            var3 = (float)(-var4 / Math.sqrt(9.869604401089358 + var4 * var4));
         }

         float var9 = Math.max(5.4F / var3, 8.0F);
         double var5;
         if (var3 >= 0.999F) {
            var5 = (-1.0 + (3.0F - var9) * var0) * Math.exp(-var9 * var0);
         } else {
            double var7 = var9 * Math.sqrt(1.0 - var3 * var3);
            var5 = Math.exp(-var3 * var9 * var0) * (-Math.cos(var7 * var0) + (3.0F - var3 * var9) / var7 * Math.sin(var7 * var0));
         }

         float var10 = (float)(1.0 + var5);
         return var10 + (1.0F - var10) * smoothstep(0.8F, 1.0F, var0);
      }
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static final class e {
      public float along = 1.0F;
      public float across = 1.0F;
      public float turn;
      public float lift;
      public float glow;

      public g.e set(float var1, float var2, float var3, float var4, float var5) {
         this.along = Math.max(var1, 0.002F);
         this.across = Math.max(var2, 0.002F);
         this.turn = var3;
         this.lift = var4;
         this.glow = var5;
         return this;
      }

      public g.e rest() {
         return this.set(1.0F, 1.0F, 0.0F, 0.0F, 0.0F);
      }
   }

   public static enum o {
      POP,
      GROW,
      TWIST,
      DROP;

      public boolean fromFace() {
         return this == GROW || this == DROP;
      }
   }
}
