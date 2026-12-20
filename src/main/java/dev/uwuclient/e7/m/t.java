package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.ox.o;
import java.util.Locale;

public final class t {
   public static final float HEIGHT = 74.0F;
   private static final float FIELD_W = 216.0F;
   private static final float FIELD_H = 112.0F;
   private static final float STRIP_W = 16.0F;
   private static final float GAP = 14.0F;
   private static final t.b[] SWATCHES = new t.b[]{
      new t.b("Lilac", -4944641),
      new t.b("Rose", -28744),
      new t.b("Crimson", -50340),
      new t.b("Sunset", -24742),
      new t.b("Gold", -11930),
      new t.b("Mint", -9444427),
      new t.b("Aqua", -11544344),
      new t.b("Ocean", -11563521)
   };
   private static final int ORIGINAL = 0;
   private static final int ACCENT = 1;
   private static final int FIRST_SWATCH = 2;
   private static final int OWN = 2 + SWATCHES.length;
   private static final int ORBS = OWN + 1;
   private static final int[] HUES = new int[]{-65536, -256, -16711936, -16711681, -16776961, -65281, -65536};
   private final dev.uwuclient.ox.c module;
   private final dev.uwuclient.ex.z[] hover = new dev.uwuclient.ex.z[ORBS];
   private final dev.uwuclient.ex.z[] chosen = new dev.uwuclient.ex.z[ORBS];
   private final dev.uwuclient.ex.z open = dev.uwuclient.ex.z.smooth(0.0F);
   private final o tint = new o();
   private boolean expanded;
   private boolean started;
   private int dragging;
   private float hue;
   private float sat;
   private float val;
   private float time;
   private int lastColor;
   private int lastStyle = -1;
   private float rowX;
   private float rowY;
   private float slot;
   private float fieldX;
   private float fieldY;
   private float hueX;

   public t(dev.uwuclient.ox.c var1) {
      this.module = var1;

      for (int var2 = 0; var2 < ORBS; var2++) {
         this.hover[var2] = dev.uwuclient.ex.z.smooth(0.0F);
         this.chosen[var2] = dev.uwuclient.ex.z.snappy(var2 == this.selected() ? 1.0F : 0.0F);
      }

      this.syncFromSetting();
   }

   public float extraHeight() {
      return 138.0F * this.open.value();
   }

   public String label() {
      int var1 = this.selected();
      if (var1 == 0) {
         return "Original";
      } else if (var1 == 1) {
         return "Accent";
      } else {
         return var1 < OWN ? SWATCHES[var1 - 2].name : String.format(Locale.ROOT, "#%06X", this.module.current().own().get() & 16777215);
      }
   }

   public int shown() {
      dev.uwuclient.ox.c.m var1 = this.module.current();
      return var1.original() ? v.accent(this.module.style.index()) : 0xFF000000 | var1.colour();
   }

   private int selected() {
      dev.uwuclient.ox.c.m var1 = this.module.current();
      if (var1.mode().is("Original")) {
         return 0;
      } else if (var1.mode().is("Accent")) {
         return 1;
      } else {
         int var2 = var1.own().get() | 0xFF000000;

         for (int var3 = 0; var3 < SWATCHES.length; var3++) {
            if (SWATCHES[var3].color == var2) {
               return 2 + var3;
            }
         }

         return OWN;
      }
   }

   private boolean fieldShown() {
      return this.expanded && this.module.current().mode().is("Custom");
   }

   private void syncFromSetting() {
      int var1 = this.module.current().own().get();
      float[] var2 = q.rgbToHsv(var1);
      if (var2[1] > 0.001F && var2[2] > 0.001F) {
         this.hue = var2[0];
      }

      this.sat = var2[1];
      this.val = var2[2];
      this.lastColor = var1;
      this.lastStyle = this.module.style.index();
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      if (this.module.current().own().get() != this.lastColor || this.module.style.index() != this.lastStyle) {
         this.syncFromSetting();
      }

      dev.uwuclient.er.w var6 = var1.canvas;
      int var7 = this.selected();
      int var8 = this.module.style.index();
      this.rowX = var2;
      this.rowY = var3;
      this.slot = var4 / ORBS;
      float var9 = Math.min(15.0F, this.slot * 0.3F);
      float var10 = var3 + 6.0F + var9;

      for (int var11 = 0; var11 < ORBS; var11++) {
         float var12 = var2 + this.slot * (var11 + 0.5F);
         boolean var13 = var5 && var1.hover(this.hover[var11], var12 - this.slot / 2.0F, var3, this.slot, 66.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var14 = this.hover[var11].target(var13 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         float var15 = this.chosen[var11].target(var11 == var7 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.TOGGLE.dt(var1.dt));
         float var16 = 1.6F * var14;
         float var17 = var9 * (1.0F + 0.07F * var14);
         if (var11 == 0) {
            e.orb(var6, var12, var10 - var16, var17, v.accent(var8), var14, var15);
         } else if (var11 == 1) {
            e.orb(var6, var12, var10 - var16, var17, B0.m49(), var14, var15);
         } else if (var11 < OWN) {
            e.orb(var6, var12, var10 - var16, var17, SWATCHES[var11 - 2].color, var14, var15);
         } else {
            this.own(var6, var12, var10 - var16, var17, var14, var15, var7 == OWN);
         }

         String var18 = var11 == 0 ? "Original" : (var11 == 1 ? "Accent" : (var11 < OWN ? SWATCHES[var11 - 2].name : "Custom"));
         int var19 = dev.uwuclient.er.v.lerp(
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT_2, var14), dev.uwuclient.e7.w.TEXT, var15
         );
         var6.text(
            var15 > 0.5F ? dev.uwuclient.er.o.y.SEMIBOLD : dev.uwuclient.er.o.y.MEDIUM,
            var18,
            var12,
            var10 + var9 + 15.0F,
            10.5F,
            var19,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      this.renderField(var1, var2, var3 + 74.0F, var4);
   }

   private void own(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      var1.softCircle(var2, var3 + var4 * 0.45F, var4 * 0.75F, var4 * 0.9F, dev.uwuclient.er.v.withAlpha(-16777216, 0.35F));
      float var8 = Math.max(3.0F, var4 * 0.28F);
      float var9 = var4 - var8 / 2.0F;

      for (int var10 = 0; var10 < 12; var10++) {
         int var11 = q.hsvToRgb(var10 / 12.0F, 0.72F, 1.0F);
         int var12 = q.hsvToRgb((var10 + 1) / 12.0F, 0.72F, 1.0F);
         var1.arc(var2, var3, var9, var8, -90 + var10 * 30 - 0.6F, 31.2F, var11, var12, false);
      }

      float var13 = var4 - var8 - 1.5F;
      if (var7) {
         int var14 = this.module.current().own().get() | 0xFF000000;
         var1.circleRadial(var2, var3, var13, dev.uwuclient.er.v.shade(var14, 0.16F), dev.uwuclient.er.v.shade(var14, -0.22F));
      } else {
         var1.circle(var2, var3, var13, B0.m32(-15593950));
         var1.icon(
            this.fieldShown() ? "chevron-up" : "plus",
            var2,
            var3,
            var13 * 1.15F,
            dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var5)
         );
      }

      e.selection(var1, var2, var3, var4, var6);
   }

   private void renderField(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4) {
      float var5 = this.open.target(this.fieldShown() ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.PANEL.dt(var1.dt));
      float var6 = this.started ? 1.0F - (float)Math.exp(-Math.min(var1.dt, 0.1F) * 12.0F) : 1.0F;
      this.started = true;
      this.tint.followPicture(this.module, ((dev.uwuclient.ox.y[])EnumValues.values(dev.uwuclient.ox.y.class))[this.module.style.index()], var6);
      this.time = this.time + dev.uwuclient.ex.t.HOVER.dt(Math.min(var1.dt, 0.1F)) * 0.42F * this.module.speed.floatValue();
      if (!(var5 <= 0.01F)) {
         dev.uwuclient.er.w var7 = var1.canvas;
         var7.pushAlpha(Math.min(1.0F, var5 * 1.4F));
         this.fieldX = var2;
         this.fieldY = var3 + 6.0F;
         this.hueX = this.fieldX + 216.0F + 14.0F;
         int var8 = q.hsvToRgb(this.hue, 1.0F, 1.0F);
         var7.roundRectCorners(this.fieldX, this.fieldY, 216.0F, 112.0F, 12.0F, -1, var8, -16777216, -16777216);
         var7.roundRectOutline(this.fieldX, this.fieldY, 216.0F, 112.0F, 12.0F, 1.0F, 536870911);
         e.handle(var7, this.fieldX + this.sat * 216.0F, this.fieldY + (1.0F - this.val) * 112.0F, 8.0F, this.module.current().own().get());
         var7.pushClip(this.hueX, this.fieldY, 16.0F, 112.0F, 8.0F);
         float var9 = 18.666666F;

         for (int var10 = 0; var10 < 6; var10++) {
            var7.roundRectCorners(this.hueX, this.fieldY + var10 * var9, 16.0F, var9 + 0.5F, 0.0F, HUES[var10], HUES[var10], HUES[var10 + 1], HUES[var10 + 1]);
         }

         var7.popClip();
         e.handle(var7, this.hueX + 8.0F, this.fieldY + this.hue * 112.0F, 7.0F, var8);
         float var15 = this.hueX + 16.0F + 28.0F;
         float var11 = Math.max(0.0F, var2 + var4 - var15);
         if (var11 > 60.0F) {
            var7.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               "YOUR SKY",
               var15,
               this.fieldY + 6.0F,
               9.5F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE,
               0.12F
            );
            float var12 = this.fieldY + 18.0F;
            float var13 = 62.0F;
            var7.pushClip(var15, var12, var11, var13, 10.0F);
            v.paint(var7, this.module.style.index(), var15, var12, var11, var13, this.time, this.tint);
            var7.popClip();
            var7.roundRectOutline(var15, var12, var11, var13, 10.0F, 1.0F, 536870911);
            int var14 = this.module.current().own().get() | 0xFF000000;
            var7.circle(var15 + 6.0F, this.fieldY + 112.0F - 14.0F, 6.0F, var14);
            var7.ring(var15 + 6.0F, this.fieldY + 112.0F - 14.0F, 6.0F, 1.0F, 822083583);
            var7.text(
               dev.uwuclient.er.o.y.SEMIBOLD,
               String.format(Locale.ROOT, "#%06X", var14 & 16777215),
               var15 + 18.0F,
               this.fieldY + 112.0F - 14.0F,
               12.5F,
               dev.uwuclient.e7.w.TEXT,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE,
               0.02F
            );
         }

         var7.popAlpha();
      }
   }

   public boolean mouseDown(float var1, float var2) {
      dev.uwuclient.ox.c.m var3 = this.module.current();
      if (var2 >= this.rowY && var2 < this.rowY + 74.0F - 8.0F && var1 >= this.rowX && var1 < this.rowX + this.slot * ORBS) {
         int var4 = (int)((var1 - this.rowX) / this.slot);
         if (var4 == 0 || var4 == 1) {
            String var6 = var4 == 0 ? "Original" : "Accent";
            if (!var3.mode().is(var6)) {
               var3.mode().set(var6);
               B0.m37(dev.uwuclient.or.h.SELECT);
            }

            this.expanded = false;
         } else if (var4 < OWN) {
            int var5 = SWATCHES[var4 - 2].color;
            if (!var3.mode().is("Custom") || (var3.own().get() | 0xFF000000) != var5) {
               var3.mode().set("Custom");
               var3.own().set(var5);
               this.syncFromSetting();
               B0.m37(dev.uwuclient.or.h.SELECT);
            }
         } else if (!var3.mode().is("Custom")) {
            var3.mode().set("Custom");
            this.expanded = true;
            B0.m37(dev.uwuclient.or.h.EXPAND);
         } else {
            this.expanded = !this.expanded;
            B0.m37(this.expanded ? dev.uwuclient.or.h.EXPAND : dev.uwuclient.or.h.COLLAPSE);
         }

         return true;
      } else if (this.fieldShown() && !(this.open.value() < 0.5F)) {
         if (inside(var1, var2, this.fieldX, this.fieldY, 216.0F, 112.0F)) {
            this.dragging = 1;
         } else {
            if (!inside(var1, var2, this.hueX - 4.0F, this.fieldY, 24.0F, 112.0F)) {
               return false;
            }

            this.dragging = 2;
         }

         this.mouseDrag(var1, var2);
         return true;
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.dragging == 1) {
         this.sat = clamp01((var1 - this.fieldX) / 216.0F);
         this.val = 1.0F - clamp01((var2 - this.fieldY) / 112.0F);
      } else {
         if (this.dragging != 2) {
            return;
         }

         this.hue = clamp01((var2 - this.fieldY) / 112.0F);
      }

      this.module.current().own().set(q.hsvToRgb(this.hue, this.sat, this.val));
      this.lastColor = this.module.current().own().get();
   }

   public void mouseUp() {
      this.dragging = 0;
   }

   private static boolean inside(float var0, float var1, float var2, float var3, float var4, float var5) {
      return var0 >= var2 && var1 >= var3 && var0 <= var2 + var4 && var1 <= var3 + var5;
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private record b(String name, int color) {
   }
}
