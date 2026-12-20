package dev.uwuclient.u;

import dev.uwuclient.qo;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.u.g.z;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_1268;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import org.joml.Matrix4f;

public abstract class r implements k {
   private static final float RARE_DRAW = 0.12F;
   private static final float RARE_INSPECT = 0.16F;
   private static final float RARE_WALK = 0.15F;
   private static final float STEP_WAIT = 0.5F;
   private static final float IDLE_INSPECTS = 0.4F;
   private static final float BLEND = 0.14F;
   private static final float WALK_BLEND = 0.16F;
   private static final float ATTACK_BLEND = 0.05F;
   private static final float CANCEL_BLEND = 0.16F;
   private static final float LOWER = 0.6F;
   private static final Random RANDOM = new Random();
   private final String id;
   private volatile dev.uwuclient.u.g.r moves;
   private volatile boolean failed;
   private final r.g[] hands = new r.g[]{new r.g(), new r.g()};
   private final dev.uwuclient.u.g.g.a sounds = B0::m216;
   private static final int HISTORY = 48;
   private static final Matrix4f SCRATCH_POSE = new Matrix4f();
   private static final Matrix4f SCRATCH_ARM = new Matrix4f();
   private static final Matrix4f SCRATCH_REST = new Matrix4f();
   private static final Matrix4f SCRATCH_PLACE = new Matrix4f();
   private static final Matrix4f SCRATCH_OUT = new Matrix4f();

   protected r(String var1) {
      this.id = var1;

      for (r.g var5 : this.hands) {
         for (int var6 = 0; var6 < 48; var6++) {
            var5.frames[var6] = new Matrix4f();
         }
      }
   }

   @Override
   public final String id() {
      return this.id;
   }

   public final dev.uwuclient.u.g.r moves() {
      dev.uwuclient.u.g.r var1 = this.moves;
      if (var1 == null && !this.failed) {
         synchronized (this) {
            if (this.moves == null && !this.failed) {
               String var3 = "/assets/uwuclient/knives/" + this.id + "/moves.txt";

               try (InputStream var4 = r.class.getResourceAsStream(var3)) {
                  this.moves = dev.uwuclient.u.g.r.load(var4, var3);
               } catch (Exception var10) {
                  this.failed = true;
                  qo.LOGGER.error("Knives: could not read {}", var3, var10);
               }
            }

            var1 = this.moves;
         }
      }

      return var1;
   }

   @Override
   public void warmUp() {
      this.moves();
   }

   @Override
   public List<String> showcase() {
      dev.uwuclient.u.g.r var1 = this.moves();
      ArrayList var2 = new ArrayList();
      if (var1 != null) {
         for (dev.uwuclient.u.g.j.o var4 : List.of(dev.uwuclient.u.g.j.o.DRAW, dev.uwuclient.u.g.j.o.INSPECT)) {
            for (dev.uwuclient.u.g.j var6 : var1.of(var4)) {
               if (!var6.label.isEmpty()) {
                  var2.add(var6.label);
               }
            }
         }
      }

      return var2;
   }

   protected final dev.uwuclient.u.g.j labelled(String var1) {
      dev.uwuclient.u.g.r var2 = this.moves();
      if (var2 != null && var1 != null) {
         for (dev.uwuclient.u.g.j var4 : var2.clips) {
            if (var4.label.equals(var1)) {
               return var4;
            }
         }
      }

      return null;
   }

   @Override
   public float showcaseLength(String var1) {
      dev.uwuclient.u.g.j var2 = this.labelled(var1);
      return var2 == null ? 1.0F : var2.length;
   }

   @Override
   public void stageSounds(String var1, float var2, float var3) {
      dev.uwuclient.u.g.j var4 = this.labelled(var1);
      if (var4 != null) {
         for (dev.uwuclient.u.g.j.k var6 : var4.sounds) {
            if (var6.time() > var2 && var6.time() <= var3) {
               B0.m216(var6.name(), var6.volume(), var6.pitch());
            }
         }
      }
   }

   protected final boolean stagePose(String var1, float var2, float[] var3) {
      dev.uwuclient.u.g.r var4 = this.moves();
      if (var4 == null) {
         return false;
      } else {
         dev.uwuclient.u.g.j var5 = this.labelled(var1);
         if (var5 == null) {
            System.arraycopy(var4.rig.rest(), 0, var3, 0, 18);
            return var1 == null;
         } else {
            var2 = Math.min(var2, var5.length);
            var5.sample(var2, var3);
            dev.uwuclient.u.g.j.q var6 = var5.flight(var2);
            if (var6 != null) {
               float var7 = 360.0F * var6.progress(var2);
               var3[13] += var7 * var6.tumble();
               var3[12] += var7 * var6.spin();
               var3[14] += var7 * var6.roll();
            }

            return true;
         }
      }
   }

   @Override
   public boolean play(class_1268 var1, k.j var2) {
      dev.uwuclient.u.g.r var3 = this.moves();
      if (var3 == null) {
         return false;
      } else {
         r.g var4 = this.hands[var1.ordinal()];
         e var5 = q.module();
         boolean var6 = var5.rare.enabled();
         float var7 = var5.speed.get().floatValue();
         dev.uwuclient.u.g.j var8;
         switch (var2) {
            case DRAW:
               var8 = var3.pick(dev.uwuclient.u.g.j.o.DRAW, var6, 0.12F, var4.lastDraw, RANDOM);
               if (var8 == null) {
                  return false;
               }

               var4.lastDraw = var8;
               var4.motion().reset();
               var4.count = 0;
               var4.motion().play(var8, var7, 0.0F);
               return true;
            case INSPECT:
               var8 = this.nextInspect(var3, var4, var6);
               break;
            case IDLE:
               boolean var9 = var5.autoInspect.enabled() && RANDOM.nextFloat() < 0.4F;
               var8 = var9 ? this.nextInspect(var3, var4, var6) : var3.pick(dev.uwuclient.u.g.j.o.IDLE, false, 0.0F, var4.lastIdle, RANDOM);
               if (var8 != null && var8.sort == dev.uwuclient.u.g.j.o.IDLE) {
                  var4.lastIdle = var8;
               }
               break;
            case WALK:
               var8 = var3.pick(dev.uwuclient.u.g.j.o.WALK, var6, 0.15F, var4.lastWalk, RANDOM);
               if (var8 == null) {
                  return false;
               }

               var4.lastWalk = var8;
               var4.pending = var8;
               var4.waited = 0.0F;
               return true;
            default:
               var8 = null;
         }

         if (var8 == null) {
            return false;
         } else {
            var4.motion().play(var8, var7, 0.14F);
            return true;
         }
      }
   }

   private dev.uwuclient.u.g.j nextInspect(dev.uwuclient.u.g.r var1, r.g var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();

      for (dev.uwuclient.u.g.j var7 : var1.of(dev.uwuclient.u.g.j.o.INSPECT)) {
         (var7.rare ? var5 : var4).add(var7);
      }

      if (!var3 || var5.isEmpty() || !var4.isEmpty() && !(RANDOM.nextFloat() < 0.16F)) {
         return var4.isEmpty() ? null : (dev.uwuclient.u.g.j)var4.get(var2.inspect++ % var4.size());
      } else {
         dev.uwuclient.u.g.j var8 = var5.size() > 1
            ? var1.pick(dev.uwuclient.u.g.j.o.INSPECT, true, 1.0F, var2.lastRare, RANDOM)
            : (dev.uwuclient.u.g.j)var5.getFirst();
         var2.lastRare = var8;
         return var8;
      }
   }

   @Override
   public boolean busy(class_1268 var1) {
      r.g var2 = this.hands[var1.ordinal()];
      return var2.pending != null || var2.motion != null && var2.motion.playing();
   }

   @Override
   public boolean canHandOver(class_1268 var1) {
      return !this.busy(var1);
   }

   @Override
   public void cancel(class_1268 var1) {
      r.g var2 = this.hands[var1.ordinal()];
      var2.pending = null;
      if (var2.motion != null && var2.motion.playing() && !attacking(var2.motion.clip())) {
         var2.motion.stop(0.16F);
      }
   }

   private static boolean attacking(dev.uwuclient.u.g.j var0) {
      return var0 != null && var0.sort.ordinal() >= dev.uwuclient.u.g.j.o.SLASH.ordinal();
   }

   @Override
   public void reset(class_1268 var1) {
      r.g var2 = this.hands[var1.ordinal()];
      if (var2.motion != null) {
         var2.motion.reset();
      }

      var2.pending = null;
      var2.count = 0;
   }

   @Override
   public void attack(class_1268 var1, boolean var2, boolean var3, float var4) {
      dev.uwuclient.u.g.r var5 = this.moves();
      if (var5 != null && q.module().slashes.enabled()) {
         r.g var6 = this.hands[var1.ordinal()];
         dev.uwuclient.u.g.j var7 = null;
         if (var3) {
            var7 = var5.pick(dev.uwuclient.u.g.j.o.STAB, false, 0.0F, null, RANDOM);
         } else if (var4 < 0.55F) {
            var7 = var5.pick(dev.uwuclient.u.g.j.o.QUICK, false, 0.0F, null, RANDOM);
         }

         if (var7 == null) {
            List var8 = var5.of(dev.uwuclient.u.g.j.o.SLASH);
            if (var8.isEmpty()) {
               return;
            }

            var7 = (dev.uwuclient.u.g.j)var8.get(var6.slashes++ % var8.size());
         }

         var6.motion().play(var7, 1.0F, 0.05F);
      }
   }

   @Override
   public boolean drawFirstPerson(x var1) {
      dev.uwuclient.u.g.r var2 = this.moves();
      if (var2 != null && this.ready()) {
         r.g var3 = this.hands[var1.hand.ordinal()];
         dev.uwuclient.u.g.g var4 = var3.motion();
         class_742 var5 = var1.player;
         e var6 = q.module();
         dev.uwuclient.u.g.g.o var7 = var3.in;
         var7.dt = B0.m217() ? 0.0F : var1.dt;
         class_243 var8 = var5.method_18798();
         var7.speed = (float)var8.method_37267() * 20.0F;
         var7.vy = (float)var8.field_1351 * 20.0F;
         var7.walk = -var5.method_74192().method_74205(var1.partialTick);
         var7.yaw = var5.method_5705(var1.partialTick);
         var7.pitch = var5.method_5695(var1.partialTick);
         var7.ground = var5.method_24828() || var5.method_31549().field_7479;
         var7.sprint = var5.method_5624();
         var7.crouch = var5.method_18276();
         var7.hurt = var5.field_6235 > var3.hurtTime;
         var3.hurtTime = var5.field_6235;
         var7.sway = var6.walkSway.get().floatValue();
         this.step(var3, var4, var7, var6);
         var4.update(var7, this.sounds);
         z.h var9 = var4.solve(var1.slim(), var1.size, var3.pose);
         Matrix4f var10 = SCRATCH_POSE.identity();
         dev.uwuclient.u.g.j var11 = var4.clip();
         boolean var12 = var11 != null && var11.sort == dev.uwuclient.u.g.j.o.DRAW;
         Matrix4f var13 = var1.arm(SCRATCH_ARM);
         if (var1.attack > 0.0F && !attacking(var11)) {
            var10.set(var13).mul(var1.armAtRest(SCRATCH_REST).invertAffine());
         } else if (!var12 && var1.equip > 0.0F) {
            var10.translation(0.0F, -0.6F * var1.equip, 0.0F);
         }

         var10.mul(B0.m214(var1.hand, 1, 1.0F, SCRATCH_PLACE).invertAffine());
         class_4587 var14 = var1.poses;
         var1.trailsWithSwing(false);
         var14.method_22903();
         var14.method_34425(SCRATCH_OUT.set(var10).mul(var9.arm));
         var1.drawArm(false);
         var14.method_22909();
         var1.trailsWithSwing(true);
         var14.method_22903();
         var14.method_34425(SCRATCH_OUT.set(var10).mul(var9.root));
         this.record(var3, var1.dt, var14.method_23760().method_23761());
         if (var1.side < 0) {
            var14.method_22905(1.0F, 1.0F, -1.0F);
         }

         this.drawKnife(var1, var4.out);
         var14.method_22909();
         if (var4.playing() && attacking(var4.clip()) && var3.count > 1) {
            var1.trail(new r.o(var3));
         }

         return true;
      } else {
         return false;
      }
   }

   private void step(r.g var1, dev.uwuclient.u.g.g var2, dev.uwuclient.u.g.g.o var3, e var4) {
      float var5 = var3.walk;
      if (var1.pending != null && var3.dt > 0.0F) {
         var1.waited = var1.waited + var3.dt;
         boolean var6 = !Float.isNaN(var1.lastWalked) && Math.floor(var5) != Math.floor(var1.lastWalked);
         if (var6 || var1.waited >= 0.5F) {
            var2.play(var1.pending, var4.speed.get().floatValue(), 0.16F);
            var1.pending = null;
         }
      }

      var1.lastWalked = var5;
   }

   private void record(r.g var1, float var2, Matrix4f var3) {
      var1.clock += var2;
      if (var2 <= 0.0F && var1.count > 0) {
         var1.frames[var1.head].set(var3);
      } else {
         var1.head = (var1.head + 1) % 48;
         var1.frames[var1.head].set(var3);
         var1.times[var1.head] = var1.clock;
         var1.count = Math.min(48, var1.count + 1);
      }
   }

   protected abstract boolean ready();

   protected abstract void drawKnife(x var1, float[] var2);

   @Override
   public boolean dev(class_1268 var1, String[] var2) {
      dev.uwuclient.u.g.r var3 = this.moves();
      if (var3 != null && var2.length >= 2 && var2[0].equals("clip")) {
         dev.uwuclient.u.g.j var4 = var3.clip(var2[1]);
         if (var4 == null) {
            return false;
         } else {
            r.g var5 = this.hands[var1.ordinal()];
            if (var4.sort != dev.uwuclient.u.g.j.o.DRAW && var2.length <= 2) {
               var5.motion().play(var4, 1.0F, 0.14F);
            } else {
               var5.motion().reset();
               var5.motion().play(var4, 1.0F, 0.0F);
            }

            if (var2.length > 2) {
               var5.motion().seek(Float.parseFloat(var2[2]));
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private final class g {
      dev.uwuclient.u.g.g motion;
      dev.uwuclient.u.g.j lastDraw;
      dev.uwuclient.u.g.j lastIdle;
      dev.uwuclient.u.g.j lastRare;
      dev.uwuclient.u.g.j lastWalk;
      dev.uwuclient.u.g.j pending;
      float waited;
      float lastWalked = Float.NaN;
      int inspect;
      int slashes;
      int hurtTime;
      final z.h pose = new z.h();
      final dev.uwuclient.u.g.g.o in = new dev.uwuclient.u.g.g.o();
      final float[] times = new float[48];
      final Matrix4f[] frames = new Matrix4f[48];
      int head;
      int count;
      float clock;

      dev.uwuclient.u.g.g motion() {
         if (this.motion == null) {
            this.motion = new dev.uwuclient.u.g.g(r.this.moves(), r.RANDOM);
         }

         return this.motion;
      }
   }

   private record o(r.g h) implements dev.uwuclient.f.k.w {
      @Override
      public void at(float var1, Matrix4f var2) {
         float var3 = this.h.clock - var1;
         int var4 = this.h.head;

         for (int var5 = 1; var5 < this.h.count; var5++) {
            int var6 = (var4 - 1 + 48) % 48;
            if (this.h.times[var6] <= var3) {
               float var7 = this.h.times[var4] - this.h.times[var6];
               float var8 = var7 > 1.0E-6F ? (var3 - this.h.times[var6]) / var7 : 1.0F;
               var2.set(this.h.frames[var6]).lerp(this.h.frames[var4], var8);
               return;
            }

            var4 = var6;
         }

         var2.set(this.h.frames[var4]);
      }

      @Override
      public boolean absolute() {
         return true;
      }
   }
}
