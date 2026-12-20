package dev.uwuclient.loader.fabric;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.uwuclient.loader.api.ModuleEntrypoint;
import dev.uwuclient.loader.security.ModuleSpec;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class W0 implements PreLaunchEntrypoint, AutoCloseable {
   private static volatile Map<String, Object> active = Map.of();
   private final Map<String, NativeModuleVault> vaults = new LinkedHashMap<>();
   private final Map<String, AutoCloseable> started = new LinkedHashMap<>();

   public static Object current(String var0) {
      Object var1 = active.get(var0);
      if (var1 == null) {
         throw new SecurityException("Package is not active");
      } else {
         return var1;
      }
   }

   public void onPreLaunch() {
      try {
         LinkedHashMap var1 = new LinkedHashMap();

         for (W0.Info var3 : loadIndex()) {
            HashMap var4 = new HashMap();

            for (String var6 : var3.classes) {
               byte[] var7 = read("/" + var6);
               if (var7 == null) {
                  throw new IllegalStateException("Missing package class: " + var6);
               }

               var4.put(var6, var7);
            }

            ArrayList var13 = new ArrayList<>(var3.packages);
            if (var13.isEmpty()) {
               var13.add(var3.entry.substring(0, var3.entry.lastIndexOf(46) + 1));
            }

            for (int var14 = 0; var14 < var13.size(); var14++) {
               if (!((String)var13.get(var14)).endsWith(".")) {
                  var13.set(var14, (String)var13.get(var14) + ".");
               }
            }

            ModuleSpec var15 = new ModuleSpec(var3.id, var3.build, var3.entry, var13, Instant.now().plusSeconds(31536000L));
            NativeModuleVault var16 = new NativeModuleVault(var15, var4);
            this.vaults.put(var3.id, var16);
            Class var8 = var16.loadClass(var3.entry);
            if (!(var8.getConstructor().newInstance() instanceof ModuleEntrypoint var10)) {
               throw new IllegalStateException("Not a module entrypoint: " + var3.entry);
            }

            AutoCloseable var11 = var10.start(null);
            if (var11 == null) {
               throw new IllegalStateException("Package returned no API: " + var3.id);
            }

            this.started.put(var3.id, var11);
            var1.put(var3.id, var11);
            System.out.println("[uwuclient] package " + var3.id + " active (" + var3.classes.size() + " classes)");
         }

         active = Map.copyOf(var1);
      } catch (Throwable var12) {
         this.close();
         throw new IllegalStateException("Could not start offline uwu client packages", var12);
      }
   }

   private static List<W0.Info> loadIndex() throws Exception {
      ArrayList var0 = new ArrayList();

      try (InputStream var1 = W0.class.getResourceAsStream("/module-index.json")) {
         if (var1 == null) {
            throw new IllegalStateException("Missing /module-index.json");
         }

         for (JsonElement var4 : JsonParser.parseReader(new InputStreamReader(var1, StandardCharsets.UTF_8)).getAsJsonArray()) {
            JsonObject var5 = var4.getAsJsonObject();
            ArrayList var6 = new ArrayList();
            if (var5.has("packages")) {
               for (JsonElement var8 : var5.getAsJsonArray("packages")) {
                  var6.add(var8.getAsString());
               }
            }

            ArrayList var12 = new ArrayList();
            if (var5.has("classes")) {
               for (JsonElement var9 : var5.getAsJsonArray("classes")) {
                  var12.add(var9.getAsString());
               }
            }

            var0.add(
               new W0.Info(var5.get("id").getAsString(), var5.has("build") ? var5.get("build").getAsString() : "", var5.get("entry").getAsString(), var6, var12)
            );
         }
      }

      return var0;
   }

   private static byte[] read(String var0) {
      try {
         byte[] var2;
         try (InputStream var1 = W0.class.getResourceAsStream(var0)) {
            var2 = var1 == null ? null : var1.readAllBytes();
         }

         return var2;
      } catch (Throwable var6) {
         return null;
      }
   }

   @Override
   public void close() {
      active = Map.of();

      for (AutoCloseable var2 : this.started.values()) {
         try {
            var2.close();
         } catch (Throwable var5) {
         }
      }

      for (NativeModuleVault var7 : this.vaults.values()) {
         try {
            var7.close();
         } catch (Throwable var4) {
         }
      }

      this.started.clear();
      this.vaults.clear();
   }

   private static final class Info {
      final String id;
      final String build;
      final String entry;
      final List<String> packages;
      final List<String> classes;

      Info(String var1, String var2, String var3, List<String> var4, List<String> var5) {
         this.id = var1;
         this.build = var2;
         this.entry = var3;
         this.packages = var4;
         this.classes = var5;
      }
   }
}
