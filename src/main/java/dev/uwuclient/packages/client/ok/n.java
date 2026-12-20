package dev.uwuclient.packages.client.ok;

import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.ec.i;
import dev.uwuclient.os.m;
import dev.uwuclient.ov.x;
import dev.uwuclient.packages.client.e2.p;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;

public final class n {
   private static final long EVERY = 180000L;
   private static final long BACK_OFF = 60000L;
   private static long nextAt;
   private static long lastUpload;
   private static boolean busy;
   private static boolean wanted;
   private static boolean inWorld;
   private static int ticks;

   private n() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(n::tick);
      ClientLifecycleEvents.CLIENT_STOPPING.register(n::stopping);
   }

   static void soon() {
      nextAt = Math.min(nextAt, System.currentTimeMillis() + 5000L);
   }

   private static void tick(class_310 var0) {
      if (++ticks % 20 == 0) {
         long var1 = System.currentTimeMillis();
         boolean var3 = y.PROFILE.sync.enabled();
         if (wanted != var3) {
            wanted = var3;
            nextAt = 0L;
         }

         if (inWorld && var0.field_1687 == null && var1 - lastUpload >= 15000L) {
            soon();
         }

         inWorld = var0.field_1687 != null;
         if (!busy) {
            if (!var3) {
               if (dev.uwuclient.ov.v.profileShown() && var1 >= nextAt) {
                  forget(var0, var1);
               }
            } else if (dev.uwuclient.ov.v.linked() && x.allows() && !w.demo() && var1 >= nextAt) {
               send(var0, var1);
            }
         }
      }
   }

   private static void send(class_310 var0, long var1) {
      String var3 = token();
      if (var3 != null) {
         busy = true;
         nextAt = var1 + 180000L;
         lastUpload = var1;
         upload(var3).whenComplete((var1x, var2) -> var0.execute(() -> {
            busy = false;
            if (var2 == null) {
               dev.uwuclient.ov.v.profileShown(true);
            } else {
               if (wanted) {
                  nextAt = System.currentTimeMillis() + 60000L;
               }

               qo.LOGGER.info("Profile: not shown on the website yet ({})", String.valueOf(m.refusal(var2)));
            }
         }));
      }
   }

   private static CompletableFuture<JsonObject> upload(String var0) {
      JsonObject var1 = w.data().save();
      var1.remove("journey");
      var1.remove("live");
      CompletableFuture<String> var2 = y.PROFILE.photoPortrait() ? p.websitePortrait() : CompletableFuture.completedFuture("");
      return var2.<JsonObject, JsonObject>thenCombine(CompletableFuture.supplyAsync(dev.uwuclient.ov.v::machine), (var1x, var2x) -> {
         if (var1x != null) {
            if (var1x.isEmpty()) {
               var1.add("portrait", JsonNull.INSTANCE);
            } else {
               var1.addProperty("portrait", var1x);
            }
         }

         var2x.add("profile", var1);
         return (JsonObject)var2x;
      }).thenCompose(var1x -> m.call("PUT", "/api/client/profile", var1x, var0));
   }

   private static void stopping(class_310 var0) {
      if (!busy && y.PROFILE.sync.enabled() && dev.uwuclient.ov.v.linked() && x.allows() && !w.demo() && System.currentTimeMillis() - lastUpload >= 15000L) {
         String var1 = token();
         if (var1 != null) {
            try {
               upload(var1).get(2L, TimeUnit.SECONDS);
               dev.uwuclient.ov.v.profileShown(true);
            } catch (InterruptedException var3) {
               Thread.currentThread().interrupt();
            } catch (ExecutionException | TimeoutException var4) {
               qo.LOGGER.debug("Profile: final update deferred until next start");
            }
         }
      }
   }

   private static void forget(class_310 var0, long var1) {
      String var3 = token();
      if (var3 != null) {
         busy = true;
         nextAt = var1 + 60000L;
         m.call("DELETE", "/api/client/profile", null, var3).whenComplete((var1x, var2) -> var0.execute(() -> {
            busy = false;
            if (var2 == null) {
               dev.uwuclient.ov.v.profileShown(false);
               nextAt = 0L;
            }
         }));
      }
   }

   private static String token() {
      try {
         return i.secret();
      } catch (IOException var1) {
         return null;
      }
   }

}
