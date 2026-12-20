package dev.uwuclient.ol;

import dev.uwuclient.er.t;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_243;
import net.minecraft.class_310;

public final class x {
   private static final float TITLE = 8.0F;
   private static final float INFO = 6.75F;
   private static final float HEIGHT = 23.0F;
   private static final float RADIUS = 8.0F;
   private static final float BADGE = 15.0F;
   private static final float PAD = 7.5F;
   private static final float SHRINK = 0.14F;
   private static final float LOOK = 0.15F;
   private static final float AWAY = 0.27F;
   private static final int BIG = 5;
   private static final List<x.p> LABELS = new ArrayList<>();
   private static final List<float[]> PLACED = new ArrayList<>();
   private static final float[] screen = new float[2];
   private static long last;

   private x() {
   }

   static void forget() {
      LABELS.clear();
   }

   public static void render() {
      b var0 = dev.uwuclient.eb.y.CAVE_ANALYZER;
      class_310 var1 = class_310.method_1551();
      if (var0.enabled() && !var0.labels.is("Off") && var1.field_1687 != null && var1.field_1724 != null && !var1.field_1690.field_1842 && B0.m60()) {
         gather(var0, var1.field_1724.method_73189());
         if (!LABELS.isEmpty()) {
            long var2 = System.nanoTime();
            float var4 = Math.min(0.1F, (float)(var2 - last) / 1.0E9F);
            last = var2;
            t var5 = t.get();
            var5.beginWorld();
            draw(var5.worldCanvas(), var0, var4);
            var5.flushWorld();
         }
      }
   }

   private static void gather(b var0, class_243 var1) {
      for (x.p var3 : LABELS) {
         var3.seen = false;
         var3.leads = false;
      }

      double var16 = var0.range.intValue() * 16.0 + 8.0;
      x.p var4 = null;
      double var5 = Double.MAX_VALUE;
      int var7 = var0.smallest.intValue();

      for (m.b var9 : l.caves()) {
         boolean var10 = var9.rating() >= 5 && var0.nearest.enabled();
         if ((var9.rating() >= var7 || var10) && !(var9.y() > var0.below.intValue() + 8) && !(var9.y() < var0.above.intValue() - 8)) {
            double var11 = Math.hypot(var9.x() - var1.field_1352, var9.z() - var1.field_1350);
            if (!(var11 > var16)) {
               x.p var13 = label(0, var9.x(), var9.y(), var9.z(), 20.0);
               var13.title = name(var9.rating());
               var13.badge = Integer.toString(var9.rating());
               var13.color = 0xFF000000 | B0.m32(shade(var9.rating()));
               var13.info = String.format(Locale.ROOT, "%d × %d, %d high", var9.width(), var9.depth(), var9.height());
               double var14 = Math.sqrt(var11 * var11 + (var9.y() - var1.field_1351) * (var9.y() - var1.field_1351));
               if (var10 && var14 < var5 && var14 > 12.0) {
                  var5 = var14;
                  var4 = var13;
               }
            }
         }
      }

      if (var4 != null) {
         var4.leads = true;
      }

      int var17 = 0xFF000000 | var0.dug.get();

      for (a.r var20 : l.tunnels()) {
         double[] var22 = l.near(var20, var1);
         if (var22 != null && !(Math.hypot(var22[0] - var1.field_1352, var22[2] - var1.field_1350) > var16)) {
            x.p var12 = label(1, var20.middle(var20.x()), var20.middle(var20.y()), var20.middle(var20.z()), 10.0);
            var12.sx = (float)var22[0];
            var12.x = var22[0];
            var12.y = var22[1];
            var12.z = var22[2];
            var12.title = var20.drill() ? "Drill tunnel" : "Narrow tunnel";
            var12.badge = "";
            var12.color = var17;
            String var24 = l.kind(var20).toLowerCase(Locale.ROOT);
            var12.info = String.format(Locale.ROOT, "%d blocks, %s", Math.round(var20.length()), var24);
         }
      }

      for (f.m var21 : l.rooms()) {
         if (!(Math.hypot(var21.x() - var1.field_1352, var21.z() - var1.field_1350) > var16)) {
            x.p var23 = label(2, var21.x(), var21.y(), var21.z(), 8.0);
            var23.title = "Dug room";
            var23.badge = "";
            var23.color = var17;
            var23.info = String.format(Locale.ROOT, "%d × %d, %d high", var21.width(), var21.depth(), var21.height());
         }
      }
   }

   private static x.p label(int var0, double var1, double var3, double var5, double var7) {
      x.p var9 = null;
      double var10 = var7 * var7;

      for (x.p var13 : LABELS) {
         if (var13.kind == var0 && !var13.seen) {
            double var14 = var13.x - var1;
            double var16 = var13.y - var3;
            double var18 = var13.z - var5;
            double var20 = var14 * var14 + var16 * var16 + var18 * var18;
            if (var20 < var10) {
               var10 = var20;
               var9 = var13;
            }
         }
      }

      if (var9 == null) {
         var9 = new x.p();
         var9.kind = var0;
         LABELS.add(var9);
      }

      var9.seen = true;
      var9.x = var1;
      var9.y = var3;
      var9.z = var5;
      return var9;
   }

   private static String name(int var0) {
      return switch (var0) {
         case 3 -> "Cave";
         case 4 -> "Roomy cave";
         case 5 -> "Big cave";
         case 6 -> "Huge cave";
         case 7 -> "Giant cave";
         default -> "Small cave";
      };
   }

   private static int shade(int var0) {
      return switch (var0) {
         case 4 -> -5666062;
         case 5 -> -4218625;
         case 6 -> -2966785;
         case 7 -> -1780481;
         default -> -7046948;
      };
   }

   private static void draw(w var0, b var1, float var2) {
      float var3 = var0.width();
      float var4 = var0.height();
      boolean var5 = var1.labels.is("Always");
      Iterator var6 = LABELS.iterator();

      while (var6.hasNext()) {
         x.p var7 = (x.p)var6.next();
         var7.away = B0.m70(var7.x, var7.y, var7.z);
         boolean var8 = B0.m62(var7.x, var7.y, var7.z, var3, var4, screen);
         var7.sx = var8 ? screen[0] : -1000.0F;
         var7.sy = var8 ? screen[1] : -1000.0F;
         var7.off = var8 ? (float)Math.hypot(var7.sx - var3 / 2.0F, var7.sy - var4 / 2.0F) / var4 : 9.0F;
         boolean var9 = var7.sx > -40.0F && var7.sx < var3 + 40.0F && var7.sy > -10.0F && var7.sy < var4 + 30.0F;
         float var10 = Math.clamp((var7.away - 5.0F) / 6.0F, 0.0F, 1.0F);
         float var11 = 1.0F - smooth(0.15F, 0.27F, var7.off);
         var7.want = var7.seen && var9 ? var10 * (var5 ? 1.0F : (var7.leads ? Math.max(0.72F, var11) : var11)) : 0.0F;
         if (!var7.seen && var7.alpha <= 0.01F) {
            var6.remove();
         }
      }

      LABELS.sort((var1x, var2x) -> Float.compare(order(var1x, var5), order(var2x, var5)));
      PLACED.clear();
      int var18 = var1.most.intValue();

      for (x.p var20 : LABELS) {
         float var21 = B0.m71(var20.away, B0.m69(), 0.14F) * 1.06F;
         boolean var22 = var20.want > 0.01F && var18 > 0;
         boolean var12 = false;
         float var13 = 0.0F;
         if (var22 || var20.alpha > 0.01F) {
            var13 = width(var0, var20) * var21;
            float var14 = 31.0F * var21;
            float[] var15 = new float[]{var20.sx - var13 / 2.0F - 3.0F, var20.sy - var14 - 2.0F, var20.sx + var13 / 2.0F + 3.0F, var20.sy + 3.0F};

            for (float[] var17 : PLACED) {
               var12 |= var15[0] <= var17[2] && var15[2] >= var17[0] && var15[1] <= var17[3] && var15[3] >= var17[1];
            }

            var22 &= !var12;
            if (var22) {
               PLACED.add(var15);
               var18--;
            }
         }

         float var24 = var22 ? var20.want : 0.0F;
         var20.alpha = var20.alpha + (var24 - var20.alpha) * (1.0F - (float)Math.exp(-var2 * (var24 > var20.alpha ? 9.0F : (var12 ? 22.0F : 7.0F))));
         if (!(var20.sx < -900.0F)) {
            float var25 = var20.seen && var20.off < 2.0F && var20.away > 6.0F ? 1.0F - var20.alpha : 0.0F;
            if (var25 > 0.02F) {
               int var26 = dev.uwuclient.er.v.withAlpha(var20.color, 0.6F * var25);
               var0.glowCircle(var20.sx, var20.sy, 1.4F, 4.0F, dev.uwuclient.er.v.withAlpha(var20.color, 0.3F * var25));
               var0.circle(var20.sx, var20.sy, 1.4F, var26);
            }

            if (var20.alpha > 0.02F) {
               var0.push();
               var0.translate(var20.sx, var20.sy);
               var0.scale(var21);
               var0.pushAlpha(var20.alpha);
               pill(var0, var20);
               var0.popAlpha();
               var0.pop();
            }
         }
      }
   }

   private static float order(x.p var0, boolean var1) {
      return var0.want <= 0.01F ? 1000000.0F : (var1 ? var0.away + var0.off * 120.0F : (var0.off < 0.27F ? var0.off : (var0.leads ? 1.0F : 2.0F + var0.off)));
   }

   private static String away(x.p var0) {
      return Math.round(var0.away) + " m";
   }

   private static float textX() {
      return 24.5F;
   }

   private static float width(w var0, x.p var1) {
      float var2 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var1.title, 8.0F) + 6.0F + var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, away(var1), 6.75F);
      return textX() + Math.max(var2, var0.textWidth(dev.uwuclient.er.o.y.MEDIUM, var1.info, 6.75F)) + 7.5F;
   }

   private static void pill(w var0, x.p var1) {
      float var2 = width(var0, var1);
      float var3 = 23.0F;
      float var4 = (var3 - 15.0F) / 2.0F;
      var0.line(0.0F, -7.0F, 0.0F, -1.0F, 1.0F, dev.uwuclient.er.v.withAlpha(var1.color, 0.65F), dev.uwuclient.er.v.withAlpha(var1.color, 0.1F));
      var0.circle(0.0F, 0.0F, 1.5F, dev.uwuclient.er.v.withAlpha(var1.color, 0.9F));
      var0.push();
      var0.translate(-var2 / 2.0F, -var3 - 7.0F);
      var0.glass(0.0F, 0.0F, var2, var3, 8.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-16119788), 0.6F), 1.0F, 1.15F, 0.012F);
      var0.roundRectCorners(0.0F, 0.0F, var2, var3, 8.0F, 352321535, 184549375, 16777215, 16777215);
      var0.roundRectOutlineGradient(0.0F, 0.0F, var2, var3, 8.0F, 1.0F, 90.0F, dev.uwuclient.er.v.withAlpha(var1.color, 0.3F), 184549375);
      float var5 = var4 + 7.5F;
      var0.circle(var5, var5, 7.5F, dev.uwuclient.er.v.withAlpha(var1.color, 0.2F));
      if (var1.kind == 0) {
         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var1.badge, var5, var5, 9.0F, var1.color, dev.uwuclient.er.o.b.CENTER, z.MIDDLE);
      } else {
         var0.icon(var1.kind == 1 ? "pickaxe" : "box", var5, var5, 9.0F, var1.color);
      }

      float var6 = textX();
      float var7 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var1.title, 8.0F);
      var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var1.title, var6, 8.2F, 8.0F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
      var0.text(
         dev.uwuclient.er.o.y.MEDIUM,
         away(var1),
         var6 + var7 + 6.0F,
         8.2F,
         6.75F,
         dev.uwuclient.er.v.withAlpha(var1.color, 0.95F),
         dev.uwuclient.er.o.b.LEFT,
         z.MIDDLE
      );
      var0.text(dev.uwuclient.er.o.y.MEDIUM, var1.info, var6, 16.4F, 6.75F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
      var0.pop();
   }

   private static float smooth(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static final class p {
      int kind;
      double x;
      double y;
      double z;
      String title = "";
      String info = "";
      String badge = "";
      int color;
      float alpha;
      boolean seen;
      boolean leads;
      float sx;
      float sy;
      float away;
      float off;
      float want;
   }
}
