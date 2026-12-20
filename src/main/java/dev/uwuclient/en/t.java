package dev.uwuclient.en;


public final class t {
   private static final float DEG = (float) (Math.PI / 180.0);
   private static final float STEP = 0.004166667F;
   private static final float TAU = (float) (Math.PI * 2);
   private static final t.v TAKE_OFF = new t.v(2.3F, 36.0F, 16.0F, 20.0F, 2.0F, 0.32F, 0.9F, 14.0F, 0.12F, 0.44F);
   private static final t.v HOVER = new t.v(1.45F, 32.0F, 16.0F, 22.0F, 0.0F, 0.3F, 0.8F, 12.0F, 0.1F, 0.46F);
   private static final t.v CLIMB = new t.v(1.8F, 7.0F, 6.0F, 30.0F, 6.0F, 0.3F, 0.8F, 10.0F, 0.12F, 0.45F);
   private static final t.v LAZY = new t.v(1.05F, 16.0F, 24.0F, 10.0F, 14.0F, 0.12F, 0.5F, 6.0F, 0.05F, 0.5F);
   private static final t.v FLUTTER = new t.v(6.5F, 10.0F, 30.0F, 42.0F, 30.0F, 0.0F, 0.0F, 8.0F, 0.05F, 0.5F);
   private final t.p raise = new t.p(8.5F, 0.62F, 0.06981317F);
   private final t.p stroke = new t.p(7.5F, 0.72F, 0.06981317F);
   private final t.p twist = new t.p(8.0F, 0.8F, 0.0F);
   private final t.p fold = new t.p(8.8F, 0.86F, 1.0F);
   private final t.p sweep = new t.p(8.0F, 0.8F, 0.0F);
   private final t.p fan = new t.p(9.0F, 0.8F, 0.0F);
   private final t.p curl = new t.p(9.0F, 0.55F, 0.0F);
   private final t.p elbowBend = new t.p(8.0F, 0.8F, 0.0F);
   private final t.p wristBend = new t.p(8.0F, 0.8F, 0.0F);
   private final t.p billow = new t.p(10.0F, 0.5F, 0.0F);
   private final t.p turn = new t.p(6.0F, 0.6F, 0.0F);
   private final t.p lagRaise = new t.p(22.0F, 0.9F, 0.0F);
   private final t.p lagStroke = new t.p(22.0F, 0.9F, 0.0F);
   private float time;
   private float breath;
   private float still;
   private float airTime;
   private float nextShake = 9.0F;
   private float nextStretch = 28.0F;
   private float nextLazy = 10.0F;
   private float shake;
   private float stretch;
   private float phase = 0.75F;
   private float amp;
   private float beatsLeft;
   private t.v beat;
   private boolean wasGround = true;
   private boolean wasHurt;
   private boolean settled;
   private float lastSpeed;
   private float lastRaise;
   private float lastStroke;
   private t.b action;
   private float actionLeft;
   private long lastNanos;
   private n held;
   private float frozen = -1.0F;
   private int seed = 1;
   final n left = new n();
   final n right = new n();

   public float time() {
      return this.frozen >= 0.0F ? this.frozen : this.time;
   }

   public void act(t.b var1, float var2) {
      this.action = var1;
      this.actionLeft = var2;
      if (var1 == t.b.FLAP) {
         this.beat(TAKE_OFF, Math.max(1, Math.round(var2 * TAKE_OFF.hz)));
      }
   }

   void hold(n var1) {
      this.held = var1;
   }

   void freeze(float var1) {
      this.frozen = var1;
   }

   boolean advance(t.u var1) {
      long var2 = System.nanoTime();
      float var4 = this.lastNanos == 0L ? 0.016666668F : (float)(var2 - this.lastNanos) / 1.0E9F;
      if (this.lastNanos != 0L && var4 < 5.0E-4F) {
         return false;
      } else {
         this.lastNanos = var2;
         var1.dt = var4;
         this.update(var1);
         return true;
      }
   }

   void update(t.u var1) {
      boolean var2 = !this.settled || var1.dt > 0.5F;
      float var3 = Math.min(var1.dt, 0.1F);
      this.settled = true;
      this.time += var3;
      boolean var4 = var1.kind == f.b.BUTTERFLY;
      boolean var5 = var1.kind == f.b.MEMBRANE;
      boolean var6 = !var1.ground && !var1.elytra && !var1.water && !var1.flying && !var1.seated;
      if (var6) {
         if (this.wasGround && var1.vy > 0.2F && var1.flapOnJump) {
            this.beat(var4 ? FLUTTER : TAKE_OFF, var4 ? 6 : 2);
            this.phase = 0.72F;
         }

         this.airTime += var3;
      } else {
         if (!this.wasGround && var1.ground && this.airTime > 0.35F) {
            this.raise.speed += 2.6F;
            this.fold.speed--;
            this.shake = Math.max(this.shake, 0.55F);
         }

         this.airTime = 0.0F;
      }

      this.wasGround = var1.ground;
      if (var1.hurt && !this.wasHurt) {
         this.fold.speed += 3.2F;
         this.raise.speed--;
         this.shake = Math.max(this.shake, 0.7F);
      }

      this.wasHurt = var1.hurt;
      boolean var7 = var1.ground && var1.speed < 0.02F && !var1.crouch && !var1.seated && !var1.water;
      this.still = var7 ? this.still + var3 : 0.0F;
      if (var7 && this.still > 2.0F) {
         this.nextShake -= var3;
         this.nextStretch -= var3;
         this.nextLazy -= var3;
         if (this.nextShake <= 0.0F) {
            this.shake = 1.0F;
            this.raise.speed += 0.9F;
            this.fold.speed -= 0.6F;
            this.nextShake = 7.0F + 8.0F * this.rand();
         }

         if (this.nextStretch <= 0.0F && !var1.restOpen) {
            this.stretch = 1.0F;
            this.nextStretch = 26.0F + 18.0F * this.rand();
         }

         if (this.nextLazy <= 0.0F && var1.restOpen) {
            this.beat(var4 ? FLUTTER : LAZY, var4 ? 4 : 1);
            this.phase = 0.6F;
            this.nextLazy = 7.0F + 8.0F * this.rand();
         }
      }

      this.shake = Math.max(0.0F, this.shake - var3 * 1.25F);
      this.stretch = Math.max(0.0F, this.stretch - var3 / 2.2F);
      float var10 = 0.0F;
      float var12 = 0.0F;
      float var13 = 0.0F;
      float var14 = 0.0F;
      float var15 = 0.0F;
      float var16 = 0.0F;
      boolean var17 = var1.restOpen;
      t.b var18 = this.actionLeft > 0.0F ? this.action : null;
      this.actionLeft -= var3;
      if (var18 == t.b.SPREAD) {
         var17 = true;
      }

      float var8;
      float var9;
      float var11;
      if (!var1.elytra && var18 != t.b.GLIDE) {
         if (var1.flying) {
            var8 = 0.2443461F;
            var9 = (2.0F + Math.min(20.0F, var1.speed * 30.0F)) * (float) (Math.PI / 180.0);
            var11 = 0.08F;
            var13 = 0.3F;
            if (this.beat == null || this.beatsLeft < 1.0F) {
               this.beat(var4 ? FLUTTER : HOVER, 3);
            }
         } else if (var6 && this.airTime > 0.22F) {
            float var40 = smooth(0.5F, 1.4F, -var1.vy);
            var8 = lerp(20.0F, 46.0F, var40) * (float) (Math.PI / 180.0);
            var9 = lerp(10.0F, 26.0F, var40) * (float) (Math.PI / 180.0);
            var10 = lerp(0.0F, 8.0F, var40) * (float) (Math.PI / 180.0);
            var11 = lerp(0.1F, 0.04F, var40);
            var13 = lerp(0.4F, 0.8F, var40);
            var14 = lerp(0.05F, 0.14F, var40);
            var16 = -0.13962634F;
         } else if (var1.water || var1.seated) {
            var8 = 0.0F;
            var9 = 0.10471976F;
            var11 = 1.0F;
         } else if (var1.crouch) {
            var8 = -0.05235988F;
            var9 = 0.034906585F;
            var10 = -0.08726646F;
            var11 = 1.0F;
         } else if (var17 && var18 != t.b.FOLD) {
            float var39 = Math.min(1.0F, var1.speed * 6.0F);
            var8 = lerp(24.0F, 12.0F, var39) * (float) (Math.PI / 180.0);
            var9 = lerp(14.0F, 22.0F, var39) * (float) (Math.PI / 180.0);
            var11 = lerp(0.06F, 0.38F, var39);
            var12 = 0.034906585F;
            var13 = lerp(0.25F, 0.0F, var39);
            var14 = 0.02F;
            var15 = 0.10471976F;
            var16 = (float) (-Math.PI / 18);
         } else {
            var8 = (var1.sprint ? -2 : -6) * (float) (Math.PI / 180.0);
            var9 = (var1.sprint ? 9 : 4) * (float) (Math.PI / 180.0);
            var10 = -0.06981317F;
            var11 = 1.0F;
            var13 = -0.2F;
         }
      } else {
         float var19 = var1.elytra ? smooth(35.0F, 70.0F, var1.pitch) : 0.0F;
         var8 = lerp(6.0F, -14.0F, var19) * (float) (Math.PI / 180.0);
         var9 = lerp(7.0F, 12.0F, var19) * (float) (Math.PI / 180.0);
         var10 = -0.13962634F;
         var11 = lerp(0.04F, 0.55F, var19);
         var13 = 0.35F * (1.0F - var19);
         var14 = 0.08F;
         var16 = -0.10471976F;
         if (var1.elytra) {
            float var20 = Math.max(0.0F, var1.vy) * 8.0F + Math.max(0.0F, var1.speed - this.lastSpeed) * 25.0F;
            if (var20 > 0.12F && (this.beat == null || this.beatsLeft < 1.0F)) {
               this.beat(var4 ? FLUTTER : CLIMB, 2);
            }
         }
      }

      if (var4 && !var1.elytra && !var1.flying && !var6) {
         float var41 = 0.5F + 0.5F * (float)Math.sin(this.time * 0.5F);
         if (var17) {
            var8 = lerp(28.0F, 36.0F, var41) * (float) (Math.PI / 180.0);
            var9 = lerp(16.0F, 34.0F, var41) * (float) (Math.PI / 180.0);
         } else {
            var8 = lerp(62.0F, 48.0F, var41) * (float) (Math.PI / 180.0);
            var9 = lerp(72.0F, 52.0F, var41) * (float) (Math.PI / 180.0);
         }

         var11 = 0.0F;
      }

      if (this.stretch > 0.0F && !var4) {
         float var42 = (float)Math.sin(Math.PI * Math.min(1.0F, (1.0F - this.stretch) * 1.15F));
         var11 = lerp(var11, 0.3F, var42);
         var8 += 0.38397244F * var42;
         var9 += (float) (Math.PI / 18) * var42;
         var13 += 0.6F * var42;
      }

      this.breath += var3 * 0.23F;
      float var43 = (float)Math.sin(this.breath * (float) (Math.PI * 2));
      var8 += (var17 ? 2.4F : 1.1F) * (float) (Math.PI / 180.0) * var43;
      var11 -= (var17 ? 0.02F : 0.012F) * (var43 + 1.0F);
      if (var1.ground && var1.walkSpeed > 0.05F) {
         float var44 = (float)Math.sin(var1.walk * 0.6662F * 2.0F) * Math.min(1.0F, var1.walkSpeed);
         var8 += 0.038397245F * var44;
         var9 += 0.02617994F * var44;
      }

      t.v var45 = this.beat;
      float var21 = var45 != null && this.beatsLeft > 0.0F ? 1.0F : 0.0F;
      this.amp = this.amp + (var21 - this.amp) * Math.min(1.0F, var3 * (var21 > this.amp ? 9.0F : 3.5F));
      if (var45 != null && !var4) {
         var11 = lerp(var11, 0.05F, Math.max(var21, this.amp));
      }

      float var22 = clamp(var1.yawRate * 0.06F, -0.38F, 0.38F);
      if (var2) {
         this.raise.value = var8;
         this.stroke.value = var9;
         this.twist.value = var10;
         this.fold.value = clamp01(var11);
      }

      for (float var23 = 0.0F; var23 < var3; var23 += 0.004166667F) {
         float var24 = Math.min(0.004166667F, var3 - var23);
         this.raise.step(var8, var24);
         this.stroke.step(var9, var24);
         this.twist.step(var10, var24);
         this.fold.step(clamp01(var11), var24);
         this.sweep.step(var12, var24);
         this.fan.step(var13, var24);
         this.curl.step(var14, var24);
         this.elbowBend.step(var15, var24);
         this.wristBend.step(var16, var24);
         this.turn.step(var22, var24);
      }

      float var46 = 0.0F;
      float var48 = 0.0F;
      float var25 = 0.0F;
      float var26 = 0.0F;
      float var27 = 0.0F;
      float var28 = 0.0F;
      if (var45 != null && this.amp > 0.002F) {
         this.phase = this.phase + var3 * var45.hz;
         if (this.phase >= 1.0F) {
            this.phase--;
            this.beatsLeft--;
         }

         boolean var31 = this.phase < var45.down;
         float var29;
         float var30;
         if (var31) {
            var30 = this.phase / var45.down;
            var29 = (float)Math.cos(Math.PI * var30);
         } else {
            var30 = (this.phase - var45.down) / (1.0F - var45.down);
            var29 = -((float)Math.cos(Math.PI * var30));
         }

         float var32 = (float)Math.sin(Math.PI * var30);
         float var33 = this.amp;
         var46 = var33 * (var45.raise * var29 + var45.raiseAt) * (float) (Math.PI / 180.0);
         var48 = var33 * (var45.stroke * (0.8F * var29 + (var31 ? -0.4F : 0.4F) * var32) + var45.strokeAt) * (float) (Math.PI / 180.0);
         var25 = var31 ? 0.0F : var33 * var45.fold * var32;
         var26 = var33 * (var31 ? -0.3F * var32 : var45.fan * var32);
         var27 = var33 * var45.twist * (var31 ? var32 : -var32) * (float) (Math.PI / 180.0);
         var28 = var33 * var45.curl * (var31 ? var32 : -0.5F * var32);
         var46 -= var33 * this.raise.value * 0.6F;
         var48 -= var33 * this.stroke.value * 0.6F;
      } else if (this.amp <= 0.002F) {
         this.beat = null;
         this.phase = 0.72F;
      }

      float var50 = this.shake > 0.0F ? (float)Math.sin(Math.PI * this.shake) : 0.0F;
      float var51 = this.raise.value + var46;
      float var52 = this.stroke.value + var48;
      if (!var2 && var3 > 0.0F) {
         float var53 = (var51 - this.lastRaise) / var3;
         float var55 = (var52 - this.lastStroke) / var3;

         for (float var34 = 0.0F; var34 < var3; var34 += 0.004166667F) {
            float var35 = Math.min(0.004166667F, var3 - var34);
            this.lagRaise.step(clamp(var53 * 0.035F, -0.45F, 0.45F), var35);
            this.lagStroke.step(clamp(-var55 * 0.03F, -0.4F, 0.4F), var35);
            this.billow.step(clamp(-var55 * 0.06F, -0.8F, 0.8F) + (var1.elytra ? 0.25F : 0.0F), var35);
         }
      }

      this.lastRaise = var51;
      this.lastStroke = var52;
      this.lastSpeed = var1.speed;

      for (int var54 = 0; var54 < 2; var54++) {
         n var56 = var54 == 0 ? this.left : this.right;
         float var57 = var54 == 0 ? 1.0F : -1.0F;
         float var58 = (float)Math.sin(this.time * 0.37F + var54 * 2.1F) * 0.9F * (float) (Math.PI / 180.0);
         var56.raise = var51 + var58;
         var56.stroke = var52 + var57 * this.turn.value + var58 * 0.6F;
         var56.twist = this.twist.value + var27;
         var56.fold = clamp01(this.fold.value + var25 - var50 * 0.08F);
         var56.sweep = this.sweep.value;
         var56.fan = this.fan.value + var26 + var50 * 0.3F;
         var56.curl = this.curl.value + var28;
         var56.elbowBend = this.elbowBend.value;
         var56.wristBend = this.wristBend.value;
         var56.lagRaise = this.lagRaise.value;
         var56.lagStroke = this.lagStroke.value;
         var56.ruffle = var50 * (var54 == 0 ? 1.0F : 0.9F);
         var56.flutter = !var1.elytra && !var6 ? (var1.flying ? 0.3F : 0.0F) : Math.min(1.0F, 0.4F + var1.speed * 0.8F + Math.max(0.0F, -var1.vy));
         var56.billow = var5 ? this.billow.value : (var4 ? this.billow.value * 0.4F : 0.0F);
         var56.clock = this.time + var54 * 0.37F;
         if (this.held != null) {
            float var36 = var56.clock;
            var56.set(this.held);
            var56.clock = var36;
         }

         if (this.frozen >= 0.0F) {
            var56.clock = this.frozen + var54 * 0.37F;
         }
      }
   }

   private void beat(t.v var1, int var2) {
      if (this.beat != var1 || this.amp < 0.05F) {
         this.phase = 0.72F;
      }

      this.beat = var1;
      this.beatsLeft = Math.max(this.beatsLeft, (float)var2);
   }

   private float rand() {
      this.seed = this.seed * 1103515245 + 12345;
      return (this.seed >>> 8 & 65535) / 65535.0F;
   }

   private static float smooth(float var0, float var1, float var2) {
      float var3 = clamp01((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private static float clamp(float var0, float var1, float var2) {
      return var0 < var1 ? var1 : Math.min(var0, var2);
   }

   private static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   private static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static enum b {
      SPREAD,
      FLAP,
      GLIDE,
      FOLD;
   }

   private static final class p {
      final float omega;
      final float zeta;
      float value;
      float speed;

      p(float var1, float var2, float var3) {
         this.omega = var1;
         this.zeta = var2;
         this.value = var3;
      }

      void step(float var1, float var2) {
         float var3 = this.omega * this.omega * (var1 - this.value) - 2.0F * this.zeta * this.omega * this.speed;
         this.speed += var3 * var2;
         this.value = this.value + this.speed * var2;
      }
   }

   static final class u {
      float dt;
      boolean ground = true;
      boolean elytra;
      boolean water;
      boolean flying;
      boolean crouch;
      boolean seated;
      boolean hurt;
      boolean sprint;
      float speed;
      float vy;
      float yawRate;
      float pitch;
      float walk;
      float walkSpeed;
      boolean restOpen;
      boolean flapOnJump = true;
      f.b kind = f.b.FEATHERS;
   }

   private record v(float hz, float raise, float raiseAt, float stroke, float strokeAt, float fold, float fan, float twist, float curl, float down) {
   }
}
