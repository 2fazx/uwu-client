package dev.uwuclient.ox;

import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;

public enum y {
   GALAXY("Galaxy", 0, 0, null),
   AETHER("Aether", 2106411, 5068643, new o.z(12831186, 0.0F, 0.0F, 1.0F, 1.0F, 0.15F, 0.04F)),
   NOCTURNE("Nocturne", 2167601, 4533852, new o.z(8412316, 0.6F, 0.6F, 1.6F, 0.15F, 0.08F, 0.05F)),
   AMETHYST("Amethyst", 2167352, 5652599, new o.z(12885759, 0.55F, 0.6F, 1.4F, 0.1F, 0.1F, 0.05F)),
   OPALINE("Opaline", 2174525, 5202286, new o.z(7686804, 0.3F, 0.6F, 1.5F, 0.1F, 0.08F, 0.05F)),
   RAIN("Rain", 3161677, 8951458, new o.z(4016729, 0.0F, 0.0F, 3.6F, 0.25F, 0.06F, 0.04F)),
   SNOW("Snow", 9149355, 14476778, new o.z(12899042, 0.0F, 0.0F, 2.0F, 0.2F, 0.06F, 0.03F)),
   FIRE("Fire", 6824731, 12409134, new o.z(16730631, 0.6F, 0.85F, 1.2F, 0.0F, 0.1F, 0.06F));

   public final String label;
   final int nightHorizon;
   final int dayHorizon;
   final o.z tint;

   private y(String var3, int var4, int var5, o.z var6) {
      this.label = var3;
      this.nightHorizon = var4;
      this.dayHorizon = var5;
      this.tint = var6;
   }

   static String[] names() {
      return Arrays.stream(((y[])EnumValues.values(y.class))).map(var0 -> var0.label).toArray(String[]::new);
   }
}
