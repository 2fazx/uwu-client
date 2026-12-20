package dev.uwuclient.ov;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

final class e {
   private static final String KEY = "MCowBQYDK2VwAyEAJZVbz+Qsa9VLhFJZckhHdDvPRoN/4wcYUSuXpo6Jbi0=";
   private static final long SLACK = 86400000L;
   private static PublicKey key;
   final String text;
   final String hw;
   final String plan;
   final long at;
   final long until;

   private e(String var1, String var2, String var3, long var4, long var6) {
      this.text = var1;
      this.hw = var2;
      this.plan = var3;
      this.at = var4;
      this.until = var6;
   }

   static e parse(String var0) {
      if (var0 == null) {
         return null;
      } else {
         int var1 = var0.indexOf(46);
         if (var1 > 0 && var1 < var0.length() - 1) {
            try {
               String var2 = var0.substring(0, var1);
               Signature var3 = Signature.getInstance("Ed25519");
               var3.initVerify(key());
               var3.update(var2.getBytes(StandardCharsets.US_ASCII));
               if (!var3.verify(Base64.getUrlDecoder().decode(var0.substring(var1 + 1)))) {
                  return null;
               } else {
                  JsonObject var4 = JsonParser.parseString(new String(Base64.getUrlDecoder().decode(var2), StandardCharsets.UTF_8)).getAsJsonObject();
                  return var4.get("v").getAsInt() != 1
                     ? null
                     : new e(var0, var4.get("hw").getAsString(), var4.get("plan").getAsString(), var4.get("at").getAsLong(), var4.get("until").getAsLong());
               }
            } catch (RuntimeException | GeneralSecurityException var5) {
               return null;
            }
         } else {
            return null;
         }
      }
   }

   boolean holds(long var1) {
      return this.hw.equals(s.sha256(s.id())) && var1 < this.until && var1 > this.at - 86400000L;
   }

   private static PublicKey key() throws GeneralSecurityException {
      if (key == null) {
         String var0 = x.dev() ? System.getProperty("uwuclient.leaseKey") : null;
         byte[] var1 = Base64.getDecoder()
            .decode(var0 != null && !var0.isBlank() ? var0.strip() : "MCowBQYDK2VwAyEAJZVbz+Qsa9VLhFJZckhHdDvPRoN/4wcYUSuXpo6Jbi0=");
         key = KeyFactory.getInstance("Ed25519").generatePublic(new X509EncodedKeySpec(var1));
      }

      return key;
   }
}
