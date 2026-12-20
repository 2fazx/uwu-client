package dev.uwuclient.o8;

import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1409;
import dev.uwuclient.o.a;
import dev.uwuclient.o.p;
import dev.uwuclient.o.q;
import dev.uwuclient.om.d;
import dev.uwuclient.om.l;
import java.util.Locale;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3928;
import net.minecraft.class_4184;
import net.minecraft.class_746;

public final class s {
   private static final float TOP = 8.0F;
   private static final float H = 26.0F;
   private static final float R = 13.0F;
   private static final float DIAL = 9.5F;
   private static final float MARGIN = 14.0F;
   private static final float TOP_BAND = 80.0F;
   private static final int MINT = -8523576;
   private static final int ROSE = -34122;
   private static final float ON_COURSE = 4.0F;
   private static float shown;
   private static float width = -1.0F;
   private static float top = -1.0F;
   private static float arrow = Float.NaN;
   private static float course;
   private static final double[] AT = new double[3];

   private s() {
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      t var1 = t.get();
      float var2 = var1.delta();
      d var3 = dev.uwuclient.eb.y.AUTO_ELYTRA;
      boolean var4 = y.active() && var3.compass.get() && visible(var0);
      shown = shown + ((var4 ? 1 : 0) - shown) * Math.min(1.0F, var2 * (var4 ? 9 : 7));
      if (shown < 0.004F) {
         shown = 0.0F;
         width = -1.0F;
         arrow = Float.NaN;
      } else {
         class_746 var5 = var0.field_1724;
         if (var5 != null && var0.field_1687 != null) {
            w var6 = var1.hudCanvas();
            float var7 = var6.width() / 2.0F;
            float var8 = top(var0, var7, Math.max(width, 160.0F) / 2.0F + 14.0F);
            top = top < 0.0F ? var8 : top + (var8 - top) * (1.0F - (float)Math.exp(-var2 * 10.0F));
            int var9 = B0.m32(0xFF000000 | var3.color.get());
            boolean var10 = y.here(var0.field_1687, AT);
            y.t var11 = y.destination();
            String var13 = "";
            String var14 = "";
            String var15 = null;
            int var16 = var9;
            float var17 = 0.0F;
            float var18 = 0.0F;
            double var19 = Double.NaN;
            String var12;
            if (var10 && var11 != null) {
               float var21 = B0.m102();
               double var22 = class_3532.method_16436(var21, var5.field_6014, var5.method_23317());
               double var24 = class_3532.method_16436(var21, var5.field_5969, var5.method_23321());
               double var26 = AT[0] - var22;
               double var28 = AT[2] - var24;
               var17 = (float)Math.sqrt(var26 * var26 + var28 * var28);
               class_4184 var30 = var0.field_1773.method_19418();
               float var31 = (float)Math.toDegrees(Math.atan2(-var26, var28));
               var18 = wrap(var31 - var30.method_19330());
               arrow = Float.isNaN(arrow) ? var18 : arrow + wrap(var18 - arrow) * Math.min(1.0F, var2 * 18.0F);
               boolean var32 = var17 <= var3.arrive.floatValue();
               if (!Double.isNaN(AT[1]) || !Float.isNaN(y.groundAt(var0.field_1687, AT[0], AT[2]))) {
                  var19 = y.baseY(var0.field_1687, AT, var5.method_23318()) - var5.method_23318();
               }

               if (var32) {
                  var12 = "You're here";
                  var15 = "map-pin-check";
                  var16 = B0.m32(-8523576);
               } else {
                  var12 = distance(var17);
                  double var33 = y.closing();
                  if (var33 > 1.5 && var17 / var33 < 21600.0) {
                     var13 = time(var17 / var33);
                  }
               }

               if (y.carried(var0.field_1687)) {
                  var14 = var11.world().equals("Overworld") ? "÷8" : "×8";
               }
            } else {
               var12 = var11 != null && var11.world().equals("The End") ? "The spot is in the End" : "Leave the End first";
               var15 = "circle-alert";
               var16 = B0.m32(-34122);
            }

            boolean var50 = var15 == null && Math.abs(var18) <= 4.0F;
            course = course + ((var50 ? 1 : 0) - course) * Math.min(1.0F, var2 * 8.0F);
            boolean var51 = var15 == null && !Double.isNaN(var19) && Math.abs(var19) >= 8.0;
            String var23 = var51 ? Long.toString(Math.round(Math.abs(var19))) : "";
            float var52 = var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var12, 9.2F);
            float var25 = var13.isEmpty() ? 0.0F : var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var13, 7.6F);
            float var53 = var51 ? 9.0F + var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var23, 7.6F) : 0.0F;
            B0.m35();
            float var27 = var14.isEmpty() ? 0.0F : var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var14, 7.2F) + 10.0F;
            B0.m36();
            l.b var54 = l.phase();
            boolean var29 = var54 != null || var5.method_6128();
            String var55 = var54 != null ? var54.label : "";
            int var56 = var29 ? l.rocketsLeft(var5) : -1;
            String var57 = var56 >= 0 ? Integer.toString(var56) : "";
            float var58 = var55.isEmpty() ? 0.0F : var6.textWidth(dev.uwuclient.er.o.y.MEDIUM, var55, 7.4F);
            B0.m35();
            float var34 = var57.isEmpty() ? 0.0F : var6.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var57, 7.2F);
            B0.m36();
            float var35 = !(var58 > 0.0F) && !(var34 > 0.0F) ? 0.0F : 18.0F + var58 + (var58 > 0.0F && var34 > 0.0F ? 6 : 0) + var34 + 7.0F;
            float var36 = 31.0F
               + var52
               + (var25 > 0.0F ? 9.0F + var25 : 0.0F)
               + (var53 > 0.0F ? 9.0F + var53 : 0.0F)
               + (var27 > 0.0F ? 8.0F + var27 : 0.0F)
               + (var35 > 0.0F ? 8.0F + var35 : 0.0F)
               + 12.0F;
            width = width < 0.0F ? var36 : width + (var36 - width) * Math.min(1.0F, var2 * 12.0F);
            float var37 = width;
            float var38 = var7 - var37 / 2.0F;
            float var39 = top;
            float var40 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.min(1.0F, shown));
            int var41 = v.lerp(var16, B0.m32(-8523576), course * 0.85F);
            var6.push();
            var6.scaleAround(0.88F + 0.12F * var40, var7, var39 + 13.0F);
            var6.pushAlpha(var40);
            var6.shadow(var38, var39, var37, 26.0F, 13.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1426063360);
            if (course > 0.01F) {
               var6.glow(var38, var39, var37, 26.0F, 13.0F, 14.0F, v.withAlpha(var41, 0.22F * course));
            }

            var6.glass(var38, var39, var37, 26.0F, 13.0F, dev.uwuclient.e7.w.GLASS_TINT);
            var6.roundRect(var38, var39, var37, 26.0F, 13.0F, v.withAlpha(var16, 0.08F));
            var6.roundRectOutlineGradient(var38, var39, var37, 26.0F, 13.0F, 1.0F, 90.0F, v.withAlpha(var41, 0.6F), v.withAlpha(var41, 0.18F));
            float var42 = var38 + 4.0F + 9.5F;
            float var43 = var39 + 13.0F;
            var6.circle(var42, var43, 9.5F, v.withAlpha(var41, 0.16F));
            var6.ring(var42, var43, 9.5F, 1.2F, v.withAlpha(var41, 0.35F + 0.5F * course));
            if (var15 != null) {
               var6.icon(var15, var42, var43 + 0.2F, 9.0F, v.lerp(var16, -1, 0.3F));
            } else {
               var6.circle(var42, var43 - 9.5F + 2.2F, 0.9F, v.withAlpha(-1, 0.5F));
               dart(var6, var42, var43, (float)Math.toRadians(arrow), v.lerp(var41, -1, 0.25F + 0.35F * course));
            }

            float var44 = var42 + 9.5F + 8.0F;
            var6.text(dev.uwuclient.er.o.y.SEMIBOLD, var12, var44, var43 + 0.3F, 9.2F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
            float var45 = var44 + var52;
            if (var25 > 0.0F) {
               var45 += 9.0F;
               var6.text(dev.uwuclient.er.o.y.MEDIUM, var13, var45, var43 + 0.3F, 7.6F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
               var45 += var25;
            }

            if (var53 > 0.0F) {
               var45 += 9.0F;
               var6.icon(var19 > 0.0 ? "move-up" : "move-down", var45 + 3.5F, var43 + 0.3F, 7.5F, v.lerp(var9, -1, 0.3F));
               var6.text(dev.uwuclient.er.o.y.MEDIUM, var23, var45 + 9.0F, var43 + 0.3F, 7.6F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
               var45 += var53;
            }

            if (var27 > 0.0F) {
               var45 += 8.0F;
               var6.roundRect(var45, var43 - 6.0F, var27, 12.0F, 6.0F, v.withAlpha(var9, 0.22F));
               B0.m35();
               var6.text(
                  dev.uwuclient.er.o.y.SEMIBOLD,
                  var14,
                  var45 + var27 / 2.0F,
                  var43 + 0.3F,
                  7.2F,
                  v.lerp(var9, -1, 0.55F),
                  dev.uwuclient.er.o.b.CENTER,
                  z.MIDDLE
               );
               B0.m36();
               var45 += var27;
            }

            if (var35 > 0.0F) {
               var45 += 8.0F;
               int var46 = var56 == 0 ? B0.m32(-34122) : var9;
               var6.roundRect(var45, var43 - 7.0F, var35, 14.0F, 7.0F, v.withAlpha(var46, 0.2F));
               String var47 = var54 != l.b.LAND && var54 != l.b.FLARE ? "rocket" : "plane-landing";
               var6.icon(var47, var45 + 5.0F + 4.5F, var43 + 0.2F, 8.0F, v.lerp(var46, -1, 0.45F));
               float var48 = var45 + 5.0F + 9.0F + 4.0F;
               if (var58 > 0.0F) {
                  var6.text(dev.uwuclient.er.o.y.MEDIUM, var55, var48, var43 + 0.3F, 7.4F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
                  var48 += var58 + (var34 > 0.0F ? 6 : 0);
               }

               if (var34 > 0.0F) {
                  B0.m35();
                  var6.text(dev.uwuclient.er.o.y.SEMIBOLD, var57, var48, var43 + 0.3F, 7.2F, v.lerp(var46, -1, 0.6F), dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
                  B0.m36();
               }
            }

            var6.popAlpha();
            var6.pop();
         }
      }
   }

   private static void dart(w var0, float var1, float var2, float var3, int var4) {
      var0.push();
      var0.translate(var1, var2);
      var0.rotate(var3);
      float var5 = -6.9F;
      float var6 = 6.3F;
      float var7 = 4.6F;
      float var8 = 2.09F;
      int var9 = v.lerp(var4, -16777216, 0.22F);
      var0.triangle(0.0F, var5, -var7, var6, 0.0F, var8, var4);
      var0.triangle(0.0F, var5, 0.0F, var8, var7, var6, var9);
      var0.pop();
   }

   static String distance(float var0) {
      return Math.round(var0) + " m";
   }

   private static String time(double var0) {
      if (var0 < 60.0) {
         return Math.max(1L, Math.round(var0)) + " s";
      } else {
         return var0 < 3600.0 ? Math.round(var0 / 60.0) + " min" : Math.round(var0 / 3600.0) + " h";
      }
   }

   private static float wrap(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 > 180.0F) {
         var1 -= 360.0F;
      } else if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   private static boolean visible(class_310 var0) {
      return !B0.m43()
         && var0.field_1687 != null
         && var0.field_1724 != null
         && !var0.field_1690.field_1842
         && !(var0.field_1755 instanceof class_3928)
         && !a.active();
   }

   private static float top(class_310 var0, float var1, float var2) {
      float var3 = 8.0F;
      if (var0.field_1705 != null && (!dev.uwuclient.eb.y.HUD_HIDER.enabled() || !dev.uwuclient.eb.y.HUD_HIDER.bossBars.enabled())) {
         int var4 = ((M1409)var0.field_1705.method_1740()).uwuclient$events().size();
         if (var4 > 0) {
            int var5 = var0.method_22683().method_4502();
            byte var6 = 12;
            int var7 = 0;

            for (int var8 = 0; var8 < var4; var8++) {
               var7 = var6 + 5;
               var6 += 19;
               if (var6 >= var5 / 3) {
                  break;
               }
            }

            var3 = Math.max(var3, t.get().hudFromGui(var7) + 6.0F);
         }
      }

      for (p var10 : q.elements()) {
         if (var10.onScreen() && var10.group() == null && var10 != q.target) {
            float var11 = var10.screenX();
            float var12 = var10.screenY();
            if (var12 < 80.0F && var11 < var1 + var2 && var11 + var10.screenWidth() > var1 - var2) {
               var3 = Math.max(var3, var12 + var10.screenHeight() + 6.0F);
            }
         }
      }

      if (dev.uwuclient.eb.y.GOLIATH_RTP.enabled() && dev.uwuclient.eb.y.GOLIATH_RTP.travelling()) {
         var3 += 32.0F;
      }

      return var3;
   }

   static String state() {
      return shown > 0.0F ? String.format(Locale.ROOT, "shown %.2f at %.1f, %.1f wide, arrow %.1f", shown, top, width, arrow) : null;
   }
}
