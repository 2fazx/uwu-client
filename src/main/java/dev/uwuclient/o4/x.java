package dev.uwuclient.o4;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.ex.s;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1409;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_310;
import net.minecraft.class_3928;

public final class x {
   private static final float TOP = 8.0F;
   private static final float H = 22.0F;
   private static final float R = 11.0F;
   private static final float LAST_WORD = 3.6F;
   private static final float MARGIN = 14.0F;
   private static final float TOP_BAND = 80.0F;
   private static final int MINT = -8523576;
   private static final int ROSE = -34122;
   private static final int LILAC = -3954945;
   private static float shown;
   private static float width = -1.0F;
   private static float top = -1.0F;
   private static float spin;

   private x() {
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      t var1 = t.get();
      float var2 = var1.delta();
      c var3 = y.GOLIATH_RTP;
      boolean var4 = var3.travelling();
      long var5 = System.currentTimeMillis() - var3.outcomeTime();
      boolean var7 = !var4 && var3.outcome() != null && var3.outcomeTime() > 0L && (float)var5 < 3600.0F;
      boolean var8 = (var4 || var7) && var3.pill.enabled() && visible(var0);
      shown = shown + ((var8 ? 1 : 0) - shown) * Math.min(1.0F, var2 * (var8 ? 9 : 7));
      if (shown < 0.004F) {
         shown = 0.0F;
         width = -1.0F;
      } else {
         spin += var2;
         w var9 = var1.hudCanvas();
         float var10 = var9.width() / 2.0F;
         float var11 = top(var0, var10, Math.max(width, 160.0F) / 2.0F + 14.0F);
         top = top < 0.0F ? var11 : top + (var11 - top) * (1.0F - (float)Math.exp(-var2 * 10.0F));
         boolean var16 = false;
         p var17 = var3.seek();
         int var12;
         String var13;
         String var15;
         String var29;
         if (var4 && var17 != null) {
            o.l var32 = var3.heading();
            var12 = var32 != null ? var32.color : -3954945;
            List var35 = var17.names();
            var13 = var35.size() == 1 ? B0.m50("Looking for " + (String)var35.getFirst()) : B0.m50("Looking for " + var35.size() + " players");
            long var38 = System.currentTimeMillis();
            Set var22 = var17.aimed(var38);

            var29 = switch (var3.phase()) {
               case HOLDING -> B0.m50("Hold still a moment");
               case BLOCKED -> B0.m50("Your chat is hidden");
               default -> var22.size() == 1
                  ? B0.m50("API: " + ((o.p)var22.iterator().next()).label())
                  : B0.m50(var17.looked(var38) + " of " + var17.size() + " looked at");
            };
            var15 = "search";
            var16 = true;
         } else if (var4) {
            o.l var18 = var3.heading();
            Set var19 = var3.targets();
            o.p var20 = var19.size() == 1 ? (o.p)var19.iterator().next() : null;
            var12 = var18 != null ? var18.color : (var20 != null ? var20.region().color : -3954945);
            var13 = var3.jumps() == 1 ? "1 /rtp" : var3.jumps() + " /rtp";

            var29 = switch (var3.phase()) {
               case HOLDING -> "Hold still a moment";
               case BLOCKED -> "Your chat is hidden";
               case SETTLING -> "Landed, looking around";
               default -> var18 != null ? "/rtp " + var18.rtp : "Getting ready";
            };
            var15 = "navigation";
            String var21 = var20 != null ? var20.label() : "one of " + var19.size() + " goliaths";
            var29 = B0.m50(var29 + "  ·  " + var21);
            var16 = true;
         } else {
            c.u var31 = var3.outcome();
            o.p var34 = var3.outcomeAt();
            switch (var31) {
               case LANDED:
                  var12 = -8523576;
                  var13 = var34 != null ? B0.m50("Landed on " + var34.label()) : B0.m50("Landed");
                  var29 = B0.m50("after " + var3.outcomeJumps() + " /rtp");
                  var15 = "map-pin-check";
                  break;
               case ALREADY:
                  var12 = -8523576;
                  var13 = var34 != null ? B0.m50("You're already on " + var34.label()) : B0.m50("You're already on it");
                  var29 = "";
                  var15 = "map-pin-check";
                  break;
               case FOUND:
                  var12 = -8523576;
                  p.h var37 = var3.found();
                  var13 = B0.m50("Found " + (var37 != null ? var37.name() : ""));
                  String var40 = var34 != null ? var34.label() : B0.m50("Off the map");
                  var29 = var3.outcomeJumps() > 0 ? var40 + "  ·  " + B0.m50("after " + var3.outcomeJumps() + " /rtp") : var40;
                  var15 = "user-check";
                  break;
               case GAVE_UP:
                  var12 = -34122;
                  var13 = B0.m50("Gave up after " + var3.outcomeJumps() + " /rtp");
                  var29 = "";
                  var15 = "circle-alert";
                  break;
               default:
                  var12 = -34122;
                  var13 = B0.m50(var3.outcomeNames().isEmpty() ? "Goliath RTP stopped" : "Search stopped");
                  var29 = var3.outcomeJumps() > 0 ? var3.outcomeJumps() + " /rtp" : "";
                  var15 = "x";
            }

            var16 = true;
         }

         var12 = B0.m32(var12);
         B0.m35();
         float var33 = var9.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var13, 8.6F);
         float var36 = var29.isEmpty() ? 0.0F : var9.textWidth(dev.uwuclient.er.o.y.MEDIUM, var29, 7.4F);
         B0.m36();
         float var39 = 29.0F + var33 + (var36 > 0.0F ? 9.0F + var36 : 0.0F) + 11.0F;
         width = width < 0.0F ? var39 : width + (var39 - width) * Math.min(1.0F, var2 * 12.0F);
         float var41 = width;
         float var42 = var10 - var41 / 2.0F;
         float var23 = top;
         float var24 = s.EMPHASIZED.apply(Math.min(1.0F, shown));
         var9.push();
         var9.scaleAround(0.88F + 0.12F * var24, var10, var23 + 11.0F);
         var9.pushAlpha(var24);
         var9.shadow(var42, var23, var41, 22.0F, 11.0F, 16.0F, 0.0F, 0.0F, 4.0F, 1426063360);
         var9.glass(var42, var23, var41, 22.0F, 11.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var9.roundRect(var42, var23, var41, 22.0F, 11.0F, v.withAlpha(var12, 0.08F));
         var9.roundRectOutlineGradient(var42, var23, var41, 22.0F, 11.0F, 1.0F, 90.0F, v.withAlpha(var12, 0.55F), v.withAlpha(var12, 0.18F));
         float var25 = var42 + 8.0F + 7.0F;
         float var26 = var23 + 11.0F;
         if (var4) {
            var9.ring(var25, var26, 6.2F, 1.4F, v.withAlpha(var12, 0.22F));
            c.y var27 = var3.phase();
            if (var27 == c.y.WAITING) {
               var9.arc(var25, var26, 6.2F, 1.4F, -90.0F, 360.0F * Math.max(0.04F, var3.waited()), var12);
            } else if (var27 == c.y.SETTLING) {
               var9.ring(var25, var26, 6.2F, 1.4F, var12);
            } else {
               var9.arc(var25, var26, 6.2F, 1.4F, spin * 320.0F % 360.0F, 90.0F, var12);
            }

            var9.icon(var15, var25, var26 + 0.2F, 6.6F, v.lerp(var12, -1, 0.35F));
         } else {
            var9.circle(var25, var26, 6.6F, v.withAlpha(var12, 0.2F));
            var9.icon(var15, var25, var26 + 0.2F, 7.2F, v.lerp(var12, -1, 0.3F));
         }

         float var43 = var42 + 8.0F + 14.0F + 7.0F;
         if (var16) {
            B0.m35();
         }

         var9.text(
            dev.uwuclient.er.o.y.SEMIBOLD, var13, var43, var26 + 0.3F, 8.6F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, dev.uwuclient.er.o.z.MIDDLE
         );
         if (var36 > 0.0F) {
            var9.text(
               dev.uwuclient.er.o.y.MEDIUM,
               var29,
               var43 + var33 + 9.0F,
               var26 + 0.3F,
               7.4F,
               dev.uwuclient.e7.w.TEXT_2,
               dev.uwuclient.er.o.b.LEFT,
               dev.uwuclient.er.o.z.MIDDLE
            );
         }

         if (var16) {
            B0.m36();
         }

         var9.popAlpha();
         var9.pop();
      }
   }

   private static boolean visible(class_310 var0) {
      return !B0.m43()
         && var0.field_1687 != null
         && var0.field_1724 != null
         && !var0.field_1690.field_1842
         && !(var0.field_1755 instanceof class_3928)
         && !dev.uwuclient.o.a.active()
         && !(var0.field_1755 instanceof e);
   }

   private static float top(class_310 var0, float var1, float var2) {
      float var3 = 8.0F;
      if (var0.field_1705 != null && (!y.HUD_HIDER.enabled() || !y.HUD_HIDER.bossBars.enabled())) {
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

      for (dev.uwuclient.o.p var10 : dev.uwuclient.o.q.elements()) {
         if (var10.onScreen() && var10.group() == null && var10 != dev.uwuclient.o.q.target) {
            float var11 = var10.screenX();
            float var12 = var10.screenY();
            if (var12 < 80.0F && var11 < var1 + var2 && var11 + var10.screenWidth() > var1 - var2) {
               var3 = Math.max(var3, var12 + var10.screenHeight() + 6.0F);
            }
         }
      }

      return var3;
   }

   static String state() {
      return shown > 0.0F ? String.format(Locale.ROOT, "pill shown %.2f at %.1f, %.1f wide", shown, top, width) : null;
   }
}
