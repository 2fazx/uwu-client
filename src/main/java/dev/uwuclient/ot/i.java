package dev.uwuclient.ot;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class i {
   static final int MAX_EVIDENCE = 3000;
   public final v counter = new v();
   public final s numbers = new s();
   public final a book = new a();
   public final j oldMobs = new j(this.counter, this.book);
   public final t live = new t(this.book);
   public final dev.uwuclient.ot.l gaze = new dev.uwuclient.ot.l();
   private final List<m> evidence = new ArrayList<>();
   private List<i.l> found = List.of();
   private double visitStart = Double.NaN;

   public void world(double var1) {
      this.counter.reset(var1);
      this.numbers.reset();
      this.book.clear();
      this.oldMobs.clear();
      this.evidence.clear();
      this.found = List.of();
      this.visitStart = Double.NaN;
   }

   public void server(double var1, j.x var3) {
      this.counter.reset(var1);
      this.numbers.reset();
      this.oldMobs.keep(var3);
      this.live.forgetMobs();
      this.gaze.visit();
   }

   public void visit(double var1, int var3, int var4) {
      this.evidence.clear();
      this.found = List.of();
      this.oldMobs.visit(var1, var3, var4);
      this.live.visit();
      this.gaze.visit();
      this.visitStart = var1;
   }

   public double visitStart() {
      return this.visitStart;
   }

   public void add(m var1) {
      if (var1 != null) {
         if (this.evidence.size() >= 3000) {
            for (int var2 = 0; var2 < this.evidence.size(); var2++) {
               if (this.evidence.get(var2).kind() == m.l.TICK) {
                  this.evidence.remove(var2);
                  break;
               }
            }

            if (this.evidence.size() >= 3000) {
               this.evidence.removeFirst();
            }
         }

         this.evidence.add(var1);
      }
   }

   public void drop(m.l var1) {
      this.evidence.removeIf(var1x -> var1x.kind() == var1);
   }

   public void replace(m.l var1, List<m> var2) {
      this.evidence.removeIf(var1x -> var1x.kind() == var1);

      for (m var4 : var2) {
         this.add(var4);
      }
   }

   public List<m> evidence() {
      return this.evidence;
   }

   public List<i.l> solve(double var1) {
      boolean var3 = this.numbers.counted();
      ArrayList var4 = new ArrayList(this.evidence.size());
      ArrayList var5 = new ArrayList(this.evidence.size());

      for (m var7 : this.evidence) {
         if (var7.kind() != m.l.OLD || var3) {
            var4.add(var7);
            var5.add(var7.kind() == m.l.OLD && this.oldMobs.round ? var7.square().rounded() : var7.square());
         }
      }

      if (var5.isEmpty()) {
         this.found = List.of();
         return this.found;
      } else {
         List<f.u> var14 = f.solve(var5, var3 ? this.oldMobs.fresh() : List.of(), Math.max(1.0, var1 * 0.5), 4);
         ArrayList var15 = new ArrayList();

         for (f.u var9 : var14) {
            ArrayList<m> var10 = new ArrayList();

            for (int var12 : var9.explained()) {
               var10.add((m)var4.get(var12));
            }

            boolean var16 = false;

            for (m var13 : var10) {
               var16 |= var13.kind() == m.l.HIDDEN || var13.kind() == m.l.PLAYER && var13.weight() >= 6.0;
            }

            boolean var18 = var16 || var9.weight() >= var1 && var10.size() >= 2;
            var15.add(new i.l(var9, List.copyOf(var10), var9.weight(), var18, summary(var10)));
         }

         this.found = List.copyOf(var15);
         return this.found;
      }
   }

   public List<i.l> found() {
      return this.found;
   }

   static String summary(List<m> var0) {
      EnumMap<m.l, Integer> var1 = new EnumMap<>(m.l.class);
      String var2 = null;
      String var3 = null;
      double var4 = -1.0;

      for (m var7 : var0) {
         var1.merge(var7.kind(), 1, Integer::sum);
         if (var7.kind() == m.l.PLAYER && var2 == null) {
            var2 = var7.note();
         }

         if (var7.kind() == m.l.OLD && var7.weight() > var4) {
            var4 = var7.weight();
            var3 = var7.note();
         }
      }

      if (var2 != null) {
         return var2;
      } else {
         StringBuilder var11 = new StringBuilder();
         m.l var12 = null;
         int var8 = 0;

         for (Entry var10 : var1.entrySet()) {
            if ((Integer)var10.getValue() > var8) {
               var12 = (m.l)var10.getKey();
               var8 = (Integer)var10.getValue();
            }
         }

         if (var12 == null) {
            return "";
         } else {
            var11.append(var12.count(var8));
            if (var12 == m.l.OLD && var3 != null) {
               int var13 = var3.lastIndexOf(" · ");
               if (var13 >= 0) {
                  var11.append(" · ").append(var3.substring(var13 + 3));
               }
            } else if (var1.size() > 1) {
               var11.append(" +").append(var1.size() - 1);
            }

            return var11.toString();
         }
      }
   }

   public record l(f.u spot, List<m> evidence, double weight, boolean flagged, String summary) {
      public double x() {
         return this.spot.centerX() * 16.0 + 8.0;
      }

      public double z() {
         return this.spot.centerZ() * 16.0 + 8.0;
      }

      public Map<m.l, Integer> kinds() {
         EnumMap<m.l, Integer> var1 = new EnumMap<>(m.l.class);

         for (m var3 : this.evidence) {
            var1.merge(var3.kind(), 1, Integer::sum);
         }

         return var1;
      }
   }
}