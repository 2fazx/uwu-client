package dev.uwuclient.t;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class f {
   public static final float NAME_SIZE = 9.0F;
   public static final float SCORE_SIZE = 7.0F;
   public static final float ITEM_SIZE = 8.0F;
   public static final int MAX_ROWS = 4;
   public static final float ITEM_NAME_MAX = 118.0F;
   private static final float LINE_H = 17.0F;
   private static final float LINE_R = 6.0F;
   private static final float CARD_H = 27.0F;
   private static final float CARD_R = 8.0F;
   private static final float INSET = 3.0F;
   private static final float PAD = 7.0F;
   private static final float BAR = 2.0F;
   private static final float HEART_SIZE = 7.5F;
   private static final float ITEM_H = 15.0F;
   private static final float ITEM_R = 5.5F;
   private static final float ROW_H = 12.0F;
   private static final float DOT_X = 7.5F;
   private static final float ITEM_TEXT_X = 13.5F;
   private static final int GOLD = -11654;
   private static final int LOW = -41852;
   private static final int EMBER = -30116;
   private static final int GHOST = -1711290648;

   private f() {
   }

   public static float measure(f.s var0) {
      boolean var1 = var0.score != null;
      float var2 = var1 ? 27.0F : 17.0F;
      float var3 = textX(var0, var2);
      float var4 = var0.name.width + heartsWidth(var0);
      if (var1) {
         var4 = Math.max(var4, var0.score.width);
      }

      var0.height = var2;
      var0.width = Math.max(var2, var3 + var4 + 7.0F);
      return var0.width;
   }

   public static float height(f.s var0) {
      return var0.height;
   }

   public static void draw(w var0, f.s var1, f.i var2, float var3) {
      boolean var4 = var1.score != null;
      float var5 = var1.width;
      float var6 = var1.height;
      float var7 = var4 ? 8.0F : 6.0F;
      boolean var8 = var2 == f.i.MINIMAL;
      boolean var9 = var1.health == 1;
      var0.push();
      var0.translate(-var5 / 2.0F, -var6);
      if (!var8) {
         panel(var0, var5, var6, var7, var2, var3);
      }

      if (var1.hurt > 0.01F) {
         float var10 = var1.hurt * var1.hurt;
         if (var8) {
            var0.glow(0.0F, 0.0F, var5, var6, var7, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.16F * var10));
         } else {
            var0.glow(0.0F, 0.0F, var5, var6, var7, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.2F * var10));
            var0.roundRectOutline(0.0F, 0.0F, var5, var6, var7, 1.0F, dev.uwuclient.er.v.withAlpha(-41852, 0.7F * var10));
         }
      }

      float var14 = textX(var1, var6);
      float var11 = var4 ? 9.5F : var6 / 2.0F - (var9 && !var8 ? 0.75F : 0.0F);
      if (var1.skin != null || var1.icon != null) {
         float var12 = var6 - 6.0F;
         float var13 = (var4 ? 8.0F : 6.0F) - 3.0F;
         if (var1.skin != null) {
            face(var0, var1.skin, 3.0F, 3.0F, var12, var13, var8);
         } else {
            badge(var0, var1.icon, 3.0F, 3.0F, var12, var13, var8);
         }
      }

      if (var8) {
         var1.name.drawShadow(var0, var14, var11, 1.0F);
      }

      var1.name.draw(var0, var14, var11);
      if (var4) {
         float var15 = 19.0F;
         if (var8) {
            var1.score.drawShadow(var0, var14, var15, 1.0F);
         }

         var1.score.draw(var0, var14, var15);
      }

      if (var1.health == 2) {
         hearts(var0, var1, var14 + var1.name.width + 6.0F, var11, var8);
      } else if (var9) {
         if (var8) {
            healthUnder(var0, var1, var14, var11 + y.SEMIBOLD.capHeight * 9.0F / 2.0F + 3.0F, var1.name.width);
         } else {
            healthEdge(var0, var1, var5, var6, var7);
         }
      }

      var0.pop();
   }

   private static float textX(f.s var0, float var1) {
      if (var0.skin == null && var0.icon == null) {
         return 7.0F;
      } else {
         boolean var2 = var0.score != null;
         return 3.0F + (var1 - 6.0F) + (var2 ? 6 : 5);
      }
   }

   private static float heartsWidth(f.s var0) {
      return var0.health != 2 ? 0.0F : 6.0F + y.SEMIBOLD.width(B0.m397(var0.hearts), 7.5F, 0.0F) + 2.0F + y.SEMIBOLD.width("♥", 7.5F, 0.0F);
   }

   private static void hearts(w var0, f.s var1, float var2, float var3, boolean var4) {
      String var5 = B0.m397(var1.hearts);
      float var6 = y.SEMIBOLD.width(var5, 7.5F, 0.0F);
      int var7 = var1.absorbing ? -11654 : (var1.low ? -41852 : dev.uwuclient.e7.w.PINK);
      if (var4) {
         var0.textGlow(y.SEMIBOLD, var5 + " ♥", var2, var3 + 0.5F, 7.5F, -1090519040, b.LEFT, z.MIDDLE, 0.0F, 0.6F, 1.6F);
      }

      var0.text(y.SEMIBOLD, var5, var2, var3, 7.5F, dev.uwuclient.e7.w.TEXT, b.LEFT, z.MIDDLE);
      var0.text(y.SEMIBOLD, "♥", var2 + var6 + 2.0F, var3, 7.5F, var7, b.LEFT, z.MIDDLE);
   }

   private static void healthEdge(w var0, f.s var1, float var2, float var3, float var4) {
      float var5 = var3 - 2.0F;
      var0.pushClip(0.0F, 0.0F, var2, var3, var4);
      var0.rect(0.0F, var5, var2, 2.0F, 452984831);
      bar(var0, var1, 0.0F, var5, var2, 2.0F, 0.0F);
      var0.popClip();
   }

   private static void healthUnder(w var0, f.s var1, float var2, float var3, float var4) {
      float var5 = 1.6F;
      var0.shadow(var2, var3, var4, var5, var5 / 2.0F, 3.0F, 0.0F, 0.0F, 0.5F, 1711276032);
      var0.roundRect(var2, var3, var4, var5, var5 / 2.0F, 1090519039);
      bar(var0, var1, var2, var3, var4, var5, var5 / 2.0F);
   }

   private static void bar(w var0, f.s var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = B0.m139(var1.bar);
      float var8 = B0.m139(var1.ghost);
      if (var8 > var7 + 0.003F) {
         var0.roundRect(var2, var3, var4 * var8, var5, var6, B0.m32(-1711290648));
      }

      if (var7 > 0.002F) {
         float var9 = Math.max(var5, var4 * var7);
         var0.roundRectGradient(
            var2, var3, var9, var5, var6, 0.0F, var1.low ? dev.uwuclient.e7.w.PINK : dev.uwuclient.e7.w.INDIGO, var1.low ? -30116 : dev.uwuclient.e7.w.MAGENTA
         );
         var0.roundRectCorners(var2, var3, var9, var5, var6, 956301311, 956301311, 16777215, 16777215);
      }

      float var11 = B0.m139(var1.gold);
      if (var11 > 0.003F) {
         float var10 = var2 + var4 * Math.min(var7, 1.0F - var11);
         var0.roundRect(var10, var3, var4 * var11, var5, var6, -11654);
      }
   }

   private static void face(w var0, class_2960 var1, float var2, float var3, float var4, float var5, boolean var6) {
      var0.shadow(var2, var3, var4, var4, var5, var6 ? 6.0F : 4.0F, 0.0F, 0.0F, 1.0F, var6 ? 1711276032 : 1073741824);
      if (!skin(var0, var1, var2, var3, var4, var5)) {
         var0.roundRectGradient(
            var2,
            var3,
            var4,
            var4,
            var5,
            135.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.6F),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F)
         );
      }

      var0.roundRectOutline(var2, var3, var4, var4, var5, 1.0F, 788529151);
   }

   private static void badge(w var0, String var1, float var2, float var3, float var4, float var5, boolean var6) {
      if (var6) {
         var0.shadow(var2, var3, var4, var4, var5, 6.0F, 0.0F, 0.0F, 1.0F, 1426063360);
      }

      var0.roundRectGradient(
         var2,
         var3,
         var4,
         var4,
         var5,
         135.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.62F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F)
      );
      var0.roundRectOutline(var2, var3, var4, var4, var5, 1.0F, 788529151);
      var0.icon(var1, var2 + var4 / 2.0F, var3 + var4 / 2.0F, var4 * 0.62F, dev.uwuclient.e7.w.TEXT);
   }

   private static boolean skin(w var0, class_2960 var1, float var2, float var3, float var4, float var5) {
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

   public static float measure(f.j var0) {
      if (single(var0)) {
         f.j.v var5 = var0.rows.getFirst();
         float var6 = var5.amount.isEmpty() ? 0.0F : 4.5F + var5.amountWidth();
         var0.height = 15.0F;
         var0.width = 13.5F + var5.name.width + var6 + 7.0F;
         return var0.width;
      } else {
         float var1 = 0.0F;

         for (f.j.v var3 : var0.rows) {
            float var4 = var3.amount.isEmpty() ? 0.0F : 10.0F + var3.amountWidth();
            var1 = Math.max(var1, var3.name.width + var4);
         }

         if (var0.more > 0) {
            var1 = Math.max(var1, y.MEDIUM.width(var0.moreText(), 7.0F, 0.0F));
         }

         var0.height = 9.0F + var0.rows.size() * 12.0F + (var0.more > 0 ? 11.0F : 0.0F);
         var0.width = Math.max(64.0F, 13.5F + var1 + 7.0F);
         return var0.width;
      }
   }

   public static float height(f.j var0) {
      return var0.height;
   }

   public static void draw(w var0, f.j var1, f.i var2, float var3, float var4) {
      boolean var5 = var2 == f.i.MINIMAL;
      boolean var6 = single(var1);
      float var7 = var1.width;
      float var8 = var1.height;
      float var9 = var6 ? 5.5F : 7.0F;
      boolean var10 = false;

      for (f.j.v var12 : var1.rows) {
         var10 |= var12.foil;
      }

      var0.push();
      var0.translate(-var7 / 2.0F, -var8);
      if (!var5) {
         panel(var0, var7, var8, var9, var2, var3);
         if (var10) {
            sheen(var0, var7, var8, var9, var4);
         }
      }

      float var17 = var6 ? var8 / 2.0F : 10.5F;

      for (f.j.v var13 : var1.rows) {
         dot(var0, 7.5F, var17, var13, var5, var4);
         if (var5) {
            var13.name.drawShadow(var0, 13.5F, var17, 1.0F);
         }

         var13.name.draw(var0, 13.5F, var17);
         if (!var13.amount.isEmpty()) {
            float var14 = 7.5F;
            float var15 = var6 ? 13.5F + var13.name.width + 4.5F : var7 - 7.0F;
            b var16 = var6 ? b.LEFT : b.RIGHT;
            if (var5) {
               var0.textGlow(y.SEMIBOLD, var13.amount, var15, var17 + 0.5F, var14, -1090519040, var16, z.MIDDLE, 0.0F, 0.6F, 1.6F);
            }

            var0.text(y.SEMIBOLD, var13.amount, var15, var17, var14, dev.uwuclient.e7.w.TEXT_2, var16, z.MIDDLE);
         }

         var17 += 12.0F;
      }

      if (var1.more > 0) {
         float var20 = 7.0F;
         var17 -= 0.5F;
         if (var5) {
            var0.textGlow(y.MEDIUM, var1.moreText(), 13.5F, var17 + 0.5F, var20, -1090519040, b.LEFT, z.MIDDLE, 0.0F, 0.6F, 1.6F);
         }

         var0.text(y.MEDIUM, var1.moreText(), 13.5F, var17, var20, dev.uwuclient.e7.w.TEXT_3, b.LEFT, z.MIDDLE);
      }

      var0.pop();
   }

   private static boolean single(f.j var0) {
      return var0.rows.size() == 1 && var0.more == 0;
   }

   private static void dot(w var0, float var1, float var2, f.j.v var3, boolean var4, float var5) {
      if (var4) {
         var0.softCircle(var1, var2, 2.5F, 4.0F, Integer.MIN_VALUE);
      }

      if (var3.foil) {
         float var6 = 0.5F + 0.5F * (float)Math.sin(var5 * 2.2F);
         var0.glowCircle(var1, var2, 2.2F, 5.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.35F + 0.25F * var6));
      }

      var0.circle(var1, var2, 2.1F, var3.rarity);
      var0.circle(var1 - 0.6F, var2 - 0.6F, 0.8F, 1509949439);
   }

   private static void sheen(w var0, float var1, float var2, float var3, float var4) {
      var0.roundRectOutlineGradient(
         0.0F,
         0.0F,
         var1,
         var2,
         var3,
         1.0F,
         0.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.55F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.3F)
      );
      float var5 = var4 % 3.2F / 1.2F;
      if (var5 < 1.0F) {
         float var6 = -16.0F + (var1 + 32.0F) * dev.uwuclient.ex.s.SINE_IN_OUT.apply(var5);
         var0.pushClip(0.0F, 0.0F, var1, var2, var3);
         var0.push();
         var0.translate(var6, var2 / 2.0F);
         var0.rotate(0.35F);
         var0.glow(-5.0F, -var2, 10.0F, var2 * 2.0F, 5.0F, 12.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-1451777), 0.16F * (float)Math.sin(Math.PI * var5)));
         var0.pop();
         var0.popClip();
      }
   }

   private static void panel(w var0, float var1, float var2, float var3, f.i var4, float var5) {
      if (!(var5 <= 0.01F)) {
         var0.shadow(0.0F, 0.0F, var1, var2, var3, 9.0F, 0.0F, 0.0F, 1.5F, dev.uwuclient.er.v.withAlpha(-16777216, 0.24F * var5));
         if (var4 == f.i.GLASS) {
            var0.glass(0.0F, 0.0F, var1, var2, var3, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.62F), var5, 1.15F, 0.012F);
         } else {
            var0.roundRect(0.0F, 0.0F, var1, var2, var3, dev.uwuclient.er.v.withAlpha(B0.m32(-16053995), 0.86F * var5));
         }

         var0.roundRectCorners(
            0.0F, 0.0F, var1, var2, var3, dev.uwuclient.er.v.fade(352321535, var5), dev.uwuclient.er.v.fade(184549375, var5), 16777215, 16777215
         );
         var0.roundRectOutlineGradient(
            0.0F, 0.0F, var1, var2, var3, 1.0F, 90.0F, dev.uwuclient.er.v.fade(654311423, var5), dev.uwuclient.er.v.fade(150994943, var5)
         );
      }
   }

   public static enum i {
      GLASS,
      SOLID,
      MINIMAL;
   }

   public static final class j {
      public final List<f.j.v> rows = new ArrayList<>(4);
      public int more;
      float width;
      float height;
      private int moreCount = -1;
      private String moreText = "";

      String moreText() {
         if (this.moreCount != this.more) {
            this.moreCount = this.more;
            this.moreText = "+" + this.more + " more";
         }

         return this.moreText;
      }

      public static final class v {
         public l name;
         public String amount = "";
         public int rarity = -4936494;
         public boolean foil;
         private float amountWidth = -1.0F;

         float amountWidth() {
            if (this.amountWidth < 0.0F) {
               this.amountWidth = this.amount.isEmpty() ? 0.0F : y.SEMIBOLD.width(this.amount, 7.5F, 0.0F);
            }

            return this.amountWidth;
         }
      }
   }

   public static final class s {
      public l name;
      public l score;
      public class_2960 skin;
      public String icon;
      public int health;
      public float bar;
      public float ghost;
      public float gold;
      public float hearts;
      public boolean absorbing;
      public float hurt;
      public boolean low;
      float width;
      float height;

      public float width() {
         return this.width;
      }
   }
}
