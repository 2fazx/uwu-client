package dev.uwuclient.om;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;

public final class d extends v {
   public static final String AUTOPILOT = "Autopilot";
   public static final String FIREWORKS = "Fireworks only";
   public static final String OVERWORLD = "Overworld";
   public static final String NETHER = "Nether";
   public static final String END = "The End";
   public final y mode;
   public final k fly;
   public final t height;
   public final dev.uwuclient.eb.k.v land;
   public final dev.uwuclient.eb.k.v lowElytra;
   public final t camera;
   public final t speed;
   public final dev.uwuclient.eb.k.v switchBack;
   public final dev.uwuclient.eb.k.v refill;
   public final dev.uwuclient.eb.k.l target;
   public final y world;
   public final k clear;
   public final t arrive;
   public final dev.uwuclient.eb.k.v clearOnArrival;
   public final dev.uwuclient.eb.k.v sound;
   public final w color;
   public final dev.uwuclient.eb.k.v beam;
   public final dev.uwuclient.eb.k.v path;
   public final dev.uwuclient.eb.k.v gates;
   public final t spacing;
   public final dev.uwuclient.eb.k.v label;
   public final dev.uwuclient.eb.k.v compass;

   public d() {
      super("auto_elytra", "Auto Elytra", "Flies you to coordinates on fireworks", "rocket", b.MOVEMENT);
      this.section("Flight");
      this.mode = this.mode(
         "mode", "Mode", "Autopilot flies you there; Fireworks only fires the rockets while you fly", "Autopilot", new String[]{"Autopilot", "Fireworks only"}
      );
      this.fly = this.keybind("fly", "Fly / stop", "Starts the flight to your coordinates, or stops it");
      this.fly.visibleWhen(this::autopilot);
      this.height = this.number("height", "Cruise height", "Blocks above the ground ahead", 24.0, 8.0, 96.0, 1.0, t.j.unit(" blocks"));
      this.height.visibleWhen(this::autopilot);
      this.land = this.bool("land", "Land at the spot", "Glides down and touches down safely; off: gives you the controls over the spot", true);
      this.land.visibleWhen(this::autopilot);
      this.lowElytra = this.bool("low_elytra", "Land when elytra is low", "Touches down before your elytra breaks", true);
      this.lowElytra.visibleWhen(this::autopilot);
      this.camera = this.number("camera", "Camera speed", "How quickly your view follows the flight", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
      this.camera.visibleWhen(this::autopilot);
      this.section("Fireworks");
      this.speed = this.number("speed", "Keep speed", "A rocket goes whenever you fly slower than this", 31.0, 10.0, 33.0, 0.5, t.j.unit(" b/s"));
      this.switchBack = this.bool("switch_back", "Switch back", "Back to the slot you held, right after the rocket", true);
      this.refill = this.bool("refill", "Refill hotbar", "Moves rockets from your inventory into the hotbar when it runs out", true);
      this.section("Destination");
      this.target = this.add(new dev.uwuclient.eb.k.l("target", "Coordinates", "x z or x y z, a name may follow; or /flyto in chat", "", 64))
         .placeholder("1200 -340 Base");
      this.world = this.mode(
         "world", "Coordinates of", "Carried ×8 into the other world when you are there", "Overworld", new String[]{"Overworld", "Nether", "The End"}
      );
      this.clear = this.keybind("clear", "Clear destination", "Forgets where you are going");
      this.arrive = this.number("arrive", "Arrived within", "How close counts as there", 8.0, 2.0, 64.0, 1.0, t.j.unit(" blocks"));
      this.clearOnArrival = this.bool("clear_on_arrival", "Clear on arrival", "Forget the spot once you are there", false);
      this.sound = this.bool("sound", "Arrival sound", "A soft chime when you get there", true);
      this.section("Look");
      this.color = this.color("color", "Colour", null, -4944641, false).followsAccent();
      this.beam = this.bool("beam", "Beam", "A pillar of light over the spot, seen from any distance", true);
      this.path = this.bool("path", "Flight path", "A glowing line from you to the spot", true);
      this.gates = this.bool("gates", "Gates", "Rings along the way to fly through", true);
      this.spacing = this.number("spacing", "Gate spacing", "Blocks between two rings", 64.0, 16.0, 256.0, 8.0, t.j.unit(" blocks"));
      this.spacing.visibleWhen(this.gates::get);
      this.label = this.bool("label", "Label", "Name and distance over the spot", true);
      this.compass = this.bool("compass", "Compass on screen", "Which way to turn, how far and how long", true);
   }

   public boolean autopilot() {
      return this.mode.is("Autopilot");
   }

   @Override
   protected void onEnable() {
      l.enabled();
   }

   @Override
   protected void onDisable() {
      l.disabled();
      dev.uwuclient.o8.y.disabled();
   }
}
