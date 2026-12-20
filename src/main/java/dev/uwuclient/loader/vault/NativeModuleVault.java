package dev.uwuclient.loader.vault;

import dev.uwuclient.loader.api.ModuleContext;
import dev.uwuclient.loader.api.ModuleEntrypoint;
import dev.uwuclient.loader.security.ModuleSpec;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.security.SecureClassLoader;
import java.util.Map;
import net.uwuclient.offline.LiteralTables;

public final class NativeModuleVault extends SecureClassLoader implements AutoCloseable {
   private final ModuleSpec spec;
   private final Map<String, byte[]> entries;
   private int defined;

   public NativeModuleVault(ModuleSpec var1, Map<String, byte[]> var2) {
      super(NativeModuleVault.class.getClassLoader());
      this.spec = var1;
      this.entries = var2;
   }

   public static void require(Class<?> var0, String var1) {
   }

   public static String literal(Class<?> var0, String var1) {
      return LiteralTables.get(var0 == null ? "" : var0.getName(), var1);
   }

   public static AutoCloseable start(Object var0, ModuleContext var1, String var2) throws Exception {
      for (Method var6 : var0.getClass().getDeclaredMethods()) {
         if (var6.getName().startsWith("$px$") && var6.getParameterCount() == 1 && var6.getParameterTypes()[0] == ModuleContext.class) {
            var6.setAccessible(true);
            Object var7 = var6.invoke(var0, var1);
            if (var7 instanceof AutoCloseable var8) {
               return var8;
            }

            throw new IllegalStateException("Module start returned " + var7);
         }
      }

      if (var0 instanceof ModuleEntrypoint var9) {
         return var9.start(var1);
      } else {
         throw new IllegalStateException("No module start method");
      }
   }

   public ModuleSpec spec() {
      return this.spec;
   }

   public void claim() {
   }

   public void discardPrepared() {
   }

   public synchronized void check() {
   }

   public synchronized int definedCount() {
      return this.defined;
   }

   @Override
   protected Class<?> loadClass(String var1, boolean var2) throws ClassNotFoundException {
      if (this.spec != null && this.spec.owns(var1)) {
         synchronized (this.getClassLoadingLock(var1)) {
            Class var4 = this.findLoadedClass(var1);
            if (var4 == null) {
               var4 = this.findClass(var1);
            }

            if (var2) {
               this.resolveClass(var4);
            }

            return var4;
         }
      } else {
         return super.loadClass(var1, var2);
      }
   }

   @Override
   protected Class<?> findClass(String var1) throws ClassNotFoundException {
      String var2 = var1.replace('.', '/') + ".class";
      byte[] var3 = this.entries.get(var2);
      if (var3 == null) {
         throw new ClassNotFoundException(var1);
      } else {
         Class var4 = this.defineClass(var1, var3, 0, var3.length);
         this.defined++;
         return var4;
      }
   }

   public InputStream resource(String var1) throws IOException {
      byte[] var2 = this.entries.get(var1);
      if (var2 == null && var1.startsWith("assets/")) {
         var2 = this.entries.get(var1.substring("assets/".length()));
      }

      if (var2 == null && !var1.startsWith("assets/")) {
         var2 = this.entries.get("assets/" + var1);
      }

      return var2 == null ? null : new ByteArrayInputStream(var2);
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      try {
         InputStream var2 = this.resource(var1);
         if (var2 != null) {
            return var2;
         }
      } catch (IOException var3) {
      }

      return super.getResourceAsStream(var1);
   }

   @Override
   public void close() {
   }
}
