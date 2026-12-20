package dev.uwuclient.ow;

import java.text.Normalizer;
import java.text.Normalizer.Form;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_5251;

public final class a {
   public static final String STAR_AND_RANK = "Star + rank";
   public static final String STAR = "Star";
   public static final String RANK = "Rank";
   public static final String NAMES = "Names only";
   public static final String SYMBOLS = "★☆✦✧✪✩✫✬✭✮✯⭐✰❂⚝✴✵✶✷✸✹⍟";
   public static final List<String> WORDS = List.of(
      "coowner",
      "owner",
      "manager",
      "administrator",
      "admin",
      "developer",
      "dev",
      "srmod",
      "seniormod",
      "moderator",
      "mod",
      "srhelper",
      "seniorhelper",
      "helper",
      "trialmod",
      "trial",
      "builder",
      "support",
      "staff"
   );
   public static final String WORDS_TEXT = String.join(", ", WORDS);
   private static final Map<String, String> LABELS = Map.ofEntries(
      Map.entry("coowner", "Co-Owner"),
      Map.entry("owner", "Owner"),
      Map.entry("manager", "Manager"),
      Map.entry("administrator", "Admin"),
      Map.entry("admin", "Admin"),
      Map.entry("developer", "Dev"),
      Map.entry("dev", "Dev"),
      Map.entry("srmod", "Sr. Mod"),
      Map.entry("seniormod", "Sr. Mod"),
      Map.entry("moderator", "Mod"),
      Map.entry("mod", "Mod"),
      Map.entry("srhelper", "Sr. Helper"),
      Map.entry("seniorhelper", "Sr. Helper"),
      Map.entry("helper", "Helper"),
      Map.entry("trialmod", "Trial Mod"),
      Map.entry("trial", "Trial"),
      Map.entry("builder", "Builder"),
      Map.entry("support", "Support"),
      Map.entry("staff", "Staff")
   );
   private static final Map<String, String> QUALIFIERS = Map.ofEntries(
      Map.entry("head", "Head"),
      Map.entry("sr", "Sr."),
      Map.entry("senior", "Sr."),
      Map.entry("jr", "Jr."),
      Map.entry("junior", "Jr."),
      Map.entry("chat", "Chat"),
      Map.entry("co", "Co-"),
      Map.entry("lead", "Lead"),
      Map.entry("trial", "Trial"),
      Map.entry("assistant", "Assistant"),
      Map.entry("global", "Global"),
      Map.entry("network", "Network"),
      Map.entry("community", "Community"),
      Map.entry("super", "Super")
   );
   private static final List<String> MEDIA_WORDS = List.of("media", "youtuber", "youtube", "streamer", "creator");
   private static final String SMALL_CAPS = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡʏᴢ";
   private static final String SMALL_CAPS_PLAIN = "abcdefghijklmnopqrstuvwyz";

   private a() {
   }

   public static a.l classify(String var0, class_2561 var1, class_2561 var2, class_2561 var3, String var4, a.q var5) {
      if (var0 != null && !var0.isEmpty()) {
         String var6 = var5.names().get(var0.toLowerCase(Locale.ROOT));
         a.h var7 = null;
         if (var5.stars()) {
            for (class_2561 var11 : new class_2561[]{var1, var2, var3}) {
               a.h var12 = mark(var11, var5);
               if (var12 != null && (var7 == null || var7.icon() && !var12.icon())) {
                  var7 = var12;
               }
            }
         }

         a.g var14 = null;
         if (var5.ranks()) {
            String var15 = plain(var1) + " " + plain(var2) + " " + plain(var3) + " " + (var4 == null ? "" : var4);
            var14 = rank(withoutName(var15, var0), var5.words());
         }

         String var17 = var5.mode();

         boolean var16 = switch (var17) {
            case "Star" -> var7 != null;
            case "Rank" -> var14 != null;
            case "Names only" -> false;
            default -> var7 != null || var14 != null;
         };
         if (var6 == null && !var16) {
            return null;
         } else {
            List var18 = var5.words();
            String var20;
            int var21;
            if (var14 != null) {
               var20 = label((String)var18.get(var14.index()), var14.qualifier());
               var21 = var18.size() - var14.index();
            } else if (var6 != null && !var6.isEmpty()) {
               a.g var13 = rank(var6, var18);
               var20 = pretty(var6, var18);
               var21 = var13 != null ? var18.size() - var13.index() : 1;
            } else {
               var20 = "";
               var21 = var7 != null ? 1 : 0;
            }

            boolean var22 = var7 != null && var7.icon() && var14 == null && var6 == null;
            return new a.l(var20, var7 != null ? var7.color() : 0, var21, var22);
         }
      } else {
         return null;
      }
   }

   public static boolean media(String var0, class_2561 var1, class_2561 var2, String var3) {
      if (var0 != null && !var0.isEmpty()) {
         String var4 = plain(var1);
         int var5 = var4.toLowerCase(Locale.ROOT).indexOf(var0.toLowerCase(Locale.ROOT));
         String var6 = (var5 >= 0 ? var4.substring(0, var5) : var4) + " " + plain(var2);
         return var6.indexOf(128249) >= 0 || rank(withoutName(var6 + " " + (var3 == null ? "" : var3), var0), MEDIA_WORDS) != null;
      } else {
         return false;
      }
   }

   private static a.h mark(class_2561 var0, a.q var1) {
      if (var0 == null) {
         return null;
      } else {
         a.h[] var2 = new a.h[]{null};
         a.h var3 = (a.h)var0.method_27658((var2x, var3x) -> {
            class_5251 var4 = var2x.method_10973();
            int var5 = var4 != null ? 0xFF000000 | var4.method_27716() : 0;
            int var6 = 0;

            while (var6 < var3x.length()) {
               int var7 = var3x.codePointAt(var6);
               var6 += Character.charCount(var7);
               if (var7 == 167 && var6 < var3x.length()) {
                  class_124 var8 = class_124.method_544(var3x.charAt(var6));
                  if (var8 != null && var8.method_532() != null) {
                     var5 = 0xFF000000 | var8.method_532();
                  } else if (var8 == class_124.field_1070) {
                     var5 = var4 != null ? 0xFF000000 | var4.method_27716() : 0;
                  }

                  var6++;
               } else {
                  if (var1.symbols().indexOf(var7) >= 0) {
                     return Optional.of(new a.h(var5, false));
                  }

                  if (var1.serverIcons() && icon(var7) && var2[0] == null) {
                     var2[0] = new a.h(var5, true);
                  }
               }
            }

            return Optional.empty();
         }, class_2583.field_24360).orElse(null);
         return var3 != null ? var3 : var2[0];
      }
   }

   static boolean icon(int var0) {
      return var0 >= 57344 && var0 <= 63743 || var0 >= 983040 && var0 <= 1048573 || var0 >= 1048576 && var0 <= 1114109;
   }

   static a.g rank(String var0, List<String> var1) {
      List var2 = words(var0);
      a.g var3 = null;

      for (int var4 = 0; var4 < var2.size(); var4++) {
         var3 = better(var3, (String)var2.get(var4), var1);
         if (var4 + 1 < var2.size()) {
            var3 = better(var3, (String)var2.get(var4) + (String)var2.get(var4 + 1), var1);
         }
      }

      return var3;
   }

   private static a.g better(a.g var0, String var1, List<String> var2) {
      if (var1.length() > 3 && var1.endsWith("s")) {
         var0 = better(var0, var1.substring(0, var1.length() - 1), var2);
      }

      int var3 = var0 == null ? var2.size() : var0.index();

      for (int var4 = 0; var4 < var3; var4++) {
         String var5 = (String)var2.get(var4);
         if (!var5.isEmpty() && var1.endsWith(var5)) {
            String var6 = var1.substring(0, var1.length() - var5.length());
            if (var6.isEmpty()) {
               return new a.g(var4, null);
            }

            String var7 = QUALIFIERS.get(var6);
            if (var7 != null) {
               return new a.g(var4, var7);
            }

            if (var6.chars().allMatch(var1x -> var1x == var6.charAt(0)) && var6.length() <= 4) {
               return new a.g(var4, null);
            }
         }
      }

      return var0;
   }

   static List<String> words(String var0) {
      String var1 = Normalizer.normalize(var0, Form.NFKC).toLowerCase(Locale.ROOT);
      ArrayList var2 = new ArrayList();
      StringBuilder var3 = new StringBuilder();
      int var4 = 0;

      while (var4 < var1.length()) {
         int var5 = var1.codePointAt(var4);
         var4 += Character.charCount(var5);
         if (var5 == 167) {
            var4 += var4 < var1.length() ? Character.charCount(var1.codePointAt(var4)) : 0;
            var5 = 32;
         }

         int var6 = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀꜱᴛᴜᴠᴡʏᴢ".indexOf(var5);
         char var7 = var6 >= 0 ? "abcdefghijklmnopqrstuvwyz".charAt(var6) : (var5 < 128 ? (char)var5 : 0);
         if (var7 >= 'a' && var7 <= 'z') {
            var3.append(var7);
         } else if (!var3.isEmpty()) {
            var2.add(var3.toString());
            var3.setLength(0);
         }
      }

      if (!var3.isEmpty()) {
         var2.add(var3.toString());
      }

      return var2;
   }

   public static String label(String var0, String var1) {
      String var2 = LABELS.get(var0);
      String var3 = var2 != null ? var2 : (var0.isEmpty() ? "Staff" : Character.toUpperCase(var0.charAt(0)) + var0.substring(1));
      if (var1 != null && !var3.startsWith(var1)) {
         return var1.endsWith("-") ? var1 + var3 : var1 + " " + var3;
      } else {
         return var3;
      }
   }

   public static String pretty(String var0, List<String> var1) {
      a.g var2 = rank(var0, var1);
      if (var2 != null && String.join("", words(var0)).length() <= ((String)var1.get(var2.index())).length() + 9) {
         return label((String)var1.get(var2.index()), var2.qualifier());
      } else {
         StringBuilder var3 = new StringBuilder();

         for (String var7 : var0.trim().split("\\s+")) {
            if (!var7.isEmpty()) {
               var3.append(var3.isEmpty() ? "" : " ").append(Character.toUpperCase(var7.charAt(0))).append(var7.substring(1));
            }
         }

         return var3.toString();
      }
   }

   public static List<String> parseWords(String var0) {
      ArrayList var1 = new ArrayList();

      for (String var5 : var0.split("[,;\\s]+")) {
         String var6 = String.join("", words(var5));
         if (!var6.isEmpty() && !var1.contains(var6)) {
            var1.add(var6);
         }
      }

      return var1;
   }

   public static void parseNames(String var0, Map<String, String> var1) {
      for (String var5 : var0.split("[,;]+")) {
         String var6 = var5.trim();
         int var7 = var6.indexOf(58);
         String var8 = var7 >= 0 ? var6.substring(0, var7) : var6;
         String var9 = var7 >= 0 ? var6.substring(var7 + 1).trim() : "";

         for (String var13 : var8.trim().split("\\s+")) {
            if (!var13.isEmpty()) {
               var1.put(var13.toLowerCase(Locale.ROOT), var9);
            }
         }
      }
   }

   private static String plain(class_2561 var0) {
      return var0 == null ? "" : var0.getString();
   }

   static String withoutName(String var0, String var1) {
      StringBuilder var2 = new StringBuilder(var0.length());
      String var3 = var0.toLowerCase(Locale.ROOT);
      String var4 = var1.toLowerCase(Locale.ROOT);
      int var5 = 0;

      for (int var6 = var3.indexOf(var4); var6 >= 0; var6 = var3.indexOf(var4, var5)) {
         var2.append(var0, var5, var6).append(' ');
         var5 = var6 + var4.length();
      }

      return var2.append(var0, var5, var0.length()).toString();
   }

   public static int rankColor(String var0) {
      String var1 = String.join("", words(var0));
      if (var1.contains("owner") || var1.contains("manager")) {
         return -34148;
      } else if (var1.contains("admin") || var1.contains("dev")) {
         return -28712;
      } else if (var1.contains("mod")) {
         return -4158465;
      } else if (var1.contains("helper") || var1.contains("trial") || var1.contains("support")) {
         return -7358209;
      } else {
         return !var1.contains("builder") && !var1.contains("team") ? -3954945 : -8523576;
      }
   }

   record g(int index, String qualifier) {
   }

   private record h(int color, boolean icon) {
   }

   public record l(String rank, int color, int priority, boolean iconOnly) {
   }

   public record q(String mode, Map<String, String> names, List<String> words, String symbols, boolean serverIcons) {
      boolean stars() {
         return this.mode.equals("Star + rank") || this.mode.equals("Star");
      }

      boolean ranks() {
         return this.mode.equals("Star + rank") || this.mode.equals("Rank");
      }
   }
}
