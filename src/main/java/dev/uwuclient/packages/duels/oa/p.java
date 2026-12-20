package dev.uwuclient.packages.duels.oa;

import dev.uwuclient.qo;
import dev.uwuclient.ec.i;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o5.z;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_10583;
import net.minecraft.class_11891;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3489;
import net.minecraft.class_3959;
import net.minecraft.class_5354;
import net.minecraft.class_5418;
import net.minecraft.class_6025;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class p {
   private static boolean devMannequins;
   private static boolean devUnattended;

   private p() {
   }

   public static boolean unattended() {
      return qo.DEV && devUnattended;
   }

   public static boolean playing(class_310 var0) {
      boolean var1 = var0.field_1755 == null ? var0.field_1729.method_1613() || devUnattended : dev.uwuclient.packages.duels.o_.n.behind(var0);
      return !var0.method_1493()
         && var1
         && var0.method_18506() == null
         && !t.driving()
         && !z.driving()
         && !B0.m87()
         && !dev.uwuclient.packages.duels.o_.p.holds();
   }

   public static boolean weapon(class_1799 var0) {
      return var0.method_31573(class_3489.field_42611)
         || var0.method_31573(class_3489.field_42612)
         || var0.method_31573(class_3489.field_63257)
         || var0.method_31574(class_1802.field_49814)
         || var0.method_31574(class_1802.field_8547);
   }

   public static boolean spared(class_1297 var0, boolean var1) {
      return var1 && i.is(var0);
   }

   public static boolean friendly(class_746 var0, class_1297 var1, boolean var2) {
      return friendly(var0, var1) || spared(var1, var2);
   }

   public static boolean friendly(class_746 var0, class_1297 var1) {
      if (var0.method_5722(var1)) {
         return true;
      } else if (!(var1 instanceof class_6025 var2)) {
         return false;
      } else {
         class_10583 var3 = var2.method_66287();
         return var3 != null && var3.method_66263().equals(var0.method_5667());
      }
   }

   public static boolean fightable(class_746 var0, class_1309 var1, boolean var2, boolean var3) {
      return fightable(var0, var1, var2, var3, devMannequins);
   }

   public static boolean fightable(class_746 var0, class_1309 var1, boolean var2, boolean var3, boolean var4) {
      if (var1 == var0 || !alive(var1) || var1.method_7325() || var1.method_5794(var0)) {
         return false;
      } else {
         return kind(var0, var1, var2, var3, var4) && !var0.method_5722(var1) ? !var1.method_5756(var0) || wearsSomething(var1) : false;
      }
   }

   private static boolean alive(class_1309 var0) {
      return !var0.method_31481() && var0.field_6213 <= 0 ? var0.method_5805() || var0 instanceof class_1657 && Float.isNaN(var0.method_6032()) : false;
   }

   private static boolean kind(class_746 var0, class_1309 var1, boolean var2, boolean var3, boolean var4) {
      if (var1 instanceof class_1657 var7) {
         return var2 && !var7.method_68878() && knownPlayer(var0, var7);
      } else if (var1 instanceof class_11891) {
         return var4 && var2;
      } else if (var3 && var1 instanceof class_1308 var5) {
         if (var5 instanceof class_6025 var6 && var6.method_66287() != null) {
            return false;
         } else {
            return !(var5 instanceof class_5354) && !(var5 instanceof class_5418) ? var5 instanceof class_1569 || var5.method_6510() : var5.method_6510();
         }
      } else {
         return false;
      }
   }

   private static boolean knownPlayer(class_746 var0, class_1657 var1) {
      return var0.field_3944.method_2871(var1.method_5667()) != null;
   }

   private static boolean wearsSomething(class_1309 var0) {
      for (class_1304 var4 : (class_1304[])((class_1304[])EnumValues.values(class_1304.class))) {
         if (!var0.method_6118(var4).method_7960()) {
            return true;
         }
      }

      return false;
   }

   public static boolean visible(class_310 var0, class_746 var1, class_243 var2, class_238 var3) {
      double var4 = (var3.field_1323 + var3.field_1320) / 2.0;
      double var6 = (var3.field_1321 + var3.field_1324) / 2.0;

      for (double var11 : new double[]{0.85, 0.5, 0.15}) {
         class_243 var13 = new class_243(var4, var3.field_1322 + var3.method_17940() * var11, var6);
         if (var0.field_1687.method_17742(new class_3959(var2, var13, class_3960.field_17558, class_242.field_1348, var1)).method_17783()
            == class_240.field_1333) {
            return true;
         }
      }

      return false;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      boolean var2 = var1.length < 2 || Boolean.parseBoolean(var1[1]);
      String var3 = var1[0];
      switch (var3) {
         case "mannequins":
            devMannequins = var2;
            break;
         case "unattended":
            devUnattended = var2;
      }
   }

}
