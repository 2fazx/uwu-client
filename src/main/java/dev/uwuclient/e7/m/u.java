package dev.uwuclient.e7.m;

import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import net.minecraft.class_310;

public final class u {
   public static final float HEIGHT = 222.0F;
   private static final float TILE_Y = 51.0F;
   private static final float SCENE_H = 132.0F;
   private static final float TILE_H = 156.0F;
   private static final float GAP = 8.0F;
   private final dev.uwuclient.o.i.m module;
   private final dev.uwuclient.o.i.m[] looks = new dev.uwuclient.o.i.m[dev.uwuclient.o.i.m.STYLES.size()];
   private final Object[] hoverKeys = new Object[dev.uwuclient.o.i.m.STYLES.size()];
   private final dev.uwuclient.o.t context = new dev.uwuclient.o.t();
   private final float[] size = new float[2];
   private float x;
   private float y;
   private float w;
   private float clock;
   private boolean interactive;

   public u(dev.uwuclient.o.i.m var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.looks.length; var2++) {
         this.looks[var2] = dev.uwuclient.o.i.m.sample(dev.uwuclient.o.i.m.STYLES.get(var2));
         this.hoverKeys[var2] = new Object();
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      this.clock = this.clock + dev.uwuclient.ex.t.HOVER.dt(var1.dt);
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a style", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "Live, the way each one moves while you play", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      this.prepare(var1);
      int var7 = this.looks.length;
      float var8 = (var4 - 8.0F * (var7 - 1)) / var7;

      for (int var9 = 0; var9 < var7; var9++) {
         float var10 = var2 + var9 * (var8 + 8.0F);
         float var11 = var3 + 51.0F;
         boolean var12 = this.module.style.is(dev.uwuclient.o.i.m.STYLES.get(var9));
         boolean var13 = var5 && var1.hover(this.hoverKeys[var9], var10, var11, var8, 156.0F, dev.uwuclient.e7.e.s.a.HAND);
         var6.roundRect(var10, var11, var8, 156.0F, 10.0F, var12 ? B0.m32(-13623231) : (var13 ? B0.m32(-14542287) : B0.m32(-15725540)));
         this.scene(var6, var10 + 3.0F, var11 + 3.0F, var8 - 6.0F, 129.0F, var9);
      }

      var6.captureBackdrop();

      for (int var21 = 0; var21 < var7; var21++) {
         float var22 = var2 + var21 * (var8 + 8.0F);
         float var23 = var3 + 51.0F;
         boolean var24 = this.module.style.is(dev.uwuclient.o.i.m.STYLES.get(var21));
         float var25 = var22 + 3.0F;
         float var14 = var23 + 3.0F;
         float var15 = var8 - 6.0F;
         float var16 = 129.0F;
         dev.uwuclient.o.i.m var17 = this.looks[var21];
         var17.previewFrame(this.context, this.size);
         float var18 = Math.min(1.1F, Math.min((var15 - 18.0F) / this.size[0], (var16 - 26.0F) / this.size[1]));
         float var19 = var25 + 9.0F;
         float var20 = var14 + (var16 - 12.0F - this.size[1] * var18) / 2.0F;
         var6.pushClip(var25, var14, var15, var16, 8.0F);
         var6.push();
         var6.translate(var19, var20);
         var6.scale(var18);
         var17.previewDraw(var6, this.context);
         var6.pop();
         hotbar(var6, var25 + var15 / 2.0F, var14 + var16 - 4.0F);
         var6.popClip();
         var6.roundRectOutline(var22, var23, var8, 156.0F, 10.0F, 1.0F, var24 ? B0.m32(-4222985) : B0.m32(633708021));
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            dev.uwuclient.o.i.m.STYLES.get(var21),
            var22 + var8 / 2.0F,
            var23 + 132.0F + 12.0F,
            10.5F,
            var24 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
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
            int var6 = this.looks.length;
            float var7 = (this.w + 8.0F) / var6;
            int var8 = (int)(var5 / var7);
            if (var8 < var6 && var5 - var8 * var7 < var7 - 8.0F) {
               this.module.style.select(var8);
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

      for (int var3 = 0; var3 < this.looks.length; var3++) {
         dev.uwuclient.o.i.m var4 = this.looks[var3];
         List var5 = var4.settings();

         for (int var6 = 0; var6 < var2.size(); var6++) {
            if (var2.get(var6) != this.module.style) {
               ((dev.uwuclient.eb.k.d)var5.get(var6)).load(((dev.uwuclient.eb.k.d)var2.get(var6)).save());
            }
         }

         var4.style.set(dev.uwuclient.o.i.m.STYLES.get(var3));
      }

      dev.uwuclient.o.t var7 = this.context;
      dev.uwuclient.er.t var8 = dev.uwuclient.er.t.get();
      var7.mc = class_310.method_1551();
      var7.player = null;
      var7.level = null;
      var7.time = var8.time();
      var7.dt = var1.dt;
      var7.partialTick = 1.0F;
      var7.editing = false;
      var7.width = var1.canvas.width();
      var7.height = var1.canvas.height();
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6) {
      float var7 = this.clock;
      var1.pushClip(var2, var3, var4, var5, 8.0F);
      var1.roundRectGradient(var2, var3, var4, var5, 8.0F, 90.0F, B0.m32(-13425058), B0.m32(-6259509));
      float var8 = var2 + var4 - 13.0F;
      float var9 = var3 + 15.0F + 3 * (var6 % 2);
      var1.glowCircle(var8, var9, 6.0F, 16.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-6410), 0.42F));
      var1.circle(var8, var9, 4.0F, B0.m32(-463105));

      for (int var10 = 0; var10 < 9; var10++) {
         float var11 = var2 + var4 * (0.06F + 0.1F * var10) + (var10 + var6) % 3 * 3;
         float var12 = var3 + var5 * (0.08F + 0.06F * ((var10 * 7 + var6) % 4));
         float var13 = 0.35F + 0.3F * (float)Math.sin(var7 * 1.7F + var10 * 1.9F + var6);
         var1.circle(var11, var12, 0.7F, dev.uwuclient.er.v.withAlpha(-1, var13 * 0.55F));
      }

      var1.roundRect(var2 - 20.0F, var3 + var5 - 34.0F, var4 * 0.7F, 44.0F, 22.0F, B0.m32(-11847048));
      var1.roundRect(var2 + var4 * 0.4F, var3 + var5 - 28.0F, var4 * 0.8F, 44.0F, 22.0F, B0.m32(-12635800));
      var1.roundRectGradient(var2, var3 + var5 - 15.0F, var4, 15.0F, 0.0F, 90.0F, -12821953, -14535649);
      var1.rect(var2, var3 + var5 - 15.0F, var4, 1.0F, 864673931);
      var1.popClip();
   }

   private static void hotbar(dev.uwuclient.er.w var0, float var1, float var2) {
      float var3 = 6.0F;
      float var4 = 1.2F;
      float var5 = 9.0F * var3 + 8.0F * var4;
      float var6 = var1 - var5 / 2.0F;
      float var7 = var2 - var3;
      var0.roundRect(var6 - 2.0F, var7 - 2.0F, var5 + 4.0F, var3 + 4.0F, 3.0F, 1493172224);

      for (int var8 = 0; var8 < 9; var8++) {
         float var9 = var6 + var8 * (var3 + var4);
         var0.roundRect(var9, var7, var3, var3, 1.8F, var8 == 0 ? 872415231 : 352321535);
         if (var8 == 0) {
            var0.roundRectOutline(var9 - 0.5F, var7 - 0.5F, var3 + 1.0F, var3 + 1.0F, 2.2F, 1.0F, B0.m32(-858344193));
         }
      }
   }
}
