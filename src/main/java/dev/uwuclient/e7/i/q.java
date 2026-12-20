package dev.uwuclient.e7.i;

import dev.uwuclient.eb.v;
import dev.uwuclient.ex.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_310;

final class q {
   static final float TOP = 150.0F;
   private static final float GAP = 16.0F;
   private static final float MIN_CARD = 240.0F;
   private static final float ENTER = 0.42F;
   private static final float EXIT = 0.16F;
   private static final String BOTS_TAGLINE = "Bots that play the whole fight for you";
   private static int combatTab;
   private final Map<v, w> cards = new HashMap<>();
   private final List<w> current = new ArrayList<>();
   private final List<w> outgoing = new ArrayList<>();
   private final float[][] outgoingRects = new float[64][2];
   private dev.uwuclient.eb.b category;
   private float enterTime;
   private float exitTime = -10.0F;
   private float enterDelay;
   private int direction;
   private final z scroll = z.smooth(0.0F);
   private float scrollTarget;
   private float maxScroll;
   private float areaX;
   private float areaY;
   private float areaW;
   private float areaH;
   private w pressed;
   private w hidden;
   private final float[] editButton = new float[4];
   private final z editHover = z.smooth(0.0F);
   private final dev.uwuclient.os.s combatTabs = new dev.uwuclient.os.s(new String[]{"Modules", "Bots"}, new String[]{"swords", "bot"}, true);
   private final z tabFade;
   private boolean tabs;
   private boolean tabsShown;
   private float lastTime;
   private w target;

   q() {
      this.tabFade = z.smooth(combatTab);
   }

   dev.uwuclient.eb.b category() {
      return this.category;
   }

   void show(dev.uwuclient.eb.b var1, float var2, int var3, float var4) {
      if (var1 != this.category) {
         this.category = var1;
         this.tabs = false;
         if (var1 == dev.uwuclient.eb.b.COMBAT) {
            for (v var6 : dev.uwuclient.eb.y.of(var1)) {
               this.tabs |= var6 instanceof dev.uwuclient.o_.z;
            }
         }

         this.fill(var2, var3, var4);
      }
   }

   void reveal(v var1, float var2) {
      int var3 = var1 instanceof dev.uwuclient.o_.z ? 1 : 0;
      if (var1.category() == dev.uwuclient.eb.b.COMBAT && var3 != combatTab) {
         int var4 = Integer.signum(var3 - combatTab);
         combatTab = var3;
         if (this.category == dev.uwuclient.eb.b.COMBAT && this.tabs) {
            this.fill(var2, var4, 0.04F);
         }
      }
   }

   private void fill(float var1, int var2, float var3) {
      this.outgoing.clear();

      for (int var4 = 0; var4 < this.current.size() && var4 < this.outgoingRects.length; var4++) {
         w var5 = this.current.get(var4);
         this.outgoing.add(var5);
         this.outgoingRects[var4][0] = var5.x;
         this.outgoingRects[var4][1] = var5.y;
      }

      this.exitTime = var1;
      this.current.clear();
      boolean var7 = this.tabs && combatTab == 1;

      for (v var6 : dev.uwuclient.eb.y.of(this.category)) {
         if (var6 instanceof dev.uwuclient.o_.z == var7) {
            this.current.add(this.cards.computeIfAbsent(var6, w::new));
         }
      }

      this.enterTime = var1;
      this.enterDelay = var3;
      this.direction = var2;
      this.scroll.snap(0.0F);
      this.scrollTarget = 0.0F;
   }

   void hide(w var1) {
      this.hidden = var1;
   }

   w card(v var1) {
      return this.cards.get(var1);
   }

   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, boolean var4) {
      if (this.category != null && !(var2 <= 0.01F)) {
         float var5 = var4 ? smooth((var2 - 0.45F) / 0.4F) : smooth(var2 * 1.6F - 0.3F);
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var6.width();
         float var8 = var6.height();
         float var9 = Math.max(32.0F, Math.min(72.0F, var7 * 0.045F));
         this.areaX = var9;
         this.areaW = var7 - var9 * 2.0F;
         this.areaY = 150.0F;
         this.areaH = var8 - 150.0F - 46.0F;
         float var10 = smooth((var2 - 0.5F) / 0.5F) * var3;
         this.editButton[2] = 0.0F;
         this.tabsShown = false;
         this.lastTime = var1.time;
         if (var10 > 0.01F && this.category != dev.uwuclient.eb.b.PROFILE && this.category != dev.uwuclient.eb.b.CONFIGS) {
            this.header(var1, var6, var9, var7, var10);
            String var11 = this.category == dev.uwuclient.eb.b.CLIENT
               ? "Click a page to open  ·  Right-click a module for settings  ·  Esc for the orbit"
               : "Click to toggle  ·  Right-click for settings  ·  Esc for the orbit";
            var6.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var11,
               var7 / 2.0F,
               var8 - 24.0F,
               10.5F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, var10),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         int var26 = Math.max(2, Math.min(5, (int)((this.areaW + 16.0F) / 256.0F)));
         float var12 = (this.areaW - 16.0F * (var26 - 1)) / var26;
         int var13 = (this.current.size() + var26 - 1) / var26;
         float var14 = var13 * 128.0F - 16.0F + 12.0F;
         this.maxScroll = Math.max(0.0F, var14 - this.areaH);
         this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
         float var15 = this.scroll.target(this.scrollTarget).update(t.MENU.dt(var1.dt));
         var6.pushClip(0.0F, this.areaY - 14.0F, var7, this.areaH + 30.0F);
         float var16 = (var1.time - this.exitTime) * t.MENU.speed() / 0.16F;
         if (var16 < 1.0F) {
            float var17 = 1.0F - dev.uwuclient.ex.s.CUBIC_OUT.apply(var16);

            for (int var18 = 0; var18 < this.outgoing.size(); var18++) {
               w var19 = this.outgoing.get(var18);
               if (!this.current.contains(var19)) {
                  var6.push();
                  var6.translate(-this.direction * 26 * (1.0F - var17), 0.0F);
                  var19.render(var1, this.outgoingRects[var18][0], this.outgoingRects[var18][1], var19.w, var17 * var3, 0.0F, false);
                  var6.pop();
               }
            }
         } else {
            this.outgoing.clear();
         }

         float var27 = (var1.time - this.enterTime) * t.CASCADE.speed() - this.enterDelay;

         for (int var28 = 0; var28 < this.current.size(); var28++) {
            w var29 = this.current.get(var28);
            float var20 = this.areaX + var28 % var26 * (var12 + 16.0F);
            float var21 = this.areaY + var28 / var26 * 128.0F - var15;
            float var22 = t.reduced() ? 0.0F : var28 * 0.028F;
            float var23 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (var27 - var22) / 0.42F))) * var3 * var5;
            float var24 = Math.min(var21 + 112.0F - this.areaY + 14.0F, this.areaY + this.areaH - var21);
            float var25 = smooth(var24 / 60.0F);
            if (var29 == this.hidden) {
               var29.x = var20;
               var29.y = var21;
               var29.w = var12;
            } else if (var23 * var25 <= 0.005F) {
               var29.x = var20;
               var29.y = var21;
               var29.w = var12;
            } else {
               var6.pushAlpha(var25);
               var29.render(var1, var20, var21, var12, var23, this.direction * 30, !var1.masked() && var25 > 0.6F && var2 > 0.95F);
               var6.popAlpha();
            }
         }

         var6.popClip();
         if (this.maxScroll > 1.0F) {
            this.scrollbar(var6, var15, var14, var3 * var2);
         }
      }
   }

   private void header(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5) {
      dev.uwuclient.eb.b var6 = this.category;
      float var7 = (1.0F - var5) * 10.0F;
      var2.pushAlpha(var5);
      var2.text(
         dev.uwuclient.er.o.y.BOLD,
         var6.displayName,
         var3,
         82.0F + var7,
         28.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.TOP,
         -0.01F
      );
      if (this.tabs) {
         float var8 = this.tabFade.target(combatTab).update(t.TOGGLE.dt(var1.dt));
         var8 = Math.max(0.0F, Math.min(1.0F, var8));
         if (var8 < 0.99F) {
            var2.pushAlpha(1.0F - var8);
            var2.text(dev.uwuclient.er.o.y.REGULAR, var6.tagline, var3, 118.0F + var7 - 4.0F * var8, 13.0F, dev.uwuclient.e7.w.TEXT_2);
            var2.popAlpha();
         }

         if (var8 > 0.01F) {
            var2.pushAlpha(var8);
            var2.text(
               dev.uwuclient.er.o.y.REGULAR,
               "Bots that play the whole fight for you",
               var3,
               118.0F + var7 + 4.0F * (1.0F - var8),
               13.0F,
               dev.uwuclient.e7.w.TEXT_2
            );
            var2.popAlpha();
         }

         this.combatTabs.select(combatTab);
         this.combatTabs.render(var1, var4 - var3 - this.combatTabs.width(var2), 104.0F + var7, !var1.masked() && var5 > 0.9F);
         this.tabsShown = var5 > 0.9F;
      } else {
         var2.text(dev.uwuclient.er.o.y.REGULAR, var6.tagline, var3, 118.0F + var7, 13.0F, dev.uwuclient.e7.w.TEXT_2);
      }

      if (var6 == dev.uwuclient.eb.b.HUD) {
         this.editButton(var1, var2, var4 - var3, 104.0F + var7, "Edit layout", "move");
      } else if (var6 == dev.uwuclient.eb.b.COSMETICS && class_310.method_1551().field_1724 != null) {
         this.editButton(var1, var2, var4 - var3, 104.0F + var7, "Open Closet", "shirt");
      } else if (var6 == dev.uwuclient.eb.b.RENDER && class_310.method_1551().field_1724 != null) {
         this.editButton(var1, var2, var4 - var3, 104.0F + var7, "Compare", "columns-2");
      }

      if (var6 == dev.uwuclient.eb.b.CHRISTMAS) {
         String var14 = B1.m1();
         float var9 = 34.0F + var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var14, 12.0F) + 16.0F;
         float var10 = 30.0F;
         float var11 = var4 - var3 - var9;
         float var12 = 104.0F + var7 - var10 / 2.0F;
         var2.roundRect(var11, var12, var9, var10, var10 / 2.0F, 352321535);
         var2.roundRectOutline(var11, var12, var9, var10, var10 / 2.0F, 1.0F, 486539263);
         var2.icon("snowflake", var11 + 20.0F, var12 + var10 / 2.0F, 12.0F, dev.uwuclient.e7.w.MAGENTA);
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var14,
            var11 + 34.0F,
            var12 + var10 / 2.0F,
            12.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      var2.popAlpha();
   }

   private void editButton(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, String var5, String var6) {
      float var7 = 34.0F + var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var5, 12.0F) + 14.0F;
      float var8 = 30.0F;
      float var9 = var3 - var7;
      float var10 = var4 - var8 / 2.0F;
      this.editButton[0] = var9;
      this.editButton[1] = var10;
      this.editButton[2] = var7;
      this.editButton[3] = var8;
      boolean var11 = var1.hover(this.editButton, var9, var10, var7, var8, dev.uwuclient.e7.e.s.a.HAND);
      float var12 = this.editHover.target(var11 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
      if (var12 > 0.01F) {
         var2.glow(var9, var10, var7, var8, var8 / 2.0F, 16.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.35F * var12));
      }

      var2.roundRectGradient(
         var9,
         var10,
         var7,
         var8,
         var8 / 2.0F,
         0.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.75F + 0.25F * var12),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.75F + 0.25F * var12)
      );
      var2.roundRectOutline(var9, var10, var7, var8, var8 / 2.0F, 1.0F, 872415231);
      var2.icon(var6, var9 + 14.0F + 6.5F, var4, 13.0F, dev.uwuclient.e7.w.TEXT);
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var5,
         var9 + 14.0F + 13.0F + 7.0F,
         var4,
         12.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void scrollbar(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
      float var5 = this.areaH - 20.0F;
      float var6 = Math.max(36.0F, var5 * this.areaH / var3);
      float var7 = this.areaY + 10.0F + (var5 - var6) * (var2 / this.maxScroll);
      float var8 = this.areaX + this.areaW + Math.min(20.0F, this.areaX * 0.4F);
      var1.roundRect(var8 - 1.5F, var7, 3.0F, var6, 1.5F, dev.uwuclient.er.v.withAlpha(-1, 0.18F * var4));
   }

   w target() {
      return this.target;
   }

   private w cardAt(float var1, float var2) {
      if (!(var2 < this.areaY - 6.0F) && !(var2 > this.areaY + this.areaH)) {
         for (w var4 : this.current) {
            if (var1 >= var4.x && var1 <= var4.x + var4.w && var2 >= var4.y && var2 <= var4.y + var4.h) {
               return var4;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   q.f mouseDown(float var1, float var2, int var3) {
      float[] var4 = this.editButton;
      if (var4[2] > 0.0F && var1 >= var4[0] && var1 <= var4[0] + var4[2] && var2 >= var4[1] && var2 <= var4[1] + var4[3]) {
         return this.category == dev.uwuclient.eb.b.COSMETICS ? q.f.OPEN_ATELIER : (this.category == dev.uwuclient.eb.b.RENDER ? q.f.COMPARE : q.f.EDIT_HUD);
      } else {
         if (this.tabsShown) {
            int var5 = combatTab;
            int var6 = this.combatTabs.mouseDown(var1, var2);
            if (var6 >= 0) {
               if (var6 != var5) {
                  combatTab = var6;
                  this.fill(this.lastTime, Integer.signum(var6 - var5), 0.04F);
               }

               return q.f.CONSUMED;
            }
         }

         w var7 = this.cardAt(var1, var2);
         this.target = var7;
         if (var7 == null) {
            return q.f.NONE;
         } else {
            if (var7.module instanceof dev.uwuclient.eb.t.y) {
               if (var3 != 0) {
                  return q.f.CONSUMED;
               }
            } else if (var3 == 1 || !var7.module.toggleable() || var7.overSettingsButton(var1, var2)) {
               return q.f.OPEN_PANEL;
            }

            this.pressed = var7;
            var7.pressed = true;
            return q.f.CONSUMED;
         }
      }
   }

   void mouseUp(float var1, float var2, float var3) {
      w var4 = this.pressed;
      this.pressed = null;
      if (var4 != null) {
         var4.pressed = false;
         if (var1 >= var4.x && var1 <= var4.x + var4.w && var2 >= var4.y && var2 <= var4.y + var4.h) {
            var4.ripple(var3, var1, var2);
            if (var4.module instanceof dev.uwuclient.eb.t.y var5) {
               var5.activate();
               return;
            }

            var4.module.toggle();
            B0.m37(var4.module.switchedOn() ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
         }
      }
   }

   boolean scroll(double var1) {
      if (this.maxScroll <= 0.0F) {
         return false;
      } else {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, this.scrollTarget - var1 * 64.0));
         return true;
      }
   }

   private static float smooth(float var0) {
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   static enum f {
      NONE,
      OPEN_PANEL,
      EDIT_HUD,
      OPEN_ATELIER,
      COMPARE,
      CONSUMED;
   }
}
