package dev.uwuclient.f;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.y;
import java.util.Locale;
import java.util.function.BooleanSupplier;
import net.minecraft.class_310;

public final class q extends dev.uwuclient.eb.v {
   public static final String MAIN = "Main hand";
   public static final String OFF = "Off hand";
   public static final String SWING_VANILLA = "Vanilla";
   public static final String SWING_SMOOTH = "Smooth";
   public static final String SWING_CHOP = "Chop";
   public static final String SWING_SLASH = "Slash";
   public static final String SWING_PUNCH = "Punch";
   public static final String EQUIP_VANILLA = "Vanilla";
   public static final String EQUIP_SMOOTH = "Smooth";
   public static final String EQUIP_OFF = "Instant";
   private static final dev.uwuclient.eb.k.t.j OFFSET = var0 -> Math.abs(var0) < 0.005 ? "0" : String.format(Locale.ROOT, "%+.2f", var0).replace('-', '−');
   private static final dev.uwuclient.eb.k.t.j ANGLE = var0 -> (
         Math.abs(var0) < 0.5 ? "0" : String.format(Locale.ROOT, "%+d", Math.round(var0)).replace('-', '−')
      )
      + "°";
   public final y preset = this.section("Placement").mode("preset", "Placement", "A starting point: the studio fine-tunes it", "Vanilla", o.names());
   public final y editing = this.mode("editing", "Editing", "Which hand the sliders move", "Main hand", new String[]{"Main hand", "Off hand"});
   public final dev.uwuclient.eb.k.v mirror = this.bool("mirror", "Mirror off hand", "Off hand follows, mirrored", true);
   public final q.v main = new q.v(this, "main");
   public final q.v off = new q.v(this, "off");
   public final y swing = this.section("Swing").mode("swing", "Style", "How you hit, chop and mine", "Smooth", "Vanilla", "Smooth", "Chop", "Slash", "Punch");
   public final dev.uwuclient.eb.k.t swingSpeed = this.number(
      "swing_speed", "Speed", "How quick it looks (only to you)", 1.0, 0.5, 2.0, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER
   );
   public final dev.uwuclient.eb.k.t swingAmount = this.number(
      "swing_amount", "Intensity", "How far your hand swings", 1.0, 0.0, 1.5, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v blur = this.section("Swing blur").bool("blur", "Swing blur", "A clean trail as you chop or hit", true);
   public final dev.uwuclient.eb.k.t blurLength = this.number(
      "blur_length", "Length", "How far back the trail reaches", 0.35, 0.1, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t blurStrength = this.number(
      "blur_strength", "Strength", "How clearly the trail shows", 0.6, 0.1, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.v blurRadiance = this.bool("blur_radiance", "Radiance light", "With Radiance, the trail glows too", true);
   public final dev.uwuclient.eb.k.t sway = this.section("Movement")
      .number("sway", "Sway", "Your hand trails as you look around", 1.0, 0.0, 2.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT);
   public final dev.uwuclient.eb.k.t bobbing = this.number(
      "bobbing", "Bobbing", "As you walk (with View Bobbing on)", 1.0, 0.0, 1.5, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t momentum = this.number(
      "momentum", "Momentum", "Leans as you strafe, dips as you land", 0.5, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final dev.uwuclient.eb.k.t breathing = this.number(
      "breathing", "Breathing", "A slow float while you stand still", 0.4, 0.0, 1.0, 0.05, dev.uwuclient.eb.k.t.j.PERCENT
   );
   public final y equip = this.section("Items").mode("equip", "Switching", "How a new item comes up", "Smooth", "Vanilla", "Smooth", "Instant");
   public final dev.uwuclient.eb.k.v cooldownDip = this.bool("cooldown_dip", "Cooldown dip", "Lowered while your attack recharges", true);
   public final dev.uwuclient.eb.k.v emptyHand = this.bool("empty_hand", "Empty hand", "Show your arm when you hold nothing", true);
   public final dev.uwuclient.eb.k.k studioKey = this.keybind("studio_key", "Studio key", "Opens the Hand Studio in game");
   private final w studio = new w(this);

   public q() {
      super("hand_movement", "Hand Movement", "Place, swing and move your hand your way", "hand", b.PLAYER);
      this.editing.visibleWhen(() -> !this.mirror.enabled());
      this.main.visibleWhen(() -> this.mirror.enabled() || this.editing.is("Main hand"));
      this.off.visibleWhen(() -> !this.mirror.enabled() && this.editing.is("Off hand"));
      this.blurLength.visibleWhen(this.blur::enabled);
      this.blurStrength.visibleWhen(this.blur::enabled);
      this.blurRadiance.visibleWhen(this.blur::enabled);
      this.enabledByDefault();
   }

   @Override
   public dev.uwuclient.e7.i.y studio() {
      return this.studio;
   }

   public void onKey(int var1) {
      if (this.studioKey.matches(var1)) {
         w.open(class_310.method_1551());
      }
   }

   public void choosePreset(String var1) {
      o.d var2 = o.byName(var1);
      if (var2 != null) {
         this.edited().set(var2.values());
         this.preset.set(var1);
      }
   }

   public q.v offPlacement() {
      return this.mirror.enabled() ? this.main : this.off;
   }

   public q.v edited() {
      return !this.mirror.enabled() && !this.editing.is("Main hand") ? this.off : this.main;
   }

   public c swingStyle() {
      String var1 = this.swing.get();

      return switch (var1) {
         case "Vanilla" -> c.VANILLA;
         case "Chop" -> c.CHOP;
         case "Slash" -> c.SLASH;
         case "Punch" -> c.PUNCH;
         default -> c.SMOOTH;
      };
   }

   public static final class v {
      public final dev.uwuclient.eb.k.t x;
      public final dev.uwuclient.eb.k.t y;
      public final dev.uwuclient.eb.k.t z;
      public final dev.uwuclient.eb.k.t pitch;
      public final dev.uwuclient.eb.k.t yaw;
      public final dev.uwuclient.eb.k.t roll;
      public final dev.uwuclient.eb.k.t size;

      v(q var1, String var2) {
         this.x = var1.number(var2 + "_x", "Sideways", "Towards the middle, or out", 0.0, -0.6, 0.6, 0.01, q.OFFSET);
         this.y = var1.number(var2 + "_y", "Height", "Up, or down out of the way", 0.0, -0.6, 0.6, 0.01, q.OFFSET);
         this.z = var1.number(var2 + "_z", "Depth", "Closer, or further away", 0.0, -0.6, 0.6, 0.01, q.OFFSET);
         this.pitch = var1.number(var2 + "_pitch", "Tilt", "Tipped forwards or back", 0.0, -90.0, 90.0, 1.0, q.ANGLE);
         this.yaw = var1.number(var2 + "_yaw", "Turn", "Turned in or out", 0.0, -90.0, 90.0, 1.0, q.ANGLE);
         this.roll = var1.number(var2 + "_roll", "Roll", "Rolled around your view", 0.0, -90.0, 90.0, 1.0, q.ANGLE);
         this.size = var1.number(var2 + "_size", "Size", "Smaller or larger", 1.0, 0.4, 1.6, 0.01, dev.uwuclient.eb.k.t.j.PERCENT);
      }

      void visibleWhen(BooleanSupplier var1) {
         for (dev.uwuclient.eb.k.t var5 : this.all()) {
            var5.visibleWhen(var1);
         }
      }

      public dev.uwuclient.eb.k.t[] all() {
         return new dev.uwuclient.eb.k.t[]{this.x, this.y, this.z, this.pitch, this.yaw, this.roll, this.size};
      }

      public boolean matches(double[] var1) {
         dev.uwuclient.eb.k.t[] var2 = this.all();

         for (int var3 = 0; var3 < var2.length; var3++) {
            if (Math.abs(var2[var3].get() - var1[var3]) > 1.0E-4) {
               return false;
            }
         }

         return true;
      }

      public void set(double[] var1) {
         dev.uwuclient.eb.k.t[] var2 = this.all();

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3].set(var1[var3]);
         }
      }

      public void reset() {
         for (dev.uwuclient.eb.k.t var4 : this.all()) {
            var4.reset();
         }
      }

      public boolean isDefault() {
         for (dev.uwuclient.eb.k.t var4 : this.all()) {
            if (!var4.isDefault()) {
               return false;
            }
         }

         return true;
      }
   }
}
