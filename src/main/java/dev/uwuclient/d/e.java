package dev.uwuclient.d;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.v;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.z;
import dev.uwuclient.ex.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_746;

public final class e {
   private static final float LIFE = 0.72F;
   private static final float SPREAD = 0.09F;
   private static final float HOLD = 0.26F;
   private static final float BURST = 0.42F;
   private static final float SHARDS_LIFE = 0.56F;
   private static final float READY = 0.9F;
   private static final float RADIUS = 0.42F;
   private static final float MIN_PX = 10.0F;
   private static final float MAX_PX = 64.0F;
   private static final float AHEAD = 0.42F;
   private static final float SIDE = 0.14F;
   private static final float UP = 0.98F;
   private static final float UP_CROUCHING = 0.72F;
   private static final int MOST = 4;
   private static final double RANGE = 48.0;
   private static final float H = 16.0F;
   private static final float R = 6.0F;
   private static final float PAD = 3.5F;
   private static final float RING = 5.2F;
   private static final float TEXT = 8.0F;
   private static final float GAP = 6.0F;
   private static final float MARGIN = 8.0F;
   private static final float SIZE = 1.45F;
   private static final float BODY_SIDE = 0.55F;
   private static final float CHEST = 1.25F;
   private static final int CORE = -791297;
   private static final int TIP = -3954945;
   private static final int GLOW = -4944641;
   private static final int SHADE = -1710684397;
   private static final int MINT = -7670328;
   private static final List<e.j> BREAKS = new ArrayList<>();
   private static final float[] screen = new float[2];
   private static final float[] side = new float[2];
   private static long lastNanos;
   private static float devStill = Float.NaN;

   private e() {
   }

   static void broke(class_1657 var0, float var1) {
      BREAKS.removeIf(var1x -> var1x.victim == var0);
      if (BREAKS.size() >= 4) {
         BREAKS.removeFirst();
      }

      BREAKS.add(new e.j(var0, Math.max(0.5F, var1), var0.method_5628() * 31L + System.nanoTime()));
   }

   public static void preview(class_1657 var0) {
      broke(var0, 5.0F);
   }

   public static void clear() {
      BREAKS.clear();
   }

   public static void render() {
      class_310 var0 = class_310.method_1551();
      long var1 = System.nanoTime();
      float var3 = lastNanos != 0L && !var0.method_1493() ? Math.min(0.1F, (float)(var1 - lastNanos) / 1.0E9F) : 0.0F;
      lastNanos = var1;
      if (!BREAKS.isEmpty()) {
         c var4 = y.SHIELD_BREAKER;
         class_746 var5 = var0.field_1724;
         boolean var6 = !Float.isNaN(devStill);

         for (e.j var8 : BREAKS) {
            var8.age = var6 ? devStill : var8.age + var3;
            boolean var9 = var8.age < var8.seconds + 0.9F - 0.25F;
            if (var6) {
               var8.presence.snap(var9 ? 1.0F : 0.0F);
            } else {
               var8.presence.target(var9 ? 1.0F : 0.0F).update(t.HOVER.dt(var3));
            }
         }

         BREAKS.removeIf(
            var1x -> var5 == null
               || var1x.victim.method_31481()
               || !var1x.victim.method_5805()
               || var1x.victim.method_73183() != var5.method_73183()
               || var1x.age > Math.max(0.72F, var1x.seconds + 0.9F) && var1x.presence.value() < 0.004F
         );
         if (!BREAKS.isEmpty() && var4.enabled() && !var0.field_1690.field_1842 && var0.field_1687 != null && var5 != null && B0.m60()) {
            boolean var21 = var4.crack.enabled();
            boolean var22 = var4.timer.enabled();
            if (var21 || var22) {
               dev.uwuclient.er.t var23 = dev.uwuclient.er.t.get();
               w var10 = var23.worldCanvas();
               var23.beginWorld();
               float var11 = B0.m102();

               for (e.j var13 : BREAKS) {
                  class_1657 var14 = var13.victim;
                  double var15 = class_3532.method_16436(var11, var14.field_6014, var14.method_23317());
                  double var17 = class_3532.method_16436(var11, var14.field_6036, var14.method_23318());
                  double var19 = class_3532.method_16436(var11, var14.field_5969, var14.method_23321());
                  if (!(B0.m70(var15, var17, var19) > 48.0)) {
                     if (var22 && var13.presence.value() > 0.004F) {
                        pill(var10, var13, var15, var17, var19);
                     }

                     if (var21 && var13.age < 0.72F) {
                        crack(var10, var13, var15, var17, var19, var11);
                     }
                  }
               }

               var23.flushWorld();
            }
         }
      }
   }

   private static void crack(w var0, e.j var1, double var2, double var4, double var6, float var8) {
      class_1657 var9 = var1.victim;
      float var10 = var9.method_55693();
      float var11 = class_3532.method_17821(var8, var9.field_6220, var9.field_6283) * (float) (Math.PI / 180.0);
      float var12 = var9.method_6068() == class_1306.field_6183 ? 1.0F : -1.0F;
      float var13 = 0.42F * var10;
      float var14 = 0.14F * var10 * var12;
      double var15 = var2 - class_3532.method_15374(var11) * var13 + class_3532.method_15362(var11) * var14;
      double var17 = var6 + class_3532.method_15362(var11) * var13 + class_3532.method_15374(var11) * var14;
      double var19 = var4 + (var9.method_18276() ? 0.72F : 0.98F) * var10;
      if (B0.m62(var15, var19, var17, var0.width(), var0.height(), screen)) {
         float var21 = Math.max(0.3F, B0.m70(var15, var19, var17));
         float var22 = class_3532.method_15363(0.42F * var10 * B0.m69() * var0.height() / (2.0F * var21), 10.0F, 64.0F);
         float var23 = var1.age;
         float var24 = 1.0F - cube(1.0F - class_3532.method_15363(var23 / 0.09F, 0.0F, 1.0F));
         float var25 = var23 < 0.26F ? 1.0F : 1.0F - smooth((var23 - 0.26F) / 0.46000004F);
         float var26 = class_3532.method_15363(var22 / 15.0F, 1.1F, 2.6F);
         float var27 = screen[0];
         float var28 = screen[1];
         var0.push();
         var0.translate(var27, var28);
         var0.pushAlpha(var25);
         float var29 = 1.0F - class_3532.method_15363(var23 / 0.24F, 0.0F, 1.0F);
         var0.softCircle(0.0F, 0.0F, var22 * 0.42F, var22 * 0.7F, v.withAlpha(B0.m32(-4944641), 0.22F + 0.28F * var29));
         var0.glowCircle(0.0F, 0.0F, var22 * 0.26F, var22 * 0.5F, v.withAlpha(B0.m32(-791297), 0.55F * var29 * var29));
         if (var23 < 0.42F) {
            float var30 = var23 / 0.42F;
            float var31 = var22 * (0.25F + 1.0F * (1.0F - cube(1.0F - var30)));
            var0.ring(0.0F, 0.0F, var31, 0.6F + 1.6F * (1.0F - var30), v.withAlpha(v.lerp(B0.m32(-791297), B0.m32(-4944641), var30), 0.65F * (1.0F - var30)));
         }

         for (float[] var33 : var1.lines) {
            polyline(var0, var33, var22, var24, var26);
         }

         var0.circle(0.0F, 0.0F, Math.max(1.1F, var22 * 0.07F), v.withAlpha(B0.m32(-791297), 0.55F + 0.45F * var29));
         if (var23 < 0.56F) {
            shards(var0, var1, var22, var23);
         }

         var0.popAlpha();
         var0.pop();
      }
   }

   private static void polyline(w var0, float[] var1, float var2, float var3, float var4) {
      int var5 = var1.length / 2 - 1;
      float var6 = 0.0F;

      for (int var7 = 0; var7 < var5; var7++) {
         var6 += class_3532.method_61344(var1[var7 * 2 + 2] - var1[var7 * 2], var1[var7 * 2 + 3] - var1[var7 * 2 + 1]);
      }

      float var19 = var6 * var3;
      float var8 = 0.0F;

      for (int var9 = 0; var9 < var5 && var19 > 1.0E-4F; var9++) {
         float var10 = var1[var9 * 2];
         float var11 = var1[var9 * 2 + 1];
         float var12 = var1[var9 * 2 + 2];
         float var13 = var1[var9 * 2 + 3];
         float var14 = class_3532.method_61344(var12 - var10, var13 - var11);
         float var15 = Math.min(1.0F, var19 / Math.max(1.0E-4F, var14));
         var12 = var10 + (var12 - var10) * var15;
         var13 = var11 + (var13 - var11) * var15;
         float var16 = var8 / var6;
         float var17 = (var8 + var14 * var15) / var6;
         float var18 = var4 * (1.0F - 0.6F * var16);
         var0.line(
            var10 * var2,
            var11 * var2,
            var12 * var2,
            var13 * var2,
            var18 + 6.0F,
            v.withAlpha(B0.m32(-4944641), 0.26F * (1.0F - 0.8F * var16)),
            v.withAlpha(B0.m32(-4944641), 0.26F * (1.0F - 0.8F * var17))
         );
         var0.line(var10 * var2, var11 * var2, var12 * var2, var13 * var2, var18 + 1.4F, v.fade(B0.m32(-1710684397), 0.55F), v.fade(B0.m32(-1710684397), 0.25F));
         var0.line(
            var10 * var2,
            var11 * var2,
            var12 * var2,
            var13 * var2,
            var18,
            v.lerp(B0.m32(-791297), B0.m32(-3954945), var16),
            v.lerp(B0.m32(-791297), B0.m32(-3954945), var17)
         );
         var19 -= var14 * var15;
         var8 += var14 * var15;
      }
   }

   private static void shards(w var0, e.j var1, float var2, float var3) {
      float var4 = var3 / 0.56F;
      float var5 = (1.0F - var4) * (1.0F - var4);

      for (float[] var9 : var1.shards) {
         float var10 = var2 * (0.15F + var9[1] * var3);
         float var11 = class_3532.method_15362(var9[0]) * var10;
         float var12 = class_3532.method_15374(var9[0]) * var10 + var2 * 1.1F * var3 * var3;
         float var13 = var2 * var9[2] * (1.0F - 0.4F * var4);
         float var14 = var9[0] + var9[3] * var3;
         float var15 = var11 + class_3532.method_15362(var14) * var13;
         float var16 = var12 + class_3532.method_15374(var14) * var13;
         float var17 = var11 + class_3532.method_15362(var14 + 2.4F) * var13 * 0.6F;
         float var18 = var12 + class_3532.method_15374(var14 + 2.4F) * var13 * 0.6F;
         float var19 = var11 + class_3532.method_15362(var14 - 2.4F) * var13 * 0.6F;
         float var20 = var12 + class_3532.method_15374(var14 - 2.4F) * var13 * 0.6F;
         var0.triangle(
            var15,
            var16,
            var17,
            var18,
            var19,
            var20,
            v.withAlpha(B0.m32(-791297), var5),
            v.withAlpha(B0.m32(-3954945), var5 * 0.8F),
            v.withAlpha(B0.m32(-4944641), var5 * 0.6F)
         );
      }
   }

   private static float[][] crack(Random var0) {
      ArrayList<float[]> var1 = new ArrayList<>();
      byte var2 = 7;
      float var3 = var0.nextFloat() * (float) (Math.PI * 2);

      for (int var4 = 0; var4 < var2; var4++) {
         float var5 = var3 + var4 * (float) (Math.PI * 2) / var2 + (var0.nextFloat() - 0.5F) * 0.5F;
         float var6 = 0.62F + var0.nextFloat() * 0.38F;
         float var7 = 0.08F;
         byte var8 = 3;
         float[] var9 = new float[(var8 + 1) * 2];
         float var10 = class_3532.method_15362(var5) * var7;
         float var11 = class_3532.method_15374(var5) * var7;
         var9[0] = var10;
         var9[1] = var11;
         float var12 = var0.nextBoolean() ? 1.0F : -1.0F;
         float var13 = (var6 - var7) / var8;

         for (int var14 = 1; var14 <= var8; var14++) {
            float var15 = var5 + var12 * (0.16F + var0.nextFloat() * 0.3F);
            var12 = -var12;
            float var16 = var13 * (0.8F + var0.nextFloat() * 0.4F);
            var10 += class_3532.method_15362(var15) * var16;
            var11 += class_3532.method_15374(var15) * var16;
            var9[var14 * 2] = var10;
            var9[var14 * 2 + 1] = var11;
         }

         var1.add(var9);
         if (var0.nextFloat() < 0.55F) {
            float var22 = var9[4];
            float var23 = var9[5];
            float var24 = var5 + (var0.nextBoolean() ? 1.0F : -1.0F) * (0.55F + var0.nextFloat() * 0.35F);
            float var17 = 0.12F + var0.nextFloat() * 0.12F;
            float var18 = var22 + class_3532.method_15362(var24) * var17;
            float var19 = var23 + class_3532.method_15374(var24) * var17;
            float var20 = var18 + class_3532.method_15362(var24 - 0.2F) * var17 * 0.8F;
            float var21 = var19 + class_3532.method_15374(var24 - 0.2F) * var17 * 0.8F;
            var1.add(new float[]{var22, var23, var18, var19, var20, var21});
         }
      }

      return var1.toArray(new float[0][]);
   }

   private static float[][] shards(Random var0) {
      float[][] var1 = new float[8][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         float var3 = var2 * (float) (Math.PI * 2) / var1.length + (var0.nextFloat() - 0.5F) * 0.6F;
         var1[var2] = new float[]{var3, 1.3F + var0.nextFloat() * 1.1F, 0.07F + var0.nextFloat() * 0.05F, (var0.nextFloat() - 0.5F) * 14.0F};
      }

      return var1;
   }

   private static void pill(w var0, e.j var1, double var2, double var4, double var6) {
      float var8 = var1.victim.method_55693();
      B0.m61(var2, var6, side);
      double var9 = var2 - side[0] * 0.55F * var8;
      double var11 = var4 + 1.25F * var8;
      double var13 = var6 - side[1] * 0.55F * var8;
      if (B0.m62(var9, var11, var13, var0.width(), var0.height(), screen)) {
         float var15 = var1.presence.value();
         float var16 = Math.max(0.0F, var1.seconds - var1.age);
         boolean var17 = var16 <= 0.0F;
         String var18 = var17 ? "Ready" : String.format(Locale.ROOT, "%.1fs", var16);
         float var19 = var0.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var18, 8.0F);
         float var20 = 17.9F + var19 + 3.5F + 1.5F;
         float var21 = B0.m69() / 1.428148F * 4.5F / Math.max(0.5F, B0.m70(var9, var11, var13));
         float var22 = 1.45F * class_3532.method_15363((float)Math.sqrt(var21), 0.92F, 1.05F);
         float var23 = class_3532.method_15363(screen[0] - 6.0F, 8.0F + var20 * var22, var0.width() - 8.0F);
         float var24 = class_3532.method_15363(screen[1], 8.0F + 16.0F * var22 / 2.0F, var0.height() - 8.0F - 16.0F * var22 / 2.0F);
         var0.push();
         var0.translate(var23 + (1.0F - var15) * 8.0F, var24);
         var0.scale(var22 * (0.94F + 0.06F * var15));
         var0.translate(-var20, -8.0F);
         var0.pushAlpha(var15);
         var0.shadow(0.0F, 0.0F, var20, 16.0F, 6.0F, 9.0F, 0.0F, 0.0F, 1.5F, v.withAlpha(-16777216, 0.24F));
         var0.glass(0.0F, 0.0F, var20, 16.0F, 6.0F, v.withAlpha(B0.m32(-16119788), 0.62F), 1.0F, 1.15F, 0.012F);
         var0.roundRectCorners(0.0F, 0.0F, var20, 16.0F, 6.0F, 352321535, 184549375, 16777215, 16777215);
         var0.roundRectOutlineGradient(0.0F, 0.0F, var20, 16.0F, 6.0F, 1.0F, 90.0F, 654311423, 150994943);
         float var25 = 8.7F;
         float var26 = 8.0F;
         var0.ring(var25, var26, 5.2F, 1.5F, 536870911);
         if (var17) {
            float var27 = class_3532.method_15363((var1.age - var1.seconds) / 0.35F, 0.0F, 1.0F);
            var0.ring(var25, var26, 5.2F, 1.5F, v.withAlpha(-7670328, 0.9F * (1.0F - 0.5F * var27)));
            var0.icon("shield-check", var25, var26, 6.2F, -7670328);
         } else {
            float var28 = var16 / var1.seconds;
            var0.arc(var25, var26, 5.2F, 1.5F, -90.0F + 360.0F * (1.0F - var28), 360.0F * var28, dev.uwuclient.e7.w.MAGENTA, B0.m32(-3954945), true);
            var0.icon("shield-off", var25, var26, 6.0F, dev.uwuclient.e7.w.TEXT);
         }

         var0.text(dev.uwuclient.er.o.y.SEMIBOLD, var18, var25 + 5.2F + 4.0F, var26 + 0.25F, 8.0F, var17 ? -7670328 : dev.uwuclient.e7.w.TEXT, b.LEFT, z.MIDDLE);
         var0.popAlpha();
         var0.pop();
      }
   }

   private static float cube(float var0) {
      return var0 * var0 * var0;
   }

   private static float smooth(float var0) {
      var0 = class_3532.method_15363(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "crack":
            class_1657 var5 = victim(var2);
            if (var5 == null) {
               qo.LOGGER.warn("Shield Breaker: no player for a crack");
               return;
            }

            broke(var5, var1.length > 1 ? Float.parseFloat(var1[1]) : 5.0F);
            break;
         case "freeze":
            devStill = var1.length > 1 ? Float.parseFloat(var1[1]) : 0.12F;
            break;
         case "unfreeze":
            devStill = Float.NaN;
            break;
         case "clear":
            BREAKS.clear();
            break;
         default:
            qo.LOGGER.warn("Shield Breaker: unknown dev step {}", var0);
      }
   }

   private static class_1657 victim(class_310 var0) {
      if (var0.field_1765 instanceof class_3966 var1 && var1.method_17782() instanceof class_1657 var2 && var2 != var0.field_1724) {
         return var2;
      } else if (var0.field_1687 != null && var0.field_1724 != null) {
         class_746 var4 = var0.field_1724;
         return var0.field_1687.method_18456().stream().filter(var1x -> var1x != var4).min(Comparator.comparingDouble(var4::method_5858)).orElse(null);
      } else {
         return null;
      }
   }

   private static final class j {
      final class_1657 victim;
      final float seconds;
      final float[][] lines;
      final float[][] shards;
      final dev.uwuclient.ex.z presence = new dev.uwuclient.ex.z(0.0F, 240.0F, 29.0F);
      float age;

      j(class_1657 var1, float var2, long var3) {
         this.victim = var1;
         this.seconds = var2;
         Random var5 = new Random(var3);
         this.lines = e.crack(var5);
         this.shards = e.shards(var5);
      }
   }
}
