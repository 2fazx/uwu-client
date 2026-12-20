package dev.uwuclient.ot;

import it.unimi.dsi.fastutil.ints.IntList;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_10182;
import net.minecraft.class_10255;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1427;
import net.minecraft.class_1511;
import net.minecraft.class_1530;
import net.minecraft.class_1531;
import net.minecraft.class_1532;
import net.minecraft.class_1657;
import net.minecraft.class_1676;
import net.minecraft.class_1688;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2604;
import net.minecraft.class_2637;
import net.minecraft.class_2663;
import net.minecraft.class_2680;
import net.minecraft.class_2684;
import net.minecraft.class_2709;
import net.minecraft.class_2726;
import net.minecraft.class_2769;
import net.minecraft.class_310;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3988;
import net.minecraft.class_6335;
import net.minecraft.class_638;
import net.minecraft.class_7298;
import net.minecraft.class_7923;
import net.minecraft.class_8113;
import net.minecraft.class_8150;

public final class z {
   static final double STILL = 0.0625;

   private z() {
   }

   private static i finder() {
      return y.finder;
   }

   public static void joined() {
      y.world();
   }

   public static void server() {
      y.serverChange();
   }

   public static void spawn(class_2338 var0) {
      y.spawn = var0.method_10062();
   }

   public static void chunk(int var0, int var1) {
      finder().book.arrive(var0, var1, y.now());
      b.arrived(var0, var1);
   }

   public static void forget(int var0, int var1) {
      finder().book.forget(var0, var1, y.now());
   }

   private static boolean live() {
      return y.on() && y.module().liveChunks.enabled();
   }

   public static void block(class_2338 var0, class_2680 var1) {
      b.changed(var0);
      class_638 var2 = class_310.method_1551().field_1687;
      if (live() && var2 != null) {
         class_2680 var3 = var2.method_8320(var0);
         if (var3 != var1) {
            if (!ticks(var3, var1)) {
               finder().live.revealed(var0.method_10263(), var0.method_10264(), var0.method_10260(), y.now(), () -> change(var3, var1, var0, 1));
            } else {
               y.add(finder().live.at(p.BLOCK, var0.method_10263(), var0.method_10264(), var0.method_10260(), y.now(), () -> change(var3, var1, var0, 1)));
            }
         }
      }
   }

   public static void blocks(class_2637 var0) {
      b.changed(var0);
      class_638 var1 = class_310.method_1551().field_1687;
      if (live() && var1 != null) {
         int[] var2 = new int[3];
         class_2338[] var3 = new class_2338[2];
         class_2680[] var4 = new class_2680[4];
         var0.method_30621((var4x, var5x) -> {
            class_2680 var6x = var1.method_8320(var4x);
            if (var6x != var5x) {
               var2[2]++;
               if (var6x.method_26215() && !var5x.method_26215()) {
                  var2[0]++;
               } else if (!var6x.method_26215() && var5x.method_26215()) {
                  var2[1]++;
               }

               if (var3[0] == null && ticks(var6x, var5x)) {
                  var3[0] = var4x.method_10062();
                  var4[0] = var6x;
                  var4[1] = var5x;
               }

               if (var3[1] == null) {
                  var3[1] = var4x.method_10062();
                  var4[2] = var6x;
                  var4[3] = var5x;
               }
            }
         });
         if (var2[2] != 0) {
            if (!t.reveal(var2[0], var2[1]) && var3[0] != null) {
               class_2338 var11 = var3[0];
               class_2680 var12 = var4[0];
               class_2680 var13 = var4[1];
               int var14 = var2[2];
               y.add(
                  finder()
                     .live
                     .at(p.BLOCK, var11.method_10263(), var11.method_10264(), var11.method_10260(), y.now(), () -> change(var12, var13, var11, var14))
               );
            } else {
               class_2338 var5 = var3[1];
               class_2680 var6 = var4[2];
               class_2680 var7 = var4[3];
               int var8 = var2[2];
               int var9 = var2[0];
               int var10 = var2[1];
               finder()
                  .live
                  .revealed(
                     var5.method_10263(),
                     var5.method_10264(),
                     var5.method_10260(),
                     y.now(),
                     () -> change(var6, var7, var5, var8) + " · showed " + var9 + ", hid " + var10
                  );
            }
         }
      }
   }

   static boolean ticks(class_2680 var0, class_2680 var1) {
      return t.ticks(var0.method_26204() == var1.method_26204(), lively(var0), lively(var1), yields(var0));
   }

   static boolean yields(class_2680 var0) {
      return var0.method_45474() || var0.method_26164(class_3481.field_29822);
   }

   private static String change(class_2680 var0, class_2680 var1, class_2338 var2, int var3) {
      StringBuilder var4 = new StringBuilder();
      String var5 = class_7923.field_41175.method_10221(var0.method_26204()).method_12832();
      String var6 = class_7923.field_41175.method_10221(var1.method_26204()).method_12832();
      if (var0.method_26204() == var1.method_26204()) {
         var4.append(var6);

         for (class_2769 var8 : var0.method_28501()) {
            Comparable var9 = var0.method_11654(var8);
            Comparable var10 = var1.method_11654(var8);
            if (!var9.equals(var10)) {
               var4.append(' ').append(var8.method_11899()).append(' ').append(var9).append('→').append(var10);
               break;
            }
         }
      } else {
         var4.append(var5).append(" → ").append(var6);
      }

      if (var3 > 1) {
         var4.append(" (1 of ").append(var3).append(')');
      }

      int var13 = var2.method_10263() >> 4;
      int var14 = var2.method_10260() >> 4;
      double var15 = finder().book.arrivedAt(var13, var14);
      if (!Double.isNaN(var15)) {
         var4.append(" · chunk ").append(Math.round(y.now() - var15)).append(" s old");
      }

      class_310 var11 = class_310.method_1551();
      if (var11.field_1724 != null) {
         int var12 = Math.max(Math.abs(var13 - var11.field_1724.method_31476().field_9181), Math.abs(var14 - var11.field_1724.method_31476().field_9180));
         var4.append(" · ").append(var12).append(" chunks out");
      }

      return var4.toString();
   }

   static boolean lively(class_2680 var0) {
      return !var0.method_26227().method_15769()
         || var0.method_26229()
         || var0.method_26164(class_3481.field_21952)
         || var0.method_26164(class_3481.field_20341)
         || var0.method_26164(class_3481.field_15462)
         || var0.method_26164(class_3481.field_15503);
   }

   public static void blockEvent(class_2338 var0) {
      if (live()) {
         y.add(finder().live.at(p.BLOCK_EVENT, var0.method_10263(), var0.method_10264(), var0.method_10260(), y.now()));
      }
   }

   public static void levelEvent(class_2338 var0, boolean var1) {
      if (live() && !var1) {
         y.add(finder().live.at(p.LEVEL_EVENT, var0.method_10263(), var0.method_10264(), var0.method_10260(), y.now()));
      }
   }

   public static void sound(double var0, double var2, double var4, float var6) {
      if (live() && var6 <= 8.0F) {
         y.add(finder().live.at(p.SOUND, (int)Math.floor(var0), (int)Math.floor(var2), (int)Math.floor(var4), y.now()));
      }
   }

   public static void explosion(class_243 var0) {
      if (live()) {
         y.add(finder().live.at(p.EXPLOSION, (int)Math.floor(var0.field_1352), (int)Math.floor(var0.field_1351), (int)Math.floor(var0.field_1350), y.now()));
      }
   }

   public static void added(class_2604 var0) {
      class_310 var1 = class_310.method_1551();
      class_638 var2 = var1.field_1687;
      if (y.on() && var2 != null) {
         h var3 = y.module();
         double var4 = y.now();
         int var6 = var0.method_11167();
         class_1299 var7 = var0.method_11169();
         class_1297 var8 = var2.method_8469(var6);
         y.seen.put(var6, var4);
         if (var7 != class_1299.field_6097) {
            y.pitches.put(var6, var0.method_11171());
            int var9 = (int)Math.floor(var0.method_11175());
            int var10 = (int)Math.floor(var0.method_11174());
            int var11 = (int)Math.floor(var0.method_11176());
            i var12 = finder();
            boolean var13 = y.ours(var9, var11);
            if (var13 && var8 != null && numbered(var8)) {
               var12.numbers.offer(var6);
            }

            if (var8 instanceof class_1308 var14 && looks(var14) && u.keeps()) {
               y.heads.add(var9, var11, name(var7), var0.method_11168(), var0.method_43233(), var12.live.beyond(var9 >> 4, var11 >> 4, y.simDistance + 1));
            }

            if (var3.liveChunks.enabled() && var6 < 1500000000L && !(var8 instanceof class_1676)) {
               double var18 = var12.book.arrivedAt(var9 >> 4, var11 >> 4);
               long var16 = Double.isNaN(var18) ? -1L : var12.counter.newestAt(var18 + 1.5);
               if (var7 == class_1299.field_6112) {
                  y.add(var12.live.at(p.LIGHTNING, var9, var10, var11, var4));
               } else if (var13 && var12.numbers.counted() && var16 > 0L && var6 > var16 + (long)(var12.counter.rate(var4) * 1.0)) {
                  y.add(var12.live.at(p.SPAWN, var9, var10, var11, var4));
               }
            }

            boolean var19 = var7 == class_1299.field_6133 || var7 == class_1299.field_6112 || var7 == class_1299.field_6063;
            if (var13 && var19) {
               var12.counter.fresh(var6, var4);
            } else if (var13) {
               var12.counter.offer(var6, var4, var12.live.still(var4));
            }

            if (var8 != null) {
               if (var3.oldMobs.enabled() && var13) {
                  double var15 = oldWeight(var8);
                  if (var15 > 0.0) {
                     var12.oldMobs.seen(var6, var9, var10, var11, var4, var15, name(var7));
                  }
               }

               if (var3.clues.enabled() && var8 instanceof class_1676) {
                  y.clue(var8, var0.method_11166(), var7, var4);
               }
            }
         }
      }
   }

   public static void removed(IntList var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         int var2 = var0.getInt(var1);
         y.seen.remove(var2);
         y.forgetMob(var2);
         finder().gaze.forget(var2);
      }
   }

   public static void moved(class_2684 var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (y.on() && var1 != null) {
         class_1297 var2 = var0.method_11645(var1);
         if (var2 != null) {
            if (var0.method_11652() && var2 instanceof class_1308) {
               y.pitches.put(var2.method_5628(), var0.method_11650());
            }

            boolean var3 = var0.method_22826() && (var0.method_36150() != 0 || var0.method_36151() != 0 || var0.method_36152() != 0);
            boolean var4 = var0.method_11652()
               && (class_3532.method_15356(var0.method_11649(), var2.method_36454()) >= 1.0F || Math.abs(var0.method_11650() - var2.method_36455()) >= 1.0F);
            if (live() && (var3 || var4)) {
               entity(var2, p.MOVE);
            }
         }
      }
   }

   public static void synced(int var0, class_10182 var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (live() && var2 != null) {
         class_1297 var3 = var2.method_8469(var0);
         if (var3 != null && var3.method_73189().method_1025(var1.comp_3148()) > 0.00390625) {
            entity(var3, p.MOVE);
         }
      }
   }

   public static void teleported(int var0, class_10182 var1, Set<class_2709> var2) {
      class_638 var3 = class_310.method_1551().field_1687;
      if (live() && var3 != null) {
         class_1297 var4 = var3.method_8469(var0);
         if (var4 != null) {
            class_243 var5 = class_10182.method_63639(class_10182.method_63638(var4), var1, var2).comp_3148();
            if (var4.method_73189().method_1025(var5) > 0.00390625) {
               entity(var4, p.MOVE);
            }
         }
      }
   }

   public static void head(class_2726 var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (y.on() && var1 != null) {
         class_1297 var2 = var0.method_11786(var1);
         if (var2 != null && !(var2 instanceof class_1657)) {
            if (live() && class_3532.method_15356(var0.method_11787(), var2.method_5791()) >= 1.0F) {
               entity(var2, p.HEAD);
            }

            if (y.module().mobGaze.enabled() && var2 instanceof class_1308 var3 && looks(var3)) {
               y.turned(var3, var0.method_11787());
            }
         }
      }
   }

   public static void update(int var0, p var1) {
      class_638 var2 = class_310.method_1551().field_1687;
      if (live() && var2 != null) {
         class_1297 var3 = var2.method_8469(var0);
         if (var3 != null) {
            entity(var3, var1);
         }
      }
   }

   public static void entityEvent(class_2663 var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      if (live() && var1 != null) {
         class_1297 var2 = var0.method_11469(var1);
         if (var2 != null) {
            entity(var2, p.EVENT);
         }
      }
   }

   private static void entity(class_1297 var0, p var1) {
      if (!(var0 instanceof class_1657) && var0 != class_310.method_1551().field_1724) {
         Double var2 = y.seen.get(var0.method_5628());
         if (var2 != null) {
            y.add(
               finder()
                  .live
                  .entity(
                     var1,
                     var0.method_5628(),
                     (int)Math.floor(var0.method_23317()),
                     (int)Math.floor(var0.method_23318()),
                     (int)Math.floor(var0.method_23321()),
                     var2,
                     y.now()
                  )
            );
         }
      }
   }

   public static void taken(int var0, int var1) {
      class_310 var2 = class_310.method_1551();
      class_638 var3 = var2.field_1687;
      if (y.on() && var3 != null && var2.field_1724 != null && y.module().hiddenPlayers.enabled()) {
         if (var1 != var2.field_1724.method_5628() && var1 > 0 && var3.method_8469(var1) == null && (var1 >= 1500000000L || finder().numbers.scattered())) {
            class_1297 var4 = var3.method_8469(var0);
            if (var4 != null) {
               y.hidden(var4.method_23317(), var4.method_23318(), var4.method_23321(), "picked up an item");
            }
         }
      }
   }

   public static void damaged(int var0, int var1, int var2) {
      class_310 var3 = class_310.method_1551();
      class_638 var4 = var3.field_1687;
      if (y.on() && var4 != null && var3.field_1724 != null && y.module().hiddenPlayers.enabled()) {
         int var5 = var1 >= 0 ? var1 : var2;
         if (var5 > 0 && var5 != var3.field_1724.method_5628() && var4.method_8469(var5) == null) {
            if (finder().numbers.scattered() ? var1 == var2 : var5 >= 1500000000L) {
               class_1297 var6 = var4.method_8469(var0);
               if (var6 != null && var6 != var3.field_1724) {
                  y.hidden(var6.method_23317(), var6.method_23318(), var6.method_23321(), "hit a " + name(var6.method_5864()));
               }
            }
         }
      }
   }

   static boolean numbered(class_1297 var0) {
      return !(var0 instanceof class_1657)
         && !(var0 instanceof class_1531)
         && !(var0 instanceof class_8113)
         && !(var0 instanceof class_8150)
         && !(var0 instanceof class_6335);
   }

   static boolean looks(class_1308 var0) {
      return switch (var0.method_5864().method_5891()) {
         case field_6303, field_6300, field_24460, field_30092 -> false;
         default -> true;
      };
   }

   static double oldWeight(class_1297 var0) {
      if (var0 instanceof class_1657 || var0 instanceof class_1531) {
         return 0.0;
      } else if (var0 instanceof class_1530) {
         return var0 instanceof class_1532 ? 2.0 : 3.0;
      } else if (var0 instanceof class_1511) {
         return 3.0;
      } else if (var0 instanceof class_10255 || var0 instanceof class_1688) {
         return 2.0;
      } else if (!(var0 instanceof class_1309)) {
         return 0.0;
      } else if (!(var0 instanceof class_3988) && !(var0 instanceof class_1427) && !(var0 instanceof class_7298)) {
         return switch (var0.method_5864().method_5891()) {
            case field_6303 -> 0.8;
            case field_6300, field_24460, field_30092, field_34447 -> 1.0;
            case field_6294 -> 2.5;
            case field_6302 -> 1.2;
            default -> 1.5;
         };
      } else {
         return 2.5;
      }
   }

   static String name(class_1299<?> var0) {
      return var0.method_5897().getString().toLowerCase(Locale.ROOT);
   }

   static class_1297 known(int var0) {
      class_638 var1 = class_310.method_1551().field_1687;
      return var1 == null ? null : var1.method_8469(var0);
   }
}
