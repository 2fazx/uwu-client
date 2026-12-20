package dev.uwuclient.od;

import dev.uwuclient.mixin.M1515;
import dev.uwuclient.mixin.M1605;
import java.util.List;
import java.util.function.Function;
import net.minecraft.class_10017;
import net.minecraft.class_1058;
import net.minecraft.class_1087;
import net.minecraft.class_11515;
import net.minecraft.class_11659;
import net.minecraft.class_11785;
import net.minecraft.class_11791;
import net.minecraft.class_12075;
import net.minecraft.class_1920;
import net.minecraft.class_1921;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5481;
import net.minecraft.class_563;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_9950;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_327.class_6415;
import net.minecraft.class_630.class_628;
import org.joml.Quaternionf;

final class g implements class_11659 {
   private final class_11659 root;
   private final class_11785 target;
   private final y geometry;
   private final e frame;
   private final int slot;

   g(class_11659 var1, class_11785 var2, y var3, e var4, int var5) {
      this.root = var1;
      this.target = var2;
      this.geometry = var3;
      this.frame = var4;
      this.slot = var5;
   }

   public class_11785 method_73529(int var1) {
      return new g(this.root, this.root.method_73529(var1), this.geometry, this.frame, this.slot);
   }

   public <S> void method_73490(
      class_3879<? super S> var1,
      S var2,
      class_4587 var3,
      class_1921 var4,
      int var5,
      int var6,
      int var7,
      class_1058 var8,
      int var9,
      class_11792 var10
   ) {
      try {
         capture(var1, var2, var3, var4, var8, this.geometry, this.frame, this.slot);
      } catch (RuntimeException var12) {
         b.fail(var12);
      }

      this.target.method_73490(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   static <S> void capture(class_3879<? super S> var0, S var1, class_4587 var2, class_1921 var3, class_1058 var4, y var5, e var6, int var7) {
      String var8 = ((M1515)var3).uwuclient$name();
      if (surface(var8)) {
         boolean var10 = false;
         byte var9;
         if (var0 instanceof class_563 || var0 instanceof class_9950) {
            var9 = 2;
         } else if (armour(var8)) {
            var9 = 1;
         } else {
            if (!(var0 instanceof class_572) || var6.posed(var7)) {
               return;
            }

            var9 = 0;
            var10 = true;
         }

         var0.method_2819(var1);
         if (var10) {
            pose((class_572<?>)var0, var2, var6, var7);
         }

         var5.part(var0.method_63512(), var2, var3, var4, var7, var9);
      }
   }

   static void pose(class_572<?> var0, class_4587 var1, e var2, int var3) {
      class_630[] var4 = new class_630[]{var0.field_3398, var0.field_3391, var0.field_3401, var0.field_27433, var0.field_3392, var0.field_3397};
      var2.markPosed(var3);
      class_630 var5 = var0.method_63512();
      if (var5.field_3665) {
         var1.method_22903();
         var5.method_22703(var1);

         for (int var6 = 0; var6 < var4.length; var6++) {
            class_630 var7 = var4[var6];
            if (var7.field_3665) {
               List var8 = ((M1605)(Object)var7).uwuclient$cubes();
               if (!var8.isEmpty()) {
                  class_628 var9 = (class_628)var8.getFirst();
                  var1.method_22903();
                  var7.method_22703(var1);
                  var2.part(
                     var3,
                     var6,
                     var1.method_23760().method_23761(),
                     var9.field_3645,
                     var9.field_3644,
                     var9.field_3643,
                     var9.field_3648,
                     var9.field_3647,
                     var9.field_3646
                  );
                  var1.method_22909();
               }
            }
         }

         var1.method_22909();
      }
   }

   static boolean surface(String var0) {
      return var0.contains("outline")
         ? var0.contains("no_outline")
         : !var0.contains("glint")
            && !var0.contains("eyes")
            && !var0.contains("energy")
            && !var0.contains("emissive")
            && !var0.contains("shadow")
            && !var0.contains("lines")
            && !var0.startsWith("text")
            && !var0.contains("crumbling");
   }

   static boolean armour(String var0) {
      return var0.startsWith("armor");
   }

   public void method_73494(
      class_630 var1,
      class_4587 var2,
      class_1921 var3,
      int var4,
      int var5,
      class_1058 var6,
      boolean var7,
      boolean var8,
      int var9,
      class_11792 var10,
      int var11
   ) {
      this.target.method_73494(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      this.target.method_73480(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
      this.target.method_73484(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public void submitBlockStateModel(
      class_4587 var1,
      Function<class_11515, class_1921> var2,
      class_1087 var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      class_1920 var10,
      class_2338 var11,
      class_2680 var12
   ) {
      this.target.submitBlockStateModel(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12);
   }

   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
      this.target.method_73481(var1, var2, var3, var4, var5);
   }

   public void submitBlock(class_4587 var1, class_2680 var2, int var3, int var4, int var5, class_1920 var6, class_2338 var7) {
      this.target.submitBlock(var1, var2, var3, var4, var5, var6, var7);
   }

   public void method_73485(class_4587 var1, class_11791 var2) {
      this.target.method_73485(var1, var2);
   }

   public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
      this.target.method_73483(var1, var2, var3);
   }

   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
      this.target.method_73479(var1, var2, var3);
   }

   public void method_73482(class_4587 var1, class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
      this.target.method_73482(var1, var2, var3, var4, var5, var6, var7, var9);
   }

   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
      this.target.method_73478(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
      this.target.method_73488(var1, var2, var3);
   }

   public void method_73486(class_4587 var1, class_10018 var2) {
      this.target.method_73486(var1, var2);
   }

   public void method_74315(class_11947 var1) {
      this.target.method_74315(var1);
   }
}
