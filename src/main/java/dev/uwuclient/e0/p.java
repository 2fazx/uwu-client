package dev.uwuclient.e0;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import java.util.OptionalLong;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_4076;
import net.minecraft.class_4184;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class p {
   private static final float REVEAL = 1.15F;
   private static final int SETTLE_TICKS = 14;
   private static final long REBUILD_GAP = 60000000L;
   private static final m FRAME = new m();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float partialTick;
   private static float projectionY = 1.0F;
   private static boolean framed;
   private static boolean shaders;
   private static boolean wasActive;
   private static ByteBuffer packed = MemoryUtil.memAlloc(98304).order(ByteOrder.LITTLE_ENDIAN);
   private static int packedMotes;
   private static int builtVersion = -1;
   private static int originX = Integer.MIN_VALUE;
   private static int originY;
   private static int originZ;
   private static int settleAt = Integer.MAX_VALUE;
   private static long builtAt;
   private static boolean revealPending = true;
   private static float revealClock = -1.0F;
   private static Object revealLevel;
   private static long lastFrame;
   private static double clock;
   private static String lastError;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private p() {
   }

   public static void init() {
      l.init();
   }

   static void enabled() {
      l.restart();
      revealPending = true;
      revealClock = -1.0F;
   }

   static void disabled() {
      revealPending = true;
      revealClock = -1.0F;
   }

   public static void lightChanged(class_4076 var0) {
      l.lightChanged(var0);
   }

   public static void blockChanged(class_2338 var0) {
      l.blockChanged(var0);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2) {
      framed = y.LIGHT_DEBUG.enabled();
      if (!framed) {
         if (wasActive) {
            wasActive = false;
            k.WORLD.close();
            packedMotes = 0;
            builtVersion = -1;
            originX = Integer.MIN_VALUE;
         }
      } else {
         wasActive = true;
         FRAME.viewProj.set(var2).mul(var1);
         FRAME.viewProj.invert(FRAME.inverse);
         projectionY = Math.abs(var2.m11());
         class_243 var3 = var0.method_71156();
         camX = var3.field_1352;
         camY = var3.field_1351;
         camZ = var3.field_1350;
         partialTick = var0.method_55437();
         shaders = B0.m39();
         if (shaders) {
            h.want();
         }
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      long var1 = System.nanoTime();
      float var3 = lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var1 - lastFrame) / 1.0E9F);
      lastFrame = var1;
      class_310 var4 = class_310.method_1551();
      if (var0 && var4.field_1687 != null && var4.field_1724 != null && !var4.field_1690.field_1842) {
         try {
            draw(var4, var3);
         } catch (Throwable var7) {
            String var6 = var7.toString();
            if (!var6.equals(lastError)) {
               lastError = var6;
               qo.LOGGER.error("uwu client light debug failed", var7);
            }
         }
      }
   }

   private static void draw(class_310 var0, float var1) {
      class_276 var2 = var0.method_1522();
      GpuTextureView var3 = var2.method_71639();
      GpuTextureView var4 = var2.method_71640();
      if (var3 != null && var4 != null && k.ready()) {
         clock += var1;
         if (var0.field_1687 != revealLevel) {
            revealLevel = var0.field_1687;
            revealPending = true;
            revealClock = -1.0F;
         }

         int var5 = (class_4076.method_42615(camX) << 4) - 256;
         int var6 = (class_4076.method_42615(camZ) << 4) - 256;
         int var7 = var0.field_1687.method_31607();
         int var8 = l.now();
         boolean var9 = var5 != originX || var7 != originY || var6 != originZ;
         boolean var10 = l.version() != builtVersion;
         long var11 = System.nanoTime();
         if (var9 || var8 - settleAt >= 0 || var10 && var11 - builtAt >= 60000000L) {
            builtAt = var11;
            builtVersion = l.version();
            originX = var5;
            originY = var7;
            originZ = var6;
            pack(var5, var7, var6, var8);
            k.WORLD.uploadTiles(packed.duplicate());
         }

         if (packedMotes != 0) {
            o var13 = y.LIGHT_DEBUG;
            float var14 = var13.range.floatValue();
            if (revealPending) {
               revealPending = false;
               revealClock = 0.0F;
            }

            m var15 = FRAME;
            if (revealClock >= 0.0F && revealClock < 1.15F) {
               revealClock += var1;
               float var16 = Math.min(1.0F, revealClock / 1.15F);
               float var17 = 1.0F - (1.0F - var16) * (1.0F - var16) * (1.0F - var16);
               var15.reveal = (var14 + 6.0F) * var17;
               var15.front = 1.0F - var16;
            } else {
               var15.reveal = 1000000.0F;
               var15.front = 0.0F;
            }

            var15.look(var13);
            var15.width = var2.field_1482;
            var15.height = var2.field_1481;
            var15.focal = projectionY * var2.field_1481 * 0.5F;
            var15.time = (float)(clock % 3600.0);
            var15.tick = (var8 & 65535) + partialTick;
            var15.originX = (float)(originX - camX);
            var15.originY = (float)(originY - camY);
            var15.originZ = (float)(originZ - camZ);
            var15.below = (float)(var13.below.intValue() - camY);
            class_243 var20 = var0.field_1724.method_30950(partialTick);
            var15.centreX = (float)(var20.field_1352 - camX);
            var15.centreY = (float)(var20.field_1351 - camY);
            var15.centreZ = (float)(var20.field_1350 - camZ);
            var15.range = var14;
            ByteBuffer var21 = var15.write();
            CommandEncoder var18 = RenderSystem.getDevice().createCommandEncoder();
            GpuTextureView var19 = shaders ? h.draw() : null;
            k.WORLD.draw(packedMotes, var21, !var15.glowStyle, var3, var4, var19, timing ? beginTiming(var18) : null);
         }
      }
   }

   private static void pack(int var0, int var1, int var2, int var3) {
      int var4 = Math.min(l.motes(), k.maxTiles());
      int var5 = var4 * 12;
      if (packed.capacity() < var5) {
         packed = MemoryUtil.memRealloc(packed, Math.max(var5, packed.capacity() * 2)).order(ByteOrder.LITTLE_ENDIAN);
      }

      packed.clear();
      int var6 = 0;
      int var7 = Integer.MAX_VALUE;
      ObjectIterator var8 = l.sections().values().iterator();

      while (var8.hasNext()) {
         l.j var9 = (l.j)var8.next();
         int var10 = (class_4076.method_18686(var9.key) << 4) - var0;
         int var11 = (class_4076.method_18689(var9.key) << 4) - var1;
         int var12 = (class_4076.method_18690(var9.key) << 4) - var2;
         if (var10 >= 0 && var10 <= 496 && var12 >= 0 && var12 <= 496 && var11 >= 0 && var11 <= 1008) {
            for (int var13 = 0; var13 < var9.count && var6 < var4; var13++) {
               int var14 = var9.motes[var13];
               int var15 = var9.changed[var13];
               boolean var16 = var3 - var15 > 14;
               if (!var16) {
                  var7 = Math.min(var7, var15 + 14 + 1);
               }

               put(packed, var10 + (var14 & 15), var11 + (var14 >> 8 & 15), var12 + (var14 >> 4 & 15), var14, var9.flow[var13], var16, var15);
               var6++;
            }
         }
      }

      packed.flip();
      packedMotes = var6;
      settleAt = var7;
   }

   static void put(ByteBuffer var0, int var1, int var2, int var3, int var4, int var5, boolean var6, int var7) {
      var0.putInt(var1 | var3 << 9 | var2 << 18 | (var4 >> 21 & 1) << 28);
      var0.putInt(var4 >> 12 & 0xFF | (var6 ? 4096 : 0) | (var4 >> 20 & 1) << 13 | (var7 & 65535) << 16);
      var0.putInt(var5);
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (pendingQuery != null) {
         OptionalLong var1 = pendingQuery.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingMillis = timingMillis + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER
               .info("uwu client light debug: {} ms GPU per frame ({} motes)", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), packedMotes);
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      GpuQuery var2 = var0.timerQueryBegin();
      pendingQuery = var2;
      return var2;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0];
      switch (var2) {
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingMillis = 0.0;
            timingFrames = 0;
            break;
         case "reveal":
            revealPending = true;
            revealClock = -1.0F;
            break;
         case "rescan":
            l.restart();
            break;
         default:
            qo.LOGGER.info("Light debug: {}; {} motes on the GPU (origin {} {} {})", new Object[]{l.describe(), packedMotes, originX, originY, originZ});
      }
   }
}
