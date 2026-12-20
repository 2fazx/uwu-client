package dev.uwuclient.qe;

import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_10322;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2312;
import net.minecraft.class_2338;
import net.minecraft.class_2346;
import net.minecraft.class_2465;
import net.minecraft.class_2488;
import net.minecraft.class_2577;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2682;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3922;
import net.minecraft.class_4770;
import net.minecraft.class_7923;
import net.minecraft.class_2350.class_2351;

final class d_ {
   private static final Set<class_2248> SOFT = Set.of(
      class_2246.field_27879, class_2246.field_16999, class_2246.field_10588, class_2246.field_28682, class_2246.field_10029
   );
   private static final double LOW = 0.24;
   private static d_ instance;
   final byte[] space;
   final byte[] evidence;

   private d_() {
      int var1 = class_2248.field_10651.method_10204();
      this.space = new byte[var1];
      this.evidence = new byte[var1];

      for (int var2 = 0; var2 < var1; var2++) {
         class_2680 var3 = (class_2680)class_2248.field_10651.method_10200(var2);
         if (var3 != null) {
            boolean var4 = var3.method_27852(class_2246.field_28888) && var3.method_11654(class_2465.field_11459) != class_2351.field_11052;
            String var5 = class_7923.field_41175.method_10221(var3.method_26204()).method_12832();
            z.w var6 = var4 ? z.w.BUILT : z.kind(var5);
            byte var7 = space(var3);
            this.evidence[var2] = (byte)var6.ordinal();
            this.space[var2] = q.solid(var7) && var7 != 5 && z.keep(var6, var5) ? 7 : var7;
         }
      }
   }

   private static Class<?>[] parts() {
      return new Class[]{
         dev.uwuclient.ol.g.class,
         df.class,
         d5.class,
         z.class,
         b.class,
         dw.class,
         dz.class,
         dv.class,
         a.class,
         dl.class,
         d7.class,
         di.class,
         i.class,
         o.class,
         t.class,
         dg.class,
         dy.class,
         d1.class,
         p.class,
         d3.class,
         s.class,
         da.class,
         dx.class,
         c.class,
         d6.class,
         w.class,
         du.class,
         dc.class,
         dm.class,
         d4.class,
         dn.class,
         ds.class
      };
   }

   static void ready() {
      if (instance == null) {
         CompletableFuture.runAsync(() -> {
            get();

            for (Class var3 : parts()) {
               var3.getDeclaredClasses();
            }
         });
      }
   }

   static d_ get() {
      d_ var0 = instance;
      if (var0 == null) {
         var0 = instance = new d_();
      }

      return var0;
   }

   private static byte space(class_2680 var0) {
      if (var0.method_26215()) {
         return 0;
      } else if (var0.method_26227().method_15767(class_3486.field_15518)) {
         return 9;
      } else {
         class_2248 var1 = var0.method_26204();
         if (var1 == class_2246.field_10343) {
            return 10;
         } else if (!SOFT.contains(var1) && !(var1 instanceof class_4770) && !(var1 instanceof class_3922)) {
            boolean var2 = true;
            boolean var3 = false;

            try {
               class_265 var4 = var0.method_26220(class_2682.field_12294, class_2338.field_10980);
               var2 = !var4.method_1110();
               double var5 = var2 ? var4.method_1105(class_2351.field_11052) : 0.0;
               var3 = var5 > 1.01;
               if (var2 && var5 < 0.24) {
                  return (byte)(!(var1 instanceof class_2577)
                        && !(var1 instanceof class_10322)
                        && !(var1 instanceof class_2488)
                        && !(var1 instanceof class_2312)
                     ? 4
                     : 0);
               }
            } catch (RuntimeException var7) {
            }

            if (!var2) {
               return (byte)(var0.method_26227().method_15769() ? 0 : 8);
            } else if (var0.method_27852(class_2246.field_28048)) {
               return 5;
            } else {
               float var8 = var1.method_36555();
               if (!(var8 < 0.0F) && !(var8 >= 40.0F)) {
                  return (byte)(var3 ? 5 : (var1 instanceof class_2346 ? 3 : (var8 >= 1.5F && !var0.method_26164(class_3481.field_33715) ? 2 : 1)));
               } else {
                  return 6;
               }
            }
         } else {
            return 4;
         }
      }
   }

   static byte of(class_2680 var0) {
      return get().space[class_2248.method_9507(var0)];
   }
}
