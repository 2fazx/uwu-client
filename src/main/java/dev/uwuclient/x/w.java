package dev.uwuclient.x;

import dev.uwuclient.qo;
import dev.uwuclient.mixin.M1430;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3675;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_642;

public final class w {
   public static final int WITHER_SPAWNED = 1023;
   private static t survey;
   private static String surveyKey;
   private static d links;
   private static boolean clearHeld;
   private static long lastSave;
   private static long lastWitherToast;
   private static boolean demanded;
   private static List<g> shownList = List.of();
   private static long shownFrame = -1L;
   private static t shownSurvey;

   private w() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(w::tick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var0, var1) -> close());
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> close());
   }

   static h module() {
      return dev.uwuclient.eb.y.CHUNK_FINDER;
   }

   private static boolean on() {
      return module().enabled() || demanded;
   }

   public static void lookFor(boolean var0) {
      demanded = var0;
   }

   public static List<w.m> leads(class_310 var0) {
      ArrayList var1 = new ArrayList();

      for (g var3 : shown(var0)) {
         var1.add(new w.m(var3.x, var3.z, var3.confidence(), tier(var3) == 2, var3.title(tier(var3) == 2)));
      }

      return var1;
   }

   static t survey() {
      return survey;
   }

   static d links() {
      return links;
   }

   static int viewDistance() {
      class_634 var0 = class_310.method_1551().method_1562();
      int var1 = var0 == null ? 0 : ((M1430)var0).uwuclient$viewDistance();
      return var1 > 0 ? var1 : class_310.method_1551().field_1690.method_38521();
   }

   static long ping(class_310 var0) {
      class_634 var1 = var0.method_1562();
      class_640 var2 = var1 != null && var0.field_1724 != null ? var1.method_2871(var0.field_1724.method_5667()) : null;
      return var2 == null ? 0L : Math.max(0, Math.min(1000, var2.method_2959()));
   }

   static class_2338 spawn(class_638 var0) {
      return var0.method_74854().method_74897();
   }

   static void log(String var0) {
      if (qo.DEV) {
         qo.LOGGER.info("[chunk finder] {}", var0);
      }
   }

   public static void onChunk(int var0, int var1) {
      t var2 = survey;
      class_310 var3 = class_310.method_1551();
      if (var2 != null && on() && var3.field_1687 != null) {
         var2.onChunk(var3, var3.field_1687, var0, var1, System.currentTimeMillis());
      }
   }

   public static void onForget(int var0, int var1) {
      t var2 = survey;
      if (var2 != null) {
         var2.forget(var0, var1);
      }
   }

   public static void onGlobalEvent(int var0, class_2338 var1) {
      t var2 = survey;
      if (var2 != null && on() && var0 == 1023) {
         var2.onWither(class_310.method_1551(), var1, System.currentTimeMillis());
      }
   }

   static void portalFound(d.y var0) {
      class_310 var1 = class_310.method_1551();
      log("Nether portal at " + var0.x + " " + var0.y + " " + var0.z + " leads to about " + var0.overworldX() + " " + var0.overworldZ());
      if (module().enabled() && module().notify.get() && var1.field_1724 != null) {
         dev.uwuclient.o.d.push("Chunk Finder", "Portal link · " + var0.overworldX() + " " + var0.overworldZ() + " in the overworld", "door-open", true);
      }
   }

   static void witherHeard(double[] var0, class_2338 var1, f.q var2, boolean var3) {
      long var4 = System.currentTimeMillis();
      if (module().enabled() && module().notify.get() && var4 - lastWitherToast >= (var3 ? 4000 : 20000)) {
         lastWitherToast = var4;
         double var6 = var1.method_10263() + 0.5 - var0[0];
         double var8 = var1.method_10260() + 0.5 - var0[2];

         String var10 = switch (var2) {
            case FLAT -> (var3 ? "Wither under Y 0 · Y " : "Wither spawned · Y ") + var1.method_10264() + " · " + compass(var6, var8);
            case EXACT -> "Wither spawned nearby · Y " + var1.method_10264() + " · " + compass(var6, var8);
            default -> "Wither spawned · " + compass(var6, var8) + (var1.method_10264() + 0.5 < var0[1] - 3.0 ? ", below" : "");
         };
         dev.uwuclient.o.d.push("Chunk Finder", var10, "skull", var3);
      }
   }

   static void enabled() {
   }

   static void disabled() {
      close();
   }

   private static void close() {
      t var0 = survey;
      if (var0 != null) {
         n.save(var0);
      }

      if (links != null) {
         links.save();
      }

      survey = null;
      surveyKey = null;
      links = null;
      y.reset();
   }

   private static void tick(class_310 var0) {
      class_638 var1 = var0.field_1687;
      if (on() && var1 != null && var0.field_1724 != null) {
         String var2 = serverKey(var0);
         String var3 = var2 + "|" + var1.method_27983().method_29177();
         t var4 = survey;
         d var5 = links;
         if (var4 == null || var5 == null || !var3.equals(surveyKey)) {
            if (var4 != null) {
               n.save(var4);
            }

            if (var5 == null || !var5.server().equals(var2)) {
               if (var5 != null) {
                  var5.save();
               }

               var5 = links = new d(var2);
               if (module().memory.is("Per server")) {
                  var5.load();
               }
            }

            var4 = survey = new t(var2, var1, var5);
            surveyKey = var3;
            if (module().memory.is("Per server")) {
               n.load(var4);
            }

            log("survey of " + var3);
         }

         long var6 = System.currentTimeMillis();
         var4.tick(var0, var1, var6);
         note(var4, var5);
         announce(var0, var4);
         pollClearKey(var0, var4, var5);
         if (var6 - lastSave > 60000L) {
            lastSave = var6;
            if (var4.dirty) {
               var4.dirty = false;
               n.save(var4);
            }

            var5.save();
         }
      } else {
         if (survey != null && (var1 == null || !on())) {
            close();
         }
      }
   }

   private static void note(t var0, d var1) {
      if (!var0.noted && var0.settled() && var0.overworldLike) {
         var0.noted = true;
         String var2 = var0.masked() ? "Hidden below Y " + var0.hideY() + " · " + var1.all().size() + " portal links" : "No hidden layer here";
         if (module().enabled()) {
            dev.uwuclient.o.d.push("Chunk Finder", var2, "scan-search", var0.masked());
         }

         log(var2);
      }
   }

   private static void announce(class_310 var0, t var1) {
      h var2 = module();

      for (g var4 : var1.finds()) {
         int var5 = tier(var4);
         if (var5 == 2 && var4.announced < 2) {
            var4.announced = 2;
            if (var2.enabled() && var2.notify.get() && var0.field_1724 != null) {
               dev.uwuclient.o.d.push("Chunk Finder", "Likely base · " + distanceText(var0, var4), "scan-search", true);
            }
         } else if (var5 == 1 && var4.announced < 1) {
            var4.announced = 1;
         }
      }
   }

   static int tier(g var0) {
      h var1 = module();
      float var2 = var0.confidence();
      if (!(var2 >= var1.likelyAt()) && (!(var2 >= var1.showAt()) || var0.signals() < 2)) {
         return var2 >= var1.showAt() ? 1 : 0;
      } else {
         return 2;
      }
   }

   static List<g> shown(class_310 var0) {
      t var1 = survey;
      long var2 = dev.uwuclient.er.t.get().frame();
      if (var2 == shownFrame && var1 == shownSurvey) {
         return shownList;
      } else {
         shownFrame = var2;
         shownSurvey = var1;
         ArrayList<g> var4 = new ArrayList<>();
         shownList = var4;
         if (var1 != null && var0.field_1724 != null) {
            for (g var6 : var1.finds()) {
               if (tier(var6) > 0) {
                  var4.add(var6);
               }
            }

            double var9 = var0.field_1724.method_23317();
            double var7 = var0.field_1724.method_23321();
            var4.sort(Comparator.comparingDouble(var4x -> (var4x.x - var9) * (var4x.x - var9) + (var4x.z - var7) * (var4x.z - var7)));
            return var4;
         } else {
            return var4;
         }
      }
   }

   static String distanceText(class_310 var0, g var1) {
      if (var0.field_1724 == null) {
         return "";
      } else {
         double var2 = var1.x - var0.field_1724.method_23317();
         double var4 = var1.z - var0.field_1724.method_23321();
         int var6 = (int)Math.round(Math.hypot(var2, var4));
         return var6 + " m " + compass(var2, var4);
      }
   }

   static String compass(double var0, double var2) {
      double var4 = Math.toDegrees(Math.atan2(var0, -var2));
      int var6 = Math.floorMod(Math.round(var4 / 45.0), 8);

      return switch (var6) {
         case 0 -> "north";
         case 1 -> "north-east";
         case 2 -> "east";
         case 3 -> "south-east";
         case 4 -> "south";
         case 5 -> "south-west";
         case 6 -> "west";
         default -> "north-west";
      };
   }

   private static void pollClearKey(class_310 var0, t var1, d var2) {
      int var3 = module().clear.key();
      boolean var4 = var3 != -1 && var0.field_1755 == null && var3 > 0 && class_3675.method_15987(var0.method_22683(), var3);
      if (var4 && !clearHeld) {
         var1.book.clear();
         var1.withers.clear();
         var2.clear();
         var1.dirty = true;
         n.save(var1);
         var2.save();
         dev.uwuclient.o.d.push("Chunk Finder", "Finds cleared", "scan-search", false);
      }

      clearHeld = var4;
   }

   private static String serverKey(class_310 var0) {
      class_642 var1 = var0.method_1558();
      if (var1 != null && !var0.method_1542()) {
         return var1.field_3761.toLowerCase(Locale.ROOT);
      } else {
         return var0.method_1576() != null ? "singleplayer-" + var0.method_1576().method_27728().method_150() : "unknown";
      }
   }

   public static void render() {
      if (module().enabled() && survey != null) {
         y.render(class_310.method_1551(), survey);
      }
   }

   public static void dev(String var0) {
      x.run(var0);
   }

   public record m(double x, double z, double confidence, boolean likely, String title) {
   }
}
