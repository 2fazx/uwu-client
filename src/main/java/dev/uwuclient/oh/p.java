package dev.uwuclient.oh;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.loader.api.winter.B0;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_1011;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_425;
import net.minecraft.class_437;
import net.minecraft.class_442;

public final class p {
   private static final float MAX_STEP = 0.05F;
   private static final float ENTRANCE = 1.7F;
   private static final float COME = 0.85F;
   private static final float SCROLL = 1.45F;
   private static final float LAND = 1.35F;
   private static final float BUTTONS = 0.5F;
   private static final float END = 1.6F;
   private static final float SWEEP = 1.3F;
   private static final float SWEEP_EVERY = 3.4F;
   private static final float WAIT = 3.0F;
   private static final int STARS = 130;
   private static final int EDGE_BANDS = 10;
   private static boolean failed;
   private static Boolean conflicting;
   private static class_425 current;
   private static p.l phase = p.l.LOADING;
   private static boolean reload;
   private static float clock;
   private static float waited;
   private static float leaving;
   private static float breath;
   private static int readyFrames;
   private static int finishingFrames;
   private static boolean toTitle;
   private static float fromX;
   private static float fromTop;
   private static float fromMark;
   private static final dev.uwuclient.ex.z bar = new dev.uwuclient.ex.z(0.0F, 90.0F, 19.0F);
   private static final float[] starX = new float[130];
   private static final float[] starY = new float[130];
   private static final float[] starDepth = new float[130];
   private static final float[] starPhase = new float[130];
   private static final float HOLD;
   private static final float[] SHOTS_IN;
   private static final float[] SHOTS_OUT;
   private static int shotsIn;
   private static int shotsOut;

   private p() {
   }

   public static boolean takesOver() {
      if (conflicting == null) {
         FabricLoader var0 = FabricLoader.getInstance();
         conflicting = var0.isModLoaded("drippyloadingscreen") || var0.isModLoaded("fancymenu");
      }

      return !failed && !conflicting && y.HOME.loading.enabled();
   }

   public static boolean render(class_425 var0, class_332 var1, int var2, int var3, float var4, boolean var5, long var6, float var8) {
      class_310 var9 = class_310.method_1551();
      if (var0 != current) {
         current = var0;
         phase = p.l.LOADING;
         reload = var5;
         breath = 0.0F;
         leaving = 0.0F;
         waited = 0.0F;
         clock = 0.0F;
         finishingFrames = 0;
         readyFrames = 0;
         bar.snap(0.0F);
         shotsOut = 0;
         shotsIn = 0;
      }

      float var10 = t.get().delta();
      if (phase == p.l.LEAVING) {
         var10 = Math.min(var10, 0.05F);
      }

      clock += var10;
      class_437 var11 = var9.field_1755;
      boolean var12 = dev.uwuclient.ex.t.reduced();
      if (phase == p.l.LOADING && var6 > -1L) {
         phase = p.l.FINISHING;
         waited = 0.0F;
         finishingFrames = 0;
         readyFrames = 0;
      }

      if (phase != p.l.LEAVING) {
         toTitle = var11 instanceof class_442 && x.skins(var11) && !var12;
      }

      if (phase == p.l.FINISHING) {
         waited += var10;
         readyFrames = ready(var9, var11) ? readyFrames + 1 : 0;
         finishingFrames++;
         if (entered() && (readyFrames >= 3 || waited >= 3.0F)) {
            dev.uwuclient.er.w var13 = t.get().canvas();
            float[] var14 = rest(var13.height());
            fromX = var13.width() / 2.0F;
            fromTop = var14[0] + hover(var14[1]);
            fromMark = var14[1];
            phase = p.l.LEAVING;
            leaving = 0.0F;
            c.get().beginIntro();
         }
      } else if (phase == p.l.LEAVING) {
         leaving += var10;
      }

      boolean var16 = phase != p.l.LOADING || reload && clock < 0.95000005F;
      if (var11 != null && var16) {
         var11.method_47413(var1, var2, var3, var4);
      } else {
         var9.field_1705.method_72738();
      }

      try {
         draw(t.get().canvas(), var8, var12, var10);
      } catch (Throwable var15) {
         failed = true;
         qo.LOGGER.error("uwu client loading screen failed; Minecraft's takes over", var15);
      }

      if (qo.DEV && Boolean.getBoolean("uwuclient.loadingshots")) {
         devShots();
      }

      if (phase == p.l.LEAVING && leaving >= 1.6F) {
         current = null;
         return true;
      } else {
         return false;
      }
   }

   private static boolean ready(class_310 var0, class_437 var1) {
      if (var1 == null) {
         return false;
      } else if (y.HOME.worldEnabled() && var0.field_1687 == null) {
         c var2 = c.get();
         return var2.readyForIntro() || finishingFrames > 4 && !var2.drawnLately();
      } else {
         return true;
      }
   }

   private static boolean entered() {
      return clock >= (reload ? 1.35F : 1.7F) + HOLD;
   }

   private static float[] rest(float var0) {
      float var1 = var0 * 0.24F;
      return new float[]{var0 * 0.46F - g.height(var1) / 2.0F, var1};
   }

   private static float hover(float var0) {
      return dev.uwuclient.ex.t.reduced() ? 0.0F : (float)Math.sin(clock * 1.45F) * var0 * 0.013F;
   }

   private static void draw(dev.uwuclient.er.w var0, float var1, boolean var2, float var3) {
      float var4 = var0.width();
      float var5 = var0.height();
      float var6 = t.get().time();
      t var7 = t.get();
      boolean var8 = phase == p.l.LEAVING;
      float var9 = var5 * 1.32F;
      float var10 = 0.0F;
      float var11 = 1.0F;
      float var12 = 1.0F;
      if (!var8 && reload) {
         float var40 = Math.min(1.0F, clock / 0.85F);
         var12 = smooth(var40);
         if (var2) {
            var11 = smooth(var40);
         } else {
            var10 = -var9 * (1.0F - dev.uwuclient.ex.s.CUBIC_IN_OUT.apply(var40));
         }
      } else if (var8) {
         float var13 = Math.min(1.0F, leaving / 1.45F);
         var12 = 1.0F - smooth(var13 / 0.3F);
         if (var2) {
            var11 = 1.0F - smooth(var13);
         } else {
            var10 = -var9 * dev.uwuclient.ex.s.bezier(0.62F, 0.0F, 0.32F, 1.0F).apply(var13);
         }
      }

      if (var11 > 0.003F && var10 > -var9) {
         night(var0, var4, var5, var10, var9, var11, var12, var6, var2);
      }

      float[] var41 = rest(var5);
      float var14 = var41[0];
      float var15 = var41[1];
      float var16 = hover(var15);
      float var17 = var4 / 2.0F;
      float var18 = var14 + var16;
      float var19 = var15;
      float var20 = 1.0F;
      float var21 = 1.0F;
      float var22 = var2 ? 0.2F : 0.22F + 0.2F * (float)Math.sin(clock * 1.6F);
      float var23 = 0.0F;
      float var24 = 0.0F;
      float var25 = 0.0F;
      float var26 = sweep(clock);
      if (!var8 && !reload) {
         float var45 = smooth(clock / 0.8F) * (1.0F - smooth((clock - 0.9F) / 0.8F));
         float var48 = dev.uwuclient.ex.s.EMPHASIZED.apply(Math.max(0.0F, Math.min(1.0F, (clock - 0.12F) / 0.9F)));
         var20 = Math.min(1.0F, var48 * 1.25F);
         var19 = var15 * (0.9F + 0.1F * var48);
         var18 = var14 + var16 + (1.0F - var48) * var15 * 0.16F + (var15 - var19) * 0.5F;
         var21 = smooth((clock - 0.55F) / 0.7F);
         var25 = smooth((clock - 0.95F) / 0.6F);
         var24 = bell(clock, 1.15F, 0.22F);
         if (var45 > 0.003F) {
            var0.glowCircle(
               var17,
               var14 + var15 * 0.55F,
               var15 * 0.3F * var45,
               var15 * (0.6F + 0.5F * var45),
               dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.22F * var45)
            );
         }
      } else if (!var8) {
         float var27 = Math.min(1.0F, clock / 0.85F);
         class_437 var28 = class_310.method_1551().field_1755;
         if (toTitle && var28 != null) {
            float[] var50 = h.logoSlot(var28);
            float var30 = dev.uwuclient.ex.s.CUBIC_IN_OUT.apply(Math.max(0.0F, (var27 - 0.25F) / 0.75F));
            var17 = lerp(var7.fromGui(var50[0]), var17, var30);
            var18 = lerp(var7.fromGui(var50[1]), var14 + var16, var30);
            var19 = lerp(var7.fromGui(var50[2]), var15, var30);
            var23 = 1.0F - var30;
         } else {
            float var29 = dev.uwuclient.ex.s.EMPHASIZED.apply(var27);
            var20 = var29;
            var18 += (1.0F - var29) * var15 * 0.12F;
         }

         var25 = smooth((clock - 0.85F) / 0.5F);
      } else {
         float var44 = Math.min(1.0F, leaving / 1.35F);
         var25 = 1.0F - smooth(leaving / 0.7F);
         var22 *= 1.0F - smooth(var44);
         class_437 var47 = class_310.method_1551().field_1755;
         if (toTitle && var47 != null) {
            float[] var51 = h.logoSlot(var47);
            float var53 = dev.uwuclient.ex.s.bezier(0.55F, 0.0F, 0.12F, 1.0F).apply(var44);
            var17 = lerp(fromX, var7.fromGui(var51[0]), var53);
            var18 = lerp(fromTop, var7.fromGui(var51[1]), var53);
            var19 = lerp(fromMark, var7.fromGui(var51[2]), var53);
            var23 = smooth(leaving / 0.8F);
            if (var44 >= 1.0F) {
               var20 = 0.0F;
            }
         } else {
            var17 = fromX;
            var18 = fromTop + var10 * 0.6F;
            var19 = fromMark;
            var20 = 1.0F - smooth(leaving / 0.9F);
         }
      }

      if (var20 > 0.003F) {
         g.draw(var0, var17, var18, var19, var20, var21, var22, 0.9F, var6, var23, var26, var25, var24);
      }

      float var46;
      if (var8) {
         var46 = 1.0F - smooth(leaving / 0.32F);
      } else {
         var46 = reload ? smooth((clock - 0.595F) / 0.4F) : smooth((clock - 0.75F) / 0.5F);
      }

      breath = Math.min(1.0F, phase == p.l.LOADING ? 0.0F : breath + var3 * 2.5F);
      if (var46 > 0.003F) {
         float var49 = phase == p.l.LOADING ? var1 : 1.0F;
         float var52 = Math.max(0.0F, Math.min(1.0F, bar.target(var49).update(var3)));
         float var54 = Math.max(120.0F, Math.min(220.0F, var4 * 0.16F));
         float var31 = 3.0F;
         float var32 = var14 + g.height(var15) + var5 * 0.07F + var10;
         float var33 = phase == p.l.LEAVING ? smooth(leaving / 0.32F) : 0.0F;
         float var34 = var54 * (1.0F - var33);
         float var35 = var4 / 2.0F - var34 / 2.0F;
         var0.pushAlpha(var46 * var11);
         var0.roundRect(var35, var32, var34, var31, var31 / 2.0F, 486539263);
         float var36 = var34 * var52;
         if (var36 > 0.5F) {
            float var37 = 1.0F - smooth(breath) * 0.25F * (1.0F - (float)Math.sin(clock * 5.0F));
            var0.glow(var35, var32, var36, var31, var31 / 2.0F, 8.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.38F * var37));
            var0.roundRectGradient(var35, var32, var36, var31, var31 / 2.0F, 0.0F, dev.uwuclient.e7.w.PURPLE, dev.uwuclient.e7.w.PINK);
            float var38 = clock * 0.55F % 1.4F - 0.2F;
            float var39 = var35 + var36 * var38;
            var0.pushClip(var35, var32, var36, var31, var31 / 2.0F);
            var0.roundRectGradient(var39 - 18.0F, var32, 18.0F, var31, 0.0F, 0.0F, 16777215, 1728053247);
            var0.roundRectGradient(var39, var32, 18.0F, var31, 0.0F, 0.0F, 1728053247, 16777215);
            var0.popClip();
            var0.glowCircle(var35 + var36, var32 + var31 / 2.0F, 1.6F, 7.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-5633), 0.55F));
         }

         var0.popAlpha();
      }
   }

   private static float sweep(float var0) {
      float var1 = var0 - 0.9F;
      if (var1 < 0.0F) {
         return -1.75F;
      } else {
         float var2 = var1 % 3.4F / 1.3F;
         return var2 >= 1.0F ? -1.75F : g.sweepAt(smooth(var2));
      }
   }

   private static void night(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8) {
      float var9 = var2;
      float var10 = var4 - var2;
      var0.push();
      var0.translate(0.0F, var3);
      var0.pushAlpha(var5);
      band(var0, var1, 0.0F, var2, B0.m32(-16054248), B0.m32(-16382960));

      for (int var11 = 0; var11 < 10; var11++) {
         float var12 = 1.0F - smooth(var11 / 10.0F);
         float var13 = 1.0F - smooth((var11 + 1) / 10.0F);
         band(
            var0,
            var1,
            var9 + var10 * var11 / 10.0F,
            var9 + var10 * (var11 + 1) / 10.0F,
            dev.uwuclient.er.v.withAlpha(B0.m32(-16382960), var12),
            dev.uwuclient.er.v.withAlpha(B0.m32(-16382960), var13)
         );
      }

      var0.glowCircle(var1 * 0.5F, var9 + var10 * 0.15F, var1 * 0.34F, var10 * 0.9F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.12F));
      float var17 = var8 ? 0.0F : 1.0F;
      var0.glowCircle(
         var1 * 0.18F + (float)Math.sin(var7 * 0.11) * 40.0F * var17,
         var2 * 0.22F + (float)Math.cos(var7 * 0.09) * 24.0F * var17,
         var2 * 0.26F,
         var2 * 0.46F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.INDIGO, 0.3F)
      );
      var0.glowCircle(
         var1 * 0.84F + (float)Math.cos(var7 * 0.08) * 46.0F * var17,
         var2 * 0.82F + (float)Math.sin(var7 * 0.1) * 28.0F * var17,
         var2 * 0.28F,
         var2 * 0.46F,
         dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.15F)
      );
      var0.glowCircle(var1 * 0.5F, var2 * 0.46F, var2 * 0.2F, var2 * 0.42F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.16F));

      for (int var18 = 0; var18 < 130; var18++) {
         float var19 = starDepth[var18];
         float var14 = starY[var18] * var2;
         float var15 = var14 > var9 ? 1.0F - Math.min(1.0F, (var14 - var9) / (var10 * 0.6F)) : 1.0F;
         float var16 = var8 ? 0.7F : 0.5F + 0.5F * (float)Math.sin(var7 * (0.5F + var19 * 1.6F) + starPhase[var18]);
         var0.circle(starX[var18] * var1, var14, 0.4F + var19 * 0.9F, dev.uwuclient.er.v.withAlpha(-1, (0.06F + 0.45F * var16 * var19) * var15));
      }

      var0.popAlpha();
      var0.pop();
      if (var6 > 0.003F) {
         var0.roundRectRadial(-var1 * 0.15F, -var2 * 0.15F, var1 * 1.3F, var2 * 1.3F, 0.0F, 0, dev.uwuclient.er.v.withAlpha(-16777216, 0.42F * var5 * var6));
      }
   }

   private static void band(dev.uwuclient.er.w var0, float var1, float var2, float var3, int var4, int var5) {
      var0.triangle(0.0F, var2, var1, var2, var1, var3, var4, var4, var5);
      var0.triangle(0.0F, var2, var1, var3, 0.0F, var3, var4, var5, var5);
   }

   public static boolean ownsLogo() {
      return current != null && class_310.method_1551().method_18506() == current && toTitle && (phase != p.l.LEAVING || !(leaving >= 1.35F));
   }

   public static float screenClock() {
      if (current != null && !reload && class_310.method_1551().method_18506() == current) {
         return phase == p.l.LEAVING ? leaving - 0.5F : -100.0F;
      } else {
         return Float.NaN;
      }
   }

   public static boolean holdsIntro() {
      return current != null && !reload && phase != p.l.LEAVING && class_310.method_1551().method_18506() == current;
   }

   static float sinceLanding() {
      if (current != null && class_310.method_1551().method_18506() == current) {
         return phase == p.l.LEAVING ? leaving - 1.35F : -10.0F;
      } else {
         return Float.NaN;
      }
   }

   private static void devShots() {
      if (phase != p.l.LEAVING && shotsIn < SHOTS_IN.length && clock >= SHOTS_IN[shotsIn]) {
         shot((reload ? "reload_in_" : "load_in_") + shotsIn++);
      }

      if (phase == p.l.LEAVING && shotsOut < SHOTS_OUT.length && leaving >= SHOTS_OUT[shotsOut]) {
         shot((reload ? "reload_out_" : "load_out_") + shotsOut++);
      }
   }

   private static void shot(String var0) {
      Path var1 = Path.of("run/shots", var0 + ".png");
      t.get().requestScreenshot(var1x -> {
         try {
            class_1011 var2 = var1x;

            try {
               Files.createDirectories(var1.toAbsolutePath().getParent());
               var1x.method_4314(var1);
            } catch (Throwable var6) {
               if (var1x != null) {
                  try {
                     var2.close();
                  } catch (Throwable var5) {
                     var6.addSuppressed(var5);
                  }
               }

               throw var6;
            }

            if (var1x != null) {
               var1x.close();
            }
         } catch (Exception var7) {
            qo.LOGGER.error("Could not save {}", var1, var7);
         }
      });
   }

   private static float smooth(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   private static float bell(float var0, float var1, float var2) {
      float var3 = (var0 - var1) / var2;
      return (float)Math.exp(-var3 * var3);
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static {
      for (int var0 = 0; var0 < 130; var0++) {
         starX[var0] = w.unit(var0 * 4L + 1L);
         starY[var0] = w.unit(var0 * 4L + 2L) * 1.12F;
         float var1 = w.unit(var0 * 4L + 3L);
         starDepth[var0] = 0.2F + 0.8F * var1 * var1;
         starPhase[var0] = w.unit(var0 * 4L + 4L) * (float) (Math.PI * 2);
      }

      HOLD = qo.DEV ? Float.parseFloat(System.getProperty("uwuclient.loadinghold", "0")) : 0.0F;
      SHOTS_IN = new float[]{0.3F, 0.6F, 1.0F, 1.6F, 2.6F, 3.0F, 3.4F, 3.8F, 4.2F};
      SHOTS_OUT = new float[]{0.0F, 0.25F, 0.5F, 0.75F, 1.0F, 1.2F, 1.5F};
   }

   private static enum l {
      LOADING,
      FINISHING,
      LEAVING;
   }
}
