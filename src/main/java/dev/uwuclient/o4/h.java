package dev.uwuclient.o4;

import dev.uwuclient.qf;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.t;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_310;
import net.minecraft.class_3675;

public final class h extends v {
   private static final long SWITCH_MS = 20000L;
   private static long onDonutAt;
   public static final dev.uwuclient.eb.k.l API_KEY = new dev.uwuclient.eb.k.l(
         "api_key", "API key", "Your own key for Donut SMP's API. uwu client gets it by itself; it goes to Donut SMP alone", "", 128
      )
      .masked()
      .placeholder("Filled in by itself");
   public static final dev.uwuclient.eb.k.v API_AUTO = new dev.uwuclient.eb.k.v(
      "api_auto", "Get the key by itself", "Without a key, uwu client sends /api for you once on Donut SMP and keeps the key it answers with", true
   );
   public final dev.uwuclient.eb.k.k key = this.add(new dev.uwuclient.eb.k.k("atlas_key", "Atlas key", "Opens the Goliath Atlas"));
   public final dev.uwuclient.eb.k.v staff = this.section("Who").bool("staff", "Staff", "Donut SMP's staff, every rank", true);
   public final dev.uwuclient.eb.k.v media = this.bool("media", "Media", "Donut SMP's media", true);
   public final dev.uwuclient.eb.k.l apiKey;
   public final t refresh;
   public final dev.uwuclient.eb.k.e findPlayers;
   public final List<dev.uwuclient.eb.k.v> findRegions;
   public final dev.uwuclient.eb.k.k findKey;
   private boolean keyWasDown;
   private boolean findWasDown;

   public h() {
      super("goliath_atlas", "Goliath Atlas", "Every goliath of Donut SMP on one big map, with the staff and media on each", "map", dev.uwuclient.eb.b.UTILITY);
      this.section("Donut SMP API");
      this.add(API_AUTO);
      this.apiKey = this.add(API_KEY);
      this.refresh = this.number("refresh", "Refresh", "How often each of them is looked up again", 60.0, 30.0, 300.0, 10.0, t.j.unit(" s"));
      this.section("Find players");
      this.findPlayers = this.add(new dev.uwuclient.eb.k.e("find_players", "Players", "Who to find: anyone, with a role or without", "Name"));
      ArrayList var1 = new ArrayList();

      for (o.l var3 : p.searchable()) {
         var1.add(this.bool("find_" + var3.name().toLowerCase(Locale.ROOT), var3.title, "A region the search looks in", true));
      }

      this.findRegions = List.copyOf(var1);
      this.findKey = this.add(new dev.uwuclient.eb.k.k("find_key", "Find key", "Starts the search in the game, and stops it again"));
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   public boolean findRegion(d<?> var1) {
      return var1 instanceof dev.uwuclient.eb.k.v var2 && this.findRegions.contains(var2);
   }

   public List<o.l> findRegions() {
      List var1 = p.searchable();
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1.size() && var3 < this.findRegions.size(); var3++) {
         if (this.findRegions.get(var3).enabled()) {
            var2.add((o.l)var1.get(var3));
         }
      }

      return var2;
   }

   public dev.uwuclient.eb.k.v findRegionSetting(o.l var1) {
      int var2 = p.searchable().indexOf(var1);
      return var2 >= 0 && var2 < this.findRegions.size() ? this.findRegions.get(var2) : null;
   }

   public String startFind() {
      List var1 = this.findPlayers.names();
      if (var1.isEmpty()) {
         return "Add the players to find first";
      } else {
         List var2 = this.findRegions();
         if (var2.isEmpty()) {
            return "Choose a region first";
         } else {
            class_310 var3 = class_310.method_1551();
            if (var3.field_1724 != null && var3.method_1562() != null && f.donut(var3)) {
               y.GOLIATH_RTP.find(var1, var2);
               return null;
            } else {
               return "Join Donut SMP first";
            }
         }
      }
   }

   public void stopFind() {
      if (y.GOLIATH_RTP.seeking()) {
         y.GOLIATH_RTP.setEnabled(false);
      }
   }

   @Override
   protected void onEnable() {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var1.field_1687 != null) {
         var1.execute(() -> {
            if (this.enabled() && var1.field_1724 != null) {
               e.open(e.v.ATLAS, false);
            }
         });
      }
   }

   private void tick(class_310 var1) {
      int var2 = this.key.key();
      if (var2 > 0 && var1.field_1755 == null && var1.field_1724 != null && var1.method_18506() == null) {
         boolean var3 = class_3675.method_15987(var1.method_22683(), var2);
         if (var3 && !this.keyWasDown && qf.allows(this.id()) && dev.uwuclient.ov.x.allows()) {
            if (this.switchedOn()) {
               e.open(e.v.ATLAS, false);
            } else {
               this.setEnabled(true);
            }
         }

         this.keyWasDown = var3;
      } else {
         this.keyWasDown = false;
      }

      int var6 = this.findKey.key();
      if (var6 > 0 && var1.field_1755 == null && var1.field_1724 != null && var1.method_18506() == null) {
         boolean var4 = class_3675.method_15987(var1.method_22683(), var6);
         if (var4 && !this.findWasDown && qf.allows(this.id()) && dev.uwuclient.ov.x.allows()) {
            if (y.GOLIATH_RTP.seeking()) {
               this.stopFind();
            } else {
               String var5 = this.startFind();
               if (var5 != null) {
                  dev.uwuclient.o.d.push("Find players", var5, "circle-alert", false);
               }
            }
         }

         this.findWasDown = var4;
      } else {
         this.findWasDown = false;
      }

      k.tick(var1, this.enabled() || e.isOpen() || checkerWantsApi(var1) || y.GOLIATH_RTP.seeking());
   }

   private static boolean checkerWantsApi(class_310 var0) {
      long var1 = System.currentTimeMillis();
      if (var0.field_1724 != null && f.donut(var0)) {
         onDonutAt = var1;
      }

      return y.byId("goliath_checker") instanceof dev.uwuclient.o.i.z var3 && var3.enabled() && var1 - onDonutAt < 20000L && z.looksLikeKey(API_KEY.get());
   }
}
