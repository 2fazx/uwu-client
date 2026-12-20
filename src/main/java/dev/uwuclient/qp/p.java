package dev.uwuclient.qp;

import java.util.List;

final class p extends t {
   private static final List<String> SIZES = List.of("Small", "Default", "Large");
   private static final double[] SCALES = new double[]{0.9, 1.0, 1.15};
   private final dev.uwuclient.eb.k.y size = new dev.uwuclient.eb.k.y("size", "Interface size", null, "Default", SIZES);
   private int applied;

   p(dev.uwuclient.qp.k var1) {
      super(var1, "Comfort", "How should uwu client feel?", "Pick what suits you. Everything here lives in Client later on, too.");
      double var2 = dev.uwuclient.eb.y.INTERFACE.scale.get();
      int var4 = 1;

      for (int var5 = 0; var5 < SCALES.length; var5++) {
         if (Math.abs(SCALES[var5] - var2) < Math.abs(SCALES[var4] - var2)) {
            var4 = var5;
         }
      }

      this.size.select(var4);
      this.applied = var4;
      this.rows.add(new t.h("scaling", "Interface size", "How big the menu and its panels are", this.size));
      this.rows
         .add(
            new t.s(
               "volume-2",
               "Interface sounds",
               "Soft sounds when you click, type and switch",
               dev.uwuclient.eb.y.SOUND.enabled::enabled,
               dev.uwuclient.eb.y.SOUND.enabled::set
            )
         );
      this.rows
         .add(
            new t.s(
               "waves",
               "Reduce motion",
               "Calmer: no parallax, floating or cascades",
               dev.uwuclient.eb.y.MOTION.reduce::enabled,
               dev.uwuclient.eb.y.MOTION.reduce::set
            )
         );
      this.rows
         .add(
            new t.s(
               "blend",
               "Background blur",
               "Frosted glass behind the menu; off is lighter on slow computers",
               dev.uwuclient.eb.y.INTERFACE.blur::enabled,
               dev.uwuclient.eb.y.INTERFACE.blur::set
            )
         );
   }

   @Override
   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      if (this.size.index() != this.applied) {
         this.applied = this.size.index();
         dev.uwuclient.eb.y.INTERFACE.scale.set(SCALES[this.applied]);
      }

      super.render(var1, var2, var3, var4, var5);
   }
}
