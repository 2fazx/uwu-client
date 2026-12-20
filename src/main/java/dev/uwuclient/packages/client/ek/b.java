package dev.uwuclient.packages.client.ek;

import dev.uwuclient.eb.y;
import dev.uwuclient.ek.h;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1684;
import dev.uwuclient.packages.client.o2.f;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_124;
import net.minecraft.class_2519;
import net.minecraft.class_2558;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_2960;
import net.minecraft.class_303;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_338;
import net.minecraft.class_3532;
import net.minecraft.class_5250;
import net.minecraft.class_5481;
import net.minecraft.class_7591;
import net.minecraft.class_2558.class_10610;
import net.minecraft.class_2558.class_11506;
import net.minecraft.class_2568.class_10613;
import net.minecraft.class_303.class_7590;

public final class b {
   public static final class_2960 CLICK = class_2960.method_60655(
      NativeModuleVault.literal(b.class, "Wx5cMjbowudlZ30nbNmtv+YOaZ/8lhVjodn5KoMdZxTQgw=="),
      NativeModuleVault.literal(b.class, "qSChe8agGt7WAGxPSf3yReZBaqx/5yEME6njlg7T6izK")
   );
   private static final int LILAC = 13213951;
   private static final int TEXT = 16184319;
   private static final int LABEL = 11840722;
   private static final int DIM = 8156569;
   private static final int ERROR = 16748451;
   static final class_7591 MENU = new class_7591(
      -3563265,
      null,
      class_2561.method_43470(NativeModuleVault.literal(b.class, "1qI2O9GNyYGc8Rbk7W7CrIPOK8SHqdpmvBdbjmMi9vitLA==")),
      NativeModuleVault.literal(b.class, "xfE6RoN5SxfquV35onDD9QFngWLhmE/ItqpoGwUxFMoQgCAVJQaKUg==")
   );
   private static final class_7591 LINE = new class_7591(
      -3563265,
      null,
      class_2561.method_43470(NativeModuleVault.literal(b.class, "Jpwor5wt+hKmYi2Sa34S8qfLD4X5DeL41uxhTmfc4exuTQ==")),
      NativeModuleVault.literal(b.class, "Jo+i7f47VzH9RTsz8odAe6bwnj951ehpGj1rbXnpHeovG2YINErSdQ==")
   );
   private static final String[] LABELS = new String[]{
      NativeModuleVault.literal(b.class, "vkc1d8GhuRV9uTJbIin0sNWxOKue37K6x0/HEFA5QmpIpaI9"),
      NativeModuleVault.literal(b.class, "OzLG/eY7x3GxmOUnVBPw5FHwoWUlxv8eMfC/cbePBZXPn4iiiLI="),
      NativeModuleVault.literal(b.class, "aK6nnx9ArEXymCeQRN/frsleiIUbiKy2jIgOxTOF4/5W"),
      NativeModuleVault.literal(b.class, "T2C5qICQSOglnK9VcmchFeXHOfKUbKIPRyBUhh/QmE7tHdIjzKel"),
      NativeModuleVault.literal(b.class, "tr4U2mexbLQtuyVLgMC74xuvIWh2h4QLvgGdtT66aIdYOQ=="),
      NativeModuleVault.literal(b.class, "VxA2n8faoqJAHRuiIMRXY4DylpXwQev0Mhft+G4vJkU="),
      NativeModuleVault.literal(b.class, "JKrlJGFhLWR9HMF0JzJgEe4tCmuLRD+0/QuldxzzPkbHq4s="),
      NativeModuleVault.literal(b.class, "HErq064Kki/ZmEdLbnxm7/qaMohH+eHcWj+S6sg3Mfka7DgI")
   };

   private b() {
   }

   static void showMenu() {
      class_310 var0 = class_310.method_1551();
      remove(var0.field_1705.method_1743());
      var0.field_1705.method_1743().method_44811(menu(), null, MENU);
   }

   static void answer(v.r var0, boolean var1) {
      class_310 var2 = class_310.method_1551();
      boolean var3 = !var0.error() && update(var2.field_1705.method_1743());
      if (var1 && (var3 || var0.error())) {
         if (var0.error()) {
            line(var0);
         }
      } else {
         line(var0);
      }
   }

   private static void line(v.r var0) {
      class_5250 var1 = class_2561.method_43473()
         .method_10852(class_2561.method_43470(f.tr("Roles")).method_54663(13213951).method_27692(class_124.field_1067))
         .method_10852(class_2561.method_43470(" › ").method_54663(8156569))
         .method_10852(class_2561.method_43470(var0.message()).method_54663(var0.error() ? 16748451 : 16184319));
      if (var0.error()) {
         var1.method_10852(class_2561.method_43470("   " + f.tr("Type .fr for the menu")).method_54663(8156569));
      } else if (y.ROLES.enabled() && o.any()) {
         var1.method_10852(class_2561.method_43470("   ")).method_10852(preview());
      }

      class_310.method_1551().field_1705.method_1743().method_44811(var1, null, LINE);
   }

   public static boolean click(class_2558 var0) {
      if (var0 instanceof class_11506 var1 && CLICK.equals(var1.comp_4378())) {
         String var2 = var1.comp_4379().flatMap(var0x -> var0x.method_68658()).orElse("");
         v.run(var2, true);
         return true;
      } else {
         return false;
      }
   }

   static class_2561 menu() {
      h var0 = y.ROLES;
      class_327 var1 = class_310.method_1551().field_1772;
      int var2 = 0;

      for (String var6 : LABELS) {
         var2 = Math.max(var2, var1.method_1727(f.tr(var6)));
      }

      var2 += 8;
      class_5250 var12 = class_2561.method_43473();
      var12.method_10852(class_2561.method_43470(f.tr("Roles")).method_54663(13213951).method_27692(class_124.field_1067))
         .method_27693("  ")
         .method_10852(toggle(var0.switchedOn(), var0.switchedOn() ? "off" : "on"))
         .method_10852(class_2561.method_43470("   " + f.tr("only on your screen")).method_54663(8156569));
      row(var12, var1, var2, "Your tag")
         .method_10852(
            (class_2561)(var0.enabled() && o.any()
               ? preview()
               : class_2561.method_43470(f.tr(var0.enabled() ? "no roles chosen" : "Roles are off")).method_54663(8156569))
         );
      row(var12, var1, var2, "Staff star").method_10852(toggle(var0.staff.enabled(), "toggle star"));
      row(var12, var1, var2, "Media").method_10852(toggle(var0.media.enabled(), "toggle media"));
      class_5250 var13 = row(var12, var1, var2, "Donut level");

      for (int var14 = 0; var14 <= 3; var14++) {
         if (var14 > 0) {
            var13.method_10852(class_2561.method_43470("   ").method_54663(8156569));
         }

         var13.method_10852(choice(var14 == 0 ? f.tr("None") : "+".repeat(var14), var0.donut.index() == var14, "donut " + var14));
      }

      class_5250 var15 = row(var12, var1, var2, "Prefix");
      boolean var16 = !p.plain(var0.prefix.get()).isBlank();
      var15.method_10852(
         var16
            ? p.legacy(var0.prefix.get().strip(), class_2583.field_24360.method_36139(16184319))
            : class_2561.method_43470(f.tr("none")).method_54663(8156569)
      );
      var15.method_27693("   ")
         .method_10852(suggest(f.tr("Edit"), ".fr set prefix " + var0.prefix.get().strip(), "Type your prefix after it: &c, &6 … colour it"));
      if (var16) {
         var15.method_27693("  ").method_10852(button(f.tr("Clear"), 8156569, "set prefix", "Click to remove your prefix"));
      }

      dev.uwuclient.i.h var7 = y.NICK_HIDER;
      boolean var8 = var7.enabled() && var7.hideOwn.enabled();
      class_5250 var9 = row(var12, var1, var2, "Name");
      var9.method_10852(
         var8
            ? p.legacy(var7.nickname.get().strip(), class_2583.field_24360.method_36139(16184319))
            : class_2561.method_43470(ownName()).method_54663(16184319)
      );
      var9.method_27693("   ")
         .method_10852(suggest(f.tr("Edit"), ".fr set name ", "Type the name you want to be shown with (the Nick Hider shows it everywhere)"));
      if (var8) {
         var9.method_27693("  ").method_10852(button(f.tr("Reset"), 8156569, "set name", "Click to show your own name again"));
      }

      class_5250 var10 = row(var12, var1, var2, "Worn by");
      var10.method_10852(choice(f.tr("Only you"), !var0.everyone(), "apply self"))
         .method_10852(class_2561.method_43470("   ").method_54663(8156569))
         .method_10852(choice(f.tr("Everyone"), var0.everyone(), "apply all"));
      row(var12, var1, var2, "Tab list").method_10852(toggle(var0.tabList.enabled(), "toggle tab"));
      return var12;
   }

   private static class_5250 row(class_5250 var0, class_327 var1, int var2, String var3) {
      String var4 = f.tr(var3);
      class_5250 var5 = class_2561.method_43473();
      var5.method_10852(class_2561.method_43470(var4).method_54663(11840722));
      int var6 = Math.max(1, var2 - var1.method_1727(var4));
      int var7 = Math.max(1, var1.method_1727(" "));
      String var8 = Character.toString(57345).repeat(var6 % var7);
      var5.method_10852(class_2561.method_43470(" ".repeat(var6 / var7)));
      if (!var8.isEmpty()) {
         var5.method_10852(class_2561.method_43470(var8).method_10862(class_2583.field_24360.method_27704(j.FONT)));
      }

      var0.method_27693("\n").method_10852(var5);
      return var5;
   }

   private static class_2561 toggle(boolean var0, String var1) {
      return button(var0 ? "● " + f.tr("on") : "○ " + f.tr("off"), var0 ? 13213951 : 8156569, var1, var0 ? "Click to switch it off" : "Click to switch it on");
   }

   private static class_2561 choice(String var0, boolean var1, String var2) {
      class_5250 var3 = button(var0, var1 ? 13213951 : 11840722, var2, var1 ? "Chosen" : "Click to choose");
      return var1 ? var3.method_27692(class_124.field_1067) : var3;
   }

   private static class_5250 button(String var0, int var1, String var2, String var3) {
      return class_2561.method_43470(var0)
         .method_10862(
            class_2583.field_24360
               .method_36139(var1)
               .method_10958(new class_11506(CLICK, Optional.of(class_2519.method_23256(var2))))
               .method_10949(new class_10613(class_2561.method_43470(f.tr(var3)).method_54663(16184319)))
         );
   }

   private static class_2561 suggest(String var0, String var1, String var2) {
      return class_2561.method_43470(var0)
         .method_10862(
            class_2583.field_24360
               .method_36139(13213951)
               .method_30938(true)
               .method_10958(new class_10610(var1))
               .method_10949(new class_10613(class_2561.method_43470(f.tr(var2)).method_54663(16184319)))
         );
   }

   static class_2561 preview() {
      class_310 var0 = class_310.method_1551();
      Object var1 = var0.field_1724 != null ? var0.field_1724.method_5476() : class_2561.method_43470(ownName());
      return o.own((class_2561)var1);
   }

   private static String ownName() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null ? var0.field_1724.method_7334().name() : var0.method_1548().method_1676();
   }

   private static void remove(class_338 var0) {
      M1684 var1 = (M1684)var0;
      if (var1.uwuclient$allMessages().removeIf(var0x -> var0x.comp_894() == MENU)) {
         var1.uwuclient$trimmedMessages().removeIf(var0x -> var0x.comp_897() == MENU);
      }
   }

   private static boolean update(class_338 var0) {
      M1684 var1 = (M1684)var0;
      List var2 = var1.uwuclient$allMessages();
      int var3 = -1;

      for (int var4 = 0; var4 < var2.size(); var4++) {
         if (((class_303)var2.get(var4)).comp_894() == MENU) {
            var3 = var4;
            break;
         }
      }

      if (var3 < 0) {
         return false;
      } else {
         class_303 var13 = (class_303)var2.get(var3);
         class_303 var5 = new class_303(var13.comp_892(), menu(), null, MENU);

         for (int var6 = var2.size() - 1; var6 > var3; var6--) {
            if (((class_303)var2.get(var6)).comp_894() == MENU) {
               var2.remove(var6);
            }
         }

         var2.set(var3, var5);
         List<class_7590> var14 = var1.uwuclient$trimmedMessages();
         int var7 = -1;

         for (int var8 = 0; var8 < var14.size(); var8++) {
            if (((class_7590)var14.get(var8)).comp_897() == MENU) {
               var7 = var8;
               break;
            }
         }

         var14.removeIf(var0x -> var0x.comp_897() == MENU);
         class_310 var15 = class_310.method_1551();
         int var9 = class_3532.method_15357(
            class_338.method_1806((Double)var15.field_1690.method_42556().method_41753()) / (Double)var15.field_1690.method_42554().method_41753()
         );
         List var10 = var5.method_75757(var15.field_1772, var9);
         ArrayList var11 = new ArrayList(var10.size());

         for (int var12 = var10.size() - 1; var12 >= 0; var12--) {
            var11.add(new class_7590(var5.comp_892(), (class_5481)var10.get(var12), MENU, var12 == var10.size() - 1));
         }

         if (var7 >= 0) {
            var14.addAll(var7, var11);
         }

         return true;
      }
   }

}
