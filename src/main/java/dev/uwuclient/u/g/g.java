package dev.uwuclient.u.g;

import java.util.Arrays;
import java.util.random.RandomGenerator;
import org.joml.Vector3f;

public final class g {
   private static final int N = 18;
   private static final float WALK = 4.3F;
   private final r moves;
   private final float[] rest;
   private j clip;
   private float time;
   private float rate = 1.0F;
   private boolean fresh;
   private final float[] base = new float[18];
   private final float[] pose = new float[18];
   private final float[] velocity = new float[18];
   private final float[] off = new float[18];
   private final float[] offV = new float[18];
   private final float[] start = new float[18];
   private final float[] startV = new float[18];
   private float omega = 30.0F;
   public final float[] out = new float[18];
   private float clock;
   private float walking;
   private float sprinting;
   private float crouching;
   private float lookX;
   private float lookXv;
   private float lookY;
   private float lookYv;
   private float bump;
   private float bumpV;
   private float flinch;
   private float flinchV;
   private float falling;
   private float lastYaw = Float.NaN;
   private float lastPitch;
   private boolean wasGround = true;
   private final Vector3f elbow = new Vector3f();
   private final Vector3f elbowV = new Vector3f();
   private final float[] released = new float[18];
   private final float[] caught = new float[18];
   private j.q flying;
   private final float[] letGo = new float[18];
   private final float[] springOut = new float[2];
   private final RandomGenerator random;

   public g(r var1, RandomGenerator var2) {
      this.moves = var1;
      this.rest = var1.rig.rest();
      this.random = var2;
      this.reset();
   }

   public r moves() {
      return this.moves;
   }

   public void reset() {
      this.clip = null;
      this.time = 0.0F;
      System.arraycopy(this.rest, 0, this.base, 0, 18);
      System.arraycopy(this.rest, 0, this.pose, 0, 18);
      System.arraycopy(this.rest, 0, this.out, 0, 18);
      Arrays.fill(this.velocity, 0.0F);
      Arrays.fill(this.off, 0.0F);
      Arrays.fill(this.offV, 0.0F);
      this.lookX = this.lookXv = this.lookY = this.lookYv = this.bump = this.bumpV = this.flinch = this.flinchV = 0.0F;
      this.lastYaw = Float.NaN;
      this.elbow.zero();
      this.elbowV.zero();
      this.flying = null;
   }

   public z.h solve(boolean var1, float var2, z.h var3) {
      z var4 = this.moves.rig;
      j.q var5 = this.clip == null ? null : this.clip.flight(this.time);
      if (var5 == null) {
         this.flying = null;
         return var4.solve(this.out, var1, var2, var3, this.elbow, null, 0.0F, null, null);
      } else {
         if (var5 != this.flying) {
            this.flying = var5;

            for (int var6 = 0; var6 < 18; var6++) {
               this.letGo[var6] = this.out[var6] - this.base[var6];
            }
         }

         float var10 = var5.progress(this.time);
         float var7 = smooth((var10 - 0.55F) / 0.45F);
         this.clip.sample(var5.from(), this.released);
         this.clip.sample(var5.to(), this.caught);

         for (int var8 = 0; var8 < 18; var8++) {
            float var9 = this.out[var8] - this.base[var8];
            this.released[var8] = this.released[var8] + this.letGo[var8];
            this.caught[var8] = this.caught[var8] + (this.letGo[var8] + (var9 - this.letGo[var8]) * var7);
         }

         return var4.solve(this.out, var1, var2, var3, this.elbow, var5, var10, this.released, this.caught);
      }
   }

   private static float smooth(float var0) {
      var0 = Math.clamp(var0, 0.0F, 1.0F);
      return var0 * var0 * (3.0F - 2.0F * var0);
   }

   public void play(j var1, float var2, float var3) {
      var1.sample(0.0F, this.start);
      var1.sample(0.004166667F, this.startV);

      for (int var4 = 0; var4 < 18; var4++) {
         this.startV[var4] = (this.startV[var4] - this.start[var4]) * 240.0F;
      }

      if (var3 <= 0.0F) {
         System.arraycopy(this.start, 0, this.pose, 0, 18);
         System.arraycopy(this.startV, 0, this.velocity, 0, 18);
         Arrays.fill(this.off, 0.0F);
         Arrays.fill(this.offV, 0.0F);
      } else {
         this.retarget(var3);
      }

      this.clip = var1;
      this.time = 0.0F;
      this.rate = var2;
      this.fresh = true;
   }

   public void stop(float var1) {
      System.arraycopy(this.rest, 0, this.start, 0, 18);
      Arrays.fill(this.startV, 0.0F);
      this.retarget(var1);
      this.clip = null;
   }

   private void retarget(float var1) {
      for (int var2 = 0; var2 < 18; var2++) {
         if (d.stepped(var2)) {
            this.off[var2] = this.offV[var2] = 0.0F;
         } else {
            float var3 = this.pose[var2] - this.start[var2];
            this.off[var2] = d.turn(var2) ? d.nearest(var3) : var3;
            this.offV[var2] = this.velocity[var2] - this.startV[var2];
         }
      }

      this.omega = 4.74F / Math.max(0.02F, var1);
   }

   public void seek(float var1) {
      if (this.clip != null) {
         this.time = Math.clamp(var1, 0.0F, this.clip.length - 0.001F);
         this.clip.sample(this.time, this.pose);
         Arrays.fill(this.off, 0.0F);
         Arrays.fill(this.offV, 0.0F);
         Arrays.fill(this.velocity, 0.0F);
         this.fresh = false;
      }
   }

   public j clip() {
      return this.clip;
   }

   public float time() {
      return this.time;
   }

   public boolean playing() {
      return this.clip != null;
   }

   public void update(g.o var1, g.a var2) {
      float var3 = Math.max(0.0F, var1.dt);
      if (this.clip != null) {
         float var4 = this.time;
         this.time = this.time + var3 * this.rate;

         for (j.k var6 : this.clip.sounds) {
            if ((var6.time() > var4 || this.fresh && var6.time() <= 0.0F) && var6.time() <= this.time && var2 != null) {
               var2.play(var6.name(), var6.volume(), var6.pitch());
            }
         }

         this.fresh = false;
         if (this.time >= this.clip.length) {
            this.stop(0.22F);
         }
      }

      if (this.clip != null) {
         this.clip.sample(this.time, this.base);
      } else {
         System.arraycopy(this.rest, 0, this.base, 0, 18);
      }

      float var9 = (float)Math.exp(-this.omega * var3);

      for (int var10 = 0; var10 < 18; var10++) {
         if (var3 > 0.0F) {
            float var11 = this.off[var10];
            float var7 = this.offV[var10];
            float var8 = var7 + this.omega * var11;
            this.off[var10] = (var11 + var8 * var3) * var9;
            this.offV[var10] = (var7 - this.omega * var8 * var3) * var9;
         }

         float var12 = this.base[var10] + this.off[var10];
         if (var3 > 0.0F) {
            float var13 = var12 - this.pose[var10];
            this.velocity[var10] = (d.turn(var10) ? d.nearest(var13) : var13) / var3;
         }

         this.pose[var10] = var12;
         this.out[var10] = var12;
      }

      this.life(var1, var3);
      this.follow(var3);
   }

   private void follow(float var1) {
      z var2 = this.moves.rig;
      if (!(var1 <= 0.0F) && var2.elbow.lengthSquared() != 0.0F) {
         float var3 = this.spring(this.elbow.x, this.elbowV.x, var2.elbow.x * this.out[0], var2.elbowHz, var2.elbowZeta, var1);
         float var4 = this.springOut[1];
         float var5 = this.spring(this.elbow.y, this.elbowV.y, var2.elbow.y * this.out[1], var2.elbowHz, var2.elbowZeta, var1);
         float var6 = this.springOut[1];
         float var7 = this.spring(this.elbow.z, this.elbowV.z, var2.elbow.z * this.out[2], var2.elbowHz, var2.elbowZeta, var1);
         float var8 = this.springOut[1];
         this.elbow.set(var3, var5, var7);
         this.elbowV.set(var4, var6, var8);
      }
   }

   private void life(g.o var1, float var2) {
      float[] var3 = this.out;
      this.clock += var2;
      boolean var4 = this.clip != null && this.clip.sort.ordinal() >= j.o.SLASH.ordinal();
      float var5 = var4 ? 0.35F : 1.0F;
      float var6 = this.clip != null && this.clip.sort == j.o.WALK ? 0.5F : 1.0F;
      float var7 = Math.max(0.0F, var1.sway);
      double var8 = this.clock * 2.0F * Math.PI * 0.22;
      var3[1] += 0.0035F * (float)Math.sin(var8);
      var3[4] += 0.9F * (float)Math.sin(var8 - 0.8);
      var3[3] += 0.7F * (float)Math.sin(this.clock * 2.0F * Math.PI * 0.09 + 1.3);
      var3[5] += 0.5F * (float)Math.sin(this.clock * 2.0F * Math.PI * 0.13 + 0.4);
      float var10 = var1.ground ? Math.min(1.5F, var1.speed / 4.3F) : 0.0F;
      this.walking = approach(this.walking, var10, 7.0F, var2);
      this.sprinting = approach(this.sprinting, var1.sprint && var10 > 0.5F ? 1.0F : 0.0F, 5.0F, var2);
      this.crouching = approach(this.crouching, var1.crouch ? 1.0F : 0.0F, 9.0F, var2);
      float var11 = this.walking * var7 * var5 * (1.0F + 0.35F * this.sprinting);
      if (var11 > 1.0E-4F) {
         double var12 = var1.walk * Math.PI;
         float var14 = (float)(-Math.sin(var12));
         var3[0] += var11 * 0.042F * var14;
         var3[1] += var11 * (0.014F - 0.03F * (float)Math.abs(Math.cos(var12)));
         var3[2] += var11 * 0.009F * (float)Math.cos(2.0 * var12);
         var3[3] += var11 * var6 * 8.0F * var14;
         var3[5] += var11 * var6 * 10.0F * (float)(-Math.sin(var12 - 0.9));
         var3[4] += var11 * var6 * 3.5F * ((float)Math.abs(Math.cos(var12 - 0.4)) - 0.5F);
      }

      float var18 = this.sprinting * var7;
      var3[1] -= 0.03F * var18;
      var3[0] += 0.015F * var18;
      var3[4] -= 10.0F * var18;
      var3[3] += 6.0F * var18;
      float var13 = this.crouching;
      var3[1] -= 0.018F * var13;
      var3[2] += 0.02F * var13;
      if (!Float.isNaN(this.lastYaw) && var2 > 0.0F) {
         float var19 = this.lastYaw - var1.yaw;
         var19 -= 360.0F * Math.round(var19 / 360.0F);
         float var15 = var1.pitch - this.lastPitch;
         float var16 = Math.clamp(var19 / var2 * 1.0E-4F, -0.04F, 0.04F) * var7;
         float var17 = Math.clamp(var15 / var2 * 8.0E-5F, -0.03F, 0.03F) * var7;
         this.lookX = this.spring(this.lookX, this.lookXv, var16, 11.0F, 0.42F, var2);
         this.lookXv = this.springOut[1];
         this.lookY = this.spring(this.lookY, this.lookYv, var17, 11.0F, 0.42F, var2);
         this.lookYv = this.springOut[1];
      }

      this.lastYaw = var1.yaw;
      this.lastPitch = var1.pitch;
      float var21 = this.lookX * (var4 ? 0.5F : 1.0F);
      float var22 = this.lookY * (var4 ? 0.5F : 1.0F);
      var3[0] += var21;
      var3[1] += var22;
      var3[3] += var21 * 140.0F;
      var3[5] -= var21 * 60.0F;
      var3[4] += var22 * 120.0F;
      if (!var1.ground) {
         this.falling = Math.max(this.falling, -var1.vy);
      }

      if (this.wasGround && !var1.ground && var1.vy > 0.5F) {
         this.bumpV -= 0.22F * var7;
      }

      if (!this.wasGround && var1.ground) {
         this.bumpV = this.bumpV - Math.clamp(this.falling * 0.03F, 0.05F, 0.45F) * var7;
         this.falling = 0.0F;
      }

      this.wasGround = var1.ground;
      if (var1.hurt) {
         this.flinchV = this.flinchV + (this.random.nextBoolean() ? 1 : -1) * 0.25F;
         this.bumpV -= 0.12F;
      }

      this.bump = this.spring(this.bump, this.bumpV, 0.0F, 13.0F, 0.5F, var2);
      this.bumpV = this.springOut[1];
      this.flinch = this.spring(this.flinch, this.flinchV, 0.0F, 10.0F, 0.45F, var2);
      this.flinchV = this.springOut[1];
      var3[1] += this.bump;
      var3[4] -= this.bump * 70.0F;
      var3[0] += this.flinch;
      var3[3] += this.flinch * 120.0F;
   }

   private static float approach(float var0, float var1, float var2, float var3) {
      return var0 + (var1 - var0) * (1.0F - (float)Math.exp(-var2 * var3));
   }

   private float spring(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = (float)((Math.PI * 2) * var4);
      int var8 = Math.max(1, (int)Math.ceil(var6 / 0.004F));
      float var9 = var6 / var8;

      for (int var10 = 0; var10 < var8; var10++) {
         float var11 = var7 * var7 * (var3 - var1) - 2.0F * var5 * var7 * var2;
         var2 += var11 * var9;
         var1 += var2 * var9;
      }

      this.springOut[0] = var1;
      this.springOut[1] = var2;
      return var1;
   }

   public interface a {
      void play(String var1, float var2, float var3);
   }

   public static final class o {
      public float dt;
      public float speed;
      public float vy;
      public float walk;
      public float yaw;
      public float pitch;
      public boolean ground = true;
      public boolean sprint;
      public boolean crouch;
      public boolean hurt;
      public float sway = 1.0F;
      public float rate = 1.0F;
   }
}
