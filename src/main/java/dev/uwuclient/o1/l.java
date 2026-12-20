package dev.uwuclient.o1;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;
import java.util.Locale;

public final class l extends v {
   public static final String POP = "Pop";
   public static final String GROW = "Grow";
   public static final String TWIST = "Twist";
   public static final String DROP = "Drop";
   public final y style = this.section("Animation").mode("style", "Style", "How a block comes into place", "Pop", "Pop", "Grow", "Twist", "Drop");
   public final t duration = this.number(
      "duration", "Duration", "How long a block takes to settle", 0.34, 0.12, 1.0, 0.02, var0 -> String.format(Locale.ROOT, "%.2fs", var0)
   );
   public final t bounce = this.number("bounce", "Bounce", "How far it springs past its full size before it settles", 0.5, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t glow = this.section("Look").number("glow", "Glow", "Soft light on the block as it appears", 0.6, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final y palette = this.mode("palette", "Palette", "The colours of the glow", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.v breaking = this.section("Which blocks").bool("breaking", "Broken blocks", "Blocks you break shrink away", true);
   public final dev.uwuclient.eb.k.v others = this.bool("others", "Other players", "Blocks other players place grow in too", false);

   public l() {
      super("place_animation", "Place Animation", "Blocks grow into place as you build", "boxes", b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   public g.o motionStyle() {
      String var1 = this.style.get();

      return switch (var1) {
         case "Grow" -> g.o.GROW;
         case "Twist" -> g.o.TWIST;
         case "Drop" -> g.o.DROP;
         default -> g.o.POP;
      };
   }

   @Override
   protected void onDisable() {
      a.clear();
   }
}
