package dev.uwuclient.od;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import dev.uwuclient.qo;
import dev.uwuclient.et.s;
import dev.uwuclient.f.h;
import dev.uwuclient.loader.api.winter.B0;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeEntities;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents.BeforeTranslucent;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1547;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import org.joml.Matrix4fc;

public final class b {
   static final float APPEAR = 0.6F;
   private static final double MOB_RANGE = 48.0;
   private static final float DETAIL_PIXELS = 110.0F;
   private static final RenderStateDataKey<b.w> MARK = RenderStateDataKey.create(() -> "uwuclient:xray");
   private static final y GEOMETRY = new y();
   private static final e FRAME = new e();
   private static final Int2ObjectOpenHashMap<b.g> SEEN = new Int2ObjectOpenHashMap();
   private static long frame;
   private static boolean framed;
   private static float fade;
   private static long lastNanos;
   private static float dt;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static int screenHeight;
   private static class_638 lastLevel;
   private static boolean shaders;
   private static final float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static float glow;
   private static float skin;
   private static boolean settled;
   private static GpuTexture sceneCopy;
   private static GpuTexture terrainCopy;
   private static GpuTextureView sceneCopyView;
   private static GpuTextureView terrainCopyView;
   private static int copyWidth;
   private static int copyHeight;
   private static boolean sceneKept;
   private static boolean terrainKept;
   private static double frozenTime = -1.0;
   private static boolean devHurt;
   private static String lastError;

   private b() {
   }

   static double clock() {
      return System.nanoTime() / 1.0E9;
   }

   static float time() {
      double var0 = frozenTime >= 0.0 ? frozenTime : clock();
      return (float)(var0 % 3600.0);
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      if (!B0.m38()) {
         long var4 = System.nanoTime();
         dt = lastNanos != 0L && var4 - lastNanos < 500000000L ? (float)(var4 - lastNanos) / 1.0E9F : 0.0F;
         lastNanos = var4;
         frame++;
         GEOMETRY.reset();
         FRAME.clear();
         terrainKept = false;
         sceneKept = false;
         class_310 var6 = class_310.method_1551();
         v var7 = dev.uwuclient.eb.y.XRAY;
         if (var6.field_1687 != lastLevel) {
            lastLevel = var6.field_1687;
            SEEN.clear();
         }

         boolean var8 = var7.enabled();
         fade = class_3532.method_15363(fade + (var8 ? dt : -dt) / 0.6F, 0.0F, 1.0F);
         framed = fade > 0.0F && var6.field_1687 != null && !var6.field_1773.method_35765() && dev.uwuclient.od.w.ready();
         if (!framed) {
            settled = false;
            if (!var8) {
               SEEN.clear();
            }
         } else {
            try {
               FRAME.viewProj.set(var2).mul(var1);
               FRAME.viewProj.invert(FRAME.inverse);
               FRAME.focal = Math.abs(var2.m11());
               class_243 var9 = var0.method_71156();
               camX = var9.field_1352;
               camY = var9.field_1351;
               camZ = var9.field_1350;
               screenHeight = var6.method_1522().field_1481;
               ease(var7);
               FRAME.style = var7.styleIndex();
               FRAME.glow = glow;
               FRAME.skin = skin;
               FRAME.scan = var7.scan.enabled();
               FRAME.walls = var7.walls.enabled();
               FRAME.time = time();
               FRAME.fade = fade;
               FRAME.terrain = true;
               System.arraycopy(palette, 0, FRAME.palette, 0, palette.length);
               shaders = B0.m39();
               if (shaders) {
                  h.want();
               }

               double var10 = clock();
               if (SEEN.size() > 64) {
                  SEEN.values().removeIf(var2x -> var10 - var2x.last > 2.0);
               }
            } catch (Throwable var12) {
               framed = false;
               fail(var12);
            }
         }
      }
   }

   private static void ease(v var0) {
      s var1 = s.resolve(var0.palette.get(), var0.color.argb());
      rgb(var1.first, paletteTarget, 0);
      rgb(var1.second, paletteTarget, 3);
      rgb(var1.accent, paletteTarget, 6);
      float var2 = settled ? 1.0F - (float)Math.exp(-dt * 6.0) : 1.0F;

      for (int var3 = 0; var3 < palette.length; var3++) {
         palette[var3] = palette[var3] + (paletteTarget[var3] - palette[var3]) * var2;
      }

      glow = glow + (var0.glow.floatValue() - glow) * var2;
      skin = skin + (var0.skin.floatValue() - skin) * var2;
      settled = true;
   }

   static void look(e var0) {
      v var1 = dev.uwuclient.eb.y.XRAY;
      if (!settled) {
         ease(var1);
         settled = false;
      }

      System.arraycopy(palette, 0, var0.palette, 0, palette.length);
      var0.glow = glow;
      var0.skin = skin;
      var0.scan = var1.scan.enabled();
      var0.walls = false;
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      if (framed && !var1.field_53333 && var0 instanceof class_1309 var2 && !d.drawing() && !B0.m38()) {
         try {
            v var3 = dev.uwuclient.eb.y.XRAY;
            class_310 var4 = class_310.method_1551();
            double var5 = var1.field_53325 - camX;
            double var7 = var1.field_53326 - camY;
            double var9 = var1.field_53327 - camZ;
            double var11 = var5 * var5 + var7 * var7 + var9 * var9;
            boolean var13;
            if (var0 instanceof class_11890) {
               if (var1 instanceof class_10055 var14 && var14.field_53542) {
                  return;
               }

               var13 = var0 == var4.field_1724 ? var3.self.enabled() || B0.m106(var3) : var3.players.enabled();
            } else {
               var13 = var3.mobs.enabled() && var0 instanceof class_1308 && !(var0 instanceof class_1547) && var11 < 2304.0;
            }

            if (!var13) {
               return;
            }

            int var23 = FRAME.addBody();
            if (var23 < 0) {
               return;
            }

            double var15 = clock();
            b.g var17 = (b.g)SEEN.computeIfAbsent(var0.method_5628(), var2x -> new b.g(var15));
            if (var15 - var17.last > 0.5) {
               var17.first = var15;
            }

            var17.last = var15;
            float var18 = Math.min(fade, (float)Math.min(1.0, (var15 - var17.first) / 0.6F));
            float var19 = (float)Math.sqrt(var11);
            float var20 = var1.field_53330 * FRAME.focal * screenHeight * 0.5F / Math.max(var19, 0.1F);
            float var21 = frozenTime >= 0.0 ? 0.0F : hash(var0.method_5628()) * 3.8F;
            FRAME.body(var23, (float)var5, (float)var7, (float)var9, var1.field_53330, hurt(var2), var18, var21, var20 > 110.0F ? 1.0F : 0.0F);
            var1.setData(MARK, new b.w(frame, var23));
         } catch (Throwable var22) {
            fail(var22);
         }
      }
   }

   public static void previewAppear(class_1297 var0) {
      SEEN.remove(var0.method_5628());
   }

   private static float hurt(class_1309 var0) {
      if (devHurt) {
         return 1.0F;
      } else if (var0.field_6235 <= 0) {
         return 0.0F;
      } else {
         float var1 = class_310.method_1551().method_61966().method_60637(false);
         return class_3532.method_15363((var0.field_6235 - var1) / Math.max(1, var0.field_6254), 0.0F, 1.0F);
      }
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      b.w var2 = (b.w)var0.getData(MARK);
      return (class_11659)(var2 != null && var2.frame == frame && framed && !B0.m38() && !d.drawing()
         ? new dev.uwuclient.od.g(var1, var1, GEOMETRY, FRAME, var2.slot)
         : var1);
   }

   static void moduleChanged(boolean var0) {
      if (var0) {
         SEEN.clear();
      }
   }

   private static void keepDepth(boolean var0) {
      if (framed && FRAME.bodies != 0 && !B0.m38()) {
         try {
            class_276 var1 = class_310.method_1551().method_1522();
            GpuTexture var2 = var1.method_30278();
            if (var2 == null) {
               return;
            }

            GpuDevice var3 = RenderSystem.getDevice();
            if (sceneCopy == null || copyWidth != var1.field_1482 || copyHeight != var1.field_1481) {
               releaseCopies();
               sceneCopy = var3.createTexture(() -> "uwu client X-Ray scene depth", 5, TextureFormat.DEPTH32, var1.field_1482, var1.field_1481, 1, 1);
               sceneCopyView = var3.createTextureView(sceneCopy);
               terrainCopy = var3.createTexture(() -> "uwu client X-Ray terrain depth", 5, TextureFormat.DEPTH32, var1.field_1482, var1.field_1481, 1, 1);
               terrainCopyView = var3.createTextureView(terrainCopy);
               copyWidth = var1.field_1482;
               copyHeight = var1.field_1481;
            }

            var3.createCommandEncoder().copyTextureToTexture(var2, var0 ? sceneCopy : terrainCopy, 0, 0, 0, 0, 0, var1.field_1482, var1.field_1481);
            if (var0) {
               sceneKept = true;
            } else {
               terrainKept = true;
            }
         } catch (Throwable var4) {
            fail(var4);
         }
      }
   }

   private static void releaseCopies() {
      if (sceneCopy != null) {
         sceneCopyView.close();
         sceneCopy.close();
         terrainCopyView.close();
         terrainCopy.close();
         terrainCopy = null;
         sceneCopy = null;
         terrainCopyView = null;
         sceneCopyView = null;
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      if (var0 && FRAME.bodies != 0 && !B0.m38()) {
         try {
            class_276 var1 = class_310.method_1551().method_1522();
            GpuTextureView var2 = var1.method_71639();
            GpuTextureView var3 = var1.method_71640();
            if (var2 == null || var3 == null) {
               return;
            }

            GpuTextureView var4 = sceneKept && copyWidth == var1.field_1482 && copyHeight == var1.field_1481 ? sceneCopyView : var3;
            GpuTextureView var5 = terrainKept && copyWidth == var1.field_1482 && copyHeight == var1.field_1481 ? terrainCopyView : var4;
            FRAME.terrain = var5 != var4;
            GpuTextureView var6 = shaders ? h.draw() : null;
            m.WORLD.draw(FRAME, GEOMETRY, var2, var1.field_1482, var1.field_1481, var4, var5, var6);
         } catch (Throwable var7) {
            fail(var7);
         }
      }
   }

   private static void rgb(int var0, float[] var1, int var2) {
      var1[var2] = (var0 >> 16 & 0xFF) / 255.0F;
      var1[var2 + 1] = (var0 >> 8 & 0xFF) / 255.0F;
      var1[var2 + 2] = (var0 & 0xFF) / 255.0F;
   }

   static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (var1 & 65535) / 65536.0F;
   }

   static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client X-Ray failed", var0);
      }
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
         case "appear":
            SEEN.clear();
            break;
         case "hurt":
            devHurt = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "timing":
            m.setTiming(var1.length < 2 || Boolean.parseBoolean(var1[1]));
            break;
         default:
            qo.LOGGER
               .info(
                  "X-Ray: {} bodies, {} film vertices in {} runs, fade {}, style {}, scene depth kept {}, terrain depth kept {}, shaders {}",
                  new Object[]{FRAME.bodies, GEOMETRY.vertices(), GEOMETRY.runs().size(), fade, FRAME.style, sceneKept, terrainKept, shaders}
               );
      }
   }

   static {
      WorldRenderEvents.BEFORE_ENTITIES.register((BeforeEntities)var0 -> keepDepth(false));
      WorldRenderEvents.BEFORE_TRANSLUCENT.register((BeforeTranslucent)var0 -> keepDepth(true));
   }

   private static final class g {
      double first;
      double last;

      g(double var1) {
         this.first = var1;
         this.last = var1;
      }
   }

   private record w(long frame, int slot) {
   }
}
