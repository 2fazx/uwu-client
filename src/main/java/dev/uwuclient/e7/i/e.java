package dev.uwuclient.e7.i;

import dev.uwuclient.e7.m.p;
import dev.uwuclient.eb.v;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

final class e {
   private static final float WIDTH = 560.0F;
   private static final float INPUT_H = 52.0F;
   private static final float ROW_H = 50.0F;
   private static final int MAX_RESULTS = 7;
   private final z open = new z(0.0F, 320.0F, 34.0F);
   private final z highlight = z.snappy(0.0F);
   private final z caretMove = z.snappy(0.0F);
   private final StringBuilder query = new StringBuilder();
   private final List<v> results = new ArrayList<>();
   private final Map<v, p> switches = new HashMap<>();
   private final Object[] rowKeys = new Object[7];
   private boolean active;
   private int selected;
   private float lastType = -10.0F;
   private float resultsStart;
   private float x;
   private float inputY;
   private float listY;

   e() {
      for (int var1 = 0; var1 < 7; var1++) {
         this.rowKeys[var1] = new Object();
      }
   }

   boolean active() {
      return this.active;
   }

   boolean visible() {
      return this.active || this.open.value() > 0.01F;
   }

   void show(float var1) {
      if (!this.active) {
         this.active = true;
         this.open.target(1.0F);
         this.query.setLength(0);
         this.refresh(var1);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   void hide() {
      if (this.active) {
         this.active = false;
         this.open.target(0.0F);
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
      }
   }

   private void refresh(float var1) {
      String var2 = this.query.toString().trim().toLowerCase(Locale.ROOT);
      ArrayList var3 = new ArrayList();

      for (v var5 : dev.uwuclient.eb.y.all()) {
         if (dev.uwuclient.eb.y.shown(var5.category())) {
            int var6 = var2.isEmpty() ? 0 : score(var2, var5);
            if (var6 >= 0) {
               var3.add(new e.b(var5, var6));
            }
         }
      }

      var3.sort(Comparator.<e.b>comparingInt(var0 -> -var0.score).thenComparing(var0 -> var0.module.name()));
      this.results.clear();

      for (int var7 = 0; var7 < var3.size() && var7 < 7; var7++) {
         this.results.add(((e.b)var3.get(var7)).module);
      }

      this.selected = 0;
      this.resultsStart = var1;
   }

   static int score(String var0, v var1) {
      int var2 = Math.max(fuzzy(var0, var1.name().toLowerCase(Locale.ROOT)), fuzzy(var0, B0.m50(var1.name()).toLowerCase(Locale.ROOT)));
      if (var2 >= 0) {
         var2 += 1000;
      }

      int var3 = Math.max(
         fuzzy(var0, var1.category().displayName.toLowerCase(Locale.ROOT)), fuzzy(var0, B0.m50(var1.category().displayName).toLowerCase(Locale.ROOT))
      );
      if (var3 >= 0) {
         var2 = Math.max(var2, 300 + var3 / 2);
      }

      int var4 = !var1.description().toLowerCase(Locale.ROOT).contains(var0) && !B0.m50(var1.description()).toLowerCase(Locale.ROOT).contains(var0) ? -1 : 200;
      return Math.max(var2, var4);
   }

   private static int fuzzy(String var0, String var1) {
      if (var1.startsWith(var0)) {
         return 900 - var1.length();
      } else {
         int var2 = var1.indexOf(var0);
         if (var2 >= 0) {
            boolean var10 = var1.charAt(var2 - 1) == ' ' || var1.charAt(var2 - 1) == '-';
            return (var10 ? 800 : 600) - var2;
         } else {
            int var3 = 0;
            int var4 = 0;
            int var5 = 0;

            for (int var6 = 0; var6 < var0.length(); var6++) {
               char var7 = var0.charAt(var6);
               int var8 = var1.indexOf(var7, var4);
               if (var8 < 0) {
                  return -1;
               }

               boolean var9 = var8 == 0 || var1.charAt(var8 - 1) == ' ';
               var5 = var8 == var4 ? var5 + 1 : 0;
               var3 += 1 + (var9 ? 12 : 0) + var5 * 6;
               var4 = var8 + 1;
            }

            return var3;
         }
      }
   }

   void render(dev.uwuclient.e7.e.s var1) {
      float var2 = this.open.update(t.MENU.dt(var1.dt));
      if (!(var2 <= 0.01F) || this.active) {
         dev.uwuclient.er.w var3 = var1.canvas;
         float var4 = var3.width();
         float var5 = var3.height();
         float var6 = Math.max(0.0F, Math.min(1.0F, var2));
         var3.rect(0.0F, 0.0F, var4, var5, dev.uwuclient.er.v.withAlpha(B0.m32(-16514294), 0.35F * var6));
         var3.captureBackdrop();
         this.x = var4 / 2.0F - 280.0F;
         this.inputY = 70.0F - (1.0F - var6) * 16.0F;
         var3.pushAlpha(var6);
         B0.m33(var3, this.x, this.inputY, 560.0F, 52.0F, 26.0F, 1.0F, 0.45F);
         var3.snowLedge(e.class, this.x, this.inputY, 560.0F, 52.0F, 26.0F);
         var3.icon("search", this.x + 28.0F, this.inputY + 26.0F, 18.0F, dev.uwuclient.e7.w.PURPLE);
         float var7 = this.x + 52.0F;
         float var8 = this.inputY + 26.0F;
         String var9 = this.query.toString();
         float var10 = dev.uwuclient.er.o.y.MEDIUM.measure(var9, 16.0F, 0.0F);
         if (var9.isEmpty()) {
            var3.text(
               dev.uwuclient.er.o.y.MEDIUM,
               "Search modules…",
               var7,
               var8,
               16.0F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         } else {
            B0.m35();
            var3.text(dev.uwuclient.er.o.y.MEDIUM, var9, var7, var8, 16.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
            B0.m36();
         }

         float var11 = this.caretMove.target(var10).update(t.TOGGLE.dt(var1.dt));
         float var12 = var1.time - this.lastType < 0.5F ? 1.0F : 0.5F + 0.5F * (float)Math.cos((var1.time - this.lastType - 0.5F) * 5.5F);
         var3.roundRect(var7 + var11 + 1.5F, var8 - 10.0F, 2.0F, 20.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, Math.max(0.0F, var12)));
         B0.m93(var3, "Esc", this.x + 560.0F - 22.0F - 30.0F, var8, 9.5F, dev.uwuclient.e7.w.TEXT_2);
         this.listY = this.inputY + 52.0F + 12.0F;
         if (this.results.isEmpty()) {
            float var13 = 64.0F;
            B0.m33(var3, this.x, this.listY, 560.0F, var13, 20.0F, 1.0F, 0.0F);
            String var14 = B0.m50("No modules match “%s”").replace("%s", var9);
            B0.m35();
            var3.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var14,
               this.x + 280.0F,
               this.listY + var13 / 2.0F,
               13.0F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
         } else {
            float var16 = this.results.size() * 50.0F + 12.0F;
            B0.m33(var3, this.x, this.listY, 560.0F, var16, 20.0F, 1.0F, 0.0F);
            float var17 = this.highlight.target(this.selected * 50.0F).update(t.HOVER.dt(var1.dt));
            var3.roundRect(this.x + 6.0F, this.listY + 6.0F + var17, 548.0F, 50.0F, 14.0F, 352321535);
            var3.roundRectOutline(this.x + 6.0F, this.listY + 6.0F + var17, 548.0F, 50.0F, 14.0F, 1.0F, 352321535);

            for (int var15 = 0; var15 < this.results.size(); var15++) {
               this.row(var1, var3, var15, this.listY + 6.0F + var15 * 50.0F);
            }
         }

         var3.popAlpha();
      }
   }

   private void row(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, int var3, float var4) {
      v var5 = this.results.get(var3);
      float var6 = dev.uwuclient.ex.s.EMPHASIZED
         .apply(Math.max(0.0F, Math.min(1.0F, ((var1.time - this.resultsStart) * t.CASCADE.speed() - var3 * 0.02F) / 0.3F)));
      if (var1.hover(this.rowKeys[var3], this.x + 6.0F, var4, 548.0F, 50.0F, dev.uwuclient.e7.e.s.a.HAND) && this.selected != var3) {
         this.selected = var3;
      }

      var2.pushAlpha(var6);
      float var7 = (1.0F - var6) * 6.0F;
      boolean var8 = var3 == this.selected;
      B0.m112(var2, this.x + 18.0F, var4 + 9.0F + var7, 32.0F, 10.0F, var5.icon(), var5.switchedOn() ? 1.0F : 0.0F, var8 ? 1.0F : 0.0F);
      float var9 = this.x + 560.0F - 22.0F;
      float var10 = (var5.toggleable() ? var9 - 38.0F - 14.0F : (var5 instanceof dev.uwuclient.eb.t.y ? var9 : var9 - 16.0F - 12.0F)) - (this.x + 62.0F);
      var2.textEllipsized(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var5.name(),
         this.x + 62.0F,
         var4 + 18.0F + var7,
         14.0F,
         var10,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      String var11 = var5 instanceof dev.uwuclient.eb.t.y var12 ? var12.buttonText() : var5.description();
      var2.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m50(var5.category().displayName) + "  ·  " + B0.m50(var11),
         this.x + 62.0F,
         var4 + 35.0F + var7,
         11.0F,
         var10,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      if (var5.toggleable()) {
         p var13 = this.switches.computeIfAbsent(var5, var0 -> new p(var0.switchedOn()));
         var13.render(var1, var9 - 38.0F, var4 + 25.0F - 11.0F + var7, 38.0F, 22.0F, var5.switchedOn(), var8, false);
      } else if (!(var5 instanceof dev.uwuclient.eb.t.y)) {
         var2.icon("chevron-right", var9 - 8.0F, var4 + 25.0F + var7, 16.0F, var8 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3);
      }

      var2.popAlpha();
   }

   e.k charTyped(int var1, float var2) {
      if (this.active && !Character.isISOControl(var1)) {
         if (this.query.length() < 40) {
            this.query.appendCodePoint(var1);
            this.lastType = var2;
            this.refresh(var2);
            B0.m37(dev.uwuclient.or.h.TYPE);
         }

         return e.k.NONE;
      } else {
         return e.k.NONE;
      }
   }

   e.k keyPressed(int var1, boolean var2, boolean var3, float var4) {
      if (!this.active) {
         return e.k.NONE;
      } else {
         switch (var1) {
            case 256:
               this.hide();
               return new e.k(null, true);
            case 257:
            case 335:
               return this.activate(var2);
            case 258:
            case 264:
               this.move(var2 && var1 == 258 ? -1 : 1);
               break;
            case 259:
               if (this.query.isEmpty()) {
                  this.hide();
                  return new e.k(null, true);
               }

               if (var3) {
                  this.query.setLength(0);
               } else {
                  this.query.setLength(this.query.offsetByCodePoints(this.query.length(), -1));
               }

               this.lastType = var4;
               this.refresh(var4);
               B0.m92(dev.uwuclient.or.h.TYPE, 0.9F);
               break;
            case 262:
               if (!this.results.isEmpty()) {
                  v var5 = this.results.get(this.selected);
                  if (var5 instanceof dev.uwuclient.eb.t.y) {
                     return e.k.NONE;
                  }

                  this.hide();
                  return new e.k(var5, true);
               }
               break;
            case 265:
               this.move(-1);
         }

         return e.k.NONE;
      }
   }

   private void move(int var1) {
      if (!this.results.isEmpty()) {
         int var2 = Math.max(0, Math.min(this.results.size() - 1, this.selected + var1));
         if (var2 != this.selected) {
            this.selected = var2;
            B0.m37(dev.uwuclient.or.h.HOVER);
         }
      }
   }

   private e.k activate(boolean var1) {
      if (this.results.isEmpty()) {
         B0.m37(dev.uwuclient.or.h.DENY);
         return e.k.NONE;
      } else {
         v var2 = this.results.get(this.selected);
         if (var2 instanceof dev.uwuclient.eb.t.y var3) {
            if (!var1) {
               var3.activate();
            }

            return e.k.NONE;
         } else if (!var1 && var2.toggleable()) {
            var2.toggle();
            B0.m37(var2.switchedOn() ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
            return e.k.NONE;
         } else {
            this.hide();
            return new e.k(var2, true);
         }
      }
   }

   e.k mouseDown(float var1, float var2, int var3) {
      if (!this.active) {
         return e.k.NONE;
      } else if (var1 >= this.x && var1 <= this.x + 560.0F && var2 >= this.listY && var2 <= this.listY + this.results.size() * 50.0F + 12.0F) {
         int var4 = (int)((var2 - this.listY - 6.0F) / 50.0F);
         if (var4 >= 0 && var4 < this.results.size()) {
            this.selected = var4;
            return var3 != 0 && this.results.get(var4) instanceof dev.uwuclient.eb.t.y ? e.k.NONE : this.activate(var3 == 1);
         } else {
            return e.k.NONE;
         }
      } else if (var1 >= this.x && var1 <= this.x + 560.0F && var2 >= this.inputY && var2 <= this.inputY + 52.0F) {
         return e.k.NONE;
      } else {
         this.hide();
         return new e.k(null, true);
      }
   }

   private record b(v module, int score) {
   }

   record k(v openSettings, boolean close) {
      static final e.k NONE = new e.k(null, false);
   }
}
