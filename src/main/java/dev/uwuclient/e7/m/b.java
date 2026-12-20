package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public final class b {
   private static final float HEIGHT = 30.0F;
   private final IntSupplier key;
   private final IntConsumer setKey;
   private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z listen = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z width = dev.uwuclient.ex.z.snappy(0.0F);
   private boolean listening;
   private float x;
   private float y;
   private float w;

   public b(dev.uwuclient.eb.v var1) {
      this(var1::key, var1::setKey);
   }

   public b(IntSupplier var1, IntConsumer var2) {
      this.key = var1;
      this.setKey = var2;
   }

   public boolean listening() {
      return this.listening;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3) {
      dev.uwuclient.er.w var4 = var1.canvas;
      String var5 = this.listening ? "Press a key…" : B0.m113(this.key.getAsInt());
      float var6 = Math.max(84.0F, var4.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5, 12.0F) + 30.0F);
      if (this.width.value() == 0.0F) {
         this.width.snap(var6);
      }

      this.w = this.width.target(var6).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      this.x = var2 - this.w;
      this.y = var3 - 15.0F;
      boolean var7 = var1.hover(this, this.x, this.y, this.w, 30.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var8 = this.hover.target(var7 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      float var9 = this.listen.target(this.listening ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
      float var10 = 0.55F + 0.45F * (float)Math.sin(var1.time * 6.0);
      if (var9 > 0.01F) {
         var4.glow(this.x, this.y, this.w, 30.0F, 10.0F, 16.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.35F * var9 * var10));
      }

      var4.roundRect(
         this.x,
         this.y,
         this.w,
         30.0F,
         10.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(318767103, 486539263, var8), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F), var9)
      );
      var4.roundRectOutline(
         this.x,
         this.y,
         this.w,
         30.0F,
         10.0F,
         1.0F,
         dev.uwuclient.er.v.lerp(
            dev.uwuclient.er.v.lerp(486539263, 872415231, var8), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F + 0.5F * var10), var9
         )
      );
      int var11 = this.listening ? dev.uwuclient.e7.w.TEXT : (this.key.getAsInt() == -1 ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.e7.w.TEXT);
      var4.text(dev.uwuclient.er.o.y.SEMIBOLD, var5, this.x + this.w / 2.0F, var3, 12.0F, var11, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
   }

   public boolean mouseDown(float var1, float var2) {
      if (var1 >= this.x && var1 <= this.x + this.w && var2 >= this.y && var2 <= this.y + 30.0F) {
         this.listening = !this.listening;
         B0.m37(dev.uwuclient.or.h.CLICK);
         return true;
      } else {
         if (this.listening) {
            this.listening = false;
         }

         return false;
      }
   }

   public boolean keyPressed(int var1) {
      if (!this.listening) {
         return false;
      } else {
         this.listening = false;
         if (var1 == 256) {
            B0.m37(dev.uwuclient.or.h.CLICK);
         } else if (var1 != 259 && var1 != 261) {
            this.setKey.accept(var1);
            B0.m37(dev.uwuclient.or.h.KEY_SET);
         } else {
            this.setKey.accept(-1);
            B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
         }

         return true;
      }
   }
}
