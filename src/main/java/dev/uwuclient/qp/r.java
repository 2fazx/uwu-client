package dev.uwuclient.qp;

import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.y;
import dev.uwuclient.er.o.z;
import dev.uwuclient.loader.api.winter.B0;

final class r extends s {
   private static final String[] GREETINGS = new String[]{"Welcome", "Добро пожаловать"};
   private static final float TILT = -0.1F;
   private static dev.uwuclient.er.m.t mark;
   private final h start = new h();

   r(k var1) {
      super(var1, "", "Welcome to uwu client", "A few quick questions and uwu client is all yours. It takes about a minute.");
   }

   @Override
   boolean full() {
      return true;
   }

   @Override
   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      dev.uwuclient.er.w var6 = var1.canvas;
      if (mark == null) {
         mark = dev.uwuclient.er.m.t.load("textures/brand/mark.png");
      }

      float var7 = var6.width();
      float var8 = var6.height();
      float var9 = var1.time;
      boolean var10 = dev.uwuclient.ex.t.reduced();
      float var11 = var7 / 2.0F;
      float var12 = Math.max(80.0F, Math.min(120.0F, var8 * 0.15F));
      float var13 = var12 * mark.aspect();
      float var14 = var10 ? 0.0F : (float)Math.sin(var9 * 1.1F) * 3.5F;
      float var15 = var8 * 0.335F + var14;
      float var16 = this.in(var9, 0);
      float var17 = dev.uwuclient.ex.s.CUBIC_OUT.apply(q.clamp01((var9 - this.enteredAt - 0.15F) / 1.1F));
      float var18 = var10 ? 0.9F : 0.84F + 0.16F * (float)Math.sin(var9 * 1.3F);
      float var19 = var10 ? 0.0F : Math.max(0.0F, 1.0F - Math.abs((var9 - this.enteredAt - 0.45F) / 0.45F));
      var6.glowCircle(var11, var15, var12 * 0.5F, var12 * (1.4F + 0.6F * var19), v.withAlpha(B0.m114(-3069451), (0.22F * var18 + 0.2F * var19) * var16));
      var6.glowCircle(var11, var15, var12 * 0.28F, var12 * 0.8F, v.withAlpha(B0.m114(-7860231), 0.2F * var16));
      float var20 = var12 * 1.55F;
      float var21 = var20 * 0.22F;
      float var22 = var15 + var12 * 0.12F;
      q.ring(var6, var11, var22, var20, var21, -0.1F, var16, false, var17);
      q.moons(var6, var11, var22, var20, var21, -0.1F, var9, var16 * var17, false, 3);
      float var23 = 0.84F + 0.16F * var16;
      var6.push();
      var6.scaleAround(var23, var11, var15);
      var6.logo(mark, var11 - var13 / 2.0F, var15 - var12 / 2.0F, var13, var12, v.withAlpha(-1, var16));
      var6.pop();
      q.ring(var6, var11, var22, var20, var21, -0.1F, var16, true, var17);
      q.moons(var6, var11, var22, var20, var21, -0.1F, var9, var16 * var17, true, 3);
      float var24 = var15 - var14 + var12 / 2.0F + var21 + 44.0F;
      float var25 = 3.4F;
      float var26 = var10 ? 0.5F / var25 : (Math.max(0.0F, var9 - this.enteredAt - 1.4F) + 0.5F) / var25;
      int var27 = (int)Math.floor(var26) % GREETINGS.length;
      float var28 = (var26 - (float)Math.floor(var26)) * var25;
      float var29 = var28 > var25 - 0.45F ? 1.0F - (var28 - (var25 - 0.45F)) / 0.45F : Math.min(1.0F, var28 / 0.45F);
      B0.m35();
      q.eyebrow(var6, GREETINGS[var27], var11, var24 + (1.0F - this.in(var9, 1)) * 8.0F, this.in(var9, 1) * dev.uwuclient.ex.s.SMOOTHSTEP.apply(var29));
      B0.m36();
      float var30 = this.in(var9, 2);
      var6.pushAlpha(var30);
      var6.text(y.BOLD, this.title, var11, var24 + 40.0F + (1.0F - var30) * 12.0F, 40.0F, dev.uwuclient.e7.w.TEXT, b.CENTER, z.MIDDLE, -0.015F);
      var6.popAlpha();
      float var31 = this.in(var9, 3);
      var6.pushAlpha(var31);
      float var32 = Math.min(520.0F, var7 - 64.0F);
      var6.paragraph(
         y.REGULAR, this.subtitle, var11 - var32 / 2.0F, var24 + 72.0F + (1.0F - var31) * 10.0F, 14.5F, var32, 1.45F, dev.uwuclient.e7.w.TEXT_2, b.CENTER
      );
      var6.popAlpha();
      float var33 = this.in(var9, 4);
      float var34 = 48.0F;
      String var35 = "Get started";
      float var36 = h.width(var6, var35, null, "arrow-right", var34);
      float var37 = var24 + 150.0F + (1.0F - var33) * 12.0F;
      var6.pushAlpha(var33);
      this.start.render(var1, var11 - var36 / 2.0F, var37, var34, var35, null, "arrow-right", h.u.PRIMARY, true, var5 && var33 > 0.6F);
      var6.text(y.MEDIUM, "or press Enter", var11, var37 + var34 / 2.0F + 22.0F, 11.5F, dev.uwuclient.e7.w.TEXT_3, b.CENTER, z.MIDDLE);
      var6.popAlpha();
   }

   @Override
   boolean mouseDown(float var1, float var2, int var3) {
      if (var3 == 0 && this.start.hit(var1, var2)) {
         this.screen.next();
         return true;
      } else {
         return false;
      }
   }

   @Override
   boolean keyPressed(int var1) {
      return var1 == 32 && this.screen.next();
   }
}
