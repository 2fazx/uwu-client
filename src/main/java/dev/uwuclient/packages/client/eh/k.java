package dev.uwuclient.packages.client.eh;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.eh.e;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.class_10042;
import net.minecraft.class_10055;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3300;
import net.minecraft.class_583;

public final class k {
   private static final Map<k.n, k.t> CACHE = new LinkedHashMap<>(32, 0.75F, true);
   private static final Map<k.n, Long> RETRY = new LinkedHashMap<>();
   private static final Set<k.n> PENDING = new HashSet<>();
   private static final ConcurrentLinkedQueue<k.c> READY = new ConcurrentLinkedQueue<>();
   private static final ThreadPoolExecutor WORKER = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(12), var0 -> {
      Thread var1 = new Thread(var0, "uwu client cute skins");
      var1.setDaemon(true);
      return var1;
   });
   private static volatile int generation;
   private static int cachedPixels;
   private static s.j lastLook;
   private static int lastTargets;
   private static Object lastLevel;

   private k() {
   }

   public static boolean applies(class_10042 var0) {
      e var1 = y.CUTE_WORLD;
      return var1.enabled() && var0 instanceof class_10055 ? var1.players.get() : var1.mobs.get();
   }

   public static class_2960 texture(class_2960 var0, class_10042 var1, class_583<?> var2) {
      if (!applies(var1)) {
         return var0;
      } else {
         boolean var3 = var1 instanceof class_10055;
         k.n var4 = new k.n(var0, var3 ? dev.uwuclient.packages.client.eh.n.PLAYER : dev.uwuclient.packages.client.eh.n.of(var2), var3);
         class_310 var5 = class_310.method_1551();
         class_1044 var6 = var5.method_1531().method_4619(var0);
         Object var7 = var6 instanceof class_1043 var8 ? var8.method_4525() : var6;
         k.t var16 = CACHE.get(var4);
         if (var16 != null) {
            if (var16.sourceIdentity == var7) {
               return var16.texture;
            }

            CACHE.remove(var4);
            release(var16);
         }

         if (!PENDING.contains(var4) && PENDING.size() < 12 && System.nanoTime() >= RETRY.getOrDefault(var4, 0L)) {
            s.x var9 = null;
            if (var6 instanceof class_1043 var10) {
               class_1011 var11 = var10.method_4525();
               if (var11 == null || !supported(var11.method_4307(), var11.method_4323())) {
                  return var0;
               }

               var9 = new s.x(var11.method_4307(), var11.method_4323(), var11.method_61942());
            }

            s.x var17 = var9;
            s.j var18 = look();
            int var12 = generation;
            class_3300 var13 = var5.method_1478();
            PENDING.add(var4);

            try {
               WORKER.execute(
                  () -> {
                     if (var12 == generation) {
                        try {
                           s.x var8x = var17;
                           if (var17 == null) {
                              try (InputStream var9x = var13.getResourceOrThrow(var0).method_14482()) {
                                 class_1011 var10x = class_1011.method_4309(var9x);

                                 try {
                                    if (!supported(var10x.method_4307(), var10x.method_4323())) {
                                       throw new IllegalArgumentException("Unsupported texture dimensions");
                                    }

                                    var8x = new s.x(var10x.method_4307(), var10x.method_4323(), var10x.method_61942());
                                 } catch (Throwable var15x) {
                                    if (var10x != null) {
                                       try {
                                          var10x.close();
                                       } catch (Throwable var14) {
                                          var15x.addSuppressed(var14);
                                       }
                                    }

                                    throw var15x;
                                 }

                                 if (var10x != null) {
                                    var10x.close();
                                 }
                              }
                           }

                           List<s.b> var18x = var4.faces;
                           if (var3 && var8x.height() * 2 == var8x.width()) {
                              var18x = var18x.stream()
                                 .map(var0xx -> new s.b(var0xx.u0(), var0xx.v0() * 2.0, var0xx.u1(), var0xx.v1() * 2.0, var0xx.kind()))
                                 .toList();
                           }

                           s.x var19 = s.transform(var8x, var18x, var18, var3);
                           if (var12 == generation) {
                              READY.add(new k.c(var4, var7, var12, var19, null));
                           }
                        } catch (Exception var17x) {
                           if (var12 == generation) {
                              READY.add(new k.c(var4, var7, var12, null, var17x));
                           }
                        }
                     }
                  }
               );
            } catch (RejectedExecutionException var15) {
               PENDING.remove(var4);
            }

            return var0;
         } else {
            return var0;
         }
      }
   }

   private static boolean supported(int var0, int var1) {
      return var0 > 0 && var1 > 0 && var0 <= 1024 && var1 <= 1024;
   }

   private static s.j look() {
      e var0 = y.CUTE_WORLD;
      return new s.j(var0.expression.get(), var0.blush.get(), var0.adapt.get(), var0.softness.get());
   }

   public static void tick(class_310 var0) {
      e var1 = y.CUTE_WORLD;
      s.j var2 = look();
      int var3 = var1.enabled() ? 1 + (var1.players.get() ? 2 : 0) + (var1.mobs.get() ? 4 : 0) : 0;
      if (!var2.equals(lastLook) || var3 != lastTargets || var0.field_1687 != lastLevel) {
         clear();
         lastLook = var2;
         lastTargets = var3;
         lastLevel = var0.field_1687;
      }

      for (int var4 = 0; var4 < 2; var4++) {
         k.c var5 = READY.poll();
         if (var5 == null) {
            break;
         }

         if (var5.generation == generation) {
            PENDING.remove(var5.key);
            if (var5.failure != null) {
               if (RETRY.size() >= 128) {
                  RETRY.remove(RETRY.keySet().iterator().next());
               }

               RETRY.put(var5.key, System.nanoTime() + 30000000000L);
               qo.LOGGER.debug("Cute World kept original texture {}: {}", var5.key.source, var5.failure.toString());
            } else {
               s.x var6 = var5.picture;
               int var7 = var6.width() * var6.height();

               while (!CACHE.isEmpty() && (CACHE.size() >= 96 || cachedPixels + var7 > 4194304)) {
                  Iterator var8 = CACHE.entrySet().iterator();
                  k.t var9 = (k.t)((Entry)var8.next()).getValue();
                  var8.remove();
                  release(var9);
               }

               class_1011 var11 = new class_1011(var6.width(), var6.height(), false);

               for (int var12 = 0; var12 < var6.height(); var12++) {
                  for (int var10 = 0; var10 < var6.width(); var10++) {
                     var11.method_61941(var10, var12, var6.pixels()[var12 * var6.width() + var10]);
                  }
               }

               class_2960 var13 = qo.id("cute_world/" + UUID.nameUUIDFromBytes(var5.key.toString().getBytes(StandardCharsets.UTF_8)));
               var0.method_1531().method_4616(var13, new class_1043(var13::toString, var11));
               CACHE.put(var5.key, new k.t(var13, var5.sourceIdentity, var7));
               cachedPixels += var7;
               RETRY.remove(var5.key);
            }
         }
      }
   }

   public static void clear() {
      generation++;
      WORKER.getQueue().clear();
      PENDING.clear();
      READY.clear();
      RETRY.clear();
      CACHE.values().forEach(k::release);
      CACHE.clear();
      cachedPixels = 0;
   }

   private static void release(k.t var0) {
      class_310.method_1551().method_1531().method_4615(var0.texture);
      cachedPixels = cachedPixels - var0.pixels;
   }

   public static void close() {
      clear();
      WORKER.shutdownNow();
   }

private record c(k.n key, Object sourceIdentity, int generation, s.x picture, Exception failure) {
}

   private record n(class_2960 source, List<s.b> faces, boolean player) {
}

   private record t(class_2960 texture, Object sourceIdentity, int pixels) {
}
}
