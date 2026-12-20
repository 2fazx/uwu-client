package dev.uwuclient.o4;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.d;
import dev.uwuclient.opt.EnumValues;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_742;

public final class p {
   static final long CHECKED_MS = 1800000L;
   static final long FADE_FROM_MS = 600000L;
   static final int SERVER_MAX = 1000;
   static final int LOOK = 50;
   private static final long API_EVERY_MS = 20000L;
   private static final long API_GAP_MS = 700L;
   private static final long API_FRESH_MS = 90000L;
   private static final long API_PAUSE_MS = 30000L;
   private final List<String> names;
   private final Set<String> keys = new HashSet<>();
   private final Set<o.l> regions;
   private final Set<o.p> pool;
   private final Map<o.p, Long> checked = new HashMap<>();
   private int rounds;
   private int ticks;
   private final Map<String, p.b> tips = new HashMap<>();
   private final ConcurrentLinkedQueue<p.w> arrived = new ConcurrentLinkedQueue<>();
   private int inFlight;
   private long nextAsk;
   private long pauseUntil;
   private int failures;
   private boolean refused;
   private final Set<String> told = new HashSet<>();
   private String lastKey = "";

   public p(Collection<String> var1, Collection<o.l> var2) {
      ArrayList var3 = new ArrayList();

      for (String var5 : var1) {
         String var6 = var5.strip();
         if (!var6.isEmpty() && this.keys.add(var6.toLowerCase(Locale.ROOT))) {
            var3.add(var6);
            this.tips.put(var6.toLowerCase(Locale.ROOT), new p.b(var6));
         }
      }

      this.names = List.copyOf(var3);
      EnumSet var7 = EnumSet.noneOf(o.l.class);

      for (o.l var9 : var2) {
         if (var9.hasRtp()) {
            var7.add(var9);
         }
      }

      this.regions = Set.copyOf(var7);
      this.pool = Set.copyOf(pool(var7));
   }

   public static List<o.l> searchable() {
      ArrayList var0 = new ArrayList();

      for (o.l var4 : (o.l[])((o.l[])EnumValues.values(o.l.class))) {
         if (var4.hasRtp()) {
            var0.add(var4);
         }
      }

      return var0;
   }

   static Set<o.p> pool(Collection<o.l> var0) {
      LinkedHashSet var1 = new LinkedHashSet();

      for (o.p var3 : o.all()) {
         if (var0.contains(var3.region())) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public List<String> names() {
      return this.names;
   }

   public Set<o.l> regions() {
      return this.regions;
   }

   public int size() {
      return this.pool.size();
   }

   public int looked(long var1) {
      int var3 = 0;

      for (Entry var5 : this.checked.entrySet()) {
         if (this.pool.contains(var5.getKey()) && var1 - (Long)var5.getValue() < 1800000L) {
            var3++;
         }
      }

      return var3;
   }

   public int rounds() {
      return this.rounds;
   }

   public Set<o.p> aimed(long var1) {
      LinkedHashSet var3 = new LinkedHashSet();

      for (p.b var5 : this.tips.values()) {
         if (var5.status == z.r.FOUND && var5.goliath != null && var5.goliath.region().hasRtp() && var1 - var5.answered < 90000L) {
            var3.add(var5.goliath);
         }
      }

      return var3;
   }

   public Set<o.p> picks(long var1) {
      Set var3 = this.aimed(var1);
      if (!var3.isEmpty()) {
         return var3;
      } else {
         if (this.looked(var1) >= this.pool.size()) {
            this.checked.keySet().removeAll(this.pool);
            this.rounds++;
            qo.LOGGER.info("Find players: every goliath of {} looked at, round {}", this.regions, this.rounds + 1);
         }

         return picks(this.pool, this.checked, var1);
      }
   }

   static Set<o.p> picks(Set<o.p> var0, Map<o.p, Long> var1, long var2) {
      LinkedHashSet var4 = new LinkedHashSet();

      for (o.p var6 : var0) {
         Long var7 = (Long)var1.get(var6);
         if (var7 == null || var2 - var7 >= 1800000L) {
            var4.add(var6);
         }
      }

      return (Set<o.p>)(var4.isEmpty() ? var0 : var4);
   }

   public void looked(o.p var1, long var2) {
      this.checked.put(var1, var2);
   }

   public boolean lookedAt(o.p var1, long var2) {
      Long var4 = this.checked.get(var1);
      return var4 != null && var2 - var4 < 1800000L;
   }

   public long lookedAgo(o.p var1, long var2) {
      Long var4 = this.checked.get(var1);
      return var4 != null && var2 - var4 < 1800000L ? Math.max(0L, var2 - var4) : -1L;
   }

   public float struck(o.p var1, long var2) {
      return struck(this.lookedAgo(var1, var2));
   }

   static float struck(long var0) {
      if (var0 >= 0L && var0 < 1800000L) {
         return var0 <= 600000L ? 1.0F : 1.0F - 0.6F * (float)(var0 - 600000L) / 1200000.0F;
      } else {
         return 0.0F;
      }
   }

   public boolean samePlayers(p var1) {
      return var1 != null && var1.keys.equals(this.keys);
   }

   public boolean samePlayers(Collection<String> var1) {
      HashSet var2 = new HashSet();

      for (String var4 : var1) {
         String var5 = var4.strip();
         if (!var5.isEmpty()) {
            var2.add(var5.toLowerCase(Locale.ROOT));
         }
      }

      return var2.equals(this.keys);
   }

   public void carryOver(p var1, long var2) {
      if (var1 != null && var1 != this && this.samePlayers(var1)) {
         for (Entry var5 : var1.checked.entrySet()) {
            if (var2 - (Long)var5.getValue() < 1800000L) {
               this.checked.merge((o.p)var5.getKey(), (Long)var5.getValue(), Math::max);
            }
         }

         this.rounds = Math.max(this.rounds, var1.rounds);
      }
   }

   public int struckCount(long var1) {
      int var3 = 0;

      for (Long var5 : this.checked.values()) {
         if (var1 - var5 < 1800000L) {
            var3++;
         }
      }

      return var3;
   }

   public p.h look(class_310 var1, o.p var2, boolean var3) {
      if (!var3 && ++this.ticks % 4 != 0) {
         return null;
      } else {
         class_638 var4 = var1.field_1687;
         if (var4 != null && var1.field_1724 != null) {
            String var5 = var1.field_1724.method_7334().name().toLowerCase(Locale.ROOT);

            for (class_742 var7 : var4.method_18456()) {
               if (var7 != var1.field_1724) {
                  String var8 = var7.method_7334().name();
                  if (var8 != null && this.wanted(var8.toLowerCase(Locale.ROOT), var5)) {
                     return new p.h(var8, p.f.NEAR, (float)Math.sqrt(var7.method_5858(var1.field_1724)), var2);
                  }
               }
            }

            class_634 var12 = var1.method_1562();
            if (var12 != null) {
               ArrayList var13 = new ArrayList();
               ArrayList var15 = new ArrayList();

               for (class_640 var10 : var12.method_2880()) {
                  String var11 = var10.method_2966().name();
                  if (var11 != null) {
                     var13.add(var11);
                  }
               }

               for (class_640 var21 : var12.method_45732()) {
                  String var23 = var21.method_2966().name();
                  if (var23 != null) {
                     var15.add(var23);
                  }
               }

               String var19 = onServer(var13, var15, this.keys, var5);
               if (var19 != null) {
                  return new p.h(var19, p.f.SERVER, 0.0F, var2);
               }
            }

            dev.uwuclient.o4.f var14 = k.currentWatch();
            if (var14 != null && var2 != null && var2.equals(var14.goliath())) {
               for (dev.uwuclient.o4.f.d var20 : var14.members()) {
                  if (var20.how() == dev.uwuclient.o4.f.v.LIST && this.wanted(var20.key(), var5)) {
                     return new p.h(var20.name(), p.f.LIST, 0.0F, var2);
                  }
               }
            }

            if (var2 != null) {
               long var17 = System.currentTimeMillis();

               for (p.b var24 : this.tips.values()) {
                  if (var24.status == z.r.FOUND && var2.equals(var24.goliath) && var17 - var24.answered < 90000L) {
                     return new p.h(var24.name, p.f.API, 0.0F, var2);
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      }
   }

   private boolean wanted(String var1, String var2) {
      return this.keys.contains(var1) && !var1.equals(var2);
   }

   static String onServer(Collection<String> var0, Collection<String> var1, Set<String> var2, String var3) {
      HashSet var4 = new HashSet();

      for (String var6 : var1) {
         var4.add(var6.toLowerCase(Locale.ROOT));
      }

      int var10 = 0;
      String var11 = null;

      for (String var8 : var0) {
         String var9 = var8.toLowerCase(Locale.ROOT);
         if (!var4.contains(var9) && !var9.equals(var3)) {
            var10++;
            if (var11 == null && var2.contains(var9)) {
               var11 = var8;
            }
         }
      }

      return var10 <= 1000 ? var11 : null;
   }

   public String known(class_310 var1) {
      class_634 var2 = var1.method_1562();
      if (var2 == null) {
         return "no connection";
      } else {
         HashSet var3 = new HashSet();

         for (class_640 var5 : var2.method_45732()) {
            String var6 = var5.method_2966().name();
            if (var6 != null) {
               var3.add(var6.toLowerCase(Locale.ROOT));
            }
         }

         int var9 = 0;
         ArrayList var10 = new ArrayList();

         for (class_640 var7 : var2.method_2880()) {
            var9++;
            String var8 = var7.method_2966().name();
            if (var8 != null && this.keys.contains(var8.toLowerCase(Locale.ROOT))) {
               var10.add(var8 + (var3.contains(var8.toLowerCase(Locale.ROOT)) ? " (listed)" : " (not listed)"));
            }
         }

         return String.format(
            Locale.ROOT,
            "the server knows %d players, %d of them listed; %s",
            var9,
            var3.size(),
            var10.isEmpty() ? "none of the ones you look for" : "among them " + String.join(", ", var10)
         );
      }
   }

   public void api(long var1) {
      this.drain(var1);
      String var3 = y.GOLIATH_ATLAS.apiKey.get().strip();
      if (!var3.equals(this.lastKey)) {
         this.lastKey = var3;
         this.refused = false;
         this.failures = 0;
         this.pauseUntil = 0L;
      }

      if (!this.refused && z.looksLikeKey(var3) && var1 >= this.pauseUntil && var1 >= this.nextAsk && this.inFlight <= 0) {
         p.b var4 = null;

         for (p.b var6 : this.tips.values()) {
            if (!var6.inFlight && z.lookable(var6.name) && (var6.asked == 0L || var1 - var6.asked >= 20000L) && (var4 == null || var6.asked < var4.asked)) {
               var4 = var6;
            }
         }

         if (var4 != null) {
            var4.asked = var1;
            var4.inFlight = true;
            this.inFlight++;
            this.nextAsk = var1 + 700L;
            String var7 = var4.name.toLowerCase(Locale.ROOT);
            z.lookup(var3, var4.name).thenAccept(var2 -> this.arrived.add(new p.w(var7, var2)));
         }
      }
   }

   private void drain(long var1) {
      p.w var3;
      while ((var3 = this.arrived.poll()) != null) {
         this.inFlight = Math.max(0, this.inFlight - 1);
         p.b var4 = this.tips.get(var3.key());
         if (var4 != null) {
            var4.inFlight = false;
            z.h var5 = var3.answer();
            switch (var5.status()) {
               case FOUND:
               case OFFLINE:
                  this.failures = 0;
                  var4.answered = var1;
                  var4.status = var5.status();
                  var4.location = var5.location();
                  o.p var6 = var4.goliath;
                  var4.goliath = o.find(var5.location());
                  this.tell(var4, var6);
                  break;
               case REFUSED:
                  if (!this.refused) {
                     this.refused = true;
                     d.push("Find players", "Donut SMP refused the API key; make a new one with /api", "key-round", false);
                  }
                  break;
               case LIMITED:
                  this.pauseUntil = var1 + 30000L;
                  var4.asked = 0L;
                  break;
               case FAILED:
                  if (++this.failures >= 3) {
                     this.pauseUntil = var1 + 30000L;
                  }
            }
         }
      }
   }

   private void tell(p.b var1, o.p var2) {
      String var3 = "Find players";
      if (var1.status == z.r.OFFLINE) {
         if (this.told.add("offline:" + var1.name.toLowerCase(Locale.ROOT))) {
            d.push(var3, B0.m50("Donut SMP's API: " + var1.name + " isn't online"), "user-x", false);
         }
      } else {
         this.told.remove("offline:" + var1.name.toLowerCase(Locale.ROOT));
         o.p var4 = var1.goliath;
         if (var4 != null && !var4.equals(var2)) {
            if (!var4.region().hasRtp()) {
               if (this.told.add("europe:" + var1.name.toLowerCase(Locale.ROOT))) {
                  d.push(var3, B0.m50(var1.name + " is on " + var4.label() + ": no /rtp goes there"), "circle-alert", false);
               }
            } else {
               d.push(var3, B0.m50("Donut SMP's API: " + var1.name + " is on " + var4.label()), "map-pin", true);
               qo.LOGGER.info("Find players: the API puts {} on {}", var1.name, var4.label());
            }
         }
      }
   }

   String state(long var1) {
      ArrayList var3 = new ArrayList();

      for (p.b var5 : this.tips.values()) {
         var3.add(var5.name + "=" + (var5.status == null ? "-" : var5.status + (var5.goliath != null ? "@" + var5.goliath.label() : "")));
      }

      return String.format(
         Locale.ROOT,
         "looking for %s in %s: %d of %d looked at, round %d, aimed %s, api %s",
         this.names,
         this.regions,
         this.looked(var1),
         this.pool.size(),
         this.rounds + 1,
         this.aimed(var1),
         var3
      );
   }

   private static final class b {
      final String name;
      long asked;
      long answered;
      boolean inFlight;
      z.r status;
      String location;
      o.p goliath;

      b(String var1) {
         this.name = var1;
      }
   }

   public static enum f {
      NEAR,
      SERVER,
      API,
      LIST;
   }

   public record h(String name, p.f proof, float distance, o.p goliath) {
   }

   private record w(String key, z.h answer) {
   }
}
