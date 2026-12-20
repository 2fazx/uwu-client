package dev.uwuclient.u.u;

import dev.uwuclient.qo;
import dev.uwuclient.u.h;
import dev.uwuclient.u.r;
import dev.uwuclient.u.x;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_811;
import org.joml.Matrix4f;

public final class k extends r {
   private final float[] stage = new float[18];
   private static final float SLOT_SCALE = 1.08F;
   private static final float MIDDLE = -0.073F;
   private static final float HELD_SCALE = 0.92F;
   private static final float HELD_AT = 0.22F;
   private static final float HELD_GRIP = -0.3F;

   public k() {
      super("butterfly");
   }

   @Override
   public String name() {
      return "Butterfly Knife";
   }

   @Override
   public String description() {
      return "A balisong that flips open in your hand";
   }

   @Override
   public String credit() {
      return "Model: \"butterfly knife\" by Kreeptonit (CC BY 4.0)";
   }

   @Override
   public List<String> camos() {
      ArrayList var1 = new ArrayList();
      w.CAMOS.forEach(var1x -> var1.add(var1x.name()));
      return var1;
   }

   @Override
   public int[] swatch(String var1) {
      return w.camo(var1).swatch();
   }

   @Override
   public void warmUp() {
      w.model();
      super.warmUp();
   }

   @Override
   protected boolean ready() {
      return w.model() != null;
   }

   @Override
   protected void drawKnife(x var1, float[] var2) {
      z var3 = w.model();
      w.draw(
         var3, 1, rad(var2[15]), rad(var2[16]), w.camo(var1.camo), var1.poses, var1.collector, var1.light, class_4608.field_21444, var1.foil, null, false, true
      );
   }

   private static float rad(float var0) {
      return (float)Math.toRadians(var0);
   }

   @Override
   public void drawItem(h var1) {
      z var2 = w.model();
      if (var2 != null) {
         class_4587 var3 = var1.poses;
         w.e var4 = w.camo(var1.camo);
         float var5 = 0.0F;
         float var6 = 0.0F;
         boolean var7 = var1.context == class_811.field_4323 || var1.context == class_811.field_4320;
         if (var7) {
            var3.method_46416(0.22F, 0.22F, 0.5F);
            var3.method_34425(new Matrix4f().rotateZ((float)Math.toRadians(-45.0)));
            var3.method_22905(0.92F, 0.92F, 0.92F);
            var3.method_46416(0.0F, 0.3F, 0.0F);
         } else {
            var3.method_46416(0.5F, 0.5F, 0.5F);
            var3.method_34425(new Matrix4f().rotateZ((float)Math.toRadians(-45.0)));
            var3.method_22905(1.08F, 1.08F, 1.08F);
            var3.method_46416(0.0F, 0.073F, 0.0F);
            dev.uwuclient.u.g.r var8 = this.moves();
            if (var1.stage() && var1.stageTrick != null && var8 != null && this.stagePose(var1.stageTrick, var1.stageTime, this.stage)) {
               Matrix4f var9 = var8.rig.local(this.stage, new Matrix4f());
               var3.method_46416(0.0F, -0.073F, 0.0F);
               var3.method_34425(new Matrix4f().translation(0.0F, 0.073F, 0.0F).mul(var9).translate(0.0F, -0.073F, 0.0F));
               var3.method_46416(0.0F, 0.073F, 0.0F);
               var5 = rad(this.stage[15]);
               var6 = rad(this.stage[16]);
            }
         }

         w.draw(var2, var1.stage() ? 0 : 2, var5, var6, var4, var3, var1.collector, var1.light, var1.overlay, var1.foil, var1.camera, !var7, false);
      }
   }

   @Override
   public boolean dev(class_1268 var1, String[] var2) {
      if (var2.length > 0 && var2[0].equals("timing")) {
         qo.LOGGER.info("[knives] butterfly: {} (fps {})", w.timing(), class_310.method_1551().method_47599());
         return true;
      } else {
         return super.dev(var1, var2);
      }
   }
}
