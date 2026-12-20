package dev.uwuclient.oz;

import dev.uwuclient.er.v;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_156;
import net.minecraft.class_310;

public final class x {
   private static final int LILAC = -4222985;
   private static final String FAVOURITES = "favourites";
   private static final float TOP = 36.0F;
   private static final float STAGE = 156.0F;
   private static final float GAP = 10.0F;
   private static final float TABS = 28.0F;
   private static final float CARD = 64.0F;
   private static final float CARD_GAP = 6.0F;
   private static final float FOOT = 38.0F;
   private static final int COLUMNS = 4;
   private static final int ROWS = 2;
   public static final float HEIGHT = 412.0F;
   private final r module;
   private final Map<Object, dev.uwuclient.ex.z> hovers = new HashMap<>();
   private final List<x.q> hits = new ArrayList<>();
   private String page;
   private int pageNumber;
   private h picked;
   private h pointed;
   private h staged;
   private float clock;
   private float time;
   private boolean interactive;

   public x(r var1) {
      this.module = var1;
      h var2 = var1.lastPlayed();
      List var3 = dev.uwuclient.oz.q.groups();
      this.picked = var2 != null
         ? var2
         : (!var3.isEmpty() && !((dev.uwuclient.oz.q.w)var3.get(0)).emotes.isEmpty() ? ((dev.uwuclient.oz.q.w)var3.get(0)).emotes.get(0) : null);
      this.page = this.picked != null ? this.picked.category : (var3.isEmpty() ? "favourites" : ((dev.uwuclient.oz.q.w)var3.get(0)).id);
      this.pageNumber = this.picked == null ? 0 : Math.max(0, this.emotes().indexOf(this.picked)) / 8;
   }

   private float hover(dev.uwuclient.e7.e.s var1, Object var2, float var3, float var4, float var5, float var6) {
      boolean var7 = this.interactive && var1.hover(var2, var3, var4, var5, var6, dev.uwuclient.e7.e.s.a.HAND);
      return this.hovers.computeIfAbsent(var2, var0 -> dev.uwuclient.ex.z.smooth(0.0F)).target(var7 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      this.hits.clear();
      dev.uwuclient.er.w var7 = var1.canvas;
      int var8 = B0.m32(-4222985);
      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Library", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      h var9 = this.pointed != null ? this.pointed : this.picked;
      if (var9 != this.staged) {
         this.staged = var9;
         this.clock = 0.0F;
      }

      this.clock += var6;
      this.stage(var1, var7, var2, var3 + 36.0F, var4, var9, var8);
      float var10 = var3 + 36.0F + 156.0F + 10.0F;
      this.tabs(var1, var7, var2, var10, var4, var8);
      float var11 = var10 + 28.0F + 10.0F;
      float var12 = (var4 - 18.0F) / 4.0F;
      List var13 = this.emotes();
      byte var14 = 8;
      int var15 = Math.max(1, (var13.size() + var14 - 1) / var14);
      this.pageNumber = Math.min(this.pageNumber, var15 - 1);
      int var16 = this.pageNumber * var14;
      List var17 = var13.subList(var16, Math.min(var16 + var14, var13.size()));
      h var18 = null;
      if (var17.isEmpty()) {
         float var19 = var11 + 67.0F;
         var7.icon("star", var2 + var4 / 2.0F, var19 - 16.0F, 20.0F, v.withAlpha(var8, 0.7F));
         var7.text(
            dev.uwuclient.er.o.y.MEDIUM,
            "No favourites yet",
            var2 + var4 / 2.0F,
            var19 + 8.0F,
            12.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var7.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Right click an emote to keep it here",
            var2 + var4 / 2.0F,
            var19 + 26.0F,
            11.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }

      for (int var26 = 0; var26 < var17.size() && var26 < 8; var26++) {
         h var20 = (h)var17.get(var26);
         float var21 = var2 + var26 % 4 * (var12 + 6.0F);
         float var22 = var11 + var26 / 4 * 70.0F;
         float var23 = this.hover(var1, var20, var21, var22, var12, 64.0F);
         if (this.interactive && var1.inside(var21, var22, var12, 64.0F)) {
            var18 = var20;
         }

         boolean var24 = var20 == this.picked;
         var7.roundRect(var21, var22, var12, 64.0F, 10.0F, v.lerp(B0.m32(-15725031), var8, (var24 ? 0.1F : 0.025F) + var23 * 0.05F));
         var7.roundRectOutline(var21, var22, var12, 64.0F, 10.0F, var24 ? 1.3F : 1.0F, v.withAlpha(var8, var24 ? 0.72F : 0.12F + var23 * 0.22F));
         float var25 = var20 == this.pointed ? this.loop(var20, this.clock) : var20.still;
         var7.pushClip(var21 + 1.0F, var22 + 1.0F, var12 - 2.0F, 62.0F, 9.0F);
         var7.glowCircle(var21 + var12 / 2.0F, var22 + 24.0F, 6.0F, 26.0F, v.withAlpha(var8, 0.05F + 0.09F * var23 + (var24 ? 0.05F : 0.0F)));
         b.draw(
            var7,
            var20,
            var25,
            var21 + var12 / 2.0F,
            var22 + 43.0F - 2.0F * var23,
            34.0F + 2.0F * var23,
            -0.38F,
            v.withAlpha(v.lerp(var8, -1, 0.72F), 0.78F + 0.22F * Math.max(var23, var24 ? 1.0F : 0.0F))
         );
         var7.popClip();
         var7.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var20.name,
            var21 + var12 / 2.0F,
            var22 + 64.0F - 11.0F,
            10.5F,
            var12 - 10.0F,
            var24 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var23),
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (this.module.favourite(var20)) {
            var7.icon("star", var21 + var12 - 11.0F, var22 + 11.0F, 9.5F, v.lerp(var8, -1, 0.35F));
         }

         if (!var20.prop.isEmpty() || n.hasOwn(var20) || n.hasRecording(var20)) {
            var7.icon(var20.prop.isEmpty() ? "music" : "sparkles", var21 + 11.0F, var22 + 11.0F, 9.0F, v.withAlpha(dev.uwuclient.e7.w.TEXT_3, 0.9F));
         }

         this.hits.add(new x.q(var21, var22, var12, 64.0F, () -> this.pick(var20), () -> this.favourite(var20)));
      }

      this.pointed = var18;
      float var27 = var3 + 412.0F - 19.0F + 3.0F;
      String var28 = "Your own sounds";
      float var29 = var7.textWidth(dev.uwuclient.er.o.y.MEDIUM, var28, 10.5F) + 38.0F;
      float var30 = 26.0F;
      float var31 = var2 + var4 - var29;
      float var32 = this.hover(var1, "folder", var31, var27 - var30 / 2.0F, var29, var30);
      var7.roundRect(var31, var27 - var30 / 2.0F, var29, var30, var30 / 2.0F, v.lerp(B0.m32(-15396321), var8, 0.06F + 0.1F * var32));
      var7.roundRectOutline(var31, var27 - var30 / 2.0F, var29, var30, var30 / 2.0F, 1.0F, v.withAlpha(var8, 0.2F + 0.3F * var32));
      var7.icon("folder-open", var31 + 15.0F, var27, 11.5F, v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var32));
      var7.text(
         dev.uwuclient.er.o.y.MEDIUM,
         var28,
         var31 + 27.0F,
         var27,
         10.5F,
         v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var32),
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      this.hits.add(new x.q(var31, var27 - var30 / 2.0F, var29, var30, x::openFolder, null));
      if (var15 > 1) {
         this.pageButton(var1, var7, var2, var27, -1, this.pageNumber > 0, var8);
         var7.text(
            dev.uwuclient.er.o.y.MEDIUM,
            this.pageNumber + 1 + " / " + var15,
            var2 + 48.0F,
            var27,
            10.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         this.pageButton(var1, var7, var2 + 72.0F, var27, 1, this.pageNumber + 1 < var15, var8);
      } else {
         var7.circle(var2 + 3.0F, var27, 2.5F, var8);
         var7.textEllipsized(
            dev.uwuclient.er.o.y.REGULAR,
            "Right click an emote to keep it as a favourite",
            var2 + 14.0F,
            var27,
            10.5F,
            var31 - var2 - 26.0F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private void pageButton(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, int var5, boolean var6, int var7) {
      String var8 = var5 < 0 ? "chevron-left" : "chevron-right";
      float var9 = var6 ? this.hover(var1, var8, var3, var4 - 12.0F, 24.0F, 24.0F) : 0.0F;
      var2.roundRect(var3, var4 - 12.0F, 24.0F, 24.0F, 12.0F, v.withAlpha(var7, 0.1F + var9 * 0.18F));
      var2.icon(var8, var3 + 12.0F, var4, 13.0F, var6 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3);
      if (var6) {
         this.hits.add(new x.q(var3, var4 - 12.0F, 24.0F, 24.0F, () -> {
            this.pageNumber += var5;
            this.pointed = null;
            B0.m37(dev.uwuclient.or.h.TAB);
         }, null));
      }
   }

   private void stage(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, h var6, int var7) {
      var2.roundRectGradient(var3, var4, var5, 156.0F, 12.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
      var2.roundRectOutline(var3, var4, var5, 156.0F, 12.0F, 1.0F, B0.m32(633708021));
      if (var6 == null) {
         var2.text(
            dev.uwuclient.er.o.y.REGULAR,
            "No emotes found",
            var3 + var5 / 2.0F,
            var4 + 78.0F,
            12.0F,
            dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      } else {
         var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 154.0F, 11.0F);
         float var8 = var3 + Math.min(var5 * 0.26F, 118.0F);
         float var9 = var4 + 156.0F - 24.0F;
         var2.glowCircle(var8, var9 - 50.0F, 16.0F, 70.0F, v.withAlpha(var7, 0.13F));
         var2.roundRect(var8 - 46.0F, var9 - 2.5F, 92.0F, 6.0F, 3.0F, v.withAlpha(var7, 0.16F));
         var2.roundRect(var8 - 30.0F, var9 - 1.5F, 60.0F, 4.0F, 2.0F, v.withAlpha(var7, 0.2F));
         b.draw(var2, var6, this.loop(var6, this.clock), var8, var9, 98.0F, -0.38F, v.lerp(var7, -1, 0.78F));
         var2.popClip();
         float var10 = var3 + Math.min(var5 * 0.52F, 236.0F);
         float var11 = var3 + var5 - 16.0F - var10;
         dev.uwuclient.oz.q.w var12 = group(var6.category);
         var2.icon(var12 != null ? var12.icon : "party-popper", var10 + 6.0F, var4 + 30.0F, 12.0F, v.lerp(var7, -1, 0.3F));
         var2.text(
            dev.uwuclient.er.o.y.MEDIUM,
            (var12 != null ? var12.name : "Emotes").toUpperCase(Locale.ROOT),
            var10 + 18.0F,
            var4 + 30.0F,
            8.6F,
            v.lerp(var7, -1, 0.3F),
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var2.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var6.name,
            var10,
            var4 + 54.0F,
            19.0F,
            var11,
            dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         String var13 = var6.songSeconds > 0.0F
            ? (var6.walkable ? "Full song · Walkable" : "Full song")
            : (
               var6.walkable
                  ? (var6.loops ? "Walkable loop · Jump or sneak to stop" : "Walkable · Plays once")
                  : (var6.loops ? "Goes round until you walk on" : "Plays once")
            );
         h.w var14 = var6.spotify;
         boolean var15 = n.hasOwn(var6);
         if ((var14 != null || var6.song != null) && var15) {
            var13 = var13 + " · Your own recording";
         }

         var2.textEllipsized(
            dev.uwuclient.er.o.y.REGULAR,
            var13,
            var10,
            var4 + 76.0F,
            11.0F,
            var11,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var14 == null) {
            String var16 = var6.song != null ? var6.song : (var15 ? "Your own recording" : (n.hasRecording(var6) ? "Included recording" : "No recording"));
            var2.icon("music", var10 + 5.0F, var4 + 93.0F, 10.0F, dev.uwuclient.e7.w.TEXT_3);
            var2.textEllipsized(
               dev.uwuclient.er.o.y.REGULAR,
               var16,
               var10 + 15.0F,
               var4 + 93.0F,
               10.5F,
               var11 - 15.0F,
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         } else {
            String var26 = "Spotify · " + var14.title() + " · " + var14.artist();
            float var17 = Math.min(var11, 15.0F + var2.textWidth(dev.uwuclient.er.o.y.REGULAR, var26, 10.5F));
            float var18 = this.hover(var1, var14, var10, var4 + 84.0F, var17, 18.0F);
            int var19 = v.lerp(var7, dev.uwuclient.e7.w.TEXT, var18);
            var2.icon("external-link", var10 + 5.0F, var4 + 93.0F, 10.0F, var19);
            var2.textEllipsized(
               dev.uwuclient.er.o.y.REGULAR,
               var26,
               var10 + 15.0F,
               var4 + 93.0F,
               10.5F,
               var11 - 15.0F,
               var19,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
            this.hits
               .add(new x.q(var10, var4 + 84.0F, var17, 18.0F, () -> class_156.method_668().method_670("https://open.spotify.com/track/" + var14.id()), null));
         }

         h var27 = this.picked != null ? this.picked : var6;
         boolean var28 = e.active() && e.ready(class_310.method_1551().field_1724);
         float var29 = var4 + 156.0F - 46.0F;
         float var30 = 30.0F;
         String var20 = "Play";
         float var21 = var2.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var20, 12.0F) + 48.0F;
         float var22 = var28 ? this.hover(var1, "play", var10, var29, var21, var30) : 0.0F;
         if (var28) {
            var2.glow(var10, var29, var21, var30, var30 / 2.0F, 12.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.18F + 0.25F * var22));
            var2.roundRectGradient(
               var10,
               var29,
               var21,
               var30,
               var30 / 2.0F,
               0.0F,
               v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.82F + 0.18F * var22),
               v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.82F + 0.18F * var22)
            );
            var2.roundRectOutline(var10, var29, var21, var30, var30 / 2.0F, 1.0F, 872415231);
            this.hits.add(new x.q(var10, var29, var21, var30, () -> this.play(var27), null));
         } else {
            var2.roundRect(var10, var29, var21, var30, var30 / 2.0F, B0.m32(-15133404));
            var2.roundRectOutline(var10, var29, var21, var30, var30 / 2.0F, 1.0F, 419430399);
         }

         var2.icon("play", var10 + 17.0F, var29 + var30 / 2.0F, 11.0F, var28 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3);
         var2.text(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var20,
            var10 + 30.0F,
            var29 + var30 / 2.0F,
            12.0F,
            var28 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_3,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         boolean var23 = this.module.favourite(var27);
         float var24 = var10 + var21 + 8.0F;
         float var25 = this.hover(var1, "star", var24, var29, var30, var30);
         var2.roundRect(var24, var29, var30, var30, var30 / 2.0F, v.lerp(B0.m32(-15396321), var7, (var23 ? 0.2F : 0.05F) + 0.1F * var25));
         var2.roundRectOutline(var24, var29, var30, var30, var30 / 2.0F, 1.0F, v.withAlpha(var7, (var23 ? 0.6F : 0.2F) + 0.25F * var25));
         var2.icon(
            "star",
            var24 + var30 / 2.0F,
            var29 + var30 / 2.0F,
            13.0F,
            var23 ? v.lerp(var7, -1, 0.4F) : v.lerp(dev.uwuclient.e7.w.TEXT_3, dev.uwuclient.e7.w.TEXT, var25)
         );
         this.hits.add(new x.q(var24, var29, var30, var30, () -> this.favourite(var27), null));
         if (!var28) {
            var2.textEllipsized(
               dev.uwuclient.er.o.y.REGULAR,
               class_310.method_1551().field_1724 == null ? "Join a world to play an emote" : "Stand on the ground to play an emote",
               var24 + var30 + 10.0F,
               var29 + var30 / 2.0F,
               10.5F,
               var3 + var5 - 14.0F - (var24 + var30 + 10.0F),
               dev.uwuclient.e7.w.TEXT_3,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }
      }
   }

   private void tabs(dev.uwuclient.e7.e.s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, int var6) {
      ArrayList var7 = new ArrayList();
      var7.add(new String[]{"favourites", "Favourites", "star"});

      for (dev.uwuclient.oz.q.w var9 : dev.uwuclient.oz.q.groups()) {
         var7.add(new String[]{var9.id, var9.name, var9.icon});
      }

      float var21 = 5.0F;
      float var22 = 26.0F;
      float var10 = -var21;
      float[] var11 = new float[var7.size()];

      for (int var12 = 0; var12 < var11.length; var12++) {
         var11[var12] = 27.0F + var2.textWidth(dev.uwuclient.er.o.y.MEDIUM, ((String[])var7.get(var12))[1], 10.5F) + 12.0F;
         var10 += var11[var12] + var21;
      }

      boolean var23 = var10 > var5;
      float var13 = var3;

      for (int var14 = 0; var14 < var11.length; var14++) {
         String[] var15 = (String[])var7.get(var14);
         boolean var16 = var15[0].equals(this.page);
         boolean var17 = !var23 || var16 && var11[var14] + (var11.length - 1) * (30.0F + var21) <= var5;
         float var18 = var17 ? var11[var14] : 30.0F;
         float var19 = this.hover(var1, "tab:" + var15[0], var13, var4, var18, var22);
         if (var16) {
            var2.roundRect(var13, var4, var18, var22, var22 / 2.0F, v.withAlpha(var6, 0.26F));
            var2.roundRectOutline(var13, var4, var18, var22, var22 / 2.0F, 1.0F, v.withAlpha(v.lerp(var6, -1, 0.3F), 0.55F));
         } else {
            var2.roundRect(var13, var4, var18, var22, var22 / 2.0F, v.lerp(B0.m32(-15396321), var6, 0.03F + 0.09F * var19));
            var2.roundRectOutline(var13, var4, var18, var22, var22 / 2.0F, 1.0F, v.withAlpha(var6, 0.12F + 0.2F * var19));
         }

         int var20 = var16 ? -1 : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var19);
         var2.icon(var15[2], var13 + 15.0F, var4 + var22 / 2.0F, 11.5F, var20);
         if (var17) {
            var2.text(
               dev.uwuclient.er.o.y.MEDIUM, var15[1], var13 + 27.0F, var4 + var22 / 2.0F, 10.5F, var20, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
            );
         }

         this.hits.add(new x.q(var13, var4, var18, var22, () -> {
            if (!var15[0].equals(this.page)) {
               this.page = var15[0];
               this.pageNumber = 0;
               B0.m37(dev.uwuclient.or.h.TAB);
            }
         }, null));
         var13 += var18 + var21;
      }
   }

   private List<h> emotes() {
      if ("favourites".equals(this.page)) {
         return this.module.favourites();
      } else {
         dev.uwuclient.oz.q.w var1 = group(this.page);
         return var1 != null ? var1.emotes : List.of();
      }
   }

   private static dev.uwuclient.oz.q.w group(String var0) {
      for (dev.uwuclient.oz.q.w var2 : dev.uwuclient.oz.q.groups()) {
         if (var2.id.equals(var0)) {
            return var2;
         }
      }

      return null;
   }

   private float loop(h var1, float var2) {
      if (var1.seconds <= 0.0F) {
         return 0.0F;
      } else if (var1.loops) {
         return var2;
      } else {
         float var3 = var1.seconds + 0.7F;
         return Math.min(var1.seconds, var2 % var3);
      }
   }

   private void pick(h var1) {
      if (this.picked != var1) {
         this.picked = var1;
         B0.m37(dev.uwuclient.or.h.CLICK);
      }
   }

   private void favourite(h var1) {
      B0.m37(this.module.toggleFavourite(var1) ? dev.uwuclient.or.h.TOGGLE_ON : dev.uwuclient.or.h.TOGGLE_OFF);
   }

   private void play(h var1) {
      if (e.play(var1)) {
         B0.m37(dev.uwuclient.or.h.CLICK);
         class_310.method_1551().method_1507(null);
      }
   }

   private static void openFolder() {
      Path var0 = n.folder();

      try {
         Files.createDirectories(var0);
         class_156.method_668().method_60932(var0);
         B0.m37(dev.uwuclient.or.h.CLICK);
      } catch (RuntimeException | IOException var2) {
         B0.m37(dev.uwuclient.or.h.DENY);
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (!this.interactive) {
         return false;
      } else {
         for (int var4 = this.hits.size() - 1; var4 >= 0; var4--) {
            x.q var5 = this.hits.get(var4);
            if (var1 >= var5.x && var2 >= var5.y && var1 < var5.x + var5.w && var2 < var5.y + var5.h) {
               Runnable var6 = var3 == 1 ? var5.right : (var3 == 0 ? var5.left : null);
               if (var6 != null) {
                  var6.run();
                  return true;
               }

               return false;
            }
         }

         return false;
      }
   }

   private record q(float x, float y, float w, float h, Runnable left, Runnable right) {
   }
}
