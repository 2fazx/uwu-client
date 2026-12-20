package dev.uwuclient.oh;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_364;
import net.minecraft.class_437;
import net.minecraft.class_442;

public final class h {
   private static final float CONTROL = 20.0F;
   private static final float MARGIN = 8.0F;
   private static class_437 lastScreen;
   private static double shownAt;
   private static final dev.uwuclient.ex.z logoIn = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z growHover = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z sceneHover = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z growPress = dev.uwuclient.ex.z.snappy(0.0F);
   private static final dev.uwuclient.ex.z scenePress = dev.uwuclient.ex.z.snappy(0.0F);
   private static final dev.uwuclient.ex.z popover = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z splashIn = dev.uwuclient.ex.z.bouncy(0.0F);
   private static final Map<String, dev.uwuclient.ex.z> CHIPS = new HashMap<>();
   private static boolean popoverOpen;
   private static float[] growRect = new float[4];
   private static float[] sceneRect = new float[4];
   private static float[] popoverRect = new float[4];
   private static final Map<String, float[]> CHIP_RECTS = new HashMap<>();
   private static String hovered;
   private static String lastHovered;
   private static float spin;
   private static float landed = 10.0F;
   private static final String[][] TIMES = new String[][]{
      {"Morning", "sunrise"}, {"Day", "sun"}, {"Sunset", "sunset"}, {"Night", "moon-star"}, {"Real time", "clock"}
   };
   private static final String[][] TREES = new String[][]{
      {"Oak", "tree-deciduous"}, {"Birch", "trees"}, {"Cherry", "flower-2"}, {"Spruce", "tree-pine"}, {"Mixed", "shuffle"}
   };
   private static final String[][] CAMERAS = new String[][]{{"Orbit", "rotate-3d"}, {"Drift", "wind"}, {"Still", "pause"}};

   private h() {
   }

   public static float[] logoSlot(class_437 var0) {
      float var1 = var0.field_22790 / 4.0F + 48.0F;
      float var2 = var0.field_22789 / 2.0F;

      for (class_364 var4 : var0.method_25396()) {
         if (var4 instanceof class_339 var5
            && var5.field_22764
            && var5.method_46426() < var2
            && var5.method_46426() + var5.method_25368() > var2
            && var5.method_46427() < var0.field_22790 * 0.8F
            && var5.method_46427() > var0.field_22790 * 0.1F) {
            var1 = Math.min(var1, (float)var5.method_46427());
         }
      }

      float var8 = Math.max(6.0F, var0.field_22790 * 0.035F);
      float var9 = var1 - var8 - 17.0F;
      float var10 = Math.max(28.0F, Math.min(var9, Math.min(80.0F, var0.field_22790 * 0.3F)));
      float var6 = var10 / 1.305F;
      float var7 = var8 + Math.max(0.0F, (var9 - var10) * 0.5F);
      return new float[]{var2, var7, var6};
   }

   public static void render(class_442 var0, class_2561 var1) {
      class_310 var2 = class_310.method_1551();
      int var3 = (int)var2.field_1729.method_68879(var2.method_22683());
      int var4 = (int)var2.field_1729.method_68883(var2.method_22683());
      dev.uwuclient.er.w var5 = t.get().menuCanvas();
      float var6 = t.get().delta();
      float var7 = t.get().time();
      if (var0 != lastScreen) {
         lastScreen = var0;
         shownAt = System.nanoTime() / 1.0E9;
         popoverOpen = false;
         popover.snap(0.0F);
         logoIn.snap(p.ownsLogo() ? 1.0F : 0.0F);
         splashIn.snap(0.0F);
      }

      float var8 = (float)(System.nanoTime() / 1.0E9 - shownAt);
      hovered = null;
      float var9 = p.sinceLanding();
      if (!Float.isNaN(var9)) {
         landed = var9;
      } else if (landed < 10.0F) {
         landed = Math.min(10.0F, landed + Math.min(var6, 0.05F));
      }

      float[] var10 = logoSlot(var0);
      if (!p.ownsLogo()) {
         float var11 = logoIn.target(1.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
         float var12 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.min(1.0F, var11));
         float var13 = landed >= 0.0F && landed < 1.2F ? 1.0F - landed / 1.2F : 0.0F;
         if (var13 > 0.0F) {
            var5.glowCircle(
               var10[0],
               var10[1] + var10[2] * 0.55F,
               var10[2] * 0.4F,
               var10[2] * (0.9F + 0.5F * (1.0F - var13)),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.28F * var13 * var13)
            );
         }

         float var14 = landed < 0.0F ? 0.0F : smooth(landed / 0.15F) * (1.0F - smooth((landed - 0.75F) / 0.45F));
         g.draw(
            var5,
            var10[0],
            var10[1] - (1.0F - var12) * 6.0F,
            var10[2],
            Math.min(1.0F, var11 * 1.2F),
            1.0F,
            0.0F,
            0.85F,
            var7,
            1.0F,
            g.sweepAt(smooth(landed / 1.1F)),
            var14 * 0.9F,
            var13 * var13
         );
         splash(var5, var0, var1, var10, var7, var6);
      }

      float var15 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (x.shown() - 0.25F) / 0.5F)));
      if (var15 > 0.003F) {
         dev.uwuclient.er.w var16 = t.get().canvas();
         var16.push();
         var16.scale(t.get().fromGui(1.0));
         controls(var16, var0, var3, var4, var6, var7, var15);
         popover(var16, var0, var3, var4, var6);
         var16.pop();
      }

      if (hovered != null && !hovered.equals(lastHovered)) {
         B0.m37(dev.uwuclient.or.h.HOVER);
      }

      lastHovered = hovered;
   }

   private static void splash(dev.uwuclient.er.w var0, class_437 var1, class_2561 var2, float[] var3, float var4, float var5) {
      if (var2 != null && y.HOME.splash.enabled() && !(Boolean)class_310.method_1551().field_1690.method_54581().method_41753()) {
         String var6 = var2.getString();
         if (!var6.isEmpty() && x.supported(dev.uwuclient.er.o.y.BOLD, var6)) {
            if (!(landed < 0.12F)) {
               float var7 = Math.max(0.0F, splashIn.target(1.0F).update(dev.uwuclient.ex.t.MENU.dt(var5)));
               float var8 = g.markWidth(var3[2]);
               float var9 = var3[0] + var8 * 0.45F;
               float var10 = var3[1] + var3[2] * 0.92F;
               float var11 = dev.uwuclient.ex.t.reduced() ? 1.0F : 1.0F + 0.045F * (float)Math.abs(Math.sin(var4 * Math.PI));
               float var12 = 7.6F;
               float var13 = var0.textWidth(dev.uwuclient.er.o.y.BOLD, var6, var12);
               float var14 = Math.max(40.0F, var1.field_22789 - var9 - 12.0F);
               if (var13 > var14) {
                  var12 *= var14 / var13;
               }

               var0.push();
               var0.translate(var9, var10);
               var0.rotate(-0.28F);
               var0.scale(var11 * var7);
               B0.m35();
               var0.textGlow(
                  dev.uwuclient.er.o.y.BOLD, var6, 0.0F, 0.0F, var12, -1944449531, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.0F, 1.2F, 4.0F
               );
               var0.text(dev.uwuclient.er.o.y.BOLD, var6, 0.0F, 0.0F, var12, -7558, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.01F);
               B0.m36();
               var0.pop();
            }
         }
      }
   }

   private static void controls(dev.uwuclient.er.w var0, class_437 var1, int var2, int var3, float var4, float var5, float var6) {
      c var7 = c.get();
      boolean var8 = var7.growing();
      float var9 = var1.field_22789 - 8.0F;
      float var10 = var1.field_22790 - 14 - 20.0F;
      float var11 = 20.0F + labelRoom(var0, "Grow trees") * growHover.value();
      float var12 = var9 - var11;
      boolean var13 = inside(var2, var3, var12, var10, var11, 20.0F) && !popoverOpen;
      growHover.target(var13 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
      growPress.target(var13 && class_310.method_1551().field_1729.method_1608() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var4));
      growRect = new float[]{var12, var10, var11, 20.0F};
      float var14 = 20.0F + labelRoom(var0, "Scene") * sceneHover.value();
      float var15 = var12 - 6.0F - var14;
      boolean var16 = inside(var2, var3, var15, var10, var14, 20.0F);
      sceneHover.target(!var16 && !popoverOpen ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var4));
      scenePress.target(var16 && class_310.method_1551().field_1729.method_1608() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var4));
      sceneRect = new float[]{var15, var10, var14, 20.0F};
      if (var13) {
         hovered = "grow";
      } else if (var16) {
         hovered = "scene";
      }

      var0.pushAlpha(var6);
      spin = var8 ? spin + var4 * 2.4F : spin * Math.max(0.0F, 1.0F - var4 * 8.0F);
      control(
         var0,
         growRect,
         "sprout",
         "Grow trees",
         growHover.value(),
         growPress.value(),
         var8 ? (float)Math.sin(spin) * 0.18F : 0.0F,
         var8 ? var7.growProgress() : -1.0F
      );
      control(var0, sceneRect, "sliders-horizontal", "Scene", sceneHover.value(), scenePress.value(), 0.0F, -1.0F);
      var0.popAlpha();
   }

   private static float labelRoom(dev.uwuclient.er.w var0, String var1) {
      return var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var1, 7.6F) + 9.0F;
   }

   private static void control(dev.uwuclient.er.w var0, float[] var1, String var2, String var3, float var4, float var5, float var6, float var7) {
      float var8 = var1[0];
      float var9 = var1[1];
      float var10 = var1[2];
      float var11 = var1[3];
      var0.push();
      if (var5 > 0.001F) {
         var0.scaleAround(1.0F - 0.06F * var5, var8 + var10 / 2.0F, var9 + var11 / 2.0F);
      }

      x.glassPill(var0, var8, var9, var10, var11, var11 / 2.0F, var4, 0.0F, false);
      var0.snowLedge(var3, var8, var9, var10, var11, var11 / 2.0F);
      if (var7 >= 0.0F) {
         var0.arc(
            var8 + var10 - var11 / 2.0F,
            var9 + var11 / 2.0F,
            var11 / 2.0F - 1.6F,
            1.4F,
            -90.0F,
            360.0F * Math.min(1.0F, var7),
            dev.uwuclient.e7.w.PURPLE,
            dev.uwuclient.e7.w.PINK,
            true
         );
      }

      float var12 = var8 + var10 - var11 / 2.0F;
      float var13 = var9 + var11 / 2.0F;
      var0.push();
      var0.rotateAround(var6, var12, var13 + 4.0F);
      var0.icon(var2, var12, var13, 10.5F, dev.uwuclient.er.v.lerp(B0.m32(-1580553), -1, var4));
      var0.pop();
      if (var4 > 0.02F) {
         var0.pushClip(var8, var9, var10 - var11 + 4.0F, var11, var11 / 2.0F);
         var0.pushAlpha(Math.min(1.0F, var4 * 1.4F));
         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var3, var8 + 9.0F, var9 + var11 / 2.0F, 7.6F, -1, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         var0.popAlpha();
         var0.popClip();
      }

      var0.pop();
   }

   private static void popover(dev.uwuclient.er.w var0, class_437 var1, int var2, int var3, float var4) {
      float var5 = popover.target(popoverOpen ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var4));
      CHIP_RECTS.clear();
      if (var5 < 0.003F) {
         popoverRect = new float[4];
      } else {
         float var6 = 178.0F;
         float var7 = 10.0F;
         float var8 = 44.0F;
         float var9 = var7 * 2.0F + var8 * 3.0F - 8.0F;
         float var10 = var1.field_22789 - 8.0F - var6;
         float var11 = Math.max(4.0F, sceneRect[1] - 8.0F - var9);
         popoverRect = new float[]{var10, var11, var6, var9};
         float var12 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.min(1.0F, var5));
         var0.push();
         float var13 = sceneRect[0] + sceneRect[2] / 2.0F;
         float var14 = sceneRect[1];
         var0.translate(var13, var14);
         var0.scale(0.9F + 0.1F * var12);
         var0.translate(-var13, -var14 + (1.0F - var12) * 6.0F);
         var0.pushAlpha(Math.min(1.0F, var5 * 1.3F));
         var0.shadow(var10, var11 + 4.0F, var6, var9, 12.0F, 26.0F, B0.m32(1711604496));
         var0.glow(var10, var11, var6, var9, 12.0F, 22.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.14F));
         var0.glass(var10, var11, var6, var9, 12.0F, B0.m32(-1205725112), 1.0F, 0.45F, 0.016F);
         var0.roundRectCorners(var10, var11, var6, var9, 12.0F, 385875967, 218103807, 16777215, 50331647);
         var0.roundRectOutlineGradient(var10, var11, var6, var9, 12.0F, 1.0F, 90.0F, 1090519039, 218103807);
         z var15 = y.HOME;
         float var16 = var11 + var7;
         section(var0, "Time of day", var15.time, TIMES, var10 + var7, var16, var6 - var7 * 2.0F, var2, var3, var4, var5 > 0.6F);
         section(var0, "Trees", var15.trees, TREES, var10 + var7, var16 + var8, var6 - var7 * 2.0F, var2, var3, var4, var5 > 0.6F);
         section(var0, "Camera", var15.camera, CAMERAS, var10 + var7, var16 + var8 * 2.0F, var6 - var7 * 2.0F, var2, var3, var4, var5 > 0.6F);
         var0.popAlpha();
         var0.pop();
      }
   }

   private static void section(
      dev.uwuclient.er.w var0,
      String var1,
      dev.uwuclient.eb.k.y var2,
      String[][] var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      float var9,
      boolean var10
   ) {
      String var11 = B0.m130(var1).toString().toUpperCase(Locale.ROOT);
      var0.text(
         dev.uwuclient.er.o.y.SEMIBOLD, var11, var4 + 1.0F, var5 + 4.0F, 6.3F, B0.m32(-6647112), dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE, 0.12F
      );
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var2.get(),
         var4 + var6 - 1.0F,
         var5 + 4.0F,
         7.0F,
         B0.m32(-1185793),
         dev.uwuclient.er.o.b.RIGHT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var12 = var5 + 11.0F;
      float var13 = 22.0F;
      var0.roundRect(var4, var12, var6, var13, var13 / 2.0F, 352321535);
      float var14 = var6 / var3.length;

      for (int var15 = 0; var15 < var3.length; var15++) {
         String var16 = var3[var15][0];
         String var17 = var2.id() + ":" + var16;
         float var18 = var4 + var15 * var14;
         boolean var19 = var10 && inside(var7, var8, var18, var12, var14, var13);
         if (var19) {
            hovered = var17;
         }

         dev.uwuclient.ex.z var20 = CHIPS.computeIfAbsent(var17, var0x -> dev.uwuclient.ex.z.smooth(0.0F));
         dev.uwuclient.ex.z var21 = CHIPS.computeIfAbsent(var17 + "#on", var2x -> dev.uwuclient.ex.z.smooth(var2.is(var16) ? 1.0F : 0.0F));
         float var22 = var20.target(var19 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var9));
         float var23 = var21.target(var2.is(var16) ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var9));
         float var24 = 2.0F;
         if (var23 > 0.01F) {
            var0.pushAlpha(var23);
            var0.glow(
               var18 + var24,
               var12 + var24,
               var14 - var24 * 2.0F,
               var13 - var24 * 2.0F,
               (var13 - var24 * 2.0F) / 2.0F,
               10.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F)
            );
            var0.roundRectGradient(
               var18 + var24,
               var12 + var24,
               var14 - var24 * 2.0F,
               var13 - var24 * 2.0F,
               (var13 - var24 * 2.0F) / 2.0F,
               0.0F,
               dev.uwuclient.e7.w.INDIGO,
               dev.uwuclient.e7.w.MAGENTA
            );
            var0.roundRectCorners(
               var18 + var24,
               var12 + var24,
               var14 - var24 * 2.0F,
               var13 - var24 * 2.0F,
               (var13 - var24 * 2.0F) / 2.0F,
               822083583,
               486539263,
               16777215,
               16777215
            );
            var0.popAlpha();
         }

         if (var22 > 0.01F && var23 < 0.99F) {
            var0.roundRect(
               var18 + var24,
               var12 + var24,
               var14 - var24 * 2.0F,
               var13 - var24 * 2.0F,
               (var13 - var24 * 2.0F) / 2.0F,
               dev.uwuclient.er.v.withAlpha(-1, 0.09F * var22)
            );
         }

         var0.icon(
            var3[var15][1],
            var18 + var14 / 2.0F,
            var12 + var13 / 2.0F,
            10.5F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(B0.m32(-5199668), -1, var22), -1, var23)
         );
         CHIP_RECTS.put(var17, new float[]{var18, var12, var14, var13});
      }
   }

   public static boolean mouseClicked(double var0, double var2, int var4) {
      if (var4 != 0) {
         return popoverOpen && inside((float)var0, (float)var2, popoverRect);
      } else {
         float var5 = (float)var0;
         float var6 = (float)var2;
         if (popoverOpen) {
            for (Entry var8 : CHIP_RECTS.entrySet()) {
               if (inside(var5, var6, (float[])var8.getValue())) {
                  choose((String)var8.getKey());
                  return true;
               }
            }

            if (inside(var5, var6, popoverRect)) {
               return true;
            }

            if (!inside(var5, var6, sceneRect)) {
               closePopover();
               return true;
            }
         }

         if (inside(var5, var6, growRect)) {
            c.get().regrow();
            growPress.impulse(6.0F);
            B0.m37(dev.uwuclient.or.h.SELECT);
            return true;
         } else if (inside(var5, var6, sceneRect)) {
            if (popoverOpen) {
               closePopover();
            } else {
               popoverOpen = true;
               B0.m37(dev.uwuclient.or.h.EXPAND);
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public static int maskPointer(int var0) {
      class_310 var1 = class_310.method_1551();
      float var2 = (float)var1.field_1729.method_68879(var1.method_22683());
      float var3 = (float)var1.field_1729.method_68883(var1.method_22683());
      return !inside(var2, var3, growRect) && !inside(var2, var3, sceneRect) && (!popoverOpen || !inside(var2, var3, popoverRect)) ? var0 : -10000;
   }

   static void devPopover() {
      popoverOpen = !popoverOpen;
   }

   public static boolean allowKey(int var0) {
      if (var0 == 256 && popoverOpen) {
         closePopover();
         return false;
      } else {
         return true;
      }
   }

   private static void closePopover() {
      popoverOpen = false;
      B0.m37(dev.uwuclient.or.h.COLLAPSE);
      dev.uwuclient.e5.p.save();
   }

   private static void choose(String var0) {
      String[] var1 = var0.split(":", 2);
      z var2 = y.HOME;
      String var4 = var1[0];

      dev.uwuclient.eb.k.y var3 = switch (var4) {
         case "time" -> var2.time;
         case "trees" -> var2.trees;
         default -> var2.camera;
      };
      if (!var3.is(var1[1])) {
         var3.set(var1[1]);
         B0.m37(dev.uwuclient.or.h.TAB);
      }
   }

   private static boolean inside(float var0, float var1, float[] var2) {
      return inside(var0, var1, var2[0], var2[1], var2[2], var2[3]);
   }

   private static boolean inside(float var0, float var1, float var2, float var3, float var4, float var5) {
      return var4 > 0.0F && var0 >= var2 && var1 >= var3 && var0 < var2 + var4 && var1 < var3 + var5;
   }

   private static float smooth(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
}
