package dev.uwuclient.packages.duels.oa;

import net.minecraft.class_10185;
import net.minecraft.class_310;
import net.minecraft.class_490;
import net.minecraft.class_746;

public final class x {
   private static class_746 clickedPlayer;
   private static int clickedTick;

   private x() {
   }

   public static boolean ready(class_310 var0, class_746 var1) {
      class_10185 var2 = var1.method_71091();
      class_10185 var3 = var1.field_3913.field_54155;
      return var0.field_1761 != null
         && var0.field_1687 != null
         && !var0.method_1493()
         && var0.method_18506() == null
         && (var0.field_1755 == null || var0.field_1755 instanceof class_490 || dev.uwuclient.packages.duels.o_.n.behind(var0))
         && var1.field_7512 == var1.field_7498
         && var1.field_7498.method_34255().method_7960()
         && var1.method_5805()
         && !var1.method_7325()
         && !var1.method_6115()
         && !var1.method_3144()
         && !var1.method_5624()
         && !var1.method_5715()
         && !var1.method_5765()
         && !clickedThisTick(var1)
         && !r.attackedThisTick(var1)
         && !var3.comp_3159()
         && !var3.comp_3160()
         && !var3.comp_3161()
         && !var3.comp_3162()
         && !var3.comp_3163()
         && !var3.comp_3164()
         && !var3.comp_3165()
         && !var2.comp_3159()
         && !var2.comp_3160()
         && !var2.comp_3161()
         && !var2.comp_3162()
         && !var2.comp_3163()
         && !var2.comp_3164()
         && !var2.comp_3165();
   }

   public static void clicked(class_746 var0) {
      clickedPlayer = var0;
      clickedTick = var0.field_6012;
   }

   public static boolean clickedThisTick(class_746 var0) {
      return clickedOnTick(var0, var0.field_6012);
   }

   public static boolean clickedOnTick(class_746 var0, int var1) {
      return clickedPlayer == var0 && clickedTick == var1;
   }

}
