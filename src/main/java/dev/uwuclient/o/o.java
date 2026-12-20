package dev.uwuclient.o;

import net.minecraft.class_11908;
import net.minecraft.class_11909;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public final class o extends class_437 {
   private final class_437 parent;

   public o(class_437 var1) {
      super(class_2561.method_43470("HUD editor"));
      this.parent = var1;
   }

   protected void method_25426() {
      a.beginScreen(this);
   }

   public void method_25432() {
      a.endScreen();
   }

   public void method_25419() {
      this.field_22787.method_1507(this.parent);
   }

   public boolean method_25421() {
      return false;
   }

   public void method_25420(class_332 var1, int var2, int var3, float var4) {
      if (this.field_22787.field_1687 == null) {
         this.method_57728(var1, var4);
      }
   }

   public void method_25394(class_332 var1, int var2, int var3, float var4) {
      if (this.field_22787.field_1687 == null) {
         q.extract(var1, this.field_22787.method_61966());
      }

      a.renderOverlay(var1, this);
   }

   private static float hud(double var0) {
      return dev.uwuclient.er.t.get().hudFromGui(var0);
   }

   public boolean method_25402(class_11909 var1, boolean var2) {
      return a.mouseClicked(hud(var1.comp_4798()), hud(var1.comp_4799()), var1.method_74245());
   }

   public boolean method_25403(class_11909 var1, double var2, double var4) {
      return a.mouseDragged(hud(var1.comp_4798()), hud(var1.comp_4799()));
   }

   public boolean method_25406(class_11909 var1) {
      return a.mouseReleased(hud(var1.comp_4798()), hud(var1.comp_4799()));
   }

   public boolean method_25401(double var1, double var3, double var5, double var7) {
      return a.mouseScrolled(hud(var1), hud(var3), var7);
   }

   public boolean method_25404(class_11908 var1) {
      return a.keyPressed(var1.comp_4795()) || super.method_25404(var1);
   }
}
