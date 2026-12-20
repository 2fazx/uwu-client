package dev.uwuclient.ot;

import java.util.ArrayList;
import java.util.List;

final class q {
   static final int MAX = 150;
   static final int FAR = 96;
   static final double SECOND = 1.0;
   private final List<q.y> moments = new ArrayList<>();

   void clear() {
      this.moments.clear();
   }

   q.y at(double var1, double var3, double var5, double var7) {
      q.y var9 = this.moments.isEmpty() ? null : this.moments.getLast();
      if (var9 == null || var1 - var9.time >= 1.0) {
         if (this.moments.size() >= 150) {
            return null;
         }

         var9 = new q.y(var1, var3, var5, var7);
         this.moments.add(var9);
      }

      return var9;
   }

   static void appeared(q.y var0, double var1, int var3) {
      var0.appeared += var3;
      var0.at[(int)Math.min(96.0, Math.max(0.0, var1))] += var3;
   }

   List<q.y> moments() {
      return this.moments;
   }

   static final class y {
      final double time;
      final double x;
      final double y;
      final double z;
      int updates;
      int appeared;
      int vanished;
      private final int[] at = new int[97];

      private y(double var1, double var3, double var5, double var7) {
         this.time = var1;
         this.x = var3;
         this.y = var5;
         this.z = var7;
      }

      int within(double var1) {
         int var3 = 0;

         for (int var4 = 0; var4 <= 96; var4++) {
            var3 += this.at[var4];
            if (var3 > 0 && var3 >= var1 * this.appeared) {
               return var4;
            }
         }

         return 0;
      }
   }
}
