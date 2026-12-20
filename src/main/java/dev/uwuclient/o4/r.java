package dev.uwuclient.o4;

import com.mojang.authlib.GameProfile;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1011;
import net.minecraft.class_1068;
import net.minecraft.class_1132;
import net.minecraft.class_156;
import net.minecraft.class_1934;
import net.minecraft.class_2561;
import net.minecraft.class_2703;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_4844;
import net.minecraft.class_640;
import net.minecraft.class_7828;
import net.minecraft.class_2703.class_2705;
import net.minecraft.class_2703.class_5893;

public final class r {
   private static boolean fakeRtp;
   private static final Map<String, String> PLACES = new ConcurrentHashMap<>();
   private static volatile String everywhere;
   private static volatile z.r mode = z.r.FOUND;

   private r() {
   }

   static boolean fakeRtp() {
      return fakeRtp;
   }

   public static void run(class_310 var0, String var1) {
      String[] var2 = var1.split(";");
      if (var2[0].equals("api")) {
         api(var0, var2);
      } else if (var2[0].equals("atlas")) {
         atlas(var2);
      } else if (var2[0].equals("rtp")) {
         rtp(var2);
      } else if (y.byId("goliath_checker") instanceof dev.uwuclient.o.i.z var3) {
         f var11 = var3.watch();
         if (!edit(var2, var11)) {
            String var5 = var2[0];
            switch (var5) {
               case "donut":
                  f.devDonut(var2.length < 2 || Boolean.parseBoolean(var2[1]));
                  qo.LOGGER.info("Goliath Checker: acting as Donut SMP {}", f.devDonut());
                  break;
               case "log":
                  qo.LOGGER.info("Goliath Checker: {}", var11.state());
                  qo.LOGGER.info("Goliath Checker: {} on the list{}", var11.members().size(), var11.injected() != null ? " (by hand)" : "");

                  for (f.d var13 : var11.members()) {
                     qo.LOGGER
                        .info(
                           "Goliath Checker:   {} {} rank {} '{}' {} {} m listed {} spectator {} friend {} arrived {} color {}",
                           new Object[]{
                              var13.name(),
                              var13.role(),
                              var13.rank(),
                              var13.label(),
                              var13.how(),
                              Math.round(var13.distance()),
                              var13.listed(),
                              var13.spectator(),
                              var13.friend(),
                              var13.arrived(),
                              var13.color() == 0 ? "none" : String.format(Locale.ROOT, "#%06X", var13.color() & 16777215)
                           }
                        );
                  }
                  break;
               case "wanted":
                  y.GOLIATH_ATLAS.findPlayers.set(new ArrayList<>(var2.length > 1 ? List.of(var2[1].split(",")) : List.of()));
                  qo.LOGGER.info("Goliath Checker: looking for {}", y.GOLIATH_ATLAS.findPlayers.names());
                  break;
               case "fill":
                  fill(var0, var2[1], Integer.parseInt(var2[2]), Integer.parseInt(var2[3]));
                  break;
               case "drop":
                  drop(var0, var2[1], Integer.parseInt(var2[2]), Integer.parseInt(var2[3]));
                  break;
               case "prove":
                  var11.prove(var2[1]);
                  break;
               case "age":
                  var11.age(var2[1], Long.parseLong(var2[2]));
                  break;
               case "news":
                  news(var0, var2[1], var2.length > 2 ? var2[2] : "mode");
                  break;
               case "sort":
                  sort(var0, var2[1], Integer.parseInt(var2[2]), var2.length > 3 ? var2[3] : null);
                  break;
               case "goto":
                  o.p var7 = o.parse(var2[1]);
                  if (var7 == null || var0.field_1724 == null) {
                     qo.LOGGER.warn("Goliath Checker: no goliath {}", var2[1]);
                     return;
                  }

                  int[] var8 = var7.cells();
                  int var9 = (var8[0] + var8[2]) * 12500 / 2 - 225000;
                  int var10 = (var8[1] + var8[3]) * 12500 / 2 - 225000;
                  var0.field_1724.field_3944.method_45730("tp @s " + var9 + " 200 " + var10);
                  qo.LOGGER.info("Goliath Checker: to {} at {} {}", new Object[]{var7.label(), var9, var10});
                  break;
               case "freeze":
               case "advance":
                  dev.uwuclient.o.i.z.clock(var2[0], var2.length > 1 ? var2[1] : "true");
                  break;
               case "film":
                  film(var11, var2);
                  break;
               default:
                  qo.LOGGER.warn("Goliath Checker dev step: unknown {}", var1);
            }
         }
      }
   }

   private static boolean edit(String[] var0, f var1) {
      String var2 = var0[0];
      switch (var2) {
         case "add":
            String var15 = var0[1];
            l.r var5 = var0.length > 2 ? l.r.valueOf(var0[2].toUpperCase(Locale.ROOT)) : l.r.STAFF;
            int var6 = var0.length > 3 ? Integer.parseInt(var0[3]) : (var5 == l.r.MEDIA ? 9 : -1);
            f.v var7 = var0.length > 4 ? f.v.valueOf(var0[4].toUpperCase(Locale.ROOT)) : f.v.NEAR;
            float var8 = var0.length > 5 ? Float.parseFloat(var0[5]) : 0.0F;
            boolean var9 = false;
            boolean var10 = false;

            for (int var11 = 6; var11 < var0.length; var11++) {
               var9 |= var0[var11].equals("old");
               var10 |= var0[var11].equals("ghost");
            }

            List<f.d> var16 = injected(var1);
            var16.removeIf(var1x -> var1x.name().equals(var15));
            UUID var12 = class_4844.method_43344(var15);
            long var13 = System.currentTimeMillis();
            var16.add(
               new f.d(
                  var15,
                  var15,
                  var12,
                  var5,
                  var6,
                  l.title(var6, var5),
                  var7,
                  var8,
                  var7 == f.v.SEEN ? var13 - 180000L : var13,
                  !var10,
                  false,
                  false,
                  var9 ? -1.0F : t.get().time(),
                  class_1068.method_4648(var12).comp_1626().comp_3627(),
                  0
               )
            );
            var16.sort(
               Comparator.comparing(f.d::role)
                  .thenComparing(f.d::how)
                  .thenComparingDouble(var0x -> var0x.how() == f.v.NEAR ? var0x.distance() : 0.0)
                  .thenComparingInt(var0x -> var0x.rank() < 0 ? 99 : var0x.rank())
                  .thenComparing(f.d::key)
            );
            var1.inject(var16);
            break;
         case "remove":
            List<f.d> var4 = injected(var1);
            var4.removeIf(var1x -> var1x.name().equals(var0[1]));
            var1.inject(var4);
            break;
         case "clear":
            var1.inject(List.of());
            break;
         case "server":
            var1.inject(null);
            break;
         default:
            return false;
      }

      return true;
   }

   private static List<f.d> injected(f var0) {
      List var1 = var0.injected();
      return new ArrayList<>(var1 != null ? var1 : List.of());
   }

   private static void news(class_310 var0, String var1, String var2) {
      class_640 var3 = var0.method_1562() != null ? var0.method_1562().method_73471(var1) : null;
      if (var3 == null) {
         qo.LOGGER.warn("Goliath Checker: {} is not on the player list", var1);
      } else {
         f.heard(var2.equals("sorted") ? f.y.SORTED : f.y.GAME_MODE, List.of(var3.method_2966().id()));
      }
   }

   private static void fill(class_310 var0, String var1, int var2, int var3) {
      if (var0.method_1562() != null) {
         ArrayList var4 = new ArrayList();

         for (int var5 = var2; var5 < var3; var5++) {
            String var6 = var1 + var5;
            UUID var7 = class_4844.method_43344(var6);
            var4.add(
               new class_2705(
                  var7,
                  new GameProfile(var7, var6),
                  true,
                  0,
                  class_1934.field_9215,
                  class_2561.method_43470((var1.startsWith("c") ? new String(Character.toChars(128249)) + " " : "") + var6),
                  true,
                  99991,
                  null
               )
            );
         }

         class_2703 var9 = new class_2703(
            EnumSet.of(class_5893.field_29136, class_5893.field_40700, class_5893.field_29137, class_5893.field_29139, class_5893.field_52324), List.of()
         );

         try {
            Field var10 = class_2703.class.getDeclaredField("entries");
            var10.setAccessible(true);
            var10.set(var9, var4);
            var0.method_1562().method_11113(var9);
            qo.LOGGER.info("Goliath Checker: {} made-up media on the list", var4.size());
         } catch (ReflectiveOperationException var8) {
            qo.LOGGER.error("Goliath Checker: cannot fill the list", var8);
         }
      }
   }

   private static void drop(class_310 var0, String var1, int var2, int var3) {
      ArrayList var4 = new ArrayList();

      for (int var5 = var2; var5 < var3; var5++) {
         var4.add(class_4844.method_43344(var1 + var5));
      }

      if (var0.method_1562() != null) {
         var0.method_1562().method_45725(new class_7828(var4));
      }
   }

   private static void sort(class_310 var0, String var1, int var2, String var3) {
      class_1132 var4 = var0.method_1576();
      if (var4 == null) {
         qo.LOGGER.warn("Goliath Checker: sorting needs a singleplayer world");
      } else {
         var4.execute(
            () -> {
               class_3222 var4x = var4.method_3760().method_14566(var1);
               if (var4x == null) {
                  qo.LOGGER.warn("Goliath Checker: no player {} to sort", var1);
               } else {
                  class_2703 var5 = new class_2703(EnumSet.of(class_5893.field_29139, class_5893.field_52324), List.of(var4x));
                  class_2705 var6 = (class_2705)var5.method_46329().getFirst();
                  class_2705 var7 = new class_2705(
                     var6.comp_1106(),
                     var6.comp_1107(),
                     var6.comp_1108(),
                     var6.comp_1109(),
                     var6.comp_1110(),
                     var3 != null ? class_2561.method_43470(var3) : null,
                     var6.comp_3324(),
                     var2,
                     var6.comp_1112()
                  );

                  try {
                     Field var8 = class_2703.class.getDeclaredField("entries");
                     var8.setAccessible(true);
                     var8.set(var5, List.of(var7));
                     var4.method_3760().method_14581(var5);
                     qo.LOGGER.info("Goliath Checker: sorted {} to {}{}", new Object[]{var1, var2, var3 != null ? " as '" + var3 + "'" : ""});
                  } catch (ReflectiveOperationException var9) {
                     qo.LOGGER.error("Goliath Checker: cannot sort {}", var1, var9);
                  }
               }
            }
         );
      }
   }

   private static void api(class_310 var0, String[] var1) {
      String var2 = var1.length > 1 ? var1[1] : "log";
      switch (var2) {
         case "on":
            fakeApi();
            break;
         case "off":
            z.fake(null);
            qo.LOGGER.info("Goliath Checker: Donut SMP's API answers again");
            break;
         case "place":
            PLACES.put(var1[2].toLowerCase(Locale.ROOT), var1[3]);
            break;
         case "all":
            everywhere = var1.length > 2 ? var1[2] : null;
            break;
         case "self":
            if (var0.field_1724 != null) {
               PLACES.put(var0.field_1724.method_7334().name().toLowerCase(Locale.ROOT), var1[2]);
            }
            break;
         case "forget":
            PLACES.remove(var1[2].toLowerCase(Locale.ROOT));
            break;
         case "key":
            if (!z.faked()) {
               fakeApi();
            }

            h.API_KEY.set(var1.length > 2 ? var1[2] : "");
            qo.LOGGER.info("Goliath Checker: a made-up API key ({} characters)", h.API_KEY.get().length());
            break;
         case "fail":
            mode = z.r.FAILED;
            break;
         case "refuse":
            mode = z.r.REFUSED;
            break;
         case "answer":
            mode = z.r.FOUND;
            break;
         case "now":
            k.devAskNow();
            break;
         case "typed":
            b.devTyped();
            break;
         case "log":
            qo.LOGGER.info("Goliath Checker: API {}; awaiting /api {}; key set {}", new Object[]{k.devApi(), b.awaiting(), !h.API_KEY.get().isBlank()});
            break;
         default:
            qo.LOGGER.warn("Goliath Checker dev step: unknown api;{}", var2);
      }
   }

   private static void fakeApi() {
      z.fake(var0 -> {
         if (mode != z.r.FOUND) {
            return new z.h(mode, var0, null, null);
         } else {
            String var1 = PLACES.getOrDefault(var0.toLowerCase(Locale.ROOT), everywhere);
            return var1 != null && !var1.equals("offline") ? new z.h(z.r.FOUND, var0, var1, null) : new z.h(z.r.OFFLINE, var0, null, null);
         }
      });
      qo.LOGGER.info("Goliath Checker: Donut SMP's API made up by the test ({} places)", PLACES.size());
   }

   private static void atlas(String[] var0) {
      String var1 = var0.length > 1 ? var0[1] : "log";
      switch (var1) {
         case "person":
            l.r var11 = var0[3].equalsIgnoreCase("media") ? l.r.MEDIA : l.r.STAFF;
            int var13 = Integer.parseInt(var0[4]);
            o.p var14 = o.parse(var0[5]);
            if (var14 == null) {
               qo.LOGGER.warn("Goliath Atlas: no goliath {}", var0[5]);
               return;
            }

            boolean var15 = var0.length > 6 && var0[6].equals("here");
            k.devPerson(var0[2], var11, var13, var14, var15 ? k.w.HERE : k.w.API);
            break;
         case "clearpeople":
            k.devClear();
            break;
         case "find":
            String var10 = var0.length > 2 ? var0[2] : "";
            o.p var12 = o.find(var10);
            qo.LOGGER.info("Goliath Atlas: '{}' is {}", var10, var12 != null ? var12.label() : "no goliath");
            break;
         case "log":
            qo.LOGGER.info("Goliath Atlas: {}", k.state());
            qo.LOGGER.info("Goliath Atlas: screen {}", e.state());
            k.e var4 = k.snapshot();

            for (o.p var6 : var4.busiest()) {
               StringBuilder var7 = new StringBuilder();

               for (k.t var9 : var4.on(var6)) {
                  var7.append(' ')
                     .append(var9.name())
                     .append('(')
                     .append(var9.role())
                     .append(' ')
                     .append(var9.label())
                     .append(' ')
                     .append(var9.source())
                     .append(')');
               }

               qo.LOGGER.info("Goliath Atlas:   {}:{}", var6.label(), var7);
            }
            break;
         case "findrects":
            qo.LOGGER.info("Find players: panel {}", a.devRects());
            break;
         default:
            e.dev(var0);
      }
   }

   private static void rtp(String[] var0) {
      c var1 = y.GOLIATH_RTP;
      String var2 = var0.length > 1 ? var0[1] : "log";
      switch (var2) {
         case "fake":
            fakeRtp = var0.length < 3 || Boolean.parseBoolean(var0[2]);
            qo.LOGGER.info("Goliath RTP: fake /rtp {}", fakeRtp);
            break;
         case "go":
            ArrayList var19 = new ArrayList();

            for (String var28 : var0[2].split(",")) {
               o.p var29 = o.parse(var28.trim());
               if (var29 != null) {
                  var19.add(var29);
               }
            }

            var1.travelTo(var19);
            break;
         case "stop":
            var1.setEnabled(false);
            break;
         case "find":
            ArrayList var18 = new ArrayList();

            for (String var9 : (var0.length > 3 ? var0[3] : "NA_EAST").split(",")) {
               var18.add(o.l.valueOf(var9.trim()));
            }

            var1.find(List.of(var0[2].split(",")), var18);
            break;
         case "findmenu":
            String var17 = y.GOLIATH_ATLAS.startFind();
            qo.LOGGER.info("Find players: Find {}", var17 == null ? "started" : "said: " + var17);
            break;
         case "strike":
            p var16 = var1.lastSeek();
            if (var16 == null) {
               qo.LOGGER.warn("Goliath RTP dev step: no search to strike goliaths off in");
               return;
            }

            long var20 = System.currentTimeMillis();
            long var25 = var0.length > 3 ? (long)(Double.parseDouble(var0[3]) * 60000.0) : 0L;
            ArrayList<o.p> var10 = new ArrayList();
            if (var0[2].startsWith("random:")) {
               String[] var30 = var0[2].split(":");
               ArrayList var32 = new ArrayList<>(p.pool(var16.regions()));
               Collections.shuffle(var32, new Random(var30.length > 2 ? Long.parseLong(var30[2]) : 7L));
               var10.addAll(var32.subList(0, Math.min(var32.size(), Integer.parseInt(var30[1]))));
            } else {
               for (String var14 : var0[2].split(",")) {
                  o.p var15 = o.parse(var14.trim());
                  if (var15 != null) {
                     var10.add(var15);
                  }
               }
            }

            for (o.p var33 : var10) {
               var16.looked(var33, var20 - var25);
            }

            qo.LOGGER
               .info("Goliath RTP: {} goliaths struck off {} min ago; {} struck off now", new Object[]{var10.size(), var25 / 60000L, var16.struckCount(var20)});
            break;
         case "forget":
            qo.LOGGER.info("Goliath RTP: crosses taken off {}", var1.forgetStrikes());
            break;
         case "log":
            p var5 = var1.seek();
            p.h var6 = var1.found();
            qo.LOGGER
               .info(
                  "Goliath RTP: on {} travelling {} seeking {} phase {} heading {} jumps {} waited {} targets {} outcome {} {}{}; {}",
                  new Object[]{
                     var1.switchedOn(),
                     var1.travelling(),
                     var1.seeking(),
                     var1.phase(),
                     var1.heading(),
                     var1.jumps(),
                     String.format(Locale.ROOT, "%.2f", var1.waited()),
                     var1.targets().size(),
                     var1.outcome(),
                     var1.outcomeAt() != null ? var1.outcomeAt().label() : "",
                     var6 != null ? " found " + var6.name() + " (" + var6.proof() + ", " + Math.round(var6.distance()) + " m)" : "",
                     x.state()
                  }
               );
            p var7 = var5 != null ? var5 : var1.lastSeek();
            if (var7 != null) {
               long var8 = System.currentTimeMillis();
               qo.LOGGER.info("Goliath RTP: {}{}; {} struck off", new Object[]{var5 != null ? "" : "last search: ", var7.state(var8), var7.struckCount(var8)});
            }
            break;
         default:
            qo.LOGGER.warn("Goliath RTP dev step: unknown {}", String.join(";", var0));
      }
   }

   private static void film(f var0, String[] var1) {
      String var2 = var1[1];
      int var3 = Integer.parseInt(var1[2]);
      float var4 = 1.0F / Float.parseFloat(var1[3]);
      HashMap<Integer, ArrayList<String[]>> var5 = new HashMap<>();
      if (var1.length > 4) {
         for (String var9 : var1[4].split(",")) {
            String[] var10 = var9.split("=", 2);
            var5.computeIfAbsent(Integer.parseInt(var10[0].trim()), var0x -> new ArrayList<>()).add(var10[1].split(":"));
         }
      }

      Path var11 = Path.of(System.getProperty("uwuclient.autoshot", "run/shots/shot")).toAbsolutePath().getParent();
      int[] var12 = new int[]{0};
      boolean[] var13 = new boolean[]{false};
      qo.LOGGER.info("Goliath Checker: filming {} ({} frames)", var2, var3);
      dev.uwuclient.o.i.z.film(() -> {
         if (!var13[0]) {
            if (var12[0] >= var3) {
               dev.uwuclient.o.i.z.film(null);
               qo.LOGGER.info("Goliath Checker: film {} done", var2);
            } else {
               for (String[] var9x : var5.getOrDefault(var12[0], new ArrayList<>())) {
                  edit(var9x, var0);
               }

               dev.uwuclient.o.i.z.clock("advance", Float.toString(var4));
               var13[0] = true;
               Path var10x = var11.resolve(String.format(Locale.ROOT, "%s_%04d.png", var2, var12[0]));
               t.get().requestScreenshot(var3xx -> {
                  class_156.method_27958().execute(() -> {
                     try {
                        class_1011 var2xxx = var3xx;

                        try {
                           Files.createDirectories(var10x.getParent());
                           var3xx.method_4314(var10x);
                        } catch (Throwable var6x) {
                           if (var3xx != null) {
                              try {
                                 var2xxx.close();
                              } catch (Throwable var5xx) {
                                 var6x.addSuppressed(var5xx);
                              }
                           }

                           throw var6x;
                        }

                        if (var3xx != null) {
                           var3xx.close();
                        }
                     } catch (Exception var7x) {
                        qo.LOGGER.error("Goliath Checker: could not save {}", var10x, var7x);
                     }
                  });
                  var12[0]++;
                  var13[0] = false;
               });
            }
         }
      });
   }
}