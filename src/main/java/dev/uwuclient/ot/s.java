package dev.uwuclient.ot;

import java.util.ArrayDeque;
import java.util.TreeSet;

public final class s {
   static final int CLOSE = 100000;
   static final int KEPT = 300;
   static final int LEAST_COUNTED = 4;
   static final int LEAST_SCATTERED = 8;
   static final double MOST = 0.5;
   static final double FEW = 0.2;
   static final int HIGH = 2;
   private final TreeSet<Integer> numbers = new TreeSet<>();
   private final ArrayDeque<Integer> order = new ArrayDeque<>();
   private boolean judged = true;
   private s.g verdict = s.g.UNKNOWN;
   private int paired;
   private int high;

   public void reset() {
      this.numbers.clear();
      this.order.clear();
      this.judged = true;
      this.verdict = s.g.UNKNOWN;
      this.paired = 0;
      this.high = 0;
   }

   public void offer(int var1) {
      if (this.numbers.add(var1)) {
         this.order.addLast(var1);
         if (this.order.size() > 300) {
            this.numbers.remove(this.order.pollFirst());
         }

         this.judged = false;
      }
   }

   public s.g verdict() {
      if (!this.judged) {
         this.judged = true;
         this.judge();
      }

      return this.verdict;
   }

   private void judge() {
      int var1 = this.numbers.size();
      this.paired = 0;
      this.high = 0;
      long var2 = -4611686018427387904L;
      boolean var4 = false;

      for (int var6 : this.numbers) {
         this.high += var6 < 1500000000L && var6 > 0 ? 0 : 1;
         boolean var7 = var6 - var2 <= 100000L;
         this.paired += var7 ? (var4 ? 1 : 2) : 0;
         var4 = var7;
         var2 = var6;
      }

      if (var1 >= 4 && this.paired >= 0.5 * var1) {
         this.verdict = s.g.COUNTED;
      } else if ((var1 < 8 || !(this.paired <= 0.2 * var1)) && this.high < 2) {
         this.verdict = s.g.UNKNOWN;
      } else {
         this.verdict = s.g.SCATTERED;
      }
   }

   public boolean counted() {
      return this.verdict() == s.g.COUNTED;
   }

   public boolean scattered() {
      return this.verdict() == s.g.SCATTERED;
   }

   public int size() {
      return this.numbers.size();
   }

   public int paired() {
      this.verdict();
      return this.paired;
   }

   public int high() {
      this.verdict();
      return this.high;
   }

   public static enum g {
      UNKNOWN,
      COUNTED,
      SCATTERED;
   }
}
