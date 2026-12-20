package dev.uwuclient.packages.client.y;

import com.google.gson.JsonElement;
import dev.uwuclient.qo;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.mixin.M1456;
import dev.uwuclient.mixin.M1651;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1132;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_3222;
import net.minecraft.class_3468;
import net.minecraft.class_3965;
import net.minecraft.class_433;

public final class j {
   private static final Map<v, Boolean> ENABLED = new LinkedHashMap<>();
   private static final Map<dev.uwuclient.eb.k.d<?>, JsonElement> SETTINGS = new LinkedHashMap<>();
   private static final List<String> FAILURES = new ArrayList<>();
   private static boolean running;
   private static boolean exitWhenDone;
   private static boolean allowUnattended;
   private static boolean accelerated;
   private static boolean originalPause;
   private static j.o phase;
   private static int ticks;
   private static int totalTicks;
   private static int checks;
   private static int vanillaUses;
   private static long startedAt;
   private static j.d before;
   private static CompletableFuture<j.d> pending;

   private j() {
   }

   public static boolean unattended() {
      return qo.DEV && running && allowUnattended && class_310.method_1551().method_1576() != null;
   }

   public static void run(String var0) {
      class_310 var1 = class_310.method_1551();
      if (qo.DEV && var1.method_1576() != null && var1.field_1724 != null) {
         if (var0.equals("exit")) {
            exitWhenDone = true;
         } else if (var0.equals("run") && !running) {
            start(var1);
         }
      } else {
         qo.LOGGER.warn("Face Use smoke requires a development integrated vanilla world");
      }
   }

   private static void start(class_310 var0) {
      FAILURES.clear();
      totalTicks = 0;
      checks = 0;
      startedAt = System.nanoTime();
      allowUnattended = true;
      running = true;
      accelerated = false;

      for (v var2 : y.all()) {
         if (var2.toggleable()) {
            ENABLED.put(var2, var2.enabled());
            var2.setEnabled(false);
         }
      }

      dev.uwuclient.y.o var6 = y.FACE_USE;

      for (dev.uwuclient.eb.k.d var3 : var6.settings()) {
         SETTINGS.put(var3, var3.save().deepCopy());
      }

      expect(y.byId("face_use") == var6 && var6.name().equals("Face Use"), "requested module registered");

      for (dev.uwuclient.eb.k.d var9 : var6.settings()) {
         if (var9 instanceof dev.uwuclient.eb.k.v var4) {
            var4.set(!var4.defaultValue());
         } else if (var9 instanceof t var5) {
            var5.set(var5.max());
         }

         JsonElement var10 = var9.save().deepCopy();
         var9.reset();
         var9.load(var10);
         expect(var9.save().equals(var10), "setting JSON round trip: " + var9.id());
      }

      var6.settings().forEach(dev.uwuclient.eb.k.d::reset);
      originalPause = var0.field_1690.field_1837;
      var0.field_1690.field_1837 = false;
      var0.method_1507(null);
      var0.field_1729.method_1610();
      release(var0);
      command(var0, "gamerule send_command_feedback false");
      command(var0, "gamerule spawn_mobs false");
      command(var0, "gamemode survival");
      command(var0, "clear @s");
      command(var0, "fill -3 200 -3 3 207 3 minecraft:air");
      command(var0, "fill -3 199 -3 3 199 3 minecraft:smooth_quartz");
      command(var0, "tp @s 0.5 200 0.5 0 -50");
      change(j.o.GUARDS);
      qo.LOGGER.info("Face Use integrated VANILLA smoke started; no anticheat acceptance is implied");
   }

   public static void tick(class_310 var0) {
      if (!running) {
         if (exitWhenDone) {
            exitWhenDone = false;
            var0.method_1592();
         }
      } else if (++totalTicks <= 600
         && System.nanoTime() - startedAt <= 50000000000L
         && var0.field_1724 != null
         && var0.field_1687 != null
         && var0.method_1576() != null) {
         if (var0.field_1729.method_1613()) {
            var0.field_1729.method_1610();
         }

         ticks++;

         try {
            switch (phase) {
               case GUARDS:
                  if (ticks >= 25) {
                     guards(var0);
                     change(j.o.SETTLE);
                  }
                  break;
               case SETTLE:
                  if (ticks >= 10) {
                     prepare(var0);
                  }
                  break;
               case READY:
                  ready(var0);
                  break;
               case HOLD:
                  held(var0);
            }
         } catch (RuntimeException var2) {
            qo.LOGGER.error("Face Use smoke failed in {}", phase, var2);
            expect(false, var2.toString());
            finish(var0);
         }
      } else {
         expect(false, "world disappeared or smoke deadline reached in " + phase);
         finish(var0);
      }
   }

   private static void guards(class_310 var0) {
      dev.uwuclient.y.o var1 = y.FACE_USE;
      M1456 var2 = (M1456)var0;
      var0.field_1690.field_1904.method_23481(true);
      var0.field_1724.method_6122(class_1268.field_5810, class_1799.field_8037);
      hold(var0, class_1802.field_8287);
      var0.field_1765 = class_3965.method_17778(var0.field_1724.method_33571(), class_2350.field_11036, class_2338.method_49638(var0.field_1724.method_33571()));
      ((M1651)var0).uwuclient$startUseItem();
      expect(var2.uwuclient$rightClickDelay() == 4, "disabled real vanilla startUseItem retains four-tick delay");
      var1.setEnabled(true);
      hold(var0, class_1802.field_8287);
      ((M1651)var0).uwuclient$startUseItem();
      expect(var2.uwuclient$rightClickDelay() == 1, "enabled mixin changes real vanilla startUseItem to one tick");
      var1.delay.set(2.0);
      hold(var0, class_1802.field_8287);
      ((M1651)var0).uwuclient$startUseItem();
      expect(var2.uwuclient$rightClickDelay() == 2, "real vanilla hook respects configured delay");
      hold(var0, class_1802.field_8287);
      var1.delay.set(100.0);
      expect(n.delay(var0, 4) == 4, "delay clamps to vanilla maximum");
      var1.delay.set(-100.0);
      expect(n.delay(var0, 4) == 1, "delay clamps to one action per tick");
      hold(var0, class_1802.field_20391);
      var0.field_1765 = new class_3965(var0.field_1724.method_73189(), class_2350.field_11036, var0.field_1724.method_24515().method_10074(), false);
      expect(n.delay(var0, 4) == 1, "enabled blocks accelerate when a block is targeted");
      var1.blocks.set(false);
      expect(n.delay(var0, 4) == 4, "blocks toggle excludes blocks");
      var1.blocks.set(true);
      var0.field_1765 = class_3965.method_17778(var0.field_1724.method_33571(), class_2350.field_11036, class_2338.method_49638(var0.field_1724.method_33571()));
      expect(n.delay(var0, 4) == 4, "blocks retain vanilla timing when aimed into air");
      hold(var0, class_1802.field_8287);
      expect(n.delay(var0, 4) == 1, "experience bottles enabled by default");
      var1.experience.set(false);
      expect(n.delay(var0, 4) == 4, "experience toggle excludes bottles");
      var1.experience.set(true);

      for (class_1792 var4 : List.of(class_1802.field_8543, class_1802.field_8803)) {
         hold(var0, var4);
         expect(n.delay(var0, 4) == 4, "projectile excluded by default: " + var4);
         var1.projectiles.set(true);
         expect(n.delay(var0, 4) == 1, "projectile opt-in: " + var4);
         var1.projectiles.set(false);
      }

      for (class_1792 var16 : List.of(class_1802.field_8436, class_1802.field_8150)) {
         hold(var0, var16);
         expect(n.delay(var0, 4) == 4, "throwable potion excluded by default: " + var16);
         var1.potions.set(true);
         expect(n.delay(var0, 4) == 1, "throwable potion opt-in: " + var16);
         var1.potions.set(false);
      }

      for (class_1792 var17 : List.of(class_1802.field_8102, class_1802.field_8229, class_1802.field_8634, class_1802.field_8550, class_1802.field_8574)) {
         hold(var0, var17);
         expect(n.delay(var0, 4) == 4, "unsupported item retains vanilla timing: " + var17);
      }

      var0.field_1724.method_6122(class_1268.field_5810, new class_1799(class_1802.field_8287));
      hold(var0, class_1802.field_8600);
      expect(n.delay(var0, 4) == 4, "nonempty main hand prevents offhand acceleration");
      var0.field_1724.method_6122(class_1268.field_5808, class_1799.field_8037);
      expect(n.delay(var0, 4) == 1, "empty main hand allows selected offhand item");
      var1.offhand.set(false);
      expect(n.delay(var0, 4) == 4, "offhand toggle respected");
      var1.offhand.set(true);
      var0.field_1724.method_6122(class_1268.field_5810, class_1799.field_8037);
      hold(var0, class_1802.field_8287);
      class_1799 var15 = var0.field_1724.method_6047();
      var0.field_1724.method_7357().method_62835(var15, 20);
      expect(n.delay(var0, 4) == 4, "active item cooldown remains respected");
      var0.field_1724.method_7357().method_7900(var0.field_1724.method_7357().method_62836(var15));
      var0.field_1724.method_6019(class_1268.field_5808);
      expect(n.delay(var0, 4) == 4, "active item use retains vanilla timing");
      var0.field_1724.method_6021();
      var0.field_1690.field_1904.method_23481(false);
      expect(n.delay(var0, 4) == 4, "module cannot accelerate without held use input");
      var0.field_1690.field_1904.method_23481(true);
      var0.field_1755 = new class_433(false);

      try {
         expect(n.delay(var0, 4) == 4, "open screen preserves vanilla timing");
      } finally {
         var0.field_1755 = null;
      }

      allowUnattended = false;

      try {
         expect(n.delay(var0, 4) == 4, "ordinary unfocused client preserves vanilla timing");
      } finally {
         allowUnattended = true;
      }

      var1.setEnabled(false);
      ((M1651)var0).uwuclient$startUseItem();
      expect(var2.uwuclient$rightClickDelay() == 4, "disabling again restores real vanilla use delay");
      release(var0);
   }

   private static void prepare(class_310 var0) {
      release(var0);
      y.FACE_USE.setEnabled(accelerated);
      command(var0, "clear @s");
      command(var0, "item replace entity @s hotbar.0 with minecraft:experience_bottle 64");
      var0.field_1724.method_31548().method_61496(0);
      change(j.o.READY);
   }

   private static void ready(class_310 var0) {
      if (ticks >= 20) {
         j.d var1 = result(var0);
         if (var1 != null) {
            qo.LOGGER
               .info(
                  "Face Use fixture ready: enabled={}, server bottles={}, client bottles={}",
                  new Object[]{accelerated, var1.bottles, var0.field_1724.method_6047().method_7947()}
               );
            expect(
               var1.bottles == 64 && var0.field_1724.method_6047().method_31574(class_1802.field_8287) && !var0.field_1724.method_31549().field_7477,
               "survival fixture starts with 64 server bottles"
            );
            before = var1;
            ((M1456)var0).uwuclient$setRightClickDelay(0);
            var0.field_1690.field_1904.method_23481(true);
            change(j.o.HOLD);
         }
      }
   }

   private static void held(class_310 var0) {
      if (ticks == 40) {
         release(var0);
      }

      if (ticks >= 48) {
         j.d var1 = result(var0);
         if (var1 != null) {
            int var2 = before.bottles - var1.bottles;
            expect(var2 == var1.uses - before.uses, "server consumption matches server item-use statistics");
            qo.LOGGER
               .info(
                  "Face Use vanilla held use: enabled={}, ticks=40, server consumed={}, stat delta={}",
                  new Object[]{accelerated, var2, var1.uses - before.uses}
               );
            if (!accelerated) {
               vanillaUses = var2;
               expect(var2 >= 9 && var2 <= 11, "disabled client consumes about ten bottles in forty ticks");
               accelerated = true;
               prepare(var0);
            } else {
               expect(var2 >= 38 && var2 <= 40, "enabled client consumes about forty bottles in forty ticks");
               expect(var2 >= vanillaUses * 3, "enabled real held use is at least three times faster than disabled");
               finish(var0);
            }
         }
      }
   }

   private static j.d result(class_310 var0) {
      if (pending == null) {
         pending = new CompletableFuture<>();
         CompletableFuture var1 = pending;
         class_1132 var2 = var0.method_1576();
         UUID var3 = var0.field_1724.method_5667();
         var2.execute(
            () -> {
               try {
                  class_3222 var3x = var2.method_3760().method_14602(var3);
                  if (var3x == null) {
                     throw new IllegalStateException("Server player disappeared");
                  }

                  class_1799 var4 = var3x.method_6047();
                  var1.complete(
                     new j.d(
                        var4.method_31574(class_1802.field_8287) ? var4.method_7947() : 0,
                        var3x.method_14248().method_15025(class_3468.field_15372.method_14956(class_1802.field_8287))
                     )
                  );
               } catch (Exception var5) {
                  var1.completeExceptionally(var5);
               }
            }
         );
      }

      return pending.isDone() ? pending.join() : null;
   }

   private static void hold(class_310 var0, class_1792 var1) {
      var0.field_1724.method_6122(class_1268.field_5808, new class_1799(var1));
   }

   private static void command(class_310 var0, String var1) {
      var0.field_1724.field_3944.method_45730(var1);
   }

   private static void change(j.o var0) {
      phase = var0;
      ticks = 0;
      pending = null;
   }

   private static void release(class_310 var0) {
      var0.field_1690.field_1904.method_23481(false);
      ((M1384)var0.field_1690.field_1904).uwuclient$setClickCount(0);
   }

   private static void expect(boolean var0, String var1) {
      checks++;
      if (!var0) {
         FAILURES.add(var1);
         qo.LOGGER.error("Face Use vanilla smoke assertion failed: {}", var1);
      }
   }

   private static void finish(class_310 var0) {
      release(var0);
      y.FACE_USE.setEnabled(false);
      SETTINGS.forEach(dev.uwuclient.eb.k.d::load);
      ENABLED.forEach(v::setEnabled);
      SETTINGS.clear();
      ENABLED.clear();
      var0.field_1690.field_1837 = originalPause;
      pending = null;
      allowUnattended = false;
      running = false;
      if (FAILURES.isEmpty()) {
         qo.LOGGER.info("FACE USE CLIENT CHECK PASSED: {} assertions; integrated VANILLA only", checks);
      } else {
         qo.LOGGER.error("FACE USE CLIENT CHECK FAILED: {}", FAILURES);
      }
   }

private record d(int bottles, int uses) {
}

   private static enum o {
      GUARDS,
      SETTLE,
      READY,
      HOLD;

}
}
