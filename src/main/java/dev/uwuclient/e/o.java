package dev.uwuclient.e;

import dev.uwuclient.qo;
import dev.uwuclient.e7.w;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1409;
import dev.uwuclient.o.p;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.class_12206;
import net.minecraft.class_1269;
import net.minecraft.class_1282;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_266;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4063;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;

public final class o {
   private static final float BEHIND = 0.45F;
   private static final float LOW_GROWTH = 0.9F;
   private static final float SKY_BEHIND = 0.25F;
   private static final float LIFT = 0.03F;
   private static final float EM_SCREEN = 0.078F;
   private static final float SKY_EM_SCREEN = 0.074F;
   private static final float STAND_INNER = 0.075F;
   private static final float WALK_LEAD = 0.75F;
   private static final float WALK_LEAD_MAX = 9.0F;
   private static final float STAND_NEAREST = 2.2F;
   private static final float STAND_FALLOFF = 0.3F;
   private static final float[] STAND_SHARES = new float[]{1.0F, 0.8F, 1.3F, 0.64F, 1.7F, 0.5F, 2.3F};
   private static final float STAND_FINE = 0.8F;
   private static final float STEP = 1.1F;
   private static final float HIGH = 1.2F;
   private static final float HIGHEST = 2.6F;
   private static final float LOWEST = 4.0F;
   private static final float LOWEST_SHARE = 0.6F;
   private static final float STAND_INSIDE = 0.9F;
   private static final float STAND_SEEN = 0.74F;
   private static final float AIRBORNE = 3.5F;
   private static final float TO_SKY = 0.3F;
   private static final float TO_GROUND = 0.45F;
   private static final float HIDDEN_EVERY = 0.12F;
   private static final float UNPLACED_EVERY = 0.2F;
   private static final float LINE_FOOT = 0.12F;
   private static final float TOO_NEAR = 0.6F;
   private static final float TOUCH = 1.6F;
   private static final float STAND_GONE = 28.0F;
   private static final float SKY_DISTANCE = 80.0F;
   private static final float SKY_NEAREST = 8.0F;
   private static final float[] SKY_X = new float[]{-0.55F, -0.3F, 0.0F, 0.3F, 0.55F};
   private static final float[] SKY_Y = new float[]{0.16F, 0.3F, 0.44F, 0.58F};
   private static final float OPEN_SKY_ABOVE = 3.0F;
   private static final float OPEN_SKY_REACH = 256.0F;
   private static final float OPEN_SKY_OVER_VIEW = 14.0F;
   private static final float OPEN_SKY_EVERY = 0.25F;
   private static final float LOST_FOR = 0.35F;
   private static final float FIGHT_HOLD = 6.0F;
   private static final float LOOK_DWELL = 0.35F;
   private static final double LOOK_RANGE = 6.0;
   private static final double CROWD_RANGE = 14.0;
   private static final Matrix4f projection = new Matrix4f();
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f model = new Matrix4f();
   private static final Matrix4f clipFromSheet = new Matrix4f();
   private static final Vector4f clip = new Vector4f();
   private static final Vector3f camForward = new Vector3f(0.0F, 0.0F, 1.0F);
   private static final Vector3f camUp = new Vector3f(0.0F, 1.0F, 0.0F);
   private static final Vector3f camRight = new Vector3f(-1.0F, 0.0F, 0.0F);
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float camYaw;
   private static float camPitch;
   private static boolean detached;
   private static boolean inFluid;
   private static boolean framed;
   private static float cloudY = Float.MAX_VALUE;
   private static boolean skyInView;
   private static float skyInViewAt = -100.0F;
   private static final t<o.v> lyrics = new t<>();
   private static final z spots = new z();
   private static final y.p look = new y.p();
   private static final o.u placer = new o.u();
   private static o.n optics;
   private static long lastNanos;
   private static class_638 lastLevel;
   private static int written;
   private static boolean lastSky;
   private static boolean skyNow;
   private static boolean standable;
   private static float switchFor;
   private static float unplacedAt;
   private static final d<o.v> trail = new d<>();
   private static final o.r wordPlacer = new o.r();
   private static boolean wordMode;
   private static int lineSide = 1;
   private static class_1309 lastHit;
   private static float lastHitAt = -100.0F;
   private static class_1309 lastHurtBy;
   private static float lastHurtAt = -100.0F;
   private static class_1297 looked;
   private static float lookedSince;
   private static class_1309 subject;
   private static float clock;
   private static final z.s box = new z.s();
   private static final float[] tag = new float[4];
   private static final float[] ndc = new float[2];
   private static final Vector3f axisF = new Vector3f();
   private static final Vector3f axisR = new Vector3f();
   private static final Vector3f axisN = new Vector3f();
   private static final Vector3f origin = new Vector3f();
   private static final Matrix4f skyWorld = new Matrix4f();
   private static float planeScale = 1.0F;
   private static double cpuMillis;
   private static double placeMillis;
   private static float lastScore;
   private static int lastCandidates;
   private static boolean frozen;
   private static boolean devSubject;
   private static boolean devMove;
   private static boolean devCandidates;
   private static boolean devTiming;

   private o() {
   }

   private static a module() {
      return dev.uwuclient.eb.y.SPOTIFY;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      framed = true;
      projection.set(var2);
      viewProj.set(var2).mul(var1);
      class_243 var3 = var0.method_71156();
      camX = var3.field_1352;
      camY = var3.field_1351;
      camZ = var3.field_1350;
      camYaw = var0.method_19330();
      camPitch = var0.method_19329();
      Vector3fc var4 = var0.method_19335();
      Vector3fc var5 = var0.method_19336();
      Vector3fc var6 = var0.method_35689();
      camForward.set(var4);
      camUp.set(var5);
      camRight.set(var6).negate();
      detached = var0.method_19333();
      class_5636 var7 = var0.method_19334();
      inFluid = var7 == class_5636.field_27886 || var7 == class_5636.field_27885;
      cloudY = Float.MAX_VALUE;
      class_310 var8 = class_310.method_1551();
      if (var8.field_1690.method_1632() != class_4063.field_18162) {
         try {
            cloudY = (Float)var0.method_75756().method_75689(class_12206.field_63748, partialTick()) - 0.5F;
         } catch (RuntimeException var10) {
            cloudY = 191.5F;
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      long var1 = System.nanoTime();
      float var3 = lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastNanos) / 1.0E9F);
      lastNanos = var1;
      clock += var3;

      try {
         frame(var0, var3);
         cpuMillis = cpuMillis + ((System.nanoTime() - var1) / 1000000.0 - cpuMillis) * 0.05;
      } catch (RuntimeException var5) {
         qo.LOGGER.error("Spotify Player: the lyrics in the world failed", var5);
         lyrics.clear();
      }
   }

   private static void frame(boolean var0, float var1) {
      class_310 var2 = class_310.method_1551();
      a var3 = module();
      class_638 var4 = var2.field_1687;
      class_746 var5 = var2.field_1724;
      if (var4 != lastLevel) {
         lastLevel = var4;
         forget();
      }

      boolean var6 = var3.enabled() && var3.inWorld() && var4 != null && var5 != null;
      if (var6 || !lyrics.shown.isEmpty() || !trail.words.isEmpty()) {
         if (var4 != null && var5 != null && var0) {
            if (var6) {
               var3.frame(var1);
            }

            s var7 = q.get().pick(false);
            boolean var8 = var6 && var3.visible(var7) && !var2.field_1690.field_1842 && !B0.m43();
            o.n var9 = o.n.of(var2);
            optics = var9;
            boolean var10 = airborne(var5);
            boolean var11 = var3.inSky() || var3.groundAndSky() && (var10 || !groundInView(var5, var9));
            switchFor = var3.groundAndSky() && var11 != skyNow ? switchFor + var1 : 0.0F;
            if (!var3.groundAndSky() || switchFor >= (var11 ? 0.3F : 0.45F)) {
               skyNow = var11;
               switchFor = 0.0F;
            }

            standable = !skyNow && !var10;
            boolean var12 = skyNow;
            if (var12 != lastSky) {
               lastSky = var12;
               var8 = false;
            }

            boolean var13 = var3.worldWords.is("Whole line");
            wordMode = !var12 && !var13;
            lyrics.update(var7, var8, frozen ? 0.0F : dev.uwuclient.ex.t.MENU.dt(var1), var3.lines.intValue(), var13, widthEm(var3), placer);
            double var14 = var7.lyricsTime();
            if (!frozen) {
               trail.update(lyrics, var14, var8 && wordMode && standable, wordPlacer);
            }

            look.wholeLine = var3.worldWords.is("Whole line");
            look.glow = var3.glow.enabled();
            look.accent = var3.colors.is("Album") ? var7.accent() : w.PURPLE;
            look.alpha = var3.pausedAlpha(var7);
            look.level = var7.level();
            look.time = dev.uwuclient.er.t.get().time();
            float var16 = lyrics.clock();

            for (t.s var18 : lyrics.shown) {
               if (var18.spot != null && !((o.v)var18.spot).words && ((o.v)var18.spot).kind == o.b.STAND) {
                  drawShadow((o.v)var18.spot, var18.item.width * 64.0F, look.alpha * y.presence(var18, var14, var16, look));
               }
            }

            for (d.q var22 : trail.words) {
               if (var22.spot != null) {
                  drawShadow((o.v)var22.spot, var22.width(), look.alpha * y.presence(var22, var16));
               }
            }

            for (t.s var23 : lyrics.shown) {
               if (var23.spot != null && !((o.v)var23.spot).words) {
                  draw(var23, var14, var9, var1);
               }
            }

            for (d.q var24 : trail.words) {
               if (var24.spot != null) {
                  drawWord(var24, var9, var1);
               }
            }
         }
      }
   }

   private static float widthEm(a var0) {
      String var1 = var0.width.get();

      return switch (var1) {
         case "Narrow" -> 9.5F;
         case "Wide" -> 16.0F;
         default -> 12.5F;
      };
   }

   private static float distance() {
      return module().worldDistance.floatValue();
   }

   private static void forget() {
      lyrics.clear();
      trail.clear();
      spots.forgetLast();
      lineSide = 1;
      lastHit = null;
      lastHurtBy = null;
      looked = null;
      subject = null;
   }

   private static void plane(o.v var0, t.y var1, o.n var2) {
      plane(var0, var1.height, var2);
   }

   private static void plane(o.v var0, float var1, o.n var2) {
      switch (var0.kind) {
         case STAND:
            facing();
            float var10 = var1 > 0.0F ? (0.12F + var1 / 2.0F) * var0.emAlong : 0.0F;
            origin.set((float)(var0.x - camX) + axisF.x * var10, (float)(var0.y - camY) + axisF.y * var10, (float)(var0.z - camZ) + axisF.z * var10);
            planeScale = 1.0F;
            break;
         case SKY:
            float var3 = (float)Math.toRadians(var0.yaw);
            float var4 = (float)Math.toRadians(var0.elevation);
            Vector3f var5 = new Vector3f((float)(-Math.sin(var3) * Math.cos(var4)), (float)Math.sin(var4), (float)(Math.cos(var3) * Math.cos(var4)));
            Vector3f var6 = new Vector3f(-var5.z, 0.0F, var5.x).normalize();
            Vector3f var7 = var6.cross(var5, new Vector3f()).normalize();
            float var8 = (float)Math.cos(var0.turn);
            float var9 = (float)Math.sin(var0.turn);
            axisR.set(var6).mul(var8).add(var7.x * var9, var7.y * var9, var7.z * var9);
            axisF.set(var7).mul(var8).sub(var6.x * var9, var6.y * var9, var6.z * var9);
            axisN.set(var5).negate();
            origin.set(var5).mul(var0.reach);
            planeScale = var0.reach / 80.0F;
      }
   }

   private static void facing() {
      axisR.set(camRight);
      axisF.set(camUp);
      axisN.set(camForward).negate();
   }

   private static void lying(o.v var0) {
      double var1 = Math.toRadians(camYaw);
      float var3 = (float)(-Math.sin(var1));
      float var4 = (float)Math.cos(var1);
      axisR.set(-var4, 0.0F, var3);
      axisF.set(var3, 0.0F, var4);
      axisN.set(0.0F, 1.0F, 0.0F);
      origin.set((float)(var0.x - camX), (float)(var0.y + 0.03F - camY), (float)(var0.z - camZ));
   }

   private static void draw(t.s<o.v> var0, double var1, o.n var3, float var4) {
      o.v var5 = (o.v)var0.spot;
      t.y var6 = var0.item;
      look.dark = var5.dark;
      look.sky = var5.kind == o.b.SKY;
      boolean var7 = var5.kind == o.b.SKY && module().onlyOpenSky();
      if (var5.kind != o.b.STAND && !var7) {
         reach(var5, var6, var3, var4);
      }

      plane(var5, var6, var3);
      var5.boxed = footprint(var6, var5, 0.0F, box);
      if (var5.boxed) {
         var5.box.set(box);
      }

      float var8 = var5.emAcross * planeScale / 64.0F;
      float var9 = var5.emAlong * planeScale / 64.0F;
      model.set(
         axisR.x * var8,
         axisR.y * var8,
         axisR.z * var8,
         0.0F,
         -axisF.x * var9,
         -axisF.y * var9,
         -axisF.z * var9,
         0.0F,
         axisN.x,
         axisN.y,
         axisN.z,
         0.0F,
         origin.x,
         origin.y,
         origin.z,
         1.0F
      );
      clipFromSheet.set(viewProj).mul(model);
      float var10 = var5.kind == o.b.STAND ? 0.45F : 0.25F;
      dev.uwuclient.er.t var11 = dev.uwuclient.er.t.get();
      dev.uwuclient.er.t.x var12 = null;
      if (var7) {
         float var13 = renderDistance();
         var12 = new dev.uwuclient.er.t.x(skyWorld.set(model), (float)camY, cloudY, var13 - class_3532.method_15363(var13 / 10.0F, 4.0F, 64.0F), var13);
      }

      dev.uwuclient.er.w var14 = var11.beginSheet(
         clipFromSheet,
         var6.width * 64.0F,
         var6.height * 64.0F,
         var5.emPixels / 64.0F,
         projection,
         var10,
         var12,
         var5.kind == o.b.STAND ? occlusion(var5) : null
      );
      y.draw(var14, var0, var1, lyrics.clock(), look);
      var11.flushSheet();
   }

   private static void drawWord(d.q<o.v> var0, o.n var1, float var2) {
      o.v var3 = (o.v)var0.spot;
      look.dark = var3.dark;
      look.sky = false;
      float var4 = var0.width() / 64.0F;
      float var5 = y.standHeight(var0);
      var3.boxed = standBox(var3, var4, var5, var3.box);
      boolean var6 = var3.boxed && z.shown(var3.box) >= 0.45F && !hidden(var3, var4, var5, var2);
      var3.lost = var6 ? Math.max(0.0F, var3.lost - var2) : var3.lost + var2;
      plane(var3, 0.0F, var1);
      float var7 = var3.emAcross / 64.0F;
      model.set(
         axisR.x * var7,
         axisR.y * var7,
         axisR.z * var7,
         0.0F,
         -axisF.x * var7,
         -axisF.y * var7,
         -axisF.z * var7,
         0.0F,
         axisN.x,
         axisN.y,
         axisN.z,
         0.0F,
         origin.x,
         origin.y,
         origin.z,
         1.0F
      );
      clipFromSheet.set(viewProj).mul(model);
      dev.uwuclient.er.t var8 = dev.uwuclient.er.t.get();
      dev.uwuclient.er.w var9 = var8.beginSheet(clipFromSheet, var0.width(), var5 * 64.0F, var3.emPixels / 64.0F, projection, 0.45F, null, occlusion(var3));
      y.stand(var9, var0, lyrics.clock(), look);
      var8.flushSheet();
   }

   private static dev.uwuclient.er.t.m occlusion(o.v var0) {
      return new dev.uwuclient.er.t.m(new Matrix4f(model), (float)(var0.y + 0.9F - camY));
   }

   private static boolean hidden(o.v var0, float var1, float var2, float var3) {
      var0.hiddenAt -= var3;
      class_638 var4 = class_310.method_1551().field_1687;
      if (!(var0.hiddenAt > 0.0F) && var4 != null) {
         var0.hiddenAt = 0.12F;
         facing();
         float var5 = var1 * var0.emAcross / 2.0F * 0.7F;
         float var6 = var2 * var0.emAlong;
         class_243 var7 = new class_243(camX, camY, camZ);
         float[][] var8 = new float[][]{{0.0F, 0.55F}, {-var5, 0.45F}, {var5, 0.45F}};
         int var9 = 0;

         for (float[] var13 : var8) {
            float var14 = var6 * var13[1];
            class_243 var15 = new class_243(
               var0.x + axisR.x * var13[0] + axisF.x * var14, var0.y + axisR.y * var13[0] + axisF.y * var14, var0.z + axisR.z * var13[0] + axisF.z * var14
            );
            if (!visible(var4, var7, var15, class_3960.field_23142)) {
               var9++;
            }
         }

         var0.hidden = var9 >= 2;
         return var0.hidden;
      } else {
         return var0.hidden;
      }
   }

   private static void drawShadow(o.v var0, float var1, float var2) {
      if (var0.grounded && !(var2 <= 0.002F)) {
         look.dark = var0.dark;
         lying(var0);
         float var3 = var0.emAcross / 64.0F;
         model.set(
            axisR.x * var3,
            axisR.y * var3,
            axisR.z * var3,
            0.0F,
            -axisF.x * var3,
            -axisF.y * var3,
            -axisF.z * var3,
            0.0F,
            axisN.x,
            axisN.y,
            axisN.z,
            0.0F,
            origin.x,
            origin.y,
            origin.z,
            1.0F
         );
         clipFromSheet.set(viewProj).mul(model);
         dev.uwuclient.er.t var4 = dev.uwuclient.er.t.get();
         dev.uwuclient.er.w var5 = var4.beginSheet(clipFromSheet, var1, 64.0F, var0.emPixels / 64.0F, projection, 0.0F);
         y.shadow(var5, var1, var2, look);
         var4.flushSheet();
      }
   }

   private static boolean standBox(o.v var0, float var1, float var2, z.s var3) {
      facing();
      float var4 = var1 * var0.emAcross / 2.0F;
      float var5 = var2 * var0.emAlong;
      float var6 = (float)(var0.x - camX);
      float var7 = (float)(var0.y - camY);
      float var8 = (float)(var0.z - camZ);
      var3.empty();

      for (int var9 = 0; var9 < 4; var9++) {
         float var10 = (var9 & 1) == 0 ? -var4 : var4;
         float var11 = (var9 & 2) == 0 ? 0.0F : var5;
         if (!toNdcRelative(var6 + axisR.x * var10 + axisF.x * var11, var7 + axisR.y * var10 + axisF.y * var11, var8 + axisR.z * var10 + axisF.z * var11)) {
            return false;
         }

         var3.add(ndc[0], ndc[1]);
      }

      return var3.valid();
   }

   private static void reach(o.v var0, t.y var1, o.n var2, float var3) {
      class_638 var4 = class_310.method_1551().field_1687;
      float var5 = 80.0F;
      float var6 = 1.0F;
      if (var4 != null && !spectating()) {
         var0.reach = var5;
         plane(var0, var1, var2);
         class_243 var7 = new class_243(camX, camY, camZ);
         class_242 var8 = inFluid ? class_242.field_1348 : class_242.field_1347;
         class_243 var9 = var7.method_1031(origin.x, origin.y, origin.z);
         class_3965 var10 = var4.method_17742(new class_3959(var7, var9, class_3960.field_23142, var8, class_3726.method_16194()));
         if (var10.method_17783() != class_240.field_1333) {
            var6 = Math.min(var6, (float)(var10.method_17784().method_1022(var7) / Math.max(0.001, var9.method_1022(var7))));
         }
      }

      float var11 = class_3532.method_15363(var5 * var6 - 2.0F, 8.0F, var5);
      float var12 = var0.reached ? var0.reachNow : var11;
      float var13 = var11 < var12 ? 30.0F : 3.0F;
      var0.reachNow = var12 + (var11 - var12) * (1.0F - (float)Math.exp(-var13 * var3));
      var0.reached = true;
      var0.reach = var0.reachNow;
   }

   private static boolean footprint(t.y var0, o.v var1, float var2, z.s var3) {
      float var4 = var0.width * var1.emAcross * planeScale / 2.0F + var2;
      float var5 = var0.height * var1.emAlong * planeScale / 2.0F + var2;
      var3.empty();

      for (int var6 = 0; var6 < 4; var6++) {
         float var7 = (var6 & 1) == 0 ? -var4 : var4;
         float var8 = (var6 & 2) == 0 ? -var5 : var5;
         float var9 = origin.x + axisR.x * var7 + axisF.x * var8;
         float var10 = origin.y + axisR.y * var7 + axisF.y * var8;
         float var11 = origin.z + axisR.z * var7 + axisF.z * var8;
         if (!toNdcRelative(var9, var10, var11)) {
            return false;
         }

         var3.add(ndc[0], ndc[1]);
      }

      return var3.valid();
   }

   private static boolean standing(o.v var0) {
      double var1 = var0.x - camX;
      double var3 = var0.z - camZ;
      double var5 = Math.sqrt(var1 * var1 + var3 * var3);
      return var5 < 28.0 && var5 > Math.max(1.6F, var0.away * 0.6F);
   }

   private static o.v standLine(class_638 var0, class_746 var1, o.n var2, t.s<o.v> var3) {
      t.y var4 = var3.item;
      int var5 = 0;
      if (var4.kind == t.q.LINE) {
         o.v var6 = (o.v)var3.spot;
         if (var6 != null && var6.kind == o.b.STAND && var6.side != 0) {
            var5 = var6.side;
         } else {
            lineSide = -lineSide;
            var5 = lineSide;
         }
      }

      return stand(var0, var1, var2, var4.width, 0.12F + var4.height, var5);
   }

   private static o.v stand(class_638 var0, class_746 var1, o.n var2, float var3, float var4, int var5) {
      double var6 = Math.toRadians(camYaw);
      float var8 = (float)(-Math.sin(var6));
      float var9 = (float)Math.cos(var6);
      float var10 = distance();
      float var11 = Math.max(2.2F, var10 + Math.min(9.0F, walking(var1, var8, var9) * 0.75F));
      o.v var12 = null;
      float var13 = Float.NEGATIVE_INFINITY;
      int var14 = 0;

      for (int var15 = 0; var15 < STAND_SHARES.length; var15++) {
         float var16 = var11 * STAND_SHARES[var15];
         if (!(var16 < 2.2F)) {
            o.v var17 = standAt(var0, var1, var2, var8, var9, var16, var10, var3, var4, var5);
            var14++;
            float var18 = var17.boxed ? z.inside(var17.box) : 0.0F;
            float var19 = var17.boxed ? spots.covered(var17.box) : 0.0F;
            float var20 = (float)(var17.y - var1.method_23318());
            if (var17.grounded && !(var18 < 0.9F) && !(var17.seen < 0.74F) && !(var20 > 2.6F) && !(-var20 > Math.max(4.0F, var16 * 0.6F))) {
               float var21 = Math.max(0.0F, var20 - 1.2F);
               float var22 = 1.0F
                  - 3.0F * (1.0F - var18)
                  - var19
                  - 1.5F * (1.0F - var17.seen)
                  - (var16 < var11 ? 0.2F : 0.1F) * Math.abs(var16 - var11)
                  - (var17.grounded ? 0.0F : 1.0F)
                  - 0.3F * var21;
               if (devCandidates) {
                  qo.LOGGER
                     .info(
                        String.format(
                           Locale.ROOT,
                           "Spotify dev: standing %.1f blocks (side %d): inside %.2f, covered %.2f, seen %.2f, ground %s, score %.2f, box %.2f,%.2f..%.2f,%.2f",
                           var16,
                           var5,
                           var18,
                           var19,
                           var17.seen,
                           var17.grounded,
                           var22,
                           var17.box.x0,
                           var17.box.y0,
                           var17.box.x1,
                           var17.box.y1
                        )
                     );
               }

               if (var22 > var13) {
                  var13 = var22;
                  var12 = var17;
               }

               if (var15 == 0 && var22 >= 0.8F) {
                  break;
               }
            } else if (devCandidates) {
               qo.LOGGER
                  .info(
                     String.format(
                        Locale.ROOT,
                        "Spotify dev: standing %.1f blocks (side %d): not taken (ground %s, inside %.2f, seen %.2f, %+.1f blocks from your feet)",
                        var16,
                        var5,
                        var17.grounded,
                        var18,
                        var17.seen,
                        var20
                     )
                  );
            }
         }
      }

      lastCandidates = var14;
      lastScore = var13;
      devCandidates = false;
      if (var12 != null) {
         var12.dark = darkness(var0, var12.x, var12.y, var12.z);
      }

      return var12;
   }

   private static o.v standAt(class_638 var0, class_746 var1, o.n var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = -var4;
      float var11 = var3;
      class_242 var12 = inFluid ? class_242.field_1348 : class_242.field_1347;
      float var13 = emPixels(var2, false) * (float)Math.pow(var6 / var5, 0.3F);
      double var14 = var1.method_23318();
      float var16 = var2.em(var13, depthAhead(var5, (float)(var14 - camY)));
      float var17 = var9 * (0.075F * var5 * var2.across() + var7 * var16 / 2.0F);
      double var18 = camX + var3 * var5 + var10 * var17;
      double var20 = camZ + var4 * var5 + var3 * var17;
      class_243 var22 = groundAt(var0, var18, var20, var5, var12);
      o.v var23 = new o.v();
      var23.kind = o.b.STAND;
      var23.side = var9;
      var23.grounded = var22 != null;
      double var24 = var22 != null ? var22.field_1351 : var14;
      boolean var26 = false;
      if (var22 != null) {
         var16 = var2.em(var13, depthAhead(var5, (float)(var24 - camY) + var8 * var16 / 2.0F));
         var17 = var9 * (0.075F * var5 * var2.across() + var7 * var16 / 2.0F);
         var18 = camX + var3 * var5 + var10 * var17;
         var20 = camZ + var4 * var5 + var3 * var17;
         float var27 = var7 * var16 / 2.0F * 0.85F;

         for (byte var28 = -1; var28 <= 1; var28 += 2) {
            class_243 var29 = groundAt(var0, var18 + var10 * var27 * var28, var20 + var11 * var27 * var28, var5, var12);
            if (var29 == null || var24 - var29.field_1351 > 1.1F) {
               var26 = true;
            } else if (var29.field_1351 > var24 && var29.field_1351 - var24 <= 1.1F) {
               var24 = var29.field_1351;
            }
         }
      }

      var23.x = var18;
      var23.y = var24;
      var23.z = var20;
      var23.emAcross = var16;
      var23.emAlong = var16;
      var23.emPixels = emPixels(var2, false);
      var23.away = (float)Math.sqrt((var18 - camX) * (var18 - camX) + (var20 - camZ) * (var20 - camZ));
      var23.boxed = standBox(var23, var7, var8, var23.box);
      var23.seen = seen(var0, var23, var7, var8) * (var26 ? 0.6F : 1.0F);
      return var23;
   }

   private static float depthAhead(float var0, float var1) {
      float var2 = (float)Math.sqrt(camForward.x() * camForward.x() + camForward.z() * camForward.z());
      return Math.max(0.5F, var0 * var2 + var1 * camForward.y());
   }

   private static float seen(class_638 var0, o.v var1, float var2, float var3) {
      facing();
      float var4 = var2 * var1.emAcross / 2.0F * 0.8F;
      float var5 = var3 * var1.emAlong;
      class_243 var6 = new class_243(camX, camY, camZ);
      float[][] var7 = new float[][]{{0.0F, 0.5F}, {-var4, 0.3F}, {var4, 0.3F}, {0.0F, 0.9F}};
      float var8 = 0.0F;

      for (float[] var12 : var7) {
         float var13 = var5 * var12[1];
         class_243 var14 = new class_243(
            var1.x + axisR.x * var12[0] + axisF.x * var13, var1.y + axisR.y * var12[0] + axisF.y * var13, var1.z + axisR.z * var12[0] + axisF.z * var13
         );
         if (visible(var0, var6, var14, class_3960.field_23142)) {
            var8++;
         }
      }

      return var8 / var7.length;
   }

   private static class_243 groundAt(class_638 var0, double var1, double var3, float var5, class_242 var6) {
      for (double var10 : new double[]{camY - 0.2, camY + 2.5}) {
         class_243 var12 = new class_243(var1, var10, var3);
         class_243 var13 = new class_243(var1, var10 - Math.max(12.0F, var5) - 2.7, var3);
         class_3965 var14 = var0.method_17742(new class_3959(var12, var13, class_3960.field_23142, var6, class_3726.method_16194()));
         if (var14.method_17783() != class_240.field_1333 && !var14.method_17781() && var14.method_17780() == class_2350.field_11036) {
            return var14.method_17784();
         }
      }

      return null;
   }

   private static boolean visible(class_638 var0, class_243 var1, class_243 var2, class_3960 var3) {
      class_3965 var4 = var0.method_17742(new class_3959(var1, var2, var3, class_242.field_1348, class_3726.method_16194()));
      return var4.method_17783() == class_240.field_1333 || var4.method_17784().method_1025(var2) < 0.0025000000000000005;
   }

   private static float walking(class_746 var0, float var1, float var2) {
      class_1297 var3 = var0.method_5854() != null ? var0.method_5668() : var0;
      return (float)Math.max(
         0.0, ((var3.method_23317() - ((class_1297)var3).field_6014) * var1 + (var3.method_23321() - ((class_1297)var3).field_5969) * var2) * 20.0
      );
   }

   private static boolean airborne(class_746 var0) {
      if (!var0.method_31549().field_7479 && !var0.method_7325() && !var0.method_6128() && !var0.method_6123()) {
         class_1297 var1 = var0.method_5668();
         if (!var1.method_24828() && !var1.method_5799() && !var1.method_5771()) {
            class_638 var2 = class_310.method_1551().field_1687;
            if (var2 == null) {
               return false;
            } else {
               class_243 var3 = var1.method_73189();
               class_3965 var4 = var2.method_17742(
                  new class_3959(var3, var3.method_1031(0.0, -3.5, 0.0), class_3960.field_17558, class_242.field_1347, class_3726.method_16194())
               );
               return var4.method_17783() == class_240.field_1333;
            }
         } else {
            return false;
         }
      } else {
         return true;
      }
   }

   private static boolean groundInView(class_746 var0, o.n var1) {
      double var2 = Math.toRadians(camYaw);
      float var4 = Math.max(2.2F, distance());
      float var5 = (float)(-Math.sin(var2) * var4);
      float var6 = (float)(Math.cos(var2) * var4);
      float var7 = (float)(var0.method_23318() - camY);
      return toNdcRelative(var5, var7, var6) && ndc[1] > -0.92F && ndc[1] < 1.0F;
   }

   private static boolean spectating() {
      class_746 var0 = class_310.method_1551().field_1724;
      return var0 != null && var0.method_7325();
   }

   private static float emPixels(o.n var0, boolean var1) {
      return (var1 ? 0.074F : 0.078F) * var0.height() * module().worldSize.floatValue();
   }

   private static float turn(t.s<o.v> var0, float var1) {
      float var2 = (written & 1) == 0 ? 1.0F : -1.0F;
      return var2 * (float)Math.toRadians(var1 * (0.33 + 0.67 * z.hash(seed(var0) + 3L)));
   }

   private static long seed(t.s<o.v> var0) {
      return var0.item.index * 7919L + written * 31L;
   }

   private static o.v sky(class_638 var0, o.n var1, t.s<o.v> var2) {
      t.y var3 = var2.item;
      long var4 = seed(var2);
      boolean var6 = module().onlyOpenSky();
      float var7 = emPixels(var1, true);
      float var8 = var1.em(var7, 80.0F);
      class_243 var9 = new class_243(camX, camY, camZ);
      class_242 var10 = inFluid ? class_242.field_1348 : class_242.field_1347;
      o.v var11 = null;
      float var12 = Float.NEGATIVE_INFINITY;
      float var13 = 1.0F;
      int var14 = 0;

      for (int var15 = 0; var15 < SKY_Y.length; var15++) {
         for (int var16 = 0; var16 < SKY_X.length; var16++) {
            float var17 = SKY_X[var16] / var1.fx();
            float var18 = SKY_Y[var15] / var1.fy();
            Vector3f var19 = new Vector3f(camForward)
               .add(camRight.x * var17, camRight.y * var17, camRight.z * var17)
               .add(camUp.x * var18, camUp.y * var18, camUp.z * var18)
               .normalize();
            o.v var20 = new o.v();
            var20.kind = o.b.SKY;
            var20.elevation = (float)Math.toDegrees(Math.asin(class_3532.method_15363(var19.y, -1.0F, 1.0F)));
            var20.yaw = (float)Math.toDegrees(Math.atan2(-var19.x, var19.z));
            var20.turn = turn(var2, 2.5F);
            var20.reach = 80.0F;
            float var21 = Math.max(0.2F, var19.dot(camForward));
            var20.emAcross = var8 * (float)Math.pow(var21, 1.5);
            var20.emAlong = var20.emAcross;
            if (!var6 || !(var20.elevation < 5.0F) && openSky(var20.yaw, var20.elevation)) {
               plane(var20, var3, var1);
               if (footprint(var3, var20, 0.0F, box)) {
                  var14++;
                  z.s var22 = new z.s().set(box);
                  float var23 = 1.0F;
                  float var24 = var3.width * var20.emAcross / 2.0F * 0.8F;

                  for (int var25 = -1; var25 <= 1; var25++) {
                     class_243 var26 = var9.method_1031(
                        origin.x + axisR.x * var24 * var25, origin.y + axisR.y * var24 * var25, origin.z + axisR.z * var24 * var25
                     );
                     class_3965 var27 = var0.method_17742(new class_3959(var9, var26, class_3960.field_23142, var10, class_3726.method_16194()));
                     if (var27.method_17783() != class_240.field_1333) {
                        var23 = Math.min(var23, (float)(var27.method_17784().method_1022(var9) / var26.method_1022(var9)));
                     }
                  }

                  float var29 = (z.hash(var4 * 131L + var16 * 17L + var15) - 0.5F) * 0.2F;
                  var29 -= 0.25F * Math.max(0.0F, 8.0F - var20.elevation) + 0.03F * Math.max(0.0F, var20.elevation - 40.0F);
                  if (var22.y0 < 0.1F && var22.x0 < 0.08F && var22.x1 > -0.08F) {
                     var29--;
                  }

                  float var31 = spots.score(var22, 1.0F, 1.0F, 1.0F, 1.0F, var23, var29);
                  if (var31 > var12) {
                     var12 = var31;
                     var11 = var20;
                     var13 = var23;
                     spots.last(var22.centerX(), var22.centerY());
                  }
               }
            }
         }
      }

      lastCandidates = var14;
      lastScore = var12;
      if (var11 == null && var6) {
         float var28 = -camPitch + (float)Math.toDegrees(Math.atan(1.0F / var1.fy()));
         var11 = new o.v();
         var11.kind = o.b.SKY;
         var11.yaw = camYaw;
         var11.elevation = class_3532.method_15363(var28 + 14.0F, 24.0F, 70.0F);
         var11.turn = turn(var2, 2.5F);
         var11.reach = 80.0F;
         var11.emAcross = var8 * 0.85F;
         var11.emAlong = var11.emAcross;
         var11.open = openSky(var11.yaw, var11.elevation);
      } else if (var11 == null) {
         var11 = new o.v();
         var11.kind = o.b.SKY;
         var11.yaw = camYaw;
         var11.elevation = -camPitch + 10.0F;
         var11.reach = 80.0F;
         var11.emAcross = var8;
         var11.emAlong = var8;
      }

      var11.emPixels = var7;
      var11.reachNow = var6 ? 80.0F : class_3532.method_15363(80.0F * var13 - 2.0F, 8.0F, 80.0F);
      var11.reach = var11.reachNow;
      var11.reached = true;
      var11.openAt = 0.25F;
      var11.dark = darkness(var0, camX, camY + 2.0, camZ);
      return var11;
   }

   private static float renderDistance() {
      return class_310.method_1551().field_1690.method_38521() * 16.0F;
   }

   private static boolean openSky(float var0, float var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (var2 != null && !(var1 < 3.0F)) {
         double var3 = Math.toRadians(var0);
         double var5 = Math.toRadians(var1);
         double var7 = Math.min(256.0F, renderDistance());
         class_243 var9 = new class_243(camX, camY, camZ);
         class_243 var10 = var9.method_1031(-Math.sin(var3) * Math.cos(var5) * var7, Math.sin(var5) * var7, Math.cos(var3) * Math.cos(var5) * var7);
         class_242 var11 = inFluid ? class_242.field_1348 : class_242.field_1347;
         return var2.method_17742(new class_3959(var9, var10, class_3960.field_23142, var11, class_3726.method_16194())).method_17783() == class_240.field_1333;
      } else {
         return false;
      }
   }

   private static boolean skyInView(o.n var0) {
      if (clock - skyInViewAt < 0.25F) {
         return skyInView;
      } else {
         skyInViewAt = clock;
         skyInView = false;

         for (float var4 : new float[]{0.3F, 0.6F}) {
            for (float var8 : new float[]{-0.45F, 0.0F, 0.45F}) {
               float var9 = var8 / var0.fx();
               float var10 = var4 / var0.fy();
               Vector3f var11 = new Vector3f(camForward)
                  .add(camRight.x * var9, camRight.y * var9, camRight.z * var9)
                  .add(camUp.x * var10, camUp.y * var10, camUp.z * var10)
                  .normalize();
               float var12 = (float)Math.toDegrees(Math.asin(class_3532.method_15363(var11.y, -1.0F, 1.0F)));
               float var13 = (float)Math.toDegrees(Math.atan2(-var11.x, var11.z));
               if (var12 >= 5.0F && openSky(var13, var12)) {
                  skyInView = true;
                  return true;
               }
            }
         }

         return false;
      }
   }

   private static float darkness(class_638 var0, double var1, double var3, double var5) {
      int var7 = var0.method_22339(class_2338.method_49637(var1, var3 + 0.5, var5));
      return 1.0F - class_3532.method_15363(var7 / 15.0F, 0.0F, 1.0F);
   }

   private static void prepare(class_310 var0, class_638 var1, class_746 var2, o.n var3, t.s<o.v> var4, List<t.s<o.v>> var5) {
      around(var0, var1, var2, var3);

      for (t.s var7 : var5) {
         if (var7 != var4 && var7.spot != null && ((o.v)var7.spot).boxed) {
            spots.written(((o.v)var7.spot).box, var7.leaving() ? 0.3F : Math.max(0.3F, var7.role));
         }
      }
   }

   private static void around(class_310 var0, class_638 var1, class_746 var2, o.n var3) {
      spots.clear();
      subject = fight(var0, var1, var2);
      if (subject != null && project(subject, box) && box.onScreen()) {
         spots.obstacle(box.x0 - 0.03F, box.y0 - 0.03F, box.x1 + 0.03F, box.y1 + 0.03F, 3.0F);
      }

      obstacles(var0, var1, var2, var3);
   }

   private static void obstacles(class_310 var0, class_638 var1, class_746 var2, o.n var3) {
      z var4 = spots;
      float var5 = 14.0F * var3.guiX();
      float var6 = 14.0F * var3.guiY();
      var4.obstacle(-var5, -var6, var5, var6, 1.5F);
      float var7 = 91.0F * var3.guiX();
      var4.obstacle(-var7, -1.0F, var7, -1.0F + 56.0F * var3.guiY(), 1.4F);
      int var8 = ((M1409)var0.field_1705.method_1740()).uwuclient$events().size();
      if (var8 > 0) {
         var4.obstacle(-var7 - 10.0F * var3.guiX(), 1.0F - (12 + 19 * Math.min(var8, 4)) * var3.guiY(), var7 + 10.0F * var3.guiX(), 1.0F, 0.9F);
      }

      class_266 var9 = var1.method_8428().method_1189(class_8646.field_45157);
      if (var9 != null) {
         int var10 = Math.min(15, var1.method_8428().method_1184(var9).size()) + 1;
         float var11 = var10 * 9 * var3.guiY();
         var4.obstacle(1.0F - 130.0F * var3.guiX(), -var11 / 2.0F - 10.0F * var3.guiY(), 1.0F, var11 / 2.0F + 10.0F * var3.guiY(), 0.9F);
      }

      if (!detached) {
         boolean var21 = var2.method_6068() == class_1306.field_6183;
         float var23 = var21 ? 0.28F : -1.0F;
         float var12 = var21 ? 1.0F : -0.28F;
         var4.obstacle(var23, -1.0F, var12, -0.2F, 2.0F);
         if (!var2.method_6079().method_7960()) {
            var4.obstacle(-var12, -1.0F, -var23, -0.3F, 0.6F);
         }
      } else if (project(var2, box)) {
         var4.obstacle(box.x0, box.y0, box.x1, box.y1, 2.0F);
      }

      dev.uwuclient.er.t var22 = dev.uwuclient.er.t.get();
      dev.uwuclient.er.w var24 = var22.hudCanvas();
      float var25 = Math.max(1.0F, var24.width());
      float var13 = Math.max(1.0F, var24.height());

      for (p var16 : dev.uwuclient.o.q.elements()) {
         if (var16.onScreen() && !(var16.screenWidth() <= 0.0F)) {
            float var17 = var16.screenX() / var25 * 2.0F - 1.0F;
            float var18 = (var16.screenX() + var16.screenWidth()) / var25 * 2.0F - 1.0F;
            float var19 = 1.0F - var16.screenY() / var13 * 2.0F;
            float var20 = 1.0F - (var16.screenY() + var16.screenHeight()) / var13 * 2.0F;
            var4.obstacle(var17, var20, var18, var19, 1.2F);
         }
      }

      class_238 var26 = new class_238(camX - 14.0, camY - 14.0, camZ - 14.0, camX + 14.0, camY + 14.0, camZ + 14.0);
      int var27 = 0;

      for (class_1297 var29 : var1.method_8333((class_1297)null, var26, var0x -> var0x instanceof class_1657 || var0x instanceof class_1569)) {
         if (var29 != var2 && var29 != subject && var29 instanceof class_1309 var30 && fair(var30, var2, var1) && project(var29, box) && box.onScreen()) {
            var4.obstacle(box.x0, box.y0, box.x1, box.y1, 0.8F);
            if (B0.m206(var29, tag)) {
               var4.obstacle(tag[0] * 2.0F - 1.0F, 1.0F - tag[3] * 2.0F, tag[2] * 2.0F - 1.0F, 1.0F - tag[1] * 2.0F, 0.4F);
            }

            if (++var27 >= 12) {
               break;
            }
         }
      }
   }

   private static class_1309 fight(class_310 var0, class_638 var1, class_746 var2) {
      if (devSubject) {
         return nearest(var1, var2);
      } else {
         class_1309 var3 = B0.m68();
         if (fair(var3, var2, var1)) {
            return var3;
         } else {
            class_1309 var4 = dev.uwuclient.h.t.target();
            if (fair(var4, var2, var1)) {
               return var4;
            } else {
               class_1309 var5 = dev.uwuclient.o5.z.target();
               if (fair(var5, var2, var1)) {
                  return var5;
               } else {
                  class_1309 var6 = B0.m203();
                  if (fair(var6, var2, var1) && dev.uwuclient.er.t.get().time() - B0.m436() < 6.0F) {
                     return var6;
                  } else {
                     class_1282 var7 = var2.method_6081();
                     if (var7 != null && var7.method_5529() instanceof class_1309 var8 && var8 != var2 && (var8 != lastHurtBy || clock - lastHurtAt > 0.5F)) {
                        lastHurtBy = var8;
                        lastHurtAt = clock;
                     }

                     boolean var12 = clock - lastHitAt < 6.0F && fair(lastHit, var2, var1);
                     boolean var13 = clock - lastHurtAt < 6.0F && fair(lastHurtBy, var2, var1);
                     if (!var12 || var13 && !(lastHitAt >= lastHurtAt)) {
                        if (var13) {
                           return lastHurtBy;
                        } else {
                           class_1297 var10 = var0.field_1692;
                           if (var10 instanceof class_1309 var11
                              && (var11 instanceof class_1657 || var11 instanceof class_1569)
                              && fair(var11, var2, var1)
                              && var11.method_5739(var2) <= 6.0) {
                              if (var10 != looked) {
                                 looked = var10;
                                 lookedSince = clock;
                              }

                              return clock - lookedSince >= 0.35F ? var11 : null;
                           } else {
                              looked = null;
                              return null;
                           }
                        }
                     } else {
                        return lastHit;
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean fair(class_1309 var0, class_746 var1, class_638 var2) {
      return var0 != null
         && var0 != var1
         && var0.method_5805()
         && !var0.method_31481()
         && var0.method_73183() == var2
         && !var0.method_5756(var1)
         && !(var0 instanceof class_1531)
         && var0.method_5649(camX, camY, camZ) < 400.0;
   }

   private static class_1309 nearest(class_638 var0, class_746 var1) {
      class_1309 var2 = null;
      double var3 = 576.0;

      for (class_1297 var6 : var0.method_18112()) {
         if (var6 instanceof class_1309 var7 && fair(var7, var1, var0)) {
            double var8 = var7.method_5858(var1);
            if (var8 < var3) {
               var3 = var8;
               var2 = var7;
            }
         }
      }

      return var2;
   }

   private static float partialTick() {
      return class_310.method_1551().method_61966().method_60637(true);
   }

   private static boolean project(class_1297 var0, z.s var1) {
      float var2 = partialTick();
      class_238 var3 = var0.method_5829();
      double var4 = class_3532.method_16436(var2, var0.field_6014, var0.method_23317()) - var0.method_23317();
      double var6 = class_3532.method_16436(var2, var0.field_6036, var0.method_23318()) - var0.method_23318();
      double var8 = class_3532.method_16436(var2, var0.field_5969, var0.method_23321()) - var0.method_23321();
      var1.empty();

      for (int var10 = 0; var10 < 8; var10++) {
         double var11 = ((var10 & 1) == 0 ? var3.field_1323 : var3.field_1320) + var4;
         double var13 = ((var10 & 2) == 0 ? var3.field_1322 : var3.field_1325) + var6;
         double var15 = ((var10 & 4) == 0 ? var3.field_1321 : var3.field_1324) + var8;
         if (!toNdcRelative((float)(var11 - camX), (float)(var13 - camY), (float)(var15 - camZ))) {
            return false;
         }

         var1.add(ndc[0], ndc[1]);
      }

      return var1.valid();
   }

   private static boolean toNdcRelative(float var0, float var1, float var2) {
      clip.set(var0, var1, var2, 1.0F);
      viewProj.transform(clip);
      if (clip.w <= 0.05F) {
         return false;
      } else {
         ndc[0] = clip.x / clip.w;
         ndc[1] = clip.y / clip.w;
         return true;
      }
   }

   private static String words() {
      StringBuilder var0 = new StringBuilder(wordMode ? "on" : "off");

      for (d.q var2 : trail.words) {
         o.v var3 = (o.v)var2.spot;
         var0.append(
            String.format(
               Locale.ROOT,
               " [#%d.%d %s %.1f blocks (written %.1f) em %.2f box %.2f,%.2f..%.2f,%.2f%s%s]",
               var2.item.index,
               var2.index,
               var2.side < 0 ? "L" : "R",
               var3 == null ? -1.0 : Math.sqrt((var3.x - camX) * (var3.x - camX) + (var3.z - camZ) * (var3.z - camZ)),
               var3 == null ? -1.0F : var3.away,
               var3 == null ? 0.0F : var3.emAcross,
               var3 == null ? 0.0F : var3.box.x0,
               var3 == null ? 0.0F : var3.box.y0,
               var3 == null ? 0.0F : var3.box.x1,
               var3 == null ? 0.0F : var3.box.y1,
               var3 != null && !var3.grounded ? " in the air" : "",
               var2.leaving() ? " going" : ""
            )
         );
      }

      return var0.toString();
   }

   public static void dev(String[] var0) {
      String var1 = var0.length > 1 ? var0[1] : "log";
      switch (var1) {
         case "move":
            devMove = true;
            break;
         case "candidates":
            devCandidates = true;
            break;
         case "subject":
            devSubject = var0.length > 2 && Boolean.parseBoolean(var0[2]);
            break;
         case "freeze":
            frozen = var0.length > 2 && Boolean.parseBoolean(var0[2]);
            break;
         case "timing":
            devTiming = var0.length < 3 || Boolean.parseBoolean(var0[2]);
            break;
         default:
            StringBuilder var3 = new StringBuilder();

            for (t.s var5 : lyrics.shown) {
               o.v var6 = (o.v)var5.spot;
               String var10000;
               if (var6 == null) {
                  var10000 = "-";
               } else if (var6.words) {
                  var10000 = "spelled word by word";
               } else {
                  switch (var6.kind) {
                     case STAND:
                        var10000 = String.format(
                           Locale.ROOT,
                           "standing at %.1f %.2f %.1f (%.1f blocks, side %d)",
                           var6.x,
                           var6.y,
                           var6.z,
                           Math.sqrt((var6.x - camX) * (var6.x - camX) + (var6.z - camZ) * (var6.z - camZ)),
                           var6.side
                        );
                        break;
                     case SKY:
                        var10000 = String.format(Locale.ROOT, "sky at %.0f/%.0f (%.0f blocks)", var6.yaw, var6.elevation, var6.reach);
                        break;
                     default:
                        throw new MatchException(null, null);
                  }
               }

               String var7 = var10000;
               var3.append(
                  String.format(
                     Locale.ROOT,
                     " [%s #%d rank %d%s%s %s em %.2f/%.2f box %.2f,%.2f..%.2f,%.2f]",
                     var5.item.kind,
                     var5.item.index,
                     var5.rank,
                     var5.leaving() ? " leaving" : "",
                     var5.ghost ? " ghost" : "",
                     var7,
                     var6 == null ? 0.0F : var6.emAcross,
                     var6 == null ? 0.0F : var6.emAlong,
                     var6 == null ? 0.0F : var6.box.x0,
                     var6 == null ? 0.0F : var6.box.y0,
                     var6 == null ? 0.0F : var6.box.x1,
                     var6 == null ? 0.0F : var6.box.y1
                  )
               );
            }

            class_1309 var8 = subject;
            qo.LOGGER
               .info(
                  String.format(
                     Locale.ROOT,
                     "Spotify dev: world lyrics%s, words %s, written %d, last place %.3f ms from %d candidates (score %.2f), subject %s, %d obstacles, %s, cpu %.3f ms",
                     var3,
                     words(),
                     written,
                     placeMillis,
                     lastCandidates,
                     lastScore,
                     var8 == null ? "none" : var8.method_5864().method_35050(),
                     spots.obstacleCount(),
                     skyNow ? "in the sky" : (standable ? "on the ground" : "in the air (nothing new stands)"),
                     cpuMillis
                  )
               );
      }
   }

   static {
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(var0, var1, var2, var3, var4) -> {
         if (var1.method_8608() && var3 instanceof class_1309 var5 && var0 == class_310.method_1551().field_1724) {
            lastHit = var5;
            lastHitAt = clock;
         }

         return class_1269.field_5811;
      });
   }

   static enum b {
      STAND,
      SKY;
   }

   private record n(float width, float height, float fx, float fy, float chosen, float guiScale) {
      static o.n of(class_310 var0) {
         class_276 var1 = var0.method_1522();
         float var2 = (float)(1.0 / Math.tan(Math.toRadians(((Integer)var0.field_1690.method_41808().method_41753()).intValue()) / 2.0));
         return new o.n(
            Math.max(1, var1.field_1482),
            Math.max(1, var1.field_1481),
            Math.abs(o.projection.m00()),
            Math.abs(o.projection.m11()),
            var2,
            var0.method_22683().method_4495()
         );
      }

      float guiX() {
         return this.guiScale * 2.0F / this.width;
      }

      float guiY() {
         return this.guiScale * 2.0F / this.height;
      }

      float em(float var1, float var2) {
         return var1 * 2.0F * var2 / (this.chosen * this.height);
      }

      float across() {
         return this.width / (this.chosen * this.height);
      }
   }

   private static final class r implements d.l<o.v> {
      public o.v place(d.q<o.v> var1, List<d.q<o.v>> var2) {
         class_310 var3 = class_310.method_1551();
         class_638 var4 = var3.field_1687;
         class_746 var5 = var3.field_1724;
         o.n var6 = o.optics;
         if (var4 != null && var5 != null && var6 != null && o.standable) {
            long var7 = System.nanoTime();

            Object var10;
            try {
               o.around(var3, var4, var5, var6);

               for (d.q var20 : var2) {
                  if (var20.spot != null && ((o.v)var20.spot).boxed && !var20.leaving()) {
                     o.spots.written(((o.v)var20.spot).box, 1.0F);
                  }
               }

               o.v var19 = o.stand(var4, var5, var6, var1.width() / 64.0F, y.standHeight(var1), var1.side);
               if (o.devTiming && var19 != null) {
                  double var21 = q.get().pick(false).lyricsTime();
                  long var12 = var1.item.appear[var1.index];
                  qo.LOGGER
                     .info(
                        String.format(
                           Locale.ROOT,
                           "Spotify dev: word #%d.%d written at %.0f ms, sung at %d ms (%+.0f ms), %s, %.1f blocks, em %.2f",
                           var1.item.index,
                           var1.index,
                           var21,
                           var12,
                           var21 - var12,
                           var1.side < 0 ? "left" : "right",
                           var19.away,
                           var19.emAcross
                        )
                     );
               }

               return var19;
            } catch (RuntimeException var17) {
               qo.LOGGER.error("Spotify Player: no place for a word in the world", var17);
               var10 = null;
            } finally {
               o.placeMillis = (System.nanoTime() - var7) / 1000000.0;
            }

            return (o.v)var10;
         } else {
            return null;
         }
      }

      @Override
      public boolean keeps(d.q<o.v> var1) {
         o.v var2 = (o.v)var1.spot;
         return var2 != null && (o.frozen || o.standing(var2) && var2.lost < 0.35F);
      }
   }

   private static final class u implements t.c<o.v> {
      public o.v place(t.s<o.v> var1, List<t.s<o.v>> var2) {
         var1.spelled = o.wordMode && var1.item.kind == t.q.LINE;
         if (var1.spelled) {
            o.v var12 = new o.v();
            var12.words = true;
            o.written++;
            return var12;
         } else {
            long var3 = System.nanoTime();
            class_310 var5 = class_310.method_1551();
            class_638 var6 = var5.field_1687;
            class_746 var7 = var5.field_1724;
            o.n var8 = o.optics;
            o.v var9 = null;

            try {
               if (var6 != null && var7 != null && var8 != null && (o.skyNow || o.standable)) {
                  o.prepare(var5, var6, var7, var8, var1, var2);
                  var9 = o.skyNow ? o.sky(var6, var8, var1) : o.standLine(var6, var7, var8, var1);
               }
            } catch (RuntimeException var11) {
               qo.LOGGER.error("Spotify Player: no place for the lyrics in the world", var11);
            }

            if (var9 != null) {
               o.written++;
            }

            o.placeMillis = (System.nanoTime() - var3) / 1000000.0;
            return var9;
         }
      }

      @Override
      public boolean keeps(t.s<o.v> var1, float var2) {
         o.v var3 = (o.v)var1.spot;
         if (o.devMove) {
            o.devMove = false;
            return false;
         } else if (var3 != null && var3.words) {
            return o.wordMode || o.frozen;
         } else if (var3 == null) {
            if (!o.frozen && (o.skyNow || o.standable) && !(o.clock < o.unplacedAt)) {
               o.unplacedAt = o.clock + 0.2F;
               return false;
            } else {
               return true;
            }
         } else if (o.frozen) {
            return true;
         } else {
            o.n var4 = o.optics;
            if (var4 == null) {
               return true;
            } else {
               o.plane(var3, var1.item, var4);
               float var5 = o.footprint(var1.item, var3, 0.0F, o.box) ? z.shown(o.box) : 0.0F;
               if (var3.kind == o.b.SKY && o.module().onlyOpenSky()) {
                  var3.openAt -= var2;
                  if (var3.openAt <= 0.0F) {
                     var3.openAt = 0.25F;
                     var3.open = o.openSky(var3.yaw, var3.elevation);
                  }

                  boolean var7 = var5 >= 0.45F && var3.open;
                  if (!var7 && o.skyInView(var4)) {
                     var3.lost += var2;
                     return var3.lost < 0.35F;
                  } else {
                     var3.lost = Math.max(0.0F, var3.lost - var2);
                     return true;
                  }
               } else {
                  boolean var6 = var3.kind == o.b.STAND && (!o.standing(var3) || o.hidden(var3, var1.item.width, 0.12F + var1.item.height, var2));
                  var3.lost = !(var5 < 0.45F) && !var6 ? Math.max(0.0F, var3.lost - var2) : var3.lost + var2;
                  return var3.lost < 0.35F;
               }
            }
         }
      }
   }

   static final class v {
      o.b kind = o.b.STAND;
      double x;
      double y;
      double z;
      int side;
      boolean grounded = true;
      float turn;
      float yaw;
      float elevation;
      float reach;
      float reachNow;
      boolean reached;
      float emAcross;
      float emAlong;
      float emPixels;
      float dark;
      final z.s box = new z.s();
      boolean boxed;
      float away;
      float seen;
      float lost;
      boolean hidden;
      float hiddenAt;
      boolean words;
      boolean open = true;
      float openAt;
   }
}
