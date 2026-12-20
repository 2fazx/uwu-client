package dev.uwuclient.m;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.ey.d;

public final class a extends v {
   public static final String EVERYONE = "Everyone";
   public static final String PLAYERS_AND_MONSTERS = "Players & monsters";
   public static final String PLAYERS = "Players";
   public final dev.uwuclient.eb.k.y style = this.mode("style", "Style", "The light they dissolve into", "Motes", h.names());
   public final dev.uwuclient.eb.k.y palette = this.mode("palette", "Palette", "The colours of the light", "Accent", dev.uwuclient.et.s.names())
      .renamed(dev.uwuclient.et.s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.y who = this.mode(
      "who", "Who", "Whose fall turns to light", "Everyone", new String[]{"Everyone", "Players & monsters", "Players"}
   );
   public final dev.uwuclient.eb.k.v yours = this.bool("yours", "Only your kills", "Only what you defeat yourself dissolves", false);
   public final t speed = this.number("speed", "Speed", "How fast they dissolve", 1.0, 0.5, 2.0, 0.05, t.j.MULTIPLIER);
   public final t amount = this.number("amount", "Light", "How much light they release", 1.0, 0.0, 2.0, 0.05, t.j.PERCENT);
   public final t glow = this.number("glow", "Glow", "The burning edge and the light it sheds", 0.7, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v fall = this.bool("fall", "Fall over", "Topple over as in vanilla while they dissolve", false);
   public final dev.uwuclient.eb.k.v sound = this.bool("sound", "Sound", "A soft shimmer where they dissolve", true);

   public a() {
      super("afterglow", "Afterglow", "The fallen dissolve into drifting light", "ghost", b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return d.of(this);
   }
}
