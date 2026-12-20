package dev.uwuclient.packages.duels.eg;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_239.class_240;

final class j implements k.v {
   private final class_310 mc;
   private final double width;
   private final double height;
   private final k.g origin;
   private final class_243 originPosition;
   private final Map<k.g, Boolean> standing = new HashMap<>();

   j(class_310 var1) {
      this.mc = var1;
      this.width = var1.field_1724.method_17681();
      this.height = var1.field_1724.method_17682();
      this.originPosition = var1.field_1724.method_73189();
      this.origin = cell(this.originPosition);
   }

   private class_243 point(k.g var1) {
      return var1.equals(this.origin) ? this.originPosition : position(var1);
   }

   static class_243 position(k.g var0) {
      return new class_243(var0.x() + 0.5, var0.y(), var0.z() + 0.5);
   }

   static k.g cell(class_243 var0) {
      class_2338 var1 = class_2338.method_49638(var0);
      return new k.g(var1.method_10263(), var1.method_10264(), var1.method_10260());
   }

   private class_238 body(class_243 var1) {
      return new class_238(
         var1.field_1352 - this.width / 2.0,
         var1.field_1351 + 0.002,
         var1.field_1350 - this.width / 2.0,
         var1.field_1352 + this.width / 2.0,
         var1.field_1351 + this.height,
         var1.field_1350 + this.width / 2.0
      );
   }

   @Override
   public boolean standable(k.g var1) {
      return this.standing.computeIfAbsent(var1, var1x -> this.clear(this.point(var1x), true));
   }

   boolean clear(class_243 var1, boolean var2) {
      class_238 var3 = this.body(var1);

      for (class_2338 var5 : class_2338.method_10097(
         class_2338.method_49637(var3.field_1323, var3.field_1322, var3.field_1321), class_2338.method_49637(var3.field_1320, var3.field_1325, var3.field_1324)
      )) {
         if (!a.loaded(this.mc, var5) || a.hazard(this.mc, var5)) {
            return false;
         }
      }

      if (!this.mc.field_1687.method_8587(this.mc.field_1724, var3)) {
         return false;
      } else if (!var2) {
         return true;
      } else {
         for (class_2338 var7 : class_2338.method_10097(
            class_2338.method_49637(var3.field_1323 + 0.001, var1.field_1351 - 0.05, var3.field_1321 + 0.001),
            class_2338.method_49637(var3.field_1320 - 0.001, var1.field_1351 - 0.05, var3.field_1324 - 0.001)
         )) {
            if (!a.loaded(this.mc, var7)
               || a.hazard(this.mc, var7)
               || !this.mc.field_1687.method_8320(var7).method_26206(this.mc.field_1687, var7, class_2350.field_11036)) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public boolean move(k.g var1, k.g var2) {
      return this.sweep(this.point(var1), this.point(var2));
   }

   class_243 stepOut() {
      if (!this.mc.field_1687.method_20812(this.mc.field_1724, this.body(this.originPosition).method_1011(0.001)).iterator().hasNext()) {
         return null;
      } else {
         class_243 var1 = position(this.origin);
         if (!(Math.abs(this.originPosition.field_1351 - var1.field_1351) > 0.01) && this.clear(var1, true)) {
            class_243 var2 = var1.method_1020(this.originPosition).method_18805(1.0, 0.0, 1.0);
            if (var2.method_37268() < 0.01) {
               return null;
            } else {
               for (class_243 var6 : new class_243[]{var2.method_18805(1.0, 0.0, 0.0), var2.method_18805(0.0, 0.0, 1.0), var2}) {
                  if (!(var6.method_1027() < 0.01)) {
                     class_243 var7 = var6.method_1029().method_1021(0.5);
                     if (this.safeStepOut(var7)) {
                        return this.originPosition.method_1019(var7);
                     }
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      }
   }

   boolean safeStepOut(class_243 var1) {
      class_243 var2 = this.originPosition.method_1019(var1.method_1021(0.6));
      return this.clear(var2, true) && this.sweep(var2, this.originPosition.method_1019(var1.method_1021(1.4)));
   }

   boolean jumpClear(class_243 var1, class_243 var2) {
      return this.clear(var1, true)
         && this.sweep(var1, var2)
         && this.clear(var1.method_1031(0.0, 1.26, 0.0), false)
         && this.clear(var2.method_1031(0.0, 1.26, 0.0), false)
         && this.mc.field_1687.method_8587(this.mc.field_1724, this.body(var1).method_18804(var2.method_1020(var1).method_1031(0.0, 1.26, 0.0)));
   }

   boolean sweep(class_243 var1, class_243 var2) {
      double var3 = var2.field_1351 - var1.field_1351;
      if (!(var3 > 1.01) && !(var3 < -1.01)) {
         int var5 = Math.max(5, (int)Math.ceil(var1.method_1022(var2) * 8.0));

         for (int var6 = 1; var6 <= var5; var6++) {
            double var7 = (double)var6 / var5;
            class_243 var9;
            if (var3 > 0.4) {
               double var10 = Math.clamp((var7 - 0.4) / 0.6, 0.0, 1.0);
               var9 = new class_243(
                  var1.field_1352 + (var2.field_1352 - var1.field_1352) * var10,
                  var1.field_1351 + (var7 < 0.4 ? var7 / 0.4 * 1.2 : 1.2 - (var7 - 0.4) / 0.6 * (1.2 - var3)),
                  var1.field_1350 + (var2.field_1350 - var1.field_1350) * var10
               );
            } else if (var3 < -0.4) {
               var9 = new class_243(
                  var1.field_1352 + (var2.field_1352 - var1.field_1352) * var7,
                  var7 < 0.8 ? var1.field_1351 : var1.field_1351 + var3 * ((var7 - 0.8) / 0.2),
                  var1.field_1350 + (var2.field_1350 - var1.field_1350) * var7
               );
            } else {
               var9 = var1.method_35590(var2, var7);
            }

            if (!this.clear(var9, Math.abs(var3) < 0.4)) {
               return false;
            }
         }

         return Math.abs(var3) < 0.4 || this.clear(var2, true);
      } else {
         return false;
      }
   }

   @Override
   public double pressure(k.g var1, double var2, double var4) {
      class_243 var6 = new class_243(var2 - var1.x() - 0.5, 0.0, var4 - var1.z() - 0.5).method_1029();
      class_2338 var7 = class_2338.method_49637(var2 + var6.field_1352 * 1.2, var1.y(), var4 + var6.field_1350 * 1.2);
      double var8 = a.loaded(this.mc, var7) && !this.mc.field_1687.method_8320(var7).method_26220(this.mc.field_1687, var7).method_1110() ? 1.0 : 0.0;
      class_243 var10 = this.point(var1).method_1031(0.0, this.mc.field_1724.method_5751(), 0.0);
      boolean var11 = false;

      for (double var15 : new double[]{1.6, 1.1, 0.35}) {
         if (a.clip(this.mc, var10, new class_243(var2, var1.y() + var15, var4), false).method_17783() == class_240.field_1333) {
            var11 = true;
            break;
         }
      }

      return var8 - (var11 ? 0 : 6);
   }

}
