package dev.uwuclient.u;

import dev.uwuclient.qo;
import dev.uwuclient.eb.y;
import dev.uwuclient.u.f.d;
import dev.uwuclient.u.w.s;
import java.util.List;
import net.minecraft.class_1268;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3489;

public final class q {
   public static final List<k> KINDS = List.of(new dev.uwuclient.u.u.k(), new s(), new d());

   private q() {
   }

   public static e module() {
      return y.KNIVES;
   }

   public static void warmUp() {
      for (k var1 : KINDS) {
         try {
            var1.warmUp();
         } catch (Throwable var3) {
            qo.LOGGER.error("Could not load the knife {}", var1.id(), var3);
         }
      }
   }

   public static k selected() {
      String var0 = module().knife.get();

      for (k var2 : KINDS) {
         if (var2.name().equals(var0)) {
            return var2;
         }
      }

      return KINDS.getFirst();
   }

   public static k byId(String var0) {
      for (k var2 : KINDS) {
         if (var2.id().equals(var0)) {
            return var2;
         }
      }

      return null;
   }

   public static String camo(k var0) {
      String var1 = module().camoSetting(var0).get();
      return var0.camos().contains(var1) ? var1 : var0.camos().getFirst();
   }

   public static boolean sword(class_1799 var0) {
      return !var0.method_7960()
         && (
            var0.method_31573(class_3489.field_42611)
               || var0.method_31574(class_1802.field_8091)
               || var0.method_31574(class_1802.field_61338)
               || var0.method_31574(class_1802.field_8528)
               || var0.method_31574(class_1802.field_8371)
               || var0.method_31574(class_1802.field_8845)
               || var0.method_31574(class_1802.field_8802)
               || var0.method_31574(class_1802.field_22022)
         );
   }

   public static boolean shows(class_1799 var0, class_1268 var1) {
      e var2 = module();
      return var2.enabled() && sword(var0) && (var1 == class_1268.field_5808 || var2.offhand.enabled());
   }
}
