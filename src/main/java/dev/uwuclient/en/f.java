package dev.uwuclient.en;

import dev.uwuclient.opt.EnumValues;
import java.util.Locale;

public enum f {
   SERAPH("Seraph", "Feathers", "Broad, soft angel feathers that glow at their edges", -790785, f.b.FEATHERS),
   RAVEN("Raven", "Feathers", "Dark, glossy feathers that shine in your colour", -12964516, f.b.FEATHERS),
   PHOENIX("Phoenix", "Fire", "Feathers of living flame that flicker and give off embers", -26035, f.b.FEATHERS),
   DRAGON("Dragon", "Scales", "Skin between long finger bones, with a claw and glowing veins", -7721147, f.b.MEMBRANE),
   BUTTERFLY("Fairy", "Fae", "Butterfly wings with an eye and white spots", -7359233, f.b.BUTTERFLY);

   private static final f[] ALL = (f[])((f[])EnumValues.values(f.class));
   public final String label;
   public final String family;
   public final String description;
   public final int accent;
   public final f.b kind;

   private f(String var3, String var4, String var5, int var6, f.b var7) {
      this.label = var3;
      this.family = var4;
      this.description = var5;
      this.accent = var6;
      this.kind = var7;
   }

   public boolean feathered() {
      return this.kind == f.b.FEATHERS;
   }

   public static String[] labels() {
      String[] var0 = new String[ALL.length];

      for (int var1 = 0; var1 < ALL.length; var1++) {
         var0[var1] = ALL[var1].label;
      }

      return var0;
   }

   public static f byLabel(String var0) {
      for (f var4 : ALL) {
         if (var4.label.equalsIgnoreCase(var0)) {
            return var4;
         }
      }

      String var5 = var0 == null ? "" : var0.toLowerCase(Locale.ROOT);

      return switch (var5) {
         case "nocturne" -> RAVEN;
         case "butterfly" -> BUTTERFLY;
         default -> SERAPH;
      };
   }

   public int index() {
      return this.ordinal();
   }

   public static f at(int var0) {
      return ALL[Math.floorMod(var0, ALL.length)];
   }

   public static enum b {
      FEATHERS,
      MEMBRANE,
      BUTTERFLY;
   }
}
