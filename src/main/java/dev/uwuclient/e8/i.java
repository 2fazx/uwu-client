package dev.uwuclient.e8;

import dev.uwuclient.qo;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_156;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;

final class i {
   private static final int KEEP = 96;
   private static final Map<i.p, i.m> CACHE = new LinkedHashMap<i.p, i.m>(32, 0.75F, true) {
      @Override
      protected boolean removeEldestEntry(Entry<i.p, i.m> var1) {
         return this.size() > 96;
      }
   };
   private static final AtomicInteger BUILT = new AtomicInteger();
   private static final AtomicInteger FAILED = new AtomicInteger();

   private i() {
   }

   static r.c get(class_2960 var0, boolean var1) {
      i.p var2 = new i.p(var0, var1);
      i.m var3 = CACHE.get(var2);
      if (var3 == null) {
         var3 = new i.m();
         CACHE.put(var2, var3);
         start(var0, var1, var3);
      }

      return var3.skin;
   }

   static r.c model(class_2960 var0) {
      i.p var1 = new i.p(var0, false);
      i.m var2 = CACHE.get(var1);
      if (var2 == null) {
         var2 = new i.m();
         CACHE.put(var1, var2);
         i.m var4 = var2;
         CompletableFuture.<r.c>supplyAsync(() -> readSculpture(var0, false), class_156.method_18349())
            .whenComplete((var2x, var3) -> done(var4, var0, var2x, var3));
      }

      return var2.skin;
   }

   static void clear() {
      CACHE.clear();
   }

   static String stats() {
      int var0 = 0;
      int var1 = 0;

      for (i.m var3 : CACHE.values()) {
         r.c var4 = var3.skin;
         if (var4 != null) {
            var0++;
            var1 += var4.quads();
         }
      }

      return CACHE.size() + " skins (" + var0 + " ready, " + var1 + " quads), " + BUILT.get() + " built, " + FAILED.get() + " unreadable";
   }

   private static void start(class_2960 var0, boolean var1, i.m var2) {
      class_2960 var3 = g.voxelModel(var0);
      if (var3 != null) {
         CompletableFuture.<r.c>supplyAsync(() -> readSculpture(var3, var1), class_156.method_18349())
            .whenComplete((var2x, var3x) -> done(var2, var0, var2x, var3x));
      } else {
         class_1044 var4;
         try {
            var4 = class_310.method_1551().method_1531().method_4619(var0);
         } catch (RuntimeException var8) {
            var2.failed = true;
            return;
         }

         if (var4 instanceof class_1043 var5) {
            class_1011 var6 = var5.method_4525();
            if (var6 == null || var6.method_4307() != 64 || var6.method_4323() != 64) {
               fail(var2, var0, "not a 64x64 skin");
               return;
            }

            int[] var7 = var6.method_61942();
            CompletableFuture.<r.c>supplyAsync(() -> r.build(var7, var1), class_156.method_18349())
               .whenComplete((var2x, var3x) -> done(var2, var0, var2x, var3x));
         } else {
            CompletableFuture.<r.c>supplyAsync(() -> r.build(read(var0), var1), class_156.method_18349())
               .whenComplete((var2x, var3x) -> done(var2, var0, var2x, var3x));
         }
      }
   }

   private static int[] read(class_2960 var0) {
      class_3298 var1 = (class_3298)class_310.method_1551().method_1478().method_14486(var0).orElseThrow(() -> new IllegalStateException("no such texture"));

      try {
         int[] var4;
         try (InputStream var2 = var1.method_14482()) {
            class_1011 var3 = class_1011.method_4309(var2);

            try {
               if (var3.method_4307() != 64 || var3.method_4323() != 64) {
                  throw new IllegalStateException("not a 64x64 skin");
               }

               var4 = var3.method_61942();
            } catch (Throwable var8) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var7) {
                     var8.addSuppressed(var7);
                  }
               }

               throw var8;
            }

            if (var3 != null) {
               var3.close();
            }
         }

         return var4;
      } catch (IOException var10) {
         throw new UncheckedIOException(var10);
      }
   }

   private static r.c readSculpture(class_2960 var0, boolean var1) {
      class_3298 var2 = (class_3298)class_310.method_1551()
         .method_1478()
         .method_14486(var0)
         .orElseThrow(() -> new IllegalStateException("Missing voxel model " + var0));

      try {
         r.c var4;
         try (InputStream var3 = var2.method_14482()) {
            var4 = r.readModel(var3, var1);
         }

         return var4;
      } catch (IOException var8) {
         throw new UncheckedIOException(var8);
      }
   }

   private static void done(i.m var0, class_2960 var1, r.c var2, Throwable var3) {
      if (var2 != null) {
         var0.skin = var2;
         BUILT.incrementAndGet();
      } else {
         fail(var0, var1, var3 == null ? "unknown" : String.valueOf(var3.getCause() != null ? var3.getCause().getMessage() : var3.getMessage()));
      }
   }

   private static void fail(i.m var0, class_2960 var1, String var2) {
      var0.failed = true;
      FAILED.incrementAndGet();
      if (qo.DEV) {
         qo.LOGGER.info("3D Skins: {} stays flat ({})", var1, var2);
      }
   }

   private static final class m {
      volatile r.c skin;
      volatile boolean failed;
   }

   private record p(class_2960 texture, boolean slim) {
   }
}
