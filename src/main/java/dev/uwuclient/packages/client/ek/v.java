package dev.uwuclient.packages.client.ek;

import dev.uwuclient.eb.y;
import dev.uwuclient.ek.h;
import dev.uwuclient.packages.client.o2.f;
import java.util.Locale;

public final class v {
   public static final String PREFIX = ".fr";

   private v() {
   }

   public static boolean matches(String var0) {
      String var1 = var0.strip();
      return var1.regionMatches(true, 0, ".fr", 0, ".fr".length()) && (var1.length() == ".fr".length() || var1.charAt(".fr".length()) == ' ');
   }

   public static boolean intercept(String var0) {
      if (!matches(var0)) {
         return false;
      } else {
         run(var0.strip().substring(".fr".length()).strip(), false);
         return true;
      }
   }

   static void run(String var0, boolean var1) {
      String[] var2 = var0.isEmpty() ? new String[0] : var0.split("\\s+");
      String var3 = var2.length > 0 ? lower(var2[0]) : "";
      String var4 = var2.length > 1 ? lower(var2[1]) : "";
      if (!var3.isEmpty() && !var3.equals("menu") && !var3.equals("help")) {
         v.r var5 = switch (var3) {
            case "on" -> module(true);
            case "off" -> module(false);
            case "toggle" -> toggle(var4);
            case "donut" -> donut(var4);
            case "set" -> set(var4, after(var0, 2));
            case "apply" -> apply(var4);
            default -> v.r.error(f.tr("Unknown command: .fr " + var0));
         };
         if (!var5.error()) {
            dev.uwuclient.e5.p.save();
         }

         b.answer(var5, var1);
      } else {
         b.showMenu();
      }
   }

   private static h roles() {
      return y.ROLES;
   }

   private static v.r module(boolean var0) {
      roles().setEnabled(var0);
      return v.r.done(f.tr(var0 ? "Roles on" : "Roles off"));
   }

   private static v.r toggle(String var0) {
      h var1 = roles();

      return switch (var0) {
         case "" -> module(!var1.switchedOn());
         case "star", "staff" -> {
            var1.staff.toggle();
            yield shown(var1.staff.enabled(), f.tr(var1.staff.enabled() ? "Staff star on" : "Staff star off"));
         }
         case "media" -> {
            var1.media.toggle();
            yield shown(var1.media.enabled(), f.tr(var1.media.enabled() ? "Media on" : "Media off"));
         }
         case "tab" -> {
            var1.tabList.toggle();
            yield v.r.done(f.tr(var1.tabList.enabled() ? "Tab list on" : "Tab list off"));
         }
         default -> v.r.error(f.tr("Toggle media, star or tab"));
      };
   }

   private static v.r donut(String var0) {
      byte var1 = switch (var0) {
         case "0", "none", "off" -> 0;
         case "1", "+" -> 1;
         case "2", "++" -> 2;
         case "3", "+++" -> 3;
         default -> -1;
      };
      if (var1 < 0) {
         return v.r.error(f.tr("The Donut level is 0, 1, 2 or 3"));
      } else {
         roles().donut.select(var1);
         return shown(var1 > 0, f.tr(var1 > 0 ? "Donut level " + "+".repeat(var1) : "No Donut level"));
      }
   }

   private static v.r set(String var0, String var1) {
      h var2 = roles();
      switch (var0) {
         case "prefix":
            var2.prefix.set(var1);
            boolean var6 = !p.plain(var2.prefix.get()).isBlank();
            return shown(var6, f.tr(var6 ? "Prefix set" : "Prefix cleared"));
         case "name":
            dev.uwuclient.i.h var5 = y.NICK_HIDER;
            if (p.plain(var1).isBlank()) {
               var5.hideOwn.set(false);
               return v.r.done(f.tr("Your own name shows again"));
            }

            var5.nickname.set(var1);
            var5.hideOwn.set(true);
            var5.setEnabled(true);
            return v.r.done(f.tr("Shown as " + p.plain(var5.nickname.get()).strip()));
         default:
            return v.r.error(f.tr("Set a prefix or a name"));
      }
   }

   private static v.r apply(String var0) {
      h var1 = roles();
      switch (var0) {
         case "self":
         case "you":
         case "me":
            var1.applyTo.set("Only you");
            return v.r.done(f.tr("Roles on your name only"));
         case "all":
         case "everyone":
         case "others":
            var1.applyTo.set("Everyone");
            return v.r.done(f.tr("Roles on every player"));
         default:
            return v.r.error(f.tr("Apply to self or all"));
      }
   }

   private static v.r shown(boolean var0, String var1) {
      h var2 = roles();
      String var3 = var1;
      if (var0 && !var2.switchedOn()) {
         var2.setEnabled(true);
         var3 = var1 + " · " + f.tr("Roles on");
      }

      return v.r.done(var3);
   }

   private static String lower(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   static String after(String var0, int var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < var1; var3++) {
         while (var2 < var0.length() && var0.charAt(var2) == ' ') {
            var2++;
         }

         while (var2 < var0.length() && var0.charAt(var2) != ' ') {
            var2++;
         }
      }

      return var0.substring(Math.min(var2, var0.length())).strip();
   }

   static String verbOf(String var0) {
      if (!matches(var0)) {
         return null;
      } else {
         String var1 = var0.strip().substring(".fr".length()).strip();
         return var1.isEmpty() ? "" : lower(var1.split("\\s+")[0]);
      }
   }

record r(String message, boolean error) {
      static v.r done(String var0) {
         return new v.r(var0, false);
      }

      static v.r error(String var0) {
         return new v.r(var0, true);
      }

}
}
