package dev.uwuclient.e7.i;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.qe.dd;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.class_310;
import org.lwjgl.glfw.GLFW;

final class n {
   private static final float MAX_WIDTH = 620.0F;
   private static final float HEADER = 108.0F;
   private static final float FOOTER = 52.0F;
   private static final float PAD = 28.0F;
   private static final float ROW = 58.0F;
   private static final float DOCK_WIDTH = 440.0F;
   private static final float DOCK_HEADER = 84.0F;
   private static final float DOCK_MARGIN = 22.0F;
   private static final float DOCK_WIDTH_RIGHT = 392.0F;
   final dev.uwuclient.eb.v module;
   private final dev.uwuclient.e7.i.w origin;
   private final dev.uwuclient.ex.z open = new dev.uwuclient.ex.z(0.0F, 250.0F, 29.0F);
   private final dev.uwuclient.ex.z scroll = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z closeHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z resetHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final List<n.c> rows = new ArrayList<>();
   private final Object closeKey = new Object();
   private final Object resetKey = new Object();
   private boolean closing;
   private float scrollTarget;
   private float maxScroll;
   private float px;
   private float py;
   private float pw;
   private float ph;
   private float rowsTop;
   private float rowsBottom;
   private dev.uwuclient.e7.i.j sheet;
   private dev.uwuclient.e7.i.b picker;
   private final dev.uwuclient.ex.z dock = new dev.uwuclient.ex.z(0.0F, 190.0F, 25.0F);
   private boolean studioOpen;
   private final dev.uwuclient.ex.z live = dev.uwuclient.ex.z.smooth(0.0F);

   n(dev.uwuclient.eb.v var1, dev.uwuclient.e7.i.w var2) {
      this.module = var1;
      this.origin = var2;
      this.open.target(1.0F);
      if (var1 instanceof dev.uwuclient.qs.q var3) {
         this.rows.add(new n.p(var3));
      }

      if (var1 instanceof dev.uwuclient.u.e var37) {
         this.rows.add(new n.s(var37));
      }

      if (var1 instanceof dev.uwuclient.r.z var38) {
         this.rows.add(new n.lo(var38));
      }

      if (var1 instanceof dev.uwuclient.ok.u) {
         this.rows.add(new n.b());
      }

      if (var1 instanceof dev.uwuclient.a.r) {
         this.rows.add(new n.l1());
      }

      if (var1.toggleable()) {
         this.rows.add(new n.lj("Enabled", "Turn " + var1.name() + " on or off", var1::switchedOn, var1::setEnabled, () -> true));
         if (!var1.keybindToggles()) {
            this.rows.add(new n.u(var1));
         }
      }

      if (var1 instanceof dev.uwuclient.oz.r var39) {
         this.rows.add(new n.l4(var39));
      }

      dev.uwuclient.e7.i.y var40 = var1.studio();
      if (var1 instanceof dev.uwuclient.b.k var4) {
         this.rows.add(new n.le(var4));
      }

      if (var40 != null) {
         this.rows.add(new n.lx(var40, this::openStudio, () -> !this.studioOpen));
      }

      if (B0.m119(var1)) {
         this.rows.add(new n.d(var1));
      }

      if (var1 instanceof dev.uwuclient.o.i.u var41) {
         this.rows.add(new n.o(var41));
      }

      if (var1 instanceof dev.uwuclient.o.i.m var42) {
         this.rows.add(new n.lf(var42));
      }

      if (var1 instanceof dev.uwuclient.e9.z var43) {
         this.rows.add(new n.lz(var43));
      }

      if (var1 instanceof dev.uwuclient.o1.l var44) {
         this.rows.add(new n.j(var44));
      }

      if (var1 instanceof dev.uwuclient.e_.e var45) {
         this.rows.add(new n.a(var45));
      }

      if (var1 instanceof dev.uwuclient.of.b var46) {
         this.rows.add(new n.lh(var46));
      }

      if (var1 instanceof dev.uwuclient.ek.h var47) {
         this.rows.add(new n.ly(var47));
      }

      n.m var48 = null;

      for (dev.uwuclient.eb.k.d var6 : var1.settings()) {
         if (!(var1 instanceof dev.uwuclient.qs.q var7 && var6 == var7.style)
            && !(var1 instanceof dev.uwuclient.u.e var49 && var49.pickerSetting(var6))
            && !(var1 instanceof dev.uwuclient.o.i.u var50 && var6 == var50.placement)
            && !(var1 instanceof dev.uwuclient.o.i.m var51 && var6 == var51.style)) {
            if (var1 instanceof dev.uwuclient.ox.c var52 && var52.colourSetting(var6)) {
               if (var6 == var52.colours.getFirst().mode()) {
                  this.rows.add(new n.h(var52));
               }
            } else if (!(var1 instanceof dev.uwuclient.o4.h var53 && var53.findRegion(var6))) {
               String var54 = var1.sectionBefore(var6);
               if (var54 != null) {
                  var48 = new n.m(var54);
                  this.rows.add(var48);
               }

               Object var8 = null;
               if (var6 instanceof dev.uwuclient.eb.k.v var9) {
                  var8 = new n.lj(var9.name(), var9.description(), var9::enabled, var9::set, var9::visible);
               } else if (var6 instanceof dev.uwuclient.eb.k.t var10) {
                  var8 = var10.slots() != null ? new n.ln(var10) : new n.f(var10);
               } else if (var6 instanceof dev.uwuclient.eb.k.y var11) {
                  var8 = var1 instanceof dev.uwuclient.eb.t.k var36 && var6 == var36.soundStyle
                     ? new n.lq(var36)
                     : (
                        var1 instanceof dev.uwuclient.on.z var35 && var6 == var35.style
                           ? new n.lw(var35)
                           : (
                              var1 instanceof dev.uwuclient.ox.c var34 && var6 == var34.style
                                 ? new n.g(var34)
                                 : (
                                    var1 instanceof dev.uwuclient.qs.q var33 && var6 == var33.style
                                       ? new n.p(var33)
                                       : (
                                          var1 instanceof dev.uwuclient.e.a var32 && var6 == var32.layout
                                             ? new n.z(var32)
                                             : (
                                                var1 instanceof dev.uwuclient.t.q var31 && var6 == var31.style
                                                   ? new n.k(var31)
                                                   : (
                                                      var1 instanceof dev.uwuclient.f.q var30 && var6 == var30.preset
                                                         ? new n.v(var30)
                                                         : (
                                                            var1 instanceof dev.uwuclient.ou.v var29 && var6 == var29.style
                                                               ? new n.lc(var29)
                                                               : (
                                                                  var1 instanceof dev.uwuclient.ql.m var28 && var6 == var28.style
                                                                     ? new n.lb(var28)
                                                                     : (
                                                                        var1 instanceof dev.uwuclient.s.m var27 && var6 == var27.design
                                                                           ? new n.x(var27)
                                                                           : (
                                                                              var1 instanceof dev.uwuclient.e8.v var26 && var6 == var26.skin
                                                                                 ? new n.t(var26)
                                                                                 : (
                                                                                    var1 instanceof dev.uwuclient.oc.v var25 && var6 == var25.shape
                                                                                       ? new n.l6(var25)
                                                                                       : (
                                                                                          var1 instanceof dev.uwuclient.od.v var24 && var6 == var24.style
                                                                                             ? new n.ls(var24)
                                                                                             : (
                                                                                                var1 instanceof dev.uwuclient.e0.o var23 && var6 == var23.style
                                                                                                   ? new n.lp(var23)
                                                                                                   : (
                                                                                                      var1 instanceof dev.uwuclient.ez.x var22
                                                                                                            && var6 == var22.palette
                                                                                                         ? new n.l(var22)
                                                                                                         : (
                                                                                                            var1 instanceof dev.uwuclient.oo.y var21
                                                                                                                  && var6 == var21.palette
                                                                                                               ? new n.l2(var21)
                                                                                                               : (
                                                                                                                  var1 instanceof dev.uwuclient.en.a var20
                                                                                                                        && var6 == var20.design
                                                                                                                     ? new n.e(var20)
                                                                                                                     : (
                                                                                                                        var6
                                                                                                                              == dev.uwuclient.eb.y.INTERFACE.logo
                                                                                                                           ? new n.li(var11)
                                                                                                                           : (
                                                                                                                              var1 instanceof dev.uwuclient.oi.j var19
                                                                                                                                    && var6 == var19.style
                                                                                                                                 ? new n.w(var19)
                                                                                                                                 : (
                                                                                                                                    var1 instanceof dev.uwuclient.ei.y var18
                                                                                                                                          && var6
                                                                                                                                             == var18.design
                                                                                                                                       ? new n.i(var18)
                                                                                                                                       : new n.y(var11)
                                                                                                                                 )
                                                                                                                           )
                                                                                                                     )
                                                                                                               )
                                                                                                         )
                                                                                                   )
                                                                                             )
                                                                                       )
                                                                                 )
                                                                           )
                                                                     )
                                                               )
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           )
                     );
               } else if (var6 instanceof dev.uwuclient.eb.k.w var12) {
                  var8 = var6 == dev.uwuclient.eb.y.INTERFACE.accent ? new n.lm(var12) : new n.lr(var12);
               } else if (var6 instanceof dev.uwuclient.eb.k.l var13) {
                  if (dev.uwuclient.ov.v.linked() && var13 == dev.uwuclient.eb.y.PROFILE.name) {
                     var8 = new n.r();
                  } else {
                     var8 = new n.l8(var13);
                  }
               } else if (var6 instanceof dev.uwuclient.eb.k.h var14) {
                  var8 = new n.l7(var14, () -> this.openSheet(() -> new dev.uwuclient.e7.i.j(var14)), () -> {
                     long var1x = var14.get().stream().filter(dev.uwuclient.eb.k.h.q::complete).count();
                     return var1x == 0L ? "Add names" : (var1x == 1L ? "1 name" : var1x + " names");
                  });
               } else if (var6 instanceof dev.uwuclient.eb.k.e var15) {
                  var8 = new n.l7(
                     var15,
                     () -> this.openSheet(() -> new dev.uwuclient.e7.i.j(var15)),
                     () -> {
                        List var1x = var15.names();
                        return var1x.isEmpty()
                           ? "Add players"
                           : (var1x.size() == 1 ? dev.uwuclient.i.c.plain((String)var1x.getFirst()) : var1x.size() + " players");
                     }
                  );
               } else if (var6 instanceof dev.uwuclient.eb.k.m var16) {
                  var8 = new n.ld(var16, this::openPicker, () -> this.picker);
               } else if (var6 instanceof dev.uwuclient.eb.k.k var17) {
                  var8 = new n.u(var17);
               }

               if (var8 != null) {
                  this.rows.add((n.c)var8);
                  if (var48 != null) {
                     var48.members.add((n.c)var8);
                  }
               }

               if (var1 instanceof dd var56 && var6 == var56.voice) {
                  n.ll var58 = new n.ll(var56);
                  this.rows.add(var58);
                  if (var48 != null) {
                     var48.members.add(var58);
                  }
               }

               if (var1 instanceof dd var57 && var6 == var57.media) {
                  n.l0 var59 = new n.l0(var57);
                  this.rows.add(var59);
                  if (var48 != null) {
                     var48.members.add(var59);
                  }
               }
            } else if (var6 == var53.findRegions.getFirst()) {
               n.q var55 = new n.q(var53);
               this.rows.add(var55);
               if (var48 != null) {
                  var48.members.add(var55);
               }
            }
         }
      }

      if (var1.toggleable() && var1.keybindToggles()) {
         this.rows.add(new n.u(var1));
      }

      if (var1 instanceof dev.uwuclient.ok.u) {
         this.rows.add(new n.l9());
      }
   }

   float progress() {
      return this.open.value();
   }

   boolean closing() {
      return this.closing;
   }

   boolean finished() {
      return this.closing && this.open.value() < 0.015F;
   }

   void close() {
      this.endRecording(false);
      this.closeStudio();
      if (this.sheet != null) {
         this.sheet.close();
      }

      if (this.picker != null) {
         this.picker.close();
      }

      if (!this.closing) {
         this.closing = true;
         this.open.target(0.0F);
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
      }
   }

   dev.uwuclient.e7.i.y studio() {
      return this.studioOpen ? this.module.studio() : null;
   }

   float docked() {
      return Math.max(0.0F, Math.min(1.0F, this.dock.value()));
   }

   boolean contains(float var1, float var2) {
      return var1 >= this.px && var1 <= this.px + this.pw && var2 >= this.py && var2 <= this.py + this.ph;
   }

   float right() {
      return this.px + this.pw;
   }

   float left() {
      return this.px;
   }

   void openStudio() {
      dev.uwuclient.e7.i.y var1 = this.module.studio();
      if (var1 != null && !this.studioOpen && !this.closing) {
         this.studioOpen = true;
         this.dock.target(1.0F);
         this.scrollTarget = 0.0F;
         var1.setOpen(true);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   void closeStudio() {
      dev.uwuclient.e7.i.y var1 = this.module.studio();
      if (this.studioOpen && var1 != null) {
         this.studioOpen = false;
         this.dock.target(0.0F);
         var1.setOpen(false);
         B0.m37(dev.uwuclient.or.h.COLLAPSE);
      }
   }

   private void openSheet(Supplier<dev.uwuclient.e7.i.j> var1) {
      if (this.sheet == null && !this.closing) {
         this.sheet = (dev.uwuclient.e7.i.j)var1.get();
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private void openPicker(dev.uwuclient.eb.k.m var1, float[] var2) {
      if (this.picker == null && this.sheet == null && !this.closing) {
         this.picker = new dev.uwuclient.e7.i.b(var1, var2[0], var2[1], var2[2], var2[3]);
         B0.m37(dev.uwuclient.or.h.EXPAND);
      }
   }

   private dev.uwuclient.e7.i.b activePicker() {
      return this.picker != null && !this.picker.closing() ? this.picker : null;
   }

   private dev.uwuclient.e7.i.j activeSheet() {
      return this.sheet != null && !this.sheet.closing() ? this.sheet : null;
   }

   boolean busy() {
      if (this.sheet == null && this.picker == null) {
         for (n.c var2 : this.rows) {
            if (var2.capturesKeys()) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   boolean creamyPreviewAt(float var1, float var2) {
      if (!this.closing && !(var2 < this.rowsTop) && !(var2 >= this.rowsBottom)) {
         for (n.c var4 : this.rows) {
            if (var4 instanceof n.lq var5 && var2 >= var4.y && var2 < var4.y + var4.height() && var5.preview.contains(var1, var2)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   void render(dev.uwuclient.e7.e.s var1) {
      boolean var2 = var1.masked();
      if (this.sheet != null || this.picker != null) {
         var1.mask(true);
      }

      this.renderPanel(var1);
      var1.mask(var2);
      if (this.sheet != null) {
         this.sheet.render(var1);
         if (this.sheet.finished()) {
            this.sheet = null;
         }
      }

      if (this.picker != null) {
         this.picker.render(var1);
         if (this.picker.finished()) {
            this.picker = null;
         }
      }
   }

   private void renderPanel(dev.uwuclient.e7.e.s var1) {
      dev.uwuclient.er.w var2 = var1.canvas;
      float var3 = this.open.update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      float var4 = Math.max(0.0F, Math.min(1.0F, var3));
      float var5 = var2.width();
      float var6 = var2.height();
      float var7 = 0.0F;

      for (n.c var9 : this.rows) {
         var9.presence.target(var9.visible() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
         var7 += var9.height();
      }

      float var41 = this.dock.update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      float var42 = Math.max(0.0F, Math.min(1.0F, var41));
      float var10 = lerp(108.0F, 84.0F, var42);
      float var11 = 76.0F;
      float var12 = var6 - 34.0F;
      float var13 = Math.min(620.0F, var5 - 96.0F);
      float var14 = Math.min(var12 - var11, 108.0F + var7 + 52.0F + 8.0F);
      dev.uwuclient.e7.i.y var15 = this.module.studio();
      dev.uwuclient.e7.i.y.d var16 = var15 != null ? var15.dock() : dev.uwuclient.e7.i.y.d.TOP_LEFT;
      boolean var17 = var16 == dev.uwuclient.e7.i.y.d.RIGHT;
      float var18 = var17 ? Math.min(392.0F, var5 * 0.34F) : Math.min(440.0F, var5 * 0.42F);
      float var19 = Math.min(var6 - 44.0F, 84.0F + var7 + 52.0F + 8.0F);
      this.pw = lerp(var13, var18, var41);
      this.ph = lerp(var14, var19, var41);
      this.px = lerp(var5 / 2.0F - var13 / 2.0F, var16.right() ? var5 - 22.0F - var18 : 22.0F, var41);
      this.py = lerp(Math.max(var11, Math.min(var6 / 2.0F - var14 / 2.0F, var12 - var14)), var17 ? Math.max(22.0F, var6 / 2.0F - var19 / 2.0F) : 22.0F, var41);
      var2.rect(0.0F, 0.0F, var5, var6, dev.uwuclient.er.v.withAlpha(B0.m32(-16514294), 0.38F * var4 * (1.0F - var42)));
      var2.captureBackdrop();
      dev.uwuclient.e7.i.w var20 = this.origin;
      float var21 = lerp(var20.x, this.px, var3);
      float var22 = lerp(var20.y, this.py, var3);
      float var23 = lerp(var20.w, this.pw, var3);
      float var24 = lerp(112.0F, this.ph, var3);
      float var25 = lerp(18.0F, 24.0F, var4);
      B0.m33(var2, var21, var22, var23, var24, var25, lerp(0.3F, 1.0F, var4), this.module.switchedOn() ? 0.35F : 0.12F);
      if (var42 > 0.01F) {
         var2.roundRect(var21, var22, var23, var24, var25, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.5F * var42));
      }

      var2.snowLedge(List.of(n.class, this.module), var21, var22, var23, var24, var25);
      float var26 = lerp(28.0F, 22.0F, var42);
      float var27 = lerp(40.0F, lerp(52.0F, 42.0F, var42), var3);
      B0.m112(
         var2,
         lerp(var20.x + 18.0F, this.px + var26, var3),
         lerp(var20.y + 18.0F, this.py + var26, var3),
         var27,
         lerp(12.0F, lerp(15.0F, 13.0F, var42), var3),
         this.module.icon(),
         this.module.switchedOn() ? 1.0F : 0.0F,
         0.0F
      );
      float var28 = this.px + var26 + lerp(70.0F, 56.0F, var42);
      float var29 = lerp(14.5F, lerp(22.0F, 18.0F, var42), var3);
      float var30 = lerp(var20.y + 66.0F, this.py + lerp(29.0F, 23.0F, var42), var3);
      var2.text(dev.uwuclient.er.o.y.SEMIBOLD, this.module.name(), lerp(var20.x + 18.0F, var28, var3), var30, var29, dev.uwuclient.e7.w.TEXT);
      float var31 = lerp(11.5F, lerp(12.5F, 11.5F, var42), var3);
      float var32 = lerp(var20.w - 36.0F, this.pw - var26 * 2.0F - lerp(70.0F, 56.0F, var42) - 48.0F, var3);
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         B0.m34(dev.uwuclient.er.o.y.REGULAR, this.module.description(), var31, var32, 0.0F),
         lerp(var20.x + 18.0F, var28, var3),
         lerp(var20.y + 86.0F, this.py + lerp(61.0F, 49.0F, var42), var3),
         var31,
         dev.uwuclient.e7.w.TEXT_2
      );
      this.livePill(var1, var2, var28 + var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, this.module.name(), var29) + 10.0F, var30 + var29 * 0.5F);
      float var33 = smooth((var3 - 0.45F) / 0.55F);
      if (!(var33 <= 0.01F)) {
         var2.pushAlpha(var33);
         this.closeButton(var1, var2);
         this.rowsTop = this.py + var10;
         this.rowsBottom = this.py + this.ph - 52.0F;
         var2.rect(this.px + 28.0F, this.rowsTop - 0.5F, this.pw - 56.0F, 1.0F, 318767103);
         float var34 = this.rowsBottom - this.rowsTop;
         this.maxScroll = Math.max(0.0F, var7 - var34);
         this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
         float var35 = this.scroll.target(this.scrollTarget).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
         var2.pushClip(this.px, this.rowsTop, this.pw, var34);
         float var36 = this.rowsTop - var35;

         for (int var37 = 0; var37 < this.rows.size(); var37++) {
            n.c var38 = this.rows.get(var37);
            float var39 = var38.height();
            if (var39 > 0.5F && var36 + var39 > this.rowsTop - 4.0F && var36 < this.rowsBottom + 4.0F) {
               float var40 = (1.0F - var33) * (8 + var37 * 4);
               var2.pushAlpha(var38.presence.value());
               var38.render(var1, this.px + 28.0F, var36 + var40, this.pw - 56.0F, this.closing ? 0.0F : 1.0F);
               var2.popAlpha();
               if (var37 < this.rows.size() - 1 && var39 > 1.0F && !(var38 instanceof n.m)) {
                  var2.rect(this.px + 28.0F, var36 + var39 - 0.5F, this.pw - 56.0F, 1.0F, dev.uwuclient.er.v.fade(268435455, var38.presence.value()));
               }
            }

            var38.y = var36;
            var36 += var39;
         }

         var2.popClip();
         this.footer(var1, var2);
         var2.popAlpha();
      }
   }

   private void livePill(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4) {
      float var5 = this.live.target(this.studioOpen ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      if (!(var5 <= 0.01F)) {
         var2.pushAlpha(var5);
         float var6 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "LIVE", 9.0F);
         float var7 = var6 + 24.0F;
         float var8 = 18.0F;
         float var9 = var4 - var8 / 2.0F;
         var2.roundRect(var3, var9, var7, var8, var8 / 2.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.16F));
         var2.roundRectOutline(var3, var9, var7, var8, var8 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F));
         float var10 = 0.55F + 0.45F * (float)Math.sin(var1.time * 3.2F);
         var2.glowCircle(var3 + 9.0F, var4, 2.5F, 6.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PINK, 0.5F * var10));
         var2.circle(var3 + 9.0F, var4, 2.5F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.PINK, var10));
         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "LIVE",
            var3 + 16.0F,
            var4,
            9.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE,
            0.08F
         );
         var2.popAlpha();
      }
   }

   private void closeButton(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2) {
      float var3 = 30.0F;
      float var4 = this.px + this.pw - 20.0F - var3;
      float var5 = this.py + 20.0F;
      boolean var6 = var1.hover(this.closeKey, var4, var5, var3, var3, dev.uwuclient.e7.e.s.a.HAND);
      float var7 = this.closeHover.target(var6 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      var2.circle(var4 + var3 / 2.0F, var5 + var3 / 2.0F, var3 / 2.0F, dev.uwuclient.er.v.withAlpha(-1, 0.05F + 0.08F * var7));
      var2.icon("x", var4 + var3 / 2.0F, var5 + var3 / 2.0F, 15.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var7));
   }

   private void footer(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2) {
      float var3 = this.py + this.ph - 52.0F;
      var2.rect(this.px + 28.0F, var3, this.pw - 56.0F, 1.0F, 318767103);
      float var4 = var3 + 26.0F;
      if (!(this.module instanceof dev.uwuclient.a.r)) {
         boolean var5 = false;

         for (dev.uwuclient.eb.k.d var7 : this.module.settings()) {
            var5 |= !var7.isDefault();
         }

         String var12 = "Reset to defaults";
         float var14 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var12, 12.0F);
         boolean var8 = var5 && var1.hover(this.resetKey, this.px + 28.0F - 6.0F, var4 - 14.0F, var14 + 32.0F, 28.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var9 = this.resetHover.target(var8 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         int var10 = var5
            ? dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var9)
            : dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.6F);
         var2.icon("rotate-ccw", this.px + 28.0F + 7.0F, var4, 13.0F, var10);
         var2.text(dev.uwuclient.er.o.y.MEDIUM, var12, this.px + 28.0F + 20.0F, var4, 12.0F, var10, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      }

      float var11 = this.px + this.pw - 28.0F;
      String var13 = this.studioOpen ? "to go back" : "to close";
      float var15 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var13, 11.0F);
      var2.text(dev.uwuclient.er.o.y.MEDIUM, var13, var11, var4, 11.0F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      B0.m93(var2, "Esc", var11 - var15 - 8.0F - 32.0F, var4, 9.5F, dev.uwuclient.e7.w.TEXT_2);
   }

   void endRecording(boolean var1) {
      if (this.module instanceof dd var2) {
         var2.recorder.release(var1 && !var2.switchedOn() && !this.closing);
      }
   }

   void checkRecording(class_310 var1, boolean var2) {
      if (this.module instanceof dd var3 && var3.recorder.holding()) {
         if (!var2 && var1.method_1569() && !var3.switchedOn()) {
            if (GLFW.glfwGetMouseButton(var1.method_22683().method_4490(), 0) != 1) {
               this.endRecording(true);
            }
         } else {
            this.endRecording(false);
         }
      }
   }

   boolean mouseDown(float var1, float var2, int var3) {
      if (this.closing) {
         return true;
      } else {
         dev.uwuclient.e7.i.j var4 = this.activeSheet();
         if (var4 != null) {
            var4.mouseDown(var1, var2, var3);
            return true;
         } else if (this.picker != null) {
            this.picker.mouseDown(var1, var2, var3);
            return true;
         } else {
            for (n.c var6 : this.rows) {
               if (var6 instanceof n.l8 var7 && !var7.field.contains(var1, var2)) {
                  var7.field.blur();
               }
            }

            if (!(var1 < this.px) && !(var1 > this.px + this.pw) && !(var2 < this.py) && !(var2 > this.py + this.ph)) {
               float var12 = 30.0F;
               float var13 = this.px + this.pw - 20.0F - var12;
               float var14 = this.py + 20.0F;
               if (var1 >= var13 && var1 <= var13 + var12 && var2 >= var14 && var2 <= var14 + var12) {
                  if (this.studioOpen) {
                     this.closeStudio();
                  } else {
                     this.close();
                  }

                  return true;
               } else {
                  float var8 = this.py + this.ph - 26.0F;
                  if (var2 > var8 - 14.0F && var2 < var8 + 14.0F && var1 < this.px + 28.0F + 150.0F) {
                     boolean var16 = false;

                     for (dev.uwuclient.eb.k.d var11 : this.module.settings()) {
                        var16 |= !var11.isDefault();
                        var11.reset();
                     }

                     if (var16) {
                        B0.m37(dev.uwuclient.or.h.CLICK);
                     }

                     return true;
                  } else {
                     if (var2 >= this.rowsTop && var2 <= this.rowsBottom) {
                        for (n.c var10 : this.rows) {
                           if (var10.presence.value() > 0.5F && var10.mouseDown(var1, var2, var3)) {
                              return true;
                           }
                        }
                     }

                     for (n.c var17 : this.rows) {
                        var17.clickedElsewhere();
                     }

                     return true;
                  }
               }
            } else {
               if (!this.studioOpen) {
                  this.close();
               }

               return true;
            }
         }
      }
   }

   void mouseDrag(float var1, float var2) {
      if (this.sheet != null) {
         this.sheet.mouseDrag(var1, var2);
      }

      if (this.picker != null) {
         this.picker.mouseDrag(var1, var2);
      }

      for (n.c var4 : this.rows) {
         var4.mouseDrag(var1, var2);
      }
   }

   void mouseUp() {
      if (this.sheet != null) {
         this.sheet.mouseUp();
      }

      if (this.picker != null) {
         this.picker.mouseUp();
      }

      for (n.c var2 : this.rows) {
         var2.mouseUp();
      }
   }

   void scroll(double var1) {
      dev.uwuclient.e7.i.j var3 = this.activeSheet();
      if (var3 != null) {
         var3.scroll(var1);
      } else if (this.picker != null) {
         this.picker.scroll(var1);
      } else {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, this.scrollTarget - var1 * 48.0));
      }
   }

   boolean keyPressed(int var1) {
      dev.uwuclient.e7.i.j var2 = this.activeSheet();
      if (var2 != null) {
         var2.keyPressed(var1);
         return true;
      } else if (this.picker != null) {
         dev.uwuclient.e7.i.b var5 = this.activePicker();
         if (var5 != null) {
            var5.keyPressed(var1);
         }

         return true;
      } else {
         for (n.c var4 : this.rows) {
            if (var4.keyPressed(var1)) {
               return true;
            }
         }

         if (var1 == 256) {
            if (this.studioOpen) {
               this.closeStudio();
            } else {
               this.close();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   boolean charTyped(int var1) {
      dev.uwuclient.e7.i.j var2 = this.activeSheet();
      if (var2 != null) {
         var2.charTyped(var1);
         return true;
      } else if (this.picker != null) {
         dev.uwuclient.e7.i.b var5 = this.activePicker();
         if (var5 != null) {
            var5.charTyped(var1);
         }

         return true;
      } else {
         for (n.c var4 : this.rows) {
            if (var4.charTyped(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   private static float smooth(float var0) {
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static final class a extends n.c {
      private final dev.uwuclient.e_.u preview;

      a(dev.uwuclient.e_.e var1) {
         super("Preview", null);
         this.preview = new dev.uwuclient.e_.u(var1);
      }

      @Override
      float baseHeight() {
         return 214.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class b extends n.c {
      private static final float HEIGHT = 86.0F;
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;

      b() {
         super("Profile photo", null);
      }

      @Override
      float baseHeight() {
         return 86.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.w = var4;
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 12.0F + 31.0F;
         float var8 = 62.0F;
         float var9 = var7 - var8 / 2.0F;
         boolean var10 = var5 > 0.0F && var1.hover(this.key, var2, var9, var4, var8, dev.uwuclient.e7.e.s.a.HAND);
         float var11 = this.hover.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         if (var11 > 0.01F) {
            var6.glow(var2, var9, var4, var8, 16.0F, 18.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F * var11));
         }

         var6.roundRectGradient(
            var2,
            var9,
            var4,
            var8,
            16.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(B0.m32(707468114), B0.m32(976494698), var11),
            dev.uwuclient.er.v.lerp(B0.m32(437915696), B0.m32(639767880), var11)
         );
         var6.roundRectOutlineGradient(
            var2,
            var9,
            var4,
            var8,
            16.0F,
            1.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.4F), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.8F), var11
            ),
            352321535
         );
         float var12 = 42.0F;
         float var13 = var2 + 12.0F + var12 / 2.0F;
         var6.glowCircle(var13, var7, var12 / 2.0F, 14.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.25F + 0.15F * var11));
         B0.m128(var6, var13, var7, var12, dev.uwuclient.eb.y.PROFILE.displayName());
         var6.arc(
            var13,
            var7,
            var12 / 2.0F + 0.5F,
            1.3F,
            -90.0F,
            360.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.9F),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F),
            false
         );
         boolean var14 = B0.m129();
         float var15 = var2 + 12.0F + var12 + 14.0F;
         String var16 = var14 ? "Change photo" : "Add a photo";
         float var17 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var16, 11.5F) + 40.0F;
         float var18 = 30.0F;
         float var19 = var2 + var4 - 14.0F - var17;
         String var20 = var14 ? "Your profile and its planet show it" : "Your profile shows it instead of your skin";
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.label,
            var15,
            var7 - 9.0F,
            13.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, var20, 11.5F, var19 - var15 - 12.0F, 0.0F),
            var15,
            var7 + 10.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.glow(var19, var7 - var18 / 2.0F, var17, var18, var18 / 2.0F, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.2F + 0.25F * var11));
         var6.roundRectGradient(
            var19,
            var7 - var18 / 2.0F,
            var17,
            var18,
            var18 / 2.0F,
            0.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.8F + 0.2F * var11),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.8F + 0.2F * var11)
         );
         var6.roundRectOutline(var19, var7 - var18 / 2.0F, var17, var18, var18 / 2.0F, 1.0F, 872415231);
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var16, var19 + 14.0F, var7, 11.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var6.icon("chevron-right", var19 + var17 - 15.0F + 2.0F * var11, var7, 12.0F, dev.uwuclient.e7.w.TEXT);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var2 >= this.y + 12.0F && var2 <= this.y + 12.0F + 62.0F && var1 >= this.x && var1 <= this.x + this.w) {
            B0.m37(dev.uwuclient.or.h.EXPAND);
            class_310 var4 = class_310.method_1551();
            var4.method_1507(dev.uwuclient.qp.k.photo(var4.field_1755));
            return true;
         } else {
            return false;
         }
      }
   }

   private abstract static class c {
      final dev.uwuclient.ex.z presence = dev.uwuclient.ex.z.smooth(1.0F);
      final String label;
      final String description;
      float y;

      c(String var1, String var2) {
         this.label = var1;
         this.description = var2;
      }

      float baseHeight() {
         return 58.0F;
      }

      final float height() {
         return this.baseHeight() * Math.max(0.0F, Math.min(1.0F, this.presence.value()));
      }

      boolean visible() {
         return true;
      }

      float reserve(float var1) {
         return var1 * 0.5F - 16.0F;
      }

      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 29.0F;
         float var8 = Math.min(var4 * 0.5F, var4 - this.reserve(var4) - 16.0F);
         if (this.description != null && !this.description.isEmpty() && var8 >= 90.0F) {
            var6.text(
               dev.uwuclient.er.o.y.MEDIUM,
               this.label,
               var2,
               var7 - 9.0F,
               13.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var6.text(
               dev.uwuclient.er.o.y.REGULAR,
               B0.m34(dev.uwuclient.er.o.y.REGULAR, this.description, 11.5F, var8, 0.0F),
               var2,
               var7 + 10.0F,
               11.5F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         } else {
            var6.text(
               dev.uwuclient.er.o.y.MEDIUM, this.label, var2, var7, 13.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
         }
      }

      boolean mouseDown(float var1, float var2, int var3) {
         return false;
      }

      void mouseDrag(float var1, float var2) {
      }

      void mouseUp() {
      }

      boolean keyPressed(int var1) {
         return false;
      }

      boolean charTyped(int var1) {
         return false;
      }

      boolean capturesKeys() {
         return false;
      }

      void clickedElsewhere() {
      }
   }

   private static final class d extends n.c {
      private static final float HEIGHT = 86.0F;
      private final dev.uwuclient.eb.v module;
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final dev.uwuclient.ex.z placed = dev.uwuclient.ex.z.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;

      d(dev.uwuclient.eb.v var1) {
         super("Training dummy", null);
         this.module = var1;
         this.placed.snap(B0.m123() ? 1.0F : 0.0F);
      }

      @Override
      float baseHeight() {
         return 86.0F;
      }

      @Override
      boolean visible() {
         return B0.m119(this.module);
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.w = var4;
         dev.uwuclient.er.w var6 = var1.canvas;
         boolean var7 = B0.m123();
         float var8 = var3 + 12.0F + 31.0F;
         float var9 = 62.0F;
         float var10 = var8 - var9 / 2.0F;
         boolean var11 = var5 > 0.0F && var1.hover(this.key, var2, var10, var4, var9, dev.uwuclient.e7.e.s.a.HAND);
         float var12 = this.hover.target(var11 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         float var13 = this.placed.target(var7 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.MENU.dt(var1.dt));
         if (var12 > 0.01F) {
            var6.glow(var2, var10, var4, var9, 16.0F, 18.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F * var12));
         }

         var6.roundRectGradient(
            var2,
            var10,
            var4,
            var9,
            16.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(B0.m32(707468114), B0.m32(976494698), var12),
            dev.uwuclient.er.v.lerp(B0.m32(437915696), B0.m32(639767880), var12)
         );
         var6.roundRectOutlineGradient(
            var2,
            var10,
            var4,
            var9,
            16.0F,
            1.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.4F), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.8F), var12
            ),
            352321535
         );
         B0.m112(var6, var2 + 12.0F, var8 - 19.0F, 38.0F, 12.0F, "dumbbell", var13, var12);
         float var14 = var2 + 12.0F + 38.0F + 14.0F;
         String var15 = var7 ? "Remove" : "Place";
         float var16 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var15, 11.5F) + 40.0F;
         float var17 = 30.0F;
         float var18 = var2 + var4 - 14.0F - var16;
         if (var13 < 0.99F) {
            var6.pushAlpha(1.0F - var13);
            var6.glow(
               var18, var8 - var17 / 2.0F, var16, var17, var17 / 2.0F, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.2F + 0.25F * var12)
            );
            var6.roundRectGradient(
               var18,
               var8 - var17 / 2.0F,
               var16,
               var17,
               var17 / 2.0F,
               0.0F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.8F + 0.2F * var12),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.8F + 0.2F * var12)
            );
            var6.roundRectOutline(var18, var8 - var17 / 2.0F, var16, var17, var17 / 2.0F, 1.0F, 872415231);
            var6.popAlpha();
         }

         if (var13 > 0.01F) {
            var6.pushAlpha(var13);
            var6.roundRect(var18, var8 - var17 / 2.0F, var16, var17, var17 / 2.0F, dev.uwuclient.er.v.lerp(285212671, 486539263, var12));
            var6.roundRectOutline(var18, var8 - var17 / 2.0F, var16, var17, var17 / 2.0F, 1.0F, dev.uwuclient.er.v.lerp(536870911, 872415231, var12));
            var6.popAlpha();
         }

         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var15, var18 + 14.0F, var8, 11.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var6.icon(var7 ? "x" : "plus", var18 + var16 - 15.0F, var8, 11.0F, dev.uwuclient.e7.w.TEXT);
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.label,
            var14,
            var8 - 9.0F,
            13.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         String var19 = var7
            ? "It stands in front of you: hit it"
            : (this.module.enabled() ? "Hit a dummy to see this, only you see it" : "Turn " + this.module.name() + " on, then hit a dummy to see it");
         var6.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, var19, 11.5F, var18 - var14 - 12.0F, 0.0F),
            var14,
            var8 + 10.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (this.visible() && !(var2 < this.y + 12.0F) && !(var2 > this.y + 12.0F + 62.0F) && !(var1 < this.x) && !(var1 > this.x + this.w)) {
            if (B0.m123()) {
               B0.m124();
               B0.m37(dev.uwuclient.or.h.COLLAPSE);
            } else {
               B0.m125();
               dev.uwuclient.e7.i.h.closeOpen();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private static final class e extends n.c {
      private final dev.uwuclient.en.g wardrobe;

      e(dev.uwuclient.en.a var1) {
         super("Wardrobe", null);
         this.wardrobe = new dev.uwuclient.en.g(var1);
      }

      @Override
      float baseHeight() {
         return 446.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.wardrobe.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.wardrobe.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.wardrobe.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.wardrobe.mouseUp();
      }
   }

   private static final class f extends n.c {
      private static final float TRACK = 200.0F;
      private static final float VALUE_W = 72.0F;
      private static final float VALUE_GAP = 14.0F;
      private static final float VALUE_SIZE = 12.5F;
      private final dev.uwuclient.eb.k.t setting;
      private final dev.uwuclient.e7.m.z slider;
      private float valueW = 72.0F;

      f(dev.uwuclient.eb.k.t var1) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.slider = new dev.uwuclient.e7.m.z(var1);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      private static float track(float var0) {
         return Math.min(200.0F, Math.max(120.0F, var0 * 0.36F));
      }

      @Override
      float reserve(float var1) {
         return track(var1) + 14.0F + this.valueW + 8.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.valueW = this.valueWidth(var1.canvas);
         super.render(var1, var2, var3, var4, var5);
         float var6 = var3 + 29.0F;
         float var7 = var2 + var4;
         float var8 = track(var4);
         this.slider.render(var1, var7 - this.valueW - 14.0F - var8, var6, var8);
         var1.canvas
            .text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               this.setting.display(),
               var7 - this.valueW / 2.0F,
               var6,
               12.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
      }

      private float valueWidth(dev.uwuclient.er.w var1) {
         dev.uwuclient.eb.k.t var2 = this.setting;
         float var3 = 0.0F;

         for (double var7 : new double[]{var2.min(), var2.max(), var2.defaultValue()}) {
            var3 = Math.max(var3, var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, B0.m130(var2.display(var7)), 12.5F));
         }

         return Math.max(72.0F, var3 + 4.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return this.slider.mouseDown(var1, var2);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.slider.mouseDrag(var1);
      }

      @Override
      void mouseUp() {
         this.slider.mouseUp();
      }
   }

   private static final class g extends n.c {
      private final dev.uwuclient.ox.c module;
      private final dev.uwuclient.e7.m.v preview;

      g(dev.uwuclient.ox.c var1) {
         super("Sky style", null);
         this.module = var1;
         this.preview = new dev.uwuclient.e7.m.v(var1);
      }

      @Override
      float baseHeight() {
         return dev.uwuclient.e7.m.v.HEIGHT;
      }

      @Override
      boolean visible() {
         return this.module.style.visible();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F && this.visible());
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return this.visible() && var2 >= this.y && var2 < this.y + this.height() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class h extends n.c {
      private final dev.uwuclient.e7.m.t picker;

      h(dev.uwuclient.ox.c var1) {
         super("Colours", "Its own colours, your accent, or one you pick");
         this.picker = new dev.uwuclient.e7.m.t(var1);
      }

      @Override
      float baseHeight() {
         return 132.0F + this.picker.extraHeight();
      }

      @Override
      float reserve(float var1) {
         return 130.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 29.0F;
         String var8 = this.picker.label();
         int var9 = this.picker.shown();
         float var10 = var2 + var4 - var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var8, 12.0F) - 13.0F;
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM, var8, var2 + var4, var7, 12.0F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE
         );
         var6.glowCircle(var10, var7, 4.0F, 9.0F, dev.uwuclient.er.v.withAlpha(var9, 0.55F));
         var6.circle(var10, var7, 4.0F, var9);
         this.picker.render(var1, var2, var3 + 58.0F - 4.0F, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 <= this.y + this.baseHeight() && this.picker.mouseDown(var1, var2);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.picker.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.picker.mouseUp();
      }
   }

   private static final class i extends n.c {
      private final dev.uwuclient.ei.o wardrobe;

      i(dev.uwuclient.ei.y var1) {
         super("Wardrobe", null);
         this.wardrobe = new dev.uwuclient.ei.o(var1);
      }

      @Override
      float baseHeight() {
         return 493.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.wardrobe.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.wardrobe.mouseDown(var1, var2, var3);
      }
   }

   private static final class j extends n.c {
      private final dev.uwuclient.e7.m.j preview;

      j(dev.uwuclient.o1.l var1) {
         super("Preview", null);
         this.preview = new dev.uwuclient.e7.m.j(var1);
      }

      @Override
      float baseHeight() {
         return 214.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class k extends n.c {
      private final dev.uwuclient.e7.m.x preview;

      k(dev.uwuclient.t.q var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.e7.m.x(var1);
      }

      @Override
      float baseHeight() {
         return 222.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class l extends n.c {
      private final dev.uwuclient.ez.e preview;

      l(dev.uwuclient.ez.x var1) {
         super("Colour", null);
         this.preview = new dev.uwuclient.ez.e(var1);
      }

      @Override
      float baseHeight() {
         return 216.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class l0 extends n.c {
      private final dd finder;
      private float left;
      private float right;

      l0(dd var1) {
         super("Choose file", "");
         this.finder = var1;
      }

      @Override
      boolean visible() {
         return this.finder.media.visible();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.left = var2;
         this.right = var2 + Math.min(var4 * 0.42F, 126.0F);
         float var6 = var3 + 29.0F;
         boolean var7 = var5 > 0.0F && var1.hover(this, var2, var6 - 16.0F, this.right - var2, 32.0F, dev.uwuclient.e7.e.s.a.HAND);
         dev.uwuclient.er.w var8 = var1.canvas;
         var8.roundRect(var2, var6 - 16.0F, this.right - var2, 32.0F, 10.0F, var7 ? dev.uwuclient.e7.w.PURPLE : dev.uwuclient.e7.w.INDIGO);
         var8.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.label,
            (var2 + this.right) / 2.0F,
            var6,
            12.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         String var9 = B0.m34(dev.uwuclient.er.o.y.REGULAR, this.finder.audioStatus(), 12.0F, var2 + var4 - this.right - 12.0F, 0.0F);
         var8.text(
            dev.uwuclient.er.o.y.REGULAR,
            var9,
            this.right + 12.0F,
            var6,
            12.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var3 == 0 && !(var1 < this.left) && !(var1 > this.right) && !(Math.abs(var2 - this.y - 29.0F) > 16.0F)) {
            this.finder.chooseAudio();
            return true;
         } else {
            return false;
         }
      }
   }

   private final class l1 extends n.c {
      private final dev.uwuclient.e7.i.u list = new dev.uwuclient.e7.i.u();

      l1() {
         super("Keybinds", null);
      }

      @Override
      float baseHeight() {
         return this.list.height();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.list.render(var1, var2, var3, var4, var5 > 0.0F, n.this.rowsTop, n.this.rowsBottom);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return this.list.mouseDown(var1, var2);
      }

      @Override
      boolean keyPressed(int var1) {
         return this.list.keyPressed(var1);
      }

      @Override
      boolean capturesKeys() {
         return this.list.listening();
      }

      @Override
      void clickedElsewhere() {
         this.list.stopListening();
      }
   }

   private static final class l2 extends n.c {
      private final dev.uwuclient.oo.q preview;

      l2(dev.uwuclient.oo.y var1) {
         super("Colour", null);
         this.preview = new dev.uwuclient.oo.q(var1);
      }

      @Override
      float baseHeight() {
         return 258.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class l4 extends n.c {
      private final dev.uwuclient.oz.x shelf;

      l4(dev.uwuclient.oz.r var1) {
         super("Library", null);
         this.shelf = new dev.uwuclient.oz.x(var1);
      }

      @Override
      float baseHeight() {
         return 412.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.shelf.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.shelf.mouseDown(var1, var2, var3);
      }
   }

   private static final class l6 extends n.c {
      private final dev.uwuclient.oc.r preview;

      l6(dev.uwuclient.oc.v var1) {
         super("Bokeh", null);
         this.preview = new dev.uwuclient.oc.r(var1);
      }

      @Override
      float baseHeight() {
         return 216.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class l7 extends n.c {
      private final dev.uwuclient.eb.k.d<?> setting;
      private final Runnable open;
      private final Supplier<String> label;
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;

      l7(dev.uwuclient.eb.k.d<?> var1, Runnable var2, Supplier<String> var3) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.open = var2;
         this.label = var3;
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.w = var4;
         super.render(var1, var2, var3, var4, var5);
         dev.uwuclient.er.w var6 = var1.canvas;
         boolean var7 = var5 > 0.0F && var1.hover(this.key, var2, var3, var4, 58.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var8 = this.hover.target(var7 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         String var9 = this.label.get();
         boolean var10 = var9.startsWith("Add ");
         float var11 = var3 + 29.0F;
         float var12 = 30.0F;
         float var13 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var9, 12.0F) + 44.0F;
         float var14 = var2 + var4 - var13;
         float var15 = var11 - var12 / 2.0F;
         var6.roundRect(var14, var15, var13, var12, 10.0F, dev.uwuclient.er.v.lerp(318767103, 486539263, var8));
         var6.roundRectOutline(
            var14, var15, var13, var12, 10.0F, 1.0F, dev.uwuclient.er.v.lerp(486539263, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.65F), var8)
         );
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var9,
            var14 + 14.0F,
            var11,
            12.0F,
            var10 ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.icon("chevron-right", var14 + var13 - 16.0F, var11, 13.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, var8));
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var2 >= this.y && var2 <= this.y + 58.0F && var1 >= this.x && var1 <= this.x + this.w) {
            this.open.run();
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class l8 extends n.c {
      private final dev.uwuclient.eb.k.l setting;
      final dev.uwuclient.e7.m.h field;

      l8(dev.uwuclient.eb.k.l var1) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.field = new dev.uwuclient.e7.m.h(var1);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         float var6 = Math.min(250.0F, var4 * 0.46F);
         this.field.render(var1, var2 + var4 - var6, var3 + 29.0F, var6, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 <= this.y + 58.0F && this.field.mouseDown(var1, var2);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.field.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.field.mouseUp();
      }

      @Override
      boolean keyPressed(int var1) {
         return this.editing() && this.field.keyPressed(var1);
      }

      @Override
      boolean charTyped(int var1) {
         return this.editing() && this.field.charTyped(var1);
      }

      @Override
      boolean capturesKeys() {
         return this.editing();
      }

      @Override
      void clickedElsewhere() {
         this.field.blur();
      }

      private boolean editing() {
         if (this.field.focused() && !this.visible()) {
            this.field.blur();
         }

         return this.field.focused();
      }
   }

   private static final class l9 extends n.c {
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final Object key = new Object();
      private float bx;
      private float by;
      private float bw;
      private float bh;

      l9() {
         super("Welcome", "Go through the first start again: language, name, photo and more");
      }

      @Override
      float reserve(float var1) {
         return 110.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 29.0F;
         String var8 = "Start";
         this.bw = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var8, 12.0F) + 46.0F;
         this.bh = 30.0F;
         this.bx = var2 + var4 - this.bw;
         this.by = var7 - this.bh / 2.0F;
         boolean var9 = var5 > 0.0F && var1.hover(this.key, this.bx, this.by, this.bw, this.bh, dev.uwuclient.e7.e.s.a.HAND);
         float var10 = this.hover.target(var9 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var6.roundRect(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, dev.uwuclient.er.v.lerp(318767103, 520093695, var10));
         var6.roundRectOutline(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 1.0F, dev.uwuclient.er.v.lerp(486539263, 872415231, var10));
         var6.icon("sparkles", this.bx + 17.0F, var7, 13.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var10));
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var8,
            this.bx + 31.0F,
            var7,
            12.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var10),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var1 >= this.bx && var1 <= this.bx + this.bw && var2 >= this.by && var2 <= this.by + this.bh) {
            B0.m37(dev.uwuclient.or.h.EXPAND);
            dev.uwuclient.qp.j.replay();
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class lb extends n.c {
      private final dev.uwuclient.ql.h preview;

      lb(dev.uwuclient.ql.m var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.ql.h(var1);
      }

      @Override
      float baseHeight() {
         return 307.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class lc extends n.c {
      private final dev.uwuclient.e7.m.y preview;

      lc(dev.uwuclient.ou.v var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.e7.m.y(var1);
      }

      @Override
      float baseHeight() {
         return 394.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class ld extends n.c {
      private static final float STACK = 20.0F;
      private final dev.uwuclient.eb.k.m setting;
      private final BiConsumer<dev.uwuclient.eb.k.m, float[]> open;
      private final Supplier<dev.uwuclient.e7.i.b> picker;
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;
      private float bx;
      private float by;
      private float bw;
      private float bh;

      ld(dev.uwuclient.eb.k.m var1, BiConsumer<dev.uwuclient.eb.k.m, float[]> var2, Supplier<dev.uwuclient.e7.i.b> var3) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.open = var2;
         this.picker = var3;
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      float reserve(float var1) {
         return this.bw > 0.0F ? this.bw : 150.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.w = var4;
         super.render(var1, var2, var3, var4, var5);
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 29.0F;
         int var8 = this.setting.count();
         String var9 = var8 == 0 ? B0.m50("Choose") : var8 + " " + B0.m50("chosen");
         float var10 = dev.uwuclient.e7.i.b.stackWidth(this.setting, 20.0F, 3);
         B0.m35();
         float var11 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var9, 12.0F);
         B0.m36();
         this.bh = 32.0F;
         this.bw = 12.0F + var10 + 8.0F + var11 + 10.0F + 14.0F + 10.0F;
         this.bx = var2 + var4 - this.bw;
         this.by = var7 - this.bh / 2.0F;
         dev.uwuclient.e7.i.b var12 = this.picker.get();
         boolean var13 = var12 != null && var12.setting == this.setting;
         if (var13) {
            var12.origin(this.bx, this.by, this.bw, this.bh);
         } else {
            boolean var14 = var5 > 0.0F && var1.hover(this.key, var2, var3, var4, 58.0F, dev.uwuclient.e7.e.s.a.HAND);
            float var15 = this.hover.target(var14 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
            if (var15 > 0.01F) {
               var6.glow(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 14.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.18F * var15));
            }

            var6.roundRect(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, dev.uwuclient.er.v.lerp(318767103, 486539263, var15));
            var6.roundRectOutline(
               this.bx,
               this.by,
               this.bw,
               this.bh,
               this.bh / 2.0F,
               1.0F,
               dev.uwuclient.er.v.lerp(486539263, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.65F), var15)
            );
            dev.uwuclient.e7.i.b.stack(var6, null, this.setting, this.bx + 12.0F, var7, 20.0F, 3);
            B0.m35();
            var6.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var9,
               this.bx + 12.0F + var10 + 8.0F,
               var7,
               12.0F,
               var8 == 0 ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
            var6.icon(
               "chevron-right",
               this.bx + this.bw - 16.0F + 2.0F * var15,
               var7,
               13.0F,
               dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, var15)
            );
         }
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (this.visible() && var2 >= this.y && var2 <= this.y + 58.0F && var1 >= this.x && var1 <= this.x + this.w) {
            this.open.accept(this.setting, new float[]{this.bx, this.by, this.bw, this.bh});
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class le extends n.c {
      private final dev.uwuclient.b.k grim;
      private float measuredHeight = 190.0F;

      le(dev.uwuclient.b.k var1) {
         super("Grim status", "");
         this.grim = var1;
      }

      @Override
      float baseHeight() {
         return this.measuredHeight;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         ArrayList<String> var6 = new ArrayList<>();
         var6.add("Grim Bypasses " + B0.m126());
         var6.add(B0.m50(this.grim.enabled() ? "Enabled" : "Disabled"));
         var6.add(this.grim.selectedControls());
         if (!this.grim.elytraHop.enabled()) {
            var6.add(B0.m50("Elytra hop is switched off"));
         }

         if (this.grim.fastMine.enabled() && this.grim.finishProgress.get() >= 1.0) {
            var6.add(B0.m50("Fast mine at 100% does not finish blocks earlier"));
         }

         var6.add(B0.m50("Last in-game status"));

         for (String var10 : B0.m127().split(" · ")) {
            var6.add(B0.m50(var10));
         }

         float var11 = var3 + 12.0F;

         for (int var12 = 0; var12 < var6.size(); var12++) {
            for (String var14 : (List<String>)B0.m31(dev.uwuclient.er.o.y.REGULAR, (String)var6.get(var12), 11.5F, var4, 0.0F)) {
               var1.canvas
                  .text(
                     dev.uwuclient.er.o.y.REGULAR,
                     var14,
                     var2,
                     var11,
                     11.5F,
                     var12 == 0 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3,
                     dev.uwuclient.er.o.b.LEFT,
                     dev.uwuclient.er.o.z.TOP
                  );
               var11 += 17.0F;
            }

            var11 += 3.0F;
         }

         this.measuredHeight = var11 - var3 + 12.0F;
      }
   }

   private static final class lf extends n.c {
      private final dev.uwuclient.e7.m.u preview;

      lf(dev.uwuclient.o.i.m var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.e7.m.u(var1);
      }

      @Override
      float baseHeight() {
         return 222.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class lh extends n.c {
      private final dev.uwuclient.of.s preview;

      lh(dev.uwuclient.of.b var1) {
         super("Preview", null);
         this.preview = new dev.uwuclient.of.s(var1);
      }

      @Override
      float baseHeight() {
         return 196.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class li extends n.c {
      private static final float TILE = 40.0F;
      private static dev.uwuclient.er.m.t mark;
      private final dev.uwuclient.e7.m.a control;

      li(dev.uwuclient.eb.k.y var1) {
         super(var1.name(), var1.description());
         this.control = new dev.uwuclient.e7.m.a(var1);
      }

      @Override
      float reserve(float var1) {
         return this.control.width();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         if (mark == null) {
            mark = dev.uwuclient.er.m.t.load("textures/brand/mark.png");
         }

         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 29.0F;
         var6.roundRect(var2, var7 - 20.0F, 40.0F, 40.0F, 11.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.55F));
         var6.roundRectOutline(var2, var7 - 20.0F, 40.0F, 40.0F, 11.0F, 1.0F, 452984831);
         var6.glowCircle(var2 + 20.0F, var7, 8.0F, 22.0F, dev.uwuclient.er.v.withAlpha(B0.m114(-3069451), 0.3F));
         float var8 = 29.6F;
         float var9 = var8 * mark.aspect();
         var6.logo(mark, var2 + 20.0F - var9 / 2.0F, var7 - var8 / 2.0F, var9, var8, -1);
         super.render(var1, var2 + 40.0F + 14.0F, var3, var4 - 40.0F - 14.0F, var5);
         this.control.render(var1, var2 + var4, var7);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 <= this.y + 58.0F && this.control.mouseDown(var1, var2);
      }
   }

   private static final class lj extends n.c {
      private final BooleanSupplier value;
      private final Consumer<Boolean> setter;
      private final BooleanSupplier visible;
      private final dev.uwuclient.e7.m.p toggle;
      private final Object key = new Object();
      private float x;
      private float w;

      lj(String var1, String var2, BooleanSupplier var3, Consumer<Boolean> var4, BooleanSupplier var5) {
         super(var1, var2);
         this.value = var3;
         this.setter = var4;
         this.visible = var5;
         this.toggle = new dev.uwuclient.e7.m.p(var3.getAsBoolean());
      }

      @Override
      float reserve(float var1) {
         return 46.0F;
      }

      @Override
      boolean visible() {
         return this.visible.getAsBoolean();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.w = var4;
         super.render(var1, var2, var3, var4, var5);
         boolean var6 = var5 > 0.0F && var1.hover(this.key, var2, var3, var4, 58.0F, dev.uwuclient.e7.e.s.a.HAND);
         this.toggle.render(var1, var2 + var4 - 46.0F, var3 + 29.0F - 13.0F, 46.0F, 26.0F, this.value.getAsBoolean(), var6, false);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var2 >= this.y && var2 <= this.y + 58.0F && var1 >= this.x && var1 <= this.x + this.w) {
            boolean var4 = !this.value.getAsBoolean();
            this.setter.accept(var4);
            B0.m37(var4 ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class ll extends n.c {
      private static final float GAP = 10.0F;
      private static final float TOP = 10.0F;
      private static final float HEIGHT = 32.0F;
      private final dd finder;
      private final dev.uwuclient.qe.m recorder;
      private final String microphone = dev.uwuclient.qe.m.microphoneLabel();
      private final Object recordKey = new Object();
      private final Object listenKey = new Object();
      private float x;
      private float width;

      ll(dd var1) {
         super("Hold to record", "");
         this.finder = var1;
         this.recorder = var1.recorder;
      }

      @Override
      float baseHeight() {
         return 96.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.width = (var4 - 10.0F) / 2.0F;
         boolean var6 = this.recorder.holding();
         boolean var7 = var5 > 0.0F && !this.finder.switchedOn() && !this.recorder.busy();
         this.button(var1, var2, var3 + 10.0F, true, var7, var6);
         this.button(var1, var2 + this.width + 10.0F, var3 + 10.0F, false, var7, false);
         dev.uwuclient.er.w var8 = var1.canvas;
         float var9 = var3 + 58.0F;
         float var10 = var6 ? Math.min(140.0F, var4 * 0.35F) : 0.0F;
         String var11 = this.finder.switchedOn() ? "Turn off Auto Base Finder to record or listen" : this.recorder.status();
         var8.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, var11, 12.0F, var4 - var10 - 10.0F, 0.0F),
            var2,
            var9,
            12.0F,
            var6 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var8.icon("mic", var2 + 6.0F, var9 + 19.0F, 12.0F, dev.uwuclient.e7.w.TEXT_2);
         var8.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, this.microphone, 11.5F, var4 - 20.0F, 0.0F),
            var2 + 19.0F,
            var9 + 19.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var6) {
            float var12 = this.recorder.level() * var10;
            var8.roundRect(var2 + var4 - var10, var9 - 2.0F, var10, 4.0F, 2.0F, 587202559);
            if (var12 > 1.0F) {
               var8.roundRect(var2 + var4 - var10, var9 - 2.0F, var12, 4.0F, 2.0F, -9968718);
            }
         }
      }

      private void button(dev.uwuclient.e7.e.s var1, float var2, float var3, boolean var4, boolean var5, boolean var6) {
         dev.uwuclient.er.w var7 = var1.canvas;
         boolean var8 = var5 && var1.hover(var4 ? this.recordKey : this.listenKey, var2, var3, this.width, 32.0F, dev.uwuclient.e7.e.s.a.HAND);
         String var9 = var4 ? (var6 ? "Release to save" : this.label) : "Listen back";
         float var10 = var3 + 16.0F;
         var7.pushAlpha(!var5 && !var6 ? 0.5F : 1.0F);
         if (var4) {
            var7.roundRectGradient(
               var2, var3, this.width, 32.0F, 11.0F, 0.0F, var6 ? -3855021 : dev.uwuclient.e7.w.INDIGO, var6 ? -1816475 : dev.uwuclient.e7.w.PURPLE
            );
         } else {
            var7.roundRect(var2, var3, this.width, 32.0F, 11.0F, 352321535);
         }

         if (var8) {
            var7.roundRect(var2, var3, this.width, 32.0F, 11.0F, 419430399);
         }

         var7.roundRectOutline(var2, var3, this.width, 32.0F, 11.0F, 1.0F, var8 ? 872415231 : 520093695);
         var9 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var9, 12.0F, this.width - 34.0F, 0.0F);
         float var11 = var2 + (this.width - var7.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var9, 12.0F)) / 2.0F + 10.0F;
         var7.icon(var4 ? "mic" : "play", var11 - 14.0F, var10, 13.0F, dev.uwuclient.e7.w.TEXT);
         var7.text(dev.uwuclient.er.o.y.SEMIBOLD, var9, var11, var10, 12.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         var7.popAlpha();
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var3 == 0
            && !this.finder.switchedOn()
            && !this.recorder.busy()
            && !(var2 < this.y + 10.0F)
            && !(var2 > this.y + 10.0F + 32.0F)
            && !(this.width <= 0.0F)) {
            float var4 = var1 - this.x;
            if (var4 >= 0.0F && var4 <= this.width) {
               this.recorder.press();
            } else {
               if (!(var4 >= this.width + 10.0F) || !(var4 <= this.width * 2.0F + 10.0F)) {
                  return false;
               }

               this.recorder.preview();
            }

            return true;
         } else {
            return false;
         }
      }
   }

   private static final class lm extends n.c {
      private final dev.uwuclient.e7.m.e picker;
      private final dev.uwuclient.ex.z dropperHover = dev.uwuclient.ex.z.smooth(0.0F);
      private final float[] dropper = new float[4];

      lm(dev.uwuclient.eb.k.w var1) {
         super(var1.name(), var1.description());
         this.picker = new dev.uwuclient.e7.m.e(var1);
      }

      @Override
      float baseHeight() {
         return 132.0F + this.picker.extraHeight();
      }

      @Override
      float reserve(float var1) {
         return 130.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 29.0F;
         String var8 = B0.m120() ? "From the music" : this.picker.label();
         float var9 = var2 + var4 - var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var8, 12.0F) - 13.0F;
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM, var8, var2 + var4, var7, 12.0F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE
         );
         var6.glowCircle(var9, var7, 4.0F, 9.0F, dev.uwuclient.er.v.withAlpha(B0.m49(), 0.55F));
         var6.circle(var9, var7, 4.0F, B0.m49());
         this.dropper(var1, var6, var9 - 18.0F, var7, var2 + var4 * 0.5F + 16.0F, var5);
         this.picker.render(var1, var2, var3 + 58.0F - 4.0F, var4);
      }

      private void dropper(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, float var6) {
         if (!B0.m121()) {
            this.dropper[2] = 0.0F;
         } else {
            String var7 = "Eyedropper";
            float var8 = 28.0F;
            float var9 = 32.0F + var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var7, 11.5F) + 13.0F;
            boolean var10 = var3 - var9 >= var5;
            float var11 = var10 ? var9 : var8;
            float var12 = var3 - var11;
            float var13 = var4 - var8 / 2.0F;
            this.dropper[0] = var12;
            this.dropper[1] = var13;
            this.dropper[2] = var11;
            this.dropper[3] = var8;
            boolean var14 = var6 > 0.5F && var1.hover(this.dropper, var12, var13, var11, var8, dev.uwuclient.e7.e.s.a.HAND);
            float var15 = this.dropperHover.target(var14 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
            if (var15 > 0.01F) {
               var2.glow(var12, var13, var11, var8, var8 / 2.0F, 12.0F, dev.uwuclient.er.v.withAlpha(B0.m49(), 0.22F * var15));
            }

            var2.roundRect(var12, var13, var11, var8, var8 / 2.0F, dev.uwuclient.er.v.withAlpha(-1, 0.05F + 0.06F * var15));
            var2.roundRectOutline(var12, var13, var11, var8, var8 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(-1, 0.12F + 0.16F * var15));
            int var16 = dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var15);
            var2.icon("pipette", var10 ? var12 + 12.0F + 6.5F : var12 + var11 / 2.0F, var4, 13.0F, var16);
            if (var10) {
               var2.text(
                  dev.uwuclient.er.o.y.MEDIUM, var7, var12 + 12.0F + 13.0F + 7.0F, var4, 11.5F, var16, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
               );
            }
         }
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         float[] var4 = this.dropper;
         if (var4[2] > 0.0F && var1 >= var4[0] && var1 <= var4[0] + var4[2] && var2 >= var4[1] && var2 <= var4[1] + var4[3]) {
            B0.m37(dev.uwuclient.or.h.EXPAND);
            B0.m122(class_310.method_1551().field_1755);
            return true;
         } else {
            return var2 >= this.y && var2 <= this.y + this.baseHeight() && this.picker.mouseDown(var1, var2);
         }
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.picker.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.picker.mouseUp();
      }
   }

   private static final class ln extends n.c {
      private final dev.uwuclient.eb.k.t setting;
      private final dev.uwuclient.e7.m.c picker;
      private float cell = 22.0F;

      ln(dev.uwuclient.eb.k.t var1) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.picker = new dev.uwuclient.e7.m.c(var1);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      float baseHeight() {
         return Math.max(58.0F, this.picker.height(this.cell) + 24.0F);
      }

      @Override
      float reserve(float var1) {
         return this.picker.width(this.picker.fit(var1 * 0.6F)) + 8.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.cell = this.picker.fit(var4 * 0.6F);
         float var6 = this.baseHeight();
         super.render(var1, var2, var3 + (var6 - 58.0F) / 2.0F, var4, var5);
         this.picker.render(var1, var2 + var4, var3 + (var6 - this.picker.height(this.cell)) / 2.0F, this.cell, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.picker.mouseDown(var1, var2);
      }
   }

   private static final class lo extends n.c {
      private final dev.uwuclient.r.u preview;

      lo(dev.uwuclient.r.z var1) {
         super("Preview", null);
         this.preview = new dev.uwuclient.r.u(var1);
      }

      @Override
      float baseHeight() {
         return 242.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.preview.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.preview.mouseUp();
      }
   }

   private static final class lp extends n.c {
      private final dev.uwuclient.e0.b preview;

      lp(dev.uwuclient.e0.o var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.e0.b(var1);
      }

      @Override
      float baseHeight() {
         return 236.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class lq extends n.c {
      private final dev.uwuclient.e7.m.w preview;

      lq(dev.uwuclient.eb.t.k var1) {
         super("Sound style", null);
         this.preview = new dev.uwuclient.e7.m.w(var1);
      }

      @Override
      float baseHeight() {
         return 360.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class lr extends n.c {
      private final dev.uwuclient.eb.k.w setting;
      private final dev.uwuclient.e7.m.q picker;

      lr(dev.uwuclient.eb.k.w var1) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.picker = new dev.uwuclient.e7.m.q(var1);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      float baseHeight() {
         return 58.0F + this.picker.extraHeight();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         this.picker.renderSwatch(var1, var2 + var4, var3 + 29.0F);
         this.picker.renderPicker(var1, var2, var3 + 58.0F, var4);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return !(var2 < this.y) && !(var2 > this.y + this.baseHeight()) ? this.picker.mouseDown(var1, var2) : false;
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.picker.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.picker.mouseUp();
      }
   }

   private static final class ls extends n.c {
      private final dev.uwuclient.od.l preview;

      ls(dev.uwuclient.od.v var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.od.l(var1);
      }

      @Override
      float baseHeight() {
         return 262.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class lw extends n.c {
      private final dev.uwuclient.e7.m.l preview;

      lw(dev.uwuclient.on.z var1) {
         super("Style", null);
         this.preview = new dev.uwuclient.e7.m.l(var1);
      }

      @Override
      float baseHeight() {
         return 282.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class lx extends n.c {
      private static final float HEIGHT = 86.0F;
      private final dev.uwuclient.e7.i.y studio;
      private final Runnable open;
      private final BooleanSupplier visible;
      private final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      private final Object key = new Object();
      private float x;
      private float w;

      lx(dev.uwuclient.e7.i.y var1, Runnable var2, BooleanSupplier var3) {
         super(var1.title(), var1.subtitle());
         this.studio = var1;
         this.open = var2;
         this.visible = var3;
      }

      @Override
      float baseHeight() {
         return 86.0F;
      }

      @Override
      boolean visible() {
         return this.visible.getAsBoolean() && this.studio.available();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.w = var4;
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 12.0F + 31.0F;
         float var8 = 62.0F;
         float var9 = var7 - var8 / 2.0F;
         boolean var10 = var5 > 0.0F && var1.hover(this.key, var2, var9, var4, var8, dev.uwuclient.e7.e.s.a.HAND);
         float var11 = this.hover.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         if (var11 > 0.01F) {
            var6.glow(var2, var9, var4, var8, 16.0F, 18.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F * var11));
         }

         var6.roundRectGradient(
            var2,
            var9,
            var4,
            var8,
            16.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(B0.m32(707468114), B0.m32(976494698), var11),
            dev.uwuclient.er.v.lerp(B0.m32(437915696), B0.m32(639767880), var11)
         );
         var6.roundRectOutlineGradient(
            var2,
            var9,
            var4,
            var8,
            16.0F,
            1.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.4F), dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.8F), var11
            ),
            352321535
         );
         float var12 = dev.uwuclient.ex.t.reduced() ? 0.0F : (float)Math.sin(var1.time * 2.1F) * 1.6F;
         B0.m112(var6, var2 + 12.0F, var7 - 19.0F + var12, 38.0F, 12.0F, this.studio.icon(), 1.0F, var11);
         float var13 = var2 + 12.0F + 38.0F + 14.0F;
         String var14 = this.studio.action();
         float var15 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var14, 11.5F) + 40.0F;
         float var16 = 30.0F;
         float var17 = var2 + var4 - 14.0F - var15;
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.label,
            var13,
            var7 - 9.0F,
            13.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.text(
            dev.uwuclient.er.o.y.REGULAR,
            B0.m34(dev.uwuclient.er.o.y.REGULAR, this.description, 11.5F, var17 - var13 - 12.0F, 0.0F),
            var13,
            var7 + 10.0F,
            11.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.glow(var17, var7 - var16 / 2.0F, var15, var16, var16 / 2.0F, 12.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.2F + 0.25F * var11));
         var6.roundRectGradient(
            var17,
            var7 - var16 / 2.0F,
            var15,
            var16,
            var16 / 2.0F,
            0.0F,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.8F + 0.2F * var11),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.8F + 0.2F * var11)
         );
         var6.roundRectOutline(var17, var7 - var16 / 2.0F, var15, var16, var16 / 2.0F, 1.0F, 872415231);
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var14, var17 + 14.0F, var7, 11.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         var6.icon("chevron-right", var17 + var15 - 15.0F + 2.0F * var11, var7, 12.0F, dev.uwuclient.e7.w.TEXT);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (this.visible() && var2 >= this.y + 12.0F && var2 <= this.y + 12.0F + 62.0F && var1 >= this.x && var1 <= this.x + this.w) {
            this.open.run();
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class ly extends n.c {
      private final dev.uwuclient.e7.m.r preview;

      ly(dev.uwuclient.ek.h var1) {
         super("Preview", null);
         this.preview = new dev.uwuclient.e7.m.r(var1);
      }

      @Override
      float baseHeight() {
         return 196.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }
   }

   private static final class lz extends n.c {
      private final dev.uwuclient.e7.m.f preview;

      lz(dev.uwuclient.e9.z var1) {
         super("Preview", null);
         this.preview = new dev.uwuclient.e7.m.f(var1);
      }

      @Override
      float baseHeight() {
         return 214.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class m extends n.c {
      private static final float HEIGHT = 40.0F;
      final List<n.c> members = new ArrayList<>();

      m(String var1) {
         super(var1, null);
      }

      @Override
      float baseHeight() {
         return 40.0F;
      }

      @Override
      boolean visible() {
         for (n.c var2 : this.members) {
            if (var2.visible()) {
               return true;
            }
         }

         return false;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         dev.uwuclient.er.w var6 = var1.canvas;
         float var7 = var3 + 40.0F - 13.0F;
         var6.circle(var2 + 2.5F, var7, 2.5F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.9F));
         var6.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.label.toUpperCase(Locale.ROOT),
            var2 + 12.0F,
            var7,
            10.5F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE,
            0.14F
         );
      }
   }

   private static final class o extends n.c {
      private final dev.uwuclient.e7.m.n preview;

      o(dev.uwuclient.o.i.u var1) {
         super("Placement", null);
         this.preview = new dev.uwuclient.e7.m.n(var1);
      }

      @Override
      float baseHeight() {
         return 242.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }
   }

   private static final class p extends n.c {
      private final dev.uwuclient.e7.m.d preview;

      p(dev.uwuclient.qs.q var1) {
         super("Collection", null);
         this.preview = new dev.uwuclient.e7.m.d(var1);
      }

      @Override
      float baseHeight() {
         return 616.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.preview.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.preview.mouseUp();
      }
   }

   private static final class q extends n.c {
      private final dev.uwuclient.o4.a panel;

      q(dev.uwuclient.o4.h var1) {
         super("Regions", null);
         this.panel = new dev.uwuclient.o4.a(var1);
      }

      @Override
      float baseHeight() {
         return 198.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.panel.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.panel.mouseDown(var1, var2, var3);
      }
   }

   private static final class r extends n.c {
      private float x;
      private float width;

      r() {
         super("Display name", "@" + dev.uwuclient.eb.y.PROFILE.displayName() + " · Edit on uwuclient.com");
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.x = var2;
         this.width = var4;
         super.render(var1, var2, var3, var4, var5);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         if (var3 == 0 && !(var1 < this.x) && !(var1 > this.x + this.width) && !(var2 < this.y) && !(var2 > this.y + 58.0F)) {
            dev.uwuclient.ov.v.openSite("/dashboard/account");
            return true;
         } else {
            return false;
         }
      }
   }

   private static final class s extends n.c {
      private final dev.uwuclient.u.t preview;

      s(dev.uwuclient.u.e var1) {
         super("Collection", null);
         this.preview = new dev.uwuclient.u.t(var1);
      }

      @Override
      float baseHeight() {
         return this.preview.height();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.preview.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.preview.mouseUp();
      }
   }

   private static final class t extends n.c {
      private final dev.uwuclient.e8.t wardrobe;

      t(dev.uwuclient.e8.v var1) {
         super("Wardrobe", null);
         this.wardrobe = new dev.uwuclient.e8.t(var1);
      }

      @Override
      float baseHeight() {
         return 474.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.wardrobe.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.wardrobe.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.wardrobe.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.wardrobe.mouseUp();
      }
   }

   private static final class u extends n.c {
      private final dev.uwuclient.e7.m.b button;
      private BooleanSupplier visible = () -> true;

      u(dev.uwuclient.eb.v var1) {
         super(
            var1 instanceof dev.uwuclient.qs.q
               ? "Place / recall key"
               : (var1.keybindToggles() ? "Keybind" : (var1 instanceof dev.uwuclient.ea.e ? "Freelook key" : "Zoom key")),
            var1 instanceof dev.uwuclient.qs.q
               ? "Place your selected ride on open ground nearby"
               : (
                  var1.keybindToggles()
                     ? "Toggle " + var1.name() + " from anywhere in game"
                     : (var1 instanceof dev.uwuclient.ea.e ? "Choose the key you hold or click to look around" : "Choose the key you hold or click to zoom")
               )
         );
         this.button = new dev.uwuclient.e7.m.b(var1);
      }

      u(dev.uwuclient.eb.k.k var1) {
         super(var1.name(), var1.description());
         this.button = new dev.uwuclient.e7.m.b(var1::key, var1::set);
         this.visible = var1::visible;
      }

      @Override
      boolean visible() {
         return this.visible.getAsBoolean();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         this.button.render(var1, var2 + var4, var3 + 29.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 <= this.y + 58.0F && this.button.mouseDown(var1, var2);
      }

      @Override
      boolean keyPressed(int var1) {
         return this.button.keyPressed(var1);
      }

      @Override
      boolean capturesKeys() {
         return this.button.listening();
      }

      @Override
      void clickedElsewhere() {
         if (this.button.listening()) {
            this.button.mouseDown(Float.NaN, Float.NaN);
         }
      }
   }

   private static final class v extends n.c {
      private final dev.uwuclient.f.q module;
      private final dev.uwuclient.e7.m.s picker;

      v(dev.uwuclient.f.q var1) {
         super("Placement", null);
         this.module = var1;
         this.picker = new dev.uwuclient.e7.m.s(var1);
      }

      @Override
      float baseHeight() {
         return 100.0F;
      }

      @Override
      boolean visible() {
         return this.module.preset.visible();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.picker.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.picker.mouseDown(var1, var2);
      }
   }

   private static final class w extends n.c {
      private final dev.uwuclient.oi.w wardrobe;

      w(dev.uwuclient.oi.j var1) {
         super("Wardrobe", null);
         this.wardrobe = new dev.uwuclient.oi.w(var1);
      }

      @Override
      float baseHeight() {
         return 410.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.wardrobe.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.wardrobe.mouseDown(var1, var2, var3);
      }
   }

   private static final class x extends n.c {
      private final dev.uwuclient.s.f wardrobe;

      x(dev.uwuclient.s.m var1) {
         super("Wardrobe", null);
         this.wardrobe = new dev.uwuclient.s.f(var1);
      }

      @Override
      float baseHeight() {
         return dev.uwuclient.s.f.HEIGHT;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.wardrobe.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.wardrobe.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.wardrobe.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.wardrobe.mouseUp();
      }
   }

   private static final class y extends n.c {
      private final dev.uwuclient.eb.k.y setting;
      private final dev.uwuclient.e7.m.a control;
      private final dev.uwuclient.e7.m.m stepper;
      private boolean compact;
      private float right;

      y(dev.uwuclient.eb.k.y var1) {
         super(var1.name(), var1.description());
         this.setting = var1;
         this.control = new dev.uwuclient.e7.m.a(var1);
         this.stepper = new dev.uwuclient.e7.m.m(var1);
      }

      @Override
      boolean visible() {
         return this.setting.visible();
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         super.render(var1, var2, var3, var4, var5);
         this.right = var2 + var4;
         this.compact = this.control.width() > var4 * 0.52F;
         if (this.compact) {
            this.stepper.render(var1, this.right, var3 + 29.0F);
         } else {
            this.control.render(var1, this.right, var3 + 29.0F);
         }
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 <= this.y + 58.0F && (this.compact ? this.stepper.mouseDown(var1, var2) : this.control.mouseDown(var1, var2));
      }
   }

   private static final class z extends n.c {
      private final dev.uwuclient.e.f preview;

      z(dev.uwuclient.e.a var1) {
         super("Layout", null);
         this.preview = new dev.uwuclient.e.f(var1);
      }

      @Override
      float baseHeight() {
         return 348.0F;
      }

      @Override
      void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
         this.preview.render(var1, var2, var3, var4, var5 > 0.0F);
      }

      @Override
      boolean mouseDown(float var1, float var2, int var3) {
         return var2 >= this.y && var2 < this.y + this.baseHeight() && this.preview.mouseDown(var1, var2, var3);
      }

      @Override
      void mouseDrag(float var1, float var2) {
         this.preview.mouseDrag(var1, var2);
      }

      @Override
      void mouseUp() {
         this.preview.mouseUp();
      }
   }
}
