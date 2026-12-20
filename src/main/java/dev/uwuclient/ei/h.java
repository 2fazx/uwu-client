package dev.uwuclient.ei;

import dev.uwuclient.opt.EnumValues;

public enum h {
   SERAPH("Seraph", "Celestial", "A ring of soft light, your colour glowing round it", -924417, 0.0F, 0.0F, 0.0F),
   SIGIL("Sigil", "Arcane", "Two rings of light, the outer one broken into arcs that turn slowly", -3561473, 0.0F, 0.0F, 0.0F),
   CROWN("Crown", "Royal", "Spires of light rise from the ring, a wave of light running round", -7512, 0.0F, 0.0F, 2.6F),
   STARDUST("Stardust", "Cosmic", "A band of tiny stars drifting round your head, twinkling", -4597761, 0.0F, 0.8F, 0.8F),
   ECLIPSE("Eclipse", "Shadow", "A dark ring, light spilling round its edge", -6521857, 0.0F, 0.15F, 0.3F),
   FALLEN("Fallen", "Broken", "A cracked halo, its pieces drifting apart, the breaks still glowing", -23618, 7.0F, 0.45F, 1.6F);

   public final String label;
   public final String family;
   public final String description;
   public final int accent;
   public final float lean;
   public final float below;
   public final float above;

   private h(String var3, String var4, String var5, int var6, float var7, float var8, float var9) {
      this.label = var3;
      this.family = var4;
      this.description = var5;
      this.accent = var6;
      this.lean = var7;
      this.below = var8;
      this.above = var9;
   }

   public static String[] labels() {
      h[] var0 = (h[])((h[])EnumValues.values(h.class));
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].label;
      }

      return var1;
   }

   public static h byLabel(String var0) {
      for (h var4 : (h[])((h[])EnumValues.values(h.class))) {
         if (var4.label.equals(var0)) {
            return var4;
         }
      }

      return SERAPH;
   }
}
