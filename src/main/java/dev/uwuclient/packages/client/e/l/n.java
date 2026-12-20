package dev.uwuclient.packages.client.e.l;

import dev.uwuclient.e.l.p;
import java.lang.Character.UnicodeScript;
import java.util.Arrays;
import java.util.List;

public final class n {
   private static final float PACE_SHARE = 0.8F;
   private static final float PACE_MIN = 150.0F;
   private static final float PACE_MAX = 480.0F;
   private static final float PACE_DEFAULT = 330.0F;
   private static final long LINE_OVERHEAD = 300L;
   private static final long MIN_LINE = 700L;
   private static final float MAX_SHARE = 0.92F;
   private static final float BREATH = 0.6F;
   private static final float WORD_OVERHEAD = 0.15F;
   private static final float HOLD = 1.2F;

   private n() {
   }

   public static long sungEnd(p var0, int var1, long var2) {
      List var4 = var0.lines();
      p.n var5 = (p.n)var4.get(var1);
      long var6 = var0.nextStart(var1, var2 > var5.startMs() ? var2 : var5.startMs() + 6000L);
      if (var5.hasEnd()) {
         return Math.min(var5.endMs(), Math.max(var6, var5.startMs() + 1L));
      } else {
         long var8 = Math.max(1L, var6 - var5.startMs());
         long var10 = Math.max(700L, (long)(syllables(var5.text()) * pace(var0, var2)) + 300L);
         if (!var5.words().isEmpty()) {
            p.e var12 = var5.words().getLast();
            if (var12.hasEnd()) {
               return Math.min(var12.endMs(), Math.max(var6, var5.startMs() + 1L));
            }

            var10 = Math.max(var10, var12.startMs() - var5.startMs() + Math.max(250L, (long)(syllables(var12.text()) * pace(var0, var2))));
         }

         return var5.startMs() + Math.min((long)((float)var8 * 0.92F), var10);
      }
   }

   static float pace(p var0, long var1) {
      float var3 = var0.pace;
      if (var3 > 0.0F) {
         return var3;
      } else {
         List var4 = var0.lines();
         float[] var5 = new float[var4.size()];
         int var6 = 0;

         for (int var7 = 0; var7 < var4.size(); var7++) {
            p.n var8 = (p.n)var4.get(var7);
            if (!var8.isBreak()) {
               long var9 = var0.nextStart(var7, var1 > var8.startMs() ? var1 : var8.startMs() + 6000L);
               var5[var6++] = (float)(var9 - var8.startMs()) / syllables(var8.text());
            }
         }

         float var11 = 330.0F;
         if (var6 >= 4) {
            Arrays.sort(var5, 0, var6);
            float var12 = var6 % 2 == 1 ? var5[var6 / 2] : (var5[var6 / 2 - 1] + var5[var6 / 2]) / 2.0F;
            var11 = Math.max(150.0F, Math.min(480.0F, var12 * 0.8F));
         }

         var0.pace = var11;
         return var11;
      }
   }

   public static float position(p.n var0, long var1, long var3) {
      String var5 = var0.text();
      int var6 = var5.length();
      if (var3 <= var0.startMs() || var6 == 0) {
         return 0.0F;
      } else if (var3 >= var1) {
         return var6;
      } else {
         if (!var0.words().isEmpty()) {
            float var7 = timedPosition(var0, var1, var3);
            if (var7 >= 0.0F) {
               return var7;
            }
         }

         float var8 = (float)(var3 - var0.startMs()) / (float)Math.max(1L, var1 - var0.startMs());
         return estimatedPosition(var5, var8);
      }
   }

   private static float timedPosition(p.n var0, long var1, long var3) {
      String var5 = var0.text();
      List var6 = var0.words();
      int[] var7 = new int[var6.size()];
      int[] var8 = new int[var6.size()];
      int var9 = 0;

      for (int var10 = 0; var10 < var6.size(); var10++) {
         String var11 = ((p.e)var6.get(var10)).text().strip();
         int var12 = var5.indexOf(var11, var9);
         if (var11.isEmpty() || var12 < 0) {
            return -1.0F;
         }

         var7[var10] = var12;
         var8[var10] = var12 + var11.length();
         var9 = var8[var10];
      }

      for (int var19 = var6.size() - 1; var19 >= 0; var19--) {
         p.e var20 = (p.e)var6.get(var19);
         long var21 = var20.startMs();
         if (var3 >= var21) {
            long var14 = var19 + 1 < var6.size() ? ((p.e)var6.get(var19 + 1)).startMs() : var1;
            long var16 = var20.hasEnd() ? Math.min(var20.endMs(), var14) : var14;
            float var18 = Math.min(1.0F, (float)(var3 - var21) / (float)Math.max(1L, var16 - var21));
            return var7[var19] + var18 * (var8[var19] - var7[var19]);
         }
      }

      return 0.0F;
   }

   static float estimatedPosition(String var0, float var1) {
      int var2 = var0.length();
      int var3 = 0;
      float var4 = 0.0F;
      int[] var5 = new int[var2];
      int[] var6 = new int[var2];
      float[] var7 = new float[var2];
      int var8 = 0;

      while (var8 < var2) {
         while (var8 < var2 && var0.charAt(var8) == ' ') {
            var8++;
         }

         if (var8 >= var2) {
            break;
         }

         int var9 = var8;

         while (var8 < var2 && var0.charAt(var8) != ' ') {
            var8++;
         }

         String var10 = var0.substring(var9, var8);
         float var11 = syllables(var10) + 0.15F + (endsClause(var10) ? 0.6F : 0.0F);
         var5[var3] = var9;
         var6[var3] = var8;
         var7[var3] = var11;
         var3++;
         var4 += var11;
      }

      if (var3 == 0) {
         return var2 * Math.max(0.0F, Math.min(1.0F, var1));
      } else {
         var7[var3 - 1]++;
         float var15 = Math.max(0.0F, Math.min(1.0F, var1)) * ++var4;

         for (int var16 = 0; var16 < var3; var16++) {
            if (var15 <= var7[var16] || var16 == var3 - 1) {
               String var17 = var0.substring(var5[var16], var6[var16]);
               float var12 = (endsClause(var17) ? 0.6F : 0.0F) + (var16 == var3 - 1 ? 1.2F : 0.0F);
               float var13 = Math.min(1.0F, Math.max(0.0F, var15) / Math.max(0.001F, var7[var16] - var12));
               return var5[var16] + var13 * (var6[var16] - var5[var16]);
            }

            var15 -= var7[var16];
         }

         return var2;
      }
   }

   private static boolean endsClause(String var0) {
      char var1 = var0.charAt(var0.length() - 1);
      return var1 == ',' || var1 == '.' || var1 == '!' || var1 == '?' || var1 == ';' || var1 == ':' || var1 == 8230;
   }

   public static int syllables(String var0) {
      int var1 = 0;
      boolean var2 = false;
      int var3 = 0;

      while (var3 < var0.length()) {
         int var4 = var0.codePointAt(var3);
         var3 += Character.charCount(var4);
         UnicodeScript var5 = UnicodeScript.of(var4);
         if (var5 != UnicodeScript.HAN
            && var5 != UnicodeScript.HIRAGANA
            && var5 != UnicodeScript.KATAKANA
            && var5 != UnicodeScript.HANGUL
            && var5 != UnicodeScript.THAI) {
            boolean var6 = isVowel(Character.toLowerCase(var4));
            if (var6 && !var2) {
               var1++;
            }

            var2 = var6;
         } else {
            var1++;
            var2 = false;
         }
      }

      return Math.max(1, var1);
   }

   private static boolean isVowel(int var0) {
      return "aeiouyàáâãäåæèéêëìíîïòóôõöøùúûüýÿœ".indexOf(var0) >= 0 || var0 >= 1072 && "аеёиоуыэюя".indexOf(var0) >= 0;
   }

}
