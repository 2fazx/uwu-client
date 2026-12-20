package dev.uwuclient.eb.t;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;

public final class m extends v {
   public final dev.uwuclient.eb.k.v enabled = this.bool("enabled", "Interface sounds", "Soft sounds for every interaction", true);
   public final t volume = this.number("volume", "Volume", null, 0.6, 0.0, 1.0, 0.01, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v hover = this.bool("hover", "Hover ticks", "A faint tick when your cursor finds something", true);
   public final dev.uwuclient.eb.k.v ticks = this.bool("ticks", "Slider & typing ticks", "Tiny detents while dragging and typing", true);
   public final dev.uwuclient.eb.k.v transitions = this.bool("transitions", "Transitions", "Opening, closing and panel sounds", true);

   public m() {
      super("sound", "Sound", "Volume and which sounds you hear", "volume-2", b.CLIENT, false);
      this.volume.visibleWhen(this.enabled::enabled);
      this.hover.visibleWhen(this.enabled::enabled);
      this.ticks.visibleWhen(this.enabled::enabled);
      this.transitions.visibleWhen(this.enabled::enabled);
   }
}
