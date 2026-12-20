package dev.uwuclient.n;

import dev.uwuclient.mixin.M1515;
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
import net.minecraft.class_630;
import net.minecraft.class_777;
import net.minecraft.class_811;
import net.minecraft.class_10017.class_10018;
import net.minecraft.class_10017.class_11680;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_11659.class_11660;
import net.minecraft.class_11659.class_11947;
import net.minecraft.class_11683.class_11792;
import net.minecraft.class_327.class_6415;
import org.joml.Quaternionf;

final class w implements class_11659 {
   private final k geometry;
   private final int slot;

   w(k var1, int var2) {
      this.geometry = var1;
      this.slot = var2;
   }

   static boolean body(String var0) {
      if (!var0.startsWith("entity_")) {
         return false;
      } else {
         return var0.contains("outline")
            ? var0.contains("no_outline")
            : !var0.contains("glint")
               && !var0.contains("eyes")
               && !var0.contains("emissive")
               && !var0.contains("shadow")
               && !var0.contains("energy")
               && !var0.contains("decal");
      }
   }

   private static boolean body(class_1921 var0) {
      return body(((M1515)var0).uwuclient$name());
   }

   public class_11785 method_73529(int var1) {
      return this;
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
      if (body(var4)) {
         try {
            var1.method_2819(var2);
            this.geometry.part(var1.method_63512(), var3, var4, var8, this.slot);
         } catch (RuntimeException var12) {
            t.fail(var12);
         }
      }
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
      if (body(var3)) {
         try {
            this.geometry.part(var1, var2, var3, var6, this.slot);
         } catch (RuntimeException var13) {
            t.fail(var13);
         }
      }
   }

   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
   }

   public void method_73484(class_4587 var1, class_1921 var2, class_1087 var3, float var4, float var5, float var6, int var7, int var8, int var9) {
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
   }

   public void method_73481(class_4587 var1, class_2680 var2, int var3, int var4, int var5) {
   }

   public void submitBlock(class_4587 var1, class_2680 var2, int var3, int var4, int var5, class_1920 var6, class_2338 var7) {
   }

   public void method_73485(class_4587 var1, class_11791 var2) {
   }

   public void method_73483(class_4587 var1, class_1921 var2, class_11660 var3) {
   }

   public void method_73479(class_4587 var1, float var2, List<class_11680> var3) {
   }

   public void method_73482(class_4587 var1, class_243 var2, int var3, class_2561 var4, boolean var5, int var6, double var7, class_12075 var9) {
   }

   public void method_73478(class_4587 var1, float var2, float var3, class_5481 var4, boolean var5, class_6415 var6, int var7, int var8, int var9, int var10) {
   }

   public void method_73488(class_4587 var1, class_10017 var2, Quaternionf var3) {
   }

   public void method_73486(class_4587 var1, class_10018 var2) {
   }

   public void method_74315(class_11947 var1) {
   }
}
