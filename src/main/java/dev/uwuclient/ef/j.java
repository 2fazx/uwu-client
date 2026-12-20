package dev.uwuclient.ef;

import dev.uwuclient.qo;
import java.util.UUID;
import net.minecraft.class_1132;
import net.minecraft.class_11891;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.server.MinecraftServer;

public final class j {
   private static boolean on;
   private static int period = 12;
   private static int ticks;
   private static int fuse;
   private static int blasts;
   private static class_1511 crystal;

   private j() {
   }

   public static void set(String var0) {
      on = !var0.equals("off") && !var0.equals("false");
      if (on) {
         try {
            period = Math.max(4, Integer.parseInt(var0));
         } catch (NumberFormatException var2) {
            period = 12;
         }
      }

      crystal = null;
      blasts = 0;
   }

   public static int blasts() {
      return blasts;
   }

   public static void clientTick(class_310 var0) {
      if (on && qo.DEV && var0.field_1724 != null) {
         class_1132 var1 = var0.method_1576();
         if (var1 != null) {
            UUID var2 = var0.field_1724.method_5667();
            var1.execute(() -> serverTick(var1, var2));
         }
      }
   }

   private static void serverTick(MinecraftServer var0, UUID var1) {
      class_3222 var2 = var0.method_3760().method_14602(var1);
      if (var2 != null && var2.method_5805()) {
         class_3218 var3 = var2.method_51469();
         ticks++;
         if (crystal != null) {
            if (ticks >= fuse) {
               if (crystal.method_5805()) {
                  crystal.method_64397(var3, var3.method_48963().method_48830(), 1.0F);
                  blasts++;
               }

               crystal = null;
            }
         } else if (ticks % period == 0) {
            class_11891 var4 = null;

            for (class_11891 var6 : var3.method_8390(class_11891.class, var2.method_5829().method_1014(6.0), class_1309::method_5805)) {
               if (var4 == null || var6.method_5858(var2) < var4.method_5858(var2)) {
                  var4 = var6;
               }
            }

            if (var4 != null && !(var4.method_33571().method_1025(var2.method_73189()) > 30.0)) {
               class_2338 var18 = var2.method_24515();
               class_2338 var19 = null;
               double var7 = Double.POSITIVE_INFINITY;

               for (int var9 = -1; var9 <= 1; var9++) {
                  for (int var10 = -1; var10 <= 1; var10++) {
                     if (var9 != 0 || var10 != 0) {
                        for (int var11 = var18.method_10264() - 2; var11 <= var18.method_10264() + 1; var11++) {
                           class_2338 var12 = new class_2338(var18.method_10263() + var9, var11, var18.method_10260() + var10);
                           class_2680 var13 = var3.method_8320(var12);
                           boolean var14 = var13.method_27852(class_2246.field_10540) || var13.method_27852(class_2246.field_9987);
                           if ((
                                 var14
                                    || var13.method_45474()
                                       && !var3.method_8320(var12.method_10074()).method_26220(var3, var12.method_10074()).method_1110()
                                       && var3.method_8335(null, new class_238(var12)).isEmpty()
                              )
                              && var3.method_22347(var12.method_10084())
                              && var3.method_22347(var12.method_10086(2))) {
                              class_2338 var15 = var12.method_10084();
                              if (var3.method_8335(
                                    null,
                                    new class_238(
                                       var15.method_10263(),
                                       var15.method_10264(),
                                       var15.method_10260(),
                                       var15.method_10263() + 1,
                                       var15.method_10264() + 2,
                                       var15.method_10260() + 1
                                    )
                                 )
                                 .isEmpty()) {
                                 double var16 = (var11 - var18.method_10264()) * 100.0 + var12.method_19770(var4.method_73189());
                                 if (var16 < var7) {
                                    var7 = var16;
                                    var19 = var12;
                                 }
                                 break;
                              }
                           }
                        }
                     }
                  }
               }

               if (var19 != null) {
                  if (!var3.method_8320(var19).method_27852(class_2246.field_10540) && !var3.method_8320(var19).method_27852(class_2246.field_9987)) {
                     var3.method_8501(var19, class_2246.field_10540.method_9564());
                  }

                  crystal = new class_1511(var3, var19.method_10263() + 0.5, var19.method_10264() + 1.0, var19.method_10260() + 0.5);
                  crystal.method_6839(false);
                  var3.method_8649(crystal);
                  fuse = ticks + 2;
               }
            }
         }
      }
   }
}
