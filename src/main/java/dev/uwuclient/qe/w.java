package dev.uwuclient.qe;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestion;
import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_11473;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_490;
import net.minecraft.class_637;
import net.minecraft.class_746;
import net.minecraft.class_7923;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

final class w {
   private static final int LIST_WAIT = 34;
   private static final int MENU_WAIT = 60;
   private static final int ANSWER_WAIT = 120;
   private static final int LATER = 70;
   private static final int LONGEST = 900;
   private static final int CLOSE_WAIT = 12;
   private static final int SETTLE = 6;
   private static final int LISTS = 3;
   private static final int LIST_PAUSE = 15;
   private static final String[] ASKED = new String[]{"/delhome ", "/home "};
   private static final Pattern NUMBER = Pattern.compile("\\d{1,2}");
   private static final Pattern NAMED = Pattern.compile("\\bhomes?\\s*[#'\"«(:]?\\s*(\\d{1,2})\\b");
   private static final Pattern ALONE = Pattern.compile("^\\W*(\\d{1,2})\\W*$");
   private static final Pattern WHOLE = Pattern.compile("-?\\d+");
   private static String of = "";
   private static boolean tells;
   private static Map<Integer, String> menu;
   private static boolean opens;
   private w.i step = w.i.IDLE;
   private int ticks;
   private int since;
   private int dueAt;
   private int lists;
   private String command = "";
   private f.o home = f.o.NONE;
   private String id;
   private CompletableFuture<List<Set<String>>> asking;
   private List<Set<String>> before = List.of();
   private class_437 mine;
   private boolean sent;
   private boolean only;
   private boolean urgent;
   private int x;
   private int z;

   boolean working() {
      return this.step != w.i.IDLE;
   }

   f.o home() {
      return this.home;
   }

   String id() {
      return this.id;
   }

   boolean owns(class_437 var1) {
      return var1 != null && (var1 == this.mine || this.sent && (this.step == w.i.MENU || this.step == w.i.MENU_AGAIN) && serverMenu(var1));
   }

   private static boolean serverMenu(class_437 var0) {
      return var0 instanceof class_11473 || var0 instanceof class_465 && !(var0 instanceof class_490);
   }

   void begin(class_310 var1, class_746 var2, String var3) {
      this.start(var1, var2);
      if (var3 != null) {
         this.command = "sethome " + var3;
         this.id = var3;
         this.to(w.i.SET);
      } else {
         this.command = "sethome";
         this.asking = ask(var1);
         this.to(w.i.LIST);
      }
   }

   void escape(class_310 var1, class_746 var2) {
      this.start(var1, var2);
      this.urgent = true;
      this.id = name(var1) == null ? null : "p" + Long.toString(System.currentTimeMillis(), 36);
      this.command = this.id == null ? "sethome" : "sethome " + this.id;
      this.to(w.i.SET);
   }

   void look(class_310 var1, class_746 var2) {
      this.start(var1, var2);
      this.only = true;
      this.asking = ask(var1);
      this.to(w.i.LIST);
   }

   private void start(class_310 var1, class_746 var2) {
      this.stop(var1);
      this.ticks = this.since = this.dueAt = this.lists = 0;
      this.home = f.o.NONE;
      this.id = null;
      this.only = this.urgent = false;
      this.before = List.of();
      this.x = var2.method_31477();
      this.z = var2.method_31479();
      String var3 = du.where(var1) + " " + var2.method_5667();
      if (!var3.equals(of)) {
         of = var3;
         opens = false;
         tells = false;
         menu = null;
      }
   }

   void stop(class_310 var1) {
      this.close(var1);
      this.step = w.i.IDLE;
      this.asking = null;
   }

   static void changed() {
      menu = null;
   }

   private void to(w.i var1) {
      this.step = var1;
      this.since = this.ticks;
      this.sent = false;
   }

   private void close(class_310 var1) {
      class_437 var2 = this.mine;
      this.mine = null;
      if (var2 != null && var1.field_1755 == var2 && var1.field_1724 != null) {
         if (var2 instanceof class_465) {
            var1.field_1724.method_7346();
         } else {
            var1.method_1507(null);
         }

         this.dueAt = this.ticks + 12;
      }
   }

   void tick(class_310 var1, class_746 var2) {
      if (this.step != w.i.IDLE) {
         int var3 = ++this.ticks - this.since;
         if (this.ticks > (this.urgent ? 80 : 900)) {
            this.done(var1);
         } else {
            switch (this.step) {
               case LIST:
                  List<Set<String>> var7 = this.lists(var1, var3);
                  if (var7 == null) {
                     return;
                  }

                  this.before = var7;
                  tells = tells | var7.stream().anyMatch(var0 -> !var0.isEmpty());
                  if (tells || menu != null || !this.only && !opens) {
                     if (this.only) {
                        this.done(var1);
                     } else {
                        this.to(w.i.SET);
                     }
                  } else {
                     this.to(w.i.MENU);
                  }
                  break;
               case MENU:
                  if (this.read(var1, var2, var3) == null) {
                     return;
                  }

                  if (this.only) {
                     this.done(var1);
                  } else {
                     this.to(w.i.SET);
                  }
               case SET:
               default:
                  break;
               case ANSWER:
                  if (this.home == f.o.REFUSED) {
                     this.done(var1);
                  } else if (this.home == f.o.SET || var3 > 120) {
                     if (this.home == f.o.NONE) {
                        this.home = f.o.UNSURE;
                     }

                     if (!this.urgent && this.id == null) {
                        this.asking = ask(var1);
                        this.to(w.i.LIST_AGAIN);
                     } else {
                        this.done(var1);
                     }
                  }
                  break;
               case LIST_AGAIN:
                  List<Set<String>> var6 = var3 < 0 ? null : this.lists(var1, var3);
                  if (var6 == null) {
                     return;
                  }

                  this.id = added(this.before, var6);
                  boolean var8 = var6.stream().anyMatch(var0 -> !var0.isEmpty());
                  if (this.id != null) {
                     tells = true;
                     this.done(var1);
                  } else if (var8 && ++this.lists < 3) {
                     this.to(w.i.LIST_AGAIN);
                     this.since += 15;
                  } else if (tells && var8) {
                     this.done(var1);
                  } else {
                     this.to(w.i.MENU_AGAIN);
                  }
                  break;
               case MENU_AGAIN:
                  Map var4 = menu;
                  Map var5 = this.read(var1, var2, var3);
                  if (var5 != null) {
                     this.id = which(var4, var5, this.x, this.z);
                     this.done(var1);
                  }
            }
         }
      }
   }

   private void done(class_310 var1) {
      this.close(var1);
      this.step = w.i.IDLE;
      if (!this.only) {
         if (this.home == f.o.NONE) {
            this.home = f.o.UNSURE;
         } else if (this.home == f.o.UNSURE && this.id != null && this.command.equals("sethome")) {
            this.home = f.o.SET;
         }

         if (this.home != f.o.SET) {
            this.id = null;
         }

         d0.say("Auto Base Finder: home {}{}", this.home.id, this.id == null ? ", which one is not known" : ", it is home " + this.id);
      }
   }

   void endTick(class_310 var1) {
      if (!this.sent && this.ticks >= this.dueAt && dev.uwuclient.qe.i.free(var1)) {
         if (this.step == w.i.SET) {
            if (dev.uwuclient.oy.t.send(var1, this.command)) {
               this.to(w.i.ANSWER);
            }
         } else if ((this.step == w.i.MENU || this.step == w.i.MENU_AGAIN) && dev.uwuclient.qe.i.room(var1) && dev.uwuclient.oy.t.send(var1, "home")) {
            dev.uwuclient.qe.i.setAside(var1);
            this.sent = true;
            this.since = this.ticks;
         }
      }
   }

   boolean heard(String var1) {
      if (this.step != w.i.ANSWER) {
         return false;
      } else if (d1.NOT_NOW.matcher(var1).find()) {
         if (this.urgent) {
            this.home = f.o.REFUSED;
            return true;
         } else {
            this.to(w.i.SET);
            this.dueAt = this.ticks + 70;
            return true;
         }
      } else {
         f.o var2 = f.answer(var1);
         if (var2 == null) {
            return false;
         } else {
            if (this.home == f.o.NONE) {
               this.home = var2;
               if (var2 == f.o.SET && this.id == null) {
                  this.id = number(var1);
               }

               if (this.id != null) {
                  menu = null;
               }
            }

            return true;
         }
      }
   }

   static CompletableFuture<List<Set<String>>> ask(class_310 var0) {
      if (var0.field_1724 != null && !(var0.field_1755 instanceof class_408)) {
         CommandDispatcher var1 = var0.field_1724.field_3944.method_2886();
         class_637 var2 = var0.field_1724.field_3944.method_2875();
         CompletableFuture<List<Set<String>>> var3 = CompletableFuture.completedFuture(List.of());

         for (String var7 : ASKED) {
            var3 = var3.thenCompose(var4 -> {
               CompletableFuture<Set<String>> var5 = new CompletableFuture<>();
               var0.execute(() -> {
                  try {
                     StringReader var4x = new StringReader(var7);
                     var4x.skip();
                     var1.getCompletionSuggestions(var1.parse(var4x, var2), var7.length()).whenComplete((var1xxx, var2xxx) -> {
                        TreeSet<String> var3xxx = new TreeSet<>();
                        if (var2xxx == null && var1xxx != null) {
                           for (Suggestion var5xx : ((com.mojang.brigadier.suggestion.Suggestions)var1xxx).getList()) {
                              String var6 = var5xx.getText().strip();
                              if (NUMBER.matcher(var6).matches()) {
                                 var3xxx.add(var6);
                              }
                           }
                        }

                        var5.complete(var3xxx);
                     });
                  } catch (RuntimeException var5x) {
                     var5.complete(Set.of());
                  }
               });
               return var5.completeOnTimeout(Set.of(), 750L, TimeUnit.MILLISECONDS).thenApply(var1xx -> {
                  ArrayList<Set<String>> var2xx = new ArrayList<>(var4);
                  var2xx.add(var1xx);
                  return var2xx;
               });
            });
         }

         return var3;
      } else {
         return null;
      }
   }

   private List<Set<String>> lists(class_310 var1, int var2) {
      CompletableFuture<List<Set<String>>> var3 = this.asking;
      if (var3 == null && this.step == w.i.LIST_AGAIN && this.lists > 0) {
         this.asking = var3 = ask(var1);
      }

      if (var3 != null && !var3.isDone() && var2 <= 34) {
         return null;
      } else {
         this.asking = null;
         List<Set<String>> var4 = var3 != null && var3.isDone() && !var3.isCompletedExceptionally() ? var3.join() : List.of();
         if (qo.DEV) {
            d0.say("Auto Base Finder: homes as the server completes them {}", var4);
         }

         return var4;
      }
   }

   static String added(List<Set<String>> var0, List<Set<String>> var1) {
      String var2 = null;

      for (int var3 = 0; var3 < var1.size() && var3 < var0.size(); var3++) {
         TreeSet<String> var4 = new TreeSet<>(var1.get(var3));
         var4.removeAll(var0.get(var3));
         if (!var4.isEmpty()) {
            String var5 = (String)var4.iterator().next();
            if (var4.size() > 1 || var2 != null && !var2.equals(var5)) {
               return null;
            }

            var2 = var5;
         }
      }

      return var2;
   }

   private Map<Integer, String> read(class_310 var1, class_746 var2, int var3) {
      if (!this.sent) {
         return var3 > 160 ? Map.of() : null;
      } else if (this.mine == null) {
         if (var1.field_1755 == null || !serverMenu(var1.field_1755) || !(var1.field_1755 instanceof class_11473) && var2.field_7512 == var2.field_7498) {
            return var3 > 60 ? Map.of() : null;
         } else {
            this.mine = var1.field_1755;
            this.since = this.ticks;
            return null;
         }
      } else if (var1.field_1755 != this.mine) {
         this.mine = null;
         return Map.of();
      } else if (var3 < 6) {
         return null;
      } else {
         LinkedHashMap var4 = new LinkedHashMap();
         if (var1.field_1755 instanceof class_465) {
            StringBuilder var5 = new StringBuilder();
            int var6 = 0;

            for (class_1735 var8 : var2.field_7512.field_7761) {
               class_1799 var9 = var8.method_7677();
               if (var8.field_7871 != var2.method_31548() && !var9.method_7960()) {
                  String var10 = class_7923.field_41178.method_10221(var9.method_7909()).method_12832();
                  String var11 = ds.plain(var9.method_7964().getString());
                  StringBuilder var12 = new StringBuilder(var10).append(" | ").append(var11);
                  class_9290 var13 = (class_9290)var9.method_58694(class_9334.field_49632);
                  if (var13 != null) {
                     var13.comp_2400().forEach(var1x -> var12.append(" | ").append(ds.plain(var1x.getString())));
                  }

                  var4.put(var8.field_7874, var12.toString());
                  if (!var10.endsWith("glass_pane")) {
                     if (++var6 <= 12) {
                        var5.append(' ').append(var8.field_7874).append(':').append(var10).append(" \"").append(var11.replaceAll("\\d+", "#")).append('"');
                     }
                  }
               }
            }

            opens = !var4.isEmpty();
            menu = var4;
            d0.say("Auto Base Finder: the menu of homes holds {} things:{}", var4.size(), var5);
         }

         this.close(var1);
         dev.uwuclient.qe.i.giveBack(var1);
         return var4;
      }
   }

   static String which(Map<Integer, String> var0, Map<Integer, String> var1, int var2, int var3) {
      TreeSet var4 = new TreeSet();

      for (String var6 : var1.values()) {
         String var7 = number(var6);
         if (var7 != null && tellsOf(var6, var2, var3)) {
            var4.add(var7);
         }
      }

      if (!var4.isEmpty()) {
         return var4.size() == 1 ? (String)var4.iterator().next() : null;
      } else {
         return var0 != null && !var0.isEmpty() ? changed(var0, var1) : null;
      }
   }

   private static boolean tellsOf(String var0, int var1, int var2) {
      if (Math.abs(var1) + Math.abs(var2) < 200) {
         return false;
      } else {
         ArrayList var3 = new ArrayList();
         Matcher var4 = WHOLE.matcher(var0.replaceAll("(?<=\\d)[,.](?=\\d{3}\\b)", ""));

         while (var4.find()) {
            if (var4.group().length() < 10) {
               var3.add(Integer.parseInt(var4.group()));
            }
         }

         for (int var5 = 0; var5 < var3.size(); var5++) {
            for (int var6 = var5 + 1; var6 <= var5 + 2 && var6 < var3.size(); var6++) {
               if (Math.abs((Integer)var3.get(var5) - var1) <= 1 && Math.abs((Integer)var3.get(var6) - var2) <= 1) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   static String changed(Map<Integer, String> var0, Map<Integer, String> var1) {
      TreeSet<String> var2 = new TreeSet<>();
      HashMap<Integer, String> var3 = new HashMap<>(var0);
      var3.putAll(var1);

      for (int var5 : var3.keySet()) {
         String var6 = var0.get(var5);
         String var7 = var1.get(var5);
         if (var7 != null && !var7.equals(var6) && !var0.containsValue(var7)) {
            String var8 = number(var7);
            if (var8 != null) {
               var2.add(var8);
            }
         }
      }

      return var2.size() == 1 ? (String)var2.iterator().next() : null;
   }

   static String number(String var0) {
      Matcher var1 = NAMED.matcher(var0);
      if (var1.find()) {
         return var1.group(1);
      } else {
         String[] var2 = var0.split(" \\| ", 3);
         Matcher var3 = ALONE.matcher(var2.length > 1 ? var2[1] : var2[0]);
         return var3.find() ? var3.group(1) : null;
      }
   }

   static String name(class_310 var0) {
      return !B0.m65(var0) && (!qo.DEV || !r.numbered) ? "base" + dm.whole().stream().filter(var0x -> !var0x.donut()).count() : null;
   }

   private static enum i {
      IDLE,
      LIST,
      MENU,
      SET,
      ANSWER,
      LIST_AGAIN,
      MENU_AGAIN;
   }
}
