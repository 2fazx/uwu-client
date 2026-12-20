package dev.uwuclient.en;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import net.minecraft.class_10055;
import net.minecraft.class_10192;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_2848;
import net.minecraft.class_310;
import net.minecraft.class_4050;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_765;
import net.minecraft.class_9334;
import net.minecraft.class_2848.class_2849;
import net.minecraft.class_4587.class_4665;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class e {
   static final float ROOT_X = 1.6F;
   static final float ROOT_Y = 2.4F;
   static final float ROOT_Z = 2.25F;
   private static final t RIG = new t();
   private static final t.u INPUT = new t.u();
   private static final l MESH = new l();
   private static final y PALETTE = new y();
   private static final Vector3f ROOT = new Vector3f();
   private static final Vector3f V = new Vector3f();
   private static f trying;
   private static long tryingUntil;
   private static boolean built;
   private static f devDesign;
   private static float lastYaw;
   private static float yawRate;
   private static long lastYawNanos;
   private static final double[] DRAWN = new double[13];
   private static final double[] MEASURED = new double[12];
   private static long drawnNanos;

   private e() {
   }

   public static a module() {
      return dev.uwuclient.eb.y.WINGS;
   }

   public static boolean wears(class_10055 var0) {
      class_746 var1 = class_310.method_1551().field_1724;
      return module().enabled()
         && var1 != null
         && var0.field_53528 == var1.method_5628()
         && !var0.field_53333
         && !var0.field_53542
         && !var0.method_62613(class_4050.field_18078)
         && !B0.m86(var0);
   }

   public static boolean hidesElytra(class_10055 var0) {
      return module().elytra.enabled() && wears(var0);
   }

   public static f shown() {
      if (devDesign != null) {
         return devDesign;
      } else {
         return trying != null && System.nanoTime() < tryingUntil ? trying : module().selected();
      }
   }

   public static void tryOn(f var0) {
      trying = var0;
      tryingUntil = System.nanoTime() + 400000000L;
   }

   public static t rig() {
      return RIG;
   }

   public static void preview(t.b var0, float var1) {
      RIG.act(var0, var1);
   }

   static l update(class_10055 var0, int var1) {
      a var2 = module();
      f var3 = shown();
      read(var0, var3, var2);
      boolean var4 = RIG.advance(INPUT);
      if (!var4 && built) {
         return MESH;
      } else {
         built = true;
         boolean var5 = covered(var0.field_53418);
         boolean var6 = var0.field_53532 && var0.field_53520 != null && var0.field_53520.comp_1627() != null && !var5;
         ROOT.set(1.6F, 2.4F, 2.25F + (var5 ? 1.05F : 0.0F) + (var6 ? 0.9F : 0.0F));
         float var7 = var2.glow.get().floatValue() * darkness(var1);
         MESH.build(var3, RIG.left, RIG.right, ROOT, var2.size(), PALETTE.of(var3, var2.colour.get()), var7, RIG.time());
         return MESH;
      }
   }

   private static void read(class_10055 var0, f var1, a var2) {
      class_310 var3 = class_310.method_1551();
      t.u var4 = INPUT;
      class_1297 var5 = var3.field_1687 == null ? null : var3.field_1687.method_8469(var0.field_53528);
      class_243 var6 = var5 == null ? class_243.field_1353 : var5.method_18798();
      var4.ground = var5 == null || var5.method_24828();
      var4.flying = var5 instanceof class_746 var7 && var7.method_31549().field_7479;
      var4.sprint = var5 != null && var5.method_5624();
      var4.vy = (float)var6.field_1351;
      var4.speed = (float)Math.hypot(var6.field_1352, var6.field_1350);
      var4.elytra = var0.field_53411;
      var4.water = var0.field_53458 || var0.field_53412;
      var4.seated = var0.field_53413 || var0.method_62613(class_4050.field_18080);
      var4.crouch = var0.field_53410;
      var4.hurt = var0.field_53460;
      var4.pitch = var0.field_53448;
      var4.walk = var0.field_53450;
      var4.walkSpeed = var0.field_53451;
      var4.restOpen = var2.restsOpen();
      var4.flapOnJump = var2.flapOnJump();
      var4.kind = var1.kind;
      float var12 = (float)Math.toRadians(var0.field_53446);
      long var8 = System.nanoTime();
      float var10 = (float)(var8 - lastYawNanos) / 1.0E9F;
      if (lastYawNanos == 0L || var10 > 0.5F) {
         yawRate = 0.0F;
         lastYaw = var12;
         lastYawNanos = var8;
      } else if (var10 > 5.0E-4F) {
         float var11 = (float)Math.IEEEremainder(var12 - lastYaw, Math.PI * 2);
         yawRate = yawRate + (var11 / var10 - yawRate) * Math.min(1.0F, var10 * 12.0F);
         lastYaw = var12;
         lastYawNanos = var8;
      }

      var4.yawRate = yawRate;
   }

   private static float darkness(int var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      float var2 = class_765.method_24186(var0) / 15.0F;
      float var3 = class_765.method_24187(var0) / 15.0F;
      float var4 = var1 == null ? 1.0F : (var1.method_8597().comp_642() ? 1.0F - var1.method_8594() / 11.0F : 0.0F);
      float var5 = Math.max(var2, var3 * Math.max(0.0F, Math.min(1.0F, var4)));
      return 1.0F - 0.7F * var5;
   }

   private static boolean covered(class_1799 var0) {
      class_10192 var1 = (class_10192)var0.method_58694(class_9334.field_54196);
      return var1 != null
         && var1.comp_3174() == class_1304.field_6174
         && !var0.method_31574(class_1802.field_8833)
         && !var0.method_57826(class_9334.field_54197);
   }

   static void emitSurface(l var0, class_4665 var1, class_4588 var2, int var3, int var4) {
      int var5 = var0.quads();

      for (int var6 = 0; var6 < var5; var6++) {
         if ((var0.passes[var6] & 1) != 0) {
            for (int var7 = 0; var7 < 4; var7++) {
               int var8 = var6 * 4 + var7;
               var2.method_56824(var1, var0.pos[var8 * 3] / 16.0F, var0.pos[var8 * 3 + 1] / 16.0F, var0.pos[var8 * 3 + 2] / 16.0F)
                  .method_39415(var0.colour[var8] | 0xFF000000)
                  .method_22913(var0.uv[var8 * 2], var0.uv[var8 * 2 + 1])
                  .method_22922(var4)
                  .method_60803(var3)
                  .method_60831(var1, var0.nrm[var8 * 3], var0.nrm[var8 * 3 + 1], var0.nrm[var8 * 3 + 2]);
            }
         }
      }
   }

   static boolean emitGlow(l var0, class_4665 var1, class_4588 var2) {
      int var3 = var0.quads();
      boolean var4 = false;

      for (int var5 = 0; var5 < var3; var5++) {
         if ((var0.passes[var5] & 2) != 0) {
            int var6 = var5 * 4;
            int var7 = (var0.light[var6] | var0.light[var6 + 1] | var0.light[var6 + 2] | var0.light[var6 + 3]) >>> 24;
            if (var7 > 2) {
               var4 = true;

               for (int var8 = 0; var8 < 8; var8++) {
                  int var9 = var6 + (var8 < 4 ? var8 : (8 - var8) % 4);
                  var2.method_56824(var1, var0.pos[var9 * 3] / 16.0F, var0.pos[var9 * 3 + 1] / 16.0F, var0.pos[var9 * 3 + 2] / 16.0F)
                     .method_39415(var0.light[var9])
                     .method_22913(var0.uv[var9 * 2], var0.uv[var9 * 2 + 1])
                     .method_22922(class_4608.field_21444)
                     .method_60803(15728880)
                     .method_60831(var1, var0.nrm[var9 * 3], var0.nrm[var9 * 3 + 1], var0.nrm[var9 * 3 + 2]);
               }
            }
         }
      }

      return var4;
   }

   static boolean glows(l var0) {
      int var1 = var0.quads();

      for (int var2 = 0; var2 < var1; var2++) {
         if ((var0.passes[var2] & 2) != 0 && var0.light[var2 * 4] >>> 24 > 2) {
            return true;
         }
      }

      return false;
   }

   static void drawn(class_10055 var0, Matrix4f var1, l var2) {
      if (!i.drawing()) {
         class_243 var3 = class_310.method_1551().field_1773.method_19418().method_71156();

         for (int var4 = 0; var4 < 4; var4++) {
            float[] var5 = var4 < 2 ? var2.tips : var2.shoulders;
            int var6 = var4 & 1;
            var1.transformPosition(V.set(var5[var6 * 3] / 16.0F, var5[var6 * 3 + 1] / 16.0F, var5[var6 * 3 + 2] / 16.0F));
            double var7 = V.x + var3.field_1352;
            double var9 = V.y + var3.field_1351;
            double var11 = V.z + var3.field_1350;
            if (Math.abs(var7 - var0.field_53325) > 6.0 || Math.abs(var9 - var0.field_53326) > 6.0 || Math.abs(var11 - var0.field_53327) > 6.0) {
               return;
            }

            MEASURED[var4 * 3] = var7;
            MEASURED[var4 * 3 + 1] = var9;
            MEASURED[var4 * 3 + 2] = var11;
         }

         System.arraycopy(MEASURED, 0, DRAWN, 0, 12);
         DRAWN[12] = module().size();
         drawnNanos = System.nanoTime();
      }
   }

   public static boolean drawn(double[] var0) {
      if (drawnNanos != 0L && System.nanoTime() - drawnNanos <= 250000000L) {
         System.arraycopy(DRAWN, 0, var0, 0, DRAWN.length);
         return true;
      } else {
         return false;
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "act":
            RIG.act(t.b.valueOf(var1[1].toUpperCase(Locale.ROOT)), var1.length > 2 ? Float.parseFloat(var1[2]) : 2.5F);
            break;
         case "hold":
            n var6 = new n();
            var6.raise = (float)Math.toRadians(Float.parseFloat(var1[1]));
            var6.stroke = (float)Math.toRadians(Float.parseFloat(var1[2]));
            var6.fold = Float.parseFloat(var1[3]);
            var6.twist = var1.length > 4 ? (float)Math.toRadians(Float.parseFloat(var1[4])) : 0.0F;
            var6.fan = var1.length > 5 ? Float.parseFloat(var1[5]) : 0.0F;
            RIG.hold(var6);
            break;
         case "release":
            RIG.hold(null);
            break;
         case "knob":
         case "grab":
         case "drag":
         case "let":
            g.dev(var1);
            break;
         case "freeze":
            RIG.freeze(var1.length > 1 ? Float.parseFloat(var1[1]) : RIG.time());
            break;
         case "unfreeze":
            RIG.freeze(-1.0F);
            break;
         case "design":
            devDesign = var1[1].equals("off") ? null : f.byLabel(var1[1]);
            break;
         case "elytra":
            class_746 var4 = class_310.method_1551().field_1724;
            if (var4 != null && var4.method_23668()) {
               var4.field_3944.method_52787(new class_2848(var4, class_2849.field_12982));
            }
            break;
         case "dump":
            try {
               w.dump(Path.of("wings-atlas"));
               qo.LOGGER.info("Wings: atlases saved to wings-atlas/");
            } catch (IOException var5) {
               qo.LOGGER.error("Wings: could not save the atlases", var5);
            }
            break;
         default:
            qo.LOGGER
               .info(
                  "Wings: design {} ready {} quads {} left raise {} stroke {} fold {} tip {} {} {}",
                  new Object[]{
                     shown().label,
                     w.ready(),
                     MESH.quads(),
                     Math.toDegrees(RIG.left.raise),
                     Math.toDegrees(RIG.left.stroke),
                     RIG.left.fold,
                     DRAWN[0],
                     DRAWN[1],
                     DRAWN[2]
                  }
               );
      }
   }
}
