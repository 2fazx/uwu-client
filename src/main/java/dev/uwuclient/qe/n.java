package dev.uwuclient.qe;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_640;
import net.minecraft.class_746;

final class n {
   private final Map<UUID, n.c> seen = new HashMap<>();
   private int age;
   private int next;

   void clear() {
      this.seen.clear();
      this.age = this.next = 0;
   }

   boolean observe(UUID var1, class_243 var2, double var3, double var5, boolean var7, boolean var8, int var9) {
      n.c var10 = this.seen.get(var1);
      boolean var11 = var3 <= var5;
      boolean var12 = var10 != null && var10.greeted && var3 <= var5 + 4.0;
      boolean var13 = var10 == null || var9 == var10.tick + 1 && var10.pos.method_1025(var2) >= 64.0;
      boolean var14 = var11 && !var12 && (var7 || var8 && var13 && var9 > 60);
      this.seen.put(var1, new n.c(var2, var9, var12 || var14));
      if (var14 && var9 >= this.next) {
         this.next = var9 + 600;
         return true;
      } else {
         return false;
      }
   }

   void tick(class_310 var1, class_746 var2, dd var3) {
      this.age++;
      this.seen.values().removeIf(var1x -> this.age - var1x.tick > 40);
      double var4 = var3.voiceRange.get();

      for (class_1657 var7 : var1.field_1687.method_18456()) {
         if (var7 != var2 && var7.method_5805() && !dev.uwuclient.ec.i.is(var7)) {
            double var8 = var2.method_5739(var7);
            boolean var10 = var8 <= var4 && staff(var1, var7);
            if (this.observe(
               var7.method_5667(), var7.method_73189(), var8, var4, var10, !var7.method_7325() && var3.voiceTrigger.is("Staff or sudden arrival"), this.age
            )) {
               boolean var11 = dr.play();
               String var12 = var10 ? "Staff nearby" : "Sudden arrival";
               dev.uwuclient.o.d.push(var3.name(), var12 + (var11 ? " · Playing recording" : " · Voice chat unavailable"), "mic", var11, 4.0F);
            }
         }
      }
   }

   private static boolean staff(class_310 var0, class_1657 var1) {
      if (dev.uwuclient.eb.y.byId("staff_list") instanceof dev.uwuclient.o.i.l var2) {
         class_640 var6 = var0.method_1562() == null ? null : var0.method_1562().method_2871(var1.method_5667());
         class_268 var4 = var6 == null ? null : var6.method_2955();
         dev.uwuclient.ow.a.l var5 = dev.uwuclient.ow.a.classify(
            var1.method_7334().name(),
            var6 == null ? null : var6.method_2971(),
            var4 == null ? null : var4.method_1144(),
            var4 == null ? null : var4.method_1136(),
            var4 == null ? null : var4.method_1197(),
            var2.config(var0)
         );
         return var5 != null && !var5.iconOnly();
      } else {
         return false;
      }
   }

   private record c(class_243 pos, int tick, boolean greeted) {
   }
}
