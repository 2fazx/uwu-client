package dev.uwuclient.oh;

import dev.uwuclient.eb.k.l;
import dev.uwuclient.eb.k.y;

public final class z extends dev.uwuclient.eb.v {
   public static final String MORNING = "Morning";
   public static final String DAY = "Day";
   public static final String SUNSET = "Sunset";
   public static final String NIGHT = "Night";
   public static final String LIVE = "Real time";
   public static final String OAK = "Oak";
   public static final String BIRCH = "Birch";
   public static final String CHERRY = "Cherry";
   public static final String SPRUCE = "Spruce";
   public static final String MIXED = "Mixed";
   public static final String ORBIT = "Orbit";
   public static final String DRIFT = "Drift";
   public static final String STILL = "Still";
   public final dev.uwuclient.eb.k.v menus = this.bool(
      "menus", "uwu client main menu", "A living world behind Minecraft's menus, and the menus in the uwu client style", true
   );
   public final dev.uwuclient.eb.k.v loading = this.bool(
      "loading", "Loading screen", "The uwu client logo while the game loads, flying to its place in the menu", true
   );
   public final y time;
   public final y trees;
   public final y camera;
   public final dev.uwuclient.eb.k.v growOnStart;
   public final dev.uwuclient.eb.k.v splash;
   public final l forest;

   public z() {
      super(
         "main_menu",
         "Main Menu",
         "The world behind the menus, the loading screen and the look of Minecraft's menus",
         "house",
         dev.uwuclient.eb.b.CLIENT,
         false
      );
      this.section("World");
      this.time = this.mode(
         "time", "Time of day", "Real time follows the clock of your computer", "Day", new String[]{"Morning", "Day", "Sunset", "Night", "Real time"}
      );
      this.trees = this.mode("trees", "Trees", "What grows around you", "Mixed", new String[]{"Oak", "Birch", "Cherry", "Spruce", "Mixed"});
      this.camera = this.mode("camera", "Camera", "Orbit turns slowly round, Drift sways, Still stands", "Orbit", new String[]{"Orbit", "Drift", "Still"});
      this.growOnStart = this.bool("grow_on_start", "Grow on start", "The trees grow up from saplings as the game starts", true);
      this.splash = this.bool("splash", "Splash text", "Minecraft's yellow line beside the logo", true);
      this.forest = this.add(new l("forest", "Forest", null, "", 24));
      this.forest.visibleWhen(() -> false);
   }

   public boolean worldEnabled() {
      return this.menus.enabled();
   }
}
