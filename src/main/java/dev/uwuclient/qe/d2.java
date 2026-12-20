package dev.uwuclient.qe;

import java.lang.reflect.Field;
import net.fabricmc.loader.api.FabricLoader;

final class d2 {
   private static final String ID = "entityculling";
   private static final String SWITCH = "dev.tr7zw.entityculling.versionless.EntityCullingVersionlessBase";
   private static boolean looked;
   private static boolean off;
   private static Field enabled;

   private d2() {
   }

   static void set(boolean var0) {
      if (!looked) {
         looked = true;
         if (FabricLoader.getInstance().isModLoaded("entityculling")) {
            try {
               enabled = Class.forName("dev.tr7zw.entityculling.versionless.EntityCullingVersionlessBase").getField("enabled");
            } catch (LinkageError | ReflectiveOperationException var2) {
               d0.warn("Auto Base Finder cannot reach EntityCulling: chests may be missing in its photos", var2);
            }
         }
      }

      if (enabled != null) {
         try {
            if (!var0 && enabled.getBoolean(null)) {
               enabled.setBoolean(null, false);
               off = true;
            } else if (var0 && off) {
               enabled.setBoolean(null, true);
               off = false;
            }
         } catch (IllegalAccessException var3) {
            enabled = null;
         }
      }
   }
}
