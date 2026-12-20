package dev.uwuclient.i;

import java.util.ArrayDeque;
import java.util.Arrays;

final class l {
   private static final int INITIAL = 64;
   private static final int KEEP = 4096;
   private static final int AS_IS = 0;
   private static final int UPPER = 1;
   private static final int LOWER = 2;
   private static final ThreadLocal<ArrayDeque<l>> POOL = ThreadLocal.withInitial(ArrayDeque::new);
   int[] cps = new int[64];
   int[] indices = new int[64];
   Object[] styles = new Object[64];
   private Object[] colors = new Object[64];
   private int[] folded = new int[64];
   private boolean colored;
   int length;
   private final w.z matches = new w.z();
   int[] outCp = new int[64];
   int[] outSrc = new int[64];
   r[] outPaint = new r[64];
   int outLength;

   static l acquire() {
      l var0 = POOL.get().poll();
      return var0 != null ? var0 : new l();
   }

   void release() {
      Arrays.fill(this.styles, 0, this.length, null);
      Arrays.fill(this.colors, 0, this.length, null);
      Arrays.fill(this.outPaint, 0, this.outLength, null);
      this.matches.clear();
      this.length = 0;
      this.outLength = 0;
      this.colored = false;
      if (this.cps.length <= 4096 && this.outCp.length <= 4096) {
         ArrayDeque var1 = POOL.get();
         if (var1.size() < 8) {
            var1.push(this);
         }
      }
   }

   void add(int var1, int var2, Object var3, Object var4) {
      if (this.length == this.cps.length) {
         int var5 = this.length * 2;
         this.cps = Arrays.copyOf(this.cps, var5);
         this.indices = Arrays.copyOf(this.indices, var5);
         this.styles = Arrays.copyOf(this.styles, var5);
         this.colors = Arrays.copyOf(this.colors, var5);
         this.folded = Arrays.copyOf(this.folded, var5);
      }

      this.cps[this.length] = var2;
      this.indices[this.length] = var1;
      this.styles[this.length] = var3;
      this.colors[this.length] = var4;
      this.folded[this.length] = b.fold(var2);
      this.colored |= var4 != null;
      this.length++;
   }

   boolean run(w var1) {
      if (this.length < var1.minLength()) {
         return false;
      } else {
         var1.find(this.cps, this.folded, this.colored ? this.colors : null, this.length, this.matches);
         boolean var2 = false;

         for (int var3 = 0; var3 < this.matches.count; var3++) {
            var2 |= this.matches.entry[var3].alias() != null;
         }

         if (var2) {
            this.layout();
         }

         return var2;
      }
   }

   private void layout() {
      this.outLength = 0;
      int var1 = 0;
      int var2 = 0;

      while (var2 < this.length) {
         if (var1 < this.matches.count && this.matches.start[var1] == var2) {
            int var3 = this.matches.end[var1];
            w.r var4 = this.matches.entry[var1++];
            if (var4.alias() == null) {
               for (int var5 = var2; var5 < var3; var5++) {
                  this.put(this.cps[var5], var5, null);
               }
            } else {
               this.alias(var4, var4.alias(), var2, var3);
            }

            var2 = var3;
         } else {
            this.put(this.cps[var2], var2, null);
            var2++;
         }
      }
   }

   private void alias(w.r var1, d var2, int var3, int var4) {
      int var5 = this.variant(var3, var4);
      int var6 = var5 == 1 ? 0 : this.letterCase(var1, var3, var4);
      int var7 = var2.length();
      int var8 = var4 - var3;

      for (int var9 = 0; var9 < var7; var9++) {
         int var10 = var2.codepoints[var9];
         if (var6 == 1) {
            var10 = Character.toUpperCase(var10);
         } else if (var6 == 2) {
            var10 = Character.toLowerCase(var10);
         }

         this.put(b.restyle(var10, var5), var3 + (int)((long)var9 * var8 / var7), var2.paint(var9));
      }
   }

   private int variant(int var1, int var2) {
      int var3 = 0;
      int var4 = 0;
      int var5 = 0;

      for (int var6 = var1; var6 < var2; var6++) {
         if (!b.ignorable(this.cps[var6])) {
            var5++;
            switch (b.variant(this.cps[var6])) {
               case 1:
                  var3++;
                  break;
               case 2:
                  var4++;
            }
         }
      }

      return var3 * 2 > var5 ? 1 : (var4 * 2 > var5 ? 2 : 0);
   }

   private int letterCase(w.r var1, int var2, int var3) {
      boolean var4 = false;
      boolean var5 = false;

      for (int var6 = var2; var6 < var3; var6++) {
         int var7 = b.plain(this.cps[var6]);
         var4 |= Character.isUpperCase(var7);
         var5 |= Character.isLowerCase(var7);
      }

      if (var4 && !var5 && var1.hasLower()) {
         return 1;
      } else {
         return var5 && !var4 && var1.hasUpper() ? 2 : 0;
      }
   }

   private void put(int var1, int var2, r var3) {
      if (this.outLength == this.outCp.length) {
         int var4 = this.outLength * 2;
         this.outCp = Arrays.copyOf(this.outCp, var4);
         this.outSrc = Arrays.copyOf(this.outSrc, var4);
         this.outPaint = Arrays.copyOf(this.outPaint, var4);
      }

      this.outCp[this.outLength] = var1;
      this.outSrc[this.outLength] = var2;
      this.outPaint[this.outLength] = var3;
      this.outLength++;
   }

   String output() {
      return new String(this.outCp, 0, this.outLength);
   }

   String input() {
      return new String(this.cps, 0, this.length);
   }
}
