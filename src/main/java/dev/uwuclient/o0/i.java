package dev.uwuclient.o0;

import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;

public enum i {
   SANTA("Santa", false),
   ELF("Elf", false),
   FROST("Frost", true),
   REINDEER("Reindeer", false),
   BEANIE("Beanie", true);

   public final String label;
   public final boolean tinted;

   private i(String var3, boolean var4) {
      this.label = var3;
      this.tinted = var4;
   }

   public static String[] labels() {
      return Arrays.stream(((i[])EnumValues.values(i.class))).map(var0 -> var0.label).toArray(String[]::new);
   }

   public static i byLabel(String var0) {
      for (i var4 : (i[])((i[])EnumValues.values(i.class))) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return SANTA;
   }

   boolean cone() {
      return this == SANTA || this == ELF || this == FROST;
   }
}
