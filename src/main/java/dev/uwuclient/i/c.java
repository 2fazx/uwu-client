package dev.uwuclient.i;

import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.class_2583;
import net.minecraft.class_5223;
import net.minecraft.class_5224;
import net.minecraft.class_5251;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_5225.class_5231;
import net.minecraft.class_5348.class_5245;
import net.minecraft.class_5348.class_5246;

public final class c {
   private c() {
   }

   public static class_5481 sequence(class_5481 var0) {
      return (class_5481)(!(var0 instanceof c.s) && var0 != class_5481.field_26385 && dev.uwuclient.i.v.active() ? new c.d(var0) : var0);
   }

   public static class_5348 text(class_5348 var0) {
      if (var0 instanceof c.s) {
         return var0;
      } else {
         w var1 = dev.uwuclient.i.v.table();
         if (var1 == null) {
            return var0;
         } else {
            l var2 = l.acquire();

            class_5348 var3;
            try {
               class_5223.method_27476(var0, class_2583.field_24360, collector(var2));
               if (var2.run(var1)) {
                  ArrayList var11 = new ArrayList();
                  StringBuilder var4 = new StringBuilder();
                  class_2583 var5 = null;

                  for (int var6 = 0; var6 < var2.outLength; var6++) {
                     class_2583 var7 = style(var2, var6);
                     if (var5 != null && !var7.equals(var5)) {
                        var11.add(class_5348.method_29431(var4.toString(), var5));
                        var4.setLength(0);
                     }

                     var5 = var7;
                     var4.appendCodePoint(var2.outCp[var6]);
                  }

                  if (var5 != null) {
                     var11.add(class_5348.method_29431(var4.toString(), var5));
                  }

                  return new c.v(class_5348.method_29432(var11));
               }

               var3 = var0;
            } finally {
               var2.release();
            }

            return var3;
         }
      }
   }

   public static float width(String var0, class_5231 var1) {
      w var2 = dev.uwuclient.i.v.table();
      l var3 = l.acquire();

      float var4;
      try {
         class_5223.method_27479(var0, class_2583.field_24360, collector(var3));
         var4 = width(var3, var2, var1);
      } finally {
         var3.release();
      }

      return var4;
   }

   public static float width(class_5348 var0, class_5231 var1) {
      w var2 = dev.uwuclient.i.v.table();
      l var3 = l.acquire();

      float var4;
      try {
         class_5223.method_27476(var0, class_2583.field_24360, collector(var3));
         var4 = width(var3, var2, var1);
      } finally {
         var3.release();
      }

      return var4;
   }

   private static float width(l var0, w var1, class_5231 var2) {
      float var3 = 0.0F;
      if (var1 != null && var0.run(var1)) {
         for (int var5 = 0; var5 < var0.outLength; var5++) {
            var3 += var2.getWidth(var0.outCp[var5], style(var0, var5));
         }
      } else {
         for (int var4 = 0; var4 < var0.length; var4++) {
            var3 += var2.getWidth(var0.cps[var4], (class_2583)var0.styles[var4]);
         }
      }

      return var3;
   }

   public static boolean iterate(String var0, class_2583 var1, class_5224 var2) {
      w var3 = dev.uwuclient.i.v.table();
      if (var3 == null) {
         return class_5223.method_27479(var0, var1, var2);
      } else {
         l var4 = l.acquire();

         boolean var5;
         try {
            class_5223.method_27479(var0, var1, collector(var4));
            var5 = var4.run(var3) ? emit(var4, var2) : replay(var4, var2);
         } finally {
            var4.release();
         }

         return var5;
      }
   }

   public static String plain(String var0) {
      w var1 = dev.uwuclient.i.v.table();
      if (var1 != null && !var0.isEmpty()) {
         l var2 = l.acquire();

         String var3;
         try {
            class_5223.method_27479(var0, class_2583.field_24360, collector(var2));
            var3 = var2.run(var1) ? var2.output() : var0;
         } finally {
            var2.release();
         }

         return var3;
      } else {
         return var0;
      }
   }

   static class_5224 collector(l var0) {
      return (var1, var2, var3) -> {
         var0.add(var1, var3, var2, var2.method_10973());
         return true;
      };
   }

   private static class_2583 style(l var0, int var1) {
      return paint((class_2583)var0.styles[var0.outSrc[var1]], var0.outPaint[var1]);
   }

   static class_2583 paint(class_2583 var0, r var1) {
      if (var1 == null) {
         return var0;
      } else {
         class_2583 var2 = var1.rgb() >= 0 ? var0.method_27703(class_5251.method_27717(var1.rgb())) : var0;
         if (var1.has(1) || var1.clears(1)) {
            var2 = var2.method_10982(var1.has(1));
         }

         if (var1.has(2) || var1.clears(2)) {
            var2 = var2.method_10978(var1.has(2));
         }

         if (var1.has(4) || var1.clears(4)) {
            var2 = var2.method_30938(var1.has(4));
         }

         if (var1.has(8) || var1.clears(8)) {
            var2 = var2.method_36140(var1.has(8));
         }

         if (var1.has(16) || var1.clears(16)) {
            var2 = var2.method_36141(var1.has(16));
         }

         return var2;
      }
   }

   private static boolean replay(l var0, class_5224 var1) {
      for (int var2 = 0; var2 < var0.length; var2++) {
         if (!var1.accept(var0.indices[var2], (class_2583)var0.styles[var2], var0.cps[var2])) {
            return false;
         }
      }

      return true;
   }

   private static boolean emit(l var0, class_5224 var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var0.outLength; var3++) {
         int var4 = var0.outSrc[var3];
         var2 = var3 > 0 && var0.outSrc[var3 - 1] == var4 ? var2 + 1 : 0;
         if (!var1.accept(var0.indices[var4] + var2, style(var0, var3), var0.outCp[var3])) {
            return false;
         }
      }

      return true;
   }

   private record d(class_5481 inner) implements class_5481, c.s {
      public boolean accept(class_5224 var1) {
         w var2 = dev.uwuclient.i.v.table();
         if (var2 == null) {
            return this.inner.accept(var1);
         } else {
            l var3 = l.acquire();

            boolean var4;
            try {
               this.inner.accept(c.collector(var3));
               var4 = var3.run(var2) ? c.emit(var3, var1) : c.replay(var3, var1);
            } finally {
               var3.release();
            }

            return var4;
         }
      }
   }

   public interface s {
   }

   private record v(class_5348 inner) implements class_5348, c.s {
      public <T> Optional<T> method_27657(class_5245<T> var1) {
         return this.inner.method_27657(var1);
      }

      public <T> Optional<T> method_27658(class_5246<T> var1, class_2583 var2) {
         return this.inner.method_27658(var1, var2);
      }
   }
}
