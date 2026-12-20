package dev.uwuclient.o4;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.s;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.minecraft.class_11876;
import net.minecraft.class_11905;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class e extends class_437 {
   private static final int GRID = 36;
   private static final float M = 24.0F;
   private static final float HEAD = 40.0F;
   private static final float GAP = 16.0F;
   private static final float PANEL = 332.0F;
   private static final float HINT = 26.0F;
   private static final float PAD_L = 36.0F;
   private static final float PAD_T = 22.0F;
   private static final float PAD_R = 16.0F;
   private static final float PAD_B = 14.0F;
   private static final float CHIPS = 28.0F;
   private static final float CARD_R = 18.0F;
   private static final int INK = -15396566;
   private static final int MINT = -8523576;
   private static final int ROSE = -34122;
   private static final int AMBER = -15253;
   private static final int LILAC = -3954945;
   private static final String STAR = "★";
   private static final int[] ODDS = new int[]{5, 10, 25, 50};
   private static final float ODDS_H = 92.0F;
   private static final s POP = s.bezier(0.34F, 1.45F, 0.64F, 1.0F);
   private static e current;
   private static o.p devHover;
   private static o.l devFocus;
   private static e.x lastMode = e.x.GOLIATHS;
   private static final Pattern NAME = Pattern.compile("\\.?[A-Za-z0-9_]{3,16}");
   private static final int MAX_NAMES = 20;
   private static final float SWITCH_H = 30.0F;
   private final class_437 parent;
   private e.v tab;
   private e.v shownTab;
   private final boolean forRtp;
   private final dev.uwuclient.e7.e.s f = new dev.uwuclient.e7.e.s();
   private final dev.uwuclient.ex.z open = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z tabAt = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z swap = dev.uwuclient.ex.z.smooth(1.0F);
   private final dev.uwuclient.ex.z focus = dev.uwuclient.ex.z.smooth(0.0F);
   private o.l focusRegion;
   private final Map<o.p, e.m> tiles = new LinkedHashMap<>();
   private final Map<String, dev.uwuclient.ex.z> hovers = new HashMap<>();
   private final Map<String, float[]> hits = new LinkedHashMap<>();
   private o.p hovered;
   private o.p selected;
   private o.l hoveredRegion;
   private final Set<o.p> picks = new LinkedHashSet<>();
   private e.x mode;
   private final dev.uwuclient.ex.z modeAt = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z modeIn = dev.uwuclient.ex.z.smooth(1.0F);
   private String typed = "";
   private final dev.uwuclient.e7.m.h nameField;
   private Set<o.l> searched = Set.of();
   private p seeking;
   private p strikes;
   private long nowMs;
   private boolean painting;
   private boolean paintTo;
   private boolean pointerDown;
   private boolean closing;
   private boolean toGame;
   private float closingFor;
   private float clock;
   private String toast;
   private boolean toastGood;
   private float toastAt = -10.0F;
   private final dev.uwuclient.ex.z toastShown = dev.uwuclient.ex.z.smooth(0.0F);
   private float gx;
   private float gy;
   private float gs;
   private float sq;
   private float cardX;
   private float cardY;
   private float cardW;
   private float cardH;
   private float panelX;
   private float mouseX;
   private float mouseY;

   private e(class_437 var1, e.v var2, boolean var3) {
      super(class_2561.method_43470("Goliath Atlas"));
      this.parent = var1;
      this.tab = var2;
      this.shownTab = var2;
      this.forRtp = var3;
      this.tabAt.snap(var2.ordinal());

      for (o.p var5 : o.all()) {
         this.tiles.put(var5, new e.m(var5));
      }

      c var6 = y.GOLIATH_RTP;
      this.picks.addAll(var6.travelling() && !var6.seeking() ? var6.targets() : c.lastPicks());
      this.mode = var6.seeking() ? e.x.PLAYERS : lastMode;
      this.modeAt.snap(this.mode.ordinal());
      this.nameField = new dev.uwuclient.e7.m.h(new dev.uwuclient.e7.m.h.u() {
         @Override
         public String get() {
            return e.this.typed;
         }

         @Override
         public void set(String var1) {
            e.this.typed = var1.replaceAll("[^A-Za-z0-9_.]", "");
         }

         @Override
         public int maxLength() {
            return 17;
         }

         @Override
         public String placeholder() {
            return "Add a player (IGN)";
         }
      }).icon("user-plus").suggestions(dev.uwuclient.i.v::knownNames).onSubmit(this::addTyped);
   }

   public static void open(e.v var0, boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var2.field_1724 != null && var2.field_1687 != null) {
         if (current != null && var2.field_1755 == current) {
            current.turnTo(var0);
         } else {
            var2.method_1507(new e(var2.field_1755, var0, var1));
         }
      }
   }

   public static boolean isOpen() {
      return current != null;
   }

   protected void method_25426() {
      if (current != this) {
         current = this;
         B0.m37(dev.uwuclient.or.h.OPEN);
         this.ripple();
      }
   }

   private void ripple() {
      o.p var1 = k.here() != null ? k.here() : c.here(class_310.method_1551());
      float var2 = 18.0F;
      float var3 = 18.0F;
      if (var1 != null) {
         int[] var4 = var1.cells();
         var2 = (var4[0] + var4[2]) / 2.0F;
         var3 = (var4[1] + var4[3]) / 2.0F;
      }

      for (e.m var5 : this.tiles.values()) {
         float var6 = (var5.cells[0] + var5.cells[2]) / 2.0F;
         float var7 = (var5.cells[1] + var5.cells[3]) / 2.0F;
         var5.delay = t.stagger(0.0065F * (float)Math.hypot(var6 - var2, var7 - var3));
         var5.age = 0.0F;
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public void method_25432() {
      if (current == this) {
         current = null;
         devHover = null;
         devFocus = null;
      }

      if (this.forRtp) {
         y.GOLIATH_RTP.pickerClosed();
      }
   }

   public void method_25419() {
      if (!this.closing) {
         this.closing = true;
         this.painting = false;
         B0.m37(dev.uwuclient.or.h.CLOSE);
      }
   }

   private void turnTo(e.v var1) {
      if (var1 != this.tab) {
         this.tab = var1;
         this.swap.target(0.0F);
         this.nameField.blur();
         B0.m37(dev.uwuclient.or.h.TAB);
      }
   }

   private void turnTo(e.x var1) {
      if (var1 != this.mode) {
         this.mode = var1;
         lastMode = var1;
         this.modeIn.snap(0.0F);
         this.modeIn.target(1.0F);
         this.nameField.blur();
         this.painting = false;
         B0.m37(dev.uwuclient.or.h.TAB);
      }
   }

   private boolean playersShown() {
      return this.tab == e.v.RTP && this.shownTab == e.v.RTP && this.mode == e.x.PLAYERS && !y.GOLIATH_RTP.travelling();
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      dev.uwuclient.er.t var5 = dev.uwuclient.er.t.get();
      float var6 = Math.min(0.1F, var5.delta());
      this.clock += var6;
      class_310 var7 = this.field_22787;
      if (var7.field_1724 == null) {
         var7.method_1507(null);
      } else {
         if (this.closing) {
            this.closingFor += var6;
            if (this.closingFor > 0.3F) {
               var7.method_1507(this.toGame ? null : this.parent);
               return;
            }
         }

         var5.setUserScale(y.INTERFACE.scale.floatValue());
         w var8 = var5.canvas();
         this.mouseX = var5.mouseX();
         this.mouseY = var5.mouseY();
         this.f.begin(var8, var5.time(), var6, this.mouseX, this.mouseY, this.pointerDown);
         this.hits.clear();
         float var9 = var8.width();
         float var10 = var8.height();
         this.layout(var9, var10);
         float var11 = this.open.target(this.closing ? 0.0F : 1.0F).update(t.MENU.dt(var6));
         float var12 = s.EMPHASIZED.apply(clamp(var11));
         if (this.shownTab != this.tab && this.swap.value() < 0.04F) {
            this.shownTab = this.tab;
            this.swap.target(1.0F);
         }

         this.swap.update(t.MENU.dt(var6) * 1.6F);
         this.tabAt.target(this.tab.ordinal()).update(t.MENU.dt(var6));
         this.modeAt.target(this.mode.ordinal()).update(t.MENU.dt(var6));
         this.modeIn.update(t.MENU.dt(var6) * 1.4F);
         dev.uwuclient.eb.t.u var13 = y.INTERFACE;
         float var14 = Math.max(0.66F, var13.dim.floatValue());
         var8.blurStrength(var13.blur.enabled() ? var12 : 0.0F);
         if (var13.blur.enabled()) {
            var8.glass(0.0F, 0.0F, var9, var10, 0.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16448498), var14), var12, 1.15F, 0.012F);
         } else {
            var8.rect(0.0F, 0.0F, var9, var10, dev.uwuclient.er.v.withAlpha(B0.m32(-16448498), Math.min(0.86F, var14 + 0.08F) * var12));
         }

         var8.roundRectRadial(-var9 * 0.15F, -var10 * 0.15F, var9 * 1.3F, var10 * 1.3F, 0.0F, 0, dev.uwuclient.er.v.withAlpha(-16777216, 0.38F * var12));
         var8.glowCircle(
            this.gx + this.gs / 2.0F, this.gy + this.gs / 2.0F, this.gs * 0.42F, this.gs * 0.55F, dev.uwuclient.er.v.withAlpha(B0.m49(), 0.07F * var12)
         );
         var8.pushAlpha(var12);
         var8.push();
         var8.translate(0.0F, 10.0F * (1.0F - var12));
         this.header(var8, var6);
         this.mapCard(var8, var6);
         this.panel(var8, var6);
         this.hint(var8, var9, var10);
         var8.pop();
         this.tooltip(var8, var9, var10);
         this.toast(var8, var9, var6);
         var8.popAlpha();
         if (this.painting || this.f.cursor() == dev.uwuclient.e7.e.s.a.HAND) {
            var1.method_74037(class_11876.field_62455);
         }
      }
   }

   private void layout(float var1, float var2) {
      float var3 = 76.0F;
      float var4 = var2 - 24.0F - 26.0F - 10.0F;
      float var5 = var4 - var3 - 22.0F - 14.0F - 28.0F - 10.0F;
      float var6 = var1 - 48.0F - 16.0F - 332.0F - 36.0F - 16.0F;
      this.gs = Math.max(180.0F, Math.min(var5, var6));
      this.sq = this.gs / 36.0F;
      this.cardW = 36.0F + this.gs + 16.0F;
      this.cardH = 22.0F + this.gs + 10.0F + 28.0F + 14.0F;
      float var7 = this.cardW + 16.0F + 332.0F;
      this.cardX = Math.max(24.0F, (var1 - var7) / 2.0F);
      this.cardY = var3;
      this.gx = this.cardX + 36.0F;
      this.gy = this.cardY + 22.0F;
      this.panelX = this.cardX + this.cardW + 16.0F;
   }

   private void header(w var1, float var2) {
      float var3 = this.cardX;
      float var4 = 44.0F;
      float var5 = 30.0F;
      int var6 = B0.m49();
      var1.glow(var3, var4 - var5 / 2.0F, var5, var5, 9.0F, 14.0F, dev.uwuclient.er.v.withAlpha(var6, 0.32F));
      var1.roundRectGradient(var3, var4 - var5 / 2.0F, var5, var5, 9.0F, 135.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
      var1.roundRectCorners(var3, var4 - var5 / 2.0F, var5, var5, 9.0F, 872415231, 352321535, 16777215, 16777215);
      var1.icon("castle", var3 + var5 / 2.0F, var4, 15.0F, dev.uwuclient.e7.w.TEXT);
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Goliath Atlas",
         var3 + var5 + 12.0F,
         var4 - 6.5F,
         17.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "Donut SMP · 201 goliaths in 7 regions",
         var3 + var5 + 12.0F,
         var4 + 9.5F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var7 = 292.0F;
      float var8 = 30.0F;
      float var9 = this.panelX;
      float var10 = var4 - var8 / 2.0F;
      var1.roundRect(var9, var10, var7, var8, var8 / 2.0F, 352321535);
      var1.roundRectOutline(var9, var10, var7, var8, var8 / 2.0F, 1.0F, 268435455);
      float var11 = var7 / 2.0F;
      float var12 = this.tabAt.value();
      var1.glow(var9 + 3.0F + var12 * var11, var10 + 3.0F, var11 - 6.0F, var8 - 6.0F, (var8 - 6.0F) / 2.0F, 10.0F, dev.uwuclient.er.v.withAlpha(var6, 0.25F));
      var1.roundRectGradient(
         var9 + 3.0F + var12 * var11,
         var10 + 3.0F,
         var11 - 6.0F,
         var8 - 6.0F,
         (var8 - 6.0F) / 2.0F,
         0.0F,
         dev.uwuclient.er.v.lerp(var6, -1, 0.08F),
         dev.uwuclient.er.v.lerp(var6, -15069389, 0.22F)
      );

      for (e.v var16 : (e.v[])((e.v[])EnumValues.values(e.v.class))) {
         float var17 = var9 + var16.ordinal() * var11;
         String var18 = "tab:" + var16.name();
         this.hit(var18, var17, var10, var11, var8, true);
         boolean var19 = this.f.hover(var18, var17, var10, var11, var8, dev.uwuclient.e7.e.s.a.HAND);
         float var20 = this.spring(var18).target(var19 ? 1.0F : 0.0F).update(t.HOVER.dt(var2));
         float var21 = 1.0F - Math.min(1.0F, Math.abs(var12 - var16.ordinal()));
         int var22 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var20), -1, var21);
         float var23 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var16.title, 11.5F);
         float var24 = var17 + var11 / 2.0F - (var23 + 14.0F) / 2.0F;
         var1.icon(var16.icon, var24 + 5.0F, var4, 10.0F, var22);
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var16.title, var24 + 14.0F, var4 + 0.3F, 11.5F, var22, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      }

      float var25 = this.panelX + 332.0F - 15.0F;
      this.hit("close", var25 - 15.0F, var4 - 15.0F, 30.0F, 30.0F, true);
      boolean var26 = this.f.hover("close", var25 - 15.0F, var4 - 15.0F, 30.0F, 30.0F, dev.uwuclient.e7.e.s.a.HAND);
      float var27 = this.spring("close").target(var26 ? 1.0F : 0.0F).update(t.HOVER.dt(var2));
      var1.circle(var25, var4, 15.0F, dev.uwuclient.er.v.lerp(352321535, 654311423, var27));
      var1.ring(var25, var4, 15.0F, 1.0F, dev.uwuclient.er.v.lerp(352321535, 872415231, var27));
      var1.icon("x", var25, var4, 13.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var27));
   }

   private void mapCard(w var1, float var2) {
      B0.m33(var1, this.cardX, this.cardY, this.cardW, this.cardH, 18.0F, 0.6F, 0.0F);
      float var3 = this.gx;
      float var4 = this.gy;
      float var5 = this.gs;
      float var6 = this.sq;
      var1.roundRect(var3 - 5.0F, var4 - 5.0F, var5 + 10.0F, var5 + 10.0F, 12.0F, 805306368);
      var1.roundRectOutline(var3 - 5.0F, var4 - 5.0F, var5 + 10.0F, var5 + 10.0F, 12.0F, 1.0F, 218103807);
      B0.m35();

      for (byte var7 = 0; var7 <= 36; var7 += 6) {
         float var8 = var7 * var6;
         if (var7 > 0 && var7 < 36) {
            var1.line(var3 + var8, var4, var3 + var8, var4 + var5, 1.0F, 167772159);
            var1.line(var3, var4 + var8, var3 + var5, var4 + var8, 1.0F, 167772159);
         }

         String var9 = coordinate(var7 * 12500 - 225000);
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var9,
            var3 + var8,
            var4 - 12.0F,
            7.2F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var9,
            var3 - 10.0F,
            var4 + var8,
            7.2F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      B0.m36();
      class_310 var24 = class_310.method_1551();
      o.p var25 = c.here(var24);
      k.e var26 = k.snapshot();
      this.hovered = this.goliathAt(this.mouseX, this.mouseY);
      if (devHover != null) {
         this.hovered = devHover;
      }

      if (this.hovered != null) {
         this.f.claim(this.hovered, dev.uwuclient.e7.e.s.a.HAND);
      }

      if (devFocus != null) {
         this.hoveredRegion = devFocus;
      }

      float var10 = this.focus.target(this.hoveredRegion != null ? 1.0F : 0.0F).update(t.HOVER.dt(var2));
      if (this.hoveredRegion != null) {
         this.focusRegion = this.hoveredRegion;
      }

      this.hoveredRegion = null;
      float var11 = clamp(this.tabAt.value());
      float var12 = 1.0F - var11;
      this.seeking = y.GOLIATH_RTP.seek();
      this.searched = this.seeking != null ? this.seeking.regions() : Set.copyOf(y.GOLIATH_ATLAS.findRegions());
      this.strikes = this.strikes();
      this.nowMs = System.currentTimeMillis();
      float var13 = t.MENU.dt(var2);

      for (e.m var15 : this.tiles.values()) {
         var15.age += var13;
         this.tile(var1, var15, var2, var26, var25, var11, var12, var10);
      }

      if (var25 != null) {
         e.m var27 = this.tiles.get(var25);
         float[] var31 = this.rect(var27);
         float var16 = this.wave(2.4F, 0.0F);
         float var17 = appear(var27);
         var1.pushAlpha(var17);
         var1.glow(var31[0], var31[1], var31[2], var31[3], var31[4], 9.0F + 5.0F * var16, dev.uwuclient.er.v.withAlpha(-1, 0.14F + 0.1F * var16));
         var1.roundRectOutline(var31[0] - 1.8F, var31[1] - 1.8F, var31[2] + 3.6F, var31[3] + 3.6F, var31[4] + 1.6F, 1.5F, -285212673);
         var1.popAlpha();
      }

      if (this.seeking != null && var11 > 0.01F) {
         int var28 = B0.m49();

         for (o.p var35 : this.seeking.aimed(this.nowMs)) {
            e.m var37 = this.tiles.get(var35);
            float[] var18 = this.rect(var37);
            float var19 = this.wave(3.2F, 1.0F);
            var1.pushAlpha(appear(var37) * var11);
            var1.glow(var18[0], var18[1], var18[2], var18[3], var18[4], 8.0F + 6.0F * var19, dev.uwuclient.er.v.withAlpha(var28, 0.3F + 0.2F * var19));
            var1.roundRectOutline(
               var18[0] - 1.8F,
               var18[1] - 1.8F,
               var18[2] + 3.6F,
               var18[3] + 3.6F,
               var18[4] + 1.6F,
               1.5F,
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(var28, -1, 0.3F), 0.95F)
            );
            var1.popAlpha();
         }
      }

      if (var12 > 0.01F) {
         for (e.m var33 : this.tiles.values()) {
            List var36 = var26.on(var33.goliath);
            if (!var36.isEmpty()) {
               this.badge(var1, var33, var36, var12, var10);
            }
         }
      }

      if (var24.field_1724 != null && var24.field_1687 != null && dev.uwuclient.o4.f.donut(var24)) {
         String var30 = var24.field_1687.method_27983().method_29177().method_12832();
         double var34 = var30.equals("the_nether") ? 8.0 : 1.0;
         if (!var30.equals("the_end")) {
            float var38 = (float)((var24.field_1724.method_23317() * var34 + 225000.0) / 12500.0);
            float var39 = (float)((var24.field_1724.method_23321() * var34 + 225000.0) / 12500.0);
            float var40 = var3 + class_3532.method_15363(var38, 0.0F, 36.0F) * var6;
            float var20 = var4 + class_3532.method_15363(var39, 0.0F, 36.0F) * var6;
            double var21 = Math.toRadians(var24.field_1724.method_36454());
            float var23 = (float)Math.atan2(-Math.sin(var21), -Math.cos(var21));
            var1.softCircle(var40, var20 + 0.6F, 6.5F, 6.0F, -1728053248);
            arrow(var1, var40, var20, var23, 1.35F, B0.m32(-15593954));
            arrow(var1, var40, var20, var23, 1.0F, dev.uwuclient.e7.w.TEXT);
         }
      }

      this.chips(var1, var2, var26);
   }

   private void tile(w var1, e.m var2, float var3, k.e var4, o.p var5, float var6, float var7, float var8) {
      o.p var9 = var2.goliath;
      o.l var10 = var9.region();
      float var11 = var2.hover.target(var9.equals(this.hovered) ? 1.0F : 0.0F).update(t.HOVER.dt(var3));
      float var12 = var2.pick.target(this.picks.contains(var9) ? 1.0F : 0.0F).update(t.TOGGLE.dt(var3));
      float var13 = clamp(this.modeAt.value());
      float var14 = var2.search.target(this.searched.contains(var10) ? 1.0F : 0.0F).update(t.TOGGLE.dt(var3));
      float var15 = this.strikes != null ? this.strikes.struck(var9, this.nowMs) : 0.0F;
      if (var15 > 0.0F) {
         var2.struck = var15;
      }

      float var16 = var2.cross.target(var15 > 0.0F ? 1.0F : 0.0F).update(t.TOGGLE.dt(var3));
      float var17 = clamp(var16) * var2.struck;
      float var18 = var2.select.target(var9.equals(this.selected) ? 1.0F : 0.0F).update(t.MENU.dt(var3));
      float var19 = var2.bump.target(0.0F).update(var3);
      float var20 = appear(var2);
      if (!(var20 <= 0.003F)) {
         List var21 = var4.on(var9);
         boolean var22 = !var10.hasRtp();
         float var23 = (1.0F - var13) * (var12 + 0.22F * var11 * (1.0F - var12))
            + var13 * (0.42F * var14 * (1.0F - 0.8F * var17) + 0.22F * var11 * (1.0F - 0.5F * var14));
         float var24 = var7 * (0.78F * var18 + 0.22F * var11 + (var21.isEmpty() ? 0.0F : 0.05F)) + var6 * (var22 ? 0.0F : var23);
         if (var9.equals(var5)) {
            var24 = Math.max(var24, 0.5F);
         }

         var24 = clamp(var24);
         int var25 = var10.color;
         int var26 = B0.m32(-15396566);
         int var27 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var26, var25, 0.2F), var25, var24);
         int var28 = dev.uwuclient.er.v.withAlpha(
            dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var25, -1, 0.2F), -1, 0.55F * var24), clamp(0.46F + 0.22F * var24 + 0.3F * var11)
         );
         int var29 = dev.uwuclient.er.v.lerp(var25, -1, 0.5F);
         if (var22) {
            var27 = dev.uwuclient.er.v.lerp(var27, var26, 0.5F * var6);
            var28 = dev.uwuclient.er.v.lerp(var28, 285212671, var6);
            var29 = dev.uwuclient.er.v.lerp(var29, -2130706433, var6);
         }

         float var30 = var13 * var17 * var6;
         if (var30 > 0.005F) {
            var27 = dev.uwuclient.er.v.lerp(var27, var26, 0.5F * var30);
            var28 = dev.uwuclient.er.v.lerp(var28, 486539263, 0.6F * var30);
            var29 = dev.uwuclient.er.v.lerp(var29, 1895825407, 0.55F * var30);
         }

         float var31 = this.tileAlpha(var2, var20, var8);
         float[] var32 = this.rect(var2);
         float var33 = var32[0];
         float var34 = var32[1];
         float var35 = var32[2];
         float var36 = var32[3];
         float var37 = var32[4];
         float var38 = var33 + var35 / 2.0F;
         float var39 = var34 + var36 / 2.0F;
         float var40 = Math.max(0.6F * var11, var18 * var7);
         var1.pushAlpha(var31);
         var1.push();
         var1.scaleAround(this.tileScale(var2, var20, var11, var18, var19, var7), var38, var39);
         if (var40 > 0.02F) {
            var1.shadow(var33, var34, var35, var36, var37, 10.0F, 0.0F, 0.0F, 2.0F * var40, dev.uwuclient.er.v.withAlpha(-16777216, 0.42F * var40));
         }

         if (!var21.isEmpty() && var7 > 0.01F) {
            int var41 = personColor((k.t)var21.getFirst());
            float var42 = this.wave(2.2F, var9.number());
            var1.glow(var33, var34, var35, var36, var37, 7.0F + 3.0F * var42, dev.uwuclient.er.v.withAlpha(var41, (0.2F + 0.12F * var42) * var7));
         }

         var1.roundRectGradient(
            var33,
            var34,
            var35,
            var36,
            var37,
            90.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var27, var25, 0.08F * (1.0F - var24)), -1, 0.05F + 0.1F * var24),
            dev.uwuclient.er.v.lerp(var27, var26, 0.14F * (1.0F - var24))
         );
         var1.roundRectOutline(var33, var34, var35, var36, var37, 1.0F, var28);
         if (var18 * var7 > 0.01F) {
            var1.roundRectOutline(
               var33 - 1.2F, var34 - 1.2F, var35 + 2.4F, var36 + 2.4F, var37 + 1.1F, 1.2F, dev.uwuclient.er.v.withAlpha(-1, 0.85F * var18 * var7)
            );
         }

         boolean var57 = var7 > 0.01F && !var21.isEmpty() && var36 >= 2.0F * var35 - 2.0F && var36 >= 40.0F;
         float var58 = class_3532.method_15363(Math.min(var35, var36) * 0.38F, 6.2F, 13.0F);
         float var43 = var39 + 0.3F - (var57 ? Math.min(var35 * 0.42F, 12.0F) * 0.45F * var7 : 0.0F);
         int var44 = dev.uwuclient.er.v.lerp(var29, B0.m32(-267186654), s.SMOOTHSTEP.apply(clamp((var24 - 0.42F) / 0.42F)));
         B0.m35();
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            Integer.toString(var9.number()),
            var38,
            var43,
            var58,
            var44,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
         float var45 = (1.0F - var13) * var12;
         if (var45 * var6 > 0.01F && Math.min(var35, var36) >= 15.0F) {
            float var46 = POP.apply(clamp(var45)) * var6;
            float var47 = var33 + var35 - 5.6F;
            float var48 = var34 + 5.6F;
            var1.push();
            var1.scaleAround(var46, var47, var48);
            var1.circle(var47, var48, 4.1F, -218103809);
            var1.icon("check", var47, var48 + 0.2F, 5.6F, dev.uwuclient.er.v.lerp(var25, -15593954, 0.55F));
            var1.pop();
         }

         float var59 = var13 * clamp(var16);
         if (var59 * var6 > 0.01F && Math.min(var35, var36) >= 9.0F) {
            boolean var60 = Math.min(var35, var36) >= 15.0F;
            float var62 = var60 ? 5.0F : 3.6F;
            float var49 = var60 ? 6.5F : 4.6F;
            float var50 = var33 + var35 - var49;
            float var51 = var34 + var49;
            var1.push();
            var1.scaleAround(POP.apply(clamp(var59)) * var6, var50, var51);
            crossBadge(var1, var50, var51, var62, 0.45F + 0.55F * var2.struck);
            var1.pop();
         }

         if (!var21.isEmpty() && var7 > 0.01F) {
            var1.pushAlpha(var7);
            if (var57) {
               float var61 = Math.min(var35 * 0.42F, 12.0F);
               int var63 = Math.min(3, var21.size());
               float var64 = var61 * 0.72F;
               float var65 = var61 + (var63 - 1) * var64;
               float var66 = var38 - var65 / 2.0F;
               float var52 = var34 + var36 - var61 - 4.0F;

               for (int var53 = var63 - 1; var53 >= 0; var53--) {
                  k.t var54 = (k.t)var21.get(var53);
                  float var55 = var66 + var53 * var64;
                  var1.roundRect(
                     var55 - 1.0F, var52 - 1.0F, var61 + 2.0F, var61 + 2.0F, var61 * 0.3F + 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-15593954), 0.9F)
                  );
                  B0.m108(var1, var54.name(), var54.skin(), var55, var52, var61, var61 * 0.3F);
                  var1.roundRectOutline(var55, var52, var61, var61, var61 * 0.3F, 1.0F, dev.uwuclient.er.v.withAlpha(personColor(var54), 0.8F));
               }
            }

            var1.popAlpha();
         }

         var1.pop();
         var1.popAlpha();
      }
   }

   private float wave(float var1, float var2) {
      return t.reduced() ? 0.5F : 0.5F + 0.5F * (float)Math.sin(this.clock * var1 + var2);
   }

   private float tileAlpha(e.m var1, float var2, float var3) {
      float var4 = var2;
      if (var3 > 0.001F && this.focusRegion != null && var1.goliath.region() != this.focusRegion) {
         var4 = var2 * (1.0F - 0.65F * var3);
      }

      return var4;
   }

   private float tileScale(e.m var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = s.EMPHASIZED.apply(var2);
      return (0.72F + 0.28F * var7) * (1.0F + 0.03F * var3 + 0.05F * var4 * var6 + 0.08F * var5);
   }

   private void badge(w var1, e.m var2, List<k.t> var3, float var4, float var5) {
      float var6 = appear(var2);
      if (!(var6 <= 0.003F)) {
         int var7 = 0;
         int var8 = 0;

         for (k.t var10 : var3) {
            if (var10.role() == l.r.STAFF) {
               var7++;
            } else if (var10.role() == l.r.MEDIA) {
               var8++;
            }
         }

         int var28 = soft(-16712568);
         int var29 = soft(-62556);
         int var11 = var7 > 0 ? var28 : (var8 > 0 ? var29 : soft(-8599297));
         boolean var12 = var7 > 0 && var8 > 0;
         int var13 = dev.uwuclient.er.v.withAlpha(B0.m32(-15922664), 0.92F);
         float[] var14 = this.rect(var2);
         float var15 = var14[0];
         float var16 = var14[1];
         float var17 = var14[2];
         float var18 = var14[3];
         float var19 = this.tileScale(var2, var6, var2.hover.value(), var2.select.value(), var2.bump.value(), var4);
         var1.pushAlpha(this.tileAlpha(var2, var6, var5) * var4);
         var1.push();
         var1.scaleAround(var19, var15 + var17 / 2.0F, var16 + var18 / 2.0F);
         float var20 = POP.apply(clamp((var2.age - var2.delay - 0.12F) / 0.32F));
         if (Math.min(var17, var18) < 1.5F * this.sq) {
            float var21 = class_3532.method_15363(this.sq * 0.2F, 2.2F, 3.1F);
            float var22 = var15 + var17 - var21 * 0.6F;
            float var23 = var16 + var21 * 0.6F;
            var1.push();
            var1.scaleAround(var20, var22, var23);
            var1.circle(var22, var23, var21 + 1.2F, var13);
            var1.circle(var22, var23, var21, var11);
            if (var12) {
               var1.ring(var22, var23, var21 + 1.2F, 1.0F, var29);
            }

            var1.pop();
         } else {
            String var30 = Integer.toString(var3.size());
            float var31 = class_3532.method_15363(this.sq * 0.4F, 5.2F, 7.0F);
            float var32 = var31 * (var30.length() > 1 ? 1.12F : 1.3F);
            B0.m35();
            float var24 = Math.max(2.0F * var31, var1.textWidth(dev.uwuclient.er.o.y.BOLD, var30, var32) + var31 * 1.1F);
            float var25 = 2.0F * var31;
            float var26 = var15 + var17 - var24 + var31 * 0.55F;
            float var27 = var16 - var31 * 0.55F;
            var1.push();
            var1.scaleAround(var20, var26 + var24 / 2.0F, var27 + var25 / 2.0F);
            var1.shadow(var26, var27, var24, var25, var31, 6.0F, 0.0F, 0.0F, 1.0F, 1711276032);
            var1.roundRect(var26 - 1.4F, var27 - 1.4F, var24 + 2.8F, var25 + 2.8F, var31 + 1.4F, var13);
            var1.roundRectGradient(
               var26, var27, var24, var25, var31, 90.0F, dev.uwuclient.er.v.lerp(var11, -1, 0.22F), dev.uwuclient.er.v.lerp(var11, B0.m32(-15396566), 0.06F)
            );
            if (var12) {
               var1.roundRectOutline(var26 - 1.4F, var27 - 1.4F, var24 + 2.8F, var25 + 2.8F, var31 + 1.4F, 1.2F, var29);
            }

            var1.text(
               dev.uwuclient.er.o.y.BOLD,
               var30,
               var26 + var24 / 2.0F,
               var27 + var31 + 0.35F,
               var32,
               B0.m32(-15593954),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.pop();
            B0.m36();
         }

         var1.pop();
         var1.popAlpha();
      }
   }

   private void chips(w var1, float var2, k.e var3) {
      o.l[] var4 = (o.l[])((o.l[])EnumValues.values(o.l.class));
      boolean var5 = this.tab == e.v.RTP;
      boolean var6 = var5 && this.mode == e.x.PLAYERS;
      float var7 = 22.0F;
      float var8 = this.gy + this.gs + 10.0F + (28.0F - var7) / 2.0F;
      float var9 = var8 + var7 / 2.0F;
      String[] var10 = new String[var4.length];
      String[] var11 = new String[var4.length];
      float[] var12 = new float[var4.length];
      float var13 = 0.0F;
      boolean var14 = false;

      for (int var15 = 0; var15 < 2; var15++) {
         var13 = 0.0F;

         for (o.l var19 : var4) {
            int var20 = var19.ordinal();
            var10[var20] = var14 ? var19.tag : var19.title;
            var11[var20] = this.chipCount(var19, var3, var5, var6);
            var12[var20] = 22.0F
               + var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var10[var20], 9.6F)
               + (var11[var20].isEmpty() ? 0.0F : 6.0F + var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var11[var20], 8.6F))
               + 10.0F;
            var13 += var12[var20];
         }

         var13 += 5 * (var4.length - 1);
         if (var13 <= this.gs || var14) {
            break;
         }

         var14 = true;
      }

      float var30 = this.gx + (this.gs - var13) / 2.0F;
      B0.m35();

      for (o.l var34 : var4) {
         int var35 = var34.ordinal();
         float var21 = var12[var35];
         String var22 = "region:" + var35;
         this.hit(var22, var30, var8, var21, var7, true);
         boolean var23 = this.f.hover(var22, var30, var8, var21, var7, var5 ? dev.uwuclient.e7.e.s.a.HAND : dev.uwuclient.e7.e.s.a.ARROW);
         if (var23) {
            this.hoveredRegion = var34;
         }

         float var24 = this.spring(var22).target(var23 ? 1.0F : 0.0F).update(t.HOVER.dt(var2));
         int var25 = var6 ? (this.searched.contains(var34) ? var34.size() : 0) : (var5 ? this.picked(var34) : 0);
         float var26 = var5 && var25 == var34.size() ? 1.0F : 0.0F;
         var1.roundRect(
            var30,
            var8,
            var21,
            var7,
            var7 / 2.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(285212671, 520093695, var24), dev.uwuclient.er.v.withAlpha(var34.color, 0.3F), var26)
         );
         var1.roundRectOutline(
            var30,
            var8,
            var21,
            var7,
            var7 / 2.0F,
            1.0F,
            var25 > 0 ? dev.uwuclient.er.v.withAlpha(var34.color, 0.35F + 0.3F * var26) : dev.uwuclient.er.v.lerp(268435455, 654311423, var24)
         );
         boolean var27 = var5 && !var34.hasRtp();
         var1.circle(var30 + 9.0F + 3.5F, var9, 3.5F, var27 ? dev.uwuclient.er.v.withAlpha(var34.color, 0.4F) : var34.color);
         float var28 = var30 + 9.0F + 7.0F + 6.0F;
         B0.m36();
         B0.m35();
         var28 += var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var10[var35],
            var28,
            var9 + 0.3F,
            9.6F,
            var27 ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var24, var26)),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (!var11[var35].isEmpty()) {
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var11[var35],
               var28 + 6.0F,
               var9 + 0.3F,
               8.6F,
               var25 > 0 ? dev.uwuclient.er.v.lerp(var34.color, -1, 0.3F) : dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         var30 += var21 + 5.0F;
      }

      B0.m36();
   }

   private String chipCount(o.l var1, k.e var2, boolean var3, boolean var4) {
      if (var4) {
         return var1.hasRtp() ? Integer.toString(var1.size()) : "—";
      } else if (var3) {
         return var1.hasRtp() ? this.picked(var1) + "/" + var1.size() : "—";
      } else {
         int var5 = var2.count(var1, null);
         return var5 > 0 ? Integer.toString(var5) : "";
      }
   }

   private int picked(o.l var1) {
      int var2 = 0;

      for (o.p var4 : this.picks) {
         if (var4.region() == var1) {
            var2++;
         }
      }

      return var2;
   }

   private float[] rect(e.m var1) {
      float var2 = Math.max(0.8F, this.sq * 0.075F);
      int[] var3 = var1.cells;
      float var4 = this.gx + var3[0] * this.sq + var2;
      float var5 = this.gy + var3[1] * this.sq + var2;
      float var6 = (var3[2] - var3[0]) * this.sq - 2.0F * var2;
      float var7 = (var3[3] - var3[1]) * this.sq - 2.0F * var2;
      return new float[]{var4, var5, var6, var7, Math.min(Math.min(var6, var7) * 0.3F, this.sq * 0.34F)};
   }

   private static float appear(e.m var0) {
      return clamp((var0.age - var0.delay) / 0.42F);
   }

   private o.p goliathAt(float var1, float var2) {
      return !(var1 < this.gx) && !(var2 < this.gy) && !(var1 >= this.gx + this.gs) && !(var2 >= this.gy + this.gs) && !(this.sq <= 0.0F)
         ? o.square((int)((var1 - this.gx) / this.sq), (int)((var2 - this.gy) / this.sq))
         : null;
   }

   private void panel(w var1, float var2) {
      float var3 = clamp(this.swap.value());
      float var4 = s.EMPHASIZED.apply(var3);
      var1.pushAlpha(var4);
      var1.push();
      var1.translate(14.0F * (1.0F - var4) * (this.shownTab == e.v.RTP ? 1 : -1), 0.0F);
      if (this.shownTab == e.v.ATLAS) {
         this.atlasPanel(var1, var2);
      } else {
         this.rtpPanel(var1, var2);
      }

      var1.pop();
      var1.popAlpha();
   }

   private void atlasPanel(w var1, float var2) {
      float var3 = this.panelX;
      float var4 = this.cardY;
      float var5 = 332.0F;
      float var6 = this.cardH;
      float var7 = 64.0F;
      float var8 = 148.0F;
      float var9 = 10.0F;
      this.feedCard(var1, var3, var4, var5, var7, var2);
      this.goliathCard(var1, var3, var4 + var7 + var9, var5, var6 - var7 - var8 - 2.0F * var9, var2);
      this.busyCard(var1, var3, var4 + var6 - var8, var5, var8, var2);
   }

   private void feedCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      B0.m33(var1, var2, var3, var4, var5, 16.0F, 0.4F, 0.0F);
      k.m var7 = k.feed();
      boolean var11 = false;
      int var8;
      String var9;
      String var10;
      switch (var7) {
         case LIVE:
            if (k.placeless()) {
               var8 = -3954945;
               var9 = "Only your goliath";
               var10 = B0.m50("Donut SMP's API doesn't say which goliath someone is on");
            } else {
               var8 = -8523576;
               var9 = "Live from Donut SMP";
               long var12 = Math.max(0L, (System.currentTimeMillis() - k.lastAnswer()) / 1000L);
               var10 = B0.m50(k.known() + " staff and media known · updated " + ago(var12));
            }
            break;
         case WAITING:
            var8 = -3954945;
            var9 = "Asking Donut SMP";
            var10 = B0.m50("The first answers are on their way");
            break;
         case NO_KEY:
            var8 = -15253;
            var9 = "Only your goliath";
            var10 = B0.m50(h.API_AUTO.enabled() ? "uwu client asks Donut SMP for a key by itself" : "Type /api on Donut SMP, copy the key, then Paste key");
            var11 = true;
            break;
         case BAD_KEY:
            var8 = -15253;
            var9 = "That is no API key";
            var10 = B0.m50("Copy the key from /api again, then Paste key");
            var11 = true;
            break;
         case REFUSED:
            var8 = -34122;
            var9 = "Donut SMP refused the key";
            var10 = B0.m50("Make a new one with /api, then Paste key");
            var11 = true;
            break;
         case LIMITED:
            var8 = -15253;
            var9 = "Too many lookups";
            var10 = B0.m50("A short pause before the next ones");
            break;
         default:
            var8 = -34122;
            var9 = "Can't reach Donut SMP";
            var10 = B0.m50("Trying again in a moment");
      }

      float var17 = var3 + var5 / 2.0F;
      float var13 = var2 + 20.0F;
      float var14 = var7 != k.m.LIVE && var7 != k.m.WAITING ? 0.5F : this.wave(var7 == k.m.WAITING ? 5.0F : 2.0F, 0.0F);
      var1.glowCircle(var13, var17 - 7.0F, 4.0F, 7.0F + 4.0F * var14, dev.uwuclient.er.v.withAlpha(var8, 0.45F));
      var1.circle(var13, var17 - 7.0F, 4.0F, var8);
      float var15 = var2 + var4 - 14.0F;
      if (var11) {
         float var16 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Paste key", 10.5F) + 34.0F;
         this.button(var1, "paste-key", var15 - var16, var17 - 14.0F, var16, 28.0F, "key-round", "Paste key", e.a.PRIMARY, true, var6);
         var15 -= var16 + 10.0F;
      }

      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var9,
         var13 + 12.0F,
         var17 - 7.0F,
         12.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m35();
      var1.textEllipsized(
         dev.uwuclient.er.o.y.MEDIUM,
         var10,
         var13 - 4.0F,
         var17 + 11.0F,
         9.6F,
         var15 - var13 + 4.0F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m36();
   }

   private void goliathCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      B0.m33(var1, var2, var3, var4, var5, 16.0F, 0.4F, 0.0F);
      class_310 var7 = class_310.method_1551();
      o.p var8 = c.here(var7);
      o.p var9 = this.hovered != null ? this.hovered : (this.selected != null ? this.selected : var8);
      if (var9 == null) {
         float var30 = var3 + var5 / 2.0F;
         var1.circle(var2 + var4 / 2.0F, var30 - 24.0F, 22.0F, 285212671);
         var1.icon("map", var2 + var4 / 2.0F, var30 - 24.0F, 20.0F, dev.uwuclient.e7.w.TEXT_2);
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Pick a goliath on the map",
            var2 + var4 / 2.0F,
            var30 + 12.0F,
            12.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "Its staff and media show here",
            var2 + var4 / 2.0F,
            var30 + 29.0F,
            10.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         o.l var10 = var9.region();
         int var11 = var10.color;
         float var12 = 80.0F;
         var1.pushClip(var2, var3, var4, var5, 16.0F);
         var1.roundRectGradient(
            var2,
            var3,
            var4,
            var12,
            0.0F,
            160.0F,
            dev.uwuclient.er.v.lerp(var11, B0.m32(-15396566), 0.18F),
            dev.uwuclient.er.v.lerp(var11, B0.m32(-15396566), 0.62F)
         );
         var1.roundRectGradient(var2, var3, var4, var12, 0.0F, 90.0F, 536870911, 16777215);
         var1.popClip();
         var1.line(var2, var3 + var12, var2 + var4, var3 + var12, 1.0F, 452984831);
         B0.m35();
         var1.text(
            dev.uwuclient.er.o.y.BOLD,
            var10.title.toUpperCase(Locale.ROOT),
            var2 + 18.0F,
            var3 + 20.0F,
            8.4F,
            -637534209,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE,
            0.16F
         );
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var9.label(), var2 + 18.0F, var3 + 41.0F, 21.0F, -1, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         int[] var13 = var9.blocks();
         String var14 = thousands(var13[0])
            + " × "
            + thousands(var13[1])
            + " "
            + B0.m50("blocks")
            + "  ·  X "
            + signed(var9.centerX())
            + "  Z "
            + signed(var9.centerZ());
         var1.text(dev.uwuclient.er.o.y.MEDIUM, var14, var2 + 18.0F, var3 + 61.0F, 9.4F, -922746881, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         B0.m36();
         String var15 = var9.equals(var8) ? "You are here" : (y.GOLIATH_RTP.targets().contains(var9) ? "On the way" : null);
         if (var15 != null) {
            float var16 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var15, 8.6F) + 16.0F;
            float var17 = var2 + var4 - 14.0F - var16;
            var1.roundRect(var17, var3 + 13.0F, var16, 17.0F, 8.5F, 855638016);
            var1.roundRectOutline(var17, var3 + 13.0F, var16, 17.0F, 8.5F, 1.0F, 1308622847);
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD, var15, var17 + var16 / 2.0F, var3 + 21.8F, 8.6F, -1, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
            );
         }

         List<k.t> var31 = k.snapshot().on(var9);
         float var32 = var3 + var12 + 14.0F;
         int var18 = 0;
         int var19 = 0;

         for (k.t var21 : var31) {
            if (var21.role() == l.r.STAFF) {
               var18++;
            } else if (var21.role() == l.r.MEDIA) {
               var19++;
            }
         }

         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Staff and media here",
            var2 + 18.0F,
            var32 + 4.0F,
            10.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         float var33 = var2 + var4 - 18.0F;
         B0.m35();
         if (var19 > 0) {
            var33 -= var1.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  Integer.toString(var19),
                  var33,
                  var32 + 4.3F,
                  10.0F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.RIGHT,
                  dev.uwuclient.er.o.z.MIDDLE
               )
               + 3.0F;
            B0.m109(var1, var33 - 7.6F, var32 + 4.0F + 3.8F, 1.1F, soft(-62556));
            var33 -= 16.6F;
         }

         if (var18 > 0) {
            var33 -= var1.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  Integer.toString(var18),
                  var33,
                  var32 + 4.3F,
                  10.0F,
                  dev.uwuclient.e7.w.TEXT,
                  dev.uwuclient.er.o.b.RIGHT,
                  dev.uwuclient.er.o.z.MIDDLE
               )
               + 3.0F;
            var1.text(
               dev.uwuclient.er.o.y.BOLD, "★", var33 - 4.5F, var32 + 4.2F, 10.5F, soft(-16712568), dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
            );
         }

         B0.m36();
         float var36 = 34.0F;
         float var22 = var32 + 16.0F;
         float var23 = var3 + var5 - 14.0F - var36 - 10.0F;
         if (var31.isEmpty()) {
            float var24 = (var22 + var23) / 2.0F;
            var1.icon("shield-check", var2 + var4 / 2.0F, var24 - 14.0F, 18.0F, dev.uwuclient.er.v.withAlpha(-8523576, 0.85F));
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               "No known staff or media here",
               var2 + var4 / 2.0F,
               var24 + 8.0F,
               11.0F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            k.m var25 = k.feed();
            String var26 = var25 == k.m.LIVE && !k.placeless()
               ? "As far as Donut SMP's API knows"
               : (
                  var9.equals(var8)
                     ? "As far as your client can see"
                     : (k.placeless() ? "Only your own goliath can be checked" : "Without an API key only your own goliath is checked")
               );
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var26,
               var2 + var4 / 2.0F,
               var24 + 23.0F,
               9.4F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
         } else {
            float var37 = 30.0F;
            int var39 = Math.max(1, (int)((var23 - var22) / var37));
            boolean var41 = var31.size() > var39;
            int var27 = var41 ? var39 - 1 : var31.size();

            for (int var28 = 0; var28 < var27; var28++) {
               this.personRow(var1, (k.t)var31.get(var28), var2 + 12.0F, var22 + var28 * var37, var4 - 24.0F, var37);
            }

            if (var41) {
               var1.text(
                  dev.uwuclient.er.o.y.MEDIUM,
                  "+" + (var31.size() - var27) + " more",
                  var2 + 18.0F,
                  var22 + var27 * var37 + var37 / 2.0F,
                  9.6F,
                  dev.uwuclient.e7.w.TEXT_3,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
            }
         }

         c var38 = y.GOLIATH_RTP;
         float var40 = var3 + var5 - 14.0F - var36;
         float var42 = var2 + 14.0F;
         float var43 = var4 - 28.0F;
         boolean var44 = dev.uwuclient.o4.f.donut(var7);
         if (var38.travelling() && var38.targets().contains(var9)) {
            this.button(var1, "stop", var42, var40, var43, var36, "x", B0.m50("Stop the trip") + " · " + var38.jumps() + " /rtp", e.a.DANGER, true, var6);
         } else if (var9.equals(var8)) {
            this.button(var1, "!rtp-here", var42, var40, var43, var36, "map-pin-check", "You're on it", e.a.SECONDARY, false, var6);
         } else if (!var10.hasRtp()) {
            this.button(var1, "!rtp-here", var42, var40, var43, var36, "circle-alert", "No /rtp goes to Europe", e.a.SECONDARY, false, var6);
         } else if (!var44) {
            this.button(var1, "!rtp-here", var42, var40, var43, var36, "wifi-off", "Join Donut SMP to RTP", e.a.SECONDARY, false, var6);
         } else {
            String var29 = B0.m50("RTP here") + "  ·  /rtp " + var10.rtp;
            this.button(
               var1, "rtp-here:" + var9.region().ordinal() + ":" + var9.number(), var42, var40, var43, var36, "navigation", var29, e.a.PRIMARY, true, var6
            );
         }
      }
   }

   private void personRow(w var1, k.t var2, float var3, float var4, float var5, float var6) {
      float var7 = var4 + var6 / 2.0F;
      float var8 = 21.0F;
      int var9 = personColor(var2);
      var1.shadow(var3 + 4.0F, var7 - var8 / 2.0F, var8, var8, 5.5F, 6.0F, 0.0F, 0.0F, 1.2F, 1711276032);
      B0.m108(var1, var2.name(), var2.skin(), var3 + 4.0F, var7 - var8 / 2.0F, var8, 5.5F);
      var1.roundRectOutline(var3 + 4.0F, var7 - var8 / 2.0F, var8, var8, 5.5F, 1.0F, dev.uwuclient.er.v.withAlpha(var2.friend() ? -8523576 : var9, 0.75F));
      float var10 = var3 + 4.0F + var8 + 9.0F;
      B0.m35();
      if (var2.role() == l.r.STAFF) {
         var1.text(dev.uwuclient.er.o.y.BOLD, "★", var10 + 4.0F, var7 - 5.6F, 10.0F, var9, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      } else if (var2.role() == l.r.WANTED) {
         var1.icon("user-search", var10 + 4.0F, var7 - 5.4F, 9.0F, var9);
      } else {
         B0.m109(var1, var10 + 0.5F, var7 - 5.6F + 3.3F, 0.95F, var9);
      }

      String var11 = var2.label().toUpperCase(Locale.ROOT);
      float var12 = var1.textWidth(dev.uwuclient.er.o.y.BOLD, var11, 6.6F, 0.06F) + 12.0F;
      float var13 = var5 - (var10 + 12.0F - var3) - var12 - 12.0F;
      var1.textEllipsized(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var2.shown(),
         var10 + 12.0F,
         var7 - 5.4F,
         11.5F,
         var13,
         var2.friend() ? -8523576 : dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var14 = var3 + var5 - var12 - 4.0F;
      var1.roundRect(var14, var7 - 6.5F, var12, 13.0F, 6.5F, dev.uwuclient.er.v.withAlpha(var9, 0.17F));
      var1.roundRectOutline(var14, var7 - 6.5F, var12, 13.0F, 6.5F, 1.0F, dev.uwuclient.er.v.withAlpha(var9, 0.45F));
      var1.text(
         dev.uwuclient.er.o.y.BOLD,
         var11,
         var14 + var12 / 2.0F,
         var7 + 0.2F,
         6.6F,
         dev.uwuclient.er.v.lerp(var9, -1, 0.35F),
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE,
         0.06F
      );
      B0.m36();
      String var15;
      if (var2.source() == k.w.HERE) {
         var15 = var2.how() == dev.uwuclient.o4.f.v.NEAR
            ? B0.m50("Near you")
            : (
               var2.how() == dev.uwuclient.o4.f.v.LIST
                  ? B0.m50("On this goliath's player list")
                  : B0.m50("Seen here · " + ago((System.currentTimeMillis() - var2.at()) / 1000L))
            );
      } else {
         var15 = B0.m50("Donut SMP · " + ago((System.currentTimeMillis() - var2.at()) / 1000L));
      }

      B0.m35();
      var1.text(dev.uwuclient.er.o.y.MEDIUM, var15, var10, var7 + 7.5F, 8.6F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      B0.m36();
   }

   private void busyCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      B0.m33(var1, var2, var3, var4, var5, 16.0F, 0.4F, 0.0F);
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Busiest goliaths",
         var2 + 18.0F,
         var3 + 20.0F,
         11.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      k.e var7 = k.snapshot();
      int var8 = var7.elsewhere().size();
      if (var8 > 0) {
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var8 + " elsewhere",
            var2 + var4 - 18.0F,
            var3 + 20.0F,
            9.4F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      List var9 = var7.busiest();
      if (var9.isEmpty()) {
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "Nobody known on a goliath yet",
            var2 + var4 / 2.0F,
            var3 + var5 / 2.0F + 10.0F,
            10.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         float var10 = 25.0F;
         float var11 = var3 + 36.0F;
         int var12 = Math.min(4, var9.size());

         for (int var13 = 0; var13 < var12; var13++) {
            o.p var14 = (o.p)var9.get(var13);
            float var15 = var11 + var13 * var10;
            String var16 = "busy:" + var13;
            this.hit(var16, var2 + 8.0F, var15, var4 - 16.0F, var10 - 2.0F, true);
            boolean var17 = this.f.hover(var16, var2 + 8.0F, var15, var4 - 16.0F, var10 - 2.0F, dev.uwuclient.e7.e.s.a.HAND);
            float var18 = this.spring(var16).target(!var17 && !var14.equals(this.selected) ? 0.0F : 1.0F).update(t.HOVER.dt(var6));
            if (var17) {
               this.hovered = var14;
            }

            var1.roundRect(var2 + 8.0F, var15, var4 - 16.0F, var10 - 2.0F, 8.0F, dev.uwuclient.er.v.withAlpha(-1, 0.05F * var18));
            float var19 = var15 + (var10 - 2.0F) / 2.0F;
            var1.roundRect(var2 + 18.0F, var19 - 5.0F, 10.0F, 10.0F, 3.0F, var14.region().color);
            B0.m35();
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var14.label(),
               var2 + 36.0F,
               var19 + 0.3F,
               10.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            List<k.t> var20 = var7.on(var14);
            int var21 = (int)var20.stream().filter(var0 -> var0.role() == l.r.STAFF).count();
            int var22 = (int)var20.stream().filter(var0 -> var0.role() == l.r.MEDIA).count();
            float var23 = var2 + var4 - 22.0F;
            var1.icon("chevron-right", var23 + 4.0F, var19, 9.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, var18));
            var23 -= 10.0F;
            if (var22 > 0) {
               var23 -= var1.text(
                     dev.uwuclient.er.o.y.SEMIBOLD,
                     Integer.toString(var22),
                     var23,
                     var19 + 0.3F,
                     9.6F,
                     dev.uwuclient.e7.w.TEXT_2,
                     dev.uwuclient.er.o.b.RIGHT,
                     dev.uwuclient.er.o.z.MIDDLE
                  )
                  + 3.0F;
               B0.m109(var1, var23 - 6.8F, var19 + 3.3F, 0.95F, soft(-62556));
               var23 -= 14.8F;
            }

            if (var21 > 0) {
               var23 -= var1.text(
                     dev.uwuclient.er.o.y.SEMIBOLD,
                     Integer.toString(var21),
                     var23,
                     var19 + 0.3F,
                     9.6F,
                     dev.uwuclient.e7.w.TEXT_2,
                     dev.uwuclient.er.o.b.RIGHT,
                     dev.uwuclient.er.o.z.MIDDLE
                  )
                  + 3.0F;
               var1.text(
                  dev.uwuclient.er.o.y.BOLD, "★", var23 - 4.0F, var19 + 0.2F, 9.6F, soft(-16712568), dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
               );
            }

            B0.m36();
         }
      }
   }

   private void rtpPanel(w var1, float var2) {
      float var3 = this.panelX;
      float var4 = this.cardY;
      float var5 = 332.0F;
      float var6 = this.cardH;
      float var7 = 64.0F;
      float var8 = 58.0F;
      float var9 = 10.0F;
      this.whereCard(var1, var3, var4, var5, var7);
      this.pickedCard(var1, var3, var4 + var7 + var9, var5, var6 - var7 - var8 - 2.0F * var9, var2);
      this.goCard(var1, var3, var4 + var6 - var8, var5, var8, var2);
   }

   private void whereCard(w var1, float var2, float var3, float var4, float var5) {
      B0.m33(var1, var2, var3, var4, var5, 16.0F, 0.4F, 0.0F);
      class_310 var6 = class_310.method_1551();
      o.p var7 = c.here(var6);
      float var8 = var3 + var5 / 2.0F;
      float var9 = 30.0F;
      float var10 = var2 + 16.0F;
      int var11 = var7 != null ? var7.region().color : -3954945;
      var1.glow(var10, var8 - var9 / 2.0F, var9, var9, 9.0F, 10.0F, dev.uwuclient.er.v.withAlpha(var11, 0.3F));
      var1.roundRectGradient(
         var10,
         var8 - var9 / 2.0F,
         var9,
         var9,
         9.0F,
         135.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.INDIGO, var11, 0.6F),
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.MAGENTA, var11, 0.3F)
      );
      var1.icon("castle", var10 + var9 / 2.0F, var8, 15.0F, dev.uwuclient.e7.w.TEXT);
      float var12 = var10 + var9 + 12.0F;
      if (var7 != null) {
         float var13 = var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "You're on",
            var12,
            var8 - 7.0F,
            10.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m35();
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var7.label(),
            var12 + var13 + 5.0F,
            var8 - 7.3F,
            12.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      } else {
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            dev.uwuclient.o4.f.donut(var6) ? "Not on a goliath" : "Not on Donut SMP",
            var12,
            var8 - 7.0F,
            12.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      String var14 = B0.m50(
         y.GOLIATH_RTP.travelling()
            ? "It keeps going when you close this"
            : (this.mode == e.x.PLAYERS ? "Add players, choose regions, then Find" : "Click or drag over goliaths to pick them")
      );
      B0.m35();
      var1.textEllipsized(
         dev.uwuclient.er.o.y.MEDIUM,
         var14,
         var12,
         var8 + 10.0F,
         9.6F,
         var2 + var4 - 14.0F - var12,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m36();
   }

   private void pickedCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      B0.m33(var1, var2, var3, var4, var5, 16.0F, 0.4F, 0.0F);
      c var7 = y.GOLIATH_RTP;
      if (var7.travelling()) {
         this.tripState(var1, var7, var2, var3, var4, var5);
      } else {
         this.modeSwitch(var1, var2, var3, var4, var6);
         float var8 = var3 + 12.0F + 30.0F + 6.0F;
         float var9 = s.EMPHASIZED.apply(clamp(this.modeIn.value()));
         var1.pushClip(var2, var8, var4, var3 + var5 - var8 - 2.0F);
         var1.pushAlpha(var9);
         var1.push();
         var1.translate(10.0F * (1.0F - var9) * (this.mode == e.x.PLAYERS ? 1 : -1), 0.0F);
         if (this.mode == e.x.PLAYERS) {
            this.playersCard(var1, var2, var8, var4, var3 + var5 - var8, var6);
         } else {
            this.goliathsCard(var1, var2, var8, var4, var3 + var5 - var8, var6);
         }

         var1.pop();
         var1.popAlpha();
         var1.popClip();
      }
   }

   private void modeSwitch(w var1, float var2, float var3, float var4, float var5) {
      float var6 = var2 + 12.0F;
      float var7 = var3 + 12.0F;
      float var8 = var4 - 24.0F;
      float var9 = 30.0F;
      var1.roundRect(var6, var7, var8, var9, var9 / 2.0F, 285212671);
      var1.roundRectOutline(var6, var7, var8, var9, var9 / 2.0F, 1.0F, 268435455);
      float var10 = var8 / 2.0F;
      float var11 = clamp(this.modeAt.value());
      int var12 = B0.m49();
      var1.roundRect(var6 + 3.0F + var11 * var10, var7 + 3.0F, var10 - 6.0F, var9 - 6.0F, (var9 - 6.0F) / 2.0F, dev.uwuclient.er.v.withAlpha(var12, 0.3F));
      var1.roundRectOutline(
         var6 + 3.0F + var11 * var10,
         var7 + 3.0F,
         var10 - 6.0F,
         var9 - 6.0F,
         (var9 - 6.0F) / 2.0F,
         1.0F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(var12, -1, 0.3F), 0.55F)
      );

      for (e.x var16 : (e.x[])((e.x[])EnumValues.values(e.x.class))) {
         float var17 = var6 + var16.ordinal() * var10;
         String var18 = "mode:" + var16.name();
         this.hit(var18, var17, var7, var10, var9, true);
         boolean var19 = this.f.hover(var18, var17, var7, var10, var9, dev.uwuclient.e7.e.s.a.HAND);
         float var20 = this.spring(var18).target(var19 ? 1.0F : 0.0F).update(t.HOVER.dt(var5));
         float var21 = 1.0F - Math.min(1.0F, Math.abs(var11 - var16.ordinal()));
         int var22 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var20), -1, var21);
         float var23 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var16.title, 11.0F);
         float var24 = var17 + var10 / 2.0F - (var23 + 16.0F) / 2.0F;
         var1.icon(var16.icon, var24 + 6.0F, var7 + var9 / 2.0F, 11.0F, var22);
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var16.title,
            var24 + 16.0F,
            var7 + var9 / 2.0F + 0.3F,
            11.0F,
            var22,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void playersCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      h var7 = y.GOLIATH_ATLAS;
      List var8 = var7.findPlayers.names();
      float var9 = var2 + 16.0F;
      float var10 = var2 + var4 - 16.0F;
      float var11 = var3 + 12.0F;
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD, "Players", var9 + 2.0F, var11, 12.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      if (!var8.isEmpty()) {
         B0.m35();
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var8.size() + "/20",
            var10 - 2.0F,
            var11,
            9.6F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }

      float var12 = var11 + 14.0F + 16.0F;
      float var13 = Math.max(70.0F, var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Add", 11.5F) + 11.5F + 6.0F + 28.0F);
      this.nameField.render(this.f, var9, var12, var10 - var9 - var13 - 8.0F, true);
      boolean var14 = !this.typed.isBlank();
      this.button(var1, var14 ? "add-name" : "!add-name", var10 - var13, var12 - 16.0F, var13, 32.0F, "plus", "Add", e.a.PRIMARY, var14, var6);
      boolean var15 = z.looksLikeKey(var7.apiKey.get().strip());
      int var16 = this.seeking == null && this.strikes != null ? this.strikes.struckCount(this.nowMs) : 0;
      float var17 = 128.0F;
      float var18 = var15 ? 40.0F : 78.0F;
      float var19 = var16 > 0 ? 34.0F : 0.0F;
      float var20 = 30.0F;
      float var21 = var12 + 16.0F + 8.0F;
      float var22 = var3 + var5 - var17 - var18 - var19;
      if (var8.isEmpty()) {
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "Type a name and press Enter",
            var9 + 2.0F,
            var21 + var20 / 2.0F,
            9.8F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var21 += var20;
      } else {
         int var23 = Math.max(1, (int)((var22 - var21) / var20));
         int var24 = var8.size() > var23 ? Math.max(1, var23 - 1) : var8.size();
         class_634 var25 = class_310.method_1551().method_1562();

         for (int var26 = 0; var26 < var24; var26++) {
            String var27 = (String)var8.get(var26);
            float var28 = var21 + var26 * var20;
            float var29 = var28 + var20 / 2.0F;
            String var30 = "unfind:" + var26;
            float var31 = var10 - 24.0F;
            this.hit(var30, var31 - 4.0F, var28 + 2.0F, 28.0F, var20 - 4.0F, true);
            boolean var32 = this.f.hover(var30, var31 - 4.0F, var28 + 2.0F, 28.0F, var20 - 4.0F, dev.uwuclient.e7.e.s.a.HAND);
            float var33 = this.spring(var30).target(var32 ? 1.0F : 0.0F).update(t.HOVER.dt(var6));
            var1.roundRect(var9 - 4.0F, var28 + 1.0F, var10 - var9 + 8.0F, var20 - 2.0F, 9.0F, dev.uwuclient.er.v.withAlpha(-1, 0.035F + 0.03F * var33));
            class_640 var34 = var25 != null ? var25.method_2874(var27) : null;
            B0.m108(var1, var27, var34 != null ? var34.method_52810().comp_1626().comp_3627() : null, var9 + 2.0F, var29 - 10.0F, 20.0F, 6.0F);
            B0.m35();
            var1.textEllipsized(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var27,
               var9 + 32.0F,
               var29 + 0.3F,
               11.0F,
               var31 - var9 - 40.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
            if (var33 > 0.01F) {
               var1.circle(var31 + 10.0F, var29, 10.0F, dev.uwuclient.er.v.withAlpha(-34122, 0.16F * var33));
            }

            var1.icon("x", var31 + 10.0F, var29, 10.0F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.v.lerp(-34122, -1, 0.4F), var33));
         }

         if (var24 < var8.size()) {
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               B0.m50("+" + (var8.size() - var24) + " more"),
               var9 + 2.0F,
               var21 + var24 * var20 + var20 / 2.0F,
               9.6F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var24++;
         }

         var21 += var24 * var20;
      }

      float var42 = Math.max(var21 + 6.0F, var22);
      var1.line(var9, var42 - 2.0F, var10, var42 - 2.0F, 1.0F, 318767103);
      if (var15) {
         boolean var43 = k.placeless();
         var1.icon(var43 ? "list" : "circle-check", var9 + 8.0F, var42 + 14.0F, 12.0F, var43 ? -3954945 : -8523576);
         var1.paragraph(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m50(var43 ? "Found when a goliath's player list shows them" : "Donut SMP's API tells the search their goliath"),
            var9 + 22.0F,
            var42 + 8.0F,
            9.6F,
            var10 - var9 - 22.0F,
            1.3F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT
         );
      } else {
         var1.icon("circle-alert", var9 + 8.0F, var42 + 14.0F, 12.0F, -15253);
         float var44 = var1.paragraph(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m50("Without your API key it only finds them when you land near them"),
            var9 + 22.0F,
            var42 + 8.0F,
            9.4F,
            var10 - var9 - 22.0F,
            1.3F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT
         );
         float var46 = Math.max(92.0F, var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Paste key", 10.5F) + 10.5F + 6.0F + 26.0F);
         this.button(var1, "paste-key", var9 + 22.0F, var42 + 8.0F + var44 + 6.0F, var46, 26.0F, "key-round", "Paste key", e.a.SECONDARY, true, var6);
      }

      float var45 = Math.max(var42 + var18 + var19, var3 + var5 - var17);
      if (var16 > 0) {
         float var47 = var45 - var19;
         float var49 = var47 + 13.0F;
         var1.line(var9, var47 - 4.0F, var10, var47 - 4.0F, 1.0F, 318767103);
         crossBadge(var1, var9 + 8.0F, var49, 5.2F, 1.0F);
         float var51 = Math.max(74.0F, var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, "Reset", 10.5F) + 10.5F + 6.0F + 24.0F);
         var1.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m50(var16 + (var16 == 1 ? " goliath struck off" : " goliaths struck off")),
            var9 + 21.0F,
            var49 + 0.3F,
            9.8F,
            var10 - var51 - 8.0F - var9 - 21.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.button(var1, "forget-strikes", var10 - var51, var49 - 11.0F, var51, 22.0F, "rotate-ccw", "Reset", e.a.SECONDARY, true, var6);
      }

      var1.line(var9, var45 - 4.0F, var10, var45 - 4.0F, 1.0F, 318767103);
      float var48 = var45 + 9.0F;
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD, "Regions", var9 + 2.0F, var48, 12.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      int var50 = 0;

      for (o.l var54 : this.searched) {
         var50 += var54.size();
      }

      if (var50 > 0) {
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m50(var50 + " goliaths"),
            var10 - 2.0F,
            var48,
            9.6F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         var1.text(dev.uwuclient.er.o.y.MEDIUM, "None chosen", var10 - 2.0F, var48, 9.6F, -34122, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      }

      List var53 = p.searchable();
      float var55 = 8.0F;
      float var56 = (var10 - var9 - var55) / 2.0F;
      float var57 = 26.0F;
      B0.m35();

      for (int var58 = 0; var58 < var53.size(); var58++) {
         o.l var59 = (o.l)var53.get(var58);
         float var60 = var9 + var58 % 2 * (var56 + var55);
         float var61 = var45 + 22.0F + var58 / 2 * (var57 + 6.0F);
         String var35 = "seekregion:" + var59.ordinal();
         this.hit(var35, var60, var61, var56, var57, true);
         boolean var36 = this.f.hover(var35, var60, var61, var56, var57, dev.uwuclient.e7.e.s.a.HAND);
         if (var36) {
            this.hoveredRegion = var59;
         }

         float var37 = this.spring(var35).target(var36 ? 1.0F : 0.0F).update(t.HOVER.dt(var6));
         float var38 = this.spring("on:" + var35).target(this.searched.contains(var59) ? 1.0F : 0.0F).update(t.TOGGLE.dt(var6));
         var1.roundRect(
            var60,
            var61,
            var56,
            var57,
            var57 / 2.0F,
            dev.uwuclient.er.v.lerp(
               dev.uwuclient.er.v.lerp(234881023, 419430399, var37), dev.uwuclient.er.v.withAlpha(var59.color, 0.22F + 0.06F * var37), var38
            )
         );
         var1.roundRectOutline(
            var60,
            var61,
            var56,
            var57,
            var57 / 2.0F,
            1.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(352321535, 654311423, var37), dev.uwuclient.er.v.withAlpha(var59.color, 0.6F), var38)
         );
         var1.circle(var60 + 12.0F, var61 + var57 / 2.0F, 3.4F, dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.withAlpha(var59.color, 0.45F), var59.color, var38));
         String var39 = Integer.toString(var59.size());
         float var40 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var39, 8.8F);
         var1.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var59.title,
            var60 + 21.0F,
            var61 + var57 / 2.0F + 0.3F,
            10.0F,
            var56 - 21.0F - var40 - 14.0F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, Math.max(var38, var37)),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var39,
            var60 + var56 - 10.0F,
            var61 + var57 / 2.0F + 0.3F,
            8.8F,
            var38 > 0.5F ? dev.uwuclient.er.v.lerp(var59.color, -1, 0.35F) : dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      B0.m36();
   }

   private void goliathsCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      class_310 var7 = class_310.method_1551();
      o.p var8 = c.here(var7);
      if (this.picks.isEmpty()) {
         float var31 = var3 + var5 / 2.0F;
         var1.circle(var2 + var4 / 2.0F, var31 - 26.0F, 22.0F, 285212671);
         var1.icon("mouse-pointer-click", var2 + var4 / 2.0F, var31 - 26.0F, 19.0F, dev.uwuclient.e7.w.TEXT_2);
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Nothing picked yet",
            var2 + var4 / 2.0F,
            var31 + 10.0F,
            12.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.paragraph(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m50("Click a goliath, drag across several, or click a region under the map to pick all of it"),
            var2 + 30.0F,
            var31 + 22.0F,
            9.6F,
            var4 - 60.0F,
            1.35F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER
         );
      } else {
         B0.m35();
         float var9 = var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            Integer.toString(this.picks.size()),
            var2 + 18.0F,
            var3 + 30.0F,
            30.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m90(this.picks.size(), "goliath picked", "goliaths picked"),
            var2 + 18.0F + var9 + 8.0F,
            var3 + 34.0F,
            11.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         o.l var10 = var8 != null ? var8.region() : null;
         double var11 = B0.m110(var10, this.picks);
         if (!Double.isInfinite(var11)) {
            B0.m35();
            String var13 = "≈ " + Math.max(1L, Math.round(var11));
            B0.m36();
            float var14 = var2 + var4 - 18.0F;
            B0.m35();
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var13,
               var14,
               var3 + 25.0F,
               17.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               "/rtp on average",
               var14,
               var3 + 42.0F,
               8.8F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         o.l var32 = B0.m72(var10, this.picks);
         float var33 = var3 + 62.0F;
         if (var32 != null) {
            var1.circle(var2 + 22.0F, var33, 3.5F, var32.color);
            float var15 = var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               "First jump",
               var2 + 32.0F,
               var33 + 0.3F,
               9.6F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m35();
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               "/rtp " + var32.rtp,
               var2 + 32.0F + var15 + 6.0F,
               var33 + 0.3F,
               9.6F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            B0.m36();
         }

         var1.line(var2 + 16.0F, var3 + 78.0F, var2 + var4 - 16.0F, var3 + 78.0F, 1.0F, 318767103);
         float var34 = this.chances(var1, var2, var3 + 78.0F, var4, var32);
         var1.line(var2 + 16.0F, var34, var2 + var4 - 16.0F, var34, 1.0F, 318767103);
         float var16 = var3 + var5 - 14.0F;
         if (var5 - (var34 - var3) >= 152.0F && !Double.isInfinite(var11)) {
            float var17 = var3 + var5 - 92.0F;
            this.odds(var1, var2, var17, var4, var10, var6);
            var16 = var17 - 8.0F;
         }

         float var35 = var2 + 16.0F;
         float var18 = var34 + 12.0F;
         float var19 = 20.0F;
         float var20 = var2 + var4 - 16.0F;
         int var21 = 0;
         ArrayList<o.p> var22 = new ArrayList<>(this.picks);
         var22.sort((var0, var1x) -> var0.region() != var1x.region() ? var0.region().compareTo(var1x.region()) : Integer.compare(var0.number(), var1x.number()));
         B0.m35();

         for (o.p var24 : var22) {
            String var25 = var24.shortLabel();
            float var26 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var25, 9.0F) + 30.0F;
            if (var35 + var26 > var20) {
               var35 = var2 + 16.0F;
               var18 += var19 + 6.0F;
            }

            if (var18 + var19 > var16 - (var19 + 6.0F) && var21 < var22.size() - 1) {
               var1.text(
                  dev.uwuclient.er.o.y.MEDIUM,
                  "+" + (var22.size() - var21),
                  var35 + 2.0F,
                  var18 + var19 / 2.0F,
                  9.4F,
                  dev.uwuclient.e7.w.TEXT_3,
                  dev.uwuclient.er.o.b.LEFT,
                  dev.uwuclient.er.o.z.MIDDLE
               );
               break;
            }

            String var27 = "unpick:" + var24.region().ordinal() + ":" + var24.number();
            this.hit(var27, var35, var18, var26, var19, true);
            boolean var28 = this.f.hover(var27, var35, var18, var26, var19, dev.uwuclient.e7.e.s.a.HAND);
            float var29 = this.spring(var27).target(var28 ? 1.0F : 0.0F).update(t.HOVER.dt(var6));
            int var30 = var24.region().color;
            var1.roundRect(var35, var18, var26, var19, var19 / 2.0F, dev.uwuclient.er.v.withAlpha(var30, 0.16F + 0.08F * var29));
            var1.roundRectOutline(var35, var18, var26, var19, var19 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var30, 0.4F + 0.2F * var29));
            var1.circle(var35 + 9.0F, var18 + var19 / 2.0F, 2.6F, var30);
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               var25,
               var35 + 15.0F,
               var18 + var19 / 2.0F + 0.3F,
               9.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.icon("x", var35 + var26 - 9.0F, var18 + var19 / 2.0F, 7.5F, dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, var29));
            var35 += var26 + 6.0F;
            var21++;
         }

         B0.m36();
      }
   }

   private float chances(w var1, float var2, float var3, float var4, o.l var5) {
      int[] var6 = new int[((o.l[])EnumValues.values(o.l.class)).length];

      for (o.p var8 : this.picks) {
         var6[var8.region().ordinal()]++;
      }

      ArrayList<o.l> var20 = new ArrayList();

      for (o.l var11 : (o.l[])((o.l[])EnumValues.values(o.l.class))) {
         if (var6[var11.ordinal()] > 0 && var11.hasRtp()) {
            var20.add(var11);
         }
      }

      if (var20.isEmpty()) {
         return var3;
      } else {
         var20.sort((var1x, var2x) -> Double.compare((double)var6[var2x.ordinal()] / var2x.size(), (double)var6[var1x.ordinal()] / var1x.size()));
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "Chance per /rtp",
            var2 + 18.0F,
            var3 + 18.0F,
            10.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         float var22 = 21.0F;
         float var23 = var3 + 30.0F;
         float var24 = var2 + var4 - 18.0F;
         float var25 = var24 - 38.0F;
         float var12 = var2 + 104.0F;
         float var13 = var25 - 34.0F - var12;
         B0.m35();

         for (o.l var15 : var20) {
            int var16 = var6[var15.ordinal()];
            double var17 = (double)var16 / var15.size();
            float var19 = var23 + var22 / 2.0F;
            if (var15 == var5) {
               var1.roundRect(var2 + 10.0F, var23 + 1.0F, var4 - 20.0F, var22 - 2.0F, (var22 - 2.0F) / 2.0F, 234881023);
            }

            var1.circle(var2 + 22.0F, var19, 3.2F, var15.color);
            var1.textEllipsized(
               dev.uwuclient.er.o.y.MEDIUM,
               var15.title,
               var2 + 31.0F,
               var19 + 0.3F,
               9.6F,
               var12 - var2 - 31.0F - 8.0F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.roundRect(var12, var19 - 2.0F, var13, 4.0F, 2.0F, 352321535);
            var1.roundRectGradient(
               var12, var19 - 2.0F, Math.max(4.0F, (float)var17 * var13), 4.0F, 2.0F, 0.0F, dev.uwuclient.er.v.lerp(var15.color, -1, 0.15F), var15.color
            );
            var1.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var16 + "/" + var15.size(),
               var25,
               var19 + 0.3F,
               8.8F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var1.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               percent(var17),
               var24,
               var19 + 0.3F,
               9.6F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var23 += var22;
         }

         B0.m36();
         return var23 + 8.0F;
      }
   }

   private void odds(w var1, float var2, float var3, float var4, o.l var5, float var6) {
      var1.line(var2 + 16.0F, var3, var2 + var4 - 16.0F, var3, 1.0F, 318767103);
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         "Landing odds",
         var2 + 18.0F,
         var3 + 18.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      int var7 = B0.m49();
      float var8 = (var4 - 32.0F) / ODDS.length;
      float var9 = var3 + 52.0F;
      float var10 = 16.0F;
      B0.m35();

      for (int var11 = 0; var11 < ODDS.length; var11++) {
         int var12 = ODDS[var11];
         float var13 = (float)B0.m111(var5, this.picks, var12);
         float var14 = this.spring("odds:" + var11).target(var13).update(t.MENU.dt(var6));
         float var15 = var2 + 16.0F + var8 * (var11 + 0.5F);
         var1.ring(var15, var9, var10, 3.0F, 352321535);
         if (var14 > 0.002F) {
            var1.arc(
               var15,
               var9,
               var10,
               3.0F,
               -90.0F,
               360.0F * Math.min(1.0F, var14),
               dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var7, -1, 0.25F), -8523576, clamp((var13 - 0.5F) * 2.0F))
            );
         }

         int var16 = var13 >= 0.9995F ? 100 : Math.min(99, Math.round(var13 * 100.0F));
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var16 + "%",
            var15,
            var9 + 0.3F,
            9.4F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var12 + " /rtp",
            var15,
            var9 + var10 + 11.0F,
            8.6F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      B0.m36();
   }

   private static String percent(double var0) {
      double var2 = var0 * 100.0;
      if (var2 >= 99.95) {
         return "100%";
      } else {
         return var2 < 9.95 ? String.format(Locale.ROOT, "%.1f%%", var2) : Math.round(var2) + "%";
      }
   }

   private void tripState(w var1, c var2, float var3, float var4, float var5, float var6) {
      float var7 = var3 + var5 / 2.0F;
      float var8 = var4 + var6 / 2.0F - 20.0F;
      o.l var9 = var2.heading();
      int var10 = var9 != null ? var9.color : -3954945;
      var1.ring(var7, var8, 34.0F, 3.0F, dev.uwuclient.er.v.withAlpha(var10, 0.18F));
      if (var2.phase() == c.y.WAITING) {
         var1.arc(var7, var8, 34.0F, 3.0F, -90.0F, 360.0F * Math.max(0.03F, var2.waited()), var10);
      } else {
         var1.arc(var7, var8, 34.0F, 3.0F, t.reduced() ? -90.0F : this.clock * 300.0F % 360.0F, 80.0F, var10);
      }

      B0.m35();
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         Integer.toString(var2.jumps()),
         var7,
         var8 - 3.0F,
         22.0F,
         dev.uwuclient.e7.w.TEXT,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m36();
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM, "/rtp", var7, var8 + 15.0F, 9.6F, dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
      );
      p var11 = var2.seek();
      if (var11 != null) {
         long var19 = System.currentTimeMillis();
         List var20 = var11.names();
         B0.m35();
         String var15 = var20.size() == 1 ? B0.m50("Looking for " + (String)var20.getFirst()) : B0.m50("Looking for " + var20.size() + " players");
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var15, var7, var8 + 56.0F, 13.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.CENTER, dev.uwuclient.er.o.z.MIDDLE
         );
         Set var16 = var11.aimed(var19);
         String var17 = var16.size() == 1
            ? B0.m50("API: " + ((o.p)var16.iterator().next()).label())
            : B0.m50(var11.looked(var19) + " of " + var11.size() + " looked at");
         String var18 = var9 != null ? "  ·  /rtp " + var9.rtp : "";
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var17 + var18,
            var7,
            var8 + 74.0F,
            9.8F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      } else {
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            "On the way",
            var7,
            var8 + 56.0F,
            13.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         Set var12 = var2.targets();
         B0.m35();
         String var13 = var12.size() == 1 ? ((o.p)var12.iterator().next()).label() : "one of " + var12.size() + " goliaths";
         String var14 = var9 != null ? "  ·  /rtp " + var9.rtp : "";
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            B0.m50("Heading for " + var13) + var14,
            var7,
            var8 + 74.0F,
            9.8F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }
   }

   private void goCard(w var1, float var2, float var3, float var4, float var5, float var6) {
      B0.m33(var1, var2, var3, var4, var5, 16.0F, 0.4F, 0.0F);
      c var7 = y.GOLIATH_RTP;
      float var8 = 34.0F;
      float var9 = var3 + (var5 - var8) / 2.0F;
      if (var7.travelling()) {
         this.button(var1, "stop", var2 + 12.0F, var9, var4 - 24.0F, var8, "x", var7.seeking() ? "Stop search" : "Stop the trip", e.a.DANGER, true, var6);
      } else {
         boolean var10 = dev.uwuclient.o4.f.donut(class_310.method_1551());
         float var11 = 104.0F;
         if (this.mode == e.x.PLAYERS) {
            int var15 = y.GOLIATH_ATLAS.findPlayers.names().size();
            boolean var16 = this.findBlocked() == null;
            this.button(var1, var15 > 0 ? "clear-names" : "!clear-names", var2 + 12.0F, var9, var11, var8, "eraser", "Clear", e.a.SECONDARY, var15 > 0, var6);
            String var14 = !var10 ? "Join Donut SMP" : (var15 > 0 ? B0.m50("Find") + "  ·  " + var15 : "Find");
            this.button(
               var1,
               var16 ? "find" : "!find",
               var2 + 12.0F + var11 + 10.0F,
               var9,
               var4 - 24.0F - var11 - 10.0F,
               var8,
               "search",
               var14,
               e.a.PRIMARY,
               var16,
               var6
            );
         } else {
            boolean var12 = !this.picks.isEmpty();
            this.button(var1, var12 ? "clear" : "!clear", var2 + 12.0F, var9, var11, var8, "eraser", "Clear", e.a.SECONDARY, var12, var6);
            String var13 = !var10 ? "Join Donut SMP" : (var12 ? B0.m50("Go") + "  ·  " + this.picks.size() : "Go");
            this.button(
               var1,
               var12 && var10 ? "go" : "!go",
               var2 + 12.0F + var11 + 10.0F,
               var9,
               var4 - 24.0F - var11 - 10.0F,
               var8,
               "navigation",
               var13,
               e.a.PRIMARY,
               var12 && var10,
               var6
            );
         }
      }
   }

   private void button(
      w var1, String var2, float var3, float var4, float var5, float var6, String var7, String var8, e.a var9, boolean var10, float var11
   ) {
      this.hit(var2, var3, var4, var5, var6, var10);
      boolean var12 = this.f.hover(var2, var3, var4, var5, var6, var10 ? dev.uwuclient.e7.e.s.a.HAND : dev.uwuclient.e7.e.s.a.ARROW);
      float var13 = this.spring(var2).target(var12 && var10 ? 1.0F : 0.0F).update(t.HOVER.dt(var11));
      float var14 = var12 && var10 && this.pointerDown ? 1.0F : 0.0F;
      int var15 = B0.m49();
      var1.push();
      var1.scaleAround(1.0F + 0.012F * var13 - 0.025F * var14, var3 + var5 / 2.0F, var4 + var6 / 2.0F);
      int var16;
      if (!var10) {
         var1.roundRect(var3, var4, var5, var6, var6 / 2.0F, 218103807);
         var1.roundRectOutline(var3, var4, var5, var6, var6 / 2.0F, 1.0F, 318767103);
         var16 = dev.uwuclient.e7.w.TEXT_3;
      } else if (var9 == e.a.PRIMARY) {
         var1.glow(var3, var4, var5, var6, var6 / 2.0F, 14.0F, dev.uwuclient.er.v.withAlpha(var15, 0.22F + 0.18F * var13));
         var1.roundRectGradient(
            var3,
            var4,
            var5,
            var6,
            var6 / 2.0F,
            0.0F,
            dev.uwuclient.er.v.lerp(var15, -1, 0.1F + 0.1F * var13),
            dev.uwuclient.er.v.lerp(var15, -15069389, 0.25F)
         );
         var1.roundRectCorners(var3, var4, var5, var6, var6 / 2.0F, 788529151, 352321535, 16777215, 16777215);
         var16 = -1;
      } else if (var9 == e.a.DANGER) {
         var1.roundRect(var3, var4, var5, var6, var6 / 2.0F, dev.uwuclient.er.v.withAlpha(-34122, 0.16F + 0.1F * var13));
         var1.roundRectOutline(var3, var4, var5, var6, var6 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(-34122, 0.45F + 0.2F * var13));
         var16 = dev.uwuclient.er.v.lerp(-34122, -1, 0.45F);
      } else {
         var1.roundRect(var3, var4, var5, var6, var6 / 2.0F, dev.uwuclient.er.v.lerp(352321535, 620756991, var13));
         var1.roundRectOutline(var3, var4, var5, var6, var6 / 2.0F, 1.0F, dev.uwuclient.er.v.lerp(452984831, 788529151, var13));
         var16 = dev.uwuclient.e7.w.TEXT;
      }

      float var17 = var6 >= 32.0F ? 11.5F : 10.5F;
      float var18 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var8, var17);
      float var19 = var7 != null ? var17 + 6.0F : 0.0F;
      float var20 = var3 + var5 / 2.0F - (var18 + var19) / 2.0F;
      if (var7 != null) {
         var1.icon(var7, var20 + var17 / 2.0F, var4 + var6 / 2.0F, var17, var16);
      }

      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD, var8, var20 + var19, var4 + var6 / 2.0F + 0.3F, var17, var16, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
      );
      var1.pop();
   }

   private void hint(w var1, float var2, float var3) {
      String var4 = this.tab == e.v.ATLAS
         ? "Click a goliath to see who is on it  ·  Tab for RTP  ·  Esc to close"
         : (
            this.mode == e.x.PLAYERS
               ? (
                  y.GOLIATH_RTP.travelling()
                     ? "Stop to change players or regions  ·  Esc to close"
                     : "Type a name and press Enter  ·  Click the map to choose regions  ·  Esc to close"
               )
               : "Click or drag to pick  ·  Enter to go  ·  Esc to close"
         );
      float var5 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var4, 10.5F) + 32.0F;
      float var6 = var3 - 24.0F - 26.0F;
      float var7 = this.cardX + (this.cardW + 16.0F + 332.0F) / 2.0F;
      var1.shadow(var7 - var5 / 2.0F, var6, var5, 26.0F, 13.0F, 14.0F, 0.0F, 0.0F, 2.0F, 1140850688);
      var1.glass(var7 - var5 / 2.0F, var6, var5, 26.0F, 13.0F, dev.uwuclient.e7.w.GLASS_TINT);
      var1.roundRectOutline(var7 - var5 / 2.0F, var6, var5, 26.0F, 13.0F, 1.0F, 520093695);
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var4,
         var7,
         var6 + 13.0F + 0.3F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void tooltip(w var1, float var2, float var3) {
      o.p var4 = this.hovered;
      if (var4 != null && (!this.painting || this.tab != e.v.RTP || devHover != null)) {
         k.e var5 = k.snapshot();
         String var6;
         if (this.tab == e.v.RTP && this.mode == e.x.PLAYERS) {
            p var12 = this.seeking;
            p var14 = this.strikes;
            long var16 = var14 != null ? var14.lookedAgo(var4, this.nowMs) : -1L;
            var6 = !var4.region().hasRtp()
               ? B0.m50("No /rtp goes to Europe")
               : (
                  var12 != null && var12.aimed(this.nowMs).contains(var4)
                     ? B0.m50("Donut SMP's API puts them here")
                     : (
                        var16 >= 60000L
                           ? B0.m50("Struck off " + var16 / 60000L + " min ago · nobody found there")
                           : (
                              var16 >= 0L
                                 ? B0.m50("Struck off just now · nobody found there")
                                 : (
                                    var12 != null
                                       ? B0.m50("Not looked at yet")
                                       : B0.m50(
                                          this.searched.contains(var4.region())
                                             ? "In the search · click to leave its region out"
                                             : "Click to add its region to the search"
                                       )
                                 )
                           )
                     )
               );
         } else if (this.tab == e.v.RTP) {
            var6 = !var4.region().hasRtp()
               ? B0.m50("No /rtp goes to Europe")
               : (this.picks.contains(var4) ? B0.m50("Picked · click to take it off") : B0.m50("Click to pick"));
         } else {
            List<k.t> var7 = var5.on(var4);
            int var8 = (int)var7.stream().filter(var0 -> var0.role() == l.r.STAFF).count();
            int var9 = (int)var7.stream().filter(var0 -> var0.role() == l.r.MEDIA).count();
            var6 = var7.isEmpty() ? B0.m50("No known staff or media") : B0.m50(var8 + " staff · " + var9 + " media");
         }

         B0.m35();
         float var13 = Math.max(var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var4.label(), 11.5F), var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var6, 9.2F))
            + 22.0F
            + 12.0F;
         float var15 = 40.0F;
         float var17 = Math.min(this.mouseX + 16.0F, var2 - var13 - 8.0F);
         float var10 = Math.min(this.mouseY + 14.0F, var3 - var15 - 8.0F);
         if (devHover != null) {
            float[] var11 = this.rect(this.tiles.get(var4));
            var17 = Math.min(var11[0] + var11[2] + 8.0F, var2 - var13 - 8.0F);
            var10 = var11[1];
         }

         var1.shadow(var17, var10, var13, var15, 11.0F, 14.0F, 0.0F, 0.0F, 3.0F, 1426063360);
         var1.glass(var17, var10, var13, var15, 11.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var1.roundRectOutline(var17, var10, var13, var15, 11.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var4.region().color, 0.5F));
         var1.roundRect(var17 + 11.0F, var10 + 13.0F, 7.0F, 7.0F, 2.2F, var4.region().color);
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var4.label(),
            var17 + 23.0F,
            var10 + 16.5F,
            11.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var6,
            var17 + 12.0F,
            var10 + 30.0F,
            9.2F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }
   }

   private void toast(w var1, float var2, float var3) {
      float var4 = this.toastShown.target(this.toast != null && this.clock - this.toastAt < 2.6F ? 1.0F : 0.0F).update(t.MENU.dt(var3));
      if (!(var4 < 0.004F) && this.toast != null) {
         float var5 = s.EMPHASIZED.apply(clamp(var4));
         float var6 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, this.toast, 11.0F) + 44.0F;
         float var7 = 30.0F;
         float var8 = var2 / 2.0F - var6 / 2.0F;
         float var9 = 28.0F - 10.0F * (1.0F - var5);
         int var10 = this.toastGood ? -8523576 : -34122;
         var1.pushAlpha(var5);
         var1.shadow(var8, var9, var6, var7, var7 / 2.0F, 16.0F, 0.0F, 0.0F, 3.0F, 1426063360);
         var1.glass(var8, var9, var6, var7, var7 / 2.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var1.roundRectOutline(var8, var9, var6, var7, var7 / 2.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var10, 0.5F));
         var1.icon(this.toastGood ? "check" : "circle-alert", var8 + 17.0F, var9 + var7 / 2.0F, 11.0F, var10);
         var1.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            this.toast,
            var8 + 29.0F,
            var9 + var7 / 2.0F + 0.3F,
            11.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var1.popAlpha();
      }
   }

   private void say(String var1, boolean var2) {
      this.toast = var1;
      this.toastGood = var2;
      this.toastAt = this.clock;
      B0.m37(var2 ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.DENY);
   }

   private void hit(String var1, float var2, float var3, float var4, float var5, boolean var6) {
      this.hits.put(var1, new float[]{var2, var3, var4, var5, var6 ? 1.0F : 0.0F});
   }

   private dev.uwuclient.ex.z spring(String var1) {
      return this.hovers.computeIfAbsent(var1, var0 -> dev.uwuclient.ex.z.smooth(0.0F));
   }

   private static void arrow(w var0, float var1, float var2, float var3, float var4, int var5) {
      var0.push();
      var0.translate(var1, var2);
      var0.rotate(var3);
      var0.scale(var4);
      float var6 = -5.2F;
      float var7 = 4.0F;
      float var8 = 3.9F;
      float var9 = 1.7F;
      var0.triangle(0.0F, var6, -var8, var7, 0.0F, var9, var5);
      var0.triangle(0.0F, var6, 0.0F, var9, var8, var7, var5);
      float var10 = 1.1F;
      var0.line(0.0F, var6, -var8, var7, var10, var5);
      var0.line(-var8, var7, 0.0F, var9, var10, var5);
      var0.line(0.0F, var9, var8, var7, var10, var5);
      var0.line(var8, var7, 0.0F, var6, var10, var5);
      var0.pop();
   }

   private static int personColor(k.t var0) {
      return soft(var0.color() != 0 ? var0.color() : l.color(var0.role(), var0.rank()));
   }

   private static int soft(int var0) {
      return dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.lerp(var0 | 0xFF000000, -1, 0.2F), B0.m32(-3954945), 0.14F);
   }

   private static String coordinate(int var0) {
      return var0 == 0 ? "0" : (var0 < 0 ? "−" : "") + Math.abs(var0) / 1000 + "k";
   }

   private static String signed(int var0) {
      return (var0 < 0 ? "−" : "") + thousands(Math.abs(var0));
   }

   private static String thousands(int var0) {
      String var1 = Integer.toString(var0);
      StringBuilder var2 = new StringBuilder();

      for (int var3 = 0; var3 < var1.length(); var3++) {
         if (var3 > 0 && (var1.length() - var3) % 3 == 0) {
            var2.append(' ');
         }

         var2.append(var1.charAt(var3));
      }

      return var2.toString();
   }

   private static String ago(long var0) {
      if (var0 < 5L) {
         return "just now";
      } else {
         return var0 < 60L ? var0 + " s ago" : var0 / 60L + " min ago";
      }
   }

   private static float clamp(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      this.pointerDown = true;
      if (!this.closing && var1.method_74245() == 0) {
         dev.uwuclient.er.t var3 = dev.uwuclient.er.t.get();
         float var4 = var3.fromGui(var1.comp_4798());
         float var5 = var3.fromGui(var1.comp_4799());
         if (this.playersShown()) {
            if (this.nameField.mouseDown(var4, var5)) {
               return true;
            }
         } else {
            this.nameField.blur();
         }

         String var6 = this.hitAt(var4, var5);
         if (var6 != null) {
            this.act(var6);
            return true;
         } else {
            o.p var7 = this.goliathAt(var4, var5);
            if (var7 == null) {
               return true;
            } else {
               e.m var8 = this.tiles.get(var7);
               if (this.tab == e.v.ATLAS) {
                  this.selected = var7.equals(this.selected) ? null : var7;
                  var8.bump.impulse(4.0F);
                  B0.m37(dev.uwuclient.or.h.SELECT);
               } else if (!var7.region().hasRtp()) {
                  this.say(B0.m50("No /rtp goes to Europe"), false);
               } else if (this.mode == e.x.PLAYERS) {
                  this.toggleSearch(var7.region());
               } else {
                  this.painting = true;
                  this.paintTo = !this.picks.contains(var7);
                  this.paint(var7);
               }

               return true;
            }
         }
      } else {
         return true;
      }
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      if (this.playersShown()) {
         dev.uwuclient.er.t var6 = dev.uwuclient.er.t.get();
         this.nameField.mouseDrag(var6.fromGui(var1.comp_4798()), var6.fromGui(var1.comp_4799()));
      }

      if (this.painting) {
         dev.uwuclient.er.t var8 = dev.uwuclient.er.t.get();
         o.p var7 = this.goliathAt(var8.fromGui(var1.comp_4798()), var8.fromGui(var1.comp_4799()));
         if (var7 != null && var7.region().hasRtp() && this.picks.contains(var7) != this.paintTo) {
            this.paint(var7);
         }
      }

      return true;
   }

   public boolean method_25406(class_11909 var1) {
      this.pointerDown = false;
      this.painting = false;
      this.nameField.mouseUp();
      return true;
   }

   public boolean method_25404(class_11908 var1) {
      boolean var2 = this.typed.isBlank();
      if (this.playersShown()
         && (!var2 || !this.nameField.focused() || var1.comp_4795() != 257 && var1.comp_4795() != 335 && var1.comp_4795() != 256)
         && this.nameField.keyPressed(var1.comp_4795())) {
         return true;
      } else {
         if (this.nameField.focused() && var2) {
            this.nameField.blur();
         }

         switch (var1.comp_4795()) {
            case 256:
               this.method_25419();
               break;
            case 257:
            case 335:
               if (this.tab == e.v.RTP && this.mode == e.x.PLAYERS) {
                  this.act(this.findBlocked() == null ? "find" : "!find");
               } else if (this.tab == e.v.RTP) {
                  this.act(this.picks.isEmpty() ? "!go" : "go");
               }
               break;
            case 258:
               this.turnTo(this.tab == e.v.ATLAS ? e.v.RTP : e.v.ATLAS);
               break;
            case 259:
            case 261:
               if (this.tab == e.v.RTP && this.mode == e.x.GOLIATHS && !this.picks.isEmpty()) {
                  this.act("clear");
               }
         }

         return true;
      }
   }

   public boolean method_25400(class_11905 var1) {
      if (!this.closing && this.playersShown()) {
         int var2 = var1.comp_4793();
         if (!this.nameField.focused()) {
            if (Character.isISOControl(var2) || Character.isWhitespace(var2)) {
               return true;
            }

            this.nameField.focus();
         }

         this.nameField.charTyped(var2);
         return true;
      } else {
         return true;
      }
   }

   private String hitAt(float var1, float var2) {
      String var3 = null;

      for (Entry var5 : this.hits.entrySet()) {
         float[] var6 = (float[])var5.getValue();
         if (var1 >= var6[0] && var2 >= var6[1] && var1 < var6[0] + var6[2] && var2 < var6[1] + var6[3]) {
            String var7 = (String)var5.getKey();
            var3 = !(var6[4] > 0.0F) && !var7.startsWith("!") ? "!" + var7 : var7;
         }
      }

      return var3;
   }

   private void act(String var1) {
      if (var1.startsWith("!")) {
         B0.m37(dev.uwuclient.or.h.DENY);
         if (var1.startsWith("!go") && this.picks.isEmpty()) {
            this.say(B0.m50("Pick a goliath first"), false);
         }

         String var10 = var1.equals("!find") ? this.findBlocked() : null;
         if (var10 != null) {
            this.say(B0.m50(var10), false);
         }
      } else {
         c var2 = y.GOLIATH_RTP;
         String[] var3 = var1.split(":");
         String var4 = var3[0];
         switch (var4) {
            case "close":
               this.method_25419();
               break;
            case "tab":
               this.turnTo(e.v.valueOf(var3[1]));
               break;
            case "paste-key":
               this.pasteKey();
               break;
            case "stop":
               var2.setEnabled(false);
               B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
               break;
            case "clear":
               this.picks.clear();
               B0.m37(dev.uwuclient.or.h.CLICK);
               break;
            case "mode":
               this.turnTo(e.x.valueOf(var3[1]));
               break;
            case "add-name":
               this.addTyped();
               break;
            case "unfind":
               ArrayList var13 = new ArrayList<>(y.GOLIATH_ATLAS.findPlayers.names());
               int var15 = Integer.parseInt(var3[1]);
               if (var15 < var13.size()) {
                  var13.remove(var15);
                  y.GOLIATH_ATLAS.findPlayers.set(var13);
                  dev.uwuclient.e5.p.save();
                  B0.m92(dev.uwuclient.or.h.CLICK, 0.9F);
               }
               break;
            case "clear-names":
               y.GOLIATH_ATLAS.findPlayers.set(List.of());
               dev.uwuclient.e5.p.save();
               B0.m37(dev.uwuclient.or.h.CLICK);
               break;
            case "seekregion":
               this.toggleSearch(((o.l[])EnumValues.values(o.l.class))[Integer.parseInt(var3[1])]);
               break;
            case "forget-strikes":
               if (var2.forgetStrikes()) {
                  B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
               }
               break;
            case "find":
               String var12 = y.GOLIATH_ATLAS.startFind();
               if (var12 != null) {
                  this.say(B0.m50(var12), false);
                  return;
               }

               B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
               this.toGame = true;
               this.method_25419();
               break;
            case "go":
               this.go(this.picks);
               break;
            case "rtp-here":
               this.go(Set.of(goliath(var3)));
               break;
            case "unpick":
               this.picks.remove(goliath(var3));
               B0.m92(dev.uwuclient.or.h.CLICK, 0.9F);
               break;
            case "busy":
               List var11 = k.snapshot().busiest();
               int var14 = Integer.parseInt(var3[1]);
               if (var14 < var11.size()) {
                  this.selected = (o.p)var11.get(var14);
                  this.tiles.get(this.selected).bump.impulse(4.0F);
                  B0.m37(dev.uwuclient.or.h.SELECT);
               }
               break;
            case "region":
               o.l var6 = ((o.l[])EnumValues.values(o.l.class))[Integer.parseInt(var3[1])];
               if (this.tab != e.v.RTP) {
                  return;
               }

               if (!var6.hasRtp()) {
                  this.say(B0.m50("No /rtp goes to Europe"), false);
                  return;
               }

               if (this.mode == e.x.PLAYERS) {
                  this.toggleSearch(var6);
                  return;
               }

               boolean var7 = this.picked(var6) == var6.size();

               for (o.p var9 : o.all()) {
                  if (var9.region() == var6) {
                     if (var7) {
                        this.picks.remove(var9);
                     } else if (this.picks.add(var9)) {
                        this.tiles.get(var9).bump.impulse(2.5F);
                     }
                  }
               }

               B0.m37(var7 ? dev.uwuclient.or.h.TOGGLE_OFF : dev.uwuclient.or.h.TOGGLE_ON);
         }
      }
   }

   private static o.p goliath(String[] var0) {
      return new o.p(((o.l[])EnumValues.values(o.l.class))[Integer.parseInt(var0[1])], Integer.parseInt(var0[2]));
   }

   private void paint(o.p var1) {
      if (this.paintTo) {
         this.picks.add(var1);
         this.tiles.get(var1).bump.impulse(3.0F);
      } else {
         this.picks.remove(var1);
      }

      B0.m92(dev.uwuclient.or.h.SLIDER_TICK, this.paintTo ? 1.15F : 0.9F);
   }

   private void addTyped() {
      String var1 = this.typed.strip();
      if (!var1.isEmpty()) {
         if (!NAME.matcher(var1).matches()) {
            this.say(B0.m50("That is no Minecraft name"), false);
            this.nameField.focus();
         } else {
            ArrayList<String> var2 = new ArrayList<>(y.GOLIATH_ATLAS.findPlayers.names());
            if (var2.stream().anyMatch(var1::equalsIgnoreCase)) {
               this.say(B0.m50(var1 + " is on the list already"), false);
               this.typed = "";
               this.nameField.focus();
            } else if (var2.size() >= 20) {
               this.say(B0.m50("Twenty players at most"), false);
            } else {
               var2.add(var1);
               y.GOLIATH_ATLAS.findPlayers.set(var2);
               dev.uwuclient.e5.p.save();
               this.typed = "";
               this.nameField.focus();
               B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
            }
         }
      }
   }

   private p strikes() {
      if (this.seeking != null) {
         return this.seeking;
      } else {
         p var1 = y.GOLIATH_RTP.lastSeek();
         return var1 != null && var1.samePlayers(y.GOLIATH_ATLAS.findPlayers.names()) ? var1 : null;
      }
   }

   static void crossBadge(w var0, float var1, float var2, float var3, float var4) {
      var0.pushAlpha(var4);
      var0.circle(var1, var2, var3, dev.uwuclient.er.v.withAlpha(B0.m32(-15593954), 0.92F));
      var0.ring(var1, var2, var3 - 0.45F, 0.9F, dev.uwuclient.er.v.withAlpha(-34122, 0.75F));
      float var5 = var3 * 0.38F;
      float var6 = Math.max(1.05F, var3 * 0.25F);
      int var7 = dev.uwuclient.er.v.lerp(-34122, -1, 0.7F);
      var0.line(var1 - var5, var2 - var5, var1 + var5, var2 + var5, var6, var7);
      var0.line(var1 - var5, var2 + var5, var1 + var5, var2 - var5, var6, var7);
      var0.popAlpha();
   }

   private void toggleSearch(o.l var1) {
      if (this.seeking != null) {
         this.say(B0.m50("Stop the search to change its regions"), false);
      } else {
         dev.uwuclient.eb.k.v var2 = y.GOLIATH_ATLAS.findRegionSetting(var1);
         if (var2 == null) {
            this.say(B0.m50("No /rtp goes to Europe"), false);
         } else {
            boolean var3 = !var2.enabled();
            var2.set(var3);
            dev.uwuclient.e5.p.save();
            if (var3) {
               for (e.m var5 : this.tiles.values()) {
                  if (var5.goliath.region() == var1) {
                     var5.bump.impulse(2.5F);
                  }
               }
            }

            B0.m37(var3 ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
         }
      }
   }

   private String findBlocked() {
      h var1 = y.GOLIATH_ATLAS;
      if (var1.findPlayers.names().isEmpty()) {
         return "Add the players to find first";
      } else if (var1.findRegions().isEmpty()) {
         return "Choose a region first";
      } else {
         return !dev.uwuclient.o4.f.donut(class_310.method_1551()) ? "Join Donut SMP first" : null;
      }
   }

   private void go(Set<o.p> var1) {
      class_310 var2 = class_310.method_1551();
      if (!dev.uwuclient.o4.f.donut(var2)) {
         this.say(B0.m50("Goliath RTP works on Donut SMP"), false);
      } else {
         o.p var3 = c.here(var2);
         if (var1.size() == 1 && var1.contains(var3)) {
            this.say(B0.m50("You're already on it"), false);
         } else {
            y.GOLIATH_RTP.travelTo(var1);
            B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
            this.toGame = true;
            this.method_25419();
         }
      }
   }

   private void pasteKey() {
      String var1 = class_310.method_1551().field_1774.method_1460();
      if (!z.looksLikeKey(var1)) {
         this.say(B0.m50("The clipboard holds no API key"), false);
      } else {
         y.GOLIATH_ATLAS.apiKey.set(var1.strip());
         dev.uwuclient.e5.p.save();
         this.say(B0.m50("API key saved"), true);
      }
   }

   static void dev(String[] var0) {
      String var1 = var0.length > 1 ? var0[1] : "";
      switch (var1) {
         case "open":
            open(var0.length > 2 && var0[2].equalsIgnoreCase("rtp") ? e.v.RTP : e.v.ATLAS, false);
            break;
         default:
            e var4 = current;
            if (var4 == null) {
               return;
            }

            switch (var1) {
               case "close":
                  var4.method_25419();
                  break;
               case "tab":
                  var4.turnTo(var0.length > 2 && var0[2].equalsIgnoreCase("rtp") ? e.v.RTP : e.v.ATLAS);
                  break;
               case "select":
                  var4.selected = var0.length > 2 ? o.parse(var0[2]) : null;
                  break;
               case "hover":
                  devHover = var0.length > 2 ? o.parse(var0[2]) : null;
                  break;
               case "pick":
                  for (String var10 : var0[2].split(",")) {
                     o.p var11 = o.parse(var10.trim());
                     if (var11 != null && var11.region().hasRtp()) {
                        var4.picks.add(var11);
                     }
                  }
                  break;
               case "region":
                  var4.act("region:" + o.l.valueOf(var0[2]).ordinal());
                  break;
               case "focus":
                  devFocus = var0.length > 2 && !var0[2].equals("off") ? o.l.valueOf(var0[2]) : null;
                  break;
               case "clear":
                  var4.picks.clear();
                  break;
               case "go":
                  var4.act("go");
                  break;
               case "mode":
                  var4.turnTo(var0.length > 2 && var0[2].equalsIgnoreCase("players") ? e.x.PLAYERS : e.x.GOLIATHS);
                  break;
               case "type":
                  var4.typed = var0.length > 2 ? var0[2] : "";
                  var4.addTyped();
                  break;
               case "typing":
                  var4.typed = var0.length > 2 ? var0[2] : "";
                  var4.nameField.focus();
                  break;
               case "unfind":
                  var4.act("unfind:" + (var0.length > 2 ? var0[2] : "0"));
                  break;
               case "seekregion":
                  var4.toggleSearch(o.l.valueOf(var0[2]));
                  break;
               case "findnow":
                  var4.act(var4.findBlocked() == null ? "find" : "!find");
                  break;
               case "forget":
                  var4.act("forget-strikes");
            }
      }
   }

   static String state() {
      e var0 = current;
      return var0 == null
         ? "closed"
         : String.format(
            Locale.ROOT,
            "open on %s (panel %s, %s), grid %.0f at %.0f,%.0f (square %.1f), hovered %s, selected %s, %d picked; to find %s in %s, typed '%s'",
            var0.tab,
            var0.shownTab,
            var0.mode,
            var0.gs,
            var0.gx,
            var0.gy,
            var0.sq,
            var0.hovered,
            var0.selected,
            var0.picks.size(),
            y.GOLIATH_ATLAS.findPlayers.names(),
            y.GOLIATH_ATLAS.findRegions(),
            var0.typed
         );
   }

   private static enum a {
      PRIMARY,
      SECONDARY,
      DANGER;
   }

   private static final class m {
      final o.p goliath;
      final int[] cells;
      final dev.uwuclient.ex.z hover = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z pick = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z select = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z bump = new dev.uwuclient.ex.z(0.0F, 260.0F, 15.0F);
      final dev.uwuclient.ex.z search = dev.uwuclient.ex.z.smooth(0.0F);
      final dev.uwuclient.ex.z cross = dev.uwuclient.ex.z.smooth(0.0F);
      float struck;
      float delay;
      float age;

      m(o.p var1) {
         this.goliath = var1;
         this.cells = var1.cells();
      }
   }

   public static enum v {
      ATLAS("Atlas", "users"),
      RTP("RTP", "navigation");

      final String title;
      final String icon;

      private v(String var3, String var4) {
         this.title = var3;
         this.icon = var4;
      }
   }

   private static enum x {
      GOLIATHS("Goliaths", "castle"),
      PLAYERS("Players", "user-search");

      final String title;
      final String icon;

      private x(String var3, String var4) {
         this.title = var3;
         this.icon = var4;
      }
   }
}
