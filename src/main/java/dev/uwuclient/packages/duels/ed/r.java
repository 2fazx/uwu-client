package dev.uwuclient.packages.duels.ed;

import net.minecraft.class_238;
import net.minecraft.class_3532;

final class r {
   private static final double EPS = 1.0E-7;
   private static final int REST_TICKS = 5;
   static final int FIRE_DANGERS = 1;
   static final int FALL_DANGERS = 2;
   static final int OTHER_DANGERS = 4;
   static final int ALL_DANGERS = 7;
   private static final double[] MOVED = new double[3];
   private static final double[] STEP = new double[3];

   private r() {
   }

   static void run(
      o var0,
      r.i var1,
      double var2,
      double var4,
      double var6,
      double var8,
      double var10,
      double var12,
      boolean var14,
      double var15,
      boolean var17,
      int var18,
      p var19
   ) {
      var19.clear();
      var19.add(var2, var4, var6);
      double var20 = var1.halfWidth;
      double var22 = var1.height;
      int var24 = 0;
      int var25 = 0;
      boolean var26 = false;
      int var27 = 0;
      boolean var28 = false;

      for (int var29 = 1; var29 <= 72; var29++) {
         if (var1.player) {
            if (var8 * var8 + var12 * var12 < 9.0E-6) {
               var8 = 0.0;
               var12 = 0.0;
            }
         } else {
            if (Math.abs(var8) < 0.003) {
               var8 = 0.0;
            }

            if (Math.abs(var12) < 0.003) {
               var12 = 0.0;
            }
         }

         if (Math.abs(var10) < 0.003) {
            var10 = 0.0;
         }

         if (var10 > -0.5 && var15 > 1.0) {
            var15 = 1.0;
         }

         o.l var30 = var0.at(class_3532.method_15357(var2), class_3532.method_15357(var4 - 0.500001), class_3532.method_15357(var6));
         float var31 = var14 ? var30.friction : 1.0F;
         if (var17) {
            double var32 = Math.sqrt(var8 * var8 + var12 * var12);
            if (var32 > 1.0E-6) {
               double var34 = var14 ? 0.0216 / (var31 * var31 * var31) : 0.02;
               double var36 = Math.min(var32, var34) / var32;
               var8 -= var8 * var36;
               var12 -= var12 * var36;
            }
         }

         double[] var52 = MOVED;
         move(var0, var1, var2, var4, var6, var8, var10, var12, var14, var52);
         double var33 = var52[0];
         double var35 = var52[1];
         double var37 = var52[2];
         boolean var39 = !class_3532.method_20390(var8, var33);
         boolean var40 = !class_3532.method_20390(var12, var37);
         boolean var41 = var10 != var35;
         boolean var42 = var41 && var10 < 0.0;
         var2 += var33;
         var4 += var35;
         var6 += var37;
         var14 = var42;
         var19.add(var2, var4, var6);
         if (var4 < var0.minY()) {
            var19.danger = p.f.VOID;
            var19.dangerAt = var19.count - 1;
            var19.harm = Float.MAX_VALUE;
            var19.lethal = true;
            return;
         }

         int var43 = touching(var0, var2, var4, var6, var20, var22);
         if (var43 < 0) {
            var19.unknown = true;
            return;
         }

         if ((var43 & 64) != 0 || (var43 & 384) != 0) {
            var19.caught = true;
            if ((var43 & 64) != 0) {
               var19.surface = surface(var0, var2, var4, var6, var20, var22, 64);
            }

            if (var19.landing < 0) {
               var19.landing = var19.count - 1;
            }

            return;
         }

         if ((var43 & 1) != 0) {
            if ((var18 & 1) != 0 && !var1.fireImmune) {
               mark(var19, p.f.LAVA, var1.lavaHit * 2.0F + 1.0F, var1);
            }

            var19.surface = surface(var0, var2, var4, var6, var20, var22, 1);
            if (var19.landing < 0) {
               var19.landing = var19.count - 1;
            }

            return;
         }

         if ((var43 & 32) != 0) {
            if ((var18 & 4) != 0) {
               mark(var19, p.f.WEB, 0.0F, var1);
            }

            if (var19.landing < 0) {
               var19.landing = var19.count - 1;
            }

            return;
         }

         int var44 = var43 & ~var27;
         if ((var44 & 2) != 0 && (var18 & 1) != 0 && !var1.fireImmune) {
            mark(var19, p.f.FIRE, var1.pointHit + 2.0F, var1);
         }

         if ((var44 & 16) != 0 && (var18 & 4) != 0) {
            mark(var19, p.f.WITHER, 1.0F, var1);
         }

         if ((var44 & 4) != 0 && (var18 & 4) != 0) {
            mark(var19, p.f.CACTUS, var1.pointHit, var1);
         }

         if ((var44 & 8) != 0 && (var18 & 4) != 0 && var33 * var33 + var37 * var37 > 1.0E-5) {
            mark(var19, p.f.BERRIES, var1.pointHit, var1);
         } else {
            var44 &= -9;
         }

         var27 |= var44;
         if (var35 < 0.0) {
            var15 -= var35;
         }

         o.l var45 = var0.at(class_3532.method_15357(var2), class_3532.method_15357(var4 - 0.2), class_3532.method_15357(var6));
         if (var42) {
            if (!var26) {
               var26 = true;
               var19.landing = var19.count - 1;
            }

            if (var15 > 0.0) {
               float var46 = fallDamage(var1, var45, var15);
               if (var46 > 0.0F && (var18 & 2) != 0) {
                  var19.fallDamage += var46;
                  mark(var19, p.f.FALL, var46, var1);
               }
            }

            var15 = 0.0;
            if ((var45.ground & 1) != 0 && !var28 && !var1.sneaking && (var18 & 4) != 0 && !var1.fireImmune) {
               var28 = true;
               mark(var19, p.f.MAGMA, var1.pointHit, var1);
            }
         }

         if (var39) {
            var8 = 0.0;
         }

         if (var40) {
            var12 = 0.0;
         }

         if (var41) {
            if (var42 && var45.landing == 3 && !var1.sneaking) {
               var10 = -var10;
            } else if (var42 && var45.landing == 2 && !var1.sneaking) {
               var10 = -var10 * 0.66F;
            } else {
               var10 = 0.0;
            }
         }

         o.l var53 = var0.at(class_3532.method_15357(var2), class_3532.method_15357(var4 - 0.500001), class_3532.method_15357(var6));
         float var47 = var53.speed;
         var8 *= var47;
         var12 *= var47;
         var10 = (var10 - var1.gravity) * 0.98;
         float var48 = var31 * 0.91F;
         var8 *= var48;
         var12 *= var48;
         if (var42) {
            var25++;
            var24 = var8 * var8 + var12 * var12 < 1.0E-5 ? var24 + 1 : 0;
            if (var24 >= 2 || var25 > 5) {
               return;
            }
         } else {
            var25 = 0;
         }
      }

      if (!var14 && var15 > var1.safeFall && (var18 & 2) != 0 && !var1.fallImmune) {
         float var51 = class_3532.method_15357((var15 - var1.safeFall) * var1.fallMultiplier) * var1.fallKept;
         if (var51 > 0.0F) {
            var19.fallDamage += var51;
            mark(var19, p.f.FALL, var51, var1);
         }
      }
   }

   private static void mark(p var0, p.f var1, float var2, r.i var3) {
      if (var0.danger == p.f.NONE || var1.ordinal() < var0.danger.ordinal()) {
         var0.danger = var1;
         var0.dangerAt = var0.count - 1;
      }

      var0.harm += var2;
      if (var0.harm >= var3.life) {
         var0.lethal = true;
      }
   }

   static float fallDamage(r.i var0, o.l var1, double var2) {
      if (var0.fallImmune) {
         return 0.0F;
      } else {
         double var4 = var2;
         float var6 = 1.0F;
         switch (var1.landing) {
            case 1:
               var6 = 0.2F;
               break;
            case 2:
               var4 = var2 * 0.5;
               break;
            case 3:
               if (!var0.sneaking) {
                  return 0.0F;
               }
               break;
            case 4:
               var4 = var2 + 2.5;
               var6 = 2.0F;
         }

         int var7 = class_3532.method_15357((var4 + 1.0E-6 - var0.safeFall) * var6 * var0.fallMultiplier);
         return var7 <= 0 ? 0.0F : var7 * var0.fallKept;
      }
   }

   private static void move(o var0, r.i var1, double var2, double var4, double var6, double var8, double var10, double var12, boolean var14, double[] var15) {
      double var16 = var1.halfWidth;
      double var18 = var1.height;
      double var20 = var2 - var16;
      double var24 = var6 - var16;
      double var26 = var2 + var16;
      double var28 = var4 + var18;
      double var30 = var6 + var16;
      collideAll(var0, var20, var4, var24, var26, var28, var30, var8, var10, var12, var15);
      double var32 = var15[0];
      double var34 = var15[1];
      double var36 = var15[2];
      boolean var38 = var8 != var32;
      boolean var39 = var12 != var36;
      boolean var40 = var10 != var34 && var10 < 0.0;
      if (var1.stepHeight > 0.0F && (var40 || var14) && (var38 || var39)) {
         double[] var41 = STEP;
         double var42 = var40 ? var34 : 0.0;
         double var44 = collideAxis(var0, 1, var20, var4 + var42, var24, var26, var28 + var42, var30, var1.stepHeight);
         double var46 = 0.0;
         double var48 = 0.0;
         double var50 = var4 + var42 + var44;
         double var52 = var28 + var42 + var44;
         if (Math.abs(var8) < Math.abs(var12)) {
            var48 = collideAxis(var0, 2, var20, var50, var24, var26, var52, var30, var12);
            var46 = collideAxis(var0, 0, var20, var50, var24 + var48, var26, var52, var30 + var48, var8);
         } else {
            var46 = collideAxis(var0, 0, var20, var50, var24, var26, var52, var30, var8);
            var48 = collideAxis(var0, 2, var20 + var46, var50, var24, var26 + var46, var52, var30, var12);
         }

         double var54 = collideAxis(var0, 1, var20 + var46, var50, var24 + var48, var26 + var46, var52, var30 + var48, -var44);
         var41[0] = var46;
         var41[1] = var42 + var44 + var54;
         var41[2] = var48;
         if (var46 * var46 + var48 * var48 > var32 * var32 + var36 * var36) {
            var15[0] = var41[0];
            var15[1] = var41[1];
            var15[2] = var41[2];
         }
      }
   }

   private static void collideAll(
      o var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17, double[] var19
   ) {
      double var20 = var15 == 0.0 ? 0.0 : collideAxis(var0, 1, var1, var3, var5, var7, var9, var11, var15);
      var3 += var20;
      var9 += var20;
      double var22;
      double var24;
      if (Math.abs(var13) < Math.abs(var17)) {
         var24 = var17 == 0.0 ? 0.0 : collideAxis(var0, 2, var1, var3, var5, var7, var9, var11, var17);
         var22 = var13 == 0.0 ? 0.0 : collideAxis(var0, 0, var1, var3, var5 + var24, var7, var9, var11 + var24, var13);
      } else {
         var22 = var13 == 0.0 ? 0.0 : collideAxis(var0, 0, var1, var3, var5, var7, var9, var11, var13);
         var24 = var17 == 0.0 ? 0.0 : collideAxis(var0, 2, var1 + var22, var3, var5, var7 + var22, var9, var11, var17);
      }

      var19[0] = var22;
      var19[1] = var20;
      var19[2] = var24;
   }

   static double collideAxis(o var0, int var1, double var2, double var4, double var6, double var8, double var10, double var12, double var14) {
      if (Math.abs(var14) < 1.0E-7) {
         return 0.0;
      } else {
         double var16 = var2;
         double var18 = var8;
         double var20 = var4;
         double var22 = var10;
         double var24 = var6;
         double var26 = var12;
         switch (var1) {
            case 0:
               if (var14 > 0.0) {
                  var18 = var8 + var14;
               } else {
                  var16 = var2 + var14;
               }
               break;
            case 1:
               if (var14 > 0.0) {
                  var22 = var10 + var14;
               } else {
                  var20 = var4 + var14;
               }
               break;
            default:
               if (var14 > 0.0) {
                  var26 = var12 + var14;
               } else {
                  var24 = var6 + var14;
               }
         }

         int var28 = class_3532.method_15357(var16 - 1.0E-7);
         int var29 = class_3532.method_15357(var18 + 1.0E-7);
         int var30 = class_3532.method_15357(var20 - 1.0E-7) - 1;
         int var31 = class_3532.method_15357(var22 + 1.0E-7);
         int var32 = class_3532.method_15357(var24 - 1.0E-7);
         int var33 = class_3532.method_15357(var26 + 1.0E-7);

         for (int var34 = var28; var34 <= var29; var34++) {
            for (int var35 = var32; var35 <= var33; var35++) {
               for (int var36 = var30; var36 <= var31; var36++) {
                  o.l var37 = var0.at(var34, var36, var35);
                  if (var37.solid()) {
                     for (class_238 var41 : var37.boxes) {
                        double var42 = var34 + var41.field_1323;
                        double var44 = var34 + var41.field_1320;
                        double var46 = var36 + var41.field_1322;
                        double var48 = var36 + var41.field_1325;
                        double var50 = var35 + var41.field_1321;
                        double var52 = var35 + var41.field_1324;

                        var14 = switch (var1) {
                           case 0 -> {
                              if (var10 > var46 + 1.0E-7 && var4 < var48 - 1.0E-7 && var12 > var50 + 1.0E-7 && var6 < var52 - 1.0E-7) {
                                 if (var14 > 0.0 && var8 <= var42 + 1.0E-7) {
                                    yield Math.min(var14, Math.max(0.0, var42 - var8));
                                 } else if (var14 < 0.0 && var2 >= var44 - 1.0E-7) {
                                    yield Math.max(var14, Math.min(0.0, var44 - var2));
                                 }
                              }
                              yield var14;
                           }
                           case 1 -> {
                              if (var8 > var42 + 1.0E-7 && var2 < var44 - 1.0E-7 && var12 > var50 + 1.0E-7 && var6 < var52 - 1.0E-7) {
                                 if (var14 > 0.0 && var10 <= var46 + 1.0E-7) {
                                    yield Math.min(var14, Math.max(0.0, var46 - var10));
                                 } else if (var14 < 0.0 && var4 >= var48 - 1.0E-7) {
                                    yield Math.max(var14, Math.min(0.0, var48 - var4));
                                 }
                              }
                              yield var14;
                           }
                           default -> {
                              if (var8 > var42 + 1.0E-7 && var2 < var44 - 1.0E-7 && var10 > var46 + 1.0E-7 && var4 < var48 - 1.0E-7) {
                                 if (var14 > 0.0 && var12 <= var50 + 1.0E-7) {
                                    yield Math.min(var14, Math.max(0.0, var50 - var12));
                                 } else if (var14 < 0.0 && var6 >= var52 - 1.0E-7) {
                                    yield Math.max(var14, Math.min(0.0, var52 - var6));
                                 }
                              }
                              yield var14;
                           }
                        };

                        if (Math.abs(var14) < 1.0E-7) {
                           return 0.0;
                        }
                     }
                  }
               }
            }
         }

         return var14;
      }
   }

   private static double surface(o var0, double var1, double var3, double var5, double var7, double var9, int var11) {
      double var12 = var3;

      for (int var14 = class_3532.method_15357(var1 - var7); var14 <= class_3532.method_15357(var1 + var7); var14++) {
         for (int var15 = class_3532.method_15357(var5 - var7); var15 <= class_3532.method_15357(var5 + var7); var15++) {
            for (int var16 = class_3532.method_15357(var3) - 1; var16 <= class_3532.method_15357(var3 + var9); var16++) {
               o.l var17 = var0.at(var14, var16, var15);
               if ((var17.touch & var11) != 0) {
                  var12 = Math.max(var12, (double)(var16 + var17.fluid));
               }
            }
         }
      }

      return var12;
   }

   private static int touching(o var0, double var1, double var3, double var5, double var7, double var9) {
      double var11 = var1 - var7 + 0.001;
      double var13 = var1 + var7 - 0.001;
      double var15 = var3 + 0.001;
      double var17 = var3 + var9 - 0.001;
      double var19 = var5 - var7 + 0.001;
      double var21 = var5 + var7 - 0.001;
      int var23 = 0;

      for (int var24 = class_3532.method_15357(var11); var24 <= class_3532.method_15357(var13); var24++) {
         for (int var25 = class_3532.method_15357(var19); var25 <= class_3532.method_15357(var21); var25++) {
            for (int var26 = class_3532.method_15357(var15); var26 <= class_3532.method_15357(var17); var26++) {
               o.l var27 = var0.at(var24, var26, var25);
               if (var27.unknown) {
                  return -1;
               }

               int var28 = var27.touch;
               if (var28 != 0) {
                  if ((var28 & 65) != 0 && var26 + var27.fluid < var15) {
                     var28 &= -66;
                  }

                  if ((var28 & 256) != 0 && var26 != class_3532.method_15357(var3)) {
                     var28 &= -257;
                  }

                  var23 |= var28;
               }
            }
         }
      }

      return var23;
   }

static final class i {
      double halfWidth = 0.3;
      double height = 1.8;
      boolean player = true;
      double gravity = 0.08;
      double safeFall = 3.0;
      double fallMultiplier = 1.0;
      float fallKept = 1.0F;
      float lavaHit = 4.0F;
      float pointHit = 1.0F;
      boolean fallImmune;
      boolean fireImmune;
      boolean sneaking;
      float stepHeight = 0.6F;
      float life = 20.0F;

}
}