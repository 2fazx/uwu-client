package dev.uwuclient.ex;

public final class z {
   private static final float STEP = 0.004166667F;
   private float value;
   private float velocity;
   private float target;
   private final float stiffness;
   private final float damping;

   public z(float var1, float var2, float var3) {
      this.value = var1;
      this.target = var1;
      this.stiffness = var2;
      this.damping = var3;
   }

   public static z smooth(float var0) {
      return new z(var0, 220.0F, 30.0F);
   }

   public static z snappy(float var0) {
      return new z(var0, 420.0F, 30.0F);
   }

   public static z bouncy(float var0) {
      return new z(var0, 260.0F, 14.0F);
   }

   public z target(float var1) {
      this.target = var1;
      return this;
   }

   public z snap(float var1) {
      this.value = var1;
      this.target = var1;
      this.velocity = 0.0F;
      return this;
   }

   public z impulse(float var1) {
      this.velocity += var1;
      return this;
   }

   public float update(float var1) {
      var1 = Math.min(var1, 0.1F);

      while (var1 > 0.0F) {
         float var2 = Math.min(var1, 0.004166667F);
         float var3 = -this.stiffness * (this.value - this.target) - this.damping * this.velocity;
         this.velocity += var3 * var2;
         this.value = this.value + this.velocity * var2;
         var1 -= var2;
      }

      if (this.settled()) {
         this.value = this.target;
         this.velocity = 0.0F;
      }

      return this.value;
   }

   public float value() {
      return this.value;
   }

   public float target() {
      return this.target;
   }

   public boolean settled() {
      return Math.abs(this.value - this.target) < 1.0E-4F && Math.abs(this.velocity) < 0.001F;
   }
}
