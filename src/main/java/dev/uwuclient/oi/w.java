package dev.uwuclient.oi;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import dev.uwuclient.qo;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.ok.x;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.or.h;
import java.util.Locale;
import net.minecraft.class_6367;
import net.minecraft.class_8685;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class w {
   private static final int LILAC = -4222985;
   private static final float TOP = 36.0F;
   private static final float STAGE = 232.0F;
   private static final float GAP = 12.0F;
   private static final float CARD = 96.0F;
   private static final float CARD_GAP = 7.0F;
   private static final float FOOT = 34.0F;
   public static final float HEIGHT = 410.0F;
   private static final z[] STYLES = (z[])((z[])EnumValues.values(z.class));
   private static final float BODY = 32.0F;
   private static final float MODEL_PER_BLOCK = 17.066668F;
   private static final float AVATAR_FOV = (float)Math.toRadians(16.0);
   private static final float AVATAR_ELEVATION = (float)Math.toRadians(7.0);
   private static final float CARD_FOV = (float)Math.toRadians(30.0);
   private static final float CARD_ELEVATION = (float)Math.toRadians(13.0);
   private static final float CARD_DISTANCE = 4.3F;
   private static final float CARD_BODY = 1.25F;
   private static final int BEHIND = 0;
   private static final int IN_FRONT = 1;
   private static final class_6367[] TARGETS = new class_6367[2 + STYLES.length];
   private static final a.w[] BATCHES = new a.w[2 + STYLES.length];
   private final dev.uwuclient.oi.j module;
   private final dev.uwuclient.ex.z[] hovers = new dev.uwuclient.ex.z[STYLES.length + 1];
   private final x.n pose = new x.n();
   private final l geometry = new l();
   private final l.d look = new l.d();
   private final a.m frame = new a.m();
   private final w.j body = new w.j();
   private final Matrix4f projection = new Matrix4f();
   private final Matrix4f view = new Matrix4f();
   private final Vector3f eye = new Vector3f();
   private final Vector3f centre = new Vector3f();
   private float x;
   private float y;
   private float w;
   private float time;
   private double phase;
   private float pulseAge = -1.0F;
   private z shown;
   private z leaving;
   private float presence;
   private float leavingPresence;
   private boolean interactive;
   private z hovered;
   private String lastError;

   public w(dev.uwuclient.oi.j var1) {
      this.module = var1;

      for (int var2 = 0; var2 < this.hovers.length; var2++) {
         this.hovers[var2] = dev.uwuclient.ex.z.smooth(0.0F);
      }
   }

   public void render(s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5 && !var1.masked();
      float var6 = Math.min(var1.dt, 0.1F);
      this.time += var6;
      this.phase = this.phase + var6 * this.module.speed.floatValue();
      if (this.pulseAge >= 0.0F) {
         this.pulseAge += var6;
         if (this.pulseAge >= 1.4F) {
            this.pulseAge = -1.0F;
         }
      }

      dev.uwuclient.er.w var7 = var1.canvas;
      z var8 = this.module.auraStyle();
      z var9 = this.hovered != null ? this.hovered : var8;
      if (this.hovered != null) {
         u.tryOn(this.hovered);
      }

      if (var9 != this.shown) {
         if (this.shown != null && this.presence > 0.0F && (this.leaving == null || this.presence >= this.leavingPresence)) {
            this.leaving = this.shown;
            this.leavingPresence = this.presence;
         }

         this.shown = var9;
         this.presence = this.leaving == null && this.time < 0.2F ? 1.0F : 0.0F;
      }

      this.presence = Math.min(1.0F, this.presence + var6 / 1.1F);
      if (this.leaving != null) {
         this.leavingPresence -= var6 / 0.7F;
         if (this.leavingPresence <= 0.0F) {
            this.leaving = null;
         }
      }

      var7.text(dev.uwuclient.er.o.y.MEDIUM, "Wardrobe", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var7.text(
         dev.uwuclient.er.o.y.REGULAR,
         STYLES.length + " styles",
         var2 + var4,
         var3 + 12.0F,
         10.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.RIGHT,
         dev.uwuclient.er.o.z.TOP
      );
      int[] var10 = u.palette(this.module, this.look.palette);
      this.stage(var1, var7, var2, var3 + 36.0F, var4, var9, var10);
      float var11 = (var4 - (STYLES.length - 1) * 7.0F) / STYLES.length;
      float var12 = var3 + 36.0F + 232.0F + 12.0F;
      z var13 = null;

      for (int var14 = 0; var14 < STYLES.length; var14++) {
         z var15 = STYLES[var14];
         float var16 = var2 + var14 * (var11 + 7.0F);
         boolean var17 = this.interactive && var1.hover(this.hovers[var14], var16, var12, var11, 96.0F, s.a.HAND);
         float var18 = this.hovers[var14].target(var17 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
         if (var17) {
            var13 = var15;
         }

         boolean var19 = var15 == var8;
         var7.roundRect(var16, var12, var11, 96.0F, 10.0F, v.lerp(B0.m32(-15725031), B0.m32(-4222985), (var19 ? 0.1F : 0.025F) + var18 * 0.04F));
         var7.roundRectOutline(var16, var12, var11, 96.0F, 10.0F, var19 ? 1.3F : 1.0F, v.withAlpha(B0.m32(-4222985), var19 ? 0.72F : 0.12F + var18 * 0.2F));
         float var20 = 62.0F;
         float var21 = var16 + var11 / 2.0F;
         var7.glowCircle(
            var21, var12 + var20 * 0.5F + 2.0F, var11 * 0.2F, var11 * 0.5F, v.withAlpha(0xFF000000 | var10[1], 0.05F + 0.08F * var18 + (var19 ? 0.05F : 0.0F))
         );
         var7.pushClip(var16 + 1.0F, var12 + 1.0F, var11 - 2.0F, var20, 9.0F);
         this.card(var7, var14, var16 + 1.0F, var12 + 1.0F, var11 - 2.0F, var20, var18);
         var7.popClip();
         float var22 = Math.clamp(11.0F * (var11 - 10.0F) / Math.max(1.0F, dev.uwuclient.er.o.y.SEMIBOLD.width(var15.displayName, 11.0F)), 9.0F, 11.0F);
         var7.textEllipsized(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var15.displayName,
            var21,
            var12 + 96.0F - 26.0F,
            var22,
            var11 - 10.0F,
            var19 ? dev.uwuclient.e7.w.TEXT : v.lerp(dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.e7.w.TEXT, var18),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         var7.textEllipsized(
            dev.uwuclient.er.o.y.MEDIUM,
            var15.family.toUpperCase(Locale.ROOT),
            var21,
            var12 + 96.0F - 12.0F,
            7.2F,
            var11 - 10.0F,
            v.lerp(dev.uwuclient.e7.w.TEXT_3, B0.m32(-4222985), 0.35F + 0.4F * Math.max(var18, var19 ? 1.0F : 0.0F)),
            b.CENTER,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var19) {
            var7.circle(var16 + var11 - 11.0F, var12 + 11.0F, 5.5F, B0.m32(-4222985));
            var7.icon("check", var16 + var11 - 11.0F, var12 + 11.0F, 8.0F, dev.uwuclient.e7.w.BG_1);
         }
      }

      this.hovered = var13;
      float var23 = var3 + 410.0F - 17.0F;
      var7.circle(var2 + 3.0F, var23, 2.5F, 0xFF000000 | var10[1]);
      var7.textEllipsized(
         dev.uwuclient.er.o.y.REGULAR,
         var9.description,
         var2 + 14.0F,
         var23,
         10.5F,
         var4 - 14.0F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private void stage(s var1, dev.uwuclient.er.w var2, float var3, float var4, float var5, z var6, int[] var7) {
      var2.roundRectGradient(var3, var4, var5, 232.0F, 12.0F, 90.0F, B0.m32(-14870991), B0.m32(-16053995));
      var2.roundRectOutline(var3, var4, var5, 232.0F, 12.0F, 1.0F, B0.m32(633708021));
      var2.pushClip(var3 + 1.0F, var4 + 1.0F, var5 - 2.0F, 230.0F, 11.0F);
      float var8 = var3 + var5 / 2.0F;
      float var9 = 18.0F;
      float var10 = var4 + 232.0F - var9;
      float var11 = 4.93F;
      float var12 = dev.uwuclient.e8.w.yourHeight();
      var2.glowCircle(var8, var10 - 32.0F * var11 * 0.55F, 32.0F * var11 * 0.34F, 32.0F * var11 * 1.0F, v.withAlpha(0xFF000000 | var7[1], 0.13F));

      for (int var13 = 0; var13 < 16; var13++) {
         float var14 = var3 + 14.0F + hash(var13 * 3) * (var5 - 28.0F);
         float var15 = var4 + 8.0F + hash(var13 * 3 + 1) * 180.95999F;
         float var16 = 0.5F + 0.5F * (float)Math.sin(this.time * (0.7F + hash(var13 * 3 + 2)) + var13);
         var2.circle(var14, var15, 0.6F + hash(var13 * 7) * 0.7F, v.withAlpha(-1, 0.08F + 0.25F * var16));
      }

      var2.push();
      var2.translate(var8, var10);
      var2.scale(1.0F, 0.24F);
      var2.softCircle(0.0F, 0.0F, var5 * 0.16F, var5 * 0.12F, -1341979384);
      var2.softCircle(0.0F, 0.0F, var5 * 0.2F, var5 * 0.16F, v.withAlpha(0xFF000000 | var7[0], 0.07F));
      var2.ring(0.0F, 0.0F, var5 * 0.26F, 0.8F, v.withAlpha(B0.m32(-4222985), 0.2F));
      var2.pop();
      boolean var18 = this.interactive && var1.hover(this.hovers[this.hovers.length - 1], var3, var4, var5, 232.0F, s.a.HAND);
      float var19 = this.hovers[this.hovers.length - 1].target(var18 ? 1.0F : 0.0F).update(t.HOVER.dt(var1.dt));
      this.pose.yaw = 0.42F + 0.22F * (float)Math.sin(this.time * 0.3F);
      this.pose.time = this.time;
      this.pose.headYaw = 0.12F * (float)Math.sin(this.time * 0.45F);
      this.pose.headPitch = 0.04F;
      this.pose.capeLean = 7.0F;
      boolean var20 = false;

      try {
         var20 = this.stageAura(var2, var3, var4, var5, 232.0F, var11, var9, var12);
      } catch (RuntimeException var17) {
         if (!var17.toString().equals(this.lastError)) {
            qo.LOGGER.error("uwu client aura wardrobe could not render", var17);
         }

         this.lastError = var17.toString();
      }

      if (var20) {
         this.showPicture(var2, 0, var3, var4, var5, 232.0F);
      }

      class_8685 var21 = dev.uwuclient.ok.t.skin();
      if (var21 != null) {
         dev.uwuclient.ok.x.draw(var2, var21, this.pose, var3, var4, var5, 232.0F, var11, var9, 1.0F, var19 * 0.5F, this.time);
      }

      if (var20) {
         this.showPicture(var2, 1, var3, var4, var5, 232.0F);
      }

      var2.text(
         dev.uwuclient.er.o.y.MEDIUM,
         String.format(Locale.ROOT, "%02d / %s", var6.ordinal() + 1, B0.m50(var6.displayName).toUpperCase(Locale.ROOT)),
         var3 + 14.0F,
         var4 + 17.0F,
         8.6F,
         dev.uwuclient.e7.w.TEXT_2,
         b.LEFT,
         dev.uwuclient.er.o.z.TOP,
         0.06F
      );
      var2.text(
         dev.uwuclient.er.o.y.REGULAR,
         "Click for a pulse",
         var8,
         var4 + 232.0F - 9.0F,
         9.0F,
         var19 > 0.5F ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3,
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
      var2.popClip();
   }

   private boolean stageAura(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      if (!a.ready(a.PREVIEW)) {
         return false;
      } else {
         float var9 = var5 / var6;
         float var10 = var9 / (2.0F * (float)Math.tan(AVATAR_FOV / 2.0F));
         float var11 = (var5 / 2.0F - var7) / var6;
         this.eye.set(0.0F, (var11 + var10 * (float)Math.sin(AVATAR_ELEVATION)) / 17.066668F, var10 * (float)Math.cos(AVATAR_ELEVATION) / 17.066668F);
         this.centre.set(0.0F, var11 / 17.066668F, 0.0F);
         this.body.set(this.eye, 1.8F * var8, 1.0F);
         float var12 = var10 / 17.066668F;
         this.projection.setPerspective(AVATAR_FOV, var4 / var5, Math.max(0.1F, var12 - 8.0F), var12 + 8.0F);
         l.d var13 = this.look;
         var13.size = this.module.size.floatValue();
         var13.speed = this.module.speed.floatValue();
         var13.phase = this.phase;
         var13.pulse = u.pulseAt(this.pulseAge);
         var13.bold = 1.0F;
         var13.haze = 1.0F;
         Vector3f var14 = this.frame.forward.set(this.centre).sub(this.eye).normalize();
         this.frame.split = -this.eye.x * var14.x + (0.9F * var8 - this.eye.y) * var14.y - this.eye.z * var14.z;

         for (int var15 = 0; var15 <= 1; var15++) {
            a.w var16 = this.batch(var15);
            var16.reset();
            if (this.leaving != null) {
               var13.style = this.leaving;
               var13.presence = this.leavingPresence;
               this.geometry.draw(this.body, var13, var16);
            }

            var13.style = this.shown;
            var13.presence = this.presence;
            this.geometry.draw(this.body, var13, var16);
            this.frame.side = var15 == 0 ? 1.0F : -1.0F;
            this.draw(var1, var15, var4, var5, var16);
         }

         return true;
      }
   }

   private void card(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      if (a.ready(a.PREVIEW)) {
         try {
            float var8 = CARD_ELEVATION;
            this.centre.set(0.0F, 0.6875F, 0.0F);
            this.eye.set(0.0F, this.centre.y + 4.3F * (float)Math.sin(var8), 4.3F * (float)Math.cos(var8));
            this.body.set(this.eye, 1.25F, 1.0F);
            this.projection.setPerspective(CARD_FOV, var5 / var6, 0.5F, 20.0F);
            l.d var9 = this.look;
            var9.style = STYLES[var2];
            var9.size = 0.95F;
            var9.speed = this.module.speed.floatValue();
            var9.phase = this.phase + var2 * 1.7;
            var9.presence = 1.0F;
            var9.pulse = 0.25F * var7;
            var9.bold = 1.2F;
            var9.haze = 0.0F;
            this.frame.side = 0.0F;
            a.w var10 = this.batch(2 + var2);
            var10.reset();
            this.geometry.draw(this.body, var9, var10);
            this.draw(var1, 2 + var2, var5, var6, var10);
            this.showPicture(var1, 2 + var2, var3, var4, var5, var6);
         } catch (RuntimeException var11) {
            if (!var11.toString().equals(this.lastError)) {
               qo.LOGGER.error("uwu client aura card could not render", var11);
            }

            this.lastError = var11.toString();
         }
      }
   }

   private a.w batch(int var1) {
      a.w var2 = BATCHES[var1];
      if (var2 == null) {
         var2 = new a.w("wardrobe " + var1);
         BATCHES[var1] = var2;
      }

      return var2;
   }

   private void draw(dev.uwuclient.er.w var1, int var2, float var3, float var4, a.w var5) {
      float var6 = (float)Math.hypot(var1.transform().m00(), var1.transform().m01());
      float var7 = Math.max(0.5F, var1.pixelScale() * var6);
      int var8 = Math.max(1, Math.round(var3 * var7));
      int var9 = Math.max(1, Math.round(var4 * var7));
      class_6367 var10 = TARGETS[var2];
      if (var10 == null) {
         var10 = new class_6367("uwu client aura wardrobe " + var2, var8, var9, true);
         TARGETS[var2] = var10;
      } else if (var10.field_1482 != var8 || var10.field_1481 != var9) {
         var10.method_1234(var8, var9);
      }

      this.view.setLookAt(0.0F, 0.0F, 0.0F, this.centre.x - this.eye.x, this.centre.y - this.eye.y, this.centre.z - this.eye.z, 0.0F, 1.0F, 0.0F);
      a.m var11 = this.frame;
      var11.viewProj.set(this.projection).mul(this.view);
      var11.viewProj.invert(var11.inverse);
      var11.time = (float)(this.phase % 3600.0);
      var11.glow = this.module.glow.floatValue();
      var11.focal = this.projection.m11() * var9 * 0.5F;
      var11.widest = Math.max(4.0F, var9 * 0.04F);
      var11.furthest = Math.max(12.0F, var9 * 0.22F);
      var11.thinnest = 0.7F;
      var11.nearGone = 0.0F;
      var11.nearWhole = 0.01F;
      a.drawPreview(var5, var11, var10);
   }

   private void showPicture(dev.uwuclient.er.w var1, int var2, float var3, float var4, float var5, float var6) {
      class_6367 var7 = TARGETS[var2];
      if (var7 != null) {
         var1.image(
            var7.method_71639(), RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), true, var3, var4, var5, var6, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, -1
         );
      }
   }

   private void pulse() {
      this.pulseAge = 0.0F;
      u.pulse();
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w)) {
         float var4 = var2 - this.y;
         if (var4 >= 36.0F && var4 < 268.0F) {
            this.pulse();
            B0.m37(h.CLICK);
            return true;
         } else {
            float var5 = 280.0F;
            float var6 = (this.w - (STYLES.length - 1) * 7.0F) / STYLES.length;
            int var7 = (int)((var1 - this.x) / (var6 + 7.0F));
            if (!(var4 < var5) && !(var4 >= var5 + 96.0F) && var7 < STYLES.length && !(var1 - this.x - var7 * (var6 + 7.0F) > var6)) {
               if (this.module.auraStyle() != STYLES[var7]) {
                  this.module.style.set(STYLES[var7].displayName);
               }

               this.pulse();
               B0.m37(h.SELECT);
               return true;
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static float hash(int var0) {
      int var1 = var0 * 668265261;
      var1 ^= var1 >>> 15;
      var1 *= 739982445;
      var1 ^= var1 >>> 12;
      return (var1 & 65535) / 65535.0F;
   }

   private static final class j implements l.z {
      private float x;
      private float y;
      private float z;
      private float height;
      private float width;

      void set(Vector3f var1, float var2, float var3) {
         this.x = -var1.x;
         this.y = -var1.y;
         this.z = -var1.z;
         this.height = var2;
         this.width = var3;
      }

      @Override
      public void feet(float var1, float[] var2) {
         var2[0] = this.x;
         var2[1] = this.y;
         var2[2] = this.z;
      }

      @Override
      public float height() {
         return this.height;
      }

      @Override
      public float width() {
         return this.width;
      }
   }
}
