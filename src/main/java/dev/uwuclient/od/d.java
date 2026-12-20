package dev.uwuclient.od;

import dev.uwuclient.qo;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.fabricmc.loader.api.FabricLoader;

final class d {
   private static final Object IRIS;
   private static final MethodHandle SHADOW_PASS;

   private d() {
   }

   static boolean drawing() {
      if (IRIS != null && SHADOW_PASS != null) {
         try {
            return (boolean)SHADOW_PASS.invoke((Object)IRIS);
         } catch (Throwable var1) {
            return false;
         }
      } else {
         return false;
      }
   }

   static {
      Object var0 = null;
      MethodHandle var1 = null;
      if (FabricLoader.getInstance().isModLoaded("iris")) {
         try {
            Class var2 = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            var0 = var2.getMethod("getInstance").invoke(null);
            var1 = MethodHandles.publicLookup().findVirtual(var2, "isRenderingShadowPass", MethodType.methodType(boolean.class));
         } catch (LinkageError | ReflectiveOperationException var3) {
            qo.LOGGER.warn("uwu client X-Ray could not ask Iris whether it draws its shadows", var3);
            var0 = null;
            var1 = null;
         }
      }

      IRIS = var0;
      SHADOW_PASS = var1;
   }
}
