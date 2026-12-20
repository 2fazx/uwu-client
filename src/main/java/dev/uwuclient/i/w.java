package dev.uwuclient.i;

import java.util.Arrays;
import java.util.Objects;

final class w {
   static final int IDENTITY = 4;
   static final int CUSTOM = 3;
   static final int SELF = 2;
   static final int UUID = 1;
   static final int OTHER = 0;
   static final w EMPTY = new w.p().build();
   private final w.k root;
   private final int minLength;
   private final int size;

   private w(w.k var1, int var2, int var3) {
      this.root = var1;
      this.minLength = var2;
      this.size = var3;
   }

   boolean isEmpty() {
      return this.size == 0;
   }

   int size() {
      return this.size;
   }

   int minLength() {
      return this.minLength;
   }

   int find(int[] var1, int[] var2, Object[] var3, int var4, w.z var5) {
      var5.count = 0;
      if (var4 >= this.minLength && this.size != 0) {
         for (int var6 = 0; var6 < var4; var6++) {
            w.k var7 = this.root.child(var2[var6]);
            if (var7 != null && startsWord(var1, var2, var3, var6)) {
               w.r var8 = var7.entry != null && endsWord(var1, var2, var3, var4, var6) ? var7.entry : null;
               int var9 = var6 + 1;

               for (int var10 = var6 + 1; var10 < var4; var10++) {
                  if (!b.ignorable(var1[var10])) {
                     var7 = var7.child(var2[var10]);
                     if (var7 == null) {
                        break;
                     }

                     if (var7.entry != null && endsWord(var1, var2, var3, var4, var10)) {
                        var8 = var7.entry;
                        var9 = var10 + 1;
                     }
                  }
               }

               if (var8 != null) {
                  var5.add(var6, var9, var8);
                  var6 = var9 - 1;
               }
            }
         }

         return var5.count;
      } else {
         return 0;
      }
   }

   private static boolean startsWord(int[] var0, int[] var1, Object[] var2, int var3) {
      if (var3 != 0 && b.isWord(var0[var3], var1[var3])) {
         int var4 = var3 - 1;

         while (var4 > 0 && b.ignorable(var0[var4])) {
            var4--;
         }

         return !b.isWord(var0[var4], var1[var4]) || colorBreak(var2, var4, var3);
      } else {
         return true;
      }
   }

   private static boolean endsWord(int[] var0, int[] var1, Object[] var2, int var3, int var4) {
      if (var4 != var3 - 1 && b.isWord(var0[var4], var1[var4])) {
         int var5 = var4 + 1;

         while (var5 < var3 - 1 && b.ignorable(var0[var5])) {
            var5++;
         }

         return !b.isWord(var0[var5], var1[var5]) || colorBreak(var2, var4, var5);
      } else {
         return true;
      }
   }

   private static boolean colorBreak(Object[] var0, int var1, int var2) {
      return var0 != null && !Objects.equals(var0[var1], var0[var2]);
   }

   private static final class k {
      private static final int[] NO_KEYS = new int[0];
      private static final w.k[] NO_NODES = new w.k[0];
      private w.k[] ascii;
      private int[] keys = NO_KEYS;
      private w.k[] next = NO_NODES;
      private int count;
      w.r entry;

      w.k child(int var1) {
         if (this.ascii != null && var1 < 128) {
            return this.ascii[var1];
         } else {
            for (int var2 = 0; var2 < this.count; var2++) {
               if (this.keys[var2] == var1) {
                  return this.next[var2];
               }
            }

            return null;
         }
      }

      w.k childOrCreate(int var1) {
         w.k var2 = this.child(var1);
         if (var2 != null) {
            return var2;
         } else {
            var2 = new w.k();
            if (this.count == this.keys.length) {
               int var3 = Math.max(2, this.count * 2);
               this.keys = Arrays.copyOf(this.keys, var3);
               this.next = Arrays.copyOf(this.next, var3);
            }

            this.keys[this.count] = var1;
            this.next[this.count] = var2;
            this.count++;
            if (this.ascii == null && this.count > 12) {
               this.ascii = new w.k[128];

               for (int var5 = 0; var5 < this.count; var5++) {
                  if (this.keys[var5] < 128) {
                     this.ascii[this.keys[var5]] = this.next[var5];
                  }
               }
            } else if (this.ascii != null && var1 < 128) {
               this.ascii[var1] = var2;
            }

            return var2;
         }
      }
   }

   static final class p {
      private final w.k root = new w.k();
      private int minLength = Integer.MAX_VALUE;
      private int size;

      w.p add(String var1, w.r var2) {
         w.k var3 = this.root;
         int var4 = 0;
         int var5 = 0;

         while (var5 < var1.length()) {
            int var6 = var1.codePointAt(var5);
            var5 += Character.charCount(var6);
            if (var4 <= 0 || !b.ignorable(var6)) {
               var3 = var3.childOrCreate(b.fold(var6));
               var4++;
            }
         }

         if (var4 == 0) {
            return this;
         } else {
            if (var3.entry == null) {
               this.size++;
               this.minLength = Math.min(this.minLength, var4);
               var3.entry = var2;
            } else if (var2.priority() > var3.entry.priority()) {
               var3.entry = var2;
            }

            return this;
         }
      }

      w build() {
         return new w(this.root, this.size == 0 ? Integer.MAX_VALUE : this.minLength, this.size);
      }
   }

   record r(String canonical, d alias, int priority, boolean hasUpper, boolean hasLower) {
      static w.r of(String var0, d var1, int var2) {
         return new w.r(var0, var1, var2, var0.chars().anyMatch(Character::isUpperCase), var0.chars().anyMatch(Character::isLowerCase));
      }
   }

   static final class z {
      int[] start = new int[4];
      int[] end = new int[4];
      w.r[] entry = new w.r[4];
      int count;

      void add(int var1, int var2, w.r var3) {
         if (this.count == this.start.length) {
            int var4 = this.count * 2;
            this.start = Arrays.copyOf(this.start, var4);
            this.end = Arrays.copyOf(this.end, var4);
            this.entry = Arrays.copyOf(this.entry, var4);
         }

         this.start[this.count] = var1;
         this.end[this.count] = var2;
         this.entry[this.count] = var3;
         this.count++;
      }

      void clear() {
         Arrays.fill(this.entry, 0, this.count, null);
         this.count = 0;
      }
   }
}
