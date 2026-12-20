package dev.uwuclient.oz;

import dev.uwuclient.qo;
import dev.uwuclient.oq.g;
import dev.uwuclient.oq.o;
import net.minecraft.class_10055;
import net.minecraft.class_3532;
import net.minecraft.class_591;
import net.minecraft.class_630;

public final class m {
   static final dev.uwuclient.e8.x.b.n STANDARD = new dev.uwuclient.e8.x.b.n(12.0F, 24.0F, 6.0F, 6.0F, -2.0F, 2.0F, false);
   private static final dev.uwuclient.e8.x.d FIGURE = new dev.uwuclient.e8.x.d();
   private static final o BASE = new o();
   private static final o POSE = new o();
   private static final o GAIT = new o();
   private static final class_630[] PARTS = new class_630[7];
   private static Object blended;

   private m() {
   }

   public static void pose(class_591 var0, class_10055 var1) {
      if (blended == var0) {
         blended = null;
      } else {
         blended = null;
         e.z var2 = e.of(var1);
         if (var2 != null) {
            dev.uwuclient.e8.x.d var3 = read(var0, FIGURE);
            o var4 = dev.uwuclient.e8.x.b.read(var3, BASE);
            float var5 = stride(var2, var1);
            o var6 = apply(POSE.set(var4), var2, var5);
            dev.uwuclient.e8.x.b.write(var3, var6, STANDARD, var2.weight);
            if (!var3.finite()) {
               if (qo.DEV) {
                  qo.LOGGER.warn("Emotes: a pose broke, the game's is kept");
               }
            } else {
               write(var0, var3);
            }
         }
      }
   }

   public static boolean blend(class_591 var0, class_10055 var1, o var2) {
      e.z var3 = e.of(var1);
      if (var3 == null) {
         return false;
      } else {
         blended = var0;
         apply(var2, var3, stride(var3, var1));
         return true;
      }
   }

   private static float stride(e.z var0, class_10055 var1) {
      float var2 = var0.emote.walkable ? class_3532.method_15363(var1.field_53451 / 0.26F, 0.0F, 1.0F) : 0.0F;
      return var2 * var2 * (3.0F - 2.0F * var2);
   }

   private static o apply(o var0, e.z var1, float var2) {
      if (var2 <= 0.0F) {
         return var0.lerp(var1.pose, var1.weight);
      } else {
         GAIT.set(var0);
         var0.lerp(var1.pose, var1.weight);
         var0.rightLegX = class_3532.method_16439(var2, var0.rightLegX, GAIT.rightLegX);
         var0.rightLegY = class_3532.method_16439(var2, var0.rightLegY, GAIT.rightLegY);
         var0.rightLegZ = class_3532.method_16439(var2, var0.rightLegZ, GAIT.rightLegZ);
         var0.leftLegX = class_3532.method_16439(var2, var0.leftLegX, GAIT.leftLegX);
         var0.leftLegY = class_3532.method_16439(var2, var0.leftLegY, GAIT.leftLegY);
         var0.leftLegZ = class_3532.method_16439(var2, var0.leftLegZ, GAIT.leftLegZ);
         var0.rightKnee = class_3532.method_16439(var2, var0.rightKnee, GAIT.rightKnee);
         var0.leftKnee = class_3532.method_16439(var2, var0.leftKnee, GAIT.leftKnee);
         var0.bob = class_3532.method_16439(var2, var0.bob, GAIT.bob);
         var0.shiftX = class_3532.method_16439(var2, var0.shiftX, GAIT.shiftX);
         var0.shiftZ = class_3532.method_16439(var2, var0.shiftZ, GAIT.shiftZ);
         var0.turn = class_3532.method_16439(var2, var0.turn, GAIT.turn);
         var0.pitch = class_3532.method_16439(var2, var0.pitch, GAIT.pitch);
         var0.roll = class_3532.method_16439(var2, var0.roll, GAIT.roll);
         var0.hips = class_3532.method_16439(var2 * 0.75F, var0.hips, GAIT.hips);
         return var0;
      }
   }

   private static class_630[] parts(class_591 var0) {
      PARTS[0] = var0.field_3398;
      PARTS[1] = var0.field_3391;
      PARTS[2] = var0.field_3401;
      PARTS[3] = var0.field_27433;
      PARTS[4] = var0.field_3392;
      PARTS[5] = var0.field_3397;
      PARTS[6] = var0.method_63512();
      return PARTS;
   }

   private static dev.uwuclient.e8.x.d read(class_591 var0, dev.uwuclient.e8.x.d var1) {
      class_630[] var2 = parts(var0);

      for (int var3 = 0; var3 < 7; var3++) {
         class_630 var4 = var2[var3];
         var1.x[var3] = var4.field_3657;
         var1.y[var3] = var4.field_3656;
         var1.z[var3] = var4.field_3655;
         var1.xRot[var3] = var4.field_3654;
         var1.yRot[var3] = var4.field_3675;
         var1.zRot[var3] = var4.field_3674;
         var1.xScale[var3] = var4.field_37938;
         var1.yScale[var3] = var4.field_37939;
         var1.zScale[var3] = var4.field_37940;
         var1.bend[var3] = ((g)(Object)(Object)var4).uwuclient$bend();
      }

      return var1;
   }

   private static void write(class_591 var0, dev.uwuclient.e8.x.d var1) {
      class_630[] var2 = parts(var0);

      for (int var3 = 0; var3 < 7; var3++) {
         class_630 var4 = var2[var3];
         var4.field_3657 = var1.x[var3];
         var4.field_3656 = var1.y[var3];
         var4.field_3655 = var1.z[var3];
         var4.field_3654 = var1.xRot[var3];
         var4.field_3675 = var1.yRot[var3];
         var4.field_3674 = var1.zRot[var3];
      }

      ((g)(Object)(Object)var0.field_3401).uwuclient$bend(var1.bend[2], -1.0F);
      ((g)(Object)(Object)var0.field_27433).uwuclient$bend(var1.bend[3], -1.0F);
      ((g)(Object)(Object)var0.field_3392).uwuclient$bend(var1.bend[4], 1.0F);
      ((g)(Object)(Object)var0.field_3397).uwuclient$bend(var1.bend[5], 1.0F);
   }
}
