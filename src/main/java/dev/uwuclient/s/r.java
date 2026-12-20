package dev.uwuclient.s;

import dev.uwuclient.opt.EnumValues;

public enum r {
   UWUCLIENT("uwu client", "Signature", "The mark on deep violet, the light catching its glasses", -4222985),
   MIDNIGHT("Midnight", "Minimal", "Black satin, the mark drawn in one line of light", -5665803),
   PEARL("Pearl", "Minimal", "Pearl white with colour flowing through, the mark in violet", -2504449),
   NEBULA("Nebula", "Cosmos", "A violet nebula drifting slowly between the stars", -5210894),
   AURORA("Aurora", "Cosmos", "Northern lights over a snowy spruce forest", -9443147),
   ECLIPSE("Eclipse", "Cosmos", "A black sun in a slowly turning corona", -1845505),
   AMETHYST("Amethyst", "Minecraft", "Crystals from a geode, glittering as they catch the light", -4616961),
   END("The End", "Minecraft", "The End portal's starfield, drifting in layers", -8396608),
   CHERRY("Cherry", "Minecraft", "A cherry branch in bloom, petals drifting down", -678969);

   public final String label;
   public final String family;
   public final String description;
   public final int accent;

   private r(String var3, String var4, String var5, int var6) {
      this.label = var3;
      this.family = var4;
      this.description = var5;
      this.accent = var6;
   }

   public static String[] labels() {
      r[] var0 = (r[])((r[])EnumValues.values(r.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].label;
      }

      return var1;
   }

   public static r byLabel(String var0) {
      for (r var4 : (r[])((r[])EnumValues.values(r.class))) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return UWUCLIENT;
   }
}
