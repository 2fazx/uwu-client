package dev.uwuclient.packages.client.qs;

import dev.uwuclient.er.o.b;
import dev.uwuclient.qs.q;
import dev.uwuclient.qs.t;
import net.minecraft.class_1074;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

public final class k {
   private static final float HEIGHT = 20.0F;
   private static final float RADIUS = 7.0F;
   private static final float INSET = 3.5F;
   private static final float CAP = 13.0F;
   private static final float GAP = 6.0F;
   private static final float PAD = 8.0F;
   private static final float KEY_SIZE = 8.5F;
   private static final float LABEL_SIZE = 10.0F;
   private static final float LEADER = 14.0F;
   private static final float OPACITY = 0.62F;
   private static final Matrix4f viewProjection = new Matrix4f();
   private static final Vector4f clip = new Vector4f();
   private static final dev.uwuclient.ex.z presence = dev.uwuclient.ex.z.smooth(0.0F);
   private static final dev.uwuclient.ex.z readiness = dev.uwuclient.ex.z.smooth(0.0F);
   private static class_243 camera = class_243.field_1353;
   private static class_638 frameLevel;
   private static boolean framed;
   private static boolean shown;

   private k() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      framed = true;
      frameLevel = class_310.method_1551().field_1687;
      camera = var0.method_71156();
      viewProjection.set(var2).mul(var1);
   }

   public static void reset() {
      presence.snap(0.0F);
      readiness.snap(0.0F);
      shown = false;
      framed = false;
      frameLevel = null;
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      q var1 = dev.uwuclient.eb.y.MOUNTS;
      boolean var2 = framed;
      framed = false;
      if (var2
         && frameLevel == var0.field_1687
         && xk.available(var0)
         && var1.hud.enabled()
         && xk.visible()
         && !xk.mounted()
         && var1.boardKey.key() != -1
         && !var0.field_1690.field_1842
         && var0.field_1755 == null
         && var0.method_18506() == null) {
         float var3 = n.partialTick();
         class_243 var4 = xk.renderPosition(var3);
         double var5 = var0.field_1724.method_73189().method_1022(var4);
         if (!(var5 > 7.0) && !(xk.boarding(var3) > 0.05F)) {
            double var7 = Math.toRadians(xk.yaw(var3));
            double var9 = Math.cos(var7);
            double var11 = Math.sin(var7);
            class_243 var13 = camera.method_1020(var4);
            float var14 = var9 * var13.field_1352 + var11 * var13.field_1350 < 0.0 ? -1.0F : 1.0F;
            t.r var15 = xk.spec();
            float var16 = var15.height() * 0.62F;
            float var17 = var15.bike() ? 0.36F : var15.halfWidth() * 0.94F;
            class_243 var18 = n.worldPoint(var14 * var17, var16, 0.0F, var3);
            if (clearView(var0, var18) && clearView(var0, var4.method_1031(0.0, 0.7, 0.0))) {
               dev.uwuclient.er.w var19 = dev.uwuclient.er.t.get().hudCanvas();
               if (!project(var18)) {
                  hide();
               } else {
                  float var20 = (clip.x / clip.w * 0.5F + 0.5F) * var19.width();
                  float var21 = (0.5F - clip.y / clip.w * 0.5F) * var19.height();
                  if (!project(var4.method_1031(0.0, var16, 0.0))) {
                     hide();
                  } else {
                     float var22 = (clip.x / clip.w * 0.5F + 0.5F) * var19.width();
                     float var23 = var20 >= var22 ? 1.0F : -1.0F;
                     float var24 = dev.uwuclient.er.t.get().delta();
                     boolean var25 = xk.canEnter();
                     if (!shown) {
                        readiness.snap(var25 ? 1.0F : 0.0F);
                        shown = true;
                     }

                     float var26 = Math.clamp(readiness.target(var25 ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var24)), 0.0F, 1.0F);
                     String var27 = xk.boardKeyName();
                     String var28 = class_1074.method_4662("uwuclient.mount.board", new Object[0]);
                     String var29 = class_1074.method_4662("uwuclient.mount.approach", new Object[0]);
                     float var30 = Math.clamp(var19.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var27, 8.5F) + 8.0F, 13.0F, 72.0F);
                     float var31 = var19.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var28, 10.0F);
                     float var32 = var19.textWidth(dev.uwuclient.er.o.y.MEDIUM, var29, 10.0F);
                     float var33 = 3.5F + var30 + 6.0F + var31 + (var32 - var31) * (1.0F - var26) + 8.0F;
                     float var34 = 8.0F;
                     float var35 = var23 > 0.0F ? var20 + 14.0F : var20 - 14.0F - var33;
                     if (var35 < var34 || var35 + var33 > var19.width() - var34) {
                        var23 = -var23;
                        var35 = var23 > 0.0F ? var20 + 14.0F : var20 - 14.0F - var33;
                     }

                     if (!(var20 < var34)
                        && !(var20 > var19.width() - var34)
                        && !(var35 < var34)
                        && !(var35 + var33 > var19.width() - var34)
                        && !(var21 < 20.0F + var34)
                        && !(var21 > var19.height() - 20.0F - var34)) {
                        float var36 = Math.clamp(presence.target(1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var24)), 0.0F, 1.0F);
                        float var37 = (float)Math.clamp((7.0 - var5) / 1.2, 0.0, 1.0);
                        float var38 = var36 * var37;
                        if (!(var38 <= 0.005F)) {
                           float var39 = dev.uwuclient.er.t.get().time();
                           float var40 = 0.5F + 0.5F * (float)Math.sin(var39 * 2.4F);
                           var19.push();
                           var19.pushAlpha(var38);
                           leader(var19, var20, var21, var23, var26);
                           float var41 = var23 > 0.0F ? var35 : var35 + var33;
                           var19.scaleAround(0.92F + 0.08F * var36, var41, var21);
                           var19.translate(var35, var21 - 10.0F);
                           panel(var19, var33);
                           keyCap(var19, var27, var30, var26, var40);
                           float var42 = 3.5F + var30 + 6.0F;
                           var19.pushClip(var42 - 1.0F, 0.0F, var33 - var42 - 2.0F, 20.0F);
                           if (var26 > 0.01F) {
                              var19.pushAlpha(var26);
                              var19.text(
                                 dev.uwuclient.er.o.y.SEMIBOLD, var28, var42, 10.0F, 10.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
                              );
                              var19.popAlpha();
                           }

                           if (var26 < 0.99F) {
                              var19.pushAlpha(1.0F - var26);
                              var19.text(
                                 dev.uwuclient.er.o.y.MEDIUM, var29, var42, 10.0F, 10.0F, dev.uwuclient.e7.w.TEXT_2, b.LEFT, dev.uwuclient.er.o.z.MIDDLE
                              );
                              var19.popAlpha();
                           }

                           var19.popClip();
                           var19.popAlpha();
                           var19.pop();
                        }
                     } else {
                        hide();
                     }
                  }
               }
            } else {
               hide();
            }
         } else {
            hide();
         }
      } else {
         hide();
      }
   }

   private static void hide() {
      presence.snap(0.0F);
      shown = false;
   }

   private static void leader(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4) {
      var0.softCircle(var1, var2, 2.2F, 3.0F, 1493172224);
      if (var4 > 0.01F) {
         var0.glowCircle(var1, var2, 2.0F, 6.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.32F * var4));
      }

      var0.circle(var1, var2, 1.7F, dev.uwuclient.er.v.lerp(-637534209, dev.uwuclient.packages.client.e7.x.tint(-1849089), var4));
      var0.line(var1 + var3 * 4.0F, var2, var1 + var3 * 13.0F, var2, 1.0F, 1090519039, 536870911);
   }

   private static void panel(dev.uwuclient.er.w var0, float var1) {
      var0.shadow(0.0F, 0.0F, var1, 20.0F, 7.0F, 10.0F, 0.0F, 0.0F, 2.0F, dev.uwuclient.er.v.withAlpha(-16777216, 0.1364F));
      if (dev.uwuclient.eb.y.HUD.glass.enabled()) {
         var0.glass(
            0.0F, 0.0F, var1, 20.0F, 7.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(-16119788), 0.55F), 0.62F, 1.15F, 0.012F
         );
      } else {
         var0.roundRect(0.0F, 0.0F, var1, 20.0F, 7.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.tint(-16053995), 0.4836F));
      }

      var0.roundRectCorners(
         0.0F, 0.0F, var1, 20.0F, 7.0F, dev.uwuclient.er.v.fade(352321535, 0.62F), dev.uwuclient.er.v.fade(184549375, 0.62F), 16777215, 16777215
      );
      var0.roundRectOutlineGradient(
         0.0F, 0.0F, var1, 20.0F, 7.0F, 1.0F, 90.0F, dev.uwuclient.er.v.fade(654311423, 0.62F), dev.uwuclient.er.v.fade(150994943, 0.62F)
      );
   }

   private static void keyCap(dev.uwuclient.er.w var0, String var1, float var2, float var3, float var4) {
      float var5 = 3.5F;
      var0.roundRectBordered(3.5F, 3.5F, var2, 13.0F, var5, 318767103, 1.0F, 486539263);
      if (var3 > 0.01F) {
         var0.glow(3.5F, 3.5F, var2, 13.0F, var5, 9.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, (0.2F + 0.12F * var4) * var3));
         var0.pushAlpha(var3);
         var0.roundRectGradient(3.5F, 3.5F, var2, 13.0F, var5, 135.0F, dev.uwuclient.e7.w.INDIGO, dev.uwuclient.e7.w.MAGENTA);
         var0.roundRectCorners(3.5F, 3.5F, var2, 13.0F, var5, 872415231, 352321535, 16777215, 16777215);
         var0.popAlpha();
      }

      var0.textEllipsized(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var1,
         3.5F + var2 / 2.0F,
         10.0F,
         8.5F,
         var2 - 6.0F,
         dev.uwuclient.er.v.lerp(dev.uwuclient.e7.w.TEXT_2, -1, var3),
         b.CENTER,
         dev.uwuclient.er.o.z.MIDDLE
      );
   }

   private static boolean project(class_243 var0) {
      clip.set((float)(var0.field_1352 - camera.field_1352), (float)(var0.field_1351 - camera.field_1351), (float)(var0.field_1350 - camera.field_1350), 1.0F);
      viewProjection.transform(clip);
      return Float.isFinite(clip.w) && clip.w > 0.05F && clip.z >= -clip.w && clip.z <= clip.w;
   }

   private static boolean clearView(class_310 var0, class_243 var1) {
      return var0.field_1687.method_17742(new class_3959(camera, var1, class_3960.field_23142, class_242.field_1348, class_3726.method_16194())).method_17783()
         == class_240.field_1333;
   }

}
