package dev.uwuclient.ot;

import dev.uwuclient.qo;
import dev.uwuclient.x.e;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import it.unimi.dsi.fastutil.shorts.ShortOpenHashSet;
import java.util.BitSet;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.class_1132;
import net.minecraft.class_11897;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2637;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_2826;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_4076;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.server.MinecraftServer;

final class b {
   private static final int LOOKS = 48;
   private static final long LOOK_NANOS = 500000L;
   private static final int COUNT_TICKS = 10;
   private static final int AROUND_TICKS = 5;
   private static final int SAMPLES = 256;
   private static final Map<class_2248, b.d> KNOWN = new IdentityHashMap<>();
   private static final Map<String, o> PLACES = new HashMap<>();
   private static o checked;
   private static final LongLinkedOpenHashSet waiting = new LongLinkedOpenHashSet();
   private static boolean looking;
   private static int ticks;
   private static final q reveals = new q();
   private static final r now = new r();
   private static volatile int ball;
   private static boolean ballTicks;
   private static final Map<Long, BitSet> BALL = new HashMap<>();

   private b() {
   }

   static void world() {
      looking = false;
      checked = null;
      waiting.clear();
   }

   static void visit() {
      if (checked != null) {
         checked.visit();
      }

      reveals.clear();
   }

   static void tick(class_638 var0, class_746 var1, boolean var2, double var3) {
      int var5 = -var0.method_32891();
      if (var2 && var5 > 0 && y.module().checked.enabled()) {
         int var6 = var1.method_31476().field_9181;
         int var7 = var1.method_31476().field_9180;
         if (!looking) {
            looking = true;
            checked = PLACES.computeIfAbsent(place(var0), var1x -> new o(var5));
            int var8 = y.viewDistance + 1;

            for (int var9 = -var8; var9 <= var8; var9++) {
               for (int var10 = -var8; var10 <= var8; var10++) {
                  arrived(var0, var6 + var10, var7 + var9);
               }
            }
         }

         checked.me(var6, var7, var1.method_31478());
         checked.eyes(var1.method_23317(), var1.method_23320(), var1.method_23321());
         look(var0, checked, var3);
         if (++ticks % 10 == 0) {
            checked.count(var0.method_2935()::method_12123);
         }

         if (ticks % 5 == 0) {
            checked.around(var0.method_2935()::method_12123);
         }
      } else {
         looking = false;
         waiting.clear();
      }
   }

   private static String place(class_638 var0) {
      class_1132 var1 = class_310.method_1551().method_1576();
      return (y.donut ? "donut" : y.server) + "|" + var0.method_27983().method_29177() + "|" + (var1 == null ? "" : var1.method_27728().method_150());
   }

   static void arrived(int var0, int var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (looking && var2 != null) {
         arrived(var2, var0, var1);
      }
   }

   private static void arrived(class_638 var0, int var1, int var2) {
      class_2818 var3 = var0.method_2935().method_12126(var1, var2, false);
      if (var3 != null) {
         boolean var4 = checked != null && checked.known(var1, var2);
         int var5 = 0;

         for (int var6 = var0.method_32891(); var6 < 0; var6++) {
            boolean var7 = air(var3.method_38259(var3.method_31603(var6)));
            var5 += var7 ? 1 : 0;
            if (var4 || !var7) {
               waiting.add(class_4076.method_18685(var1, var6, var2));
            }
         }

         if (checked != null && var5 > 0) {
            checked.hidden(true, var5);
         }
      }
   }

   static boolean air(class_2826 var0) {
      return var0.method_38292() || !var0.method_19523(var0x -> !var0x.method_26215());
   }

   static boolean real(class_2826 var0) {
      if (air(var0)) {
         return false;
      } else {
         r var1 = new r();
         var0.method_12265().method_21732((var1x, var2) -> tally(var1, var1x, var2));
         return var1.real();
      }
   }

   static void changed(class_2338 var0) {
      if (looking && var0.method_10264() < 0) {
         waiting.add(class_4076.method_33706(var0));
      }
   }

   static void changed(class_2637 var0) {
      if (looking) {
         int[] var1 = new int[1];
         boolean[] var2 = new boolean[1];
         var0.method_30621((var2x, var3) -> {
            if (var1[0]++ == 0) {
               var2[0] = var2x.method_10264() < 0;
               changed(var2x);
            }
         });
         if (var2[0] && u.keeps()) {
            appeared(var0, var1[0]);
         }
      }
   }

   private static void appeared(class_2637 var0, int var1) {
      class_310 var2 = class_310.method_1551();
      class_746 var3 = var2.field_1724;
      class_638 var4 = var2.field_1687;
      if (var3 != null && var4 != null && var3.method_31478() < 40) {
         double var5 = var3.method_23317();
         double var7 = var3.method_23320();
         double var9 = var3.method_23321();
         q.y var11 = reveals.at(y.now(), var5, var7, var9);
         if (var11 != null) {
            var11.updates++;
            int var12 = 1 + var1 / 256;
            int[] var13 = new int[1];
            var0.method_30621((var10, var11x) -> {
               if (var13[0]++ % var12 == 0) {
                  boolean var12x = var4.method_8320(var10).method_26215();
                  boolean var13x = var11x.method_26215();
                  if (var12x && !var13x) {
                     double var14 = var10.method_10263() + 0.5 - var5;
                     double var16 = var10.method_10264() + 0.5 - var7;
                     double var18 = var10.method_10260() + 0.5 - var9;
                     q.appeared(var11, Math.sqrt(var14 * var14 + var16 * var16 + var18 * var18), var12);
                  } else if (!var12x && var13x) {
                     var11.vanished += var12;
                  }
               }
            });
         }
      }
   }

   static q reveals() {
      return reveals;
   }

   private static void look(class_638 var0, o var1, double var2) {
      long var4 = System.nanoTime() + 500000L;

      for (int var6 = 0; var6 < 48 && !waiting.isEmpty(); var6++) {
         long var7 = waiting.removeFirstLong();
         int var9 = class_4076.method_18686(var7);
         int var10 = class_4076.method_18689(var7);
         int var11 = class_4076.method_18690(var7);
         class_2818 var12 = var0.method_2935().method_12126(var9, var11, false);
         if (var12 != null && var10 >= var0.method_32891()) {
            class_2826 var13 = var12.method_38259(var12.method_31603(var10));
            now.clear();
            if (var13.method_38292()) {
               now.add(r.x.AIR, "air", 4096);
            } else {
               var13.method_12265().method_21732((var0x, var1x) -> tally(now, var0x, var1x));
               if (now.real()) {
                  now.cubes = cubes(var13);
               }
            }

            if (now.count(r.x.CHEST) + now.count(r.x.SPAWNER) > 0 && var10 > var0.method_32891()) {
               now.mossyBelow = var12.method_38259(var12.method_31603(var10 - 1)).method_19523(var0x -> var0x.method_27852(class_2246.field_9989));
            }

            if (now.thing() != r.q.NOTHING && u.keeps()) {
               now.nearest = nearest(var13, var9 << 4, var10 << 4, var11 << 4);
            }

            if (now.count(r.x.MOSSY) > 0 && var1.things(var9, var11, -2 - var10)) {
               waiting.add(class_4076.method_18685(var9, var10 + 1, var11));
            }

            var1.look(var9, var11, -1 - var10, now, var2);
            if (System.nanoTime() > var4) {
               return;
            }
         }
      }
   }

   private static b.d known(class_2680 var0) {
      return KNOWN.computeIfAbsent(var0.method_26204(), var0x -> {
         String var1 = class_7923.field_41175.method_10221(var0x).method_12832();
         return new b.d(r.kind(var1), var1);
      });
   }

   private static void tally(r var0, class_2680 var1, int var2) {
      b.d var3 = known(var1);
      var0.add(var3.kind, var3.name, var2);
   }

   private static long cubes(class_2826 var0) {
      long var1 = 0L;

      for (int var3 = 0; var3 < 64; var3++) {
         int var4 = (var3 & 3) << 2;
         int var5 = (var3 >> 2 & 3) << 2;
         int var6 = var3 >> 4 << 2;

         for (int var7 = 0; var7 < 64; var7++) {
            if (!var0.method_12254(var4 + (var7 & 3), var6 + (var7 >> 4), var5 + (var7 >> 2 & 3)).method_26215()) {
               var1 |= 1L << var3;
               break;
            }
         }
      }

      return var1;
   }

   private static int nearest(class_2826 var0, int var1, int var2, int var3) {
      class_746 var4 = class_310.method_1551().field_1724;
      if (var4 == null) {
         return -1;
      } else {
         double var5 = Double.MAX_VALUE;

         for (int var7 = 0; var7 < 4096; var7++) {
            int var8 = var7 & 15;
            int var9 = var7 >> 4 & 15;
            int var10 = var7 >> 8;
            switch (known(var0.method_12254(var8, var10, var9)).kind) {
               case CHEST:
               case SPAWNER:
               case CHAMBER:
               case GLASS:
               case OWN:
                  var5 = Math.min(var5, var4.method_33571().method_1028(var1 + var8 + 0.5, var2 + var10 + 0.5, var3 + var9 + 0.5));
                  break;
            }
         }

         return var5 == Double.MAX_VALUE ? -1 : (int)Math.round(Math.sqrt(var5));
      }
   }

   static o.h split(List<f.c> var0) {
      return looking && checked != null ? checked.split(var0) : new o.h(var0, List.of(), List.of(), 0, 0, 0);
   }

   static o checked() {
      return checked;
   }

   static String describe() {
      o var0 = checked;
      return looking && var0 != null
         ? var0.chunks(o.a.DONE)
            + " done, "
            + var0.chunks(o.a.PART)
            + " in part, "
            + waiting.size()
            + " waiting, reach "
            + var0.reach()
            + " (furthest "
            + var0.furthest()
            + ")"
            + (var0.inPieces() ? ", in pieces" : "")
            + ", hidden as air "
            + var0.hiddenAs()[0]
            + " as ground "
            + var0.hiddenAs()[1]
         : "off";
   }

   static void reveal(int var0, int var1, boolean var2) {
      class_310 var3 = class_310.method_1551();
      class_1132 var4 = var3.method_1576();
      if (var4 != null && var3.field_1724 != null) {
         UUID var5 = var3.field_1724.method_5667();
         var4.execute(() -> {
            class_3222 var5x = var4.method_3760().method_14602(var5);
            if (var5x != null) {
               class_2826 var6 = new class_2826(class_11897.method_74159(var4.method_30611()));
               ShortOpenHashSet var7 = new ShortOpenHashSet();

               for (short var8 = 0; var8 < 4096; var8++) {
                  var7.add(var8);
               }

               boolean var21 = e.on;
               e.on = false;
               int var9 = 0;

               try {
                  class_1923 var10 = var5x.method_31476();

                  for (int var11 = -var0; var11 <= var0; var11++) {
                     for (int var12 = -var0; var12 <= var0; var12++) {
                        int var13 = Math.max(0, Math.abs(var12) - 2);
                        int var14 = Math.max(0, Math.abs(var11) - 2);
                        if (var13 * var13 + var14 * var14 < (var0 - 1) * (var0 - 1)) {
                           class_2818 var15 = var5x.method_51469().method_14178().method_21730(var10.field_9181 + var12, var10.field_9180 + var11);
                           if (var15 != null) {
                              for (int var16 = -1; var16 >= -var1 && var16 >= var15.method_32891(); var16--) {
                                 class_2826 var17 = var2 ? var15.method_38259(var15.method_31603(var16)) : var6;
                                 var5x.field_13987.method_14364(new class_2637(class_4076.method_18681(var15.method_12004(), var16), var7, var17));
                                 var9++;
                              }
                           }
                        }
                     }
                  }
               } finally {
                  e.on = var21;
               }

               qo.LOGGER.info("Opsec Avengers: the server {} {} sections round you", var2 ? "showed" : "hid", var9);
            }
         });
      }
   }

   static void ball(int var0) {
      ball = var0;
      if (!ballTicks) {
         ballTicks = true;
         ServerTickEvents.END_SERVER_TICK.register(b::ball);
      }
   }

   private static void ball(MinecraftServer var0) {
      int var1 = ball;
      if (var1 > 0 && !var0.method_3760().method_14571().isEmpty()) {
         class_3222 var2 = (class_3222)var0.method_3760().method_14571().getFirst();
         double var3 = var2.method_23317();
         double var5 = var2.method_23320();
         double var7 = var2.method_23321();
         int var9 = var2.method_51469().method_31607();

         for (int var10 = Math.max(var9, (int)Math.floor(var5 - var1)) >> 4; var10 <= Math.min(-1, (int)Math.floor(var5 + var1)) >> 4; var10++) {
            for (int var11 = (int)Math.floor(var7 - var1) >> 4; var11 <= (int)Math.floor(var7 + var1) >> 4; var11++) {
               for (int var12 = (int)Math.floor(var3 - var1) >> 4; var12 <= (int)Math.floor(var3 + var1) >> 4; var12++) {
                  class_2818 var13 = var2.method_51469().method_14178().method_21730(var12, var11);
                  if (var13 != null) {
                     BitSet var14 = BALL.computeIfAbsent(class_4076.method_18685(var12, var10, var11), var0x -> new BitSet(4096));
                     if (var14.cardinality() != 4096) {
                        ShortOpenHashSet var15 = new ShortOpenHashSet();

                        for (int var16 = 0; var16 < 4096; var16++) {
                           double var17 = var12 * 16 + (var16 >> 8) + 0.5 - var3;
                           double var19 = var11 * 16 + (var16 >> 4 & 15) + 0.5 - var7;
                           double var21 = var10 * 16 + (var16 & 15) + 0.5 - var5;
                           if (var17 * var17 + var21 * var21 + var19 * var19 <= var1 * var1 && !var14.get(var16)) {
                              var14.set(var16);
                              var15.add((short)var16);
                           }
                        }

                        if (!var15.isEmpty()) {
                           boolean var23 = e.on;
                           e.on = false;
                           var2.field_13987
                              .method_14364(new class_2637(class_4076.method_18676(var12, var10, var11), var15, var13.method_38259(var13.method_31603(var10))));
                           e.on = var23;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private record d(r.x kind, String name) {
   }
}
