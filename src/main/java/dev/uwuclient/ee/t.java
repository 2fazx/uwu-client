package dev.uwuclient.ee;

import net.fabricmc.loader.api.FabricLoader;

public final class t {
   private t() {
   }

   public static boolean development() {
      try {
         return FabricLoader.getInstance().isDevelopmentEnvironment();
      } catch (NullPointerException | IllegalStateException var1) {
         return false;
      }
   }
}
