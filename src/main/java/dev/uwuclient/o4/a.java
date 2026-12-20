package dev.uwuclient.o4;

import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class a {
   private static final float HEAD = 58.0F;
   private static final float CHIP_H = 32.0F;
   private static final float GAP = 8.0F;
   private static final float LINE_GAP = 14.0F;
   private static final float LINE_H = 50.0F;
   private static final float BUTTON_H = 32.0F;
   public static final float HEIGHT = 198.0F;
   private static final long SAY_MS = 4500L;
   private static final long RESULT_MS = 120000L;
   private static final int MINT = -8523576;
   private static final int ROSE = -34122;
   private final h atlas;
   private final List<o.l> regions = p.searchable();
   private final dev.uwuclient.ex.z[] hovers;
   private final dev.uwuclient.ex.z[] chosen;
   private final float[][] chips;
   private final dev.uwuclient.ex.z buttonHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final Object buttonKey = new Object();
   private float bx;
   private float by;
   private float bw;
   private float bh;
   private boolean interactive;
   private String said;
   private long saidAt;
   private static a last;

   public a(h var1) {
      this.atlas = var1;
      int var2 = this.regions.size();
      this.hovers = new dev.uwuclient.ex.z[var2];
      this.chosen = new dev.uwuclient.ex.z[var2];
      this.chips = new float[var2][4];

      for (int var3 = 0; var3 < var2; var3++) {
         this.hovers[var3] = dev.uwuclient.ex.z.smooth(0.0F);
         this.chosen[var3] = dev.uwuclient.ex.z.smooth(this.on(var3) ? 1.0F : 0.0F);
      }
   }

   private boolean on(int var1) {
      return var1 < this.atlas.findRegions.size() && this.atlas.findRegions.get(var1).enabled();
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.interactive = var5;
      last = this;
      w var6 = var1.canvas;
      float var7 = t.HOVER.dt(var1.dt);
      float var8 = var3 + 29.0F;
      int var9 = 0;

      for (int var10 = 0; var10 < this.regions.size(); var10++) {
         if (this.on(var10)) {
            var9 += this.regions.get(var10).size();
         }
      }

      String var34 = var9 == 0 ? "None chosen" : B0.m50(var9 + " goliaths");
      float var11 = var6.textWidth(y.MEDIUM, var34, 11.5F);
      var6.text(
         y.MEDIUM, var34, var2 + var4, var8, 11.5F, var9 == 0 ? -34122 : dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE
      );
      var6.text(y.MEDIUM, "Regions", var2, var8 - 9.0F, 13.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      String var12 = "Where to look. Your tip makes the search quicker";
      var6.text(
         y.REGULAR,
         B0.m34(y.REGULAR, B0.m50(var12), 11.5F, Math.max(40.0F, var4 - var11 - 24.0F), 0.0F),
         var2,
         var8 + 10.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      float var13 = var3 + 58.0F;
      float var14 = (var4 - 16.0F) / 3.0F;

      for (int var15 = 0; var15 < this.regions.size(); var15++) {
         o.l var16 = this.regions.get(var15);
         float var17 = var2 + var15 % 3 * (var14 + 8.0F);
         float var18 = var13 + var15 / 3 * 40.0F;
         float[] var19 = this.chips[var15];
         var19[0] = var17;
         var19[1] = var18;
         var19[2] = var14;
         var19[3] = 32.0F;
         boolean var20 = var5 && var1.hover(this.hovers[var15], var17, var18, var14, 32.0F, s.a.HAND);
         float var21 = this.hovers[var15].target(var20 ? 1.0F : 0.0F).update(var7);
         float var22 = this.chosen[var15].target(this.on(var15) ? 1.0F : 0.0F).update(var7);
         int var23 = var16.color;
         float var24 = var18 + 16.0F;
         var6.roundRect(var17, var18, var14, 32.0F, 16.0F, v.lerp(v.withAlpha(-1, 0.04F + 0.04F * var21), v.withAlpha(var23, 0.15F + 0.07F * var21), var22));
         var6.roundRectOutline(
            var17, var18, var14, 32.0F, 16.0F, 1.0F, v.lerp(v.withAlpha(-1, 0.08F + 0.08F * var21), v.withAlpha(var23, 0.55F + 0.2F * var21), var22)
         );
         var6.circle(var17 + 16.0F, var24, 4.2F, v.withAlpha(var23, 0.3F + 0.7F * var22));
         B0.m35();
         String var25 = Integer.toString(var16.size());
         float var26 = var6.textWidth(y.MEDIUM, var25, 10.5F);
         String var27 = B0.m34(y.MEDIUM, var16.title, 12.0F, Math.max(10.0F, var14 - 28.0F - var26 - 18.0F), 0.0F);
         var6.text(
            y.MEDIUM,
            var27,
            var17 + 27.0F,
            var24 + 0.3F,
            12.0F,
            v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, Math.max(var22, var21 * 0.6F)),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var6.text(
            y.MEDIUM,
            var25,
            var17 + var14 - 13.0F,
            var24 + 0.3F,
            10.5F,
            v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.55F + 0.45F * var22),
            dev.uwuclient.er.o.b.RIGHT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         B0.m36();
      }

      float var35 = var13 + 64.0F + 8.0F + 14.0F;
      float var36 = var35 + 25.0F;
      c var37 = dev.uwuclient.eb.y.GOLIATH_RTP;
      p var38 = var37.seek();
      boolean var39 = var38 != null;
      String var40 = var39 ? "Stop search" : "Find";
      String var41 = var39 ? "x" : "search";
      this.bh = 32.0F;
      this.bw = var6.textWidth(y.SEMIBOLD, var40, 12.0F) + 48.0F;
      this.bx = var2 + var4 - this.bw;
      this.by = var36 - this.bh / 2.0F;
      boolean var42 = var5 && var1.hover(this.buttonKey, this.bx, this.by, this.bw, this.bh, s.a.HAND);
      float var43 = this.buttonHover.target(var42 ? 1.0F : 0.0F).update(var7);
      if (var39) {
         var6.roundRect(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, v.withAlpha(-34122, 0.14F + 0.08F * var43));
         var6.roundRectOutline(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 1.0F, v.withAlpha(-34122, 0.45F + 0.25F * var43));
      } else {
         int var44 = B0.m49();
         var6.glow(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 12.0F, v.withAlpha(var44, 0.18F + 0.16F * var43));
         var6.roundRectGradient(
            this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 0.0F, v.lerp(var44, -1, 0.1F + 0.1F * var43), v.lerp(var44, -15069389, 0.25F)
         );
         var6.roundRectCorners(this.bx, this.by, this.bw, this.bh, this.bh / 2.0F, 788529151, 352321535, 16777215, 16777215);
      }

      int var45 = var39 ? v.lerp(-34122, -1, 0.35F + 0.3F * var43) : -1;
      var6.icon(var41, this.bx + 18.0F, var36, 13.0F, var45);
      var6.text(y.SEMIBOLD, var40, this.bx + 32.0F, var36, 12.0F, var45, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      long var46 = System.currentTimeMillis();
      int var28 = dev.uwuclient.e7.w.TEXT_3;
      boolean var29 = false;
      String var47;
      if (var38 != null) {
         List var30 = var38.names();
         String var31 = var30.size() == 1 ? B0.m50("Looking for " + (String)var30.getFirst()) : B0.m50("Looking for " + var30.size() + " players");
         Set var32 = var38.aimed(var46);
         String var33 = var32.size() == 1
            ? B0.m50("API: " + ((o.p)var32.iterator().next()).label())
            : B0.m50(var38.looked(var46) + " of " + var38.size() + " looked at");
         var47 = var31 + "  ·  " + var33 + "  ·  " + var37.jumps() + " /rtp";
         var28 = dev.uwuclient.e7.w.TEXT_2;
         var29 = true;
      } else if (this.said != null && var46 - this.saidAt < 4500L) {
         var47 = this.said;
         var28 = -34122;
      } else if (var37.outcome() == c.u.FOUND && var37.found() != null && var46 - var37.outcomeTime() < 120000L) {
         p.h var48 = var37.found();
         o.p var50 = var37.outcomeAt();
         var47 = B0.m50("Found " + var48.name()) + "  ·  " + (var50 != null ? var50.label() : B0.m50("Off the map"));
         var28 = -8523576;
         var29 = true;
      } else {
         var47 = "Uses /rtp until one of them is on your goliath";
      }

      var6.text(y.MEDIUM, "Find", var2, var36 - 9.0F, 13.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      float var49 = Math.max(40.0F, var4 - this.bw - 20.0F);
      if (var29) {
         B0.m35();
      } else {
         var47 = B0.m50(var47);
         B0.m35();
      }

      var6.text(
         y.REGULAR,
         B0.m34(y.REGULAR, var47, 11.5F, var49, 0.0F),
         var2,
         var36 + 10.0F,
         11.5F,
         B0.m32(var28),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      B0.m36();
   }

   static String devRects() {
      a var0 = last;
      if (var0 == null) {
         return "not drawn";
      } else {
         StringBuilder var1 = new StringBuilder();

         for (int var2 = 0; var2 < var0.chips.length; var2++) {
            float[] var3 = var0.chips[var2];
            var1.append(String.format(Locale.ROOT, "%s at %.0f;%.0f, ", var0.regions.get(var2).name(), var3[0] + var3[2] / 2.0F, var3[1] + var3[3] / 2.0F));
         }

         return var1.append(String.format(Locale.ROOT, "button at %.0f;%.0f", var0.bx + var0.bw / 2.0F, var0.by + var0.bh / 2.0F)).toString();
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         for (int var4 = 0; var4 < this.chips.length; var4++) {
            float[] var5 = this.chips[var4];
            if (var1 >= var5[0] && var1 <= var5[0] + var5[2] && var2 >= var5[1] && var2 <= var5[1] + var5[3] && var4 < this.atlas.findRegions.size()) {
               dev.uwuclient.eb.k.v var6 = this.atlas.findRegions.get(var4);
               boolean var7 = !var6.enabled();
               var6.set(var7);
               B0.m37(var7 ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
               return true;
            }
         }

         if (!(var1 >= this.bx) || !(var1 <= this.bx + this.bw) || !(var2 >= this.by) || !(var2 <= this.by + this.bh)) {
            return false;
         } else if (dev.uwuclient.eb.y.GOLIATH_RTP.seeking()) {
            this.atlas.stopFind();
            B0.m37(dev.uwuclient.or.h.TOGGLE_OFF);
            return true;
         } else {
            String var8 = this.atlas.startFind();
            if (var8 != null) {
               this.said = var8;
               this.saidAt = System.currentTimeMillis();
               B0.m37(dev.uwuclient.or.h.DENY);
            } else {
               this.said = null;
               B0.m37(dev.uwuclient.or.h.TOGGLE_ON);
            }

            return true;
         }
      } else {
         return false;
      }
   }
}
