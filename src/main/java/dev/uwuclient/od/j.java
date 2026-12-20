package dev.uwuclient.od;

import java.util.ArrayList;
import java.util.List;

public final class j {
   public static final int HEAD = 0;
   public static final int BODY = 1;
   public static final int RIGHT_ARM = 2;
   public static final int LEFT_ARM = 3;
   public static final int RIGHT_LEG = 4;
   public static final int LEFT_LEG = 5;
   public static final int PARTS = 6;
   public static final int CAPSULE = 0;
   public static final int ELLIPSOID = 1;
   public static final int FLOATS = 16;
   public static final float[][] CANONICAL = new float[][]{
      {-4.0F, -8.0F, -4.0F, 4.0F, 0.0F, 4.0F},
      {-4.0F, 0.0F, -2.0F, 4.0F, 12.0F, 2.0F},
      {-3.0F, -2.0F, -2.0F, 1.0F, 10.0F, 2.0F},
      {-1.0F, -2.0F, -2.0F, 3.0F, 10.0F, 2.0F},
      {-2.0F, 0.0F, -2.0F, 2.0F, 12.0F, 2.0F},
      {-2.0F, 0.0F, -2.0F, 2.0F, 12.0F, 2.0F}
   };
   private static final List<j.e> SOLIDS = build();
   private static final List<j.p> LINES = new ArrayList<>();
   private static final List<j.o> JOINTS = new ArrayList<>();

   private j() {
   }

   public static List<j.e> solids() {
      return SOLIDS;
   }

   public static List<j.p> lines() {
      return LINES;
   }

   public static List<j.o> joints() {
      return JOINTS;
   }

   public static float[] packed() {
      float[] var0 = new float[SOLIDS.size() * 16];

      for (int var1 = 0; var1 < SOLIDS.size(); var1++) {
         SOLIDS.get(var1).write(var0, var1 * 16);
      }

      return var0;
   }

   private static List<j.e> build() {
      ArrayList var0 = new ArrayList();
      j.q var1 = new j.q().on(0);
      j.q var2 = new j.q().on(0);
      head(var1, var2);
      var0.addAll(var1.solids);
      var0.addAll(var2.solids);

      for (j.e var4 : var2.solids) {
         var0.add(var4.mirrored(0));
      }

      var1 = new j.q().on(1);
      var2 = new j.q().on(1);
      body(var1, var2);
      var0.addAll(var1.solids);
      var0.addAll(var2.solids);

      for (j.e var11 : var2.solids) {
         var0.add(var11.mirrored(1));
      }

      j.q var10 = new j.q().on(2);
      arm(var10);
      var0.addAll(var10.solids);

      for (j.e var5 : var10.solids) {
         var0.add(var5.mirrored(3));
      }

      j.q var13 = new j.q().on(4);
      leg(var13);
      var0.addAll(var13.solids);

      for (j.e var6 : var13.solids) {
         var0.add(var6.mirrored(5));
      }

      return List.copyOf(var0);
   }

   private static void head(j.q var0, j.q var1) {
      var0.ellipsoid(0.0F, -4.75F, 0.45F, 3.55F, 3.2F, 3.6F, 0.9F, 0.62F);
      var1.chain(0.36F, 1.0F, -2.95F, -4.7F, -2.35F, -1.55F, -5.05F, -3.2F, 0.0F, -5.0F, -3.4F);
      var1.ellipsoid(-1.5F, -3.9F, -3.05F, 1.25F, 1.1F, 0.55F, 0.0F, 18.0F, 0.0F, 0.68F, 1.0F);
      var0.ellipsoid(0.0F, -2.75F, -3.3F, 0.5F, 0.72F, 0.35F, 0.55F, 0.9F);
      var1.chain(0.32F, 1.0F, -2.35F, -3.05F, -2.6F, -2.9F, -3.2F, -1.2F, -2.8F, -3.05F, 0.35F);
      var0.ellipsoid(0.0F, -2.0F, -2.2F, 2.25F, 0.85F, 1.45F, 0.7F, 0.8F);
      var1.detail(1);

      for (int var2 = 0; var2 < 4; var2++) {
         float var3 = 0.2F + 0.4F * var2;
         float var4 = -1.75F * (float)Math.sin(var3);
         float var5 = -1.35F - 1.55F * (float)Math.cos(var3);
         float var6 = (float)Math.toDegrees(var3);
         var1.ellipsoid(var4, -1.5F, var5, 0.26F, 0.4F, 0.2F, 0.0F, -var6, 0.0F, 0.0F, 1.25F);
         var1.ellipsoid(var4 * 0.93F, -0.95F, var5 * 0.97F + 0.05F, 0.24F, 0.36F, 0.18F, 0.0F, -var6, 0.0F, 0.0F, 1.2F);
      }

      var1.detail(0);
      var1.chain(0.4F, 1.0F, -2.55F, -2.45F, 0.95F, -2.4F, -0.85F, 0.85F, -2.1F, -0.5F, -0.85F, -1.15F, -0.42F, -2.35F, 0.0F, -0.4F, -2.75F);
      var0.ellipsoid(0.0F, -0.5F, -2.6F, 0.85F, 0.42F, 0.42F, 0.0F, 1.0F);
      var0.ellipsoid(0.0F, -1.3F, 1.05F, 0.72F, 0.32F, 0.66F, 0.0F, 0.9F);
      var0.ellipsoid(0.0F, -0.4F, 1.05F, 0.72F, 0.32F, 0.66F, 0.0F, 0.9F);
   }

   private static void body(j.q var0, j.q var1) {
      float[] var2 = new float[]{0.45F, 1.2F, 1.95F, 2.7F, 3.45F, 4.2F, 4.95F, 5.7F, 6.45F, 7.25F, 8.1F, 8.95F};

      for (int var3 = 0; var3 < var2.length; var3++) {
         float var4 = var2[var3];
         float var5 = (float)var3 / (var2.length - 1);
         float var6 = 0.58F + 0.24F * var5;
         float var7 = 0.28F + 0.1F * var5;
         float var8 = 0.52F + 0.14F * var5;
         var0.ellipsoid(0.0F, var4, 0.95F, var6, var7, var8, 0.0F, 1.0F);
         var0.detail(1);
         var0.capsule(0.0F, var4 + 0.05F, 1.3F, 0.0F, var4 + 0.3F, 1.72F, 0.15F, 0.85F);
         var1.detail(1);
         var1.capsule(-0.2F, var4 - 0.05F, 1.15F, -0.95F - 0.1F * var5, var4 - 0.1F, 1.3F, 0.13F, 0.8F);
         var0.detail(0);
         var1.detail(0);
      }

      var0.ellipsoid(0.0F, 9.95F, 1.05F, 0.95F, 0.9F, 0.45F, -18.0F, 0.0F, 0.0F, 0.35F, 1.0F);
      var0.capsule(0.0F, 10.85F, 1.1F, 0.0F, 11.4F, 0.8F, 0.18F, 0.9F);
      float[] var13 = new float[]{2.25F, 2.85F, 3.2F, 3.4F, 3.45F, 3.35F, 3.1F};

      for (int var14 = 0; var14 < var13.length; var14++) {
         float var15 = 1.4F + 0.7F * var14;
         float var16 = 1.25F + 0.12F * var14;
         float var17 = var13[var14];
         float[] var18 = new float[24];

         for (int var9 = 0; var9 < 8; var9++) {
            float var10 = var9 / 7.0F;
            float var11 = (float)Math.toRadians(78.0F - 136.0F * var10);
            float var12 = var10 * var10 * (3.0F - 2.0F * var10);
            var18[var9 * 3] = -var17 * (float)Math.cos(var11) - 0.35F * (1.0F - var10) * (1.0F - var10);
            var18[var9 * 3 + 1] = var15 + var16 * (0.35F * var10 + 0.65F * var12);
            var18[var9 * 3 + 2] = -0.15F + 1.7F * (float)Math.sin(var11);
         }

         var1.chain(0.23F, 1.35F, var18);
         float var19 = var18[21];
         float var20 = var18[22];
         float var21 = var18[23];
         if (var14 < 5) {
            var1.capsule(var19, var20, var21, -0.42F, 1.75F + 0.62F * var14, -1.8F, 0.15F, 0.35F);
         } else {
            var1.capsule(var19, var20, var21, var19 + 0.5F, var20 - 0.9F, var21 - 0.02F, 0.14F, 0.35F);
         }
      }

      var0.ellipsoid(0.0F, 1.25F, -1.72F, 0.62F, 0.5F, 0.2F, 0.0F, 1.0F);
      var0.ellipsoid(0.0F, 3.3F, -1.8F, 0.4F, 1.6F, 0.18F, 0.0F, 1.0F);
      var0.capsule(0.0F, 4.95F, -1.8F, 0.0F, 5.5F, -1.7F, 0.12F, 0.8F);
      var1.chain(0.25F, 1.0F, -0.5F, 0.8F, -1.55F, -2.2F, 0.5F, -1.4F, -3.8F, 0.3F, -0.6F);
      var1.ellipsoid(-2.15F, 2.7F, 1.62F, 1.2F, 1.6F, 0.16F, 0.0F, 0.0F, -12.0F, 0.0F, 0.55F);
      var1.capsule(-1.25F, 1.65F, 1.72F, -3.6F, 0.8F, 1.35F, 0.15F, 0.8F);
      var1.ellipsoid(-2.2F, 9.3F, 0.35F, 1.75F, 1.2F, 0.42F, 0.0F, 28.0F, -24.0F, 0.72F, 1.0F);
      var1.chain(0.2F, 0.9F, -0.75F, 8.95F, 0.95F, -2.1F, 8.35F, 0.75F, -3.35F, 8.65F, 0.1F, -3.55F, 9.3F, -0.55F);
      var1.ellipsoid(-1.85F, 11.05F, 0.0F, 0.66F, 0.6F, 0.66F, 0.55F, 1.0F);
      var1.chain(0.26F, 1.0F, -1.45F, 11.0F, -0.55F, -0.4F, 11.2F, -1.2F);
      var1.chain(0.24F, 1.0F, -0.4F, 11.45F, -1.1F, -0.95F, 11.8F, -0.3F, -1.45F, 11.75F, 0.35F, -1.95F, 11.4F, 0.4F);
      var0.capsule(-0.3F, 11.3F, -1.2F, 0.3F, 11.3F, -1.2F, 0.24F, 0.9F);
   }

   private static void arm(j.q var0) {
      var0.ellipsoid(-0.85F, -0.85F, 0.05F, 0.92F, 0.88F, 0.92F, 0.0F, 1.0F);
      var0.capsule(-1.0F, -0.35F, 0.0F, -1.0F, 3.25F, 0.08F, 0.52F, 0.55F, 1.0F);
      var0.ellipsoid(-1.0F, 3.6F, 0.1F, 0.98F, 0.4F, 0.58F, 0.0F, 1.0F);
      var0.capsule(-1.05F, 3.95F, -0.4F, -1.1F, 6.7F, -0.5F, 0.27F, 0.45F, 1.0F);
      var0.ellipsoid(-1.1F, 6.8F, -0.45F, 0.48F, 0.28F, 0.45F, 0.0F, 1.0F);
      var0.capsule(-0.95F, 3.85F, 0.45F, -0.95F, 6.7F, 0.38F, 0.24F, 0.45F, 1.0F);
      var0.ellipsoid(-0.95F, 3.65F, 0.8F, 0.34F, 0.45F, 0.3F, 0.0F, 1.0F);
      var0.ellipsoid(-1.0F, 7.25F, 0.0F, 0.58F, 0.34F, 0.75F, 0.0F, 0.8F);
      var0.detail(1);
      float[] var1 = new float[]{-0.72F, -0.24F, 0.24F, 0.7F};

      for (int var2 = 0; var2 < var1.length; var2++) {
         float var3 = var1[var2];
         float var4 = 8.75F - (var2 == 3 ? 0.12F : 0.0F);
         var0.capsule(-1.0F, 7.6F, var3 * 0.8F, -1.0F, var4, var3, 0.13F, 0.6F);
         var0.capsule(-1.0F, var4 + 0.18F, var3 * 1.02F, -1.0F, var4 + 0.62F, var3 * 1.02F, 0.11F, 0.6F);
         var0.capsule(-1.0F, var4 + 0.78F, var3 * 1.02F, -0.98F, var4 + 1.1F, var3 * 1.02F, 0.095F, 0.6F);
      }

      var0.capsule(-1.2F, 7.45F, -0.75F, -1.45F, 8.25F, -1.3F, 0.14F, 0.7F);
      var0.capsule(-1.48F, 8.42F, -1.36F, -1.6F, 9.0F, -1.55F, 0.11F, 0.7F);
      var0.detail(0);
   }

   private static void leg(j.q var0) {
      var0.ellipsoid(0.5F, 0.45F, 0.0F, 0.7F, 0.7F, 0.7F, 0.0F, 1.0F);
      var0.capsule(0.4F, 0.55F, 0.0F, -0.25F, 1.1F, 0.0F, 0.4F, 1.0F);
      var0.ellipsoid(-0.6F, 0.9F, 0.1F, 0.48F, 0.55F, 0.48F, 0.0F, 1.0F);
      var0.capsule(-0.2F, 1.1F, 0.0F, 0.05F, 5.35F, -0.05F, 0.58F, 0.55F, 1.0F);
      var0.ellipsoid(0.05F, 5.72F, 0.12F, 1.08F, 0.5F, 0.74F, 0.0F, 1.0F);
      var0.ellipsoid(0.05F, 5.75F, -0.95F, 0.45F, 0.55F, 0.2F, 0.0F, 1.0F);
      var0.ellipsoid(0.1F, 6.35F, 0.05F, 0.98F, 0.34F, 0.7F, 0.0F, 1.0F);
      var0.capsule(0.15F, 6.5F, -0.05F, 0.25F, 10.75F, 0.05F, 0.48F, 0.5F, 1.0F);
      var0.capsule(-0.75F, 6.55F, 0.3F, -0.68F, 10.85F, 0.3F, 0.19F, 0.9F);
      var0.ellipsoid(0.55F, 11.0F, 0.1F, 0.34F, 0.36F, 0.34F, 0.0F, 1.0F);
      var0.ellipsoid(-0.7F, 11.1F, 0.3F, 0.3F, 0.38F, 0.3F, 0.0F, 1.0F);
      var0.ellipsoid(0.05F, 11.3F, 0.15F, 0.64F, 0.3F, 0.55F, 0.0F, 1.0F);
      var0.ellipsoid(0.0F, 11.55F, 1.1F, 0.52F, 0.36F, 0.72F, 0.0F, 1.0F);
      var0.ellipsoid(0.1F, 11.45F, -0.5F, 0.8F, 0.28F, 0.45F, 0.0F, 1.0F);
      var0.detail(1);
      float[] var1 = new float[]{-0.72F, -0.22F, 0.28F, 0.78F};

      for (float var5 : var1) {
         var0.capsule(var5 * 0.8F + 0.1F, 11.55F, -0.8F, var5, 11.72F, -1.6F, 0.14F, 0.7F);
         var0.capsule(var5, 11.76F, -1.75F, var5, 11.8F, -1.95F, 0.11F, 0.7F);
      }

      var0.detail(0);
   }

   private static void buildLines() {
      float var0 = 0.35F;
      j.o var1 = new j.o(0, 0.0F, -4.3F, -0.1F, 3.1F, true);
      JOINTS.add(var1);
      JOINTS.add(new j.o(1, 0.0F, var0, 0.3F, 0.55F, false));
      JOINTS.add(new j.o(1, 0.0F, 10.6F, 0.2F, 0.55F, false));

      for (int var2 = 0; var2 < 2; var2++) {
         int var3 = var2 == 0 ? 2 : 3;
         int var4 = var2 == 0 ? 4 : 5;
         float var5 = var2 == 0 ? 1.0F : -1.0F;
         JOINTS.add(new j.o(var3, -1.0F * var5, -0.8F, 0.0F, 0.6F, false));
         JOINTS.add(new j.o(var3, -1.0F * var5, 3.6F, 0.0F, 0.5F, false));
         JOINTS.add(new j.o(var3, -1.0F * var5, 7.3F, 0.0F, 0.45F, false));
         JOINTS.add(new j.o(var4, 0.2F * var5, 0.4F, 0.0F, 0.6F, false));
         JOINTS.add(new j.o(var4, 0.05F * var5, 5.85F, 0.0F, 0.55F, false));
         JOINTS.add(new j.o(var4, 0.1F * var5, 11.1F, 0.15F, 0.45F, false));
         LINES.add(new j.p(1, 0.0F, var0, 0.3F, var3, -1.0F * var5, -0.8F, 0.0F));
         LINES.add(new j.p(var3, -1.0F * var5, -0.8F, 0.0F, var3, -1.0F * var5, 3.6F, 0.0F));
         LINES.add(new j.p(var3, -1.0F * var5, 3.6F, 0.0F, var3, -1.0F * var5, 7.3F, 0.0F));
         LINES.add(new j.p(var3, -1.0F * var5, 7.3F, 0.0F, var3, -1.0F * var5, 9.4F, -0.1F));
         LINES.add(new j.p(1, 0.0F, 10.6F, 0.2F, var4, 0.2F * var5, 0.4F, 0.0F));
         LINES.add(new j.p(var4, 0.2F * var5, 0.4F, 0.0F, var4, 0.05F * var5, 5.85F, 0.0F));
         LINES.add(new j.p(var4, 0.05F * var5, 5.85F, 0.0F, var4, 0.1F * var5, 11.1F, 0.15F));
         LINES.add(new j.p(var4, 0.1F * var5, 11.1F, 0.15F, var4, 0.1F * var5, 11.6F, -1.8F));
      }

      LINES.add(new j.p(0, 0.0F, -1.15F, 0.2F, 1, 0.0F, var0, 0.3F));
      LINES.add(new j.p(1, 0.0F, var0, 0.3F, 1, 0.0F, 10.6F, 0.2F));
   }

   private static float sq(float var0) {
      return var0 * var0;
   }

   static float[] quaternion(float var0, float var1, float var2) {
      float var3 = (float)Math.toRadians(var0) * 0.5F;
      float var4 = (float)Math.toRadians(var1) * 0.5F;
      float var5 = (float)Math.toRadians(var2) * 0.5F;
      float[] var6 = new float[]{(float)Math.sin(var3), 0.0F, 0.0F, (float)Math.cos(var3)};
      float[] var7 = new float[]{0.0F, (float)Math.sin(var4), 0.0F, (float)Math.cos(var4)};
      float[] var8 = new float[]{0.0F, 0.0F, (float)Math.sin(var5), (float)Math.cos(var5)};
      return mul(var8, mul(var7, var6));
   }

   private static float[] mul(float[] var0, float[] var1) {
      return new float[]{
         var0[3] * var1[0] + var0[0] * var1[3] + var0[1] * var1[2] - var0[2] * var1[1],
         var0[3] * var1[1] - var0[0] * var1[2] + var0[1] * var1[3] + var0[2] * var1[0],
         var0[3] * var1[2] + var0[0] * var1[1] - var0[1] * var1[0] + var0[2] * var1[3],
         var0[3] * var1[3] - var0[0] * var1[0] - var0[1] * var1[1] - var0[2] * var1[2]
      };
   }

   static float[] rotation(float var0, float var1, float var2, float var3) {
      return new float[]{
         1.0F - 2.0F * (var1 * var1 + var2 * var2),
         2.0F * (var0 * var1 - var2 * var3),
         2.0F * (var0 * var2 + var1 * var3),
         2.0F * (var0 * var1 + var2 * var3),
         1.0F - 2.0F * (var0 * var0 + var2 * var2),
         2.0F * (var1 * var2 - var0 * var3),
         2.0F * (var0 * var2 - var1 * var3),
         2.0F * (var1 * var2 + var0 * var3),
         1.0F - 2.0F * (var0 * var0 + var1 * var1)
      };
   }

   static {
      buildLines();
   }

   public record e(
      int kind,
      int part,
      float ax,
      float ay,
      float az,
      float bx,
      float by,
      float bz,
      float r,
      float hollow,
      float weight,
      int detail,
      float qx,
      float qy,
      float qz,
      float qw
   ) {
      void write(float[] var1, int var2) {
         var1[var2] = this.ax;
         var1[var2 + 1] = this.ay;
         var1[var2 + 2] = this.az;
         var1[var2 + 3] = this.kind;
         var1[var2 + 4] = this.bx;
         var1[var2 + 5] = this.by;
         var1[var2 + 6] = this.bz;
         var1[var2 + 7] = this.part;
         var1[var2 + 8] = this.r;
         var1[var2 + 9] = this.hollow;
         var1[var2 + 10] = this.weight;
         var1[var2 + 11] = this.detail;
         var1[var2 + 12] = this.qx;
         var1[var2 + 13] = this.qy;
         var1[var2 + 14] = this.qz;
         var1[var2 + 15] = this.qw;
      }

      j.e mirrored(int var1) {
         return new j.e(
            this.kind,
            var1,
            -this.ax,
            this.ay,
            this.az,
            this.kind == 0 ? -this.bx : this.bx,
            this.by,
            this.bz,
            this.r,
            this.hollow,
            this.weight,
            this.detail,
            this.qx,
            -this.qy,
            -this.qz,
            this.qw
         );
      }

      float[] bounds() {
         if (this.kind == 0) {
            return new float[]{
               Math.min(this.ax, this.bx) - this.r,
               Math.min(this.ay, this.by) - this.r,
               Math.min(this.az, this.bz) - this.r,
               Math.max(this.ax, this.bx) + this.r,
               Math.max(this.ay, this.by) + this.r,
               Math.max(this.az, this.bz) + this.r
            };
         } else {
            float[] var1 = j.rotation(this.qx, this.qy, this.qz, this.qw);
            float[] var2 = new float[6];

            for (int var3 = 0; var3 < 3; var3++) {
               float var4 = (float)Math.sqrt(j.sq(var1[var3 * 3] * this.bx) + j.sq(var1[var3 * 3 + 1] * this.by) + j.sq(var1[var3 * 3 + 2] * this.bz));
               float var5 = var3 == 0 ? this.ax : (var3 == 1 ? this.ay : this.az);
               var2[var3] = var5 - var4;
               var2[var3 + 3] = var5 + var4;
            }

            return var2;
         }
      }
   }

   public record o(int part, float x, float y, float z, float size, boolean ring) {
   }

   public record p(int partA, float ax, float ay, float az, int partB, float bx, float by, float bz) {
   }

   private static final class q {
      final List<j.e> solids = new ArrayList<>();
      int part;
      int detail;

      j.q on(int var1) {
         this.part = var1;
         return this;
      }

      j.q detail(int var1) {
         this.detail = var1;
         return this;
      }

      void capsule(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
         this.solids.add(new j.e(0, this.part, var1, var2, var3, var4, var5, var6, var7, var8, var9, this.detail, 0.0F, 0.0F, 0.0F, 1.0F));
      }

      void capsule(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.capsule(var1, var2, var3, var4, var5, var6, var7, 0.0F, var8);
      }

      void ellipsoid(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11) {
         float[] var12 = j.quaternion(var7, var8, var9);
         this.solids.add(new j.e(1, this.part, var1, var2, var3, var4, var5, var6, 0.0F, var10, var11, this.detail, var12[0], var12[1], var12[2], var12[3]));
      }

      void ellipsoid(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.ellipsoid(var1, var2, var3, var4, var5, var6, 0.0F, 0.0F, 0.0F, var7, var8);
      }

      void chain(float var1, float var2, float... var3) {
         for (byte var4 = 0; var4 + 5 < var3.length; var4 += 3) {
            this.capsule(var3[var4], var3[var4 + 1], var3[var4 + 2], var3[var4 + 3], var3[var4 + 4], var3[var4 + 5], var1, var2);
         }
      }
   }
}
