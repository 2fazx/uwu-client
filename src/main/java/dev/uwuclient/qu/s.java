package dev.uwuclient.qu;

public final class s {
   public static final double STICK = 0.07;
   private static final int MEMORY = 2;

   private s() {
   }

   public static final class a {
      private int forward;
      private int left;
      private int tick = Integer.MIN_VALUE;

      public double lead(int var1, int var2, int var3) {
         return (long)var3 - this.tick <= 2L && var3 >= this.tick && var1 == this.forward && var2 == this.left ? 0.07 : 0.0;
      }

      public void held(int var1, int var2, int var3) {
         this.forward = var1;
         this.left = var2;
         this.tick = var3;
      }
   }

   public static final class m {
      private boolean forward;
      private boolean back;
      private boolean left;
      private boolean right;
      private int tick = Integer.MIN_VALUE;

      public s.m update(int var1, double var2, double var4, double var6) {
         boolean var8 = (long)var1 - this.tick > 2L || var1 < this.tick;
         this.forward = press(var8, this.forward, var2, var6);
         this.back = press(var8, this.back, -var2, var6);
         this.left = press(var8, this.left, var4, var6);
         this.right = press(var8, this.right, -var4, var6);
         this.tick = var1;
         return this;
      }

      private static boolean press(boolean var0, boolean var1, double var2, double var4) {
         return var2 > (var0 ? var4 : (var1 ? var4 * 0.75 : var4 * 1.25));
      }

      public boolean forward() {
         return this.forward;
      }

      public boolean back() {
         return this.back;
      }

      public boolean left() {
         return this.left;
      }

      public boolean right() {
         return this.right;
      }
   }
}
