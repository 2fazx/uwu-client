package dev.uwuclient.packages.client.v;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2680;
import net.minecraft.class_638;
import net.minecraft.class_2338.class_2339;

final class u {
   static final int MAX_PACKETS = 64;
   static final int MAX_BITS = 60;
   private static final int PACKETS = 50;
   private static final int BITS = 46;
   private static final double NEAR = 3.0;
   private static final double FAR = 28.0;
   private static final double GONE = 50.0;
   private static final float TRAIL_TIME = 0.55F;
   private static final float TRAIL_MAX = 11.0F;
   static final List<u.z> packets = new ArrayList<>();
   static final List<u.e> bits = new ArrayList<>();
   private static float packetDebt;
   private static float bitDebt;
   private static final class_2339 probe = new class_2339();

   private u() {
   }

   static void clear() {
      packets.clear();
      bits.clear();
   }

   static void update(class_638 var0, double var1, double var3, double var5, float var7, float var8, boolean var9) {
      for (int var10 = packets.size() - 1; var10 >= 0; var10--) {
         u.z var11 = packets.get(var10);
         if (!fly(var0, var11, var8) || distanceSq(var11.x, var11.y, var11.z, var1, var3, var5) > 2500.0) {
            packets.remove(var10);
         }
      }

      for (int var12 = bits.size() - 1; var12 >= 0; var12--) {
         u.e var14 = bits.get(var12);
         var14.age += var8;
         var14.y = var14.y + var14.rise * var8;
         var14.spin = var14.spin + var14.spinSpeed * var8;
         if (var14.age >= var14.life || distanceSq(var14.x, var14.y, var14.z, var1, var3, var5) > 2500.0) {
            bits.remove(var12);
         }
      }

      if (!var9) {
         packetDebt = 0.0F;
         bitDebt = 0.0F;
      } else {
         ThreadLocalRandom var13 = ThreadLocalRandom.current();
         packetDebt = Math.min(packetDebt + var8 * 16.0F, 3.0F);

         while (packetDebt >= 1.0F && packets.size() < 50) {
            packetDebt--;
            spawnPacket(var0, var1, var3, var5, var7, var13);
         }

         bitDebt = Math.min(bitDebt + var8 * 18.0F, 3.0F);

         while (bitDebt >= 1.0F && bits.size() < 46) {
            bitDebt--;
            spawnBit(var0, var1, var3, var5, var13);
         }
      }
   }

   static void burst(class_638 var0, double var1, double var3, double var5) {
      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      int var8 = (int)Math.floor(var1);
      int var9 = (int)Math.floor(var3);
      int var10 = (int)Math.floor(var5);
      int[][] var11 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}};

      for (int[] var15 : var11) {
         for (int var16 = 0; var16 < 2 && packets.size() < 64; var16++) {
            int var17 = var15[0] == 0 ? var7.nextInt(-2, 3) : 0;
            int var18 = var15[2] == 0 ? var7.nextInt(-2, 3) : 0;
            int var19 = var15[1] == 0 ? var7.nextInt(0, 3) : 0;
            int var20 = var8 + var17 + var15[0];
            int var21 = var9 + var19 + var15[1];
            int var22 = var10 + var18 + var15[2];
            if (open(var0, var20, var21, var22)) {
               u.z var23 = packet(var20 + 0.5, var21 + 0.5, var22 + 0.5, var15[0], var15[1], var15[2], var7);
               var23.speed = 20.0F + var7.nextFloat() * 8.0F;
               var23.reach = 18.0 + var7.nextDouble() * 24.0;
               packets.add(var23);
            }
         }
      }
   }

   private static void spawnPacket(class_638 var0, double var1, double var3, double var5, float var7, ThreadLocalRandom var8) {
      for (int var9 = 0; var9 < 4; var9++) {
         double var10 = var8.nextInt(4) != 0 ? var7 + (var8.nextDouble() - 0.5) * 2.2 : var8.nextDouble() * Math.PI * 2.0;
         double var12 = 3.0 + 25.0 * Math.sqrt(var8.nextDouble());
         int var14 = (int)Math.floor(var1 + Math.cos(var10) * var12);
         int var15 = (int)Math.floor(var5 + Math.sin(var10) * var12);
         int var16 = groundBelow(var0, var14, (int)Math.floor(var3) + 10, var15, 28);
         int var17 = var16 == Integer.MIN_VALUE ? (int)Math.floor(var3) : var16 + 1;
         if (var16 != Integer.MIN_VALUE && var8.nextInt(8) == 0 && open(var0, var14, var17 + 1, var15)) {
            u.z var24 = packet(var14 + 0.5, var17 + 0.5, var15 + 0.5, 0, 1, 0, var8);
            var24.speed = 26.0F + var8.nextFloat() * 14.0F;
            var24.reach = 60.0 + var8.nextDouble() * 40.0;
            var24.size *= 1.25F;
            packets.add(var24);
            return;
         }

         int[] var18 = new int[]{0, 0, 1, 1, 2, 3, 5, 8};
         int var19 = var17 + var18[var8.nextInt(var18.length)];
         if (open(var0, var14, var19, var15)) {
            int var20 = 0;
            int var21 = 0;
            int var22 = 0;
            int var23 = var8.nextInt(10);
            if (var23 < 4) {
               var20 = var8.nextBoolean() ? 1 : -1;
            } else if (var23 < 8) {
               var22 = var8.nextBoolean() ? 1 : -1;
            } else {
               var21 = var23 == 8 ? 1 : -1;
            }

            if (open(var0, var14 + var20, var19 + var21, var15 + var22)) {
               packets.add(packet(var14 + 0.5, var19 + 0.5, var15 + 0.5, var20, var21, var22, var8));
               return;
            }
         }
      }
   }

   private static u.z packet(double var0, double var2, double var4, int var6, int var7, int var8, ThreadLocalRandom var9) {
      u.z var10 = new u.z();
      var10.x = var0;
      var10.y = var2;
      var10.z = var4;
      var10.dx = var6;
      var10.dy = var7;
      var10.dz = var8;
      var10.speed = 6.0F + var9.nextFloat() * 10.0F;
      var10.reach = 14.0 + var9.nextDouble() * 40.0;
      var10.size = 0.08F + var9.nextFloat() * 0.05F;
      var10.tint = var9.nextInt(7) == 0 ? 1.0F : 0.0F;
      var10.turns[0] = var0;
      var10.turns[1] = var2;
      var10.turns[2] = var4;
      var10.turnCount = 1;
      return var10;
   }

   private static boolean fly(class_638 var0, u.z var1, float var2) {
      var1.age += var2;
      float var3 = Math.min(var1.speed * 0.55F, 11.0F);
      if (var1.stopped >= 0.0F) {
         var1.stopped += var2;
         var1.trail = Math.max(0.0F, var1.trail - var1.speed * var2);
         return var1.trail > 0.0F || var1.stopped < 0.15F;
      } else {
         var1.trail = Math.min(var3, var1.trail + var1.speed * var2);
         double var4 = var1.speed * var2;
         ThreadLocalRandom var6 = ThreadLocalRandom.current();
         int var7 = 0;

         while (var4 > 1.0E-6 && var7++ < 16) {
            double var8 = var1.dx != 0 ? var1.x : (var1.dy != 0 ? var1.y : var1.z);
            int var10 = var1.dx + var1.dy + var1.dz;
            double var11 = var10 > 0 ? Math.floor(var8 - 0.5 + 1.0E-6) + 1.5 : Math.ceil(var8 - 0.5 - 1.0E-6) - 0.5;
            double var13 = Math.abs(var11 - var8);
            if (var13 > var4) {
               move(var1, var4 * var10);
               var1.reach -= var4;
               break;
            }

            move(var1, var13 * var10);
            var1.reach -= var13;
            var4 -= var13;
            if (var1.reach <= 0.0) {
               var1.stopped = 0.0F;
               return true;
            }

            int var15 = (int)Math.floor(var1.x);
            int var16 = (int)Math.floor(var1.y);
            int var17 = (int)Math.floor(var1.z);
            boolean var18 = !open(var0, var15 + var1.dx, var16 + var1.dy, var17 + var1.dz);
            if ((var18 || var6.nextFloat() < 0.14F) && !turn(var0, var1, var15, var16, var17, var6) && var18) {
               var1.stopped = 0.0F;
               return true;
            }
         }

         return true;
      }
   }

   private static void move(u.z var0, double var1) {
      var0.x = var0.x + var0.dx * var1;
      var0.y = var0.y + var0.dy * var1;
      var0.z = var0.z + var0.dz * var1;
   }

   private static boolean turn(class_638 var0, u.z var1, int var2, int var3, int var4, ThreadLocalRandom var5) {
      int[][] var6 = new int[4][];
      int var7 = 0;
      int[][] var8 = new int[][]{{1, 0, 0}, {-1, 0, 0}, {0, 0, 1}, {0, 0, -1}, {0, 1, 0}, {0, -1, 0}};

      for (int[] var12 : var8) {
         boolean var13 = var12[0] * var1.dx + var12[1] * var1.dy + var12[2] * var1.dz == 0;
         if (var13 && (var12[1] == 0 || var5.nextInt(3) == 0) && open(var0, var2 + var12[0], var3 + var12[1], var4 + var12[2]) && var7 < 4) {
            var6[var7++] = var12;
         }
      }

      if (var7 == 0) {
         return false;
      } else {
         int[] var14 = var6[var5.nextInt(var7)];
         var1.dx = var14[0];
         var1.dy = var14[1];
         var1.dz = var14[2];
         System.arraycopy(var1.turns, 0, var1.turns, 3, 6);
         var1.turns[0] = var2 + 0.5;
         var1.turns[1] = var3 + 0.5;
         var1.turns[2] = var4 + 0.5;
         var1.turnCount = Math.min(var1.turnCount + 1, 3);
         return true;
      }
   }

   private static void spawnBit(class_638 var0, double var1, double var3, double var5, ThreadLocalRandom var7) {
      for (int var8 = 0; var8 < 3; var8++) {
         double var9 = var7.nextDouble() * Math.PI * 2.0;
         double var11 = 1.5 + 16.0 * Math.sqrt(var7.nextDouble());
         int var13 = (int)Math.floor(var1 + Math.cos(var9) * var11);
         int var14 = (int)Math.floor(var5 + Math.sin(var9) * var11);
         int var15 = groundBelow(var0, var13, (int)Math.floor(var3) + 4, var14, 14);
         if (var15 != Integer.MIN_VALUE) {
            u.e var16 = new u.e();
            var16.x = var13 + 0.1 + var7.nextDouble() * 0.8;
            var16.y = var15 + 1.02 + var7.nextDouble() * 0.3;
            var16.z = var14 + 0.1 + var7.nextDouble() * 0.8;
            var16.rise = 0.25F + var7.nextFloat() * 0.55F;
            var16.size = 0.035F + var7.nextFloat() * 0.045F;
            var16.spin = var7.nextFloat() * 6.28F;
            var16.spinSpeed = (var7.nextBoolean() ? 1.0F : -1.0F) * (0.8F + var7.nextFloat() * 1.6F);
            var16.life = 2.2F + var7.nextFloat() * 2.8F;
            var16.tint = var7.nextInt(5) == 0 ? 1.0F : 0.0F;
            bits.add(var16);
            return;
         }
      }
   }

   private static int groundBelow(class_638 var0, int var1, int var2, int var3, int var4) {
      for (int var5 = 0; var5 < var4; var5++) {
         int var6 = var2 - var5;
         if (!open(var0, var1, var6, var3) && open(var0, var1, var6 + 1, var3)) {
            return var6;
         }
      }

      return Integer.MIN_VALUE;
   }

   private static boolean open(class_638 var0, int var1, int var2, int var3) {
      probe.method_10103(var1, var2, var3);
      if (!var0.method_8477(probe)) {
         return false;
      } else {
         class_2680 var4 = var0.method_8320(probe);
         return var4.method_26215() || var4.method_26220(var0, probe).method_1110() && var4.method_26227().method_15769();
      }
   }

   private static double distanceSq(double var0, double var2, double var4, double var6, double var8, double var10) {
      return (var0 - var6) * (var0 - var6) + (var2 - var8) * (var2 - var8) + (var4 - var10) * (var4 - var10);
   }

   static void trail(u.z var0, double[] var1) {
      var1[0] = var0.x;
      var1[1] = var0.y;
      var1[2] = var0.z;
      double var2 = var0.trail;
      double var4 = var0.x;
      double var6 = var0.y;
      double var8 = var0.z;
      int var10 = 1;

      for (int var11 = 0; var11 < var0.turnCount && var10 < 3 && var2 > 0.0; var11++) {
         double var12 = var0.turns[var11 * 3];
         double var14 = var0.turns[var11 * 3 + 1];
         double var16 = var0.turns[var11 * 3 + 2];
         double var18 = Math.sqrt(distanceSq(var12, var14, var16, var4, var6, var8));
         if (var18 >= var2) {
            double var20 = var2 / var18;
            var4 += (var12 - var4) * var20;
            var6 += (var14 - var6) * var20;
            var8 += (var16 - var8) * var20;
            var2 = 0.0;
         } else {
            var4 = var12;
            var6 = var14;
            var8 = var16;
            var2 -= var18;
         }

         var1[var10 * 3] = var4;
         var1[var10 * 3 + 1] = var6;
         var1[var10 * 3 + 2] = var8;
         var10++;
      }

      for (int var22 = var10; var22 < 3; var22++) {
         var1[var22 * 3] = var1[(var10 - 1) * 3];
         var1[var22 * 3 + 1] = var1[(var10 - 1) * 3 + 1];
         var1[var22 * 3 + 2] = var1[(var10 - 1) * 3 + 2];
      }
   }

static final class e {
      double x;
      double y;
      double z;
      float rise;
      float size;
      float spin;
      float spinSpeed;
      float age;
      float life;
      float tint;

}

   static final class z {
      double x;
      double y;
      double z;
      int dx;
      int dy;
      int dz;
      float speed;
      double reach;
      final double[] turns = new double[9];
      int turnCount;
      float age;
      float stopped = -1.0F;
      float size;
      float tint;
      float trail;

}
}
