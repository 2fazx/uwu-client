package dev.uwuclient.qs;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.loader.api.winter.B0;
import java.util.List;
import java.util.Map;
import net.minecraft.class_310;

public final class q extends v {
   public final y style;
   public final y gearbox;
   public final y quality;
   public final w paint;
   public final w cabinLight;
   public final dev.uwuclient.eb.k.v lights;
   public final dev.uwuclient.eb.k.v particles;
   public final dev.uwuclient.eb.k.v autoCamera;
   public final dev.uwuclient.eb.k.v screenFocus;
   public final dev.uwuclient.eb.k.v hud;
   public final dev.uwuclient.eb.k.v sounds;
   public final dev.uwuclient.eb.k.v smoothThrottle;
   public final dev.uwuclient.eb.k.v customFinish;
   public final dev.uwuclient.eb.k.t volume;
   public final dev.uwuclient.eb.k.t cameraDistance;
   public final dev.uwuclient.eb.k.t acceleration;
   public final k boardKey;

   public q() {
      super("mounts", "uwu client Garage", "Real cars and bikes that follow your own movement", "car-front", b.RENDER);
      this.setKey(82);
      this.boardKey = this.add(new k("board_key", "Board / leave key", "The key shown beside your ride", 86));
      this.section("Your collection");
      List var1 = t.names();
      this.style = this.add(
         new y("style", "Ride", "Nine rides, each with its own sound and way of moving", (String)var1.get(0), var1)
            .renamed(Map.of("Roadster", "Porsche 911", "Star Horse", "Porsche 911", "Sky Manta", "Porsche 911"))
      );
      this.section("Materials & details");
      this.customFinish = this.bool("custom_finish", "Custom paint", "Pick your own colour beyond the collection's finishes", false);
      this.paint = this.color("paint", "Paint", "The bodywork's colour", -4801344, false);
      this.paint.visibleWhen(this.customFinish::enabled);
      this.cabinLight = this.color("cabin_light", "Cabin light", "The soft light inside the cabin after dark", -5467164, false);
      this.lights = this.bool("lights", "Lights", "Headlights come on in the dark; brakes, indicators and reverse lights work on their own", true);
      this.particles = this.bool("particles", "Exhaust & effects", "Exhaust smoke and flames on a gear change", true);
      this.quality = this.mode(
         "quality",
         "Render quality",
         "Quality draws the ride at double resolution for perfectly smooth edges",
         "Quality",
         new String[]{"Quality", "Performance"}
      );
      this.section("Engine");
      this.smoothThrottle = this.bool(
         "smooth_throttle", "Progressive throttle", "Rides pull away gently and build up to your normal walking and sprinting speed", true
      );
      this.acceleration = this.number(
         "acceleration", "Take-off time", "Time holding W to reach full throttle after ignition", 2.0, 0.6, 4.0, 0.1, dev.uwuclient.eb.k.t.j.unit(" s")
      );
      this.acceleration.visibleWhen(this.smoothThrottle::enabled);
      this.gearbox = this.mode(
         "gearbox", "Gearbox", "Automatic shifts or manual gears using the Controls-menu bindings", "Auto", new String[]{"Auto", "Manual"}
      );
      this.section("Riding");
      this.autoCamera = this.bool(
         "auto_camera", "First person on entry", "Get in and look out from the driver's seat; your previous view returns when you get out", true
      );
      this.cameraDistance = this.number(
         "camera_distance", "Camera distance", "A wider view of your ride; respects walls", 6.0, 4.0, 8.0, 0.25, dev.uwuclient.eb.k.t.j.unit(" m")
      );
      this.screenFocus = this.bool("screen_focus", "Screen focus", "Look at the in-car screen and a wide field of view narrows so it reads easily", true);
      this.hud = this.bool("hud", "Boarding prompt", "Your board key beside the parked ride, in the style of the HUD", true);
      this.sounds = this.bool("sounds", "Ride sounds", "Ignition, engine, gear changes and horn, different for every ride", true);
      this.volume = this.number("volume", "Ride volume", "Follows Minecraft's master volume", 0.4, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
      this.volume.visibleWhen(this.sounds::enabled);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   @Override
   protected void onDisable() {
      B0.m392();
   }

   public void selectStyle(String var1) {
      if (!this.style.is(var1) && this.style.modes().contains(var1)) {
         this.style.set(var1);
         this.paint.set(t.get(var1).paints().getFirst().color());
      }
   }

   public boolean onKey(int var1, int var2) {
      if (var1 != -1 && var2 == 1 && B0.m304(class_310.method_1551())) {
         if (!this.boardKey.matches(var1) || var1 == this.key() && !B0.m41() && !B0.m393()) {
            if (var1 == this.key()) {
               B0.m395();
               return true;
            } else {
               return false;
            }
         } else {
            B0.m394();
            return true;
         }
      } else {
         return false;
      }
   }
}
