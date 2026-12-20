package dev.uwuclient.ot;

import java.util.ArrayList;
import java.util.List;

final class c {
   static final int MAX = 150;
   static final double TURNED = 2.0;
   private final List<c.o> seen = new ArrayList<>();
   private int farStraight;
   private int farTurned;
   private int nearStraight;
   private int nearTurned;

   void clear() {
      this.seen.clear();
      this.farStraight = 0;
      this.farTurned = 0;
      this.nearStraight = 0;
      this.nearTurned = 0;
   }

   void add(int var1, int var2, String var3, float var4, float var5, boolean var6) {
      double var7 = Math.abs(var5 - var4) % 360.0;
      var7 = var7 > 180.0 ? 360.0 - var7 : var7;
      boolean var9 = var7 >= 2.0;
      if (var6) {
         this.farTurned += var9 ? 1 : 0;
         this.farStraight += var9 ? 0 : 1;
      } else {
         this.nearTurned += var9 ? 1 : 0;
         this.nearStraight += var9 ? 0 : 1;
      }

      if (this.seen.size() < 150) {
         this.seen.add(new c.o(var1, var2, var3, var9 ? (int)Math.round(var7) : 0, var6));
      }
   }

   List<c.o> seen() {
      return this.seen;
   }

   int[] counts() {
      return new int[]{this.farStraight, this.farTurned, this.nearStraight, this.nearTurned};
   }

   record o(int x, int z, String name, int degrees, boolean far) {
   }
}
