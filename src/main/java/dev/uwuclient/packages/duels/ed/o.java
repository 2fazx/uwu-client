package dev.uwuclient.packages.duels.ed;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_3481;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3726;
import net.minecraft.class_3830;
import net.minecraft.class_3922;
import net.minecraft.class_4770;
import net.minecraft.class_5689;
import net.minecraft.class_5691;
import net.minecraft.class_2338.class_2339;

final class o {
   static final int LAVA = 1;
   static final int FIRE = 2;
   static final int CACTUS = 4;
   static final int BERRIES = 8;
   static final int WITHER = 16;
   static final int WEB = 32;
   static final int WATER = 64;
   static final int POWDER_SNOW = 128;
   static final int CLIMB = 256;
   static final int MAGMA = 1;
   static final int LAND_NORMAL = 0;
   static final int LAND_SOFT = 1;
   static final int LAND_BED = 2;
   static final int LAND_SLIME = 3;
   static final int LAND_SPIKE = 4;
   private static final class_238[] NONE = new class_238[0];
   static final o.l AIR = new o.l(NONE, 0, 0, 0, 0.0F, 0.6F, 1.0F, false);
   private static final o.l UNLOADED = new o.l(NONE, 0, 0, 0, 0.0F, 0.6F, 1.0F, true);
   private final Long2ObjectOpenHashMap<o.l> cells = new Long2ObjectOpenHashMap();
   private final class_2339 cursor = new class_2339();
   private class_1937 level;
   private class_3726 context = class_3726.method_16194();
   private int minY;

   void reset(class_1937 var1, class_1297 var2) {
      if (this.level != var1) {
         this.cells.clear();
      }

      this.level = var1;
      this.context = var2 == null ? class_3726.method_16194() : class_3726.method_16195(var2);
      this.minY = var1.method_31607();
      this.cells.clear();
   }

   int minY() {
      return this.minY;
   }

   o.l at(int var1, int var2, int var3) {
      long var4 = class_2338.method_10064(var1, var2, var3);
      o.l var6 = (o.l)this.cells.get(var4);
      if (var6 == null) {
         var6 = this.read(var1, var2, var3);
         this.cells.put(var4, var6);
      }

      return var6;
   }

   private o.l read(int var1, int var2, int var3) {
      class_1937 var4 = this.level;
      if (var4 != null && var2 >= this.minY && var2 < var4.method_31600() + 1) {
         class_2339 var5 = this.cursor.method_10103(var1, var2, var3);
         if (!var4.method_22340(var5)) {
            return UNLOADED;
         } else {
            class_2680 var6 = var4.method_8320(var5);
            class_3610 var7 = var6.method_26227();
            if (var6.method_26215() && var7.method_15769()) {
               return AIR;
            } else {
               class_238[] var8 = NONE;
               class_265 var9 = var6.method_26194(var4, var5, this.context);
               if (!var9.method_1110()) {
                  List<class_238> var10 = var9.method_1090();
                  var8 = var10.toArray(new class_238[0]);
               }

               short var14 = 0;
               byte var11 = 0;
               byte var12 = 0;
               float var13 = 0.0F;
               if (!var7.method_15769()) {
                  var13 = var7.method_15763(var4, var5);
                  if (var7.method_15767(class_3486.field_15518)) {
                     var14 |= 1;
                  } else if (var7.method_15767(class_3486.field_15517)) {
                     var14 |= 64;
                  }
               }

               if (var6.method_27852(class_2246.field_10422)) {
                  var14 |= 64;
                  var13 = Math.max(var13, 1.0F);
               }

               if (!(var6.method_26204() instanceof class_4770)
                  && (!(var6.method_26204() instanceof class_3922) || !(Boolean)var6.method_11654(class_3922.field_17352))) {
                  if (var6.method_27852(class_2246.field_10029)) {
                     var14 |= 4;
                  } else if (var6.method_27852(class_2246.field_16999) && (Integer)var6.method_11654(class_3830.field_17000) > 0) {
                     var14 |= 8;
                  } else if (var6.method_27852(class_2246.field_10606)) {
                     var14 |= 16;
                  } else if (var6.method_27852(class_2246.field_10343)) {
                     var14 |= 32;
                  } else if (var6.method_27852(class_2246.field_27879)) {
                     var14 |= 128;
                  } else if (var6.method_26164(class_3481.field_22414)) {
                     var14 |= 256;
                  }
               } else {
                  var14 |= 2;
               }

               if (var6.method_27852(class_2246.field_10092)) {
                  var11 |= 1;
               }

               if (var6.method_27852(class_2246.field_10359) || var6.method_27852(class_2246.field_21211)) {
                  var12 = 1;
               } else if (var6.method_26164(class_3481.field_16443)) {
                  var12 = 2;
               } else if (var6.method_27852(class_2246.field_10030)) {
                  var12 = 3;
               } else if (var6.method_26204() instanceof class_5689
                  && var6.method_11654(class_5689.field_28050) == class_2350.field_11036
                  && var6.method_11654(class_5689.field_28051) == class_5691.field_28065) {
                  var12 = 4;
               }

               return new o.l(var8, var14, var11, var12, var13, var6.method_26204().method_9499(), var6.method_26204().method_23349(), false);
            }
         }
      } else {
         return AIR;
      }
   }

static final class l {
      final class_238[] boxes;
      final int touch;
      final int ground;
      final int landing;
      final float fluid;
      final float friction;
      final float speed;
      final boolean unknown;

      l(class_238[] var1, int var2, int var3, int var4, float var5, float var6, float var7, boolean var8) {
         this.boxes = var1;
         this.touch = var2;
         this.ground = var3;
         this.landing = var4;
         this.fluid = var5;
         this.friction = var6;
         this.speed = var7;
         this.unknown = var8;
      }

      boolean solid() {
         return this.boxes.length > 0;
      }

}
}
