package dev.uwuclient.o4;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class l {
   public static final int STAFF_LAST = 8;
   public static final int MEDIA = 9;
   public static final int STAR = 9733;
   public static final int CAMERA = 128249;
   public static final int TOP_ORDER = 100000;
   public static final int STAFF_ORDER = 99992;
   public static final int MEDIA_ORDER_LOW = 99985;
   public static final int MEDIA_ORDER_HIGH = 99991;
   public static final int STAR_GREEN = -16712568;
   public static final int STAR_TEAM = -5962756;
   public static final int CAMERA_PINK = -62556;
   public static final int WANTED_BLUE = -8599297;
   private static final String CAMERA_TEXT = new String(Character.toChars(128249));
   private static final Pattern RANK_TEAM = Pattern.compile("(\\d{2})-(.+)-(?:true|false)");
   private static final Pattern NAME_TEAM = Pattern.compile("([^-]+)-");
   private static final String[] TITLES = new String[]{"Owner", "Staff", "Team", "Sr. Admin", "Admin", "Sr. Mod", "Mod", "Sr. Helper", "Helper", "Media"};

   private l() {
   }

   public static l.h parse(String var0) {
      if (var0 != null && var0.length() >= 2) {
         Matcher var1 = RANK_TEAM.matcher(var0);
         if (var1.matches()) {
            return new l.h(Integer.parseInt(var1.group(1)), var1.group(2));
         } else {
            var1 = NAME_TEAM.matcher(var0);
            return var1.matches() ? new l.h(-1, var1.group(1)) : null;
         }
      } else {
         return null;
      }
   }

   public static int orderRank(int var0) {
      return var0 >= 99992 && var0 <= 100000 ? 100000 - var0 : -1;
   }

   public static l.r orderRole(int var0) {
      if (orderRank(var0) >= 0) {
         return l.r.STAFF;
      } else {
         return var0 >= 99985 && var0 <= 99991 ? l.r.MEDIA : null;
      }
   }

   public static l.r role(int var0, boolean var1, String... var2) {
      boolean var3 = false;
      boolean var4 = false;

      for (String var8 : var2) {
         if (var8 != null && !var8.isBlank()) {
            if (var8.indexOf(9733) >= 0) {
               return l.r.STAFF;
            }

            if (var8.contains(CAMERA_TEXT)) {
               return l.r.MEDIA;
            }

            if (level(var8) > 0) {
               var3 = true;
            } else {
               var4 = true;
            }
         }
      }

      if (var3 && !var4) {
         return null;
      } else if (var0 >= 0 && var0 <= 8) {
         return l.r.STAFF;
      } else if (var0 == 9) {
         return l.r.MEDIA;
      } else {
         return var1 && var4 ? l.r.MEDIA : null;
      }
   }

   public static String title(int var0, l.r var1) {
      return (var1 != l.r.STAFF || var0 < 0 || var0 > 8 || var0 == 1) && (var1 != l.r.MEDIA || var0 != 9) ? var1.title : TITLES[var0];
   }

   public static int color(l.r var0, int var1) {
      if (var0 == l.r.MEDIA) {
         return -62556;
      } else if (var0 == l.r.WANTED) {
         return -8599297;
      } else {
         return var1 == 2 ? -5962756 : (var1 == 0 ? -15253 : -16712568);
      }
   }

   public static int level(String var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == 167) {
            var2++;
         } else if (var3 == '+') {
            var1++;
         } else if (!Character.isWhitespace(var3)) {
            return 0;
         }
      }

      return var1 <= 3 ? var1 : 0;
   }

   public static String before(String var0, String var1) {
      int var2 = var0.toLowerCase(Locale.ROOT).indexOf(var1.toLowerCase(Locale.ROOT));
      return var2 >= 0 ? var0.substring(0, var2) : "";
   }

   public record h(int rank, String name) {
   }

   public static enum r {
      STAFF("Staff"),
      MEDIA("Media"),
      WANTED("Wanted");

      public final String title;

      private r(String var3) {
         this.title = var3;
      }
   }
}
