package dev.uwuclient.packages.client.eh;

import dev.uwuclient.mixin.M1605;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.class_583;
import net.minecraft.class_630;
import net.minecraft.class_630.class_593;
import net.minecraft.class_630.class_618;
import net.minecraft.class_630.class_628;

public final class n {
   private static final Map<class_583<?>, List<s.b>> LAYOUTS = new WeakHashMap<>();
   public static final List<s.b> PLAYER = List.of(new s.b(0.125, 0.125, 0.25, 0.25, s.i.PLAYER), new s.b(0.625, 0.125, 0.75, 0.25, s.i.HAT));

   private n() {
   }

   public static List<s.b> of(class_583<?> var0) {
      return LAYOUTS.computeIfAbsent(var0, n::read);
   }

   private static List<s.b> read(class_583<?> var0) {
      ArrayList<s.b> var1 = new ArrayList<>();
      findHeads(var0.method_63512(), var1);
      String var2 = var0.getClass().getSimpleName();
      if (var2.equals("FrogModel")) {
         var1.replaceAll(var0x -> new s.b(var0x.u0(), var0x.v0(), var0x.u1(), var0x.v1(), s.i.CHEEKS));
         findNamed(var0.method_63512(), "left_eye", s.i.EYE, var1);
         findNamed(var0.method_63512(), "right_eye", s.i.EYE, var1);
      }

      if (!var1.isEmpty() || !var2.contains("Ghast") && !var2.contains("Bee")) {
         if (var2.equals("SlimeModel")) {
            findNamed(var0.method_63512(), "cube", s.i.CHEEKS, var1);
            findNamed(var0.method_63512(), "left_eye", s.i.EYE, var1);
            findNamed(var0.method_63512(), "right_eye", s.i.EYE, var1);
         }
      } else {
         findNamed(var0.method_63512(), "body", s.i.MOB, var1);
      }

      return List.copyOf(var1);
   }

   private static void findHeads(class_630 var0, List<s.b> var1) {
      for (Entry var3 : ((M1605)(Object)var0).uwuclient$children().entrySet()) {
         String var4 = (String)var3.getKey();
         if (var4.equals("head") || var4.endsWith("_head")) {
            front((class_630)var3.getValue(), s.i.MOB, var1);
         }

         findHeads((class_630)var3.getValue(), var1);
      }
   }

   private static void findNamed(class_630 var0, String var1, s.i var2, List<s.b> var3) {
      for (Entry var5 : ((M1605)(Object)var0).uwuclient$children().entrySet()) {
         if (((String)var5.getKey()).equals(var1)) {
            front((class_630)var5.getValue(), var2, var3);
         } else {
            findNamed((class_630)var5.getValue(), var1, var2, var3);
         }
      }
   }

   private static void front(class_630 var0, s.i var1, List<s.b> var2) {
      class_593 var3 = null;
      class_628 var4 = null;
      float var5 = 0.0F;

      for (class_628 var7 : ((M1605)(Object)var0).uwuclient$cubes()) {
         float var8 = (var7.field_3648 - var7.field_3645) * (var7.field_3647 - var7.field_3644);
         if (!(var8 <= var5)) {
            for (class_593 var12 : var7.field_3649) {
               if (var12.comp_3185().z() < -0.9F) {
                  var3 = var12;
                  var4 = var7;
                  var5 = var8;
               }
            }
         }
      }

      if (var3 != null && !(var5 < 2.0F)) {
         double var19 = 1.0;
         double var20 = 1.0;
         double var21 = 0.0;
         double var22 = 0.0;

         for (class_618 var17 : var3.comp_3184()) {
            var19 = Math.min(var19, (double)var17.comp_3187());
            var20 = Math.min(var20, (double)var17.comp_3188());
            var21 = Math.max(var21, (double)var17.comp_3187());
            var22 = Math.max(var22, (double)var17.comp_3188());
         }

         if (var19 >= 0.0 && var20 >= 0.0 && var21 <= 1.0 && var22 <= 1.0 && var21 > var19 && var22 > var20) {
            double var23 = 0.54;
            if (var1 == s.i.MOB && var4 != null) {
               var23 = eyesAboveSnout(var0, var4, 0.0F, 0.0F, var23);

               for (Entry var25 : ((M1605)(Object)var0).uwuclient$children().entrySet()) {
                  if (((String)var25.getKey()).equals("nose") || ((String)var25.getKey()).equals("snout") || ((String)var25.getKey()).equals("muzzle")) {
                     class_630 var18 = (class_630)var25.getValue();
                     var23 = eyesAboveSnout(var18, var4, var18.field_3656, var18.field_3655, var23);
                  }
               }
            }

            var2.add(new s.b(var19, var20, var21, var22, var1, var23));
         }
      }
   }

   private static double eyesAboveSnout(class_630 var0, class_628 var1, float var2, float var3, double var4) {
      for (class_628 var7 : ((M1605)(Object)var0).uwuclient$cubes()) {
         if (var7 != var1 && var7.field_3643 + var3 < var1.field_3643 - 0.1F && var7.field_3648 - var7.field_3645 >= (var1.field_3648 - var1.field_3645) * 0.4F
            )
          {
            double var8 = (var7.field_3644 + var2 - var1.field_3644) / (var1.field_3647 - var1.field_3644);
            if (var8 > 0.25) {
               var4 = Math.max(0.28, Math.min(var4, var8 - 0.16));
            }
         }
      }

      return var4;
   }

}
