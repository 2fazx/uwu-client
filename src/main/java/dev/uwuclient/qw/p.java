package dev.uwuclient.qw;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class p extends v {
   public static final String PLAIN = "Plain";
   public static final String LAMPS = "Lamps";
   public static final String CLASSIC = "Classic";
   public static final String MODERN = "Modern";
   public static final String MIXED = "Mixed";
   public static final String FEW = "Few";
   public static final String NORMAL = "Normal";
   public static final String MANY = "Many";
   public static final String WARM = "Warm";
   public static final String ACCENT = "Accent";
   public static final String WHITE = "White";
   public final y style = this.mode("style", "Style", "Even light everywhere, or lamps that light the world", "Plain", new String[]{"Plain", "Lamps"});
   public final t brightness = this.number("brightness", "Brightness", "How bright the dark becomes", 1.0, 0.3, 1.0, 0.05, t.j.PERCENT);
   public final t between = this.number("between", "Between lamps", "How light it stays away from the lamps", 0.4, 0.2, 0.9, 0.05, t.j.PERCENT);
   public final y streets = this.section("Lamps").mode("streets", "Street lamps", "Old lanterns, modern lamps, or both", "Mixed", "Classic", "Modern", "Mixed");
   public final y amount = this.mode("amount", "Amount", "How close together the lamps stand", "Normal", new String[]{"Few", "Normal", "Many"});
   public final dev.uwuclient.eb.k.v underground = this.bool("underground", "Underground", "Lamps on the walls and lanterns under the ceilings of caves", true);
   public final y light = this.mode("light", "Light", "The colour of the lamps' light", "Warm", new String[]{"Warm", "Accent", "White"});
   public final t glow = this.number("glow", "Glow", "How much the lamps glow round their light", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v beams = this.bool("beams", "Light beams", "Soft beams of light under the street lamps", true);

   public p() {
      super("fullbright", "Fullbright", "See in the dark: plain light, or lamps all around you", "sun", b.RENDER);
      this.brightness.visibleWhen(this::plain);
      this.between.visibleWhen(this::lamps);
      this.streets.visibleWhen(this::lamps);
      this.amount.visibleWhen(this::lamps);
      this.underground.visibleWhen(this::lamps);
      this.light.visibleWhen(this::lamps);
      this.glow.visibleWhen(this::lamps);
      this.beams.visibleWhen(this::lamps);
   }

   public boolean plain() {
      return !this.style.is("Lamps");
   }

   public boolean lamps() {
      return this.style.is("Lamps");
   }

   public int spacing() {
      String var1 = this.amount.get();

      return switch (var1) {
         case "Few" -> 20;
         case "Many" -> 10;
         default -> 14;
      };
   }

   @Override
   protected void onEnable() {
      z.enabled();
   }

   @Override
   protected void onDisable() {
      z.disabled();
   }
}
