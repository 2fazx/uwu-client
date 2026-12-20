package dev.uwuclient.packages.client.o4;

import dev.uwuclient.o4.o;
import dev.uwuclient.opt.EnumValues;
import java.util.Collection;

public final class y {
   private y() {
   }

   public static o.l next(o.l var0, Collection<o.p> var1) {
      o.l var2 = best(var0, var1);
      if (var2 != null) {
         return var2;
      } else {
         for (o.p var4 : var1) {
            if (var4.region().hasRtp()) {
               return var0 != null ? var0.hop() : o.l.EU_CENTRAL.hop();
            }
         }

         return null;
      }
   }

   public static double share(o.l var0, Collection<o.p> var1) {
      if (!var0.hasRtp()) {
         return 0.0;
      } else {
         int var2 = 0;

         for (o.p var4 : var1) {
            if (var4.region() == var0) {
               var2++;
            }
         }

         return (double)var2 / var0.size();
      }
   }

   public static double expected(o.l var0, Collection<o.p> var1) {
      o.l var2 = best(null, var1);
      if (var2 == null) {
         return Double.POSITIVE_INFINITY;
      } else {
         double var3 = share(var2, var1);
         o.l var5 = best(var2, var1);
         double var6 = var5 != null ? share(var5, var1) : 0.0;
         double var8 = (2.0 - var3) / (1.0 - (1.0 - var3) * (1.0 - var6));
         return var0 == var2 ? 1.0 + (1.0 - var6) * var8 : var8;
      }
   }

   public static double within(o.l var0, Collection<o.p> var1, int var2) {
      if (best(null, var1) == null) {
         return 0.0;
      } else {
         double var3 = 1.0;
         o.l var5 = var0;

         for (int var6 = 0; var6 < var2; var6++) {
            o.l var7 = next(var5, var1);
            if (var7 == null) {
               break;
            }

            var3 *= 1.0 - share(var7, var1);
            var5 = var7;
         }

         return 1.0 - var3;
      }
   }

   private static o.l best(o.l var0, Collection<o.p> var1) {
      o.l var2 = null;
      double var3 = 0.0;

      for (o.l var8 : (o.l[])((o.l[])EnumValues.values(o.l.class))) {
         if (var8 != var0) {
            double var9 = share(var8, var1);
            if (var9 > var3) {
               var2 = var8;
               var3 = var9;
            }
         }
      }

      return var2;
   }

}
