package dev.uwuclient.packages.client.e8;

import java.util.random.RandomGenerator;

final class s {
   static final int LOW_FOOD = 6;
   static final int MIN_GAP = 400;
   private final RandomGenerator random;
   private long tick;
   private long nextAt = -1L;
   private long lastAt = -400L;
   private boolean hungry;

   s(RandomGenerator var1) {
      this.random = var1;
   }

   boolean tick(int var1) {
      this.tick++;
      boolean var2 = var1 <= 6;
      if (this.nextAt < 0L) {
         this.hungry = var2;
         this.nextAt = this.tick + (var2 ? this.between(30, 60) : this.ordinaryDelay());
      } else if (var2 != this.hungry) {
         this.hungry = var2;
         this.nextAt = var2 ? Math.min(this.nextAt, this.tick + this.between(30, 60)) : this.tick + this.ordinaryDelay();
      }

      if (this.tick >= this.nextAt && this.tick - this.lastAt >= 400L) {
         this.lastAt = this.tick;
         this.nextAt = this.tick + (var2 ? this.between(600, 1000) : this.ordinaryDelay());
         return true;
      } else {
         return false;
      }
   }

   void reset() {
      this.tick = 0L;
      this.nextAt = -1L;
      this.lastAt = -400L;
      this.hungry = false;
   }

   private int ordinaryDelay() {
      return this.between(3600, 6000);
   }

   private int between(int var1, int var2) {
      return this.random.nextInt(var1, var2 + 1);
   }

}
