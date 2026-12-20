package dev.uwuclient.o.i;

import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;

public final class p extends dev.uwuclient.o.p {
   private static final float WIDTH = 150.0F;
   private static final float MAX_WIDTH = 240.0F;
   private static final float HEIGHT = 32.0F;
   private static final float SPACING = 5.0F;
   private static final float APPEAR = 0.35F;
   private final dev.uwuclient.eb.k.t duration = this.number(
      "duration", "Duration", "How long a notification stays", 2.5, 1.5, 6.0, 0.5, dev.uwuclient.eb.k.t.j.unit("s")
   );
   private final List<dev.uwuclient.o.d.t> visible = new ArrayList<>();
   private float width = 150.0F;

   public p() {
      super("notifications", "Notifications", "A quiet message when a keybind toggles a module", "bell", 1.0, 1.0);
      this.enabledByDefault();
   }

   private void collect(dev.uwuclient.o.t var1) {
      this.visible.clear();
      dev.uwuclient.o.d.prune(var1.time, this.duration.floatValue());
      this.visible.addAll(dev.uwuclient.o.d.toasts());
      if (this.visible.isEmpty() && var1.editing) {
         this.visible.add(new dev.uwuclient.o.d.t("Freelook", "Enabled", "scan-eye", true, var1.time - 1.0F));
      }
   }

   @Override
   protected boolean hasContent(dev.uwuclient.o.t var1) {
      this.collect(var1);
      return !this.visible.isEmpty();
   }

   @Override
   protected void measure(dev.uwuclient.o.t var1, float[] var2) {
      this.collect(var1);
      int var3 = Math.max(1, this.visible.size());
      float var4 = 0.0F;

      for (dev.uwuclient.o.d.t var6 : this.visible) {
         var4 = Math.max(var4, Math.max(dev.uwuclient.er.o.y.SEMIBOLD.width(var6.title(), 9.5F), dev.uwuclient.er.o.y.MEDIUM.width(var6.message(), 8.5F)));
      }

      this.width = Math.clamp(32.0F + var4 + 10.0F, 150.0F, 240.0F);
      var2[0] = this.width;
      var2[1] = var3 * 32.0F + (var3 - 1) * 5.0F;
   }

   @Override
   protected void render(dev.uwuclient.er.w var1, dev.uwuclient.o.t var2) {
      boolean var3 = this.rightSide(var2);
      boolean var4 = this.bottomSide(var2);
      float var5 = this.contentHeight();
      float var6 = this.duration.floatValue();

      for (int var7 = 0; var7 < this.visible.size(); var7++) {
         dev.uwuclient.o.d.t var8 = this.visible.get(var7);
         float var9 = var8.lifetime(var6);
         float var10 = (var2.time - var8.createdAt()) * dev.uwuclient.ex.t.MENU.speed();
         boolean var11 = var2.editing && dev.uwuclient.o.d.toasts().isEmpty();
         float var12 = var11 ? 1.0F : dev.uwuclient.ex.s.EMPHASIZED.apply(Math.min(1.0F, var10 / 0.35F));
         float var13 = var11 ? 1.0F : 1.0F - dev.uwuclient.ex.s.ACCELERATE.apply(Math.max(0.0F, Math.min(1.0F, (var10 - var9) / 0.35F)));
         float var14 = var12 * var13;
         if (!(var14 <= 0.01F)) {
            float var15 = var4 ? var5 - 32.0F - var7 * 37.0F : var7 * 37.0F;
            float var16 = (1.0F - var12) * 36.0F * (var3 ? 1 : -1) + (1.0F - var13) * 12.0F * (var3 ? 1 : -1);
            var1.push();
            var1.translate(var16, 0.0F);
            var1.pushAlpha(var14);
            this.toast(var1, var8, var15, var11 ? 0.6F : Math.max(0.0F, 1.0F - var10 / var9));
            var1.popAlpha();
            var1.pop();
         }
      }
   }

   private void toast(dev.uwuclient.er.w var1, dev.uwuclient.o.d.t var2, float var3, float var4) {
      this.panel(var1, 0.0F, var3, this.width, 32.0F, 9.0F);
      B0.m112(var1, 7.0F, var3 + 7.0F, 18.0F, 6.0F, var2.icon(), var2.positive() ? 1.0F : 0.0F, 0.0F);
      this.text(
         var1,
         dev.uwuclient.er.o.y.SEMIBOLD,
         var2.title(),
         32.0F,
         var3 + 12.0F,
         9.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      this.text(
         var1,
         dev.uwuclient.er.o.y.MEDIUM,
         var2.message(),
         32.0F,
         var3 + 22.5F,
         8.5F,
         var2.positive() ? dev.uwuclient.e7.w.PURPLE : dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var5 = (this.width - 18.0F) * var4;
      if (var5 > 1.0F) {
         var1.roundRectGradient(9.0F, var3 + 32.0F - 3.0F, var5, 1.4F, 0.7F, 0.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
      }
   }
}
