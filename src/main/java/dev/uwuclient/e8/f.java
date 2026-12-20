package dev.uwuclient.e8;

import dev.uwuclient.qo;
import dev.uwuclient.e8.x.d;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10055;
import net.minecraft.class_11890;
import net.minecraft.class_1306;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_572.class_573;
import org.joml.Vector3f;

public final class f {
   private static final RenderStateDataKey<dev.uwuclient.e8.x.n> KEY = RenderStateDataKey.create(() -> "uwuclient:skin_motion");
   private static final Int2ObjectMap<f.b> TRACKS = new Int2ObjectOpenHashMap();
   private static final Map<g, dev.uwuclient.e8.x.i> GAITS = new EnumMap<>(g.class);
   private static final Map<r.c, dev.uwuclient.e8.x.b.n> BUILDS = new IdentityHashMap<>();
   private static final d FIGURE = new d();
   private static final dev.uwuclient.oq.o BASE = new dev.uwuclient.oq.o();
   private static final dev.uwuclient.oq.o POSE = new dev.uwuclient.oq.o();
   private static final dev.uwuclient.e8.x.r.e SHELL = new dev.uwuclient.e8.x.r.e();
   private static final Vector3f PALM = new Vector3f();
   private static final float CROUCH_DROP = 2.1333334F;
   private static long cleanup;
   private static int devHabit;
   private static final class_630[] PARTS = new class_630[7];

   private f() {
   }

   public static void extract(class_11890 var0, class_10055 var1) {
      g var2 = var1.field_53520 == null ? null : g.sculpted(var1.field_53520.comp_1626().comp_3627());
      dev.uwuclient.e8.x.i var3 = var2 == null ? null : GAITS.get(var2);
      if (var3 != null) {
         f.b var4 = (f.b)TRACKS.get(var0.method_5628());
         long var5 = System.nanoTime();
         if (var4 == null) {
            var4 = new f.b();
            var4.seen = var5;
            TRACKS.put(var0.method_5628(), var4);
         }

         float var7 = Math.min(0.1F, Math.max(0.0F, (float)(var5 - var4.seen) / 1.0E9F));
         var4.seen = var5;
         boolean var8 = var0.method_5765()
            || var0.method_5681()
            || var1.field_53412
            || var0.method_6113()
            || var1.field_53411
            || var1.field_53459
            || var1.field_53542;
         if (!var8) {
            double var9 = var0.method_23318();
            float var11 = var4.hadY ? (float)(var9 - var4.lastY) / Math.max(var7, 0.001F) / 20.0F : 0.0F;
            var4.lastY = var9;
            var4.hadY = true;
            boolean var12 = var0 instanceof class_1657 var13 && var13.method_31549().field_7479;
            boolean var17 = !var0.method_24828() && !var12 && !var0.method_6101();
            if (var17) {
               if (var4.airTime == 0.0F) {
                  var4.jumpSide = Math.cos(var4.phase) >= 0.0 ? -1.0F : 1.0F;
               }

               var4.airTime += var7;
            } else {
               if (var4.airTime > 0.32F) {
                  var4.landing = 1.0F;
                  var4.landingStrength = Math.min(1.0F, 0.35F + (var4.airTime - 0.32F) / 0.9F);
               }

               var4.airTime = 0.0F;
            }

            var4.air = approach(var4.air, var17 && var4.airTime > 0.09F ? 1.0F : 0.0F, var7, 9.0F);
            var4.rising = approach(var4.rising, var11 > 0.02F ? 1.0F : 0.0F, var7, 7.0F);
            var4.sprint = approach(var4.sprint, var0.method_5624() ? 1.0F : 0.0F, var7, 6.0F);
            var4.crouch = approach(var4.crouch, var1.field_53410 ? 1.0F : 0.0F, var7, 10.0F);
            var4.landing = Math.max(0.0F, var4.landing - var7 / 0.38F);
            float var14 = var1.field_53450;
            float var15 = var4.hadWalk ? var14 - var4.lastWalk : 0.0F;
            if (Math.abs(var15) > 4.0F) {
               var15 = 0.0F;
            }

            var4.lastWalk = var14;
            var4.hadWalk = true;
            var4.phase = (var4.phase + var15 * 0.6662F * var3.cadence(var4.sprint)) % 6283.1855F;
            dev.uwuclient.e8.x.n var16 = new dev.uwuclient.e8.x.n();
            var16.gait = var3;
            var16.move = Math.min(1.0F, var1.field_53451 * 1.25F);
            var16.sprint = var4.sprint;
            var16.phase = var4.phase;
            var16.air = var4.air;
            var16.rising = var4.rising;
            var16.jumpSide = var4.jumpSide;
            var16.landing = envelope(1.0F - var4.landing) * var4.landingStrength * (var4.landing > 0.0F ? 1 : 0);
            var16.crouch = var4.crouch;
            var16.time = var1.field_53328 / 20.0F;
            habits(var4, var16, var3, var2, var7, var0 == class_310.method_1551().field_1724);
            var16.still = var4.still;
            var16.habit = var4.habit;
            var16.habitTime = var4.habitTime;
            var16.rightFree = free(var1, class_1306.field_6183);
            var16.leftFree = free(var1, class_1306.field_6182);
            var16.attacking = var1.field_63604 > 0.0F;
            if (var2 == g.SPIDERMAN && var0 == class_310.method_1551().field_1724) {
               j.extract(var1, var16);
            }

            var1.setData(KEY, var16);
            if (var5 - cleanup > 5000000000L) {
               cleanup = var5;
               TRACKS.values().removeIf(var2x -> var5 - var2x.seen > 10000000000L);
            }
         }
      }
   }

   private static void habits(f.b var0, dev.uwuclient.e8.x.n var1, dev.uwuclient.e8.x.i var2, g var3, float var4, boolean var5) {
      boolean var6 = var1.move < 0.08F && var0.air < 0.1F && var0.crouch < 0.5F;
      var0.still = var6 ? var0.still + var4 : 0.0F;
      if (!var6) {
         var0.habit = 0;
         var0.nextHabit = Math.max(var0.nextHabit, 2.5F);
      }

      if (var0.habit != 0) {
         var0.habitTime = var0.habitTime + var4 / var2.habitSeconds(var0.habit);
         if (var0.habitTime >= 1.0F) {
            var0.lastHabit = var0.habit;
            var0.habit = 0;
            var0.nextHabit = 5.0F + ThreadLocalRandom.current().nextFloat() * 6.0F;
         }
      } else if (var6 && var2.habits() > 0) {
         var0.nextHabit -= var4;
         if (var0.nextHabit <= 0.0F && var0.still > 2.5F) {
            int var7 = var2.habits();
            int var8 = 1 + ThreadLocalRandom.current().nextInt(var7);
            if (var8 == var0.lastHabit && var7 > 1) {
               var8 = var8 % var7 + 1;
            }

            var0.habit = var8;
            var0.habitTime = 0.0F;
         }
      }

      if (var5 && devHabit > 0 && devHabit <= var2.habits()) {
         var0.habit = devHabit;
         var0.habitTime = 0.0F;
         devHabit = 0;
      }

      if (var3 == g.UWU_GIRL && var5) {
         float var9 = B0.m429();
         float var10 = var2.habitSeconds(1);
         if (var9 >= 0.0F && var9 < var10) {
            var0.habit = 1;
            var0.habitTime = var9 / var10;
         }
      }
   }

   private static boolean free(class_10055 var0, class_1306 var1) {
      class_573 var2 = var1 == class_1306.field_6183 ? var0.field_55304 : var0.field_55306;
      boolean var3 = var0.field_63604 > 0.0F && var0.field_53408 == var1;
      return !var3 && !var0.field_53414 && (var2 == class_573.field_3409 || var2 == class_573.field_3410);
   }

   static boolean moves(class_10055 var0) {
      return var0.getData(KEY) != null;
   }

   static void pose(class_591 var0, class_10055 var1, r.c var2) {
      dev.uwuclient.e8.x.n var3 = (dev.uwuclient.e8.x.n)var1.getData(KEY);
      if (var3 != null && var3.gait != null) {
         d var4 = read(var0, FIGURE);
         dev.uwuclient.oq.o var5 = dev.uwuclient.e8.x.b.read(var4, BASE);
         dev.uwuclient.oq.o var6 = POSE.set(var5);
         var3.gait.move(var6, var5, var3);
         boolean var7 = dev.uwuclient.oz.m.blend(var0, var1, var6);
         dev.uwuclient.e8.x.b.write(var4, var6, build(var2), var7 ? 1.0F : 1.0F - var3.air);
         var3.gait.finish(var4, var3);
         boolean var8 = var3.mask != 0;
         if (var8) {
            dev.uwuclient.e8.x.r.figure(var4, var3, SHELL, PALM);
         }

         if (var1.field_53410) {
            var4.y[6] = var4.y[6] - 2.1333334F;
         }

         if (!var4.finite()) {
            if (qo.DEV) {
               qo.LOGGER.warn("3D Skins: a pose broke, the game's is kept");
            }
         } else {
            write(var0, var4);
            if (var8) {
               j.attach(var0, var1, SHELL, var4, PALM);
            }
         }
      }
   }

   static void uncrouch(class_591 var0) {
      var0.field_3391.field_3654 -= 0.5F;
      var0.field_3401.field_3654 -= 0.4F;
      var0.field_27433.field_3654 -= 0.4F;
      var0.field_3392.field_3655 -= 4.0F;
      var0.field_3397.field_3655 -= 4.0F;
      var0.field_3398.field_3656 -= 4.2F;
      var0.field_3391.field_3656 -= 3.2F;
      var0.field_3401.field_3656 -= 3.2F;
      var0.field_27433.field_3656 -= 3.2F;
   }

   private static dev.uwuclient.e8.x.b.n build(r.c var0) {
      dev.uwuclient.e8.x.b.n var1 = BUILDS.get(var0);
      if (var1 == null) {
         if (BUILDS.size() > 32) {
            BUILDS.clear();
         }

         var1 = dev.uwuclient.e8.x.b.n.of(var0.pivots, var0.layers[4], var0.rigidHead);
         BUILDS.put(var0, var1);
      }

      return var1;
   }

   private static class_630[] parts(class_591 var0) {
      PARTS[0] = var0.field_3398;
      PARTS[1] = var0.field_3391;
      PARTS[2] = var0.field_3401;
      PARTS[3] = var0.field_27433;
      PARTS[4] = var0.field_3392;
      PARTS[5] = var0.field_3397;
      PARTS[6] = var0.method_63512();
      return PARTS;
   }

   private static d read(class_591 var0, d var1) {
      class_630[] var2 = parts(var0);

      for (int var3 = 0; var3 < 7; var3++) {
         class_630 var4 = var2[var3];
         var1.x[var3] = var4.field_3657;
         var1.y[var3] = var4.field_3656;
         var1.z[var3] = var4.field_3655;
         var1.xRot[var3] = var4.field_3654;
         var1.yRot[var3] = var4.field_3675;
         var1.zRot[var3] = var4.field_3674;
         var1.xScale[var3] = var4.field_37938;
         var1.yScale[var3] = var4.field_37939;
         var1.zScale[var3] = var4.field_37940;
         var1.bend[var3] = ((dev.uwuclient.oq.g)(Object)var4).uwuclient$bend();
      }

      return var1;
   }

   private static void write(class_591 var0, d var1) {
      class_630[] var2 = parts(var0);

      for (int var3 = 0; var3 < 7; var3++) {
         class_630 var4 = var2[var3];
         var4.field_3657 = var1.x[var3];
         var4.field_3656 = var1.y[var3];
         var4.field_3655 = var1.z[var3];
         var4.field_3654 = var1.xRot[var3];
         var4.field_3675 = var1.yRot[var3];
         var4.field_3674 = var1.zRot[var3];
         var4.field_37938 = var1.xScale[var3];
         var4.field_37939 = var1.yScale[var3];
         var4.field_37940 = var1.zScale[var3];
      }

      ((dev.uwuclient.oq.g)(Object)var0.field_3401).uwuclient$bend(var1.bend[2], -1.0F);
      ((dev.uwuclient.oq.g)(Object)var0.field_27433).uwuclient$bend(var1.bend[3], -1.0F);
      ((dev.uwuclient.oq.g)(Object)var0.field_3392).uwuclient$bend(var1.bend[4], 1.0F);
      ((dev.uwuclient.oq.g)(Object)var0.field_3397).uwuclient$bend(var1.bend[5], 1.0F);
   }

   static void devHabit(int var0) {
      devHabit = var0;
   }

   public static void clear() {
      TRACKS.clear();
   }

   private static float approach(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 * var3));
   }

   private static float envelope(float var0) {
      var0 = Math.max(0.0F, Math.min(1.0F, var0));
      if (var0 < 0.22F) {
         float var3 = var0 / 0.22F;
         return 1.0F - (1.0F - var3) * (1.0F - var3) * (1.0F - var3);
      } else {
         float var1 = (var0 - 0.22F) / 0.78F;
         return 1.0F - (var1 < 0.5F ? 4.0F * var1 * var1 * var1 : 1.0F - (float)Math.pow(-2.0F * var1 + 2.0F, 3.0) / 2.0F);
      }
   }

   static {
      GAITS.put(g.PETER_GRIFFIN, new dev.uwuclient.e8.x.y());
      GAITS.put(g.SPIDERMAN, new dev.uwuclient.e8.x.u());
      GAITS.put(g.MARIO, new dev.uwuclient.e8.x.c());
      GAITS.put(g.PIKACHU, new dev.uwuclient.e8.x.w());
      GAITS.put(g.SPONGEBOB, new dev.uwuclient.e8.x.m());
      GAITS.put(g.UWU_GIRL, new dev.uwuclient.e8.x.v());
   }

   private static final class b {
      long seen;
      double lastY;
      boolean hadY;
      float airTime;
      float air;
      float rising;
      float sprint;
      float crouch;
      float landing;
      float landingStrength;
      float jumpSide = 1.0F;
      float lastWalk;
      float phase;
      boolean hadWalk;
      float still;
      float nextHabit = 4.0F;
      int habit;
      int lastHabit;
      float habitTime;
   }
}
