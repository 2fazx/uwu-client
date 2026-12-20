package dev.uwuclient.s;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class m extends dev.uwuclient.eb.v {
   public static final String FLOWING = "Flowing";
   public static final String VANILLA = "Vanilla";
   public final y design = this.mode("design", "Cape", "Which cape you wear", r.UWUCLIENT.label, r.labels());
   public final t glow = this.section("Look").number("glow", "Glow", "How brightly it shines in the dark", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t speed = this.number("speed", "Animation", "How fast it moves; at 0 it holds still", 1.0, 0.0, 2.0, 0.05, t.j.MULTIPLIER);
   public final y motion = this.section("Wear")
      .mode("motion", "Movement", "Flowing bends like cloth; Vanilla is the game's own", "Flowing", "Flowing", "Vanilla");
   public final dev.uwuclient.eb.k.v elytra = this.bool("elytra", "On your elytra", "Your elytra wears the design too", true);

   public m() {
      super("cape", "Cape", "Wear an animated uwu client cape", "flag", b.COSMETICS);
   }

   public r selected() {
      return r.byLabel(this.design.get());
   }

   public boolean flowing() {
      return this.motion.is("Flowing");
   }

   @Override
   protected void onDisable() {
      v.release();
   }
}
