package dev.uwuclient.qw;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Load;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientChunkEvents.Unload;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_4076;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_2902.class_2903;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

public final class z {
   static final long GROW = 900000000L;
   static final long LEAVE = 650000000L;
   private static final float SWITCH = 0.6F;
   private static final float CATCH = 0.7F;
   private static float nightVision;
   private static long lastTick;
   private static class_638 lastLevel;
   private static float skyFactor = 1.0F;
   private static boolean framed;
   static final Matrix4f VIEW = new Matrix4f();
   static final Matrix4f VIEW_PROJ = new Matrix4f();
   static final Matrix4f INVERSE = new Matrix4f();
   static double camX;
   static double camY;
   static double camZ;
   static GpuBufferSlice fog;
   private static float forcedNight = -1.0F;
   static boolean timing;

   private z() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(z::tick);
      ClientChunkEvents.CHUNK_LOAD.register((Load)(var0, var1) -> chunk(var0, var1.method_12004().field_9181, var1.method_12004().field_9180, true));
      ClientChunkEvents.CHUNK_UNLOAD.register((Unload)(var0, var1) -> chunk(var0, var1.method_12004().field_9181, var1.method_12004().field_9180, false));
   }

   static void enabled() {
   }

   static void disabled() {
   }

   public static float nightVision() {
      return nightVision;
   }

   public static void skyFactor(float var0) {
      skyFactor = var0;
   }

   private static void tick(class_310 var0) {
      long var1 = System.nanoTime();
      float var3 = lastTick == 0L ? 0.05F : Math.min(0.25F, (float)(var1 - lastTick) / 1.0E9F);
      lastTick = var1;
      class_638 var4 = var0.field_1687;
      if (var4 != lastLevel) {
         lastLevel = var4;
         c.clear();
      }

      p var5 = y.FULLBRIGHT;
      boolean var6 = var5.enabled();
      float var7 = !var6 ? 0.0F : (var5.plain() ? var5.brightness.floatValue() : var5.between.floatValue());
      nightVision = nightVision + (var7 - nightVision) * (1.0F - (float)Math.exp(-var3 / 0.16F));
      if (Math.abs(var7 - nightVision) < 0.002F) {
         nightVision = var7;
      }

      n.tick(var6 && var5.lamps());
      if (var4 != null) {
         switchStreets(var4, var1, var3);
         class_4184 var8 = var0.field_1773.method_19418();
         class_243 var9 = var8.method_19332() ? var8.method_71156() : (var0.field_1724 != null ? var0.field_1724.method_33571() : class_243.field_1353);
         c.tick(var4, var9.field_1352, var9.field_1351, var9.field_1350, n.LAMPS, var1);
      }
   }

   private static void chunk(class_638 var0, int var1, int var2, boolean var3) {
      if (!n.LAMPS.isEmpty() || y.FULLBRIGHT.enabled()) {
         c.chunkChanged(var0, var1, var2);
         if (var3) {
            n.chunkLoaded(var1, var2);
         } else {
            n.chunkUnloaded(var1, var2);
         }
      }
   }

   public static void blockChanged(class_2338 var0) {
      if (!n.LAMPS.isEmpty() || y.FULLBRIGHT.enabled()) {
         c.blockChanged(var0.method_10263(), var0.method_10264(), var0.method_10260());
         n.blockChanged(var0);
      }
   }

   public static void lightChanged(class_4076 var0) {
      if (!n.LAMPS.isEmpty()) {
         c.lightChanged(var0);
      }
   }

   static float night(class_638 var0) {
      if (forcedNight >= 0.0F) {
         return forcedNight;
      } else {
         return !var0.method_8597().comp_642() ? 1.0F : Math.clamp((0.86F - skyFactor) / 0.46F, 0.0F, 1.0F);
      }
   }

   private static boolean wants(k var0, float var1) {
      return var1 > 0.1F + var0.seed * 0.55F;
   }

   private static void switchStreets(class_638 var0, long var1, float var3) {
      float var4 = night(var0);
      float var5 = var3 / 0.6F;

      for (k var7 : n.LAMPS) {
         if (var7.street()) {
            boolean var8 = wants(var7, var4);
            if (var8 && !var7.onTarget) {
               var7.switchedAt = var1;
            }

            var7.onTarget = var8;
            var7.on = var8 ? Math.min(1.0F, var7.on + var5) : Math.max(0.0F, var7.on - var5);
         }
      }
   }

   static void born(k var0, long var1) {
      if (var0.street()) {
         class_638 var3 = class_310.method_1551().field_1687;
         var0.onTarget = var3 != null && wants(var0, night(var3));
         var0.on = var0.onTarget ? 1.0F : 0.0F;
         var0.switchedAt = 0L;
      }
   }

   static float grown(k var0, long var1) {
      return Math.clamp((float)(var1 - var0.born) / 9.0E8F, 0.0F, 1.0F);
   }

   static float goneFor(k var0, long var1) {
      return var0.gone == 0L ? 0.0F : Math.clamp((float)(var1 - var0.gone) / 6.5E8F, 0.0F, 1.0F);
   }

   static float lightOf(k var0, long var1) {
      float var3 = grown(var0, var1);
      float var4 = 1.0F - goneFor(var0, var1);
      float var5 = var3 * var3 * (3.0F - 2.0F * var3);
      float var6 = var4 * var4;
      return var5 * var6 * (var0.street() ? smooth(var0.on) : 1.0F);
   }

   static boolean changing(k var0, long var1) {
      return var0.gone == 0L && var1 - var0.born >= 900000000L ? var0.street() && var0.on > 0.0F && var0.on < 1.0F : true;
   }

   static float glowOf(k var0, long var1) {
      float var3 = lightOf(var0, var1);
      if (var0.street() && var0.switchedAt != 0L) {
         float var4 = (float)(var1 - var0.switchedAt) / 1.0E9F;
         if (var4 >= 0.7F) {
            return var3;
         } else {
            float var5 = var0.seed;
            float var6 = var4 < 0.08F + var5 * 0.05F
               ? 0.85F
               : (var4 < 0.17F + var5 * 0.05F ? 0.1F : (var4 < 0.24F + var5 * 0.06F ? 0.7F : (var4 < 0.32F + var5 * 0.06F ? 0.2F : 1.0F)));
            return Math.max(var6 * Math.max(var3, 0.6F), var3 * 0.4F);
         }
      } else {
         return var3;
      }
   }

   private static float smooth(float var0) {
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = !n.LAMPS.isEmpty();
      if (framed) {
         VIEW.set(var1);
         VIEW_PROJ.set(var2).mul(var1);
         VIEW_PROJ.invert(INVERSE);
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         fog = var3;
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      if (var0 && !n.LAMPS.isEmpty()) {
         d.render(System.nanoTime());
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "night":
            forcedNight = var1.length > 1 ? Float.parseFloat(var1[1]) : 1.0F;
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "strength":
            d.strength = var1.length > 1 ? Float.parseFloat(var1[1]) : 1.15F;
            break;
         case "view":
            view(var1.length > 1 ? var1[1] : "street", var1.length > 2 ? Float.parseFloat(var1[2]) : 7.0F, var1.length > 3 ? Float.parseFloat(var1[3]) : 0.0F);
            break;
         case "probe":
            probe();
            break;
         default:
            int var4 = 0;
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;

            for (k var9 : n.LAMPS) {
               switch (var9.kind) {
                  case 0:
                     var4++;
                     break;
                  case 1:
                     var5++;
                     break;
                  default:
                     var6++;
               }

               if (var9.spread != null) {
                  var7++;
               }
            }

            class_638 var10 = class_310.method_1551().field_1687;
            qo.LOGGER
               .info(
                  "Fullbright: {} street lamps, {} wall lamps, {} lanterns ({} lit), {} cells pending; night vision {}, sky {} night {}",
                  new Object[]{
                     var4,
                     var5,
                     var6,
                     var7,
                     n.pending(),
                     String.format(Locale.ROOT, "%.2f", nightVision),
                     String.format(Locale.ROOT, "%.2f", skyFactor),
                     var10 == null ? "-" : String.format(Locale.ROOT, "%.2f", night(var10))
                  }
               );
      }
   }

   private static void view(String var0, float var1, float var2) {
      class_310 var3 = class_310.method_1551();
      class_746 var4 = var3.field_1724;
      class_638 var5 = var3.field_1687;
      if (var4 != null && var5 != null) {
         byte var6 = switch (var0) {
            case "wall" -> 1;
            case "lantern" -> 2;
            default -> 0;
         };
         k var7 = null;
         double var36 = Double.MAX_VALUE;

         for (k var11 : n.LAMPS) {
            double var12 = var4.method_5649(var11.x, var11.y, var11.z);
            if (var11.kind == var6 && var11.gone == 0L && var12 < var36) {
               var7 = var11;
               var36 = var12;
            }
         }

         if (var7 == null) {
            qo.LOGGER.info("Fullbright: no {} lamp to look at", var0);
         } else {
            double var37 = var7.lightX();
            double var38 = var7.lightZ();
            double var14 = var7.street() ? var7.y + (var7.lightY() - var7.y) * 0.45 : var7.lightY() - 0.5;

            for (int var16 = 0; var16 < 24; var16++) {
               double var17 = var7.yaw + (var16 % 2 == 0 ? 1 : -1) * ((var16 + 1) / 2) * (Math.PI / 12);
               double var19 = var37 + Math.sin(var17) * var1;
               double var21 = var38 + Math.cos(var17) * var1;
               double var23;
               if (var7.street()) {
                  int var25 = var5.method_8624(class_2903.field_13203, class_3532.method_15357(var19), class_3532.method_15357(var21));
                  if (Math.abs(var25 - var7.y) > 3.0) {
                     continue;
                  }

                  var23 = var25 + var2;
               } else {
                  var23 = var7.lightY() - 1.4;

                  for (int var39 = 0; var39 < 4; var39++) {
                     class_2338 var26 = class_2338.method_49637(var19, var7.lightY() - 1.0 - var39, var21);
                     if (!var5.method_8320(var26).method_26220(var5, var26).method_1110()) {
                        var23 = var26.method_10264() + 1.0;
                        break;
                     }
                  }
               }

               class_2338 var40 = class_2338.method_49637(var19, var23, var21);
               if (var5.method_8320(var40).method_26220(var5, var40).method_1110()
                  && var5.method_8320(var40.method_10084()).method_26220(var5, var40.method_10084()).method_1110()) {
                  class_243 var41 = new class_243(var19, var23 + 1.62, var21);
                  class_243 var27 = new class_243(var37, var14, var38);
                  if (var5.method_17742(new class_3959(var41, var27, class_3960.field_17558, class_242.field_1348, var4)).method_17783()
                     == class_240.field_1333) {
                     double var28 = var37 - var41.field_1352;
                     double var30 = var14 - var41.field_1351;
                     double var32 = var38 - var41.field_1350;
                     float var34 = (float)Math.toDegrees(Math.atan2(-var28, var32));
                     float var35 = (float)(-Math.toDegrees(Math.atan2(var30, Math.sqrt(var28 * var28 + var32 * var32))));
                     var4.field_3944.method_45730(String.format(Locale.ROOT, "tp @s %.2f %.2f %.2f %.1f %.1f", var19, var23, var21, var34, var35));
                     qo.LOGGER
                        .info(
                           "Fullbright: looking at a {} lamp ({}) at {} {} {}",
                           new Object[]{
                              var0,
                              var7.model.name,
                              String.format(Locale.ROOT, "%.1f", var7.x),
                              String.format(Locale.ROOT, "%.1f", var7.y),
                              String.format(Locale.ROOT, "%.1f", var7.z)
                           }
                        );
                     return;
                  }
               }
            }

            qo.LOGGER.info("Fullbright: no place to look at the {} lamp at {} from", var0, class_2338.method_49637(var7.x, var7.y, var7.z).method_23854());
         }
      }
   }

   private static void probe() {
      class_310 var0 = class_310.method_1551();
      if (var0.field_1724 != null) {
         for (int var1 = 0; var1 <= 2; var1++) {
            k var2 = null;
            double var3 = Double.MAX_VALUE;

            for (k var6 : n.LAMPS) {
               double var7 = var0.field_1724.method_5649(var6.x, var6.y, var6.z);
               if (var6.kind == var1 && var7 < var3) {
                  var2 = var6;
                  var3 = var7;
               }
            }

            if (var2 != null) {
               qo.LOGGER
                  .info(
                     "Fullbright probe: {} at {} {} {} (light at {}), {} m away, light {}, glow {}: {}",
                     new Object[]{
                        var2.model.name,
                        String.format(Locale.ROOT, "%.1f", var2.x),
                        String.format(Locale.ROOT, "%.1f", var2.y),
                        String.format(Locale.ROOT, "%.1f", var2.z),
                        String.format(Locale.ROOT, "%.1f", var2.lightY()),
                        String.format(Locale.ROOT, "%.0f", Math.sqrt(var3)),
                        String.format(Locale.ROOT, "%.2f", lightOf(var2, System.nanoTime())),
                        String.format(Locale.ROOT, "%.2f", glowOf(var2, System.nanoTime())),
                        c.describe(var2)
                     }
                  );
            }
         }

         qo.LOGGER.info("Fullbright probe: {}", d.describe());
      }
   }
}
