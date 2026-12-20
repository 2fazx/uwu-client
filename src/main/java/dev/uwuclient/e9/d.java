package dev.uwuclient.e9;

public final class d {
   public static final int LANDING = 0;
   public static final int STEP = 1;
   public static final int BLAST = 2;
   public static final float MAX_RISE = 0.25F;
   public static final float MAX_SINK = 0.45F;
   static final float FRONT_SPEED = 12.0F;
   static final float PERIOD = 0.4F;
   static final float DAMPING = 0.17F;
   static final float CALM = 0.35F;
   static final float FULL = 1.45F;
   static final float STEP_REACH = 1.25F;
   static final float STEP_PRESS = 0.045F;
   static final float STEP_RELEASE = 0.26F;
   static final float LEVEL_NEAR = 0.6F;
   static final float LEVEL_FAR = 2.1F;
   static final float GLOW_TIME = 0.4F;
   private static final float TAU = (float) (Math.PI * 2);
   private static final float STEP_PEAK = pressPeak();

   private d() {
   }

   static float level(double var0) {
      return 1.0F - smoothstep(0.6F, 2.1F, (float)Math.abs(var0));
   }

   public static float sink(d.h var0, double var1, double var3, double var5, double var7) {
      float var9 = (float)(var7 - var0.born);
      if (var9 <= 0.0F) {
         return 0.0F;
      } else {
         float var10 = distance(var0, var1, var3);
         float var11 = var0.amplitude(var10);
         if (var11 <= 0.0F) {
            return 0.0F;
         } else {
            var11 *= level(var5 - var0.floor);
            if (var0.kind == 1) {
               return var11 * press(var9);
            } else {
               float var12 = var9 - var0.arrival(var10);
               return var12 <= 0.0F ? 0.0F : var11 * swing(var12);
            }
         }
      }
   }

   public static float shine(d.h var0, double var1, double var3, double var5, double var7) {
      float var9 = (float)(var7 - var0.born);
      if (var9 <= 0.0F) {
         return 0.0F;
      } else {
         float var10 = distance(var0, var1, var3);
         float var11 = var0.amplitude(var10);
         if (var11 <= 0.0F) {
            return 0.0F;
         } else {
            float var12 = Math.min(var11 / 0.12F, 1.0F) * level(var5 - var0.floor);
            if (var0.kind == 1) {
               return var12 * 0.5F * press(var9);
            } else {
               float var13 = var9 - var0.arrival(var10);
               return var13 <= 0.0F ? 0.0F : var12 * smoothstep(0.0F, 0.035F, var13) * (float)Math.exp(-var13 / 0.4F);
            }
         }
      }
   }

   static float swing(float var0) {
      return (float)(Math.sin((float) (Math.PI * 2) * var0 / 0.4F) * Math.exp(-var0 / 0.17F));
   }

   static float press(float var0) {
      return (float)((1.0 - Math.exp(-var0 / 0.045F)) * Math.exp(-var0 / 0.26F)) / STEP_PEAK;
   }

   private static float pressPeak() {
      double var0 = 0.045F;
      double var2 = 0.26F;
      double var4 = var0 * Math.log((var0 + var2) / var0);
      return (float)((1.0 - Math.exp(-var4 / var0)) * Math.exp(-var4 / var2));
   }

   public static float turn(d.h var0, double var1, double var3) {
      double var5 = Math.atan2(var3 - var0.z, var1 - var0.x) / (float) (Math.PI * 2);
      double var7 = var5 + var0.hue;
      return (float)(var7 - Math.floor(var7));
   }

   static float distance(d.h var0, double var1, double var3) {
      double var5 = var1 - var0.x;
      double var7 = var3 - var0.z;
      return (float)Math.sqrt(var5 * var5 + var7 * var7);
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public static final class h {
      public final double x;
      public final double z;
      public final double floor;
      public final double born;
      public final float reach;
      public final float depth;
      public final float hue;
      public final int kind;
      final float travel;

      public h(double var1, double var3, double var5, double var7, float var9, float var10, float var11, int var12) {
         this.x = var1;
         this.z = var3;
         this.floor = var5;
         this.born = var7;
         this.reach = Math.max(var9, 0.5F);
         this.depth = var10;
         this.hue = var11;
         this.kind = var12;
         this.travel = 2.0F * this.reach / 12.0F;
      }

      public float life() {
         return this.kind == 1 ? 1.3F : this.travel + 1.02F;
      }

      public boolean alive(double var1) {
         return var1 - this.born < this.life();
      }

      public float extent() {
         return this.kind == 1 ? 1.75F : this.reach;
      }

      public float front(float var1) {
         if (this.kind == 1) {
            return 1.25F;
         } else {
            float var2 = Math.clamp(var1 / this.travel, 0.0F, 1.0F);
            return this.reach * (1.0F - (1.0F - var2) * (1.0F - var2));
         }
      }

      float arrival(float var1) {
         return var1 >= this.reach ? Float.POSITIVE_INFINITY : this.travel * (1.0F - (float)Math.sqrt(1.0F - var1 / this.reach));
      }

      float amplitude(float var1) {
         if (this.kind == 1) {
            return this.depth * (1.0F - d.smoothstep(0.3F, 1.25F, var1));
         } else if (var1 >= this.reach) {
            return 0.0F;
         } else {
            float var2 = var1 / this.reach;
            return this.depth * d.smoothstep(0.35F, 1.45F, var1) * (float)Math.pow(1.0F - var2 * var2, 1.2F);
         }
      }
   }
}
