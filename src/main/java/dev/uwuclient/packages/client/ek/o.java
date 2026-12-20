package dev.uwuclient.packages.client.ek;

import com.mojang.authlib.GameProfile;
import dev.uwuclient.eb.y;
import dev.uwuclient.ek.h;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.class_10017;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_742;

public final class o {
   static final int MEDIA_PINK = 16714660;
   static final int PLUS_BLUE = 41727;
   static final int STAR_GREEN = 5635925;
   static final int GAP_GRAY = 11184810;
   static final String STAR = "★";
   private static final int MAX_CACHE = 512;
   private static class_2561 prefix = class_2561.method_43473();
   private static Object builtMedia;
   private static Object builtDonut;
   private static Object builtStaff;
   private static Object builtPrefix;
   private static final Map<o.p, class_2561> CACHE = new HashMap<>();

   private o() {
   }

   private static h module() {
      return y.ROLES;
   }

   public static class_2561 prefix() {
      h var0 = module();
      if (var0.media.get() != builtMedia || var0.donut.get() != builtDonut || var0.staff.get() != builtStaff || var0.prefix.get() != builtPrefix) {
         builtMedia = var0.media.get();
         builtDonut = var0.donut.get();
         builtStaff = var0.staff.get();
         builtPrefix = var0.prefix.get();
         prefix = build(var0);
         CACHE.clear();
      }

      return prefix;
   }

   private static class_2561 build(h var0) {
      class_5250 var1 = class_2561.method_43473();
      if (var0.media.enabled()) {
         var1.method_10852(class_2561.method_43470(Character.toString(128249)).method_54663(16714660));
         var1.method_10852(class_2561.method_43470("+").method_54663(41727));
         var1.method_10852(gap());
      }

      int var2 = var0.donut.index();
      if (var2 > 0) {
         var1.method_10852(class_2561.method_43470("+".repeat(var2)).method_54663(41727));
         var1.method_10852(gap());
      }

      if (var0.staff.enabled()) {
         var1.method_10852(class_2561.method_43470("★").method_54663(5635925));
         var1.method_10852(gap());
      }

      String var3 = var0.prefix.get().strip();
      if (!dev.uwuclient.packages.client.ek.p.plain(var3).isBlank()) {
         var1.method_10852(dev.uwuclient.packages.client.ek.p.legacy(var3, class_2583.field_24360));
         var1.method_10852(gap());
      }

      return var1;
   }

   private static class_2561 gap() {
      return class_2561.method_43470(" ").method_54663(11184810);
   }

   public static boolean any() {
      return !prefix().method_10855().isEmpty();
   }

   public static class_2561 withRoles(class_2561 var0, String var1) {
      class_2561 var2 = prefix();
      if (var2.method_10855().isEmpty()) {
         return var0;
      } else {
         o.p var3 = new o.p(var0, var1);
         Object var4 = CACHE.get(var3);
         if (var4 == null) {
            if (CACHE.size() >= 512) {
               CACHE.clear();
            }

            class_5250 var5 = dev.uwuclient.packages.client.ek.p.fromName(var0, var1);
            var4 = class_2561.method_43473().method_10852(var2).method_10852((class_2561)(var5 != null ? var5 : var0));
            CACHE.put(var3, (class_2561)var4);
         }

         return (class_2561)var4;
      }
   }

   public static class_2561 own(class_2561 var0) {
      class_310 var1 = class_310.method_1551();
      if (!module().enabled()) {
         return var0;
      } else {
         String var2 = var1.field_1724 != null ? var1.field_1724.method_7334().name() : var1.method_1548().method_1676();
         return withRoles(var0, var2);
      }
   }

   public static void decorate(class_1297 var0, class_10017 var1) {
      if (var1.field_53337 != null) {
         var1.field_53337 = name(var0, var1.field_53337);
      }
   }

   public static class_2561 name(class_1297 var0, class_2561 var1) {
      if (var0 instanceof class_742 var2 && module().enabled()) {
         GameProfile var3 = var2.method_7334();
         return wears(var3, var2 == class_310.method_1551().field_1724) ? withRoles(var1, var3.name()) : var1;
      } else {
         return var1;
      }
   }

   public static class_2561 tab(class_640 var0, class_2561 var1) {
      h var2 = module();
      if (var2.enabled() && var2.tabList.enabled()) {
         GameProfile var3 = var0.method_2966();
         return wears(var3, isSelf(var3.id())) ? withRoles(var1, var3.name()) : var1;
      } else {
         return var1;
      }
   }

   private static boolean wears(GameProfile var0, boolean var1) {
      return var1 || module().everyone() && dev.uwuclient.i.v.isRealPlayer(var0);
   }

   private static boolean isSelf(UUID var0) {
      if (var0 == null) {
         return false;
      } else {
         class_310 var1 = class_310.method_1551();
         class_634 var2 = var1.method_1562();
         return var1.field_1724 != null && var0.equals(var1.field_1724.method_5667())
            || var0.equals(var1.method_1548().method_44717())
            || var2 != null && Objects.equals(var0, var2.method_2879().id());
      }
   }

private record p(class_2561 name, String player) {
}
}
