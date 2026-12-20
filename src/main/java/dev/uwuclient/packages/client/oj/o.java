package dev.uwuclient.packages.client.oj;

import dev.uwuclient.qo;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import net.fabricmc.loader.api.FabricLoader;

public final class o {
   private static final Object IRIS;
   private static final MethodHandle IN_USE;

   private o() {
   }

   public static boolean inUse() {
      if (IRIS != null && IN_USE != null) {
         try {
            return (boolean)IN_USE.invoke((Object)IRIS);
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
      if (FabricLoader.getInstance().isModLoaded(NativeModuleVault.literal(o.class, "gFzYEgYQNXL+7T2Kiqd5THEg/A3j7UtziwXwtzDhcY8="))) {
         try {
            Class var2 = Class.forName(
               NativeModuleVault.literal(o.class, "Ib6MiXNuAPHOEn2kmluUNCoipshrtL84IhyHMcRbMC3CRWjBDr9L1V7Gdz1tVf8yL/geLysO7PCgY5tf4ndz")
            );
            var0 = var2.getMethod(NativeModuleVault.literal(o.class, "f2YnGPJCErDh9RMc5cP4tlT8WC/xGsl0cltibR++u07/J9sYMTTd")).invoke(null);
            var1 = MethodHandles.publicLookup()
               .findVirtual(
                  var2,
                  NativeModuleVault.literal(o.class, "I/b8S+dJYnV+X1fJzQbnHqVZOzH2WJ9wedx4bg/Jo1OprV7Mf2F/0YlcppTb"),
                  MethodType.methodType(boolean.class)
               );
         } catch (LinkageError | ReflectiveOperationException var3) {
            qo.LOGGER
               .warn(
                  NativeModuleVault.literal(
                     o.class, "WHy6ixM6rd03xp0JP74lVVq7RK8Af8RArb04t5cM59sYKrVNi8ARiWAx4onKeFd/QQk4BoV8zqpBvu48wHLgqyMtmo+zs01hQxCEZY3Yzpd4ZhrSqQ=="
                  ),
                  var3
               );
            var0 = null;
            var1 = null;
         }
      }

      IRIS = var0;
      IN_USE = var1;
   }
}
