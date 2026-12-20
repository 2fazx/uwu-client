package dev.uwuclient.packages.client.qs;

import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;

public final class xu {
   private static final ThreadLocal<xu.g> current = new ThreadLocal<>();

   private xu() {
   }

   public static class_239 pick(class_1297 var0, float var1, Supplier<class_239> var2) {
      class_310 var3 = class_310.method_1551();
      if (var3.method_1496() && xk.driving() && var0 == var3.field_1724) {
         xu.g var4 = current.get();
         current.set(new xu.g(var0, var1));

         class_239 var5;
         try {
            var5 = (class_239)var2.get();
         } finally {
            if (var4 == null) {
               current.remove();
            } else {
               current.set(var4);
            }
         }

         return var5;
      } else {
         return (class_239)var2.get();
      }
   }

   public static boolean applies(class_1297 var0) {
      xu.g var1 = current.get();
      return var1 != null && var1.camera == var0;
   }

   public static class_243 view(class_1297 var0) {
      float var1 = current.get().delta;
      return var0.method_5631(var0.method_5695(var1), var0.method_5705(var1) + xk.cameraYawOffset(var1));
   }

   public static class_243 eye(class_1297 var0, class_243 var1) {
      if (!n.cockpitActive()) {
         return var1;
      } else {
         float var2 = current.get().delta;
         class_243 var3 = var0.method_30950(var2).method_1031(0.0, var0.method_5751(), 0.0);
         return var3.method_35590(n.cockpitPosition(var2), xk.boarding(var2));
      }
   }

private record g(class_1297 camera, float delta) {
}
}
