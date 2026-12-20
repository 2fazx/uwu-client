package dev.uwuclient.os;

import dev.uwuclient.loader.api.winter.B0;
import java.util.function.BiConsumer;

final class t extends k {
   private static final float TILE = 96.0F;
   private static final String[] ICONS = new String[]{"sparkles", "copy"};
   private static final String[] TITLES = new String[]{"Blank", "Current setup"};
   private static final String[] LINES = new String[]{"uwu client as new, nothing set up", "Everything you have on now"};
   private final dev.uwuclient.e7.m.h name;
   private final BiConsumer<String, Boolean> create;
   private final o.j cancel = new o.j();
   private final o.j make = new o.j();
   private final Object[] tileKeys = new Object[]{new Object(), new Object()};
   private final dev.uwuclient.ex.z[] tileHover = new dev.uwuclient.ex.z[]{dev.uwuclient.ex.z.smooth(0.0F), dev.uwuclient.ex.z.smooth(0.0F)};
   private final dev.uwuclient.ex.z chosen;
   private final float[] tileX = new float[2];
   private float tileY;
   private float tileW;
   private String draft;
   private int start;

   t(float[] var1, boolean var2, BiConsumer<String, Boolean> var3) {
      super(var1);
      this.create = var3;
      this.start = var2 ? 0 : 1;
      this.chosen = dev.uwuclient.ex.z.snappy(this.start);
      this.draft = i.newName();
      this.name = new dev.uwuclient.e7.m.h(new dev.uwuclient.e7.m.h.u() {
         @Override
         public String get() {
            return t.this.draft;
         }

         @Override
         public void set(String var1) {
            t.this.draft = var1.replace('\n', ' ');
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Config name";
         }
      }).onSubmit(this::submit);
      this.name.focus();
      this.name.selectAll();
   }

   @Override
   float width() {
      return 470.0F;
   }

   @Override
   String title() {
      return "New config";
   }

   @Override
   String subtitle() {
      return "A config keeps your whole setup: modules, settings, HUD and keys.";
   }

   @Override
   float bodyHeight(dev.uwuclient.er.w var1, float var2) {
      return 198.0F;
   }

   @Override
   void body(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      this.name.render(var1, var3, var4 + 16.0F, var5, var6);
      float var7 = var4 + 32.0F + 26.0F;
      o.label(var2, "START FROM", var3, var7, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT);
      this.tileY = var7 + 14.0F;
      this.tileW = (var5 - 12.0F) / 2.0F;
      float var8 = this.chosen.target(this.start).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));

      for (int var9 = 0; var9 < 2; var9++) {
         this.tileX[var9] = var3 + var9 * (this.tileW + 12.0F);
         float var10 = Math.max(0.0F, 1.0F - Math.abs(var8 - var9));
         this.tile(var1, var2, var9, this.tileX[var9], this.tileY, this.tileW, var10, var6);
      }

      String var11 = this.start == 0 ? "Your keybinds and menu settings stay as they are." : "It is in use right away: change things, then press Save.";
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, var11, 11.5F, var5, 0.0F),
         var3,
         this.tileY + 96.0F + 20.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void tile(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, int var3, float var4, float var5, float var6, float var7, boolean var8) {
      boolean var9 = var8 && var1.hover(this.tileKeys[var3], var4, var5, var6, 96.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var10 = this.tileHover[var3].target(var9 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      float var11 = 16.0F;
      if (var7 > 0.01F) {
         var2.glow(var4, var5, var6, 96.0F, var11, 20.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.16F * var7));
      }

      var2.roundRect(
         var4,
         var5,
         var6,
         96.0F,
         var11,
         dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(184549375, 318767103, var10), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.11F), var7)
      );
      var2.roundRectOutline(
         var4,
         var5,
         var6,
         96.0F,
         var11,
         1.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(385875967, 721420287, var10), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.6F), var7)
      );
      k.iconTile(var2, var4 + 14.0F, var5 + 14.0F + 16.0F, 32.0F, ICONS[var3], dev.uwuclient.e7.w.MAGENTA, var7);
      float var12 = var4 + var6 - 14.0F - 8.0F;
      float var13 = var5 + 14.0F + 8.0F;
      var2.roundRectOutline(
         var12 - 8.0F, var13 - 8.0F, 16.0F, 16.0F, 8.0F, 1.2F, dev.uwuclient.er.v.lerp(1090519039, dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), 0.9F), var7)
      );
      if (var7 > 0.01F) {
         var2.circle(var12, var13, 4.5F * var7, dev.uwuclient.er.v.withAlpha(B0.m32(-1783297), var7));
      }

      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         TITLES[var3],
         var4 + 14.0F,
         var5 + 96.0F - 34.0F,
         13.5F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var7, var10)),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, LINES[var3], 11.5F, var6 - 28.0F, 0.0F),
         var4 + 14.0F,
         var5 + 96.0F - 16.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   @Override
   void footer(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      float var7 = o.j.width(var2, "plus", "Create config", 34.0F);
      this.make.render(var1, var4 - var7, var5, 34.0F, "plus", "Create config", o.u.PRIMARY, var6);
      float var8 = o.j.width(var2, null, "Cancel", 34.0F);
      this.cancel.render(var1, var4 - var7 - 8.0F - var8, var5, 34.0F, null, "Cancel", o.u.TEXT, var6);
   }

   @Override
   boolean press(float var1, float var2) {
      if (this.name.mouseDown(var1, var2)) {
         return true;
      } else {
         for (int var3 = 0; var3 < 2; var3++) {
            if (var1 >= this.tileX[var3] && var1 <= this.tileX[var3] + this.tileW && var2 >= this.tileY && var2 <= this.tileY + 96.0F) {
               if (this.start != var3) {
                  this.start = var3;
                  B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
               }

               return true;
            }
         }

         if (this.cancel.hit(var1, var2)) {
            this.cancel.press();
            this.close();
            B0.m37(dev.uwuclient.or.h.COLLAPSE);
            return true;
         } else if (this.make.hit(var1, var2)) {
            this.make.press();
            this.submit();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   void submit() {
      if (!this.closing()) {
         this.close();
         this.create.accept(this.draft, this.start == 0);
      }
   }

   @Override
   boolean key(int var1, boolean var2) {
      if (var1 == 256) {
         return false;
      } else if (this.name.focused()) {
         this.name.keyPressed(var1);
         return true;
      } else if (var1 != 263 && var1 != 262) {
         return false;
      } else {
         this.start = var1 == 263 ? 0 : 1;
         B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
         return true;
      }
   }

   @Override
   void typed(int var1) {
      if (!this.name.focused()) {
         this.name.focus();
      }

      this.name.charTyped(var1);
   }

   @Override
   void mouseDrag(float var1, float var2) {
      this.name.mouseDrag(var1, var2);
   }

   @Override
   void mouseUp() {
      this.name.mouseUp();
   }

   void dev(int var1, String var2) {
      this.start = var1;
      if (var2 != null) {
         this.draft = var2;
      }
   }
}
