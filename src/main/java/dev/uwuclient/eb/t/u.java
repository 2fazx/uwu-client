package dev.uwuclient.eb.t;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.loader.api.winter.B0;

public final class u extends v {
   public static final String LOGO_ORIGINAL = "Original";
   public static final String LOGO_ACCENT = "Accent";
   public static final String LOGO_CUSTOM = "Custom";
   public final w accent = this.color("accent", "Accent colour", "One colour for the menu, the HUD and your effects", -4944641, false);
   public final dev.uwuclient.eb.k.v followMusic = this.bool("follow_music", "Follow the music", "Your colour takes on the cover of the song that plays", false);
   public final dev.uwuclient.eb.k.y logo = this.mode(
      "logo", "Logo colour", "Its own purple, your accent, or one you pick", "Original", new String[]{"Original", "Accent", "Custom"}
   );
   public final w logoColor = this.color("logo_color", "Colour", "The colour the dog takes on", -4944641, false);
   public final dev.uwuclient.eb.k.y language = this.mode(
      "language", "Language", "Auto follows the language of Minecraft", "Auto", new String[]{"Auto", "English", "Русский"}
   );
   public final t scale = this.number("scale", "Interface scale", "Size of everything in the uwu client menu", 1.0, 0.8, 1.25, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v blur = this.bool("blur", "Background blur", "Frosted glass over the game behind the menu", true);
   public final t dim = this.number("dim", "Background dim", "How much the game darkens behind the menu", 0.45, 0.2, 0.85, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v stars = this.bool("stars", "Starfield", "Twinkling stars around the orbit", true);
   public final dev.uwuclient.eb.k.v hoverSee = this.bool(
      "hover_see", "Hover to see", "Rest the pointer on a world visual in the menu to see your world with it", true
   );
   public final dev.uwuclient.eb.k.v pause = this.bool("pause", "Pause singleplayer", "Pause the game while the menu is open", false);

   public u() {
      super("interface", "Interface", "Your colour, language, scale and the look of the menu", "monitor", b.CLIENT, false);
      B0.m391(this.language::get);
      this.logoColor.visibleWhen(() -> this.logo.is("Custom"));
   }
}
