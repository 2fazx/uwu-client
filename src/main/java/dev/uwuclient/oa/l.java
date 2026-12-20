package dev.uwuclient.oa;

public final class l {
   private boolean started;
   private long next;
   private long lastTick;

   public boolean due(long var1, long var3, double var5) {
      if (Double.isFinite(var5) && !(var5 <= 0.0) && (!this.started || this.lastTick != var1 && var3 >= this.next)) {
         long var7 = (long)(1.0E9 / Math.min(20.0, var5));
         long var9 = this.started ? this.next + var7 : var3 + var7;
         this.next = var9 > var3 ? var9 : var3 + var7;
         this.lastTick = var1;
         this.started = true;
         return true;
      } else {
         return false;
      }
   }

   public void reset() {
      this.started = false;
   }
}
