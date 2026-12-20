package dev.uwuclient.qe;

import dev.uwuclient.loader.api.winter.B2;
import java.util.Locale;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2902.class_2903;

final class dw {
   private static final double FLY_FROM = 48.0;
   private static final double STRETCH = 30.0;
   private static final int MOST_TROUBLE = 7;
   private static final double COME_DOWN = 130.0;
   private static final double ANYWHERE = 1.0E9;
   private static final float[] THROW_YAWS = new float[]{0.0F, 35.0F, -35.0F, 70.0F, -70.0F, 110.0F, -110.0F, 150.0F, -150.0F};
   private static final float[] THROW_PITCHES = new float[]{-62.0F, -82.0F};
   private static final double THROW = 14.0;
   private final dz digger;
   private final dx riptide = new dx();
   private final dl approach = new dl();
   private final double[] glide = new double[6];
   private dw.d state = dw.d.IDLE;
   private double x;
   private double z;
   private double within;
   private boolean mayFly;
   private int flights;
   private int trouble;
   private int ticks;
   private int launches;
   private int launchAt;
   private int airTicks;
   private float[] aim;
   private int near;
   private double best;
   private String why = "";
   private static final int SEA = 62;

   dw(dz var1) {
      this.digger = var1;
   }

   dw.d state() {
      return this.state;
   }

   String why() {
      return this.why;
   }

   boolean working() {
      return this.state == dw.d.FLYING || this.state == dw.d.WALKING || this.state == dw.d.LAUNCH || this.state == dw.d.SINKING;
   }

   boolean flying() {
      return this.state == dw.d.FLYING;
   }

   double x() {
      return this.x;
   }

   double z() {
      return this.z;
   }

   double left(class_746 var1) {
      return Math.hypot(this.x - var1.method_23317(), this.z - var1.method_23321());
   }

   void to(class_310 var1, class_746 var2, dp var3, dd var4, double var5, double var7, double var9) {
      boolean var11 = this.state == dw.d.FLYING;
      this.x = var5;
      this.z = var7;
      this.within = var9;
      this.mayFly = var4.elytra.get();
      this.trouble = 0;
      this.flights = 0;
      this.launches = 0;
      this.best = Double.MAX_VALUE;
      this.why = "";
      if (var11 && var2.method_6128() && dev.uwuclient.om.l.guestFlying()) {
         this.fly(var1, var4);
      } else {
         this.choose(var1, var2, var3, var4);
      }
   }

   private void fly(class_310 var1, dd var2) {
      this.near = 0;
      dev.uwuclient.om.l.guest(var1, this.x, this.z, var2.camera, this::push);
      this.state = dw.d.FLYING;
   }

   private boolean push(class_310 var1, class_746 var2, double var3, boolean var5) {
      boolean var6 = var2.method_18798().method_1033() < 1.75;
      return this.riptide.tick(var1, var2, dh.kit(), dh.module(), var6 && !var5 && var3 > 260.0);
   }

   void land(class_746 var1) {
      class_243 var2 = var1.method_18798();
      double var3 = 30.0 / Math.max(0.3, var2.method_37267());
      this.x = var1.method_23317() + var2.field_1352 * var3;
      this.z = var1.method_23321() + var2.field_1350 * var3;
      this.within = 1.0E9;
      this.mayFly = false;
      this.why = "";
      this.state = dw.d.SINKING;
   }

   boolean landing() {
      return this.state == dw.d.SINKING && this.within == 1.0E9;
   }

   void stop(class_310 var1) {
      this.riptide.stop(var1);
      if (this.state == dw.d.FLYING) {
         dev.uwuclient.om.l.guestOff();
      }

      if (this.state == dw.d.WALKING) {
         this.digger.stop();
      }

      this.state = dw.d.IDLE;
   }

   private void choose(class_310 var1, class_746 var2, dp var3, dd var4) {
      double var5 = this.left(var2);
      if (var5 <= this.within && !var2.method_6128()) {
         this.state = this.within == 1.0E9 ? dw.d.IDLE : dw.d.THERE;
      } else {
         boolean var7 = this.mayFly && this.flights < 3 && var5 > (this.flights == 0 ? 48.0 : 70.0) && var3.gliding && var3.elytraUses >= 40;
         if (var7 && var2.method_5799()) {
            if (this.launches < 2
               && this.riptide.can(var2, var3, var4)
               && var1.field_1687 != null
               && var1.field_1687.method_8314(class_1944.field_9284, class_2338.method_49638(var2.method_33571())) >= 6) {
               this.launches++;
               this.launchAt = this.ticks;
               this.airTicks = 0;
               this.state = dw.d.LAUNCH;
               return;
            }
         } else if (var7 && var3.rockets >= 2 && var1.field_1687 != null && openSky(var1.field_1687, var2)) {
            this.flights++;
            this.fly(var1, var4);
            return;
         }

         if (var2.method_6128() && !var2.method_5799()) {
            this.state = dw.d.SINKING;
         } else {
            this.state = dw.d.WALKING;
            this.stretch(var1, var2, var3);
         }
      }
   }

   private void launch(class_310 var1, class_746 var2, dp var3, dd var4) {
      if (var2.method_6128()) {
         this.flights++;
         this.fly(var1, var4);
      } else {
         boolean var5 = this.riptide.sinceThrow() < 45;
         if (!var5 && (this.aim == null || this.ticks % 5 == 0)) {
            this.aim = this.aim(var2);
         }

         if (this.ticks - this.launchAt <= 220 && var3.gliding && var4.elytra.get() && this.aim != null) {
            float var7 = this.aim[0];
            boolean var6;
            if (var5 && !var2.method_5799() && !var2.method_24828()) {
               this.airTicks++;
               var6 = this.airTicks >= 2 && this.airTicks % 2 == 0;
               B2.m16(var7, -25.0F);
               this.riptide.tick(var1, var2, var3, var4, false);
            } else {
               this.airTicks = 0;
               B2.m16(var7, this.aim[1]);
               this.riptide.tick(var1, var2, var3, var4, !var5 && !var2.method_5777(class_3486.field_15517));
               var6 = var2.method_5799();
            }

            B2.m13(false, false, false, false, var6, false);
         } else {
            this.launches = this.aim == null ? 2 : this.launches;
            this.riptide.stop(var1);
            this.choose(var1, var2, var3, var4);
         }
      }
   }

   private float[] aim(class_746 var1) {
      b var2 = dh.ground();
      if (var2 == null) {
         return null;
      } else {
         float var3 = (float)Math.toDegrees(Math.atan2(-(this.x - var1.method_23317()), this.z - var1.method_23321()));

         for (float var7 : THROW_PITCHES) {
            for (float var11 : THROW_YAWS) {
               if (room(var2, var1, var3 + var11, var7)) {
                  return new float[]{var3 + var11, var7};
               }
            }
         }

         return null;
      }
   }

   private static boolean room(q var0, class_746 var1, float var2, float var3) {
      double var4 = Math.toRadians(var2);
      double var6 = Math.toRadians(var3);
      double var8 = -Math.sin(var4) * Math.cos(var6);
      double var10 = -Math.sin(var6);
      double var12 = Math.cos(var4) * Math.cos(var6);

      for (double var14 = 1.0; var14 <= 14.0; var14 += 0.5) {
         double var16 = var1.method_23317() + var8 * var14;
         double var18 = var1.method_23318() + var10 * var14;
         double var20 = var1.method_23321() + var12 * var14;

         for (int var22 = class_3532.method_15357(var18); var22 <= class_3532.method_15357(var18 + 1.3); var22++) {
            for (int var23 = class_3532.method_15357(var16 - 0.45); var23 <= class_3532.method_15357(var16 + 0.45); var23++) {
               for (int var24 = class_3532.method_15357(var20 - 0.45); var24 <= class_3532.method_15357(var20 + 0.45); var24++) {
                  byte var25 = var0.at(var23, var22, var24);
                  if (var25 != 0 && var25 != 8) {
                     return false;
                  }
               }
            }
         }
      }

      return true;
   }

   private void stretch(class_310 var1, class_746 var2, dp var3) {
      class_638 var4 = var1.field_1687;
      double var5 = this.left(var2);
      double var7 = Math.min(var5, Math.max(12.0, 30.0 - this.trouble * 4.0));
      double var9 = Math.atan2(this.z - var2.method_23321(), this.x - var2.method_23317());
      double var11 = this.trouble == 0 ? 0.0 : Math.toRadians(32.0 * ((this.trouble + 1) / 2)) * (this.trouble % 2 == 0 ? -1 : 1);
      int var13 = class_3532.method_15357(var2.method_23317() + Math.cos(var9 + var11) * var7);
      int var14 = class_3532.method_15357(var2.method_23321() + Math.sin(var9 + var11) * var7);
      class_2338 var15 = var4 == null ? null : dry(var4, var13, var14, var5 <= var7 + 1.0 ? 5 : 9, true);
      if (var15 == null) {
         this.hindered(var1, var2, var3, "only water that way");
      } else {
         int var16 = var2.method_31478();
         this.digger
            .to(
               var2,
               var3,
               var15.method_10263(),
               var15.method_10264(),
               var15.method_10260(),
               1,
               Math.min(var16, var15.method_10264()) - 10,
               Math.max(var16, var15.method_10264()) + 12,
               16
            );
      }
   }

   private void hindered(class_310 var1, class_746 var2, dp var3, String var4) {
      if (++this.trouble > 7) {
         this.state = dw.d.FAILED;
         this.why = var4;
         this.digger.stop();
      } else {
         if (var1.field_1687 != null) {
            this.stretch(var1, var2, var3);
         }
      }
   }

   void tick(class_310 var1, class_746 var2, dp var3, dd var4) {
      this.ticks++;
      if (this.state == dw.d.FLYING) {
         if (dev.uwuclient.om.l.guestFlying()) {
            if (var2.method_6128() && this.left(var2) < 130.0) {
               dl.v var10 = this.down(var2);
               this.near++;
               double var6 = Math.max(6.0, this.within * 0.7) + Math.max(0, this.near - 70) * 0.25;
               if (var10 != null && var10.safe() && var10.miss() < Math.min(45.0, var6)) {
                  this.riptide.stop(var1);
                  dev.uwuclient.om.l.guestOff();
                  this.state = dw.d.SINKING;
               }
            }
         } else {
            String var9 = dev.uwuclient.om.l.guestWord();
            this.riptide.stop(var1);
            if (var9.equals("You took over")) {
               this.state = dw.d.FAILED;
               this.why = var9;
            } else {
               this.choose(var1, var2, var3, var4);
            }
         }
      } else if (this.state == dw.d.LAUNCH) {
         this.launch(var1, var2, var3, var4);
      } else if (this.state != dw.d.SINKING) {
         if (this.state == dw.d.WALKING) {
            if (var2.method_6128() && !var2.method_5799()) {
               this.digger.stop();
               this.state = dw.d.SINKING;
            } else {
               double var8 = this.left(var2);
               if (var8 <= this.within && var2.method_24828()) {
                  this.digger.stop();
                  this.state = dw.d.THERE;
               } else {
                  this.digger.tick(var1, var2, var3);
                  if (this.digger.state() == dz.m.THERE) {
                     if (var8 < this.best - 6.0) {
                        this.best = var8;
                        this.trouble = 0;
                     } else if (++this.trouble > 7) {
                        this.state = dw.d.FAILED;
                        this.why = "no way there over land";
                        return;
                     }

                     this.choose(var1, var2, var3, var4);
                     if (this.digger.state() == dz.m.PLANNING) {
                        this.digger.coast(var2);
                     }
                  } else if (this.digger.state() == dz.m.STUCK) {
                     this.hindered(var1, var2, var3, this.digger.why());
                  }
               }
            }
         }
      } else {
         if (var2.method_6128() && !var2.method_5799()) {
            dl.v var5 = this.down(var2);
            B2.m15(true);
            B2.m13(false, false, false, false, false, false);
            if (var5 != null) {
               B2.m16(var5.yaw(), var5.pitch());
            }
         } else if (var2.method_24828() || var2.method_5799()) {
            this.choose(var1, var2, var3, var4);
         }
      }
   }

   private dl.v down(class_746 var1) {
      b var2 = dh.ground();
      if (var2 == null) {
         return null;
      } else {
         class_243 var3 = var1.method_18798();
         this.glide[0] = var1.method_23317();
         this.glide[1] = var1.method_23318();
         this.glide[2] = var1.method_23321();
         this.glide[3] = var3.field_1352;
         this.glide[4] = var3.field_1351;
         this.glide[5] = var3.field_1350;
         return this.approach.best(this.glide, var1.method_36454(), var1.method_36455(), d3.view(), this.x, this.z, var2);
      }
   }

   static boolean openSky(class_638 var0, class_746 var1) {
      class_2338 var2 = class_2338.method_49638(var1.method_33571());
      return var0.method_8314(class_1944.field_9284, var2) >= 12
         && var0.method_8624(class_2903.field_13203, var2.method_10263(), var2.method_10260()) <= var2.method_10264() + 1;
   }

   private static Integer land(class_638 var0, int var1, int var2, boolean var3) {
      class_2818 var4 = var0.method_2935().method_12126(var1 >> 4, var2 >> 4, false);
      if (var4 != null && !var4.method_12223()) {
         int var5 = var4.method_12005(class_2903.field_13203, var1 & 15, var2 & 15);
         class_2339 var6 = new class_2339(var1, var5, var2);
         int var7 = Integer.MIN_VALUE;

         for (int var8 = 0; var8 < 24 && var6.method_10264() > var0.method_31607(); var8++) {
            class_2680 var9 = var4.method_8320(var6);
            if (!var9.method_26227().method_15769()) {
               return null;
            }

            if (d_.of(var9) != 0 && !var9.method_26164(class_3481.field_15475) && !var9.method_26164(class_3481.field_15503)) {
               byte var10 = d_.of(var9);
               int var11 = var6.method_10264() + 1;
               return var10 != 9 && var10 != 4 && var10 != 10 && var7 != var11 && (var3 || !afloat(var4, var6)) ? var11 : null;
            }

            var7 = var9.method_26164(class_3481.field_15475) ? var6.method_10264() : var7;
            var6.method_10100(0, -1, 0);
         }

         return null;
      } else {
         return null;
      }
   }

   private static boolean afloat(class_2818 var0, class_2339 var1) {
      int var2 = Math.max(var0.method_31607(), Math.max(var1.method_10264() - 24, Math.min(var1.method_10264() - 10, 54)));

      while (var1.method_10264() >= var2) {
         class_2680 var3 = var0.method_8320(var1);
         if (var3.method_26164(class_3481.field_15467) || !var3.method_26227().method_15769()) {
            return true;
         }

         var1.method_10100(0, -1, 0);
      }

      return false;
   }

   static class_2338 dry(class_638 var0, int var1, int var2, int var3, boolean var4) {
      return dry(var0, var1, var2, var3, var4, null);
   }

   static class_2338 dry(class_638 var0, int var1, int var2, int var3, boolean var4, d7 var5) {
      for (int var6 = 0; var6 <= var3; var6 += var6 < 40 ? 1 : 4) {
         int var7 = var6 < 40 ? 1 : 4;

         for (int var8 = -var6; var8 <= var6; var8 += var7) {
            for (int var9 = -var6; var9 <= var6; var9 += Math.abs(var8) == var6 ? var7 : Math.max(1, 2 * var6)) {
               if (var5 == null || var5.contains(var1 + var8, var2 + var9)) {
                  Integer var10 = land(var0, var1 + var8, var2 + var9, var4);
                  if (var10 != null
                     && land(var0, var1 + var8 + 1, var2 + var9, var4) != null
                     && land(var0, var1 + var8 - 1, var2 + var9, var4) != null
                     && land(var0, var1 + var8, var2 + var9 + 1, var4) != null
                     && land(var0, var1 + var8, var2 + var9 - 1, var4) != null) {
                     return new class_2338(var1 + var8, var10, var2 + var9);
                  }
               }
            }
         }
      }

      return null;
   }

   String describe(class_746 var1) {
      return this.state
         + String.format(Locale.ROOT, " to %.0f %.0f, %.0f left, trouble %d", this.x, this.z, this.left(var1), this.trouble)
         + (this.why.isEmpty() ? "" : " (" + this.why + ")");
   }

   static enum d {
      IDLE,
      LAUNCH,
      FLYING,
      SINKING,
      WALKING,
      THERE,
      FAILED;
   }
}
