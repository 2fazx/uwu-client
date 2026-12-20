package dev.uwuclient.packages.client.qs;

import dev.uwuclient.qs.t;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class v {
   private static final z ATTACK = new z();
   private static final z USE = new z();
   private static boolean lifecycleRegistered;
   private static float[] hover;
   private static long touches;
   private static final Matrix4f bodyMatrix = new Matrix4f();
   private static boolean framed;

   private v() {
   }

   public static void render(WorldRenderContext var0, Matrix4f var1) {
      if (!lifecycleRegistered) {
         lifecycleRegistered = true;
         ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0x -> {
            if (!n.cockpitActive()) {
               hover = null;
            }

            if (!xk.controlsAvailable(var0x) || !n.cockpitActive() || var0x.field_1724 == null || var0x.field_1724.method_6115()) {
               ATTACK.discard();
               USE.discard();
            }
         });
      }

      if (!f.capturing()) {
         bodyMatrix.set(var1);
         framed = true;
         t.f var2 = xk.spec().screen();
         if (n.cockpitActive() && var2 != null) {
            Matrix4f var3 = new Matrix4f(n.modelView()).mul(var1).invert();
            Vector3f var4 = var3.transformPosition(new Vector3f());
            Vector3f var5 = var3.transformDirection(new Vector3f(0.0F, 0.0F, -1.0F)).normalize();
            hover = intersect(var2, var4, var5);
            c.hover(hover);
         } else {
            hover = null;
            c.hover(null);
         }
      }
   }

   static Matrix4f bodyMatrix() {
      return bodyMatrix;
   }

   static boolean framed() {
      return framed;
   }

   private static float[] intersect(t.f var0, Vector3f var1, Vector3f var2) {
      Vector3f var3 = var0.normal();
      float var4 = var2.dot(var3);
      if (Math.abs(var4) < 1.0E-5F) {
         return null;
      } else {
         Vector3f var5 = var0.topLeft();
         float var6 = new Vector3f(var5).sub(var1).dot(var3) / var4;
         if (!(var6 <= 0.0F) && !(var6 > 2.5F)) {
            Vector3f var7 = new Vector3f(var1).add(new Vector3f(var2).mul(var6)).sub(var5);
            float var8 = var7.dot(var0.right()) / var0.width();
            float var9 = var7.dot(var0.down()) / var0.height();
            return var8 >= 0.0F && var8 <= 1.0F && var9 >= 0.0F && var9 <= 1.0F ? new float[]{var8, var9} : null;
         } else {
            return null;
         }
      }
   }

   public static void keyState(class_304 var0, boolean var1) {
      class_310 var2 = class_310.method_1551();
      if (var2 != null && var2.field_1690 != null) {
         z var3 = var0 == var2.field_1690.field_1886 ? ATTACK : (var0 == var2.field_1690.field_1904 ? USE : null);
         if (var3 != null) {
            var3.key(var1);
            if (!n.cockpitActive() || !xk.controlsAvailable(var2)) {
               var3.discard();
            }
         }
      }
   }

   public static boolean aimedAtScreen() {
      return hover != null && n.cockpitActive() && xk.controlsAvailable(class_310.method_1551());
   }

   public static float[] hoverUv() {
      return aimedAtScreen() ? (float[])hover.clone() : null;
   }

   public static long touches() {
      return touches;
   }

   public static boolean attack() {
      return activate(ATTACK);
   }

   public static boolean use() {
      return activate(USE);
   }

   public static boolean blockAttackHold() {
      if (!aimedAtScreen()) {
         return false;
      } else {
         stopDestroying();
         return true;
      }
   }

   private static boolean activate(z var0) {
      boolean var1 = var0.take();
      if (!aimedAtScreen()) {
         return false;
      } else {
         if (var1) {
            c.click(hover[0], hover[1]);
            touches++;
         }

         stopDestroying();
         return true;
      }
   }

   private static void stopDestroying() {
      class_636 var0 = class_310.method_1551().field_1761;
      if (var0 != null && var0.method_2923()) {
         var0.method_2925();
      }
   }

}
