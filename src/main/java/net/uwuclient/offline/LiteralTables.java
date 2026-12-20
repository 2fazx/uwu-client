package net.uwuclient.offline;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public final class LiteralTables {
   private static final Map<String, String> TABLES = new HashMap<>();

   private LiteralTables() {
   }

   private static void load(String var0) {
      InputStream var1 = LiteralTables.class.getResourceAsStream(var0);
      if (var1 != null) {
         String var3;
         try (BufferedReader var2 = new BufferedReader(new InputStreamReader(var1, StandardCharsets.UTF_8))) {
            while ((var3 = var2.readLine()) != null) {
               int var4 = var3.indexOf(9);
               int var5 = var3.indexOf(9, var4 + 1);
               if (var4 >= 0 && var5 >= 0) {
                  String var6 = var3.substring(0, var4) + "|" + var3.substring(var4 + 1, var5);
                  String var7 = var3.substring(var5 + 1).trim();
                  if (var7.isEmpty()) {
                     TABLES.put(var6, "");
                  } else {
                     try {
                        String[] var8 = var7.split(",");
                        char[] var9 = new char[var8.length];

                        for (int var10 = 0; var10 < var8.length; var10++) {
                           var9[var10] = (char)Integer.parseInt(var8[var10].trim());
                        }

                        TABLES.put(var6, new String(var9));
                     } catch (NumberFormatException var12) {
                     }
                  }
               }
            }
         } catch (Throwable var14) {
            var14.printStackTrace();
         }
      }
   }

   public static String get(String var0, String var1) {
      String var2 = TABLES.get(var0 + "|" + var1);
      return var2 == null ? "" : var2;
   }

   static {
      load("/literal-tables-generic.tsv");
      load("/literal-tables-captured.tsv");
   }
}
