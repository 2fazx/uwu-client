package dev.uwuclient.e7.m;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.loader.api.winter.B0;
import java.util.Objects;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_12137;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class x {
   public static final float HEIGHT = 222.0F;
   private static final float TILE_Y = 51.0F;
   private static final float SCENE_H = 132.0F;
   private static final float TILE_H = 156.0F;
   private static final float FIGURE = 2.0F;
   private static final float TAG_SCALE = 1.2F;
   private static final String[] LABELS = new String[]{"Glass", "Solid", "Minimal"};
   private static final dev.uwuclient.t.f.i[] LOOKS = new dev.uwuclient.t.f.i[]{
      dev.uwuclient.t.f.i.GLASS, dev.uwuclient.t.f.i.SOLID, dev.uwuclient.t.f.i.MINIMAL
   };
   private static final float LOOP = 4.6F;
   private final dev.uwuclient.t.q module;
   private final Object[] hoverKeys = new Object[]{new Object(), new Object(), new Object()};
   private final dev.uwuclient.t.f.s tag = new dev.uwuclient.t.f.s();
   private final dev.uwuclient.t.f.j item = new dev.uwuclient.t.f.j();
   private class_2561 name = class_2561.method_43473();
   private int textKey = -1;
   private float x;
   private float y;
   private float w;
   private float time;
   private boolean interactive;

   public x(dev.uwuclient.t.q var1) {
      this.module = var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      this.time = this.time + dev.uwuclient.ex.t.HOVER.dt(var1.dt);
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a look", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "Live, with your own name and face", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      this.prepare();
      float var7 = (var4 - 16.0F) / 3.0F;

      for (int var8 = 0; var8 < 3; var8++) {
         float var9 = var2 + var8 * (var7 + 8.0F);
         float var10 = var3 + 51.0F;
         boolean var11 = this.module.style.is(LABELS[var8]);
         boolean var12 = var5 && var1.hover(this.hoverKeys[var8], var9, var10, var7, 156.0F, dev.uwuclient.e7.e.s.a.HAND);
         var6.roundRect(var9, var10, var7, 156.0F, 10.0F, var11 ? B0.m32(-13623231) : (var12 ? B0.m32(-14542287) : B0.m32(-15725540)));
         this.scene(var6, var9 + 3.0F, var10 + 3.0F, var7 - 6.0F, 129.0F, var8);
      }

      var6.captureBackdrop();
      class_2960 var19 = skin();

      for (int var20 = 0; var20 < 3; var20++) {
         float var21 = var2 + var20 * (var7 + 8.0F);
         float var22 = var3 + 51.0F;
         boolean var23 = this.module.style.is(LABELS[var20]);
         float var13 = var21 + var7 / 2.0F;
         float var14 = var22 + 132.0F - 16.0F;
         float var15 = var13 - 22.0F;
         var6.pushClip(var21 + 3.0F, var22 + 3.0F, var7 - 6.0F, 129.0F, 8.0F);
         figure(var6, var19, var15, var14);
         var6.icon("sword", var13 + 40.0F, var14 - 4.0F, 13.0F, -4199950);
         var6.push();
         var6.translate(var13 + 40.0F, var14 - 16.0F);
         dev.uwuclient.t.f.draw(var6, this.item, LOOKS[var20], this.module.opacity.floatValue(), this.time);
         var6.pop();
         float var16 = Math.min(1.2F, (var7 - 16.0F) / this.tag.width());
         float var17 = this.tag.width() * var16 / 2.0F;
         float var18 = Math.max(var21 + 8.0F + var17, Math.min(var21 + var7 - 8.0F - var17, var15));
         var6.push();
         var6.translate(var18, var14 - 64.0F - 6.0F);
         var6.scale(var16);
         dev.uwuclient.t.f.draw(var6, this.tag, LOOKS[var20], this.module.opacity.floatValue());
         var6.pop();
         var6.popClip();
         var6.roundRectOutline(var21, var22, var7, 156.0F, 10.0F, 1.0F, var23 ? B0.m32(-4222985) : B0.m32(633708021));
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            LABELS[var20],
            var13,
            var22 + 132.0F + 12.0F,
            10.5F,
            var23 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         float var5 = var1 - this.x;
         if (!(var4 < 51.0F) && !(var4 >= 207.0F)) {
            float var6 = (this.w + 8.0F) / 3.0F;
            int var7 = (int)(var5 / var6);
            if (var7 < 3 && var5 - var7 * var6 < var6 - 8.0F) {
               this.module.style.select(var7);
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

   private void prepare() {
      dev.uwuclient.t.q var1 = this.module;
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      class_2561 var4 = B0.m138((class_2561)(var3 != null ? var3.method_5476() : class_2561.method_43470(var2.method_1548().method_1676())));
      boolean var5 = var1.font.is("Minecraft");
      int var6 = dev.uwuclient.i.v.generation() * 31 * 31 + (var1.teamColours.enabled() ? 31 : 0) + (var5 ? 1 : 0);
      if (var6 != this.textKey || !Objects.equals(var4, this.name) || this.tag.name == null || this.tag.name.stale()) {
         this.textKey = var6;
         this.name = var4;
         this.tag.name = dev.uwuclient.t.l.of(
            var4, 9.0F, dev.uwuclient.er.o.y.SEMIBOLD, dev.uwuclient.er.o.y.BOLD, dev.uwuclient.e7.w.TEXT, var1.teamColours.enabled(), var5
         );
         this.tag.score = dev.uwuclient.t.l.of(
            class_2561.method_43470(B0.m50("Level 42")),
            7.0F,
            dev.uwuclient.er.o.y.MEDIUM,
            dev.uwuclient.er.o.y.SEMIBOLD,
            dev.uwuclient.e7.w.TEXT_2,
            false,
            var5
         );
         dev.uwuclient.t.f.j.v var7 = new dev.uwuclient.t.f.j.v();
         var7.name = dev.uwuclient.t.l.of(
            class_2561.method_43471("item.minecraft.diamond_sword"),
            8.0F,
            dev.uwuclient.er.o.y.MEDIUM,
            dev.uwuclient.er.o.y.SEMIBOLD,
            dev.uwuclient.e7.w.TEXT,
            true,
            var5
         );
         var7.rarity = -8394766;
         var7.foil = true;
         this.item.rows.clear();
         this.item.rows.add(var7);
      }

      dev.uwuclient.t.f.s var11 = this.tag;
      var11.skin = var1.faces.enabled() ? skin() : null;
      if (!var1.belowName.enabled()) {
         var11.score = null;
      } else if (var11.score == null) {
         this.textKey = -1;
      }

      float var8 = this.time % 4.6F;
      float var9 = var8 < 1.2F ? 0.9F : (var8 < 3.0F ? 0.55F : 0.55F + 0.35F * B0.m139((var8 - 3.0F) / 1.2F));
      float var10 = var8 - 1.2F;
      var11.health = var1.health.is("Off") ? 0 : (var1.health.is("Bar") ? 1 : 2);
      var11.bar = var9;
      var11.ghost = var10 >= 0.0F && var10 < 1.2F ? 0.9F - 0.35F * B0.m139((var10 - 0.4F) / 0.6F) : var9;
      var11.gold = 0.0F;
      var11.hearts = var9 * 20.0F;
      var11.absorbing = false;
      var11.low = false;
      var11.hurt = var10 >= 0.0F && var10 < 0.5F ? 1.0F - var10 / 0.5F : 0.0F;
      dev.uwuclient.t.f.measure(var11);
      dev.uwuclient.t.f.measure(this.item);
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6) {
      int[] var7 = new int[]{B0.m32(-12965274), B0.m32(-14016174), B0.m32(-15067849)};
      int[] var8 = new int[]{B0.m32(-4879658), B0.m32(-7574332), B0.m32(-10794346)};
      var1.pushClip(var2, var3, var4, var5, 8.0F);
      var1.roundRectGradient(var2, var3, var4, var5, 8.0F, 90.0F, var7[var6], var8[var6]);
      var1.glowCircle(var2 + var4 * 0.78F, var3 + var5 * 0.28F, 7.0F, 18.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-6410), 0.5F - var6 * 0.08F));
      var1.circle(var2 + var4 * 0.78F, var3 + var5 * 0.28F, 4.5F, B0.m32(-463105));

      for (int var9 = 0; var9 < 9; var9++) {
         float var10 = var2 + var4 * (0.08F + 0.103F * var9) + var9 % 3 * 3;
         float var11 = var3 + var5 * (0.12F + 0.07F * (var9 * 7 % 4));
         float var12 = 0.35F + 0.3F * (float)Math.sin(this.time * 1.7F + var9 * 1.9F);
         var1.circle(var10, var11, 0.7F, dev.uwuclient.er.v.withAlpha(-1, var12 * (0.4F + 0.3F * var6)));
      }

      var1.roundRect(var2 - 20.0F, var3 + var5 - 30.0F, var4 * 0.6F, 40.0F, 20.0F, B0.m32(-11847048));
      var1.roundRect(var2 + var4 * 0.42F, var3 + var5 - 26.0F, var4 * 0.75F, 40.0F, 22.0F, B0.m32(-12635800));
      var1.roundRectGradient(var2, var3 + var5 - 16.0F, var4, 16.0F, 0.0F, 90.0F, -12821953, -14535649);
      var1.rect(var2, var3 + var5 - 16.0F, var4, 1.0F, 864673931);
      var1.popClip();
   }

   static void figure(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3) {
      float var4 = 2.0F;

      GpuTextureView var5;
      try {
         class_1044 var6 = class_310.method_1551().method_1531().method_4619(var1);
         var5 = var6.method_71659();
      } catch (IllegalStateException var10) {
         return;
      }

      boolean var11 = var5.getHeight(0) * 2 == var5.getWidth(0);
      class_12137 var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      float var8 = var2 - 8.0F * var4;
      float var9 = var3 - 32.0F * var4;
      var0.shadow(var2 - 7.0F * var4, var3 - 1.0F, 14.0F * var4, 3.0F, 1.5F, 4.0F, 1711276032);
      part(var0, var5, var7, var11, var8 + 4.0F * var4, var9 + 20.0F * var4, 4, 12, 4, 20, 4, 36, var4);
      part(var0, var5, var7, var11, var8 + 8.0F * var4, var9 + 20.0F * var4, 4, 12, 20, 52, 4, 52, var4);
      part(var0, var5, var7, var11, var8 + 4.0F * var4, var9 + 8.0F * var4, 8, 12, 20, 20, 20, 36, var4);
      part(var0, var5, var7, var11, var8, var9 + 8.0F * var4, 4, 12, 44, 20, 44, 36, var4);
      part(var0, var5, var7, var11, var8 + 12.0F * var4, var9 + 8.0F * var4, 4, 12, 36, 52, 52, 52, var4);
      part(var0, var5, var7, var11, var8 + 4.0F * var4, var9, 8, 8, 8, 8, 40, 8, var4);
   }

   private static void part(
      dev.uwuclient.er.w var0,
      GpuTextureView var1,
      class_12137 var2,
      boolean var3,
      float var4,
      float var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      float var12
   ) {
      float var13 = var3 ? 32.0F : 64.0F;
      if (var3 && var9 >= 32) {
         var8 = var8 == 20 ? 4 : 44;
         byte var15 = 20;
         var0.image(
            var1, var2, false, var4, var5, var6 * var12, var7 * var12, (var8 + var6) / 64.0F, var15 / var13, var8 / 64.0F, (var15 + var7) / var13, 0.0F, -1
         );
      } else {
         var0.image(
            var1, var2, false, var4, var5, var6 * var12, var7 * var12, var8 / 64.0F, var9 / var13, (var8 + var6) / 64.0F, (var9 + var7) / var13, 0.0F, -1
         );
         if (!var3 || var11 < 32) {
            var0.image(
               var1,
               var2,
               false,
               var4,
               var5,
               var6 * var12,
               var7 * var12,
               var10 / 64.0F,
               var11 / var13,
               (var10 + var6) / 64.0F,
               (var11 + var7) / var13,
               0.0F,
               -1
            );
         }
      }
   }

   private static class_2960 skin() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null
         ? var0.field_1724.method_52814().comp_1626().comp_3627()
         : class_1068.method_4648(var0.method_1548().method_44717()).comp_1626().comp_3627();
   }
}
