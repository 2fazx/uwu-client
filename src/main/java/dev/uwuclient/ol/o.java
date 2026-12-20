package dev.uwuclient.ol;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1923;
import net.minecraft.class_1959;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2826;
import net.minecraft.class_2839;
import net.minecraft.class_2841;
import net.minecraft.class_2843;
import net.minecraft.class_2919;
import net.minecraft.class_2922;
import net.minecraft.class_2925;
import net.minecraft.class_3754;
import net.minecraft.class_4543;
import net.minecraft.class_4766;
import net.minecraft.class_5284;
import net.minecraft.class_5309;
import net.minecraft.class_5539;
import net.minecraft.class_5742;
import net.minecraft.class_5817;
import net.minecraft.class_5820;
import net.minecraft.class_5869;
import net.minecraft.class_5870;
import net.minecraft.class_5873;
import net.minecraft.class_6108;
import net.minecraft.class_6350;
import net.minecraft.class_6563;
import net.minecraft.class_6568;
import net.minecraft.class_6643;
import net.minecraft.class_6748;
import net.minecraft.class_6880;
import net.minecraft.class_7138;
import net.minecraft.class_7887;
import net.minecraft.class_7924;
import net.minecraft.class_8198;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_6350.class_6351;
import net.minecraft.class_6350.class_6565;
import net.minecraft.class_7225.class_7874;

final class o {
   static final int MIN_Y = -64;
   private static final int ROOF = 5;
   private static final int CELL = 4;
   private static final int CELL_HEIGHT = 8;
   private static class_7874 vanilla;
   private static o last;
   final long seed;
   private final class_5284 settings;
   private final class_3754 generator;
   private final class_4766 biomes;
   private final class_7138 random;
   private final class_6565 fluids;
   private final class_4543 zoomed;
   private final class_5539 low = class_5539.method_39034(-64, 128);
   private final class_5539 whole = class_5539.method_39034(-64, 384);
   private final class_2826[] noSections = new class_2826[8];
   private final Long2ObjectOpenHashMap<List<class_2922<?>>> carversAt = new Long2ObjectOpenHashMap();
   private final Map<class_1959, List<class_2922<?>>> carversOf = new IdentityHashMap<>();

   static synchronized o of(long var0) {
      if (last == null || last.seed != var0) {
         last = new o(var0);
      }

      return last;
   }

   o(long var1) {
      class_7874 var3 = vanilla();
      this.seed = var1;
      class_5284 var4 = (class_5284)var3.method_46762(class_7924.field_41243).method_46747(class_5284.field_26355).comp_349();
      this.settings = new class_5284(
         var4.comp_474(),
         var4.comp_475(),
         var4.comp_476(),
         var4.comp_477(),
         var4.comp_478(),
         var4.comp_538(),
         var4.comp_479(),
         var4.comp_480(),
         var4.comp_481(),
         false,
         var4.comp_483()
      );
      this.biomes = class_4766.method_49503(var3.method_46762(class_7924.field_43089).method_46747(class_8198.field_42992));
      this.generator = new class_3754(this.biomes, class_6880.method_40223(this.settings));
      this.random = class_7138.method_41556(this.settings, var3.method_46762(class_7924.field_41244), var1);
      this.zoomed = new class_4543(
         (var1x, var2, var3x) -> this.biomes.method_38109(var1x, var2, var3x, this.random.method_42371()), class_4543.method_27984(var1)
      );
      class_6351 var5 = new class_6351(-54, class_2246.field_10164.method_9564());
      class_6351 var6 = new class_6351(this.settings.comp_479(), this.settings.comp_476());
      this.fluids = (var3x, var4x, var5x) -> var4x < Math.min(-54, this.settings.comp_479()) ? var5 : var6;
      class_2841 var7 = new class_2841(class_2246.field_10124.method_9564(), class_6563.method_74162(class_2248.field_10651));
      class_2826 var8 = new class_2826(var7, null);
      Arrays.fill(this.noSections, var8);
   }

   private static synchronized class_7874 vanilla() {
      if (vanilla == null) {
         vanilla = class_7887.method_46817();
      }

      return vanilla;
   }

   int surface(int var1, int var2) {
      return this.generator.method_16397(var1, var2, class_2903.field_13195, this.whole, this.random);
   }

   k ground(int var1, int var2) {
      k var3 = new k(var1, var2, -64, false);
      o.j var4 = new o.j(new class_1923(var1, var2));
      this.fill(var3, var4);
      this.carve(var3, var4);

      for (int var5 = 0; var5 < 4; var5++) {
         for (int var6 = 0; var6 < 4; var6++) {
            int var7 = var4.method_39900((var1 << 4) + (var6 << 2), (var2 << 4) + (var5 << 2)) - 5 - -64;
            byte var8 = (byte)Math.clamp((long)var7, 0, 127);

            for (int var9 = 0; var9 < 16; var9++) {
               var3.cover[(var5 << 2) + (var9 >> 2) << 4 | (var6 << 2) + (var9 & 3)] = var8;
            }
         }
      }

      return var3;
   }

   private static class_5309 lowNoise(class_5284 var0, class_5539 var1) {
      return var0.comp_474().method_42368(var1);
   }

   private void fill(k var1, o.j var2) {
      int var3 = var2.pos.method_8326();
      int var4 = var2.pos.method_8328();
      var2.method_38336();

      for (int var5 = 0; var5 < 4; var5++) {
         var2.method_38339(var5);

         for (int var6 = 0; var6 < 4; var6++) {
            for (int var7 = 15; var7 >= 0; var7--) {
               var2.method_38362(var7, var6);

               for (int var8 = 7; var8 >= 0; var8--) {
                  int var9 = var7 * 8 + var8;
                  var2.method_38337(-64 + var9, var8 / 8.0);

                  for (int var10 = 0; var10 < 4; var10++) {
                     int var11 = var5 * 4 + var10;
                     var2.method_38349(var3 + var11, var10 / 4.0);

                     for (int var12 = 0; var12 < 4; var12++) {
                        int var13 = var6 * 4 + var12;
                        var2.method_38355(var4 + var13, var12 / 4.0);
                        class_2680 var14 = var2.block();
                        if (var14 != null) {
                           put(var1, var11, var9, var13, var14);
                        }
                     }
                  }
               }
            }
         }

         var2.method_38348();
      }

      var2.method_40537();
   }

   private static void put(k var0, int var1, int var2, int var3, class_2680 var4) {
      if (var4.method_26215()) {
         k.set(var0.air, var1, var2, var3);
      } else if (var4.method_27852(class_2246.field_10382)) {
         k.set(var0.water, var1, var2, var3);
      } else if (var4.method_27852(class_2246.field_10164)) {
         k.set(var0.lava, var1, var2, var3);
      }
   }

   private void carve(k var1, o.j var2) {
      class_2919 var3 = new class_2919(new class_5820(0L));
      o.z var4 = new o.z(var2.pos, var1);
      class_5873 var5 = new class_5873(this.generator, null, this.whole, var2, this.random, this.settings.comp_478());
      class_6643 var6 = new class_6643(128, -64);
      class_6350 var7 = var2.method_38354();

      for (int var8 = -8; var8 <= 8; var8++) {
         for (int var9 = -8; var9 <= 8; var9++) {
            class_1923 var10 = new class_1923(var2.pos.field_9181 + var8, var2.pos.field_9180 + var9);
            List<class_2922<?>> var11 = this.carvers(var10);

            for (int var12 = 0; var12 < var11.size(); var12++) {
               var3.method_12663(this.seed + var12, var10.field_9181, var10.field_9180);
               class_2922<?> var13 = var11.get(var12);
               if (var13.method_12669(var3)) {
                  var13.method_12668(var5, var4, this.zoomed::method_22393, var3, var7, var10, var6);
               }
            }
         }
      }
   }

   private List<class_2922<?>> carvers(class_1923 var1) {
      long var2 = var1.method_8324();
      List var4;
      synchronized (this.carversAt) {
         var4 = (List)this.carversAt.get(var2);
      }

      if (var4 != null) {
         return var4;
      } else {
         class_1959 var11 = (class_1959)this.biomes
            .method_38109(class_5742.method_33100(var1.method_8326()), 0, class_5742.method_33100(var1.method_8328()), this.random.method_42371())
            .comp_349();
         synchronized (this.carversAt) {
            if (this.carversAt.size() > 60000) {
               this.carversAt.clear();
            }

            var4 = this.carversOf.computeIfAbsent(var11, var0 -> {
               ArrayList var1x = new ArrayList();

               for (class_6880 var3 : var0.method_30970().method_30976()) {
                  var1x.add(anywhere((class_2922<?>)var3.comp_349()));
               }

               return var1x;
            });
            this.carversAt.put(var2, var4);
            return var4;
         }
      }
   }

   private static class_2922<?> anywhere(class_2922<?> var0) {
      if (var0.comp_331() instanceof class_6108 var3) {
         return new class_2922(new o.i(class_6108.field_31491), var3);
      } else {
         return var0.comp_331() instanceof class_5869 var1 ? new class_2922(new o.d(class_5869.field_29041), var1) : var0;
      }
   }

   private static boolean carvable(class_2680 var0) {
      return var0.method_27852(class_2246.field_10340) || var0.method_27852(class_2246.field_10382);
   }

   private static final class d extends class_5870 {
      d(Codec<class_5869> var1) {
         super(var1);
      }

      protected boolean canReplaceBlock(class_5869 var1, class_2680 var2) {
         return o.carvable(var2);
      }
   }

   private static final class i extends class_2925 {
      i(Codec<class_6108> var1) {
         super(var1);
      }

      protected boolean canReplaceBlock(class_6108 var1, class_2680 var2) {
         return o.carvable(var2);
      }
   }

   private final class j extends class_6568 {
      final class_1923 pos;

      j(class_1923 var2) {
         super(
            4,
            o.this.random,
            var2.method_8326(),
            var2.method_8328(),
            o.lowNoise(o.this.settings, o.this.low),
            class_5817.field_61464,
            o.this.settings,
            o.this.fluids,
            class_6748.method_39336()
         );
         this.pos = var2;
      }

      class_2680 block() {
         return this.method_40536();
      }
   }

   private final class z extends class_2839 {
      private final k ground;

      z(class_1923 var2, k var3) {
         super(var2, class_2843.field_12950, o.this.noSections, null, null, o.this.low, null, null);
         this.ground = var3;
      }

      public class_2680 method_8320(class_2338 var1) {
         int var2 = var1.method_10263() & 15;
         int var3 = var1.method_10264() - -64;
         int var4 = var1.method_10260() & 15;
         if (var3 >= 0 && var3 < 128) {
            int var5 = k.index(var2, var3, var4);
            long var6 = 1L << var3;
            if ((this.ground.air[var5] & var6) != 0L) {
               return class_2246.field_10124.method_9564();
            } else {
               return (this.ground.water[var5] & var6) != 0L
                  ? class_2246.field_10382.method_9564()
                  : ((this.ground.lava[var5] & var6) != 0L ? class_2246.field_10164 : class_2246.field_10340).method_9564();
            }
         } else {
            return class_2246.field_10243.method_9564();
         }
      }

      public class_2680 method_12010(class_2338 var1, class_2680 var2, int var3) {
         int var4 = var1.method_10263() & 15;
         int var5 = var1.method_10264() - -64;
         int var6 = var1.method_10260() & 15;
         if (var5 >= 0 && var5 < 128) {
            k.clear(this.ground.air, var4, var5, var6);
            k.clear(this.ground.water, var4, var5, var6);
            k.clear(this.ground.lava, var4, var5, var6);
            o.put(this.ground, var4, var5, var6, var2);
         }

         return null;
      }

      public void method_12039(class_2338 var1) {
      }
   }
}
