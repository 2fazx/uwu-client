package dev.uwuclient.eq;

import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.uwuclient.d.g;
import dev.uwuclient.eb.b;
import dev.uwuclient.eb.k.t;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.loader.api.winter.B2;
import dev.uwuclient.mixin.M1384;
import dev.uwuclient.qu.s;
import net.minecraft.class_10185;
import net.minecraft.class_1309;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;

public final class l extends dev.uwuclient.eb.v {
   public final t radius;
   public final t range;
   public final t aimSpeed;
   public final dev.uwuclient.eb.k.y activation;
   public final dev.uwuclient.eb.k.y direction;
   public final dev.uwuclient.eb.k.v mobs;
   public final dev.uwuclient.eb.k.v jump;
   public final dev.uwuclient.eb.k.v aim;
   public final dev.uwuclient.eb.k.v attack;
   public final dev.uwuclient.eb.k.v sprint;
   private final dev.uwuclient.oe.h motion = new dev.uwuclient.oe.h();
   private final s.a held = new s.a();
   private class_746 player;
   private class_638 level;
   private class_1309 target;
   private class_243 lastRadial = new class_243(1.0, 0.0, 0.0);
   private boolean controlling;
   private int turn = 1;
   private int flippedAt = -100;
   private int lastClick = -100;
   private long lastFrame;
   private long movementTicks;
   private long attacks;
   private long targetChanges;
   private double distance;

   public l() {
      super("target_strafe", "Target Strafe", "Close in, circle and land charged hits automatically", "orbit", b.COMBAT);
      this.radius = this.number(
         "radius", "Orbit distance", "Distance between player centres; small values allow body overlap", 0.35, 0.35, 3.0, 0.05, t.j.unit(" m")
      );
      this.range = this.number("range", "Acquire range", "Pick a visible opponent; attacks retain normal weapon reach", 4.0, 3.0, 6.0, 0.1, t.j.unit(" m"));
      this.activation = this.mode("activation", "Activation", "Always, while attacking, or while moving", "Always", new String[]{"Attack", "Moving", "Always"});
      this.direction = this.mode(
         "direction", "Direction", "Preferred orbit direction; changes when terrain blocks it", "Clockwise", new String[]{"Clockwise", "Counterclockwise"}
      );
      this.aim = this.bool("aim", "Follow target", "Turn your visible view toward the opponent", true);
      this.aimSpeed = this.number(
         "aim_speed", "Tracking speed", "Maximum correction speed of the mouse controller", 900.0, 180.0, 1440.0, 30.0, t.j.unit(" degrees/s")
      );
      this.attack = this.bool("auto_attack", "Automatic attacks", "Wait for a charged hit, actual reach and server-sent aim", true);
      this.sprint = this.bool("sprint", "Sprint to target", "Use normal sprint when closing distance", true);
      this.mobs = this.bool("mobs", "Hostile mobs", "Also target hostile mobs; always protect friends and teammates", false);
      this.jump = this.bool("jump", "Jump for criticals", "Jump normally near the target when the weapon is nearly ready", false);
      this.aimSpeed.visibleWhen(this.aim::enabled);
   }

   public static JsonObject migrate(JsonObject var0) {
      if (var0.has("auto_attack")) {
         return var0;
      } else {
         JsonObject var1 = var0.deepCopy();
         if (var1.get("radius") instanceof JsonPrimitive var2 && var2.isNumber() && Math.abs(var2.getAsDouble() - 2.3) < 0.001) {
            var1.addProperty("radius", 0.35);
         }

         if (var1.get("activation") instanceof JsonPrimitive var4 && var4.isString() && var4.getAsString().equals("Attack")) {
            var1.addProperty("activation", "Always");
         }

         return var1;
      }
   }

   private boolean ready() {
      class_310 var1 = class_310.method_1551();
      return this.enabled()
         && var1.field_1724 != null
         && var1.field_1687 != null
         && var1.field_1761 != null
         && var1.field_1724.method_5805()
         && !var1.field_1724.method_7325()
         && !var1.field_1724.method_6113()
         && var1.method_1560() == var1.field_1724
         && var1.field_1755 == null
         && var1.method_18506() == null
         && !var1.method_1493()
         && (var1.field_1729.method_1613() || B2.m135())
         && !var1.field_1724.method_5765()
         && !B0.m41()
         && !var1.field_1724.method_6115()
         && !var1.field_1724.method_3144()
         && !var1.field_1690.field_1904.method_1434()
         && !var1.field_1690.field_1832.method_1434()
         && !var1.field_1761.method_2923()
         && !v.busy()
         && !var1.field_1724.method_31549().field_7479
         && !var1.field_1724.method_6128()
         && !var1.field_1724.method_5799()
         && !var1.field_1724.method_5771()
         && !dev.uwuclient.h.t.driving()
         && !dev.uwuclient.o5.z.driving()
         && !B0.m87()
         && !dev.uwuclient.of.t.controlling()
         && !B2.m33()
         && !B2.m34();
   }

   private boolean activated() {
      class_315 var1 = class_310.method_1551().field_1690;
      return this.activation.is("Always")
         || this.activation.is("Attack") && var1.field_1886.method_1434()
         || this.activation.is("Moving")
            && (var1.field_1894.method_1434() || var1.field_1881.method_1434() || var1.field_1913.method_1434() || var1.field_1849.method_1434());
   }

   void tick() {
      class_310 var1 = class_310.method_1551();
      if (this.player != var1.field_1724 || this.level != var1.field_1687) {
         this.reset();
         this.player = var1.field_1724;
         this.level = var1.field_1687;
      }

      this.controlling = this.ready() && this.activated();
      if (!this.controlling) {
         this.release();
      } else {
         class_1309 var2 = this.valid(this.target, this.range.get() + 0.75) ? this.target : null;
         class_1309 var3 = B0.m68();
         if (this.valid(var3, this.range.get() + 0.75)) {
            var2 = var3;
         }

         if (var2 == null && var1.field_1765 instanceof class_3966 var4 && var4.method_17782() instanceof class_1309 var5 && this.valid(var5, this.range.get())
            )
          {
            var2 = var5;
         }

         if (var2 == null) {
            double var10 = Double.POSITIVE_INFINITY;

            for (class_1309 var7 : this.level.method_18467(class_1309.class, this.player.method_5829().method_1014(this.range.get()))) {
               if (this.valid(var7, this.range.get())) {
                  double var8 = this.player.method_5858(var7);
                  if (var8 < var10) {
                     var10 = var8;
                     var2 = var7;
                  }
               }
            }
         }

         if (var2 != this.target) {
            this.motion.reset();
            this.lastFrame = 0L;
            this.targetChanges++;
            this.lastRadial = new class_243(1.0, 0.0, 0.0);
         }

         this.target = var2;
         if (this.target == null) {
            this.controlling = false;
            this.distance = 0.0;
         } else {
            this.distance = Math.hypot(this.player.method_23317() - this.target.method_23317(), this.player.method_23321() - this.target.method_23321());
         }
      }
   }

   private boolean valid(class_1309 var1, double var2) {
      return var1 != null
         && this.player != null
         && this.level != null
         && var1.method_73183() == this.level
         && var1.method_5732()
         && this.player.method_5858(var1) <= var2 * var2
         && Math.abs(var1.method_23318() - this.player.method_23318()) < 2.5
         && B2.m8(this.player, var1, true, this.mobs.enabled())
         && !B2.m9(this.player, var1, true)
         && B2.m29(class_310.method_1551(), this.player, this.player.method_33571(), var1.method_5829());
   }

   public boolean aiming() {
      return this.controlling && this.target != null && this.aim.enabled() && this.ready() && this.activated() && !B0.m40() && B0.m68() == null;
   }

   public boolean ownsAttacks() {
      return this.controlling
         && this.target != null
         && this.attack.enabled()
         && this.ready()
         && this.activated()
         && !B0.m40()
         && B0.m68() == null
         && B2.m28(this.player.method_6047());
   }

   public void frame() {
      long var1 = System.nanoTime();
      double var3 = this.lastFrame == 0L ? 0.0 : (var1 - this.lastFrame) / 1.0E9;
      this.lastFrame = var1;
      if (!this.aiming()) {
         this.motion.stop();
      } else {
         class_310 var5 = class_310.method_1551();
         if (this.valid(this.target, this.range.get() + 0.75)) {
            if (var3 > 0.1) {
               this.motion.reset();
            }

            class_238 var14 = this.target.method_5829();
            class_243 var7 = this.player.method_33571();
            class_243 var8 = new class_243(
                  (var14.field_1323 + var14.field_1320) * 0.5,
                  class_3532.method_15350(var7.field_1351, var14.field_1322 + 0.25, var14.field_1325 - 0.12),
                  (var14.field_1321 + var14.field_1324) * 0.5
               )
               .method_1020(var7);
            if (!(var8.method_37268() < 4.0E-4)) {
               double var9 = Math.toDegrees(Math.atan2(var8.field_1350, var8.field_1352)) - 90.0;
               double var11 = -Math.toDegrees(Math.atan2(var8.field_1351, var8.method_37267()));
               dev.uwuclient.oe.h.w var13 = this.motion
                  .step(
                     class_3532.method_15338(var9 - this.player.method_36454()),
                     var11 - this.player.method_36455(),
                     0.0,
                     0.0,
                     this.aimSpeed.get(),
                     (Double)var5.field_1690.method_42495().method_41753(),
                     dev.uwuclient.eb.y.ZOOM.mouseScale(),
                     true,
                     Math.min(0.05, Math.max(0.0, var3))
                  );
               this.player.method_5872(var13.yaw() / 0.15F, var13.pitch() / 0.15F);
            }
         } else {
            dev.uwuclient.oe.h.w var6 = this.motion
               .coast((Double)var5.field_1690.method_42495().method_41753(), dev.uwuclient.eb.y.ZOOM.mouseScale(), Math.min(0.05, Math.max(0.0, var3)));
            if (var6.yaw() != 0.0 || var6.pitch() != 0.0) {
               this.player.method_5872(var6.yaw() / 0.15F, var6.pitch() / 0.15F);
            }
         }
      }
   }

   public void beforeKeys() {
      class_310 var1 = class_310.method_1551();
      if (this.controlling
         && this.attack.enabled()
         && this.ready()
         && this.activated()
         && this.valid(this.target, this.range.get() + 0.75)
         && !B0.m40()
         && B0.m68() == null
         && B2.m28(this.player.method_6047())
         && !B2.m2(this.player)
         && !B2.m5(this.player)
         && this.player.field_6012 - this.lastClick >= 3
         && !B2.m133()
         && ((M1384)var1.field_1690.field_1886).uwuclient$clickCount() <= 0
         && ((M1384)var1.field_1690.field_1904).uwuclient$clickCount() <= 0
         && var1.field_1765 instanceof class_3966 var2
         && var2.method_17782() == this.target
         && B2.m6(this.player, this.target)
         && !this.shouldJump()
         && !(this.player.method_7261(-0.5F) < 1.0F)
         && B2.m132(this.player, this.target, true, true, this.jump.enabled()) <= 0
         && (!B2.m128(this.player, this.target) || B2.m129(this.player.method_6047()) || g.breaks(var1, this.player))) {
         B2.m27(var1);
         B0.m74(0);
         this.lastClick = this.player.field_6012;
         this.attacks++;
      }
   }

   private boolean shouldJump() {
      return this.jump.enabled()
         && this.target != null
         && this.player.method_24828()
         && this.distance < 2.0
         && !this.player.method_5624()
         && this.player.method_7261(2.0F) >= 0.65F
         && this.level.method_8587(this.player, this.player.method_5829().method_1012(0.0, 1.3, 0.0));
   }

   public static class_10185 input(class_10185 var0) {
      return dev.uwuclient.eb.y.TARGET_STRAFE.shape(var0);
   }

   private class_10185 shape(class_10185 var1) {
      if (this.controlling && this.ready() && this.activated() && this.target != null && !var1.comp_3164() && !B2.m35()) {
         class_243 var2 = new class_243(this.target.method_23317() - this.target.field_6014, 0.0, this.target.method_23321() - this.target.field_5969);
         if (var2.method_1033() > 0.4) {
            var2 = var2.method_1029().method_1021(0.4);
         }

         class_243 var3 = this.target.method_73189().method_1019(var2.method_1021(1.5));
         class_243 var4 = this.player.method_73189().method_1019(this.player.method_18798().method_18805(0.7, 0.0, 0.7));
         class_243 var5 = new class_243(var4.field_1352 - var3.field_1352, 0.0, var4.field_1350 - var3.field_1350);
         double var6 = var5.method_1033();
         var5 = var6 < 0.05 ? this.lastRadial : var5.method_1021(1.0 / var6);
         this.lastRadial = var5;
         int var8 = this.direction.is("Clockwise") ? this.turn : -this.turn;
         double var9 = class_3532.method_15350((this.radius.get() - var6) * 4.5, -4.0, 2.5);
         double var11 = class_3532.method_15350(1.0 - Math.max(0.0, var6 - this.radius.get() - 0.35), 0.0, 1.0);
         class_243 var13 = var2.method_1021(4.651162790697675);
         class_243 var14 = var5.method_1021(var9)
            .method_1031(-var5.field_1350 * var8 * var11, 0.0, var5.field_1352 * var8 * var11)
            .method_1019(var13)
            .method_1029();
         l.w var15 = this.choose(var14, var1);
         if (var15 == null || var15.score < 0.45) {
            class_243 var16 = var5.method_1021(var9)
               .method_1031(var5.field_1350 * var8 * var11, 0.0, -var5.field_1352 * var8 * var11)
               .method_1019(var13)
               .method_1029();
            l.w var17 = this.choose(var16, var1);
            if (var17 != null && (var15 == null || var17.score > var15.score + 0.15) && this.player.field_6012 - this.flippedAt > 8) {
               var15 = var17;
               this.turn = -this.turn;
               this.flippedAt = this.player.field_6012;
            }
         }

         if (var15 != null) {
            this.movementTicks++;
            return var15.keys;
         } else {
            return new class_10185(false, false, false, false, var1.comp_3163() || this.shouldJump(), false, false);
         }
      } else {
         return var1;
      }
   }

   private l.w choose(class_243 var1, class_10185 var2) {
      double var3 = Math.toRadians(this.player.method_36454());
      l.w var5 = null;
      double var6 = Double.NEGATIVE_INFINITY;
      int var8 = 0;
      int var9 = 0;

      for (int var10 = -1; var10 <= 1; var10++) {
         for (int var11 = -1; var11 <= 1; var11++) {
            if (var10 != 0 || var11 != 0) {
               class_243 var12 = new class_243(-Math.sin(var3) * var10 + Math.cos(var3) * var11, 0.0, Math.cos(var3) * var10 + Math.sin(var3) * var11)
                  .method_1029();
               double var13 = var12.method_1026(var1);
               double var15 = var13 + this.held.lead(var10, var11, this.player.field_6012);
               if ((var5 == null || !(var15 <= var6)) && this.safe(var12)) {
                  boolean var17 = this.sprint.enabled() && var10 > 0 && this.distance > this.radius.get() + 1.0 && this.player.method_7344().method_7586() > 6;
                  class_10185 var18 = new class_10185(var10 > 0, var10 < 0, var11 > 0, var11 < 0, var2.comp_3163() || this.shouldJump(), false, var17);
                  var5 = new l.w(var18, var13);
                  var6 = var15;
                  var8 = var10;
                  var9 = var11;
               }
            }
         }
      }

      if (var5 != null) {
         this.held.held(var8, var9, this.player.field_6012);
      }

      return var5;
   }

   private boolean safe(class_243 var1) {
      class_243 var2 = var1.method_1021(0.35);
      if (!this.level.method_8587(this.player, this.player.method_5829().method_997(var2))) {
         return false;
      } else {
         double var3 = this.player.method_24828() ? 0.8 : 2.4;

         for (double var8 : new double[]{-0.2, 0.2}) {
            for (double var13 : new double[]{-0.2, 0.2}) {
               class_243 var15 = this.player.method_73189().method_1019(var2).method_1031(var8, 0.1, var13);
               class_3965 var16 = this.level
                  .method_17742(new class_3959(var15, var15.method_1031(0.0, -var3, 0.0), class_3960.field_17558, class_242.field_1348, this.player));
               if (var16.method_17783() == class_240.field_1333) {
                  return false;
               }

               if (this.hazard(var16.method_17777()) || this.hazard(class_2338.method_49638(var15)) || this.hazard(var16.method_17777().method_10084())) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private boolean hazard(class_2338 var1) {
      class_2680 var2 = this.level.method_8320(var1);
      return var2.method_27852(class_2246.field_10164)
         || var2.method_27852(class_2246.field_10036)
         || var2.method_27852(class_2246.field_22089)
         || var2.method_27852(class_2246.field_10029)
         || var2.method_27852(class_2246.field_10092)
         || var2.method_27852(class_2246.field_17350)
         || var2.method_27852(class_2246.field_23860)
         || !this.level.method_8316(var1).method_15769();
   }

   private void release() {
      this.target = null;
      this.controlling = false;
      this.distance = 0.0;
      this.motion.stop();
      this.lastFrame = 0L;
   }

   private void reset() {
      this.release();
      this.turn = 1;
      this.flippedAt = this.lastClick = -100;
   }

   public String diagnostics() {
      return "movementTicks="
         + this.movementTicks
         + " target="
         + (this.target == null ? -1 : this.target.method_5628())
         + " distance="
         + this.distance
         + " attacks="
         + this.attacks
         + " switches="
         + this.targetChanges
         + " aiming="
         + this.aiming();
   }

   @Override
   protected void onEnable() {
      this.reset();
      this.movementTicks = this.attacks = this.targetChanges = 0L;
   }

   @Override
   protected void onDisable() {
      this.reset();
   }

   private record w(class_10185 keys, double score) {
   }
}
