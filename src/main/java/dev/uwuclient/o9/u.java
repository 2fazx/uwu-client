package dev.uwuclient.o9;

import com.mojang.authlib.GameProfile;
import dev.uwuclient.eb.y;
import dev.uwuclient.i.c;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1068;
import net.minecraft.class_1109;
import net.minecraft.class_1934;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3414;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class u {
   private static final long SETTLE_MS = 3000L;
   private static final long GATHER_MS = 450L;
   private static final long GATHER_MAX_MS = 1200L;
   private static final long REPEAT_MS = 20000L;
   private static final Pattern NAME = Pattern.compile("[.*]?[A-Za-z0-9_]{3,16}");
   private static final Map<UUID, u.d> SEEN = new HashMap<>();
   private static final Set<UUID> LISTED = new HashSet<>();
   private static final List<u.q> WATCHING = new ArrayList<>();
   private static final Map<UUID, Long> ALERTED = new HashMap<>();
   private static final List<u.q> BATCH = new ArrayList<>();
   private static u.h batchKind = u.h.SWITCHED;
   private static long batchFirst;
   private static long batchLast;
   private static class_634 connection;
   private static long settleUntil;
   private static boolean restart;

   private u() {
   }

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(u::tick);
   }

   static k module() {
      return y.ANTI_VANISH;
   }

   static void restart() {
      restart = true;
   }

   static List<u.q> watching() {
      return Collections.unmodifiableList(WATCHING);
   }

   static boolean watched(u.q var0) {
      return WATCHING.contains(var0);
   }

   private static void tick(class_310 var0) {
      class_634 var1 = var0.method_1562();
      if (restart || var1 != connection || !module().enabled()) {
         clear();
         restart = false;
         connection = module().enabled() ? var1 : null;
         settleUntil = System.currentTimeMillis() + 3000L;
      }

      if (connection != null && var0.field_1724 != null) {
         long var2 = System.currentTimeMillis();
         UUID var4 = var0.field_1724.method_5667();
         LISTED.clear();

         for (class_640 var6 : connection.method_2880()) {
            GameProfile var7 = var6.method_2966();
            UUID var8 = var7.id();
            String var9 = var7.name();
            if (var8 != null && var9 != null && !var8.equals(var4) && NAME.matcher(var9).matches()) {
               LISTED.add(var8);
               boolean var10 = var6.method_2958() == class_1934.field_9219;
               u.d var11 = SEEN.get(var8);
               if (var11 == null) {
                  SEEN.put(var8, new u.d(var9, var10));
                  if (var10) {
                     found(var8, var9, var2 < settleUntil ? u.h.PRESENT : u.h.JOINED, var2);
                  }
               } else if (var11.spectating != var10) {
                  var11.spectating = var10;
                  if (var10) {
                     found(var8, var9, u.h.SWITCHED, var2);
                  } else {
                     lost(var8, var9, false);
                  }
               }
            }
         }

         Iterator var12 = SEEN.entrySet().iterator();

         while (var12.hasNext()) {
            Entry var13 = (Entry)var12.next();
            if (!LISTED.contains(var13.getKey())) {
               if (((u.d)var13.getValue()).spectating) {
                  lost((UUID)var13.getKey(), ((u.d)var13.getValue()).name, true);
               }

               var12.remove();
            }
         }

         if (!BATCH.isEmpty() && (var2 - batchLast >= 450L || var2 - batchFirst >= 1200L)) {
            g.show(List.copyOf(BATCH), batchKind);
            BATCH.clear();
         }
      }
   }

   private static void found(UUID var0, String var1, u.h var2, long var3) {
      if (module().watches(var1)) {
         u.q var5 = new u.q(var0, var1);
         WATCHING.removeIf(var1x -> var1x.id.equals(var0));
         WATCHING.add(var5);
         Long var6 = ALERTED.get(var0);
         if (var6 == null || var3 - var6 >= 20000L) {
            ALERTED.put(var0, var3);
            if (BATCH.isEmpty()) {
               batchFirst = var3;
               batchKind = var2;
            } else if (var2 != batchKind) {
               batchKind = var2 != u.h.SWITCHED && batchKind != u.h.PRESENT ? batchKind : var2;
            }

            batchLast = var3;
            BATCH.add(var5);
         }
      }
   }

   private static void lost(UUID var0, String var1, boolean var2) {
      boolean var3 = WATCHING.removeIf(var1x -> var1x.id.equals(var0));
      BATCH.removeIf(var1x -> var1x.id.equals(var0));
      if (var3 && module().comeBack.enabled()) {
         String var4 = c.plain(var1);
         dev.uwuclient.o.d.push(module().name(), var2 ? var4 + " left the server" : var4 + " left spectator", "eye-dashed", false);
      }
   }

   private static void clear() {
      SEEN.clear();
      WATCHING.clear();
      BATCH.clear();
      ALERTED.clear();
      g.clear();
   }

   static class_2960 skin(u.q var0) {
      class_634 var1 = class_310.method_1551().method_1562();
      class_640 var2 = var1 == null ? null : var1.method_2871(var0.id);
      if (var2 != null) {
         var0.skin = var2.method_52810().comp_1626().comp_3627();
      }

      return var0.skin != null ? var0.skin : class_1068.method_4648(var0.id).comp_1626().comp_3627();
   }

   static void announce(u.q var0) {
      k var1 = module();
      if (var1.sound.enabled()) {
         class_3414 var2 = j.of(var0.name);
         class_3414 var3 = var2 != null ? var2 : j.CHIME;
         class_310.method_1551().method_1483().method_4873(class_1109.method_4757(var3, 1.0F, var1.volume.floatValue()));
      }
   }

   static void demo(List<String> var0, u.h var1) {
      ArrayList var2 = new ArrayList();

      for (String var4 : var0) {
         u.q var5 = new u.q(UUID.nameUUIDFromBytes(("OfflinePlayer:" + var4).getBytes(StandardCharsets.UTF_8)), var4);
         WATCHING.removeIf(var1x -> var1x.name.equals(var4));
         WATCHING.add(var5);
         var2.add(var5);
      }

      if (!var2.isEmpty()) {
         g.show(var2, var1);
      }
   }

   static void demoClear() {
      WATCHING.clear();
   }

   private static final class d {
      final String name;
      boolean spectating;

      d(String var1, boolean var2) {
         this.name = var1;
         this.spectating = var2;
      }
   }

   static enum h {
      SWITCHED("Switched to spectator"),
      JOINED("Joined in spectator"),
      PRESENT("Already in spectator");

      final String line;

      private h(String var3) {
         this.line = var3;
      }
   }

   public static final class q {
      final UUID id;
      final String name;
      class_2960 skin;

      q(UUID var1, String var2) {
         this.id = var1;
         this.name = var2;
      }

      public String name() {
         return this.name;
      }
   }
}
