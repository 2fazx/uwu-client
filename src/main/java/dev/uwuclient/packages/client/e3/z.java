package dev.uwuclient.packages.client.e3;

import dev.uwuclient.qo;
import dev.uwuclient.et.s;
import dev.uwuclient.loader.vault.NativeModuleVault;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1058;
import net.minecraft.class_1079;
import net.minecraft.class_1080;
import net.minecraft.class_1088;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_7771;

final class z {
   static final z PALETTE = new z(qo.id(NativeModuleVault.literal(z.class, "maN+3wYC+No7nJl+2EpT5UwZSYRKeWArs+v8rRplqSU=")), true);
   static final z VANILLA = new z(qo.id(NativeModuleVault.literal(z.class, "jvUwy5wFHWEAgjPQLfHa0hIzvuACwvSKJ4iqhz2W3ONgB9l6GLuulg==")), false);
   private static final class_2960[] SOURCES = new class_2960[]{
      class_2960.method_60656(NativeModuleVault.literal(z.class, "7NCkocAF7fMayQ9JMWo+iLPwWcdCE3YqWqq+Gud6//dwifGsdAuhCIOZj2ZgG5IMMCIwGqk=")),
      class_2960.method_60656(NativeModuleVault.literal(z.class, "vPD1KKFPFr4LHg0gAb+fPn57ahjqQYRGlh7urNUL6wtPDaAKEECrExTEC/Gil6nN2v2MbZE="))
   };
   private static final int MAX_TICKS = 512;
   private final class_2960 id;
   private final boolean recolour;
   private final z.a[] strips = new z.a[2];
   private class_1043 texture;
   private int width = 1;
   private int height = 1;
   private class_1058 bakedFrom;
   private int bakedFirst = -1;
   private int bakedSecond = -1;
   private int bakedAccent = -1;
   private class_1058 failedFor;

   private z(class_2960 var1, boolean var2) {
      this.id = var1;
      this.recolour = var2;
   }

   class_2960 id() {
      return this.id;
   }

   boolean ensure(s var1) {
      class_310 var2 = class_310.method_1551();
      class_1058 var3 = var2.method_72703().method_73030(class_1088.field_5397);
      boolean var4 = !this.recolour || var1.first == this.bakedFirst && var1.second == this.bakedSecond && var1.accent == this.bakedAccent;
      if (this.texture != null && var3 == this.bakedFrom && var4) {
         return true;
      } else if (var3 == this.failedFor) {
         return false;
      } else {
         try {
            this.bake(var2, var1);
            this.bakedFrom = var3;
            this.bakedFirst = var1.first;
            this.bakedSecond = var1.second;
            this.bakedAccent = var1.accent;
            return true;
         } catch (Exception var6) {
            this.failedFor = var3;
            qo.LOGGER.error("uwu client could not read the fire textures", var6);
            return false;
         }
      }
   }

   class_1043 texture() {
      return this.texture;
   }

   int sprite(int var1, long var2, float[] var4) {
      z.a var5 = this.strips[var1];
      var4[0] = (float)var5.x / this.width;
      var4[1] = (float)(var5.x + var5.width) / this.width;
      var4[2] = (float)var5.height / this.height;
      var4[3] = var5.frames;
      return var5.ticks[(int)Math.floorMod(var2, (long)var5.ticks.length)];
   }

   void frame(int var1, long var2, float[] var4) {
      z.a var5 = this.strips[var1];
      int var6 = var5.ticks[(int)Math.floorMod(var2, (long)var5.ticks.length)];
      var4[0] = (float)var5.x / this.width;
      var4[1] = (float)(var6 * var5.height) / this.height;
      var4[2] = (float)(var5.x + var5.width) / this.width;
      var4[3] = (float)((var6 + 1) * var5.height) / this.height;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void bake(class_310 var1, s var2) throws Exception {
      class_1011[] var3 = new class_1011[2];
      boolean var18 = false /* VF: Semaphore variable */;

      try {
         var18 = true;

         for (int var4 = 0; var4 < 2; var4++) {
            class_3298 var5 = var1.method_1478().getResourceOrThrow(SOURCES[var4]);

            try (InputStream var6 = var5.method_14482()) {
               var3[var4] = class_1011.method_4309(var6);
            }

            this.strips[var4] = strip(var3[var4], var5.method_14481().method_43041(class_1079.field_55537), var4 == 0 ? 0 : this.strips[0].width);
         }

         int var22 = this.strips[0].width + this.strips[1].width;
         int var24 = Math.max(this.strips[0].height * this.strips[0].frames, this.strips[1].height * this.strips[1].frames);
         class_1011 var26 = new class_1011(var22, var24, true);
         float[] var7 = this.recolour ? ramp(colours(var2)) : null;
         float[] var8 = new float[3];

         for (int var9 = 0; var9 < 2; var9++) {
            copy(var3[var9], this.strips[var9], var26, var7, var8);
         }

         if (this.texture != null && this.width == var22 && this.height == var24) {
            this.texture.method_4526(var26);
            this.texture.method_4524();
         } else {
            this.texture = new class_1043(() -> "uwu client " + this.id.method_12832(), var26);
            var1.method_1531().method_4616(this.id, this.texture);
         }

         this.width = var22;
         this.height = var24;
         var18 = false;
      } finally {
         if (var18) {
            class_1011[] var11 = var3;
            int var12 = var3.length;
            int var13 = 0;

            while (true) {
               if (var13 >= var12) {
                  ;
               } else {
                  class_1011 var14 = var11[var13];
                  if (var14 != null) {
                     var14.close();
                  }

                  var13++;
               }
            }
         }
      }

      for (class_1011 var28 : var3) {
         if (var28 != null) {
            var28.close();
         }
      }
   }

   private static z.a strip(class_1011 var0, Optional<class_1079> var1, int var2) {
      class_7771 var3 = var1.<class_7771>map(var1x -> var1x.method_24143(var0.method_4307(), var0.method_4323()))
         .orElse(new class_7771(var0.method_4307(), var0.method_4307()));
      int var4 = Math.max(1, var0.method_4307() / var3.comp_1049());
      int var5 = Math.max(1, var4 * (var0.method_4323() / var3.comp_1050()));
      ArrayList<Integer> var6 = new ArrayList<>();
      int var7 = var1.<Integer>map(class_1079::comp_3456).orElse(1);
      List<class_1080> var8 = var1.<List>flatMap(class_1079::comp_3453).orElse(List.of());
      if (var8.isEmpty()) {
         for (int var9 = 0; var9 < var5 && var6.size() < 512; var9++) {
            for (int var10 = 0; var10 < var7; var10++) {
               var6.add(var9);
            }
         }
      } else {
         for (class_1080 var14 : var8) {
            int var11 = var14.method_4691(var7);

            for (int var12 = 0; var12 < var11 && var6.size() < 512; var12++) {
               var6.add(Math.min(var14.comp_3451(), var5 - 1));
            }
         }
      }

      if (var6.isEmpty()) {
         var6.add(0);
      }

      return new z.a(var2, var3.comp_1049(), var3.comp_1050(), var5, var6.stream().mapToInt(Integer::intValue).toArray());
   }

   private static void copy(class_1011 var0, z.a var1, class_1011 var2, float[] var3, float[] var4) {
      int var5 = Math.max(1, var0.method_4307() / var1.width);

      for (int var6 = 0; var6 < var1.frames; var6++) {
         int var7 = var6 % var5 * var1.width;
         int var8 = var6 / var5 * var1.height;

         for (int var9 = 0; var9 < var1.height; var9++) {
            for (int var10 = 0; var10 < var1.width; var10++) {
               int var11 = var0.method_61940(var7 + var10, var8 + var9);
               int var12 = var11 >>> 24;
               int var13 = var12 == 0 ? 0 : (var3 == null ? var11 : colour(var11, var12, var3, var4));
               var2.method_61941(var1.x + var10, var6 * var1.height + var9, var13);
            }
         }
      }
   }

   private static int colour(int var0, int var1, float[] var2, float[] var3) {
      float var4 = (var0 >> 8 & 0xFF) / 255.0F;
      float var5 = (var0 & 0xFF) / 255.0F;
      float var6 = (float)Math.pow(Math.clamp(((var4 + 0.5F * var5) / 1.5F - 0.16F) / 0.5F, 0.0F, 1.0F), 0.75);
      sample(var2, var6, var3);
      return var1 << 24 | channel(var3[0]) << 16 | channel(var3[1]) << 8 | channel(var3[2]);
   }

   static float[] colours(s var0) {
      float[] var1 = new float[9];
      rgb(var0.first, var1, 0);
      rgb(var0.second, var1, 3);
      rgb(var0.accent, var1, 6);
      return var1;
   }

   static float[] ramp(float[] var0) {
      float[] var1 = new float[12];

      for (int var2 = 0; var2 < 3; var2++) {
         var1[var2] = var0[3 + var2] + (var0[6 + var2] - var0[3 + var2]) * 0.45F;
         var1[3 + var2] = var0[3 + var2];
         var1[6 + var2] = var0[var2];
         var1[9 + var2] = var0[var2] + (1.0F - var0[var2]) * 0.7F;
      }

      deepen(var1, 0.35F);
      return var1;
   }

   private static void sample(float[] var0, float var1, float[] var2) {
      byte var3;
      float var4;
      if (var1 < 0.3F) {
         var3 = 0;
         var4 = var1 / 0.3F;
      } else if (var1 < 0.62F) {
         var3 = 3;
         var4 = (var1 - 0.3F) / 0.32F;
      } else {
         var3 = 6;
         var4 = (var1 - 0.62F) / 0.38F;
      }

      var4 = var4 * var4 * (3.0F - 2.0F * var4);

      for (int var5 = 0; var5 < 3; var5++) {
         var2[var5] = var0[var3 + var5] + (var0[var3 + 3 + var5] - var0[var3 + var5]) * var4;
      }
   }

   private static void deepen(float[] var0, float var1) {
      float var2 = 0.2126F * var0[0] + 0.7152F * var0[1] + 0.0722F * var0[2];

      for (int var3 = 0; var3 < 3; var3++) {
         var0[var3] = Math.max(0.0F, (var2 + (var0[var3] - var2) * (1.0F + 0.6F * var1)) * (1.0F - 0.38F * var1));
      }
   }

   private static void rgb(int var0, float[] var1, int var2) {
      var1[var2] = (var0 >> 16 & 0xFF) / 255.0F;
      var1[var2 + 1] = (var0 >> 8 & 0xFF) / 255.0F;
      var1[var2 + 2] = (var0 & 0xFF) / 255.0F;
   }

   static int channel(float var0) {
      return Math.clamp((long)Math.round(var0 * 255.0F), 0, 255);
   }

private record a(int x, int width, int height, int frames, int[] ticks) {
}
}