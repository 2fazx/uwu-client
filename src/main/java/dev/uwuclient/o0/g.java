package dev.uwuclient.o0;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.class_310;
import net.minecraft.class_339;
import net.minecraft.class_429;
import net.minecraft.class_433;
import net.minecraft.class_437;
import net.minecraft.class_4667;
import org.lwjgl.glfw.GLFW;

public final class g {
   private static final float COLUMN = 2.4F;
   private static final int MAX_FLAKES = 560;
   private static final int MAX_CLUMPS = 700;
   private static final float[] LAYER_ALPHA = new float[]{0.38F, 0.72F, 0.92F};
   public static final float[] MARK_TOP = new float[]{
      1.0F,
      0.566F,
      0.536F,
      0.507F,
      0.489F,
      0.458F,
      0.439F,
      0.377F,
      0.236F,
      0.179F,
      0.165F,
      0.152F,
      0.141F,
      0.128F,
      0.119F,
      0.107F,
      0.099F,
      0.091F,
      0.085F,
      0.078F,
      0.073F,
      0.067F,
      0.061F,
      0.057F,
      0.052F,
      0.045F,
      0.039F,
      0.035F,
      0.034F,
      0.031F,
      0.029F,
      0.027F,
      0.026F,
      0.024F,
      0.024F,
      0.024F,
      0.024F,
      0.024F,
      0.024F,
      0.026F,
      0.028F,
      0.03F,
      0.032F,
      0.034F,
      0.038F,
      0.041F,
      0.046F,
      0.051F,
      0.06F,
      0.066F,
      0.073F,
      0.079F,
      0.084F,
      0.093F,
      0.106F,
      0.122F,
      0.144F,
      0.277F,
      0.283F,
      0.289F,
      0.303F,
      0.439F,
      0.556F,
      1.0F
   };
   private static final float[] X = new float[560];
   private static final float[] Y = new float[560];
   private static final float[] KX = new float[560];
   private static final float[] KY = new float[560];
   private static final float[] SIZE = new float[560];
   private static final float[] SPEED = new float[560];
   private static final float[] PHASE = new float[560];
   private static final byte[] LAYER = new byte[560];
   private static final boolean[] CRYSTAL = new boolean[560];
   private static int flakes;
   private static final float[] CX = new float[700];
   private static final float[] CY = new float[700];
   private static final float[] CVX = new float[700];
   private static final float[] CVY = new float[700];
   private static final float[] CR = new float[700];
   private static final float[] CAGE = new float[700];
   private static final float[] CG = new float[700];
   private static int clumps;
   private static final Map<Object, g.e> PILES = new HashMap<>();
   private static final ArrayList<g.e> SEEN = new ArrayList<>();
   private static final Random RANDOM = new Random();
   private static final float[] CLIP = new float[4];
   private static boolean active;
   private static boolean lying;
   private static boolean settling;
   private static float fade;
   private static long frame;
   private static float time;
   private static long lastNanos;
   private static float dt = 0.016F;
   private static class_437 screen;
   private static float width = 1920.0F;
   private static float height = 1080.0F;
   private static float mouseX = Float.NaN;
   private static float mouseY = Float.NaN;
   private static float mouseVX;
   private static float mouseVY;
   private static boolean mouseDown;
   private static final float LIFE = 1.7F;

   private g() {
   }

   public static boolean active() {
      return active;
   }

   public static void beginFrame() {
      long var0 = System.nanoTime();
      dt = lastNanos == 0L ? 0.016F : Math.max(0.0F, Math.min(0.1F, (float)(var0 - lastNanos) / 1.0E9F));
      lastNanos = var0;
      frame++;
      class_310 var2 = class_310.method_1551();
      boolean var3 = wanted(var2);
      fade = var3 ? Math.min(1.0F, fade + dt * 2.2F) : Math.max(0.0F, fade - dt * 3.0F);
      active = fade > 0.002F;
      lying = active && y.SNOWY_MENUS.settle.enabled();
      settling = lying && var3;
      if (var3 && var2.field_1755 != screen) {
         screen = var2.field_1755;
      }

      SEEN.clear();
   }

   private static boolean wanted(class_310 var0) {
      o var1 = y.SNOWY_MENUS;
      class_437 var2 = var0.field_1755;
      if (var2 == null || var0.method_18506() != null || !B1.m0(var1)) {
         return false;
      } else if (var2 instanceof dev.uwuclient.e7.i.h) {
         return true;
      } else {
         return !var1.everywhere() ? false : var0.field_1687 == null || var2 instanceof class_433 || var2 instanceof class_429 || var2 instanceof class_4667;
      }
   }

   public static void endFrame(dev.uwuclient.er.w var0) {
      if (active) {
         time = time + dt;
         class_310 var1 = class_310.method_1551();
         width = Math.max(1, var1.method_22683().method_4489());
         height = Math.max(1, var1.method_22683().method_4506());
         float var2 = height / 1080.0F;
         pointer(var1);
         seed(var2);
         flakes(var2);
         piles(var2);
         clumps(var2);
         draw(var0, var2);
      }
   }

   private static void pointer(class_310 var0) {
      float var1 = width / Math.max(1, var0.method_22683().method_4480());
      float var2 = height / Math.max(1, var0.method_22683().method_4507());
      float var3 = (float)var0.field_1729.method_1603() * var1;
      float var4 = (float)var0.field_1729.method_1604() * var2;
      if (!Float.isNaN(mouseX) && dt > 0.0F) {
         float var5 = Math.min(1.0F, dt * 14.0F);
         mouseVX = mouseVX + ((var3 - mouseX) / dt - mouseVX) * var5;
         mouseVY = mouseVY + ((var4 - mouseY) / dt - mouseVY) * var5;
      }

      mouseX = var3;
      mouseY = var4;
      boolean var6 = GLFW.glfwGetMouseButton(var0.method_22683().method_4490(), 0) == 1;
      if (var6 && !mouseDown && settling) {
         shake(var3, var4);
      }

      mouseDown = var6;
   }

   private static void seed(float var0) {
      int var1 = (int)(175.0F * y.SNOWY_MENUS.density() * width * height / 2073600.0F);
      var1 = Math.max(40, Math.min(560, var1));

      while (flakes < var1) {
         spawn(flakes++, var0, true);
      }

      if (flakes > var1) {
         flakes = var1;
      }
   }

   private static void spawn(int var0, float var1, boolean var2) {
      float var3 = RANDOM.nextFloat();
      byte var4 = (byte)(var3 < 0.5F ? 0 : (var3 < 0.86F ? 1 : 2));
      LAYER[var0] = var4;
      float var5 = RANDOM.nextFloat();

      SIZE[var0] = var1 * switch (var4) {
         case 0 -> 0.8F + 0.6F * var5;
         case 1 -> 1.4F + 0.9F * var5;
         default -> 2.3F + 1.3F * var5;
      };

      SPEED[var0] = var1 * switch (var4) {
         case 0 -> 20.0F + 12.0F * var5;
         case 1 -> 34.0F + 18.0F * var5;
         default -> 56.0F + 26.0F * var5;
      };
      PHASE[var0] = RANDOM.nextFloat() * 100.0F;
      CRYSTAL[var0] = var4 == 2 && RANDOM.nextFloat() < 0.22F;
      X[var0] = RANDOM.nextFloat() * width;
      Y[var0] = var2 ? RANDOM.nextFloat() * height : -SIZE[var0] * 4.0F - RANDOM.nextFloat() * 60.0F * var1;
      KX[var0] = 0.0F;
      KY[var0] = 0.0F;
   }

   private static void flakes(float var0) {
      boolean var1 = y.SNOWY_MENUS.wind.enabled() && !Float.isNaN(mouseX);
      float var2 = var0 * (9.0F * (float)Math.sin(time * 0.071F) + 5.0F * (float)Math.sin(time * 0.13F + 1.3F));
      float var3 = 150.0F * var0;
      float var4 = (float)Math.hypot(mouseVX, mouseVY);
      float var5 = (float)Math.exp(-dt * 1.6F);

      for (int var6 = 0; var6 < flakes; var6++) {
         float var7 = (float)Math.sin(time * (0.6F + LAYER[var6] * 0.25F) + PHASE[var6]) * var0 * (10 + 6 * LAYER[var6]);
         if (var1 && var4 > 30.0F * var0) {
            float var8 = X[var6] - mouseX;
            float var9 = Y[var6] - mouseY;
            float var10 = var8 * var8 + var9 * var9;
            if (var10 < var3 * var3) {
               float var11 = 1.0F - (float)Math.sqrt(var10) / var3;
               float var12 = var11 * var11 * dt * (1.4F + 0.5F * LAYER[var6]);
               KX[var6] = KX[var6] + (mouseVX * var12 * 0.9F + var8 * var12 * 1.5F);
               KY[var6] = KY[var6] + (mouseVY * var12 * 0.6F + var9 * var12 * 1.5F);
            }
         }

         KX[var6] = KX[var6] * var5;
         KY[var6] = KY[var6] * var5;
         float var14 = 900.0F * var0;
         KX[var6] = Math.max(-var14, Math.min(var14, KX[var6]));
         KY[var6] = Math.max(-var14, Math.min(var14, KY[var6]));
         float var15 = 0.55F + 0.25F * LAYER[var6];
         float var16 = var2 * var15 + var7 + KX[var6];
         float var17 = SPEED[var6] + KY[var6];
         float var18 = X[var6];
         float var13 = Y[var6];
         X[var6] = X[var6] + var16 * dt;
         Y[var6] = Y[var6] + var17 * dt;
         if (LAYER[var6] > 0 && settling && land(var6, var18, var13)) {
            spawn(var6, var0, false);
         } else if (Y[var6] > height + 20.0F * var0 || Y[var6] < -400.0F * var0) {
            spawn(var6, var0, false);
         } else if (X[var6] < -30.0F * var0) {
            X[var6] = X[var6] + (width + 60.0F * var0);
         } else if (X[var6] > width + 30.0F * var0) {
            X[var6] = X[var6] - (width + 60.0F * var0);
         }
      }
   }

   private static boolean land(int var0, float var1, float var2) {
      float var3 = X[var0];
      float var4 = Y[var0];
      if (var4 <= var2) {
         return false;
      } else {
         for (int var5 = SEEN.size() - 1; var5 >= 0; var5--) {
            g.e var6 = SEEN.get(var5);
            if (!(var6.alpha < 0.6F) && !(var3 < var6.dx0) && !(var3 >= var6.dx0 + var6.dw) && !(var6.dw < 4.0F)) {
               int var7 = var6.h.length;
               int var8 = Math.min(var7 - 1, (int)((var3 - var6.dx0) / var6.dw * var7));
               if (!(var6.hold[var8] <= 0.05F)) {
                  float var9 = var6.dy0 + (var6.surface[var8] - var6.h[var8]) * var6.ds;
                  if (var2 <= var9 && var4 >= var9 && var3 >= var6.clip[0] && var3 <= var6.clip[2] && var9 >= var6.clip[1] - 2.0F && var9 <= var6.clip[3]) {
                     if (covered(var5, var3, var9)) {
                        return false;
                     }

                     var6.add(var8, SIZE[var0] / var6.ds * 1.9F);
                     return true;
                  }
               }
            }
         }

         return false;
      }
   }

   private static boolean covered(int var0, float var1, float var2) {
      for (int var3 = var0 + 1; var3 < SEEN.size(); var3++) {
         g.e var4 = SEEN.get(var3);
         if (var4.alpha > 0.5F && var1 >= var4.dx0 && var1 <= var4.dx0 + var4.dw && var2 >= var4.dy0 && var2 <= var4.dy0 + var4.dh) {
            return true;
         }
      }

      return false;
   }

   private static void piles(float var0) {
      if (settling) {
         Iterator var1 = PILES.values().iterator();

         while (var1.hasNext()) {
            g.e var2 = (g.e)var1.next();
            if (var2.seen == frame) {
               boolean var3 = var2.alpha > 0.6F && var2.upright;
               if (var3) {
                  var2.solid = true;
               }

               if (!var2.solid || !(var2.alpha < 0.25F) && var2.upright) {
                  if (var3) {
                     var2.powder();
                     var2.relax();
                  }
               } else {
                  var2.drop(var0, false);
                  var2.solid = false;
               }
            } else if (var2.screen == screen && var2.seen == frame - 1L) {
               if (var2.solid) {
                  var2.drop(var0, false);
               }

               var1.remove();
            } else if (frame - var2.seen > (var2.keep ? 20000 : 900)) {
               var1.remove();
            }
         }

         float var10 = (float)Math.hypot(mouseVX, mouseVY);
         if (var10 > 700.0F * var0 && !Float.isNaN(mouseX)) {
            for (int var11 = SEEN.size() - 1; var11 >= 0; var11--) {
               g.e var4 = SEEN.get(var11);
               if (!(mouseX < var4.dx0) && !(mouseX > var4.dx0 + var4.dw)) {
                  int var5 = var4.h.length;
                  int var6 = Math.min(var5 - 1, (int)((mouseX - var4.dx0) / var4.dw * var5));
                  float var7 = var4.dy0 + (var4.surface[var6] - var4.h[var6]) * var4.ds;
                  float var8 = var4.dy0 + var4.surface[var6] * var4.ds;
                  if (var4.h[var6] > 0.3F && mouseY >= var7 - 4.0F * var0 && mouseY <= var8 + 3.0F * var0) {
                     int var9 = Math.max(1, (int)(9.0F * var0 / (var4.dw / var5)));
                     var4.knock(var6 - var9, var6 + var9, var0, mouseVX * 0.25F, Math.min(0.0F, mouseVY * 0.25F) - 60.0F * var0, 0.03F);
                  }
                  break;
               }
            }
         }
      }
   }

   private static void shake(float var0, float var1) {
      for (int var2 = SEEN.size() - 1; var2 >= 0; var2--) {
         g.e var3 = SEEN.get(var2);
         float var4 = var3.dy0 - var3.max * var3.ds - 6.0F;
         if (var0 >= var3.dx0 && var0 <= var3.dx0 + var3.dw && var1 >= var4 && var1 <= var3.dy0 + var3.dh) {
            float var5 = height / 1080.0F;
            var3.knock(0, var3.h.length - 1, var5, 0.0F, -95.0F * var5, 0.06F);
            return;
         }
      }
   }

   private static void addClump(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      if (clumps < 700) {
         int var7 = clumps++;
         CX[var7] = var0;
         CY[var7] = var1;
         CR[var7] = var2;
         CVX[var7] = var3;
         CVY[var7] = var4;
         CG[var7] = var5;
         CAGE[var7] = -var6;
      }
   }

   private static void clumps(float var0) {
      float var1 = 900.0F * var0;
      float var2 = 560.0F * var0;
      float var3 = (float)Math.exp(-dt * 1.4F);

      for (int var4 = 0; var4 < clumps; var4++) {
         CAGE[var4] = CAGE[var4] + dt;
         if (CAGE[var4] > 0.0F) {
            CVY[var4] = Math.min(var2 * (0.35F + 0.65F * CG[var4]), CVY[var4] + var1 * CG[var4] * dt);
            CVX[var4] = CVX[var4] * var3;
            CX[var4] = CX[var4] + CVX[var4] * dt;
            CY[var4] = CY[var4] + CVY[var4] * dt;
         }

         if (CY[var4] > height + 30.0F * var0 || CAGE[var4] > 1.7F) {
            int var5 = --clumps;
            CX[var4] = CX[var5];
            CY[var4] = CY[var5];
            CR[var4] = CR[var5];
            CVX[var4] = CVX[var5];
            CVY[var4] = CVY[var5];
            CG[var4] = CG[var5];
            CAGE[var4] = CAGE[var5];
            var4--;
         }
      }
   }

   private static void draw(dev.uwuclient.er.w var0, float var1) {
      float var2 = var0.pixelScale();
      int var3 = B0.m32(-197889);

      for (int var4 = 0; var4 < clumps; var4++) {
         float var5 = fade * Math.min(1.0F, (1.7F - Math.max(0.0F, CAGE[var4])) / 0.6F);
         var0.circle(CX[var4] / var2, CY[var4] / var2, CR[var4] / var2, v.withAlpha(var3, (CG[var4] < 0.5F ? 0.55F : 0.95F) * var5));
      }

      for (int var10 = 0; var10 < flakes; var10++) {
         byte var11 = LAYER[var10];
         float var6 = LAYER_ALPHA[var11] * fade;
         float var7 = X[var10] / var2;
         float var8 = Y[var10] / var2;
         float var9 = SIZE[var10] / var2;
         if (CRYSTAL[var10]) {
            crystal(var0, var7, var8, var9 * 1.7F, time * 0.35F + PHASE[var10], v.withAlpha(var3, var6));
         } else {
            var0.circle(var7, var8, var9, v.withAlpha(var3, var6));
         }

         if (var11 == 2) {
            var0.glowCircle(var7, var8, var9, var9 * 3.2F, v.withAlpha(var3, 0.16F * var6));
         }
      }
   }

   private static void crystal(dev.uwuclient.er.w var0, float var1, float var2, float var3, float var4, int var5) {
      float var6 = Math.max(0.28F, var3 * 0.16F);
      var0.push();
      var0.translate(var1, var2);
      var0.rotate(var4);

      for (int var7 = 0; var7 < 3; var7++) {
         var0.roundRect(-var3, -var6, var3 * 2.0F, var6 * 2.0F, var6, var5);
         var0.rotate((float) (Math.PI / 3));
      }

      var0.pop();
      var0.circle(var1, var2, var6 * 1.6F, var5);
   }

   public static void ledge(dev.uwuclient.er.w var0, Object var1, float var2, float var3, float var4, float var5, float var6) {
      if (active) {
         register(var0, var1, var2, var3, var4, var5, var6, g.c.FLAT, null);
      }
   }

   public static void dome(dev.uwuclient.er.w var0, Object var1, float var2, float var3, float var4) {
      if (active) {
         register(var0, var1, var2 - var4, var3 - var4, var4 * 2.0F, var4 * 2.0F, var4, g.c.DOME, null);
      }
   }

   public static void contour(dev.uwuclient.er.w var0, Object var1, float var2, float var3, float var4, float var5, float[] var6) {
      if (active) {
         register(var0, var1, var2, var3, var4, var5, 0.0F, g.c.CONTOUR, var6);
      }
   }

   private static void register(
      dev.uwuclient.er.w var0, Object var1, float var2, float var3, float var4, float var5, float var6, g.c var7, float[] var8
   ) {
      if (!(var4 < 6.0F) && !(var5 < 4.0F) && lying) {
         g.e var9 = PILES.get(var1);
         int var10 = Math.max(4, Math.min(220, Math.round(var4 / 2.4F)));
         if (!settling) {
            if (var9 != null && var9.h.length == var10 && var9.shape == var7) {
               var9.draw(var0, var2, var3, var4);
            }
         } else {
            if (var9 == null) {
               var9 = new g.e();
               PILES.put(var1, var9);
               var9.shape(var10, var7, var4, var5, var6, var8);
               var9.dust(var1.hashCode());
               var9.keep = !(var1 instanceof class_339);
            } else if (var9.h.length != var10 || var9.shape != var7 || Math.abs(var9.w - var4) > 0.5F || Math.abs(var9.ht - var5) > 0.5F || var9.radius != var6
               )
             {
               var9.reshape(var10, var7, var4, var5, var6, var8);
            }

            if (var9.seen != frame) {
               SEEN.add(var9);
            }

            boolean var11 = var9.seen < frame - 1L;
            var9.seen = frame;
            var9.screen = screen;
            var9.alpha = var0.alpha();
            var9.upright = var0.upright();
            var9.dx0 = var0.deviceX(var2, var3);
            var9.dy0 = var0.deviceY(var2, var3);
            var9.dw = var0.deviceX(var2 + var4, var3) - var9.dx0;
            var9.dh = var0.deviceY(var2, var3 + var5) - var9.dy0;
            var9.ds = var0.deviceScale();
            var0.deviceClip(CLIP);
            System.arraycopy(CLIP, 0, var9.clip, 0, 4);
            if (var11 && var9.empty() && var9.alpha > 0.6F) {
               var9.dust(var1.hashCode() + (int)frame);
            }

            var9.draw(var0, var2, var3, var4);
         }
      }
   }

   static enum c {
      FLAT,
      DOME,
      CONTOUR;
   }

   private static final class e {
      g.c shape = g.c.FLAT;
      float[] h = new float[0];
      float[] surface = new float[0];
      float[] hold = new float[0];
      float w;
      float ht;
      float radius;
      float max;
      int seed;
      long seen = Long.MIN_VALUE;
      boolean keep = true;
      boolean solid;
      class_437 screen;
      float alpha;
      boolean upright;
      float dx0;
      float dy0;
      float dw;
      float dh;
      float ds = 1.0F;
      final float[] clip = new float[4];

      void shape(int var1, g.c var2, float var3, float var4, float var5, float[] var6) {
         this.shape = var2;
         this.w = var3;
         this.ht = var4;
         this.radius = var5;
         this.h = new float[var1];
         this.surface = new float[var1];
         this.hold = new float[var1];
         this.max = Math.max(2.4F, Math.min(8.0F, Math.min(var3 * 0.045F, var4 * 0.18F)));

         for (int var7 = 0; var7 < var1; var7++) {
            float var8 = (var7 + 0.5F) / var1;
            float var9 = var8 * var3;
            switch (var2) {
               case FLAT:
                  float var15 = Math.min(var5, Math.min(var3, var4) / 2.0F);
                  float var17 = Math.min(var9, var3 - var9);
                  float var19 = var15 <= 0.0F ? 1.0F : Math.min(1.0F, var17 / (var15 * 0.9F));
                  this.surface[var7] = !(var15 <= 0.0F) && !(var17 >= var15)
                     ? var15 - (float)Math.sqrt(Math.max(0.0F, var15 * var15 - (var15 - var17) * (var15 - var17)))
                     : 0.0F;
                  this.hold[var7] = var19 * var19 * (3.0F - 2.0F * var19);
                  break;
               case DOME:
                  float var14 = var3 / 2.0F;
                  float var16 = var9 - var14;
                  float var18 = (float)Math.sqrt(Math.max(0.0F, var14 * var14 - var16 * var16));
                  this.surface[var7] = var14 - var18;
                  float var20 = Math.abs(var16) / Math.max(0.001F, var18);
                  this.hold[var7] = Math.max(0.0F, Math.min(1.0F, 1.25F - var20 * 1.35F));
                  this.max = Math.max(1.8F, Math.min(6.0F, var14 * 0.16F));
                  break;
               case CONTOUR:
                  float[] var10 = var6 == null ? new float[]{0.0F} : var6;
                  float var11 = sample(var10, var8);
                  float var12 = 1.0F / var1;
                  float var13 = Math.abs(sample(var10, Math.min(1.0F, var8 + var12)) - sample(var10, Math.max(0.0F, var8 - var12)))
                     * var4
                     / (2.0F * var12 * var3);
                  this.surface[var7] = var11 * var4;
                  this.hold[var7] = var11 >= 0.999F ? 0.0F : Math.max(0.0F, Math.min(1.0F, 1.3F - var13 * 1.6F));
                  this.max = Math.max(2.0F, Math.min(9.0F, var3 * 0.06F));
            }
         }
      }

      private static float sample(float[] var0, float var1) {
         float var2 = var1 * (var0.length - 1);
         int var3 = Math.max(0, Math.min(var0.length - 1, (int)var2));
         int var4 = Math.min(var0.length - 1, var3 + 1);
         return var0[var3] + (var0[var4] - var0[var3]) * (var2 - var3);
      }

      void reshape(int var1, g.c var2, float var3, float var4, float var5, float[] var6) {
         float[] var7 = this.h;
         float var8 = this.max;
         this.shape(var1, var2, var3, var4, var5, var6);
         float var9 = var8 > 0.0F ? this.max / var8 : 1.0F;
         if (var7.length > 0) {
            for (int var10 = 0; var10 < var1; var10++) {
               float var11 = (var10 + 0.5F) / var1 * var7.length - 0.5F;
               int var12 = Math.max(0, Math.min(var7.length - 1, (int)Math.floor(var11)));
               int var13 = Math.min(var7.length - 1, var12 + 1);
               float var14 = var7[var12] + (var7[var13] - var7[var12]) * Math.max(0.0F, Math.min(1.0F, var11 - var12));
               this.h[var10] = Math.min(var14 * var9, this.max * this.hold[var10]);
            }
         }
      }

      void dust(int var1) {
         this.seed = var1;
         Random var2 = new Random(var1 * 31L + 7L);
         float var3 = var2.nextFloat() * 6.0F;

         for (int var4 = 0; var4 < this.h.length; var4++) {
            float var5 = (float)var4 / this.h.length;
            float var6 = 0.5F + 0.25F * (float)Math.sin(var5 * 9.0F + var3) + 0.25F * (float)Math.sin(var5 * 23.0F + var3 * 2.3F);
            this.h[var4] = this.max * this.hold[var4] * (0.42F + 0.22F * var6);
         }
      }

      boolean empty() {
         for (float var4 : this.h) {
            if (var4 > 0.2F) {
               return false;
            }
         }

         return true;
      }

      void add(int var1, float var2) {
         int var3 = this.h.length;
         this.h[var1] = this.h[var1] + var2 * 0.5F * this.hold[var1];
         if (var1 > 0) {
            this.h[var1 - 1] = this.h[var1 - 1] + var2 * 0.25F * this.hold[var1 - 1];
         }

         if (var1 < var3 - 1) {
            this.h[var1 + 1] = this.h[var1 + 1] + var2 * 0.25F * this.hold[var1 + 1];
         }
      }

      void powder() {
         int var1 = this.h.length;
         float var2 = this.max * 0.03F * g.dt;

         for (int var3 = 0; var3 < var1; var3++) {
            float var4 = (float)var3 / var1;
            float var5 = this.max * this.hold[var3] * (0.5F + 0.1F * (float)Math.sin(var4 * 11.0F + this.seed));
            if (this.h[var3] < var5) {
               this.h[var3] = Math.min(var5, this.h[var3] + var2 * this.hold[var3]);
            }
         }
      }

      void relax() {
         int var1 = this.h.length;
         float var2 = 0.5F;

         for (int var3 = 0; var3 < 2; var3++) {
            for (int var4 = 0; var4 < var1 - 1; var4++) {
               float var5 = this.h[var4];
               float var6 = this.h[var4 + 1];
               float var7 = this.surface[var4] - var5;
               float var8 = this.surface[var4 + 1] - var6;
               float var9 = var8 - var7;
               if (var9 > var2 && var5 > 0.0F) {
                  float var12 = Math.min(var5, (var9 - var2) * 0.5F);
                  this.h[var4] = this.h[var4] - var12;
                  this.h[var4 + 1] = this.h[var4 + 1] + var12 * this.hold[var4 + 1];
               } else if (var9 < -var2 && var6 > 0.0F) {
                  float var10 = Math.min(var6, (-var9 - var2) * 0.5F);
                  this.h[var4 + 1] = this.h[var4 + 1] - var10;
                  this.h[var4] = this.h[var4] + var10 * this.hold[var4];
               }
            }
         }

         for (int var11 = 0; var11 < var1; var11++) {
            this.h[var11] = Math.max(0.0F, Math.min(this.h[var11], this.max * this.hold[var11]));
         }
      }

      void knock(int var1, int var2, float var3, float var4, float var5, float var6) {
         int var7 = this.h.length;
         float var8 = this.dw / var7;
         int var9 = Math.min(var7 - 1, var2);
         int var10 = Math.max(0, var1);

         while (var10 <= var9) {
            int var11 = Math.min(var9 - var10 + 1, 1 + g.RANDOM.nextInt(3));
            float var12 = 0.0F;

            for (int var13 = 0; var13 < var11; var13++) {
               var12 += this.h[var10 + var13];
               this.h[var10 + var13] = 0.0F;
            }

            float var19 = var12 / var11;
            if (var19 > 0.3F) {
               float var14 = this.dx0 + (var10 + var11 * 0.5F) * var8;
               float var15 = this.dy0 + (this.surface[var10] - var19 * 0.5F) * this.ds;
               float var16 = var19 * this.ds * var11 * var8;
               float var17 = Math.max(0.8F * var3, Math.min(5.5F * var3, (float)Math.sqrt(var16 / Math.PI) * 0.9F));
               float var18 = g.RANDOM.nextFloat() * var6;
               g.addClump(
                  var14,
                  var15,
                  var17,
                  var4 + (g.RANDOM.nextFloat() - 0.5F) * 90.0F * var3,
                  var5 * (0.5F + g.RANDOM.nextFloat()),
                  0.75F + 0.25F * g.RANDOM.nextFloat(),
                  var18
               );
               if (g.RANDOM.nextFloat() < 0.45F) {
                  g.addClump(
                     var14 + (g.RANDOM.nextFloat() - 0.5F) * var8 * var11,
                     var15,
                     var17 * (0.35F + 0.2F * g.RANDOM.nextFloat()),
                     var4 + (g.RANDOM.nextFloat() - 0.5F) * 60.0F * var3,
                     var5 * 0.4F - 20.0F * var3,
                     0.12F + 0.1F * g.RANDOM.nextFloat(),
                     var18
                  );
               }
            }

            var10 += var11;
         }
      }

      void drop(float var1, boolean var2) {
         if (!this.empty()) {
            int var3 = this.h.length;
            float var4 = this.dw / var3;

            for (int var5 = 0; var5 < var3; var5++) {
               float var6 = this.dx0 + (var5 + 0.5F) * var4;
               if (var6 < this.clip[0] || var6 > this.clip[2]) {
                  this.h[var5] = 0.0F;
               }
            }

            this.knock(0, var3 - 1, var1, 0.0F, var2 ? -80.0F * var1 : -10.0F * var1, var2 ? 0.05F : 0.22F);
         }
      }

      void draw(dev.uwuclient.er.w var1, float var2, float var3, float var4) {
         int var5 = this.h.length;
         float var6 = var4 / var5;
         float var7 = var6 * 1.75F;
         int var8 = B0.m32(-2568463);
         int var9 = B0.m32(-769);

         for (int var10 = 0; var10 < 2; var10++) {
            for (int var11 = 0; var11 < var5; var11++) {
               float var12 = this.h[var11];
               if (!(var12 < 0.3F)) {
                  float var13 = var2 + (var11 + 0.5F) * var6;
                  float var14 = var3 + this.surface[var11];
                  if (var10 == 0) {
                     var1.roundRect(var13 - var7, var14 - var12, var7 * 2.0F, var12 + 0.7F, Math.min(var7, (var12 + 0.7F) * 0.5F), var8);
                  } else {
                     float var15 = var12 - Math.min(0.9F, var12 * 0.3F);
                     var1.roundRect(var13 - var7, var14 - var12, var7 * 2.0F, var15, Math.min(var7, var15 * 0.5F), var9);
                  }
               }
            }
         }

         int var16 = Math.max(1, var5 / 22);

         for (int var17 = 0; var17 < var16; var17++) {
            int var18 = Math.floorMod(this.seed * 7 + var17 * 131, var5);
            float var19 = this.h[var18];
            if (!(var19 < 0.8F)) {
               float var20 = (float)Math.sin(g.time * (1.7F + var17 * 0.31F) + var17 * 2.1F + this.seed);
               if (var20 > 0.82F) {
                  float var21 = (var20 - 0.82F) / 0.18F;
                  var1.circle(var2 + (var18 + 0.5F) * var6, var3 + this.surface[var18] - var19 + 0.6F, 0.55F + 0.35F * var21, v.withAlpha(-1, var21));
               }
            }
         }
      }
   }
}
