package dev.uwuclient.qe;

final class k {
   private final int count;
   private final int hunger;
   private final int deadline;
   private int ticks;
   private int waiting;

   k(int var1, int var2, int var3) {
      this.count = var1;
      this.hunger = var2;
      this.deadline = Math.max(32, var3) + 24;
   }

   k.q tick(int var1, int var2, boolean var3) {
      this.ticks++;
      if (var1 < this.count || var2 > this.hunger) {
         return k.q.ATE;
      } else if (this.waiting == 0 && var3 && this.ticks <= this.deadline) {
         return k.q.HOLD;
      } else if (++this.waiting <= 6) {
         return k.q.WAIT;
      } else {
         return this.ticks > this.deadline ? k.q.STALLED : k.q.INTERRUPTED;
      }
   }

   int ticks() {
      return this.ticks;
   }

   static enum q {
      HOLD,
      WAIT,
      ATE,
      INTERRUPTED,
      STALLED;
   }
}
