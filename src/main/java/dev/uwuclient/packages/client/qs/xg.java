package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qs.t;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class xg {
   private static final float SETTLE = 12.0F;
   private static final float ATTITUDE = 11.0F;
   private static final float TRAVEL_UP = 0.03F;
   private static final float TRAVEL_DOWN = 0.06F;
   private float y;
   private float previousY;
   private float pitch;
   private float previousPitch;
   private float roll;
   private float previousRoll;
   private float landing;
   private float previousLanding;
   private final float[] travel = new float[4];
   private final float[] previousTravel = new float[4];
   private boolean airborne;
   private boolean ready;

   public void reset() {
      this.ready = false;
      this.airborne = false;
      this.y = this.previousY = this.pitch = this.previousPitch = this.roll = this.previousRoll = this.landing = this.previousLanding = 0.0F;

      for (int var1 = 0; var1 < 4; var1++) {
         this.travel[var1] = this.previousTravel[var1] = 0.0F;
      }
   }

   public void tick(class_310 var1, t.r var2, class_243 var3, float var4, double var5, boolean var7) {
      this.previousY = this.y;
      this.previousPitch = this.pitch;
      this.previousRoll = this.roll;
      this.previousLanding = this.landing;
      System.arraycopy(this.travel, 0, this.previousTravel, 0, 4);
      float var8 = 0.05F;
      if (!this.ready) {
         this.y = this.previousY = (float)var5;
         this.ready = true;
      }

      double var9 = Math.toRadians(var4);
      double var11 = Math.cos(var9);
      double var13 = Math.sin(var9);
      float[] var15 = new float[4];
      boolean[] var16 = new boolean[4];
      float var17 = 0.0F;
      int var18 = 0;

      for (int var19 = 0; var19 < 4; var19++) {
         t.a var20 = var2.wheels()[var19];
         if (var20 != null) {
            double var21 = var3.field_1352 + var11 * var20.center().x - var13 * var20.center().z;
            double var23 = var3.field_1350 + var13 * var20.center().x + var11 * var20.center().z;
            class_243 var25 = new class_243(var21, var5 + 1.15, var23);
            class_3965 var26 = var1.field_1687
               .method_17742(new class_3959(var25, var25.method_1031(0.0, -3.4, 0.0), class_3960.field_17558, class_242.field_1348, var1.field_1724));
            if (var26.method_17783() == class_240.field_1332) {
               var15[var19] = (float)var26.method_17784().field_1351;
               var16[var19] = true;
               var17 += var15[var19];
               var18++;
            }
         }
      }

      boolean var38 = var18 == 0;
      float var39 = var38 ? (float)var5 : var17 / var18;

      for (int var40 = 0; var40 < 4; var40++) {
         if (!var16[var40]) {
            var15[var40] = var39;
         }
      }

      boolean var43 = var2.wheels()[1] != null;
      float var41 = var43 ? (var15[0] + var15[1]) / 2.0F : var15[0];
      float var22 = var43 ? (var15[2] + var15[3]) / 2.0F : var15[2];
      float var42 = var43 ? (var15[0] + var15[2]) / 2.0F : var39;
      float var24 = var43 ? (var15[1] + var15[3]) / 2.0F : var39;
      float var44 = (var41 + var22) / 2.0F;
      boolean var27 = var38 || var7 && var5 - var44 > 2.4;
      float var28 = var27 ? (float)var5 : var44;
      if (var27) {
         this.y = var28;
         this.airborne = true;
      } else {
         this.y = this.y + (var28 - this.y) * (1.0F - (float)Math.exp(-var8 * 12.0F));
         if (Math.abs(var28 - this.y) < 0.002F) {
            this.y = var28;
         }

         if (this.airborne) {
            this.landing = 1.0F;
            this.airborne = false;
         }
      }

      this.landing = Math.max(0.0F, this.landing - var8 / 0.34F);
      float var29 = var27 ? 0.0F : (float)Math.atan2(var41 - var22, var2.wheelbase());
      float var30 = !var27 && var43 ? (float)Math.atan2(var42 - var24, Math.max(0.5F, var2.track())) : 0.0F;
      var29 = Math.clamp(var29, -0.3F, 0.3F);
      var30 = Math.clamp(var30, -0.22F, 0.22F);
      float var31 = 1.0F - (float)Math.exp(-var8 * 11.0F);
      this.pitch = this.pitch + (var29 - this.pitch) * var31;
      this.roll = this.roll + (var30 - this.roll) * var31;

      for (int var32 = 0; var32 < 4; var32++) {
         t.a var33 = var2.wheels()[var32];
         if (var33 != null) {
            float var34 = var33.center().z / Math.max(0.5F, var2.wheelbase() / 2.0F);
            float var35 = var43 ? var33.center().x / Math.max(0.3F, var2.track() / 2.0F) : 0.0F;
            float var36 = var44 + (var41 - var22) / 2.0F * var34 + (var42 - var24) / 2.0F * var35;
            float var37 = var27 ? -0.06F : Math.clamp(var15[var32] - var36, -0.06F, 0.03F);
            this.travel[var32] = this.travel[var32] + (var37 - this.travel[var32]) * (1.0F - (float)Math.exp(-var8 * 26.0F));
         }
      }
   }

   public float y(float var1) {
      return this.previousY + (this.y - this.previousY) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float pitch(float var1) {
      return this.previousPitch + (this.pitch - this.previousPitch) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float roll(float var1) {
      return this.previousRoll + (this.roll - this.previousRoll) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float travel(int var1, float var2) {
      return this.previousTravel[var1] + (this.travel[var1] - this.previousTravel[var1]) * Math.clamp(var2, 0.0F, 1.0F);
   }

   public float landing(float var1) {
      return this.previousLanding + (this.landing - this.previousLanding) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public boolean airborne() {
      return this.airborne;
   }

   public boolean ready() {
      return this.ready;
   }

}
