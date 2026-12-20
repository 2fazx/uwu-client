package dev.uwuclient.n;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntListIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import net.minecraft.class_10182;
import net.minecraft.class_10264;
import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2684;
import net.minecraft.class_2716;
import net.minecraft.class_2726;
import net.minecraft.class_2777;
import net.minecraft.class_638;
import net.minecraft.class_7422;
import net.minecraft.class_8042;

final class p {
   private static final Int2ObjectOpenHashMap<p.b> real = new Int2ObjectOpenHashMap();
   private static final Int2ObjectOpenHashMap<class_7422> codecs = new Int2ObjectOpenHashMap();
   private static final IntOpenHashSet removed = new IntOpenHashSet();

   private p() {
   }

   static void update(class_638 var0, Iterable<e.x> var1) {
      clear();
      if (var0 != null) {
         for (e.x var3 : var1) {
            apply(var0, var3.packet());
         }
      }
   }

   static class_243 position(class_1297 var0) {
      p.b var1 = (p.b)real.get(var0.method_5628());
      return var1 == null ? null : var1.position;
   }

   static p.b get(class_1297 var0) {
      return (p.b)real.get(var0.method_5628());
   }

   static boolean removed(class_1297 var0) {
      return removed.contains(var0.method_5628());
   }

   static void clear() {
      real.clear();
      codecs.clear();
      removed.clear();
   }

   private static p.b of(int var0) {
      p.b var1 = (p.b)real.get(var0);
      if (var1 == null) {
         var1 = new p.b();
         real.put(var0, var1);
      }

      return var1;
   }

   private static void apply(class_638 var0, class_2596<?> var1) {
      switch (var1) {
         case class_8042 var4:
            for (class_2596 var14 : var4.method_48324()) {
               apply(var0, var14);
            }
            break;
         case class_2684 var5:
            class_1297 var13 = var5.method_11645(var0);
            if (var13 == null) {
               return;
            }

            p.b var16 = of(var13.method_5628());
            if (var5.method_22826()) {
               class_7422 var19 = codec(var13);
               class_243 var22 = var19.method_43489(var5.method_36150(), var5.method_36151(), var5.method_36152());
               var19.method_43494(var22);
               var16.position = var22;
            }

            if (var5.method_11652()) {
               var16.yRot = var5.method_11649();
               var16.xRot = var5.method_11650();
               var16.turned = true;
            }
            break;
         case class_10264 var6:
            class_1297 var15 = var0.method_8469(var6.comp_3223());
            if (var15 != null) {
               p.b var18 = of(var15.method_5628());
               var18.position = var6.comp_3224().comp_3148();
               codec(var15).method_43494(var18.position);
               var18.yRot = var6.comp_3224().comp_3150();
               var18.xRot = var6.comp_3224().comp_3151();
               var18.turned = true;
            }
            break;
         case class_2777 var7:
            class_1297 var17 = var0.method_8469(var7.comp_3237());
            if (var17 != null) {
               p.b var21 = of(var17.method_5628());
               class_10182 var24 = new class_10182(
                  var21.position != null ? var21.position : var17.method_73189(),
                  class_243.field_1353,
                  var21.turned ? var21.yRot : var17.method_36454(),
                  var21.turned ? var21.xRot : var17.method_36455()
               );
               class_10182 var25 = class_10182.method_63639(var24, var7.comp_3238(), var7.comp_3239());
               var21.position = var25.comp_3148();
               var21.yRot = var25.comp_3150();
               var21.xRot = var25.comp_3151();
               var21.turned = true;
            }
            break;
         case class_2726 var8:
            class_1297 var20 = var8.method_11786(var0);
            if (var20 != null) {
               p.b var23 = of(var20.method_5628());
               var23.headYaw = var8.method_11787();
               var23.headTurned = true;
            }
            break;
         case class_2716 var9:
            label57: {
               IntListIterator var10 = var9.method_36548().iterator();

               while (var10.hasNext()) {
                  int var11 = var10.nextInt();
                  real.remove(var11);
                  removed.add(var11);
               }
               break label57;
            }
         default:
      }
   }

   private static class_7422 codec(class_1297 var0) {
      class_7422 var1 = (class_7422)codecs.get(var0.method_5628());
      if (var1 == null) {
         var1 = new class_7422();
         var1.method_43494(var0.method_43389().method_60933());
         codecs.put(var0.method_5628(), var1);
      }

      return var1;
   }

   static final class b {
      class_243 position;
      float yRot;
      float xRot;
      float headYaw;
      boolean turned;
      boolean headTurned;
   }
}
