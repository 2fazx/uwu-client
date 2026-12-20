package dev.uwuclient.packages.client.oc;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.f.h;
import dev.uwuclient.oc.n;
import dev.uwuclient.oc.v;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.packages.client.qs.f;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class p {
   private static final double REACH = 96.0;
   private static final float SPREAD = 0.016F;
   static final Matrix4f inverse = new Matrix4f();
   static final Vector3f forward = new Vector3f(0.0F, 0.0F, -1.0F);
   private static final Vector3f left = new Vector3f();
   private static final Vector3f up = new Vector3f();
   static float focal = 1.428F;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static boolean detached;
   private static boolean inFluid;
   private static class_1297 viewer;
   private static float partialTick;
   private static boolean framed;
   static boolean shaders;
   private static final o pull = new o();
   static float presence;
   static float tilt;
   static float distanceMode;
   static float nearBlur = 1.0F;
   static float blur = 0.5F;
   static float highlights = 0.6F;
   static float fringe = 0.45F;
   static float swirl;
   static float band = 0.26F;
   static int shapeFrom;
   static int shapeTo;
   static float shapeMix;
   static float aimed = Float.POSITIVE_INFINITY;
   static float dioptre;
   static double clock;
   private static long lastFrame;
   private static boolean settled;
   private static float fixedFocus = -1.0F;
   private static boolean frozen;
   static int debugView;
   private static String lastError;
   private static final float[] rays = new float[5];

   private p() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      if (!f.capturing()) {
         framed = presence > 0.0F || y.BOKEH.enabled();
         if (framed) {
            Matrix4f var3 = new Matrix4f(var2).mul(var1);
            var3.invert(inverse);
            Vector3fc var4 = var0.method_19335();
            forward.set(var4).normalize();
            left.set(var0.method_35689()).normalize();
            up.set(var0.method_19336()).normalize();
            focal = var2.m11();
            class_243 var5 = var0.method_71156();
            camX = var5.field_1352;
            camY = var5.field_1351;
            camZ = var5.field_1350;
            detached = var0.method_19333();
            viewer = var0.method_19331();
            inFluid = var0.method_19334() != class_5636.field_27888;
            partialTick = var0.method_55437();
            shaders = dev.uwuclient.packages.client.oj.o.inUse();
            if (shaders) {
               h.want();
            }
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_310 var1 = class_310.method_1551();
      long var2 = System.nanoTime();
      float var4 = lastFrame == 0L ? 0.0F : Math.min((float)(var2 - lastFrame) / 1.0E9F, 0.1F);
      lastFrame = var2;
      class_638 var5 = var1.field_1687;
      if (var0 && var5 != null) {
         if (!frozen) {
            clock += var4;
            aim(var1, var5, var4);
            ease(var4);
         }

         if (!(presence <= 0.001F)) {
            try {
               s.draw(var1);
            } catch (Throwable var8) {
               String var7 = var8.toString();
               if (!var7.equals(lastError)) {
                  lastError = var7;
                  qo.LOGGER.error("uwu client bokeh failed", var8);
               }
            }
         }
      } else {
         lastFrame = 0L;
         if (!y.BOKEH.enabled()) {
            presence = 0.0F;
         }
      }
   }

   private static void aim(class_310 var0, class_638 var1, float var2) {
      v var3 = y.BOKEH;
      float var4;
      if (fixedFocus > 0.0F) {
         var4 = o.dioptre(fixedFocus);
         aimed = fixedFocus;
      } else if (var3.focus.is("Distance")) {
         var4 = o.dioptre(var3.distance.floatValue());
         aimed = var3.distance.floatValue();
      } else {
         aimed = measure(var1);
         var4 = o.dioptre(aimed);
      }

      if (presence <= 0.0F) {
         dioptre = pull.snap(var4);
      } else {
         float var5 = var3.speed.floatValue();
         dioptre = pull.update(var4, var3.focus.is("Auto") ? var5 : 1.0F, var2);
      }
   }

   private static float measure(class_638 var0) {
      class_1297 var1 = viewer;
      if (detached && var1 != null) {
         class_243 var8 = var1.method_30950(partialTick).method_1031(0.0, var1.method_17682() * 0.6, 0.0);
         return (float)Math.max(depth(var8), 0.3F);
      } else {
         class_243 var2 = new class_243(camX, camY, camZ);
         float var3 = creature(var0, var2, var1);
         if (var3 < Float.POSITIVE_INFINITY) {
            return var3;
         } else {
            for (int var4 = 0; var4 < 5; var4++) {
               float var5 = var4 == 1 ? 0.016F : (var4 == 2 ? -0.016F : 0.0F);
               float var6 = var4 == 3 ? 0.016F : (var4 == 4 ? -0.016F : 0.0F);
               class_243 var7 = new class_243(
                     forward.x + left.x * var5 + up.x * var6, forward.y + left.y * var5 + up.y * var6, forward.z + left.z * var5 + up.z * var6
                  )
                  .method_1029();
               rays[var4] = o.dioptre(block(var0, var2, var7, var1));
            }

            float var9 = o.median(rays);
            return var9 <= 0.0F ? Float.POSITIVE_INFINITY : 1.0F / var9;
         }
      }
   }

   private static float block(class_638 var0, class_243 var1, class_243 var2, class_1297 var3) {
      class_243 var4 = var1.method_1019(var2.method_1021(96.0));
      class_242 var5 = inFluid ? class_242.field_1348 : class_242.field_1347;
      class_3965 var6 = var3 != null
         ? var0.method_17742(new class_3959(var1, var4, class_3960.field_17559, var5, var3))
         : var0.method_17742(new class_3959(var1, var4, class_3960.field_17559, var5, class_3726.method_16194()));
      return var6.method_17783() != class_240.field_1332 ? Float.POSITIVE_INFINITY : (float)Math.max(depth(var6.method_17784()), 0.3F);
   }

   private static float creature(class_638 var0, class_243 var1, class_1297 var2) {
      double var3 = 64.0;
      class_243 var5 = new class_243(forward.x, forward.y, forward.z);
      class_243 var6 = var1.method_1019(var5.method_1021(var3));
      class_238 var7 = new class_238(var1, var6).method_1014(1.0);
      class_1297 var8 = var2 == null ? null : var2.method_5668();
      List<class_1297> var9 = var0.method_8333(
         var2,
         var7,
         var1x -> !var1x.method_7325() && var1x.method_5863() && (!var1x.method_5767() || var1x.method_5851()) && (var8 == null || var1x.method_5668() != var8)
      );
      double var10 = Double.POSITIVE_INFINITY;

      for (class_1297 var13 : var9) {
         class_238 var14 = var13.method_5829().method_1014(Math.max((double)var13.method_5871(), 0.05));
         if (!var14.method_1006(var1)) {
            Optional var15 = var14.method_992(var1, var6);
            if (var15.isPresent()) {
               var10 = Math.min(var10, depth((class_243)var15.get()));
            }
         }
      }

      if (var10 == Double.POSITIVE_INFINITY) {
         return Float.POSITIVE_INFINITY;
      } else {
         float var16 = block(var0, var1, var5, var2);
         return var10 < var16 ? (float)Math.max(var10, 0.3F) : Float.POSITIVE_INFINITY;
      }
   }

   private static double depth(class_243 var0) {
      return (var0.field_1352 - camX) * forward.x + (var0.field_1351 - camY) * forward.y + (var0.field_1350 - camZ) * forward.z;
   }

   private static void ease(float var0) {
      v var1 = y.BOKEH;
      float var2 = settled ? 1.0F - (float)Math.exp(-var0 * 6.0) : 1.0F;
      settled = true;
      float var3 = var1.enabled() ? 1.0F : 0.0F;
      float var4 = var0 / 0.75F;
      presence = var3 > presence ? Math.min(var3, presence + var4) : Math.max(var3, presence - var4);
      tilt = tilt + ((var1.focus.is("Tilt-shift") ? 1.0F : 0.0F) - tilt) * var2;
      distanceMode = distanceMode + ((var1.focus.is("Distance") ? 1.0F : 0.0F) - distanceMode) * var2;
      nearBlur = nearBlur + ((var1.focus.is("Auto") && var1.near.get() ? 1.0F : 0.0F) - nearBlur) * var2;
      blur = blur + (var1.blur.floatValue() - blur) * var2;
      highlights = highlights + (var1.highlights.floatValue() - highlights) * var2;
      fringe = fringe + (var1.fringe.floatValue() - fringe) * var2;
      swirl = swirl + ((var1.swirl.get() ? 1.0F : 0.0F) - swirl) * var2;
      band = band + (var1.band.floatValue() - band) * var2;
      int var5 = Math.clamp((long)var1.shape.index(), 0, ((n[])EnumValues.values(n.class)).length - 1);
      if (var5 != shapeTo) {
         shapeFrom = shapeMix < 0.5F ? shapeFrom : shapeTo;
         shapeTo = var5;
         shapeMix = shapeFrom == shapeTo ? 1.0F : 0.0F;
      }

      shapeMix = Math.min(1.0F, shapeMix + var0 / 0.35F);
      if (shapeMix >= 1.0F) {
         shapeFrom = shapeTo;
      }
   }

   static float presenceCurve() {
      float var0 = Math.clamp(presence, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "focus":
            fixedFocus = var1.length > 1 ? Float.parseFloat(var1[1]) : 4.0F;
            break;
         case "auto":
            fixedFocus = -1.0F;
            break;
         case "freeze":
            frozen = true;
            break;
         case "unfreeze":
            frozen = false;
            break;
         case "debug":
            debugView = var1.length > 1 ? Integer.parseInt(var1[1]) : 0;
            break;
         case "timing":
            s.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER
               .info(
                  "Bokeh: presence {}, aimed at {} blocks, focus {} blocks, tilt {}, distance {}, near {}, shape {}->{} ({}), shaders {}",
                  new Object[]{
                     String.format("%.2f", presence),
                     aimed,
                     dioptre <= 0.0F ? "inf" : String.format("%.2f", 1.0F / dioptre),
                     String.format("%.2f", tilt),
                     String.format("%.2f", distanceMode),
                     String.format("%.2f", nearBlur),
                     shapeFrom,
                     shapeTo,
                     String.format("%.2f", shapeMix),
                     shaders
                  }
               );
      }
   }

}