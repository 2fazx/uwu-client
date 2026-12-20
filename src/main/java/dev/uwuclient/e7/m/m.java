package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import java.util.List;

public final class m {
   private static final float HEIGHT = 30.0F;
   private static final float PAD = 3.0F;
   private static final float TEXT = 12.0F;
   private static final float ARROW = 26.0F;
   private static final float TRAVEL = 18.0F;
   private final dev.uwuclient.eb.k.y setting;
   private final dev.uwuclient.ex.z slide = dev.uwuclient.ex.z.snappy(1.0F);
   private final dev.uwuclient.ex.z dot;
   private final dev.uwuclient.ex.z hoverLeft = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z hoverRight = dev.uwuclient.ex.z.smooth(0.0F);
   private final Object leftKey = new Object();
   private final Object rightKey = new Object();
   private int shown;
   private int previous = -1;
   private int direction = 1;
   private float x;
   private float y;
   private float w;

   public m(dev.uwuclient.eb.k.y var1) {
      this.setting = var1;
      this.shown = var1.index();
      this.dot = dev.uwuclient.ex.z.snappy(this.shown);
   }

   public float width() {
      float var1 = 0.0F;

      for (String var3 : this.setting.modes()) {
         var1 = Math.max(var1, dev.uwuclient.er.o.y.MEDIUM.width(var3, 12.0F));
      }

      return 52.0F + var1 + 30.0F;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3) {
      dev.uwuclient.er.w var4 = var1.canvas;
      List var5 = this.setting.modes();
      this.w = this.width();
      this.x = var2 - this.w;
      this.y = var3 - 15.0F;
      int var6 = this.setting.index();
      if (var6 != this.shown) {
         this.step(var6, Math.floorMod(var6 - this.shown, var5.size()) <= var5.size() / 2 ? 1 : -1);
      }

      float var7 = this.slide.target(1.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var8 = this.dot.target(this.shown).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      boolean var9 = var1.hover(this.leftKey, this.x, this.y, 26.0F, 30.0F, dev.uwuclient.e7.e.s.a.HAND);
      boolean var10 = !var9 && var1.hover(this.rightKey, this.x + 26.0F, this.y, this.w - 26.0F, 30.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var11 = this.hoverLeft.target(var9 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      float var12 = this.hoverRight.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      var4.roundRect(this.x, this.y, this.w, 30.0F, 15.0F, 318767103);
      var4.roundRectOutline(this.x, this.y, this.w, 30.0F, 15.0F, 1.0F, 352321535);
      var4.circle(this.x + 13.0F + 3.0F, var3, 10.0F, dev.uwuclient.er.v.withAlpha(-1, 0.07F * var11));
      var4.circle(this.x + this.w - 13.0F - 3.0F, var3, 10.0F, dev.uwuclient.er.v.withAlpha(-1, 0.07F * var12));
      var4.icon("chevron-left", this.x + 13.0F + 3.0F, var3, 14.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var11));
      var4.icon(
         "chevron-right", this.x + this.w - 13.0F - 3.0F, var3, 14.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var12)
      );
      float var13 = this.x + 26.0F + 3.0F;
      float var14 = this.w - 58.0F;
      float var15 = 24.0F;
      float var16 = this.y + 3.0F;
      var4.glow(var13, var16, var14, var15, var15 / 2.0F, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.3F));
      var4.roundRectGradient(var13, var16, var14, var15, var15 / 2.0F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.PURPLE);
      var4.roundRectCorners(var13, var16, var14, var15, var15 / 2.0F, 721420287, 721420287, 16777215, 16777215);
      var4.pushClip(var13, var16, var14, var15, var15 / 2.0F);
      float var17 = var13 + var14 / 2.0F;
      float var18 = var3 - 1.5F;
      if (this.previous >= 0 && var7 < 1.0F) {
         var4.pushAlpha(1.0F - Math.max(0.0F, var7));
         var4.text(
            dev.uwuclient.er.o.y.MEDIUM,
            (CharSequence)var5.get(this.previous),
            var17 - this.direction * 18.0F * var7,
            var18,
            12.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var4.popAlpha();
      }

      var4.pushAlpha(Math.min(1.0F, Math.max(0.0F, var7)));
      var4.text(
         dev.uwuclient.er.o.y.MEDIUM,
         (CharSequence)var5.get(this.shown),
         var17 + this.direction * 18.0F * (1.0F - var7),
         var18,
         12.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var4.popAlpha();
      var4.popClip();
      float var19 = 4.5F;
      float var20 = var16 + var15 - 4.5F;
      float var21 = var17 - (var5.size() - 1) * var19 / 2.0F;

      for (int var22 = 0; var22 < var5.size(); var22++) {
         var4.circle(var21 + var22 * var19, var20, 0.9F, 1509949439);
      }

      var4.roundRect(var21 + var8 * var19 - 2.6F, var20 - 0.9F, 5.2F, 1.8F, 0.9F, -1);
   }

   public boolean mouseDown(float var1, float var2) {
      if (!(var1 < this.x) && !(var1 > this.x + this.w) && !(var2 < this.y) && !(var2 > this.y + 30.0F)) {
         int var3 = var1 < this.x + 26.0F + 3.0F ? -1 : 1;
         this.setting.select(this.setting.index() + var3);
         this.step(this.setting.index(), var3);
         B0.m37(dev.uwuclient.or.h.TAB);
         return true;
      } else {
         return false;
      }
   }

   private void step(int var1, int var2) {
      this.previous = this.shown;
      this.shown = var1;
      this.direction = var2;
      this.slide.snap(0.0F).target(1.0F);
   }
}
