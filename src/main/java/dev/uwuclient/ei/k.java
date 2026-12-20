package dev.uwuclient.ei;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.qo;
import dev.uwuclient.ok.t;
import java.util.Locale;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_490;
import net.minecraft.class_591;
import net.minecraft.class_746;
import net.minecraft.class_8685;
import org.joml.Matrix4fc;

public final class k {
   private static final s RIG = new s();
   private static final a HEAD = new a();
   private static final e SHAPE = new e();
   private static final b MESH = new b();
   private static final v RENDERER = new v();
   private static final e.m FRAME = new e.m();
   private static final e.j LOOK = new e.j();
   private static final g.o VIEW = new g.o();
   private static final s PICTURE_RIG = new s();
   private static final a PICTURE_HEAD = new a();
   private static final e PICTURE_SHAPE = new e();
   private static final b PICTURE_MESH = new b();
   private static final e.m PICTURE_FRAME = new e.m();
   private static final e.j PICTURE_LOOK = new e.j();
   private static long pictureNanos;
   private static final float NAME_CLEARANCE = 2.2F;
   private static boolean framed;
   private static boolean inLevel;
   private static boolean measured;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float projectionScale;
   private static GpuBufferSlice fog;
   private static long lastNanos;
   private static class_2960 skin;
   private static double topY;
   private static boolean topKnown;
   private static h trying;
   private static long tryingUntil;
   private static h devDesign;
   private static boolean devLog;

   private k() {
   }

   public static y module() {
      return dev.uwuclient.eb.y.HALO;
   }

   public static boolean wears(class_10055 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return (module().enabled() || RIG.visible())
         && var1 != null
         && var0.field_53528 == var1.method_5628()
         && !var0.field_53333
         && !var0.field_53542
         && !var0.method_62613(class_4050.field_18078);
   }

   public static h shown() {
      if (devDesign != null) {
         return devDesign;
      } else {
         return trying != null && System.nanoTime() < tryingUntil ? trying : module().selected();
      }
   }

   public static void tryOn(h var0) {
      trying = var0;
      tryingUntil = System.nanoTime() + 400000000L;
   }

   public static boolean drawn(double[] var0) {
      if (!topKnown) {
         return false;
      } else {
         var0[0] = camX + FRAME.cx;
         var0[1] = camY + FRAME.cy;
         var0[2] = camZ + FRAME.cz;
         var0[3] = 5.2F * LOOK.size * FRAME.px;
         var0[4] = FRAME.px;
         return true;
      }
   }

   static int colour() {
      y var0 = module();
      if (var0.skin.enabled()) {
         class_746 var1 = class_310.method_1551().field_1724;
         class_8685 var2 = var1 != null ? var1.method_52814() : t.skin();
         class_2960 var3 = var2 != null ? var2.comp_1626().comp_3627() : skin;
         int var4 = var3 == null ? 0 : j.of(var3);
         if (var4 != 0) {
            return var4;
         }
      }

      return var0.colour.get();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = module().enabled() || RIG.visible();
      inLevel = framed;
      measured = false;
      if (framed) {
         VIEW.viewProj.set(var2).mul(var1);
         VIEW.viewProj.invert(VIEW.inverse);
         projectionScale = var2.m11();
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         fog = var3;
      }
   }

   static void measure(class_10055 var0, class_4587 var1, class_591 var2, class_11659 var3) {
      if (!inLevel) {
         picture(var0, var1, var2, var3);
      } else if (!measured && !i.drawing()) {
         HEAD.measure(var1, var2, var0);
         measured = true;
         skin = var0.field_53520.comp_1626().comp_3627();
         if (devLog) {
            qo.LOGGER.info("Halo: head {}", HEAD.describe());
         }
      }
   }

   private static void picture(class_10055 var0, class_4587 var1, class_591 var2, class_11659 var3) {
      y var4 = module();
      long var5 = System.nanoTime();
      float var7 = pictureNanos != 0L && var5 - pictureNanos <= 250000000L ? (float)(var5 - pictureNanos) / 1.0E9F : 0.0F;
      pictureNanos = var5;
      PICTURE_HEAD.measure(var1, var2, var0);
      PICTURE_HEAD.pictured = true;
      PICTURE_RIG.leanBack(-10.0F);
      PICTURE_RIG.update(var7, var4.enabled(), PICTURE_HEAD, 0.0, 0.0, 0.0, var4.follow.floatValue(), var4.floats.enabled());
      if (PICTURE_RIG.visible()) {
         h var8 = shown();
         PICTURE_LOOK.colour = colour();
         PICTURE_LOOK.glow = var4.glow.floatValue();
         float var9 = PICTURE_RIG.place(PICTURE_HEAD, var8, var4.size.floatValue() * 0.85F, var4.height.floatValue() * 0.4F, false, PICTURE_FRAME, PICTURE_LOOK);
         PICTURE_SHAPE.build(PICTURE_MESH, var8, PICTURE_FRAME, PICTURE_LOOK);
         m.submit(PICTURE_MESH, var3, var9);
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      inLevel = false;
      long var1 = System.nanoTime();
      float var3 = lastNanos == 0L ? 0.0F : (float)(var1 - lastNanos) / 1.0E9F;
      lastNanos = var1;
      y var4 = module();
      if (!var0) {
         topKnown = false;
      } else {
         a var5 = measured ? HEAD : null;
         RIG.update(var3, var4.enabled(), var5, camX + HEAD.cx, camY + HEAD.cy, camZ + HEAD.cz, var4.follow.floatValue(), var4.floats.enabled());
         if (var5 != null && RIG.visible() && fog != null) {
            h var6 = shown();
            LOOK.colour = colour();
            LOOK.glow = var4.glow.floatValue();
            float var7 = RIG.place(var5, var6, var4.size.floatValue(), var4.height.floatValue(), var4.floats.enabled(), FRAME, LOOK);
            float var8 = (float)Math.sqrt(FRAME.cx * FRAME.cx + FRAME.cy * FRAME.cy + FRAME.cz * FRAME.cz);
            var7 *= e.smooth(0.5F, 1.0F, var8);
            topY = camY
               + FRAME.cy
               + Math.abs(FRAME.uy) * (var6.above + 2.2F) * LOOK.size * FRAME.px
               + Math.sqrt(1.0F - Math.min(1.0F, FRAME.uy * FRAME.uy)) * 5.2F * LOOK.size * FRAME.px;
            topKnown = true;
            SHAPE.build(MESH, var6, FRAME, LOOK);
            VIEW.camX = VIEW.camY = VIEW.camZ = 0.0F;
            VIEW.centreX = FRAME.cx;
            VIEW.centreY = FRAME.cy;
            VIEW.centreZ = FRAME.cz;
            VIEW.fade = var7;
            VIEW.focal = projectionScale * class_310.method_1551().method_1522().field_1481 * 0.5F;
            RENDERER.drawWorld(MESH, VIEW, fog);
            if (devLog) {
               devLog = false;
               qo.LOGGER
                  .info(
                     "Halo: {} at {} {} {}, axis {} {} {}, px {} half width {}, {}",
                     new Object[]{var6.label, FRAME.cx, FRAME.cy, FRAME.cz, FRAME.ux, FRAME.uy, FRAME.uz, FRAME.px, HEAD.halfWidth, RENDERER.stats()}
                  );
            }
         } else {
            topKnown = false;
         }
      }
   }

   public static void liftName(Object var0, class_10055 var1) {
      if (var0 == class_310.method_1551().field_1724 && topKnown && var1.field_53338 != null && wears(var1)) {
         double var2 = var1.field_53326 + var1.field_53338.field_1351 + 0.3;
         double var4 = topY - var2;
         if (var4 > 0.0) {
            var1.field_53338 = var1.field_53338.method_1031(0.0, var4 * RIG.presence(), 0.0);
         }
      }
   }

   public static void previewAppear() {
      RIG.appear();
   }

   public static void previewShine() {
      RIG.flourish();
   }

   public static void previewShiver() {
      RIG.shiver();
   }

   static void chosen() {
      RIG.flourish();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "inventory":
            class_310 var4 = class_310.method_1551();
            if (var4.field_1724 != null) {
               var4.method_1507(new class_490(var4.field_1724));
            }
            break;
         case "design":
            devDesign = var1.length >= 2 && !var1[1].equals("off") ? h.byLabel(var1[1]) : null;
            break;
         case "appear":
            RIG.appear();
            break;
         case "shine":
            RIG.flourish();
            break;
         case "shiver":
            RIG.shiver();
            break;
         case "freeze":
            RIG.freeze(var1.length > 1 ? Float.parseFloat(var1[1]) : RIG.time());
            break;
         case "unfreeze":
            RIG.freeze(-1.0F);
            break;
         case "timing":
            v.timing(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         case "log":
            devLog = true;
            break;
         default:
            qo.LOGGER.info("Halo: unknown dev step {}", var0.toLowerCase(Locale.ROOT));
      }
   }
}
