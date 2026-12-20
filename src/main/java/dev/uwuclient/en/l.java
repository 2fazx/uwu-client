package dev.uwuclient.en;

import java.util.Arrays;
import org.joml.Matrix3f;
import org.joml.Vector3f;

final class l {
   static final int SURFACE = 1;
   static final int GLOW = 2;
   private static final float DEG = (float) (Math.PI / 180.0);
   private static final int GRID = 640;
   float[] pos = new float[49152];
   float[] uv = new float[32768];
   float[] nrm = new float[49152];
   int[] colour = new int[16384];
   int[] light = new int[16384];
   byte[] passes = new byte[4096];
   int vertices;
   final float[] tips = new float[6];
   final float[] shoulders = new float[6];
   private final float[] gp = new float[1920];
   private final float[] gn = new float[1920];
   private final float[] gr = new float[1920];
   private final float[] gu = new float[1280];
   private final int[] gc = new int[640];
   private final int[] gg = new int[640];
   private final Matrix3f shoulder = new Matrix3f();
   private final Matrix3f upper = new Matrix3f();
   private final Matrix3f fore = new Matrix3f();
   private final Matrix3f hand = new Matrix3f();
   private final Vector3f root = new Vector3f();
   private final Vector3f elbow = new Vector3f();
   private final Vector3f wrist = new Vector3f();
   private final Vector3f end = new Vector3f();
   private final Vector3f t0 = new Vector3f();
   private final Vector3f t1 = new Vector3f();
   private final Vector3f t2 = new Vector3f();
   private final Vector3f t3 = new Vector3f();
   private final Vector3f t4 = new Vector3f();
   private final Vector3f d = new Vector3f();
   private final Vector3f n = new Vector3f();
   private final Vector3f w = new Vector3f();
   private final Vector3f at = new Vector3f();
   private final Vector3f dOpen = new Vector3f();
   private final Vector3f dFold = new Vector3f();
   private final Vector3f nOpen = new Vector3f();
   private final Vector3f nFold = new Vector3f();
   private float foldAmount;
   private float foldWrist;
   private static final l.r SERAPH = new l.r(
      new float[]{12.4F, 13.5F, 13.8F, 13.4F, 12.8F, 12.1F, 11.4F, 10.8F, 10.3F, 9.9F},
      3.3F,
      new float[]{9.8F, 9.9F, 10.0F, 10.0F, 10.0F, 9.9F, 9.8F, 9.7F, 9.5F, 9.3F, 9.0F},
      3.4F,
      new float[]{8.8F, 8.3F, 7.7F, 6.9F},
      3.4F,
      m.SERAPH_PRIMARY,
      m.SERAPH_P,
      m.SERAPH_SECONDARY,
      m.SERAPH_S,
      m.SERAPH_TERTIAL,
      m.SERAPH_T,
      m.SERAPH_COVERT,
      m.SERAPH_C,
      m.SERAPH_DOWN,
      m.SERAPH_D,
      0.28F,
      1.0F,
      0.035F,
      0.95F
   );
   private static final l.r RAVEN = new l.r(
      new float[]{12.6F, 14.0F, 14.5F, 14.2F, 13.5F, 12.6F, 11.7F, 10.9F, 10.3F, 9.9F},
      3.0F,
      new float[]{9.9F, 10.0F, 10.0F, 10.0F, 9.9F, 9.8F, 9.7F, 9.5F, 9.3F, 9.1F, 8.8F},
      3.2F,
      new float[]{8.6F, 8.0F, 7.4F, 6.6F},
      3.2F,
      m.RAVEN_PRIMARY,
      m.RAVEN_P,
      m.RAVEN_SECONDARY,
      m.RAVEN_S,
      m.RAVEN_TERTIAL,
      m.RAVEN_T,
      m.RAVEN_COVERT,
      m.RAVEN_C,
      m.RAVEN_DOWN,
      m.RAVEN_D,
      0.62F,
      1.35F,
      0.03F,
      0.6F
   );
   private static final l.r PHOENIX = new l.r(
      new float[]{15.8F, 17.0F, 16.8F, 16.0F, 15.0F, 14.0F, 13.0F, 12.2F, 11.5F, 11.0F},
      2.9F,
      new float[]{11.2F, 11.4F, 11.5F, 11.5F, 11.4F, 11.2F, 11.0F, 10.8F, 10.5F, 10.2F, 9.8F},
      3.1F,
      new float[]{10.2F, 9.6F, 8.8F, 7.8F},
      3.1F,
      m.PHOENIX_PRIMARY,
      m.PHOENIX_P,
      m.PHOENIX_SECONDARY,
      m.PHOENIX_S,
      m.PHOENIX_TERTIAL,
      m.PHOENIX_T,
      m.PHOENIX_COVERT,
      m.PHOENIX_C,
      m.PHOENIX_DOWN,
      m.PHOENIX_D,
      0.3F,
      1.15F,
      0.03F,
      1.7F
   );
   private static final float[] PRIMARY_AT = new float[10];
   private static final float[] SECONDARY_AT = new float[11];
   private static final float[] TERTIAL_AT = new float[]{0.94F, 0.8F, 0.64F, 0.48F};
   private static final float[] PRIMARY_OPEN = new float[]{6.0F, 12.0F, 19.0F, 27.0F, 35.0F, 43.0F, 51.0F, 59.0F, 67.0F, 75.0F};
   private static final float[] PRIMARY_FOLD = new float[]{0.0F, 0.5F, 1.0F, 1.5F, 2.0F, 2.5F, 3.0F, 3.5F, 4.0F, 4.5F};
   private static final float[] SECONDARY_OPEN = new float[11];
   private static final float[] SECONDARY_FOLD = new float[11];
   private static final float[] TERTIAL_OPEN = new float[]{100.0F, 104.0F, 109.0F, 115.0F};
   private static final float[] TERTIAL_FOLD = new float[]{3.0F, 4.0F, 5.0F, 6.0F};
   private final float[] flightAt = new float[75];
   private final float[] flightDir = new float[75];
   private final float[] flightNormal = new float[75];
   private final float[] flightC = new float[25];
   private final float[] flightLength = new float[25];
   private static final float WRIST_T = 0.72F;
   private final Vector3f lead = new Vector3f();
   private final Vector3f arm = new Vector3f();
   private final Vector3f layer = new Vector3f();
   private final Vector3f tangent = new Vector3f();
   private final Vector3f trail = new Vector3f();
   private final Vector3f[] fingerTips = new Vector3f[]{new Vector3f(), new Vector3f(), new Vector3f(), new Vector3f()};
   private final Vector3f body = new Vector3f();
   private final Matrix3f restFrame = new Matrix3f();
   private static final float[] FINGER_ANGLE;
   private static final float[] FINGER_LENGTH;
   private static final float D_UPPER;
   private static final float D_FORE;
   private static final float D_UPPER_ANGLE;
   private static final float D_ELBOW_FLEX;
   private static final m.v CLAW_SHAPE;

   void clear() {
      this.vertices = 0;
   }

   int quads() {
      return this.vertices / 4;
   }

   private void skeleton(
      n var1, Vector3f var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12
   ) {
      float var13 = clamp01(var1.fold);
      this.foldAmount = var13;
      this.foldWrist = clamp01((var13 - 0.06F) / 0.94F);
      float var14 = lerp(var7, var8, ease(var13)) + var1.sweep;
      float var15 = lerp(var9, var10, var13) - var1.lagRaise * 0.35F;
      float var16 = lerp(var11, var12, this.foldWrist) + var1.lagRaise * 0.45F;
      float var17 = 1.0F - var13;
      this.shoulder.identity().rotateY(-var1.stroke).rotateZ(-var1.raise).rotateX(var1.twist);
      this.upper.set(this.shoulder).rotateZ(var14);
      this.fore.set(this.upper).rotateZ(-var15).rotateY(-(var1.elbowBend * var17 + var1.lagStroke * 0.4F));
      this.hand.set(this.fore).rotateZ(var16).rotateY(-(var1.wristBend * var17 + var1.lagStroke * 0.6F));
      this.root.set(var2);
      this.upper.getColumn(0, this.t0);
      this.elbow.set(this.t0).mul(var4 * var3).add(this.root);
      this.fore.getColumn(0, this.t0);
      this.wrist.set(this.t0).mul(var5 * var3).add(this.elbow);
      this.hand.getColumn(0, this.t0);
      this.end.set(this.t0).mul(var6 * var3).add(this.wrist);
   }

   private void chain(float var1, Vector3f var2) {
      if (var1 <= 1.0F) {
         var2.set(this.root).lerp(this.elbow, clamp01(var1));
      } else if (var1 <= 2.0F) {
         var2.set(this.elbow).lerp(this.wrist, var1 - 1.0F);
      } else {
         var2.set(this.wrist).lerp(this.end, Math.min(1.0F, var1 - 2.0F));
      }
   }

   private Matrix3f frameAt(float var1) {
      return var1 < 1.0F ? this.upper : (var1 < 2.0F ? this.fore : this.hand);
   }

   private static void direction(Matrix3f var0, float var1, float var2, Vector3f var3, Vector3f var4) {
      float var5 = (float)Math.cos(var1);
      float var6 = (float)Math.sin(var1);
      float var7 = (float)Math.cos(var2);
      float var8 = (float)Math.sin(var2);
      var0.getColumn(0, var3).mul(var5 * var7);
      var0.getColumn(1, var4).mul(var6 * var7);
      var3.add(var4);
      var0.getColumn(2, var4).mul(var8);
      var3.add(var4).normalize();
   }

   void build(f var1, n var2, n var3, Vector3f var4, float var5, y var6, float var7, float var8) {
      this.clear();

      for (int var9 = 0; var9 < 2; var9++) {
         int var10 = this.vertices;
         n var11 = var9 == 0 ? var2 : var3;
         Vector3f var12 = this.at.set(var4);
         if (var9 == 1) {
            var12.z += 0.15F;
         }

         switch (var1.kind) {
            case FEATHERS:
               this.feathered(var1, var11, var12, var5, var6, var7, var9);
               break;
            case MEMBRANE:
               this.dragon(var11, var12, var5, var6, var7, var9);
               break;
            case BUTTERFLY:
               this.butterfly(var11, var12, var5, var6, var7, var9);
         }

         if (var9 == 1) {
            this.mirror(var10);
         }

         int var13 = var9 * 3;
         this.shoulders[var13] = var9 == 0 ? var4.x : -var4.x;
         this.shoulders[var13 + 1] = var4.y;
         this.shoulders[var13 + 2] = var4.z;
      }
   }

   private void mirror(int var1) {
      for (int var2 = var1; var2 < this.vertices; var2++) {
         this.pos[var2 * 3] = -this.pos[var2 * 3];
         this.nrm[var2 * 3] = -this.nrm[var2 * 3];
      }

      for (int var3 = var1 / 4; var3 < this.vertices / 4; var3++) {
         this.swap(var3 * 4 + 1, var3 * 4 + 3);
      }

      this.tips[3] = -this.tips[3];
   }

   private void swap(int var1, int var2) {
      for (int var3 = 0; var3 < 3; var3++) {
         float var4 = this.pos[var1 * 3 + var3];
         this.pos[var1 * 3 + var3] = this.pos[var2 * 3 + var3];
         this.pos[var2 * 3 + var3] = var4;
         var4 = this.nrm[var1 * 3 + var3];
         this.nrm[var1 * 3 + var3] = this.nrm[var2 * 3 + var3];
         this.nrm[var2 * 3 + var3] = var4;
      }

      for (int var5 = 0; var5 < 2; var5++) {
         float var9 = this.uv[var1 * 2 + var5];
         this.uv[var1 * 2 + var5] = this.uv[var2 * 2 + var5];
         this.uv[var2 * 2 + var5] = var9;
      }

      int var6 = this.colour[var1];
      this.colour[var1] = this.colour[var2];
      this.colour[var2] = var6;
      var6 = this.light[var1];
      this.light[var1] = this.light[var2];
      this.light[var2] = var6;
   }

   private void feathered(f var1, n var2, Vector3f var3, float var4, y var5, float var6, int var7) {
      l.r var8 = var1 == f.RAVEN ? RAVEN : (var1 == f.PHOENIX ? PHOENIX : SERAPH);
      float var9 = clamp01(var2.fold);
      this.skeleton(
         var2,
         var3,
         var4,
         lerp(6.0F, 8.2F, var9),
         lerp(10.0F, 8.2F, var9),
         6.5F,
         -0.10471976F,
         1.3613569F,
         (float) (Math.PI / 10),
         2.75762F,
         0.4886922F,
         2.9321532F
      );
      float var10 = this.foldAmount;
      float var11 = this.foldWrist;
      float var12 = 1.0F - var10;
      float var13 = var2.clock;
      boolean var14 = var1 == f.PHOENIX;
      float var15 = 1.0F - 0.7F * var10;
      float var16 = -0.7F * var11 * var4;
      float var17 = var8.glow * var6;
      int var18 = var7 * 101;

      for (int var19 = 0; var19 < 25; var19++) {
         float var20;
         float var21;
         float var22;
         float var23;
         Matrix3f var24;
         if (var19 < 10) {
            var20 = PRIMARY_AT[var19];
            var21 = var8.primaries[var19];
            var22 = PRIMARY_OPEN[var19] * (1.0F + 0.22F * (var8.fan - 1.0F)) - var2.fan * (9 - var19) * 1.0F;
            var23 = PRIMARY_FOLD[var19];
            var24 = this.hand;
         } else if (var19 < 21) {
            int var25 = var19 - 10;
            var20 = SECONDARY_AT[var25];
            var21 = var8.secondaries[var25];
            var22 = SECONDARY_OPEN[var25];
            var23 = SECONDARY_FOLD[var25];
            var24 = this.fore;
         } else {
            int var43 = var19 - 21;
            var20 = TERTIAL_AT[var43];
            var21 = var8.tertials[var43];
            var22 = TERTIAL_OPEN[var43];
            var23 = TERTIAL_FOLD[var43];
            var24 = this.upper;
         }

         float var44 = var2.ruffle * 0.13F * (float)Math.sin(var13 * 29.0F + var19 * 2.3F + var18)
            + var2.flutter * 0.035F * (10 - Math.min(10, var19)) / 10.0F * (float)Math.sin(var13 * 37.0F + var19 * 1.7F + var18);
         float var26 = var2.ruffle * 0.09F * (float)Math.sin(var13 * 23.0F + var19 * 3.1F + var18)
            + var2.flutter * 0.05F * (float)Math.sin(var13 * 41.0F + var19);
         direction(var24, var22 * (float) (Math.PI / 180.0) + var44, var26, this.dOpen, this.t1);
         direction(this.hand, var23 * (float) (Math.PI / 180.0) + var44 * 0.4F, var26 * 0.3F, this.dFold, this.t1);
         float var27 = var19 < 10 ? var11 : smooth(0.05F, 0.8F, var10);
         slerp(this.dOpen, this.dFold, var27, this.d);
         var24.getColumn(2, this.nOpen);
         this.hand.getColumn(2, this.nFold);
         this.n.set(this.nOpen).lerp(this.nFold, var27);
         orthonormal(this.n, this.d);
         this.chain(var20, this.t2);
         float var28 = (0.045F * var19 + (var19 < 10 ? var16 : 0.0F)) * var4;
         this.t2.fma(var28, this.n);
         put3(this.flightAt, var19, this.t2);
         put3(this.flightDir, var19, this.d);
         put3(this.flightNormal, var19, this.n);
         this.flightC[var19] = var20;
         this.flightLength[var19] = var21 * var4;
      }

      this.t2.set(get(this.flightAt, 0, this.t3)).fma(this.flightLength[0], get(this.flightDir, 0, this.t4));
      this.tips[var7 * 3] = this.t2.x;
      this.tips[var7 * 3 + 1] = this.t2.y;
      this.tips[var7 * 3 + 2] = this.t2.z;

      for (int var29 = 0; var29 < 25; var29++) {
         m.w var31 = var29 < 10 ? var8.primary : (var29 < 21 ? var8.secondary : var8.tertial);
         m.v var36 = var29 < 10 ? var8.primaryShape : (var29 < 21 ? var8.secondaryShape : var8.tertialShape);
         float var39 = (var29 < 10 ? var8.primaryWidth : (var29 < 21 ? var8.secondaryWidth : var8.tertialWidth)) * var4;
         float var41 = var2.curl + var2.lagStroke * 0.7F + (var29 < 10 ? var2.flutter * 0.04F * (float)Math.sin(var13 * 43.0F + var29 * 1.3F + var18) : 0.0F);
         if (var29 < 6) {
            var41 += (6 - var29) * 0.012F * var12 * (var8.fan - 0.6F);
         }

         float var42 = var17 * flicker(var14, var13, var29 + var18);
         this.feather(
            get(this.flightAt, var29, this.t2),
            get(this.flightDir, var29, this.d),
            get(this.flightNormal, var29, this.n),
            this.flightLength[var29],
            var39,
            var31,
            var36,
            var8.camber * var15,
            var41,
            0.1F,
            var5.root,
            var5.middle,
            var5.tip,
            var5.sheen,
            var8.sheen,
            0.6F,
            var5.glow,
            var42,
            3
         );
      }

      float var30 = var2.ruffle * 0.35F * var4;

      for (int var32 = 0; var32 < 25; var32++) {
         get(this.flightAt, var32, this.t2);
         get(this.flightDir, var32, this.d);
         get(this.flightNormal, var32, this.n);
         this.frameAt(this.flightC[var32]).getColumn(1, this.t3);
         this.t2.fma(-0.35F * var4, this.t3).fma(0.32F * var4 + var30 * (0.5F + 0.5F * (float)Math.sin(var13 * 21.0F + var32)), this.n);
         float var37 = this.flightLength[var32] * (var32 < 10 ? 0.36F : 0.44F);
         float var40 = (var32 < 10 ? var8.primaryWidth : var8.secondaryWidth) * 0.98F * var4;
         this.feather(
            this.t2,
            this.d,
            this.n,
            var37,
            var40,
            var8.covert,
            var8.covertShape,
            0.02F * var15,
            var2.curl * 0.5F,
            0.08F,
            var5.covert,
            var5.covert,
            var5.covertTip,
            var5.sheen,
            var8.sheen * 0.6F,
            0.78F,
            var5.glow,
            var17 * 0.6F * flicker(var14, var13, var32 + 40 + var18),
            2
         );
      }

      for (int var33 = 0; var33 < 15; var33++) {
         float var38 = 2.85F - var33 * 0.16071428F;
         this.flightAround(var38, this.t2, this.d, this.n);
         this.frameAt(var38).getColumn(1, this.t3);
         this.t2.fma(-1.0F * var4, this.t3).fma(0.58F * var4 + var30, this.n);
         this.feather(
            this.t2,
            this.d,
            this.n,
            3.6F * var4,
            2.6F * var4,
            var8.covert,
            var8.covertShape,
            0.02F,
            var2.curl * 0.3F,
            0.07F,
            var5.covert,
            var5.covert,
            var5.covertTip,
            var5.sheen,
            var8.sheen * 0.5F,
            0.82F,
            var5.glow,
            var17 * 0.45F * flicker(var14, var13, var33 + 70 + var18),
            1
         );
      }

      this.lesserCoverts(var2, var4, var5, var8.covert, var8.covertShape, var8.sheen, var17 * 0.4F);
      this.limb(var4, var5, var17 * 0.5F);

      for (int var34 = 0; var34 < 3; var34++) {
         this.chain(2.04F + var34 * 0.05F, this.t2);
         direction(this.hand, (-6 + var34 * 5) * (float) (Math.PI / 180.0), 0.05F, this.d, this.t1);
         this.hand.getColumn(2, this.n);
         orthonormal(this.n, this.d);
         this.t2.fma((0.95F + var34 * 0.04F) * var4 + var16 * 0.5F, this.n);
         this.feather(
            this.t2,
            this.d,
            this.n,
            (4.6F - var34 * 0.7F) * var4,
            1.7F * var4,
            m.ALULA,
            m.ALULA_F,
            0.03F,
            0.02F,
            0.06F,
            var5.covert,
            var5.covertTip,
            var5.covertTip,
            var5.sheen,
            var8.sheen * 0.5F,
            0.9F,
            var5.glow,
            var17 * 0.5F,
            1
         );
      }

      for (int var35 = 0; var35 < 5; var35++) {
         this.t2.set(this.root);
         this.upper.getColumn(0, this.t3);
         this.t2.fma((0.4F + var35 * 0.55F) * var4, this.t3);
         get(this.flightDir, 24, this.dOpen);
         this.dFold.set(0.03F + var35 * 0.02F, 1.0F, 0.1F).normalize();
         slerp(this.dFold, this.dOpen, 0.55F * var12 + 0.15F, this.d);
         this.upper.getColumn(2, this.n);
         orthonormal(this.n, this.d);
         this.t2.fma((1.15F + 0.06F * var35) * var4 + var30, this.n);
         this.feather(
            this.t2,
            this.d,
            this.n,
            (6.2F - var35 * 0.55F) * var4,
            3.0F * var4,
            var8.down,
            var8.downShape,
            0.03F,
            0.02F,
            0.08F,
            var5.covert,
            var5.covert,
            var5.covertTip,
            var5.sheen,
            var8.sheen * 0.5F,
            0.85F,
            var5.glow,
            var17 * 0.35F,
            2
         );
      }

      if (var14 && var6 > 0.0F) {
         this.embers(var2, var4, var5, var6, var18);
      }
   }

   private void flightAround(float var1, Vector3f var2, Vector3f var3, Vector3f var4) {
      int var5 = 0;

      for (int var6 = 0; var6 < 25; var6++) {
         if (this.flightC[var6] >= var1) {
            var5 = var6;
         }
      }

      int var11 = Math.min(24, var5 + 1);
      float var7 = this.flightC[var5];
      float var8 = this.flightC[var11];
      float var9 = var7 == var8 ? 0.0F : clamp01((var7 - var1) / (var7 - var8));
      get(this.flightDir, var5, var3);
      get(this.flightDir, var11, this.t4);
      var3.lerp(this.t4, var9).normalize();
      get(this.flightNormal, var5, var4);
      get(this.flightNormal, var11, this.t4);
      var4.lerp(this.t4, var9);
      orthonormal(var4, var3);
      this.chain(var1, var2);
      get(this.flightAt, var5, this.t3);
      get(this.flightAt, var11, this.t4);
      this.t3.lerp(this.t4, var9);
      this.chain(var1, this.t4);
      float var10 = this.t3.sub(this.t4).dot(var4);
      var2.fma(var10, var4);
   }

   private void embers(n var1, float var2, y var3, float var4, int var5) {
      for (int var6 = 0; var6 < 14; var6++) {
         float var7 = 1.6F + 0.9F * m.hash(var6, 7 + var5);
         float var8 = (var1.clock + m.hash(var6, 3 + var5) * var7) % var7 / var7;
         int var9 = (int)(m.hash(var6, 11 + var5) * 24.99F);
         get(this.flightAt, var9, this.t2);
         get(this.flightDir, var9, this.d);
         get(this.flightNormal, var9, this.n);
         this.t2.fma(this.flightLength[var9] * (0.7F + 0.35F * m.hash(var6, 13 + var5)), this.d);
         this.t2.add(0.0F, -var8 * 9.0F * var2, var8 * 2.5F * var2).fma((float)Math.sin(var1.clock * 3.0F + var6) * 0.8F * var2 * var8, this.n);
         float var10 = (0.55F + 0.45F * m.hash(var6, 17 + var5)) * (1.0F - var8) * var2;
         int var11 = y.mix(var3.spots, var3.glow, var8);
         float var12 = var4 * (1.0F - var8) * (var8 < 0.1F ? var8 * 10.0F : 1.0F);
         this.t3.set(this.d).mul(var10);
         this.t4.set(this.d).cross(this.n).normalize().mul(var10);
         this.sprite(this.t2, this.t3, this.t4, var11, var12);
      }
   }

   private void sprite(Vector3f var1, Vector3f var2, Vector3f var3, int var4, float var5) {
      m.w var6 = m.EMBER;

      for (int var7 = 0; var7 < 4; var7++) {
         float var8 = var7 != 0 && var7 != 3 ? 1.0F : -1.0F;
         float var9 = var7 < 2 ? -1.0F : 1.0F;
         int var10 = this.vertices + var7;
         this.ensure(var10 + 1);
         this.pos[var10 * 3] = var1.x + var2.x * var8 + var3.x * var9;
         this.pos[var10 * 3 + 1] = var1.y + var2.y * var8 + var3.y * var9;
         this.pos[var10 * 3 + 2] = var1.z + var2.z * var8 + var3.z * var9;
         this.uv[var10 * 2] = var8 < 0.0F ? var6.u0 : var6.u1;
         this.uv[var10 * 2 + 1] = var9 < 0.0F ? var6.v0 : var6.v1;
         this.nrm[var10 * 3] = 0.0F;
         this.nrm[var10 * 3 + 1] = -1.0F;
         this.nrm[var10 * 3 + 2] = 0.0F;
         this.colour[var10] = 0;
         this.light[var10] = alphaOf(var4, var5);
      }

      this.passes[this.vertices / 4] = 2;
      this.vertices += 4;
   }

   private void feather(
      Vector3f var1,
      Vector3f var2,
      Vector3f var3,
      float var4,
      float var5,
      m.w var6,
      m.v var7,
      float var8,
      float var9,
      float var10,
      int var11,
      int var12,
      int var13,
      int var14,
      float var15,
      float var16,
      int var17,
      float var18,
      int var19
   ) {
      this.w.set(var2).cross(var3).normalize();
      float var20 = var7.shaft();
      int var21 = var19 + 1;

      for (int var22 = 0; var22 < var21; var22++) {
         float var23 = (float)var22 / var19;
         float var24 = var4 * (var8 * 4.0F * var23 * (1.0F - var23) + var9 * var23 * var23);
         float var25 = var1.x + var2.x * var4 * var23 + var3.x * var24;
         float var26 = var1.y + var2.y * var4 * var23 + var3.y * var24;
         float var27 = var1.z + var2.z * var4 * var23 + var3.z * var24;
         int var28 = y.along(var11, var12, var13, var23);
         float var29 = var16 + (1.0F - var16) * smooth(0.0F, 0.5F, var23);

         for (int var30 = 0; var30 < 3; var30++) {
            float var31 = var30 == 0 ? 0.0F : (var30 == 1 ? var20 : 1.0F);
            float var32 = (var20 - var31) * var5;
            float var33 = var10 * Math.abs(var32);
            int var34 = var22 * 3 + var30;
            this.gp[var34 * 3] = var25 + this.w.x * var32 - var3.x * var33;
            this.gp[var34 * 3 + 1] = var26 + this.w.y * var32 - var3.y * var33;
            this.gp[var34 * 3 + 2] = var27 + this.w.z * var32 - var3.z * var33;
            this.gr[var34 * 3] = var3.x;
            this.gr[var34 * 3 + 1] = var3.y;
            this.gr[var34 * 3 + 2] = var3.z;
            this.gu[var34 * 2] = var6.u(var31);
            this.gu[var34 * 2 + 1] = var6.v(0.008F + 0.988F * var23);
            int var35 = var30 == 1 ? y.mix(var28, var14, var15 * 0.55F) : var28;
            this.gc[var34] = y.scale(var35, var29);
            this.gg[var34] = alphaOf(var17, var18);
         }
      }

      this.grid(var21, 3, var18 > 0.004F);
   }

   private void leading(float var1, Vector3f var2) {
      if (var1 <= 0.72F) {
         var2.set(this.root).lerp(this.wrist, var1 / 0.72F);
      } else {
         var2.set(this.wrist).lerp(this.end, (var1 - 0.72F) / 0.27999997F * 0.95F);
      }
   }

   private static float armAt(float var0) {
      return var0 <= 0.72F ? 2.0F * var0 / 0.72F : 2.0F + 0.95F * (var0 - 0.72F) / 0.27999997F;
   }

   private float leadingAt(float var1) {
      float var2 = this.root.distance(this.wrist);
      float var3 = 0.95F * this.wrist.distance(this.end);
      float var4 = var1 * (var2 + var3);
      return var4 <= var2 ? 0.72F * var4 / Math.max(1.0E-4F, var2) : 0.72F + 0.27999997F * (var4 - var2) / Math.max(1.0E-4F, var3);
   }

   private void edgeAt(float var1) {
      float var2 = armAt(var1);
      this.flightAround(var2, this.arm, this.d, this.n);
      this.chain(var2, this.t4);
      this.layer.set(this.arm).sub(this.t4);
      this.leading(var1, this.lead);
      this.lead.add(this.layer);
      this.leading(Math.min(1.0F, var1 + 0.01F), this.t3);
      this.leading(Math.max(0.0F, var1 - 0.01F), this.t4);
      this.tangent.set(this.t3).sub(this.t4);
      if (this.tangent.lengthSquared() < 1.0E-8F) {
         this.frameAt(var2).getColumn(0, this.tangent);
      }

      this.tangent.normalize();
      orthonormal(this.n, this.tangent);
      this.trail.set(this.n).cross(this.tangent).normalize();
   }

   private void lesserCoverts(n var1, float var2, y var3, m.w var4, m.v var5, float var6, float var7) {
      byte var8 = 11;

      for (int var9 = 0; var9 < 4; var9++) {
         float var10 = var9 / 3.0F;

         for (int var11 = 0; var11 < var8; var11++) {
            float var12 = this.leadingAt((var11 + 0.35F + (var9 & 1) * 0.5F) / (var8 + 0.4F));
            this.edgeAt(var12);
            float var13 = armAt(var12);
            this.frameAt(var13).getColumn(1, this.w);
            orthonormal(this.w, this.n);
            this.t2.set(this.lead).fma(-0.45F * var2, this.trail);
            this.t3.set(this.arm).fma(0.9F * var2, this.w);
            this.t2.lerp(this.t3, var10);
            float var14 = this.lead.distance(this.arm);
            float var15 = Math.max(2.7F * var2, Math.min(4.8F * var2, var14 * 0.5F + 1.8F * var2));
            this.t2.fma((0.86F + 0.07F * (3 - var9) + 0.008F * var11) * var2 + var1.ruffle * 0.2F * var2, this.n);
            this.t3.set(this.n);
            this.feather(
               this.t2,
               this.d,
               this.t3,
               var15,
               2.3F * var2,
               var4,
               var5,
               0.02F,
               var1.curl * 0.3F,
               0.05F,
               var3.covert,
               var3.covert,
               var3.covertTip,
               var3.sheen,
               var6 * 0.4F,
               0.9F,
               var3.glow,
               var7,
               1
            );
         }
      }
   }

   private void limb(float var1, y var2, float var3) {
      byte var4 = 16;
      byte var5 = 6;
      m.w var6 = m.LIMB;

      for (int var7 = 0; var7 <= var4; var7++) {
         float var8 = 0.01F + 0.97F * var7 / var4;
         this.edgeAt(var8);
         float var9 = (1.0F - 0.3F * Math.max(0.0F, (var8 - 0.72F) / 0.27999997F)) * var1;
         this.lead.fma(0.2F * var1, this.trail).fma(0.55F * var1, this.n);

         for (int var10 = 0; var10 <= var5; var10++) {
            float var11 = (float)((Math.PI * 2) * var10 / var5);
            float var12 = (float)Math.cos(var11);
            float var13 = (float)Math.sin(var11);
            int var14 = var7 * (var5 + 1) + var10;
            float var15 = this.trail.x * var12 * 0.95F + this.n.x * var13 * 0.62F;
            float var16 = this.trail.y * var12 * 0.95F + this.n.y * var13 * 0.62F;
            float var17 = this.trail.z * var12 * 0.95F + this.n.z * var13 * 0.62F;
            this.gp[var14 * 3] = this.lead.x + var15 * var9;
            this.gp[var14 * 3 + 1] = this.lead.y + var16 * var9;
            this.gp[var14 * 3 + 2] = this.lead.z + var17 * var9;
            this.gr[var14 * 3] = var15;
            this.gr[var14 * 3 + 1] = var16;
            this.gr[var14 * 3 + 2] = var17;
            this.gu[var14 * 2] = var6.u((float)var7 / var4);
            this.gu[var14 * 2 + 1] = var6.vDown((float)var10 / var5);
            this.gc[var14] = y.scale(var2.covert, 0.9F + 0.1F * Math.max(0.0F, var13));
            this.gg[var14] = alphaOf(var2.glow, var3 * Math.max(0.0F, -var12));
         }
      }

      this.grid(var4 + 1, var5 + 1, var3 > 0.004F);
   }

   private void dragon(n var1, Vector3f var2, float var3, y var4, float var5, int var6) {
      this.skeleton(var1, var2, var3, D_UPPER, D_FORE, 0.0F, D_UPPER_ANGLE, 1.2915436F, D_ELBOW_FLEX, 2.7227137F, 0.0F, 0.0F);
      float var7 = this.foldAmount;
      float var8 = this.foldWrist;
      float var9 = 1.0F - var7;
      float var10 = 1.0F * var5;

      for (int var11 = 0; var11 < 4; var11++) {
         float var12 = lerp(FINGER_ANGLE[var11], (166.0F + 2.5F * var11) * (float) (Math.PI / 180.0), var8)
            + var1.fan * 0.05F * var11
            + var1.lagRaise * 0.3F * (var11 + 1) / 4.0F;
         float var13 = (var1.wristBend * var9 + var1.lagStroke * 0.7F) * (0.6F + 0.15F * var11);
         this.hand.set(this.fore).rotateZ(var12).rotateY(-var13);
         this.hand.getColumn(0, this.t0);
         this.fingerTips[var11].set(this.t0).mul(FINGER_LENGTH[var11] * (1.0F - 0.38F * var8) * var3).add(this.wrist);
         this.fore.getColumn(2, this.t1);
         this.fingerTips[var11].fma(-(0.25F + 0.18F * var11) * var8 * var3, this.t1);
      }

      this.tips[var6 * 3] = this.fingerTips[0].x;
      this.tips[var6 * 3 + 1] = this.fingerTips[0].y;
      this.tips[var6 * 3 + 2] = this.fingerTips[0].z;
      this.restFrame.identity().rotateY(-var1.stroke * 0.35F).rotateZ(-var1.raise * 0.3F);
      this.restFrame.getColumn(0, this.t0).mul(m.D_BODY[0] * var3);
      this.restFrame.getColumn(1, this.t1).mul(m.D_BODY[1] * 0.78F * var3);
      this.body.set(this.root).add(this.t0).add(this.t1);
      this.body.z += 0.2F * var3;
      this.shoulder.getColumn(2, this.n);

      for (int var14 = 0; var14 < 3; var14++) {
         this.panel(
            this.wrist,
            this.fingerTips[var14],
            this.wrist,
            this.fingerTips[var14 + 1],
            m.D_WRIST,
            m.D_TIPS[var14],
            m.D_WRIST,
            m.D_TIPS[var14 + 1],
            var1.billow,
            var3,
            var4,
            var10,
            7,
            4
         );
      }

      this.armPanel(var1.billow, var3, var4, var10);
      this.fore.getColumn(2, this.n);
      this.bone(this.root, this.elbow, 0.95F * var3, 0.85F * var3, var4, 0.0F);
      this.bone(this.elbow, this.wrist, 0.85F * var3, 0.75F * var3, var4, 0.0F);

      for (int var15 = 0; var15 < 4; var15++) {
         this.bone(this.wrist, this.fingerTips[var15], (0.62F - 0.06F * var15) * var3, 0.16F * var3, var4, 0.0F);
      }

      this.fore.getColumn(1, this.t1);
      this.fore.getColumn(0, this.t0);
      this.d.set(this.t0).mul(0.45F).sub(this.t1).normalize();
      this.fore.getColumn(2, this.n);
      orthonormal(this.n, this.d);
      this.t2.set(this.wrist).fma(0.3F * var3, this.n);
      this.feather(
         this.t2,
         this.d,
         this.n,
         3.4F * var3,
         1.6F * var3,
         m.CLAW,
         CLAW_SHAPE,
         0.0F,
         0.05F,
         0.0F,
         var4.claw,
         var4.claw,
         var4.claw,
         var4.claw,
         0.0F,
         0.8F,
         var4.glow,
         0.0F,
         1
      );
      this.t3.set(this.d).cross(this.n).normalize();
      this.feather(
         this.t2,
         this.d,
         this.t3,
         3.4F * var3,
         1.6F * var3,
         m.CLAW,
         CLAW_SHAPE,
         0.0F,
         0.05F,
         0.0F,
         var4.claw,
         var4.claw,
         var4.claw,
         var4.claw,
         0.0F,
         0.8F,
         var4.glow,
         0.0F,
         1
      );
      this.scalePatch(var3, var4);
   }

   private void panel(
      Vector3f var1,
      Vector3f var2,
      Vector3f var3,
      Vector3f var4,
      float[] var5,
      float[] var6,
      float[] var7,
      float[] var8,
      float var9,
      float var10,
      y var11,
      float var12,
      int var13,
      int var14
   ) {
      m.w var15 = m.MEMBRANE;
      int var16 = var14 + 1;

      for (int var17 = 0; var17 <= var13; var17++) {
         float var18 = (float)var17 / var13;

         for (int var19 = 0; var19 <= var14; var19++) {
            float var20 = (float)var19 / var14;
            int var21 = var17 * var16 + var19;
            this.t0.set(var1).lerp(var2, var18);
            this.t1.set(var3).lerp(var4, var18);
            this.t0.lerp(this.t1, var20);
            float var22 = var9 * (float)Math.sin(Math.PI * var20) * (float)Math.sin(Math.PI * Math.min(1.0F, var18 * 1.15F)) * 1.6F * var10;
            this.t0.fma(var22, this.n);
            put3(this.gp, var21, this.t0);
            put3(this.gr, var21, this.n);
            float var23 = lerp(lerp(var5[0], var6[0], var18), lerp(var7[0], var8[0], var18), var20);
            float var24 = lerp(lerp(var5[1], var6[1], var18), lerp(var7[1], var8[1], var18), var20);
            this.membraneVertex(var21, var15, var23, var24, var11, var12);
         }
      }

      this.grid(var13 + 1, var16, var12 > 0.004F);
   }

   private void armPanel(float var1, float var2, y var3, float var4) {
      m.w var5 = m.MEMBRANE;
      byte var6 = 8;
      byte var7 = 5;
      int var8 = var7 + 1;
      float[] var9 = m.D_WRIST;
      float[] var10 = m.D_ELBOW;
      float[] var11 = m.D_SHOULDER;
      float[] var12 = m.D_TIPS[3];
      float[] var13 = m.D_BODY;

      for (int var14 = 0; var14 <= var6; var14++) {
         float var15 = (float)var14 / var6;
         if (var15 < 0.5F) {
            this.t2.set(this.wrist).lerp(this.elbow, var15 * 2.0F);
         } else {
            this.t2.set(this.elbow).lerp(this.root, var15 * 2.0F - 1.0F);
         }

         float var16 = var15 < 0.5F ? lerp(var9[0], var10[0], var15 * 2.0F) : lerp(var10[0], var11[0], var15 * 2.0F - 1.0F);
         float var17 = var15 < 0.5F ? lerp(var9[1], var10[1], var15 * 2.0F) : lerp(var10[1], var11[1], var15 * 2.0F - 1.0F);
         this.t3.set(this.fingerTips[3]).lerp(this.body, var15);
         float var18 = lerp(var12[0], var13[0], var15);
         float var19 = lerp(var12[1], var13[1], var15);

         for (int var20 = 0; var20 <= var7; var20++) {
            float var21 = (float)var20 / var7;
            int var22 = var14 * var8 + var20;
            this.t0.set(this.t2).lerp(this.t3, var21);
            float var23 = var1 * (float)Math.sin(Math.PI * var21) * (float)Math.sin(Math.PI * var15) * 1.3F * var2;
            this.t0.fma(var23, this.n);
            put3(this.gp, var22, this.t0);
            put3(this.gr, var22, this.n);
            this.membraneVertex(var22, var5, lerp(var16, var18, var21), lerp(var17, var19, var21), var3, var4);
         }
      }

      this.grid(var6 + 1, var8, var4 > 0.004F);
   }

   private void membraneVertex(int var1, m.w var2, float var3, float var4, y var5, float var6) {
      float var7 = (var3 - -2.5F) / 38.5F;
      float var8 = (var4 - -9.5F) / 38.5F;
      this.gu[var1 * 2] = var2.u(var7);
      this.gu[var1 * 2 + 1] = var2.vDown(var8);
      float var9 = clamp01((float)Math.hypot(var3 - m.D_WRIST[0], var4 - m.D_WRIST[1]) / 22.0F);
      this.gc[var1] = y.along(var5.root, var5.middle, var5.tip, var9);
      this.gg[var1] = alphaOf(var5.glow, var6);
   }

   private void bone(Vector3f var1, Vector3f var2, float var3, float var4, y var5, float var6) {
      byte var7 = 3;
      byte var8 = 6;
      m.w var9 = m.BONE;
      this.d.set(var2).sub(var1);
      float var10 = this.d.length();
      if (!(var10 < 1.0E-4F)) {
         this.d.div(var10);
         this.t1.set(this.n);
         orthonormal(this.t1, this.d);
         this.t4.set(this.d).cross(this.t1).normalize();

         for (int var11 = 0; var11 <= var7; var11++) {
            float var12 = (float)var11 / var7;
            this.t2.set(var1).lerp(var2, var12);
            float var13 = lerp(var3, var4, var12);

            for (int var14 = 0; var14 <= var8; var14++) {
               float var15 = (float)((Math.PI * 2) * var14 / var8);
               float var16 = (float)Math.cos(var15);
               float var17 = (float)Math.sin(var15);
               float var18 = this.t4.x * var16 + this.t1.x * var17;
               float var19 = this.t4.y * var16 + this.t1.y * var17;
               float var20 = this.t4.z * var16 + this.t1.z * var17;
               int var21 = var11 * (var8 + 1) + var14;
               this.gp[var21 * 3] = this.t2.x + var18 * var13;
               this.gp[var21 * 3 + 1] = this.t2.y + var19 * var13;
               this.gp[var21 * 3 + 2] = this.t2.z + var20 * var13;
               this.gr[var21 * 3] = var18;
               this.gr[var21 * 3 + 1] = var19;
               this.gr[var21 * 3 + 2] = var20;
               this.gu[var21 * 2] = var9.u(var12);
               this.gu[var21 * 2 + 1] = var9.vDown((float)var14 / var8);
               this.gc[var21] = var5.bone;
               this.gg[var21] = alphaOf(var5.glow, var6);
            }
         }

         this.grid(var7 + 1, var8 + 1, false);
      }
   }

   private void scalePatch(float var1, y var2) {
      m.w var3 = m.DRAGON_SCALE;
      byte var4 = 5;
      this.upper.getColumn(2, this.n);
      this.upper.getColumn(1, this.t3);

      for (int var5 = 0; var5 <= var4; var5++) {
         float var6 = (float)var5 / var4;
         this.t2.set(this.root).lerp(this.elbow, var6 * 0.95F);

         for (int var7 = 0; var7 < 3; var7++) {
            float var8 = var7 / 2.0F;
            int var9 = var5 * 3 + var7;
            this.t4
               .set(this.t2)
               .fma((-1.1F + 3.2F * var8 * (1.0F - 0.5F * var6)) * var1, this.t3)
               .fma((0.9F + 0.25F * (float)Math.sin(Math.PI * var8)) * var1, this.n);
            put3(this.gp, var9, this.t4);
            put3(this.gr, var9, this.n);
            this.gu[var9 * 2] = var3.u(var8);
            this.gu[var9 * 2 + 1] = var3.vDown(var6);
            this.gc[var9] = y.mix(var2.covert, var2.covertTip, var6);
            this.gg[var9] = 0;
         }
      }

      this.grid(var4 + 1, 3, false);
   }

   private void butterfly(n var1, Vector3f var2, float var3, y var4, float var5, int var6) {
      this.shoulder.identity().rotateY(-var1.stroke).rotateZ(-var1.raise).rotateX(var1.twist);
      this.root.set(var2);
      this.root.x -= 0.6F * var3;
      float var7 = 0.95F * var5;
      this.wingPanel(m.FORE, m.FORE_SPOTS, -1.0F, -13.2F, 17.4F, this.shoulder, var1, var3, var4, var7, 0.0F);
      this.tips[var6 * 3] = this.t2.x;
      this.tips[var6 * 3 + 1] = this.t2.y;
      this.tips[var6 * 3 + 2] = this.t2.z;
      this.restFrame.set(this.shoulder).rotateZ((10.0F + 14.0F * var1.fold) * (float) (Math.PI / 180.0)).rotateY(-0.12F);
      this.wingPanel(m.HIND, m.HIND_SPOTS, -1.0F, -0.6F, 15.4F, this.restFrame, var1, var3, var4, var7, -0.05F * var3);
   }

   private void wingPanel(m.w var1, m.w var2, float var3, float var4, float var5, Matrix3f var6, n var7, float var8, y var9, float var10, float var11) {
      byte var12 = 8;
      int var13 = var12 + 1;
      var8 *= 1.4F;
      float var14 = var5 * 0.03F;
      var3 += var14;
      var4 += var14;
      float var15 = var5 - 2.0F * var14;
      float var16 = var14 / var5;
      float var17 = var15 / var5;
      var6.getColumn(0, this.t0);
      var6.getColumn(1, this.t1);
      var6.getColumn(2, this.n);
      float var18 = -1.0E9F;

      for (int var19 = 0; var19 < 3; var19++) {
         float var20 = var19 == 0 ? 0.0F : (var19 == 1 ? 0.04F * var8 : -0.04F * var8);

         for (int var21 = 0; var21 <= var12; var21++) {
            for (int var22 = 0; var22 <= var12; var22++) {
               float var23 = var3 + var15 * var22 / var12;
               float var24 = var4 + var15 * var21 / var12;
               float var25 = (float)Math.hypot(var23, var24) / 15.0F;
               float var26 = (var7.curl + var7.lagStroke * 0.8F) * var25 * var25 * 6.0F * var8 + var7.billow * (float)Math.sin(Math.PI * clamp01(var25)) * var8;
               int var27 = var21 * var13 + var22;
               this.t2.set(this.root).fma(var23 * var8, this.t0).fma(var24 * var8, this.t1).fma(var26 + var20 + var11, this.n);
               put3(this.gp, var27, this.t2);
               put3(this.gr, var27, this.n);
               m.w var28 = var19 == 0 ? var1 : var2;
               this.gu[var27 * 2] = var28.u(var16 + var17 * var22 / var12);
               this.gu[var27 * 2 + 1] = var28.vDown(var16 + var17 * var21 / var12);
               float var29 = clamp01(var25);
               this.gc[var27] = var19 == 0 ? y.along(var9.root, var9.middle, var9.tip, var29) : var9.spots;
               this.gg[var27] = var19 == 0 ? alphaOf(var9.glow, var10) : 0;
               if (var19 == 0 && var23 - var24 > var18) {
                  var18 = var23 - var24;
                  this.t3.set(this.t2);
               }
            }
         }

         this.grid(var13, var13, var19 == 0 && var10 > 0.004F);
      }

      this.t2.set(this.t3);
   }

   private void grid(int var1, int var2, boolean var3) {
      for (int var4 = 0; var4 < var1; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            int var6 = var4 * var2 + var5;
            int var7 = Math.max(0, var4 - 1);
            int var8 = Math.min(var1 - 1, var4 + 1);
            int var9 = Math.max(0, var5 - 1);
            int var10 = Math.min(var2 - 1, var5 + 1);
            float var11 = this.gp[(var8 * var2 + var5) * 3] - this.gp[(var7 * var2 + var5) * 3];
            float var12 = this.gp[(var8 * var2 + var5) * 3 + 1] - this.gp[(var7 * var2 + var5) * 3 + 1];
            float var13 = this.gp[(var8 * var2 + var5) * 3 + 2] - this.gp[(var7 * var2 + var5) * 3 + 2];
            float var14 = this.gp[(var4 * var2 + var10) * 3] - this.gp[(var4 * var2 + var9) * 3];
            float var15 = this.gp[(var4 * var2 + var10) * 3 + 1] - this.gp[(var4 * var2 + var9) * 3 + 1];
            float var16 = this.gp[(var4 * var2 + var10) * 3 + 2] - this.gp[(var4 * var2 + var9) * 3 + 2];
            float var17 = var12 * var16 - var13 * var15;
            float var18 = var13 * var14 - var11 * var16;
            float var19 = var11 * var15 - var12 * var14;
            float var20 = (float)Math.sqrt(var17 * var17 + var18 * var18 + var19 * var19);
            float var21 = this.gr[var6 * 3];
            float var22 = this.gr[var6 * 3 + 1];
            float var23 = this.gr[var6 * 3 + 2];
            if (var20 < 1.0E-6F) {
               var17 = var21;
               var18 = var22;
               var19 = var23;
               var20 = Math.max(1.0E-6F, (float)Math.sqrt(var21 * var21 + var22 * var22 + var23 * var23));
            }

            if (var17 * var21 + var18 * var22 + var19 * var23 < 0.0F) {
               var20 = -var20;
            }

            this.gn[var6 * 3] = var17 / var20;
            this.gn[var6 * 3 + 1] = var18 / var20;
            this.gn[var6 * 3 + 2] = var19 / var20;
         }
      }

      byte var24 = (byte)(1 | (var3 ? 2 : 0));

      for (int var25 = 0; var25 + 1 < var1; var25++) {
         for (int var26 = 0; var26 + 1 < var2; var26++) {
            int var27 = var25 * var2 + var26;
            int var28 = (var25 + 1) * var2 + var26;
            int var29 = (var25 + 1) * var2 + var26 + 1;
            int var30 = var25 * var2 + var26 + 1;
            float var31 = this.gp[var29 * 3] - this.gp[var27 * 3];
            float var32 = this.gp[var29 * 3 + 1] - this.gp[var27 * 3 + 1];
            float var33 = this.gp[var29 * 3 + 2] - this.gp[var27 * 3 + 2];
            float var34 = this.gp[var30 * 3] - this.gp[var28 * 3];
            float var35 = this.gp[var30 * 3 + 1] - this.gp[var28 * 3 + 1];
            float var36 = this.gp[var30 * 3 + 2] - this.gp[var28 * 3 + 2];
            float var37 = var32 * var36 - var33 * var35;
            float var38 = var33 * var34 - var31 * var36;
            float var39 = var31 * var35 - var32 * var34;
            float var40 = this.gn[var27 * 3] + this.gn[var28 * 3] + this.gn[var29 * 3] + this.gn[var30 * 3];
            float var41 = this.gn[var27 * 3 + 1] + this.gn[var28 * 3 + 1] + this.gn[var29 * 3 + 1] + this.gn[var30 * 3 + 1];
            float var42 = this.gn[var27 * 3 + 2] + this.gn[var28 * 3 + 2] + this.gn[var29 * 3 + 2] + this.gn[var30 * 3 + 2];
            if (var37 * var40 + var38 * var41 + var39 * var42 >= 0.0F) {
               this.emit(var27, var28, var29, var30, var24);
            } else {
               this.emit(var27, var30, var29, var28, var24);
            }
         }
      }
   }

   private void emit(int var1, int var2, int var3, int var4, byte var5) {
      this.ensure(this.vertices + 4);
      this.passes[this.vertices / 4] = var5;
      this.copy(var1);
      this.copy(var2);
      this.copy(var3);
      this.copy(var4);
   }

   private void copy(int var1) {
      int var2 = this.vertices++;
      System.arraycopy(this.gp, var1 * 3, this.pos, var2 * 3, 3);
      System.arraycopy(this.gn, var1 * 3, this.nrm, var2 * 3, 3);
      System.arraycopy(this.gu, var1 * 2, this.uv, var2 * 2, 2);
      this.colour[var2] = this.gc[var1];
      this.light[var2] = this.gg[var1];
   }

   private void ensure(int var1) {
      if (var1 > this.colour.length) {
         int var2 = Math.max(var1, this.colour.length * 2);
         this.pos = Arrays.copyOf(this.pos, var2 * 3);
         this.nrm = Arrays.copyOf(this.nrm, var2 * 3);
         this.uv = Arrays.copyOf(this.uv, var2 * 2);
         this.colour = Arrays.copyOf(this.colour, var2);
         this.light = Arrays.copyOf(this.light, var2);
         this.passes = Arrays.copyOf(this.passes, var2 / 4 + 1);
      }
   }

   private static float flicker(boolean var0, float var1, int var2) {
      if (!var0) {
         return 1.0F;
      } else {
         float var3 = (float)Math.sin(var1 * 7.3F + var2 * 1.91F);
         float var4 = (float)Math.sin(var1 * 12.9F + var2 * 0.73F);
         return 0.72F + 0.17F * var3 + 0.11F * var4;
      }
   }

   private static int alphaOf(int var0, float var1) {
      int var2 = Math.round(clamp01(var1) * 255.0F);
      return var2 << 24 | var0 & 16777215;
   }

   private static void orthonormal(Vector3f var0, Vector3f var1) {
      float var2 = var0.dot(var1);
      var0.fma(-var2, var1);
      float var3 = var0.length();
      if (var3 < 1.0E-5F) {
         var0.set(0.0F, 0.0F, 1.0F);
      } else {
         var0.div(var3);
      }
   }

   private static void slerp(Vector3f var0, Vector3f var1, float var2, Vector3f var3) {
      float var4 = Math.max(-1.0F, Math.min(1.0F, var0.dot(var1)));
      float var5 = (float)Math.acos(var4);
      if (var5 < 0.001F) {
         var3.set(var0).lerp(var1, var2).normalize();
      } else {
         float var6 = (float)Math.sin(var5);
         float var7 = (float)Math.sin((1.0F - var2) * var5) / var6;
         float var8 = (float)Math.sin(var2 * var5) / var6;
         var3.set(var0.x * var7 + var1.x * var8, var0.y * var7 + var1.y * var8, var0.z * var7 + var1.z * var8).normalize();
      }
   }

   private static void put3(float[] var0, int var1, Vector3f var2) {
      var0[var1 * 3] = var2.x;
      var0[var1 * 3 + 1] = var2.y;
      var0[var1 * 3 + 2] = var2.z;
   }

   private static Vector3f get(float[] var0, int var1, Vector3f var2) {
      return var2.set(var0[var1 * 3], var0[var1 * 3 + 1], var0[var1 * 3 + 2]);
   }

   private static float ease(float var0) {
      var0 = clamp01(var0);
      return var0 * var0 * (3.0F - 2.0F * var0) * 0.5F + var0 * 0.5F;
   }

   static float clamp01(float var0) {
      return var0 < 0.0F ? 0.0F : Math.min(var0, 1.0F);
   }

   static float smooth(float var0, float var1, float var2) {
      float var3 = clamp01((var2 - var0) / (var1 - var0));
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   static float lerp(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   static {
      for (int var0 = 0; var0 < 10; var0++) {
         PRIMARY_AT[var0] = 3.0F - var0 * 0.099999994F;
      }

      for (int var6 = 0; var6 < 11; var6++) {
         SECONDARY_AT[var6] = 1.97F - var6 * 0.089999996F;
         SECONDARY_OPEN[var6] = 99.0F + 11 * var6 / 10.0F;
         SECONDARY_FOLD[var6] = 3.0F + 0.5F * var6;
      }

      FINGER_ANGLE = new float[4];
      FINGER_LENGTH = new float[4];
      float[] var7 = m.D_SHOULDER;
      float[] var1 = m.D_ELBOW;
      float[] var2 = m.D_WRIST;
      D_UPPER = (float)Math.hypot(var1[0] - var7[0], var1[1] - var7[1]);
      D_FORE = (float)Math.hypot(var2[0] - var1[0], var2[1] - var1[1]);
      D_UPPER_ANGLE = (float)Math.atan2(var1[1] - var7[1], var1[0] - var7[0]);
      float var3 = (float)Math.atan2(var2[1] - var1[1], var2[0] - var1[0]);
      D_ELBOW_FLEX = D_UPPER_ANGLE - var3;

      for (int var4 = 0; var4 < 4; var4++) {
         float[] var5 = m.D_TIPS[var4];
         FINGER_LENGTH[var4] = (float)Math.hypot(var5[0] - var2[0], var5[1] - var2[1]);
         FINGER_ANGLE[var4] = (float)Math.atan2(var5[1] - var2[1], var5[0] - var2[0]) - var3;
      }

      CLAW_SHAPE = new m.v(0.38F, 0.2F, 0.2F, 0.0F, 1.0F, 0.0F, 0.0F, 2.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0, 0);
   }

   private record r(
      float[] primaries,
      float primaryWidth,
      float[] secondaries,
      float secondaryWidth,
      float[] tertials,
      float tertialWidth,
      m.w primary,
      m.v primaryShape,
      m.w secondary,
      m.v secondaryShape,
      m.w tertial,
      m.v tertialShape,
      m.w covert,
      m.v covertShape,
      m.w down,
      m.v downShape,
      float sheen,
      float fan,
      float camber,
      float glow
   ) {
   }
}
