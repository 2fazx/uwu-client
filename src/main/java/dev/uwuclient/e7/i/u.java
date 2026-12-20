package dev.uwuclient.e7.i;

import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

final class u {
   private static final float LINE = 58.0F;
   private static final float TILE = 34.0F;
   private static final float REMOVE = 30.0F;
   private static final float NOTE = 44.0F;
   private static final float UNDO_SECONDS = 5.0F;
   private final List<u.v> lines = new ArrayList<>();
   private final z note = z.smooth(0.0F);
   private boolean first = true;
   private float time;

   u() {
      this.sync();
      this.note.snap(this.shown() == 0 ? 1.0F : 0.0F);
   }

   float height() {
      float var1 = 44.0F * this.note.value();

      for (u.v var3 : this.lines) {
         var1 += 58.0F * var3.presence.value();
      }

      return var1;
   }

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5, float var6, float var7) {
      this.time = var1.time;
      this.sync();
      dev.uwuclient.er.w var8 = var1.canvas;
      float var9 = var3;

      for (int var10 = 0; var10 < this.lines.size(); var10++) {
         u.v var11 = this.lines.get(var10);
         float var12 = var11.presence.update(t.PANEL.dt(var1.dt));
         float var13 = 58.0F * Math.max(0.0F, var12);
         var11.seen = var9 + 58.0F > var6 && var9 < var7 && var12 > 0.5F;
         if (var13 > 0.5F && var9 + var13 > var6 - 4.0F && var9 < var7 + 4.0F) {
            var8.pushAlpha(Math.max(0.0F, Math.min(1.0F, var12)));
            this.line(var1, var8, var11, var2, var9 + (1.0F - var12) * 6.0F, var4, var5 && var11.seen);
            if (var10 < this.lines.size() - 1 || this.note.value() > 0.01F) {
               var8.rect(var2, var9 + var13 - 0.5F, var4, 1.0F, 268435455);
            }

            var8.popAlpha();
         }

         var9 += var13;
      }

      float var14 = this.note.target(this.shown() == 0 ? 1.0F : 0.0F).update(t.PANEL.dt(var1.dt));
      if (var14 > 0.01F) {
         var8.pushAlpha(var14);
         float var15 = var9 + 22.0F;
         var8.icon("info", var2 + 8.0F, var15, 13.0F, dev.uwuclient.e7.w.TEXT_3);
         var8.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Keys you bind in a module's settings show up here",
            var2 + 24.0F,
            var15,
            11.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var8.popAlpha();
      }
   }

   private void line(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, u.v var3, float var4, float var5, float var6, boolean var7) {
      dev.uwuclient.a.w.b var8 = var3.binding;
      float var9 = var5 + 29.0F;
      boolean var10 = var3.removedAt >= 0.0F;
      float var11 = var3.fade.target(var10 ? 0.45F : 1.0F).update(t.TOGGLE.dt(var1.dt));
      dev.uwuclient.eb.v var12 = var8.module();
      float var13 = var12 != null && !var12.switchedOn() ? 0.0F : 1.0F;
      var2.pushAlpha(var11);
      B0.m112(var2, var4, var9 - 17.0F, 34.0F, 10.0F, var8.icon(), var13 * (var10 ? 0 : 1), 0.0F);
      var2.popAlpha();
      float var14 = var4 + var6;
      var3.rx = var14 - 30.0F;
      var3.ry = var9 - 15.0F;
      float var15;
      if (var10) {
         var15 = this.undo(var1, var2, var3, var14, var9, var7);
      } else {
         String var16 = var3.button.listening() ? "Press a key…" : B0.m113(var8.get());
         float var17 = Math.max(84.0F, var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var16, 12.0F) + 30.0F);
         float var18 = var14 - 30.0F - 8.0F;
         var3.button.render(var1, var18, var9);
         var15 = var18 - var17;
         if (var8.removable()) {
            this.cross(var1, var2, var3, var7);
         } else {
            var2.icon("lock", var3.rx + 15.0F, var9, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.6F));
         }
      }

      float var21 = var4 + 34.0F + 14.0F;
      float var22 = Math.max(40.0F, var15 - var21 - 14.0F);
      String var23 = var10 ? null : this.clash(var3);
      String var19 = var10 ? "Removed" : (var23 != null ? "Same key as " + var23 : var8.what());
      int var20 = var23 != null ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.PINK, dev.uwuclient.e7.w.TEXT, 0.45F) : dev.uwuclient.e7.w.TEXT_3;
      var2.pushAlpha(var11);
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         B0.m34(dev.uwuclient.er.o.y.MEDIUM, var8.title(), 13.5F, var22, 0.0F),
         var21,
         var9 - 9.0F,
         13.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popAlpha();
      if (var23 != null) {
         var2.icon("triangle-alert", var21 + 6.0F, var9 + 10.0F, 11.0F, var20);
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, var19, 11.5F, var22 - 16.0F, 0.0F),
            var21 + 16.0F,
            var9 + 10.0F,
            11.5F,
            var20,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, var19, 11.5F, var22, 0.0F),
            var21,
            var9 + 10.0F,
            11.5F,
            var20,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void cross(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, u.v var3, boolean var4) {
      boolean var5 = var4 && var1.hover(var3.removeKey, var3.rx, var3.ry, 30.0F, 30.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var6 = var3.removeHover.target(var5 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
      float var7 = var3.rx + 15.0F;
      float var8 = var3.ry + 15.0F;
      var2.circle(var7, var8, 15.0F, dev.uwuclient.er.v.lerp(184549375, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.16F), var6));
      var2.icon("x", var7, var8, 14.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.PINK, var6));
   }

   private float undo(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, u.v var3, float var4, float var5, boolean var6) {
      String var7 = "Undo";
      float var8 = 30.0F;
      float var9 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var7, 12.0F) + 44.0F;
      var3.ux = var4 - var9;
      var3.uy = var5 - var8 / 2.0F;
      var3.uw = var9;
      boolean var10 = var6 && var1.hover(var3.undoKey, var3.ux, var3.uy, var9, var8, dev.uwuclient.e7.e.s.a.HAND);
      float var11 = var3.undoHover.target(var10 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
      float var12 = Math.max(0.0F, 1.0F - (this.time - var3.removedAt) / 5.0F);
      var2.roundRect(var3.ux, var3.uy, var9, var8, var8 / 2.0F, dev.uwuclient.er.v.lerp(318767103, 520093695, var11));
      var2.roundRectOutline(var3.ux, var3.uy, var9, var8, var8 / 2.0F, 1.0F, dev.uwuclient.er.v.lerp(486539263, 788529151, var11));
      var2.pushClip(var3.ux, var3.uy, var9 * var12, var8);
      var2.roundRectOutline(
         var3.ux,
         var3.uy,
         var9,
         var8,
         var8 / 2.0F,
         1.5F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.TEXT, 0.35F), 0.6F + 0.3F * var11)
      );
      var2.popClip();
      var2.icon("undo-2", var3.ux + 17.0F, var5, 13.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var11));
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var7,
         var3.ux + 31.0F,
         var5,
         12.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var11),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      return var3.ux;
   }

   private int shown() {
      int var1 = 0;

      for (u.v var3 : this.lines) {
         if (var3.binding.module() != null && var3.active()) {
            var1++;
         }
      }

      return var1;
   }

   private String clash(u.v var1) {
      int var2 = var1.binding.get();
      if (var2 == -1) {
         return null;
      } else {
         for (u.v var4 : this.lines) {
            if (var4 != var1 && var4.active() && var4.binding.get() == var2) {
               return var4.binding.module() == var1.binding.module() ? var4.binding.what() : var4.binding.title();
            }
         }

         return null;
      }
   }

   private void sync() {
      List<dev.uwuclient.a.w.b> var1 = dev.uwuclient.a.w.bound();
      HashSet var2 = new HashSet();
      int var3 = 0;

      for (dev.uwuclient.a.w.b var5 : var1) {
         var2.add(var5.id());
         int var6 = this.indexOf(var5.id());
         if (var6 < 0) {
            var6 = Math.min(var3, this.lines.size());
            u.v var7 = new u.v(var5);
            if (this.first) {
               var7.presence.snap(1.0F);
            }

            this.lines.add(var6, var7);
         }

         u.v var10 = this.lines.get(var6);
         var10.removedAt = -1.0F;
         var10.gone = false;
         var10.last = var5.get();
         var10.presence.target(1.0F);
         var3 = var6 + 1;
      }

      for (u.v var9 : this.lines) {
         if (!var2.contains(var9.binding.id())) {
            if (var9.removedAt < 0.0F && !var9.gone) {
               if (var9.binding.removable() && var9.binding.get() == -1 && var9.last != -1) {
                  var9.removedAt = this.time;
               } else {
                  var9.gone = true;
               }
            }

            if (var9.gone || this.time - var9.removedAt > 5.0F) {
               var9.presence.target(0.0F);
            }
         }
      }

      this.lines.removeIf(var0 -> var0.presence.target() == 0.0F && var0.presence.value() < 0.01F);
      this.first = false;
   }

   private int indexOf(String var1) {
      for (int var2 = 0; var2 < this.lines.size(); var2++) {
         if (this.lines.get(var2).binding.id().equals(var1)) {
            return var2;
         }
      }

      return -1;
   }

   boolean mouseDown(float var1, float var2) {
      boolean var3 = false;

      for (u.v var5 : this.lines) {
         boolean var6 = var5.seen && var5.presence.target() > 0.0F;
         if (var5.removedAt >= 0.0F) {
            if (var6 && var1 >= var5.ux && var1 <= var5.ux + var5.uw && var2 >= var5.uy && var2 <= var5.uy + 30.0F) {
               var5.binding.set(var5.last);
               B0.m37(dev.uwuclient.or.h.KEY_SET);
               var3 = true;
            }
         } else if (var6 && var5.binding.removable() && var1 >= var5.rx && var1 <= var5.rx + 30.0F && var2 >= var5.ry && var2 <= var5.ry + 30.0F) {
            var5.stopListening();
            var5.binding.set(-1);
            B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
            var3 = true;
         } else if (var6) {
            var3 |= var5.button.mouseDown(var1, var2);
         } else {
            var5.stopListening();
         }
      }

      return var3;
   }

   boolean keyPressed(int var1) {
      for (u.v var3 : this.lines) {
         if (var3.removedAt < 0.0F && var3.button.keyPressed(var1)) {
            return true;
         }
      }

      return false;
   }

   boolean listening() {
      for (u.v var2 : this.lines) {
         if (var2.button.listening()) {
            return true;
         }
      }

      return false;
   }

   void stopListening() {
      for (u.v var2 : this.lines) {
         var2.stopListening();
      }
   }

   private static final class v {
      final dev.uwuclient.a.w.b binding;
      final dev.uwuclient.e7.m.b button;
      final z presence = z.smooth(0.0F);
      final z fade = z.smooth(1.0F);
      final z removeHover = z.smooth(0.0F);
      final z undoHover = z.smooth(0.0F);
      final Object removeKey = new Object();
      final Object undoKey = new Object();
      int last;
      float removedAt = -1.0F;
      boolean gone;
      boolean seen;
      float rx;
      float ry;
      float ux;
      float uy;
      float uw;

      v(dev.uwuclient.a.w.b var1) {
         this.binding = var1;
         this.button = new dev.uwuclient.e7.m.b(var1.key(), var1.setKey());
         this.last = var1.get();
      }

      boolean active() {
         return this.removedAt < 0.0F && !this.gone;
      }

      void stopListening() {
         if (this.button.listening()) {
            this.button.mouseDown(Float.NaN, Float.NaN);
         }
      }
   }
}
