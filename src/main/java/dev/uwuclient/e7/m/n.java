package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import net.minecraft.class_1068;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class n {
   public static final float HEIGHT = 242.0F;
   private static final float TILE_Y = 51.0F;
   private static final float SCENE_H = 152.0F;
   private static final float TILE_H = 176.0F;
   private static final float TILE_GAP = 8.0F;
   private static final String[] LABELS = new String[]{"Screen", "Beside target", "Above head"};
   private static final int TILES = LABELS.length;
   private static final int ABOVE = 2;
   private static final String NAME = "Stardust";
   private static final float STAND = 0.33F;
   private static final float STAND_ABOVE = 0.5F;
   private static final float TAG_SCALE = 0.95F;
   private static final float TAG_LIFT = 6.0F;
   private static final float CARD_GAP = 4.0F;
   private static final float DOCK = 10.0F;
   private static final float DOCK_CLEAR = 10.0F;
   private static final float BODY_HALF = 16.0F;
   private static final float BODY_H = 64.0F;
   private final dev.uwuclient.o.i.u module;
   private final dev.uwuclient.o.i.u card = new dev.uwuclient.o.i.u();
   private final dev.uwuclient.o.t context = new dev.uwuclient.o.t();
   private final Object[] hoverKeys = new Object[]{new Object(), new Object(), new Object()};
   private final dev.uwuclient.t.f.s tag = new dev.uwuclient.t.f.s();
   private final dev.uwuclient.ex.z bar = new dev.uwuclient.ex.z(1.0F, 200.0F, 28.0F);
   private int textKey = -1;
   private float ghost = 1.0F;
   private float ghostHold;
   private float lastHealth = -1.0F;
   private float clock;
   private float x;
   private float y;
   private float w;
   private boolean interactive;

   public n(dev.uwuclient.o.i.u var1) {
      this.module = var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a placement", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(
         dev.uwuclient.er.o.y.REGULAR, "On your screen, or in the world beside them or above their head", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2
      );
      this.prepare(var1);
      float var7 = (var4 - 8.0F * (TILES - 1)) / TILES;
      float var8 = 149.0F;
      float var9 = var8 - 14.0F - 64.0F;
      float var10 = var9 - 6.0F - dev.uwuclient.t.f.height(this.tag) * 0.95F;
      float var11 = Math.max(0.4F, Math.min(0.62F, Math.min((var7 * 0.66999996F - 16.0F - 14.0F) / 180.0F, (var10 - 4.0F - 4.0F) / 66.0F)));

      for (int var12 = 0; var12 < TILES; var12++) {
         float var13 = var2 + var12 * (var7 + 8.0F);
         float var14 = var3 + 51.0F;
         boolean var15 = this.module.placement.is(LABELS[var12]);
         boolean var16 = var5 && var1.hover(this.hoverKeys[var12], var13, var14, var7, 176.0F, dev.uwuclient.e7.e.s.a.HAND);
         var6.roundRect(var13, var14, var7, 176.0F, 10.0F, var15 ? B0.m32(-13623231) : (var16 ? B0.m32(-14542287) : B0.m32(-15725540)));
         this.scene(var6, var13 + 3.0F, var14 + 3.0F, var7 - 6.0F, 149.0F);
      }

      var6.captureBackdrop();
      class_2960 var30 = class_1068.method_62620().comp_1626().comp_3627();
      dev.uwuclient.t.q var31 = dev.uwuclient.eb.y.NAME_TAGS;
      float var32 = 180.0F * var11;
      float var33 = 66.0F * var11;

      for (int var34 = 0; var34 < TILES; var34++) {
         float var17 = var2 + var34 * (var7 + 8.0F);
         float var18 = var3 + 51.0F;
         boolean var19 = this.module.placement.is(LABELS[var34]);
         float var20 = var17 + 3.0F;
         float var21 = var18 + 3.0F;
         float var22 = var7 - 6.0F;

         float var24 = switch (var34) {
            case 0 -> Math.min(var22 * 0.33F, var22 - 10.0F - var32 - 16.0F - 10.0F);
            case 2 -> var22 * 0.5F;
            default -> var22 * 0.33F;
         };
         float var25 = var20 + var24;
         float var26 = var21 + var8 - 14.0F;
         float var27 = var26 - 64.0F;
         var6.pushClip(var20, var21, var22, var8, 8.0F);
         dev.uwuclient.e7.m.x.figure(var6, var30, var25, var26);
         var6.push();
         var6.translate(var25, var27 - 6.0F);
         var6.scale(0.95F);
         dev.uwuclient.t.f.draw(var6, this.tag, var31.look(), var31.opacity.floatValue());
         var6.pop();
         crosshair(var6, var25, var27 + 26.0F);
         if (var34 == 0) {
            viewfinder(var6, var20, var21, var22, var8);
            hotbar(var6, var20 + var22 / 2.0F, var21 + var8 - 3.0F);
         }
         float var28 = switch (var34) {
            case 0 -> var20 + var22 - 10.0F - var32;
            case 2 -> var25 - var32 / 2.0F;
            default -> var25 + 16.0F + 5.0F;
         };

         float var29 = switch (var34) {
            case 0 -> var21 + var8 - 20.0F - var33;
            case 2 -> var21 + var10 - 4.0F - var33;
            default -> var27;
         };
         var6.push();
         var6.translate(var28, var29);
         var6.scale(var11);
         this.card.renderSample(var6, this.context);
         var6.pop();
         var6.popClip();
         var6.roundRectOutline(var17, var18, var7, 176.0F, 10.0F, 1.0F, var19 ? B0.m32(-4222985) : B0.m32(633708021));
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            LABELS[var34],
            var17 + var7 / 2.0F,
            var18 + 152.0F + 12.0F,
            10.5F,
            var19 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         float var5 = var1 - this.x;
         if (!(var4 < 51.0F) && !(var4 >= 227.0F)) {
            float var6 = (this.w + 8.0F) / TILES;
            int var7 = (int)(var5 / var6);
            if (var7 < TILES && var5 - var7 * var6 < var6 - 8.0F) {
               this.module.placement.select(var7);
               B0.m37(dev.uwuclient.or.h.CLICK);
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private void prepare(dev.uwuclient.e7.e.s var1) {
      List var2 = this.module.settings();
      List var3 = this.card.settings();

      for (int var4 = 0; var4 < var2.size(); var4++) {
         ((dev.uwuclient.eb.k.d)var3.get(var4)).load(((dev.uwuclient.eb.k.d)var2.get(var4)).save());
      }

      this.card.placement.set("Screen");
      dev.uwuclient.o.t var13 = this.context;
      dev.uwuclient.er.t var5 = dev.uwuclient.er.t.get();
      var13.mc = class_310.method_1551();
      var13.player = null;
      var13.level = null;
      var13.time = var5.time();
      var13.dt = var1.dt;
      var13.partialTick = 1.0F;
      var13.editing = true;
      var13.width = var1.canvas.width();
      var13.height = var1.canvas.height();
      dev.uwuclient.t.q var6 = dev.uwuclient.eb.y.NAME_TAGS;
      boolean var7 = var6.font.is("Minecraft");
      int var8 = (var6.teamColours.enabled() ? 2 : 0) + (var7 ? 1 : 0);
      dev.uwuclient.t.f.s var9 = this.tag;
      if (var8 != this.textKey || var9.name == null || var9.name.stale()) {
         this.textKey = var8;
         var9.name = dev.uwuclient.t.l.of(
            class_2561.method_43470("Stardust"),
            9.0F,
            dev.uwuclient.er.o.y.SEMIBOLD,
            dev.uwuclient.er.o.y.BOLD,
            dev.uwuclient.e7.w.TEXT,
            var6.teamColours.enabled(),
            var7
         );
      }

      var9.score = null;
      var9.skin = var6.faces.enabled() ? class_1068.method_62620().comp_1626().comp_3627() : null;
      var9.icon = null;
      float var10 = dev.uwuclient.ex.t.HOVER.dt(var1.dt);
      this.clock += var10;
      float var11 = this.card.healthShown();
      if (this.lastHealth >= 0.0F && var11 < this.lastHealth - 0.01F) {
         this.ghost = Math.max(this.ghost, Math.max(this.bar.value(), this.lastHealth));
         this.ghostHold = this.clock + 0.4F;
         var9.hurt = 1.0F;
      }

      if (this.lastHealth < 0.0F) {
         this.bar.snap(var11);
         this.ghost = var11;
      }

      this.lastHealth = var11;
      float var12 = this.bar.target(var11).update(var10);
      if (this.clock > this.ghostHold) {
         this.ghost = Math.max(var12, this.ghost - var10 * 1.4F);
      }

      var9.hurt = Math.max(0.0F, var9.hurt - var10 / 0.5F);
      var9.health = var6.health.is("Off") ? 0 : (var6.health.is("Bar") ? 1 : 2);
      var9.bar = var12;
      var9.ghost = this.ghost;
      var9.gold = this.card.absorptionShown();
      var9.hearts = (var11 + var9.gold) * 20.0F;
      var9.absorbing = var9.gold > 0.0F;
      var9.low = var11 <= 0.3F;
      dev.uwuclient.t.f.measure(var9);
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5) {
      float var6 = this.clock;
      var1.pushClip(var2, var3, var4, var5, 8.0F);
      var1.roundRectGradient(var2, var3, var4, var5, 8.0F, 90.0F, B0.m32(-13425058), B0.m32(-6259509));
      var1.glowCircle(var2 + var4 * 0.84F, var3 + var5 * 0.24F, 7.0F, 18.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-6410), 0.46F));
      var1.circle(var2 + var4 * 0.84F, var3 + var5 * 0.24F, 4.5F, B0.m32(-463105));

      for (int var7 = 0; var7 < 11; var7++) {
         float var8 = var2 + var4 * (0.05F + 0.085F * var7) + var7 % 3 * 3;
         float var9 = var3 + var5 * (0.1F + 0.065F * (var7 * 7 % 4));
         float var10 = 0.35F + 0.3F * (float)Math.sin(var6 * 1.7F + var7 * 1.9F);
         var1.circle(var8, var9, 0.7F, dev.uwuclient.er.v.withAlpha(-1, var10 * 0.55F));
      }

      var1.roundRect(var2 - 20.0F, var3 + var5 - 32.0F, var4 * 0.62F, 42.0F, 21.0F, B0.m32(-11847048));
      var1.roundRect(var2 + var4 * 0.45F, var3 + var5 - 27.0F, var4 * 0.75F, 42.0F, 22.0F, B0.m32(-12635800));
      var1.rect(var2 + var4 * 0.62F, var3 + var5 - 26.0F, var4 * 0.3F, 12.0F, B0.m32(-13752760));
      var1.rect(var2 + var4 * 0.62F, var3 + var5 - 26.0F, var4 * 0.3F, 1.0F, 587202559);
      var1.roundRectGradient(var2, var3 + var5 - 14.0F, var4, 14.0F, 0.0F, 90.0F, -12821953, -14535649);
      var1.rect(var2, var3 + var5 - 14.0F, var4, 1.0F, 864673931);
      var1.popClip();
   }

   private static void crosshair(dev.uwuclient.er.w var0, float var1, float var2) {
      var0.softCircle(var1, var2, 2.0F, 7.0F, 855638016);
      var0.roundRect(var1 - 4.5F, var2 - 0.6F, 3.0F, 1.2F, 0.6F, -419430401);
      var0.roundRect(var1 + 1.5F, var2 - 0.6F, 3.0F, 1.2F, 0.6F, -419430401);
      var0.roundRect(var1 - 0.6F, var2 - 4.5F, 1.2F, 3.0F, 0.6F, -419430401);
      var0.roundRect(var1 - 0.6F, var2 + 1.5F, 1.2F, 3.0F, 0.6F, -419430401);
   }

   private static void hotbar(dev.uwuclient.er.w var0, float var1, float var2) {
      float var3 = 7.0F;
      float var4 = 1.5F;
      float var5 = 9.0F * var3 + 8.0F * var4;
      float var6 = var1 - var5 / 2.0F;
      float var7 = var2 - var3;
      var0.roundRect(var6 - 2.0F, var7 - 2.0F, var5 + 4.0F, var3 + 4.0F, 3.5F, 1493172224);

      for (int var8 = 0; var8 < 9; var8++) {
         float var9 = var6 + var8 * (var3 + var4);
         var0.roundRect(var9, var7, var3, var3, 2.0F, var8 == 0 ? 872415231 : 352321535);
         if (var8 == 0) {
            var0.roundRectOutline(var9 - 0.5F, var7 - 0.5F, var3 + 1.0F, var3 + 1.0F, 2.5F, 1.0F, B0.m32(-858344193));
         }
      }
   }

   private static void viewfinder(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4) {
      float var5 = 6.0F;
      float var6 = 7.0F;
      float var7 = 1.2F;
      int var8 = 1090519039;
      float var9 = var1 + var5;
      float var10 = var2 + var5;
      float var11 = var1 + var3 - var5;
      float var12 = var2 + var4 - var5;
      var0.roundRect(var9, var10, var6, var7, var7 / 2.0F, var8);
      var0.roundRect(var9, var10, var7, var6, var7 / 2.0F, var8);
      var0.roundRect(var11 - var6, var10, var6, var7, var7 / 2.0F, var8);
      var0.roundRect(var11 - var7, var10, var7, var6, var7 / 2.0F, var8);
      var0.roundRect(var9, var12 - var7, var6, var7, var7 / 2.0F, var8);
      var0.roundRect(var9, var12 - var6, var7, var6, var7 / 2.0F, var8);
      var0.roundRect(var11 - var6, var12 - var7, var6, var7, var7 / 2.0F, var8);
      var0.roundRect(var11 - var7, var12 - var6, var7, var6, var7 / 2.0F, var8);
   }
}
