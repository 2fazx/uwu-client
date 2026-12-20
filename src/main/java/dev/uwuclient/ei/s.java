package dev.uwuclient.ei;

import org.joml.Vector3f;

final class s {
   static final float GAP = 4.0F;
   private static final float BACK = 9.0F;
   private float back = 9.0F;
   private static final float APPEAR = 1.0F;
   private static final float VANISH = 0.55F;
   private float time;
   private float frozen = -1.0F;
   private float presence;
   private float flash;
   private float flourish;
   private float spin;
   private final Vector3f axis = new Vector3f(0.0F, 1.0F, 0.0F);
   private final Vector3f velocity = new Vector3f();
   private final Vector3f target = new Vector3f();
   private boolean settled;
   private float wobbleX;
   private float wobbleZ;
   private float wobbleVX;
   private float wobbleVZ;
   private boolean hurt;
   private int kicks;
   private float rise;
   private double lastX;
   private double lastY;
   private double lastZ;
   private boolean tracked;
   private float windX;
   private float windZ;
   private final Vector3f a = new Vector3f();
   private final Vector3f b = new Vector3f();
   private final Vector3f u = new Vector3f();

   float time() {
      return this.time;
   }

   float presence() {
      return this.presence;
   }

   boolean visible() {
      return this.presence > 0.0F;
   }

   void update(float var1, boolean var2, a var3, double var4, double var6, double var8, float var10, boolean var11) {
      var1 = Math.clamp(var1, 0.0F, 0.1F);
      this.time = this.frozen >= 0.0F ? this.frozen : this.time + var1;
      boolean var12 = var3 != null && var3.dying;
      float var13 = this.presence;
      if (var2 && !var12) {
         this.presence = Math.min(1.0F, this.presence + var1 / 1.0F);
      } else if (!var12) {
         this.presence = Math.max(0.0F, this.presence - var1 / 0.55F);
      }

      if (var13 < 1.0F && this.presence >= 1.0F) {
         this.flash = 1.0F;
      }

      this.flash = Math.max(0.0F, this.flash - var1 / 0.9F);
      this.flourish = Math.max(0.0F, this.flourish - var1 / 1.1F);
      this.spin = this.spin + var1 * (0.1F + 5.0F * this.flourish * this.flourish);
      if (var12) {
         this.rise += var1;
         if (this.rise > 1.8F) {
            this.presence = 0.0F;
         }
      } else {
         this.rise = 0.0F;
      }

      if (var3 == null) {
         this.settled = false;
         this.tracked = false;
      } else {
         this.wind(var1, var4, var6, var8);
         if (var3.hurt && !this.hurt) {
            float var14 = (this.kicks++ & 1) == 0 ? 1.0F : -1.0F;
            this.wobbleVX += 2.0F * var14;
            this.wobbleVZ = this.wobbleVZ + 1.4F * (this.kicks % 3 == 0 ? -var14 : var14);
         }

         this.hurt = var3.hurt;
         int var25 = Math.max(1, (int)Math.ceil(var1 / 0.008333334F));
         float var15 = var1 / var25;
         float var16 = 16.3F;
         float var17 = 0.18F;

         for (int var18 = 0; var18 < var25; var18++) {
            this.wobbleVX = this.wobbleVX + (-var16 * var16 * this.wobbleX - 2.0F * var17 * var16 * this.wobbleVX) * var15;
            this.wobbleVZ = this.wobbleVZ + (-var16 * var16 * this.wobbleZ - 2.0F * var17 * var16 * this.wobbleVZ) * var15;
            this.wobbleX = this.wobbleX + this.wobbleVX * var15;
            this.wobbleZ = this.wobbleZ + this.wobbleVZ * var15;
         }

         this.aim(var3, var10, var11);
         if (!this.settled) {
            this.axis.set(this.target);
            this.velocity.zero();
            this.settled = true;
         } else {
            float var26 = 11.0F;
            float var19 = 0.55F;

            for (int var20 = 0; var20 < var25; var20++) {
               float var21 = var26 * var26 * (this.target.x - this.axis.x) - 2.0F * var19 * var26 * this.velocity.x;
               float var22 = var26 * var26 * (this.target.y - this.axis.y) - 2.0F * var19 * var26 * this.velocity.y;
               float var23 = var26 * var26 * (this.target.z - this.axis.z) - 2.0F * var19 * var26 * this.velocity.z;
               this.velocity.add(var21 * var15, var22 * var15, var23 * var15);
               this.axis.add(this.velocity.x * var15, this.velocity.y * var15, this.velocity.z * var15);
            }

            if (this.axis.lengthSquared() < 1.0E-6F) {
               this.axis.set(this.target);
            }

            this.axis.normalize();
         }
      }
   }

   private void aim(a var1, float var2, boolean var3) {
      float var4 = 0.0F;
      float var5 = 1.0F;
      float var6 = 0.0F;
      if (var1.upsideDown || var1.pictured) {
         var4 = var1.bodyUpX;
         var5 = var1.bodyUpY;
         var6 = var1.bodyUpZ;
      }

      float var7 = var2 * (!var1.gliding && !var1.swimming ? 1.0F : 0.35F);
      Vector3f var8 = this.target.set(var4 + (var1.upX - var4) * var7, var5 + (var1.upY - var5) * var7, var6 + (var1.upZ - var6) * var7);
      if (var8.lengthSquared() < 1.0E-4F) {
         var8.set(var4, var5, var6);
      }

      var8.normalize();
      Vector3f var9 = this.a.set(var1.forwardX, var1.forwardY, var1.forwardZ);
      var9.sub(var8.x * var9.dot(var8), var8.y * var9.dot(var8), var8.z * var9.dot(var8));
      if (var9.lengthSquared() < 1.0E-4F) {
         var9.set(1.0F, 0.0F, 0.0F);
      }

      var9.normalize();
      Vector3f var10 = var8.cross(var9, this.b).normalize();
      float var11 = (float)Math.sqrt(this.windX * this.windX + this.windZ * this.windZ);
      float var12 = Math.min(var11 * 0.035F, 0.14F);
      float var13 = var11 > 0.001F ? -this.windX / var11 : 0.0F;
      float var14 = var11 > 0.001F ? -this.windZ / var11 : 0.0F;
      float var15 = var3 ? 0.022F * (float)Math.sin(this.time * 0.83F) : 0.0F;
      float var16 = var3 ? 0.018F * (float)Math.sin(this.time * 0.61F + 1.7F) : 0.0F;
      float var17 = this.wobbleX + var15;
      float var18 = this.wobbleZ + var16;
      var8.add(var9.x * var17 + var10.x * var18 + var13 * var12, var9.y * var17 + var10.y * var18, var9.z * var17 + var10.z * var18 + var14 * var12)
         .normalize();
   }

   private void wind(float var1, double var2, double var4, double var6) {
      if (this.tracked && !(var1 <= 0.0F)) {
         double var8 = var2 - this.lastX;
         double var10 = var6 - this.lastZ;
         this.lastX = var2;
         this.lastY = var4;
         this.lastZ = var6;
         if (var8 * var8 + var10 * var10 > 4.0) {
            this.windX = this.windZ = 0.0F;
         } else {
            float var12 = 1.0F - (float)Math.exp(-var1 * 6.0F);
            this.windX = this.windX + ((float)(var8 / var1) - this.windX) * var12;
            this.windZ = this.windZ + ((float)(var10 / var1) - this.windZ) * var12;
         }
      } else {
         this.tracked = true;
         this.lastX = var2;
         this.lastY = var4;
         this.lastZ = var6;
         this.windX = this.windZ = 0.0F;
      }
   }

   float place(a var1, h var2, float var3, float var4, boolean var5, e.m var6, e.j var7) {
      Vector3f var8 = this.u.set(this.axis);
      Vector3f var9 = this.a.set(var1.forwardX, var1.forwardY, var1.forwardZ);
      var9.sub(var8.x * var9.dot(var8), var8.y * var9.dot(var8), var8.z * var9.dot(var8));
      if (var9.lengthSquared() < 1.0E-4F) {
         var9.set(Math.abs(var8.x) < 0.9F ? 1.0F : 0.0F, Math.abs(var8.x) < 0.9F ? 0.0F : 1.0F, 0.0F);
         var9.sub(var8.x * var9.dot(var8), var8.y * var9.dot(var8), var8.z * var9.dot(var8));
      }

      var9.normalize();
      Vector3f var10 = var8.cross(var9, this.b).normalize();
      float var11 = (float)Math.toRadians(this.back);
      float var12 = (float)Math.cos(var11);
      float var13 = (float)Math.sin(var11);
      float var14 = var8.x * var12 - var9.x * var13;
      float var15 = var8.y * var12 - var9.y * var13;
      float var16 = var8.z * var12 - var9.z * var13;
      var9.set(var9.x * var12 + var8.x * var13, var9.y * var12 + var8.y * var13, var9.z * var12 + var8.z * var13);
      var8.set(var14, var15, var16);
      if (var2.lean != 0.0F) {
         var11 = (float)Math.toRadians(var2.lean);
         var12 = (float)Math.cos(var11);
         var13 = (float)Math.sin(var11);
         var14 = var8.x * var12 + var10.x * var13;
         var15 = var8.y * var12 + var10.y * var13;
         var16 = var8.z * var12 + var10.z * var13;
         var10.set(var10.x * var12 - var8.x * var13, var10.y * var12 - var8.y * var13, var10.z * var12 - var8.z * var13);
         var8.set(var14, var15, var16);
      }

      var7.size = var3 * Math.clamp(var1.halfWidth * 1.12F / 5.2F, 1.0F, 1.45F);
      var11 = var5 ? 0.45F * (0.5F + 0.5F * (float)Math.sin(this.time * 1.55F)) + 0.1F * (0.5F + 0.5F * (float)Math.sin(this.time * 2.9F + 1.3F)) : 0.0F;
      var12 = 4.0F * var4 + (0.5F + var2.below) * var7.size + var11;
      var13 = var1.reach(var8.x, var8.y, var8.z) + var12 * var1.px;
      var14 = var1.cx + var8.x * var13;
      var15 = var1.cy + var8.y * var13;
      var16 = var1.cz + var8.z * var13;
      float var17 = 1.0F;
      if (this.rise > 0.0F) {
         float var18 = Math.min(1.0F, this.rise / 1.6F);
         var15 += (1.0F - (1.0F - var18) * (1.0F - var18)) * 15.0F * var1.px;
         var17 = 1.0F - e.smooth(0.7F, 1.7F, this.rise);
      }

      var6.cx = var14;
      var6.cy = var15;
      var6.cz = var16;
      var6.basis(var9.x, var9.y, var9.z, var8.x, var8.y, var8.z, var10.x, var10.y, var10.z);
      var6.px = var1.px;
      var6.spin = this.spin;
      var7.time = this.time;
      var7.reveal = this.presence;
      var7.flash = this.flash;
      var7.flourish = this.flourish;
      return var17;
   }

   void leanBack(float var1) {
      this.back = var1;
   }

   void flourish() {
      this.flourish = 1.0F;
   }

   void shiver() {
      this.wobbleVX += 2.0F;
      this.wobbleVZ--;
   }

   void appear() {
      this.presence = 0.0F;
   }

   void freeze(float var1) {
      this.frozen = var1;
      if (var1 >= 0.0F) {
         this.time = var1;
      }
   }
}
