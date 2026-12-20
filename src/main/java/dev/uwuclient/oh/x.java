package dev.uwuclient.oh;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.o.q;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_339;
import net.minecraft.class_350;
import net.minecraft.class_4280;
import net.minecraft.class_437;
import net.minecraft.class_8021;
import org.joml.Matrix3x2fStack;

public final class x {
   private static final Map<Object, x.c> STATES = new WeakHashMap<>();
   private static final ArrayDeque<x.h> WIDGETS = new ArrayDeque<>();
   private static final ArrayDeque<float[]> SCISSORS = new ArrayDeque<>();
   private static class_437 screen;
   private static class_437 lastScreen;
   private static class_332 graphics;
   private static int mouseX;
   private static int mouseY;
   private static double openedAt;
   private static float introDelay;
   private static Object lastHovered;
   private static Object hoveredNow;
   private static Object trackOwner;
   private static float trackX;
   private static float trackY;
   private static float trackW;
   private static float trackH;
   static final float SATURATION = 0.45F;

   private x() {
   }

   public static boolean skins(class_437 var0) {
      if (var0 != null && y.HOME.menus.enabled() && class_310.method_1551().field_1687 == null) {
         String var1 = var0.getClass().getName();
         return var1.startsWith("net.minecraft.") || var1.startsWith("com.mojang.realmsclient.");
      } else {
         return false;
      }
   }

   public static boolean active() {
      return screen != null;
   }

   public static void begin(class_437 var0, class_332 var1, int var2, int var3) {
      WIDGETS.clear();
      SCISSORS.clear();
      hoveredNow = null;
      if (!skins(var0)) {
         screen = null;
      } else {
         float var4 = p.screenClock();
         if (!Float.isNaN(var4)) {
            lastScreen = var0;
            openedAt = now() - var4;
            introDelay = 0.0F;
         } else if (var0 != lastScreen) {
            lastScreen = var0;
            openedAt = now();
            introDelay = 0.0F;
         }

         screen = var0;
         graphics = var1;
         mouseX = var2;
         mouseY = var3;
      }
   }

   public static void end(class_437 var0) {
      if (screen != null) {
         if (hoveredNow != null && hoveredNow != lastHovered) {
            B0.m37(dev.uwuclient.or.h.HOVER);
         }

         lastHovered = hoveredNow;
      }

      screen = null;
      graphics = null;
      WIDGETS.clear();
      SCISSORS.clear();
   }

   static float shown() {
      return (float)(now() - openedAt) - introDelay;
   }

   static void replayEntrance(float var0) {
      openedAt = now();
      introDelay = var0;
   }

   private static double now() {
      return System.nanoTime() / 1.0E9;
   }

   private static dev.uwuclient.er.w canvas() {
      return t.get().menuCanvas();
   }

   private static float dt() {
      return t.get().delta();
   }

   public static void widgetBegin(class_339 var0, class_332 var1) {
      if (screen != null) {
         float var2 = entrance(var0.method_46427());
         float var3 = (1.0F - var2) * 7.0F;
         boolean var4 = var3 > 0.01F;
         if (var4) {
            var1.method_51448().pushMatrix();
            var1.method_51448().translate(0.0F, var3);
         }

         float var5 = var0.method_75798();
         var0.method_25350(var5 * var2);
         WIDGETS.push(new x.h(var0, var3, var5, var4));
      }
   }

   public static void widgetEnd(class_339 var0, class_332 var1) {
      if (screen != null && !WIDGETS.isEmpty() && WIDGETS.peek().widget == var0) {
         x.h var2 = WIDGETS.pop();
         var0.method_25350(var2.alpha);
         if (var2.pushed) {
            var1.method_51448().popMatrix();
         }
      }
   }

   private static float entrance(float var0) {
      if (dev.uwuclient.ex.t.reduced()) {
         return Math.min(1.0F, Math.max(0.0F, shown() / 0.2F));
      } else {
         class_437 var1 = screen;
         float var2 = var1 != null ? Math.max(1, var1.field_22790) : 240.0F;
         float var3 = 0.02F + Math.max(0.0F, Math.min(1.0F, var0 / var2)) * dev.uwuclient.ex.t.stagger(0.26F);
         float var4 = (shown() - var3) * dev.uwuclient.ex.t.MENU.speed() / 0.46F;
         return dev.uwuclient.ex.s.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, var4)));
      }
   }

   private static class_339 current() {
      x.h var0 = WIDGETS.peek();
      return var0 == null ? null : var0.widget;
   }

   private static x.c state(Object var0) {
      return STATES.computeIfAbsent(var0, var0x -> new x.c());
   }

   public static void scissor(class_332 var0, int var1, int var2, int var3, int var4) {
      if (screen != null) {
         Matrix3x2fStack var5 = var0.method_51448();
         float var6 = var5.m00() * var1 + var5.m10() * var2 + var5.m20();
         float var7 = var5.m01() * var1 + var5.m11() * var2 + var5.m21();
         float var8 = var5.m00() * var3 + var5.m10() * var4 + var5.m20();
         float var9 = var5.m01() * var3 + var5.m11() * var4 + var5.m21();
         float[] var10 = new float[]{Math.min(var6, var8), Math.min(var7, var9), Math.max(var6, var8), Math.max(var7, var9)};
         float[] var11 = SCISSORS.peek();
         if (var11 != null) {
            var10[0] = Math.max(var10[0], var11[0]);
            var10[1] = Math.max(var10[1], var11[1]);
            var10[2] = Math.min(var10[2], var11[2]);
            var10[3] = Math.min(var10[3], var11[3]);
         }

         SCISSORS.push(var10);
      }
   }

   public static void unscissor() {
      if (screen != null && !SCISSORS.isEmpty()) {
         SCISSORS.pop();
      }
   }

   private static void open(dev.uwuclient.er.w var0) {
      float[] var1 = SCISSORS.peek();
      if (var1 != null) {
         var0.pushClip(var1[0], var1[1], var1[2] - var1[0], var1[3] - var1[1]);
      }

      var0.push();
      class_332 var2 = graphics;
      if (var2 != null) {
         Matrix3x2fStack var3 = var2.method_51448();
         var0.translate(var3.m20(), var3.m21());
         if (Math.abs(var3.m00() - 1.0F) > 1.0E-4F || Math.abs(var3.m11() - 1.0F) > 1.0E-4F) {
            var0.scale(var3.m00(), var3.m11());
         }
      }
   }

   private static void close(dev.uwuclient.er.w var0) {
      var0.pop();
      if (SCISSORS.peek() != null) {
         var0.popClip();
      }
   }

   public static boolean sprite(class_2960 var0, int var1, int var2, int var3, int var4, int var5) {
      if (screen != null && "minecraft".equals(var0.method_12836())) {
         String var6 = var0.method_12832();
         float var7 = (var5 >>> 24) / 255.0F;
         dev.uwuclient.er.w var8 = canvas();
         switch (var6) {
            case "widget/button":
            case "widget/button_highlighted":
            case "widget/button_disabled":
               open(var8);
               button(var8, var1, var2, var3, var4, var6.endsWith("_highlighted"), var6.endsWith("_disabled"), var7);
               close(var8);
               break;
            case "widget/text_field":
            case "widget/text_field_highlighted":
               open(var8);
               field(var8, var1, var2, var3, var4, var6.endsWith("_highlighted"), var7);
               close(var8);
               break;
            case "widget/slider":
            case "widget/slider_highlighted":
               open(var8);
               sliderTrack(var8, var1, var2, var3, var4, var6.endsWith("_highlighted"), var7);
               close(var8);
               break;
            case "widget/slider_handle":
            case "widget/slider_handle_highlighted":
               open(var8);
               sliderHandle(var8, var1, var2, var3, var4, var6.endsWith("_highlighted"), var7);
               close(var8);
               break;
            case "widget/checkbox":
            case "widget/checkbox_highlighted":
            case "widget/checkbox_selected":
            case "widget/checkbox_selected_highlighted":
               open(var8);
               checkbox(var8, var1, var2, var3, var4, var6.contains("_selected"), var6.endsWith("_highlighted"), var7);
               close(var8);
               break;
            case "widget/tab":
            case "widget/tab_highlighted":
            case "widget/tab_selected":
            case "widget/tab_selected_highlighted":
               open(var8);
               tab(var8, var1, var2, var3, var4, var6.contains("_selected"), var6.endsWith("_highlighted"), var7);
               close(var8);
               break;
            case "widget/scroller":
               open(var8);
               var8.roundRect(var1 + var3 / 2.0F - 1.5F, var2 + 1, 3.0F, var4 - 2, 1.5F, dev.uwuclient.er.v.withAlpha(B0.m32(-1449217), 0.42F * var7));
               close(var8);
               break;
            case "widget/scroller_background":
               open(var8);
               var8.roundRect(var1 + var3 / 2.0F - 1.5F, var2 + 1, 3.0F, var4 - 2, 1.5F, dev.uwuclient.er.v.withAlpha(-1, 0.07F * var7));
               close(var8);
               break;
            case "icon/language":
               icon(var8, "languages", var1, var2, var3, var4, var7);
               break;
            case "icon/accessibility":
               icon(var8, "accessibility", var1, var2, var3, var4, var7);
               break;
            default:
               return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean texture(class_2960 var0, int var1, int var2, int var3, int var4) {
      if (screen != null && "minecraft".equals(var0.method_12836())) {
         String var5 = var0.method_12832();
         switch (var5) {
            case "textures/gui/menu_background.png":
            case "textures/gui/menu_list_background.png":
            case "textures/gui/inworld_menu_background.png":
            case "textures/gui/inworld_menu_list_background.png":
            case "textures/gui/tab_header_background.png":
               return true;
            case "textures/gui/header_separator.png":
            case "textures/gui/footer_separator.png":
            case "textures/gui/inworld_header_separator.png":
            case "textures/gui/inworld_footer_separator.png":
               dev.uwuclient.er.w var7 = canvas();
               open(var7);
               float var8 = var2 + var4 / 2.0F - 0.5F;
               float var9 = var3 / 2.0F;
               var7.rect(var1, var8, var9, 1.0F, 0);
               var7.roundRectCorners(var1, var8, var9, 1.0F, 0.0F, 16777215, 620756991, 620756991, 16777215);
               var7.roundRectCorners(var1 + var9, var8, var9, 1.0F, 0.0F, 620756991, 16777215, 16777215, 620756991);
               close(var7);
               return true;
            default:
               return false;
         }
      } else {
         return false;
      }
   }

   public static boolean fill(class_332 var0, int var1, int var2, int var3, int var4, int var5) {
      if (screen != null && var5 == -1601138544) {
         var0.method_25296(var1, var2, var3, var4, B0.m32(-1204148104), B0.m32(-1201000806));
         return true;
      } else {
         return false;
      }
   }

   private static void icon(dev.uwuclient.er.w var0, String var1, int var2, int var3, int var4, int var5, float var6) {
      class_339 var7 = current();
      float var8 = var7 != null ? state(var7).hover.value() : 0.0F;
      open(var0);
      var0.icon(
         var1,
         var2 + var4 / 2.0F,
         var3 + var5 / 2.0F,
         Math.min(var4, var5) * 0.86F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(B0.m32(-1580553), -1, var8), var6)
      );
      close(var0);
   }

   private static void button(dev.uwuclient.er.w var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6, float var7) {
      class_339 var8 = current();
      Object var9 = var8 != null ? var8 : new x.a(var1, var2, var3, var4);
      x.c var10 = state(var9);
      boolean var11 = var8 != null ? var8.method_49606() && var8.field_22763 : var5;
      boolean var12 = var8 != null && var8.method_25370() && keyboard();
      if (var6) {
         var11 = false;
      }

      if (var11 && var8 != null) {
         hoveredNow = var8;
      }

      float var13 = dt();
      float var14 = var10.hover.target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var13));
      boolean var15 = var11 && class_310.method_1551().field_1729.method_1608();
      if (var15 && !var10.down) {
         var10.rippleX = mouseX - var1;
         var10.rippleY = mouseY - var2;
         var10.rippleAt = now();
      }

      var10.down = var15;
      float var16 = var10.press.target(var15 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var13));
      float var17 = var10.focus.target(var12 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var13));
      float var18 = Math.min(var4 / 2.0F, 10.0F);
      var0.pushAlpha(var7 * (var6 ? 0.5F : 1.0F));
      if (var16 > 0.001F) {
         var0.scaleAround(1.0F - 0.025F * var16, var1 + var3 / 2.0F, var2 + var4 / 2.0F);
      }

      glassPill(var0, var1, var2, var3, var4, var18, var14, var17, var6);
      ripple(var0, var10, var1, var2, var3, var4, var18);
      if (var8 != null) {
         var0.snowLedge(var8, var1, var2, var3, var4, var18);
      }

      var0.popAlpha();
   }

   static void glassPill(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
      var0.shadow(var1, var2 + 1.5F, var3, var4, var5, 9.0F, B0.m32(1075054642));
      if (var6 > 0.01F) {
         var0.glow(var1, var2, var3, var4, var5, 12.0F + 6.0F * var6, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.3F * var6));
      }

      var0.glass(var1, var2, var3, var4, var5, dev.uwuclient.er.v.lerp(B0.m32(-2058471274), B0.m32(-1805106492), var6), 1.0F, 0.45F, 0.012F);
      var0.roundRectGradient(var1, var2, var3, var4, var5, 0.0F, B0.m32(543837183), B0.m32(449070576));
      if (var6 > 0.01F) {
         var0.pushAlpha(var6);
         var0.roundRectGradient(var1, var2, var3, var4, var5, 0.0F, B0.m32(1029637355), B0.m32(869345781));
         var0.popAlpha();
      }

      var0.roundRectCorners(var1, var2, var3, var4, var5, 754974719, 503316479, 16777215, 83886079);
      int var9 = var8 ? 452984831 : dev.uwuclient.er.v.lerp(1627389951, dev.uwuclient.er.v.withAlpha(B0.m32(-3695617), 0.95F), var6);
      int var10 = var8 ? 150994943 : dev.uwuclient.er.v.lerp(385875967, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.6F), var6);
      var0.roundRectOutlineGradient(var1, var2, var3, var4, var5, 1.0F, 90.0F, var9, var10);
      if (var7 > 0.01F) {
         var0.roundRectOutline(
            var1 - 2.0F, var2 - 2.0F, var3 + 4.0F, var4 + 4.0F, var5 + 2.0F, 1.2F, dev.uwuclient.er.v.withAlpha(B0.m32(-1586945), 0.85F * var7)
         );
      }
   }

   private static void ripple(dev.uwuclient.er.w var0, x.c var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = (float)(now() - var1.rippleAt);
      if (!(var7 < 0.0F) && !(var7 > 0.7F) && !dev.uwuclient.ex.t.reduced()) {
         float var8 = var7 / 0.7F;
         float var9 = 1.0F - (1.0F - var8) * (1.0F - var8) * (1.0F - var8);
         float var10 = 4.0F + Math.max(var4, var5) * 1.1F * var9;
         var0.pushClip(var2, var3, var4, var5, var6);
         var0.circleRadial(
            var2 + var1.rippleX,
            var3 + var1.rippleY,
            var10,
            dev.uwuclient.er.v.withAlpha(B0.m32(-1453313), 0.0F),
            dev.uwuclient.er.v.withAlpha(B0.m32(-1453313), 0.28F * (1.0F - var8))
         );
         var0.popClip();
      }
   }

   private static boolean keyboard() {
      return class_310.method_1551().method_48186().method_48183();
   }

   public static boolean label(class_339 var0, class_2561 var1, int var2) {
      if (screen == null) {
         return false;
      } else {
         String var3 = var1.getString();
         if (!supported(dev.uwuclient.er.o.y.SEMIBOLD, var3)) {
            return false;
         } else {
            dev.uwuclient.er.w var4 = canvas();
            x.c var5 = state(var0);
            float var6 = var5.hover.value();
            float var7 = var0.method_75798();
            boolean var8 = var0.field_22763;
            int var9 = var8 ? dev.uwuclient.er.v.lerp(B0.m32(-286003457), -1, var6) : B0.m32(-5923398);
            float var10 = var0.method_46426();
            float var11 = var0.method_46427();
            float var12 = var0.method_25368();
            float var13 = var0.method_25364();
            open(var4);
            var4.pushAlpha(var7);
            float var14 = var5.press.value();
            if (var14 > 0.001F) {
               var4.scaleAround(1.0F - 0.025F * var14, var10 + var12 / 2.0F, var11 + var13 / 2.0F);
            }

            fitText(var4, dev.uwuclient.er.o.y.SEMIBOLD, var3, var10 + var2, var11, var12 - var2 * 2, var13, Math.min(9.2F, var13 * 0.46F), var9);
            var4.popAlpha();
            close(var4);
            return true;
         }
      }
   }

   static void fitText(dev.uwuclient.er.w var0, q var1, String var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      B0.m35();

      try {
         float var9 = var0.textWidth(var1, var2, var7);
         if (var9 > var5 && var9 > 0.0F) {
            var7 = Math.max(var7 * 0.82F, var7 * var5 / var9);
            var9 = var0.textWidth(var1, var2, var7);
         }

         float var10 = var4 + var6 / 2.0F;
         if (!(var9 <= var5)) {
            float var11 = var9 - var5;
            float var12 = Math.max(3.0F, var11 * 0.5F);
            double var13 = t.get().time() / var12;
            float var15 = (float)(Math.sin(var13 * Math.PI * 2.0) * 0.5 + 0.5);
            var0.pushClip(var3, var4, var5, var6);
            var0.text(var1, var2, var3 - var11 * var15, var10, var7, var8, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
            var0.popClip();
            return;
         }

         var0.text(var1, var2, var3 + var5 / 2.0F, var10, var7, var8, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      } finally {
         B0.m36();
      }
   }

   static boolean supported(q var0, String var1) {
      int var2 = 0;

      while (var2 < var1.length()) {
         int var3 = var1.codePointAt(var2);
         var2 += Character.charCount(var3);
         if (var3 > 32 && !var0.hasGlyph(var3)) {
            return false;
         }
      }

      return true;
   }

   public static boolean link(class_339 var0, class_2561 var1) {
      if (screen == null) {
         return false;
      } else {
         String var2 = var1.getString();
         if (!supported(dev.uwuclient.er.o.y.MEDIUM, var2)) {
            return false;
         } else {
            dev.uwuclient.er.w var3 = canvas();
            x.c var4 = state(var0);
            boolean var5 = var0.method_25367();
            if (var0.method_49606()) {
               hoveredNow = var0;
            }

            float var6 = var4.hover.target(var5 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(dt()));
            float var7 = 7.2F;
            float var8 = var0.method_46426() + var0.method_25368();
            float var9 = var0.method_46427() + var0.method_25364() / 2.0F;
            open(var3);
            var3.pushAlpha(var0.method_75798());
            B0.m35();
            float var10 = var3.textWidth(dev.uwuclient.er.o.y.MEDIUM, var2, var7);
            float var11 = Math.min((float)var0.method_46426(), var8 - var10);
            var3.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var2,
               var11,
               var9,
               var7,
               dev.uwuclient.er.v.lerp(B0.m32(-1712724993), -1, var6),
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
            if (var6 > 0.01F) {
               var3.rect(var11, var9 + 4.6F, var10 * var6, 0.6F, dev.uwuclient.er.v.withAlpha(B0.m32(-1586945), 0.8F * var6));
            }

            var3.popAlpha();
            close(var3);
            return true;
         }
      }
   }

   public static boolean title(class_339 var0, class_2561 var1) {
      class_437 var2 = screen;
      if (var2 != null && var1.getString().equals(var2.method_25440().getString())) {
         String var3 = var1.getString();
         if (!var3.isEmpty() && supported(dev.uwuclient.er.o.y.BOLD, var3)) {
            dev.uwuclient.er.w var4 = canvas();
            open(var4);
            var4.pushAlpha(var0.method_75798());
            float var5 = var0.method_46426() + var0.method_25368() / 2.0F;
            float var6 = var0.method_46427() + var0.method_25364() / 2.0F;
            B0.m35();
            var4.textGlow(
               dev.uwuclient.er.o.y.BOLD,
               var3,
               var5,
               var6,
               11.0F,
               dev.uwuclient.er.v.withAlpha(B0.m32(-16120300), 0.55F),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE,
               0.0F,
               1.5F,
               6.0F
            );
            var4.text(dev.uwuclient.er.o.y.BOLD, var3, var5, var6, 11.0F, -1, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE, -0.01F);
            B0.m36();
            var4.popAlpha();
            close(var4);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void field(dev.uwuclient.er.w var0, int var1, int var2, int var3, int var4, boolean var5, float var6) {
      class_339 var7 = current();
      x.c var8 = state(var7 != null ? var7 : new x.a(var1, var2, var3, var4));
      boolean var9 = var7 != null && var7.method_49606();
      float var10 = dt();
      float var11 = var8.hover.target(var9 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var10));
      float var12 = var8.focus.target(var5 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var10));
      float var13 = Math.min(var4 / 2.0F, 6.0F);
      var0.pushAlpha(var6);
      var0.shadow(var1, var2 + 1, var3, var4, var13, 8.0F, B0.m32(805634832));
      if (var12 > 0.01F) {
         var0.glow(var1, var2, var3, var4, var13, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.18F * var12));
      }

      var0.glass(var1, var2, var3, var4, var13, dev.uwuclient.er.v.lerp(B0.m32(-1609298384), B0.m32(-1675881406), var11), 1.0F, 0.45F, 0.01F);
      var0.roundRectCorners(var1, var2, var3, var4, var13, 402653184, 402653184, 0, 0);
      var0.roundRectOutline(var1, var2, var3, var4, var13, 1.0F, dev.uwuclient.er.v.lerp(520093695, 822083583, var11));
      if (var12 > 0.01F) {
         var0.pushAlpha(var12);
         var0.roundRectOutlineGradient(
            var1,
            var2,
            var3,
            var4,
            var13,
            1.0F,
            0.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.85F),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.7F)
         );
         var0.popAlpha();
      }

      var0.popAlpha();
   }

   private static void sliderTrack(dev.uwuclient.er.w var0, int var1, int var2, int var3, int var4, boolean var5, float var6) {
      class_339 var7 = current();
      x.c var8 = state(var7 != null ? var7 : new x.a(var1, var2, var3, var4));
      boolean var9 = var7 != null ? var7.method_49606() : var5;
      if (var9 && var7 != null) {
         hoveredNow = var7;
      }

      float var10 = var8.hover.target(var9 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(dt()));
      float var11 = var8.focus.target(var7 != null && var7.method_25370() && keyboard() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(dt()));
      float var12 = Math.min(var4 / 2.0F, 10.0F);
      var0.pushAlpha(var6);
      glassPill(var0, var1, var2, var3, var4, var12, var10 * 0.6F, var11, false);
      var0.popAlpha();
      trackOwner = var7;
      trackX = var1;
      trackY = var2;
      trackW = var3;
      trackH = var4;
   }

   private static void sliderHandle(dev.uwuclient.er.w var0, int var1, int var2, int var3, int var4, boolean var5, float var6) {
      class_339 var7 = current();
      float var8 = Math.min(trackH / 2.0F, 10.0F);
      float var9 = var1 + var3 / 2.0F;
      var0.pushAlpha(var6);
      if (trackOwner == var7 && trackW > 0.0F) {
         var0.pushClip(trackX, trackY, trackW, trackH, var8);
         var0.roundRectGradient(trackX, trackY, Math.max(0.0F, var9 - trackX), trackH, 0.0F, 0.0F, B0.m32(861865195), B0.m32(1555374068));
         var0.popClip();
      }

      x.c var10 = state(var7 != null ? var7 : new x.a(var1, var2, var3, var4));
      float var11 = var10.hover.value();
      float var12 = 2.4F + var11 * 0.6F;
      float var13 = 3.2F + var11 * 0.8F;
      var0.glow(
         var9 - var12 / 2.0F, var2 + 2, var12, var4 - 4, var12 / 2.0F, 9.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F + 0.25F * var11)
      );
      var0.roundRect(var9 - var12 / 2.0F, var2 + 1.5F, var12, var13, var12 / 2.0F, B0.m32(-218367745));
      var0.roundRect(var9 - var12 / 2.0F, var2 + var4 - 1.5F - var13, var12, var13, var12 / 2.0F, B0.m32(-218367745));
      var0.popAlpha();
   }

   public static boolean sliderLabel(class_339 var0, class_2561 var1) {
      if (screen == null) {
         return false;
      } else {
         String var2 = var1.getString();
         if (!supported(dev.uwuclient.er.o.y.SEMIBOLD, var2)) {
            return false;
         } else {
            dev.uwuclient.er.w var3 = canvas();
            float var4 = var0.method_46426();
            float var5 = var0.method_46427();
            float var6 = var0.method_25368();
            float var7 = var0.method_25364();
            float var8 = Math.min(9.2F, var7 * 0.46F);
            open(var3);
            var3.pushAlpha(var0.method_75798());
            B0.m35();
            if (var3.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var2, var8) <= var6 - 8.0F) {
               var3.textGlow(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var2,
                  var4 + var6 / 2.0F,
                  var5 + var7 / 2.0F,
                  var8,
                  B0.m32(-1945500140),
                  dev.uwuclient.er.o.b.CENTER,
                  dev.uwuclient.er.o.z.MIDDLE,
                  0.0F,
                  1.0F,
                  3.0F
               );
            }

            B0.m36();
            fitText(var3, dev.uwuclient.er.o.y.SEMIBOLD, var2, var4 + 4.0F, var5, var6 - 8.0F, var7, var8, var0.field_22763 ? -1 : B0.m32(-5923398));
            var3.popAlpha();
            close(var3);
            return true;
         }
      }
   }

   private static void checkbox(dev.uwuclient.er.w var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6, float var7) {
      class_339 var8 = current();
      x.c var9 = state(var8 != null ? var8 : new x.a(var1, var2, var3, var4));
      boolean var10 = var8 != null ? var8.method_49606() : var6;
      if (var10 && var8 != null) {
         hoveredNow = var8;
      }

      float var11 = dt();
      float var12 = var9.hover.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var11));
      float var13 = var9.on.target(var5 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var11));
      float var14 = Math.min(var3, var4) * 0.28F;
      var0.pushAlpha(var7);
      var0.shadow(var1, var2 + 1, var3, var4, var14, 6.0F, B0.m32(855966480));
      var0.glass(var1, var2, var3, var4, var14, dev.uwuclient.er.v.lerp(B0.m32(-1708515750), B0.m32(-1707464584), var12), 1.0F, 0.45F, 0.01F);
      if (var13 > 0.01F) {
         var0.pushAlpha(var13);
         var0.glow(var1, var2, var3, var4, var14, 10.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.35F));
         var0.roundRectGradient(var1, var2, var3, var4, var14, 135.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
         var0.roundRectCorners(var1, var2, var3, var4, var14, 872415231, 419430399, 16777215, 16777215);
         var0.popAlpha();
         var0.icon("check", var1 + var3 / 2.0F, var2 + var4 / 2.0F, Math.min(var3, var4) * (0.55F + 0.15F * var13), dev.uwuclient.er.v.withAlpha(-1, var13));
      }

      var0.roundRectOutline(
         var1,
         var2,
         var3,
         var4,
         var14,
         1.0F,
         dev.uwuclient.er.v.lerp(754974719, dev.uwuclient.er.v.withAlpha(B0.m32(-3695617), 0.9F), Math.max(var12, var13 * 0.6F))
      );
      var0.popAlpha();
   }

   private static void tab(dev.uwuclient.er.w var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6, float var7) {
      class_339 var8 = current();
      x.c var9 = state(var8 != null ? var8 : new x.a(var1, var2, var3, var4));
      boolean var10 = var8 != null ? var8.method_49606() : var6;
      if (var10 && var8 != null && !var5) {
         hoveredNow = var8;
      }

      float var11 = dt();
      float var12 = var9.hover.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var11));
      float var13 = var9.on.target(var5 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var11));
      float var14 = 3.0F;
      float var15 = var1 + var14;
      float var16 = var2 + var14;
      float var17 = var3 - var14 * 2.0F;
      float var18 = var4 - var14 * 2.0F;
      float var19 = var18 / 2.0F;
      var0.pushAlpha(var7);
      if (var12 > 0.01F && var13 < 0.99F) {
         var0.roundRect(var15, var16, var17, var18, var19, dev.uwuclient.er.v.withAlpha(-1, 0.07F * var12 * (1.0F - var13)));
      }

      if (var13 > 0.01F) {
         var0.pushAlpha(var13);
         glassPill(var0, var15, var16, var17, var18, var19, 0.85F, 0.0F, false);
         var0.popAlpha();
      }

      var0.popAlpha();
   }

   public static boolean tabLabel(class_339 var0, class_2561 var1, boolean var2) {
      if (screen == null) {
         return false;
      } else {
         String var3 = var1.getString();
         if (!supported(dev.uwuclient.er.o.y.SEMIBOLD, var3)) {
            return false;
         } else {
            dev.uwuclient.er.w var4 = canvas();
            x.c var5 = state(var0);
            int var6 = !var0.field_22763
               ? B0.m32(-7568218)
               : dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(B0.m32(-4607530), -1, var5.hover.value() * 0.6F), -1, var5.on.value());
            open(var4);
            var4.pushAlpha(var0.method_75798());
            fitText(
               var4,
               dev.uwuclient.er.o.y.SEMIBOLD,
               var3,
               var0.method_46426() + 4,
               var0.method_46427(),
               var0.method_25368() - 8,
               var0.method_25364(),
               8.6F,
               var6
            );
            var4.popAlpha();
            close(var4);
            return true;
         }
      }
   }

   public static void listRow(class_350<?> var0, class_8021 var1, boolean var2, boolean var3) {
      if (screen != null && var0 instanceof class_4280) {
         String var4 = var1.getClass().getSimpleName();
         if (!var4.contains("Header") && !var4.contains("NoWorlds")) {
            dev.uwuclient.er.w var5 = canvas();
            x.c var6 = state(var1);
            float var7 = dt();
            float var8 = var6.hover.target(var3 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var7));
            float var9 = var6.on.target(var2 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var7));
            if (var3 && !var2) {
               hoveredNow = var1;
            }

            float var10 = var1.method_46426() - 3;
            float var11 = var1.method_46427() + 0.5F;
            float var12 = var1.method_25368() + 6;
            float var13 = var1.method_25364() - 1;
            float var14 = 7.0F;
            open(var5);
            var5.pushClip(var0.method_46426(), var0.method_46427(), var0.method_25368(), var0.method_25364());
            var5.pushAlpha(var0.method_75798());
            var5.shadow(var10, var11 + 1.5F, var12, var13, var14, 10.0F, B0.m32(738525968));
            if (var9 > 0.01F) {
               var5.glow(var10, var11, var12, var13, var14, 16.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.26F * var9));
            }

            var5.glass(
               var10,
               var11,
               var12,
               var13,
               var14,
               dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(B0.m32(-1809047972), B0.m32(-1808259984), var8), B0.m32(-1706809212), var9),
               1.0F,
               0.45F,
               0.012F
            );
            if (var9 > 0.01F) {
               var5.pushAlpha(var9);
               var5.roundRectGradient(var10, var11, var12, var13, var14, 0.0F, B0.m32(643761387), B0.m32(349252085));
               var5.popAlpha();
            }

            var5.roundRectCorners(var10, var11, var12, var13, var14, 352321535, 218103807, 16777215, 50331647);
            int var15 = dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.lerp(486539263, 822083583, var8), dev.uwuclient.er.v.withAlpha(B0.m32(-3695617), 0.95F), var9
            );
            int var16 = dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.lerp(150994943, 352321535, var8), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.55F), var9
            );
            var5.roundRectOutlineGradient(var10, var11, var12, var13, var14, 1.0F, 90.0F, var15, var16);
            var5.popAlpha();
            var5.popClip();
            close(var5);
         }
      }
   }

   public static boolean hidesSelection(class_350<?> var0) {
      return screen != null && var0 instanceof class_4280;
   }

   public static boolean click() {
      class_310 var0 = class_310.method_1551();
      if (skins(var0.field_1755) && y.SOUND.enabled.enabled()) {
         B0.m37(dev.uwuclient.or.h.CLICK);
         return true;
      } else {
         return false;
      }
   }

   private record a(int x, int y, int w, int h) {
   }

   private static final class c {
      final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z press = dev.uwuclient.ex.z.snappy(0.0F);
      final dev.uwuclient.ex.z focus = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z on = dev.uwuclient.ex.z.smooth(0.0F);
      float rippleX;
      float rippleY;
      double rippleAt = -10.0;
      boolean down;
   }

   private record h(class_339 widget, float offset, float alpha, boolean pushed) {
   }
}
