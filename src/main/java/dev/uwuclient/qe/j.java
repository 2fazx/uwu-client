package dev.uwuclient.qe;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import dev.uwuclient.o4.o;
import dev.uwuclient.o4.o.p;

record j(int minX, int minZ, int maxX, int maxZ) {
   static final double NEAR = 64.0;
   private static final double OFF = 2.0;
   static j dev;

   static j here(class_310 var0) {
      if (var0.field_1724 == null || var0.field_1687 == null) {
         return null;
      } else if (qo.DEV && dev != null) {
         return dev;
      } else if (var0.field_1687.method_27983() == class_1937.field_25179 && B0.m65(var0)) {
         p var1 = o.at(var0.field_1724.method_23317(), var0.field_1724.method_23321());
         return var1 == null ? null : of(var1.cells());
      } else {
         return null;
      }
   }

   static j of(int[] var0) {
      return new j(var0[0] * 12500 - 225000, var0[1] * 12500 - 225000, var0[2] * 12500 - 225000, var0[3] * 12500 - 225000);
   }

   double away(double var1, double var3) {
      return Math.min(Math.min(var1 - this.minX, this.maxX - var1), Math.min(var3 - this.minZ, this.maxZ - var3));
   }

   boolean near(double var1, double var3) {
      return this.away(var1, var3) < 64.0;
   }

   boolean shut(int var1, int var2) {
      return this.away(var1 + 0.5, var2 + 0.5) < 2.0;
   }

   d7.o clip(d7.o var1) {
      byte var2 = 2;
      int var3 = Math.max(var1.minX(), this.minX + var2);
      int var4 = Math.max(var1.minZ(), this.minZ + var2);
      int var5 = Math.min(var1.maxX(), this.maxX - 1 - var2);
      int var6 = Math.min(var1.maxZ(), this.maxZ - 1 - var2);
      return var3 <= var5 && var4 <= var6 ? new d7.o(var3, var4, var5, var6) : null;
   }
}
