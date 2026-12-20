package dev.uwuclient.o0;

import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.y;

public final class o extends v {
   public final y amount = this.mode("amount", "Snowfall", null, "Steady", new String[]{"Gentle", "Steady", "Heavy"});
   public final y where = this.mode(
      "where", "Where", "The uwu client menu only, or every menu outside the game too", "All menus", new String[]{"uwu client menu", "All menus"}
   );
   public final dev.uwuclient.eb.k.v settle = this.bool(
      "settle", "Settling snow", "Snow piles up on panels and buttons, and falls off when they move or you click them", true
   );
   public final dev.uwuclient.eb.k.v wind = this.bool("wind", "Pointer wind", "Flakes swirl away from the pointer as it moves", true);

   public o() {
      super("snowy_menus", "Snowy Menus", "Snow falls in the menus and settles on them", "snowflake", dev.uwuclient.eb.b.CHRISTMAS);
      this.enabledByDefault();
   }

   float density() {
      String var1 = this.amount.get();

      return switch (var1) {
         case "Gentle" -> 0.5F;
         case "Heavy" -> 1.9F;
         default -> 1.0F;
      };
   }

   boolean everywhere() {
      return this.where.is("All menus");
   }
}
