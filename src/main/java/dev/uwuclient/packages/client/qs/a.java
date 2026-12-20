package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qs.t;

public final class a {
   private boolean riding;
   private t.r spec;
   private int gear = 1;
   private float startup;
   private float throttle;
   private float launch;
   private float rpm;
   private float pitch;
   private float bank;
   private float lean;
   private float stunt;
   private float heave;
   private float heaveSpeed;
   private float brake;
   private float oldStartup;
   private float oldThrottle;
   private float oldRpm;
   private float oldPitch;
   private float oldBank;
   private float oldLean;
   private float oldStunt;
   private float oldHeave;
   private float oldBrake;
   private float shiftTime;
   private float shiftCooldown;
   private float actionCooldown;
   private float actionAge = -1.0F;
   private float previousSpeed;
   private float direction;

   public void enter(t.r var1) {
      this.reset();
      this.spec = var1;
      this.riding = true;
   }

   public void leave() {
      this.riding = false;
      this.actionAge = -1.0F;
      this.launch = 0.0F;
   }

   public void reset() {
      this.riding = false;
      this.gear = 1;
      this.startup = this.throttle = this.launch = this.rpm = this.pitch = this.bank = this.lean = this.stunt = this.heave = this.heaveSpeed = this.brake = 0.0F;
      this.oldStartup = this.oldThrottle = this.oldRpm = this.oldPitch = this.oldBank = this.oldLean = this.oldStunt = this.oldHeave = this.oldBrake = 0.0F;
      this.shiftTime = this.shiftCooldown = this.actionCooldown = this.previousSpeed = this.direction = 0.0F;
      this.actionAge = -1.0F;
   }

   private int gears() {
      byte var10000;
      if (this.spec == null) {
         var10000 = 5;
      } else {
         switch (this.spec.kind()) {
            case BICYCLE:
               var10000 = 1;
               break;
            case QUAD:
               var10000 = 4;
               break;
            default:
               var10000 = 6;
         }
      }

      return var10000;
   }

   public void tick(float var1, boolean var2, t.r var3, float var4, float var5, float var6, float var7, float var8, boolean var9, float var10) {
      if (Float.isFinite(var1) && !(var1 <= 0.0F)) {
         var1 = Math.min(0.1F, var1);
         this.riding = var2;
         this.spec = var3;
         this.snapshot();
         var4 = Float.isFinite(var4) ? Math.clamp(var4, -1.0F, 1.0F) : 0.0F;
         var5 = Float.isFinite(var5) ? Math.clamp(var5, 0.0F, 40.0F) : 0.0F;
         var7 = Float.isFinite(var7) ? Math.clamp(var7, -1.0F, 1.0F) : 0.0F;
         var8 = Float.isFinite(var8) ? Math.clamp(var8, 0.4F, 5.0F) : 1.6F;
         this.shiftTime = Math.max(0.0F, this.shiftTime - var1);
         this.shiftCooldown = Math.max(0.0F, this.shiftCooldown - var1);
         this.actionCooldown = Math.max(0.0F, this.actionCooldown - var1);
         boolean var11 = var3.hasEngine();
         this.startup = approach(this.startup, this.riding ? 1.0F : 0.0F, var1 / (var11 ? 1.05F : 0.25F));
         float var12 = this.riding ? Math.abs(var4) : 0.0F;
         if (var12 > 0.01F && this.direction != 0.0F && Math.signum(var4) != this.direction) {
            this.launch = 0.0F;
         }

         if (var12 > 0.01F) {
            this.direction = Math.signum(var4);
         }

         if (this.riding && var12 > 0.01F && this.startup > 0.7F) {
            this.launch = Math.min(1.0F, this.launch + var1 / var8);
         } else {
            this.launch = Math.max(0.0F, this.launch - var1 * 2.8F);
         }

         this.throttle = follow(this.throttle, var12 * smooth(this.startup), var1, var12 > this.throttle ? 8.0F : 13.0F);
         boolean var13 = this.riding && Math.abs(var6) > 0.15F && var4 != 0.0F && Math.signum(var4) != Math.signum(var6);
         this.brake = follow(this.brake, var13 ? 1.0F : 0.0F, var1, var13 ? 16.0F : 11.0F);
         if (this.actionAge >= 0.0F && this.riding) {
            this.actionAge += var1;
            float var14 = var3.kind() == t.j.MOTORBIKE ? 2.4F : 1.15F;
            float var15 = this.actionAge / var14;
            this.stunt = var15 < 0.26F ? smooth(var15 / 0.26F) : (var15 < 0.51F ? 1.0F : 1.0F - smooth((var15 - 0.51F) / 0.49F));
            if (var15 >= 1.0F) {
               this.stunt = 0.0F;
               this.actionAge = -1.0F;
            }
         } else {
            this.stunt = follow(this.stunt, 0.0F, var1, 12.0F);
            if (this.stunt < 0.001F) {
               this.stunt = 0.0F;
            }

            if (!this.riding) {
               this.actionAge = -1.0F;
            }
         }

         float var32 = 5.6F;
         float var33 = var5 / var32;
         float var16 = 0.14F + Math.min(1.0F, var33 / (0.22F + this.gear * 0.16F)) * 0.68F + this.throttle * 0.14F;
         if (!var9 && this.riding && var11 && this.startup >= 0.99F && this.shiftCooldown <= 0.0F) {
            if (var16 > 0.88F && var33 > 0.12F && this.gear < this.gears()) {
               this.changeGear(this.gear + 1);
            } else if (var16 < 0.32F && this.gear > 1) {
               this.changeGear(this.gear - 1);
            }
         }

         float var17 = 1.0F - 0.38F * (this.shiftTime / 0.25F);
         var16 = (var16 * var17 + (var11 ? this.stunt * 0.72F : 0.0F)) * smooth(this.startup);
         this.rpm = follow(this.rpm, this.riding ? Math.clamp(var16, 0.0F, 1.0F) : 0.0F, var1, 10.0F);
         float var18 = (var5 - this.previousSpeed) / var1;
         this.previousSpeed = var5;
         boolean var19 = var3.bike();
         float var20 = var19 ? 0.024F : 0.006F;
         float var21 = var19 ? 0.075F : 0.02F;
         this.pitch = follow(
            this.pitch,
            this.riding ? Math.clamp(-var18 * var20 * Math.signum(var6 == 0.0F ? 1.0F : var6), -var21, var21) + this.brake * (var19 ? 0.05F : 0.012F) : 0.0F,
            var1,
            8.0F
         );
         float var22 = var7 * Math.min(1.0F, var33 * 1.25F);
         this.bank = follow(this.bank, this.riding && !var19 ? -var22 * 0.02F : 0.0F, var1, 7.0F);
         float var23 = 0.0F;
         if (this.riding && var19) {
            float var24 = Math.max(1.6F, var3.wheelbase() * 1.25F / (float)Math.tan(Math.max(0.02F, Math.toRadians(var3.turnAngle()) * Math.abs(var7))));
            float var25 = (float)Math.atan2(var5 * var5, var24 * 9.8F);
            float var26 = var3.kind() == t.j.MOTORBIKE ? 0.62F : 0.16F;
            var23 = Math.signum(var7) * Math.min(var26, var25) * (Math.abs(var7) > 0.02F ? 1 : 0);
         }

         this.lean = follow(this.lean, var23, var1, 6.0F);
         float var35 = 170.0F;
         float var36 = 15.0F;
         this.heaveSpeed = this.heaveSpeed + (-var35 * this.heave - var36 * this.heaveSpeed) * var1;
         this.heaveSpeed -= var10 * 2.2F * var1 * 20.0F;
         this.heave = Math.clamp(this.heave + this.heaveSpeed * var1, var19 ? -0.09F : -0.03F, var19 ? 0.06F : 0.025F);
      }
   }

   public boolean shift(int var1) {
      if (this.riding && this.spec != null && this.spec.hasEngine() && !(this.startup < 0.8F) && !(this.shiftTime > 0.0F) && var1 != 0) {
         int var2 = Math.clamp((long)(this.gear + Integer.signum(var1)), 1, this.gears());
         if (var2 == this.gear) {
            return false;
         } else {
            this.changeGear(var2);
            return true;
         }
      } else {
         return false;
      }
   }

   private void changeGear(int var1) {
      this.gear = var1;
      this.shiftTime = 0.25F;
      this.shiftCooldown = 0.9F;
   }

   public boolean action() {
      if (this.riding && !(this.startup < 0.7F) && !(this.actionCooldown > 0.0F)) {
         this.actionAge = 0.0F;
         this.actionCooldown = this.spec != null && this.spec.kind() == t.j.MOTORBIKE ? 2.6F : 1.5F;
         return true;
      } else {
         return false;
      }
   }

   public float inputScale(boolean var1) {
      if (!this.riding) {
         return 1.0F;
      } else {
         float var10000;
         if (var1) {
            switch (this.gear) {
               case 1:
                  var10000 = 0.3F;
                  break;
               case 2:
                  var10000 = 0.48F;
                  break;
               case 3:
                  var10000 = 0.67F;
                  break;
               case 4:
                  var10000 = 0.84F;
                  break;
               default:
                  var10000 = 1.0F;
            }
         } else {
            var10000 = 1.0F;
         }

         float var2 = var10000;
         return Math.clamp(
            (0.045F + 0.955F * (float)Math.pow(smooth(this.launch), 1.35))
               * var2
               * smooth((this.startup - 0.55F) / 0.45F)
               * (1.0F - 0.32F * this.shiftTime / 0.25F),
            0.0F,
            1.0F
         );
      }
   }

   public int gear() {
      return this.gear;
   }

   public float cooldown() {
      return this.actionCooldown;
   }

   public float startup(float var1) {
      return lerp(this.oldStartup, this.startup, var1);
   }

   public float throttle(float var1) {
      return lerp(this.oldThrottle, this.throttle, var1);
   }

   public float rpm(float var1) {
      return lerp(this.oldRpm, this.rpm, var1);
   }

   public float pitch(float var1) {
      return lerp(this.oldPitch, this.pitch, var1);
   }

   public float bank(float var1) {
      return lerp(this.oldBank, this.bank, var1);
   }

   public float lean(float var1) {
      return lerp(this.oldLean, this.lean, var1);
   }

   public float stunt(float var1) {
      return lerp(this.oldStunt, this.stunt, var1);
   }

   public float heave(float var1) {
      return lerp(this.oldHeave, this.heave, var1);
   }

   public float brake(float var1) {
      return lerp(this.oldBrake, this.brake, var1);
   }

   private void snapshot() {
      this.oldStartup = this.startup;
      this.oldThrottle = this.throttle;
      this.oldRpm = this.rpm;
      this.oldPitch = this.pitch;
      this.oldBank = this.bank;
      this.oldLean = this.lean;
      this.oldStunt = this.stunt;
      this.oldHeave = this.heave;
      this.oldBrake = this.brake;
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * Math.clamp(var2, 0.0F, 1.0F);
   }

   private static float smooth(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

   private static float follow(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 * var3));
   }

}
