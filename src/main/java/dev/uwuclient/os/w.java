package dev.uwuclient.os;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;

final class w {
   private static final String TAG = "configcheck";
   private static int checks;
   private static int failed;

   private w() {
   }

   static void run() {
      checks = 0;
      failed = 0;
      String var0 = dev.uwuclient.eb.y.HOME.forest.get();
      String var1 = dev.uwuclient.eb.y.PROFILE.portrait.get();
      y var2 = i.active();
      ArrayList<y> var3 = new ArrayList();

      try {
         n.y var4 = n.capture();
         int var5 = 0;

         for (Entry var7 : var4.settings().entrySet()) {
            var5 += ((JsonElement)var7.getValue()).getAsJsonObject().size();
         }

         log("setup A: {} modules on, {} values in {} modules", var4.modules().size(), var5, var4.settings().size());
         y var45 = i.create("configcheck A", false).entry();
         var3.add(var45);
         check("a new config from your setup is in use, nothing unsaved", i.isActive(var45) && !i.changedSinceSaved(), "");
         int var46 = mutate();
         dev.uwuclient.eb.y.HOME.forest.set("configcheck");
         dev.uwuclient.eb.y.PROFILE.portrait.set(dev.uwuclient.eb.y.PROFILE.portrait.is("Photo") ? "Skin" : "Photo");
         String var8 = dev.uwuclient.eb.y.PROFILE.portrait.get();
         dev.uwuclient.e5.p.save();
         check("A is changed since saved", i.changedSinceSaved(), "");
         check("A still holds what was saved", differences(var4.settings(), var45.settings).isEmpty(), summary(differences(var4.settings(), var45.settings)));
         n.y var9 = n.capture();
         int var10 = differences(var4.settings(), var9.settings()).size();
         log("changed {} values ({} differ from A), modules on: {} -> {}", var46, var10, var4.modules().size(), var9.modules().size());
         check("every carried value changed", var10 == var5, var10 + " of " + var5);
         check("the module set changed", !var4.modules().equals(var9.modules()), "");
         y var11 = i.create("configcheck B", false).entry();
         var3.add(var11);
         i.apply(var45);
         compare("load A", var4, n.capture());
         check("load A keeps the main menu's forest", dev.uwuclient.eb.y.HOME.forest.get().equals("configcheck"), dev.uwuclient.eb.y.HOME.forest.get());
         check("load A keeps the profile", dev.uwuclient.eb.y.PROFILE.portrait.get().equals(var8), dev.uwuclient.eb.y.PROFILE.portrait.get());
         check("A is in use", i.isActive(var45), "");
         i.apply(var11);
         compare("load B", var9, n.capture());
         r.y var12 = r.load();

         for (y var14 : var12.configs()) {
            if (var14.id.equals(var45.id)) {
               compareEntry("A from disk", var4, var14);
            } else if (var14.id.equals(var11.id)) {
               compareEntry("B from disk", var9, var14);
            }
         }

         check("library on disk names B in use", var11.id.equals(var12.active()), String.valueOf(var12.active()));
         JsonObject var47 = i.body(var45);
         check(
            "a code holds no keys or typed text", personal(var47.getAsJsonObject("settings")).isEmpty(), personal(var47.getAsJsonObject("settings")).toString()
         );
         check("a code keeps the HUD groups", var47.getAsJsonObject("settings").has(dev.uwuclient.eb.y.HUD.id()), "");
         String var48 = i.encode(var45);
         check(
            "a config code is text that starts with uwuclient-config:",
            var48.startsWith("uwuclient-config:") && var48.length() > 200,
            var48.length() + " letters"
         );
         y var15 = i.read(var48);
         check("reading a code adds nothing before you say so", var15 != null && !i.mine().contains(var15), "");
         y var16 = var15 == null ? null : i.add(var15);
         check("A's code imports, not in use", var16 != null && i.mine().contains(var16) && !i.isActive(var16), "");
         if (var16 != null) {
            var3.add(var16);
            check("an imported config keeps its name, made unique", var16.name.startsWith(var45.name) && !var16.name.equals(var45.name), var16.name);
            String var17 = var16.settings == null ? "" : var16.settings.toString();
            i.apply(var16);
            check(
               "loading an imported config does not change it (no keys come in)",
               var16.settings != null && var17.equals(var16.settings.toString()) && personal(var16.settings).isEmpty(),
               ""
            );
            n.y var18 = n.capture();
            ArrayList var19 = new ArrayList();

            for (String var21 : differences(var9.settings(), var18.settings())) {
               if (personalPath(var21)) {
                  var19.add(var21 + " (yours, should have stayed)");
               }
            }

            for (String var56 : differences(var4.settings(), var18.settings())) {
               if (!personalPath(var56)) {
                  var19.add(var56 + " (not A's)");
               }
            }

            check("a pasted code sets A's setup and keeps your keys and text", var19.isEmpty(), summary(var19));
            check("a pasted code switches A's modules", var18.modules().equals(var4.modules()), "");
         }

         i.apply(var45);
         JsonObject var49 = var45.settings.deepCopy();
         var45.settings.remove(dev.uwuclient.eb.y.INTERFACE.id());

         for (Entry var52 : var45.settings.entrySet()) {
            ((JsonElement)var52.getValue()).getAsJsonObject().remove("@key");
         }

         String var51 = var45.settings.toString();
         i.liveSaved();
         check("an old config is not changed by what it lacks", !i.changedSinceSaved(), "");
         i.apply(var45);
         dev.uwuclient.e5.p.save();
         check("loading an old config does not fill it in", var51.equals(var45.settings.toString()), "");
         var45.settings = var49;
         i.apply(var45);
         check("A just loaded is not changed", !i.changedSinceSaved(), "");
         dev.uwuclient.eb.k.t var53 = (dev.uwuclient.eb.k.t)Objects.requireNonNull(dev.uwuclient.eb.y.byId("fps")).setting("x");
         double var55 = var53.get();
         double var22 = var55 > 0.5 ? 0.25 : 0.75;
         var53.set(var22);
         dev.uwuclient.e5.p.save();
         check("moving FPS changes the setup", i.changedSinceSaved(), "");
         i.apply(var45);
         check("loading A again puts FPS back", var53.get() == var55, var53.get() + " != " + var55);
         var53.set(var22);
         dev.uwuclient.e5.p.save();
         i.apply(var11);
         i.apply(var45);
         check("A without saved changes keeps FPS where it was", var53.get() == var55, var53.get() + " != " + var55);
         var53.set(var22);
         i.update(var45);
         check("saved changes leave nothing changed", !i.changedSinceSaved(), "");
         i.apply(var11);
         i.apply(var45);
         check("A with saved changes has FPS moved", var53.get() == var22, var53.get() + " != " + var22);
         var53.set(var55);
         i.update(var45);
         compare("A after moving back", var4, n.capture());
         String var24 = var45.settings.toString() + var45.modules;
         dev.uwuclient.ej.k var25 = dev.uwuclient.eb.y.W_TAP;
         var53.set(var22);
         var25.toggle();
         dev.uwuclient.e5.p.save();
         check("your changes stay out of the config", var24.equals(var45.settings.toString() + var45.modules), "");
         check("a moved element and a switched module are 2 unsaved changes", i.unsavedChanges() == 2, i.unsavedChanges() + "");
         i.w var26 = i.revert();
         check(
            "Undo changes puts the config back",
            var53.get() == var55 && !i.changedSinceSaved() && var24.equals(var45.settings.toString() + var45.modules),
            var53.get() + ", " + i.unsavedChanges() + " unsaved"
         );
         if (var26 != null) {
            i.undo(var26);
            check("Undo in the toast brings the changes back", var53.get() == var22 && i.unsavedChanges() == 2, "");
         }

         i.revert();
         i.apply(var45);
         check("loading a config leaves it as it was", var24.equals(var45.settings.toString() + var45.modules), "");
         n.y var27 = n.capture();
         int var28 = var25.key();
         double var29 = dev.uwuclient.eb.y.INTERFACE.scale.get();
         i.n var31 = i.create("configcheck blank", true);
         var3.add(var31.entry());
         ArrayList var32 = new ArrayList();

         for (dev.uwuclient.eb.v var34 : dev.uwuclient.eb.y.all()) {
            if (n.carries(var34) && var34.category() != dev.uwuclient.eb.b.CLIENT) {
               if (var34.toggleable() && var34.switchedOn() != var34.onByDefault()) {
                  var32.add(var34.id() + " on=" + var34.switchedOn());
               }

               for (dev.uwuclient.eb.k.d var36 : var34.settings()) {
                  if (!(var36 instanceof dev.uwuclient.eb.k.k)
                     && !(var36 instanceof dev.uwuclient.eb.k.l)
                     && !(var36 instanceof dev.uwuclient.eb.k.h)
                     && !(var36 instanceof dev.uwuclient.eb.k.e)
                     && !var36.isDefault()) {
                     var32.add(var34.id() + "." + var36.id() + "=" + var36.save());
                  }
               }
            }
         }

         check("a blank config is uwu client as new", var32.isEmpty(), summary(var32));
         check("a blank config keeps your keys", var25.key() == var28, var25.key() + " != " + var28);
         check("a blank config keeps the menu's size", dev.uwuclient.eb.y.INTERFACE.scale.get() == var29, "");
         check("a blank config is in use, nothing unsaved", i.isActive(var31.entry()) && !i.changedSinceSaved(), i.unsavedChanges() + " unsaved");
         i.uncreate(var31);
         var3.remove(var31.entry());
         compare("Undo of a blank config", var27, n.capture());
         check("Undo of a blank config takes it out and puts A back in use", !i.mine().contains(var31.entry()) && i.isActive(var45), "");
      } catch (RuntimeException var43) {
         failed++;
         qo.LOGGER.error("{}: crashed", "configcheck", var43);
      } finally {
         y var38 = var3.isEmpty() ? null : (y)var3.getFirst();
         if (var38 != null && i.mine().contains(var38)) {
            i.apply(var38);
         }

         for (y var40 : var3) {
            i.delete(var40);
         }

         dev.uwuclient.eb.y.HOME.forest.set(var0);
         dev.uwuclient.eb.y.PROFILE.portrait.set(var1);
         if (var2 != null && i.mine().contains(var2)) {
            i.apply(var2);
         }

         dev.uwuclient.e5.p.save();
      }

      qo.LOGGER.info("{}: {} checks, {} failed", new Object[]{"configcheck", checks, failed});
   }

   private static int mutate() {
      int var0 = 0;
      int var1 = 0;

      for (dev.uwuclient.eb.v var3 : dev.uwuclient.eb.y.all()) {
         if (n.carries(var3)) {
            if (var3.toggleable()) {
               int var4 = 302 + var1++ % 12;
               var3.setKey(var3.key() == var4 ? var4 + 1 : var4);
               var0++;
               dev.uwuclient.eb.b var5 = var3.category();
               if ((var5 == dev.uwuclient.eb.b.HUD || var5 == dev.uwuclient.eb.b.COSMETICS) && !var3.id().equals("spotify_player")) {
                  var3.toggle();
               }
            }

            for (dev.uwuclient.eb.k.d var8 : var3.settings()) {
               if (var8 != dev.uwuclient.eb.y.INTERFACE.language && var8 != dev.uwuclient.eb.y.HOME.forest) {
                  String var6 = var8.save().toString();
                  change(var8, var1++);
                  if (!var8.save().toString().equals(var6)) {
                     var0++;
                  } else {
                     log("could not change {}.{} ({})", var3.id(), var8.id(), var6);
                  }
               }
            }
         }
      }

      return var0;
   }

   private static void change(dev.uwuclient.eb.k.d<?> var0, int var1) {
      switch (var0) {
         case dev.uwuclient.eb.k.v var4:
            var4.toggle();
            break;
         case dev.uwuclient.eb.k.t var5:
            double var13 = var5.max() - var5.min();
            double var14;
            if (var5.step() > 0.0) {
               var14 = var5.get() + var5.step() * (1 + var1 % 3);
               if (var14 > var5.max()) {
                  var14 = var5.get() - var5.step() * (1 + var1 % 3);
               }

               if (var14 < var5.min()) {
                  var14 = var5.get() + var5.step();
               }
            } else {
               var14 = var5.min() + ((var5.get() - var5.min()) / var13 + 0.37 + var1 % 5 * 0.03) % 1.0 * var13;
            }

            var5.set(var14);
            break;
         case dev.uwuclient.eb.k.y var6:
            var6.select(var6.index() + 1 + var1 % Math.max(1, var6.modes().size() - 1));
            break;
         case dev.uwuclient.eb.k.w var7:
            var7.set(var7.argb() ^ 10855845 + var1 % 7 * 66051);
            break;
         case dev.uwuclient.eb.k.l var8:
            var8.set(var8.get().isEmpty() ? "cfg" + var1 : "");
            break;
         case dev.uwuclient.eb.k.h var9:
            var9.set(var9.get().isEmpty() ? List.of(new dev.uwuclient.eb.k.h.q("Henk", "Pieter" + var1)) : List.of());
            break;
         case dev.uwuclient.eb.k.e var10:
            var10.set(var10.get().isEmpty() ? List.of("Henk" + var1 % 100) : List.of());
            break;
         case dev.uwuclient.eb.k.k var11:
            var11.set(var11.key() == 320 ? 321 : 320);
            break;
         case dev.uwuclient.eb.k.m var12:
            var12.toggle(var12.get().ids().isEmpty() ? "minecraft:stone" : var12.get().ids().getFirst());
            break;
         default:
      }
   }

   private static void compare(String var0, n.y var1, n.y var2) {
      List var3 = differences(var1.settings(), var2.settings());
      check(var0 + ": every value back", var3.isEmpty(), summary(var3));
      check(var0 + ": the same modules on", var1.modules().equals(var2.modules()), modules(var1.modules(), var2.modules()));
   }

   private static void compareEntry(String var0, n.y var1, y var2) {
      List var3 = var2.settings == null ? List.of("no settings") : differences(var1.settings(), var2.settings);
      check(var0 + ": every value kept", var3.isEmpty(), summary(var3));
      check(var0 + ": the same modules", var1.modules().equals(var2.modules), modules(var1.modules(), var2.modules));
   }

   private static List<String> differences(JsonObject var0, JsonObject var1) {
      ArrayList var2 = new ArrayList();

      for (Entry var4 : var0.entrySet()) {
         JsonObject var5 = ((JsonElement)var4.getValue()).getAsJsonObject();
         JsonObject var6 = var1.get((String)var4.getKey()) instanceof JsonObject var7 ? var7 : new JsonObject();

         for (Entry var13 : var5.entrySet()) {
            if (!((JsonElement)var13.getValue()).equals(var6.get((String)var13.getKey()))) {
               var2.add((String)var4.getKey() + "." + (String)var13.getKey() + "=" + var13.getValue() + "/" + var6.get((String)var13.getKey()));
            }
         }

         for (String var14 : var6.keySet()) {
            if (!var5.has(var14)) {
               var2.add((String)var4.getKey() + "." + var14 + " (extra)");
            }
         }
      }

      for (String var10 : var1.keySet()) {
         if (!var0.has(var10)) {
            var2.add(var10 + " (extra module)");
         }
      }

      return var2;
   }

   private static List<String> personal(JsonObject var0) {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : var0.entrySet()) {
         for (String var5 : ((JsonElement)var3.getValue()).getAsJsonObject().keySet()) {
            if (personalPath((String)var3.getKey() + "." + var5)) {
               var1.add((String)var3.getKey() + "." + var5);
            }
         }
      }

      return var1;
   }

   private static boolean personalPath(String var0) {
      int var1 = var0.indexOf(46);
      String var2 = var0.substring(0, var1);
      String var3 = var0.substring(var1 + 1);
      String var4 = var3.contains("=") ? var3.substring(0, var3.indexOf(61)) : var3;
      if (var4.equals("@key")) {
         return true;
      } else {
         dev.uwuclient.eb.v var5 = dev.uwuclient.eb.y.byId(var2);
         dev.uwuclient.eb.k.d var6 = var5 == null ? null : var5.setting(var4);
         return var6 instanceof dev.uwuclient.eb.k.k
            || var5 != dev.uwuclient.eb.y.HUD
               && (var6 instanceof dev.uwuclient.eb.k.l || var6 instanceof dev.uwuclient.eb.k.h || var6 instanceof dev.uwuclient.eb.k.e);
      }
   }

   private static String modules(Set<String> var0, Set<String> var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      var0.stream().filter(var1x -> !var1.contains(var1x)).forEach(var2::add);
      var1.stream().filter(var1x -> !var0.contains(var1x)).forEach(var3::add);
      return "missing " + var2 + ", extra " + var3;
   }

   private static String summary(List<String> var0) {
      return var0.size() + " wrong" + (var0.isEmpty() ? "" : ": " + String.join(", ", var0.subList(0, Math.min(12, var0.size()))));
   }

   private static void check(String var0, boolean var1, String var2) {
      checks++;
      if (!var1) {
         failed++;
      }

      qo.LOGGER.info("{}: {} {}{}", new Object[]{"configcheck", var1 ? "PASS" : "FAIL", var0, !var1 && !var2.isEmpty() ? " - " + var2 : ""});
   }

   private static void log(String var0, Object... var1) {
      qo.LOGGER.info("configcheck: " + var0, var1);
   }
}
