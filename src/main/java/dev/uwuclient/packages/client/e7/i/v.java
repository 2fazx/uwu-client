package dev.uwuclient.packages.client.e7.i;

import dev.uwuclient.qo;
import dev.uwuclient.e5.p;
import dev.uwuclient.eb.y;
import dev.uwuclient.o.d;
import dev.uwuclient.or.h;
import dev.uwuclient.packages.client.e7.e.c;
import dev.uwuclient.packages.client.or.x;
import java.util.Locale;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.class_11908;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;

public final class v {
   private static final int[] FREE = new int[]{345, 260, 268, 266, 269};
   private static final float NOTICE_SECONDS = 8.0F;
   private static boolean pending;
   private static class_437 over;
   private static boolean pressed;
   private static String noticeTitle;
   private static String noticeMessage;
   private static boolean noticeShown;

   private v() {
   }

   public static int key() {
      return code(qo.menuKey());
   }

   public static void setKey(int var0) {
      if (var0 == -1) {
         x.play(h.DENY);
      } else {
         qo.menuKey().method_1422(class_307.field_1668.method_1447(var0));
         class_304.method_1426();
         class_310.method_1551().field_1690.method_1640();
      }
   }

   public static void keyPress(class_310 var0, int var1, class_11908 var2) {
      if (var1 == 1 && var0.field_1755 == null && qo.menuKey().method_1417(var2)) {
         pressed = true;
      }
   }

   public static void tick(class_310 var0, boolean var1) {
      if (var1) {
         request(var0);
      } else if (pressed && var0.field_1755 != null && !(var0.field_1755 instanceof dev.uwuclient.e7.i.h)) {
         taken(var0, var0.field_1755);
      }

      pressed = false;
      if (noticeTitle != null && var0.field_1755 == null && var0.field_1724 != null) {
         d.push(noticeTitle, noticeMessage, "keyboard", true, 8.0F);
         noticeTitle = null;
      }
   }

   public static void request(class_310 var0) {
      if (!pending && !(var0.field_1755 instanceof dev.uwuclient.e7.i.h)) {
         pending = true;
         over = var0.field_1755;
         var0.method_63588(() -> resolve(var0));
      }
   }

   private static void resolve(class_310 var0) {
      pending = false;
      class_437 var1 = over;
      over = null;
      class_437 var2 = var0.field_1755;
      if (!(var2 instanceof dev.uwuclient.e7.i.h)) {
         if (var2 == var1) {
            var0.method_1507(new dev.uwuclient.e7.i.h(var1));
         } else {
            taken(var0, var2);
         }
      }
   }

   private static void taken(class_310 var0, class_437 var1) {
      if (var1 != null && foreign(var1)) {
         class_304 var2 = qo.menuKey();
         String var3 = c.keyName(code(var2));
         String var4 = clientName(var1);
         String var5 = var4 != null ? var4 : "another client";
         if (!p.menuKeyMoved && var2.method_1427()) {
            int var6 = freeKey(var0);
            if (var6 != -1) {
               var2.method_1422(class_307.field_1668.method_1447(var6));
               class_304.method_1426();
               var0.field_1690.method_1640();
               p.menuKeyMoved = true;
               p.save();
               qo.LOGGER.info("uwu client: {} opens {} too; the uwu client menu moved to {}", new Object[]{var3, var5, c.keyName(var6)});
               notice("Menu key: " + c.keyName(var6), var3 + " opens " + (var4 != null ? var4 + "'s menu" : "another client's menu"));
               return;
            }
         }

         qo.LOGGER.info("uwu client: {} opens {} too; it keeps the key, the uwu client menu stays shut", var3, var5);
         if (!noticeShown) {
            notice("Menu key shared", (var4 != null ? var4 : "Another client") + " also opens on " + var3);
         }
      }
   }

   private static void notice(String var0, String var1) {
      noticeTitle = var0;
      noticeMessage = var1;
      noticeShown = true;
   }

   private static boolean foreign(class_437 var0) {
      String var1 = var0.getClass().getName();
      return !var1.startsWith("net.minecraft.") && !var1.startsWith("com.mojang.") && !var1.startsWith("dev.uwuclient.");
   }

   private static String clientName(class_437 var0) {
      String var1 = "." + var0.getClass().getName().toLowerCase(Locale.ROOT) + ".";

      for (ModContainer var3 : FabricLoader.getInstance().getAllMods()) {
         String var4 = var3.getMetadata().getId();
         if (var4.length() >= 3
            && !var4.equals("minecraft")
            && !var4.equals("java")
            && !var4.startsWith("fabric")
            && !var4.equals("uwuclient")
            && var1.contains("." + var4.replace("-", "").replace("_", "") + ".")) {
            return var3.getMetadata().getName();
         }
      }

      return null;
   }

   private static int freeKey(class_310 var0) {
      for (int var4 : FREE) {
         boolean var5 = false;

         for (class_304 var9 : var0.field_1690.field_1839) {
            if (code(var9) == var4) {
               var5 = true;
               break;
            }
         }

         for (dev.uwuclient.eb.v var11 : y.all()) {
            var5 |= var11.key() == var4;
         }

         if (!var5) {
            return var4;
         }
      }

      return -1;
   }

   private static int code(class_304 var0) {
      class_306 var1 = KeyBindingHelper.getBoundKeyOf(var0);
      return var1.method_1442() == class_307.field_1668 ? var1.method_1444() : -1;
   }

}
