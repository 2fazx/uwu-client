package dev.uwuclient.packages.client.ec;

import dev.uwuclient.loader.vault.NativeModuleVault;
import java.util.regex.Pattern;

public final class t {
   private static final Pattern MINECRAFT = Pattern.compile(
      NativeModuleVault.literal(t.class, "CaZ0ySjvQwqXyELCjQIrM4iMw3sS6wvj+NnHBFKvDSzVbcurzg30syRu0lEPV7CV17qR")
   );
   private static final Pattern USERNAME = Pattern.compile(
      NativeModuleVault.literal(t.class, "ohfR8TE6VhVK8JYPDN/NtNmF1EQofhruWl+ulJW3ay6XEF1wkj4nNPUCLFtlbA==")
   );

   private t() {
   }

   public static String clean(String var0, boolean var1) {
      String var2 = var0.strip();
      if (var1 && var2.startsWith("@")) {
         var2 = var2.substring(1).strip();
      }

      return var2;
   }

   public static boolean minecraft(String var0) {
      return var0.length() <= 16 && MINECRAFT.matcher(var0).matches();
   }

   public static boolean username(String var0) {
      return USERNAME.matcher(var0).matches();
   }

   public static String minecraftProblem(String var0) {
      if (var0.isEmpty()) {
         return "Type a Minecraft name first";
      } else if (var0.length() > 16) {
         return "Minecraft names are at most 16 characters";
      } else {
         return minecraft(var0) ? null : "Minecraft names are letters, digits and _ only";
      }
   }

   public static String usernameProblem(String var0) {
      if (var0.isEmpty()) {
         return "Type a username first";
      } else if (var0.length() >= 3 && var0.length() <= 16) {
         return username(var0) ? null : "Usernames are letters, digits and _ only";
      } else {
         return "Usernames are 3 to 16 characters";
      }
   }

}
