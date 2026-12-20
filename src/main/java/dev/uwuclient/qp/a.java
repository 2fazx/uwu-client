package dev.uwuclient.qp;

import dev.uwuclient.eb.y;
import dev.uwuclient.er.v;
import dev.uwuclient.er.o.b;
import dev.uwuclient.er.o.z;
import dev.uwuclient.i.c;
import dev.uwuclient.loader.api.winter.B0;
import net.minecraft.class_310;

final class a extends s {
   private static final float CARD_W = 420.0F;
   private static final float CARD_H = 104.0F;
   private final dev.uwuclient.e7.m.h field;
   private String lastName = "";
   private float editedAt = -100.0F;

   a(k var1) {
      super(
         var1, "Your name", "What should we call you?", "Your profile shows this name and uwu client greets you with it. Your Minecraft name stays the same."
      );
      this.field = new dev.uwuclient.e7.m.h(new dev.uwuclient.e7.m.h.u() {
         @Override
         public String get() {
            return y.PROFILE.name.get();
         }

         @Override
         public void set(String var1) {
            y.PROFILE.name.set(var1);
         }

         @Override
         public int maxLength() {
            return y.PROFILE.name.maxLength();
         }

         @Override
         public String placeholder() {
            return "Type your name…";
         }
      }).onSubmit(var1::next);
   }

   static String minecraftName() {
      return c.plain(class_310.method_1551().method_1548().method_1676());
   }

   @Override
   void enter(float var1) {
      super.enter(var1);
      this.field.focus();
   }

   @Override
   void leave() {
      this.field.blur();
      y.PROFILE.name.set(y.PROFILE.name.get().trim());
   }

   @Override
   float height(float var1) {
      return 192.0F;
   }

   @Override
   void render(dev.uwuclient.e7.e.s var1, float var2, float var3, float var4, boolean var5) {
      dev.uwuclient.er.w var6 = var1.canvas;
      float var7 = var1.time;
      float var8 = Math.min(var4, 420.0F);
      float var9 = var2 + (var4 - var8) / 2.0F;
      String var10 = y.PROFILE.name.get().trim();
      if (!var10.equals(this.lastName)) {
         this.lastName = var10;
         this.editedAt = var7;
      }

      String var11 = var10.isEmpty() ? minecraftName() : var10;
      float var12 = this.in(var7, 3);
      var6.push();
      var6.translate(0.0F, (1.0F - var12) * 14.0F);
      var6.pushAlpha(var12);
      B0.m33(var6, var9, var3, var8, 104.0F, 22.0F, 0.35F, 0.35F);
      float var13 = 64.0F;
      float var14 = var9 + 22.0F + var13 / 2.0F;
      float var15 = var3 + 52.0F;
      var6.glowCircle(var14, var15, var13 / 2.0F, 22.0F, v.withAlpha(dev.uwuclient.e7.w.VIOLET, 0.28F));
      B0.m128(var6, var14, var15, var13, var11);
      var6.arc(
         var14,
         var15,
         var13 / 2.0F + 3.5F,
         1.4F,
         -90.0F,
         360.0F,
         v.withAlpha(dev.uwuclient.e7.w.PURPLE, 0.9F),
         v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.5F),
         false
      );
      float var16 = var14 + var13 / 2.0F + 20.0F;
      float var17 = var9 + var8 - 22.0F - var16;
      var6.text(dev.uwuclient.er.o.y.SEMIBOLD, "UWU CLIENT ID", var16, var3 + 28.0F, 9.5F, dev.uwuclient.e7.w.TEXT_3, b.LEFT, z.MIDDLE, 0.12F);
      B0.m35();
      String var18 = B0.m34(dev.uwuclient.er.o.y.SEMIBOLD, var11, 22.0F, var17, 0.0F);
      float var19 = Math.max(0.0F, 1.0F - (var7 - this.editedAt) / 0.5F);
      if (var19 > 0.01F && !var10.isEmpty()) {
         var6.textGlow(
            dev.uwuclient.er.o.y.SEMIBOLD,
            var18,
            var16,
            var3 + 53.0F,
            22.0F,
            v.withAlpha(dev.uwuclient.e7.w.MAGENTA, 0.45F * var19),
            b.LEFT,
            z.MIDDLE,
            -0.01F,
            2.0F,
            6.0F
         );
      }

      var6.text(
         dev.uwuclient.er.o.y.SEMIBOLD,
         var18,
         var16,
         var3 + 53.0F,
         22.0F,
         var10.isEmpty() ? dev.uwuclient.e7.w.TEXT_2 : dev.uwuclient.e7.w.TEXT,
         b.LEFT,
         z.MIDDLE,
         -0.01F
      );
      B0.m36();
      float var20 = var6.text(dev.uwuclient.er.o.y.MEDIUM, "Minecraft", var16, var3 + 79.0F, 11.5F, dev.uwuclient.e7.w.TEXT_3, b.LEFT, z.MIDDLE);
      B0.m35();
      var6.text(
         dev.uwuclient.er.o.y.MEDIUM,
         "  ·  " + B0.m34(dev.uwuclient.er.o.y.MEDIUM, minecraftName(), 11.5F, Math.max(20.0F, var17 - var20 - 20.0F), 0.0F),
         var16 + var20,
         var3 + 79.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.LEFT,
         z.MIDDLE
      );
      B0.m36();
      var6.popAlpha();
      var6.pop();
      float var21 = this.in(var7, 4);
      var6.pushAlpha(var21);
      float var22 = var3 + 104.0F + 22.0F + 16.0F + (1.0F - var21) * 10.0F;
      this.field.render(var1, var9, var22, var8, var5 && var21 > 0.8F);
      var6.text(
         dev.uwuclient.er.o.y.REGULAR,
         "Leave it empty to use your Minecraft name.",
         var2 + var4 / 2.0F,
         var22 + 16.0F + 18.0F,
         11.5F,
         dev.uwuclient.e7.w.TEXT_3,
         b.CENTER,
         z.MIDDLE
      );
      var6.popAlpha();
   }

   @Override
   boolean mouseDown(float var1, float var2, int var3) {
      return this.field.mouseDown(var1, var2);
   }

   @Override
   void mouseDrag(float var1, float var2) {
      this.field.mouseDrag(var1, var2);
   }

   @Override
   void mouseUp(float var1, float var2) {
      this.field.mouseUp();
   }

   @Override
   boolean keyPressed(int var1) {
      return this.field.keyPressed(var1);
   }

   @Override
   boolean charTyped(int var1) {
      if (!this.field.focused() && !Character.isISOControl(var1) && !Character.isWhitespace(var1)) {
         this.field.focus();
      }

      return this.field.charTyped(var1);
   }

   @Override
   boolean capturesKeys() {
      return this.field.focused();
   }
}
