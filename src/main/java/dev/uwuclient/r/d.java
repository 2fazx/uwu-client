package dev.uwuclient.r;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.m.x;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_12206;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1533;
import net.minecraft.class_1542;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_638;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class d {
   static final int MAX_BODIES = 64;
   private static final int MAX_MARKED = 192;
   private static final RenderStateDataKey<d.p> MARK = RenderStateDataKey.create(() -> "uwuclient:glass");
   private static final a WORLD = new a();
   private static final a HAND = new a();
   private static final Set<class_630> SKIN_LAYERS = Collections.newSetFromMap(new WeakHashMap<>());
   private static final float TRAVEL_WORLD = 0.32F;
   private static final float TRAVEL_HAND = 0.07F;
   private static final j WORLD_FRAME = new j();
   private static final j HAND_FRAME = new j();
   private static final float[] bodies = new float[512];
   private static final float[] handBody = new float[8];
   private static final float[] handBounds = new float[6];
   private static int slotCount = 1;
   private static int marked;
   private static long frame;
   private static boolean framed;
   private static boolean handFramed;
   private static int itemDepth;
   private static class_638 lastLevel;
   private static long lastNanos;
   private static float dt;
   private static final Matrix4f view = new Matrix4f();
   private static final Matrix4f handProjection = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static GpuBufferSlice fog;
   private static GpuTextureView opaqueDepth;
   private static final float[] tint = new float[]{1.0F, 1.0F, 1.0F};
   private static final float[] tintTarget = new float[3];
   private static float frost;
   private static float glow;
   private static float shimmer;
   private static boolean settled;
   private static final Vector3f right = new Vector3f(1.0F, 0.0F, 0.0F);
   private static final Vector3f up = new Vector3f(0.0F, 1.0F, 0.0F);
   private static final Vector3f back = new Vector3f(0.0F, 0.0F, 1.0F);
   static double frozenTime = -1.0;
   private static boolean keepDepth = true;
   static float sweep = -1.0F;
   private static boolean devHurt;
   private static String lastError;

   private d() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      if (!B0.m38()) {
         long var4 = System.nanoTime();
         dt = lastNanos != 0L && var4 - lastNanos < 500000000L ? (float)(var4 - lastNanos) / 1.0E9F : 0.0F;
         lastNanos = var4;
         frame++;
         WORLD.reset();
         opaqueDepth = null;
         slotCount = 1;
         marked = 0;
         itemDepth = 0;
         class_310 var6 = class_310.method_1551();
         z var7 = y.GLASS;
         if (var6.field_1687 != lastLevel) {
            lastLevel = var6.field_1687;
            settled = false;
         }

         framed = var7.enabled() && var6.field_1687 != null && !var6.field_1773.method_35765() && b.ready();
         if (!framed) {
            settled = false;
         } else {
            try {
               view.set(var1);
               class_243 var8 = var0.method_71156();
               camX = var8.field_1352;
               camY = var8.field_1351;
               camZ = var8.field_1350;
               fog = var3;
               Matrix4f var9 = new Matrix4f(var1).invert();
               var9.transformDirection(right.set(1.0F, 0.0F, 0.0F)).normalize();
               var9.transformDirection(up.set(0.0F, 1.0F, 0.0F)).normalize();
               var9.transformDirection(back.set(0.0F, 0.0F, 1.0F)).normalize();
               ease(var7);
               j var10 = WORLD_FRAME;
               var10.hand = false;
               var10.model.identity();
               var10.clip.set(var2).mul(var1);
               var10.clip.invert(var10.inverse);
               var10.up.set(0.0F, 1.0F, 0.0F);
               var10.right.set(right);
               var10.key.set(right).mul(-2.6F).add(up.x * 3.2F, up.y * 3.2F, up.z * 3.2F).add(back.x * 1.6F, back.y * 1.6F, back.z * 1.6F);
               var10.fill.set(right).mul(3.0F).add(up.x * 0.6F, up.y * 0.6F, up.z * 0.6F).add(back.x * 0.8F, back.y * 0.8F, back.z * 0.8F);
               var10.travel = 0.32F;
               var10.bodies = bodies;
               light(var6, var0, var10);
               var10.look(tint, frost, glow, shimmer);
            } catch (Throwable var11) {
               framed = false;
               fail(var11);
            }
         }
      }
   }

   private static void ease(z var0) {
      int var1 = var0.color.argb();
      tintTarget[0] = (var1 >> 16 & 0xFF) / 255.0F;
      tintTarget[1] = (var1 >> 8 & 0xFF) / 255.0F;
      tintTarget[2] = (var1 & 0xFF) / 255.0F;
      float var2 = settled ? 1.0F - (float)Math.exp(-dt * 6.0) : 1.0F;

      for (int var3 = 0; var3 < 3; var3++) {
         tint[var3] = tint[var3] + (tintTarget[var3] - tint[var3]) * var2;
      }

      frost = frost + (var0.frost.floatValue() - frost) * var2;
      glow = glow + (var0.glow.floatValue() - glow) * var2;
      shimmer = shimmer + ((var0.shimmer.enabled() ? 1.0F : 0.0F) - shimmer) * var2;
      settled = true;
   }

   private static void light(class_310 var0, class_4184 var1, j var2) {
      float[] var3 = var2.horizon;
      float[] var4 = var2.sky;
      float[] var5 = var2.sunColor;
      Vector3f var6 = var2.sun;
      float var9 = var1.method_55437();
      class_638 var10 = var0.field_1687;
      int var11 = (Integer)var1.method_75756().method_75689(class_12206.field_63746, var9);
      int var12 = (Integer)var1.method_75756().method_75689(class_12206.field_63742, var9);
      rgb(var12, var3);
      boolean var13 = var10 != null && var10.method_8597().comp_642();
      float var7;
      float var8;
      if (var13) {
         rgb(var11, var4);
         float var14 = (Float)var1.method_75756().method_75689(class_12206.field_64340, var9) * (float) (Math.PI / 180.0);
         var8 = class_3532.method_15363((Float)var1.method_75756().method_75689(class_12206.field_64346, var9), 0.0F, 1.0F);
         float var15 = class_3532.method_15362(var14);
         var6.set(-class_3532.method_15374(var14), var15, 0.0F).normalize();
         if (var15 > -0.08F) {
            float var16 = 1.0F - class_3532.method_15363(var15 / 0.35F, 0.0F, 1.0F);
            var7 = class_3532.method_15363((var15 + 0.08F) / 0.2F, 0.0F, 1.0F) * (1.0F - var10.method_8430(var9) * 0.85F);
            var5[0] = 1.0F;
            var5[1] = 0.94F - 0.22F * var16;
            var5[2] = 0.86F - 0.4F * var16;
         } else {
            var6.negate();
            var7 = 0.35F * class_3532.method_15363((-var15 - 0.08F) / 0.2F, 0.0F, 1.0F) * (1.0F - var10.method_8430(var9));
            var5[0] = 0.72F;
            var5[1] = 0.8F;
            var5[2] = 1.0F;
         }
      } else {
         System.arraycopy(var3, 0, var4, 0, 3);
         var8 = 0.0F;
         var7 = 0.0F;
      }

      var2.sunStrength = var7;
      var2.daylight = var8;
      var2.time = time();
      var2.sweep = sweep;
   }

   private static void rgb(int var0, float[] var1) {
      var1[0] = (var0 >> 16 & 0xFF) / 255.0F;
      var1[1] = (var0 >> 8 & 0xFF) / 255.0F;
      var1[2] = (var0 & 0xFF) / 255.0F;
   }

   static float time() {
      double var0 = frozenTime >= 0.0 ? frozenTime : System.nanoTime() / 1.0E9;
      return (float)(var0 % 3600.0);
   }

   public static void playerModel(class_591 var0) {
      SKIN_LAYERS.add(var0.field_3394);
      SKIN_LAYERS.add(var0.field_3483);
      SKIN_LAYERS.add(var0.field_3484);
      SKIN_LAYERS.add(var0.field_3486);
      SKIN_LAYERS.add(var0.field_3482);
      SKIN_LAYERS.add(var0.field_3479);
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      if (framed && !var1.field_53333 && marked < 192 && !B0.m38() && !x.dissolving(var1) && !i.drawing()) {
         try {
            z var2 = y.GLASS;
            class_310 var3 = class_310.method_1551();
            boolean var4 = var2.items.enabled();
            boolean var5;
            if (!(var0 instanceof class_11890)) {
               if (var0 instanceof class_1542) {
                  if (!var4) {
                     return;
                  }

                  var5 = true;
               } else {
                  if (!var4 || !holdsItems(var0)) {
                     return;
                  }

                  var5 = false;
               }
            } else {
               var5 = var0 == var3.field_1724 ? var2.self.enabled() || B0.m106(var2) : var2.players.enabled();
               if (!var5 && (!var4 || !holdsItems(var0))) {
                  return;
               }
            }

            marked++;
            int var6 = slotCount < 64 ? slotCount++ : 0;
            if (var6 > 0) {
               int var7 = var6 * 8;
               float var8 = var1.field_53330 * 0.5F;
               bodies[var7] = (float)(var1.field_53325 - camX);
               bodies[var7 + 1] = (float)(var1.field_53326 + var8 - camY);
               bodies[var7 + 2] = (float)(var1.field_53327 - camZ);
               bodies[var7 + 3] = Math.max(0.2F, Math.max(var1.field_53329, var1.field_53330) * 0.5F + 0.05F);
               bodies[var7 + 4] = hurt(var0);
               bodies[var7 + 5] = hash(var0.method_5628());
               bodies[var7 + 6] = var0 instanceof class_1542 ? 1.0F : 0.0F;
               bodies[var7 + 7] = 0.0F;
            }

            var1.setData(MARK, new d.p(frame, var6, var5, var4));
         } catch (Throwable var9) {
            fail(var9);
         }
      }
   }

   private static boolean holdsItems(class_1297 var0) {
      return var0 instanceof class_1309 var2
         ? !var2.method_6047().method_7960() || !var2.method_6079().method_7960()
         : var0 instanceof class_1533 var1 && !var1.method_6940().method_7960();
   }

   private static float hurt(class_1297 var0) {
      if (devHurt) {
         return 1.0F;
      } else if (var0 instanceof class_1309 var1 && var1.field_6235 > 0) {
         float var2 = class_310.method_1551().method_61966().method_60637(false);
         float var3 = (var1.field_6235 - var2) / Math.max(1, var1.field_6254);
         return class_3532.method_15363(var3, 0.0F, 1.0F);
      } else {
         return 0.0F;
      }
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      d.p var2 = (d.p)var0.getData(MARK);
      return (class_11659)(var2 != null && var2.frame == frame && framed && !B0.m38() && !i.drawing()
         ? new l(var1, var1, WORLD, var2.slot, var2.body, var2.items, y.GLASS.armour.enabled(), SKIN_LAYERS)
         : var1);
   }

   public static void enterItem() {
      itemDepth++;
   }

   public static void exitItem() {
      if (itemDepth > 0) {
         itemDepth--;
      }
   }

   static boolean inItem() {
      return itemDepth > 0;
   }

   public static void hudProjection(int var0, int var1, float var2) {
      handProjection.setPerspective(var2 * (float) (Math.PI / 180.0), (float)var0 / var1, 0.05F, 100.0F);
   }

   public static void beginHands(int var0) {
      HAND.reset();
      z var1 = y.GLASS;
      class_310 var2 = class_310.method_1551();
      handFramed = var1.enabled() && (var1.self.enabled() || var1.items.enabled()) && var2.field_1687 != null && var2.field_1724 != null && b.ready();
      if (handFramed) {
         HAND_FRAME.model.set(RenderSystem.getModelViewMatrix());
         handBody[4] = var2.field_1724 != null && var2.field_1724.field_6235 > 0
            ? class_3532.method_15363(
               (var2.field_1724.field_6235 - var2.method_61966().method_60637(false)) / Math.max(1, var2.field_1724.field_6254), 0.0F, 1.0F
            )
            : 0.0F;
         handBody[5] = 0.37F;
         handBody[6] = 0.0F;
      }
   }

   public static class_11659 handCollector(class_11659 var0) {
      if (!handFramed) {
         return var0;
      } else {
         z var1 = y.GLASS;
         return new l(var0, var0, HAND, 0, var1.self.enabled(), var1.items.enabled(), var1.armour.enabled(), SKIN_LAYERS);
      }
   }

   private static void beforeTranslucent() {
      if (framed && !WORLD.isEmpty() && !B0.m38() && keepDepth) {
         try {
            class_276 var0 = class_310.method_1551().method_1522();
            if (var0.method_30278() != null) {
               opaqueDepth = b.WORLD.keepDepth(var0.method_30278(), var0.field_1482, var0.field_1481);
            }
         } catch (Throwable var1) {
            opaqueDepth = null;
            fail(var1);
         }
      }
   }

   public static void renderWorld() {
      boolean var0 = framed;
      framed = false;
      if (var0 && !WORLD.isEmpty() && !B0.m38()) {
         try {
            class_276 var1 = class_310.method_1551().method_1522();
            if (var1.method_30277() == null || var1.method_71639() == null) {
               return;
            }

            WORLD_FRAME.bodyCount = slotCount;
            b.WORLD
               .draw(
                  WORLD,
                  var1.method_30277(),
                  var1.method_71639(),
                  var1.field_1482,
                  var1.field_1481,
                  WORLD_FRAME,
                  opaqueDepth != null ? opaqueDepth : var1.method_71640(),
                  fog
               );
         } catch (Throwable var2) {
            fail(var2);
         }
      }
   }

   public static void renderHand() {
      boolean var0 = handFramed;
      handFramed = false;
      if (var0 && !HAND.isEmpty()) {
         try {
            class_276 var1 = class_310.method_1551().method_1522();
            if (var1.method_30277() == null || var1.method_71639() == null) {
               return;
            }

            j var2 = HAND_FRAME;
            var2.hand = true;
            var2.clip.set(handProjection);
            var2.clip.invert(var2.inverse);
            view.transformDirection(var2.up.set(0.0F, 1.0F, 0.0F)).normalize();
            var2.right.set(1.0F, 0.0F, 0.0F);
            var2.key.set(-0.9F, 1.05F, 0.45F);
            var2.fill.set(1.1F, 0.25F, 0.35F);
            view.transformDirection(var2.sun.set(WORLD_FRAME.sun)).normalize();
            var2.sunStrength = WORLD_FRAME.sunStrength;
            System.arraycopy(WORLD_FRAME.sunColor, 0, var2.sunColor, 0, 3);
            System.arraycopy(WORLD_FRAME.sky, 0, var2.sky, 0, 3);
            System.arraycopy(WORLD_FRAME.horizon, 0, var2.horizon, 0, 3);
            var2.daylight = WORLD_FRAME.daylight;
            var2.time = time();
            var2.sweep = sweep;
            var2.travel = 0.07F;
            var2.look(tint, frost, glow, shimmer);
            handMiddle(var2.model);
            var2.bodies = handBody;
            var2.bodyCount = 1;
            b.HAND.draw(HAND, var1.method_30277(), var1.method_71639(), var1.field_1482, var1.field_1481, var2, null, null);
         } catch (Throwable var3) {
            fail(var3);
         }
      }
   }

   private static void handMiddle(Matrix4f var0) {
      float[] var1 = HAND.data();
      Vector4f var2 = new Vector4f();
      handBounds[0] = handBounds[1] = handBounds[2] = Float.POSITIVE_INFINITY;
      handBounds[3] = handBounds[4] = handBounds[5] = Float.NEGATIVE_INFINITY;

      for (int var3 = 0; var3 < HAND.vertices(); var3++) {
         int var4 = var3 * 12;
         var0.transform(var2.set(var1[var4], var1[var4 + 1], var1[var4 + 2], 1.0F));
         handBounds[0] = Math.min(handBounds[0], var2.x);
         handBounds[1] = Math.min(handBounds[1], var2.y);
         handBounds[2] = Math.min(handBounds[2], var2.z);
         handBounds[3] = Math.max(handBounds[3], var2.x);
         handBounds[4] = Math.max(handBounds[4], var2.y);
         handBounds[5] = Math.max(handBounds[5], var2.z);
      }

      handBody[0] = (handBounds[0] + handBounds[3]) * 0.5F;
      handBody[1] = (handBounds[1] + handBounds[4]) * 0.5F;
      handBody[2] = (handBounds[2] + handBounds[5]) * 0.5F;
      float var6 = handBounds[3] - handBounds[0];
      float var7 = handBounds[4] - handBounds[1];
      float var5 = handBounds[5] - handBounds[2];
      handBody[3] = Math.max(0.1F, 0.5F * (float)Math.sqrt(var6 * var6 + var7 * var7 + var5 * var5));
   }

   static void look(j var0) {
      if (!settled) {
         ease(y.GLASS);
         settled = false;
      }

      var0.look(tint, frost, glow, shimmer);
      var0.sweep = sweep;
   }

   static void clear() {
      WORLD.reset();
      HAND.reset();
      framed = false;
      handFramed = false;
   }

   static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client glass failed", var0);
      }
   }

   static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (var1 & 65535) / 65536.0F;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "freeze":
            frozenTime = var1.length > 1 ? Double.parseDouble(var1[1]) : 1.0;
            break;
         case "unfreeze":
            frozenTime = -1.0;
            break;
         case "hurt":
            devHurt = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "sweep":
            sweep = var1.length > 1 ? Float.parseFloat(var1[1]) : -1.0F;
            break;
         case "keepdepth":
            keepDepth = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "timing":
            b.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER
               .info(
                  "Glass: {} marked, {} slots, {} world vertices in {} runs, {} hand vertices, depth kept before translucent: {}; frost {}, glow {}, tint {} {} {}",
                  new Object[]{
                     marked, slotCount, WORLD.vertices(), WORLD.runs().size(), HAND.vertices(), opaqueDepth != null, frost, glow, tint[0], tint[1], tint[2]
                  }
               );
      }
   }

   static {
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> beforeTranslucent());
   }

   private record p(long frame, int slot, boolean body, boolean items) {
   }
}
