package dev.uwuclient.ok;

import dev.uwuclient.qo;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class f {
   private static final float TOP = 150.0F;
   static final float GAP = 16.0F;
   private static final int OVERVIEW = 0;
   private static final int FRIENDS = 1;
   private static int lastView = 0;
   private final r hero = new r();
   private final a tiles = new a();
   private final z activity = new z();
   private final y journey = new y();
   private final k playstyle = new k();
   private final m sky = new m();
   private final g records = new g();
   private final e friends = new e();
   private final l.a views = new l.a(new String[]{"Overview", "Friends"}, new String[]{"chart-spline", "users-round"});
   private final dev.uwuclient.ex.z view = dev.uwuclient.ex.z.smooth(0.0F);
   private float friendsAt = -100.0F;
   private final dev.uwuclient.ex.z scroll = dev.uwuclient.ex.z.smooth(0.0F);
   private final dev.uwuclient.ex.z settingsHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final Object settingsKey = new Object();
   private final dev.uwuclient.ex.z cardHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final Object cardKey = new Object();
   private boolean capture;
   private float savedAt = -100.0F;
   private float flashAt = -100.0F;
   private boolean saveFailed;
   private float scrollTarget;
   private float maxScroll;
   private float enterTime = -100.0F;
   private float exitTime = -100.0F;
   private boolean shown;
   private int direction;
   private b snapshot;
   private float snapshotAt = -100.0F;
   private float columnX;
   private float columnY;
   private float columnW;
   private float columnH;
   private float settingsX;
   private float settingsY;
   private float settingsW;
   private float cardX;
   private float cardY;
   private float cardW;
   private float cardH;
   private float heroX;
   private float heroY;
   private float heroW;
   private float heroH;

   public void show(float var1, int var2, float var3) {
      if (!this.shown) {
         this.shown = true;
         this.direction = var2;
         this.enterTime = var1 + var3;
         this.scroll.snap(0.0F);
         this.scrollTarget = 0.0F;
         this.snapshot = null;
         this.hero.enter(this.enterTime);
         this.activity.enter(this.enterTime);
         this.playstyle.enter();
         this.views.select(lastView);
         this.view.snap(lastView);
         if (lastView == 1) {
            this.friendsAt = this.enterTime;
            this.friends.enter(this.enterTime);
         }
      }
   }

   public void hide(float var1, int var2) {
      if (this.shown) {
         this.shown = false;
         this.direction = var2;
         this.exitTime = var1;
         this.friends.leave();
      }
   }

   public boolean shown() {
      return this.shown;
   }

   public static String orbitLine() {
      p var0 = h.lifetime(B0.m418());
      return "Level " + h.level(var0.play) + "  ·  " + B0.m410(var0.play) + " played";
   }

   public float[] settingsOrigin() {
      return new float[]{this.heroX, this.heroY, this.heroW};
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, boolean var4) {
      float var5 = var1.time;
      float var6 = this.shown ? 0.0F : (var5 - this.exitTime) * dev.uwuclient.ex.t.MENU.speed() / 0.18F;
      if ((this.shown || !(var6 >= 1.0F)) && !(var2 <= 0.01F)) {
         w var7 = var1.canvas;
         float var8 = var4 ? smooth((var2 - 0.45F) / 0.4F) : smooth(var2 * 1.6F - 0.3F);
         float var9 = var8 * var3 * (this.shown ? 1.0F : 1.0F - dev.uwuclient.ex.s.CUBIC_OUT.apply(i.clamp01(var6)));
         if (!(var9 <= 0.005F)) {
            float var10 = (var5 - this.enterTime) * dev.uwuclient.ex.t.CASCADE.speed();
            if (var5 - this.snapshotAt > 0.25F || this.snapshot == null) {
               this.snapshot = b.take();
               this.snapshotAt = var5;
            }

            b var11 = this.snapshot;
            boolean var12 = this.shown && !var1.masked() && var2 > 0.95F && var3 > 0.95F;
            float var13 = var7.width();
            float var14 = var7.height();
            float var15 = Math.max(32.0F, Math.min(72.0F, var13 * 0.045F));
            float var16 = var13 - var15 * 2.0F;
            float var17 = var14 - 150.0F - 46.0F;
            float var18 = this.shown
               ? this.direction * 30 * (1.0F - dev.uwuclient.ex.s.EMPHASIZED.apply(i.clamp01(var10 / 0.5F)))
               : -this.direction * 26 * var6;
            var7.pushAlpha(var9);
            var7.push();
            var7.translate(var18, 0.0F);
            this.header(var1, var7, var11, var15, var13, smooth((var2 - 0.5F) / 0.5F), var5, var12);
            this.heroW = Math.max(270.0F, Math.min(350.0F, var16 * 0.28F));
            this.heroX = var15;
            this.heroY = 150.0F;
            this.heroH = var17;
            float var19 = dev.uwuclient.ex.s.EMPHASIZED.apply(i.clamp01(var10 / 0.55F));
            var7.push();
            var7.translate(0.0F, (1.0F - var19) * 18.0F);
            var7.pushAlpha(var19);
            this.hero.render(var1, var11, this.heroX, this.heroY, this.heroW, this.heroH, var19, var5, var12 && !this.capture);
            if (this.capture && var19 > 0.999F && var18 == 0.0F && var9 > 0.999F) {
               c.capture(this.heroX, this.heroY, this.heroW, this.heroH, 18.0F, var7.pixelScale());
               this.capture = false;
               this.flashAt = var5;
            }

            float var20 = var5 > this.flashAt ? 1.0F - i.clamp01((var5 - this.flashAt) / 0.5F) : 0.0F;
            if (var20 > 0.0F) {
               var7.roundRect(this.heroX, this.heroY, this.heroW, this.heroH, 18.0F, v.withAlpha(-1, 0.35F * var20 * var20));
            }

            var7.popAlpha();
            var7.pop();
            this.columnX = var15 + this.heroW + 16.0F + 2.0F;
            this.columnW = var13 - var15 - this.columnX;
            this.columnY = 150.0F;
            this.columnH = var17;
            float var21 = this.view.target(this.views.selected()).update(dev.uwuclient.ex.t.MENU.dt(var1.dt));
            if (var21 < 0.999F) {
               var7.pushAlpha(1.0F - var21);
               var7.push();
               var7.translate(-var21 * 40.0F, 0.0F);
               this.column(var1, var7, var11, var5, var10, var12 && var21 < 0.05F);
               var7.pop();
               var7.popAlpha();
            }

            if (var21 > 0.001F) {
               var7.pushAlpha(var21);
               var7.push();
               var7.translate((1.0F - var21) * 40.0F, 0.0F);
               float var22 = Math.min(var10, (var5 - this.friendsAt) * dev.uwuclient.ex.t.CASCADE.speed());
               this.friends.render(var1, this.columnX, this.columnY, this.columnW, this.columnH, var22, var12 && var21 > 0.95F);
               var7.pop();
               var7.popAlpha();
            }

            var7.pop();
            if (this.maxScroll > 1.0F && var21 < 0.5F) {
               float var28 = this.scroll.value();
               float var23 = var17 - 20.0F;
               float var24 = var17 + this.maxScroll;
               float var25 = Math.max(36.0F, var23 * var17 / var24);
               float var26 = 160.0F + (var23 - var25) * (var28 / this.maxScroll);
               float var27 = this.columnX + this.columnW + Math.min(20.0F, var15 * 0.4F);
               var7.roundRect(var27 - 1.5F, var26, 3.0F, var25, 1.5F, v.withAlpha(-1, 0.18F * (1.0F - var21 * 2.0F)));
            }

            String var29 = this.views.selected() == 1
               ? "Type a name and press Enter  ·  Middle-click a player in game to add them  ·  Esc for the orbit"
               : (
                  dev.uwuclient.eb.y.PROFILE.photoPortrait()
                     ? "Click your photo to change it  ·  Scroll for more  ·  Esc for the orbit"
                     : "Drag your model to turn it  ·  Scroll for more  ·  Esc for the orbit"
               );
            var7.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var29,
               var13 / 2.0F,
               var14 - 24.0F,
               10.5F,
               v.withAlpha(dev.uwuclient.e7.w.TEXT_3, smooth((var2 - 0.5F) / 0.5F)),
               dev.uwuclient.er.o.b.CENTER,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var7.popAlpha();
         }
      }
   }

   private void column(dev.uwuclient.e7.e.s var1, w var2, b var3, float var4, float var5, boolean var6) {
      float var7 = this.columnX;
      float var8 = this.columnW;
      boolean var9 = var8 < 700.0F;
      float var10 = var9 ? var8 : (var8 - 16.0F) * 0.58F;
      float var11 = var9 ? var8 : var8 - 16.0F - var10;
      float var12 = 286.0F;
      float var13 = 244.0F;
      float var14 = 448.0F + (var9 ? var12 * 2.0F + 16.0F : var12) + 16.0F + (var9 ? var13 * 2.0F + 16.0F : var13) + 6.0F;
      this.maxScroll = Math.max(0.0F, var14 - this.columnH);
      this.scrollTarget = Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget));
      float var15 = this.scroll.target(this.scrollTarget).update(dev.uwuclient.ex.t.MENU.dt(var1.dt));
      float var16 = this.columnY;
      float var17 = this.columnY + this.columnH;
      var2.pushClip(var7 - 30.0F, var16 - 14.0F, var8 + 60.0F, this.columnH + 28.0F);
      float var18 = var16 - var15;
      if (this.visible(var18, 124.0F, var16, var17)) {
         var2.pushAlpha(this.fade(var18, 124.0F, var16, var17));
         this.tiles.render(var1, var3, var7, var18, var8, var5, var6 && this.inside(var1, var18, 124.0F, var16, var17));
         var2.popAlpha();
      }

      var18 += 140.0F;
      if (this.begin(var2, var18, 292.0F, var16, var17, var5, 0.16F)) {
         this.activity.render(var1, var3, var7, var18, var8, var4, var6 && this.inside(var1, var18, 292.0F, var16, var17));
         this.end(var2);
      }

      var18 += 308.0F;
      float var21 = var9 ? var7 : var7 + var10 + 16.0F;
      float var22 = var9 ? var18 + var12 + 16.0F : var18;
      if (this.begin(var2, var18, var12, var16, var17, var5, 0.24F)) {
         this.journey.render(var1, var3, var7, var18, var10, var12, var4, var5 - 0.24F, var6 && this.inside(var1, var18, var12, var16, var17));
         this.end(var2);
      }

      if (this.begin(var2, var22, var12, var16, var17, var5, 0.3F)) {
         this.playstyle.render(var1, var3, var21, var22, var11, var12, var4, var5 - 0.3F, var6 && this.inside(var1, var22, var12, var16, var17));
         this.end(var2);
      }

      var18 = (var9 ? var22 : var18) + var12 + 16.0F;
      float var25 = var9 ? var7 : var7 + var10 + 16.0F;
      float var26 = var9 ? var18 + var13 + 16.0F : var18;
      if (this.begin(var2, var18, var13, var16, var17, var5, 0.36F)) {
         this.sky.render(var1, var3, var7, var18, var10, var13, var4, var5 - 0.36F, var6 && this.inside(var1, var18, var13, var16, var17));
         this.end(var2);
      }

      if (this.begin(var2, var26, var13, var16, var17, var5, 0.42F)) {
         this.records.render(var1, var3, var25, var26, var11, var13, var5 - 0.42F, var6 && this.inside(var1, var26, var13, var16, var17));
         this.end(var2);
      }

      var2.popClip();
   }

   private boolean begin(w var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      if (!this.visible(var2, var3, var4, var5)) {
         return false;
      } else {
         float var8 = dev.uwuclient.ex.s.EMPHASIZED.apply(i.clamp01((var6 - var7) / 0.55F));
         if (var8 <= 0.005F) {
            return false;
         } else {
            var1.push();
            var1.translate(0.0F, (1.0F - var8) * 18.0F);
            var1.pushAlpha(var8 * this.fade(var2, var3, var4, var5));
            return true;
         }
      }
   }

   private void end(w var1) {
      var1.popAlpha();
      var1.pop();
   }

   private boolean visible(float var1, float var2, float var3, float var4) {
      return var1 + var2 > var3 - 14.0F && var1 < var4 + 14.0F;
   }

   private float fade(float var1, float var2, float var3, float var4) {
      float var5 = Math.min(var1 + var2 - var3 + 14.0F, var4 - var1);
      return smooth(var5 / 90.0F);
   }

   private boolean inside(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, float var5) {
      return var1.mouseY >= Math.max(var2, var4 - 6.0F) && var1.mouseY <= Math.min(var2 + var3, var5 + 6.0F);
   }

   private void header(dev.uwuclient.e7.e.s var1, w var2, b var3, float var4, float var5, float var6, float var7, boolean var8) {
      if (!(var6 <= 0.01F)) {
         float var9 = (1.0F - var6) * 10.0F;
         var2.pushAlpha(var6);
         var2.text(
            dev.uwuclient.er.o.y.BOLD,
            dev.uwuclient.eb.b.PROFILE.displayName,
            var4,
            82.0F + var9,
            28.0F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.TOP,
            -0.01F
         );
         var2.text(dev.uwuclient.er.o.y.REGULAR, dev.uwuclient.eb.b.PROFILE.tagline, var4, 118.0F + var9, 13.0F, dev.uwuclient.e7.w.TEXT_2);
         float var10 = 30.0F;
         float var11 = 104.0F + var9;
         this.settingsX = var5 - var4 - var10;
         this.settingsY = var11 - var10 / 2.0F;
         this.settingsW = var10;
         boolean var12 = var8 && var1.hover(this.settingsKey, this.settingsX, this.settingsY, var10, var10, dev.uwuclient.e7.e.s.a.HAND);
         float var13 = this.settingsHover.target(var12 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var2.circle(this.settingsX + var10 / 2.0F, var11, var10 / 2.0F, v.withAlpha(-1, 0.05F + 0.08F * var13));
         var2.roundRectOutline(this.settingsX, this.settingsY, var10, var10, var10 / 2.0F, 1.0F, v.lerp(352321535, 822083583, var13));
         var2.push();
         var2.rotateAround(var13 * 0.6F, this.settingsX + var10 / 2.0F, var11);
         var2.icon("settings", this.settingsX + var10 / 2.0F, var11, 14.0F, v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var13));
         var2.pop();
         if (c.takeSaved() != null) {
            this.savedAt = var7;
            this.saveFailed = false;
         }

         if (c.takeFailed()) {
            this.savedAt = var7;
            this.saveFailed = true;
         }

         boolean var14 = var7 - this.savedAt < 2.4F;
         String var15 = var14 ? (this.saveFailed ? "Could not save" : "Saved to screenshots") : "Save card";
         String var16 = var14 ? (this.saveFailed ? "circle-alert" : "check") : "image-down";
         this.cardW = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var15, 11.5F) + 44.0F;
         this.cardH = 30.0F;
         this.cardX = this.settingsX - 10.0F - this.cardW;
         this.cardY = var11 - this.cardH / 2.0F;
         boolean var17 = var8 && var1.hover(this.cardKey, this.cardX, this.cardY, this.cardW, this.cardH, dev.uwuclient.e7.e.s.a.HAND);
         float var18 = this.cardHover.target(var17 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         if (var18 > 0.01F || var14) {
            var2.glow(
               this.cardX,
               this.cardY,
               this.cardW,
               this.cardH,
               this.cardH / 2.0F,
               14.0F,
               v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.3F * Math.max(var18, var14 ? 1.0F : 0.0F))
            );
         }

         var2.roundRectGradient(
            this.cardX,
            this.cardY,
            this.cardW,
            this.cardH,
            this.cardH / 2.0F,
            0.0F,
            v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.7F + 0.3F * var18),
            v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.7F + 0.3F * var18)
         );
         var2.roundRectOutline(this.cardX, this.cardY, this.cardW, this.cardH, this.cardH / 2.0F, 1.0F, 872415231);
         var2.icon(var16, this.cardX + 18.0F, var11, 13.0F, dev.uwuclient.e7.w.TEXT);
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var15,
            this.cardX + 32.0F,
            var11,
            11.5F,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         float var19 = this.cardX - 10.0F;
         d.z var20 = var3.live;
         boolean var22 = var20 != null;
         String var21;
         if (var22) {
            var21 = B0.m34(dev.uwuclient.er.o.y.MEDIUM, var20.place, 11.5F, 200.0F, 0.0F) + "  ·  " + B0.m410(var20.totals.play);
         } else {
            long var23 = 0L;

            for (d.p var26 : var3.data.places.values()) {
               var23 = Math.max(var23, var26.last);
            }

            var21 = var23 == 0L
               ? "Not played with uwu client yet"
               : "Last played " + B0.m91(LocalDate.ofInstant(Instant.ofEpochMilli(var23), ZoneId.systemDefault()));
         }

         float var30 = var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, var21, 11.5F);
         float var24 = var30 + (var22 ? 34 : 22);
         float var31 = 30.0F;
         float var32 = var19 - var24;
         float var27 = var4
            + Math.max(
               var2.textWidth(dev.uwuclient.er.o.y.BOLD, dev.uwuclient.eb.b.PROFILE.displayName, 28.0F),
               var2.textWidth(dev.uwuclient.er.o.y.REGULAR, dev.uwuclient.eb.b.PROFILE.tagline, 13.0F)
            )
            + 28.0F;
         boolean var28 = var32 - 12.0F - this.views.width() >= var27;
         this.views.render(var1, var28 ? var32 - 12.0F : var19, var11, var8);
         if (!var28) {
            var2.popAlpha();
         } else {
            var2.roundRect(var32, var11 - var31 / 2.0F, var24, var31, var31 / 2.0F, 285212671);
            var2.roundRectOutline(var32, var11 - var31 / 2.0F, var24, var31, var31 / 2.0F, 1.0F, 352321535);
            if (var22) {
               float var29 = dev.uwuclient.ex.t.reduced() ? 0.8F : 0.55F + 0.45F * (float)Math.sin(var7 * 3.2F);
               var2.glowCircle(var32 + 15.0F, var11, 2.8F, 7.0F, v.withAlpha(dev.uwuclient.e7.w.PINK, 0.5F * var29));
               var2.circle(var32 + 15.0F, var11, 2.8F, v.lerp(dev.uwuclient.e7.w.MAGENTA, dev.uwuclient.e7.w.PINK, var29));
            }

            var2.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var21,
               var19 - 11.0F,
               var11,
               11.5F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.RIGHT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            var2.popAlpha();
         }
      }
   }

   public f.t mouseDown(float var1, float var2, int var3, float var4) {
      if (!this.shown) {
         return f.t.NONE;
      } else if (var1 >= this.settingsX && var1 <= this.settingsX + this.settingsW && var2 >= this.settingsY && var2 <= this.settingsY + this.settingsW) {
         return f.t.SETTINGS;
      } else if (var1 >= this.cardX && var1 <= this.cardX + this.cardW && var2 >= this.cardY && var2 <= this.cardY + this.cardH) {
         this.capture = true;
         B0.m37(dev.uwuclient.or.h.CLICK);
         return f.t.CONSUMED;
      } else if (this.views.mouseDown(var1, var2)) {
         this.switchView(var4);
         return f.t.CONSUMED;
      } else {
         boolean var5 = this.views.selected() == 1;
         if (var5 && this.friends.mouseDown(var1, var2, var3)) {
            return f.t.CONSUMED;
         } else if (var3 == 0 && this.hero.mouseDown(var1, var2, var4)) {
            return f.t.CONSUMED;
         } else if (var1 >= this.columnX && var1 <= this.columnX + this.columnW && var2 >= this.columnY && var2 <= this.columnY + this.columnH) {
            return !var5 && !this.activity.mouseDown(var1, var2) ? f.t.NONE : f.t.CONSUMED;
         } else {
            return f.t.NONE;
         }
      }
   }

   private void switchView(float var1) {
      lastView = this.views.selected();
      if (lastView == 1) {
         this.friendsAt = var1;
         this.friends.enter(var1);
      } else {
         this.friends.leave();
      }
   }

   public void mouseDrag(float var1, float var2) {
      this.hero.mouseDrag(var1);
      this.friends.mouseDrag(var1, var2);
   }

   public void mouseUp(float var1, float var2, float var3) {
      this.hero.mouseUp(var3);
      this.friends.mouseUp();
   }

   public boolean keyPressed(int var1, boolean var2, boolean var3, float var4) {
      return this.shown && this.views.selected() == 1 && this.friends.keyPressed(var1, var2);
   }

   public boolean charTyped(int var1, float var2) {
      return this.shown && this.views.selected() == 1 && this.friends.charTyped(var1);
   }

   public boolean scroll(double var1) {
      if (this.shown && this.views.selected() == 1) {
         return this.friends.scroll(var1);
      } else if (this.shown && !(this.maxScroll <= 0.0F)) {
         this.scrollTarget = (float)Math.max(0.0, Math.min((double)this.maxScroll, this.scrollTarget - var1 * 64.0));
         return true;
      } else {
         return false;
      }
   }

   public void dev(String var1, String var2) {
      switch (var1) {
         case "scroll":
            this.scrollTarget = Float.parseFloat(var2);
            this.scroll.snap(Math.max(0.0F, Math.min(this.maxScroll, this.scrollTarget)));
            break;
         case "view":
            this.views.select(var2.equals("friends") ? 1 : 0);
            this.switchView(dev.uwuclient.er.t.get().time());
            break;
         case "friends":
            String[] var10 = var2.split(";", 2);
            this.friends.dev(var10[0], var10.length > 1 ? var10[1] : "");
            break;
         case "metric":
            this.activity.select(Integer.parseInt(var2), -1);
            break;
         case "range":
            this.activity.select(-1, Integer.parseInt(var2));
            break;
         case "dump":
            d var9 = B0.m418();
            p var6 = var9.days.getOrDefault(B0.m419(), new p());
            o var7 = B0.m412();
            qo.LOGGER
               .info(
                  "Profile today: play {}s, distance {} (foot {}, sprint {}, fly {}), broken {}, placed {}, hits {}, kills {}+{}, deaths {}, chat {}; sessions {}, places {}, top speed {}, route {} points / {} blocks / {} marks, imported {} ({} worlds)",
                  new Object[]{
                     Math.round(var6.play),
                     Math.round(var6.distance()),
                     Math.round(var6.foot),
                     Math.round(var6.sprint),
                     Math.round(var6.fly),
                     var6.broken,
                     var6.placed,
                     var6.hits,
                     var6.kills,
                     var6.mobKills,
                     var6.deaths,
                     var6.chat,
                     var9.sessions.size(),
                     var9.places.size(),
                     Math.round(var9.topSpeed * 10.0) / 10.0,
                     var7 == null ? 0 : var7.points(),
                     var7 == null ? 0L : Math.round(var7.length()),
                     var7 == null ? 0 : var7.marks.size(),
                     var9.imported,
                     var9.importedWorlds
                  }
               );
            class_746 var8 = class_310.method_1551().field_1724;
            if (var8 != null) {
               qo.LOGGER
                  .info(
                     "Profile: you are at {} (flying {}, on ground {})", new Object[]{var8.method_73189(), var8.method_31549().field_7479, var8.method_24828()}
                  );
            }
            break;
         case "stats":
            dev.uwuclient.er.t.c var5 = dev.uwuclient.er.t.get().stats();
            qo.LOGGER
               .info(
                  "Profile page: {} quads, {} batches, {} passes, {} ms on the CPU",
                  new Object[]{var5.quads, var5.batches, var5.passes, String.format(Locale.ROOT, "%.2f", var5.cpuMillis)}
               );
      }
   }

   private static float smooth(float var0) {
      var0 = var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static enum t {
      NONE,
      CONSUMED,
      SETTINGS;
   }
}
