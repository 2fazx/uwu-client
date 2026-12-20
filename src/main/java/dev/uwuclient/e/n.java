package dev.uwuclient.e;

import dev.uwuclient.e.l.p;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;

final class n {
   static final long LEAD = 160L;
   private static final long INTRO = 2500L;
   private static final long SILENCE = 6500L;
   private static final long SILENCE_AFTER = 1400L;
   private static final float LINE = 1.2F;
   private static final dev.uwuclient.er.o.q FONT = dev.uwuclient.er.o.y.BOLD;
   private n.r shown;
   private n.r next;
   private final dev.uwuclient.ex.z swap = dev.uwuclient.ex.z.smooth(0.0F);
   private List<n.c> items = List.of();
   private float[] focus = new float[0];
   private float builtWidth = -1.0F;
   private float builtBig = -1.0F;
   private p builtFor;
   private final dev.uwuclient.ex.z scroll = new dev.uwuclient.ex.z(0.0F, 170.0F, 26.0F);
   private boolean scrolled;
   private float content = -1.0F;
   private int lastActive = Integer.MIN_VALUE;

   static float lineHeight(float var0) {
      return var0 * 1.2F;
   }

   static float reservedHeight(n.h var0) {
      float var1 = 2.0F * lineHeight(var0.big);
      int var2 = Math.max(0, var0.lines - 1);
      return var1 + var2 * (lineHeight(var0.small) + var0.gap);
   }

   float contentHeight(n.h var1) {
      return this.content < 0.0F ? reservedHeight(var1) : this.content;
   }

   void render(w var1, float var2, float var3, n.h var4, s var5, float var6, float var7) {
      s.f var8 = var5.track();
      n.r var9 = var8 == null
         ? null
         : new n.r(
            var8.key() + "|" + var5.lyricsState() + "|" + var5.lyrics().kind(),
            var5.lyrics(),
            var5.lyricsState(),
            var8.title(),
            var8.artist(),
            var8.durationMs()
         );
      this.transition(var9, var6);
      n.r var10 = this.shown;
      if (var10 != null) {
         float var11 = reservedHeight(var4);
         float var12 = this.swap.value();
         var1.pushAlpha(var12);
         if (var10.lyrics().synced() && var10.state() == s.c.READY) {
            this.renderLines(var1, var2, var3, var11, var4, var10, var5, var6, var7);
         } else {
            this.renderMessage(var1, var2, var3, var11, var4, var10, var5, var6, var7);
         }

         var1.popAlpha();
      }
   }

   private void transition(n.r var1, float var2) {
      float var3 = dev.uwuclient.ex.t.HOVER.dt(var2);
      boolean var4 = var1 != null && this.shown != null && var1.key().equals(this.shown.key());
      if (var4) {
         this.shown = var1;
         this.next = null;
         this.swap.target(1.0F).update(var3 * 1.4F);
      } else if (this.shown == null) {
         this.shown = var1;
         this.swap.snap(0.0F);
         this.swap.target(1.0F);
         this.scrolled = false;
         this.content = -1.0F;
      } else {
         this.next = var1;
         this.swap.target(0.0F).update(var3 * 2.2F);
         if (this.swap.value() < 0.03F) {
            this.shown = this.next;
            this.next = null;
            this.scrolled = false;
            this.lastActive = Integer.MIN_VALUE;
            this.swap.snap(0.0F);
            this.swap.target(1.0F);
         }
      }
   }

   private void renderLines(w var1, float var2, float var3, float var4, n.h var5, n.r var6, s var7, float var8, float var9) {
      this.build(var6, var5);
      List var10 = this.items;
      if (!var10.isEmpty()) {
         double var11 = var7.lyricsTime();
         int var13 = this.activeAt(var11 + 160.0);
         float var14 = 1.0F - (float)Math.exp(-dev.uwuclient.ex.t.MENU.dt(var8) * 11.0F);
         float[] var15 = new float[var10.size()];
         float[] var16 = new float[var10.size()];
         float var17 = 0.0F;

         for (int var18 = 0; var18 < var10.size(); var18++) {
            n.c var19 = (n.c)var10.get(var18);
            float var20 = var18 == var13 ? 1.0F : 0.0F;
            if (!this.scrolled) {
               this.focus[var18] = var20;
            } else {
               this.focus[var18] = this.focus[var18] + (var20 - this.focus[var18]) * var14;
            }

            float var21 = this.focus[var18];
            float var22 = var5.small + (var5.big - var5.small) * var21;
            var15[var18] = var19.isBreak() ? var21 * lineHeight(var5.big) : var19.rows().size() * lineHeight(var22);
            var16[var18] = var17;
            var17 += var15[var18] + (var19.isBreak() ? var5.gap * var21 : var5.gap);
         }

         boolean var40 = var5.lines >= 3;
         int var41 = Math.max(0, var13);
         int var42 = -1;

         for (int var43 = var41 - 1; var40 && var43 >= 0 && var42 < 0; var43--) {
            if (var15[var43] >= 0.5F) {
               var42 = var43;
            }
         }

         int var44 = -1;

         for (int var45 = var41 + 1; var45 < var10.size() && var44 < 0; var45++) {
            if (var15[var45] >= 0.5F) {
               var44 = var45;
            }
         }

         float var46 = var15[var41] + (var44 >= 0 ? var5.gap + var15[var44] : 0.0F);
         if (var42 >= 0 && var16[var41] - var16[var42] + var46 > var4 + 0.5F) {
            var42 = -1;
         }

         float var23 = var42 >= 0 ? var16[var41] - var16[var42] : 0.0F;
         float var24 = var16[var41] - var23;
         if (this.scrolled && this.lastActive != Integer.MIN_VALUE) {
            this.scroll.target(var24).update(dev.uwuclient.ex.t.MENU.dt(var8));
         } else {
            this.scroll.snap(var24);
            this.scrolled = true;
         }

         this.lastActive = var13;
         float var25 = this.scroll.value();
         float var26 = var23;
         int var27 = var42 >= 0 ? 1 : 0;
         int var28 = var27;

         for (int var29 = var41; var29 < var10.size() && var27 < var5.lines; var29++) {
            if (!(var15[var29] < 0.5F)) {
               var26 += var15[var29] + (var27 > var28 ? var5.gap : 0.0F);
               var27++;
            }
         }

         var26 = Math.min(var4, Math.max(lineHeight(var5.big), var26));
         this.content = this.content < 0.0F ? var26 : this.content + (var26 - this.content) * var14;
         float var48 = var5.bottom ? var3 + var4 - this.content : var3;
         float var30 = var48 + this.content;
         var1.pushClip(var2 - 16.0F, var48 - 2.0F, var5.width + 32.0F, this.content + 4.0F);
         int var31 = 0;

         for (int var32 = 0; var32 < var10.size(); var32++) {
            n.c var33 = (n.c)var10.get(var32);
            float var34 = var15[var32];
            float var35 = var48 + var16[var32] - var25;
            if (var32 > var41 && var34 > 0.5F) {
               var31++;
            }

            if (!(var34 < 0.5F) && !(var35 + var34 < var48 - 1.0F) && !(var35 > var30 + 1.0F)) {
               float var36 = this.focus[var32];
               float var37;
               if (var32 >= var41 && (var13 >= 0 || var32 >= 0)) {
                  if (var32 == var41 && var13 >= 0) {
                     var37 = 1.0F;
                  } else {
                     var37 = Math.max(0.12F, 0.6F - 0.16F * (var31 - 1));
                  }
               } else {
                  var37 = 0.34F;
               }

               float var38 = Math.min(1.0F, var37 * var5.quiet) + (1.0F - Math.min(1.0F, var37 * var5.quiet)) * var36;
               var38 *= clamp01((var35 + var34 - var48) / Math.max(1.0F, var34 * 0.8F));
               var38 *= clamp01((var30 - var35) / Math.max(1.0F, var34 * 0.8F));
               if (!(var38 <= 0.01F)) {
                  float var39 = var5.small + (var5.big - var5.small) * var36;
                  if (var33.isBreak()) {
                     this.dots(var1, var2, var35, var5, var33, var7, var36, var38, var9);
                  } else {
                     this.line(var1, var2, var35, var5, var33, var39, var36, var38, var32 == var13, var7);
                  }
               }
            }
         }

         var1.popClip();
      }
   }

   private void line(w var1, float var2, float var3, n.h var4, n.c var5, float var6, float var7, float var8, boolean var9, s var10) {
      B0.m35();

      try {
         this.rows(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
      } finally {
         B0.m36();
      }
   }

   private void rows(w var1, float var2, float var3, n.h var4, n.c var5, float var6, float var7, float var8, boolean var9, s var10) {
      float var11 = var2 + var4.width * var4.align.factor;
      float var12 = lineHeight(var6);
      int var13 = v.lerp(B0.m32(-3292180), -1, var7);
      float var14 = var9 && var4.sweep ? B0.m433(var5.line(), var5.end(), (long)var10.lyricsTime()) : -1.0F;

      for (int var15 = 0; var15 < var5.rows().size(); var15++) {
         String var16 = var5.rows().get(var15);
         float var17 = var3 + var15 * var12 + (var12 - var6) * 0.5F;
         if (var4.haze > 0.0F) {
            haze(var1, var11, var17, FONT.width(var16, var6), var6, var4, var8);
         }

         if (var4.shadow) {
            var1.textGlow(
               FONT, var16, var11, var17 + var6 * 0.06F, var6, v.withAlpha(-16777216, 0.6F * var8), var4.align, dev.uwuclient.er.o.z.TOP, 0.0F, 0.7F, 2.2F
            );
         }

         if (var4.glow && var7 > 0.02F) {
            var1.textGlow(
               FONT, var16, var11, var17, var6, v.withAlpha(var4.accent, 0.34F * var7 * var8), var4.align, dev.uwuclient.er.o.z.TOP, 0.0F, 0.45F, 3.2F
            );
         }

         if (var14 >= 0.0F) {
            float var18 = var11 - FONT.width(var16, var6) * var4.align.factor;
            float var19 = sweepX(var16, var14 - var5.rowStarts()[var15], var18, var6);
            var1.textSweep(
               FONT,
               var16,
               var11,
               var17,
               var6,
               v.withAlpha(-1, var8),
               v.withAlpha(B0.m32(-1647105), Math.min(1.0F, 0.46F * var4.quiet) * var8),
               var19,
               var6 * 0.9F,
               var4.align,
               dev.uwuclient.er.o.z.TOP,
               0.0F
            );
         } else {
            var1.text(FONT, var16, var11, var17, var6, v.withAlpha(var13, var8), var4.align, dev.uwuclient.er.o.z.TOP, 0.0F);
         }
      }
   }

   private static void haze(w var0, float var1, float var2, float var3, float var4, n.h var5, float var6) {
      float var7 = var1 - var3 * var5.align.factor;
      var0.shadow(
         var7 - var4 * 0.5F, var2 - var4 * 0.14F, var3 + var4, var4 * 1.28F, var4 * 0.64F, var4 * 1.6F, v.withAlpha(B0.m32(-15857632), 0.5F * var5.haze * var6)
      );
   }

   private static float sweepX(String var0, float var1, float var2, float var3) {
      if (var1 <= 0.0F) {
         return var2 - var3 * 2.0F;
      } else if (var1 >= var0.length()) {
         return var2 + FONT.width(var0, var3) + var3 * 2.0F;
      } else {
         int var4 = (int)var1;
         float var5 = FONT.width(var0.substring(0, var4), var3);
         float var6 = FONT.width(var0.substring(var4, var4 + 1), var3);
         return var2 + var5 + var6 * (var1 - var4);
      }
   }

   private void dots(w var1, float var2, float var3, n.h var4, n.c var5, s var6, float var7, float var8, float var9) {
      double var10 = var6.lyricsTime();
      float var12 = clamp01((float)((var10 - var5.start()) / Math.max(1L, var5.end() - var5.start())));
      float var13 = clamp01((float)((var5.end() - var10) / 350.0));
      float var14 = var4.big;
      float var15 = lineHeight(var14) * var7;
      float var16 = var3 + var15 * 0.5F;
      float var17 = var14 * 0.62F;
      float var18 = var14 * 0.15F;
      float var19 = 1.0F + 0.07F * (float)Math.sin(var9 * 2.6) + 0.16F * var6.level();
      float var20 = var17 * 2.0F + var18 * 2.0F;
      float var21 = var2 + var4.width * var4.align.factor - var20 * var4.align.factor + var18;
      if (var4.haze > 0.0F) {
         haze(var1, var2 + var4.width * var4.align.factor, var16 - var14 * 0.5F, var20, var14, var4, var8 * var7);
      }

      for (int var22 = 0; var22 < 3; var22++) {
         float var23 = clamp01(var12 * 3.0F - var22);
         float var24 = var18 * var19 * var7 * (0.55F + 0.45F * var13) * (0.86F + 0.14F * var23);
         float var25 = var21 + var22 * var17;
         int var26 = v.lerp(B0.m32(-2133209099), -1, var23);
         if (var4.glow && var23 > 0.0F) {
            var1.glowCircle(var25, var16, var24, var24 * 2.4F, v.withAlpha(var4.accent, 0.35F * var23 * var8 * var7));
         }

         if (var4.shadow) {
            var1.softCircle(var25, var16 + var24 * 0.2F, var24 * 1.2F, var24 * 1.4F, v.withAlpha(-16777216, 0.35F * var8));
         }

         var1.circle(var25, var16, var24, v.fade(var26, var8 * var13));
      }
   }

   private void renderMessage(w var1, float var2, float var3, float var4, n.h var5, n.r var6, s var7, float var8, float var9) {
      String var10 = switch (var6.state()) {
         case LOADING -> "Looking for lyrics" + ".".repeat(1 + (int)(var9 * 2.5F) % 3);
         case OFFLINE -> "Lyrics are offline right now";
         case READY -> {
            switch (var6.lyrics().kind()) {
               case INSTRUMENTAL:
                  yield "Instrumental";
               case UNSYNCED:
                  yield "The lyrics of this song are not synced";
               default:
                  yield "No lyrics for this song";
            }
         }
      };

      String var11 = switch (var6.state()) {
         case LOADING -> "search";
         case OFFLINE -> "wifi-off";
         default -> var6.lyrics().kind() == p.m.INSTRUMENTAL ? "audio-lines" : "music";
      };
      q var12 = q.get();
      String var13 = var12.shown(var6.title());
      String var14 = var12.shown(var6.artist());
      float var15 = var5.big * 0.86F;
      float var16 = Math.max(8.5F, var5.small * 0.78F);
      float var17 = lineHeight(var15) + 3.0F + lineHeight(var16);
      float var18 = 1.0F - (float)Math.exp(-dev.uwuclient.ex.t.MENU.dt(var8) * 11.0F);
      this.content = this.content < 0.0F ? var17 : this.content + (var17 - this.content) * var18;
      float var19 = var5.bottom ? var3 + var4 - this.content : var3;
      float var20 = var19 + (this.content - var17) / 2.0F;
      String var21 = var14.isEmpty() ? var13 : var13 + "  ·  " + var14;
      var10 = B0.m50(var10);
      B0.m35();
      var21 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var21, var15, var5.width - var15 * 1.6F, 0.0F);
      float var22 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var21, var15);
      float var23 = var15 * 0.95F;
      float var24 = var23 + var15 * 0.5F + var22;
      float var25 = var2 + (var5.width - var24) * var5.align.factor;
      float var26 = var20 + (lineHeight(var15) - var15) * 0.5F;
      float var27 = var6.state() == s.c.LOADING ? 0.55F + 0.45F * (float)Math.sin(var9 * 3.2) : 1.0F;
      float var28 = var20 + lineHeight(var15) + 3.0F + (lineHeight(var16) - var16) * 0.5F;
      float var29 = var2 + var5.width * var5.align.factor;
      if (var5.haze > 0.0F) {
         haze(var1, var25 + var24 * var5.align.factor, var26, var24, var15, var5, 1.0F);
         haze(var1, var29, var28, dev.uwuclient.er.o.y.MEDIUM.width(var10, var16), var16, var5, 0.8F);
      }

      if (var5.shadow) {
         var1.textGlow(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var21,
            var25 + var23 + var15 * 0.5F,
            var26 + 1.0F,
            var15,
            -1728053248,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.TOP,
            0.0F,
            0.7F,
            2.2F
         );
         var1.softCircle(var25 + var23 / 2.0F, var26 + var15 * 0.55F, var23 * 0.45F, var23, 1711276032);
      }

      var1.icon(var11, var25 + var23 / 2.0F, var26 + var15 * 0.55F, var23, v.withAlpha(v.lerp(var5.accent, -1, 0.35F), var27));
      var1.text(
         dev.uwuclient.er.o.y.SEMIBOLD, var21, var25 + var23 + var15 * 0.5F, var26, var15, B0.m32(-790785), dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.TOP
      );
      B0.m36();
      if (var5.shadow) {
         var1.textGlow(dev.uwuclient.er.o.y.MEDIUM, var10, var29, var28 + 1.0F, var16, -1728053248, var5.align, dev.uwuclient.er.o.z.TOP, 0.0F, 0.6F, 2.0F);
      }

      var1.text(dev.uwuclient.er.o.y.MEDIUM, var10, var29, var28, var16, B0.m32(-5791804), var5.align, dev.uwuclient.er.o.z.TOP);
   }

   private int activeAt(double var1) {
      int var3 = 0;
      int var4 = this.items.size() - 1;
      int var5 = -1;

      while (var3 <= var4) {
         int var6 = var3 + var4 >>> 1;
         if (this.items.get(var6).start() <= var1) {
            var5 = var6;
            var3 = var6 + 1;
         } else {
            var4 = var6 - 1;
         }
      }

      return var5;
   }

   private void build(n.r var1, n.h var2) {
      if (this.builtFor != var1.lyrics() || this.builtWidth != var2.width || this.builtBig != var2.big) {
         this.builtFor = var1.lyrics();
         this.builtWidth = var2.width;
         this.builtBig = var2.big;
         p var3 = var1.lyrics();
         List var4 = var3.lines();
         long var5 = var1.duration() > 0L ? var1.duration() : ((p.n)var4.getLast()).startMs() + 8000L;
         ArrayList var7 = new ArrayList();
         if (((p.n)var4.getFirst()).startMs() >= 2500L && !((p.n)var4.getFirst()).isBreak()) {
            var7.add(pause(0L, ((p.n)var4.getFirst()).startMs()));
         }

         q var8 = q.get();

         for (int var9 = 0; var9 < var4.size(); var9++) {
            p.n var10 = (p.n)var4.get(var9);
            long var11 = var3.nextStart(var9, var5);
            if (var10.isBreak()) {
               var7.add(pause(var10.startMs(), var11));
            } else {
               long var13 = B0.m434(var3, var9, var5);
               String var15 = var8.shown(var10.text());
               p.n var16 = var15.equals(var10.text()) ? var10 : new p.n(var10.startMs(), var15, List.of(), var10.endMs());
               B0.m35();
               List var17 = B0.m31(FONT, var15, var2.big, var2.width, 0.0F);
               B0.m36();
               int[] var18 = new int[var17.size()];
               int var19 = 0;

               for (int var20 = 0; var20 < var17.size(); var20++) {
                  int var21 = var15.indexOf((String)var17.get(var20), var19);
                  var18[var20] = var21 >= 0 ? var21 : var19;
                  var19 = var18[var20] + ((String)var17.get(var20)).length();
               }

               var7.add(new n.c(var10.startMs(), var13, var16, var15, var17, var18, false));
               boolean var22 = var9 + 1 < var4.size() && ((p.n)var4.get(var9 + 1)).isBreak();
               if (!var22 && var11 - var13 >= 6500L) {
                  var7.add(pause(var13 + 1400L, var11));
               }
            }
         }

         this.items = var7;
         this.focus = new float[var7.size()];
         this.scrolled = false;
      }
   }

   private static n.c pause(long var0, long var2) {
      return new n.c(var0, var2, null, "", List.of(), new int[0], true);
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(1.0F, var0);
   }

   private record c(long start, long end, p.n line, String text, List<String> rows, int[] rowStarts, boolean isBreak) {
   }

   static final class h {
      float width = 380.0F;
      int lines = 2;
      float big = 17.0F;
      float small = 12.5F;
      float gap = 5.0F;
      dev.uwuclient.er.o.b align = dev.uwuclient.er.o.b.CENTER;
      boolean sweep = true;
      boolean glow = true;
      boolean shadow;
      float haze;
      float quiet = 1.0F;
      boolean bottom;
      int accent = dev.uwuclient.e7.w.PURPLE;
   }

   private record r(String key, p lyrics, s.c state, String title, String artist, long duration) {
   }
}
