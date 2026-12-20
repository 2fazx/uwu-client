package dev.uwuclient.packages.client.e.l;

import dev.uwuclient.e.l.p;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class y {
   private static final Pattern TAG = Pattern.compile(NativeModuleVault.literal(y.class, "i5kv0Harpy7BRUJ0fSrBvsnbI0CS0rE9RaDRw9BBSIwIcR12x8zMpA=="));
   private static final Pattern TIME = Pattern.compile(
      NativeModuleVault.literal(y.class, "iwc8oQb2tshTPHqnCqDXNuWbcc5kvXyUgbr3kSs+w6sYB3UFYZO304vZwMu99+02wuqArDWuP4gCINg16ies0OVVg2PYOThodg==")
   );
   private static final Pattern WORD = Pattern.compile(
      NativeModuleVault.literal(y.class, "CTRIbaalY4/LShMQGpauh2Roouvo8FW+3lJaHr0//JKNOTKsRYS7ctZb4JqRAji+sGOa4xrB3VU8ghNPUvYK6hlzIg==")
   );
   private static final Pattern OFFSET = Pattern.compile(
      NativeModuleVault.literal(y.class, "BpODba3PRK7l9mI6v1Y48A1BWXxjPCWLBxKIYoqORwSAiRPQk9FjN0vLpOsy/aIbTnGDbTq/yLkOBjU="), 2
   );

   private y() {
   }

   public static p parse(String var0) {
      ArrayList<p.n> var1 = new ArrayList<>();
      long var2 = 0L;

      for (String var7 : var0.split("\r\n|\r|\n")) {
         String var8 = var7.strip();
         ArrayList<Long> var9 = new ArrayList<>(2);

         Matcher var10;
         while ((var10 = TAG.matcher(var8)).find()) {
            String var11 = var10.group(1);
            Matcher var12 = TIME.matcher(var11);
            if (var12.matches()) {
               var9.add(millis(var12.group(1), var12.group(2), var12.group(3)));
            } else {
               Matcher var13 = OFFSET.matcher(var11);
               if (var13.matches()) {
                  try {
                     var2 = Long.parseLong(var13.group(1).replace("+", ""));
                  } catch (NumberFormatException var22) {
                  }
               }
            }

            var8 = var8.substring(var10.end());
         }

         if (!var9.isEmpty()) {
            y.x var31 = words(var8);
            String var33 = clean(WORD.matcher(var8).replaceAll(""));
            long var35 = Long.MIN_VALUE;
            long var15 = var31.words().isEmpty() ? var31.end() : var31.words().getFirst().startMs();

            for (long var18 : var9) {
               if (var15 >= 0L && var18 <= var15 && var18 > var35) {
                  var35 = var18;
               }
            }

            for (long var37 : var9) {
               long var20 = var35 == Long.MIN_VALUE ? 0L : var37 - var35;
               var1.add(new p.n(var37, var33, moved(var31.words(), var20), var31.end() >= 0L ? var31.end() + var20 : -1L));
            }
         }
      }

      if (var1.isEmpty()) {
         return p.NONE;
      } else {
         long var23 = -var2;
         ArrayList<p.n> var24 = new ArrayList(var1.size());
         var1.sort(Comparator.comparingLong(p.n::startMs));

         for (p.n var27 : var1) {
            long var29 = Math.max(0L, var27.startMs() + var23);
            List var32 = moved(var27.words(), var23);
            long var34 = var27.endMs() >= 0L ? Math.max(var29, var27.endMs() + var23) : -1L;
            if (!var27.isBreak() || var24.isEmpty() || !((p.n)var24.getLast()).isBreak()) {
               var24.add(new p.n(var29, var27.text(), List.copyOf(var32), var34));
            }
         }

         boolean var26 = false;

         for (p.n var30 : var24) {
            var26 |= !var30.isBreak();
         }

         return var26 ? new p(p.m.SYNCED, var24, "") : p.NONE;
      }
   }

   private static y.x words(String var0) {
      Matcher var1 = WORD.matcher(var0);
      ArrayList<p.e> var2 = new ArrayList<>();
      long var3 = -1L;

      int var5;
      for (var5 = 0; var1.find(); var5 = var1.end()) {
         if (var3 >= 0L) {
            segment(var2, var3, var0.substring(var5, var1.start()));
         }

         var3 = millis(var1.group(1), var1.group(2), var1.group(3));
      }

      long var6 = -1L;
      if (var3 >= 0L) {
         var6 = clean(var0.substring(var5), false).isEmpty() ? var3 : -1L;
         segment(var2, var3, var0.substring(var5));
      }

      return new y.x(var2.size() > 1 ? var2 : List.of(), var6);
   }

   private static void segment(List<p.e> var0, long var1, String var3) {
      String var4 = clean(var3, false);
      if (!var4.isEmpty()) {
         var0.add(new p.e(var1, var4));
      } else {
         if (!var0.isEmpty()) {
            p.e var5 = (p.e)var0.getLast();
            if (var1 > var5.startMs() && !var5.hasEnd()) {
               var0.set(var0.size() - 1, new p.e(var5.startMs(), var5.text(), var1));
            }
         }
      }
   }

   private static List<p.e> moved(List<p.e> var0, long var1) {
      if (var1 != 0L && !var0.isEmpty()) {
         ArrayList var3 = new ArrayList(var0.size());

         for (p.e var5 : var0) {
            var3.add(new p.e(Math.max(0L, var5.startMs() + var1), var5.text(), var5.hasEnd() ? Math.max(0L, var5.endMs() + var1) : -1L));
         }

         return var3;
      } else {
         return var0;
      }
   }

   private static long millis(String var0, String var1, String var2) {
      long var3 = Long.parseLong(var0) * 60000L + Long.parseLong(var1) * 1000L;
      if (var2 != null && !var2.isEmpty()) {
         var3 += switch (var2.length()) {
            case 1 -> Long.parseLong(var2) * 100L;
            case 2 -> Long.parseLong(var2) * 10L;
            default -> Long.parseLong(var2);
         };
      }

      return var3;
   }

   private static String clean(String var0) {
      return clean(var0, true);
   }

   private static String clean(String var0, boolean var1) {
      StringBuilder var2 = new StringBuilder(var0.length());
      boolean var3 = false;
      int var4 = 0;

      while (var4 < var0.length()) {
         int var5 = var0.codePointAt(var4);
         var4 += Character.charCount(var5);
         if (Character.isWhitespace(var5) || var5 == 160) {
            var3 = true;
         } else if (!Character.isISOControl(var5)) {
            if (var3 && !var2.isEmpty()) {
               var2.append(' ');
            }

            var3 = false;
            var2.appendCodePoint(var5);
         }
      }

      if (var3 && !var1 && !var2.isEmpty()) {
         var2.append(' ');
      }

      return var2.toString();
   }

private record x(List<p.e> words, long end) {
}
}