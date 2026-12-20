package dev.uwuclient.os;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_156;

public final class p {
   private static final float TOP = 150.0F;
   private static final float GAP = 20.0F;
   private static final float BUTTON = 36.0F;
   private final v bar = new v();
   private final b library = new b();
   private final u discover = new u();
   private final s views = new s(new String[]{"Library", "Discover"}, new String[]{"library", "compass"}, true);
   private final dev.uwuclient.ex.z view = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z tabsShown = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z searchShown = dev.uwuclient.ex.z.smooth(0.0F);
   private final o.j importButton = new o.j();
   private final o.j newButton = new o.j();
   private final o.j emptyNew = new o.j();
   private final o.j emptyImport = new o.j();
   private final d effects = new d();
   private final z toasts = new z();
   private final dev.uwuclient.e7.m.h search;
   private String query = "";
   private l sheet;
   private e menu;
   private k dialog;
   private x renaming;
   private boolean shown;
   private int direction;
   private float enterTime = -100.0F;
   private float exitTime = -100.0F;
   private float time;
   private float alpha;
   private boolean interactive;
   private float noticedAt = -10.0F;
   private float tabsX = -1.0F;

   public p() {
      this.search = new dev.uwuclient.e7.m.h(new dev.uwuclient.e7.m.h.u() {
         @Override
         public String get() {
            return p.this.query;
         }

         @Override
         public void set(String var1) {
            String var2 = var1.replace('\n', ' ');
            if (!var2.equals(p.this.query)) {
               p.this.query = var2;
               p.this.library.scrollTo(0.0F);
               p.this.discover.grid.scrollTo(0.0F);
            }
         }

         @Override
         public int maxLength() {
            return 32;
         }

         @Override
         public String placeholder() {
            return "Search configs";
         }
      }).icon("search");
   }

   public void show(float var1, int var2, float var3) {
      if (!this.shown) {
         this.shown = true;
         this.direction = var2;
         this.enterTime = var1 + var3;
         this.library.enter(this.enterTime);
         if (this.views.selected() == 1) {
            this.discover.enter(this.enterTime);
         }

         m.checkStatus(false);
      }
   }

   public void hide(float var1, int var2) {
      if (this.shown) {
         this.shown = false;
         this.direction = var2;
         this.exitTime = var1;
         this.search.blur();
         this.finishRename(false);
         if (this.menu != null) {
            this.menu.close();
         }

         if (this.sheet != null) {
            this.sheet.close();
         }

         if (this.dialog != null) {
            this.dialog.close();
         }
      }
   }

   public boolean modal() {
      return this.sheet != null || this.menu != null || this.dialog != null;
   }

   public static String orbitLine() {
      int var0 = i.mine().size();
      String var1 = var0 + (var0 == 1 ? " config" : " configs");
      y var2 = i.active();
      return var2 == null ? var1 : var1 + "  ·  " + (i.changedSinceSaved() ? "unsaved changes" : var2.name + " in use");
   }

   public static int inUse() {
      return i.active() != null ? 1 : 0;
   }

   private boolean discoverable() {
      return m.online() || this.views.selected() == 1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, boolean var4) {
      float var5 = var1.time;
      this.time = var5;
      a.tick(var5);
      if (this.shown && var5 - this.noticedAt > 1.0F) {
         this.noticedAt = var5;
         String[] var6 = f.notice();
         if (var6 != null) {
            this.toasts.show(var6[0], var6[1], var5);
         }

         m.checkStatus(false);
      }

      float var22 = this.shown ? 0.0F : (var5 - this.exitTime) * dev.uwuclient.ex.t.MENU.speed() / 0.18F;
      this.interactive = false;
      this.alpha = 0.0F;
      if ((this.shown || !(var22 >= 1.0F)) && !(var2 <= 0.01F)) {
         dev.uwuclient.er.w var7 = var1.canvas;
         float var8 = var4 ? smooth((var2 - 0.45F) / 0.4F) : smooth(var2 * 1.6F - 0.3F);
         float var9 = var8 * var3 * (this.shown ? 1.0F : 1.0F - dev.uwuclient.ex.s.CUBIC_OUT.apply(clamp01(var22)));
         this.alpha = var9;
         if (!(var9 <= 0.005F)) {
            float var10 = (var5 - this.enterTime) * dev.uwuclient.ex.t.CASCADE.speed();
            this.interactive = this.shown && !var1.masked() && var2 > 0.95F && var3 > 0.95F && !this.modal();
            boolean var11 = this.interactive;
            float var12 = var7.width();
            float var13 = var7.height();
            float var14 = Math.max(32.0F, Math.min(72.0F, var12 * 0.045F));
            float var15 = var12 - var14 * 2.0F;
            float var16 = var13 - 150.0F - 46.0F;
            float var17 = this.shown ? this.direction * 30 * (1.0F - dev.uwuclient.ex.s.EMPHASIZED.apply(clamp01(var10 / 0.5F))) : -this.direction * 26 * var22;
            var7.pushAlpha(var9);
            var7.push();
            var7.translate(var17, 0.0F);
            float var18 = smooth((var2 - 0.5F) / 0.5F);
            this.header(var1, var7, var14, var12, var18, var11);
            float var19 = this.view.target(this.views.selected()).update(dev.uwuclient.ex.t.MENU.dt(var1.dt));
            if (var19 < 0.999F) {
               var7.pushAlpha(1.0F - var19);
               var7.push();
               var7.translate(-var19 * 40.0F, 0.0F);
               this.library(var1, var7, var14, var15, var16, var10, var11 && var19 < 0.05F);
               var7.pop();
               var7.popAlpha();
            }

            if (var19 > 0.001F) {
               var7.pushAlpha(var19);
               var7.push();
               var7.translate((1.0F - var19) * 40.0F, 0.0F);
               this.discover.render(var1, var14, 150.0F, var15, var16, this.query, 1.0F, var10, var11 && var19 > 0.95F);
               var7.pop();
               var7.popAlpha();
            }

            var7.pop();
            String var20 = var19 < 0.5F
               ? "Click a config to look inside  ·  Right-click for more  ·  Ctrl+V to import  ·  Esc for the orbit"
               : "Click a config to look inside  ·  Type to search  ·  Esc for the orbit";
            float var21 = Math.abs(var19 - 0.5F) * 2.0F;
            var7.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var20,
               var12 / 2.0F,
               var13 - 24.0F,
               10.5F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, var18 * var21),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var7.popAlpha();
         }
      }
   }

   private void header(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      if (!(var5 <= 0.01F)) {
         float var7 = (1.0F - var5) * 10.0F;
         var2.pushAlpha(var5);
         var2.text(
            dev.uwuclient.er.o.y.BOLD,
            dev.uwuclient.eb.b.CONFIGS.displayName,
            var3,
            82.0F + var7,
            28.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.TOP,
            -0.01F
         );
         var2.text(dev.uwuclient.er.o.y.REGULAR, dev.uwuclient.eb.b.CONFIGS.tagline, var3, 118.0F + var7, 13.0F, dev.uwuclient.e7.w.TEXT_2);
         float var8 = 104.0F + var7;
         float var9 = var4 - var3;
         boolean var10 = this.views.selected() == 0;
         float var11 = o.j.width(var2, "plus", "New config", 36.0F);
         float var12 = o.j.width(var2, "import", "Import", 36.0F);
         float var13 = var9;
         if (var10) {
            var13 = var9 - var11;
            this.newButton.render(var1, var13, var8, 36.0F, "plus", "New config", o.u.PRIMARY, var6);
            var13 -= 8.0F + var12;
            this.importButton.render(var1, var13, var8, 36.0F, "import", "Import", o.u.QUIET, var6);
            var13 -= 14.0F;
         } else {
            this.newButton.shown = false;
            this.importButton.shown = false;
         }

         boolean var14 = this.search.focused() || !this.query.isEmpty() || !var10;
         float var15 = this.searchShown.target(var14 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
         if (var15 > 0.01F) {
            float var16 = 230.0F * (0.6F + 0.4F * var15);
            var2.pushAlpha(var15);
            this.search.render(var1, var13 - var16, var8, var16, var6 && var15 > 0.5F);
            var2.popAlpha();
            var13 -= (var16 + 12.0F) * var15;
         }

         float var20 = this.tabsShown.target(this.discoverable() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
         this.tabsX = -1.0F;
         if (var20 > 0.01F) {
            float var17 = this.views.width(var2);
            var2.pushAlpha(var20);
            this.views.render(var1, var13 - var17, var8, var6 && var20 > 0.5F);
            var2.popAlpha();
            this.tabsX = var13 - var17;
         }

         var2.popAlpha();
      }
   }

   private void library(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, float var6, boolean var7) {
      float var8 = dev.uwuclient.ex.s.EMPHASIZED.apply(clamp01(var6 / 0.55F));
      var2.push();
      var2.translate(0.0F, (1.0F - var8) * 14.0F);
      var2.pushAlpha(var8);
      this.bar.render(var1, var3, 150.0F, var4, var8, var7);
      var2.popAlpha();
      var2.pop();
      float var9 = 238.0F;
      float var10 = var5 - 68.0F - 20.0F;
      ArrayList var11 = new ArrayList();

      for (y var13 : i.mine()) {
         if (i.matches(var13, this.query)) {
            var11.add(var13);
         }
      }

      this.library.render(var1, var11, var3, var9, var4, var10, 0.0F, 1.0F, var7);
      this.emptyNew.shown = false;
      this.emptyImport.shown = false;
      if (i.mine().isEmpty()) {
         this.empty(var1, var2, var3 + var4 / 2.0F, var9 + Math.min(var10 * 0.36F, 170.0F), var8, var7);
      } else if (var11.isEmpty()) {
         float var14 = var9 + 80.0F;
         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "No configs match",
            var3 + var4 / 2.0F,
            var14,
            14.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Fewer words find more",
            var3 + var4 / 2.0F,
            var14 + 20.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void empty(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, boolean var6) {
      var2.pushAlpha(var5);
      var2.glowCircle(var3, var4, 26.0F, 40.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.16F));
      var2.circle(var3, var4, 30.0F, 268435455);
      var2.ring(var3, var4, 30.0F, 1.0F, 536870911);
      var2.icon("layers", var3, var4, 24.0F, dev.uwuclient.e7.w.TEXT_2);
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         "No configs yet",
         var3,
         var4 + 52.0F,
         16.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         "A config keeps your whole setup, so you can switch between setups in a click.",
         var3,
         var4 + 75.0F,
         12.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var7 = o.j.width(var2, "plus", "New config", 34.0F);
      float var8 = o.j.width(var2, "import", "Import", 34.0F);
      float var9 = var3 - (var7 + 8.0F + var8) / 2.0F;
      this.emptyNew.render(var1, var9, var4 + 114.0F, 34.0F, "plus", "New config", o.u.PRIMARY, var6);
      this.emptyImport.render(var1, var9 + var7 + 8.0F, var4 + 114.0F, 34.0F, "import", "Import", o.u.QUIET, var6);
      var2.popAlpha();
   }

   public void renderOverlay(dev.uwuclient.e7.e.s var1, float var2, boolean var3) {
      dev.uwuclient.er.w var4 = var1.canvas;
      if (this.sheet != null || this.menu != null || this.dialog != null || this.effects.busy() || this.shown && !(this.alpha <= 0.005F)) {
         boolean var5 = var1.masked();
         var1.mask(var3);
         var4.pushAlpha(var2);
         if (this.sheet != null) {
            this.sheet.render(var1);
            if (this.sheet.finished()) {
               this.library.hide(null);
               this.discover.grid.hide(null);
               this.sheet = null;
            }
         }

         if (this.dialog != null) {
            this.dialog.render(var1);
            if (this.dialog.finished()) {
               this.dialog = null;
            }
         }

         if (this.menu != null) {
            this.menu.render(var1);
            if (this.menu.finished()) {
               this.menu = null;
            }
         }

         this.effects.render(var4, var1.time, var1.dt);
         var4.pushAlpha(this.alpha);
         this.toasts.render(var1, var4.width() / 2.0F, var4.height() - 44.0F, !var3 && this.shown);
         var4.popAlpha();
         var4.popAlpha();
         var1.mask(var5);
      }
   }

   private b grid() {
      return this.views.selected() == 0 ? this.library : this.discover.grid;
   }

   private void switchView(int var1) {
      this.views.select(var1);
      this.finishRename(false);
      if (var1 == 1) {
         this.discover.enter(this.time);
      } else {
         this.library.enter(this.time);
      }
   }

   private static float[] rect(o.j var0) {
      return new float[]{var0.x, var0.y, var0.w, var0.h};
   }

   private void openNew(float[] var1, boolean var2) {
      if (this.dialog == null) {
         this.finishRename(false);
         this.search.blur();
         this.dialog = new t(var1, var2, this::create);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void create(String var1, boolean var2) {
      i.n var3 = i.create(var1, var2);
      y var4 = var3.entry();
      if (this.views.selected() != 0) {
         this.switchView(0);
      }

      this.library.scrollTo(0.0F);
      x var5 = this.library.card(var4);
      var5.bornAt = this.time + 0.2F;
      this.bar.saved(this.time);
      String var6 = var2 ? "“" + var4.name + "” is in use: set up your modules, then press Save" : "Saved your setup as “" + var4.name + "”";
      this.toasts.show(var2 ? "sparkles" : "save", var6, "Undo", () -> {
         i.uncreate(var3);
         B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
      }, false, this.time);
      B0.m37(dev.uwuclient.or.h.SELECT);
   }

   private void save(float var1) {
      y var2 = i.active();
      if (var2 == null) {
         this.openNew(this.bar.saveButton(), false);
      } else if (i.changedSinceSaved()) {
         i.update(var2);
         x var3 = this.library.existing(var2);
         if (var3 != null) {
            var3.loadedAt = var1;
         }

         this.bar.saved(var1);
         this.toasts.show("save", "Saved your changes to “" + var2.name + "”", var1);
         B0.m37(dev.uwuclient.or.h.SELECT);
      }
   }

   private void revert(float var1) {
      y var2 = i.active();
      if (var2 != null && i.changedSinceSaved()) {
         i.w var3 = i.revert();
         x var4 = this.library.existing(var2);
         if (var4 != null) {
            var4.loadedAt = var1;
         }

         this.toasts.show("rotate-ccw", "“" + var2.name + "” is back as you saved it", "Undo", () -> {
            if (var3 != null) {
               i.undo(var3);
            }

            B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
         }, false, var1);
         B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
      }
   }

   private void load(y var1, float var2) {
      boolean var3 = i.isActive(var1);
      if (var3) {
         this.revert(var2);
      } else {
         i.w var4 = i.apply(var1);
         x var5 = this.library.existing(var1);
         if (var5 != null) {
            var5.loadedAt = var2;
         }

         this.toasts.show("check", "“" + var1.name + "” is now in use", "Undo", () -> {
            i.undo(var4);
            B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
         }, false, var2);
         B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
      }
   }

   private c openImport(float[] var1) {
      if (this.dialog instanceof c var2 && !var2.closing()) {
         return var2;
      } else {
         this.finishRename(false);
         this.search.blur();
         c var4 = new c(var1, var1x -> this.imported(var1x));
         this.dialog = var4;
         B0.m37(dev.uwuclient.or.h.EXPAND);
         return var4;
      }
   }

   private void imported(c.m var1) {
      List var2;
      if (var1.file() != null) {
         var2 = i.importFiles(List.of(var1.file()));
      } else {
         var2 = List.of(i.add(var1.entry()));
      }

      if (var2.isEmpty()) {
         this.toasts.warn("That config could not be added", this.time);
         B0.m37(dev.uwuclient.or.h.DENY);
      } else {
         float[] var3 = this.dialog != null
            ? this.dialog.point(0.5F, 0.75F)
            : new float[]{dev.uwuclient.er.t.get().mouseX(), dev.uwuclient.er.t.get().mouseY()};
         this.arrive(var2, var3[0], var3[1], this.time);
         this.offerLoad((y)var2.getFirst(), "Added “" + ((y)var2.getFirst()).name + "” to your library");
      }
   }

   private void offerLoad(y var1, String var2) {
      this.toasts.show("download", var2, "Load", () -> this.load(var1, this.time), false, this.time);
   }

   private void quickPaste(float var1, float var2, float var3) {
      String var4 = i.clipboard();
      y var5 = g.code(var4) == null ? i.read(var4) : null;
      if (var5 != null) {
         i.add(var5);
         this.arrive(List.of(var5), var1, var2, var3);
         this.offerLoad(var5, "Imported “" + var5.name + "” from your clipboard");
      } else {
         this.openImport(new float[]{var1 - 20.0F, var2 - 20.0F, 40.0F, 40.0F}).paste();
      }
   }

   private void arrive(List<y> var1, float var2, float var3, float var4) {
      if (this.views.selected() != 0) {
         this.switchView(0);
      }

      this.library.scrollTo(0.0F);

      for (int var5 = 0; var5 < var1.size(); var5++) {
         y var6 = (y)var1.get(var5);
         x var7 = this.library.card(var6);
         var7.bornAt = Float.MAX_VALUE;
         float[] var8 = this.library.cell(var5);
         this.effects.orb(var2, var3, var8[0], var8[1], var6.accent(), var4, () -> {
            var7.bornAt = this.time;
            B0.m37(dev.uwuclient.or.h.SELECT);
         });
      }
   }

   private void openExport(y var1, float[] var2) {
      if (this.dialog == null && var1.mine()) {
         this.finishRename(false);
         this.dialog = new h(var2, var1, new h.w() {
            @Override
            public void copied(y var1) {
               x var2x = p.this.library.existing(var1);
               if (var2x != null) {
                  var2x.loadedAt = p.this.time;
               }
            }

            @Override
            public void saveFile(y var1) {
               p.this.export(var1, p.this.time);
            }

            @Override
            public void publish(y var1, float var2x, float var3) {
               p.this.toggleShare(var1, var2x, var3, p.this.time);
            }
         });
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void copy(y var1, float var2) {
      i.copy(var1);
      this.toasts.show("copy", "Copied the config code of “" + var1.name + "”: anyone can import it", var2);
      B0.m37(dev.uwuclient.or.h.KEY_SET);
   }

   private void duplicate(y var1, float var2) {
      y var3 = i.duplicate(var1);
      this.library.card(var3).bornAt = var2 + 0.15F;
      this.toasts.show("copy-plus", "Duplicated as “" + var3.name + "”", var2);
      B0.m37(dev.uwuclient.or.h.SELECT);
   }

   private void delete(y var1, float var2) {
      x var3 = this.library.existing(var1);
      if (var3 != null && var3.shown) {
         this.effects.dust(var3.x, var3.y, var3.w, 194.0F, var1.accent(), var2, 90);
      }

      if (var3 == this.renaming) {
         this.finishRename(true);
      }

      i.e var4 = i.delete(var1);
      this.toasts.show("trash-2", "Deleted “" + var1.name + "”", "Undo", () -> this.restore(var4), false, var2);
      B0.m37(dev.uwuclient.or.h.COLLAPSE);
   }

   private void restore(i.e var1) {
      i.restore(var1);
      x var2 = this.library.card(var1.entry());
      var2.placed = false;
      var2.bornAt = this.time;
      B0.m37(dev.uwuclient.or.h.SELECT);
   }

   private void toggleShare(y var1, float var2, float var3, float var4) {
      if (i.isShared(var1)) {
         i.unshare(var1);
         this.effects.ring(var2, var3, var1.accent(), var4, 8.0F, 30.0F);
         this.toasts.show("cloud-off", "“" + var1.name + "” is no longer in Discover", var4);
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
      } else if (!i.share(var1)) {
         this.toasts.warn("All 5 places in Discover are in use: take one out first", var4);
         B0.m37(dev.uwuclient.or.h.DENY);
      } else {
         this.effects.ring(var2, var3, var1.accent(), var4, 8.0F, 46.0F);
         this.toasts
            .show(
               "globe",
               f.unreachable()
                  ? "“" + var1.name + "” goes into Discover once the server can be reached"
                  : "Published “" + var1.name + "”: anyone can find it in Discover",
               var4
            );
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void get(y var1, float var2, float var3, float var4) {
      if (!var1.mine() && !var1.added && !var1.own && var1.code != null) {
         var1.added = true;
         float[] var5 = this.views.center(0);
         this.effects.orb(var2, var3, var5[0], var5[1], var1.accent(), var4, () -> {
            this.views.bump(0);
            B0.m37(dev.uwuclient.or.h.SELECT);
         });
         f.get(
            var1.code,
            y.h.ADDED,
            (var2x, var3x) -> {
               if (var2x == null) {
                  var1.added = false;
                  this.toasts
                     .warn(
                        "offline".equals(var3x) ? "Can't reach the uwu client server: try again in a moment" : "Could not add “" + var1.name + "”", this.time
                     );
                  B0.m37(dev.uwuclient.or.h.DENY);
               } else {
                  this.library.card(var2x).bornAt = this.time + 0.3F;
                  this.offerLoad(var2x, "Added “" + var1.name + "” to your library");
               }
            }
         );
      }
   }

   private void like(y var1, float var2, float var3, float var4) {
      if (!var1.own) {
         f.like(var1, var1x -> {
            if ("link_required".equals(var1x)) {
               this.toasts.warn("Link your uwu client account to like configs", this.time);
            }
         });
         if (var1.liked) {
            this.effects.burst(var2, var3, dev.uwuclient.e7.w.PINK, var4, 10, 80.0F);
            B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
         } else {
            B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
         }
      }
   }

   private void choosePhoto(y var1) {
      B0.m37(dev.uwuclient.or.h.CLICK);
      a.choose(var2 -> {
         if (var2 != null) {
            this.setPhoto(var1, var2);
         }
      });
   }

   private void setPhoto(y var1, Path var2) {
      if (var1.mine()) {
         a.importPicture(var1, var2, (var2x, var3) -> {
            if (var2x == null) {
               this.toasts.warn(var3 == null ? "That picture could not be read. Try another PNG or JPG." : var3, this.time);
               B0.m37(dev.uwuclient.or.h.DENY);
            } else {
               i.photo(var1, var2x);
               this.toasts.show("image", "“" + var1.name + "” has a new photo", this.time);
               B0.m37(dev.uwuclient.or.h.SELECT);
            }
         });
      }
   }

   private void removePhoto(y var1, float var2) {
      String var3 = var1.photo;
      if (var3 != null) {
         i.photo(var1, null);
         this.toasts.show("image-off", "Took the photo off “" + var1.name + "”", "Undo", () -> i.photo(var1, var3), false, var2);
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
      }
   }

   private void copyCode(y var1, float var2) {
      if (var1.code != null) {
         i.toClipboard(var1.code);
         this.toasts.show("copy", "Copied " + var1.code + ": anyone can paste it into uwu client", var2);
         B0.m37(dev.uwuclient.or.h.KEY_SET);
      }
   }

   private void report(y var1, float var2) {
      f.report(var1, (var2x, var3) -> {
         if (var2x) {
            this.toasts.show("flag", "Reported “" + var1.name + "”: thank you, we will look at it", this.time);
         } else if ("link_required".equals(var3)) {
            this.toasts.warn("Link your uwu client account to report configs", this.time);
         } else {
            this.toasts.warn("Can't reach the uwu client server: try again in a moment", this.time);
         }
      });
      B0.m37(dev.uwuclient.or.h.CLICK);
   }

   private void export(y var1, float var2) {
      Path var3 = i.export(var1);
      if (var3 == null) {
         this.toasts.warn("Could not export “" + var1.name + "”", var2);
         B0.m37(dev.uwuclient.or.h.DENY);
      } else {
         this.toasts.show("file-down", "Saved “" + var1.name + "” as a file in your configs folder", "Show", this::openFolder, false, var2);
         B0.m37(dev.uwuclient.or.h.KEY_SET);
      }
   }

   private void openFolder() {
      try {
         Files.createDirectories(i.folder());
         class_156.method_668().method_60932(i.folder());
         B0.m37(dev.uwuclient.or.h.CLICK);
      } catch (Exception var2) {
         qo.LOGGER.warn("Could not open the configs folder", var2);
         B0.m37(dev.uwuclient.or.h.DENY);
      }
   }

   private void openSheet(y var1, x var2, float[] var3, float var4) {
      if (this.sheet == null) {
         this.finishRename(false);
         this.sheet = new l(var1, var2, var3, var4);
         this.grid().hide(var2);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void openSheet(x var1) {
      this.openSheet(var1.entry, var1, var1.cover(), 18.0F);
   }

   private void openMenu(x var1, float var2, float var3, float var4) {
      y var5 = var1.entry;
      ArrayList var6 = new ArrayList();
      if (var5.mine()) {
         boolean var7 = i.isActive(var5);
         if (var7 && i.changedSinceSaved()) {
            var6.add(new e.k("save", "Save changes", "Ctrl+S", false, () -> this.save(this.time)));
            var6.add(new e.k("rotate-ccw", "Undo changes", () -> this.revert(this.time)));
         } else if (!var7) {
            var6.add(new e.k("check", "Load", () -> this.load(var5, this.time)));
         }

         var6.add(new e.k("share", "Export", () -> this.openExport(var5, new float[]{var2 - 20.0F, var3 - 20.0F, 40.0F, 40.0F})));
         var6.add(new e.k("pen-line", "Rename", () -> this.startRename(var1)));
         var6.add(new e.k("copy-plus", "Duplicate", () -> this.duplicate(var5, this.time)));
         var6.add(new e.k(var5.photo == null ? "image-plus" : "image", var5.photo == null ? "Add photo" : "Change photo", () -> this.choosePhoto(var5)));
         if (var5.photo != null) {
            var6.add(new e.k("image-off", "Remove photo", () -> this.removePhoto(var5, this.time)));
         }

         var6.add(new e.k("trash-2", "Delete", null, true, () -> this.delete(var5, this.time)));
      } else {
         if (!var5.added && !var5.own) {
            var6.add(new e.k("download", "Get", () -> this.get(var5, var2, var3, this.time)));
         }

         if (!var5.own) {
            var6.add(new e.k("heart", var5.liked ? "Unlike" : "Like", () -> this.like(var5, var2, var3, this.time)));
         }

         var6.add(new e.k("eye", "Look inside", () -> this.openSheet(var1)));
         if (!var5.own) {
            var6.add(new e.k("flag", "Report", null, true, () -> this.report(var5, this.time)));
         }
      }

      this.menu = new e(var2, var3, var6, var4);
   }

   private void startRename(x var1) {
      this.finishRename(false);
      if (this.views.selected() != 0) {
         this.switchView(0);
      }

      this.search.blur();
      var1.startRename();
      this.renaming = var1;
      this.library.reveal(var1);
      B0.m37(dev.uwuclient.or.h.CLICK);
   }

   private void finishRename(boolean var1) {
      if (this.renaming != null) {
         this.renaming.endRename(var1);
         this.renaming = null;
      }
   }

   private void sheetAction(l var1, l.n var2, float var3) {
      y var4 = var1.entry;
      switch (var2) {
         case CLOSE:
            var1.close();
            B0.m37(dev.uwuclient.or.h.COLLAPSE);
            break;
         case LOAD:
            this.load(var4, var3);
            break;
         case SAVE:
            this.save(var3);
            break;
         case REVERT:
            this.revert(var3);
            break;
         case GET:
            float[] var8 = var1.primaryButton();
            this.get(var4, var8[0], var8[1], var3);
            break;
         case EXPORT:
            float[] var7 = var1.exportButton();
            var1.close();
            this.openExport(var4, var7);
            break;
         case LIKE:
            float[] var6 = var1.secondButton();
            this.like(var4, var6[0], var6[1], var3);
            break;
         case RENAME:
            var1.startRename();
            B0.m37(dev.uwuclient.or.h.CLICK);
            break;
         case DUPLICATE:
            var1.close();
            this.duplicate(var4, var3 + 0.25F);
            break;
         case PHOTO:
            this.choosePhoto(var4);
            break;
         case UNPHOTO:
            this.removePhoto(var4, var3);
            break;
         case COPY_CODE:
            this.copyCode(var4, var3);
            break;
         case REPORT:
            this.report(var4, var3);
            var1.reported();
            break;
         case DELETE:
            float[] var5 = var1.rect();
            this.effects.dust(var5[0], var5[1], var5[2], var5[3], var4.accent(), var3, 160);
            this.sheet = null;
            this.library.hide(null);
            this.discover.grid.hide(null);
            this.delete(var4, var3);
      }
   }

   public void mouseDown(float var1, float var2, int var3, float var4) {
      this.time = var4;
      if (this.menu != null) {
         if (!this.menu.closing()) {
            this.menu.mouseDown(var1, var2);
         }
      } else if (this.dialog != null) {
         this.dialog.mouseDown(var1, var2);
      } else if (this.sheet != null) {
         if (!this.sheet.closing()) {
            this.sheetAction(this.sheet, this.sheet.mouseDown(var1, var2), var4);
         }
      } else if (!this.toasts.mouseDown(var1, var2, var4)) {
         boolean var5 = this.search.mouseDown(var1, var2);
         if (this.renaming != null) {
            dev.uwuclient.e7.m.h var6 = this.renaming.field();
            if (var6 != null && var6.mouseDown(var1, var2)) {
               return;
            }

            this.finishRename(false);
         }

         if (!var5 && this.interactive) {
            if (this.tabsX >= 0.0F) {
               int var7 = this.views.mouseDown(var1, var2);
               if (var7 >= 0) {
                  if (var7 != Math.round(this.view.target())) {
                     this.switchView(var7);
                  }

                  return;
               }
            }

            if (this.newButton.hit(var1, var2)) {
               this.newButton.press();
               this.openNew(rect(this.newButton), true);
            } else if (this.importButton.hit(var1, var2)) {
               this.importButton.press();
               this.openImport(rect(this.importButton));
            } else {
               if (this.views.selected() == 0) {
                  this.libraryDown(var1, var2, var3, var4);
               } else {
                  this.discoverDown(var1, var2, var3, var4);
               }
            }
         }
      }
   }

   private void libraryDown(float var1, float var2, int var3, float var4) {
      switch (this.bar.mouseDown(var1, var2)) {
         case SAVE:
            this.save(var4);
            return;
         case REVERT:
            this.revert(var4);
            return;
         case SAVE_AS_NEW:
            this.openNew(this.bar.saveButton(), false);
            return;
         case OPEN:
            y var6 = i.active();
            if (var6 != null) {
               this.openSheet(var6, null, this.bar.thumbRect(), 13.0F);
            }

            return;
         default:
            if (this.emptyNew.hit(var1, var2)) {
               this.emptyNew.press();
               this.openNew(rect(this.emptyNew), true);
            } else if (this.emptyImport.hit(var1, var2)) {
               this.emptyImport.press();
               this.openImport(rect(this.emptyImport));
            } else {
               x var5 = this.library.cardAt(var1, var2);
               if (var5 != null) {
                  this.cardDown(var5, this.library, var1, var2, var3, var4);
               }
            }
      }
   }

   private void discoverDown(float var1, float var2, int var3, float var4) {
      u.o var5 = this.discover.mouseDown(var1, var2, var4);
      switch (var5.kind()) {
         case GET:
            float[] var8 = this.discover.getButton();
            this.get(var5.entry(), var8[0], var8[1], var4);
            return;
         case PREVIEW:
            float[] var7 = this.discover.bannerSky();
            this.openSheet(var5.entry(), null, var7, 22.0F);
            return;
         case LIKE:
            this.like(var5.entry(), var1, var2, var4);
            return;
         case CONSUMED:
            return;
         case RETRY:
            f.refresh(true);
            B0.m37(dev.uwuclient.or.h.CLICK);
            return;
         case LIBRARY:
            this.views.select(0);
            this.switchView(0);
            B0.m37(dev.uwuclient.or.h.TAB);
            return;
         default:
            x var6 = this.discover.grid.cardAt(var1, var2);
            if (var6 != null) {
               this.cardDown(var6, this.discover.grid, var1, var2, var3, var4);
            }
      }
   }

   private void cardDown(x var1, b var2, float var3, float var4, int var5, float var6) {
      if (var5 == 1) {
         this.openMenu(var1, var3, var4, var6);
      } else {
         switch (var1.hit(var3, var4)) {
            case MORE:
               var1.more.press();
               this.openMenu(var1, var1.more.x + var1.more.d, var1.more.y + var1.more.d + 6.0F, var6);
               break;
            case EXPORT:
               var1.export.press();
               this.openExport(var1.entry, new float[]{var1.export.x, var1.export.y, var1.export.d, var1.export.d});
               break;
            case LIKE:
               var1.like.press();
               this.like(var1.entry, var1.like.x + var1.like.d / 2.0F, var1.like.y + var1.like.d / 2.0F, var6);
               break;
            case LOAD:
               var1.pressMain();
               this.load(var1.entry, var6);
               break;
            case GET:
               var1.pressMain();
               this.get(var1.entry, var3, var4, var6);
               break;
            case OPEN:
               var2.press(var1);
         }
      }
   }

   public void mouseUp(float var1, float var2, float var3) {
      this.time = var3;
      this.search.mouseUp();
      if (this.renaming != null && this.renaming.field() != null) {
         this.renaming.field().mouseUp();
      }

      if (this.sheet != null) {
         this.sheet.mouseUp();
      }

      if (this.dialog != null) {
         this.dialog.mouseUp();
      }

      x var4 = this.library.release(var1, var2);
      x var5 = this.discover.grid.release(var1, var2);
      if (var5 != null) {
         var4 = var5;
      }

      if (var4 != null && this.sheet == null && this.menu == null && this.dialog == null && this.interactive) {
         this.openSheet(var4);
      }
   }

   public void mouseDrag(float var1, float var2) {
      this.search.mouseDrag(var1, var2);
      if (this.renaming != null && this.renaming.field() != null) {
         this.renaming.field().mouseDrag(var1, var2);
      }

      if (this.sheet != null) {
         this.sheet.mouseDrag(var1, var2);
      }

      if (this.dialog != null) {
         this.dialog.mouseDrag(var1, var2);
      }
   }

   public boolean scroll(float var1, float var2, double var3) {
      if (this.menu != null || this.dialog != null) {
         return true;
      } else if (this.sheet != null) {
         this.sheet.scroll(var3);
         return true;
      } else {
         this.grid().scroll(var3);
         return true;
      }
   }

   private dev.uwuclient.e7.m.h focusedField() {
      if (this.sheet != null && this.sheet.field() != null && this.sheet.field().focused()) {
         return this.sheet.field();
      } else if (this.renaming != null && this.renaming.field() != null && this.renaming.field().focused()) {
         return this.renaming.field();
      } else {
         return this.search.focused() ? this.search : null;
      }
   }

   public boolean keyPressed(int var1, boolean var2, boolean var3, float var4) {
      this.time = var4;
      if (this.dialog != null) {
         this.dialog.keyPressed(var1, var2);
         return true;
      } else {
         dev.uwuclient.e7.m.h var5 = this.focusedField();
         if (var5 != null) {
            boolean var10 = var5 != this.search;
            if (var1 == 256 && var10) {
               if (this.sheet != null && this.sheet.field() == var5) {
                  this.sheet.endRename(true);
               } else {
                  this.finishRename(true);
               }

               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            } else {
               var5.keyPressed(var1);
               if (var10 && !var5.focused()) {
                  if (this.sheet != null && this.sheet.field() == var5) {
                     this.sheet.endRename(false);
                  } else {
                     this.finishRename(false);
                  }
               }

               return true;
            }
         } else if (this.menu != null) {
            if (var1 == 256) {
               this.menu.close();
               B0.m37(dev.uwuclient.or.h.COLLAPSE);
            }

            return true;
         } else if (this.sheet != null) {
            if (var1 == 256) {
               this.sheet.close();
               B0.m37(dev.uwuclient.or.h.COLLAPSE);
            }

            return true;
         } else if (!this.interactive) {
            return false;
         } else {
            float var6 = dev.uwuclient.er.t.get().mouseX();
            float var7 = dev.uwuclient.er.t.get().mouseY();
            if (var2 && var1 == 86) {
               this.quickPaste(var6, var7, var4);
               return true;
            } else if (var2 && var1 == 67) {
               x var8 = this.grid().cardAt(var6, var7);
               y var9 = var8 != null ? var8.entry : i.active();
               if (var9 != null) {
                  this.copy(var9, var4);
               }

               return true;
            } else if (var2 && var1 == 83) {
               this.save(var4);
               return true;
            } else if (var2 && var1 == 78) {
               this.openNew(new float[]{var6 - 20.0F, var7 - 20.0F, 40.0F, 40.0F}, true);
               return true;
            } else if (var2 && var1 == 70) {
               this.search.focus();
               return true;
            } else if (var1 == 256 && !this.query.isEmpty()) {
               this.query = "";
               this.search.blur();
               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            } else {
               return false;
            }
         }
      }
   }

   public boolean charTyped(int var1, float var2) {
      this.time = var2;
      if (this.dialog != null) {
         this.dialog.typed(var1);
         return true;
      } else {
         dev.uwuclient.e7.m.h var3 = this.focusedField();
         if (var3 != null) {
            var3.charTyped(var1);
            return true;
         } else if (this.modal()) {
            return true;
         } else if (this.interactive && var1 != 47 && !Character.isWhitespace(var1) && !Character.isISOControl(var1)) {
            this.search.focus();
            this.search.charTyped(var1);
            return true;
         } else {
            return false;
         }
      }
   }

   public void drop(List<Path> var1, float var2, float var3, float var4) {
      this.time = var4;
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();

      for (Path var8 : var1) {
         (a.picture(var8) ? var5 : var6).add(var8);
      }

      if (!var5.isEmpty()) {
         y var9 = this.photoTarget(var2, var3);
         if (var9 == null) {
            this.toasts.warn("Drop a picture on one of your configs to give it a photo", var4);
            B0.m37(dev.uwuclient.or.h.DENY);
         } else {
            this.effects.ring(var2, var3, var9.accent(), var4, 6.0F, 120.0F);
            this.setPhoto(var9, (Path)var5.getFirst());
         }

         if (var6.isEmpty()) {
            return;
         }
      }

      if (this.menu != null) {
         this.menu.close();
      }

      if (this.sheet != null) {
         this.sheet.close();
      }

      if (this.dialog != null) {
         this.dialog.close();
      }

      this.effects.ring(var2, var3, dev.uwuclient.e7.w.PURPLE, var4, 6.0F, 150.0F);
      List var10 = i.importFiles(var6);
      if (var10.isEmpty()) {
         this.toasts.warn(var6.size() == 1 ? "That file is not a uwu client config" : "None of those files is a uwu client config", var4);
         B0.m37(dev.uwuclient.or.h.DENY);
      } else {
         this.arrive(var10, var2, var3, var4);
         if (var10.size() == 1) {
            this.offerLoad((y)var10.getFirst(), "Added “" + ((y)var10.getFirst()).name + "” from a file");
         } else {
            this.toasts.show("file-plus-2", "Added " + var10.size() + " configs from files", var4);
         }
      }
   }

   private y photoTarget(float var1, float var2) {
      if (this.sheet != null && !this.sheet.closing()) {
         return this.sheet.entry.mine() ? this.sheet.entry : null;
      } else {
         if (this.views.selected() == 0) {
            x var3 = this.library.cardAt(var1, var2);
            if (var3 != null) {
               return var3.entry;
            }

            float[] var4 = this.bar.thumbRect();
            if (var1 >= var4[0] - 12.0F && var1 <= var4[0] + 300.0F && var2 >= var4[1] - 12.0F && var2 <= var4[1] + var4[3] + 12.0F) {
               return i.active();
            }
         }

         return null;
      }
   }

   public void dev(String var1, String var2) {
      i.dry = true;
      float var3 = this.time;
      String[] var4 = var2.split(";");
      List var5 = this.grid().shown();
      x var6 = null;

      try {
         int var7 = var2.isEmpty() ? -1 : Integer.parseInt(var4[0]);
         var6 = var7 >= 0 && var7 < var5.size() ? (x)var5.get(var7) : null;
      } catch (NumberFormatException var11) {
      }

      switch (var1) {
         case "view":
            this.switchView(var2.startsWith("d") ? 1 : 0);
            break;
         case "new":
            this.openNew(rect(this.newButton), !var2.startsWith("c"));
            if (this.dialog instanceof t var15 && var4.length > 1) {
               var15.dev(var2.startsWith("c") ? 1 : 0, var4[1]);
            }
            break;
         case "create":
         case "importadd":
            if (this.dialog != null) {
               this.dialog.submit();
            }
            break;
         case "make":
            this.create(var4.length > 1 ? var4[1] : "", !var2.startsWith("c"));
            break;
         case "save":
         case "update":
            this.save(var3);
            break;
         case "revert":
            this.revert(var3);
            break;
         case "saveasnew":
            this.openNew(this.bar.saveButton(), false);
            break;
         case "open":
            if (var6 != null) {
               this.openSheet(var6);
            }
            break;
         case "close":
            if (this.sheet != null) {
               this.sheet.close();
            }

            if (this.menu != null) {
               this.menu.close();
            }

            if (this.dialog != null) {
               this.dialog.close();
            }
            break;
         case "menu":
            if (var6 != null) {
               this.openMenu(var6, var6.x + var6.w - 12.0F, var6.y + 46.0F, var3);
            }
            break;
         case "load":
            if (var6 != null) {
               this.load(var6.entry, var3);
            }
            break;
         case "copy":
            if (var6 != null) {
               this.copy(var6.entry, var3);
            }
            break;
         case "export":
            if (var6 != null) {
               this.openExport(var6.entry, new float[]{var6.x + var6.w - 60.0F, var6.y + 12.0F, 28.0F, 28.0F});
            }
            break;
         case "exportcopy":
            if (this.dialog instanceof h var14) {
               var14.copyCode();
            }
            break;
         case "sharecode":
            if (this.dialog instanceof h var13) {
               var13.askCode();
            }
            break;
         case "file":
            if (var6 != null) {
               this.export(var6.entry, var3);
            }
            break;
         case "publish":
            if (var6 != null) {
               this.toggleShare(var6.entry, var6.x + var6.w - 60.0F, var6.y + 26.0F, var3);
            }
            break;
         case "import":
            this.openImport(rect(this.importButton));
            break;
         case "importtext":
         case "importcode":
            this.openImport(rect(this.importButton)).dev(var2);
            break;
         case "importpaste":
            this.openImport(rect(this.importButton)).paste();
            break;
         case "importfile":
            this.openImport(rect(this.importButton)).file(Path.of(var2));
            break;
         case "paste":
            if (var2.equals("none")) {
               i.dryClipboard("");
            } else if (var6 != null) {
               i.dryClipboard(i.encode(var6.entry));
            } else {
               i.dryClipboard(var2);
            }

            this.quickPaste(760.0F, 300.0F, var3);
            break;
         case "delete":
            if (var6 != null) {
               this.delete(var6.entry, var3);
            }
            break;
         case "undo":
            this.toasts.act(var3);
            break;
         case "rename":
            if (var6 != null) {
               this.startRename(var6);
            }
            break;
         case "duplicate":
            if (var6 != null) {
               this.duplicate(var6.entry, var3);
            }
            break;
         case "get":
            if (var6 != null) {
               this.get(var6.entry, var6.x + var6.w - 40.0F, var6.y + 194.0F - 30.0F, var3);
            }
            break;
         case "like":
            if (var6 != null) {
               this.like(var6.entry, var6.x + var6.w - 80.0F, var6.y + 26.0F, var3);
            }
            break;
         case "report":
            if (var6 != null) {
               this.report(var6.entry, var3);
            }
            break;
         case "photo":
            if (var6 != null && var4.length > 1) {
               this.setPhoto(var6.entry, Path.of(var2.substring(var2.indexOf(59) + 1)));
            }
            break;
         case "sheetphoto":
            if (this.sheet != null) {
               this.setPhoto(this.sheet.entry, Path.of(var2));
            }
            break;
         case "choose":
            if (var6 != null) {
               this.choosePhoto(var6.entry);
            }
            break;
         case "unphoto":
            if (var6 != null) {
               this.removePhoto(var6.entry, var3);
            }
            break;
         case "refresh":
            f.refresh(true);
            break;
         case "feature":
            this.discover.feature(Integer.parseInt(var2), var3);
            break;
         case "tag":
            this.discover.tag(var2);
            break;
         case "sort":
            this.discover.sort(Integer.parseInt(var2));
            break;
         case "search":
            this.query = var2;
            this.library.scrollTo(0.0F);
            this.discover.grid.scrollTo(0.0F);
            break;
         case "scroll":
            this.grid().scrollTo(Float.parseFloat(var2));
            break;
         case "sheetscroll":
            if (this.sheet != null) {
               this.sheet.scrollTo(Float.parseFloat(var2));
            }
            break;
         case "drop":
            if (var4.length >= 3 && var4[0].matches("[0-9.]+") && var4[1].matches("[0-9.]+")) {
               this.drop(List.of(Path.of(var2.substring(var4[0].length() + var4[1].length() + 2))), Float.parseFloat(var4[0]), Float.parseFloat(var4[1]), var3);
            } else {
               this.drop(List.of(Path.of(var2)), 760.0F, 420.0F, var3);
            }
            break;
         case "empty":
            i.clear();
            break;
         case "status":
            m.checkStatus(true);
            y var12 = i.active();
            qo.LOGGER
               .info(
                  "Configs: {} configs, in use {}, {} unsaved changes, server online {} (share codes {})",
                  new Object[]{i.mine().size(), var12 == null ? "none" : var12.name, i.unsavedChanges(), m.online(), m.shareCodes()}
               );
            break;
         case "roundtrip":
            w.run();
            break;
         case "stats":
            dev.uwuclient.er.t.c var9 = dev.uwuclient.er.t.get().stats();
            qo.LOGGER
               .info(
                  "Configs page: {} quads, {} batches, {} passes, {} ms on the CPU",
                  new Object[]{var9.quads, var9.batches, var9.passes, String.format(Locale.ROOT, "%.2f", var9.cpuMillis)}
               );
            break;
         default:
            qo.LOGGER.warn("Unknown configs dev action {}", var1);
      }
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static float smooth(float var0) {
      var0 = clamp01(var0);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }
}
