package dev.uwuclient.e7.i;

import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.er.m.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.o;
import dev.uwuclient.ok.f;
import dev.uwuclient.os.p;
import dev.uwuclient.ov.d;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_11876;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class h extends class_437 {
   private static t mark;
   private static t wordmark;
   private final class_437 parent;
   private final dev.uwuclient.e7.e.s frame = new dev.uwuclient.e7.e.s();
   private final x backdrop = new x();
   private final s orbit;
   private final q grid = new q();
   private final e search = new e();
   private f profile;
   private p configs;
   private final d lock;
   private n panel;
   private final z menu = new z(0.0F, 150.0F, 24.0F);
   private final z view = new z(0.0F, 140.0F, 23.5F);
   private final z searchButtonHover = z.smooth(0.0F);
   private final Object searchButtonKey = new Object();
   private dev.uwuclient.eb.b category;
   private boolean closing;
   private boolean pointerDown;
   private float wheel;
   private Object lastHover;
   private float appliedScale = -1.0F;
   private final z scale = z.smooth(1.0F);
   private v pendingPanel;
   private dev.uwuclient.eb.b pendingOpen;
   private float searchX;
   private float searchY;
   private float searchW;
   private float searchH;
   private boolean pendingStudio;
   private boolean studioPressed;
   private float devMouseX = Float.NaN;
   private float devMouseY = Float.NaN;

   public h(class_437 var1) {
      super(class_2561.method_43470("uwu client"));
      this.parent = var1;
      if (mark == null) {
         mark = t.load("textures/brand/mark.png");
         wordmark = t.load("textures/brand/wordmark.png");
      }

      this.category = dev.uwuclient.eb.y.shown(dev.uwuclient.e5.p.lastCategory) ? dev.uwuclient.e5.p.lastCategory : dev.uwuclient.eb.b.RENDER;
      this.orbit = new s(this.category, mark, wordmark);
      this.lock = new d(mark);
      this.menu.target(1.0F);
   }

   public h(class_437 var1, v var2) {
      this(var1);
      this.category = var2.category();
      dev.uwuclient.e5.p.lastCategory = this.category;
      this.orbit.snapTo(this.category);
      this.view.snap(1.0F);
      this.grid.reveal(var2, dev.uwuclient.er.t.get().time());
      this.grid.show(this.category, dev.uwuclient.er.t.get().time(), 0, 0.0F);
      this.showProfile(this.category, 0, 0.0F);
      this.pendingPanel = var2;
   }

   public static h studio(class_437 var0, v var1) {
      h var2 = new h(var0, var1);
      var2.pendingStudio = true;
      return var2;
   }

   protected void method_25426() {
      if (this.appliedScale < 0.0F) {
         B0.m37(dev.uwuclient.or.h.OPEN);
      }
   }

   public boolean method_25421() {
      y var1 = this.panel != null ? this.panel.studio() : null;
      return dev.uwuclient.eb.y.INTERFACE.pause.enabled() && (var1 == null || !var1.keepsWorldRunning());
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      if (this.field_22787.field_1687 == null) {
         this.method_57728(var1, var4);
      }
   }

   public void method_25393() {
      super.method_25393();
      if (this.panel != null) {
         this.panel.checkRecording(this.field_22787, this.closing || this.lock.blocking());
      }
   }

   public void method_25432() {
      a.closed();
      if (this.panel != null) {
         this.panel.endRecording(false);
         this.panel.closeStudio();
      }

      dev.uwuclient.e5.p.save();
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      dev.uwuclient.er.t var5 = dev.uwuclient.er.t.get();
      float var6 = var5.delta();
      if (this.appliedScale < 0.0F) {
         this.scale.snap(dev.uwuclient.eb.y.INTERFACE.scale.floatValue());
      }

      if (!this.pointerDown) {
         this.scale.target(dev.uwuclient.eb.y.INTERFACE.scale.floatValue());
      }

      this.appliedScale = this.scale.update(dev.uwuclient.ex.t.MENU.dt(var6));
      var5.setUserScale(this.appliedScale);
      dev.uwuclient.er.w var7 = var5.canvas();
      float var8 = var5.time();
      float var9 = Float.isNaN(this.devMouseX) ? var5.mouseX() : this.devMouseX;
      float var10 = Float.isNaN(this.devMouseY) ? var5.mouseY() : this.devMouseY;
      dev.uwuclient.e7.e.s var11 = this.frame;
      var11.begin(var7, var8, var6, var9, var10, this.pointerDown);
      float var12 = this.menu.update(dev.uwuclient.ex.t.MENU.dt(var6));
      float var13 = this.view.update(dev.uwuclient.ex.t.MENU.dt(var6));
      if (this.closing && var12 < 0.02F) {
         this.field_22787.method_1507(this.parent);
      } else {
         float var14 = clamp01(var12);
         float var15 = clamp01(var13);
         if (this.pendingOpen != null && this.orbit.settled()) {
            this.openCategory(this.pendingOpen);
         }

         if (this.pendingPanel != null && var15 > 0.9F) {
            w var16 = this.grid.card(this.pendingPanel);
            if (var16 != null && var16.w > 0.0F) {
               this.openPanel(var16);
               this.pendingPanel = null;
            } else if (var16 == null) {
               this.pendingPanel = null;
            }
         }

         if (this.pendingStudio && this.panel != null && this.panel.progress() > 0.85F) {
            this.pendingStudio = false;
            this.panel.openStudio();
         }

         float var23 = this.panel != null ? this.panel.docked() : 0.0F;
         float var17 = a.update(var6);
         float var18 = this.panel == null ? var17 : 0.0F;
         this.backdrop.render(var11, var14 * (1.0F - var23) * (1.0F - var18));
         var7.captureBackdrop();
         boolean var19 = this.panel != null || this.search.visible();
         boolean var20 = this.lock.blocking();
         var11.mask(var19 || this.closing || this.configs != null && this.configs.modal() || var20);
         if (var23 < 0.999F) {
            var7.pushAlpha((1.0F - var23) * (1.0F - 0.93F * var18));
            this.orbit.render(var11, var14, var15, this.category);
            this.grid.render(var11, var15, var14, this.view.target() < 0.5F);
            if (this.profile != null) {
               this.profile.render(var11, var15, var14, this.view.target() < 0.5F);
            }

            if (this.configs != null) {
               this.configs.render(var11, var15, var14, this.view.target() < 0.5F);
            }

            this.searchButton(var11, var7, var14);
            this.orbit.renderTooltips(var11, var14, this.category);
            var7.popAlpha();
            a.render(var11, var14 * (1.0F - var23));
         }

         if (this.configs != null) {
            this.configs.renderOverlay(var11, var14, this.search.visible() || this.closing || var20);
         }

         if (this.panel != null) {
            y var21 = this.panel.studio();
            if (var21 != null || var23 > 0.001F) {
               y var22 = this.panel.module.studio();
               if (var22 != null) {
                  var11.mask(this.search.active() || this.closing || var20 || this.panel.contains(var11.mouseX, var11.mouseY));
                  var22.render(var11, var23, var22.dock().right() ? this.panel.left() : this.panel.right());
                  if (var21 != null && var21.consumeCloseRequest()) {
                     this.panel.closeStudio();
                  }
               }
            }

            var11.mask(this.search.active() || this.closing || var20);
            this.panel.render(var11);
            if (this.panel.finished()) {
               this.grid.hide(null);
               this.panel = null;
            }
         }

         var11.mask(this.closing || var20);
         this.search.render(var11);
         var11.mask(this.closing);
         this.lock.render(var11, var14);
         Object var24 = var11.hoverTarget();
         if (var24 != null && var24 != this.lastHover && !this.orbit.dragging()) {
            B0.m37(dev.uwuclient.or.h.HOVER);
         }

         this.lastHover = var24;
         switch (var11.cursor()) {
            case HAND:
               var1.method_74037(class_11876.field_62455);
               break;
            case TEXT:
               var1.method_74037(class_11876.field_62453);
               break;
            case MOVE:
               var1.method_74037(class_11876.field_62458);
         }
      }
   }

   private void searchButton(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3) {
      float var4 = var2.width();
      String var5 = "Search";
      float var6 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var5, 12.5F);
      this.searchH = 36.0F;
      this.searchW = 38.0F + var6 + 10.0F + 24.0F + 8.0F;
      float var7 = Math.max(32.0F, Math.min(72.0F, var4 * 0.045F));
      this.searchX = var4 - var7 - this.searchW;
      this.searchY = 40.0F - this.searchH / 2.0F;
      boolean var8 = var1.hover(this.searchButtonKey, this.searchX, this.searchY, this.searchW, this.searchH, dev.uwuclient.e7.e.s.a.HAND);
      float var9 = this.searchButtonHover.target(var8 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      var2.pushAlpha(var3);
      var2.roundRect(this.searchX, this.searchY, this.searchW, this.searchH, this.searchH / 2.0F, dev.uwuclient.er.v.lerp(285212671, 486539263, var9));
      var2.roundRectOutline(
         this.searchX, this.searchY, this.searchW, this.searchH, this.searchH / 2.0F, 1.0F, dev.uwuclient.er.v.lerp(452984831, 872415231, var9)
      );
      var2.snowLedge(this.searchButtonKey, this.searchX, this.searchY, this.searchW, this.searchH, this.searchH / 2.0F);
      float var10 = this.searchY + this.searchH / 2.0F;
      var2.icon("search", this.searchX + 14.0F + 8.0F, var10, 15.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var9));
      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var5,
         this.searchX + 14.0F + 16.0F + 8.0F,
         var10,
         12.5F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var9),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m93(var2, "/", this.searchX + this.searchW - 8.0F - 24.0F, var10, 10.0F, dev.uwuclient.e7.w.TEXT_3);
      var2.popAlpha();
   }

   private float now() {
      return dev.uwuclient.er.t.get().time();
   }

   private boolean inCategory() {
      return this.view.target() > 0.5F;
   }

   private void openCategory(dev.uwuclient.eb.b var1) {
      if (this.inCategory() || this.orbit.front() == var1 && this.orbit.settled()) {
         this.pendingOpen = null;
         this.category = var1;
         dev.uwuclient.e5.p.lastCategory = var1;
         this.orbit.focus(var1);
         this.view.target(1.0F);
         this.grid.show(var1, this.now(), 0, 0.2F);
         this.showProfile(var1, 0, 0.2F);
         B0.m37(dev.uwuclient.or.h.SELECT);
      } else {
         this.orbit.focus(var1);
         this.pendingOpen = var1;
      }
   }

   private void switchCategory(dev.uwuclient.eb.b var1) {
      if (var1 != this.category) {
         int var2 = Integer.signum(var1.ordinal() - this.category.ordinal());
         this.category = var1;
         dev.uwuclient.e5.p.lastCategory = var1;
         this.orbit.focus(var1);
         this.grid.show(var1, this.now(), var2, 0.04F);
         this.showProfile(var1, var2, 0.04F);
         B0.m37(dev.uwuclient.or.h.TAB);
      }
   }

   private void backToOrbit() {
      if (this.inCategory()) {
         this.view.target(0.0F);
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
      }
   }

   private void openPanel(w var1) {
      if (this.panel == null) {
         this.panel = new n(var1.module, var1);
         this.grid.hide(var1);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void showProfile(dev.uwuclient.eb.b var1, int var2, float var3) {
      if (var1 == dev.uwuclient.eb.b.PROFILE) {
         this.profilePage().show(this.now(), var2, var3);
      } else if (this.profile != null) {
         this.profile.hide(this.now(), var2);
      }

      if (var1 == dev.uwuclient.eb.b.CONFIGS) {
         this.configsPage().show(this.now(), var2, var3);
      } else if (this.configs != null) {
         this.configs.hide(this.now(), var2);
      }
   }

   private f profilePage() {
      if (this.profile == null) {
         this.profile = new f();
      }

      return this.profile;
   }

   private p configsPage() {
      if (this.configs == null) {
         this.configs = new p();
      }

      return this.configs;
   }

   private void openProfileSettings() {
      if (this.panel == null) {
         float[] var1 = this.profile.settingsOrigin();
         w var2 = new w(dev.uwuclient.eb.y.PROFILE);
         var2.x = var1[0];
         var2.y = var1[1];
         var2.w = var1[2];
         var2.h = 112.0F;
         this.panel = new n(dev.uwuclient.eb.y.PROFILE, var2);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void openModule(v var1) {
      this.grid.reveal(var1, this.now());
      if (!this.inCategory() || this.category != var1.category()) {
         if (this.inCategory()) {
            this.switchCategory(var1.category());
         } else {
            this.openCategory(var1.category());
         }
      }

      this.pendingPanel = var1;
   }

   static void closeOpen() {
      if (class_310.method_1551().field_1755 instanceof h var0) {
         var0.close();
      }
   }

   private void close() {
      if (!this.closing) {
         this.closing = true;
         this.menu.target(0.0F);
         this.search.hide();
         B0.m37(dev.uwuclient.or.h.CLOSE);
      }
   }

   private void handle(e.k var1) {
      if (var1.openSettings() != null) {
         this.openModule(var1.openSettings());
      }
   }

   private float toCanvas(double var1) {
      return dev.uwuclient.er.t.get().fromGui(var1);
   }

   public boolean creamyPreviewHovered() {
      return !this.closing
         && !this.search.active()
         && this.panel != null
         && this.panel.creamyPreviewAt(dev.uwuclient.er.t.get().mouseX(), dev.uwuclient.er.t.get().mouseY());
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      return this.pointerPressed(this.toCanvas(var1.comp_4798()), this.toCanvas(var1.comp_4799()), var1.method_74245());
   }

   public boolean method_25406(class_11909 var1) {
      return this.pointerReleased(this.toCanvas(var1.comp_4798()), this.toCanvas(var1.comp_4799()), var1.method_74245());
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      float var6 = this.toCanvas(var1.comp_4798());
      float var7 = this.toCanvas(var1.comp_4799());
      if (this.lock.blocking()) {
         return true;
      } else {
         this.orbit.mouseDrag(var6);
         if (this.panel == null) {
            if (this.profile != null) {
               this.profile.mouseDrag(var6, var7);
            }

            if (this.configs != null) {
               this.configs.mouseDrag(var6, var7);
            }
         }

         if (this.panel != null) {
            this.panel.mouseDrag(var6, var7);
            y var8 = this.panel.studio();
            if (var8 != null && this.studioPressed) {
               var8.mouseDrag(var6, var7);
            }
         }

         return true;
      }
   }

   private boolean pointerPressed(float var1, float var2, int var3) {
      this.pointerDown = true;
      if (this.closing) {
         return true;
      } else if (this.lock.blocking()) {
         this.lock.mouseDown(var1, var2);
         return true;
      } else if (this.search.active()) {
         this.handle(this.search.mouseDown(var1, var2, var3));
         return true;
      } else if (this.panel != null) {
         if (!this.panel.closing()) {
            y var6 = this.panel.studio();
            if (var6 != null && !this.panel.contains(var1, var2)) {
               this.studioPressed = var6.mouseDown(var1, var2, var3);
            } else {
               this.panel.mouseDown(var1, var2, var3);
            }
         }

         return true;
      } else if (this.inCategory() && this.category == dev.uwuclient.eb.b.CONFIGS && this.configs.modal()) {
         this.configs.mouseDown(var1, var2, var3, this.now());
         return true;
      } else if (var1 >= this.searchX && var1 <= this.searchX + this.searchW && var2 >= this.searchY && var2 <= this.searchY + this.searchH) {
         this.search.show(this.now());
         return true;
      } else {
         s.v var4 = this.orbit.mouseDown(var1, var2);
         if (this.inCategory()) {
            switch (var4) {
               case TAB:
                  this.switchCategory(this.orbit.hitCategory());
                  break;
               case HOME:
                  this.backToOrbit();
                  break;
               default:
                  if (this.category == dev.uwuclient.eb.b.CONFIGS) {
                     this.configs.mouseDown(var1, var2, var3, this.now());
                     return true;
                  }

                  if (this.category == dev.uwuclient.eb.b.PROFILE) {
                     f.t var5 = this.profile.mouseDown(var1, var2, var3, this.now());
                     if (var5 == f.t.SETTINGS) {
                        this.openProfileSettings();
                     }

                     if (var5 != f.t.NONE) {
                        return true;
                     }
                  }

                  q.f var7 = this.grid.mouseDown(var1, var2, var3);
                  if (var7 == q.f.OPEN_PANEL && this.grid.target() != null) {
                     this.openPanel(this.grid.target());
                  } else if (var7 == q.f.EDIT_HUD) {
                     B0.m37(dev.uwuclient.or.h.EXPAND);
                     this.field_22787.method_1507(new o(this));
                  } else if (var7 == q.f.OPEN_ATELIER) {
                     B0.m37(dev.uwuclient.or.h.EXPAND);
                     dev.uwuclient.o6.p.open(this, dev.uwuclient.o6.p.j.WARDROBE);
                  } else if (var7 == q.f.COMPARE) {
                     B0.m116(this);
                  }
            }
         } else {
            switch (var4) {
               case OPEN_FRONT:
                  this.openCategory(this.orbit.front());
                  break;
               case FOCUS:
                  this.orbit.focus(this.orbit.hitCategory());
                  B0.m37(dev.uwuclient.or.h.CLICK);
            }
         }

         return true;
      }
   }

   private boolean pointerReleased(float var1, float var2, int var3) {
      this.pointerDown = false;
      this.orbit.mouseUp();
      if (this.lock.blocking()) {
         return true;
      } else {
         if (this.panel != null) {
            y var4 = this.panel.studio();
            if (var4 != null && this.studioPressed) {
               var4.mouseUp(var1, var2, var3);
            }

            this.studioPressed = false;
            if (var3 == 0) {
               this.panel.endRecording(this.field_22787.method_1569() && !this.closing);
            }

            this.panel.mouseUp();
         } else if (!this.closing) {
            this.grid.mouseUp(var1, var2, this.now());
            if (this.configs != null) {
               this.configs.mouseUp(var1, var2, this.now());
            }
         }

         if (this.profile != null) {
            this.profile.mouseUp(var1, var2, this.now());
         }

         return true;
      }
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      if (!this.closing && !this.search.active() && !this.lock.blocking()) {
         if (this.panel == null) {
            if (this.inCategory()) {
               if (this.category == dev.uwuclient.eb.b.PROFILE) {
                  this.profile.scroll(var7);
               } else if (this.category == dev.uwuclient.eb.b.CONFIGS) {
                  this.configs.scroll(this.toCanvas(var1), this.toCanvas(var3), var7);
               } else {
                  this.grid.scroll(var7);
               }

               return true;
            } else {
               this.wheel += (float)var7;

               while (Math.abs(this.wheel) >= 1.0F) {
                  int var12 = this.wheel > 0.0F ? -1 : 1;
                  this.orbit.rotate(var12);
                  this.wheel += var12;
               }

               return true;
            }
         } else {
            y var9 = this.panel.studio();
            float var10 = this.toCanvas(var1);
            float var11 = this.toCanvas(var3);
            if (var9 == null || this.panel.contains(var10, var11) || !var9.scroll(var10, var11, var7)) {
               this.panel.scroll(var7);
            }

            return true;
         }
      } else {
         return true;
      }
   }

   public boolean method_25404(class_11908 var1) {
      int var2 = var1.comp_4795();
      if (this.closing) {
         return true;
      } else if (this.lock.blocking()) {
         if (var2 != 256 && !qo.menuKey().method_1417(var1)) {
            this.lock.keyPressed(var2);
         } else {
            this.close();
         }

         return true;
      } else if (this.search.active()) {
         this.handle(this.search.keyPressed(var2, var1.method_74239(), var1.method_74240(), this.now()));
         return true;
      } else if (this.panel == null) {
         if (this.inCategory()
            && this.category == dev.uwuclient.eb.b.CONFIGS
            && this.configs.keyPressed(var2, var1.method_74240(), var1.method_74239(), this.now())) {
            return true;
         } else if (this.inCategory()
            && this.category == dev.uwuclient.eb.b.PROFILE
            && this.profile.keyPressed(var2, var1.method_74240(), var1.method_74239(), this.now())) {
            return true;
         } else if (qo.menuKey().method_1417(var1)) {
            this.close();
            return true;
         } else {
            switch (var2) {
               case 32:
               case 257:
               case 335:
                  if (!this.inCategory()) {
                     this.openCategory(this.orbit.front());
                  }
                  break;
               case 70:
                  if (var1.method_74240()) {
                     this.search.show(this.now());
                  }
                  break;
               case 256:
                  if (this.inCategory()) {
                     this.backToOrbit();
                  } else {
                     this.close();
                  }
                  break;
               case 262:
                  if (this.inCategory()) {
                     this.switchCategory(s.next(this.category, 1));
                  } else {
                     this.orbit.rotate(1);
                  }
                  break;
               case 263:
                  if (this.inCategory()) {
                     this.switchCategory(s.next(this.category, -1));
                  } else {
                     this.orbit.rotate(-1);
                  }
            }

            return true;
         }
      } else {
         y var3 = this.panel.studio();
         if (var3 == null || !var3.keyPressed(var2)) {
            this.panel.keyPressed(var2);
         }

         return true;
      }
   }

   public boolean method_25400(class_11905 var1) {
      int var2 = var1.comp_4793();
      if (this.lock.blocking()) {
         return true;
      } else if (!this.closing && this.panel == null) {
         if (!this.search.active() && this.inCategory() && this.category == dev.uwuclient.eb.b.CONFIGS && this.configs.charTyped(var2, this.now())) {
            return true;
         } else if (!this.search.active() && this.inCategory() && this.category == dev.uwuclient.eb.b.PROFILE && this.profile.charTyped(var2, this.now())) {
            return true;
         } else {
            if (!this.search.active()) {
               if (Character.isWhitespace(var2) || Character.isISOControl(var2)) {
                  return true;
               }

               this.search.show(this.now());
               if (var2 == 47) {
                  return true;
               }
            }

            this.handle(this.search.charTyped(var2, this.now()));
            return true;
         }
      } else {
         if (!this.closing && this.panel != null) {
            this.panel.charTyped(var2);
         }

         return true;
      }
   }

   public void method_29638(List<Path> var1) {
      if (!this.closing && this.panel == null && !this.lock.blocking()) {
         this.search.hide();
         if (!this.inCategory()) {
            this.openCategory(dev.uwuclient.eb.b.CONFIGS);
         } else if (this.category != dev.uwuclient.eb.b.CONFIGS) {
            this.switchCategory(dev.uwuclient.eb.b.CONFIGS);
         }

         dev.uwuclient.er.t var2 = dev.uwuclient.er.t.get();
         this.configsPage().drop(var1, var2.mouseX(), var2.mouseY(), this.now());
      }
   }

   public void devAction(String var1, String var2) {
      switch (var1) {
         case "rotate":
            this.orbit.rotate(Integer.parseInt(var2));
            break;
         case "open":
            this.openCategory(this.orbit.front());
            break;
         case "category":
            this.openCategory(dev.uwuclient.eb.b.valueOf(var2.toUpperCase(Locale.ROOT)));
            break;
         case "tab":
            this.switchCategory(dev.uwuclient.eb.b.valueOf(var2.toUpperCase(Locale.ROOT)));
            break;
         case "back":
            this.backToOrbit();
            break;
         case "panel":
            v var13 = dev.uwuclient.eb.y.byId(var2);
            if (var13 != null) {
               this.openModule(var13);
            }
            break;
         case "closepanel":
            if (this.panel != null) {
               this.panel.close();
            }
            break;
         case "scroll":
            if (this.panel != null) {
               this.panel.scroll(Double.parseDouble(var2));
            }
            break;
         case "toggle":
            v var12 = dev.uwuclient.eb.y.byId(var2);
            if (var12 != null) {
               var12.toggle();
            }
            break;
         case "search":
            this.search.show(this.now());

            for (int var11 = 0; var11 < var2.length(); var11++) {
               this.search.charTyped(var2.charAt(var11), this.now());
            }
            break;
         case "move":
            String[] var10 = var2.split(";");
            this.devMouseX = Float.parseFloat(var10[0]);
            this.devMouseY = Float.parseFloat(var10[1]);
            break;
         case "click":
         case "menuclick":
            String[] var9 = var2.split(";");
            float var14 = Float.parseFloat(var9[0]);
            float var15 = Float.parseFloat(var9[1]);
            this.devMouseX = var14;
            this.devMouseY = var15;
            this.pointerPressed(var14, var15, 0);
            this.pointerReleased(var14, var15, 0);
            break;
         case "profile":
            String[] var8 = var2.split(";", 2);
            String var6 = var8[0];
            switch (var6) {
               case "demo":
                  B0.m117(true);
                  return;
               case "live":
                  B0.m117(false);
                  return;
               default:
                  this.profilePage().dev(var8[0], var8.length > 1 ? var8[1] : "");
                  return;
            }
         case "close":
            this.close();
            break;
         case "configs":
            String[] var5 = var2.split(";", 2);
            this.configsPage().dev(var5[0], var5.length > 1 ? var5[1] : "");
            break;
         case "edithud":
            this.field_22787.method_1507(new o(this));
            break;
         default:
            qo.LOGGER.warn("Unknown dev action {}", var1);
      }
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }
}
