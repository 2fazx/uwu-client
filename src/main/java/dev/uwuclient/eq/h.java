package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.qu.r;
import net.minecraft.class_10185;
import net.minecraft.class_1294;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_746;

public final class h extends dev.uwuclient.eb.v {
   public final t pitch = this.number("pitch", "Glide pitch", "Look down by this angle while gliding", 68.0, 0.0, 89.0, 1.0, t.j.unit("°"));
   private static final double LOOK_SPEED = 600.0;
   private class_746 owner;
   private boolean takingOff;
   private boolean released;
   private boolean requested;
   private boolean steering;
   private final r look = new r();
   private long jumps;
   private long glideTicks;
   private long landings;

   public h() {
      super("elytra_recast", "Elytra Recast", "Repeat elytra hops while you hold forward", "wind", b.MOVEMENT);
   }

   public static class_10185 input(class_10185 var0) {
      return dev.uwuclient.eb.y.ELYTRA_RECAST.apply(var0);
   }

   private class_10185 apply(class_10185 var1) {
      class_746 var2 = class_310.method_1551().field_1724;
      if (this.enabled()
         && f.ready()
         && !dev.uwuclient.eb.y.GRIM_BYPASSES.enabled()
         && !var2.method_31549().field_7478
         && !var2.method_5799()
         && !var2.method_5771()
         && !var2.method_6101()
         && !var2.method_6059(class_1294.field_5902)
         && var1.comp_3159()
         && !var1.comp_3160()
         && !var1.comp_3164()
         && hasGlider(var2)) {
         if (this.owner != var2) {
            this.release();
            this.owner = var2;
         }

         boolean var3 = false;
         if (var2.method_24828()) {
            if (this.takingOff && this.requested) {
               this.landings++;
            }

            this.takingOff = this.released = this.requested = false;
            if (!var2.method_6128()) {
               this.takingOff = true;
               this.jumps++;
               var3 = true;
            }
         } else if (var2.method_6128()) {
            this.glideTicks++;
         } else if (this.takingOff) {
            if (!this.released) {
               this.released = true;
            } else if (!this.requested) {
               this.requested = true;
               var3 = true;
            }
         }

         this.steering = this.takingOff || var2.method_6128();
         return new class_10185(var1.comp_3159(), var1.comp_3160(), var1.comp_3161(), var1.comp_3162(), var3, var1.comp_3164(), true);
      } else {
         this.release();
         return var1;
      }
   }

   private static boolean hasGlider(class_746 var0) {
      for (class_1304 var2 : class_1304.field_54086) {
         if (class_1309.method_63624(var0.method_6118(var2), var2)) {
            return true;
         }
      }

      return false;
   }

   private void release() {
      this.owner = null;
      this.takingOff = this.released = this.requested = this.steering = false;
   }

   void frame() {
      class_310 var1 = class_310.method_1551();
      class_746 var2 = var1.field_1724;
      if (var2 == null) {
         this.look.stop();
      } else {
         if (this.steering && this.owner == var2 && this.enabled()) {
            this.look.frame(var1, var2, Float.NaN, this.pitch.floatValue(), 600.0);
         } else {
            this.look.coast(var1, var2);
         }
      }
   }

   public String diagnostics() {
      return "jumps=" + this.jumps + " glideTicks=" + this.glideTicks + " landings=" + this.landings;
   }

   @Override
   protected void onEnable() {
      this.release();
      this.jumps = this.glideTicks = this.landings = 0L;
   }

   @Override
   protected void onDisable() {
      this.release();
   }
}
