package dev.uwuclient.packages.client.e3;

import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.qo;
import dev.uwuclient.e3.e;
import dev.uwuclient.e3.l;
import dev.uwuclient.e7.m.q;
import dev.uwuclient.eb.y;
import dev.uwuclient.et.s;
import dev.uwuclient.loader.vault.NativeModuleVault;
import dev.uwuclient.mixin.M1730;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.Arrays;
import java.util.Objects;
import net.minecraft.class_1011;
import net.minecraft.class_1058;
import net.minecraft.class_1088;
import net.minecraft.class_12253;
import net.minecraft.class_310;
import net.minecraft.class_4722;
import net.minecraft.class_4725;
import net.minecraft.class_4730;
import net.minecraft.class_7764;
import net.minecraft.class_7764.class_12298;

public final class m {
   private static final class_4730[] SPRITES = new class_4730[]{
      class_1088.field_5397,
      class_1088.field_5370,
      class_4722.field_56356.method_67274(NativeModuleVault.literal(m.class, "RDB4igMW+NlOHO0hwIb2XuBiHsX0al8Q83Ck4L8FrCrdm7lMZ6ZR")),
      class_4722.field_56356.method_67274(NativeModuleVault.literal(m.class, "jgz4jw829tGOQsJgTpPjTY3WJhlzvANy3BLyrbnEP6DypfJLhMuq"))
   };
   private static final double TAU = Math.PI * 2;
   private static final float SOUL_HUE = -0.11F;
   private static final float SOUL_SATURATION = 1.1F;
   private static final class_1058[] applied = new class_1058[SPRITES.length];
   private static int appliedKey;
   private static final class_1058[] failed = new class_1058[SPRITES.length];
   private static int failedKey;

   private m() {
   }

   public static boolean active() {
      return appliedKey != 0;
   }

   static void update() {
      l var0 = y.LOW_FIRE;
      class_310 var1 = class_310.method_1551();
      boolean var2 = var0.enabled() && var0.ground.enabled();
      s var3 = s.resolve(var0.palette.get(), var0.color.argb());
      float var4 = var0.groundHeight.floatValue();
      int var5 = var2 ? Objects.hash(var3.first, var3.second, var3.accent, Float.floatToIntBits(var4)) | 1 : 0;
      class_1058[] var6 = new class_1058[SPRITES.length];

      for (int var7 = 0; var7 < SPRITES.length; var7++) {
         var6[var7] = var1.method_72703().method_73030(SPRITES[var7]);
      }

      if (!Arrays.equals((Object[])var6, (Object[])applied)) {
         appliedKey = 0;
      }

      if (var5 != appliedKey && (var5 != failedKey || !Arrays.equals((Object[])var6, (Object[])failed))) {
         try {
            if (var2) {
               float[] var13 = z.ramp(z.colours(var3));
               int[] var14 = stops(var13, 0.0F, 1.0F);
               int[] var15 = stops(var13, -0.11F, 1.1F);

               for (int var16 = 0; var16 < SPRITES.length; var16++) {
                  write(var6[var16], var16 < 2 ? var14 : var15, var4, var16 + 1);
               }
            } else {
               for (class_1058 var10 : var6) {
                  restore(var10);
               }
            }

            appliedKey = var5;
            System.arraycopy(var6, 0, applied, 0, SPRITES.length);
         } catch (Throwable var11) {
            failedKey = var5;
            System.arraycopy(var6, 0, failed, 0, SPRITES.length);
            qo.LOGGER.error("uwu client could not rewrite the fire on the ground", var11);
         }
      }
   }

   private static void write(class_1058 var0, int[] var1, float var2, int var3) {
      class_7764 var4 = var0.method_45851();
      e var5 = (e)var4;
      int var6 = var5.uwuclient$images().length;
      int var7 = var4.method_45807();
      int var8 = var4.method_45815();
      CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
      class_12298 var10 = var5.uwuclient$animation();
      if (var10 == null) {
         class_1011[] var25 = mips(var4, frame(var7, var8, 0, 1, var2, var3, var1), var6);

         try {
            writeSlot(var9, var0, var25);
         } finally {
            close(var25);
         }
      } else {
         Int2ObjectMap var11 = ((M1730)var10).uwuclient$frames();
         int var12 = var11.keySet().intStream().min().orElse(0);
         ObjectIterator var13 = var11.int2ObjectEntrySet().iterator();

         while (var13.hasNext()) {
            Entry var14 = (Entry)var13.next();
            class_1011[] var15 = mips(var4, frame(var7, var8, var14.getIntKey(), var11.size(), var2, var3, var1), var6);

            try {
               GpuTexture var16 = ((GpuTextureView)var14.getValue()).texture();

               for (int var17 = 0; var17 < var15.length; var17++) {
                  var9.writeToTexture(var16, var15[var17], var17, 0, 0, 0, var15[var17].method_4307(), var15[var17].method_4323(), 0, 0);
               }

               if (var14.getIntKey() == var12) {
                  writeSlot(var9, var0, var15);
               }
            } finally {
               close(var15);
            }
         }
      }
   }

   private static void restore(class_1058 var0) {
      class_7764 var1 = var0.method_45851();
      e var2 = (e)var1;
      class_1011[] var3 = var2.uwuclient$images();
      int var4 = var1.method_45807();
      int var5 = var1.method_45815();
      int var6 = Math.max(1, var3[0].method_4307() / var4);
      CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
      class_12298 var8 = var2.uwuclient$animation();
      if (var8 != null) {
         ObjectIterator var9 = ((M1730)var8).uwuclient$frames().int2ObjectEntrySet().iterator();

         while (var9.hasNext()) {
            Entry var10 = (Entry)var9.next();
            int var11 = var10.getIntKey();
            int var12 = var11 % var6 * var4;
            int var13 = var11 / var6 * var5;

            for (int var14 = 0; var14 < var3.length; var14++) {
               var7.writeToTexture(
                  ((GpuTextureView)var10.getValue()).texture(), var3[var14], var14, 0, 0, 0, var4 >> var14, var5 >> var14, var12 >> var14, var13 >> var14
               );
            }
         }
      }

      writeSlot(var7, var0, var3);
   }

   private static void writeSlot(CommandEncoder var0, class_1058 var1, class_1011[] var2) {
      GpuTexture var3 = class_310.method_1551().method_1531().method_4619(var1.method_45852()).method_68004();
      class_7764 var4 = var1.method_45851();
      int var5 = var4.method_45807();
      int var6 = var4.method_45815();
      int var7 = Math.round(var1.method_4594() * var3.getWidth(0)) - var1.method_35806();
      int var8 = Math.min(var2.length, var3.getMipLevels());

      for (int var9 = 0; var9 < var8; var9++) {
         int var10 = Math.max(1, var5 >> var9);
         int var11 = Math.max(1, var6 >> var9);
         int var12 = var7 >> var9;
         int var13 = var5 + 2 * var7 >> var9;
         int var14 = var6 + 2 * var7 >> var9;
         if (var13 <= 0 || var14 <= 0) {
            break;
         }

         class_1011 var15 = new class_1011(var13, var14, false);

         try {
            for (int var16 = 0; var16 < var14; var16++) {
               int var17 = Math.clamp((long)(var16 - var12), 0, var11 - 1);

               for (int var18 = 0; var18 < var13; var18++) {
                  var15.method_61941(var18, var16, var2[var9].method_61940(Math.clamp((long)(var18 - var12), 0, var10 - 1), var17));
               }
            }

            var0.writeToTexture(var3, var15, var9, 0, var1.method_35806() >> var9, var1.method_35807() >> var9, var13, var14, 0, 0);
         } catch (Throwable var20) {
            try {
               var15.close();
            } catch (Throwable var19) {
               var20.addSuppressed(var19);
            }

            throw var20;
         }

         var15.close();
      }
   }

   private static class_1011[] mips(class_7764 var0, class_1011 var1, int var2) {
      return class_4725.method_24102(var0.method_45816(), new class_1011[]{var1}, var2 - 1, class_12253.field_64076, 0.0F);
   }

   private static void close(class_1011[] var0) {
      for (class_1011 var4 : var0) {
         var4.close();
      }
   }

   private static class_1011 frame(int var0, int var1, int var2, int var3, float var4, int var5, int[] var6) {
      class_1011 var7 = new class_1011(var0, var1, true);
      float var8 = var0 / 16.0F;
      double var9 = (double)var2 / var3;
      float var11 = Math.max(2.5F * var8, var4 * var1);
      float var12 = var0 / 3.0F;
      float[] var13 = new float[var0 * var1];
      Arrays.fill(var13, -1.0F);

      for (int var14 = 0; var14 < 3; var14++) {
         float var15 = i.hash(var14, var5, 1);
         float var16 = i.hash(var14, var5, 2);
         float var17 = i.hash(var14, var5, 3);
         float var18 = (var14 + 0.5F) * var12 + (var15 - 0.5F) * var12 * 0.35F;
         int var19 = 1 + (var14 + var5) % 2;
         float var20 = var11
            * (
               0.68F
                  + 0.14F * var17
                  + 0.18F * (float)Math.sin((Math.PI * 2) * (var9 * var19 + var16))
                  + 0.06F * (float)Math.sin((Math.PI * 2) * (var9 * 3.0 + var15))
            );
         float var21 = var12 * (0.56F + 0.12F * var16);
         float var22 = (float)Math.sin((Math.PI * 2) * (var9 * var19 + var15)) * 1.1F * var8;

         for (int var23 = 0; var23 < var1; var23++) {
            float var24 = var1 - 1 - var23 + 0.5F;
            float var25 = var24 / var20;
            if (!(var25 >= 1.0F)) {
               float var26 = var21 * (float)Math.pow(1.0F - var25, 0.75);
               float var27 = var18 + var22 * var25 * var25;

               for (int var28 = 0; var28 < var0; var28++) {
                  for (int var29 = -var0; var29 <= var0; var29 += var0) {
                     float var30 = var26 - Math.abs(var28 + 0.5F + var29 - var27);
                     if (var30 > 0.0F) {
                        int var31 = var23 * var0 + var28;
                        var13[var31] = Math.max(var13[var31], Math.min(var30, (var20 - var24) * 0.7F));
                     }
                  }
               }
            }
         }
      }

      for (int var32 = 0; var32 < var1; var32++) {
         float var34 = (var1 - 1 - var32) / var8;

         for (int var36 = 0; var36 < var0; var36++) {
            float var38 = var13[var32 * var0 + var36];
            if (!(var38 < 0.0F)) {
               var38 = var38 / var8 + Math.max(0.0F, 0.7F - var34 * 0.5F);
               int var40 = var38 < 0.9F ? var6[0] : (var38 < 1.9F ? var6[1] : (var38 < 3.1F ? var6[2] : var6[3]));
               var7.method_61941(var36, var32, 0xFF000000 | var40);
            }
         }
      }

      int var33 = Math.max(1, Math.round(var8));

      for (int var35 = 0; var35 < 2; var35++) {
         double var37 = i.frac(var9 * (1 + var35) + i.hash(var35, var5, 7));
         if (!(var37 >= 0.35)) {
            double var41 = var37 / 0.35;
            int var42 = Math.floorMod((int)((var35 + 0.5F) * var12 * 1.5F + i.hash(var35, var5, 8) * var12), var0);
            int var43 = (int)Math.round(var1 - 1 - (var11 * 0.9 + var41 * var11 * 0.8));
            int var44 = 0xFF000000 | (var41 < 0.5 ? var6[2] : var6[1]);

            for (int var45 = 0; var45 < var33; var45++) {
               for (int var46 = 0; var46 < var33; var46++) {
                  int var47 = var42 + var46;
                  int var48 = var43 - var45;
                  if (var47 < var0 && var48 >= 0 && var48 < var1 && var7.method_61940(var47, var48) >>> 24 == 0) {
                     var7.method_61941(var47, var48, var44);
                  }
               }
            }
         }
      }

      return var7;
   }

   private static int[] stops(float[] var0, float var1, float var2) {
      int[] var3 = new int[4];

      for (int var4 = 0; var4 < 4; var4++) {
         int var5 = z.channel(var0[var4 * 3]) << 16 | z.channel(var0[var4 * 3 + 1]) << 8 | z.channel(var0[var4 * 3 + 2]);
         if (var1 != 0.0F || var2 != 1.0F) {
            float[] var6 = q.rgbToHsv(var5);
            float var7 = var6[0] + var1;
            var5 = q.hsvToRgb(var7 - (float)Math.floor(var7), Math.min(1.0F, var6[1] * var2), var6[2]) & 16777215;
         }

         var3[var4] = var5;
      }

      return var3;
   }

}
