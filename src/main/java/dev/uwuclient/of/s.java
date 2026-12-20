package dev.uwuclient.of;

import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.or.h;
import java.util.UUID;
import net.minecraft.class_1068;
import net.minecraft.class_2960;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class s {
   public static final float HEIGHT = 196.0F;
   private static final float TOP = 51.0F;
   private static final float BOTTOM = 8.0F;
   private static final float MOMENT = 2.8F;
   private static final float BLAST = 0.7F;
   private static final int READY = 0;
   private static final int POP = 1;
   private static final int COSTLY = 2;
   private static final int COUNT = 3;
   private static final class_2960 FOE = class_1068.method_4648(UUID.fromString("5a3f1c0e-7d2b-4e61-9c84-2b7f0d9e6a15")).comp_1626().comp_3627();
   private final b module;
   private final a pill = new a();
   private final Object hoverKey = new Object();
   private final Quaternionf turn = new Quaternionf();
   private final Vector3f v = new Vector3f();
   private final float[] gx = new float[8];
   private final float[] gy = new float[8];
   private final float[] gz = new float[8];
   private final int[] faces = new int[12];
   private final float[] depth = new float[12];
   private int moment;
   private float time;
   private float blast = 10.0F;
   private boolean shown;
   private float clock;
   private float x;
   private float y;
   private float w;
   private boolean interactive;

   public s(b var1) {
      this.module = var1;
   }

   public void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      this.x = var2;
      this.y = var3;
      this.w = var4;
      this.interactive = var5;
      dev.uwuclient.er.w var6 = var1.canvas;
      var6.text(dev.uwuclient.er.o.y.MEDIUM, "Every blast, before it goes off", var2, var3 + 10.0F, 13.5F, dev.uwuclient.e7.w.TEXT);
      var6.text(dev.uwuclient.er.o.y.REGULAR, "What it does to your target, and to you", var2, var3 + 30.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2);
      float var7 = var3 + 51.0F;
      float var8 = 137.0F;
      boolean var9 = var5 && var1.hover(this.hoverKey, var2, var7, var4, var8, dev.uwuclient.e7.e.s.a.HAND);
      this.clock = this.clock + var1.dt;
      this.time = this.time + var1.dt;
      this.blast = this.blast + var1.dt;
      if (this.time > 2.8F) {
         this.next();
      }

      this.stage();
      if (!this.shown) {
         this.pill.snap();
         this.shown = true;
      }

      this.pill.update(dev.uwuclient.ex.t.HOVER.dt(var1.dt));
      var6.roundRectGradient(var2, var7, var4, var8, 12.0F, 90.0F, B0.m32(-15396828), B0.m32(-16317171));
      var6.pushClip(var2, var7, var4, var8, 12.0F);
      float var10 = 34.0F;
      float var11 = var2 + var4 * 0.64F;
      float var12 = var7 + var8 * 0.56F;
      obsidian(var6, var11, var12, var10);
      this.crystal(var6, var11, var12 - var10 * 0.5F - 26.0F);
      var6.push();
      var6.translate(var11 - var10 - 14.0F, var12 + var10 * 0.3F);
      var6.scale(1.5F);
      this.pill.draw(var6);
      var6.pop();
      var6.popClip();
      var6.roundRectOutline(var2, var7, var4, var8, 12.0F, 1.0F, var9 ? B0.m32(1086692853) : B0.m32(633708021));
      var6.text(
         dev.uwuclient.er.o.y.MEDIUM,
         this.label(),
         var2 + 14.0F,
         var7 + 12.0F,
         8.5F,
         var9 ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT_3,
         dev.uwuclient.er.o.b.LEFT,
         z.TOP,
         0.08F
      );

      for (int var13 = 0; var13 < 3; var13++) {
         float var14 = var2 + var4 - 14.0F - (2 - var13) * 9.0F;
         var6.circle(var14, var7 + 16.0F, var13 == this.moment ? 2.6F : 2.0F, var13 == this.moment ? dev.uwuclient.e7.w.MAGENTA : 872415231);
      }
   }

   private String label() {
      return switch (this.moment) {
         case 0 -> "READY";
         case 1 -> "TOTEM POP";
         default -> this.module.requireTotem.enabled() ? "NO TOTEM" : "SELF DAMAGE";
      };
   }

   private void next() {
      this.blast = 0.0F;
      this.moment = (this.moment + 1) % 3;
      this.time = 0.0F;
   }

   private void stage() {
      switch (this.moment) {
         case 0:
            this.pill.show(false, true, FOE, 7.2F, false, true, 1.8F, false, false);
            break;
         case 1:
            this.pill.show(false, true, FOE, 9.6F, true, true, 2.1F, false, false);
            break;
         default:
            this.pill.show(false, true, FOE, 8.1F, false, true, 9.5F, true, this.module.requireTotem.enabled());
      }
   }

   private static void obsidian(dev.uwuclient.er.w var0, float var1, float var2, float var3) {
      float var4 = var3 * 0.5F;
      float var5 = var3 * 0.95F;
      var0.triangle(var1, var2 - var4, var1 + var3, var2, var1 - var3, var2, B0.m32(-14280638));
      var0.triangle(var1 - var3, var2, var1 + var3, var2, var1, var2 + var4, B0.m32(-14543559));
      var0.triangle(var1 - var3, var2, var1, var2 + var4, var1, var2 + var4 + var5, B0.m32(-15463388));
      var0.triangle(var1 - var3, var2, var1, var2 + var4 + var5, var1 - var3, var2 + var5, B0.m32(-15463388));
      var0.triangle(var1, var2 + var4, var1 + var3, var2, var1 + var3, var2 + var5, B0.m32(-15923175));
      var0.triangle(var1, var2 + var4, var1 + var3, var2 + var5, var1, var2 + var4 + var5, B0.m32(-15923175));
      float[][] var6 = new float[][]{{-0.45F, 0.1F}, {0.2F, -0.15F}, {0.5F, 0.12F}, {-0.1F, 0.28F}, {-0.7F, 0.7F}, {0.62F, 0.8F}, {-0.35F, 1.1F}, {0.3F, 1.2F}};

      for (float[] var10 : var6) {
         var0.circle(var1 + var10[0] * var3, var2 + var10[1] * var3, 1.3F, B0.m32(1890024447));
      }

      var0.line(var1 - var3, var2, var1, var2 + var4, 1.0F, B0.m32(818257397));
      var0.line(var1, var2 + var4, var1 + var3, var2, 1.0F, B0.m32(583376373));
   }

   private void crystal(dev.uwuclient.er.w var1, float var2, float var3) {
      float var4 = this.blast / 0.7F;
      if (var4 < 1.0F) {
         float var5 = 1.0F - (1.0F - var4) * (1.0F - var4);
         var1.glowCircle(var2, var3, 6.0F + 40.0F * var5, 26.0F, dev.uwuclient.er.v.withAlpha(B0.m32(-726785), 0.55F * (1.0F - var4)));
         var1.ring(
            var2, var3, 10.0F + 46.0F * var5, 2.0F * (1.0F - var4) + 0.5F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.8F * (1.0F - var4))
         );
      }

      float var9 = this.blast < 0.3F ? 0.0F : Math.min(1.0F, (this.blast - 0.3F) / 0.35F);
      float var6 = var9 >= 1.0F ? 1.0F : 1.0F - (float)Math.pow(1.0F - var9, 3.0) + 0.12F * (float)Math.sin(var9 * Math.PI);
      if (!(var6 <= 0.01F)) {
         float var7 = (float)Math.sin(this.clock * 1.8F) * 3.0F;
         var3 += var7;
         var1.glowCircle(var2, var3 + 34.0F - var7, 4.0F, 22.0F, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.28F * var6));
         var1.glowCircle(var2, var3, 6.0F, 24.0F * var6, dev.uwuclient.er.v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.35F));
         this.frame(var1, var2, var3, 22.0F * var6, this.clock * 0.9F, -1929379841);
         this.gem(var1, var2, var3, 13.5F * var6, this.clock * 1.3F);
         this.frame(var1, var2, var3, 16.0F * var6, -this.clock * 1.2F + 0.8F, 1509949439);
      }
   }

   private void frame(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5, int var6) {
      this.turn.identity().rotateAxis(var5, 0.45F, 1.0F, 0.3F);

      for (int var7 = 0; var7 < 8; var7++) {
         this.v.set((var7 & 1) == 0 ? -var4 : var4, (var7 & 2) == 0 ? -var4 : var4, (var7 & 4) == 0 ? -var4 : var4);
         this.turn.transform(this.v);
         this.gx[var7] = var2 + this.v.x;
         this.gy[var7] = var3 - this.v.y;
         this.gz[var7] = this.v.z;
      }

      for (int var11 = 0; var11 < 8; var11++) {
         for (byte var8 = 1; var8 < 8; var8 <<= 1) {
            int var9 = var11 | var8;
            if (var9 != var11) {
               float var10 = (this.gz[var11] + this.gz[var9]) / (4.0F * var4) + 0.5F;
               var1.line(this.gx[var11], this.gy[var11], this.gx[var9], this.gy[var9], 1.2F, dev.uwuclient.er.v.fade(var6, 0.45F + 0.55F * var10));
            }
         }
      }
   }

   private void gem(dev.uwuclient.er.w var1, float var2, float var3, float var4, float var5) {
      this.turn.identity().rotateX(0.32F).rotateY(var5);

      for (int var6 = 0; var6 < 6; var6++) {
         double var7 = var6 * Math.PI / 3.0;
         this.v.set((float)Math.cos(var7) * var4, 0.0F, (float)Math.sin(var7) * var4);
         this.put(var6);
      }

      this.v.set(0.0F, var4 * 1.3F, 0.0F);
      this.put(6);
      this.v.set(0.0F, -var4 * 1.15F, 0.0F);
      this.put(7);
      int[] var27 = this.faces;

      for (int var28 = 0; var28 < 12; var28++) {
         var27[var28] = var28;
         this.depth[var28] = this.gz[var28 % 6] + this.gz[(var28 + 1) % 6] + this.gz[var28 < 6 ? 6 : 7];
      }

      for (int var29 = 1; var29 < 12; var29++) {
         int var8 = var27[var29];

         int var9;
         for (var9 = var29 - 1; var9 >= 0 && this.depth[var27[var9]] > this.depth[var8]; var9--) {
            var27[var9 + 1] = var27[var9];
         }

         var27[var9 + 1] = var8;
      }

      for (int var30 = 0; var30 < 12; var30++) {
         int var31 = var27[var30];
         int var32 = var31 % 6;
         int var10 = (var31 + 1) % 6;
         int var11 = var31 < 6 ? 6 : 7;
         float var12 = this.gx[var32] - this.gx[var11];
         float var13 = this.gy[var32] - this.gy[var11];
         float var14 = this.gz[var32] - this.gz[var11];
         float var15 = this.gx[var10] - this.gx[var11];
         float var16 = this.gy[var10] - this.gy[var11];
         float var17 = this.gz[var10] - this.gz[var11];
         float var18 = var13 * var17 - var14 * var16;
         float var19 = var14 * var15 - var12 * var17;
         float var20 = var12 * var16 - var13 * var15;
         float var21 = this.gx[var32] + this.gx[var10] + this.gx[var11];
         float var22 = this.gy[var32] + this.gy[var10] + this.gy[var11];
         float var23 = this.gz[var32] + this.gz[var10] + this.gz[var11];
         if (var18 * var21 + var19 * var22 + var20 * var23 < 0.0F) {
            var18 = -var18;
            var19 = -var19;
            var20 = -var20;
         }

         float var24 = (float)Math.sqrt(var18 * var18 + var19 * var19 + var20 * var20);
         if (!(var24 < 1.0E-6F)) {
            float var25 = Math.clamp(0.35F + 0.45F * var19 / var24 + 0.35F * var20 / var24, 0.0F, 1.0F);
            int var26 = dev.uwuclient.er.v.lerp(var11 == 6 ? B0.m32(-8771895) : B0.m32(-11922561), var11 == 6 ? B0.m32(-15114) : B0.m32(-2925326), var25);
            var1.triangle(
               var2 + this.gx[var11], var3 - this.gy[var11], var2 + this.gx[var32], var3 - this.gy[var32], var2 + this.gx[var10], var3 - this.gy[var10], var26
            );
         }
      }
   }

   private void put(int var1) {
      this.turn.transform(this.v);
      this.gx[var1] = this.v.x;
      this.gy[var1] = this.v.y;
      this.gz[var1] = this.v.z;
   }

   public boolean mouseDown(float var1, float var2, int var3) {
      if (this.interactive && var3 == 0 && !(var1 < this.x) && !(var1 >= this.x + this.w) && !(var2 < this.y + 51.0F) && !(var2 >= this.y + 196.0F - 8.0F)) {
         this.next();
         B0.m37(h.CLICK);
         return true;
      } else {
         return false;
      }
   }
}
