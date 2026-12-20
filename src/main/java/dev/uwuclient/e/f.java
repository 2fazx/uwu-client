package dev.uwuclient.e;

import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import net.minecraft.class_156;

public final class f {
   public static final float HEIGHT = 348.0F;
   private static final String[] LABELS = new String[]{"Top", "Karaoke", "Together", "Lyrics", "Player"};
   private static final float TILE_H = 60.0F;
   private static final float TILES_Y = 54.0F;
   private static final float STAGE_Y = 156.0F;
   private static final float STAGE_H = 184.0F;
   private final dev.uwuclient.e.a module;
   private final u player = new u();
   private final u.z playerStyle = new u.z();
   private final n lyrics = new n();
   private final n.h lyricsStyle = new n.h();
   private final n cardLyrics = new n();
   private final n.h cardLyricsStyle = new n.h();
   private final t<f.s> ground = new t<>();
   private final d<f.s> groundWords = new d<>();
   private final f.y wordPlacer = new f.y();
   private boolean spelling;
   private final dev.uwuclient.e.y.p groundLook = new dev.uwuclient.e.y.p();
   private final f.a groundPlacer = new f.a();
   private float pan;
   private boolean lastSky;
   private final dev.uwuclient.ex.z[] tileHover = new dev.uwuclient.ex.z[LABELS.length];
   private final dev.uwuclient.ex.z openHover = dev.uwuclient.ex.z.smooth(0.0F);
   private final Object[] keys = new Object[LABELS.length + 2];
   private float x;
   private float y;
   private float w;
   private float cardX;
   private float cardY;
   private boolean interactive;
   private boolean pressedCard;
   private dev.uwuclient.e.s state;
   private final float[] open = new float[4];
   private float controls = 1.0F;
   private static final float HORIZON = 0.42F;
   private static final float GROUND_PAN = 1.6F;
   private static final float SKY_PAN = 0.3F;
   private static final float INNER = 12.0F;
   private static final float LYING = 0.3F;
   private static final float STAND_FOOT = 0.12F;

   public f(dev.uwuclient.e.a var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.tileHover.length; var2++) {
         this.tileHover[var2] = dev.uwuclient.ex.z.smooth(0.0F);
      }

      for (int var3 = 0; var3 < this.keys.length; var3++) {
         this.keys[var3] = new Object();
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      w var6 = var1.canvas;
      q var7 = q.get();
      var7.keepAlive(this.module.visualizer.enabled());
      var7.frame();
      dev.uwuclient.e.s var8 = var7.pick(true);
      this.state = var8;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a layout", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(
         dev.uwuclient.er.o.y.REGULAR, "Open the chat to move both parts, or to press play right there.", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2
      );
      int var9 = this.selected();
      float var10 = (var4 - 32.0F) / 5.0F;

      for (int var11 = 0; var11 < LABELS.length; var11++) {
         float var12 = var2 + var11 * (var10 + 8.0F);
         float var13 = var3 + 54.0F;
         boolean var14 = var5 && var1.hover(this.keys[var11], var12, var13, var10, 80.0F, dev.uwuclient.e7.e.s.a.HAND);
         float var15 = this.tileHover[var11].target(var14 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         boolean var16 = var11 == var9;
         if (var16) {
            var6.glow(var12, var13, var10, 60.0F, 9.0F, 16.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.3F));
         }

         var6.roundRectGradient(var12, var13, var10, 60.0F, 9.0F, 90.0F, v.lerp(B0.m32(-15068109), B0.m32(-14476478), var15), B0.m32(-16053995));
         var6.roundRectOutline(var12, var13, var10, 60.0F, 9.0F, 1.0F, var16 ? B0.m32(-4222985) : v.lerp(B0.m32(482713077), B0.m32(1086692853), var15));
         this.schematic(var6, var11, var12, var13, var10, 60.0F, var16 ? 1.0F : 0.55F + 0.3F * var15);
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            LABELS[var11],
            var12 + var10 / 2.0F,
            var13 + 60.0F + 11.0F,
            10.5F,
            var16 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var15),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      this.stage(var1, var6, var8, var2, var3 + 156.0F, var4, 184.0F);
   }

   private void schematic(w var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      int var8 = v.withAlpha(-1, 0.9F * var7);
      int var9 = v.withAlpha(-1, 0.38F * var7);
      boolean var10 = this.module.place.is("In the world");
      boolean var11 = var2 == 0 || var2 == 3;
      boolean var12 = var2 == 1;
      if (var10 && var2 != 4 && this.module.inSky()) {
         float var15 = var4 + var6 * 0.72F;
         var1.rect(var3 + 3.0F, var15, var5 - 6.0F, 0.8F, v.withAlpha(B0.m32(-3826187), 0.22F * var7));
         var1.glowCircle(var3 + var5 * 0.38F, var4 + var6 * 0.3F, var5 * 0.14F, 10.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.2F * var7));
         var1.roundRect(var3 + var5 * 0.2F, var4 + var6 * 0.27F, var5 * 0.36F, 3.4F, 1.7F, var8);
         var1.roundRect(var3 + var5 * 0.4F, var4 + var6 * 0.5F, var5 * 0.26F, 3.0F, 1.5F, var9);
      } else if (var10 && var2 != 4) {
         float var14 = var4 + var6 * 0.36F;
         var1.rect(var3 + 3.0F, var14, var5 - 6.0F, 0.8F, v.withAlpha(B0.m32(-3826187), 0.22F * var7));
         var1.glowCircle(var3 + var5 * 0.32F, var4 + var6 * 0.6F, var5 * 0.12F, 10.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.2F * var7));
         this.standingBar(var1, var3 + var5 * 0.33F, var4 + var6 * 0.66F, var5 * 0.24F, 4.0F, var7, var8);
         this.standingBar(var1, var3 + var5 * 0.66F, var4 + var6 * 0.66F, var5 * 0.17F, 4.0F, var7, var9);
         if (this.module.groundAndSky()) {
            var1.roundRect(var3 + var5 * 0.46F, var4 + var6 * 0.15F, var5 * 0.3F, 2.6F, 1.3F, var9);
         }
      } else if (var11 || var12) {
         float var13 = var11 ? var4 + 9.0F : var4 + var6 - 19.0F;
         var1.roundRect(var3 + var5 * 0.27F, var13, var5 * 0.46F, 3.2F, 1.6F, var8);
         var1.roundRect(var3 + var5 * 0.34F, var13 + 6.0F, var5 * 0.32F, 2.4F, 1.2F, var9);
      }

      if (var2 == 0 || var2 == 4) {
         this.miniCard(var1, var3 + var5 - 34.0F, var4 + var6 - 17.0F, 29.0F, 12.0F, var7, false);
      } else if (var2 == 1) {
         this.miniCard(var1, var3 + var5 - 34.0F, var4 + var6 * 0.36F, 29.0F, 12.0F, var7, false);
      } else if (var2 == 2) {
         this.miniCard(var1, var3 + var5 - 38.0F, var4 + var6 * 0.3F, 33.0F, var10 ? 12.0F : 25.0F, var7, !var10);
      }
   }

   private void standingBar(w var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      var1.roundRect(var2 - var4 / 2.0F - 1.0F, var3 - 0.4F, var4 + 2.0F, 1.6F, 0.8F, v.withAlpha(B0.m32(-16317425), 0.5F * var6));
      var1.roundRect(var2 - var4 / 2.0F, var3 - var5 - 1.2F, var4, var5, var5 / 2.0F, var7);
   }

   private void miniCard(w var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      var1.roundRect(var2, var3, var4, var5, 3.0F, v.withAlpha(B0.m32(-13950384), 0.95F * var6));
      var1.roundRectOutline(var2, var3, var4, var5, 3.0F, 0.8F, v.withAlpha(B0.m32(-4222985), 0.45F * var6));
      var1.roundRectGradient(
         var2 + 2.0F, var3 + 2.0F, 8.0F, 8.0F, 1.6F, 135.0F, v.withAlpha(dev.uwuclient.e7.w.INDIGO, var6), v.withAlpha(dev.uwuclient.e7.w.MAGENTA, var6)
      );
      var1.roundRect(var2 + 12.0F, var3 + 3.0F, var4 - 15.0F, 1.6F, 0.8F, v.withAlpha(-1, 0.8F * var6));
      var1.roundRect(var2 + 12.0F, var3 + 6.5F, (var4 - 15.0F) * 0.6F, 1.4F, 0.7F, v.withAlpha(-1, 0.35F * var6));
      if (var7) {
         var1.rect(var2 + 2.0F, var3 + 12.5F, var4 - 4.0F, 0.6F, v.withAlpha(-1, 0.12F * var6));
         var1.roundRect(var2 + 3.0F, var3 + 15.0F, var4 - 9.0F, 2.2F, 1.1F, v.withAlpha(-1, 0.85F * var6));
         var1.roundRect(var2 + 3.0F, var3 + 19.5F, (var4 - 9.0F) * 0.7F, 1.8F, 0.9F, v.withAlpha(-1, 0.35F * var6));
      }
   }

   private void stage(dev.uwuclient.e7.e.s var1, w var2, dev.uwuclient.e.s var3, float var4, float var5, float var6, float var7) {
      boolean var8 = this.module.inWorld();
      if (var8) {
         this.scene(var2, var4, var5, var6, var7, var1.dt, var1.time);
      } else {
         var2.roundRectGradient(var4, var5, var6, var7, 12.0F, 90.0F, B0.m32(-15265236), B0.m32(-16119788));
         var2.glowCircle(var4 + var6 * 0.3F, var5 + 26.0F, 70.0F, 90.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.07F));
      }

      var2.roundRectOutline(var4, var5, var6, var7, 12.0F, 1.0F, 385875967);
      boolean var9 = !var3.sample();
      String var10 = var9 ? "NOW PLAYING" : "PREVIEW";
      var2.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var10,
         var4 + 14.0F,
         var5 + 16.0F,
         8.5F,
         dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE,
         0.12F
      );
      if (var9) {
         var2.circle(
            var4 + 14.0F + var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var10, 8.5F, 0.12F) + 7.0F,
            var5 + 16.0F,
            2.2F,
            var3.playing() ? -7670328 : B0.m32(-8620647)
         );
      } else {
         this.openButton(var1, var2, var4 + var6 - 14.0F, var5 + 16.0F);
      }

      String var11 = this.module.layout.get();
      this.playerStyle.art = this.module.art.enabled();
      this.playerStyle.visualizer = this.module.visualizer.enabled();
      this.playerStyle.albumColors = this.module.colors.is("Album");
      this.playerStyle.shadow = false;
      int var12 = this.playerStyle.albumColors ? var3.accent() : dev.uwuclient.e7.w.PURPLE;
      float var13 = this.module.controls.is("Hidden") ? 0.0F : 1.0F;
      float var14 = var5 + 30.0F;
      float var15 = var5 + var7 - 12.0F;
      this.cardX = Float.NaN;
      if (var8) {
         boolean var25 = !var11.equals("Lyrics only");
         float var27 = u.height(var13);
         float var29 = var25 ? var6 - 216.0F - 24.0F : var6;
         this.written(var2, var3, var4, var5, var6, var7, var29, var12, var1.dt, var1.time);
         if (var25) {
            this.card(var1, var2, var3, var4 + var6 - 216.0F - 16.0F, var14 + Math.max(0.0F, (var15 - var14 - var27) / 2.0F), 216.0F, var27, var13);
         }
      } else if (var11.equals("Combined")) {
         n.h var24 = this.cardLyricsStyle;
         var24.width = 198.0F;
         var24.lines = Math.min(3, this.module.lines.intValue());
         var24.big = 13.5F;
         var24.small = 10.5F;
         var24.gap = 4.0F;
         var24.align = dev.uwuclient.er.o.b.LEFT;
         var24.sweep = this.module.sweep.enabled();
         var24.glow = this.module.glow.enabled();
         var24.accent = var12;
         float var26 = u.height(var13) + 9.0F + n.reservedHeight(var24) + 2.0F;
         float var28 = var4 + (var6 - 216.0F) / 2.0F;
         float var31 = var14 + Math.max(0.0F, (var15 - var14 - var26) / 2.0F);
         this.card(var1, var2, var3, var28, var31, 216.0F, var26, var13);
         float var33 = var31 + u.height(var13) + 4.5F - 2.0F;
         var2.rect(var28 + 9.0F, var33, 198.0F, 1.0F, 352321535);
         this.cardLyrics.render(var2, var28 + 9.0F, var33 + 4.5F + 1.0F, var24, var3, var1.dt, var1.time);
      } else {
         boolean var16 = !var11.equals("Player only");
         boolean var17 = !var11.equals("Lyrics only");
         float var18 = u.height(var13);
         if (var16) {
            n.h var19 = this.lyricsStyle;
            var19.width = var17 ? Math.min(330.0F, var6 - 216.0F - 64.0F) : Math.min(420.0F, var6 - 60.0F);
            var19.lines = Math.min(3, this.module.lines.intValue());
            var19.big = 15.0F;
            var19.small = 11.5F;
            var19.gap = 4.5F;
            var19.align = dev.uwuclient.er.o.b.CENTER;
            var19.sweep = this.module.sweep.enabled();
            var19.glow = this.module.glow.enabled();
            var19.accent = var12;
            var19.bottom = false;
            float var20 = var17 ? var4 + 20.0F : var4 + (var6 - var19.width) / 2.0F;
            float var21 = n.reservedHeight(var19);
            float var22 = var14 + Math.max(0.0F, (var15 - var14 - var21) / 2.0F);
            float var23 = this.lyrics.contentHeight(var19);
            var2.roundRect(var20 - 12.0F, var22 - 7.0F, var19.width + 24.0F, var23 + 14.0F, 12.0F, B0.m32(-1727132900));
            var2.roundRectOutline(var20 - 12.0F, var22 - 7.0F, var19.width + 24.0F, var23 + 14.0F, 12.0F, 1.0F, 318767103);
            this.lyrics.render(var2, var20, var22, var19, var3, var1.dt, var1.time);
         }

         if (var17) {
            float var30 = var16 ? var4 + var6 - 216.0F - 16.0F : var4 + (var6 - 216.0F) / 2.0F;
            float var32 = var14 + Math.max(0.0F, (var15 - var14 - var18) / 2.0F);
            this.card(var1, var2, var3, var30, var32, 216.0F, var18, var13);
         }
      }
   }

   private void card(dev.uwuclient.e7.e.s var1, w var2, dev.uwuclient.e.s var3, float var4, float var5, float var6, float var7, float var8) {
      var2.shadow(var4, var5, var6, var7, 11.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1426063360);
      var2.roundRect(var4, var5, var6, var7, 11.0F, B0.m32(-535819234));
      var2.roundRectCorners(var4, var5, var6, var7, 11.0F, 318767103, 150994943, 16777215, 16777215);
      var2.roundRectOutlineGradient(var4, var5, var6, var7, 11.0F, 1.0F, 90.0F, 654311423, 150994943);
      this.cardX = var4;
      this.cardY = var5;
      this.controls = var8;
      float var9 = Float.NaN;
      float var10 = Float.NaN;
      if (this.interactive && var1.inside(var4, var5, var6, var7)) {
         var9 = var1.mouseX - var4;
         var10 = var1.mouseY - var5;
         if (this.player.hitAt(var9, var10, var8, var3, this.playerStyle) != u.h.NONE) {
            var1.claim(this.keys[LABELS.length], dev.uwuclient.e7.e.s.a.HAND);
         }
      }

      var2.push();
      var2.translate(var4, var5);
      this.player.render(var2, var3, this.playerStyle, var8, var9, var10, var1.dt, var1.time);
      var2.pop();
   }

   private void scene(w var1, float var2, float var3, float var4, float var5, float var6, float var7) {
      this.pan = (float)(Math.sin(var7 * 0.42) * 20.0 + Math.sin(var7 * 0.17 + 1.3) * 8.0);
      float var8 = var3 + var5 * 0.42F;
      var1.pushClip(var2, var3, var4, var5, 12.0F);
      var1.roundRectGradient(var2, var3, var4, var8 - var3 + 1.0F, 0.0F, 90.0F, B0.m32(-15593942), B0.m32(-12175236));

      for (int var9 = 0; var9 < 18; var9++) {
         float var10 = var2 + floorMod(hash(var9) * var4 - this.pan * 0.12F, var4);
         float var11 = var3 + 8.0F + hash(var9 + 40) * (var8 - var3) * 0.62F;
         float var12 = 0.18F + 0.32F * (0.5F + 0.5F * (float)Math.sin(var7 * (1.1 + hash(var9 + 80)) + var9 * 2.1));
         var1.circle(var10, var11, 0.6F + hash(var9 + 120) * 0.6F, v.withAlpha(B0.m32(-923137), var12));
      }

      float var14 = var2 + var4 * 0.24F - this.pan * 0.15F;
      var1.glowCircle(var14, var8, 40.0F, 120.0F, B0.m32(952470783));
      var1.glowCircle(var14, var8 - 6.0F, 12.0F, 40.0F, B0.m32(822073074));
      this.hills(var1, var2, var4, var8, 6.0F, this.pan * 0.45F, B0.m32(-14016176), 0.0F, 1.4F);
      this.hills(var1, var2, var4, var8, 9.0F, this.pan * 0.8F, B0.m32(-15068109), 3.0F, 0.9F);
      var1.roundRectGradient(var2, var8, var4, var3 + var5 - var8, 0.0F, 90.0F, B0.m32(-15002060), B0.m32(-15988200));
      float var15 = var2 + var4 / 2.0F;
      float var16 = floorMod(this.pan * 1.6F, 36.0F);

      for (float var17 = var2 - 400.0F - var16; var17 < var2 + var4 + 400.0F; var17 += 36.0F) {
         var1.line(var15, var8, var17, var3 + var5 + 2.0F, 0.7F, 218103807);
      }

      for (int var18 = 1; var18 <= 6; var18++) {
         float var13 = var18 / 6.0F;
         var1.rect(var2, var8 + (var3 + var5 - var8) * var13 * var13, var4, 0.7F, v.withAlpha(-1, 0.025F + 0.03F * var13));
      }

      var1.popClip();
   }

   private void hills(w var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9) {
      int var10 = (int)Math.floor(var6 / var5) - 1;
      int var11 = (int)(var3 / var5) + 3;

      for (int var12 = var10; var12 < var10 + var11; var12++) {
         double var13 = Math.sin(var12 * 0.37 + var8) + 0.55 * Math.sin(var12 * 0.91 + var8 * 2.3) + 0.3 * Math.sin(var12 * 2.1 + var8);
         int var15 = Math.max(1, (int)Math.round((1.6 + var13) * var9));
         float var16 = var2 + var12 * var5 - var6;
         var1.rect(var16, var4 - var15 * var5, var5 + 0.5F, var15 * var5 + 1.0F, var7);
      }
   }

   private void written(w var1, dev.uwuclient.e.s var2, float var3, float var4, float var5, float var6, float var7, int var8, float var9, float var10) {
      dev.uwuclient.e.a var11 = this.module;
      f.a var12 = this.groundPlacer;
      var12.left = var3 + 16.0F;
      var12.right = var3 + var7 - 12.0F;
      var12.mid = (var12.left + var12.right) / 2.0F;
      var12.vx = var3 + var5 / 2.0F;
      var12.horizon = var4 + var6 * 0.42F;
      var12.top = var4 + 36.0F;
      var12.bottom = var4 + var6;
      var12.em = 20.0F * Math.min(1.25F, var11.worldSize.floatValue());
      var12.skyEm = 22.0F * Math.min(1.25F, var11.worldSize.floatValue());
      boolean var13 = var11.inSky();
      boolean var14 = var11.worldWords.is("Whole line");
      String var16 = var11.width.get();

      float var15 = switch (var16) {
         case "Narrow" -> 9.5F;
         case "Wide" -> 16.0F;
         default -> 12.5F;
      };
      var15 = Math.min(
         var15, var13 ? (var12.right - var12.left - 40.0F) / var12.skyEm : ((var12.right - var12.left) / 2.0F - 12.0F - 6.0F) / var12.em(var12.preferred())
      );
      this.spelling = !var13 && !var14;
      this.ground.update(var2, true, dev.uwuclient.ex.t.MENU.dt(var9), Math.min(3, var11.lines.intValue()), var14, var15, var12);
      this.groundWords.update(this.ground, var2.lyricsTime(), this.spelling, this.wordPlacer);
      float var29 = var12.mid;
      float var30 = var4 + var6 * 0.5F;
      var1.rect(var29 - 5.0F, var30 - 0.6F, 10.0F, 1.2F, -1862270977);
      var1.rect(var29 - 0.6F, var30 - 5.0F, 1.2F, 10.0F, -1862270977);
      dev.uwuclient.e.y.p var18 = this.groundLook;
      var18.wholeLine = var14;
      var18.glow = var11.glow.enabled();
      var18.accent = var8;
      var18.alpha = 1.0F;
      var18.shade = 0.7F;
      var18.dark = 0.5F;
      var18.level = var2.level();
      var18.time = var10;
      double var19 = var2.lyricsTime();
      if (var13 != this.lastSky) {
         this.lastSky = var13;
         this.ground.update(var2, false, 0.0F, 1, var14, var15, var12);
      }

      var1.pushClip(var3, var4, var5, var6, 12.0F);
      float var21 = this.ground.clock();

      for (d.q var23 : this.groundWords.words) {
         if (var23.spot != null) {
            this.shadow(var1, (f.s)var23.spot, var23.width(), dev.uwuclient.e.y.presence(var23, var21), var18);
         }
      }

      for (t.s var34 : this.ground.shown) {
         if (var34.spot != null && !((f.s)var34.spot).words && !((f.s)var34.spot).sky) {
            this.shadow(var1, (f.s)var34.spot, var34.item.width * 64.0F, dev.uwuclient.e.y.presence(var34, var19, var21, var18), var18);
         }
      }

      var18.sky = false;

      for (d.q var35 : this.groundWords.words) {
         f.s var24 = (f.s)var35.spot;
         if (var24 != null) {
            float var25 = var12.em(var24.near) / 64.0F;
            var1.push();
            var1.translate(this.footX(var24), this.footY(var24));
            var1.scale(var25);
            dev.uwuclient.e.y.stand(var1, var35, var21, var18);
            var1.pop();
         }
      }

      var1.popClip();

      for (t.s var36 : this.ground.shown) {
         f.s var37 = (f.s)var36.spot;
         if (var37 != null && !var37.words) {
            if (var37.sky) {
               float var38 = var12.horizon - (var12.horizon - var12.top) * var37.rise;
               float var26 = var12.vx + var37.across - this.pan * 0.3F;
               float var27 = var12.skyEm / 64.0F;
               var18.sky = true;
               var1.pushClip(var3, var4, var5, var12.horizon - var4 + 2.0F, 12.0F);
               var1.push();
               var1.translate(var26, var38);
               var1.scale(var27);
               dev.uwuclient.e.y.draw(var1, var36, var19, this.ground.clock(), var18);
               var1.pop();
               var1.popClip();
            } else {
               var18.sky = false;
               var1.pushClip(var3, var4, var5, var6, 12.0F);
               float var39 = var12.em(var37.near) / 64.0F;
               var1.push();
               var1.translate(this.footX(var37), this.footY(var37) - (0.12F + var36.item.height / 2.0F) * var12.em(var37.near));
               var1.scale(var39);
               dev.uwuclient.e.y.draw(var1, var36, var19, var21, var18);
               var1.pop();
               var1.popClip();
            }
         }
      }
   }

   private float footX(f.s var1) {
      return this.groundPlacer.vx + (var1.across - this.pan * 1.6F) * var1.near;
   }

   private float footY(f.s var1) {
      f.a var2 = this.groundPlacer;
      return var2.horizon + (var2.bottom - var2.horizon) * var1.near;
   }

   private void shadow(w var1, f.s var2, float var3, float var4, dev.uwuclient.e.y.p var5) {
      float var6 = this.groundPlacer.em(var2.near) / 64.0F;
      var1.push();
      var1.translate(this.footX(var2), this.footY(var2));
      var1.scale(var6, var6 * 0.3F);
      dev.uwuclient.e.y.shadow(var1, var3, var4, var5);
      var1.pop();
   }

   private static float hash(int var0) {
      double var1 = Math.sin(var0 * 12.9898 + 78.233) * 43758.5453;
      return (float)(var1 - Math.floor(var1));
   }

   private static float floorMod(float var0, float var1) {
      return var0 - (float)Math.floor(var0 / var1) * var1;
   }

   private void openButton(dev.uwuclient.e7.e.s var1, w var2, float var3, float var4) {
      if (dev.uwuclient.e.i.m.get().supported()) {
         String var5 = "Open Spotify";
         float var6 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5, 10.0F) + 30.0F;
         float var7 = 20.0F;
         float var8 = var3 - var6;
         float var9 = var4 - var7 / 2.0F;
         boolean var10 = this.interactive && var1.hover(this.keys[LABELS.length + 1], var8, var9, var6, var7, dev.uwuclient.e7.e.s.a.HAND);
         float var11 = this.openHover.target(var10 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
         var2.roundRect(var8, var9, var6, var7, 10.0F, v.lerp(452984831, 788529151, var11));
         var2.roundRectOutline(var8, var9, var6, var7, 10.0F, 1.0F, v.lerp(587202559, v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.7F), var11));
         var2.icon("music", var8 + 12.0F, var4, 10.0F, v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var11));
         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var5,
            var8 + 21.0F,
            var4,
            10.0F,
            v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var11),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.open[0] = var8;
         this.open[1] = var9;
         this.open[2] = var6;
         this.open[3] = var7;
      }
   }

   private int selected() {
      String var1 = this.module.layout.get();

      return switch (var1) {
         case "Combined" -> 2;
         case "Lyrics only" -> 3;
         case "Player only" -> 4;
         default -> this.number("lyrics_y").get() > 0.5 && this.flag("lyrics_placed").enabled() ? 1 : 0;
      };
   }

   private void apply(int var1) {
      dev.uwuclient.e.a var2 = this.module;
      switch (var1) {
         case 0:
            var2.layout.set("Split");
            this.home("lyrics_");
            this.home("player_");
            break;
         case 1:
            var2.layout.set("Split");
            this.place("lyrics_", 0.5, 0.8);
            this.place("player_", 1.0, 0.42);
            break;
         case 2:
            var2.layout.set("Combined");
            this.home("player_");
            break;
         case 3:
            var2.layout.set("Lyrics only");
            this.home("lyrics_");
            break;
         default:
            var2.layout.set("Player only");
            this.home("player_");
      }
   }

   private void home(String var1) {
      this.number(var1 + "x").reset();
      this.number(var1 + "y").reset();
      this.flag(var1 + "placed").reset();
   }

   private void place(String var1, double var2, double var4) {
      this.number(var1 + "x").set(var2);
      this.number(var1 + "y").set(var4);
      this.flag(var1 + "placed").set(true);
   }

   private dev.uwuclient.eb.k.t number(String var1) {
      return (dev.uwuclient.eb.k.t)this.module.setting(var1);
   }

   private dev.uwuclient.eb.k.v flag(String var1) {
      return (dev.uwuclient.eb.k.v)this.module.setting(var1);
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         float var4 = (this.w - 32.0F) / 5.0F;
         if (var2 >= this.y + 54.0F && var2 < this.y + 54.0F + 60.0F + 20.0F) {
            float var5 = var4 + 8.0F;
            int var6 = (int)((var1 - this.x) / var5);
            if (var6 >= 0 && var6 < LABELS.length && var1 - this.x - var6 * var5 < var4) {
               if (var6 != this.selected()) {
                  this.apply(var6);
                  B0.m37(dev.uwuclient.or.h.SELECT);
               }

               return true;
            }
         }

         dev.uwuclient.e.s var7 = this.state;
         if (var7 != null && !Float.isNaN(this.cardX) && this.player.down(var1 - this.cardX, var2 - this.cardY, this.controls, var7, this.playerStyle)) {
            this.pressedCard = true;
            return true;
         } else if (this.open[2] > 0.0F
            && var1 >= this.open[0]
            && var1 <= this.open[0] + this.open[2]
            && var2 >= this.open[1]
            && var2 <= this.open[1] + this.open[3]) {
            B0.m37(dev.uwuclient.or.h.CLICK);
            class_156.method_668().method_670("spotify:");
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public void mouseDrag(float var1, float var2) {
      if (this.pressedCard && this.state != null) {
         this.player.drag(var1 - this.cardX, var2 - this.cardY, this.state);
      }
   }

   public void mouseUp() {
      if (this.pressedCard && this.state != null) {
         this.player.up(Float.NaN, Float.NaN, this.state);
      }

      this.pressedCard = false;
   }

   private final class a implements t.c<f.s> {
      float left;
      float right;
      float mid;
      float last = Float.NaN;
      float vx;
      float horizon;
      float top;
      float bottom;
      float em;
      float skyEm;
      private int side = 1;

      public f.s place(t.s<f.s> var1, List<t.s<f.s>> var2) {
         var1.spelled = f.this.spelling && var1.item.kind == t.q.LINE;
         if (var1.spelled) {
            f.s var10 = new f.s();
            var10.words = true;
            return var10;
         } else {
            long var3 = var1.item.index * 7919L + (long)(f.this.ground.clock() * 10.0F);
            if (f.this.module.inSky()) {
               return this.sky(var1, var2, var3);
            } else {
               int var5 = 0;
               if (var1.item.kind == t.q.LINE) {
                  this.side = -this.side;
                  var5 = this.side;
               }

               float var6 = this.preferred();
               float var7 = var1.item.width * this.em(var6);
               float var8 = var5 == 0 ? this.mid : this.mid + var5 * (12.0F + var7 / 2.0F);
               var8 = Math.clamp(var8, this.left + var7 / 2.0F, Math.max(this.left + var7 / 2.0F, this.right - var7 / 2.0F));
               f.s var9 = new f.s();
               var9.near = var6;
               var9.across = (var8 - this.vx) / var6 + f.this.pan * 1.6F;
               return var9;
            }
         }
      }

      float preferred() {
         return Math.clamp(0.7F - (f.this.module.worldDistance.floatValue() - 3.0F) * 0.03F, 0.4F, 0.75F);
      }

      private f.s sky(t.s<f.s> var1, List<t.s<f.s>> var2, long var3) {
         f.s var5 = new f.s();
         var5.sky = true;
         float var6 = Float.NEGATIVE_INFINITY;
         float[] var7 = new float[]{0.32F, 0.52F, 0.72F};
         float var8 = var1.item.width * this.skyEm / 2.0F + 12.0F;
         float var9 = this.right - this.left - 2.0F * var8;

         for (int var10 = 0; var10 < var7.length; var10++) {
            for (int var11 = 0; var11 < 5; var11++) {
               float var12 = var9 < 0.0F ? (this.left + this.right) / 2.0F : this.left + var8 + var9 * var11 / 4.0F;
               float var13 = (z.hash(var3 + var10 * 5L + var11) - 0.5F) * 0.3F - Math.abs(var7[var10] - 0.52F) * 0.4F;
               if (!Float.isNaN(this.last)) {
                  var13 += Math.min(1.0F, Math.abs(var12 - this.last) / Math.max(1.0F, (this.right - this.left) * 0.4F));
               }

               for (t.s var15 : var2) {
                  if (var15.spot != null && !var15.leaving() && Math.abs(((f.s)var15.spot).rise - var7[var10]) < 0.18F) {
                     var13 -= 0.6F;
                  }
               }

               if (var13 > var6) {
                  var6 = var13;
                  var5.rise = var7[var10];
                  var5.across = var12 - this.vx + f.this.pan * 0.3F;
               }
            }
         }

         this.last = this.vx + var5.across - f.this.pan * 0.3F;
         return var5;
      }

      @Override
      public boolean keeps(t.s<f.s> var1, float var2) {
         return true;
      }

      float em(float var1) {
         return this.em * (0.55F + 0.45F * var1 / 0.63F);
      }
   }

   private static final class s {
      boolean sky;
      boolean words;
      float across;
      float near;
      float rise;
   }

   private final class y implements d.l<f.s> {
      public f.s place(d.q<f.s> var1, List<d.q<f.s>> var2) {
         f.a var3 = f.this.groundPlacer;
         float var4 = var3.preferred();
         float var5 = var3.mid + var1.side * (12.0F + var1.width() * var3.em(var4) / 64.0F / 2.0F);
         f.s var6 = new f.s();
         var6.near = var4;
         var6.across = (var5 - var3.vx) / var4 + f.this.pan * 1.6F;
         return var6;
      }

      @Override
      public boolean keeps(d.q<f.s> var1) {
         return true;
      }
   }
}
