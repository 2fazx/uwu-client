package dev.uwuclient.e;

public final class m {
   private static final double JUMP_MS = 400.0;
   private static final double CORRECTION = 4.0;
   private static final double CONFIRM_MS = 1500.0;
   private static final long SEEK_HOLD = 2500000000L;
   private boolean started;
   private double shown;
   private long shownAt;
   private double reported;
   private long reportedAt;
   private boolean playing;
   private double seekTo = Double.NaN;
   private long seekUntil;

   public void report(double var1, boolean var3, long var4) {
      if (!Double.isNaN(this.seekTo)) {
         if (var4 < this.seekUntil && Math.abs(var1 - this.seekTo) > 1500.0) {
            this.playing = var3;
            return;
         }

         this.seekTo = Double.NaN;
      }

      this.reported = var1;
      this.reportedAt = var4;
      this.playing = var3;
   }

   public void seek(double var1, long var3) {
      this.seekTo = var1;
      this.seekUntil = var3 + 2500000000L;
      this.reported = var1;
      this.reportedAt = var3;
      this.shown = var1;
      this.shownAt = var3;
      this.started = true;
   }

   public void reset() {
      this.started = false;
      this.seekTo = Double.NaN;
   }

   public boolean playing() {
      return this.playing;
   }

   public double update(long var1) {
      double var3 = this.reported + (this.playing ? Math.max(0L, var1 - this.reportedAt) / 1000000.0 : 0.0);
      if (this.started && this.playing) {
         double var5 = Math.max(0L, var1 - this.shownAt) / 1000000.0;
         double var7 = this.shown + var5;
         double var9 = var3 - var7;
         if (Math.abs(var9) > 400.0) {
            this.shown = var3;
         } else {
            double var11 = Math.min(1.0, 4.0 * var5 / 1000.0);
            this.shown = Math.max(this.shown, var7 + var9 * var11);
         }

         this.shownAt = var1;
         return this.shown;
      } else {
         this.started = true;
         this.shown = var3;
         this.shownAt = var1;
         return var3;
      }
   }
}
