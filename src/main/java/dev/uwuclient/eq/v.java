package dev.uwuclient.eq;

import dev.uwuclient.h.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;

final class v {
   private static v current;
   private static v pendingRelease;
   final dev.uwuclient.eb.v owner;
   final class_746 player;
   final class_638 level;
   final class_1268 hand;
   final class_1792 item;
   final int home;
   final int slot;
   final int started;
   private boolean using;
   private boolean closed;

   private v(dev.uwuclient.eb.v var1, int var2, class_1268 var3) {
      class_310 var4 = class_310.method_1551();
      this.owner = var1;
      this.player = var4.field_1724;
      this.level = var4.field_1687;
      this.hand = var3;
      this.home = this.player.method_31548().method_67532();
      this.slot = var2;
      this.started = this.player.field_6012;
      if (var3 == class_1268.field_5808) {
         this.player.method_31548().method_61496(var2);
      }

      this.item = this.player.method_5998(var3).method_7909();
   }

   static boolean ready() {
      class_310 var0 = class_310.method_1551();
      return var0.field_1724 != null
         && var0.field_1687 != null
         && var0.field_1761 != null
         && var0.method_1562() != null
         && var0.field_1724.method_5805()
         && !var0.field_1724.method_7325()
         && !var0.field_1724.method_6113()
         && !var0.field_1724.method_5765()
         && var0.method_1560() == var0.field_1724
         && var0.field_1755 == null
         && var0.method_18506() == null
         && !var0.method_1493()
         && (var0.field_1729.method_1613() || B2.m135())
         && var0.field_1724.field_7512 == var0.field_1724.field_7498
         && var0.field_1724.field_7498.method_34255().method_7960()
         && !var0.field_1724.method_3144()
         && !B0.m40()
         && !t.driving()
         && !dev.uwuclient.o5.z.driving()
         && !B0.m87()
         && !dev.uwuclient.of.t.controlling()
         && !B2.m33()
         && !B2.m34();
   }

   static v acquire(dev.uwuclient.eb.v var0, int var1, class_1268 var2) {
      class_310 var3 = class_310.method_1551();
      return current == null && ready() && !var3.field_1724.method_6115() && !var3.field_1690.field_1904.method_1434() && var1 >= 0 && var1 <= 8
         ? (current = new v(var0, var1, var2))
         : null;
   }

   boolean valid() {
      class_310 var1 = class_310.method_1551();
      return !this.closed
         && current == this
         && this.owner.enabled()
         && ready()
         && var1.field_1724 == this.player
         && var1.field_1687 == this.level
         && this.player.field_6012 - this.started < 100
         && this.player.method_31548().method_67532() == (this.hand == class_1268.field_5808 ? this.slot : this.home);
   }

   boolean matches() {
      return this.player.method_5998(this.hand).method_31574(this.item);
   }

   int age() {
      return this.player.field_6012 - this.started;
   }

   boolean use() {
      if (this.valid() && this.matches() && !this.player.method_7357().method_7904(this.player.method_5998(this.hand))) {
         class_310 var1 = class_310.method_1551();
         boolean var2 = var1.field_1761.method_2919(this.player, this.hand).method_23665();
         this.using = var2 && this.player.method_6115() && this.player.method_6058() == this.hand;
         if (var2 && !this.using) {
            this.player.method_6104(this.hand);
         }

         return var2;
      } else {
         return false;
      }
   }

   static boolean sustain(class_746 var0) {
      return current != null
         && current.using
         && current.player == var0
         && current.valid()
         && var0.method_6115()
         && var0.method_6058() == current.hand
         && current.matches();
   }

   static void cleanup() {
      v var0 = pendingRelease;
      pendingRelease = null;
      if (var0 != null) {
         class_310 var1 = class_310.method_1551();
         if (var1.field_1724 == var0.player
            && var1.field_1687 == var0.level
            && var1.field_1761 != null
            && var0.player.method_6115()
            && var0.player.method_6058() == var0.hand
            && var0.player.method_6030().method_31574(var0.item)) {
            var1.field_1761.method_2897(var0.player);
         }
      }
   }

   void close() {
      if (!this.closed) {
         this.closed = true;
         if (current == this) {
            current = null;
         }

         class_310 var1 = class_310.method_1551();
         if (var1.field_1724 == this.player && var1.field_1687 == this.level && var1.field_1761 != null) {
            if (this.using && this.player.method_6115() && this.player.method_6058() == this.hand && this.player.method_6030().method_31574(this.item)) {
               pendingRelease = this;
            }

            if (this.hand == class_1268.field_5808 && this.player.method_31548().method_67532() == this.slot) {
               this.player.method_31548().method_61496(this.home);
            }
         }
      }
   }

   static boolean busy() {
      return current != null;
   }
}
