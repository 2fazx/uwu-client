package dev.uwuclient.e;

import java.util.ArrayList;
import java.util.List;

final class d<S> {
   final List<d.q<S>> words = new ArrayList<>();
   private int serial;
   private t.s<?> writing;
   private int next;
   private float lastClock;

   void update(t<?> var1, double var2, boolean var4, d.l<S> var5) {
      float var6 = var1.clock();
      t.s var7 = var4 ? var1.front() : null;
      if (var7 != null && var7.spelled && var7.item.kind == t.q.LINE && !var7.ghost) {
         t.y var8 = var7.item;
         if (var7 != this.writing) {
            this.writing = var7;
            this.next = 0;
         }

         int var9 = this.next;

         while (var9 < var8.words.length && var2 >= var8.appear[var9] - var8.lead) {
            var9++;
         }

         for (this.next = Math.max(this.next, var9 - 2); this.next < var9; this.next++) {
            d.q var10 = new d.q(var8, this.next, this.serial++, var6);

            for (d.q var12 : this.words) {
               if (!var12.leaving() && var12.side == var10.side) {
                  var12.leaving = var6;
               }
            }

            var10.spot = var5.place(var10, this.words);
            this.words.add(var10);
         }
      }

      float var13 = 1.0F - (float)Math.exp(-7.0F * Math.max(0.0F, var6 - this.lastClock));
      this.lastClock = var6;
      d.q var14 = null;

      for (int var15 = this.words.size() - 1; var15 >= 0; var15--) {
         d.q var16 = this.words.get(var15);
         if (var16.leaving() || var16.spot != null && this.lineStays(var1, var16.item)) {
            if (!var16.leaving() && !var5.keeps(var16)) {
               var16.leaving = var6;
               var16.passed = true;
            }
         } else {
            var16.leaving = var6;
         }

         if (var16.leaving() && var6 - var16.leaving > y.breakTime(var16)) {
            this.words.remove(var15);
         } else {
            boolean var17 = !var16.leaving() && var14 == null;
            if (var17) {
               var14 = var16;
            }

            var16.role = var16.role + ((var17 ? 1 : 0) - var16.role) * var13;
         }
      }
   }

   void leaveAll(float var1) {
      for (d.q var3 : this.words) {
         if (!var3.leaving()) {
            var3.leaving = var1;
         }
      }
   }

   void clear() {
      this.words.clear();
      this.writing = null;
   }

   private boolean lineStays(t<?> var1, t.y var2) {
      for (t.s var4 : var1.shown) {
         if (var4.item == var2 && !var4.leaving() && !var4.ghost) {
            return true;
         }
      }

      return false;
   }

   interface l<S> {
      S place(d.q<S> var1, List<d.q<S>> var2);

      boolean keeps(d.q<S> var1);
   }

   static final class q<S> {
      final t.y item;
      final int index;
      final int side;
      final int serial;
      final float born;
      float leaving = Float.NaN;
      boolean passed;
      float role = 1.0F;
      S spot;
      private String[] letters;
      private float[] letterX = new float[0];
      private float inkBelow;
      private float inkAbove;

      q(t.y var1, int var2, int var3, float var4) {
         this.item = var1;
         this.index = var2;
         this.serial = var3;
         this.side = (var2 & 1) == 0 ? -1 : 1;
         this.born = var4;
      }

      boolean leaving() {
         return !Float.isNaN(this.leaving);
      }

      String text() {
         return this.item.words[this.index];
      }

      float width() {
         return this.item.wordWidth[this.index];
      }

      String[] letters() {
         this.layout();
         return this.letters;
      }

      float letterX(int var1) {
         this.layout();
         return this.letterX[var1];
      }

      float inkBelow() {
         this.layout();
         return this.inkBelow;
      }

      float inkAbove() {
         this.layout();
         return this.inkAbove;
      }

      private void layout() {
         if (this.letters == null) {
            String var1 = this.text();
            ArrayList<String> var2 = new ArrayList<>();
            int var3 = 0;

            while (var3 < var1.length()) {
               int var4 = var3 + Character.charCount(var1.codePointAt(var3));
               var2.add(var1.substring(var3, var4));
               var3 = var4;
            }

            this.letters = var2.toArray(new String[0]);
            this.letterX = new float[this.letters.length];
            StringBuilder var7 = new StringBuilder();

            for (int var8 = 0; var8 < this.letters.length; var8++) {
               String var5 = this.letters[var8];
               float var6 = t.FONT.measure(var7 + var5, 64.0F, 0.0F);
               this.letterX[var8] = var6 - t.FONT.measure((CharSequence)var5, 64.0F, 0.0F);
               var7.append((String)var5);
            }

            float[] var9 = t.FONT.inkExtent(var1);
            this.inkBelow = var9[0];
            this.inkAbove = var9[1] > 0.0F ? var9[1] : t.FONT.capHeight;
         }
      }
   }
}
