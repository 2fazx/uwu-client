package dev.uwuclient.packages.duels.ej;

import dev.uwuclient.eb.y;
import dev.uwuclient.ej.k;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_10185;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_241;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class g {
   private static int wait = -1;
   private static int left;
   private static class_746 owner;

   private g() {
   }

   public static boolean active() {
      return y.W_TAP.enabled() && wait >= 0;
   }

   public static void onAttack(class_1657 var0, class_1297 var1) {
      k var2 = y.W_TAP;
      if (var2.enabled() && wait < 0 && !t.driving() && var0 instanceof class_746 var3 && sprintHit(var3, var1, var2.players.get())) {
         wait = ticks(var2.delay.get());
         owner = var3;
         left = Math.max(1, ticks(var2.length.get()));
      }
   }

   private static boolean sprintHit(class_746 var0, class_1297 var1, boolean var2) {
      return var0.method_5624()
         && var0.method_7261(0.5F) > 0.9F
         && var1 instanceof class_1309
         && var1.method_5732()
         && (!var2 || var1 instanceof class_1657)
         && var0.field_3913.field_54155.comp_3159()
         && !var0.method_7325()
         && !var0.method_5765()
         && !var0.method_5799()
         && !var0.method_6128()
         && !var0.method_31549().field_7479
         && !B0.m41();
   }

   private static int ticks(double var0) {
      return (int)Math.round(var0 / 50.0);
   }

   public static class_10185 shape(class_10185 var0) {
      class_310 var1 = class_310.method_1551();
      if (!y.W_TAP.enabled()
         || owner != var1.field_1724
         || var1.field_1755 != null
         || var1.method_18506() != null
         || owner != null && (!owner.method_5805() || owner.method_5765())) {
         cancel();
      }

      if (wait < 0) {
         return var0;
      } else if (wait > 0) {
         wait--;
         return var0;
      } else if (left > 0) {
         left--;
         return var0.comp_3159()
            ? new class_10185(false, var0.comp_3160(), var0.comp_3161(), var0.comp_3162(), var0.comp_3163(), var0.comp_3164(), var0.comp_3165())
            : var0;
      } else {
         wait = -1;
         return var0.comp_3159() && !var0.comp_3165()
            ? new class_10185(true, var0.comp_3160(), var0.comp_3161(), var0.comp_3162(), var0.comp_3163(), var0.comp_3164(), true)
            : var0;
      }
   }

   public static class_241 moveVector(class_10185 var0) {
      return new class_241(impulse(var0.comp_3161(), var0.comp_3162()), impulse(var0.comp_3159(), var0.comp_3160())).method_35581();
   }

   private static float impulse(boolean var0, boolean var1) {
      return var0 == var1 ? 0.0F : (var0 ? 1.0F : -1.0F);
   }

   public static void cancel() {
      wait = -1;
      left = 0;
      owner = null;
   }

}
