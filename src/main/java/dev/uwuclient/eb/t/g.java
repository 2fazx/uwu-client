package dev.uwuclient.eb.t;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.t;

public final class g extends v {
   public final t scale = this.number("scale", "HUD scale", "Size of every HUD element together", 1.0, 0.75, 1.5, 0.05, t.j.PERCENT);
   public final dev.uwuclient.eb.k.v glass = this.bool("glass", "Frosted glass", "Blur the world behind HUD panels", true);
   public final dev.uwuclient.eb.k.v chatEditor = this.bool("chat_editor", "Edit in chat", "Open the chat (T) to move, resize and arrange your HUD", true);
   public final dev.uwuclient.eb.k.v snap = this.bool("snap", "Snap to guides", "Magnetic centre lines and alignment with other elements", true);
   public final dev.uwuclient.eb.k.v noOverlap = this.bool("no_overlap", "Prevent overlap", "Elements push each other aside instead of stacking", true);

   public g() {
      super("hud", "HUD", "Scale, glass and the HUD editor", "layout-dashboard", b.CLIENT, false);
   }

   public <S extends d<?>> S internal(S var1) {
      var1.visibleWhen(() -> false);
      return this.add((S)var1);
   }
}
