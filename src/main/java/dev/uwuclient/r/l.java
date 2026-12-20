package dev.uwuclient.r;

import dev.uwuclient.mixin.M1515;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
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

final class l implements class_11659 {
   private static final float SHADOW = 0.55F;
   private final class_11659 root;
   private final class_11785 target;
   private final a geometry;
   private final int slot;
   private final boolean body;
   private final boolean items;
   private final boolean armour;
   private final Set<class_630> skip;
   private static final class_11659 DROP = new class_11659() {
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
      }

      public void method_73480(
         class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9
      ) {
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
   };

   l(class_11659 var1, class_11785 var2, a var3, int var4, boolean var5, boolean var6, boolean var7, Set<class_630> var8) {
      this.root = var1;
      this.target = var2;
      this.geometry = var3;
      this.slot = var4;
      this.body = var5;
      this.items = var6;
      this.armour = var7;
      this.skip = var8;
   }

   static l into(a var0, int var1) {
      return new l(DROP, DROP, var0, var1, true, true, true, Set.of());
   }

   public class_11785 method_73529(int var1) {
      return new l(this.root, this.root.method_73529(var1), this.geometry, this.slot, this.body, this.items, this.armour, this.skip);
   }

   private boolean glass(class_1921 var1) {
      if (d.inItem()) {
         return this.items;
      } else {
         return armour(var1) ? this.body && this.armour : this.body;
      }
   }

   static boolean armour(class_1921 var0) {
      return armour(((M1515)var0).uwuclient$name());
   }

   static boolean armour(String var0) {
      return var0.startsWith("armor");
   }

   static boolean surface(class_1921 var0) {
      return surface(((M1515)var0).uwuclient$name());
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
            && !var0.contains("leash")
            && !var0.contains("crumbling")
            && !var0.contains("beacon")
            && !var0.contains("lightning")
            && !var0.contains("portal")
            && !var0.contains("gateway")
            && !var0.contains("breeze")
            && !var0.contains("dragon")
            && !var0.contains("water_mask")
            && !var0.contains("debug")
            && !var0.contains("weather");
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
      if (!this.glass(var4)) {
         this.target.method_73490(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      } else {
         if (surface(var4)) {
            try {
               var1.method_2819(var2);
               this.geometry.part(var1.method_63512(), var3, var4, var8, var5, this.slot, this.flags(false), this.skip);
            } catch (RuntimeException var12) {
               d.fail(var12);
            }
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
      if (!this.glass(var3)) {
         this.target.method_73494(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      } else {
         if (surface(var3)) {
            try {
               this.geometry.part(var1, var2, var3, var6, var4, this.slot, this.flags(var8), this.skip);
            } catch (RuntimeException var13) {
               d.fail(var13);
            }
         }
      }
   }

   public void method_73480(class_4587 var1, class_811 var2, int var3, int var4, int var5, int[] var6, List<class_777> var7, class_1921 var8, class_10445 var9) {
      if (!this.glass(var8)) {
         this.target.method_73480(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      } else {
         if (surface(var8)) {
            try {
               this.geometry.quads(var1.method_23760(), var7, var8, var3, this.slot, this.flags(var9 != class_10445.field_55341));
            } catch (RuntimeException var11) {
               d.fail(var11);
            }
         }
      }
   }

   private int flags(boolean var1) {
      int var2 = var1 ? 2 : 0;
      return d.inItem() ? var2 | 4 : var2;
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
      if (this.body) {
         ArrayList var4 = new ArrayList(var3.size());

         for (class_11680 var6 : var3) {
            var4.add(new class_11680(var6.comp_4546(), var6.comp_4547(), var6.comp_4548(), var6.comp_4549(), var6.comp_4550() * 0.55F));
         }

         var3 = var4;
      }

      this.target.method_73479(var1, var2, (List)var3);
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
