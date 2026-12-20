package dev.uwuclient.z;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.h;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.z;
import dev.uwuclient.i.c;
import dev.uwuclient.loader.api.winter.B0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.class_11719;
import net.minecraft.class_1703;
import net.minecraft.class_1719;
import net.minecraft.class_1720;
import net.minecraft.class_1734;
import net.minecraft.class_1735;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_3871;
import net.minecraft.class_3873;
import net.minecraft.class_3874;
import net.minecraft.class_3902;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_476;
import net.minecraft.class_479;
import net.minecraft.class_480;
import net.minecraft.class_488;
import net.minecraft.class_489;
import net.minecraft.class_490;
import net.minecraft.class_495;
import net.minecraft.class_5251;
import net.minecraft.class_8566;

public final class b {
   private static final Set<Class<?>> SKINNED = Set.of(
      class_490.class,
      class_476.class,
      class_495.class,
      class_488.class,
      class_480.class,
      class_479.class,
      class_3873.class,
      class_3871.class,
      class_3874.class
   );
   private static final Map<class_437, Boolean> PLAIN = new WeakHashMap<>();
   private static final float RADIUS = 9.0F;
   private static final float SLOT = 18.0F;
   private static final float SLOT_R = 4.0F;
   private static final float LABEL = 8.4F;
   private static final float OPEN = 0.24F;
   private static final float WAVE = 0.09F;
   private static final float SLOT_IN = 0.16F;
   private static final float SHEEN = 0.75F;
   private static final float RIPPLE = 0.55F;
   private static WeakReference<class_437> screen = new WeakReference<>(null);
   private static float openedAt;
   private static final z hoverX = new z(0.0F, 620.0F, 46.0F);
   private static final z hoverY = new z(0.0F, 620.0F, 46.0F);
   private static final z hoverShown = z.smooth(0.0F);
   private static final z hoverPress = z.snappy(0.0F);
   private static final z craftReady = z.smooth(0.0F);
   private static final z burn = z.smooth(0.0F);
   private static class_1735 hovered;
   private static boolean pressed;
   private static final List<float[]> RIPPLES = new ArrayList<>();
   private static float devX = Float.NaN;
   private static float devY = Float.NaN;

   private b() {
   }

   public static void devPointer(float var0, float var1) {
      devX = var0;
      devY = var1;
   }

   public static boolean skins(class_437 var0) {
      return y.INVENTORY.enabled() && SKINNED.contains(var0.getClass()) && h.marked()
         ? PLAIN.computeIfAbsent(var0, var0x -> plain(var0x.method_25440()))
         : false;
   }

   private static boolean plain(class_2561 var0) {
      Optional var1 = var0.method_27658((var0x, var1x) -> {
         if (!class_11719.field_61972.equals(var0x.method_27708())) {
            return Optional.of(class_3902.field_17274);
         } else {
            for (int var2 = 0; var2 < var1x.length(); var2++) {
               char var3 = var1x.charAt(var2);
               if (var3 >= '\ue000' && var3 <= '\uf8ff' || Character.isSurrogate(var3)) {
                  return Optional.of(class_3902.field_17274);
               }
            }

            return Optional.empty();
         }
      }, class_2583.field_24360);
      return var1.isEmpty();
   }

   private static boolean animated() {
      return y.INVENTORY.animations.enabled();
   }

   private static float step(z var0, float var1) {
      return animated() ? var0.update(var1) : var0.snap(var0.target()).value();
   }

   private static float opened(float var0) {
      if (!animated()) {
         return 1.0F;
      } else {
         float var1 = Math.max(0.0F, var0 - openedAt) * dev.uwuclient.ex.t.MENU.speed() / 0.24F;
         return s.EMPHASIZED.apply(Math.min(1.0F, var1));
      }
   }

   private static float px(w var0, float var1) {
      return var1 / Math.max(0.5F, var0.pixelScale());
   }

   public static void background(class_465<?> var0, int var1, int var2) {
      b.t var3 = (b.t)var0;
      dev.uwuclient.er.t var4 = dev.uwuclient.er.t.get();
      w var5 = var4.screenCanvas();
      float var6 = var4.time();
      float var7 = var4.delta();
      if (screen.get() != var0) {
         screen = new WeakReference<>(var0);
         openedAt = var6;
         hovered = null;
         pressed = false;
         hoverShown.snap(0.0F);
         hoverPress.snap(0.0F);
         craftReady.snap(0.0F);
         burn.snap(0.0F);
         RIPPLES.clear();
      }

      l var8 = y.INVENTORY;
      float var9 = opened(var6);
      float var10 = animated() ? Math.max(0.0F, var6 - openedAt) * dev.uwuclient.ex.t.MENU.speed() : 1000.0F;
      float var11 = var3.uwuclient$left();
      float var12 = var3.uwuclient$top();
      float var13 = var3.uwuclient$imageWidth();
      float var14 = var3.uwuclient$imageHeight();
      class_1703 var15 = var0.method_17577();
      backdrop(var5, var8, var9);
      var5.pushAlpha(var9);
      panel(var5, var11, var12, var13, var14, var8.opacity.floatValue());
      sheen(var5, var11, var12, var13, var14, var10);
      if (var0 instanceof class_490) {
         stage(var5, var11 + 26.0F, var12 + 8.0F, 49.0F, 70.0F);
      }

      class_1735 var16 = null;
      float var17 = Float.NaN;

      for (class_1735 var19 : var15.field_7761) {
         if (var19.method_7682()) {
            float var20 = (var19.field_7873 + var19.field_7872) / Math.max(1.0F, var13 + var14);
            float var21 = Math.max(0.0F, Math.min(1.0F, (var10 - 0.09F * var20) / 0.16F));
            float var22 = s.CUBIC_OUT.apply(var21);
            if (!(var19 instanceof class_1734) && !(var19 instanceof class_1719)) {
               well(var5, var11 + var19.field_7873 - 1.0F, var12 + var19.field_7872 - 1.0F, var22);
            } else {
               var16 = var19;
               resultWell(var5, var11 + var19.field_7873 - 5.0F, var12 + var19.field_7872 - 5.0F, var22, var19.method_7681());
            }

            if (var19.field_7871 instanceof class_8566) {
               var17 = Float.isNaN(var17) ? var19.field_7873 + 16 : Math.max(var17, (float)(var19.field_7873 + 16));
            }
         }
      }

      if (var0 instanceof class_489 && var15 instanceof class_1720 var23) {
         furnace(var5, var11, var12, var23, var7);
      } else if (var16 != null && !Float.isNaN(var17)) {
         arrow(var5, var11 + (var17 + var16.field_7873 - 5.0F) / 2.0F, var12 + var16.field_7872 + 8.0F, var16.method_7681(), var7);
      }

      if (!Float.isNaN(devX)) {
         var1 = (int)devX;
         var2 = (int)devY;
      }

      hover(var5, var15, var11, var12, var1, var2, var8, var6, var7);
      ripples(var5, var6);
      var5.popAlpha();
   }

   private static void backdrop(w var0, l var1, float var2) {
      float var3 = var0.width();
      float var4 = var0.height();
      String var5 = var1.backdrop.get();
      switch (var5) {
         case "Blur":
            var0.glass(0.0F, 0.0F, var3, var4, 0.0F, v.withAlpha(B0.m32(-16053995), 0.36F), var2, 0.8F, 0.0F);
            var0.roundRectGradient(
               0.0F, 0.0F, var3, var4, 0.0F, 90.0F, v.withAlpha(B0.m32(-16053995), 0.06F * var2), v.withAlpha(B0.m32(-16448502), 0.32F * var2)
            );
            break;
         case "Dim":
            var0.roundRectGradient(
               0.0F, 0.0F, var3, var4, 0.0F, 90.0F, v.withAlpha(B0.m32(-16053995), 0.55F * var2), v.withAlpha(B0.m32(-16448502), 0.72F * var2)
            );
      }
   }

   private static void panel(w var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = 9.0F;
      var0.shadow(var1, var2 + 3.0F, var3, var4, var6, 20.0F, v.withAlpha(-16777216, 0.45F));
      var0.glow(var1, var2, var3, var4, var6, 26.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.12F));
      var0.glass(var1, var2, var3, var4, var6, v.withAlpha(B0.m32(-15922664), var5), 1.0F, 0.6F, 0.012F);
      var0.roundRectGradient(var1, var2, var3, var4, var6, 0.0F, B0.m32(342510591), B0.m32(281298416));
      var0.roundRectCorners(var1, var2, var3, var4, var6, 520093695, 318767103, 16777215, 67108863);
      var0.roundRectOutlineGradient(
         var1, var2, var3, var4, var6, px(var0, 1.4F), 90.0F, v.withAlpha(B0.m32(-1586945), 0.42F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.14F)
      );
   }

   private static void sheen(w var0, float var1, float var2, float var3, float var4, float var5) {
      float var6 = var5 / 0.75F;
      if (!(var6 >= 1.0F)) {
         float var7 = s.CUBIC_IN_OUT.apply(var6);
         float var8 = 26.0F;
         float var9 = var1 - var8 - var4 * 0.4F + (var3 + var8 * 2.0F + var4 * 0.4F) * var7;
         float var10 = 0.11F * (float)Math.sin(Math.PI * var6);
         var0.pushClip(var1, var2, var3, var4, 9.0F);
         var0.push();
         var0.translate(var9, var2);
         var0.shear(-0.4F);
         var0.roundRectGradient(-var8, 0.0F, var8, var4, 0.0F, 0.0F, 16777215, v.withAlpha(B0.m32(-792833), var10));
         var0.roundRectGradient(0.0F, 0.0F, var8, var4, 0.0F, 0.0F, v.withAlpha(B0.m32(-792833), var10), 16777215);
         var0.pop();
         var0.popClip();
      }
   }

   private static void stage(w var0, float var1, float var2, float var3, float var4) {
      float var5 = 6.0F;
      var0.roundRect(var1, var2, var3, var4, var5, v.withAlpha(-16777216, 0.3F));
      var0.roundRectRadial(var1, var2, var3, var4, var5, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.24F), v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.0F));
      var0.roundRectCorners(var1, var2, var3, var4, var5, 16777215, 16777215, 184549375, 184549375);
      var0.roundRectOutline(var1, var2, var3, var4, var5, px(var0, 1.2F), 385875967);
   }

   private static void well(w var0, float var1, float var2, float var3) {
      if (!(var3 <= 0.01F)) {
         float var4 = (1.0F - var3) * 2.5F;
         float var5 = 18.0F - var4 * 2.0F;
         var0.pushAlpha(var3);
         var0.roundRect(var1 + var4, var2 + var4, var5, var5, 4.0F, 637534208);
         var0.roundRect(var1 + var4, var2 + var4, var5, var5, 4.0F, 251658239);
         var0.roundRectCorners(var1 + var4, var2 + var4, var5, var5, 4.0F, 16777215, 16777215, 218103807, 218103807);
         var0.roundRectOutline(var1 + var4, var2 + var4, var5, var5, 4.0F, px(var0, 1.1F), 318767103);
         var0.popAlpha();
      }
   }

   private static void resultWell(w var0, float var1, float var2, float var3, boolean var4) {
      if (!(var3 <= 0.01F)) {
         float var5 = 26.0F;
         float var6 = 6.0F;
         var0.pushAlpha(var3);
         if (var4) {
            var0.glow(var1, var2, var5, var5, var6, 10.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.3F));
         }

         var0.roundRect(var1, var2, var5, var5, var6, 704643072);
         var0.roundRectGradient(
            var1,
            var2,
            var5,
            var5,
            var6,
            135.0F,
            v.withAlpha(dev.uwuclient.e7.w.VIOLET, var4 ? 0.22F : 0.1F),
            v.withAlpha(dev.uwuclient.e7.w.MAGENTA, var4 ? 0.16F : 0.06F)
         );
         var0.roundRectOutlineGradient(
            var1,
            var2,
            var5,
            var5,
            var6,
            px(var0, 1.3F),
            90.0F,
            v.withAlpha(B0.m32(-1586945), var4 ? 0.55F : 0.28F),
            v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.16F)
         );
         var0.popAlpha();
      }
   }

   private static void arrow(w var0, float var1, float var2, boolean var3, float var4) {
      float var5 = step(craftReady.target(var3 ? 1.0F : 0.0F), var4);
      if (var5 > 0.01F) {
         var0.glowCircle(var1, var2, 5.0F, 9.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.35F * var5));
      }

      var0.icon("arrow-right", var1, var2, 12.0F, v.lerp(v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.85F), B0.m32(-991489), var5));
   }

   private static void furnace(w var0, float var1, float var2, class_1720 var3, float var4) {
      float var5 = var1 + 56.0F;
      float var6 = var2 + 36.0F;
      float var7 = 14.0F;
      float var8 = var5 + var7 / 2.0F;
      float var9 = var6 + var7 / 2.0F;
      var0.icon("flame", var8, var9, 12.0F, v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.45F));
      if (var3.method_17365()) {
         float var10 = Math.max(0.08F, Math.min(1.0F, var3.method_17364()));
         var0.glowCircle(var8, var9 + 1.0F, 5.0F, 9.0F, v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.3F + 0.15F * var10));
         var0.pushClip(var5 - 1.0F, var6 + var7 * (1.0F - var10), var7 + 2.0F, var7 * var10 + 1.0F);
         var0.icon("flame", var8, var9, 12.0F, B0.m32(-25622));
         var0.popClip();
      }

      float var17 = Math.max(0.0F, Math.min(1.0F, var3.method_17363()));
      if (var17 < burn.value() - 0.2F) {
         burn.snap(var17);
      }

      float var11 = step(burn.target(var17), var4);
      float var12 = var1 + 80.0F;
      float var13 = var2 + 41.0F;
      float var14 = 20.0F;
      float var15 = 2.6F;
      var0.roundRect(var12, var13, var14, var15, var15 / 2.0F, 654311423);
      if (var11 > 0.005F) {
         float var16 = Math.max(var15, var14 * var11);
         var0.glow(var12, var13, var16, var15, var15 / 2.0F, 5.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.45F));
         var0.roundRectGradient(var12, var13, var16, var15, var15 / 2.0F, 0.0F, dev.uwuclient.e7.w.VIOLET, dev.uwuclient.e7.w.PINK);
      }

      var0.icon(
         "chevron-right",
         var12 + var14 + 3.5F,
         var13 + var15 / 2.0F,
         9.0F,
         v.lerp(v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.85F), B0.m32(-991489), var11 > 0.005F ? 1.0F : 0.0F)
      );
   }

   private static void hover(w var0, class_1703 var1, float var2, float var3, int var4, int var5, l var6, float var7, float var8) {
      class_1735 var9 = null;

      for (class_1735 var11 : var1.field_7761) {
         if (var11.method_7682()
            && var11.method_51306()
            && var4 >= var2 + var11.field_7873 - 1.0F
            && var4 < var2 + var11.field_7873 + 17.0F
            && var5 >= var3 + var11.field_7872 - 1.0F
            && var5 < var3 + var11.field_7872 + 17.0F) {
            var9 = var11;
         }
      }

      if (var9 != null) {
         float var20 = var2 + var9.field_7873 - 1.0F;
         float var22 = var3 + var9.field_7872 - 1.0F;
         if (hovered == null && hoverShown.value() < 0.05F) {
            hoverX.snap(var20);
            hoverY.snap(var22);
         }

         hoverX.target(var20);
         hoverY.target(var22);
      }

      hovered = var9;
      float var21 = dev.uwuclient.ex.t.HOVER.dt(var8);
      step(hoverX, var21);
      step(hoverY, var21);
      float var23 = step(hoverShown.target(var9 != null ? 1.0F : 0.0F), var21);
      class_310 var12 = class_310.method_1551();
      boolean var13 = var9 != null && (var12.field_1729.method_1608() || var12.field_1729.method_1609());
      if (var13 && !pressed && var6.ripples.enabled() && animated()) {
         RIPPLES.add(new float[]{var2 + var9.field_7873 + 8.0F, var3 + var9.field_7872 + 8.0F, var7});
      }

      pressed = var13;
      float var14 = step(hoverPress.target(var13 ? 1.0F : 0.0F), dev.uwuclient.ex.t.TOGGLE.dt(var8));
      if (!(var23 <= 0.01F)) {
         float var15 = 0.9F * var23 - 1.1F * var14;
         float var16 = hoverX.value() - var15;
         float var17 = hoverY.value() - var15;
         float var18 = 18.0F + var15 * 2.0F;
         float var19 = 4.5F;
         var0.pushAlpha(var23);
         var0.glow(var16, var17, var18, var18, var19, 8.0F, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.28F + 0.12F * var14));
         var0.roundRectGradient(
            var16,
            var17,
            var18,
            var18,
            var19,
            135.0F,
            v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.26F + 0.12F * var14),
            v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.16F + 0.1F * var14)
         );
         var0.roundRectCorners(var16, var17, var18, var18, var19, 654311423, 352321535, 16777215, 83886079);
         var0.roundRectOutlineGradient(
            var16, var17, var18, var18, var19, px(var0, 1.4F), 90.0F, v.withAlpha(B0.m32(-991489), 0.8F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.35F)
         );
         var0.popAlpha();
      }
   }

   private static void ripples(w var0, float var1) {
      Iterator var2 = RIPPLES.iterator();

      while (var2.hasNext()) {
         float[] var3 = (float[])var2.next();
         float var4 = (var1 - var3[2]) / 0.55F;
         if (!(var4 >= 1.0F) && !(var4 < 0.0F)) {
            float var5 = 1.0F - (1.0F - var4) * (1.0F - var4) * (1.0F - var4);
            float var6 = 5.0F + 15.0F * var5;
            int var7 = B0.m32(-1453313);
            var0.circleRadial(var3[0], var3[1], var6, v.withAlpha(var7, 0.0F), v.withAlpha(var7, 0.22F * (1.0F - var4)));
            var0.ring(var3[0], var3[1], var6, px(var0, 2.2F) * (1.0F - var4) + px(var0, 0.6F), v.withAlpha(var7, 0.55F * (1.0F - var4)));
         } else {
            var2.remove();
         }
      }
   }

   public static void labels(class_465<?> var0) {
      b.t var1 = (b.t)var0;
      dev.uwuclient.er.t var2 = dev.uwuclient.er.t.get();
      w var3 = var2.screenCanvas();
      float var4 = var1.uwuclient$left();
      float var5 = var1.uwuclient$top();
      float var6 = var1.uwuclient$imageWidth();
      var3.pushAlpha(opened(var2.time()));
      B0.m35();
      label(var3, var0.method_25440(), var4 + var1.uwuclient$titleX(), var5 + var1.uwuclient$titleY(), var4 + var6 - 6.0F, dev.uwuclient.e7.w.TEXT);
      if (!(var0 instanceof class_490)) {
         label(
            var3,
            var1.uwuclient$inventoryTitle(),
            var4 + var1.uwuclient$inventoryLabelX(),
            var5 + var1.uwuclient$inventoryLabelY(),
            var4 + var6 - 6.0F,
            dev.uwuclient.e7.w.TEXT_2
         );
      }

      B0.m36();
      var3.popAlpha();
   }

   private static void label(w var0, class_2561 var1, float var2, float var3, float var4, int var5) {
      String var6 = c.plain(var1.getString());
      if (!var6.isBlank()) {
         var0.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6,
            var2,
            var3 - 0.3F,
            8.4F,
            Math.max(20.0F, var4 - var2),
            colorOf(var1, var5),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.TOP
         );
      }
   }

   private static int colorOf(class_2561 var0, int var1) {
      Optional var2 = var0.method_27658(
         (var0x, var1x) -> var1x.isBlank() ? Optional.empty() : Optional.ofNullable(var0x.method_10973()), class_2583.field_24360
      );
      if (!var2.isEmpty() && ((class_5251)var2.get()).method_27716() != 16777215) {
         int var3 = 0xFF000000 | ((class_5251)var2.get()).method_27716();
         float var4 = (0.2126F * v.red(var3) + 0.7152F * v.green(var3) + 0.0722F * v.blue(var3)) / 255.0F;
         return var4 < 0.5F ? v.lerp(var3, dev.uwuclient.e7.w.TEXT, 0.55F) : var3;
      } else {
         return var1;
      }
   }

   public interface t {
      int uwuclient$left();

      int uwuclient$top();

      int uwuclient$imageWidth();

      int uwuclient$imageHeight();

      int uwuclient$titleX();

      int uwuclient$titleY();

      int uwuclient$inventoryLabelX();

      int uwuclient$inventoryLabelY();

      class_2561 uwuclient$inventoryTitle();
   }
}
