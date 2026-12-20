package dev.uwuclient.a;

import dev.uwuclient.ea.e;
import dev.uwuclient.eb.v;
import dev.uwuclient.eb.y;
import dev.uwuclient.eb.k.d;
import dev.uwuclient.eb.k.k;
import dev.uwuclient.loader.api.winter.B0;
import dev.uwuclient.og.c;
import dev.uwuclient.opt.EnumValues;
import dev.uwuclient.qs.q;
import java.util.ArrayList;
import java.util.List;
import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public final class w {
   private w() {
   }

   public static List<w.b> bound() {
      ArrayList var0 = new ArrayList();
      if (B0.m210() != -1) {
         var0.add(new w.b("menu", null, "uwu client menu", "Opens uwu client anywhere", "orbit", B0::m210, B0::m211, false));
      }

      for (dev.uwuclient.eb.b var4 : (dev.uwuclient.eb.b[])((dev.uwuclient.eb.b[])EnumValues.values(dev.uwuclient.eb.b.class))) {
         for (v var6 : y.of(var4)) {
            boolean var7 = !var6.toggleable() || var6.switchedOn();
            if (var6.toggleable() && var6.key() != -1 && (var6.keybindToggles() || var7)) {
               var0.add(
                  new w.b(
                     var6.id(), var6, var6.name(), var6.keybindToggles() ? "Turns it on and off" : action(var6), var6.icon(), var6::key, var6::setKey, true
                  )
               );
            }

            if (var7) {
               for (d var9 : var6.settings()) {
                  if (var9 instanceof k var10 && var10.key() != -1 && var10.visible()) {
                     var0.add(new w.b(var6.id() + "/" + var10.id(), var6, var6.name(), var10.name(), var6.icon(), var10::key, var10::set, true));
                  }
               }
            }
         }
      }

      return var0;
   }

   private static String action(v var0) {
      return var0 instanceof q ? "Place / recall key" : (var0 instanceof c ? "Zoom key" : (var0 instanceof e ? "Freelook key" : "Its action"));
   }

   public record b(String id, v module, String title, String what, String icon, IntSupplier key, IntConsumer setKey, boolean removable) {
      public int get() {
         return this.key.getAsInt();
      }

      public void set(int var1) {
         this.setKey.accept(var1);
      }
   }
}
