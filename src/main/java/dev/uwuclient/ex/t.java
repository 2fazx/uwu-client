package dev.uwuclient.ex;

import dev.uwuclient.eb.y;
import dev.uwuclient.eb.t.n;

public enum t {
   MENU,
   ORBIT,
   HOVER,
   TOGGLE,
   PANEL,
   CASCADE;

   public float speed() {
      n var1 = y.MOTION;

      double var2 = switch (this) {
         case MENU -> var1.menu.get();
         case ORBIT -> var1.orbit.get();
         case HOVER -> var1.hover.get();
         case TOGGLE -> var1.toggles.get();
         case PANEL -> var1.panels.get();
         case CASCADE -> var1.cascade.get();
      };
      float var4 = (float)(var1.global.get() * var2);
      if (var1.reduce.enabled() && this != HOVER) {
         var4 *= 1.35F;
      }

      return var4;
   }

   public float dt(float var1) {
      return var1 * this.speed();
   }

   public static float stagger(float var0) {
      return reduced() ? 0.0F : var0 / CASCADE.speed();
   }

   public static boolean reduced() {
      return y.MOTION.reduce.enabled();
   }
}
