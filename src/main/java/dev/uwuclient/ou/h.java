package dev.uwuclient.ou;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.class_5596;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o5.z;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.class_10789;
import net.minecraft.class_11890;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

public final class h {
   static final int MAX_MARKS = 4;
   private static final int MARK_VEC4S = 16;
   private static final int UBO_SIZE = 1248;
   private static final String[] STYLES = new String[]{"Orbit", "Ghosts", "Circle", "Marker", "Crystals", "Square", "Helix", "Focus", "Pulse", "Sparkles"};
   private static final int HELIX_SEGMENTS = 64;
   private static final int[] VERTICES = new int[]{1542, 738, 576, 6, 192, 6, 768, 6, 6, 72};
   private static final RenderPipeline[] PIPELINES = new RenderPipeline[STYLES.length];
   public static final float LOCK = 0.45F;
   public static final float RELEASE = 0.36F;
   public static final float KILL_RELEASE = 0.6F;
   public static final float PULSE = 0.14F;
   private static final double RANGE = 32.0;
   private static final double AIM_RANGE = 16.0;
   private static final float AIM_DWELL = 0.3F;
   private static final float THROUGH_WALLS = 0.32F;
   private static final List<h.u> marks;
   private static class_638 lastLevel;
   private static class_1309 fighting;
   private static long fightAt;
   private static class_1309 aimed;
   private static long aimedSince;
   private static class_1309 previewed;
   private static double clock;
   private static long lastFrame;
   private static boolean framed;
   private static final Matrix4f viewProj;
   private static final Matrix4f inverse;
   private static final Vector3f right;
   private static final Vector3f up;
   private static double camX;
   private static double camY;
   private static double camZ;
   private static float partialTick;
   private static GpuBufferSlice fog;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static final float[] block;
   private static String lastError;
   private static double frozen;
   private static float heldLock;
   private static float heldPulse;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;
   private static final Vector3f point;
   private static final Vector3f axisU;
   private static final Vector3f axisV;
   private static final Quaternionf turn;
   private static final float[][] crystals;

   private h() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(h::tick);
      AttackEntityCallback.EVENT.register((AttackEntityCallback)(var0, var1, var2, var3, var4) -> {
         if (var1.method_8608()) {
            onAttack(var3);
         }

         return class_1269.field_5811;
      });
   }

   public static class_1309 target() {
      h.u var0 = current();
      return var0 == null ? null : var0.entity;
   }

   private static h.u current() {
      for (int var0 = marks.size() - 1; var0 >= 0; var0--) {
         if (marks.get(var0).gone < 0L) {
            return marks.get(var0);
         }
      }

      return null;
   }

   private static void onAttack(class_1297 var0) {
      class_310 var1 = class_310.method_1551();
      if (y.TARGET_ESP.enabled() && var1.field_1724 != null && var0 instanceof class_1309 var2 && markable(var1.field_1724, var2)) {
         fighting = var2;
         fightAt = System.nanoTime();
      }
   }

   private static void tick(class_310 var0) {
      if (var0.field_1687 != lastLevel) {
         lastLevel = var0.field_1687;
         marks.clear();
         fighting = null;
         aimed = null;
      }

      long var1 = System.nanoTime();

      for (h.u var4 : marks) {
         var4.watch(var1);
      }

      class_746 var6 = var0.field_1724;
      if (previewed != null && (previewed.method_31481() || previewed.method_73183() != var0.field_1687)) {
         previewed = null;
      }

      class_1309 var7 = previewed != null ? previewed : (y.TARGET_ESP.enabled() && var6 != null ? choose(var0, var6) : null);
      h.u var5 = current();
      if (var5 != null && var5.entity != var7) {
         var5.letGo(var1);
      }

      if (var7 != null && (var5 == null || var5.entity != var7)) {
         lockOn(var7);
      }
   }

   private static class_1309 choose(class_310 var0, class_746 var1) {
      v var2 = y.TARGET_ESP;
      long var3 = System.nanoTime();
      long var5 = (long)(var2.hold.get() * 1.0E9);
      class_1309 var7 = t.target();
      if (var7 != null && markable(var1, var7)) {
         fighting = var7;
         fightAt = var3;
         return var7;
      } else {
         class_1309 var8 = z.target();
         if (var8 != null && markable(var1, var8)) {
            fighting = var8;
            fightAt = var3;
            return var8;
         } else {
            class_1309 var9 = B0.m68();
            if (var9 != null && markable(var1, var9)) {
               fighting = var9;
               fightAt = var3;
               return var9;
            } else {
               if (var2.aim.enabled()) {
                  class_1309 var10 = aimedAt(var0, var1);
                  if (var10 == null) {
                     aimed = null;
                  } else if (var10 != aimed) {
                     aimed = var10;
                     aimedSince = var3;
                  }

                  boolean var11 = fighting != null && var3 - fightAt < var5 && markable(var1, fighting);
                  if (aimed != null && (aimed == fighting || !var11 && var3 - aimedSince >= 300000000L)) {
                     fighting = aimed;
                     fightAt = var3;
                  }
               }

               if (fighting != null && (var3 - fightAt >= var5 || !markable(var1, fighting))) {
                  fighting = null;
               }

               return fighting;
            }
         }
      }
   }

   private static boolean markable(class_746 var0, class_1309 var1) {
      v var2 = y.TARGET_ESP;
      if (var1 != var0
         && var1.method_5805()
         && !var1.method_31481()
         && !var1.method_7325()
         && !(var1 instanceof class_1531)
         && !var1.method_5756(var0)
         && var1.method_73183() == var0.method_73183()
         && !(var1.method_5858(var0) > 1024.0)) {
         return var1 instanceof class_11890 ? var2.players.enabled() : var2.mobs.enabled();
      } else {
         return false;
      }
   }

   private static class_1309 aimedAt(class_310 var0, class_746 var1) {
      class_1297 var2 = var0.method_1560();
      if (var2 != null && var0.field_1687 != null) {
         class_243 var3 = var2.method_5836(1.0F);
         class_243 var4 = var2.method_5828(1.0F);
         class_243 var5 = var3.method_1019(var4.method_1021(16.0));
         class_3965 var6 = var0.field_1687.method_17742(new class_3959(var3, var5, class_3960.field_17558, class_242.field_1348, var2));
         double var7 = var6.method_17783() == class_240.field_1333 ? 256.0 : var6.method_17784().method_1025(var3);
         class_238 var9 = var2.method_5829().method_18804(var4.method_1021(16.0)).method_1014(1.0);
         class_3966 var10 = class_1675.method_18075(var2, var3, var5, var9, var1x -> var1x instanceof class_1309 var2x && markable(var1, var2x), var7);
         return var10 != null && var10.method_17782() instanceof class_1309 var11 ? var11 : null;
      } else {
         return null;
      }
   }

   private static void lockOn(class_1309 var0) {
      for (h.u var2 : marks) {
         if (var2.entity == var0 && var2.gone >= 0L) {
            marks.remove(var2);
            marks.add(var2);
            var2.gone = -1L;
            return;
         }
      }

      if (marks.size() >= 4) {
         marks.removeFirst();
      }

      marks.add(new h.u(var0, System.nanoTime()));
   }

   static void clear() {
      long var0 = System.nanoTime();

      for (h.u var3 : marks) {
         var3.letGo(var0);
      }

      fighting = null;
      aimed = null;
      previewed = null;
   }

   public static void preview(class_1309 var0) {
      long var1 = System.nanoTime();
      if (var0 != null) {
         for (h.u var4 : marks) {
            var4.letGo(var1);
         }

         if (marks.size() >= 4) {
            marks.removeFirst();
         }

         marks.add(new h.u(var0, var1));
      } else {
         for (h.u var6 : marks) {
            if (var6.entity == previewed) {
               var6.letGo(var1);
            }
         }
      }

      previewed = var0;
   }

   public static void previewHit() {
      h.u var0 = current();
      if (var0 != null && var0.entity == previewed) {
         var0.hit = System.nanoTime();
      }
   }

   public static void previewKill() {
      h.u var0 = current();
      if (var0 != null && var0.entity == previewed) {
         long var1 = System.nanoTime();
         var0.kill = true;
         var0.hit = var1;
         var0.letGo(var1);
      }

      previewed = null;
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = !marks.isEmpty();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
         class_243 var4 = var0.method_71156();
         camX = var4.field_1352;
         camY = var4.field_1351;
         camZ = var4.field_1350;
         Vector3fc var5 = var0.method_35689();
         right.set(var5).negate();
         up.set(var0.method_19336());
         partialTick = var0.method_55437();
         fog = var3;
      }
   }

   public static void render() {
      boolean var0 = framed;
      framed = false;
      class_310 var1 = class_310.method_1551();
      long var2 = System.nanoTime();
      float var4 = lastFrame == 0L ? 0.0F : Math.min(0.1F, (float)(var2 - lastFrame) / 1.0E9F);
      lastFrame = var2;
      clock = clock + var4 * y.TARGET_ESP.speed.get();
      marks.removeIf(var2x -> var2x.gone >= 0L && (float)(var2 - var2x.gone) / 1.0E9F >= var2x.fade());
      if (var0 && var1.field_1687 != null && !marks.isEmpty() && !var1.field_1690.field_1842) {
         RenderPipeline var5 = PIPELINES[style()];
         if (RenderSystem.getDevice().precompilePipeline(var5).isValid()) {
            try {
               draw(var1, var5, var2, var4);
            } catch (Throwable var8) {
               String var7 = var8.toString();
               if (!var7.equals(lastError)) {
                  lastError = var7;
                  qo.LOGGER.error("uwu client target ESP failed", var8);
               }
            }
         }
      }
   }

   private static void draw(class_310 var0, RenderPipeline var1, long var2, float var4) {
      class_276 var5 = var0.method_1522();
      GpuTextureView var6 = var5.method_71639();
      GpuTextureView var7 = var5.method_71640();
      if (var6 != null && var7 != null && fog != null) {
         v var8 = y.TARGET_ESP;
         s var9 = s.resolve(var8.palette.get(), var8.color.argb());
         int var10 = style();
         float var11 = (float)((frozen >= 0.0 ? frozen : clock) % 3600.0);
         if (uniforms == null) {
            uniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client target ESP", 136, 1248L);
            staging = MemoryUtil.memAlloc(1248);
         }

         Std140Builder var12 = Std140Builder.intoBuffer(staging.clear())
            .putMat4f(viewProj)
            .putMat4f(inverse)
            .putVec4(var5.field_1482, var5.field_1481, marks.size(), var11)
            .putVec4(right.x, right.y, right.z, var8.walls.enabled() ? 0.32F : 0.0F)
            .putVec4(up.x, up.y, up.z, 0.0F)
            .putVec4(channel(var9.first, 16), channel(var9.first, 8), channel(var9.first, 0), 0.0F)
            .putVec4(channel(var9.second, 16), channel(var9.second, 8), channel(var9.second, 0), 0.0F)
            .putVec4(channel(var9.accent, 16), channel(var9.accent, 8), channel(var9.accent, 0), 0.0F);
         double var13 = frozen >= 0.0 ? frozen : clock;

         for (int var15 = 0; var15 < 4; var15++) {
            Arrays.fill(block, 0.0F);
            if (var15 < marks.size()) {
               h.u var16 = marks.get(var15);
               var16.follow(partialTick, var4);
               write(var16, var10, var8, var2, var13);
            }

            for (int var28 = 0; var28 < 16; var28++) {
               var12.putVec4(block[var28 * 4], block[var28 * 4 + 1], block[var28 * 4 + 2], block[var28 * 4 + 3]);
            }
         }

         CommandEncoder var27 = RenderSystem.getDevice().createCommandEncoder();
         var27.writeToBuffer(uniforms.slice(), var12.get());
         GpuQuery var29 = timing ? beginTiming(var27) : null;

         try {
            RenderPass var17 = var27.createRenderPass(() -> "uwu client target ESP", var6, OptionalInt.empty());

            try {
               var17.setPipeline(var1);
               RenderSystem.bindDefaultUniforms(var17);
               var17.setUniform("Fog", fog);
               var17.setUniform("UwuClientTargetEsp", uniforms);
               var17.bindTexture("DepthSampler", var7, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var17.draw(0, marks.size() * VERTICES[var10]);
            } catch (Throwable var25) {
               if (var17 != null) {
                  try {
                     var17.close();
                  } catch (Throwable var24) {
                     var25.addSuppressed(var24);
                  }
               }

               throw var25;
            }

            if (var17 != null) {
               var17.close();
            }
         } finally {
            if (var29 != null) {
               var27.timerQueryEnd(var29);
               pendingQuery = var29;
            }
         }
      }
   }

   private static void write(h.u var0, int var1, v var2, long var3, double var5) {
      float var7 = (float)(var3 - var0.born) / 1.0E9F;
      float var8 = heldLock >= 0.0F ? heldLock : Math.min(1.0F, var7 / 0.45F);
      float var9 = var0.gone < 0L ? 0.0F : Math.min(1.0F, (float)(var3 - var0.gone) / 1.0E9F / var0.fade());
      float var10 = var2.hits.enabled() && var0.hit >= 0L ? (float)Math.exp((float)(-(var3 - var0.hit)) / 1.0E9F / 0.14F) : 0.0F;
      if (heldPulse >= 0.0F) {
         var10 = heldPulse;
      }

      float var11 = B0.m142(0.0F, 0.55F, var8) * (1.0F - B0.m142(0.0F, 1.0F, var9));
      float var12 = var2.size.floatValue();
      float var13 = var2.glow.floatValue();
      float var14 = var0.radius * var12;
      float var15 = var0.height;
      float var16 = var15 * 0.5F;
      float var17 = (float)((var5 + var0.seed * 37.0) % 3600.0);
      float var18 = (float)(var0.x - camX);
      float var19 = (float)(var0.y + var16 - camY);
      float var20 = (float)(var0.z - camZ);
      put(0, var18, var19, var20, var14);
      put(1, var16, var11, var10, var13);
      put(2, var8, var9, var0.seed, var12);
      float var21 = 1.0F + (var0.kill ? 0.42F : 0.16F) * B0.m143(var9);
      float var22 = var21 + 0.035F * var10;
      String var23 = STYLES[var1];
      switch (var23) {
         case "Square":
            float var36 = 1.0F - B0.m143(var8);
            float var42 = B0.m148(var8);
            float var49 = B0.m154(var15) * var12 * B0.m155(var17) * (1.0F + 1.1F * (1.0F - var42)) * var21 * (1.0F - 0.12F * var10);
            put(0, var18, var19 + var15 * 0.06F, var20, var14);
            put(3, B0.m157(var17) - var36 * (float) (Math.PI * 2) * 0.25F, B0.m158(var17) + var36 * 1.4F, B0.m159(var17), var49);
            put(4, var17 * 0.06F % 1.0F, B0.m156(var17), 0.0F, 0.0F);
            break;
         case "Helix":
            float var35 = 1.0F - B0.m143(var8);
            float var41 = B0.m160(var14) * (1.0F + 0.55F * var35) * var22;
            float var48 = var17 / 3.2F * (float) (Math.PI * 2) + var35 * var35 * 2.2F;
            float var55 = B0.m143(Math.min(1.0F, var8 * 1.2F));
            float var57 = var17 / 1.7F % 1.0F;
            put(3, wrap(var48), var55, var57, var41);
            put(4, 0.022F * (float)Math.sqrt(var12), 0.13F * var12, -var16 + var15 * 0.02F, var15 * 1.04F);
            put(5, flash(var10) / 0.3F, var17 * 0.05F % 1.0F, 0.0F, 0.0F);
            break;
         case "Focus":
            float var34 = B0.m162(var0.radius) * var12;
            float var40 = B0.m163(var8) * B0.m164(var17) * var21 * (1.0F - 0.07F * var10);
            float var47 = (var0.radius + var34) * var40;
            float var54 = (var16 + var34 * 0.62F) * var40;
            put(0, var18, var19 + var34 * 0.15F, var20, var0.radius);
            put(3, var47, var54, Math.min(var47, var54) * 0.42F * B0.m165(var17), Math.min(0.08F, Math.min(var47, var54) * 0.13F));
            put(4, var17 * 0.05F % 1.0F, 0.022F * (float)Math.sqrt(var12), 0.16F * var12, 0.0F);
            break;
         case "Pulse":
            writePulse(var0, var18, var19, var20, var15, var8, var10, var21, var12, var17);
            break;
         case "Sparkles":
            writeSparkles(var0, var18, var19, var20, var14, var16, var15, var8, var10, var21, var12, var17);
            break;
         case "Ghosts":
            float var33 = 1.0F - B0.m143(var8);
            float var39 = B0.m144(var14) * (1.0F + 1.1F * var33) * var22;
            float var46 = var17 / 1.3F * (float) (Math.PI * 2) + var33 * var33 * 2.4F;
            float var53 = var17 / 11.0F * (float) (Math.PI * 2);
            put(3, wrap(var46), wrap(var53), 3.1F * (0.35F + 0.65F * B0.m143(var8)), 0.6F);
            put(4, 0.3F * var12 * (1.0F + 0.25F * var10), 0.17F * var12, var39, var15 * 0.06F);
            break;
         case "Circle":
            float var32 = B0.m146(var14) * (1.0F + 0.7F * (1.0F - B0.m143(var8))) * var22;
            float var38 = var17 / 2.6F * (float) (Math.PI * 2) + var0.seed * (float) (Math.PI * 2);
            float var45 = -var16 + var15 * B0.m147(var38);
            float var52 = -var16 + var15 * B0.m147(var38 - 0.7F);
            put(0, var18, var19, var20, var32);
            put(3, var45, var52, 0.019F * (float)Math.sqrt(var12), 0.2F * var12);
            put(4, var17 * 0.05F % 1.0F, 0.6F, 0.0F, 0.0F);
            break;
         case "Marker":
            float var31 = B0.m148(var8);
            float var37 = B0.m149(var15) * var12 * (1.0F + 1.0F * (1.0F - var31) + 0.1F * B0.m143(var9) - 0.06F * var10);
            float var44 = var17 * 0.42F * (float) (Math.PI * 2) - (1.0F - B0.m143(var8)) * 2.2F;
            float var51 = var17 * -0.06F * (float) (Math.PI * 2) + (1.0F - B0.m143(var8)) * 1.2F;
            float var56 = 0.5F + 0.5F * (float)Math.sin(var17 / 1.9F * (float) (Math.PI * 2));
            put(0, var18, var19 + var15 * 0.06F, var20, var14);
            put(3, wrap(var44), wrap(var51), var56, var37);
            break;
         case "Crystals":
            writeCrystals(var0, var18, var19, var20, var14, var16, var8, var9, var10, var12, var17);
            break;
         default:
            float var25 = 1.0F - B0.m143(var8);
            float var26 = B0.m152(var14) * (1.0F - 0.35F * var25) * var22;
            float var27 = -var18;
            float var28 = -var20;
            float var29 = (float)Math.sqrt(var27 * var27 + var28 * var28);
            if (var29 < 1.0E-4F) {
               var27 = 0.0F;
               var28 = 1.0F;
            } else {
               var27 /= var29;
               var28 /= var29;
            }

            B0.m153(var27, var28, var17, axisU, axisV);
            float var30 = var17 / 2.2F * (float) (Math.PI * 2) + var25 * var25 * 3.0F;
            put(0, var18, var19 + var15 * 0.04F, var20, var14);
            put(3, axisU.x, axisU.y, axisU.z, var26);
            put(4, axisV.x, axisV.y, axisV.z, wrap(var30));
            put(5, 2.4F, 0.045F * var12, 0.2F * var12, var17 * 0.04F % 1.0F);
            put(6, 0.26F * var12 * (1.0F + 0.3F * var10), var17, 0.0F, 0.0F);
      }
   }

   private static void writeCrystals(
      h.u var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      float var11 = 1.0F - B0.m143(var6);
      float var12 = B0.m150(var4) * (1.0F + 0.9F * var11 + 0.2F * B0.m143(var7) + 0.06F * var8);

      for (int var13 = 0; var13 < 4; var13++) {
         float var14 = Math.clamp((var6 - var13 * 0.08F) / 0.68F, 0.0F, 1.0F);
         float var15 = B0.m148(var14) * (1.0F + 0.12F * var8) * var9;
         B0.m151(var13, var10 + var11 * var11 * 1.6F, var12, var5, turn, point);
         float[] var16 = crystals[var13];
         var16[0] = var1 + point.x;
         var16[1] = var2 + point.y;
         var16[2] = var3 + point.z;
         var16[3] = var15;
         var16[4] = turn.x;
         var16[5] = turn.y;
         var16[6] = turn.z;
         var16[7] = turn.w;
         var16[8] = var13;
      }

      Arrays.sort(
         crystals,
         (var0x, var1x) -> Float.compare(
            var1x[0] * var1x[0] + var1x[1] * var1x[1] + var1x[2] * var1x[2], var0x[0] * var0x[0] + var0x[1] * var0x[1] + var0x[2] * var0x[2]
         )
      );

      for (int var17 = 0; var17 < 4; var17++) {
         float[] var18 = crystals[var17];
         put(3 + var17 * 2, var18[0], var18[1], var18[2], var18[3]);
         put(4 + var17 * 2, var18[4], var18[5], var18[6], var18[7]);
      }

      put(11, crystals[0][8], crystals[1][8], crystals[2][8], crystals[3][8]);
      put(12, var10, 0.0F, 0.0F, 0.0F);
   }

   private static void writePulse(h.u var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      float var10 = B0.m166(var4) * var8 * (0.4F + 0.6F * B0.m143(var5)) * var7;
      float var11 = (float)Math.floor(var9 / 1.35F);

      for (int var12 = 0; var12 < 4; var12++) {
         float var13 = B0.m167(var12, var9);
         block[12 + var12] = B0.m169(var13) * var10;
         block[16 + var12] = B0.m168(var13) * ((var12 & 1) == 1 ? 0.6F : 1.0F);
         block[20 + var12] = ((var11 - (var12 >> 1)) * 0.37F + (var12 & 1) * 0.5F) % 1.0F;
      }

      float var14 = flash(var6);
      put(0, var1, var2 + var4 * 0.12F, var3, var0.radius * var8);
      put(6, B0.m169(var14 / 0.8F) * var10 * 1.15F, var14 < 0.0F ? 0.0F : B0.m168(var14 / 0.8F) * 1.3F, B0.m171(var4) * var8, Math.max(B0.m170(var9), var6));
      put(7, var9 * 0.04F % 1.0F, 0.0F, 0.0F, 0.0F);
   }

   private static void writeSparkles(
      h.u var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      float var12 = 1.0F - B0.m143(var7);
      float var13 = B0.m172(var4) * (1.0F + 0.8F * var12) * var9 * (1.0F + 0.08F * var8);

      for (int var14 = 0; var14 < 12; var14++) {
         float var15 = Math.clamp((var7 - var14 * 0.03F) / 0.6F, 0.0F, 1.0F);
         float var16 = B0.m173(var14, var11, var0.seed, var13, var6, point) * B0.m148(var15) * (1.0F + 0.35F * var8);
         put(3 + var14, var1 + point.x, var2 - var5 + point.y, var3 + point.z, var16 * 0.16F * var10);
      }

      put(15, var11, 0.0F, 0.0F, 0.0F);
   }

   private static float flash(float var0) {
      return var0 > 0.002F ? -0.14F * (float)Math.log(var0) : -1.0F;
   }

   private static int style() {
      return Math.max(0, Arrays.asList(STYLES).indexOf(y.TARGET_ESP.style.get()));
   }

   private static void put(int var0, float var1, float var2, float var3, float var4) {
      block[var0 * 4] = var1;
      block[var0 * 4 + 1] = var2;
      block[var0 * 4 + 2] = var3;
      block[var0 * 4 + 3] = var4;
   }

   private static float wrap(float var0) {
      return class_3532.method_15341(var0, (float) (Math.PI * 2));
   }

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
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
               .info(
                  "uwu client target ESP: {} ms GPU per frame ({} marks, {})",
                  new Object[]{String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), marks.size(), y.TARGET_ESP.style.get()}
               );
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "mark":
            class_746 var12 = var2.field_1724;
            if (var12 == null || var2.field_1687 == null) {
               return;
            }

            class_1309 var6 = var2.field_1692 instanceof class_1309 var7 && markable(var12, var7) ? var7 : null;
            if (var6 == null) {
               double var13 = Double.MAX_VALUE;

               for (class_1297 var10 : var2.field_1687.method_18112()) {
                  if (var10 instanceof class_1309 var11 && markable(var12, var11) && var11.method_5858(var12) < var13) {
                     var13 = var11.method_5858(var12);
                     var6 = var11;
                  }
               }
            }

            if (var6 != null) {
               fighting = var6;
               fightAt = System.nanoTime() + 3600000000000L;
            }

            qo.LOGGER.info("Target ESP: marking {}", var6);
            break;
         case "hit":
            h.u var5 = current();
            if (var5 != null) {
               var5.hit = System.nanoTime();
            }
            break;
         case "release":
            fighting = null;
            fightAt = 0L;
            break;
         case "freeze":
            frozen = var1.length > 1 ? Double.parseDouble(var1[1]) : 1.0;
            break;
         case "unfreeze":
            frozen = -1.0;
            break;
         case "lock":
            heldLock = var1.length > 1 ? Float.parseFloat(var1[1]) : -1.0F;
            break;
         case "pulse":
            heldPulse = var1.length > 1 ? Float.parseFloat(var1[1]) : -1.0F;
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingMillis = 0.0;
            timingFrames = 0;
            break;
         default:
            qo.LOGGER.info("Target ESP: {} marks, current {}, frozen at {}", new Object[]{marks.size(), target(), frozen});
      }
   }

   static {
      for (int var0 = 0; var0 < STYLES.length; var0++) {
         String var1 = STYLES[var0].toLowerCase(Locale.ROOT);
         PIPELINES[var0] = RenderPipeline.builder(new Snippet[0])
            .withLocation(qo.id("pipeline/target_esp_" + var1))
            .withVertexShader(qo.id("core/target_esp_" + var1))
            .withFragmentShader(qo.id("core/target_esp_" + var1))
            .withUniform("Fog", class_10789.field_60031)
            .withUniform("UwuClientTargetEsp", class_10789.field_60031)
            .withSampler("DepthSampler")
            .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
            .withDepthWrite(false)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withCull(false)
            .withVertexFormat(class_290.field_60033, class_5596.field_27379)
            .build();
      }

      marks = new ArrayList<>();
      viewProj = new Matrix4f();
      inverse = new Matrix4f();
      right = new Vector3f();
      up = new Vector3f();
      block = new float[64];
      frozen = -1.0;
      heldLock = -1.0F;
      heldPulse = -1.0F;
      point = new Vector3f();
      axisU = new Vector3f();
      axisV = new Vector3f();
      turn = new Quaternionf();
      crystals = new float[4][9];
   }

   private static final class u {
      final class_1309 entity;
      final long born;
      final float seed;
      long gone = -1L;
      long hit = -1L;
      boolean kill;
      int hurtTime;
      double x;
      double y;
      double z;
      float radius;
      float height;
      private boolean sized;

      u(class_1309 var1, long var2) {
         this.entity = var1;
         this.born = var2;
         this.seed = var1.method_5628() * 0.618034F % 1.0F;
         this.hurtTime = var1.field_6235;
         this.follow(1.0F, 0.0F);
      }

      void letGo(long var1) {
         if (this.gone < 0L) {
            this.gone = var1;
         }
      }

      float fade() {
         return this.kill ? 0.6F : 0.36F;
      }

      void watch(long var1) {
         int var3 = this.entity.field_6235;
         if (var3 > this.hurtTime && this.gone < 0L) {
            this.hit = var1;
         }

         this.hurtTime = var3;
         if (this.gone < 0L && this.entity.method_29504()) {
            this.kill = true;
            this.hit = var1;
            this.letGo(var1);
         }
      }

      void follow(float var1, float var2) {
         if (!this.entity.method_31481()) {
            this.x = class_3532.method_16436(var1, this.entity.field_6038, this.entity.method_23317());
            this.y = class_3532.method_16436(var1, this.entity.field_5971, this.entity.method_23318());
            this.z = class_3532.method_16436(var1, this.entity.field_5989, this.entity.method_23321());
            class_238 var3 = this.entity.method_5829();
            float var4 = (float)Math.max(var3.method_17939(), var3.method_17941()) * 0.5F;
            float var5 = (float)var3.method_17940();
            if (!this.sized) {
               this.sized = true;
               this.radius = var4;
               this.height = var5;
            } else {
               float var6 = 1.0F - (float)Math.exp(-var2 / 0.08F);
               this.radius = this.radius + (var4 - this.radius) * var6;
               this.height = this.height + (var5 - this.height) * var6;
            }
         }
      }
   }
}
