package dev.uwuclient.oh;

import java.util.SplittableRandom;

final class b {
   static final int GRASS_TINT = 9551193;
   static final int FOLIAGE_TINT = 7842607;
   static final int BIRCH_TINT = 8431445;
   static final int SPRUCE_TINT = 6396257;
   static final int DRY_FOLIAGE_TINT = 11762247;
   static final int WATER_TINT = 4159204;
   static final int LILY_TINT = 2129968;
   static final float WATER_TOP = 63.875F;
   static final int SNOWY_GRASS_TINT = 8434839;
   static final int SNOWY_SPRUCE_TINT = 6332795;

   private b() {
   }

   static i[] terrain(v var0, e var1, boolean var2, boolean var3) {
      i var4 = new i(48000);
      i var5 = new i(2000);
      i.n var6 = var0::solid;
      int[] var7 = var2 && var3 ? var0.snowmanSpot() : null;
      byte var8 = 64;

      for (int var9 = -var8; var9 < var8; var9++) {
         for (int var10 = -var8; var10 < var8; var10++) {
            int var11 = v.index(var10, var9);
            int var12 = var0.height[var11];
            byte var13 = var0.surface[var11];
            boolean var14 = var2 && var12 >= 63;
            var4.face(
               var10,
               var12,
               var9,
               1,
               var14 ? var1.block("snow") : topTexture(var1, var13),
               !var14 && var13 == 0 ? 9551193 : 16777215,
               false,
               var6,
               255,
               0.0F,
               0.0F,
               0.0F,
               0.0F
            );

            for (int var15 = 2; var15 <= 5; var15++) {
               int var16 = var10 + (var15 == 4 ? -1 : (var15 == 5 ? 1 : 0));
               int var17 = var9 + (var15 == 2 ? -1 : (var15 == 3 ? 1 : 0));
               if (v.inside(var16, var17)) {
                  int var18 = var0.height[v.index(var16, var17)];

                  for (int var19 = var18 + 1; var19 <= var12; var19++) {
                     int var20 = var12 - var19;
                     if (var20 == 0 && var13 == 0 && var14) {
                        var4.face(var10, var19, var9, var15, var1.block("grass_block_snow"), 16777215, false, var6, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                     } else if (var20 == 0 && var13 == 0) {
                        var4.face(var10, var19, var9, var15, var1.block("grass_block_side"), 16777215, false, var6, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                        var4.face(var10, var19, var9, var15, var1.block("grass_block_side_overlay"), 9551193, false, var6, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                     } else {
                        float[] var21 = var20 == 0 ? sideTexture(var1, var13) : (var20 < 4 ? var1.block(var13 == 1 ? "sand" : "dirt") : var1.block("stone"));
                        var4.face(var10, var19, var9, var15, var21, 16777215, false, var6, 255, 0.0F, 0.0F, 0.0F, 0.0F);
                     }
                  }
               }
            }

            if (var12 < 63) {
               float[] var22 = var1.block(var2 ? "ice" : "water_still");
               int var24 = var2 ? 16777215 : 4159204;
               int var26 = var2 ? 246 : 255;
               var5.vertex(var10, 63.875F, var9, var22[0], var22[1], var24, var26, 0.0F, 0.0F, 0.0F, 0.0F);
               var5.vertex(var10, 63.875F, var9 + 1, var22[0], var22[3], var24, var26, 0.0F, 0.0F, 0.0F, 0.0F);
               var5.vertex(var10 + 1, 63.875F, var9 + 1, var22[2], var22[3], var24, var26, 0.0F, 0.0F, 0.0F, 0.0F);
               var5.vertex(var10 + 1, 63.875F, var9, var22[2], var22[1], var24, var26, 0.0F, 0.0F, 0.0F, 0.0F);
            }

            if (!var2) {
               plant(var4, var0, var1, var10, var9, var11, var12);
            } else if (var0.plant[var11] == 3 && (var7 == null || var7[0] != var10 || var7[1] != var9)) {
               SplittableRandom var23 = new SplittableRandom(var0.seed ^ var10 * 73428767L + var9 * 912931L);
               float var25 = (var23.nextFloat() - 0.5F) * 0.4F;
               float var27 = (var23.nextFloat() - 0.5F) * 0.4F;
               var4.cross(var10 + var25, var12 + 1, var9 + var27, 1.0F, var1.block("fern"), 8434839, 251, 0.0F);
            }
         }
      }

      if (var7 != null) {
         snowman(var4, var0, var1, var7[0], var7[1]);
      }

      return new i[]{var4, var5};
   }

   private static void snowman(i var0, v var1, e var2, int var3, int var4) {
      float var5 = var3 + 0.5F;
      float var6 = var4 + 0.5F;
      float var7 = var1.heightAt(var3, var4) + 1;
      boolean var8 = Math.abs(var5) > Math.abs(var6);
      int var9 = var8 ? (var5 > 0.0F ? -1 : 1) : 0;
      int var10 = var8 ? 0 : (var6 > 0.0F ? -1 : 1);
      int var11 = -var10;
      float[] var13 = var2.block("snow");
      float[] var14 = var2.block("red_wool");
      float[] var15 = var2.block("white_wool");
      float[] var16 = var2.block("coal_block");
      float[] var17 = var2.block("orange_terracotta");
      float[] var18 = var2.block("spruce_log");
      b.t var19 = (var8x, var9x, var10x, var11x, var12, var13x, var14x) -> {
         float var15x = var5 + var9 * var8x + var11 * var10x;
         float var16x = var5 + var9 * var9x + var11 * var11x;
         float var17x = var6 + var10 * var8x + var9 * var10x;
         float var18x = var6 + var10 * var9x + var9 * var11x;
         var0.texturedBox(
            Math.min(var15x, var16x),
            var7 + var12,
            Math.min(var17x, var18x),
            Math.max(var15x, var16x),
            var7 + var13x,
            Math.max(var17x, var18x),
            var14x,
            16777215,
            255
         );
      };
      var19.box(-0.46F, 0.46F, -0.46F, 0.46F, 0.0F, 0.9F, var13);
      var19.box(-0.35F, 0.35F, -0.35F, 0.35F, 0.9F, 1.58F, var13);
      var19.box(-0.27F, 0.27F, -0.27F, 0.27F, 1.58F, 2.1F, var13);
      var19.box(-0.37F, 0.37F, -0.37F, 0.37F, 1.49F, 1.64F, var14);
      var19.box(0.37F, 0.43F, 0.06F, 0.2F, 1.2F, 1.6F, var14);
      var19.box(-0.29F, 0.29F, -0.29F, 0.29F, 1.98F, 2.2F, var14);
      var19.box(-0.19F, 0.19F, -0.19F, 0.19F, 2.2F, 2.3F, var14);
      var19.box(-0.08F, 0.08F, -0.08F, 0.08F, 2.3F, 2.45F, var15);
      var19.box(0.27F, 0.3F, -0.15F, -0.07F, 1.82F, 1.9F, var16);
      var19.box(0.27F, 0.3F, 0.07F, 0.15F, 1.82F, 1.9F, var16);
      var19.box(0.27F, 0.47F, -0.035F, 0.035F, 1.72F, 1.79F, var17);
      var19.box(0.35F, 0.38F, -0.04F, 0.04F, 1.28F, 1.36F, var16);
      var19.box(0.35F, 0.38F, -0.04F, 0.04F, 1.08F, 1.16F, var16);
      var19.box(0.46F, 0.49F, -0.04F, 0.04F, 0.6F, 0.68F, var16);

      for (byte var20 = -1; var20 <= 1; var20 += 2) {
         float var21 = var20 * 0.33F;
         float var22 = var20 * 0.72F;
         var19.box(-0.03F, 0.03F, Math.min(var21, var22), Math.max(var21, var22), 1.3F, 1.36F, var18);
         float var23 = var20 * 0.66F;
         float var24 = var20 * 0.72F;
         var19.box(-0.03F, 0.03F, Math.min(var23, var24), Math.max(var23, var24), 1.36F, 1.52F, var18);
      }
   }

   private static void plant(i var0, v var1, e var2, int var3, int var4, int var5, int var6) {
      byte var7 = var1.plant[var5];
      if (var7 != 0) {
         SplittableRandom var8 = new SplittableRandom(var1.seed ^ var3 * 73428767L + var4 * 912931L);
         float var9 = (var8.nextFloat() - 0.5F) * 0.4F;
         float var10 = (var8.nextFloat() - 0.5F) * 0.4F;
         float var11 = var3 + var9;
         float var12 = var6 + 1;
         float var13 = var4 + var10;
         switch (var7) {
            case 1:
               var0.cross(var11, var12, var13, 1.0F, var2.block("short_grass"), 9551193, 251, 0.0F);
               break;
            case 2:
               twoTall(var0, var11, var12, var13, var2.block("tall_grass_bottom"), var2.block("tall_grass_top"), 9551193);
               break;
            case 3:
               var0.cross(var11, var12, var13, 1.0F, var2.block("fern"), 9551193, 251, 0.0F);
               break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            default:
               var0.cross(var11, var12, var13, 1.0F, var2.block(flower(var7)), 16777215, 251, 0.0F);
               break;
            case 11:
               twoTall(var0, var11, var12, var13, var2.block("lilac_bottom"), var2.block("lilac_top"), 16777215);
               break;
            case 12:
               twoTall(var0, var11, var12, var13, var2.block("rose_bush_bottom"), var2.block("rose_bush_top"), 16777215);
               break;
            case 13:
               twoTall(var0, var11, var12, var13, var2.block("peony_bottom"), var2.block("peony_top"), 16777215);
               break;
            case 14:
               int var14 = var1.caneHeight(var3, var4);

               for (int var15 = 0; var15 < var14; var15++) {
                  var0.cross(var3, var12 + var15, var4, 1.0F, var2.block("sugar_cane"), 9551193, 251, 0.0F, var12);
               }
               break;
            case 15:
               var0.flat(var3, 63.887F, var4, var2.block("lily_pad"), 2129968, var8.nextInt(4), 255, 0.0F);
               break;
            case 16:
               var0.cross(var3, var12, var4, 1.0F, var2.block("firefly_bush"), 16777215, 251, 0.0F);
               var0.cross(var3, var12, var4, 1.0F, var2.block("firefly_bush_emissive"), 16777215, 248, 0.0F);
               break;
            case 17:
               var0.cross(var11, var12, var13, 1.0F, var2.block("bush"), 9551193, 251, 0.0F);
         }
      }
   }

   private static void twoTall(i var0, float var1, float var2, float var3, float[] var4, float[] var5, int var6) {
      var0.cross(var1, var2, var3, 1.0F, var4, var6, 251, 0.0F, var2);
      var0.cross(var1, var2 + 1.0F, var3, 1.0F, var5, var6, 251, 0.0F, var2);
   }

   private static String flower(byte var0) {
      return switch (var0) {
         case 4 -> "poppy";
         case 5 -> "dandelion";
         case 6 -> "cornflower";
         case 7 -> "azure_bluet";
         case 8 -> "oxeye_daisy";
         case 9 -> "allium";
         case 10 -> "blue_orchid";
         default -> "poppy";
      };
   }

   private static float[] topTexture(e var0, byte var1) {
      return switch (var1) {
         case 0 -> var0.block("grass_block_top");
         case 1 -> var0.block("sand");
         case 2 -> var0.block("gravel");
         case 3 -> var0.block("clay");
         case 4 -> var0.block("stone");
         default -> var0.block("dirt");
      };
   }

   private static float[] sideTexture(e var0, byte var1) {
      return var1 == 0 ? var0.block("dirt") : topTexture(var0, var1);
   }

   static i forest(v var0, u var1, e var2) {
      i var3 = new i(40000);
      i.n var4 = (var2x, var3x, var4x) -> {
         if (var0.solid(var2x, var3x, var4x)) {
            return true;
         } else {
            u.h var5x = var1.blocks.get(u.pack(var2x, var3x, var4x));
            return var5x != null && (var5x.log() || var5x.type == 3);
         }
      };
      float[] var5 = var2.block("snow");

      for (u.c var7 : var1.trees) {
         String var8 = wood(var7.species);

         int var9 = switch (var7.species) {
            case BIRCH, TALL_BIRCH -> 8431445;
            case SPRUCE -> var1.winter ? 6332795 : 6396257;
            case CHERRY -> 16777215;
            default -> 7842607;
         };
         float[] var10 = var2.block(var8 + "_log");
         float[] var11 = var2.block(var8 + "_log_top");
         float[] var12 = var2.block(var8 + "_leaves");

         label168:
         for (u.h var14 : var7.parts) {
            float var15;
            int var16;
            switch (var14.type) {
               case 3:
                  u.h var22 = var1.winter ? var1.blocks.get(u.pack(var14.x, var14.y + 1, var14.z)) : null;
                  boolean var23 = var1.winter && (var22 == null || !var22.log() && var22.type != 3);
                  int var24 = 0;

                  while (true) {
                     if (var24 >= 6) {
                        continue label168;
                     }

                     if (!terrainHides(var0, var14, var24)) {
                        boolean var25 = var23 && var24 == 1;
                        var3.face(
                           var14.x,
                           var14.y,
                           var14.z,
                           var24,
                           var25 ? var5 : var12,
                           var25 ? 16777215 : var9,
                           false,
                           var4,
                           253,
                           var14.x + 0.5F,
                           var14.y + 0.5F,
                           var14.z + 0.5F,
                           var14.birth
                        );
                     }

                     var24++;
                  }
               case 4:
                  var3.cross(var14.x, var14.y, var14.z, 1.0F, var2.block(var8 + "_sapling"), 16777215, 252, var14.birth);
                  continue;
               default:
                  var15 = var14.type == 0 ? var14.y : var14.y + 0.5F;
                  var16 = 0;
            }

            for (; var16 < 6; var16++) {
               if (!terrainHides(var0, var14, var16)) {
                  boolean var17 = var14.type == 0 && var16 <= 1 || var14.type == 1 && var16 >= 4 || var14.type == 2 && (var16 == 2 || var16 == 3);
                  boolean var18 = !var17 && (var14.type == 1 && var16 <= 3 || var14.type == 2 && var16 >= 4);
                  var3.face(
                     var14.x, var14.y, var14.z, var16, var17 ? var11 : var10, 16777215, var18, var4, 254, var14.x + 0.5F, var15, var14.z + 0.5F, var14.birth
                  );
               }
            }
         }
      }

      for (u.h var20 : var1.ground) {
         SplittableRandom var21 = new SplittableRandom(var1.seed ^ var20.x * 73428767L + var20.z * 912931L);
         switch (var20.type) {
            case 5:
               var3.flat(var20.x, var20.y + 0.02F, var20.z, var2.block("pink_petals"), 16777215, var21.nextInt(4), 250, var20.birth);
               break;
            case 6:
               var3.flat(var20.x, var20.y + 0.02F, var20.z, var2.block("leaf_litter"), 11762247, var21.nextInt(4), 250, var20.birth);
               break;
            default:
               var3.cross(var20.x, var20.y, var20.z, 1.0F, var2.block("fern"), var1.winter ? 8434839 : 9551193, 249, var20.birth);
         }
      }

      return var3;
   }

   private static boolean terrainHides(v var0, u.h var1, int var2) {
      int var3 = var1.x + (var2 == 4 ? -1 : (var2 == 5 ? 1 : 0));
      int var4 = var1.y + (var2 == 0 ? -1 : (var2 == 1 ? 1 : 0));
      int var5 = var1.z + (var2 == 2 ? -1 : (var2 == 3 ? 1 : 0));
      return var0.solid(var3, var4, var5);
   }

   static String wood(u.a var0) {
      return switch (var0) {
         case BIRCH, TALL_BIRCH -> "birch";
         case SPRUCE -> "spruce";
         case CHERRY -> "cherry";
         default -> "oak";
      };
   }

   private interface t {
      void box(float var1, float var2, float var3, float var4, float var5, float var6, float[] var7);
   }
}
