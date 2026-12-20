package dev.uwuclient.packages.duels.o_.m;


final class l {
   private int sentAt;
   private int pendingUntil;
   private int hurtAt;
   private int fireAt;
   private int popAt;
   private int popDue;
   private l.r sentSource;
   private float weight;

   l() {
      this.reset();
   }

   void reset() {
      this.sentAt = this.pendingUntil = this.hurtAt = this.fireAt = this.popAt = this.popDue = -1000;
      this.sentSource = l.r.OTHER;
      this.weight = Float.POSITIVE_INFINITY;
   }

   void sent(int var1, int var2, l.r var3, float var4, boolean var5) {
      if (var5) {
         this.weight = Math.max(this.weight, var4);
      } else {
         this.sentAt = var1;
         this.pendingUntil = var1 + var2;
         this.sentSource = var3;
         this.weight = var4;
      }
   }

   void hurt(int var1, l.r var2, boolean var3, boolean var4) {
      if (var4) {
         this.fireAt = var1;
      }

      if (var2 == l.r.OTHER || var2 != this.sentSource || var1 > this.pendingUntil + 2) {
         this.weight = var3 ? 1.0F : Float.POSITIVE_INFINITY;
      }

      this.sentSource = l.r.OTHER;
      this.hurtAt = var1;
   }

   void expectPop(int var1, int var2) {
      this.popDue = var1 + Math.min(10, var2);
   }

   boolean awaitingPop(int var1) {
      return var1 < this.popDue;
   }

   boolean canStartTap(int var1) {
      return !this.awaitingPop(var1) && var1 - this.popAt >= 2;
   }

   void popped(int var1) {
      this.popDue = var1;
      this.popAt = var1;
   }

   boolean justPopped(int var1) {
      return var1 - this.popAt <= 30;
   }

   boolean fireRisk(int var1, boolean var2, boolean var3) {
      if (var3) {
         return false;
      } else {
         return var1 - this.popAt < 800 && this.fireAt <= this.popAt ? false : var2 || var1 - this.fireAt < 10;
      }
   }

   int left(int var1, int var2, int var3) {
      int var4 = Math.max(var2, 20 - (var1 - this.hurtAt));
      if (this.sentSource != l.r.OTHER && var1 <= this.pendingUntil) {
         var4 = Math.max(var4, 20 - (var1 - this.sentAt));
      }

      return var4 - 10 - Math.min(3, var3 / 50);
   }

   float lastHurt(int var1) {
      return (this.sentSource != l.r.OTHER ? var1 <= this.pendingUntil : var1 - this.hurtAt <= 20) ? this.weight : Float.POSITIVE_INFINITY;
   }

static enum r {
      MELEE,
      BLAST,
      OTHER;

}
}
