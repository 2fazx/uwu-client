package dev.uwuclient.packages.client.o7;

import dev.uwuclient.e4.w;
import dev.uwuclient.e6.q;
import dev.uwuclient.eb.v;
import dev.uwuclient.er.t;
import dev.uwuclient.er.o.b;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.z;
import dev.uwuclient.m.x;
import dev.uwuclient.ou.h;
import dev.uwuclient.packages.client.o.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_5134;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7924;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import net.minecraft.class_1297.class_5529;
import net.minecraft.class_2350.class_2351;

public final class d {
   private static final int ID = -4242042;
   private static final float MAX = 20.0F;
   private static final double LEAVE = 48.0;
   private static final float REST = 2.5F;
   private static a dummy;
   private static class_243 home = class_243.field_1353;
   private static float health = 20.0F;
   private static float bar = 20.0F;
   private static float trail = 20.0F;
   private static float time;
   private static float lastHit = -10.0F;
   private static float deadFor = -1.0F;
   private static float backAfter;
   private static boolean dissolved;
   private static boolean marked;
   private static double pushX;
   private static double pushZ;
   private static float pushAt = -10.0F;
   private static final z appear = z.smooth(0.0F);
   private static final z pop = new z(0.0F, 420.0F, 16.0F);
   private static final List<d.y> hits = new ArrayList<>();

   private d() {
   }

   private static v[] effects() {
      return new v[]{dev.uwuclient.eb.y.TARGET_ESP, dev.uwuclient.eb.y.HIT_SPLASH, dev.uwuclient.eb.y.RIPPLE, dev.uwuclient.eb.y.AFTERGLOW};
   }

   public static boolean offered(v var0) {
      for (v var4 : effects()) {
         if (var4 == var0) {
            return class_310.method_1551().field_1687 != null;
         }
      }

      return false;
   }

   public static boolean there() {
      return dummy != null;
   }

   public static boolean is(class_1297 var0) {
      return var0 != null && var0 == dummy;
   }

   public static void place() {
      class_310 var0 = class_310.method_1551();
      class_638 var1 = var0.field_1687;
      class_746 var2 = var0.field_1724;
      if (var1 != null && var2 != null) {
         remove();
         class_243 var3 = spot(var1, var2);
         a var4 = new a(var1);
         var4.method_5838(-4242042);
         float var5 = var2.method_36454() + 180.0F;
         var4.method_5808(var3.field_1352, var3.field_1351, var3.field_1350, var5, 0.0F);
         var4.method_5847(var5);
         var4.method_5636(var5);
         var4.field_6220 = var5;
         var4.field_6259 = var5;
         var4.method_22862();
         var1.method_53875(var4);
         dummy = var4;
         home = var3;
         trail = 20.0F;
         bar = 20.0F;
         health = 20.0F;
         deadFor = -1.0F;
         lastHit = time - 2.5F;
         pushAt = -10.0F;
         marked = false;
         hits.clear();
         appear.snap(0.0F).target(1.0F);
         mark();
         var1.method_8486(
            var3.field_1352, var3.field_1351, var3.field_1350, (class_3414)class_3417.field_14581.comp_349(), class_3419.field_15248, 0.8F, 1.0F, false
         );
         var1.method_8406(class_2398.field_11203, var3.field_1352, var3.field_1351 + 0.1, var3.field_1350, 0.0, 0.02, 0.0);
      }
   }

   private static class_243 spot(class_638 var0, class_746 var1) {
      double var2 = Math.toRadians(var1.method_36454());
      double var4 = -Math.sin(var2);
      double var6 = Math.cos(var2);

      for (double var8 = 3.0; var8 >= 1.5; var8 -= 0.5) {
         double var10 = var1.method_23317() + var4 * var8;
         double var12 = var1.method_23321() + var6 * var8;
         int var14 = class_3532.method_15357(var1.method_23318());

         for (int var15 = 1; var15 >= -5; var15--) {
            class_2338 var16 = class_2338.method_49637(var10, var14 + var15, var12);
            if (free(var0, var16) && free(var0, var16.method_10084())) {
               class_2338 var17 = var16.method_10074();
               class_265 var18 = var0.method_8320(var17).method_26220(var0, var17);
               if (!var18.method_1110()) {
                  return new class_243(var10, var17.method_10264() + var18.method_1105(class_2351.field_11052), var12);
               }
            }
         }
      }

      return var1.method_73189().method_1031(var4 * 2.0, 0.0, var6 * 2.0);
   }

   private static boolean free(class_638 var0, class_2338 var1) {
      return var0.method_8320(var1).method_26220(var0, var1).method_1110();
   }

   public static void remove() {
      a var0 = dummy;
      dummy = null;
      if (var0 != null) {
         if (marked) {
            h.preview(null);
            marked = false;
         }

         x.previewEnd(var0);
         class_310 var1 = class_310.method_1551();
         if (var1.field_1687 != null && var0.method_73183() == var1.field_1687) {
            var1.field_1687.method_2945(var0.method_5628(), class_5529.field_26999);
         }
      }
   }

   private static void mark() {
      a var0 = dummy;
      boolean var1 = var0 != null && deadFor < 0.0F && dev.uwuclient.eb.y.TARGET_ESP.enabled();
      if (var1 && !marked) {
         h.preview(var0);
         marked = true;
      } else if (!var1 && marked) {
         h.preview(null);
         marked = false;
      }
   }

   public static void hit(class_1657 var0, boolean var1) {
      a var2 = dummy;
      class_310 var3 = class_310.method_1551();
      if (var2 != null && !(deadFor >= 0.0F) && var3.field_1687 != null) {
         float var4 = var0.method_7261(0.5F);
         boolean var5 = var1
            || var4 > 0.9F
               && var0.field_6017 > 0.0
               && !var0.method_24828()
               && !var0.method_6101()
               && !var0.method_5799()
               && !var0.method_5765()
               && !var0.method_5624();
         var0.method_7350();
         float var6 = weaponDamage(var0) * (0.2F + var4 * var4 * 0.8F) * (var5 ? 1.5F : 1.0F);
         var6 = Math.max(0.5F, var6);
         class_243 var7 = var0.method_33571();
         var2.method_5879(0.0F);
         class_638 var8 = var3.field_1687;
         mark();
         if (dev.uwuclient.eb.y.TARGET_ESP.enabled()) {
            h.previewHit();
         }

         if (dev.uwuclient.eb.y.HIT_SPLASH.enabled()) {
            w.previewHit(var2, var7, var5);
         }

         if (dev.uwuclient.eb.y.RIPPLE.enabled()) {
            q.previewHit(var2, var7, var5);
         }

         var8.method_8486(
            var2.method_23317(),
            var2.method_23318(),
            var2.method_23321(),
            var5 ? class_3417.field_15016 : (var4 > 0.9F ? class_3417.field_14840 : class_3417.field_14625),
            class_3419.field_15248,
            0.9F,
            1.0F,
            false
         );
         var8.method_8486(var2.method_23317(), var2.method_23318(), var2.method_23321(), class_3417.field_15115, class_3419.field_15248, 0.7F, 1.0F, false);
         if (var5) {
            var3.field_1713.method_3061(var2, class_2398.field_11205);
         }

         double var9 = Math.atan2(var2.method_23321() - var0.method_23321(), var2.method_23317() - var0.method_23317());
         double var11 = var5 ? 0.42 : 0.3;
         pushX = Math.cos(var9) * var11;
         pushZ = Math.sin(var9) * var11;
         pushAt = time;
         health = Math.max(0.0F, health - var6);
         var2.method_6033(Math.max(0.01F, health));
         lastHit = time;
         hits.add(new d.y(String.format(Locale.ROOT, var6 >= 10.0F ? "%.0f" : "%.1f", var6), var5, time, (hits.size() % 3 - 1) * 0.6F));
         pop.impulse(var5 ? 13.0F : 9.0F);
         if (health <= 0.0F) {
            fall(var2, var7, var8);
         }
      }
   }

   private static float weaponDamage(class_1657 var0) {
      class_1799 var1 = var0.method_6047();
      double var2 = ((class_9285)var1.method_58695(class_9334.field_49636, class_9285.field_49326))
         .method_57481(class_5134.field_23721, var0.method_45326(class_5134.field_23721), class_1304.field_6173);
      var2 = Math.max(var2, var0.method_45325(class_5134.field_23721));
      int var4 = var0.method_73183()
         .method_30349()
         .method_30530(class_7924.field_41265)
         .method_46746(class_1893.field_9118)
         .map(var1x -> class_1890.method_8225(var1x, var1))
         .orElse(0);
      if (var4 > 0) {
         var2 += 0.5 * var4 + 0.5;
      }

      return (float)var2;
   }

   private static void fall(a var0, class_243 var1, class_638 var2) {
      if (dev.uwuclient.eb.y.TARGET_ESP.enabled()) {
         h.previewKill();
      }

      marked = false;
      if (dev.uwuclient.eb.y.HIT_SPLASH.enabled()) {
         w.previewKill(var0, var1);
      }

      if (dev.uwuclient.eb.y.RIPPLE.enabled()) {
         q.previewKill(var0);
      }

      dissolved = dev.uwuclient.eb.y.AFTERGLOW.enabled() && x.preview(var0);
      if (!dissolved) {
         var0.method_6033(0.0F);
      }

      var2.method_8486(var0.method_23317(), var0.method_23318(), var0.method_23321(), class_3417.field_14904, class_3419.field_15248, 0.8F, 1.0F, false);
      deadFor = 0.0F;
      backAfter = dissolved ? x.previewLength() : 1.8F;
   }

   private static void standUp(a var0) {
      deadFor = -1.0F;
      health = 20.0F;
      var0.method_6033(20.0F);
      var0.field_6213 = 0;
      var0.field_6235 = 0;
      appear.snap(0.6F).target(1.0F);
      if (!dissolved && var0.method_73183() instanceof class_638 var1) {
         var1.method_8406(class_2398.field_11203, var0.method_23317(), var0.method_23318() + 0.2, var0.method_23321(), 0.0, 0.03, 0.0);
      }

      dissolved = false;
      mark();
   }

   public static void render() {
      a var0 = dummy;
      class_310 var1 = class_310.method_1551();
      class_746 var2 = var1.field_1724;
      if (var0 != null) {
         if (var2 != null && !var0.method_31481() && var0.method_73183() == var1.field_1687 && !var2.method_29504() && !(var2.method_5858(var0) > 2304.0)) {
            t var3 = t.get();
            float var4 = Math.min(0.1F, var3.delta());
            time += var4;
            if (deadFor >= 0.0F) {
               deadFor += var4;
               if (deadFor >= backAfter) {
                  standUp(var0);
               }
            } else if (time - lastHit > 2.5F && health < 20.0F) {
               health = Math.min(20.0F, health + var4 * 12.0F);
               var0.method_6033(health);
            }

            mark();
            float var5 = (float)(
                  class_3532.method_15349(var2.method_23321() - var0.method_23321(), var2.method_23317() - var0.method_23317()) * 180.0F / (float)Math.PI
               )
               - 90.0F;
            float var6 = var0.method_36454() + class_3532.method_15393(var5 - var0.method_36454()) * (1.0F - (float)Math.exp(-var4 * 6.0F));
            float var7 = (time - pushAt) / 0.45F;
            double var8 = var7 >= 1.0F
               ? 0.0
               : Math.sin(Math.min(1.0F, var7 * 2.2F) * Math.PI / 2.0) * (1.0F - s.CUBIC_OUT.apply(Math.max(0.0F, (var7 - 0.3F) / 0.7F)));
            double var10 = home.field_1352 + pushX * var8;
            double var12 = home.field_1350 + pushZ * var8;
            var0.method_5814(var10, home.field_1351, var12);
            var0.field_6014 = var0.field_6038 = var10;
            var0.field_6036 = var0.field_5971 = home.field_1351;
            var0.field_5969 = var0.field_5989 = var12;
            var0.method_36456(var6);
            var0.field_5982 = var6;
            var0.method_5847(var6);
            var0.field_6259 = var6;
            var0.method_5636(var6);
            var0.field_6220 = var6;
            bar = bar + (health - bar) * (1.0F - (float)Math.exp(-var4 * 16.0F));
            trail = trail + (bar - trail) * (1.0F - (float)Math.exp(-var4 * (trail > bar + 0.05F ? 2.5F : 30.0F)));
            float var14 = appear.update(dev.uwuclient.ex.t.MENU.dt(var4));
            float var15 = pop.update(var4);
            dev.uwuclient.er.w var16 = var3.hudCanvas();
            class_243 var17 = var0.method_30950(l.partialTick());
            float[] var18 = new float[2];
            float var19 = Math.max(1.0F, l.distance(var17.field_1352, var17.field_1351 + 1.0, var17.field_1350));
            float var20 = class_3532.method_15363(4.2F / var19, 0.55F, 1.1F) * (0.85F + 0.15F * var14);
            if (l.project(var17.field_1352, var17.field_1351 + var0.method_17682() + 0.32, var17.field_1350, var16.width(), var16.height(), var18)) {
               float var21 = deadFor >= 0.0F ? Math.min(1.0F, deadFor / 0.3F) * Math.min(1.0F, Math.max(0.0F, backAfter - deadFor) / 0.4F) : 0.0F;
               var16.pushAlpha(var14 * (1.0F - 0.55F * var21));
               var16.push();
               var16.translate(var18[0], Math.max(var18[1], 16.0F + 92.0F * var20));
               var16.scale(var20 * (1.0F + 0.025F * var15));
               card(var16);
               var16.pop();
               var16.popAlpha();
            }

            float[] var38 = new float[2];
            Iterator var22 = hits.iterator();

            while (var22.hasNext()) {
               d.y var23 = (d.y)var22.next();
               float var24 = (time - var23.at) / 0.95F;
               if (var24 >= 1.0F) {
                  var22.remove();
               } else {
                  double var25 = 0.35 + 0.6 * s.CUBIC_OUT.apply(var24);
                  double var27 = var23.side * 0.45;
                  double var29 = Math.cos(Math.toRadians(var6)) * var27;
                  double var31 = Math.sin(Math.toRadians(var6)) * var27;
                  if (l.project(var17.field_1352 + var29, var17.field_1351 + 1.25 + var25, var17.field_1350 + var31, var16.width(), var16.height(), var38)) {
                     float var33 = Math.min(1.0F, var24 / 0.08F) * (1.0F - s.CUBIC_OUT.apply(Math.max(0.0F, (var24 - 0.55F) / 0.45F)));
                     float var34 = (var23.crit ? 22 : 17)
                        * class_3532.method_15363(var20 * 1.1F, 0.75F, 1.15F)
                        * (1.0F + 0.35F * (1.0F - Math.min(1.0F, var24 / 0.18F)));
                     int var35 = dev.uwuclient.packages.client.e7.x.accent();
                     int var36 = var23.crit ? dev.uwuclient.er.v.lerp(var35, -1, 0.45F) : -1;
                     var16.pushAlpha(var33);
                     if (var23.crit) {
                        float var37 = var16.textWidth(dev.uwuclient.er.o.y.BOLD, var23.text, var34) + var34;
                        var16.glow(
                           var38[0] - var37 / 2.0F,
                           var38[1] - var34 * 0.5F,
                           var37,
                           var34,
                           var34 * 0.5F,
                           var34 * 0.9F,
                           dev.uwuclient.er.v.withAlpha(var35, 0.35F)
                        );
                     }

                     var16.text(
                        dev.uwuclient.er.o.y.BOLD, var23.text, var38[0] + 1.0F, var38[1] + 1.5F, var34, -1728053248, b.CENTER, dev.uwuclient.er.o.z.MIDDLE
                     );
                     var16.text(dev.uwuclient.er.o.y.BOLD, var23.text, var38[0], var38[1], var34, var36, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
                     if (var23.crit) {
                        float var39 = var38[1] - var34 * 0.92F;
                        var16.text(
                           dev.uwuclient.er.o.y.BOLD,
                           "CRIT",
                           var38[0] + 0.8F,
                           var39 + 1.2F,
                           var34 * 0.5F,
                           -1728053248,
                           b.CENTER,
                           dev.uwuclient.er.o.z.MIDDLE,
                           0.14F
                        );
                        var16.text(
                           dev.uwuclient.er.o.y.BOLD,
                           "CRIT",
                           var38[0],
                           var39,
                           var34 * 0.5F,
                           dev.uwuclient.er.v.lerp(var35, -1, 0.7F),
                           b.CENTER,
                           dev.uwuclient.er.o.z.MIDDLE,
                           0.14F
                        );
                     }

                     var16.popAlpha();
                  }
               }
            }
         } else {
            remove();
         }
      }
   }

   private static void card(dev.uwuclient.er.w var0) {
      int var1 = dev.uwuclient.packages.client.e7.x.accent();
      ArrayList<v> var2 = new ArrayList(4);

      for (v var6 : effects()) {
         if (var6.enabled() && dev.uwuclient.eb.y.all().contains(var6)) {
            var2.add(var6);
         }
      }

      float var21 = 49.0F + var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Training dummy", 12.5F) + 64.0F;
      if (var2.isEmpty()) {
         var21 = Math.max(var21, var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, "Switch a hit effect on to see it here", 9.5F) + 24.0F);
      } else {
         float var23 = 20.0F;

         for (v var27 : var2) {
            var23 += var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var27.name(), 9.0F) + 14.0F + 4.0F;
         }

         var21 = Math.max(var21, var23);
      }

      float var24 = Math.max(272.0F, var21);
      float var26 = 78.0F;
      float var28 = -var24 / 2.0F;
      float var7 = -var26 - 10.0F;
      var0.shadow(var28, var7 + 4.0F, var24, var26, 16.0F, 20.0F, 1426063360);
      var0.glass(var28, var7, var24, var26, 16.0F, dev.uwuclient.e7.w.GLASS_TINT);
      var0.roundRectOutline(var28, var7, var24, var26, 16.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var1, 0.4F));
      var0.roundRectGradient(
         var28 + 12.0F, var7 + 12.0F, 28.0F, 28.0F, 9.0F, 135.0F, dev.uwuclient.er.v.lerp(var1, -1, 0.1F), dev.uwuclient.er.v.lerp(var1, -16053995, 0.5F)
      );
      var0.icon("dumbbell", var28 + 26.0F, var7 + 26.0F, 14.0F, -1);
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD, "Training dummy", var28 + 49.0F, var7 + 20.0F, 12.5F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      String var8 = deadFor >= 0.0F ? "Coming back..." : (health < 20.0F && time - lastHit > 2.5F ? "Healing" : "Hit it to see your effects");
      var0.text(dev.uwuclient.er.o.y.REGULAR, var8, var28 + 49.0F, var7 + 34.0F, 10.0F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      float var9 = deadFor >= 0.0F ? 0.0F : Math.max(0.0F, bar - 0.05F);
      String var10 = String.format(Locale.ROOT, "%.0f", Math.ceil(var9));
      var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var10, var28 + var24 - 14.0F, var7 + 20.0F, 12.5F, dev.uwuclient.e7.w.TEXT, b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      var0.icon("heart", var28 + var24 - 14.0F - var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var10, 12.5F) - 10.0F, var7 + 20.0F, 10.0F, -34160);
      float var11 = var28 + 12.0F;
      float var12 = var7 + 49.0F;
      float var13 = var24 - 24.0F;
      float var14 = 5.0F;
      var0.roundRect(var11, var12, var13, var14, var14 / 2.0F, 654311423);
      var0.roundRect(var11, var12, var13 * class_3532.method_15363(trail / 20.0F, 0.0F, 1.0F), var14, var14 / 2.0F, -1711276033);
      var0.roundRectGradient(
         var11, var12, var13 * class_3532.method_15363(bar / 20.0F, 0.0F, 1.0F), var14, var14 / 2.0F, 0.0F, dev.uwuclient.er.v.lerp(var1, -1, 0.25F), var1
      );
      float var15 = var28 + 12.0F;
      float var16 = var7 + 66.0F;
      if (var2.isEmpty()) {
         var0.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "Switch a hit effect on to see it here",
            var15,
            var16,
            9.5F,
            dev.uwuclient.e7.w.TEXT_3,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         for (v var18 : var2) {
            String var19 = var18.name();
            float var20 = var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var19, 9.0F) + 14.0F;
            var0.roundRect(var15, var16 - 7.0F, var20, 14.0F, 7.0F, dev.uwuclient.er.v.withAlpha(var1, 0.16F));
            var0.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var19,
               var15 + var20 / 2.0F,
               var16,
               9.0F,
               dev.uwuclient.er.v.lerp(var1, -1, 0.6F),
               b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var15 += var20 + 4.0F;
         }
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0].trim();
      switch (var3) {
         case "place":
            place();
            break;
         case "hit":
            if (var2.field_1724 != null) {
               hit(var2.field_1724, var1.length > 1 && var1[1].equals("crit"));
            }
            break;
         case "remove":
            remove();
      }
   }

private record y(String text, boolean crit, float at, float side) {
}
}