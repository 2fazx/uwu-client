package dev.uwuclient.packages.duels.ed;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Locale;

final class x {
   static final float H = 18.0F;
   private static final float R = 6.5F;
   private static final float INSET = 3.0F;
   private static final float PAD = 7.0F;
   private static final float TEXT = 8.5F;
   private static final float NUMBER = 9.0F;
   static final int DANGER = -41852;
   static final int GOLD = -11654;
   private final z width = z.snappy(18.0F);
   private final z lethal = z.smooth(0.0F);
   private final z hearts = z.snappy(0.0F);
   private p.f danger = p.f.NONE;
   private boolean totem;

   void show(p.f var1, float var2, boolean var3, boolean var4) {
      this.danger = var1;
      this.totem = var4;
      this.hearts.target(var2);
      this.lethal.target(var3 ? 1.0F : 0.0F);
      this.width.target(this.measure(var3));
   }

   void snap() {
      this.width.snap(this.width.target());
      this.lethal.snap(this.lethal.target());
      this.hearts.snap(this.hearts.target());
   }

   void update(float var1) {
      this.width.update(var1);
      this.lethal.update(var1);
      this.hearts.update(var1);
   }

   float width() {
      return Math.max(18.0F, this.width.value());
   }

   private static float textX() {
      return 20.0F;
   }

   private boolean fall() {
      return this.danger == p.f.FALL;
   }

   private static String hearts(float var0) {
      return String.format(Locale.ROOT, "%.1f", Math.max(0.0F, var0));
   }

   private String chip() {
      return this.totem && this.danger != p.f.VOID ? "POP" : "KILL";
   }

   private float chipWidth() {
      return y.BOLD.width(this.chip(), 6.0F, 0.08F) + 8.0F;
   }

   private float measure(boolean var1) {
      float var2 = textX();
      if (this.fall()) {
         var2 += y.SEMIBOLD.width(hearts(this.hearts.target()), 9.0F, 0.0F) + 2.0F + y.SEMIBOLD.width("♥", 7.5F, 0.0F);
      } else {
         var2 += y.MEDIUM.width(this.danger.label, 8.5F, 0.0F);
      }

      if (var1) {
         var2 += 5.0F + this.chipWidth();
      }

      return var2 + 7.0F;
   }

   void draw(w var1) {
      float var2 = this.width();
      float var3 = this.lethal.value();
      int var4 = this.totem && this.danger != p.f.VOID ? -11654 : -41852;
      var1.push();
      var1.translate(-var2 / 2.0F, -18.0F);
      var1.shadow(0.0F, 0.0F, var2, 18.0F, 6.5F, 9.0F, 0.0F, 0.0F, 1.5F, v.withAlpha(-16777216, 0.24F));
      var1.glass(0.0F, 0.0F, var2, 18.0F, 6.5F, v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
      var1.roundRectCorners(0.0F, 0.0F, var2, 18.0F, 6.5F, 352321535, 184549375, 16777215, 16777215);
      var1.roundRectOutlineGradient(0.0F, 0.0F, var2, 18.0F, 6.5F, 1.0F, 90.0F, 654311423, 150994943);
      if (var3 > 0.01F) {
         var1.glow(0.0F, 0.0F, var2, 18.0F, 6.5F, 10.0F, v.withAlpha(var4, 0.16F * var3));
         var1.roundRectOutline(0.0F, 0.0F, var2, 18.0F, 6.5F, 1.0F, v.withAlpha(var4, 0.6F * var3));
      }

      var1.pushClip(0.0F, 0.0F, var2, 18.0F, 6.5F);
      float var5 = 12.0F;
      float var6 = 3.5F;
      var1.roundRectGradient(3.0F, 3.0F, var5, var5, var6, 135.0F, v.withAlpha(-41852, 0.7F), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.55F));
      var1.icon(this.danger.icon, 3.0F + var5 / 2.0F, 3.0F + var5 / 2.0F, var5 * 0.62F, dev.uwuclient.e7.w.TEXT);
      var1.roundRectOutline(3.0F, 3.0F, var5, var5, var6, 1.0F, 788529151);
      float var7 = 8.75F;
      float var8 = textX();
      if (this.fall()) {
         var8 += var1.text(
               y.SEMIBOLD, hearts(this.hearts.value()), var8, var7, 9.0F, v.lerp(dev.uwuclient.e7.w.TEXT, var4, var3), b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            )
            + 2.0F;
         var8 += var1.text(y.SEMIBOLD, "♥", var8, var7, 7.5F, -41852, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      } else {
         var8 += var1.text(
            y.MEDIUM, this.danger.label, var8, var7 + 0.25F, 8.5F, v.lerp(dev.uwuclient.e7.w.TEXT, var4, var3 * 0.6F), b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
      }

      if (var3 > 0.01F) {
         float var9 = this.chipWidth();
         float var10 = var8 + 5.0F;
         float var11 = 10.0F;
         var1.pushAlpha(var3);
         var1.roundRect(var10, var7 - var11 / 2.0F, var9, var11, 3.5F, v.withAlpha(var4, 0.2F));
         var1.roundRectOutline(var10, var7 - var11 / 2.0F, var9, var11, 3.5F, 1.0F, v.withAlpha(var4, 0.55F));
         var1.text(y.BOLD, this.chip(), var10 + var9 / 2.0F, var7 + 0.25F, 6.0F, var4, b.CENTER, dev.uwuclient.er.o.z.MIDDLE, 0.08F);
         var1.popAlpha();
      }

      var1.popClip();
      var1.pop();
   }

}
