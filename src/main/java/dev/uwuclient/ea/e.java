package dev.uwuclient.ea;

import dev.uwuclient.eb.b;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.k.y;
import dev.uwuclient.ex.s;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents.Disconnect;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_310;
import net.minecraft.class_3486;
import net.minecraft.class_3532;
import net.minecraft.class_3675;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_5498;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import org.joml.Vector3fc;

public final class e extends v {
   public static final double MIN_DISTANCE = 1.5;
   public static final double MAX_DISTANCE = 12.0;
   private static final double DEGREES_PER_UNIT = 0.15;
   private static final float MAX_PITCH = 90.0F;
   private static final float OUT_SECONDS = 0.45F;
   private static final float BACK_SECONDS = 0.42F;
   private static final double ZOOM_SECONDS = 0.3;
   private static final double SCROLL_STEP = 1.12;
   private static final double INSIDE_HEAD = 0.45;
   private static final double BODY_CLEAR = 1.2;
   private static final double HANDS_UNTIL = 0.35;
   private static final double WALL_EASE = 9.0;
   private static final double WALL_STEP = 0.0625;
   private static final double OPEN_SECONDS = 0.12;
   private static final double CLOSE_SECONDS = 0.5;
   private static final double OPEN_HOLD = 0.8;
   private static final double SEE_HOLD = 2.0;
   private static final double SEE_NEAR = 0.35;
   private static final double TOUR_TURN = 9.0;
   private static final double TOUR_PITCH = 23.0;
   private static final double TOUR_NOD = 8.0;
   private static final double TOUR_BREATH = 0.14;
   private static final double TOUR_NOD_SECONDS = 37.0;
   private static final double TOUR_BREATH_SECONDS = 53.0;
   private static final double TOUR_WAIT = 2.5;
   private static final double TOUR_START = 1.6;
   private static final double TOUR_SOFT = 5.0;
   private static final double TOUR_BEHIND = 1.3;
   public final y activation;
   public final dev.uwuclient.eb.k.v animation;
   public final dev.uwuclient.eb.k.t animationSpeed;
   public final dev.uwuclient.eb.k.t distance;
   public final dev.uwuclient.eb.k.v throughWalls;
   private boolean down;
   private boolean engaged;
   private volatile class_5498 before;
   private class_638 level;
   private float yaw;
   private float pitch;
   private float presenceFrom;
   private float presenceTo;
   private float turnedFrom;
   private float turnedTo;
   private float turned;
   private long tweenStart;
   private float tweenSeconds;
   private float presence;
   private float frozen = -1.0F;
   boolean devHold;
   private double wanted = 4.0;
   private double reach = 4.0;
   private double reachSpeed;
   private double held;
   private boolean glued = true;
   private int wallFrame = -1;
   private double shown;
   private boolean behindWall;
   private double sinceWall = 2.0;
   private double sinceNear = 2.0;
   private float behind;
   private int openFrame = -1;
   private long lastFrame;
   private double frameSeconds;
   private int frame;
   private long scrolledAt;
   private dev.uwuclient.eb.k.t tour;
   private boolean toured;
   private long turnedAt;
   private double tourPace;
   private double tourSeconds;
   private double steadyY;
   private double steadySpeed;
   private int steadyFrame = -1;
   static final String TRACE = "shown,open,behind";

   public e() {
      super("freelook", "Freelook", "Look around without turning", "scan-eye", b.RENDER);
      this.setKey(342);
      this.enabledByDefault();
      this.activation = this.mode("activation", "Activation", "Hold the key or click to toggle", "Hold", new String[]{"Hold", "Toggle"});
      this.animation = this.bool("animation", "Animation", "Glide from close to far and back. Off, it jumps at once", true);
      this.animationSpeed = this.number(
         "animation_speed", "Animation speed", "How fast the camera glides out and back", 1.0, 0.25, 3.0, 0.05, dev.uwuclient.eb.k.t.j.MULTIPLIER
      );
      this.animationSpeed.visibleWhen(this.animation::enabled);
      this.distance = this.number(
         "distance", "Distance", "How far away it floats. Scroll to change it", 4.0, 1.5, 12.0, 0.1, dev.uwuclient.eb.k.t.j.unit(" blocks")
      );
      this.throughWalls = this.bool("through_walls", "Through walls", "See yourself through the wall behind you", false);
   }

   @Override
   public boolean keybindToggles() {
      return false;
   }

   public void init() {
      ClientTickEvents.START_CLIENT_TICK.register(this::tick);
      ClientPlayConnectionEvents.DISCONNECT.register((Disconnect)(var1, var2) -> var2.execute(() -> this.reset(var2)));
   }

   @Override
   protected void onDisable() {
      if (this.tour == null) {
         this.release();
      }
   }

   public void tour(class_310 var1, dev.uwuclient.eb.k.t var2) {
      class_746 var3 = var1.field_1724;
      if (!this.engaged && var3 != null && var3.method_5805() && !var3.method_6113() && var1.method_1560() == var3 && !dev.uwuclient.eb.y.FREECAM.detached()) {
         this.tour = var2;
         this.toured = true;
         this.tourPace = 0.0;
         this.turnedAt = 0L;
         this.engage(var1);
      }
   }

   public void tourOver(class_310 var1, boolean var2) {
      if (this.tour != null) {
         this.tour = null;
         if (var2) {
            this.finish(var1);
         } else {
            this.release();
         }
      }
   }

   public boolean touring() {
      return this.tour != null;
   }

   private void tourOn(dev.uwuclient.eb.k.t var1, long var2) {
      double var4 = this.frameSeconds;
      double var6 = this.turnedAt != 0L && !((var2 - this.turnedAt) / 1.0E9 > 2.5) ? 0.0 : 1.0;
      this.tourPace = this.tourPace + (var6 - this.tourPace) * (1.0 - Math.exp(-var4 * (var6 > this.tourPace ? 0.625 : 12.0)));
      double var8 = var4 * this.tourPace;
      this.tourSeconds += var8;
      this.yaw += (float)(9.0 * var8);
      double var10 = 23.0 + 8.0 * Math.sin(this.tourSeconds * 2.0 * Math.PI / 37.0);
      this.pitch = this.pitch + (float)((var10 - this.pitch) * (1.0 - Math.exp(-var8 * 1.1)));
      this.wanted = var1.get() * (1.0 + 0.14 * Math.sin(this.tourSeconds * 2.0 * Math.PI / 53.0));
   }

   private double steady(double var1) {
      if (this.steadyFrame != this.frame) {
         if (this.steadyFrame >= 0 && !(Math.abs(var1 - this.steadyY) > 8.0)) {
            double var3 = this.steadyY - var1;
            double var5 = this.steadySpeed + 5.0 * var3;
            double var7 = Math.exp(-5.0 * this.frameSeconds);
            this.steadyY = var1 + (var3 + var5 * this.frameSeconds) * var7;
            this.steadySpeed = (this.steadySpeed - 5.0 * var5 * this.frameSeconds) * var7;
         } else {
            this.steadyY = var1;
            this.steadySpeed = 0.0;
         }

         this.steadyFrame = this.frame;
      }

      return class_3532.method_15350(this.steadyY - var1, -1.3, 1.3);
   }

   public boolean through() {
      return this.toured || this.throughWalls.enabled();
   }

   private double far() {
      return (this.tour == null ? this.distance : this.tour).get();
   }

   public boolean active() {
      return this.before != null;
   }

   public boolean engaged() {
      return this.engaged;
   }

   public void onKey(int var1, int var2) {
      if (var1 != -1 && var1 == this.key() && this.tour == null) {
         class_310 var3 = class_310.method_1551();
         boolean var4 = this.activation.is("Toggle");
         if (var2 == 0) {
            this.down = false;
            if (!var4) {
               this.release();
            }
         } else if (var2 == 1 && !this.down) {
            this.down = true;
            if (var3.field_1755 != null || var3.method_18506() != null) {
               return;
            }

            if (var4 && this.engaged) {
               this.release();
            } else if (this.mayLook(var3)) {
               this.engage(var3);
            }
         }
      }
   }

   public void turn(double var1, double var3) {
      this.yaw += (float)(var1 * 0.15);
      this.pitch = class_3532.method_15363(this.pitch + (float)(var3 * 0.15), -90.0F, 90.0F);
      this.turnedAt = System.nanoTime();
   }

   public boolean onScroll(double var1, double var3) {
      double var5 = var3 == 0.0 ? -var1 : var3;
      if (!this.engaged || !Double.isFinite(var5) || var5 == 0.0) {
         return false;
      } else if (this.tour != null) {
         this.tour.set(this.tour.get() * Math.pow(1.12, -class_3532.method_15350(var5, -10.0, 10.0)));
         this.scrolledAt = System.nanoTime();
         return true;
      } else {
         this.wanted = class_3532.method_15350(this.wanted * Math.pow(1.12, -class_3532.method_15350(var5, -10.0, 10.0)), 1.5, 12.0);
         this.distance.set(this.wanted);
         this.scrolledAt = System.nanoTime();
         return true;
      }
   }

   public float sinceScroll() {
      return this.scrolledAt == 0L ? Float.MAX_VALUE : (float)(System.nanoTime() - this.scrolledAt) / 1.0E9F;
   }

   public double wantedDistance() {
      return this.tour == null ? this.wanted : this.tour.get();
   }

   private boolean mayLook(class_310 var1) {
      class_746 var2 = var1.field_1724;
      return this.enabled()
         && var1.field_1687 != null
         && var2 != null
         && var2.method_5805()
         && !var2.method_6113()
         && var1.method_1560() == var2
         && (this.devHold || var1.method_1569() && var1.field_1729.method_1613())
         && !dev.uwuclient.eb.y.FREECAM.detached();
   }

   private void engage(class_310 var1) {
      class_746 var2 = var1.field_1724;
      if (var2 != null) {
         if (!this.active()) {
            this.before = var1.field_1690.method_31044();
            boolean var3 = this.before == class_5498.field_26666;
            this.yaw = var2.method_36454() + (var3 ? 180 : 0);
            this.pitch = var3 ? -var2.method_36455() : var2.method_36455();
            this.wanted = this.reach = this.far();
            this.reachSpeed = 0.0;
            this.presence = 0.0F;
            this.turned = 1.0F;
            this.glued = true;
            this.shown = 0.0;
            this.level = var1.field_1687;
            if (this.before.method_31034()) {
               var1.field_1690.method_31043(class_5498.field_26665);
            }
         } else {
            this.wanted = this.far();
         }

         this.engaged = true;
         this.tween(1.0F, this.glide(0.45F) * (1.0F - this.presence));
      }
   }

   private void release() {
      if (this.engaged) {
         this.engaged = false;
         this.tween(0.0F, this.glide(0.42F) * Math.max(0.35F, this.presence));
      }
   }

   private float glide(float var1) {
      return this.animation.enabled() ? var1 / this.animationSpeed.floatValue() : 0.0F;
   }

   private void tween(float var1, float var2) {
      this.presenceFrom = this.presence;
      this.presenceTo = var1;
      this.turnedFrom = this.turned;
      this.turnedTo = var1;
      this.tweenStart = System.nanoTime();
      this.tweenSeconds = var2 <= 0.0F ? 0.0F : Math.max(0.05F, var2);
   }

   private void finish(class_310 var1) {
      if (this.before != null && var1.field_1690.method_31044() != this.before) {
         var1.field_1690.method_31043(this.before);
      }

      this.before = null;
      this.tour = null;
      this.toured = false;
      this.steadyFrame = -1;
      this.engaged = this.devHold = false;
      this.presence = this.turned = 0.0F;
      this.shown = 0.0;
      this.noWalls();
   }

   private void reset(class_310 var1) {
      if (this.active()) {
         this.finish(var1);
      }
   }

   private void tick(class_310 var1) {
      if (this.active()) {
         while (var1.field_1690.field_1824.method_1436()) {
         }

         if (this.engaged) {
            boolean var2 = this.tour != null
               || this.activation.is("Toggle")
               || this.devHold
               || var1.method_1569() && class_3675.method_15987(var1.method_22683(), this.key());
            if (!var2 || !this.mayStay(var1)) {
               this.down = false;
               this.tour = null;
               this.release();
            }
         }
      }
   }

   private boolean mayStay(class_310 var1) {
      class_746 var2 = var1.field_1724;
      return (this.enabled() || this.tour != null) && var2 != null && var2.method_5805() && !var2.method_6113() && var1.method_1560() == var2;
   }

   public void frame() {
      class_310 var1 = class_310.method_1551();
      long var2 = System.nanoTime();
      this.frameSeconds = this.lastFrame == 0L ? 0.0 : class_3532.method_15350((var2 - this.lastFrame) / 1.0E9, 0.0, 0.1);
      this.lastFrame = var2;
      this.frame++;
      if (this.active()) {
         f.frame(this);
         if (this.through()) {
            k.hookEntityCulling();
         }

         if (var1.field_1687 != null
            && var1.field_1687 == this.level
            && var1.field_1724 != null
            && var1.method_1560() == var1.field_1724
            && !dev.uwuclient.eb.y.FREECAM.detached()) {
            float var4 = this.frozen >= 0.0F
               ? this.frozen
               : (this.tweenSeconds <= 0.0F ? 1.0F : Math.min(1.0F, (float)(var2 - this.tweenStart) / 1.0E9F / this.tweenSeconds));
            float var5 = this.presenceTo > this.presenceFrom ? s.CUBIC_OUT.apply(var4) : s.CUBIC_IN_OUT.apply(var4);
            this.presence = class_3532.method_16439(var5, this.presenceFrom, this.presenceTo);
            this.turned = class_3532.method_16439(var5, this.turnedFrom, this.turnedTo);
            if (this.tour != null && this.engaged) {
               this.tourOn(this.tour, var2);
            }

            double var6 = this.animation.enabled() ? 6.64 * this.animationSpeed.get() / 0.3 : 1000000.0;
            double var8 = this.reach - this.wanted;
            double var10 = this.reachSpeed + var6 * var8;
            double var12 = Math.exp(-var6 * this.frameSeconds);
            this.reach = this.wanted + (var8 + var10 * this.frameSeconds) * var12;
            this.reachSpeed = (this.reachSpeed - var6 * var10 * this.frameSeconds) * var12;
            if (!this.engaged && var4 >= 1.0F && this.frozen < 0.0F) {
               this.finish(var1);
            }
         } else {
            this.reset(var1);
         }
      }
   }

   public e.t view(class_243 var1, class_243 var2, float var3, float var4) {
      class_5498 var5 = this.before;
      boolean var6 = var5 == null || var5.method_31034();
      double var7 = class_3532.method_15363(this.presence, 0.0F, 1.0F);
      float var9 = var3 + class_3532.method_15393(this.yaw - var3) * this.turned;
      float var10 = var4 + (this.pitch - var4) * this.turned;
      double var11 = var6 ? 0.0 : var2.method_1022(var1);
      double var13 = var11 + (this.reach - var11) * var7;
      class_243 var15 = class_243.field_1353;
      if (!var6) {
         class_243 var16 = var1.method_1020(class_243.method_1030(var4, var3).method_1021(var11));
         var15 = var2.method_1020(var16).method_1021(1.0 - var7);
      }

      if (this.toured && k.available()) {
         var15 = var15.method_1031(0.0, this.steady(var1.field_1351) * var7, 0.0);
      }

      return new e.t(var9, var10, var13, var15);
   }

   public double afterWalls(double var1, double var3) {
      if (this.wallFrame == this.frame) {
         return Math.min(this.shown, var3);
      } else {
         this.wallFrame = this.frame;
         if (!this.glued && !(var3 < this.held)) {
            this.held = this.held + (var3 - this.held) * (1.0 - Math.exp(-9.0 * this.frameSeconds));
         } else {
            this.held = var3;
         }

         this.glued = this.held >= var1 - 0.001;
         this.shown = Math.max(0.0, this.held);
         return this.shown;
      }
   }

   public static double clearance(class_1937 var0, class_1297 var1, class_243 var2, Vector3fc var3, double var4) {
      double var6 = var4;

      for (int var8 = 0; var8 < 8; var8++) {
         class_243 var9 = var2.method_1031(((var8 & 1) * 2 - 1) * 0.1, ((var8 >> 1 & 1) * 2 - 1) * 0.1, ((var8 >> 2 & 1) * 2 - 1) * 0.1);
         class_243 var10 = var9.method_1031(-var3.x() * var4, -var3.y() * var4, -var3.z() * var4);
         class_3965 var11 = var0.method_17742(new class_3959(var9, var10, class_3960.field_23142, class_242.field_1348, var1));
         if (var11.method_17783() != class_240.field_1333) {
            var6 = Math.min(var6, var11.method_17784().method_1022(var2));
         }
      }

      return var6;
   }

   public static double throughFirstWall(class_1937 var0, class_1297 var1, class_243 var2, Vector3fc var3, double var4) {
      class_243 var6 = new class_243(-var3.x(), -var3.y(), -var3.z());
      class_3965 var7 = var0.method_17742(new class_3959(var2, var2.method_1019(var6.method_1021(var4)), class_3960.field_23142, class_242.field_1348, var1));
      if (var7.method_17783() == class_240.field_1333) {
         return var4;
      } else {
         double var8 = var7.method_17784().method_1022(var2);
         class_2339 var10 = new class_2339();
         double var11 = var8;

         for (double var13 = var8 + 0.0625; var13 < var4; var13 += 0.0625) {
            class_243 var15 = var2.method_1019(var6.method_1021(var13));
            var10.method_10103(class_3532.method_15357(var15.field_1352), class_3532.method_15357(var15.field_1351), class_3532.method_15357(var15.field_1350));
            class_265 var16 = var0.method_8320(var10).method_26202(var0, var10, class_3726.method_16194());
            if (var16.method_1110() || !var16.method_1107().method_996(var10).method_1014(1.0E-4).method_1006(var15)) {
               return var11;
            }

            var11 = var13;
         }

         return var4;
      }
   }

   public void walls(class_1297 var1, class_243 var2, class_243 var3, double var4, double var6) {
      double var8 = this.openFrame == this.frame ? 0.0 : this.frameSeconds;
      this.openFrame = this.frame;
      this.behindWall = var6 < var4 - 0.001;
      this.sinceWall = this.behindWall ? 0.0 : this.sinceWall + var8;
      this.sinceNear = !this.behindWall && !nextToWall(var1.method_73183(), var3) ? this.sinceNear + var8 : 0.0;
      float var10 = this.sinceWall < 0.8 ? 1.0F : 0.0F;
      float var11 = (float)(var8 / (var10 > this.behind ? 0.12 : 0.5));
      this.behind = var10 > this.behind ? Math.min(var10, this.behind + var11) : Math.max(var10, this.behind - var11);
      k.frame(var1, var2, var3, var4, var8);
   }

   public void noWalls() {
      this.behindWall = false;
      this.sinceWall = 2.0;
      this.sinceNear = 2.0;
      this.behind = 0.0F;
      k.off();
   }

   float behind() {
      return this.behind;
   }

   public boolean seesThrough() {
      return this.active() && this.sinceNear < 2.0;
   }

   private static boolean nextToWall(class_1937 var0, class_243 var1) {
      class_2339 var2 = new class_2339();

      for (int var3 = 0; var3 < 8; var3++) {
         var2.method_10103(
            class_3532.method_15357(var1.field_1352 + ((var3 & 1) * 2 - 1) * 0.35),
            class_3532.method_15357(var1.field_1351 + ((var3 >> 1 & 1) * 2 - 1) * 0.35),
            class_3532.method_15357(var1.field_1350 + ((var3 >> 2 & 1) * 2 - 1) * 0.35)
         );
         if (var0.method_8320(var2).method_26225()) {
            return true;
         }
      }

      return false;
   }

   public static class_5636 eyeFog(class_1297 var0) {
      if (var0 != null && var0.method_5777(class_3486.field_15518)) {
         return class_5636.field_27885;
      } else {
         return var0 != null && var0.method_5777(class_3486.field_15517) ? class_5636.field_27886 : class_5636.field_27888;
      }
   }

   public boolean hidesBody() {
      return !this.fromEyes() ? false : this.shown < 0.45 || this.presence < 0.999F && this.shown < 1.2;
   }

   public float handsDown() {
      if (this.active() && this.fromEyes()) {
         double var1 = Math.max(this.shown / 1.2, this.presence / 0.35);
         return (float)class_3532.method_15350(var1, 0.0, 1.0);
      } else {
         return 1.0F;
      }
   }

   public boolean inHead() {
      return this.active() && this.handsDown() < 1.0F;
   }

   private boolean fromEyes() {
      return this.before == null || this.before.method_31034();
   }

   public boolean passesWalls() {
      return this.active() && this.through();
   }

   public void freeze(float var1) {
      if (var1 < 0.0F && this.frozen >= 0.0F) {
         this.tweenStart = System.nanoTime() - (long)(this.frozen * this.tweenSeconds * 1.0E9);
      }

      this.frozen = var1 < 0.0F ? -1.0F : class_3532.method_15363(var1, 0.0F, 1.0F);
   }

   String trace() {
      return String.format(Locale.ROOT, "%.2f,%.2f,%.2f,%d", this.yaw, this.shown, this.behind, this.behindWall ? 1 : 0);
   }

   public String describe(class_310 var1) {
      class_746 var2 = var1.field_1724;
      class_243 var3 = var1.field_1773.method_19418().method_71156();
      return String.format(
         Locale.ROOT,
         "active %s, engaged %s, presence %.3f, reach %.2f (wanted %.2f, setting %.1f), shown %.2f, glued %s, behind %s %.2f (can %s), orbit %.1f %.1f, camera %.2f %.2f %.2f, body %s, view %s, hands %.2f",
         this.active(),
         this.engaged,
         this.presence,
         this.reach,
         this.wanted,
         this.distance.get(),
         this.shown,
         this.glued,
         this.behindWall,
         this.behind,
         k.available(),
         this.yaw,
         this.pitch,
         var3.field_1352,
         var3.field_1351,
         var3.field_1350,
         var2 == null
            ? "none"
            : String.format(
               Locale.ROOT,
               "%.2f %.2f %.2f yaw %.1f pitch %.1f",
               var2.method_23317(),
               var2.method_23320(),
               var2.method_23321(),
               var2.method_36454(),
               var2.method_36455()
            ),
         var1.field_1690.method_31044(),
         this.handsDown()
      );
   }

   public record t(float yaw, float pitch, double distance, class_243 offset) {
   }
}
