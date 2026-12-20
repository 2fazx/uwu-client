package dev.uwuclient.e8;

import dev.uwuclient.qo;
import dev.uwuclient.e8.x.d;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_10055;
import net.minecraft.class_1297;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5218;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_638;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.class_572.class_573;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class j {
   private static final int NONE = 0;
   private static final int REMOVE = 1;
   private static final int PICKUP = 2;
   private static final double REACH = 6.0;
   private static e store;
   private static e.i state;
   private static class_638 level;
   private static String world = "";
   private static int action;
   private static int ticks;
   private static boolean frozen;
   private static class_243 hand;
   private static long handAt;
   private static class_243 webbedFrom;
   private static final Matrix4f M = new Matrix4f();
   private static final Vector3f V = new Vector3f();

   private j() {
   }

   public static boolean unmasked() {
      if (state == null) {
         return false;
      } else {
         return action != 0 ? dev.uwuclient.e8.x.r.bare(move(), time(partial())) : state.drop != null;
      }
   }

   static boolean active() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && dev.uwuclient.eb.y.SKINS_3D.enabled()
         && dev.uwuclient.eb.y.SKINS_3D.preset() == g.SPIDERMAN
         && g.spiderTexture(var0.field_1724.method_52814().comp_1626().comp_3627());
   }

   public static boolean onKey(int var0) {
      class_310 var1 = class_310.method_1551();
      if (dev.uwuclient.eb.y.SKINS_3D.maskKey.matches(var0) && var1.field_1755 == null && var1.method_18506() == null && active()) {
         use();
         return true;
      } else {
         return false;
      }
   }

   private static void use() {
      if (state != null && action == 0) {
         class_310 var0 = class_310.method_1551();
         if (state.drop == null) {
            action = 1;
         } else {
            n var1 = state.drop;
            boolean var2 = state.dimension.equals(dimension());
            class_243 var3 = new class_243(var1.x, var1.y + 0.05, var1.z);
            double var4 = var2 ? var0.field_1724.method_73189().method_1022(var3) : Double.POSITIVE_INFINITY;
            if (!var2 || var4 > 6.0 || !inSight(var3)) {
               var0.field_1724
                  .method_7353(
                     var2
                        ? class_2561.method_43469("uwuclient.spiderman.mask_distance", new Object[]{Math.round(var4)})
                        : class_2561.method_43471("uwuclient.spiderman.mask_other_dimension"),
                     true
                  );
               return;
            }

            if (!var1.resting) {
               return;
            }

            action = 2;
            webbedFrom = var3;
         }

         ticks = 0;
      }
   }

   private static boolean inSight(class_243 var0) {
      class_310 var1 = class_310.method_1551();
      class_243 var2 = var1.field_1724.method_33571();
      class_3965 var3 = var1.field_1687.method_17742(new class_3959(var2, var0, class_3960.field_17558, class_242.field_1348, var1.field_1724));
      return var3.method_17783() == class_240.field_1333 || var3.method_17784().method_1025(var0) < 0.12249999999999998;
   }

   public static void tick(class_310 var0) {
      if (var0.field_1687 != null && var0.field_1724 != null) {
         if (var0.field_1687 != level) {
            enter(var0);
         }

         if (state != null && !var0.method_1493() && !frozen) {
            if (dev.uwuclient.eb.y.SKINS_3D.enabled() && dev.uwuclient.eb.y.SKINS_3D.preset() == g.SPIDERMAN) {
               i.get(g.SPIDER_FACE_TEXTURE, false);
               i.model(g.SPIDER_SHELL_MODEL);
               i.model(g.SPIDER_DROP_MODEL);
            }

            if (action != 0 && !active()) {
               cancelAction();
            }

            if (action == 1) {
               int var1 = ticks++;
               if (passed(var1, 0.3F)) {
                  cloth(0.35F, 0.85F);
               }

               if (passed(var1, 0.95F)) {
                  cloth(0.5F, 1.35F);
               }

               if (ticks >= at(1.85F) && state.drop == null) {
                  release(var0);
               }

               if (ticks >= at(2.3F)) {
                  action = 0;
               }
            } else if (action == 2) {
               int var3 = ticks++;
               if (passed(var3, 0.3F)) {
                  sound(class_3417.field_14596, 0.6F, 1.75F);
               }

               if (ticks >= at(0.6F) && state.drop != null) {
                  state.drop = null;
                  save();
                  cloth(0.45F, 1.6F);
                  if (qo.DEV) {
                     qo.LOGGER.info("Spider mask: webbed back into his hand");
                  }
               }

               if (passed(var3, 1.35F)) {
                  cloth(0.55F, 1.0F);
                  if (qo.DEV) {
                     qo.LOGGER.info("Spider mask: picked up and worn");
                  }
               }

               if (ticks >= at(1.95F)) {
                  action = 0;
                  webbedFrom = null;
               }
            }

            n var4 = state.drop;
            if (var4 != null
               && action != 2
               && state.dimension.equals(dimension())
               && var0.field_1687.method_22340(class_2338.method_49637(var4.x, var4.y, var4.z))) {
               boolean var2 = var4.resting;
               var4.tick((var1x, var3x, var5, var7, var9, var11) -> {
                  class_238 var13 = new class_238(var1x - 0.205, var3x, var5 - 0.27, var1x + 0.205, var3x + 0.075, var5 + 0.27);
                  class_243 var14 = class_1297.method_20736(null, new class_243(var7, var9, var11), var13, var0.field_1687, List.of());
                  return new n.e(var14.field_1352, var14.field_1351, var14.field_1350);
               });
               if (var4.y < var0.field_1687.method_31607() - 32) {
                  state.drop = null;
                  action = 0;
                  save();
               } else if (var2 != var4.resting) {
                  save();
                  if (qo.DEV && var4.resting) {
                     qo.LOGGER.info("Spider mask: resting at {},{},{}", new Object[]{var4.x, var4.y, var4.z});
                  }
               }
            }
         }
      } else {
         if (level != null) {
            leave();
         }
      }
   }

   private static void release(class_310 var0) {
      class_243 var1 = palm(1.0F);
      double var2 = Math.toRadians(var0.field_1724.field_6283);
      class_243 var4 = new class_243(-Math.sin(var2) * 0.2, 0.13, Math.cos(var2) * 0.2);
      state.dimension = dimension();
      state.drop = new n(
         var1.field_1352,
         var1.field_1351 - 0.1,
         var1.field_1350,
         var4.field_1352,
         var4.field_1351,
         var4.field_1350,
         (float)Math.toRadians(-var0.field_1724.field_6283)
      );
      save();
      sound(class_3417.field_14873, 0.35F, 1.25F);
      if (qo.DEV) {
         qo.LOGGER.info("Spider mask: thrown in {} at {},{},{}", new Object[]{state.dimension, var1.field_1352, var1.field_1351, var1.field_1350});
      }
   }

   private static int at(float var0) {
      return Math.round(var0 * 20.0F);
   }

   private static boolean passed(int var0, float var1) {
      return var0 < at(var1) && var0 + 1 >= at(var1);
   }

   private static void cloth(float var0, float var1) {
      sound((class_3414)class_3417.field_14581.comp_349(), var0, var1);
   }

   private static void sound(class_3414 var0, float var1, float var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.field_1687 != null && var3.field_1724 != null) {
         var3.field_1687
            .method_8486(
               var3.field_1724.method_23317(),
               var3.field_1724.method_23320() - 0.2,
               var3.field_1724.method_23321(),
               var0,
               class_3419.field_15248,
               var1,
               var2,
               false
            );
      }
   }

   private static void enter(class_310 var0) {
      cancelAction();
      String var1;
      if (var0.method_1576() != null) {
         var1 = "singleplayer:" + var0.method_1576().method_27050(class_5218.field_24188).toAbsolutePath().normalize();
      } else if (var0.method_1558() != null) {
         var1 = "server:" + var0.method_1558().field_3761.trim().toLowerCase(Locale.ROOT);
      } else {
         var1 = "connection:" + var0.field_1724.field_3944.method_48296().method_10755();
      }

      try {
         var1 = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(var1.getBytes(StandardCharsets.UTF_8)));
         if (store == null) {
            store = new e(FabricLoader.getInstance().getConfigDir().resolve("uwuclient/spiderman-masks.json"));

            try {
               store.load();
            } catch (IOException var3) {
               qo.LOGGER.warn("Could not read costume masks", var3);
            }
         }

         if (!var1.equals(world)) {
            save();
            world = var1;
            state = store.world(world);
         }

         level = var0.field_1687;
      } catch (NoSuchAlgorithmException var4) {
         throw new IllegalStateException(var4);
      }
   }

   private static String dimension() {
      return level == null ? "" : level.method_27983().method_29177().toString();
   }

   public static void cancelAction() {
      action = 0;
      ticks = 0;
      frozen = false;
      webbedFrom = null;
   }

   public static void leave() {
      cancelAction();
      save();
      level = null;
      state = null;
      world = "";
      hand = null;
   }

   private static void save() {
      if (store != null) {
         try {
            store.save();
         } catch (IOException var1) {
            qo.LOGGER.warn("Could not save costume masks", var1);
         }
      }
   }

   private static int move() {
      return action == 1 ? 1 : (action == 2 ? 2 : 0);
   }

   private static float time(float var0) {
      return (ticks + (frozen ? 0.0F : var0)) / 20.0F;
   }

   private static float partial() {
      return class_310.method_1551().method_61966().method_60637(false);
   }

   static void extract(class_10055 var0, dev.uwuclient.e8.x.n var1) {
      if (action != 0 && state != null) {
         var1.mask = move();
         var1.maskTime = time(partial());
         float var2 = var1.maskTime;
         boolean var3 = action == 1 ? var2 < 2.0F : var2 < 1.7F;
         boolean var4 = action == 2 && var2 > 0.6F && var2 < 1.7F;
         if (var3) {
            var0.field_55305.method_65605();
            var0.field_63601 = class_1799.field_8037;
            var0.field_55304 = class_573.field_3409;
            var1.rightFree = var0.field_63604 <= 0.0F || var0.field_53408 != class_1306.field_6183;
         }

         if (var4) {
            var0.field_55307.method_65605();
            var0.field_63602 = class_1799.field_8037;
            var0.field_55306 = class_573.field_3409;
            var1.leftFree = var0.field_63604 <= 0.0F || var0.field_53408 != class_1306.field_6182;
         }

         n var5 = state.drop;
         if (action == 2 && var5 != null) {
            class_243 var6 = new class_243(var0.field_53325, var0.field_53326 + 1.3 * var0.field_53453, var0.field_53327);
            Vector3f var7 = toModel(new class_243(var5.x, var5.y + 0.05, var5.z).method_1020(var6), var0.field_53446).normalize();
            var1.maskDir[0] = var7.x;
            var1.maskDir[1] = var7.y;
            var1.maskDir[2] = var7.z;
            var1.maskYaw = Math.clamp((float)Math.atan2(-var7.x, -var7.z), -1.1F, 1.1F);
            var1.maskPitch = Math.clamp((float)Math.atan2(var7.y, Math.hypot(var7.x, var7.z)), -0.6F, 1.0F);
         }
      }
   }

   static void attach(class_591 var0, class_10055 var1, dev.uwuclient.e8.x.r.e var2, d var3, Vector3f var4) {
      class_310 var5 = class_310.method_1551();
      if (var5.field_1724 != null && var1.field_53528 == var5.field_1724.method_5628()) {
         if (var2.shown) {
            r.c var6 = i.model(var2.folded ? g.SPIDER_DROP_MODEL : g.SPIDER_SHELL_MODEL);
            if (var6 != null) {
               class_630 var7 = var0.field_3394;
               ((dev.uwuclient.e8.y)(Object)var7).uwuclient$voxels(var6.layers[0]);
               var7.field_3665 = true;
               var7.field_3657 = var2.x;
               var7.field_3656 = var2.y;
               var7.field_3655 = var2.z;
               var7.field_3654 = var2.xRot;
               var7.field_3675 = var2.yRot;
               var7.field_3674 = var2.zRot;
               var7.field_37938 = var2.xScale;
               var7.field_37939 = var2.yScale;
               var7.field_37940 = var2.zScale;
            }
         }

         byte var27 = 6;
         M.translation(var3.x[var27], var3.y[var27], var3.z[var27])
            .rotateZYX(var3.zRot[var27], var3.yRot[var27], var3.xRot[var27])
            .transformPosition(V.set(var4));
         double var28 = -V.x / 16.0F * 0.9375;
         double var9 = -(V.y / 16.0F - 1.501) * 0.9375;
         double var11 = V.z / 16.0F * 0.9375;
         double var13 = Math.toRadians(180.0F - var1.field_53446);
         double var15 = Math.cos(var13);
         double var17 = Math.sin(var13);
         double var19 = var28 * var15 + var11 * var17;
         double var21 = -var28 * var17 + var11 * var15;
         double var23 = var1.field_53453;
         double var25 = var1.field_53410 ? -0.125 * var23 : 0.0;
         hand = new class_243(var1.field_53325 + var19 * var23, var1.field_53326 + var25 + var9 * var23, var1.field_53327 + var21 * var23);
         handAt = System.nanoTime();
      }
   }

   private static Vector3f toModel(class_243 var0, float var1) {
      double var2 = -Math.toRadians(180.0F - var1);
      double var4 = Math.cos(var2);
      double var6 = Math.sin(var2);
      double var8 = var0.field_1352 * var4 + var0.field_1350 * var6;
      double var10 = -var0.field_1352 * var6 + var0.field_1350 * var4;
      return new Vector3f((float)(-var8), (float)(-var0.field_1351), (float)var10);
   }

   private static class_243 palm(float var0) {
      class_310 var1 = class_310.method_1551();
      if (hand != null && System.nanoTime() - handAt < 150000000L) {
         return hand;
      } else {
         class_243 var2 = forward();
         class_243 var3 = new class_243(-var2.field_1350, 0.0, var2.field_1352);
         class_243 var4 = var1.field_1724
            .method_30950(var0)
            .method_1031(0.0, (var1.field_1724.method_18276() ? 1.05 : 1.3) * size(), 0.0)
            .method_1019(var2.method_1021(0.45))
            .method_1019(var3.method_1021(-0.25));
         class_243 var5 = var1.field_1724.method_5836(var0);
         class_3965 var6 = var1.field_1687.method_17742(new class_3959(var5, var4, class_3960.field_17558, class_242.field_1348, var1.field_1724));
         return var6.method_17783() != class_240.field_1333 ? var5.method_35590(var6.method_17784(), 0.45) : var4;
      }
   }

   public static void handPose(class_630 var0) {
      if (action != 0 && active()) {
         float var1 = time(partial());
         if (action == 1) {
            float var2 = hold(var1 / 0.95F, 0.3F, 0.25F);
            var0.field_3654 -= 1.1F * var2;
            var0.field_3674 -= 0.25F * var2;
            float var3 = hold((var1 - 1.6F) / 0.5F, 0.4F, 0.6F);
            var0.field_3654 -= 0.5F * var3;
         } else {
            float var5 = hold(var1 / 0.6F, 0.3F, 0.3F);
            var0.field_3654 -= 0.35F * var5;
            float var4 = hold((var1 - 0.6F) / 1.35F, 0.3F, 0.35F);
            var0.field_3654 -= 1.0F * var4;
            var0.field_3674 -= 0.2F * var4;
         }
      }
   }

   private static float hold(float var0, float var1, float var2) {
      if (var0 <= 0.0F || var0 >= 1.0F) {
         return 0.0F;
      } else if (var0 < var1) {
         return smooth(var0 / var1);
      } else {
         return var0 > 1.0F - var2 ? smooth((1.0F - var0) / var2) : 1.0F;
      }
   }

   private static float smooth(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   static boolean resting() {
      return action == 0 && state != null && state.drop != null && state.drop.resting;
   }

   static j.y visual(float var0) {
      class_310 var1 = class_310.method_1551();
      if (state != null && var1.field_1724 != null) {
         n var2 = state.drop;
         if (var2 != null && state.dimension.equals(dimension())) {
            if (action == 2) {
               float var3 = time(var0);
               float var4 = 0.34F;
               if (var3 >= 0.6F) {
                  return null;
               }

               if (var3 >= var4) {
                  float var5 = Math.clamp((var3 - var4) / (0.6F - var4), 0.0F, 1.0F);
                  return new j.y(false, flight(var5, var0), var2.yaw + 5.5F * var5, -1.3F * var5, 0.6F * (float)Math.sin(Math.PI * var5), 1.0F);
               }
            }

            return new j.y(
               false,
               new class_243(lerp(var2.oldX, var2.x, var0), lerp(var2.oldY, var2.y, var0), lerp(var2.oldZ, var2.z, var0)),
               (float)lerp(var2.oldYaw, var2.yaw, var0),
               (float)lerp(var2.oldPitch, var2.pitch, var0),
               (float)lerp(var2.oldRoll, var2.roll, var0),
               1.0F
            );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static class_243 flight(float var0, float var1) {
      class_243 var2 = webbedFrom != null ? webbedFrom : new class_243(state.drop.x, state.drop.y, state.drop.z);
      class_243 var3 = palm(var1).method_1031(0.0, -0.12, 0.0);
      float var4 = 1.0F - (1.0F - var0) * (1.0F - var0);
      class_243 var5 = var2.method_35590(var3, 0.5).method_1031(0.0, 0.35 + 0.08 * var2.method_1022(var3), 0.0);
      class_243 var6 = var2.method_35590(var5, var4);
      class_243 var7 = var5.method_35590(var3, var4);
      return var6.method_35590(var7, var4);
   }

   static j.f web(float var0) {
      if (action == 2 && state != null && state.drop != null) {
         float var1 = time(var0);
         if (!(var1 < 0.3F) && !(var1 > 0.65000004F)) {
            float var2 = 0.34F;
            float var3 = Math.clamp((var1 - 0.3F) / 0.04F, 0.0F, 1.0F);
            class_243 var4 = palm(var0);
            class_243 var5 = var1 < var2
               ? var4.method_35590(webbedFrom != null ? webbedFrom : var4, var3)
               : flight(Math.clamp((var1 - var2) / (0.6F - var2), 0.0F, 1.0F), var0);
            float var6 = 1.0F - Math.clamp((var1 - 0.6F) / 0.05F, 0.0F, 1.0F);
            return new j.f(var4, var5, var6);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private static double lerp(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static class_243 forward() {
      double var0 = Math.toRadians(class_310.method_1551().field_1724.field_6283);
      return new class_243(-Math.sin(var0), 0.0, Math.cos(var0));
   }

   private static double size() {
      return dev.uwuclient.eb.y.SKINS_3D.size.enabled() ? g.SPIDERMAN.height : 1.0;
   }

   public static void dev(String var0) {
      if (qo.DEV) {
         String[] var1 = var0.split(";");
         class_310 var2 = class_310.method_1551();
         String var3 = var1[0];
         switch (var3) {
            case "key":
               onKey(Integer.parseInt(var1[1]));
               break;
            case "log":
               qo.LOGGER
                  .info(
                     "Spider mask: world={} dimension={} bare={} action={} tick={} drop={}",
                     new Object[]{
                        world,
                        dimension(),
                        unmasked(),
                        action,
                        ticks,
                        state != null && state.drop != null
                           ? String.format(Locale.ROOT, "%.6f,%.6f,%.6f resting=%s", state.drop.x, state.drop.y, state.drop.z, state.drop.resting)
                           : "none"
                     }
                  );
               break;
            case "freeze":
               frozen = true;
               break;
            case "unfreeze":
               frozen = false;
               break;
            case "hold":
               if (state == null || var2.field_1724 == null) {
                  return;
               }

               boolean var7 = var1.length > 1 && var1[1].equals("on");
               if (var7 && state.drop == null) {
                  class_243 var6 = var2.field_1724.method_73189().method_1019(forward().method_1021(3.0));
                  state.drop = new n(var6.field_1352, Math.floor(var2.field_1724.method_23318()), var6.field_1350, 0.0, 0.0, 0.0, 0.0F);
                  state.drop.resting = true;
                  state.dimension = dimension();
               }

               if (var7) {
                  webbedFrom = new class_243(state.drop.x, state.drop.y + 0.05, state.drop.z);
               }

               action = var7 ? 2 : 1;
               ticks = Math.round(Float.parseFloat(var1.length > 2 ? var1[2] : "0") * 20.0F);
               frozen = true;
               break;
            case "reload":
               save();
               leave();
               store = null;
               if (var2.field_1687 != null && var2.field_1724 != null) {
                  enter(var2);
               }
               break;
            case "clear":
               cancelAction();
               if (state != null) {
                  state.drop = null;
                  save();
               }
               break;
            case "view":
               if (state == null || state.drop == null || var2.field_1724 == null || var2.method_1576() == null) {
                  return;
               }

               n var5 = state.drop;
               var2.field_1724.field_3944.method_45730(String.format(Locale.ROOT, "tp @s %.5f %.5f %.5f 0 45", var5.x, var5.y, var5.z - 1.25));
               break;
            default:
               qo.LOGGER.warn("Unknown spider mask verification action {}", var0);
         }
      }
   }

   record f(class_243 from, class_243 to, float strength) {
   }

   record y(boolean shell, class_243 position, float yaw, float pitch, float roll, float squash) {
   }
}
