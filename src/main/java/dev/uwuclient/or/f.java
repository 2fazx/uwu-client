package dev.uwuclient.or;

import dev.uwuclient.qo;
import dev.uwuclient.opt.EnumValues;
import java.util.Arrays;
import java.util.Locale;
import net.minecraft.class_3414;

public final class f {
   public static final int REGULAR_SAMPLES = 12;
   public static final int SPACE_SAMPLE = 12;
   public static final int ENTER_SAMPLE = 13;
   public static final int KEY_SAMPLES = 14;
   public static final int MOUSE_SAMPLES = 3;
   public static final class_3414 MOUSE_LEFT = event("mouse_left");
   public static final class_3414 MOUSE_RIGHT = event("mouse_right");
   public static final class_3414 MOUSE_MIDDLE = event("mouse_middle");
   public static final class_3414 MOUSE_LEFT_RELEASE = event("mouse_left_release");
   public static final class_3414 MOUSE_RIGHT_RELEASE = event("mouse_right_release");
   public static final class_3414 MOUSE_MIDDLE_RELEASE = event("mouse_middle_release");
   public static final class_3414 SCROLL_UP = event("scroll_up");
   public static final class_3414 SCROLL_DOWN = event("scroll_down");
   private static final class_3414[][] MOUSE_PRESSES = mouseEvents(false);
   private static final class_3414[][] MOUSE_RELEASES = mouseEvents(true);

   public static class_3414 mousePress(int var0, int var1) {
      return var0 == 2 ? MOUSE_MIDDLE : MOUSE_PRESSES[var0 == 1 ? 1 : 0][Math.floorMod(var1, 3)];
   }

   public static class_3414 mouseRelease(int var0, int var1) {
      return var0 == 2 ? MOUSE_MIDDLE_RELEASE : MOUSE_RELEASES[var0 == 1 ? 1 : 0][Math.floorMod(var1, 3)];
   }

   private static class_3414[][] mouseEvents(boolean var0) {
      class_3414[][] var1 = new class_3414[2][3];

      for (int var2 = 0; var2 < 2; var2++) {
         for (int var3 = 0; var3 < 3; var3++) {
            var1[var2][var3] = event("mouse_" + (var2 == 0 ? "left" : "right") + (var0 ? "_release_" : "_") + (var3 + 1));
         }
      }

      return var1;
   }

   private f() {
   }

   private static class_3414 event(String var0) {
      return class_3414.method_47908(qo.id("creamy_keys." + var0));
   }

   public static enum m {
      CREAMY("Creamy", "creamy", "Soft & smooth"),
      CLACKY("Clacky", "clacky", "Crisp & bright"),
      THOCKY("Thocky", "thocky", "Deep & rounded"),
      HONEY("Honey Creamy", "honey_creamy", "Warm & mellow");

      public final String label;
      public final String description;
      private final class_3414[] presses = new class_3414[14];
      private final class_3414[] releases = new class_3414[14];

      private m(String var3, String var4, String var5) {
         this.label = var3;
         this.description = var5;

         for (int var6 = 0; var6 < 14; var6++) {
            String var7 = String.format(Locale.ROOT, "%02d", var6 + 1);
            this.presses[var6] = f.event(var4 + ".press_" + var7);
            this.releases[var6] = f.event(var4 + ".release_" + var7);
         }
      }

      public class_3414 press(int var1) {
         return this.presses[Math.floorMod(var1, 14)];
      }

      public class_3414 release(int var1) {
         return this.releases[Math.floorMod(var1, 14)];
      }

      public static f.m fromLabel(String var0) {
         return (f.m)Arrays.stream(((f.m[])EnumValues.values(f.m.class))).filter(var1 -> var1.label.equals(var0)).findFirst().orElse(CREAMY);
      }
   }
}
