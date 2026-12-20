package dev.uwuclient.o0;

import dev.uwuclient.eb.v;
import dev.uwuclient.loader.api.winter.B1;

public final class h extends v {
   public final dev.uwuclient.eb.k.v lights = this.bool(
      "lights", "Christmas lights", "Lights on the Christmas tree and the trees round it, and a star on top", true
   );
   public final dev.uwuclient.eb.k.v snowfall = this.bool("snowfall", "Snowfall", "Snow drifts down over the valley", true);
   public final dev.uwuclient.eb.k.v snowman = this.bool("snowman", "Snowman", "A snowman in a scarf by the knoll you look out from", true);

   public h() {
      super(
         "winter_menu", "Winter Menu", "The main menu's world under snow, with a Christmas tree and a snowman", "mountain-snow", dev.uwuclient.eb.b.CHRISTMAS
      );
      this.enabledByDefault();
   }

   public boolean winter() {
      return B1.m0(this);
   }
}
