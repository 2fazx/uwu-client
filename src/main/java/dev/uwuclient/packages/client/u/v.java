package dev.uwuclient.packages.client.u;

import dev.uwuclient.u.e;
import dev.uwuclient.u.h;
import dev.uwuclient.u.k;
import dev.uwuclient.u.q;
import java.util.function.Consumer;
import net.minecraft.class_10444;
import net.minecraft.class_10515;
import net.minecraft.class_11566;
import net.minecraft.class_11659;
import net.minecraft.class_1799;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_804;
import net.minecraft.class_811;
import net.minecraft.class_10444.class_10445;
import net.minecraft.class_10444.class_10446;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public final class v {
   private static final v.g RENDERER = new v.g();
   private static final class_804 THIRD_RIGHT = transform(0.0F, -90.0F, 55.0F, 0.0F, 4.0F, 0.5F, 0.85F);
   private static final class_804 THIRD_LEFT = transform(0.0F, 90.0F, -55.0F, 0.0F, 4.0F, 0.5F, 0.85F);
   private static final Vector3fc[] CUBE = new Vector3fc[8];
   private static int revision;

   private v() {
   }

   public static boolean update(class_10444 var0, class_1799 var1, class_811 var2, class_11566 var3) {
      if (!shown(var1, var2, var3)) {
         return false;
      } else {
         k var4 = q.selected();
         v.z var5 = new v.z(var4, q.camo(var4));
         var0.method_70946(RENDERER);
         var0.method_70946(var5);
         if (revision != 0) {
            var0.method_70946(revision);
         }

         class_10446 var6 = var0.method_65601();
         if (var1.method_7958()) {
            var6.method_65615(class_10445.field_55342);
            var0.method_70947();
            var0.method_70946(class_10445.field_55342);
         }

         var6.method_65617(RENDERER, var5);
         var6.method_67996(false);
         var6.method_67993(var2 == class_811.field_4323 ? THIRD_LEFT : (var2 == class_811.field_4320 ? THIRD_RIGHT : class_804.field_4284));
         var6.method_67995(() -> CUBE);
         return true;
      }
   }

   public static boolean shown(class_1799 var0, class_811 var1, class_11566 var2) {
      e var3 = q.module();
      if (!var3.enabled() || !q.sword(var0)) {
         return false;
      } else if (var1 == class_811.field_4317) {
         return true;
      } else if (var1 != class_811.field_4323 && var1 != class_811.field_4320) {
         return false;
      } else {
         class_746 var4 = class_310.method_1551().field_1724;
         if (var4 != null && var2 == var4) {
            boolean var5 = var4.method_6079() == var0 && var4.method_6047() != var0;
            return !var5 || var3.offhand.enabled();
         } else {
            return false;
         }
      }
   }

   public static void retune() {
      revision++;
   }

   private static class_804 transform(float var0, float var1, float var2, float var3, float var4, float var5, float var6) {
      return new class_804(new Vector3f(var0, var1, var2), new Vector3f(var3 / 16.0F, var4 / 16.0F, var5 / 16.0F), new Vector3f(var6, var6, var6));
   }

   static {

      for (int var0 = 0; var0 < 8; var0++) {
         CUBE[var0] = new Vector3f(var0 & 1, var0 >> 1 & 1, var0 >> 2 & 1);
      }
   }

   private static final class g implements class_10515<v.z> {
      public void submit(v.z var1, class_811 var2, class_4587 var3, class_11659 var4, int var5, int var6, boolean var7, int var8) {
         if (var1 != null) {
            var3.method_22903();

            try {
               var1.kind()
                  .drawItem(
                     new h(
                        var2,
                        var3,
                        var4,
                        var5,
                        var6,
                        var7,
                        var1.camo(),
                        var2 == class_811.field_4317 ? null : class_310.method_1551().field_1773.method_19418().method_23767(),
                        -1.0F,
                        null
                     )
                  );
            } finally {
               var3.method_22909();
            }
         }
      }

      public void method_72175(Consumer<Vector3fc> var1) {
         for (Vector3fc var5 : v.CUBE) {
            var1.accept(var5);
         }
      }

      public v.z extractArgument(class_1799 var1) {
         return null;
      }

      public v.z method_65695(class_1799 var1) {
         return this.extractArgument(var1);
      }

      public void method_65694(v.z var1, class_811 var2, class_4587 var3, class_11659 var4, int var5, int var6, boolean var7, int var8) {
         this.submit(var1, var2, var3, var4, var5, var6, var7, var8);
      }

}

   record z(k kind, String camo) {
}
}
