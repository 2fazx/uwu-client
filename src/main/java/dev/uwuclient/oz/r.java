package dev.uwuclient.oz;

import dev.uwuclient.e5.p;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.l;
import dev.uwuclient.eb.k.t;
import java.util.ArrayList;
import java.util.List;

public final class r extends v {
   static final String CAMERA_FRONT = "In front";
   static final String CAMERA_BEHIND = "Behind you";
   static final String CAMERA_STAY = "Stay";
   public final dev.uwuclient.eb.k.k wheel = this.add(new dev.uwuclient.eb.k.k("wheel", "Emote wheel", "Hold it, point at an emote and let go", 71));
   public final dev.uwuclient.eb.k.v music = this.section("Sound").bool("music", "Music", "Play music and sound effects for emotes", true);
   public final t volume = this.number("volume", "Volume", "How loud the music of an emote is", 0.8, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.y camera = this.section("Camera")
      .mode("camera", "Camera", "Where the camera goes while you emote", "In front", "In front", "Behind you", "Stay");
   public final t distance = this.number("distance", "Distance", "How far the camera stands from you", 3.7, 2.2, 7.0, 0.1, t.j.unit(" blocks"));
   public final dev.uwuclient.eb.k.v props = this.section("Extras").bool("props", "Props", "Coins, cash, the car: what an emote brings along", true);
   private final l favourites = this.add(new l("favourites", "Favourites", null, "", 2048));
   private final l last = this.add(new l("last", "Last emote", null, "", 64));

   public r() {
      super("emotes", "Emotes", "Gestures and props on a wheel", "party-popper", dev.uwuclient.eb.b.PERKS);
      this.enabledByDefault();
      this.volume.visibleWhen(this.music::enabled);
      this.distance.visibleWhen(() -> !this.camera.get().equals("Stay"));
      this.favourites.visibleWhen(() -> false);
      this.last.visibleWhen(() -> false);
   }

   @Override
   protected void onDisable() {
      e.reset();
      k.cancel();
   }

   public List<h> favourites() {
      ArrayList var1 = new ArrayList();

      for (String var5 : this.favourites.get().split(",")) {
         h var6 = q.byId(var5.trim());
         if (var6 != null && !var1.contains(var6)) {
            var1.add(var6);
         }
      }

      return var1;
   }

   public boolean favourite(h var1) {
      for (String var5 : this.favourites.get().split(",")) {
         if (var5.trim().equals(var1.id)) {
            return true;
         }
      }

      return false;
   }

   public boolean toggleFavourite(h var1) {
      List<h> var2 = this.favourites();
      boolean var3 = !var2.remove(var1);
      if (var3) {
         var2.add(var1);
      }

      StringBuilder var4 = new StringBuilder();

      for (h var6 : var2) {
         if (var4.length() + var6.id.length() + 1 > 2048) {
            break;
         }

         if (var4.length() > 0) {
            var4.append(',');
         }

         var4.append(var6.id);
      }

      this.favourites.set(var4.toString());
      p.save();
      return var3;
   }

   public h lastPlayed() {
      return q.byId(this.last.get());
   }

   void played(h var1) {
      this.last.set(var1.id);
   }
}
