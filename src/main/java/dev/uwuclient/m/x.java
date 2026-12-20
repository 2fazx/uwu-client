package dev.uwuclient.m;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.mixin.M1585;
import it.unimi.dsi.fastutil.ints.Int2FloatOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2FloatMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10275;
import net.minecraft.class_1109;
import net.minecraft.class_11658;
import net.minecraft.class_11659;
import net.minecraft.class_11890;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1510;
import net.minecraft.class_1528;
import net.minecraft.class_1531;
import net.minecraft.class_1569;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_898;
import net.minecraft.class_922;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import net.minecraft.class_10017.class_11680;
import org.joml.Vector3f;

public final class x {
   private static final RenderStateDataKey<q> DISSOLVE = RenderStateDataKey.create(() -> "uwuclient:afterglow");
   private static final float DURATION = 1.45F;
   private static final float DISSOLVE_START = 0.08F;
   private static final float EDGE = 0.05F;
   private static final float DENSITY = 5.0F;
   private static final float MIN_MOTES = 14.0F;
   private static final float MAX_MOTES = 200.0F;
   private static final float YOURS_WINDOW = 8.0F;
   private static final float PREVIEW_GONE = 0.55F;
   private static final float PREVIEW_BACK = 1.0F;
   private static final class_3414 SHIMMER = class_3414.method_47908(qo.id("world.afterglow"));
   private static final long SHIMMER_INTERVAL = 90000000L;
   private static final Int2ObjectOpenHashMap<q> DISSOLVES = new Int2ObjectOpenHashMap();
   private static final Int2FloatOpenHashMap HITS = new Int2FloatOpenHashMap();
   private static final y MOTES = new y();
   private static final class_5819 RANDOM = class_5819.method_43047();
   private static final Vector3f POINT = new Vector3f();
   private static long lastNanos;
   private static long lastShimmer;
   private static float time;
   private static class_638 lastLevel;
   private static float freeze = -1.0F;
   private static boolean timing;
   private static double timingCpu;
   private static int timingFrames;
   private static final float[] palette = new float[9];
   private static final float[] paletteTarget = new float[9];
   private static float glow;
   private static boolean settled;
   private static float packedFirst;
   private static float packedSecond;
   private static float packedAccent;

   private x() {
   }

   public static void beginFrame() {
      if (!B0.m38()) {
         long var0 = System.nanoTime();
         boolean var2 = lastNanos != 0L && var0 - lastNanos < 500000000L;
         float var3 = var2 ? Math.min((float)(var0 - lastNanos) / 1.0E9F, 0.1F) : 0.0F;
         lastNanos = var0;
         time += var3;
         class_310 var4 = class_310.method_1551();
         a var5 = dev.uwuclient.eb.y.AFTERGLOW;
         if (var4.field_1687 != lastLevel) {
            lastLevel = var4.field_1687;
            DISSOLVES.clear();
            HITS.clear();
            MOTES.clear();
         }

         if (!var5.enabled()) {
            DISSOLVES.clear();
            settled = false;
         } else {
            ease(var5, var3);
         }

         ObjectIterator var6 = DISSOLVES.values().iterator();

         while (var6.hasNext()) {
            q var7 = (q)var6.next();
            if (!var7.ghost) {
               class_1309 var8 = var7.entity;
               if (var8.method_31481()) {
                  if (var7.state == null || var7.finished() || var8 == var4.field_1724) {
                     var6.remove();
                     continue;
                  }

                  var7.ghost = true;
               } else if (!var8.method_29504() && !var7.preview) {
                  var6.remove();
                  continue;
               }
            }

            advance(var7, var5, var3);
            if (var7.preview && var7.age >= var7.duration + 0.55F + 1.0F) {
               var6.remove();
            } else if (var7.ghost && var7.finished()) {
               if (qo.DEV) {
                  qo.LOGGER
                     .info(
                        "uwu client afterglow: {} dissolved ({} quads, {} square blocks, height {}, {} motes)",
                        new Object[]{
                           var7.entity.method_5864().method_35050(),
                           var7.quadCount,
                           String.format(Locale.ROOT, "%.2f", var7.area),
                           String.format(Locale.ROOT, "%.2f", var7.height),
                           var7.released
                        }
                     );
               }

               var6.remove();
            }
         }

         MOTES.update(var3, time);
         ObjectIterator var9 = HITS.int2FloatEntrySet().iterator();

         while (var9.hasNext()) {
            if (time - ((Entry)var9.next()).getFloatValue() > 8.0F) {
               var9.remove();
            }
         }

         if (timing && (!DISSOLVES.isEmpty() || MOTES.count > 0)) {
            timingCpu = timingCpu + (System.nanoTime() - var0) / 1000000.0;
            if (++timingFrames == 120) {
               qo.LOGGER
                  .info(
                     "uwu client afterglow: {} ms CPU per frame ({} dissolving, {} motes)",
                     new Object[]{String.format(Locale.ROOT, "%.3f", timingCpu / timingFrames), DISSOLVES.size(), MOTES.count}
                  );
               timingCpu = 0.0;
               timingFrames = 0;
            }
         }
      }
   }

   private static void advance(q var0, a var1, float var2) {
      var0.age = freeze >= 0.0F ? freeze * var0.duration : var0.age + var2;
      float var3 = Math.clamp(var0.age / var0.duration, 0.0F, 1.0F);
      if (var0.preview && var0.age > var0.duration + 0.55F) {
         float var4 = Math.clamp((var0.age - var0.duration - 0.55F) / 1.0F, 0.0F, 1.0F);
         float var5 = 1.0F - var4 * var4 * (3.0F - 2.0F * var4);
         var0.progress = Math.min(var5, 0.999F);
         var0.front = front(var5);
         var0.charge = smoothstep(0.0F, 0.3F, var5);
         var0.flash = 0.6F * flash(var5);
      } else {
         var0.progress = var3;
         var0.front = front(var3);
         var0.charge = smoothstep(0.0F, 0.14F, var3);
         var0.flash = flash(var3);
         release(var0, var1, var2);
      }
   }

   private static float front(float var0) {
      float var1 = Math.clamp((var0 - 0.08F) / 0.92F, 0.0F, 1.0F);
      var1 = var1 * var1 * (3.0F - 2.0F * var1);
      return -0.05F + 1.051F * var1;
   }

   private static float flash(float var0) {
      float var1 = Math.clamp(var0 / 0.2F, 0.0F, 1.0F);
      float var2 = class_3532.method_15374(var1 * (float) Math.PI);
      return var2 * var2 * (1.0F - 0.4F * var1);
   }

   private static void ease(a var0, float var1) {
      dev.uwuclient.et.s var2 = dev.uwuclient.et.s.resolve(var0.palette.get(), var0.color.argb());
      set(paletteTarget, 0, var2.first);
      set(paletteTarget, 3, var2.second);
      set(paletteTarget, 6, var2.accent);
      float var3 = settled ? 1.0F - (float)Math.exp(-var1 * 3.5) : 1.0F;

      for (int var4 = 0; var4 < palette.length; var4++) {
         palette[var4] = palette[var4] + (paletteTarget[var4] - palette[var4]) * var3;
      }

      glow = glow + (var0.glow.floatValue() - glow) * var3;
      settled = true;
      packedFirst = pack(palette, 0);
      packedSecond = pack(palette, 3);
      packedAccent = pack(palette, 6);
   }

   private static void release(q var0, a var1, float var2) {
      if (var0.quadCount != 0) {
         float[] var3 = var0.sparks;
         if (var3 == null) {
            float var4 = Math.clamp(var0.area * 5.0F, 14.0F, 200.0F) * var1.amount.floatValue();
            var0.plan(Math.round(var4), RANDOM);
            var3 = var0.sparks;
         }

         if (var3 != null && var0.sparkCount != 0) {
            float var7 = 1.0F + 0.6F * var0.flash;
            if (freeze >= 0.0F) {
               for (int var5 = Math.round(var0.sparkCount * var2 / var0.duration * (1.0F + RANDOM.method_43057())); var5 > 0; var5--) {
                  int var6 = RANDOM.method_43048(var0.sparkCount);
                  if (Math.abs(var3[var6 * 4 + 3] - var0.front) < 0.12F) {
                     spark(var0, var3, var6, var7);
                  }
               }
            } else {
               while (var0.released < var0.sparkCount && var3[var0.released * 4 + 3] <= var0.front) {
                  spark(var0, var3, var0.released++, var7);
               }
            }
         }
      }
   }

   private static void spark(q var0, float[] var1, int var2, float var3) {
      int var4 = (int)var1[var2 * 4];
      if (var4 < var0.quadCount) {
         var0.point(var4, var1[var2 * 4 + 1], var1[var2 * 4 + 2], POINT);
         double var5 = var0.feetX + POINT.x;
         double var7 = var0.feetY + POINT.y;
         double var9 = var0.feetZ + POINT.z;
         float var11 = var0.normal(var4, 0);
         float var12 = var0.normal(var4, 1);
         float var13 = var0.normal(var4, 2);
         MOTES.emit(var0.style, var5, var7, var9, var11, var12, var13, var3);
         if (RANDOM.method_43056()) {
            MOTES.emit(h.BLOOM, var5, var7, var9, var11, var12, var13, 1.0F);
         }
      }
   }

   public static void addPass(class_9909 var0, class_9960 var1, GpuBufferSlice var2) {
      if (!B0.m38()) {
         if (MOTES.count > 0) {
            MOTES.addPass(var0, var1, var2, palette, glow, time);
         }
      }
   }

   public static void extract(class_1297 var0, class_10017 var1) {
      a var2 = dev.uwuclient.eb.y.AFTERGLOW;
      if (var2.enabled() && var0 instanceof class_1309 var3 && var1 instanceof class_10042 var4) {
         q var5 = (q)DISSOLVES.get(var3.method_5628());
         if (var5 == null || var5.entity != var3) {
            if (!var3.method_29504() || !takes(var3, var2) || !ready()) {
               return;
            }

            var5 = new q(var3, (var3.method_5628() * 625341585 ^ 1597334677) & 16777215, h.byName(var2.style.get()));
            var5.duration = 1.45F / var2.speed.floatValue();
            DISSOLVES.put(var3.method_5628(), var5);
            advance(var5, var2, 0.0F);
            if (var2.sound.enabled()) {
               shimmer(var3, var2.speed.floatValue());
            }
         }

         var5.state = var1;
         var5.feetX = var1.field_53325;
         var5.feetY = var1.field_53326;
         var5.feetZ = var1.field_53327;
         if (var5.quadCount == 0) {
            var5.bottom = 0.0F;
            var5.height = Math.max(var1.field_53330, 0.2F);
         }

         var5.yaw = (180.0F - var4.field_53446) * (float) (Math.PI / 180.0);
         if (var5.preview) {
            var4.field_53449 = var5.age <= var5.duration + 0.55F ? var5.age * 20.0F : 0.0F;
         }

         if (var2.fall.enabled()) {
            float var6 = Math.min(1.0F, class_3532.method_15355(Math.max(0.0F, (var4.field_53449 - 1.0F) / 20.0F * 1.6F)));
            var5.flip = var6 * flipDegrees(var3) * (float) (Math.PI / 180.0);
         } else {
            var4.field_53449 = 0.0F;
            var5.flip = 0.0F;
         }

         var4.field_53460 = false;
         var1.field_53335 = false;
         var1.setData(DISSOLVE, var5);
      }
   }

   public static boolean beginSubmit(class_10017 var0, double var1, double var3, double var5) {
      q var7 = (q)var0.getData(DISSOLVE);
      if (var7 == null) {
         return false;
      } else if (var7.finished()) {
         return true;
      } else {
         var7.originX = (float)var1;
         var7.originY = (float)var3;
         var7.originZ = (float)var5;
         return false;
      }
   }

   public static boolean dissolving(class_10017 var0) {
      return var0.getData(DISSOLVE) != null;
   }

   public static class_11659 collector(class_10017 var0, class_11659 var1) {
      q var2 = (q)var0.getData(DISSOLVE);
      return (class_11659)(var2 == null ? var1 : new z(var1, var1, var2));
   }

   public static List<class_11680> shadow(class_10017 var0, List<class_11680> var1) {
      q var2 = (q)var0.getData(DISSOLVE);
      return var2 == null ? var1 : var2.shadow(var1);
   }

   public static void submitGhosts(class_898 var0, class_11658 var1, class_4587 var2, class_11659 var3) {
      if (!DISSOLVES.isEmpty()) {
         class_243 var4 = var1.field_63082.field_63078;
         ObjectIterator var5 = DISSOLVES.values().iterator();

         while (var5.hasNext()) {
            q var6 = (q)var5.next();
            class_10017 var7 = var6.state;
            if (var6.ghost && var7 != null && !var6.finished()) {
               var7.field_61821 = 0;
               var0.method_72976(
                  var7,
                  var1.field_63082,
                  var7.field_53325 - var4.field_1352,
                  var7.field_53326 - var4.field_1351,
                  var7.field_53327 - var4.field_1350,
                  var2,
                  var3
               );
            }
         }
      }
   }

   public static boolean hidesPoof(class_1309 var0) {
      return dev.uwuclient.eb.y.AFTERGLOW.enabled() && DISSOLVES.containsKey(var0.method_5628());
   }

   public static boolean preview(class_1309 var0) {
      a var1 = dev.uwuclient.eb.y.AFTERGLOW;
      if (!ready()) {
         return false;
      } else {
         q var2 = new q(var0, (var0.method_5628() * 625341585 ^ 1597334677 ^ RANDOM.method_43048(65536)) & 16777215, h.byName(var1.style.get()));
         var2.duration = 1.45F / var1.speed.floatValue();
         var2.preview = true;
         DISSOLVES.put(var0.method_5628(), var2);
         advance(var2, var1, 0.0F);
         if (var1.sound.enabled()) {
            lastShimmer = 0L;
            shimmer(var0, var1.speed.floatValue());
         }

         return true;
      }
   }

   public static boolean previewReady() {
      return ready();
   }

   public static float previewLength() {
      return 1.45F / dev.uwuclient.eb.y.AFTERGLOW.speed.floatValue() + 0.55F + 1.0F;
   }

   public static float previewGone() {
      return 1.45F / dev.uwuclient.eb.y.AFTERGLOW.speed.floatValue() + 0.55F;
   }

   public static void previewEnd(class_1309 var0) {
      q var1 = (q)DISSOLVES.get(var0.method_5628());
      if (var1 != null && var1.preview) {
         DISSOLVES.remove(var0.method_5628());
      }
   }

   public static void onDamage(class_1297 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      if (var0 != null && var2.field_1724 != null && var1 == var2.field_1724.method_5628() && var0 != var2.field_1724) {
         HITS.put(var0.method_5628(), time);
      }
   }

   private static boolean takes(class_1309 var0, a var1) {
      if (!(var0 instanceof class_1510) && !(var0 instanceof class_1528) && !(var0 instanceof class_10275) && !(var0 instanceof class_1531)) {
         boolean var2 = var0 instanceof class_11890;
         String var4 = var1.who.get();

         boolean var3 = switch (var4) {
            case "Players" -> var2;
            case "Players & monsters" -> var2 || var0 instanceof class_1569;
            default -> true;
         };
         return var3 && (!var1.yours.enabled() || yours(var0));
      } else {
         return false;
      }
   }

   private static void shimmer(class_1309 var0, float var1) {
      long var2 = System.nanoTime();
      if (var2 - lastShimmer >= 90000000L) {
         lastShimmer = var2;
         float var4 = Math.clamp((0.94F + RANDOM.method_43057() * 0.12F) * (float)Math.sqrt(var1), 0.75F, 1.35F);
         class_310.method_1551()
            .method_1483()
            .method_4873(
               new class_1109(
                  SHIMMER,
                  var0.method_5634(),
                  0.8F,
                  var4,
                  class_5819.method_43047(),
                  var0.method_23317(),
                  var0.method_23318() + var0.method_17682() * 0.6,
                  var0.method_23321()
               )
            );
      }
   }

   private static boolean ready() {
      GpuDevice var0 = RenderSystem.getDevice();
      return !B0.m39()
         && var0.precompilePipeline(dev.uwuclient.er.p.x.AFTERGLOW).isValid()
         && var0.precompilePipeline(dev.uwuclient.er.p.x.AFTERGLOW_TRANSLUCENT).isValid()
         && var0.precompilePipeline(dev.uwuclient.er.p.x.AFTERGLOW_EMISSIVE).isValid();
   }

   private static boolean yours(class_1309 var0) {
      return HITS.containsKey(var0.method_5628()) && time - HITS.get(var0.method_5628()) <= 8.0F;
   }

   private static float flipDegrees(class_1309 var0) {
      return class_310.method_1551().method_1561().method_3953(var0) instanceof class_922 var2 ? ((M1585)var2).uwuclient$flipDegrees() : 90.0F;
   }

   static float packedFirst() {
      return packedFirst;
   }

   static float packedSecond() {
      return packedSecond;
   }

   static float packedAccent() {
      return packedAccent;
   }

   static float glow() {
      return glow;
   }

   public static void setFreeze(float var0) {
      freeze = var0 < 0.0F ? -1.0F : Math.min(var0, 0.999F);
   }

   public static void setTiming(boolean var0) {
      timing = var0;
      timingCpu = 0.0;
      timingFrames = 0;
      MOTES.setTiming(var0);
   }

   static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static void set(float[] var0, int var1, int var2) {
      var0[var1] = (var2 >> 16 & 0xFF) / 255.0F;
      var0[var1 + 1] = (var2 >> 8 & 0xFF) / 255.0F;
      var0[var1 + 2] = (var2 & 0xFF) / 255.0F;
   }

   private static float pack(float[] var0, int var1) {
      int var2 = Math.round(Math.clamp(var0[var1], 0.0F, 1.0F) * 255.0F);
      int var3 = Math.round(Math.clamp(var0[var1 + 1], 0.0F, 1.0F) * 255.0F);
      int var4 = Math.round(Math.clamp(var0[var1 + 2], 0.0F, 1.0F) * 255.0F);
      return var2 << 16 | var3 << 8 | var4;
   }
}
