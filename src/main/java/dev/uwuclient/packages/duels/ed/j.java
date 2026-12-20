package dev.uwuclient.packages.duels.ed;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ed.v;
import dev.uwuclient.er.w;
import dev.uwuclient.et.s;
import dev.uwuclient.ex.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class j {
   private static final int DANGER_RGB = 16735364;
   private static final float LINE_RADIUS = 0.024F;
   private static final float LINE_REACH = 0.2F;
   private static final float TRACE_RADIUS = 0.028F;
   private static final float TRACE_REACH = 0.22F;
   private static final float BEAD_RADIUS = 0.085F;
   private static final float RING_LINE = 0.018F;
   private static final float FADE_IN = 0.4F;
   private static final float FALL_SHOWN = 6.0F;
   private static final float PLAN_GIVES_WAY = 0.35F;
   private static final float TRACE_HOLD = 0.3F;
   private static final float TRACE_FADE = 0.9F;
   private static final float PULSE = 0.6F;
   private static final float LONGEST = 3.5F;
   private static final int MAX_LAUNCHES = 4;
   private static final float LABEL_LIFT = 8.0F;
   private static final float LABEL_SIZE = 1.25F;
   private static boolean framed;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float focal;
   private static GpuBufferSlice fog;
   private static final h GEOMETRY = new h();
   private static final d.u FRAME = new d.u();
   private static d.j batch;
   private static class_638 lastLevel;
   private static long lastNanos;
   private static float animation;
   private static String lastError;
   private static final j.e preview = new j.e();
   private static final z presence = z.smooth(0.0F);
   private static final z readiness = z.smooth(0.0F);
   private static final z danger = z.smooth(0.0F);
   private static final z labelPresence = z.smooth(0.0F);
   private static final x previewLabel = new x();
   private static class_1309 previewTarget;
   private static final List<j.c> launches = new ArrayList<>();
   private static final float[] XS = new float[256];
   private static final float[] YS = new float[256];
   private static final float[] ZS = new float[256];
   private static final float[] AS = new float[256];
   private static final float[] DS = new float[256];
   private static final float[] SCREEN = new float[2];
   private static boolean frozen;
   static int devBeads;
   static float devBeadScale = 1.0F;

   private j() {
   }

   static void hit(class_1309 var0, dev.uwuclient.packages.duels.ed.e.j var1) {
      v var2 = y.HIT_FLICK;
      if (!var2.path.is("Off") || var2.trace.enabled() || var2.label.enabled()) {
         if (launches.size() >= 4) {
            launches.remove(0);
         }

         j.c var3 = new j.c();
         var3.target = var0;
         class_243 var4 = var0.method_73189();
         var3.sx = var4.field_1352;
         var3.sy = var4.field_1351;
         var3.sz = var4.field_1350;
         var3.shown.take(var1.flight, dev.uwuclient.packages.duels.ed.c.totem(var0), var0.method_17681() / 2.0F, true);
         var3.danger = var1.flight.danger == p.f.NONE ? 0.0F : 1.0F;
         var3.label.show(var3.shown.danger, var3.shown.fallHearts, var3.shown.lethal, var3.shown.totem);
         var3.label.snap();
         var3.px[0] = 0.0F;
         var3.py[0] = 0.0F;
         var3.pz[0] = 0.0F;
         var3.points = 1;
         launches.add(var3);
         if (var0 == previewTarget) {
            presence.snap(Math.min(presence.value(), 0.35F));
         }
      }
   }

   static void clear() {
      launches.clear();
      previewTarget = null;
      presence.snap(0.0F);
      labelPresence.snap(0.0F);
      d.closeLayer();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = y.HIT_FLICK.enabled();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         var1.positiveX(FRAME.right);
         var1.positiveY(FRAME.up);
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         class_276 var5 = class_310.method_1551().method_1522();
         focal = var2.m11() * var5.field_1481 * 0.5F;
         fog = var3;
      }
   }

   public static void render(float var0) {
      boolean var1 = framed;
      framed = false;
      class_310 var2 = class_310.method_1551();
      class_638 var3 = var2.field_1687;
      if (var3 != lastLevel) {
         lastLevel = var3;
         launches.clear();
         previewTarget = null;
      }

      if (var1 && var3 != null) {
         long var4 = System.nanoTime();
         float var6 = lastNanos == 0L ? 0.0F : Math.min((float)(var4 - lastNanos) / 1.0E9F, 0.1F);
         lastNanos = var4;
         if (var2.method_1493() || frozen) {
            var6 = 0.0F;
         }

         animation += var6;

         try {
            v var7 = y.HIT_FLICK;
            updatePreview(var7, var6);
            updateLaunches(var7, var6, var0);
            draw(var2, var7, var0);
            labels(var2, var7, var0, var6);
         } catch (Throwable var9) {
            String var8 = var9.getClass().getName();
            if (!var8.equals(lastError)) {
               lastError = var8;
               qo.LOGGER.error("uwu client hit flick failed", var9);
            }
         }
      } else {
         lastNanos = 0L;
      }
   }

   private static void updatePreview(v var0, float var1) {
      class_1309 var2 = t.focus();
      dev.uwuclient.packages.duels.ed.e.j var3 = t.next();
      boolean var4 = var2 != null && !var0.path.is("Off") && (var0.path.is("Always") || var3.flick) && !launched(var2);
      if (var4) {
         boolean var5 = var2 != previewTarget || presence.value() < 0.02F;
         previewTarget = var2;
         preview.take(var3.flight, dev.uwuclient.packages.duels.ed.c.totem(var2), var2.method_17681() / 2.0F, var5);
         danger.target(var3.flight.danger == p.f.NONE ? 0.0F : 1.0F);
         readiness.target(t.ready() ? 1.0F : 0.0F);
         if (var5) {
            danger.snap(danger.target());
            readiness.snap(readiness.target());
         }

         boolean var6 = var0.label.enabled() && preview.danger != p.f.NONE;
         if (var6) {
            previewLabel.show(preview.danger, preview.fallHearts, preview.lethal, preview.totem);
            if (labelPresence.value() < 0.02F) {
               previewLabel.snap();
            }
         }

         labelPresence.target(var6 ? 1.0F : 0.0F);
      } else {
         labelPresence.target(0.0F);
      }

      presence.target(var4 ? 1.0F : 0.0F);
      float var7 = dev.uwuclient.ex.t.HOVER.dt(var1);
      presence.update(var7);
      readiness.update(var7);
      danger.update(var7);
      labelPresence.update(var7);
      previewLabel.update(var7);
      preview.glide(1.0F - (float)Math.exp(-var1 * 16.0F));
      if (presence.value() < 0.004F && !var4) {
         previewTarget = null;
      }
   }

   private static boolean launched(class_1309 var0) {
      for (j.c var2 : launches) {
         if (var2.target == var0 && (var2.landedAt < 0.0F || var2.age - var2.landedAt < 0.25F)) {
            return true;
         }
      }

      return false;
   }

   private static void updateLaunches(v var0, float var1, float var2) {
      for (int var3 = launches.size() - 1; var3 >= 0; var3--) {
         j.c var4 = launches.get(var3);
         var4.age += var1;
         class_1309 var5 = var4.target;
         boolean var6 = var5.method_31481() || !var5.method_5805();
         if (!var6 && var4.landedAt < 0.0F) {
            class_243 var7 = var5.method_30950(var2);
            float var8 = (float)(var7.field_1352 - var4.sx);
            float var9 = (float)(var7.field_1351 - var4.sy);
            float var10 = (float)(var7.field_1350 - var4.sz);
            int var11 = var4.points - 1;
            float var12 = var8 - var4.px[var11];
            float var13 = var9 - var4.py[var11];
            float var14 = var10 - var4.pz[var11];
            if (var12 * var12 + var13 * var13 + var14 * var14 > 9.0E-4F && var4.points < var4.px.length) {
               var4.px[var4.points] = var8;
               var4.py[var4.points] = var9;
               var4.pz[var4.points] = var10;
               var4.points++;
            }

            if (!var5.method_24828() && !var5.method_5799() && !var5.method_5771()) {
               var4.airborne = true;
            } else if ((var4.airborne || var4.age > 0.3F) && var4.age > 0.08F) {
               var4.landedAt = var4.age;
            }
         } else if (var6 && var4.landedAt < 0.0F) {
            var4.landedAt = var4.age;
         }

         var4.label.update(dev.uwuclient.ex.t.HOVER.dt(var1));
         boolean var15 = var4.age > 3.5F || var4.landedAt >= 0.0F && var4.age - var4.landedAt > 1.3000001F;
         if (var15) {
            launches.remove(var3);
         }
      }
   }

   private static void draw(class_310 var0, v var1, float var2) {
      if (fog != null && (!(presence.value() < 0.004F) || !launches.isEmpty()) && d.ready()) {
         class_276 var3 = var0.method_1522();
         GpuTextureView var4 = var3.method_71639();
         GpuTextureView var5 = var3.method_71640();
         if (var4 != null && var5 != null) {
            if (batch == null) {
               batch = new d.j();
            }

            batch.reset();
            if (previewTarget != null && presence.value() > 0.004F) {
               class_243 var6 = previewTarget.method_30950(var2);
               float var7 = presence.value() * (0.42F + 0.58F * readiness.value());
               shape(preview, var6.field_1352, var6.field_1351, var6.field_1350, var7, danger.value(), 0.0F, true, 0.0F, batch);
            }

            for (j.c var10 : launches) {
               drawLaunch(var1, var10, batch);
            }

            if (batch.quads() != 0) {
               d.u var9 = FRAME;
               var9.viewProj.set(viewProj);
               var9.inverse.set(inverse);
               var9.time = animation;
               var9.glow = 0.8F;
               var9.focal = focal;
               var9.widest = Math.max(5.0F, var3.field_1481 * 0.008F);
               var9.furthest = Math.max(26.0F, var3.field_1481 * 0.05F);
               var9.thinnest = 0.7F;
               var9.nearFade = 0.9F;
               s var11 = s.resolve(var1.palette.get(), var1.color.argb());
               var9.palette[0] = var11.first;
               var9.palette[1] = var11.second;
               var9.palette[2] = var11.accent;
               var9.danger = 16735364;
               d.draw(batch, var9, var4, var5, fog);
            }
         }
      }
   }

   private static void shape(j.e var0, double var1, double var3, double var5, float var7, float var8, float var9, boolean var10, float var11, d.j var12) {
      int var13 = Math.min(var0.count, XS.length);
      if (var13 >= 2 && !(var7 <= 0.004F)) {
         float var14 = (float)(var1 - camX);
         float var15 = (float)(var3 - camY);
         float var16 = (float)(var5 - camZ);
         float var17 = 0.06F;

         for (int var18 = 0; var18 < var13; var18++) {
            float var19 = (float)var18 / (var13 - 1);
            XS[var18] = var14 + var0.x[var18];
            YS[var18] = var15 + var0.y[var18] + var17;
            ZS[var18] = var16 + var0.z[var18];
            float var20 = var7;
            if (var0.fallsAway) {
               var20 = var7 * (1.0F - smooth(0.55F, 1.0F, var19));
            }

            AS[var18] = var20;
            DS[var18] = var8 * smooth(0.12F, 0.65F, var19);
         }

         GEOMETRY.line(XS, YS, ZS, AS, DS, var13, 0.024F, 0.2F, 0.4F, 0.0F, var12);
         if (var10) {
            float var24 = 0.0F;
            devBeads = Math.max(0, var13 - 2);

            for (int var26 = 1; var26 < var13 - 1; var26++) {
               float var28 = XS[var26] - XS[var26 - 1];
               float var21 = YS[var26] - YS[var26 - 1];
               float var22 = ZS[var26] - ZS[var26 - 1];
               var24 += (float)Math.sqrt(var28 * var28 + var21 * var21 + var22 * var22);
               float var23 = AS[var26] * smooth(0.24000001F, 0.56F, var24) * 0.9F;
               GEOMETRY.bead(XS[var26], YS[var26], ZS[var26], 0.085F * devBeadScale, var24, var23, DS[var26], var12);
            }
         }

         if (var0.ring) {
            int var25 = var13 - 1;
            float var27 = var7 * (1.0F - var11);
            float var29 = var0.halfWidth + 0.12F;
            GEOMETRY.ring(XS[var25], var15 + var0.y[var25] + 0.02F, ZS[var25], var29, 0.018F, var27, var8, var9, 0.55F, var12);
         }
      }
   }

   private static void drawLaunch(v var0, j.c var1, d.j var2) {
      float var3 = var1.age;
      boolean var4 = var1.landedAt >= 0.0F;
      float var5 = var4 ? var3 - var1.landedAt : 0.0F;
      boolean var6 = var0.trace.enabled();
      float var7 = var6 ? 1.0F - smooth(0.0F, 0.35F, var3) : (var4 ? 1.0F - smooth(0.0F, 0.4F, var5) : 1.0F);
      float var8 = var4 ? smooth(0.2F, 0.9F, var5) : 0.0F;
      float var9 = var4 ? Math.min(1.0F, var5 / 0.6F) : 0.0F;
      if (!var0.path.is("Off")) {
         j.e var10 = var1.shown;
         if (var7 > 0.004F) {
            boolean var11 = var10.ring;
            var10.ring = false;
            shape(var10, var1.sx, var1.sy, var1.sz, var7, var1.danger, 0.0F, true, 0.0F, var2);
            var10.ring = var11;
         }

         if (var10.ring && var8 < 0.999F) {
            int var17 = var10.count - 1;
            float var12 = var10.halfWidth + 0.12F;
            GEOMETRY.ring(
               (float)(var1.sx - camX + var10.x[var17]),
               (float)(var1.sy - camY + var10.y[var17]) + 0.02F,
               (float)(var1.sz - camZ + var10.z[var17]),
               var12,
               0.018F,
               1.0F - var8,
               var1.danger,
               var9,
               0.55F,
               var2
            );
         }
      }

      if (var6 && var1.points >= 2) {
         float var16 = var4 ? 1.0F - smooth(0.3F, 1.2F, var5) : 1.0F;
         int var18 = Math.min(var1.points, XS.length);
         float var19 = (float)(var1.sx - camX);
         float var13 = (float)(var1.sy - camY);
         float var14 = (float)(var1.sz - camZ);

         for (int var15 = 0; var15 < var18; var15++) {
            XS[var15] = var19 + var1.px[var15];
            YS[var15] = var13 + var1.py[var15] + 0.06F;
            ZS[var15] = var14 + var1.pz[var15];
            AS[var15] = var16;
            DS[var15] = var1.danger * smooth(0.1F, 0.6F, (float)var15 / Math.max(1, var18 - 1));
         }

         GEOMETRY.line(XS, YS, ZS, AS, DS, var18, 0.028F, 0.22F, 0.24000001F, 1.0F, var2);
      }
   }

   private static void labels(class_310 var0, v var1, float var2, float var3) {
      if (var1.label.enabled() && !var0.field_1690.field_1842 && B0.m60()) {
         boolean var4 = labelPresence.value() > 0.004F && previewTarget != null && presence.value() > 0.004F;

         for (j.c var6 : launches) {
            var4 |= var6.shown.danger != p.f.NONE;
         }

         if (var4) {
            w var10 = dev.uwuclient.er.t.get().worldCanvas();
            dev.uwuclient.er.t var11 = dev.uwuclient.er.t.get();
            var11.beginWorld();
            if (labelPresence.value() > 0.004F && previewTarget != null) {
               class_243 var7 = previewTarget.method_30950(var2);
               label(
                  var10,
                  previewLabel,
                  var7.field_1352 + preview.anchorX,
                  var7.field_1351 + preview.anchorY,
                  var7.field_1350 + preview.anchorZ,
                  labelPresence.value() * presence.value() * (0.55F + 0.45F * readiness.value())
               );
            }

            for (j.c var8 : launches) {
               if (var8.shown.danger != p.f.NONE) {
                  float var9 = var8.landedAt >= 0.0F ? 1.0F - smooth(0.25F, 0.8F, var8.age - var8.landedAt) : 1.0F;
                  label(var10, var8.label, var8.sx + var8.shown.anchorX, var8.sy + var8.shown.anchorY, var8.sz + var8.shown.anchorZ, var9);
               }
            }

            var11.flushWorld();
         }
      }
   }

   private static void label(w var0, x var1, double var2, double var4, double var6, float var8) {
      if (!(var8 <= 0.004F) && B0.m62(var2, var4, var6, var0.width(), var0.height(), SCREEN)) {
         float var9 = B0.m69() / 1.428148F * 4.5F / Math.max(0.5F, B0.m70(var2, var4, var6));
         float var10 = 1.25F * class_3532.method_15363((float)Math.sqrt(var9), 0.88F, 1.05F);
         float var11 = var1.width() * var10;
         float var12 = class_3532.method_15363(SCREEN[0], var11 / 2.0F + 8.0F, var0.width() - var11 / 2.0F - 8.0F);
         float var13 = class_3532.method_15363(SCREEN[1] - 8.0F, 18.0F * var10 + 8.0F, var0.height() - 8.0F);
         var0.push();
         var0.translate(var12, var13 + (1.0F - var8) * 4.0F);
         var0.scale(var10 * (0.95F + 0.05F * var8));
         var0.pushAlpha(var8);
         var1.draw(var0);
         var0.popAlpha();
         var0.pop();
      }
   }

   private static float smooth(float var0, float var1, float var2) {
      float var3 = class_3532.method_15363((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static void freeze(boolean var0) {
      frozen = var0;
   }

   static String devCounts() {
      return "quads "
         + (batch == null ? 0 : batch.quads())
         + ", preview "
         + preview.count
         + " points (presence "
         + String.format(Locale.ROOT, "%.2f", presence.value())
         + "), launches "
         + launches.size()
         + ", beads "
         + devBeads;
   }

private static final class c {
      final j.e shown = new j.e();
      final x label = new x();
      class_1309 target;
      double sx;
      double sy;
      double sz;
      float age;
      float landedAt = -1.0F;
      boolean airborne;
      final float[] px = new float[192];
      final float[] py = new float[192];
      final float[] pz = new float[192];
      int points;
      float danger;

}

   static final class e {
      final float[] x = new float[73];
      final float[] y = new float[73];
      final float[] z = new float[73];
      final float[] tx = new float[73];
      final float[] ty = new float[73];
      final float[] tz = new float[73];
      int count;
      boolean fallsAway;
      boolean ring;
      p.f danger = p.f.NONE;
      boolean lethal;
      boolean totem;
      float fallHearts;
      float anchorX;
      float anchorY;
      float anchorZ;
      float halfWidth = 0.3F;

      void take(p var1, boolean var2, float var3, boolean var4) {
         int var5 = Math.max(0, var1.end());
         double var6 = var1.xs[0];
         double var8 = var1.ys[0];
         double var10 = var1.zs[0];
         int var12 = var5;
         this.fallsAway = false;

         for (int var13 = 1; var13 <= var5; var13++) {
            if (var1.ys[var13] < var8 - 6.0) {
               var12 = var13;
               this.fallsAway = true;
               break;
            }
         }

         int var17 = var12 + 1;
         boolean var14 = var4 || var17 != this.count;
         this.count = var17;

         for (int var15 = 0; var15 < var17; var15++) {
            this.tx[var15] = (float)(var1.xs[var15] - var6);
            this.ty[var15] = (float)(var1.ys[var15] - var8);
            this.tz[var15] = (float)(var1.zs[var15] - var10);
            if (var14) {
               this.x[var15] = this.tx[var15];
               this.y[var15] = this.ty[var15];
               this.z[var15] = this.tz[var15];
            }
         }

         if (!Double.isNaN(var1.surface) && var17 > 1) {
            this.ty[var17 - 1] = (float)(var1.surface - var8);
            if (var14) {
               this.y[var17 - 1] = this.ty[var17 - 1];
            }
         }

         this.danger = var1.danger;
         this.lethal = var1.lethal;
         this.totem = var2;
         this.fallHearts = var1.fallDamage / 2.0F;
         this.halfWidth = var3;
         this.ring = !this.fallsAway && var17 > 1;
         int var18 = var17 - 1;
         if (this.fallsAway) {
            for (int var16 = 1; var16 < var17; var16++) {
               if (var1.ys[var16] < var8 - 1.0) {
                  var18 = var16;
                  break;
               }
            }
         }

         this.anchorX = this.tx[var18];
         this.anchorY = this.ty[var18];
         this.anchorZ = this.tz[var18];
      }

      void glide(float var1) {
         for (int var2 = 0; var2 < this.count; var2++) {
            this.x[var2] = this.x[var2] + (this.tx[var2] - this.x[var2]) * var1;
            this.y[var2] = this.y[var2] + (this.ty[var2] - this.y[var2]) * var1;
            this.z[var2] = this.z[var2] + (this.tz[var2] - this.z[var2]) * var1;
         }
      }

}
}
