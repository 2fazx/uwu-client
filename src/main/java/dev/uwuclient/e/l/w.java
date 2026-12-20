package dev.uwuclient.e.l;

import java.util.ArrayList;
import java.util.List;

final class w {
   private static final long NEAR = 3000L;
   private static final int AGREE = 3;

   private w() {
   }

   static p wordsOnto(p var0, p var1) {
      List<p.n> var2 = var0.lines();
      ArrayList<p.n> var3 = new ArrayList<>();

      for (p.n var5 : var1.lines()) {
         if (var5.wordTimed()) {
            var3.add(var5);
         }
      }

      if (var3.isEmpty()) {
         return null;
      } else {
         ArrayList<Long> var14 = new ArrayList<>();

         for (p.n var6 : var2) {
            if (!var6.isBreak()) {
               String var7 = j.normalize(var6.text());
               p.n var8 = null;
               int var9 = 0;

               for (p.n var11 : var3) {
                  if (j.normalize(var11.text()).equals(var7)) {
                     var8 = var11;
                     var9++;
                  }
               }

               if (var9 == 1 && occurrences(var2, var7) == 1) {
                  var14.add(var6.startMs() - var8.startMs());
               }
            }
         }

         if (var14.size() < 3) {
            return null;
         } else {
            var14.sort(null);
            long var16 = (Long)var14.get(var14.size() / 2);
            ArrayList<p.n> var17 = new ArrayList<>(var2.size());

            for (int var18 = 0; var18 < var2.size(); var18++) {
               p.n var19 = (p.n)var2.get(var18);
               p.n var20 = !var19.isBreak() && !var19.wordTimed() ? nearest(var3, var19, var16) : null;
               long var21 = var0.nextStart(var18, Long.MAX_VALUE);
               p.n var13 = var20 == null ? null : retime(var19, var20, var21);
               var17.add(var13 != null ? var13 : var19);
            }

            return new p(p.m.SYNCED, var17, var0.plain());
         }
      }
   }

   private static int occurrences(List<p.n> var0, String var1) {
      int var2 = 0;

      for (p.n var4 : var0) {
         if (!var4.isBreak() && j.normalize(var4.text()).equals(var1)) {
            var2++;
         }
      }

      return var2;
   }

   private static p.n nearest(List<p.n> var0, p.n var1, long var2) {
      String var4 = j.normalize(var1.text());
      p.n var5 = null;
      long var6 = 3000L;

      for (p.n var9 : var0) {
         long var10 = Math.abs(var9.startMs() + var2 - var1.startMs());
         if (var10 <= var6 && j.normalize(var9.text()).equals(var4)) {
            var5 = var9;
            var6 = var10;
         }
      }

      return var5;
   }

   private static p.n retime(p.n var0, p.n var1, long var2) {
      String[] var4 = words(var0.text());
      long[][] var5 = wordTimes(var1);
      if (var5 != null && var5.length == var4.length && var4.length != 0) {
         long var6 = var0.startMs() - var1.startMs();
         long var8 = var2 == Long.MAX_VALUE ? Long.MAX_VALUE : var2 - 1L;
         ArrayList<p.e> var10 = new ArrayList<>(var4.length);
         long var11 = var0.startMs();

         for (int var13 = 0; var13 < var4.length; var13++) {
            long var14 = Math.max(var11, Math.min(var8, var5[var13][0] + var6));
            long var16 = var5[var13][1] > 0L ? Math.min(var8, var5[var13][1] + var6) : -1L;
            var10.add(new p.e(var14, var13 + 1 < var4.length ? var4[var13] + " " : var4[var13], var16 > var14 ? var16 : -1L));
            var11 = var14;
         }

         long var18 = var1.hasEnd() ? Math.min(var8, var1.endMs() + var6) : -1L;
         return new p.n(var0.startMs(), var0.text(), List.copyOf(var10), var18 > var0.startMs() ? var18 : -1L);
      } else {
         return null;
      }
   }

   private static String[] words(String var0) {
      String var1 = var0.strip();
      return var1.isEmpty() ? new String[0] : var1.split("\\s+");
   }

   private static long[][] wordTimes(p.n var0) {
      String var1 = var0.text();
      String[] var2 = words(var1);
      long[][] var3 = new long[var2.length][2];
      List<p.e> var4 = var0.words();
      int[] var5 = new int[var4.size()];
      int var6 = 0;

      for (int var7 = 0; var7 < var4.size(); var7++) {
         String var8 = ((p.e)var4.get(var7)).text().strip();
         int var9 = var1.indexOf(var8, var6);
         if (var8.isEmpty() || var9 < 0) {
            return null;
         }

         var5[var7] = var9;
         var6 = var9 + var8.length();
      }

      int var14 = 0;

      for (int var15 = 0; var15 < var2.length; var15++) {
         int var16 = var1.indexOf(var2[var15], var14);
         if (var16 < 0) {
            return null;
         }

         int var10 = var16 + var2[var15].length();
         var14 = var10;
         int var11 = -1;
         int var12 = -1;

         for (int var13 = 0; var13 < var5.length; var13++) {
            if (var5[var13] <= var16) {
               var11 = var13;
            }

            if (var5[var13] < var10) {
               var12 = var13;
            }
         }

         if (var11 < 0) {
            return null;
         }

         var3[var15][0] = ((p.e)var4.get(var11)).startMs();
         var3[var15][1] = var12 >= 0 && ((p.e)var4.get(var12)).hasEnd() ? ((p.e)var4.get(var12)).endMs() : -1L;
      }

      return var3;
   }
}
