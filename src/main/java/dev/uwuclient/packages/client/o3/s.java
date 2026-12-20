package dev.uwuclient.packages.client.o3;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.m.x;
import dev.uwuclient.mixin.M1605;
import dev.uwuclient.packages.client.oj.o;
import dev.uwuclient.packages.client.qs.f;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12137;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1531;
import net.minecraft.class_1542;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_310;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5636;
import net.minecraft.class_630;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_777;
import net.minecraft.class_630.class_628;
import org.joml.Matrix4f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryUtil;

public final class s {
   static final int MAX_SLOTS = 128;
   private static final int MAX_RECTS = 16;
   private static final int SLOT_FLOATS = 16;
   private static final int UBO_SIZE = 352;
   private static final int SLOTS_SIZE = 8192;
   private static final int MAX_STEPS = 8;
   private static final int MAX_REACH = 126;
   private static final int ARM = 1;
   private static final int HELD = 2;
   private static final int FIRST_ENTITY = 3;
   private static final int MARKER = 1006632960;
   private static final float FADE_SECONDS = 0.35F;
   private static final float REVEAL_SECONDS = 0.6F;
   private static final float RIPPLE_SECONDS = 0.7F;
   private static final float HAND_GONE_SECONDS = 0.25F;
   private static final long FORGET_NANOS = 2000000000L;
   private static final int ROSE = 16740252;
   private static final int[] RARITY = new int[]{0, 16767354, 8840959, 16746220};
   private static final RenderStateDataKey<s.k> MARK = RenderStateDataKey.create(() -> "uwuclient:radiance");
   private static final q WORLD = new q(NativeModuleVault.literal(s.class, "sZwinbXGnuE0tecNKlc0Ixba5GPl205oVN4yiYWEnhzf"));
   private static final q HAND = new q(NativeModuleVault.literal(s.class, "gD+/VES9QBhYZ6POxiE+p6jkdqay2xl7mqAkNC8RabQ="));
   private static final Int2ObjectOpenHashMap<s.h> TRACKS = new Int2ObjectOpenHashMap();
   private static final s.h ARM_TRACK = new s.h(0.137F);
   private static final s.h HELD_TRACK = new s.h(0.571F);
   private static long lastNanos;
   private static long frame;
   private static float dt;
   private static float flow;
   private static float fadeLinear;
   private static float fade;
   private static boolean active;
   private static boolean inLevel;
   private static class_638 lastLevel;
   private static final Matrix4f levelViewProjection = new Matrix4f();
   private static final Matrix4f hudProjection = new Matrix4f();
   private static final Matrix4f handMatrix = new Matrix4f();
   private static final Vector4f corner = new Vector4f();
   private static int width = 1;
   private static int height = 1;
   private static float px = 1.0F;
   private static final float[] slots = new float[2048];
   private static int slotCount = 3;
   private static boolean maskStarted;
   private static boolean handDrawn;
   private static long handSeen;
   private static final class_1792[] heldNow = new class_1792[2];
   private static final class_1792[] heldLast = new class_1792[2];
   private static boolean submittingItem;
   private static final float[] armBounds = new float[4];
   private static final float[] heldBounds = new float[4];
   private static float line;
   private static float halo;
   private static float wisps;
   private static float lineWidth;
   private static float glow;
   private static float fill;
   private static float sparkles;
   private static final float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static boolean settled;
   private static final j TARGETS = new j();
   private static GpuBuffer uniforms;
   private static GpuBuffer slotUniforms;
   private static GpuBuffer stepUniforms;
   private static ByteBuffer staging;
   private static ByteBuffer slotStaging;
   private static ByteBuffer stepStaging;
   private static int stepStride;
   private static final float[] rects = new float[64];
   private static int rectCount;
   private static String lastError;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingGpu;
   private static double timingCpu;
   private static int timingFrames;

   private s() {
   }

   public static void beginFrame(Matrix4f var0, Matrix4f var1) {
      if (f.capturing()) {
         inLevel = false;
      } else {
         long var2 = System.nanoTime();
         boolean var4 = lastNanos != 0L && var2 - lastNanos < 500000000L;
         dt = var4 ? Math.min((float)(var2 - lastNanos) / 1.0E9F, 0.1F) : 0.0F;
         lastNanos = var2;
         frame++;
         class_310 var5 = class_310.method_1551();
         dev.uwuclient.o3.h var6 = y.RADIANCE;
         if (var5.field_1687 != lastLevel) {
            lastLevel = var5.field_1687;
            TRACKS.clear();
            ARM_TRACK.restart();
            HELD_TRACK.restart();
            settled = false;
         }

         fadeLinear = var4 ? approach(fadeLinear, var6.enabled() ? 1.0F : 0.0F, dt / 0.35F) : (var6.enabled() ? 1.0F : 0.0F);
         fade = fadeLinear * fadeLinear * (3.0F - 2.0F * fadeLinear);
         WORLD.reset();
         HAND.reset();
         slotCount = 3;
         maskStarted = false;
         handDrawn = false;
         active = fade > 0.0F && var5.field_1687 != null && var5.field_1724 != null && !var5.field_1773.method_35765() && ready();
         if (!active) {
            settled = false;
            inLevel = false;
         } else {
            inLevel = true;
            ease(var6);
            flow = flow + dt * var6.speed.floatValue();
            if (flow > 3600.0F) {
               flow -= 3600.0F;
            }

            levelViewProjection.set(var1).mul(var0);
            class_276 var7 = var5.method_1522();
            width = var7.field_1482;
            height = var7.field_1481;
            px = Math.max(0.75F, height / 1080.0F);
            if (!TRACKS.isEmpty()) {
               TRACKS.values().removeIf(var2x -> var2 - var2x.seen > 2000000000L);
            }
         }
      }
   }

   public static void endLevel() {
      inLevel = false;
   }

   private static void ease(dev.uwuclient.o3.h var0) {
      dev.uwuclient.et.s var1 = dev.uwuclient.et.s.resolve(var0.palette.get(), var0.color.argb());
      set(paletteTarget, 0, var1.first);
      set(paletteTarget, 3, var1.second);
      set(paletteTarget, 6, var1.accent);
      float var2 = settled ? 1.0F - (float)Math.exp(-dt * 6.0) : 1.0F;

      for (int var3 = 0; var3 < palette.length; var3++) {
         palette[var3] = palette[var3] + (paletteTarget[var3] - palette[var3]) * var2;
      }

      String var6 = var0.style.get();
      boolean var4 = var6.equals("Aura");
      boolean var5 = var6.equals("Outline");
      line = line + ((var4 ? 0.5F : 1.0F) - line) * var2;
      halo = halo + ((var4 ? 0.3F : (var5 ? 0.14F : 1.0F)) - halo) * var2;
      wisps = wisps + ((var4 ? 1.0F : 0.0F) - wisps) * var2;
      lineWidth = lineWidth + (var0.width.floatValue() - lineWidth) * var2;
      glow = glow + (var0.glow.floatValue() - glow) * var2;
      fill = fill + (var0.fill.floatValue() - fill) * var2;
      sparkles = sparkles + ((var0.sparkles.enabled() ? 1.0F : 0.0F) - sparkles) * var2;
      settled = true;
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      if (active && inLevel && !var1.field_53333) {
         try {
            dev.uwuclient.o3.h var2 = y.RADIANCE;
            class_310 var3 = class_310.method_1551();
            if (!radiates(var0, var2, var3) || slotCount >= 128) {
               return;
            }

            double var4 = Math.sqrt(var1.field_53332);
            float var6 = var2.range.floatValue();
            if (var4 > var6) {
               return;
            }

            s.h var7 = (s.h)TRACKS.get(var0.method_5628());
            long var8 = System.nanoTime();
            if (var7 == null) {
               var7 = new s.h(hash(var0.method_5628()));
               TRACKS.put(var0.method_5628(), var7);
            }

            var7.seen = var8;
            float var10 = 1.0F - smoothstep(var6 * 0.8F, var6, (float)var4);
            var10 *= visibility(var3, (float)var4);
            if (var0 instanceof class_1309 var11 && var11.method_29504()) {
               var10 *= 1.0F - Math.min(1.0F, var11.field_6213 / 10.0F);
            }

            int var22 = 0;
            float var12 = 0.0F;
            if (var2.health.enabled() && var0 instanceof class_1309 var13 && var13.method_6063() > 0.0F) {
               float var14 = Math.clamp(var13.method_6032() / var13.method_6063(), 0.0F, 1.0F);
               var22 = 16740252;
               var12 = 0.9F * (1.0F - smoothstep(0.3F, 0.95F, var14));
            }

            if (var2.rarity.enabled() && var0 instanceof class_1542 var23) {
               int var25 = RARITY[var23.method_6983().method_7932().ordinal()];
               if (var25 != 0) {
                  var22 = var25;
                  var12 = 0.8F;
               }
            }

            step(var7, var10, var0 == var3.field_1692, var22, var12);
            int var24 = slotCount++;
            int var26 = var24 * 16;
            float var15 = Math.max(0.6F, 0.35F * Math.max(var1.field_53329, var1.field_53330));
            float var16 = var1.field_53329 * 0.5F + var15;
            class_243 var17 = var3.field_1773.method_19418().method_71156();
            project(
               levelViewProjection,
               (float)(var1.field_53325 - var17.field_1352),
               (float)(var1.field_53326 - var17.field_1351),
               (float)(var1.field_53327 - var17.field_1350),
               var16,
               -var15,
               var1.field_53330 + var15,
               var26
            );
            float var18 = slots[var26 + 3] - slots[var26 + 1];
            float var19 = Math.clamp(var18 / (150.0F * px), var0 instanceof class_1542 ? 0.6F : 0.5F, 1.0F);
            clampToScreen(var26);
            fillSlot(var26, var7, var19, (float)var4);
            var1.setData(MARK, new s.k(frame, var24));
         } catch (Throwable var20) {
            fail(var20);
         }
      }
   }

   private static boolean radiates(class_1297 var0, dev.uwuclient.o3.h var1, class_310 var2) {
      if (!(var0 instanceof class_1657)) {
         if (var0 instanceof class_1542) {
            return var1.drops.enabled();
         } else if (!(var0 instanceof class_1531) && var0 instanceof class_1309) {
            String var3 = var1.mobs.get();

            return switch (var3) {
               case "Monsters" -> var0 instanceof class_1569;
               case "All" -> true;
               default -> false;
            };
         } else {
            return false;
         }
      } else {
         return var1.players.enabled() && (var0 != var2.field_1724 || !var2.field_1690.method_31044().method_31034());
      }
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      if (f.capturing()) {
         return var1;
      } else {
         s.k var2 = (s.k)var0.getData(MARK);
         if (var2 != null && var2.frame == frame && active && !x.dissolving(var0)) {
            int var3 = 1006632960 | var2.slot;
            return new w(var1, var1, () -> var3);
         } else {
            return var1;
         }
      }
   }

   public static void onDamage(class_1297 var0, int var1, int var2) {
      if (var0 != null && (var1 >= 0 || var2 >= 0) && y.RADIANCE.enabled() && y.RADIANCE.hits.enabled()) {
         class_310 var3 = class_310.method_1551();
         if (var0 == var3.field_1724) {
            hit(ARM_TRACK);
            hit(HELD_TRACK);
         }

         s.h var4 = (s.h)TRACKS.get(var0.method_5628());
         if (var4 != null) {
            hit(var4);
         }
      }
   }

   private static void hit(s.h var0) {
      var0.flash = 1.0F;
      var0.ripple = 0.0F;
   }

   public static class_4588 maskBuffer(int var0, class_1921 var1) {
      if ((var0 & 0xFF000000) != 1006632960) {
         return null;
      } else {
         int var2 = var0 & 0xFF;
         class_1921 var3 = var1.method_24295() ? var1 : (class_1921)var1.method_23289().orElse(null);
         return (class_4588)(active && var3 != null && var2 > 0 && var2 < 128 ? (var2 < 3 ? HAND : WORLD).consumer(var2, var3) : s.n.INSTANCE);
      }
   }

   public static void drawWorldMask() {
      if (!f.capturing()) {
         if (active) {
            try {
               if (WORLD.isEmpty()) {
                  return;
               }

               class_276 var0 = class_310.method_1551().method_1522();
               GpuTextureView var1 = var0.method_71640();
               if (var1 == null) {
                  WORLD.reset();
                  return;
               }

               TARGETS.ensure(var0.field_1482, var0.field_1481);
               WORLD.draw(TARGETS.maskView, var1, !maskStarted);
               maskStarted = true;
            } catch (Throwable var2) {
               WORLD.reset();
               fail(var2);
            }
         }
      }
   }

   public static void hudProjection(int var0, int var1, float var2) {
      hudProjection.setPerspective(var2 * (float) (Math.PI / 180.0), (float)var0 / var1, 0.05F, 100.0F);
   }

   public static float handLight(float[] var0) {
      System.arraycopy(palette, 0, var0, 0, palette.length);
      dev.uwuclient.o3.h var1 = y.RADIANCE;
      return !active || !var1.hand.enabled() && !var1.items.enabled() ? 0.0F : fade;
   }

   public static class_11659 handCollector(class_11659 var0) {
      if (!active) {
         return var0;
      } else {
         dev.uwuclient.o3.h var1 = y.RADIANCE;
         boolean var2 = var1.hand.enabled();
         boolean var3 = var1.items.enabled();
         if (!var2 && !var3) {
            return var0;
         } else {
            handMatrix.set(hudProjection).mul(RenderSystem.getModelViewMatrix());
            reset(armBounds);
            reset(heldBounds);
            submittingItem = false;
            heldNow[0] = heldNow[1] = null;
            return new w(var0, var0, new s.i(var2, var3));
         }
      }
   }

   public static void submittingItem(class_1799 var0) {
      submittingItem = var0 != null;
      if (var0 != null && !var0.method_7960()) {
         heldNow[heldNow[0] == null ? 0 : 1] = var0.method_7909();
      }
   }

   public static void drawHandMask() {
      if (active) {
         try {
            if (HAND.isEmpty()) {
               return;
            }

            class_310 var0 = class_310.method_1551();
            class_746 var1 = var0.field_1724;
            long var2 = System.nanoTime();
            if ((float)(var2 - handSeen) > 2.5E8F) {
               ARM_TRACK.restart();
               HELD_TRACK.restart();
            }

            handSeen = var2;
            if (heldNow[0] != heldLast[0] || heldNow[1] != heldLast[1]) {
               HELD_TRACK.reveal = 0.0F;
            }

            heldLast[0] = heldNow[0];
            heldLast[1] = heldNow[1];
            dev.uwuclient.o3.h var4 = y.RADIANCE;
            float var5 = var1 == null ? 1.0F : Math.clamp(var1.method_6032() / Math.max(var1.method_6063(), 1.0F), 0.0F, 1.0F);
            int var6 = var4.health.enabled() ? 16740252 : 0;
            float var7 = var4.health.enabled() ? 0.9F * (1.0F - smoothstep(0.3F, 0.95F, var5)) : 0.0F;
            step(ARM_TRACK, 1.0F, false, var6, var7);
            int var8 = var6;
            float var9 = var7;
            if (var4.rarity.enabled() && var1 != null) {
               int var10 = RARITY[Math.max(var1.method_6047().method_7932().ordinal(), var1.method_6079().method_7932().ordinal())];
               if (var10 != 0 && var7 < 0.5F) {
                  var8 = var10;
                  var9 = 0.8F;
               }
            }

            step(HELD_TRACK, 1.0F, false, var8, var9);
            handSlot(1, ARM_TRACK, armBounds);
            handSlot(2, HELD_TRACK, heldBounds);
            class_276 var13 = var0.method_1522();
            GpuTextureView var11 = var13.method_71640();
            if (var11 == null) {
               HAND.reset();
               return;
            }

            TARGETS.ensure(var13.field_1482, var13.field_1481);
            HAND.draw(TARGETS.maskView, var11, !maskStarted);
            maskStarted = true;
            handDrawn = true;
         } catch (Throwable var12) {
            HAND.reset();
            fail(var12);
         }
      }
   }

   private static void handSlot(int var0, s.h var1, float[] var2) {
      int var3 = var0 * 16;
      System.arraycopy(var2, 0, slots, var3, 4);
      clampToScreen(var3);
      if (slots[var3] >= slots[var3 + 2] || slots[var3 + 1] >= slots[var3 + 3]) {
         slots[var3] = slots[var3 + 1] = 0.0F;
         slots[var3 + 2] = slots[var3 + 3] = -1.0F;
      }

      fillSlot(var3, var1, 1.0F, 0.0F);
   }

   private static void measure(class_630 var0, class_4587 var1, float[] var2) {
      M1605 var3 = (M1605)(Object)var0;
      if (var0.field_3665) {
         var1.method_22903();
         var0.method_22703(var1);
         if (!var0.field_38456) {
            Matrix4f var4 = var1.method_23760().method_23761();

            for (class_628 var6 : var3.uwuclient$cubes()) {
               for (int var7 = 0; var7 < 8; var7++) {
                  include(
                     var4,
                     ((var7 & 1) == 0 ? var6.field_3645 : var6.field_3648) / 16.0F,
                     ((var7 & 2) == 0 ? var6.field_3644 : var6.field_3647) / 16.0F,
                     ((var7 & 4) == 0 ? var6.field_3643 : var6.field_3646) / 16.0F,
                     var2
                  );
               }
            }
         }

         for (class_630 var9 : var3.uwuclient$children().values()) {
            measure(var9, var1, var2);
         }

         var1.method_22909();
      }
   }

   private static void include(Matrix4f var0, float var1, float var2, float var3, float[] var4) {
      var0.transform(corner.set(var1, var2, var3, 1.0F));
      handMatrix.transform(corner);
      if (!(corner.w <= 1.0E-4F)) {
         float var5 = (corner.x / corner.w * 0.5F + 0.5F) * width;
         float var6 = (corner.y / corner.w * 0.5F + 0.5F) * height;
         var4[0] = Math.min(var4[0], var5);
         var4[1] = Math.min(var4[1], var6);
         var4[2] = Math.max(var4[2], var5);
         var4[3] = Math.max(var4[3], var6);
      }
   }

   private static void step(s.h var0, float var1, boolean var2, int var3, float var4) {
      float var5 = 1.0F - (float)Math.exp(-dt * 9.0);
      var0.presence = var0.presence + (var1 - var0.presence) * var5;
      var0.focus = var0.focus + ((var2 ? 1.0F : 0.0F) - var0.focus) * (1.0F - (float)Math.exp(-dt * 8.0));
      var0.reveal = Math.min(1.0F, var0.reveal + dt / 0.6F);
      var0.flash = var0.flash * (float)Math.exp(-dt * 5.0);
      var0.ripple = Math.min(1.0F, var0.ripple + dt / 0.7F);
      float var6 = var0.tint <= 0.001F && var4 > 0.0F ? 1.0F : 1.0F - (float)Math.exp(-dt * 4.0);
      if (var4 > 0.0F) {
         var0.tintR = var0.tintR + ((var3 >> 16 & 0xFF) / 255.0F - var0.tintR) * var6;
         var0.tintG = var0.tintG + ((var3 >> 8 & 0xFF) / 255.0F - var0.tintG) * var6;
         var0.tintB = var0.tintB + ((var3 & 0xFF) / 255.0F - var0.tintB) * var6;
      }

      var0.tint = var0.tint + (var4 - var0.tint) * (1.0F - (float)Math.exp(-dt * 4.0));
   }

   private static void fillSlot(int var0, s.h var1, float var2, float var3) {
      slots[var0 + 4] = var1.tintR;
      slots[var0 + 5] = var1.tintG;
      slots[var0 + 6] = var1.tintB;
      slots[var0 + 7] = var1.tint;
      slots[var0 + 8] = var1.presence;
      slots[var0 + 9] = var1.focus;
      slots[var0 + 10] = var1.flash;
      slots[var0 + 11] = var1.ripple;
      slots[var0 + 12] = smoothstep(0.0F, 1.0F, var1.reveal);
      slots[var0 + 13] = var2;
      slots[var0 + 14] = var1.seed;
      slots[var0 + 15] = var3;
   }

   private static void project(Matrix4f var0, float var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = Float.POSITIVE_INFINITY;
      float var9 = Float.POSITIVE_INFINITY;
      float var10 = Float.NEGATIVE_INFINITY;
      float var11 = Float.NEGATIVE_INFINITY;

      for (int var12 = 0; var12 < 8; var12++) {
         var0.transform(
            corner.set(var1 + ((var12 & 1) == 0 ? -var4 : var4), var2 + ((var12 & 2) == 0 ? var5 : var6), var3 + ((var12 & 4) == 0 ? -var4 : var4), 1.0F)
         );
         if (corner.w <= 0.05F) {
            var9 = 0.0F;
            var8 = 0.0F;
            var10 = width;
            var11 = height;
            break;
         }

         float var13 = (corner.x / corner.w * 0.5F + 0.5F) * width;
         float var14 = (corner.y / corner.w * 0.5F + 0.5F) * height;
         var8 = Math.min(var8, var13);
         var9 = Math.min(var9, var14);
         var10 = Math.max(var10, var13);
         var11 = Math.max(var11, var14);
      }

      slots[var7] = var8;
      slots[var7 + 1] = var9;
      slots[var7 + 2] = var10;
      slots[var7 + 3] = var11;
   }

   private static void clampToScreen(int var0) {
      slots[var0] = Math.max(0.0F, slots[var0]);
      slots[var0 + 1] = Math.max(0.0F, slots[var0 + 1]);
      slots[var0 + 2] = Math.min((float)width, slots[var0 + 2]);
      slots[var0 + 3] = Math.min((float)height, slots[var0 + 3]);
   }

   private static float visibility(class_310 var0, float var1) {
      class_5636 var2 = var0.field_1773.method_19418().method_19334();

      float var3 = switch (var2) {
         case field_27886 -> 30.0F;
         case field_27885, field_27887 -> 3.0F;
         default -> Float.MAX_VALUE;
      };
      class_746 var4 = var0.field_1724;
      if (var4 != null && (var4.method_6059(class_1294.field_5919) || var4.method_6059(class_1294.field_38092))) {
         var3 = Math.min(var3, 8.0F);
      }

      return var3 == Float.MAX_VALUE ? 1.0F : 1.0F - smoothstep(var3 * 0.45F, var3, var1);
   }

   public static void composite() {
      boolean var0 = maskStarted;
      maskStarted = false;
      if (active && var0) {
         long var1 = System.nanoTime();

         try {
            class_310 var3 = class_310.method_1551();
            class_276 var4 = var3.method_1522();
            GpuTextureView var5 = var4.method_71639();
            if (var5 == null || !TARGETS.fits(var4.field_1482, var4.field_1481)) {
               return;
            }

            int var6 = reach();
            if (!rects(var6)) {
               return;
            }

            GpuDevice var7 = RenderSystem.getDevice();
            CommandEncoder var8 = var7.createCommandEncoder();
            ensureUniforms(var7);
            writeUniforms(var8, var6);
            int var9 = writeSteps(var8, var6);
            class_12137 var10 = RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST);
            GpuQuery var11 = timing ? beginTiming(var8) : null;

            try {
               int var12 = rectCount * 6;
               pass(
                  var8,
                  "coarse field",
                  TARGETS.coarseAView,
                  true,
                  dev.uwuclient.er.p.x.RADIANCE_SEED,
                  var12,
                  var1x -> var1x.bindTexture("MaskSampler", TARGETS.maskView, var10)
               );
               GpuTextureView var13 = TARGETS.coarseAView;
               GpuTextureView var14 = TARGETS.coarseBView;

               for (int var15 = 0; var15 < var9; var15++) {
                  GpuTextureView var16 = var13;
                  long var17 = (long)var15 * stepStride;
                  pass(var8, "flood " + var15, var14, var15 == 0, dev.uwuclient.er.p.x.RADIANCE_FLOOD, var12, var4x -> {
                     var4x.setUniform("RadianceStep", stepUniforms.slice(var17, 16L));
                     var4x.bindTexture("FloodSampler", var16, var10);
                  });
                  var13 = var14;
                  var14 = var16;
               }

               GpuTextureView var24 = var13;
               pass(var8, "field", TARGETS.fieldView, true, dev.uwuclient.er.p.x.RADIANCE_REFINE, var12, var2 -> {
                  var2.bindTexture("MaskSampler", TARGETS.maskView, var10);
                  var2.bindTexture("FloodSampler", var24, var10);
               });
               pass(var8, "light", var5, false, dev.uwuclient.er.p.x.RADIANCE, var12, var1x -> {
                  var1x.bindTexture("MaskSampler", TARGETS.maskView, var10);
                  var1x.bindTexture("FieldSampler", TARGETS.fieldView, var10);
               });
            } finally {
               if (var11 != null) {
                  var8.timerQueryEnd(var11);
                  pendingQuery = var11;
               }
            }

            if (timing) {
               timingCpu = timingCpu + (System.nanoTime() - var1) / 1000000.0;
            }
         } catch (Throwable var23) {
            fail(var23);
         }
      }
   }

   private static void pass(CommandEncoder var0, String var1, GpuTextureView var2, boolean var3, RenderPipeline var4, int var5, Consumer<RenderPass> var6) {
      RenderPass var7 = var0.createRenderPass(() -> "uwu client radiance " + var1, var2, var3 ? OptionalInt.of(0) : OptionalInt.empty());

      try {
         var7.setPipeline(var4);
         var7.setUniform("UwuClientRadiance", uniforms);
         var7.setUniform("UwuClientRadianceSlots", slotUniforms);
         var6.accept(var7);
         var7.draw(0, var5);
      } catch (Throwable var11) {
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var10) {
               var11.addSuppressed(var10);
            }
         }

         throw var11;
      }

      if (var7 != null) {
         var7.close();
      }
   }

   private static int reach() {
      float var0 = haloReach() * halo;
      float var1 = auraReach() * 2.05F * wisps;
      float var2 = Math.max(var0, var1);

      for (int var3 = 1; var3 < slotCount; var3++) {
         if (slots[var3 * 16 + 11] < 1.0F) {
            var2 = Math.max(var2, 52.0F);
            break;
         }
      }

      if (sparkles > 0.01F) {
         var2 = Math.max(var2, 12.0F);
      }

      return Math.min(126, (int)Math.ceil((lineWidth + var2) * px + 3.0F));
   }

   private static boolean rects(int var0) {
      rectCount = 0;
      float[] var1 = new float[slotCount * 4];
      int var2 = 0;

      for (int var3 = 1; var3 < slotCount; var3++) {
         int var4 = var3 * 16;
         if (!(slots[var4 + 2] < slots[var4]) && !(slots[var4 + 8] <= 0.002F) && (var3 >= 3 || handDrawn)) {
            float var5 = Math.max(0.0F, slots[var4] - var0);
            float var6 = Math.max(0.0F, slots[var4 + 1] - var0);
            float var7 = Math.min((float)width, slots[var4 + 2] + var0);
            float var8 = Math.min((float)height, slots[var4 + 3] + var0);
            if (!(var5 >= var7) && !(var6 >= var8)) {
               var1[var2 * 4] = var5;
               var1[var2 * 4 + 1] = var6;
               var1[var2 * 4 + 2] = var7;
               var1[var2 * 4 + 3] = var8;
               var2++;
            }
         }
      }

      if (var2 == 0) {
         return false;
      } else {
         boolean var9 = true;

         while (var9) {
            var9 = false;

            for (int var10 = 0; var10 < var2 && !var9; var10++) {
               for (int var13 = var10 + 1; var13 < var2; var13++) {
                  if (var1[var10 * 4] <= var1[var13 * 4 + 2]
                     && var1[var13 * 4] <= var1[var10 * 4 + 2]
                     && var1[var10 * 4 + 1] <= var1[var13 * 4 + 3]
                     && var1[var13 * 4 + 1] <= var1[var10 * 4 + 3]) {
                     var1[var10 * 4] = Math.min(var1[var10 * 4], var1[var13 * 4]);
                     var1[var10 * 4 + 1] = Math.min(var1[var10 * 4 + 1], var1[var13 * 4 + 1]);
                     var1[var10 * 4 + 2] = Math.max(var1[var10 * 4 + 2], var1[var13 * 4 + 2]);
                     var1[var10 * 4 + 3] = Math.max(var1[var10 * 4 + 3], var1[var13 * 4 + 3]);
                     System.arraycopy(var1, --var2 * 4, var1, var13 * 4, 4);
                     var9 = true;
                     break;
                  }
               }
            }
         }

         if (var2 > 16) {
            for (int var11 = 1; var11 < var2; var11++) {
               var1[0] = Math.min(var1[0], var1[var11 * 4]);
               var1[1] = Math.min(var1[1], var1[var11 * 4 + 1]);
               var1[2] = Math.max(var1[2], var1[var11 * 4 + 2]);
               var1[3] = Math.max(var1[3], var1[var11 * 4 + 3]);
            }

            var2 = 1;
         }

         for (int var12 = 0; var12 < var2; var12++) {
            rects[var12 * 4] = (float)Math.floor(var1[var12 * 4]) / width * 2.0F - 1.0F;
            rects[var12 * 4 + 1] = (float)Math.floor(var1[var12 * 4 + 1]) / height * 2.0F - 1.0F;
            rects[var12 * 4 + 2] = (float)Math.ceil(var1[var12 * 4 + 2]) / width * 2.0F - 1.0F;
            rects[var12 * 4 + 3] = (float)Math.ceil(var1[var12 * 4 + 3]) / height * 2.0F - 1.0F;
         }

         rectCount = var2;
         return true;
      }
   }

   private static void writeUniforms(CommandEncoder var0, int var1) {
      float var2 = haloReach() * px;
      float var3 = auraReach() * px;
      Std140Builder var4 = Std140Builder.intoBuffer(staging.clear())
         .putVec4(width, height, px, flow)
         .putVec4(lineWidth * px, line, halo, wisps)
         .putVec4(var2, var3, 0.4F + 0.8F * glow, fill)
         .putVec4(palette[0], palette[1], palette[2], fade)
         .putVec4(palette[3], palette[4], palette[5], var1)
         .putVec4(palette[6], palette[7], palette[8], sparkles);

      for (int var5 = 0; var5 < 16; var5++) {
         var4.putVec4(rects[var5 * 4], rects[var5 * 4 + 1], rects[var5 * 4 + 2], rects[var5 * 4 + 3]);
      }

      var0.writeToBuffer(uniforms.slice(), var4.get());
      Std140Builder var7 = Std140Builder.intoBuffer(slotStaging.clear());

      for (byte var6 = 0; var6 < slotCount * 16; var6 += 4) {
         var7.putVec4(slots[var6], slots[var6 + 1], slots[var6 + 2], slots[var6 + 3]);
      }

      var0.writeToBuffer(slotUniforms.slice(0L, slotCount * 16L * 4L), var7.get());
   }

   private static float haloReach() {
      return 12.0F + 36.0F * glow;
   }

   private static float auraReach() {
      return 14.0F + 34.0F * glow;
   }

   private static int writeSteps(CommandEncoder var0, int var1) {
      int var2 = Integer.highestOneBit(Math.max(1, (var1 + 1) / 2));
      int var3 = 0;
      stepStaging.clear();

      for (int var4 = var2; var4 >= 1 && var3 < 8; var4 >>= 1) {
         stepStaging.putFloat(var3++ * stepStride, var4);
      }

      stepStaging.limit(var3 * stepStride);
      var0.writeToBuffer(stepUniforms.slice(0L, (long)var3 * stepStride), stepStaging);
      return var3;
   }

   private static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return !o.inUse()
         && valid(var0, dev.uwuclient.er.p.x.RADIANCE_MASK)
         && valid(var0, dev.uwuclient.er.p.x.RADIANCE_SEED)
         && valid(var0, dev.uwuclient.er.p.x.RADIANCE_FLOOD)
         && valid(var0, dev.uwuclient.er.p.x.RADIANCE_REFINE)
         && valid(var0, dev.uwuclient.er.p.x.RADIANCE);
   }

   private static boolean valid(GpuDevice var0, RenderPipeline var1) {
      return var0.precompilePipeline(var1).isValid();
   }

   private static void ensureUniforms(GpuDevice var0) {
      if (uniforms == null) {
         uniforms = var0.createBuffer(() -> "uwu client radiance uniforms", 136, 352L);
         staging = MemoryUtil.memAlloc(352);
         slotUniforms = var0.createBuffer(() -> "uwu client radiance slots", 136, 8192L);
         slotStaging = MemoryUtil.memAlloc(8192);
         stepStride = Math.max(16, var0.getUniformOffsetAlignment());
         stepUniforms = var0.createBuffer(() -> "uwu client radiance flood steps", 136, stepStride * 8L);
         stepStaging = MemoryUtil.memCalloc(stepStride * 8);
      }
   }

   private static void fail(Throwable var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client radiance failed", var0);
      }
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingGpu = 0.0;
      timingCpu = 0.0;
      timingFrames = 0;
   }

   private static GpuQuery beginTiming(CommandEncoder var0) {
      if (pendingQuery != null) {
         OptionalLong var1 = pendingQuery.getValue();
         if (var1.isEmpty()) {
            return null;
         }

         pendingQuery.close();
         pendingQuery = null;
         timingGpu = timingGpu + var1.getAsLong() / 1000000.0;
         if (++timingFrames == 240) {
            qo.LOGGER
               .info(
                  "uwu client radiance: {} ms CPU, {} ms GPU per frame ({} slots, {} rects, {}x{}, {})",
                  new Object[]{
                     String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames),
                     String.format(Locale.ROOT, "%.3f", timingGpu / timingFrames),
                     slotCount - 3 + (handDrawn ? 2 : 0),
                     rectCount,
                     width,
                     height,
                     y.RADIANCE.style.get()
                  }
               );
            timingGpu = 0.0;
            timingCpu = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static void reset(float[] var0) {
      var0[0] = var0[1] = Float.POSITIVE_INFINITY;
      var0[2] = var0[3] = Float.NEGATIVE_INFINITY;
   }

   private static float hash(int var0) {
      int var1 = var0 * -1640531527;
      var1 ^= var1 >>> 15;
      var1 *= -2048144789;
      var1 ^= var1 >>> 13;
      return (var1 & 65535) / 65536.0F;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float approach(float var0, float var1, float var2) {
      return var0 < var1 ? Math.min(var1, var0 + var2) : Math.max(var1, var0 - var2);
   }

   private static void set(float[] var0, int var1, int var2) {
      var0[var1] = (var2 >> 16 & 0xFF) / 255.0F;
      var0[var1 + 1] = (var2 >> 8 & 0xFF) / 255.0F;
      var0[var1 + 2] = (var2 & 0xFF) / 255.0F;
   }

private static final class h {
      final float seed;
      float presence;
      float focus;
      float flash;
      float ripple = 1.0F;
      float reveal;
      float tintR;
      float tintG;
      float tintB;
      float tint;
      long seen;

      h(float var1) {
         this.seed = var1;
      }

      void restart() {
         this.presence = 0.0F;
         this.reveal = 0.0F;
         this.flash = 0.0F;
         this.ripple = 1.0F;
      }

}

   private record i(boolean arm, boolean held) implements w.a {
      @Override
      public int marker() {
         if (s.submittingItem) {
            return this.held ? 1006632962 : 0;
         } else {
            return this.arm ? 1006632961 : 0;
         }
      }

      private float[] bounds() {
         return s.submittingItem ? s.heldBounds : s.armBounds;
      }

      @Override
      public void model(class_3879<?> var1, class_4587 var2) {
         s.measure(var1.method_63512(), var2, this.bounds());
      }

      @Override
      public void part(class_630 var1, class_4587 var2) {
         s.measure(var1, var2, this.bounds());
      }

      @Override
      public void quads(List<class_777> var1, class_4587 var2) {
         Matrix4f var3 = var2.method_23760().method_23761();
         float[] var4 = this.bounds();

         for (class_777 var6 : var1) {
            for (int var7 = 0; var7 < 4; var7++) {
               Vector3fc var8 = var6.method_76648(var7);
               s.include(var3, var8.x(), var8.y(), var8.z(), var4);
            }
         }
      }

      @Override
      public void block(class_4587 var1) {
         Matrix4f var2 = var1.method_23760().method_23761();
         float[] var3 = this.bounds();

         for (int var4 = 0; var4 < 8; var4++) {
            s.include(var2, (float)(var4 & 1), (float)(var4 >> 1 & 1), (float)(var4 >> 2 & 1), var3);
         }
      }

}

   private record k(long frame, int slot) {
}

   private static final class n implements class_4588 {
      static final s.n INSTANCE = new s.n();

      public class_4588 method_22912(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_1336(int var1, int var2, int var3, int var4) {
         return this;
      }

      public class_4588 method_39415(int var1) {
         return this;
      }

      public class_4588 method_22913(float var1, float var2) {
         return this;
      }

      public class_4588 method_60796(int var1, int var2) {
         return this;
      }

      public class_4588 method_22921(int var1, int var2) {
         return this;
      }

      public class_4588 method_22914(float var1, float var2, float var3) {
         return this;
      }

      public class_4588 method_75298(float var1) {
         return this;
      }

}
}
