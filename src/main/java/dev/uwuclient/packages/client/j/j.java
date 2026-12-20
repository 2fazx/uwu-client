package dev.uwuclient.packages.client.j;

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
import dev.uwuclient.j.n;
import dev.uwuclient.loader.vault.NativeModuleVault;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.OptionalInt;
import java.util.OptionalLong;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_10789;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_290;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.lwjgl.system.MemoryUtil;

public final class j {
   private static final int MAX_RINGS = 32;
   private static final int UBO_SIZE = 1216;
   private static final double LIFT = 0.015;
   private static final float START = 0.14F;
   private static final float LINE = 0.034F;
   private static final float REACH = 0.26F;
   private static final float SPIN = 0.18F;
   private static final double OTHERS_RANGE = 64.0;
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(qo.id(NativeModuleVault.literal(j.class, "ingsNYgIk9XlW+AiYM3K5c4PimQvfMOZqcEb8tZiWtp4vnz+H2HyCAGFsIH4SAEfcA==")))
      .withVertexShader(qo.id(NativeModuleVault.literal(j.class, "oaqquB7yd2xmrxhYWoy83wXlmnHDnDUwjRD1seOI6vQA2y0oSADxWsv965ty")))
      .withFragmentShader(qo.id(NativeModuleVault.literal(j.class, "JWokUHwWKyi8KQsbv5le7lJ5QEBRPD2Nm7SGWMJBUY/mDVX4Ajbwbxo5u4Bj")))
      .withUniform(NativeModuleVault.literal(j.class, "jSWAbpU0rLbFl/w2SB9UqmHSqzbkC3PiKOu/Y8bxZg=="), class_10789.field_60031)
      .withUniform(NativeModuleVault.literal(j.class, "CtltxM0xExhRP7XC4fk7EEp0aR5ylYqmw14m4mJoOeDuS4fSCnz6lh8f0SKp"), class_10789.field_60031)
      .withSampler(NativeModuleVault.literal(j.class, "rrvDri2Ii85L6SR3Vi55ub427GVPTqM/jFRG19IhuPaspQnGsuOauQ=="))
      .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withCull(false)
      .withVertexFormat(class_290.field_60033, class_5596.field_27379)
      .build();
   private static final List<j.i> rings = new ArrayList<>();
   private static final Int2ObjectMap<j.r> footings = new Int2ObjectOpenHashMap();
   private static class_638 lastLevel;
   private static boolean framed;
   private static final Matrix4f viewProj = new Matrix4f();
   private static final Matrix4f inverse = new Matrix4f();
   private static double camX;
   private static double camY;
   private static double camZ;
   private static GpuBufferSlice fog;
   private static GpuBuffer uniforms;
   private static ByteBuffer staging;
   private static String lastError;
   private static float frozen = -1.0F;
   private static boolean demo;
   private static long lastDemo;
   private static boolean watchAll;
   private static boolean timing;
   private static GpuQuery pendingQuery;
   private static double timingMillis;
   private static int timingFrames;

   private j() {
   }

   public static void onJump(class_1309 var0) {
      class_310 var1 = class_310.method_1551();
      if (var0 == var1.field_1724 && y.JUMP_CIRCLES.enabled() && !var0.method_7325()) {
         spawn(var0.method_23317(), var0.method_23318(), var0.method_23321());
      }
   }

   public static void preview(class_1309 var0, double var1, double var3) {
      spawn(var0.method_23317() + var1, var0.method_23318(), var0.method_23321() + var3);
   }

   private static void spawn(double var0, double var2, double var4) {
      if (rings.size() >= 32) {
         rings.removeFirst();
      }

      rings.add(new j.i(var0, var2, var4, System.nanoTime(), ThreadLocalRandom.current().nextFloat()));
   }

   private static void watchOthers(class_310 var0, class_638 var1) {
      if (y.JUMP_CIRCLES.others.enabled() && var0.field_1724 != null) {
         int var2 = 0;
         if (watchAll) {
            for (class_1297 var4 : var1.method_18112()) {
               if (var4 instanceof class_1309 var5 && var4 != var0.field_1724) {
                  watch(var0.field_1724, var5);
                  var2++;
               }
            }
         } else {
            for (class_742 var8 : var1.method_18456()) {
               if (var8 != var0.field_1724) {
                  watch(var0.field_1724, var8);
                  var2++;
               }
            }
         }

         if (footings.size() > var2) {
            footings.values().removeIf(var0x -> !var0x.seen);
         }

         ObjectIterator var7 = footings.values().iterator();

         while (var7.hasNext()) {
            j.r var9 = (j.r)var7.next();
            var9.seen = false;
         }
      } else {
         footings.clear();
      }
   }

   private static void watch(class_746 var0, class_1309 var1) {
      j.r var2 = (j.r)footings.get(var1.method_5628());
      if (var2 == null) {
         footings.put(var1.method_5628(), new j.r(var1));
      } else {
         var2.seen = true;
         if (var1.field_6012 != var2.tick) {
            var2.tick = var1.field_6012;
            boolean var3 = var1.method_24828();
            if (var3) {
               var2.stand(var1);
            } else if (var2.grounded) {
               var2.leftAt = var1.field_6012;
               var2.leaving = true;
            }

            var2.grounded = var3;
            if (var2.leaving && !var3) {
               double var4 = var1.method_23318() - var2.y;
               if (var4 > 0.08) {
                  var2.leaving = false;
                  boolean var6 = var1.method_5756(var0)
                     || var1.method_7325()
                     || var1.method_5765()
                     || var1.method_5799()
                     || var1.method_6128()
                     || var1.field_6235 > 0
                     || var1.method_5858(var0) > 4096.0;
                  if (!var6) {
                     spawn(var2.x, var2.y, var2.z);
                  }
               } else if (var4 < -0.08 || var1.field_6012 - var2.leftAt > 4) {
                  var2.leaving = false;
               }
            }
         }
      }
   }

   public static void clear() {
      rings.clear();
      footings.clear();
   }

   public static void beginFrame(class_4184 var0, Matrix4fc var1, Matrix4fc var2, GpuBufferSlice var3) {
      framed = y.JUMP_CIRCLES.enabled();
      if (framed) {
         viewProj.set(var2).mul(var1);
         viewProj.invert(inverse);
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
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (var2 != lastLevel) {
         lastLevel = var2;
         clear();
      }

      if (var0 && var2 != null) {
         watchOthers(var1, var2);
         long var3 = System.nanoTime();
         float var5 = y.JUMP_CIRCLES.duration.floatValue();
         if (demo && var1.field_1724 != null && var3 - lastDemo > (long)((var5 + 0.4F) * 1.0E9F)) {
            lastDemo = var3;
            spawn(var1.field_1724.method_23317(), var1.field_1724.method_23318(), var1.field_1724.method_23321());
         }

         rings.removeIf(var3x -> age(var3x, var3, var5) >= 1.0F);
         if (!rings.isEmpty() && RenderSystem.getDevice().precompilePipeline(PIPELINE).isValid()) {
            try {
               draw(var1, var3, var5);
            } catch (Throwable var8) {
               String var7 = var8.toString();
               if (!var7.equals(lastError)) {
                  lastError = var7;
                  qo.LOGGER.error("uwu client jump circles failed", var8);
               }
            }
         }
      } else {
         if (!rings.isEmpty() || !footings.isEmpty()) {
            clear();
         }
      }
   }

   private static void draw(class_310 var0, long var1, float var3) {
      class_276 var4 = var0.method_1522();
      GpuTextureView var5 = var4.method_71639();
      GpuTextureView var6 = var4.method_71640();
      if (var5 != null && var6 != null && fog != null) {
         n var7 = y.JUMP_CIRCLES;
         s var8 = s.resolve(var7.palette.get(), var7.color.argb());
         float var9 = var7.size.floatValue();
         float var10 = var7.glow.floatValue();
         float var11 = 0.034F * (float)Math.sqrt(var9 / 1.2F);
         float var12 = 0.26F * (0.35F + 0.65F * var10) * (float)Math.sqrt(var9 / 1.2F);
         if (uniforms == null) {
            uniforms = RenderSystem.getDevice().createBuffer(() -> "uwu client jump circles", 136, 1216L);
            staging = MemoryUtil.memAlloc(1216);
         }

         Std140Builder var13 = Std140Builder.intoBuffer(staging.clear())
            .putMat4f(viewProj)
            .putMat4f(inverse)
            .putVec4(var4.field_1482, var4.field_1481, rings.size(), var12)
            .putVec4(channel(var8.first, 16), channel(var8.first, 8), channel(var8.first, 0), var10)
            .putVec4(channel(var8.second, 16), channel(var8.second, 8), channel(var8.second, 0), 0.0F)
            .putVec4(channel(var8.accent, 16), channel(var8.accent, 8), channel(var8.accent, 0), 0.0F);

         for (int var14 = 0; var14 < 32; var14++) {
            if (var14 >= rings.size()) {
               var13.putVec4(0.0F, 0.0F, 0.0F, 0.0F).putVec4(0.0F, 0.0F, 0.0F, 0.0F);
            } else {
               j.i var15 = rings.get(var14);
               float var16 = age(var15, var1, var3);
               float var17 = 1.0F - (1.0F - var16) * (1.0F - var16) * (1.0F - var16);
               float var18 = var9 * (0.14F + 0.86F * var17);
               float var19 = smoothstep(0.0F, 0.07F, var16);
               float var20 = 1.0F - smoothstep(0.38F, 1.0F, var16);
               var13.putVec4((float)(var15.x - camX), (float)(var15.y + 0.015 - camY), (float)(var15.z - camZ), var18)
                  .putVec4(var11 * 0.5F * (1.0F - 0.5F * var16), var19 * var20, var16, var15.spin + 0.18F * var17);
            }
         }

         CommandEncoder var28 = RenderSystem.getDevice().createCommandEncoder();
         var28.writeToBuffer(uniforms.slice(), var13.get());
         GpuQuery var29 = timing ? beginTiming(var28) : null;

         try {
            RenderPass var30 = var28.createRenderPass(() -> "uwu client jump circles", var5, OptionalInt.empty());

            try {
               var30.setPipeline(PIPELINE);
               RenderSystem.bindDefaultUniforms(var30);
               var30.setUniform("Fog", fog);
               var30.setUniform("UwuClientJumpCircles", uniforms);
               var30.bindTexture("DepthSampler", var6, RenderSystem.getSamplerCache().method_75294(FilterMode.NEAREST));
               var30.draw(0, rings.size() * 6);
            } catch (Throwable var26) {
               if (var30 != null) {
                  try {
                     var30.close();
                  } catch (Throwable var25) {
                     var26.addSuppressed(var25);
                  }
               }

               throw var26;
            }

            if (var30 != null) {
               var30.close();
            }
         } finally {
            if (var29 != null) {
               var28.timerQueryEnd(var29);
               pendingQuery = var29;
            }
         }
      }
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
               .info("uwu client jump circles: {} ms GPU per frame ({} rings)", String.format(Locale.ROOT, "%.3f", timingMillis / timingFrames), rings.size());
            timingMillis = 0.0;
            timingFrames = 0;
         }
      }

      return var0.timerQueryBegin();
   }

   private static float age(j.i var0, long var1, float var3) {
      return frozen >= 0.0F ? frozen : (float)(var1 - var0.born) / 1.0E9F / var3;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float channel(int var0, int var1) {
      return (var0 >>> var1 & 0xFF) / 255.0F;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "spawn":
            if (var2.field_1724 != null) {
               spawn(var2.field_1724.method_23317(), var2.field_1724.method_23318(), var2.field_1724.method_23321());
            }
            break;
         case "freeze":
            frozen = var1.length > 1 ? Math.clamp(Float.parseFloat(var1[1]), 0.0F, 0.999F) : 0.3F;
            break;
         case "unfreeze":
            frozen = -1.0F;
            break;
         case "clear":
            clear();
            break;
         case "demo":
            demo = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "watchall":
            watchAll = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "timing":
            timing = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            timingMillis = 0.0;
            timingFrames = 0;
            break;
         default:
            qo.LOGGER.info("Jump circles: {} rings, {} players watched, frozen at {}", new Object[]{rings.size(), footings.size(), frozen});
      }
   }

private record i(double x, double y, double z, long born, float spin) {
}

   private static final class r {
      double x;
      double y;
      double z;
      boolean grounded;
      boolean leaving;
      int leftAt;
      int tick;
      boolean seen = true;

      r(class_1309 var1) {
         this.stand(var1);
         this.grounded = var1.method_24828();
         this.tick = var1.field_6012;
      }

      void stand(class_1309 var1) {
         this.x = var1.method_23317();
         this.y = var1.method_23318();
         this.z = var1.method_23321();
         this.leaving = false;
      }

}
}
