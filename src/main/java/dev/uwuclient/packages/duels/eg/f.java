package dev.uwuclient.packages.duels.eg;


public final class f {
   private f() {
   }

   static boolean jumpForHit(int var0, int var1, double var2, double var4, double var6, boolean var8, double var9, int var11, int var12) {
      return !var8 || var0 > 2 && var12 < 2 && var11 < 6 && !(var2 + Math.max(0.0, var9) * 5.0 > var6 + 0.18)
         ? var1 >= 10 && var0 <= 7 && var2 <= var6 + 0.55 && var4 >= -1.0 && Math.hypot(Math.max(0.0, var2 - 0.3), Math.max(0.0, var4 - 2.65)) < var6 - 0.05
         : false;
   }

   static int miningBudget(float var0) {
      return var0 > 0.0F && Float.isFinite(var0) ? (int)Math.clamp(Math.ceil(1.0 / var0) + 60.0, 160.0, 3600.0) : 160;
   }

   static double critAimDrop(int var0, double var1) {
      if (var0 >= 0 && var0 < 24) {
         double var3 = Math.clamp((24 - var0) / 10.0, 0.0, 1.0);
         return Math.min(1.16, Math.max(0.0, var1) * 0.52) * var3;
      } else {
         return 0.0;
      }
   }

   static boolean webWindow(int var0, int var1, boolean var2) {
      return var2 && var1 <= 175 && var0 >= 2 && var0 <= 15;
   }

   public static f.n decide(f.b var0) {
      if ((var0.lava || var0.burning || var0.falling || var0.webs > 0) && var0.waterAvailable && var0.waterWorks) {
         return f.n.WATER;
      } else if (var0.webs > 0) {
         return f.n.WEB;
      } else if (var0.drowning) {
         return f.n.AIR;
      } else if (Float.isFinite(var0.health) && var0.healingAvailable && var0.health <= var0.healAt && !var0.regeneration) {
         return f.n.HEAL;
      } else if (!var0.foodAvailable || var0.hunger > 14 || var0.target && !(var0.health > 8.0F)) {
         return var0.target ? f.n.FIGHT : f.n.IDLE;
      } else {
         return f.n.FOOD;
      }
   }

   public static double targetScore(double var0, boolean var2) {
      return Double.isFinite(var0) && var0 >= 0.0 ? var0 - (var2 ? 3 : 0) : Double.POSITIVE_INFINITY;
   }

   public static int answerTicks(int var0) {
      return Math.max(6, Math.min(80, (int)Math.ceil(Math.max(0, var0) / 50.0) + 6));
   }

   public static boolean mayRecoverWater(int var0, boolean var1, boolean var2, boolean var3, int var4) {
      return var0 == 0 && !var1 && !var2 && !var3 && var4 >= 12;
   }

   public static boolean stationary(boolean var0, double var1, double var3, double var5) {
      return var0 && Double.isFinite(var1) && Double.isFinite(var3) && Double.isFinite(var5) && var1 * var1 + var5 * var5 < 4.0E-4 && Math.abs(var3) < 0.08;
   }

public record b(
      boolean burning,
      boolean lava,
      boolean falling,
      int webs,
      boolean drowning,
      boolean waterAvailable,
      boolean waterWorks,
      float health,
      float absorption,
      boolean regeneration,
      int hunger,
      boolean healingAvailable,
      boolean foodAvailable,
      boolean target,
      double healAt
   ) {
}

   public static enum n {
      WATER,
      WEB,
      AIR,
      HEAL,
      FOOD,
      FIGHT,
      IDLE;

}
}
