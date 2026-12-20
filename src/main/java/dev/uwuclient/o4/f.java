package dev.uwuclient.o4;

import dev.uwuclient.qo;
import dev.uwuclient.ec.i;
import dev.uwuclient.er.t;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.minecraft.class_1934;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_268;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5251;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_742;

public final class f {
   private static final int INTERVAL = 10;
   static final int SETTLE = 80;
   private static final int FIRST_READ = 20;
   static final long PROOF_MS = 600000L;
   static final int API_WAIT = 900;
   static final int SELF_WAIT = 240;
   static final float API_READY = 0.9F;
   private static final Pattern PLAYER_NAME = Pattern.compile("[.*!~+\\-]?[A-Za-z0-9_]{2,16}|[.*!~+\\-][A-Za-z0-9_][A-Za-z0-9_ ]{0,14}[A-Za-z0-9_]");
   private static final String CAMERA_TEXT = new String(Character.toChars(128249));
   private static final List<f.q> HEARD = new ArrayList<>();
   private static boolean listening;
   private List<f.d> members = List.of();
   private List<f.d> injected;
   private final Map<String, f.n> proofs = new HashMap<>();
   private final Map<String, Float> arrivals = new HashMap<>();
   private final dev.uwuclient.o4.q list = new dev.uwuclient.o4.q();
   private static final int LIST_WAIT = 240;
   private static final Set<String> TWICE = new LinkedHashSet<>();
   private class_634 connection;
   private class_638 level;
   private o.p goliath;
   private f.r place = f.r.NONE;
   private String reported = "";
   private int settle;
   private int sinceArrival;
   private int ticks;
   private float arrivedAt = -10.0F;
   private int staffHere;
   private int mediaHere;
   private f.g report;
   private int apiFrom = -1;
   private static boolean devDonut;

   public List<f.d> members() {
      return this.injected != null ? this.injected : this.members;
   }

   public f.r place() {
      return this.place;
   }

   public o.p goliath() {
      return this.goliath;
   }

   public boolean checking() {
      return this.injected == null
         && (this.place == f.r.GOLIATH || this.place == f.r.OFF_MAP || this.place == f.r.END)
         && (this.settle > 0 || !this.label().equals(this.reported));
   }

   public float checked() {
      float var1 = 1.0F - this.settle / 80.0F;
      if (this.place == f.r.GOLIATH && k.inUse()) {
         int var2 = this.sinceApi();
         float var3 = k.coverage(System.currentTimeMillis()) / 0.9F;
         float var4 = k.selfKnown(this.goliath) ? 1.0F : var2 / 240.0F;
         float var5 = Math.max(Math.min(var3, var4), var2 / 900.0F);
         return Math.min(var1, Math.min(1.0F, var5));
      } else {
         return var1;
      }
   }

   private int sinceApi() {
      return this.sinceArrival - Math.max(0, this.apiFrom);
   }

   public float arrivedAt() {
      return this.arrivedAt;
   }

   public int staffHere() {
      return this.staffHere;
   }

   public int mediaHere() {
      return this.mediaHere;
   }

   public int unnamed() {
      return this.injected == null && this.place == f.r.GOLIATH ? this.list.unnamed() : 0;
   }

   public f.g takeReport() {
      f.g var1 = this.report;
      this.report = null;
      return var1;
   }

   public void clear() {
      this.members = List.of();
      this.proofs.clear();
      this.arrivals.clear();
      this.list.arrive();
      this.connection = null;
      this.level = null;
      this.goliath = null;
      this.place = f.r.NONE;
      this.reported = "";
      this.settle = 0;
      this.ticks = 0;
      this.staffHere = this.mediaHere = 0;
      this.report = null;
      this.apiFrom = -1;
      listening = false;
      HEARD.clear();
   }

   public List<f.d> tick(class_310 var1, boolean var2, boolean var3) {
      class_634 var4 = var1.method_1562();
      class_638 var5 = var1.field_1687;
      if (var4 != null && var5 != null && var1.field_1724 != null) {
         listening = true;
         o.p var6 = null;
         f.r var7;
         if (!donut(var1)) {
            var7 = f.r.ELSEWHERE;
         } else {
            String var8 = var5.method_27983().method_29177().method_12832();
            var6 = o.in(var8, var1.field_1724.method_23317(), var1.field_1724.method_23321());
            var7 = var6 != null ? f.r.GOLIATH : (var8.equals("the_end") ? f.r.END : f.r.OFF_MAP);
         }

         boolean var12 = var4 != this.connection;
         if (var12 || var5 != this.level || var7 != this.place || !Objects.equals(var6, this.goliath)) {
            this.arrive(var4, var5, var7, var6, var12);
         }

         if (var7 == f.r.ELSEWHERE) {
            HEARD.clear();
            return List.of();
         } else {
            if (this.settle > 0) {
               this.settle--;
            }

            this.drainNews(var4);
            this.sinceArrival++;
            if (this.apiFrom < 0 && this.place == f.r.GOLIATH && k.inUse()) {
               this.apiFrom = this.sinceArrival;
               if (this.label().equals(this.reported)) {
                  this.reported = "";
               }
            }

            boolean var9 = ++this.ticks >= 10;
            boolean var10 = this.settle == 0
               && !this.label().equals(this.reported)
               && this.apiSettled(System.currentTimeMillis())
               && (this.list.ready() || this.sinceArrival >= 240);
            if (this.sinceArrival >= 20 && (var9 || var10)) {
               this.ticks = 0;
               List var11 = this.read(var1, var4, var5, var2, var3);
               if (var10) {
                  this.reported = this.label();
                  this.report = new f.g(this.label(), this.staffHere, this.mediaHere, this.unnamed(), this.members);
                  this.diagnose(var1, var4, var5);
               }

               return var11;
            } else {
               return List.of();
            }
         }
      } else {
         if (this.connection != null || this.place != f.r.NONE) {
            this.clear();
         }

         return List.of();
      }
   }

   private boolean apiSettled(long var1) {
      return this.place == f.r.GOLIATH && k.inUse() && this.sinceApi() < 900
         ? k.coverage(var1) >= 0.9F && (k.selfKnown(this.goliath) || this.sinceApi() >= 240)
         : true;
   }

   private void arrive(class_634 var1, class_638 var2, f.r var3, o.p var4, boolean var5) {
      boolean var6 = !var5 && var3 == this.place && Objects.equals(var4, this.goliath);
      this.connection = var1;
      this.level = var2;
      this.place = var3;
      this.goliath = var4;
      this.settle = 80;
      this.sinceArrival = 0;
      this.ticks = 9;
      HEARD.clear();
      this.list.arrive();
      if (var5) {
         TWICE.clear();
      }

      if (!var6) {
         this.members = List.of();
         this.proofs.clear();
         this.arrivals.clear();
         this.staffHere = this.mediaHere = 0;
         this.arrivedAt = t.get().time();
         this.report = null;
         this.apiFrom = -1;
         if (var5) {
            this.reported = "";
         }
      }
   }

   public String label() {
      return switch (this.place) {
         case GOLIATH -> this.goliath != null ? this.goliath.label() : "";
         case OFF_MAP -> "Off the map";
         case END -> "The End";
         case ELSEWHERE -> "Not on Donut SMP";
         case NONE -> "";
      };
   }

   private void drainNews(class_634 var1) {
      if (!HEARD.isEmpty()) {
         if (this.settle == 0) {
            long var2 = System.currentTimeMillis();

            for (f.q var5 : HEARD) {
               class_640 var6 = var1.method_2871(var5.id());
               if (var6 != null && var6.method_2966().name() != null) {
                  this.prove(var6.method_2966().name().toLowerCase(Locale.ROOT), var2, var5.news().what);
               }
            }
         }

         HEARD.clear();
      }
   }

   private void prove(String var1, long var2, String var4) {
      this.proofs.put(var1, new f.n(var2, var4));
   }

   static f.v presence(boolean var0, boolean var1, long var2, f.j var4, boolean var5, long var6) {
      if (var0) {
         return f.v.NEAR;
      } else if (var4 != null && var4.says() == f.w.HERE) {
         return f.v.API;
      } else if (!var5 || var4 != null && var4.says() != f.w.OFFLINE) {
         if (var4 != null && var4.at() >= var2) {
            return null;
         } else if (var5) {
            return f.v.LIST;
         } else {
            return var1 && var2 >= 0L && var6 - var2 <= 600000L ? f.v.SEEN : null;
         }
      } else {
         return f.v.LIST;
      }
   }

   static f.v presence(boolean var0, boolean var1, long var2, long var4) {
      return presence(var0, var1, var2, null, false, var4);
   }

   private List<f.d> read(class_310 var1, class_634 var2, class_638 var3, boolean var4, boolean var5) {
      String var6 = var1.field_1724.method_7334().name().toLowerCase(Locale.ROOT);
      long var7 = System.currentTimeMillis();
      float var9 = t.get().time();
      Map<String, class_640> var10 = infos(var2);
      Set<String> var11 = listed(var2);
      HashMap<String, class_742> var12 = new HashMap<>();

      for (class_742 var14 : var3.method_18456()) {
         if (var14 != var1.field_1724) {
            var12.put(var14.method_7334().name().toLowerCase(Locale.ROOT), var14);
         }
      }

      this.proofs
         .entrySet()
         .removeIf(var4x -> !var10.containsKey(var4x.getKey()) && !var12.containsKey(var4x.getKey()) || var7 - var4x.getValue().at() > 600000L);
      Set<String> var50 = wanted();
      HashSet<String> var51 = new HashSet<>();
      HashSet<String> var15 = new HashSet<>();

      for (Entry var17 : var10.entrySet()) {
         if (!((String)var17.getKey()).equals(var6)) {
            (hasRole(var3, (class_640)var17.getValue()) ? var51 : var15).add((String)var17.getKey());
         }
      }

      var51.retainAll(var11);
      this.list.look(var51, this.label(), this.settle > 0, var7);
      Set<String> var52 = this.place == f.r.GOLIATH ? this.list.locals() : new HashSet<>();
      if (var15.size() <= 1000) {
         for (String var18 : var15) {
            if (var50.contains(var18)) {
               var52.add(var18);
            }
         }
      }

      HashMap<String, k.q> var54 = new HashMap<>();

      for (k.q var19 : k.placedOn(this.goliath, var7)) {
         var54.put(var19.key(), var19);
      }

      Map<String, String> var56 = u.names(var1);
      LinkedHashSet<String> var57 = new LinkedHashSet<>(var12.keySet());
      var57.addAll(this.proofs.keySet());
      var57.addAll(var54.keySet());
      var57.addAll(var52);
      ArrayList<f.d> var20 = new ArrayList<>();
      ArrayList<f.d> var21 = new ArrayList<>();
      int var22 = 0;
      int var23 = 0;

      for (String var25 : var57) {
         if (!var25.equals(var6)) {
            class_640 var26 = (class_640)var10.get(var25);
            class_742 var27 = (class_742)var12.get(var25);
            k.q var28 = (k.q)var54.get(var25);
            String var29 = var27 != null ? var27.method_7334().name() : (var26 != null ? var26.method_2966().name() : (var28 != null ? var28.name() : null));
            if (var29 != null) {
               class_268 var30 = var3.method_8428().method_1164(var29);
               l.h var31 = var30 != null ? l.parse(var30.method_1197()) : null;
               int var32 = var26 != null ? var26.method_62154() : 0;
               int var33 = var31 != null && var31.rank() >= 0 ? var31.rank() : l.orderRank(var32);
               class_2561 var34 = var30 != null ? var30.method_1144() : null;
               class_2561 var35 = var26 != null ? var26.method_2971() : null;
               l.r var36 = l.role(
                  var33, l.orderRole(var32) == l.r.MEDIA, var34 != null ? var34.getString() : null, var35 != null ? l.before(var35.getString(), var29) : null
               );
               if (var36 == null && var28 != null && var26 == null) {
                  var36 = var28.role();
                  var33 = var28.rank();
               }

               if (var36 == null && this.list.local(var25) && blank(var34) && (var35 == null || l.before(var35.getString(), var29).isBlank())) {
                  var36 = l.orderRole(var32);
               }

               if (var36 == null && var50.contains(var25)) {
                  var36 = l.r.WANTED;
                  var33 = -1;
               }

               if (var36 != null) {
                  f.n var37 = this.proofs.get(var25);
                  f.j var38 = var27 != null ? null : k.word(var25, this.goliath, var7);
                  f.v var39 = presence(var27 != null, var26 != null || var27 != null, var37 != null ? var37.at() : -1L, var38, var52.contains(var25), var7);
                  if (var39 != null) {
                     float var40 = 0.0F;
                     if (var39 == f.v.NEAR) {
                        var40 = (float)Math.sqrt(var27.method_5858(var1.field_1724));
                        this.prove(var25, var7, "near you");
                     } else if (var39 == f.v.LIST) {
                        this.prove(
                           var25,
                           var7,
                           var36 == l.r.WANTED ? "the server sends their entry, and they have no role" : "on the player list beyond the network's part"
                        );
                     }

                     if (var36 == l.r.STAFF) {
                        var22++;
                     } else if (var36 == l.r.MEDIA) {
                        var23++;
                     }

                     if (var50.contains(var25) || (var36 == l.r.STAFF ? var4 : var5)) {
                        Float var41 = this.arrivals.get(var25);
                        boolean var42 = var41 == null && this.settle == 0 && this.label().equals(this.reported);
                        if (var41 == null) {
                           var41 = var42 ? var9 : -1.0F;
                           this.arrivals.put(var25, var41);
                        }

                        UUID var43 = var26 != null ? var26.method_2966().id() : (var27 != null ? var27.method_7334().id() : null);
                        f.n var44 = this.proofs.get(var25);
                        long var45 = var39 == f.v.API && var38 != null ? var38.at() : (var44 != null ? var44.at() : var7);
                        int var47 = markColor(var34, var35);
                        f.d var48 = new f.d(
                           var29,
                           dev.uwuclient.i.c.plain(var29),
                           var43,
                           var36,
                           var33,
                           u.label(var36, var33, var29, var56),
                           var39,
                           var40,
                           var45,
                           var11.contains(var25),
                           var26 != null && var26.method_2958() == class_1934.field_9219,
                           i.is(var43, var29),
                           var41,
                           var26 != null ? var26.method_52810().comp_1626().comp_3627() : (var28 != null ? var28.skin() : null),
                           var47 == 0 && var28 != null ? var28.color() : var47
                        );
                        var20.add(var48);
                        if (var42) {
                           var21.add(var48);
                           String var49 = var39 == f.v.API
                              ? "Donut SMP's API says '" + (var28 != null ? var28.where() : "?") + "'"
                              : (var44 != null ? var44.why() : var39.name().toLowerCase(Locale.ROOT));
                           qo.LOGGER
                              .info(
                                 "Goliath Checker: {} ({}) came to {}: {} [entry: {}]",
                                 new Object[]{var29, var48.label(), this.label(), var49, var26 != null ? entry(var26) + ", " + var26.method_62154() : "none"}
                              );
                        }
                     }
                  }
               }
            }
         }
      }

      HashSet var58 = new HashSet();

      for (f.d var60 : var20) {
         var58.add(var60.key());
      }

      this.arrivals.keySet().retainAll(var58);
      var20.sort(
         Comparator.comparing(f.d::role)
            .thenComparing(f.d::how)
            .thenComparingDouble(var0 -> var0.how() == f.v.NEAR ? var0.distance() : 0.0)
            .thenComparingInt(var0 -> var0.rank() < 0 ? 99 : var0.rank())
            .thenComparing(f.d::key)
      );
      this.members = List.copyOf(var20);
      this.staffHere = var22;
      this.mediaHere = var23;
      return var21;
   }

   private static boolean blank(class_2561 var0) {
      return var0 == null || var0.getString().isBlank();
   }

   private static Set<String> wanted() {
      HashSet var0 = new HashSet();

      for (String var2 : dev.uwuclient.eb.y.GOLIATH_ATLAS.findPlayers.names()) {
         var0.add(var2.strip().toLowerCase(Locale.ROOT));
      }

      return var0;
   }

   static boolean hasRole(class_638 var0, class_640 var1) {
      if (l.orderRole(var1.method_62154()) != null) {
         return true;
      } else {
         String var2 = var1.method_2966().name();
         class_268 var3 = var0.method_8428().method_1164(var2);
         l.h var4 = var3 != null ? l.parse(var3.method_1197()) : null;
         class_2561 var5 = var1.method_2971();
         return l.role(
               var4 != null ? var4.rank() : -1,
               false,
               var3 != null ? var3.method_1144().getString() : null,
               var5 != null ? l.before(var5.getString(), var2) : null
            )
            != null;
      }
   }

   private static String entry(class_640 var0) {
      return (var0.method_2959() > 0 ? "ping" : "no ping")
         + "/"
         + var0.method_2958().method_8381()
         + "/"
         + (var0.method_45741() != null ? "chat key" : "no chat key");
   }

   private static Map<String, class_640> infos(class_634 var0) {
      HashMap var1 = new HashMap();

      for (class_640 var3 : var0.method_2880()) {
         String var4 = var3.method_2966().name();
         if (var4 != null) {
            var1.put(var4.toLowerCase(Locale.ROOT), var3);
         }
      }

      return var1;
   }

   private static Set<String> listed(class_634 var0) {
      HashSet var1 = new HashSet();

      for (class_640 var3 : var0.method_45732()) {
         String var4 = var3.method_2966().name();
         if (var4 != null) {
            var1.add(var4.toLowerCase(Locale.ROOT));
         }
      }

      return var1;
   }

   private void diagnose(class_310 var1, class_634 var2, class_638 var3) {
      String var4 = var1.field_1724 != null ? var1.field_1724.method_7334().name().toLowerCase(Locale.ROOT) : "";
      Map<String, class_640> var5 = infos(var2);
      Set<String> var6 = listed(var2);
      int[] var7 = new int[3];
      int var8 = 0;
      HashSet<String> var9 = new HashSet<>();

      for (class_268 var11 : var3.method_8428().method_1159()) {
         l.h var12 = l.parse(var11.method_1197());
         var7[var12 == null ? 2 : (var12.rank() >= 0 ? 0 : 1)]++;

         for (String var14 : var11.method_1204()) {
            String var15 = var14.toLowerCase(Locale.ROOT);
            if (PLAYER_NAME.matcher(var14).matches() && !var15.equals(var4)) {
               var9.add(var15);
               if (var12 != null && !var5.containsKey(var15)) {
                  var8++;
               }
            }
         }
      }

      int[] var18 = new int[2];
      int[] var19 = new int[2];

      for (String var22 : var6) {
         class_640 var24 = (class_640)var5.get(var22);
         l.r var26 = var24 != null && !var22.equals(var4) ? l.orderRole(var24.method_62154()) : null;
         if (var26 != null) {
            var18[var26.ordinal()]++;
            if (var9.contains(var22)) {
               var19[var26.ordinal()]++;
            }
         }
      }

      int var21 = 0;
      TreeMap<String, Integer> var23 = new TreeMap<>();
      TreeMap<String, Integer> var25 = new TreeMap<>();

      for (Entry var16 : var5.entrySet()) {
         if (!((String)var16.getKey()).equals(var4)) {
            var23.merge(entry((class_640)var16.getValue()), 1, Integer::sum);
         }
      }

      for (f.d var29 : this.members) {
         if (var29.how() == f.v.API) {
            var21++;
         }

         class_640 var17 = (class_640)var5.get(var29.key());
         if (var17 != null && var29.how() != f.v.SEEN) {
            var25.merge(var29.how() + " " + entry(var17), 1, Integer::sum);
         }
      }

      qo.LOGGER
         .info(
            "Goliath Checker: {} after the check: {} staff, {} media here ({} by Donut SMP's API); teams named rank-name-flag {}, name- {}, other {}; listed staff with a team {} of {}, media {} of {}; teams without a player entry {} (teams never count); the server knows {} players, {} of them listed; API: {}",
            new Object[]{
               this.label(),
               this.staffHere,
               this.mediaHere,
               var21,
               var7[0],
               var7[1],
               var7[2],
               var19[0],
               var18[0],
               var19[1],
               var18[1],
               var8,
               var5.size(),
               var6.size(),
               k.diag(this.goliath, System.currentTimeMillis())
            }
         );
      qo.LOGGER
         .info(
            "Goliath Checker: the list on {}: {}; entries {}, of the ones here {}, yours {}; sent twice {} {}",
            new Object[]{
               this.label(),
               this.list.diag(System.currentTimeMillis()),
               var23,
               var25,
               var5.containsKey(var4) ? entry((class_640)var5.get(var4)) : "none",
               TWICE.size(),
               TWICE.stream().limit(8L).toList()
            }
         );
   }

   static int markColor(class_2561... var0) {
      for (class_2561 var4 : var0) {
         if (var4 != null) {
            Optional<Integer> var5 = var4.method_27658((var0x, var1) -> {
               if (var1.indexOf(9733) < 0 && !var1.contains(CAMERA_TEXT)) {
                  return Optional.empty();
               } else {
                  class_5251 var2 = var0x.method_10973();
                  return var2 != null ? Optional.of(0xFF000000 | var2.method_27716()) : Optional.empty();
               }
            }, class_2583.field_24360);
            if (var5.isPresent()) {
               return (Integer)var5.get();
            }
         }
      }

      return 0;
   }

   static boolean donut(class_310 var0) {
      return devDonut || B0.m65(var0);
   }

   public static void heard(f.y var0, List<UUID> var1) {
      if (listening && HEARD.size() <= 512) {
         for (UUID var3 : var1) {
            HEARD.add(new f.q(var3, var0));
         }
      }
   }

   public static void twice(String var0) {
      if (listening && var0 != null && TWICE.size() < 256) {
         TWICE.add(var0);
      }
   }

   static void devDonut(boolean var0) {
      devDonut = var0;
   }

   static boolean devDonut() {
      return devDonut;
   }

   void inject(List<f.d> var1) {
      this.injected = var1 == null ? null : List.copyOf(var1);
   }

   List<f.d> injected() {
      return this.injected;
   }

   void prove(String var1) {
      this.prove(var1.toLowerCase(Locale.ROOT), System.currentTimeMillis(), "a development step");
   }

   void age(String var1, long var2) {
      this.proofs.computeIfPresent(var1.toLowerCase(Locale.ROOT), (var2x, var3) -> new f.n(var3.at() - var2, var3.why()));
   }

   String state() {
      ArrayList var1 = new ArrayList();
      long var2 = System.currentTimeMillis();
      this.proofs.forEach((var3, var4) -> var1.add(var3 + " (" + var4.why() + ", " + (var2 - var4.at()) / 1000L + " s ago)"));
      var1.sort(null);
      return String.format(Locale.ROOT, "%s, checking %s, proofs %s; the list: %s", this.label(), this.checking(), var1, this.list.diag(var2));
   }

   public boolean byHand() {
      return this.injected != null;
   }

   public record d(
      String name,
      String shown,
      UUID id,
      l.r role,
      int rank,
      String label,
      f.v how,
      float distance,
      long seen,
      boolean listed,
      boolean spectator,
      boolean friend,
      float arrived,
      class_2960 skin,
      int color
   ) {
      public String key() {
         return this.name.toLowerCase(Locale.ROOT);
      }
   }

   public record g(String place, int staff, int media, int unnamed, List<f.d> members) {
   }

   public record j(f.w says, long at) {
   }

   private record n(long at, String why) {
   }

   private record q(UUID id, f.y news) {
   }

   public static enum r {
      GOLIATH,
      OFF_MAP,
      END,
      ELSEWHERE,
      NONE;
   }

   public static enum v {
      NEAR,
      API,
      LIST,
      SEEN;
   }

   public static enum w {
      HERE,
      ELSEWHERE,
      OFFLINE;
   }

   public static enum y {
      GAME_MODE("a game mode update"),
      SORTED("their entry sorted again");

      final String what;

      private y(String var3) {
         this.what = var3;
      }
   }
}
