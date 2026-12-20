package dev.uwuclient.o4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

final class q {
   static final int CAP = 85;
   static final long NETWORK_MS = 300000L;
   static final long PAIR_MS = 2500L;
   private static final int STABLE = 2;
   private static final int BULK = 6;
   private static final long SIZES_MS = 1800000L;
   private static final Map<String, Long> NETWORK = new HashMap<>();
   private static final Map<String, q.l> SIZES = new HashMap<>();
   private final Set<String> locals = new HashSet<>();
   private final Map<String, Long> added = new LinkedHashMap<>();
   private final Map<String, Long> gone = new LinkedHashMap<>();
   private Set<String> last = Set.of();
   private boolean ready;
   private int stable;
   private int cap = 85;

   void arrive() {
      this.locals.clear();
      this.added.clear();
      this.gone.clear();
      this.last = Set.of();
      this.ready = false;
      this.stable = 0;
   }

   void look(Set<String> var1, String var2, boolean var3, long var4) {
      Set<String> var6 = this.last;
      this.last = Set.copyOf(var1);
      if (!this.ready) {
         this.stable = this.last.equals(var6) ? this.stable + 1 : 0;
         this.cap = cap(var4);
         this.locals.clear();
         this.locals.addAll(extras(var1, network(var4), this.cap));
         if (!var3 && !var1.isEmpty() && this.stable >= 2) {
            this.ready = true;
            SIZES.put(var2, new q.l(var1.size(), var4));
            this.remember(var4);
         }
      } else {
         ArrayList<String> var7 = new ArrayList<>();

         for (String var9 : this.last) {
            if (!var6.contains(var9)) {
               var7.add(var9);
            }
         }

         if (var7.size() > 6) {
            this.arrive();
            this.last = Set.copyOf(var1);
         } else {
            for (String var12 : var7) {
               if (this.gone.remove(var12) == null) {
                  this.added.put(var12, var4);
               }
            }

            for (String var13 : var6) {
               if (!this.last.contains(var13) && this.added.remove(var13) == null) {
                  this.gone.put(var13, var4);
               }
            }

            this.settle(var4);
            this.locals.removeIf(var1x -> !this.last.contains(var1x) && !this.gone.containsKey(var1x));
            this.remember(var4);
         }
      }
   }

   private void settle(long var1) {
      ArrayList<String> var3 = new ArrayList<>();
      this.added.forEach((var3x, var4) -> {
         if (var1 - var4 >= 2500L) {
            var3.add(var3x);
         }
      });

      for (String var5 : var3) {
         this.added.remove(var5);
         if (this.gone.isEmpty() && this.last.size() > this.cap) {
            this.locals.add(var5);
         } else {
            NETWORK.put(var5, var1);
         }
      }

      this.gone.values().removeIf(var2 -> var1 - var2 >= 5000L);
   }

   private void remember(long var1) {
      if (this.unnamed() == 0) {
         for (String var4 : this.last) {
            if (!this.locals.contains(var4) && !this.added.containsKey(var4)) {
               NETWORK.put(var4, var1);
            }
         }
      }

      NETWORK.values().removeIf(var2 -> var1 - var2 > 300000L);
      SIZES.values().removeIf(var2 -> var1 - var2.at() > 1800000L);
   }

   static Set<String> extras(Set<String> var0, Set<String> var1, int var2) {
      int var3 = var0.size() - var2;
      if (var3 > 0 && !(var1.size() < var2 * 0.6F)) {
         HashSet<String> var4 = new HashSet<>(var0);
         var4.removeAll(var1);
         return var4.size() <= var3 + var3 / 5 ? var4 : Set.of();
      } else {
         return Set.of();
      }
   }

   private static int cap(long var0) {
      int var2 = Integer.MAX_VALUE;
      int var3 = 0;

      for (q.l var5 : SIZES.values()) {
         if (var0 - var5.at() <= 1800000L) {
            var2 = Math.min(var2, var5.size());
            var3++;
         }
      }

      return var3 >= 3 ? Math.max(85, var2) : 85;
   }

   private static Set<String> network(long var0) {
      HashSet var2 = new HashSet();
      NETWORK.forEach((var3, var4) -> {
         if (var0 - var4 <= 300000L) {
            var2.add(var3);
         }
      });
      return var2;
   }

   boolean ready() {
      return this.ready;
   }

   boolean local(String var1) {
      return this.last.size() > this.cap && this.locals.contains(var1) && this.last.contains(var1);
   }

   Set<String> locals() {
      HashSet var1 = new HashSet();

      for (String var3 : this.locals) {
         if (this.local(var3)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   int unnamed() {
      return this.ready ? Math.max(0, this.last.size() - this.added.size() - this.cap - this.locals().size()) : 0;
   }

   String diag(long var1) {
      return this.last.size()
         + " staff and media listed, "
         + Math.max(0, this.last.size() - this.cap)
         + " over the cap of "
         + this.cap
         + ", "
         + this.locals().size()
         + " named, "
         + this.unnamed()
         + " not; "
         + network(var1).size()
         + " known of the network"
         + (this.ready ? "" : ", not complete yet");
   }

   static void forget() {
      NETWORK.clear();
      SIZES.clear();
   }

   private record l(int size, long at) {
   }
}
