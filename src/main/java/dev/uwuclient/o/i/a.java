package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_304;
import net.minecraft.class_315;

public final class a extends dev.uwuclient.o.p {
   private static final float KEY = 22.0F;
   private static final float GAP = 3.0F;
   private static final float SPACE = 11.0F;
   private final dev.uwuclient.eb.k.v mouse = this.bool("mouse", "Mouse buttons", null, true);
   private final dev.uwuclient.eb.k.v space = this.bool("space", "Space bar", null, true);
   private final dev.uwuclient.eb.k.v cps = this.bool("cps", "Show CPS", "Clicks per second on the mouse buttons", true);
   private final dev.uwuclient.eb.k.w accent = this.color("accent", "Accent", "Colour of pressed keys", -7860231, false).followsAccent();
   private final dev.uwuclient.ex.z[] press = new dev.uwuclient.ex.z[7];

   public a() {
      super("keystrokes", "Keystrokes", "Your movement keys and clicks, live", "keyboard", 0.0, 0.45);

      for (int var1 = 0; var1 < this.press.length; var1++) {
         this.press[var1] = dev.uwuclient.ex.z.snappy(0.0F);
      }

      this.background.set(true);
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      float var3 = 47.0F;
      if (this.mouse.enabled()) {
         var3 += 25.0F;
      }

      if (this.space.enabled()) {
         var3 += 14.0F;
      }

      var2[0] = 72.0F;
      var2[1] = var3;
   }

   private boolean down(dev.uwuclient.o.t var1, int var2) {
      class_315 var3 = var1.mc.field_1690;
      if (!var1.live()) {
         float var5 = var1.time % 4.0F;

         return switch (var2) {
            case 0 -> var5 < 1.2F;
            case 1 -> var5 > 1.4F && var5 < 1.9F;
            default -> false;
            case 4 -> (int)(var1.time * 6.0F) % 4 == 0;
         };
      } else {
         class_304 var4 = switch (var2) {
            case 0 -> var3.field_1894;
            case 1 -> var3.field_1913;
            case 2 -> var3.field_1881;
            case 3 -> var3.field_1849;
            case 4 -> var3.field_1886;
            case 5 -> var3.field_1904;
            default -> var3.field_1903;
         };
         return var4.method_1434() && var1.mc.field_1755 == null;
      }
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      for (int var3 = 0; var3 < this.press.length; var3++) {
         this.press[var3].target(this.down(var2, var3) ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var2.dt));
      }

      float var7 = 0.0F;
      this.key(var1, 0, 25.0F, var7, 22.0F, 22.0F, "W", null);
      var7 += 25.0F;
      this.key(var1, 1, 0.0F, var7, 22.0F, 22.0F, "A", null);
      this.key(var1, 2, 25.0F, var7, 22.0F, 22.0F, "S", null);
      this.key(var1, 3, 50.0F, var7, 22.0F, 22.0F, "D", null);
      var7 += 25.0F;
      float var4 = 72.0F;
      if (this.mouse.enabled()) {
         float var5 = (var4 - 3.0F) / 2.0F;
         boolean var6 = this.cps.enabled();
         this.key(var1, 4, 0.0F, var7, var5, 22.0F, "LMB", var6 ? (var2.live() ? B0.m197(0) : 7) + " CPS" : null);
         this.key(var1, 5, var5 + 3.0F, var7, var5, 22.0F, "RMB", var6 ? (var2.live() ? B0.m197(1) : 2) + " CPS" : null);
         var7 += 25.0F;
      }

      if (this.space.enabled()) {
         this.key(var1, 6, 0.0F, var7, var4, 11.0F, null, null);
      }
   }

   private void key(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, String var7, String var8) {
      float var9 = Math.max(0.0F, Math.min(1.0F, this.press[var2].value()));
      float var10 = 1.0F - 0.06F * var9;
      var1.push();
      var1.scaleAround(var10, var3 + var5 / 2.0F, var4 + var6 / 2.0F);
      this.panel(var1, var3, var4, var5, var6, 6.0F);
      if (var9 > 0.01F) {
         int var11 = this.accent.argb();
         var1.glow(var3, var4, var5, var6, 6.0F, 10.0F, dev.uwuclient.er.v.withAlpha(var11, 0.45F * var9));
         var1.pushAlpha(var9);
         var1.roundRectGradient(
            var3, var4, var5, var6, 6.0F, 135.0F, dev.uwuclient.er.v.shade(var11, -0.15F), dev.uwuclient.er.v.lerp(var11, dev.uwuclient.e7.w.MAGENTA, 0.5F)
         );
         var1.roundRectCorners(var3, var4, var5, var6, 6.0F, 872415231, 452984831, 16777215, 16777215);
         var1.popAlpha();
      }

      int var12 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT, -1, var9);
      if (var7 == null) {
         var1.roundRect(var3 + var5 / 2.0F - 10.0F, var4 + var6 / 2.0F - 1.0F, 20.0F, 2.0F, 1.0F, dev.uwuclient.er.v.lerp(-2130706433, -1, var9));
      } else if (var8 == null) {
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            var7,
            var3 + var5 / 2.0F,
            var4 + var6 / 2.0F,
            9.5F,
            var12,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         this.text(
            var1,
            dev.uwuclient.er.o.y.SEMIBOLD,
            var7,
            var3 + var5 / 2.0F,
            var4 + var6 / 2.0F - 3.5F,
            8.5F,
            var12,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.text(
            var1,
            dev.uwuclient.er.o.y.MEDIUM,
            var8,
            var3 + var5 / 2.0F,
            var4 + var6 / 2.0F + 5.0F,
            6.5F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, -419430401, var9),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var1.pop();
   }
}
