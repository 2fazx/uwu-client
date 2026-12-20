package dev.uwuclient.q;

import dev.uwuclient.er.t;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2818;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_2902.class_2903;

public final class a {
   private static final float LIFT = 7.0F;
   private static final float TITLE_SIZE = 8.5F;
   private static final float INFO_SIZE = 7.0F;
   private static final float HEIGHT = 27.0F;
   private static final float RADIUS = 9.0F;
   private static final float BADGE = 19.0F;
   private static final float PAD = 8.0F;
   private static final float SHRINK = 0.35F;
   private static final float MARK_RANGE = 112.0F;
   private static final int MAX_MARKS = 600;
   private static final float[] screen = new float[2];
   private static final float[] foot = new float[2];

   private a() {
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      class_638 var1 = var0.field_1687;
      if (var1 != null && var0.field_1724 != null && !var0.field_1690.field_1842 && B0.m60()) {
         boolean var2 = false;

         for (x var4 : x.all()) {
            var2 |= var4.markers().length > 0 || var4.style().labels && (!var4.current.shape.isEmpty() || var4.target != null);
         }

         if (var2) {
            t var8 = t.get();
            var8.beginWorld();
            w var9 = var8.worldCanvas();
            class_243 var5 = var0.field_1773.method_19418().method_71156();

            for (x var7 : x.all()) {
               marks(var9, var7, var5);
               if (var7.style().labels) {
                  labels(var9, var1, var7, var0.field_1724.method_23317(), var0.field_1724.method_23321());
               }
            }

            var8.flushWorld();
         }
      }
   }

   private static void labels(w var0, class_638 var1, x var2, double var3, double var5) {
      x.e var7 = var2.current;
      x.e var8 = var2.target;
      float var9 = var8 == null ? 0.0F : g.ease(var2.morph);
      List<s.z> var10 = var7.shape.components();
      if (var8 == null) {
         for (s.z var23 : var10) {
            label(var0, var1, var2, var7.shape, var23, var23.anchorX(), var23.anchorZ(), 1.0F, var3, var5);
         }
      } else {
         List<s.z> var11 = var8.shape.components();
         boolean[] var12 = new boolean[var10.size()];

         for (s.z var14 : var11) {
            int var15 = -1;
            int var16 = 0;

            for (int var17 = 0; var17 < var10.size(); var17++) {
               int var18 = overlap((s.z)var10.get(var17), var14);
               if (var18 > var16) {
                  var16 = var18;
                  var15 = var17;
               }
            }

            if (var15 >= 0) {
               var12[var15] = true;
               s.z var26 = (s.z)var10.get(var15);
               double var27 = var26.anchorX() + (var14.anchorX() - var26.anchorX()) * var9;
               double var20 = var26.anchorZ() + (var14.anchorZ() - var26.anchorZ()) * var9;
               label(var0, var1, var2, var8.shape, var14, var27, var20, 1.0F, var3, var5);
            } else {
               label(var0, var1, var2, var8.shape, var14, var14.anchorX(), var14.anchorZ(), var9, var3, var5);
            }
         }

         for (int var24 = 0; var24 < var10.size(); var24++) {
            if (!var12[var24]) {
               s.z var25 = (s.z)var10.get(var24);
               label(var0, var1, var2, var7.shape, var25, var25.anchorX(), var25.anchorZ(), 1.0F - var9, var3, var5);
            }
         }
      }
   }

   private static int overlap(s.z var0, s.z var1) {
      int var2 = Math.min(var0.maxChunkX(), var1.maxChunkX()) - Math.max(var0.minChunkX(), var1.minChunkX()) + 1;
      int var3 = Math.min(var0.maxChunkZ(), var1.maxChunkZ()) - Math.max(var0.minChunkZ(), var1.minChunkZ()) + 1;
      return var2 > 0 && var3 > 0 ? var2 * var3 : 0;
   }

   private static void label(w var0, class_638 var1, x var2, s var3, s.z var4, double var5, double var7, float var9, double var10, double var12) {
      if (!(var9 <= 0.01F)) {
         float var14 = ground(var1, var5, var7, var2);
         if (B0.m62(var5, var14 + 7.0F, var7, var0.width(), var0.height(), screen)) {
            float var15 = screen[0];
            float var16 = screen[1];
            if (!(var15 < -120.0F) && !(var15 > var0.width() + 120.0F) && !(var16 < -60.0F) && !(var16 > var0.height() + 120.0F)) {
               boolean var17 = var3.distance(var10, var12) < 0.0F && contains(var4, var10, var12);
               double var18 = var17 ? 0.0 : distanceTo(var4, var10, var12);
               double var20 = Math.hypot(var5 - var10, var7 - var12);
               var9 *= (float)Math.clamp((var20 - 6.0) / 10.0, 0.18, 1.0);
               float var22 = B0.m70(var5, var14 + 7.0F, var7);
               float var23 = B0.m71(var22, B0.m69(), 0.35F);
               b var24 = var2.style();
               String var25 = var4.rectangular() ? var4.widthChunks() + " × " + var4.depthChunks() + " chunks" : var4.chunks() + " chunks";
               String var26 = var17 ? var25 + " · inside" : var25 + " · " + Math.round(var18) + " m";
               var0.push();
               var0.translate(var15, var16);
               var0.scale(var23);
               var0.pushAlpha(var9);
               if (B0.m62(var5, var14, var7, var0.width(), var0.height(), foot)) {
                  float var27 = (foot[0] - var15) / var23;
                  float var28 = (foot[1] - var16) / var23;
                  float var29 = (float)Math.hypot(var27, var28);
                  if (var28 > 2.0F && var29 < 260.0F) {
                     var0.line(0.0F, 0.0F, var27, var28, 1.2F, v.withAlpha(0xFF000000 | var24.first, 0.85F), v.withAlpha(0xFF000000 | var24.second, 0.0F));
                     var0.glowCircle(var27, var28, 3.0F, 6.0F, v.withAlpha(0xFF000000 | var24.second, 0.55F));
                     var0.circle(var27, var28, 2.4F, 0xFF000000 | var24.second);
                     var0.circle(var27, var28, 1.0F, -1);
                  }
               }

               pill(var0, var24, var26);
               var0.popAlpha();
               var0.pop();
            }
         }
      }
   }

   private static void pill(w var0, b var1, String var2) {
      float var3 = var0.textWidth(y.SEMIBOLD, var1.title, 8.5F);
      float var4 = var0.textWidth(y.MEDIUM, var2, 7.0F);
      float var5 = 29.0F;
      float var6 = var5 + Math.max(var3, var4) + 8.0F;
      float var7 = 27.0F;
      var0.push();
      var0.translate(-var6 / 2.0F, -var7 - 3.0F);
      var0.shadow(0.0F, 0.0F, var6, var7, 9.0F, 10.0F, 0.0F, 0.0F, 2.0F, v.withAlpha(-16777216, 0.3F));
      var0.glass(0.0F, 0.0F, var6, var7, 9.0F, v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
      var0.roundRectCorners(0.0F, 0.0F, var6, var7, 9.0F, 352321535, 184549375, 16777215, 16777215);
      var0.roundRectOutlineGradient(0.0F, 0.0F, var6, var7, 9.0F, 1.0F, 90.0F, v.withAlpha(0xFF000000 | var1.first, 0.42F), 218103807);
      float var8 = (var7 - 19.0F) / 2.0F;
      var0.glow(var8, var8, 19.0F, 19.0F, 9.5F, 8.0F, v.withAlpha(0xFF000000 | var1.second, 0.35F));
      var0.roundRectGradient(var8, var8, 19.0F, 19.0F, 9.5F, 135.0F, 0xFF000000 | var1.first, 0xFF000000 | var1.second);
      var0.icon(var1.icon, var8 + 9.5F, var8 + 9.5F, 10.64F, -1);
      var0.text(y.SEMIBOLD, var1.title, var5, 9.5F, 8.5F, dev.uwuclient.e7.w.TEXT, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
      var0.text(y.MEDIUM, var2, var5, 18.5F, 7.0F, dev.uwuclient.e7.w.TEXT_2, dev.uwuclient.er.o.b.LEFT, z.MIDDLE);
      var0.pop();
   }

   private static float ground(class_638 var0, double var1, double var3, x var5) {
      if (var5.style().mode == b.d.FLAT) {
         return g.flatHeight(var0, var5.style());
      } else {
         int var6 = (int)Math.floor(var1);
         int var7 = (int)Math.floor(var3);
         class_2818 var8 = var0.method_2935().method_12126(var6 >> 4, var7 >> 4, false);
         if (var8 != null && !var8.method_12223()) {
            return var8.method_12005(class_2903.field_13203, var6 & 15, var7 & 15) + 1;
         } else {
            float var9 = var5.current.plate;
            return Float.isNaN(var9) ? var0.method_8615() : var9;
         }
      }
   }

   private static boolean contains(s.z var0, double var1, double var3) {
      int var5 = (int)Math.floor(var1) >> 4;
      int var6 = (int)Math.floor(var3) >> 4;
      return var5 >= var0.minChunkX() && var5 <= var0.maxChunkX() && var6 >= var0.minChunkZ() && var6 <= var0.maxChunkZ();
   }

   private static double distanceTo(s.z var0, double var1, double var3) {
      double var5 = var0.minChunkX() * 16.0;
      double var7 = (var0.maxChunkX() + 1) * 16.0;
      double var9 = var0.minChunkZ() * 16.0;
      double var11 = (var0.maxChunkZ() + 1) * 16.0;
      double var13 = Math.max(Math.max(var5 - var1, var1 - var7), 0.0);
      double var15 = Math.max(Math.max(var9 - var3, var3 - var11), 0.0);
      return Math.hypot(var13, var15);
   }

   private static void marks(w var0, x var1, class_243 var2) {
      long[] var3 = var1.markers();
      if (var3.length != 0) {
         b var4 = var1.style();
         int var5 = 0;

         for (long var9 : var3) {
            if (var5 >= 600) {
               break;
            }

            double var11 = class_2338.method_10061(var9) + 0.5;
            double var13 = class_2338.method_10071(var9) + 0.5;
            double var15 = class_2338.method_10083(var9) + 0.5;
            double var17 = var11 - var2.field_1352;
            double var19 = var13 - var2.field_1351;
            double var21 = var15 - var2.field_1350;
            double var23 = Math.sqrt(var17 * var17 + var19 * var19 + var21 * var21);
            if (!(var23 > 112.0) && B0.m62(var11, var13, var15, var0.width(), var0.height(), screen)) {
               var5++;
               float var25 = (float)Math.clamp((112.0 - var23) / 24.0, 0.0, 1.0);
               float var26 = (float)Math.clamp(36.0 / Math.max(var23, 1.0), 1.3, 4.2);
               var0.glowCircle(screen[0], screen[1], var26 * 1.2F, var26 * 3.0F, v.withAlpha(0xFF000000 | var4.second, 0.45F * var25));
               var0.circle(screen[0], screen[1], var26, v.withAlpha(0xFF000000 | var4.first, 0.95F * var25));
               var0.circle(screen[0], screen[1], var26 * 0.45F, v.withAlpha(-1, var25));
            }
         }
      }
   }
}