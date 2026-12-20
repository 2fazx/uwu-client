package dev.uwuclient.x;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

final class p {
   static final double JOIN = 40.0;
   private static final int MAX_FINDS = 400;
   private final List<g> finds = new ArrayList<>();
   private int nextId = 1;

   List<g> all() {
      return Collections.unmodifiableList(this.finds);
   }

   void clear() {
      this.finds.clear();
   }

   g offer(g.d var1, double var2, double var4, int var6, float var7, String var8, int[] var9, boolean var10, long var11) {
      g var13 = null;
      double var14 = Double.MAX_VALUE;

      for (g var17 : this.finds) {
         double var18 = Math.hypot(var17.x - var2, var17.z - var4);
         boolean var20 = var18 <= 40.0 || inside(var17.rects, var2, var4) || var9 != null && inside(var9, var17.x, var17.z) && var17.y != Integer.MIN_VALUE;
         if (var20 && var18 < var14) {
            var14 = var18;
            var13 = var17;
         }
      }

      if (var13 == null) {
         if (this.finds.size() >= 400) {
            this.finds.stream().min(Comparator.comparingDouble(g::confidence)).ifPresent(this.finds::remove);
         }

         var13 = new g(this.nextId++, var2, var4, var11);
         this.finds.add(var13);
      }

      int var21 = var1.ordinal();
      float var22 = var13.strength[var21];
      var13.strength[var21] = var10 ? var7 : Math.max(var22, var7);
      if (var10 || var7 >= var22 || var13.detail[var21] == null) {
         var13.detail[var21] = var8;
      }

      var13.confirmed[var21] = var11;
      var13.last = var11;
      boolean var23 = var6 != Integer.MIN_VALUE;
      if (var23 && (var13.y == Integer.MIN_VALUE || var7 >= var22)) {
         var13.x = var2;
         var13.z = var4;
         var13.y = var6;
      }

      if (var9 != null && var9.length > 0) {
         var13.rects = var9;
      }

      if (var13.empty()) {
         this.finds.remove(var13);
      }

      return var13;
   }

   static boolean inside(int[] var0, double var1, double var3) {
      int var5 = (int)Math.floor(var1) >> 4;
      int var6 = (int)Math.floor(var3) >> 4;

      for (byte var7 = 0; var7 + 3 < var0.length; var7 += 4) {
         if (var5 >= var0[var7] && var5 <= var0[var7 + 2] && var6 >= var0[var7 + 1] && var6 <= var0[var7 + 3]) {
            return true;
         }
      }

      return false;
   }

   void remove(g var1) {
      this.finds.remove(var1);
   }

   g restore(double var1, double var3, int var5, float[] var6, String[] var7, int[] var8, long var9, long var11, int var13) {
      g var14 = new g(this.nextId++, var1, var3, var9);
      var14.y = var5;
      System.arraycopy(var6, 0, var14.strength, 0, Math.min(var6.length, var14.strength.length));
      System.arraycopy(var7, 0, var14.detail, 0, Math.min(var7.length, var14.detail.length));
      var14.rects = var8;
      var14.last = var11;
      var14.announced = var13;
      this.finds.add(var14);
      return var14;
   }
}
