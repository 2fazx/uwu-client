package dev.uwuclient.ot;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public final class a {
   static final double TRAIL_SECONDS = 600.0;
   static final int MAX_FORGOTTEN = 40000;
   static final int MAX_TRAIL = 50000;
   private final Map<Long, Double> arrived = new HashMap<>();
   private final LinkedHashMap<Long, Double> forgotten = new LinkedHashMap<>();
   private final Set<Long> trail = new HashSet<>();

   public static long key(int var0, int var1) {
      return var0 & 4294967295L | (var1 & 4294967295L) << 32;
   }

   public static int keyX(long var0) {
      return (int)var0;
   }

   public static int keyZ(long var0) {
      return (int)(var0 >>> 32);
   }

   public void clear() {
      this.arrived.clear();
      this.forgotten.clear();
      this.trail.clear();
   }

   public void arrive(int var1, int var2, double var3) {
      long var5 = key(var1, var2);
      Double var7 = this.forgotten.remove(var5);
      if (var7 != null && var3 - var7 < 600.0) {
         this.trail.add(var5);
      }

      this.arrived.putIfAbsent(var5, var3);
      Iterator<Entry<Long, Double>> var8 = this.forgotten.entrySet().iterator();

      while (var8.hasNext() && (!(var3 - var8.next().getValue() <= 600.0) || this.forgotten.size() > 40000)) {
         var8.remove();
      }

      if (this.trail.size() > 50000) {
         this.trail.clear();
      }
   }

   public void forget(int var1, int var2, double var3) {
      long var5 = key(var1, var2);
      if (this.arrived.remove(var5) != null) {
         this.forgotten.remove(var5);
         this.forgotten.put(var5, var3);
      }
   }

   int forgottenCount() {
      return this.forgotten.size();
   }

   public double arrivedAt(int var1, int var2) {
      Double var3 = this.arrived.get(key(var1, var2));
      return var3 == null ? Double.NaN : var3;
   }

   public boolean held(int var1, int var2) {
      return this.arrived.containsKey(key(var1, var2));
   }

   public boolean nearTrail(int var1, int var2, int var3) {
      if (this.trail.isEmpty()) {
         return false;
      } else {
         for (int var4 = -var3; var4 <= var3; var4++) {
            for (int var5 = -var3; var5 <= var3; var5++) {
               if (this.trail.contains(key(var1 + var5, var2 + var4))) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public int size() {
      return this.arrived.size();
   }
}
