package dev.uwuclient.packages.duels.o_;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_4590;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8150;
import net.minecraft.class_8113.class_8114;
import net.minecraft.class_8113.class_8115;
import net.minecraft.class_8113.class_8229;
import net.minecraft.class_8113.class_8115.class_8225;
import org.joml.Matrix4f;
import org.joml.Vector3f;

final class c {
   static final double STAND = 1.7;
   private static final double SEARCH = 14.0;
   private static final double JOIN = 0.35;

   private c() {
   }

   static c.m find(class_638 var0, class_746 var1, class_243 var2, class_243 var3, dev.uwuclient.packages.duels.o_.k.n var4, c.m var5) {
      class_243 var6 = var1.method_33571();
      class_238 var7 = var1.method_5829().method_1009(14.0, 6.0, 14.0);
      ArrayList<c.k> var8 = new ArrayList<>();
      ArrayList<class_8150> var9 = new ArrayList();

      for (class_1297 var11 : var0.method_8333((class_1297)null, var7, var0x -> var0x instanceof class_8115 || var0x instanceof class_8150)) {
         if (!var11.method_31481()) {
            if (var11 instanceof class_8150 var12) {
               var9.add(var12);
            } else if (var11 instanceof class_8115 var13 && var8.size() < 400) {
               class_238 var14 = drawn(var13);
               class_8225 var15 = var13.method_49778();
               if (var14 != null && var14.method_17939() < 8.0 && var14.method_17940() < 8.0 && var14.method_17941() < 8.0 && var15 != null) {
                  var8.add(new c.k(var14, gateLike(var15.comp_1319())));
               }
            }
         }
      }

      ArrayList<c.m> var25 = new ArrayList<>();

      for (List<c.k> var30 : groups(var8)) {
         class_238 var34 = ((c.k)var30.get(0)).box();
         int var37 = 0;

         for (c.k var16 : var30) {
            var34 = var34.method_991(var16.box());
            var37 += var16.gateLike() ? 1 : 0;
         }

         boolean var41 = Math.min(var34.method_17939(), var34.method_17941()) <= 1.6
            && Math.max(var34.method_17939(), var34.method_17941()) >= 1.5
            && var34.method_17940() >= 1.5;
         if (var37 >= 2 || var30.size() >= 6 && var41) {
            class_243 var45 = normal(var34, var3);
            class_8150 var17 = null;
            double var18 = Double.MAX_VALUE;

            for (class_8150 var21 : var9) {
               class_238 var22 = var21.method_5829();
               if (var22.method_994(var34.method_1014(1.0))) {
                  double var23 = var22.method_1005().method_1025(var34.method_1005());
                  if (var23 < var18) {
                     var18 = var23;
                     var17 = var21;
                  }
               }
            }

            if (var17 != null) {
               var25.add(new c.m(c.u.INTERACTION, var17.method_5829(), var34, var17, var45, var30.size()));
            } else {
               var25.add(new c.m(c.u.DISPLAY, var34, var34, null, var45, var37 >= 2 ? var30.size() : var30.size() / 2));
            }
         }
      }

      for (class_8150 var31 : var9) {
         class_238 var35 = var31.method_5829();
         if (ahead(var6, var2, var35.method_1005()) > 0.85 && var35.method_17940() >= 1.0 && flat(var6, var35.method_1005()) < 9.0) {
            var25.add(new c.m(c.u.INTERACTION, var35, var35, var31, normal(var35, var3), 1));
         }
      }

      if (var4 != null) {
         for (List<class_2338> var32 : blockGroups(var4.gates())) {
            class_238 var36 = new class_238((class_2338)var32.get(0));
            boolean var38 = true;

            for (class_2338 var46 : var32) {
               var36 = var36.method_991(new class_238(var46));
               var38 &= dev.uwuclient.packages.duels.o_.k.pane(var0.method_8320(var46));
            }

            c.m var43 = new c.m(c.u.BLOCK, var36, var36, null, normal(var36, var3), var32.size());
            if (!var38 || var32.size() >= 4) {
               var25.add(var43);
            }
         }
      }

      c.m var29 = null;
      double var33 = -Double.MAX_VALUE;

      for (c.m var44 : var25) {
         boolean var47 = var5 != null && var5.same(var44);
         double var48 = ahead(var6, var2, var44.centre());
         if ((!(var48 < 0.2) || var47) && (!(var44.before(var3) < -0.5) || var47)) {
            double var19 = switch (var44.kind()) {
               case BLOCK -> 0.0;
               case DISPLAY -> 6.0;
               case INTERACTION -> var44.members() > 1 ? 8.0 : 4.0;
            };
            double var49 = var48 * 10.0 + var19 + Math.min(var44.members(), 12) * 0.4 - flat(var6, var44.centre()) * 0.25 + (var47 ? 50.0 : 0.0);
            if (var49 > var33) {
               var33 = var49;
               var29 = var44;
            }
         }
      }

      return var29;
   }

   static class_238 drawn(class_8115 var0) {
      class_8229 var1 = var0.method_49777();
      if (var1 == null) {
         return null;
      } else {
         Matrix4f var2 = new Matrix4f();
         if (var1.comp_1329() == class_8114.field_42406) {
            var2.rotationYXZ((float) (-Math.PI / 180.0) * var0.method_36454(), (float) (Math.PI / 180.0) * var0.method_36455(), 0.0F);
         }

         var2.mul(((class_4590)var1.comp_1328().method_48888(var0.method_48844(1.0F))).method_22936());
         float var3 = Float.MAX_VALUE;
         float var4 = Float.MAX_VALUE;
         float var5 = Float.MAX_VALUE;
         float var6 = -Float.MAX_VALUE;
         float var7 = -Float.MAX_VALUE;
         float var8 = -Float.MAX_VALUE;
         Vector3f var9 = new Vector3f();

         for (int var10 = 0; var10 < 8; var10++) {
            var2.transformPosition(var10 & 1, var10 >> 1 & 1, var10 >> 2 & 1, var9);
            var3 = Math.min(var3, var9.x);
            var4 = Math.min(var4, var9.y);
            var5 = Math.min(var5, var9.z);
            var6 = Math.max(var6, var9.x);
            var7 = Math.max(var7, var9.y);
            var8 = Math.max(var8, var9.z);
         }

         if (Float.isFinite(var3) && Float.isFinite(var6) && !(var6 - var3 < 0.001) && !(var7 - var4 < 0.001)) {
            class_243 var11 = var0.method_73189();
            return new class_238(
               var11.field_1352 + var3,
               var11.field_1351 + var4,
               var11.field_1350 + var5,
               var11.field_1352 + var6,
               var11.field_1351 + var7,
               var11.field_1350 + var8
            );
         } else {
            return null;
         }
      }
   }

   private static boolean gateLike(class_2680 var0) {
      return dev.uwuclient.packages.duels.o_.k.gate(var0) || var0.method_26164(class_3481.field_61888);
   }

   static class_243 normal(class_238 var0, class_243 var1) {
      class_243 var2 = var0.method_1005();
      double var3 = var1.field_1352 - var2.field_1352;
      double var5 = var1.field_1350 - var2.field_1350;
      boolean var7 = Math.abs(var0.method_17939() - var0.method_17941()) < 0.3 ? Math.abs(var3) >= Math.abs(var5) : var0.method_17939() < var0.method_17941();
      return var7 ? new class_243(var3 >= 0.0 ? 1.0 : -1.0, 0.0, 0.0) : new class_243(0.0, 0.0, var5 >= 0.0 ? 1.0 : -1.0);
   }

   static double ahead(class_243 var0, class_243 var1, class_243 var2) {
      class_243 var3 = new class_243(var2.field_1352 - var0.field_1352, 0.0, var2.field_1350 - var0.field_1350);
      return var3.method_1027() < 1.0E-6 ? 1.0 : var3.method_1029().method_1026(var1);
   }

   private static double flat(class_243 var0, class_243 var1) {
      double var2 = var0.field_1352 - var1.field_1352;
      double var4 = var0.field_1350 - var1.field_1350;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   private static List<List<c.k>> groups(List<c.k> var0) {
      int var1 = var0.size();
      int[] var2 = new int[var1];
      int var3 = 0;

      while (var3 < var1) {
         var2[var3] = var3++;
      }

      for (int var6 = 0; var6 < var1; var6++) {
         class_238 var4 = ((c.k)var0.get(var6)).box().method_1014(0.35);

         for (int var5 = var6 + 1; var5 < var1; var5++) {
            if (var4.method_994(((c.k)var0.get(var5)).box())) {
               var2[root(var2, var6)] = root(var2, var5);
            }
         }
      }

      LinkedHashMap<Integer, ArrayList<c.k>> var7 = new LinkedHashMap<>();

      for (int var8 = 0; var8 < var1; var8++) {
         var7.computeIfAbsent(root(var2, var8), var0x -> new ArrayList<>()).add((c.k)var0.get(var8));
      }

      return new ArrayList<>(var7.values());
   }

   private static List<List<class_2338>> blockGroups(List<class_2338> var0) {
      ArrayList<c.k> var1 = new ArrayList<>();

      for (class_2338 var3 : var0) {
         var1.add(new c.k(new class_238(var3), true));
      }

      ArrayList<List<class_2338>> var8 = new ArrayList<>();

      for (List<c.k> var4 : groups(var1)) {
         ArrayList<class_2338> var5 = new ArrayList<>();

         for (c.k var7 : var4) {
            var5.add(class_2338.method_49638(var7.box().method_1005()));
         }

         var8.add(var5);
      }

      return var8;
   }

   private static int root(int[] var0, int var1) {
      while (var0[var1] != var1) {
         var0[var1] = var0[var0[var1]];
         var1 = var0[var1];
      }

      return var1;
   }

private record k(class_238 box, boolean gateLike) {
}

   record m(c.u kind, class_238 box, class_238 shown, class_1297 entity, class_243 normal, int members) {
      class_243 centre() {
         return this.shown.method_1005();
      }

      class_243 aim(class_243 var1) {
         class_243 var2 = this.centre();
         double var3 = inside(var2.field_1352, this.box.field_1323, this.box.field_1320);
         double var5 = inside(var2.field_1350, this.box.field_1321, this.box.field_1324);
         if (this.kind == c.u.BLOCK) {
            if (this.normal.field_1352 != 0.0) {
               var5 = Math.floor(var5) + 0.5;
            } else {
               var3 = Math.floor(var3) + 0.5;
            }
         }

         if (this.normal.field_1352 != 0.0) {
            var3 = this.box.method_1005().field_1352;
         } else {
            var5 = this.box.method_1005().field_1350;
         }

         double var7 = this.box.method_17940();
         double var9 = Math.min(0.3, var7 * 0.25);
         double var11 = class_3532.method_15350(var1.field_1351, this.box.field_1322 + var9, this.box.field_1325 - var9);
         return new class_243(var3, var11, var5);
      }

      private static double inside(double var0, double var2, double var4) {
         return var4 - var2 <= 0.2 ? (var2 + var4) * 0.5 : class_3532.method_15350(var0, var2 + 0.1, var4 - 0.1);
      }

      class_243 stand(class_243 var1, double var2) {
         double var4 = this.normal.field_1352 != 0.0
            ? (this.normal.field_1352 > 0.0 ? this.box.field_1320 : this.box.field_1323)
            : (this.normal.field_1350 > 0.0 ? this.box.field_1324 : this.box.field_1321);
         double var6 = this.normal.field_1352 != 0.0 ? var4 - var1.field_1352 : var4 - var1.field_1350;
         double var8 = Math.abs(var6) + 1.7;
         return new class_243(var1.field_1352 + this.normal.field_1352 * var8, var2, var1.field_1350 + this.normal.field_1350 * var8);
      }

      double before(class_243 var1) {
         if (this.normal.field_1352 != 0.0) {
            return this.normal.field_1352 > 0.0 ? var1.field_1352 - this.shown.field_1320 : this.shown.field_1323 - var1.field_1352;
         } else {
            return this.normal.field_1350 > 0.0 ? var1.field_1350 - this.shown.field_1324 : this.shown.field_1321 - var1.field_1350;
         }
      }

      double beside(class_243 var1) {
         return Math.abs(this.along(this.centre(), var1));
      }

      double along(class_243 var1, class_243 var2) {
         return this.normal.field_1352 != 0.0 ? var2.field_1350 - var1.field_1350 : var2.field_1352 - var1.field_1352;
      }

      class_243 square(class_243 var1, class_243 var2) {
         double var3 = class_3532.method_15350(this.along(var1, var2), -0.5, 0.5);
         return this.normal.field_1352 != 0.0
            ? new class_243(var1.field_1352, var1.field_1351, inside(var1.field_1350 + var3, this.box.field_1321, this.box.field_1324))
            : new class_243(inside(var1.field_1352 + var3, this.box.field_1323, this.box.field_1320), var1.field_1351, var1.field_1350);
      }

      boolean closes(double var1) {
         return this.shown.field_1322 <= var1 + 1.4 && this.shown.field_1325 >= var1 + 0.6;
      }

      boolean same(c.m var1) {
         return this.shown.method_1014(0.6).method_994(var1.shown) && this.kind == c.u.BLOCK == (var1.kind == c.u.BLOCK);
      }

      Optional<class_243> meet(class_243 var1, class_243 var2) {
         class_243 var3 = var2.method_1019(var2.method_1020(var1).method_1029().method_1021(4.0));
         return this.box.method_992(var1, var3);
      }

}

   static enum u {
      BLOCK,
      DISPLAY,
      INTERACTION;

}
}