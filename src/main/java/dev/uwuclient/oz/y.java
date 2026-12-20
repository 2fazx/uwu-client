package dev.uwuclient.oz;

import java.util.UUID;
import net.minecraft.class_10055;
import net.minecraft.class_1068;
import net.minecraft.class_11659;
import net.minecraft.class_12249;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_5602;
import net.minecraft.class_591;
import net.minecraft.class_7920;
import net.minecraft.class_8685;

final class y {
   static final float SPACING = 0.98F;
   private static final class_8685 FIRST = class_1068.method_4648(new UUID(0L, 3L));
   private static final class_8685 SECOND = class_1068.method_4648(new UUID(0L, 7L));
   private class_591 wide;
   private class_591 slim;

   void submit(class_4587 var1, class_11659 var2, int var3, class_10055 var4, e.z var5) {
      h var6 = var5.emote;
      if (var6 != null && var6.duet && !var4.field_53333) {
         e.z var7 = new e.z();
         if (var6.partnerPose(var5.time, var7.pose)) {
            var7.emote = var6;
            var7.weight = var5.weight;
            var7.pose.turn = (float)Math.IEEEremainder(var7.pose.turn, Math.PI * 2);
            class_8685 var8 = skin(var6, var4.field_53520);
            boolean var9 = var8.comp_1629() == class_7920.field_41122;
            class_591 var10 = var9 ? this.slim : this.wide;
            if (var10 == null) {
               var10 = new class_591(class_310.method_1551().method_31974().method_32072(var9 ? class_5602.field_27581 : class_5602.field_27577), var9);
               if (var9) {
                  this.slim = var10;
               } else {
                  this.wide = var10;
               }
            }

            class_10055 var11 = new class_10055();
            var11.field_53520 = var8;
            var11.setData(e.KEY, var7);
            var1.method_22903();
            var1.method_46416(var6.partnerOffset, 0.0F, 0.0F);
            var2.method_73489(var10, var11, var1, class_12249.method_75994(var8.comp_1626().comp_3627()), var3, class_4608.field_21444, 0, null);
            var1.method_22909();
         }
      }
   }

   private static class_8685 skin(h var0, class_8685 var1) {
      if (var0.partnerSkin != null && !var0.partnerSkin.comp_1626().comp_3627().equals(var1.comp_1626().comp_3627())) {
         return var0.partnerSkin;
      } else {
         return FIRST.comp_1626().comp_3627().equals(var1.comp_1626().comp_3627()) ? SECOND : FIRST;
      }
   }
}
