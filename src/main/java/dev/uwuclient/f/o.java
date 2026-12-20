package dev.uwuclient.f;

import java.util.List;

public final class o {
   public static final String VANILLA = "Vanilla";
   public static final String LOW = "Low";
   public static final String COMPACT = "Compact";
   public static final String WIDE = "Wide";
   public static final String CENTRED = "Centred";
   public static final String CUSTOM = "Custom";
   public static final List<o.d> ALL = List.of(
      new o.d("Vanilla", "Where Minecraft puts it", "rotate-ccw", new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0}),
      new o.d("Low", "Lower, so more of the world shows", "arrow-down-to-line", new double[]{0.03, -0.12, 0.02, 4.0, 0.0, 0.0, 1.0}),
      new o.d("Compact", "Smaller and tucked into the corner", "minimize-2", new double[]{0.05, -0.05, 0.02, 0.0, 0.0, 0.0, 0.8}),
      new o.d("Wide", "Further out to the side", "move-horizontal", new double[]{0.14, -0.03, 0.0, 0.0, 6.0, 0.0, 1.0}),
      new o.d("Centred", "In front of you, near the crosshair", "crosshair", new double[]{-0.34, -0.02, -0.04, 0.0, -8.0, 0.0, 0.9})
   );

   private o() {
   }

   static String[] names() {
      String[] var0 = new String[ALL.size() + 1];

      for (int var1 = 0; var1 < ALL.size(); var1++) {
         var0[var1] = ALL.get(var1).name();
      }

      var0[ALL.size()] = "Custom";
      return var0;
   }

   public static o.d byName(String var0) {
      for (o.d var2 : ALL) {
         if (var2.name().equals(var0)) {
            return var2;
         }
      }

      return null;
   }

   public record d(String name, String description, String icon, double[] values) {
   }
}
