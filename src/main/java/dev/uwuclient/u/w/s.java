package dev.uwuclient.u.w;

import dev.uwuclient.qo;
import dev.uwuclient.er.v;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.u.h;
import dev.uwuclient.u.r;
import dev.uwuclient.u.x;
import dev.uwuclient.u.g.z;
import java.util.List;
import net.minecraft.class_4587;
import net.minecraft.class_4608;
import net.minecraft.class_811;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class s extends r {
   private static final float DEG = (float) (Math.PI / 180.0);
   private static final float FILL = 0.94F;
   private static final float STAGE_MOVES = 0.35F;
   private static boolean broken;
   private final float[] stage = new float[18];
   private Matrix4f restSeen;
   private final Vector3f restMiddle = new Vector3f();
   private float restSize = 1.0F;
   private static final float HELD_SCALE = 3.0F;
   private static final float HELD_AT = 0.22F;
   private static final Vector3f GRIP = new Vector3f(0.0F, 0.07F, 0.0F);

   public s() {
      super("karambit");
   }

   @Override
   public String name() {
      return "Karambit";
   }

   @Override
   public String description() {
      return "A claw with a ring that spins round your finger";
   }

   @Override
   public String credit() {
      return "Model: \"knife\" by chernyi.r (CC BY 4.0)";
   }

   @Override
   public List<String> camos() {
      return d.names();
   }

   @Override
   public int[] swatch(String var1) {
      d.n var2 = d.of(var1);
      if (!var2.accent()) {
         return var2.swatch();
      } else {
         int var3 = 0xFF000000 | B0.m49();
         return new int[]{var3, v.lerp(var3, -1, 0.55F), -1};
      }
   }

   @Override
   public void warmUp() {
      dev.uwuclient.u.w.g.lod(0);
      dev.uwuclient.u.w.g.lod(1);
      super.warmUp();
   }

   @Override
   protected boolean ready() {
      if (broken) {
         return false;
      } else {
         try {
            dev.uwuclient.u.w.g.lod(0);
            return true;
         } catch (Throwable var2) {
            broken = true;
            qo.LOGGER.error("The karambit could not be loaded", var2);
            return false;
         }
      }
   }

   @Override
   protected void drawKnife(x var1, float[] var2) {
      q.submit(dev.uwuclient.u.w.g.lod(0), d.of(var1.camo), var1.poses, var1.collector, var1.light, class_4608.field_21444, var1.foil, q.SHEEN, false, true);
   }

   @Override
   public void drawItem(h var1) {
      if (this.ready()) {
         d.n var2 = d.of(var1.camo);
         class_4587 var3 = var1.poses;
         Vector3f var4 = new Vector3f(q.SHEEN);
         if (var1.camera != null) {
            var1.camera.transform(var4);
         }

         if (var1.context != class_811.field_4323 && var1.context != class_811.field_4320) {
            dev.uwuclient.u.g.r var5 = this.moves();
            if (var5 != null) {
               boolean var6 = var1.stage();
               this.measure(var5);
               Matrix4f var7 = new Matrix4f(this.restSeen);
               if (var6 && var1.stageTrick != null && this.stagePose(var1.stageTrick, var1.stageTime, this.stage)) {
                  Matrix4f var8 = var5.rig.local(this.stage, new Matrix4f());
                  Vector3f var9 = var8.getTranslation(new Vector3f()).mul(0.35F);
                  var7.mul(var8.setTranslation(var9));
               }

               float var10 = 0.94F / this.restSize;
               var3.method_46416(0.5F, 0.5F, 0.5F);
               var3.method_22905(var10, var10, var10);
               var3.method_46416(-this.restMiddle.x, -this.restMiddle.y, -this.restMiddle.z);
               var3.method_34425(var7);
               q.submit(dev.uwuclient.u.w.g.lod(var6 ? 0 : 1), var2, var3, var1.collector, var1.light, var1.overlay, var1.foil, var4, true, false);
            }
         } else {
            var3.method_46416(0.22F, 0.22F, 0.5F);
            var3.method_22907(new Quaternionf().rotationZ((float) (-Math.PI / 4)));
            var3.method_22905(3.0F, 3.0F, 3.0F);
            var3.method_46416(-GRIP.x, -GRIP.y, -GRIP.z);
            q.submit(dev.uwuclient.u.w.g.lod(1), var2, var3, var1.collector, var1.light, var1.overlay, var1.foil, var4, false, false);
         }
      }
   }

   private synchronized void measure(dev.uwuclient.u.g.r var1) {
      if (this.restSeen == null) {
         z.h var2 = var1.rig.solve(var1.rig.rest(), false, 1.0F, new z.h());
         Matrix4f var3 = new Matrix4f(var2.root).setTranslation(0.0F, 0.0F, 0.0F);
         dev.uwuclient.u.w.g var4 = dev.uwuclient.u.w.g.lod(1);
         Vector3f var5 = new Vector3f(Float.MAX_VALUE);
         Vector3f var6 = new Vector3f(-Float.MAX_VALUE);
         Vector3f var7 = new Vector3f();

         for (int var8 = 0; var8 < var4.vertices; var8++) {
            var3.transformPosition(var7.set(var4.x[var8], var4.y[var8], var4.z[var8]));
            var5.min(var7);
            var6.max(var7);
         }

         this.restMiddle.set(var5).add(var6).mul(0.5F);
         this.restSize = Math.max(var6.x - var5.x, var6.y - var5.y);
         this.restSeen = var3;
      }
   }
}
