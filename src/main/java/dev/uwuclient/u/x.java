package dev.uwuclient.u;

import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_1007;
import net.minecraft.class_11659;
import net.minecraft.class_1268;
import net.minecraft.class_1664;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_7833;
import net.minecraft.class_7920;
import net.minecraft.class_898;
import org.joml.Matrix4f;

public final class x {
   public final class_742 player;
   public final class_1268 hand;
   public final int side;
   public final float attack;
   public final float equip;
   public final float dt;
   public final float partialTick;
   public final class_4587 poses;
   public final class_11659 collector;
   public final int light;
   public final String camo;
   public final float size;
   public final boolean otherHandFree;
   public final boolean foil;
   private final class_898 dispatcher;
   private final Matrix4f root;
   private final float holdWeight;
   private final float otherHoldWeight;
   static float holdX = 0.0F;
   static float holdY = 0.18F;
   static float holdZ = -0.04F;
   static float holdPitch = 6.0F;
   static float holdYaw = -25.0F;
   static float holdRoll = -18.0F;
   static float holdSize = 0.88F;
   private static final float PIVOT_X = 0.56F;
   private static final float PIVOT_Y = -0.52F;
   private static final float PIVOT_Z = -0.72F;
   private static final float[] HOLD_WEIGHT = new float[]{1.0F, 1.0F};
   private static final long[] HOLD_SEEN = new long[2];
   private static final Matrix4f IDENTITY = new Matrix4f();

   public x(
      class_742 var1,
      class_1268 var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      class_4587 var8,
      class_11659 var9,
      int var10,
      String var11,
      float var12,
      boolean var13,
      boolean var14,
      class_898 var15
   ) {
      this.player = var1;
      this.hand = var2;
      this.side = var3;
      this.attack = var4;
      this.equip = var5;
      this.dt = var6;
      this.partialTick = var7;
      this.poses = var8;
      this.collector = var9;
      this.light = var10;
      this.camo = var11;
      this.size = var12;
      this.otherHandFree = var13;
      this.foil = var14;
      this.dispatcher = var15;
      this.root = new Matrix4f(var8.method_23760().method_23761());
      this.holdWeight = holdWeight(var2, var6);
      class_1268 var16 = var2 == class_1268.field_5808 ? class_1268.field_5810 : class_1268.field_5808;
      this.otherHoldWeight = var13 ? holdWeight(var16, var6) : HOLD_WEIGHT[var16.ordinal()];
   }

   public boolean slim() {
      return this.player.method_52814().comp_1629() == class_7920.field_41122;
   }

   public Matrix4f arm(Matrix4f var1) {
      return this.armFrame(true, var1);
   }

   public Matrix4f armAtRest(Matrix4f var1) {
      return this.armFrame(false, var1);
   }

   private Matrix4f armFrame(boolean var1, Matrix4f var2) {
      class_4587 var3 = new class_4587();
      var3.method_23760().method_23761().set(this.root);
      if (this.side < 0) {
         var3.method_23760().method_23761().scale(-1.0F, 1.0F, 1.0F);
      }

      if (var1 && B0.m212()) {
         B0.m213(var3, this.hand, this.side, this.equip);
      } else {
         vanillaArm(var3, this.side, var1 ? this.attack : 0.0F, this.equip);
      }

      Matrix4f var4 = var3.method_23760().method_23761();
      if (this.side < 0) {
         var4.scale(-1.0F, 1.0F, 1.0F);
      }

      Matrix4f var5 = new Matrix4f(this.root).invert().mul(var4);
      return hold(this.holdWeight, var2).mul(var5);
   }

   public Matrix4f holdNow(float var1, Matrix4f var2) {
      return hold(this.holdWeight * var1, var2);
   }

   public Matrix4f otherHoldNow(float var1, Matrix4f var2) {
      return hold(this.otherHoldWeight * var1, var2);
   }

   public Matrix4f otherArm(Matrix4f var1) {
      class_1268 var2 = this.hand == class_1268.field_5808 ? class_1268.field_5810 : class_1268.field_5808;
      Matrix4f var3 = B0.m214(this.hand, 1, 1.0F, new Matrix4f()).invert();
      Matrix4f var4 = B0.m214(var2, 1, 1.0F, new Matrix4f());
      class_4587 var5 = new class_4587();
      vanillaArm(var5, 1, 0.0F, 0.0F);
      return var1.set(var3)
         .scale(-1.0F, 1.0F, 1.0F)
         .mul(var4)
         .mul(hold(this.otherHoldWeight, new Matrix4f()))
         .mul(var5.method_23760().method_23761())
         .scale(-1.0F, 1.0F, 1.0F);
   }

   private static float holdWeight(class_1268 var0, float var1) {
      int var2 = var0.ordinal();
      float var3 = B0.m214(var0, 1, 1.0F, new Matrix4f()).equals(IDENTITY, 1.0E-4F) ? 1.0F : 0.0F;
      long var4 = System.nanoTime();
      boolean var6 = var4 - HOLD_SEEN[var2] > 250000000L;
      HOLD_SEEN[var2] = var4;
      HOLD_WEIGHT[var2] = var6 ? var3 : HOLD_WEIGHT[var2] + (var3 - HOLD_WEIGHT[var2]) * Math.min(1.0F, var1 / 0.12F);
      return HOLD_WEIGHT[var2];
   }

   static Matrix4f hold(float var0, Matrix4f var1) {
      float var2 = 1.0F + (holdSize - 1.0F) * var0;
      return var1.translation(holdX * var0, holdY * var0, -holdZ * var0)
         .translate(0.56F, -0.52F, -0.72F)
         .rotateY(-holdYaw * var0 * (float) (Math.PI / 180.0))
         .rotateX(-holdPitch * var0 * (float) (Math.PI / 180.0))
         .rotateZ(-holdRoll * var0 * (float) (Math.PI / 180.0))
         .scale(var2)
         .translate(-0.56F, 0.52F, 0.72F);
   }

   static void tuneHold(String var0) {
      for (String var4 : var0.split(",")) {
         String[] var5 = var4.split("=");
         float var6 = Float.parseFloat(var5[1]);
         String var7 = var5[0];
         switch (var7) {
            case "x":
               holdX = var6;
               break;
            case "y":
               holdY = var6;
               break;
            case "z":
               holdZ = var6;
               break;
            case "pitch":
               holdPitch = var6;
               break;
            case "yaw":
               holdYaw = var6;
               break;
            case "roll":
               holdRoll = var6;
               break;
            case "size":
               holdSize = var6;
               break;
            default:
               throw new IllegalArgumentException(var5[0]);
         }
      }
   }

   public static Matrix4f fistSide(boolean var0, Matrix4f var1) {
      float var2 = var0 ? 2.5F : 2.0F;
      float var3 = var0 ? -0.5F : -1.0F;
      return var1.translation(-0.3125F, var2 / 16.0F, 0.0F).rotateZ(0.1F).translate(var3 / 16.0F, 0.53125F, -0.140625F).rotateY((float) Math.PI);
   }

   public Matrix4f fistSide(Matrix4f var1) {
      return fistSide(this.slim(), var1);
   }

   public void drawArm(boolean var1) {
      if (!this.player.method_5767()) {
         class_1007 var2 = this.dispatcher.method_74405(this.player);
         class_2960 var3 = this.player.method_52814().comp_1626().comp_3627();
         this.poses.method_22903();
         if (this.side < 0) {
            this.poses.method_22905(-1.0F, 1.0F, 1.0F);
         }

         if (this.side > 0 != var1) {
            var2.method_4220(this.poses, this.collector, this.light, var3, this.player.method_74091(class_1664.field_7570));
         } else {
            var2.method_4221(this.poses, this.collector, this.light, var3, this.player.method_74091(class_1664.field_7568));
         }

         this.poses.method_22909();
      }
   }

   public void trailsWithSwing(boolean var1) {
      dev.uwuclient.f.k.sweeps(var1);
   }

   public void trail(dev.uwuclient.f.k.w var1) {
      dev.uwuclient.f.k.sweep(this.hand, var1);
   }

   static void vanillaArm(class_4587 var0, int var1, float var2, float var3) {
      float var4 = class_3532.method_15355(var2);
      float var5 = -0.3F * class_3532.method_15374(var4 * (float) Math.PI);
      float var6 = 0.4F * class_3532.method_15374(var4 * (float) (Math.PI * 2));
      float var7 = -0.4F * class_3532.method_15374(var2 * (float) Math.PI);
      var0.method_46416(var1 * (var5 + 0.64000005F), var6 - 0.6F + var3 * -0.6F, var7 - 0.71999997F);
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * 45.0F));
      float var8 = class_3532.method_15374(var2 * var2 * (float) Math.PI);
      float var9 = class_3532.method_15374(var4 * (float) Math.PI);
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * var9 * 70.0F));
      var0.method_22907(class_7833.field_40718.rotationDegrees(var1 * var8 * -20.0F));
      var0.method_46416(var1 * -1.0F, 3.6F, 3.5F);
      var0.method_22907(class_7833.field_40718.rotationDegrees(var1 * 120.0F));
      var0.method_22907(class_7833.field_40714.rotationDegrees(200.0F));
      var0.method_22907(class_7833.field_40716.rotationDegrees(var1 * -135.0F));
      var0.method_46416(var1 * 5.6F, 0.0F, 0.0F);
   }
}
