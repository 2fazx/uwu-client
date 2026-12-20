package dev.uwuclient.ed;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import dev.uwuclient.loader.api.winter.B2;

public final class v extends dev.uwuclient.eb.v {
   public static final String SMART = "Smart";
   public static final String SIDEWAYS = "Sideways";
   public static final String PULL = "Pull";
   public static final String ALWAYS = "Always";
   public static final String FLICKS = "When it steers";
   public static final String OFF = "Off";
   public final y mode = this.section("Steering")
      .mode(
         "mode",
         "Mode",
         "Smart seeks danger, Sideways a side, Pull towards you; turns only while still aimed at the target",
         "Smart",
         "Smart",
         "Sideways",
         "Pull"
      );
   public final dev.uwuclient.eb.k.v lava = this.bool("lava", "Lava & fire", "Into lava, fire and lit campfires", true);
   public final dev.uwuclient.eb.k.v falls = this.bool("falls", "Falls & void", "Off an edge for a fall that hurts, or into the void", true);
   public final dev.uwuclient.eb.k.v hazards = this.bool("hazards", "Cactus & more", "Cactus, magma, berry bushes, wither roses and cobwebs", true);
   public final dev.uwuclient.eb.k.v players = this.section("Targets").bool("players", "Players", "Players outside your team", true);
   public final dev.uwuclient.eb.k.v mobs = this.bool("mobs", "Mobs", "Hostile mobs, and others only once they attack; never pets", false);
   public final dev.uwuclient.eb.k.v friends = this.bool("ignore_friends", "Ignore friends", "Never steers the friends on your profile", true);
   public final y path = this.section("Look").mode("path", "Flight path", "The flight your next hit gives them", "Always", "Always", "When it steers", "Off");
   public final dev.uwuclient.eb.k.v trace = this.bool("trace", "Flight trace", "Their real flight, drawn after the hit", true);
   public final dev.uwuclient.eb.k.v label = this.bool("label", "Label", "What waits where they land", true);
   public final y palette = this.mode("palette", "Palette", "The colours of the path", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();

   public v() {
      super("hit_flick", "Hit Flick", "Steers where your sprint hits send them", "spline", b.COMBAT);
      this.lava.visibleWhen(() -> !this.mode.is("Pull"));
      this.falls.visibleWhen(() -> !this.mode.is("Pull"));
      this.hazards.visibleWhen(() -> !this.mode.is("Pull"));
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   public int dangers() {
      byte var1 = 0;
      if (this.lava.enabled()) {
         var1 |= 1;
      }

      if (this.falls.enabled()) {
         var1 |= 2;
      }

      if (this.hazards.enabled()) {
         var1 |= 4;
      }

      return var1;
   }

   @Override
   protected void onDisable() {
      B2.m36();
   }
}
