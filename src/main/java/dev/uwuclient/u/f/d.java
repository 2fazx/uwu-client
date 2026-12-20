package dev.uwuclient.u.f;

import dev.uwuclient.qo;
import dev.uwuclient.u.h;
import dev.uwuclient.u.r;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class d extends r {
   private static final float SLOT_SCALE = 1.62F;
   private static final float MIDDLE = -0.0155F;
   private static final float HELD_SCALE = 0.85F;
   private static final float HELD_AT = 0.22F;
   private static final float GRIP = -0.205F;
   private final float[] stage = new float[18];

   public d() {
      super("hunting");
   }

   @Override
   public String name() {
      return "Hunting Knife";
   }

   @Override
   public String description() {
      return "A folding knife that flicks open and locks";
   }

   @Override
   public String credit() {
      return "Model: \"Hunting Knife [4K]\" by Lyndschoko (CC BY 4.0)";
   }

   @Override
   public List<String> camos() {
      ArrayList var1 = new ArrayList();
      dev.uwuclient.u.f.o.CAMOS.forEach(var1x -> var1.add(var1x.name()));
      return var1;
   }

   @Override
   public int[] swatch(String var1) {
      dev.uwuclient.u.f.o.b var2 = dev.uwuclient.u.f.o.camo(var1);
      return new int[]{var2.swatchA(), var2.swatchB()};
   }

   @Override
   public void warmUp() {
      dev.uwuclient.u.f.o.model();
      super.warmUp();
   }

   @Override
   protected boolean ready() {
      return dev.uwuclient.u.f.o.model() != null;
   }

   @Override
   protected void drawKnife(dev.uwuclient.u.x var1, float[] var2) {
      class_4587 var3 = var1.poses;
      int var4 = dev.uwuclient.u.f.o.size(class_310.method_1551().method_22683().method_4506() * 0.35F * var1.size);
      dev.uwuclient.u.f.o.draw(
         dev.uwuclient.u.f.o.model(),
         var2[15],
         dev.uwuclient.u.f.o.camo(var1.camo),
         var4,
         var3,
         var1.collector,
         var1.light,
         class_4608.field_21444,
         var1.foil,
         dev.uwuclient.u.f.o.j.VIEW,
         null,
         var3.method_23760().method_23761().determinant3x3() < 0.0F
      );
   }

   @Override
   public void drawItem(h var1) {
      x var2 = dev.uwuclient.u.f.o.model();
      if (var2 != null) {
         class_4587 var3 = var1.poses;
         dev.uwuclient.u.f.o.b var4 = dev.uwuclient.u.f.o.camo(var1.camo);
         float var5 = 0.0F;
         if (var1.context != class_811.field_4323 && var1.context != class_811.field_4320) {
            var3.method_46416(0.5F, 0.5F, 0.5F);
            var3.method_34425(new Matrix4f().rotationZ((float)Math.toRadians(45.0)));
            var3.method_22905(1.62F, 1.62F, 1.62F);
            var3.method_46416(0.0155F, 0.0F, 0.0F);
            dev.uwuclient.u.g.r var6 = this.moves();
            if (var1.stage() && var1.stageTrick != null && var6 != null && this.stagePose(var1.stageTrick, var1.stageTime, this.stage)) {
               Matrix4f var7 = var6.rig.local(this.stage, new Matrix4f());
               var3.method_34425(var7.setTranslation(var7.getTranslation(new Vector3f()).mul(0.4F)));
               var5 = this.stage[15];
            }

            dev.uwuclient.u.f.o.draw(
               var2, var5, var4, var1.stage() ? 512 : 64, var3, var1.collector, var1.light, var1.overlay, var1.foil, dev.uwuclient.u.f.o.j.FLAT, null, false
            );
         } else {
            var3.method_46416(0.22F, 0.22F, 0.5F);
            var3.method_34425(new Matrix4f().rotationZ((float)Math.toRadians(45.0)));
            var3.method_22905(0.85F, 0.85F, 0.85F);
            var3.method_46416(0.205F, 0.0F, 0.0F);
            dev.uwuclient.u.f.o.draw(
               var2, 0.0F, var4, 128, var3, var1.collector, var1.light, var1.overlay, var1.foil, dev.uwuclient.u.f.o.j.WORLD, var1.camera, false
            );
         }
      }
   }

   @Override
   public boolean dev(class_1268 var1, String[] var2) {
      if (var2.length > 0 && var2[0].equals("timing")) {
         class_310 var3 = class_310.method_1551();
         qo.LOGGER
            .info(
               "[knives] hunting: {} (fps {}, arms {})",
               new Object[]{dev.uwuclient.u.f.o.timing(), var3.method_47599(), var3.field_1724 == null ? "?" : var3.field_1724.method_52814().comp_1629()}
            );
         return true;
      } else {
         return super.dev(var1, var2);
      }
   }
}
