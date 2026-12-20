package dev.uwuclient.os;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.uwuclient.qo;
import dev.uwuclient.qe.dd;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;

public final class n {
   static final String KEY = "@key";

   private n() {
   }

   static boolean carries(dev.uwuclient.eb.v var0) {
      dev.uwuclient.eb.b var1 = var0.category();
      return var0 != dev.uwuclient.eb.y.PROFILE && var1 != dev.uwuclient.eb.b.PROFILE && var1 != dev.uwuclient.eb.b.CONFIGS;
   }

   private static boolean carries(dev.uwuclient.eb.v var0, dev.uwuclient.eb.k.d<?> var1) {
      return var1 != dev.uwuclient.eb.y.INTERFACE.language && var1 != dev.uwuclient.eb.y.HOME.forest;
   }

   private static boolean personal(dev.uwuclient.eb.v var0, dev.uwuclient.eb.k.d<?> var1) {
      if (var0 instanceof dd var2 && var1 == var2.loop) {
         return true;
      } else {
         return var1 instanceof dev.uwuclient.eb.k.k
            ? true
            : (var1 instanceof dev.uwuclient.eb.k.l || var1 instanceof dev.uwuclient.eb.k.h || var1 instanceof dev.uwuclient.eb.k.e)
               && var0 != dev.uwuclient.eb.y.HUD;
      }
   }

   static n.y capture() {
      LinkedHashSet var0 = new LinkedHashSet();
      JsonObject var1 = new JsonObject();

      for (dev.uwuclient.eb.v var3 : dev.uwuclient.eb.y.all()) {
         if (carries(var3)) {
            if (var3.switchedOn()) {
               var0.add(var3.id());
            }

            JsonObject var4 = new JsonObject();
            if (var3.toggleable()) {
               var4.addProperty("@key", var3.key());
            }

            for (dev.uwuclient.eb.k.d var6 : var3.settings()) {
               if (carries(var3, var6)) {
                  try {
                     var4.add(var6.id(), var6.save());
                  } catch (RuntimeException var8) {
                     qo.LOGGER.warn("Could not keep {}.{} in a config", new Object[]{var3.id(), var6.id(), var8});
                  }
               }
            }

            if (!var4.isEmpty()) {
               var1.add(var3.id(), var4);
            }
         }
      }

      return new n.y(var0, var1);
   }

   static List<String> liveModules() {
      ArrayList var0 = new ArrayList();

      for (dev.uwuclient.eb.v var2 : dev.uwuclient.eb.y.all()) {
         if (var2.switchedOn() && carries(var2)) {
            var0.add(var2.id());
         }
      }

      return var0;
   }

   static JsonObject renamed(JsonObject var0) {
      if (var0 != null && var0.get("opsec_avengers") instanceof JsonObject var1) {
         var0.add("opsec_avengers", dev.uwuclient.ot.h.migrate(var1));
      }

      return var0;
   }

   static JsonObject carried(JsonObject var0) {
      renamed(var0);
      JsonObject var1 = new JsonObject();

      for (dev.uwuclient.eb.v var3 : dev.uwuclient.eb.y.all()) {
         if (carries(var3) && var0.get(var3.id()) instanceof JsonObject var4) {
            JsonObject var9 = new JsonObject();
            if (var3.toggleable() && var4.get("@key") instanceof JsonPrimitive var6) {
               var9.add("@key", var6);
            }

            for (dev.uwuclient.eb.k.d var11 : var3.settings()) {
               JsonElement var8 = var4.get(var11.id());
               if (var8 != null && carries(var3, var11)) {
                  var9.add(var11.id(), var8);
               }
            }

            if (!var9.isEmpty()) {
               var1.add(var3.id(), var9);
            }
         }
      }

      return var1;
   }

   static JsonObject shareable(JsonObject var0) {
      if (var0 == null) {
         return null;
      } else {
         renamed(var0);
         JsonObject var1 = new JsonObject();

         for (Entry var3 : var0.entrySet()) {
            if (var3.getValue() instanceof JsonObject var4) {
               dev.uwuclient.eb.v var10 = dev.uwuclient.eb.y.byId((String)var3.getKey());
               JsonObject var6 = new JsonObject();

               for (Entry var8 : var4.entrySet()) {
                  if (!((String)var8.getKey()).equals("@key")) {
                     dev.uwuclient.eb.k.d var9 = var10 == null ? null : var10.setting((String)var8.getKey());
                     if (var9 == null || !personal(var10, var9)) {
                        var6.add((String)var8.getKey(), ((JsonElement)var8.getValue()).deepCopy());
                     }
                  }
               }

               if (!var6.isEmpty()) {
                  var1.add((String)var3.getKey(), var6);
               }
            }
         }

         return var1;
      }
   }

   static List<String> carriedModules(List<String> var0) {
      ArrayList var1 = new ArrayList();

      for (String var3 : var0) {
         dev.uwuclient.eb.v var4 = dev.uwuclient.eb.y.byId(var3);
         if (var4 == null || carries(var4)) {
            var1.add(var3);
         }
      }

      return var1;
   }

   static boolean matches(dev.uwuclient.os.y var0, n.y var1) {
      return differences(var0, var1, true) == 0;
   }

   static int differences(dev.uwuclient.os.y var0, n.y var1) {
      return differences(var0, var1, false);
   }

   private static int differences(dev.uwuclient.os.y var0, n.y var1, boolean var2) {
      int var3 = 0;

      for (dev.uwuclient.eb.v var5 : dev.uwuclient.eb.y.all()) {
         if (var5.toggleable() && carries(var5) && var0.modules.contains(var5.id()) != var1.modules().contains(var5.id())) {
            if (var2) {
               return 1;
            }

            var3++;
         }
      }

      if (var0.settings == null) {
         return var3;
      } else {
         for (Entry var12 : var0.settings.entrySet()) {
            if (var12.getValue() instanceof JsonObject var6 && var1.settings().get((String)var12.getKey()) instanceof JsonObject var7) {
               for (Entry var9 : var6.entrySet()) {
                  JsonElement var10 = var7.get((String)var9.getKey());
                  if (var10 != null && !var10.equals(var9.getValue())) {
                     if (var2) {
                        return 1;
                     }

                     var3++;
                  }
               }
            }
         }

         return var3;
      }
   }

   static void blank() {
      for (dev.uwuclient.eb.v var1 : dev.uwuclient.eb.y.all()) {
         if (carries(var1)) {
            boolean var2 = var1.category() == dev.uwuclient.eb.b.CLIENT;

            for (dev.uwuclient.eb.k.d var4 : var1.settings()) {
               if (carries(var1, var4) && !personal(var1, var4) && (!var2 || dev.uwuclient.o.q.layout(var4))) {
                  var4.reset();
               }
            }

            if (!var2 && var1.toggleable()) {
               try {
                  var1.setEnabled(var1.onByDefault());
               } catch (RuntimeException var5) {
                  qo.LOGGER.error("Could not switch {} for a blank config", var1.id(), var5);
               }
            }
         }
      }

      dev.uwuclient.e5.p.save();
   }

   static n.q changes(JsonObject var0, n.y var1) {
      if (var0 == null) {
         return n.q.NONE;
      } else {
         int var2 = 0;
         boolean var3 = false;
         boolean var4 = false;
         boolean var5 = false;

         for (dev.uwuclient.eb.v var7 : dev.uwuclient.eb.y.all()) {
            if (carries(var7) && var0.get(var7.id()) instanceof JsonObject var8 && var1.settings().get(var7.id()) instanceof JsonObject var9) {
               JsonElement var15 = var8.get("@key");
               if (var7.toggleable() && var15 != null && !var15.equals(var9.get("@key"))) {
                  var5 = true;
               }

               for (dev.uwuclient.eb.k.d var12 : var7.settings()) {
                  JsonElement var13 = var8.get(var12.id());
                  if (var13 != null && carries(var7, var12) && !var13.equals(var9.get(var12.id()))) {
                     if (var12 instanceof dev.uwuclient.eb.k.k) {
                        var5 = true;
                     } else if (dev.uwuclient.o.q.layout(var12)) {
                        var3 = true;
                     } else if (var12 == dev.uwuclient.eb.y.INTERFACE.scale) {
                        var4 = true;
                     } else {
                        var2++;
                     }
                  }
               }
            }
         }

         return new n.q(var2, var3, var4, var5);
      }
   }

   static void apply(Set<String> var0, JsonObject var1) {
      renamed(var1);

      for (dev.uwuclient.eb.v var3 : dev.uwuclient.eb.y.all()) {
         if (carries(var3)) {
            JsonObject var4 = var1 != null && var1.get(var3.id()) instanceof JsonObject var5 ? var5 : null;
            if (var4 != null && var3.id().equals("target_strafe")) {
               var4 = dev.uwuclient.eq.l.migrate(var4);
            }

            if (var4 != null) {
               for (dev.uwuclient.eb.k.d var13 : var3.settings()) {
                  JsonElement var7 = var4.get(var13.id());
                  if (var7 != null && carries(var3, var13)) {
                     try {
                        var13.load(var7);
                     } catch (RuntimeException var9) {
                        qo.LOGGER.warn("Ignoring {}.{} = {} from a config", new Object[]{var3.id(), var13.id(), var7});
                     }
                  }
               }

               if (var3.toggleable() && var4.get("@key") instanceof JsonPrimitive var12 && var12.isNumber()) {
                  var3.setKey(var12.getAsInt());
               }
            }

            if (var3.toggleable()) {
               try {
                  var3.setEnabled(var0.contains(var3.id()) && (var3 != dev.uwuclient.eb.y.AUTO_BASE_FINDER || var3.switchedOn()));
               } catch (RuntimeException var10) {
                  qo.LOGGER.error("Could not switch {} for a config", var3.id(), var10);
               }
            }
         }
      }

      dev.uwuclient.e5.p.save();
   }

   record q(int settings, boolean hud, boolean menuSize, boolean keys) {
      static final n.q NONE = new n.q(0, false, false, false);

      boolean any() {
         return this.settings > 0 || this.hud || this.menuSize || this.keys;
      }
   }

   public record y(Set<String> modules, JsonObject settings) {
   }
}
