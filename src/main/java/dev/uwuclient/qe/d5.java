package dev.uwuclient.qe;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2586;
import net.minecraft.class_2636;
import net.minecraft.class_2818;
import net.minecraft.class_638;
import net.minecraft.class_7923;

final class d5 {
   private static final int REACH = 3;
   private static final int WIDE = 12;
   private static final int ROUND = 7;
   private final Map<Long, d5.m> seen = new ConcurrentHashMap<>();
   private final Map<Long, Boolean> touched = new ConcurrentHashMap<>();
   private int looks;
   private volatile int patience = 60;
   private volatile int now;
   static final int PATIENT = 60;

   void patience(int var1) {
      this.patience = var1;
   }

   boolean isEmpty() {
      return this.seen.isEmpty();
   }

   void look(class_638 var1, class_243 var2, double var3, j var5) {
      boolean var6 = this.looks++ % 4 == 0;
      this.now = this.looks;
      int var7 = (int)Math.floor(var2.field_1352) >> 4;
      int var8 = (int)Math.floor(var2.field_1350) >> 4;
      int var9 = var6 ? 12 : 3;
      d5.o var10 = (var1x, var2x, var3x) -> class_7923.field_41175
         .method_10221(var1.method_8320(new class_2338(var1x, var2x, var3x)).method_26204())
         .method_12832();

      for (int var11 = -var9; var11 <= var9; var11++) {
         for (int var12 = -var9; var12 <= var9; var12++) {
            class_2818 var13 = var1.method_2935().method_12126(var7 + var11, var8 + var12, false);
            if (var13 != null && !var13.method_12223()) {
               for (class_2586 var15 : var13.method_12214().values()) {
                  class_2338 var16 = var15.method_11016();
                  if (var15 instanceof class_2636 var17
                     && var1.method_8320(var16).method_27852(class_2246.field_10260)
                     && (var16.method_10264() <= 0 || here(var1, var16.method_10263(), var16.method_10260()))) {
                     String var18 = mob(var17, var1);
                     d5.m var19 = this.seen.get(var16.method_10063());
                     if (var19 == null || !var19.mob.equals(var18)) {
                        this.seen
                           .put(
                              var16.method_10063(),
                              new d5.m(
                                 var16.method_10263(),
                                 var16.method_10264(),
                                 var16.method_10260(),
                                 var18,
                                 wild(var18, var10, var16.method_10263(), var16.method_10264(), var16.method_10260()),
                                 var5 != null && var5.near(var16.method_10263() + 0.5, var16.method_10260() + 0.5),
                                 var16.method_10264() > 0 || !worldly(var18),
                                 var19 == null ? this.now : var19.since
                              )
                           );
                     }
                  }
               }
            }
         }
      }

      for (d5.m var21 : List.copyOf(this.seen.values())) {
         double var22 = var21.away(var2);
         boolean var23 = (var21.y > 0 || var22 <= var3) && here(var1, var21.x, var21.z);
         if (var23 && !var1.method_8320(new class_2338(var21.x, var21.y, var21.z)).method_27852(class_2246.field_10260)) {
            this.seen.remove(var21.key());
         } else {
            boolean var24 = var21.wild || (var6 || var22 < 48.0) && wild(var21.mob, var10, var21.x, var21.y, var21.z);
            boolean var25 = var5 != null && var5.near(var21.x + 0.5, var21.z + 0.5);
            boolean var26 = var21.judged || var23;
            if (var24 != var21.wild || var25 != var21.edge || var26 != var21.judged) {
               this.seen.put(var21.key(), new d5.m(var21.x, var21.y, var21.z, var21.mob, var24, var25, var26, var21.since));
            }
         }
      }
   }

   void bare(int var1, int var2, int var3, j var4) {
      this.seen
         .computeIfAbsent(
            class_2338.method_10064(var1, var2, var3),
            var5 -> new d5.m(var1, var2, var3, "", false, var4 != null && var4.near(var1 + 0.5, var3 + 0.5), false, this.now)
         );
   }

   private static boolean here(class_638 var0, int var1, int var2) {
      return var0.method_8393(var1 - 7 >> 4, var2 - 7 >> 4)
         && var0.method_8393(var1 + 7 >> 4, var2 - 7 >> 4)
         && var0.method_8393(var1 - 7 >> 4, var2 + 7 >> 4)
         && var0.method_8393(var1 + 7 >> 4, var2 + 7 >> 4);
   }

   private static String mob(class_2636 var0, class_638 var1) {
      return var0.method_16887(var1.method_30349()).method_68568("SpawnData").method_68568("entity").method_68564("id", "").replace("minecraft:", "");
   }

   static boolean wild(String var0, d5.o var1, int var2, int var3, int var4) {
      return switch (var0) {
         case "zombie", "skeleton" -> dungeon(var1, var2, var3, var4);
         case "spider" -> dungeon(var1, var2, var3, var4) || var3 > 50 && webs(var1, var2, var3, var4, false) >= 5;
         case "cave_spider" -> webs(var1, var2, var3, var4, true) >= 5;
         case "silverfish" -> stronghold(var1, var2, var3, var4);
         case "" -> dungeon(var1, var2, var3, var4) || webs(var1, var2, var3, var4, false) >= 5 || stronghold(var1, var2, var3, var4);
         default -> false;
      };
   }

   static boolean worldly(String var0) {
      return switch (var0) {
         case "zombie", "skeleton", "spider", "cave_spider", "silverfish", "" -> true;
         default -> false;
      };
   }

   private static boolean dungeon(d5.o var0, int var1, int var2, int var3) {
      int var4 = 0;
      int var5 = 0;

      for (int var6 = -2; var6 <= 2; var6++) {
         for (int var7 = -2; var7 <= 2; var7++) {
            String var8 = var0.at(var1 + var7, var2 - 1, var3 + var6);
            var4 += var8.equals("mossy_cobblestone") ? 1 : 0;
            var5 += var8.equals("cobblestone") ? 1 : 0;
         }
      }

      if (var4 >= 5 && var4 + var5 >= 11) {
         return true;
      } else {
         int var15 = 0;

         for (int var16 = 0; var16 < 4; var16++) {
            boolean var18 = false;

            for (int var9 = 3; var9 <= 4; var9++) {
               int var10 = 0;

               for (int var11 = 0; var11 < 15; var11++) {
                  int var12 = var11 % 5 - 2;
                  int var13 = var16 % 2 == 0 ? var9 : -var9;
                  String var14 = var0.at(var16 < 2 ? var1 + var13 : var1 + var12, var2 + var11 / 5, var16 < 2 ? var3 + var12 : var3 + var13);
                  var10 += !var14.equals("cobblestone") && !var14.equals("mossy_cobblestone") ? 0 : 1;
               }

               var18 |= var10 >= 9;
            }

            var15 += var18 ? 1 : 0;
         }

         if (var15 < 3 && var15 != 0) {
            int var17 = 0;

            for (int var19 = 0; var19 < 75; var19++) {
               var17 += var0.at(var1 + var19 % 5 - 2, var2 + var19 / 25, var3 + var19 / 5 % 5 - 2).equals("cave_air") ? 1 : 0;
            }

            return var4 >= 3 && var4 >= var5 || var15 == 2 && var17 >= 45;
         } else {
            return var15 > 0;
         }
      }
   }

   private static int webs(d5.o var0, int var1, int var2, int var3, boolean var4) {
      int var5 = 0;

      for (int var6 = -1; var6 <= 2; var6++) {
         for (int var7 = -5; var7 <= 5; var7++) {
            for (int var8 = -5; var8 <= 5; var8++) {
               String var9 = var0.at(var1 + var8, var2 + var6, var3 + var7);
               var5 += !var9.equals("cobweb") && (!var4 || !var9.equals("rail") && !var9.endsWith("_planks") && !var9.endsWith("_fence")) ? 0 : 1;
            }
         }
      }

      return var5;
   }

   private static boolean stronghold(d5.o var0, int var1, int var2, int var3) {
      int var4 = 0;
      int var5 = 0;
      int var6 = 0;

      for (int var7 = -3; var7 <= 3; var7++) {
         for (int var8 = -7; var8 <= 7; var8++) {
            for (int var9 = -7; var9 <= 7; var9++) {
               String var10 = var0.at(var1 + var9, var2 + var7, var3 + var8);
               var4 += var10.equals("end_portal_frame") ? 1 : 0;
               if (var10.contains("stone_brick") && !var10.contains("blackstone")) {
                  var5++;
                  var6 += !var10.startsWith("mossy") && !var10.startsWith("cracked") && !var10.startsWith("infested") ? 0 : 1;
               }
            }
         }
      }

      return var4 >= 3 || var5 >= 24 && var6 * 6 > var5;
   }

   d5.r kind(d5.m var1) {
      Boolean var2 = this.touched.get(var1.key());
      d5.r var3 = kind(var1, var2);
      return var3 == d5.r.FAR && this.now - var1.since >= this.patience
         ? kind(new d5.m(var1.x, var1.y, var1.z, var1.mob, false, var1.edge, true, var1.since), var2)
         : var3;
   }

   static d5.r kind(d5.m var0, Boolean var1) {
      if (var1 != null && !var1) {
         return d5.r.GHOST;
      } else if (var0.wild) {
         return d5.r.WILD;
      } else {
         return !var0.judged ? d5.r.FAR : (var1 == null && (var0.mob.isEmpty() || var0.edge) ? d5.r.DOUBT : d5.r.OWN);
      }
   }

   void touched(d5.m var1, boolean var2) {
      this.touched.put(var1.key(), var2);
   }

   List<d5.m> all(d5.r var1) {
      ArrayList var2 = new ArrayList();

      for (d5.m var4 : this.seen.values()) {
         if (this.kind(var4) == var1) {
            var2.add(var4);
         }
      }

      return var2;
   }

   List<d5.m> of(z.l var1, d5.r var2) {
      List<d5.m> var3 = this.all(var2);
      var3.removeIf(var1x -> !var1.around(var1x.x + 0.5, var1x.y + 0.5, var1x.z + 0.5));
      return var3;
   }

   Map<Long, z.o> with(Map<Long, z.o> var1) {
      HashMap<Long, z.o> var2 = new HashMap<>(var1);
      HashMap<Long, z.o> var3 = new HashMap<>();

      for (d5.m var5 : this.seen.values()) {
         d5.r var6 = this.kind(var5);
         if (var6 == d5.r.OWN || var6 == d5.r.DOUBT) {
            long var7 = z.key(var5.x >> 4, var5.y >> 4, var5.z >> 4);
            var3.computeIfAbsent(var7, var2x -> {
               z.o var3x = new z.o((z.o)var1.get(var2x));
               var2.put(var2x, var3x);
               return var3x;
            }).add(var6 == d5.r.OWN ? z.w.SPAWNER : z.w.DOUBT, var5.x, var5.y, var5.z);
         }
      }

      return var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (d5.m var3 : this.seen.values()) {
         if (var1.length() < 260) {
            var1.append(' ')
               .append(var3.x)
               .append(' ')
               .append(var3.y)
               .append(' ')
               .append(var3.z)
               .append(' ')
               .append(var3.mob.isEmpty() ? "?" : var3.mob)
               .append(var3.edge ? " by the edge " : " ")
               .append(this.kind(var3))
               .append(';');
         }
      }

      return var1.isEmpty() ? " none" : var1.toString();
   }

   record m(int x, int y, int z, String mob, boolean wild, boolean edge, boolean judged, int since) {
      long key() {
         return class_2338.method_10064(this.x, this.y, this.z);
      }

      double away(class_243 var1) {
         return Math.sqrt(var1.method_1028(this.x + 0.5, this.y + 0.5, this.z + 0.5));
      }
   }

   interface o {
      String at(int var1, int var2, int var3);
   }

   static enum r {
      OWN,
      WILD,
      DOUBT,
      FAR,
      GHOST;
   }
}
