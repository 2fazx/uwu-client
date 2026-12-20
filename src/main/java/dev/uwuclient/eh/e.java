package dev.uwuclient.eh;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.y;

public final class e extends v {
   public final dev.uwuclient.eb.k.v players;
   public final dev.uwuclient.eb.k.v mobs;
   public final y expression;
   public final dev.uwuclient.eb.k.v blush;
   public final dev.uwuclient.eb.k.v adapt;
   public final t softness;
   public final dev.uwuclient.eb.k.v scenery;
   public final y palette;
   public final dev.uwuclient.eb.k.v hearts;
   public final t amount;

   public e() {
      super("cute_world", "Cute World", "Sparkling eyes, rosy cheeks and a world full of little smiles", "heart", b.RENDER);
      this.section("Little faces");
      this.players = this.bool("players", "Player faces", "Give each player's own skin a cute expression", true);
      this.mobs = this.bool("mobs", "Mob faces", "Cute creatures, from creepers to cows", true);
      this.expression = this.mode("expression", "Expression", "Choose their little personality", "Sparkle", new String[]{"Sparkle", "Happy", "Sleepy"});
      this.blush = this.bool("blush", "Rosy cheeks", "A soft touch of pink beneath the eyes", true);
      this.adapt = this.bool("adapt", "Read skin colours", "Use the face's own skin tone and eye colour; keep hair and clothes", true);
      this.softness = this.number("softness", "Plush colours", "Soften mob textures into pastels", 0.3, 0.0, 0.7, 0.05, t.j.PERCENT);
      this.section("A softer world");
      this.scenery = this.bool("scenery", "Pastel scenery", "Candy-coloured leaves, soft grass, water, sky and clouds", true);
      this.palette = this.mode("palette", "Palette", "The colours of your little world", "Sakura", new String[]{"Sakura", "Peach", "Lavender"});
      this.section("A little love");
      this.hearts = this.bool("hearts", "Hearts & sparkles", "Occasional hearts over creatures and sparkles in the air", true);
      this.amount = this.number("amount", "Sprinkles", "How often little hearts and sparkles appear", 0.5, 0.1, 1.0, 0.1, t.j.PERCENT);
      this.amount.visibleWhen(this.hearts::get);
      this.palette.visibleWhen(this.scenery::get);
      this.softness.visibleWhen(this.mobs::get);
      this.adapt.visibleWhen(this.players::get);
   }
}
