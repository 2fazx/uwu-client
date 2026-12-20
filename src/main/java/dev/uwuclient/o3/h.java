package dev.uwuclient.o3;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.eb.k.w;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.et.s;

public final class h extends v {
   public static final String GLOW = "Glow";
   public static final String AURA = "Aura";
   public static final String OUTLINE = "Outline";
   public static final String MOBS_OFF = "Off";
   public static final String MOBS_MONSTERS = "Monsters";
   public static final String MOBS_ALL = "All";
   public final y style = this.section("Look").mode("style", "Style", "A glowing line, rising light, or only the line", "Glow", "Glow", "Aura", "Outline");
   public final y palette = this.mode("palette", "Palette", "The colours of the light", "Accent", s.names()).renamed(s.RENAMED);
   public final w color = this.color("color", "Colour", "The rest of the palette is derived from it", -4944641, false).followsAccent();
   public final dev.uwuclient.eb.k.v hand = this.section("What glows").bool("hand", "Your hand", "Your arm in first person", true);
   public final dev.uwuclient.eb.k.v items = this.bool("items", "Held items", "What you hold, in first person", true);
   public final dev.uwuclient.eb.k.v players = this.bool("players", "Players", "Other players, and you in third person", true);
   public final y mobs = this.mode("mobs", "Mobs", "Only monsters, or every creature", "All", new String[]{"Off", "Monsters", "All"});
   public final dev.uwuclient.eb.k.v drops = this.bool("drops", "Dropped items", "Items lying on the ground", true);
   public final t width = this.section("Fine-tuning").number("width", "Line width", "How thick the line around them is", 2.0, 0.5, 4.0, 0.5, t.j.unit(" px"));
   public final t glow = this.number("glow", "Glow", "How far the soft light reaches", 0.6, 0.05, 1.0, 0.05, t.j.PERCENT);
   public final t fill = this.number("fill", "Fill", "A soft tint over them, lit at the edges", 0.2, 0.0, 1.0, 0.05, t.j.PERCENT);
   public final t speed = this.number("speed", "Animation speed", "How fast the colours flow (0 = still)", 1.0, 0.0, 3.0, 0.05, t.j.MULTIPLIER);
   public final t range = this.number("range", "Range", "How far away things still glow", 48.0, 8.0, 128.0, 4.0, t.j.unit(" blocks"));
   public final dev.uwuclient.eb.k.v sparkles = this.section("Extras").bool("sparkles", "Sparkles", "Tiny stars twinkle along the edge", true);
   public final dev.uwuclient.eb.k.v hits = this.bool("hits", "Hit flash", "A flash and a ripple when something is hit", true);
   public final dev.uwuclient.eb.k.v health = this.bool("health", "Health colours", "The hurt glow warmer, towards rose", false);
   public final dev.uwuclient.eb.k.v rarity = this.bool("rarity", "Rarity colours", "Rare items glow in their rarity's colour", false);

   public h() {
      super("radiance", "Radiance", "Glowing outlines on hands, items and mobs", "user-star", b.RENDER);
      this.color.visibleWhen(() -> this.palette.is("Custom"));
      this.glow.visibleWhen(() -> !this.style.is("Outline"));
   }
}
