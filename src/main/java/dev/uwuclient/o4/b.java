package dev.uwuclient.o4;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.o.d;
import dev.uwuclient.oy.t;
import java.util.Locale;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents.AllowGame;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_310;
import net.minecraft.class_2558.class_10606;

public final class b {
   static final long WINDOW_MS = 20000L;
   private static final Pattern TOKEN = Pattern.compile("[A-Za-z0-9_\\-.:]{20,128}");
   private static final int STEADY = 300;
   private static final int AUTO_TRIES = 2;
   private static final long AUTO_PAUSE_MS = 300000L;
   private static boolean installed;
   private static boolean auto;
   private static int autoTries;
   private static int steady;
   private static long autoAt;
   private static Object steadyIn;
   private static long typedAt = -1L;

   private b() {
   }

   public static void install() {
      if (!installed) {
         installed = true;
         ClientSendMessageEvents.COMMAND.register(b::sent);
         ClientReceiveMessageEvents.ALLOW_GAME.register((AllowGame)(var0, var1) -> var1 || !auto || typedAt < 0L || find(var0) == null);
         ClientReceiveMessageEvents.GAME.register(b::heard);
         ClientReceiveMessageEvents.GAME_CANCELED.register(b::heard);
         t.install();
         dev.uwuclient.oy.r.register(new dev.uwuclient.oy.r.w() {
            @Override
            public void endTick(class_310 var1) {
               b.auto(var1);
            }
         });
      }
   }

   private static void auto(class_310 var0) {
      if (var0.field_1687 != null && var0.field_1687 == steadyIn) {
         if (++steady >= 300 && typedAt < 0L && autoTries < 2 && h.API_AUTO.enabled() && wanted(var0)) {
            long var1 = System.currentTimeMillis();
            boolean var3 = !z.looksLikeKey(h.API_KEY.get()) || k.feed() == k.m.REFUSED;
            if (var3 && (autoAt <= 0L || var1 - autoAt >= 300000L) && t.send(var0, "api")) {
               auto = true;
               autoTries++;
               autoAt = var1;
               typedAt = var1;
               qo.LOGGER.info("Goliath Checker: asked Donut SMP for an API key (/api), try {}", autoTries);
            }
         }
      } else {
         steadyIn = var0.field_1687;
         steady = 0;
      }
   }

   public static void tick() {
      if (typedAt >= 0L && System.currentTimeMillis() - typedAt > 20000L) {
         typedAt = -1L;
         if (auto) {
            qo.LOGGER.info("Goliath Checker: no key in what Donut SMP answered to /api");
            return;
         }

         d.push(B0.m50("Goliath Checker"), B0.m50("Could not read the key from /api: paste it under API key in the settings"), "key-round", false);
      }
   }

   static void sent(String var0) {
      if (!t.sendingForModule()) {
         String var1 = var0.strip().toLowerCase(Locale.ROOT);
         if ((var1.equals("api") || var1.startsWith("api ") && !var1.startsWith("api revoke")) && wanted(class_310.method_1551())) {
            auto = false;
            typedAt = System.currentTimeMillis();
         }
      }
   }

   static void heard(class_2561 var0, boolean var1) {
      if (!var1 && typedAt >= 0L) {
         String var2 = find(var0);
         if (var2 != null) {
            typedAt = -1L;
            save(var2);
         }
      }
   }

   private static boolean wanted(class_310 var0) {
      return var0.field_1724 != null
         && f.donut(var0)
         && (y.byId("goliath_checker") instanceof dev.uwuclient.o.i.z var1 && var1.enabled() || y.GOLIATH_ATLAS.enabled());
   }

   static String find(class_2561 var0) {
      Optional var1 = var0.method_27658(
         (var0x, var1x) -> var0x.method_10970() instanceof class_10606 var2x && looksLikeKey(var2x.comp_3503())
            ? Optional.of(var2x.comp_3503().strip())
            : Optional.empty(),
         class_2583.field_24360
      );
      if (var1.isPresent()) {
         return (String)var1.get();
      } else {
         String var2 = var0.getString();
         if (!var2.contains("»") && !var2.startsWith("<")) {
            String var3 = var2.toLowerCase(Locale.ROOT);
            if (!var3.contains("api") && !var3.contains("key")) {
               return null;
            } else {
               Matcher var4 = TOKEN.matcher(var2);

               while (var4.find()) {
                  if (looksLikeKey(var4.group())) {
                     return var4.group();
                  }
               }

               return null;
            }
         } else {
            return null;
         }
      }
   }

   static boolean looksLikeKey(String var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.strip();
         return var1.length() >= 20
            && z.looksLikeKey(var1)
            && var1.chars().filter(Character::isDigit).count() >= 3L
            && var1.chars().filter(Character::isLetter).count() >= 3L;
      }
   }

   private static void save(String var0) {
      boolean var1 = h.API_KEY.get().strip().equals(var0);
      h.API_KEY.set(var0);
      dev.uwuclient.e5.p.save();
      qo.LOGGER.info("Goliath Checker: saved the Donut SMP API key that /api showed{}", var1 ? " (the same as before)" : "");
      d.push(B0.m50("Goliath Checker"), B0.m50(var1 ? "Donut SMP API key: unchanged" : "Donut SMP API key saved"), "key-round", true);
   }

   static void devTyped() {
      auto = false;
      typedAt = System.currentTimeMillis();
   }

   static boolean awaiting() {
      return typedAt >= 0L;
   }
}
