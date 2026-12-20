package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.qu.r;
import net.minecraft.class_1268;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_310;
import net.minecraft.class_4081;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_9334;

public final class q extends dev.uwuclient.eb.v {
   private static final double DOWN_SPEED = 860.0;
   private static final double BACK_SPEED = 540.0;
   private static final float DOWN_ENOUGH = 88.5F;
   private static final int DOWN_TICKS = 20;
   private static final int BACK_TICKS = 20;
   public final dev.uwuclient.eb.k.v speed;
   public final dev.uwuclient.eb.k.v strength;
   public final dev.uwuclient.eb.k.v fireResistance;
   public final t delay;
   private v action;
   private final r look = new r();
   private float lookPitch = Float.NaN;
   private float oldPitch;
   private boolean thrown;
   private int retryAt;
   private int downTicks;
   private int thrownAge;
   private int backTicks;
   private long throwsMade;
   private class_746 seenPlayer;
   private class_638 seenLevel;

   public q() {
      super("auto_potion", "Auto Potion", "Splash missing combat buffs from your hotbar", "flask-conical", b.COMBAT);
      this.speed = this.bool("speed", "Speed", "Refresh Speed when it expires", true);
      this.strength = this.bool("strength", "Strength", "Refresh Strength when it expires", true);
      this.fireResistance = this.bool("fire_resistance", "Fire resistance", "Refresh Fire Resistance when it expires", true);
      this.delay = this.number("delay", "Throw interval", "Minimum time between potion attempts", 20.0, 5.0, 60.0, 1.0, t.j.unit(" ticks"));
   }

   private class_6880<class_1291> needed(class_1799 var1) {
      class_310 var2 = class_310.method_1551();
      if (!var1.method_31574(class_1802.field_8436)) {
         return null;
      } else {
         class_1844 var3 = (class_1844)var1.method_58694(class_9334.field_49651);
         if (var3 == null) {
            return null;
         } else {
            class_6880 var4 = null;

            for (class_1293 var6 : var3.method_57397()) {
               if (((class_1291)var6.method_5579().comp_349()).method_18792() == class_4081.field_18272) {
                  return null;
               }

               if ((
                     this.speed.enabled() && var6.method_55654(class_1294.field_5904)
                        || this.strength.enabled() && var6.method_55654(class_1294.field_5910)
                        || this.fireResistance.enabled() && var6.method_55654(class_1294.field_5918)
                  )
                  && !var2.field_1724.method_6059(var6.method_5579())) {
                  var4 = var6.method_5579();
               }
            }

            return var4;
         }
      }
   }

   void tick() {
      class_310 var1 = class_310.method_1551();
      if (this.seenPlayer != var1.field_1724 || this.seenLevel != var1.field_1687) {
         this.stop(false);
         this.retryAt = 0;
         this.seenPlayer = var1.field_1724;
         this.seenLevel = var1.field_1687;
      }

      if (this.action != null) {
         class_746 var5 = this.action.player;
         if (this.look.touched()) {
            if (!this.thrown) {
               this.pause(var5);
            }

            this.stop(false);
         } else if (this.action.valid()
            && (this.thrown || this.action.matches() && this.needed(var5.method_5998(this.action.hand)) != null)
            && var5.method_24828()) {
            if (!this.thrown) {
               this.downTicks = var5.method_36455() >= 88.5F ? this.downTicks + 1 : 0;
               if (this.action.age() >= 3 && this.downTicks >= 2) {
                  this.thrown = this.action.use();
                  this.retryAt = var5.field_6012 + Math.max(20, this.delay.intValue());
                  if (!this.thrown) {
                     this.stop(true);
                     return;
                  }

                  this.throwsMade++;
                  this.thrownAge = this.action.age();
               } else if (this.action.age() > 20) {
                  this.pause(var5);
                  this.stop(true);
               }
            } else {
               if (this.action.age() >= this.thrownAge + 2) {
                  this.stop(true);
               }
            }
         } else {
            if (!this.thrown) {
               this.pause(var5);
            }

            this.stop(true);
         }
      } else {
         if (!Float.isNaN(this.lookPitch)) {
            class_746 var2 = var1.field_1724;
            if (var2 == null || this.look.touched() || ++this.backTicks > 20 || Math.abs(var2.method_36455() - this.lookPitch) < 0.3F && !this.look.moving()) {
               this.lookPitch = Float.NaN;
               this.look.stop();
            }
         }

         if (this.enabled()
            && v.ready()
            && var1.field_1724.field_6012 >= this.retryAt
            && var1.field_1724.method_24828()
            && !var1.field_1724.method_5799()
            && !var1.field_1724.method_5771()
            && !var1.field_1724.method_6115()
            && !var1.field_1690.field_1886.method_1434()) {
            int var4 = -1;

            for (int var3 = 0; var3 < 9; var3++) {
               if (this.needed(var1.field_1724.method_31548().method_5438(var3)) != null) {
                  var4 = var3;
                  break;
               }
            }

            if (var4 >= 0) {
               this.action = v.acquire(this, var4, class_1268.field_5808);
               if (this.action != null) {
                  if (Float.isNaN(this.lookPitch)) {
                     this.oldPitch = var1.field_1724.method_36455();
                  }

                  this.lookPitch = 90.0F;
                  this.downTicks = 0;
                  this.look.retarget();
               }
            }
         }
      }
   }

   private void stop(boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (this.action != null) {
         boolean var3 = var2.field_1724 == this.action.player && var2.field_1687 == this.action.level;
         this.action.close();
         if (var1 && var3 && !this.look.touched()) {
            this.lookPitch = this.oldPitch;
            this.backTicks = 0;
            this.look.retarget();
         } else {
            this.lookPitch = Float.NaN;
            this.look.stop();
         }
      } else if (!var1) {
         this.lookPitch = Float.NaN;
         this.look.stop();
      }

      this.action = null;
      this.thrown = false;
      this.downTicks = 0;
   }

   private void pause(class_746 var1) {
      this.retryAt = Math.max(this.retryAt, var1.field_6012 + 10);
   }

   void frame() {
      class_310 var1 = class_310.method_1551();
      if (!Float.isNaN(this.lookPitch) && var1.field_1724 != null && var1.field_1724 == this.seenPlayer) {
         this.look.frame(var1, var1.field_1724, Float.NaN, this.lookPitch, this.action != null ? 860.0 : 540.0);
      }
   }

   public String diagnostics() {
      return "throws=" + this.throwsMade + " active=" + (this.action != null) + " look=" + this.lookPitch;
   }

   @Override
   protected void onEnable() {
      this.retryAt = 0;
   }

   @Override
   protected void onDisable() {
      this.stop(true);
   }
}
