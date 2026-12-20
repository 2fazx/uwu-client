package dev.uwuclient.n;

import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_12075;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_897;
import org.joml.Matrix4fc;

public final class t {
   static final int MAX_GHOSTS = 8;
   static final int TRAIL = 12;
   private static final double FOLLOW = 0.3333333333333333;
   private static final double SHOW_FROM = 0.15;
   private static final double SHOW_FULL = 0.6;
   private static final float FADE = 0.25F;
   private static final int HISTORY = 9;
   private static final float MAX_SHUTTER = 6.0F;
   private static final float VEIL = 0.22F;
   private static final float RIM = 0.9F;
   private static final float GLOW_SECOND = 0.35F;
   private static final Int2ObjectOpenHashMap<t.r> ghosts = new Int2ObjectOpenHashMap();
   private static class_638 level;
   private static final d RENDERER = new d();
   private static final k GEOMETRY = new k();
   private static final d.n FRAME = new d.n();
   private static final class_12075 CAMERA = new class_12075();
   private static final class_4587 POSE = new class_4587();
   private static boolean framed;
   private static boolean shaders;
   private static float partialTick;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static long lastNanos;
   private static float dt;
   private static GpuTextureView opaqueDepth;
   private static GpuTextureView blockDepth;
   private static final float[] body = new float[3];
   private static final float[] rim = new float[3];
   private static final float[] glow = new float[3];
   private static final float[] tail = new float[3];
   private static float glowStrength;
   private static float blur;
   private static boolean settled;
   private static class_243 previewOffset;
   private static boolean previewing;
   private static double frozenTime = -1.0;
   private static class_243 devOffset;
   private static int devTarget = -1;
   private static double devSwing;
   private static double devSwingSeconds;
   private static String lastError;

   private t() {
   }

   static void tick(class_638 var0, boolean var1) {
      if (var0 != level) {
         ghosts.clear();
         level = var0;
      }

      m var2 = y.BACKTRACK;
      if (var0 != null && var2.enabled() && var2.ghost.enabled()) {
         if (var1) {
            for (class_1297 var4 : var0.method_18112()) {
               if (var4 instanceof class_1309 var5
                  && !ghosts.containsKey(var4.method_5628())
                  && ghosts.size() < 8
                  && p.position(var4) != null
                  && !var4.method_5765()
                  && b.wantsGhost(var5)) {
                  ghosts.put(var4.method_5628(), new t.r(var4, false, false));
               }
            }
         }

         class_310 var13 = class_310.method_1551();
         if (previewing && var13.field_1724 != null && !ghosts.containsKey(var13.field_1724.method_5628())) {
            ghosts.put(var13.field_1724.method_5628(), new t.r(var13.field_1724, true, false));
         }

         if (devOffset != null && devTarget >= 0 && !ghosts.containsKey(devTarget) && var0.method_8469(devTarget) instanceof class_1309 var14) {
            ghosts.put(devTarget, new t.r(var14, false, true));
         }

         ObjectIterator var15 = ghosts.int2ObjectEntrySet().iterator();

         while (var15.hasNext()) {
            t.r var17 = (t.r)((Entry)var15.next()).getValue();
            class_1297 var6 = var0.method_8469(var17.id);
            if (var6 instanceof class_1309 var7 && !var6.method_31481() && !p.removed(var6)) {
               class_243 var8;
               if (var17.preview) {
                  var8 = previewing && previewOffset != null ? var6.method_73189().method_1019(previewOffset) : null;
               } else if (var17.dev) {
                  var8 = devOffset != null && devTarget == var17.id ? var6.method_73189().method_1019(devOffset()) : null;
               } else {
                  var8 = var1 ? p.position(var6) : null;
               }

               var17.follow(var8 != null ? var8 : var6.method_73189());
               turn(var17, var7, var8 != null && !var17.preview && !var17.dev ? p.get(var6) : null);
               double var9 = Math.sqrt(var6.method_73189().method_1028(var17.x[0], var17.y[0], var17.z[0]));
               boolean var11 = var17.preview || var17.dev || b.wantsGhost(var7);
               float var12 = var8 != null && var11 ? smoothstep(0.15, 0.6, var9) : 0.0F;
               var17.prevVisibility = var17.visibility;
               var17.visibility = approach(var17.visibility, var12, 0.25F);
               if (var17.visibility <= 0.0F && var17.prevVisibility <= 0.0F && var8 == null) {
                  var15.remove();
               }
            } else {
               var15.remove();
            }
         }
      } else {
         ghosts.clear();
      }
   }

   private static void turn(t.r var0, class_1309 var1, p.b var2) {
      float var3 = 0.0F;
      float var4 = 0.0F;
      if (var2 != null) {
         if (var2.headTurned) {
            var3 = class_3532.method_15393(var2.headYaw - var1.method_5791());
         } else if (var2.turned) {
            var3 = class_3532.method_15393(var2.yRot - var1.method_36454());
         }

         if (var2.turned) {
            var4 = var2.xRot - var1.method_36455();
         }
      }

      var0.prevTurn = var0.turn;
      var0.prevPitch = var0.pitch;
      var0.turn = var0.turn + class_3532.method_15393(var3 - var0.turn) * 0.33333334F;
      var0.pitch = var0.pitch + (var4 - var0.pitch) * 0.33333334F;
   }

   static void clear() {
      ghosts.clear();
      framed = false;
   }

   static String describe() {
      StringBuilder var0 = new StringBuilder();
      ObjectIterator var1 = ghosts.values().iterator();

      while (var1.hasNext()) {
         t.r var2 = (t.r)var1.next();
         var0.append(
            String.format(
               Locale.ROOT,
               " #%d(%.2f,%.2f,%.2f v%.2f turn %.0f)%s",
               var2.id,
               var2.x[0],
               var2.y[0],
               var2.z[0],
               var2.visibility,
               var2.turn,
               var2.preview ? "preview" : (var2.dev ? "dev" : "")
            )
         );
      }

      return var0.isEmpty() ? " none" : var0.toString();
   }

   public static void preview(class_243 var0) {
      previewOffset = var0;
      previewing = true;
   }

   public static void previewEnd() {
      previewOffset = null;
      previewing = false;
   }

   public static boolean previewReady() {
      return y.BACKTRACK.ghost.enabled();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      framed = false;
      opaqueDepth = null;
      blockDepth = null;
      if (!ghosts.isEmpty() && !B0.m38()) {
         class_310 var3 = class_310.method_1551();
         if (var3.field_1687 != null && !var3.field_1773.method_35765() && d.ready()) {
            try {
               long var4 = System.nanoTime();
               dt = lastNanos != 0L && var4 - lastNanos < 500000000L ? (float)(var4 - lastNanos) / 1.0E9F : 0.0F;
               lastNanos = var4;
               partialTick = var0.method_55437();
               class_243 var6 = var0.method_71156();
               camX = var6.field_1352;
               camY = var6.field_1351;
               camZ = var6.field_1350;
               CAMERA.field_63078 = var6;
               CAMERA.field_63077 = var0.method_19328();
               CAMERA.field_63080 = var0.method_19331() != null ? var0.method_19331().method_73189() : var6;
               CAMERA.field_63081 = var0.method_23767();
               CAMERA.field_63079 = true;
               FRAME.clip.set(var2).mul(var1);
               FRAME.clip.invert(FRAME.inverse);
               float var7 = 0.0F;
               if (var3.field_1687.method_8597().comp_642()) {
                  var7 = class_3532.method_15363((Float)var0.method_75756().method_75689(class_12206.field_64346, partialTick), 0.0F, 1.0F);
               }

               FRAME.daylight = var7;
               shaders = B0.m39();
               if (shaders) {
                  h.want();
               }

               framed = true;
            } catch (Throwable var8) {
               fail(var8);
            }
         }
      }
   }

   private static void keepDepth(boolean var0) {
      if (framed && (!var0 || !shaders)) {
         try {
            class_276 var1 = class_310.method_1551().method_1522();
            if (var1.method_30278() != null) {
               GpuTextureView var2 = RENDERER.keepDepth(var1.method_30278(), var1.field_1482, var1.field_1481, var0);
               if (var0) {
                  blockDepth = var2;
               } else {
                  opaqueDepth = var2;
               }
            }
         } catch (Throwable var3) {
            opaqueDepth = null;
            blockDepth = null;
            fail(var3);
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_638 var1 = level;
      if (var0 && !ghosts.isEmpty() && var1 != null) {
         try {
            class_310 var2 = class_310.method_1551();
            class_276 var3 = var2.method_1522();
            GpuTextureView var4 = opaqueDepth != null ? opaqueDepth : var3.method_71640();
            if (var3.method_30277() == null || var3.method_71639() == null || var4 == null) {
               return;
            }

            look();
            GEOMETRY.reset();
            d.n var5 = FRAME;
            float var6 = blur * 6.0F;
            var5.moments = var6 > 0.05F ? 12 : 1;
            int var7 = 0;
            ObjectIterator var8 = ghosts.values().iterator();

            while (var8.hasNext()) {
               t.r var9 = (t.r)var8.next();
               if (var7 >= 8) {
                  break;
               }

               float var10 = class_3532.method_16439(partialTick, var9.prevVisibility, var9.visibility);
               if (!(var10 < 0.01F) && var1.method_8469(var9.id) instanceof class_1309 var11) {
                  class_10042 var27 = capture(var2, var11, var9, var7);
                  if (var27 != null) {
                     int var13 = var7 * 8;
                     var5.ghosts[var13] = (float)(var27.field_53325 - camX);
                     var5.ghosts[var13 + 1] = (float)(var27.field_53326 - camY);
                     var5.ghosts[var13 + 2] = (float)(var27.field_53327 - camZ);
                     var5.ghosts[var13 + 3] = Math.max(0.2F, var27.field_53330);
                     var5.ghosts[var13 + 4] = var10;
                     var5.ghosts[var13 + 5] = hash(var9.id);
                     var5.ghosts[var13 + 6] = 0.0F;
                     var5.ghosts[var13 + 7] = 0.0F;
                     double var14 = var9.at(var9.x, partialTick);
                     double var16 = var9.at(var9.y, partialTick);
                     double var18 = var9.at(var9.z, partialTick);

                     for (int var20 = 0; var20 < 12; var20++) {
                        int var21 = (var7 * 12 + var20) * 4;
                        float var22 = var5.moments > 1 ? (float)var20 / (var5.moments - 1) : 0.0F;
                        if (var20 >= var5.moments) {
                           var5.trail[var21] = var5.trail[var21 + 1] = var5.trail[var21 + 2] = var5.trail[var21 + 3] = 0.0F;
                        } else {
                           double var23 = partialTick - var6 * var22;
                           var5.trail[var21] = (float)(var9.at(var9.x, var23) - var14);
                           var5.trail[var21 + 1] = (float)(var9.at(var9.y, var23) - var16);
                           var5.trail[var21 + 2] = (float)(var9.at(var9.z, var23) - var18);
                           var5.trail[var21 + 3] = var22;
                        }
                     }

                     var7++;
                  }
               }
            }

            var5.count = var7;
            if (var7 == 0 || GEOMETRY.isEmpty()) {
               return;
            }

            GpuTextureView var26 = shaders ? h.draw() : null;
            RENDERER.draw(
               GEOMETRY, var3.method_30277(), var3.method_71639(), var3.field_1482, var3.field_1481, var5, var4, blockDepth != null ? blockDepth : var4, var26
            );
         } catch (Throwable var25) {
            fail(var25);
         }
      }
   }

   private static class_10042 capture(class_310 var0, class_1309 var1, t.r var2, int var3) {
      class_897 var4 = var0.method_1561().method_3953(var1);
      if (var4.method_62425(var1, partialTick) instanceof class_10042 var6) {
         var6.field_53325 = var2.at(var2.x, partialTick);
         var6.field_53326 = var2.at(var2.y, partialTick);
         var6.field_53327 = var2.at(var2.z, partialTick);
         var6.field_53446 = var6.field_53446 + class_3532.method_16439(partialTick, var2.prevTurn, var2.turn);
         var6.field_53448 = var6.field_53448 + class_3532.method_16439(partialTick, var2.prevPitch, var2.pitch);
         var6.field_53333 = false;
         var6.field_53461 = false;
         var6.field_53460 = false;
         var6.field_53449 = 0.0F;
         var6.field_53335 = false;
         var6.field_53459 = false;
         var6.field_53337 = null;
         var6.field_53338 = null;
         var6.field_60160 = null;
         var6.field_61822 = 0.0F;
         var6.field_61823.clear();
         var6.field_61821 = 0;
         var6.field_55315 = null;
         var6.field_55316 = null;
         var6.field_53467.method_65605();
         if (var6 instanceof class_10055 var7) {
            var7.field_53543 = false;
            var7.field_53544 = false;
            var7.field_53530 = false;
            var7.field_53531 = false;
            var7.field_53545 = false;
            var7.field_53546 = false;
            var7.field_53532 = false;
            var7.field_62758 = false;
            var7.field_53526 = null;
            var7.field_53527 = null;
            var7.field_53539 = 0;
            var7.field_53540 = 0;
            var7.field_53525 = null;
            var7.field_55317.method_65605();
         }

         class_243 var11 = var4.method_23169(var6);
         POSE.method_22903();

         try {
            POSE.method_22904(
               var6.field_53325 - camX + var11.field_1352, var6.field_53326 - camY + var11.field_1351, var6.field_53327 - camZ + var11.field_1350
            );
            var4.method_3936(var6, POSE, new w(GEOMETRY, var3), CAMERA);
         } finally {
            POSE.method_22909();
         }

         return var6;
      } else {
         return null;
      }
   }

   private static void look() {
      m var0 = y.BACKTRACK;
      dev.uwuclient.et.s var1 = dev.uwuclient.et.s.resolve(var0.palette.get(), var0.color.argb());
      float var2 = settled ? 1.0F - (float)Math.exp(-dt * 6.0) : 1.0F;
      ease(body, var1.first, var2);
      ease(rim, var1.first, var2);
      ease(glow, mix(var1.first, var1.second, 0.35F), var2);
      ease(tail, var1.accent, var2);
      glowStrength = glowStrength + (var0.glow.floatValue() - glowStrength) * var2;
      blur = blur + (var0.motionBlur.floatValue() - blur) * var2;
      settled = true;
      d.n var3 = FRAME;
      System.arraycopy(body, 0, var3.body, 0, 3);
      var3.body[3] = 0.22F;
      System.arraycopy(rim, 0, var3.rim, 0, 3);
      var3.rim[3] = 0.9F;
      System.arraycopy(glow, 0, var3.glow, 0, 3);
      var3.glow[3] = glowStrength;
      System.arraycopy(tail, 0, var3.tail, 0, 3);
      var3.time = time();
   }

   private static void ease(float[] var0, int var1, float var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         float var4 = (var1 >> 16 - 8 * var3 & 0xFF) / 255.0F;
         var0[var3] += (var4 - var0[var3]) * var2;
      }
   }

   private static int mix(int var0, int var1, float var2) {
      int var3 = 0;

      for (byte var4 = 16; var4 >= 0; var4 -= 8) {
         float var5 = class_3532.method_16439(var2, var0 >> var4 & 0xFF, var1 >> var4 & 0xFF);
         var3 |= Math.round(var5) << var4;
      }

      return var3;
   }

   private static float time() {
      double var0 = frozenTime >= 0.0 ? frozenTime : System.nanoTime() / 1.0E9;
      return (float)(var0 % 3600.0);
   }

   static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client Backtrack ghost failed", var0);
      }
   }

   private static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (var1 & 65535) / 65536.0F;
   }

   private static float smoothstep(double var0, double var2, double var4) {
      double var6 = class_3532.method_15350((var4 - var0) / (var2 - var0), 0.0, 1.0);
      return (float)(var6 * var6 * (3.0 - 2.0 * var6));
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

   private static class_243 devOffset() {
      class_243 var0 = devOffset != null ? devOffset : class_243.field_1353;
      if (!(devSwing <= 0.0) && !(devSwingSeconds <= 0.0)) {
         class_310 var1 = class_310.method_1551();
         float var2 = var1.field_1724 != null ? var1.field_1724.method_36454() : 0.0F;
         double var3 = -Math.cos(Math.toRadians(var2));
         double var5 = -Math.sin(Math.toRadians(var2));
         double var7 = Math.sin((Math.PI * 2) * (System.nanoTime() / 1.0E9) / devSwingSeconds) * devSwing;
         return var0.method_1031(var3 * var7, 0.0, var5 * var7);
      } else {
         return var0;
      }
   }

   static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "ghost":
            if (var1.length < 4) {
               devOffset = null;
               return;
            }

            devOffset = new class_243(Double.parseDouble(var1[1]), Double.parseDouble(var1[2]), Double.parseDouble(var1[3]));
            devTarget = var1.length > 4 ? Integer.parseInt(var1[4]) : nearest(var2);
            qo.LOGGER.info("Backtrack: ghost held at {} from #{}", devOffset, devTarget);
            break;
         case "swing":
            devSwing = var1.length > 1 ? Double.parseDouble(var1[1]) : 0.0;
            devSwingSeconds = var1.length > 2 ? Double.parseDouble(var1[2]) : 1.6;
            break;
         case "freeze":
            frozenTime = var1.length > 1 ? Double.parseDouble(var1[1]) : 1.0;
            break;
         case "unfreeze":
            frozenTime = -1.0;
            break;
         default:
            qo.LOGGER
               .info("Backtrack ghosts:{} framed {} vertices {} blur {} glow {}", new Object[]{describe(), framed, GEOMETRY.vertices(), blur, glowStrength});
      }
   }

   static int nearest(class_310 var0) {
      if (var0.field_1687 != null && var0.field_1724 != null) {
         int var1 = -1;
         double var2 = Double.MAX_VALUE;

         for (class_1297 var5 : var0.field_1687.method_18112()) {
            if (var5 instanceof class_1309 && var5 != var0.field_1724) {
               double var6 = var5.method_5858(var0.field_1724);
               if (var6 < var2) {
                  var2 = var6;
                  var1 = var5.method_5628();
               }
            }
         }

         return var1;
      } else {
         return -1;
      }
   }

   static {
      WorldRenderEvents.BEFORE_ENTITIES.register((BeforeEntities)var0 -> keepDepth(true));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> keepDepth(false));
   }

   private static final class r {
      final int id;
      final double[] x = new double[9];
      final double[] y = new double[9];
      final double[] z = new double[9];
      float visibility;
      float prevVisibility;
      float turn;
      float prevTurn;
      float pitch;
      float prevPitch;
      final boolean preview;
      final boolean dev;

      r(class_1297 var1, boolean var2, boolean var3) {
         this.id = var1.method_5628();
         this.preview = var2;
         this.dev = var3;
         class_243 var4 = var1.method_73189();

         for (int var5 = 0; var5 < 9; var5++) {
            this.x[var5] = var4.field_1352;
            this.y[var5] = var4.field_1351;
            this.z[var5] = var4.field_1350;
         }
      }

      void follow(class_243 var1) {
         for (int var2 = 8; var2 > 0; var2--) {
            this.x[var2] = this.x[var2 - 1];
            this.y[var2] = this.y[var2 - 1];
            this.z[var2] = this.z[var2 - 1];
         }

         this.x[0] = this.x[0] + (var1.field_1352 - this.x[0]) * 0.3333333333333333;
         this.y[0] = this.y[0] + (var1.field_1351 - this.y[0]) * 0.3333333333333333;
         this.z[0] = this.z[0] + (var1.field_1350 - this.z[0]) * 0.3333333333333333;
      }

      double at(double[] var1, double var2) {
         double var4 = class_3532.method_15350(1.0 - var2, 0.0, 8.0);
         int var6 = (int)var4;
         return var6 >= 8 ? var1[8] : class_3532.method_16436(var4 - var6, var1[var6], var1[var6 + 1]);
      }
   }
}
