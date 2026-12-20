package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qs.t;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector3f;

public final class p {
   public float yaw;
   public float groundPitch;
   public float groundRoll;
   public float bodyPitch;
   public float bodyRoll;
   public float heave;
   public float lean;
   public float wheelie;
   public float steer;
   public float wheelAngle;
   public float crank;
   public float swing;
   public float trainer;
   public final float[] spin = new float[4];
   public final float[] travel = new float[4];
   public float needleSpeed;
   public float needleRpm;
   public final Matrix4f[] parts = o.newParts();
   public final Matrix4f chassis = new Matrix4f();
   public final Matrix4f body = new Matrix4f();
   private final Matrix4f scratch = new Matrix4f();
   private final Matrix4f pivotMat = new Matrix4f();
   private final Matrix4f swingMat = new Matrix4f();
   private final Vector3f point = new Vector3f();
   private final Vector3f zero = new Vector3f();

   public void compute(Matrix4fc var1, t.r var2) {
      this.chassis.set(var1).rotateY((float)Math.toRadians(-this.yaw));
      this.chassis.rotateX(-this.groundPitch).rotateZ(this.groundRoll);
      if (var2.bike() && this.lean != 0.0F) {
         this.chassis.rotateZ(-this.lean);
      }

      if (this.wheelie != 0.0F) {
         float var3 = var2.wheels()[2].center().z;
         float var4 = 0.0F;
         this.chassis.translate(0.0F, var4, var3).rotateX(-this.wheelie).translate(0.0F, -var4, -var3);
      }

      this.body
         .set(this.chassis)
         .translate(0.0F, this.heave, 0.0F)
         .translate(0.0F, 0.45F, 0.0F)
         .rotateX(this.bodyPitch)
         .rotateZ(this.bodyRoll)
         .translate(0.0F, -0.45F, 0.0F);

      for (Matrix4f var6 : this.parts) {
         var6.set(this.body);
      }

      t.o var9 = var2.steer();
      t.o var11 = var2.fork();
      t.o var12 = var2.swing();
      if (var2.bike()) {
         Matrix4f var13 = this.rotateAbout(this.pivotMat.set(this.body), var11 != null ? var11 : var9, this.wheelAngle * (var11 != null ? var11.ratio() : 1.0F));
         if (var11 != null) {
            this.parts[10].set(var13).translate(var11.axis().x * -this.travel[0], var11.axis().y * -this.travel[0], var11.axis().z * -this.travel[0]);
         }

         if (var9 != null) {
            this.rotateAbout(this.parts[9].set(this.body), var9, this.wheelAngle * var9.ratio());
         }

         this.wheel(var13, var2, 0, 0.0F, true, var11);
         Matrix4f var7 = this.swingMat.set(this.body);
         if (var12 != null) {
            this.rotateAbout(var7, var12, this.swing);
            this.parts[11].set(var7);
         }

         this.wheel(var7, var2, 2, 0.0F, false, null);
         this.hubs(var13, var7);
      } else {
         if (var9 != null) {
            this.rotateAbout(this.parts[9].set(this.body), var9, this.steer * var9.ratio());
         }

         for (int var14 = 0; var14 < 4; var14++) {
            this.wheel(this.chassis, var2, var14, var14 < 2 ? this.wheelAngle : 0.0F, false, null);
         }
      }

      if (var2.kind() == t.j.BICYCLE && var2.swing() != null) {
         this.rotateAbout(this.parts[15].set(this.body), var2.swing(), this.spin[2] * var2.swing().ratio());
      }

      t.o var15 = var2.crank();
      if (var15 != null) {
         this.rotateAbout(this.parts[12].set(this.body), var15, this.crank);
         this.pedal(13, var15, var2, 0.0F);
         this.pedal(14, var15, var2, (float) Math.PI);
      }
   }

   private void hubs(Matrix4f var1, Matrix4f var2) {
      this.parts[5].set(var1);
      this.parts[7].set(var2);
   }

   private void pedal(int var1, t.o var2, t.r var3, float var4) {
      Matrix4f var5 = this.parts[var1].set(this.body);
      Vector3f var6 = var3.grip() != null ? var3.grip() : this.zero;
      float var7 = this.crank;
      float var8 = var1 == 13 ? var6.y : -var6.y;
      float var9 = var1 == 13 ? var6.z : -var6.z;
      float var10 = (float)Math.cos(var7);
      float var11 = (float)Math.sin(var7);
      float var12 = var8 * var10 - var9 * var11 - var8;
      float var13 = var8 * var11 + var9 * var10 - var9;
      var5.translate(0.0F, var12, var13);
   }

   private void wheel(Matrix4f var1, t.r var2, int var3, float var4, boolean var5, t.o var6) {
      t.a var7 = var2.wheels()[var3];
      if (var7 != null) {
         Vector3f var8 = var7.center();
         Matrix4f var9 = this.parts[1 + var3];
         Matrix4f var10 = this.parts[5 + var3];
         if (var6 != null) {
            var9.set(var1)
               .translate(var6.axis().x * -this.travel[var3], var6.axis().y * -this.travel[var3], var6.axis().z * -this.travel[var3])
               .translate(var8.x, var8.y, var8.z)
               .rotate(this.spin[var3], var7.axle().x, var7.axle().y, var7.axle().z)
               .translate(-var8.x, -var8.y, -var8.z);
            var10.set(var1).translate(var6.axis().x * -this.travel[var3], var6.axis().y * -this.travel[var3], var6.axis().z * -this.travel[var3]);
         } else {
            var9.set(var1).translate(var8.x, var8.y + this.travel[var3], var8.z);
            if (var4 != 0.0F) {
               var9.rotateY(var4);
            }

            var10.set(var9);
            var9.rotate(this.spin[var3], var7.axle().x, var7.axle().y, var7.axle().z);
            var9.translate(-var8.x, -var8.y, -var8.z);
            var10.translate(-var8.x, -var8.y, -var8.z);
         }
      }
   }

   private Matrix4f rotateAbout(Matrix4f var1, t.o var2, float var3) {
      Vector3f var4 = var2.pivot();
      Vector3f var5 = var2.axis();
      return var1.translate(var4.x, var4.y, var4.z).rotate(var3, var5.x, var5.y, var5.z).translate(-var4.x, -var4.y, -var4.z);
   }

   public Vector3f bodyPoint(float var1, float var2, float var3, Vector3f var4) {
      return this.body.transformPosition(var1, var2, var3, var4);
   }
}
