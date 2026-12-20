package dev.uwuclient.o0;

import net.minecraft.class_10055;
import net.minecraft.class_3532;

final class w {
   float leanX;
   float leanZ;
   private float speedX;
   private float speedZ;
   private float droop = 1.0F;
   private float droopSpeed;
   float bob;
   private float bobSpeed;
   float time;
   private long last;
   private boolean started;
   private i design = i.SANTA;
   private float lastYaw;
   private float lastPitch;
   private double lastX;
   private double lastY;
   private double lastZ;
   private float velX;
   private float velY;
   private float velZ;
   private float turn;
   private float nod;

   boolean update(class_10055 var1, boolean var2, i var3) {
      long var4 = System.nanoTime();
      float var6 = (float)(var4 - this.last) / 1.0E9F;
      if (this.started && var6 < 8.0E-4F && var3 == this.design) {
         return false;
      } else {
         this.last = var4;
         float var7 = var1.field_53446 + var1.field_53447;
         float var8 = var1.field_53448;
         double var9 = var1.field_53325 - this.lastX;
         double var11 = var1.field_53326 - this.lastY;
         double var13 = var1.field_53327 - this.lastZ;
         boolean var15 = var9 * var9 + var11 * var11 + var13 * var13 > 16.0;
         if (this.started && var3 == this.design && !(var6 > 0.5F) && !var15) {
            var6 = Math.min(var6, 0.05F);
            this.time += var6;
            float var16 = 1.0F - (float)Math.exp(-var6 * 18.0F);
            this.velX = this.velX + ((float)(var9 / var6) - this.velX) * var16;
            this.velY = this.velY + ((float)(var11 / var6) - this.velY) * var16;
            this.velZ = this.velZ + ((float)(var13 / var6) - this.velZ) * var16;
            this.turn = this.turn + ((float)Math.toRadians(class_3532.method_15393(var7 - this.lastYaw)) / var6 - this.turn) * var16;
            this.nod = this.nod + ((float)Math.toRadians(var8 - this.lastPitch) / var6 - this.nod) * var16;
            this.lastX = var1.field_53325;
            this.lastY = var1.field_53326;
            this.lastZ = var1.field_53327;
            this.lastYaw = var7;
            this.lastPitch = var8;
            float var17 = clamp(this.velX, 12.0F);
            float var18 = clamp(this.velY, 30.0F);
            float var19 = clamp(this.velZ, 12.0F);
            float var20 = clamp(this.turn, 14.0F);
            float var21 = clamp(this.nod, 10.0F);
            double var22 = Math.toRadians(var7);
            float var24 = (float)(-Math.sin(var22) * var17 + Math.cos(var22) * var19);
            float var25 = (float)(-Math.cos(var22) * var17 - Math.sin(var22) * var19);
            boolean var26 = var3.cone();
            float var27 = var26 ? 1.0F : (var3 == i.BEANIE ? 0.45F : 0.18F);
            float var28 = var2 ? Math.max(0.3F, Math.min(1.5F, 1.0F + var18 * 0.085F)) : 1.0F;
            float var29 = this.restX(var8) * this.droop;
            float var30 = this.restZ(var8) * this.droop;
            if (var2) {
               var30 += (var24 * 0.11F + var21 * 0.09F) * var27;
               var29 += (-var25 * 0.11F + var20 * 0.15F) * var27;
            }

            var29 = Math.max(-2.0F, Math.min(2.0F, var29));
            var30 = Math.max(-1.6F, Math.min(2.4F, var30));
            float var31 = var2 ? Math.max(-1.6F, Math.min(1.6F, var18 * 0.22F)) : 0.0F;
            if (!var2) {
               this.leanX = var29;
               this.leanZ = var30;
               this.droop = 1.0F;
               this.bob = 0.0F;
               return true;
            } else {
               float var32 = var26 ? 46.0F : (var3 == i.BEANIE ? 90.0F : 150.0F);
               float var33 = var26 ? 3.6F : (var3 == i.BEANIE ? 5.2F : 9.0F);
               int var34 = Math.max(1, (int)Math.ceil(var6 * 120.0F));
               float var35 = var6 / var34;

               for (int var36 = 0; var36 < var34; var36++) {
                  this.speedX = this.speedX + (var32 * (var29 - this.leanX) - var33 * this.speedX) * var35;
                  this.speedZ = this.speedZ + (var32 * (var30 - this.leanZ) - var33 * this.speedZ) * var35;
                  this.leanX = this.leanX + this.speedX * var35;
                  this.leanZ = this.leanZ + this.speedZ * var35;
                  this.droopSpeed = this.droopSpeed + (60.0F * (var28 - this.droop) - 6.0F * this.droopSpeed) * var35;
                  this.droop = this.droop + this.droopSpeed * var35;
                  this.bobSpeed = this.bobSpeed + (110.0F * (var31 - this.bob) - 7.0F * this.bobSpeed) * var35;
                  this.bob = this.bob + this.bobSpeed * var35;
               }

               return true;
            }
         } else {
            this.started = true;
            this.design = var3;
            this.velX = this.velY = this.velZ = this.turn = this.nod = 0.0F;
            this.lastX = var1.field_53325;
            this.lastY = var1.field_53326;
            this.lastZ = var1.field_53327;
            this.lastYaw = var7;
            this.lastPitch = var8;
            this.droop = 1.0F;
            this.droopSpeed = this.speedX = this.speedZ = this.bob = this.bobSpeed = 0.0F;
            this.leanX = this.restX(var8);
            this.leanZ = this.restZ(var8);
            return true;
         }
      }
   }

   private float restX(float var1) {
      return switch (this.design) {
         case SANTA -> 0.5F;
         case FROST -> -0.45F;
         case ELF -> 0.16F;
         default -> 0.0F;
      };
   }

   private float restZ(float var1) {
      float var2 = -((float)Math.sin(Math.toRadians(var1)));

      return switch (this.design) {
         case SANTA -> 1.45F + var2 * 0.85F;
         case FROST -> 1.35F + var2 * 0.85F;
         case ELF -> 1.05F + var2 * 0.75F;
         case BEANIE -> var2 * 0.35F;
         default -> var2 * 0.06F;
      };
   }

   void kick(float var1, float var2, float var3) {
      this.speedX += var1;
      this.speedZ += var2;
      this.droopSpeed += var3;
      this.bobSpeed += var3 * 9.0F;
   }

   private static float clamp(float var0, float var1) {
      return Math.max(-var1, Math.min(var1, var0));
   }
}
