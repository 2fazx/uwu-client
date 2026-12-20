package dev.uwuclient.eq;

import dev.uwuclient.qo;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class a {
   private a() {
   }

   public static void tick() {
      v.cleanup();
      dev.uwuclient.eb.y.CLICK_PEARL.tick();
      dev.uwuclient.eb.y.AUTO_GAPPLE.tick();
      dev.uwuclient.eb.y.AUTO_POTION.tick();
      dev.uwuclient.eb.y.TARGET_STRAFE.tick();
      dev.uwuclient.eb.y.FAKE_LAG.tick();
   }

   public static void frame() {
      dev.uwuclient.eb.y.TARGET_STRAFE.frame();
      dev.uwuclient.eb.y.AUTO_POTION.frame();
      dev.uwuclient.eb.y.ELYTRA_RECAST.frame();
   }

   public static boolean sustain(class_746 var0) {
      return v.sustain(var0);
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         if (var0.equals("pearl")) {
            dev.uwuclient.eb.y.CLICK_PEARL.request();
         } else {
            qo.LOGGER
               .info(
                  "[PVP-MODULES] Strafe {} Pearl {} Potion {} Gapple {} Lag {} pos={} slot={} pitch={}",
                  new Object[]{
                     dev.uwuclient.eb.y.TARGET_STRAFE.diagnostics(),
                     dev.uwuclient.eb.y.CLICK_PEARL.diagnostics(),
                     dev.uwuclient.eb.y.AUTO_POTION.diagnostics(),
                     dev.uwuclient.eb.y.AUTO_GAPPLE.diagnostics(),
                     dev.uwuclient.eb.y.FAKE_LAG.diagnostics(),
                     class_310.method_1551().field_1724 == null ? null : class_310.method_1551().field_1724.method_73189(),
                     class_310.method_1551().field_1724 == null ? -1 : class_310.method_1551().field_1724.method_31548().method_67532(),
                     class_310.method_1551().field_1724 == null ? 0.0F : class_310.method_1551().field_1724.method_36455()
                  }
               );
         }
      }
   }
}
