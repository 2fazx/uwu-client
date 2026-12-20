package dev.uwuclient.packages.client.qs;

import net.minecraft.class_310;

public final class l {
   static final float READING_FOV = 74.0F;
   private static final float DWELL = 0.2F;
   private static final float LINGER = 0.35F;
   private static final float CHASE_FOV = 84.0F;
   private static final dev.uwuclient.ex.z focus = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z chase = dev.uwuclient.ex.z.smooth(0.0F);
   private static float aimed;
   private static float away;
   private static long last;
   private static double magnification = 1.0;

   private l() {
   }

   public static void frame() {
      long var0 = System.nanoTime();
      float var2 = last == 0L ? 0.0F : Math.min(0.1F, (float)(var0 - last) / 1.0E9F);
      last = var0;
      xk.frame(var2);
      chase.target(xk.mounted() && !class_310.method_1551().field_1690.method_31044().method_31034() ? 1.0F : 0.0F).update(var2);
      boolean var3 = dev.uwuclient.eb.y.MOUNTS.enabled() && dev.uwuclient.eb.y.MOUNTS.screenFocus.enabled() && n.cockpitActive();
      if (!var3) {
         away = 0.0F;
         aimed = 0.0F;
         focus.snap(0.0F);
         magnification = 1.0;
      } else {
         if (v.aimedAtScreen()) {
            aimed += var2;
            away = 0.0F;
         } else if ((away += var2) > 0.35F) {
            aimed = 0.0F;
         }

         focus.target(aimed >= 0.2F ? 1.0F : 0.0F).update(var2);
      }
   }

   public static float fov(float var0) {
      float var1 = Math.clamp(chase.value(), 0.0F, 1.0F);
      if (var1 > 0.001F && var0 > 84.0F) {
         double var2 = Math.tan(Math.toRadians(var0) / 2.0);
         double var4 = Math.tan(Math.toRadians(84.0) / 2.0);
         var0 = (float)Math.toDegrees(2.0 * Math.atan(var2 + (var4 - var2) * var1));
      }

      float var9 = Math.clamp(focus.value(), 0.0F, 1.0F);
      if (!(var9 <= 0.001F) && !(var0 <= 74.0F)) {
         double var3 = Math.tan(Math.toRadians(var0) / 2.0);
         double var5 = Math.tan(Math.toRadians(74.0) / 2.0);
         double var7 = var3 + (var5 - var3) * var9;
         magnification = var3 / var7;
         return (float)Math.toDegrees(2.0 * Math.atan(var7));
      } else {
         magnification = 1.0;
         return var0;
      }
   }

   public static double mouseScale() {
      return magnification <= 1.0 ? 1.0 : 1.0 / Math.sqrt(magnification);
   }

   public static float focus() {
      return focus.value();
   }

}
