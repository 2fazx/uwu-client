package dev.uwuclient.e7.m;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1044;
import net.minecraft.class_12137;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class y {
   private static final float STAGE_Y = 51.0F;
   private static final float STAGE_H = 196.0F;
   private static final float TILE_Y = 255.0F;
   private static final float TILE_H = 62.0F;
   private static final float TILE_GAP = 8.0F;
   private static final float TILE_SCENE = 44.0F;
   private static final int STYLES = 10;
   private static final int COLUMNS = 5;
   private static final int ROWS = 2;
   public static final float HEIGHT = 394.0F;
   private static final float STAGE_FIGURE = 4.6F;
   private static final float TILE_FIGURE = 0.92F;
   private static final float PITCH = 0.26F;
   private static final float COS = (float)Math.cos(0.26F);
   private static final float SIN = (float)Math.sin(0.26F);
   private static final float RADIUS = 0.3F;
   private static final float BODY = 1.8F;
   private static final float LOOP = 3.6F;
   private static final float HIT_1 = 1.2F;
   private static final float HIT_2 = 1.62F;
   private static final class_2960 SKIN = class_2960.method_60656("textures/entity/player/wide/kai.png");
   private static final int MAX_POINTS = 160;
   private static final float SEED = 0.21F;
   private static final String HINT = "CLICK FOR A HIT";
   private final dev.uwuclient.ou.v module;
   private final Object[] hoverKeys = new Object[10];
   private final Object stageKey = new Object();
   private final float[] lockedAt = new float[10];
   private float stageLockedAt = -10.0F;
   private int staged = -1;
   private float stageHitAt = -10.0F;
   private float x;
   private float y;
   private float w;
   private float time;
   private float clock;
   private boolean interactive;
   private int first;
   private int second;
   private int accent;
   private float unit;
   private float block;
   private final float[] px = new float[160];
   private final float[] py = new float[160];
   private final float[] pz = new float[160];
   private final float[] pw = new float[160];
   private final int[] pc = new int[160];
   private final float[] nx = new float[160];
   private final float[] ny = new float[160];
   private final Vector3f v = new Vector3f();
   private final Vector3f u = new Vector3f();
   private final Vector3f axis = new Vector3f();
   private final int[] order = new int[4];
   private final float[] depth = new float[4];
   private final Vector3f[] places = new Vector3f[]{new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
   private final Quaternionf[] turns = new Quaternionf[]{new Quaternionf(), new Quaternionf(), new Quaternionf(), new Quaternionf()};
   private final float[] gx = new float[8];
   private final float[] gy = new float[8];
   private final float[] wx = new float[8];
   private final float[] wy = new float[8];
   private final float[] wz = new float[8];

   public y(dev.uwuclient.ou.v var1) {
      this.module = var1;

      for (int var2 = 0; var2 < 10; var2++) {
         this.hoverKeys[var2] = new Object();
         this.lockedAt[var2] = -10.0F;
      }
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      this.clock = this.clock + var6 * this.module.speed.floatValue();
      dev.uwuclient.et.s var7 = dev.uwuclient.et.s.resolve(this.module.palette.get(), this.module.color.argb());
      this.first = var7.first;
      this.second = var7.second;
      this.accent = var7.accent;
      dev.uwuclient.er.w var8 = var1.canvas;
      var8.text(dev.uwuclient.er.o.y.MEDIUM, "Choose a look", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var8.text(dev.uwuclient.er.o.y.REGULAR, "Live, on a sparring partner: point at a look to try it", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var9 = (var4 - 32.0F) / 5.0F;
      int var10 = -1;

      for (int var11 = 0; var11 < 10; var11++) {
         float var12 = var2 + var11 % 5 * (var9 + 8.0F);
         float var13 = var3 + 255.0F + var11 / 5 * 70.0F;
         if (var5 && var1.hover(this.hoverKeys[var11], var12, var13, var9, 62.0F, dev.uwuclient.e7.e.s.a.HAND)) {
            var10 = var11;
         }
      }

      int var22 = this.module.style.index();
      int var23 = var10 >= 0 ? var10 : var22;
      if (var23 != this.staged) {
         if (this.staged >= 0) {
            this.stageLockedAt = this.time;
         }

         this.staged = var23;
      }

      float var24 = var3 + 51.0F;
      boolean var14 = var5 && var1.hover(this.stageKey, var2, var24, var4, 196.0F, dev.uwuclient.e7.e.s.a.HAND);
      this.scene(var8, var2, var24, var4, 196.0F, var23, 4.6F, this.stageLockedAt, true);
      var8.roundRectOutline(var2, var24, var4, 196.0F, 12.0F, 1.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-3826187), var14 ? 0.4F : 0.18F));
      float var15 = var8.textWidth(dev.uwuclient.er.o.y.MEDIUM, "CLICK FOR A HIT", 8.5F);
      var8.roundRect(var2 + 9.0F, var24 + 8.0F, var15 + 12.0F, 17.0F, 8.5F, dev.uwuclient.er.v.withAlpha(B0.m32(-15593956), var14 ? 0.62F : 0.46F));
      var8.text(dev.uwuclient.er.o.y.MEDIUM, "CLICK FOR A HIT", var2 + 15.0F, var24 + 12.0F, 8.5F, var14 ? dev.uwuclient.e7.w.TEXT : dev.uwuclient.e7.w.TEXT_2);

      for (int var16 = 0; var16 < 10; var16++) {
         String var17 = this.module.style.modes().get(var16);
         float var18 = var2 + var16 % 5 * (var9 + 8.0F);
         float var19 = var3 + 255.0F + var16 / 5 * 70.0F;
         boolean var20 = var16 == var22;
         boolean var21 = var16 == var10;
         var8.roundRect(var18, var19, var9, 62.0F, 10.0F, var20 ? B0.m32(-13623231) : (var21 ? B0.m32(-14542287) : B0.m32(-15725540)));
         this.scene(var8, var18 + 3.0F, var19 + 3.0F, var9 - 6.0F, 41.0F, var16, 0.92F, this.lockedAt[var16], false);
         var8.roundRectOutline(var18, var19, var9, 62.0F, 10.0F, 1.0F, var20 ? B0.m32(-4222985) : B0.m32(var21 ? 1170578933 : 633708021));
         var8.text(
            dev.uwuclient.er.o.y.MEDIUM,
            var17,
            var18 + var9 / 2.0F,
            var19 + 44.0F + 9.0F,
            10.5F,
            !var20 && !var21 ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT,
            dev.uwuclient.er.o.b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
      }
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         float var5 = var1 - this.x;
         if (var4 >= 51.0F && var4 < 247.0F) {
            this.stageHitAt = this.time;
            B0.m37(dev.uwuclient.or.h.TARGET_POP);
            return true;
         } else {
            int var6 = (int)Math.floor((var4 - 255.0F) / 70.0F);
            if (var6 >= 0 && var6 < 2 && !(var4 - 255.0F - var6 * 70.0F >= 62.0F)) {
               float var7 = (this.w + 8.0F) / 5.0F;
               int var8 = (int)(var5 / var7);
               int var9 = var6 * 5 + var8;
               if (var8 < 5 && var9 < 10 && var5 - var8 * var7 < var7 - 8.0F) {
                  this.module.style.select(var9);
                  this.lockedAt[var9] = this.time;
                  this.stageLockedAt = this.time;
                  B0.m37(dev.uwuclient.or.h.CLICK);
                  return true;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private void scene(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8, boolean var9) {
      this.unit = Math.max(0.85F, var7 / 2.0F);
      this.block = var7 * 32.0F / 1.875F;
      float var10 = var7 / 2.6F;
      var1.pushClip(var2, var3, var4, var5, var9 ? 12.0F : 8.0F);
      var1.roundRectGradient(var2, var3, var4, var5, var9 ? 12.0F : 8.0F, 90.0F, B0.m32(-15593946), B0.m32(-13950638));
      int var11 = var9 ? 14 : 5;

      for (int var12 = 0; var12 < var11; var12++) {
         float var13 = var2 + var4 * ((0.07F + 0.618034F * var12) % 1.0F);
         float var14 = var3 + var5 * (0.06F + 0.09F * (var12 * 5 % 4));
         float var15 = 0.3F + 0.25F * (float)Math.sin(this.time * 1.6F + var12 * 2.1F + var6);
         var1.circle(var13, var14, var9 ? 0.9F : 0.7F, dev.uwuclient.er.v.withAlpha(-1, var15));
      }

      float var21 = var2 + var4 / 2.0F;
      float var22 = var3 + var5 - Math.max(5.0F, 18.0F * var10);
      var1.glowCircle(
         var21, var22 - 0.80999994F * this.block, 10.0F * var10, 34.0F * var10, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.rgb(this.second), 0.1F)
      );
      var1.roundRectGradient(var2, var22, var4, var5 - (var22 - var3), 0.0F, 90.0F, B0.m32(-14870472), B0.m32(-15725280));
      var1.rect(var2, var22, var4, 1.0F, B0.m32(818257397));
      var1.shadow(var21 - 12.0F * var10, var22 - 2.0F * var10, 24.0F * var10, 4.0F * var10, 2.0F * var10, 5.0F * var10, 1996488704);
      float var23 = this.time % 3.6F;
      float var24 = var9 ? this.time - this.stageHitAt : -1.0F;
      float var16 = this.module.hits.enabled() ? Math.max(Math.max(pulse(var23 - 1.2F), pulse(var23 - 1.62F)), pulse(var24)) : 0.0F;
      float var17 = Math.max(Math.max(hurt(var23 - 1.2F), hurt(var23 - 1.62F)), hurt(var24));
      float var18 = Math.min(1.0F, (this.time - var8) / 0.45F);
      float var19 = B0.m142(0.0F, 0.55F, var18);
      y.z var20 = new y.z(var21, var22, var6, var18, var16, var19);
      this.effect(var1, var20, true);
      figure(var1, var21, var22, var17, var7);
      this.effect(var1, var20, false);
      var1.popClip();
   }

   private static float pulse(float var0) {
      return var0 < 0.0F ? 0.0F : (float)Math.exp(-var0 / 0.14F);
   }

   private static float hurt(float var0) {
      return !(var0 < 0.0F) && !(var0 > 0.5F) ? 1.0F - var0 / 0.5F : 0.0F;
   }

   private void effect(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      String var4 = this.module.style.modes().get(var2.style);
      switch (var4) {
         case "Ghosts":
            this.ghosts(var1, var2, var3);
            break;
         case "Circle":
            this.circle(var1, var2, var3);
            break;
         case "Marker":
            if (!var3) {
               this.marker(var1, var2);
            }
            break;
         case "Crystals":
            this.crystals(var1, var2, var3);
            break;
         case "Square":
            if (!var3) {
               this.square(var1, var2);
            }
            break;
         case "Helix":
            this.helix(var1, var2, var3);
            break;
         case "Focus":
            if (!var3) {
               this.focus(var1, var2);
            }
            break;
         case "Pulse":
            if (!var3) {
               this.pulse(var1, var2);
            }
            break;
         case "Sparkles":
            this.sparkles(var1, var2, var3);
            break;
         default:
            this.orbit(var1, var2, var3);
      }
   }

   private void ghosts(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      float var4 = this.module.size.floatValue();
      float var5 = this.module.glow.floatValue();
      float var6 = 1.0F - B0.m143(var2.lock);
      float var7 = B0.m144(0.3F * var4) * (1.0F + 1.1F * var6) * (1.0F + 0.035F * var2.pulse);
      float var8 = this.clock / 1.3F * (float) (Math.PI * 2) + var6 * var6 * 2.4F;
      float var9 = this.clock / 11.0F * (float) (Math.PI * 2);
      float var10 = 3.1F * (0.35F + 0.65F * B0.m143(var2.lock));
      float var11 = 1.008F;
      float var12 = var2.opacity * (1.0F + 0.5F * var2.pulse);
      float var13 = this.unit;
      byte var14 = 34;

      for (int var15 = 0; var15 < 3; var15++) {
         int var16 = this.colour(var15);
         int var17 = this.colour((var15 + 1) % 3);

         for (int var18 = 0; var18 < var14; var18++) {
            float var19 = var18 / (var14 - 1.0F);
            B0.m145(var15, var8 - var19 * var10, var9, var7, this.v);
            this.point(var18, var2, this.v.x, var11 + this.v.y, this.v.z);
            this.pw[var18] = 0.17F * var4 * this.block * 0.3F * (1.0F - 0.75F * var19);
            this.pc[var18] = dev.uwuclient.er.v.withAlpha(
               vivid(dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.rgb(var16), dev.uwuclient.er.v.rgb(var17), var19 * 0.6F)),
               Math.min(1.0F, (0.35F + 0.4F * var5) * (float)Math.pow(1.0F - var19, 1.35F) * var12)
            );
         }

         this.ribbon(var1, var14, 3.2F * var13, var3, false);

         for (int var20 = 0; var20 < var14; var20++) {
            float var22 = var20 / (var14 - 1.0F);
            this.pw[var20] = 0.55F * var13 * (1.0F - 0.5F * var22);
            this.pc[var20] = dev.uwuclient.er.v.withAlpha(
               dev.uwuclient.er.v.shade(vivid(dev.uwuclient.er.v.rgb(var16)), 0.35F), Math.min(1.0F, (float)Math.pow(1.0F - var22, 1.8F) * var12)
            );
         }

         this.ribbon(var1, var14, 0.8F * var13, var3, false);
         if (this.pz[0] < 0.0F == var3) {
            float var21 = this.px[0];
            float var23 = this.py[0];
            var1.glowCircle(
               var21,
               var23,
               1.5F * var13,
               (5.0F + 6.0F * var5) * var13,
               dev.uwuclient.er.v.withAlpha(vivid(dev.uwuclient.er.v.rgb(var16)), Math.min(1.0F, 0.75F * var12))
            );
            star(
               var1,
               var21,
               var23,
               0.3F * var4 * this.block * 0.32F * (1.0F + 0.25F * var2.pulse),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(vivid(dev.uwuclient.er.v.rgb(var16)), 0.55F), Math.min(1.0F, 0.9F * var12))
            );
            var1.circle(var21, var23, 1.3F * var13, dev.uwuclient.er.v.withAlpha(-1, Math.min(1.0F, var12)));
         }
      }
   }

   private void circle(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      float var4 = this.module.size.floatValue();
      float var5 = this.module.glow.floatValue();
      float var6 = B0.m146(0.3F * var4) * (1.0F + 0.7F * (1.0F - B0.m143(var2.lock))) * (1.0F + 0.035F * var2.pulse);
      float var7 = this.clock / 2.6F * (float) (Math.PI * 2);
      float var8 = 1.8F * B0.m147(var7);
      float var9 = 1.8F * B0.m147(var7 - 0.7F);
      float var10 = this.clock * 0.05F % 1.0F;
      float var11 = var2.opacity * (1.0F + 0.5F * var2.pulse);
      float var12 = this.unit;
      byte var13 = 64;

      for (int var14 = 0; var14 < var13; var14++) {
         float var15 = (float)var14 / var13 * (float) (Math.PI * 2);
         float var16 = (float)(var14 + 1) / var13 * (float) (Math.PI * 2);
         float var17 = (float)Math.sin(var15) * var6;
         float var18 = (float)Math.sin(var16) * var6;
         if (var17 + var18 < 0.0F == var3) {
            float var19 = (float)Math.cos(var15) * var6;
            float var20 = (float)Math.cos(var16) * var6;
            int var21 = dev.uwuclient.er.v.withAlpha(vivid(dev.uwuclient.er.v.rgb(this.paletteAt((float)var14 / var13 + var10))), Math.min(1.0F, 0.42F * var11));
            int var22 = var21 & 16777215;
            float var23 = this.sx(var2, var19);
            float var24 = this.sy(var2, var8, var17);
            float var25 = this.sx(var2, var20);
            float var26 = this.sy(var2, var8, var18);
            float var28 = this.sy(var2, var9, var18);
            float var30 = this.sy(var2, var9, var17);
            var1.triangle(var23, var24, var25, var26, var25, var28, var21, var21, var22);
            var1.triangle(var23, var24, var25, var28, var23, var30, var21, var22, var22);
         }
      }

      for (int var31 = 0; var31 <= var13; var31++) {
         float var33 = (float)var31 / var13 * (float) (Math.PI * 2);
         this.point(var31, var2, (float)Math.cos(var33) * var6, var8, (float)Math.sin(var33) * var6);
         this.pw[var31] = (1.2F + 1.8F * var5) * var12;
         this.pc[var31] = dev.uwuclient.er.v.withAlpha(
            vivid(dev.uwuclient.er.v.rgb(this.paletteAt((float)var31 / var13 + var10))), Math.min(1.0F, 0.4F * var11)
         );
      }

      this.ribbon(var1, var13 + 1, 3.0F * var12, var3, false);

      for (int var32 = 0; var32 <= var13; var32++) {
         this.pw[var32] = 0.6F * var12 * (1.0F + 0.5F * var2.pulse);
         this.pc[var32] = dev.uwuclient.er.v.withAlpha(
            dev.uwuclient.er.v.shade(vivid(dev.uwuclient.er.v.rgb(this.paletteAt((float)var32 / var13 + var10))), 0.3F), Math.min(1.0F, var11)
         );
      }

      this.ribbon(var1, var13 + 1, 0.8F * var12, var3, false);
   }

   private void marker(dev.uwuclient.er.w var1, y.z var2) {
      float var3 = this.module.size.floatValue();
      float var4 = this.module.glow.floatValue();
      float var5 = this.unit;
      float var6 = B0.m148(var2.lock);
      float var7 = B0.m149(1.8F) * var3 * (1.0F + (1.0F - var6) - 0.06F * var2.pulse) * this.block;
      float var8 = var2.cx;
      float var9 = var2.ground - 1.008F * COS * this.block;
      float var10 = var2.opacity * (1.0F + 0.4F * var2.pulse);
      float var11 = this.clock * 0.42F * (float) (Math.PI * 2) - (1.0F - B0.m143(var2.lock)) * 2.2F;
      float var12 = this.clock * -0.06F * (float) (Math.PI * 2) + (1.0F - B0.m143(var2.lock)) * 1.2F;
      float var13 = 0.5F + 0.5F * (float)Math.sin(this.clock / 1.9F * (float) (Math.PI * 2));
      var1.ring(var8, var9, 0.64F * var7, 0.9F * var5, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.rgb(this.first), 0.5F * Math.min(1.0F, var10)));

      for (int var14 = 0; var14 < 2; var14++) {
         float var15 = var11 + var14 * (float) Math.PI;
         int var16 = dev.uwuclient.er.v.shade(vivid(dev.uwuclient.er.v.rgb(this.paletteAt(var15 / (float) (Math.PI * 2) + var14 * 0.5F))), 0.2F);
         float var17 = (float)(-Math.toDegrees(var15));
         var1.arc(
            var8,
            var9,
            0.82F * var7,
            2.2F * var5,
            var17,
            (float)Math.toDegrees(2.2F),
            dev.uwuclient.er.v.withAlpha(var16, Math.min(1.0F, var10)),
            var16 & 16777215,
            true
         );
         float var18 = var8 + (float)Math.cos(var15) * 0.82F * var7;
         float var19 = var9 - (float)Math.sin(var15) * 0.82F * var7;
         var1.glowCircle(var18, var19, 1.4F * var5, (4.0F + 6.0F * var4) * var5, dev.uwuclient.er.v.withAlpha(var16, 0.6F * Math.min(1.0F, var10)));
         star(var1, var18, var19, 0.2F * var7 * (1.0F + 0.4F * var2.pulse), dev.uwuclient.er.v.withAlpha(-1, 0.8F * Math.min(1.0F, var10)));
      }

      float var26 = (1.04F + 0.05F * (var13 - 0.5F) - 0.12F * var2.pulse) * var7;
      int var27 = dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(vivid(dev.uwuclient.er.v.rgb(this.accent)), 0.2F), Math.min(1.0F, var10));

      for (int var28 = 0; var28 < 4; var28++) {
         float var29 = var12 + 0.785398F + var28 * 1.5707963F;
         float var30 = (float)Math.cos(var29);
         float var31 = (float)(-Math.sin(var29));
         float var20 = -var31;
         float var22 = var8 + var30 * (var26 - 0.075F * var7);
         float var23 = var9 + var31 * (var26 - 0.075F * var7);
         float var24 = var8 + var30 * (var26 + 0.02F * var7);
         float var25 = var9 + var31 * (var26 + 0.02F * var7);
         var1.line(var22, var23, var24 + var20 * 0.08F * var7, var25 + var30 * 0.08F * var7, 1.6F * var5, var27);
         var1.line(var22, var23, var24 - var20 * 0.08F * var7, var25 - var30 * 0.08F * var7, 1.6F * var5, var27);
      }
   }

   private void crystals(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      float var4 = this.module.size.floatValue();
      float var5 = this.module.glow.floatValue();
      float var6 = 1.0F - B0.m143(var2.lock);
      float var7 = B0.m150(0.3F * var4) * (1.0F + 0.9F * var6 + 0.06F * var2.pulse);
      float var8 = 0.9F;
      float var9 = var2.opacity;
      int[] var10 = this.order;
      float[] var11 = this.depth;
      Vector3f[] var12 = this.places;
      Quaternionf[] var13 = this.turns;

      for (int var14 = 0; var14 < 4; var14++) {
         var10[var14] = var14;
         B0.m151(var14, this.clock + var6 * var6 * 1.6F, var7, 0.9F, var13[var14], var12[var14]);
         var11[var14] = var12[var14].z * COS + (var8 + var12[var14].y) * SIN;
      }

      for (int var22 = 0; var22 < 3; var22++) {
         for (int var15 = 0; var15 < 3 - var22; var15++) {
            if (var11[var10[var15]] > var11[var10[var15 + 1]]) {
               int var16 = var10[var15];
               var10[var15] = var10[var15 + 1];
               var10[var15 + 1] = var16;
            }
         }
      }

      for (int var23 = 0; var23 < 4; var23++) {
         int var24 = var10[var23];
         Vector3f var25 = var12[var24];
         if (var25.z < 0.0F == var3) {
            float var17 = Math.clamp((var2.lock - var24 * 0.08F) / 0.68F, 0.0F, 1.0F);
            float var18 = B0.m148(var17) * (1.0F + 0.12F * var2.pulse) * var4;
            if (!(var18 <= 0.0F)) {
               int var19 = dev.uwuclient.er.v.rgb(this.colour(var24 % 3));
               float var20 = this.sx(var2, var25.x);
               float var21 = this.sy(var2, var8 + var25.y, var25.z);
               var1.glowCircle(
                  var20,
                  var21,
                  2.0F * this.unit,
                  (5.0F + 8.0F * var5) * var18 * this.unit,
                  dev.uwuclient.er.v.withAlpha(vivid(var19), Math.min(1.0F, (0.35F + 0.35F * var5) * var9 * (1.0F + var2.pulse)))
               );
               this.gem(var1, var2, var25, var8, var13[var24], var18, var19, var9, var2.pulse, var24);
            }
         }
      }
   }

   private void gem(dev.uwuclient.er.w var1, y.z var2, Vector3f var3, float var4, Quaternionf var5, float var6, int var7, float var8, float var9, int var10) {
      float var11 = 0.19F * var6;
      float var12 = 0.074F * var6;
      float[] var13 = this.gx;
      float[] var14 = this.gy;
      float[] var15 = this.wx;
      float[] var16 = this.wy;
      float[] var17 = this.wz;

      for (int var18 = 0; var18 < 8; var18++) {
         if (var18 < 6) {
            float var19 = var18 * (float) (Math.PI * 2) / 6.0F;
            this.v.set((float)Math.cos(var19) * var12, 0.1F * var11, (float)Math.sin(var19) * var12);
         } else {
            this.v.set(0.0F, var18 == 6 ? var11 : -0.82F * var11, 0.0F);
         }

         var5.transform(this.v);
         var15[var18] = var3.x + this.v.x;
         var16[var18] = var4 + var3.y + this.v.y;
         var17[var18] = var3.z + this.v.z;
         var13[var18] = this.sx(var2, var15[var18]);
         var14[var18] = this.sy(var2, var16[var18], var17[var18]);
      }

      float var45 = 0.3F;
      float var46 = 0.9F;
      float var20 = 0.3F;
      int var21 = vivid(var7);
      int var22 = dev.uwuclient.er.v.lerp(var21, B0.m32(-15068618), 0.55F);
      int var23 = dev.uwuclient.er.v.shade(var21, 0.3F);

      for (int var24 = 0; var24 < 12; var24++) {
         int var25 = var24 % 6;
         int var26 = (var24 % 6 + 1) % 6;
         int var27 = var24 < 6 ? 6 : 7;
         float var28 = var15[var25] - var15[var27];
         float var29 = var16[var25] - var16[var27];
         float var30 = var17[var25] - var17[var27];
         float var31 = var15[var26] - var15[var27];
         float var32 = var16[var26] - var16[var27];
         float var33 = var17[var26] - var17[var27];
         float var34 = var29 * var33 - var30 * var32;
         float var35 = var30 * var31 - var28 * var33;
         float var36 = var28 * var32 - var29 * var31;
         float var37 = (var15[var25] + var15[var26] + var15[var27]) / 3.0F - var3.x;
         float var38 = (var16[var25] + var16[var26] + var16[var27]) / 3.0F - (var4 + var3.y);
         float var39 = (var17[var25] + var17[var26] + var17[var27]) / 3.0F - var3.z;
         if (var34 * var37 + var35 * var38 + var36 * var39 < 0.0F) {
            var34 = -var34;
            var35 = -var35;
            var36 = -var36;
         }

         float var40 = (float)Math.sqrt(var34 * var34 + var35 * var35 + var36 * var36);
         if (!(var40 < 1.0E-8F)) {
            var34 /= var40;
            var35 /= var40;
            var36 /= var40;
            float var41 = var35 * SIN + var36 * COS;
            if (!(var41 <= 0.0F)) {
               float var42 = Math.max(0.0F, (var34 * var45 + var35 * var46 + var36 * var20) / 1.0F);
               float var43 = 0.86F + 0.28F * hash(var24 + var10 * 13.0F);
               int var44 = dev.uwuclient.er.v.lerp(var22, var23, Math.clamp(0.25F + 0.55F * var42 * var43 + (var24 < 6 ? 0.2F : 0.0F), 0.0F, 1.0F));
               var44 = dev.uwuclient.er.v.lerp(var44, dev.uwuclient.er.v.shade(var21, 0.4F), (float)Math.pow(1.0F - var41, 2.0) * 0.5F);
               var44 = dev.uwuclient.er.v.lerp(var44, -1, 0.45F * var9);
               var44 = dev.uwuclient.er.v.withAlpha(var44, 0.92F * Math.min(1.0F, var8));
               var1.triangle(var13[var27], var14[var27], var13[var25], var14[var25], var13[var26], var14[var26], var44);
            }
         }
      }

      float var47 = (float)Math.pow(Math.max(0.0, Math.sin(this.clock * 2.3 + var10 * 2.1)), 7.0);
      if (var47 + var9 > 0.02F) {
         star(var1, var13[6], var14[6], 3.5F * var6 * this.unit, dev.uwuclient.er.v.withAlpha(-1, Math.min(1.0F, (var47 + 0.9F * var9) * var8)));
      }
   }

   private void orbit(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      float var4 = this.module.size.floatValue();
      float var5 = this.module.glow.floatValue();
      float var6 = 1.0F - B0.m143(var2.lock);
      float var7 = B0.m152(0.3F * var4) * (1.0F - 0.35F * var6) * (1.0F + 0.035F * var2.pulse);
      B0.m153(0.0F, 1.0F, this.clock, this.u, this.axis);
      float var8 = this.clock / 2.2F * (float) (Math.PI * 2) + var6 * var6 * 3.0F;
      float var9 = 0.972F;
      float var10 = this.clock * 0.04F % 1.0F;
      float var11 = var2.opacity;
      float var12 = this.unit;
      byte var13 = 96;

      for (int var14 = 0; var14 < 2; var14++) {
         for (int var15 = 0; var15 <= var13; var15++) {
            float var16 = (float)var15 / var13 * (float) (Math.PI * 2);
            float var17 = (float)Math.cos(var16);
            float var18 = (float)Math.sin(var16);
            this.point(
               var15,
               var2,
               var7 * (var17 * this.u.x + var18 * this.axis.x),
               var9 + var7 * (var17 * this.u.y + var18 * this.axis.y),
               var7 * (var17 * this.u.z + var18 * this.axis.z)
            );
            float var19 = ((var8 - var16) % (float) (Math.PI * 2) + (float) (Math.PI * 2)) % (float) (Math.PI * 2);
            float var20 = (float)Math.exp(-var19 / 2.4F * 3.0F);
            float var21 = 0.8F + 0.6F * var20 + 0.4F * var2.pulse;
            int var22 = dev.uwuclient.er.v.rgb(this.paletteAt((float)var15 / var13 + var10));
            if (var14 == 0) {
               this.pw[var15] = (1.4F + 2.0F * var5) * var12;
               this.pc[var15] = dev.uwuclient.er.v.withAlpha(vivid(var22), Math.min(1.0F, 0.3F * var21 * var11));
            } else {
               this.pw[var15] = 0.8F * var12 * (1.0F + 0.4F * var20);
               this.pc[var15] = dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(vivid(var22), 0.15F + 0.4F * var20), Math.min(1.0F, var21 * var11));
            }
         }

         this.ribbon(var1, var13 + 1, var14 == 0 ? 3.0F * var12 : 0.8F * var12, var3, false);
      }

      float var23 = (float)Math.cos(var8);
      float var24 = (float)Math.sin(var8);
      float var25 = var7 * (var23 * this.u.x + var24 * this.axis.x);
      float var26 = var9 + var7 * (var23 * this.u.y + var24 * this.axis.y);
      float var27 = var7 * (var23 * this.u.z + var24 * this.axis.z);
      if (var27 < 0.0F == var3) {
         float var28 = this.sx(var2, var25);
         float var29 = this.sy(var2, var26, var27);
         int var30 = dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.rgb(this.accent), -1, 0.25F);
         var1.glowCircle(var28, var29, 1.6F * var12, (5.0F + 7.0F * var5) * var12, dev.uwuclient.er.v.withAlpha(vivid(var30), Math.min(1.0F, 0.7F * var11)));
         star(var1, var28, var29, 0.26F * var4 * this.block * 0.45F * (1.0F + 0.3F * var2.pulse), dev.uwuclient.er.v.withAlpha(-1, Math.min(1.0F, var11)));
      }
   }

   private void square(dev.uwuclient.er.w var1, y.z var2) {
      float var3 = this.module.size.floatValue();
      float var4 = this.module.glow.floatValue();
      float var5 = this.unit;
      float var6 = 1.0F - B0.m143(var2.lock);
      float var7 = B0.m148(var2.lock);
      float var8 = B0.m154(1.8F) * var3 * B0.m155(this.clock) * (1.0F + 1.1F * (1.0F - var7)) * (1.0F - 0.12F * var2.pulse) * this.block;
      if (!(var8 <= 0.5F)) {
         float var9 = B0.m156(this.clock);
         float var10 = this.clock * 0.06F % 1.0F;
         float var11 = var2.cx;
         float var12 = var2.ground - 1.008F * COS * this.block;
         float var13 = Math.min(1.0F, var2.opacity * (1.0F + 0.4F * var2.pulse));
         int var14 = vivid(dev.uwuclient.er.v.rgb(this.paletteAt(var10 + 0.375F)));
         int var15 = vivid(dev.uwuclient.er.v.rgb(this.paletteAt(var10 + 0.875F)));
         int var16 = dev.uwuclient.er.v.lerp(var14, var15, 0.5F);
         float var17 = 0.3F * var8;
         float var18 = var8 - var17;
         var1.push();
         var1.rotateAround(-(B0.m157(this.clock) - var6 * (float) (Math.PI * 2) * 0.25F), var11, var12);
         var1.roundRectRadial(
            var11 - var8,
            var12 - var8,
            2.0F * var8,
            2.0F * var8,
            var17,
            dev.uwuclient.er.v.withAlpha(var16, 0.03F * var13),
            dev.uwuclient.er.v.withAlpha(var16, 0.17F * var13)
         );
         stroke(
            var1,
            var11,
            var12,
            var8,
            var17,
            (2.2F + 3.0F * var4) * var5,
            dev.uwuclient.er.v.withAlpha(var14, 0.16F * var13),
            dev.uwuclient.er.v.withAlpha(var15, 0.16F * var13)
         );
         stroke(
            var1,
            var11,
            var12,
            var8,
            var17,
            0.85F * var5 * (1.0F + 0.3F * var2.pulse),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var14, 0.12F), 0.7F * var13),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var15, 0.12F), 0.7F * var13)
         );

         for (int var19 = 0; var19 < 4; var19++) {
            float var20 = var19 != 0 && var19 != 1 ? -1.0F : 1.0F;
            float var21 = var19 != 1 && var19 != 2 ? -1.0F : 1.0F;
            int var22 = dev.uwuclient.er.v.shade(dev.uwuclient.er.v.lerp(var14, var15, (var20 + var21 + 2.0F) / 4.0F), 0.2F + 0.35F * var9 + 0.4F * var2.pulse);
            int var23 = dev.uwuclient.er.v.withAlpha(var22, var13);
            int var24 = var22 & 16777215;
            float var25 = (1.5F + 0.7F * var9) * var5;
            float var26 = 0.36F * var8;
            var1.arc(var11 + var20 * var18, var12 + var21 * var18, var17, var25, -90.0F + 90.0F * var19, 90.0F, var23, var23, true);
            var1.line(var11 + var20 * var18, var12 + var21 * var8, var11 + var20 * (var18 - var26), var12 + var21 * var8, var25, var23, var24);
            var1.line(var11 + var20 * var8, var12 + var21 * var18, var11 + var20 * var8, var12 + var21 * (var18 - var26), var25, var23, var24);
         }

         var1.rotateAround(-(B0.m158(this.clock) + var6 * 1.4F), var11, var12);
         float var27 = B0.m159(this.clock) * var8;
         stroke(
            var1,
            var11,
            var12,
            var27,
            0.3F * var27,
            0.75F * var5,
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(vivid(dev.uwuclient.er.v.rgb(this.second)), var16, 0.35F), 0.6F * var13),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.lerp(vivid(dev.uwuclient.er.v.rgb(this.second)), var16, 0.35F), 0.6F * var13)
         );
         var1.pop();
         star(
            var1,
            var11,
            var12,
            0.26F * var8 * (1.0F + 0.4F * var2.pulse),
            dev.uwuclient.er.v.withAlpha(
               dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.rgb(this.accent), -1, 0.45F), Math.min(1.0F, (0.55F + 0.45F * var2.pulse) * var13)
            )
         );
      }
   }

   private void helix(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      float var4 = this.module.size.floatValue();
      float var5 = this.module.glow.floatValue();
      float var6 = 1.0F - B0.m143(var2.lock);
      float var7 = B0.m160(0.3F * var4) * (1.0F + 0.55F * var6) * (1.0F + 0.035F * var2.pulse);
      float var8 = this.clock / 3.2F * (float) (Math.PI * 2) + var6 * var6 * 2.2F;
      float var9 = B0.m143(Math.min(1.0F, var2.lock * 1.2F));
      float var10 = this.clock / 1.7F % 1.0F;
      float var11 = since(var2.pulse) / 0.3F;
      float var12 = this.clock * 0.05F % 1.0F;
      float var13 = var2.opacity * (1.0F + 0.4F * var2.pulse);
      float var14 = this.unit;
      byte var15 = 64;

      for (int var16 = 0; var16 < 2; var16++) {
         for (int var17 = 0; var17 <= var15; var17++) {
            B0.m161(var16, (float)var17 / var15, var8, var7, 0.036F, 1.8719999F, this.v);
            this.point(var17, var2, this.v.x, this.v.y, this.v.z);
         }

         for (int var32 = 0; var32 < var15; var32++) {
            if (this.pz[var32] + this.pz[var32 + 1] < 0.0F == var3) {
               float var18 = (var32 + 0.5F) / var15;
               float var19 = B0.m142(0.0F, 0.1F, var18) * (1.0F - B0.m142(var9 - 0.12F, var9, var18));
               if (!(var19 <= 0.0F)) {
                  float var20 = (float)Math.exp(-sq((var18 - (var10 + var16 * 0.5F) % 1.0F) / 0.07F));
                  float var21 = (float)Math.exp(-sq((var18 - var11) / 0.08F));
                  int var22 = vivid(dev.uwuclient.er.v.rgb(this.paletteAt(var18 * 0.55F + var16 * 0.5F + var12)));
                  float var23 = this.px[var32];
                  float var24 = this.py[var32];
                  float var25 = this.px[var32 + 1];
                  float var26 = this.py[var32 + 1];
                  float var27 = (float)Math.sqrt(sq(var25 - var23) + sq(var26 - var24));
                  if (!(var27 < 0.05F)) {
                     float var28 = Math.min(1.0F, 0.26F * (1.0F + 0.8F * var20 + var21) * var19 * var13);
                     float var29 = Math.min(1.0F, Math.min(1.0F, (0.8F + 0.7F * var20 + 1.2F * var21) * var19) * var13);
                     float var30 = 0.5F * var14 * (1.0F + 0.35F * var20 + 0.5F * var21);
                     var1.push();
                     var1.translate((var23 + var25) * 0.5F, (var24 + var26) * 0.5F);
                     var1.rotate((float)Math.atan2(var26 - var24, var25 - var23));
                     float var31 = (0.9F + 1.3F * var5) * var14;
                     var1.glow(-var27 * 0.5F, -var31, var27, 2.0F * var31, 0.0F, (2.0F + 2.6F * var5) * var14, dev.uwuclient.er.v.withAlpha(var22, var28));
                     var1.glow(
                        -var27 * 0.5F,
                        -var30,
                        var27,
                        2.0F * var30,
                        0.0F,
                        0.9F,
                        dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var22, 0.18F + 0.45F * var20 + 0.5F * var21), var29)
                     );
                     var1.pop();
                  }
               }
            }
         }
      }
   }

   private void focus(dev.uwuclient.er.w var1, y.z var2) {
      float var3 = this.module.size.floatValue();
      float var4 = this.module.glow.floatValue();
      float var5 = this.unit;
      float var6 = B0.m162(0.3F) * var3;
      float var7 = B0.m163(var2.lock) * B0.m164(this.clock) * (1.0F - 0.07F * var2.pulse);
      float var8 = (0.3F + var6) * var7 * this.block;
      float var9 = (0.9F + var6 * 0.62F) * var7 * this.block;
      float var10 = Math.min(var8, var9) * 0.42F * B0.m165(this.clock);
      float var11 = Math.min(0.08F * this.block, Math.min(var8, var9) * 0.13F);
      float var12 = var2.cx;
      float var13 = var2.ground - (0.9F + var6 * 0.15F) * COS * this.block;
      float var14 = Math.min(1.0F, var2.opacity * (1.0F + 0.4F * var2.pulse));
      float var15 = this.clock * 0.05F % 1.0F;

      for (int var16 = 0; var16 < 4; var16++) {
         float var17 = var16 != 0 && var16 != 1 ? -1.0F : 1.0F;
         float var18 = var16 != 1 && var16 != 2 ? -1.0F : 1.0F;
         int var19 = vivid(dev.uwuclient.er.v.rgb(this.paletteAt((float)(Math.atan2(-var18, var17) / (float) (Math.PI * 2)) + var15)));
         int var20 = dev.uwuclient.er.v.shade(var19, 0.35F + 0.4F * var2.pulse);

         for (int var21 = 0; var21 < 2; var21++) {
            float var22 = var21 == 0 ? (2.4F + 3.2F * var4) * var5 : var5 * (1.0F + 0.3F * var2.pulse);
            int var23 = var21 == 0 ? dev.uwuclient.er.v.withAlpha(var19, 0.18F * var14) : dev.uwuclient.er.v.withAlpha(var20, var14);
            int var24 = var23 & 16777215;
            var1.arc(var12 + var17 * (var8 - var11), var13 + var18 * (var9 - var11), var11, var22, -90.0F + 90.0F * var16, 90.0F, var23, var23, true);
            var1.line(var12 + var17 * (var8 - var11), var13 + var18 * var9, var12 + var17 * (var8 - var10), var13 + var18 * var9, var22, var23, var24);
            var1.line(var12 + var17 * var8, var13 + var18 * (var9 - var11), var12 + var17 * var8, var13 + var18 * (var9 - var10), var22, var23, var24);
         }
      }
   }

   private void pulse(dev.uwuclient.er.w var1, y.z var2) {
      float var3 = this.module.size.floatValue();
      float var4 = this.module.glow.floatValue();
      float var5 = B0.m166(1.8F) * var3 * (0.4F + 0.6F * B0.m143(var2.lock)) * this.block;
      float var6 = var2.cx;
      float var7 = var2.ground - 1.1159999F * COS * this.block;
      float var8 = Math.min(1.0F, var2.opacity);
      float var9 = this.clock * 0.04F % 1.0F;
      float var10 = (float)Math.floor(this.clock / 1.35F);

      for (int var11 = 3; var11 >= 0; var11--) {
         float var12 = B0.m167(var11, this.clock);
         float var13 = B0.m168(var12) * ((var11 & 1) == 1 ? 0.6F : 1.0F);
         if (var13 > 0.0F) {
            int var14 = vivid(dev.uwuclient.er.v.rgb(this.paletteAt(((var10 - (var11 >> 1)) * 0.37F + (var11 & 1) * 0.5F) % 1.0F + var9)));
            this.wave(var1, var6, var7, B0.m169(var12) * var5, var13 * var8, var14, var4, 0.1F);
         }
      }

      float var15 = since(var2.pulse);
      if (var15 >= 0.0F) {
         int var16 = dev.uwuclient.er.v.lerp(vivid(dev.uwuclient.er.v.rgb(this.paletteAt(var9 + 0.5F))), -1, 0.25F);
         this.wave(var1, var6, var7, B0.m169(var15 / 0.8F) * var5 * 1.15F, Math.min(1.0F, B0.m168(var15 / 0.8F) * 1.3F) * var8, var16, var4, 0.5F);
      }

      float var17 = Math.max(B0.m170(this.clock), var2.pulse);
      float var18 = B0.m171(1.8F) * var3 * (1.0F + 0.4F * var17) * this.block;
      int var19 = vivid(dev.uwuclient.er.v.lerp(dev.uwuclient.er.v.rgb(this.first), dev.uwuclient.er.v.rgb(this.accent), 0.35F));
      var1.glowCircle(
         var6, var7, var18 * 0.6F, var18 * (1.6F + 1.4F * var4), dev.uwuclient.er.v.withAlpha(var19, Math.min(1.0F, (0.22F + 0.34F * var17) * var8))
      );
      var1.circle(
         var6,
         var7,
         Math.max(0.6F, var18 * 0.62F),
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var19, 0.35F + 0.3F * var17), (0.75F + 0.25F * var17) * var8)
      );
      star(var1, var6, var7, var18 * 3.4F * (1.0F + 0.3F * var2.pulse), dev.uwuclient.er.v.withAlpha(-1, Math.min(1.0F, 0.8F * var2.pulse * var8)));
   }

   private void wave(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6, float var7, float var8) {
      if (!(var4 <= 0.5F) && !(var5 <= 0.0F)) {
         float var9 = this.unit;
         var1.circleRadial(var2, var3, var4, var6 & 16777215, dev.uwuclient.er.v.withAlpha(var6, 0.12F * var5));
         var1.ring(var2, var3, var4, (2.0F + 3.0F * var7) * var9, dev.uwuclient.er.v.withAlpha(var6, 0.2F * var5));
         var1.ring(
            var2,
            var3,
            var4,
            0.9F * var9 * (0.8F + 0.4F * var5),
            dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var6, 0.15F + 0.5F * var8), Math.min(1.0F, var5))
         );
      }
   }

   private void sparkles(dev.uwuclient.er.w var1, y.z var2, boolean var3) {
      float var4 = this.module.size.floatValue();
      float var5 = this.module.glow.floatValue();
      float var6 = 1.0F - B0.m143(var2.lock);
      float var7 = B0.m172(0.3F * var4) * (1.0F + 0.8F * var6) * (1.0F + 0.08F * var2.pulse);
      float var8 = Math.min(1.0F, var2.opacity * (1.0F + 0.5F * var2.pulse));

      for (int var9 = 0; var9 < 12; var9++) {
         float var10 = Math.clamp((var2.lock - var9 * 0.03F) / 0.6F, 0.0F, 1.0F);
         float var11 = B0.m173(var9, this.clock, 0.21F, var7, 1.8F, this.v) * B0.m148(var10) * (1.0F + 0.35F * var2.pulse);
         if (!(var11 <= 0.0F) && this.v.z < 0.0F == var3) {
            float var12 = var11 * 0.16F * var4 * this.block;
            float var13 = this.sx(var2, this.v.x);
            float var14 = this.sy(var2, this.v.y, this.v.z);
            int var15 = vivid(dev.uwuclient.er.v.rgb(this.colour(var9 % 3)));
            var1.glowCircle(
               var13, var14, var12 * 0.25F, var12 * (1.2F + var5), dev.uwuclient.er.v.withAlpha(var15, Math.min(1.0F, (0.35F + 0.35F * var5) * var8))
            );
            var1.push();
            var1.rotateAround(-B0.m174(var9, this.clock), var13, var14);
            star(var1, var13, var14, var12, dev.uwuclient.er.v.withAlpha(dev.uwuclient.er.v.shade(var15, 0.5F + 0.3F * var2.pulse), var8));
            var1.pop();
         }
      }
   }

   private static void stroke(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      float var8 = var3 + var5 * 0.5F;
      var0.roundRectOutlineGradient(var1 - var8, var2 - var8, 2.0F * var8, 2.0F * var8, var4 + var5 * 0.5F, var5, 45.0F, var6, var7);
   }

   private static float since(float var0) {
      return var0 > 0.002F ? -0.14F * (float)Math.log(var0) : -1.0F;
   }

   private static float sq(float var0) {
      return var0 * var0;
   }

   private void point(int var1, y.z var2, float var3, float var4, float var5) {
      this.px[var1] = this.sx(var2, var3);
      this.py[var1] = this.sy(var2, var4, var5);
      this.pz[var1] = var5;
   }

   private float sx(y.z var1, float var2) {
      return var1.cx + var2 * this.block;
   }

   private float sy(y.z var1, float var2, float var3) {
      return var1.ground - (var2 * COS - var3 * SIN) * this.block;
   }

   private void ribbon(dev.uwuclient.er.w var1, int var2, float var3, boolean var4, boolean var5) {
      for (int var6 = 0; var6 < var2; var6++) {
         int var7 = var5 ? (var6 - 1 + var2) % var2 : Math.max(0, var6 - 1);
         int var8 = var5 ? (var6 + 1) % var2 : Math.min(var2 - 1, var6 + 1);
         float var9 = this.px[var8] - this.px[var7];
         float var10 = this.py[var8] - this.py[var7];
         float var11 = (float)Math.sqrt(var9 * var9 + var10 * var10);
         if (var11 < 1.0E-5F) {
            this.nx[var6] = 0.0F;
            this.ny[var6] = 1.0F;
         } else {
            this.nx[var6] = -var10 / var11;
            this.ny[var6] = var9 / var11;
         }
      }

      int var15 = var5 ? var2 : var2 - 1;

      for (int var16 = 0; var16 < var15; var16++) {
         int var17 = (var16 + 1) % var2;
         if (this.pz[var16] + this.pz[var17] < 0.0F == var4) {
            int var18 = this.pc[var16];
            int var19 = this.pc[var17];
            if ((var18 | var19) >>> 24 != 0) {
               int var20 = var18 & 16777215;
               int var12 = var19 & 16777215;
               float var13 = this.pw[var16];
               float var14 = this.pw[var17];
               this.band(var1, var16, var17, -var13 - var3, -var13, -var14 - var3, -var14, var20, var18, var12, var19);
               this.band(var1, var16, var17, -var13, var13, -var14, var14, var18, var18, var19, var19);
               this.band(var1, var16, var17, var13, var13 + var3, var14, var14 + var3, var18, var20, var19, var12);
            }
         }
      }
   }

   private void band(dev.uwuclient.er.w var1, int var2, int var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11) {
      float var12 = this.px[var2] + this.nx[var2] * var4;
      float var13 = this.py[var2] + this.ny[var2] * var4;
      float var14 = this.px[var2] + this.nx[var2] * var5;
      float var15 = this.py[var2] + this.ny[var2] * var5;
      float var16 = this.px[var3] + this.nx[var3] * var7;
      float var17 = this.py[var3] + this.ny[var3] * var7;
      float var18 = this.px[var3] + this.nx[var3] * var6;
      float var19 = this.py[var3] + this.ny[var3] * var6;
      var1.triangle(var12, var13, var14, var15, var16, var17, var8, var9, var11);
      var1.triangle(var12, var13, var16, var17, var18, var19, var8, var11, var10);
   }

   private static void star(dev.uwuclient.er.w var0, float var1, float var2, float var3, int var4) {
      if (var4 >>> 24 != 0 && !(var3 <= 0.2F)) {
         float var5 = var3 * 0.16F;
         int var6 = var4 & 16777215;

         for (int var7 = 0; var7 < 4; var7++) {
            float var8 = var7 == 0 ? 1.0F : (var7 == 1 ? -1.0F : 0.0F);
            float var9 = var7 == 2 ? 1.0F : (var7 == 3 ? -1.0F : 0.0F);
            var0.triangle(
               var1 + var8 * var3, var2 + var9 * var3, var1 - var9 * var5, var2 + var8 * var5, var1 + var9 * var5, var2 - var8 * var5, var6, var4, var4
            );
         }

         var0.circle(var1, var2, Math.max(0.6F, var5 * 0.9F), var4);
      }
   }

   private static float hash(float var0) {
      double var1 = Math.sin(var0 * 12.9898) * 43758.5453;
      return (float)(var1 - Math.floor(var1));
   }

   private int paletteAt(float var1) {
      double var2 = var1 * Math.PI * 2.0;
      double var4 = Math.max(Math.cos(var2), 0.0);
      double var6 = Math.max(Math.cos(var2 - (Math.PI * 2.0 / 3.0)), 0.0);
      double var8 = Math.max(Math.cos(var2 + (Math.PI * 2.0 / 3.0)), 0.0);
      var4 *= var4;
      var6 *= var6;
      var8 *= var8 * 0.75;
      double var10 = var4 + var6 + var8;
      int var12 = (int)Math.round(
         (dev.uwuclient.er.v.red(this.first) * var4 + dev.uwuclient.er.v.red(this.second) * var6 + dev.uwuclient.er.v.red(this.accent) * var8) / var10
      );
      int var13 = (int)Math.round(
         (dev.uwuclient.er.v.green(this.first) * var4 + dev.uwuclient.er.v.green(this.second) * var6 + dev.uwuclient.er.v.green(this.accent) * var8) / var10
      );
      int var14 = (int)Math.round(
         (dev.uwuclient.er.v.blue(this.first) * var4 + dev.uwuclient.er.v.blue(this.second) * var6 + dev.uwuclient.er.v.blue(this.accent) * var8) / var10
      );
      return var12 << 16 | var13 << 8 | var14;
   }

   private static int vivid(int var0) {
      float var1 = dev.uwuclient.er.v.red(var0) / 255.0F;
      float var2 = dev.uwuclient.er.v.green(var0) / 255.0F;
      float var3 = dev.uwuclient.er.v.blue(var0) / 255.0F;
      float var4 = 0.299F * var1 + 0.587F * var2 + 0.114F * var3;
      return dev.uwuclient.er.v.argb(
         dev.uwuclient.er.v.alpha(var0) / 255.0F,
         Math.clamp(var4 + (var1 - var4) * 1.6F, 0.0F, 1.0F),
         Math.clamp(var4 + (var2 - var4) * 1.6F, 0.0F, 1.0F),
         Math.clamp(var4 + (var3 - var4) * 1.6F, 0.0F, 1.0F)
      );
   }

   private int colour(int var1) {
      return var1 == 0 ? this.first : (var1 == 1 ? this.second : this.accent);
   }

   private static void figure(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4) {
      GpuTextureView var5;
      try {
         class_1044 var6 = class_310.method_1551().method_1531().method_4619(SKIN);
         var5 = var6.method_71659();
      } catch (IllegalStateException var10) {
         return;
      }

      class_12137 var11 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
      int var7 = dev.uwuclient.er.v.lerp(-1, -19276, var3);
      float var8 = var1 - 8.0F * var4;
      float var9 = var2 - 32.0F * var4;
      part(var0, var5, var11, var8 + 4.0F * var4, var9 + 20.0F * var4, 4, 12, 4, 20, 4, 36, var4, var7);
      part(var0, var5, var11, var8 + 8.0F * var4, var9 + 20.0F * var4, 4, 12, 20, 52, 4, 52, var4, var7);
      part(var0, var5, var11, var8 + 4.0F * var4, var9 + 8.0F * var4, 8, 12, 20, 20, 20, 36, var4, var7);
      part(var0, var5, var11, var8, var9 + 8.0F * var4, 4, 12, 44, 20, 44, 36, var4, var7);
      part(var0, var5, var11, var8 + 12.0F * var4, var9 + 8.0F * var4, 4, 12, 36, 52, 52, 52, var4, var7);
      part(var0, var5, var11, var8 + 4.0F * var4, var9, 8, 8, 8, 8, 40, 8, var4, var7);
   }

   private static void part(
      dev.uwuclient.er.w var0,
      GpuTextureView var1,
      class_12137 var2,
      float var3,
      float var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      float var11,
      int var12
   ) {
      var0.image(
         var1, var2, false, var3, var4, var5 * var11, var6 * var11, var7 / 64.0F, var8 / 64.0F, (var7 + var5) / 64.0F, (var8 + var6) / 64.0F, 0.0F, var12
      );
      var0.image(
         var1, var2, false, var3, var4, var5 * var11, var6 * var11, var9 / 64.0F, var10 / 64.0F, (var9 + var5) / 64.0F, (var10 + var6) / 64.0F, 0.0F, var12
      );
   }

   private record z(float cx, float ground, int style, float lock, float pulse, float opacity) {
   }
}
