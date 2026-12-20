package dev.uwuclient.el;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.o.p;
import java.util.List;

public final class c extends dev.uwuclient.eb.v {
   public final y station;
   public final t volume;
   public final dev.uwuclient.eb.k.v yieldToMusic;
   public final dev.uwuclient.eb.k.v card;
   public final dev.uwuclient.eb.k.k nextKey;
   public final dev.uwuclient.eb.k.k previousKey;
   private final m radioCard;

   public c() {
      super("christmas_radio", "Christmas Radio", "Christmas music from live radio stations", "radio", b.CHRISTMAS);
      this.section("Station");
      this.station = this.mode("station", "Station", "Live stations that play Christmas music all day", n.ALL.get(0).name(), n.names());
      this.volume = this.number("volume", "Volume", null, 0.5, 0.0, 1.0, 0.01, t.j.PERCENT);
      this.yieldToMusic = this.bool("yield", "Pause for your own music", "While Spotify or another player plays, the radio waits", true);
      this.section("On screen");
      this.card = this.bool("card", "Now playing card", "The station and the song, with the music moving in it", true);
      this.radioCard = new m(this);
      this.section("Keys");
      this.nextKey = this.keybind("next", "Next station", null);
      this.previousKey = this.keybind("previous", "Previous station", null);
   }

   public n current() {
      return n.named(this.station.get());
   }

   void step(int var1) {
      int var2 = this.station.modes().size();
      this.station.select(Math.floorMod(this.station.index() + var1, var2));
   }

   public List<p> parts() {
      return List.of(this.radioCard);
   }

   boolean cardShown() {
      return this.radioCard.onScreen();
   }

   @Override
   public boolean keybindToggles() {
      return true;
   }
}
