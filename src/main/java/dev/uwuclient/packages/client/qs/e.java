package dev.uwuclient.packages.client.qs;


public final class e {
   private e.n state = e.n.ABSENT;
   private float boarding;
   private float previousBoarding;
   private float yaw;
   private float previousYaw;
   private float speed;
   private float steering;
   private float time;
   private float enterSeconds = 0.45F;

   public void summon(float var1) {
      this.state = e.n.PARKED;
      this.boarding = this.previousBoarding = this.speed = this.steering = this.time = 0.0F;
      this.yaw = this.previousYaw = var1;
   }

   public boolean enter(boolean var1) {
      return this.enter(var1, 0.45F);
   }

   public boolean enter(boolean var1, float var2) {
      if (this.state == e.n.PARKED && var1) {
         this.state = e.n.RIDING;
         this.enterSeconds = Math.max(0.1F, var2);
         return true;
      } else {
         return false;
      }
   }

   public void leave() {
      if (this.state == e.n.RIDING) {
         this.state = e.n.PARKED;
      }
   }

   public void clear() {
      this.state = e.n.ABSENT;
      this.boarding = this.previousBoarding = this.speed = this.steering = this.time = 0.0F;
   }

   public e.n state() {
      return this.state;
   }

   public boolean riding() {
      return this.state == e.n.RIDING;
   }

   public boolean visible() {
      return this.state != e.n.ABSENT;
   }

   public void tick(float var1, float var2, float var3, boolean var4) {
      this.tick(var1, var2, var3, var4, 12.0F);
   }

   public void tick(float var1, float var2, float var3, boolean var4, float var5) {
      if (this.visible() && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         float var6 = Math.min(var1, 0.1F);
         this.time += var6;
         this.previousBoarding = this.boarding;
         this.previousYaw = this.yaw;
         float var7 = this.riding() ? 1.0F : 0.0F;
         this.boarding = var4 ? var7 : approach(this.boarding, var7, var6 / (this.riding() ? this.enterSeconds : 0.45F));
         float var8 = this.riding() && Float.isFinite(var2) ? Math.clamp(var2, 0.0F, 40.0F) : 0.0F;
         this.speed = this.speed + (var8 - this.speed) * (1.0F - (float)Math.exp(-var6 * 9.0F));
         float var9 = this.riding() && Float.isFinite(var3) ? wrap(var3 - this.yaw) : 0.0F;
         float var10 = Float.isFinite(var5) ? Math.clamp(var5, 1.0F, 30.0F) : 12.0F;
         float var11 = var9 * (1.0F - (float)Math.exp(-var6 * var10));
         this.yaw += var11;
         this.steering = this.steering + (Math.clamp(var9 / 40.0F, -1.0F, 1.0F) - this.steering) * (1.0F - (float)Math.exp(-var6 * 8.0F));
      }
   }

   public void tickDriving(float var1, float var2, float var3, float var4, boolean var5) {
      this.tick(var1, var2, var3, var5);
      if (this.riding() && Float.isFinite(var1) && !(var1 <= 0.0F)) {
         if (Float.isFinite(var3)) {
            this.yaw = this.previousYaw + wrap(var3 - this.previousYaw);
         }

         if (Float.isFinite(var4)) {
            this.steering = Math.clamp(var4, -1.0F, 1.0F);
         }
      }
   }

   public float boarding(float var1) {
      return this.previousBoarding + (this.boarding - this.previousBoarding) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float yaw(float var1) {
      return this.previousYaw + wrap(this.yaw - this.previousYaw) * Math.clamp(var1, 0.0F, 1.0F);
   }

   public float speed() {
      return this.speed;
   }

   public float steering() {
      return this.steering;
   }

   public float time(float var1) {
      return this.time + Math.clamp(var1, 0.0F, 1.0F) * 0.05F;
   }

   public static float wrap(float var0) {
      return ((var0 + 180.0F) % 360.0F + 360.0F) % 360.0F - 180.0F;
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

public static enum n {
      ABSENT,
      PARKED,
      RIDING;

}
}
