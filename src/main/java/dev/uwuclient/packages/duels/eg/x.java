package dev.uwuclient.packages.duels.eg;

import dev.uwuclient.loader.vault.NativeModuleVault;
import java.util.Locale;
import java.util.regex.Pattern;

public final class x {
   private static final Pattern LEGACY = Pattern.compile(NativeModuleVault.literal(x.class, "/wzGo5zSdkPHBYAFpguN9qvze5TRj6WtIj1I8dEXSN3OIvlvC7qEkHS1PleqElE="));
   private static final Pattern HEAD = Pattern.compile(
      NativeModuleVault.literal(x.class, "dg32LIlay7a+PrffkAX85MiNT7Khg3vJsDPIft1mXUgkX8ArGVJO1DTB+IPc9XpUwEOSi8U6hDH0WUXf7Mh7INSIbC6EDA=="), 256
   );

   private x() {
   }

   public static boolean goldenHead(String var0) {
      return var0 != null && var0.length() <= 1024 && HEAD.matcher(LEGACY.matcher(var0).replaceAll("").strip().toLowerCase(Locale.ROOT)).matches();
   }

   public static boolean preferHead(boolean var0, boolean var1, float var2, double var3) {
      return var0 && (!var1 || var2 <= 10.0F || var3 < 4.5);
   }

}
