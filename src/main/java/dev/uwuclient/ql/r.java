package dev.uwuclient.ql;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.opt.EnumValues;
import net.minecraft.class_6367;
import org.joml.Matrix4f;

public final class r {
   private static final y[] STYLES = (y[])((y[])EnumValues.values(y.class));
   private static final class_6367[] TARGETS = new class_6367[STYLES.length];
   private static final n.g[] BATCHES = new n.g[STYLES.length];
   private static final w GEOMETRY = new w();
   private static final float EYE_Y = 3.0F;
   private static final float EYE_Z = 3.7F;
   private static final float LOOK_Y = 0.3F;
   private static final float FOV = (float)Math.toRadians(36.0);
   private static final float A = 2.3F;
   private static final float B = 2.0F;
   private static final float PACE = 2.0F;
   private static final float BOLDER = 1.3F;
   private static final float LONGER = 1.3F;
   private final r.f[] studios = new r.f[STYLES.length];
   private final int[] palette = new int[3];

   public r() {
      for (int var1 = 0; var1 < STYLES.length; var1++) {
         this.studios[var1] = new r.f(STYLES[var1], var1);
      }
   }

   public static int count() {
      return STYLES.length;
   }

   public static String label(int var0) {
      return STYLES[var0].displayName;
   }

   public int[] palette() {
      return o.palette(dev.uwuclient.eb.y.TRAIL, this.palette);
   }

   public void draw(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!(var5 < 2.0F) && !(var6 < 2.0F)) {
         this.studios[var2].render(var1, var3, var4, var5, var6, var8, o.palette(dev.uwuclient.eb.y.TRAIL, this.palette), var7);
      }
   }

   private static final class f {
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
      private float lastTime = -1.0F;
      private int frames;
      private boolean quick;
      private double headX;
      private double headY;
      private double headZ;
      private String lastError;

      f(y var1, int var2) {
         this.style = var1;
         this.index = var2;
         this.follower = new v(53 + var2 * 17);
         this.lap = 0.4F + var2 * 1.45F;
      }

      void render(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, int[] var7, float var8) {
         m var9 = dev.uwuclient.eb.y.TRAIL;
         float var10 = var9.length.floatValue() * 1.3F;
         float var11 = var9.size.floatValue() * 1.3F;
         if (var6 != this.lastTime) {
            float var12 = this.lastTime < 0.0F ? Math.min(var10, 1.5F) : Math.clamp(var6 - this.lastTime, 0.0F, 0.1F);
            this.quick = this.lastTime >= 0.0F && var6 - this.lastTime < 0.02F;
            this.lastTime = var6;
            this.frames++;
            int var13 = Math.max(1, (int)Math.ceil(var12 / 0.02F));

            for (int var14 = 0; var14 < var13; var14++) {
               this.advance(var12 / var13, var7, var11, var10, var8);
            }

            this.animation += var12;
         }

         this.backdrop(var1, var2, var3, var4, var5, var7);
         if (!(var1.alpha() <= 0.004F) && n.ready(n.PREVIEW)) {
            class_6367 var16 = r.TARGETS[this.index];
            if (var16 != null && this.quick && var8 < 0.01F && (this.frames + this.index & 1) == 1) {
               float var17 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
               float var18 = Math.max(0.5F, var1.pixelScale() * var17);
               if (var16.field_1482 == Math.max(1, Math.round(var4 * var18)) && var16.field_1481 == Math.max(1, Math.round(var5 * var18))) {
                  var1.image(
                     var16.method_71639(),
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
                  return;
               }
            }

            try {
               this.draw(var1, var2, var3, var4, var5, var7, var9, var11, var10);
            } catch (RuntimeException var15) {
               if (!var15.toString().equals(this.lastError)) {
                  qo.LOGGER.error("uwu client atelier trail could not render", var15);
               }

               this.lastError = var15.toString();
            }
         }
      }

      private void backdrop(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int[] var6) {
         float var7 = (float)Math.atan2(2.7F, 3.7F);
         float var8 = var3 + var5 * 0.5F + (float)(Math.tan(Math.atan2(3.0, 3.7F) - var7) / Math.tan(r.FOV * 0.5F)) * var5 * 0.5F;
         var1.roundRectGradient(var2, var3, var4, var5, 0.0F, 90.0F, B0.m32(-15988201), B0.m32(-14936269));
         var1.push();
         var1.translate(var2 + var4 * 0.5F, var8);
         var1.scale(1.0F, 0.34F);
         var1.softCircle(0.0F, 0.0F, var4 * 0.34F, var4 * 0.28F, dev.uwuclient.er.v.withAlpha(0xFF000000 | var6[1], 0.14F));
         var1.pop();
      }

      private void advance(float var1, int[] var2, float var3, float var4, float var5) {
         this.clock += var1;
         this.lap += var1 * 2.0F * (1.0F + 0.35F * var5);
         float var6 = (float)Math.sin(this.lap);
         float var7 = (float)Math.cos(this.lap);
         this.headX = 2.3F * var6;
         this.headZ = 2.0F * var6 * var7;
         this.headY = this.style.atHips() ? 0.85 : 0.0;
         this.follower.follow(this.headX, this.headY, this.headZ, this.clock, var1, this.style, var2, var3, var4);
      }

      private void draw(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int[] var6, m var7, float var8, float var9) {
         float var10 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
         float var11 = Math.max(0.5F, var1.pixelScale() * var10);
         int var12 = Math.max(1, Math.round(var4 * var11));
         int var13 = Math.max(1, Math.round(var5 * var11));
         class_6367 var14 = r.TARGETS[this.index];
         if (var14 == null) {
            var14 = new class_6367("uwu client atelier trail " + this.style.displayName, var12, var13, true);
            r.TARGETS[this.index] = var14;
         } else if (var14.field_1482 != var12 || var14.field_1481 != var13) {
            var14.method_1234(var12, var13);
         }

         n.g var15 = r.BATCHES[this.index];
         if (var15 == null) {
            var15 = new n.g("atelier " + this.style.displayName);
            r.BATCHES[this.index] = var15;
         }

         this.projection.setPerspective(r.FOV, var4 / var5, 0.05F, 40.0F);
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
         r.GEOMETRY.path(this.follower.path, this.clock, var17, var15);
         r.GEOMETRY.motes(this.follower.motes, var17, var15);
         float var18 = this.style.atHips() ? 0.0F : 0.12F;
         r.GEOMETRY.orb((float)this.headX, (float)(this.headY + var18 - 3.0), (float)(this.headZ - 3.7F), 0.1F * var8, var15);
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
