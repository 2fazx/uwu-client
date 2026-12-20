package dev.uwuclient.loader.security;

import java.time.Instant;
import java.util.List;

public record ModuleSpec(String id, String build, String entrypoint, List<String> packages, Instant expiresAt) {
   public static final int API_VERSION = 1;

   public boolean owns(String var1) {
      if (var1 == null) {
         return false;
      } else {
         for (String var3 : this.packages) {
            if (var3 != null && var1.startsWith(var3)) {
               return true;
            }
         }

         return false;
      }
   }
}
