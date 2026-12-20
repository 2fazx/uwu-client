package dev.uwuclient.packages.client.f;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.ex.z;
import dev.uwuclient.f.c;
import dev.uwuclient.f.k;
import dev.uwuclient.f.o;
import dev.uwuclient.f.q;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1533;
import java.util.Locale;
import net.minecraft.class_11902;
import net.minecraft.class_1268;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5134;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_9285;
import net.minecraft.class_9334;
import org.joml.Matrix4f;

public final class f {
   static final float PIVOT_X = 0.56F;
   static final float PIVOT_Y = -0.52F;
   static final float PIVOT_Z = -0.72F;
   private static final float BODY_Y = -0.55F;
   private static final float BODY_Z = -0.72F;
   private static final float FADE_SECONDS = 0.35F;
   private static final float DEMO_SWING_PERIOD = 1.05F;
   private static long lastNanos;
   private static float dt;
   private static double clock;
   private static float fadeLinear;
   private static float fade;
   private static boolean placementSettled;
   private static final float[] mainShown = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
   private static final float[] offShown = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
   private static final float[] mainVelocity = new float[7];
   private static final float[] offVelocity = new float[7];
   private static String lastPreset = NativeModuleVault.literal(f.class, "L9G1vMWe6/yFnuR/YK3aijv6Ge8v45Yjy3CIWQ==");
   private static final m MAIN = new m();
   private static final m OFF = new m();
   private static final c.j scratch = new c.j();
   private static boolean swayReady;
   private static float swayPitch;
   private static float swayYaw;
   private static float swayPitchVelocity;
   private static float swayYawVelocity;
   private static float lagPitch;
   private static float lagYaw;
   private static final z STRAFE = new z(0.0F, 90.0F, 14.0F);
   private static final z FORWARD = new z(0.0F, 80.0F, 15.0F);
   private static final z RISE = new z(0.0F, 70.0F, 13.0F);
   private static final z LANDING = new z(0.0F, 170.0F, 12.0F);
   private static final z BREATH = z.smooth(0.0F);
   private static boolean wasOnGround = true;
   private static float lastFall;
   private static boolean demoSwing;
   private static boolean demoWalk;
   private static float demoSwingTimer;
   private static float demoWalkDistance;
   private static final z DEMO_WALK = z.smooth(0.0F);
   private static class_1799 preview;
   private static boolean previewEmpty;
   private static float frozen = -1.0F;
   private static double hitAt = Double.NEGATIVE_INFINITY;
   private static float hitCooldown = 12.5F;
   private static double traceUntil = Double.NEGATIVE_INFINITY;
   private static double traceFrom;

   private f() {
   }

   private static q module() {
      return y.HAND_MOVEMENT;
   }

   public static boolean active() {
      return fade > 0.0F;
   }

   public static boolean swingsOwned() {
      return module().enabled();
   }

   public static double clock() {
      return clock;
   }

   public static void frame() {
      long var0 = System.nanoTime();
      boolean var2 = lastNanos != 0L && var0 - lastNanos < 500000000L;
      dt = var2 ? Math.min((float)(var0 - lastNanos) / 1.0E9F, 0.1F) : 0.0F;
      lastNanos = var0;
      clock = clock + dt;
      q var3 = module();
      boolean var4 = var3.enabled();
      fadeLinear = var2 ? approach(fadeLinear, var4 ? 1.0F : 0.0F, dt / 0.35F) : (var4 ? 1.0F : 0.0F);
      fade = fadeLinear * fadeLinear * (3.0F - 2.0F * fadeLinear);
      presets(var3);
      ease(var3.main, mainShown, mainVelocity);
      ease(var3.offPlacement(), offShown, offVelocity);
      placementSettled = true;
      class_310 var5 = class_310.method_1551();
      class_746 var6 = var5.field_1724;
      if (var6 == null) {
         swayReady = false;
      } else {
         sway(var6);
         momentum(var6);
         demo();
      }
   }

   private static void presets(q var0) {
      String var1 = var0.preset.get();
      if (!var1.equals(lastPreset) && !lastPreset.isEmpty()) {
         var0.choosePreset(var1);
      }

      String var2 = "Custom";

      for (o.d var4 : o.ALL) {
         if (var0.edited().matches(var4.values())) {
            var2 = var4.name();
         }
      }

      var0.preset.set(var2);
      lastPreset = var2;
   }

   private static void ease(q.v var0, float[] var1, float[] var2) {
      t[] var3 = var0.all();
      if (!placementSettled) {
         for (int var9 = 0; var9 < 7; var9++) {
            var1[var9] = var3[var9].floatValue();
            var2[var9] = 0.0F;
         }
      } else {
         float var4 = dt;

         while (var4 > 0.0F) {
            float var5 = Math.min(var4, 0.004166667F);

            for (int var6 = 0; var6 < 7; var6++) {
               float var7 = var3[var6].floatValue();
               float var8 = 260.0F * (var7 - var1[var6]) - 30.0F * var2[var6];
               var2[var6] += var8 * var5;
               var1[var6] += var2[var6] * var5;
            }

            var4 -= var5;
         }
      }
   }

   private static void sway(class_746 var0) {
      float var1 = var0.method_5695(1.0F);
      float var2 = var0.method_5705(1.0F);
      if (!swayReady || Math.abs(var1 - swayPitch) > 120.0F || Math.abs(var2 - swayYaw) > 240.0F) {
         swayPitch = var1;
         swayYaw = var2;
         swayYawVelocity = 0.0F;
         swayPitchVelocity = 0.0F;
         swayReady = true;
      }

      float var3 = 380.0F;
      float var4 = 27.0F;
      float var5 = dt;

      while (var5 > 0.0F) {
         float var6 = Math.min(var5, 0.004166667F);
         swayPitchVelocity = swayPitchVelocity + (var3 * (var1 - swayPitch) - var4 * swayPitchVelocity) * var6;
         swayYawVelocity = swayYawVelocity + (var3 * (var2 - swayYaw) - var4 * swayYawVelocity) * var6;
         swayPitch = swayPitch + swayPitchVelocity * var6;
         swayYaw = swayYaw + swayYawVelocity * var6;
         var5 -= var6;
      }

      lagPitch = Math.clamp(var1 - swayPitch, -45.0F, 45.0F);
      lagYaw = Math.clamp(var2 - swayYaw, -45.0F, 45.0F);
   }

   private static void momentum(class_746 var0) {
      class_243 var1 = var0.method_18798();
      float var2 = var0.method_36454() * (float) (Math.PI / 180.0);
      float var3 = (float)(-var1.field_1352 * Math.cos(var2) - var1.field_1350 * Math.sin(var2));
      float var4 = (float)(-var1.field_1352 * Math.sin(var2) + var1.field_1350 * Math.cos(var2));
      boolean var5 = var0.method_31549().field_7479;
      float var6 = !var5 && !var0.method_24828() ? (float)var1.field_1351 : 0.0F;
      if (var0.method_5765() || var0.method_7325()) {
         var6 = 0.0F;
         var4 = 0.0F;
         var3 = 0.0F;
      }

      float var7 = DEMO_WALK.value();
      var4 += var7 * 0.21F;
      STRAFE.target(Math.clamp(var3, -0.4F, 0.4F)).update(dt);
      FORWARD.target(Math.clamp(var4, -0.4F, 0.4F)).update(dt);
      RISE.target(Math.clamp(var6, -1.2F, 0.6F)).update(dt);
      boolean var8 = var0.method_24828();
      if (var8 && !wasOnGround && lastFall < -0.25F) {
         LANDING.impulse(-Math.min(1.6F, -lastFall * 1.3F));
      }

      wasOnGround = var8;
      lastFall = (float)var1.field_1351;
      LANDING.target(0.0F).update(dt);
      boolean var9 = Math.abs(var3) + Math.abs(var4) < 0.02F && var6 == 0.0F && !var0.method_6115();
      BREATH.target(var9 && var7 < 0.05F ? 1.0F : 0.0F).update(dt * 0.6F);
   }

   private static void demo() {
      DEMO_WALK.target(demoWalk ? 1.0F : 0.0F).update(dt);
      if (DEMO_WALK.value() > 0.001F) {
         demoWalkDistance = demoWalkDistance + dt * 2.6F * DEMO_WALK.value();
      }

      if (demoSwing) {
         demoSwingTimer = demoSwingTimer - dt;
         if (demoSwingTimer <= 0.0F) {
            hitOnce();
            demoSwingTimer = Math.max(1.05F, hitCooldown / 20.0F + 0.45F);
         }
      }
   }

   public static void onSwing(class_1268 var0, int var1) {
      if (frozen < 0.0F) {
         startSwing(var0, var1);
      }
   }

   private static void startSwing(class_1268 var0, int var1) {
      q var2 = module();
      float var3 = Math.max(1, var1) * 0.05F / var2.swingSpeed.floatValue();
      track(var0).push(clock, var3, var2.swingStyle(), var2.swingAmount.floatValue());
   }

   private static m track(class_1268 var0) {
      return var0 == class_1268.field_5808 ? MAIN : OFF;
   }

   public static void swingAt(class_1268 var0, boolean var1, double var2, c.j var4) {
      if (frozen >= 0.0F) {
         q var5 = module();
         float var6 = Math.max(0.0F, frozen - (float)(clock - var2) / 0.3F);
         if (var0 == class_1268.field_5808) {
            if (var1) {
               var5.swingStyle().arm(var6, var5.swingAmount.floatValue(), var4);
            } else {
               var5.swingStyle().item(var6, var5.swingAmount.floatValue(), var4);
            }
         } else {
            var4.rest(45.0F);
         }
      } else {
         track(var0).evaluate(var2, var1, var4);
      }
   }

   public static boolean swingingWithin(class_1268 var0, float var1) {
      return frozen >= 0.0F ? var0 == class_1268.field_5808 : track(var0).within(clock, var1);
   }

   public static class_1268 lastSwung() {
      return OFF.lastStart() > MAIN.lastStart() ? class_1268.field_5810 : class_1268.field_5808;
   }

   public static float swingSeconds(class_1268 var0) {
      float var1 = track(var0).lastDuration();
      return var1 > 0.0F ? var1 : 0.3F / module().swingSpeed.floatValue();
   }

   public static void beginHands(class_4587 var0, float var1, class_746 var2) {
      if (active()) {
         q var3 = module();
         class_310 var4 = class_310.method_1551();
         class_1297 var5 = var4.method_1560();
         boolean var6 = (Boolean)var4.field_1690.method_42448().method_41753() && var5 instanceof class_742;
         if (var6) {
            class_11902 var7 = ((class_742)var5).method_74192();
            float var8 = var7.method_74205(var1);
            float var9 = var7.method_74204(var1);
            float var10 = 1.0F + (var3.bobbing.floatValue() - 1.0F) * fade;
            if (Math.abs(var10 - 1.0F) > 0.001F && var9 > 0.0F) {
               Matrix4f var11 = bob(new Matrix4f(), var8, var9, 1.0F).invert();
               var0.method_34425(bob(var11, var8, var9, var10));
            }

            float var23 = DEMO_WALK.value();
            if (var23 > 0.001F) {
               var0.method_34425(bob(new Matrix4f(), demoWalkDistance, 0.1F * var23, var10));
            }
         }

         float var19 = var3.momentum.floatValue() * fade;
         float var20 = var3.breathing.floatValue() * fade * BREATH.value();
         float var21 = (float)clock;
         float var22 = STRAFE.value();
         float var24 = FORWARD.value();
         float var12 = RISE.value();
         float var13 = LANDING.value();
         float var14 = -var22 * 0.16F * var19;
         float var15 = (-var12 * 0.05F + var13 * 0.05F - var24 * 0.05F) * var19 + var20 * 0.01F * (float)Math.sin(var21 * 1.75F);
         float var16 = var24 * 0.14F * var19;
         float var17 = var22 * 18.0F * var19;
         float var18 = (var13 * 5.0F + var12 * 3.0F) * var19 + var20 * 1.1F * (float)Math.sin(var21 * 1.75F - 0.9F);
         if (Math.abs(var14) + Math.abs(var15) + Math.abs(var16) + Math.abs(var17) + Math.abs(var18) > 1.0E-5F) {
            var0.method_46416(var14, var15, var16);
            var0.method_46416(0.0F, -0.55F, -0.72F);
            var0.method_22907(class_7833.field_40718.rotationDegrees(var17));
            var0.method_22907(class_7833.field_40714.rotationDegrees(var18));
            var0.method_46416(0.0F, 0.55F, 0.72F);
         }
      }
   }

   private static Matrix4f bob(Matrix4f var0, float var1, float var2, float var3) {
      float var4 = var2 * var3;
      float var5 = var1 * (float) Math.PI;
      var0.translate(class_3532.method_15374(var5) * var4 * 0.5F, -Math.abs(class_3532.method_15362(var5) * var4), 0.0F);
      var0.rotate(class_7833.field_40718.rotationDegrees(class_3532.method_15374(var5) * var4 * 3.0F));
      var0.rotate(class_7833.field_40714.rotationDegrees(Math.abs(class_3532.method_15362(var5 - 0.2F) * var4) * 5.0F));
      return var0;
   }

   public static float swayPitch(float var0) {
      return active() ? class_3532.method_16439(fade, var0, lagPitch * 0.1F * module().sway.floatValue()) : var0;
   }

   public static float swayYaw(float var0) {
      return active() ? class_3532.method_16439(fade, var0, lagYaw * 0.1F * module().sway.floatValue()) : var0;
   }

   public static void place(class_4587 var0, class_1268 var1, int var2) {
      if (active()) {
         float[] var3 = var1 == class_1268.field_5808 ? mainShown : offShown;
         float var4 = var3[0] * fade;
         float var5 = var3[1] * fade;
         float var6 = var3[2] * fade;
         float var7 = var3[3] * fade;
         float var8 = var3[4] * fade;
         float var9 = var3[5] * fade;
         float var10 = 1.0F + (var3[6] - 1.0F) * fade;
         if (!(Math.abs(var4) + Math.abs(var5) + Math.abs(var6) + Math.abs(var7) + Math.abs(var8) + Math.abs(var9) + Math.abs(var10 - 1.0F) < 1.0E-5F)) {
            var0.method_46416(var2 * var4, var5, -var6);
            float var11 = var2 * 0.56F;
            var0.method_46416(var11, -0.52F, -0.72F);
            var0.method_22907(class_7833.field_40716.rotationDegrees(-var2 * var8));
            var0.method_22907(class_7833.field_40714.rotationDegrees(-var7));
            var0.method_22907(class_7833.field_40718.rotationDegrees(-var2 * var9));
            var0.method_22905(var10, var10, var10);
            var0.method_46416(-var11, 0.52F, 0.72F);
         }
      }
   }

   public static Matrix4f placement(class_1268 var0, int var1, float var2, Matrix4f var3) {
      var3.identity();
      if (!active()) {
         return var3;
      } else {
         float[] var4 = var0 == class_1268.field_5808 ? mainShown : offShown;
         float var5 = fade * var2;
         float var6 = 1.0F + (var4[6] - 1.0F) * var5;
         float var7 = var1 * 0.56F;
         return var3.translate(var1 * var4[0] * var5, var4[1] * var5, -var4[2] * var5)
            .translate(var7, -0.52F, -0.72F)
            .rotateY((float)Math.toRadians(-var1 * var4[4] * var5))
            .rotateX((float)Math.toRadians(-var4[3] * var5))
            .rotateZ((float)Math.toRadians(-var1 * var4[5] * var5))
            .scale(var6)
            .translate(-var7, 0.52F, 0.72F);
      }
   }

   public static float equip(class_1268 var0, float var1) {
      if (active() && !(var1 <= 0.0F)) {
         q var2 = module();
         String var4 = var2.equip.get();

         float var3 = switch (var4) {
            case "Smooth" -> var1 * var1 * (3.0F - 2.0F * var1);
            case "Instant" -> 0.0F;
            default -> var1;
         };
         float[] var6 = var0 == class_1268.field_5808 ? mainShown : offShown;
         float var7 = (1.0F + Math.max(0.0F, var6[1]) * 1.6F) / Math.max(0.4F, var6[6]);
         return class_3532.method_16439(fade, var1, var3 * var7);
      } else {
         return var1;
      }
   }

   public static boolean instantSwitch() {
      return module().enabled() && module().equip.is("Instant");
   }

   public static boolean cooldownDip() {
      return !module().enabled() || module().cooldownDip.enabled();
   }

   public static boolean emptyHandShown() {
      return !module().enabled() || module().emptyHand.enabled();
   }

   public static boolean swingItem(class_4587 var0, class_1268 var1, int var2) {
      if (!swingsOwned()) {
         return false;
      } else {
         k.swingFrom(var0, var1, var2, false);
         swingAt(var1, false, clock, scratch);
         scratch.applyItem(var0, var2);
         return true;
      }
   }

   public static void armPose(class_4587 var0, class_1268 var1, int var2, float var3) {
      var0.method_46416(var2 * 0.64000005F, -0.6F + var3 * -0.6F, -0.71999997F);
      k.swingFrom(var0, var1, var2, true);
      swingAt(var1, true, clock, scratch);
      scratch.applyArm(var0, var2);
      var0.method_46416(var2 * -1.0F, 3.6F, 3.5F);
      var0.method_22907(class_7833.field_40718.rotationDegrees(var2 * 120.0F));
      var0.method_22907(class_7833.field_40714.rotationDegrees(200.0F));
      var0.method_22907(class_7833.field_40716.rotationDegrees(var2 * -135.0F));
      var0.method_46416(var2 * 5.6F, 0.0F, 0.0F);
   }

   public static class_1799 preview(class_1268 var0) {
      if (var0 != class_1268.field_5808) {
         return null;
      } else {
         return previewEmpty ? class_1799.field_8037 : preview;
      }
   }

   public static void setPreview(class_1799 var0) {
      preview = var0 != null && !var0.method_7960() ? var0 : null;
      previewEmpty = var0 != null && var0.method_7960();
   }

   public static void setDemoSwing(boolean var0) {
      if (var0 && !demoSwing) {
         demoSwingTimer = 0.25F;
      }

      demoSwing = var0;
   }

   public static boolean demoSwing() {
      return demoSwing;
   }

   public static void setDemoWalk(boolean var0) {
      demoWalk = var0;
   }

   public static boolean demoWalk() {
      return demoWalk;
   }

   public static void hitOnce() {
      class_746 var0 = class_310.method_1551().field_1724;
      if (var0 != null) {
         class_1799 var1 = preview(class_1268.field_5808);
         if (var1 == null) {
            startSwing(class_1268.field_5808, ((M1533)var0).uwuclient$swingDuration());
            hitCooldown = var0.method_7279();
         } else {
            startSwing(class_1268.field_5808, swingTicks(var0, var1));
            hitCooldown = cooldownTicks(var0, var1);
         }

         hitAt = clock;
      }
   }

   private static int swingTicks(class_746 var0, class_1799 var1) {
      int var2 = var1.method_75218().comp_4976();
      if (class_1292.method_5576(var0)) {
         return var2 - (1 + class_1292.method_5575(var0));
      } else {
         class_1293 var3 = var0.method_6112(class_1294.field_5901);
         return var3 != null ? var2 + (1 + var3.method_5578()) * 2 : var2;
      }
   }

   private static float cooldownTicks(class_746 var0, class_1799 var1) {
      double var2 = ((class_9285)var1.method_58695(class_9334.field_49636, class_9285.field_49326))
         .method_57481(class_5134.field_23723, var0.method_45326(class_5134.field_23723), class_1304.field_6173);
      return (float)(20.0 / Math.max(0.05, var2));
   }

   public static float studioLowered(class_1799 var0) {
      double var1 = (clock - hitAt) / 0.05;
      if (var1 >= 0.0 && !(var1 > hitCooldown + 12.0)) {
         int var3 = (int)var1;
         boolean var4 = cooldownDip();
         float var5 = 1.0F;
         float var6 = 1.0F;

         for (int var7 = 0; var7 <= var3; var7++) {
            float var8 = Math.min(1.0F, (var7 + 1) / hitCooldown);
            var5 = var6;
            var6 += class_3532.method_15363((var4 ? var8 * var8 * var8 : 1.0F) - var6, -0.4F, 0.4F);
            if (var6 >= 1.0F && var7 + 1 >= hitCooldown) {
               if (var7 < var3) {
                  var5 = 1.0F;
               }
               break;
            }
         }

         float var9 = class_3532.method_16439((float)(var1 - var3), var5, var6);
         return class_310.method_1551().method_65386().method_75483(var0) * (1.0F - var9);
      } else {
         return 0.0F;
      }
   }

   public static void trace(float var0) {
      traceFrom = clock;
      traceUntil = clock + var0;
   }

   public static void traceLowered(float var0) {
      if (clock <= traceUntil) {
         qo.LOGGER.info("Hand trace {} ms: lowered {}", Math.round((clock - traceFrom) * 1000.0), String.format(Locale.ROOT, "%.4f", var0));
      }
   }

   public static void freeze(float var0) {
      frozen = var0;
   }

   public static float[] shown(class_1268 var0) {
      return var0 == class_1268.field_5808 ? mainShown : offShown;
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

}
