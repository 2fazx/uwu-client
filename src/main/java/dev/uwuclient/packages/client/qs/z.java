package dev.uwuclient.packages.client.qs;


public final class z {
   private boolean down;
   private int presses;

   public void key(boolean var1) {
      if (var1 && !this.down) {
         this.presses = Math.min(32, this.presses + 1);
      }

      this.down = var1;
   }

   public boolean take() {
      if (this.presses == 0) {
         return false;
      } else {
         this.presses--;
         return true;
      }
   }

   public void discard() {
      this.presses = 0;
   }

}
