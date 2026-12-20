package dev.uwuclient.ql;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_6367;
import org.joml.Matrix4f;

public final class h {
   private static final int COLUMNS = 2;
   private static final float GAP = 8.0F;
   private static final float TILE_Y = 51.0F;
   private static final float SCENE_H = 94.0F;
   private static final float TILE_H = 121.0F;
   private static final int ROWS = 2;
   public static final float HEIGHT = 307.0F;
   private static final y[] STYLES = (y[])((y[])EnumValues.values(y.class));
   private static final class_6367[] TARGETS = new class_6367[STYLES.length];
   private static final n.g[] BATCHES = new n.g[STYLES.length];
   private static final w GEOMETRY = new w();
   private final m module;
   private final Object[] hoverKeys = new Object[STYLES.length];
   private final h.f[] studios = new h.f[STYLES.length];
   private final int[] palette = new int[3];
   private float x;
   private float y;
   private float w;
   private boolean interactive;

   public h(m var1) {
      this.module = var1;

      for (int var2 = 0; var2 < STYLES.length; var2++) {
         this.hoverKeys[var2] = new Object();
         this.studios[var2] = new h.f(STYLES[var2], var2);
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      dev.uwuclient.er.w var6 = var1.canvas;
      int var7 = Math.clamp((long)this.module.style.index(), 0, STYLES.length - 1);
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a look", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, STYLES[var7].description, var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var8 = this.tileWidth();
      float var9 = Math.min(var1.dt, 0.1F);
      int[] var10 = o.palette(this.module, this.palette);

      for (int var11 = 0; var11 < STYLES.length; var11++) {
         float var12 = this.tileX(var11);
         float var13 = this.tileY(var11);
         boolean var14 = var11 == var7;
         boolean var15 = this.interactive && var1.hover(this.hoverKeys[var11], var12, var13, var8, 121.0F, s.a.HAND);
         var6.roundRect(var12, var13, var8, 121.0F, 10.0F, var14 ? B0.m32(-13623231) : (var15 ? B0.m32(-14542287) : B0.m32(-15725540)));
         float var16 = var12 + 3.0F;
         float var17 = var13 + 3.0F;
         float var18 = var8 - 6.0F;
         float var19 = 91.0F;
         var6.pushClip(var16, var17, var18, var19, 8.0F);
         this.studios[var11].render(var6, var16, var17, var18, var19, var9, var10, this.module);
         var6.popClip();
         var6.roundRectOutline(var12, var13, var8, 121.0F, 10.0F, 1.0F, var14 ? B0.m32(-4222985) : B0.m32(633708021));
         var6.text(
            dev.uwuclient.er.o.y.MEDIUM,
            STYLES[var11].displayName,
            var12 + var8 / 2.0F,
            var13 + 94.0F + 12.0F,
            10.5F,
            var14 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2,
            b.CENTER,
            z.MIDDLE
         );
      }
   }

   private float tileWidth() {
      return (this.w - 8.0F) / 2.0F;
   }

   private float tileX(int var1) {
      return this.x + var1 % 2 * (this.tileWidth() + 8.0F);
   }

   private float tileY(int var1) {
      return this.y + 51.0F + var1 / 2 * 129.0F;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0) {
         for (int var4 = 0; var4 < STYLES.length; var4++) {
            float var5 = this.tileX(var4);
            float var6 = this.tileY(var4);
            if (var1 >= var5 && var1 < var5 + this.tileWidth() && var2 >= var6 && var2 < var6 + 121.0F) {
               if (this.module.style.index() != var4) {
                  this.module.style.select(var4);
                  B0.m37(dev.uwuclient.or.h.CLICK);
               }

               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private static final class f {
      private static final float EYE_Y = 3.0F;
      private static final float EYE_Z = 3.7F;
      private static final float LOOK_Y = 0.3F;
      private static final float FOV = (float)Math.toRadians(34.0);
      private static final float A = 2.5F;
      private static final float B = 2.2F;
      private static final float PACE = 2.0F;
      private static final float BOLDER = 1.3F;
      private static final float LONGER = 1.3F;
      private final y style;
      private final int index;
      private final v follower;
      private final w.i look = new w.i();
      private final n.j frame = new n.j();
      private final Matrix4f projection = new Matrix4f();
      private final Matrix4f view = new Matrix4f();
      private double clock;
      private float animation;
      private float lap;
      private double headX;
      private double headY;
      private double headZ;
      private String lastError;

      f(y var1, int var2) {
         this.style = var1;
         this.index = var2;
         this.follower = new v(31 + var2 * 17);
         this.lap = 0.4F + var2 * 1.45F;
      }

      void render(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, int[] var7, m var8) {
         float var9 = var8.length.floatValue() * 1.3F;
         float var10 = var8.size.floatValue() * 1.3F;
         float var11 = this.clock == 0.0 ? Math.min(var9, 1.5F) : var6;
         int var12 = Math.max(1, (int)Math.ceil(var11 / 0.02F));

         for (int var13 = 0; var13 < var12; var13++) {
            this.advance(var11 / var12, var7, var10, var9);
         }

         this.animation += var6;
         this.backdrop(var1, var2, var3, var4, var5, var7);

         try {
            this.draw(var1, var2, var3, var4, var5, var7, var8, var10, var9);
         } catch (RuntimeException var14) {
            if (!var14.toString().equals(this.lastError)) {
               qo.LOGGER.error("uwu client trail preview could not render", var14);
            }

            this.lastError = var14.toString();
         }
      }

      private void backdrop(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int[] var6) {
         float var7 = (float)Math.atan2(2.7F, 3.7F);
         float var8 = var3 + var5 * 0.5F + (float)(Math.tan(Math.atan2(3.0, 3.7F) - var7) / Math.tan(FOV * 0.5F)) * var5 * 0.5F;
         var1.roundRectGradient(var2, var3, var4, var5, 0.0F, 90.0F, B0.m32(-15988201), B0.m32(-14936269));
         var1.push();
         var1.translate(var2 + var4 * 0.5F, var8);
         var1.scale(1.0F, 0.34F);
         var1.softCircle(0.0F, 0.0F, var4 * 0.32F, var4 * 0.26F, dev.uwuclient.er.v.withAlpha(0xFF000000 | var6[1], 0.12F));
         var1.pop();
      }

      private void advance(float var1, int[] var2, float var3, float var4) {
         this.clock += var1;
         this.lap += var1 * 2.0F;
         float var5 = (float)Math.sin(this.lap);
         float var6 = (float)Math.cos(this.lap);
         this.headX = 2.5F * var5;
         this.headZ = 2.2F * var5 * var6;
         this.headY = this.style.atHips() ? 0.85 : 0.0;
         this.follower.follow(this.headX, this.headY, this.headZ, this.clock, var1, this.style, var2, var3, var4);
      }

      private void draw(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int[] var6, m var7, float var8, float var9) {
         if (n.ready(n.PREVIEW)) {
            float var10 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
            float var11 = Math.max(0.5F, var1.pixelScale() * var10);
            int var12 = Math.max(1, Math.round(var4 * var11));
            int var13 = Math.max(1, Math.round(var5 * var11));
            class_6367 var14 = h.TARGETS[this.index];
            if (var14 == null) {
               var14 = new class_6367("uwu client trail preview " + this.style.displayName, var12, var13, true);
               h.TARGETS[this.index] = var14;
            } else if (var14.field_1482 != var12 || var14.field_1481 != var13) {
               var14.method_1234(var12, var13);
            }

            n.g var15 = h.BATCHES[this.index];
            if (var15 == null) {
               var15 = new n.g("preview " + this.style.displayName);
               h.BATCHES[this.index] = var15;
            }

            this.projection.setPerspective(FOV, var4 / var5, 0.05F, 40.0F);
            this.view.setLookAt(0.0F, 0.0F, 0.0F, 0.0F, -2.7F, -3.7F, 0.0F, 1.0F, 0.0F);
            n.j var16 = this.frame;
            var16.viewProj.set(this.projection).mul(this.view);
            var16.viewProj.invert(var16.inverse);
            this.view.positiveX(var16.right);
            this.view.positiveY(var16.up);
            var16.time = this.animation;
            var16.glow = var7.glow.floatValue();
            var16.size = var8;
            var16.style = this.style;
            var16.focal = this.projection.m11() * var13 * 0.5F;
            var16.widest = Math.max(4.0F, var13 * 0.05F);
            var16.furthest = Math.max(12.0F, var13 * 0.3F);
            var16.thinnest = 0.7F;
            var16.nearFade = 0.2F;
            System.arraycopy(var6, 0, var16.palette, 0, 3);
            w.i var17 = this.look;
            var17.style = this.style;
            var17.life = var9;
            var17.size = var8;
            var17.glow = var7.glow.floatValue();
            var17.time = this.animation;
            var17.camX = 0.0;
            var17.camY = 3.0;
            var17.camZ = 3.7F;
            var17.headFade = 0.3F;
            var15.reset();
            h.GEOMETRY.path(this.follower.path, this.clock, var17, var15);
            h.GEOMETRY.motes(this.follower.motes, var17, var15);
            float var18 = this.style.atHips() ? 0.0F : 0.12F;
            h.GEOMETRY.orb((float)this.headX, (float)(this.headY + var18 - 3.0), (float)(this.headZ - 3.7F), 0.1F * var8, var15);
            n.drawPreview(var15, var16, var14);
            var1.image(
               var14.method_71639(),
               RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR),
               true,
               var2,
               var3,
               var4,
               var5,
               0.0F,
               1.0F,
               1.0F,
               0.0F,
               0.0F,
               -1
            );
         }
      }
   }
}
