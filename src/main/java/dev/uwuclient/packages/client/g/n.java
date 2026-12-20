package dev.uwuclient.packages.client.g;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.uwuclient.e7.e.s;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.er.t;
import dev.uwuclient.er.w;
import dev.uwuclient.er.o.b;
import dev.uwuclient.ex.z;
import dev.uwuclient.or.h;
import dev.uwuclient.packages.client.o2.f;
import dev.uwuclient.packages.client.or.x;
import dev.uwuclient.stream.S2354;
import java.util.ArrayList;
import net.minecraft.class_11876;
import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;

public final class n extends class_437 {
   private static final v[] WORLD = new v[]{
      y.SKY, y.TIME, y.HAZE, y.MIST, y.AMBIENCE, y.WEATHER, y.CHROMA, y.CYBERSPACE, y.BOKEH, y.CUTE_WORLD, y.GLASS, y.XRAY, y.AURA, y.TRAIL
   };
   private static final int NAMED = 3;
   static n current;
   private final class_437 parent;
   private final s f = new s();
   private final z split = new z(1.04F, 60.0F, 14.5F);
   private final z handle = z.smooth(0.0F);
   private final z held = z.smooth(0.0F);
   private final z fade = z.smooth(0.0F);
   private boolean dragging;
   private boolean pointerDown;
   private boolean hidGui;
   private boolean closing;
   private float closingFor;
   private float lastX;
   private String visuals = "";
   private float visualsAge = 1.0F;

   private n(class_437 var1) {
      super(class_2561.method_43470("Compare"));
      this.parent = var1;
   }

   public static void open(class_437 var0) {
      class_310 var1 = class_310.method_1551();
      if (var1.field_1724 != null && var1.field_1687 != null) {
         var1.method_1507(new n(var0));
      }
   }

   protected void method_25426() {
      if (current != this) {
         current = this;
         S2354.comparing = true;
         this.hidGui = this.field_22787.field_1690.field_1842;
         this.field_22787.field_1690.field_1842 = true;
         this.split.snap(-0.04F).target(0.5F);
         x.play(h.OPEN);
      }
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
   }

   public void method_25432() {
      S2354.comparing = false;
      this.field_22787.field_1690.field_1842 = this.hidGui;
      if (current == this) {
         current = null;
      }
   }

   public void method_25419() {
      if (!this.closing) {
         this.closing = true;
         this.dragging = false;
         this.split.target(-0.04F);
         x.play(h.CLOSE);
      }
   }

   void to(float var1) {
      this.split.target(class_3532.method_15363(var1, 0.0F, 1.0F));
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      t var5 = t.get();
      float var6 = Math.min(0.1F, var5.delta());
      var5.setUserScale(y.INTERFACE.scale.floatValue());
      w var7 = var5.canvas();
      float var8 = var5.mouseX();
      float var9 = var5.mouseY();
      this.f.begin(var7, var5.time(), var6, var8, var9, this.pointerDown);
      float var10 = var7.width();
      float var11 = var7.height();
      if (this.closing) {
         this.closingFor += var6;
         if (this.closingFor > 0.75F || dev.uwuclient.ex.t.reduced() && this.split.value() <= 0.0F) {
            this.field_22787.method_1507(this.parent);
            return;
         }
      }

      float var12;
      if (this.dragging) {
         float var13 = class_3532.method_15363(var8 / var10, 0.0F, 1.0F);
         var12 = class_3532.method_16439(1.0F - (float)Math.exp(-var6 * 24.0F), this.split.value(), var13);
         this.split.snap(var12).target(var12);
      } else {
         var12 = this.split.update(var6);
      }

      float var25 = class_3532.method_15363(var12, -0.05F, 1.05F) * var10;
      float var14 = this.fade.target(this.closing ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.MENU.dt(var6));
      GpuTextureView var15 = S2354.get().cleanView();
      float var16 = Math.min(var25, var10);
      if (var15 != null && var16 > 0.5F) {
         var7.rect(0.0F, 0.0F, var16, var11, -16777216);
         var7.screenPicture(
            var15, RenderSystem.getSamplerCache().method_75294(FilterMode.LINEAR), 0.0F, 0.0F, var16, var11, 0.0F, 1.0F, var16 / var10, 0.0F, 0.0F
         );
      }

      int var17 = dev.uwuclient.packages.client.e7.x.accent();
      float var18 = var6 > 0.0F ? Math.abs(var25 - this.lastX) / var6 : 0.0F;
      this.lastX = var25;
      boolean var19 = Math.abs(var8 - var25) < 40.0F && Math.abs(var9 - var11 / 2.0F) < 40.0F;
      float var20 = this.handle.target(!this.dragging && !var19 ? 0.0F : 1.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
      float var21 = this.held.target(this.dragging ? 1.0F : 0.0F).update(dev.uwuclient.ex.t.HOVER.dt(var6));
      if (var25 > -2.0F && var25 < var10 + 2.0F) {
         float var22 = 0.1F + 0.12F * var21 + Math.min(0.15F, var18 / 9000.0F);
         var7.line(var25, 0.0F, var25, var11, 22.0F, dev.uwuclient.er.v.withAlpha(var17, var22 * 0.6F));
         var7.line(var25, 0.0F, var25, var11, 8.0F, dev.uwuclient.er.v.withAlpha(var17, var22));
         var7.rect(var25 - 1.0F, 0.0F, 2.0F, var11, dev.uwuclient.er.v.withAlpha(-1, 0.92F));
         float var23 = var11 / 2.0F;
         float var24 = 23.0F + 3.0F * var20 + 2.0F * var21;
         var7.shadow(var25 - var24, var23 - var24 + 4.0F, 2.0F * var24, 2.0F * var24, var24, 18.0F, 1711276032);
         var7.glass(var25 - var24, var23 - var24, 2.0F * var24, 2.0F * var24, var24, dev.uwuclient.e7.w.GLASS_TINT);
         var7.circle(var25, var23, var24, dev.uwuclient.er.v.withAlpha(var17, 0.12F + 0.18F * var21));
         var7.ring(var25, var23, var24, 1.3F, dev.uwuclient.er.v.withAlpha(-1, 0.45F + 0.35F * var20));
         var7.icon("chevrons-left-right", var25, var23, 17.0F, dev.uwuclient.e7.w.TEXT);
      }

      this.visualsAge += var6;
      if (this.visualsAge > 0.25F) {
         this.visualsAge = 0.0F;
         this.visuals = visuals();
      }

      var7.pushAlpha(var14);
      this.side(var7, var25, var10, true);
      this.side(var7, var25, var10, false);
      String var26 = "Drag the line through your world  ·  Esc to close";
      float var27 = var7.textWidth(dev.uwuclient.er.o.y.MEDIUM, var26, 11.5F) + 34.0F;
      float var28 = var11 - 44.0F;
      var7.shadow(var10 / 2.0F - var27 / 2.0F, var28 + 2.0F, var27, 30.0F, 15.0F, 14.0F, 1140850688);
      var7.glass(var10 / 2.0F - var27 / 2.0F, var28, var27, 30.0F, 15.0F, dev.uwuclient.e7.w.GLASS_TINT);
      var7.roundRectOutline(var10 / 2.0F - var27 / 2.0F, var28, var27, 30.0F, 15.0F, 1.0F, 520093695);
      var7.text(dev.uwuclient.er.o.y.MEDIUM, var26, var10 / 2.0F, var28 + 15.0F, 11.5F, dev.uwuclient.e7.w.TEXT_2, b.CENTER, dev.uwuclient.er.o.z.MIDDLE);
      var7.popAlpha();
      if (this.dragging || var20 > 0.5F) {
         var1.method_74037(class_11876.field_62457);
      }
   }

   private void side(w var1, float var2, float var3, boolean var4) {
      String var5 = var4 ? "Minecraft" : "uwu client";
      boolean var6 = !var4 && this.visuals.isEmpty();
      String var7 = var4 ? "As the game draws it" : (var6 ? "Switch on a visual to see it here" : this.visuals);
      boolean var8 = !var4 && !var6;
      if (var8) {
         dev.uwuclient.packages.client.o2.f.pause();
      }

      float var9 = var1.textWidth(dev.uwuclient.er.o.y.REGULAR, var7, 11.0F);
      if (var8) {
         dev.uwuclient.packages.client.o2.f.resume();
      }

      float var10 = Math.max(var1.textWidth(dev.uwuclient.er.o.y.SEMIBOLD, var5, 14.0F), var9) + 44.0F;
      float var11 = 50.0F;
      float var12 = 26.0F;
      float var13 = var4 ? var2 - 20.0F - var10 : var2 + 20.0F;
      float var14 = var4 ? var2 - 20.0F : var3 - var2 - 20.0F;
      float var15 = class_3532.method_15363((var14 - var10 - 8.0F) / 70.0F, 0.0F, 1.0F);
      if (!(var15 <= 0.001F)) {
         int var16 = var4 ? -6645080 : dev.uwuclient.packages.client.e7.x.accent();
         var1.pushAlpha(var15);
         var1.shadow(var13, var12, var10, var11, 16.0F, 18.0F, 1140850688);
         var1.glass(var13, var12, var10, var11, 16.0F, dev.uwuclient.e7.w.GLASS_TINT);
         var1.roundRectOutline(
            var13, var12, var10, var11, 16.0F, 1.0F, var4 ? 520093695 : dev.uwuclient.er.v.withAlpha(dev.uwuclient.packages.client.e7.x.accent(), 0.45F)
         );
         var1.glowCircle(var13 + 20.0F, var12 + 17.0F, 4.0F, 10.0F, dev.uwuclient.er.v.withAlpha(var16, 0.5F));
         var1.circle(var13 + 20.0F, var12 + 17.0F, 4.0F, var16);
         var1.text(dev.uwuclient.er.o.y.SEMIBOLD, var5, var13 + 32.0F, var12 + 17.0F, 14.0F, dev.uwuclient.e7.w.TEXT, b.LEFT, dev.uwuclient.er.o.z.MIDDLE);
         if (var8) {
            dev.uwuclient.packages.client.o2.f.pause();
         }

         var1.text(
            dev.uwuclient.er.o.y.REGULAR,
            var7,
            var13 + 32.0F,
            var12 + 35.0F,
            11.0F,
            var6 ? dev.uwuclient.e7.w.TEXT_3 : dev.uwuclient.e7.w.TEXT_2,
            b.LEFT,
            dev.uwuclient.er.o.z.MIDDLE
         );
         if (var8) {
            dev.uwuclient.packages.client.o2.f.resume();
         }

         var1.popAlpha();
      }
   }

   private static String visuals() {
      ArrayList var0 = new ArrayList();

      for (v var4 : WORLD) {
         if (var4.enabled() && y.all().contains(var4)) {
            var0.add(dev.uwuclient.packages.client.o2.f.tr(var4.name()));
         }
      }

      return var0.size() <= 4 ? String.join("  ·  ", var0) : String.join("  ·  ", var0.subList(0, 3)) + "  ·  +" + (var0.size() - 3);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      this.pointerDown = true;
      if (!this.closing && var1.method_74245() == 0) {
         this.dragging = true;
         x.play(h.CLICK, 1.1F, 0.6F);
      }

      return true;
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      return true;
   }

   public boolean method_25406(class_11909 var1) {
      this.pointerDown = false;
      if (this.dragging) {
         this.dragging = false;
         x.play(h.SLIDER_TICK);
      }

      return true;
   }

   public boolean method_25404(class_11908 var1) {
      switch (var1.comp_4795()) {
         case 256:
            this.method_25419();
         case 257:
         case 258:
         case 259:
         case 260:
         case 261:
         case 264:
         case 265:
         case 266:
         case 267:
         default:
            break;
         case 262:
            this.split.target(class_3532.method_15363(this.split.target() + 0.05F, 0.0F, 1.0F));
            break;
         case 263:
            this.split.target(class_3532.method_15363(this.split.target() - 0.05F, 0.0F, 1.0F));
            break;
         case 268:
            this.split.target(0.0F);
            break;
         case 269:
            this.split.target(1.0F);
      }

      return true;
   }

   public static void dev(String var0) {
      String[] var1 = var0.split(";");
      String var2 = var1[0].trim();
      switch (var2) {
         case "open":
            open(class_310.method_1551().field_1755);
            break;
         case "to":
            if (current != null) {
               current.to(Float.parseFloat(var1[1]));
            }
            break;
         case "close":
            if (current != null) {
               current.method_25419();
            }
      }
   }

}
