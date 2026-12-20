package dev.uwuclient.packages.duels.ed;

import net.minecraft.class_1309;
import net.minecraft.class_3532;

final class e {
   private static final float COARSE = 15.0F;
   private static final float FINE = 3.75F;
   private static final int FINE_STEPS = 2;
   private static final int BEST_FEW = 3;
   static final float WORTH = 20.0F;
   private static final float UNSURE = 0.55F;
   private static final float KEEP = 1.12F;
   static final float LEAST_FLICK = 2.0F;
   private static final p TRY = new p();
   private static final p BRAKE = new p();
   private static final double[] V = new double[3];
   private static final float[] BEST_YAW = new float[3];
   private static final float[] BEST_SCORE = new float[3];
   private static final float[] AROUND = new float[3];
   private static final float[] AROUND_SCORE = new float[3];

   private e() {
   }

   static void plan(o var0, e.h var1, String var2, int var3, float var4, int var5, e.j var6) {
      var6.flick = false;
      var6.yaw = var1.serverYaw;
      var6.sure = false;
      fly(var0, var1, var1.serverYaw, false, var3, var6.straight);
      var6.straightScore = score(var6.straight, var1.body);
      var6.flight.copyFrom(var6.straight);
      var6.score = var6.straightScore;
      if (var1.steerable()) {
         switch (var2) {
            case "Pull":
               choose(var0, var1, var3, class_3532.method_15393(var1.serverYaw + 180.0F), var6);
               break;
            case "Sideways":
               sideways(var0, var1, var3, var5, var6);
               break;
            default:
               smart(var0, var1, var3, var4, var6);
         }
      }
   }

   private static void smart(o var0, e.h var1, int var2, float var3, e.j var4) {
      for (int var5 = 0; var5 < 3; var5++) {
         BEST_SCORE[var5] = -1.0F;
      }

      for (float var8 = 0.0F; var8 < 360.0F; var8 += 15.0F) {
         candidate(var0, var1, var2, var1.serverYaw + var8);
      }

      if (!(BEST_SCORE[0] < 11.0F)) {
         System.arraycopy(BEST_YAW, 0, AROUND, 0, 3);
         System.arraycopy(BEST_SCORE, 0, AROUND_SCORE, 0, 3);

         for (int var9 = 0; var9 < 3; var9++) {
            if (!(AROUND_SCORE[var9] < 11.0F)) {
               for (int var6 = -2; var6 <= 2; var6++) {
                  if (var6 != 0) {
                     candidate(var0, var1, var2, AROUND[var9] + var6 * 3.75F);
                  }
               }
            }
         }

         float var10 = BEST_YAW[0];
         float var11 = BEST_SCORE[0];
         if (!Float.isNaN(var3) && Math.abs(class_3532.method_15393(var3 - var10)) > 1.875F) {
            float var7 = rate(var0, var1, var2, var3);
            if (var7 * 1.12F >= var11) {
               var11 = var7;
               var10 = var3;
            }
         }

         float var12 = rate(var0, var1, var2, var1.serverYaw);
         if (!(var11 < 20.0F) && !(var11 <= var12 * 1.1F + 5.0F)) {
            fly(var0, var1, var10, false, var2, TRY);
            apply(var0, var1, var2, var10, sure(var0, var1, var10, var2, TRY), var4);
         }
      }
   }

   private static void sideways(o var0, e.h var1, int var2, int var3, e.j var4) {
      float var5 = var1.serverYaw + 90.0F;
      float var6 = var1.serverYaw - 90.0F;
      fly(var0, var1, var5, false, var2, TRY);
      float var7 = score(TRY, var1.body);
      double var8 = TRY.reach();
      boolean var10 = var7 > 0.0F && sure(var0, var1, var5, var2, TRY);
      fly(var0, var1, var6, false, var2, TRY);
      float var11 = score(TRY, var1.body);
      double var12 = TRY.reach();
      boolean var14 = var11 > 0.0F && sure(var0, var1, var6, var2, TRY);
      float var15 = settle(var7, var10, 0.0F, 0.0F);
      float var16 = settle(var11, var14, 0.0F, 0.0F);
      boolean var17;
      if (Math.abs(var15 - var16) > 5.0F) {
         var17 = var15 > var16;
      } else if (var3 != 0) {
         var17 = var3 > 0;
      } else {
         var17 = var8 >= var12;
      }

      apply(var0, var1, var2, var17 ? var5 : var6, var17 ? var10 : var14, var4);
   }

   private static void choose(o var0, e.h var1, int var2, float var3, e.j var4) {
      fly(var0, var1, var3, false, var2, TRY);
      boolean var5 = score(TRY, var1.body) > 0.0F && sure(var0, var1, var3, var2, TRY);
      apply(var0, var1, var2, var3, var5, var4);
   }

   private static void apply(o var0, e.h var1, int var2, float var3, boolean var4, e.j var5) {
      fly(var0, var1, var3, false, var2, var5.flight);
      var5.score = score(var5.flight, var1.body);
      var5.sure = var4;
      var5.yaw = class_3532.method_15393(var3);
      var5.flick = Math.abs(class_3532.method_15393(var3 - var1.serverYaw)) >= 2.0F;
   }

   private static void candidate(o var0, e.h var1, int var2, float var3) {
      float var4 = rate(var0, var1, var2, var3);
      if (var4 > 0.0F) {
         keep(var3, var4);
      }
   }

   private static float rate(o var0, e.h var1, int var2, float var3) {
      fly(var0, var1, var3, false, var2, TRY);
      float var4 = score(TRY, var1.body);
      if (var4 <= 0.0F) {
         return 0.0F;
      } else {
         var4 += Math.max(0.0F, 30.0F - Math.max(0, TRY.dangerAt)) * 0.5F;
         return settle(var4, sure(var0, var1, var3, var2, TRY), var1.serverYaw, var3);
      }
   }

   private static void keep(float var0, float var1) {
      if (!(var1 <= BEST_SCORE[2])) {
         int var2;
         for (var2 = 2; var2 > 0 && BEST_SCORE[var2 - 1] < var1; var2--) {
            BEST_SCORE[var2] = BEST_SCORE[var2 - 1];
            BEST_YAW[var2] = BEST_YAW[var2 - 1];
         }

         BEST_SCORE[var2] = var1;
         BEST_YAW[var2] = var0;
      }
   }

   private static boolean sure(o var0, e.h var1, float var2, int var3, p var4) {
      if (var4.danger == p.f.NONE) {
         return false;
      } else {
         fly(var0, var1, var2, true, var3, BRAKE);
         return BRAKE.danger != p.f.NONE && BRAKE.danger.ordinal() <= var4.danger.ordinal() + 1 && score(BRAKE, var1.body) >= score(var4, var1.body) * 0.5F;
      }
   }

   private static float settle(float var0, boolean var1, float var2, float var3) {
      return var0 <= 0.0F ? 0.0F : var0 * (var1 ? 1.0F : 0.55F) - Math.abs(class_3532.method_15393(var3 - var2)) * 0.02F;
   }

   static void fly(o var0, e.h var1, float var2, boolean var3, int var4, p var5) {
      double[] var6 = V;
      var6[0] = var1.vx;
      var6[1] = var1.vy;
      var6[2] = var1.vz;
      i.hit(var6, var1.attackerX, var1.attackerZ, var1.x, var1.z, var2, var1.extra, var1.onGround, var1.resistance);
      r.run(var0, var1.body, var1.x, var1.y, var1.z, var6[0], var6[1], var6[2], var1.onGround, var1.fallDistance, var3, var4, var5);
   }

   static float score(p var0, r.i var1) {
      if (var0.danger == p.f.NONE) {
         return 0.0F;
      } else {
         float var2 = switch (var0.danger) {
            case VOID -> 1000.0F;
            case LAVA -> 400.0F;
            case FIRE -> 60.0F;
            case WITHER -> 40.0F;
            case CACTUS, MAGMA, BERRIES -> 30.0F;
            case WEB -> 25.0F;
            default -> 0.0F;
         };
         if (var0.danger != p.f.VOID) {
            var2 += Math.min(var0.harm, 20.0F) * 20.0F;
         }

         if (var0.lethal) {
            var2 += 500.0F;
         }

         return var2;
      }
   }

static final class h {
      class_1309 target;
      double attackerX;
      double attackerZ;
      double x;
      double y;
      double z;
      double vx;
      double vy;
      double vz;
      boolean onGround;
      double fallDistance;
      double extra;
      double resistance;
      float serverYaw;
      final r.i body = new r.i();

      boolean steerable() {
         return this.extra > 0.0 && this.resistance < 1.0;
      }

}

   static final class j {
      boolean flick;
      float yaw;
      float score;
      boolean sure;
      final p flight = new p();
      final p straight = new p();
      float straightScore;

      void copyFrom(e.j var1) {
         this.flick = var1.flick;
         this.yaw = var1.yaw;
         this.score = var1.score;
         this.sure = var1.sure;
         this.flight.copyFrom(var1.flight);
         this.straight.copyFrom(var1.straight);
         this.straightScore = var1.straightScore;
      }

}
}
