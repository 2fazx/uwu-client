package dev.uwuclient.ow;

import dev.uwuclient.ec.i;
import dev.uwuclient.er.t;
import dev.uwuclient.i.c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.class_1934;
import net.minecraft.class_268;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;

public final class r {
   private static final int INTERVAL = 10;
   private static final int SETTLE = 60;
   private static final float ICON_SHARE = 0.3F;
   private List<r.k> members = List.of();
   private List<r.k> injected;
   private final Map<UUID, Float> arrivals = new HashMap<>();
   private class_634 connection;
   private class_638 level;
   private int settle;
   private int ticks;

   public List<r.k> members() {
      return this.injected != null ? this.injected : this.members;
   }

   public void clear() {
      this.members = List.of();
      this.arrivals.clear();
      this.connection = null;
      this.level = null;
      this.ticks = 0;
   }

   public List<r.k> tick(class_310 var1, Supplier<a.q> var2, boolean var3) {
      class_634 var4 = var1.method_1562();
      if (this.injected != null) {
         return List.of();
      } else if (var4 != null && var1.field_1724 != null && var1.field_1687 != null) {
         if (var4 != this.connection) {
            this.clear();
            this.connection = var4;
            this.settle = 60;
            this.ticks = 9;
         }

         if (var1.field_1687 != this.level) {
            this.level = var1.field_1687;
            this.settle = 60;
         }

         if (this.settle > 0) {
            this.settle--;
         }

         if (++this.ticks < 10) {
            return List.of();
         } else {
            this.ticks = 0;
            return this.read(var1, var4, (a.q)var2.get(), var3);
         }
      } else {
         if (this.connection != null) {
            this.clear();
         }

         return List.of();
      }
   }

   private List<r.k> read(class_310 var1, class_634 var2, a.q var3, boolean var4) {
      UUID var5 = var1.field_1724.method_5667();
      HashSet var6 = new HashSet();

      for (class_640 var8 : var2.method_45732()) {
         var6.add(var8.method_2966().id());
      }

      ArrayList var25 = new ArrayList();
      ArrayList var26 = new ArrayList();
      int var9 = 0;
      int var10 = 0;

      for (class_640 var12 : var2.method_2880()) {
         UUID var13 = var12.method_2966().id();
         String var14 = var12.method_2966().name();
         if (var13 != null && !var13.equals(var5) && var14 != null && !var14.isEmpty()) {
            var9++;
            class_268 var15 = var12.method_2955();
            a.l var16 = a.classify(
               var14,
               var12.method_2971(),
               var15 == null ? null : var15.method_1144(),
               var15 == null ? null : var15.method_1136(),
               var15 == null ? null : var15.method_1197(),
               var3
            );
            if (var16 != null) {
               var25.add(var12);
               var26.add(var16);
               var10 += var16.iconOnly() ? 1 : 0;
            }
         }
      }

      boolean var27 = iconsCount(var10, var9);
      float var28 = t.get().time();
      HashSet var29 = new HashSet();
      ArrayList var30 = new ArrayList();
      ArrayList var31 = new ArrayList();

      for (int var32 = 0; var32 < var25.size(); var32++) {
         class_640 var17 = (class_640)var25.get(var32);
         a.l var18 = (a.l)var26.get(var32);
         if (!var18.iconOnly() || var27) {
            UUID var19 = var17.method_2966().id();
            boolean var20 = var17.method_2958() == class_1934.field_9219 || !var6.contains(var19);
            if (!var20 || var4) {
               var29.add(var19);
               Float var21 = this.arrivals.get(var19);
               boolean var22 = var21 == null && this.settle <= 0;
               if (var21 == null) {
                  var21 = var22 ? var28 : -1.0F;
                  this.arrivals.put(var19, var21);
               }

               String var23 = var17.method_2966().name();
               r.k var24 = new r.k(
                  var19,
                  var23,
                  c.plain(var23),
                  var18.rank(),
                  var18.color(),
                  var18.priority(),
                  var20,
                  var17.method_2959(),
                  var17.method_52810().comp_1626().comp_3627(),
                  i.is(var19, var23),
                  var21
               );
               var30.add(var24);
               if (var22) {
                  var31.add(var24);
               }
            }
         }
      }

      this.arrivals.keySet().retainAll(var29);
      var30.sort(
         Comparator.comparing(r.k::vanished)
            .thenComparing(Comparator.comparingInt(r.k::priority).reversed())
            .thenComparing(var0 -> var0.name().toLowerCase(Locale.ROOT))
      );
      this.members = List.copyOf(var30);
      return var31;
   }

   static boolean iconsCount(int var0, int var1) {
      return var0 <= Math.max(6.0F, var1 * 0.3F);
   }

   void inject(List<r.k> var1) {
      this.injected = var1 == null ? null : List.copyOf(var1);
   }

   List<r.k> injected() {
      return this.injected;
   }

   public boolean byHand() {
      return this.injected != null;
   }

   public record k(
      UUID id,
      String name,
      String shown,
      String rank,
      int color,
      int priority,
      boolean vanished,
      int latency,
      class_2960 skin,
      boolean friend,
      float arrived
   ) {
   }
}
