package dev.uwuclient.o4;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ec.i;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_1068;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4844;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;

public final class k {
   private static final long GAP_MS = 450L;
   private static final int IN_FLIGHT = 2;
   private static final long LIMITED_MS = 30000L;
   private static final long FAILING_MS = 12000L;
   private static final int UNLISTED_SLOWER = 3;
   private static final long SNAPSHOT_MS = 250L;
   private static final long SUMMARY_MS = 60000L;
   private static final k.r SELF = new k.r();
   private static final String SELF_KEY = " you";
   private static final long SELF_DELAY = 3000L;
   private static final long SELF_RETRY = 8000L;
   private static final int SELF_TRIES = 4;
   private static final int ROSTER_SETTLE = 100;
   private static class_634 rosterConnection;
   private static int rosterFrom;
   private static boolean rosterRead;
   private static final Map<String, k.b> KNOWN = new LinkedHashMap<>();
   private static final Map<String, k.v> LOOKUPS = new HashMap<>();
   private static final ConcurrentLinkedQueue<k.d> ARRIVED = new ConcurrentLinkedQueue<>();
   private static final f OWN = new f();
   private static boolean ownTicking;
   private static f watch;
   private static boolean running;
   private static int ticks;
   private static int inFlight;
   private static long nextAt;
   private static long pauseUntil;
   private static String lastKey = "";
   private static boolean refused;
   private static boolean limited;
   private static int failures;
   private static long lastAnswer;
   private static long firstAsk;
   private static k.e snapshot = k.e.EMPTY;
   private static long snapshotAt;
   private static long summaryAt;
   private static int askedSinceSummary;
   private static final List<k.t> DEV = new ArrayList<>();
   private static boolean devLive;
   private static boolean names;
   private static int noPlace;
   private static final int NO_PLACE = 12;

   private k() {
   }

   public static k.e snapshot() {
      return snapshot;
   }

   public static k.m feed() {
      if (devLive) {
         return k.m.LIVE;
      } else {
         String var0 = key();
         if (var0.isEmpty()) {
            return k.m.NO_KEY;
         } else if (!z.looksLikeKey(var0)) {
            return k.m.BAD_KEY;
         } else if (refused) {
            return k.m.REFUSED;
         } else {
            long var1 = System.currentTimeMillis();
            if (limited && var1 < pauseUntil) {
               return k.m.LIMITED;
            } else if (failures >= 3) {
               return k.m.FAILING;
            } else {
               return lastAnswer == 0L ? k.m.WAITING : k.m.LIVE;
            }
         }
      }
   }

   public static long lastAnswer() {
      return devLive ? System.currentTimeMillis() - 4000L : lastAnswer;
   }

   public static int known() {
      int var0 = 0;

      for (k.b var2 : KNOWN.values()) {
         if (var2.listed) {
            var0++;
         }
      }

      return Math.max(var0, DEV.size());
   }

   public static o.p here() {
      f var0 = watch;
      return var0 != null ? var0.goliath() : null;
   }

   private static String key() {
      return h.API_KEY.get().strip();
   }

   static boolean placeful(String var0) {
      return var0 != null && (var0.chars().anyMatch(Character::isDigit) || o.find(var0) != null);
   }

   private static void heard(String var0) {
      if (!names && var0 != null) {
         if (placeful(var0)) {
            names = true;
         } else if (++noPlace == 12) {
            qo.LOGGER.info("Goliath Checker: Donut SMP's API only says '{}', no goliath: who is on yours comes from the player list", var0);
         }
      }
   }

   public static boolean placeless() {
      return !names && noPlace >= 12;
   }

   public static boolean inUse() {
      if (running && names) {
         k.m var0 = feed();
         return var0 == k.m.WAITING || var0 == k.m.LIVE || var0 == k.m.LIMITED;
      } else {
         return false;
      }
   }

   public static float coverage(long var0) {
      if (!rosterRead) {
         return 0.0F;
      } else {
         int var2 = 0;
         int var3 = 0;

         for (k.b var5 : KNOWN.values()) {
            if (var5.listed) {
               var2++;
               k.v var6 = LOOKUPS.get(var5.key);
               if (var6 != null && var6.status != null && var0 - var6.answered <= stale(var5)) {
                  var3++;
               }
            }
         }

         return var2 == 0 ? 1.0F : (float)var3 / var2;
      }
   }

   public static boolean selfKnown(o.p var0) {
      return var0 != null && var0.equals(SELF.at) && SELF.location != null;
   }

   public static f.j word(String var0, o.p var1, long var2) {
      if (running && var1 != null) {
         k.b var4 = KNOWN.get(var0);
         k.v var5 = LOOKUPS.get(var0);
         if (var4 == null || var5 == null || var5.status == null || var2 - var5.answered > stale(var4) || var4.leftAt > var5.answered) {
            return null;
         } else if (var5.status == z.r.FOUND && !names) {
            return null;
         } else if (var5.status == z.r.OFFLINE) {
            return new f.j(f.w.OFFLINE, var5.answered);
         } else {
            boolean var6 = sameGoliath(var5.location, var5.goliath, mine(var1), SELF.named, var1);
            return new f.j(var6 ? f.w.HERE : f.w.ELSEWHERE, var5.answered);
         }
      } else {
         return null;
      }
   }

   public static List<k.q> placedOn(o.p var0, long var1) {
      if (running && var0 != null) {
         ArrayList var3 = new ArrayList();

         for (k.b var5 : KNOWN.values()) {
            f.j var6 = word(var5.key, var0, var1);
            if (var6 != null && var6.says() == f.w.HERE) {
               k.v var7 = LOOKUPS.get(var5.key);
               var3.add(
                  new k.q(
                     var5.key,
                     var5.name,
                     var5.role,
                     var5.rank,
                     var5.label,
                     var5.skin,
                     var5.color,
                     var5.listed,
                     var7 != null && var7.location != null ? var7.location : "",
                     var6.at()
                  )
               );
            }
         }

         return var3;
      } else {
         return List.of();
      }
   }

   static boolean sameGoliath(String var0, o.p var1, String var2, o.p var3, o.p var4) {
      if (var0 == null || var4 == null) {
         return false;
      } else if (var2 == null) {
         return var4.equals(var1);
      } else {
         String var5 = compact(var0);
         String var6 = compact(var2);
         return var5.equals(var6) && var6.chars().anyMatch(Character::isDigit) ? true : var3 != null && var3.equals(var1);
      }
   }

   private static String compact(String var0) {
      return var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
   }

   private static String mine(o.p var0) {
      return var0 != null && var0.equals(SELF.at) ? SELF.location : null;
   }

   private static long stale(k.b var0) {
      long var1 = (long)(y.GOLIATH_ATLAS.refresh.get() * 1000.0) * (var0.listed ? 1 : 3);
      return var1 * 2L + 30000L;
   }

   public static String diag(o.p var0, long var1) {
      if (!running) {
         return "not running (" + feed() + ")";
      } else if (placeless()) {
         return feed() + ", names no goliaths";
      } else {
         String var3 = selfKnown(var0)
            ? "'" + SELF.location + "'" + (SELF.named != null ? " = " + SELF.named.label() : " (no goliath in it)")
            : "not known yet";
         return String.format(
            Locale.ROOT,
            "%s, %d%% of the listed looked up, %d on the roster, %d placed here, you at %s",
            feed(),
            Math.round(coverage(var1) * 100.0F),
            KNOWN.size(),
            placedOn(var0, var1).size(),
            var3
         );
      }
   }

   static f currentWatch() {
      return running ? watch : null;
   }

   static void tick(class_310 var0, boolean var1) {
      if (!var1) {
         if (running) {
            stop();
         }
      } else {
         running = true;
         ticks++;
         long var2 = System.currentTimeMillis();
         drain();
         watch(var0);
         self(var0, var2);
         if (ticks % 20 == 1) {
            roster(var0);
         }

         lookups();
         if (var2 - snapshotAt >= 250L) {
            snapshotAt = var2;
            snapshot = build(var2);
         }

         if (askedSinceSummary > 0 && var2 - summaryAt >= 60000L) {
            summary(var2);
         }
      }
   }

   private static void stop() {
      running = false;
      if (ownTicking) {
         OWN.clear();
         ownTicking = false;
      }

      watch = null;
      snapshot = k.e.EMPTY;
      snapshotAt = 0L;
      rosterRead = false;
      if (SELF.location != null) {
         SELF.before = SELF.location;
         SELF.beforeOn = SELF.at;
      }

      SELF.at = null;
      SELF.location = null;
      SELF.named = null;
      SELF.due = 0L;
      SELF.tries = 0;
   }

   private static void self(class_310 var0, long var1) {
      f var3 = watch;
      o.p var4 = var3 != null ? var3.goliath() : null;
      SELF.name = var0.field_1724 != null ? var0.field_1724.method_7334().name() : null;
      if (!Objects.equals(var4, SELF.at)) {
         if (SELF.location != null) {
            SELF.before = SELF.location;
            SELF.beforeOn = SELF.at;
         }

         SELF.at = var4;
         SELF.location = null;
         SELF.named = null;
         SELF.tries = 0;
         SELF.due = var4 != null ? var1 + 3000L : 0L;
      }
   }

   private static void watch(class_310 var0) {
      dev.uwuclient.o.i.z var1 = y.byId("goliath_checker") instanceof dev.uwuclient.o.i.z var2 ? var2 : null;
      if (var1 != null && var1.enabled()) {
         if (ownTicking) {
            OWN.clear();
            ownTicking = false;
         }

         watch = var1.watch();
      } else {
         OWN.tick(var0, true, true);
         OWN.takeReport();
         ownTicking = true;
         watch = OWN;
      }
   }

   private static void roster(class_310 var0) {
      class_634 var1 = var0.method_1562();
      class_638 var2 = var0.field_1687;
      if (var1 != null && var2 != null && var0.field_1724 != null) {
         if (var1 != rosterConnection) {
            rosterConnection = var1;
            rosterFrom = ticks;
         }

         if (ticks - rosterFrom >= 100 || !f.donut(var0)) {
            HashMap<String, String> var3 = new HashMap<>(B0.m107());
            var3.putAll(u.names(var0));
            HashSet var4 = new HashSet();
            if (f.donut(var0)) {
               String var5 = var0.field_1724 != null ? var0.field_1724.method_7334().name().toLowerCase(Locale.ROOT) : "";

               for (class_640 var7 : var1.method_45732()) {
                  String var8 = var7.method_2966().name();
                  if (var8 != null && !var8.toLowerCase(Locale.ROOT).equals(var5)) {
                     class_268 var9 = var2.method_8428().method_1164(var8);
                     l.h var10 = var9 != null ? l.parse(var9.method_1197()) : null;
                     int var11 = var7.method_62154();
                     int var12 = var10 != null && var10.rank() >= 0 ? var10.rank() : l.orderRank(var11);
                     class_2561 var13 = var9 != null ? var9.method_1144() : null;
                     class_2561 var14 = var7.method_2971();
                     l.r var15 = l.role(
                        var12,
                        l.orderRole(var11) == l.r.MEDIA,
                        var13 != null ? var13.getString() : null,
                        var14 != null ? l.before(var14.getString(), var8) : null
                     );
                     if (var15 != null) {
                        String var16 = var8.toLowerCase(Locale.ROOT);
                        k.b var17 = KNOWN.computeIfAbsent(var16, k.b::new);
                        var17.name = var8;
                        var17.role = var15;
                        var17.rank = var12;
                        var17.label = u.label(var15, var12, var8, var3);
                        var17.skin = var7.method_52810().comp_1626().comp_3627();
                        var17.color = f.markColor(var13, var14);
                        var17.listed = true;
                        var4.add(var16);
                     }
                  }
               }
            }

            for (Entry var19 : var3.entrySet()) {
               String var20 = ((String)var19.getKey()).toLowerCase(Locale.ROOT);
               if (!var4.contains(var20) && z.lookable(var20)) {
                  k.b var21 = KNOWN.computeIfAbsent(var20, k.b::new);
                  if (var21.listed) {
                     var21.leftAt = System.currentTimeMillis();
                     k.v var22 = LOOKUPS.get(var20);
                     if (var22 != null) {
                        var22.asked = 0L;
                     }
                  }

                  var21.role = l.r.STAFF;
                  var21.rank = -1;
                  var21.label = u.label(l.r.STAFF, -1, var21.name, var3);
                  var21.listed = false;
                  var21.skin = null;
               }
            }

            KNOWN.values().removeIf(var2x -> !var4.contains(var2x.key) && !var3.containsKey(var2x.key));
            LOOKUPS.keySet().retainAll(KNOWN.keySet());
            rosterRead = true;
         }
      }
   }

   private static void lookups() {
      String var0 = key();
      if (!var0.equals(lastKey)) {
         lastKey = var0;
         LOOKUPS.clear();
         refused = false;
         limited = false;
         failures = 0;
         lastAnswer = 0L;
         pauseUntil = 0L;
         names = false;
         noPlace = 0;
      }

      if (!placeless()) {
         if (!var0.isEmpty() && z.looksLikeKey(var0) && !refused) {
            if (!f.devDonut() || z.faked()) {
               long var1 = System.currentTimeMillis();
               if (var1 >= pauseUntil && var1 >= nextAt && inFlight < 2) {
                  if (SELF.due > 0L && var1 >= SELF.due && !SELF.asking && SELF.at != null && SELF.name != null && z.lookable(SELF.name)) {
                     SELF.due = 0L;
                     SELF.tries++;
                     SELF.asking = true;
                     SELF.askedFor = SELF.at;
                     inFlight++;
                     nextAt = var1 + 450L;
                     askedSinceSummary++;
                     z.lookup(var0, SELF.name).thenAccept(var0x -> ARRIVED.add(new k.d(" you", var0x)));
                  } else {
                     k.b var3 = due(var1);
                     if (var3 != null) {
                        k.v var4 = LOOKUPS.computeIfAbsent(var3.key, var0x -> new k.v());
                        var4.asked = var1;
                        inFlight++;
                        nextAt = var1 + 450L;
                        if (firstAsk == 0L) {
                           firstAsk = var1;
                           summaryAt = var1;
                        }

                        askedSinceSummary++;
                        String var5 = var3.key;
                        z.lookup(var0, var3.name).thenAccept(var1x -> ARRIVED.add(new k.d(var5, var1x)));
                     }
                  }
               }
            }
         }
      }
   }

   private static k.b due(long var0) {
      long var2 = (long)(y.GOLIATH_ATLAS.refresh.get() * 1000.0);
      o.p var4 = SELF.at;
      String var5 = mine(var4);
      k.b var6 = null;
      long var7 = Long.MAX_VALUE;

      for (k.b var10 : KNOWN.values()) {
         if (z.lookable(var10.name)) {
            k.v var11 = LOOKUPS.get(var10.key);
            long var12 = var11 == null ? -1L : var11.asked;
            long var14 = var10.listed ? var2 : var2 * 3L;
            if (var11 != null && var11.status == z.r.FOUND && sameGoliath(var11.location, var11.goliath, var5, SELF.named, var4)) {
               var14 = var2 / 2L;
            }

            if (var11 == null || var0 - var12 >= var14) {
               long var16 = var12 + (var10.listed ? 0 : 1);
               if (var16 < var7) {
                  var6 = var10;
                  var7 = var16;
               }
            }
         }
      }

      return var6;
   }

   private static void drain() {
      long var1 = System.currentTimeMillis();

      k.d var0;
      while ((var0 = ARRIVED.poll()) != null) {
         inFlight = Math.max(0, inFlight - 1);
         z.h var3 = var0.answer();
         if (var0.key().equals(" you")) {
            selfAnswer(var3, var1);
         } else {
            k.v var4 = LOOKUPS.get(var0.key());
            switch (var3.status()) {
               case FOUND:
               case OFFLINE:
                  failures = 0;
                  limited = false;
                  lastAnswer = var1;
                  heard(var3.location());
                  if (var4 != null) {
                     var4.answered = var1;
                     var4.status = var3.status();
                     var4.location = var3.location();
                     var4.rank = var3.rank();
                     var4.goliath = o.find(var3.location());
                  }

                  k.b var5 = KNOWN.get(var0.key());
                  if (var5 != null && var3.status() == z.r.FOUND && var3.name().equalsIgnoreCase(var5.name)) {
                     var5.name = var3.name();
                  }
                  break;
               case REFUSED:
                  if (!refused) {
                     refused = true;
                     qo.LOGGER.warn("Goliath Atlas: Donut SMP refused the API key; make a new one with /api in the game");
                  }
                  break;
               case LIMITED:
                  limited = true;
                  pauseUntil = var1 + 30000L;
                  if (var4 != null) {
                     var4.asked = 0L;
                  }
                  break;
               case FAILED:
                  if (++failures >= 3) {
                     pauseUntil = var1 + 12000L;
                  }

                  if (var4 != null) {
                     var4.asked = var1 - (long)(y.GOLIATH_ATLAS.refresh.get() * 1000.0) + 15000L;
                  }
            }
         }
      }
   }

   private static void selfAnswer(z.h var0, long var1) {
      SELF.asking = false;
      boolean var3 = SELF.at != null && SELF.at.equals(SELF.askedFor);
      switch (var0.status()) {
         case FOUND:
            failures = 0;
            limited = false;
            lastAnswer = var1;
            String var4 = var0.location();
            if (!var3 || var4 == null) {
               return;
            }

            boolean var5 = SELF.before != null && !SELF.at.equals(SELF.beforeOn) && compact(var4).equals(compact(SELF.before));
            heard(var4);
            boolean var6 = placeful(var4);
            if (!var5 && var6) {
               SELF.location = var4;
               SELF.named = o.find(var4);
               qo.LOGGER
                  .info(
                     "Goliath Checker: Donut SMP's API says you are at '{}' (the map: {}; that reads as {})",
                     new Object[]{var4, SELF.at.label(), SELF.named != null ? SELF.named.label() : "no goliath"}
                  );
               break;
            }

            if (SELF.tries < 4) {
               SELF.due = var1 + 8000L;
            } else {
               qo.LOGGER
                  .info(
                     "Goliath Checker: Donut SMP's API still says you are at '{}' after {} tries; on {} the map's names decide",
                     new Object[]{var4, SELF.tries, SELF.at.label()}
                  );
            }

            return;
         case OFFLINE:
            failures = 0;
            limited = false;
            lastAnswer = var1;
            if (var3 && SELF.tries < 4) {
               SELF.due = var1 + 8000L;
            }
            break;
         case REFUSED:
            if (!refused) {
               refused = true;
               qo.LOGGER.warn("Goliath Atlas: Donut SMP refused the API key; make a new one with /api in the game");
            }
            break;
         case LIMITED:
            limited = true;
            pauseUntil = var1 + 30000L;
            if (var3) {
               SELF.tries = Math.max(0, SELF.tries - 1);
               SELF.due = var1 + 30000L;
            }
            break;
         case FAILED:
            if (++failures >= 3) {
               pauseUntil = var1 + 12000L;
            }

            if (var3 && SELF.tries < 4) {
               SELF.due = var1 + 8000L;
            }
      }
   }

   private static k.e build(long var0) {
      h var2 = y.GOLIATH_ATLAS;
      boolean var3 = var2.staff.enabled();
      boolean var4 = var2.media.enabled();
      LinkedHashMap<String, k.t> var5 = new LinkedHashMap<>();
      f var6 = watch;
      o.p var7 = var6 != null ? var6.goliath() : null;
      if (var6 != null && var7 != null) {
         for (f.d var9 : var6.members()) {
            boolean var10 = var9.how() == f.v.API;
            var5.put(
               var9.key(),
               new k.t(
                  var9.key(),
                  var9.name(),
                  var9.shown(),
                  var9.role(),
                  var9.rank(),
                  var9.label(),
                  var9.skin(),
                  var9.color(),
                  var9.friend(),
                  var10 ? k.w.API : k.w.HERE,
                  var9.seen(),
                  var7,
                  "",
                  var10 ? null : var9.how()
               )
            );
         }
      }

      for (k.b var18 : KNOWN.values()) {
         if (!var5.containsKey(var18.key)) {
            k.v var21 = LOOKUPS.get(var18.key);
            if (var21 != null && var21.status == z.r.FOUND) {
               o.p var11 = var21.goliath;
               if (var7 != null && mine(var7) != null) {
                  if (sameGoliath(var21.location, var21.goliath, mine(var7), SELF.named, var7)) {
                     var11 = var7;
                  } else if (var7.equals(var11)) {
                     var11 = null;
                  }
               }

               var5.put(
                  var18.key,
                  new k.t(
                     var18.key,
                     var18.name,
                     dev.uwuclient.i.c.plain(var18.name),
                     var18.role,
                     var18.rank,
                     var18.label,
                     var18.skin,
                     var18.color,
                     i.is(null, var18.name),
                     k.w.API,
                     var21.answered,
                     var11,
                     var21.location != null ? var21.location : "",
                     null
                  )
               );
            }
         }
      }

      for (k.t var19 : DEV) {
         var5.putIfAbsent(var19.key(), var19);
      }

      HashMap<o.p, List<k.t>> var17 = new HashMap<>();
      ArrayList<k.t> var20 = new ArrayList<>();
      int var22 = 0;
      int var23 = 0;

      for (k.t var13 : var5.values()) {
         if ((var13.role() != l.r.STAFF || var3) && (var13.role() != l.r.MEDIA || var4)) {
            if (var13.goliath() != null) {
               var17.computeIfAbsent(var13.goliath(), var0x -> new ArrayList<>()).add(var13);
            } else {
               var20.add(var13);
            }

            if (var13.role() == l.r.STAFF) {
               var22++;
            } else if (var13.role() == l.r.MEDIA) {
               var23++;
            }
         }
      }

      Comparator<k.t> var24 = Comparator.comparing(k.t::role).thenComparingInt(var0x -> var0x.rank() < 0 ? 99 : var0x.rank()).thenComparing(k.t::key);

      for (List<k.t> var14 : var17.values()) {
         var14.sort(var24);
      }

      var20.sort(var24);
      ArrayList<o.p> var26 = new ArrayList<>(var17.keySet());
      var26.sort(
         Comparator.<o.p>comparingInt(var1 -> -var17.get(var1).size())
            .thenComparingInt(var1 -> -(int)var17.get(var1).stream().filter(var0xx -> var0xx.role() == l.r.STAFF).count())
            .thenComparing(var0x -> var0x.region().ordinal() * 1000 + var0x.number())
      );
      HashMap<o.p, List<k.t>> var27 = new HashMap<>();
      var17.forEach((var1, var2x) -> var27.put(var1, List.copyOf(var2x)));
      return new k.e(Map.copyOf(var27), List.copyOf(var20), List.copyOf(var26), var22, var23);
   }

   private static void summary(long var0) {
      summaryAt = var0;
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;
      LinkedHashSet var5 = new LinkedHashSet();
      LinkedHashSet var6 = new LinkedHashSet();
      EnumMap<o.l, Integer> var7 = new EnumMap<>(o.l.class);

      for (k.v var9 : LOOKUPS.values()) {
         if (var9.answered >= var0 - 180000L) {
            if (var9.status == z.r.FOUND) {
               var2++;
               if (var9.goliath != null) {
                  var3++;
                  var7.merge(var9.goliath.region(), 1, Integer::sum);
               }

               if (var9.location != null && var5.size() < 6) {
                  var5.add(var9.location);
               }

               if (var9.rank != null && var6.size() < 4) {
                  var6.add(var9.rank);
               }
            } else if (var9.status == z.r.OFFLINE) {
               var4++;
            }
         }
      }

      qo.LOGGER
         .info(
            "Goliath Atlas: {} lookups in the last minute, {} known; online {} ({} on a goliath, by region {}), offline {}; feed {}; places as the API writes them {}, ranks {}",
            new Object[]{askedSinceSummary, KNOWN.size(), var2, var3, var7, var4, feed(), var5, var6}
         );
      askedSinceSummary = 0;
   }

   static void devPerson(String var0, l.r var1, int var2, o.p var3, k.w var4) {
      String var5 = var0.toLowerCase(Locale.ROOT);
      DEV.removeIf(var1x -> var1x.key().equals(var5));
      UUID var6 = class_4844.method_43344(var0);
      class_2960 var7 = class_1068.method_4648(var6).comp_1626().comp_3627();
      long var8 = System.currentTimeMillis() - (var4 == k.w.API ? '鱀' : 0);
      DEV.add(new k.t(var5, var0, var0, var1, var2, l.title(var2, var1), var7, 0, false, var4, var8, var3, var3.label(), var4 == k.w.HERE ? f.v.NEAR : null));
      devLive = true;
      snapshotAt = 0L;
   }

   static void devClear() {
      DEV.clear();
      devLive = false;
      snapshotAt = 0L;
   }

   static void devAskNow() {
      for (k.v var1 : LOOKUPS.values()) {
         var1.asked = 0L;
      }

      nextAt = 0L;
      pauseUntil = 0L;
      if (SELF.at != null) {
         SELF.due = System.currentTimeMillis();
         SELF.tries = 0;
      }
   }

   static String devApi() {
      long var0 = System.currentTimeMillis();
      StringBuilder var2 = new StringBuilder();

      for (k.b var4 : KNOWN.values()) {
         k.v var5 = LOOKUPS.get(var4.key);
         f.j var6 = word(var4.key, SELF.at, var0);
         var2.append(' ')
            .append(var4.name)
            .append(var4.listed ? "" : "(unlisted)")
            .append('=')
            .append(var5 != null && var5.status != null ? (var5.status == z.r.FOUND ? "'" + var5.location + "'" : var5.status.name()) : "-")
            .append(var6 != null ? ":" + var6.says() : "");
      }

      return String.format(
         Locale.ROOT,
         "running %s, feed %s, in use %s, you %s at %s (tries %d), coverage %.2f;%s",
         running,
         feed(),
         inUse(),
         SELF.at != null ? SELF.at.label() : "nowhere",
         SELF.location != null ? "'" + SELF.location + "'" : "?",
         SELF.tries,
         coverage(var0),
         var2
      );
   }

   static String state() {
      return String.format(
         Locale.ROOT,
         "running %s, feed %s, roster %d (listed %d), lookups %d, in flight %d, here %s, on the map %d staff %d media",
         running,
         feed(),
         KNOWN.size(),
         known(),
         LOOKUPS.size(),
         inFlight,
         here(),
         snapshot.staff(),
         snapshot.media()
      );
   }

   private static final class b {
      final String key;
      String name;
      l.r role = l.r.STAFF;
      int rank = -1;
      String label = "Staff";
      class_2960 skin;
      int color;
      boolean listed;
      long leftAt;

      b(String var1) {
         this.key = var1;
         this.name = var1;
      }
   }

   private record d(String key, z.h answer) {
   }

   public record e(Map<o.p, List<k.t>> byGoliath, List<k.t> elsewhere, List<o.p> busiest, int staff, int media) {
      static final k.e EMPTY = new k.e(Map.of(), List.of(), List.of(), 0, 0);

      public List<k.t> on(o.p var1) {
         return this.byGoliath.getOrDefault(var1, List.of());
      }

      public int count(o.l var1, l.r var2) {
         int var3 = 0;

         for (Entry<o.p, List<k.t>> var5 : this.byGoliath.entrySet()) {
            if (((o.p)var5.getKey()).region() == var1) {
               for (k.t var7 : var5.getValue()) {
                  if (var2 == null || var7.role() == var2) {
                     var3++;
                  }
               }
            }
         }

         return var3;
      }
   }

   public static enum m {
      NO_KEY,
      BAD_KEY,
      WAITING,
      LIVE,
      REFUSED,
      LIMITED,
      FAILING;
   }

   public record q(String key, String name, l.r role, int rank, String label, class_2960 skin, int color, boolean listed, String where, long at) {
   }

   private static final class r {
      String name;
      o.p at;
      long due;
      int tries;
      boolean asking;
      o.p askedFor;
      String location;
      o.p named;
      String before;
      o.p beforeOn;
   }

   public record t(
      String key,
      String name,
      String shown,
      l.r role,
      int rank,
      String label,
      class_2960 skin,
      int color,
      boolean friend,
      k.w source,
      long at,
      o.p goliath,
      String where,
      f.v how
   ) {
   }

   private static final class v {
      long asked;
      long answered;
      z.r status;
      String location;
      String rank;
      o.p goliath;
   }

   public static enum w {
      API,
      HERE;
   }
}
