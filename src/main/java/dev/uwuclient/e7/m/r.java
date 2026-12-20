package dev.uwuclient.e7.m;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.class_1044;
import net.minecraft.class_1068;
import net.minecraft.class_12137;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;

public final class r {
   public static final float HEIGHT = 196.0F;
   private static final float SCENE_Y = 48.0F;
   private static final float SCENE_H = 140.0F;
   private static final float TAG_SCALE = 1.2F;
   private static final float FIGURE_SCALE = 1.3F;
   private static final String OTHER = "Alex";
   private static final UUID OTHER_ID = UUID.nameUUIDFromBytes("uwu client Roles preview".getBytes(StandardCharsets.UTF_8));
   private static final float ROW = 9.0F;
   private final dev.uwuclient.ek.h module;
   private final dev.uwuclient.t.f.s you = new dev.uwuclient.t.f.s();
   private final dev.uwuclient.t.f.s other = new dev.uwuclient.t.f.s();
   private dev.uwuclient.t.l tabYou = null;
   private dev.uwuclient.t.l tabOther = null;
   private class_2561 lastPrefix = null;
   private class_2561 lastName = class_2561.method_43473();
   private int lastKey = -1;
   private float time;

   public r(dev.uwuclient.ek.h var1) {
      this.module = var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.time = this.time + dev.uwuclient.ex.t.HOVER.dt(var1.dt);
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Your name tag", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "Live, as only you see it", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      this.prepare();
      float var7 = var3 + 48.0F;
      var6.roundRect(var2, var7, var4, 140.0F, 10.0F, B0.m32(-15725540));
      this.scene(var6, var2 + 3.0F, var7 + 3.0F, var4 - 6.0F, 134.0F);
      var6.captureBackdrop();
      dev.uwuclient.t.q var8 = dev.uwuclient.eb.y.NAME_TAGS;
      boolean var9 = var8.enabled();
      float var10 = var7 + 140.0F - 18.0F;
      float var11 = var2 + var4 * 0.6F;
      float var12 = var2 + (var11 - var2) * 0.27F;
      float var13 = var2 + (var11 - var2) * 0.75F;
      var6.pushClip(var2 + 3.0F, var7 + 3.0F, var4 - 6.0F, 134.0F, 8.0F);
      figure(var6, skin(), var12, var10);
      figure(var6, class_1068.method_4648(OTHER_ID).comp_1626().comp_3627(), var13, var10);
      float var14 = var10 - 83.2F - 6.0F;
      float var15 = (var13 - var12) / 2.0F - 6.0F;
      this.tag(var6, this.you, var12, var14, var15, var9, var8);
      this.tag(var6, this.other, var13, var14, var15, var9, var8);
      this.tab(var6, var11 + 10.0F, var7 + 58.8F, var2 + var4 - 16.0F - var11 - 10.0F);
      var6.popClip();
      var6.roundRectOutline(var2, var7, var4, 140.0F, 10.0F, 1.0F, B0.m32(633708021));
   }

   private static void figure(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3) {
      var0.push();
      var0.translate(var2, var3);
      var0.scale(1.3F);
      x.figure(var0, var1, 0.0F, 0.0F);
      var0.pop();
   }

   private void tag(dev.uwuclient.er.w var1, dev.uwuclient.t.f.s var2, float var3, float var4, float var5, boolean var6, dev.uwuclient.t.q var7) {
      var1.push();
      var1.translate(var3, var4);
      if (var6) {
         float var8 = Math.min(1.2F, var5 * 2.0F / Math.max(1.0F, var2.width()));
         var1.scale(var8);
         dev.uwuclient.t.f.draw(var1, var2, var7.look(), var7.opacity.floatValue());
      } else {
         float var11 = var2.name.size * dev.uwuclient.er.o.y.SEMIBOLD.capHeight / 7.0F;
         float var9 = var2.name.width + 2.0F * var11;
         float var10 = 9.0F * var11;
         var1.scale(Math.min(1.2F, var5 * 2.0F / Math.max(1.0F, var9)));
         var1.rect(-var9 / 2.0F, -var10, var9, var10, 1073741824);
         var2.name.draw(var1, -var2.name.width / 2.0F, -var10 / 2.0F);
      }

      var1.pop();
   }

   private void tab(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
      float var5 = Math.max(this.tabYou.width, this.tabOther.width) + 9.0F + 4.0F;
      float var6 = Math.min(1.3F, var4 / Math.max(1.0F, var5 + 2.0F));
      float var7 = 21.0F * var6;
      float var8 = var3 - var7 / 2.0F;
      boolean var9 = this.module.tabList.enabled();
      var1.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "Tab list",
         var2,
         var8 - 9.0F,
         10.0F,
         var9 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
         dev.uwuclient.er.o.b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var1.push();
      var1.translate(var2, var8);
      var1.scale(var6);
      var1.rect(0.0F, 0.0F, var5 + 2.0F, 21.0F, Integer.MIN_VALUE);
      row(var1, 1.0F, 1.0F, var5, skin(), this.tabYou);
      row(var1, 1.0F, 11.0F, var5, class_1068.method_4648(OTHER_ID).comp_1626().comp_3627(), this.tabOther);
      var1.pop();
      if (!var9) {
         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            "Off: the server's ranks stay here",
            var2,
            var8 + var7 + 10.0F,
            9.5F,
            dev.uwuclient.e7.w.TEXT_2,
            dev.uwuclient.er.o.b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   private static void row(dev.uwuclient.er.w var0, float var1, float var2, float var3, class_2960 var4, dev.uwuclient.t.l var5) {
      var0.rect(var1, var2, var3, 8.0F, 553648127);
      face(var0, var4, var1, var2, 8.0F);
      var5.draw(var0, var1 + 9.0F + 1.0F, var2 + 4.5F);
   }

   private static void face(dev.uwuclient.er.w var0, class_2960 var1, float var2, float var3, float var4) {
      GpuTextureView var5;
      try {
         class_1044 var6 = class_310.method_1551().method_1531().method_4619(var1);
         var5 = var6.method_71659();
      } catch (IllegalStateException var8) {
         return;
      }

      float var9 = var5.getHeight(0) * 2 == var5.getWidth(0) ? 32.0F : 64.0F;
      class_12137 var7 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      var0.image(var5, var7, false, var2, var3, var4, var4, 0.125F, 8.0F / var9, 0.25F, 16.0F / var9, 0.0F, -1);
      var0.image(var5, var7, false, var2, var3, var4, var4, 0.625F, 8.0F / var9, 0.75F, 16.0F / var9, 0.0F, -1);
   }

   private void prepare() {
      class_310 var1 = class_310.method_1551();
      dev.uwuclient.t.q var2 = dev.uwuclient.eb.y.NAME_TAGS;
      class_2561 var3 = B0.m140();
      Object var4 = var1.field_1724 != null ? var1.field_1724.method_5476() : class_2561.method_43470(var1.method_1548().method_1676());
      boolean var5 = !var2.enabled() || var2.font.is("Minecraft");
      boolean var6 = !var2.enabled() || var2.teamColours.enabled();
      int var7 = Objects.hash(
         this.module.enabled(),
         this.module.everyone(),
         this.module.tabList.enabled(),
         var2.enabled(),
         var5,
         var6,
         var2.faces.enabled(),
         var2.health.get(),
         dev.uwuclient.i.v.generation()
      );
      if (var7 != this.lastKey
         || var3 != this.lastPrefix
         || !var4.equals(this.lastName)
         || this.you.name == null
         || this.you.name.stale()
         || this.tabYou.stale()) {
         this.lastKey = var7;
         this.lastPrefix = var3;
         this.lastName = (class_2561)var4;
         boolean var8 = this.module.enabled();
         class_2561 var9 = B0.m138((class_2561)var4);
         Object var10 = var8 && this.module.everyone() ? B0.m141(class_2561.method_43470("Alex"), "Alex") : class_2561.method_43470("Alex");
         this.you.name = dev.uwuclient.t.l.of(var9, 9.0F, dev.uwuclient.er.o.y.SEMIBOLD, dev.uwuclient.er.o.y.BOLD, dev.uwuclient.e7.w.TEXT, var6, var5);
         this.other.name = dev.uwuclient.t.l.of(
            (class_2561)var10, 9.0F, dev.uwuclient.er.o.y.SEMIBOLD, dev.uwuclient.er.o.y.BOLD, dev.uwuclient.e7.w.TEXT, var6, var5
         );
         boolean var11 = var8 && this.module.tabList.enabled();
         float var12 = 7.0F / dev.uwuclient.er.o.y.SEMIBOLD.capHeight;
         this.tabYou = dev.uwuclient.t.l.of(
            (class_2561)(var11 ? var9 : var4), var12, dev.uwuclient.er.o.y.SEMIBOLD, dev.uwuclient.er.o.y.BOLD, dev.uwuclient.e7.w.TEXT, true, true
         );
         this.tabOther = dev.uwuclient.t.l.of(
            (class_2561)(var11 ? var10 : class_2561.method_43470("Alex")),
            var12,
            dev.uwuclient.er.o.y.SEMIBOLD,
            dev.uwuclient.er.o.y.BOLD,
            dev.uwuclient.e7.w.TEXT,
            true,
            true
         );
      }

      for (dev.uwuclient.t.f.s var16 : new dev.uwuclient.t.f.s[]{this.you, this.other}) {
         var16.skin = var2.faces.enabled() ? (var16 == this.you ? skin() : class_1068.method_4648(OTHER_ID).comp_1626().comp_3627()) : null;
         var16.score = null;
         var16.health = var2.health.is("Off") ? 0 : (var2.health.is("Bar") ? 1 : 2);
         var16.bar = 1.0F;
         var16.ghost = 1.0F;
         var16.gold = 0.0F;
         var16.hearts = 20.0F;
         var16.absorbing = false;
         var16.low = false;
         var16.hurt = 0.0F;
         dev.uwuclient.t.f.measure(var16);
      }
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5) {
      var1.pushClip(var2, var3, var4, var5, 8.0F);
      var1.roundRectGradient(var2, var3, var4, var5, 8.0F, 90.0F, B0.m32(-13753512), B0.m32(-6522676));
      var1.glowCircle(var2 + var4 * 0.86F, var3 + var5 * 0.22F, 7.0F, 18.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-6410), 0.45F));
      var1.circle(var2 + var4 * 0.86F, var3 + var5 * 0.22F, 4.5F, B0.m32(-463105));

      for (int var6 = 0; var6 < 12; var6++) {
         float var7 = var2 + var4 * (0.05F + 0.079F * var6) + var6 % 3 * 3;
         float var8 = var3 + var5 * (0.1F + 0.06F * (var6 * 7 % 5));
         float var9 = 0.35F + 0.3F * (float)Math.sin(this.time * 1.7F + var6 * 1.9F);
         var1.circle(var7, var8, 0.7F, dev.uwuclient.er.v.withAlpha(-1, var9 * 0.6F));
      }

      var1.roundRect(var2 - 20.0F, var3 + var5 - 34.0F, var4 * 0.5F, 44.0F, 22.0F, B0.m32(-11847048));
      var1.roundRect(var2 + var4 * 0.38F, var3 + var5 - 28.0F, var4 * 0.8F, 44.0F, 24.0F, B0.m32(-12635800));
      var1.roundRectGradient(var2, var3 + var5 - 20.0F, var4, 20.0F, 0.0F, 90.0F, -12821953, -14535649);
      var1.rect(var2, var3 + var5 - 20.0F, var4, 1.0F, 864673931);
      var1.popClip();
   }

   private static class_2960 skin() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null
         ? var0.field_1724.method_52814().comp_1626().comp_3627()
         : class_1068.method_4648(var0.method_1548().method_44717()).comp_1626().comp_3627();
   }
}
