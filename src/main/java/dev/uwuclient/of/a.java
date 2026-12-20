package dev.uwuclient.of;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;

final class a {
   static final float H = 18.0F;
   private static final float R = 6.5F;
   private static final float INSET = 3.0F;
   private static final float PAD = 7.0F;
   private static final float NUMBER = 9.0F;
   private static final float SMALL = 7.5F;
   static final int GOLD = -11654;
   static final int LOW = -41852;
   private final z width = z.snappy(0.0F);
   private final z damage = z.snappy(0.0F);
   private final z self = z.snappy(0.0F);
   private final z aimed = z.smooth(0.0F);
   private final z danger = z.smooth(0.0F);
   private final z lethal = z.smooth(0.0F);
   private final z[] springs = new z[]{this.width, this.damage, this.self, this.aimed, this.danger, this.lethal};
   private class_2960 skin;
   private boolean anchor;
   private boolean totem;
   private boolean shield;

   void show(boolean var1, boolean var2, class_2960 var3, float var4, boolean var5, boolean var6, float var7, boolean var8, boolean var9) {
      this.anchor = var1;
      if (var2) {
         this.skin = var3;
         this.totem = var6;
         this.damage.target(var4);
         this.lethal.target(var5 ? 1.0F : 0.0F);
      } else {
         this.lethal.target(0.0F);
      }

      this.aimed.target(var2 ? 1.0F : 0.0F);
      this.self.target(var7);
      this.shield = var9;
      this.danger.target(var8 ? 1.0F : 0.0F);
      this.width.target(this.measure(var2, var5));
   }

   void snap() {
      for (z var4 : this.springs) {
         var4.snap(var4.target());
      }
   }

   void update(float var1) {
      for (z var5 : this.springs) {
         var5.update(var1);
      }
   }

   float width() {
      return Math.max(18.0F, this.width.value());
   }

   private static float textX() {
      return 20.0F;
   }

   private static String hearts(float var0) {
      return String.format(Locale.ROOT, "%.1f", Math.max(0.0F, var0));
   }

   private String chip() {
      return this.totem ? "POP" : "KILL";
   }

   private float chipWidth() {
      return y.BOLD.width(this.chip(), 6.0F, 0.08F) + 8.0F;
   }

   private float measure(boolean var1, boolean var2) {
      float var3 = textX();
      if (var1) {
         var3 += y.SEMIBOLD.width(hearts(this.damage.target()), 9.0F, 0.0F) + 2.0F + y.SEMIBOLD.width("♥", 7.5F, 0.0F);
         if (var2) {
            var3 += 5.0F + this.chipWidth();
         }

         var3 += 13.0F;
      }

      if (this.shield) {
         var3 += 11.0F;
      }

      var3 += y.MEDIUM.width("you", 7.5F, 0.0F) + 3.0F + y.SEMIBOLD.width(hearts(this.self.target()), 8.0F, 0.0F);
      return var3 + 7.0F;
   }

   void draw(dev.uwuclient.er.w var1) {
      float var2 = this.width();
      float var3 = this.danger.value();
      var1.push();
      var1.translate(-var2, -9.0F);
      panel(var1, var2);
      if (var3 > 0.01F) {
         var1.glow(0.0F, 0.0F, var2, 18.0F, 6.5F, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.22F * var3));
         var1.roundRectOutline(0.0F, 0.0F, var2, 18.0F, 6.5F, 1.0F, dev.uwuclient.er.v.withAlpha(-41852, 0.75F * var3));
      }

      float var4 = this.lethal.value();
      if (var4 > 0.01F) {
         var1.glow(0.0F, 0.0F, var2, 18.0F, 6.5F, 10.0F, dev.uwuclient.er.v.withAlpha(this.totem ? -11654 : dev.uwuclient.e7.w.PINK, 0.14F * var4));
      }

      var1.pushClip(0.0F, 0.0F, var2, 18.0F, 6.5F);
      this.tile(var1);
      float var5 = 8.75F;
      float var6 = textX();
      float var7 = this.aimed.value();
      if (var7 > 0.01F) {
         var1.pushAlpha(var7);
         var6 = this.target(var1, var6, var5, var4);
         var1.popAlpha();
         var6 = textX() + (var6 - textX()) * var7;
      }

      this.you(var1, var6, var5, var3);
      var1.popClip();
      var1.pop();
   }

   private static void panel(dev.uwuclient.er.w var0, float var1) {
      var0.shadow(0.0F, 0.0F, var1, 18.0F, 6.5F, 9.0F, 0.0F, 0.0F, 1.5F, dev.uwuclient.er.v.withAlpha(-16777216, 0.24F));
      var0.glass(0.0F, 0.0F, var1, 18.0F, 6.5F, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
      var0.roundRectCorners(0.0F, 0.0F, var1, 18.0F, 6.5F, 352321535, 184549375, 16777215, 16777215);
      var0.roundRectOutlineGradient(0.0F, 0.0F, var1, 18.0F, 6.5F, 1.0F, 90.0F, 654311423, 150994943);
   }

   private void tile(dev.uwuclient.er.w var1) {
      float var2 = 12.0F;
      float var3 = 3.5F;
      float var4 = this.aimed.value();
      if (var4 < 0.99F || this.skin == null) {
         var1.roundRectGradient(
            3.0F,
            3.0F,
            var2,
            var2,
            var3,
            135.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.62F),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F)
         );
         var1.icon(this.anchor ? "anchor" : "gem", 3.0F + var2 / 2.0F, 3.0F + var2 / 2.0F, var2 * 0.62F, dev.uwuclient.e7.w.TEXT);
      }

      if (var4 > 0.01F && this.skin != null) {
         var1.pushAlpha(var4);
         var1.shadow(3.0F, 3.0F, var2, var2, var3, 4.0F, 0.0F, 0.0F, 1.0F, 1073741824);
         if (!face(var1, this.skin, 3.0F, 3.0F, var2, var3)) {
            var1.roundRectGradient(
               3.0F,
               3.0F,
               var2,
               var2,
               var3,
               135.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.6F),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F)
            );
         }

         var1.popAlpha();
      }

      var1.roundRectOutline(3.0F, 3.0F, var2, var2, var3, 1.0F, 788529151);
   }

   private float target(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
      String var5 = hearts(this.damage.value());
      int var6 = this.totem ? -11654 : dev.uwuclient.e7.w.PINK;
      var2 += var1.text(
            y.SEMIBOLD,
            var5,
            var2,
            var3,
            9.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT, var6, var4),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         )
         + 2.0F;
      var2 += var1.text(y.SEMIBOLD, "♥", var2, var3, 7.5F, dev.uwuclient.e7.w.PINK, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      if (var4 > 0.01F) {
         float var7 = this.chipWidth();
         float var8 = var2 + 5.0F;
         float var9 = 10.0F;
         var1.pushAlpha(var4);
         var1.roundRect(var8, var3 - var9 / 2.0F, var7, var9, 3.5F, dev.uwuclient.er.v.withAlpha(var6, 0.2F));
         var1.roundRectOutline(var8, var3 - var9 / 2.0F, var7, var9, 3.5F, 1.0F, dev.uwuclient.er.v.withAlpha(var6, 0.55F));
         var1.text(y.BOLD, this.chip(), var8 + var7 / 2.0F, var3 + 0.25F, 6.0F, var6, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE, 0.08F);
         var1.popAlpha();
         var2 += (5.0F + var7) * var4;
      }

      var1.rect(var2 + 6.0F, var3 - 4.5F, 1.0F, 9.0F, 536870911);
      return var2 + 13.0F;
   }

   private void you(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
      if (this.shield) {
         var1.icon("shield-alert", var2 + 4.0F, var3, 8.5F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, -41852, var4));
         var2 += 11.0F;
      }

      var2 += var1.text(
         y.MEDIUM,
         "you",
         var2,
         var3 + 0.25F,
         7.5F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, -41852, var4 * 0.8F),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.text(
         y.SEMIBOLD,
         hearts(this.self.value()),
         var2 + 3.0F,
         var3,
         8.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, -41852, var4),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private static boolean face(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3, float var4, float var5) {
      try {
         class_1044 var6 = class_310.method_1551().method_1531().method_4619(var1);
         GpuTextureView var7 = var6.method_71659();
         class_12137 var8 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
         var0.image(var7, var8, false, var2, var3, var4, var4, 0.125F, 0.125F, 0.25F, 0.25F, var5, -1);
         var0.image(var7, var8, false, var2, var3, var4, var4, 0.625F, 0.125F, 0.75F, 0.25F, var5, -1);
         return true;
      } catch (IllegalStateException var9) {
         return false;
      }
   }
}
