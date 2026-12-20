package dev.uwuclient.ov;

import com.sun.jna.platform.win32.Advapi32Util;
import com.sun.jna.platform.win32.WinReg;
import dev.uwuclient.qo;
import java.io.IOException;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.FabricLoader;

final class s {
   private static String id;
   private static String device;

   private s() {
   }

   static synchronized String id() {
      if (id == null) {
         id = sha256("uwuclient-pc:" + machine());
      }

      return id;
   }

   static synchronized String device() {
      if (device == null) {
         String var0 = System.getenv("COMPUTERNAME");
         if (blank(var0)) {
            var0 = System.getenv("HOSTNAME");
         }

         if (blank(var0)) {
            try {
               var0 = InetAddress.getLocalHost().getHostName();
            } catch (IOException var3) {
               var0 = null;
            }
         }

         String var1 = System.getProperty("os.name", "");
         String var2 = blank(var0) ? (var1.toLowerCase(Locale.ROOT).contains("mac") ? "Mac" : "PC") : var0.strip();
         device = var2.length() > 48 ? var2.substring(0, 48) : var2;
      }

      return device;
   }

   private static String machine() {
      String var0 = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);

      try {
         if (var0.contains("win")) {
            String var1 = Advapi32Util.registryGetStringValue(WinReg.HKEY_LOCAL_MACHINE, "SOFTWARE\\Microsoft\\Cryptography", "MachineGuid");
            if (!blank(var1)) {
               return "win:" + var1.strip().toLowerCase(Locale.ROOT);
            }
         } else if (var0.contains("mac")) {
            Process var6 = new ProcessBuilder("ioreg", "-rd1", "-c", "IOPlatformExpertDevice").redirectErrorStream(true).start();
            String var2 = new String(var6.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            var6.waitFor(3L, TimeUnit.SECONDS);
            Matcher var3 = Pattern.compile("\"IOPlatformUUID\"\\s*=\\s*\"([^\"]+)\"").matcher(var2);
            if (var3.find()) {
               return "mac:" + var3.group(1).toLowerCase(Locale.ROOT);
            }
         } else {
            for (String var8 : List.of("/etc/machine-id", "/var/lib/dbus/machine-id")) {
               Path var9 = Path.of(var8);
               if (Files.isReadable(var9)) {
                  String var4 = Files.readString(var9).strip();
                  if (!var4.isEmpty()) {
                     return "linux:" + var4;
                  }
               }
            }
         }
      } catch (Throwable var5) {
         qo.LOGGER.warn("Account: no machine id ({}), using this installation's", var5.toString());
      }

      return "install:" + installation();
   }

   private static String installation() {
      Path var0 = FabricLoader.getInstance().getConfigDir().resolve("uwuclient").resolve("account").resolve("install.id");

      try {
         if (Files.isReadable(var0)) {
            String var1 = Files.readString(var0).strip();
            if (var1.length() >= 16) {
               return var1;
            }
         }

         String var3 = UUID.randomUUID().toString();
         Files.createDirectories(var0.getParent());
         Files.writeString(var0, var3);
         return var3;
      } catch (IOException var2) {
         return "unknown";
      }
   }

   static String sha256(String var0) {
      try {
         return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var0.getBytes(StandardCharsets.UTF_8)));
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException(var2);
      }
   }

   private static boolean blank(String var0) {
      return var0 == null || var0.isBlank();
   }
}
