package dev.uwuclient.qe;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2338;

final class dk {
   private class_2338 block;
   private int attempts;
   private int bestStage;
   private int stalled;
   private final Map<class_2338, Integer> refills = new HashMap<>();

   boolean returned(class_2338 var1, boolean var2, int var3, int var4) {
      this.refills.values().removeIf(var1x -> var1x > var4 || var4 - var1x > 60);
      boolean var5 = this.refills.put(var1.method_10062(), var4) != null;
      return var5 || !var2 || var3 <= 2;
   }

   void clear() {
      this.block = null;
   }

   boolean stuck(class_2338 var1, int var2, float var3, int var4) {
      if (!var1.equals(this.block)) {
         this.block = var1.method_10062();
         this.attempts = this.stalled = 0;
         this.bestStage = -1;
      }

      if (var2 > this.bestStage) {
         this.bestStage = var2;
         this.stalled = 0;
      }

      int var5 = var3 > 0.0F ? Math.min(240, (int)Math.ceil(1.0 / var3)) : 0;
      int var6 = Math.max(10, var4 + 4);
      return ++this.attempts > var5 * 2 + var6 || ++this.stalled > var6 + var5 / 8;
   }
}
