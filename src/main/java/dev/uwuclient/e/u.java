package dev.uwuclient.e;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import java.util.Locale;

final class u {
   static final float W = 216.0F;
   static final float PAD = 9.0F;
   static final float ART = 46.0F;
   static final float CONTROLS = 25.0F;
   private static final float COLUMN = 65.0F;
   private static final float TITLE_Y = 11.5F;
   private static final float ARTIST_Y = 27.0F;
   private static final float PROGRESS_Y = 49.0F;
   private static final float ROW_Y = 72.5F;
   private static final float SHUFFLE_X = 30.0F;
   private static final float PREVIOUS_X = 56.0F;
   private static final float PLAY_X = 83.0F;
   private static final float NEXT_X = 110.0F;
   private static final float REPEAT_X = 136.0F;
   private static final float MUTE_X = 157.0F;
   private static final float VOLUME_X0 = 167.0F;
   private static final float VOLUME_X1 = 205.0F;
   private static final float PLAY_R = 10.5F;
   private static dev.uwuclient.er.m.t mark;
   private final dev.uwuclient.ex.z[] hover = new dev.uwuclient.ex.z[((u.h[])EnumValues.values(u.h.class)).length];
   private final dev.uwuclient.ex.z[] press = new dev.uwuclient.ex.z[((u.h[])EnumValues.values(u.h.class)).length];
   private final dev.uwuclient.ex.z progressHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z paused = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z slide = dev.uwuclient.ex.z.smooth(0.0F);
   private int seenSkips = Integer.MIN_VALUE;
   private int slideDirection = 1;
   private boolean draggingProgress;
   private boolean draggingVolume;
   private double dragPosition = -1.0;
   private float lastVolumeTick = -1.0F;
   private float progressX0 = 89.0F;
   private float progressW = 100.0F;

   u() {
      for (int var1 = 0; var1 < this.hover.length; var1++) {
         this.hover[var1] = dev.uwuclient.ex.z.smooth(0.0F);
         this.press[var1] = dev.uwuclient.ex.z.snappy(0.0F);
      }
   }

   static float height(float var0) {
      return 64.0F + 25.0F * var0;
   }

   void render(w var1, s var2, u.z var3, float var4, float var5, float var6, float var7, float var8) {
      s.f var9 = var2.track();
      if (var9 != null) {
         float var10 = dev.uwuclient.ex.t.HOVER.dt(var7);
         u.h var11 = Float.isNaN(var5) ? u.h.NONE : this.hitAt(var5, var6, var4, var2, var3);

         for (u.h var15 : (u.h[])((u.h[])EnumValues.values(u.h.class))) {
            boolean var16 = var15 == var11 || var15 == u.h.PROGRESS && this.draggingProgress || var15 == u.h.VOLUME && this.draggingVolume;
            this.hover[var15.ordinal()].target(var16 ? 1.0F : 0.0F).update(var10);
            this.press[var15.ordinal()].update(dev.uwuclient.ex.t.TOGGLE.dt(var7));
         }

         float var18 = this.paused.target(var2.playing() ? 0.0F : 1.0F).update(var10);
         if (var2.skips() != this.seenSkips) {
            if (this.seenSkips != Integer.MIN_VALUE) {
               this.slide.snap(1.0F).target(0.0F);
               this.slideDirection = var2.skipDirection();
            }

            this.seenSkips = var2.skips();
         }

         float var19 = this.slide.update(dev.uwuclient.ex.t.MENU.dt(var7) * 0.9F);
         int var20 = var3.albumColors ? var2.accent() : dev.uwuclient.e7.w.PURPLE;
         int var21 = var3.albumColors ? v.shade(var20, -0.3F) : dev.uwuclient.e7.w.INDIGO;
         int var22 = var3.albumColors ? v.shade(var20, 0.12F) : dev.uwuclient.e7.w.MAGENTA;
         float var17 = var3.art ? 65.0F : 11.0F;
         if (var3.art) {
            this.art(var1, var2, var20, var18, var19);
         }

         var1.pushAlpha(1.0F - 0.85F * var19);
         var1.push();
         var1.translate(var19 * 9.0F * this.slideDirection, 0.0F);
         this.titles(var1, var2, var3, var17, var8);
         var1.pop();
         var1.popAlpha();
         if (var3.visualizer) {
            this.visualizer(var1, var2, var21, var22);
         }

         this.progress(var1, var2, var3, var17, var21, var22, var18);
         if (var4 > 0.01F) {
            var1.pushAlpha(Math.min(1.0F, var4 * 1.25F));
            this.controls(var1, var2, var4, var20, var21, var22);
            var1.popAlpha();
         }
      }
   }

   private void art(w var1, s var2, int var3, float var4, float var5) {
      float var6 = 46.0F * (1.0F - 0.05F * var5);
      float var7 = 9.0F + (46.0F - var6) / 2.0F;
      float var8 = 9.0F + (46.0F - var6) / 2.0F;
      float var9 = 8.0F;
      var1.glow(var7, var8, var6, var6, var9, 16.0F, v.withAlpha(var3, 0.26F * (1.0F - 0.6F * var4)));
      var1.shadow(var7, var8, var6, var6, var9, 10.0F, 0.0F, 0.0F, 3.0F, 1426063360);
      int var10 = v.lerp(-1, B0.m32(-4344116), var4);
      dev.uwuclient.er.m.t var11 = var2.art();
      dev.uwuclient.er.m.t var12 = var2.previousArt();
      float var13 = var2.artFade();
      boolean var14 = false;
      if (var12 != null && var13 < 1.0F) {
         var1.image(var12, var7, var8, var6, var6, var9, var10);
         var14 = true;
      } else if (var11 == null || var13 < 1.0F) {
         this.placeholder(var1, var2, var7, var8, var6, var9, var13 < 1.0F && var12 == null && var11 != null ? 1.0F : 1.0F);
         var14 = true;
      }

      if (var11 != null) {
         var1.pushAlpha(var14 ? var13 : 1.0F);
         var1.image(var11, var7, var8, var6, var6, var9, var10);
         var1.popAlpha();
      } else if (var12 != null && var13 < 1.0F) {
         var1.pushAlpha(var13);
         this.placeholder(var1, var2, var7, var8, var6, var9, 1.0F);
         var1.popAlpha();
      }

      var1.roundRectOutline(var7, var8, var6, var6, var9, 1.0F, 486539263);
      if (var4 > 0.01F) {
         float var15 = var7 + var6 / 2.0F;
         float var16 = var8 + var6 / 2.0F;
         var1.circle(var15, var16, 11.0F, v.withAlpha(B0.m32(-16053995), 0.55F * var4));
         var1.icon("pause", var15, var16, 11.0F, v.withAlpha(-1, 0.9F * var4));
      }
   }

   private void placeholder(w var1, s var2, float var3, float var4, float var5, float var6, float var7) {
      var1.pushAlpha(var7);
      var1.roundRectGradient(var3, var4, var5, var5, var6, 135.0F, B0.m32(-14020512), B0.m32(-8774736));
      var1.roundRectRadial(var3, var4, var5, var5, var6, B0.m32(1090485221), B0.m32(16743397));
      if (var2.sample()) {
         if (mark == null) {
            mark = dev.uwuclient.er.m.t.load("textures/brand/mark.png");
         }

         float var8 = var5 * 0.62F;
         float var9 = var8 / mark.aspect();
         var1.logo(mark, var3 + (var5 - var8) / 2.0F, var4 + (var5 - var9) / 2.0F, var8, var9, -1);
      } else {
         var1.icon("music", var3 + var5 / 2.0F, var4 + var5 / 2.0F, var5 * 0.42F, -637534209);
      }

      var1.popAlpha();
   }

   private void titles(w var1, s var2, u.z var3, float var4, float var5) {
      B0.m35();

      try {
         this.titleLines(var1, var2, var3, var4, var5);
      } finally {
         B0.m36();
      }
   }

   private void titleLines(w var1, s var2, u.z var3, float var4, float var5) {
      s.f var6 = var2.track();
      q var7 = q.get();
      String var8 = var7.shown(var6.title());
      String var9 = var7.shown(var6.artist().isEmpty() ? var6.album() : var6.artist());
      float var10 = 207.0F - (var3.visualizer ? 20 : 0);
      float var11 = var10 - var4;
      float var12 = 11.5F;
      float var13 = var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var8, var12);
      float var14 = 0.0F;
      if (var13 > var11) {
         float var15 = var13 - var11 + 10.0F;
         float var16 = Math.max(1.2F, var15 / 20.0F);
         float var17 = 2.6F + var16 + 1.8F + var16;
         float var18 = var5 % var17;
         if (var18 < 2.6F) {
            var14 = 0.0F;
         } else if (var18 < 2.6F + var16) {
            var14 = var15 * ease((var18 - 2.6F) / var16);
         } else if (var18 < 2.6F + var16 + 1.8F) {
            var14 = var15;
         } else {
            var14 = var15 * (1.0F - ease((var18 - 2.6F - var16 - 1.8F) / var16));
         }
      }

      var1.pushClip(var4, 7.0F, var11, 18.0F);
      if (var3.shadow) {
         var1.textGlow(
            dev.uwuclient.er.o.y.SEMIBOLD, var8, var4 - var14, 12.3F, var12, -1728053248, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.TOP, 0.0F, 0.6F, 1.8F
         );
      }

      if (var13 > var11) {
         var1.textSweep(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var8,
            var4 - var14,
            11.5F,
            var12,
            dev.uwuclient.e7.w.TEXT,
            B0.m32(16184319),
            var4 + var11 - 6.0F,
            12.0F,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.TOP,
            0.0F
         );
      } else {
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var8, var4, 11.5F, var12, dev.uwuclient.e7.w.TEXT);
      }

      var1.popClip();
      String var19 = B0.m34(dev.uwuclient.er.o.y.MEDIUM, var9, 9.5F, 207.0F - var4, 0.0F);
      if (var3.shadow) {
         var1.textGlow(
            dev.uwuclient.er.o.y.MEDIUM, var19, var4, 27.8F, 9.5F, -2013265920, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.TOP, 0.0F, 0.6F, 1.8F
         );
      }

      var1.text(dev.uwuclient.er.o.y.MEDIUM, var19, var4, 27.0F, 9.5F, B0.m32(-4607786));
   }

   private void visualizer(w var1, s var2, int var3, int var4) {
      float var5 = 2.2F;
      float var6 = 1.8F;
      float var7 = 12.5F;
      float var8 = 207.0F - (var5 * 4.0F + var6 * 3.0F);
      float var9 = 23.5F;

      for (int var10 = 0; var10 < 4; var10++) {
         float var11 = Math.max(var5, var7 * var2.bar(var10));
         float var12 = var8 + var10 * (var5 + var6);
         var1.roundRectGradient(var12, var9 - var11, var5, var11, var5 / 2.0F, 90.0F, v.lerp(var4, -1, 0.25F), var3);
      }
   }

   private void progress(w var1, s var2, u.z var3, float var4, int var5, int var6, float var7) {
      double var8 = var2.duration();
      double var10 = this.draggingProgress ? this.dragPosition : var2.position();
      float var12 = 7.5F;
      String var13 = time(var10);
      String var14 = var8 > 0.0 ? time(var8) : "--:--";
      float var15 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var13, var12);
      float var16 = var1.textWidth(dev.uwuclient.er.o.y.MEDIUM, var14, var12);
      int var17 = B0.m32(-7502420);
      var1.text(dev.uwuclient.er.o.y.MEDIUM, var13, var4, 49.0F, var12, var17, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
      var1.text(dev.uwuclient.er.o.y.MEDIUM, var14, 207.0F, 49.0F, var12, var17, dev.uwuclient.er.o.b.RIGHT, dev.uwuclient.er.o.z.MIDDLE);
      float var18 = var4 + var15 + 6.0F;
      float var19 = 207.0F - var16 - 6.0F;
      float var20 = Math.max(1.0F, var19 - var18);
      float var21 = this.progressHover.target(this.hover[u.h.PROGRESS.ordinal()].target() > 0.5F ? 1.0F : 0.0F).update(0.016F);
      float var22 = 3.0F + 1.5F * var21;
      float var23 = 49.0F - var22 / 2.0F;
      float var24 = var8 > 0.0 ? (float)Math.max(0.0, Math.min(1.0, var10 / var8)) : 0.0F;
      var1.roundRect(var18, var23, var20, var22, var22 / 2.0F, 620756991);
      float var25 = Math.max(var22, var20 * var24);
      if (var24 > 0.0F) {
         var1.glow(var18, var23, var25, var22, var22 / 2.0F, 8.0F, v.withAlpha(var6, 0.35F * (1.0F - var7 * 0.7F)));
         var1.roundRectGradient(var18, var23, var25, var22, var22 / 2.0F, 0.0F, var5, var6);
      }

      if (var21 > 0.01F) {
         float var26 = var18 + var20 * var24;
         float var27 = 3.8F * var21;
         var1.shadow(var26 - var27, 49.0F - var27, var27 * 2.0F, var27 * 2.0F, var27, 6.0F, 0.0F, 0.0F, 1.0F, 1711276032);
         var1.circle(var26, 49.0F, var27, -1);
      }

      this.progressX0 = var18;
      this.progressW = var20;
   }

   private void controls(w var1, s var2, float var3, int var4, int var5, int var6) {
      float var7 = 60.0F + 12.5F * var3;
      this.button(var1, u.h.SHUFFLE, 30.0F, var7, "shuffle", var2.can(32), var2.shuffle(), var4);
      this.button(var1, u.h.PREVIOUS, 56.0F, var7, "skip-back", var2.can(8) || var2.sample(), false, var4);
      this.button(var1, u.h.NEXT, 110.0F, var7, "skip-forward", var2.can(4) || var2.sample(), false, var4);
      boolean var8 = var2.repeat() == dev.uwuclient.e.i.f.b.LIST || var2.repeat() == dev.uwuclient.e.i.f.b.TRACK;
      this.button(var1, u.h.REPEAT, 136.0F, var7, var2.repeat() == dev.uwuclient.e.i.f.b.TRACK ? "repeat-1" : "repeat", var2.can(64), var8, var4);
      float var9 = this.hover[u.h.PLAY.ordinal()].value();
      float var10 = this.press[u.h.PLAY.ordinal()].value();
      float var11 = 10.5F * (1.0F + 0.08F * var9 - 0.1F * var10);
      var1.glowCircle(83.0F, var7, var11, 10.0F + 6.0F * var9, v.withAlpha(var6, 0.3F + 0.25F * var9));
      var1.shadow(83.0F - var11, var7 - var11, var11 * 2.0F, var11 * 2.0F, var11, 6.0F, 0.0F, 0.0F, 1.5F, 1426063360);
      var1.roundRectGradient(83.0F - var11, var7 - var11, var11 * 2.0F, var11 * 2.0F, var11, 135.0F, var5, var6);
      var1.roundRectCorners(83.0F - var11, var7 - var11, var11 * 2.0F, var11 * 2.0F, var11, 872415231, 285212671, 16777215, 16777215);
      var1.icon(var2.playing() ? "pause" : "play", 83.0F + (var2.playing() ? 0.0F : 0.7F), var7, 10.5F * (1.0F - 0.08F * var10), -1);
      float var12 = var2.volume();
      boolean var13 = var12 >= 0.0F;
      float var14 = this.hover[u.h.MUTE.ordinal()].value();
      String var15 = !var13 ? "volume-2" : (!var2.muted() && !(var12 <= 0.001F) ? (var12 < 0.5F ? "volume-1" : "volume-2") : "volume-x");
      var1.icon(var15, 157.0F, var7, 11.0F, var13 ? v.lerp(B0.m32(-4936494), -1, var14) : B0.m32(1719432601));
      float var16 = this.hover[u.h.VOLUME.ordinal()].value();
      float var17 = 3.0F + 1.2F * var16;
      float var18 = 38.0F;
      var1.roundRect(167.0F, var7 - var17 / 2.0F, var18, var17, var17 / 2.0F, 620756991);
      if (var13) {
         float var19 = var2.muted() ? 0.0F : var12;
         float var20 = Math.max(var17, var18 * var19);
         var1.roundRectGradient(167.0F, var7 - var17 / 2.0F, var20, var17, var17 / 2.0F, 0.0F, var5, var6);
         if (var16 > 0.01F) {
            float var21 = 3.4F * var16;
            var1.circle(167.0F + var18 * var19, var7, var21, -1);
         }
      }
   }

   private void button(w var1, u.h var2, float var3, float var4, String var5, boolean var6, boolean var7, int var8) {
      float var9 = var6 ? this.hover[var2.ordinal()].value() : 0.0F;
      float var10 = this.press[var2.ordinal()].value();
      float var11 = 11.5F * (1.0F + 0.1F * var9 - 0.12F * var10);
      if (var9 > 0.01F) {
         var1.circle(var3, var4, 9.5F, v.withAlpha(-1, 0.07F * var9));
      }

      int var12 = !var6 ? B0.m32(1434219929) : (var7 ? v.lerp(var8, -1, 0.2F + 0.3F * var9) : v.lerp(B0.m32(-4936494), -1, var9));
      var1.icon(var5, var3, var4, var11, var12);
      if (var7 && var6) {
         var1.circle(var3, var4 + 8.5F, 1.2F, var8);
      }
   }

   u.h hitAt(float var1, float var2, float var3, s var4, u.z var5) {
      if (!(var1 < 0.0F) && !(var1 > 216.0F) && !(var2 < 0.0F) && !(var2 > height(var3))) {
         if (var3 > 0.6F) {
            float var6 = 60.0F + 12.5F * var3;
            if (Math.abs(var2 - var6) <= 11.0F) {
               if (Math.abs(var1 - 83.0F) <= 12.5F) {
                  return u.h.PLAY;
               }

               for (Object[] var10 : new Object[][]{{u.h.SHUFFLE, 30.0F}, {u.h.PREVIOUS, 56.0F}, {u.h.NEXT, 110.0F}, {u.h.REPEAT, 136.0F}, {u.h.MUTE, 157.0F}}) {
                  if (Math.abs(var1 - (Float)var10[1]) <= 10.0F) {
                     return (u.h)var10[0];
                  }
               }

               if (var1 >= 163.0F && var1 <= 209.0F) {
                  return u.h.VOLUME;
               }
            }
         }

         if (Math.abs(var2 - 49.0F) <= 6.0F && var1 >= this.progressX0 - 5.0F && var1 <= this.progressX0 + this.progressW + 5.0F && var4.can(16)) {
            return u.h.PROGRESS;
         } else {
            return var5.art && var1 >= 9.0F && var1 <= 55.0F && var2 >= 9.0F && var2 <= 55.0F ? u.h.ART : u.h.NONE;
         }
      } else {
         return u.h.NONE;
      }
   }

   boolean down(float var1, float var2, float var3, s var4, u.z var5) {
      u.h var6 = this.hitAt(var1, var2, var3, var4, var5);
      switch (var6) {
         case NONE:
            return false;
         case ART:
         case PLAY:
            var4.togglePlay();
            break;
         case SHUFFLE:
            if (!var4.can(32)) {
               return true;
            }

            var4.toggleShuffle();
            break;
         case PREVIOUS:
            var4.previous();
            break;
         case NEXT:
            var4.next();
            break;
         case REPEAT:
            if (!var4.can(64)) {
               return true;
            }

            var4.cycleRepeat();
            break;
         case MUTE:
            if (var4.volume() < 0.0F) {
               return true;
            }

            var4.toggleMute();
            break;
         case VOLUME:
            if (var4.volume() < 0.0F) {
               return true;
            }

            this.draggingVolume = true;
            this.volumeAt(var1, var4);
            return true;
         case PROGRESS:
            this.draggingProgress = true;
            this.dragPosition = this.positionAt(var1, var4);
            B0.m47(dev.uwuclient.or.h.CLICK, 1.1F, 0.6F);
            return true;
      }

      this.press[var6.ordinal()].impulse(14.0F);
      B0.m47(dev.uwuclient.or.h.CLICK, var6 != u.h.PLAY && var6 != u.h.ART ? 1.12F : 1.0F, 0.75F);
      return true;
   }

   void drag(float var1, float var2, s var3) {
      if (this.draggingProgress) {
         this.dragPosition = this.positionAt(var1, var3);
      } else if (this.draggingVolume) {
         this.volumeAt(var1, var3);
      }
   }

   void up(float var1, float var2, s var3) {
      if (this.draggingProgress) {
         if (!Float.isNaN(var1)) {
            this.dragPosition = this.positionAt(var1, var3);
         }

         var3.seek(this.dragPosition);
         B0.m47(dev.uwuclient.or.h.TAB, 1.05F, 0.7F);
      }

      this.draggingProgress = false;
      this.draggingVolume = false;
      this.dragPosition = -1.0;
   }

   boolean scroll(float var1, float var2, double var3, float var5, s var6, u.z var7, float var8) {
      u.h var9 = this.hitAt(var1, var2, var5, var6, var7);
      if ((var9 == u.h.VOLUME || var9 == u.h.MUTE) && var6.volume() >= 0.0F) {
         var6.setVolume(var6.volume() + (float)Math.signum(var3) * var8);
         this.tick(var6);
         return true;
      } else if (var9 == u.h.PROGRESS) {
         var6.seek(var6.position() + Math.signum(var3) * 5000.0);
         B0.m47(dev.uwuclient.or.h.SLIDER_TICK, 1.0F, 0.6F);
         return true;
      } else {
         return false;
      }
   }

   boolean busy() {
      return this.draggingProgress || this.draggingVolume;
   }

   String hint(float var1, float var2, float var3, s var4, u.z var5) {
      return switch (this.hitAt(var1, var2, var3, var4, var5)) {
         case NONE -> null;
         default -> "Click to control your music  ·  Drag the card to move it";
         case MUTE, VOLUME -> "Drag or scroll to change the volume  ·  Click the speaker to mute";
         case PROGRESS -> "Click or drag to jump  ·  Scroll to skip 5 seconds";
      };
   }

   private double positionAt(float var1, s var2) {
      float var3 = (var1 - this.progressX0) / Math.max(1.0F, this.progressW);
      return Math.max(0.0F, Math.min(1.0F, var3)) * (float)var2.duration();
   }

   private void volumeAt(float var1, s var2) {
      float var3 = Math.max(0.0F, Math.min(1.0F, (var1 - 167.0F) / 38.0F));
      var3 = Math.round(var3 * 100.0F) / 100.0F;
      var2.setVolume(var3);
      this.tick(var2);
   }

   private void tick(s var1) {
      float var2 = Math.round(var1.volume() * 20.0F) / 20.0F;
      if (var2 != this.lastVolumeTick) {
         this.lastVolumeTick = var2;
         B0.m47(dev.uwuclient.or.h.SLIDER_TICK, 0.85F + 0.45F * var2, 0.8F);
      }
   }

   static String time(double var0) {
      long var2 = Math.max(0L, (long)(var0 / 1000.0));
      return var2 >= 3600L
         ? String.format(Locale.ROOT, "%d:%02d:%02d", var2 / 3600L, var2 / 60L % 60L, var2 % 60L)
         : String.format(Locale.ROOT, "%d:%02d", var2 / 60L, var2 % 60L);
   }

   private static float ease(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   static enum h {
      NONE,
      ART,
      SHUFFLE,
      PREVIOUS,
      PLAY,
      NEXT,
      REPEAT,
      MUTE,
      VOLUME,
      PROGRESS;
   }

   static final class z {
      boolean art = true;
      boolean visualizer = true;
      boolean albumColors;
      boolean shadow;
   }
}
