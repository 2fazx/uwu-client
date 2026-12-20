package dev.uwuclient.eq;

import dev.uwuclient.eb.b;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1392;
import dev.uwuclient.mixin.M1617;
import java.util.ArrayDeque;
import net.minecraft.class_10185;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_342;
import net.minecraft.class_3675;
import net.minecraft.class_490;
import net.minecraft.class_636;
import net.minecraft.class_746;
import net.minecraft.class_3675.class_306;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;

public final class z extends dev.uwuclient.eb.v {
   private final ArrayDeque<z.h> pending = new ArrayDeque<>();
   private int ticks;
   private int quietTicks;
   private int holdUntil = -1;
   private long queued;
   private long applied;
   private long dropped;
   private long movementTicks;
   private static boolean devForward;

   public z() {
      super("inventory_move", "Inventory Move", "Move in your inventory; briefly stop to apply clicks", "backpack", b.MOVEMENT);
   }

   public static class_10185 input(class_10185 var0) {
      return dev.uwuclient.eb.y.INVENTORY_MOVE.read(var0);
   }

   private class_10185 read(class_10185 var1) {
      if (!this.context()) {
         this.clear();
         return var1;
      } else if (this.pending.isEmpty() && this.ticks > this.holdUntil) {
         class_310 var2 = class_310.method_1551();
         if (var2.field_1755.method_25399() instanceof class_342) {
            return var1;
         } else {
            class_10185 var3 = new class_10185(
               down(var2.field_1690.field_1894),
               down(var2.field_1690.field_1881),
               down(var2.field_1690.field_1913),
               down(var2.field_1690.field_1849),
               down(var2.field_1690.field_1903),
               down(var2.field_1690.field_1832),
               false
            );
            if (moving(var3)) {
               this.movementTicks++;
            }

            return var3;
         }
      } else {
         return class_10185.field_54098;
      }
   }

   private static boolean down(class_304 var0) {
      class_310 var1 = class_310.method_1551();
      if (!B2.m135()) {
         class_306 var2 = ((M1617)var0).uwuclient$movementKey();
         if (var2.method_1442() == class_307.field_1672) {
            return GLFW.glfwGetMouseButton(var1.method_22683().method_4490(), var2.method_1444()) == 1;
         } else {
            return var2.method_1442() == class_307.field_1668 && var2.method_1444() >= 0
               ? class_3675.method_15987(var1.method_22683(), var2.method_1444())
               : var0.method_1434();
         }
      } else {
         return var0.method_1434() || devForward && var0 == var1.field_1690.field_1894;
      }
   }

   public static boolean click(class_636 var0, int var1, int var2, int var3, class_1713 var4, class_1657 var5) {
      return dev.uwuclient.eb.y.INVENTORY_MOVE.enqueue(var0, var1, var2, var3, var4, var5);
   }

   private boolean enqueue(class_636 var1, int var2, int var3, int var4, class_1713 var5, class_1657 var6) {
      class_310 var7 = class_310.method_1551();
      if (!this.context() || var1 != var7.field_1761 || var6 != var7.field_1724 || var6.field_7512 != var6.field_7498 || var2 != var6.field_7498.field_7763) {
         return false;
      } else if (this.pending.isEmpty()
         && this.ticks > this.holdUntil
         && !moving(var7.field_1724.method_71091())
         && !var7.field_1724.method_5624()
         && !physicalMovement()) {
         return false;
      } else {
         if (this.pending.size() < 32) {
            this.pending.addLast(new z.h((class_490)var7.field_1755, var6, var6.field_7512, var3, var4, var5, this.ticks));
            this.queued++;
         } else {
            this.dropped++;
         }

         this.quietTicks = 0;
         this.holdUntil = Math.max(this.holdUntil, this.ticks + 2);
         return true;
      }
   }

   public static void beforeTick(class_746 var0) {
      dev.uwuclient.eb.y.INVENTORY_MOVE.tick(var0);
   }

   private void tick(class_746 var1) {
      this.ticks++;
      if (!this.context()) {
         this.clear();
      } else {
         class_310 var2 = class_310.method_1551();
         var1.method_5728(false);
         if (this.pending.isEmpty()) {
            this.quietTicks = 0;
         } else {
            z.h var3 = this.pending.peekFirst();
            if (var3.player == var1 && var3.screen == var2.field_1755 && var3.menu == var1.field_7512 && this.ticks - var3.created <= 40) {
               boolean var4 = !moving(var1.method_71091()) && !var1.method_5624() && !var1.method_6115() && !((M1392)var1).uwuclient$wasSprinting();
               this.quietTicks = var4 ? this.quietTicks + 1 : 0;
               if (this.quietTicks >= 2) {
                  this.pending.removeFirst();

                  try {
                     var2.field_1761.method_2906(var3.menu.field_7763, var3.slot, var3.button, var3.type, var1);
                     this.applied++;
                  } finally {
                     this.holdUntil = this.ticks + 1;
                     this.quietTicks = 0;
                  }
               }
            } else {
               this.clear();
            }
         }
      }
   }

   private boolean context() {
      class_310 var1 = class_310.method_1551();
      return this.enabled()
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.field_1761 != null
         && var1.field_1724.method_5805()
         && !var1.field_1724.method_7325()
         && !var1.field_1724.method_6113()
         && !var1.field_1724.method_5765()
         && var1.method_1560() == var1.field_1724
         && var1.field_1755 instanceof class_490
         && var1.method_18506() == null
         && !var1.method_1493()
         && (B2.m135() || GLFW.glfwGetWindowAttrib(var1.method_22683().method_4490(), 131073) == 1);
   }

   private static boolean moving(class_10185 var0) {
      return var0.comp_3159() || var0.comp_3160() || var0.comp_3161() || var0.comp_3162() || var0.comp_3163() || var0.comp_3164() || var0.comp_3165();
   }

   private static boolean physicalMovement() {
      class_315 var0 = class_310.method_1551().field_1690;
      return down(var0.field_1894)
         || down(var0.field_1881)
         || down(var0.field_1913)
         || down(var0.field_1849)
         || down(var0.field_1903)
         || down(var0.field_1832)
         || down(var0.field_1867);
   }

   private void clear() {
      this.dropped = this.dropped + this.pending.size();
      this.pending.clear();
      this.quietTicks = 0;
      this.holdUntil = -1;
   }

   public String diagnostics() {
      return "movementTicks=" + this.movementTicks + " queued=" + this.queued + " applied=" + this.applied + " dropped=" + this.dropped;
   }

   public static void devForward(boolean var0) {
      if (B2.m135()) {
         devForward = var0;
      }
   }

   @Override
   protected void onEnable() {
      this.clear();
      this.queued = this.applied = this.dropped = this.movementTicks = 0L;
   }

   @Override
   protected void onDisable() {
      this.clear();
   }

   private record h(class_490 screen, class_1657 player, class_1703 menu, int slot, int button, class_1713 type, int created) {
   }
}
