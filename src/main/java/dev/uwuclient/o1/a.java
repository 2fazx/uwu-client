package dev.uwuclient.o1;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import dev.uwuclient.mixin.M1643;
import dev.uwuclient.opt.EnumValues;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_1058;
import net.minecraft.class_1059;
import net.minecraft.class_10889;
import net.minecraft.class_11658;
import net.minecraft.class_11661;
import net.minecraft.class_11954;
import net.minecraft.class_12249;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1750;
import net.minecraft.class_1921;
import net.minecraft.class_1944;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2464;
import net.minecraft.class_2586;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_2804;
import net.minecraft.class_2841;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4076;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4608;
import net.minecraft.class_5611;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_7522;
import net.minecraft.class_7764;
import net.minecraft.class_777;
import net.minecraft.class_7833;
import net.minecraft.class_824;
import net.minecraft.class_2350.class_2351;
import net.minecraft.class_4587.class_4665;
import org.joml.Vector3fc;

public final class a {
   private static final int MAX_GROUPS = 96;
   private static final int MAX_PIECES = 8;
   private static final double OTHERS_RANGE = 48.0;
   private static final double REACH = 7.5;
   private static final long HANDOFF_LIMIT = 4000000000L;
   private static final float HANDOFF_INSET = 0.9985F;
   private static final float GLOW_SHELL = 1.006F;
   private static final float GLOW_TEXTURED = 0.95F;
   private static final float BREAK_PART = 0.8F;
   private static class_1921 glowType;
   private static final Map<class_7764, Boolean> solidTextures = new WeakHashMap<>();
   private static final List<a.q> groups = new ArrayList<>();
   private static volatile a.n hidden = a.n.NONE;
   private static int awaiting;
   private static int placing;
   private static class_1750 placeContext;
   private static final List<a.t> placed = new ArrayList<>();
   private static class_2338 breakingPos;
   private static class_2680 breakingState;
   private static class_2680 serverOld;
   private static class_638 lastLevel;
   private static long frameNanos;
   private static final g.e pose = new g.e();
   private static String lastError;
   private static float frozen = -1.0F;
   private static boolean trace;
   private static boolean checking;
   private static final Long2ObjectOpenHashMap<long[]> copiedHidden = new Long2ObjectOpenHashMap();
   private static final Long2ObjectOpenHashMap<long[]> meshedHidden = new Long2ObjectOpenHashMap();
   private static int gaps;
   private static int checkedFrames;
   private static boolean rush;
   private static final int[] QUAD_AS_TRIANGLES = new int[]{0, 1, 2, 0, 2, 3};
   private static final class_2350[] FACES = new class_2350[]{
      class_2350.field_11033, class_2350.field_11036, class_2350.field_11043, class_2350.field_11035, class_2350.field_11039, class_2350.field_11034, null
   };

   private a() {
   }

   public static void placeStarted(class_1750 var0) {
      if (var0.method_8045().method_8608()) {
         if (placing++ == 0) {
            placed.clear();
            placeContext = var0;
         }
      }
   }

   public static void placeEnded(class_1750 var0, class_1269 var1) {
      if (var0.method_8045().method_8608() && placing != 0) {
         if (--placing <= 0) {
            class_1750 var2 = placeContext;
            placeContext = null;
            if (trace) {
               qo.LOGGER.info("Place animation trace: placed {} -> {}, module {}", new Object[]{placed, var1, y.PLACE_ANIMATION.enabled()});
            }

            if (!placed.isEmpty() && var1.method_23665() && var2 != null && y.PLACE_ANIMATION.enabled()) {
               class_2350 var3 = var2.method_7717() ? class_2350.field_11033 : var2.method_8038().method_10153();

               try {
                  startPlaced(new ArrayList<>(placed), var3);
               } catch (RuntimeException var5) {
                  report(var5);
               }
            }

            placed.clear();
         }
      }
   }

   public static void blockChanged(class_2338 var0, class_2680 var1, class_2680 var2) {
      if (trace) {
         qo.LOGGER.info("Place animation trace: {} {} -> {} (placing {})", new Object[]{var0.method_23854(), var1, var2, placing});
      }

      if (placing > 0) {
         if (animatable(var1, var2) && placed.size() < 8) {
            placed.add(new a.t(var0.method_10062(), var2));
         }
      } else {
         if (!groups.isEmpty()) {
            changedUnder(var0, var2);
         }
      }
   }

   public static void destroyStarted(class_2338 var0) {
      class_310 var1 = class_310.method_1551();
      breakingPos = null;
      breakingState = null;
      if (var1.field_1687 != null && y.PLACE_ANIMATION.enabled() && y.PLACE_ANIMATION.breaking.enabled()) {
         class_2680 var2 = var1.field_1687.method_8320(var0);
         if (var2.method_26217() == class_2464.field_11458 && !var2.method_26215()) {
            breakingPos = var0.method_10062();
            breakingState = var2;
         }
      }
   }

   public static void destroyEnded(boolean var0) {
      class_2338 var1 = breakingPos;
      class_2680 var2 = breakingState;
      breakingPos = null;
      breakingState = null;
      class_310 var3 = class_310.method_1551();
      if (var0 && var1 != null && var2 != null && var3.field_1687 != null && var3.field_1687.method_8320(var1).method_26204() != var2.method_26204()) {
         try {
            startBroken(var3.field_1687, var1, var2);
         } catch (RuntimeException var5) {
            report(var5);
         }
      }
   }

   public static void serverUpdateStarted(class_2338 var0) {
      class_310 var1 = class_310.method_1551();
      serverOld = var1.field_1687 != null && y.PLACE_ANIMATION.enabled() ? var1.field_1687.method_8320(var0) : null;
   }

   public static void serverUpdateEnded(class_2338 var0) {
      class_2680 var1 = serverOld;
      serverOld = null;
      class_310 var2 = class_310.method_1551();
      if (var1 != null && var2.field_1687 != null && var2.field_1724 != null) {
         class_2680 var3 = var2.field_1687.method_8320(var0);
         if (var3 != var1 && animatable(var1, var3) && (var1.method_26215() || var1.method_45474())) {
            try {
               if (join(var2.field_1687, var0.method_10062(), var3)) {
                  return;
               }

               if (!y.PLACE_ANIMATION.others.enabled()) {
                  return;
               }

               class_243 var4 = class_243.method_24953(var0);
               if (var4.method_1025(var2.field_1724.method_33571()) > 2304.0) {
                  return;
               }

               class_742 var5 = placer(var2, var4);
               if (var5 != null) {
                  startPlaced(List.of(new a.t(var0.method_10062(), var3)), guessFace(var2.field_1687, var0, var5.method_33571()));
               }
            } catch (RuntimeException var6) {
               report(var6);
            }
         }
      }
   }

   private static boolean join(class_638 var0, class_2338 var1, class_2680 var2) {
      for (a.q var4 : groups) {
         if (!var4.breaking && var4.phase == a.e.GROWING && var4.pieces.size() < 8 && !(var4.age(frameTime()) > 0.9F)) {
            for (a.v var6 : var4.pieces) {
               if (var6.pos.method_19455(var1) == 1 && !var6.pos.equals(var1)) {
                  var4.pieces.add(new a.v(var1, var2, var0));
                  publish();
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static class_742 placer(class_310 var0, class_243 var1) {
      for (class_742 var3 : var0.field_1687.method_18456()) {
         if (var3 != var0.field_1724 && var3.field_6252 && var3.method_33571().method_1025(var1) < 56.25) {
            return var3;
         }
      }

      return null;
   }

   private static class_2350 guessFace(class_638 var0, class_2338 var1, class_243 var2) {
      if (var0.method_8320(var1.method_10074()).method_26206(var0, var1.method_10074(), class_2350.field_11036)) {
         return class_2350.field_11033;
      } else {
         class_2350 var3 = class_2350.field_11033;
         double var4 = Double.MAX_VALUE;

         for (class_2350 var9 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
            class_2338 var10 = var1.method_10093(var9);
            if (var0.method_8320(var10).method_26206(var0, var10, var9.method_10153())) {
               double var11 = class_243.method_24953(var10).method_1025(var2);
               if (var11 < var4) {
                  var4 = var11;
                  var3 = var9;
               }
            }
         }

         return var3;
      }
   }

   private static boolean animatable(class_2680 var0, class_2680 var1) {
      return !var1.method_26215() && var0.method_26204() != var1.method_26204() && (var1.method_26217() == class_2464.field_11458 || var1.method_31709());
   }

   private static void startPlaced(List<a.t> var0, class_2350 var1) {
      class_310 var2 = class_310.method_1551();
      class_638 var3 = var2.field_1687;
      if (var3 != null) {
         for (a.t var5 : var0) {
            drop(var5.pos);
         }

         ArrayList<a.v> var11 = new ArrayList(var0.size());
         class_238 var12 = null;

         label47:
         for (a.t var7 : var0) {
            class_2680 var8 = var3.method_8320(var7.pos);
            if (var8.method_26204() == var7.state.method_26204()) {
               for (a.v var10 : var11) {
                  if (var10.pos.equals(var7.pos)) {
                     continue label47;
                  }
               }

               var11.add(new a.v(var7.pos, var8, var3));
               class_238 var16 = shapeBounds(var3, var7.pos, var8);
               var12 = var12 == null ? var16 : var12.method_991(var16);
            }
         }

         if (!var11.isEmpty() && var12 != null) {
            l var13 = y.PLACE_ANIMATION;
            g.o var14 = var13.motionStyle();
            class_243 var15 = pivot(var12, var1, var14.fromFace());
            add(new a.q(var11, var15, var1, var14, var13.bounce.floatValue(), var13.duration.floatValue(), false, System.nanoTime()));
            publish();
         }
      }
   }

   private static void startBroken(class_638 var0, class_2338 var1, class_2680 var2) {
      drop(var1);
      l var3 = y.PLACE_ANIMATION;
      class_238 var4 = shapeBounds(var0, var1, var2);
      List var5 = List.of(new a.v(var1, var2, var0));
      add(
         new a.q(
            var5, var4.method_1005(), class_2350.field_11033, g.o.POP, var3.bounce.floatValue(), var3.duration.floatValue() * 0.8F, true, System.nanoTime()
         )
      );
   }

   private static void add(a.q var0) {
      if (groups.size() >= 96) {
         finish(groups.removeFirst());
      }

      groups.add(var0);
   }

   private static class_243 pivot(class_238 var0, class_2350 var1, boolean var2) {
      class_243 var3 = var0.method_1005();
      if (!var2) {
         return var3;
      } else {
         return switch (var1) {
            case field_11033 -> new class_243(var3.field_1352, var0.field_1322, var3.field_1350);
            case field_11036 -> new class_243(var3.field_1352, var0.field_1325, var3.field_1350);
            case field_11043 -> new class_243(var3.field_1352, var3.field_1351, var0.field_1321);
            case field_11035 -> new class_243(var3.field_1352, var3.field_1351, var0.field_1324);
            case field_11039 -> new class_243(var0.field_1323, var3.field_1351, var3.field_1350);
            case field_11034 -> new class_243(var0.field_1320, var3.field_1351, var3.field_1350);
            default -> throw new MatchException(null, null);
         };
      }
   }

   private static class_238 shapeBounds(class_638 var0, class_2338 var1, class_2680 var2) {
      class_265 var3 = var2.method_26218(var0, var1);
      return var3.method_1110() ? new class_238(var1) : var3.method_1107().method_996(var1);
   }

   private static void changedUnder(class_2338 var0, class_2680 var1) {
      boolean var2 = false;

      for (int var3 = groups.size() - 1; var3 >= 0; var3--) {
         a.q var4 = groups.get(var3);

         for (int var5 = var4.pieces.size() - 1; var5 >= 0; var5--) {
            a.v var6 = var4.pieces.get(var5);
            if (var6.pos.equals(var0)) {
               if (var4.breaking) {
                  if (!var1.method_26215()) {
                     groups.remove(var3);
                  }
                  break;
               }

               if (var1.method_26204() == var6.state.method_26204()) {
                  var2 |= var6.restate(var1);
               } else {
                  var4.pieces.remove(var5);
                  if (var4.phase == a.e.HANDOFF && !var6.meshed) {
                     awaiting--;
                  }

                  var2 = true;
               }
            }
         }

         if (var4.pieces.isEmpty()) {
            groups.remove(var3);
         }
      }

      if (var2) {
         publish();
      }
   }

   private static void drop(class_2338 var0) {
      boolean var1 = false;

      for (int var2 = groups.size() - 1; var2 >= 0; var2--) {
         a.q var3 = groups.get(var2);
         if (var3.pieces.removeIf(var2x -> {
            if (var2x.pos.equals(var0)) {
               if (var3.phase == a.e.HANDOFF && !var2x.meshed) {
                  awaiting--;
               }

               return true;
            } else {
               return false;
            }
         })) {
            var1 = true;
         }

         if (var3.pieces.isEmpty()) {
            groups.remove(var2);
         }
      }

      if (var1) {
         publish();
      }
   }

   public static void clear() {
      class_310 var0 = class_310.method_1551();

      for (a.q var2 : groups) {
         if (!var2.breaking && var2.phase == a.e.GROWING) {
            dirty(var0, var2);
         }
      }

      groups.clear();
      awaiting = 0;
      placing = 0;
      placed.clear();
      placeContext = null;
      publish();
   }

   private static void finish(a.q var0) {
      if (!var0.breaking && var0.phase == a.e.GROWING) {
         publish();
         dirty(class_310.method_1551(), var0);
      }

      if (var0.phase == a.e.HANDOFF) {
         for (a.v var2 : var0.pieces) {
            if (!var2.meshed) {
               awaiting--;
            }
         }
      }
   }

   private static void publish() {
      hidden = collect(groups);
   }

   private static a.n collect(List<a.q> var0) {
      int var1 = 0;

      for (a.q var3 : var0) {
         if (!var3.breaking && var3.phase == a.e.GROWING) {
            var1 += var3.pieces.size();
         }
      }

      if (var1 == 0) {
         return a.n.NONE;
      } else {
         long[] var12 = new long[var1];
         class_2680[] var13 = new class_2680[var1];
         byte[] var4 = new byte[var1];
         byte[] var5 = new byte[var1];
         class_638 var6 = class_310.method_1551().field_1687;
         int var7 = 0;

         for (a.q var9 : var0) {
            if (!var9.breaking && var9.phase == a.e.GROWING) {
               for (a.v var11 : var9.pieces) {
                  var12[var7] = var11.pos.method_10063();
                  var13[var7] = var11.replacement;
                  if (var6 != null) {
                     var4[var7] = (byte)openLight(var6, var11.pos, class_1944.field_9284);
                     var5[var7] = (byte)openLight(var6, var11.pos, class_1944.field_9282);
                  }

                  var7++;
               }
            }
         }

         return new a.n(var12, var13, var4, var5);
      }
   }

   public static void hideIn(class_7522<class_2680> var0, int var1, int var2, int var3) {
      a.n var4 = hidden;
      if (var4.positions.length != 0 && var0 instanceof class_2841 var5) {
         for (int var6 = 0; var6 < var4.positions.length; var6++) {
            long var7 = var4.positions[var6];
            int var9 = class_2338.method_10061(var7);
            int var10 = class_2338.method_10071(var7);
            int var11 = class_2338.method_10083(var7);
            if (class_4076.method_18675(var9) == var1 && class_4076.method_18675(var10) == var2 && class_4076.method_18675(var11) == var3) {
               var5.method_16678(var9 & 15, var10 & 15, var11 & 15, var4.replacements[var6]);
            }
         }
      }
   }

   private static int openLight(class_638 var0, class_2338 var1, class_1944 var2) {
      int var3 = 0;

      for (class_2350 var7 : (class_2350[])((class_2350[])EnumValues.values(class_2350.class))) {
         int var8 = var0.method_8314(var2, var1.method_10093(var7));
         if (var2 == class_1944.field_9284 && var7 == class_2350.field_11036 && var8 == 15) {
            return 15;
         }

         var3 = Math.max(var3, var8 - 1);
      }

      return var3;
   }

   public static a.b lightIn(int var0, int var1, int var2) {
      a.n var3 = hidden;
      if (var3.positions.length == 0) {
         return null;
      } else {
         int var4 = 0;
         long[] var5 = new long[var3.positions.length];
         byte[] var6 = new byte[var3.positions.length];
         byte[] var7 = new byte[var3.positions.length];

         for (int var8 = 0; var8 < var3.positions.length; var8++) {
            long var9 = var3.positions[var8];
            int var11 = class_4076.method_18675(class_2338.method_10061(var9)) - var0;
            int var12 = class_4076.method_18675(class_2338.method_10071(var9)) - var1;
            int var13 = class_4076.method_18675(class_2338.method_10083(var9)) - var2;
            if (var11 >= 0 && var11 < 3 && var12 >= 0 && var12 < 3 && var13 >= 0 && var13 < 3) {
               var5[var4] = var9;
               var6[var4] = var3.sky[var8];
               var7[var4] = var3.block[var8];
               var4++;
            }
         }

         return var4 == 0 ? null : new a.b(Arrays.copyOf(var5, var4), Arrays.copyOf(var6, var4), Arrays.copyOf(var7, var4));
      }
   }

   public static void lightIn(class_2804[] var0, int var1, int var2, int var3) {
      a.n var4 = hidden;
      if (var4.positions.length != 0) {
         boolean[] var5 = new boolean[var0.length];

         for (int var6 = 0; var6 < var4.positions.length; var6++) {
            long var7 = var4.positions[var6];
            int var9 = class_2338.method_10061(var7);
            int var10 = class_2338.method_10071(var7);
            int var11 = class_2338.method_10083(var7);
            if (class_4076.method_18675(var9) == var1 && class_4076.method_18675(var10) == var2 && class_4076.method_18675(var11) == var3) {
               for (int var12 = 0; var12 < var0.length && var12 < 2; var12++) {
                  class_2804 var13 = var0[var12];
                  byte var14 = var12 == class_1944.field_9284.ordinal() ? var4.sky[var6] : var4.block[var6];
                  if (var13 != null && var13.method_12139(var9 & 15, var10 & 15, var11 & 15) != var14) {
                     if (!var5[var12]) {
                        var13 = var13.method_12144();
                        var0[var12] = var13;
                        var5[var12] = true;
                     }

                     var13.method_12145(var9 & 15, var10 & 15, var11 & 15, var14);
                  }
               }
            }
         }
      }
   }

   public static void sectionCopied(int var0, int var1, int var2) {
      if (checking) {
         copiedHidden.put(class_4076.method_18685(var0, var1, var2), hiddenIn(var0, var1, var2));
      }

      if (awaiting > 0) {
         for (a.q var4 : groups) {
            if (var4.phase == a.e.HANDOFF) {
               for (a.v var6 : var4.pieces) {
                  if (!var6.copied && var6.in(var0, var1, var2)) {
                     var6.copied = true;
                  }
               }
            }
         }
      }
   }

   public static void sectionMeshed(int var0, int var1, int var2) {
      if (checking) {
         long var3 = class_4076.method_18685(var0, var1, var2);
         long[] var5 = (long[])copiedHidden.get(var3);
         if (var5 != null) {
            meshedHidden.put(var3, var5);
         }
      }

      if (awaiting > 0) {
         for (a.q var4 : groups) {
            if (var4.phase == a.e.HANDOFF) {
               for (a.v var6 : var4.pieces) {
                  if (var6.copied && !var6.meshed && var6.in(var0, var1, var2)) {
                     var6.meshed = true;
                     awaiting--;
                  }
               }
            }
         }
      }
   }

   private static void dirty(class_310 var0, a.q var1) {
      if (var0.field_1769 instanceof M1643 var2) {
         for (a.v var4 : var1.pieces) {
            var2.uwuclient$setBlockDirty(var4.pos, true);
         }
      }
   }

   public static void beginFrame() {
      frameNanos = System.nanoTime();
      class_310 var0 = class_310.method_1551();
      if (var0.field_1687 != lastLevel) {
         lastLevel = var0.field_1687;
         groups.clear();
         awaiting = 0;
         publish();
      } else if (!groups.isEmpty()) {
         if (!y.PLACE_ANIMATION.enabled()) {
            clear();
         } else {
            boolean var1 = false;

            for (int var2 = groups.size() - 1; var2 >= 0; var2--) {
               a.q var3 = groups.get(var2);
               if (!var0.field_1687.method_8477(var3.pieces.getFirst().pos)) {
                  if (var3.phase == a.e.HANDOFF) {
                     for (a.v var11 : var3.pieces) {
                        if (!var11.meshed) {
                           awaiting--;
                        }
                     }
                  }

                  var1 |= var3.phase == a.e.GROWING && !var3.breaking;
                  groups.remove(var2);
               } else if (var3.phase == a.e.GROWING) {
                  if (!(var3.age(frameNanos) < 1.0F)) {
                     if (var3.breaking) {
                        groups.remove(var2);
                     } else {
                        var3.phase = a.e.HANDOFF;
                        var3.releasedAt = frameNanos;
                        awaiting = awaiting + var3.pieces.size();
                        var1 = true;
                        if (rush) {
                           dirty(var0, var3);
                           awaiting = awaiting - var3.pieces.size();
                           groups.remove(var2);
                        }
                     }
                  }
               } else {
                  boolean var4 = true;

                  for (a.v var6 : var3.pieces) {
                     if (var6.meshed) {
                        var6.settledFrames++;
                     }

                     var4 &= var6.meshed && var6.settledFrames >= 2;
                  }

                  if (var4 || frameNanos - var3.releasedAt > 4000000000L) {
                     for (a.v var12 : var3.pieces) {
                        if (!var12.meshed) {
                           awaiting--;
                        }
                     }

                     groups.remove(var2);
                  }
               }
            }

            if (var1) {
               publish();

               for (a.q var8 : groups) {
                  if (var8.phase == a.e.HANDOFF && var8.releasedAt == frameNanos) {
                     dirty(var0, var8);
                  }
               }
            }

            if (awaiting < 0) {
               awaiting = 0;
            }
         }
      }
   }

   public static void submit(class_4587 var0, class_11658 var1, class_11661 var2) {
      class_310 var3 = class_310.method_1551();
      if (checking && var3.field_1687 != null) {
         check(var3.field_1687);
      }

      if (!groups.isEmpty() && var3.field_1687 != null) {
         try {
            class_243 var4 = var1.field_63082.field_63078;
            l var5 = y.PLACE_ANIMATION;
            s var6 = s.resolve(var5.palette.get(), var5.color.argb());
            float var7 = var5.glow.floatValue();
            class_824 var8 = var3.method_31975();
            float var9 = var3.method_61966().method_60637(false);

            for (a.q var11 : groups) {
               float var12 = var11.phase == a.e.HANDOFF ? 1.0F : Math.min(var11.age(frameNanos), 1.0F);
               if (var11.breaking) {
                  g.broken(var12, pose);
               } else {
                  g.placed(var11.style, var12, var11.bounce, pose);
               }

               float var13 = var11.phase == a.e.HANDOFF ? 0.9985F : 1.0F;
               float var14 = var7 * pose.glow;

               for (a.v var16 : var11.pieces) {
                  var0.method_22903();
                  transform(var0, var11, var16, var4, var13);
                  if (var16.model) {
                     var2.method_73485(var0, var16.render);
                  }

                  if (var16.blockEntity && !var11.breaking) {
                     class_2586 var17 = var3.field_1687.method_8321(var16.pos);
                     if (var17 != null) {
                        class_11954 var18 = var8.method_74348(var17, var9, null);
                        if (var18 != null) {
                           var8.method_3555(var18, var0, var2, var1.field_63082);
                        }
                     }
                  }

                  if (var14 > 0.004F && var16.model) {
                     List var21 = var16.parts(var3);
                     int var22 = var6.first;
                     int var19 = var6.second;
                     var2.method_73483(var0, class_12249.method_76005(), (var4x, var5x) -> shell(var4x, var5x, var21, var14, var22, var19, true));
                     if (var16.seeThrough(var21)) {
                        if (glowType == null) {
                           glowType = class_12249.method_75974(class_1059.field_5275, 0.0F, 0.0F);
                        }

                        var2.method_73483(var0, glowType, (var4x, var5x) -> shell(var4x, var5x, var21, var14, var22, var19, false));
                     }
                  }

                  var0.method_22909();
               }
            }
         } catch (RuntimeException var20) {
            report(var20);
         }
      }
   }

   private static long[] hiddenIn(int var0, int var1, int var2) {
      a.n var3 = hidden;
      long[] var4 = new long[0];

      for (long var8 : var3.positions) {
         if (class_4076.method_18675(class_2338.method_10061(var8)) == var0
            && class_4076.method_18675(class_2338.method_10071(var8)) == var1
            && class_4076.method_18675(class_2338.method_10083(var8)) == var2) {
            var4 = Arrays.copyOf(var4, var4.length + 1);
            var4[var4.length - 1] = var8;
         }
      }

      return var4;
   }

   private static void check(class_638 var0) {
      checkedFrames++;
      ObjectIterator var1 = meshedHidden.values().iterator();

      while (var1.hasNext()) {
         long[] var2 = (long[])var1.next();

         for (long var6 : var2) {
            class_2338 var8 = class_2338.method_10092(var6);
            if (!var0.method_8320(var8).method_26215() && !drawn(var8)) {
               gaps++;
               qo.LOGGER
                  .warn("Place animation check: {} is missing this frame (frame {}, {} gaps so far)", new Object[]{var8.method_23854(), checkedFrames, gaps});
            }
         }
      }
   }

   private static boolean drawn(class_2338 var0) {
      for (a.q var2 : groups) {
         for (a.v var4 : var2.pieces) {
            if (var4.pos.equals(var0)) {
               return true;
            }
         }
      }

      return false;
   }

   private static a.q growing(class_2338 var0) {
      for (a.q var2 : groups) {
         if (!var2.breaking && var2.phase == a.e.GROWING) {
            for (a.v var4 : var2.pieces) {
               if (var4.pos.equals(var0)) {
                  return var2;
               }
            }
         }
      }

      return null;
   }

   public static boolean follow(class_2338 var0, double[] var1) {
      a.q var2 = growing(var0);
      if (var2 == null) {
         return false;
      } else {
         g.e var3 = g.placed(var2.style, Math.min(var2.age(frameTime()), 1.0F), var2.bounce, new g.e());
         class_2351 var4 = var2.face.method_10166();
         class_2350 var5 = var2.face.method_10153();
         double[] var6 = new double[]{var2.pivot.field_1352, var2.pivot.field_1351, var2.pivot.field_1350};
         int[] var7 = new int[]{var5.method_10148(), var5.method_10164(), var5.method_10165()};

         for (int var8 = 0; var8 < 3; var8++) {
            float var9 = var4.ordinal() == var8 ? var3.along : var3.across;
            var1[var8] = var6[var8] + (var1[var8] - var6[var8]) * var9 + var7[var8] * var3.lift;
            var1[3 + var8] = var1[3 + var8] * var9;
         }

         if (var3.turn != 0.0F) {
            int var18 = var4 == class_2351.field_11048 ? 4 : 3;
            int var19 = var4 == class_2351.field_11051 ? 4 : 5;
            double var10 = Math.abs(Math.cos(var3.turn));
            double var12 = Math.abs(Math.sin(var3.turn));
            double var14 = var1[var18];
            double var16 = var1[var19];
            var1[var18] = var10 * var14 + var12 * var16;
            var1[var19] = var12 * var14 + var10 * var16;
         }

         return true;
      }
   }

   public static boolean follow(class_2338 var0, class_4587 var1, double var2, double var4, double var6) {
      a.q var8 = growing(var0);
      if (var8 == null) {
         return false;
      } else {
         g.placed(var8.style, Math.min(var8.age(frameTime()), 1.0F), var8.bounce, pose);
         class_2350 var9 = var8.face.method_10153();
         double var10 = var8.pivot.field_1352 - var2;
         double var12 = var8.pivot.field_1351 - var4;
         double var14 = var8.pivot.field_1350 - var6;
         var1.method_22904(var10 + var9.method_10148() * pose.lift, var12 + var9.method_10164() * pose.lift, var14 + var9.method_10165() * pose.lift);
         class_2351 var16 = var8.face.method_10166();
         if (pose.turn != 0.0F) {
            var1.method_22907(switch (var16) {
               case field_11048 -> class_7833.field_40714.rotation(pose.turn);
               case field_11052 -> class_7833.field_40716.rotation(pose.turn);
               case field_11051 -> class_7833.field_40718.rotation(pose.turn);
               default -> throw new MatchException(null, null);
            });
         }

         var1.method_22905(
            var16 == class_2351.field_11048 ? pose.along : pose.across,
            var16 == class_2351.field_11052 ? pose.along : pose.across,
            var16 == class_2351.field_11051 ? pose.along : pose.across
         );
         var1.method_22904(-var10, -var12, -var14);
         return true;
      }
   }

   private static void transform(class_4587 var0, a.q var1, a.v var2, class_243 var3, float var4) {
      var0.method_22904(var1.pivot.field_1352 - var3.field_1352, var1.pivot.field_1351 - var3.field_1351, var1.pivot.field_1350 - var3.field_1350);
      class_2350 var5 = var1.face.method_10153();
      if (pose.lift != 0.0F) {
         var0.method_46416(var5.method_10148() * pose.lift, var5.method_10164() * pose.lift, var5.method_10165() * pose.lift);
      }

      class_2351 var6 = var1.face.method_10166();
      if (pose.turn != 0.0F) {
         var0.method_22907(switch (var6) {
            case field_11048 -> class_7833.field_40714.rotation(pose.turn);
            case field_11052 -> class_7833.field_40716.rotation(pose.turn);
            case field_11051 -> class_7833.field_40718.rotation(pose.turn);
            default -> throw new MatchException(null, null);
         });
      }

      float var7 = pose.along * var4;
      float var8 = pose.across * var4;
      var0.method_22905(
         var6 == class_2351.field_11048 ? var7 : var8, var6 == class_2351.field_11052 ? var7 : var8, var6 == class_2351.field_11051 ? var7 : var8
      );
      var0.method_22904(
         var2.pos.method_10263() - var1.pivot.field_1352, var2.pos.method_10264() - var1.pivot.field_1351, var2.pos.method_10260() - var1.pivot.field_1350
      );
   }

   private static void shell(class_4665 var0, class_4588 var1, List<class_10889> var2, float var3, int var4, int var5, boolean var6) {
      float var7 = Math.clamp(var3, 0.0F, 1.0F);

      for (class_10889 var9 : var2) {
         for (class_2350 var13 : FACES) {
            for (class_777 var15 : var9.method_68509(var13)) {
               if (solid(var15.comp_3724()) == var6) {
                  class_2350 var16 = var15.comp_3723();
                  int var17 = 0;

                  for (int var18 = var6 ? 6 : 4; var17 < var18; var17++) {
                     int var19 = var6 ? QUAD_AS_TRIANGLES[var17] : var17;
                     Vector3fc var20 = var15.method_76648(var19);
                     float var21 = Math.clamp(var20.y(), 0.0F, 1.0F);
                     int var22 = mix(var5 >> 16, var4 >> 16, var21);
                     int var23 = mix(var5 >> 8, var4 >> 8, var21);
                     int var24 = mix(var5, var4, var21);
                     class_4588 var25 = var1.method_56824(
                        var0, 0.5F + (var20.x() - 0.5F) * 1.006F, 0.5F + (var20.y() - 0.5F) * 1.006F, 0.5F + (var20.z() - 0.5F) * 1.006F
                     );
                     if (var6) {
                        var25.method_1336(var22, var23, var24, Math.round(var7 * 255.0F));
                     } else {
                        float var26 = var7 * 0.95F;
                        long var27 = var15.method_76649(var19);
                        var25.method_1336(
                              Math.min(Math.round(var22 * var26), 255), Math.min(Math.round(var23 * var26), 255), Math.min(Math.round(var24 * var26), 255), 255
                           )
                           .method_22913(class_5611.method_76641(var27), class_5611.method_76642(var27))
                           .method_22922(class_4608.field_21444)
                           .method_60803(15728880)
                           .method_60831(var0, var16.method_10148(), var16.method_10164(), var16.method_10165());
                     }
                  }
               }
            }
         }
      }
   }

   private static boolean solid(class_1058 var0) {
      class_7764 var1 = var0.method_45851();
      Boolean var2 = solidTextures.get(var1);
      if (var2 == null) {
         var2 = true;

         try {
            label31:
            for (int var3 = 0; var3 < var1.method_45815(); var3++) {
               for (int var4 = 0; var4 < var1.method_45807(); var4++) {
                  if (var1.method_45810(0, var4, var3)) {
                     var2 = false;
                     break label31;
                  }
               }
            }
         } catch (RuntimeException var5) {
            var2 = false;
         }

         solidTextures.put(var1, var2);
      }

      return var2;
   }

   private static int mix(int var0, int var1, float var2) {
      int var3 = var0 & 0xFF;
      int var4 = var1 & 0xFF;
      int var5 = var4 + Math.round((255 - var4) * 0.15F * var2);
      return Math.round(var3 + (var5 - var3) * var2);
   }

   private static long frameTime() {
      return frameNanos != 0L ? frameNanos : System.nanoTime();
   }

   private static void report(RuntimeException var0) {
      String var1 = var0.toString();
      if (!var1.equals(lastError)) {
         lastError = var1;
         qo.LOGGER.error("uwu client place animation failed", var0);
      }
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      class_310 var2 = class_310.method_1551();
      String var3 = var1[0];
      switch (var3) {
         case "at":
            if (var2.field_1724 == null || var2.field_1761 == null || var1.length < 5) {
               return;
            }

            class_2338 var11 = new class_2338(Integer.parseInt(var1[1]), Integer.parseInt(var1[2]), Integer.parseInt(var1[3]));
            class_2350 var13 = class_2350.method_10168(var1[4]);
            if (var13 == null) {
               var13 = class_2350.field_11036;
            }

            class_243 var14 = class_243.method_24953(var11).method_1031(var13.method_10148() * 0.5, var13.method_10164() * 0.5, var13.method_10165() * 0.5);
            class_1269 var8 = var2.field_1761.method_2896(var2.field_1724, class_1268.field_5808, new class_3965(var14, var13, var11, false));
            if (var8.method_23665()) {
               var2.field_1724.method_6104(class_1268.field_5808);
            }

            qo.LOGGER.info("Place animation: placed against {} {} -> {}", new Object[]{var11, var13, var8});
            break;
         case "replay":
            if (var2.field_1687 == null || var1.length < 4) {
               return;
            }

            class_2338 var10 = new class_2338(Integer.parseInt(var1[1]), Integer.parseInt(var1[2]), Integer.parseInt(var1[3]));
            class_2350 var12 = var1.length > 4 && class_2350.method_10168(var1[4]) != null ? class_2350.method_10168(var1[4]) : class_2350.field_11033;
            startPlaced(List.of(new a.t(var10, var2.field_1687.method_8320(var10))), var12);
            dirtyNow(var2, var10);
            break;
         case "break":
            if (var2.field_1687 == null || var2.field_1761 == null || var1.length < 4) {
               return;
            }

            class_2338 var9 = new class_2338(Integer.parseInt(var1[1]), Integer.parseInt(var1[2]), Integer.parseInt(var1[3]));
            var2.field_1761.method_2910(var9, class_2350.field_11036);
            break;
         case "freeze":
            frozen = var1.length > 1 ? Math.clamp(Float.parseFloat(var1[1]), 0.0F, 1.0F) : 0.3F;
            break;
         case "unfreeze":
            frozen = -1.0F;
            break;
         case "trace":
            trace = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "rush":
            rush = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            break;
         case "check":
            checking = var1.length < 2 || Boolean.parseBoolean(var1[1]);
            copiedHidden.clear();
            meshedHidden.clear();
            qo.LOGGER.info("Place animation check: {} gaps in {} frames", gaps, checkedFrames);
            gaps = 0;
            checkedFrames = 0;
            break;
         case "clear":
            clear();
            break;
         default:
            LongOpenHashSet var5 = new LongOpenHashSet(hidden.positions);
            qo.LOGGER
               .info(
                  "Place animation: {} groups, {} hidden ({} distinct), {} awaiting the terrain, frozen at {}",
                  new Object[]{groups.size(), hidden.positions.length, var5.size(), awaiting, frozen}
               );

            for (a.q var7 : groups) {
               qo.LOGGER
                  .info(
                     "  {} {} {} age {} pieces {}",
                     new Object[]{
                        var7.style,
                        var7.phase,
                        var7.breaking ? "breaking" : "placed",
                        String.format(Locale.ROOT, "%.2f", var7.age(System.nanoTime())),
                        var7.pieces
                     }
                  );
            }
      }
   }

   private static void dirtyNow(class_310 var0, class_2338 var1) {
      if (var0.field_1769 instanceof M1643 var2) {
         var2.uwuclient$setBlockDirty(var1, true);
      }
   }

   public static final class b {
      private final long[] positions;
      private final byte[] sky;
      private final byte[] block;

      private b(long[] var1, byte[] var2, byte[] var3) {
         this.positions = var1;
         this.sky = var2;
         this.block = var3;
      }

      public int at(class_1944 var1, class_2338 var2) {
         long var3 = var2.method_10063();

         for (int var5 = 0; var5 < this.positions.length; var5++) {
            if (this.positions[var5] == var3) {
               return var1 == class_1944.field_9284 ? this.sky[var5] : this.block[var5];
            }
         }

         return -1;
      }
   }

   private static enum e {
      GROWING,
      HANDOFF;
   }

   private record n(long[] positions, class_2680[] replacements, byte[] sky, byte[] block) {
      static final a.n NONE = new a.n(new long[0], new class_2680[0], new byte[0], new byte[0]);
   }

   private static final class q {
      final List<a.v> pieces;
      final class_243 pivot;
      final class_2350 face;
      final g.o style;
      final float bounce;
      final float seconds;
      final boolean breaking;
      final long born;
      a.e phase = a.e.GROWING;
      long releasedAt;

      q(List<a.v> var1, class_243 var2, class_2350 var3, g.o var4, float var5, float var6, boolean var7, long var8) {
         this.pieces = new ArrayList<>(var1);
         this.pivot = var2;
         this.face = var3;
         this.style = var4;
         this.bounce = var5;
         this.seconds = Math.max(var6, 0.05F);
         this.breaking = var7;
         this.born = var8;
      }

      float age(long var1) {
         return a.frozen >= 0.0F ? a.frozen : (float)(var1 - this.born) / 1.0E9F / this.seconds;
      }
   }

   private record t(class_2338 pos, class_2680 state) {
   }

   private static final class v {
      final class_2338 pos;
      class_2680 state;
      class_2680 replacement;
      final i render;
      boolean model;
      boolean blockEntity;
      private List<class_10889> parts;
      private Boolean seeThrough;
      boolean copied;
      boolean meshed;
      int settledFrames;

      v(class_2338 var1, class_2680 var2, class_638 var3) {
         this.pos = var1;
         this.render = new i(var1, var2, var3);
         this.restate(var2);
      }

      boolean restate(class_2680 var1) {
         this.state = var1;
         this.render.field_62247 = var1;
         this.model = var1.method_26217() == class_2464.field_11458;
         this.blockEntity = var1.method_31709();
         this.parts = null;
         this.seeThrough = null;
         class_2680 var2 = this.replacement;
         this.replacement = var1.method_26227().method_15759();
         return var2 != this.replacement;
      }

      boolean seeThrough(List<class_10889> var1) {
         if (this.seeThrough == null) {
            boolean var2 = false;

            for (class_10889 var4 : var1) {
               for (class_2350 var8 : a.FACES) {
                  for (class_777 var10 : var4.method_68509(var8)) {
                     var2 |= !a.solid(var10.comp_3724());
                  }
               }
            }

            this.seeThrough = var2;
         }

         return this.seeThrough;
      }

      List<class_10889> parts(class_310 var1) {
         if (this.parts == null) {
            this.parts = var1.method_1541().method_3349(this.state).method_68512(class_5819.method_43049(this.state.method_26190(this.pos)));
         }

         return this.parts;
      }

      boolean in(int var1, int var2, int var3) {
         return class_4076.method_18675(this.pos.method_10263()) == var1
            && class_4076.method_18675(this.pos.method_10264()) == var2
            && class_4076.method_18675(this.pos.method_10260()) == var3;
      }

      @Override
      public String toString() {
         return this.pos.method_23854()
            + " "
            + this.state.method_26204().method_9518().getString()
            + (this.copied ? " copied" : "")
            + (this.meshed ? " meshed" : "");
      }
   }
}