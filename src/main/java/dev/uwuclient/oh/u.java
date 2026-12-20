package dev.uwuclient.oh;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SplittableRandom;

final class u {
   static final byte LOG_Y = 0;
   static final byte LOG_X = 1;
   static final byte LOG_Z = 2;
   static final byte LEAF = 3;
   static final byte SAPLING = 4;
   static final byte PETALS = 5;
   static final byte LITTER = 6;
   static final byte FERN = 7;
   final long seed;
   final String style;
   final boolean winter;
   private final int[] snowman;
   u.c christmas;
   final List<u.w> lights = new ArrayList<>();
   float starX;
   float starY;
   float starZ;
   float starBirth = -1.0F;
   final List<u.c> trees = new ArrayList<>();
   final Map<Long, u.h> blocks = new HashMap<>();
   final List<u.h> ground = new ArrayList<>();
   float lastBirth;
   static final int CHRISTMAS_HEIGHT = 12;
   private static final int[] GARLAND = new int[]{16732004, 16761421, 12884991, 16772040, 8836863};
   private static final int FAIRY = 16768416;

   u(v var1, long var2, String var4, boolean var5) {
      this.seed = var2;
      this.style = var4;
      this.winter = var5;
      SplittableRandom var6 = new SplittableRandom(var2);
      dev.uwuclient.oh.w var7 = new dev.uwuclient.oh.w(var2 ^ 25214903917L);
      float var8 = var6.nextFloat();
      int[] var9 = var5 ? var1.christmasSpot() : null;
      this.snowman = var5 ? var1.snowmanSpot() : null;

      for (int[] var11 : var1.treeSpots) {
         int var12 = var11[0];
         int var13 = var11[1];
         float var14 = (float)Math.sqrt(var12 * var12 + var13 * var13);
         float var15 = var7.fbm(var12 * 0.045F, var13 * 0.045F, 2) * 0.5F + 0.5F;
         boolean var16 = var9 != null && var12 == var9[0] && var13 == var9[1];
         if (!var16) {
            if (var14 < 17.0F
               || var9 != null && (var12 - var9[0]) * (var12 - var9[0]) + (var13 - var9[1]) * (var13 - var9[1]) < 40
               || this.snowman != null && (var12 - this.snowman[0]) * (var12 - this.snowman[0]) + (var13 - this.snowman[1]) * (var13 - this.snowman[1]) < 16) {
               continue;
            }

            float var17 = var14 < 24.0F ? 0.16F : 0.06F + 0.6F * v.smooth(0.38F, 0.68F, var15);
            if (var6.nextFloat() > var17) {
               continue;
            }
         }

         int var29 = var1.heightAt(var12, var13);
         u.a var18 = var16 ? u.a.SPRUCE : this.species(var1, var6, var12, var13, var29, var8);
         float var19 = 0.12F + var14 * 0.017F + var6.nextFloat() * 0.38F;
         u.c var20 = new u.c(var12, var29 + 1, var13, var18, var19);
         this.grow(var1, var20, new SplittableRandom(var6.nextLong()), var16);
         if (!var20.parts.isEmpty()) {
            this.trees.add(var20);
            if (var16) {
               this.christmas = var20;
            }
         }
      }

      for (u.c var24 : this.trees) {
         this.feet(var1, var24, new SplittableRandom(var2 ^ var24.x * 341873128712L + var24.z * 132897987541L));
      }

      for (u.c var25 : this.trees) {
         for (u.h var28 : var25.parts) {
            this.lastBirth = Math.max(this.lastBirth, var28.birth);
         }
      }

      for (u.h var26 : this.ground) {
         this.lastBirth = Math.max(this.lastBirth, var26.birth);
      }

      if (var5) {
         this.decorate(new SplittableRandom(var2 ^ 9490L));
      }
   }

   u.c plant(v var1, int var2, int var3, float var4) {
      if (v.inside(var2, var3) && var1.surface[v.index(var2, var3)] == 0) {
         for (u.c var6 : this.trees) {
            int var7 = var6.x - var2;
            int var8 = var6.z - var3;
            if (var7 * var7 + var8 * var8 < 9) {
               return null;
            }
         }

         SplittableRandom var10 = new SplittableRandom(this.seed ^ var2 * -7046029254386353131L + var3 * -4417276706812531889L + this.trees.size());
         int var11 = var1.heightAt(var2, var3);
         u.c var12 = new u.c(var2, var11 + 1, var3, this.species(var1, var10, var2, var3, var11, 0.37F), var4);
         this.grow(var1, var12, new SplittableRandom(var10.nextLong()), false);
         if (var12.parts.isEmpty()) {
            return null;
         } else {
            this.trees.add(var12);
            this.feet(var1, var12, new SplittableRandom(var10.nextLong()));

            for (u.h var9 : var12.parts) {
               this.lastBirth = Math.max(this.lastBirth, var9.birth);
            }

            return var12;
         }
      } else {
         return null;
      }
   }

   private u.a species(v var1, SplittableRandom var2, int var3, int var4, int var5, float var6) {
      float var7 = var2.nextFloat();
      if (this.winter && this.style.equals("Mixed")) {
         return var7 < 0.07F ? u.a.TALL_BIRCH : (var7 < 0.24F ? u.a.BIRCH : u.a.SPRUCE);
      } else {
         String var8 = this.style;
         switch (var8) {
            case "Oak":
               return var7 < 0.16F ? u.a.FANCY_OAK : u.a.OAK;
            case "Birch":
               return var7 < 0.1F ? u.a.OAK : (var7 < 0.3F ? u.a.TALL_BIRCH : u.a.BIRCH);
            case "Cherry":
               return u.a.CHERRY;
            case "Spruce":
               return var7 < 0.08F ? u.a.BIRCH : u.a.SPRUCE;
            default:
               if (var5 >= 73 && var7 < 0.8F) {
                  return u.a.SPRUCE;
               } else {
                  float var10 = (float)(Math.atan2(var4, var3) / (Math.PI * 2)) + 0.5F + var6 + var1.noise.noise(var3 * 0.04F, var4 * 0.04F + 200.0F) * 0.08F;
                  int var11 = Math.floorMod((int)Math.floor(var10 * 4.0F), 4);

                  return switch (var11) {
                     case 0 -> var7 < 0.18F ? u.a.FANCY_OAK : u.a.OAK;
                     case 1 -> var7 < 0.25F ? u.a.TALL_BIRCH : u.a.BIRCH;
                     case 2 -> var7 < 0.85F ? u.a.CHERRY : u.a.BIRCH;
                     default -> var7 < 0.45F ? u.a.OAK : (var7 < 0.6F ? u.a.FANCY_OAK : u.a.BIRCH);
                  };
               }
         }
      }
   }

   private void grow(v var1, u.c var2, SplittableRandom var3, boolean var4) {
      u.q var5 = new u.q();
      if (var4) {
         christmasTree(var5);
      } else {
         switch (var2.species) {
            case OAK:
               blobTree(var5, var3, 4 + var3.nextInt(3));
               break;
            case FANCY_OAK:
               fancyOak(var5, var3);
               break;
            case BIRCH:
               blobTree(var5, var3, 5 + var3.nextInt(3));
               break;
            case TALL_BIRCH:
               blobTree(var5, var3, 8 + var3.nextInt(3));
               break;
            case CHERRY:
               cherry(var5, var3);
               break;
            case SPRUCE:
               spruce(var5, var3);
         }
      }

      u.h var6 = new u.h(var2.x, var2.y, var2.z, (byte)4, var2);
      var6.birth = var2.delay;
      var2.parts.add(var6);
      float var7 = var2.delay + 0.42F;
      float var8 = var7;

      for (int[] var10 : var5.logs) {
         int var11 = var2.x + var10[0];
         int var12 = var2.y + var10[1];
         int var13 = var2.z + var10[2];
         if (var12 > var1.heightAt(var11, var13) || var10[0] == 0 && var10[2] == 0) {
            long var14 = pack(var11, var12, var13);
            u.h var16 = this.blocks.get(var14);
            if (var16 == null || !var16.log()) {
               if (var16 != null) {
                  var16.tree.parts.remove(var16);
               }

               u.h var17 = new u.h(var11, var12, var13, (byte)var10[3], var2);
               var17.birth = var7 + var10[4] * 0.068F;
               var8 = Math.max(var8, var17.birth);
               var2.parts.add(var17);
               this.blocks.put(var14, var17);
            }
         }
      }

      float var27 = var8;
      float var28 = 0.0F;
      float var29 = 0.0F;
      float var30 = 0.0F;
      int var31 = 0;

      for (int[] var15 : var5.leaves) {
         int var35 = var2.x + var15[0];
         int var37 = var2.y + var15[1];
         int var18 = var2.z + var15[2];
         if (var37 > var1.heightAt(var35, var18)) {
            long var19 = pack(var35, var37, var18);
            if (!this.blocks.containsKey(var19)) {
               float var21 = Float.MAX_VALUE;

               for (int[] var23 : var5.crowns) {
                  float var24 = var15[0] - var23[0];
                  float var25 = var15[1] - var23[1];
                  float var26 = var15[2] - var23[2];
                  var21 = Math.min(var21, var24 * var24 + var25 * var25 * 1.6F + var26 * var26);
               }

               u.h var38 = new u.h(var35, var37, var18, (byte)3, var2);
               var38.birth = var8 + 0.02F + (float)Math.sqrt(var21) * 0.058F + var3.nextFloat() * 0.07F;
               var27 = Math.max(var27, var38.birth);
               var2.parts.add(var38);
               this.blocks.put(var19, var38);
               var28 += var35;
               var29 += var37;
               var30 += var18;
               var31++;
            }
         }
      }

      var2.done = var27;
      if (var31 > 0) {
         var2.crownX = var28 / var31 + 0.5F;
         var2.crownY = var29 / var31 + 0.5F;
         var2.crownZ = var30 / var31 + 0.5F;
         float var33 = 0.0F;

         for (u.h var36 : var2.parts) {
            if (var36.type == 3) {
               var33 = Math.max(var33, Math.abs(var36.x + 0.5F - var2.crownX) + Math.abs(var36.z + 0.5F - var2.crownZ));
            }
         }

         var2.crownRadius = Math.max(1.5F, var33 * 0.7F);
      }
   }

   private void feet(v var1, u.c var2, SplittableRandom var3) {
      byte var4;
      float var5;
      float var6;
      if (this.winter) {
         if (var2.species != u.a.SPRUCE || var2 == this.christmas) {
            return;
         }

         var4 = 7;
         var5 = 3.0F;
         var6 = 0.1F;
      } else {
         switch (var2.species) {
            case CHERRY:
               var4 = 5;
               var5 = 4.2F;
               var6 = 0.5F;
               break;
            case SPRUCE:
               var4 = 7;
               var5 = 3.0F;
               var6 = 0.22F;
               break;
            default:
               var4 = 6;
               var5 = 3.0F;
               var6 = 0.24F;
         }
      }

      int var7 = (int)Math.ceil(var5);

      for (int var8 = -var7; var8 <= var7; var8++) {
         for (int var9 = -var7; var9 <= var7; var9++) {
            if (!(var9 * var9 + var8 * var8 > var5 * var5) && !(var3.nextFloat() > var6)) {
               int var10 = var2.x + var9;
               int var11 = var2.z + var8;
               if (v.inside(var10, var11) && (this.snowman == null || Math.abs(var10 - this.snowman[0]) > 1 || Math.abs(var11 - this.snowman[1]) > 1)) {
                  int var12 = v.index(var10, var11);
                  int var13 = var1.height[var12];
                  if (var1.surface[var12] == 0
                     && var1.plant[var12] == 0
                     && Math.abs(var13 + 1 - var2.y) <= 2
                     && !this.blocks.containsKey(pack(var10, var13 + 1, var11))) {
                     u.h var14 = new u.h(var10, var13 + 1, var11, var4, var2);
                     var14.birth = var2.done * 0.82F + var3.nextFloat() * 0.45F + (float)Math.sqrt(var9 * var9 + var8 * var8) * 0.05F;
                     this.ground.add(var14);
                     this.blocks.put(pack(var10, var13 + 1, var11), var14);
                  }
               }
            }
         }
      }
   }

   private static void blobTree(u.q var0, SplittableRandom var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         var0.log(0, var3, 0, (byte)0, var3);
      }

      var0.crown(0, var2 - 1, 0);

      for (int var9 = var2 - 3; var9 <= var2; var9++) {
         int var4 = var9 - var2;
         int var5 = var4 >= -1 ? 1 : 2;

         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               boolean var8 = Math.abs(var6) == var5 && Math.abs(var7) == var5;
               if (!var8 || var4 != 0 && !(var1.nextFloat() < 0.5F)) {
                  var0.leaf(var6, var9, var7);
               }
            }
         }
      }
   }

   private static void fancyOak(u.q var0, SplittableRandom var1) {
      int var2 = 7 + var1.nextInt(4);

      for (int var3 = 0; var3 < var2; var3++) {
         var0.log(0, var3, 0, (byte)0, var3);
      }

      var0.blob(var1, 0, var2, 0, 2.7F, 1.9F);
      var0.crown(0, var2, 0);
      int var13 = 2 + var1.nextInt(3);
      float var4 = var1.nextFloat() * (float) (Math.PI * 2);

      for (int var5 = 0; var5 < var13; var5++) {
         float var6 = var4 + var5 * (float) (Math.PI * 2) / var13 + (var1.nextFloat() - 0.5F) * 0.8F;
         int var7 = (int)(var2 * 0.45F) + var1.nextInt(Math.max(1, var2 / 3));
         float var8 = 2.6F + var1.nextFloat() * 1.8F;
         float var9 = 1.4F + var1.nextFloat() * 1.6F;
         int var10 = Math.round((float)Math.cos(var6) * var8);
         int var11 = Math.round((float)Math.sin(var6) * var8);
         int var12 = Math.round(var7 + var9);
         var0.branch(0, var7, 0, var10, var12, var11, var7);
         var0.blob(var1, var10, var12, var11, 2.2F, 1.5F);
         var0.crown(var10, var12, var11);
      }
   }

   private static void spruce(u.q var0, SplittableRandom var1) {
      int var2 = 7 + var1.nextInt(4);

      for (int var3 = 0; var3 < var2; var3++) {
         var0.log(0, var3, 0, (byte)0, var3);
      }

      var0.crown(0, var2, 0);
      int[] var11 = new int[]{0, 1, 1, 2, 1, 2, 3, 2, 3, 2, 3, 3};
      int var4 = 2 + var1.nextInt(2);
      int var5 = var2;

      for (int var6 = 0; var5 >= var4 && var6 < var11.length; var6++) {
         int var7 = var11[var6];

         for (int var8 = -var7; var8 <= var7; var8++) {
            for (int var9 = -var7; var9 <= var7; var9++) {
               int var10 = var8 * var8 + var9 * var9;
               if (!(var10 > var7 * var7 + var7 * 0.5F)
                  && (var7 < 2 || Math.abs(var8) != var7 || Math.abs(var9) != var7)
                  && (var7 != 3 || var10 < 9 || !(var1.nextFloat() < 0.35F))) {
                  var0.leaf(var8, var5, var9);
               }
            }
         }

         var5--;
      }

      var0.leaf(0, var2 + 1, 0);
   }

   private static void christmasTree(u.q var0) {
      byte var1 = 12;

      for (int var2 = 0; var2 < var1; var2++) {
         var0.log(0, var2, 0, (byte)0, var2);
      }

      var0.crown(0, var1, 0);
      int[] var9 = new int[]{0, 1, 1, 2, 1, 2, 3, 2, 3, 4, 3, 4};
      int var3 = var1;

      for (int var4 = 0; var3 >= 1 && var4 < var9.length; var4++) {
         int var5 = var9[var4];

         for (int var6 = -var5; var6 <= var5; var6++) {
            for (int var7 = -var5; var7 <= var5; var7++) {
               int var8 = var6 * var6 + var7 * var7;
               if (!(var8 > var5 * var5 + var5 * 0.5F) && (var5 < 2 || Math.abs(var6) != var5 || Math.abs(var7) != var5)) {
                  var0.leaf(var6, var3, var7);
               }
            }
         }

         var3--;
      }

      var0.leaf(0, var1 + 1, 0);
   }

   private void decorate(SplittableRandom var1) {
      u.c var2 = this.christmas;
      if (var2 != null) {
         float var3 = var2.x + 0.5F;
         float var4 = var2.z + 0.5F;
         float var5 = 2.7F;
         ArrayList<float[]> var6 = new ArrayList();

         for (u.h var8 : var2.parts) {
            if (var8.type == 3 && var8.y >= var2.y + 1) {
               for (int var9 = 0; var9 < 4; var9++) {
                  float[] var10 = this.outside(var8, var9, var1);
                  if (var10 != null) {
                     float var11 = (float)(Math.atan2(var10[2] - var4, var10[0] - var3) / (Math.PI * 2));
                     float var12 = (var10[1] - var2.y) / var5 + var11;
                     float var13 = var12 - (float)Math.floor(var12);
                     boolean var14 = var13 < 0.2F;
                     if (var14 || var1.nextFloat() < 0.09F) {
                        var6.add(new float[]{var10[0], var10[1], var10[2], var14 ? var12 : -1.0F});
                     }
                  }
               }
            }
         }

         var6.sort((var0, var1x) -> Float.compare(var0[3] < 0.0F ? 1000000.0F + var0[1] : var0[3], var1x[3] < 0.0F ? 1000000.0F + var1x[1] : var1x[3]));
         float var22 = var2.done + 0.45F;
         int var24 = 0;
         int var26 = 0;

         for (float[] var29 : var6) {
            boolean var30 = var29[3] >= 0.0F;
            int var31 = var30 ? GARLAND[var26++ % GARLAND.length] : (var1.nextFloat() < 0.5F ? 16772040 : 16761421);
            this.lights.add(new u.w(var29[0], var29[1], var29[2], var31, var30 ? var29[3] : var1.nextFloat() * 8.0F, var22 + var24++ * 0.022F));
         }

         this.starX = var3;
         this.starY = var2.y + 12 + 2.6F;
         this.starZ = var4;
         this.starBirth = var22 + var24 * 0.022F + 0.25F;
         this.lastBirth = Math.max(this.lastBirth, this.starBirth);
      }

      ArrayList<u.c> var15 = new ArrayList<>();

      for (u.c var18 : this.trees) {
         float var20 = (float)Math.sqrt(var18.x * var18.x + var18.z * var18.z);
         if (var18 != var2 && var18.species == u.a.SPRUCE && var20 < 34.0F) {
            var15.add(var18);
         }
      }

      var15.sort((var0, var1x) -> Integer.compare(var0.x * var0.x + var0.z * var0.z, var1x.x * var1x.x + var1x.z * var1x.z));

      for (int var17 = 0; var17 < Math.min(6, var15.size()); var17++) {
         u.c var19 = (u.c)var15.get(var17);

         for (u.h var23 : var19.parts) {
            if (var23.type == 3) {
               for (int var25 = 0; var25 < 4; var25++) {
                  if (!(var1.nextFloat() > 0.16F)) {
                     float[] var27 = this.outside(var23, var25, var1);
                     if (var27 != null) {
                        this.lights.add(new u.w(var27[0], var27[1], var27[2], 16768416, var1.nextFloat() * 8.0F, var19.done + 0.3F + var1.nextFloat() * 0.7F));
                     }
                  }
               }
            }
         }
      }
   }

   private float[] outside(u.h var1, int var2, SplittableRandom var3) {
      int var4 = var2 == 2 ? -1 : (var2 == 3 ? 1 : 0);
      int var5 = var2 == 0 ? -1 : (var2 == 1 ? 1 : 0);
      u.h var6 = this.blocks.get(pack(var1.x + var4, var1.y, var1.z + var5));
      if (var6 == null || !var6.log() && var6.type != 3) {
         float var7 = (var3.nextFloat() - 0.5F) * 0.6F;
         float var8 = (var3.nextFloat() - 0.5F) * 0.6F;
         float var9 = var1.x + 0.5F + var4 * 0.56F + (var5 != 0 ? var7 : 0.0F);
         float var10 = var1.z + 0.5F + var5 * 0.56F + (var4 != 0 ? var7 : 0.0F);
         return new float[]{var9, var1.y + 0.5F + var8, var10};
      } else {
         return null;
      }
   }

   private static void cherry(u.q var0, SplittableRandom var1) {
      int var2 = 2 + var1.nextInt(2);

      for (int var3 = 0; var3 < var2; var3++) {
         var0.log(0, var3, 0, (byte)0, var3);
      }

      int var20 = var1.nextFloat() < 0.35F ? 3 : 2;
      float var4 = var1.nextFloat() * (float) (Math.PI * 2);

      for (int var5 = 0; var5 < var20; var5++) {
         float var6 = var4 + var5 * (float) (Math.PI * 2) / var20 + (var1.nextFloat() - 0.5F) * 0.6F;
         int var7 = 3 + var1.nextInt(2);
         int var8 = Math.round((float)Math.cos(var6) * var7 * 0.95F);
         int var9 = Math.round((float)Math.sin(var6) * var7 * 0.95F);
         int var10 = var2 - 1 + Math.round(var7 * 0.9F);
         var0.branch(0, var2 - 1, 0, var8, var10, var9, var2 - 1);
         int var11 = var10 + 1;
         var0.crown(var8, var11, var9);
         float[] var12 = new float[]{3.0F, 3.8F, 3.5F, 2.2F};

         for (int var13 = 0; var13 < var12.length; var13++) {
            int var14 = var13 - 1;
            float var15 = var12[var13] - var1.nextFloat() * 0.3F;
            int var16 = (int)Math.ceil(var15);

            for (int var17 = -var16; var17 <= var16; var17++) {
               for (int var18 = -var16; var18 <= var16; var18++) {
                  float var19 = (float)Math.sqrt(var17 * var17 + var18 * var18);
                  if (!(var19 > var15)
                     && (var14 < 0 ? !(var19 < var15 - 1.3F) && !(var1.nextFloat() < 0.55F) : !(var19 > var15 - 0.8F) || !(var1.nextFloat() < 0.35F))) {
                     var0.leaf(var8 + var17, var11 + var14, var9 + var18);
                  }
               }
            }
         }
      }
   }

   static long pack(int var0, int var1, int var2) {
      return (long)(var0 & 67108863) << 38 | (long)(var2 & 67108863) << 12 | var1 & 4095;
   }

   static enum a {
      OAK,
      FANCY_OAK,
      BIRCH,
      TALL_BIRCH,
      CHERRY,
      SPRUCE;
   }

   static final class c {
      final int x;
      final int y;
      final int z;
      final u.a species;
      final float delay;
      final List<u.h> parts = new ArrayList<>();
      final List<int[]> crowns = new ArrayList<>();
      float done;
      float crownX;
      float crownY;
      float crownZ;
      float crownRadius;

      c(int var1, int var2, int var3, u.a var4, float var5) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.species = var4;
         this.delay = var5;
      }

      boolean cherry() {
         return this.species == u.a.CHERRY;
      }
   }

   static final class h {
      final int x;
      final int y;
      final int z;
      final byte type;
      final u.c tree;
      float birth;

      h(int var1, int var2, int var3, byte var4, u.c var5) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.type = var4;
         this.tree = var5;
      }

      boolean log() {
         return this.type <= 2;
      }
   }

   private static final class q {
      final List<int[]> logs = new ArrayList<>();
      final List<int[]> leaves = new ArrayList<>();
      final List<int[]> crowns = new ArrayList<>();

      void log(int var1, int var2, int var3, byte var4, int var5) {
         this.logs.add(new int[]{var1, var2, var3, var4, var5});
      }

      void leaf(int var1, int var2, int var3) {
         this.leaves.add(new int[]{var1, var2, var3});
      }

      void crown(int var1, int var2, int var3) {
         this.crowns.add(new int[]{var1, var2, var3});
      }

      void branch(int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
         int var8 = var4 - var1;
         int var9 = var5 - var2;
         int var10 = var6 - var3;
         int var11 = Math.max(Math.abs(var8), Math.max(Math.abs(var9), Math.abs(var10)));
         int var12 = var1;
         int var13 = var2;
         int var14 = var3;

         for (int var15 = 1; var15 <= var11; var15++) {
            int var16 = Math.round(var1 + (float)var8 * var15 / var11);
            int var17 = Math.round(var2 + (float)var9 * var15 / var11);
            int var18 = Math.round(var3 + (float)var10 * var15 / var11);
            int var19 = Math.abs(var16 - var12);
            int var20 = Math.abs(var17 - var13);
            int var21 = Math.abs(var18 - var14);
            int var22 = var20 >= var19 && var20 >= var21 ? 0 : (var19 >= var21 ? 1 : 2);
            this.log(var16, var17, var18, (byte)var22, var7 + var15);
            var12 = var16;
            var13 = var17;
            var14 = var18;
         }
      }

      void blob(SplittableRandom var1, int var2, int var3, int var4, float var5, float var6) {
         int var7 = (int)Math.ceil(var5);
         int var8 = (int)Math.ceil(var6);

         for (int var9 = -var8; var9 <= var8; var9++) {
            for (int var10 = -var7; var10 <= var7; var10++) {
               for (int var11 = -var7; var11 <= var7; var11++) {
                  float var12 = (var10 * var10 + var11 * var11) / (var5 * var5) + var9 * var9 / (var6 * var6);
                  if (!(var12 > 1.0F) && (!(var12 > 0.68F) || !(var1.nextFloat() < 0.38F))) {
                     this.leaf(var2 + var10, var3 + var9, var4 + var11);
                  }
               }
            }
         }
      }
   }

   record w(float x, float y, float z, int rgb, float along, float birth) {
   }
}