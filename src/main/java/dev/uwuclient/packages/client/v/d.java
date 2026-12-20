package dev.uwuclient.packages.client.v;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.mixin.M1618;
import dev.uwuclient.packages.client.oj.o;
import dev.uwuclient.packages.client.qs.f;
import dev.uwuclient.v.x;
import net.minecraft.class_12076;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2874.class_12326;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class d {
   static final int MAX_SCANS = 4;
   private static final float FRONT_SPEED = 18.0F;
   private static final float FRONT_GAIN = 1.5F;
   private static final float SCAN_SPEED = 26.0F;
   static final float SCAN_REACH = 72.0F;
   private static final float GLITCH_TIME = 0.42F;
   static final Matrix4f viewProj = new Matrix4f();
   static final Matrix4f inverse = new Matrix4f();
   static final Vector3f right = new Vector3f();
   static final Vector3f up = new Vector3f();
   static float yaw;
   private static final Vector4f row = new Vector4f();
   static float focal;
   static double camX;
   static double camY;
   static double camZ;
   static GpuBufferSlice fog;
   private static boolean framed;
   static boolean shaders;
   static float sunAngle;
   static float moonAngle;
   static boolean overworld = true;
   static double clock;
   private static long lastFrame;
   private static boolean frozen;
   static boolean visible;
   static double originX;
   static double originY;
   static double originZ;
   static float outer;
   static float inner;
   static float far = 256.0F;
   static final double[] scans = new double[16];
   private static double sinceScan;
   static float glitch;
   private static int lastHurtTime;
   static boolean targeting;
   static int targetX;
   static int targetY;
   static int targetZ;
   static float mining;
   static float targetAge;
   static float reality = 0.15F;
   static float glow = 0.7F;
   static float circuits = 1.0F;
   static float sky = 1.0F;
   static float porcelain = 0.0F;
   static float flight = 1.0F;
   private static boolean settled;
   private static class_638 lastLevel;
   private static String lastError;

   private d() {
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      if (!f.capturing()) {
         framed = visible || y.CYBERSPACE.enabled();
         if (framed) {
            viewProj.set(var2).mul(var1);
            viewProj.invert(inverse);
            var1.getRow(0, row);
            right.set(row.x, row.y, row.z).normalize();
            var1.getRow(1, row);
            up.set(row.x, row.y, row.z).normalize();
            var1.getRow(2, row);
            yaw = (float)Math.atan2(-row.z, -row.x);
            focal = var2.m11();
            class_243 var4 = var0.method_71156();
            camX = var4.field_1352;
            camY = var4.field_1351;
            camZ = var4.field_1350;
            fog = var3;
            shaders = o.inUse();
            if (shaders) {
               dev.uwuclient.f.h.want();
            }
         }
      }
   }

   public static boolean hidesClouds() {
      return visible && !f.capturing() && Math.min(outer, far) > 0.6F * far && inner < 0.6F * far;
   }

   public static void sky(class_12076 var0) {
      if (!f.capturing()) {
         sunAngle = var0.field_63091;
         moonAngle = var0.field_64465;
         overworld = var0.field_64464 == class_12326.field_64386;
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var2 != lastLevel) {
         lastLevel = var2;
         u.clear();
         if (visible && y.CYBERSPACE.enabled()) {
            outer = Float.MAX_VALUE;
            inner = 0.0F;
         }

         clearScans();
      }

      long var3 = System.nanoTime();
      float var5 = lastFrame == 0L ? 0.0F : Math.min((float)(var3 - lastFrame) / 1.0E9F, 0.1F);
      lastFrame = var3;
      if (var0 && var2 != null) {
         far = var1.field_1690.method_38521() * 16.0F + 48.0F;
         if (!frozen && !var1.method_1493()) {
            clock += var5;
            move(var5);
            waves(var5);
            x var6 = y.CYBERSPACE;
            boolean var7 = visible && var6.enabled() && var6.flight.get();
            u.update(var2, camX, camY, camZ, yaw, var5, var7);
         }

         hurt(var1.field_1724, var5);
         target(var1);
         ease(var5);
         if (!visible) {
            u.clear();
         } else {
            try {
               h.draw(var1);
            } catch (Throwable var8) {
               String var9 = var8.toString();
               if (!var9.equals(lastError)) {
                  lastError = var9;
                  qo.LOGGER.error("uwu client cyberspace failed", var8);
               }
            }
         }
      } else {
         if (!y.CYBERSPACE.enabled()) {
            visible = false;
         }

         lastFrame = 0L;
      }
   }

   private static void move(float var0) {
      boolean var1 = y.CYBERSPACE.enabled();
      if (var1) {
         if (!visible) {
            visible = true;
            origin();
            outer = 0.0F;
            inner = 0.0F;
            glitch = Math.max(glitch, 0.22F);
         } else if (inner > 0.0F) {
            inner = shrink(inner, var0);
         } else if (outer < Float.MAX_VALUE) {
            outer = grow(outer, var0);
            if (outer >= far) {
               outer = Float.MAX_VALUE;
            }
         }
      } else if (visible) {
         if (outer < far) {
            outer = shrink(outer, var0);
            if (outer <= 0.0F) {
               visible = false;
            }
         } else {
            if (inner <= 0.0F) {
               origin();
            }

            inner = grow(inner, var0);
            if (inner >= far) {
               visible = false;
               inner = 0.0F;
            }
         }
      }
   }

   private static float grow(float var0, float var1) {
      return var0 + (18.0F + 1.5F * var0) * var1;
   }

   private static float shrink(float var0, float var1) {
      float var2 = Math.min(var0, far);
      return Math.max(0.0F, var2 - (18.0F + 1.5F * var2) * var1);
   }

   private static void origin() {
      originX = camX;
      originY = camY;
      originZ = camZ;
   }

   private static void waves(float var0) {
      x var1 = y.CYBERSPACE;

      for (int var2 = 0; var2 < 4; var2++) {
         if (scans[var2 * 4 + 3] >= 0.0) {
            scans[var2 * 4 + 3] = scans[var2 * 4 + 3] + 26.0F * var0;
            if (scans[var2 * 4 + 3] > 72.0) {
               scans[var2 * 4 + 3] = -1.0;
            }
         }
      }

      boolean var3 = var1.enabled() && inner <= 0.0F && outer >= far;
      if (var3 && var1.scan.get()) {
         sinceScan += var0;
         if (sinceScan >= var1.interval.get()) {
            sinceScan = 0.0;
            scan(camX, camY - 1.2, camZ);
         }
      } else {
         sinceScan = 0.0;
      }
   }

   static void scan(double var0, double var2, double var4) {
      int var6 = 0;
      double var7 = -2.0;

      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = scans[var9 * 4 + 3];
         if (var10 < 0.0) {
            var6 = var9;
            break;
         }

         if (var10 > var7) {
            var7 = var10;
            var6 = var9;
         }
      }

      scans[var6 * 4] = var0;
      scans[var6 * 4 + 1] = var2;
      scans[var6 * 4 + 2] = var4;
      scans[var6 * 4 + 3] = 0.0;
      class_638 var12 = class_310.method_1551().field_1687;
      if (var12 != null && y.CYBERSPACE.flight.get()) {
         u.burst(var12, var0, var2 + 0.6, var4);
      }
   }

   private static void clearScans() {
      for (int var0 = 0; var0 < 4; var0++) {
         scans[var0 * 4 + 3] = -1.0;
      }

      sinceScan = 0.0;
   }

   private static void hurt(class_746 var0, float var1) {
      glitch = Math.max(0.0F, glitch - var1 / 0.42F);
      int var2 = var0 == null ? 0 : var0.field_6235;
      if (var2 > lastHurtTime && y.CYBERSPACE.enabled() && y.CYBERSPACE.glitch.get()) {
         glitch = 1.0F;
      }

      lastHurtTime = var2;
   }

   private static void target(class_310 var0) {
      class_239 var1 = var0.field_1765;
      boolean var2 = targeting;
      targeting = var1 instanceof class_3965 var3 && var1.method_17783() == class_240.field_1332 && !var0.field_1690.field_1842;
      if (!targeting) {
         mining = 0.0F;
      } else {
         class_2338 var5 = ((class_3965)var1).method_17777();
         if (!var2 || var5.method_10263() != targetX || var5.method_10264() != targetY || var5.method_10260() != targetZ) {
            targetAge = 0.0F;
         }

         targetX = var5.method_10263();
         targetY = var5.method_10264();
         targetZ = var5.method_10260();
         mining = 0.0F;
         if (var0.field_1761 != null) {
            M1618 var4 = (M1618)var0.field_1761;
            if (var5.equals(var4.uwuclient$destroyBlockPos())) {
               mining = Math.max(0.0F, Math.min(var4.uwuclient$destroyProgress(), 1.0F));
            }
         }
      }
   }

   private static void ease(float var0) {
      x var1 = y.CYBERSPACE;
      float var2 = settled ? 1.0F - (float)Math.exp(-var0 * 6.0) : 1.0F;
      settled = true;
      reality = reality + (var1.reality.floatValue() - reality) * var2;
      glow = glow + (var1.glow.floatValue() - glow) * var2;
      circuits = circuits + ((var1.circuits.get() ? 1.0F : 0.0F) - circuits) * var2;
      sky = sky + ((var1.sky.get() ? 1.0F : 0.0F) - sky) * var2;
      porcelain = porcelain + ((var1.theme.is("Porcelain") ? 1.0F : 0.0F) - porcelain) * var2;
      flight = flight + ((var1.flight.get() ? 1.0F : 0.0F) - flight) * var2;
      targetAge += var0;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "scan":
            scan(camX, camY - 1.2, camZ);
            break;
         case "glitch":
            glitch = var1.length > 1 ? Float.parseFloat(var1[1]) : 1.0F;
            break;
         case "freeze":
            frozen = true;
            break;
         case "unfreeze":
            frozen = false;
            break;
         case "time":
            clock = var1.length > 1 ? Double.parseDouble(var1[1]) : 0.0;
            break;
         case "front":
            origin();
            visible = true;
            inner = 0.0F;
            outer = var1.length > 1 ? Float.parseFloat(var1[1]) : 12.0F;
            frozen = true;
            break;
         case "timing":
            h.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER
               .info(
                  "Cyberspace: visible {}, fronts {} / {} (far {}), glitch {}, clock {}, {} packets, {} bits",
                  new Object[]{visible, inner, outer, far, glitch, String.format("%.2f", clock), u.packets.size(), u.bits.size()}
               );
      }
   }

   static {
      clearScans();
   }
}
